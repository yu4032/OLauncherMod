package com.yu4032.olaunchermod;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: IconReplacementScreens.kt */
/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
@DebugMetadata(c = "com.yu4032.olaunchermod.IconReplacementScreensKt$IconReplacementPage$pickImageLauncher$1$1$1$copied$1", f = "IconReplacementScreens.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class IconReplacementScreensKt$IconReplacementPage$pickImageLauncher$1$1$1$copied$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ File $tmpFile;
    final /* synthetic */ Uri $uri;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IconReplacementScreensKt$IconReplacementPage$pickImageLauncher$1$1$1$copied$1(Context context, Uri uri, File file, Continuation<? super IconReplacementScreensKt$IconReplacementPage$pickImageLauncher$1$1$1$copied$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
        this.$tmpFile = file;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> iconReplacementScreensKt$IconReplacementPage$pickImageLauncher$1$1$1$copied$1 = new IconReplacementScreensKt$IconReplacementPage$pickImageLauncher$1$1$1$copied$1(this.$context, this.$uri, this.$tmpFile, continuation);
        iconReplacementScreensKt$IconReplacementPage$pickImageLauncher$1$1$1$copied$1.L$0 = obj;
        return iconReplacementScreensKt$IconReplacementPage$pickImageLauncher$1$1$1$copied$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object obj;
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case RootBridge.$stable /* 0 */:
                ResultKt.throwOnFailure($result);
                Context context = this.$context;
                Uri uri = this.$uri;
                File file = this.$tmpFile;
                try {
                    Result.Companion companion = Result.Companion;
                    InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                    if (inputStreamOpenInputStream != null) {
                        InputStream inputStream = inputStreamOpenInputStream;
                        try {
                            InputStream inputStream2 = inputStream;
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            try {
                                ByteStreamsKt.copyTo$default(inputStream2, fileOutputStream, 0, 2, (Object) null);
                                CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                                CloseableKt.closeFinally(inputStream, (Throwable) null);
                                z = true;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    CloseableKt.closeFinally(fileOutputStream, th);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                CloseableKt.closeFinally(inputStream, th3);
                                throw th4;
                            }
                        }
                    } else {
                        z = false;
                    }
                    obj = Result.constructor-impl(Boxing.boxBoolean(z));
                } catch (Throwable th5) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th5));
                }
                return Result.isFailure-impl(obj) ? Boxing.boxBoolean(false) : obj;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
