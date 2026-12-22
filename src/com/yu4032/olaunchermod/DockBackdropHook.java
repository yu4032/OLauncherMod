package com.yu4032.olaunchermod;

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.function.Supplier;

import io.github.libxposed.api.XposedModule;

/**
 * Clip the native Dock drawable without replacing its blur, icon drawing, or
 * Hotseat lifecycle/animations.
 */
final class DockBackdropHook {
    private static final String TAG = "OLauncherMod";
    private static final float G2_RADIUS_FACTOR = 0.44f;
    private static final float G2_WEIGHT = 3.0f;
    private static final int G2_CORNER_TYPE = 1;

    private final XposedModule module;
    private final Supplier<DockGeometry> geometrySource;
    private final Set<Class<?>> seen = new HashSet<>();
    private final ThreadLocal<Frame> active = new ThreadLocal<>();
    private final ThreadLocal<Brush> brushes = ThreadLocal.withInitial(Brush::new);

    private final Map<View, ExpandedBox> expandedBoxes =
            Collections.synchronizedMap(new WeakHashMap<>());
    private volatile G2PathEngine g2PathEngine;

    DockBackdropHook(XposedModule module, Supplier<DockGeometry> geometrySource) {
        this.module = module;
        this.geometrySource = geometrySource;
    }

    void install(ClassLoader loader) throws ReflectiveOperationException {
        Class<?> hotseat = Class.forName("com.android.launcher3.OplusHotseat", false, loader);
        Method onDraw = HookSymbols.method(hotseat, "onDraw", void.class, false, false, Canvas.class);
        Field backdrop = hotseat.getDeclaredField("mDockerBackgroundDrawable");
        if (!Drawable.class.isAssignableFrom(backdrop.getType())) {
            throw new NoSuchFieldException("Dock backdrop is not a Drawable");
        }
        backdrop.setAccessible(true);
        Field icons = hotseat.getSuperclass().getField("mShortcutsAndWidgets");

        module.hook(onDraw).intercept(chain -> {
            DockGeometry geometry = geometrySource.get();
            if (!geometry.enabled()) return chain.proceed();
            View host = (View) chain.getThisObject();
            Drawable drawable;
            View content;
            try {
                drawable = (Drawable) backdrop.get(host);
                content = (View) icons.get(host);
            } catch (IllegalAccessException | ClassCastException error) {
                return chain.proceed();
            }
            if (drawable == null || content == null) return chain.proceed();
            ensureDrawHook(drawable.getClass());
            Frame previous = active.get();
            active.set(new Frame(host, content, drawable, geometry));
            try {
                return chain.proceed();
            } finally {
                if (previous == null) active.remove(); else active.set(previous);
            }
        });
        initG2PathEngine(loader);
        installHotseatContainerExpansion(hotseat);
        module.log(Log.INFO, TAG, "Home Dock superellipse backdrop hook registered");
        installTaskbarBackdropHook(loader);
    }

    private void initG2PathEngine(ClassLoader loader) {
        try {
            Class<?> smoothPathClass = Class.forName(
                    "com.oplus.graphics.OplusPathSmooth", false, loader);
            Constructor<?> ctor = smoothPathClass.getConstructor(Path.class);
            Method addSmooth = HookSymbols.method(smoothPathClass, "addSmoothRoundRect",
                    void.class, false, false,
                    float.class, float.class, float.class, float.class,
                    float.class, float.class, float.class, Path.Direction.class);
            g2PathEngine = new G2PathEngine(ctor, addSmooth);
            module.log(Log.INFO, TAG, "Home Dock native G2 path engine active (OplusPathSmooth)");
        } catch (Throwable error) {
            g2PathEngine = null;
            module.log(Log.WARN, TAG, "OplusPathSmooth unavailable, falling back to DockGeometry.contour: " + error);
        }
    }

