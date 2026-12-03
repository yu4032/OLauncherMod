package com.yu4032.olaunchermod;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IndicatorActivityPicker.kt */
/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
@Metadata(k = 3, mv = {2, 2, RootBridge.$stable}, xi = 48)
public final class ComposableSingletons$IndicatorActivityPickerKt {
    public static final ComposableSingletons$IndicatorActivityPickerKt INSTANCE = new ComposableSingletons$IndicatorActivityPickerKt();

    /* JADX INFO: renamed from: lambda$-1176716848, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f22lambda$1176716848 = ComposableLambdaKt.composableLambdaInstance(-1176716848, false, new Function3() { // from class: com.yu4032.olaunchermod.ComposableSingletons$IndicatorActivityPickerKt$$ExternalSyntheticLambda0
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$IndicatorActivityPickerKt.lambda__1176716848$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1762213481 = ComposableLambdaKt.composableLambdaInstance(1762213481, false, new Function2() { // from class: com.yu4032.olaunchermod.ComposableSingletons$IndicatorActivityPickerKt$$ExternalSyntheticLambda1
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$IndicatorActivityPickerKt.lambda_1762213481$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1589662648 = ComposableLambdaKt.composableLambdaInstance(1589662648, false, new Function2() { // from class: com.yu4032.olaunchermod.ComposableSingletons$IndicatorActivityPickerKt$$ExternalSyntheticLambda2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$IndicatorActivityPickerKt.lambda_1589662648$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1176716848$OLauncherMod_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m34getLambda$1176716848$OLauncherMod_debug() {
        return f22lambda$1176716848;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1589662648$OLauncherMod_debug() {
        return lambda$1589662648;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1762213481$OLauncherMod_debug() {
        return lambda$1762213481;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1762213481$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C143@5764L14:IndicatorActivityPicker.kt#7v8o1v");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1762213481, $changed, -1, "com.yu4032.olaunchermod.ComposableSingletons$IndicatorActivityPickerKt.lambda$1762213481.<anonymous> (IndicatorActivityPicker.kt:143)");
            }
            TextKt.Text--4IGK_g("选择应用活动", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1589662648$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C149@6022L18:IndicatorActivityPicker.kt#7v8o1v");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1589662648, $changed, -1, "com.yu4032.olaunchermod.ComposableSingletons$IndicatorActivityPickerKt.lambda$1589662648.<anonymous> (IndicatorActivityPicker.kt:149)");
            }
            TextKt.Text--4IGK_g("搜索应用、包名或活动", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1176716848$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C177@7566L10:IndicatorActivityPicker.kt#7v8o1v");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1176716848, $changed, -1, "com.yu4032.olaunchermod.ComposableSingletons$IndicatorActivityPickerKt.lambda$-1176716848.<anonymous> (IndicatorActivityPicker.kt:177)");
            }
            TextKt.Text--4IGK_g("取消", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
