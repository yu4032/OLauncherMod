package com.yu4032.olaunchermod;

import java.util.Locale;

/**
 * Per-orientation Dock icon spacing offset (dp) and Dock divider appearance
 * settings for ColorOS Launcher's {@code HotseatResizeHelper} and
 * {@code HotseatDividerView} (both Home Hotseat and in-app Taskbar).
 */
public record DockStyleConfig(
        int landscapeSpacingDp,
        int portraitSpacingDp,
        boolean dividerEnabled,
        int dividerWidthDp,
        int dividerHeightPercent,
        int dividerOffsetYDp,
        boolean dividerCustomColor,
        int dividerColorArgb
) {
    static final String FILE_NAME = "launcher_dock_style";
    static final int MIN_SPACING_DP = -20;
    static final int MAX_SPACING_DP = 60;
    static final int MAX_DIVIDER_WIDTH_DP = 24;
    static final int MIN_DIVIDER_HEIGHT_PERCENT = 10;
    static final int MAX_DIVIDER_HEIGHT_PERCENT = 200;
    static final int MAX_DIVIDER_OFFSET_Y_DP = 40;
    static final int DEFAULT_DIVIDER_COLOR = 0x80FFFFFF;

    public static final DockStyleConfig DEFAULT = new DockStyleConfig(
            0, 0, true, 0, 100, 0, false, DEFAULT_DIVIDER_COLOR);

    public DockStyleConfig {
        landscapeSpacingDp = clamp(landscapeSpacingDp, MIN_SPACING_DP, MAX_SPACING_DP);
        portraitSpacingDp = clamp(portraitSpacingDp, MIN_SPACING_DP, MAX_SPACING_DP);
        dividerWidthDp = dividerWidthDp <= 0 ? 0 : clamp(dividerWidthDp, 1, MAX_DIVIDER_WIDTH_DP);
        dividerHeightPercent = clamp(
                dividerHeightPercent, MIN_DIVIDER_HEIGHT_PERCENT, MAX_DIVIDER_HEIGHT_PERCENT);
        dividerOffsetYDp = clamp(
                dividerOffsetYDp, -MAX_DIVIDER_OFFSET_Y_DP, MAX_DIVIDER_OFFSET_Y_DP);
    }

    public static DockStyleConfig parse(String raw) {
        if (raw == null || raw.trim().isEmpty()) return DEFAULT;
        String[] parts = raw.trim().split("\\s+");
        if (parts.length != 8) {
            throw new IllegalArgumentException("expected 8 dock style fields");
        }
        int landSpacing = Integer.parseInt(parts[0]);
        int portSpacing = Integer.parseInt(parts[1]);
        boolean divEnabled = "1".equals(parts[2]);
        int divWidth = Integer.parseInt(parts[3]);
        int divHeightPct = Integer.parseInt(parts[4]);
        int divOffsetY = Integer.parseInt(parts[5]);
        boolean customColor = "1".equals(parts[6]);
        int argb = (int) Long.parseLong(parts[7], 16);
        return new DockStyleConfig(
                landSpacing, portSpacing, divEnabled, divWidth,
                divHeightPct, divOffsetY, customColor, argb);
    }

    public String serialize() {
        return landscapeSpacingDp + " "
                + portraitSpacingDp + " "
                + (dividerEnabled ? "1" : "0") + " "
                + dividerWidthDp + " "
                + dividerHeightPercent + " "
                + dividerOffsetYDp + " "
                + (dividerCustomColor ? "1" : "0") + " "
                + String.format(Locale.ROOT, "%08X", dividerColorArgb);
    }

    public boolean isDefault() {
        return equals(DEFAULT);
    }

    public int spacingDp(boolean portrait) {
        return portrait ? portraitSpacingDp : landscapeSpacingDp;
    }

    public DockStyleConfig withSpacing(boolean portrait, int dp) {
        return portrait
                ? new DockStyleConfig(landscapeSpacingDp, dp, dividerEnabled, dividerWidthDp,
                        dividerHeightPercent, dividerOffsetYDp, dividerCustomColor, dividerColorArgb)
                : new DockStyleConfig(dp, portraitSpacingDp, dividerEnabled, dividerWidthDp,
                        dividerHeightPercent, dividerOffsetYDp, dividerCustomColor, dividerColorArgb);
    }

    public int resolvedDividerWidthPx(int nativeWidthPx, float density) {
        if (dividerWidthDp <= 0) return nativeWidthPx;
        float d = density > 0 ? density : 1.0f;
        return Math.max(1, Math.round(dividerWidthDp * d));
    }

    public int resolvedDividerHeightPx(int nativeHeightPx) {
        if (nativeHeightPx <= 0 || dividerHeightPercent == 100) return nativeHeightPx;
        return Math.max(1, Math.round(nativeHeightPx * (dividerHeightPercent / 100.0f)));
    }

    public int resolvedDividerOffsetYPx(float density) {
        if (dividerOffsetYDp == 0) return 0;
        float d = density > 0 ? density : 1.0f;
        return Math.round(dividerOffsetYDp * d);
    }

    /**
     * Computes adjusted horizontal padding around each Dock item/divider so
     * positive spacing widens gaps and negative spacing tightens them, while
     * keeping padding non-negative and fitting within {@code screenWidthPx}.
     */
    public float adjustedIconPaddingHor(
            float nativePaddingHor,
            float iconSize,
            int iconCount,
            int dividerCount,
            int dividerWidthPx,
            int qsbWidthPx,
            int screenWidthPx,
            boolean portrait,
            float density) {
        int dp = spacingDp(portrait);
        if (dp == 0) return nativePaddingHor;
        float d = density > 0 ? density : 1.0f;
        float deltaPerSide = (dp * d) / 2.0f;
        float candidate = Math.max(0f, nativePaddingHor + deltaPerSide);

        if (screenWidthPx > 0 && iconCount > 0) {
            float fixed = iconCount * iconSize + dividerCount * dividerWidthPx + qsbWidthPx;
            int paddingSides = 2 * iconCount + 2 * dividerCount + 2;
            float maxPadding = (screenWidthPx - fixed) / paddingSides;
            if (maxPadding >= 0f && candidate > maxPadding) {
                candidate = maxPadding;
            }
        }
        return candidate;
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }
}
