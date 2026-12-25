package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeElement;
import androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$$ExternalSyntheticLambda5;
import androidx.compose.foundation.text.selection.OffsetProvider;
import androidx.compose.foundation.text.selection.SimpleLayoutKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.DpSize;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KitKt$$ExternalSyntheticLambda9 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ Object f$3;

    public /* synthetic */ KitKt$$ExternalSyntheticLambda9(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                boolean z = this.f$0;
                String str = (String) this.f$1;
                long j = this.f$2;
                Function3 function3 = (Function3) this.f$3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    Modifier modifierM118padding3ABfNKs = OffsetKt.m118padding3ABfNKs(companion, 12.0f);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), Alignment.Companion.Start, composerImpl, 6);
                    int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierM118padding3ABfNKs);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    Updater.m259setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                    if (!z || StringsKt.isBlank(str)) {
                        composerImpl.startReplaceGroup(-1736579055);
                    } else {
                        composerImpl.startReplaceGroup(-1733204085);
                        Object objRememberedValue = composerImpl.rememberedValue();
                        if (objRememberedValue == neverEqualPolicy) {
                            objRememberedValue = new KitKt$$ExternalSyntheticLambda0((byte) 12);
                            composerImpl.updateRememberedValue(objRememberedValue);
                        }
                        Modifier modifierSemantics = SemanticsModifierKt.semantics(companion, false, (Function1) objRememberedValue);
                        TextStyle textStyle = ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).titleMedium;
                        long j2 = ColorKt.DangerContainer;
                        int i = Color.$r8$clinit;
                        TextKt.m246TextNvy7gAk(str, modifierSemantics, ULong.m698equalsimpl0(j, j2) ? ColorKt.Danger : ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl, 0, 0, 131064);
                    }
                    composerImpl.end(false);
                    function3.invoke(ColumnScopeInstance.INSTANCE, composerImpl, 6);
                    composerImpl.end(true);
                }
                break;
            default:
                long j3 = this.f$2;
                boolean z2 = this.f$0;
                Modifier modifier = (Modifier) this.f$1;
                OffsetProvider offsetProvider = (OffsetProvider) this.f$3;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else if (j3 == 9205357640488583168L) {
                    composerImpl2.startReplaceGroup(4389176);
                    boolean zChangedInstance = composerImpl2.changedInstance(offsetProvider);
                    Object objRememberedValue2 = composerImpl2.rememberedValue();
                    if (zChangedInstance || objRememberedValue2 == neverEqualPolicy) {
                        obj3 = objRememberedValue2;
                        AndroidSelectionHandles_androidKt$$ExternalSyntheticLambda5 androidSelectionHandles_androidKt$$ExternalSyntheticLambda5 = new AndroidSelectionHandles_androidKt$$ExternalSyntheticLambda5((byte) 1);
                        androidSelectionHandles_androidKt$$ExternalSyntheticLambda5.f$0 = offsetProvider;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(androidSelectionHandles_androidKt$$ExternalSyntheticLambda5);
                        obj3 = androidSelectionHandles_androidKt$$ExternalSyntheticLambda5;
                    }
                    SimpleLayoutKt.SelectionHandleIcon(modifier, (Function0) obj3, z2, composerImpl2, 0);
                    composerImpl2.end(false);
                } else {
                    composerImpl2.startReplaceGroup(3458246);
                    Arrangement$End$1 arrangement$End$1 = z2 ? OffsetKt.f9Right : OffsetKt.f8Left;
                    Modifier modifierThen = modifier.then(new SizeElement(DpSize.m613getWidthD9Ej5fM(j3), (12 & 2) != 0 ? Float.NaN : DpSize.m612getHeightD9Ej5fM(j3), (12 & 4) != 0 ? Float.NaN : 0.0f, (12 & 8) != 0 ? Float.NaN : 0.0f, false));
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$End$1, Alignment.Companion.Top, composerImpl2, 0);
                    int iHashCode2 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierThen);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$2);
                    } else {
                        composerImpl2.useNode();
                    }
                    Updater.m259setimpl(composerImpl2, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl2, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl2, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier2, ComposeUiNode.Companion.SetModifier);
                    boolean zChangedInstance2 = composerImpl2.changedInstance(offsetProvider);
                    Object objRememberedValue3 = composerImpl2.rememberedValue();
                    Object obj4 = objRememberedValue3;
                    if (zChangedInstance2 || objRememberedValue3 == neverEqualPolicy) {
                        AndroidSelectionHandles_androidKt$$ExternalSyntheticLambda5 androidSelectionHandles_androidKt$$ExternalSyntheticLambda6 = new AndroidSelectionHandles_androidKt$$ExternalSyntheticLambda5((byte) 0);
                        androidSelectionHandles_androidKt$$ExternalSyntheticLambda6.f$0 = offsetProvider;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(androidSelectionHandles_androidKt$$ExternalSyntheticLambda6);
                        obj4 = androidSelectionHandles_androidKt$$ExternalSyntheticLambda6;
                    }
                    SimpleLayoutKt.SelectionHandleIcon(companion, (Function0) obj4, z2, composerImpl2, 6);
                    composerImpl2.end(true);
                    composerImpl2.end(false);
                }
                break;
        }
        return unit;
    }
}
