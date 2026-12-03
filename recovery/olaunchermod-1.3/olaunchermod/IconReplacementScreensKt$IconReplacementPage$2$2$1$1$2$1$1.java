package com.yu4032.olaunchermod;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.compose.runtime.MutableState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: IconReplacementScreens.kt */
/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
@DebugMetadata(c = "com.yu4032.olaunchermod.IconReplacementScreensKt$IconReplacementPage$2$2$1$1$2$1$1", f = "IconReplacementScreens.kt", i = {RootBridge.$stable, 1, 2, 2}, l = {209, 211, 212}, m = "invokeSuspend", n = {"next", "next", "next", "ok"}, s = {"L$0", "L$0", "L$0", "Z$0"}, v = 1)
final class IconReplacementScreensKt$IconReplacementPage$2$2$1$1$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<IconReplacementConfig> $config$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $loaded$delegate;
    final /* synthetic */ PackageManager $pm;
    final /* synthetic */ IconRuleRow $row;
    final /* synthetic */ MutableState<List<IconRuleRow>> $rows$delegate;
    final /* synthetic */ MutableState<String> $status$delegate;
    Object L$0;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IconReplacementScreensKt$IconReplacementPage$2$2$1$1$2$1$1(IconRuleRow iconRuleRow, MutableState<IconReplacementConfig> mutableState, PackageManager packageManager, Context context, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<List<IconRuleRow>> mutableState4, MutableState<Boolean> mutableState5, Continuation<? super IconReplacementScreensKt$IconReplacementPage$2$2$1$1$2$1$1> continuation) {
        super(2, continuation);
        this.$row = iconRuleRow;
        this.$config$delegate = mutableState;
        this.$pm = packageManager;
        this.$context = context;
        this.$status$delegate = mutableState2;
        this.$loaded$delegate = mutableState3;
        this.$rows$delegate = mutableState4;
        this.$busy$delegate = mutableState5;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IconReplacementScreensKt$IconReplacementPage$2$2$1$1$2$1$1(this.$row, this.$config$delegate, this.$pm, this.$context, this.$status$delegate, this.$loaded$delegate, this.$rows$delegate, this.$busy$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0085 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x008e  */
    /* JADX WARN: Code duplicated, block: B:22:0x00ae A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x00af  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d4  */
    public final Object invokeSuspend(Object $result) {
        IconReplacementConfig next;
        Object objSaveIconFix;
        boolean ok;
        boolean ok2;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case RootBridge.$stable /* 0 */:
                ResultKt.throwOnFailure($result);
                next = IconReplacementScreensKt.IconReplacementPage$lambda$1(this.$config$delegate).withoutPackage(this.$row.getTargetPkg());
                if (!StringsKt.startsWith$default(this.$row.getSpec(), "pkg:", false, 2, (Object) null)) {
                    this.L$0 = next;
                    this.label = 1;
                    if (RootBridge.INSTANCE.removeIconImage(StringsKt.substringAfterLast$default(this.$row.getSpec(), '/', (String) null, 2, (Object) null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                RootBridge rootBridge = RootBridge.INSTANCE;
                Intrinsics.checkNotNull(next);
                this.L$0 = SpillingKt.nullOutSpilledVariable(next);
                this.label = 2;
                objSaveIconFix = rootBridge.saveIconFix(next, true, (Continuation) this);
                if (objSaveIconFix == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ok = ((Boolean) objSaveIconFix).booleanValue();
                if (ok) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(next);
                    this.Z$0 = ok;
                    this.label = 3;
                    if (IconReplacementScreensKt.IconReplacementPage$reloadConfig(this.$pm, this.$context, this.$status$delegate, this.$loaded$delegate, this.$config$delegate, this.$rows$delegate, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ok2 = ok;
                    ok = ok2;
                }
                IconReplacementScreensKt.IconReplacementPage$lambda$11(this.$busy$delegate, false);
                MutableState<String> mutableState = this.$status$delegate;
                if (ok) {
                    str = "已移除 " + this.$row.getTargetLabel();
                } else {
                    str = "删除失败，请检查 Root 授权。";
                }
                mutableState.setValue(str);
                return Unit.INSTANCE;
            case 1:
                next = (IconReplacementConfig) this.L$0;
                ResultKt.throwOnFailure($result);
                RootBridge rootBridge2 = RootBridge.INSTANCE;
                Intrinsics.checkNotNull(next);
                this.L$0 = SpillingKt.nullOutSpilledVariable(next);
                this.label = 2;
                objSaveIconFix = rootBridge2.saveIconFix(next, true, (Continuation) this);
                if (objSaveIconFix == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ok = ((Boolean) objSaveIconFix).booleanValue();
                if (ok) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(next);
                    this.Z$0 = ok;
                    this.label = 3;
                    if (IconReplacementScreensKt.IconReplacementPage$reloadConfig(this.$pm, this.$context, this.$status$delegate, this.$loaded$delegate, this.$config$delegate, this.$rows$delegate, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ok2 = ok;
                    ok = ok2;
                }
                IconReplacementScreensKt.IconReplacementPage$lambda$11(this.$busy$delegate, false);
                MutableState<String> mutableState2 = this.$status$delegate;
                if (ok) {
                    str = "已移除 " + this.$row.getTargetLabel();
                } else {
                    str = "删除失败，请检查 Root 授权。";
                }
                mutableState2.setValue(str);
                return Unit.INSTANCE;
            case 2:
                next = (IconReplacementConfig) this.L$0;
                ResultKt.throwOnFailure($result);
                objSaveIconFix = $result;
                ok = ((Boolean) objSaveIconFix).booleanValue();
                if (ok) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(next);
                    this.Z$0 = ok;
                    this.label = 3;
                    if (IconReplacementScreensKt.IconReplacementPage$reloadConfig(this.$pm, this.$context, this.$status$delegate, this.$loaded$delegate, this.$config$delegate, this.$rows$delegate, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ok2 = ok;
                    ok = ok2;
                }
                IconReplacementScreensKt.IconReplacementPage$lambda$11(this.$busy$delegate, false);
                MutableState<String> mutableState3 = this.$status$delegate;
                if (ok) {
                    str = "已移除 " + this.$row.getTargetLabel();
                } else {
                    str = "删除失败，请检查 Root 授权。";
                }
                mutableState3.setValue(str);
                return Unit.INSTANCE;
            case 3:
                ok2 = this.Z$0;
                ResultKt.throwOnFailure($result);
                ok = ok2;
                IconReplacementScreensKt.IconReplacementPage$lambda$11(this.$busy$delegate, false);
                MutableState<String> mutableState4 = this.$status$delegate;
                if (ok) {
                    str = "已移除 " + this.$row.getTargetLabel();
                } else {
                    str = "删除失败，请检查 Root 授权。";
                }
                mutableState4.setValue(str);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