    /**
     * Expand OplusHotseat's own container box (LayoutParams.height, bottomMargin,
     * and vertical padding) symmetrically around mShortcutsAndWidgets when custom
     * height exceeds native height. Tracks the real dynamic {@code lp.height}
     * (including portrait shrinking by {@code HotseatResizeHelper}) rather than
     * forcing {@code getSpecialHotseatHeight()}, so Home Dock and in-app Taskbar
     * match in both height and position across portrait and landscape.
     */
    private void installHotseatContainerExpansion(Class<?> hotseat) {
        try {
            Method setLayoutParams = HookSymbols.method(
                    View.class, "setLayoutParams", void.class, false, false, ViewGroup.LayoutParams.class);
            Method onMeasure = HookSymbols.method(
                    hotseat, "onMeasure", void.class, false, false, int.class, int.class);
            Method setMeasuredDimension = View.class.getDeclaredMethod(
                    "setMeasuredDimension", int.class, int.class);
            setMeasuredDimension.setAccessible(true);

            final ThreadLocal<Boolean> inSync = new ThreadLocal<>();
            module.hook(setLayoutParams).intercept(chain -> {
                Object self = chain.getThisObject();
                if (hotseat.isInstance(self) && !Boolean.TRUE.equals(inSync.get())
                        && chain.getArg(0) instanceof FrameLayout.LayoutParams lp) {
                    inSync.set(Boolean.TRUE);
                    try {
                        syncHotseatLayoutParams((View) self, lp, geometrySource.get());
                    } finally {
                        inSync.remove();
                    }
                }
                return chain.proceed();
            });

            module.hook(onMeasure).intercept(chain -> {
                if (!(chain.getThisObject() instanceof View host)) return chain.proceed();
                ExpandedBox box = expandedBoxes.get(host);
                if (box == null || box.extraTotal() <= 0) return chain.proceed();
                int widthSpec = (Integer) chain.getArg(0);
                int padL = host.getPaddingLeft();
                int padR = host.getPaddingRight();
                host.setPadding(padL, 0, padR, 0);
                try {
                    chain.proceed(new Object[]{
                            widthSpec,
                            View.MeasureSpec.makeMeasureSpec(box.nativeHeight(), View.MeasureSpec.EXACTLY)
                    });
                } finally {
                    host.setPadding(padL, box.extraTop(), padR, box.extraBottom());
                }
                try {
                    setMeasuredDimension.invoke(
                            host, host.getMeasuredWidth(), box.expandedHeight());
                } catch (Throwable error) {
                    module.log(Log.WARN, TAG, "Hotseat setMeasuredDimension failed: " + error);
                }
                return null;
            });

            module.log(Log.INFO, TAG, "Hotseat container height expansion hook installed");
        } catch (Throwable error) {
            module.log(Log.WARN, TAG, "Hotseat container height expansion unavailable: " + error);
        }
    }

    private void syncHotseatLayoutParams(
            View host, FrameLayout.LayoutParams lp, DockGeometry geometry) {
        try {
            ExpandedBox prev = expandedBoxes.get(host);
            int nativeH = (prev != null && lp.height == prev.expandedHeight())
                    ? prev.nativeHeight() : lp.height;
            if (nativeH <= 0) {
                expandedBoxes.remove(host);
                return;
            }
            int nativeBottomMargin = (prev != null && lp.bottomMargin == prev.expandedBottomMargin())
                    ? prev.nativeBottomMargin() : Math.max(0, lp.bottomMargin);

            Configuration config = host.getResources().getConfiguration();
            boolean portrait = config.orientation == Configuration.ORIENTATION_PORTRAIT;
            int heightOffsetDp = geometry.enabled() ? geometry.height(portrait) : 0;
            if (heightOffsetDp > 0) {
                float density = host.getResources().getDisplayMetrics().density;
                int screenH = host.getResources().getDisplayMetrics().heightPixels;
                int extraPx = Math.min(Math.max(0, screenH - nativeH),
                        Math.round(heightOffsetDp * density));
                int extraBottom = Math.min(nativeBottomMargin, extraPx / 2);
                int extraTop = extraPx - extraBottom;
                int expandedH = nativeH + extraTop + extraBottom;
                int expandedBottom = nativeBottomMargin - extraBottom;
                lp.height = expandedH;
                lp.bottomMargin = expandedBottom;
                host.setPadding(host.getPaddingLeft(), extraTop, host.getPaddingRight(), extraBottom);
                expandedBoxes.put(host, new ExpandedBox(
                        nativeH, extraTop, extraBottom, expandedH, nativeBottomMargin, expandedBottom));
            } else if (prev != null) {
                expandedBoxes.remove(host);
                lp.height = nativeH;
                lp.bottomMargin = nativeBottomMargin;
                host.setPadding(host.getPaddingLeft(), 0, host.getPaddingRight(), 0);
            }
        } catch (Throwable error) {
            module.log(Log.WARN, TAG, "Hotseat container sync failed: " + error);
        }
    }

