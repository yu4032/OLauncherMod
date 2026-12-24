package com.yu4032.olaunchermod;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

import io.github.libxposed.api.XposedModule;
import io.github.libxposed.api.XposedInterface.HookHandle;

/** Applies only when the installed launcher exposes the native folder path we support. */
final class FolderLayoutHooks {
    private static final String TAG = "OLauncherMod";
    private static final String BASE = "com.android.launcher3.";
    private static final String FOLDER = BASE + "folder.";

    private record Layout(FolderLayoutPolicy.Grid grid, int nativeColumns, int nativeRows,
            int cellWidth, int cellHeight, int headerWidth) {}

    private FolderLayoutHooks() {}

    static void install(XposedModule module, ClassLoader loader, ModuleConfigStore store,
            String launcherApk) {
        FolderLayoutConfig config = FolderLayoutConfig.fromConfig(
                store.readFirstLine(ModuleConfigStore.FOLDER_LAYOUT_FILE).line());
        if (!config.enabled()) return;
        List<HookHandle> handles = new ArrayList<>();
        try {
            var symbols = FolderLayoutSymbols.resolve(launcherApk);
            new Hooks(loader, config, symbols).register(module, handles);
            module.log(Log.INFO, TAG, "Opened folder layout hooks installed: bindItems("
                    + symbols.bindParameter() + "), positioning=" + symbols.centerMethod());
        } catch (Throwable error) {
            for (HookHandle handle : handles) handle.unhook();
            module.log(Log.WARN, TAG, "Folder layout unavailable: " + error);
        }
    }

    private static final class Hooks {
        final FolderLayoutConfig config;
        final Class<?> folder, pages, organizer;
        final Field activity, content, host, owner, model, recommendation, header, folderRoot;
        final Field nativeCols, nativeRows, gaps;
        final List<AccessibleObject> widthPath, heightPath;
        final Field pageOrganizer, orgCols, orgRows, orgCapacity, pageRows, border, lpX, lpY;
        final Method dragLayer, layerInsets, getIdp, getProfile, isWork, setGrid, setCell, setFolderInfo;
        final Method arrange, arrangeDirect, bind, setup, create, measure, center;
        final WeakHashMap<ViewGroup, Layout> active = new WeakHashMap<>();
        final ThreadLocal<Object> binding = new ThreadLocal<>();
        final ThreadLocal<ViewGroup> arranging = new ThreadLocal<>();

        Hooks(ClassLoader loader, FolderLayoutConfig config, FolderLayoutSymbols.Resolved symbols)
                throws ReflectiveOperationException {
            this.config = config;
            var dimensions = symbols.dimensions();
            Class<?> baseFolder = load(loader, FOLDER + "Folder");
            folder = load(loader, FOLDER + "OplusFolder");
            Class<?> basePages = load(loader, FOLDER + "FolderPagedView");
            pages = load(loader, FOLDER + "OplusFolderPagedView");
            organizer = load(loader, FOLDER + "FolderGridOrganizer");
            Class<?> ext = load(loader, FOLDER + "FolderPagedViewExtImpV2");
            Class<?> activityType = load(loader, BASE + "views.ActivityContext");
            Class<?> layer = load(loader, BASE + "views.BaseDragLayer");
            Class<?> lp = load(loader, BASE + "views.BaseDragLayer$LayoutParams");
            Class<?> profile = load(loader, BASE + "DeviceProfile");
            Class<?> invariant = load(loader, BASE + "InvariantDeviceProfile");
            Class<?> oplusInvariant = load(loader, BASE + "OplusInvariantDeviceProfile");
            Class<?> cell = load(loader, BASE + "CellLayout");
            Class<?> info = load(loader, BASE + "model.data.FolderInfo");
            activity = field(load(loader, BASE + "stack.view.MultipleSizeGroup"), "mActivityContext", activityType);
            content = field(baseFolder, "mContent", basePages);
            host = field(ext, "mHostView", basePages);
            owner = field(basePages, "mFolder", baseFolder);
            model = field(baseFolder, "mInfo", info);
            recommendation = field(info, "mRecommendId", int.class);
            header = field(folder, "mFolderHeader", load(loader, "androidx.constraintlayout.widget.ConstraintLayout"));
            folderRoot = field(folder, "mFolderContentRoot", android.widget.FrameLayout.class);
            widthPath = geometryPath(loader, dimensions.width(), profile);
            heightPath = geometryPath(loader, dimensions.height(), profile);
            Class<?> shape = memberType(widthPath.get(0));
            gaps = uniquePoint(shape); // Do not guess when there are multiple Point fields.
            nativeCols = field(invariant, "numFolderColumns", int.class);
            nativeRows = field(invariant, "numFolderRows", int.class);
            pageOrganizer = field(basePages, "mOrganizer", organizer);
            setFolderInfo = method(organizer, "setFolderInfo", organizer, info);
            orgCols = field(organizer, "mMaxCountX", int.class);
            orgRows = field(organizer, "mMaxCountY", int.class);
            orgCapacity = field(organizer, "mMaxItemsPerPage", int.class);
            pageRows = field(basePages, "mGridCountY", int.class);
            border = field(cell, "mBorderSpace", Point.class);
            lpX = field(lp, "x", int.class);
            lpY = field(lp, "y", int.class);
            dragLayer = method(activityType, "getDragLayer", layer);
            layerInsets = method(layer, "getInsets", Rect.class);
            Class<?> appState = load(loader, BASE + "LauncherAppState");
            getIdp = HookSymbols.method(appState, "getIDP", oplusInvariant, true, false, Context.class);
            getProfile = method(invariant, "getDeviceProfile", profile, Context.class);
            isWork = method(folder, "isWorkFolder", boolean.class);
            setGrid = method(cell, "setGridSize", void.class, int.class, int.class);
            setCell = method(cell, "setCellDimensions", void.class, int.class, int.class);
            arrange = method(ext, "arrangeChildren", void.class, List.class, boolean.class);
            arrangeDirect = method(basePages, "arrangeChildren", void.class, List.class);
            bind = method(basePages, "bindItems", void.class, type(loader, symbols.bindParameter()));
            setup = method(pages, "setupContentDimensions", void.class, int.class);
            create = method(pages, "createAndAddNewPage", cell);
            measure = method(folder, "onMeasure", void.class, int.class, int.class);
            center = method(folder, symbols.centerMethod(), void.class);
            if (center.getDeclaringClass() != folder || setup.getDeclaringClass() != pages
                    || create.getDeclaringClass() != pages || measure.getDeclaringClass() != folder) {
                throw new NoSuchMethodException("Missing native folder overrides");
            }
        }

