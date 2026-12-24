package com.yu4032.olaunchermod;

/** Pixel geometry, independent of launcher classes and usable in host tests. */
final class FolderLayoutPolicy {
    private FolderLayoutPolicy() {}

    record Grid(int columns, int rows, int cellWidth, int cellHeight) {
        int capacity() { return columns * rows; }
        int visibleRows(int items) {
            return Math.max(1, Math.min(rows, 1 + (Math.max(1, items) - 1) / columns));
        }
    }

    static Grid fit(int wantedColumns, int nativeColumns, int nativeRows,
            int cellWidth, int cellHeight, int gapX, int gapY, int innerWidth,
            int innerHeight, int minCellWidth) {
        if (nativeColumns < 1 || nativeRows < 1 || cellWidth < 1 || cellHeight < 1
                || innerWidth < 1 || innerHeight < 1) return null;
        int minWidth = Math.min(cellWidth, Math.max(1, minCellWidth));
        int wanted = wantedColumns == 0 ? nativeColumns : wantedColumns;
        int columns = Math.max(1, Math.min(wanted, (innerWidth + gapX) / (minWidth + gapX)));
        int rows = Math.max(1, Math.min(nativeRows, (innerHeight + gapY) / (cellHeight + gapY)));
        return new Grid(columns, rows,
                Math.min(cellWidth, (innerWidth - (columns - 1) * gapX) / columns),
                Math.min(cellHeight, (innerHeight - (rows - 1) * gapY) / rows));
    }

    static int safeEdge(int available, int wanted, int minPanel) {
        return Math.min(wanted, Math.max(0, (available - minPanel) / 2));
    }

    static int clampPosition(int position, int start, int end, int size) {
        return Math.max(start, Math.min(position, end - size));
    }
}
