package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda222 implements Function2 {
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ boolean f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        WorkflowState workflowState = this.f$0;
        boolean z = this.f$1;
        Function1 function1 = this.f$2;
        String str = this.f$3;
        boolean z2 = this.f$4;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        byte b = 2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion, 16.0f, 16.0f);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), Alignment.Companion.Start, composerImpl, 6);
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
            Updater.m259setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Updater.m257initimpl(composerImpl, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Updater.m258reconcileimpl(composerImpl, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
            BoxScopeInstance boxScopeInstance = OffsetKt.SpaceBetween;
            Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_4 = OffsetKt.m123spacedBy0680j_4(6.0f);
            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
            WorkflowUiKt$$ExternalSyntheticLambda81 workflowUiKt$$ExternalSyntheticLambda81 = new WorkflowUiKt$$ExternalSyntheticLambda81(b);
            workflowUiKt$$ExternalSyntheticLambda81.f$0 = workflowState;
            VarHandle.storeStoreFence();
            OffsetKt.FlowRow(modifierFillMaxWidth, boxScopeInstance, arrangement$SpacedAlignedM123spacedBy0680j_4, vertical, 0, 0, Thread_jvmKt.rememberComposableLambda(629729544, workflowUiKt$$ExternalSyntheticLambda81, composerImpl), composerImpl, 1576374, 48);
            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
            RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
            long j = ColorKt.Canvas;
            WorkflowUiKt$$ExternalSyntheticLambda233 workflowUiKt$$ExternalSyntheticLambda233 = new WorkflowUiKt$$ExternalSyntheticLambda233((byte) 3);
            workflowUiKt$$ExternalSyntheticLambda233.f$0 = workflowState;
            workflowUiKt$$ExternalSyntheticLambda233.f$1 = str;
            workflowUiKt$$ExternalSyntheticLambda233.f$2 = z2;
            VarHandle.storeStoreFence();
            SurfaceKt.m242SurfaceT9BRK9s(modifierFillMaxWidth2, roundedCornerShape, j, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-1880575682, workflowUiKt$$ExternalSyntheticLambda233, composerImpl), composerImpl, 12583302, 120);
            if (workflowState.profile.getVivoSm31Stage2() && workflowState.vivoStage2Ea56Missing) {
                composerImpl.startReplaceGroup(1697535714);
                UeWorkflowUiKt.UeVivoStage2Ea56WarningCard(0, composerImpl);
            } else {
                composerImpl.startReplaceGroup(1444579775);
            }
            composerImpl.end(false);
            if (workflowState.wipe) {
                composerImpl.startReplaceGroup(1697637766);
                SurfaceKt.m242SurfaceT9BRK9s(SizeKt.fillMaxWidth(companion, 1.0f), roundedCornerShape, ColorKt.WarningContainer, 0L, 0.0f, null, KitKt.lambda$1450678416, composerImpl, 12583302, 120);
                composerImpl.end(false);
            } else {
                if (workflowState.writesEnabled) {
                    composerImpl.startReplaceGroup(1698136370);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_inst_confirm_keep_note, composerImpl), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl, 384, 0, 131066);
                    KitKt.m684SwitchRowcd68TDI(DpKt.stringResource(R.string.backup_confirm, composerImpl), z, !workflowState.getRunning(), TestTagKt.testTag(companion, "backup_confirm"), null, 0L, function1, composerImpl, 3072, 48);
                } else {
                    composerImpl.startReplaceGroup(1444579775);
                }
                composerImpl.end(false);
            }
            composerImpl.end(true);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
