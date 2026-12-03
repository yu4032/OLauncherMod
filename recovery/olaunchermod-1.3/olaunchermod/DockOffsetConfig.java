package com.yu4032.olaunchermod;

/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
final class DockOffsetConfig {
    static final DockOffsetConfig DEFAULT = new DockOffsetConfig(0, 0);
    static final int LIMIT_DP = 300;
    private final int landscapeDp;
    private final int portraitDp;

    private DockOffsetConfig(int landscapeDp, int portraitDp) {
        this.landscapeDp = landscapeDp;
        this.portraitDp = portraitDp;
    }

    static DockOffsetConfig of(int landscapeDp, int portraitDp) {
        validate(landscapeDp);
        validate(portraitDp);
        return new DockOffsetConfig(landscapeDp, portraitDp);
    }

    static DockOffsetConfig parse(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("missing dock offset settings");
        }
        String[] values = text.trim().split("\\s+");
        if (values.length != 2) {
            throw new IllegalArgumentException("expected 2 values: landscape_dp portrait_dp");
        }
        int land = Integer.parseInt(values[0]);
        int port = Integer.parseInt(values[1]);
        validate(land);
        validate(port);
        return new DockOffsetConfig(land, port);
    }

    private static void validate(int value) {
        if (value < -300 || value > LIMIT_DP) {
            throw new IllegalArgumentException("dock offset outside -300..300 dp");
        }
    }

    String serialize() {
        return this.landscapeDp + " " + this.portraitDp;
    }

    int get(boolean portraitMode) {
        return portraitMode ? this.portraitDp : this.landscapeDp;
    }

    DockOffsetConfig with(boolean portraitMode, int value) {
        validate(value);
        if (portraitMode) {
            return new DockOffsetConfig(this.landscapeDp, value);
        }
        return new DockOffsetConfig(value, this.portraitDp);
    }

    DockOffsetConfig resetOrientation(boolean portraitMode) {
        if (portraitMode) {
            return new DockOffsetConfig(this.landscapeDp, 0);
        }
        return new DockOffsetConfig(0, this.portraitDp);
    }

    boolean isDefault() {
        return this.landscapeDp == 0 && this.portraitDp == 0;
    }

    int adjustBottomMargin(int nativeBottomPx, float density, int dockHeightPx, int containerHeightPx, boolean portraitMode) {
        int maxBottom;
        int offsetDp = get(portraitMode);
        if (offsetDp == 0) {
            return nativeBottomPx;
        }
        if (density <= 0.0f) {
            density = 1.0f;
        }
        int deltaPx = Math.round(offsetDp * density);
        int candidate = nativeBottomPx - deltaPx;
        int minBottom = -Math.round(dockHeightPx > 0 ? dockHeightPx * 0.5f : 60.0f * density);
        if (containerHeightPx > 0) {
            maxBottom = Math.max(nativeBottomPx, Math.round(containerHeightPx * 0.45f));
        } else {
            maxBottom = Integer.MAX_VALUE;
        }
        return Math.max(minBottom, Math.min(maxBottom, candidate));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DockOffsetConfig)) {
            return false;
        }
        DockOffsetConfig that = (DockOffsetConfig) other;
        return this.landscapeDp == that.landscapeDp && this.portraitDp == that.portraitDp;
    }

    public int hashCode() {
        return (this.landscapeDp * 31) + this.portraitDp;
    }
}
