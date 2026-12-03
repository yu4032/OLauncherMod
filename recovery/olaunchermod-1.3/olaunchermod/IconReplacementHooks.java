package com.yu4032.olaunchermod;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.LauncherActivityInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import io.github.libxposed.api.XposedInterface;
import io.github.libxposed.api.XposedModule;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
final class IconReplacementHooks {
    private static final String LEGACY_ADB_CONF = "/data/adb/iconfix.conf";
    private static final String TAG = "OLauncherMod";
    private volatile boolean configLoaded;
    private volatile ModuleConfigStore configStore;
    private volatile IconReplacementConfig config = IconReplacementConfig.EMPTY;
    private final Map<String, Drawable> cache = new HashMap();

    IconReplacementHooks(ModuleConfigStore store) {
        this.configStore = ModuleConfigStore.defaults();
        if (store != null) {
            this.configStore = store;
        }
    }

    static void install(XposedModule module, ClassLoader loader, ModuleConfigStore store) {
        IconReplacementHooks instance = new IconReplacementHooks(store);
        instance.refresh();
        instance.hookLauncherIcons(module, loader);
    }

    private void refresh() {
        if (this.configLoaded) {
            return;
        }
        synchronized (this) {
            if (this.configLoaded) {
                return;
            }
            boolean allTiersReady = true;
            String loadedRaw = null;
            File loadedFile = null;
            for (File dir : this.configStore.searchDirs()) {
                File confFile = new File(dir, IconReplacementConfig.RELATIVE_CONF);
                try {
                    BufferedReader reader = new BufferedReader(new FileReader(confFile));
                    try {
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            String line = reader.readLine();
                            if (line == null) {
                                break;
                            } else {
                                sb.append(line).append('\n');
                            }
                        }
                        loadedRaw = sb.toString();
                        loadedFile = confFile;
                        reader.close();
                        break;
                    } catch (Throwable th) {
                        try {
                            reader.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (FileNotFoundException e) {
                    if (!ModuleConfigStore.isDirectoryAccessible(dir)) {
                        allTiersReady = false;
                    }
                } catch (IOException error) {
                    allTiersReady = false;
                    Log.w(TAG, "iconfix config read failed: " + error);
                }
            }
            if (loadedRaw == null) {
                File legacy = new File(LEGACY_ADB_CONF);
                if (legacy.isFile() && legacy.canRead()) {
                    try {
                        BufferedReader reader2 = new BufferedReader(new FileReader(legacy));
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            while (true) {
                                String line2 = reader2.readLine();
                                if (line2 == null) {
                                    break;
                                } else {
                                    sb2.append(line2).append('\n');
                                }
                            }
                            loadedRaw = sb2.toString();
                            loadedFile = legacy;
                            reader2.close();
                        } catch (Throwable th3) {
                            try {
                                reader2.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    } catch (IOException e2) {
                    }
                }
            }
            if (loadedRaw != null) {
                this.config = IconReplacementConfig.parse(loadedRaw);
                if (this.configStore.primaryDir() != null && loadedFile != null && !loadedFile.getAbsolutePath().startsWith(this.configStore.primaryDir().getAbsolutePath())) {
                    mirrorToPrimary(loadedRaw);
                }
                this.configLoaded = true;
                Log.i(TAG, "loaded " + this.config.entries().size() + " icon replacements from " + loadedFile);
            } else if (allTiersReady) {
                this.configLoaded = true;
            }
        }
    }

    private void mirrorToPrimary(String raw) {
        File primary = this.configStore.primaryDir();
        if (primary == null) {
            return;
        }
        try {
            File target = new File(primary, IconReplacementConfig.RELATIVE_CONF);
            if (target.isFile()) {
                return;
            }
            File parent = target.getParentFile();
            if (parent == null || parent.isDirectory() || parent.mkdirs()) {
                File temp = File.createTempFile(".iconfix.", ".tmp", parent);
                FileOutputStream out = new FileOutputStream(temp);
                try {
                    out.write(raw.getBytes(StandardCharsets.UTF_8));
                    out.getFD().sync();
                    out.close();
                    if (!temp.renameTo(target)) {
                        temp.delete();
                    }
                } catch (Throwable th) {
                    try {
                        out.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (IOException | SecurityException e) {
        }
    }

    private Context resolveSystemContext(ClassLoader loader) {
        Class<?> app = Class.forName("com.android.common.LauncherApplication", false, loader);
        Object q = HookSymbols.field(app, "q", Context.class, true, false).get(null);
        if (q instanceof Context) {
            return (Context) q;
        }
        try {
            Class<?> at = Class.forName("android.app.ActivityThread");
            Object ctx = at.getMethod("currentApplication", new Class[0]).invoke(null, new Object[0]);
            if (ctx instanceof Context) {
                return (Context) ctx;
            }
            Object thread = at.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
            if (thread != null) {
                Object sysCtx = at.getMethod("getSystemContext", new Class[0]).invoke(thread, new Object[0]);
                if (sysCtx instanceof Context) {
                    return (Context) sysCtx;
                }
            }
            return null;
        } catch (Throwable th) {
        }
    }

    private Drawable freshIcon(String pkg, ClassLoader loader) {
        Drawable base;
        refresh();
        String target = this.config.targetFor(pkg);
        if (target == null) {
            return null;
        }
        synchronized (this.cache) {
            base = this.cache.get(target);
        }
        if (base == null && (base = loadTargetDrawable(pkg, target, loader)) != null) {
            synchronized (this.cache) {
                this.cache.put(target, base);
            }
        }
        if (base == null) {
            return null;
        }
        try {
            Drawable.ConstantState cs = base.getConstantState();
            return cs != null ? cs.newDrawable() : base;
        } catch (Throwable th) {
            return base;
        }
    }

    private Drawable loadTargetDrawable(String pkg, String target, ClassLoader loader) {
        Context ctx;
        if (target.startsWith("pkg:")) {
            String srcPkg = target.substring(4).trim();
            if (srcPkg.isEmpty() || srcPkg.equals(pkg) || (ctx = resolveSystemContext(loader)) == null) {
                return null;
            }
            try {
                return ctx.getPackageManager().getApplicationIcon(srcPkg);
            } catch (Throwable error) {
                Log.w(TAG, "borrow icon failed (" + srcPkg + "): " + error);
                return null;
            }
        }
        File file = IconReplacementConfig.resolveImageFile(target, this.configStore.searchDirs());
        if (file == null) {
            return null;
        }
        try {
            Bitmap bm = BitmapFactory.decodeFile(file.getAbsolutePath());
            if (bm == null) {
                return null;
            }
            BitmapDrawable bd = new BitmapDrawable(Resources.getSystem(), bm);
            if (hasTransparentCorners(bm)) {
                return bd;
            }
            return new AdaptiveIconDrawable(bd, new ColorDrawable(0));
        } catch (Throwable error2) {
            Log.w(TAG, "decode icon failed (" + file + "): " + error2);
            return null;
        }
    }

    private static boolean hasTransparentCorners(Bitmap bm) {
        try {
            int w = bm.getWidth();
            int h = bm.getHeight();
            int m = Math.max(1, Math.min(w, h) / 40);
            int[] px = {bm.getPixel(m, m), bm.getPixel((w - 1) - m, m), bm.getPixel(m, (h - 1) - m), bm.getPixel((w - 1) - m, (h - 1) - m)};
            for (int p : px) {
                if ((p >>> 24) > 32) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            return false;
        }
    }

    private void hookLauncherIcons(XposedModule module, final ClassLoader loader) {
        try {
            Method loadIcon = HookSymbols.method(PackageItemInfo.class, "loadIcon", Drawable.class, false, false, PackageManager.class);
            module.hook(loadIcon).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.IconReplacementHooks$$ExternalSyntheticLambda0
                public final Object intercept(XposedInterface.Chain chain) {
                    return this.f$0.lambda$hookLauncherIcons$0(loader, chain);
                }
            });
        } catch (Throwable error) {
            module.log(5, TAG, "icon replacement PackageItemInfo#loadIcon failed: " + error);
        }
        try {
            Method getIcon = HookSymbols.method(LauncherActivityInfo.class, "getIcon", Drawable.class, false, false, Integer.TYPE);
            module.hook(getIcon).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.IconReplacementHooks$$ExternalSyntheticLambda1
                public final Object intercept(XposedInterface.Chain chain) {
                    return this.f$0.lambda$hookLauncherIcons$1(loader, chain);
                }
            });
            Method getBadged = HookSymbols.method(LauncherActivityInfo.class, "getBadgedIcon", Drawable.class, false, false, Integer.TYPE);
            module.hook(getBadged).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.IconReplacementHooks$$ExternalSyntheticLambda2
                public final Object intercept(XposedInterface.Chain chain) {
                    return this.f$0.lambda$hookLauncherIcons$2(loader, chain);
                }
            });
        } catch (Throwable error2) {
            module.log(5, TAG, "icon replacement LauncherActivityInfo failed: " + error2);
        }
        try {
            Class<?> apm = Class.forName("android.app.ApplicationPackageManager", false, loader);
            Method getDrawable = HookSymbols.method(apm, "getDrawable", Drawable.class, false, false, String.class, Integer.TYPE, ApplicationInfo.class);
            module.hook(getDrawable).intercept(new XposedInterface.Hooker() { // from class: com.yu4032.olaunchermod.IconReplacementHooks$$ExternalSyntheticLambda3
                public final Object intercept(XposedInterface.Chain chain) {
                    return this.f$0.lambda$hookLauncherIcons$3(loader, chain);
                }
            });
        } catch (Throwable error3) {
            module.log(5, TAG, "icon replacement ApplicationPackageManager#getDrawable failed: " + error3);
        }
        module.log(4, TAG, "icon replacement hooks installed (loaded=" + this.config.entries().size() + ")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$hookLauncherIcons$0(ClassLoader loader, XposedInterface.Chain chain) throws Throwable {
        Object result = chain.proceed();
        Object self = chain.getThisObject();
        if (!(self instanceof PackageItemInfo)) {
            return result;
        }
        PackageItemInfo info = (PackageItemInfo) self;
        Drawable replacement = freshIcon(info.packageName, loader);
        return replacement != null ? replacement : result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$hookLauncherIcons$1(ClassLoader loader, XposedInterface.Chain chain) throws Throwable {
        Drawable replacement;
        Object result = chain.proceed();
        Object self = chain.getThisObject();
        if (!(self instanceof LauncherActivityInfo)) {
            return result;
        }
        LauncherActivityInfo info = (LauncherActivityInfo) self;
        ApplicationInfo ai = info.getApplicationInfo();
        if (ai != null && (replacement = freshIcon(ai.packageName, loader)) != null) {
            return replacement;
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$hookLauncherIcons$2(ClassLoader loader, XposedInterface.Chain chain) throws Throwable {
        Drawable replacement;
        Object result = chain.proceed();
        Object self = chain.getThisObject();
        if (!(self instanceof LauncherActivityInfo)) {
            return result;
        }
        LauncherActivityInfo info = (LauncherActivityInfo) self;
        ApplicationInfo ai = info.getApplicationInfo();
        if (ai != null && (replacement = freshIcon(ai.packageName, loader)) != null) {
            return replacement;
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$hookLauncherIcons$3(ClassLoader loader, XposedInterface.Chain chain) throws Throwable {
        Object arg0 = chain.getArgs().get(0);
        if (arg0 instanceof String) {
            String pkg = (String) arg0;
            Drawable replacement = freshIcon(pkg, loader);
            if (replacement != null) {
                return replacement;
            }
        }
        return chain.proceed();
    }
}
