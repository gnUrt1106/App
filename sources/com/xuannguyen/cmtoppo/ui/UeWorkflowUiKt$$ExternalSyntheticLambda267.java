package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.core.ReversibleFlowCopy;
import com.xuannguyen.cmtoppo.core.ReversibleFlowUi;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda267 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ WorkflowState f$5;
    public /* synthetic */ boolean f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
        OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2;
        boolean z5;
        int i2;
        int i3;
        long j;
        boolean z6;
        boolean z7;
        int i4;
        ReversibleFlowCopy reversibleFlowCopyCopyFor;
        boolean z8 = this.f$0;
        boolean z9 = this.f$1;
        int i5 = this.f$2;
        boolean z10 = this.f$3;
        int i6 = this.f$4;
        WorkflowState workflowState = this.f$5;
        boolean z11 = this.f$6;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(SizeKt.fillMaxWidth(companion, 1.0f), z8 ? 10.0f : 4.0f, z8 ? 8.0f : 5.0f);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), Alignment.Companion.CenterVertically, composerImpl, 54);
            int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierM119paddingVpY3zN4);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetMeasurePolicy;
            Updater.m259setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$3);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$5 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Updater.m257initimpl(composerImpl, numValueOf, composeUiNode$Companion$SetModifier$5);
            OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$2 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
            Updater.m258reconcileimpl(composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$2);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$6 = ComposeUiNode.Companion.SetModifier;
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$6);
            if (z9) {
                composerImpl.startReplaceGroup(-1751545905);
                z = z11;
                z2 = z8;
                z3 = z9;
                Modifier modifierM38backgroundbw27NRU = ImageKt.m38backgroundbw27NRU(SizeKt.m132size3ABfNKs(companion, UeWorkflowUiKt.stepNumberSize(composerImpl)), ColorKt.SuccessContainer, RoundedCornerShapeKt.CircleShape);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                i = i5;
                int iHashCode2 = Long.hashCode(composerImpl.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl, modifierM38backgroundbw27NRU);
                composerImpl.startReusableNode();
                z4 = z10;
                if (composerImpl.inserting) {
                    composerImpl.createNode(layoutNode$Companion$Constructor$1);
                } else {
                    composerImpl.useNode();
                }
                Updater.m259setimpl(composerImpl, measurePolicyMaybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$3);
                Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$4);
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl, composeUiNode$Companion$SetModifier$5, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$2);
                Updater.m259setimpl(composerImpl, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$6);
                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$4;
                ownerSnapshotObserver$onCommitAffectingLayout$1 = ownerSnapshotObserver$onCommitAffectingLayout$2;
                composeUiNode$Companion$SetModifier$2 = composeUiNode$Companion$SetModifier$5;
                IconKt.m225Iconww6aTOc(androidx.compose.ui.geometry.SizeKt.getCheck(), null, SizeKt.m132size3ABfNKs(companion, 14.0f), ColorKt.Success, composerImpl, 3504, 0);
                composerImpl.end(true);
                composerImpl.end(false);
            } else {
                z = z11;
                z2 = z8;
                z3 = z9;
                i = i5;
                z4 = z10;
                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$4;
                ownerSnapshotObserver$onCommitAffectingLayout$1 = ownerSnapshotObserver$onCommitAffectingLayout$2;
                composeUiNode$Companion$SetModifier$2 = composeUiNode$Companion$SetModifier$5;
                if (z2) {
                    composerImpl.startReplaceGroup(-1751536051);
                    UeWorkflowUiKt.m687UeStepNumberRIQooxk(String.valueOf(i + 1), z4 ? ColorKt.Warning : ColorKt.Brand, ColorKt.CanvasSurface, composerImpl, 384, 0);
                    composerImpl.end(false);
                } else {
                    composerImpl.startReplaceGroup(-1751532369);
                    UeWorkflowUiKt.m687UeStepNumberRIQooxk(String.valueOf(i + 1), 0L, ColorKt.Muted, composerImpl, 384, 2);
                    composerImpl.end(false);
                }
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(1.0f), Alignment.Companion.Start, composerImpl, 6);
            int iHashCode3 = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl, layoutWeightElement);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            Updater.m259setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$3);
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$1);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl, composeUiNode$Companion$SetModifier$2, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$6);
            String strStringResource = DpKt.stringResource(i6, composerImpl);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            TextStyle textStyle = ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodyMedium;
            TextKt.m246TextNvy7gAk(strStringResource, null, z2 ? ColorKt.Ink : ColorKt.Muted, 0L, z2 ? FontWeight.SemiBold : FontWeight.Medium, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl, 0, 0, 131002);
            if (z2 && i == 1) {
                composerImpl.startReplaceGroup(375440765);
                RomProfile romProfile = workflowState.profile;
                ReversibleFlowUi reversibleFlowUi = workflowState.reversibleFlow;
                DeviceInfo deviceInfo = workflowState.device;
                romProfile.getClass();
                if (reversibleFlowUi != null && (reversibleFlowCopyCopyFor = reversibleFlowUi.copyFor(deviceInfo, romProfile)) != null) {
                    i4 = reversibleFlowCopyCopyFor.stage1SubRes;
                } else if (romProfile.getVivoRfUpgrade()) {
                    i4 = z ? R.string.ue_vivo_rf_revert_stage_1_sub : R.string.ue_vivo_rf_stage_1_sub;
                } else if (romProfile.getVivoSm31Stage2()) {
                    i4 = R.string.ue_vivo_sm31_stage_1_sub;
                } else if (romProfile.getVivoPreloadStage2()) {
                    i4 = R.string.ue_vivo_preload_stage2_stage_1_sub;
                } else if (romProfile.getVivoCnCamera()) {
                    i4 = R.string.ue_vivo_cn_camera_stage_1_sub;
                } else if (romProfile.getVivoZaloAudio()) {
                    i4 = R.string.ue_vivo_zalo_audio_stage_1_sub;
                } else if (romProfile.getVivoDeviceNotice()) {
                    i4 = R.string.ue_vivo_device_notice_stage_1_sub;
                } else if (romProfile.getVivoRegionSwitch()) {
                    i4 = R.string.ue_vivo_rs_stage_1_sub;
                } else if (romProfile.isVivo() && romProfile.getVivoDirection().equals("global_to_cn")) {
                    i4 = R.string.ue_vivo_inst_stage_1_sub_cn;
                } else {
                    i4 = romProfile.isVivo() ? R.string.ue_vivo_inst_stage_1_sub : R.string.ue_inst_stage_1_sub;
                }
                TextKt.m246TextNvy7gAk(DpKt.stringResource(i4, composerImpl), null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl, 384, 0, 131066);
                z5 = false;
            } else {
                z5 = false;
                composerImpl.startReplaceGroup(138060466);
            }
            composerImpl.end(z5);
            composerImpl.end(true);
            if (z3) {
                i2 = -1751480207;
                i3 = R.string.ue_inst_badge_done;
            } else if (z2 && z4) {
                i2 = -1751476941;
                i3 = R.string.ue_inst_paused_badge;
            } else if (z2) {
                i2 = -1751473932;
                i3 = R.string.ue_inst_badge_running;
            } else {
                i2 = -1751471023;
                i3 = R.string.ue_inst_badge_wait;
            }
            String strM = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl, i2, i3, composerImpl, z5);
            if (z3) {
                j = ColorKt.Success;
            } else if (z2 && z4) {
                j = ColorKt.Warning;
            } else {
                j = z2 ? ColorKt.Brand : ColorKt.Muted;
            }
            long j2 = j;
            if (z2) {
                composerImpl.startReplaceGroup(-1751453588);
                boolean z12 = ((Density) composerImpl.consume(CompositionLocalsKt.LocalDensity)).getFontScale() <= 1.3f;
                composerImpl.end(false);
                z6 = z12;
            } else {
                composerImpl.startReplaceGroup(1539501056);
                composerImpl.end(false);
                z6 = true;
            }
            if (z6) {
                composerImpl.startReplaceGroup(1539566446);
                TextKt.m246TextNvy7gAk(strM, null, j2, 0L, (z2 || z3) ? FontWeight.Bold : FontWeight.Medium, null, 0L, null, 0L, 0, false, 1, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).labelMedium.merge(WorkflowUiKt.Tabular), composerImpl, 0, 27648, 106426);
                z7 = false;
            } else {
                z7 = false;
                composerImpl.startReplaceGroup(1300378940);
            }
            composerImpl.end(z7);
            composerImpl.end(true);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
