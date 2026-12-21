package com.yu4032.olaunchermod;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

import io.github.libxposed.api.XposedModule;

/**
 * Injects an in-panel search/filter bar into ColorOS Launcher's built-in
 * "替换图标" ({@code UxChangeIconPanelFragment}) dialog so users can filter
 * across the full icon pack by drawable name, package name, or localized app
 * label instead of scrolling page by page.
 */
final class ChangeIconSearchHook {
    private static final String TAG = "OLauncherMod";
    private static final String FRAGMENT_CLASS =
            "com.oplus.uxicon.ui.ui.UxChangeIconPanelFragment";
    private static final int MAX_VISIBLE_RESULTS = 200;

    private static final ExecutorService SEARCH_EXECUTOR = Executors.newSingleThreadExecutor();
    private static final ExecutorService DECODE_EXECUTOR = Executors.newFixedThreadPool(2);
    private static final Handler MAIN_HANDLER = new Handler(Looper.getMainLooper());

    /** packPkg -> (drawableName -> list of packageNames / localized labels from appfilter.xml) */
    private static final ConcurrentHashMap<String, Map<String, List<String>>> APPFILTER_CACHE =
            new ConcurrentHashMap<>();
    private static volatile Map<String, String> installedAppLabels;

    private ChangeIconSearchHook() {}

    static void install(XposedModule module, ClassLoader loader) {
        try {
            Class<?> fragClass = Class.forName(FRAGMENT_CLASS, false, loader);
            Method selectResultMethod = findSelectResultMethod(fragClass);
            Class<?> itemClass = selectResultMethod.getParameterTypes()[0];
            Field itemNameField = HookSymbols.field(itemClass, "a", String.class, false, true);

            Field panelViewField = HookSymbols.field(fragClass, "mPanelView", View.class, false, false);
            Field appInfoListField = fragClass.getDeclaredField("mAppInfoList");
            appInfoListField.setAccessible(true);
            Field currentPageField = HookSymbols.field(fragClass, "mCurrentPage", int.class, false, false);
            Field staticPackItemsField = HookSymbols.field(fragClass, "c", ArrayList.class, true, true);
            Field viewPagerField = fragClass.getDeclaredField("mViewPager2");
            viewPagerField.setAccessible(true);

            Method initViewMethod = HookSymbols.method(fragClass, "initView",
                    void.class, false, false, View.class);
            Method pageLoadMethod = HookSymbols.method(fragClass, "I",
                    void.class, false, false, int.class);
            Method onHideMethod = HookSymbols.method(fragClass, "onHide",
                    void.class, false, false, Boolean.class);
            Method onDestroyViewMethod = HookSymbols.method(fragClass, "onDestroyView",
                    void.class, false, false);
            Method getContextMethod = fragClass.getMethod("getContext");

            Method fallbackLoadPackItems = null;
            try {
                Class<?> loaderClass = HookSymbols.classByAnyName(loader, "hub", "gqb");
                fallbackLoadPackItems = HookSymbols.method(loaderClass, "b",
                        ArrayList.class, true, true, Context.class, String.class);
            } catch (Throwable ignored) {
                // Static cache UxChangeIconPanelFragment.c still covers loaded tabs.
            }
            final Method loadPackItemsMethod = fallbackLoadPackItems;

            final WeakHashMap<Object, PanelController> controllers = new WeakHashMap<>();

            module.hook(initViewMethod).intercept(chain -> {
                Object result = chain.proceed();
                Object fragment = chain.getThisObject();
                try {
                    View panelView = (View) panelViewField.get(fragment);
                    Context context = (Context) getContextMethod.invoke(fragment);
                    if (panelView instanceof ViewGroup && context != null) {
                        PanelController controller = new PanelController(
                                module, fragment, context, (ViewGroup) panelView,
                                appInfoListField, currentPageField, staticPackItemsField,
                                viewPagerField, itemNameField, selectResultMethod,
                                loadPackItemsMethod);
                        if (controller.attach()) {
                            controllers.put(fragment, controller);
                        }
                    }
                } catch (Throwable error) {
                    module.log(Log.ERROR, TAG, "change-icon search UI attach failed: " + error);
                }
                return result;
            });

            module.hook(pageLoadMethod).intercept(chain -> {
                Object result = chain.proceed();
                PanelController controller = controllers.get(chain.getThisObject());
                if (controller != null) {
                    int page = (Integer) chain.getArgs().get(0);
                    controller.onPageChanged(page);
                }
                return result;
            });

            module.hook(onHideMethod).intercept(chain -> {
                PanelController controller = controllers.get(chain.getThisObject());
                if (controller != null) {
                    controller.resetSearch();
                }
                return chain.proceed();
            });

            module.hook(onDestroyViewMethod).intercept(chain -> {
                PanelController controller = controllers.remove(chain.getThisObject());
                if (controller != null) {
                    controller.destroy();
                }
                return chain.proceed();
            });

            module.log(Log.INFO, TAG, "built-in change-icon search hook installed (item="
                    + itemClass.getName() + ")");
        } catch (Throwable error) {
            module.log(Log.WARN, TAG, "built-in change-icon search hook unavailable: " + error);
        }
    }

