package com.yu4032.olaunchermod;

import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import androidx.compose.runtime.MutableState;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: IndicatorActivityPicker.kt */
/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
@DebugMetadata(c = "com.yu4032.olaunchermod.IndicatorActivityPickerKt$IndicatorActivityControls$2$1", f = "IndicatorActivityPicker.kt", i = {RootBridge.$stable}, l = {70}, m = "invokeSuspend", n = {"name"}, s = {"L$0"}, v = 1)
final class IndicatorActivityPickerKt$IndicatorActivityControls$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $component$delegate;
    final /* synthetic */ PackageManager $pm;
    final /* synthetic */ MutableState<String> $selectedLabel$delegate;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IndicatorActivityPickerKt$IndicatorActivityControls$2$1(MutableState<String> mutableState, PackageManager packageManager, MutableState<String> mutableState2, Continuation<? super IndicatorActivityPickerKt$IndicatorActivityControls$2$1> continuation) {
        super(2, continuation);
        this.$component$delegate = mutableState;
        this.$pm = packageManager;
        this.$selectedLabel$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IndicatorActivityPickerKt$IndicatorActivityControls$2$1(this.$component$delegate, this.$pm, this.$selectedLabel$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object objWithContext;
        MutableState<String> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case RootBridge.$stable /* 0 */:
                ResultKt.throwOnFailure($result);
                ComponentName name = ComponentName.unflattenFromString(IndicatorActivityPickerKt.IndicatorActivityControls$lambda$4(this.$component$delegate));
                if (name != null) {
                    MutableState<String> mutableState2 = this.$selectedLabel$delegate;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(name);
                    this.L$1 = mutableState2;
                    this.label = 1;
                    objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$pm, name, null), (Continuation) this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutableState = mutableState2;
                    mutableState.setValue((String) objWithContext);
                }
                return Unit.INSTANCE;
            case 1:
                mutableState = (MutableState) this.L$1;
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                mutableState.setValue((String) objWithContext);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.yu4032.olaunchermod.IndicatorActivityPickerKt$IndicatorActivityControls$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: IndicatorActivityPicker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
    @DebugMetadata(c = "com.yu4032.olaunchermod.IndicatorActivityPickerKt$IndicatorActivityControls$2$1$1", f = "IndicatorActivityPicker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ ComponentName $name;
        final /* synthetic */ PackageManager $pm;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(PackageManager packageManager, ComponentName componentName, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$pm = packageManager;
            this.$name = componentName;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$pm, this.$name, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case RootBridge.$stable /* 0 */:
                    ResultKt.throwOnFailure($result);
                    try {
                        ActivityInfo info = this.$pm.getActivityInfo(this.$name, 0);
                        Intrinsics.checkNotNullExpressionValue(info, "getActivityInfo(...)");
                        return ((Object) info.applicationInfo.loadLabel(this.$pm)) + " · " + ((Object) info.loadLabel(this.$pm));
                    } catch (PackageManager.NameNotFoundException e) {
                        return "";
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
