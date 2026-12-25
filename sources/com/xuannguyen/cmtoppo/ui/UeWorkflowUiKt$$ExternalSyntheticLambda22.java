package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda1;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.VivoGnssQuickFixResult;
import com.xuannguyen.cmtoppo.core.VivoGnssUnifiedEvaluation;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda22 implements Function3 {
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ VivoGnssUnifiedEvaluation f$1;
    public /* synthetic */ MutableState f$10;
    public /* synthetic */ Function1 f$11;
    public /* synthetic */ MutableState f$12;
    public /* synthetic */ boolean f$13;
    public /* synthetic */ VivoGnssQuickFixResult f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ MutableState f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ Function0 f$8;
    public /* synthetic */ Function1 f$9;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        boolean z5;
        Function1 function1;
        MutableState mutableState;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        int i2;
        long jColor;
        WorkflowState workflowState = this.f$0;
        VivoGnssUnifiedEvaluation vivoGnssUnifiedEvaluation = this.f$1;
        boolean z11 = vivoGnssUnifiedEvaluation.tier1Active;
        VivoGnssQuickFixResult vivoGnssQuickFixResult = this.f$2;
        boolean z12 = this.f$3;
        boolean z13 = this.f$4;
        MutableState mutableState2 = this.f$5;
        boolean z14 = this.f$6;
        boolean z15 = this.f$7;
        Function0 function0 = this.f$8;
        Function1 function2 = this.f$9;
        MutableState mutableState3 = this.f$10;
        Function1 function3 = this.f$11;
        MutableState mutableState4 = this.f$12;
        boolean z16 = this.f$13;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((ColumnScopeInstance) obj).getClass();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierTestTag = TestTagKt.testTag(OffsetKt.m122paddingqDBjuR0$default(OffsetKt.m120paddingVpY3zN4$default(ImageKt.scroll$default(SizeKt.fillMaxWidth(companion, 1.0f), ImageKt.rememberScrollState(composerImpl), true), 18.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 24.0f, 7), "vivo_gnss_dialog");
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), Alignment.Companion.Start, composerImpl, 6);
            int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierTestTag);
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
            String strStringResource = DpKt.stringResource(R.string.vivo_gnss_sheet_title, composerImpl);
            Object objRememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy) {
                objRememberedValue = new KitKt$$ExternalSyntheticLambda0((byte) 27);
                composerImpl.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierSemantics = SemanticsModifierKt.semantics(companion, false, (Function1) objRememberedValue);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            TextKt.m246TextNvy7gAk(strStringResource, modifierSemantics, ColorKt.Ink, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).titleLarge, composerImpl, 1573248, 0, 131000);
            boolean z17 = workflowState.vivoGnssQuickFixRunning;
            boolean z18 = workflowState.connectionReady;
            if (z17) {
                composerImpl.startReplaceGroup(-1085182496);
                ProgressIndicatorKt.m235LinearProgressIndicatorrIrjwxo(SizeKt.fillMaxWidth(companion, 1.0f), 0L, 0L, 0, 0.0f, composerImpl, 6, 30);
                TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.vivo_gnss_running, composerImpl), null, ColorKt.Brand, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl, 384, 0, 131066);
                z = false;
            } else {
                z = false;
                composerImpl.startReplaceGroup(-1220228261);
            }
            composerImpl.end(z);
            if (StringsKt.isBlank(workflowState.vivoGnssQuickFixError)) {
                z2 = false;
                composerImpl.startReplaceGroup(-1220228261);
            } else {
                composerImpl.startReplaceGroup(-1084838954);
                Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
                long j = ColorKt.DangerContainer;
                WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda52 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 6);
                workflowUiKt$$ExternalSyntheticLambda52.f$0 = workflowState;
                VarHandle.storeStoreFence();
                SurfaceKt.m242SurfaceT9BRK9s(modifierFillMaxWidth, roundedCornerShape, j, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-1332807430, workflowUiKt$$ExternalSyntheticLambda52, composerImpl), composerImpl, 12583302, 120);
                z2 = false;
            }
            composerImpl.end(z2);
            boolean z19 = vivoGnssUnifiedEvaluation.deepActive;
            if (z11 || z19 || vivoGnssQuickFixResult != null) {
                composerImpl.startReplaceGroup(-1084178716);
                boolean z20 = (vivoGnssQuickFixResult == null || vivoGnssQuickFixResult.getAllPassed()) ? false : true;
                if (z20) {
                    i = R.string.vivo_gnss_status_warn;
                } else if (z19) {
                    i = R.string.vivo_gnss_status_active_deep;
                } else {
                    i = vivoGnssQuickFixResult != null ? R.string.vivo_gnss_status_passed : R.string.vivo_gnss_status_active_standard;
                }
                int i3 = i;
                Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "vivo_gnss_status_banner");
                RoundedCornerShape roundedCornerShape2 = ShapeKt.ControlShape;
                long j2 = z20 ? ColorKt.WarningContainer : ColorKt.SuccessContainer;
                WorkflowUiKt$$ExternalSyntheticLambda168 workflowUiKt$$ExternalSyntheticLambda168 = new WorkflowUiKt$$ExternalSyntheticLambda168((byte) 2);
                workflowUiKt$$ExternalSyntheticLambda168.f$0 = vivoGnssQuickFixResult;
                workflowUiKt$$ExternalSyntheticLambda168.f$2 = mutableState4;
                workflowUiKt$$ExternalSyntheticLambda168.f$1 = z20;
                workflowUiKt$$ExternalSyntheticLambda168.f$3 = i3;
                VarHandle.storeStoreFence();
                SurfaceKt.m242SurfaceT9BRK9s(modifierTestTag2, roundedCornerShape2, j2, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-1082706151, workflowUiKt$$ExternalSyntheticLambda168, composerImpl), composerImpl, 12582918, 120);
                composerImpl.end(false);
            } else {
                composerImpl.startReplaceGroup(-1220228261);
                composerImpl.end(z2);
            }
            if (vivoGnssQuickFixResult == null || !vivoGnssQuickFixResult.satelliteL1CutSuspected) {
                z3 = false;
                composerImpl.startReplaceGroup(-1220228261);
            } else {
                composerImpl.startReplaceGroup(-1078918605);
                SurfaceKt.m242SurfaceT9BRK9s(TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "vivo_gnss_sat_l1_warn"), ShapeKt.ControlShape, ColorKt.DangerContainer, 0L, 0.0f, null, KitKt.f77lambda$832604872, composerImpl, 12583302, 120);
                z3 = false;
            }
            composerImpl.end(z3);
            boolean z21 = !z12 || Intrinsics.areEqual((String) mutableState2.getValue(), "quick");
            boolean z22 = !z13;
            RoundedCornerShape roundedCornerShape3 = ShapeKt.ControlShape;
            long j3 = ColorKt.CanvasSurface;
            BorderStroke borderStrokeM36BorderStrokecXLIe8U = ImageKt.m36BorderStrokecXLIe8U(z21 ? 1.8f : 1.2f, z21 ? ColorKt.Brand : ColorKt.Outline);
            Modifier modifierTestTag3 = TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "vivo_gnss_method_quick");
            boolean zChanged = composerImpl.changed(mutableState2);
            Object objRememberedValue2 = composerImpl.rememberedValue();
            Object obj4 = objRememberedValue2;
            if (zChanged || objRememberedValue2 == neverEqualPolicy) {
                TooltipKt$$ExternalSyntheticLambda1 tooltipKt$$ExternalSyntheticLambda1 = new TooltipKt$$ExternalSyntheticLambda1((byte) 29);
                tooltipKt$$ExternalSyntheticLambda1.f$0 = mutableState2;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(tooltipKt$$ExternalSyntheticLambda1);
                obj4 = tooltipKt$$ExternalSyntheticLambda1;
            }
            UeWorkflowUiKt$$ExternalSyntheticLambda28 ueWorkflowUiKt$$ExternalSyntheticLambda28 = new UeWorkflowUiKt$$ExternalSyntheticLambda28();
            ueWorkflowUiKt$$ExternalSyntheticLambda28.f$0 = z21;
            ueWorkflowUiKt$$ExternalSyntheticLambda28.f$1 = z13;
            ueWorkflowUiKt$$ExternalSyntheticLambda28.f$2 = function2;
            ueWorkflowUiKt$$ExternalSyntheticLambda28.f$3 = workflowState;
            ueWorkflowUiKt$$ExternalSyntheticLambda28.f$4 = function0;
            ueWorkflowUiKt$$ExternalSyntheticLambda28.f$5 = function3;
            ueWorkflowUiKt$$ExternalSyntheticLambda28.f$6 = z12;
            ueWorkflowUiKt$$ExternalSyntheticLambda28.f$7 = vivoGnssUnifiedEvaluation;
            VarHandle.storeStoreFence();
            SurfaceKt.m243Surfaceo_FOJdg((Function0) obj4, modifierTestTag3, z22, roundedCornerShape3, j3, 0L, 0.0f, borderStrokeM36BorderStrokecXLIe8U, null, Thread_jvmKt.rememberComposableLambda(-660470308, ueWorkflowUiKt$$ExternalSyntheticLambda28, composerImpl), composerImpl, 24624, 736);
            RoundedCornerShape roundedCornerShape4 = roundedCornerShape3;
            if (z12) {
                composerImpl.startReplaceGroup(-1071270967);
                boolean z23 = Intrinsics.areEqual((String) mutableState2.getValue(), "deep") && !z14;
                boolean z24 = (z13 || z14) ? false : true;
                if (z14) {
                    j3 = ColorKt.SuccessContainer;
                }
                float f = z23 ? 1.8f : 1.2f;
                if (z14) {
                    z5 = z12;
                    function1 = function3;
                    long j4 = ColorKt.Success;
                    z4 = z22;
                    jColor = androidx.compose.ui.graphics.ColorKt.Color(Color.m352getRedimpl(j4), Color.m351getGreenimpl(j4), Color.m349getBlueimpl(j4), 0.32f, Color.m350getColorSpaceimpl(j4));
                } else {
                    z4 = z22;
                    z5 = z12;
                    function1 = function3;
                    jColor = z23 ? ColorKt.Brand : ColorKt.Outline;
                }
                BorderStroke borderStrokeM36BorderStrokecXLIe8U2 = ImageKt.m36BorderStrokecXLIe8U(f, jColor);
                Modifier modifierTestTag4 = TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "vivo_gnss_method_deep");
                z7 = z14;
                boolean zChanged2 = composerImpl.changed(z7) | composerImpl.changed(mutableState2);
                Object objRememberedValue3 = composerImpl.rememberedValue();
                Object obj5 = objRememberedValue3;
                if (zChanged2 || objRememberedValue3 == neverEqualPolicy) {
                    UeWorkflowUiKt$$ExternalSyntheticLambda29 ueWorkflowUiKt$$ExternalSyntheticLambda29 = new UeWorkflowUiKt$$ExternalSyntheticLambda29((byte) 0);
                    ueWorkflowUiKt$$ExternalSyntheticLambda29.f$0 = z7;
                    ueWorkflowUiKt$$ExternalSyntheticLambda29.f$1 = mutableState2;
                    VarHandle.storeStoreFence();
                    composerImpl.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda29);
                    obj5 = ueWorkflowUiKt$$ExternalSyntheticLambda29;
                }
                Function0 function4 = (Function0) obj5;
                UeWorkflowUiKt$$ExternalSyntheticLambda30 ueWorkflowUiKt$$ExternalSyntheticLambda30 = new UeWorkflowUiKt$$ExternalSyntheticLambda30();
                z6 = z15;
                ueWorkflowUiKt$$ExternalSyntheticLambda30.f$0 = z6;
                ueWorkflowUiKt$$ExternalSyntheticLambda30.f$1 = z23;
                ueWorkflowUiKt$$ExternalSyntheticLambda30.f$2 = vivoGnssUnifiedEvaluation;
                ueWorkflowUiKt$$ExternalSyntheticLambda30.f$3 = z13;
                mutableState = mutableState3;
                ueWorkflowUiKt$$ExternalSyntheticLambda30.f$4 = mutableState;
                ueWorkflowUiKt$$ExternalSyntheticLambda30.f$5 = z7;
                ueWorkflowUiKt$$ExternalSyntheticLambda30.f$6 = z24;
                ueWorkflowUiKt$$ExternalSyntheticLambda30.f$7 = z16;
                VarHandle.storeStoreFence();
                SurfaceKt.m243Surfaceo_FOJdg(function4, modifierTestTag4, z24, roundedCornerShape4, j3, 0L, 0.0f, borderStrokeM36BorderStrokecXLIe8U2, null, Thread_jvmKt.rememberComposableLambda(-746680409, ueWorkflowUiKt$$ExternalSyntheticLambda30, composerImpl), composerImpl, 48, 736);
                roundedCornerShape4 = roundedCornerShape4;
                z8 = false;
            } else {
                vivoGnssQuickFixResult = vivoGnssQuickFixResult;
                z21 = z21;
                z4 = z22;
                z5 = z12;
                function1 = function3;
                mutableState = mutableState3;
                z6 = z15;
                z7 = z14;
                z8 = false;
                composerImpl.startReplaceGroup(-1220228261);
            }
            composerImpl.end(z8);
            if (z18 || !z21) {
                z9 = false;
                composerImpl.startReplaceGroup(-1220228261);
            } else {
                composerImpl.startReplaceGroup(-1065186132);
                SurfaceKt.m242SurfaceT9BRK9s(SizeKt.fillMaxWidth(companion, 1.0f), roundedCornerShape4, ColorKt.Canvas, 0L, 0.0f, null, KitKt.f63lambda$332402314, composerImpl, 12583302, 120);
                z9 = false;
            }
            composerImpl.end(z9);
            if (vivoGnssQuickFixResult != null) {
                composerImpl.startReplaceGroup(-1064759417);
                SurfaceKt.m242SurfaceT9BRK9s(SizeKt.fillMaxWidth(companion, 1.0f), roundedCornerShape4, ColorKt.BrandContainer, 0L, 0.0f, null, KitKt.f76lambda$82301035, composerImpl, 12583302, 120);
                z10 = false;
            } else {
                z10 = false;
                composerImpl.startReplaceGroup(-1220228261);
            }
            composerImpl.end(z10);
            if (z5 && Intrinsics.areEqual((String) mutableState2.getValue(), "deep") && !z7) {
                z10 = true;
            }
            if (z10) {
                if (((Boolean) mutableState.getValue()).booleanValue() && z6) {
                    i2 = R.string.ue_vivo_gnss_deep_mode_revert;
                } else if (vivoGnssUnifiedEvaluation.deepV3UpgradeAvailable) {
                    i2 = R.string.vivo_gnss_cta_deep_v3_upgrade;
                } else {
                    i2 = z19 ? R.string.vivo_gnss_cta_deep_rerun : R.string.vivo_gnss_cta_deep_start;
                }
            } else if (z18) {
                i2 = z11 ? R.string.vivo_gnss_cta_quick_rerun : R.string.vivo_gnss_cta_quick_run;
            } else {
                i2 = R.string.action_open_connection;
            }
            String strStringResource2 = DpKt.stringResource(i2, composerImpl);
            Modifier modifierTestTag5 = TestTagKt.testTag(companion, "vivo_gnss_dialog_action");
            Function1 function5 = function1;
            boolean zChanged3 = composerImpl.changed(z10) | composerImpl.changed(function0) | composerImpl.changed(function2) | composerImpl.changed(z6) | composerImpl.changed(mutableState) | composerImpl.changedInstance(workflowState) | composerImpl.changed(function5);
            Object objRememberedValue4 = composerImpl.rememberedValue();
            Object obj6 = objRememberedValue4;
            if (zChanged3 || objRememberedValue4 == neverEqualPolicy) {
                WorkflowUiKt$$ExternalSyntheticLambda85 workflowUiKt$$ExternalSyntheticLambda85 = new WorkflowUiKt$$ExternalSyntheticLambda85((byte) 1);
                workflowUiKt$$ExternalSyntheticLambda85.f$0 = z10;
                workflowUiKt$$ExternalSyntheticLambda85.f$4 = function0;
                workflowUiKt$$ExternalSyntheticLambda85.f$1 = function2;
                workflowUiKt$$ExternalSyntheticLambda85.f$2 = z6;
                workflowUiKt$$ExternalSyntheticLambda85.f$5 = workflowState;
                workflowUiKt$$ExternalSyntheticLambda85.f$3 = function5;
                workflowUiKt$$ExternalSyntheticLambda85.f$6 = mutableState;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda85);
                obj6 = workflowUiKt$$ExternalSyntheticLambda85;
            }
            KitKt.PrimaryButton(strStringResource2, z4, modifierTestTag5, false, (Function0) obj6, composerImpl, 384, 8);
            KitKt.m679SecondaryButtonfWhpE4E(DpKt.stringResource(R.string.action_close, composerImpl), null, false, ColorKt.Canvas, null, function0, composerImpl, 3072, 22);
            composerImpl.end(true);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