    private void installTaskbarBackdropHook(ClassLoader loader) {
        try {
            Class<?> taskbarViewClass = Class.forName(
                    "com.android.launcher3.taskbar.OplusTaskbarView", false, loader);
            Class<?> baseBgClass = Class.forName(
                    "com.android.launcher3.taskbar.background.BaseTransientTaskbarBackground",
                    false, loader);
            Class<?> blurBgClass = Class.forName(
                    "com.android.launcher3.taskbar.background.TransientTaskbarBlurBackgroundView",
                    false, loader);

            Method getBgLayoutBounds = HookSymbols.method(
                    taskbarViewClass, "getBgLayoutBounds", Rect.class, false, false);
            Method layoutBg = HookSymbols.method(baseBgClass, "layoutBackground",
                    void.class, false, false, Rect.class, boolean.class);
            Field bgInterfaceField = HookSymbols.field(baseBgClass, "bg",
                    Class.forName("com.android.launcher3.taskbar.background.ITransientTaskbarBackground",
                            false, loader),
                    false, false);
            Field taskbarDpField = baseBgClass.getDeclaredField("taskbarDp");
            taskbarDpField.setAccessible(true);
            Field taskbarHeightField = HookSymbols.field(
                    taskbarDpField.getType(), "g", int.class, false, false);
            Method getBgView = HookSymbols.method(bgInterfaceField.getType(),
                    "getBackgroundView", View.class, false, false);

            // 1. Adjust the target Rect at OplusTaskbarView.getBgLayoutBounds() so
            // bgBounds, bgSpringAnimation, blur SurfaceView, and shadow/stroke all
            // share the exact same custom bounds (no two-layer mismatch).
            module.hook(getBgLayoutBounds).intercept(chain -> {
                Object result = chain.proceed();
                DockGeometry geometry = geometrySource.get();
                if (!geometry.enabled() || !(result instanceof Rect nativeRect)
                        || nativeRect.isEmpty()) {
                    return result;
                }
                if (!(chain.getThisObject() instanceof View taskbarView)) return result;
                try {
                    Configuration config = taskbarView.getResources().getConfiguration();
                    boolean portrait = config.orientation == Configuration.ORIENTATION_PORTRAIT;
                    int widthOff = geometry.width(portrait);
                    int heightOff = geometry.height(portrait);
                    if (widthOff == 0 && heightOff == 0) return result;

                    float density = taskbarView.getResources().getDisplayMetrics().density;
                    int parentW = taskbarView.getParent() instanceof ViewGroup p && p.getWidth() > 0
                            ? p.getWidth()
                            : taskbarView.getResources().getDisplayMetrics().widthPixels;
                    int parentH = taskbarView.getParent() instanceof ViewGroup p && p.getHeight() > 0
                            ? p.getHeight()
                            : taskbarView.getResources().getDisplayMetrics().heightPixels;

                    DockGeometry.Span x = DockGeometry.fit(
                            nativeRect.left, nativeRect.right, widthOff, density, 0, parentW);
                    DockGeometry.Span y = DockGeometry.fit(
                            nativeRect.top, nativeRect.bottom, heightOff, density, 0, parentH);

                    int left = Math.max(0, Math.round(x.start()));
                    int right = Math.min(parentW, Math.round(x.end()));
                    int height = Math.max(1, Math.round(y.end() - y.start()));
                    return new Rect(
                            left,
                            nativeRect.top,
                            Math.max(left + 1, right),
                            nativeRect.top + height);
                } catch (Throwable error) {
                    module.log(Log.WARN, TAG, "in-app Taskbar getBgLayoutBounds failed: " + error);
                    return result;
                }
            });

            // 2. Center the expanded blur background vertically around the Taskbar icons
            // instead of growing only upward from bottomMargin.
            module.hook(layoutBg).intercept(chain -> {
                Object result = chain.proceed();
                DockGeometry geometry = geometrySource.get();
                if (!geometry.enabled() || !(chain.getArgs().get(0) instanceof Rect rect)
                        || rect.isEmpty()) {
                    return result;
                }
                try {
                    Object baseBg = chain.getThisObject();
                    Object bgObj = bgInterfaceField.get(baseBg);
                    View bgView = bgObj != null ? (View) getBgView.invoke(bgObj) : null;
                    Object dp = taskbarDpField.get(baseBg);
                    if (bgView == null || dp == null) return result;
                    int nativeHeight = taskbarHeightField.getInt(dp);
                    if (nativeHeight <= 0) return result;
                    int deltaH = rect.height() - nativeHeight;
                    if (deltaH != 0
                            && bgView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams lp) {
                        int centeredBottom = Math.max(0, lp.bottomMargin - deltaH / 2);
                        if (lp.bottomMargin != centeredBottom) {
                            lp.bottomMargin = centeredBottom;
                            bgView.setLayoutParams(lp);
                        }
                    }
                } catch (Throwable error) {
                    module.log(Log.WARN, TAG, "in-app Taskbar vertical centering failed: " + error);
                }
                return result;
            });

            // 3. Apply Oplus G2 continuous superellipse (type=1, radius=0.44f*height, weight=3.0f)
            // to both SurfaceControl blur (setCornerRadiusExt(..., type=1)) and
            // TransientTaskbarBackgroundShadow (OplusCanvasSmooth) so both layers render the exact
            // same G2 superellipse curve.
            installTaskbarSmoothCornerHooks(loader, blurBgClass, bgInterfaceField, baseBgClass, getBgView);

            module.log(Log.INFO, TAG, "in-app Taskbar backdrop geometry hook installed");
        } catch (Throwable error) {
            module.log(Log.WARN, TAG, "in-app Taskbar backdrop geometry hook unavailable: " + error);
        }
    }

