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

/* JADX INFO: compiled from: ComposeScreens.kt */
/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
@DebugMetadata(c = "com.yu4032.olaunchermod.ComposeScreensKt$MarginPage$applyNow$1", f = "ComposeScreens.kt", i = {}, l = {291}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class ComposeScreensKt$MarginPage$applyNow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $dirty$delegate;
    final /* synthetic */ DockOffsetConfig $dockSnapshot;
    final /* synthetic */ MutableState<Boolean> $initialLegacyAsymmetric$delegate;
    final /* synthetic */ MutableState<Boolean> $saving$delegate;
    final /* synthetic */ WorkspaceMarginConfig $snapshot;
    final /* synthetic */ MutableState<String> $status$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ComposeScreensKt$MarginPage$applyNow$1(WorkspaceMarginConfig workspaceMarginConfig, DockOffsetConfig dockOffsetConfig, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, Continuation<? super ComposeScreensKt$MarginPage$applyNow$1> continuation) {
        super(2, continuation);
        this.$snapshot = workspaceMarginConfig;
        this.$dockSnapshot = dockOffsetConfig;
        this.$saving$delegate = mutableState;
        this.$status$delegate = mutableState2;
        this.$dirty$delegate = mutableState3;
        this.$initialLegacyAsymmetric$delegate = mutableState4;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComposeScreensKt$MarginPage$applyNow$1(this.$snapshot, this.$dockSnapshot, this.$saving$delegate, this.$status$delegate, this.$dirty$delegate, this.$initialLegacyAsymmetric$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object objSaveLayoutAdjustments;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case RootBridge.$stable /* 0 */:
                ResultKt.throwOnFailure($result);
                RootBridge rootBridge = RootBridge.INSTANCE;
                WorkspaceMarginConfig workspaceMarginConfig = this.$snapshot;
                Intrinsics.checkNotNull(workspaceMarginConfig);
                this.label = 1;
                objSaveLayoutAdjustments = rootBridge.saveLayoutAdjustments(workspaceMarginConfig, this.$dockSnapshot, (Continuation) this);
                if (objSaveLayoutAdjustments == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objSaveLayoutAdjustments = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean ok = ((Boolean) objSaveLayoutAdjustments).booleanValue();
        ComposeScreensKt.MarginPage$lambda$20(this.$saving$delegate, false);
        this.$status$delegate.setValue(ok ? "设置已保存，桌面将重新启动。" : "保存失败，请检查 Root 授权。");
        if (ok) {
            ComposeScreensKt.MarginPage$lambda$14(this.$dirty$delegate, false);
            ComposeScreensKt.MarginPage$lambda$23(this.$initialLegacyAsymmetric$delegate, false);
        }
        return Unit.INSTANCE;
    }
}
