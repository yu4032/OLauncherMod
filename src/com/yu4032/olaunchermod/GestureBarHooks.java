package com.yu4032.olaunchermod;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewOutlineProvider;

import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

import io.github.libxposed.api.XposedModule;

/**
 * Applies {@link GestureBarConfig} to:
 * <ul>
 *   <li>ColorOS Launcher's {@code StashedHandleView} / {@code StashedHandleViewController}
 *       (the gesture pill drawn inside the Taskbar window on tablets), and</li>
 *   <li>SystemUI's {@code OplusNavigationHandle} / {@code NavigationHandle}
 *       (the system navigation bar pill when active).</li>
 * </ul>
 *
 * <p>Setting {@code homeAlphaPercent = 0} hides the gesture bar visually on the
 * Home screen without removing the gesture window or breaking swipe-up gestures.
 */
final class GestureBarHooks {
    private static final String TAG = "OLauncherMod";
    private static final String LAUNCHER_PACKAGE = "com.android.launcher";
    private static final long RELOAD_INTERVAL_MS = 1000L;

    private static volatile GestureBarConfig cachedConfig = GestureBarConfig.DEFAULT;
    private static volatile long lastReloadElapsedMs;

    private GestureBarHooks() {}

    private static GestureBarConfig currentConfig(ModuleConfigStore store) {
        long now = SystemClock.uptimeMillis();
        if (now - lastReloadElapsedMs < RELOAD_INTERVAL_MS) {
            return cachedConfig;
        }
        lastReloadElapsedMs = now;
        try {
            ModuleConfigStore.ReadResult res = store.readFirstLine(GestureBarConfig.FILE_NAME);
            if (res.line() != null) {
                cachedConfig = GestureBarConfig.parse(res.line());
            } else if (res.storageReady()) {
                cachedConfig = GestureBarConfig.DEFAULT;
            }
        } catch (Throwable ignored) {
            // Keep last valid config on transient read/parse errors.
        }
        return cachedConfig;
    }

