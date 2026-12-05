package com.yu4032.olaunchermod;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

import io.github.libxposed.api.XposedModule;

/**
 * Applies {@link DockStyleConfig} to ColorOS Launcher's
 * {@code HotseatResizeHelper} (icon spacing + divider sizing) and
 * {@code HotseatDividerView} (divider visibility, size, offset, color) for
 * both Home Hotseat and in-app Taskbar.
 */
final class DockStyleHooks {
    private static final String TAG = "OLauncherMod";
    private static final long RELOAD_INTERVAL_MS = 1000L;

    private static volatile DockStyleConfig cachedConfig = DockStyleConfig.DEFAULT;
    private static volatile long lastReloadElapsedMs;

    private DockStyleHooks() {}

    private static DockStyleConfig currentConfig(ModuleConfigStore store) {
        long now = SystemClock.uptimeMillis();
        if (now - lastReloadElapsedMs < RELOAD_INTERVAL_MS) {
            return cachedConfig;
        }
        lastReloadElapsedMs = now;
        try {
            ModuleConfigStore.ReadResult res = store.readFirstLine(DockStyleConfig.FILE_NAME);
            if (res.line() != null) {
                cachedConfig = DockStyleConfig.parse(res.line());
            } else if (res.storageReady()) {
                cachedConfig = DockStyleConfig.DEFAULT;
            }
        } catch (Throwable ignored) {
            // Retain last valid config on transient read/parse errors.
        }
        return cachedConfig;
    }

    static void invalidateCache() {
        lastReloadElapsedMs = 0L;
    }

    static void install(XposedModule module, ClassLoader loader, ModuleConfigStore store) {
        installSpacingHook(module, loader, store);
        installDividerViewHook(module, loader, store);
    }

    private static void installSpacingHook(
            XposedModule module, ClassLoader loader, ModuleConfigStore store) {
        try {
            Class<?> helperClass = Class.forName(
                    "com.android.launcher3.hotseat.animations.HotseatResizeHelper",
                    false, loader);
            Class<?> paramsClass = Class.forName(
                    "com.android.launcher3.hotseat.animations.HotseatResizeHelper$HotseatParamsData",
                    false, loader);

            Method updateMethod = HookSymbols.method(helperClass,
                    "updateAndGetHotseatParams", paramsClass, false, false,
                    int.class, int.class, boolean.class);
            Field contextField = HookSymbols.field(helperClass, "mContext", Context.class, false, false);
            Field screenWidthField = HookSymbols.field(helperClass, "mScreenWidth", int.class, false, false);

            Constructor<?> paramsCtor = paramsClass.getConstructor(
                    int.class, int.class, float.class, float.class,
                    float.class, float.class, float.class, int.class,
                    int.class, int.class, int.class, Rect.class);

            Field fIconCount = paramsClass.getDeclaredField("mIconCount");
            Field fDivCount = paramsClass.getDeclaredField("mDividerCount");
            Field fPadHor = paramsClass.getDeclaredField("mIconPaddingHor");
            Field fPadVer = paramsClass.getDeclaredField("mIconPaddingVer");
            Field fIconSize = paramsClass.getDeclaredField("mHotseatIconSize");
            Field fItemW = paramsClass.getDeclaredField("mHotseatItemWidth");
            Field fItemH = paramsClass.getDeclaredField("mHotseatItemHeight");
            Field fMinPadHor = paramsClass.getDeclaredField("mHotseatMinPaddingHor");
            Field fDivW = paramsClass.getDeclaredField("mDividerWidth");
            Field fDivH = paramsClass.getDeclaredField("mDividerHeight");
            Field fDivViewW = paramsClass.getDeclaredField("mDividerViewWidth");
            Field fBgRect = paramsClass.getDeclaredField("mBgRect");
            for (Field f : new Field[]{
                    fIconCount, fDivCount, fPadHor, fPadVer, fIconSize, fItemW,
                    fItemH, fMinPadHor, fDivW, fDivH, fDivViewW, fBgRect}) {
                f.setAccessible(true);
            }

            module.hook(updateMethod).intercept(chain -> {
                Object nativeResult = chain.proceed();
                DockStyleConfig cfg = currentConfig(store);
                if (nativeResult == null || cfg.isDefault()) return nativeResult;
                try {
                    Object helper = chain.getThisObject();
                    Context context = (Context) contextField.get(helper);
                    if (context == null) return nativeResult;
                    int screenWidth = screenWidthField.getInt(helper);
                    float density = context.getResources().getDisplayMetrics().density;
                    boolean portrait = context.getResources().getConfiguration().orientation
                            == Configuration.ORIENTATION_PORTRAIT;

                    int iconCount = fIconCount.getInt(nativeResult);
                    int divCount = fDivCount.getInt(nativeResult);
                    float nativePadHor = fPadHor.getFloat(nativeResult);
                    float padVer = fPadVer.getFloat(nativeResult);
                    float iconSize = fIconSize.getFloat(nativeResult);
                    float itemH = fItemH.getFloat(nativeResult);
                    int minPadHor = fMinPadHor.getInt(nativeResult);
                    int nativeDivW = fDivW.getInt(nativeResult);
                    int nativeDivH = fDivH.getInt(nativeResult);
                    Rect nativeBg = (Rect) fBgRect.get(nativeResult);

                    int divW = cfg.dividerWidthDp() > 0
                            ? cfg.resolvedDividerWidthPx(nativeDivW, density) : nativeDivW;
                    int divH = cfg.resolvedDividerHeightPx(nativeDivH);

                    // Infer native inline QSB width from native total width & bgRect when present.
                    float nativeItemW = fItemW.getFloat(nativeResult);
                    int nativeDivViewW = fDivViewW.getInt(nativeResult);
                    float nativeItemsTotal = iconCount * nativeItemW
                            + divCount * nativeDivViewW + nativePadHor * 2.0f;
                    int inferredQsbW = 0;
                    if (nativeBg != null && nativeBg.width() > 0) {
                        int delta = Math.round(nativeBg.width() - nativeItemsTotal);
                        if (delta > 0) inferredQsbW = delta;
                    }

                    float padHor = cfg.adjustedIconPaddingHor(
                            nativePadHor, iconSize, iconCount, divCount,
                            divW, inferredQsbW, screenWidth, portrait, density);
                    float itemW = iconSize + padHor * 2.0f;
                    int divViewW = Math.round(padHor) * 2 + divW;

                    float totalWidth = iconCount * itemW + divCount * divViewW
                            + padHor * 2.0f + inferredQsbW;
                    int left = Math.max(0, (int) ((screenWidth - totalWidth) / 2.0f));
                    int top = nativeBg != null ? nativeBg.top : 0;
                    int bottom = nativeBg != null ? nativeBg.bottom : (int) itemH;
                    Rect bgRect = new Rect(left, top, Math.max(left, screenWidth - left), bottom);

                    return paramsCtor.newInstance(
                            iconCount, divCount, padHor, padVer,
                            iconSize, itemW, itemH, minPadHor,
                            divW, divH, divViewW, bgRect);
                } catch (Throwable error) {
                    module.log(Log.WARN, TAG, "dock spacing override failed: " + error);
                    return nativeResult;
                }
            });

            module.log(Log.INFO, TAG, "dock spacing hook installed (HotseatResizeHelper)");
        } catch (Throwable error) {
            module.log(Log.WARN, TAG, "dock spacing hook unavailable: " + error);
        }
    }

