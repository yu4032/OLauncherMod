package com.yu4032.olaunchermod;

import android.content.pm.PackageManager;
import kotlin.Metadata;
import kotlin.Result;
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
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
@DebugMetadata(c = "com.yu4032.olaunchermod.IconReplacementScreensKt$buildRuleRows$label$1", f = "IconReplacementScreens.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class IconReplacementScreensKt$buildRuleRows$label$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ PackageManager $pm;
    final /* synthetic */ String $targetPkg;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IconReplacementScreensKt$buildRuleRows$label$1(String str, PackageManager packageManager, Continuation<? super IconReplacementScreensKt$buildRuleRows$label$1> continuation) {
        super(2, continuation);
        this.$targetPkg = str;
        this.$pm = packageManager;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> iconReplacementScreensKt$buildRuleRows$label$1 = new IconReplacementScreensKt$buildRuleRows$label$1(this.$targetPkg, this.$pm, continuation);
        iconReplacementScreensKt$buildRuleRows$label$1.L$0 = obj;
        return iconReplacementScreensKt$buildRuleRows$label$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object obj;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case RootBridge.$stable /* 0 */:
                ResultKt.throwOnFailure($result);
                PackageManager packageManager = this.$pm;
                String str = this.$targetPkg;
                try {
                    Result.Companion companion = Result.Companion;
                    obj = Result.constructor-impl(packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, 0)).toString());
                    break;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                return Result.isFailure-impl(obj) ? this.$targetPkg : obj;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
