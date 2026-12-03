package com.yu4032.olaunchermod;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.widget.TextView;
import com.android.tools.r8.RecordTag;
import io.github.libxposed.api.XposedInterface;
import io.github.libxposed.api.XposedModule;
import io.github.libxposed.api.XposedModuleInterface;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Function;
import java.util.function.Predicate;

/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
public final class LauncherModule extends XposedModule {
    private static final String OPLUS_PREFS = "com.android.launcher_unique_shared_prefs";
    private static final String TAG = "OLauncherMod";
    private volatile boolean configInitialized;
    private volatile boolean freeModeQueryObserved;
    private boolean pendingStorageLogged;
    private volatile int requestedColumns;
    private volatile int requestedRows;
    private volatile ModuleConfigStore configStore = ModuleConfigStore.defaults();
    private volatile boolean keepEmptySlots = true;
    private volatile WorkspaceMarginConfig workspaceMargins = WorkspaceMarginConfig.DEFAULT;
    private volatile DockOffsetConfig dockOffset = DockOffsetConfig.DEFAULT;
    private volatile IndicatorActivityConfig indicatorActivity = IndicatorActivityConfig.DEFAULT;
    private volatile String lastMarginReport = "";
    private volatile String lastDockReport = "";
    private volatile String lastViewportReport = "";
    private volatile String lastRotationGridLog = "";
    private volatile String lastGridReport = "";
    private volatile String lastLoaderBoundsReport = "";
    private final ThreadLocal<Boolean> checkingStoredWorkspaceCells = new ThreadLocal<>();
    private final ThreadLocal<Boolean> migrationResetPending = new ThreadLocal<>();

    private void refresh() {
        if (this.configInitialized) {
            return;
        }
        synchronized (this) {
            if (this.configInitialized) {
                return;
            }
            ModuleConfigStore store = this.configStore;
            ModuleConfigStore.ReadResult indicatorResult = store.readFirstLine("launcher_indicator_activity");
            if (indicatorResult.line() != null) {
                this.indicatorActivity = IndicatorActivityConfig.parse(indicatorResult.line());
            } else if (indicatorResult.error() != null) {
                log(5, TAG, "indicator activity configuration read failed: " + indicatorResult.error());
            }
            ModuleConfigStore.ReadResult marginsResult = store.readFirstLine(RootBridge.MARGINS_FILE);
            if (marginsResult.line() != null) {
                try {
                    this.workspaceMargins = WorkspaceMarginConfig.parse(marginsResult.line());
                } catch (Exception error) {
                    log(6, TAG, "invalid workspace margins, retaining native geometry: " + error);
                    this.workspaceMargins = WorkspaceMarginConfig.DEFAULT;
                }
            } else if (marginsResult.error() != null) {
                log(5, TAG, "workspace margins read failed: " + marginsResult.error());
            }
            ModuleConfigStore.ReadResult dockResult = store.readFirstLine(RootBridge.DOCK_FILE);
            if (dockResult.line() != null) {
                try {
                    this.dockOffset = DockOffsetConfig.parse(dockResult.line());
                } catch (Exception error2) {
                    log(6, TAG, "invalid dock offset, retaining native geometry: " + error2);
                    this.dockOffset = DockOffsetConfig.DEFAULT;
                }
            } else if (dockResult.error() != null) {
                log(5, TAG, "dock offset read failed: " + dockResult.error());
            }
            ModuleConfigStore.ReadResult gridResult = store.readFirstLine(RootBridge.GRID_FILE);
            boolean gridLoaded = false;
            if (gridResult.line() != null) {
                try {
                    String[] parts = gridResult.line().trim().split("\\s+");
                    if (parts.length >= 2 && parts.length <= 3) {
                        int columns = Integer.parseInt(parts[0]);
                        int rows = Integer.parseInt(parts[1]);
                        if (columns >= 4 && columns <= 8 && rows >= 3 && rows <= 8) {
                            this.requestedColumns = columns;
                            this.requestedRows = rows;
                            this.keepEmptySlots = parts.length < 3 || !"0".equals(parts[2]);
                            gridLoaded = true;
                            log(4, TAG, "loaded grid " + columns + "x" + rows + " (keepEmpty=" + this.keepEmptySlots + ") from " + gridResult.sourceFile());
                        }
                    }
                } catch (Exception error3) {
                    log(5, TAG, "grid configuration parse failed: " + error3);
                }
            } else if (gridResult.error() != null) {
                log(5, TAG, "grid configuration read failed: " + gridResult.error());
            }
            if (gridLoaded || (gridResult.storageReady() && marginsResult.storageReady() && dockResult.storageReady() && indicatorResult.storageReady())) {
                this.configInitialized = true;
            } else if (!this.pendingStorageLogged) {
                this.pendingStorageLogged = true;
                log(5, TAG, "configuration storage not yet ready at boot; will retry loading custom grid on next hook");
            }
        }
    }

    private void synchronizeOplusGrid(Context context, ClassLoader loader) throws Exception {
        if (this.requestedColumns == 0 || this.requestedRows == 0) {
            return;
        }
        SharedPreferences prefs = context.getSharedPreferences(OPLUS_PREFS, 0);
        if (prefs.getInt("layout_cellcount_x", -1) == this.requestedColumns && prefs.getInt("layout_cellcount_y", -1) == this.requestedRows) {
            return;
        }
        Class<?> helper = HookSymbols.classByAnyName(loader, "zv5", "com.android.launcher.togglebar.LayoutSettingsHelper");
        String saveName = "zv5".equals(helper.getName()) ? "o" : "saveLayoutInfo";
        Method save = HookSymbols.method(helper, saveName, Void.TYPE, true, false, Context.class, Integer.TYPE, Integer.TYPE);
        save.invoke(null, context, Integer.valueOf(this.requestedColumns), Integer.valueOf(this.requestedRows));
        log(4, TAG, "persistent grid synchronized to " + this.requestedColumns + "x" + this.requestedRows);
    }

    private static int integer(Object object, String method) throws Exception {
        return ((Number) object.getClass().getMethod(method, new Class[0]).invoke(object, new Object[0])).intValue();
    }

