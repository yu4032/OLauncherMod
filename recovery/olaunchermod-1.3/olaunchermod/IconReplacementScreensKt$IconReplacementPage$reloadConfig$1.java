package com.yu4032.olaunchermod;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: IconReplacementScreens.kt */
/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
@Metadata(k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
@DebugMetadata(c = "com.yu4032.olaunchermod.IconReplacementScreensKt", f = "IconReplacementScreens.kt", i = {RootBridge.$stable, RootBridge.$stable, RootBridge.$stable, RootBridge.$stable, RootBridge.$stable, RootBridge.$stable, 1, 1, 1, 1, 1, 1, 1}, l = {97, 104}, m = "IconReplacementPage$reloadConfig", n = {"pm", "context", "status$delegate", "loaded$delegate", "config$delegate", "rows$delegate", "pm", "context", "status$delegate", "loaded$delegate", "config$delegate", "rows$delegate", "loadedCfg"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"}, v = 1)
final class IconReplacementScreensKt$IconReplacementPage$reloadConfig$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    /* synthetic */ Object result;

    IconReplacementScreensKt$IconReplacementPage$reloadConfig$1(Continuation<? super IconReplacementScreensKt$IconReplacementPage$reloadConfig$1> continuation) {
        super(continuation);
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return IconReplacementScreensKt.IconReplacementPage$reloadConfig(null, null, null, null, null, null, (Continuation) this);
    }
}
