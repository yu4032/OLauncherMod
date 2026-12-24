package com.yu4032.olaunchermod;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Point;
import android.view.ViewGroup;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import android.view.ViewTreeObserver;
import android.widget.TextView;

import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Objects;

import io.github.libxposed.api.XposedModule;
import io.github.libxposed.api.XposedModuleInterface;

/**
 * Keeps ColorOS Launcher grid settings consistent with its persisted grid state.
 * The module does not rewrite desktop item coordinates.
 */
public final class LauncherModule extends XposedModule {
    private static final String TAG = "OLauncherMod";
    private static final String OPLUS_PREFS = "com.android.launcher_unique_shared_prefs";

    private volatile ModuleConfigStore configStore = ModuleConfigStore.defaults();
    private volatile LauncherGridSymbols gridSymbols = LauncherGridSymbols.EMPTY;
    private volatile int requestedColumns;
    private volatile int requestedRows;
    private volatile boolean keepEmptySlots = true;
    private volatile WorkspaceMarginConfig workspaceMargins = WorkspaceMarginConfig.DEFAULT;
    private volatile DockOffsetConfig dockOffset = DockOffsetConfig.DEFAULT;
    private volatile IndicatorOffsetConfig indicatorOffset = IndicatorOffsetConfig.DEFAULT;
    private volatile IndicatorActivityConfig indicatorActivity = IndicatorActivityConfig.DEFAULT;
    private volatile String lastMarginReport = "";
    private volatile String lastDockReport = "";
    private volatile String lastViewportReport = "";
    // A layout change requires a fresh Launcher process, never a mid-drag
    // configuration swap between live views, loader and database.
    // Latch only after a valid config is loaded or all storage tiers are mounted.
    private volatile boolean configInitialized;
    private boolean pendingStorageLogged;
    private volatile String lastRotationGridLog = "";
    private volatile String lastGridReport = "";
    private volatile String lastLoaderBoundsReport = "";
    private volatile boolean freeModeQueryObserved;
    private final ThreadLocal<Boolean> checkingStoredWorkspaceCells = new ThreadLocal<>();
    private final ThreadLocal<Boolean> migrationResetPending = new ThreadLocal<>();

    private volatile DockGeometry dockGeometry;

    private DockGeometry dockGeometry() {
        DockGeometry current = dockGeometry;
        if (current != null) return current;
        synchronized (this) {
            if (dockGeometry != null) return dockGeometry;
            ModuleConfigStore.ReadResult result = configStore.readFirstLine(DockGeometry.FILE_NAME);
            if (result.line() == null && (!result.storageReady() || result.error() != null)) {
                return DockGeometry.NATIVE;
            }
            try {
                dockGeometry = DockGeometry.parse(result.line());
            } catch (IllegalArgumentException error) {
                dockGeometry = DockGeometry.NATIVE;
                log(Log.WARN, TAG, "invalid Dock geometry; leaving native appearance: " + error);
            }
            return dockGeometry;
        }
    }

    private void refresh() {
        if (configInitialized) return;
        synchronized (this) {
            if (configInitialized) return;
            ModuleConfigStore store = configStore;

            ModuleConfigStore.ReadResult indicatorResult =
                    store.readFirstLine(ModuleConfigStore.INDICATOR_FILE);
            if (indicatorResult.line() != null) {
                indicatorActivity = IndicatorActivityConfig.parse(indicatorResult.line());
            } else if (indicatorResult.error() != null) {
                log(Log.WARN, TAG, "indicator activity configuration read failed: "
                        + indicatorResult.error());
            }

            // Independent of launcher_grid: users may adjust native margins
            // without enabling a custom grid.
            ModuleConfigStore.ReadResult marginsResult =
                    store.readFirstLine(ModuleConfigStore.MARGINS_FILE);
            if (marginsResult.line() != null) {
                try {
                    workspaceMargins = WorkspaceMarginConfig.parse(marginsResult.line());
                } catch (Exception error) {
                    log(Log.ERROR, TAG, "invalid workspace margins, retaining native geometry: "
                            + error);
                    workspaceMargins = WorkspaceMarginConfig.DEFAULT;
                }
            } else if (marginsResult.error() != null) {
                log(Log.WARN, TAG, "workspace margins read failed: " + marginsResult.error());
            }

            ModuleConfigStore.ReadResult dockResult =
                    store.readFirstLine(ModuleConfigStore.DOCK_FILE);
            if (dockResult.line() != null) {
                try {
                    dockOffset = DockOffsetConfig.parse(dockResult.line());
                } catch (Exception error) {
                    log(Log.ERROR, TAG, "invalid dock offset, retaining native geometry: "
                            + error);
                    dockOffset = DockOffsetConfig.DEFAULT;
                }
            } else if (dockResult.error() != null) {
                log(Log.WARN, TAG, "dock offset read failed: " + dockResult.error());
            }

            ModuleConfigStore.ReadResult indicatorOffsetResult =
                    store.readFirstLine(ModuleConfigStore.INDICATOR_OFFSET_FILE);
            if (indicatorOffsetResult.line() != null) {
                try {
                    indicatorOffset = IndicatorOffsetConfig.parse(indicatorOffsetResult.line());
                } catch (Exception error) {
                    log(Log.ERROR, TAG, "invalid indicator offset, retaining native geometry: "
                            + error);
                    indicatorOffset = IndicatorOffsetConfig.DEFAULT;
                }
            } else if (indicatorOffsetResult.error() != null) {
                log(Log.WARN, TAG, "indicator offset read failed: "
                        + indicatorOffsetResult.error());
            }

            ModuleConfigStore.ReadResult gridResult =
                    store.readFirstLine(ModuleConfigStore.GRID_FILE);
            boolean gridLoaded = false;
            if (gridResult.line() != null) {
                try {
                    String[] parts = gridResult.line().trim().split("\\s+");
                    if (parts.length >= 2 && parts.length <= 3) {
                        int columns = Integer.parseInt(parts[0]);
                        int rows = Integer.parseInt(parts[1]);
                        // This Launcher build parses DeviceGridState axes as single digits.
                        if (columns >= 4 && columns <= 8 && rows >= 3 && rows <= 8) {
                            requestedColumns = columns;
                            requestedRows = rows;
                            keepEmptySlots = parts.length < 3 || !"0".equals(parts[2]);
                            gridLoaded = true;
                            log(Log.INFO, TAG, "loaded grid " + columns + "x" + rows
                                    + " (keepEmpty=" + keepEmptySlots + ") from "
                                    + gridResult.sourceFile());
                        }
                    }
                } catch (Exception error) {
                    log(Log.WARN, TAG, "grid configuration parse failed: " + error);
                }
            } else if (gridResult.error() != null) {
                log(Log.WARN, TAG, "grid configuration read failed: " + gridResult.error());
            }

            if (gridLoaded || (gridResult.storageReady()
                    && marginsResult.storageReady()
                    && dockResult.storageReady()
                    && indicatorResult.storageReady())) {
                configInitialized = true;
            } else if (!pendingStorageLogged) {
                pendingStorageLogged = true;
                log(Log.WARN, TAG, "configuration storage not yet ready at boot; "
                        + "will retry loading custom grid on next hook");
            }
        }
    }

    /**
     * OplusInvariantDeviceProfile.injectPreInitGridExt reads the persistent
     * layout_cellcount_x/y values. Set them before it initializes the IDP.
     */
    private void synchronizeOplusGrid(Context context, ClassLoader loader) throws Exception {
        if (requestedColumns == 0 || requestedRows == 0) return;

        SharedPreferences prefs = context.getSharedPreferences(OPLUS_PREFS, Context.MODE_PRIVATE);
        if (prefs.getInt("layout_cellcount_x", -1) == requestedColumns
                && prefs.getInt("layout_cellcount_y", -1) == requestedRows) return;

        // Dynamically resolved from OplusInvariantDeviceProfile.injectPreInitGridExt DEX bytecode.
        DexMethodScanner.MethodRef saveRef = gridSymbols.saveLayoutInfo;
        Class<?> helper = saveRef != null
                ? Class.forName(saveRef.ownerBinaryName(), false, loader)
                : Class.forName("com.android.launcher.togglebar.LayoutSettingsHelper", false, loader);
        String saveName = saveRef != null ? saveRef.name() : "saveLayoutInfo";
        Method save = HookSymbols.method(helper, saveName,
                void.class, true, false, Context.class, int.class, int.class);
        save.invoke(null, context, requestedColumns, requestedRows);
        log(Log.INFO, TAG, "persistent grid synchronized to "
                + requestedColumns + "x" + requestedRows);
    }

    private static int integer(Object object, String method) throws Exception {
        return ((Number) object.getClass().getMethod(method).invoke(object)).intValue();
    }

    private static String string(Object object, String method) throws Exception {
        return (String) object.getClass().getMethod(method).invoke(object);
    }

