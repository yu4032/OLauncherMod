package com.yu4032.olaunchermod;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: RootBridge.kt */
/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001BB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005H\u0002J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0013J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0013J8\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010 H\u0086@¢\u0006\u0002\u0010!J\u0016\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020 H\u0086@¢\u0006\u0002\u0010$J\u0010\u0010%\u001a\u0004\u0018\u00010&H\u0086@¢\u0006\u0002\u0010!J \u0010'\u001a\u00020\u00192\u0006\u0010#\u001a\u00020&2\b\b\u0002\u0010\u001d\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010(J\u001e\u0010)\u001a\u00020\u00192\u0006\u0010*\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010+J\u0016\u0010,\u001a\u00020-2\u0006\u0010\u0016\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0013J\u000e\u0010.\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010!J\u000e\u0010/\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010!J\u001e\u00100\u001a\u00020\u00192\u0006\u00101\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010+J&\u00103\u001a\u00020\u00192\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u00108J\u0016\u00109\u001a\u00020\u00192\u0006\u0010#\u001a\u00020:H\u0086@¢\u0006\u0002\u0010;J \u0010<\u001a\u00020\u00192\u0006\u0010=\u001a\u00020:2\b\u0010>\u001a\u0004\u0018\u00010?H\u0086@¢\u0006\u0002\u0010@J\u000e\u0010A\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/yu4032/olaunchermod/RootBridge;", "", "<init>", "()V", "DE_BASE", "", "DE_DIR", "CE_BASE", "CE_DIR", "DIR", "GRID_FILE", "MARGINS_FILE", "DOCK_FILE", "INDICATOR_FILE", "execute", "Lcom/yu4032/olaunchermod/RootBridge$Result;", "command", "readChecked", "path", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "read", "readConfigChecked", "fileName", "readConfig", "writeConfig", "", "content", "clearStatusFiles", "", "restartLauncher", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readIndicatorActivity", "Lcom/yu4032/olaunchermod/IndicatorActivityConfig;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveIndicatorActivity", "config", "(Lcom/yu4032/olaunchermod/IndicatorActivityConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readIconFix", "Lcom/yu4032/olaunchermod/IconReplacementConfig;", "saveIconFix", "(Lcom/yu4032/olaunchermod/IconReplacementConfig;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "installIconImage", "srcPath", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeIconImage", "", "clearAllIconFix", "refreshLauncherIcons", "exportIconPreview", "spec", "dstPath", "saveGrid", "columns", "", "rows", "keepEmpty", "(IIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveMargins", "Lcom/yu4032/olaunchermod/WorkspaceMarginConfig;", "(Lcom/yu4032/olaunchermod/WorkspaceMarginConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveLayoutAdjustments", "margins", "dockOffset", "Lcom/yu4032/olaunchermod/DockOffsetConfig;", "(Lcom/yu4032/olaunchermod/WorkspaceMarginConfig;Lcom/yu4032/olaunchermod/DockOffsetConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "status", "Result", "OLauncherMod_debug"}, k = 1, mv = {2, 2, RootBridge.$stable}, xi = 48)
public final class RootBridge {
    public static final int $stable = 0;
    private static final String CE_BASE = "/data/user/0/com.android.launcher";
    private static final String CE_DIR = "/data/user/0/com.android.launcher/files";
    private static final String DE_BASE = "/data/user_de/0/com.android.launcher";
    private static final String DE_DIR = "/data/user_de/0/com.android.launcher/files";
    public static final String DIR = "/storage/emulated/0/Android/data/com.android.launcher/files";
    public static final String DOCK_FILE = "launcher_dock_offset";
    public static final String GRID_FILE = "launcher_grid";
    private static final String INDICATOR_FILE = "launcher_indicator_activity";
    public static final RootBridge INSTANCE = new RootBridge();
    public static final String MARGINS_FILE = "launcher_workspace_margins";

