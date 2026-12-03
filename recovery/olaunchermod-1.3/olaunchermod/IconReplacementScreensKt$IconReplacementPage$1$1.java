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
@DebugMetadata(c = "com.yu4032.olaunchermod.IconReplacementScreensKt$IconReplacementPage$1$1", f = "IconReplacementScreens.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class IconReplacementScreensKt$IconReplacementPage$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<IconReplacementConfig> $config$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $loaded$delegate;
    final /* synthetic */ PackageManager $pm;
    final /* synthetic */ MutableState<List<IconRuleRow>> $rows$delegate;
    final /* synthetic */ MutableState<String> $status$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IconReplacementScreensKt$IconReplacementPage$1$1(PackageManager packageManager, Context context, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<IconReplacementConfig> mutableState3, MutableState<List<IconRuleRow>> mutableState4, Continuation<? super IconReplacementScreensKt$IconReplacementPage$1$1> continuation) {
        super(2, continuation);
        this.$pm = packageManager;
        this.$context = context;
        this.$status$delegate = mutableState;
        this.$loaded$delegate = mutableState2;
        this.$config$delegate = mutableState3;
        this.$rows$delegate = mutableState4;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IconReplacementScreensKt$IconReplacementPage$1$1(this.$pm, this.$context, this.$status$delegate, this.$loaded$delegate, this.$config$delegate, this.$rows$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case RootBridge.$stable /* 0 */:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (IconReplacementScreensKt.IconReplacementPage$reloadConfig(this.$pm, this.$context, this.$status$delegate, this.$loaded$delegate, this.$config$delegate, this.$rows$delegate, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
