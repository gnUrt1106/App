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
import com.xuannguyen.cmtoppo.core.VivoGnssUnifiedEvaluation;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda115 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ VivoGnssUnifiedEvaluation f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ WorkflowState f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ boolean f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier.Companion companion;
        long j;
        int i;
        boolean z;
        boolean z2;
        ComposerImpl composerImpl;
        Object obj3;
        boolean z3 = this.f$0;
        boolean z4 = this.f$1;
        VivoGnssUnifiedEvaluation vivoGnssUnifiedEvaluation = this.f$2;
        boolean z5 = this.f$3;
        Function1 function1 = this.f$4;
        WorkflowState workflowState = this.f$5;
        boolean z6 = this.f$6;
        boolean z7 = this.f$7;
        boolean z8 = this.f$8;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        ComposerImpl composerImpl2 = (ComposerImpl) composer;
        if (composerImpl2.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion2, 12.0f, 10.0f);
            Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_4 = OffsetKt.m123spacedBy0680j_4(8.0f);
            BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$SpacedAlignedM123spacedBy0680j_4, horizontal, composerImpl2, 6);
            int iHashCode = Long.hashCode(composerImpl2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl2, modifierM119paddingVpY3zN4);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl2.startReusableNode();
            if (composerImpl2.inserting) {
                composerImpl2.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl2.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
            Updater.m259setimpl(composerImpl2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Updater.m257initimpl(composerImpl2, numValueOf, composeUiNode$Companion$SetModifier$3);
            OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
            Updater.m258reconcileimpl(composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
            Updater.m259setimpl(composerImpl2, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion2, 1.0f);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), Alignment.Companion.Top, composerImpl2, 54);
            int iHashCode2 = Long.hashCode(composerImpl2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierFillMaxWidth);
            composerImpl2.startReusableNode();
            if (composerImpl2.inserting) {
                composerImpl2.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl2.useNode();
            }
            Updater.m259setimpl(composerImpl2, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl2, composeUiNode$Companion$SetModifier$3, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl2, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
            if (z6) {
                composerImpl2.startReplaceGroup(904205113);
                companion = companion2;
                IconKt.m225Iconww6aTOc(MathKt.getCheckCircle(), null, SizeKt.m132size3ABfNKs(OffsetKt.m122paddingqDBjuR0$default(companion2, 0.0f, 1.0f, 0.0f, 0.0f, 13), 18.0f), ColorKt.Success, composerImpl2, 3504, 0);
                composerImpl2.end(false);
            } else {
                companion = companion2;
                composerImpl2.startReplaceGroup(904624791);
                UeWorkflowUiKt.RadioDot(z4, z7, composerImpl2, 0);
                composerImpl2.end(false);
            }
            Modifier modifierWeight$default = RowScope.weight$default();
            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(2.0f), horizontal, composerImpl2, 6);
            int iHashCode3 = Long.hashCode(composerImpl2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierWeight$default);
            composerImpl2.startReusableNode();
            if (composerImpl2.inserting) {
                composerImpl2.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl2.useNode();
            }
            Updater.m259setimpl(composerImpl2, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl2, composeUiNode$Companion$SetModifier$3, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl2, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
            BoxScopeInstance boxScopeInstance = OffsetKt.SpaceBetween;
            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
            RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(boxScopeInstance, vertical, composerImpl2, 54);
            int iHashCode4 = Long.hashCode(composerImpl2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierFillMaxWidth2);
            composerImpl2.startReusableNode();
            if (composerImpl2.inserting) {
                composerImpl2.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl2.useNode();
            }
            Updater.m259setimpl(composerImpl2, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode4, composerImpl2, composeUiNode$Companion$SetModifier$3, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl2, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$4);
            String strStringResource = DpKt.stringResource(R.string.vivo_gnss_method_deep_title, composerImpl2);
            Modifier modifierM122paddingqDBjuR0$default = OffsetKt.m122paddingqDBjuR0$default(RowScope.weight$default(), 0.0f, 0.0f, 8.0f, 0.0f, 11);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            TextStyle textStyle = ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).labelLarge;
            FontWeight fontWeight = FontWeight.SemiBold;
            TextKt.m246TextNvy7gAk(strStringResource, modifierM122paddingqDBjuR0$default, (z5 || z6) ? ColorKt.Ink : ColorKt.Muted, 0L, fontWeight, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl2, 1572864, 0, 131000);
            boolean z9 = vivoGnssUnifiedEvaluation.deepV3UpgradeAvailable;
            boolean z10 = vivoGnssUnifiedEvaluation.deepActive;
            int i2 = R.string.vivo_gnss_method_deep_tag;
            if (!z9) {
                if (z10) {
                    i2 = R.string.vivo_gnss_method_tag_active;
                } else if (z8) {
                    i2 = R.string.vivo_gnss_method_deep_bundled_tag;
                }
            }
            String strStringResource2 = DpKt.stringResource(i2, composerImpl2);
            TextStyle textStyleMerge = ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).labelSmall.merge(WorkflowUiKt.Tabular);
            if (z10 && !z9) {
                j = ColorKt.Success;
            } else if (z5) {
                j = z4 ? ColorKt.Brand : ColorKt.Ink;
            } else {
                j = ColorKt.Muted;
            }
            TextKt.m246TextNvy7gAk(strStringResource2, null, j, 0L, fontWeight, null, 0L, null, 0L, 0, false, 1, 0, textStyleMerge, composerImpl2, 1572864, 27648, 106426);
            composerImpl2.end(true);
            if (z6) {
                i = R.string.vivo_gnss_method_bundled_rf_active;
            } else if (z9) {
                i = R.string.vivo_gnss_method_bundled_rf_v3_hint;
            } else {
                i = z8 ? R.string.vivo_gnss_method_bundled_rf_hint : R.string.vivo_gnss_method_deep_desc;
            }
            TextKt.m246TextNvy7gAk(DpKt.stringResource(i, composerImpl2), null, z6 ? ColorKt.Success : ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl2, 0, 0, 131066);
            composerImpl2.end(true);
            composerImpl2.end(true);
            if (z3 && z4 && z10) {
                composerImpl2.startReplaceGroup(-964715307);
                KitKt.Hairline(null, composerImpl2, 0);
                Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                boolean zChanged = composerImpl2.changed(function1) | composerImpl2.changedInstance(workflowState);
                Object objRememberedValue = composerImpl2.rememberedValue();
                if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                    obj3 = objRememberedValue;
                    WorkflowUiKt$$ExternalSyntheticLambda17 workflowUiKt$$ExternalSyntheticLambda17 = new WorkflowUiKt$$ExternalSyntheticLambda17((byte) 8);
                    workflowUiKt$$ExternalSyntheticLambda17.f$0 = function1;
                    workflowUiKt$$ExternalSyntheticLambda17.f$1 = workflowState;
                    VarHandle.storeStoreFence();
                    composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda17);
                    obj3 = workflowUiKt$$ExternalSyntheticLambda17;
                }
                obj3 = objRememberedValue;
                Modifier.Companion companion3 = companion;
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m128heightInVpY3zN4$default(ImageKt.m44clickableoSLSa3U$default(modifierFillMaxWidth3, z5, null, null, (Function0) obj3, 14), 48.0f, 0.0f, 2), "vivo_gnss_deep_revert_toggle");
                RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(boxScopeInstance, vertical, composerImpl2, 54);
                int iHashCode5 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = composerImpl2.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier5 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierTestTag);
                composerImpl2.startReusableNode();
                if (composerImpl2.inserting) {
                    composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                } else {
                    composerImpl2.useNode();
                }
                Updater.m259setimpl(composerImpl2, rowMeasurePolicy3, composeUiNode$Companion$SetModifier$1);
                Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, composeUiNode$Companion$SetModifier$2);
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode5, composerImpl2, composeUiNode$Companion$SetModifier$3, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
                Updater.m259setimpl(composerImpl2, modifierMaterializeModifier5, composeUiNode$Companion$SetModifier$4);
                String strStringResource3 = DpKt.stringResource(R.string.vivo_gnss_method_deep_revert_opt, composerImpl2);
                Modifier modifierM122paddingqDBjuR0$default2 = OffsetKt.m122paddingqDBjuR0$default(RowScope.weight$default(), 0.0f, 0.0f, 8.0f, 0.0f, 11);
                TextStyle textStyle2 = ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).labelMedium;
                boolean z11 = workflowState.vivoGnssDeepRevert;
                TextKt.m246TextNvy7gAk(strStringResource3, modifierM122paddingqDBjuR0$default2, z11 ? ColorKt.Brand : ColorKt.Muted, 0L, fontWeight, null, 0L, null, 0L, 0, false, 0, 0, textStyle2, composerImpl2, 1572864, 0, 131000);
                ComposerImpl composerImpl3 = composerImpl2;
                Modifier modifierM132size3ABfNKs = SizeKt.m132size3ABfNKs(companion3, 18.0f);
                long j2 = z11 ? ColorKt.Brand : ColorKt.Canvas;
                RoundedCornerShape roundedCornerShape = ShapeKt.TagShape;
                Modifier modifierM39borderxT4_qwU = ImageKt.m39borderxT4_qwU(ImageKt.m38backgroundbw27NRU(modifierM132size3ABfNKs, j2, roundedCornerShape), 1.2f, z11 ? ColorKt.Brand : ColorKt.Outline, roundedCornerShape);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                int iHashCode6 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope6 = composerImpl3.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier6 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierM39borderxT4_qwU);
                composerImpl3.startReusableNode();
                if (composerImpl3.inserting) {
                    composerImpl3.createNode(layoutNode$Companion$Constructor$1);
                } else {
                    composerImpl3.useNode();
                }
                Updater.m259setimpl(composerImpl3, measurePolicyMaybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope6, composeUiNode$Companion$SetModifier$2);
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode6, composerImpl3, composeUiNode$Companion$SetModifier$3, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$1);
                Updater.m259setimpl(composerImpl3, modifierMaterializeModifier6, composeUiNode$Companion$SetModifier$4);
                if (z11) {
                    composerImpl3.startReplaceGroup(-464254372);
                    IconKt.m225Iconww6aTOc(androidx.compose.ui.geometry.SizeKt.getCheck(), null, SizeKt.m132size3ABfNKs(companion3, 12.0f), ColorKt.OnBrand, composerImpl3, 3504, 0);
                    z = false;
                } else {
                    z = false;
                    composerImpl3.startReplaceGroup(-596168796);
                }
                composerImpl3.end(z);
                z2 = true;
                composerImpl3.end(true);
                composerImpl3.end(true);
                composerImpl = composerImpl3;
            } else {
                ComposerImpl composerImpl4 = composerImpl2;
                z = false;
                z2 = true;
                composerImpl4.startReplaceGroup(-1094403745);
                composerImpl = composerImpl4;
            }
            composerImpl.end(z);
            composerImpl.end(z2);
        } else {
            composerImpl2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