    /** Installs gesture-bar hooks in {@code com.android.launcher}. */
    static void installLauncher(XposedModule module, ClassLoader loader, ModuleConfigStore store) {
        try {
            Class<?> handleViewClass = Class.forName(
                    "com.android.launcher3.taskbar.StashedHandleView", false, loader);
            Class<?> controllerClass = Class.forName(
                    "com.android.launcher3.taskbar.StashedHandleViewController", false, loader);
            Class<?> controllersClass = Class.forName(
                    "com.android.launcher3.taskbar.TaskbarControllers", false, loader);
            Class<?> mvaClass = Class.forName(
                    "com.android.launcher3.util.MultiValueAlpha", false, loader);
            Class<?> alphaPropClass = Class.forName(
                    "com.android.launcher3.util.MultiValueAlpha$AlphaProperty", false, loader);
            Class<?> launcherBaseClass = Class.forName(
                    "com.android.launcher3.Launcher", false, loader);

            Field handleViewField = HookSymbols.field(
                    controllerClass, "mStashedHandleView", handleViewClass, false, false);
            Field handleBoundsField = HookSymbols.field(
                    controllerClass, "mStashedHandleBounds", Rect.class, false, false);
            Field handleWidthField = HookSymbols.field(
                    controllerClass, "mStashedHandleWidth", int.class, false, false);
            Field handleHeightField = HookSymbols.field(
                    controllerClass, "mStashedHandleHeight", int.class, false, false);
            Field handleAlphaField = HookSymbols.field(
                    controllerClass, "mTaskbarStashedHandleAlpha", mvaClass, false, false);
            Field mvaViewField = HookSymbols.field(
                    mvaClass, "mView", View.class, false, false);
            Field mvaPropsField = mvaClass.getDeclaredField("mMyProperties");
            mvaPropsField.setAccessible(true);
            Field propOuterField = alphaPropClass.getDeclaredField("this$0");
            propOuterField.setAccessible(true);
            Method propGetValue = HookSymbols.method(
                    alphaPropClass, "getValue", float.class, false, false);
            Method propSetValue = HookSymbols.method(
                    alphaPropClass, "setValue", void.class, false, false, float.class);
            Method initMethod = HookSymbols.method(
                    controllerClass, "init", void.class, false, false, controllersClass);
            Method updateSampledRegion = HookSymbols.method(
                    handleViewClass, "updateSampledRegion", void.class, false, false, Rect.class);

            final WeakReference<?>[] trackedController = new WeakReference<?>[1];
            final WeakReference<View>[] trackedHandleView = new WeakReference[1];
            final boolean[] launcherResumed = new boolean[1];

            Runnable applyAlpha = () -> {
                View handleView = trackedHandleView[0] != null ? trackedHandleView[0].get() : null;
                Object ctrl = trackedController[0] != null ? trackedController[0].get() : null;
                if (handleView == null || ctrl == null) return;
                GestureBarConfig cfg = currentConfig(store);
                float nativeAlpha = computeNativeAlpha(ctrl, handleAlphaField, mvaPropsField, propGetValue);
                float factor = cfg.alphaFactor(launcherResumed[0]);
                handleView.setAlpha(nativeAlpha * factor);
            };

            module.hook(initMethod).intercept(chain -> {
                Object result = chain.proceed();
                Object controller = chain.getThisObject();
                try {
                    View handleView = (View) handleViewField.get(controller);
                    if (handleView == null) return result;
                    trackedController[0] = new WeakReference<>(controller);
                    trackedHandleView[0] = new WeakReference<>(handleView);

                    final ViewOutlineProvider nativeProvider = handleView.getOutlineProvider();
                    final int nativeWidth = handleWidthField.getInt(controller);
                    final int nativeHeight = handleHeightField.getInt(controller);

                    handleView.setOutlineProvider(new ViewOutlineProvider() {
                        @Override
                        public void getOutline(View view, Outline outline) {
                            GestureBarConfig cfg = currentConfig(store);
                            if (!cfg.enabled()) {
                                if (nativeProvider != null) {
                                    nativeProvider.getOutline(view, outline);
                                }
                                return;
                            }
                            if (nativeProvider != null) {
                                nativeProvider.getOutline(view, outline);
                            }
                            try {
                                float density = view.getResources().getDisplayMetrics().density;
                                int curNativeW = handleWidthField.getInt(controller);
                                int curNativeH = handleHeightField.getInt(controller);
                                int w = cfg.resolvedWidthPx(curNativeW > 0 ? curNativeW : nativeWidth, density);
                                int h = cfg.resolvedHeightPx(curNativeH > 0 ? curNativeH : nativeHeight, density);
                                int dy = cfg.offsetYPx(density);

                                Rect bounds = (Rect) handleBoundsField.get(controller);
                                int cx = bounds != null && !bounds.isEmpty()
                                        ? bounds.centerX() : view.getWidth() / 2;
                                int cy = bounds != null && !bounds.isEmpty()
                                        ? bounds.centerY() : view.getHeight() - Math.max(h, 12);
                                Rect custom = new Rect(cx - w / 2, cy - h / 2, cx + w / 2, cy + h / 2);
                                if (bounds != null) {
                                    bounds.set(custom);
                                }
                                updateSampledRegion.invoke(view, custom);
                                if (outline != null) {
                                    int nativeOffset = 3;
                                    try {
                                        int id = view.getResources().getIdentifier(
                                                "taskbar_stashed_handle_offset",
                                                "dimen", view.getContext().getPackageName());
                                        if (id != 0) {
                                            nativeOffset = view.getResources().getDimensionPixelSize(id);
                                        }
                                    } catch (Resources.NotFoundException ignored) {}
                                    outline.setRoundRect(custom, h / 2.0f);
                                    outline.offset(0, nativeOffset + dy);
                                }
                            } catch (Throwable error) {
                                module.log(Log.WARN, TAG, "stashed handle outline override failed: " + error);
                            }
                        }
                    });
                    handleView.invalidateOutline();
                    applyAlpha.run();
                } catch (Throwable error) {
                    module.log(Log.WARN, TAG, "stashed handle hook init failed: " + error);
                }
                return result;
            });

            module.hook(propSetValue).intercept(chain -> {
                Object result = chain.proceed();
                try {
                    Object mva = propOuterField.get(chain.getThisObject());
                    if (mva != null) {
                        View target = (View) mvaViewField.get(mva);
                        if (handleViewClass.isInstance(target)) {
                            GestureBarConfig cfg = currentConfig(store);
                            if (cfg.enabled()) {
                                float factor = cfg.alphaFactor(launcherResumed[0]);
                                target.setAlpha(target.getAlpha() * factor);
                            }
                        }
                    }
                } catch (Throwable ignored) {}
                return result;
            });

            Method onResume = Activity.class.getDeclaredMethod("onResume");
            Method onPause = Activity.class.getDeclaredMethod("onPause");
            module.hook(onResume).intercept(chain -> {
                Object result = chain.proceed();
                if (launcherBaseClass.isInstance(chain.getThisObject())) {
                    launcherResumed[0] = true;
                    lastReloadElapsedMs = 0L; // pick up any newly saved settings immediately
                    View handleView = trackedHandleView[0] != null ? trackedHandleView[0].get() : null;
                    if (handleView != null) {
                        handleView.invalidateOutline();
                    }
                    applyAlpha.run();
                }
                return result;
            });
            module.hook(onPause).intercept(chain -> {
                Object result = chain.proceed();
                if (launcherBaseClass.isInstance(chain.getThisObject())) {
                    launcherResumed[0] = false;
                    applyAlpha.run();
                }
                return result;
            });

            module.log(Log.INFO, TAG, "launcher gesture bar hooks installed (StashedHandleView)");
        } catch (Throwable error) {
            module.log(Log.WARN, TAG, "launcher gesture bar hooks unavailable: " + error);
        }
    }

