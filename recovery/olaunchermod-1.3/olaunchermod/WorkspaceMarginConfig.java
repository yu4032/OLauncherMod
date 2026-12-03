package com.yu4032.olaunchermod;

import java.util.Arrays;

/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
final class WorkspaceMarginConfig {
    static final int BOTTOM = 2;
    static final WorkspaceMarginConfig DEFAULT = new WorkspaceMarginConfig(new int[3], new int[3], null);
    static final int HORIZONTAL = 0;
    static final int LIMIT_DP = 600;
    static final int TOP = 1;
    private final int[] landscape;
    private final int[] legacyEdges;
    private final int[] portrait;

    private WorkspaceMarginConfig(int[] landscape, int[] portrait, int[] legacyEdges) {
        this.landscape = (int[]) landscape.clone();
        this.portrait = (int[]) portrait.clone();
        this.legacyEdges = legacyEdges == null ? null : (int[]) legacyEdges.clone();
    }

    static WorkspaceMarginConfig parse(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("missing margin settings");
        }
        String[] values = text.trim().split("\\s+");
        if (values.length != 4 && values.length != 6) {
            throw new IllegalArgumentException("expected 4 (legacy) or 6 values");
        }
        int[] numbers = new int[values.length];
        for (int i = 0; i < numbers.length; i += TOP) {
            numbers[i] = Integer.parseInt(values[i]);
            if (numbers[i] < -600 || numbers[i] > LIMIT_DP) {
                throw new IllegalArgumentException("margin outside -600..600 dp");
            }
        }
        int i2 = numbers.length;
        if (i2 == 6) {
            return new WorkspaceMarginConfig(Arrays.copyOfRange(numbers, 0, 3), Arrays.copyOfRange(numbers, 3, 6), null);
        }
        int horizontal = Math.round((numbers[0] + numbers[BOTTOM]) / 2.0f);
        int[] current = {horizontal, numbers[TOP], numbers[3]};
        return new WorkspaceMarginConfig(current, current, numbers);
    }

    String serialize() {
        return this.legacyEdges != null ? join(this.legacyEdges) : join(this.landscape) + " " + join(this.portrait);
    }

    private static String join(int[] values) {
        StringBuilder result = new StringBuilder();
        int length = values.length;
        for (int i = 0; i < length; i += TOP) {
            int value = values[i];
            if (result.length() > 0) {
                result.append(' ');
            }
            result.append(value);
        }
        return result.toString();
    }

    int get(boolean portraitMode, int axis) {
        if (axis < 0 || axis > BOTTOM) {
            throw new IllegalArgumentException("axis");
        }
        return (portraitMode ? this.portrait : this.landscape)[axis];
    }

    boolean isLegacy() {
        return this.legacyEdges != null;
    }

    boolean isLegacyAsymmetric() {
        return (this.legacyEdges == null || this.legacyEdges[0] == this.legacyEdges[BOTTOM]) ? false : true;
    }

    WorkspaceMarginConfig with(boolean portraitMode, int axis, int value) {
        if (axis < 0 || axis > BOTTOM || value < -600 || value > LIMIT_DP) {
            throw new IllegalArgumentException("invalid margin setting");
        }
        int[] nextL = (int[]) this.landscape.clone();
        int[] nextP = (int[]) this.portrait.clone();
        (portraitMode ? nextP : nextL)[axis] = value;
        return new WorkspaceMarginConfig(nextL, nextP, null);
    }

    WorkspaceMarginConfig resetOrientation(boolean portraitMode) {
        return new WorkspaceMarginConfig(portraitMode ? this.landscape : new int[3], portraitMode ? new int[3] : this.portrait, null);
    }

    boolean isDefault() {
        if (this.legacyEdges != null) {
            int[] iArr = this.legacyEdges;
            int length = iArr.length;
            for (int i = 0; i < length; i += TOP) {
                int n = iArr[i];
                if (n != 0) {
                    return false;
                }
            }
            return true;
        }
        int[] iArr2 = this.landscape;
        int length2 = iArr2.length;
        for (int i2 = 0; i2 < length2; i2 += TOP) {
            int n2 = iArr2[i2];
            if (n2 != 0) {
                return false;
            }
        }
        int[] iArr3 = this.portrait;
        int length3 = iArr3.length;
        for (int i3 = 0; i3 < length3; i3 += TOP) {
            int n3 = iArr3[i3];
            if (n3 != 0) {
                return false;
            }
        }
        return true;
    }

    int[] adjust(int[] nativePx, float density, int widthPx, int heightPx, boolean portraitMode) {
        int[] axes;
        if (nativePx == null || nativePx.length != 4) {
            throw new IllegalArgumentException("expected four native paddings");
        }
        int[] result = (int[]) nativePx.clone();
        if (isDefault()) {
            return result;
        }
        float density2 = density <= 0.0f ? 1.0f : density;
        if (this.legacyEdges != null) {
            axes = this.legacyEdges;
        } else {
            int[] axes2 = portraitMode ? this.portrait : this.landscape;
            axes = new int[]{axes2[0], axes2[TOP], axes2[0], axes2[BOTTOM]};
        }
        for (int i = 0; i < result.length; i += TOP) {
            long candidate = ((long) nativePx[i]) + ((long) Math.round(axes[i] * density2));
            result[i] = (int) Math.max(0L, Math.min(candidate, 2147483647L));
        }
        limitAxis(result, 0, BOTTOM, widthPx);
        limitAxis(result, TOP, 3, heightPx);
        return result;
    }

    private static void limitAxis(int[] result, int first, int second, int viewport) {
        if (viewport <= 0) {
            return;
        }
        int maxTotal = (int) (viewport * 0.72f);
        long sum = ((long) result[first]) + ((long) result[second]);
        if (sum <= maxTotal) {
            return;
        }
        if (maxTotal <= 0) {
            result[second] = 0;
            result[first] = 0;
        } else {
            result[first] = (int) (((long) (result[first] * maxTotal)) / sum);
            result[second] = maxTotal - result[first];
        }
    }
}