    private void installTaskbarSmoothCornerHooks(
            ClassLoader loader,
            Class<?> blurBgClass,
            Field bgInterfaceField,
            Class<?> baseBgClass,
            Method getBgView) {
        final float g2RadiusFactor = G2_RADIUS_FACTOR;
        final float nativeRadiusFactor = 0.36f;
        final float g2Weight = G2_WEIGHT;
        final int g2CornerType = G2_CORNER_TYPE;
        try {
            final ThreadLocal<Boolean> inApplyBlur = new ThreadLocal<>();
            Method applyBlur = HookSymbols.method(
                    blurBgClass, "onApplyBlurProperties", void.class, false, false);
            module.hook(applyBlur).intercept(chain -> {
                inApplyBlur.set(Boolean.TRUE);
                try {
                    return chain.proceed();
                } finally {
                    inApplyBlur.remove();
                }
            });

            Class<?> oplusTx = Class.forName(
                    "com.oplus.wrapper.view.SurfaceControl$Transaction", false, loader);
            Field mTransactionField = HookSymbols.field(
                    oplusTx, "mTransaction", android.view.SurfaceControl.Transaction.class, false, false);
            Method setCornerRadiusExt4 = HookSymbols.method(
                    android.view.SurfaceControl.Transaction.class, "setCornerRadiusExt",
                    android.view.SurfaceControl.Transaction.class, false, false,
                    android.view.SurfaceControl.class, float.class, float.class, int.class);
            Method setSmoothCorner = HookSymbols.method(oplusTx, "setSmoothCornerRadius",
                    oplusTx, false, false,
                    android.view.SurfaceControl.class, float.class, float.class);
            module.hook(setSmoothCorner).intercept(chain -> {
                DockGeometry geometry = geometrySource.get();
                if (Boolean.TRUE.equals(inApplyBlur.get()) && geometry.enabled()) {
                    try {
                        Object self = chain.getThisObject();
                        Object nativeTx = mTransactionField.get(self);
                        android.view.SurfaceControl sc = (android.view.SurfaceControl) chain.getArgs().get(0);
                        float r = (Float) chain.getArgs().get(1);
                        float g2Radius = r * (g2RadiusFactor / nativeRadiusFactor);
                        setCornerRadiusExt4.invoke(nativeTx, sc, g2Radius, g2Weight, g2CornerType);
                        return self;
                    } catch (Throwable error) {
                        module.log(Log.WARN, TAG, "in-app Taskbar G2 setCornerRadiusExt failed: " + error);
                    }
                }
                return chain.proceed();
            });

            Class<?> aospTx = android.view.SurfaceControl.Transaction.class;
            Method setCorner = HookSymbols.method(aospTx, "setCornerRadius",
                    aospTx, false, false,
                    android.view.SurfaceControl.class, float.class);
            module.hook(setCorner).intercept(chain -> {
                DockGeometry geometry = geometrySource.get();
                if (Boolean.TRUE.equals(inApplyBlur.get()) && geometry.enabled()) {
                    try {
                        Object nativeTx = chain.getThisObject();
                        android.view.SurfaceControl sc = (android.view.SurfaceControl) chain.getArgs().get(0);
                        float r = (Float) chain.getArgs().get(1);
                        float g2Radius = r * (g2RadiusFactor / nativeRadiusFactor);
                        return setCornerRadiusExt4.invoke(nativeTx, sc, g2Radius, g2Weight, g2CornerType);
                    } catch (Throwable error) {
                        module.log(Log.WARN, TAG, "in-app Taskbar G2 fallback failed: " + error);
                    }
                }
                return chain.proceed();
            });
        } catch (Throwable error) {
            module.log(Log.WARN, TAG, "in-app Taskbar G2 corner hook failed: " + error);
        }

        try {
            Class<?> shadowClass = Class.forName(
                    "com.android.launcher3.taskbar.background.TransientTaskbarBackgroundShadow",
                    false, loader);
            Class<?> smoothCanvasClass = Class.forName(
                    "com.oplus.graphics.OplusCanvasSmooth", false, loader);
            java.lang.reflect.Constructor<?> smoothCanvasCtor =
                    smoothCanvasClass.getConstructor(Canvas.class);
            Method drawSmoothRoundRect = HookSymbols.method(smoothCanvasClass, "drawSmoothRoundRect",
                    void.class, false, false,
                    RectF.class, float.class, float.class, Paint.class, float.class);
            Method onDraw = HookSymbols.method(
                    shadowClass, "onDraw", void.class, false, false, Canvas.class);
            Field transientBgField = HookSymbols.field(
                    shadowClass, "transientBackground", bgInterfaceField.getType(), false, false);
            Field shadowPaintField = HookSymbols.field(
                    shadowClass, "shadowPaint", Paint.class, false, false);
            Field shadowClearPaintField = HookSymbols.field(
                    shadowClass, "shadowClearPaint", Paint.class, false, false);
            Field strokePaintField = HookSymbols.field(
                    shadowClass, "strokePaint", Paint.class, false, false);

            Class<?> itf = bgInterfaceField.getType();
            Method canDraw = HookSymbols.method(itf, "canDrawStrokeAndShadow", boolean.class, false, false);
            Method getBgBounds = HookSymbols.method(itf, "getBackgroundBounds", Rect.class, false, false);
            Method isBlurBg = HookSymbols.method(itf, "isBlurBackground", boolean.class, false, false);
            Method getBase = HookSymbols.method(itf, "getBase", baseBgClass, false, false);
            Method getStrokeColor = HookSymbols.method(baseBgClass, "getStrokeColor", int.class, false, false);

            final int shadowColor = 0x10000000;
            module.hook(onDraw).intercept(chain -> {
                DockGeometry geometry = geometrySource.get();
                if (!geometry.enabled() || !(chain.getArg(0) instanceof Canvas canvas)) {
                    return chain.proceed();
                }
                Object shadowView = chain.getThisObject();
                try {
                    Object bg = transientBgField.get(shadowView);
                    if (bg == null || !Boolean.TRUE.equals(canDraw.invoke(bg))) {
                        return null;
                    }
                    View bgView = (View) getBgView.invoke(bg);
                    Rect bounds = (Rect) getBgBounds.invoke(bg);
                    if (bgView == null || bounds == null || bounds.isEmpty()) {
                        return chain.proceed();
                    }
                    Object smoothCanvas = smoothCanvasCtor.newInstance(canvas);
                    RectF rectF = new RectF(bounds);
                    rectF.offset(0.0f, bgView.getTop());
                    float r = bounds.height() * g2RadiusFactor;

                    Paint shadowPaint = (Paint) shadowPaintField.get(shadowView);
                    shadowPaint.setShadowLayer(33.0f, 0.0f, 0.0f, shadowColor);
                    drawSmoothRoundRect.invoke(smoothCanvas, rectF, r, r, shadowPaint, g2Weight);

                    if (Boolean.TRUE.equals(isBlurBg.invoke(bg))) {
                        Paint clearPaint = (Paint) shadowClearPaintField.get(shadowView);
                        drawSmoothRoundRect.invoke(smoothCanvas, rectF, r, r, clearPaint, g2Weight);

                        Object base = getBase.invoke(bg);
                        int strokeColor = (Integer) getStrokeColor.invoke(base);
                        Paint strokePaint = (Paint) strokePaintField.get(shadowView);
                        strokePaint.setColor(strokeColor);
                        strokePaint.setStyle(Paint.Style.STROKE);
                        strokePaint.setStrokeWidth(1.0f);
                        rectF.inset(-1.0f, -1.0f);
                        drawSmoothRoundRect.invoke(
                                smoothCanvas, rectF, r + 1.0f, r + 1.0f, strokePaint, g2Weight);
                    }
                    return null;
                } catch (Throwable error) {
                    module.log(Log.WARN, TAG, "in-app Taskbar G2 shadow failed: " + error);
                    return chain.proceed();
                }
            });
        } catch (Throwable error) {
            module.log(Log.WARN, TAG, "in-app Taskbar G2 shadow hook unavailable: " + error);
        }
    }

