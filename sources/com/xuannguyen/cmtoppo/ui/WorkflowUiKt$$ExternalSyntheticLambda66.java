package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement$Horizontal;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ButtonKt;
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
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.service.Access;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda66 implements Function2 {
    public final /* synthetic */ byte $r8$classId = 1;
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ MutableState f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ Object f$5;
    public /* synthetic */ Function f$6;
    public /* synthetic */ Object f$7;
    public /* synthetic */ MutableState f$8;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda66(WorkflowState workflowState, boolean z, MutableState mutableState, boolean z2, Function1 function1, Function1 function2, Function1 function3, Function1 function4, MutableState mutableState2) {
        this.f$0 = workflowState;
        this.f$1 = z;
        this.f$2 = mutableState;
        this.f$3 = z2;
        this.f$4 = function1;
        this.f$5 = function2;
        this.f$6 = function3;
        this.f$7 = function4;
        this.f$8 = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function1 function1;
        Modifier.Companion companion;
        boolean z;
        boolean z2;
        Object obj3;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = this.f$0;
                boolean z3 = this.f$1;
                MutableState mutableState = this.f$2;
                boolean z4 = this.f$3;
                Function1 function2 = this.f$4;
                Function1 function3 = (Function1) this.f$5;
                Function1 function4 = (Function1) this.f$6;
                Function1 function5 = (Function1) this.f$7;
                MutableState mutableState2 = this.f$8;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    boolean z5 = workflowState.bootWaitSeconds == 0 && workflowState.canRun && !workflowState.getRunning() && workflowState.connectionReady && workflowState.supported && (!workflowState.profile.getModern() || workflowState.hasPlan) && workflowState.wipe && workflowState.access == Access.Active && (!z3 || ((Boolean) mutableState2.getValue()).booleanValue());
                    Modifier modifierTestTag = TestTagKt.testTag(companion2, "confirm_wipe");
                    boolean zChanged = composerImpl.changed(mutableState) | composerImpl.changed(z4) | composerImpl.changed(function2) | composerImpl.changed(z3) | composerImpl.changed(function3) | composerImpl.changed(function4) | composerImpl.changed(function5);
                    Object objRememberedValue = composerImpl.rememberedValue();
                    Object obj4 = objRememberedValue;
                    if (zChanged || objRememberedValue == neverEqualPolicy) {
                        WorkflowUiKt$$ExternalSyntheticLambda85 workflowUiKt$$ExternalSyntheticLambda85 = new WorkflowUiKt$$ExternalSyntheticLambda85((byte) 0);
                        workflowUiKt$$ExternalSyntheticLambda85.f$0 = z4;
                        workflowUiKt$$ExternalSyntheticLambda85.f$1 = function2;
                        workflowUiKt$$ExternalSyntheticLambda85.f$2 = z3;
                        workflowUiKt$$ExternalSyntheticLambda85.f$3 = function3;
                        workflowUiKt$$ExternalSyntheticLambda85.f$4 = function4;
                        workflowUiKt$$ExternalSyntheticLambda85.f$5 = function5;
                        workflowUiKt$$ExternalSyntheticLambda85.f$6 = mutableState;
                        VarHandle.storeStoreFence();
                        composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda85);
                        obj4 = workflowUiKt$$ExternalSyntheticLambda85;
                    }
                    ButtonKt.TextButton((Function0) obj4, modifierTestTag, z5, null, null, null, KitKt.lambda$165582927, composerImpl, 805306416, 504);
                }
                break;
            default:
                boolean z6 = this.f$1;
                UeReconnectGuideSpec ueReconnectGuideSpec = (UeReconnectGuideSpec) this.f$5;
                boolean z7 = this.f$3;
                WorkflowState workflowState2 = this.f$0;
                Function1 function6 = this.f$4;
                Function3 function7 = (Function3) this.f$6;
                MutableState mutableState3 = this.f$2;
                MutableState mutableState4 = this.f$8;
                MutableState mutableState5 = (MutableState) this.f$7;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion2, 16.0f, 14.0f);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), Alignment.Companion.Start, composerImpl2, 6);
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
                    BoxScopeInstance boxScopeInstance = OffsetKt.SpaceBetween;
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(boxScopeInstance, Alignment.Companion.CenterVertically, composerImpl2, 54);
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
                    int i = ueReconnectGuideSpec.title;
                    boolean z8 = ueReconnectGuideSpec.showColorOsPhotos;
                    String strStringResource = DpKt.stringResource(i, composerImpl2);
                    Modifier modifierM122paddingqDBjuR0$default = OffsetKt.m122paddingqDBjuR0$default(new LayoutWeightElement(1.0f, true), 0.0f, 0.0f, 8.0f, 0.0f, 11);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                    TextKt.m246TextNvy7gAk(strStringResource, modifierM122paddingqDBjuR0$default, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).titleMedium, composerImpl2, 384, 0, 131064);
                    boolean zBooleanValue = ((Boolean) mutableState3.getValue()).booleanValue();
                    boolean zChanged2 = composerImpl2.changed(mutableState3);
                    Object objRememberedValue2 = composerImpl2.rememberedValue();
                    Object obj5 = objRememberedValue2;
                    if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                        WorkflowUiKt$$ExternalSyntheticLambda94 workflowUiKt$$ExternalSyntheticLambda94 = new WorkflowUiKt$$ExternalSyntheticLambda94((byte) 22);
                        workflowUiKt$$ExternalSyntheticLambda94.f$0 = mutableState3;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda94);
                        obj5 = workflowUiKt$$ExternalSyntheticLambda94;
                    }
                    UeWorkflowUiKt.UeSettingsLanguagePill(zBooleanValue, (Function1) obj5, composerImpl2, 0);
                    composerImpl2.end(true);
                    String strStringResource2 = DpKt.stringResource(z6 ? R.string.reboot_guide_body : R.string.ue_conn_reconnect_sub, composerImpl2);
                    TextStyle textStyle = ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).bodySmall;
                    long j = ColorKt.Muted;
                    TextKt.m246TextNvy7gAk(strStringResource2, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl2, 384, 0, 131066);
                    UeWorkflowUiKt.UeNumberedStepRow(1, DpKt.stringResource(ueReconnectGuideSpec.s1Title, composerImpl2), DpKt.stringResource(ueReconnectGuideSpec.s1Body, composerImpl2), composerImpl2, 6);
                    UeWorkflowUiKt.UeNumberedStepRow(2, DpKt.stringResource(R.string.ue_conn_reconnect_s2_title, composerImpl2), DpKt.stringResource(ueReconnectGuideSpec.s2Body, composerImpl2), composerImpl2, 6);
                    if (z6 || z7 || workflowState2.getConnectPort() == null) {
                        function1 = function6;
                        companion = companion2;
                        z = false;
                        composerImpl2.startReplaceGroup(2122872148);
                    } else {
                        composerImpl2.startReplaceGroup(-1836626292);
                        String strStringResource3 = DpKt.stringResource(R.string.connection_open_wireless_debugging, composerImpl2);
                        boolean z9 = !workflowState2.connectionBusy;
                        companion = companion2;
                        Modifier modifierTestTag2 = TestTagKt.testTag(companion, "wireless_debugging_settings");
                        long j2 = ColorKt.Canvas;
                        boolean zChanged3 = composerImpl2.changed(function1);
                        Object objRememberedValue3 = composerImpl2.rememberedValue();
                        if (zChanged3 || objRememberedValue3 == neverEqualPolicy) {
                            function1 = function6;
                            obj3 = objRememberedValue3;
                            UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda8 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 12);
                            ueWorkflowUiKt$$ExternalSyntheticLambda8.f$0 = function1;
                            VarHandle.storeStoreFence();
                            composerImpl2.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda8);
                            obj3 = ueWorkflowUiKt$$ExternalSyntheticLambda8;
                        }
                        KitKt.m679SecondaryButtonfWhpE4E(strStringResource3, modifierTestTag2, z9, j2, null, (Function0) obj3, composerImpl2, 3120, 16);
                        z = false;
                    }
                    composerImpl2.end(z);
                    UeWorkflowUiKt.UeConnectionFeedbackAndPorts(workflowState2, !z6 && ((Boolean) mutableState4.getValue()).booleanValue(), !z6, function7, function1, composerImpl2, 0);
                    KitKt.Hairline(null, composerImpl2, 0);
                    Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                    Arrangement$Horizontal arrangement$Horizontal = z8 ? boxScopeInstance : OffsetKt.f7End;
                    Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_4 = OffsetKt.m123spacedBy0680j_4(4.0f);
                    WorkflowUiKt$$ExternalSyntheticLambda332 workflowUiKt$$ExternalSyntheticLambda332 = new WorkflowUiKt$$ExternalSyntheticLambda332((byte) 1);
                    workflowUiKt$$ExternalSyntheticLambda332.f$0 = ueReconnectGuideSpec;
                    workflowUiKt$$ExternalSyntheticLambda332.f$2 = mutableState5;
                    workflowUiKt$$ExternalSyntheticLambda332.f$1 = mutableState4;
                    workflowUiKt$$ExternalSyntheticLambda332.f$3 = workflowState2;
                    workflowUiKt$$ExternalSyntheticLambda332.f$4 = function1;
                    VarHandle.storeStoreFence();
                    OffsetKt.FlowRow(modifierFillMaxWidth2, arrangement$Horizontal, arrangement$SpacedAlignedM123spacedBy0680j_4, null, 0, 0, Thread_jvmKt.rememberComposableLambda(-1978740919, workflowUiKt$$ExternalSyntheticLambda332, composerImpl2), composerImpl2, 1573254, 56);
                    if (z8 && ((Boolean) mutableState5.getValue()).booleanValue()) {
                        composerImpl2.startReplaceGroup(-1834674067);
                        UeWorkflowUiKt.UeAnnotatedGuidePhoto(((Boolean) mutableState3.getValue()).booleanValue() ? R.drawable.guide_wireless_page_en : R.drawable.guide_wireless_page_vi, DpKt.stringResource(R.string.ue_conn_pair_photo_1, composerImpl2), true, composerImpl2, 384, 8);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.guide_photo_note, composerImpl2), null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl2, 384, 0, 131066);
                        z2 = false;
                    } else {
                        z2 = false;
                        composerImpl2.startReplaceGroup(2122872148);
                    }
                    composerImpl2.end(z2);
                    composerImpl2.end(true);
                }
                break;
        }
        return unit;
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda66() {
    }
}