        void register(XposedModule module, List<HookHandle> handles) {
            handles.add(module.hook(bind).intercept(chain -> {
                Object previous = binding.get();
                binding.set(chain.getThisObject());
                try { return chain.proceed(); }
                finally { if (previous == null) binding.remove(); else binding.set(previous); }
            }));
            handles.add(module.hook(arrange).intercept(chain -> {
                if (!(host.get(chain.getThisObject()) instanceof ViewGroup view) || !prepare(view)) {
                    return chain.proceed();
                }
                ViewGroup previous = arranging.get();
                arranging.set(view);
                try {
                    // Opening is display-only. Don't persist layout coordinates during bind.
                    return binding.get() == view && (boolean) chain.getArg(1)
                            ? chain.proceed(new Object[]{chain.getArg(0), false}) : chain.proceed();
                } finally { restoreArrangement(previous); }
            }));
            handles.add(module.hook(arrangeDirect).intercept(chain -> {
                ViewGroup view = (ViewGroup) chain.getThisObject();
                if (!prepare(view)) return chain.proceed();
                ViewGroup previous = arranging.get();
                arranging.set(view);
                try { return chain.proceed(); }
                finally { restoreArrangement(previous); }
            }));
            handles.add(module.hook(setup).intercept(chain -> {
                ViewGroup view = (ViewGroup) chain.getThisObject();
                Layout layout = active.get(view);
                if (layout == null || arranging.get() != view) return chain.proceed();
                applyOrganizer(view, layout);
                Object result = chain.proceed();
                // Pages are empty at this point in the native arrange loop.
                int rows = layout.grid().visibleRows((int) chain.getArg(0));
                pageRows.setInt(view, rows);
                for (int i = 0; i < view.getChildCount(); i++) applyPage(view.getChildAt(i), layout, rows);
                return result;
            }));
            handles.add(module.hook(create).intercept(chain -> {
                Object result = chain.proceed(); // This method replaces mOrganizer on every new page.
                ViewGroup view = (ViewGroup) chain.getThisObject();
                Layout layout = active.get(view);
                if (layout != null && arranging.get() == view && result instanceof View cell) {
                    setFolderInfo.invoke(pageOrganizer.get(view), model.get(owner.get(view)));
                    applyOrganizer(view, layout);
                    applyPage(cell, layout, Math.max(1, pageRows.getInt(view)));
                }
                return result;
            }));
            handles.add(module.hook(measure).intercept(chain -> {
                View view = (View) chain.getThisObject();
                ViewGroup grid = (ViewGroup) content.get(view);
                Layout layout = active.get(grid);
                if (layout != null) fitCells(view, grid, layout);
                return chain.proceed();
            }));
            handles.add(module.hook(center).intercept(chain -> {
                Object result = chain.proceed();
                View view = (View) chain.getThisObject();
                ViewGroup grid = (ViewGroup) content.get(view);
                Layout layout = active.get(grid);
                ViewGroup.LayoutParams lp = view.getLayoutParams();
                if (layout != null && lpX.getDeclaringClass().isInstance(lp)
                        && lp.width > 0 && lp.height > 0) {
                    Rect safe = bounds(view, layout.headerWidth());
                    if (safe != null) {
                        lpX.setInt(lp, FolderLayoutPolicy.clampPosition(lpX.getInt(lp), safe.left, safe.right, lp.width));
                        lpY.setInt(lp, FolderLayoutPolicy.clampPosition(lpY.getInt(lp), safe.top, safe.bottom, lp.height));
                        view.requestLayout();
                    }
                }
                return result;
            }));
        }

