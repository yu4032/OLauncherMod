package com.yu4032.olaunchermod;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.RadioButtonColors;
import androidx.compose.material3.RadioButtonKt;
import androidx.compose.material3.SwitchColors;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: IndicatorActivityPicker.kt */
/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0002\u001a?\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u000bH\u0003¢\u0006\u0002\u0010\f\u001a\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002¨\u0006\u0010²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\u0012\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u008a\u008e\u0002"}, d2 = {"IndicatorActivityControls", "", "(Landroidx/compose/runtime/Composer;I)V", "ActivityPicker", "pm", "Landroid/content/pm/PackageManager;", "selected", "", "onDismiss", "Lkotlin/Function0;", "onSelect", "Lkotlin/Function1;", "(Landroid/content/pm/PackageManager;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "installedActivities", "", "Lcom/yu4032/olaunchermod/ActivityChoice;", "OLauncherMod_debug", "enabled", "", "component", "loaded", "saving", "picking", "message", "selectedLabel", "query", "choices"}, k = 2, mv = {2, 2, RootBridge.$stable}, xi = 48)
public final class IndicatorActivityPickerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActivityPicker$lambda$10(PackageManager packageManager, String str, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        ActivityPicker(packageManager, str, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IndicatorActivityControls$lambda$30(int i, Composer composer, int i2) {
        IndicatorActivityControls(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:104:0x0502  */
    /* JADX WARN: Code duplicated, block: B:105:0x0505  */
    /* JADX WARN: Code duplicated, block: B:108:0x050b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0522  */
    /* JADX WARN: Code duplicated, block: B:111:0x0525  */
    /* JADX WARN: Code duplicated, block: B:113:0x0528  */
    /* JADX WARN: Code duplicated, block: B:114:0x057e  */
    /* JADX WARN: Code duplicated, block: B:116:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:129:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:136:0x0635  */
    /* JADX WARN: Code duplicated, block: B:140:0x068f  */
    /* JADX WARN: Code duplicated, block: B:142:0x0693  */
    /* JADX WARN: Code duplicated, block: B:143:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:146:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:152:0x071a  */
    /* JADX WARN: Code duplicated, block: B:159:0x0750  */
    /* JADX WARN: Code duplicated, block: B:161:0x076a  */
    /* JADX WARN: Code duplicated, block: B:164:0x077a  */
    /* JADX WARN: Code duplicated, block: B:80:0x040a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0481  */
    public static final void IndicatorActivityControls(Composer $composer, final int $changed) {
        MutableState message$delegate;
        IndicatorActivityPickerKt$IndicatorActivityControls$1$1 indicatorActivityPickerKt$IndicatorActivityControls$1$1;
        Function0 function0;
        Composer composer;
        boolean z;
        boolean zChanged;
        Object objRememberedValue;
        boolean z2;
        boolean zChanged2;
        Object objRememberedValue2;
        boolean z3;
        int i;
        boolean z4;
        boolean zChanged3;
        Composer composer2;
        Object objRememberedValue3;
        final MutableState enabled$delegate;
        boolean z5;
        String str;
        boolean zChanged4;
        Composer composer3;
        Object objRememberedValue4;
        boolean zChanged5;
        Composer composer4;
        Object objRememberedValue5;
        boolean z6;
        Composer $composer2 = $composer.startRestartGroup(-1128245979);
        ComposerKt.sourceInformation($composer2, "C(IndicatorActivityControls)45@1899L7,46@1938L24,47@1999L25,47@1982L42,48@2063L22,48@2046L39,49@2121L25,49@2104L42,50@2165L34,51@2236L25,51@2219L42,52@2281L31,53@2338L42,55@2407L312,55@2386L333,66@2750L455,66@2724L481,80@3211L214,87@3545L18,88@3570L57,84@3430L197,97@4011L324,106@4342L44,94@3864L522:IndicatorActivityPicker.kt#7v8o1v");
        if ($composer2.shouldExecute($changed != 0, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1128245979, $changed, -1, "com.yu4032.olaunchermod.IndicatorActivityControls (IndicatorActivityPicker.kt:44)");
            }
            CompositionLocal localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            PackageManager pm = ((Context) objConsume).getPackageManager();
            ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer2, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue6 = $composer2.rememberedValue();
            if (objRememberedValue6 == Composer.Companion.getEmpty()) {
                Object objCreateCompositionCoroutineScope = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(objCreateCompositionCoroutineScope);
                objRememberedValue6 = objCreateCompositionCoroutineScope;
            }
            final CoroutineScope scope = (CoroutineScope) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart($composer2, -1912622082, "CC(remember):IndicatorActivityPicker.kt#9igjgp");
            Object objRememberedValue7 = $composer2.rememberedValue();
            if (objRememberedValue7 == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return IndicatorActivityPickerKt.IndicatorActivityControls$lambda$0$0();
                    }
                };
                $composer2.updateRememberedValue(obj);
                objRememberedValue7 = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final MutableState enabled$delegate2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue7, $composer2, 48);
            Object[] objArr2 = new Object[0];
            ComposerKt.sourceInformationMarkerStart($composer2, -1912620037, "CC(remember):IndicatorActivityPicker.kt#9igjgp");
            Object objRememberedValue8 = $composer2.rememberedValue();
            if (objRememberedValue8 == Composer.Companion.getEmpty()) {
                Object obj2 = new Function0() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda12
                    public final Object invoke() {
                        return IndicatorActivityPickerKt.IndicatorActivityControls$lambda$3$0();
                    }
                };
                $composer2.updateRememberedValue(obj2);
                objRememberedValue8 = obj2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final MutableState component$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) objRememberedValue8, $composer2, 48);
            Object[] objArr3 = new Object[0];
            ComposerKt.sourceInformationMarkerStart($composer2, -1912618178, "CC(remember):IndicatorActivityPicker.kt#9igjgp");
            Object objRememberedValue9 = $composer2.rememberedValue();
            if (objRememberedValue9 == Composer.Companion.getEmpty()) {
                Object obj3 = new Function0() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda13
                    public final Object invoke() {
                        return IndicatorActivityPickerKt.IndicatorActivityControls$lambda$6$0();
                    }
                };
                $composer2.updateRememberedValue(obj3);
                objRememberedValue9 = obj3;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            MutableState loaded$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr3, (Function0) objRememberedValue9, $composer2, 48);
            ComposerKt.sourceInformationMarkerStart($composer2, -1912616761, "CC(remember):IndicatorActivityPicker.kt#9igjgp");
            Object objRememberedValue10 = $composer2.rememberedValue();
            if (objRememberedValue10 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(objMutableStateOf$default);
                objRememberedValue10 = objMutableStateOf$default;
            }
            final MutableState saving$delegate = (MutableState) objRememberedValue10;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Object[] objArr4 = new Object[0];
            ComposerKt.sourceInformationMarkerStart($composer2, -1912614498, "CC(remember):IndicatorActivityPicker.kt#9igjgp");
            Object objRememberedValue11 = $composer2.rememberedValue();
            if (objRememberedValue11 == Composer.Companion.getEmpty()) {
                Object obj4 = new Function0() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda14
                    public final Object invoke() {
                        return IndicatorActivityPickerKt.IndicatorActivityControls$lambda$12$0();
                    }
                };
                $composer2.updateRememberedValue(obj4);
                objRememberedValue11 = obj4;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final MutableState picking$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr4, (Function0) objRememberedValue11, $composer2, 48);
            ComposerKt.sourceInformationMarkerStart($composer2, -1912613052, "CC(remember):IndicatorActivityPicker.kt#9igjgp");
            Object objRememberedValue12 = $composer2.rememberedValue();
            if (objRememberedValue12 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(objMutableStateOf$default2);
                objRememberedValue12 = objMutableStateOf$default2;
            }
            MutableState message$delegate2 = (MutableState) objRememberedValue12;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            String strIndicatorActivityControls$lambda$4 = IndicatorActivityControls$lambda$4(component$delegate);
            ComposerKt.sourceInformationMarkerStart($composer2, -1912611217, "CC(remember):IndicatorActivityPicker.kt#9igjgp");
            boolean zChanged6 = $composer2.changed(strIndicatorActivityControls$lambda$4);
            Object objRememberedValue13 = $composer2.rememberedValue();
            if (zChanged6 || objRememberedValue13 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default3 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(objMutableStateOf$default3);
                objRememberedValue13 = objMutableStateOf$default3;
            }
            MutableState selectedLabel$delegate = (MutableState) objRememberedValue13;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -1912608739, "CC(remember):IndicatorActivityPicker.kt#9igjgp");
            boolean zChanged7 = $composer2.changed(loaded$delegate) | $composer2.changed(enabled$delegate2) | $composer2.changed(component$delegate);
            Object objRememberedValue14 = $composer2.rememberedValue();
            if (zChanged7 || objRememberedValue14 == Composer.Companion.getEmpty()) {
                message$delegate = message$delegate2;
                indicatorActivityPickerKt$IndicatorActivityControls$1$1 = new IndicatorActivityPickerKt$IndicatorActivityControls$1$1(loaded$delegate, message$delegate2, enabled$delegate2, component$delegate, null);
                $composer2.updateRememberedValue(indicatorActivityPickerKt$IndicatorActivityControls$1$1);
            } else {
                indicatorActivityPickerKt$IndicatorActivityControls$1$1 = objRememberedValue14;
                message$delegate = message$delegate2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            EffectsKt.LaunchedEffect(unit, (Function2) indicatorActivityPickerKt$IndicatorActivityControls$1$1, $composer2, 6);
            String strIndicatorActivityControls$lambda$5 = IndicatorActivityControls$lambda$4(component$delegate);
            ComposerKt.sourceInformationMarkerStart($composer2, -1912597620, "CC(remember):IndicatorActivityPicker.kt#9igjgp");
            boolean zChanged8 = $composer2.changed(component$delegate) | $composer2.changed(selectedLabel$delegate) | $composer2.changedInstance(pm);
            Object objRememberedValue15 = $composer2.rememberedValue();
            if (zChanged8 || objRememberedValue15 == Composer.Companion.getEmpty()) {
                Object obj5 = (Function2) new IndicatorActivityPickerKt$IndicatorActivityControls$2$1(component$delegate, pm, selectedLabel$delegate, null);
                $composer2.updateRememberedValue(obj5);
                objRememberedValue15 = obj5;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            EffectsKt.LaunchedEffect(strIndicatorActivityControls$lambda$5, (Function2) objRememberedValue15, $composer2, 0);
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier = Modifier.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer2, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i2 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
                $composer2.useNode();
            }
            Composer composer5 = Updater.constructor-impl($composer2);
            Updater.set-impl(composer5, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer5, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer5.getInserting()) {
                composer = $composer2;
            } else {
                composer = $composer2;
                if (!Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(iHashCode))) {
                }
                Updater.set-impl(composer5, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i3 = (i2 >> 6) & 14;
                Composer composer6 = composer;
                ComposerKt.sourceInformationMarkerStart(composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((384 >> 6) & 112) | 6;
                RowScope rowScope = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer6, 269729096, "C81@3273L47,82@3402L16,82@3329L90:IndicatorActivityPicker.kt#7v8o1v");
                TextKt.Text--4IGK_g("替换「问小布」", RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer6, 6, 0, 131068);
                boolean zIndicatorActivityControls$lambda$1 = IndicatorActivityControls$lambda$1(enabled$delegate2);
                if (IndicatorActivityControls$lambda$7(loaded$delegate) || IndicatorActivityControls$lambda$10(saving$delegate)) {
                    z = false;
                } else {
                    z = true;
                }
                ComposerKt.sourceInformationMarkerStart(composer6, 562894265, "CC(remember):IndicatorActivityPicker.kt#9igjgp");
                zChanged = composer6.changed(enabled$delegate2);
                objRememberedValue = composer6.rememberedValue();
                if (!zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda15
                        public final Object invoke(Object obj6) {
                            return IndicatorActivityPickerKt.IndicatorActivityControls$lambda$23$0$0(enabled$delegate2, ((Boolean) obj6).booleanValue());
                        }
                    };
                    composer6.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer6);
                SwitchKt.Switch(zIndicatorActivityControls$lambda$1, (Function1) objRememberedValue, (Modifier) null, (Function2) null, z, (SwitchColors) null, (MutableInteractionSource) null, composer6, 0, 108);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (IndicatorActivityControls$lambda$7(loaded$delegate) || IndicatorActivityControls$lambda$10(saving$delegate)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer2, -1912572617, "CC(remember):IndicatorActivityPicker.kt#9igjgp");
                zChanged2 = $composer2.changed(picking$delegate);
                objRememberedValue2 = $composer2.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                    Object obj6 = new Function0() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda16
                        public final Object invoke() {
                            return IndicatorActivityPickerKt.IndicatorActivityControls$lambda$24$0(picking$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(obj6);
                    objRememberedValue2 = obj6;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ButtonKt.OutlinedButton((Function0) objRememberedValue2, modifierFillMaxWidth$default, z2, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1285623575, true, new Function3() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda17
                    public final Object invoke(Object obj7, Object obj8, Object obj9) {
                        return IndicatorActivityPickerKt.IndicatorActivityControls$lambda$25(component$delegate, (RowScope) obj7, (Composer) obj8, ((Integer) obj9).intValue());
                    }
                }, $composer2, 54), $composer2, 805306416, 504);
                if (IndicatorActivityControls$lambda$4(component$delegate).length() > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    $composer2.startReplaceGroup(839910710);
                    ComposerKt.sourceInformation($composer2, "91@3768L10,92@3824L11,91@3730L123");
                    if (IndicatorActivityControls$lambda$19(selectedLabel$delegate).length() > 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        $composer2.startReplaceGroup(-1912567592);
                        ComposerKt.sourceInformation($composer2, "90@3702L19");
                        i = 836272829;
                        TextKt.Text--4IGK_g(IndicatorActivityControls$lambda$19(selectedLabel$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        $composer2 = $composer2;
                    } else {
                        i = 836272829;
                        $composer2.startReplaceGroup(836272829);
                    }
                    $composer2.endReplaceGroup();
                    Composer $composer3 = $composer2;
                    TextKt.Text--4IGK_g(IndicatorActivityControls$lambda$4(component$delegate), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65530);
                    $composer2 = $composer3;
                } else {
                    i = 836272829;
                    $composer2.startReplaceGroup(836272829);
                }
                $composer2.endReplaceGroup();
                if (IndicatorActivityControls$lambda$7(loaded$delegate) || IndicatorActivityControls$lambda$10(saving$delegate)) {
                    z4 = false;
                } else {
                    if (IndicatorActivityControls$lambda$1(enabled$delegate2)) {
                        if (!(IndicatorActivityControls$lambda$4(component$delegate).length() > 0)) {
                            z4 = false;
                        }
                    }
                    z4 = true;
                }
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer2, -1912557399, "CC(remember):IndicatorActivityPicker.kt#9igjgp");
                zChanged3 = $composer2.changed(enabled$delegate2) | $composer2.changed(component$delegate) | $composer2.changedInstance(scope);
                composer2 = $composer2;
                objRememberedValue3 = composer2.rememberedValue();
                if (!zChanged3 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                    final MutableState message$delegate3 = message$delegate;
                    Object obj7 = new Function0() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda18
                        public final Object invoke() {
                            return IndicatorActivityPickerKt.IndicatorActivityControls$lambda$26$0(scope, enabled$delegate2, component$delegate, saving$delegate, message$delegate3);
                        }
                    };
                    enabled$delegate = saving$delegate;
                    composer2.updateRememberedValue(obj7);
                    objRememberedValue3 = obj7;
                } else {
                    enabled$delegate = saving$delegate;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                z5 = true;
                ButtonKt.Button((Function0) objRememberedValue3, modifierFillMaxWidth$default2, z4, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1507645163, true, new Function3() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj8, Object obj9, Object obj10) {
                        return IndicatorActivityPickerKt.IndicatorActivityControls$lambda$27(enabled$delegate, (RowScope) obj8, (Composer) obj9, ((Integer) obj10).intValue());
                    }
                }, $composer2, 54), $composer2, 805306416, 504);
                if (IndicatorActivityControls$lambda$16(message$delegate).length() <= 0) {
                    z5 = false;
                }
                if (z5) {
                    $composer2.startReplaceGroup(-1912544674);
                    ComposerKt.sourceInformation($composer2, "107@4453L10,107@4417L57");
                    Composer $composer4 = $composer2;
                    str = "CC(remember):IndicatorActivityPicker.kt#9igjgp";
                    TextKt.Text--4IGK_g(IndicatorActivityControls$lambda$16(message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer4, 0, 0, 65534);
                    $composer2 = $composer4;
                } else {
                    str = "CC(remember):IndicatorActivityPicker.kt#9igjgp";
                    $composer2.startReplaceGroup(i);
                }
                $composer2.endReplaceGroup();
                if (IndicatorActivityControls$lambda$13(picking$delegate)) {
                    $composer2.startReplaceGroup(-1912542182);
                    ComposerKt.sourceInformation($composer2, "109@4535L19,109@4556L54,109@4493L117");
                    Intrinsics.checkNotNull(pm);
                    String strIndicatorActivityControls$lambda$6 = IndicatorActivityControls$lambda$4(component$delegate);
                    String str2 = str;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1912540936, str2);
                    zChanged4 = $composer2.changed(picking$delegate);
                    composer3 = $composer2;
                    objRememberedValue4 = composer3.rememberedValue();
                    if (zChanged4 || objRememberedValue4 == Composer.Companion.getEmpty()) {
                        Object obj8 = new Function0() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda2
                            public final Object invoke() {
                                return IndicatorActivityPickerKt.IndicatorActivityControls$lambda$28$0(picking$delegate);
                            }
                        };
                        composer3.updateRememberedValue(obj8);
                        objRememberedValue4 = obj8;
                    }
                    Function0 function1 = (Function0) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerStart($composer2, -1912540229, str2);
                    zChanged5 = $composer2.changed(component$delegate) | $composer2.changed(picking$delegate);
                    composer4 = $composer2;
                    objRememberedValue5 = composer4.rememberedValue();
                    if (zChanged5 || objRememberedValue5 == Composer.Companion.getEmpty()) {
                        Object obj9 = new Function1() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda10
                            public final Object invoke(Object obj10) {
                                return IndicatorActivityPickerKt.IndicatorActivityControls$lambda$29$0(component$delegate, picking$delegate, (String) obj10);
                            }
                        };
                        composer4.updateRememberedValue(obj9);
                        objRememberedValue5 = obj9;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ActivityPicker(pm, strIndicatorActivityControls$lambda$6, function1, (Function1) objRememberedValue5, $composer2, 0);
                } else {
                    $composer2.startReplaceGroup(i);
                }
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composer5.updateRememberedValue(Integer.valueOf(iHashCode));
            composer5.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            Updater.set-impl(composer5, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i5 = (i2 >> 6) & 14;
            Composer composer7 = composer;
            ComposerKt.sourceInformationMarkerStart(composer7, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i6 = ((384 >> 6) & 112) | 6;
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer7, 269729096, "C81@3273L47,82@3402L16,82@3329L90:IndicatorActivityPicker.kt#7v8o1v");
            TextKt.Text--4IGK_g("替换「问小布」", RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer7, 6, 0, 131068);
            boolean zIndicatorActivityControls$lambda$2 = IndicatorActivityControls$lambda$1(enabled$delegate2);
            if (IndicatorActivityControls$lambda$7(loaded$delegate)) {
                z = false;
            } else {
                z = false;
            }
            ComposerKt.sourceInformationMarkerStart(composer7, 562894265, "CC(remember):IndicatorActivityPicker.kt#9igjgp");
            zChanged = composer7.changed(enabled$delegate2);
            objRememberedValue = composer7.rememberedValue();
            if (!zChanged) {
            }
            objRememberedValue = new Function1() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda15
                public final Object invoke(Object obj10) {
                    return IndicatorActivityPickerKt.IndicatorActivityControls$lambda$23$0$0(enabled$delegate2, ((Boolean) obj10).booleanValue());
                }
            };
            composer7.updateRememberedValue(objRememberedValue);
            ComposerKt.sourceInformationMarkerEnd(composer7);
            SwitchKt.Switch(zIndicatorActivityControls$lambda$2, (Function1) objRememberedValue, (Modifier) null, (Function2) null, z, (SwitchColors) null, (MutableInteractionSource) null, composer7, 0, 108);
            ComposerKt.sourceInformationMarkerEnd(composer7);
            ComposerKt.sourceInformationMarkerEnd(composer7);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (IndicatorActivityControls$lambda$7(loaded$delegate)) {
                z2 = false;
            } else {
                z2 = false;
            }
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, -1912572617, "CC(remember):IndicatorActivityPicker.kt#9igjgp");
            zChanged2 = $composer2.changed(picking$delegate);
            objRememberedValue2 = $composer2.rememberedValue();
            if (zChanged2) {
                Object obj10 = new Function0() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda16
                    public final Object invoke() {
                        return IndicatorActivityPickerKt.IndicatorActivityControls$lambda$24$0(picking$delegate);
                    }
                };
                $composer2.updateRememberedValue(obj10);
                objRememberedValue2 = obj10;
            } else {
                Object obj11 = new Function0() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda16
                    public final Object invoke() {
                        return IndicatorActivityPickerKt.IndicatorActivityControls$lambda$24$0(picking$delegate);
                    }
                };
                $composer2.updateRememberedValue(obj11);
                objRememberedValue2 = obj11;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ButtonKt.OutlinedButton((Function0) objRememberedValue2, modifierFillMaxWidth$default3, z2, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1285623575, true, new Function3() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda17
                public final Object invoke(Object obj12, Object obj13, Object obj14) {
                    return IndicatorActivityPickerKt.IndicatorActivityControls$lambda$25(component$delegate, (RowScope) obj12, (Composer) obj13, ((Integer) obj14).intValue());
                }
            }, $composer2, 54), $composer2, 805306416, 504);
            if (IndicatorActivityControls$lambda$4(component$delegate).length() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                $composer2.startReplaceGroup(839910710);
                ComposerKt.sourceInformation($composer2, "91@3768L10,92@3824L11,91@3730L123");
                if (IndicatorActivityControls$lambda$19(selectedLabel$delegate).length() > 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    $composer2.startReplaceGroup(-1912567592);
                    ComposerKt.sourceInformation($composer2, "90@3702L19");
                    i = 836272829;
                    TextKt.Text--4IGK_g(IndicatorActivityControls$lambda$19(selectedLabel$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                    $composer2 = $composer2;
                } else {
                    i = 836272829;
                    $composer2.startReplaceGroup(836272829);
                }
                $composer2.endReplaceGroup();
                Composer $composer5 = $composer2;
                TextKt.Text--4IGK_g(IndicatorActivityControls$lambda$4(component$delegate), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer5, 0, 0, 65530);
                $composer2 = $composer5;
            } else {
                i = 836272829;
                $composer2.startReplaceGroup(836272829);
            }
            $composer2.endReplaceGroup();
            if (IndicatorActivityControls$lambda$7(loaded$delegate)) {
                z4 = false;
            } else {
                z4 = false;
            }
            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, -1912557399, "CC(remember):IndicatorActivityPicker.kt#9igjgp");
            zChanged3 = $composer2.changed(enabled$delegate2) | $composer2.changed(component$delegate) | $composer2.changedInstance(scope);
            composer2 = $composer2;
            objRememberedValue3 = composer2.rememberedValue();
            if (zChanged3) {
                final MutableState message$delegate4 = message$delegate;
                Object obj12 = new Function0() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda18
                    public final Object invoke() {
                        return IndicatorActivityPickerKt.IndicatorActivityControls$lambda$26$0(scope, enabled$delegate2, component$delegate, saving$delegate, message$delegate4);
                    }
                };
                enabled$delegate = saving$delegate;
                composer2.updateRememberedValue(obj12);
                objRememberedValue3 = obj12;
            } else {
                final MutableState message$delegate5 = message$delegate;
                Object obj13 = new Function0() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda18
                    public final Object invoke() {
                        return IndicatorActivityPickerKt.IndicatorActivityControls$lambda$26$0(scope, enabled$delegate2, component$delegate, saving$delegate, message$delegate5);
                    }
                };
                enabled$delegate = saving$delegate;
                composer2.updateRememberedValue(obj13);
                objRememberedValue3 = obj13;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            z5 = true;
            ButtonKt.Button((Function0) objRememberedValue3, modifierFillMaxWidth$default4, z4, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1507645163, true, new Function3() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj14, Object obj15, Object obj16) {
                    return IndicatorActivityPickerKt.IndicatorActivityControls$lambda$27(enabled$delegate, (RowScope) obj14, (Composer) obj15, ((Integer) obj16).intValue());
                }
            }, $composer2, 54), $composer2, 805306416, 504);
            if (IndicatorActivityControls$lambda$16(message$delegate).length() <= 0) {
                z5 = false;
            }
            if (z5) {
                $composer2.startReplaceGroup(-1912544674);
                ComposerKt.sourceInformation($composer2, "107@4453L10,107@4417L57");
                Composer $composer6 = $composer2;
                str = "CC(remember):IndicatorActivityPicker.kt#9igjgp";
                TextKt.Text--4IGK_g(IndicatorActivityControls$lambda$16(message$delegate), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer6, 0, 0, 65534);
                $composer2 = $composer6;
            } else {
                str = "CC(remember):IndicatorActivityPicker.kt#9igjgp";
                $composer2.startReplaceGroup(i);
            }
            $composer2.endReplaceGroup();
            if (IndicatorActivityControls$lambda$13(picking$delegate)) {
                $composer2.startReplaceGroup(-1912542182);
                ComposerKt.sourceInformation($composer2, "109@4535L19,109@4556L54,109@4493L117");
                Intrinsics.checkNotNull(pm);
                String strIndicatorActivityControls$lambda$7 = IndicatorActivityControls$lambda$4(component$delegate);
                String str3 = str;
                ComposerKt.sourceInformationMarkerStart($composer2, -1912540936, str3);
                zChanged4 = $composer2.changed(picking$delegate);
                composer3 = $composer2;
                objRememberedValue4 = composer3.rememberedValue();
                if (zChanged4) {
                    Object obj14 = new Function0() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return IndicatorActivityPickerKt.IndicatorActivityControls$lambda$28$0(picking$delegate);
                        }
                    };
                    composer3.updateRememberedValue(obj14);
                    objRememberedValue4 = obj14;
                } else {
                    Object obj15 = new Function0() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return IndicatorActivityPickerKt.IndicatorActivityControls$lambda$28$0(picking$delegate);
                        }
                    };
                    composer3.updateRememberedValue(obj15);
                    objRememberedValue4 = obj15;
                }
                Function0 function2 = (Function0) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerStart($composer2, -1912540229, str3);
                zChanged5 = $composer2.changed(component$delegate) | $composer2.changed(picking$delegate);
                composer4 = $composer2;
                objRememberedValue5 = composer4.rememberedValue();
                if (zChanged5) {
                    Object obj16 = new Function1() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda10
                        public final Object invoke(Object obj17) {
                            return IndicatorActivityPickerKt.IndicatorActivityControls$lambda$29$0(component$delegate, picking$delegate, (String) obj17);
                        }
                    };
                    composer4.updateRememberedValue(obj16);
                    objRememberedValue5 = obj16;
                } else {
                    Object obj17 = new Function1() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda10
                        public final Object invoke(Object obj18) {
                            return IndicatorActivityPickerKt.IndicatorActivityControls$lambda$29$0(component$delegate, picking$delegate, (String) obj18);
                        }
                    };
                    composer4.updateRememberedValue(obj17);
                    objRememberedValue5 = obj17;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ActivityPicker(pm, strIndicatorActivityControls$lambda$7, function2, (Function1) objRememberedValue5, $composer2, 0);
            } else {
                $composer2.startReplaceGroup(i);
            }
            $composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda11
                public final Object invoke(Object obj18, Object obj19) {
                    return IndicatorActivityPickerKt.IndicatorActivityControls$lambda$30($changed, (Composer) obj18, ((Integer) obj19).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState IndicatorActivityControls$lambda$0$0() {
        return SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    private static final boolean IndicatorActivityControls$lambda$1(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IndicatorActivityControls$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState IndicatorActivityControls$lambda$3$0() {
        return SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String IndicatorActivityControls$lambda$4(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState IndicatorActivityControls$lambda$6$0() {
        return SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean IndicatorActivityControls$lambda$7(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IndicatorActivityControls$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean IndicatorActivityControls$lambda$10(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IndicatorActivityControls$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState IndicatorActivityControls$lambda$12$0() {
        return SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    private static final boolean IndicatorActivityControls$lambda$13(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void IndicatorActivityControls$lambda$14(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String IndicatorActivityControls$lambda$16(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String IndicatorActivityControls$lambda$19(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IndicatorActivityControls$lambda$23$0$0(MutableState $enabled$delegate, boolean it) {
        IndicatorActivityControls$lambda$2($enabled$delegate, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IndicatorActivityControls$lambda$24$0(MutableState $picking$delegate) {
        IndicatorActivityControls$lambda$14($picking$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IndicatorActivityControls$lambda$25(MutableState $component$delegate, RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C88@3572L53:IndicatorActivityPicker.kt#7v8o1v");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1285623575, $changed, -1, "com.yu4032.olaunchermod.IndicatorActivityControls.<anonymous> (IndicatorActivityPicker.kt:88)");
            }
            TextKt.Text--4IGK_g(IndicatorActivityControls$lambda$4($component$delegate).length() == 0 ? "选择应用活动" : "更换应用活动", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IndicatorActivityControls$lambda$26$0(CoroutineScope $scope, MutableState $enabled$delegate, MutableState $component$delegate, MutableState $saving$delegate, MutableState $message$delegate) {
        IndicatorActivityConfig config = new IndicatorActivityConfig(IndicatorActivityControls$lambda$1($enabled$delegate), IndicatorActivityControls$lambda$4($component$delegate));
        IndicatorActivityControls$lambda$11($saving$delegate, true);
        BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new IndicatorActivityPickerKt$IndicatorActivityControls$6$1$1(config, $message$delegate, $saving$delegate, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IndicatorActivityControls$lambda$27(MutableState $saving$delegate, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C106@4344L40:IndicatorActivityPicker.kt#7v8o1v");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1507645163, $changed, -1, "com.yu4032.olaunchermod.IndicatorActivityControls.<anonymous> (IndicatorActivityPicker.kt:106)");
            }
            TextKt.Text--4IGK_g(IndicatorActivityControls$lambda$10($saving$delegate) ? "正在保存…" : "保存并重启桌面", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IndicatorActivityControls$lambda$28$0(MutableState $picking$delegate) {
        IndicatorActivityControls$lambda$14($picking$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IndicatorActivityControls$lambda$29$0(MutableState $component$delegate, MutableState $picking$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $component$delegate.setValue(it);
        IndicatorActivityControls$lambda$14($picking$delegate, false);
        return Unit.INSTANCE;
    }

    private static final void ActivityPicker(final PackageManager pm, final String selected, final Function0<Unit> function0, final Function1<? super String, Unit> function1, Composer $composer, final int $changed) {
        final String str;
        final Function1<? super String, Unit> function2;
        Composer $composer2;
        int $dirty;
        Object objActivityPicker$lambda$4;
        Pair pair;
        int i;
        Composer $composer3 = $composer.startRestartGroup(1572965941);
        ComposerKt.sourceInformation($composer3, "C(ActivityPicker)N(pm,selected,onDismiss,onSelect)122@4796L22,122@4779L39,123@4838L56,124@4918L81,124@4899L100,127@5018L671,177@7530L50,144@5797L1707,141@5695L1891:IndicatorActivityPicker.kt#7v8o1v");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changedInstance(pm) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            str = selected;
            $dirty2 |= $composer3.changed(str) ? 32 : 16;
        } else {
            str = selected;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            function2 = function1;
            $dirty2 |= $composer3.changedInstance(function2) ? 2048 : 1024;
        } else {
            function2 = function1;
        }
        if ($composer3.shouldExecute(($dirty2 & 1171) != 1170, $dirty2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1572965941, $dirty2, -1, "com.yu4032.olaunchermod.ActivityPicker (IndicatorActivityPicker.kt:121)");
            }
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart($composer3, -208213685, "CC(remember):IndicatorActivityPicker.kt#9igjgp");
            Object objRememberedValue = $composer3.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda4
                    public final Object invoke() {
                        return IndicatorActivityPickerKt.ActivityPicker$lambda$0$0();
                    }
                };
                $composer3.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final MutableState query$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue, $composer3, 48);
            ComposerKt.sourceInformationMarkerStart($composer3, -208212307, "CC(remember):IndicatorActivityPicker.kt#9igjgp");
            Object objRememberedValue2 = $composer3.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(objMutableStateOf$default);
                objRememberedValue2 = objMutableStateOf$default;
            }
            final MutableState choices$delegate = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, -208209722, "CC(remember):IndicatorActivityPicker.kt#9igjgp");
            boolean zChangedInstance = $composer3.changedInstance(pm);
            Object objRememberedValue3 = $composer3.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.Companion.getEmpty()) {
                Object obj2 = (Function2) new IndicatorActivityPickerKt$ActivityPicker$1$1(pm, choices$delegate, null);
                $composer3.updateRememberedValue(obj2);
                objRememberedValue3 = obj2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            EffectsKt.LaunchedEffect(pm, (Function2) objRememberedValue3, $composer3, $dirty2 & 14);
            List<ActivityChoice> listActivityPicker$lambda$4 = ActivityPicker$lambda$4(choices$delegate);
            String strActivityPicker$lambda$1 = ActivityPicker$lambda$1(query$delegate);
            ComposerKt.sourceInformationMarkerStart($composer3, -208205932, "CC(remember):IndicatorActivityPicker.kt#9igjgp");
            boolean zChanged = $composer3.changed(listActivityPicker$lambda$4) | $composer3.changed(strActivityPicker$lambda$1);
            int i2 = 0;
            Object objRememberedValue4 = $composer3.rememberedValue();
            if (zChanged || objRememberedValue4 == Composer.Companion.getEmpty()) {
                String string = StringsKt.trim(ActivityPicker$lambda$1(query$delegate)).toString();
                if (string.length() == 0) {
                    objActivityPicker$lambda$4 = ActivityPicker$lambda$4(choices$delegate);
                    if (objActivityPicker$lambda$4 == null) {
                        objActivityPicker$lambda$4 = CollectionsKt.emptyList();
                    }
                    $dirty = $dirty2;
                } else {
                    Iterable<ActivityChoice> iterableActivityPicker$lambda$4 = ActivityPicker$lambda$4(choices$delegate);
                    if (iterableActivityPicker$lambda$4 == null) {
                        iterableActivityPicker$lambda$4 = CollectionsKt.emptyList();
                    }
                    Collection arrayList = new ArrayList();
                    for (ActivityChoice activityChoice : iterableActivityPicker$lambda$4) {
                        boolean z = zChanged;
                        int $dirty3 = $dirty2;
                        if (StringsKt.equals(activityChoice.getApp(), string, true) || StringsKt.equals(activityChoice.getLabel(), string, true)) {
                            i = 0;
                            pair = TuplesKt.to(Integer.valueOf(i), activityChoice);
                        } else if (StringsKt.startsWith(activityChoice.getApp(), string, true) || StringsKt.startsWith(activityChoice.getLabel(), string, true)) {
                            i = 1;
                            pair = TuplesKt.to(Integer.valueOf(i), activityChoice);
                        } else {
                            i2 = i2;
                            if (StringsKt.contains(activityChoice.getApp(), string, true) || StringsKt.contains(activityChoice.getLabel(), string, true)) {
                                i = 2;
                            } else if (StringsKt.contains(activityChoice.getComponent(), string, true)) {
                                i = 3;
                            } else {
                                pair = null;
                            }
                            pair = TuplesKt.to(Integer.valueOf(i), activityChoice);
                        }
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                        zChanged = z;
                        $dirty2 = $dirty3;
                        i2 = i2;
                    }
                    $dirty = $dirty2;
                    Iterable iterableSortedWith = CollectionsKt.sortedWith((List) arrayList, new Comparator() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$ActivityPicker$lambda$7$$inlined$sortedBy$1
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues((Integer) ((Pair) t).getFirst(), (Integer) ((Pair) t2).getFirst());
                        }
                    });
                    Collection arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterableSortedWith, 10));
                    Iterator it = iterableSortedWith.iterator();
                    while (it.hasNext()) {
                        arrayList2.add((ActivityChoice) ((Pair) it.next()).getSecond());
                        iterableSortedWith = iterableSortedWith;
                    }
                    objActivityPicker$lambda$4 = (List) arrayList2;
                }
                $composer3.updateRememberedValue(objActivityPicker$lambda$4);
                objRememberedValue4 = objActivityPicker$lambda$4;
            } else {
                $dirty = $dirty2;
            }
            final List matches = (List) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2 = $composer3;
            AndroidAlertDialog_androidKt.AlertDialog-Oix01E0(function0, ComposableLambdaKt.rememberComposableLambda(1085638381, true, new Function2() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj3, Object obj4) {
                    return IndicatorActivityPickerKt.ActivityPicker$lambda$8(function0, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer3, 54), (Modifier) null, (Function2) null, (Function2) null, ComposableSingletons$IndicatorActivityPickerKt.INSTANCE.getLambda$1762213481$OLauncherMod_debug(), ComposableLambdaKt.rememberComposableLambda(1931357256, true, new Function2() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj3, Object obj4) {
                    return IndicatorActivityPickerKt.ActivityPicker$lambda$9(query$delegate, matches, function2, str, choices$delegate, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer3, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, (($dirty >> 6) & 14) | 1769520, 0, 16284);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj3, Object obj4) {
                    return IndicatorActivityPickerKt.ActivityPicker$lambda$10(pm, selected, function0, function1, $changed, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ActivityPicker$lambda$0$0() {
        return SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    private static final String ActivityPicker$lambda$1(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final List<ActivityChoice> ActivityPicker$lambda$4(MutableState<List<ActivityChoice>> mutableState) {
        return (List) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x0190  */
    /* JADX WARN: Code duplicated, block: B:35:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:36:0x022a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0230  */
    /* JADX WARN: Code duplicated, block: B:39:0x0270  */
    /* JADX WARN: Code duplicated, block: B:45:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:49:0x030e  */
    public static final Unit ActivityPicker$lambda$9(final MutableState $query$delegate, final List $matches, final Function1 $onSelect, final String $selected, MutableState $choices$delegate, Composer $composer, int $changed) {
        Function0 function0;
        int i;
        int i2;
        boolean zChanged;
        Object objRememberedValue;
        boolean zChangedInstance;
        Object objRememberedValue2;
        ComposerKt.sourceInformation($composer, "C145@5811L1683:IndicatorActivityPicker.kt#7v8o1v");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1931357256, $changed, -1, "com.yu4032.olaunchermod.ActivityPicker.<anonymous> (IndicatorActivityPicker.kt:145)");
            }
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier = Modifier.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(vertical, Alignment.Companion.getStart(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i3 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
            Composer composer = Updater.constructor-impl($composer);
            Updater.set-impl(composer, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer.getInserting()) {
                i = 48;
                i2 = iHashCode;
            } else {
                i = 48;
                i2 = iHashCode;
                if (!Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(i2))) {
                }
                Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i4 = (i3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i5 = ((i >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1480955895, "C148@5976L14,146@5886L269:IndicatorActivityPicker.kt#7v8o1v");
                String strActivityPicker$lambda$1 = ActivityPicker$lambda$1($query$delegate);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1433247392, "CC(remember):IndicatorActivityPicker.kt#9igjgp");
                zChanged = $composer.changed($query$delegate);
                objRememberedValue = $composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                    Object obj = new Function1() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda8
                        public final Object invoke(Object obj2) {
                            return IndicatorActivityPickerKt.ActivityPicker$lambda$9$0$0$0($query$delegate, (String) obj2);
                        }
                    };
                    $composer.updateRememberedValue(obj);
                    objRememberedValue = obj;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                OutlinedTextFieldKt.OutlinedTextField(strActivityPicker$lambda$1, (Function1) objRememberedValue, modifierFillMaxWidth$default, false, false, (TextStyle) null, ComposableSingletons$IndicatorActivityPickerKt.INSTANCE.getLambda$1589662648$OLauncherMod_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573248, 12582912, 0, 8257464);
                if (ActivityPicker$lambda$4($choices$delegate) == null) {
                    $composer.startReplaceGroup(1433255141);
                    ComposerKt.sourceInformation($composer, "154@6218L19");
                    TextKt.Text--4IGK_g("正在读取已安装的活动…", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
                    $composer.endReplaceGroup();
                } else if ($matches.isEmpty()) {
                    $composer.startReplaceGroup(1433257089);
                    ComposerKt.sourceInformation($composer, "155@6279L15");
                    TextKt.Text--4IGK_g("没有匹配的活动", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(1433259621);
                    ComposerKt.sourceInformation($composer, "156@6382L1080,156@6323L1139");
                    Modifier modifier2 = SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(360), 1, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer, 1433261450, "CC(remember):IndicatorActivityPicker.kt#9igjgp");
                    zChangedInstance = $composer.changedInstance($matches) | $composer.changed($onSelect) | $composer.changed($selected);
                    objRememberedValue2 = $composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue2 == Composer.Companion.getEmpty()) {
                        Object obj2 = new Function1() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda9
                            public final Object invoke(Object obj3) {
                                return IndicatorActivityPickerKt.ActivityPicker$lambda$9$0$1$0($matches, $onSelect, $selected, (LazyListScope) obj3);
                            }
                        };
                        $composer.updateRememberedValue(obj2);
                        objRememberedValue2 = obj2;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    LazyDslKt.LazyColumn(modifier2, (LazyListState) null, (PaddingValues) null, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue2, $composer, 6, 510);
                    $composer.endReplaceGroup();
                }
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
            composer.updateRememberedValue(Integer.valueOf(i2));
            composer.apply(Integer.valueOf(i2), setCompositeKeyHash);
            Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i6 = (i3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i7 = ((i >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1480955895, "C148@5976L14,146@5886L269:IndicatorActivityPicker.kt#7v8o1v");
            String strActivityPicker$lambda$2 = ActivityPicker$lambda$1($query$delegate);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, 1433247392, "CC(remember):IndicatorActivityPicker.kt#9igjgp");
            zChanged = $composer.changed($query$delegate);
            objRememberedValue = $composer.rememberedValue();
            if (zChanged) {
                Object obj3 = new Function1() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda8
                    public final Object invoke(Object obj4) {
                        return IndicatorActivityPickerKt.ActivityPicker$lambda$9$0$0$0($query$delegate, (String) obj4);
                    }
                };
                $composer.updateRememberedValue(obj3);
                objRememberedValue = obj3;
            } else {
                Object obj4 = new Function1() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda8
                    public final Object invoke(Object obj5) {
                        return IndicatorActivityPickerKt.ActivityPicker$lambda$9$0$0$0($query$delegate, (String) obj5);
                    }
                };
                $composer.updateRememberedValue(obj4);
                objRememberedValue = obj4;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            OutlinedTextFieldKt.OutlinedTextField(strActivityPicker$lambda$2, (Function1) objRememberedValue, modifierFillMaxWidth$default2, false, false, (TextStyle) null, ComposableSingletons$IndicatorActivityPickerKt.INSTANCE.getLambda$1589662648$OLauncherMod_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573248, 12582912, 0, 8257464);
            if (ActivityPicker$lambda$4($choices$delegate) == null) {
                $composer.startReplaceGroup(1433255141);
                ComposerKt.sourceInformation($composer, "154@6218L19");
                TextKt.Text--4IGK_g("正在读取已安装的活动…", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
                $composer.endReplaceGroup();
            } else if ($matches.isEmpty()) {
                $composer.startReplaceGroup(1433257089);
                ComposerKt.sourceInformation($composer, "155@6279L15");
                TextKt.Text--4IGK_g("没有匹配的活动", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131070);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1433259621);
                ComposerKt.sourceInformation($composer, "156@6382L1080,156@6323L1139");
                Modifier modifier3 = SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(360), 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1433261450, "CC(remember):IndicatorActivityPicker.kt#9igjgp");
                zChangedInstance = $composer.changedInstance($matches) | $composer.changed($onSelect) | $composer.changed($selected);
                objRememberedValue2 = $composer.rememberedValue();
                if (zChangedInstance) {
                    Object obj5 = new Function1() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda9
                        public final Object invoke(Object obj6) {
                            return IndicatorActivityPickerKt.ActivityPicker$lambda$9$0$1$0($matches, $onSelect, $selected, (LazyListScope) obj6);
                        }
                    };
                    $composer.updateRememberedValue(obj5);
                    objRememberedValue2 = obj5;
                } else {
                    Object obj6 = new Function1() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda9
                        public final Object invoke(Object obj7) {
                            return IndicatorActivityPickerKt.ActivityPicker$lambda$9$0$1$0($matches, $onSelect, $selected, (LazyListScope) obj7);
                        }
                    };
                    $composer.updateRememberedValue(obj6);
                    objRememberedValue2 = obj6;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                LazyDslKt.LazyColumn(modifier3, (LazyListState) null, (PaddingValues) null, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue2, $composer, 6, 510);
                $composer.endReplaceGroup();
            }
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
    public static final Unit ActivityPicker$lambda$9$0$0$0(MutableState $query$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $query$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActivityPicker$lambda$9$0$1$0(final List $matches, final Function1 $onSelect, final String $selected, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        final Function1 function1 = new Function1() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return IndicatorActivityPickerKt.ActivityPicker$lambda$9$0$1$0$0((ActivityChoice) obj);
            }
        };
        final Function1 function2 = new Function1() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$ActivityPicker$lambda$9$0$1$0$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m81invoke((ActivityChoice) p1);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m81invoke(ActivityChoice activityChoice) {
                return null;
            }
        };
        $this$LazyColumn.items($matches.size(), new Function1<Integer, Object>() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$ActivityPicker$lambda$9$0$1$0$$inlined$items$default$2
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function1.invoke($matches.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$ActivityPicker$lambda$9$0$1$0$$inlined$items$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function2.invoke($matches.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$ActivityPicker$lambda$9$0$1$0$$inlined$items$default$4
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Function0 function0;
                Function0 function3;
                ComposerKt.sourceInformation($composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                int i = $dirty & 14;
                final ActivityChoice activityChoice = (ActivityChoice) $matches.get(it);
                $composer.startReplaceGroup(1056632362);
                ComposerKt.sourceInformation($composer, "CN(choice)*160@6631L30,158@6487L927:IndicatorActivityPicker.kt#7v8o1v");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Role role = Role.box-impl(Role.Companion.getRadioButton-o7Vup1c());
                ComposerKt.sourceInformationMarkerStart($composer, -1905574024, "CC(remember):IndicatorActivityPicker.kt#9igjgp");
                boolean zChanged = ((((i & 112) ^ 48) > 32 && $composer.changed(activityChoice)) || (i & 48) == 32) | $composer.changed($onSelect);
                Object objRememberedValue = $composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                    final Function1 function4 = $onSelect;
                    Object obj = (Function0) new Function0<Unit>() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$ActivityPicker$3$1$2$1$2$1$1
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m80invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m80invoke() {
                            function4.invoke(activityChoice.getComponent());
                        }
                    };
                    $composer.updateRememberedValue(obj);
                    objRememberedValue = obj;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                Modifier modifier = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-oSLSa3U$default(modifierFillMaxWidth$default, false, (String) null, role, (MutableInteractionSource) null, (Function0) objRememberedValue, 11, (Object) null), 0.0f, Dp.constructor-impl(8), 1, (Object) null);
                Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontal, centerVertically, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
                Function0 constructor = ComposeUiNode.Companion.getConstructor();
                int i2 = ((((432 << 3) & 112) << 6) & 896) | 6;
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
                Composer composer = Updater.constructor-impl($composer);
                Updater.set-impl(composer, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer.getInserting() || !Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                    composer.updateRememberedValue(Integer.valueOf(iHashCode));
                    composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
                }
                Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i3 = (i2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((432 >> 6) & 112) | 6;
                RowScope rowScope = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 1068416502, "C165@6953L68,166@7054L330:IndicatorActivityPicker.kt#7v8o1v");
                RadioButtonKt.RadioButton(Intrinsics.areEqual(activityChoice.getComponent(), $selected), (Function0) null, (Modifier) null, false, (RadioButtonColors) null, (MutableInteractionSource) null, $composer, 48, 60);
                Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default);
                Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
                int i5 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function3 = constructor2;
                    $composer.createNode(function3);
                } else {
                    function3 = constructor2;
                    $composer.useNode();
                }
                Composer composer2 = Updater.constructor-impl($composer);
                Updater.set-impl(composer2, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                    composer2.updateRememberedValue(Integer.valueOf(iHashCode2));
                    composer2.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash2);
                }
                Updater.set-impl(composer2, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i6 = (i5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i7 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 495452009, "C167@7120L127,169@7329L10,169@7284L66:IndicatorActivityPicker.kt#7v8o1v");
                TextKt.Text--4IGK_g(activityChoice.getApp() + " · " + activityChoice.getLabel(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer, 0, 3120, 120830);
                TextKt.Text--4IGK_g(activityChoice.getComponent(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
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
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object ActivityPicker$lambda$9$0$1$0$0(ActivityChoice it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getComponent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActivityPicker$lambda$8(Function0 $onDismiss, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C177@7532L46:IndicatorActivityPicker.kt#7v8o1v");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1085638381, $changed, -1, "com.yu4032.olaunchermod.ActivityPicker.<anonymous> (IndicatorActivityPicker.kt:177)");
            }
            ButtonKt.TextButton($onDismiss, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$IndicatorActivityPickerKt.INSTANCE.m34getLambda$1176716848$OLauncherMod_debug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<ActivityChoice> installedActivities(PackageManager pm) {
        Map permissions;
        Iterable iterable;
        int i;
        Iterable iterableEmptyList;
        ActivityInfo[] activityInfoArr;
        Iterable iterable2;
        Collection collection;
        Object objValueOf;
        Collator collator = Collator.getInstance();
        Map permissions2 = new LinkedHashMap();
        Iterable installedPackages = pm.getInstalledPackages(1);
        Intrinsics.checkNotNullExpressionValue(installedPackages, "getInstalledPackages(...)");
        Iterable<PackageInfo> iterable3 = installedPackages;
        int i2 = 0;
        Collection arrayList = new ArrayList();
        for (PackageInfo packageInfo : iterable3) {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if (applicationInfo == null) {
                iterableEmptyList = CollectionsKt.emptyList();
                collator = collator;
                permissions = permissions2;
                iterable = iterable3;
                i = i2;
            } else {
                String string = applicationInfo.loadLabel(pm).toString();
                ActivityInfo[] activityInfoArr2 = packageInfo.activities;
                if (activityInfoArr2 == null) {
                    activityInfoArr2 = new ActivityInfo[0];
                }
                Collection arrayList2 = new ArrayList();
                ActivityInfo[] activityInfoArr3 = activityInfoArr2;
                int length = activityInfoArr3.length;
                permissions = permissions2;
                int i3 = 0;
                while (i3 < length) {
                    ActivityInfo activityInfo = activityInfoArr3[i3];
                    int i4 = length;
                    int i5 = i3;
                    ActivityChoice activityChoice = null;
                    if (activityInfo.exported && activityInfo.enabled && applicationInfo.enabled) {
                        String str = activityInfo.permission;
                        if (str != null) {
                            activityInfoArr = activityInfoArr3;
                            iterable2 = iterable3;
                            Object obj = permissions.get(str);
                            if (obj == null) {
                                objValueOf = Boolean.valueOf(pm.checkPermission(str, "com.android.launcher") == 0);
                                permissions.put(str, objValueOf);
                            } else {
                                objValueOf = obj;
                            }
                            if (((Boolean) objValueOf).booleanValue()) {
                            }
                        } else {
                            activityInfoArr = activityInfoArr3;
                            iterable2 = iterable3;
                            i2 = i2;
                        }
                        String strFlattenToString = new ComponentName(activityInfo.packageName, activityInfo.name).flattenToString();
                        Intrinsics.checkNotNullExpressionValue(strFlattenToString, "flattenToString(...)");
                        if (IndicatorActivityConfig.validComponent(strFlattenToString)) {
                            activityChoice = new ActivityChoice(string, activityInfo.loadLabel(pm).toString(), strFlattenToString);
                        }
                    } else {
                        activityInfoArr = activityInfoArr3;
                        iterable2 = iterable3;
                        i2 = i2;
                    }
                    if (activityChoice != null) {
                        collection = arrayList2;
                        collection.add(activityChoice);
                    } else {
                        collection = arrayList2;
                    }
                    i3 = i5 + 1;
                    arrayList2 = collection;
                    length = i4;
                    iterable3 = iterable2;
                    activityInfoArr3 = activityInfoArr;
                    i2 = i2;
                }
                iterable = iterable3;
                i = i2;
                iterableEmptyList = (List) arrayList2;
            }
            CollectionsKt.addAll(arrayList, iterableEmptyList);
            collator = collator;
            permissions2 = permissions;
            iterable3 = iterable;
            i2 = i;
        }
        Collator collator2 = collator;
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : (List) arrayList) {
            if (hashSet.add(((ActivityChoice) obj2).getComponent())) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = arrayList3;
        Intrinsics.checkNotNull(collator2);
        final Collator collator3 = collator2;
        final Comparator comparator = new Comparator() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$installedActivities$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return collator3.compare(((ActivityChoice) t).getApp(), ((ActivityChoice) t2).getApp());
            }
        };
        final Collator collator4 = collator2;
        final Comparator comparator2 = new Comparator() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$installedActivities$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                return previousCompare != 0 ? previousCompare : collator4.compare(((ActivityChoice) t).getLabel(), ((ActivityChoice) t2).getLabel());
            }
        };
        return CollectionsKt.sortedWith(arrayList4, new Comparator() { // from class: com.yu4032.olaunchermod.IndicatorActivityPickerKt$installedActivities$$inlined$thenBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator2.compare(t, t2);
                return previousCompare != 0 ? previousCompare : ComparisonsKt.compareValues(((ActivityChoice) t).getComponent(), ((ActivityChoice) t2).getComponent());
            }
        });
    }
}