    private static void installDividerViewHook(
            XposedModule module, ClassLoader loader, ModuleConfigStore store) {
        try {
            Class<?> dividerClass = Class.forName(
                    "com.android.launcher3.hotseat.HotseatDividerView", false, loader);
            Field innerDividerField = HookSymbols.field(
                    dividerClass, "divider", View.class, false, false);
            Method updateBg = HookSymbols.method(dividerClass, "updateDividerBg",
                    void.class, false, false, boolean.class, boolean.class);
            Method onLayout = HookSymbols.method(dividerClass, "onLayout",
                    void.class, false, false, boolean.class, int.class, int.class, int.class, int.class);

            module.hook(updateBg).intercept(chain -> {
                Object result = chain.proceed();
                applyDividerStyle(module, (View) chain.getThisObject(), innerDividerField, store);
                return result;
            });

            module.hook(onLayout).intercept(chain -> {
                Object result = chain.proceed();
                Object self = chain.getThisObject();
                if (dividerClass.isInstance(self)) {
                    applyDividerStyle(module, (View) self, innerDividerField, store);
                }
                return result;
            });

            module.log(Log.INFO, TAG, "dock divider hook installed (HotseatDividerView)");
        } catch (Throwable error) {
            module.log(Log.WARN, TAG, "dock divider hook unavailable: " + error);
        }
    }

    private static void applyDividerStyle(
            XposedModule module,
            View dividerContainer,
            Field innerDividerField,
            ModuleConfigStore store) {
        DockStyleConfig cfg = currentConfig(store);
        if (dividerContainer == null || cfg.isDefault()) return;
        try {
            View inner = (View) innerDividerField.get(dividerContainer);
            if (inner == null) return;
            if (!cfg.dividerEnabled()) {
                if (inner.getVisibility() != View.GONE) {
                    inner.setVisibility(View.GONE);
                }
                return;
            }
            if (inner.getVisibility() != View.VISIBLE) {
                inner.setVisibility(View.VISIBLE);
            }
            float density = dividerContainer.getResources().getDisplayMetrics().density;
            inner.setTranslationY(cfg.resolvedDividerOffsetYPx(density));

            ViewGroup.LayoutParams lp = inner.getLayoutParams();
            if (lp != null && cfg.dividerWidthDp() > 0) {
                int targetW = cfg.resolvedDividerWidthPx(lp.width, density);
                if (lp.width != targetW) {
                    lp.width = targetW;
                    inner.setLayoutParams(lp);
                }
            }

            if (cfg.dividerCustomColor()) {
                int w = lp != null && lp.width > 0 ? lp.width : inner.getWidth();
                float radius = w > 0 ? w / 2.0f : 4f * density;
                GradientDrawable bg = new GradientDrawable();
                bg.setShape(GradientDrawable.RECTANGLE);
                bg.setColor(cfg.dividerColorArgb());
                bg.setCornerRadius(radius);
                inner.setBackground(bg);
            }
        } catch (Throwable error) {
            module.log(Log.WARN, TAG, "dock divider style apply failed: " + error);
        }
    }
}