        void restoreArrangement(ViewGroup previous) {
            if (previous == null) arranging.remove(); else arranging.set(previous);
        }

        boolean prepare(ViewGroup view) throws ReflectiveOperationException {
            Object panel = owner.get(view);
            if (view.getClass() != pages || panel == null || panel.getClass() != folder) return false;
            Object info = model.get(panel);
            Object org = pageOrganizer.get(view);
            if (info == null || org == null || org.getClass() != organizer
                    || recommendation.getInt(info) > 0 || (boolean) isWork.invoke(panel)) return false;
            View folderView = (View) panel;
            Object invariant = getIdp.invoke(null, view.getContext());
            if (invariant == null) return false;
            Object profile = getProfile.invoke(invariant, view.getContext());
            if (profile == null) return false;
            Object shape = read(widthPath.get(0), profile);
            if (shape == null) return false;
            int nx = nativeCols.getInt(invariant), ny = nativeRows.getInt(invariant);
            int width = (int) read(widthPath.get(1), shape);
            int height = (int) read(heightPath.get(1), shape);
            int headerWidth = dp(view, 160);
            Rect safe = bounds(folderView, headerWidth);
            if (safe == null) return false;
            View first = view.getChildAt(0);
            Point gap = first == null ? (gaps == null ? null : (Point) gaps.get(shape))
                    : (Point) border.get(first);
            if (gap == null) return false;
            int innerWidth = safe.width() - padX(folderView) - padX(view)
                    - pagePadding(first, view, "left") - pagePadding(first, view, "right");
            int innerHeight = safe.height() - chromeHeight(folderView) - view.getPaddingBottom()
                    - Math.max(view.getPaddingTop(), dimen(view, "folder_pageview_padding_top"))
                    - pagePadding(first, view, "top") - pagePadding(first, view, "bottom");
            FolderLayoutPolicy.Grid grid = FolderLayoutPolicy.fit(config.columns(), nx, ny, width,
                    height, Math.max(0, gap.x), Math.max(0, gap.y), innerWidth, innerHeight,
                    Math.min(width, dp(view, 64)));
            if (grid == null) return false;
            Layout layout = new Layout(grid, nx, ny, width, height, headerWidth);
            active.put(view, layout);
            // The vendor's reuse check compares against the IDP. Reset only these folder
            // pages before its synchronous clear/rebind loop, not the shared IDP.
            for (int i = 0; i < view.getChildCount(); i++) {
                View cell = view.getChildAt(i);
                setGrid.invoke(cell, layout.nativeColumns(), layout.nativeRows());
            }
            return true;
        }

        static List<AccessibleObject> geometryPath(ClassLoader loader,
                DexMethodScanner.Value value, Class<?> profile) throws ReflectiveOperationException {
            var root = geometryMember(loader, value.receiver());
            var leaf = geometryMember(loader, value);
            if (((Member) root).getDeclaringClass() != profile
                    || ((Member) leaf).getDeclaringClass() != memberType(root)
                    || memberType(leaf) != int.class) throw new NoSuchFieldException("Folder cell path");
            return List.of(root, leaf);
        }

        static AccessibleObject geometryMember(ClassLoader loader, DexMethodScanner.Value v)
                throws ReflectiveOperationException {
            if (v.field() != null) {
                var ref = v.field();
                return field(load(loader, ref.ownerBinaryName()), ref.name(), type(loader, ref.typeDescriptor()));
            }
            var ref = v.getter();
            return method(load(loader, ref.ownerBinaryName()), ref.name(), type(loader, ref.returnDescriptor()));
        }

        static Class<?> type(ClassLoader loader, String desc) throws ClassNotFoundException {
            return "I".equals(desc) ? int.class : load(loader, DexMethodScanner.fromDescriptor(desc));
        }

        static Class<?> memberType(AccessibleObject member) {
            return member instanceof Field field ? field.getType() : ((Method) member).getReturnType();
        }

