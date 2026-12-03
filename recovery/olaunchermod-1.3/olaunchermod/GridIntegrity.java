package com.yu4032.olaunchermod;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
final class GridIntegrity {

    static final class Placement {
        final int portraitX;
        final int portraitY;
        final int screen;
        final int spanX;
        final int spanY;
        final int x;
        final int y;

        Placement(int screen, int x, int y, int spanX, int spanY, int portraitX, int portraitY) {
            this.screen = screen;
            this.x = x;
            this.y = y;
            this.spanX = spanX;
            this.spanY = spanY;
            this.portraitX = portraitX;
            this.portraitY = portraitY;
        }
    }

    private static boolean inside(int x, int y, int width, int height, int cols, int rows) {
        return x >= 0 && y >= 0 && width > 0 && height > 0 && width <= cols && height <= rows && x <= cols - width && y <= rows - height;
    }

    private static boolean occupy(Set<String> cells, int screen, int x, int y, int w, int h) {
        for (int dx = 0; dx < w; dx++) {
            for (int dy = 0; dy < h; dy++) {
                if (!cells.add(screen + ":" + (x + dx) + ":" + (y + dy))) {
                    return false;
                }
            }
        }
        return true;
    }

    static boolean canPreserveExpansion(int oldCols, int oldRows, int newCols, int newRows, List<Placement> placements) {
        newCols = newCols;
        newRows = newRows;
        if (oldCols < 1 || oldRows < 1 || newCols < oldCols || newRows < oldRows || ((oldCols == newCols && oldRows == newRows) || placements == null)) {
            return false;
        }
        Set<String> horizontal = new HashSet<>();
        Set<String> vertical = new HashSet<>();
        for (Placement p : placements) {
            if (p.screen >= 0 && inside(p.x, p.y, p.spanX, p.spanY, newCols, newRows)) {
                if (occupy(horizontal, p.screen, p.x, p.y, p.spanX, p.spanY)) {
                    if (p.portraitX != -1 || p.portraitY != -1) {
                        if (inside(p.portraitX, p.portraitY, p.spanX, p.spanY, newRows, newCols)) {
                            Set<String> vertical2 = vertical;
                            if (occupy(vertical2, p.screen, p.portraitX, p.portraitY, p.spanX, p.spanY)) {
                                vertical = vertical2;
                            }
                        }
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    static boolean shouldRetainRejectedItem(String reason, int container, int x, int y, int spanX, int spanY, int cols, int rows) {
        return "Item position overlap".equals(reason) && container == -100 && inside(x, y, spanX, spanY, cols, rows);
    }

    static boolean shouldRetainWidgetLoaderRow(int container, int itemType, String reason, boolean customGridEnabled) {
        if (customGridEnabled && container == -100 && reason != null && (itemType == 5 || itemType == 99)) {
            return reason.startsWith("Item position overlap") || reason.startsWith("Widget has invalid size") || reason.startsWith("Unrestored widget removed") || reason.startsWith("Deleting widget that isn't installed anymore");
        }
        return false;
    }

    static int[] canonicalLoaderBounds(int configuredColumns, int configuredRows, int nativeColumns, int nativeRows) {
        if (configuredColumns >= 1 && configuredRows >= 1) {
            return new int[]{configuredColumns, configuredRows};
        }
        return new int[]{nativeColumns, nativeRows};
    }

    static boolean isCanonicalMigrationTarget(int configuredColumns, int configuredRows, int targetColumns, int targetRows) {
        return configuredColumns > 0 && configuredRows > 0 && configuredColumns == targetColumns && configuredRows == targetRows;
    }

    private GridIntegrity() {
    }
}