    private static String string(Object object, String method) throws Exception {
        return (String) object.getClass().getMethod(method, new Class[0]).invoke(object, new Object[0]);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x01ed */
    /* JADX WARN: Bottom block not found for handler: all -> 0x0216 */
    /* JADX WARN: Code duplicated, block: B:141:0x020d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:? A[Catch: all -> 0x0216, SYNTHETIC, TRY_LEAVE, TryCatch #10 {, blocks: (B:108:0x0215, B:107:0x0212, B:104:0x020d), top: B:141:0x020d, inners: #9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean preserveExpansion(android.content.Context r41, java.lang.ClassLoader r42) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 688
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yu4032.olaunchermod.LauncherModule.preserveExpansion(android.content.Context, java.lang.ClassLoader):boolean");
    }

    private Context launcherContext(ClassLoader loader) {
        try {
            Class<?> app = Class.forName("com.android.common.LauncherApplication", false, loader);
            Object value = HookSymbols.field(app, "q", Context.class, true, false).get(null);
            if (value instanceof Context) {
                return (Context) value;
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    private int[] effectiveWorkspaceGrid(ClassLoader loader) {
        return effectiveWorkspaceGrid(launcherContext(loader), 0, 0);
    }

    private int[] effectiveWorkspaceGrid(Context context, int nativeColumns, int nativeRows) {
        return GridOrientation.current(context, this.requestedColumns, this.requestedRows, nativeColumns, nativeRows);
    }

    private void synchronizeIdpAxes(Object profile, ClassLoader loader) {
        if (this.requestedColumns <= 0 || this.requestedRows <= 0 || profile == null) {
            return;
        }
        try {
            int[] expected = effectiveWorkspaceGrid(loader);
            int actualX = integer(profile, "getNumColumns");
            int actualY = integer(profile, "getNumRows");
            if (actualX == expected[0] && actualY == expected[1]) {
                return;
            }
            Class<?> idp = Class.forName("com.android.launcher3.InvariantDeviceProfile", false, loader);
            HookSymbols.field(idp, "mNumColumns", Integer.TYPE, false, false).setInt(profile, expected[0]);
            HookSymbols.field(idp, "mNumRows", Integer.TYPE, false, false).setInt(profile, expected[1]);
            log(4, TAG, "corrected IDP orientation " + actualX + "x" + actualY + " -> " + expected[0] + "x" + expected[1]);
        } catch (Throwable error) {
            log(6, TAG, "IDP orientation correction failed: " + error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isWorkspaceCell(Object instance) {
        if (instance == null || !instance.getClass().getName().equals("com.android.launcher3.OplusCellLayout")) {
            return false;
        }
        try {
            return Boolean.TRUE.equals(instance.getClass().getMethod("isBelongToContainerType", Integer.TYPE).invoke(instance, 0));
        } catch (Throwable error) {
            log(5, TAG, "workspace type check failed: " + error);
            return false;
        }
    }

    private int[] actualGrid(Object cell) throws Exception {
        return new int[]{integer(cell, "getCountX"), integer(cell, "getCountY")};
    }

    private synchronized void recordGridState(Context context, String stage, ClassLoader loader, int actualX, int actualY) {
        try {
            File dir = context.getExternalFilesDir(null);
            if (dir == null) {
                return;
            }
            int[] effective = effectiveWorkspaceGrid(context, 0, 0);
            String value = "stage=" + stage + "\nconfigured_landscape=" + this.requestedColumns + "x" + this.requestedRows + "\nexpected_workspace=" + effective[0] + "x" + effective[1] + "\nactual_workspace=" + actualX + "x" + actualY + "\nmatch=" + (actualX == effective[0] && actualY == effective[1]) + "\n";
            String identity = effective[0] + "x" + effective[1] + "/" + actualX + "x" + actualY;
            if (identity.equals(this.lastGridReport)) {
                return;
            }
            this.lastGridReport = identity;
            FileOutputStream output = new FileOutputStream(new File(dir, "launcher_grid_status"));
            try {
                output.write(value.getBytes(StandardCharsets.UTF_8));
                output.close();
                log(4, TAG, "grid state: " + value.replace('\n', ' '));
            } catch (Throwable th) {
                try {
                    output.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable error) {
            log(5, TAG, "unable to record actual grid: " + error);
        }
    }

    private synchronized void recordLoaderBounds(ClassLoader loader, Object nativeBounds, int finalColumns, int finalRows) {
        Context context;
        String value = "native_loader_bounds=" + nativeBounds + "\neffective_loader_bounds=" + finalColumns + "x" + finalRows + "\nconfigured_landscape=" + this.requestedColumns + "x" + this.requestedRows + "\n";
        if (value.equals(this.lastLoaderBoundsReport)) {
            return;
        }
        this.lastLoaderBoundsReport = value;
        try {
            Class<?> app = Class.forName("com.android.common.LauncherApplication", false, loader);
            try {
                context = (Context) HookSymbols.field(app, "q", Context.class, true, false).get(null);
            } catch (ReflectiveOperationException e) {
                context = (Context) app.getMethod("getAppContext", new Class[0]).invoke(null, new Object[0]);
            }
            if (context != null && context.getExternalFilesDir(null) != null) {
                File path = new File(context.getExternalFilesDir(null), "launcher_loader_status");
                FileOutputStream output = new FileOutputStream(path);
                try {
                    output.write(value.getBytes(StandardCharsets.UTF_8));
                    output.close();
                } catch (Throwable th) {
                    try {
                        output.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (Throwable error) {
            log(5, TAG, "loader status persistence unavailable: " + error);
        }
        log(4, TAG, "loader grid bounds: " + value.replace('\n', ' '));
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class PortraitGrid extends RecordTag {
        private final int cellHeight;
        private final int cellWidth;
        private final int columnGap;
        private final int columns;
        private final int rowGap;
        private final int rows;

        private /* synthetic */ boolean $record$equals(Object obj) {
            if (!(obj instanceof PortraitGrid)) {
                return false;
            }
            PortraitGrid portraitGrid = (PortraitGrid) obj;
            return this.cellWidth == portraitGrid.cellWidth && this.cellHeight == portraitGrid.cellHeight && this.columns == portraitGrid.columns && this.rows == portraitGrid.rows && this.columnGap == portraitGrid.columnGap && this.rowGap == portraitGrid.rowGap;
        }

        private /* synthetic */ Object[] $record$getFieldsAsObjects() {
            return new Object[]{Integer.valueOf(this.cellWidth), Integer.valueOf(this.cellHeight), Integer.valueOf(this.columns), Integer.valueOf(this.rows), Integer.valueOf(this.columnGap), Integer.valueOf(this.rowGap)};
        }

        private PortraitGrid(int cellWidth, int cellHeight, int columns, int rows, int columnGap, int rowGap) {
            this.cellWidth = cellWidth;
            this.cellHeight = cellHeight;
            this.columns = columns;
            this.rows = rows;
            this.columnGap = columnGap;
            this.rowGap = rowGap;
        }

        public int cellHeight() {
            return this.cellHeight;
        }

        public int cellWidth() {
            return this.cellWidth;
        }

        public int columnGap() {
            return this.columnGap;
        }

        public int columns() {
            return this.columns;
        }

        public final boolean equals(Object o) {
            return $record$equals(o);
        }

        public final int hashCode() {
            return LauncherModule$PortraitGrid$$ExternalSyntheticRecord0.m(this.cellWidth, this.cellHeight, this.columns, this.rows, this.columnGap, this.rowGap);
        }

        public int rowGap() {
            return this.rowGap;
        }

        public int rows() {
            return this.rows;
        }

        public final String toString() {
            return IconReplacementConfig$$ExternalSyntheticRecord0.m($record$getFieldsAsObjects(), PortraitGrid.class, "cellWidth;cellHeight;columns;rows;columnGap;rowGap");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class PortraitViewport {
        final int layerHeight;
        boolean pending;
        final int width;
        final WeakHashMap<ViewGroup, PortraitGrid> itemGrids = new WeakHashMap<>();
        final WorkspaceViewportPolicy.InitialFit initialFit = new WorkspaceViewportPolicy.InitialFit();

        PortraitViewport(View layer) {
            this.width = layer.getWidth();
            this.layerHeight = layer.getHeight();
        }
    }

    private void installPortraitViewportHook(ClassLoader loader) {
        String str;
        try {
            Class<?> dragLayer = Class.forName("com.android.launcher3.OplusDragLayer", false, loader);
            final Class<?> workspaceClass = Class.forName("com.android.launcher3.OplusWorkspace", false, loader);
            Class<?> pagedView = Class.forName("com.android.launcher3.PagedView", false, loader);
            Class<?> pageClass = Class.forName("com.android.launcher3.OplusCellLayout", false, loader);
            Class<?> cellLayout = Class.forName("com.android.launcher3.CellLayout", false, loader);
            Class<?> itemsClass = Class.forName("com.android.launcher3.ShortcutAndWidgetContainer", false, loader);
            final Class<?> itemParamsClass = Class.forName("com.android.launcher3.celllayout.CellLayoutLayoutParams", false, loader);
            Class<?> hotseat = Class.forName("com.android.launcher3.Hotseat", false, loader);
            Class<?> activityContext = Class.forName("com.android.launcher3.views.ActivityContext", false, loader);
            Class<?> profileClass = Class.forName("com.android.launcher3.DeviceProfile", false, loader);
            Executable onLayout = HookSymbols.method(dragLayer, "onLayout", Void.TYPE, false, false, Boolean.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            Executable layerMeasure = HookSymbols.method(dragLayer, "onMeasure", Void.TYPE, false, false, Integer.TYPE, Integer.TYPE);
            Executable onMeasure = HookSymbols.method(pageClass, "onMeasure", Void.TYPE, false, false, Integer.TYPE, Integer.TYPE);
            final Method getItems = HookSymbols.method(cellLayout, "getShortcutsAndWidgets", itemsClass, false, false, new Class[0]);
            final Method setItemCellDimensions = HookSymbols.method(itemsClass, "setCellDimensions", Void.TYPE, false, false, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Point.class);
            final Method setupItemLayout = HookSymbols.method(itemsClass, "setupLp", Void.TYPE, false, false, View.class);
            final Method placementDirty = HookSymbols.method(cellLayout, "isItemPlacementDirty", Boolean.TYPE, false, false, new Class[0]);
            final Method getHotseat = HookSymbols.method(workspaceClass.getSuperclass(), "getHotseat", hotseat, false, false, new Class[0]);
            final Method getIndicator = HookSymbols.method(pagedView, "getPageIndicator", View.class, false, false, new Class[0]);
            final Method getRows = HookSymbols.method(cellLayout, "getCountY", Integer.TYPE, false, false, new Class[0]);
            final Method getColumns = HookSymbols.method(cellLayout, "getCountX", Integer.TYPE, false, false, new Class[0]);
            final Method getCellWidth = HookSymbols.method(cellLayout, "getCellWidth", Integer.TYPE, false, false, new Class[0]);
            final Method getCellHeight = HookSymbols.method(cellLayout, "getCellHeight", Integer.TYPE, false, false, new Class[0]);
            final Method getProfile = HookSymbols.method(activityContext, "getDeviceProfile", profileClass, false, false, new Class[0]);
            final Method updateFolderMetrics = HookSymbols.method(profileClass, "updateAreaWidgetConfigIfNeed", Void.TYPE, false, false, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Boolean.TYPE);
            try {
                final Field activityField = HookSymbols.field(cellLayout, "mActivity", activityContext, false, false);
                try {
                    final Field insetsField = HookSymbols.field(pagedView, "mInsets", Rect.class, false, false);
                    final Field borderField = HookSymbols.field(cellLayout, "mBorderSpace", Point.class, false, false);
                    final Field fixedCellHeight = HookSymbols.field(cellLayout, "mFixedCellHeight", Integer.TYPE, false, false);
                    final Field fixedPageHeight = HookSymbols.field(cellLayout, "mFixedHeight", Integer.TYPE, false, false);
                    final Field dragging = HookSymbols.field(cellLayout, "mDragging", Boolean.TYPE, false, false);
                    final Field lockedToGrid = HookSymbols.field(itemParamsClass, "isLockedToGrid", Boolean.TYPE, false, false);
                    final WeakHashMap<View, PortraitViewport> viewports = new WeakHashMap<>();
                    final WeakHashMap<ViewGroup, PortraitGrid> measuredItemGrids = new WeakHashMap<>();
                    final PortraitGrid[] activePortraitFolderGrid = new PortraitGrid[1];
                    hook(updateFolderMetrics).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda0
                        public final Object intercept(XposedInterface.Chain chain) {
                            return this.f$0.lambda$installPortraitViewportHook$0(activePortraitFolderGrid, chain);
                        }
                    });
                    hook(layerMeasure).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda11
                        public final Object intercept(XposedInterface.Chain chain) {
                            return LauncherModule.lambda$installPortraitViewportHook$1(viewports, activePortraitFolderGrid, chain);
                        }
                    });
                    try {
                        hook(onMeasure).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda22
                            public final Object intercept(XposedInterface.Chain chain) {
                                return this.f$0.lambda$installPortraitViewportHook$2(workspaceClass, viewports, getRows, getColumns, getCellWidth, getCellHeight, borderField, getItems, measuredItemGrids, dragging, placementDirty, setItemCellDimensions, itemParamsClass, lockedToGrid, setupItemLayout, fixedCellHeight, fixedPageHeight, activePortraitFolderGrid, getProfile, activityField, updateFolderMetrics, chain);
                            }
                        });
                        hook(onLayout).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda24
                            public final Object intercept(XposedInterface.Chain chain) {
                                return this.f$0.lambda$installPortraitViewportHook$3(workspaceClass, viewports, activePortraitFolderGrid, getIndicator, getHotseat, insetsField, getRows, getCellHeight, chain);
                            }
                        });
                        str = TAG;
                        try {
                            log(4, str, "17.5.5 portrait workspace bounds hooks installed");
                            try {
                                installPortraitFolderTitleHook(loader, viewports);
                            } catch (Throwable th) {
                                error = th;
                                log(6, str, "workspace viewport-fit hook unavailable: " + error);
                            }
                        } catch (Throwable th2) {
                            error = th2;
                        }
                    } catch (Throwable th3) {
                        error = th3;
                        str = TAG;
                    }
                } catch (Throwable th4) {
                    error = th4;
                    str = TAG;
                }
            } catch (Throwable th5) {
                error = th5;
                str = TAG;
                log(6, str, "workspace viewport-fit hook unavailable: " + error);
            }
        } catch (Throwable th6) {
            error = th6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$installPortraitViewportHook$0(PortraitGrid[] activePortraitFolderGrid, XposedInterface.Chain chain) throws Throwable {
        PortraitGrid fitted = activePortraitFolderGrid[0];
        if (fitted != null && this.requestedColumns >= 6) {
            int rows = ((Integer) chain.getArgs().get(2)).intValue();
            int columns = ((Integer) chain.getArgs().get(3)).intValue();
            if (rows == fitted.rows && columns == fitted.columns) {
                Object[] args = chain.getArgs().toArray();
                args[0] = Integer.valueOf(fitted.cellWidth);
                args[1] = Integer.valueOf(fitted.cellHeight);
                return chain.proceed(args);
            }
        }
        return chain.proceed();
    }

    static /* synthetic */ Object lambda$installPortraitViewportHook$1(WeakHashMap viewports, PortraitGrid[] activePortraitFolderGrid, XposedInterface.Chain chain) throws Throwable {
        View layer = (View) chain.getThisObject();
        PortraitViewport viewport = (PortraitViewport) viewports.get(layer);
        if (viewport != null) {
            int width = View.MeasureSpec.getSize(((Integer) chain.getArgs().get(0)).intValue());
            int height = View.MeasureSpec.getSize(((Integer) chain.getArgs().get(1)).intValue());
            if (viewport.width != width || viewport.layerHeight != height) {
                viewports.remove(layer);
                activePortraitFolderGrid[0] = null;
            }
        }
        return chain.proceed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$installPortraitViewportHook$2(Class workspaceClass, WeakHashMap viewports, Method getRows, Method getColumns, Method getCellWidth, Method getCellHeight, Field borderField, Method getItems, WeakHashMap measuredItemGrids, Field dragging, Method placementDirty, Method setItemCellDimensions, Class itemParamsClass, Field lockedToGrid, Method setupItemLayout, Field fixedCellHeight, Field fixedPageHeight, PortraitGrid[] activePortraitFolderGrid, Method getProfile, Field activityField, Method updateFolderMetrics, XposedInterface.Chain chain) throws Throwable {
        int savedCellHeight;
        int savedPageHeight;
        int height;
        Field field;
        refresh();
        View page = (View) chain.getThisObject();
        if (this.requestedColumns <= 0 || !isWorkspaceCell(page) || !(page.getParent() instanceof View)) {
            return chain.proceed();
        }
        View workspace = (View) page.getParent();
        if (!workspaceClass.isInstance(workspace) || !(workspace.getParent() instanceof View)) {
            return chain.proceed();
        }
        PortraitViewport viewport = (PortraitViewport) viewports.get(workspace.getParent());
        WorkspaceViewportPolicy.Fit fit = viewport == null ? null : viewport.initialFit.current();
        if (fit == null) {
            Object result = chain.proceed();
            try {
                int rows = ((Integer) getRows.invoke(page, new Object[0])).intValue();
                int columns = ((Integer) getColumns.invoke(page, new Object[0])).intValue();
                int cellWidth = ((Integer) getCellWidth.invoke(page, new Object[0])).intValue();
                int cellHeight = ((Integer) getCellHeight.invoke(page, new Object[0])).intValue();
                Point border = (Point) borderField.get(page);
                if (rows > 0 && columns > 0 && cellWidth > 0 && cellHeight > 0 && border != null) {
                    ViewGroup items = (ViewGroup) getItems.invoke(page, new Object[0]);
                    Point border2 = border;
                    PortraitGrid grid = new PortraitGrid(cellWidth, cellHeight, columns, rows, border2.x, border2.y);
                    if (items != null && items.getChildCount() > 0 && !grid.equals(measuredItemGrids.get(items)) && !dragging.getBoolean(page) && !Boolean.TRUE.equals(placementDirty.invoke(page, new Object[0]))) {
                        setItemCellDimensions.invoke(items, Integer.valueOf(cellWidth), Integer.valueOf(cellHeight), Integer.valueOf(columns), Integer.valueOf(rows), border2);
                        int i = 0;
                        while (i < items.getChildCount()) {
                            View item = items.getChildAt(i);
                            ViewGroup.LayoutParams params = item.getLayoutParams();
                            int i2 = i;
                            if (item.getVisibility() != 8 && itemParamsClass.isInstance(params)) {
                                boolean locked = lockedToGrid.getBoolean(params);
                                try {
                                    lockedToGrid.setBoolean(params, true);
                                    setupItemLayout.invoke(items, item);
                                    lockedToGrid.setBoolean(params, locked);
                                } catch (Throwable th) {
                                    lockedToGrid.setBoolean(params, locked);
                                    throw th;
                                }
                            }
                            i = i2 + 1;
                            border2 = border2;
                        }
                        items.forceLayout();
                        measuredItemGrids.put(items, grid);
                        return chain.proceed();
                    }
                }
            } catch (ReflectiveOperationException error) {
                log(5, TAG, "landscape workspace item layout refresh failed: " + error + ", cause=" + error.getCause());
            }
            return result;
        }
        int widthSpec = ((Integer) chain.getArgs().get(0)).intValue();
        int height2 = fit.height();
        Point border3 = (Point) borderField.get(page);
        int rows2 = ((Integer) getRows.invoke(page, new Object[0])).intValue();
        int columns2 = ((Integer) getColumns.invoke(page, new Object[0])).intValue();
        if (rows2 <= 0 || columns2 <= 0) {
            return chain.proceed();
        }
        int cellHeight2 = WorkspaceViewportPolicy.maxCellHeight(height2, page.getPaddingTop() + page.getPaddingBottom(), rows2, border3.y);
        int cellWidth2 = WorkspaceViewportPolicy.maxCellHeight(View.MeasureSpec.getSize(widthSpec), page.getPaddingLeft() + page.getPaddingRight(), columns2, border3.x);
        if (cellHeight2 < 1 || cellWidth2 < 1) {
            return chain.proceed();
        }
        int savedCellHeight2 = fixedCellHeight.getInt(page);
        int savedPageHeight2 = fixedPageHeight.getInt(page);
        try {
            savedPageHeight = savedPageHeight2;
            try {
                activePortraitFolderGrid[0] = new PortraitGrid(cellWidth2, cellHeight2, columns2, rows2, border3.x, border3.y);
                savedCellHeight = savedCellHeight2;
                try {
                    Object profile = getProfile.invoke(activityField.get(page), new Object[0]);
                    if (profile != null) {
                        height = height2;
                        try {
                            try {
                                updateFolderMetrics.invoke(profile, Integer.valueOf(cellWidth2), Integer.valueOf(cellHeight2), Integer.valueOf(rows2), Integer.valueOf(columns2), false);
                            } catch (ReflectiveOperationException e) {
                                profile = e;
                                log(5, TAG, "workspace folder sizing failed: " + profile);
                            }
                        } catch (ReflectiveOperationException e2) {
                            profile = e2;
                        }
                    } else {
                        height = height2;
                    }
                } catch (ReflectiveOperationException e3) {
                    profile = e3;
                    height = height2;
                }
            } catch (ReflectiveOperationException e4) {
                profile = e4;
                savedCellHeight = savedCellHeight2;
                height = height2;
            }
        } catch (ReflectiveOperationException e5) {
            profile = e5;
            savedCellHeight = savedCellHeight2;
            savedPageHeight = savedPageHeight2;
            height = height2;
        }
        try {
            ViewGroup items2 = (ViewGroup) getItems.invoke(page, new Object[0]);
            setItemCellDimensions.invoke(items2, Integer.valueOf(cellWidth2), Integer.valueOf(cellHeight2), Integer.valueOf(columns2), Integer.valueOf(rows2), border3);
            PortraitGrid grid2 = new PortraitGrid(cellWidth2, cellHeight2, columns2, rows2, border3.x, border3.y);
            if (items2.getChildCount() > 0) {
                try {
                    if (!grid2.equals(viewport.itemGrids.get(items2))) {
                        try {
                            if (!dragging.getBoolean(page)) {
                                try {
                                    if (!Boolean.TRUE.equals(placementDirty.invoke(page, new Object[0]))) {
                                        int i3 = 0;
                                        while (i3 < items2.getChildCount()) {
                                            View item2 = items2.getChildAt(i3);
                                            ViewGroup.LayoutParams params2 = item2.getLayoutParams();
                                            int i4 = i3;
                                            if (item2.getVisibility() != 8 && itemParamsClass.isInstance(params2)) {
                                                boolean locked2 = lockedToGrid.getBoolean(params2);
                                                try {
                                                    lockedToGrid.setBoolean(params2, true);
                                                    setupItemLayout.invoke(items2, item2);
                                                    lockedToGrid.setBoolean(params2, locked2);
                                                } catch (Throwable th2) {
                                                    lockedToGrid.setBoolean(params2, locked2);
                                                    throw th2;
                                                }
                                            }
                                            i3 = i4 + 1;
                                        }
                                        items2.forceLayout();
                                        viewport.itemGrids.put(items2, grid2);
                                        measuredItemGrids.put(items2, grid2);
                                    }
                                } catch (ReflectiveOperationException e6) {
                                    error = e6;
                                    log(5, TAG, "workspace item layout refresh failed: " + error + ", cause=" + error.getCause());
                                    fixedCellHeight.setInt(page, -1);
                                    field = fixedPageHeight;
                                    try {
                                        field.setInt(page, -1);
                                        try {
                                            Object objProceed = chain.proceed(new Object[]{Integer.valueOf(widthSpec), Integer.valueOf(View.MeasureSpec.makeMeasureSpec(height, 1073741824))});
                                            fixedCellHeight.setInt(page, savedCellHeight);
                                            field.setInt(page, savedPageHeight);
                                            return objProceed;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            fixedCellHeight.setInt(page, savedCellHeight);
                                            field.setInt(page, savedPageHeight);
                                            throw th;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        fixedCellHeight.setInt(page, savedCellHeight);
                                        field.setInt(page, savedPageHeight);
                                        throw th;
                                    }
                                }
                            }
                        } catch (ReflectiveOperationException e7) {
                            error = e7;
                            log(5, TAG, "workspace item layout refresh failed: " + error + ", cause=" + error.getCause());
                            fixedCellHeight.setInt(page, -1);
                            field = fixedPageHeight;
                            field.setInt(page, -1);
                            Object objProceed2 = chain.proceed(new Object[]{Integer.valueOf(widthSpec), Integer.valueOf(View.MeasureSpec.makeMeasureSpec(height, 1073741824))});
                            fixedCellHeight.setInt(page, savedCellHeight);
                            field.setInt(page, savedPageHeight);
                            return objProceed2;
                        }
                    }
                } catch (ReflectiveOperationException e8) {
                    error = e8;
                }
            }
        } catch (ReflectiveOperationException e9) {
            error = e9;
        }
        try {
            fixedCellHeight.setInt(page, -1);
            field = fixedPageHeight;
            field.setInt(page, -1);
            try {
                Object objProceed3 = chain.proceed(new Object[]{Integer.valueOf(widthSpec), Integer.valueOf(View.MeasureSpec.makeMeasureSpec(height, 1073741824))});
                fixedCellHeight.setInt(page, savedCellHeight);
                field.setInt(page, savedPageHeight);
                return objProceed3;
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            field = fixedPageHeight;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$installPortraitViewportHook$3(Class workspaceClass, final WeakHashMap viewports, PortraitGrid[] activePortraitFolderGrid, final Method getIndicator, final Method getHotseat, final Field insetsField, final Method getRows, final Method getCellHeight, XposedInterface.Chain chain) throws Throwable {
        Object result = chain.proceed();
        refresh();
        if (this.requestedColumns < 6) {
            return result;
        }
        final ViewGroup layer = (ViewGroup) chain.getThisObject();
        for (int i = 0; i < layer.getChildCount(); i++) {
            View child = layer.getChildAt(i);
            if (workspaceClass.isInstance(child)) {
                final ViewGroup workspace = (ViewGroup) child;
                if (layer.getHeight() <= layer.getWidth()) {
                    viewports.remove(layer);
                    activePortraitFolderGrid[0] = null;
                    break;
                }
                final PortraitViewport viewport = (PortraitViewport) viewports.computeIfAbsent(layer, new Function() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda21
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return new LauncherModule.PortraitViewport((View) obj);
                    }
                });
                if (!viewport.pending) {
                    viewport.pending = true;
                    final ViewTreeObserver observer = layer.getViewTreeObserver();
                    observer.addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.yu4032.olaunchermod.LauncherModule.1
                        @Override // android.view.ViewTreeObserver.OnPreDrawListener
                        public boolean onPreDraw() {
                            boolean z;
                            int statusBarBottom;
                            (observer.isAlive() ? observer : layer.getViewTreeObserver()).removeOnPreDrawListener(this);
                            viewport.pending = false;
                            if (viewports.get(layer) != viewport) {
                                return true;
                            }
                            try {
                                View indicator = (View) getIndicator.invoke(workspace, new Object[0]);
                                int i2 = 8;
                                int indicatorHeight = (indicator == null || indicator.getParent() != layer || indicator.getVisibility() == 8) ? 0 : indicator.getHeight();
                                WorkspaceViewportPolicy.Fit fit = viewport.initialFit.current();
                                boolean firstFit = fit == null;
                                if (firstFit) {
                                    View dock = (View) getHotseat.invoke(workspace, new Object[0]);
                                    if (dock == null || dock.getParent() != layer || dock.getHeight() <= 0) {
                                        return true;
                                    }
                                    if (dock.getTop() <= workspace.getTop()) {
                                        return true;
                                    }
                                    Rect insets = (Rect) insetsField.get(workspace);
                                    WindowInsets windowInsets = layer.getRootWindowInsets();
                                    if (windowInsets != null && Build.VERSION.SDK_INT >= 30) {
                                        int[] location = new int[2];
                                        layer.getLocationInWindow(location);
                                        int statusBarBottom2 = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.statusBars() | WindowInsets.Type.displayCutout()).top - location[1];
                                        statusBarBottom = statusBarBottom2;
                                    } else {
                                        statusBarBottom = 0;
                                    }
                                    int gap = Math.round(layer.getResources().getDisplayMetrics().density * 8.0f);
                                    z = true;
                                    try {
                                        viewport.initialFit.capture(WorkspaceViewportPolicy.fit(workspace.getTop() + insets.top + workspace.getPaddingTop(), (workspace.getBottom() - insets.bottom) - workspace.getPaddingBottom(), statusBarBottom, dock.getTop(), indicatorHeight > 0 ? indicator.getTop() : dock.getTop(), indicatorHeight, gap));
                                        fit = viewport.initialFit.current();
                                        if (fit == null) {
                                            return true;
                                        }
                                    } catch (Throwable th) {
                                        error = th;
                                    }
                                    LauncherModule.this.log(6, LauncherModule.TAG, "workspace viewport fit failed: " + error);
                                    return z;
                                }
                                z = true;
                                int height = fit.height();
                                if (indicatorHeight > 0) {
                                    indicator.offsetTopAndBottom(fit.indicatorTop - indicator.getTop());
                                }
                                boolean measureAgain = false;
                                int top = (fit.gridTop - workspace.getTop()) + workspace.getScrollY();
                                int index = 0;
                                while (index < workspace.getChildCount()) {
                                    View page = workspace.getChildAt(index);
                                    if (LauncherModule.this.isWorkspaceCell(page) && page.getVisibility() != i2) {
                                        if (page.getMeasuredHeight() != height) {
                                            if (firstFit) {
                                                page.requestLayout();
                                                measureAgain = true;
                                            }
                                        } else {
                                            page.offsetTopAndBottom(top - page.getTop());
                                            if (index == 0) {
                                                LauncherModule.this.recordViewportState(workspace.getContext(), fit, ((Integer) getRows.invoke(page, new Object[0])).intValue(), ((Integer) getCellHeight.invoke(page, new Object[0])).intValue());
                                            }
                                        }
                                    }
                                    index++;
                                    i2 = 8;
                                }
                                return !measureAgain;
                            } catch (Throwable th2) {
                                error = th2;
                                z = true;
                            }
                        }
                    });
                    break;
                }
                break;
            }
        }
        return result;
    }

    private void installPortraitFolderTitleHook(ClassLoader loader, final Map<View, PortraitViewport> viewports) {
        try {
            Class<?> folderClass = Class.forName("com.android.launcher3.folder.FlexibleFolderIcon", false, loader);
            Class<?> bubbleText = Class.forName("com.android.launcher3.BubbleTextView", false, loader);
            Method layout = HookSymbols.method(folderClass, "onLayout", Void.TYPE, false, false, Boolean.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            final Method getPreview = HookSymbols.method(folderClass, "getItemIconPreview", View.class, false, false, new Class[0]);
            final Method getTitle = HookSymbols.method(folderClass, "getFolderName", bubbleText, false, false, new Class[0]);
            hook(layout).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda18
                public final Object intercept(XposedInterface.Chain chain) {
                    return this.f$0.lambda$installPortraitFolderTitleHook$4(viewports, getPreview, getTitle, chain);
                }
            });
            log(4, TAG, "17.5.5 portrait folder title hook installed");
        } catch (ReflectiveOperationException | RuntimeException error) {
            log(5, TAG, "portrait folder title hook unavailable: " + error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$installPortraitFolderTitleHook$4(Map viewports, Method getPreview, Method getTitle, XposedInterface.Chain chain) throws Throwable {
        Object result;
        Object result2 = chain.proceed();
        View folder = (View) chain.getThisObject();
        ViewParent patt0$temp = folder.getParent();
        if (!(patt0$temp instanceof ViewGroup)) {
            return result2;
        }
        ViewGroup items = (ViewGroup) patt0$temp;
        Object parent = items.getParent();
        if (!(parent instanceof View)) {
            return result2;
        }
        View page = (View) parent;
        Object parent2 = page.getParent();
        if (!(parent2 instanceof View)) {
            return result2;
        }
        View workspace = (View) parent2;
        ViewParent patt2$temp = workspace.getParent();
        PortraitViewport viewport = (PortraitViewport) viewports.get(patt2$temp);
        if (viewport != null && viewport.itemGrids.containsKey(items)) {
            try {
                try {
                    View preview = (View) getPreview.invoke(folder, new Object[0]);
                    try {
                        TextView title = (TextView) getTitle.invoke(folder, new Object[0]);
                        if (preview == null || preview.getHeight() <= 0 || title == null) {
                            return result2;
                        }
                        if (title.getVisibility() != 0) {
                            return result2;
                        }
                        if (title.getBaseline() < 0) {
                            return result2;
                        }
                        int baseline = title.getTop() + title.getBaseline();
                        Paint.FontMetricsInt font = title.getPaint().getFontMetricsInt();
                        int gap = Math.round(folder.getResources().getDisplayMetrics().density * 4.0f);
                        result = result2;
                        try {
                            try {
                                int offset = WorkspaceViewportPolicy.folderTitleOffset(preview.getBottom(), font.ascent + baseline, font.descent + baseline, folder.getHeight(), gap);
                                if (offset > 0) {
                                    title.offsetTopAndBottom(offset);
                                }
                            } catch (ReflectiveOperationException e) {
                                error = e;
                                log(5, TAG, "portrait folder title adjustment failed: " + error);
                            }
                        } catch (ReflectiveOperationException e2) {
                            error = e2;
                        }
                        return result;
                    } catch (ReflectiveOperationException e3) {
                        error = e3;
                        result = result2;
                    }
                } catch (ReflectiveOperationException e4) {
                    error = e4;
                    result = result2;
                    log(5, TAG, "portrait folder title adjustment failed: " + error);
                    return result;
                }
            } catch (ReflectiveOperationException e5) {
                error = e5;
            }
            log(5, TAG, "portrait folder title adjustment failed: " + error);
            return result;
        }
        return result2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void recordViewportState(Context context, WorkspaceViewportPolicy.Fit fit, int rows, int cellHeight) {
        String value = "orientation=portrait\nstatus_bar_bottom_px=" + fit.statusBarBottom + "\ndock_top_px=" + fit.dockTop + "\nindicator_top_px=" + fit.indicatorTop + "\ngrid_top_px=" + fit.gridTop + "\ngrid_bottom_px=" + fit.gridBottom + "\nremaining_grid_height_px=" + fit.height() + "\nrows=" + rows + "\nactual_cell_height_px=" + cellHeight + "\n";
        if (value.equals(this.lastViewportReport)) {
            return;
        }
        this.lastViewportReport = value;
        try {
            File dir = context.getExternalFilesDir(null);
            if (dir != null) {
                FileOutputStream stream = new FileOutputStream(new File(dir, "launcher_viewport_status"));
                try {
                    stream.write(value.getBytes(StandardCharsets.UTF_8));
                    stream.close();
                } catch (Throwable th) {
                    try {
                        stream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (Throwable error) {
            log(5, TAG, "workspace viewport report failed: " + error);
        }
        log(4, TAG, "workspace viewport: " + value.replace('\n', ' '));
    }

    private synchronized void recordMarginState(Context context, WorkspaceMarginConfig margins, int[] original, int[] actual, boolean isPortrait) {
        String value = "orientation=" + (isPortrait ? "portrait" : "landscape") + "\nconfigured_dp=" + margins.serialize() + "\nnative_padding_px=" + Arrays.toString(original) + "\nactual_padding_px=" + Arrays.toString(actual) + "\n";
        if (value.equals(this.lastMarginReport)) {
            return;
        }
        this.lastMarginReport = value;
        try {
            File dir = context.getExternalFilesDir(null);
            if (dir != null) {
                FileOutputStream output = new FileOutputStream(new File(dir, "launcher_margin_status"));
                try {
                    output.write(value.getBytes(StandardCharsets.UTF_8));
                    output.close();
                } catch (Throwable th) {
                    try {
                        output.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (Throwable error) {
            log(5, TAG, "workspace margin status unavailable: " + error);
        }
        log(4, TAG, "workspace padding " + value.replace('\n', ' '));
    }

    private synchronized void recordDockState(Context context, DockOffsetConfig offset, int nativeBottom, int actualBottom, boolean isPortrait) {
        String value = "orientation=" + (isPortrait ? "portrait" : "landscape") + "\nconfigured_dp=" + offset.serialize() + "\nnative_bottom_px=" + nativeBottom + "\nactual_bottom_px=" + actualBottom + "\n";
        if (value.equals(this.lastDockReport)) {
            return;
        }
        this.lastDockReport = value;
        try {
            File dir = context.getExternalFilesDir(null);
            if (dir != null) {
                FileOutputStream output = new FileOutputStream(new File(dir, "launcher_dock_status"));
                try {
                    output.write(value.getBytes(StandardCharsets.UTF_8));
                    output.close();
                } catch (Throwable th) {
                    try {
                        output.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (Throwable error) {
            log(5, TAG, "dock status unavailable: " + error);
        }
        log(4, TAG, "dock offset " + value.replace('\n', ' '));
    }

    private void installDockOffsetHook(final ClassLoader loader) {
        try {
            Class<?> deviceProfile = Class.forName("com.android.launcher3.DeviceProfile", false, loader);
            Field hotseatParamField = deviceProfile.getDeclaredField("mHotseatParam");
            Class<?> hotseatParamClass = hotseatParamField.getType();
            Method computeBottomMargin = HookSymbols.method(hotseatParamClass, "e", Integer.TYPE, false, true, Boolean.TYPE);
            hook(computeBottomMargin).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda19
                public final Object intercept(XposedInterface.Chain chain) {
                    return this.f$0.lambda$installDockOffsetHook$5(loader, chain);
                }
            });
            log(4, TAG, "dock vertical offset hook installed (" + hotseatParamClass.getName() + "#" + computeBottomMargin.getName() + ")");
        } catch (Throwable error) {
            log(6, TAG, "dock vertical offset hook failed: " + error);
        }
        try {
            Class<?> taskbarUtils = Class.forName("com.android.launcher3.taskbar.TaskbarUtils", false, loader);
            Executable specHeight = HookSymbols.method(taskbarUtils, "getTaskbarWindowSpecHeight", Integer.TYPE, true, false, Context.class);
            hook(specHeight).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda20
                public final Object intercept(XposedInterface.Chain chain) {
                    return this.f$0.lambda$installDockOffsetHook$6(loader, chain);
                }
            });
            log(4, TAG, "taskbar window height guard installed");
        } catch (Throwable error2) {
            log(5, TAG, "taskbar window height guard unavailable: " + error2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$installDockOffsetHook$5(ClassLoader loader, XposedInterface.Chain chain) throws Throwable {
        Context context;
        int nativeBottom = ((Integer) chain.proceed()).intValue();
        refresh();
        DockOffsetConfig offset = this.dockOffset;
        if (!offset.isDefault() && (context = launcherContext(loader)) != null) {
            try {
                DisplayMetrics metrics = context.getResources().getDisplayMetrics();
                int[] axes = GridOrientation.current(context, 8, 4, 8, 4);
                boolean isPortrait = axes[0] == 4;
                int adjusted = offset.adjustBottomMargin(nativeBottom, metrics.density, 0, metrics.heightPixels, isPortrait);
                try {
                    recordDockState(context, offset, nativeBottom, adjusted, isPortrait);
                    nativeBottom = nativeBottom;
                    try {
                        return Integer.valueOf(adjusted);
                    } catch (Throwable th) {
                        error = th;
                        log(6, TAG, "dock offset computation failed: " + error);
                        return Integer.valueOf(nativeBottom);
                    }
                } catch (Throwable th2) {
                    error = th2;
                    nativeBottom = nativeBottom;
                }
            } catch (Throwable th3) {
                error = th3;
            }
        }
        return Integer.valueOf(nativeBottom);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$installDockOffsetHook$6(ClassLoader loader, XposedInterface.Chain chain) throws Throwable {
        int baseHeight = ((Integer) chain.proceed()).intValue();
        refresh();
        DockOffsetConfig offset = this.dockOffset;
        if (offset.isDefault()) {
            return Integer.valueOf(baseHeight);
        }
        Context argCtx = (chain.getArgs().isEmpty() || !(chain.getArgs().get(0) instanceof Context)) ? null : (Context) chain.getArgs().get(0);
        Context context = argCtx != null ? argCtx : launcherContext(loader);
        if (context == null) {
            return Integer.valueOf(baseHeight);
        }
        try {
            DisplayMetrics metrics = context.getResources().getDisplayMetrics();
            int[] axes = GridOrientation.current(context, 8, 4, 8, 4);
            boolean isPortrait = axes[0] == 4;
            int offsetDp = offset.get(isPortrait);
            if (offsetDp < 0) {
                int extraPx = Math.round((-offsetDp) * metrics.density);
                return Integer.valueOf(Math.min(metrics.heightPixels, baseHeight + extraPx));
            }
        } catch (Throwable error) {
            log(5, TAG, "taskbar window height adjust failed: " + error);
        }
        return Integer.valueOf(baseHeight);
    }

    private void syncWorkspaceOccupancy(Object cell, ClassLoader loader, String stage) {
        if (this.requestedColumns <= 0 || this.requestedRows <= 0 || !isWorkspaceCell(cell)) {
            return;
        }
        try {
            String result = WorkspaceOccupancySync.afterGridReset(cell, loader);
            if (result != null) {
                if (result.contains("existing overlaps=") && !result.endsWith("existing overlaps=0")) {
                    log(6, TAG, "workspace collision detected at " + stage + ": " + result);
                } else if (!result.startsWith("skipped")) {
                    log(4, TAG, "workspace occupancy repaired at " + stage + ": " + result);
                }
            }
        } catch (Throwable error) {
            log(6, TAG, "workspace occupancy synchronization failed at " + stage + ": " + error);
        }
    }

    private void ensureWorkspaceGrid(Object cell, Context context, ClassLoader loader, String stage) {
        if (!isWorkspaceCell(cell) || this.requestedColumns <= 0 || this.requestedRows <= 0) {
            return;
        }
        try {
            int[] expected = effectiveWorkspaceGrid(context, 0, 0);
            int[] before = actualGrid(cell);
            if (before[0] != expected[0] || before[1] != expected[1]) {
                Method set = HookSymbols.method(cell.getClass(), "setGridSize", Void.TYPE, false, false, Integer.TYPE, Integer.TYPE);
                set.invoke(cell, Integer.valueOf(expected[0]), Integer.valueOf(expected[1]));
            }
            syncWorkspaceOccupancy(cell, loader, stage);
            int[] after = actualGrid(cell);
            recordGridState(context, stage, loader, after[0], after[1]);
        } catch (Throwable error) {
            log(6, TAG, "workspace grid validation failed: " + error);
        }
    }

    private boolean preflightVisualGridSymbols(ClassLoader loader) {
        try {
            Class<?> idp = Class.forName("com.android.launcher3.InvariantDeviceProfile", false, loader);
            Class<?> cell = Class.forName("com.android.launcher3.OplusCellLayout", false, loader);
            HookSymbols.requireVisualGridMethods(idp, cell);
            log(4, TAG, "visual grid symbols verified; installing workspace hooks independently of optional symbols");
            return true;
        } catch (Throwable error) {
            log(5, TAG, "visual grid symbol probe incomplete; attempting individually resolved hooks: " + error);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:81:0x0477  */
    /* JADX WARN: Code duplicated, block: B:82:0x047a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0533 A[Catch: all -> 0x0565, TryCatch #2 {all -> 0x0565, blocks: (B:92:0x0527, B:94:0x0533, B:96:0x053c, B:98:0x0548, B:101:0x054f, B:102:0x055b, B:103:0x055e), top: B:146:0x0527 }] */
    public void onPackageLoaded(XposedModuleInterface.PackageLoadedParam param) {
        String str;
        Class cls;
        Constructor<?>[] declaredConstructors;
        int length;
        int i;
        Constructor<?> constructor;
        Class<?>[] parameters;
        Class<?> helperClass;
        String str2;
        if ("com.android.launcher".equals(param.getPackageName())) {
            final ClassLoader loader = param.getDefaultClassLoader();
            ApplicationInfo appInfo = param.getApplicationInfo();
            this.configStore = ModuleConfigStore.forApplicationInfo(appInfo != null ? appInfo.deviceProtectedDataDir : null, appInfo != null ? appInfo.dataDir : null);
            refresh();
            if (this.requestedColumns > 0) {
                preflightVisualGridSymbols(loader);
            }
            installIndicatorActivityHook(loader);
            IconReplacementHooks.install(this, loader, this.configStore);
            try {
                Class<?> idp = Class.forName("com.android.launcher3.InvariantDeviceProfile", false, loader);
                Executable method = HookSymbols.method(idp, "setColumnsAndRows", Void.TYPE, false, false, Integer.TYPE, Integer.TYPE);
                hook(method).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda26
                    public final Object intercept(XposedInterface.Chain chain) {
                        return this.f$0.lambda$onPackageLoaded$7(loader, chain);
                    }
                });
                log(4, TAG, "IDP grid hook installed");
            } catch (Throwable error) {
                log(6, TAG, "IDP grid hook failed: " + error);
            }
            try {
                Class<?> ext = Class.forName("com.android.launcher3.OplusInvariantDeviceProfile", false, loader);
                Class<?> option = Class.forName("com.android.launcher3.InvariantDeviceProfile$GridOption", false, loader);
                Executable init = HookSymbols.method(ext, "injectPreInitGridExt", Void.TYPE, false, false, Context.class, option);
                hook(init).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda7
                    public final Object intercept(XposedInterface.Chain chain) {
                        return this.f$0.lambda$onPackageLoaded$8(loader, chain);
                    }
                });
                log(4, TAG, "persistent grid hook installed");
            } catch (Throwable error2) {
                log(6, TAG, "persistent grid hook failed: " + error2);
            }
            try {
                Class<?> rotation = HookSymbols.classByAnyName(loader, "uh9", "p5.c");
                Class<?> pair = Class.forName("kotlin.Pair", false, loader);
                str = "com.android.launcher.layout.LayoutUtilsManager";
                try {
                    final Constructor<?> pairCtor = pair.getConstructor(Object.class, Object.class);
                    cls = int[].class;
                    try {
                        final Field landscapeCache = HookSymbols.field(rotation, "a", pair, true, true);
                        Executable dimensions = HookSymbols.method(rotation, "a", pair, true, false, Integer.TYPE);
                        log(4, TAG, "resolved rotation symbol: " + dimensions);
                        hook(dimensions).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda9
                            public final Object intercept(XposedInterface.Chain chain) {
                                return this.f$0.lambda$onPackageLoaded$9(pairCtor, landscapeCache, chain);
                            }
                        });
                        log(4, TAG, "rotation and loader grid bounds hook installed");
                    } catch (Throwable th) {
                        error = th;
                        log(6, TAG, "rotation and loader grid hook failed: " + error);
                    }
                } catch (Throwable th2) {
                    error = th2;
                    cls = int[].class;
                    log(6, TAG, "rotation and loader grid hook failed: " + error);
                    Class<?> cursorClass = Class.forName("com.android.launcher3.model.OplusLoaderCursor", false, loader);
                    Executable mark = HookSymbols.method(cursorClass, "markDeleted", Void.TYPE, false, false, String.class);
                    hook(mark).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda10
                        public final Object intercept(XposedInterface.Chain chain) {
                            return this.f$0.lambda$onPackageLoaded$10(chain);
                        }
                    });
                    log(4, TAG, "widget and position loader deletion guard installed");
                    Class<?> cursor = Class.forName("com.android.launcher3.model.OplusLoaderCursor", false, loader);
                    Class<?> itemClass = Class.forName("com.android.launcher3.model.data.ItemInfo", false, loader);
                    final Field container = itemClass.getField("container");
                    Class<?> screens = Class.forName("com.android.launcher3.util.IntArray", false, loader);
                    Executable placement = HookSymbols.method(cursor, "checkItemPlacement", Boolean.TYPE, false, false, itemClass, screens);
                    hook(placement).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda12
                        public final Object intercept(XposedInterface.Chain chain) {
                            return this.f$0.lambda$onPackageLoaded$11(container, chain);
                        }
                    });
                    log(4, TAG, "stored workspace placement scope installed");
                    Class<?> legacy = Class.forName("com.android.launcher3.model.OplusUnionGridCompatHelper", false, loader);
                    Executable compat = HookSymbols.method(legacy, "updateGridIfNeeded", Void.TYPE, true, false, Context.class, cls);
                    hook(compat).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda13
                        public final Object intercept(XposedInterface.Chain chain) {
                            return this.f$0.lambda$onPackageLoaded$12(chain);
                        }
                    });
                    log(4, TAG, "legacy grid compat hook installed");
                    Class<?> gridConfig = HookSymbols.classByAnyName(loader, "wjb", "com.android.launcher.c6");
                    Executable read = HookSymbols.method(gridConfig, "b", int[].class, true, false, Context.class);
                    hook(read).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda14
                        public final Object intercept(XposedInterface.Chain chain) {
                            return this.f$0.lambda$onPackageLoaded$13(chain);
                        }
                    });
                    log(4, TAG, "native grid source hook installed");
                    Class<?> arrangement = HookSymbols.classByAnyName(loader, "com.android.launcher.layout.i", str);
                    Executable isCompact = HookSymbols.method(arrangement, "c", Boolean.TYPE, true, true, new Class[0]);
                    hook(isCompact).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda15
                        public final Object intercept(XposedInterface.Chain chain) {
                            return this.f$0.lambda$onPackageLoaded$14(chain);
                        }
                    });
                    log(4, TAG, "FREE model query installed: " + isCompact);
                    Class<?> arrangement2 = HookSymbols.classByAnyName(loader, "com.android.launcher.layout.i", str);
                    Executable setMode = HookSymbols.method(arrangement2, "e", Void.TYPE, true, true, Boolean.TYPE);
                    hook(setMode).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda16
                        public final Object intercept(XposedInterface.Chain chain) {
                            return this.f$0.lambda$onPackageLoaded$15(chain);
                        }
                    });
                    log(4, TAG, "FREE native mode setter installed: " + setMode);
                    Class<?> arrangement3 = HookSymbols.classByAnyName(loader, "com.android.launcher.layout.i", str);
                    Executable initMode = HookSymbols.method(arrangement3, "b", Void.TYPE, true, true, Context.class);
                    hook(initMode).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda17
                        public final Object intercept(XposedInterface.Chain chain) {
                            return this.f$0.lambda$onPackageLoaded$16(chain);
                        }
                    });
                    log(4, TAG, "FREE layout preference initializer installed: " + initMode);
                    final Class<?> cursor2 = Class.forName("com.android.launcher3.model.OplusLoaderCursor", false, loader);
                    Executable commit = HookSymbols.method(cursor2, "commitUpdate", Void.TYPE, false, false, new Class[0]);
                    hook(commit).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda27
                        public final Object intercept(XposedInterface.Chain chain) {
                            return this.f$0.lambda$onPackageLoaded$17(cursor2, chain);
                        }
                    });
                    log(4, TAG, "FREE startup coordinate write protection installed");
                    helperClass = HookSymbols.classByAnyName(loader, "yn9", "j5.i");
                    final Class<?> pairClass = Class.forName("kotlin.Pair", false, loader);
                    final Constructor<?> pairConstructor = pairClass.getConstructor(Object.class, Object.class);
                    if ("yn9".equals(helperClass.getName())) {
                        str2 = "v";
                    } else {
                        str2 = "I";
                    }
                    Executable effective = HookSymbols.method(helperClass, str2, pairClass, false, false, pairClass);
                    log(4, TAG, "resolved model loader boundary symbol: " + effective);
                    hook(effective).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda28
                        public final Object intercept(XposedInterface.Chain chain) {
                            return this.f$0.lambda$onPackageLoaded$18(pairClass, loader, pairConstructor, chain);
                        }
                    });
                    log(4, TAG, "final model/loader grid bounds hook installed");
                    Class<?> workspace = Class.forName("com.android.launcher3.Workspace", false, loader);
                    Executable setInsets = HookSymbols.method(workspace, "setInsets", Void.TYPE, false, false, Rect.class);
                    hook(setInsets).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda29
                        public final Object intercept(XposedInterface.Chain chain) {
                            return this.f$0.lambda$onPackageLoaded$19(chain);
                        }
                    });
                    log(4, TAG, "workspace padding customization installed (17.5.5 Workspace.setInsets)");
                    installDockOffsetHook(loader);
                    installPortraitViewportHook(loader);
                    Class<?> page = Class.forName("com.android.launcher3.OplusCellLayout", false, loader);
                    declaredConstructors = page.getDeclaredConstructors();
                    length = declaredConstructors.length;
                    for (i = 0; i < length; i++) {
                        constructor = declaredConstructors[i];
                        parameters = constructor.getParameterTypes();
                        if (parameters.length != 0) {
                            hook(constructor).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda30
                                public final Object intercept(XposedInterface.Chain chain) {
                                    return this.f$0.lambda$onPackageLoaded$20(loader, chain);
                                }
                            });
                        }
                    }
                    log(4, TAG, "workspace constructor hooks installed");
                    Class<?> page2 = Class.forName("com.android.launcher3.OplusCellLayout", false, loader);
                    Executable set = HookSymbols.method(page2, "setGridSize", Void.TYPE, false, false, Integer.TYPE, Integer.TYPE);
                    hook(set).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda1
                        public final Object intercept(XposedInterface.Chain chain) {
                            return this.f$0.lambda$onPackageLoaded$21(loader, chain);
                        }
                    });
                    log(4, TAG, "workspace 2-arg grid hook installed");
                    Class<?> base = Class.forName("com.android.launcher3.CellLayout", false, loader);
                    Executable set2 = HookSymbols.method(base, "setGridSize", Void.TYPE, false, false, Integer.TYPE, Integer.TYPE, Boolean.TYPE);
                    hook(set2).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda2
                        public final Object intercept(XposedInterface.Chain chain) {
                            return this.f$0.lambda$onPackageLoaded$22(loader, chain);
                        }
                    });
                    log(4, TAG, "workspace 3-arg grid hook installed");
                    Class<?> page3 = Class.forName("com.android.launcher3.OplusCellLayout", false, loader);
                    Executable set3 = HookSymbols.method(page3, "setGridCellSize", Void.TYPE, false, false, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
                    hook(set3).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda3
                        public final Object intercept(XposedInterface.Chain chain) {
                            return this.f$0.lambda$onPackageLoaded$23(chain);
                        }
                    });
                    log(4, TAG, "workspace rotation grid hook installed");
                    Class<?> cell = Class.forName("com.android.launcher3.OplusCellLayout", false, loader);
                    Executable compact = HookSymbols.method(cell, "fillUpEmptyCell", Void.TYPE, false, false, cls, cls, Boolean.TYPE, Boolean.TYPE);
                    hook(compact).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda4
                        public final Object intercept(XposedInterface.Chain chain) {
                            return this.f$0.lambda$onPackageLoaded$24(chain);
                        }
                    });
                    log(4, TAG, "free-placement compaction hook installed");
                    Class<?> settings = Class.forName("com.android.launcher3.LauncherSettings$Settings", false, loader);
                    Executable call = HookSymbols.method(settings, "call", Bundle.class, true, false, ContentResolver.class, String.class, String.class);
                    hook(call).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda5
                        public final Object intercept(XposedInterface.Chain chain) {
                            return this.f$0.lambda$onPackageLoaded$25(chain);
                        }
                    });
                    log(4, TAG, "migration-failure DB reset guard installed");
                    Class<?> migration = Class.forName("com.android.launcher3.model.GridSizeMigrationTaskV2", false, loader);
                    Executable migrate = HookSymbols.method(migration, "migrateGridIfNeeded", Boolean.TYPE, true, false, Context.class);
                    hook(migrate).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda6
                        public final Object intercept(XposedInterface.Chain chain) {
                            return this.f$0.lambda$onPackageLoaded$26(loader, chain);
                        }
                    });
                    log(4, TAG, "expansion-safe migration hook installed");
                    Class<?> migration2 = Class.forName("com.android.launcher3.model.GridSizeMigrationTaskV2", false, loader);
                    Class<?> profile = Class.forName("com.android.launcher3.OplusInvariantDeviceProfile", false, loader);
                    Executable migrate2 = HookSymbols.method(migration2, "migrateGridIfNeeded", Boolean.TYPE, true, false, Context.class, profile);
                    hook(migrate2).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda8
                        public final Object intercept(XposedInterface.Chain chain) {
                            return this.f$0.lambda$onPackageLoaded$27(loader, chain);
                        }
                    });
                    log(4, TAG, "secondary non-preview expansion guard installed");
                }
            } catch (Throwable th3) {
                error = th3;
                str = "com.android.launcher.layout.LayoutUtilsManager";
            }
            try {
                Class<?> cursorClass2 = Class.forName("com.android.launcher3.model.OplusLoaderCursor", false, loader);
                Executable mark2 = HookSymbols.method(cursorClass2, "markDeleted", Void.TYPE, false, false, String.class);
                hook(mark2).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda10
                    public final Object intercept(XposedInterface.Chain chain) {
                        return this.f$0.lambda$onPackageLoaded$10(chain);
                    }
                });
                log(4, TAG, "widget and position loader deletion guard installed");
            } catch (Throwable error3) {
                log(6, TAG, "widget and position loader deletion guard failed: " + error3);
            }
            try {
                Class<?> cursor3 = Class.forName("com.android.launcher3.model.OplusLoaderCursor", false, loader);
                Class<?> itemClass2 = Class.forName("com.android.launcher3.model.data.ItemInfo", false, loader);
                final Field container2 = itemClass2.getField("container");
                Class<?> screens2 = Class.forName("com.android.launcher3.util.IntArray", false, loader);
                Executable placement2 = HookSymbols.method(cursor3, "checkItemPlacement", Boolean.TYPE, false, false, itemClass2, screens2);
                hook(placement2).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda12
                    public final Object intercept(XposedInterface.Chain chain) {
                        return this.f$0.lambda$onPackageLoaded$11(container2, chain);
                    }
                });
                log(4, TAG, "stored workspace placement scope installed");
            } catch (Throwable error4) {
                log(6, TAG, "stored workspace placement scope unavailable: " + error4);
            }
            try {
                Class<?> legacy2 = Class.forName("com.android.launcher3.model.OplusUnionGridCompatHelper", false, loader);
                Executable compat2 = HookSymbols.method(legacy2, "updateGridIfNeeded", Void.TYPE, true, false, Context.class, cls);
                hook(compat2).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda13
                    public final Object intercept(XposedInterface.Chain chain) {
                        return this.f$0.lambda$onPackageLoaded$12(chain);
                    }
                });
                log(4, TAG, "legacy grid compat hook installed");
            } catch (Throwable error5) {
                log(6, TAG, "legacy grid compat hook failed: " + error5);
            }
            try {
                Class<?> gridConfig2 = HookSymbols.classByAnyName(loader, "wjb", "com.android.launcher.c6");
                Executable read2 = HookSymbols.method(gridConfig2, "b", int[].class, true, false, Context.class);
                hook(read2).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda14
                    public final Object intercept(XposedInterface.Chain chain) {
                        return this.f$0.lambda$onPackageLoaded$13(chain);
                    }
                });
                log(4, TAG, "native grid source hook installed");
            } catch (Throwable error6) {
                log(6, TAG, "native grid source hook failed: " + error6);
            }
            try {
                Class<?> arrangement4 = HookSymbols.classByAnyName(loader, "com.android.launcher.layout.i", str);
                Executable isCompact2 = HookSymbols.method(arrangement4, "c", Boolean.TYPE, true, true, new Class[0]);
                hook(isCompact2).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda15
                    public final Object intercept(XposedInterface.Chain chain) {
                        return this.f$0.lambda$onPackageLoaded$14(chain);
                    }
                });
                log(4, TAG, "FREE model query installed: " + isCompact2);
            } catch (Throwable error7) {
                log(6, TAG, "CRITICAL: FREE model query hook failed; startup compact reflow is still possible: " + error7);
            }
            try {
                Class<?> arrangement5 = HookSymbols.classByAnyName(loader, "com.android.launcher.layout.i", str);
                Executable setMode2 = HookSymbols.method(arrangement5, "e", Void.TYPE, true, true, Boolean.TYPE);
                hook(setMode2).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda16
                    public final Object intercept(XposedInterface.Chain chain) {
                        return this.f$0.lambda$onPackageLoaded$15(chain);
                    }
                });
                log(4, TAG, "FREE native mode setter installed: " + setMode2);
            } catch (Throwable error8) {
                log(6, TAG, "FREE native mode setter hook failed: " + error8);
            }
            try {
                Class<?> arrangement6 = HookSymbols.classByAnyName(loader, "com.android.launcher.layout.i", str);
                Executable initMode2 = HookSymbols.method(arrangement6, "b", Void.TYPE, true, true, Context.class);
                hook(initMode2).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda17
                    public final Object intercept(XposedInterface.Chain chain) {
                        return this.f$0.lambda$onPackageLoaded$16(chain);
                    }
                });
                log(4, TAG, "FREE layout preference initializer installed: " + initMode2);
            } catch (Throwable error9) {
                log(6, TAG, "FREE layout preference initializer failed: " + error9);
            }
            try {
                final Class cursor4 = Class.forName("com.android.launcher3.model.OplusLoaderCursor", false, loader);
                Executable commit2 = HookSymbols.method(cursor4, "commitUpdate", Void.TYPE, false, false, new Class[0]);
                hook(commit2).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda27
                    public final Object intercept(XposedInterface.Chain chain) {
                        return this.f$0.lambda$onPackageLoaded$17(cursor4, chain);
                    }
                });
                log(4, TAG, "FREE startup coordinate write protection installed");
            } catch (Throwable error10) {
                log(6, TAG, "FREE coordinate write protection failed: " + error10);
            }
            try {
                helperClass = HookSymbols.classByAnyName(loader, "yn9", "j5.i");
                final Class pairClass2 = Class.forName("kotlin.Pair", false, loader);
                final Constructor pairConstructor2 = pairClass2.getConstructor(Object.class, Object.class);
                if ("yn9".equals(helperClass.getName())) {
                    str2 = "v";
                } else {
                    str2 = "I";
                }
                Executable effective2 = HookSymbols.method(helperClass, str2, pairClass2, false, false, pairClass2);
                log(4, TAG, "resolved model loader boundary symbol: " + effective2);
                hook(effective2).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda28
                    public final Object intercept(XposedInterface.Chain chain) {
                        return this.f$0.lambda$onPackageLoaded$18(pairClass2, loader, pairConstructor2, chain);
                    }
                });
                log(4, TAG, "final model/loader grid bounds hook installed");
            } catch (Throwable error11) {
                log(6, TAG, "final model/loader grid bounds hook failed: " + error11);
            }
            try {
                Class<?> workspace2 = Class.forName("com.android.launcher3.Workspace", false, loader);
                Executable setInsets2 = HookSymbols.method(workspace2, "setInsets", Void.TYPE, false, false, Rect.class);
                hook(setInsets2).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda29
                    public final Object intercept(XposedInterface.Chain chain) {
                        return this.f$0.lambda$onPackageLoaded$19(chain);
                    }
                });
                log(4, TAG, "workspace padding customization installed (17.5.5 Workspace.setInsets)");
            } catch (Throwable error12) {
                log(6, TAG, "workspace padding customization hook failed: " + error12);
            }
            installDockOffsetHook(loader);
            installPortraitViewportHook(loader);
            try {
                Class<?> page4 = Class.forName("com.android.launcher3.OplusCellLayout", false, loader);
                declaredConstructors = page4.getDeclaredConstructors();
                length = declaredConstructors.length;
                while (i < length) {
                    constructor = declaredConstructors[i];
                    parameters = constructor.getParameterTypes();
                    if (parameters.length != 0 && Context.class.isAssignableFrom(parameters[0]) && !constructor.isSynthetic()) {
                        hook(constructor).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda30
                            public final Object intercept(XposedInterface.Chain chain) {
                                return this.f$0.lambda$onPackageLoaded$20(loader, chain);
                            }
                        });
                    }
                }
                log(4, TAG, "workspace constructor hooks installed");
            } catch (Throwable error13) {
                log(6, TAG, "workspace constructor hooks failed: " + error13);
            }
            try {
                Class<?> page5 = Class.forName("com.android.launcher3.OplusCellLayout", false, loader);
                Executable set4 = HookSymbols.method(page5, "setGridSize", Void.TYPE, false, false, Integer.TYPE, Integer.TYPE);
                hook(set4).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda1
                    public final Object intercept(XposedInterface.Chain chain) {
                        return this.f$0.lambda$onPackageLoaded$21(loader, chain);
                    }
                });
                log(4, TAG, "workspace 2-arg grid hook installed");
            } catch (Throwable error14) {
                log(6, TAG, "workspace 2-arg grid hook failed: " + error14);
            }
            try {
                Class<?> base2 = Class.forName("com.android.launcher3.CellLayout", false, loader);
                Executable set5 = HookSymbols.method(base2, "setGridSize", Void.TYPE, false, false, Integer.TYPE, Integer.TYPE, Boolean.TYPE);
                hook(set5).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda2
                    public final Object intercept(XposedInterface.Chain chain) {
                        return this.f$0.lambda$onPackageLoaded$22(loader, chain);
                    }
                });
                log(4, TAG, "workspace 3-arg grid hook installed");
            } catch (Throwable error15) {
                log(6, TAG, "workspace 3-arg grid hook failed: " + error15);
            }
            try {
                Class<?> page6 = Class.forName("com.android.launcher3.OplusCellLayout", false, loader);
                Executable set6 = HookSymbols.method(page6, "setGridCellSize", Void.TYPE, false, false, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
                hook(set6).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda3
                    public final Object intercept(XposedInterface.Chain chain) {
                        return this.f$0.lambda$onPackageLoaded$23(chain);
                    }
                });
                log(4, TAG, "workspace rotation grid hook installed");
            } catch (Throwable error16) {
                log(6, TAG, "workspace rotation grid hook failed: " + error16);
            }
            try {
                Class<?> cell2 = Class.forName("com.android.launcher3.OplusCellLayout", false, loader);
                Executable compact2 = HookSymbols.method(cell2, "fillUpEmptyCell", Void.TYPE, false, false, cls, cls, Boolean.TYPE, Boolean.TYPE);
                hook(compact2).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda4
                    public final Object intercept(XposedInterface.Chain chain) {
                        return this.f$0.lambda$onPackageLoaded$24(chain);
                    }
                });
                log(4, TAG, "free-placement compaction hook installed");
            } catch (Throwable error17) {
                log(6, TAG, "free-placement hook failed: " + error17);
            }
            try {
                Class<?> settings2 = Class.forName("com.android.launcher3.LauncherSettings$Settings", false, loader);
                Executable call2 = HookSymbols.method(settings2, "call", Bundle.class, true, false, ContentResolver.class, String.class, String.class);
                hook(call2).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda5
                    public final Object intercept(XposedInterface.Chain chain) {
                        return this.f$0.lambda$onPackageLoaded$25(chain);
                    }
                });
                log(4, TAG, "migration-failure DB reset guard installed");
            } catch (Throwable error18) {
                log(6, TAG, "migration-failure DB reset guard failed: " + error18);
            }
            try {
                Class<?> migration3 = Class.forName("com.android.launcher3.model.GridSizeMigrationTaskV2", false, loader);
                Executable migrate3 = HookSymbols.method(migration3, "migrateGridIfNeeded", Boolean.TYPE, true, false, Context.class);
                hook(migrate3).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda6
                    public final Object intercept(XposedInterface.Chain chain) {
                        return this.f$0.lambda$onPackageLoaded$26(loader, chain);
                    }
                });
                log(4, TAG, "expansion-safe migration hook installed");
            } catch (Throwable error19) {
                log(6, TAG, "migration hook failed: " + error19);
            }
            try {
                Class<?> migration4 = Class.forName("com.android.launcher3.model.GridSizeMigrationTaskV2", false, loader);
                Class<?> profile2 = Class.forName("com.android.launcher3.OplusInvariantDeviceProfile", false, loader);
                Executable migrate4 = HookSymbols.method(migration4, "migrateGridIfNeeded", Boolean.TYPE, true, false, Context.class, profile2);
                hook(migrate4).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda8
                    public final Object intercept(XposedInterface.Chain chain) {
                        return this.f$0.lambda$onPackageLoaded$27(loader, chain);
                    }
                });
                log(4, TAG, "secondary non-preview expansion guard installed");
            } catch (Throwable error20) {
                log(5, TAG, "secondary migration overload unavailable: " + error20);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onPackageLoaded$7(ClassLoader loader, XposedInterface.Chain chain) throws Throwable {
        refresh();
        if (this.requestedColumns > 0 && this.requestedRows > 0) {
            Object result = chain.proceed(new Object[]{Integer.valueOf(this.requestedColumns), Integer.valueOf(this.requestedRows)});
            synchronizeIdpAxes(chain.getThisObject(), loader);
            return result;
        }
        Object result2 = chain.proceed();
        return result2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onPackageLoaded$8(ClassLoader loader, XposedInterface.Chain chain) throws Throwable {
        refresh();
        Context context = (Context) chain.getArgs().get(0);
        if (this.requestedColumns > 0 && this.requestedRows > 0) {
            try {
                synchronizeOplusGrid(context, loader);
            } catch (Throwable error) {
                log(6, TAG, "persistent grid sync failed: " + error);
            }
        }
        Object result = chain.proceed();
        if (this.requestedColumns > 0 && this.requestedRows > 0) {
            try {
                Object profile = chain.getThisObject();
                int[] target = effectiveWorkspaceGrid(loader);
                int x = integer(profile, "getNumColumns");
                int y = integer(profile, "getNumRows");
                if (x != target[0] || y != target[1]) {
                    Method set = HookSymbols.method(profile.getClass(), "setColumnsAndRows", Void.TYPE, false, false, Integer.TYPE, Integer.TYPE);
                    set.invoke(profile, Integer.valueOf(this.requestedColumns), Integer.valueOf(this.requestedRows));
                    synchronizeIdpAxes(profile, loader);
                    x = integer(profile, "getNumColumns");
                    y = integer(profile, "getNumRows");
                }
                if (x != target[0] || y != target[r6]) {
                    log(6, TAG, "IDP axes mismatch after init: " + x + "x" + y + " expected " + target[0] + "x" + target[r6]);
                }
                Class<?> config = HookSymbols.classByAnyName(loader, "wjb", "com.android.launcher.c6");
                boolean newConfig = "wjb".equals(config.getName());
                Field xField = HookSymbols.field(config, newConfig ? "h" : "f1273g", Integer.TYPE, true, false);
                Field yField = HookSymbols.field(config, newConfig ? "i" : "h", Integer.TYPE, true, false);
                xField.setInt(null, x);
                yField.setInt(null, y);
                log(4, TAG, "IDP final grid " + x + "x" + y + ", configured " + this.requestedColumns + "x" + this.requestedRows);
            } catch (Throwable error2) {
                log(6, TAG, "IDP final grid check failed: " + error2);
            }
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onPackageLoaded$9(Constructor pairCtor, Field landscapeCache, XposedInterface.Chain chain) throws Throwable {
        Object effective;
        refresh();
        if (this.requestedColumns == 0 || this.requestedRows == 0) {
            return chain.proceed();
        }
        try {
            int orientation = ((Integer) chain.getArgs().get(0)).intValue();
            Object horizontal = pairCtor.newInstance(Integer.valueOf(this.requestedColumns), Integer.valueOf(this.requestedRows));
            landscapeCache.set(null, horizontal);
            if (orientation == 1) {
                effective = pairCtor.newInstance(Integer.valueOf(this.requestedRows), Integer.valueOf(this.requestedColumns));
            } else {
                effective = horizontal;
            }
            String fingerprint = this.requestedColumns + "x" + this.requestedRows;
            if (!fingerprint.equals(this.lastRotationGridLog)) {
                this.lastRotationGridLog = fingerprint;
                log(4, TAG, "rotation/loader bounds synchronized: " + fingerprint + " (portrait " + this.requestedRows + "x" + this.requestedColumns + ")");
            }
            return effective;
        } catch (Throwable error) {
            log(6, TAG, "rotation grid override failed: " + error);
            return chain.proceed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onPackageLoaded$10(XposedInterface.Chain chain) throws Throwable {
        refresh();
        String reason = (String) chain.getArgs().get(0);
        if (this.requestedColumns <= 0 || this.requestedRows <= 0) {
            return chain.proceed();
        }
        try {
            Cursor current = (Cursor) chain.getThisObject();
            int container = current.getInt(current.getColumnIndexOrThrow("container"));
            if (container != -100) {
                return chain.proceed();
            }
            int id = current.getInt(current.getColumnIndexOrThrow("_id"));
            int itemType = current.getInt(current.getColumnIndexOrThrow("itemType"));
            int x = current.getInt(current.getColumnIndexOrThrow("cellX"));
            int y = current.getInt(current.getColumnIndexOrThrow("cellY"));
            int spanX = current.getInt(current.getColumnIndexOrThrow("spanX"));
            int spanY = current.getInt(current.getColumnIndexOrThrow("spanY"));
            boolean widget = GridIntegrity.shouldRetainWidgetLoaderRow(container, itemType, reason, true);
            boolean overlap = GridIntegrity.shouldRetainRejectedItem(reason, container, x, y, spanX, spanY, this.requestedColumns, this.requestedRows);
            if (widget || overlap) {
                log(6, TAG, "preserved rejected workspace DB row id=" + id + ", type=" + itemType + ", pos=" + x + "," + y + ", span=" + spanX + "x" + spanY + ", reason=" + reason);
                return null;
            }
            if (itemType == 4 || itemType == 99) {
                log(6, TAG, "widget loader requested native deletion id=" + id + ", reason=" + reason);
            }
            return chain.proceed();
        } catch (Throwable error) {
            log(6, TAG, "layout deletion guard unable to inspect row: " + error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onPackageLoaded$11(Field container, XposedInterface.Chain chain) throws Throwable {
        refresh();
        Object item = chain.getArgs().get(0);
        if (this.requestedColumns <= 0 || this.requestedRows <= 0 || item == null || container.getInt(item) != -100) {
            return chain.proceed();
        }
        boolean wasChecking = Boolean.TRUE.equals(this.checkingStoredWorkspaceCells.get());
        this.checkingStoredWorkspaceCells.set(true);
        try {
            Object result = chain.proceed();
            if (!wasChecking) {
                this.checkingStoredWorkspaceCells.remove();
            }
            if (Boolean.FALSE.equals(result)) {
                try {
                    int x = integer(item, "getCellX");
                    int y = integer(item, "getCellY");
                    int w = integer(item, "getSpanX");
                    int h = integer(item, "getSpanY");
                    log(6, TAG, "workspace loader rejected position " + x + "," + y + " span " + w + "x" + h + "; configured landscape " + this.requestedColumns + "x" + this.requestedRows);
                } catch (Throwable error) {
                    log(5, TAG, "workspace placement failure: " + error);
                }
            }
            return result;
        } catch (Throwable th) {
            if (!wasChecking) {
                this.checkingStoredWorkspaceCells.remove();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onPackageLoaded$12(XposedInterface.Chain chain) throws Throwable {
        refresh();
        if (this.requestedColumns <= 0 || this.requestedRows <= 0) {
            return chain.proceed();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onPackageLoaded$13(XposedInterface.Chain chain) throws Throwable {
        Object result = chain.proceed();
        refresh();
        if (this.requestedColumns <= 0 || this.requestedRows <= 0) {
            return result;
        }
        return new int[]{this.requestedColumns, this.requestedRows};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onPackageLoaded$14(XposedInterface.Chain chain) throws Throwable {
        refresh();
        if (LayoutPersistencePolicy.forceFree(this.requestedColumns, this.requestedRows, this.keepEmptySlots)) {
            if (!this.freeModeQueryObserved) {
                this.freeModeQueryObserved = true;
                log(4, TAG, "FREE loader mode ACTIVE; native compact repacking is disabled");
            }
            return Boolean.FALSE;
        }
        return chain.proceed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onPackageLoaded$15(XposedInterface.Chain chain) throws Throwable {
        refresh();
        if (LayoutPersistencePolicy.forceFree(this.requestedColumns, this.requestedRows, this.keepEmptySlots)) {
            return chain.proceed(new Object[]{Boolean.FALSE});
        }
        return chain.proceed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onPackageLoaded$16(XposedInterface.Chain chain) throws Throwable {
        refresh();
        Context context = (Context) chain.getArgs().get(0);
        if (this.requestedColumns > 0 && this.requestedRows > 0) {
            SharedPreferences prefs = context.getSharedPreferences(OPLUS_PREFS, 0);
            if (this.keepEmptySlots) {
                if (prefs.getBoolean("layout_is_compact", true) || !prefs.contains("olaunchermod_previous_compact")) {
                    SharedPreferences.Editor editor = prefs.edit();
                    if (!prefs.contains("olaunchermod_previous_compact")) {
                        editor.putBoolean("olaunchermod_previous_compact", prefs.getBoolean("layout_is_compact", true));
                    }
                    editor.putBoolean("layout_is_compact", false).commit();
                }
            } else if (prefs.contains("olaunchermod_previous_compact")) {
                boolean previous = prefs.getBoolean("olaunchermod_previous_compact", true);
                prefs.edit().putBoolean("layout_is_compact", previous).remove("olaunchermod_previous_compact").commit();
            }
        }
        return chain.proceed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onPackageLoaded$17(Class cursor, XposedInterface.Chain chain) throws Throwable {
        refresh();
        if (LayoutPersistencePolicy.forceFree(this.requestedColumns, this.requestedRows, this.keepEmptySlots)) {
            try {
                Field updates = HookSymbols.field(cursor, "mUpdateItemList", ArrayList.class, false, false);
                ArrayList<?> list = (ArrayList) updates.get(chain.getThisObject());
                if (list != null && !list.isEmpty()) {
                    log(6, TAG, "blocked " + list.size() + " automatic COMPACT coordinate DB updates while FREE layout is configured");
                    return null;
                }
                return null;
            } catch (Throwable error) {
                log(5, TAG, "position-update diagnostic failed: " + error);
                return null;
            }
        }
        return chain.proceed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onPackageLoaded$18(Class pairClass, ClassLoader loader, Constructor pairConstructor, XposedInterface.Chain chain) throws Throwable {
        int[] bounds;
        refresh();
        Object nativeResult = chain.proceed();
        if (this.requestedColumns <= 0 || this.requestedRows <= 0) {
            return nativeResult;
        }
        try {
            int nativeX = ((Number) pairClass.getMethod("c", new Class[0]).invoke(nativeResult, new Object[0])).intValue();
            int nativeY = ((Number) pairClass.getMethod("d", new Class[0]).invoke(nativeResult, new Object[0])).intValue();
            boolean stored = Boolean.TRUE.equals(this.checkingStoredWorkspaceCells.get());
            if (stored) {
                bounds = GridIntegrity.canonicalLoaderBounds(this.requestedColumns, this.requestedRows, nativeX, nativeY);
            } else {
                bounds = effectiveWorkspaceGrid(launcherContext(loader), nativeX, nativeY);
            }
            Object result = pairConstructor.newInstance(Integer.valueOf(bounds[0]), Integer.valueOf(bounds[1]));
            if (stored) {
                recordLoaderBounds(loader, nativeResult, bounds[0], bounds[1]);
            }
            return result;
        } catch (Throwable error) {
            log(6, TAG, "final loader bounds override failed: " + error);
            return nativeResult;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onPackageLoaded$19(XposedInterface.Chain chain) throws Throwable {
        int width;
        Object result = chain.proceed();
        refresh();
        WorkspaceMarginConfig margins = this.workspaceMargins;
        if (!margins.isDefault() && (chain.getThisObject() instanceof View)) {
            try {
                View view = (View) chain.getThisObject();
                int[] original = {view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom()};
                DisplayMetrics metrics = view.getResources().getDisplayMetrics();
                if (view.getWidth() <= 0) {
                    width = metrics.widthPixels;
                } else {
                    try {
                        width = view.getWidth();
                    } catch (Throwable th) {
                        error = th;
                        log(6, TAG, "workspace margin application failed: " + error);
                        return result;
                    }
                }
                int width2 = width;
                int height = view.getHeight() > 0 ? view.getHeight() : metrics.heightPixels;
                int[] axes = GridOrientation.current(view.getContext(), 8, 4, 8, 4);
                boolean isPortrait = axes[0] == 4;
                int[] adjusted = margins.adjust(original, metrics.density, width2, height, isPortrait);
                if (!Arrays.equals(original, adjusted)) {
                    view.setPadding(adjusted[0], adjusted[1], adjusted[2], adjusted[3]);
                }
                try {
                    recordMarginState(view.getContext(), margins, original, adjusted, isPortrait);
                } catch (Throwable th2) {
                    error = th2;
                    log(6, TAG, "workspace margin application failed: " + error);
                }
            } catch (Throwable th3) {
                error = th3;
            }
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onPackageLoaded$20(ClassLoader loader, XposedInterface.Chain chain) throws Throwable {
        Object result = chain.proceed();
        refresh();
        if (chain.getArgs().size() > 0 && (chain.getArgs().get(0) instanceof Context)) {
            ensureWorkspaceGrid(chain.getThisObject(), (Context) chain.getArgs().get(0), loader, "page_created");
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onPackageLoaded$21(ClassLoader loader, XposedInterface.Chain chain) throws Throwable {
        ClassLoader loader2;
        refresh();
        Object cell = chain.getThisObject();
        if (!isWorkspaceCell(cell) || this.requestedColumns <= 0) {
            return chain.proceed();
        }
        int[] effective = effectiveWorkspaceGrid(((View) cell).getContext(), 0, 0);
        Object result = chain.proceed(new Object[]{Integer.valueOf(effective[0]), Integer.valueOf(effective[1])});
        syncWorkspaceOccupancy(cell, loader, "setGridSize_2");
        try {
            int[] actual = actualGrid(cell);
            try {
                recordGridState(((View) cell).getContext(), "setGridSize_2", loader, actual[0], actual[1]);
            } catch (Throwable th) {
                loader2 = th;
                log(5, TAG, "2-arg workspace diagnostic failed: " + loader2);
            }
        } catch (Throwable th2) {
            loader2 = th2;
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onPackageLoaded$22(ClassLoader loader, XposedInterface.Chain chain) throws Throwable {
        refresh();
        Object cell = chain.getThisObject();
        if (!isWorkspaceCell(cell) || this.requestedColumns <= 0) {
            return chain.proceed();
        }
        int[] effective = effectiveWorkspaceGrid(((View) cell).getContext(), 0, 0);
        boolean relayout = ((Boolean) chain.getArgs().get(2)).booleanValue();
        Object result = chain.proceed(new Object[]{Integer.valueOf(effective[0]), Integer.valueOf(effective[1]), Boolean.valueOf(relayout)});
        syncWorkspaceOccupancy(cell, loader, "setGridSize_3");
        try {
            int[] actual = actualGrid(cell);
            recordGridState(((View) cell).getContext(), "setGridSize_3", loader, actual[0], actual[1]);
        } catch (Throwable error) {
            log(5, TAG, "3-arg workspace diagnostic failed: " + error);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onPackageLoaded$23(XposedInterface.Chain chain) throws Throwable {
        refresh();
        if (!isWorkspaceCell(chain.getThisObject()) || this.requestedColumns <= 0) {
            return chain.proceed();
        }
        int[] effective = effectiveWorkspaceGrid(((View) chain.getThisObject()).getContext(), 0, 0);
        Object[] args = chain.getArgs().toArray();
        args[0] = Integer.valueOf(effective[0]);
        args[1] = Integer.valueOf(effective[1]);
        return chain.proceed(args);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onPackageLoaded$24(XposedInterface.Chain chain) throws Throwable {
        refresh();
        if (this.requestedColumns > 0 && this.requestedRows > 0 && this.keepEmptySlots && isWorkspaceCell(chain.getThisObject())) {
            return null;
        }
        return chain.proceed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onPackageLoaded$25(XposedInterface.Chain chain) throws Throwable {
        if ("create_empty_db".equals(chain.getArgs().get(1)) && Boolean.TRUE.equals(this.migrationResetPending.get()) && this.requestedColumns > 0) {
            this.migrationResetPending.remove();
            log(6, TAG, "prevented destructive launcher DB reset after failed custom-grid migration");
            return new Bundle();
        }
        return chain.proceed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onPackageLoaded$26(ClassLoader loader, XposedInterface.Chain chain) throws Throwable {
        refresh();
        this.migrationResetPending.remove();
        try {
            Context context = (Context) chain.getArgs().get(0);
            if (this.requestedColumns > 0 && this.requestedRows > 0) {
                Class<?> app = Class.forName("com.android.launcher3.LauncherAppState", false, loader);
                Object idp = app.getMethod("getIDP", Context.class).invoke(null, context);
                if (idp == null) {
                    log(6, TAG, "skip destructive migration: IDP unavailable");
                    return Boolean.TRUE;
                }
                int actualX = integer(idp, "getNumColumns");
                int actualY = integer(idp, "getNumRows");
                if (!GridIntegrity.isCanonicalMigrationTarget(this.requestedColumns, this.requestedRows, actualX, actualY)) {
                    log(6, TAG, "skip destructive migration: IDP " + actualX + "x" + actualY + " != landscape " + this.requestedColumns + "x" + this.requestedRows);
                    return Boolean.TRUE;
                }
            }
            if (preserveExpansion(context, loader)) {
                return Boolean.TRUE;
            }
        } catch (Throwable error) {
            log(5, TAG, "native migration retained: " + error);
        }
        Object result = chain.proceed();
        if (Boolean.FALSE.equals(result) && this.requestedColumns > 0) {
            this.migrationResetPending.set(Boolean.TRUE);
            log(6, TAG, "native grid migration failed; blocking automatic create_empty_db on this loader thread");
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onPackageLoaded$27(ClassLoader loader, XposedInterface.Chain chain) throws Throwable {
        refresh();
        if (chain.getArgs().get(1) == null && this.requestedColumns > 0) {
            try {
                if (preserveExpansion((Context) chain.getArgs().get(0), loader)) {
                    return Boolean.TRUE;
                }
            } catch (Throwable error) {
                log(5, TAG, "secondary migration guard failed: " + error);
            }
        }
        return chain.proceed();
    }

    private void installIndicatorActivityHook(ClassLoader loader) {
        try {
            Class<?> entry = Class.forName("com.android.launcher3.search.IndicatorEntry", false, loader);
            Class<?> launcher = Class.forName("com.android.launcher.Launcher", false, loader);
            Method start = HookSymbols.method(entry, "doRealStartIndicatorApp", Boolean.TYPE, false, false, Intent.class);
            final Field launcherField = HookSymbols.field(entry, "mLauncher", launcher, false, false);
            hook(start).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda23
                public final Object intercept(XposedInterface.Chain chain) {
                    return this.f$0.lambda$installIndicatorActivityHook$29(launcherField, chain);
                }
            });
            log(4, TAG, "custom indicator activity hook installed");
        } catch (Throwable error) {
            log(5, TAG, "custom indicator activity hook unavailable: " + error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$installIndicatorActivityHook$29(Field launcherField, XposedInterface.Chain chain) throws Throwable {
        final ComponentName component;
        refresh();
        IndicatorActivityConfig config = this.indicatorActivity;
        if (!config.enabled()) {
            return chain.proceed();
        }
        Intent original = (Intent) chain.getArgs().get(0);
        String target = original == null ? null : config.targetFor(original.getAction(), original.getPackage());
        if (target != null && (component = ComponentName.unflattenFromString(target)) != null) {
            try {
                Context launcherContext = (Context) launcherField.get(chain.getThisObject());
                Context context = launcherContext.getApplicationContext();
                PackageManager pm = context.getPackageManager();
                if (pm.getActivityInfo(component, 0).exported) {
                    Intent query = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setPackage(component.getPackageName());
                    boolean isLauncherActivity = pm.queryIntentActivities(query, 0).stream().anyMatch(new Predicate() { // from class: com.yu4032.olaunchermod.LauncherModule$$ExternalSyntheticLambda25
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return component.getClassName().equals(((ResolveInfo) obj).activityInfo.name);
                        }
                    });
                    Intent intent = isLauncherActivity ? Intent.makeMainActivity(component) : new Intent().setComponent(component);
                    context.startActivity(intent.addFlags(268435456));
                    return true;
                }
                log(5, TAG, "indicator target is no longer exported: " + component.flattenToShortString());
                return chain.proceed();
            } catch (ActivityNotFoundException | PackageManager.NameNotFoundException | IllegalAccessException | SecurityException error) {
                log(5, TAG, "indicator target unavailable: " + component.flattenToShortString() + ", " + error);
            }
        }
        return chain.proceed();
    }
}
