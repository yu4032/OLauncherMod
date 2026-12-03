package com.yu4032.olaunchermod;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: IndicatorActivityPicker.kt */
/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
@DebugMetadata(c = "com.yu4032.olaunchermod.IndicatorActivityPickerKt$IndicatorActivityControls$6$1$1", f = "IndicatorActivityPicker.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class IndicatorActivityPickerKt$IndicatorActivityControls$6$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ IndicatorActivityConfig $config;
    final /* synthetic */ MutableState<String> $message$delegate;
    final /* synthetic */ MutableState<Boolean> $saving$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IndicatorActivityPickerKt$IndicatorActivityControls$6$1$1(IndicatorActivityConfig indicatorActivityConfig, MutableState<String> mutableState, MutableState<Boolean> mutableState2, Continuation<? super IndicatorActivityPickerKt$IndicatorActivityControls$6$1$1> continuation) {
        super(2, continuation);
        this.$config = indicatorActivityConfig;
        this.$message$delegate = mutableState;
        this.$saving$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IndicatorActivityPickerKt$IndicatorActivityControls$6$1$1(this.$config, this.$message$delegate, this.$saving$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object objSaveIndicatorActivity;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case RootBridge.$stable /* 0 */:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                objSaveIndicatorActivity = RootBridge.INSTANCE.saveIndicatorActivity(this.$config, (Continuation) this);
                if (objSaveIndicatorActivity == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objSaveIndicatorActivity = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean saved = ((Boolean) objSaveIndicatorActivity).booleanValue();
        this.$message$delegate.setValue(saved ? "已保存，返回桌面后生效。" : "保存失败，请检查 Root 授权。");
        IndicatorActivityPickerKt.IndicatorActivityControls$lambda$11(this.$saving$delegate, false);
        return Unit.INSTANCE;
    }
}
