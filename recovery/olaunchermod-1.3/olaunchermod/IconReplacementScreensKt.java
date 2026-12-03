package com.yu4032.olaunchermod;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.compose.ui.window.DialogProperties;
import java.io.File;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: IconReplacementScreens.kt */
/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010\u0004\u001a!\u0010\u0005\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\n\u001aO\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u0015H\u0003¢\u0006\u0002\u0010\u0016\u001a,\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0082@¢\u0006\u0002\u0010\u001e\u001a\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00182\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\rH\u0002¨\u0006!²\u0006\u0012\u0010\u001c\u001a\n \"*\u0004\u0018\u00010\u001d0\u001dX\u008a\u008e\u0002²\u0006\u0010\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\f\u0010(\u001a\u0004\u0018\u00010\rX\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\rX\u008a\u008e\u0002²\u0006\u0012\u0010,\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u0018X\u008a\u008e\u0002"}, d2 = {"IconReplacementPage", "", "onBack", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DrawableIcon", "drawable", "Landroid/graphics/drawable/Drawable;", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroid/graphics/drawable/Drawable;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "AppPickerDialog", "title", "", "showIcons", "", "excludePkg", "pm", "Landroid/content/pm/PackageManager;", "onDismiss", "onSelect", "Lkotlin/Function1;", "(Ljava/lang/String;ZLjava/lang/String;Landroid/content/pm/PackageManager;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "buildRuleRows", "", "Lcom/yu4032/olaunchermod/IconRuleRow;", "cacheDir", "Ljava/io/File;", "config", "Lcom/yu4032/olaunchermod/IconReplacementConfig;", "(Landroid/content/pm/PackageManager;Ljava/io/File;Lcom/yu4032/olaunchermod/IconReplacementConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryLauncherApps", "Lcom/yu4032/olaunchermod/LauncherAppItem;", "OLauncherMod_debug", "kotlin.jvm.PlatformType", "rows", "loaded", "busy", "status", "pickingTarget", "pendingTargetPkg", "showSourceDialog", "pickingBorrowSource", "query", "apps"}, k = 2, mv = {2, 2, RootBridge.$stable}, xi = 48)
public final class IconReplacementScreensKt {

