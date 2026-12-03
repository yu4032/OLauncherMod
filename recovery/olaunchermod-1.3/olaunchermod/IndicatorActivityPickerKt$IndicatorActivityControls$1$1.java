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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: IndicatorActivityPicker.kt */
/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
@DebugMetadata(c = "com.yu4032.olaunchermod.IndicatorActivityPickerKt$IndicatorActivityControls$1$1", f = "IndicatorActivityPicker.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class IndicatorActivityPickerKt$IndicatorActivityControls$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $component$delegate;
    final /* synthetic */ MutableState<Boolean> $enabled$delegate;
    final /* synthetic */ MutableState<Boolean> $loaded$delegate;
    final /* synthetic */ MutableState<String> $message$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IndicatorActivityPickerKt$IndicatorActivityControls$1$1(MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4, Continuation<? super IndicatorActivityPickerKt$IndicatorActivityControls$1$1> continuation) {
        super(2, continuation);
        this.$loaded$delegate = mutableState;
        this.$message$delegate = mutableState2;
        this.$enabled$delegate = mutableState3;
        this.$component$delegate = mutableState4;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IndicatorActivityPickerKt$IndicatorActivityControls$1$1(this.$loaded$delegate, this.$message$delegate, this.$enabled$delegate, this.$component$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object indicatorActivity;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case RootBridge.$stable /* 0 */:
                ResultKt.throwOnFailure($result);
                if (IndicatorActivityPickerKt.IndicatorActivityControls$lambda$7(this.$loaded$delegate)) {
                    return Unit.INSTANCE;
                }
                this.label = 1;
                indicatorActivity = RootBridge.INSTANCE.readIndicatorActivity((Continuation) this);
                if (indicatorActivity == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                indicatorActivity = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        IndicatorActivityConfig config = (IndicatorActivityConfig) indicatorActivity;
        if (config != null) {
            IndicatorActivityPickerKt.IndicatorActivityControls$lambda$2(this.$enabled$delegate, config.enabled());
            MutableState<String> mutableState = this.$component$delegate;
            String strComponent = config.component();
            Intrinsics.checkNotNullExpressionValue(strComponent, "component(...)");
            mutableState.setValue(strComponent);
            IndicatorActivityPickerKt.IndicatorActivityControls$lambda$8(this.$loaded$delegate, true);
        } else {
            this.$message$delegate.setValue("读取失败，请检查 Root 授权。");
        }
        return Unit.INSTANCE;
    }
}