    /**
     * Resolves {@code UxChangeIconPanelFragment.D(<IconItem>, Drawable)} structurally so
     * R8 renames of the obfuscated icon-item class (e.g. {@code h7c} in 17.5.5 -> {@code abc}
     * in 17.6.4) do not break icon search.
     */
    private static Method findSelectResultMethod(Class<?> fragClass) throws NoSuchMethodException {
        Method named = null;
        Method unique = null;
        int matches = 0;
        for (Method m : fragClass.getDeclaredMethods()) {
            if (m.isSynthetic() || m.getReturnType() != void.class) continue;
            Class<?>[] p = m.getParameterTypes();
            if (p.length == 2 && p[1] == Drawable.class && !p[0].isPrimitive()) {
                matches++;
                unique = m;
                if ("D".equals(m.getName())) {
                    named = m;
                }
            }
        }
        Method target = named != null ? named : (matches == 1 ? unique : null);
        if (target == null) {
            throw new NoSuchMethodException("No unique select-icon method (*, Drawable) in "
                    + fragClass.getName() + " (matches=" + matches + ")");
        }
        target.setAccessible(true);
        return target;
    }

    private static final class PanelController {
        private final XposedModule module;
        private final Object fragment;
        private final Context context;
        private final ViewGroup panelView;
        private final Field appInfoListField;
        private final Field currentPageField;
        private final Field staticPackItemsField;
        private final Field viewPagerField;
        private final Field itemNameField;
        private final Method selectResultMethod;
        private final Method loadPackItemsMethod;

        private View viewPagerView;
        private EditText searchInput;
        private TextView clearButton;
        private LinearLayout resultsContainer;
        private TextView statusText;
        private GridView resultsGrid;
        private SearchGridAdapter gridAdapter;

        private final AtomicInteger searchGeneration = new AtomicInteger();
        private Runnable pendingSearch;
        private volatile boolean destroyed;
        private int lastPageIndex = -1;

        PanelController(
                XposedModule module,
                Object fragment,
                Context context,
                ViewGroup panelView,
                Field appInfoListField,
                Field currentPageField,
                Field staticPackItemsField,
                Field viewPagerField,
                Field itemNameField,
                Method selectResultMethod,
                Method loadPackItemsMethod) {
            this.module = module;
            this.fragment = fragment;
            this.context = context;
            this.panelView = panelView;
            this.appInfoListField = appInfoListField;
            this.currentPageField = currentPageField;
            this.staticPackItemsField = staticPackItemsField;
            this.viewPagerField = viewPagerField;
            this.itemNameField = itemNameField;
            this.selectResultMethod = selectResultMethod;
            this.loadPackItemsMethod = loadPackItemsMethod;
        }

