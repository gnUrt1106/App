package com.xuannguyen.cmtoppo.ui;

import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda31;
import com.xuannguyen.cmtoppo.service.DebugActiveFix;
import com.xuannguyen.cmtoppo.service.DebugSessionView;
import com.xuannguyen.cmtoppo.service.TicketCardState;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LiveRepairTrackerCardKt$$ExternalSyntheticLambda19 implements Function3 {
    public /* synthetic */ String f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ MutableState f$10;
    public /* synthetic */ Function1 f$11;
    public /* synthetic */ long f$12;
    public /* synthetic */ Function1 f$13;
    public /* synthetic */ long f$2;
    public /* synthetic */ DebugSessionView f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ WorkflowState f$5;
    public /* synthetic */ Function1 f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ TicketCardState f$8;
    public /* synthetic */ List f$9;

    /* JADX WARN: Code duplicated, block: B:44:0x0234  */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Composer composer;
        String str;
        Modifier.Companion companion;
        String str2;
        boolean z;
        boolean z2;
        Function1 function1;
        boolean z3;
        boolean z4;
        boolean z5;
        Object obj4;
        DebugActiveFix debugActiveFix;
        DebugActiveFix debugActiveFix2;
        String str3 = this.f$0;
        int i = this.f$1;
        long j = this.f$2;
        DebugSessionView debugSessionView = this.f$3;
        boolean z6 = this.f$4;
        WorkflowState workflowState = this.f$5;
        Function1 function2 = this.f$6;
        boolean z7 = this.f$7;
        TicketCardState ticketCardState = this.f$8;
        List list = this.f$9;
        MutableState mutableState = this.f$10;
        Function1 function3 = this.f$11;
        long j2 = this.f$12;
        Function1 function4 = this.f$13;
        Composer composer2 = (Composer) obj2;
        ((Integer) obj3).getClass();
        ((AnimatedVisibilityScope) obj).getClass();
        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
        Modifier modifierTestTag = TestTagKt.testTag(OffsetKt.m122paddingqDBjuR0$default(SizeKt.fillMaxWidth(companion2, 1.0f), 16.0f, 0.0f, 16.0f, 16.0f, 2), "repair_accordion_content");
        ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), Alignment.Companion.Start, composer2, 6);
        ComposerImpl composerImpl = (ComposerImpl) composer2;
        int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
        Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composer2, modifierTestTag);
        ComposeUiNode.Companion.getClass();
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
        ComposerImpl composerImpl2 = (ComposerImpl) composer2;
        composerImpl2.startReusableNode();
        if (composerImpl2.inserting) {
            composerImpl2.createNode(layoutNode$Companion$Constructor$1);
        } else {
            composerImpl2.useNode();
        }
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
        Updater.m259setimpl(composer2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
        Updater.m259setimpl(composer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
        Integer numValueOf = Integer.valueOf(iHashCode);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
        Updater.m257initimpl(composer2, numValueOf, composeUiNode$Companion$SetModifier$3);
        OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
        Updater.m258reconcileimpl(composer2, ownerSnapshotObserver$onCommitAffectingLayout$1);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
        Updater.m259setimpl(composer2, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
        KitKt.Hairline(null, composer2, 0);
        if (StringsKt.isBlank(str3)) {
            composer = composer2;
            str = null;
            companion = companion2;
            str2 = str3;
            z = false;
            composerImpl2.startReplaceGroup(1411690549);
        } else {
            composerImpl2.startReplaceGroup(1446186171);
            KitKt.m678RepairStageLabelsRPmYEkk(i, j, composer2, 0);
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion2, 1.0f);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.SpaceBetween, Alignment.Companion.CenterVertically, composer2, 54);
            int iHashCode2 = Long.hashCode(composerImpl2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composer2, modifierFillMaxWidth);
            composerImpl2.startReusableNode();
            if (composerImpl2.inserting) {
                composerImpl2.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl2.useNode();
            }
            Updater.m259setimpl(composer2, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
            Updater.m257initimpl(composer2, Integer.valueOf(iHashCode2), composeUiNode$Companion$SetModifier$3);
            Updater.m258reconcileimpl(composer2, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composer2, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
            TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_support_short_label, composer2), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(TypographyKt.LocalTypography)).bodySmall, composer2, 384, 0, 131066);
            companion = companion2;
            composer = composer2;
            str2 = str3;
            str = null;
            KitKt.m677RepairCopyCodeChipRIQooxk(str2, j2, j, function4, composer, 0);
            composerImpl2.end(true);
            z = false;
        }
        composerImpl2.end(z);
        String str4 = (debugSessionView == null || (debugActiveFix2 = debugSessionView.activeFix) == null) ? str : debugActiveFix2.summaryVi;
        if (str4 == null) {
            str4 = "";
        }
        if (StringsKt.isBlank(str4)) {
            z2 = false;
            composerImpl2.startReplaceGroup(1411690549);
        } else {
            composerImpl2.startReplaceGroup(1447131237);
            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
            RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
            long j3 = ColorKt.Canvas;
            MainViewModel$$ExternalSyntheticLambda31 mainViewModel$$ExternalSyntheticLambda31 = new MainViewModel$$ExternalSyntheticLambda31((byte) 2);
            mainViewModel$$ExternalSyntheticLambda31.f$0 = str4;
            VarHandle.storeStoreFence();
            SurfaceKt.m242SurfaceT9BRK9s(modifierFillMaxWidth2, roundedCornerShape, j3, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(1246496954, mainViewModel$$ExternalSyntheticLambda31, composer), composer, 12583302, 120);
            z2 = false;
        }
        composerImpl2.end(z2);
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        if (z6) {
            if (!Intrinsics.areEqual((debugSessionView == null || (debugActiveFix = debugSessionView.activeFix) == null) ? str : debugActiveFix.tier, "tier1_runtime") || StringsKt.isBlank(workflowState.error)) {
                function1 = function2;
                z3 = false;
                z4 = true;
                composerImpl2.startReplaceGroup(1411690549);
            } else {
                composerImpl2.startReplaceGroup(1447864387);
                String strStringResource = DpKt.stringResource(R.string.repair_cta_tier1, composer);
                z4 = true;
                boolean z8 = !workflowState.getRunning();
                long j4 = ColorKt.BrandContainer;
                Modifier modifierTestTag2 = TestTagKt.testTag(companion, "repair_apply_tier1");
                function1 = function2;
                boolean zChangedInstance = composerImpl2.changedInstance(workflowState) | composerImpl2.changed(function1);
                Object objRememberedValue = composerImpl2.rememberedValue();
                if (zChangedInstance || objRememberedValue == neverEqualPolicy) {
                    obj4 = objRememberedValue;
                    WorkflowUiKt$$ExternalSyntheticLambda17 workflowUiKt$$ExternalSyntheticLambda17 = new WorkflowUiKt$$ExternalSyntheticLambda17((byte) 4);
                    workflowUiKt$$ExternalSyntheticLambda17.f$1 = workflowState;
                    workflowUiKt$$ExternalSyntheticLambda17.f$0 = function1;
                    VarHandle.storeStoreFence();
                    composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda17);
                    obj4 = workflowUiKt$$ExternalSyntheticLambda17;
                }
                KitKt.m679SecondaryButtonfWhpE4E(strStringResource, modifierTestTag2, z8, j4, null, (Function0) obj4, composer, 3120, 16);
                z3 = false;
            }
        } else {
            function1 = function2;
            z3 = false;
            z4 = true;
            composerImpl2.startReplaceGroup(1411690549);
        }
        composerImpl2.end(z3);
        if (StringsKt.isBlank(workflowState.error) || z6 || z7) {
            z5 = false;
            composerImpl2.startReplaceGroup(1411690549);
        } else {
            composerImpl2.startReplaceGroup(1448651942);
            String strRepairErrorText = KitKt.repairErrorText(workflowState.error, str2, composer);
            TextStyle textStyle = ((Typography) composerImpl2.consume(TypographyKt.LocalTypography)).bodyMedium;
            long j5 = ColorKt.Ink;
            Object objRememberedValue2 = composerImpl2.rememberedValue();
            if (objRememberedValue2 == neverEqualPolicy) {
                objRememberedValue2 = new KitKt$$ExternalSyntheticLambda0((byte) 21);
                composerImpl2.updateRememberedValue(objRememberedValue2);
            }
            TextKt.m246TextNvy7gAk(strRepairErrorText, SemanticsModifierKt.semantics(companion, false, (Function1) objRememberedValue2), j5, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composer, 384, 0, 131064);
            z5 = false;
        }
        composerImpl2.end(z5);
        String str5 = (String) mutableState.getValue();
        boolean zChanged = composerImpl2.changed(mutableState);
        Object objRememberedValue3 = composerImpl2.rememberedValue();
        Object obj5 = objRememberedValue3;
        if (zChanged || objRememberedValue3 == neverEqualPolicy) {
            WorkflowUiKt$$ExternalSyntheticLambda94 workflowUiKt$$ExternalSyntheticLambda94 = new WorkflowUiKt$$ExternalSyntheticLambda94((byte) 15);
            workflowUiKt$$ExternalSyntheticLambda94.f$0 = mutableState;
            VarHandle.storeStoreFence();
            composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda94);
            obj5 = workflowUiKt$$ExternalSyntheticLambda94;
        }
        KitKt.RepairTimelineAndFooter(workflowState, ticketCardState, debugSessionView, str2, z7, list, str5, (Function1) obj5, function1, function3, composer, 64);
        composerImpl2.end(z4);
        return Unit.INSTANCE;
    }
}
