package com.yu4032.olaunchermod;

import androidx.compose.runtime.MutableState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ComposeScreens.kt */
/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
@DebugMetadata(c = "com.yu4032.olaunchermod.ComposeScreensKt$GridPage$1$1", f = "ComposeScreens.kt", i = {1}, l = {128, 137}, m = "invokeSuspend", n = {"saved"}, s = {"L$0"}, v = 1)
final class ComposeScreensKt$GridPage$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $columns$delegate;
    final /* synthetic */ MutableState<String> $diagnostics$delegate;
    final /* synthetic */ MutableState<Boolean> $keepEmpty$delegate;
    final /* synthetic */ MutableState<String> $message$delegate;
    final /* synthetic */ MutableState<String> $rows$delegate;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ComposeScreensKt$GridPage$1$1(MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, Continuation<? super ComposeScreensKt$GridPage$1$1> continuation) {
        super(2, continuation);
        this.$columns$delegate = mutableState;
        this.$rows$delegate = mutableState2;
        this.$keepEmpty$delegate = mutableState3;
        this.$message$delegate = mutableState4;
        this.$diagnostics$delegate = mutableState5;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComposeScreensKt$GridPage$1$1(this.$columns$delegate, this.$rows$delegate, this.$keepEmpty$delegate, this.$message$delegate, this.$diagnostics$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0093  */
    /* JADX WARN: Code duplicated, block: B:21:0x00b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x00b2  */
    public final Object invokeSuspend(Object $result) {
        Object config;
        List saved;
        MutableState<String> mutableState;
        Object objStatus;
        MutableState<String> mutableState2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case RootBridge.$stable /* 0 */:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                config = RootBridge.INSTANCE.readConfig(RootBridge.GRID_FILE, (Continuation) this);
                if (config == coroutine_suspended) {
                    return coroutine_suspended;
                }
                saved = new Regex("\\s+").split((CharSequence) config, 0);
                if (saved.size() < 2 && StringsKt.toIntOrNull((String) saved.get(0)) != null && StringsKt.toIntOrNull((String) saved.get(1)) != null) {
                    this.$columns$delegate.setValue((String) saved.get(0));
                    this.$rows$delegate.setValue((String) saved.get(1));
                    ComposeScreensKt.GridPage$lambda$8(this.$keepEmpty$delegate, true ^ Intrinsics.areEqual(CollectionsKt.getOrNull(saved, 2), "0"));
                    this.$message$delegate.setValue("已读取当前横屏网格");
                } else {
                    this.$message$delegate.setValue("尚无自定义网格配置，显示推荐值");
                }
                mutableState = this.$diagnostics$delegate;
                this.L$0 = SpillingKt.nullOutSpilledVariable(saved);
                this.L$1 = mutableState;
                this.label = 2;
                objStatus = RootBridge.INSTANCE.status((Continuation) this);
                if (objStatus == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableState2 = mutableState;
                mutableState2.setValue((String) objStatus);
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                config = $result;
                saved = new Regex("\\s+").split((CharSequence) config, 0);
                if (saved.size() < 2) {
                    this.$message$delegate.setValue("尚无自定义网格配置，显示推荐值");
                } else {
                    this.$message$delegate.setValue("尚无自定义网格配置，显示推荐值");
                }
                mutableState = this.$diagnostics$delegate;
                this.L$0 = SpillingKt.nullOutSpilledVariable(saved);
                this.L$1 = mutableState;
                this.label = 2;
                objStatus = RootBridge.INSTANCE.status((Continuation) this);
                if (objStatus == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableState2 = mutableState;
                mutableState2.setValue((String) objStatus);
                return Unit.INSTANCE;
            case 2:
                mutableState2 = (MutableState) this.L$1;
                ResultKt.throwOnFailure($result);
                objStatus = $result;
                mutableState2.setValue((String) objStatus);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
