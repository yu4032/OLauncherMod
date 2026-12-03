package com.yu4032.olaunchermod;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ComposeScreens.kt */
/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\b"}, d2 = {"Lcom/yu4032/olaunchermod/MarginSettingsActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "OLauncherMod_debug"}, k = 1, mv = {2, 2, RootBridge.$stable}, xi = 48)
public final class MarginSettingsActivity extends ComponentActivity {
    public static final int $stable = 8;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentActivityKt.setContent$default(this, (CompositionContext) null, ComposableLambdaKt.composableLambdaInstance(743078518, true, new Function2() { // from class: com.yu4032.olaunchermod.MarginSettingsActivity$$ExternalSyntheticLambda1
            public final Object invoke(Object obj, Object obj2) {
                return MarginSettingsActivity.onCreate$lambda$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(final MarginSettingsActivity this$0, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C222@9154L37,222@9141L50:ComposeScreens.kt#7v8o1v");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(743078518, $changed, -1, "com.yu4032.olaunchermod.MarginSettingsActivity.onCreate.<anonymous> (ComposeScreens.kt:222)");
            }
            ComposeScreensKt.ColorOsTheme(ComposableLambdaKt.rememberComposableLambda(-1275908377, true, new Function2() { // from class: com.yu4032.olaunchermod.MarginSettingsActivity$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return MarginSettingsActivity.onCreate$lambda$0$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0(final MarginSettingsActivity this$0, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C222@9176L12,222@9156L33:ComposeScreens.kt#7v8o1v");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1275908377, $changed, -1, "com.yu4032.olaunchermod.MarginSettingsActivity.onCreate.<anonymous>.<anonymous> (ComposeScreens.kt:222)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, -2082270221, "CC(remember):ComposeScreens.kt#9igjgp");
            boolean zChangedInstance = $composer.changedInstance(this$0);
            Object objRememberedValue = $composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.yu4032.olaunchermod.MarginSettingsActivity$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return MarginSettingsActivity.onCreate$lambda$0$0$0$0(this.f$0);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposeScreensKt.MarginPage((Function0) objRememberedValue, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$0$0(MarginSettingsActivity this$0) {
        this$0.finish();
        return Unit.INSTANCE;
    }
}