    /* JADX INFO: renamed from: com.yu4032.olaunchermod.RootBridge$read$1, reason: invalid class name */
    /* JADX INFO: compiled from: RootBridge.kt */
    @Metadata(k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
    @DebugMetadata(c = "com.yu4032.olaunchermod.RootBridge", f = "RootBridge.kt", i = {RootBridge.$stable}, l = {42}, m = "read", n = {"path"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RootBridge.this.read(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.yu4032.olaunchermod.RootBridge$readConfig$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RootBridge.kt */
    @Metadata(k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
    @DebugMetadata(c = "com.yu4032.olaunchermod.RootBridge", f = "RootBridge.kt", i = {RootBridge.$stable}, l = {63}, m = "readConfig", n = {"fileName"}, s = {"L$0"}, v = 1)
    static final class C00031 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00031(Continuation<? super C00031> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RootBridge.this.readConfig(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.yu4032.olaunchermod.RootBridge$readIndicatorActivity$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RootBridge.kt */
    @Metadata(k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
    @DebugMetadata(c = "com.yu4032.olaunchermod.RootBridge", f = "RootBridge.kt", i = {}, l = {119}, m = "readIndicatorActivity", n = {}, s = {}, v = 1)
    static final class C00061 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00061(Continuation<? super C00061> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RootBridge.this.readIndicatorActivity((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.yu4032.olaunchermod.RootBridge$saveLayoutAdjustments$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RootBridge.kt */
    @Metadata(k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
    @DebugMetadata(c = "com.yu4032.olaunchermod.RootBridge", f = "RootBridge.kt", i = {RootBridge.$stable, RootBridge.$stable, RootBridge.$stable, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {289, 298, 304}, m = "saveLayoutAdjustments", n = {"margins", "dockOffset", "marginContent", "margins", "dockOffset", "marginContent", "dockContent", "margins", "dockOffset", "marginContent", "dockContent", "okMargins"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "Z$0"}, v = 1)
    static final class C00101 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00101(Continuation<? super C00101> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RootBridge.this.saveLayoutAdjustments(null, null, (Continuation) this);
        }
    }

    private RootBridge() {
    }

    /* JADX INFO: compiled from: RootBridge.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/yu4032/olaunchermod/RootBridge$Result;", "", "ok", "", "text", "", "<init>", "(ZLjava/lang/String;)V", "getOk", "()Z", "getText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "OLauncherMod_debug"}, k = 1, mv = {2, 2, RootBridge.$stable}, xi = 48)
    public static final /* data */ class Result {
        public static final int $stable = 0;
        private final boolean ok;
        private final String text;

        public static /* synthetic */ Result copy$default(Result result, boolean z, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                z = result.ok;
            }
            if ((i & 2) != 0) {
                str = result.text;
            }
            return result.copy(z, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getOk() {
            return this.ok;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final Result copy(boolean ok, String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Result(ok, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return this.ok == result.ok && Intrinsics.areEqual(this.text, result.text);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.ok) * 31) + this.text.hashCode();
        }

        public String toString() {
            return "Result(ok=" + this.ok + ", text=" + this.text + ")";
        }

        public Result(boolean ok, String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.ok = ok;
            this.text = text;
        }

        public final boolean getOk() {
            return this.ok;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Result execute(String command) {
        Process process = null;
        try {
            try {
                boolean z = true;
                Process process2 = new ProcessBuilder("su", "-M", "-c", command).redirectErrorStream(true).start();
                InputStream inputStream = process2.getInputStream();
                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                try {
                    String output = TextStreamsKt.readText(bufferedReader);
                    CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                    if (process2.waitFor() != 0) {
                        z = false;
                    }
                    Result result = new Result(z, StringsKt.trim(output).toString());
                    if (process2 == null) {
                        return result;
                    }
                    process2.destroy();
                    return result;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (Exception error) {
                String message = error.getMessage();
                if (message == null) {
                    message = "";
                }
                Result result2 = new Result(false, message);
                if (0 != 0) {
                    process.destroy();
                }
                return result2;
            }
        } catch (Throwable th3) {
            if (0 != 0) {
                process.destroy();
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: com.yu4032.olaunchermod.RootBridge$readChecked$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RootBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
    @DebugMetadata(c = "com.yu4032.olaunchermod.RootBridge$readChecked$2", f = "RootBridge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00022 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $path;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00022(String str, Continuation<? super C00022> continuation) {
            super(2, continuation);
            this.$path = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00022(this.$path, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case RootBridge.$stable /* 0 */:
                    ResultKt.throwOnFailure($result);
                    Result uid = RootBridge.INSTANCE.execute("id -u");
                    if (!uid.getOk() || !Intrinsics.areEqual(uid.getText(), "0")) {
                        return null;
                    }
                    Result result = RootBridge.INSTANCE.execute("if [ -f '" + this.$path + "' ]; then cat '" + this.$path + "'; fi");
                    if (result.getOk()) {
                        return result.getText();
                    }
                    return null;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object readChecked(String path, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C00022(path, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object read(String path, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        Object checked;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case $stable /* 0 */:
                ResultKt.throwOnFailure($result);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(path);
                anonymousClass1.label = 1;
                checked = readChecked(path, anonymousClass1);
                if (checked == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                checked = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str = (String) checked;
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: com.yu4032.olaunchermod.RootBridge$readConfigChecked$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RootBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
    @DebugMetadata(c = "com.yu4032.olaunchermod.RootBridge$readConfigChecked$2", f = "RootBridge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00042 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $fileName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00042(String str, Continuation<? super C00042> continuation) {
            super(2, continuation);
            this.$fileName = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00042(this.$fileName, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case RootBridge.$stable /* 0 */:
                    ResultKt.throwOnFailure($result);
                    if (new Regex("[A-Za-z0-9._-]+").matches(this.$fileName)) {
                        Result uid = RootBridge.INSTANCE.execute("id -u");
                        if (!uid.getOk() || !Intrinsics.areEqual(uid.getText(), "0")) {
                            return null;
                        }
                        Result result = RootBridge.INSTANCE.execute(StringsKt.trimIndent("\n            for p in '/data/user_de/0/com.android.launcher/files/" + this.$fileName + "' '/data/user/0/com.android.launcher/files/" + this.$fileName + "' '/storage/emulated/0/Android/data/com.android.launcher/files/" + this.$fileName + "'; do\n                if [ -f \"$p\" ]; then\n                    cat \"$p\"\n                    exit 0\n                fi\n            done\n        "));
                        if (result.getOk()) {
                            return result.getText();
                        }
                        return null;
                    }
                    throw new IllegalArgumentException("Failed requirement.".toString());
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object readConfigChecked(String fileName, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C00042(fileName, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object readConfig(String fileName, Continuation<? super String> continuation) {
        C00031 c00031;
        Object configChecked;
        if (continuation instanceof C00031) {
            c00031 = (C00031) continuation;
            if ((c00031.label & Integer.MIN_VALUE) != 0) {
                c00031.label -= Integer.MIN_VALUE;
            } else {
                c00031 = new C00031(continuation);
            }
        } else {
            c00031 = new C00031(continuation);
        }
        Object $result = c00031.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00031.label) {
            case $stable /* 0 */:
                ResultKt.throwOnFailure($result);
                c00031.L$0 = SpillingKt.nullOutSpilledVariable(fileName);
                c00031.label = 1;
                configChecked = readConfigChecked(fileName, c00031);
                if (configChecked == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                configChecked = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str = (String) configChecked;
        return str == null ? "" : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object writeConfig$default(RootBridge rootBridge, String str, String str2, List list, boolean z, Continuation continuation, int i, Object obj) {
        List listEmptyList;
        boolean z2;
        if ((i & 4) == 0) {
            listEmptyList = list;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        if ((i & 8) == 0) {
            z2 = z;
        } else {
            z2 = true;
        }
        return rootBridge.writeConfig(str, str2, listEmptyList, z2, continuation);
    }

    /* JADX INFO: renamed from: com.yu4032.olaunchermod.RootBridge$writeConfig$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RootBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
    @DebugMetadata(c = "com.yu4032.olaunchermod.RootBridge$writeConfig$2", f = "RootBridge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00122 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ List<String> $clearStatusFiles;
        final /* synthetic */ String $content;
        final /* synthetic */ String $fileName;
        final /* synthetic */ boolean $restartLauncher;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00122(String str, String str2, List<String> list, boolean z, Continuation<? super C00122> continuation) {
            super(2, continuation);
            this.$fileName = str;
            this.$content = str2;
            this.$clearStatusFiles = list;
            this.$restartLauncher = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00122(this.$fileName, this.$content, this.$clearStatusFiles, this.$restartLauncher, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            String rmStatus;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case RootBridge.$stable /* 0 */:
                    ResultKt.throwOnFailure($result);
                    if (!new Regex("[A-Za-z0-9._-]+").matches(this.$fileName)) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    if (StringsKt.contains$default(this.$content, '\'', false, 2, (Object) null)) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    if (this.$clearStatusFiles.isEmpty()) {
                        rmStatus = "";
                    } else {
                        rmStatus = "rm -f " + CollectionsKt.joinToString$default(this.$clearStatusFiles, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.yu4032.olaunchermod.RootBridge$writeConfig$2$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return RootBridge.C00122.invokeSuspend$lambda$0((String) obj);
                            }
                        }, 30, (Object) null) + " || true";
                    }
                    String restartCmd = this.$restartLauncher ? "am force-stop com.android.launcher" : "";
                    return Boxing.boxBoolean(RootBridge.INSTANCE.execute(StringsKt.trimIndent("\n            write_internal() {\n                base=\"$1\"\n                dir=\"$2\"\n                target=\"$dir/" + this.$fileName + "\"\n                if [ ! -d \"$base\" ]; then return 1; fi\n                mkdir -p \"$dir\" || return 1\n                tmp=$(mktemp \"$dir/." + this.$fileName + ".XXXXXX\") || return 1\n                printf '%s\\n' '" + this.$content + "' > \"$tmp\" || { rm -f \"$tmp\"; return 1; }\n                chmod 755 \"$dir\" 2>/dev/null || true\n                chmod 644 \"$tmp\" || { rm -f \"$tmp\"; return 1; }\n                owner=$(stat -c '%u:%g' \"$base\" 2>/dev/null || true)\n                ctx=$(stat -c '%C' \"$base\" 2>/dev/null || true)\n                if [ -n \"$owner\" ]; then chown \"$owner\" \"$dir\" \"$tmp\" 2>/dev/null || true; fi\n                if [ -n \"$ctx\" ] && [ \"$ctx\" != \"?\" ]; then\n                    chcon \"$ctx\" \"$dir\" \"$tmp\" 2>/dev/null || restorecon \"$dir\" \"$tmp\" 2>/dev/null || true\n                else\n                    restorecon \"$dir\" \"$tmp\" 2>/dev/null || true\n                fi\n                mv -f \"$tmp\" \"$target\" || { rm -f \"$tmp\"; return 1; }\n                return 0\n            }\n            write_external() {\n                mkdir -p '/storage/emulated/0/Android/data/com.android.launcher/files' || return 1\n                tmp=$(mktemp '/storage/emulated/0/Android/data/com.android.launcher/files/." + this.$fileName + ".XXXXXX') || return 1\n                printf '%s\\n' '" + this.$content + "' > \"$tmp\" || { rm -f \"$tmp\"; return 1; }\n                chmod 644 \"$tmp\" || { rm -f \"$tmp\"; return 1; }\n                mv -f \"$tmp\" '/storage/emulated/0/Android/data/com.android.launcher/files/" + this.$fileName + "' || { rm -f \"$tmp\"; return 1; }\n                return 0\n            }\n            de_ok=0; ce_ok=0; ext_ok=0\n            if write_internal '/data/user_de/0/com.android.launcher' '/data/user_de/0/com.android.launcher/files'; then de_ok=1; fi\n            if write_internal '/data/user/0/com.android.launcher' '/data/user/0/com.android.launcher/files'; then ce_ok=1; fi\n            if write_external; then ext_ok=1; fi\n            if [ -d '/data/user_de/0/com.android.launcher' ] && [ \"$de_ok\" -ne 1 ]; then exit 1; fi\n            if [ \"$de_ok\" -ne 1 ] && [ \"$ce_ok\" -ne 1 ] && [ \"$ext_ok\" -ne 1 ]; then exit 1; fi\n            " + rmStatus + "\n            " + restartCmd + "\n        ")).getOk());
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$0(String it) {
            return "'/storage/emulated/0/Android/data/com.android.launcher/files/" + it + "'";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object writeConfig(String fileName, String content, List<String> list, boolean restartLauncher, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C00122(fileName, content, list, restartLauncher, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object readIndicatorActivity(Continuation<? super IndicatorActivityConfig> continuation) {
        C00061 c00061;
        Object configChecked;
        if (continuation instanceof C00061) {
            c00061 = (C00061) continuation;
            if ((c00061.label & Integer.MIN_VALUE) != 0) {
                c00061.label -= Integer.MIN_VALUE;
            } else {
                c00061 = new C00061(continuation);
            }
        } else {
            c00061 = new C00061(continuation);
        }
        Object $result = c00061.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00061.label) {
            case $stable /* 0 */:
                ResultKt.throwOnFailure($result);
                c00061.label = 1;
                configChecked = readConfigChecked(INDICATOR_FILE, c00061);
                if (configChecked == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                configChecked = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str = (String) configChecked;
        if (str != null) {
            return IndicatorActivityConfig.parse(str);
        }
        return null;
    }

    public final Object saveIndicatorActivity(IndicatorActivityConfig config, Continuation<? super Boolean> continuation) {
        String strSerialize = config.serialize();
        Intrinsics.checkNotNullExpressionValue(strSerialize, "serialize(...)");
        return writeConfig$default(this, INDICATOR_FILE, strSerialize, null, false, continuation, 12, null);
    }

    /* JADX INFO: renamed from: com.yu4032.olaunchermod.RootBridge$readIconFix$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RootBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/yu4032/olaunchermod/IconReplacementConfig;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
    @DebugMetadata(c = "com.yu4032.olaunchermod.RootBridge$readIconFix$2", f = "RootBridge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00052 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super IconReplacementConfig>, Object> {
        int label;

        C00052(Continuation<? super C00052> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00052(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super IconReplacementConfig> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case RootBridge.$stable /* 0 */:
                    ResultKt.throwOnFailure($result);
                    Result uid = RootBridge.INSTANCE.execute("id -u");
                    if (!uid.getOk() || !Intrinsics.areEqual(uid.getText(), "0")) {
                        return null;
                    }
                    Result res = RootBridge.INSTANCE.execute("for p in '/data/user_de/0/com.android.launcher/files/iconfix/iconfix.conf' '/data/user/0/com.android.launcher/files/iconfix/iconfix.conf' '/storage/emulated/0/Android/data/com.android.launcher/files/iconfix/iconfix.conf' '/data/adb/iconfix.conf'; do\n    if [ -f \"$p\" ]; then\n        cat \"$p\"\n        exit 0\n    fi\ndone");
                    if (res.getOk()) {
                        return IconReplacementConfig.parse(res.getText());
                    }
                    return null;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object readIconFix(Continuation<? super IconReplacementConfig> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C00052(null), continuation);
    }

    /* JADX INFO: renamed from: com.yu4032.olaunchermod.RootBridge$saveIconFix$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RootBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
    @DebugMetadata(c = "com.yu4032.olaunchermod.RootBridge$saveIconFix$2", f = "RootBridge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00092 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ IconReplacementConfig $config;
        final /* synthetic */ boolean $restartLauncher;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00092(IconReplacementConfig iconReplacementConfig, boolean z, Continuation<? super C00092> continuation) {
            super(2, continuation);
            this.$config = iconReplacementConfig;
            this.$restartLauncher = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00092(this.$config, this.$restartLauncher, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            String restartCmd;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case RootBridge.$stable /* 0 */:
                    ResultKt.throwOnFailure($result);
                    String content = this.$config.serialize();
                    Intrinsics.checkNotNull(content);
                    if (StringsKt.contains$default(content, '\'', false, 2, (Object) null)) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    if (this.$restartLauncher) {
                        restartCmd = "rm -f '/data/user_de/0/com.android.launcher/databases/app_icons.db'* 2>/dev/null || true\nam force-stop com.android.launcher";
                    } else {
                        restartCmd = "";
                    }
                    return Boxing.boxBoolean(RootBridge.INSTANCE.execute(StringsKt.trimIndent("\n                write_conf() {\n                    base=\"$1\"\n                    dir=\"$2/iconfix\"\n                    target=\"$dir/iconfix.conf\"\n                    if [ ! -d \"$base\" ]; then return 1; fi\n                    mkdir -p \"$dir\" \"$dir/icons\" || return 1\n                    tmp=$(mktemp \"$dir/.iconfix.conf.XXXXXX\") || return 1\n                    printf '%s' '" + content + "' > \"$tmp\" || { rm -f \"$tmp\"; return 1; }\n                    chmod 755 \"$dir\" \"$dir/icons\" 2>/dev/null || true\n                    chmod 644 \"$tmp\" || { rm -f \"$tmp\"; return 1; }\n                    owner=$(stat -c '%u:%g' \"$base\" 2>/dev/null || true)\n                    ctx=$(stat -c '%C' \"$base\" 2>/dev/null || true)\n                    if [ -n \"$owner\" ]; then chown -R \"$owner\" \"$dir\" 2>/dev/null || true; fi\n                    if [ -n \"$ctx\" ] && [ \"$ctx\" != \"?\" ]; then\n                        chcon -R \"$ctx\" \"$dir\" 2>/dev/null || restorecon -R \"$dir\" 2>/dev/null || true\n                    else\n                        restorecon -R \"$dir\" 2>/dev/null || true\n                    fi\n                    mv -f \"$tmp\" \"$target\" || { rm -f \"$tmp\"; return 1; }\n                    return 0\n                }\n                write_ext() {\n                    dir='/storage/emulated/0/Android/data/com.android.launcher/files/iconfix'\n                    mkdir -p \"$dir\" \"$dir/icons\" || return 1\n                    tmp=$(mktemp \"$dir/.iconfix.conf.XXXXXX\") || return 1\n                    printf '%s' '" + content + "' > \"$tmp\" || { rm -f \"$tmp\"; return 1; }\n                    chmod 644 \"$tmp\" || { rm -f \"$tmp\"; return 1; }\n                    mv -f \"$tmp\" \"$dir/iconfix.conf\" || { rm -f \"$tmp\"; return 1; }\n                    return 0\n                }\n                de_ok=0; ext_ok=0\n                if write_conf '/data/user_de/0/com.android.launcher' '/data/user_de/0/com.android.launcher/files'; then de_ok=1; fi\n                write_conf '/data/user/0/com.android.launcher' '/data/user/0/com.android.launcher/files' >/dev/null 2>&1 || true\n                if write_ext; then ext_ok=1; fi\n                if [ -d '/data/user_de/0/com.android.launcher' ] && [ \"$de_ok\" -ne 1 ]; then exit 1; fi\n                if [ \"$de_ok\" -ne 1 ] && [ \"$ext_ok\" -ne 1 ]; then exit 1; fi\n                " + restartCmd + "\n            ")).getOk());
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public static /* synthetic */ Object saveIconFix$default(RootBridge rootBridge, IconReplacementConfig iconReplacementConfig, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return rootBridge.saveIconFix(iconReplacementConfig, z, continuation);
    }

    public final Object saveIconFix(IconReplacementConfig config, boolean restartLauncher, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C00092(config, restartLauncher, null), continuation);
    }

    /* JADX INFO: renamed from: com.yu4032.olaunchermod.RootBridge$installIconImage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RootBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
    @DebugMetadata(c = "com.yu4032.olaunchermod.RootBridge$installIconImage$2", f = "RootBridge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00012 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $fileName;
        final /* synthetic */ String $srcPath;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00012(String str, String str2, Continuation<? super C00012> continuation) {
            super(2, continuation);
            this.$fileName = str;
            this.$srcPath = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00012(this.$fileName, this.$srcPath, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case RootBridge.$stable /* 0 */:
                    ResultKt.throwOnFailure($result);
                    if (!new Regex("[A-Za-z0-9._-]+").matches(this.$fileName)) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    if (StringsKt.contains$default(this.$srcPath, '\'', false, 2, (Object) null)) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    return Boxing.boxBoolean(RootBridge.INSTANCE.execute(StringsKt.trimIndent("\n                copy_one() {\n                    base=\"$1\"\n                    icons=\"$2/iconfix/icons\"\n                    if [ ! -d \"$base\" ]; then return 1; fi\n                    mkdir -p \"$icons\" || return 1\n                    cp -f '" + this.$srcPath + "' \"$icons/" + this.$fileName + "\" || return 1\n                    chmod 755 \"$2/iconfix\" \"$icons\" 2>/dev/null || true\n                    chmod 644 \"$icons/" + this.$fileName + "\" || return 1\n                    owner=$(stat -c '%u:%g' \"$base\" 2>/dev/null || true)\n                    ctx=$(stat -c '%C' \"$base\" 2>/dev/null || true)\n                    if [ -n \"$owner\" ]; then chown \"$owner\" \"$icons\" \"$icons/" + this.$fileName + "\" 2>/dev/null || true; fi\n                    if [ -n \"$ctx\" ] && [ \"$ctx\" != \"?\" ]; then\n                        chcon \"$ctx\" \"$icons\" \"$icons/" + this.$fileName + "\" 2>/dev/null || restorecon \"$icons\" \"$icons/" + this.$fileName + "\" 2>/dev/null || true\n                    else\n                        restorecon \"$icons\" \"$icons/" + this.$fileName + "\" 2>/dev/null || true\n                    fi\n                    return 0\n                }\n                de_ok=0; ext_ok=0\n                if copy_one '/data/user_de/0/com.android.launcher' '/data/user_de/0/com.android.launcher/files'; then de_ok=1; fi\n                copy_one '/data/user/0/com.android.launcher' '/data/user/0/com.android.launcher/files' >/dev/null 2>&1 || true\n                mkdir -p '/storage/emulated/0/Android/data/com.android.launcher/files/iconfix/icons' 2>/dev/null &&\n                    cp -f '" + this.$srcPath + "' '/storage/emulated/0/Android/data/com.android.launcher/files/iconfix/icons/" + this.$fileName + "' &&\n                    chmod 644 '/storage/emulated/0/Android/data/com.android.launcher/files/iconfix/icons/" + this.$fileName + "' && ext_ok=1 || true\n                if [ -d '/data/user_de/0/com.android.launcher' ] && [ \"$de_ok\" -ne 1 ]; then exit 1; fi\n                if [ \"$de_ok\" -ne 1 ] && [ \"$ext_ok\" -ne 1 ]; then exit 1; fi\n            ")).getOk());
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object installIconImage(String srcPath, String fileName, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C00012(fileName, srcPath, null), continuation);
    }

    /* JADX INFO: renamed from: com.yu4032.olaunchermod.RootBridge$removeIconImage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RootBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/yu4032/olaunchermod/RootBridge$Result;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
    @DebugMetadata(c = "com.yu4032.olaunchermod.RootBridge$removeIconImage$2", f = "RootBridge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00082 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result>, Object> {
        final /* synthetic */ String $fileName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00082(String str, Continuation<? super C00082> continuation) {
            super(2, continuation);
            this.$fileName = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00082(this.$fileName, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case RootBridge.$stable /* 0 */:
                    ResultKt.throwOnFailure($result);
                    return RootBridge.INSTANCE.execute(StringsKt.trimIndent("\n                rm -f '/data/user_de/0/com.android.launcher/files/iconfix/icons/" + this.$fileName + "' \\\n                      '/data/user/0/com.android.launcher/files/iconfix/icons/" + this.$fileName + "' \\\n                      '/storage/emulated/0/Android/data/com.android.launcher/files/iconfix/icons/" + this.$fileName + "' 2>/dev/null || true\n            "));
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object removeIconImage(String fileName, Continuation<? super Unit> continuation) {
        Object objWithContext;
        return (new Regex("[A-Za-z0-9._-]+").matches(fileName) && (objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C00082(fileName, null), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.yu4032.olaunchermod.RootBridge$clearAllIconFix$2, reason: invalid class name */
    /* JADX INFO: compiled from: RootBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
    @DebugMetadata(c = "com.yu4032.olaunchermod.RootBridge$clearAllIconFix$2", f = "RootBridge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case RootBridge.$stable /* 0 */:
                    ResultKt.throwOnFailure($result);
                    return Boxing.boxBoolean(RootBridge.INSTANCE.execute("rm -rf '/data/user_de/0/com.android.launcher/files/iconfix' '/data/user/0/com.android.launcher/files/iconfix' '/storage/emulated/0/Android/data/com.android.launcher/files/iconfix' 2>/dev/null || true\nrm -f '/data/user_de/0/com.android.launcher/databases/app_icons.db'* 2>/dev/null || true\nam force-stop com.android.launcher").getOk());
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object clearAllIconFix(Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    /* JADX INFO: renamed from: com.yu4032.olaunchermod.RootBridge$refreshLauncherIcons$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RootBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
    @DebugMetadata(c = "com.yu4032.olaunchermod.RootBridge$refreshLauncherIcons$2", f = "RootBridge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00072 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        int label;

        C00072(Continuation<? super C00072> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00072(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case RootBridge.$stable /* 0 */:
                    ResultKt.throwOnFailure($result);
                    return Boxing.boxBoolean(RootBridge.INSTANCE.execute("rm -f '/data/user_de/0/com.android.launcher/databases/app_icons.db'* 2>/dev/null || true\nam force-stop com.android.launcher").getOk());
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object refreshLauncherIcons(Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C00072(null), continuation);
    }

    /* JADX INFO: renamed from: com.yu4032.olaunchermod.RootBridge$exportIconPreview$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RootBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
    @DebugMetadata(c = "com.yu4032.olaunchermod.RootBridge$exportIconPreview$2", f = "RootBridge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00002 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $dstPath;
        final /* synthetic */ String $spec;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00002(String str, String str2, Continuation<? super C00002> continuation) {
            super(2, continuation);
            this.$spec = str;
            this.$dstPath = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00002(this.$spec, this.$dstPath, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case RootBridge.$stable /* 0 */:
                    ResultKt.throwOnFailure($result);
                    if ((this.$spec.length() == 0) || StringsKt.startsWith$default(this.$spec, "pkg:", false, 2, (Object) null) || StringsKt.contains$default(this.$spec, "..", false, 2, (Object) null) || StringsKt.contains$default(this.$spec, '\'', false, 2, (Object) null)) {
                        return Boxing.boxBoolean(false);
                    }
                    String name = StringsKt.substringAfterLast$default(this.$spec, '/', (String) null, 2, (Object) null);
                    if (!new Regex("[A-Za-z0-9._-]+").matches(name)) {
                        return Boxing.boxBoolean(false);
                    }
                    if (StringsKt.contains$default(this.$dstPath, '\'', false, 2, (Object) null)) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    return Boxing.boxBoolean(RootBridge.INSTANCE.execute(StringsKt.trimIndent("\n                for p in '/data/user_de/0/com.android.launcher/files/iconfix/icons/" + name + "' \\\n                         '/data/user/0/com.android.launcher/files/iconfix/icons/" + name + "' \\\n                         '/storage/emulated/0/Android/data/com.android.launcher/files/iconfix/icons/" + name + "' \\\n                         '" + this.$spec + "'; do\n                    if [ -f \"$p\" ]; then\n                        cp -f \"$p\" '" + this.$dstPath + "' && chmod 644 '" + this.$dstPath + "' && exit 0\n                    fi\n                done\n                exit 1\n            ")).getOk());
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object exportIconPreview(String spec, String dstPath, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C00002(spec, dstPath, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object saveGrid(int i, int i2, boolean z, Continuation<? super Boolean> continuation) {
        Object[] objArr;
        if ((4 <= i && i < 9) == true) {
            if ((3 <= i2 && i2 < 9) == true) {
                objArr = true;
            } else {
                objArr = false;
            }
        } else {
            objArr = false;
        }
        if (objArr == false) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        return writeConfig$default(this, GRID_FILE, i + " " + i2 + " " + (z ? 1 : 0), CollectionsKt.listOf(new String[]{"launcher_grid_status", "launcher_loader_status"}), false, continuation, 8, null);
    }

    public final Object saveMargins(WorkspaceMarginConfig config, Continuation<? super Boolean> continuation) {
        return saveLayoutAdjustments(config, null, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x015b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x015c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0167 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object saveLayoutAdjustments(WorkspaceMarginConfig margins, DockOffsetConfig dockOffset, Continuation<? super Boolean> continuation) {
        C00101 c00101;
        RootBridge rootBridge;
        Object objWriteConfig;
        DockOffsetConfig dockOffset2;
        String marginContent;
        String marginContent2;
        WorkspaceMarginConfig margins2;
        boolean okMargins;
        Object objWriteConfig2;
        if (continuation instanceof C00101) {
            c00101 = (C00101) continuation;
            if ((c00101.label & Integer.MIN_VALUE) != 0) {
                c00101.label -= Integer.MIN_VALUE;
                rootBridge = this;
            } else {
                rootBridge = this;
                c00101 = rootBridge.new C00101(continuation);
            }
        } else {
            rootBridge = this;
            c00101 = rootBridge.new C00101(continuation);
        }
        C00101 c00102 = c00101;
        Object $result = c00102.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean z = false;
        switch (c00102.label) {
            case $stable /* 0 */:
                ResultKt.throwOnFailure($result);
                String marginContent3 = margins.serialize();
                Intrinsics.checkNotNull(marginContent3);
                if (!new Regex("[-0-9 ]+").matches(marginContent3)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                if (dockOffset == null) {
                    List<String> listListOf = CollectionsKt.listOf(new String[]{"launcher_margin_status", "launcher_viewport_status"});
                    c00102.L$0 = SpillingKt.nullOutSpilledVariable(margins);
                    c00102.L$1 = SpillingKt.nullOutSpilledVariable(dockOffset);
                    c00102.L$2 = SpillingKt.nullOutSpilledVariable(marginContent3);
                    c00102.label = 1;
                    Object objWriteConfig3 = rootBridge.writeConfig(MARGINS_FILE, marginContent3, listListOf, true, c00102);
                    return objWriteConfig3 == coroutine_suspended ? coroutine_suspended : objWriteConfig3;
                }
                String dockContent = dockOffset.serialize();
                Intrinsics.checkNotNull(dockContent);
                if (!new Regex("[-0-9 ]+").matches(dockContent)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                List<String> listListOf2 = CollectionsKt.listOf(new String[]{"launcher_margin_status", "launcher_viewport_status"});
                c00102.L$0 = SpillingKt.nullOutSpilledVariable(margins);
                c00102.L$1 = SpillingKt.nullOutSpilledVariable(dockOffset);
                c00102.L$2 = SpillingKt.nullOutSpilledVariable(marginContent3);
                c00102.L$3 = dockContent;
                c00102.label = 2;
                objWriteConfig = writeConfig(MARGINS_FILE, marginContent3, listListOf2, false, c00102);
                if (objWriteConfig == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dockOffset2 = dockOffset;
                marginContent = marginContent3;
                marginContent2 = dockContent;
                margins2 = margins;
                boolean okMargins2 = ((Boolean) objWriteConfig).booleanValue();
                Intrinsics.checkNotNull(marginContent2);
                List<String> listListOf3 = CollectionsKt.listOf(new String[]{"launcher_dock_status", "launcher_viewport_status"});
                c00102.L$0 = SpillingKt.nullOutSpilledVariable(margins2);
                c00102.L$1 = SpillingKt.nullOutSpilledVariable(dockOffset2);
                c00102.L$2 = SpillingKt.nullOutSpilledVariable(marginContent);
                c00102.L$3 = SpillingKt.nullOutSpilledVariable(marginContent2);
                c00102.Z$0 = okMargins2;
                c00102.label = 3;
                okMargins = okMargins2;
                objWriteConfig2 = writeConfig(DOCK_FILE, marginContent2, listListOf3, true, c00102);
                if (objWriteConfig2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                boolean okDock = ((Boolean) objWriteConfig2).booleanValue();
                if (okMargins && okDock) {
                    z = true;
                }
                return Boxing.boxBoolean(z);
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            case 2:
                String dockContent2 = (String) c00102.L$3;
                String marginContent4 = (String) c00102.L$2;
                DockOffsetConfig dockOffset3 = (DockOffsetConfig) c00102.L$1;
                WorkspaceMarginConfig margins3 = (WorkspaceMarginConfig) c00102.L$0;
                ResultKt.throwOnFailure($result);
                marginContent = marginContent4;
                dockOffset2 = dockOffset3;
                margins2 = margins3;
                marginContent2 = dockContent2;
                objWriteConfig = $result;
                boolean okMargins3 = ((Boolean) objWriteConfig).booleanValue();
                Intrinsics.checkNotNull(marginContent2);
                List<String> listListOf4 = CollectionsKt.listOf(new String[]{"launcher_dock_status", "launcher_viewport_status"});
                c00102.L$0 = SpillingKt.nullOutSpilledVariable(margins2);
                c00102.L$1 = SpillingKt.nullOutSpilledVariable(dockOffset2);
                c00102.L$2 = SpillingKt.nullOutSpilledVariable(marginContent);
                c00102.L$3 = SpillingKt.nullOutSpilledVariable(marginContent2);
                c00102.Z$0 = okMargins3;
                c00102.label = 3;
                okMargins = okMargins3;
                objWriteConfig2 = writeConfig(DOCK_FILE, marginContent2, listListOf4, true, c00102);
                if (objWriteConfig2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                boolean okDock2 = ((Boolean) objWriteConfig2).booleanValue();
                if (okMargins) {
                    z = true;
                }
                return Boxing.boxBoolean(z);
            case 3:
                boolean okMargins4 = c00102.Z$0;
                ResultKt.throwOnFailure($result);
                okMargins = okMargins4;
                objWriteConfig2 = $result;
                boolean okDock3 = ((Boolean) objWriteConfig2).booleanValue();
                if (okMargins) {
                    z = true;
                }
                return Boxing.boxBoolean(z);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.yu4032.olaunchermod.RootBridge$status$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RootBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
    @DebugMetadata(c = "com.yu4032.olaunchermod.RootBridge$status$2", f = "RootBridge.kt", i = {1, 2, 2, 3, 3, 3, 4, 4, 4, 4}, l = {314, 315, 316, 317, 318}, m = "invokeSuspend", n = {"grid", "grid", "loader", "grid", "loader", "margin", "grid", "loader", "margin", "dock"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class C00112 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        C00112(Continuation<? super C00112> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00112(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x007c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:19:0x0093 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x0094  */
        /* JADX WARN: Code duplicated, block: B:23:0x00af A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:24:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:27:0x00ce A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:28:0x00cf  */
        /* JADX WARN: Code duplicated, block: B:31:0x00ef  */
        /* JADX WARN: Code duplicated, block: B:32:0x00f1  */
        /* JADX WARN: Code duplicated, block: B:34:0x00f4  */
        /* JADX WARN: Code duplicated, block: B:37:0x0113  */
        /* JADX WARN: Code duplicated, block: B:38:0x0115  */
        /* JADX WARN: Code duplicated, block: B:40:0x0118  */
        /* JADX WARN: Code duplicated, block: B:43:0x0137  */
        /* JADX WARN: Code duplicated, block: B:44:0x0139  */
        /* JADX WARN: Code duplicated, block: B:46:0x013c  */
        /* JADX WARN: Code duplicated, block: B:49:0x015b  */
        /* JADX WARN: Code duplicated, block: B:50:0x015d  */
        /* JADX WARN: Code duplicated, block: B:52:0x0160  */
        /* JADX WARN: Code duplicated, block: B:56:0x0180  */
        /* JADX WARN: Code duplicated, block: B:58:0x0183  */
        public final Object invokeSuspend(Object $result) {
            Object obj;
            String grid;
            Object obj2;
            String loader;
            Object obj3;
            String loader2;
            String grid2;
            String margin;
            Object obj4;
            String loader3;
            String margin2;
            String grid3;
            String dock;
            Object obj5;
            String dock2;
            String str;
            boolean z;
            String str2;
            boolean z2;
            String str3;
            boolean z3;
            String str4;
            boolean z4;
            String str5;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case RootBridge.$stable /* 0 */:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    obj = RootBridge.INSTANCE.read("/storage/emulated/0/Android/data/com.android.launcher/files/launcher_grid_status", (Continuation) this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    grid = (String) obj;
                    this.L$0 = grid;
                    this.label = 2;
                    obj2 = RootBridge.INSTANCE.read("/storage/emulated/0/Android/data/com.android.launcher/files/launcher_loader_status", (Continuation) this);
                    if (obj2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    loader = (String) obj2;
                    this.L$0 = grid;
                    this.L$1 = loader;
                    this.label = 3;
                    obj3 = RootBridge.INSTANCE.read("/storage/emulated/0/Android/data/com.android.launcher/files/launcher_margin_status", (Continuation) this);
                    if (obj3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    loader2 = grid;
                    grid2 = loader;
                    margin = (String) obj3;
                    this.L$0 = loader2;
                    this.L$1 = grid2;
                    this.L$2 = margin;
                    this.label = 4;
                    obj4 = RootBridge.INSTANCE.read("/storage/emulated/0/Android/data/com.android.launcher/files/launcher_dock_status", (Continuation) this);
                    if (obj4 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    String str6 = loader2;
                    loader3 = grid2;
                    margin2 = margin;
                    grid3 = str6;
                    dock = (String) obj4;
                    this.L$0 = grid3;
                    this.L$1 = loader3;
                    this.L$2 = margin2;
                    this.L$3 = dock;
                    this.label = 5;
                    obj5 = RootBridge.INSTANCE.read("/storage/emulated/0/Android/data/com.android.launcher/files/launcher_viewport_status", (Continuation) this);
                    if (obj5 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dock2 = dock;
                    String viewport = (String) obj5;
                    StringBuilder sb = new StringBuilder();
                    sb.append("工作区实际网格").append('\n');
                    str = grid3;
                    if (str.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        str = "尚无记录，请重启桌面并检查作用域。";
                    }
                    sb.append(str).append('\n');
                    sb.append("模型加载边界").append('\n');
                    str2 = loader3;
                    if (str2.length() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        str2 = "尚无记录；检查 yn9.v 的 Hook 日志。";
                    }
                    sb.append(str2).append('\n');
                    sb.append("工作区边距").append('\n');
                    str3 = margin2;
                    if (str3.length() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        str3 = "默认边距或尚无记录。";
                    }
                    sb.append(str3).append('\n');
                    sb.append("Dock 垂直位移").append('\n');
                    str4 = dock2;
                    if (str4.length() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        str4 = "默认位置或尚无记录。";
                    }
                    sb.append(str4).append('\n');
                    sb.append("竖屏可用高度").append('\n');
                    str5 = viewport;
                    if (str5.length() == 0) {
                        str5 = "尚无竖屏测量记录。";
                    }
                    sb.append(str5).append('\n');
                    return sb.toString();
                case 1:
                    ResultKt.throwOnFailure($result);
                    obj = $result;
                    grid = (String) obj;
                    this.L$0 = grid;
                    this.label = 2;
                    obj2 = RootBridge.INSTANCE.read("/storage/emulated/0/Android/data/com.android.launcher/files/launcher_loader_status", (Continuation) this);
                    if (obj2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    loader = (String) obj2;
                    this.L$0 = grid;
                    this.L$1 = loader;
                    this.label = 3;
                    obj3 = RootBridge.INSTANCE.read("/storage/emulated/0/Android/data/com.android.launcher/files/launcher_margin_status", (Continuation) this);
                    if (obj3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    loader2 = grid;
                    grid2 = loader;
                    margin = (String) obj3;
                    this.L$0 = loader2;
                    this.L$1 = grid2;
                    this.L$2 = margin;
                    this.label = 4;
                    obj4 = RootBridge.INSTANCE.read("/storage/emulated/0/Android/data/com.android.launcher/files/launcher_dock_status", (Continuation) this);
                    if (obj4 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    String str7 = loader2;
                    loader3 = grid2;
                    margin2 = margin;
                    grid3 = str7;
                    dock = (String) obj4;
                    this.L$0 = grid3;
                    this.L$1 = loader3;
                    this.L$2 = margin2;
                    this.L$3 = dock;
                    this.label = 5;
                    obj5 = RootBridge.INSTANCE.read("/storage/emulated/0/Android/data/com.android.launcher/files/launcher_viewport_status", (Continuation) this);
                    if (obj5 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dock2 = dock;
                    String viewport2 = (String) obj5;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("工作区实际网格").append('\n');
                    str = grid3;
                    if (str.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        str = "尚无记录，请重启桌面并检查作用域。";
                    }
                    sb2.append(str).append('\n');
                    sb2.append("模型加载边界").append('\n');
                    str2 = loader3;
                    if (str2.length() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        str2 = "尚无记录；检查 yn9.v 的 Hook 日志。";
                    }
                    sb2.append(str2).append('\n');
                    sb2.append("工作区边距").append('\n');
                    str3 = margin2;
                    if (str3.length() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        str3 = "默认边距或尚无记录。";
                    }
                    sb2.append(str3).append('\n');
                    sb2.append("Dock 垂直位移").append('\n');
                    str4 = dock2;
                    if (str4.length() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        str4 = "默认位置或尚无记录。";
                    }
                    sb2.append(str4).append('\n');
                    sb2.append("竖屏可用高度").append('\n');
                    str5 = viewport2;
                    if (str5.length() == 0) {
                        str5 = "尚无竖屏测量记录。";
                    }
                    sb2.append(str5).append('\n');
                    return sb2.toString();
                case 2:
                    grid = (String) this.L$0;
                    ResultKt.throwOnFailure($result);
                    obj2 = $result;
                    loader = (String) obj2;
                    this.L$0 = grid;
                    this.L$1 = loader;
                    this.label = 3;
                    obj3 = RootBridge.INSTANCE.read("/storage/emulated/0/Android/data/com.android.launcher/files/launcher_margin_status", (Continuation) this);
                    if (obj3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    loader2 = grid;
                    grid2 = loader;
                    margin = (String) obj3;
                    this.L$0 = loader2;
                    this.L$1 = grid2;
                    this.L$2 = margin;
                    this.label = 4;
                    obj4 = RootBridge.INSTANCE.read("/storage/emulated/0/Android/data/com.android.launcher/files/launcher_dock_status", (Continuation) this);
                    if (obj4 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    String str8 = loader2;
                    loader3 = grid2;
                    margin2 = margin;
                    grid3 = str8;
                    dock = (String) obj4;
                    this.L$0 = grid3;
                    this.L$1 = loader3;
                    this.L$2 = margin2;
                    this.L$3 = dock;
                    this.label = 5;
                    obj5 = RootBridge.INSTANCE.read("/storage/emulated/0/Android/data/com.android.launcher/files/launcher_viewport_status", (Continuation) this);
                    if (obj5 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dock2 = dock;
                    String viewport3 = (String) obj5;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("工作区实际网格").append('\n');
                    str = grid3;
                    if (str.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        str = "尚无记录，请重启桌面并检查作用域。";
                    }
                    sb3.append(str).append('\n');
                    sb3.append("模型加载边界").append('\n');
                    str2 = loader3;
                    if (str2.length() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        str2 = "尚无记录；检查 yn9.v 的 Hook 日志。";
                    }
                    sb3.append(str2).append('\n');
                    sb3.append("工作区边距").append('\n');
                    str3 = margin2;
                    if (str3.length() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        str3 = "默认边距或尚无记录。";
                    }
                    sb3.append(str3).append('\n');
                    sb3.append("Dock 垂直位移").append('\n');
                    str4 = dock2;
                    if (str4.length() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        str4 = "默认位置或尚无记录。";
                    }
                    sb3.append(str4).append('\n');
                    sb3.append("竖屏可用高度").append('\n');
                    str5 = viewport3;
                    if (str5.length() == 0) {
                        str5 = "尚无竖屏测量记录。";
                    }
                    sb3.append(str5).append('\n');
                    return sb3.toString();
                case 3:
                    grid2 = (String) this.L$1;
                    loader2 = (String) this.L$0;
                    ResultKt.throwOnFailure($result);
                    obj3 = $result;
                    margin = (String) obj3;
                    this.L$0 = loader2;
                    this.L$1 = grid2;
                    this.L$2 = margin;
                    this.label = 4;
                    obj4 = RootBridge.INSTANCE.read("/storage/emulated/0/Android/data/com.android.launcher/files/launcher_dock_status", (Continuation) this);
                    if (obj4 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    String str9 = loader2;
                    loader3 = grid2;
                    margin2 = margin;
                    grid3 = str9;
                    dock = (String) obj4;
                    this.L$0 = grid3;
                    this.L$1 = loader3;
                    this.L$2 = margin2;
                    this.L$3 = dock;
                    this.label = 5;
                    obj5 = RootBridge.INSTANCE.read("/storage/emulated/0/Android/data/com.android.launcher/files/launcher_viewport_status", (Continuation) this);
                    if (obj5 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dock2 = dock;
                    String viewport4 = (String) obj5;
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("工作区实际网格").append('\n');
                    str = grid3;
                    if (str.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        str = "尚无记录，请重启桌面并检查作用域。";
                    }
                    sb4.append(str).append('\n');
                    sb4.append("模型加载边界").append('\n');
                    str2 = loader3;
                    if (str2.length() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        str2 = "尚无记录；检查 yn9.v 的 Hook 日志。";
                    }
                    sb4.append(str2).append('\n');
                    sb4.append("工作区边距").append('\n');
                    str3 = margin2;
                    if (str3.length() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        str3 = "默认边距或尚无记录。";
                    }
                    sb4.append(str3).append('\n');
                    sb4.append("Dock 垂直位移").append('\n');
                    str4 = dock2;
                    if (str4.length() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        str4 = "默认位置或尚无记录。";
                    }
                    sb4.append(str4).append('\n');
                    sb4.append("竖屏可用高度").append('\n');
                    str5 = viewport4;
                    if (str5.length() == 0) {
                        str5 = "尚无竖屏测量记录。";
                    }
                    sb4.append(str5).append('\n');
                    return sb4.toString();
                case 4:
                    margin2 = (String) this.L$2;
                    loader3 = (String) this.L$1;
                    grid3 = (String) this.L$0;
                    ResultKt.throwOnFailure($result);
                    obj4 = $result;
                    dock = (String) obj4;
                    this.L$0 = grid3;
                    this.L$1 = loader3;
                    this.L$2 = margin2;
                    this.L$3 = dock;
                    this.label = 5;
                    obj5 = RootBridge.INSTANCE.read("/storage/emulated/0/Android/data/com.android.launcher/files/launcher_viewport_status", (Continuation) this);
                    if (obj5 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dock2 = dock;
                    String viewport5 = (String) obj5;
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("工作区实际网格").append('\n');
                    str = grid3;
                    if (str.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        str = "尚无记录，请重启桌面并检查作用域。";
                    }
                    sb5.append(str).append('\n');
                    sb5.append("模型加载边界").append('\n');
                    str2 = loader3;
                    if (str2.length() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        str2 = "尚无记录；检查 yn9.v 的 Hook 日志。";
                    }
                    sb5.append(str2).append('\n');
                    sb5.append("工作区边距").append('\n');
                    str3 = margin2;
                    if (str3.length() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        str3 = "默认边距或尚无记录。";
                    }
                    sb5.append(str3).append('\n');
                    sb5.append("Dock 垂直位移").append('\n');
                    str4 = dock2;
                    if (str4.length() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        str4 = "默认位置或尚无记录。";
                    }
                    sb5.append(str4).append('\n');
                    sb5.append("竖屏可用高度").append('\n');
                    str5 = viewport5;
                    if (str5.length() == 0) {
                        str5 = "尚无竖屏测量记录。";
                    }
                    sb5.append(str5).append('\n');
                    return sb5.toString();
                case 5:
                    dock2 = (String) this.L$3;
                    margin2 = (String) this.L$2;
                    loader3 = (String) this.L$1;
                    grid3 = (String) this.L$0;
                    ResultKt.throwOnFailure($result);
                    obj5 = $result;
                    String viewport6 = (String) obj5;
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("工作区实际网格").append('\n');
                    str = grid3;
                    if (str.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        str = "尚无记录，请重启桌面并检查作用域。";
                    }
                    sb6.append(str).append('\n');
                    sb6.append("模型加载边界").append('\n');
                    str2 = loader3;
                    if (str2.length() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        str2 = "尚无记录；检查 yn9.v 的 Hook 日志。";
                    }
                    sb6.append(str2).append('\n');
                    sb6.append("工作区边距").append('\n');
                    str3 = margin2;
                    if (str3.length() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        str3 = "默认边距或尚无记录。";
                    }
                    sb6.append(str3).append('\n');
                    sb6.append("Dock 垂直位移").append('\n');
                    str4 = dock2;
                    if (str4.length() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        str4 = "默认位置或尚无记录。";
                    }
                    sb6.append(str4).append('\n');
                    sb6.append("竖屏可用高度").append('\n');
                    str5 = viewport6;
                    if (str5.length() == 0) {
                        str5 = "尚无竖屏测量记录。";
                    }
                    sb6.append(str5).append('\n');
                    return sb6.toString();
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object status(Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C00112(null), continuation);
    }
}
