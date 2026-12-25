package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ReversibleFlowSession;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda211 implements Function2 {
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ State f$7;
    public /* synthetic */ List f$8;
    public /* synthetic */ int f$9;

    /* JADX WARN: Code duplicated, block: B:118:0x03b1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        WorkflowState workflowState;
        ?? r6;
        boolean z;
        boolean z2;
        int i;
        WorkflowState workflowState2 = this.f$0;
        boolean z3 = this.f$1;
        Function1 function1 = this.f$2;
        boolean z4 = this.f$3;
        String str = this.f$4;
        int i2 = this.f$5;
        boolean z5 = this.f$6;
        State state = this.f$7;
        List list = this.f$8;
        int i3 = this.f$9;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion, 16.0f, 15.0f);
            Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_4 = OffsetKt.m123spacedBy0680j_4(11.0f);
            BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$SpacedAlignedM123spacedBy0680j_4, horizontal, composerImpl, 6);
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
            BoxScopeInstance boxScopeInstance = OffsetKt.SpaceBetween;
            Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_5 = OffsetKt.m123spacedBy0680j_4(6.0f);
            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
            WorkflowUiKt$$ExternalSyntheticLambda308 workflowUiKt$$ExternalSyntheticLambda308 = new WorkflowUiKt$$ExternalSyntheticLambda308((byte) 2);
            workflowUiKt$$ExternalSyntheticLambda308.f$0 = z4;
            workflowUiKt$$ExternalSyntheticLambda308.f$1 = workflowState2;
            workflowUiKt$$ExternalSyntheticLambda308.f$2 = str;
            VarHandle.storeStoreFence();
            OffsetKt.FlowRow(modifierFillMaxWidth, boxScopeInstance, arrangement$SpacedAlignedM123spacedBy0680j_5, vertical, 0, 0, Thread_jvmKt.rememberComposableLambda(901469551, workflowUiKt$$ExternalSyntheticLambda308, composerImpl), composerImpl, 1576374, 48);
            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(4.0f), horizontal, composerImpl, 6);
            int i4 = i3;
            int iHashCode2 = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl, modifierFillMaxWidth2);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            Updater.m259setimpl(composerImpl, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
            String str2 = i2 + "%";
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            TextKt.m246TextNvy7gAk(str2, TestTagKt.testTag(companion, "ue_install_percent"), z4 ? ColorKt.Warning : ColorKt.Ink, 0L, FontWeight.Bold, null, 0L, null, 0L, 0, false, 1, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).headlineLarge.merge(WorkflowUiKt.Tabular), composerImpl, 1572912, 27648, 106424);
            int i5 = R.string.ue_vivo_rf_revert_duration_range;
            if (z5) {
                if (!z3) {
                    i5 = R.string.ue_vivo_gnss_deep_duration_range;
                }
                workflowState = workflowState2;
            } else {
                workflowState = workflowState2;
                RomProfile romProfile = workflowState.profile;
                if (romProfile.getVivoRfUpgrade()) {
                    if (!z3) {
                        i5 = R.string.ue_vivo_rf_duration_range;
                    }
                } else if (romProfile.getVivoSm31Stage2()) {
                    i5 = R.string.ue_vivo_sm31_duration_range;
                } else if (romProfile.getVivoPreloadStage2()) {
                    i5 = R.string.ue_vivo_preload_stage2_duration_range;
                } else if (romProfile.getVivoCnCamera()) {
                    i5 = R.string.ue_vivo_cn_camera_duration_range;
                } else if (romProfile.getVivoZaloAudio()) {
                    i5 = R.string.ue_vivo_zalo_audio_duration_range;
                } else if (romProfile.getVivoDeviceNotice()) {
                    i5 = R.string.ue_vivo_device_notice_duration_range;
                } else {
                    i5 = romProfile.getVivoRegionSwitch() ? R.string.ue_vivo_rs_duration_range : R.string.ue_inst_duration_range;
                }
            }
            TextKt.m246TextNvy7gAk(DpKt.stringResource(i5, composerImpl), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl, 384, 0, 131066);
            composerImpl.end(true);
            Modifier modifierM126height3ABfNKs = SizeKt.m126height3ABfNKs(SizeKt.fillMaxWidth(companion, 1.0f), 6.0f);
            long j = ColorKt.Separator;
            RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
            Modifier modifierM38backgroundbw27NRU = ImageKt.m38backgroundbw27NRU(modifierM126height3ABfNKs, j, roundedCornerShape);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode3 = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl, modifierM38backgroundbw27NRU);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            Updater.m259setimpl(composerImpl, measurePolicyMaybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
            BoxKt.Box(ImageKt.m38backgroundbw27NRU(SizeKt.fillMaxHeight(SizeKt.fillMaxWidth(companion, ((Number) state.getValue()).floatValue()), 1.0f), z4 ? ColorKt.Warning : ColorKt.Brand, roundedCornerShape), composerImpl, 0);
            composerImpl.end(true);
            KitKt.Hairline(null, composerImpl, 0);
            Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
            ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(5.0f), horizontal, composerImpl, 6);
            int iHashCode4 = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl, modifierFillMaxWidth3);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            Updater.m259setimpl(composerImpl, columnMeasurePolicy3, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode4, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$4);
            composerImpl.startReplaceGroup(-145421229);
            int i6 = 0;
            for (Object obj3 : list) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    UnsignedKt.throwIndexOverflow();
                    throw null;
                }
                int iIntValue2 = ((Number) obj3).intValue();
                int i8 = i4;
                boolean z6 = i6 < i8;
                boolean z7 = i6 == i8;
                long j2 = (z7 && z4) ? ColorKt.WarningContainer : z7 ? ColorKt.BrandContainer : Color.Transparent;
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "ue_stage_" + i6);
                RoundedCornerShape roundedCornerShape2 = ShapeKt.ControlShape;
                UeWorkflowUiKt$$ExternalSyntheticLambda267 ueWorkflowUiKt$$ExternalSyntheticLambda267 = new UeWorkflowUiKt$$ExternalSyntheticLambda267();
                ueWorkflowUiKt$$ExternalSyntheticLambda267.f$0 = z7;
                ueWorkflowUiKt$$ExternalSyntheticLambda267.f$1 = z6;
                ueWorkflowUiKt$$ExternalSyntheticLambda267.f$2 = i6;
                ueWorkflowUiKt$$ExternalSyntheticLambda267.f$3 = z4;
                ueWorkflowUiKt$$ExternalSyntheticLambda267.f$4 = iIntValue2;
                ueWorkflowUiKt$$ExternalSyntheticLambda267.f$5 = workflowState;
                ueWorkflowUiKt$$ExternalSyntheticLambda267.f$6 = z3;
                VarHandle.storeStoreFence();
                SurfaceKt.m242SurfaceT9BRK9s(modifierTestTag, roundedCornerShape2, j2, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-1683733942, ueWorkflowUiKt$$ExternalSyntheticLambda267, composerImpl), composerImpl, 12582912, 120);
                i6 = i7;
                i4 = i8;
            }
            composerImpl.end(false);
            composerImpl.end(true);
            RomProfile romProfile2 = workflowState.profile;
            List list2 = workflowState.vivoRfLiveLogs;
            if (!romProfile2.getVivoRfUpgrade() || z3 || (workflowState.vivoRfPendingPrompt == null && workflowState.vivoRfChatMessages.isEmpty() && !workflowState.vivoRfAiDiagRunning && StringsKt.isBlank(workflowState.vivoRfAiDiagId))) {
                r6 = 0;
                composerImpl.startReplaceGroup(-217959378);
            } else {
                composerImpl.startReplaceGroup(22106823);
                r6 = 0;
                UeWorkflowUiKt.UeVivoRfInteractiveChatCard(workflowState, function1, composerImpl, 0);
            }
            composerImpl.end(r6);
            if (!romProfile2.getVivoRfUpgrade() || list2.isEmpty()) {
                composerImpl.startReplaceGroup(-217959378);
            } else {
                composerImpl.startReplaceGroup(22296481);
                UeWorkflowUiKt.UeVivoRfLiveLogFeed(list2, z3, composerImpl, r6);
            }
            composerImpl.end(r6);
            if (z4 || workflowState.flashElapsed < 600) {
                z = false;
                composerImpl.startReplaceGroup(-217959378);
            } else {
                composerImpl.startReplaceGroup(22488991);
                if (!romProfile2.getVivoRfUpgrade() || z3) {
                    i = R.string.ue_inst_long_reassure;
                } else {
                    Map map = ReversibleFlowSession.BUILTIN_BOM_CAL_PLANS;
                    if (SimUpgrade.isDeepGnssFlow(romProfile2)) {
                        i = R.string.ue_inst_long_reassure;
                    } else {
                        i = R.string.ue_vivo_rf_long_reassure;
                    }
                }
                Modifier modifierFillMaxWidth4 = SizeKt.fillMaxWidth(companion, 1.0f);
                RoundedCornerShape roundedCornerShape3 = ShapeKt.ControlShape;
                long j3 = ColorKt.Canvas;
                UeWorkflowUiKt$$ExternalSyntheticLambda232 ueWorkflowUiKt$$ExternalSyntheticLambda232 = new UeWorkflowUiKt$$ExternalSyntheticLambda232((byte) 6);
                ueWorkflowUiKt$$ExternalSyntheticLambda232.f$0 = i;
                VarHandle.storeStoreFence();
                SurfaceKt.m242SurfaceT9BRK9s(modifierFillMaxWidth4, roundedCornerShape3, j3, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-1209147578, ueWorkflowUiKt$$ExternalSyntheticLambda232, composerImpl), composerImpl, 12583302, 120);
                z = false;
            }
            composerImpl.end(z);
            if (workflowState.receiptWarning) {
                composerImpl.startReplaceGroup(23381667);
                KitKt.m676Notice3IgeMak(DpKt.stringResource(R.string.ue_receipt_warning, composerImpl), ColorKt.Danger, TestTagKt.testTag(companion, "ue_receipt_warning"), composerImpl, 432, 0);
                z2 = false;
            } else {
                z2 = false;
                composerImpl.startReplaceGroup(-217959378);
            }
            composerImpl.end(z2);
            composerImpl.end(true);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
