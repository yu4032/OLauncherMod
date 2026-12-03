package com.yu4032.olaunchermod;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.SelectableChipColors;
import androidx.compose.material3.SelectableChipElevation;
import androidx.compose.material3.Shapes;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.SwitchColors;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: ComposeScreens.kt */
/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\u001a \u0010\u0004\u001a\u00020\u00052\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\b\bH\u0001¢\u0006\u0002\u0010\t\u001a;\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u001c\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\u0002\b\b¢\u0006\u0002\b\u0010H\u0001¢\u0006\u0002\u0010\u0011\u001a;\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\u001c\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\u0002\b\b¢\u0006\u0002\b\u0010H\u0001¢\u0006\u0002\u0010\u0011\u001a)\u0010\u0014\u001a\u00020\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0003¢\u0006\u0002\u0010\u0017\u001a\u001b\u0010\u0018\u001a\u00020\u00052\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0003¢\u0006\u0002\u0010\u001a\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006\u001b²\u0006\n\u0010\u001c\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\u0012\u0010#\u001a\n %*\u0004\u0018\u00010$0$X\u008a\u008e\u0002²\u0006\u0012\u0010&\u001a\n %*\u0004\u0018\u00010'0'X\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020/X\u008a\u008e\u0002²\u0006\n\u00100\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u00101\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u00101\u001a\u00020\fX\u008a\u008e\u0002"}, d2 = {"CanvasColor", "Landroidx/compose/ui/graphics/Color;", "J", "Accent", "ColorOsTheme", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "SettingsSurface", "title", "", "subtitle", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "PageFrame", "summary", "GridPage", "onOpenMargins", "onOpenIconFix", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "MarginPage", "onBack", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "OLauncherMod_debug", "columns", "rows", "keepEmpty", "", "message", "diagnostics", "saving", "draft", "Lcom/yu4032/olaunchermod/WorkspaceMarginConfig;", "kotlin.jvm.PlatformType", "dockDraft", "Lcom/yu4032/olaunchermod/DockOffsetConfig;", "portrait", "loaded", "dirty", "status", "initialLegacyAsymmetric", "showLegacyConfirm", "editAxis", "", "editDock", "valueText"}, k = 2, mv = {2, 2, RootBridge.$stable}, xi = 48)
public final class ComposeScreensKt {
    private static final long CanvasColor = ColorKt.Color(4294309624L);
    private static final long Accent = ColorKt.Color(4280640728L);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ColorOsTheme$lambda$0(Function2 function2, int i, Composer composer, int i2) {
        ColorOsTheme(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GridPage$lambda$20(Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        GridPage(function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$53(Function0 function0, int i, Composer composer, int i2) {
        MarginPage(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageFrame$lambda$1(String str, String str2, Function3 function3, int i, Composer composer, int i2) {
        PageFrame(str, str2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsSurface$lambda$1(String str, String str2, Function3 function3, int i, Composer composer, int i2) {
        SettingsSurface(str, str2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ColorOsTheme(final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer $composer2 = $composer.startRestartGroup(1218042105);
        ComposerKt.sourceInformation($composer2, "C(ColorOsTheme)N(content)34@1342L21,50@1907L253:ComposeScreens.kt#7v8o1v");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if ($composer2.shouldExecute(($dirty2 & 3) != 2, $dirty2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1218042105, $dirty2, -1, "com.yu4032.olaunchermod.ColorOsTheme (ComposeScreens.kt:33)");
            }
            ColorScheme scheme = DarkThemeKt.isSystemInDarkTheme($composer2, 0) ? ColorSchemeKt.darkColorScheme-C-Xl9yA$default(ColorKt.Color(4288527359L), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, ColorKt.Color(4279440665L), ColorKt.Color(4294309624L), ColorKt.Color(4280427819L), ColorKt.Color(4294309624L), ColorKt.Color(4281349179L), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -253954, 15, (Object) null) : ColorSchemeKt.lightColorScheme-C-Xl9yA$default(Accent, Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, CanvasColor, ColorKt.Color(4279703579L), Color.Companion.getWhite-0d7_KjU(), ColorKt.Color(4279703579L), ColorKt.Color(4293980917L), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -253956, 15, (Object) null);
            MaterialThemeKt.MaterialTheme(scheme, new Shapes((CornerBasedShape) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(18)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24)), (CornerBasedShape) null, 17, (DefaultConstructorMarker) null), (Typography) null, function2, $composer2, ($dirty2 << 9) & 7168, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda49
                public final Object invoke(Object obj, Object obj2) {
                    return ComposeScreensKt.ColorOsTheme$lambda$0(function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void SettingsSurface(final String title, String subtitle, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, final int $changed) {
        final String str;
        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function4;
        Composer $composer2;
        Composer composer;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(function3, "content");
        Composer $composer3 = $composer.startRestartGroup(-139473690);
        ComposerKt.sourceInformation($composer3, "C(SettingsSurface)N(title,subtitle,content)65@2402L11,63@2289L596:ComposeScreens.kt#7v8o1v");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(subtitle) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function3) ? 256 : 128;
        }
        if (!$composer3.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            str = subtitle;
            function4 = function3;
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-139473690, $dirty, -1, "com.yu4032.olaunchermod.SettingsSurface (ComposeScreens.kt:62)");
            }
            Modifier modifier = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(18), 7, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(22))), Dp.constructor-impl(18), Dp.constructor-impl(18));
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(vertical, Alignment.Companion.getStart(), $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer3, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor);
            } else {
                $composer3.useNode();
            }
            Composer composer2 = Updater.constructor-impl($composer3);
            Updater.set-impl(composer2, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(iHashCode))) {
                composer2.updateRememberedValue(Integer.valueOf(iHashCode));
                composer2.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.set-impl(composer2, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int i3 = ((48 >> 6) & 112) | 6;
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -810173024, "C69@2618L10,69@2584L91,74@2870L9:ComposeScreens.kt#7v8o1v");
            int $dirty2 = $dirty;
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getTitleMedium(), $composer3, ($dirty & 14) | 196608, 0, 65502);
            if (!StringsKt.isBlank(subtitle)) {
                $composer3.startReplaceGroup(-810038392);
                ComposerKt.sourceInformation($composer3, "71@2762L10,72@2822L11,71@2725L126");
                str = subtitle;
                TextKt.Text--4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, ($dirty2 >> 3) & 14, 0, 65530);
                composer = $composer3;
            } else {
                composer = $composer3;
                str = subtitle;
                composer.startReplaceGroup(-812746490);
            }
            composer.endReplaceGroup();
            function4 = function3;
            function4.invoke(columnScope, composer, Integer.valueOf((i3 & 14) | (($dirty2 >> 3) & 112)));
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda60
                public final Object invoke(Object obj, Object obj2) {
                    return ComposeScreensKt.SettingsSurface$lambda$1(title, str, function4, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0429  */
    /* JADX WARN: Code duplicated, block: B:66:0x0435  */
    /* JADX WARN: Code duplicated, block: B:67:0x043b  */
    /* JADX WARN: Code duplicated, block: B:70:0x046e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0481  */
    /* JADX WARN: Code duplicated, block: B:74:0x0484  */
    /* JADX WARN: Code duplicated, block: B:78:0x058e  */
    /* JADX WARN: Code duplicated, block: B:81:0x059a  */
    /* JADX WARN: Code duplicated, block: B:82:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:85:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:88:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:89:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:93:0x0674  */
    public static final void PageFrame(final String title, String summary, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, final int $changed) {
        final String str;
        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function4;
        Composer $composer2;
        Function0 function0;
        Composer composer;
        int iHashCode;
        Function0 constructor;
        Function0 function1;
        Composer composer2;
        int i;
        int iHashCode2;
        Function0 constructor2;
        Function0 function2;
        Composer composer3;
        Composer composer4;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(function3, "content");
        Composer $composer3 = $composer.startRestartGroup(-1803936134);
        ComposerKt.sourceInformation($composer3, "C(PageFrame)N(title,summary,content)82@3084L11,83@3154L11,80@3007L929:ComposeScreens.kt#7v8o1v");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(summary) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function3) ? 256 : 128;
        }
        if ($composer3.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1803936134, $dirty, -1, "com.yu4032.olaunchermod.PageFrame (ComposeScreens.kt:79)");
            }
            Modifier modifierWindowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null), WindowInsets_androidKt.getSafeDrawing(WindowInsets.Companion, $composer3, 6));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer3.getCurrentCompositionLocalMap();
            int $dirty2 = $dirty;
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer3, modifierWindowInsetsPadding);
            Function0 constructor3 = ComposeUiNode.Companion.getConstructor();
            int i2 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function0 = constructor3;
                $composer3.createNode(function0);
            } else {
                function0 = constructor3;
                $composer3.useNode();
            }
            Composer composer5 = Updater.constructor-impl($composer3);
            Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer5, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer5.getInserting() || !Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(iHashCode3))) {
                composer5.updateRememberedValue(Integer.valueOf(iHashCode3));
                composer5.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash);
            }
            Updater.set-impl(composer5, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i3 = (i2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -317396536, "C85@3183L392,91@3584L346:ComposeScreens.kt#7v8o1v");
            Modifier modifier = PaddingKt.padding-qDBjuR0(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(22), Dp.constructor-impl(28), Dp.constructor-impl(22), Dp.constructor-impl(12));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer3, modifier);
            Function0 constructor4 = ComposeUiNode.Companion.getConstructor();
            int i5 = ((((6 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor4);
            } else {
                $composer3.useNode();
            }
            Composer composer6 = Updater.constructor-impl($composer3);
            Updater.set-impl(composer6, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer6, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer6.getInserting()) {
                composer = $composer3;
            } else {
                composer = $composer3;
                if (!Intrinsics.areEqual(composer6.rememberedValue(), Integer.valueOf(iHashCode4))) {
                }
                Updater.set-impl(composer6, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i6 = (i5 >> 6) & 14;
                Composer composer7 = composer;
                ComposerKt.sourceInformationMarkerStart(composer7, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                int i7 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer7, 627662830, "C86@3328L10,86@3294L90,87@3397L29,88@3475L10,89@3536L11,88@3439L126:ComposeScreens.kt#7v8o1v");
                Composer composer8 = composer;
                $composer2 = $composer3;
                TextKt.Text--4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer7, MaterialTheme.$stable).getHeadlineMedium(), composer7, ($dirty2 & 14) | 196608, 0, 65502);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), composer7, 6);
                TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography(composer7, MaterialTheme.$stable).getBodyMedium();
                str = summary;
                TextKt.Text--4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer7, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, bodyMedium, composer7, ($dirty2 >> 3) & 14, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                composer8.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer8);
                ComposerKt.sourceInformationMarkerEnd(composer8);
                ComposerKt.sourceInformationMarkerEnd(composer8);
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Alignment topCenter = Alignment.Companion.getTopCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(topCenter, false);
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap currentCompositionLocalMap3 = $composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer3, modifierFillMaxSize$default);
                constructor = ComposeUiNode.Companion.getConstructor();
                int i8 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function1 = constructor;
                    $composer3.createNode(function1);
                } else {
                    function1 = constructor;
                    $composer3.useNode();
                }
                composer2 = Updater.constructor-impl($composer3);
                Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer2.getInserting()) {
                    i = 54;
                } else {
                    i = 54;
                    if (!Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(iHashCode))) {
                    }
                    Updater.set-impl(composer2, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                    int i9 = (i8 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                    int i10 = ((i >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1176066993, "C94@3783L21,92@3666L254:ComposeScreens.kt#7v8o1v");
                    Modifier modifier2 = PaddingKt.padding-VpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(720), 1, (Object) null), 0.0f, 1, (Object) null), ScrollKt.rememberScrollState(0, $composer3, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), Dp.constructor-impl(18), Dp.constructor-impl(8));
                    int i11 = ($dirty2 << 3) & 7168;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer3, ((i11 >> 3) & 14) | ((i11 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = $composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier($composer3, modifier2);
                    constructor2 = ComposeUiNode.Companion.getConstructor();
                    int i12 = ((((i11 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function2 = constructor2;
                        $composer3.createNode(function2);
                    } else {
                        function2 = constructor2;
                        $composer3.useNode();
                    }
                    composer3 = Updater.constructor-impl($composer3);
                    Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer3, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer3.getInserting()) {
                        composer4 = $composer3;
                    } else {
                        composer4 = $composer3;
                        if (!Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode2))) {
                        }
                        Updater.set-impl(composer3, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
                        int i13 = (i12 >> 6) & 14;
                        Composer composer9 = composer4;
                        ComposerKt.sourceInformationMarkerStart(composer9, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        function4 = function3;
                        function4.invoke(ColumnScopeInstance.INSTANCE, composer9, Integer.valueOf(((i11 >> 6) & 112) | 6));
                        ComposerKt.sourceInformationMarkerEnd(composer9);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    composer3.updateRememberedValue(Integer.valueOf(iHashCode2));
                    composer3.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash4);
                    Updater.set-impl(composer3, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
                    int i14 = (i12 >> 6) & 14;
                    Composer composer10 = composer4;
                    ComposerKt.sourceInformationMarkerStart(composer10, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    function4 = function3;
                    function4.invoke(ColumnScopeInstance.INSTANCE, composer10, Integer.valueOf(((i11 >> 6) & 112) | 6));
                    ComposerKt.sourceInformationMarkerEnd(composer10);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                composer2.updateRememberedValue(Integer.valueOf(iHashCode));
                composer2.apply(Integer.valueOf(iHashCode), setCompositeKeyHash3);
                Updater.set-impl(composer2, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                int i15 = (i8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                int i16 = ((i >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1176066993, "C94@3783L21,92@3666L254:ComposeScreens.kt#7v8o1v");
                Modifier modifier3 = PaddingKt.padding-VpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(720), 1, (Object) null), 0.0f, 1, (Object) null), ScrollKt.rememberScrollState(0, $composer3, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), Dp.constructor-impl(18), Dp.constructor-impl(8));
                int i17 = ($dirty2 << 3) & 7168;
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer3, ((i17 >> 3) & 14) | ((i17 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap currentCompositionLocalMap5 = $composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier($composer3, modifier3);
                constructor2 = ComposeUiNode.Companion.getConstructor();
                int i18 = ((((i17 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function2 = constructor2;
                    $composer3.createNode(function2);
                } else {
                    function2 = constructor2;
                    $composer3.useNode();
                }
                composer3 = Updater.constructor-impl($composer3);
                Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer3, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer3.getInserting()) {
                    composer4 = $composer3;
                    if (!Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode2))) {
                    }
                    Updater.set-impl(composer3, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
                    int i19 = (i18 >> 6) & 14;
                    Composer composer11 = composer4;
                    ComposerKt.sourceInformationMarkerStart(composer11, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    function4 = function3;
                    function4.invoke(ColumnScopeInstance.INSTANCE, composer11, Integer.valueOf(((i17 >> 6) & 112) | 6));
                    ComposerKt.sourceInformationMarkerEnd(composer11);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer4 = $composer3;
                }
                composer3.updateRememberedValue(Integer.valueOf(iHashCode2));
                composer3.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash5);
                Updater.set-impl(composer3, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
                int i110 = (i18 >> 6) & 14;
                Composer composer12 = composer4;
                ComposerKt.sourceInformationMarkerStart(composer12, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                function4 = function3;
                function4.invoke(ColumnScopeInstance.INSTANCE, composer12, Integer.valueOf(((i17 >> 6) & 112) | 6));
                ComposerKt.sourceInformationMarkerEnd(composer12);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composer6.updateRememberedValue(Integer.valueOf(iHashCode4));
            composer6.apply(Integer.valueOf(iHashCode4), setCompositeKeyHash2);
            Updater.set-impl(composer6, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
            int i20 = (i5 >> 6) & 14;
            Composer composer13 = composer;
            ComposerKt.sourceInformationMarkerStart(composer13, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
            int i21 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer13, 627662830, "C86@3328L10,86@3294L90,87@3397L29,88@3475L10,89@3536L11,88@3439L126:ComposeScreens.kt#7v8o1v");
            Composer composer14 = composer;
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer13, MaterialTheme.$stable).getHeadlineMedium(), composer13, ($dirty2 & 14) | 196608, 0, 65502);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), composer13, 6);
            TextStyle bodyMedium2 = MaterialTheme.INSTANCE.getTypography(composer13, MaterialTheme.$stable).getBodyMedium();
            str = summary;
            TextKt.Text--4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer13, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, bodyMedium2, composer13, ($dirty2 >> 3) & 14, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composer13);
            ComposerKt.sourceInformationMarkerEnd(composer13);
            composer14.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer14);
            ComposerKt.sourceInformationMarkerEnd(composer14);
            ComposerKt.sourceInformationMarkerEnd(composer14);
            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Alignment topCenter2 = Alignment.Companion.getTopCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(topCenter2, false);
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap6 = $composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier($composer3, modifierFillMaxSize$default2);
            constructor = ComposeUiNode.Companion.getConstructor();
            int i22 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function1 = constructor;
                $composer3.createNode(function1);
            } else {
                function1 = constructor;
                $composer3.useNode();
            }
            composer2 = Updater.constructor-impl($composer3);
            Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer2.getInserting()) {
                i = 54;
                if (!Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(iHashCode))) {
                }
                Updater.set-impl(composer2, modifierMaterializeModifier6, ComposeUiNode.Companion.getSetModifier());
                int i111 = (i22 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                int i112 = ((i >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1176066993, "C94@3783L21,92@3666L254:ComposeScreens.kt#7v8o1v");
                Modifier modifier4 = PaddingKt.padding-VpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(720), 1, (Object) null), 0.0f, 1, (Object) null), ScrollKt.rememberScrollState(0, $composer3, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), Dp.constructor-impl(18), Dp.constructor-impl(8));
                int i113 = ($dirty2 << 3) & 7168;
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer3, ((i113 >> 3) & 14) | ((i113 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap currentCompositionLocalMap7 = $composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier($composer3, modifier4);
                constructor2 = ComposeUiNode.Companion.getConstructor();
                int i114 = ((((i113 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function2 = constructor2;
                    $composer3.createNode(function2);
                } else {
                    function2 = constructor2;
                    $composer3.useNode();
                }
                composer3 = Updater.constructor-impl($composer3);
                Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer3, currentCompositionLocalMap7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer3.getInserting()) {
                    composer4 = $composer3;
                    if (!Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode2))) {
                    }
                    Updater.set-impl(composer3, modifierMaterializeModifier7, ComposeUiNode.Companion.getSetModifier());
                    int i115 = (i114 >> 6) & 14;
                    Composer composer15 = composer4;
                    ComposerKt.sourceInformationMarkerStart(composer15, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    function4 = function3;
                    function4.invoke(ColumnScopeInstance.INSTANCE, composer15, Integer.valueOf(((i113 >> 6) & 112) | 6));
                    ComposerKt.sourceInformationMarkerEnd(composer15);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer4 = $composer3;
                }
                composer3.updateRememberedValue(Integer.valueOf(iHashCode2));
                composer3.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash7);
                Updater.set-impl(composer3, modifierMaterializeModifier7, ComposeUiNode.Companion.getSetModifier());
                int i116 = (i114 >> 6) & 14;
                Composer composer16 = composer4;
                ComposerKt.sourceInformationMarkerStart(composer16, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                function4 = function3;
                function4.invoke(ColumnScopeInstance.INSTANCE, composer16, Integer.valueOf(((i113 >> 6) & 112) | 6));
                ComposerKt.sourceInformationMarkerEnd(composer16);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                i = 54;
            }
            composer2.updateRememberedValue(Integer.valueOf(iHashCode));
            composer2.apply(Integer.valueOf(iHashCode), setCompositeKeyHash6);
            Updater.set-impl(composer2, modifierMaterializeModifier6, ComposeUiNode.Companion.getSetModifier());
            int i117 = (i22 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
            int i118 = ((i >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1176066993, "C94@3783L21,92@3666L254:ComposeScreens.kt#7v8o1v");
            Modifier modifier5 = PaddingKt.padding-VpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(720), 1, (Object) null), 0.0f, 1, (Object) null), ScrollKt.rememberScrollState(0, $composer3, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), Dp.constructor-impl(18), Dp.constructor-impl(8));
            int i119 = ($dirty2 << 3) & 7168;
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer3, ((i119 >> 3) & 14) | ((i119 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap8 = $composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier($composer3, modifier5);
            constructor2 = ComposeUiNode.Companion.getConstructor();
            int i1110 = ((((i119 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function2 = constructor2;
                $composer3.createNode(function2);
            } else {
                function2 = constructor2;
                $composer3.useNode();
            }
            composer3 = Updater.constructor-impl($composer3);
            Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy6, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer3.getInserting()) {
                composer4 = $composer3;
                if (!Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode2))) {
                }
                Updater.set-impl(composer3, modifierMaterializeModifier8, ComposeUiNode.Companion.getSetModifier());
                int i1111 = (i1110 >> 6) & 14;
                Composer composer17 = composer4;
                ComposerKt.sourceInformationMarkerStart(composer17, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                function4 = function3;
                function4.invoke(ColumnScopeInstance.INSTANCE, composer17, Integer.valueOf(((i119 >> 6) & 112) | 6));
                ComposerKt.sourceInformationMarkerEnd(composer17);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer4 = $composer3;
            }
            composer3.updateRememberedValue(Integer.valueOf(iHashCode2));
            composer3.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash8);
            Updater.set-impl(composer3, modifierMaterializeModifier8, ComposeUiNode.Companion.getSetModifier());
            int i1112 = (i1110 >> 6) & 14;
            Composer composer18 = composer4;
            ComposerKt.sourceInformationMarkerStart(composer18, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            function4 = function3;
            function4.invoke(ColumnScopeInstance.INSTANCE, composer18, Integer.valueOf(((i119 >> 6) & 112) | 6));
            ComposerKt.sourceInformationMarkerEnd(composer18);
            composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            str = summary;
            function4 = function3;
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda46
                public final Object invoke(Object obj, Object obj2) {
                    return ComposeScreensKt.PageFrame$lambda$1(title, str, function4, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:63:0x026b  */
    public static final void GridPage(final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed) {
        MutableState rows$delegate;
        MutableState rows$delegate2;
        MutableState rows$delegate3;
        MutableState diagnostics$delegate;
        MutableState message$delegate;
        Composer $composer2 = $composer.startRestartGroup(-1261924571);
        ComposerKt.sourceInformation($composer2, "C(GridPage)N(onOpenMargins,onOpenIconFix)118@4540L23,118@4523L40,119@4597L23,119@4580L40,120@4659L24,120@4642L41,121@4703L38,122@4765L31,123@4815L34,124@4866L24,126@4917L443,126@4896L464,138@5425L3538,138@5365L3598:ComposeScreens.kt#7v8o1v");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if ($composer2.shouldExecute(($dirty2 & 19) != 18, $dirty2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1261924571, $dirty2, -1, "com.yu4032.olaunchermod.GridPage (ComposeScreens.kt:117)");
            }
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart($composer2, -1528731876, "CC(remember):ComposeScreens.kt#9igjgp");
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda34
                    public final Object invoke() {
                        return ComposeScreensKt.GridPage$lambda$0$0();
                    }
                };
                $composer2.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final MutableState columns$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue, $composer2, 48);
            Object[] objArr2 = new Object[0];
            ComposerKt.sourceInformationMarkerStart($composer2, -1528730052, "CC(remember):ComposeScreens.kt#9igjgp");
            Object objRememberedValue2 = $composer2.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                Object obj2 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda35
                    public final Object invoke() {
                        return ComposeScreensKt.GridPage$lambda$3$0();
                    }
                };
                $composer2.updateRememberedValue(obj2);
                objRememberedValue2 = obj2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            MutableState rows$delegate4 = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) objRememberedValue2, $composer2, 48);
            Object[] objArr3 = new Object[0];
            ComposerKt.sourceInformationMarkerStart($composer2, -1528728067, "CC(remember):ComposeScreens.kt#9igjgp");
            Object objRememberedValue3 = $composer2.rememberedValue();
            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                Object obj3 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda36
                    public final Object invoke() {
                        return ComposeScreensKt.GridPage$lambda$6$0();
                    }
                };
                $composer2.updateRememberedValue(obj3);
                objRememberedValue3 = obj3;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            MutableState keepEmpty$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr3, (Function0) objRememberedValue3, $composer2, 48);
            ComposerKt.sourceInformationMarkerStart($composer2, -1528726645, "CC(remember):ComposeScreens.kt#9igjgp");
            Object objRememberedValue4 = $composer2.rememberedValue();
            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default = SnapshotStateKt.mutableStateOf$default("读取桌面设置…", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(objMutableStateOf$default);
                objRememberedValue4 = objMutableStateOf$default;
            }
            MutableState mutableState = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerStart($composer2, -1528724668, "CC(remember):ComposeScreens.kt#9igjgp");
            Object objRememberedValue5 = $composer2.rememberedValue();
            if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(objMutableStateOf$default2);
                objRememberedValue5 = objMutableStateOf$default2;
            }
            MutableState diagnostics$delegate2 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerStart($composer2, -1528723065, "CC(remember):ComposeScreens.kt#9igjgp");
            Object objRememberedValue6 = $composer2.rememberedValue();
            if (objRememberedValue6 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default3 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(objMutableStateOf$default3);
                objRememberedValue6 = objMutableStateOf$default3;
            }
            final MutableState saving$delegate = (MutableState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer2, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue7 = $composer2.rememberedValue();
            if (objRememberedValue7 == Composer.Companion.getEmpty()) {
                objRememberedValue7 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(objRememberedValue7);
            }
            final CoroutineScope scope = (CoroutineScope) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -1528719392, "CC(remember):ComposeScreens.kt#9igjgp");
            boolean zChanged = $composer2.changed(columns$delegate) | $composer2.changed(rows$delegate4) | $composer2.changed(keepEmpty$delegate);
            ComposeScreensKt$GridPage$1$1 composeScreensKt$GridPage$1$1RememberedValue = $composer2.rememberedValue();
            if (zChanged) {
                rows$delegate = rows$delegate4;
            } else {
                rows$delegate = rows$delegate4;
                if (composeScreensKt$GridPage$1$1RememberedValue != Composer.Companion.getEmpty()) {
                    diagnostics$delegate = diagnostics$delegate2;
                    rows$delegate3 = rows$delegate;
                    message$delegate = mutableState;
                    rows$delegate2 = keepEmpty$delegate;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                EffectsKt.LaunchedEffect(unit, (Function2) composeScreensKt$GridPage$1$1RememberedValue, $composer2, 6);
                final MutableState rows$delegate5 = rows$delegate3;
                final MutableState keepEmpty$delegate2 = rows$delegate2;
                final MutableState message$delegate2 = message$delegate;
                final MutableState diagnostics$delegate3 = diagnostics$delegate;
                PageFrame("OLauncherMod", "ColorOS 17.5.5 · 自定义桌面网格与工作区布局", ComposableLambdaKt.rememberComposableLambda(-1914406876, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda37
                    public final Object invoke(Object obj4, Object obj5, Object obj6) {
                        return ComposeScreensKt.GridPage$lambda$19(columns$delegate, rows$delegate5, scope, keepEmpty$delegate2, saving$delegate, message$delegate2, diagnostics$delegate3, function0, function1, (ColumnScope) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                    }
                }, $composer2, 54), $composer2, 438);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            MutableState mutableState2 = rows$delegate;
            rows$delegate2 = keepEmpty$delegate;
            rows$delegate3 = mutableState2;
            diagnostics$delegate = diagnostics$delegate2;
            message$delegate = mutableState;
            composeScreensKt$GridPage$1$1RememberedValue = new ComposeScreensKt$GridPage$1$1(columns$delegate, rows$delegate3, rows$delegate2, message$delegate, diagnostics$delegate, null);
            $composer2.updateRememberedValue(composeScreensKt$GridPage$1$1RememberedValue);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            EffectsKt.LaunchedEffect(unit, (Function2) composeScreensKt$GridPage$1$1RememberedValue, $composer2, 6);
            final MutableState rows$delegate6 = rows$delegate3;
            final MutableState keepEmpty$delegate3 = rows$delegate2;
            final MutableState message$delegate3 = message$delegate;
            final MutableState diagnostics$delegate4 = diagnostics$delegate;
            PageFrame("OLauncherMod", "ColorOS 17.5.5 · 自定义桌面网格与工作区布局", ComposableLambdaKt.rememberComposableLambda(-1914406876, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda37
                public final Object invoke(Object obj4, Object obj5, Object obj6) {
                    return ComposeScreensKt.GridPage$lambda$19(columns$delegate, rows$delegate6, scope, keepEmpty$delegate3, saving$delegate, message$delegate3, diagnostics$delegate4, function0, function1, (ColumnScope) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                }
            }, $composer2, 54), $composer2, 438);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda38
                public final Object invoke(Object obj4, Object obj5) {
                    return ComposeScreensKt.GridPage$lambda$20(function0, function1, $changed, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState GridPage$lambda$0$0() {
        return SnapshotStateKt.mutableStateOf$default("8", (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    private static final String GridPage$lambda$1(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState GridPage$lambda$3$0() {
        return SnapshotStateKt.mutableStateOf$default("4", (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    private static final String GridPage$lambda$4(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState GridPage$lambda$6$0() {
        return SnapshotStateKt.mutableStateOf$default(true, (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean GridPage$lambda$7(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GridPage$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String GridPage$lambda$10(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String GridPage$lambda$13(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final boolean GridPage$lambda$16(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GridPage$lambda$17(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GridPage$lambda$19(final MutableState $columns$delegate, final MutableState $rows$delegate, final CoroutineScope $scope, final MutableState $keepEmpty$delegate, final MutableState $saving$delegate, final MutableState $message$delegate, final MutableState $diagnostics$delegate, final Function0 $onOpenMargins, final Function0 $onOpenIconFix, ColumnScope $this$PageFrame, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$PageFrame, "$this$PageFrame");
        ComposerKt.sourceInformation($composer, "C139@5488L2382,139@5435L2435,187@7956L177,187@7880L253,194@8143L98,198@8302L169,198@8251L220,205@8524L394,205@8481L437,215@8927L30:ComposeScreens.kt#7v8o1v");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1914406876, $changed, -1, "com.yu4032.olaunchermod.GridPage.<anonymous> (ComposeScreens.kt:139)");
            }
            SettingsSurface("桌面网格", "横屏参数；竖屏自动交换行列，不改变持久化图标坐标。", ComposableLambdaKt.rememberComposableLambda(1505558961, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ComposeScreensKt.GridPage$lambda$19$0($columns$delegate, $rows$delegate, $scope, $keepEmpty$delegate, $saving$delegate, $message$delegate, $diagnostics$delegate, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 438);
            SettingsSurface("工作区与 Dock 位置", "横屏、竖屏分别调整工作区边距及 Dock 栏垂直位移，支持滑块、精确输入及重置。", ComposableLambdaKt.rememberComposableLambda(-1073589272, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ComposeScreensKt.GridPage$lambda$19$1($onOpenMargins, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 438);
            SettingsSurface("指示器快捷入口", "指定点击「问小布」时打开的活动。", ComposableSingletons$ComposeScreensKt.INSTANCE.m8getLambda$125099543$OLauncherMod_debug(), $composer, 438);
            SettingsSurface("图标替换", "将桌面应用图标替换为其他应用图标或自定义图片。", ComposableLambdaKt.rememberComposableLambda(823390186, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ComposeScreensKt.GridPage$lambda$19$2($onOpenIconFix, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 438);
            SettingsSurface("运行状态", "模型加载边界与工作区测量报告。", ComposableLambdaKt.rememberComposableLambda(1771879915, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ComposeScreensKt.GridPage$lambda$19$3($scope, $diagnostics$delegate, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 438);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(26)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x01af  */
    /* JADX WARN: Code duplicated, block: B:31:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:32:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:36:0x0255  */
    /* JADX WARN: Code duplicated, block: B:39:0x0260  */
    /* JADX WARN: Code duplicated, block: B:40:0x0263  */
    /* JADX WARN: Code duplicated, block: B:44:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:47:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:48:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:51:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:55:0x03fc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:59:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:62:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:63:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:66:0x0517  */
    /* JADX WARN: Code duplicated, block: B:69:0x052a  */
    /* JADX WARN: Code duplicated, block: B:70:0x052d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0606  */
    /* JADX WARN: Code duplicated, block: B:78:0x0612  */
    /* JADX WARN: Code duplicated, block: B:82:0x0689  */
    /* JADX WARN: Code duplicated, block: B:86:0x0693  */
    /* JADX WARN: Code duplicated, block: B:89:0x0707  */
    public static final Unit GridPage$lambda$19$0(final MutableState $columns$delegate, final MutableState $rows$delegate, final CoroutineScope $scope, final MutableState $keepEmpty$delegate, final MutableState $saving$delegate, final MutableState $message$delegate, final MutableState $diagnostics$delegate, ColumnScope $this$SettingsSurface, Composer $composer, int $changed) {
        int i;
        boolean zChanged;
        Object objRememberedValue;
        Composer composer;
        Composer composer2;
        boolean zChanged2;
        Object objRememberedValue2;
        Composer composer3;
        int iHashCode;
        Function0 constructor;
        Function0 function0;
        Composer composer4;
        int iHashCode2;
        Function0 constructor2;
        Function0 function1;
        Composer composer5;
        Composer composer6;
        boolean zChanged3;
        Object objRememberedValue3;
        Composer composer7;
        boolean zChanged4;
        Object objRememberedValue4;
        Intrinsics.checkNotNullParameter($this$SettingsSurface, "$this$SettingsSurface");
        ComposerKt.sourceInformation($composer, "C140@5502L788,154@6347L10,155@6409L11,154@6303L135,156@6451L465,168@7050L679,183@7744L46,165@6929L861,184@7839L10,184@7803L57:ComposeScreens.kt#7v8o1v");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1505558961, $changed, -1, "com.yu4032.olaunchermod.GridPage.<anonymous>.<anonymous> (ComposeScreens.kt:140)");
            }
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12));
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier = Modifier.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontal, Alignment.Companion.getTop(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor3 = ComposeUiNode.Companion.getConstructor();
            int i2 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(constructor3);
            } else {
                $composer.useNode();
            }
            Composer composer8 = Updater.constructor-impl($composer);
            Updater.set-impl(composer8, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer8, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer8.getInserting()) {
                i = 48;
            } else {
                i = 48;
                if (!Intrinsics.areEqual(composer8.rememberedValue(), Integer.valueOf(iHashCode3))) {
                }
                Updater.set-impl(composer8, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i3 = (i2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((i >> 6) & 112) | 6;
                RowScope rowScope = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1157585797, "C142@5649L46,141@5577L344,148@6007L43,147@5938L338:ComposeScreens.kt#7v8o1v");
                String strGridPage$lambda$1 = GridPage$lambda$1($columns$delegate);
                KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getNumber-PjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1486680827, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged = $composer.changed($columns$delegate);
                objRememberedValue = $composer.rememberedValue();
                if (zChanged) {
                    composer = $composer;
                } else {
                    composer = $composer;
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    OutlinedTextFieldKt.OutlinedTextField(strGridPage$lambda$1, (Function1) objRememberedValue, modifierWeight$default, false, false, (TextStyle) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m14getLambda$1883244557$OLauncherMod_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1572864, 12779520, 0, 8224696);
                    composer2 = composer;
                    String strGridPage$lambda$4 = GridPage$lambda$4($rows$delegate);
                    KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getNumber-PjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    Modifier modifierWeight$default2 = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart(composer2, 1486692280, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged2 = composer2.changed($rows$delegate);
                    objRememberedValue2 = composer2.rememberedValue();
                    if (zChanged2) {
                        composer3 = composer2;
                    } else {
                        composer3 = composer2;
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        OutlinedTextFieldKt.OutlinedTextField(strGridPage$lambda$4, (Function1) objRememberedValue2, modifierWeight$default2, false, false, (TextStyle) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m15getLambda$1932044132$OLauncherMod_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, keyboardOptions2, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer3, 1572864, 12779520, 0, 8224696);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        TextKt.Text--4IGK_g("列数 4–8，行数 3–8", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 6, 0, 65530);
                        Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier2 = Modifier.Companion;
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifier2);
                        constructor = ComposeUiNode.Companion.getConstructor();
                        int i5 = ((((384 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            function0 = constructor;
                            $composer.createNode(function0);
                        } else {
                            function0 = constructor;
                            $composer.useNode();
                        }
                        composer4 = Updater.constructor-impl($composer);
                        Updater.set-impl(composer4, measurePolicyRowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer4, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!composer4.getInserting() || !Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(iHashCode))) {
                            composer4.updateRememberedValue(Integer.valueOf(iHashCode));
                            composer4.apply(Integer.valueOf(iHashCode), setCompositeKeyHash2);
                        }
                        Updater.set-impl(composer4, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                        int i6 = (i5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i7 = ((384 >> 6) & 112) | 6;
                        RowScope rowScope2 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer, -410845584, "C157@6521L299,163@6883L18,163@6837L65:ComposeScreens.kt#7v8o1v");
                        Modifier modifierWeight$default3 = RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap currentCompositionLocalMap3 = $composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default3);
                        constructor2 = ComposeUiNode.Companion.getConstructor();
                        int i8 = ((((0 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            function1 = constructor2;
                            $composer.createNode(function1);
                        } else {
                            function1 = constructor2;
                            $composer.useNode();
                        }
                        composer5 = Updater.constructor-impl($composer);
                        Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer5, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (composer5.getInserting()) {
                            composer6 = $composer;
                        } else {
                            composer6 = $composer;
                            if (!Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(iHashCode2))) {
                            }
                            Updater.set-impl(composer5, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                            int i9 = (i8 >> 6) & 14;
                            Composer composer9 = composer6;
                            ComposerKt.sourceInformationMarkerStart(composer9, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                            int i10 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer9, -856793924, "C158@6571L44,160@6705L10,161@6773L11,159@6636L166:ComposeScreens.kt#7v8o1v");
                            TextKt.Text--4IGK_g("保留空位", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer9, 196614, 0, 131038);
                            TextKt.Text--4IGK_g("禁止系统在启动时紧凑重排图标", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer9, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer9, MaterialTheme.$stable).getBodySmall(), composer9, 6, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd(composer9);
                            ComposerKt.sourceInformationMarkerEnd(composer9);
                            composer6.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer6);
                            ComposerKt.sourceInformationMarkerEnd(composer6);
                            ComposerKt.sourceInformationMarkerEnd(composer6);
                            boolean zGridPage$lambda$7 = GridPage$lambda$7($keepEmpty$delegate);
                            ComposerKt.sourceInformationMarkerStart($composer, -1675809848, "CC(remember):ComposeScreens.kt#9igjgp");
                            zChanged3 = $composer.changed($keepEmpty$delegate);
                            objRememberedValue3 = $composer.rememberedValue();
                            if (zChanged3) {
                                composer7 = $composer;
                            } else {
                                composer7 = $composer;
                                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer7);
                                SwitchKt.Switch(zGridPage$lambda$7, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                                ComposerKt.sourceInformationMarkerEnd(composer7);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                boolean z = !GridPage$lambda$16($saving$delegate);
                                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                                ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                                zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                                objRememberedValue4 = $composer.rememberedValue();
                                if (zChanged4 || objRememberedValue4 == Composer.Companion.getEmpty()) {
                                    Object obj = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                        public final Object invoke() {
                                            return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                        }
                                    };
                                    $composer.updateRememberedValue(obj);
                                    objRememberedValue4 = obj;
                                }
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                        return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, $composer, 54), $composer, 805306416, 504);
                                TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            Object obj2 = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda54
                                public final Object invoke(Object obj3) {
                                    return ComposeScreensKt.GridPage$lambda$19$0$1$1$0($keepEmpty$delegate, ((Boolean) obj3).booleanValue());
                                }
                            };
                            $composer.updateRememberedValue(obj2);
                            objRememberedValue3 = obj2;
                            ComposerKt.sourceInformationMarkerEnd(composer7);
                            SwitchKt.Switch(zGridPage$lambda$7, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                            ComposerKt.sourceInformationMarkerEnd(composer7);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            boolean z2 = !GridPage$lambda$16($saving$delegate);
                            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                            ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                            zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                            objRememberedValue4 = $composer.rememberedValue();
                            if (zChanged4) {
                                Object obj3 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                    public final Object invoke() {
                                        return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                    }
                                };
                                $composer.updateRememberedValue(obj3);
                                objRememberedValue4 = obj3;
                            } else {
                                Object obj4 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                    public final Object invoke() {
                                        return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                    }
                                };
                                $composer.updateRememberedValue(obj4);
                                objRememberedValue4 = obj4;
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default2, z2, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                                public final Object invoke(Object obj5, Object obj6, Object obj7) {
                                    return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj5, (Composer) obj6, ((Integer) obj7).intValue());
                                }
                            }, $composer, 54), $composer, 805306416, 504);
                            TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        composer5.updateRememberedValue(Integer.valueOf(iHashCode2));
                        composer5.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash3);
                        Updater.set-impl(composer5, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                        int i11 = (i8 >> 6) & 14;
                        Composer composer10 = composer6;
                        ComposerKt.sourceInformationMarkerStart(composer10, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                        int i12 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer10, -856793924, "C158@6571L44,160@6705L10,161@6773L11,159@6636L166:ComposeScreens.kt#7v8o1v");
                        TextKt.Text--4IGK_g("保留空位", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer10, 196614, 0, 131038);
                        TextKt.Text--4IGK_g("禁止系统在启动时紧凑重排图标", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer10, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer10, MaterialTheme.$stable).getBodySmall(), composer10, 6, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd(composer10);
                        ComposerKt.sourceInformationMarkerEnd(composer10);
                        composer6.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        boolean zGridPage$lambda$8 = GridPage$lambda$7($keepEmpty$delegate);
                        ComposerKt.sourceInformationMarkerStart($composer, -1675809848, "CC(remember):ComposeScreens.kt#9igjgp");
                        zChanged3 = $composer.changed($keepEmpty$delegate);
                        objRememberedValue3 = $composer.rememberedValue();
                        if (zChanged3) {
                            composer7 = $composer;
                            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer7);
                            SwitchKt.Switch(zGridPage$lambda$8, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                            ComposerKt.sourceInformationMarkerEnd(composer7);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            boolean z3 = !GridPage$lambda$16($saving$delegate);
                            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                            ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                            zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                            objRememberedValue4 = $composer.rememberedValue();
                            if (zChanged4) {
                                Object obj5 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                    public final Object invoke() {
                                        return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                    }
                                };
                                $composer.updateRememberedValue(obj5);
                                objRememberedValue4 = obj5;
                            } else {
                                Object obj6 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                    public final Object invoke() {
                                        return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                    }
                                };
                                $composer.updateRememberedValue(obj6);
                                objRememberedValue4 = obj6;
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default3, z3, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                                public final Object invoke(Object obj7, Object obj8, Object obj9) {
                                    return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj7, (Composer) obj8, ((Integer) obj9).intValue());
                                }
                            }, $composer, 54), $composer, 805306416, 504);
                            TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer7 = $composer;
                        }
                        Object obj7 = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda54
                            public final Object invoke(Object obj8) {
                                return ComposeScreensKt.GridPage$lambda$19$0$1$1$0($keepEmpty$delegate, ((Boolean) obj8).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(obj7);
                        objRememberedValue3 = obj7;
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        SwitchKt.Switch(zGridPage$lambda$8, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        boolean z4 = !GridPage$lambda$16($saving$delegate);
                        Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                        zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                        objRememberedValue4 = $composer.rememberedValue();
                        if (zChanged4) {
                            Object obj8 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                public final Object invoke() {
                                    return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                }
                            };
                            $composer.updateRememberedValue(obj8);
                            objRememberedValue4 = obj8;
                        } else {
                            Object obj9 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                public final Object invoke() {
                                    return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                }
                            };
                            $composer.updateRememberedValue(obj9);
                            objRememberedValue4 = obj9;
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default4, z4, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                            public final Object invoke(Object obj10, Object obj11, Object obj12) {
                                return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj10, (Composer) obj11, ((Integer) obj12).intValue());
                            }
                        }, $composer, 54), $composer, 805306416, 504);
                        TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    objRememberedValue2 = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda53
                        public final Object invoke(Object obj10) {
                            return ComposeScreensKt.GridPage$lambda$19$0$0$1$0($rows$delegate, (String) obj10);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue2);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    OutlinedTextFieldKt.OutlinedTextField(strGridPage$lambda$4, (Function1) objRememberedValue2, modifierWeight$default2, false, false, (TextStyle) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m15getLambda$1932044132$OLauncherMod_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, keyboardOptions2, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer3, 1572864, 12779520, 0, 8224696);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    TextKt.Text--4IGK_g("列数 4–8，行数 3–8", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 6, 0, 65530);
                    Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier3 = Modifier.Companion;
                    MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = $composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier($composer, modifier3);
                    constructor = ComposeUiNode.Companion.getConstructor();
                    int i13 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function0 = constructor;
                        $composer.createNode(function0);
                    } else {
                        function0 = constructor;
                        $composer.useNode();
                    }
                    composer4 = Updater.constructor-impl($composer);
                    Updater.set-impl(composer4, measurePolicyRowMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer4, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!composer4.getInserting()) {
                    }
                    composer4.updateRememberedValue(Integer.valueOf(iHashCode));
                    composer4.apply(Integer.valueOf(iHashCode), setCompositeKeyHash4);
                    Updater.set-impl(composer4, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
                    int i14 = (i13 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i15 = ((384 >> 6) & 112) | 6;
                    RowScope rowScope3 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, -410845584, "C157@6521L299,163@6883L18,163@6837L65:ComposeScreens.kt#7v8o1v");
                    Modifier modifierWeight$default4 = RowScope.weight$default(rowScope3, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap currentCompositionLocalMap5 = $composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default4);
                    constructor2 = ComposeUiNode.Companion.getConstructor();
                    int i16 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function1 = constructor2;
                        $composer.createNode(function1);
                    } else {
                        function1 = constructor2;
                        $composer.useNode();
                    }
                    composer5 = Updater.constructor-impl($composer);
                    Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer5, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer5.getInserting()) {
                        composer6 = $composer;
                        if (!Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(iHashCode2))) {
                        }
                        Updater.set-impl(composer5, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
                        int i17 = (i16 >> 6) & 14;
                        Composer composer11 = composer6;
                        ComposerKt.sourceInformationMarkerStart(composer11, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                        int i18 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer11, -856793924, "C158@6571L44,160@6705L10,161@6773L11,159@6636L166:ComposeScreens.kt#7v8o1v");
                        TextKt.Text--4IGK_g("保留空位", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer11, 196614, 0, 131038);
                        TextKt.Text--4IGK_g("禁止系统在启动时紧凑重排图标", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer11, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11, MaterialTheme.$stable).getBodySmall(), composer11, 6, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd(composer11);
                        ComposerKt.sourceInformationMarkerEnd(composer11);
                        composer6.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        boolean zGridPage$lambda$9 = GridPage$lambda$7($keepEmpty$delegate);
                        ComposerKt.sourceInformationMarkerStart($composer, -1675809848, "CC(remember):ComposeScreens.kt#9igjgp");
                        zChanged3 = $composer.changed($keepEmpty$delegate);
                        objRememberedValue3 = $composer.rememberedValue();
                        if (zChanged3) {
                            composer7 = $composer;
                            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer7);
                            SwitchKt.Switch(zGridPage$lambda$9, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                            ComposerKt.sourceInformationMarkerEnd(composer7);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            boolean z5 = !GridPage$lambda$16($saving$delegate);
                            Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                            ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                            zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                            objRememberedValue4 = $composer.rememberedValue();
                            if (zChanged4) {
                                Object obj10 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                    public final Object invoke() {
                                        return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                    }
                                };
                                $composer.updateRememberedValue(obj10);
                                objRememberedValue4 = obj10;
                            } else {
                                Object obj11 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                    public final Object invoke() {
                                        return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                    }
                                };
                                $composer.updateRememberedValue(obj11);
                                objRememberedValue4 = obj11;
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default5, z5, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                                public final Object invoke(Object obj12, Object obj13, Object obj14) {
                                    return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj12, (Composer) obj13, ((Integer) obj14).intValue());
                                }
                            }, $composer, 54), $composer, 805306416, 504);
                            TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer7 = $composer;
                        }
                        Object obj12 = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda54
                            public final Object invoke(Object obj13) {
                                return ComposeScreensKt.GridPage$lambda$19$0$1$1$0($keepEmpty$delegate, ((Boolean) obj13).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(obj12);
                        objRememberedValue3 = obj12;
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        SwitchKt.Switch(zGridPage$lambda$9, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        boolean z6 = !GridPage$lambda$16($saving$delegate);
                        Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                        zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                        objRememberedValue4 = $composer.rememberedValue();
                        if (zChanged4) {
                            Object obj13 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                public final Object invoke() {
                                    return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                }
                            };
                            $composer.updateRememberedValue(obj13);
                            objRememberedValue4 = obj13;
                        } else {
                            Object obj14 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                public final Object invoke() {
                                    return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                }
                            };
                            $composer.updateRememberedValue(obj14);
                            objRememberedValue4 = obj14;
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default6, z6, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                            public final Object invoke(Object obj15, Object obj16, Object obj17) {
                                return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj15, (Composer) obj16, ((Integer) obj17).intValue());
                            }
                        }, $composer, 54), $composer, 805306416, 504);
                        TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer6 = $composer;
                    }
                    composer5.updateRememberedValue(Integer.valueOf(iHashCode2));
                    composer5.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash5);
                    Updater.set-impl(composer5, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
                    int i19 = (i16 >> 6) & 14;
                    Composer composer12 = composer6;
                    ComposerKt.sourceInformationMarkerStart(composer12, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                    int i110 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer12, -856793924, "C158@6571L44,160@6705L10,161@6773L11,159@6636L166:ComposeScreens.kt#7v8o1v");
                    TextKt.Text--4IGK_g("保留空位", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer12, 196614, 0, 131038);
                    TextKt.Text--4IGK_g("禁止系统在启动时紧凑重排图标", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer12, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer12, MaterialTheme.$stable).getBodySmall(), composer12, 6, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    composer6.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    boolean zGridPage$lambda$10 = GridPage$lambda$7($keepEmpty$delegate);
                    ComposerKt.sourceInformationMarkerStart($composer, -1675809848, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged3 = $composer.changed($keepEmpty$delegate);
                    objRememberedValue3 = $composer.rememberedValue();
                    if (zChanged3) {
                        composer7 = $composer;
                        if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        SwitchKt.Switch(zGridPage$lambda$10, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        boolean z7 = !GridPage$lambda$16($saving$delegate);
                        Modifier modifierFillMaxWidth$default7 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                        zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                        objRememberedValue4 = $composer.rememberedValue();
                        if (zChanged4) {
                            Object obj15 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                public final Object invoke() {
                                    return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                }
                            };
                            $composer.updateRememberedValue(obj15);
                            objRememberedValue4 = obj15;
                        } else {
                            Object obj16 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                public final Object invoke() {
                                    return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                }
                            };
                            $composer.updateRememberedValue(obj16);
                            objRememberedValue4 = obj16;
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default7, z7, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                            public final Object invoke(Object obj17, Object obj18, Object obj19) {
                                return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj17, (Composer) obj18, ((Integer) obj19).intValue());
                            }
                        }, $composer, 54), $composer, 805306416, 504);
                        TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer7 = $composer;
                    }
                    Object obj17 = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda54
                        public final Object invoke(Object obj18) {
                            return ComposeScreensKt.GridPage$lambda$19$0$1$1$0($keepEmpty$delegate, ((Boolean) obj18).booleanValue());
                        }
                    };
                    $composer.updateRememberedValue(obj17);
                    objRememberedValue3 = obj17;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    SwitchKt.Switch(zGridPage$lambda$10, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    boolean z8 = !GridPage$lambda$16($saving$delegate);
                    Modifier modifierFillMaxWidth$default8 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                    objRememberedValue4 = $composer.rememberedValue();
                    if (zChanged4) {
                        Object obj18 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                            public final Object invoke() {
                                return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                            }
                        };
                        $composer.updateRememberedValue(obj18);
                        objRememberedValue4 = obj18;
                    } else {
                        Object obj19 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                            public final Object invoke() {
                                return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                            }
                        };
                        $composer.updateRememberedValue(obj19);
                        objRememberedValue4 = obj19;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default8, z8, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                        public final Object invoke(Object obj110, Object obj111, Object obj112) {
                            return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj110, (Composer) obj111, ((Integer) obj112).intValue());
                        }
                    }, $composer, 54), $composer, 805306416, 504);
                    TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                objRememberedValue = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda52
                    public final Object invoke(Object obj20) {
                        return ComposeScreensKt.GridPage$lambda$19$0$0$0$0($columns$delegate, (String) obj20);
                    }
                };
                $composer.updateRememberedValue(objRememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composer);
                OutlinedTextFieldKt.OutlinedTextField(strGridPage$lambda$1, (Function1) objRememberedValue, modifierWeight$default, false, false, (TextStyle) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m14getLambda$1883244557$OLauncherMod_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1572864, 12779520, 0, 8224696);
                composer2 = composer;
                String strGridPage$lambda$5 = GridPage$lambda$4($rows$delegate);
                KeyboardOptions keyboardOptions3 = new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getNumber-PjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                Modifier modifierWeight$default5 = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1486692280, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged2 = composer2.changed($rows$delegate);
                objRememberedValue2 = composer2.rememberedValue();
                if (zChanged2) {
                    composer3 = composer2;
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    OutlinedTextFieldKt.OutlinedTextField(strGridPage$lambda$5, (Function1) objRememberedValue2, modifierWeight$default5, false, false, (TextStyle) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m15getLambda$1932044132$OLauncherMod_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, keyboardOptions3, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer3, 1572864, 12779520, 0, 8224696);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    TextKt.Text--4IGK_g("列数 4–8，行数 3–8", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 6, 0, 65530);
                    Alignment.Vertical centerVertically3 = Alignment.Companion.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier4 = Modifier.Companion;
                    MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap currentCompositionLocalMap6 = $composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier($composer, modifier4);
                    constructor = ComposeUiNode.Companion.getConstructor();
                    int i111 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function0 = constructor;
                        $composer.createNode(function0);
                    } else {
                        function0 = constructor;
                        $composer.useNode();
                    }
                    composer4 = Updater.constructor-impl($composer);
                    Updater.set-impl(composer4, measurePolicyRowMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer4, currentCompositionLocalMap6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!composer4.getInserting()) {
                    }
                    composer4.updateRememberedValue(Integer.valueOf(iHashCode));
                    composer4.apply(Integer.valueOf(iHashCode), setCompositeKeyHash6);
                    Updater.set-impl(composer4, modifierMaterializeModifier6, ComposeUiNode.Companion.getSetModifier());
                    int i112 = (i111 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i113 = ((384 >> 6) & 112) | 6;
                    RowScope rowScope4 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, -410845584, "C157@6521L299,163@6883L18,163@6837L65:ComposeScreens.kt#7v8o1v");
                    Modifier modifierWeight$default6 = RowScope.weight$default(rowScope4, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap currentCompositionLocalMap7 = $composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default6);
                    constructor2 = ComposeUiNode.Companion.getConstructor();
                    int i114 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function1 = constructor2;
                        $composer.createNode(function1);
                    } else {
                        function1 = constructor2;
                        $composer.useNode();
                    }
                    composer5 = Updater.constructor-impl($composer);
                    Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer5, currentCompositionLocalMap7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer5.getInserting()) {
                        composer6 = $composer;
                        if (!Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(iHashCode2))) {
                        }
                        Updater.set-impl(composer5, modifierMaterializeModifier7, ComposeUiNode.Companion.getSetModifier());
                        int i115 = (i114 >> 6) & 14;
                        Composer composer13 = composer6;
                        ComposerKt.sourceInformationMarkerStart(composer13, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                        int i116 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer13, -856793924, "C158@6571L44,160@6705L10,161@6773L11,159@6636L166:ComposeScreens.kt#7v8o1v");
                        TextKt.Text--4IGK_g("保留空位", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer13, 196614, 0, 131038);
                        TextKt.Text--4IGK_g("禁止系统在启动时紧凑重排图标", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer13, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer13, MaterialTheme.$stable).getBodySmall(), composer13, 6, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd(composer13);
                        ComposerKt.sourceInformationMarkerEnd(composer13);
                        composer6.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        boolean zGridPage$lambda$11 = GridPage$lambda$7($keepEmpty$delegate);
                        ComposerKt.sourceInformationMarkerStart($composer, -1675809848, "CC(remember):ComposeScreens.kt#9igjgp");
                        zChanged3 = $composer.changed($keepEmpty$delegate);
                        objRememberedValue3 = $composer.rememberedValue();
                        if (zChanged3) {
                            composer7 = $composer;
                            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer7);
                            SwitchKt.Switch(zGridPage$lambda$11, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                            ComposerKt.sourceInformationMarkerEnd(composer7);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            boolean z9 = !GridPage$lambda$16($saving$delegate);
                            Modifier modifierFillMaxWidth$default9 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                            ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                            zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                            objRememberedValue4 = $composer.rememberedValue();
                            if (zChanged4) {
                                Object obj110 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                    public final Object invoke() {
                                        return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                    }
                                };
                                $composer.updateRememberedValue(obj110);
                                objRememberedValue4 = obj110;
                            } else {
                                Object obj111 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                    public final Object invoke() {
                                        return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                    }
                                };
                                $composer.updateRememberedValue(obj111);
                                objRememberedValue4 = obj111;
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default9, z9, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                                public final Object invoke(Object obj112, Object obj113, Object obj114) {
                                    return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj112, (Composer) obj113, ((Integer) obj114).intValue());
                                }
                            }, $composer, 54), $composer, 805306416, 504);
                            TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer7 = $composer;
                        }
                        Object obj112 = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda54
                            public final Object invoke(Object obj113) {
                                return ComposeScreensKt.GridPage$lambda$19$0$1$1$0($keepEmpty$delegate, ((Boolean) obj113).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(obj112);
                        objRememberedValue3 = obj112;
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        SwitchKt.Switch(zGridPage$lambda$11, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        boolean z10 = !GridPage$lambda$16($saving$delegate);
                        Modifier modifierFillMaxWidth$default10 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                        zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                        objRememberedValue4 = $composer.rememberedValue();
                        if (zChanged4) {
                            Object obj113 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                public final Object invoke() {
                                    return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                }
                            };
                            $composer.updateRememberedValue(obj113);
                            objRememberedValue4 = obj113;
                        } else {
                            Object obj114 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                public final Object invoke() {
                                    return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                }
                            };
                            $composer.updateRememberedValue(obj114);
                            objRememberedValue4 = obj114;
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default10, z10, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                            public final Object invoke(Object obj115, Object obj116, Object obj117) {
                                return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj115, (Composer) obj116, ((Integer) obj117).intValue());
                            }
                        }, $composer, 54), $composer, 805306416, 504);
                        TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer6 = $composer;
                    }
                    composer5.updateRememberedValue(Integer.valueOf(iHashCode2));
                    composer5.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash7);
                    Updater.set-impl(composer5, modifierMaterializeModifier7, ComposeUiNode.Companion.getSetModifier());
                    int i117 = (i114 >> 6) & 14;
                    Composer composer14 = composer6;
                    ComposerKt.sourceInformationMarkerStart(composer14, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
                    int i118 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer14, -856793924, "C158@6571L44,160@6705L10,161@6773L11,159@6636L166:ComposeScreens.kt#7v8o1v");
                    TextKt.Text--4IGK_g("保留空位", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer14, 196614, 0, 131038);
                    TextKt.Text--4IGK_g("禁止系统在启动时紧凑重排图标", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer14, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer14, MaterialTheme.$stable).getBodySmall(), composer14, 6, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd(composer14);
                    ComposerKt.sourceInformationMarkerEnd(composer14);
                    composer6.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    boolean zGridPage$lambda$12 = GridPage$lambda$7($keepEmpty$delegate);
                    ComposerKt.sourceInformationMarkerStart($composer, -1675809848, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged3 = $composer.changed($keepEmpty$delegate);
                    objRememberedValue3 = $composer.rememberedValue();
                    if (zChanged3) {
                        composer7 = $composer;
                        if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        SwitchKt.Switch(zGridPage$lambda$12, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        boolean z11 = !GridPage$lambda$16($saving$delegate);
                        Modifier modifierFillMaxWidth$default11 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                        zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                        objRememberedValue4 = $composer.rememberedValue();
                        if (zChanged4) {
                            Object obj115 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                public final Object invoke() {
                                    return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                }
                            };
                            $composer.updateRememberedValue(obj115);
                            objRememberedValue4 = obj115;
                        } else {
                            Object obj116 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                public final Object invoke() {
                                    return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                }
                            };
                            $composer.updateRememberedValue(obj116);
                            objRememberedValue4 = obj116;
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default11, z11, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                            public final Object invoke(Object obj117, Object obj118, Object obj119) {
                                return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj117, (Composer) obj118, ((Integer) obj119).intValue());
                            }
                        }, $composer, 54), $composer, 805306416, 504);
                        TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer7 = $composer;
                    }
                    Object obj117 = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda54
                        public final Object invoke(Object obj118) {
                            return ComposeScreensKt.GridPage$lambda$19$0$1$1$0($keepEmpty$delegate, ((Boolean) obj118).booleanValue());
                        }
                    };
                    $composer.updateRememberedValue(obj117);
                    objRememberedValue3 = obj117;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    SwitchKt.Switch(zGridPage$lambda$12, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    boolean z12 = !GridPage$lambda$16($saving$delegate);
                    Modifier modifierFillMaxWidth$default12 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                    objRememberedValue4 = $composer.rememberedValue();
                    if (zChanged4) {
                        Object obj118 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                            public final Object invoke() {
                                return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                            }
                        };
                        $composer.updateRememberedValue(obj118);
                        objRememberedValue4 = obj118;
                    } else {
                        Object obj119 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                            public final Object invoke() {
                                return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                            }
                        };
                        $composer.updateRememberedValue(obj119);
                        objRememberedValue4 = obj119;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default12, z12, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                        public final Object invoke(Object obj1110, Object obj1111, Object obj1112) {
                            return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj1110, (Composer) obj1111, ((Integer) obj1112).intValue());
                        }
                    }, $composer, 54), $composer, 805306416, 504);
                    TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3 = composer2;
                }
                objRememberedValue2 = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda53
                    public final Object invoke(Object obj120) {
                        return ComposeScreensKt.GridPage$lambda$19$0$0$1$0($rows$delegate, (String) obj120);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue2);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                OutlinedTextFieldKt.OutlinedTextField(strGridPage$lambda$5, (Function1) objRememberedValue2, modifierWeight$default5, false, false, (TextStyle) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m15getLambda$1932044132$OLauncherMod_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, keyboardOptions3, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer3, 1572864, 12779520, 0, 8224696);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                TextKt.Text--4IGK_g("列数 4–8，行数 3–8", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 6, 0, 65530);
                Alignment.Vertical centerVertically4 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier5 = Modifier.Companion;
                MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically4, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap8 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier($composer, modifier5);
                constructor = ComposeUiNode.Companion.getConstructor();
                int i119 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function0 = constructor;
                    $composer.createNode(function0);
                } else {
                    function0 = constructor;
                    $composer.useNode();
                }
                composer4 = Updater.constructor-impl($composer);
                Updater.set-impl(composer4, measurePolicyRowMeasurePolicy5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer4, currentCompositionLocalMap8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer4.getInserting()) {
                }
                composer4.updateRememberedValue(Integer.valueOf(iHashCode));
                composer4.apply(Integer.valueOf(iHashCode), setCompositeKeyHash8);
                Updater.set-impl(composer4, modifierMaterializeModifier8, ComposeUiNode.Companion.getSetModifier());
                int i1110 = (i119 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i1111 = ((384 >> 6) & 112) | 6;
                RowScope rowScope5 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -410845584, "C157@6521L299,163@6883L18,163@6837L65:ComposeScreens.kt#7v8o1v");
                Modifier modifierWeight$default7 = RowScope.weight$default(rowScope5, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap9 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default7);
                constructor2 = ComposeUiNode.Companion.getConstructor();
                int i1112 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor2;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer.useNode();
                }
                composer5 = Updater.constructor-impl($composer);
                Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer5, currentCompositionLocalMap9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer5.getInserting()) {
                    composer6 = $composer;
                    if (!Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(iHashCode2))) {
                    }
                    Updater.set-impl(composer5, modifierMaterializeModifier9, ComposeUiNode.Companion.getSetModifier());
                    int i1113 = (i1112 >> 6) & 14;
                    Composer composer15 = composer6;
                    ComposerKt.sourceInformationMarkerStart(composer15, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope7 = ColumnScopeInstance.INSTANCE;
                    int i1114 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer15, -856793924, "C158@6571L44,160@6705L10,161@6773L11,159@6636L166:ComposeScreens.kt#7v8o1v");
                    TextKt.Text--4IGK_g("保留空位", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer15, 196614, 0, 131038);
                    TextKt.Text--4IGK_g("禁止系统在启动时紧凑重排图标", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer15, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer15, MaterialTheme.$stable).getBodySmall(), composer15, 6, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd(composer15);
                    ComposerKt.sourceInformationMarkerEnd(composer15);
                    composer6.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    boolean zGridPage$lambda$13 = GridPage$lambda$7($keepEmpty$delegate);
                    ComposerKt.sourceInformationMarkerStart($composer, -1675809848, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged3 = $composer.changed($keepEmpty$delegate);
                    objRememberedValue3 = $composer.rememberedValue();
                    if (zChanged3) {
                        composer7 = $composer;
                        if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        SwitchKt.Switch(zGridPage$lambda$13, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        boolean z13 = !GridPage$lambda$16($saving$delegate);
                        Modifier modifierFillMaxWidth$default13 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                        zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                        objRememberedValue4 = $composer.rememberedValue();
                        if (zChanged4) {
                            Object obj1110 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                public final Object invoke() {
                                    return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                }
                            };
                            $composer.updateRememberedValue(obj1110);
                            objRememberedValue4 = obj1110;
                        } else {
                            Object obj1111 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                public final Object invoke() {
                                    return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                }
                            };
                            $composer.updateRememberedValue(obj1111);
                            objRememberedValue4 = obj1111;
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default13, z13, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                            public final Object invoke(Object obj1112, Object obj1113, Object obj1114) {
                                return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj1112, (Composer) obj1113, ((Integer) obj1114).intValue());
                            }
                        }, $composer, 54), $composer, 805306416, 504);
                        TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer7 = $composer;
                    }
                    Object obj1112 = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda54
                        public final Object invoke(Object obj1113) {
                            return ComposeScreensKt.GridPage$lambda$19$0$1$1$0($keepEmpty$delegate, ((Boolean) obj1113).booleanValue());
                        }
                    };
                    $composer.updateRememberedValue(obj1112);
                    objRememberedValue3 = obj1112;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    SwitchKt.Switch(zGridPage$lambda$13, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    boolean z14 = !GridPage$lambda$16($saving$delegate);
                    Modifier modifierFillMaxWidth$default14 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                    objRememberedValue4 = $composer.rememberedValue();
                    if (zChanged4) {
                        Object obj1113 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                            public final Object invoke() {
                                return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                            }
                        };
                        $composer.updateRememberedValue(obj1113);
                        objRememberedValue4 = obj1113;
                    } else {
                        Object obj1114 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                            public final Object invoke() {
                                return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                            }
                        };
                        $composer.updateRememberedValue(obj1114);
                        objRememberedValue4 = obj1114;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default14, z14, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                        public final Object invoke(Object obj1115, Object obj1116, Object obj1117) {
                            return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj1115, (Composer) obj1116, ((Integer) obj1117).intValue());
                        }
                    }, $composer, 54), $composer, 805306416, 504);
                    TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer6 = $composer;
                }
                composer5.updateRememberedValue(Integer.valueOf(iHashCode2));
                composer5.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash9);
                Updater.set-impl(composer5, modifierMaterializeModifier9, ComposeUiNode.Companion.getSetModifier());
                int i1115 = (i1112 >> 6) & 14;
                Composer composer16 = composer6;
                ComposerKt.sourceInformationMarkerStart(composer16, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope8 = ColumnScopeInstance.INSTANCE;
                int i1116 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer16, -856793924, "C158@6571L44,160@6705L10,161@6773L11,159@6636L166:ComposeScreens.kt#7v8o1v");
                TextKt.Text--4IGK_g("保留空位", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer16, 196614, 0, 131038);
                TextKt.Text--4IGK_g("禁止系统在启动时紧凑重排图标", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer16, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer16, MaterialTheme.$stable).getBodySmall(), composer16, 6, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer16);
                ComposerKt.sourceInformationMarkerEnd(composer16);
                composer6.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                boolean zGridPage$lambda$14 = GridPage$lambda$7($keepEmpty$delegate);
                ComposerKt.sourceInformationMarkerStart($composer, -1675809848, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged3 = $composer.changed($keepEmpty$delegate);
                objRememberedValue3 = $composer.rememberedValue();
                if (zChanged3) {
                    composer7 = $composer;
                    if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    SwitchKt.Switch(zGridPage$lambda$14, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    boolean z15 = !GridPage$lambda$16($saving$delegate);
                    Modifier modifierFillMaxWidth$default15 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                    objRememberedValue4 = $composer.rememberedValue();
                    if (zChanged4) {
                        Object obj1115 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                            public final Object invoke() {
                                return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                            }
                        };
                        $composer.updateRememberedValue(obj1115);
                        objRememberedValue4 = obj1115;
                    } else {
                        Object obj1116 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                            public final Object invoke() {
                                return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                            }
                        };
                        $composer.updateRememberedValue(obj1116);
                        objRememberedValue4 = obj1116;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default15, z15, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                        public final Object invoke(Object obj1117, Object obj1118, Object obj1119) {
                            return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj1117, (Composer) obj1118, ((Integer) obj1119).intValue());
                        }
                    }, $composer, 54), $composer, 805306416, 504);
                    TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer7 = $composer;
                }
                Object obj1117 = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda54
                    public final Object invoke(Object obj1118) {
                        return ComposeScreensKt.GridPage$lambda$19$0$1$1$0($keepEmpty$delegate, ((Boolean) obj1118).booleanValue());
                    }
                };
                $composer.updateRememberedValue(obj1117);
                objRememberedValue3 = obj1117;
                ComposerKt.sourceInformationMarkerEnd(composer7);
                SwitchKt.Switch(zGridPage$lambda$14, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                boolean z16 = !GridPage$lambda$16($saving$delegate);
                Modifier modifierFillMaxWidth$default16 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                objRememberedValue4 = $composer.rememberedValue();
                if (zChanged4) {
                    Object obj1118 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                        public final Object invoke() {
                            return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj1118);
                    objRememberedValue4 = obj1118;
                } else {
                    Object obj1119 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                        public final Object invoke() {
                            return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj1119);
                    objRememberedValue4 = obj1119;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default16, z16, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                    public final Object invoke(Object obj11110, Object obj11111, Object obj11112) {
                        return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj11110, (Composer) obj11111, ((Integer) obj11112).intValue());
                    }
                }, $composer, 54), $composer, 805306416, 504);
                TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composer8.updateRememberedValue(Integer.valueOf(iHashCode3));
            composer8.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash);
            Updater.set-impl(composer8, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i20 = (i2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i21 = ((i >> 6) & 112) | 6;
            RowScope rowScope6 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1157585797, "C142@5649L46,141@5577L344,148@6007L43,147@5938L338:ComposeScreens.kt#7v8o1v");
            String strGridPage$lambda$2 = GridPage$lambda$1($columns$delegate);
            KeyboardOptions keyboardOptions4 = new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getNumber-PjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            Modifier modifierWeight$default8 = RowScope.weight$default(rowScope6, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, 1486680827, "CC(remember):ComposeScreens.kt#9igjgp");
            zChanged = $composer.changed($columns$delegate);
            objRememberedValue = $composer.rememberedValue();
            if (zChanged) {
                composer = $composer;
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                OutlinedTextFieldKt.OutlinedTextField(strGridPage$lambda$2, (Function1) objRememberedValue, modifierWeight$default8, false, false, (TextStyle) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m14getLambda$1883244557$OLauncherMod_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, keyboardOptions4, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1572864, 12779520, 0, 8224696);
                composer2 = composer;
                String strGridPage$lambda$6 = GridPage$lambda$4($rows$delegate);
                KeyboardOptions keyboardOptions5 = new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getNumber-PjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                Modifier modifierWeight$default9 = RowScope.weight$default(rowScope6, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1486692280, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged2 = composer2.changed($rows$delegate);
                objRememberedValue2 = composer2.rememberedValue();
                if (zChanged2) {
                    composer3 = composer2;
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    OutlinedTextFieldKt.OutlinedTextField(strGridPage$lambda$6, (Function1) objRememberedValue2, modifierWeight$default9, false, false, (TextStyle) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m15getLambda$1932044132$OLauncherMod_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, keyboardOptions5, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer3, 1572864, 12779520, 0, 8224696);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    TextKt.Text--4IGK_g("列数 4–8，行数 3–8", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 6, 0, 65530);
                    Alignment.Vertical centerVertically5 = Alignment.Companion.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier6 = Modifier.Companion;
                    MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically5, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap currentCompositionLocalMap10 = $composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier($composer, modifier6);
                    constructor = ComposeUiNode.Companion.getConstructor();
                    int i1117 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function0 = constructor;
                        $composer.createNode(function0);
                    } else {
                        function0 = constructor;
                        $composer.useNode();
                    }
                    composer4 = Updater.constructor-impl($composer);
                    Updater.set-impl(composer4, measurePolicyRowMeasurePolicy6, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer4, currentCompositionLocalMap10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!composer4.getInserting()) {
                    }
                    composer4.updateRememberedValue(Integer.valueOf(iHashCode));
                    composer4.apply(Integer.valueOf(iHashCode), setCompositeKeyHash10);
                    Updater.set-impl(composer4, modifierMaterializeModifier10, ComposeUiNode.Companion.getSetModifier());
                    int i1118 = (i1117 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i1119 = ((384 >> 6) & 112) | 6;
                    RowScope rowScope7 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, -410845584, "C157@6521L299,163@6883L18,163@6837L65:ComposeScreens.kt#7v8o1v");
                    Modifier modifierWeight$default10 = RowScope.weight$default(rowScope7, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap currentCompositionLocalMap11 = $composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default10);
                    constructor2 = ComposeUiNode.Companion.getConstructor();
                    int i11110 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function1 = constructor2;
                        $composer.createNode(function1);
                    } else {
                        function1 = constructor2;
                        $composer.useNode();
                    }
                    composer5 = Updater.constructor-impl($composer);
                    Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer5, currentCompositionLocalMap11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer5.getInserting()) {
                        composer6 = $composer;
                        if (!Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(iHashCode2))) {
                        }
                        Updater.set-impl(composer5, modifierMaterializeModifier11, ComposeUiNode.Companion.getSetModifier());
                        int i11111 = (i11110 >> 6) & 14;
                        Composer composer17 = composer6;
                        ComposerKt.sourceInformationMarkerStart(composer17, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope9 = ColumnScopeInstance.INSTANCE;
                        int i11112 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer17, -856793924, "C158@6571L44,160@6705L10,161@6773L11,159@6636L166:ComposeScreens.kt#7v8o1v");
                        TextKt.Text--4IGK_g("保留空位", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer17, 196614, 0, 131038);
                        TextKt.Text--4IGK_g("禁止系统在启动时紧凑重排图标", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer17, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer17, MaterialTheme.$stable).getBodySmall(), composer17, 6, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd(composer17);
                        ComposerKt.sourceInformationMarkerEnd(composer17);
                        composer6.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        boolean zGridPage$lambda$15 = GridPage$lambda$7($keepEmpty$delegate);
                        ComposerKt.sourceInformationMarkerStart($composer, -1675809848, "CC(remember):ComposeScreens.kt#9igjgp");
                        zChanged3 = $composer.changed($keepEmpty$delegate);
                        objRememberedValue3 = $composer.rememberedValue();
                        if (zChanged3) {
                            composer7 = $composer;
                            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer7);
                            SwitchKt.Switch(zGridPage$lambda$15, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                            ComposerKt.sourceInformationMarkerEnd(composer7);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            boolean z17 = !GridPage$lambda$16($saving$delegate);
                            Modifier modifierFillMaxWidth$default17 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                            ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                            zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                            objRememberedValue4 = $composer.rememberedValue();
                            if (zChanged4) {
                                Object obj11110 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                    public final Object invoke() {
                                        return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                    }
                                };
                                $composer.updateRememberedValue(obj11110);
                                objRememberedValue4 = obj11110;
                            } else {
                                Object obj11111 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                    public final Object invoke() {
                                        return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                    }
                                };
                                $composer.updateRememberedValue(obj11111);
                                objRememberedValue4 = obj11111;
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default17, z17, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                                public final Object invoke(Object obj11112, Object obj11113, Object obj11114) {
                                    return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj11112, (Composer) obj11113, ((Integer) obj11114).intValue());
                                }
                            }, $composer, 54), $composer, 805306416, 504);
                            TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer7 = $composer;
                        }
                        Object obj11112 = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda54
                            public final Object invoke(Object obj11113) {
                                return ComposeScreensKt.GridPage$lambda$19$0$1$1$0($keepEmpty$delegate, ((Boolean) obj11113).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(obj11112);
                        objRememberedValue3 = obj11112;
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        SwitchKt.Switch(zGridPage$lambda$15, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        boolean z18 = !GridPage$lambda$16($saving$delegate);
                        Modifier modifierFillMaxWidth$default18 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                        zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                        objRememberedValue4 = $composer.rememberedValue();
                        if (zChanged4) {
                            Object obj11113 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                public final Object invoke() {
                                    return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                }
                            };
                            $composer.updateRememberedValue(obj11113);
                            objRememberedValue4 = obj11113;
                        } else {
                            Object obj11114 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                public final Object invoke() {
                                    return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                }
                            };
                            $composer.updateRememberedValue(obj11114);
                            objRememberedValue4 = obj11114;
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default18, z18, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                            public final Object invoke(Object obj11115, Object obj11116, Object obj11117) {
                                return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj11115, (Composer) obj11116, ((Integer) obj11117).intValue());
                            }
                        }, $composer, 54), $composer, 805306416, 504);
                        TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer6 = $composer;
                    }
                    composer5.updateRememberedValue(Integer.valueOf(iHashCode2));
                    composer5.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash11);
                    Updater.set-impl(composer5, modifierMaterializeModifier11, ComposeUiNode.Companion.getSetModifier());
                    int i11113 = (i11110 >> 6) & 14;
                    Composer composer18 = composer6;
                    ComposerKt.sourceInformationMarkerStart(composer18, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope10 = ColumnScopeInstance.INSTANCE;
                    int i11114 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer18, -856793924, "C158@6571L44,160@6705L10,161@6773L11,159@6636L166:ComposeScreens.kt#7v8o1v");
                    TextKt.Text--4IGK_g("保留空位", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer18, 196614, 0, 131038);
                    TextKt.Text--4IGK_g("禁止系统在启动时紧凑重排图标", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer18, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer18, MaterialTheme.$stable).getBodySmall(), composer18, 6, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd(composer18);
                    ComposerKt.sourceInformationMarkerEnd(composer18);
                    composer6.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    boolean zGridPage$lambda$16 = GridPage$lambda$7($keepEmpty$delegate);
                    ComposerKt.sourceInformationMarkerStart($composer, -1675809848, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged3 = $composer.changed($keepEmpty$delegate);
                    objRememberedValue3 = $composer.rememberedValue();
                    if (zChanged3) {
                        composer7 = $composer;
                        if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        SwitchKt.Switch(zGridPage$lambda$16, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        boolean z19 = !GridPage$lambda$16($saving$delegate);
                        Modifier modifierFillMaxWidth$default19 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                        zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                        objRememberedValue4 = $composer.rememberedValue();
                        if (zChanged4) {
                            Object obj11115 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                public final Object invoke() {
                                    return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                }
                            };
                            $composer.updateRememberedValue(obj11115);
                            objRememberedValue4 = obj11115;
                        } else {
                            Object obj11116 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                public final Object invoke() {
                                    return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                }
                            };
                            $composer.updateRememberedValue(obj11116);
                            objRememberedValue4 = obj11116;
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default19, z19, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                            public final Object invoke(Object obj11117, Object obj11118, Object obj11119) {
                                return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj11117, (Composer) obj11118, ((Integer) obj11119).intValue());
                            }
                        }, $composer, 54), $composer, 805306416, 504);
                        TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer7 = $composer;
                    }
                    Object obj11117 = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda54
                        public final Object invoke(Object obj11118) {
                            return ComposeScreensKt.GridPage$lambda$19$0$1$1$0($keepEmpty$delegate, ((Boolean) obj11118).booleanValue());
                        }
                    };
                    $composer.updateRememberedValue(obj11117);
                    objRememberedValue3 = obj11117;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    SwitchKt.Switch(zGridPage$lambda$16, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    boolean z110 = !GridPage$lambda$16($saving$delegate);
                    Modifier modifierFillMaxWidth$default110 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                    objRememberedValue4 = $composer.rememberedValue();
                    if (zChanged4) {
                        Object obj11118 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                            public final Object invoke() {
                                return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                            }
                        };
                        $composer.updateRememberedValue(obj11118);
                        objRememberedValue4 = obj11118;
                    } else {
                        Object obj11119 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                            public final Object invoke() {
                                return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                            }
                        };
                        $composer.updateRememberedValue(obj11119);
                        objRememberedValue4 = obj11119;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default110, z110, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                        public final Object invoke(Object obj111110, Object obj111111, Object obj111112) {
                            return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj111110, (Composer) obj111111, ((Integer) obj111112).intValue());
                        }
                    }, $composer, 54), $composer, 805306416, 504);
                    TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3 = composer2;
                }
                objRememberedValue2 = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda53
                    public final Object invoke(Object obj120) {
                        return ComposeScreensKt.GridPage$lambda$19$0$0$1$0($rows$delegate, (String) obj120);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue2);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                OutlinedTextFieldKt.OutlinedTextField(strGridPage$lambda$6, (Function1) objRememberedValue2, modifierWeight$default9, false, false, (TextStyle) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m15getLambda$1932044132$OLauncherMod_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, keyboardOptions5, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer3, 1572864, 12779520, 0, 8224696);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                TextKt.Text--4IGK_g("列数 4–8，行数 3–8", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 6, 0, 65530);
                Alignment.Vertical centerVertically6 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier7 = Modifier.Companion;
                MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically6, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap12 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier($composer, modifier7);
                constructor = ComposeUiNode.Companion.getConstructor();
                int i11115 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function0 = constructor;
                    $composer.createNode(function0);
                } else {
                    function0 = constructor;
                    $composer.useNode();
                }
                composer4 = Updater.constructor-impl($composer);
                Updater.set-impl(composer4, measurePolicyRowMeasurePolicy7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer4, currentCompositionLocalMap12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash12 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer4.getInserting()) {
                }
                composer4.updateRememberedValue(Integer.valueOf(iHashCode));
                composer4.apply(Integer.valueOf(iHashCode), setCompositeKeyHash12);
                Updater.set-impl(composer4, modifierMaterializeModifier12, ComposeUiNode.Companion.getSetModifier());
                int i11116 = (i11115 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i11117 = ((384 >> 6) & 112) | 6;
                RowScope rowScope8 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -410845584, "C157@6521L299,163@6883L18,163@6837L65:ComposeScreens.kt#7v8o1v");
                Modifier modifierWeight$default11 = RowScope.weight$default(rowScope8, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap13 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default11);
                constructor2 = ComposeUiNode.Companion.getConstructor();
                int i11118 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor2;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer.useNode();
                }
                composer5 = Updater.constructor-impl($composer);
                Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy6, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer5, currentCompositionLocalMap13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash13 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer5.getInserting()) {
                    composer6 = $composer;
                    if (!Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(iHashCode2))) {
                    }
                    Updater.set-impl(composer5, modifierMaterializeModifier13, ComposeUiNode.Companion.getSetModifier());
                    int i11119 = (i11118 >> 6) & 14;
                    Composer composer19 = composer6;
                    ComposerKt.sourceInformationMarkerStart(composer19, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope11 = ColumnScopeInstance.INSTANCE;
                    int i111110 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer19, -856793924, "C158@6571L44,160@6705L10,161@6773L11,159@6636L166:ComposeScreens.kt#7v8o1v");
                    TextKt.Text--4IGK_g("保留空位", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer19, 196614, 0, 131038);
                    TextKt.Text--4IGK_g("禁止系统在启动时紧凑重排图标", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer19, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer19, MaterialTheme.$stable).getBodySmall(), composer19, 6, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd(composer19);
                    ComposerKt.sourceInformationMarkerEnd(composer19);
                    composer6.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    boolean zGridPage$lambda$17 = GridPage$lambda$7($keepEmpty$delegate);
                    ComposerKt.sourceInformationMarkerStart($composer, -1675809848, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged3 = $composer.changed($keepEmpty$delegate);
                    objRememberedValue3 = $composer.rememberedValue();
                    if (zChanged3) {
                        composer7 = $composer;
                        if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        SwitchKt.Switch(zGridPage$lambda$17, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        boolean z111 = !GridPage$lambda$16($saving$delegate);
                        Modifier modifierFillMaxWidth$default111 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                        zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                        objRememberedValue4 = $composer.rememberedValue();
                        if (zChanged4) {
                            Object obj111110 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                public final Object invoke() {
                                    return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                }
                            };
                            $composer.updateRememberedValue(obj111110);
                            objRememberedValue4 = obj111110;
                        } else {
                            Object obj111111 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                public final Object invoke() {
                                    return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                }
                            };
                            $composer.updateRememberedValue(obj111111);
                            objRememberedValue4 = obj111111;
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default111, z111, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                            public final Object invoke(Object obj111112, Object obj111113, Object obj111114) {
                                return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj111112, (Composer) obj111113, ((Integer) obj111114).intValue());
                            }
                        }, $composer, 54), $composer, 805306416, 504);
                        TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer7 = $composer;
                    }
                    Object obj111112 = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda54
                        public final Object invoke(Object obj111113) {
                            return ComposeScreensKt.GridPage$lambda$19$0$1$1$0($keepEmpty$delegate, ((Boolean) obj111113).booleanValue());
                        }
                    };
                    $composer.updateRememberedValue(obj111112);
                    objRememberedValue3 = obj111112;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    SwitchKt.Switch(zGridPage$lambda$17, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    boolean z112 = !GridPage$lambda$16($saving$delegate);
                    Modifier modifierFillMaxWidth$default112 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                    objRememberedValue4 = $composer.rememberedValue();
                    if (zChanged4) {
                        Object obj111113 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                            public final Object invoke() {
                                return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                            }
                        };
                        $composer.updateRememberedValue(obj111113);
                        objRememberedValue4 = obj111113;
                    } else {
                        Object obj111114 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                            public final Object invoke() {
                                return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                            }
                        };
                        $composer.updateRememberedValue(obj111114);
                        objRememberedValue4 = obj111114;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default112, z112, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                        public final Object invoke(Object obj111115, Object obj111116, Object obj111117) {
                            return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj111115, (Composer) obj111116, ((Integer) obj111117).intValue());
                        }
                    }, $composer, 54), $composer, 805306416, 504);
                    TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer6 = $composer;
                }
                composer5.updateRememberedValue(Integer.valueOf(iHashCode2));
                composer5.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash13);
                Updater.set-impl(composer5, modifierMaterializeModifier13, ComposeUiNode.Companion.getSetModifier());
                int i111111 = (i11118 >> 6) & 14;
                Composer composer110 = composer6;
                ComposerKt.sourceInformationMarkerStart(composer110, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope12 = ColumnScopeInstance.INSTANCE;
                int i111112 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer110, -856793924, "C158@6571L44,160@6705L10,161@6773L11,159@6636L166:ComposeScreens.kt#7v8o1v");
                TextKt.Text--4IGK_g("保留空位", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer110, 196614, 0, 131038);
                TextKt.Text--4IGK_g("禁止系统在启动时紧凑重排图标", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer110, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer110, MaterialTheme.$stable).getBodySmall(), composer110, 6, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer110);
                ComposerKt.sourceInformationMarkerEnd(composer110);
                composer6.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                boolean zGridPage$lambda$18 = GridPage$lambda$7($keepEmpty$delegate);
                ComposerKt.sourceInformationMarkerStart($composer, -1675809848, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged3 = $composer.changed($keepEmpty$delegate);
                objRememberedValue3 = $composer.rememberedValue();
                if (zChanged3) {
                    composer7 = $composer;
                    if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    SwitchKt.Switch(zGridPage$lambda$18, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    boolean z113 = !GridPage$lambda$16($saving$delegate);
                    Modifier modifierFillMaxWidth$default113 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                    objRememberedValue4 = $composer.rememberedValue();
                    if (zChanged4) {
                        Object obj111115 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                            public final Object invoke() {
                                return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                            }
                        };
                        $composer.updateRememberedValue(obj111115);
                        objRememberedValue4 = obj111115;
                    } else {
                        Object obj111116 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                            public final Object invoke() {
                                return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                            }
                        };
                        $composer.updateRememberedValue(obj111116);
                        objRememberedValue4 = obj111116;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default113, z113, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                        public final Object invoke(Object obj111117, Object obj111118, Object obj111119) {
                            return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj111117, (Composer) obj111118, ((Integer) obj111119).intValue());
                        }
                    }, $composer, 54), $composer, 805306416, 504);
                    TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer7 = $composer;
                }
                Object obj111117 = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda54
                    public final Object invoke(Object obj111118) {
                        return ComposeScreensKt.GridPage$lambda$19$0$1$1$0($keepEmpty$delegate, ((Boolean) obj111118).booleanValue());
                    }
                };
                $composer.updateRememberedValue(obj111117);
                objRememberedValue3 = obj111117;
                ComposerKt.sourceInformationMarkerEnd(composer7);
                SwitchKt.Switch(zGridPage$lambda$18, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                boolean z114 = !GridPage$lambda$16($saving$delegate);
                Modifier modifierFillMaxWidth$default114 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                objRememberedValue4 = $composer.rememberedValue();
                if (zChanged4) {
                    Object obj111118 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                        public final Object invoke() {
                            return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj111118);
                    objRememberedValue4 = obj111118;
                } else {
                    Object obj111119 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                        public final Object invoke() {
                            return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj111119);
                    objRememberedValue4 = obj111119;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default114, z114, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                    public final Object invoke(Object obj1111110, Object obj1111111, Object obj1111112) {
                        return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj1111110, (Composer) obj1111111, ((Integer) obj1111112).intValue());
                    }
                }, $composer, 54), $composer, 805306416, 504);
                TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer = $composer;
            }
            objRememberedValue = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda52
                public final Object invoke(Object obj20) {
                    return ComposeScreensKt.GridPage$lambda$19$0$0$0$0($columns$delegate, (String) obj20);
                }
            };
            $composer.updateRememberedValue(objRememberedValue);
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(strGridPage$lambda$2, (Function1) objRememberedValue, modifierWeight$default8, false, false, (TextStyle) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m14getLambda$1883244557$OLauncherMod_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, keyboardOptions4, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1572864, 12779520, 0, 8224696);
            composer2 = composer;
            String strGridPage$lambda$7 = GridPage$lambda$4($rows$delegate);
            KeyboardOptions keyboardOptions6 = new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getNumber-PjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            Modifier modifierWeight$default12 = RowScope.weight$default(rowScope6, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1486692280, "CC(remember):ComposeScreens.kt#9igjgp");
            zChanged2 = composer2.changed($rows$delegate);
            objRememberedValue2 = composer2.rememberedValue();
            if (zChanged2) {
                composer3 = composer2;
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                OutlinedTextFieldKt.OutlinedTextField(strGridPage$lambda$7, (Function1) objRememberedValue2, modifierWeight$default12, false, false, (TextStyle) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m15getLambda$1932044132$OLauncherMod_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, keyboardOptions6, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer3, 1572864, 12779520, 0, 8224696);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                TextKt.Text--4IGK_g("列数 4–8，行数 3–8", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 6, 0, 65530);
                Alignment.Vertical centerVertically7 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier8 = Modifier.Companion;
                MeasurePolicy measurePolicyRowMeasurePolicy8 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically7, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap14 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier($composer, modifier8);
                constructor = ComposeUiNode.Companion.getConstructor();
                int i111113 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function0 = constructor;
                    $composer.createNode(function0);
                } else {
                    function0 = constructor;
                    $composer.useNode();
                }
                composer4 = Updater.constructor-impl($composer);
                Updater.set-impl(composer4, measurePolicyRowMeasurePolicy8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer4, currentCompositionLocalMap14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash14 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer4.getInserting()) {
                }
                composer4.updateRememberedValue(Integer.valueOf(iHashCode));
                composer4.apply(Integer.valueOf(iHashCode), setCompositeKeyHash14);
                Updater.set-impl(composer4, modifierMaterializeModifier14, ComposeUiNode.Companion.getSetModifier());
                int i111114 = (i111113 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i111115 = ((384 >> 6) & 112) | 6;
                RowScope rowScope9 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -410845584, "C157@6521L299,163@6883L18,163@6837L65:ComposeScreens.kt#7v8o1v");
                Modifier modifierWeight$default13 = RowScope.weight$default(rowScope9, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap15 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default13);
                constructor2 = ComposeUiNode.Companion.getConstructor();
                int i111116 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor2;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer.useNode();
                }
                composer5 = Updater.constructor-impl($composer);
                Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer5, currentCompositionLocalMap15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash15 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer5.getInserting()) {
                    composer6 = $composer;
                    if (!Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(iHashCode2))) {
                    }
                    Updater.set-impl(composer5, modifierMaterializeModifier15, ComposeUiNode.Companion.getSetModifier());
                    int i111117 = (i111116 >> 6) & 14;
                    Composer composer111 = composer6;
                    ComposerKt.sourceInformationMarkerStart(composer111, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope13 = ColumnScopeInstance.INSTANCE;
                    int i111118 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer111, -856793924, "C158@6571L44,160@6705L10,161@6773L11,159@6636L166:ComposeScreens.kt#7v8o1v");
                    TextKt.Text--4IGK_g("保留空位", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer111, 196614, 0, 131038);
                    TextKt.Text--4IGK_g("禁止系统在启动时紧凑重排图标", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer111, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111, MaterialTheme.$stable).getBodySmall(), composer111, 6, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd(composer111);
                    ComposerKt.sourceInformationMarkerEnd(composer111);
                    composer6.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    boolean zGridPage$lambda$19 = GridPage$lambda$7($keepEmpty$delegate);
                    ComposerKt.sourceInformationMarkerStart($composer, -1675809848, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged3 = $composer.changed($keepEmpty$delegate);
                    objRememberedValue3 = $composer.rememberedValue();
                    if (zChanged3) {
                        composer7 = $composer;
                        if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        SwitchKt.Switch(zGridPage$lambda$19, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        boolean z115 = !GridPage$lambda$16($saving$delegate);
                        Modifier modifierFillMaxWidth$default115 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                        zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                        objRememberedValue4 = $composer.rememberedValue();
                        if (zChanged4) {
                            Object obj1111110 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                public final Object invoke() {
                                    return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                }
                            };
                            $composer.updateRememberedValue(obj1111110);
                            objRememberedValue4 = obj1111110;
                        } else {
                            Object obj1111111 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                                public final Object invoke() {
                                    return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                                }
                            };
                            $composer.updateRememberedValue(obj1111111);
                            objRememberedValue4 = obj1111111;
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default115, z115, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                            public final Object invoke(Object obj1111112, Object obj1111113, Object obj1111114) {
                                return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj1111112, (Composer) obj1111113, ((Integer) obj1111114).intValue());
                            }
                        }, $composer, 54), $composer, 805306416, 504);
                        TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer7 = $composer;
                    }
                    Object obj1111112 = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda54
                        public final Object invoke(Object obj1111113) {
                            return ComposeScreensKt.GridPage$lambda$19$0$1$1$0($keepEmpty$delegate, ((Boolean) obj1111113).booleanValue());
                        }
                    };
                    $composer.updateRememberedValue(obj1111112);
                    objRememberedValue3 = obj1111112;
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    SwitchKt.Switch(zGridPage$lambda$19, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    boolean z116 = !GridPage$lambda$16($saving$delegate);
                    Modifier modifierFillMaxWidth$default116 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                    objRememberedValue4 = $composer.rememberedValue();
                    if (zChanged4) {
                        Object obj1111113 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                            public final Object invoke() {
                                return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                            }
                        };
                        $composer.updateRememberedValue(obj1111113);
                        objRememberedValue4 = obj1111113;
                    } else {
                        Object obj1111114 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                            public final Object invoke() {
                                return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                            }
                        };
                        $composer.updateRememberedValue(obj1111114);
                        objRememberedValue4 = obj1111114;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default116, z116, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                        public final Object invoke(Object obj1111115, Object obj1111116, Object obj1111117) {
                            return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj1111115, (Composer) obj1111116, ((Integer) obj1111117).intValue());
                        }
                    }, $composer, 54), $composer, 805306416, 504);
                    TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer6 = $composer;
                }
                composer5.updateRememberedValue(Integer.valueOf(iHashCode2));
                composer5.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash15);
                Updater.set-impl(composer5, modifierMaterializeModifier15, ComposeUiNode.Companion.getSetModifier());
                int i111119 = (i111116 >> 6) & 14;
                Composer composer112 = composer6;
                ComposerKt.sourceInformationMarkerStart(composer112, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope14 = ColumnScopeInstance.INSTANCE;
                int i1111110 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer112, -856793924, "C158@6571L44,160@6705L10,161@6773L11,159@6636L166:ComposeScreens.kt#7v8o1v");
                TextKt.Text--4IGK_g("保留空位", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer112, 196614, 0, 131038);
                TextKt.Text--4IGK_g("禁止系统在启动时紧凑重排图标", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer112, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer112, MaterialTheme.$stable).getBodySmall(), composer112, 6, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer112);
                ComposerKt.sourceInformationMarkerEnd(composer112);
                composer6.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                boolean zGridPage$lambda$110 = GridPage$lambda$7($keepEmpty$delegate);
                ComposerKt.sourceInformationMarkerStart($composer, -1675809848, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged3 = $composer.changed($keepEmpty$delegate);
                objRememberedValue3 = $composer.rememberedValue();
                if (zChanged3) {
                    composer7 = $composer;
                    if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    SwitchKt.Switch(zGridPage$lambda$110, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    boolean z117 = !GridPage$lambda$16($saving$delegate);
                    Modifier modifierFillMaxWidth$default117 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                    objRememberedValue4 = $composer.rememberedValue();
                    if (zChanged4) {
                        Object obj1111115 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                            public final Object invoke() {
                                return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                            }
                        };
                        $composer.updateRememberedValue(obj1111115);
                        objRememberedValue4 = obj1111115;
                    } else {
                        Object obj1111116 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                            public final Object invoke() {
                                return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                            }
                        };
                        $composer.updateRememberedValue(obj1111116);
                        objRememberedValue4 = obj1111116;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default117, z117, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                        public final Object invoke(Object obj1111117, Object obj1111118, Object obj1111119) {
                            return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj1111117, (Composer) obj1111118, ((Integer) obj1111119).intValue());
                        }
                    }, $composer, 54), $composer, 805306416, 504);
                    TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer7 = $composer;
                }
                Object obj1111117 = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda54
                    public final Object invoke(Object obj1111118) {
                        return ComposeScreensKt.GridPage$lambda$19$0$1$1$0($keepEmpty$delegate, ((Boolean) obj1111118).booleanValue());
                    }
                };
                $composer.updateRememberedValue(obj1111117);
                objRememberedValue3 = obj1111117;
                ComposerKt.sourceInformationMarkerEnd(composer7);
                SwitchKt.Switch(zGridPage$lambda$110, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                boolean z118 = !GridPage$lambda$16($saving$delegate);
                Modifier modifierFillMaxWidth$default118 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                objRememberedValue4 = $composer.rememberedValue();
                if (zChanged4) {
                    Object obj1111118 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                        public final Object invoke() {
                            return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj1111118);
                    objRememberedValue4 = obj1111118;
                } else {
                    Object obj1111119 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                        public final Object invoke() {
                            return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj1111119);
                    objRememberedValue4 = obj1111119;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default118, z118, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                    public final Object invoke(Object obj11111110, Object obj11111111, Object obj11111112) {
                        return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj11111110, (Composer) obj11111111, ((Integer) obj11111112).intValue());
                    }
                }, $composer, 54), $composer, 805306416, 504);
                TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer3 = composer2;
            }
            objRememberedValue2 = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda53
                public final Object invoke(Object obj120) {
                    return ComposeScreensKt.GridPage$lambda$19$0$0$1$0($rows$delegate, (String) obj120);
                }
            };
            composer2.updateRememberedValue(objRememberedValue2);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            OutlinedTextFieldKt.OutlinedTextField(strGridPage$lambda$7, (Function1) objRememberedValue2, modifierWeight$default12, false, false, (TextStyle) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m15getLambda$1932044132$OLauncherMod_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, keyboardOptions6, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer3, 1572864, 12779520, 0, 8224696);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            TextKt.Text--4IGK_g("列数 4–8，行数 3–8", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 6, 0, 65530);
            Alignment.Vertical centerVertically8 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier9 = Modifier.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy9 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically8, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap16 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier($composer, modifier9);
            constructor = ComposeUiNode.Companion.getConstructor();
            int i1111111 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            composer4 = Updater.constructor-impl($composer);
            Updater.set-impl(composer4, measurePolicyRowMeasurePolicy9, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash16 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer4.getInserting()) {
            }
            composer4.updateRememberedValue(Integer.valueOf(iHashCode));
            composer4.apply(Integer.valueOf(iHashCode), setCompositeKeyHash16);
            Updater.set-impl(composer4, modifierMaterializeModifier16, ComposeUiNode.Companion.getSetModifier());
            int i1111112 = (i1111111 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i1111113 = ((384 >> 6) & 112) | 6;
            RowScope rowScope10 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -410845584, "C157@6521L299,163@6883L18,163@6837L65:ComposeScreens.kt#7v8o1v");
            Modifier modifierWeight$default14 = RowScope.weight$default(rowScope10, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy8 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap17 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier17 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default14);
            constructor2 = ComposeUiNode.Companion.getConstructor();
            int i1111114 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor2;
                $composer.createNode(function1);
            } else {
                function1 = constructor2;
                $composer.useNode();
            }
            composer5 = Updater.constructor-impl($composer);
            Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy8, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer5, currentCompositionLocalMap17, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash17 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer5.getInserting()) {
                composer6 = $composer;
                if (!Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(iHashCode2))) {
                }
                Updater.set-impl(composer5, modifierMaterializeModifier17, ComposeUiNode.Companion.getSetModifier());
                int i1111115 = (i1111114 >> 6) & 14;
                Composer composer113 = composer6;
                ComposerKt.sourceInformationMarkerStart(composer113, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope15 = ColumnScopeInstance.INSTANCE;
                int i1111116 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer113, -856793924, "C158@6571L44,160@6705L10,161@6773L11,159@6636L166:ComposeScreens.kt#7v8o1v");
                TextKt.Text--4IGK_g("保留空位", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer113, 196614, 0, 131038);
                TextKt.Text--4IGK_g("禁止系统在启动时紧凑重排图标", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer113, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer113, MaterialTheme.$stable).getBodySmall(), composer113, 6, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer113);
                ComposerKt.sourceInformationMarkerEnd(composer113);
                composer6.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                boolean zGridPage$lambda$111 = GridPage$lambda$7($keepEmpty$delegate);
                ComposerKt.sourceInformationMarkerStart($composer, -1675809848, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged3 = $composer.changed($keepEmpty$delegate);
                objRememberedValue3 = $composer.rememberedValue();
                if (zChanged3) {
                    composer7 = $composer;
                    if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    SwitchKt.Switch(zGridPage$lambda$111, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    boolean z119 = !GridPage$lambda$16($saving$delegate);
                    Modifier modifierFillMaxWidth$default119 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                    objRememberedValue4 = $composer.rememberedValue();
                    if (zChanged4) {
                        Object obj11111110 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                            public final Object invoke() {
                                return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                            }
                        };
                        $composer.updateRememberedValue(obj11111110);
                        objRememberedValue4 = obj11111110;
                    } else {
                        Object obj11111111 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                            public final Object invoke() {
                                return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                            }
                        };
                        $composer.updateRememberedValue(obj11111111);
                        objRememberedValue4 = obj11111111;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default119, z119, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                        public final Object invoke(Object obj11111112, Object obj11111113, Object obj11111114) {
                            return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj11111112, (Composer) obj11111113, ((Integer) obj11111114).intValue());
                        }
                    }, $composer, 54), $composer, 805306416, 504);
                    TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer7 = $composer;
                }
                Object obj11111112 = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda54
                    public final Object invoke(Object obj11111113) {
                        return ComposeScreensKt.GridPage$lambda$19$0$1$1$0($keepEmpty$delegate, ((Boolean) obj11111113).booleanValue());
                    }
                };
                $composer.updateRememberedValue(obj11111112);
                objRememberedValue3 = obj11111112;
                ComposerKt.sourceInformationMarkerEnd(composer7);
                SwitchKt.Switch(zGridPage$lambda$111, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                boolean z1110 = !GridPage$lambda$16($saving$delegate);
                Modifier modifierFillMaxWidth$default1110 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                objRememberedValue4 = $composer.rememberedValue();
                if (zChanged4) {
                    Object obj11111113 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                        public final Object invoke() {
                            return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj11111113);
                    objRememberedValue4 = obj11111113;
                } else {
                    Object obj11111114 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                        public final Object invoke() {
                            return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj11111114);
                    objRememberedValue4 = obj11111114;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default1110, z1110, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                    public final Object invoke(Object obj11111115, Object obj11111116, Object obj11111117) {
                        return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj11111115, (Composer) obj11111116, ((Integer) obj11111117).intValue());
                    }
                }, $composer, 54), $composer, 805306416, 504);
                TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer6 = $composer;
            }
            composer5.updateRememberedValue(Integer.valueOf(iHashCode2));
            composer5.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash17);
            Updater.set-impl(composer5, modifierMaterializeModifier17, ComposeUiNode.Companion.getSetModifier());
            int i1111117 = (i1111114 >> 6) & 14;
            Composer composer114 = composer6;
            ComposerKt.sourceInformationMarkerStart(composer114, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope16 = ColumnScopeInstance.INSTANCE;
            int i1111118 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer114, -856793924, "C158@6571L44,160@6705L10,161@6773L11,159@6636L166:ComposeScreens.kt#7v8o1v");
            TextKt.Text--4IGK_g("保留空位", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer114, 196614, 0, 131038);
            TextKt.Text--4IGK_g("禁止系统在启动时紧凑重排图标", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer114, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer114, MaterialTheme.$stable).getBodySmall(), composer114, 6, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composer114);
            ComposerKt.sourceInformationMarkerEnd(composer114);
            composer6.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            boolean zGridPage$lambda$112 = GridPage$lambda$7($keepEmpty$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, -1675809848, "CC(remember):ComposeScreens.kt#9igjgp");
            zChanged3 = $composer.changed($keepEmpty$delegate);
            objRememberedValue3 = $composer.rememberedValue();
            if (zChanged3) {
                composer7 = $composer;
                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer7);
                SwitchKt.Switch(zGridPage$lambda$112, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                boolean z1111 = !GridPage$lambda$16($saving$delegate);
                Modifier modifierFillMaxWidth$default1111 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
                objRememberedValue4 = $composer.rememberedValue();
                if (zChanged4) {
                    Object obj11111115 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                        public final Object invoke() {
                            return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj11111115);
                    objRememberedValue4 = obj11111115;
                } else {
                    Object obj11111116 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                        public final Object invoke() {
                            return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj11111116);
                    objRememberedValue4 = obj11111116;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default1111, z1111, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                    public final Object invoke(Object obj11111117, Object obj11111118, Object obj11111119) {
                        return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj11111117, (Composer) obj11111118, ((Integer) obj11111119).intValue());
                    }
                }, $composer, 54), $composer, 805306416, 504);
                TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer7 = $composer;
            }
            Object obj11111117 = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda54
                public final Object invoke(Object obj11111118) {
                    return ComposeScreensKt.GridPage$lambda$19$0$1$1$0($keepEmpty$delegate, ((Boolean) obj11111118).booleanValue());
                }
            };
            $composer.updateRememberedValue(obj11111117);
            objRememberedValue3 = obj11111117;
            ComposerKt.sourceInformationMarkerEnd(composer7);
            SwitchKt.Switch(zGridPage$lambda$112, (Function1) objRememberedValue3, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 124);
            ComposerKt.sourceInformationMarkerEnd(composer7);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            boolean z1112 = !GridPage$lambda$16($saving$delegate);
            Modifier modifierFillMaxWidth$default1112 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, -561766568, "CC(remember):ComposeScreens.kt#9igjgp");
            zChanged4 = $composer.changed($columns$delegate) | $composer.changed($rows$delegate) | $composer.changedInstance($scope) | $composer.changed($keepEmpty$delegate);
            objRememberedValue4 = $composer.rememberedValue();
            if (zChanged4) {
                Object obj11111118 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                    public final Object invoke() {
                        return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                    }
                };
                $composer.updateRememberedValue(obj11111118);
                objRememberedValue4 = obj11111118;
            } else {
                Object obj11111119 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda56
                    public final Object invoke() {
                        return ComposeScreensKt.GridPage$lambda$19$0$2$0($scope, $columns$delegate, $rows$delegate, $message$delegate, $saving$delegate, $keepEmpty$delegate, $diagnostics$delegate);
                    }
                };
                $composer.updateRememberedValue(obj11111119);
                objRememberedValue4 = obj11111119;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.Button((Function0) objRememberedValue4, modifierFillMaxWidth$default1112, z1112, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1037128641, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda57
                public final Object invoke(Object obj111111110, Object obj111111111, Object obj111111112) {
                    return ComposeScreensKt.GridPage$lambda$19$0$3($saving$delegate, (RowScope) obj111111110, (Composer) obj111111111, ((Integer) obj111111112).intValue());
                }
            }, $composer, 54), $composer, 805306416, 504);
            TextKt.Text--4IGK_g(GridPage$lambda$10($message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GridPage$lambda$19$0$0$0$0(MutableState $columns$delegate, String it) throws IOException {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it;
        Appendable sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        $columns$delegate.setValue(StringsKt.take(((StringBuilder) sb).toString(), 2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GridPage$lambda$19$0$0$1$0(MutableState $rows$delegate, String it) throws IOException {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it;
        Appendable sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        $rows$delegate.setValue(StringsKt.take(((StringBuilder) sb).toString(), 2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GridPage$lambda$19$0$1$1$0(MutableState $keepEmpty$delegate, boolean it) {
        GridPage$lambda$8($keepEmpty$delegate, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    public static final Unit GridPage$lambda$19$0$2$0(CoroutineScope $scope, MutableState $columns$delegate, MutableState $rows$delegate, MutableState $message$delegate, MutableState $saving$delegate, MutableState $keepEmpty$delegate, MutableState $diagnostics$delegate) {
        Integer x = StringsKt.toIntOrNull(GridPage$lambda$1($columns$delegate));
        Integer y = StringsKt.toIntOrNull(GridPage$lambda$4($rows$delegate));
        if (x == null || y == null) {
            $message$delegate.setValue("网格范围无效：列数 4–8，行数 3–8");
        } else {
            int iIntValue = x.intValue();
            boolean z = false;
            if (4 <= iIntValue && iIntValue < 9) {
                int iIntValue2 = y.intValue();
                if (3 <= iIntValue2 && iIntValue2 < 9) {
                    z = true;
                }
                if (z) {
                    GridPage$lambda$17($saving$delegate, true);
                    BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new ComposeScreensKt$GridPage$2$1$3$1$1(x, y, $keepEmpty$delegate, $saving$delegate, $message$delegate, $diagnostics$delegate, null), 3, (Object) null);
                } else {
                    $message$delegate.setValue("网格范围无效：列数 4–8，行数 3–8");
                }
            } else {
                $message$delegate.setValue("网格范围无效：列数 4–8，行数 3–8");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GridPage$lambda$19$0$3(MutableState $saving$delegate, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C183@7746L42:ComposeScreens.kt#7v8o1v");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1037128641, $changed, -1, "com.yu4032.olaunchermod.GridPage.<anonymous>.<anonymous>.<anonymous> (ComposeScreens.kt:183)");
            }
            TextKt.Text--4IGK_g(GridPage$lambda$16($saving$delegate) ? "正在保存…" : "应用网格并重启桌面", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GridPage$lambda$19$1(Function0 $onOpenMargins, ColumnScope $this$SettingsSurface, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$SettingsSurface, "$this$SettingsSurface");
        ComposerKt.sourceInformation($composer, "C188@7970L153:ComposeScreens.kt#7v8o1v");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1073589272, $changed, -1, "com.yu4032.olaunchermod.GridPage.<anonymous>.<anonymous> (ComposeScreens.kt:188)");
            }
            ButtonKt.FilledTonalButton($onOpenMargins, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m18getLambda$2116096554$OLauncherMod_debug(), $composer, 805306416, 508);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GridPage$lambda$19$2(Function0 $onOpenIconFix, ColumnScope $this$SettingsSurface, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$SettingsSurface, "$this$SettingsSurface");
        ComposerKt.sourceInformation($composer, "C199@8316L145:ComposeScreens.kt#7v8o1v");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(823390186, $changed, -1, "com.yu4032.olaunchermod.GridPage.<anonymous>.<anonymous> (ComposeScreens.kt:199)");
            }
            ButtonKt.FilledTonalButton($onOpenIconFix, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m19getLambda$219117096$OLauncherMod_debug(), $composer, 805306416, 508);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GridPage$lambda$19$3(final CoroutineScope $scope, final MutableState $diagnostics$delegate, ColumnScope $this$SettingsSurface, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$SettingsSurface, "$this$SettingsSurface");
        ComposerKt.sourceInformation($composer, "C207@8580L54,206@8538L181,213@8879L11,210@8732L176:ComposeScreens.kt#7v8o1v");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1771879915, $changed, -1, "com.yu4032.olaunchermod.GridPage.<anonymous>.<anonymous> (ComposeScreens.kt:206)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, 1969550945, "CC(remember):ComposeScreens.kt#9igjgp");
            boolean zChangedInstance = $composer.changedInstance($scope);
            Object objRememberedValue = $composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ComposeScreensKt.GridPage$lambda$19$3$0$0($scope, $diagnostics$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.OutlinedButton((Function0) objRememberedValue, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m10getLambda$1350665799$OLauncherMod_debug(), $composer, 805306416, 508);
            String strGridPage$lambda$13 = GridPage$lambda$13($diagnostics$delegate);
            if (StringsKt.isBlank(strGridPage$lambda$13)) {
                strGridPage$lambda$13 = "尚无状态记录";
            }
            TextKt.Text--4IGK_g(strGridPage$lambda$13, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(19), 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 6, 130034);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GridPage$lambda$19$3$0$0(CoroutineScope $scope, MutableState $diagnostics$delegate) {
        BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new ComposeScreensKt$GridPage$2$4$1$1$1($diagnostics$delegate, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v11 */
    /* JADX WARN: Type inference failed for: r21v12 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r22v9 */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r23v2 ??
	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void MarginPage(final kotlin.jvm.functions.Function0<kotlin.Unit> r50, androidx.compose.runtime.Composer r51, int r52) {
        /*
            Method dump skipped, instruction units count: 1688
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yu4032.olaunchermod.ComposeScreensKt.MarginPage(kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WorkspaceMarginConfig MarginPage$lambda$1(MutableState<WorkspaceMarginConfig> mutableState) {
        return (WorkspaceMarginConfig) ((State) mutableState).getValue();
    }

    private static final DockOffsetConfig MarginPage$lambda$4(MutableState<DockOffsetConfig> mutableState) {
        return (DockOffsetConfig) ((State) mutableState).getValue();
    }

    private static final boolean MarginPage$lambda$7(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void MarginPage$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState MarginPage$lambda$6$0(int $currentOrientation) {
        return SnapshotStateKt.mutableStateOf$default(Boolean.valueOf($currentOrientation == 1), (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    private static final boolean MarginPage$lambda$10(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MarginPage$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean MarginPage$lambda$13(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MarginPage$lambda$14(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String MarginPage$lambda$16(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final boolean MarginPage$lambda$19(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MarginPage$lambda$20(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean MarginPage$lambda$22(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MarginPage$lambda$23(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean MarginPage$lambda$25(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void MarginPage$lambda$26(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final int MarginPage$lambda$28(MutableIntState $editAxis$delegate) {
        return ((IntState) $editAxis$delegate).getIntValue();
    }

    private static final boolean MarginPage$lambda$31(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void MarginPage$lambda$32(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final void MarginPage$update(MutableState<WorkspaceMarginConfig> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, int axis, int value) {
        int limited = RangesKt.coerceIn(value, -600, 600);
        mutableState.setValue(MarginPage$lambda$1(mutableState).with(MarginPage$lambda$7(mutableState2), axis, limited));
        MarginPage$lambda$14(mutableState3, true);
    }

    private static final void MarginPage$updateDock(MutableState<DockOffsetConfig> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, int value) {
        int limited = RangesKt.coerceIn(value, -300, 300);
        mutableState.setValue(MarginPage$lambda$4(mutableState).with(MarginPage$lambda$7(mutableState2), limited));
        MarginPage$lambda$14(mutableState3, true);
    }

    private static final void MarginPage$applyNow(CoroutineScope scope, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<WorkspaceMarginConfig> mutableState3, MutableState<DockOffsetConfig> mutableState4, MutableState<String> mutableState5, MutableState<Boolean> mutableState6, MutableState<Boolean> mutableState7) {
        if (!MarginPage$lambda$10(mutableState) || MarginPage$lambda$19(mutableState2)) {
            return;
        }
        MarginPage$lambda$20(mutableState2, true);
        WorkspaceMarginConfig snapshot = MarginPage$lambda$1(mutableState3);
        DockOffsetConfig dockSnapshot = MarginPage$lambda$4(mutableState4);
        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new ComposeScreensKt$MarginPage$applyNow$1(snapshot, dockSnapshot, mutableState2, mutableState5, mutableState6, mutableState7, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:44:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:45:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:47:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:48:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:51:0x0350  */
    public static final Unit MarginPage$lambda$34(Function0 $onBack, final MutableState $portrait$delegate, final MutableState $draft$delegate, final List $labels, final List $details, final MutableIntState $editAxis$delegate, final MutableState $dirty$delegate, final MutableState $dockDraft$delegate, final MutableState $editDock$delegate, final CoroutineScope $scope, final MutableState $loaded$delegate, final MutableState $saving$delegate, final MutableState $initialLegacyAsymmetric$delegate, final MutableState $showLegacyConfirm$delegate, final MutableState $status$delegate, ColumnScope $this$PageFrame, Composer $composer, int $changed) {
        Function0 function0;
        Composer composer;
        final int dockValue;
        final String dockDirection;
        Intrinsics.checkNotNullParameter($this$PageFrame, "$this$PageFrame");
        ComposerKt.sourceInformation($composer, "C300@12292L47,301@12348L540,316@12968L1594,316@12897L1665,353@14900L1407,353@14828L1479,380@16370L1235,380@16316L1289,409@17614L30:ComposeScreens.kt#7v8o1v");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-357437632, $changed, -1, "com.yu4032.olaunchermod.MarginPage.<anonymous> (ComposeScreens.kt:300)");
            }
            ButtonKt.TextButton($onBack, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m16getLambda$1981115587$OLauncherMod_debug(), $composer, 805306368, 510);
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontal, Alignment.Companion.getTop(), $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer composer2 = Updater.constructor-impl($composer);
            Updater.set-impl(composer2, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(iHashCode))) {
                composer2.updateRememberedValue(Integer.valueOf(iHashCode));
                composer2.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.set-impl(composer2, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i3 = ((54 >> 6) & 112) | 6;
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 869076196, "C306@12591L20,303@12467L200,312@12803L19,309@12680L198:ComposeScreens.kt#7v8o1v");
            Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
            boolean z = !MarginPage$lambda$7($portrait$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, -941793032, "CC(remember):ComposeScreens.kt#9igjgp");
            boolean zChanged = $composer.changed($portrait$delegate);
            Object objRememberedValue = $composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda61
                    public final Object invoke() {
                        return ComposeScreensKt.MarginPage$lambda$34$0$0$0($portrait$delegate);
                    }
                };
                $composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ChipKt.FilterChip(z, (Function0) objRememberedValue, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$1078074583$OLauncherMod_debug(), modifierWeight$default, false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, $composer, 384, 0, 4080);
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
            boolean zMarginPage$lambda$7 = MarginPage$lambda$7($portrait$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, -941786249, "CC(remember):ComposeScreens.kt#9igjgp");
            boolean zChanged2 = $composer.changed($portrait$delegate);
            Object objRememberedValue2 = $composer.rememberedValue();
            if (!zChanged2) {
                composer = $composer;
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ChipKt.FilterChip(zMarginPage$lambda$7, (Function0) objRememberedValue2, ComposableSingletons$ComposeScreensKt.INSTANCE.m20getLambda$279868338$OLauncherMod_debug(), modifierWeight$default2, false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, composer, 384, 0, 4080);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SettingsSurface("工作区边距", "单位 dp · -600～600。0 为系统原始距离；上下值按当前屏幕剩余空间适配。", ComposableLambdaKt.rememberComposableLambda(94328269, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ComposeScreensKt.MarginPage$lambda$34$1($draft$delegate, $portrait$delegate, $labels, $details, $editAxis$delegate, $dirty$delegate, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, $composer, 54), $composer, 438);
                dockValue = MarginPage$lambda$4($dockDraft$delegate).get(MarginPage$lambda$7($portrait$delegate));
                if (dockValue == 0) {
                    dockDirection = "当前：系统默认位置";
                } else if (dockValue > 0) {
                    dockDirection = "当前：向下偏移 " + dockValue + " dp（正值下移、负值上移）";
                } else {
                    dockDirection = "当前：向上偏移 " + (-dockValue) + " dp（正值下移、负值上移）";
                }
                SettingsSurface("Dock 栏垂直位移", "单位 dp · -300～300。竖屏上移时会自动适配页面指示器与图标高度。", ComposableLambdaKt.rememberComposableLambda(-222703868, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ComposeScreensKt.MarginPage$lambda$34$2(dockValue, $portrait$delegate, dockDirection, $editDock$delegate, $dockDraft$delegate, $dirty$delegate, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, $composer, 54), $composer, 438);
                SettingsSurface("重置与应用", "修改会先保留在本页面；保存时才写入配置并重启桌面。", ComposableLambdaKt.rememberComposableLambda(-187879931, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ComposeScreensKt.MarginPage$lambda$34$3($scope, $portrait$delegate, $draft$delegate, $dockDraft$delegate, $dirty$delegate, $loaded$delegate, $saving$delegate, $initialLegacyAsymmetric$delegate, $showLegacyConfirm$delegate, $status$delegate, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, $composer, 54), $composer, 438);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), $composer, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer = $composer;
            }
            objRememberedValue2 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return ComposeScreensKt.MarginPage$lambda$34$0$1$0($portrait$delegate);
                }
            };
            $composer.updateRememberedValue(objRememberedValue2);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ChipKt.FilterChip(zMarginPage$lambda$7, (Function0) objRememberedValue2, ComposableSingletons$ComposeScreensKt.INSTANCE.m20getLambda$279868338$OLauncherMod_debug(), modifierWeight$default2, false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, composer, 384, 0, 4080);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SettingsSurface("工作区边距", "单位 dp · -600～600。0 为系统原始距离；上下值按当前屏幕剩余空间适配。", ComposableLambdaKt.rememberComposableLambda(94328269, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ComposeScreensKt.MarginPage$lambda$34$1($draft$delegate, $portrait$delegate, $labels, $details, $editAxis$delegate, $dirty$delegate, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 438);
            dockValue = MarginPage$lambda$4($dockDraft$delegate).get(MarginPage$lambda$7($portrait$delegate));
            if (dockValue == 0) {
                dockDirection = "当前：系统默认位置";
            } else if (dockValue > 0) {
                dockDirection = "当前：向下偏移 " + dockValue + " dp（正值下移、负值上移）";
            } else {
                dockDirection = "当前：向上偏移 " + (-dockValue) + " dp（正值下移、负值上移）";
            }
            SettingsSurface("Dock 栏垂直位移", "单位 dp · -300～300。竖屏上移时会自动适配页面指示器与图标高度。", ComposableLambdaKt.rememberComposableLambda(-222703868, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ComposeScreensKt.MarginPage$lambda$34$2(dockValue, $portrait$delegate, dockDirection, $editDock$delegate, $dockDraft$delegate, $dirty$delegate, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 438);
            SettingsSurface("重置与应用", "修改会先保留在本页面；保存时才写入配置并重启桌面。", ComposableLambdaKt.rememberComposableLambda(-187879931, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ComposeScreensKt.MarginPage$lambda$34$3($scope, $portrait$delegate, $draft$delegate, $dockDraft$delegate, $dirty$delegate, $loaded$delegate, $saving$delegate, $initialLegacyAsymmetric$delegate, $showLegacyConfirm$delegate, $status$delegate, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 438);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$34$0$0$0(MutableState $portrait$delegate) {
        MarginPage$lambda$8($portrait$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$34$0$1$0(MutableState $portrait$delegate) {
        MarginPage$lambda$8($portrait$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x06cf  */
    /* JADX WARN: Code duplicated, block: B:103:0x06da  */
    /* JADX WARN: Code duplicated, block: B:104:0x06de  */
    /* JADX WARN: Code duplicated, block: B:108:0x0750  */
    /* JADX WARN: Code duplicated, block: B:112:0x0761  */
    /* JADX WARN: Code duplicated, block: B:115:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:116:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:77:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:80:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:81:0x05bc  */
    public static final Unit MarginPage$lambda$34$1(final MutableState $draft$delegate, final MutableState $portrait$delegate, List $labels, List $details, final MutableIntState $editAxis$delegate, final MutableState $dirty$delegate, ColumnScope $this$SettingsSurface, Composer $composer, int $changed) {
        Function0 function0;
        Function0 function1;
        Function0 function2;
        float f;
        int iHashCode;
        Function0 constructor;
        Function0 function3;
        Composer composer;
        boolean zChanged;
        Object objRememberedValue;
        boolean zChanged2;
        Object objRememberedValue2;
        Composer composer2;
        Object obj;
        boolean zChanged3;
        Object obj2;
        int axis;
        Composer composer3;
        int axis2;
        Composer composer4 = $composer;
        Intrinsics.checkNotNullParameter($this$SettingsSurface, "$this$SettingsSurface");
        ComposerKt.sourceInformation(composer4, "C*319@13073L1415:ComposeScreens.kt#7v8o1v");
        if (composer4.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(94328269, $changed, -1, "com.yu4032.olaunchermod.MarginPage.<anonymous>.<anonymous> (ComposeScreens.kt:317)");
            }
            final int axis3 = 0;
            while (axis3 < 3) {
                final int value = MarginPage$lambda$1($draft$delegate).get(MarginPage$lambda$7($portrait$delegate), axis3);
                Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier = Modifier.Companion;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(vertical, Alignment.Companion.getStart(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
                Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
                int i = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function0 = constructor2;
                    $composer.createNode(function0);
                } else {
                    function0 = constructor2;
                    $composer.useNode();
                }
                Composer composer5 = Updater.constructor-impl($composer);
                Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer5, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer5.getInserting() || !Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(iHashCode2))) {
                    composer5.updateRememberedValue(Integer.valueOf(iHashCode2));
                    composer5.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash);
                }
                Updater.set-impl(composer5, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i2 = (i >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i3 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1185402440, "C320@13152L556,332@13826L33,330@13729L202,335@13952L518:ComposeScreens.kt#7v8o1v");
                Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier2 = Modifier.Companion;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifier2);
                Function0 constructor3 = ComposeUiNode.Companion.getConstructor();
                int i4 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor3;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor3;
                    $composer.useNode();
                }
                Composer composer6 = Updater.constructor-impl($composer);
                Updater.set-impl(composer6, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer6, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer6.getInserting() || !Intrinsics.areEqual(composer6.rememberedValue(), Integer.valueOf(iHashCode3))) {
                    composer6.updateRememberedValue(Integer.valueOf(iHashCode3));
                    composer6.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash2);
                }
                Updater.set-impl(composer6, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i5 = (i4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i6 = ((384 >> 6) & 112) | 6;
                RowScope rowScope = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -396937270, "C321@13230L286,326@13562L19,326@13583L103,326@13541L145:ComposeScreens.kt#7v8o1v");
                Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap3 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default);
                Function0 constructor4 = ComposeUiNode.Companion.getConstructor();
                int i7 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function2 = constructor4;
                    $composer.createNode(function2);
                } else {
                    function2 = constructor4;
                    $composer.useNode();
                }
                Composer composer7 = Updater.constructor-impl($composer);
                Updater.set-impl(composer7, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer7, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer7.getInserting() || !Intrinsics.areEqual(composer7.rememberedValue(), Integer.valueOf(iHashCode4))) {
                    composer7.updateRememberedValue(Integer.valueOf(iHashCode4));
                    composer7.apply(Integer.valueOf(iHashCode4), setCompositeKeyHash3);
                }
                Updater.set-impl(composer7, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                int i8 = (i7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                int i9 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 926489214, "C322@13288L52,324@13461L11,323@13369L121:ComposeScreens.kt#7v8o1v");
                TextKt.Text--4IGK_g((String) $labels.get(axis3), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196608, 0, 131038);
                TextKt.Text--4IGK_g((String) $details.get(axis3), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerStart($composer, 1234131748, "CC(remember):ComposeScreens.kt#9igjgp");
                boolean zChanged4 = $composer.changed(axis3);
                Object objRememberedValue3 = $composer.rememberedValue();
                if (zChanged4 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                    Object obj3 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda39
                        public final Object invoke() {
                            return ComposeScreensKt.MarginPage$lambda$34$1$0$0$1$0(axis3, $editAxis$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj3);
                    objRememberedValue3 = obj3;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ButtonKt.TextButton((Function0) objRememberedValue3, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(669752116, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda40
                    public final Object invoke(Object obj4, Object obj5, Object obj6) {
                        return ComposeScreensKt.MarginPage$lambda$34$1$0$0$2(value, (RowScope) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                    }
                }, $composer, 54), $composer, 805306368, 510);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                float f2 = value;
                ComposerKt.sourceInformationMarkerStart($composer, -1347214250, "CC(remember):ComposeScreens.kt#9igjgp");
                boolean zChanged5 = $composer.changed($portrait$delegate) | $composer.changed(axis3);
                Object objRememberedValue4 = $composer.rememberedValue();
                if (zChanged5) {
                    f = f2;
                } else {
                    f = f2;
                    if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    SliderKt.Slider(f, (Function1) objRememberedValue4, (Modifier) null, false, RangesKt.rangeTo(-600.0f, 600.0f), 0, (Function0) null, (SliderColors) null, (MutableInteractionSource) null, $composer, 0, 492);
                    Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
                    Arrangement.Horizontal end = Arrangement.INSTANCE.getEnd();
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(end, centerVertically2, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = $composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default);
                    constructor = ComposeUiNode.Companion.getConstructor();
                    int i10 = ((((438 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function3 = constructor;
                        $composer.createNode(function3);
                    } else {
                        function3 = constructor;
                        $composer.useNode();
                    }
                    composer = Updater.constructor-impl($composer);
                    Updater.set-impl(composer, measurePolicyRowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!composer.getInserting() || !Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                        composer.updateRememberedValue(Integer.valueOf(iHashCode));
                        composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash4);
                    }
                    Updater.set-impl(composer, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
                    int i11 = (i10 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope2 = RowScopeInstance.INSTANCE;
                    int i12 = ((438 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -1070774972, "C338@14176L19,338@14155L56,339@14261L27,339@14236L67,340@14328L28,341@14406L27,341@14381L67:ComposeScreens.kt#7v8o1v");
                    ComposerKt.sourceInformationMarkerStart($composer, -865824723, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged = $composer.changed($portrait$delegate) | $composer.changed(axis3);
                    objRememberedValue = $composer.rememberedValue();
                    if (!zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda42
                            public final Object invoke() {
                                return ComposeScreensKt.MarginPage$lambda$34$1$0$2$0$0(axis3, $draft$delegate, $portrait$delegate, $dirty$delegate);
                            }
                        };
                        $composer.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m11getLambda$1401405283$OLauncherMod_debug(), $composer, 805306368, 510);
                    ComposerKt.sourceInformationMarkerStart($composer, -865821995, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged2 = $composer.changed(value) | $composer.changed($portrait$delegate) | $composer.changed(axis3);
                    objRememberedValue2 = $composer.rememberedValue();
                    if (zChanged2) {
                        composer2 = $composer;
                    } else {
                        composer2 = $composer;
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            obj = objRememberedValue2;
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ButtonKt.OutlinedButton((Function0) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$590663048$OLauncherMod_debug(), $composer, 805306368, 510);
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
                        ComposerKt.sourceInformationMarkerStart($composer, -865817355, "CC(remember):ComposeScreens.kt#9igjgp");
                        zChanged3 = $composer.changed($portrait$delegate) | $composer.changed(axis3) | $composer.changed(value);
                        Object objRememberedValue5 = $composer.rememberedValue();
                        if (!zChanged3 || objRememberedValue5 == Composer.Companion.getEmpty()) {
                            int i13 = axis3;
                            obj2 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda45
                                public final Object invoke() {
                                    return ComposeScreensKt.MarginPage$lambda$34$1$0$2$2$0(axis3, value, $draft$delegate, $portrait$delegate, $dirty$delegate);
                                }
                            };
                            axis = i13;
                            $composer.updateRememberedValue(obj2);
                        } else {
                            int i14 = axis3;
                            obj2 = objRememberedValue5;
                            axis = i14;
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ButtonKt.OutlinedButton((Function0) obj2, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$2008503601$OLauncherMod_debug(), $composer, 805306368, 510);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (axis < 2) {
                            composer3 = $composer;
                            composer3.startReplaceGroup(455202944);
                            ComposerKt.sourceInformation(composer3, "344@14519L19");
                            axis2 = axis;
                            DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, 0L, composer3, 0, 7);
                        } else {
                            composer3 = $composer;
                            axis2 = axis;
                            composer3.startReplaceGroup(1211984949);
                        }
                        composer3.endReplaceGroup();
                        axis3 = axis2 + 1;
                        composer4 = composer3;
                    }
                    obj = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda43
                        public final Object invoke() {
                            return ComposeScreensKt.MarginPage$lambda$34$1$0$2$1$0(axis3, value, $draft$delegate, $portrait$delegate, $dirty$delegate);
                        }
                    };
                    composer2.updateRememberedValue(obj);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ButtonKt.OutlinedButton((Function0) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$590663048$OLauncherMod_debug(), $composer, 805306368, 510);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
                    ComposerKt.sourceInformationMarkerStart($composer, -865817355, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged3 = $composer.changed($portrait$delegate) | $composer.changed(axis3) | $composer.changed(value);
                    Object objRememberedValue6 = $composer.rememberedValue();
                    if (zChanged3) {
                        int i15 = axis3;
                        obj2 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda45
                            public final Object invoke() {
                                return ComposeScreensKt.MarginPage$lambda$34$1$0$2$2$0(axis3, value, $draft$delegate, $portrait$delegate, $dirty$delegate);
                            }
                        };
                        axis = i15;
                        $composer.updateRememberedValue(obj2);
                    } else {
                        int i16 = axis3;
                        obj2 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda45
                            public final Object invoke() {
                                return ComposeScreensKt.MarginPage$lambda$34$1$0$2$2$0(axis3, value, $draft$delegate, $portrait$delegate, $dirty$delegate);
                            }
                        };
                        axis = i16;
                        $composer.updateRememberedValue(obj2);
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ButtonKt.OutlinedButton((Function0) obj2, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$2008503601$OLauncherMod_debug(), $composer, 805306368, 510);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (axis < 2) {
                        composer3 = $composer;
                        composer3.startReplaceGroup(455202944);
                        ComposerKt.sourceInformation(composer3, "344@14519L19");
                        axis2 = axis;
                        DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, 0L, composer3, 0, 7);
                    } else {
                        composer3 = $composer;
                        axis2 = axis;
                        composer3.startReplaceGroup(1211984949);
                    }
                    composer3.endReplaceGroup();
                    axis3 = axis2 + 1;
                    composer4 = composer3;
                }
                Object obj4 = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda41
                    public final Object invoke(Object obj5) {
                        return ComposeScreensKt.MarginPage$lambda$34$1$0$1$0(axis3, $draft$delegate, $portrait$delegate, $dirty$delegate, ((Float) obj5).floatValue());
                    }
                };
                $composer.updateRememberedValue(obj4);
                objRememberedValue4 = obj4;
                ComposerKt.sourceInformationMarkerEnd($composer);
                SliderKt.Slider(f, (Function1) objRememberedValue4, (Modifier) null, false, RangesKt.rangeTo(-600.0f, 600.0f), 0, (Function0) null, (SliderColors) null, (MutableInteractionSource) null, $composer, 0, 492);
                Alignment.Vertical centerVertically3 = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal end2 = Arrangement.INSTANCE.getEnd();
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(end2, centerVertically3, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap5 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default2);
                constructor = ComposeUiNode.Companion.getConstructor();
                int i17 = ((((438 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function3 = constructor;
                    $composer.createNode(function3);
                } else {
                    function3 = constructor;
                    $composer.useNode();
                }
                composer = Updater.constructor-impl($composer);
                Updater.set-impl(composer, measurePolicyRowMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer.getInserting()) {
                }
                composer.updateRememberedValue(Integer.valueOf(iHashCode));
                composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash5);
                Updater.set-impl(composer, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
                int i18 = (i17 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope3 = RowScopeInstance.INSTANCE;
                int i19 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1070774972, "C338@14176L19,338@14155L56,339@14261L27,339@14236L67,340@14328L28,341@14406L27,341@14381L67:ComposeScreens.kt#7v8o1v");
                ComposerKt.sourceInformationMarkerStart($composer, -865824723, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged = $composer.changed($portrait$delegate) | $composer.changed(axis3);
                objRememberedValue = $composer.rememberedValue();
                if (!zChanged) {
                }
                objRememberedValue = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda42
                    public final Object invoke() {
                        return ComposeScreensKt.MarginPage$lambda$34$1$0$2$0$0(axis3, $draft$delegate, $portrait$delegate, $dirty$delegate);
                    }
                };
                $composer.updateRememberedValue(objRememberedValue);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m11getLambda$1401405283$OLauncherMod_debug(), $composer, 805306368, 510);
                ComposerKt.sourceInformationMarkerStart($composer, -865821995, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged2 = $composer.changed(value) | $composer.changed($portrait$delegate) | $composer.changed(axis3);
                objRememberedValue2 = $composer.rememberedValue();
                if (zChanged2) {
                    composer2 = $composer;
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        obj = objRememberedValue2;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ButtonKt.OutlinedButton((Function0) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$590663048$OLauncherMod_debug(), $composer, 805306368, 510);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
                    ComposerKt.sourceInformationMarkerStart($composer, -865817355, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged3 = $composer.changed($portrait$delegate) | $composer.changed(axis3) | $composer.changed(value);
                    Object objRememberedValue7 = $composer.rememberedValue();
                    if (zChanged3) {
                        int i110 = axis3;
                        obj2 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda45
                            public final Object invoke() {
                                return ComposeScreensKt.MarginPage$lambda$34$1$0$2$2$0(axis3, value, $draft$delegate, $portrait$delegate, $dirty$delegate);
                            }
                        };
                        axis = i110;
                        $composer.updateRememberedValue(obj2);
                    } else {
                        int i111 = axis3;
                        obj2 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda45
                            public final Object invoke() {
                                return ComposeScreensKt.MarginPage$lambda$34$1$0$2$2$0(axis3, value, $draft$delegate, $portrait$delegate, $dirty$delegate);
                            }
                        };
                        axis = i111;
                        $composer.updateRememberedValue(obj2);
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ButtonKt.OutlinedButton((Function0) obj2, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$2008503601$OLauncherMod_debug(), $composer, 805306368, 510);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (axis < 2) {
                        composer3 = $composer;
                        composer3.startReplaceGroup(455202944);
                        ComposerKt.sourceInformation(composer3, "344@14519L19");
                        axis2 = axis;
                        DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, 0L, composer3, 0, 7);
                    } else {
                        composer3 = $composer;
                        axis2 = axis;
                        composer3.startReplaceGroup(1211984949);
                    }
                    composer3.endReplaceGroup();
                    axis3 = axis2 + 1;
                    composer4 = composer3;
                } else {
                    composer2 = $composer;
                }
                obj = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda43
                    public final Object invoke() {
                        return ComposeScreensKt.MarginPage$lambda$34$1$0$2$1$0(axis3, value, $draft$delegate, $portrait$delegate, $dirty$delegate);
                    }
                };
                composer2.updateRememberedValue(obj);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ButtonKt.OutlinedButton((Function0) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$590663048$OLauncherMod_debug(), $composer, 805306368, 510);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
                ComposerKt.sourceInformationMarkerStart($composer, -865817355, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged3 = $composer.changed($portrait$delegate) | $composer.changed(axis3) | $composer.changed(value);
                Object objRememberedValue8 = $composer.rememberedValue();
                if (zChanged3) {
                    int i112 = axis3;
                    obj2 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda45
                        public final Object invoke() {
                            return ComposeScreensKt.MarginPage$lambda$34$1$0$2$2$0(axis3, value, $draft$delegate, $portrait$delegate, $dirty$delegate);
                        }
                    };
                    axis = i112;
                    $composer.updateRememberedValue(obj2);
                } else {
                    int i113 = axis3;
                    obj2 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda45
                        public final Object invoke() {
                            return ComposeScreensKt.MarginPage$lambda$34$1$0$2$2$0(axis3, value, $draft$delegate, $portrait$delegate, $dirty$delegate);
                        }
                    };
                    axis = i113;
                    $composer.updateRememberedValue(obj2);
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ButtonKt.OutlinedButton((Function0) obj2, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$2008503601$OLauncherMod_debug(), $composer, 805306368, 510);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (axis < 2) {
                    composer3 = $composer;
                    composer3.startReplaceGroup(455202944);
                    ComposerKt.sourceInformation(composer3, "344@14519L19");
                    axis2 = axis;
                    DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, 0L, composer3, 0, 7);
                } else {
                    composer3 = $composer;
                    axis2 = axis;
                    composer3.startReplaceGroup(1211984949);
                }
                composer3.endReplaceGroup();
                axis3 = axis2 + 1;
                composer4 = composer3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer4.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$34$1$0$0$1$0(int $axis, MutableIntState $editAxis$delegate) {
        $editAxis$delegate.setIntValue($axis);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$34$1$0$0$2(int $value, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C327@13613L47:ComposeScreens.kt#7v8o1v");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(669752116, $changed, -1, "com.yu4032.olaunchermod.MarginPage.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ComposeScreens.kt:327)");
            }
            TextKt.Text--4IGK_g($value + " dp", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196608, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$34$1$0$1$0(int $axis, MutableState $draft$delegate, MutableState $portrait$delegate, MutableState $dirty$delegate, float it) {
        MarginPage$update($draft$delegate, $portrait$delegate, $dirty$delegate, $axis, MathKt.roundToInt(it));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$34$1$0$2$0$0(int $axis, MutableState $draft$delegate, MutableState $portrait$delegate, MutableState $dirty$delegate) {
        MarginPage$update($draft$delegate, $portrait$delegate, $dirty$delegate, $axis, 0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$34$1$0$2$1$0(int $axis, int $value, MutableState $draft$delegate, MutableState $portrait$delegate, MutableState $dirty$delegate) {
        MarginPage$update($draft$delegate, $portrait$delegate, $dirty$delegate, $axis, $value - 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$34$1$0$2$2$0(int $axis, int $value, MutableState $draft$delegate, MutableState $portrait$delegate, MutableState $dirty$delegate) {
        MarginPage$update($draft$delegate, $portrait$delegate, $dirty$delegate, $axis, $value + 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x070b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0717 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x0781  */
    /* JADX WARN: Code duplicated, block: B:28:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:31:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:32:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:43:0x031d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0329  */
    /* JADX WARN: Code duplicated, block: B:47:0x032f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0445  */
    /* JADX WARN: Code duplicated, block: B:59:0x0457  */
    /* JADX WARN: Code duplicated, block: B:62:0x04be  */
    /* JADX WARN: Code duplicated, block: B:66:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:70:0x057e  */
    /* JADX WARN: Code duplicated, block: B:73:0x058a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0590  */
    /* JADX WARN: Code duplicated, block: B:77:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:81:0x05d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x063a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0646  */
    /* JADX WARN: Code duplicated, block: B:93:0x0698  */
    /* JADX WARN: Code duplicated, block: B:97:0x06a4  */
    public static final Unit MarginPage$lambda$34$2(final int $dockValue, final MutableState $portrait$delegate, String $dockDirection, final MutableState $editDock$delegate, final MutableState $dockDraft$delegate, final MutableState $dirty$delegate, ColumnScope $this$SettingsSurface, Composer $composer, int $changed) {
        Function0 function0;
        int i;
        int iHashCode;
        Function0 constructor;
        Function0 function1;
        Composer composer;
        int iHashCode2;
        Function0 constructor2;
        Function0 function2;
        Composer composer2;
        Object objRememberedValue;
        float f;
        boolean zChanged;
        Object objRememberedValue2;
        float f2;
        int iHashCode3;
        Function0 constructor3;
        Function0 function3;
        Composer composer3;
        boolean zChanged2;
        Object objRememberedValue3;
        Composer composer4;
        Composer composer5;
        boolean zChanged3;
        Object objRememberedValue4;
        Composer composer6;
        boolean zChanged4;
        Object objRememberedValue5;
        Intrinsics.checkNotNullParameter($this$SettingsSurface, "$this$SettingsSurface");
        ComposerKt.sourceInformation($composer, "C354@14914L1383:ComposeScreens.kt#7v8o1v");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-222703868, $changed, -1, "com.yu4032.olaunchermod.MarginPage.<anonymous>.<anonymous> (ComposeScreens.kt:354)");
            }
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier = Modifier.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(vertical, Alignment.Companion.getStart(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor4 = ComposeUiNode.Companion.getConstructor();
            int i2 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor4;
                $composer.createNode(function0);
            } else {
                function0 = constructor4;
                $composer.useNode();
            }
            Composer composer7 = Updater.constructor-impl($composer);
            Updater.set-impl(composer7, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer7, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer7.getInserting()) {
                i = iHashCode4;
            } else {
                i = iHashCode4;
                if (!Intrinsics.areEqual(composer7.rememberedValue(), Integer.valueOf(i))) {
                }
                Updater.set-impl(composer7, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i3 = (i2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i4 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1172284825, "C355@14989L518,367@15617L31,365@15524L250,370@15791L492:ComposeScreens.kt#7v8o1v");
                Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier2 = Modifier.Companion;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifier2);
                constructor = ComposeUiNode.Companion.getConstructor();
                int i5 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor;
                    $composer.useNode();
                }
                composer = Updater.constructor-impl($composer);
                Updater.set-impl(composer, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer.getInserting() || !Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                    composer.updateRememberedValue(Integer.valueOf(iHashCode));
                    composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash2);
                }
                Updater.set-impl(composer, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i6 = (i5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i7 = ((384 >> 6) & 112) | 6;
                RowScope rowScope = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -2032507089, "C356@15063L264,361@15369L19,361@15390L99,361@15348L141:ComposeScreens.kt#7v8o1v");
                Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap3 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default);
                constructor2 = ComposeUiNode.Companion.getConstructor();
                int i8 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function2 = constructor2;
                    $composer.createNode(function2);
                } else {
                    function2 = constructor2;
                    $composer.useNode();
                }
                composer2 = Updater.constructor-impl($composer);
                Updater.set-impl(composer2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                    composer2.updateRememberedValue(Integer.valueOf(iHashCode2));
                    composer2.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash3);
                }
                Updater.set-impl(composer2, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                int i9 = (i8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                int i10 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 389063123, "C357@15117L46,359@15276L11,358@15188L117:ComposeScreens.kt#7v8o1v");
                TextKt.Text--4IGK_g("垂直位移", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196614, 0, 131038);
                TextKt.Text--4IGK_g($dockDirection, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerStart($composer, 904275965, "CC(remember):ComposeScreens.kt#9igjgp");
                objRememberedValue = $composer.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object obj = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda11
                        public final Object invoke() {
                            return ComposeScreensKt.MarginPage$lambda$34$2$0$0$1$0($editDock$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj);
                    objRememberedValue = obj;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1258033421, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda22
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return ComposeScreensKt.MarginPage$lambda$34$2$0$0$2($dockValue, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, $composer, 54), $composer, 805306374, 510);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                f = $dockValue;
                ComposerKt.sourceInformationMarkerStart($composer, -453438803, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged = $composer.changed($portrait$delegate);
                objRememberedValue2 = $composer.rememberedValue();
                if (zChanged) {
                    f2 = f;
                } else {
                    f2 = f;
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    SliderKt.Slider(f2, (Function1) objRememberedValue2, (Modifier) null, false, RangesKt.rangeTo(-300.0f, 300.0f), 0, (Function0) null, (SliderColors) null, (MutableInteractionSource) null, $composer, 0, 492);
                    Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
                    Arrangement.Horizontal end = Arrangement.INSTANCE.getEnd();
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(end, centerVertically2, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = $composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default);
                    constructor3 = ComposeUiNode.Companion.getConstructor();
                    int i11 = ((((438 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function3 = constructor3;
                        $composer.createNode(function3);
                    } else {
                        function3 = constructor3;
                        $composer.useNode();
                    }
                    composer3 = Updater.constructor-impl($composer);
                    Updater.set-impl(composer3, measurePolicyRowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer3, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode3))) {
                        composer3.updateRememberedValue(Integer.valueOf(iHashCode3));
                        composer3.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash4);
                    }
                    Updater.set-impl(composer3, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
                    int i12 = (i11 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope2 = RowScopeInstance.INSTANCE;
                    int i13 = ((438 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -825975275, "C373@16003L17,373@15982L54,374@16082L29,374@16057L69,375@16147L28,376@16221L29,376@16196L69:ComposeScreens.kt#7v8o1v");
                    ComposerKt.sourceInformationMarkerStart($composer, 1913018692, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged2 = $composer.changed($portrait$delegate);
                    objRememberedValue3 = $composer.rememberedValue();
                    if (zChanged2) {
                        composer4 = $composer;
                    } else {
                        composer4 = $composer;
                        if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ButtonKt.TextButton((Function0) objRememberedValue3, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m17getLambda$2089472138$OLauncherMod_debug(), composer4, 805306368, 510);
                        composer5 = composer4;
                        ComposerKt.sourceInformationMarkerStart(composer5, 1913021232, "CC(remember):ComposeScreens.kt#9igjgp");
                        zChanged3 = composer5.changed($portrait$delegate) | composer5.changed($dockValue);
                        objRememberedValue4 = composer5.rememberedValue();
                        if (zChanged3) {
                            composer6 = composer5;
                        } else {
                            composer6 = composer5;
                            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer6);
                            ButtonKt.OutlinedButton((Function0) objRememberedValue4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$1274468193$OLauncherMod_debug(), composer6, 805306368, 510);
                            Composer composer8 = composer6;
                            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer8, 6);
                            ComposerKt.sourceInformationMarkerStart(composer8, 1913025680, "CC(remember):ComposeScreens.kt#9igjgp");
                            zChanged4 = composer8.changed($portrait$delegate) | composer8.changed($dockValue);
                            objRememberedValue5 = composer8.rememberedValue();
                            if (!zChanged4 || objRememberedValue5 == Composer.Companion.getEmpty()) {
                                Object obj2 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda58
                                    public final Object invoke() {
                                        return ComposeScreensKt.MarginPage$lambda$34$2$0$2$2$0($dockValue, $dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                                    }
                                };
                                composer8.updateRememberedValue(obj2);
                                objRememberedValue5 = obj2;
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer8);
                            ButtonKt.OutlinedButton((Function0) objRememberedValue5, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$143398922$OLauncherMod_debug(), composer8, 805306368, 510);
                            ComposerKt.sourceInformationMarkerEnd(composer8);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        objRememberedValue4 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda55
                            public final Object invoke() {
                                return ComposeScreensKt.MarginPage$lambda$34$2$0$2$1$0($dockValue, $dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                            }
                        };
                        composer5.updateRememberedValue(objRememberedValue4);
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ButtonKt.OutlinedButton((Function0) objRememberedValue4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$1274468193$OLauncherMod_debug(), composer6, 805306368, 510);
                        Composer composer9 = composer6;
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer9, 6);
                        ComposerKt.sourceInformationMarkerStart(composer9, 1913025680, "CC(remember):ComposeScreens.kt#9igjgp");
                        zChanged4 = composer9.changed($portrait$delegate) | composer9.changed($dockValue);
                        objRememberedValue5 = composer9.rememberedValue();
                        if (!zChanged4) {
                        }
                        Object obj3 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda58
                            public final Object invoke() {
                                return ComposeScreensKt.MarginPage$lambda$34$2$0$2$2$0($dockValue, $dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                            }
                        };
                        composer9.updateRememberedValue(obj3);
                        objRememberedValue5 = obj3;
                        ComposerKt.sourceInformationMarkerEnd(composer9);
                        ButtonKt.OutlinedButton((Function0) objRememberedValue5, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$143398922$OLauncherMod_debug(), composer9, 805306368, 510);
                        ComposerKt.sourceInformationMarkerEnd(composer9);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    objRememberedValue3 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda44
                        public final Object invoke() {
                            return ComposeScreensKt.MarginPage$lambda$34$2$0$2$0$0($dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                        }
                    };
                    $composer.updateRememberedValue(objRememberedValue3);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ButtonKt.TextButton((Function0) objRememberedValue3, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m17getLambda$2089472138$OLauncherMod_debug(), composer4, 805306368, 510);
                    composer5 = composer4;
                    ComposerKt.sourceInformationMarkerStart(composer5, 1913021232, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged3 = composer5.changed($portrait$delegate) | composer5.changed($dockValue);
                    objRememberedValue4 = composer5.rememberedValue();
                    if (zChanged3) {
                        composer6 = composer5;
                        if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ButtonKt.OutlinedButton((Function0) objRememberedValue4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$1274468193$OLauncherMod_debug(), composer6, 805306368, 510);
                        Composer composer10 = composer6;
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer10, 6);
                        ComposerKt.sourceInformationMarkerStart(composer10, 1913025680, "CC(remember):ComposeScreens.kt#9igjgp");
                        zChanged4 = composer10.changed($portrait$delegate) | composer10.changed($dockValue);
                        objRememberedValue5 = composer10.rememberedValue();
                        if (!zChanged4) {
                        }
                        Object obj4 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda58
                            public final Object invoke() {
                                return ComposeScreensKt.MarginPage$lambda$34$2$0$2$2$0($dockValue, $dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                            }
                        };
                        composer10.updateRememberedValue(obj4);
                        objRememberedValue5 = obj4;
                        ComposerKt.sourceInformationMarkerEnd(composer10);
                        ButtonKt.OutlinedButton((Function0) objRememberedValue5, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$143398922$OLauncherMod_debug(), composer10, 805306368, 510);
                        ComposerKt.sourceInformationMarkerEnd(composer10);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer6 = composer5;
                    }
                    objRememberedValue4 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda55
                        public final Object invoke() {
                            return ComposeScreensKt.MarginPage$lambda$34$2$0$2$1$0($dockValue, $dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                        }
                    };
                    composer5.updateRememberedValue(objRememberedValue4);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ButtonKt.OutlinedButton((Function0) objRememberedValue4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$1274468193$OLauncherMod_debug(), composer6, 805306368, 510);
                    Composer composer11 = composer6;
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer11, 6);
                    ComposerKt.sourceInformationMarkerStart(composer11, 1913025680, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged4 = composer11.changed($portrait$delegate) | composer11.changed($dockValue);
                    objRememberedValue5 = composer11.rememberedValue();
                    if (!zChanged4) {
                    }
                    Object obj5 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda58
                        public final Object invoke() {
                            return ComposeScreensKt.MarginPage$lambda$34$2$0$2$2$0($dockValue, $dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                        }
                    };
                    composer11.updateRememberedValue(obj5);
                    objRememberedValue5 = obj5;
                    ComposerKt.sourceInformationMarkerEnd(composer11);
                    ButtonKt.OutlinedButton((Function0) objRememberedValue5, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$143398922$OLauncherMod_debug(), composer11, 805306368, 510);
                    ComposerKt.sourceInformationMarkerEnd(composer11);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                Object obj6 = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda33
                    public final Object invoke(Object obj7) {
                        return ComposeScreensKt.MarginPage$lambda$34$2$0$1$0($dockDraft$delegate, $portrait$delegate, $dirty$delegate, ((Float) obj7).floatValue());
                    }
                };
                $composer.updateRememberedValue(obj6);
                objRememberedValue2 = obj6;
                ComposerKt.sourceInformationMarkerEnd($composer);
                SliderKt.Slider(f2, (Function1) objRememberedValue2, (Modifier) null, false, RangesKt.rangeTo(-300.0f, 300.0f), 0, (Function0) null, (SliderColors) null, (MutableInteractionSource) null, $composer, 0, 492);
                Alignment.Vertical centerVertically3 = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal end2 = Arrangement.INSTANCE.getEnd();
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(end2, centerVertically3, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap5 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default2);
                constructor3 = ComposeUiNode.Companion.getConstructor();
                int i14 = ((((438 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function3 = constructor3;
                    $composer.createNode(function3);
                } else {
                    function3 = constructor3;
                    $composer.useNode();
                }
                composer3 = Updater.constructor-impl($composer);
                Updater.set-impl(composer3, measurePolicyRowMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer3, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer3.getInserting()) {
                }
                composer3.updateRememberedValue(Integer.valueOf(iHashCode3));
                composer3.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash5);
                Updater.set-impl(composer3, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
                int i15 = (i14 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope3 = RowScopeInstance.INSTANCE;
                int i16 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -825975275, "C373@16003L17,373@15982L54,374@16082L29,374@16057L69,375@16147L28,376@16221L29,376@16196L69:ComposeScreens.kt#7v8o1v");
                ComposerKt.sourceInformationMarkerStart($composer, 1913018692, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged2 = $composer.changed($portrait$delegate);
                objRememberedValue3 = $composer.rememberedValue();
                if (zChanged2) {
                    composer4 = $composer;
                    if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ButtonKt.TextButton((Function0) objRememberedValue3, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m17getLambda$2089472138$OLauncherMod_debug(), composer4, 805306368, 510);
                    composer5 = composer4;
                    ComposerKt.sourceInformationMarkerStart(composer5, 1913021232, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged3 = composer5.changed($portrait$delegate) | composer5.changed($dockValue);
                    objRememberedValue4 = composer5.rememberedValue();
                    if (zChanged3) {
                        composer6 = composer5;
                        if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ButtonKt.OutlinedButton((Function0) objRememberedValue4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$1274468193$OLauncherMod_debug(), composer6, 805306368, 510);
                        Composer composer12 = composer6;
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer12, 6);
                        ComposerKt.sourceInformationMarkerStart(composer12, 1913025680, "CC(remember):ComposeScreens.kt#9igjgp");
                        zChanged4 = composer12.changed($portrait$delegate) | composer12.changed($dockValue);
                        objRememberedValue5 = composer12.rememberedValue();
                        if (!zChanged4) {
                        }
                        Object obj7 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda58
                            public final Object invoke() {
                                return ComposeScreensKt.MarginPage$lambda$34$2$0$2$2$0($dockValue, $dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                            }
                        };
                        composer12.updateRememberedValue(obj7);
                        objRememberedValue5 = obj7;
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ButtonKt.OutlinedButton((Function0) objRememberedValue5, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$143398922$OLauncherMod_debug(), composer12, 805306368, 510);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer6 = composer5;
                    }
                    objRememberedValue4 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda55
                        public final Object invoke() {
                            return ComposeScreensKt.MarginPage$lambda$34$2$0$2$1$0($dockValue, $dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                        }
                    };
                    composer5.updateRememberedValue(objRememberedValue4);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ButtonKt.OutlinedButton((Function0) objRememberedValue4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$1274468193$OLauncherMod_debug(), composer6, 805306368, 510);
                    Composer composer13 = composer6;
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer13, 6);
                    ComposerKt.sourceInformationMarkerStart(composer13, 1913025680, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged4 = composer13.changed($portrait$delegate) | composer13.changed($dockValue);
                    objRememberedValue5 = composer13.rememberedValue();
                    if (!zChanged4) {
                    }
                    Object obj8 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda58
                        public final Object invoke() {
                            return ComposeScreensKt.MarginPage$lambda$34$2$0$2$2$0($dockValue, $dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                        }
                    };
                    composer13.updateRememberedValue(obj8);
                    objRememberedValue5 = obj8;
                    ComposerKt.sourceInformationMarkerEnd(composer13);
                    ButtonKt.OutlinedButton((Function0) objRememberedValue5, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$143398922$OLauncherMod_debug(), composer13, 805306368, 510);
                    ComposerKt.sourceInformationMarkerEnd(composer13);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer4 = $composer;
                }
                objRememberedValue3 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda44
                    public final Object invoke() {
                        return ComposeScreensKt.MarginPage$lambda$34$2$0$2$0$0($dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                    }
                };
                $composer.updateRememberedValue(objRememberedValue3);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ButtonKt.TextButton((Function0) objRememberedValue3, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m17getLambda$2089472138$OLauncherMod_debug(), composer4, 805306368, 510);
                composer5 = composer4;
                ComposerKt.sourceInformationMarkerStart(composer5, 1913021232, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged3 = composer5.changed($portrait$delegate) | composer5.changed($dockValue);
                objRememberedValue4 = composer5.rememberedValue();
                if (zChanged3) {
                    composer6 = composer5;
                    if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ButtonKt.OutlinedButton((Function0) objRememberedValue4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$1274468193$OLauncherMod_debug(), composer6, 805306368, 510);
                    Composer composer14 = composer6;
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer14, 6);
                    ComposerKt.sourceInformationMarkerStart(composer14, 1913025680, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged4 = composer14.changed($portrait$delegate) | composer14.changed($dockValue);
                    objRememberedValue5 = composer14.rememberedValue();
                    if (!zChanged4) {
                    }
                    Object obj9 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda58
                        public final Object invoke() {
                            return ComposeScreensKt.MarginPage$lambda$34$2$0$2$2$0($dockValue, $dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                        }
                    };
                    composer14.updateRememberedValue(obj9);
                    objRememberedValue5 = obj9;
                    ComposerKt.sourceInformationMarkerEnd(composer14);
                    ButtonKt.OutlinedButton((Function0) objRememberedValue5, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$143398922$OLauncherMod_debug(), composer14, 805306368, 510);
                    ComposerKt.sourceInformationMarkerEnd(composer14);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer6 = composer5;
                }
                objRememberedValue4 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda55
                    public final Object invoke() {
                        return ComposeScreensKt.MarginPage$lambda$34$2$0$2$1$0($dockValue, $dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                    }
                };
                composer5.updateRememberedValue(objRememberedValue4);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ButtonKt.OutlinedButton((Function0) objRememberedValue4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$1274468193$OLauncherMod_debug(), composer6, 805306368, 510);
                Composer composer15 = composer6;
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer15, 6);
                ComposerKt.sourceInformationMarkerStart(composer15, 1913025680, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged4 = composer15.changed($portrait$delegate) | composer15.changed($dockValue);
                objRememberedValue5 = composer15.rememberedValue();
                if (!zChanged4) {
                }
                Object obj10 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda58
                    public final Object invoke() {
                        return ComposeScreensKt.MarginPage$lambda$34$2$0$2$2$0($dockValue, $dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                    }
                };
                composer15.updateRememberedValue(obj10);
                objRememberedValue5 = obj10;
                ComposerKt.sourceInformationMarkerEnd(composer15);
                ButtonKt.OutlinedButton((Function0) objRememberedValue5, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$143398922$OLauncherMod_debug(), composer15, 805306368, 510);
                ComposerKt.sourceInformationMarkerEnd(composer15);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composer7.updateRememberedValue(Integer.valueOf(i));
            composer7.apply(Integer.valueOf(i), setCompositeKeyHash);
            Updater.set-impl(composer7, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i17 = (i2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
            int i18 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1172284825, "C355@14989L518,367@15617L31,365@15524L250,370@15791L492:ComposeScreens.kt#7v8o1v");
            Alignment.Vertical centerVertically4 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier3 = Modifier.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically4, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap6 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier($composer, modifier3);
            constructor = ComposeUiNode.Companion.getConstructor();
            int i19 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor;
                $composer.createNode(function1);
            } else {
                function1 = constructor;
                $composer.useNode();
            }
            composer = Updater.constructor-impl($composer);
            Updater.set-impl(composer, measurePolicyRowMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer, currentCompositionLocalMap6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer.getInserting()) {
            }
            composer.updateRememberedValue(Integer.valueOf(iHashCode));
            composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash6);
            Updater.set-impl(composer, modifierMaterializeModifier6, ComposeUiNode.Companion.getSetModifier());
            int i20 = (i19 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i21 = ((384 >> 6) & 112) | 6;
            RowScope rowScope4 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -2032507089, "C356@15063L264,361@15369L19,361@15390L99,361@15348L141:ComposeScreens.kt#7v8o1v");
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScope4, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap7 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default2);
            constructor2 = ComposeUiNode.Companion.getConstructor();
            int i22 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function2 = constructor2;
                $composer.createNode(function2);
            } else {
                function2 = constructor2;
                $composer.useNode();
            }
            composer2 = Updater.constructor-impl($composer);
            Updater.set-impl(composer2, measurePolicyColumnMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer2.getInserting()) {
            }
            composer2.updateRememberedValue(Integer.valueOf(iHashCode2));
            composer2.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash7);
            Updater.set-impl(composer2, modifierMaterializeModifier7, ComposeUiNode.Companion.getSetModifier());
            int i23 = (i22 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            int i110 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 389063123, "C357@15117L46,359@15276L11,358@15188L117:ComposeScreens.kt#7v8o1v");
            TextKt.Text--4IGK_g("垂直位移", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196614, 0, 131038);
            TextKt.Text--4IGK_g($dockDirection, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 0, 131058);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerStart($composer, 904275965, "CC(remember):ComposeScreens.kt#9igjgp");
            objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj11 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda11
                    public final Object invoke() {
                        return ComposeScreensKt.MarginPage$lambda$34$2$0$0$1$0($editDock$delegate);
                    }
                };
                $composer.updateRememberedValue(obj11);
                objRememberedValue = obj11;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1258033421, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda22
                public final Object invoke(Object obj12, Object obj13, Object obj14) {
                    return ComposeScreensKt.MarginPage$lambda$34$2$0$0$2($dockValue, (RowScope) obj12, (Composer) obj13, ((Integer) obj14).intValue());
                }
            }, $composer, 54), $composer, 805306374, 510);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            f = $dockValue;
            ComposerKt.sourceInformationMarkerStart($composer, -453438803, "CC(remember):ComposeScreens.kt#9igjgp");
            zChanged = $composer.changed($portrait$delegate);
            objRememberedValue2 = $composer.rememberedValue();
            if (zChanged) {
                f2 = f;
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                SliderKt.Slider(f2, (Function1) objRememberedValue2, (Modifier) null, false, RangesKt.rangeTo(-300.0f, 300.0f), 0, (Function0) null, (SliderColors) null, (MutableInteractionSource) null, $composer, 0, 492);
                Alignment.Vertical centerVertically5 = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal end3 = Arrangement.INSTANCE.getEnd();
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(end3, centerVertically5, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap8 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default3);
                constructor3 = ComposeUiNode.Companion.getConstructor();
                int i111 = ((((438 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function3 = constructor3;
                    $composer.createNode(function3);
                } else {
                    function3 = constructor3;
                    $composer.useNode();
                }
                composer3 = Updater.constructor-impl($composer);
                Updater.set-impl(composer3, measurePolicyRowMeasurePolicy5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer3, currentCompositionLocalMap8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer3.getInserting()) {
                }
                composer3.updateRememberedValue(Integer.valueOf(iHashCode3));
                composer3.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash8);
                Updater.set-impl(composer3, modifierMaterializeModifier8, ComposeUiNode.Companion.getSetModifier());
                int i112 = (i111 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope5 = RowScopeInstance.INSTANCE;
                int i113 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -825975275, "C373@16003L17,373@15982L54,374@16082L29,374@16057L69,375@16147L28,376@16221L29,376@16196L69:ComposeScreens.kt#7v8o1v");
                ComposerKt.sourceInformationMarkerStart($composer, 1913018692, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged2 = $composer.changed($portrait$delegate);
                objRememberedValue3 = $composer.rememberedValue();
                if (zChanged2) {
                    composer4 = $composer;
                    if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ButtonKt.TextButton((Function0) objRememberedValue3, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m17getLambda$2089472138$OLauncherMod_debug(), composer4, 805306368, 510);
                    composer5 = composer4;
                    ComposerKt.sourceInformationMarkerStart(composer5, 1913021232, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged3 = composer5.changed($portrait$delegate) | composer5.changed($dockValue);
                    objRememberedValue4 = composer5.rememberedValue();
                    if (zChanged3) {
                        composer6 = composer5;
                        if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ButtonKt.OutlinedButton((Function0) objRememberedValue4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$1274468193$OLauncherMod_debug(), composer6, 805306368, 510);
                        Composer composer16 = composer6;
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer16, 6);
                        ComposerKt.sourceInformationMarkerStart(composer16, 1913025680, "CC(remember):ComposeScreens.kt#9igjgp");
                        zChanged4 = composer16.changed($portrait$delegate) | composer16.changed($dockValue);
                        objRememberedValue5 = composer16.rememberedValue();
                        if (!zChanged4) {
                        }
                        Object obj12 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda58
                            public final Object invoke() {
                                return ComposeScreensKt.MarginPage$lambda$34$2$0$2$2$0($dockValue, $dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                            }
                        };
                        composer16.updateRememberedValue(obj12);
                        objRememberedValue5 = obj12;
                        ComposerKt.sourceInformationMarkerEnd(composer16);
                        ButtonKt.OutlinedButton((Function0) objRememberedValue5, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$143398922$OLauncherMod_debug(), composer16, 805306368, 510);
                        ComposerKt.sourceInformationMarkerEnd(composer16);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer6 = composer5;
                    }
                    objRememberedValue4 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda55
                        public final Object invoke() {
                            return ComposeScreensKt.MarginPage$lambda$34$2$0$2$1$0($dockValue, $dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                        }
                    };
                    composer5.updateRememberedValue(objRememberedValue4);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ButtonKt.OutlinedButton((Function0) objRememberedValue4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$1274468193$OLauncherMod_debug(), composer6, 805306368, 510);
                    Composer composer17 = composer6;
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer17, 6);
                    ComposerKt.sourceInformationMarkerStart(composer17, 1913025680, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged4 = composer17.changed($portrait$delegate) | composer17.changed($dockValue);
                    objRememberedValue5 = composer17.rememberedValue();
                    if (!zChanged4) {
                    }
                    Object obj13 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda58
                        public final Object invoke() {
                            return ComposeScreensKt.MarginPage$lambda$34$2$0$2$2$0($dockValue, $dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                        }
                    };
                    composer17.updateRememberedValue(obj13);
                    objRememberedValue5 = obj13;
                    ComposerKt.sourceInformationMarkerEnd(composer17);
                    ButtonKt.OutlinedButton((Function0) objRememberedValue5, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$143398922$OLauncherMod_debug(), composer17, 805306368, 510);
                    ComposerKt.sourceInformationMarkerEnd(composer17);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer4 = $composer;
                }
                objRememberedValue3 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda44
                    public final Object invoke() {
                        return ComposeScreensKt.MarginPage$lambda$34$2$0$2$0$0($dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                    }
                };
                $composer.updateRememberedValue(objRememberedValue3);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ButtonKt.TextButton((Function0) objRememberedValue3, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m17getLambda$2089472138$OLauncherMod_debug(), composer4, 805306368, 510);
                composer5 = composer4;
                ComposerKt.sourceInformationMarkerStart(composer5, 1913021232, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged3 = composer5.changed($portrait$delegate) | composer5.changed($dockValue);
                objRememberedValue4 = composer5.rememberedValue();
                if (zChanged3) {
                    composer6 = composer5;
                    if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ButtonKt.OutlinedButton((Function0) objRememberedValue4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$1274468193$OLauncherMod_debug(), composer6, 805306368, 510);
                    Composer composer18 = composer6;
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer18, 6);
                    ComposerKt.sourceInformationMarkerStart(composer18, 1913025680, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged4 = composer18.changed($portrait$delegate) | composer18.changed($dockValue);
                    objRememberedValue5 = composer18.rememberedValue();
                    if (!zChanged4) {
                    }
                    Object obj14 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda58
                        public final Object invoke() {
                            return ComposeScreensKt.MarginPage$lambda$34$2$0$2$2$0($dockValue, $dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                        }
                    };
                    composer18.updateRememberedValue(obj14);
                    objRememberedValue5 = obj14;
                    ComposerKt.sourceInformationMarkerEnd(composer18);
                    ButtonKt.OutlinedButton((Function0) objRememberedValue5, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$143398922$OLauncherMod_debug(), composer18, 805306368, 510);
                    ComposerKt.sourceInformationMarkerEnd(composer18);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer6 = composer5;
                }
                objRememberedValue4 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda55
                    public final Object invoke() {
                        return ComposeScreensKt.MarginPage$lambda$34$2$0$2$1$0($dockValue, $dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                    }
                };
                composer5.updateRememberedValue(objRememberedValue4);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ButtonKt.OutlinedButton((Function0) objRememberedValue4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$1274468193$OLauncherMod_debug(), composer6, 805306368, 510);
                Composer composer19 = composer6;
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer19, 6);
                ComposerKt.sourceInformationMarkerStart(composer19, 1913025680, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged4 = composer19.changed($portrait$delegate) | composer19.changed($dockValue);
                objRememberedValue5 = composer19.rememberedValue();
                if (!zChanged4) {
                }
                Object obj15 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda58
                    public final Object invoke() {
                        return ComposeScreensKt.MarginPage$lambda$34$2$0$2$2$0($dockValue, $dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                    }
                };
                composer19.updateRememberedValue(obj15);
                objRememberedValue5 = obj15;
                ComposerKt.sourceInformationMarkerEnd(composer19);
                ButtonKt.OutlinedButton((Function0) objRememberedValue5, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$143398922$OLauncherMod_debug(), composer19, 805306368, 510);
                ComposerKt.sourceInformationMarkerEnd(composer19);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                f2 = f;
            }
            Object obj16 = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda33
                public final Object invoke(Object obj17) {
                    return ComposeScreensKt.MarginPage$lambda$34$2$0$1$0($dockDraft$delegate, $portrait$delegate, $dirty$delegate, ((Float) obj17).floatValue());
                }
            };
            $composer.updateRememberedValue(obj16);
            objRememberedValue2 = obj16;
            ComposerKt.sourceInformationMarkerEnd($composer);
            SliderKt.Slider(f2, (Function1) objRememberedValue2, (Modifier) null, false, RangesKt.rangeTo(-300.0f, 300.0f), 0, (Function0) null, (SliderColors) null, (MutableInteractionSource) null, $composer, 0, 492);
            Alignment.Vertical centerVertically6 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal end4 = Arrangement.INSTANCE.getEnd();
            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(end4, centerVertically6, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap9 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default4);
            constructor3 = ComposeUiNode.Companion.getConstructor();
            int i114 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function3 = constructor3;
                $composer.createNode(function3);
            } else {
                function3 = constructor3;
                $composer.useNode();
            }
            composer3 = Updater.constructor-impl($composer);
            Updater.set-impl(composer3, measurePolicyRowMeasurePolicy6, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer3.getInserting()) {
            }
            composer3.updateRememberedValue(Integer.valueOf(iHashCode3));
            composer3.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash9);
            Updater.set-impl(composer3, modifierMaterializeModifier9, ComposeUiNode.Companion.getSetModifier());
            int i115 = (i114 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope6 = RowScopeInstance.INSTANCE;
            int i116 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -825975275, "C373@16003L17,373@15982L54,374@16082L29,374@16057L69,375@16147L28,376@16221L29,376@16196L69:ComposeScreens.kt#7v8o1v");
            ComposerKt.sourceInformationMarkerStart($composer, 1913018692, "CC(remember):ComposeScreens.kt#9igjgp");
            zChanged2 = $composer.changed($portrait$delegate);
            objRememberedValue3 = $composer.rememberedValue();
            if (zChanged2) {
                composer4 = $composer;
                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ButtonKt.TextButton((Function0) objRememberedValue3, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m17getLambda$2089472138$OLauncherMod_debug(), composer4, 805306368, 510);
                composer5 = composer4;
                ComposerKt.sourceInformationMarkerStart(composer5, 1913021232, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged3 = composer5.changed($portrait$delegate) | composer5.changed($dockValue);
                objRememberedValue4 = composer5.rememberedValue();
                if (zChanged3) {
                    composer6 = composer5;
                    if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ButtonKt.OutlinedButton((Function0) objRememberedValue4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$1274468193$OLauncherMod_debug(), composer6, 805306368, 510);
                    Composer composer110 = composer6;
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer110, 6);
                    ComposerKt.sourceInformationMarkerStart(composer110, 1913025680, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChanged4 = composer110.changed($portrait$delegate) | composer110.changed($dockValue);
                    objRememberedValue5 = composer110.rememberedValue();
                    if (!zChanged4) {
                    }
                    Object obj17 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda58
                        public final Object invoke() {
                            return ComposeScreensKt.MarginPage$lambda$34$2$0$2$2$0($dockValue, $dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                        }
                    };
                    composer110.updateRememberedValue(obj17);
                    objRememberedValue5 = obj17;
                    ComposerKt.sourceInformationMarkerEnd(composer110);
                    ButtonKt.OutlinedButton((Function0) objRememberedValue5, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$143398922$OLauncherMod_debug(), composer110, 805306368, 510);
                    ComposerKt.sourceInformationMarkerEnd(composer110);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer6 = composer5;
                }
                objRememberedValue4 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda55
                    public final Object invoke() {
                        return ComposeScreensKt.MarginPage$lambda$34$2$0$2$1$0($dockValue, $dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                    }
                };
                composer5.updateRememberedValue(objRememberedValue4);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ButtonKt.OutlinedButton((Function0) objRememberedValue4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$1274468193$OLauncherMod_debug(), composer6, 805306368, 510);
                Composer composer111 = composer6;
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer111, 6);
                ComposerKt.sourceInformationMarkerStart(composer111, 1913025680, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged4 = composer111.changed($portrait$delegate) | composer111.changed($dockValue);
                objRememberedValue5 = composer111.rememberedValue();
                if (!zChanged4) {
                }
                Object obj18 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda58
                    public final Object invoke() {
                        return ComposeScreensKt.MarginPage$lambda$34$2$0$2$2$0($dockValue, $dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                    }
                };
                composer111.updateRememberedValue(obj18);
                objRememberedValue5 = obj18;
                ComposerKt.sourceInformationMarkerEnd(composer111);
                ButtonKt.OutlinedButton((Function0) objRememberedValue5, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$143398922$OLauncherMod_debug(), composer111, 805306368, 510);
                ComposerKt.sourceInformationMarkerEnd(composer111);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer4 = $composer;
            }
            objRememberedValue3 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda44
                public final Object invoke() {
                    return ComposeScreensKt.MarginPage$lambda$34$2$0$2$0$0($dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                }
            };
            $composer.updateRememberedValue(objRememberedValue3);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ButtonKt.TextButton((Function0) objRememberedValue3, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m17getLambda$2089472138$OLauncherMod_debug(), composer4, 805306368, 510);
            composer5 = composer4;
            ComposerKt.sourceInformationMarkerStart(composer5, 1913021232, "CC(remember):ComposeScreens.kt#9igjgp");
            zChanged3 = composer5.changed($portrait$delegate) | composer5.changed($dockValue);
            objRememberedValue4 = composer5.rememberedValue();
            if (zChanged3) {
                composer6 = composer5;
                if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ButtonKt.OutlinedButton((Function0) objRememberedValue4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$1274468193$OLauncherMod_debug(), composer6, 805306368, 510);
                Composer composer112 = composer6;
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer112, 6);
                ComposerKt.sourceInformationMarkerStart(composer112, 1913025680, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged4 = composer112.changed($portrait$delegate) | composer112.changed($dockValue);
                objRememberedValue5 = composer112.rememberedValue();
                if (!zChanged4) {
                }
                Object obj19 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda58
                    public final Object invoke() {
                        return ComposeScreensKt.MarginPage$lambda$34$2$0$2$2$0($dockValue, $dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                    }
                };
                composer112.updateRememberedValue(obj19);
                objRememberedValue5 = obj19;
                ComposerKt.sourceInformationMarkerEnd(composer112);
                ButtonKt.OutlinedButton((Function0) objRememberedValue5, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$143398922$OLauncherMod_debug(), composer112, 805306368, 510);
                ComposerKt.sourceInformationMarkerEnd(composer112);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer6 = composer5;
            }
            objRememberedValue4 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda55
                public final Object invoke() {
                    return ComposeScreensKt.MarginPage$lambda$34$2$0$2$1$0($dockValue, $dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                }
            };
            composer5.updateRememberedValue(objRememberedValue4);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ButtonKt.OutlinedButton((Function0) objRememberedValue4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$1274468193$OLauncherMod_debug(), composer6, 805306368, 510);
            Composer composer113 = composer6;
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer113, 6);
            ComposerKt.sourceInformationMarkerStart(composer113, 1913025680, "CC(remember):ComposeScreens.kt#9igjgp");
            zChanged4 = composer113.changed($portrait$delegate) | composer113.changed($dockValue);
            objRememberedValue5 = composer113.rememberedValue();
            if (!zChanged4) {
            }
            Object obj110 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda58
                public final Object invoke() {
                    return ComposeScreensKt.MarginPage$lambda$34$2$0$2$2$0($dockValue, $dockDraft$delegate, $portrait$delegate, $dirty$delegate);
                }
            };
            composer113.updateRememberedValue(obj110);
            objRememberedValue5 = obj110;
            ComposerKt.sourceInformationMarkerEnd(composer113);
            ButtonKt.OutlinedButton((Function0) objRememberedValue5, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$143398922$OLauncherMod_debug(), composer113, 805306368, 510);
            ComposerKt.sourceInformationMarkerEnd(composer113);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$34$2$0$0$1$0(MutableState $editDock$delegate) {
        MarginPage$lambda$32($editDock$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$34$2$0$0$2(int $dockValue, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C362@15416L51:ComposeScreens.kt#7v8o1v");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1258033421, $changed, -1, "com.yu4032.olaunchermod.MarginPage.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ComposeScreens.kt:362)");
            }
            TextKt.Text--4IGK_g($dockValue + " dp", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196608, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$34$2$0$1$0(MutableState $dockDraft$delegate, MutableState $portrait$delegate, MutableState $dirty$delegate, float it) {
        MarginPage$updateDock($dockDraft$delegate, $portrait$delegate, $dirty$delegate, MathKt.roundToInt(it));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$34$2$0$2$0$0(MutableState $dockDraft$delegate, MutableState $portrait$delegate, MutableState $dirty$delegate) {
        MarginPage$updateDock($dockDraft$delegate, $portrait$delegate, $dirty$delegate, 0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$34$2$0$2$1$0(int $dockValue, MutableState $dockDraft$delegate, MutableState $portrait$delegate, MutableState $dirty$delegate) {
        MarginPage$updateDock($dockDraft$delegate, $portrait$delegate, $dirty$delegate, $dockValue - 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$34$2$0$2$2$0(int $dockValue, MutableState $dockDraft$delegate, MutableState $portrait$delegate, MutableState $dirty$delegate) {
        MarginPage$updateDock($dockDraft$delegate, $portrait$delegate, $dirty$delegate, $dockValue + 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x0194  */
    /* JADX WARN: Code duplicated, block: B:31:0x019f  */
    /* JADX WARN: Code duplicated, block: B:32:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:36:0x0205  */
    /* JADX WARN: Code duplicated, block: B:37:0x0215  */
    /* JADX WARN: Code duplicated, block: B:40:0x0267  */
    /* JADX WARN: Code duplicated, block: B:45:0x0276  */
    /* JADX WARN: Code duplicated, block: B:48:0x0291  */
    /* JADX WARN: Code duplicated, block: B:52:0x029b  */
    /* JADX WARN: Code duplicated, block: B:55:0x031e  */
    public static final Unit MarginPage$lambda$34$3(final CoroutineScope $scope, final MutableState $portrait$delegate, final MutableState $draft$delegate, final MutableState $dockDraft$delegate, final MutableState $dirty$delegate, final MutableState $loaded$delegate, final MutableState $saving$delegate, final MutableState $initialLegacyAsymmetric$delegate, final MutableState $showLegacyConfirm$delegate, final MutableState $status$delegate, ColumnScope $this$SettingsSurface, Composer $composer, int $changed) {
        Function0 function0;
        Composer composer;
        Composer composer2;
        boolean zChanged;
        Object objRememberedValue;
        Composer composer3;
        Composer composer4;
        Object objRememberedValue2;
        boolean z;
        boolean zChangedInstance;
        Object objRememberedValue3;
        Intrinsics.checkNotNullParameter($this$SettingsSurface, "$this$SettingsSurface");
        ComposerKt.sourceInformation($composer, "C381@16384L680,398@17217L178,403@17410L74,395@17077L407,407@17566L11,406@17497L98:ComposeScreens.kt#7v8o1v");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-187879931, $changed, -1, "com.yu4032.olaunchermod.MarginPage.<anonymous>.<anonymous> (ComposeScreens.kt:381)");
            }
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier = Modifier.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontal, Alignment.Companion.getTop(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer composer5 = Updater.constructor-impl($composer);
            Updater.set-impl(composer5, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer5, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer5.getInserting()) {
                composer = $composer;
            } else {
                composer = $composer;
                if (!Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(iHashCode))) {
                }
                Updater.set-impl(composer5, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i2 = (i >> 6) & 14;
                composer2 = composer;
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i3 = ((48 >> 6) & 112) | 6;
                RowScope rowScope = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -2009860686, "C383@16535L198,382@16458L295,389@16847L183,388@16770L280:ComposeScreens.kt#7v8o1v");
                Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composer2, 766451847, "CC(remember):ComposeScreens.kt#9igjgp");
                zChanged = composer2.changed($portrait$delegate);
                objRememberedValue = composer2.rememberedValue();
                if (!zChanged) {
                    composer3 = composer2;
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ButtonKt.OutlinedButton((Function0) objRememberedValue, modifierWeight$default, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m7getLambda$1057420945$OLauncherMod_debug(), composer3, 805306368, 508);
                    composer4 = composer3;
                    Modifier modifierWeight$default2 = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart(composer4, 766461816, "CC(remember):ComposeScreens.kt#9igjgp");
                    objRememberedValue2 = composer4.rememberedValue();
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda13
                            public final Object invoke() {
                                return ComposeScreensKt.MarginPage$lambda$34$3$0$1$0($draft$delegate, $dockDraft$delegate, $dirty$delegate);
                            }
                        };
                        composer4.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ButtonKt.OutlinedButton((Function0) objRememberedValue2, modifierWeight$default2, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m22getLambda$667413800$OLauncherMod_debug(), composer4, 805306374, 508);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    if (MarginPage$lambda$10($loaded$delegate) || !MarginPage$lambda$13($dirty$delegate) || MarginPage$lambda$19($saving$delegate)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    ComposerKt.sourceInformationMarkerStart($composer, -163959977, "CC(remember):ComposeScreens.kt#9igjgp");
                    zChangedInstance = $composer.changedInstance($scope);
                    objRememberedValue3 = $composer.rememberedValue();
                    if (!zChangedInstance || objRememberedValue3 == Composer.Companion.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda14
                            public final Object invoke() {
                                return ComposeScreensKt.MarginPage$lambda$34$3$1$0($initialLegacyAsymmetric$delegate, $draft$delegate, $showLegacyConfirm$delegate, $scope, $loaded$delegate, $saving$delegate, $dockDraft$delegate, $status$delegate, $dirty$delegate);
                            }
                        };
                        $composer.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ButtonKt.Button((Function0) objRememberedValue3, modifierFillMaxWidth$default, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1254902805, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda15
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return ComposeScreensKt.MarginPage$lambda$34$3$2($saving$delegate, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, $composer, 54), $composer, 805306416, 504);
                    TextKt.Text--4IGK_g(MarginPage$lambda$16($status$delegate), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 0, 131058);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3 = composer2;
                }
                objRememberedValue = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda12
                    public final Object invoke() {
                        return ComposeScreensKt.MarginPage$lambda$34$3$0$0$0($draft$delegate, $portrait$delegate, $dockDraft$delegate, $dirty$delegate);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ButtonKt.OutlinedButton((Function0) objRememberedValue, modifierWeight$default, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m7getLambda$1057420945$OLauncherMod_debug(), composer3, 805306368, 508);
                composer4 = composer3;
                Modifier modifierWeight$default3 = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composer4, 766461816, "CC(remember):ComposeScreens.kt#9igjgp");
                objRememberedValue2 = composer4.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda13
                        public final Object invoke() {
                            return ComposeScreensKt.MarginPage$lambda$34$3$0$1$0($draft$delegate, $dockDraft$delegate, $dirty$delegate);
                        }
                    };
                    composer4.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ButtonKt.OutlinedButton((Function0) objRememberedValue2, modifierWeight$default3, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m22getLambda$667413800$OLauncherMod_debug(), composer4, 805306374, 508);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                if (MarginPage$lambda$10($loaded$delegate)) {
                    z = false;
                } else {
                    z = false;
                }
                ComposerKt.sourceInformationMarkerStart($composer, -163959977, "CC(remember):ComposeScreens.kt#9igjgp");
                zChangedInstance = $composer.changedInstance($scope);
                objRememberedValue3 = $composer.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue3 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda14
                        public final Object invoke() {
                            return ComposeScreensKt.MarginPage$lambda$34$3$1$0($initialLegacyAsymmetric$delegate, $draft$delegate, $showLegacyConfirm$delegate, $scope, $loaded$delegate, $saving$delegate, $dockDraft$delegate, $status$delegate, $dirty$delegate);
                        }
                    };
                    $composer.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda14
                        public final Object invoke() {
                            return ComposeScreensKt.MarginPage$lambda$34$3$1$0($initialLegacyAsymmetric$delegate, $draft$delegate, $showLegacyConfirm$delegate, $scope, $loaded$delegate, $saving$delegate, $dockDraft$delegate, $status$delegate, $dirty$delegate);
                        }
                    };
                    $composer.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ButtonKt.Button((Function0) objRememberedValue3, modifierFillMaxWidth$default2, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1254902805, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda15
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ComposeScreensKt.MarginPage$lambda$34$3$2($saving$delegate, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, $composer, 54), $composer, 805306416, 504);
                TextKt.Text--4IGK_g(MarginPage$lambda$16($status$delegate), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 0, 131058);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composer5.updateRememberedValue(Integer.valueOf(iHashCode));
            composer5.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            Updater.set-impl(composer5, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i4 = (i >> 6) & 14;
            composer2 = composer;
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i5 = ((48 >> 6) & 112) | 6;
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -2009860686, "C383@16535L198,382@16458L295,389@16847L183,388@16770L280:ComposeScreens.kt#7v8o1v");
            Modifier modifierWeight$default4 = RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart(composer2, 766451847, "CC(remember):ComposeScreens.kt#9igjgp");
            zChanged = composer2.changed($portrait$delegate);
            objRememberedValue = composer2.rememberedValue();
            if (!zChanged) {
                composer3 = composer2;
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ButtonKt.OutlinedButton((Function0) objRememberedValue, modifierWeight$default4, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m7getLambda$1057420945$OLauncherMod_debug(), composer3, 805306368, 508);
                composer4 = composer3;
                Modifier modifierWeight$default5 = RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composer4, 766461816, "CC(remember):ComposeScreens.kt#9igjgp");
                objRememberedValue2 = composer4.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda13
                        public final Object invoke() {
                            return ComposeScreensKt.MarginPage$lambda$34$3$0$1$0($draft$delegate, $dockDraft$delegate, $dirty$delegate);
                        }
                    };
                    composer4.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ButtonKt.OutlinedButton((Function0) objRememberedValue2, modifierWeight$default5, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m22getLambda$667413800$OLauncherMod_debug(), composer4, 805306374, 508);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                if (MarginPage$lambda$10($loaded$delegate)) {
                    z = false;
                } else {
                    z = false;
                }
                ComposerKt.sourceInformationMarkerStart($composer, -163959977, "CC(remember):ComposeScreens.kt#9igjgp");
                zChangedInstance = $composer.changedInstance($scope);
                objRememberedValue3 = $composer.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue3 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda14
                        public final Object invoke() {
                            return ComposeScreensKt.MarginPage$lambda$34$3$1$0($initialLegacyAsymmetric$delegate, $draft$delegate, $showLegacyConfirm$delegate, $scope, $loaded$delegate, $saving$delegate, $dockDraft$delegate, $status$delegate, $dirty$delegate);
                        }
                    };
                    $composer.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda14
                        public final Object invoke() {
                            return ComposeScreensKt.MarginPage$lambda$34$3$1$0($initialLegacyAsymmetric$delegate, $draft$delegate, $showLegacyConfirm$delegate, $scope, $loaded$delegate, $saving$delegate, $dockDraft$delegate, $status$delegate, $dirty$delegate);
                        }
                    };
                    $composer.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ButtonKt.Button((Function0) objRememberedValue3, modifierFillMaxWidth$default3, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1254902805, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda15
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ComposeScreensKt.MarginPage$lambda$34$3$2($saving$delegate, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, $composer, 54), $composer, 805306416, 504);
                TextKt.Text--4IGK_g(MarginPage$lambda$16($status$delegate), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 0, 131058);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer3 = composer2;
            }
            objRememberedValue = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda12
                public final Object invoke() {
                    return ComposeScreensKt.MarginPage$lambda$34$3$0$0$0($draft$delegate, $portrait$delegate, $dockDraft$delegate, $dirty$delegate);
                }
            };
            composer2.updateRememberedValue(objRememberedValue);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ButtonKt.OutlinedButton((Function0) objRememberedValue, modifierWeight$default4, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m7getLambda$1057420945$OLauncherMod_debug(), composer3, 805306368, 508);
            composer4 = composer3;
            Modifier modifierWeight$default6 = RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart(composer4, 766461816, "CC(remember):ComposeScreens.kt#9igjgp");
            objRememberedValue2 = composer4.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda13
                    public final Object invoke() {
                        return ComposeScreensKt.MarginPage$lambda$34$3$0$1$0($draft$delegate, $dockDraft$delegate, $dirty$delegate);
                    }
                };
                composer4.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ButtonKt.OutlinedButton((Function0) objRememberedValue2, modifierWeight$default6, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m22getLambda$667413800$OLauncherMod_debug(), composer4, 805306374, 508);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            if (MarginPage$lambda$10($loaded$delegate)) {
                z = false;
            } else {
                z = false;
            }
            ComposerKt.sourceInformationMarkerStart($composer, -163959977, "CC(remember):ComposeScreens.kt#9igjgp");
            zChangedInstance = $composer.changedInstance($scope);
            objRememberedValue3 = $composer.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue3 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda14
                    public final Object invoke() {
                        return ComposeScreensKt.MarginPage$lambda$34$3$1$0($initialLegacyAsymmetric$delegate, $draft$delegate, $showLegacyConfirm$delegate, $scope, $loaded$delegate, $saving$delegate, $dockDraft$delegate, $status$delegate, $dirty$delegate);
                    }
                };
                $composer.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda14
                    public final Object invoke() {
                        return ComposeScreensKt.MarginPage$lambda$34$3$1$0($initialLegacyAsymmetric$delegate, $draft$delegate, $showLegacyConfirm$delegate, $scope, $loaded$delegate, $saving$delegate, $dockDraft$delegate, $status$delegate, $dirty$delegate);
                    }
                };
                $composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.Button((Function0) objRememberedValue3, modifierFillMaxWidth$default4, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1254902805, true, new Function3() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda15
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ComposeScreensKt.MarginPage$lambda$34$3$2($saving$delegate, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 805306416, 504);
            TextKt.Text--4IGK_g(MarginPage$lambda$16($status$delegate), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 0, 131058);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$34$3$0$0$0(MutableState $draft$delegate, MutableState $portrait$delegate, MutableState $dockDraft$delegate, MutableState $dirty$delegate) {
        $draft$delegate.setValue(MarginPage$lambda$1($draft$delegate).resetOrientation(MarginPage$lambda$7($portrait$delegate)));
        $dockDraft$delegate.setValue(MarginPage$lambda$4($dockDraft$delegate).resetOrientation(MarginPage$lambda$7($portrait$delegate)));
        MarginPage$lambda$14($dirty$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$34$3$0$1$0(MutableState $draft$delegate, MutableState $dockDraft$delegate, MutableState $dirty$delegate) {
        $draft$delegate.setValue(WorkspaceMarginConfig.DEFAULT);
        $dockDraft$delegate.setValue(DockOffsetConfig.DEFAULT);
        MarginPage$lambda$14($dirty$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$34$3$1$0(MutableState $initialLegacyAsymmetric$delegate, MutableState $draft$delegate, MutableState $showLegacyConfirm$delegate, CoroutineScope $scope, MutableState $loaded$delegate, MutableState $saving$delegate, MutableState $dockDraft$delegate, MutableState $status$delegate, MutableState $dirty$delegate) {
        if (MarginPage$lambda$22($initialLegacyAsymmetric$delegate) && !MarginPage$lambda$1($draft$delegate).isLegacy()) {
            MarginPage$lambda$26($showLegacyConfirm$delegate, true);
        } else {
            MarginPage$applyNow($scope, $loaded$delegate, $saving$delegate, $draft$delegate, $dockDraft$delegate, $status$delegate, $dirty$delegate, $initialLegacyAsymmetric$delegate);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$34$3$2(MutableState $saving$delegate, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C404@17428L42:ComposeScreens.kt#7v8o1v");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1254902805, $changed, -1, "com.yu4032.olaunchermod.MarginPage.<anonymous>.<anonymous>.<anonymous> (ComposeScreens.kt:404)");
            }
            TextKt.Text--4IGK_g(MarginPage$lambda$19($saving$delegate) ? "正在保存…" : "应用位置并重启桌面", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final String MarginPage$lambda$36(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$38$0(MutableIntState $editAxis$delegate) {
        $editAxis$delegate.setIntValue(-1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$41(List $labels, int $selected, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C420@17985L22:ComposeScreens.kt#7v8o1v");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(577817170, $changed, -1, "com.yu4032.olaunchermod.MarginPage.<anonymous> (ComposeScreens.kt:420)");
            }
            TextKt.Text--4IGK_g((String) $labels.get($selected), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$42(final MutableState $valueText$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C423@18122L18,422@18048L294:ComposeScreens.kt#7v8o1v");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(58524883, $changed, -1, "com.yu4032.olaunchermod.MarginPage.<anonymous> (ComposeScreens.kt:422)");
            }
            String strMarginPage$lambda$36 = MarginPage$lambda$36($valueText$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, 407840677, "CC(remember):ComposeScreens.kt#9igjgp");
            boolean zChanged = $composer.changed($valueText$delegate);
            Object objRememberedValue = $composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda59
                    public final Object invoke(Object obj2) {
                        return ComposeScreensKt.MarginPage$lambda$42$0$0($valueText$delegate, (String) obj2);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            OutlinedTextFieldKt.OutlinedTextField(strMarginPage$lambda$36, (Function1) objRememberedValue, (Modifier) null, false, false, (TextStyle) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$857448813$OLauncherMod_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getText-PjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1572864, 12779520, 0, 8224700);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$42$0$0(MutableState $valueText$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $valueText$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    public static final Unit MarginPage$lambda$39(final Integer $parsed, final MutableState $portrait$delegate, final int $selected, final MutableState $draft$delegate, final MutableState $dirty$delegate, final MutableIntState $editAxis$delegate, Composer $composer, int $changed) {
        boolean z;
        ComposerKt.sourceInformation($composer, "C432@18515L112,430@18404L256:ComposeScreens.kt#7v8o1v");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1639980978, $changed, -1, "com.yu4032.olaunchermod.MarginPage.<anonymous> (ComposeScreens.kt:430)");
            }
            if ($parsed == null) {
                z = false;
            } else {
                int iIntValue = $parsed.intValue();
                if (-600 <= iIntValue && iIntValue < 601) {
                    z = true;
                } else {
                    z = false;
                }
            }
            ComposerKt.sourceInformationMarkerStart($composer, 231282014, "CC(remember):ComposeScreens.kt#9igjgp");
            boolean zChanged = $composer.changed($portrait$delegate) | $composer.changed($selected) | $composer.changed($parsed);
            Object objRememberedValue = $composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda51
                    public final Object invoke() {
                        return ComposeScreensKt.MarginPage$lambda$39$0$0($selected, $parsed, $draft$delegate, $portrait$delegate, $dirty$delegate, $editAxis$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$1031308363$OLauncherMod_debug(), $composer, 805306368, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$39$0$0(int $selected, Integer $parsed, MutableState $draft$delegate, MutableState $portrait$delegate, MutableState $dirty$delegate, MutableIntState $editAxis$delegate) {
        Intrinsics.checkNotNull($parsed);
        MarginPage$update($draft$delegate, $portrait$delegate, $dirty$delegate, $selected, $parsed.intValue());
        $editAxis$delegate.setIntValue(-1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$40(final MutableIntState $editAxis$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C439@18743L17,439@18722L54:ComposeScreens.kt#7v8o1v");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1616401744, $changed, -1, "com.yu4032.olaunchermod.MarginPage.<anonymous> (ComposeScreens.kt:439)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, -1416083903, "CC(remember):ComposeScreens.kt#9igjgp");
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda5
                    public final Object invoke() {
                        return ComposeScreensKt.MarginPage$lambda$40$0$0($editAxis$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m23getLambda$7276211$OLauncherMod_debug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$40$0$0(MutableIntState $editAxis$delegate) {
        $editAxis$delegate.setIntValue(-1);
        return Unit.INSTANCE;
    }

    private static final String MarginPage$lambda$44(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$46$0(MutableState $editDock$delegate) {
        MarginPage$lambda$32($editDock$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$49(final MutableState $valueText$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C453@19220L18,452@19146L305:ComposeScreens.kt#7v8o1v");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1759927740, $changed, -1, "com.yu4032.olaunchermod.MarginPage.<anonymous> (ComposeScreens.kt:452)");
            }
            String strMarginPage$lambda$44 = MarginPage$lambda$44($valueText$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, -926553522, "CC(remember):ComposeScreens.kt#9igjgp");
            boolean zChanged = $composer.changed($valueText$delegate);
            Object objRememberedValue = $composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function1() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda48
                    public final Object invoke(Object obj2) {
                        return ComposeScreensKt.MarginPage$lambda$49$0$0($valueText$delegate, (String) obj2);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            OutlinedTextFieldKt.OutlinedTextField(strMarginPage$lambda$44, (Function1) objRememberedValue, (Modifier) null, false, false, (TextStyle) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$726678486$OLauncherMod_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getText-PjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1572864, 12779520, 0, 8224700);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$49$0$0(MutableState $valueText$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $valueText$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    public static final Unit MarginPage$lambda$47(final Integer $parsed, final MutableState $portrait$delegate, final MutableState $dockDraft$delegate, final MutableState $dirty$delegate, final MutableState $editDock$delegate, Composer $composer, int $changed) {
        boolean z;
        ComposerKt.sourceInformation($composer, "C462@19668L109,460@19513L297:ComposeScreens.kt#7v8o1v");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1583367799, $changed, -1, "com.yu4032.olaunchermod.MarginPage.<anonymous> (ComposeScreens.kt:460)");
            }
            if ($parsed != null) {
                int iIntValue = $parsed.intValue();
                z = -300 <= iIntValue && iIntValue < 301;
            }
            ComposerKt.sourceInformationMarkerStart($composer, 1198037700, "CC(remember):ComposeScreens.kt#9igjgp");
            boolean zChanged = $composer.changed($portrait$delegate) | $composer.changed($parsed);
            Object objRememberedValue = $composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda32
                    public final Object invoke() {
                        return ComposeScreensKt.MarginPage$lambda$47$0$0($parsed, $dockDraft$delegate, $portrait$delegate, $dirty$delegate, $editDock$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$301981492$OLauncherMod_debug(), $composer, 805306368, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$47$0$0(Integer $parsed, MutableState $dockDraft$delegate, MutableState $portrait$delegate, MutableState $dirty$delegate, MutableState $editDock$delegate) {
        Intrinsics.checkNotNull($parsed);
        MarginPage$updateDock($dockDraft$delegate, $portrait$delegate, $dirty$delegate, $parsed.intValue());
        MarginPage$lambda$32($editDock$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$48(final MutableState $editDock$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C469@19893L20,469@19872L57:ComposeScreens.kt#7v8o1v");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-63995143, $changed, -1, "com.yu4032.olaunchermod.MarginPage.<anonymous> (ComposeScreens.kt:469)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, -1369789011, "CC(remember):ComposeScreens.kt#9igjgp");
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda50
                    public final Object invoke() {
                        return ComposeScreensKt.MarginPage$lambda$48$0$0($editDock$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m9getLambda$1345381450$OLauncherMod_debug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$48$0$0(MutableState $editDock$delegate) {
        MarginPage$lambda$32($editDock$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$50$0(MutableState $showLegacyConfirm$delegate) {
        MarginPage$lambda$26($showLegacyConfirm$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$51(final CoroutineScope $scope, final MutableState $showLegacyConfirm$delegate, final MutableState $loaded$delegate, final MutableState $saving$delegate, final MutableState $draft$delegate, final MutableState $dockDraft$delegate, final MutableState $status$delegate, final MutableState $dirty$delegate, final MutableState $initialLegacyAsymmetric$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C480@20284L96,480@20263L135:ComposeScreens.kt#7v8o1v");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1928220522, $changed, -1, "com.yu4032.olaunchermod.MarginPage.<anonymous> (ComposeScreens.kt:480)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, -1889015722, "CC(remember):ComposeScreens.kt#9igjgp");
            boolean zChangedInstance = $composer.changedInstance($scope);
            Object objRememberedValue = $composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda10
                    public final Object invoke() {
                        return ComposeScreensKt.MarginPage$lambda$51$0$0($showLegacyConfirm$delegate, $scope, $loaded$delegate, $saving$delegate, $draft$delegate, $dockDraft$delegate, $status$delegate, $dirty$delegate, $initialLegacyAsymmetric$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.getLambda$1085360467$OLauncherMod_debug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$51$0$0(MutableState $showLegacyConfirm$delegate, CoroutineScope $scope, MutableState $loaded$delegate, MutableState $saving$delegate, MutableState $draft$delegate, MutableState $dockDraft$delegate, MutableState $status$delegate, MutableState $dirty$delegate, MutableState $initialLegacyAsymmetric$delegate) {
        MarginPage$lambda$26($showLegacyConfirm$delegate, false);
        MarginPage$applyNow($scope, $loaded$delegate, $saving$delegate, $draft$delegate, $dockDraft$delegate, $status$delegate, $dirty$delegate, $initialLegacyAsymmetric$delegate);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$52(final MutableState $showLegacyConfirm$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C486@20481L29,486@20460L66:ComposeScreens.kt#7v8o1v");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(719383832, $changed, -1, "com.yu4032.olaunchermod.MarginPage.<anonymous> (ComposeScreens.kt:486)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, -161870827, "CC(remember):ComposeScreens.kt#9igjgp");
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.yu4032.olaunchermod.ComposeScreensKt$$ExternalSyntheticLambda47
                    public final Object invoke() {
                        return ComposeScreensKt.MarginPage$lambda$52$0$0($showLegacyConfirm$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ComposeScreensKt.INSTANCE.m21getLambda$562002475$OLauncherMod_debug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarginPage$lambda$52$0$0(MutableState $showLegacyConfirm$delegate) {
        MarginPage$lambda$26($showLegacyConfirm$delegate, false);
        return Unit.INSTANCE;
    }
}