    private static float computeNativeAlpha(
            Object controller, Field alphaField, Field propsField, Method getValue) {
        try {
            Object mva = alphaField.get(controller);
            if (mva == null) return 1.0f;
            Object[] props = (Object[]) propsField.get(mva);
            if (props == null) return 1.0f;
            float product = 1.0f;
            for (Object prop : props) {
                if (prop != null) {
                    product *= (Float) getValue.invoke(prop);
                }
            }
            return product;
        } catch (Throwable ignored) {
            return 1.0f;
        }
    }

    /** Installs gesture-bar hooks in {@code com.android.systemui}. */
    static void installSystemUi(XposedModule module, ClassLoader loader, ModuleConfigStore store) {
        boolean installedAny = false;

        // 1. ColorOS OplusNavigationHandle
        try {
            Class<?> oplusHandle = Class.forName(
                    "com.oplus.systemui.navigationbar.gesture.sidegesture.OplusNavigationHandle",
                    false, loader);
            Method onDraw = HookSymbols.method(
                    oplusHandle, "onDraw", void.class, false, false, Canvas.class);
            Field paintField = HookSymbols.field(oplusHandle, "mPaint", Paint.class, false, false);
            Field heightField = HookSymbols.field(oplusHandle, "mHeight", int.class, false, false);
            Field bottomField = HookSymbols.field(oplusHandle, "mHandleBottom", int.class, false, false);
            Field lastPkgField = HookSymbols.field(oplusHandle, "mLastAppPkgName", String.class, false, false);

            module.hook(onDraw).intercept(chain -> {
                GestureBarConfig cfg = currentConfig(store);
                if (!cfg.enabled()) return chain.proceed();
                View view = (View) chain.getThisObject();
                Canvas canvas = (Canvas) chain.getArgs().get(0);
                try {
                    String lastPkg = (String) lastPkgField.get(view);
                    boolean onHome = LAUNCHER_PACKAGE.equals(lastPkg);
                    float alphaFactor = cfg.alphaFactor(onHome);
                    if (alphaFactor <= 0.0f) {
                        return null;
                    }
                    Paint paint = (Paint) paintField.get(view);
                    if (paint == null) return chain.proceed();
                    int origAlpha = paint.getAlpha();
                    paint.setAlpha(Math.round(origAlpha * alphaFactor));
                    try {
                        if (cfg.widthDp() == 0 && cfg.heightDp() == 0 && cfg.offsetYDp() == 0) {
                            return chain.proceed();
                        }
                        float density = view.getResources().getDisplayMetrics().density;
                        int nativeH = heightField.getInt(view);
                        int nativeBottom = bottomField.getInt(view);
                        float w = cfg.resolvedWidthPx(view.getWidth(), density);
                        float h = cfg.resolvedHeightPx(nativeH > 0 ? nativeH : 12, density);
                        float dy = cfg.offsetYPx(density);
                        float left = (view.getWidth() - w) / 2.0f;
                        float bottom = view.getHeight() - nativeBottom + dy;
                        float top = bottom - h;
                        float r = h / 2.0f;
                        canvas.drawRoundRect(left, top, left + w, bottom, r, r, paint);
                        return null;
                    } finally {
                        paint.setAlpha(origAlpha);
                    }
                } catch (Throwable error) {
                    module.log(Log.WARN, TAG, "OplusNavigationHandle draw override failed: " + error);
                    return chain.proceed();
                }
            });
            installedAny = true;
            module.log(Log.INFO, TAG, "SystemUI gesture bar hook installed (OplusNavigationHandle)");
        } catch (Throwable error) {
            module.log(Log.WARN, TAG, "OplusNavigationHandle hook unavailable: " + error);
        }

        // 2. AOSP NavigationHandle fallback
        try {
            Class<?> navHandle = Class.forName(
                    "com.android.systemui.navigationbar.gestural.NavigationHandle",
                    false, loader);
            Method onDraw = HookSymbols.method(
                    navHandle, "onDraw", void.class, false, false, Canvas.class);
            Field paintField = HookSymbols.field(navHandle, "mPaint", Paint.class, false, false);
            Field radiusField = HookSymbols.field(navHandle, "mRadius", float.class, false, false);
            Field bottomField = HookSymbols.field(navHandle, "mBottom", float.class, false, false);

            module.hook(onDraw).intercept(chain -> {
                GestureBarConfig cfg = currentConfig(store);
                if (!cfg.enabled()) return chain.proceed();
                View view = (View) chain.getThisObject();
                Canvas canvas = (Canvas) chain.getArgs().get(0);
                try {
                    float alphaFactor = cfg.alphaFactor(false);
                    if (alphaFactor <= 0.0f) return null;
                    Paint paint = (Paint) paintField.get(view);
                    if (paint == null) return chain.proceed();
                    int origAlpha = paint.getAlpha();
                    paint.setAlpha(Math.round(origAlpha * alphaFactor));
                    try {
                        if (cfg.widthDp() == 0 && cfg.heightDp() == 0 && cfg.offsetYDp() == 0) {
                            return chain.proceed();
                        }
                        float density = view.getResources().getDisplayMetrics().density;
                        float nativeH = radiusField.getFloat(view) * 2.0f;
                        float nativeBottom = bottomField.getFloat(view);
                        float w = cfg.resolvedWidthPx(view.getWidth(), density);
                        float h = cfg.resolvedHeightPx(Math.round(nativeH), density);
                        float dy = cfg.offsetYPx(density);
                        float left = (view.getWidth() - w) / 2.0f;
                        float bottom = view.getHeight() - nativeBottom + dy;
                        float top = bottom - h;
                        float r = h / 2.0f;
                        canvas.drawRoundRect(left, top, left + w, bottom, r, r, paint);
                        return null;
                    } finally {
                        paint.setAlpha(origAlpha);
                    }
                } catch (Throwable error) {
                    module.log(Log.WARN, TAG, "NavigationHandle draw override failed: " + error);
                    return chain.proceed();
                }
            });
            installedAny = true;
            module.log(Log.INFO, TAG, "SystemUI gesture bar hook installed (NavigationHandle)");
        } catch (Throwable error) {
            if (!installedAny) {
                module.log(Log.WARN, TAG, "SystemUI NavigationHandle hook unavailable: " + error);
            }
        }
    }
}
