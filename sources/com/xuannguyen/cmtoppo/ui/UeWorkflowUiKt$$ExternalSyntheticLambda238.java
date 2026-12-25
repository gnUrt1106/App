package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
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
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.core.ReversibleFlowCopy;
import com.xuannguyen.cmtoppo.core.ReversibleFlowUi;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda238 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ WorkflowState f$2;
    public /* synthetic */ UeCompletionSpec f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ MutableState f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        WorkflowState workflowState;
        UeCompletionSpec ueCompletionSpec;
        int i;
        RoundedCornerShape roundedCornerShape;
        UeCompletionSpec ueCompletionSpec2;
        String str;
        boolean z2;
        boolean z3;
        boolean z4;
        String strStringResource;
        int i2;
        int i3;
        boolean z5 = this.f$0;
        int i4 = this.f$1;
        WorkflowState workflowState2 = this.f$2;
        UeCompletionSpec ueCompletionSpec3 = this.f$3;
        int i5 = this.f$4;
        MutableState mutableState = this.f$5;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        BiasAlignment biasAlignment = Alignment.Companion.Center;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(SizeKt.fillMaxWidth(companion, 1.0f), 18.0f, 22.0f);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(11.0f), Alignment.Companion.CenterHorizontally, composerImpl, 54);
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
            if (z5) {
                z = z5;
                workflowState = workflowState2;
                ueCompletionSpec = ueCompletionSpec3;
                i = i5;
                if (i4 > 0) {
                    composerImpl.startReplaceGroup(-1168843218);
                    Modifier modifierM132size3ABfNKs = SizeKt.m132size3ABfNKs(companion, 60.0f);
                    long j = ColorKt.BrandContainer;
                    roundedCornerShape = RoundedCornerShapeKt.CircleShape;
                    Modifier modifierTestTag = TestTagKt.testTag(ImageKt.m38backgroundbw27NRU(modifierM132size3ABfNKs, j, roundedCornerShape), "ue_reboot_countdown");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                    int iHashCode2 = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl, modifierTestTag);
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    Updater.m259setimpl(composerImpl, measurePolicyMaybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
                    TextKt.m246TextNvy7gAk(i4 + "s", null, ColorKt.Brand, 0L, FontWeight.Bold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).titleLarge.merge(WorkflowUiKt.Tabular), composerImpl, 1573248, 0, 131002);
                    composerImpl.end(true);
                    composerImpl.end(false);
                } else {
                    composerImpl.startReplaceGroup(-1168822939);
                    Modifier modifierM132size3ABfNKs2 = SizeKt.m132size3ABfNKs(companion, 60.0f);
                    long j2 = ColorKt.WarningContainer;
                    roundedCornerShape = RoundedCornerShapeKt.CircleShape;
                    Modifier modifierM38backgroundbw27NRU = ImageKt.m38backgroundbw27NRU(modifierM132size3ABfNKs2, j2, roundedCornerShape);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                    int iHashCode3 = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl, modifierM38backgroundbw27NRU);
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    Updater.m259setimpl(composerImpl, measurePolicyMaybeCachedBoxMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
                    IconKt.m225Iconww6aTOc(MathKt.getErrorOutline(), null, SizeKt.m132size3ABfNKs(companion, 30.0f), ColorKt.Warning, composerImpl, 3504, 0);
                    composerImpl.end(true);
                    composerImpl.end(false);
                }
            } else {
                z = z5;
                composerImpl.startReplaceGroup(-1168855873);
                Modifier modifierM132size3ABfNKs3 = SizeKt.m132size3ABfNKs(companion, 60.0f);
                ueCompletionSpec = ueCompletionSpec3;
                i = i5;
                long j3 = ColorKt.BrandContainer;
                roundedCornerShape = RoundedCornerShapeKt.CircleShape;
                Modifier modifierM38backgroundbw27NRU2 = ImageKt.m38backgroundbw27NRU(modifierM132size3ABfNKs3, j3, roundedCornerShape);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                workflowState = workflowState2;
                int iHashCode4 = Long.hashCode(composerImpl.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl, modifierM38backgroundbw27NRU2);
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.createNode(layoutNode$Companion$Constructor$1);
                } else {
                    composerImpl.useNode();
                }
                Updater.m259setimpl(composerImpl, measurePolicyMaybeCachedBoxMeasurePolicy3, composeUiNode$Companion$SetModifier$1);
                Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$2);
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode4, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                Updater.m259setimpl(composerImpl, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$4);
                IconKt.m225Iconww6aTOc(MathKt.getRestartAlt(), null, SizeKt.m132size3ABfNKs(companion, 30.0f), ColorKt.Brand, composerImpl, 3504, 0);
                composerImpl.end(true);
                composerImpl.end(false);
            }
            RoundedCornerShape roundedCornerShape2 = roundedCornerShape;
            WorkflowState workflowState3 = workflowState;
            boolean z6 = workflowState3.wipe;
            DeviceInfo deviceInfo = workflowState3.device;
            ReversibleFlowUi reversibleFlowUi = workflowState3.reversibleFlow;
            RomProfile romProfile = workflowState3.profile;
            long j4 = z6 ? ColorKt.WarningContainer : ColorKt.SuccessContainer;
            WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda52 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 9);
            workflowUiKt$$ExternalSyntheticLambda52.f$0 = workflowState3;
            VarHandle.storeStoreFence();
            SurfaceKt.m242SurfaceT9BRK9s(null, roundedCornerShape2, j4, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-1769147988, workflowUiKt$$ExternalSyntheticLambda52, composerImpl), composerImpl, 12582912, 121);
            if (z) {
                composerImpl.startReplaceGroup(-1871540026);
                ueCompletionSpec2 = ueCompletionSpec;
                String strStringResource2 = DpKt.stringResource(ueCompletionSpec2.titleRes.intValue(), composerImpl);
                composerImpl.end(false);
                str = strStringResource2;
            } else {
                composerImpl.startReplaceGroup(-1872594863);
                ReversibleFlowCopy reversibleFlowCopyCopyFor = reversibleFlowUi.copyFor(deviceInfo, romProfile);
                if (reversibleFlowCopyCopyFor != null) {
                    composerImpl.startReplaceGroup(-1168779596);
                    strStringResource = DpKt.stringResource(reversibleFlowCopyCopyFor.doneHeroRes, composerImpl);
                    z4 = false;
                    composerImpl.end(false);
                } else {
                    z4 = false;
                    if (romProfile.getVivoSm31Stage2()) {
                        i2 = -1168776247;
                        i3 = R.string.ue_vivo_sm31_done_hero_recorded;
                    } else if (romProfile.getVivoPreloadStage2()) {
                        i2 = -1168772141;
                        i3 = R.string.ue_vivo_preload_stage2_done_hero_recorded;
                    } else if (romProfile.getVivoDeviceNotice()) {
                        i2 = -1168767758;
                        i3 = R.string.ue_vivo_device_notice_done_hero_recorded;
                    } else if (romProfile.getVivoRegionSwitch()) {
                        composerImpl.startReplaceGroup(-1168763317);
                        strStringResource = DpKt.stringResource(R.string.ue_vivo_rs_done_hero_recorded, new Object[]{UeWorkflowUiKt.ueVivoRegionSwitchRoutePill(deviceInfo, romProfile, reversibleFlowUi.targetMarket, true)}, composerImpl);
                        composerImpl.end(false);
                    } else {
                        composerImpl.startReplaceGroup(-1168756983);
                        strStringResource = DpKt.stringResource(R.string.ue_done_hero_recorded, new Object[]{UeWorkflowUiKt.ueRegionLabel(romProfile, composerImpl), WorkflowUiKt.versionNumber(romProfile.targetVersion)}, composerImpl);
                        composerImpl.end(false);
                    }
                    strStringResource = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl, i2, i3, composerImpl, false);
                }
                composerImpl.end(z4);
                str = strStringResource;
                ueCompletionSpec2 = ueCompletionSpec;
            }
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            TextKt.m246TextNvy7gAk(str, null, ColorKt.Ink, 0L, FontWeight.Bold, null, 0L, TextAlign.m582boximpl(3), 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).titleLarge, composerImpl, 1573248, 0, 129978);
            String strStringResource3 = DpKt.stringResource(ueCompletionSpec2.bodyRes, composerImpl);
            TextStyle textStyle = ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodyMedium;
            long j5 = ColorKt.Muted;
            TextKt.m246TextNvy7gAk(strStringResource3, null, j5, 0L, null, null, 0L, TextAlign.m582boximpl(3), 0L, 0, false, 0, 0, textStyle, composerImpl, 384, 0, 130042);
            if (z || i <= 0) {
                z2 = false;
                composerImpl.startReplaceGroup(2123461009);
            } else {
                composerImpl.startReplaceGroup(-1870758640);
                Modifier modifierTestTag2 = TestTagKt.testTag(companion, "ue_stage2_auto_reboot_countdown");
                RoundedCornerShape roundedCornerShape3 = ShapeKt.ControlShape;
                long j6 = ColorKt.BrandContainer;
                UeWorkflowUiKt$$ExternalSyntheticLambda303 ueWorkflowUiKt$$ExternalSyntheticLambda303 = new UeWorkflowUiKt$$ExternalSyntheticLambda303((byte) 0);
                ueWorkflowUiKt$$ExternalSyntheticLambda303.f$0 = i;
                ueWorkflowUiKt$$ExternalSyntheticLambda303.f$1 = mutableState;
                VarHandle.storeStoreFence();
                SurfaceKt.m242SurfaceT9BRK9s(modifierTestTag2, roundedCornerShape3, j6, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(169236103, ueWorkflowUiKt$$ExternalSyntheticLambda303, composerImpl), composerImpl, 12583302, 120);
                z2 = false;
            }
            composerImpl.end(z2);
            if (z) {
                composerImpl.startReplaceGroup(-1868776066);
                if (i4 > 0) {
                    composerImpl.startReplaceGroup(-1868763697);
                    long j7 = ColorKt.BrandContainer;
                    UeWorkflowUiKt$$ExternalSyntheticLambda232 ueWorkflowUiKt$$ExternalSyntheticLambda232 = new UeWorkflowUiKt$$ExternalSyntheticLambda232((byte) 8);
                    ueWorkflowUiKt$$ExternalSyntheticLambda232.f$0 = i4;
                    VarHandle.storeStoreFence();
                    SurfaceKt.m242SurfaceT9BRK9s(null, roundedCornerShape2, j7, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(783127769, ueWorkflowUiKt$$ExternalSyntheticLambda232, composerImpl), composerImpl, 12583296, 121);
                    composerImpl.end(false);
                } else {
                    composerImpl.startReplaceGroup(-1868082689);
                    SurfaceKt.m242SurfaceT9BRK9s(TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "ue_reboot_manual_fallback"), ShapeKt.ControlShape, ColorKt.WarningContainer, 0L, 0.0f, null, KitKt.f44lambda$1613760734, composerImpl, 12583302, 120);
                    composerImpl.end(false);
                }
                if (StringsKt.isBlank(workflowState3.rebootStatus)) {
                    z3 = false;
                    composerImpl.startReplaceGroup(2123461009);
                } else {
                    composerImpl.startReplaceGroup(-1867158548);
                    TextKt.m246TextNvy7gAk(workflowState3.rebootStatus, null, j5, 0L, null, null, 0L, TextAlign.m582boximpl(3), 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).labelSmall, composerImpl, 384, 0, 130042);
                    z3 = false;
                }
                composerImpl.end(z3);
            } else {
                z3 = false;
                composerImpl.startReplaceGroup(2123461009);
            }
            composerImpl.end(z3);
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
            RoundedCornerShape roundedCornerShape4 = ShapeKt.ControlShape;
            long j8 = ColorKt.Canvas;
            WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda53 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 10);
            workflowUiKt$$ExternalSyntheticLambda53.f$0 = workflowState3;
            VarHandle.storeStoreFence();
            SurfaceKt.m242SurfaceT9BRK9s(modifierFillMaxWidth, roundedCornerShape4, j8, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-784333213, workflowUiKt$$ExternalSyntheticLambda53, composerImpl), composerImpl, 12583302, 120);
            composerImpl.end(true);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
