package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.RulerKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda46 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ Object f$4;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda46(WorkflowState workflowState, ElapsedTimerSlice elapsedTimerSlice, Function1 function1, MutableState mutableState, Function1 function2) {
        this.$r8$classId = (byte) 0;
        this.f$0 = workflowState;
        this.f$1 = elapsedTimerSlice;
        this.f$2 = function1;
        this.f$3 = mutableState;
        this.f$4 = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        Object obj4;
        byte b = this.$r8$classId;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = (WorkflowState) this.f$0;
                ElapsedTimerSlice elapsedTimerSlice = (ElapsedTimerSlice) this.f$1;
                Function1 function1 = (Function1) this.f$2;
                MutableState mutableState = (MutableState) this.f$3;
                Function1 function2 = (Function1) this.f$4;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    ScrollState scrollStateRememberScrollState = ImageKt.rememberScrollState(composerImpl);
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    Modifier modifierScroll$default = ImageKt.scroll$default(companion, scrollStateRememberScrollState, true);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), Alignment.Companion.Start, composerImpl, 6);
                    int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierScroll$default);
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
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.photos_ai_help, composerImpl), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl, 0, 0, 262142);
                    String str = workflowState.photosAiLabelStatus;
                    boolean z = workflowState.rootBusy;
                    if (StringsKt.isBlank(str)) {
                        composerImpl.startReplaceGroup(-96716321);
                    } else {
                        composerImpl.startReplaceGroup(415376482);
                        TextKt.m246TextNvy7gAk(workflowState.photosAiLabelStatus, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl, 0, 0, 262142);
                    }
                    composerImpl.end(false);
                    if (workflowState.connectionReady) {
                        composerImpl.startReplaceGroup(-96716321);
                    } else {
                        composerImpl.startReplaceGroup(415378739);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.temp_root_connect, composerImpl), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl, 0, 0, 262142);
                    }
                    composerImpl.end(false);
                    if (elapsedTimerSlice.rootBusy) {
                        composerImpl.startReplaceGroup(-8075107);
                        TextKt.m246TextNvy7gAk(workflowState.rootStatus, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl, 0, 0, 262142);
                        WorkflowUiKt.RootElapsedLine(elapsedTimerSlice, false, composerImpl, 0, 2);
                    } else {
                        composerImpl.startReplaceGroup(-96716321);
                    }
                    composerImpl.end(false);
                    if (workflowState.photosAiLabelApplied) {
                        composerImpl.startReplaceGroup(-7918061);
                        boolean z2 = !workflowState.getRunning();
                        Modifier modifierTestTag = TestTagKt.testTag(companion, "photos_ai_open");
                        boolean zChanged = composerImpl.changed(function1);
                        Object objRememberedValue = composerImpl.rememberedValue();
                        if (zChanged || objRememberedValue == neverEqualPolicy) {
                            obj3 = objRememberedValue;
                            UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda8 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 25);
                            ueWorkflowUiKt$$ExternalSyntheticLambda8.f$0 = function1;
                            VarHandle.storeStoreFence();
                            composerImpl.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda8);
                            obj3 = ueWorkflowUiKt$$ExternalSyntheticLambda8;
                        }
                        ButtonKt.TextButton((Function0) obj3, modifierTestTag, z2, null, null, null, KitKt.lambda$521545748, composerImpl, 805306416, 504);
                        boolean z3 = (workflowState.getRunning() || z || workflowState.startedSession || (workflowState.profile.getUsesUeFlowUi() && workflowState.completedSession && !workflowState.getCompletionVerified())) ? false : true;
                        Modifier modifierTestTag2 = TestTagKt.testTag(companion, "photos_ai_cleanup");
                        boolean zChanged2 = composerImpl.changed(mutableState) | composerImpl.changed(function2);
                        Object objRememberedValue2 = composerImpl.rememberedValue();
                        Object obj5 = objRememberedValue2;
                        if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                            WorkflowUiKt$$ExternalSyntheticLambda87 workflowUiKt$$ExternalSyntheticLambda87 = new WorkflowUiKt$$ExternalSyntheticLambda87((byte) 3);
                            workflowUiKt$$ExternalSyntheticLambda87.f$0 = function2;
                            workflowUiKt$$ExternalSyntheticLambda87.f$1 = mutableState;
                            VarHandle.storeStoreFence();
                            composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda87);
                            obj5 = workflowUiKt$$ExternalSyntheticLambda87;
                        }
                        ButtonKt.TextButton((Function0) obj5, modifierTestTag2, z3, null, null, null, KitKt.f31lambda$1010686645, composerImpl, 805306416, 504);
                    } else {
                        composerImpl.startReplaceGroup(-96716321);
                    }
                    composerImpl.end(false);
                    if (workflowState.photosAiLabelInstalled) {
                        composerImpl.startReplaceGroup(-7268859);
                        boolean z4 = (!Intrinsics.areEqual(workflowState.photosAiLabelApproval, "ACTIVE") || workflowState.getRunning() || z) ? false : true;
                        Modifier modifierTestTag3 = TestTagKt.testTag(companion, "photos_ai_remove");
                        boolean zChanged3 = composerImpl.changed(function1);
                        Object objRememberedValue3 = composerImpl.rememberedValue();
                        Object obj6 = objRememberedValue3;
                        if (zChanged3 || objRememberedValue3 == neverEqualPolicy) {
                            UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda9 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 26);
                            ueWorkflowUiKt$$ExternalSyntheticLambda9.f$0 = function1;
                            VarHandle.storeStoreFence();
                            composerImpl.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda9);
                            obj6 = ueWorkflowUiKt$$ExternalSyntheticLambda9;
                        }
                        ButtonKt.TextButton((Function0) obj6, modifierTestTag3, z4, null, null, null, KitKt.lambda$1584734357, composerImpl, 805306416, 504);
                    } else {
                        composerImpl.startReplaceGroup(-96716321);
                    }
                    composerImpl.end(false);
                    composerImpl.end(true);
                }
                break;
            case 1:
                Modifier modifier = (Modifier) this.f$0;
                MutableState mutableState2 = (MutableState) this.f$3;
                ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.f$1;
                BasicTextContextMenuProvider basicTextContextMenuProvider = (BasicTextContextMenuProvider) this.f$2;
                Function0 function0 = (Function0) this.f$4;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Object objRememberedValue4 = composerImpl2.rememberedValue();
                    if (objRememberedValue4 == neverEqualPolicy) {
                        obj4 = objRememberedValue4;
                        WorkflowUiKt$$ExternalSyntheticLambda94 workflowUiKt$$ExternalSyntheticLambda94 = new WorkflowUiKt$$ExternalSyntheticLambda94((byte) 6);
                        workflowUiKt$$ExternalSyntheticLambda94.f$0 = mutableState2;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda94);
                        obj4 = workflowUiKt$$ExternalSyntheticLambda94;
                    }
                    obj4 = objRememberedValue4;
                    Modifier modifierOnGloballyPositioned = RulerKt.onGloballyPositioned(modifier, (Function1) obj4);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, true);
                    int iHashCode2 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierOnGloballyPositioned);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$2);
                    } else {
                        composerImpl2.useNode();
                    }
                    Updater.m259setimpl(composerImpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl2, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl2, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier2, ComposeUiNode.Companion.SetModifier);
                    composableLambdaImpl.invoke((Object) composerImpl2, (Object) 0);
                    basicTextContextMenuProvider.ContextMenu(function0, composerImpl2, 6);
                    composerImpl2.end(true);
                }
                break;
            case 2:
                WorkflowState workflowState2 = (WorkflowState) this.f$0;
                Cta cta = (Cta) this.f$4;
                Function1 function3 = (Function1) this.f$2;
                DownloadStepSlice downloadStepSlice = (DownloadStepSlice) this.f$3;
                ElapsedTimerSlice elapsedTimerSlice2 = (ElapsedTimerSlice) this.f$1;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (!composerImpl3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    composerImpl3.skipToGroupEnd();
                } else if (!workflowState2.profile.getOemEngine()) {
                    composerImpl3.startReplaceGroup(711144847);
                    WorkflowUiKt.PreparationCard(downloadStepSlice, elapsedTimerSlice2, cta, function3, composerImpl3, 0);
                    composerImpl3.end(false);
                } else {
                    composerImpl3.startReplaceGroup(711142205);
                    UeWorkflowUiKt.UePreparationCard(workflowState2, cta, function3, composerImpl3, 0);
                    composerImpl3.end(false);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                WorkflowUiKt.DetailSheet((WorkflowState) this.f$0, (String) this.f$1, (Function1) this.f$2, (Function3) this.f$4, (Function0) this.f$3, (Composer) obj, Updater.updateChangedFlags(1));
                break;
        }
        return unit;
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda46(byte b) {
        this.$r8$classId = b;
    }
}
