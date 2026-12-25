package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement$Top$1;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.CheckboxKt$$ExternalSyntheticLambda0;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.VivoGnssQuickFixResult;
import com.xuannguyen.cmtoppo.core.VivoGnssUnifiedEvaluation;
import com.xuannguyen.cmtoppo.core.VivoGnssUnifiedStatus;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt$$ExternalSyntheticLambda22;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda77 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function1 f$10;
    public /* synthetic */ boolean f$11;
    public /* synthetic */ boolean f$12;
    public /* synthetic */ boolean f$13;
    public /* synthetic */ MutableState f$14;
    public /* synthetic */ boolean f$15;
    public /* synthetic */ boolean f$16;
    public /* synthetic */ int f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ VivoGnssUnifiedEvaluation f$6;
    public /* synthetic */ WorkflowState f$7;
    public /* synthetic */ VivoGnssQuickFixResult f$8;
    public /* synthetic */ boolean f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        VivoGnssUnifiedEvaluation vivoGnssUnifiedEvaluation;
        boolean z;
        boolean z2;
        ComposerImpl composerImpl;
        boolean z3;
        boolean z4;
        VivoGnssQuickFixResult vivoGnssQuickFixResult;
        boolean z5;
        boolean z6;
        long j;
        ComposerImpl composerImpl2;
        long jColor;
        Object obj3;
        boolean z7 = this.f$0;
        boolean z8 = this.f$1;
        int i = this.f$2;
        boolean z9 = this.f$3;
        int i2 = this.f$4;
        int i3 = this.f$5;
        VivoGnssUnifiedEvaluation vivoGnssUnifiedEvaluation2 = this.f$6;
        WorkflowState workflowState = this.f$7;
        VivoGnssQuickFixResult vivoGnssQuickFixResult2 = this.f$8;
        boolean z10 = this.f$9;
        Function1 function1 = this.f$10;
        boolean z11 = this.f$11;
        boolean z12 = this.f$12;
        boolean z13 = this.f$13;
        MutableState mutableState = this.f$14;
        boolean z14 = this.f$15;
        boolean z15 = this.f$16;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        ComposerImpl composerImpl3 = (ComposerImpl) composer;
        if (composerImpl3.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM118padding3ABfNKs = OffsetKt.m118padding3ABfNKs(companion, 16.0f);
            Arrangement$Top$1 arrangement$Top$1 = OffsetKt.Top;
            BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl3, 0);
            int iHashCode = Long.hashCode(composerImpl3.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl3.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl3, modifierM118padding3ABfNKs);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl3.startReusableNode();
            if (composerImpl3.inserting) {
                composerImpl3.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl3.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
            Updater.m259setimpl(composerImpl3, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Updater.m257initimpl(composerImpl3, numValueOf, composeUiNode$Companion$SetModifier$3);
            OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
            Updater.m258reconcileimpl(composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
            Updater.m259setimpl(composerImpl3, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), Alignment.Companion.Top, composerImpl3, 54);
            int iHashCode2 = Long.hashCode(composerImpl3.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl3.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierFillMaxWidth);
            composerImpl3.startReusableNode();
            if (composerImpl3.inserting) {
                composerImpl3.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl3.useNode();
            }
            Updater.m259setimpl(composerImpl3, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl3, composeUiNode$Companion$SetModifier$3, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl3, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
            UeWorkflowUiKt.RadioDot(z7, z8, composerImpl3, 0);
            Modifier modifierWeight$default = RowScope.weight$default();
            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(3.0f), horizontal, composerImpl3, 6);
            int iHashCode3 = Long.hashCode(composerImpl3.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl3.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierWeight$default);
            composerImpl3.startReusableNode();
            if (composerImpl3.inserting) {
                composerImpl3.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl3.useNode();
            }
            Updater.m259setimpl(composerImpl3, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl3, composeUiNode$Companion$SetModifier$3, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl3, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
            RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(OffsetKt.SpaceBetween, Alignment.Companion.CenterVertically, composerImpl3, 54);
            int iHashCode4 = Long.hashCode(composerImpl3.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl3.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierFillMaxWidth2);
            composerImpl3.startReusableNode();
            if (composerImpl3.inserting) {
                composerImpl3.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl3.useNode();
            }
            Updater.m259setimpl(composerImpl3, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode4, composerImpl3, composeUiNode$Companion$SetModifier$3, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl3, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$4);
            String strStringResource = DpKt.stringResource(i3, composerImpl3);
            Modifier modifierM122paddingqDBjuR0$default = OffsetKt.m122paddingqDBjuR0$default(RowScope.weight$default(), 0.0f, 0.0f, 8.0f, 0.0f, 11);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            TextKt.m246TextNvy7gAk(strStringResource, modifierM122paddingqDBjuR0$default, (z8 || z9) ? ColorKt.Ink : ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).titleMedium, composerImpl3, 0, 0, 131064);
            if (z9) {
                composerImpl3.startReplaceGroup(-452257897);
                vivoGnssUnifiedEvaluation = vivoGnssUnifiedEvaluation2;
                UeWorkflowUiKt.UeActiveBadge(vivoGnssUnifiedEvaluation.status == VivoGnssUnifiedStatus.OPTIMIZED ? R.string.ue_vivo_rf_optimized_badge : R.string.vivo_gnss_badge_basic_pill, "ue_vivo_gnss_active_badge", composerImpl3, 48);
                z = false;
            } else {
                vivoGnssUnifiedEvaluation = vivoGnssUnifiedEvaluation2;
                z = false;
                composerImpl3.startReplaceGroup(-558593322);
            }
            composerImpl3.end(z);
            composerImpl3.end(true);
            TextKt.m246TextNvy7gAk(DpKt.stringResource(i, composerImpl3), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).bodyMedium, composerImpl3, 384, 0, 131066);
            if (z7 || z9) {
                composerImpl3.startReplaceGroup(1760826631);
                TextKt.m246TextNvy7gAk(DpKt.stringResource(i2, composerImpl3), null, z7 ? ColorKt.Ink : ColorKt.Success, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).bodyMedium, composerImpl3, 0, 0, 131066);
            } else {
                composerImpl3.startReplaceGroup(1653934322);
            }
            boolean z16 = false;
            composerImpl3.end(false);
            composerImpl3.end(true);
            composerImpl3.end(true);
            if (z7) {
                composerImpl3.startReplaceGroup(-1614985992);
                OffsetKt.Spacer(composerImpl3, SizeKt.m126height3ABfNKs(companion, 10.0f));
                KitKt.Hairline(null, composerImpl3, 0);
                Modifier modifierTestTag = TestTagKt.testTag(OffsetKt.m122paddingqDBjuR0$default(SizeKt.fillMaxWidth(companion, 1.0f), 0.0f, 10.0f, 0.0f, 2.0f, 5), "ue_vivo_gnss_mode_selector");
                ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), horizontal, composerImpl3, 6);
                int iHashCode5 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = composerImpl3.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier5 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierTestTag);
                composerImpl3.startReusableNode();
                if (composerImpl3.inserting) {
                    composerImpl3.createNode(layoutNode$Companion$Constructor$1);
                } else {
                    composerImpl3.useNode();
                }
                Updater.m259setimpl(composerImpl3, columnMeasurePolicy3, composeUiNode$Companion$SetModifier$1);
                Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, composeUiNode$Companion$SetModifier$2);
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode5, composerImpl3, composeUiNode$Companion$SetModifier$3, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$1);
                Updater.m259setimpl(composerImpl3, modifierMaterializeModifier5, composeUiNode$Companion$SetModifier$4);
                if (workflowState.vivoGnssQuickFixRunning) {
                    composerImpl3.startReplaceGroup(1313422857);
                    ProgressIndicatorKt.m235LinearProgressIndicatorrIrjwxo(SizeKt.fillMaxWidth(companion, 1.0f), 0L, 0L, 0, 0.0f, composerImpl3, 6, 30);
                    z3 = false;
                } else {
                    z3 = false;
                    composerImpl3.startReplaceGroup(1205868233);
                }
                composerImpl3.end(z3);
                if (StringsKt.isBlank(workflowState.vivoGnssQuickFixError)) {
                    z4 = false;
                    composerImpl3.startReplaceGroup(1205868233);
                } else {
                    composerImpl3.startReplaceGroup(1313595868);
                    Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                    RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
                    long j2 = ColorKt.DangerContainer;
                    WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda52 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 1);
                    workflowUiKt$$ExternalSyntheticLambda52.f$0 = workflowState;
                    VarHandle.storeStoreFence();
                    SurfaceKt.m242SurfaceT9BRK9s(modifierFillMaxWidth3, roundedCornerShape, j2, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-737938100, workflowUiKt$$ExternalSyntheticLambda52, composerImpl3), composerImpl3, 12583302, 120);
                    z4 = false;
                }
                composerImpl3.end(z4);
                if (vivoGnssQuickFixResult2 != null) {
                    composerImpl3.startReplaceGroup(1314233321);
                    boolean allPassed = vivoGnssQuickFixResult2.getAllPassed();
                    boolean z17 = !allPassed;
                    Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "vivo_gnss_status_banner");
                    RoundedCornerShape roundedCornerShape2 = ShapeKt.ControlShape;
                    long j3 = !allPassed ? ColorKt.WarningContainer : ColorKt.SuccessContainer;
                    WorkflowUiKt$$ExternalSyntheticLambda233 workflowUiKt$$ExternalSyntheticLambda233 = new WorkflowUiKt$$ExternalSyntheticLambda233((byte) 1);
                    vivoGnssQuickFixResult = vivoGnssQuickFixResult2;
                    workflowUiKt$$ExternalSyntheticLambda233.f$0 = vivoGnssQuickFixResult;
                    workflowUiKt$$ExternalSyntheticLambda233.f$2 = z17;
                    workflowUiKt$$ExternalSyntheticLambda233.f$1 = mutableState;
                    VarHandle.storeStoreFence();
                    SurfaceKt.m242SurfaceT9BRK9s(modifierTestTag2, roundedCornerShape2, j3, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(1357897451, workflowUiKt$$ExternalSyntheticLambda233, composerImpl3), composerImpl3, 12582918, 120);
                    z5 = false;
                } else {
                    vivoGnssQuickFixResult = vivoGnssQuickFixResult2;
                    z5 = false;
                    composerImpl3.startReplaceGroup(1205868233);
                }
                composerImpl3.end(z5);
                if (vivoGnssQuickFixResult == null || !vivoGnssQuickFixResult.satelliteL1CutSuspected) {
                    z6 = false;
                    composerImpl3.startReplaceGroup(1205868233);
                } else {
                    composerImpl3.startReplaceGroup(1319173977);
                    SurfaceKt.m242SurfaceT9BRK9s(TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "vivo_gnss_sat_l1_warn"), ShapeKt.ControlShape, ColorKt.DangerContainer, 0L, 0.0f, null, KitKt.f78lambda$841234294, composerImpl3, 12583302, 120);
                    z6 = false;
                }
                composerImpl3.end(z6);
                RoundedCornerShape roundedCornerShape3 = ShapeKt.ControlShape;
                long j4 = !z8 ? ColorKt.Canvas : ColorKt.CanvasSurface;
                float f = z10 ? 1.8f : 1.2f;
                if (z8) {
                    j = z10 ? ColorKt.Brand : ColorKt.Outline;
                } else {
                    j = ColorKt.Separator;
                }
                BorderStroke borderStrokeM36BorderStrokecXLIe8U = ImageKt.m36BorderStrokecXLIe8U(f, j);
                Modifier modifierTestTag3 = TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "vivo_gnss_method_quick");
                boolean zChanged = composerImpl3.changed(function1);
                Object objRememberedValue = composerImpl3.rememberedValue();
                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                Object obj4 = objRememberedValue;
                if (zChanged || objRememberedValue == neverEqualPolicy) {
                    RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda22 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 29);
                    remoteLabUiKt$$ExternalSyntheticLambda22.f$0 = function1;
                    VarHandle.storeStoreFence();
                    composerImpl3.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda22);
                    obj4 = remoteLabUiKt$$ExternalSyntheticLambda22;
                }
                UeWorkflowUiKt$$ExternalSyntheticLambda113 ueWorkflowUiKt$$ExternalSyntheticLambda113 = new UeWorkflowUiKt$$ExternalSyntheticLambda113((byte) 0);
                ueWorkflowUiKt$$ExternalSyntheticLambda113.f$0 = z10;
                ueWorkflowUiKt$$ExternalSyntheticLambda113.f$1 = z8;
                ueWorkflowUiKt$$ExternalSyntheticLambda113.f$2 = function1;
                ueWorkflowUiKt$$ExternalSyntheticLambda113.f$3 = workflowState;
                ueWorkflowUiKt$$ExternalSyntheticLambda113.f$4 = z11;
                ueWorkflowUiKt$$ExternalSyntheticLambda113.f$5 = vivoGnssUnifiedEvaluation;
                VarHandle.storeStoreFence();
                VivoGnssUnifiedEvaluation vivoGnssUnifiedEvaluation3 = vivoGnssUnifiedEvaluation;
                SurfaceKt.m243Surfaceo_FOJdg((Function0) obj4, modifierTestTag3, z8, roundedCornerShape3, j4, 0L, 0.0f, borderStrokeM36BorderStrokecXLIe8U, null, Thread_jvmKt.rememberComposableLambda(685030190, ueWorkflowUiKt$$ExternalSyntheticLambda113, composerImpl3), composerImpl3, 48, 736);
                if (z11) {
                    composerImpl3.startReplaceGroup(1329781557);
                    boolean z18 = z8 && !z12;
                    long j5 = (z12 || z8) ? ColorKt.CanvasSurface : ColorKt.Canvas;
                    long j6 = j5;
                    float f2 = z13 ? 1.8f : 1.2f;
                    if (z12) {
                        long j7 = ColorKt.Success;
                        jColor = androidx.compose.ui.graphics.ColorKt.Color(Color.m352getRedimpl(j7), Color.m351getGreenimpl(j7), Color.m349getBlueimpl(j7), 0.32f, Color.m350getColorSpaceimpl(j7));
                    } else if (z8) {
                        jColor = z13 ? ColorKt.Brand : ColorKt.Outline;
                    } else {
                        jColor = ColorKt.Separator;
                    }
                    BorderStroke borderStrokeM36BorderStrokecXLIe8U2 = ImageKt.m36BorderStrokecXLIe8U(f2, jColor);
                    Modifier modifierTestTag4 = TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "vivo_gnss_method_deep");
                    boolean zChanged2 = composerImpl3.changed(z12) | composerImpl3.changed(function1);
                    Object objRememberedValue2 = composerImpl3.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                        obj3 = objRememberedValue2;
                        CheckboxKt$$ExternalSyntheticLambda0 checkboxKt$$ExternalSyntheticLambda0 = new CheckboxKt$$ExternalSyntheticLambda0((byte) 3);
                        checkboxKt$$ExternalSyntheticLambda0.f$1 = z12;
                        checkboxKt$$ExternalSyntheticLambda0.f$0 = function1;
                        VarHandle.storeStoreFence();
                        composerImpl3.updateRememberedValue(checkboxKt$$ExternalSyntheticLambda0);
                        obj3 = checkboxKt$$ExternalSyntheticLambda0;
                    }
                    obj3 = objRememberedValue2;
                    UeWorkflowUiKt$$ExternalSyntheticLambda115 ueWorkflowUiKt$$ExternalSyntheticLambda115 = new UeWorkflowUiKt$$ExternalSyntheticLambda115();
                    ueWorkflowUiKt$$ExternalSyntheticLambda115.f$0 = z14;
                    ueWorkflowUiKt$$ExternalSyntheticLambda115.f$1 = z13;
                    ueWorkflowUiKt$$ExternalSyntheticLambda115.f$2 = vivoGnssUnifiedEvaluation3;
                    ueWorkflowUiKt$$ExternalSyntheticLambda115.f$3 = z8;
                    ueWorkflowUiKt$$ExternalSyntheticLambda115.f$4 = function1;
                    ueWorkflowUiKt$$ExternalSyntheticLambda115.f$5 = workflowState;
                    ueWorkflowUiKt$$ExternalSyntheticLambda115.f$6 = z12;
                    ueWorkflowUiKt$$ExternalSyntheticLambda115.f$7 = z18;
                    ueWorkflowUiKt$$ExternalSyntheticLambda115.f$8 = z15;
                    VarHandle.storeStoreFence();
                    SurfaceKt.m243Surfaceo_FOJdg((Function0) obj3, modifierTestTag4, z18, roundedCornerShape3, j6, 0L, 0.0f, borderStrokeM36BorderStrokecXLIe8U2, null, Thread_jvmKt.rememberComposableLambda(89388665, ueWorkflowUiKt$$ExternalSyntheticLambda115, composerImpl3), composerImpl3, 48, 736);
                    composerImpl2 = composerImpl3;
                    z16 = false;
                } else {
                    ComposerImpl composerImpl4 = composerImpl3;
                    z16 = false;
                    composerImpl4.startReplaceGroup(1205868233);
                    composerImpl2 = composerImpl4;
                }
                composerImpl2.end(z16);
                z2 = true;
                composerImpl2.end(true);
                composerImpl = composerImpl2;
            } else {
                z2 = true;
                composerImpl3.startReplaceGroup(-1722897736);
                composerImpl = composerImpl3;
            }
            composerImpl.end(z16);
            composerImpl.end(z2);
        } else {
            composerImpl3.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
