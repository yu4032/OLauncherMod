package com.yu4032.olaunchermod;

/**
 * Custom appearance settings for the bottom gesture handle (pill) across
 * ColorOS Launcher's {@code StashedHandleView} and SystemUI's
 * {@code OplusNavigationHandle} / {@code NavigationHandle}.
 */
public record GestureBarConfig(
        boolean enabled,
        int appAlphaPercent,
        int homeAlphaPercent,
        int widthDp,
        int heightDp,
        int offsetYDp
) {
    static final String FILE_NAME = "launcher_gesture_bar";
    static final int MIN_WIDTH_DP = 40;
    static final int MAX_WIDTH_DP = 360;
    static final int MIN_HEIGHT_DP = 1;
    static final int MAX_HEIGHT_DP = 16;
    static final int OFFSET_LIMIT_DP = 30;

    public static final GestureBarConfig DEFAULT =
            new GestureBarConfig(false, 100, 100, 0, 0, 0);

    public GestureBarConfig {
        appAlphaPercent = clamp(appAlphaPercent, 0, 100);
        homeAlphaPercent = clamp(homeAlphaPercent, 0, 100);
        widthDp = widthDp <= 0 ? 0 : clamp(widthDp, MIN_WIDTH_DP, MAX_WIDTH_DP);
        heightDp = heightDp <= 0 ? 0 : clamp(heightDp, MIN_HEIGHT_DP, MAX_HEIGHT_DP);
        offsetYDp = clamp(offsetYDp, -OFFSET_LIMIT_DP, OFFSET_LIMIT_DP);
    }

    public static GestureBarConfig parse(String raw) {
        if (raw == null || raw.trim().isEmpty()) return DEFAULT;
        String[] parts = raw.trim().split("\\s+");
        if (parts.length != 6) {
            throw new IllegalArgumentException("expected 6 gesture bar fields");
        }
        boolean enabled = "1".equals(parts[0]);
        int appAlpha = Integer.parseInt(parts[1]);
        int homeAlpha = Integer.parseInt(parts[2]);
        int width = Integer.parseInt(parts[3]);
        int height = Integer.parseInt(parts[4]);
        int offsetY = Integer.parseInt(parts[5]);
        return new GestureBarConfig(enabled, appAlpha, homeAlpha, width, height, offsetY);
    }

    public String serialize() {
        return (enabled ? "1" : "0") + " "
                + appAlphaPercent + " "
                + homeAlphaPercent + " "
                + widthDp + " "
                + heightDp + " "
                + offsetYDp;
    }

    public float alphaFactor(boolean onHome) {
        if (!enabled) return 1.0f;
        int pct = onHome ? homeAlphaPercent : appAlphaPercent;
        return pct / 100.0f;
    }

    public int resolvedWidthPx(int nativeWidthPx, float density) {
        if (!enabled || widthDp <= 0) return nativeWidthPx;
        float d = density > 0 ? density : 1.0f;
        return Math.max(1, Math.round(widthDp * d));
    }

    public int resolvedHeightPx(int nativeHeightPx, float density) {
        if (!enabled || heightDp <= 0) return nativeHeightPx;
        float d = density > 0 ? density : 1.0f;
        return Math.max(1, Math.round(heightDp * d));
    }

    public int offsetYPx(float density) {
        if (!enabled || offsetYDp == 0) return 0;
        float d = density > 0 ? density : 1.0f;
        return Math.round(offsetYDp * d);
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }
}