    private synchronized void ensureDrawHook(Class<?> type) {
        if (!seen.add(type)) return;
        try {
            Method draw = type.getMethod("draw", Canvas.class);
            if (draw.getDeclaringClass() == Drawable.class) return;
            // On inherited draw() register its implementation only once too.
            if (draw.getDeclaringClass() != type && !seen.add(draw.getDeclaringClass())) return;
            module.hook(draw).intercept(chain -> {
                Frame frame = active.get();
                if (frame == null || chain.getThisObject() != frame.drawable()
                        || !(chain.getArg(0) instanceof Canvas canvas)) return chain.proceed();
                int restore = clipBackdrop(frame, canvas);
                if (restore < 0) return chain.proceed();
                try {
                    return chain.proceed();
                } finally {
                    canvas.restoreToCount(restore);
                }
            });
            module.log(Log.INFO, TAG, "Home Dock backdrop drawable: " + draw.getDeclaringClass().getName());
        } catch (ReflectiveOperationException | RuntimeException error) {
            module.log(Log.WARN, TAG, "Dock backdrop left native: " + error);
        }
    }

    private int clipBackdrop(Frame f, Canvas canvas) {
        Rect nativeBounds = f.drawable().getBounds();
        View host = f.host(), content = f.content();
        if (nativeBounds.isEmpty() || host.getWidth() <= 0 || host.getHeight() <= 0) return -1;
        Configuration config = host.getResources().getConfiguration();
        boolean portrait = config.orientation == Configuration.ORIENTATION_PORTRAIT;
        float density = host.getResources().getDisplayMetrics().density;
        DockGeometry.Span x = DockGeometry.fit(nativeBounds.left, nativeBounds.right,
                f.geometry().width(portrait), density, -content.getLeft(), host.getWidth() - content.getLeft());
        DockGeometry.Span y = DockGeometry.fit(nativeBounds.top, nativeBounds.bottom,
                f.geometry().height(portrait), density, -content.getTop(), host.getHeight() - content.getTop());
        Brush brush = brushes.get();
        brush.path(x, y, g2PathEngine);
        if (x.end() <= x.start() || y.end() <= y.start()) return -1;
        // Map native bounds onto the custom outline on the existing hardware canvas.
        // Do not use an offscreen layer: the native backdrop node needs the wallpaper behind it.
        int restore = canvas.save();
        canvas.clipPath(brush.path);
        canvas.translate(x.start(), y.start());
        canvas.scale((x.end() - x.start()) / nativeBounds.width(),
                (y.end() - y.start()) / nativeBounds.height());
        canvas.translate(-nativeBounds.left, -nativeBounds.top);
        return restore;
    }

