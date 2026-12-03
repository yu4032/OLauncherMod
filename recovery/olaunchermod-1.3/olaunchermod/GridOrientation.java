package com.yu4032.olaunchermod;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.view.Display;

/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
final class GridOrientation {
    static int[] current(Context context, int landscapeColumns, int landscapeRows, int nativeColumns, int nativeRows) {
        int width;
        int height;
        int orientation;
        int width2 = 0;
        int height2 = 0;
        int orientation2 = 0;
        if (context == null) {
            width = 0;
            height = 0;
            orientation = 0;
        } else {
            try {
                DisplayManager manager = (DisplayManager) context.getSystemService("display");
                Display display = manager != null ? manager.getDisplay(0) : null;
                if (display != null) {
                    Point realSize = new Point();
                    display.getRealSize(realSize);
                    width2 = realSize.x;
                    height2 = realSize.y;
                }
            } catch (Throwable th) {
            }
            try {
                orientation2 = context.getResources().getConfiguration().orientation;
            } catch (Throwable th2) {
            }
            width = width2;
            height = height2;
            orientation = orientation2;
        }
        return GridOrientationPolicy.resolve(landscapeColumns, landscapeRows, width, height, orientation, nativeColumns, nativeRows);
    }

    private GridOrientation() {
    }
}
