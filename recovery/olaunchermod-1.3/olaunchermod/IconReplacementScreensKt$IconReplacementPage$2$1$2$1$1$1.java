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

/* JADX INFO: compiled from: IconReplacementScreens.kt */
/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
@DebugMetadata(c = "com.yu4032.olaunchermod.IconReplacementScreensKt$IconReplacementPage$2$1$2$1$1$1", f = "IconReplacementScreens.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class IconReplacementScreensKt$IconReplacementPage$2$1$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<String> $status$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IconReplacementScreensKt$IconReplacementPage$2$1$2$1$1$1(MutableState<Boolean> mutableState, MutableState<String> mutableState2, Continuation<? super IconReplacementScreensKt$IconReplacementPage$2$1$2$1$1$1> continuation) {
        super(2, continuation);
        this.$busy$delegate = mutableState;
        this.$status$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IconReplacementScreensKt$IconReplacementPage$2$1$2$1$1$1(this.$busy$delegate, this.$status$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object objRefreshLauncherIcons;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case RootBridge.$stable /* 0 */:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                objRefreshLauncherIcons = RootBridge.INSTANCE.refreshLauncherIcons((Continuation) this);
                if (objRefreshLauncherIcons == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objRefreshLauncherIcons = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean ok = ((Boolean) objRefreshLauncherIcons).booleanValue();
        IconReplacementScreensKt.IconReplacementPage$lambda$11(this.$busy$delegate, false);
        this.$status$delegate.setValue(ok ? "已清理图标缓存并重启桌面" : "刷新失败，请检查 Root 授权。");
        return Unit.INSTANCE;
    }
}
