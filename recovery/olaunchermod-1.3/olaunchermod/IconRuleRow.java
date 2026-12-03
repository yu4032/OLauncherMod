package com.yu4032.olaunchermod;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IconReplacementScreens.kt */
/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/yu4032/olaunchermod/IconRuleRow;", "", "targetPkg", "", "targetLabel", "spec", "desc", "preview", "Landroid/graphics/drawable/Drawable;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V", "getTargetPkg", "()Ljava/lang/String;", "getTargetLabel", "getSpec", "getDesc", "getPreview", "()Landroid/graphics/drawable/Drawable;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "OLauncherMod_debug"}, k = 1, mv = {2, 2, RootBridge.$stable}, xi = 48)
final /* data */ class IconRuleRow {
    private final String desc;
    private final Drawable preview;
    private final String spec;
    private final String targetLabel;
    private final String targetPkg;

    public static /* synthetic */ IconRuleRow copy$default(IconRuleRow iconRuleRow, String str, String str2, String str3, String str4, Drawable drawable, int i, Object obj) {
        if ((i & 1) != 0) {
            str = iconRuleRow.targetPkg;
        }
        if ((i & 2) != 0) {
            str2 = iconRuleRow.targetLabel;
        }
        if ((i & 4) != 0) {
            str3 = iconRuleRow.spec;
        }
        if ((i & 8) != 0) {
            str4 = iconRuleRow.desc;
        }
        if ((i & 16) != 0) {
            drawable = iconRuleRow.preview;
        }
        Drawable drawable2 = drawable;
        String str5 = str3;
        return iconRuleRow.copy(str, str2, str5, str4, drawable2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTargetPkg() {
        return this.targetPkg;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTargetLabel() {
        return this.targetLabel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSpec() {
        return this.spec;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Drawable getPreview() {
        return this.preview;
    }

    public final IconRuleRow copy(String targetPkg, String targetLabel, String spec, String desc, Drawable preview) {
        Intrinsics.checkNotNullParameter(targetPkg, "targetPkg");
        Intrinsics.checkNotNullParameter(targetLabel, "targetLabel");
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(desc, "desc");
        return new IconRuleRow(targetPkg, targetLabel, spec, desc, preview);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IconRuleRow)) {
            return false;
        }
        IconRuleRow iconRuleRow = (IconRuleRow) other;
        return Intrinsics.areEqual(this.targetPkg, iconRuleRow.targetPkg) && Intrinsics.areEqual(this.targetLabel, iconRuleRow.targetLabel) && Intrinsics.areEqual(this.spec, iconRuleRow.spec) && Intrinsics.areEqual(this.desc, iconRuleRow.desc) && Intrinsics.areEqual(this.preview, iconRuleRow.preview);
    }

    public int hashCode() {
        return (((((((this.targetPkg.hashCode() * 31) + this.targetLabel.hashCode()) * 31) + this.spec.hashCode()) * 31) + this.desc.hashCode()) * 31) + (this.preview == null ? 0 : this.preview.hashCode());
    }

    public String toString() {
        return "IconRuleRow(targetPkg=" + this.targetPkg + ", targetLabel=" + this.targetLabel + ", spec=" + this.spec + ", desc=" + this.desc + ", preview=" + this.preview + ")";
    }

    public IconRuleRow(String targetPkg, String targetLabel, String spec, String desc, Drawable preview) {
        Intrinsics.checkNotNullParameter(targetPkg, "targetPkg");
        Intrinsics.checkNotNullParameter(targetLabel, "targetLabel");
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.targetPkg = targetPkg;
        this.targetLabel = targetLabel;
        this.spec = spec;
        this.desc = desc;
        this.preview = preview;
    }

    public final String getTargetPkg() {
        return this.targetPkg;
    }

    public final String getTargetLabel() {
        return this.targetLabel;
    }

    public final String getSpec() {
        return this.spec;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final Drawable getPreview() {
        return this.preview;
    }
}
