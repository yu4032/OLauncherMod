package com.yu4032.olaunchermod;

import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/drawable/Drawable;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
@DebugMetadata(c = "com.yu4032.olaunchermod.IconReplacementScreensKt$buildRuleRows$d$1", f = "IconReplacementScreens.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class IconReplacementScreensKt$buildRuleRows$d$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Drawable>, Object> {
    final /* synthetic */ PackageManager $pm;
    final /* synthetic */ String $srcPkg;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IconReplacementScreensKt$buildRuleRows$d$1(PackageManager packageManager, String str, Continuation<? super IconReplacementScreensKt$buildRuleRows$d$1> continuation) {
        super(2, continuation);
        this.$pm = packageManager;
        this.$srcPkg = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> iconReplacementScreensKt$buildRuleRows$d$1 = new IconReplacementScreensKt$buildRuleRows$d$1(this.$pm, this.$srcPkg, continuation);
        iconReplacementScreensKt$buildRuleRows$d$1.L$0 = obj;
        return iconReplacementScreensKt$buildRuleRows$d$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Drawable> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object obj;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case RootBridge.$stable /* 0 */:
                ResultKt.throwOnFailure($result);
                PackageManager packageManager = this.$pm;
                String str = this.$srcPkg;
                try {
                    Result.Companion companion = Result.Companion;
                    obj = Result.constructor-impl(packageManager.getApplicationIcon(str));
                    break;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj)) {
                    return null;
                }
                return obj;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