        boolean attach() {
            int pagerId = context.getResources().getIdentifier(
                    "icon_view_pager", "id", context.getPackageName());
            int tabId = context.getResources().getIdentifier(
                    "tab_layout", "id", context.getPackageName());
            View pager = pagerId != 0 ? panelView.findViewById(pagerId) : null;
            View tab = tabId != 0 ? panelView.findViewById(tabId) : null;
            if (pager == null || !(pager.getParent() instanceof LinearLayout container)) {
                return false;
            }
            this.viewPagerView = pager;

            boolean isNight = (context.getResources().getConfiguration().uiMode
                    & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;
            int textColor = isNight ? Color.parseColor("#F5F6F8") : Color.parseColor("#17181B");
            int hintColor = isNight ? Color.parseColor("#88F5F6F8") : Color.parseColor("#8017181B");
            int pillBgColor = isNight ? Color.parseColor("#24FFFFFF") : Color.parseColor("#12000000");
            int accentColor = isNight ? Color.parseColor("#9DBBFF") : Color.parseColor("#2564D8");

            // Search bar container
            LinearLayout searchBar = new LinearLayout(context);
            searchBar.setOrientation(LinearLayout.HORIZONTAL);
            searchBar.setGravity(Gravity.CENTER_VERTICAL);
            GradientDrawable pill = new GradientDrawable();
            pill.setColor(pillBgColor);
            pill.setCornerRadius(dp(14));
            searchBar.setBackground(pill);
            searchBar.setPadding(dp(14), dp(2), dp(8), dp(2));

            LinearLayout.LayoutParams barLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, dp(40));
            barLp.setMargins(dp(16), dp(6), dp(16), dp(6));

            searchInput = new EditText(context);
            searchInput.setBackground(null);
            searchInput.setSingleLine(true);
            searchInput.setImeOptions(EditorInfo.IME_ACTION_SEARCH);
            searchInput.setHint("搜索图标名、应用名或包名");
            searchInput.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f);
            searchInput.setTextColor(textColor);
            searchInput.setHintTextColor(hintColor);
            searchInput.setPadding(0, 0, dp(4), 0);
            searchBar.addView(searchInput, new LinearLayout.LayoutParams(
                    0, ViewGroup.LayoutParams.MATCH_PARENT, 1f));

