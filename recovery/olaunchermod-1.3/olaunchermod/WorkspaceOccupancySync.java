package com.yu4032.olaunchermod;

import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
final class WorkspaceOccupancySync {
    private WorkspaceOccupancySync() {
    }

    static String afterGridReset(Object cell, ClassLoader loader) throws Exception {
        Class<?> base = Class.forName("com.android.launcher3.CellLayout", false, loader);
        Field dragging = HookSymbols.field(base, "mDragging", Boolean.TYPE, false, false);
        if (dragging.getBoolean(cell)) {
            return "skipped active drag";
        }
        Method dirty = HookSymbols.method(base, "isItemPlacementDirty", Boolean.TYPE, false, false, new Class[0]);
        if (Boolean.TRUE.equals(dirty.invoke(cell, new Object[0]))) {
            return "skipped active reorder preview";
        }
        int columns = ((Number) HookSymbols.method(base, "getCountX", Integer.TYPE, false, false, new Class[0]).invoke(cell, new Object[0])).intValue();
        int rows = ((Number) HookSymbols.method(base, "getCountY", Integer.TYPE, false, false, new Class[0]).invoke(cell, new Object[0])).intValue();
        ViewGroup views = (ViewGroup) HookSymbols.method(base, "getShortcutsAndWidgets", Class.forName("com.android.launcher3.ShortcutAndWidgetContainer", false, loader), false, false, new Class[0]).invoke(cell, new Object[0]);
        Class<?> lpClass = Class.forName("com.android.launcher3.celllayout.CellLayoutLayoutParams", false, loader);
        Field cellX = HookSymbols.field(lpClass, "cellX", Integer.TYPE, false, false);
        Field cellY = HookSymbols.field(lpClass, "cellY", Integer.TYPE, false, false);
        Field width = HookSymbols.field(lpClass, "cellHSpan", Integer.TYPE, false, false);
        Field height = HookSymbols.field(lpClass, "cellVSpan", Integer.TYPE, false, false);
        Field locked = HookSymbols.field(lpClass, "isLockedToGrid", Boolean.TYPE, false, false);
        List<WorkspaceOccupancy.Region> regions = new ArrayList<>();
        int i = 0;
        while (true) {
            Field dragging2 = dragging;
            if (i < views.getChildCount()) {
                View view = views.getChildAt(i);
                Object params = view.getLayoutParams();
                if (!lpClass.isInstance(params)) {
                    throw new IllegalStateException("workspace child has unsupported layout params");
                }
                if (locked.getBoolean(params)) {
                    regions.add(new WorkspaceOccupancy.Region(cellX.getInt(params), cellY.getInt(params), width.getInt(params), height.getInt(params)));
                }
                i++;
                dragging = dragging2;
                views = views;
                lpClass = lpClass;
                cellX = cellX;
                cellY = cellY;
            } else {
                WorkspaceOccupancy.Snapshot snapshot = WorkspaceOccupancy.from(columns, rows, regions);
                Object nativeOccupied = HookSymbols.field(base, "mOccupied", Class.forName("com.android.launcher3.util.GridOccupancy", false, loader), false, false).get(cell);
                Object nativeTemporary = HookSymbols.field(base, "mTmpOccupied", nativeOccupied.getClass(), false, false).get(cell);
                boolean[][] normal = (boolean[][]) nativeOccupied.getClass().getField("cells").get(nativeOccupied);
                boolean[][] temporary = (boolean[][]) nativeTemporary.getClass().getField("cells").get(nativeTemporary);
                if (WorkspaceOccupancy.matches(normal, snapshot.cells) && WorkspaceOccupancy.matches(temporary, snapshot.cells)) {
                    return null;
                }
                WorkspaceOccupancy.restore(normal, temporary, snapshot);
                return "restored occupied + temporary " + columns + "x" + rows + ", bound children=" + snapshot.itemCount + ", existing overlaps=" + snapshot.overlapCount;
            }
        }
    }
}