        static Object read(AccessibleObject member, Object object)
                throws ReflectiveOperationException {
            return member instanceof Field field ? field.get(object) : ((Method) member).invoke(object);
        }

        static Field uniquePoint(Class<?> shape) {
            try { return HookSymbols.field(shape, "folderBorderSpace", Point.class, false, true); }
            catch (ReflectiveOperationException ignored) { return null; }
        }

        void applyOrganizer(ViewGroup view, Layout layout) throws IllegalAccessException {
            Object org = pageOrganizer.get(view);
            orgCols.setInt(org, layout.grid().columns());
            orgRows.setInt(org, layout.grid().rows());
            orgCapacity.setInt(org, layout.grid().capacity());
        }

        void applyPage(View cell, Layout layout, int rows) throws ReflectiveOperationException {
            setGrid.invoke(cell, layout.grid().columns(), rows);
            setCell.invoke(cell, layout.grid().cellWidth(), layout.grid().cellHeight());
        }

        void fitCells(View panel, ViewGroup grid, Layout layout) throws ReflectiveOperationException {
            Rect safe = bounds(panel, layout.headerWidth());
            if (safe == null) return;
            int rows = Math.max(1, pageRows.getInt(grid));
            int cols = layout.grid().columns();
            View first = grid.getChildAt(0);
            if (first == null) return;
            Point spacing = (Point) border.get(first);
            int width = safe.width() - padX(panel) - padX(grid) - padX(first);
            int height = safe.height() - chromeHeight(panel) - padY(grid) - padY(first);
            int w = Math.max(1, Math.min(layout.cellWidth(), (width - (cols - 1) * spacing.x) / cols));
            int h = Math.max(1, Math.min(layout.cellHeight(), (height - (rows - 1) * spacing.y) / rows));
            for (int i = 0; i < grid.getChildCount(); i++) setCell.invoke(grid.getChildAt(i), w, h);
        }

        Rect bounds(View panel, int minWidth) throws ReflectiveOperationException {
            Object context = activity.get(panel);
            if (context == null || !(dragLayer.invoke(context) instanceof View layer)
                    || layer.getWidth() <= 0 || layer.getHeight() <= 0) return null;
            Rect nativeInsets = (Rect) layerInsets.invoke(layer);
            Insets system = Insets.NONE;
            WindowInsets window = layer.getRootWindowInsets();
            if (window != null) system = window.getInsetsIgnoringVisibility(
                    WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
            Rect safe = new Rect(Math.max(nativeInsets.left, system.left),
                    Math.max(nativeInsets.top, system.top),
                    layer.getWidth() - Math.max(nativeInsets.right, system.right),
                    layer.getHeight() - Math.max(nativeInsets.bottom, system.bottom));
            int edge = dp(panel, config.edgeDp());
            safe.inset(FolderLayoutPolicy.safeEdge(safe.width(), edge, minWidth),
                    FolderLayoutPolicy.safeEdge(safe.height(), edge, chromeHeight(panel) + dp(panel, 96)));
            return safe.isEmpty() ? null : safe;
        }

        int chromeHeight(View panel) throws IllegalAccessException {
            View title = (View) header.get(panel);
            View root = (View) folderRoot.get(panel);
            return padY(panel) + Math.max(dp(panel, 56), title == null ? 0 : title.getMeasuredHeight())
                    + dimen(panel, "folder_content_wrapper_margin_top") + (root == null ? 0 : padY(root));
        }

        static int pagePadding(View first, View source, String side) {
            if (first != null) return switch (side) {
                case "left" -> first.getPaddingLeft();
                case "right" -> first.getPaddingRight();
                case "top" -> first.getPaddingTop();
                default -> first.getPaddingBottom();
            };
            return side.equals("top") ? 0 : dimen(source, "folder_pageview_padding_" + side);
        }

        static int dimen(View v, String name) {
            Resources res = v.getResources();
            int id = res.getIdentifier(name, "dimen", v.getContext().getPackageName());
            return id == 0 ? 0 : res.getDimensionPixelSize(id);
        }

        static int dp(View v, int value) { return Math.round(v.getResources().getDisplayMetrics().density * value); }
        static int padX(View v) { return v.getPaddingLeft() + v.getPaddingRight(); }
        static int padY(View v) { return v.getPaddingTop() + v.getPaddingBottom(); }
        static Class<?> load(ClassLoader loader, String name) throws ClassNotFoundException {
            return Class.forName(name, false, loader);
        }
        static Field field(Class<?> owner, String name, Class<?> type) throws ReflectiveOperationException {
            return HookSymbols.field(owner, name, type, false, false);
        }
        static Method method(Class<?> owner, String name, Class<?> result, Class<?>... args)
                throws ReflectiveOperationException {
            return HookSymbols.method(owner, name, result, false, false, args);
        }
    }
}
