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

/* JADX INFO: compiled from: ComposeScreens.kt */
/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
@DebugMetadata(c = "com.yu4032.olaunchermod.ComposeScreensKt$GridPage$2$1$3$1$1", f = "ComposeScreens.kt", i = {1}, l = {177, 180}, m = "invokeSuspend", n = {"ok"}, s = {"Z$0"}, v = 1)
final class ComposeScreensKt$GridPage$2$1$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $diagnostics$delegate;
    final /* synthetic */ MutableState<Boolean> $keepEmpty$delegate;
    final /* synthetic */ MutableState<String> $message$delegate;
    final /* synthetic */ MutableState<Boolean> $saving$delegate;
    final /* synthetic */ Integer $x;
    final /* synthetic */ Integer $y;
    Object L$0;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ComposeScreensKt$GridPage$2$1$3$1$1(Integer num, Integer num2, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, Continuation<? super ComposeScreensKt$GridPage$2$1$3$1$1> continuation) {
        super(2, continuation);
        this.$x = num;
        this.$y = num2;
        this.$keepEmpty$delegate = mutableState;
        this.$saving$delegate = mutableState2;
        this.$message$delegate = mutableState3;
        this.$diagnostics$delegate = mutableState4;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComposeScreensKt$GridPage$2$1$3$1$1(this.$x, this.$y, this.$keepEmpty$delegate, this.$saving$delegate, this.$message$delegate, this.$diagnostics$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0055  */
    /* JADX WARN: Code duplicated, block: B:14:0x0058  */
    /* JADX WARN: Code duplicated, block: B:17:0x005f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0073 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0074  */
    public final Object invokeSuspend(Object $result) {
        Object objSaveGrid;
        boolean ok;
        String str;
        MutableState<String> mutableState;
        Object objStatus;
        boolean ok2;
        MutableState<String> mutableState2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case RootBridge.$stable /* 0 */:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                objSaveGrid = RootBridge.INSTANCE.saveGrid(this.$x.intValue(), this.$y.intValue(), ComposeScreensKt.GridPage$lambda$7(this.$keepEmpty$delegate), (Continuation) this);
                if (objSaveGrid == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ok = ((Boolean) objSaveGrid).booleanValue();
                ComposeScreensKt.GridPage$lambda$17(this.$saving$delegate, false);
                MutableState<String> mutableState3 = this.$message$delegate;
                if (ok) {
                    str = "已保存，桌面重新启动后生效。";
                } else {
                    str = "保存失败，检查 Root 授权。";
                }
                mutableState3.setValue(str);
                if (ok) {
                    mutableState = this.$diagnostics$delegate;
                    this.L$0 = mutableState;
                    this.Z$0 = ok;
                    this.label = 2;
                    objStatus = RootBridge.INSTANCE.status((Continuation) this);
                    if (objStatus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ok2 = ok;
                    mutableState2 = mutableState;
                    mutableState2.setValue((String) objStatus);
                }
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                objSaveGrid = $result;
                ok = ((Boolean) objSaveGrid).booleanValue();
                ComposeScreensKt.GridPage$lambda$17(this.$saving$delegate, false);
                MutableState<String> mutableState4 = this.$message$delegate;
                if (ok) {
                    str = "已保存，桌面重新启动后生效。";
                } else {
                    str = "保存失败，检查 Root 授权。";
                }
                mutableState4.setValue(str);
                if (ok) {
                    mutableState = this.$diagnostics$delegate;
                    this.L$0 = mutableState;
                    this.Z$0 = ok;
                    this.label = 2;
                    objStatus = RootBridge.INSTANCE.status((Continuation) this);
                    if (objStatus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ok2 = ok;
                    mutableState2 = mutableState;
                    mutableState2.setValue((String) objStatus);
                }
                return Unit.INSTANCE;
            case 2:
                ok2 = this.Z$0;
                mutableState2 = (MutableState) this.L$0;
                ResultKt.throwOnFailure($result);
                objStatus = $result;
                mutableState2.setValue((String) objStatus);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
