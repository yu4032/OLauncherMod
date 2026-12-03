package com.yu4032.olaunchermod;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IndicatorActivityPicker.kt */
/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/yu4032/olaunchermod/ActivityChoice;", "", "app", "", "label", "component", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApp", "()Ljava/lang/String;", "getLabel", "getComponent", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "OLauncherMod_debug"}, k = 1, mv = {2, 2, RootBridge.$stable}, xi = 48)
final /* data */ class ActivityChoice {
    private final String app;
    private final String component;
    private final String label;

    public static /* synthetic */ ActivityChoice copy$default(ActivityChoice activityChoice, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = activityChoice.app;
        }
        if ((i & 2) != 0) {
            str2 = activityChoice.label;
        }
        if ((i & 4) != 0) {
            str3 = activityChoice.component;
        }
        return activityChoice.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getApp() {
        return this.app;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getComponent() {
        return this.component;
    }

    public final ActivityChoice copy(String app, String label, String component) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(component, "component");
        return new ActivityChoice(app, label, component);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityChoice)) {
            return false;
        }
        ActivityChoice activityChoice = (ActivityChoice) other;
        return Intrinsics.areEqual(this.app, activityChoice.app) && Intrinsics.areEqual(this.label, activityChoice.label) && Intrinsics.areEqual(this.component, activityChoice.component);
    }

    public int hashCode() {
        return (((this.app.hashCode() * 31) + this.label.hashCode()) * 31) + this.component.hashCode();
    }

    public String toString() {
        return "ActivityChoice(app=" + this.app + ", label=" + this.label + ", component=" + this.component + ")";
    }

    public ActivityChoice(String app, String label, String component) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(component, "component");
        this.app = app;
        this.label = label;
        this.component = component;
    }

    public final String getApp() {
        return this.app;
    }

    public final String getComponent() {
        return this.component;
    }

    public final String getLabel() {
        return this.label;
    }
}