            clearButton = new TextView(context);
            clearButton.setText("清除");
            clearButton.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f);
            clearButton.setTextColor(accentColor);
            clearButton.setGravity(Gravity.CENTER);
            clearButton.setPadding(dp(8), dp(4), dp(8), dp(4));
            clearButton.setVisibility(View.GONE);
            clearButton.setOnClickListener(v -> {
                searchInput.setText("");
                hideKeyboard();
            });
            searchBar.addView(clearButton, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.MATCH_PARENT));

            // Search results container (replaces icon_view_pager while query is non-empty)
            resultsContainer = new LinearLayout(context);
            resultsContainer.setOrientation(LinearLayout.VERTICAL);
            resultsContainer.setVisibility(View.GONE);

            statusText = new TextView(context);
            statusText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f);
            statusText.setTextColor(hintColor);
            statusText.setPadding(dp(20), dp(2), dp(20), dp(6));
            resultsContainer.addView(statusText, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

            resultsGrid = new GridView(context);
            resultsGrid.setNumColumns(4);
            resultsGrid.setStretchMode(GridView.STRETCH_COLUMN_WIDTH);
            resultsGrid.setHorizontalSpacing(dp(6));
            resultsGrid.setVerticalSpacing(dp(10));
            resultsGrid.setPadding(dp(14), dp(4), dp(14), dp(16));
            resultsGrid.setClipToPadding(false);
            gridAdapter = new SearchGridAdapter(context, textColor);
            resultsGrid.setAdapter(gridAdapter);
            resultsGrid.setOnItemClickListener((parent, view, position, id) -> {
                ChangeIconSearchFilter.Entry<Object> entry = gridAdapter.getItem(position);
                if (entry != null) {
                    onResultClicked(entry);
                }
            });
            resultsContainer.addView(resultsGrid, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

            int insertIdx = tab != null && tab.getParent() == container
                    ? container.indexOfChild(tab) + 1
                    : container.indexOfChild(pager);
            if (insertIdx < 0) insertIdx = 0;

            container.addView(searchBar, insertIdx, barLp);
            container.addView(resultsContainer, insertIdx + 1,
                    new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

            searchInput.addTextChangedListener(new TextWatcher() {
                @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
                @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
                @Override public void afterTextChanged(Editable s) {
                    String q = s == null ? "" : s.toString();
                    clearButton.setVisibility(q.isEmpty() ? View.GONE : View.VISIBLE);
                    scheduleSearch(q);
                }
            });
            searchInput.setOnEditorActionListener((v, actionId, event) -> {
                if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                    hideKeyboard();
                    return true;
                }
                return false;
            });
            return true;
        }

        void onPageChanged(int pageIndex) {
            lastPageIndex = pageIndex;
            if (destroyed || searchInput == null) return;
            String q = searchInput.getText() == null ? "" : searchInput.getText().toString();
            if (!q.trim().isEmpty()) {
                scheduleSearch(q);
            }
        }

        void resetSearch() {
            if (pendingSearch != null) {
                MAIN_HANDLER.removeCallbacks(pendingSearch);
                pendingSearch = null;
            }
            searchGeneration.incrementAndGet();
            if (searchInput != null && searchInput.length() > 0) {
                searchInput.setText("");
            }
            hideKeyboard();
            showNativePager();
        }

        void destroy() {
            destroyed = true;
            if (pendingSearch != null) {
                MAIN_HANDLER.removeCallbacks(pendingSearch);
                pendingSearch = null;
            }
            searchGeneration.incrementAndGet();
        }

        private void showNativePager() {
            if (resultsContainer != null) resultsContainer.setVisibility(View.GONE);
            if (viewPagerView != null) viewPagerView.setVisibility(View.VISIBLE);
        }

        private void scheduleSearch(String rawQuery) {
            if (pendingSearch != null) {
                MAIN_HANDLER.removeCallbacks(pendingSearch);
                pendingSearch = null;
            }
            String trimmed = rawQuery == null ? "" : rawQuery.trim();
            if (trimmed.isEmpty()) {
                searchGeneration.incrementAndGet();
                gridAdapter.clear();
                showNativePager();
                return;
            }

            if (viewPagerView != null) viewPagerView.setVisibility(View.GONE);
            if (resultsContainer != null) resultsContainer.setVisibility(View.VISIBLE);
            statusText.setText("正在搜索…");

            int gen = searchGeneration.incrementAndGet();
            pendingSearch = () -> runSearchAsync(trimmed, gen);
            MAIN_HANDLER.postDelayed(pendingSearch, 140L);
        }

        private int resolveCurrentPageIndex() {
            try {
                Object pager = viewPagerField.get(fragment);
                if (pager != null) {
                    int item = (Integer) pager.getClass().getMethod("getCurrentItem").invoke(pager);
                    if (item >= 0) return item;
                }
            } catch (Throwable ignored) {}
            try {
                int p = currentPageField.getInt(fragment);
                if (p >= 0) return p;
            } catch (Throwable ignored) {}
            return Math.max(0, lastPageIndex);
        }

        @SuppressWarnings("unchecked")
        private void runSearchAsync(String query, int gen) {
            final int pageIndex = resolveCurrentPageIndex();
            final String packPkg;
            try {
                List<ApplicationInfo> list = (List<ApplicationInfo>) appInfoListField.get(fragment);
                if (list == null || list.isEmpty() || pageIndex < 0 || pageIndex >= list.size()) {
                    MAIN_HANDLER.post(() -> {
                        if (!destroyed && gen == searchGeneration.get()) {
                            statusText.setText("图标包尚未加载完成，请稍候");
                            gridAdapter.clear();
                        }
                    });
                    return;
                }
                packPkg = list.get(pageIndex).packageName;
            } catch (Throwable error) {
                module.log(Log.WARN, TAG, "unable to resolve current icon pack: " + error);
                return;
            }

            SEARCH_EXECUTOR.execute(() -> {
                if (destroyed || gen != searchGeneration.get()) return;
                try {
                    List<?> rawItems = obtainPackItems(pageIndex, packPkg);
                    if (destroyed || gen != searchGeneration.get()) return;
                    if (rawItems == null || rawItems.isEmpty()) {
                        MAIN_HANDLER.post(() -> {
                            if (!destroyed && gen == searchGeneration.get()) {
                                statusText.setText("当前图标包暂无可搜索图标");
                                gridAdapter.clear();
                            }
                        });
                        return;
                    }

                    Map<String, List<String>> aliasMap = getOrBuildAppFilterAliases(context, packPkg);
                    List<ChangeIconSearchFilter.Entry<Object>> entries = new ArrayList<>(rawItems.size());
                    for (Object raw : rawItems) {
                        if (raw == null) continue;
                        String drawableName = (String) itemNameField.get(raw);
                        if (TextUtils.isEmpty(drawableName)) continue;
                        List<String> aliases = aliasMap.getOrDefault(
                                drawableName.toLowerCase(Locale.ROOT), Collections.emptyList());
                        entries.add(new ChangeIconSearchFilter.Entry<>(raw, drawableName, aliases));
                    }

                    List<ChangeIconSearchFilter.Entry<Object>> matched =
                            ChangeIconSearchFilter.filter(entries, query);
                    int totalMatched = matched.size();
                    List<ChangeIconSearchFilter.Entry<Object>> shown = totalMatched > MAX_VISIBLE_RESULTS
                            ? matched.subList(0, MAX_VISIBLE_RESULTS) : matched;
                    Resources packRes = context.getPackageManager().getResourcesForApplication(packPkg);

                    MAIN_HANDLER.post(() -> {
                        if (destroyed || gen != searchGeneration.get()) return;
                        if (totalMatched == 0) {
                            statusText.setText("未找到与「" + query + "」匹配的图标（共扫描 " + entries.size() + " 个）");
                        } else if (totalMatched > MAX_VISIBLE_RESULTS) {
                            statusText.setText("找到 " + totalMatched + " 个匹配图标，显示前 " + MAX_VISIBLE_RESULTS + " 个");
                        } else {
                            statusText.setText("找到 " + totalMatched + " 个匹配图标（共 " + entries.size() + " 个）");
                        }
                        gridAdapter.update(packPkg, packRes, shown);
                    });
                } catch (Throwable error) {
                    module.log(Log.WARN, TAG, "change-icon search failed: " + error);
                    MAIN_HANDLER.post(() -> {
                        if (!destroyed && gen == searchGeneration.get()) {
                            statusText.setText("搜索失败：" + error.getMessage());
                        }
                    });
                }
            });
        }

        private List<?> obtainPackItems(int pageIndex, String packPkg) {
            try {
                ArrayList<?> allTabs = (ArrayList<?>) staticPackItemsField.get(null);
                if (allTabs != null && pageIndex >= 0 && pageIndex < allTabs.size()) {
                    Object tabItems = allTabs.get(pageIndex);
                    if (tabItems instanceof List<?> list && !list.isEmpty()) {
                        return new ArrayList<>(list);
                    }
                }
            } catch (Throwable ignored) {}

            if (loadPackItemsMethod != null) {
                try {
                    Object loaded = loadPackItemsMethod.invoke(null, context, packPkg);
                    if (loaded instanceof List<?> list) {
                        return list;
                    }
                } catch (Throwable error) {
                    module.log(Log.WARN, TAG, "fallback icon pack item load failed: " + error);
                }
            }
            return Collections.emptyList();
        }

        private void onResultClicked(ChangeIconSearchFilter.Entry<Object> entry) {
            hideKeyboard();
            Drawable drawable = gridAdapter.loadDrawableSync(entry.drawableName());
            if (drawable == null) return;
            try {
                // Ensure mCurrentPage is valid (not Integer.MIN_VALUE) before calling D().
                if (currentPageField.getInt(fragment) < 0) {
                    currentPageField.setInt(fragment, resolveCurrentPageIndex());
                }
                selectResultMethod.invoke(fragment, entry.rawItem(), drawable);
            } catch (Throwable error) {
                module.log(Log.ERROR, TAG, "applying searched icon failed: " + error);
            }
        }

        private void hideKeyboard() {
            if (searchInput == null) return;
            try {
                InputMethodManager imm = (InputMethodManager)
                        context.getSystemService(Context.INPUT_METHOD_SERVICE);
                if (imm != null) {
                    imm.hideSoftInputFromWindow(searchInput.getWindowToken(), 0);
                }
            } catch (Throwable ignored) {}
        }

        private int dp(int value) {
            return Math.round(value * context.getResources().getDisplayMetrics().density);
        }
    }

    private static final class SearchGridAdapter extends BaseAdapter {
        private final Context context;
        private final int textColor;
        private final LruCache<String, Drawable> drawableCache = new LruCache<>(160);
        private String packPkg = "";
        private Resources packResources;
        private List<ChangeIconSearchFilter.Entry<Object>> items = Collections.emptyList();

        SearchGridAdapter(Context context, int textColor) {
            this.context = context;
            this.textColor = textColor;
        }

        void update(String packPkg, Resources packResources,
                List<ChangeIconSearchFilter.Entry<Object>> items) {
            if (!this.packPkg.equals(packPkg)) {
                drawableCache.evictAll();
            }
            this.packPkg = packPkg == null ? "" : packPkg;
            this.packResources = packResources;
            this.items = new ArrayList<>(items);
            notifyDataSetChanged();
        }

        void clear() {
            this.items = Collections.emptyList();
            notifyDataSetChanged();
        }

        Drawable loadDrawableSync(String drawableName) {
            if (packResources == null || TextUtils.isEmpty(drawableName)) return null;
            String key = packPkg + "/" + drawableName;
            Drawable cached = drawableCache.get(key);
            if (cached != null) return cached;
            try {
                int id = packResources.getIdentifier(drawableName, "drawable", packPkg);
                if (id > 0) {
                    Drawable d = packResources.getDrawable(id, null);
                    if (d != null) {
                        drawableCache.put(key, d);
                        return d;
                    }
                }
            } catch (Throwable ignored) {}
            return null;
        }

        @Override public int getCount() { return items.size(); }
        @Override public ChangeIconSearchFilter.Entry<Object> getItem(int position) {
            return position >= 0 && position < items.size() ? items.get(position) : null;
        }
        @Override public long getItemId(int position) { return position; }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            LinearLayout tile;
            ImageView iconView;
            TextView labelView;
            float density = context.getResources().getDisplayMetrics().density;
            if (convertView instanceof LinearLayout existing && existing.getChildCount() >= 2) {
                tile = existing;
                iconView = (ImageView) existing.getChildAt(0);
                labelView = (TextView) existing.getChildAt(1);
            } else {
                tile = new LinearLayout(context);
                tile.setOrientation(LinearLayout.VERTICAL);
                tile.setGravity(Gravity.CENTER_HORIZONTAL);
                int pad = Math.round(6 * density);
                tile.setPadding(pad, pad, pad, pad);

                iconView = new ImageView(context);
                iconView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                int iconPx = Math.round(54 * density);
                tile.addView(iconView, new LinearLayout.LayoutParams(iconPx, iconPx));

                labelView = new TextView(context);
                labelView.setSingleLine(true);
                labelView.setEllipsize(TextUtils.TruncateAt.END);
                labelView.setGravity(Gravity.CENTER);
                labelView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10f);
                labelView.setTextColor(textColor);
                labelView.setAlpha(0.75f);
                LinearLayout.LayoutParams labelLp = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                labelLp.topMargin = Math.round(4 * density);
                tile.addView(labelView, labelLp);
            }

            ChangeIconSearchFilter.Entry<Object> entry = items.get(position);
            String drawableName = entry.drawableName();
            String cacheKey = packPkg + "/" + drawableName;
            labelView.setText(drawableName);
            iconView.setTag(cacheKey);

            Drawable cached = drawableCache.get(cacheKey);
            if (cached != null) {
                iconView.setImageDrawable(cached);
            } else {
                iconView.setImageDrawable(null);
                final Resources res = packResources;
                final String pkg = packPkg;
                DECODE_EXECUTOR.execute(() -> {
                    if (res == null) return;
                    Drawable loaded = null;
                    try {
                        int id = res.getIdentifier(drawableName, "drawable", pkg);
                        if (id > 0) {
                            loaded = res.getDrawable(id, null);
                        }
                    } catch (Throwable ignored) {}
                    if (loaded != null) {
                        drawableCache.put(cacheKey, loaded);
                        final Drawable finalDrawable = loaded;
                        MAIN_HANDLER.post(() -> {
                            if (cacheKey.equals(iconView.getTag())) {
                                iconView.setImageDrawable(finalDrawable);
                            }
                        });
                    }
                });
            }
            return tile;
        }
    }

    private static Map<String, List<String>> getOrBuildAppFilterAliases(
            Context context, String packPkg) {
        Map<String, List<String>> cached = APPFILTER_CACHE.get(packPkg);
        if (cached != null) return cached;

        Map<String, Set<String>> collector = new HashMap<>();
        Map<String, String> labels = getInstalledAppLabels(context);
        try {
            Resources res = context.getPackageManager().getResourcesForApplication(packPkg);
            int xmlId = res.getIdentifier("appfilter", "xml", packPkg);
            if (xmlId > 0) {
                try (XmlResourceParser parser = res.getXml(xmlId)) {
                    parseAppFilter(parser, labels, collector);
                }
            } else {
                try (InputStream stream = res.getAssets().open("appfilter.xml")) {
                    XmlPullParserFactory factory = XmlPullParserFactory.newInstance();
                    XmlPullParser parser = factory.newPullParser();
                    parser.setInput(stream, "UTF-8");
                    parseAppFilter(parser, labels, collector);
                } catch (Throwable ignored) {
                    // Some icon packs only ship res/values/icon_pack arrays without appfilter.xml.
                }
            }
        } catch (Throwable ignored) {}

        Map<String, List<String>> frozen = new HashMap<>(collector.size());
        for (Map.Entry<String, Set<String>> e : collector.entrySet()) {
            frozen.put(e.getKey(), new ArrayList<>(e.getValue()));
        }
        APPFILTER_CACHE.put(packPkg, frozen);
        return frozen;
    }

    private static void parseAppFilter(
            XmlPullParser parser,
            Map<String, String> appLabels,
            Map<String, Set<String>> out) throws Exception {
        int event = parser.getEventType();
        while (event != XmlPullParser.END_DOCUMENT) {
            if (event == XmlPullParser.START_TAG && "item".equals(parser.getName())) {
                String component = parser.getAttributeValue(null, "component");
                String drawable = parser.getAttributeValue(null, "drawable");
                if (!TextUtils.isEmpty(component) && !TextUtils.isEmpty(drawable)
                        && component.startsWith("ComponentInfo{") && component.endsWith("}")) {
                    String inner = component.substring(14, component.length() - 1);
                    ComponentName cn = inner.contains("/")
                            ? ComponentName.unflattenFromString(inner)
                            : new ComponentName(inner, "");
                    if (cn != null && !TextUtils.isEmpty(cn.getPackageName())) {
                        String pkg = cn.getPackageName();
                        String key = drawable.toLowerCase(Locale.ROOT);
                        Set<String> aliases = out.computeIfAbsent(key, k -> new LinkedHashSet<>());
                        aliases.add(pkg);
                        String label = appLabels.get(pkg);
                        if (!TextUtils.isEmpty(label)) {
                            aliases.add(label);
                        }
                    }
                }
            }
            event = parser.next();
        }
    }

    private static Map<String, String> getInstalledAppLabels(Context context) {
        Map<String, String> current = installedAppLabels;
        if (current != null) return current;
        Map<String, String> map = new HashMap<>();
        try {
            PackageManager pm = context.getPackageManager();
            for (ApplicationInfo info : pm.getInstalledApplications(0)) {
                if (info == null || TextUtils.isEmpty(info.packageName)) continue;
                CharSequence label = info.loadLabel(pm);
                if (label != null) {
                    map.put(info.packageName, label.toString());
                }
            }
        } catch (Throwable ignored) {}
        installedAppLabels = map;
        return map;
    }
}