    private record ExpandedBox(
            int nativeHeight,
            int extraTop,
            int extraBottom,
            int expandedHeight,
            int nativeBottomMargin,
            int expandedBottomMargin) {
        int extraTotal() { return extraTop + extraBottom; }
    }

    private record G2PathEngine(Constructor<?> ctor, Method addSmoothRoundRect) {
        boolean apply(Path path, float left, float top, float right, float bottom) {
            try {
                float radius = Math.min(right - left, bottom - top) * G2_RADIUS_FACTOR;
                Object smoothPath = ctor.newInstance(path);
                addSmoothRoundRect.invoke(
                        smoothPath, left, top, right, bottom,
                        radius, radius, G2_WEIGHT, Path.Direction.CW);
                return !path.isEmpty();
            } catch (Throwable ignored) {
                return false;
            }
        }
    }

    private record Frame(
            View host,
            View content,
            Drawable drawable,
            DockGeometry geometry) {}

    private static final class Brush implements DockGeometry.PointSink {
        final Path path = new Path();
        DockGeometry.Span lastX, lastY;
        G2PathEngine lastEngine;
        boolean first;
        void path(DockGeometry.Span x, DockGeometry.Span y, G2PathEngine engine) {
            if (x.equals(lastX) && y.equals(lastY) && engine == lastEngine) return;
            lastX = x;
            lastY = y;
            lastEngine = engine;
            path.rewind();
            if (engine != null && engine.apply(path, x.start(), y.start(), x.end(), y.end())) {
                return;
            }
            first = true;
            path.rewind();
            DockGeometry.contour(x.start(), y.start(), x.end(), y.end(), this);
            path.close();
        }
        @Override public void point(float x, float y) {
            if (first) { path.moveTo(x, y); first = false; }
            else path.lineTo(x, y);
        }
    }
}
