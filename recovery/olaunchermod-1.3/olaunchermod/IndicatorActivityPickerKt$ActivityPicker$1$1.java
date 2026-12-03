package com.yu4032.olaunchermod;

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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: IndicatorActivityPicker.kt */
/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
@DebugMetadata(c = "com.yu4032.olaunchermod.IndicatorActivityPickerKt$ActivityPicker$1$1", f = "IndicatorActivityPicker.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class IndicatorActivityPickerKt$ActivityPicker$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<List<ActivityChoice>> $choices$delegate;
    final /* synthetic */ PackageManager $pm;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IndicatorActivityPickerKt$ActivityPicker$1$1(PackageManager packageManager, MutableState<List<ActivityChoice>> mutableState, Continuation<? super IndicatorActivityPickerKt$ActivityPicker$1$1> continuation) {
        super(2, continuation);
        this.$pm = packageManager;
        this.$choices$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IndicatorActivityPickerKt$ActivityPicker$1$1(this.$pm, this.$choices$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.yu4032.olaunchermod.IndicatorActivityPickerKt$ActivityPicker$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: IndicatorActivityPicker.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/yu4032/olaunchermod/ActivityChoice;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
    @DebugMetadata(c = "com.yu4032.olaunchermod.IndicatorActivityPickerKt$ActivityPicker$1$1$1", f = "IndicatorActivityPicker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends ActivityChoice>>, Object> {
        final /* synthetic */ PackageManager $pm;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(PackageManager packageManager, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$pm = packageManager;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$pm, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<ActivityChoice>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case RootBridge.$stable /* 0 */:
                    ResultKt.throwOnFailure($result);
                    return IndicatorActivityPickerKt.installedActivities(this.$pm);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object invokeSuspend(Object $result) {
        Object objWithContext;
        MutableState<List<ActivityChoice>> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case RootBridge.$stable /* 0 */:
                ResultKt.throwOnFailure($result);
                MutableState<List<ActivityChoice>> mutableState2 = this.$choices$delegate;
                this.L$0 = mutableState2;
                this.label = 1;
                objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$pm, null), (Continuation) this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableState = mutableState2;
                break;
                break;
            case 1:
                mutableState = (MutableState) this.L$0;
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        mutableState.setValue((List) objWithContext);
        return Unit.INSTANCE;
    }
}
