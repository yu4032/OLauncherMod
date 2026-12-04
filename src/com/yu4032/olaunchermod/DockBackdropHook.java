package com.yu4032.olaunchermod;

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Supplier;

import io.github.libxposed.api.XposedModule;

/** Clip the native Dock drawable without replacing its blur or icon drawing. */
final class DockBackdropHook {
    private static final String TAG = "OLauncherMod";
    private final XposedModule module;
    private final Supplier<DockGeometry> geometrySource;
    private final Set<Class<?>> seen = new HashSet<>();
    private final ThreadLocal<Frame> active = new ThreadLocal<>();
    private final ThreadLocal<Brush> brushes = ThreadLocal.withInitial(Brush::new);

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
        module.log(Log.INFO, TAG, "Home Dock superellipse backdrop hook registered");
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
        brush.path(x, y);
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

    private record Frame(View host, View content, Drawable drawable, DockGeometry geometry) {}
    private static final class Brush implements DockGeometry.PointSink {
        final Path path = new Path();
        DockGeometry.Span lastX, lastY;
        boolean first;
        void path(DockGeometry.Span x, DockGeometry.Span y) {
            if (x.equals(lastX) && y.equals(lastY)) return;
            lastX = x;
            lastY = y;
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
