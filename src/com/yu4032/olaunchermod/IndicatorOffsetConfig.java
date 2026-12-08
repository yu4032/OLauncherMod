package com.yu4032.olaunchermod;

/**
 * Per-orientation vertical offset (dp) for ColorOS Launcher workspace page indicator
 * ({@code OplusPageIndicator}). Positive values shift the indicator downward (reduce
 * bottomMargin); negative values shift it upward (increase bottomMargin). Zero keeps
 * native geometry untouched. Landscape and portrait settings are independent.
 */
final class IndicatorOffsetConfig {
    static final String FILE_NAME = "launcher_indicator_offset";
    static final int LIMIT_DP = 300;
    static final IndicatorOffsetConfig DEFAULT = new IndicatorOffsetConfig(0, 0);

    private final int landscapeDp;
    private final int portraitDp;

    private IndicatorOffsetConfig(int landscapeDp, int portraitDp) {
        this.landscapeDp = landscapeDp;
        this.portraitDp = portraitDp;
    }

    static IndicatorOffsetConfig of(int landscapeDp, int portraitDp) {
        validate(landscapeDp);
        validate(portraitDp);
        return new IndicatorOffsetConfig(landscapeDp, portraitDp);
    }

    static IndicatorOffsetConfig parse(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("missing indicator offset settings");
        }
        String[] values = text.trim().split("\\s+");
        if (values.length != 2) {
            throw new IllegalArgumentException("expected 2 values: landscape_dp portrait_dp");
        }
        int land = Integer.parseInt(values[0]);
        int port = Integer.parseInt(values[1]);
        validate(land);
        validate(port);
        return new IndicatorOffsetConfig(land, port);
    }

    private static void validate(int value) {
        if (value < -LIMIT_DP || value > LIMIT_DP) {
            throw new IllegalArgumentException("indicator offset outside -300..300 dp");
        }
    }

    String serialize() {
        return landscapeDp + " " + portraitDp;
    }

    int get(boolean portraitMode) {
        return portraitMode ? portraitDp : landscapeDp;
    }

    IndicatorOffsetConfig with(boolean portraitMode, int value) {
        validate(value);
        return portraitMode
                ? new IndicatorOffsetConfig(landscapeDp, value)
                : new IndicatorOffsetConfig(value, portraitDp);
    }

    IndicatorOffsetConfig resetOrientation(boolean portraitMode) {
        return portraitMode
                ? new IndicatorOffsetConfig(landscapeDp, 0)
                : new IndicatorOffsetConfig(0, portraitDp);
    }

    boolean isDefault() {
        return landscapeDp == 0 && portraitDp == 0;
    }

    /**
     * Computes adjusted FrameLayout bottomMargin in pixels for the active orientation.
     * Positive dp moves the page indicator down (reduces bottomMargin); negative dp moves it up.
     */
    int adjustBottomMargin(int nativeBottomPx, float density, int indicatorHeightPx,
            int containerHeightPx, boolean portraitMode) {
        int offsetDp = get(portraitMode);
        if (offsetDp == 0) return nativeBottomPx;
        int deltaPx = Math.round(offsetDp * density);
        int candidate = nativeBottomPx - deltaPx;
        if (candidate < 0) candidate = 0;
        if (containerHeightPx > 0) {
            int maxBottom = Math.max(0, containerHeightPx - Math.max(0, indicatorHeightPx));
            if (candidate > maxBottom) candidate = maxBottom;
        }
        return candidate;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof IndicatorOffsetConfig that)) return false;
        return landscapeDp == that.landscapeDp && portraitDp == that.portraitDp;
    }

    @Override
    public int hashCode() {
        return 31 * landscapeDp + portraitDp;
    }

    @Override
    public String toString() {
        return "IndicatorOffsetConfig[land=" + landscapeDp + ", port=" + portraitDp + "]";
    }
}
