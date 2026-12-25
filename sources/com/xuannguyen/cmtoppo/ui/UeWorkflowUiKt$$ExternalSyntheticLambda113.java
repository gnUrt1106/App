package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.VivoGnssUnifiedEvaluation;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda113 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ Object f$5;

    public /* synthetic */ UeWorkflowUiKt$$ExternalSyntheticLambda113(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long j;
        boolean z;
        boolean z2;
        ComposerImpl composerImpl;
        Object obj3;
        boolean z3;
        ComposerImpl composerImpl2;
        Object obj4;
        ComposerImpl composerImpl3;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                boolean z4 = this.f$0;
                boolean z5 = this.f$1;
                Function1 function1 = this.f$2;
                WorkflowState workflowState = (WorkflowState) this.f$3;
                boolean z6 = this.f$4;
                boolean z7 = ((VivoGnssUnifiedEvaluation) this.f$5).tier1Active;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl4 = (ComposerImpl) composer;
                if (!composerImpl4.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion, 12.0f, 10.0f);
                    Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_4 = OffsetKt.m123spacedBy0680j_4(8.0f);
                    BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$SpacedAlignedM123spacedBy0680j_4, horizontal, composerImpl4, 6);
                    int iHashCode = Long.hashCode(composerImpl4.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl4.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl4, modifierM119paddingVpY3zN4);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl4.startReusableNode();
                    if (composerImpl4.inserting) {
                        composerImpl4.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl4.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl4, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl4, numValueOf, composeUiNode$Companion$SetModifier$3);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl4, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
                    Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), Alignment.Companion.Top, composerImpl4, 54);
                    int iHashCode2 = Long.hashCode(composerImpl4.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl4.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl4, modifierFillMaxWidth);
                    composerImpl4.startReusableNode();
                    if (composerImpl4.inserting) {
                        composerImpl4.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl4.useNode();
                    }
                    Updater.m259setimpl(composerImpl4, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl4, composeUiNode$Companion$SetModifier$3, composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl4, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
                    if (z6) {
                        composerImpl4.startReplaceGroup(974832301);
                        UeWorkflowUiKt.RadioDot(z4, z5, composerImpl4, 0);
                        composerImpl4.end(false);
                    } else {
                        composerImpl4.startReplaceGroup(974974312);
                        IconKt.m225Iconww6aTOc(androidx.compose.ui.geometry.SizeKt.getCheck(), null, SizeKt.m132size3ABfNKs(OffsetKt.m122paddingqDBjuR0$default(companion, 0.0f, 2.0f, 0.0f, 0.0f, 13), 18.0f), ColorKt.Brand, composerImpl4, 3504, 0);
                        composerImpl4.end(false);
                    }
                    Modifier modifierWeight$default = RowScope.weight$default();
                    ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(2.0f), horizontal, composerImpl4, 6);
                    int iHashCode3 = Long.hashCode(composerImpl4.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl4.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl4, modifierWeight$default);
                    composerImpl4.startReusableNode();
                    if (composerImpl4.inserting) {
                        composerImpl4.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl4.useNode();
                    }
                    Updater.m259setimpl(composerImpl4, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl4, composeUiNode$Companion$SetModifier$3, composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl4, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
                    Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                    BoxScopeInstance boxScopeInstance = OffsetKt.SpaceBetween;
                    BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(boxScopeInstance, vertical, composerImpl4, 54);
                    int iHashCode4 = Long.hashCode(composerImpl4.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl4.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl4, modifierFillMaxWidth2);
                    composerImpl4.startReusableNode();
                    if (composerImpl4.inserting) {
                        composerImpl4.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl4.useNode();
                    }
                    Updater.m259setimpl(composerImpl4, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode4, composerImpl4, composeUiNode$Companion$SetModifier$3, composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl4, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$4);
                    String strStringResource = DpKt.stringResource(R.string.vivo_gnss_method_quick_title, composerImpl4);
                    Modifier modifierM122paddingqDBjuR0$default = OffsetKt.m122paddingqDBjuR0$default(RowScope.weight$default(), 0.0f, 0.0f, 8.0f, 0.0f, 11);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                    TextStyle textStyle = ((Typography) composerImpl4.consume(staticProvidableCompositionLocal)).labelLarge;
                    FontWeight fontWeight = FontWeight.SemiBold;
                    TextKt.m246TextNvy7gAk(strStringResource, modifierM122paddingqDBjuR0$default, z5 ? ColorKt.Ink : ColorKt.Muted, 0L, fontWeight, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl4, 1572864, 0, 131000);
                    String strStringResource2 = DpKt.stringResource(z7 ? R.string.vivo_gnss_method_tag_active : R.string.vivo_gnss_method_quick_tag, composerImpl4);
                    TextStyle textStyleMerge = ((Typography) composerImpl4.consume(staticProvidableCompositionLocal)).labelSmall.merge(WorkflowUiKt.Tabular);
                    if (!z5) {
                        j = ColorKt.Muted;
                    } else if (z7) {
                        j = ColorKt.Success;
                    } else {
                        j = z4 ? ColorKt.Brand : ColorKt.Ink;
                    }
                    TextKt.m246TextNvy7gAk(strStringResource2, null, j, 0L, fontWeight, null, 0L, null, 0L, 0, false, 1, 0, textStyleMerge, composerImpl4, 1572864, 27648, 106426);
                    composerImpl4.end(true);
                    String strStringResource3 = DpKt.stringResource(R.string.vivo_gnss_method_quick_desc, composerImpl4);
                    TextStyle textStyle2 = ((Typography) composerImpl4.consume(staticProvidableCompositionLocal)).bodySmall;
                    long j2 = ColorKt.Muted;
                    TextKt.m246TextNvy7gAk(strStringResource3, null, j2, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle2, composerImpl4, 384, 0, 131066);
                    ComposerImpl composerImpl5 = composerImpl4;
                    composerImpl5.end(true);
                    composerImpl5.end(true);
                    if (z4) {
                        composerImpl5.startReplaceGroup(18678742);
                        KitKt.Hairline(null, composerImpl5, 0);
                        Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                        boolean zChanged = composerImpl5.changed(function1) | composerImpl5.changedInstance(workflowState);
                        Object objRememberedValue = composerImpl5.rememberedValue();
                        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                        if (zChanged || objRememberedValue == neverEqualPolicy) {
                            obj3 = objRememberedValue;
                            WorkflowUiKt$$ExternalSyntheticLambda17 workflowUiKt$$ExternalSyntheticLambda17 = new WorkflowUiKt$$ExternalSyntheticLambda17((byte) 6);
                            workflowUiKt$$ExternalSyntheticLambda17.f$0 = function1;
                            workflowUiKt$$ExternalSyntheticLambda17.f$1 = workflowState;
                            VarHandle.storeStoreFence();
                            composerImpl5.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda17);
                            obj3 = workflowUiKt$$ExternalSyntheticLambda17;
                        }
                        Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m128heightInVpY3zN4$default(ImageKt.m44clickableoSLSa3U$default(modifierFillMaxWidth3, z5, null, null, (Function0) obj3, 14), 48.0f, 0.0f, 2), "vivo_gnss_isolate_car_gps_toggle");
                        RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(boxScopeInstance, vertical, composerImpl5, 54);
                        int iHashCode5 = Long.hashCode(composerImpl5.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = composerImpl5.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier5 = AbsoluteAlignment.materializeModifier(composerImpl5, modifierTestTag);
                        composerImpl5.startReusableNode();
                        if (composerImpl5.inserting) {
                            composerImpl5.createNode(layoutNode$Companion$Constructor$1);
                        } else {
                            composerImpl5.useNode();
                        }
                        Updater.m259setimpl(composerImpl5, rowMeasurePolicy3, composeUiNode$Companion$SetModifier$1);
                        Updater.m259setimpl(composerImpl5, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, composeUiNode$Companion$SetModifier$2);
                        ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode5, composerImpl5, composeUiNode$Companion$SetModifier$3, composerImpl5, ownerSnapshotObserver$onCommitAffectingLayout$1);
                        Updater.m259setimpl(composerImpl5, modifierMaterializeModifier5, composeUiNode$Companion$SetModifier$4);
                        String strStringResource4 = DpKt.stringResource(R.string.vivo_gnss_action_isolate_car_gps, composerImpl5);
                        Modifier modifierM122paddingqDBjuR0$default2 = OffsetKt.m122paddingqDBjuR0$default(RowScope.weight$default(), 0.0f, 0.0f, 8.0f, 0.0f, 11);
                        TextStyle textStyle3 = ((Typography) composerImpl5.consume(staticProvidableCompositionLocal)).labelMedium;
                        boolean z8 = workflowState.vivoGnssIsolateCarGps;
                        boolean z9 = workflowState.vivoGnssColdReset;
                        TextKt.m246TextNvy7gAk(strStringResource4, modifierM122paddingqDBjuR0$default2, z8 ? ColorKt.Brand : j2, 0L, fontWeight, null, 0L, null, 0L, 0, false, 0, 0, textStyle3, composerImpl5, 1572864, 0, 131000);
                        ComposerImpl composerImpl6 = composerImpl5;
                        Modifier modifierM132size3ABfNKs = SizeKt.m132size3ABfNKs(companion, 18.0f);
                        long j3 = z8 ? ColorKt.Brand : ColorKt.Canvas;
                        RoundedCornerShape roundedCornerShape = ShapeKt.TagShape;
                        Modifier modifierM39borderxT4_qwU = ImageKt.m39borderxT4_qwU(ImageKt.m38backgroundbw27NRU(modifierM132size3ABfNKs, j3, roundedCornerShape), 1.2f, z8 ? ColorKt.Brand : ColorKt.Outline, roundedCornerShape);
                        BiasAlignment biasAlignment = Alignment.Companion.Center;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                        int iHashCode6 = Long.hashCode(composerImpl6.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope6 = composerImpl6.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier6 = AbsoluteAlignment.materializeModifier(composerImpl6, modifierM39borderxT4_qwU);
                        composerImpl6.startReusableNode();
                        if (composerImpl6.inserting) {
                            composerImpl6.createNode(layoutNode$Companion$Constructor$1);
                        } else {
                            composerImpl6.useNode();
                        }
                        Updater.m259setimpl(composerImpl6, measurePolicyMaybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                        Updater.m259setimpl(composerImpl6, persistentCompositionLocalHashMapCurrentCompositionLocalScope6, composeUiNode$Companion$SetModifier$2);
                        ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode6, composerImpl6, composeUiNode$Companion$SetModifier$3, composerImpl6, ownerSnapshotObserver$onCommitAffectingLayout$1);
                        Updater.m259setimpl(composerImpl6, modifierMaterializeModifier6, composeUiNode$Companion$SetModifier$4);
                        if (z8) {
                            composerImpl6.startReplaceGroup(-19953981);
                            IconKt.m225Iconww6aTOc(androidx.compose.ui.geometry.SizeKt.getCheck(), null, SizeKt.m132size3ABfNKs(companion, 12.0f), ColorKt.OnBrand, composerImpl6, 3504, 0);
                            composerImpl2 = composerImpl6;
                            z3 = false;
                        } else {
                            z3 = false;
                            composerImpl6.startReplaceGroup(-140276017);
                            composerImpl2 = composerImpl6;
                        }
                        composerImpl2.end(z3);
                        composerImpl2.end(true);
                        composerImpl2.end(true);
                        Modifier modifierFillMaxWidth4 = SizeKt.fillMaxWidth(companion, 1.0f);
                        boolean zChanged2 = composerImpl2.changed(function1) | composerImpl2.changedInstance(workflowState);
                        Object objRememberedValue2 = composerImpl2.rememberedValue();
                        if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                            obj4 = objRememberedValue2;
                            WorkflowUiKt$$ExternalSyntheticLambda17 workflowUiKt$$ExternalSyntheticLambda18 = new WorkflowUiKt$$ExternalSyntheticLambda17((byte) 7);
                            workflowUiKt$$ExternalSyntheticLambda18.f$0 = function1;
                            workflowUiKt$$ExternalSyntheticLambda18.f$1 = workflowState;
                            VarHandle.storeStoreFence();
                            composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda18);
                            obj4 = workflowUiKt$$ExternalSyntheticLambda18;
                        }
                        obj4 = objRememberedValue2;
                        Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.m128heightInVpY3zN4$default(ImageKt.m44clickableoSLSa3U$default(modifierFillMaxWidth4, z5, null, null, (Function0) obj4, 14), 48.0f, 0.0f, 2), "vivo_gnss_dialog_cold_reset");
                        RowMeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(boxScopeInstance, vertical, composerImpl2, 54);
                        int iHashCode7 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope7 = composerImpl2.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier7 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierTestTag2);
                        composerImpl2.startReusableNode();
                        if (composerImpl2.inserting) {
                            composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                        } else {
                            composerImpl2.useNode();
                        }
                        Updater.m259setimpl(composerImpl2, rowMeasurePolicy4, composeUiNode$Companion$SetModifier$1);
                        Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope7, composeUiNode$Companion$SetModifier$2);
                        ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode7, composerImpl2, composeUiNode$Companion$SetModifier$3, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
                        Updater.m259setimpl(composerImpl2, modifierMaterializeModifier7, composeUiNode$Companion$SetModifier$4);
                        ComposerImpl composerImpl7 = composerImpl2;
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.vivo_gnss_action_cold_reset, composerImpl2), OffsetKt.m122paddingqDBjuR0$default(RowScope.weight$default(), 0.0f, 0.0f, 8.0f, 0.0f, 11), z9 ? ColorKt.Brand : j2, 0L, fontWeight, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).labelMedium, composerImpl7, 1572864, 0, 131000);
                        ComposerImpl composerImpl8 = composerImpl7;
                        Modifier modifierM39borderxT4_qwU2 = ImageKt.m39borderxT4_qwU(ImageKt.m38backgroundbw27NRU(SizeKt.m132size3ABfNKs(companion, 18.0f), z9 ? ColorKt.Brand : ColorKt.Canvas, roundedCornerShape), 1.2f, z9 ? ColorKt.Brand : ColorKt.Outline, roundedCornerShape);
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                        int iHashCode8 = Long.hashCode(composerImpl8.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope8 = composerImpl8.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier8 = AbsoluteAlignment.materializeModifier(composerImpl8, modifierM39borderxT4_qwU2);
                        composerImpl8.startReusableNode();
                        if (composerImpl8.inserting) {
                            composerImpl8.createNode(layoutNode$Companion$Constructor$1);
                        } else {
                            composerImpl8.useNode();
                        }
                        Updater.m259setimpl(composerImpl8, measurePolicyMaybeCachedBoxMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                        Updater.m259setimpl(composerImpl8, persistentCompositionLocalHashMapCurrentCompositionLocalScope8, composeUiNode$Companion$SetModifier$2);
                        ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode8, composerImpl8, composeUiNode$Companion$SetModifier$3, composerImpl8, ownerSnapshotObserver$onCommitAffectingLayout$1);
                        Updater.m259setimpl(composerImpl8, modifierMaterializeModifier8, composeUiNode$Companion$SetModifier$4);
                        if (z9) {
                            composerImpl8.startReplaceGroup(1203411770);
                            IconKt.m225Iconww6aTOc(androidx.compose.ui.geometry.SizeKt.getCheck(), null, SizeKt.m132size3ABfNKs(companion, 12.0f), ColorKt.OnBrand, composerImpl8, 3504, 0);
                            composerImpl3 = composerImpl8;
                            z2 = false;
                        } else {
                            z2 = false;
                            composerImpl8.startReplaceGroup(1080482758);
                            composerImpl3 = composerImpl8;
                        }
                        composerImpl3.end(z2);
                        z = true;
                        composerImpl3.end(true);
                        composerImpl3.end(true);
                        composerImpl = composerImpl3;
                    } else {
                        z = true;
                        z2 = false;
                        composerImpl5.startReplaceGroup(-99607958);
                        composerImpl = composerImpl5;
                    }
                    composerImpl.end(z2);
                    composerImpl.end(z);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeSixDigitCodeField((String) this.f$3, this.f$0, this.f$1, this.f$4, (Function0) this.f$5, this.f$2, (Composer) obj, Updater.updateChangedFlags(1));
                break;
        }
        return unit;
    }
}
