package com.yu4032.olaunchermod;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import androidx.compose.runtime.MutableState;
import java.io.File;
import java.util.List;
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

/* JADX INFO: compiled from: IconReplacementScreens.kt */
/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
@DebugMetadata(c = "com.yu4032.olaunchermod.IconReplacementScreensKt$IconReplacementPage$pickImageLauncher$1$1$1", f = "IconReplacementScreens.kt", i = {RootBridge.$stable, RootBridge.$stable, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}, l = {123, 131, 133, 134}, m = "invokeSuspend", n = {"fileName", "tmpFile", "fileName", "tmpFile", "copied", "fileName", "tmpFile", "next", "copied", "installed", "fileName", "tmpFile", "next", "copied", "installed", "saved"}, s = {"L$0", "L$1", "L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "I$1"}, v = 1)
final class IconReplacementScreensKt$IconReplacementPage$pickImageLauncher$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<IconReplacementConfig> $config$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $loaded$delegate;
    final /* synthetic */ PackageManager $pm;
    final /* synthetic */ MutableState<List<IconRuleRow>> $rows$delegate;
    final /* synthetic */ MutableState<String> $status$delegate;
    final /* synthetic */ String $target;
    final /* synthetic */ Uri $uri;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IconReplacementScreensKt$IconReplacementPage$pickImageLauncher$1$1$1(String str, Context context, Uri uri, MutableState<IconReplacementConfig> mutableState, PackageManager packageManager, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<List<IconRuleRow>> mutableState4, MutableState<Boolean> mutableState5, Continuation<? super IconReplacementScreensKt$IconReplacementPage$pickImageLauncher$1$1$1> continuation) {
        super(2, continuation);
        this.$target = str;
        this.$context = context;
        this.$uri = uri;
        this.$config$delegate = mutableState;
        this.$pm = packageManager;
        this.$status$delegate = mutableState2;
        this.$loaded$delegate = mutableState3;
        this.$rows$delegate = mutableState4;
        this.$busy$delegate = mutableState5;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IconReplacementScreensKt$IconReplacementPage$pickImageLauncher$1$1$1(this.$target, this.$context, this.$uri, this.$config$delegate, this.$pm, this.$status$delegate, this.$loaded$delegate, this.$rows$delegate, this.$busy$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:17:0x00d9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x00da  */
    /* JADX WARN: Code duplicated, block: B:21:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:22:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:23:0x00f1 A[PHI: r2 r5 r6
      0x00f1: PHI (r2v8 'fileName' java.lang.String) = (r2v3 'fileName' java.lang.String), (r2v12 'fileName' java.lang.String) binds: [B:14:0x00b3, B:22:0x00ec] A[DONT_GENERATE, DONT_INLINE]
      0x00f1: PHI (r5v5 'tmpFile' java.io.File) = (r5v1 'tmpFile' java.io.File), (r5v8 'tmpFile' java.io.File) binds: [B:14:0x00b3, B:22:0x00ec] A[DONT_GENERATE, DONT_INLINE]
      0x00f1: PHI (r6v11 'copied' boolean) = (r6v7 'copied' boolean), (r6v16 'copied' boolean) binds: [B:14:0x00b3, B:22:0x00ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x0116  */
    /* JADX WARN: Code duplicated, block: B:28:0x013d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0147 A[PHI: r2 r5 r6 r7 r8
      0x0147: PHI (r2v16 int) = (r2v10 int), (r2v17 int) binds: [B:25:0x0114, B:30:0x0144] A[DONT_GENERATE, DONT_INLINE]
      0x0147: PHI (r5v14 'copied' boolean) = (r5v7 'copied' boolean), (r5v15 'copied' boolean) binds: [B:25:0x0114, B:30:0x0144] A[DONT_GENERATE, DONT_INLINE]
      0x0147: PHI (r6v21 'next' com.yu4032.olaunchermod.IconReplacementConfig) =
      (r6v14 'next' com.yu4032.olaunchermod.IconReplacementConfig)
      (r6v22 'next' com.yu4032.olaunchermod.IconReplacementConfig)
     binds: [B:25:0x0114, B:30:0x0144] A[DONT_GENERATE, DONT_INLINE]
      0x0147: PHI (r7v17 'tmpFile' java.io.File) = (r7v9 'tmpFile' java.io.File), (r7v18 'tmpFile' java.io.File) binds: [B:25:0x0114, B:30:0x0144] A[DONT_GENERATE, DONT_INLINE]
      0x0147: PHI (r8v9 'fileName' java.lang.String) = (r8v6 'fileName' java.lang.String), (r8v10 'fileName' java.lang.String) binds: [B:25:0x0114, B:30:0x0144] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x014a  */
    /* JADX WARN: Code duplicated, block: B:36:0x017a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x017b  */
    /* JADX WARN: Code duplicated, block: B:41:0x018f  */
    /* JADX WARN: Code duplicated, block: B:42:0x01ab  */
    public final Object invokeSuspend(Object $result) {
        String fileName;
        File tmpFile;
        Object objWithContext;
        boolean copied;
        Object objInstallIconImage;
        String fileName2;
        boolean installed;
        String fileName3;
        File tmpFile2;
        boolean copied2;
        int i;
        IconReplacementConfig next;
        Object objSaveIconFix;
        int i2;
        int i3;
        boolean saved;
        IconReplacementConfig next2;
        File tmpFile3;
        String fileName4;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case RootBridge.$stable /* 0 */:
                ResultKt.throwOnFailure($result);
                fileName = IconReplacementConfig.safeIconFileName(this.$target);
                tmpFile = new File(this.$context.getCacheDir(), "picked_" + fileName);
                this.L$0 = fileName;
                this.L$1 = tmpFile;
                this.label = 1;
                objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new IconReplacementScreensKt$IconReplacementPage$pickImageLauncher$1$1$1$copied$1(this.$context, this.$uri, tmpFile, null), (Continuation) this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                copied = ((Boolean) objWithContext).booleanValue();
                if (copied) {
                    RootBridge rootBridge = RootBridge.INSTANCE;
                    String absolutePath = tmpFile.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    Intrinsics.checkNotNull(fileName);
                    this.L$0 = fileName;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(tmpFile);
                    this.Z$0 = copied;
                    this.label = 2;
                    objInstallIconImage = rootBridge.installIconImage(absolutePath, fileName, (Continuation) this);
                    if (objInstallIconImage == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    fileName2 = fileName;
                    installed = copied;
                    if (((Boolean) objInstallIconImage).booleanValue()) {
                        tmpFile2 = tmpFile;
                        fileName3 = fileName2;
                        copied2 = installed;
                        i = 1;
                    } else {
                        String str2 = fileName2;
                        copied = installed;
                        fileName = str2;
                        fileName3 = fileName;
                        tmpFile2 = tmpFile;
                        copied2 = copied;
                        i = 0;
                    }
                } else {
                    fileName3 = fileName;
                    tmpFile2 = tmpFile;
                    copied2 = copied;
                    i = 0;
                }
                next = IconReplacementScreensKt.IconReplacementPage$lambda$1(this.$config$delegate).withEntry(this.$target, "iconfix/icons/" + fileName3);
                if (i != 0) {
                    RootBridge rootBridge2 = RootBridge.INSTANCE;
                    Intrinsics.checkNotNull(next);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(fileName3);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(tmpFile2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(next);
                    this.Z$0 = copied2;
                    this.I$0 = i;
                    this.label = 3;
                    objSaveIconFix = rootBridge2.saveIconFix(next, true, (Continuation) this);
                    if (objSaveIconFix == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i2 = ((Boolean) objSaveIconFix).booleanValue() ? 1 : 0;
                }
                if (i2 != 0) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(fileName3);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(tmpFile2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(next);
                    this.Z$0 = copied2;
                    this.I$0 = i;
                    this.I$1 = i2;
                    this.label = 4;
                    if (IconReplacementScreensKt.IconReplacementPage$reloadConfig(this.$pm, this.$context, this.$status$delegate, this.$loaded$delegate, this.$config$delegate, this.$rows$delegate, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i3 = i2;
                    saved = copied2;
                    next2 = next;
                    tmpFile3 = tmpFile2;
                    fileName4 = fileName3;
                    i2 = i3;
                }
                IconReplacementScreensKt.IconReplacementPage$lambda$11(this.$busy$delegate, false);
                MutableState<String> mutableState = this.$status$delegate;
                if (i2 != 0) {
                    str = "已替换 " + this.$target + " 并刷新桌面";
                } else {
                    str = "替换失败，请检查文件权限与 Root 授权。";
                }
                mutableState.setValue(str);
                return Unit.INSTANCE;
            case 1:
                File tmpFile4 = (File) this.L$1;
                String fileName5 = (String) this.L$0;
                ResultKt.throwOnFailure($result);
                tmpFile = tmpFile4;
                fileName = fileName5;
                objWithContext = $result;
                copied = ((Boolean) objWithContext).booleanValue();
                if (copied) {
                    RootBridge rootBridge3 = RootBridge.INSTANCE;
                    String absolutePath2 = tmpFile.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                    Intrinsics.checkNotNull(fileName);
                    this.L$0 = fileName;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(tmpFile);
                    this.Z$0 = copied;
                    this.label = 2;
                    objInstallIconImage = rootBridge3.installIconImage(absolutePath2, fileName, (Continuation) this);
                    if (objInstallIconImage == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    fileName2 = fileName;
                    installed = copied;
                    if (((Boolean) objInstallIconImage).booleanValue()) {
                        tmpFile2 = tmpFile;
                        fileName3 = fileName2;
                        copied2 = installed;
                        i = 1;
                    } else {
                        String str3 = fileName2;
                        copied = installed;
                        fileName = str3;
                        fileName3 = fileName;
                        tmpFile2 = tmpFile;
                        copied2 = copied;
                        i = 0;
                    }
                } else {
                    fileName3 = fileName;
                    tmpFile2 = tmpFile;
                    copied2 = copied;
                    i = 0;
                }
                next = IconReplacementScreensKt.IconReplacementPage$lambda$1(this.$config$delegate).withEntry(this.$target, "iconfix/icons/" + fileName3);
                if (i != 0) {
                    RootBridge rootBridge4 = RootBridge.INSTANCE;
                    Intrinsics.checkNotNull(next);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(fileName3);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(tmpFile2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(next);
                    this.Z$0 = copied2;
                    this.I$0 = i;
                    this.label = 3;
                    objSaveIconFix = rootBridge4.saveIconFix(next, true, (Continuation) this);
                    if (objSaveIconFix == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (((Boolean) objSaveIconFix).booleanValue()) {
                    }
                }
                if (i2 != 0) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(fileName3);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(tmpFile2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(next);
                    this.Z$0 = copied2;
                    this.I$0 = i;
                    this.I$1 = i2;
                    this.label = 4;
                    if (IconReplacementScreensKt.IconReplacementPage$reloadConfig(this.$pm, this.$context, this.$status$delegate, this.$loaded$delegate, this.$config$delegate, this.$rows$delegate, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i3 = i2;
                    saved = copied2;
                    next2 = next;
                    tmpFile3 = tmpFile2;
                    fileName4 = fileName3;
                    i2 = i3;
                }
                IconReplacementScreensKt.IconReplacementPage$lambda$11(this.$busy$delegate, false);
                MutableState<String> mutableState2 = this.$status$delegate;
                if (i2 != 0) {
                    str = "已替换 " + this.$target + " 并刷新桌面";
                } else {
                    str = "替换失败，请检查文件权限与 Root 授权。";
                }
                mutableState2.setValue(str);
                return Unit.INSTANCE;
            case 2:
                installed = this.Z$0;
                tmpFile = (File) this.L$1;
                fileName2 = (String) this.L$0;
                ResultKt.throwOnFailure($result);
                objInstallIconImage = $result;
                if (((Boolean) objInstallIconImage).booleanValue()) {
                    tmpFile2 = tmpFile;
                    fileName3 = fileName2;
                    copied2 = installed;
                    i = 1;
                } else {
                    String str4 = fileName2;
                    copied = installed;
                    fileName = str4;
                    fileName3 = fileName;
                    tmpFile2 = tmpFile;
                    copied2 = copied;
                    i = 0;
                }
                next = IconReplacementScreensKt.IconReplacementPage$lambda$1(this.$config$delegate).withEntry(this.$target, "iconfix/icons/" + fileName3);
                if (i != 0) {
                    RootBridge rootBridge5 = RootBridge.INSTANCE;
                    Intrinsics.checkNotNull(next);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(fileName3);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(tmpFile2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(next);
                    this.Z$0 = copied2;
                    this.I$0 = i;
                    this.label = 3;
                    objSaveIconFix = rootBridge5.saveIconFix(next, true, (Continuation) this);
                    if (objSaveIconFix == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (((Boolean) objSaveIconFix).booleanValue()) {
                    }
                }
                if (i2 != 0) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(fileName3);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(tmpFile2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(next);
                    this.Z$0 = copied2;
                    this.I$0 = i;
                    this.I$1 = i2;
                    this.label = 4;
                    if (IconReplacementScreensKt.IconReplacementPage$reloadConfig(this.$pm, this.$context, this.$status$delegate, this.$loaded$delegate, this.$config$delegate, this.$rows$delegate, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i3 = i2;
                    saved = copied2;
                    next2 = next;
                    tmpFile3 = tmpFile2;
                    fileName4 = fileName3;
                    i2 = i3;
                }
                IconReplacementScreensKt.IconReplacementPage$lambda$11(this.$busy$delegate, false);
                MutableState<String> mutableState3 = this.$status$delegate;
                if (i2 != 0) {
                    str = "已替换 " + this.$target + " 并刷新桌面";
                } else {
                    str = "替换失败，请检查文件权限与 Root 授权。";
                }
                mutableState3.setValue(str);
                return Unit.INSTANCE;
            case 3:
                i = this.I$0;
                copied2 = this.Z$0;
                next = (IconReplacementConfig) this.L$2;
                tmpFile2 = (File) this.L$1;
                fileName3 = (String) this.L$0;
                ResultKt.throwOnFailure($result);
                objSaveIconFix = $result;
                if (((Boolean) objSaveIconFix).booleanValue()) {
                }
                if (i2 != 0) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(fileName3);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(tmpFile2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(next);
                    this.Z$0 = copied2;
                    this.I$0 = i;
                    this.I$1 = i2;
                    this.label = 4;
                    if (IconReplacementScreensKt.IconReplacementPage$reloadConfig(this.$pm, this.$context, this.$status$delegate, this.$loaded$delegate, this.$config$delegate, this.$rows$delegate, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i3 = i2;
                    saved = copied2;
                    next2 = next;
                    tmpFile3 = tmpFile2;
                    fileName4 = fileName3;
                    i2 = i3;
                }
                IconReplacementScreensKt.IconReplacementPage$lambda$11(this.$busy$delegate, false);
                MutableState<String> mutableState4 = this.$status$delegate;
                if (i2 != 0) {
                    str = "已替换 " + this.$target + " 并刷新桌面";
                } else {
                    str = "替换失败，请检查文件权限与 Root 授权。";
                }
                mutableState4.setValue(str);
                return Unit.INSTANCE;
            case 4:
                i3 = this.I$1;
                int i4 = this.I$0;
                saved = this.Z$0;
                next2 = (IconReplacementConfig) this.L$2;
                tmpFile3 = (File) this.L$1;
                fileName4 = (String) this.L$0;
                ResultKt.throwOnFailure($result);
                i2 = i3;
                IconReplacementScreensKt.IconReplacementPage$lambda$11(this.$busy$delegate, false);
                MutableState<String> mutableState5 = this.$status$delegate;
                if (i2 != 0) {
                    str = "已替换 " + this.$target + " 并刷新桌面";
                } else {
                    str = "替换失败，请检查文件权限与 Root 授权。";
                }
                mutableState5.setValue(str);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