    /**
     * On a grid expansion, old coordinates can be kept when every item fits,
     * database identity, hotseat capacity and device type stay unchanged.
     * All other migrations remain ColorOS Launcher's responsibility.
     */
    private boolean preserveExpansion(Context context, ClassLoader loader) throws Exception {
        if (requestedColumns == 0 || requestedRows == 0) return false;
        Class<?> app = Class.forName("com.android.launcher3.LauncherAppState", false, loader);
        Object idp = app.getMethod("getIDP", Context.class).invoke(null, context);
        if (idp == null) return false;

        Class<?> idpClass = Class.forName(
                "com.android.launcher3.InvariantDeviceProfile", false, loader);
        Class<?> stateClass = Class.forName(
                "com.android.launcher3.model.DeviceGridState", false, loader);
        Constructor<?> sourceCtor = stateClass.getConstructor(Context.class);
        Constructor<?> targetCtor = stateClass.getConstructor(idpClass);
        Object source = sourceCtor.newInstance(context);
        Object target = targetCtor.newInstance(idp);

        String sourceDb = string(source, "getDbFile");
        String targetDb = string(target, "getDbFile");
        boolean sameDatabase = sourceDb != null && !sourceDb.isEmpty()
                && Objects.equals(sourceDb, targetDb);
        boolean sameHotseat = integer(source, "getNumHotseat")
                == integer(target, "getNumHotseat");
        boolean sameDevice = integer(source, "getDeviceType")
                == integer(target, "getDeviceType");
        int oldColumns = integer(source, "getColumns");
        int oldRows = integer(source, "getRows");
        int newColumns = integer(target, "getColumns");
        int newRows = integer(target, "getRows");
        if (!LayoutPersistencePolicy.preserveOnExpansion(oldColumns, oldRows,
                newColumns, newRows, sameDatabase, sameHotseat, sameDevice)) {
            return false;
        }

        File file = context.getDatabasePath(targetDb);
        if (!file.isFile()) return false;
        // Record data anomalies, but never respond to a widget's old portrait
        // coordinates by invoking the native destructive/repacking migration.
        // All existing coordinates remain unchanged during pure expansion.
        try (SQLiteDatabase db = SQLiteDatabase.openDatabase(
                file.getPath(), null, SQLiteDatabase.OPEN_READONLY)) {
            java.util.List<GridIntegrity.Placement> placements = new java.util.ArrayList<>();
            try (Cursor cursor = db.rawQuery(
                    "SELECT screen,cellX,cellY,spanX,spanY,vCellX,vCellY "
                            + "FROM singledesktopitems WHERE container=-100", null)) {
                while (cursor.moveToNext()) {
                    if (cursor.isNull(0) || cursor.isNull(1) || cursor.isNull(2)
                            || cursor.isNull(3) || cursor.isNull(4)) continue;
                    placements.add(new GridIntegrity.Placement(
                            cursor.getInt(0), cursor.getInt(1), cursor.getInt(2),
                            cursor.getInt(3), cursor.getInt(4),
                            cursor.isNull(5) ? -1 : cursor.getInt(5),
                            cursor.isNull(6) ? -1 : cursor.getInt(6)));
                }
            }
            if (!GridIntegrity.canPreserveExpansion(
                    oldColumns, oldRows, newColumns, newRows, placements)) {
                log(Log.WARN, TAG, "preserving existing layout despite incompatible "
                        + "portrait coordinates/overlaps; never migrate widgets on "
                        + "pure expansion, records=" + placements.size());
            }
        } catch (Throwable error) {
            // A missing optional diagnostic column must not enable a
            // destructive migration on an otherwise same-DB grid expansion.
            log(Log.WARN, TAG, "expansion diagnostics unavailable: " + error);
        }

        try {
            stateClass.getMethod("writeToPrefs", Context.class).invoke(target, context);
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "migration metadata update failed; retaining "
                    + "original DB records: " + error);
        }
        log(Log.INFO, TAG, "preserved workspace DB without reflow on expansion "
                + oldColumns + "x" + oldRows + " -> " + newColumns + "x" + newRows);
        return true;
    }


    // LauncherApplication.q is set in attachBaseContext on 17.5.5,
    // before the IDP and model loader start.
    private Context launcherContext(ClassLoader loader) {
        try {
            Class<?> app = Class.forName(
                    "com.android.common.LauncherApplication", false, loader);
            Object value = HookSymbols.field(app, "q", Context.class,
                    true, false).get(null);
            return value instanceof Context ? (Context) value : null;
        } catch (Throwable ignored) {
            return null;
        }
    }

    /**
     * Stored 8x4 is a LANDSCAPE profile. The current orientation must come
     * from the real display/configuration, NOT uh9.c(): that method is a
     * tablet-layout feature predicate and may remain false in portrait.
     */
    private int[] effectiveWorkspaceGrid(ClassLoader loader) {
        return effectiveWorkspaceGrid(launcherContext(loader), 0, 0);
    }

    private int[] effectiveWorkspaceGrid(Context context,
            int nativeColumns, int nativeRows) {
        return GridOrientation.current(context,
                requestedColumns, requestedRows, nativeColumns, nativeRows);
    }

    /**
     * The 17.5.5 IDP's setColumnsAndRows can swap only if uh9.c() allows it.
     * Make the resulting fields agree with the physical display independently
     * of that feature flag. No database positions or widget spans are written.
     */
    private void synchronizeIdpAxes(Object profile, ClassLoader loader) {
        if (requestedColumns <= 0 || requestedRows <= 0 || profile == null) return;
        try {
            int[] expected = effectiveWorkspaceGrid(loader);
            int actualX = integer(profile, "getNumColumns");
            int actualY = integer(profile, "getNumRows");
            if (actualX == expected[0] && actualY == expected[1]) return;
            Class<?> idp = Class.forName(
                    "com.android.launcher3.InvariantDeviceProfile", false, loader);
            HookSymbols.field(idp, "mNumColumns", int.class, false, false)
                    .setInt(profile, expected[0]);
            HookSymbols.field(idp, "mNumRows", int.class, false, false)
                    .setInt(profile, expected[1]);
            log(Log.INFO, TAG, "corrected IDP orientation "
                    + actualX + "x" + actualY + " -> "
                    + expected[0] + "x" + expected[1]);
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "IDP orientation correction failed: " + error);
        }
    }

    private boolean isWorkspaceCell(Object instance) {
        // Exact class deliberately excludes Hotseat and Folder CellLayouts.
        if (instance == null || !instance.getClass().getName().equals(
                "com.android.launcher3.OplusCellLayout")) return false;
        try {
            return Boolean.TRUE.equals(instance.getClass().getMethod(
                    "isBelongToContainerType", int.class).invoke(instance, 0));
        } catch (Throwable error) {
            log(Log.WARN, TAG, "workspace type check failed: " + error);
            return false;
        }
    }

    private int[] actualGrid(Object cell) throws Exception {
        return new int[]{
                integer(cell, "getCountX"),
                integer(cell, "getCountY")
        };
    }

    /**
     * This is read by the settings Activity using its existing root reader.
     * It records the real CellLayout grid, not merely the configured dimensions.
     */
    private synchronized void recordGridState(Context context, String stage,
            ClassLoader loader, int actualX, int actualY) {
        try {
            File dir = context.getExternalFilesDir(null);
            if (dir == null) return;
            int[] effective = effectiveWorkspaceGrid(context, 0, 0);
            String value = "stage=" + stage + "\n"
                    + "configured_landscape=" + requestedColumns + "x" + requestedRows + "\n"
                    + "expected_workspace=" + effective[0] + "x" + effective[1] + "\n"
                    + "actual_workspace=" + actualX + "x" + actualY + "\n"
                    + "match=" + (actualX == effective[0] && actualY == effective[1]) + "\n";
            String identity = effective[0] + "x" + effective[1]
                    + "/" + actualX + "x" + actualY;
            if (identity.equals(lastGridReport)) return;
            lastGridReport = identity;
            try (java.io.FileOutputStream output = new java.io.FileOutputStream(
                    new File(dir, "launcher_grid_status"))) {
                output.write(value.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            }
            log(Log.INFO, TAG, "grid state: " + value.replace('\n', ' '));
        } catch (Throwable error) {
            log(Log.WARN, TAG, "unable to record actual grid: " + error);
        }
    }

    /**
     * Record the actual boundary given to the ColorOS model loader. Unlike
     * CellLayout.getCountX(), this determines whether a saved row will survive
     * OplusLoaderCursor.checkItemPlacement().
     */
    private synchronized void recordLoaderBounds(ClassLoader loader,
            Object nativeBounds, int finalColumns, int finalRows) {
        String value = "native_loader_bounds=" + nativeBounds + "\n"
                + "effective_loader_bounds=" + finalColumns + "x" + finalRows + "\n"
                + "configured_landscape=" + requestedColumns + "x" + requestedRows + "\n";
        if (value.equals(lastLoaderBoundsReport)) return;
        lastLoaderBoundsReport = value;
        try {
            Class<?> app = Class.forName(
                    "com.android.common.LauncherApplication", false, loader);
            Context context;
            try {
                // 17.5.5 stores its application context in public static q.
                context = (Context) HookSymbols.field(app, "q",
                        Context.class, true, false).get(null);
            } catch (ReflectiveOperationException notVersion1755) {
                context = (Context) app.getMethod("getAppContext").invoke(null);
            }
            if (context != null && context.getExternalFilesDir(null) != null) {
                File path = new File(context.getExternalFilesDir(null),
                        "launcher_loader_status");
                try (java.io.FileOutputStream output = new java.io.FileOutputStream(path)) {
                    output.write(value.getBytes(java.nio.charset.StandardCharsets.UTF_8));
                }
            }
        } catch (Throwable error) {
            log(Log.WARN, TAG, "loader status persistence unavailable: " + error);
        }
        log(Log.INFO, TAG, "loader grid bounds: " + value.replace('\n', ' '));
    }

    private record PortraitGrid(int cellWidth, int cellHeight, int columns, int rows,
            int columnGap, int rowGap) {}

    private static final class PortraitViewport {
        final java.util.WeakHashMap<ViewGroup, PortraitGrid> itemGrids = new java.util.WeakHashMap<>();
        final WorkspaceViewportPolicy.InitialFit initialFit = new WorkspaceViewportPolicy.InitialFit();
        final int width;
        final int layerHeight;
        boolean pending;

        PortraitViewport(View layer) {
            width = layer.getWidth();
            layerHeight = layer.getHeight();
        }
    }

    private void installPortraitViewportHook(ClassLoader loader) {
        try {
            Class<?> dragLayer = Class.forName("com.android.launcher3.OplusDragLayer", false, loader);
            Class<?> workspaceClass = Class.forName("com.android.launcher3.OplusWorkspace", false, loader);
            Class<?> pagedView = Class.forName("com.android.launcher3.PagedView", false, loader);
            Class<?> pageClass = Class.forName("com.android.launcher3.OplusCellLayout", false, loader);
            Class<?> cellLayout = Class.forName("com.android.launcher3.CellLayout", false, loader);
            Class<?> itemsClass = Class.forName(
                    "com.android.launcher3.ShortcutAndWidgetContainer", false, loader);
            Class<?> itemParamsClass = Class.forName(
                    "com.android.launcher3.celllayout.CellLayoutLayoutParams", false, loader);
            Class<?> hotseat = Class.forName("com.android.launcher3.Hotseat", false, loader);
            Class<?> activityContext = Class.forName(
                    "com.android.launcher3.views.ActivityContext", false, loader);
            Class<?> profileClass = Class.forName("com.android.launcher3.DeviceProfile", false, loader);
            Method onLayout = HookSymbols.method(dragLayer, "onLayout", void.class, false, false,
                    boolean.class, int.class, int.class, int.class, int.class);
            Method layerMeasure = HookSymbols.method(dragLayer, "onMeasure", void.class, false, false,
                    int.class, int.class);
            Method onMeasure = HookSymbols.method(pageClass, "onMeasure", void.class, false, false,
                    int.class, int.class);
            Method getItems = HookSymbols.method(cellLayout, "getShortcutsAndWidgets",
                    itemsClass, false, false);
            Method setItemCellDimensions = HookSymbols.method(itemsClass, "setCellDimensions",
                    void.class, false, false, int.class, int.class, int.class, int.class, Point.class);
            Method setupItemLayout = HookSymbols.method(itemsClass, "setupLp", void.class,
                    false, false, View.class);
            Method placementDirty = HookSymbols.method(cellLayout, "isItemPlacementDirty",
                    boolean.class, false, false);
            Method getHotseat = HookSymbols.method(workspaceClass.getSuperclass(), "getHotseat",
                    hotseat, false, false);
            Method getIndicator = HookSymbols.method(pagedView, "getPageIndicator",
                    View.class, false, false);
            Method getRows = HookSymbols.method(cellLayout, "getCountY", int.class, false, false);
            Method getColumns = HookSymbols.method(cellLayout, "getCountX", int.class, false, false);
            Method getCellWidth = HookSymbols.method(cellLayout, "getCellWidth",
                    int.class, false, false);
            Method getCellHeight = HookSymbols.method(cellLayout, "getCellHeight",
                    int.class, false, false);
            Method getProfile = HookSymbols.method(activityContext, "getDeviceProfile",
                    profileClass, false, false);
            Method updateFolderMetrics = HookSymbols.method(profileClass,
                    "updateAreaWidgetConfigIfNeed", void.class, false, false,
                    int.class, int.class, int.class, int.class, boolean.class);
            java.lang.reflect.Field activityField = HookSymbols.field(
                    cellLayout, "mActivity", activityContext, false, false);
            java.lang.reflect.Field insetsField = HookSymbols.field(
                    pagedView, "mInsets", Rect.class, false, false);
            java.lang.reflect.Field borderField = HookSymbols.field(
                    cellLayout, "mBorderSpace", Point.class, false, false);
            java.lang.reflect.Field fixedCellHeight = HookSymbols.field(
                    cellLayout, "mFixedCellHeight", int.class, false, false);
            java.lang.reflect.Field fixedPageHeight = HookSymbols.field(
                    cellLayout, "mFixedHeight", int.class, false, false);
            java.lang.reflect.Field dragging = HookSymbols.field(
                    cellLayout, "mDragging", boolean.class, false, false);
            java.lang.reflect.Field lockedToGrid = HookSymbols.field(
                    itemParamsClass, "isLockedToGrid", boolean.class, false, false);

            // Both hooks and the pre-draw callback run on the Launcher UI thread.
            java.util.WeakHashMap<View, PortraitViewport> viewports = new java.util.WeakHashMap<>();
            java.util.WeakHashMap<ViewGroup, PortraitGrid> measuredItemGrids = new java.util.WeakHashMap<>();
            final PortraitGrid[] activePortraitFolderGrid = new PortraitGrid[1];
            hook(updateFolderMetrics).intercept(chain -> {
                PortraitGrid fitted = activePortraitFolderGrid[0];
                if (fitted != null && requestedColumns >= 6) {
                    int rows = (Integer) chain.getArgs().get(2);
                    int columns = (Integer) chain.getArgs().get(3);
                    if (rows == fitted.rows && columns == fitted.columns) {
                        Object[] args = chain.getArgs().toArray();
                        args[0] = fitted.cellWidth;
                        args[1] = fitted.cellHeight;
                        return chain.proceed(args);
                    }
                }
                return chain.proceed();
            });
            hook(layerMeasure).intercept(chain -> {
                View layer = (View) chain.getThisObject();
                PortraitViewport viewport = viewports.get(layer);
                if (viewport != null) {
                    int width = View.MeasureSpec.getSize((Integer) chain.getArgs().get(0));
                    int height = View.MeasureSpec.getSize((Integer) chain.getArgs().get(1));
                    if (viewport.width != width || viewport.layerHeight != height) {
                        viewports.remove(layer);
                        activePortraitFolderGrid[0] = null;
                    }
                }
                return chain.proceed();
            });
            hook(onMeasure).intercept(chain -> {
                refresh();
                View page = (View) chain.getThisObject();
                if (requestedColumns <= 0 || !isWorkspaceCell(page)
                        || !(page.getParent() instanceof View)) return chain.proceed();
                View workspace = (View) page.getParent();
                if (!workspaceClass.isInstance(workspace)
                        || !(workspace.getParent() instanceof View)) return chain.proceed();
                PortraitViewport viewport = viewports.get(workspace.getParent());
                WorkspaceViewportPolicy.Fit fit = viewport == null ? null : viewport.initialFit.current();
                if (fit == null) {
                    Object result = chain.proceed();
                    try {
                        int rows = (Integer) getRows.invoke(page);
                        int columns = (Integer) getColumns.invoke(page);
                        int cellWidth = (Integer) getCellWidth.invoke(page);
                        int cellHeight = (Integer) getCellHeight.invoke(page);
                        Point border = (Point) borderField.get(page);
                        if (rows > 0 && columns > 0 && cellWidth > 0 && cellHeight > 0 && border != null) {
                            ViewGroup items = (ViewGroup) getItems.invoke(page);
                            PortraitGrid grid = new PortraitGrid(cellWidth, cellHeight, columns, rows,
                                    border.x, border.y);
                            if (items != null && items.getChildCount() > 0
                                    && !grid.equals(measuredItemGrids.get(items))
                                    && !dragging.getBoolean(page)
                                    && !Boolean.TRUE.equals(placementDirty.invoke(page))) {
                                setItemCellDimensions.invoke(items, cellWidth, cellHeight,
                                        columns, rows, border);
                                for (int i = 0; i < items.getChildCount(); i++) {
                                    View item = items.getChildAt(i);
                                    ViewGroup.LayoutParams params = item.getLayoutParams();
                                    if (item.getVisibility() == View.GONE
                                            || !itemParamsClass.isInstance(params)) {
                                        continue;
                                    }
                                    boolean locked = lockedToGrid.getBoolean(params);
                                    try {
                                        lockedToGrid.setBoolean(params, true);
                                        setupItemLayout.invoke(items, item);
                                    } finally {
                                        lockedToGrid.setBoolean(params, locked);
                                    }
                                }
                                items.forceLayout();
                                measuredItemGrids.put(items, grid);
                                return chain.proceed();
                            }
                        }
                    } catch (ReflectiveOperationException error) {
                        log(Log.WARN, TAG, "landscape workspace item layout refresh failed: "
                                + error + ", cause=" + error.getCause());
                    }
                    return result;
                }
                int widthSpec = (Integer) chain.getArgs().get(0);
                int height = fit.height();
                Point border = (Point) borderField.get(page);
                int rows = (Integer) getRows.invoke(page);
                int columns = (Integer) getColumns.invoke(page);
                if (rows <= 0 || columns <= 0) return chain.proceed();
                int cellHeight = WorkspaceViewportPolicy.maxCellHeight(height,
                        page.getPaddingTop() + page.getPaddingBottom(), rows, border.y);
                int cellWidth = WorkspaceViewportPolicy.maxCellHeight(
                        View.MeasureSpec.getSize(widthSpec),
                        page.getPaddingLeft() + page.getPaddingRight(), columns, border.x);
                if (cellHeight < 1 || cellWidth < 1) return chain.proceed();
                int savedCellHeight = fixedCellHeight.getInt(page);
                int savedPageHeight = fixedPageHeight.getInt(page);
                try {
                    // Native grid setters update SizeSpacingConfig before
                    // measuring large folders and cards. Use the fitted sizes.
                    activePortraitFolderGrid[0] = new PortraitGrid(cellWidth, cellHeight,
                            columns, rows, border.x, border.y);
                    Object profile = getProfile.invoke(activityField.get(page));
                    if (profile != null) {
                        updateFolderMetrics.invoke(profile, cellWidth, cellHeight, rows, columns, false);
                    }
                } catch (ReflectiveOperationException error) {
                    log(Log.WARN, TAG, "workspace folder sizing failed: " + error);
                }
                try {
                    ViewGroup items = (ViewGroup) getItems.invoke(page);
                    // ColorOS measures bound children from cached LayoutParams.
                    // Rebuild those with the fitted grid before native child measurement.
                    setItemCellDimensions.invoke(items, cellWidth, cellHeight, columns, rows, border);
                    PortraitGrid grid = new PortraitGrid(cellWidth, cellHeight, columns, rows,
                            border.x, border.y);
                    if (items.getChildCount() > 0
                            && !grid.equals(viewport.itemGrids.get(items))
                            && !dragging.getBoolean(page)
                            && !Boolean.TRUE.equals(placementDirty.invoke(page))) {
                        for (int i = 0; i < items.getChildCount(); i++) {
                            View item = items.getChildAt(i);
                            ViewGroup.LayoutParams params = item.getLayoutParams();
                            if (item.getVisibility() == View.GONE || !itemParamsClass.isInstance(params)) {
                                continue;
                            }
                            // Native rotation leaves these unlocked after positioning.
                            // setupLp skips unlocked children, so enable it for this call.
                            boolean locked = lockedToGrid.getBoolean(params);
                            try {
                                lockedToGrid.setBoolean(params, true);
                                setupItemLayout.invoke(items, item);
                            } finally {
                                lockedToGrid.setBoolean(params, locked);
                            }
                        }
                        items.forceLayout();
                        viewport.itemGrids.put(items, grid);
                        measuredItemGrids.put(items, grid);
                    }
                } catch (ReflectiveOperationException error) {
                    log(Log.WARN, TAG, "workspace item layout refresh failed: " + error
                            + ", cause=" + error.getCause());
                }
                try {
                    fixedCellHeight.setInt(page, -1);
                    fixedPageHeight.setInt(page, -1);
                    return chain.proceed(new Object[]{widthSpec,
                            View.MeasureSpec.makeMeasureSpec(height, View.MeasureSpec.EXACTLY)});
                } finally {
                    fixedCellHeight.setInt(page, savedCellHeight);
                    fixedPageHeight.setInt(page, savedPageHeight);
                }
            });

            hook(onLayout).intercept(chain -> {
                Object result = chain.proceed();
                refresh();
                if (requestedColumns < 6) return result;
                ViewGroup layer = (ViewGroup) chain.getThisObject();
                for (int i = 0; i < layer.getChildCount(); i++) {
                    View child = layer.getChildAt(i);
                    if (!workspaceClass.isInstance(child)) continue;
                    ViewGroup workspace = (ViewGroup) child;
                    if (layer.getHeight() <= layer.getWidth()) {
                        viewports.remove(layer);
                        activePortraitFolderGrid[0] = null;
                        break;
                    }
                    PortraitViewport viewport =
                            viewports.computeIfAbsent(layer, PortraitViewport::new);
                    if (viewport.pending) break;
                    viewport.pending = true;
                    ViewTreeObserver observer = layer.getViewTreeObserver();
                    observer.addOnPreDrawListener(
                            new ViewTreeObserver.OnPreDrawListener() {
                        @Override public boolean onPreDraw() {
                            (observer.isAlive() ? observer : layer.getViewTreeObserver())
                                    .removeOnPreDrawListener(this);
                            viewport.pending = false;
                            if (viewports.get(layer) != viewport) return true;
                            try {
                                View indicator = (View) getIndicator.invoke(workspace);
                                int indicatorHeight = indicator != null && indicator.getParent() == layer
                                        && indicator.getVisibility() != View.GONE ? indicator.getHeight() : 0;
                                WorkspaceViewportPolicy.Fit fit = viewport.initialFit.current();
                                boolean firstFit = fit == null;
                                if (firstFit) {
                                    View dock = (View) getHotseat.invoke(workspace);
                                    if (dock == null || dock.getParent() != layer || dock.getHeight() <= 0
                                            || dock.getTop() <= workspace.getTop()) return true;
                                    Rect insets = (Rect) insetsField.get(workspace);
                                    int statusBarBottom = 0;
                                    WindowInsets windowInsets = layer.getRootWindowInsets();
                                    if (windowInsets != null && android.os.Build.VERSION.SDK_INT >= 30) {
                                        int[] location = new int[2];
                                        layer.getLocationInWindow(location);
                                        statusBarBottom = windowInsets.getInsetsIgnoringVisibility(
                                                WindowInsets.Type.statusBars() | WindowInsets.Type.displayCutout())
                                                .top - location[1];
                                    }
                                    int gap = Math.round(8 * layer.getResources().getDisplayMetrics().density);
                                    viewport.initialFit.capture(WorkspaceViewportPolicy.fit(
                                            workspace.getTop() + insets.top + workspace.getPaddingTop(),
                                            workspace.getBottom() - insets.bottom - workspace.getPaddingBottom(),
                                            statusBarBottom, dock.getTop(),
                                            indicatorHeight > 0 ? indicator.getTop() : dock.getTop(),
                                            indicatorHeight, gap));
                                    fit = viewport.initialFit.current();
                                    if (fit == null) return true;
                                }
                                int height = fit.height();
                                if (indicatorHeight > 0 && indicatorOffset.get(true) == 0) {
                                    indicator.offsetTopAndBottom(fit.indicatorTop - indicator.getTop());
                                }
                                boolean measureAgain = false;
                                int top = fit.gridTop - workspace.getTop() + workspace.getScrollY();
                                for (int index = 0; index < workspace.getChildCount(); index++) {
                                    View page = workspace.getChildAt(index);
                                    if (!isWorkspaceCell(page) || page.getVisibility() == View.GONE) continue;
                                    if (page.getMeasuredHeight() != height) {
                                        if (firstFit) {
                                            page.requestLayout();
                                            measureAgain = true;
                                        }
                                        continue;
                                    }
                                    page.offsetTopAndBottom(top - page.getTop());
                                    if (index == 0) {
                                        recordViewportState(workspace.getContext(), fit,
                                                (Integer) getRows.invoke(page),
                                                (Integer) getCellHeight.invoke(page));
                                    }
                                }
                                return !measureAgain;
                            } catch (Throwable error) {
                                log(Log.ERROR, TAG, "workspace viewport fit failed: " + error);
                                return true;
                            }
                        }
                    });
                    break;
                }
                return result;
            });
            log(Log.INFO, TAG, "17.5.5 portrait workspace bounds hooks installed");
            installPortraitFolderTitleHook(loader, viewports);
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "workspace viewport-fit hook unavailable: " + error);
        }
    }

    private void installPortraitFolderTitleHook(ClassLoader loader,
            java.util.Map<View, PortraitViewport> viewports) {
        try {
            Class<?> folderClass = Class.forName(
                    "com.android.launcher3.folder.FlexibleFolderIcon", false, loader);
            Class<?> bubbleText = Class.forName("com.android.launcher3.BubbleTextView", false, loader);
            Method layout = HookSymbols.method(folderClass, "onLayout", void.class, false, false,
                    boolean.class, int.class, int.class, int.class, int.class);
            Method getPreview = HookSymbols.method(folderClass, "getItemIconPreview",
                    View.class, false, false);
            Method getTitle = HookSymbols.method(folderClass, "getFolderName", bubbleText, false, false);
            hook(layout).intercept(chain -> {
                Object result = chain.proceed();
                View folder = (View) chain.getThisObject();
                if (!(folder.getParent() instanceof ViewGroup items)
                        || !(items.getParent() instanceof View page)
                        || !(page.getParent() instanceof View workspace)) return result;
                PortraitViewport viewport = viewports.get(workspace.getParent());
                if (viewport == null || !viewport.itemGrids.containsKey(items)) return result;
                try {
                    View preview = (View) getPreview.invoke(folder);
                    TextView title = (TextView) getTitle.invoke(folder);
                    if (preview == null || preview.getHeight() <= 0 || title == null
                            || title.getVisibility() != View.VISIBLE || title.getBaseline() < 0) {
                        return result;
                    }
                    int baseline = title.getTop() + title.getBaseline();
                    Paint.FontMetricsInt font = title.getPaint().getFontMetricsInt();
                    int gap = Math.round(4 * folder.getResources().getDisplayMetrics().density);
                    int offset = WorkspaceViewportPolicy.folderTitleOffset(preview.getBottom(),
                            baseline + font.ascent, baseline + font.descent, folder.getHeight(), gap);
                    // Move the native title and its touch bounds in the same layout pass.
                    if (offset > 0) title.offsetTopAndBottom(offset);
                } catch (ReflectiveOperationException error) {
                    log(Log.WARN, TAG, "portrait folder title adjustment failed: " + error);
                }
                return result;
            });
            log(Log.INFO, TAG, "17.5.5 portrait folder title hook installed");
        } catch (ReflectiveOperationException | RuntimeException error) {
            log(Log.WARN, TAG, "portrait folder title hook unavailable: " + error);
        }
    }

    private synchronized void recordViewportState(Context context,
            WorkspaceViewportPolicy.Fit fit, int rows, int cellHeight) {
        String value = "orientation=portrait\n"
                + "status_bar_bottom_px=" + fit.statusBarBottom + "\n"
                + "dock_top_px=" + fit.dockTop + "\n"
                + "indicator_top_px=" + fit.indicatorTop + "\n"
                + "grid_top_px=" + fit.gridTop + "\n"
                + "grid_bottom_px=" + fit.gridBottom + "\n"
                + "remaining_grid_height_px=" + fit.height() + "\n"
                + "rows=" + rows + "\n"
                + "actual_cell_height_px=" + cellHeight + "\n";
        if (value.equals(lastViewportReport)) return;
        lastViewportReport = value;
        try {
            File dir = context.getExternalFilesDir(null);
            if (dir != null) {
                try (java.io.FileOutputStream stream = new java.io.FileOutputStream(
                        new File(dir, "launcher_viewport_status"))) {
                    stream.write(value.getBytes(java.nio.charset.StandardCharsets.UTF_8));
                }
            }
        } catch (Throwable error) {
            log(Log.WARN, TAG, "workspace viewport report failed: " + error);
        }
        log(Log.INFO, TAG, "workspace viewport: " + value.replace('\n', ' '));
    }

    private synchronized void recordMarginState(Context context,
            WorkspaceMarginConfig margins, int[] original, int[] actual,
            boolean isPortrait) {
        String value = "orientation=" + (isPortrait ? "portrait" : "landscape") + "\n"
                + "configured_dp=" + margins.serialize() + "\n"
                + "native_padding_px=" + java.util.Arrays.toString(original) + "\n"
                + "actual_padding_px=" + java.util.Arrays.toString(actual) + "\n";
        if (value.equals(lastMarginReport)) return;
        lastMarginReport = value;
        try {
            File dir = context.getExternalFilesDir(null);
            if (dir != null) {
                try (java.io.FileOutputStream output = new java.io.FileOutputStream(
                        new File(dir, "launcher_margin_status"))) {
                    output.write(value.getBytes(java.nio.charset.StandardCharsets.UTF_8));
                }
            }
        } catch (Throwable error) {
            log(Log.WARN, TAG, "workspace margin status unavailable: " + error);
        }
        log(Log.INFO, TAG, "workspace padding " + value.replace('\n', ' '));
    }

    private synchronized void recordDockState(Context context,
            DockOffsetConfig offset, int nativeBottom, int actualBottom,
            boolean isPortrait) {
        String value = "orientation=" + (isPortrait ? "portrait" : "landscape") + "\n"
                + "configured_dp=" + offset.serialize() + "\n"
                + "native_bottom_px=" + nativeBottom + "\n"
                + "actual_bottom_px=" + actualBottom + "\n";
        if (value.equals(lastDockReport)) return;
        lastDockReport = value;
        try {
            File dir = context.getExternalFilesDir(null);
            if (dir != null) {
                try (java.io.FileOutputStream output = new java.io.FileOutputStream(
                        new File(dir, "launcher_dock_status"))) {
                    output.write(value.getBytes(java.nio.charset.StandardCharsets.UTF_8));
                }
            }
        } catch (Throwable error) {
            log(Log.WARN, TAG, "dock status unavailable: " + error);
        }
        log(Log.INFO, TAG, "dock offset " + value.replace('\n', ' '));
    }

    private void installDockOffsetHook(ClassLoader loader) {
        java.lang.reflect.Field dpConfigField = null;
        java.lang.reflect.Field configResField = null;
        java.lang.reflect.Field configMetricsField = null;
        try {
            Class<?> deviceProfile = Class.forName(
                    "com.android.launcher3.DeviceProfile", false, loader);
            dpConfigField = deviceProfile.getDeclaredField("mConfig");
            dpConfigField.setAccessible(true);
            Class<?> configClass = dpConfigField.getType();
            configResField = HookSymbols.field(
                    configClass, "E", android.content.res.Resources.class, false, true);
            configMetricsField = HookSymbols.field(
                    configClass, "F", android.util.DisplayMetrics.class, false, true);
        } catch (Throwable error) {
            log(Log.WARN, TAG, "DeviceProfile.mConfig reflection unavailable: " + error);
        }
        final java.lang.reflect.Field fDpConfig = dpConfigField;
        final java.lang.reflect.Field fConfigRes = configResField;
        final java.lang.reflect.Field fConfigMetrics = configMetricsField;

        try {
            Class<?> deviceProfile = Class.forName(
                    "com.android.launcher3.DeviceProfile", false, loader);
            java.lang.reflect.Field hotseatParamField =
                    deviceProfile.getDeclaredField("mHotseatParam");
            Class<?> hotseatParamClass = hotseatParamField.getType();
            java.lang.reflect.Field paramConfigField = null;
            if (fDpConfig != null && hotseatParamClass.getSuperclass() != null) {
                try {
                    paramConfigField = HookSymbols.field(
                            hotseatParamClass.getSuperclass(), "a",
                            fDpConfig.getType(), false, true);
                } catch (Throwable ignored) {}
            }
            final java.lang.reflect.Field fParamConfig = paramConfigField;
            Method computeBottomMargin = HookSymbols.method(hotseatParamClass, "e",
                    int.class, false, true, boolean.class);
            hook(computeBottomMargin).intercept(chain -> {
                int nativeBottom = (Integer) chain.proceed();
                refresh();
                DockOffsetConfig offset = dockOffset;
                if (offset.isDefault()) return nativeBottom;
                try {
                    android.util.DisplayMetrics metrics = null;
                    Boolean isPortraitObj = null;
                    if (fParamConfig != null && fConfigRes != null && fConfigMetrics != null) {
                        Object cfg = fParamConfig.get(chain.getThisObject());
                        if (cfg != null) {
                            android.content.res.Resources res =
                                    (android.content.res.Resources) fConfigRes.get(cfg);
                            metrics = (android.util.DisplayMetrics) fConfigMetrics.get(cfg);
                            if (res != null) {
                                isPortraitObj = res.getConfiguration().orientation
                                        == android.content.res.Configuration.ORIENTATION_PORTRAIT;
                            }
                        }
                    }
                    Context context = launcherContext(loader);
                    if (metrics == null || isPortraitObj == null) {
                        if (context == null) return nativeBottom;
                        metrics = context.getResources().getDisplayMetrics();
                        int[] axes = GridOrientation.current(context, 8, 4, 8, 4);
                        isPortraitObj = axes[0] == 4;
                    }
                    boolean isPortrait = isPortraitObj;
                    int adjusted = offset.adjustBottomMargin(
                            nativeBottom, metrics.density, 0,
                            metrics.heightPixels, isPortrait);
                    if (context != null) {
                        recordDockState(context, offset, nativeBottom, adjusted, isPortrait);
                    }
                    return adjusted;
                } catch (Throwable error) {
                    log(Log.ERROR, TAG, "dock offset computation failed: " + error);
                    return nativeBottom;
                }
            });
            log(Log.INFO, TAG, "dock vertical offset hook installed ("
                    + hotseatParamClass.getName() + "#" + computeBottomMargin.getName() + ")");
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "dock vertical offset hook failed: " + error);
        }

        try {
            Class<?> taskbarUtils = Class.forName(
                    "com.android.launcher3.taskbar.TaskbarUtils", false, loader);
            Method specHeight = HookSymbols.method(taskbarUtils,
                    "getTaskbarWindowSpecHeight", int.class, true, false, Context.class);
            hook(specHeight).intercept(chain -> {
                int baseHeight = (Integer) chain.proceed();
                refresh();
                DockOffsetConfig offset = dockOffset;
                if (offset.isDefault()) return baseHeight;
                Context argCtx = !chain.getArgs().isEmpty() && chain.getArgs().get(0) instanceof Context
                        ? (Context) chain.getArgs().get(0) : null;
                Context context = argCtx != null ? argCtx : launcherContext(loader);
                if (context == null) return baseHeight;
                try {
                    android.util.DisplayMetrics metrics =
                            context.getResources().getDisplayMetrics();
                    boolean isPortrait;
                    if (argCtx != null) {
                        isPortrait = argCtx.getResources().getConfiguration().orientation
                                == android.content.res.Configuration.ORIENTATION_PORTRAIT;
                    } else {
                        int[] axes = GridOrientation.current(context, 8, 4, 8, 4);
                        isPortrait = axes[0] == 4;
                    }
                    int offsetDp = offset.get(isPortrait);
                    if (offsetDp < 0) {
                        int extraPx = Math.round(-offsetDp * metrics.density);
                        return Math.min(metrics.heightPixels, baseHeight + extraPx);
                    }
                } catch (Throwable error) {
                    log(Log.WARN, TAG, "taskbar window height adjust failed: " + error);
                }
                return baseHeight;
            });
            log(Log.INFO, TAG, "taskbar window height guard installed");
        } catch (Throwable error) {
            log(Log.WARN, TAG, "taskbar window height guard unavailable: " + error);
        }

        try {
            Class<?> deviceProfileClass = Class.forName(
                    "com.android.launcher3.DeviceProfile", false, loader);
            Class<?> pageIndicatorClass = Class.forName(
                    "com.android.launcher.pageindicators.OplusPageIndicator", false, loader);
            Method computeIndicatorBottom = HookSymbols.method(pageIndicatorClass,
                    "x", int.class, true, true, deviceProfileClass);
            hook(computeIndicatorBottom).intercept(chain -> {
                int nativeBottom = (Integer) chain.proceed();
                refresh();
                IndicatorOffsetConfig offset = indicatorOffset;
                if (offset.isDefault()) return nativeBottom;
                try {
                    android.util.DisplayMetrics metrics = null;
                    Boolean isPortraitObj = null;
                    Object dpArg = !chain.getArgs().isEmpty() ? chain.getArgs().get(0) : null;
                    if (dpArg != null && fDpConfig != null && fConfigRes != null && fConfigMetrics != null) {
                        Object cfg = fDpConfig.get(dpArg);
                        if (cfg != null) {
                            android.content.res.Resources res =
                                    (android.content.res.Resources) fConfigRes.get(cfg);
                            metrics = (android.util.DisplayMetrics) fConfigMetrics.get(cfg);
                            if (res != null) {
                                isPortraitObj = res.getConfiguration().orientation
                                        == android.content.res.Configuration.ORIENTATION_PORTRAIT;
                            }
                        }
                    }
                    if (metrics == null || isPortraitObj == null) {
                        Context context = launcherContext(loader);
                        if (context == null) return nativeBottom;
                        metrics = context.getResources().getDisplayMetrics();
                        int[] axes = GridOrientation.current(context, 8, 4, 8, 4);
                        isPortraitObj = axes[0] == 4;
                    }
                    return offset.adjustBottomMargin(
                            nativeBottom, metrics.density, 0,
                            metrics.heightPixels, isPortraitObj);
                } catch (Throwable error) {
                    log(Log.WARN, TAG, "page indicator offset computation failed: " + error);
                    return nativeBottom;
                }
            });
            log(Log.INFO, TAG, "page indicator vertical offset hook installed ("
                    + pageIndicatorClass.getName() + "#" + computeIndicatorBottom.getName() + ")");
        } catch (Throwable error) {
            log(Log.WARN, TAG, "page indicator vertical offset hook unavailable: " + error);
        }
    }

    private void installInspirationClockCenterHook(ClassLoader loader) {
        try {
            Class<?> clockClass = Class.forName(
                    "com.android.launcher3.inspirationclock.InspirationClock", false, loader);
            Class<?> controllerClass = Class.forName(
                    "com.android.launcher3.inspirationclock.InspirationClockController", false, loader);
            Method getCellLayoutBundle = HookSymbols.method(controllerClass,
                    "getCellLayoutBundle", android.os.Bundle.class, false, false,
                    int.class, int.class, int.class, Rect.class);
            Method setUnlockParams = HookSymbols.method(controllerClass,
                    "setUnlockParams", void.class, false, false);
            java.lang.reflect.Field clockViewRefField = controllerClass.getDeclaredField("clockViewRef");
            clockViewRefField.setAccessible(true);
            Method getClockController = HookSymbols.method(clockClass,
                    "getClockController", controllerClass, false, false);
            Method onMeasure = HookSymbols.method(clockClass,
                    "onMeasure", void.class, false, false, int.class, int.class);

            final java.util.Map<View, int[]> lastMeasured =
                    java.util.Collections.synchronizedMap(new java.util.WeakHashMap<>());

            hook(getCellLayoutBundle).intercept(chain -> {
                refresh();
                if (workspaceMargins.isDefault()) return chain.proceed();
                try {
                    Object refObj = clockViewRefField.get(chain.getThisObject());
                    View clockView = refObj instanceof java.lang.ref.WeakReference<?> ref
                            && ref.get() instanceof View v ? v : null;
                    Rect pad = chain.getArg(3) instanceof Rect r ? r : null;
                    if (clockView != null && pad != null) {
                        int measuredW = clockView.getMeasuredWidth() > 0
                                ? clockView.getMeasuredWidth() : clockView.getWidth();
                        int measuredH = clockView.getMeasuredHeight() > 0
                                ? clockView.getMeasuredHeight() : clockView.getHeight();
                        int actualW = measuredW - pad.left - pad.right;
                        int actualH = measuredH - pad.top - pad.top;
                        if (actualW > 0 && actualH > 0) {
                            Object[] args = chain.getArgs().toArray();
                            args[0] = actualW;
                            args[1] = actualH;
                            return chain.proceed(args);
                        }
                    }
                } catch (Throwable error) {
                    log(Log.WARN, TAG, "InspirationClock width sync failed: " + error);
                }
                return chain.proceed();
            });

            hook(onMeasure).intercept(chain -> {
                Object result = chain.proceed();
                refresh();
                if (workspaceMargins.isDefault() || !(chain.getThisObject() instanceof View clockView)) {
                    return result;
                }
                int w = clockView.getMeasuredWidth();
                int h = clockView.getMeasuredHeight();
                if (w <= 0 || h <= 0) return result;
                int[] prev = lastMeasured.get(clockView);
                if (prev != null && prev[0] == w && prev[1] == h) return result;
                lastMeasured.put(clockView, new int[]{w, h});
                clockView.post(() -> {
                    try {
                        Object ctrl = getClockController.invoke(clockView);
                        if (ctrl != null) {
                            setUnlockParams.invoke(ctrl);
                        }
                    } catch (Throwable error) {
                        log(Log.WARN, TAG, "InspirationClock setUnlockParams resync failed: " + error);
                    }
                });
                return result;
            });

            log(Log.INFO, TAG, "InspirationClock horizontal centering hook installed");
        } catch (Throwable error) {
            log(Log.WARN, TAG, "InspirationClock horizontal centering hook unavailable: " + error);
        }
    }

    private void syncWorkspaceOccupancy(Object cell, ClassLoader loader,
            String stage) {
        if (requestedColumns <= 0 || requestedRows <= 0
                || !isWorkspaceCell(cell)) return;
        try {
            String result = WorkspaceOccupancySync.afterGridReset(cell, loader);
            if (result != null) {
                if (result.contains("existing overlaps=")
                        && !result.endsWith("existing overlaps=0")) {
                    log(Log.ERROR, TAG, "workspace collision detected at "
                            + stage + ": " + result);
                } else if (!result.startsWith("skipped")) {
                    log(Log.INFO, TAG, "workspace occupancy repaired at "
                            + stage + ": " + result);
                }
            }
        } catch (Throwable error) {
            // Failed validation must not change view coordinates or the DB.
            log(Log.ERROR, TAG, "workspace occupancy synchronization failed at "
                    + stage + ": " + error);
        }
    }

    private void ensureWorkspaceGrid(Object cell, Context context,
            ClassLoader loader, String stage) {
        if (!isWorkspaceCell(cell) || requestedColumns <= 0 || requestedRows <= 0) return;
        try {
            int[] expected = effectiveWorkspaceGrid(context, 0, 0);
            int[] before = actualGrid(cell);
            if (before[0] != expected[0] || before[1] != expected[1]) {
                Method set = HookSymbols.method(cell.getClass(), "setGridSize",
                        void.class, false, false, int.class, int.class);
                set.invoke(cell, expected[0], expected[1]);
            }
            syncWorkspaceOccupancy(cell, loader, stage);
            int[] after = actualGrid(cell);
            recordGridState(context, stage, loader, after[0], after[1]);
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "workspace grid validation failed: " + error);
        }
    }

    /**
     * Diagnostics only. Core workspace methods are checked as a group for
     * visibility, but installation happens independently below. A missing
     * entry cannot suppress other valid bindings: that global early-return
     * is what regressed debug-6 from a working 8x4 workspace to stock 6x4.
     */
    private boolean preflightVisualGridSymbols(ClassLoader loader) {
        try {
            Class<?> idp = Class.forName(
                    "com.android.launcher3.InvariantDeviceProfile", false, loader);
            Class<?> cell = Class.forName(
                    "com.android.launcher3.OplusCellLayout", false, loader);
            HookSymbols.requireVisualGridMethods(idp, cell);
            log(Log.INFO, TAG, "visual grid symbols verified; "
                    + "installing workspace hooks independently of optional symbols");
            return true;
        } catch (Throwable error) {
            log(Log.WARN, TAG, "visual grid symbol probe incomplete; "
                    + "attempting individually resolved hooks: " + error);
            return false;
        }
    }

    @Override
    public void onPackageLoaded(XposedModuleInterface.PackageLoadedParam param) {
        String pkg = param.getPackageName();
        ClassLoader loader = param.getDefaultClassLoader();
        ApplicationInfo appInfo = param.getApplicationInfo();
        if ("com.android.systemui".equals(pkg)) {
            ModuleConfigStore sysUiStore = ModuleConfigStore.forApplicationInfo(
                    appInfo != null ? appInfo.deviceProtectedDataDir : null,
                    appInfo != null ? appInfo.dataDir : null);
            GestureBarHooks.installSystemUi(this, loader, sysUiStore);
            return;
        }
        if (!"com.android.launcher".equals(pkg)) return;
        configStore = ModuleConfigStore.forApplicationInfo(
                appInfo != null ? appInfo.deviceProtectedDataDir : null,
                appInfo != null ? appInfo.dataDir : null);
        try {
            gridSymbols = LauncherGridSymbols.resolve(appInfo != null ? appInfo.sourceDir : null);
            log(Log.INFO, TAG, "dynamic grid symbols resolved: save="
                    + (gridSymbols.saveLayoutInfo != null ? gridSymbols.saveLayoutInfo.ownerBinaryName() + "#" + gridSymbols.saveLayoutInfo.name() : "none")
                    + " nativeGrid="
                    + (gridSymbols.readNativeGrid != null ? gridSymbols.readNativeGrid.ownerBinaryName() + "#" + gridSymbols.readNativeGrid.name() : "none")
                    + " rotation=" + gridSymbols.rotationHelperClass
                    + " loaderBounds="
                    + (gridSymbols.loaderBoundsMethod != null ? gridSymbols.loaderBoundsMethod.ownerBinaryName() + "#" + gridSymbols.loaderBoundsMethod.name() : "none"));
        } catch (Throwable error) {
            gridSymbols = LauncherGridSymbols.EMPTY;
            log(Log.WARN, TAG, "dynamic grid symbol scan failed: " + error);
        }
        refresh();
        // Diagnostics only: each hook below resolves and fails independently.
        // The previous global early-return disabled a working workspace grid.
        if (requestedColumns > 0) preflightVisualGridSymbols(loader);
        installIndicatorActivityHook(loader);
        IconReplacementHooks.install(this, loader, configStore);
        ChangeIconSearchHook.install(this, loader);
        FolderLayoutHooks.install(this, loader, configStore, appInfo != null ? appInfo.sourceDir : null);
        GestureBarHooks.installLauncher(this, loader, configStore);

        try {
            Class<?> idp = Class.forName(
                    "com.android.launcher3.InvariantDeviceProfile", false, loader);
            Method method = HookSymbols.method(idp, "setColumnsAndRows",
                    void.class, false, false, int.class, int.class);
            hook(method).intercept(chain -> {
                refresh();
                if (requestedColumns > 0 && requestedRows > 0) {
                    Object result = chain.proceed(
                            new Object[]{requestedColumns, requestedRows});
                    synchronizeIdpAxes(chain.getThisObject(), loader);
                    return result;
                }
                return chain.proceed();
            });
            log(Log.INFO, TAG, "IDP grid hook installed");
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "IDP grid hook failed: " + error);
        }

        try {
            Class<?> ext = Class.forName(
                    "com.android.launcher3.OplusInvariantDeviceProfile", false, loader);
            Class<?> option = Class.forName(
                    "com.android.launcher3.InvariantDeviceProfile$GridOption", false, loader);
            Method init = HookSymbols.method(ext, "injectPreInitGridExt",
                    void.class, false, false, Context.class, option);
            hook(init).intercept(chain -> {
                refresh();
                Context context = (Context) chain.getArgs().get(0);
                if (requestedColumns > 0 && requestedRows > 0) {
                    try {
                        synchronizeOplusGrid(context, loader);
                    } catch (Throwable error) {
                        log(Log.ERROR, TAG, "persistent grid sync failed: " + error);
                    }
                }
                Object result = chain.proceed();
                // The original Oplus override may re-read native mode settings.
                // Validate the final IDP instead of assuming setColumnsAndRows won.
                if (requestedColumns > 0 && requestedRows > 0) {
                    try {
                        Object profile = chain.getThisObject();
                        int[] target = effectiveWorkspaceGrid(loader);
                        int x = integer(profile, "getNumColumns");
                        int y = integer(profile, "getNumRows");
                        if (x != target[0] || y != target[1]) {
                            Method set = HookSymbols.method(profile.getClass(),
                                    "setColumnsAndRows", void.class, false, false,
                                    int.class, int.class);
                            set.invoke(profile, requestedColumns, requestedRows);
                            synchronizeIdpAxes(profile, loader);
                            x = integer(profile, "getNumColumns");
                            y = integer(profile, "getNumRows");
                        }
                        if (x != target[0] || y != target[1]) {
                            log(Log.ERROR, TAG, "IDP axes mismatch after init: "
                                    + x + "x" + y + " expected " + target[0] + "x" + target[1]);
                        }
                        DexMethodScanner.FieldRef colsRef = gridSymbols.nativeGridColsField;
                        DexMethodScanner.FieldRef rowsRef = gridSymbols.nativeGridRowsField;
                        Class<?> config = colsRef != null
                                ? Class.forName(colsRef.ownerBinaryName(), false, loader)
                                : Class.forName("com.android.launcher.c6", false, loader);
                        java.lang.reflect.Field xField = HookSymbols.field(
                                config, colsRef != null ? colsRef.name() : "f1273g",
                                int.class, true, false);
                        java.lang.reflect.Field yField = HookSymbols.field(
                                config, rowsRef != null ? rowsRef.name() : "h",
                                int.class, true, false);
                        xField.setInt(null, x);
                        yField.setInt(null, y);
                        log(Log.INFO, TAG, "IDP final grid " + x + "x" + y
                                + ", configured " + requestedColumns + "x" + requestedRows);
                    } catch (Throwable error) {
                        log(Log.ERROR, TAG, "IDP final grid check failed: " + error);
                    }
                }
                return result;
            });
            log(Log.INFO, TAG, "persistent grid hook installed");
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "persistent grid hook failed: " + error);
        }


        // RotationLayoutUtils caches the landscape grid independently of IDP.
        // During startup OplusLoaderCursor.checkItemPlacement calls
        // ScreenRotationHelper.I(...), which may return p5.c.a(0) rather than
        // the incoming IDP dimensions. If that cache is still 6x4, cells in
        // columns 7/8 fail placement validation and LoaderCursor.commitDeleted
        // PERMANENTLY deletes their database records. Keep the cache and both
        // orientation-specific accessors on the same configured dimensions.
        try {
            Class<?> rotation = gridSymbols.rotationHelperClass != null
                    ? Class.forName(gridSymbols.rotationHelperClass, false, loader)
                    : Class.forName("p5.c", false, loader);
            Class<?> pair = Class.forName("kotlin.Pair", false, loader);
            java.lang.reflect.Constructor<?> pairCtor = pair.getConstructor(
                    Object.class, Object.class);
            java.lang.reflect.Field landscapeCache = HookSymbols.field(
                    rotation, "a", pair, true, true);
            Method dimensions = HookSymbols.method(rotation, "a", pair,
                    true, true, int.class);
            log(Log.INFO, TAG, "resolved rotation symbol: " + dimensions);
            hook(dimensions).intercept(chain -> {
                refresh();
                if (requestedColumns == 0 || requestedRows == 0) {
                    return chain.proceed();
                }
                try {
                    int orientation = (Integer) chain.getArgs().get(0);
                    // p5.c.a(0) = landscape; p5.c.a(1) = portrait.
                    Object horizontal = pairCtor.newInstance(
                            requestedColumns, requestedRows);
                    landscapeCache.set(null, horizontal);
                    Object effective = orientation == 1
                            ? pairCtor.newInstance(requestedRows, requestedColumns)
                            : horizontal;
                    String fingerprint = requestedColumns + "x" + requestedRows;
                    if (!fingerprint.equals(lastRotationGridLog)) {
                        lastRotationGridLog = fingerprint;
                        log(Log.INFO, TAG, "rotation/loader bounds synchronized: "
                                + fingerprint + " (portrait "
                                + requestedRows + "x" + requestedColumns + ")");
                    }
                    return effective;
                } catch (Throwable error) {
                    log(Log.ERROR, TAG, "rotation grid override failed: " + error);
                    return chain.proceed();
                }
            });
            log(Log.INFO, TAG, "rotation and loader grid bounds hook installed");
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "rotation and loader grid hook failed: " + error);
        }

        // Protect desktop widget records from irreversible cleanup due
        // transient provider/size/placement failures while using a custom grid.
        // Keep the row available for recovery; never claim it was displayed.
        try {
            Class<?> cursorClass = Class.forName(
                    "com.android.launcher3.model.OplusLoaderCursor", false, loader);
            Method mark = HookSymbols.method(cursorClass, "markDeleted",
                    void.class, false, false, String.class);
            hook(mark).intercept(chain -> {
                refresh();
                String reason = (String) chain.getArgs().get(0);
                if (requestedColumns <= 0 || requestedRows <= 0) {
                    return chain.proceed();
                }
                try {
                    Cursor current = (Cursor) chain.getThisObject();
                    int container = current.getInt(
                            current.getColumnIndexOrThrow("container"));
                    if (container != -100) return chain.proceed();
                    int id = current.getInt(current.getColumnIndexOrThrow("_id"));
                    int itemType = current.getInt(
                            current.getColumnIndexOrThrow("itemType"));
                    int x = current.getInt(current.getColumnIndexOrThrow("cellX"));
                    int y = current.getInt(current.getColumnIndexOrThrow("cellY"));
                    int spanX = current.getInt(current.getColumnIndexOrThrow("spanX"));
                    int spanY = current.getInt(current.getColumnIndexOrThrow("spanY"));
                    boolean widget = GridIntegrity.shouldRetainWidgetLoaderRow(
                            container, itemType, reason, true);
                    boolean overlap = GridIntegrity.shouldRetainRejectedItem(
                            reason, container, x, y, spanX, spanY,
                            requestedColumns, requestedRows);
                    if (widget || overlap) {
                        log(Log.ERROR, TAG, "preserved rejected workspace DB row id="
                                + id + ", type=" + itemType + ", pos=" + x + "," + y
                                + ", span=" + spanX + "x" + spanY
                                + ", reason=" + reason);
                        return null;
                    }
                    if (itemType == 4 || itemType == 99) {
                        log(Log.ERROR, TAG, "widget loader requested native deletion "
                                + "id=" + id + ", reason=" + reason);
                    }
                } catch (Throwable error) {
                    log(Log.ERROR, TAG, "layout deletion guard unable to inspect row: "
                            + error);
                }
                return chain.proceed();
            });
            log(Log.INFO, TAG, "widget and position loader deletion guard installed");
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "widget and position loader deletion guard failed: "
                    + error);
        }

        // LoaderCursor reads cellX/cellY directly from the DB before the
        // Launcher applies vCellX/vCellY for portrait binding. Keep native
        // occupancy in the same coordinate system as the saved cells.
        try {
            Class<?> cursor = Class.forName(
                    "com.android.launcher3.model.OplusLoaderCursor", false, loader);
            Class<?> itemClass = Class.forName(
                    "com.android.launcher3.model.data.ItemInfo", false, loader);
            java.lang.reflect.Field container = itemClass.getField("container");
            Class<?> screens = Class.forName(
                    "com.android.launcher3.util.IntArray", false, loader);
            Method placement = HookSymbols.method(cursor, "checkItemPlacement",
                    boolean.class, false, false, itemClass, screens);
            hook(placement).intercept(chain -> {
                refresh();
                Object item = chain.getArgs().get(0);
                if (requestedColumns <= 0 || requestedRows <= 0 || item == null
                        || container.getInt(item) != -100) return chain.proceed();
                boolean wasChecking = Boolean.TRUE.equals(checkingStoredWorkspaceCells.get());
                checkingStoredWorkspaceCells.set(true);
                Object result;
                try {
                    result = chain.proceed();
                } finally {
                    if (!wasChecking) checkingStoredWorkspaceCells.remove();
                }
                if (Boolean.FALSE.equals(result)) {
                    try {
                        int x = integer(item, "getCellX");
                        int y = integer(item, "getCellY");
                        int w = integer(item, "getSpanX");
                        int h = integer(item, "getSpanY");
                        log(Log.ERROR, TAG, "workspace loader rejected position "
                                + x + "," + y + " span " + w + "x" + h
                                + "; configured landscape "
                                + requestedColumns + "x" + requestedRows);
                    } catch (Throwable error) {
                        log(Log.WARN, TAG, "workspace placement failure: " + error);
                    }
                }
                return result;
            });
            log(Log.INFO, TAG, "stored workspace placement scope installed");
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "stored workspace placement scope unavailable: " + error);
        }

        // Prevent the OS12 compatibility converter from rewriting an explicit
        // custom grid with a legacy 4x5 / 6x5 layout while c6.b is reading it.
        try {
            Class<?> legacy = Class.forName(
                    "com.android.launcher3.model.OplusUnionGridCompatHelper", false, loader);
            Method compat = HookSymbols.method(legacy, "updateGridIfNeeded",
                    void.class, true, false, Context.class, int[].class);
            hook(compat).intercept(chain -> {
                refresh();
                if (requestedColumns > 0 && requestedRows > 0) return null;
                return chain.proceed();
            });
            log(Log.INFO, TAG, "legacy grid compat hook installed");
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "legacy grid compat hook failed: " + error);
        }

        // c6.b(Context) is the normal-mode source of native grid dimensions.
        // Its result also feeds RotationLayoutUtils, so keeping it in sync
        // prevents a later orientation pass from restoring the stock 6-column grid.
        try {
            DexMethodScanner.MethodRef readRef = gridSymbols.readNativeGrid;
            Class<?> gridConfig = readRef != null
                    ? Class.forName(readRef.ownerBinaryName(), false, loader)
                    : Class.forName("com.android.launcher.c6", false, loader);
            Method read = HookSymbols.method(gridConfig,
                    readRef != null ? readRef.name() : "b", int[].class,
                    true, false, Context.class);
            hook(read).intercept(chain -> {
                Object result = chain.proceed();
                refresh();
                if (requestedColumns <= 0 || requestedRows <= 0) return result;
                return new int[]{requestedColumns, requestedRows};
            });
            log(Log.INFO, TAG, "native grid source hook installed");
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "native grid source hook failed: " + error);
        }

        // Three independent hooks. The old combined try block resolved
        // b(Context) and e(boolean) BEFORE it installed c(). If either changed
        // across versions, the loader's COMPACT/FREE query remained stock,
        // and its COMPACT branch repacked 7th/8th column icons at startup.
        try {
            Class<?> arrangement = HookSymbols.classByAnyName(loader,
                    "com.android.launcher.layout.i",
                    "com.android.launcher.layout.LayoutUtilsManager");
            Method isCompact = HookSymbols.method(arrangement, "c",
                    boolean.class, true, true);
            hook(isCompact).intercept(chain -> {
                refresh();
                if (LayoutPersistencePolicy.forceFree(
                        requestedColumns, requestedRows, keepEmptySlots)) {
                    if (!freeModeQueryObserved) {
                        freeModeQueryObserved = true;
                        log(Log.INFO, TAG, "FREE loader mode ACTIVE; "
                                + "native compact repacking is disabled");
                    }
                    return Boolean.FALSE;
                }
                return chain.proceed();
            });
            log(Log.INFO, TAG, "FREE model query installed: " + isCompact);
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "CRITICAL: FREE model query hook failed; "
                    + "startup compact reflow is still possible: " + error);
        }

        try {
            Class<?> arrangement = HookSymbols.classByAnyName(loader,
                    "com.android.launcher.layout.i",
                    "com.android.launcher.layout.LayoutUtilsManager");
            Method setMode = HookSymbols.method(arrangement, "e",
                    void.class, true, true, boolean.class);
            hook(setMode).intercept(chain -> {
                refresh();
                if (LayoutPersistencePolicy.forceFree(
                        requestedColumns, requestedRows, keepEmptySlots)) {
                    return chain.proceed(new Object[]{Boolean.FALSE});
                }
                return chain.proceed();
            });
            log(Log.INFO, TAG, "FREE native mode setter installed: " + setMode);
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "FREE native mode setter hook failed: " + error);
        }

        try {
            Class<?> arrangement = HookSymbols.classByAnyName(loader,
                    "com.android.launcher.layout.i",
                    "com.android.launcher.layout.LayoutUtilsManager");
            Method initMode = HookSymbols.method(arrangement, "b",
                    void.class, true, true, Context.class);
            hook(initMode).intercept(chain -> {
                refresh();
                Context context = (Context) chain.getArgs().get(0);
                if (requestedColumns > 0 && requestedRows > 0) {
                    SharedPreferences prefs = context.getSharedPreferences(
                            OPLUS_PREFS, Context.MODE_PRIVATE);
                    String previousKey = "olaunchermod_previous_compact";
                    if (keepEmptySlots) {
                        if (prefs.getBoolean("layout_is_compact", true)
                                || !prefs.contains(previousKey)) {
                            SharedPreferences.Editor editor = prefs.edit();
                            if (!prefs.contains(previousKey)) {
                                editor.putBoolean(previousKey,
                                        prefs.getBoolean("layout_is_compact", true));
                            }
                            editor.putBoolean("layout_is_compact", false).commit();
                        }
                    } else if (prefs.contains(previousKey)) {
                        boolean previous = prefs.getBoolean(previousKey, true);
                        prefs.edit().putBoolean("layout_is_compact", previous)
                                .remove(previousKey).commit();
                    }
                }
                // Native b() reads the preference and initializes the enum.
                return chain.proceed();
            });
            log(Log.INFO, TAG, "FREE layout preference initializer installed: " + initMode);
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "FREE layout preference initializer failed: " + error);
        }

        // OplusLoaderCursor.commitUpdate() writes ONLY its private markUpdate()
        // queue, populated by COMPACT position changes (including vertical
        // compact arrangement). In FREE mode these commits must never rewrite
        // the user's persisted coordinates, even if another native caller
        // briefly forces COMPACT on an unsupported Launcher version.
        try {
            Class<?> cursor = Class.forName(
                    "com.android.launcher3.model.OplusLoaderCursor", false, loader);
            Method commit = HookSymbols.method(cursor, "commitUpdate",
                    void.class, false, false);
            hook(commit).intercept(chain -> {
                refresh();
                if (LayoutPersistencePolicy.forceFree(
                        requestedColumns, requestedRows, keepEmptySlots)) {
                    try {
                        java.lang.reflect.Field updates = HookSymbols.field(
                                cursor, "mUpdateItemList", java.util.ArrayList.class,
                                false, false);
                        java.util.ArrayList<?> list =
                                (java.util.ArrayList<?>) updates.get(chain.getThisObject());
                        if (list != null && !list.isEmpty()) {
                            log(Log.ERROR, TAG, "blocked " + list.size()
                                    + " automatic COMPACT coordinate DB updates "
                                    + "while FREE layout is configured");
                        }
                    } catch (Throwable error) {
                        log(Log.WARN, TAG, "position-update diagnostic failed: " + error);
                    }
                    return null;
                }
                return chain.proceed();
            });
            log(Log.INFO, TAG, "FREE startup coordinate write protection installed");
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "FREE coordinate write protection failed: " + error);
        }

        // THIS is the shared, final boundary used by the real ColorOS
        // OplusStandardLoaderTask -> OplusBaseLoaderTask -> OplusLoaderCursor
        // path. On non-seamless-rotation configurations, I(Pair) returns
        // its input IDP values and never calls p5.c.a(0), so patching only
        // p5.c.a(0) does not protect columns 7 and 8 from model trimming.
        //
        // This helper also serves callers that operate in display coordinates.
        // Report the canonical grid only while validating saved workspace cells.
        try {
            DexMethodScanner.MethodRef boundsRef = gridSymbols.loaderBoundsMethod;
            Class<?> helperClass = boundsRef != null
                    ? Class.forName(boundsRef.ownerBinaryName(), false, loader)
                    : Class.forName("j5.i", false, loader);
            Class<?> pairClass = Class.forName("kotlin.Pair", false, loader);
            Constructor<?> pairConstructor = pairClass.getConstructor(
                    Object.class, Object.class);
            Method effective = HookSymbols.method(helperClass,
                    boundsRef != null ? boundsRef.name() : "I",
                    pairClass, false, false, pairClass);
            log(Log.INFO, TAG, "resolved model loader boundary symbol: " + effective);
            hook(effective).intercept(chain -> {
                refresh();
                Object nativeResult = chain.proceed();
                if (requestedColumns <= 0 || requestedRows <= 0) {
                    return nativeResult;
                }
                try {
                    int nativeX = ((Number) pairClass.getMethod("c")
                            .invoke(nativeResult)).intValue();
                    int nativeY = ((Number) pairClass.getMethod("d")
                            .invoke(nativeResult)).intValue();
                    boolean stored = Boolean.TRUE.equals(checkingStoredWorkspaceCells.get());
                    int[] bounds = stored
                            ? GridIntegrity.canonicalLoaderBounds(
                                    requestedColumns, requestedRows, nativeX, nativeY)
                            : effectiveWorkspaceGrid(launcherContext(loader), nativeX, nativeY);
                    Object result = pairConstructor.newInstance(
                            Integer.valueOf(bounds[0]), Integer.valueOf(bounds[1]));
                    if (stored) recordLoaderBounds(loader, nativeResult, bounds[0], bounds[1]);
                    return result;
                } catch (Throwable error) {
                    log(Log.ERROR, TAG, "final loader bounds override failed: " + error);
                    return nativeResult;
                }
            });
            log(Log.INFO, TAG, "final model/loader grid bounds hook installed");
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "final model/loader grid bounds hook failed: " + error);
        }

        // ColorOS 17.5.5 Workspace.setInsets() obtains native padding from
        // DeviceProfile.mWorkspaceParam.l5c.h() and assigns it to PagedView.
        // Adjust the Workspace view AFTER its native insets processing so
        // widget sheets, Hotseat, and the shared DeviceProfile remain untouched.
        // This changes layout coordinates, not item cellX/cellY or the DB.
        try {
            Class<?> workspace = Class.forName(
                    "com.android.launcher3.Workspace", false, loader);
            Method setInsets = HookSymbols.method(workspace, "setInsets",
                    void.class, false, false, Rect.class);
            hook(setInsets).intercept(chain -> {
                Object result = chain.proceed();
                refresh();
                WorkspaceMarginConfig margins = workspaceMargins;
                if (!margins.isDefault() && chain.getThisObject() instanceof View) {
                    try {
                        View view = (View) chain.getThisObject();
                        int[] original = {view.getPaddingLeft(), view.getPaddingTop(),
                                view.getPaddingRight(), view.getPaddingBottom()};
                        android.util.DisplayMetrics metrics =
                                view.getResources().getDisplayMetrics();
                        int width = view.getWidth() > 0 ? view.getWidth() : metrics.widthPixels;
                        int height = view.getHeight() > 0 ? view.getHeight() : metrics.heightPixels;
                        // Use the same physical-display orientation source as
                        // the 17.5.5 IDP/Loader grid fix. Settings remain
                        // landscape/portrait-specific, not rotated numerically.
                        int[] axes = GridOrientation.current(view.getContext(),
                                8, 4, 8, 4);
                        boolean isPortrait = axes[0] == 4;
                        int[] adjusted = margins.adjust(original, metrics.density,
                                width, height, isPortrait);
                        if (!java.util.Arrays.equals(original, adjusted)) {
                            view.setPadding(adjusted[0], adjusted[1],
                                    adjusted[2], adjusted[3]);
                        }
                        recordMarginState(view.getContext(), margins, original,
                                adjusted, isPortrait);
                    } catch (Throwable error) {
                        log(Log.ERROR, TAG, "workspace margin application failed: " + error);
                    }
                }
                return result;
            });
            log(Log.INFO, TAG, "workspace padding customization installed"
                    + " (17.5.5 Workspace.setInsets)");
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "workspace padding customization hook failed: " + error);
        }

        // InspirationClockController computes unlockViewWidth/Height from
        // DeviceProfile.mCellLayoutParam's native cell size rather than the
        // measured InspirationClock view size. When custom workspace margins
        // widen or narrow the grid, sync the clock plugin to the actual
        // measured container dimensions so clock digits stay centered.
        installInspirationClockCenterHook(loader);

        // ColorOS 17.5.5 computes bottomMargin for both OplusHotseat
        // (via DeviceProfile.mHotseatParam.j() -> e(b)) and in-app Taskbar
        // (via TaskbarParams.e() -> mHotseatParam.e(true) -> mTaskbarParam.j/k).
        // Hook mHotseatParam#e(boolean) and expand TaskbarUtils.getTaskbarWindowSpecHeight
        // so Home Hotseat, in-app pull-out Taskbar, blur pill, and stash height stay in sync.
        installDockOffsetHook(loader);
        DockStyleHooks.install(this, loader, configStore);
        try {
            new DockBackdropHook(this, this::dockGeometry).install(loader);
        } catch (ReflectiveOperationException | RuntimeException error) {
            log(Log.WARN, TAG, "Dock backdrop hook unavailable: " + error);
        }

        installPortraitViewportHook(loader);

        // Workspace pages are initialized from the IDP inside CellLayout's
        // constructor. Correct the actual grid after OplusCellLayout is ready,
        // before workspace items are bound to the page.
        try {
            Class<?> page = Class.forName("com.android.launcher3.OplusCellLayout", false, loader);
            for (java.lang.reflect.Constructor<?> constructor : page.getDeclaredConstructors()) {
                Class<?>[] parameters = constructor.getParameterTypes();
                if (parameters.length == 0
                        || !Context.class.isAssignableFrom(parameters[0])
                        || constructor.isSynthetic()) continue;
                hook(constructor).intercept(chain -> {
                    Object result = chain.proceed();
                    refresh();
                    if (chain.getArgs().size() > 0 && chain.getArgs().get(0) instanceof Context) {
                        ensureWorkspaceGrid(chain.getThisObject(),
                                (Context) chain.getArgs().get(0), loader, "page_created");
                    }
                    return result;
                });
            }
            log(Log.INFO, TAG, "workspace constructor hooks installed");
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "workspace constructor hooks failed: " + error);
        }

        // This 2-argument override recalculates Oplus cell widths. Scope it to
        // genuine workspace pages, never folder or Hotseat grids.
        try {
            Class<?> page = Class.forName("com.android.launcher3.OplusCellLayout", false, loader);
            Method set = HookSymbols.method(page, "setGridSize",
                    void.class, false, false, int.class, int.class);
            hook(set).intercept(chain -> {
                refresh();
                Object cell = chain.getThisObject();
                if (!isWorkspaceCell(cell) || requestedColumns <= 0) return chain.proceed();
                int[] effective = effectiveWorkspaceGrid(
                        ((android.view.View) cell).getContext(), 0, 0);
                Object result = chain.proceed(new Object[]{effective[0], effective[1]});
                // The inherited CellLayout setter creates empty occupancy
                // matrices, including when existing children were already bound.
                syncWorkspaceOccupancy(cell, loader, "setGridSize_2");
                try {
                    int[] actual = actualGrid(cell);
                    recordGridState(((android.view.View) cell).getContext(),
                            "setGridSize_2", loader, actual[0], actual[1]);
                } catch (Throwable error) {
                    log(Log.WARN, TAG, "2-arg workspace diagnostic failed: " + error);
                }
                return result;
            });
            log(Log.INFO, TAG, "workspace 2-arg grid hook installed");
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "workspace 2-arg grid hook failed: " + error);
        }

        // Native LayoutSettingsHelper and rotation code also call the inherited
        // 3-argument method, bypassing the 2-argument override.
        try {
            Class<?> base = Class.forName("com.android.launcher3.CellLayout", false, loader);
            Method set = HookSymbols.method(base, "setGridSize",
                    void.class, false, false,
                    int.class, int.class, boolean.class);
            hook(set).intercept(chain -> {
                refresh();
                Object cell = chain.getThisObject();
                if (!isWorkspaceCell(cell) || requestedColumns <= 0) return chain.proceed();
                int[] effective = effectiveWorkspaceGrid(
                        ((android.view.View) cell).getContext(), 0, 0);
                boolean relayout = (Boolean) chain.getArgs().get(2);
                Object result = chain.proceed(new Object[]{
                        effective[0], effective[1], relayout});
                // Model drag/drop and the card squeeze algorithm consult
                // mOccupied; restore it from bound children after grid reset.
                syncWorkspaceOccupancy(cell, loader, "setGridSize_3");
                try {
                    int[] actual = actualGrid(cell);
                    recordGridState(((android.view.View) cell).getContext(),
                            "setGridSize_3", loader, actual[0], actual[1]);
                } catch (Throwable error) {
                    log(Log.WARN, TAG, "3-arg workspace diagnostic failed: " + error);
                }
                return result;
            });
            log(Log.INFO, TAG, "workspace 3-arg grid hook installed");
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "workspace 3-arg grid hook failed: " + error);
        }

        // Rotation's setGridCellSize updates cell dimensions before calling
        // the base 3-arg grid setter. Rewrite both axes at this earlier entry.
        try {
            Class<?> page = Class.forName("com.android.launcher3.OplusCellLayout", false, loader);
            Method set = HookSymbols.method(page, "setGridCellSize",
                    void.class, false, false,
                    int.class, int.class, int.class, int.class);
            hook(set).intercept(chain -> {
                refresh();
                if (!isWorkspaceCell(chain.getThisObject()) || requestedColumns <= 0) {
                    return chain.proceed();
                }
                int[] effective = effectiveWorkspaceGrid(
                        ((android.view.View) chain.getThisObject()).getContext(), 0, 0);
                Object[] args = chain.getArgs().toArray();
                args[0] = effective[0];
                args[1] = effective[1];
                return chain.proceed(args);
            });
            log(Log.INFO, TAG, "workspace rotation grid hook installed");
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "workspace rotation grid hook failed: " + error);
        }

        // This override performs ColorOS workspace compact/reflow, distinct from
        // ordinary drag-and-drop relocation. Never override generic setGridSize.
        try {
            Class<?> cell = Class.forName("com.android.launcher3.OplusCellLayout", false, loader);
            Method compact = HookSymbols.method(cell, "fillUpEmptyCell",
                    void.class, false, false,
                    int[].class, int[].class, boolean.class, boolean.class);
            hook(compact).intercept(chain -> {
                refresh();
                if (requestedColumns > 0 && requestedRows > 0 && keepEmptySlots
                        && isWorkspaceCell(chain.getThisObject())) {
                    return null;
                }
                return chain.proceed();
            });
            log(Log.INFO, TAG, "free-placement compaction hook installed");
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "free-placement hook failed: " + error);
        }

        // LoaderTask.loadWorkspace calls create_empty_db immediately after a
        // failed migration. Guard only that one failure on the same thread;
        // never suppress a user-initiated reset or another caller's request.
        try {
            Class<?> settings = Class.forName(
                    "com.android.launcher3.LauncherSettings$Settings", false, loader);
            Method call = HookSymbols.method(settings, "call",
                    android.os.Bundle.class, true, false,
                    android.content.ContentResolver.class, String.class, String.class);
            hook(call).intercept(chain -> {
                if ("create_empty_db".equals(chain.getArgs().get(1))
                        && Boolean.TRUE.equals(migrationResetPending.get())
                        && requestedColumns > 0) {
                    migrationResetPending.remove();
                    log(Log.ERROR, TAG, "prevented destructive launcher DB reset "
                            + "after failed custom-grid migration");
                    return new android.os.Bundle();
                }
                return chain.proceed();
            });
            log(Log.INFO, TAG, "migration-failure DB reset guard installed");
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "migration-failure DB reset guard failed: " + error);
        }

        try {
            Class<?> migration = Class.forName(
                    "com.android.launcher3.model.GridSizeMigrationTaskV2", false, loader);
            Method migrate = HookSymbols.method(migration, "migrateGridIfNeeded",
                    boolean.class, true, false, Context.class);
            hook(migrate).intercept(chain -> {
                refresh();
                migrationResetPending.remove();
                try {
                    Context context = (Context) chain.getArgs().get(0);
                    if (requestedColumns > 0 && requestedRows > 0) {
                        Class<?> app = Class.forName(
                                "com.android.launcher3.LauncherAppState", false, loader);
                        Object idp = app.getMethod("getIDP", Context.class).invoke(null, context);
                        if (idp == null) {
                            log(Log.ERROR, TAG, "skip destructive migration: IDP unavailable");
                            return Boolean.TRUE;
                        }
                        int actualX = integer(idp, "getNumColumns");
                        int actualY = integer(idp, "getNumRows");
                        if (!GridIntegrity.isCanonicalMigrationTarget(
                                requestedColumns, requestedRows, actualX, actualY)) {
                            // Migration writes coordinates from the IDP to
                            // singledesktopitems. A transient 6-column or
                            // portrait 4x8 IDP is NOT a canonical 8x4
                            // migration target. Do not let it repack the DB.
                            log(Log.ERROR, TAG, "skip destructive migration: IDP "
                                    + actualX + "x" + actualY + " != landscape "
                                    + requestedColumns + "x" + requestedRows);
                            return Boolean.TRUE;
                        }
                    }
                    if (preserveExpansion(context, loader)) {
                        return Boolean.TRUE;
                    }
                } catch (Throwable error) {
                    log(Log.WARN, TAG, "native migration retained: " + error);
                }
                Object result = chain.proceed();
                if (Boolean.FALSE.equals(result) && requestedColumns > 0) {
                    migrationResetPending.set(Boolean.TRUE);
                    log(Log.ERROR, TAG, "native grid migration failed; "
                            + "blocking automatic create_empty_db on this loader thread");
                }
                return result;
            });
            log(Log.INFO, TAG, "expansion-safe migration hook installed");
        } catch (Throwable error) {
            log(Log.ERROR, TAG, "migration hook failed: " + error);
        }

        // A separate two-argument overload is used for some Launcher paths.
        // Preview migration (non-null second argument) remains completely
        // native. Only same-DB expansion with a null profile may be skipped.
        try {
            Class<?> migration = Class.forName(
                    "com.android.launcher3.model.GridSizeMigrationTaskV2", false, loader);
            Class<?> profile = Class.forName(
                    "com.android.launcher3.OplusInvariantDeviceProfile", false, loader);
            Method migrate = HookSymbols.method(migration, "migrateGridIfNeeded",
                    boolean.class, true, false, Context.class, profile);
            hook(migrate).intercept(chain -> {
                refresh();
                if (chain.getArgs().get(1) == null && requestedColumns > 0) {
                    try {
                        if (preserveExpansion((Context) chain.getArgs().get(0), loader)) {
                            return Boolean.TRUE;
                        }
                    } catch (Throwable error) {
                        log(Log.WARN, TAG, "secondary migration guard failed: " + error);
                    }
                }
                return chain.proceed();
            });
            log(Log.INFO, TAG, "secondary non-preview expansion guard installed");
        } catch (Throwable error) {
            log(Log.WARN, TAG, "secondary migration overload unavailable: " + error);
        }
    }

    private void installIndicatorActivityHook(ClassLoader loader) {
        try {
            Class<?> entry = Class.forName("com.android.launcher3.search.IndicatorEntry", false, loader);
            Class<?> launcher = Class.forName("com.android.launcher.Launcher", false, loader);
            Method start = HookSymbols.method(entry, "doRealStartIndicatorApp", boolean.class,
                    false, false, Intent.class);
            java.lang.reflect.Field launcherField = HookSymbols.field(
                    entry, "mLauncher", launcher, false, false);
            hook(start).intercept(chain -> {
                refresh();
                IndicatorActivityConfig config = indicatorActivity;
                if (!config.enabled()) return chain.proceed();
                Intent original = (Intent) chain.getArgs().get(0);
                String target = original == null ? null
                        : config.targetFor(original.getAction(), original.getPackage());
                if (target == null) return chain.proceed();
                ComponentName component = ComponentName.unflattenFromString(target);
                if (component == null) return chain.proceed();
                try {
                    Context launcherContext = (Context) launcherField.get(chain.getThisObject());
                    Context context = launcherContext.getApplicationContext();
                    PackageManager pm = context.getPackageManager();
                    if (pm.getActivityInfo(component, 0).exported) {
                        Intent query = new Intent(Intent.ACTION_MAIN)
                                .addCategory(Intent.CATEGORY_LAUNCHER).setPackage(component.getPackageName());
                        boolean isLauncherActivity = pm.queryIntentActivities(query, 0)
                                .stream().anyMatch(match -> component.getClassName().equals(match.activityInfo.name));
                        Intent intent = isLauncherActivity
                                ? Intent.makeMainActivity(component) : new Intent().setComponent(component);
                        context.startActivity(intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
                        return true;
                    } else {
                        log(Log.WARN, TAG, "indicator target is no longer exported: "
                                + component.flattenToShortString());
                    }
                } catch (PackageManager.NameNotFoundException | ActivityNotFoundException
                        | SecurityException | IllegalAccessException error) {
                    log(Log.WARN, TAG, "indicator target unavailable: " + component.flattenToShortString()
                            + ", " + error);
                }
                return chain.proceed();
            });
            log(Log.INFO, TAG, "custom indicator activity hook installed");
        } catch (Throwable error) {
            log(Log.WARN, TAG, "custom indicator activity hook unavailable: " + error);
        }
    }
}
