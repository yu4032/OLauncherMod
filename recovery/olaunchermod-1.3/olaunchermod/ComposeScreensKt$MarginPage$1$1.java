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
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ComposeScreens.kt */
/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
@DebugMetadata(c = "com.yu4032.olaunchermod.ComposeScreensKt$MarginPage$1$1", f = "ComposeScreens.kt", i = {1}, l = {252, 253}, m = "invokeSuspend", n = {"raw"}, s = {"L$0"}, v = 1)
final class ComposeScreensKt$MarginPage$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<DockOffsetConfig> $dockDraft$delegate;
    final /* synthetic */ MutableState<WorkspaceMarginConfig> $draft$delegate;
    final /* synthetic */ MutableState<Boolean> $initialLegacyAsymmetric$delegate;
    final /* synthetic */ MutableState<Boolean> $loaded$delegate;
    final /* synthetic */ MutableState<String> $status$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ComposeScreensKt$MarginPage$1$1(MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<WorkspaceMarginConfig> mutableState3, MutableState<DockOffsetConfig> mutableState4, MutableState<Boolean> mutableState5, Continuation<? super ComposeScreensKt$MarginPage$1$1> continuation) {
        super(2, continuation);
        this.$status$delegate = mutableState;
        this.$loaded$delegate = mutableState2;
        this.$draft$delegate = mutableState3;
        this.$dockDraft$delegate = mutableState4;
        this.$initialLegacyAsymmetric$delegate = mutableState5;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComposeScreensKt$MarginPage$1$1(this.$status$delegate, this.$loaded$delegate, this.$draft$delegate, this.$dockDraft$delegate, this.$initialLegacyAsymmetric$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0047 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0048  */
    /* JADX WARN: Code duplicated, block: B:17:0x004e A[ADDED_TO_REGION] */
    public final Object invokeSuspend(Object $result) {
        Object configChecked;
        String raw;
        Object configChecked2;
        String raw2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case RootBridge.$stable /* 0 */:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                configChecked = RootBridge.INSTANCE.readConfigChecked(RootBridge.MARGINS_FILE, (Continuation) this);
                if (configChecked == coroutine_suspended) {
                    return coroutine_suspended;
                }
                raw = (String) configChecked;
                this.L$0 = raw;
                this.label = 2;
                configChecked2 = RootBridge.INSTANCE.readConfigChecked(RootBridge.DOCK_FILE, (Continuation) this);
                if (configChecked2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                raw2 = raw;
                String rawDock = (String) configChecked2;
                if (raw2 != null || rawDock == null) {
                    this.$status$delegate.setValue("无法以 Root 读取现有配置，已禁止覆盖保存。请先授权后重开设置。");
                    ComposeScreensKt.MarginPage$lambda$11(this.$loaded$delegate, false);
                    return Unit.INSTANCE;
                }
                try {
                    this.$draft$delegate.setValue(StringsKt.isBlank(raw2) ? WorkspaceMarginConfig.DEFAULT : WorkspaceMarginConfig.parse(raw2));
                    this.$dockDraft$delegate.setValue(StringsKt.isBlank(rawDock) ? DockOffsetConfig.DEFAULT : DockOffsetConfig.parse(rawDock));
                    ComposeScreensKt.MarginPage$lambda$23(this.$initialLegacyAsymmetric$delegate, ComposeScreensKt.MarginPage$lambda$1(this.$draft$delegate).isLegacyAsymmetric());
                    this.$status$delegate.setValue(ComposeScreensKt.MarginPage$lambda$1(this.$draft$delegate).isLegacy() ? "已载入旧版四边距；编辑后转为横竖屏独立设置。" : "参数已读取。调节滑块不会立即改动桌面。");
                    break;
                } catch (IllegalArgumentException e) {
                    this.$draft$delegate.setValue(WorkspaceMarginConfig.DEFAULT);
                    this.$dockDraft$delegate.setValue(DockOffsetConfig.DEFAULT);
                    this.$status$delegate.setValue("旧配置无效，未改动文件；需重新确认后保存。");
                }
                ComposeScreensKt.MarginPage$lambda$11(this.$loaded$delegate, true);
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                configChecked = $result;
                raw = (String) configChecked;
                this.L$0 = raw;
                this.label = 2;
                configChecked2 = RootBridge.INSTANCE.readConfigChecked(RootBridge.DOCK_FILE, (Continuation) this);
                if (configChecked2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                raw2 = raw;
                String rawDock2 = (String) configChecked2;
                if (raw2 != null) {
                }
                this.$status$delegate.setValue("无法以 Root 读取现有配置，已禁止覆盖保存。请先授权后重开设置。");
                ComposeScreensKt.MarginPage$lambda$11(this.$loaded$delegate, false);
                return Unit.INSTANCE;
            case 2:
                raw2 = (String) this.L$0;
                ResultKt.throwOnFailure($result);
                configChecked2 = $result;
                String rawDock3 = (String) configChecked2;
                if (raw2 != null) {
                }
                this.$status$delegate.setValue("无法以 Root 读取现有配置，已禁止覆盖保存。请先授权后重开设置。");
                ComposeScreensKt.MarginPage$lambda$11(this.$loaded$delegate, false);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