    /* JADX INFO: renamed from: com.yu4032.olaunchermod.IconReplacementScreensKt$buildRuleRows$1, reason: invalid class name */
    /* JADX INFO: compiled from: IconReplacementScreens.kt */
    @Metadata(k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
    @DebugMetadata(c = "com.yu4032.olaunchermod.IconReplacementScreensKt", f = "IconReplacementScreens.kt", i = {RootBridge.$stable, RootBridge.$stable, RootBridge.$stable, RootBridge.$stable, RootBridge.$stable, RootBridge.$stable, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {390, 396, 402}, m = "buildRuleRows", n = {"pm", "cacheDir", "config", "out", "targetPkg", "spec", "pm", "cacheDir", "config", "out", "targetPkg", "spec", "label", "srcPkg", "pm", "cacheDir", "config", "out", "targetPkg", "spec", "label", "dst"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IconReplacementScreensKt.buildRuleRows(null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppPickerDialog$lambda$11(String str, boolean z, String str2, PackageManager packageManager, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        AppPickerDialog(str, z, str2, packageManager, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawableIcon$lambda$2(Drawable drawable, Modifier modifier, int i, int i2, Composer composer, int i3) {
        DrawableIcon(drawable, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconReplacementPage$lambda$38(Function0 function0, int i, Composer composer, int i2) {
        IconReplacementPage(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r13v1 ??
	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void IconReplacementPage(final kotlin.jvm.functions.Function0<kotlin.Unit> r41, androidx.compose.runtime.Composer r42, final int r43) {
        /*
            Method dump skipped, instruction units count: 1515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yu4032.olaunchermod.IconReplacementScreensKt.IconReplacementPage(kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IconReplacementConfig IconReplacementPage$lambda$1(MutableState<IconReplacementConfig> mutableState) {
        return (IconReplacementConfig) ((State) mutableState).getValue();
    }

    private static final List<IconRuleRow> IconReplacementPage$lambda$4(MutableState<List<IconRuleRow>> mutableState) {
        return (List) ((State) mutableState).getValue();
    }

    private static final boolean IconReplacementPage$lambda$7(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void IconReplacementPage$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean IconReplacementPage$lambda$10(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IconReplacementPage$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String IconReplacementPage$lambda$13(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final boolean IconReplacementPage$lambda$16(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void IconReplacementPage$lambda$17(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState IconReplacementPage$lambda$18$0() {
        return SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    private static final String IconReplacementPage$lambda$19(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final boolean IconReplacementPage$lambda$22(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void IconReplacementPage$lambda$23(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean IconReplacementPage$lambda$25(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void IconReplacementPage$lambda$26(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x009a  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:23:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x00df  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object IconReplacementPage$reloadConfig(PackageManager pm, Context context, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<IconReplacementConfig> mutableState3, MutableState<List<IconRuleRow>> mutableState4, Continuation<? super Unit> continuation) {
        IconReplacementScreensKt$IconReplacementPage$reloadConfig$1 iconReplacementScreensKt$IconReplacementPage$reloadConfig$1;
        Object iconFix;
        IconReplacementConfig loadedCfg;
        Object objBuildRuleRows;
        MutableState<List<IconRuleRow>> mutableState5;
        if (continuation instanceof IconReplacementScreensKt$IconReplacementPage$reloadConfig$1) {
            iconReplacementScreensKt$IconReplacementPage$reloadConfig$1 = (IconReplacementScreensKt$IconReplacementPage$reloadConfig$1) continuation;
            if ((iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.label & Integer.MIN_VALUE) != 0) {
                iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.label -= Integer.MIN_VALUE;
            } else {
                iconReplacementScreensKt$IconReplacementPage$reloadConfig$1 = new IconReplacementScreensKt$IconReplacementPage$reloadConfig$1(continuation);
            }
        } else {
            iconReplacementScreensKt$IconReplacementPage$reloadConfig$1 = new IconReplacementScreensKt$IconReplacementPage$reloadConfig$1(continuation);
        }
        Object $result = iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.label) {
            case RootBridge.$stable /* 0 */:
                ResultKt.throwOnFailure($result);
                RootBridge rootBridge = RootBridge.INSTANCE;
                iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$0 = pm;
                iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$1 = context;
                iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$2 = mutableState;
                iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$3 = mutableState2;
                iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$4 = mutableState3;
                iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$5 = mutableState4;
                iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.label = 1;
                iconFix = rootBridge.readIconFix(iconReplacementScreensKt$IconReplacementPage$reloadConfig$1);
                if (iconFix == coroutine_suspended) {
                    return coroutine_suspended;
                }
                loadedCfg = (IconReplacementConfig) iconFix;
                if (loadedCfg == null) {
                    mutableState3.setValue(loadedCfg);
                    Intrinsics.checkNotNull(pm);
                    File cacheDir = context.getCacheDir();
                    Intrinsics.checkNotNullExpressionValue(cacheDir, "getCacheDir(...)");
                    iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$0 = SpillingKt.nullOutSpilledVariable(pm);
                    iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$1 = SpillingKt.nullOutSpilledVariable(context);
                    iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$2 = mutableState;
                    iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$3 = mutableState2;
                    iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$4 = SpillingKt.nullOutSpilledVariable(mutableState3);
                    iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$5 = SpillingKt.nullOutSpilledVariable(mutableState4);
                    iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$6 = loadedCfg;
                    iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$7 = mutableState4;
                    iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.label = 2;
                    objBuildRuleRows = buildRuleRows(pm, cacheDir, loadedCfg, iconReplacementScreensKt$IconReplacementPage$reloadConfig$1);
                    if (objBuildRuleRows == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutableState5 = mutableState4;
                    mutableState5.setValue((List) objBuildRuleRows);
                    IconReplacementPage$lambda$8(mutableState2, true);
                    mutableState.setValue("已配置 " + loadedCfg.entries().size() + " 个应用图标替换。");
                    return Unit.INSTANCE;
                }
                mutableState.setValue("读取失败，请先在 KernelSU 中授予 Root 权限。");
                IconReplacementPage$lambda$8(mutableState2, false);
                return Unit.INSTANCE;
            case 1:
                mutableState4 = (MutableState) iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$5;
                mutableState3 = (MutableState) iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$4;
                mutableState2 = (MutableState) iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$3;
                mutableState = (MutableState) iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$2;
                context = (Context) iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$1;
                pm = (PackageManager) iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$0;
                ResultKt.throwOnFailure($result);
                iconFix = $result;
                loadedCfg = (IconReplacementConfig) iconFix;
                if (loadedCfg == null) {
                    mutableState3.setValue(loadedCfg);
                    Intrinsics.checkNotNull(pm);
                    File cacheDir2 = context.getCacheDir();
                    Intrinsics.checkNotNullExpressionValue(cacheDir2, "getCacheDir(...)");
                    iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$0 = SpillingKt.nullOutSpilledVariable(pm);
                    iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$1 = SpillingKt.nullOutSpilledVariable(context);
                    iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$2 = mutableState;
                    iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$3 = mutableState2;
                    iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$4 = SpillingKt.nullOutSpilledVariable(mutableState3);
                    iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$5 = SpillingKt.nullOutSpilledVariable(mutableState4);
                    iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$6 = loadedCfg;
                    iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$7 = mutableState4;
                    iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.label = 2;
                    objBuildRuleRows = buildRuleRows(pm, cacheDir2, loadedCfg, iconReplacementScreensKt$IconReplacementPage$reloadConfig$1);
                    if (objBuildRuleRows == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutableState5 = mutableState4;
                    mutableState5.setValue((List) objBuildRuleRows);
                    IconReplacementPage$lambda$8(mutableState2, true);
                    mutableState.setValue("已配置 " + loadedCfg.entries().size() + " 个应用图标替换。");
                    return Unit.INSTANCE;
                }
                mutableState.setValue("读取失败，请先在 KernelSU 中授予 Root 权限。");
                IconReplacementPage$lambda$8(mutableState2, false);
                return Unit.INSTANCE;
            case 2:
                mutableState5 = (MutableState) iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$7;
                loadedCfg = (IconReplacementConfig) iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$6;
                mutableState2 = (MutableState) iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$3;
                mutableState = (MutableState) iconReplacementScreensKt$IconReplacementPage$reloadConfig$1.L$2;
                ResultKt.throwOnFailure($result);
                objBuildRuleRows = $result;
                mutableState5.setValue((List) objBuildRuleRows);
                IconReplacementPage$lambda$8(mutableState2, true);
                mutableState.setValue("已配置 " + loadedCfg.entries().size() + " 个应用图标替换。");
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconReplacementPage$lambda$28$0(CoroutineScope $scope, MutableState $pendingTargetPkg$delegate, MutableState $busy$delegate, Context $context, MutableState $config$delegate, PackageManager $pm, MutableState $status$delegate, MutableState $loaded$delegate, MutableState $rows$delegate, Uri uri) {
        String target = IconReplacementPage$lambda$19($pendingTargetPkg$delegate);
        $pendingTargetPkg$delegate.setValue(null);
        if (uri == null || target == null) {
            return Unit.INSTANCE;
        }
        IconReplacementPage$lambda$11($busy$delegate, true);
        BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new IconReplacementScreensKt$IconReplacementPage$pickImageLauncher$1$1$1(target, $context, uri, $config$delegate, $pm, $status$delegate, $loaded$delegate, $rows$delegate, $busy$delegate, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconReplacementPage$lambda$29(Function0 $onBack, final MutableState $status$delegate, final MutableState $loaded$delegate, final MutableState $busy$delegate, final MutableState $pickingTarget$delegate, final CoroutineScope $scope, final PackageManager $pm, final Context $context, final MutableState $config$delegate, final MutableState $rows$delegate, ColumnScope $this$PageFrame, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$PageFrame, "$this$PageFrame");
        ComposerKt.sourceInformation($composer, "C140@5420L47,142@5510L1399,142@5477L1432,179@6970L2333,179@6919L2384,223@9313L30:IconReplacementScreens.kt#7v8o1v");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(910855928, $changed, -1, "com.yu4032.olaunchermod.IconReplacementPage.<anonymous> (IconReplacementScreens.kt:140)");
            }
            ButtonKt.TextButton($onBack, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.getLambda$356041883$OLauncherMod_debug(), $composer, 805306368, 510);
            ComposeScreensKt.SettingsSurface("操作与状态", IconReplacementPage$lambda$13($status$delegate), ComposableLambdaKt.rememberComposableLambda(393180171, true, new Function3() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return IconReplacementScreensKt.IconReplacementPage$lambda$29$0($loaded$delegate, $busy$delegate, $pickingTarget$delegate, $scope, $pm, $context, $status$delegate, $config$delegate, $rows$delegate, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 390);
            ComposeScreensKt.SettingsSurface("已配置的替换", "修改后会自动清除桌面图标数据库并重启桌面。", ComposableLambdaKt.rememberComposableLambda(-254955596, true, new Function3() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda10
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return IconReplacementScreensKt.IconReplacementPage$lambda$29$1($loaded$delegate, $rows$delegate, $scope, $pm, $context, $busy$delegate, $config$delegate, $status$delegate, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 438);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(26)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:44:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:47:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:48:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:52:0x0243  */
    /* JADX WARN: Code duplicated, block: B:57:0x0256  */
    /* JADX WARN: Code duplicated, block: B:60:0x028e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0299  */
    /* JADX WARN: Code duplicated, block: B:64:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:68:0x030a  */
    public static final Unit IconReplacementPage$lambda$29$0(final MutableState $loaded$delegate, final MutableState $busy$delegate, final MutableState $pickingTarget$delegate, final CoroutineScope $scope, final PackageManager $pm, final Context $context, MutableState $status$delegate, final MutableState $config$delegate, final MutableState $rows$delegate, ColumnScope $this$SettingsSurface, Composer $composer, int $changed) {
        CompositionLocalMap compositionLocalMap;
        boolean z;
        boolean zChangedInstance;
        Object objRememberedValue;
        Composer composer;
        final MutableState mutableState;
        Composer composer2;
        boolean z2;
        boolean zChangedInstance2;
        Object objRememberedValue2;
        Composer composer3;
        Intrinsics.checkNotNullParameter($this$SettingsSurface, "$this$SettingsSurface");
        ComposerKt.sourceInformation($composer, "C146@5653L24,143@5524L184,149@5722L1177:IconReplacementScreens.kt#7v8o1v");
        boolean z3 = false;
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(393180171, $changed, -1, "com.yu4032.olaunchermod.IconReplacementPage.<anonymous>.<anonymous> (IconReplacementScreens.kt:143)");
            }
            if (IconReplacementPage$lambda$7($loaded$delegate) && !IconReplacementPage$lambda$10($busy$delegate)) {
                z3 = true;
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, -110973117, "CC(remember):IconReplacementScreens.kt#9igjgp");
            Object objRememberedValue3 = $composer.rememberedValue();
            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return IconReplacementScreensKt.IconReplacementPage$lambda$29$0$0$0($pickingTarget$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue3 = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.Button((Function0) objRememberedValue3, modifierFillMaxWidth$default, z3, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.getLambda$1420719099$OLauncherMod_debug(), $composer, 805306422, 504);
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier = Modifier.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontal, Alignment.Companion.getTop(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(constructor);
            } else {
                $composer.useNode();
            }
            Composer composer4 = Updater.constructor-impl($composer);
            Updater.set-impl(composer4, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer4.getInserting()) {
                compositionLocalMap = currentCompositionLocalMap;
            } else {
                compositionLocalMap = currentCompositionLocalMap;
                if (!Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(iHashCode))) {
                }
                Updater.set-impl(composer4, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i2 = (i >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i3 = ((48 >> 6) & 112) | 6;
                RowScope rowScope = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -973770541, "C153@5941L321,150@5796L505,166@6485L365,163@6319L566:IconReplacementScreens.kt#7v8o1v");
                if (IconReplacementPage$lambda$7($loaded$delegate) || IconReplacementPage$lambda$10($busy$delegate)) {
                    z = false;
                } else {
                    z = true;
                }
                Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1076970576, "CC(remember):IconReplacementScreens.kt#9igjgp");
                zChangedInstance = $composer.changedInstance($scope);
                objRememberedValue = $composer.rememberedValue();
                if (!zChangedInstance) {
                    composer = $composer;
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        mutableState = $status$delegate;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ButtonKt.OutlinedButton((Function0) objRememberedValue, modifierWeight$default, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.getLambda$1058543457$OLauncherMod_debug(), composer, 805306368, 504);
                    composer2 = composer;
                    if (IconReplacementPage$lambda$7($loaded$delegate) || IconReplacementPage$lambda$10($busy$delegate) || IconReplacementPage$lambda$1($config$delegate).isEmpty()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    Modifier modifierWeight$default2 = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart(composer2, 1076988028, "CC(remember):IconReplacementScreens.kt#9igjgp");
                    zChangedInstance2 = composer2.changedInstance($scope) | composer2.changedInstance($pm) | composer2.changedInstance($context);
                    objRememberedValue2 = composer2.rememberedValue();
                    if (!zChangedInstance2) {
                        composer3 = composer2;
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ButtonKt.OutlinedButton((Function0) objRememberedValue2, modifierWeight$default2, z2, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.m31getLambda$2019954984$OLauncherMod_debug(), composer3, 805306368, 504);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer3 = composer2;
                    }
                    objRememberedValue2 = new Function0() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda22
                        public final Object invoke() {
                            return IconReplacementScreensKt.IconReplacementPage$lambda$29$0$1$1$0($scope, $busy$delegate, $pm, $context, mutableState, $loaded$delegate, $config$delegate, $rows$delegate);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue2);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ButtonKt.OutlinedButton((Function0) objRememberedValue2, modifierWeight$default2, z2, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.m31getLambda$2019954984$OLauncherMod_debug(), composer3, 805306368, 504);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer = $composer;
                }
                mutableState = $status$delegate;
                objRememberedValue = new Function0() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda11
                    public final Object invoke() {
                        return IconReplacementScreensKt.IconReplacementPage$lambda$29$0$1$0$0($scope, $busy$delegate, mutableState);
                    }
                };
                $composer.updateRememberedValue(objRememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ButtonKt.OutlinedButton((Function0) objRememberedValue, modifierWeight$default, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.getLambda$1058543457$OLauncherMod_debug(), composer, 805306368, 504);
                composer2 = composer;
                if (IconReplacementPage$lambda$7($loaded$delegate)) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                Modifier modifierWeight$default3 = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1076988028, "CC(remember):IconReplacementScreens.kt#9igjgp");
                zChangedInstance2 = composer2.changedInstance($scope) | composer2.changedInstance($pm) | composer2.changedInstance($context);
                objRememberedValue2 = composer2.rememberedValue();
                if (!zChangedInstance2) {
                    composer3 = composer2;
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ButtonKt.OutlinedButton((Function0) objRememberedValue2, modifierWeight$default3, z2, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.m31getLambda$2019954984$OLauncherMod_debug(), composer3, 805306368, 504);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3 = composer2;
                }
                objRememberedValue2 = new Function0() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda22
                    public final Object invoke() {
                        return IconReplacementScreensKt.IconReplacementPage$lambda$29$0$1$1$0($scope, $busy$delegate, $pm, $context, mutableState, $loaded$delegate, $config$delegate, $rows$delegate);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue2);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ButtonKt.OutlinedButton((Function0) objRememberedValue2, modifierWeight$default3, z2, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.m31getLambda$2019954984$OLauncherMod_debug(), composer3, 805306368, 504);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composer4.updateRememberedValue(Integer.valueOf(iHashCode));
            composer4.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            Updater.set-impl(composer4, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i4 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i5 = ((48 >> 6) & 112) | 6;
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -973770541, "C153@5941L321,150@5796L505,166@6485L365,163@6319L566:IconReplacementScreens.kt#7v8o1v");
            if (IconReplacementPage$lambda$7($loaded$delegate)) {
                z = false;
            } else {
                z = false;
            }
            Modifier modifierWeight$default4 = RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, 1076970576, "CC(remember):IconReplacementScreens.kt#9igjgp");
            zChangedInstance = $composer.changedInstance($scope);
            objRememberedValue = $composer.rememberedValue();
            if (!zChangedInstance) {
                composer = $composer;
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    mutableState = $status$delegate;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ButtonKt.OutlinedButton((Function0) objRememberedValue, modifierWeight$default4, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.getLambda$1058543457$OLauncherMod_debug(), composer, 805306368, 504);
                composer2 = composer;
                if (IconReplacementPage$lambda$7($loaded$delegate)) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                Modifier modifierWeight$default5 = RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1076988028, "CC(remember):IconReplacementScreens.kt#9igjgp");
                zChangedInstance2 = composer2.changedInstance($scope) | composer2.changedInstance($pm) | composer2.changedInstance($context);
                objRememberedValue2 = composer2.rememberedValue();
                if (!zChangedInstance2) {
                    composer3 = composer2;
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ButtonKt.OutlinedButton((Function0) objRememberedValue2, modifierWeight$default5, z2, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.m31getLambda$2019954984$OLauncherMod_debug(), composer3, 805306368, 504);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3 = composer2;
                }
                objRememberedValue2 = new Function0() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda22
                    public final Object invoke() {
                        return IconReplacementScreensKt.IconReplacementPage$lambda$29$0$1$1$0($scope, $busy$delegate, $pm, $context, mutableState, $loaded$delegate, $config$delegate, $rows$delegate);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue2);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ButtonKt.OutlinedButton((Function0) objRememberedValue2, modifierWeight$default5, z2, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.m31getLambda$2019954984$OLauncherMod_debug(), composer3, 805306368, 504);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer = $composer;
            }
            mutableState = $status$delegate;
            objRememberedValue = new Function0() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda11
                public final Object invoke() {
                    return IconReplacementScreensKt.IconReplacementPage$lambda$29$0$1$0$0($scope, $busy$delegate, mutableState);
                }
            };
            $composer.updateRememberedValue(objRememberedValue);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.OutlinedButton((Function0) objRememberedValue, modifierWeight$default4, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.getLambda$1058543457$OLauncherMod_debug(), composer, 805306368, 504);
            composer2 = composer;
            if (IconReplacementPage$lambda$7($loaded$delegate)) {
                z2 = false;
            } else {
                z2 = false;
            }
            Modifier modifierWeight$default6 = RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1076988028, "CC(remember):IconReplacementScreens.kt#9igjgp");
            zChangedInstance2 = composer2.changedInstance($scope) | composer2.changedInstance($pm) | composer2.changedInstance($context);
            objRememberedValue2 = composer2.rememberedValue();
            if (!zChangedInstance2) {
                composer3 = composer2;
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ButtonKt.OutlinedButton((Function0) objRememberedValue2, modifierWeight$default6, z2, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.m31getLambda$2019954984$OLauncherMod_debug(), composer3, 805306368, 504);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer3 = composer2;
            }
            objRememberedValue2 = new Function0() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda22
                public final Object invoke() {
                    return IconReplacementScreensKt.IconReplacementPage$lambda$29$0$1$1$0($scope, $busy$delegate, $pm, $context, mutableState, $loaded$delegate, $config$delegate, $rows$delegate);
                }
            };
            composer2.updateRememberedValue(objRememberedValue2);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ButtonKt.OutlinedButton((Function0) objRememberedValue2, modifierWeight$default6, z2, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.m31getLambda$2019954984$OLauncherMod_debug(), composer3, 805306368, 504);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconReplacementPage$lambda$29$0$0$0(MutableState $pickingTarget$delegate) {
        IconReplacementPage$lambda$17($pickingTarget$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconReplacementPage$lambda$29$0$1$0$0(CoroutineScope $scope, MutableState $busy$delegate, MutableState $status$delegate) {
        IconReplacementPage$lambda$11($busy$delegate, true);
        BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new IconReplacementScreensKt$IconReplacementPage$2$1$2$1$1$1($busy$delegate, $status$delegate, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconReplacementPage$lambda$29$0$1$1$0(CoroutineScope $scope, MutableState $busy$delegate, PackageManager $pm, Context $context, MutableState $status$delegate, MutableState $loaded$delegate, MutableState $config$delegate, MutableState $rows$delegate) {
        IconReplacementPage$lambda$11($busy$delegate, true);
        BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new IconReplacementScreensKt$IconReplacementPage$2$1$2$2$1$1($pm, $context, $status$delegate, $loaded$delegate, $config$delegate, $rows$delegate, $busy$delegate, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:43:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:44:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:55:0x0465  */
    /* JADX WARN: Code duplicated, block: B:58:0x0470  */
    /* JADX WARN: Code duplicated, block: B:59:0x0473  */
    /* JADX WARN: Code duplicated, block: B:63:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:64:0x04f0  */
    public static final Unit IconReplacementPage$lambda$29$1(final MutableState $loaded$delegate, final MutableState $rows$delegate, final CoroutineScope $scope, final PackageManager $pm, final Context $context, final MutableState $busy$delegate, final MutableState $config$delegate, final MutableState $status$delegate, ColumnScope $this$SettingsSurface, Composer $composer, int $changed) {
        Function0 function0;
        Iterable iterable;
        int iHashCode;
        Function0 constructor;
        Function0 function1;
        Composer composer;
        boolean zChangedInstance;
        Object objRememberedValue;
        Composer composer2;
        Composer composer3;
        Intrinsics.checkNotNullParameter($this$SettingsSurface, "$this$SettingsSurface");
        ComposerKt.sourceInformation($composer, "C:IconReplacementScreens.kt#7v8o1v");
        int i = 1;
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-254955596, $changed, -1, "com.yu4032.olaunchermod.IconReplacementPage.<anonymous>.<anonymous> (IconReplacementScreens.kt:180)");
            }
            if (!IconReplacementPage$lambda$7($loaded$delegate)) {
                $composer.startReplaceGroup(-1879951501);
                ComposerKt.sourceInformation($composer, "181@7053L10,181@7015L59");
                TextKt.Text--4IGK_g("等待读取配置…", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 6, 0, 65534);
                $composer.endReplaceGroup();
            } else if (IconReplacementPage$lambda$4($rows$delegate).isEmpty()) {
                $composer.startReplaceGroup(-1879816217);
                ComposerKt.sourceInformation($composer, "183@7174L10,184@7238L11,183@7132L135");
                TextKt.Text--4IGK_g("还没有替换任何应用图标", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 6, 0, 65530);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1879604456);
                ComposerKt.sourceInformation($composer, "*187@7359L1836");
                Iterable iterableIconReplacementPage$lambda$4 = IconReplacementPage$lambda$4($rows$delegate);
                int i2 = 0;
                for (Object obj : iterableIconReplacementPage$lambda$4) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final IconRuleRow iconRuleRow = (IconRuleRow) obj;
                    Modifier modifier = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, i, (Object) null), 0.0f, Dp.constructor-impl(4), i, (Object) null);
                    Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                    Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12));
                    int i4 = i;
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontal, centerVertically, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
                    Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
                    int i5 = ((((438 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function0 = constructor2;
                        $composer.createNode(function0);
                    } else {
                        function0 = constructor2;
                        $composer.useNode();
                    }
                    Composer composer4 = Updater.constructor-impl($composer);
                    Updater.set-impl(composer4, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer4, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer4.getInserting()) {
                        iterable = iterableIconReplacementPage$lambda$4;
                    } else {
                        iterable = iterableIconReplacementPage$lambda$4;
                        if (!Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(iHashCode2))) {
                        }
                        Updater.set-impl(composer4, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                        int i6 = (i5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i7 = ((438 >> 6) & 112) | 6;
                        RowScope rowScope = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer, 1933719221, "C192@7645L58,193@7728L524,203@8372L760,201@8277L896:IconReplacementScreens.kt#7v8o1v");
                        DrawableIcon(iconRuleRow.getPreview(), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40)), $composer, 48, 0);
                        Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default);
                        constructor = ComposeUiNode.Companion.getConstructor();
                        int i8 = ((((0 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            function1 = constructor;
                            $composer.createNode(function1);
                        } else {
                            function1 = constructor;
                            $composer.useNode();
                        }
                        composer = Updater.constructor-impl($composer);
                        Updater.set-impl(composer, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!composer.getInserting() || !Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                            composer.updateRememberedValue(Integer.valueOf(iHashCode));
                            composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash2);
                        }
                        Updater.set-impl(composer, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                        int i9 = (i8 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        int i10 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, 2139473771, "C194@7786L133,197@8041L10,198@8117L11,196@7948L278:IconReplacementScreens.kt#7v8o1v");
                        TextKt.Text--4IGK_g(iconRuleRow.getTargetLabel(), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer, 196608, 3120, 120798);
                        TextKt.Text--4IGK_g(iconRuleRow.getTargetPkg() + " ← " + iconRuleRow.getDesc(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 3120, 55290);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        boolean z = !IconReplacementPage$lambda$10($busy$delegate);
                        ComposerKt.sourceInformationMarkerStart($composer, -1323072786, "CC(remember):IconReplacementScreens.kt#9igjgp");
                        zChangedInstance = $composer.changedInstance($scope) | $composer.changedInstance(iconRuleRow) | $composer.changedInstance($pm) | $composer.changedInstance($context);
                        objRememberedValue = $composer.rememberedValue();
                        if (zChangedInstance) {
                            composer2 = $composer;
                        } else {
                            composer2 = $composer;
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                composer3 = $composer;
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.getLambda$311765369$OLauncherMod_debug(), composer2, 805306368, 506);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            if (i2 < CollectionsKt.getLastIndex(IconReplacementPage$lambda$4($rows$delegate))) {
                                $composer.startReplaceGroup(1861628525);
                                ComposerKt.sourceInformation($composer, "218@9242L19");
                                DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, 0L, $composer, 0, 7);
                            } else {
                                $composer.startReplaceGroup(1866739784);
                            }
                            $composer.endReplaceGroup();
                            i2 = i3;
                            i = i4;
                            iterableIconReplacementPage$lambda$4 = iterable;
                        }
                        composer3 = $composer;
                        Object obj2 = new Function0() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda25
                            public final Object invoke() {
                                return IconReplacementScreensKt.IconReplacementPage$lambda$29$1$0$0$1$0($scope, $busy$delegate, iconRuleRow, $config$delegate, $pm, $context, $status$delegate, $loaded$delegate, $rows$delegate);
                            }
                        };
                        $composer.updateRememberedValue(obj2);
                        objRememberedValue = obj2;
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.getLambda$311765369$OLauncherMod_debug(), composer2, 805306368, 506);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (i2 < CollectionsKt.getLastIndex(IconReplacementPage$lambda$4($rows$delegate))) {
                            $composer.startReplaceGroup(1861628525);
                            ComposerKt.sourceInformation($composer, "218@9242L19");
                            DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, 0L, $composer, 0, 7);
                        } else {
                            $composer.startReplaceGroup(1866739784);
                        }
                        $composer.endReplaceGroup();
                        i2 = i3;
                        i = i4;
                        iterableIconReplacementPage$lambda$4 = iterable;
                    }
                    composer4.updateRememberedValue(Integer.valueOf(iHashCode2));
                    composer4.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash);
                    Updater.set-impl(composer4, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                    int i11 = (i5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i12 = ((438 >> 6) & 112) | 6;
                    RowScope rowScope2 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, 1933719221, "C192@7645L58,193@7728L524,203@8372L760,201@8277L896:IconReplacementScreens.kt#7v8o1v");
                    DrawableIcon(iconRuleRow.getPreview(), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40)), $composer, 48, 0);
                    Modifier modifierWeight$default2 = RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = $composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default2);
                    constructor = ComposeUiNode.Companion.getConstructor();
                    int i13 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function1 = constructor;
                        $composer.createNode(function1);
                    } else {
                        function1 = constructor;
                        $composer.useNode();
                    }
                    composer = Updater.constructor-impl($composer);
                    Updater.set-impl(composer, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!composer.getInserting()) {
                    }
                    composer.updateRememberedValue(Integer.valueOf(iHashCode));
                    composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash3);
                    Updater.set-impl(composer, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                    int i14 = (i13 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    int i15 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 2139473771, "C194@7786L133,197@8041L10,198@8117L11,196@7948L278:IconReplacementScreens.kt#7v8o1v");
                    TextKt.Text--4IGK_g(iconRuleRow.getTargetLabel(), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer, 196608, 3120, 120798);
                    TextKt.Text--4IGK_g(iconRuleRow.getTargetPkg() + " ← " + iconRuleRow.getDesc(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 3120, 55290);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    boolean z2 = !IconReplacementPage$lambda$10($busy$delegate);
                    ComposerKt.sourceInformationMarkerStart($composer, -1323072786, "CC(remember):IconReplacementScreens.kt#9igjgp");
                    zChangedInstance = $composer.changedInstance($scope) | $composer.changedInstance(iconRuleRow) | $composer.changedInstance($pm) | $composer.changedInstance($context);
                    objRememberedValue = $composer.rememberedValue();
                    if (zChangedInstance) {
                        composer2 = $composer;
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            composer3 = $composer;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, z2, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.getLambda$311765369$OLauncherMod_debug(), composer2, 805306368, 506);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (i2 < CollectionsKt.getLastIndex(IconReplacementPage$lambda$4($rows$delegate))) {
                            $composer.startReplaceGroup(1861628525);
                            ComposerKt.sourceInformation($composer, "218@9242L19");
                            DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, 0L, $composer, 0, 7);
                        } else {
                            $composer.startReplaceGroup(1866739784);
                        }
                        $composer.endReplaceGroup();
                        i2 = i3;
                        i = i4;
                        iterableIconReplacementPage$lambda$4 = iterable;
                    } else {
                        composer2 = $composer;
                    }
                    composer3 = $composer;
                    Object obj3 = new Function0() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda25
                        public final Object invoke() {
                            return IconReplacementScreensKt.IconReplacementPage$lambda$29$1$0$0$1$0($scope, $busy$delegate, iconRuleRow, $config$delegate, $pm, $context, $status$delegate, $loaded$delegate, $rows$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj3);
                    objRememberedValue = obj3;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, z2, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.getLambda$311765369$OLauncherMod_debug(), composer2, 805306368, 506);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (i2 < CollectionsKt.getLastIndex(IconReplacementPage$lambda$4($rows$delegate))) {
                        $composer.startReplaceGroup(1861628525);
                        ComposerKt.sourceInformation($composer, "218@9242L19");
                        DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, 0L, $composer, 0, 7);
                    } else {
                        $composer.startReplaceGroup(1866739784);
                    }
                    $composer.endReplaceGroup();
                    i2 = i3;
                    i = i4;
                    iterableIconReplacementPage$lambda$4 = iterable;
                }
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconReplacementPage$lambda$29$1$0$0$1$0(CoroutineScope $scope, MutableState $busy$delegate, IconRuleRow $row, MutableState $config$delegate, PackageManager $pm, Context $context, MutableState $status$delegate, MutableState $loaded$delegate, MutableState $rows$delegate) {
        IconReplacementPage$lambda$11($busy$delegate, true);
        BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new IconReplacementScreensKt$IconReplacementPage$2$2$1$1$2$1$1($row, $config$delegate, $pm, $context, $status$delegate, $loaded$delegate, $rows$delegate, $busy$delegate, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconReplacementPage$lambda$30$0(MutableState $pickingTarget$delegate) {
        IconReplacementPage$lambda$17($pickingTarget$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconReplacementPage$lambda$31$0(MutableState $pickingTarget$delegate, MutableState $pendingTargetPkg$delegate, MutableState $showSourceDialog$delegate, String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        IconReplacementPage$lambda$17($pickingTarget$delegate, false);
        $pendingTargetPkg$delegate.setValue(pkg);
        IconReplacementPage$lambda$23($showSourceDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconReplacementPage$lambda$32$0(MutableState $showSourceDialog$delegate, MutableState $pendingTargetPkg$delegate) {
        IconReplacementPage$lambda$23($showSourceDialog$delegate, false);
        $pendingTargetPkg$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconReplacementPage$lambda$35(MutableState $pendingTargetPkg$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C248@10042L32:IconReplacementScreens.kt#7v8o1v");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1281976316, $changed, -1, "com.yu4032.olaunchermod.IconReplacementPage.<anonymous> (IconReplacementScreens.kt:248)");
            }
            TextKt.Text--4IGK_g("目标应用：" + IconReplacementPage$lambda$19($pendingTargetPkg$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconReplacementPage$lambda$33(final MutableState $showSourceDialog$delegate, final MutableState $pickingBorrowSource$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C250@10145L111,250@10124L154:IconReplacementScreens.kt#7v8o1v");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1551061855, $changed, -1, "com.yu4032.olaunchermod.IconReplacementPage.<anonymous> (IconReplacementScreens.kt:250)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, -216789584, "CC(remember):IconReplacementScreens.kt#9igjgp");
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda6
                    public final Object invoke() {
                        return IconReplacementScreensKt.IconReplacementPage$lambda$33$0$0($showSourceDialog$delegate, $pickingBorrowSource$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.getLambda$2143552900$OLauncherMod_debug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconReplacementPage$lambda$33$0$0(MutableState $showSourceDialog$delegate, MutableState $pickingBorrowSource$delegate) {
        IconReplacementPage$lambda$23($showSourceDialog$delegate, false);
        IconReplacementPage$lambda$26($pickingBorrowSource$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x0160  */
    /* JADX WARN: Code duplicated, block: B:31:0x016b  */
    /* JADX WARN: Code duplicated, block: B:32:0x016e  */
    /* JADX WARN: Code duplicated, block: B:36:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:40:0x01c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:44:0x021a  */
    public static final Unit IconReplacementPage$lambda$34(final MutableState $pendingTargetPkg$delegate, final ManagedActivityResultLauncher $pickImageLauncher, final MutableState $showSourceDialog$delegate, Composer $composer, int $changed) {
        Function0 function0;
        Composer composer;
        Composer composer2;
        boolean zChanged;
        Object objRememberedValue;
        Composer composer3;
        boolean zChangedInstance;
        Object objRememberedValue2;
        ComposerKt.sourceInformation($composer, "C256@10340L396:IconReplacementScreens.kt#7v8o1v");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2135833505, $changed, -1, "com.yu4032.olaunchermod.IconReplacementPage.<anonymous> (IconReplacementScreens.kt:256)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier = Modifier.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer composer4 = Updater.constructor-impl($composer);
            Updater.set-impl(composer4, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer4.getInserting()) {
                composer = $composer;
            } else {
                composer = $composer;
                if (!Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(iHashCode))) {
                }
                Updater.set-impl(composer4, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i2 = (i >> 6) & 14;
                composer2 = composer;
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i3 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -1851424376, "C257@10387L120,257@10366L157,261@10565L132,261@10544L174:IconReplacementScreens.kt#7v8o1v");
                ComposerKt.sourceInformationMarkerStart(composer2, -2137932909, "CC(remember):IconReplacementScreens.kt#9igjgp");
                zChanged = composer2.changed($pendingTargetPkg$delegate);
                objRememberedValue = composer2.rememberedValue();
                if (zChanged) {
                    composer3 = composer2;
                } else {
                    composer3 = composer2;
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.m32getLambda$271111138$OLauncherMod_debug(), composer3, 805306368, 510);
                    Composer composer5 = composer3;
                    ComposerKt.sourceInformationMarkerStart(composer5, -2137927201, "CC(remember):IconReplacementScreens.kt#9igjgp");
                    zChangedInstance = composer5.changedInstance($pickImageLauncher);
                    objRememberedValue2 = composer5.rememberedValue();
                    if (!zChangedInstance || objRememberedValue2 == Composer.Companion.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda8
                            public final Object invoke() {
                                return IconReplacementScreensKt.IconReplacementPage$lambda$34$0$1$0($pickImageLauncher, $showSourceDialog$delegate);
                            }
                        };
                        composer5.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ButtonKt.TextButton((Function0) objRememberedValue2, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.m30getLambda$1454363193$OLauncherMod_debug(), composer5, 805306368, 510);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                objRememberedValue = new Function0() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda7
                    public final Object invoke() {
                        return IconReplacementScreensKt.IconReplacementPage$lambda$34$0$0$0($showSourceDialog$delegate, $pendingTargetPkg$delegate);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.m32getLambda$271111138$OLauncherMod_debug(), composer3, 805306368, 510);
                Composer composer6 = composer3;
                ComposerKt.sourceInformationMarkerStart(composer6, -2137927201, "CC(remember):IconReplacementScreens.kt#9igjgp");
                zChangedInstance = composer6.changedInstance($pickImageLauncher);
                objRememberedValue2 = composer6.rememberedValue();
                if (!zChangedInstance) {
                }
                objRememberedValue2 = new Function0() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda8
                    public final Object invoke() {
                        return IconReplacementScreensKt.IconReplacementPage$lambda$34$0$1$0($pickImageLauncher, $showSourceDialog$delegate);
                    }
                };
                composer6.updateRememberedValue(objRememberedValue2);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ButtonKt.TextButton((Function0) objRememberedValue2, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.m30getLambda$1454363193$OLauncherMod_debug(), composer6, 805306368, 510);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composer4.updateRememberedValue(Integer.valueOf(iHashCode));
            composer4.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            Updater.set-impl(composer4, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i4 = (i >> 6) & 14;
            composer2 = composer;
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            int i5 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -1851424376, "C257@10387L120,257@10366L157,261@10565L132,261@10544L174:IconReplacementScreens.kt#7v8o1v");
            ComposerKt.sourceInformationMarkerStart(composer2, -2137932909, "CC(remember):IconReplacementScreens.kt#9igjgp");
            zChanged = composer2.changed($pendingTargetPkg$delegate);
            objRememberedValue = composer2.rememberedValue();
            if (zChanged) {
                composer3 = composer2;
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.m32getLambda$271111138$OLauncherMod_debug(), composer3, 805306368, 510);
                Composer composer7 = composer3;
                ComposerKt.sourceInformationMarkerStart(composer7, -2137927201, "CC(remember):IconReplacementScreens.kt#9igjgp");
                zChangedInstance = composer7.changedInstance($pickImageLauncher);
                objRememberedValue2 = composer7.rememberedValue();
                if (!zChangedInstance) {
                }
                objRememberedValue2 = new Function0() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda8
                    public final Object invoke() {
                        return IconReplacementScreensKt.IconReplacementPage$lambda$34$0$1$0($pickImageLauncher, $showSourceDialog$delegate);
                    }
                };
                composer7.updateRememberedValue(objRememberedValue2);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ButtonKt.TextButton((Function0) objRememberedValue2, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.m30getLambda$1454363193$OLauncherMod_debug(), composer7, 805306368, 510);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer3 = composer2;
            }
            objRememberedValue = new Function0() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda7
                public final Object invoke() {
                    return IconReplacementScreensKt.IconReplacementPage$lambda$34$0$0$0($showSourceDialog$delegate, $pendingTargetPkg$delegate);
                }
            };
            composer2.updateRememberedValue(objRememberedValue);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.m32getLambda$271111138$OLauncherMod_debug(), composer3, 805306368, 510);
            Composer composer8 = composer3;
            ComposerKt.sourceInformationMarkerStart(composer8, -2137927201, "CC(remember):IconReplacementScreens.kt#9igjgp");
            zChangedInstance = composer8.changedInstance($pickImageLauncher);
            objRememberedValue2 = composer8.rememberedValue();
            if (!zChangedInstance) {
            }
            objRememberedValue2 = new Function0() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda8
                public final Object invoke() {
                    return IconReplacementScreensKt.IconReplacementPage$lambda$34$0$1$0($pickImageLauncher, $showSourceDialog$delegate);
                }
            };
            composer8.updateRememberedValue(objRememberedValue2);
            ComposerKt.sourceInformationMarkerEnd(composer8);
            ButtonKt.TextButton((Function0) objRememberedValue2, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.m30getLambda$1454363193$OLauncherMod_debug(), composer8, 805306368, 510);
            ComposerKt.sourceInformationMarkerEnd(composer8);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconReplacementPage$lambda$34$0$0$0(MutableState $showSourceDialog$delegate, MutableState $pendingTargetPkg$delegate) {
        IconReplacementPage$lambda$23($showSourceDialog$delegate, false);
        $pendingTargetPkg$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconReplacementPage$lambda$34$0$1$0(ManagedActivityResultLauncher $pickImageLauncher, MutableState $showSourceDialog$delegate) {
        IconReplacementPage$lambda$23($showSourceDialog$delegate, false);
        $pickImageLauncher.launch("image/*");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconReplacementPage$lambda$36$0(MutableState $pickingBorrowSource$delegate, MutableState $pendingTargetPkg$delegate) {
        IconReplacementPage$lambda$26($pickingBorrowSource$delegate, false);
        $pendingTargetPkg$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconReplacementPage$lambda$37$0(CoroutineScope $scope, MutableState $pickingBorrowSource$delegate, MutableState $pendingTargetPkg$delegate, MutableState $busy$delegate, String $target, MutableState $config$delegate, PackageManager $pm, Context $context, MutableState $status$delegate, MutableState $loaded$delegate, MutableState $rows$delegate, String srcPkg) {
        Intrinsics.checkNotNullParameter(srcPkg, "srcPkg");
        IconReplacementPage$lambda$26($pickingBorrowSource$delegate, false);
        $pendingTargetPkg$delegate.setValue(null);
        IconReplacementPage$lambda$11($busy$delegate, true);
        BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new IconReplacementScreensKt$IconReplacementPage$10$1$1($target, srcPkg, $config$delegate, $pm, $context, $status$delegate, $loaded$delegate, $rows$delegate, $busy$delegate, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DrawableIcon(final Drawable drawable, final Modifier modifier, Composer $composer, final int $changed, final int i) {
        Composer $composer2 = $composer.startRestartGroup(-1969320305);
        ComposerKt.sourceInformation($composer2, "C(DrawableIcon)N(drawable,modifier)301@11838L126,306@11983L73,299@11778L284:IconReplacementScreens.kt#7v8o1v");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(drawable) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(modifier) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (i2 != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            Modifier modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1969320305, $dirty, -1, "com.yu4032.olaunchermod.DrawableIcon (IconReplacementScreens.kt:298)");
            }
            ComposerKt.sourceInformationMarkerStart($composer2, 1563768877, "CC(remember):IconReplacementScreens.kt#9igjgp");
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function1() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda26
                    public final Object invoke(Object obj2) {
                        return IconReplacementScreensKt.DrawableIcon$lambda$0$0((Context) obj2);
                    }
                };
                $composer2.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            Function1 function1 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerStart($composer2, 1563773464, "CC(remember):IconReplacementScreens.kt#9igjgp");
            boolean zChangedInstance = $composer2.changedInstance(drawable);
            Object objRememberedValue2 = $composer2.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.Companion.getEmpty()) {
                Object obj2 = new Function1() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda27
                    public final Object invoke(Object obj3) {
                        return IconReplacementScreensKt.DrawableIcon$lambda$1$0(drawable, (ImageView) obj3);
                    }
                };
                $composer2.updateRememberedValue(obj2);
                objRememberedValue2 = obj2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            AndroidView_androidKt.AndroidView(function1, modifier2, (Function1) objRememberedValue2, $composer2, ($dirty & 112) | 6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda28
                public final Object invoke(Object obj3, Object obj4) {
                    return IconReplacementScreensKt.DrawableIcon$lambda$2(drawable, modifier, $changed, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView DrawableIcon$lambda$0$0(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ImageView imageView = new ImageView(ctx);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        return imageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawableIcon$lambda$1$0(Drawable $drawable, ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        imageView.setImageDrawable($drawable);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0242  */
    private static final void AppPickerDialog(final String title, final boolean showIcons, final String excludePkg, final PackageManager pm, final Function0<Unit> function0, final Function1<? super String, Unit> function1, Composer $composer, final int $changed) {
        Composer $composer2;
        MutableState query$delegate;
        MutableState apps$delegate;
        Object objAppPickerDialog$lambda$4;
        boolean z;
        Composer $composer3 = $composer.startRestartGroup(971160744);
        ComposerKt.sourceInformation($composer3, "C(AppPickerDialog)N(title,showIcons,excludePkg,pm,onDismiss,onSelect)321@12294L22,321@12277L39,322@12333L57,324@12427L88,324@12396L119,328@12536L244,378@15010L50,338@12853L15,339@12885L2099,336@12786L2280:IconReplacementScreens.kt#7v8o1v");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(showIcons) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(excludePkg) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(pm) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if (!$composer3.shouldExecute((74899 & $dirty2) != 74898, $dirty2 & 1)) {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(971160744, $dirty2, -1, "com.yu4032.olaunchermod.AppPickerDialog (IconReplacementScreens.kt:320)");
            }
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart($composer3, 1277578430, "CC(remember):IconReplacementScreens.kt#9igjgp");
            Object objRememberedValue = $composer3.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return IconReplacementScreensKt.AppPickerDialog$lambda$0$0();
                    }
                };
                $composer3.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            MutableState query$delegate2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue, $composer3, 48);
            ComposerKt.sourceInformationMarkerStart($composer3, 1277579713, "CC(remember):IconReplacementScreens.kt#9igjgp");
            Object objRememberedValue2 = $composer3.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(objMutableStateOf$default);
                objRememberedValue2 = objMutableStateOf$default;
            }
            MutableState apps$delegate2 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1277582752, "CC(remember):IconReplacementScreens.kt#9igjgp");
            boolean zChangedInstance = $composer3.changedInstance(pm) | (($dirty2 & 896) == 256);
            Object objRememberedValue3 = $composer3.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.Companion.getEmpty()) {
                Object obj2 = (Function2) new IconReplacementScreensKt$AppPickerDialog$1$1(pm, excludePkg, apps$delegate2, null);
                $composer3.updateRememberedValue(obj2);
                objRememberedValue3 = obj2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            EffectsKt.LaunchedEffect(pm, excludePkg, (Function2) objRememberedValue3, $composer3, (($dirty2 >> 9) & 14) | (($dirty2 >> 3) & 112));
            List<LauncherAppItem> listAppPickerDialog$lambda$4 = AppPickerDialog$lambda$4(apps$delegate2);
            String strAppPickerDialog$lambda$1 = AppPickerDialog$lambda$1(query$delegate2);
            ComposerKt.sourceInformationMarkerStart($composer3, 1277586396, "CC(remember):IconReplacementScreens.kt#9igjgp");
            boolean zChanged = $composer3.changed(listAppPickerDialog$lambda$4) | $composer3.changed(strAppPickerDialog$lambda$1);
            int i = 0;
            Object objRememberedValue4 = $composer3.rememberedValue();
            if (zChanged || objRememberedValue4 == Composer.Companion.getEmpty()) {
                String lowerCase = StringsKt.trim(AppPickerDialog$lambda$1(query$delegate2)).toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase.length() == 0) {
                    objAppPickerDialog$lambda$4 = AppPickerDialog$lambda$4(apps$delegate2);
                    if (objAppPickerDialog$lambda$4 == null) {
                        objAppPickerDialog$lambda$4 = CollectionsKt.emptyList();
                    }
                    query$delegate = query$delegate2;
                    apps$delegate = apps$delegate2;
                } else {
                    Iterable iterableAppPickerDialog$lambda$4 = AppPickerDialog$lambda$4(apps$delegate2);
                    if (iterableAppPickerDialog$lambda$4 == null) {
                        iterableAppPickerDialog$lambda$4 = CollectionsKt.emptyList();
                    }
                    Collection arrayList = new ArrayList();
                    for (Object obj3 : iterableAppPickerDialog$lambda$4) {
                        MutableState query$delegate3 = query$delegate2;
                        LauncherAppItem launcherAppItem = (LauncherAppItem) obj3;
                        int i2 = i;
                        String lowerCase2 = launcherAppItem.getLabel().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        MutableState apps$delegate3 = apps$delegate2;
                        if (StringsKt.contains$default(lowerCase2, lowerCase, false, 2, (Object) null)) {
                            z = true;
                        } else {
                            String lowerCase3 = launcherAppItem.getPackageName().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                            if (StringsKt.contains$default(lowerCase3, lowerCase, false, 2, (Object) null)) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        if (z) {
                            arrayList.add(obj3);
                        }
                        apps$delegate2 = apps$delegate3;
                        query$delegate2 = query$delegate3;
                        i = i2;
                    }
                    query$delegate = query$delegate2;
                    apps$delegate = apps$delegate2;
                    objAppPickerDialog$lambda$4 = (List) arrayList;
                }
                $composer3.updateRememberedValue(objAppPickerDialog$lambda$4);
                objRememberedValue4 = objAppPickerDialog$lambda$4;
            } else {
                query$delegate = query$delegate2;
                apps$delegate = apps$delegate2;
            }
            final List filtered = (List) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final MutableState apps$delegate4 = apps$delegate;
            final MutableState query$delegate4 = query$delegate;
            $composer2 = $composer3;
            AndroidAlertDialog_androidKt.AlertDialog-Oix01E0(function0, ComposableLambdaKt.rememberComposableLambda(576142576, true, new Function2() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj4, Object obj5) {
                    return IconReplacementScreensKt.AppPickerDialog$lambda$8(function0, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, $composer3, 54), (Modifier) null, (Function2) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(1910906356, true, new Function2() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj4, Object obj5) {
                    return IconReplacementScreensKt.AppPickerDialog$lambda$9(title, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, $composer3, 54), ComposableLambdaKt.rememberComposableLambda(97113653, true, new Function2() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj4, Object obj5) {
                    return IconReplacementScreensKt.AppPickerDialog$lambda$10(query$delegate4, filtered, showIcons, pm, function1, apps$delegate4, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, $composer3, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, (($dirty2 >> 12) & 14) | 1769520, 0, 16284);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj4, Object obj5) {
                    return IconReplacementScreensKt.AppPickerDialog$lambda$11(title, showIcons, excludePkg, pm, function0, function1, $changed, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState AppPickerDialog$lambda$0$0() {
        return SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    private static final String AppPickerDialog$lambda$1(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final List<LauncherAppItem> AppPickerDialog$lambda$4(MutableState<List<LauncherAppItem>> mutableState) {
        return (List) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppPickerDialog$lambda$9(String $title, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C338@12855L11:IconReplacementScreens.kt#7v8o1v");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1910906356, $changed, -1, "com.yu4032.olaunchermod.AppPickerDialog.<anonymous> (IconReplacementScreens.kt:338)");
            }
            TextKt.Text--4IGK_g($title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x0192  */
    /* JADX WARN: Code duplicated, block: B:35:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:36:0x022d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0233  */
    /* JADX WARN: Code duplicated, block: B:39:0x0273  */
    /* JADX WARN: Code duplicated, block: B:45:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:49:0x0316  */
    public static final Unit AppPickerDialog$lambda$10(final MutableState $query$delegate, final List $filtered, final boolean $showIcons, final PackageManager $pm, final Function1 $onSelect, MutableState $apps$delegate, Composer $composer, int $changed) {
        Function0 function0;
        int i;
        int i2;
        boolean zChanged;
        Object objRememberedValue;
        boolean zChangedInstance;
        Object objRememberedValue2;
        ComposerKt.sourceInformation($composer, "C340@12899L2075:IconReplacementScreens.kt#7v8o1v");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(97113653, $changed, -1, "com.yu4032.olaunchermod.AppPickerDialog.<anonymous> (IconReplacementScreens.kt:340)");
            }
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier = Modifier.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(vertical, Alignment.Companion.getStart(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i3 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer composer = Updater.constructor-impl($composer);
            Updater.set-impl(composer, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer.getInserting()) {
                i = 48;
                i2 = iHashCode;
            } else {
                i = 48;
                i2 = iHashCode;
                if (!Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(i2))) {
                }
                Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i4 = (i3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i5 = ((i >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 280902326, "C343@13064L14,341@12974L267:IconReplacementScreens.kt#7v8o1v");
                String strAppPickerDialog$lambda$1 = AppPickerDialog$lambda$1($query$delegate);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, -268032391, "CC(remember):IconReplacementScreens.kt#9igjgp");
                zChanged = $composer.changed($query$delegate);
                objRememberedValue = $composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                    Object obj = new Function1() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda29
                        public final Object invoke(Object obj2) {
                            return IconReplacementScreensKt.AppPickerDialog$lambda$10$0$0$0($query$delegate, (String) obj2);
                        }
                    };
                    $composer.updateRememberedValue(obj);
                    objRememberedValue = obj;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                OutlinedTextFieldKt.OutlinedTextField(strAppPickerDialog$lambda$1, (Function1) objRememberedValue, modifierFillMaxWidth$default, false, false, (TextStyle) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.getLambda$176545989$OLauncherMod_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573248, 12582912, 0, 8257464);
                if (AppPickerDialog$lambda$4($apps$delegate) == null) {
                    $composer.startReplaceGroup(-268024804);
                    ComposerKt.sourceInformation($composer, "349@13301L17");
                    TextKt.Text--4IGK_g("正在读取应用列表…", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
                    $composer.endReplaceGroup();
                } else if ($filtered.isEmpty()) {
                    $composer.startReplaceGroup(-268022886);
                    ComposerKt.sourceInformation($composer, "350@13361L15");
                    TextKt.Text--4IGK_g("没有匹配的应用", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-268019956);
                    ComposerKt.sourceInformation($composer, "351@13464L1478,351@13405L1537");
                    Modifier modifier2 = SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(360), 1, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer, -268018127, "CC(remember):IconReplacementScreens.kt#9igjgp");
                    zChangedInstance = $composer.changedInstance($filtered) | $composer.changed($showIcons) | $composer.changedInstance($pm) | $composer.changed($onSelect);
                    objRememberedValue2 = $composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue2 == Composer.Companion.getEmpty()) {
                        Object obj2 = new Function1() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda30
                            public final Object invoke(Object obj3) {
                                return IconReplacementScreensKt.AppPickerDialog$lambda$10$0$1$0($filtered, $showIcons, $onSelect, $pm, (LazyListScope) obj3);
                            }
                        };
                        $composer.updateRememberedValue(obj2);
                        objRememberedValue2 = obj2;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    LazyDslKt.LazyColumn(modifier2, (LazyListState) null, (PaddingValues) null, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue2, $composer, 6, 510);
                    $composer.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composer.updateRememberedValue(Integer.valueOf(i2));
            composer.apply(Integer.valueOf(i2), setCompositeKeyHash);
            Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i6 = (i3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i7 = ((i >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 280902326, "C343@13064L14,341@12974L267:IconReplacementScreens.kt#7v8o1v");
            String strAppPickerDialog$lambda$2 = AppPickerDialog$lambda$1($query$delegate);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, -268032391, "CC(remember):IconReplacementScreens.kt#9igjgp");
            zChanged = $composer.changed($query$delegate);
            objRememberedValue = $composer.rememberedValue();
            if (zChanged) {
                Object obj3 = new Function1() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda29
                    public final Object invoke(Object obj4) {
                        return IconReplacementScreensKt.AppPickerDialog$lambda$10$0$0$0($query$delegate, (String) obj4);
                    }
                };
                $composer.updateRememberedValue(obj3);
                objRememberedValue = obj3;
            } else {
                Object obj4 = new Function1() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda29
                    public final Object invoke(Object obj5) {
                        return IconReplacementScreensKt.AppPickerDialog$lambda$10$0$0$0($query$delegate, (String) obj5);
                    }
                };
                $composer.updateRememberedValue(obj4);
                objRememberedValue = obj4;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            OutlinedTextFieldKt.OutlinedTextField(strAppPickerDialog$lambda$2, (Function1) objRememberedValue, modifierFillMaxWidth$default2, false, false, (TextStyle) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.getLambda$176545989$OLauncherMod_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573248, 12582912, 0, 8257464);
            if (AppPickerDialog$lambda$4($apps$delegate) == null) {
                $composer.startReplaceGroup(-268024804);
                ComposerKt.sourceInformation($composer, "349@13301L17");
                TextKt.Text--4IGK_g("正在读取应用列表…", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
                $composer.endReplaceGroup();
            } else if ($filtered.isEmpty()) {
                $composer.startReplaceGroup(-268022886);
                ComposerKt.sourceInformation($composer, "350@13361L15");
                TextKt.Text--4IGK_g("没有匹配的应用", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-268019956);
                ComposerKt.sourceInformation($composer, "351@13464L1478,351@13405L1537");
                Modifier modifier3 = SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(360), 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, -268018127, "CC(remember):IconReplacementScreens.kt#9igjgp");
                zChangedInstance = $composer.changedInstance($filtered) | $composer.changed($showIcons) | $composer.changedInstance($pm) | $composer.changed($onSelect);
                objRememberedValue2 = $composer.rememberedValue();
                if (zChangedInstance) {
                    Object obj5 = new Function1() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda30
                        public final Object invoke(Object obj6) {
                            return IconReplacementScreensKt.AppPickerDialog$lambda$10$0$1$0($filtered, $showIcons, $onSelect, $pm, (LazyListScope) obj6);
                        }
                    };
                    $composer.updateRememberedValue(obj5);
                    objRememberedValue2 = obj5;
                } else {
                    Object obj6 = new Function1() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda30
                        public final Object invoke(Object obj7) {
                            return IconReplacementScreensKt.AppPickerDialog$lambda$10$0$1$0($filtered, $showIcons, $onSelect, $pm, (LazyListScope) obj7);
                        }
                    };
                    $composer.updateRememberedValue(obj6);
                    objRememberedValue2 = obj6;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                LazyDslKt.LazyColumn(modifier3, (LazyListState) null, (PaddingValues) null, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue2, $composer, 6, 510);
                $composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppPickerDialog$lambda$10$0$0$0(MutableState $query$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $query$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppPickerDialog$lambda$10$0$1$0(final List $filtered, final boolean $showIcons, final Function1 $onSelect, final PackageManager $pm, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        final Function1 function1 = new Function1() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$$ExternalSyntheticLambda31
            public final Object invoke(Object obj) {
                return IconReplacementScreensKt.AppPickerDialog$lambda$10$0$1$0$0((LauncherAppItem) obj);
            }
        };
        final Function1 function2 = new Function1() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$AppPickerDialog$lambda$10$0$1$0$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m67invoke((LauncherAppItem) p1);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m67invoke(LauncherAppItem launcherAppItem) {
                return null;
            }
        };
        $this$LazyColumn.items($filtered.size(), new Function1<Integer, Object>() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$AppPickerDialog$lambda$10$0$1$0$$inlined$items$default$2
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function1.invoke($filtered.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$AppPickerDialog$lambda$10$0$1$0$$inlined$items$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function2.invoke($filtered.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$AppPickerDialog$lambda$10$0$1$0$$inlined$items$default$4
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:95:0x0475  */
            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Object obj;
                Object obj2;
                Function0 function0;
                Function0 function3;
                int i;
                ComposerKt.sourceInformation($composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                int $dirty2 = $dirty;
                if ($composer.shouldExecute(($dirty2 & 147) != 146, $dirty2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(802480018, $dirty2, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                    }
                    int i2 = $dirty2 & 14;
                    final LauncherAppItem launcherAppItem = (LauncherAppItem) $filtered.get(it);
                    $composer.startReplaceGroup(550835272);
                    ComposerKt.sourceInformation($composer, "CN(item)*353@13581L195,358@13924L30,356@13805L1089:IconReplacementScreens.kt#7v8o1v");
                    String packageName = launcherAppItem.getPackageName();
                    ComposerKt.sourceInformationMarkerStart($composer, -674968558, "CC(remember):IconReplacementScreens.kt#9igjgp");
                    boolean zChanged = $composer.changed(packageName) | $composer.changed($showIcons);
                    Object objRememberedValue = $composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        if ($showIcons) {
                            try {
                                Result.Companion companion = Result.Companion;
                                obj = Result.constructor-impl($pm.getApplicationIcon(launcherAppItem.getPackageName()));
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.Companion;
                                obj = Result.constructor-impl(ResultKt.createFailure(th));
                            }
                            if (Result.isFailure-impl(obj)) {
                                obj = null;
                            }
                            obj2 = (Drawable) obj;
                        } else {
                            obj2 = null;
                        }
                        $composer.updateRememberedValue(obj2);
                        objRememberedValue = obj2;
                    }
                    Drawable drawable = (Drawable) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer, -674957747, "CC(remember):IconReplacementScreens.kt#9igjgp");
                    boolean zChanged2 = $composer.changed($onSelect) | ((((i2 & 112) ^ 48) > 32 && $composer.changed(launcherAppItem)) || (i2 & 48) == 32);
                    Object objRememberedValue2 = $composer.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                        final Function1 function4 = $onSelect;
                        Object obj3 = (Function0) new Function0<Unit>() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$AppPickerDialog$4$1$2$1$2$1$1
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m66invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m66invoke() {
                                function4.invoke(launcherAppItem.getPackageName());
                            }
                        };
                        $composer.updateRememberedValue(obj3);
                        objRememberedValue2 = obj3;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    Modifier modifier = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-oSLSa3U$default(modifierFillMaxWidth$default, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) objRememberedValue2, 15, (Object) null), 0.0f, Dp.constructor-impl(8), 1, (Object) null);
                    Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                    Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontal, centerVertically, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
                    Function0 constructor = ComposeUiNode.Companion.getConstructor();
                    int i3 = ((((432 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function0 = constructor;
                        $composer.createNode(function0);
                    } else {
                        function0 = constructor;
                        $composer.useNode();
                    }
                    Composer composer = Updater.constructor-impl($composer);
                    Updater.set-impl(composer, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer.getInserting() || !Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                        composer.updateRememberedValue(Integer.valueOf(iHashCode));
                        composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
                    }
                    Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                    int i4 = (i3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i5 = ((432 >> 6) & 112) | 6;
                    RowScope rowScope = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, 1165433446, "C366@14417L447:IconReplacementScreens.kt#7v8o1v");
                    if ($showIcons) {
                        $composer.startReplaceGroup(1165432980);
                        ComposerKt.sourceInformation($composer, "364@14299L51");
                        IconReplacementScreensKt.DrawableIcon(drawable, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36)), $composer, 48, 0);
                    } else {
                        $composer.startReplaceGroup(1151281263);
                    }
                    $composer.endReplaceGroup();
                    Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default);
                    Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
                    int i6 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function3 = constructor2;
                        $composer.createNode(function3);
                    } else {
                        function3 = constructor2;
                        $composer.useNode();
                    }
                    Composer composer2 = Updater.constructor-impl($composer);
                    Updater.set-impl(composer2, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer2, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!composer2.getInserting()) {
                        i = 0;
                        if (!Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                        }
                        Updater.set-impl(composer2, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                        int i7 = (i6 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        int i8 = ((i >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -1130987681, "C367@14483L64,368@14629L10,369@14713L11,368@14584L246:IconReplacementScreens.kt#7v8o1v");
                        TextKt.Text--4IGK_g(launcherAppItem.getLabel(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer, 0, 3120, 120830);
                        TextKt.Text--4IGK_g(launcherAppItem.getPackageName(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 3120, 55290);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    i = 0;
                    composer2.updateRememberedValue(Integer.valueOf(iHashCode2));
                    composer2.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash2);
                    Updater.set-impl(composer2, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                    int i9 = (i6 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    int i10 = ((i >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -1130987681, "C367@14483L64,368@14629L10,369@14713L11,368@14584L246:IconReplacementScreens.kt#7v8o1v");
                    TextKt.Text--4IGK_g(launcherAppItem.getLabel(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer, 0, 3120, 120830);
                    TextKt.Text--4IGK_g(launcherAppItem.getPackageName(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 3120, 55290);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object AppPickerDialog$lambda$10$0$1$0$0(LauncherAppItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppPickerDialog$lambda$8(Function0 $onDismiss, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C378@15012L46:IconReplacementScreens.kt#7v8o1v");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(576142576, $changed, -1, "com.yu4032.olaunchermod.AppPickerDialog.<anonymous> (IconReplacementScreens.kt:378)");
            }
            ButtonKt.TextButton($onDismiss, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IconReplacementScreensKt.INSTANCE.m33getLambda$671250515$OLauncherMod_debug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:20:0x011f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0120  */
    /* JADX WARN: Code duplicated, block: B:24:0x0139  */
    /* JADX WARN: Code duplicated, block: B:26:0x0175 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0176  */
    /* JADX WARN: Code duplicated, block: B:29:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:31:0x01ec A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:35:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:38:0x0209  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x01ed -> B:33:0x01f2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object buildRuleRows(android.content.pm.PackageManager r17, java.io.File r18, com.yu4032.olaunchermod.IconReplacementConfig r19, kotlin.coroutines.Continuation<? super java.util.List<com.yu4032.olaunchermod.IconRuleRow>> r20) {
        /*
            Method dump skipped, instruction units count: 592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yu4032.olaunchermod.IconReplacementScreensKt.buildRuleRows(android.content.pm.PackageManager, java.io.File, com.yu4032.olaunchermod.IconReplacementConfig, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<LauncherAppItem> queryLauncherApps(PackageManager pm, String excludePkg) {
        String pkg;
        Object obj;
        Intent intent = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER");
        Intrinsics.checkNotNullExpressionValue(intent, "addCategory(...)");
        List<ResolveInfo> listQueryIntentActivities = pm.queryIntentActivities(intent, 0);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
        HashSet seen = new HashSet();
        ArrayList list = new ArrayList();
        for (ResolveInfo ri : listQueryIntentActivities) {
            ActivityInfo activityInfo = ri.activityInfo;
            if (activityInfo != null && (pkg = activityInfo.packageName) != null && !Intrinsics.areEqual(pkg, excludePkg) && seen.add(pkg)) {
                try {
                    Result.Companion companion = Result.Companion;
                    obj = Result.constructor-impl(ri.loadLabel(pm).toString());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = pkg;
                }
                String label = (String) obj;
                list.add(new LauncherAppItem(pkg, label));
            }
        }
        Collator collator = Collator.getInstance();
        Intrinsics.checkNotNull(collator);
        final Collator collator2 = collator;
        final Comparator comparator = new Comparator() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$queryLauncherApps$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return collator2.compare(((LauncherAppItem) t).getLabel(), ((LauncherAppItem) t2).getLabel());
            }
        };
        return CollectionsKt.sortedWith(list, new Comparator() { // from class: com.yu4032.olaunchermod.IconReplacementScreensKt$queryLauncherApps$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                return previousCompare != 0 ? previousCompare : ComparisonsKt.compareValues(((LauncherAppItem) t).getPackageName(), ((LauncherAppItem) t2).getPackageName());
            }
        });
    }
}
