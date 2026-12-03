package com.yu4032.olaunchermod;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IconReplacementScreens.kt */
/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/yu4032/olaunchermod/LauncherAppItem;", "", "packageName", "", "label", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPackageName", "()Ljava/lang/String;", "getLabel", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "OLauncherMod_debug"}, k = 1, mv = {2, 2, RootBridge.$stable}, xi = 48)
final /* data */ class LauncherAppItem {
    private final String label;
    private final String packageName;

    public static /* synthetic */ LauncherAppItem copy$default(LauncherAppItem launcherAppItem, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = launcherAppItem.packageName;
        }
        if ((i & 2) != 0) {
            str2 = launcherAppItem.label;
        }
        return launcherAppItem.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public final LauncherAppItem copy(String packageName, String label) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(label, "label");
        return new LauncherAppItem(packageName, label);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LauncherAppItem)) {
            return false;
        }
        LauncherAppItem launcherAppItem = (LauncherAppItem) other;
        return Intrinsics.areEqual(this.packageName, launcherAppItem.packageName) && Intrinsics.areEqual(this.label, launcherAppItem.label);
    }

    public int hashCode() {
        return (this.packageName.hashCode() * 31) + this.label.hashCode();
    }

    public String toString() {
        return "LauncherAppItem(packageName=" + this.packageName + ", label=" + this.label + ")";
    }

    public LauncherAppItem(String packageName, String label) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(label, "label");
        this.packageName = packageName;
        this.label = label;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getLabel() {
        return this.label;
    }
}
