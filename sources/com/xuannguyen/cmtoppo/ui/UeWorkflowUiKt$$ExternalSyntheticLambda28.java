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
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda11;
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
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda28 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ WorkflowState f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ VivoGnssUnifiedEvaluation f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1;
        boolean z2;
        boolean z3;
        Object obj3;
        boolean z4;
        Object obj4;
        boolean z5 = this.f$0;
        boolean z6 = this.f$1;
        Function1 function1 = this.f$2;
        WorkflowState workflowState = this.f$3;
        Function0 function0 = this.f$4;
        Function1 function2 = this.f$5;
        boolean z7 = this.f$6;
        boolean z8 = this.f$7.tier1Active;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion, 14.0f, 12.0f);
            Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_4 = OffsetKt.m123spacedBy0680j_4(8.0f);
            BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$SpacedAlignedM123spacedBy0680j_4, horizontal, composerImpl, 6);
            int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierM119paddingVpY3zN4);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$2);
            } else {
                composerImpl.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
            Updater.m259setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Updater.m257initimpl(composerImpl, numValueOf, composeUiNode$Companion$SetModifier$3);
            OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
            Updater.m258reconcileimpl(composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), Alignment.Companion.Top, composerImpl, 54);
            int iHashCode2 = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl, modifierFillMaxWidth);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$2);
            } else {
                composerImpl.useNode();
            }
            Updater.m259setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
            if (z7) {
                composerImpl.startReplaceGroup(1903336085);
                z = false;
                UeWorkflowUiKt.RadioDot(z5, !z6, composerImpl, 0);
            } else {
                z = false;
                composerImpl.startReplaceGroup(1760517504);
            }
            composerImpl.end(z);
            Modifier modifierWeight$default = RowScope.weight$default();
            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(3.0f), horizontal, composerImpl, 6);
            int iHashCode3 = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl, modifierWeight$default);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$2);
            } else {
                composerImpl.useNode();
            }
            Updater.m259setimpl(composerImpl, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
            BoxScopeInstance boxScopeInstance = OffsetKt.SpaceBetween;
            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
            RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(boxScopeInstance, vertical, composerImpl, 54);
            int iHashCode4 = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl, modifierFillMaxWidth2);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$2;
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$2;
                composerImpl.useNode();
            }
            Updater.m259setimpl(composerImpl, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode4, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$4);
            String strStringResource = DpKt.stringResource(R.string.vivo_gnss_method_quick_title, composerImpl);
            Modifier modifierM122paddingqDBjuR0$default = OffsetKt.m122paddingqDBjuR0$default(RowScope.weight$default(), 0.0f, 0.0f, 8.0f, 0.0f, 11);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            TextStyle textStyle = ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).labelLarge;
            FontWeight fontWeight = FontWeight.SemiBold;
            long j = ColorKt.Ink;
            TextKt.m246TextNvy7gAk(strStringResource, modifierM122paddingqDBjuR0$default, j, 0L, fontWeight, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl, 1573248, 0, 131000);
            String strStringResource2 = DpKt.stringResource(z8 ? R.string.vivo_gnss_method_tag_active : R.string.vivo_gnss_method_quick_tag, composerImpl);
            TextStyle textStyleMerge = ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).labelSmall.merge(WorkflowUiKt.Tabular);
            if (z8) {
                j = ColorKt.Success;
            } else if (z5) {
                j = ColorKt.Brand;
            }
            TextKt.m246TextNvy7gAk(strStringResource2, null, j, 0L, fontWeight, null, 0L, null, 0L, 0, false, 1, 0, textStyleMerge, composerImpl, 1572864, 27648, 106426);
            composerImpl.end(true);
            String strStringResource3 = DpKt.stringResource(R.string.vivo_gnss_method_quick_desc, composerImpl);
            TextStyle textStyle2 = ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall;
            long j2 = ColorKt.Muted;
            TextKt.m246TextNvy7gAk(strStringResource3, null, j2, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle2, composerImpl, 384, 0, 131066);
            composerImpl.end(true);
            composerImpl.end(true);
            if (z5) {
                composerImpl.startReplaceGroup(165691985);
                KitKt.Hairline(null, composerImpl, 0);
                Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                boolean z9 = !z6;
                boolean zChanged = composerImpl.changed(function1) | composerImpl.changedInstance(workflowState);
                Object objRememberedValue = composerImpl.rememberedValue();
                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                if (zChanged || objRememberedValue == neverEqualPolicy) {
                    obj3 = objRememberedValue;
                    WorkflowUiKt$$ExternalSyntheticLambda17 workflowUiKt$$ExternalSyntheticLambda17 = new WorkflowUiKt$$ExternalSyntheticLambda17((byte) 10);
                    workflowUiKt$$ExternalSyntheticLambda17.f$0 = function1;
                    workflowUiKt$$ExternalSyntheticLambda17.f$1 = workflowState;
                    VarHandle.storeStoreFence();
                    composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda17);
                    obj3 = workflowUiKt$$ExternalSyntheticLambda17;
                }
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m128heightInVpY3zN4$default(ImageKt.m44clickableoSLSa3U$default(modifierFillMaxWidth3, z9, null, null, (Function0) obj3, 14), 48.0f, 0.0f, 2), "vivo_gnss_dialog_isolate_car_gps");
                RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(boxScopeInstance, vertical, composerImpl, 54);
                int iHashCode5 = Long.hashCode(composerImpl.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = composerImpl.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier5 = AbsoluteAlignment.materializeModifier(composerImpl, modifierTestTag);
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.createNode(layoutNode$Companion$Constructor$1);
                } else {
                    composerImpl.useNode();
                }
                Updater.m259setimpl(composerImpl, rowMeasurePolicy3, composeUiNode$Companion$SetModifier$1);
                Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, composeUiNode$Companion$SetModifier$2);
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode5, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                Updater.m259setimpl(composerImpl, modifierMaterializeModifier5, composeUiNode$Companion$SetModifier$4);
                String strStringResource4 = DpKt.stringResource(R.string.vivo_gnss_action_isolate_car_gps, composerImpl);
                Modifier modifierM122paddingqDBjuR0$default2 = OffsetKt.m122paddingqDBjuR0$default(RowScope.weight$default(), 0.0f, 0.0f, 8.0f, 0.0f, 11);
                TextStyle textStyle3 = ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).labelMedium;
                boolean z10 = workflowState.vivoGnssIsolateCarGps;
                TextKt.m246TextNvy7gAk(strStringResource4, modifierM122paddingqDBjuR0$default2, z10 ? ColorKt.Brand : j2, 0L, fontWeight, null, 0L, null, 0L, 0, false, 0, 0, textStyle3, composerImpl, 1572864, 0, 131000);
                Modifier modifierM132size3ABfNKs = SizeKt.m132size3ABfNKs(companion, 18.0f);
                long j3 = z10 ? ColorKt.Brand : ColorKt.Canvas;
                RoundedCornerShape roundedCornerShape = ShapeKt.TagShape;
                Modifier modifierM39borderxT4_qwU = ImageKt.m39borderxT4_qwU(ImageKt.m38backgroundbw27NRU(modifierM132size3ABfNKs, j3, roundedCornerShape), 1.2f, z10 ? ColorKt.Brand : ColorKt.Outline, roundedCornerShape);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                int iHashCode6 = Long.hashCode(composerImpl.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope6 = composerImpl.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier6 = AbsoluteAlignment.materializeModifier(composerImpl, modifierM39borderxT4_qwU);
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.createNode(layoutNode$Companion$Constructor$1);
                } else {
                    composerImpl.useNode();
                }
                Updater.m259setimpl(composerImpl, measurePolicyMaybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope6, composeUiNode$Companion$SetModifier$2);
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode6, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                Updater.m259setimpl(composerImpl, modifierMaterializeModifier6, composeUiNode$Companion$SetModifier$4);
                if (z10) {
                    composerImpl.startReplaceGroup(1503462925);
                    IconKt.m225Iconww6aTOc(androidx.compose.ui.geometry.SizeKt.getCheck(), null, SizeKt.m132size3ABfNKs(companion, 12.0f), ColorKt.OnBrand, composerImpl, 3504, 0);
                    z4 = false;
                } else {
                    z4 = false;
                    composerImpl.startReplaceGroup(1356725665);
                }
                composerImpl.end(z4);
                composerImpl.end(true);
                composerImpl.end(true);
                Modifier modifierFillMaxWidth4 = SizeKt.fillMaxWidth(companion, 1.0f);
                boolean zChangedInstance = composerImpl.changedInstance(workflowState) | composerImpl.changed(function0) | composerImpl.changed(function2) | composerImpl.changed(function1);
                Object objRememberedValue2 = composerImpl.rememberedValue();
                if (zChangedInstance || objRememberedValue2 == neverEqualPolicy) {
                    obj4 = objRememberedValue2;
                    JobStore$$ExternalSyntheticLambda11 jobStore$$ExternalSyntheticLambda11 = new JobStore$$ExternalSyntheticLambda11((byte) 9);
                    jobStore$$ExternalSyntheticLambda11.f$0 = workflowState;
                    jobStore$$ExternalSyntheticLambda11.f$3 = function0;
                    jobStore$$ExternalSyntheticLambda11.f$1 = function2;
                    jobStore$$ExternalSyntheticLambda11.f$2 = function1;
                    VarHandle.storeStoreFence();
                    composerImpl.updateRememberedValue(jobStore$$ExternalSyntheticLambda11);
                    obj4 = jobStore$$ExternalSyntheticLambda11;
                }
                obj4 = objRememberedValue2;
                Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.m128heightInVpY3zN4$default(ImageKt.m44clickableoSLSa3U$default(modifierFillMaxWidth4, z9, null, null, (Function0) obj4, 14), 48.0f, 0.0f, 2), "vivo_gnss_dialog_cold_reset");
                RowMeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(boxScopeInstance, vertical, composerImpl, 54);
                int iHashCode7 = Long.hashCode(composerImpl.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope7 = composerImpl.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier7 = AbsoluteAlignment.materializeModifier(composerImpl, modifierTestTag2);
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.createNode(layoutNode$Companion$Constructor$1);
                } else {
                    composerImpl.useNode();
                }
                Updater.m259setimpl(composerImpl, rowMeasurePolicy4, composeUiNode$Companion$SetModifier$1);
                Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope7, composeUiNode$Companion$SetModifier$2);
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode7, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                Updater.m259setimpl(composerImpl, modifierMaterializeModifier7, composeUiNode$Companion$SetModifier$4);
                TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.vivo_gnss_action_cold_reset, composerImpl), null, !z6 ? ColorKt.Brand : j2, 0L, fontWeight, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).labelMedium, composerImpl, 1572864, 0, 131002);
                TextKt.m246TextNvy7gAk("›", null, !z6 ? ColorKt.Brand : j2, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).labelLarge, composerImpl, 6, 0, 131066);
                z2 = true;
                composerImpl.end(true);
                z3 = false;
            } else {
                z2 = true;
                z3 = false;
                composerImpl.startReplaceGroup(20757468);
            }
            composerImpl.end(z3);
            composerImpl.end(z2);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
