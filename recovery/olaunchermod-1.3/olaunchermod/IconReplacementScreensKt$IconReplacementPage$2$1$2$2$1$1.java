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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: IconReplacementScreens.kt */
/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
@DebugMetadata(c = "com.yu4032.olaunchermod.IconReplacementScreensKt$IconReplacementPage$2$1$2$2$1$1", f = "IconReplacementScreens.kt", i = {1}, l = {170, 171}, m = "invokeSuspend", n = {"ok"}, s = {"Z$0"}, v = 1)
final class IconReplacementScreensKt$IconReplacementPage$2$1$2$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<IconReplacementConfig> $config$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $loaded$delegate;
    final /* synthetic */ PackageManager $pm;
    final /* synthetic */ MutableState<List<IconRuleRow>> $rows$delegate;
    final /* synthetic */ MutableState<String> $status$delegate;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IconReplacementScreensKt$IconReplacementPage$2$1$2$2$1$1(PackageManager packageManager, Context context, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<IconReplacementConfig> mutableState3, MutableState<List<IconRuleRow>> mutableState4, MutableState<Boolean> mutableState5, Continuation<? super IconReplacementScreensKt$IconReplacementPage$2$1$2$2$1$1> continuation) {
        super(2, continuation);
        this.$pm = packageManager;
        this.$context = context;
        this.$status$delegate = mutableState;
        this.$loaded$delegate = mutableState2;
        this.$config$delegate = mutableState3;
        this.$rows$delegate = mutableState4;
        this.$busy$delegate = mutableState5;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IconReplacementScreensKt$IconReplacementPage$2$1$2$2$1$1(this.$pm, this.$context, this.$status$delegate, this.$loaded$delegate, this.$config$delegate, this.$rows$delegate, this.$busy$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0036  */
    /* JADX WARN: Code duplicated, block: B:15:0x0050 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0051  */
    /* JADX WARN: Code duplicated, block: B:20:0x005d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    public final Object invokeSuspend(Object $result) {
        Object objClearAllIconFix;
        boolean ok;
        boolean ok2;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case RootBridge.$stable /* 0 */:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                objClearAllIconFix = RootBridge.INSTANCE.clearAllIconFix((Continuation) this);
                if (objClearAllIconFix == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ok = ((Boolean) objClearAllIconFix).booleanValue();
                if (ok) {
                    this.Z$0 = ok;
                    this.label = 2;
                    if (IconReplacementScreensKt.IconReplacementPage$reloadConfig(this.$pm, this.$context, this.$status$delegate, this.$loaded$delegate, this.$config$delegate, this.$rows$delegate, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ok2 = ok;
                    ok = ok2;
                }
                IconReplacementScreensKt.IconReplacementPage$lambda$11(this.$busy$delegate, false);
                MutableState<String> mutableState = this.$status$delegate;
                if (ok) {
                    str = "已全部清除并重启桌面";
                } else {
                    str = "清除失败，请检查 Root 授权。";
                }
                mutableState.setValue(str);
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                objClearAllIconFix = $result;
                ok = ((Boolean) objClearAllIconFix).booleanValue();
                if (ok) {
                    this.Z$0 = ok;
                    this.label = 2;
                    if (IconReplacementScreensKt.IconReplacementPage$reloadConfig(this.$pm, this.$context, this.$status$delegate, this.$loaded$delegate, this.$config$delegate, this.$rows$delegate, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ok2 = ok;
                    ok = ok2;
                }
                IconReplacementScreensKt.IconReplacementPage$lambda$11(this.$busy$delegate, false);
                MutableState<String> mutableState2 = this.$status$delegate;
                if (ok) {
                    str = "已全部清除并重启桌面";
                } else {
                    str = "清除失败，请检查 Root 授权。";
                }
                mutableState2.setValue(str);
                return Unit.INSTANCE;
            case 2:
                ok2 = this.Z$0;
                ResultKt.throwOnFailure($result);
                ok = ok2;
                IconReplacementScreensKt.IconReplacementPage$lambda$11(this.$busy$delegate, false);
                MutableState<String> mutableState3 = this.$status$delegate;
                if (ok) {
                    str = "已全部清除并重启桌面";
                } else {
                    str = "清除失败，请检查 Root 授权。";
                }
                mutableState3.setValue(str);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
