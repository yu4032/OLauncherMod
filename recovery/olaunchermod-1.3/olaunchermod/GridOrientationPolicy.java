package com.yu4032.olaunchermod;

/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
final class GridOrientationPolicy {
    static final int LANDSCAPE = 2;
    static final int PORTRAIT = 1;

    static int[] resolve(int landscapeColumns, int landscapeRows, int displayWidth, int displayHeight, int configOrientation, int nativeColumns, int nativeRows) {
        boolean portrait;
        if (landscapeColumns <= 0 || landscapeRows <= 0) {
            return new int[]{nativeColumns, nativeRows};
        }
        if (displayWidth > 0 && displayHeight > 0 && displayWidth != displayHeight) {
            portrait = displayHeight > displayWidth ? PORTRAIT : false;
        } else if (configOrientation == PORTRAIT) {
            portrait = true;
        } else if (configOrientation == LANDSCAPE) {
            portrait = false;
        } else {
            portrait = (nativeColumns <= 0 || nativeRows <= 0 || nativeColumns >= nativeRows) ? false : PORTRAIT;
        }
        if (portrait) {
            return new int[]{landscapeRows, landscapeColumns};
        }
        return new int[]{landscapeColumns, landscapeRows};
    }

    private GridOrientationPolicy() {
    }
}
