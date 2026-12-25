package com.xuannguyen.cmtoppo.ui;

import androidx.compose.material3.CheckboxKt$$ExternalSyntheticLambda0;
import androidx.compose.material3.TextKt$$ExternalSyntheticLambda5;
import androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda1;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.platform.WeakCache;
import androidx.tracing.Trace;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.Screen;
import com.xuannguyen.cmtoppo.core.KeepGate;
import com.xuannguyen.cmtoppo.core.ReversibleFlowSession;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RomProfileKt;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import com.xuannguyen.cmtoppo.core.UeCatalog;
import com.xuannguyen.cmtoppo.core.UeKernelMismatch;
import com.xuannguyen.cmtoppo.core.UeKernelMismatchKind;
import com.xuannguyen.cmtoppo.core.UeReleaseGroup;
import com.xuannguyen.cmtoppo.core.VivoGnssDeepCapability;
import com.xuannguyen.cmtoppo.core.VivoGnssUnifiedEvaluation;
import com.xuannguyen.cmtoppo.core.VivoNvBackup;
import com.xuannguyen.cmtoppo.download.DownloadState;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt$$ExternalSyntheticLambda22;
import com.xuannguyen.cmtoppo.service.Access;
import com.xuannguyen.cmtoppo.service.RemoteLabInvite;
import com.xuannguyen.cmtoppo.service.ServiceOffer;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import com.xuannguyen.cmtoppo.service.TicketCardState;
import com.xuannguyen.cmtoppo.service.TicketStatus;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CombinedContext$$ExternalSyntheticLambda0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class JourneyStateMachine {
    public static final WeakCache Saver;

    static {
        CombinedContext$$ExternalSyntheticLambda0 combinedContext$$ExternalSyntheticLambda0 = new CombinedContext$$ExternalSyntheticLambda0((byte) 9);
        KitKt$$ExternalSyntheticLambda0 kitKt$$ExternalSyntheticLambda0 = new KitKt$$ExternalSyntheticLambda0((byte) 10);
        ComposerKt$$ExternalSyntheticLambda1 composerKt$$ExternalSyntheticLambda1 = new ComposerKt$$ExternalSyntheticLambda1((byte) 20);
        composerKt$$ExternalSyntheticLambda1.f$0 = combinedContext$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        TextKt$$ExternalSyntheticLambda5 textKt$$ExternalSyntheticLambda5 = new TextKt$$ExternalSyntheticLambda5((byte) 27);
        textKt$$ExternalSyntheticLambda5.f$0 = kitKt$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        Saver = MathKt.listSaver(composerKt$$ExternalSyntheticLambda1, textKt$$ExternalSyntheticLambda5);
        UnsignedKt.listOf((Object[]) new String[]{"chose", "choosing", "basicAccepted", "connectForChoice", "connectForTool", "orderInitAttempted", "orderInitRetryCount", "backupConfirmed", "selectedGoal", "pickedProfileHash", "choiceToConfirm", "advancedOptions", "activationTab", "activationMethodConfirmed", "activationTabUserSelected", "requestConfirmation", "activeStep", "scopeChoice", "scopeSource", "scopeSession", "scopeProfileHash", "scopeProfileId", "scopeKeepRefusal", "scopeRequestId"});
    }

    public static JourneySnapshot recomputeStep(JourneySnapshot journeySnapshot, WorkflowState workflowState) {
        JourneySnapshot journeySnapshot2;
        boolean z;
        Journey journeyResolveActiveStep = resolveActiveStep(journeySnapshot, workflowState);
        if (journeyResolveActiveStep == Journey.Activate) {
            journeySnapshot2 = journeySnapshot;
            z = journeySnapshot2.requestConfirmation;
        } else {
            journeySnapshot2 = journeySnapshot;
            z = false;
        }
        return JourneySnapshot.copy$default(journeySnapshot2, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, z, journeyResolveActiveStep, null, null, null, null, null, null, null, 16678911);
    }

    public static JourneySnapshot reduce(JourneySnapshot journeySnapshot, JourneyEvent journeyEvent) {
        journeySnapshot.getClass();
        if (journeyEvent instanceof JourneyEvent.SyncWorkflow) {
            return syncWorkflow(journeySnapshot, ((JourneyEvent.SyncWorkflow) journeyEvent).state);
        }
        if (journeyEvent instanceof JourneyEvent.LeaveChoice) {
            return recomputeStep(JourneySnapshot.copy$default(journeySnapshot, true, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16777212), ((JourneyEvent.LeaveChoice) journeyEvent).state);
        }
        if (journeyEvent instanceof JourneyEvent.ReopenChoice) {
            WorkflowState workflowState = ((JourneyEvent.ReopenChoice) journeyEvent).state;
            RomProfile romProfile = workflowState.profile;
            return recomputeStep(workflowState.packageReady ? JourneySnapshot.copy$default(journeySnapshot, false, true, false, false, null, false, 0, false, JourneyKt.customerGoal(romProfile, workflowState.wipe), romProfile.hash, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16776445) : JourneySnapshot.copy$default(journeySnapshot, false, true, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16777213), workflowState);
        }
        if (journeyEvent instanceof JourneyEvent.AcceptBasics) {
            return recomputeStep(JourneySnapshot.copy$default(journeySnapshot, false, false, true, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16777211), ((JourneyEvent.AcceptBasics) journeyEvent).state);
        }
        if (journeyEvent instanceof JourneyEvent.SelectGoal) {
            return JourneySnapshot.copy$default(journeySnapshot, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16775423);
        }
        String str = null;
        if (journeyEvent instanceof JourneyEvent.PickProfile) {
            JourneyEvent.PickProfile pickProfile = (JourneyEvent.PickProfile) journeyEvent;
            return JourneySnapshot.copy$default(journeySnapshot, false, false, false, false, null, false, 0, false, null, pickProfile.profileHash, pickProfile.ueChannel ? null : pickProfile.profileId, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16775679);
        }
        if (journeyEvent.equals(JourneyEvent.DismissChoiceConfirmation.INSTANCE)) {
            return JourneySnapshot.copy$default(journeySnapshot, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16776191);
        }
        if (journeyEvent instanceof JourneyEvent.SetBackupConfirmed) {
            return JourneySnapshot.copy$default(journeySnapshot, false, false, false, false, null, false, 0, ((JourneyEvent.SetBackupConfirmed) journeyEvent).confirmed, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16777087);
        }
        if (journeyEvent.equals(JourneyEvent.MarkOrderInitAttempted.INSTANCE)) {
            return JourneySnapshot.copy$default(journeySnapshot, false, false, false, false, null, true, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16777183);
        }
        if (journeyEvent.equals(JourneyEvent.RetryOrderInit.INSTANCE)) {
            int i = journeySnapshot.orderInitRetryCount;
            return i < 1 ? JourneySnapshot.copy$default(journeySnapshot, false, false, false, false, null, false, i + 1, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16777119) : journeySnapshot;
        }
        if (journeyEvent instanceof JourneyEvent.OpenConnectionForChoice) {
            return recomputeStep(JourneySnapshot.copy$default(journeySnapshot, false, false, false, true, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16777207), ((JourneyEvent.OpenConnectionForChoice) journeyEvent).state);
        }
        if (journeyEvent instanceof JourneyEvent.OpenConnectionForTool) {
            JourneyEvent.OpenConnectionForTool openConnectionForTool = (JourneyEvent.OpenConnectionForTool) journeyEvent;
            UiAction uiAction = openConnectionForTool.tool;
            if (uiAction.equals(UiAction.CheckTemporaryRoot.INSTANCE)) {
                str = "CheckTemporaryRoot";
            } else if (uiAction.equals(UiAction.CheckPhotosAiLabel.INSTANCE)) {
                str = "CheckPhotosAiLabel";
            } else if (uiAction.equals(UiAction.RunVivoGnssQuickFix.INSTANCE)) {
                str = "RunVivoGnssQuickFix";
            } else if (uiAction.equals(UiAction.RunVivoGnssQuickFixReset.INSTANCE)) {
                str = "RunVivoGnssQuickFixReset";
            }
            String str2 = str;
            return recomputeStep(str2 != null ? JourneySnapshot.copy$default(journeySnapshot, false, false, false, false, str2, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16777199) : journeySnapshot, openConnectionForTool.state);
        }
        if (journeyEvent instanceof JourneyEvent.DismissConnectionOnly) {
            return recomputeStep(JourneySnapshot.copy$default(journeySnapshot, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16777191), ((JourneyEvent.DismissConnectionOnly) journeyEvent).state);
        }
        if (journeyEvent instanceof JourneyEvent.ConsumePendingTool) {
            return recomputeStep(JourneySnapshot.copy$default(journeySnapshot, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16777199), ((JourneyEvent.ConsumePendingTool) journeyEvent).state);
        }
        if (journeyEvent instanceof JourneyEvent.ToggleAdvancedOptions) {
            return recomputeStep(JourneySnapshot.copy$default(journeySnapshot, false, false, false, false, null, false, 0, false, null, null, null, !journeySnapshot.advancedOptions, 0, false, false, false, null, null, null, null, null, null, null, null, 16775167), ((JourneyEvent.ToggleAdvancedOptions) journeyEvent).state);
        }
        if (journeyEvent instanceof JourneyEvent.SelectActivationTab) {
            JourneyEvent.SelectActivationTab selectActivationTab = (JourneyEvent.SelectActivationTab) journeyEvent;
            return selectActivationTab.openRequestConfirmation ? JourneySnapshot.copy$default(journeySnapshot, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, true, null, null, null, null, null, null, null, null, 16744447) : JourneySnapshot.copy$default(journeySnapshot, false, false, false, false, null, false, 0, false, null, null, null, false, UnsignedKt.coerceIn(selectActivationTab.tab, 0, 1), false, true, false, null, null, null, null, null, null, null, null, 16723967);
        }
        if (journeyEvent instanceof JourneyEvent.ConfirmActivationMethod) {
            return JourneySnapshot.copy$default(journeySnapshot, false, false, false, false, null, false, 0, false, null, null, null, false, UnsignedKt.coerceIn(((JourneyEvent.ConfirmActivationMethod) journeyEvent).tab, 0, 1), true, true, false, null, null, null, null, null, null, null, null, 16715775);
        }
        if (journeyEvent.equals(JourneyEvent.DismissRequestConfirmation.INSTANCE)) {
            return JourneySnapshot.copy$default(journeySnapshot, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16744447);
        }
        if (!(journeyEvent instanceof JourneyEvent.NavigateBack)) {
            ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
            return null;
        }
        WorkflowState workflowState2 = ((JourneyEvent.NavigateBack) journeyEvent).state;
        JourneySnapshot journeySnapshotSyncWorkflow = syncWorkflow(journeySnapshot, workflowState2);
        Journey journey = journeySnapshotSyncWorkflow.activeStep;
        if (journeySnapshotSyncWorkflow.connectForChoice || journeySnapshotSyncWorkflow.connectForToolName != null) {
            return reduce(journeySnapshotSyncWorkflow, new JourneyEvent.DismissConnectionOnly(workflowState2));
        }
        Journey journey2 = Journey.Choose;
        if (journey == journey2 && journeySnapshotSyncWorkflow.choosing) {
            return recomputeStep(JourneySnapshot.copy$default(journeySnapshotSyncWorkflow, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16777213), workflowState2);
        }
        if (journey == journey2 || !workflowState2.getEditable()) {
            return (journey != journey2 || journeySnapshotSyncWorkflow.selectedGoal == null || journeySnapshotSyncWorkflow.advancedOptions || !workflowState2.getEditable()) ? journeySnapshotSyncWorkflow : recomputeStep(JourneySnapshot.copy$default(journeySnapshotSyncWorkflow, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16775423), workflowState2);
        }
        return reduce(journeySnapshotSyncWorkflow, new JourneyEvent.ReopenChoice(workflowState2));
    }

    public static Journey resolveActiveStep(JourneySnapshot journeySnapshot, WorkflowState workflowState) {
        Access access = workflowState.access;
        String str = workflowState.connectionError;
        DownloadState downloadState = workflowState.downloadState;
        ServiceReceipt serviceReceipt = workflowState.serviceReceipt;
        boolean z = workflowState.rootBusy;
        boolean z2 = workflowState.preservationReviewPending;
        boolean z3 = workflowState.completedSession;
        Screen screen = workflowState.screen;
        boolean z4 = workflowState.startedSession;
        boolean z5 = workflowState.workerRunning;
        boolean z6 = workflowState.packageReady;
        List list = workflowState.basicChecks;
        RomProfile romProfile = workflowState.profile;
        boolean z7 = workflowState.connectionReady;
        if (!z7 && (journeySnapshot.connectForToolName != null || (journeySnapshot.connectForChoice && workflowState.getEditable()))) {
            return Journey.Connection;
        }
        boolean z8 = journeySnapshot.chose;
        boolean z9 = journeySnapshot.choosing;
        List list2 = JourneyKt.ueSteps;
        if (z9 && workflowState.getEditable()) {
            return Journey.Choose;
        }
        if (z3 || screen == Screen.Done) {
            return Journey.Restart;
        }
        if (z2 && !z4 && !z5) {
            return Journey.Install;
        }
        if (!z5 && !z && serviceReceipt != null && (serviceReceipt.getRenewable() || (!StringsKt.isBlank(serviceReceipt.renewedFrom) && serviceReceipt.activationPending))) {
            return Journey.Activate;
        }
        if (screen == Screen.Flash || z4) {
            return Journey.Install;
        }
        if (screen == Screen.Prepare || (downloadState != null && downloadState.getPending())) {
            return Journey.Download;
        }
        if (!z6 && (!z8 || (!list.isEmpty() && !workflowState.getBasicReady()))) {
            return Journey.Choose;
        }
        if (!StringsKt.isBlank(str) || !z7) {
            return Journey.Connection;
        }
        if (!z6 && (!romProfile.getSuperSync() || !workflowState.getEffectiveLocalPreparation())) {
            return Journey.Download;
        }
        if (list.isEmpty() || workflowState.getBasicReady()) {
            return access != Access.Active ? Journey.Activate : Journey.Install;
        }
        return Journey.Choose;
    }

    /* JADX WARN: Code duplicated, block: B:160:0x02d5  */
    public static Cta resolvePrimaryCta$app(JourneySnapshot journeySnapshot, WorkflowState workflowState, Journey journey, Cta cta, List list, boolean z, Function1 function1, Function0 function0) {
        boolean z2;
        ServiceOffer serviceOfferOfferFor;
        int i;
        boolean z3 = workflowState.reporting;
        boolean z4 = workflowState.ueCatalogLive;
        boolean z5 = workflowState.startedSession;
        boolean z6 = workflowState.catalogLoading;
        RomProfile romProfile = workflowState.profile;
        DeviceInfo deviceInfo = workflowState.device;
        journey.getClass();
        cta.getClass();
        boolean z7 = false;
        if (journey != Journey.Choose || z5) {
            if (!z) {
                return cta;
            }
            ArrayList arrayListSelectableProfiles$default = RomProfileKt.selectableProfiles$default(workflowState.profiles);
            if (!arrayListSelectableProfiles$default.isEmpty()) {
                int size = arrayListSelectableProfiles$default.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayListSelectableProfiles$default.get(i2);
                    i2++;
                    RomProfile romProfile2 = (RomProfile) obj;
                    if (WorkflowUiKt.offered$default(workflowState, romProfile2, false, 2) && romProfile2.matches(deviceInfo.fingerprint, deviceInfo.kernel, deviceInfo.version, deviceInfo.projectId)) {
                        return new Cta(journeySnapshot.selectedGoal == null ? R.string.goal_pick : R.string.goal_pick_option, false, false, true, null, false, null, 116);
                    }
                }
            }
            boolean z8 = (workflowState.getRunning() || z3) ? false : true;
            RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda22 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 12);
            remoteLabUiKt$$ExternalSyntheticLambda22.f$0 = function1;
            VarHandle.storeStoreFence();
            return new Cta(R.string.choose_support, z8, false, false, null, false, remoteLabUiKt$$ExternalSyntheticLambda22, 60);
        }
        boolean zIsEffectiveVivoGnssCardSelected = UeWorkflowUiKt.isEffectiveVivoGnssCardSelected(workflowState, list);
        int i3 = R.string.ue_vivo_rf_continue;
        if (zIsEffectiveVivoGnssCardSelected) {
            VivoGnssUnifiedEvaluation vivoGnssUnifiedEvaluationVivoGnssEvaluation = workflowState.vivoGnssEvaluation();
            boolean z9 = workflowState.vivoGnssQuickFixRunning;
            boolean z10 = vivoGnssUnifiedEvaluationVivoGnssEvaluation.deepActive;
            VivoGnssDeepCapability vivoGnssDeepCapability = vivoGnssUnifiedEvaluationVivoGnssEvaluation.capability;
            boolean z11 = vivoGnssDeepCapability == VivoGnssDeepCapability.STANDALONE_GNSS_V2;
            boolean z12 = vivoGnssDeepCapability == VivoGnssDeepCapability.BUNDLED_IN_RF_UPGRADE;
            String strResolveVivoGnssActiveMethod$app = resolveVivoGnssActiveMethod$app(workflowState, vivoGnssUnifiedEvaluationVivoGnssEvaluation);
            boolean z13 = workflowState.getRunning() || workflowState.rootBusy || z9;
            if (!strResolveVivoGnssActiveMethod$app.equals("deep")) {
                boolean z14 = workflowState.vivoGnssColdReset;
                UiAction uiAction = z14 ? UiAction.RunVivoGnssQuickFixReset.INSTANCE : UiAction.RunVivoGnssQuickFix.INSTANCE;
                if (z9) {
                    i = R.string.vivo_gnss_cta_running;
                } else if (!workflowState.connectionReady) {
                    i = R.string.vivo_gnss_cta_connect_run;
                } else if (z14) {
                    i = R.string.vivo_gnss_action_cold_reset;
                } else {
                    i = vivoGnssUnifiedEvaluationVivoGnssEvaluation.tier1Active ? R.string.vivo_gnss_cta_quick_rerun : R.string.vivo_gnss_cta_quick_run;
                }
                int i4 = i;
                WorkflowUiKt$$ExternalSyntheticLambda142 workflowUiKt$$ExternalSyntheticLambda142 = new WorkflowUiKt$$ExternalSyntheticLambda142((byte) 1);
                workflowUiKt$$ExternalSyntheticLambda142.f$0 = function1;
                workflowUiKt$$ExternalSyntheticLambda142.f$1 = uiAction;
                VarHandle.storeStoreFence();
                return new Cta(i4, !z13, false, false, null, false, workflowUiKt$$ExternalSyntheticLambda142, 60);
            }
            if (z11 && z10 && workflowState.vivoGnssDeepRevert) {
                z7 = true;
            }
            if (z7) {
                i3 = R.string.ue_vivo_gnss_deep_mode_revert;
            } else if (vivoGnssUnifiedEvaluationVivoGnssEvaluation.deepV3UpgradeAvailable) {
                i3 = R.string.vivo_gnss_cta_deep_v3_upgrade;
            } else if (z12) {
                i3 = R.string.vivo_gnss_cta_bundled_rf_continue;
            } else if (z10) {
                i3 = R.string.vivo_gnss_cta_deep_rerun;
            }
            int i5 = i3;
            CheckboxKt$$ExternalSyntheticLambda0 checkboxKt$$ExternalSyntheticLambda0 = new CheckboxKt$$ExternalSyntheticLambda0((byte) 2);
            checkboxKt$$ExternalSyntheticLambda0.f$0 = function1;
            checkboxKt$$ExternalSyntheticLambda0.f$1 = z7;
            VarHandle.storeStoreFence();
            return new Cta(i5, !z13, false, false, null, false, checkboxKt$$ExternalSyntheticLambda0, 60);
        }
        if (list.isEmpty()) {
            if (z6 && !z4) {
                return new Cta(R.string.ue_catalog_loading_action, false, false, false, null, false, null, 124);
            }
            if (!z4) {
                boolean z15 = (workflowState.getRunning() || z6) ? false : true;
                RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda23 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 6);
                remoteLabUiKt$$ExternalSyntheticLambda23.f$0 = function1;
                VarHandle.storeStoreFence();
                return new Cta(R.string.ue_catalog_retry_action, z15, false, false, null, false, remoteLabUiKt$$ExternalSyntheticLambda23, 60);
            }
            if (UeWorkflowUiKt.ueNonEcosystemDeviceBrand(deviceInfo) != null) {
                RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda24 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 7);
                remoteLabUiKt$$ExternalSyntheticLambda24.f$0 = function1;
                VarHandle.storeStoreFence();
                return new Cta(R.string.ue_unsupported_brand_cta, false, false, false, null, false, remoteLabUiKt$$ExternalSyntheticLambda24, 62);
            }
            if (UeWorkflowUiKt.ueVivoOtaUpgradeRequired(deviceInfo) != null) {
                boolean z16 = (workflowState.getRunning() || z6) ? false : true;
                RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda25 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 8);
                remoteLabUiKt$$ExternalSyntheticLambda25.f$0 = function1;
                VarHandle.storeStoreFence();
                return new Cta(R.string.ue_old_kernel_recheck, z16, false, false, null, false, remoteLabUiKt$$ExternalSyntheticLambda25, 60);
            }
            UeKernelMismatch ueKernelMismatch = workflowState.ueKernelMismatch;
            if ((ueKernelMismatch != null ? ueKernelMismatch.kind : null) == UeKernelMismatchKind.OLDER_NEEDS_OTA) {
                boolean z17 = (workflowState.getRunning() || z6) ? false : true;
                RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda26 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 9);
                remoteLabUiKt$$ExternalSyntheticLambda26.f$0 = function1;
                VarHandle.storeStoreFence();
                return new Cta(R.string.ue_old_kernel_recheck, z17, false, false, null, false, remoteLabUiKt$$ExternalSyntheticLambda26, 60);
            }
            if (!ueHasVisibleTargetCards(workflowState) && workflowState.ueNewKernelPending) {
                return unsupportedBuildCta(workflowState, R.string.ue_new_kernel_send, function1);
            }
            if (UeWorkflowUiKt.ueVivoRfAlreadyCompatibleDevice(deviceInfo) && UeWorkflowUiKt.ueShowVivoGnssUtilityCard$default(deviceInfo)) {
                return new Cta(R.string.ue_pick_flow, false, false, true, null, false, null, 116);
            }
            if (UeWorkflowUiKt.ueVivoRejectionReason(deviceInfo, false) == null && !ueHasVisibleTargetCards(workflowState)) {
                return unsupportedBuildCta(workflowState, R.string.choose_support, function1);
            }
            boolean z18 = (workflowState.getRunning() || z3) ? false : true;
            RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda27 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 10);
            remoteLabUiKt$$ExternalSyntheticLambda27.f$0 = function1;
            VarHandle.storeStoreFence();
            return new Cta(R.string.choose_support, z18, false, false, null, false, remoteLabUiKt$$ExternalSyntheticLambda27, 60);
        }
        UeCatalog.UpgradeHint upgradeHint = workflowState.activeUpgradeHint;
        if (upgradeHint != null && upgradeHint.mode.equals("require_ota")) {
            boolean z19 = (workflowState.getRunning() || z6) ? false : true;
            RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda28 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 11);
            remoteLabUiKt$$ExternalSyntheticLambda28.f$0 = function1;
            VarHandle.storeStoreFence();
            return new Cta(R.string.ue_old_kernel_recheck, z19, false, false, null, false, remoteLabUiKt$$ExternalSyntheticLambda28, 60);
        }
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((UeReleaseGroup) it.next()).contains(romProfile)) {
                    boolean z20 = (workflowState.basicChecks.isEmpty() || workflowState.getBasicReady()) ? false : true;
                    boolean zIsActiveFlowPaused = workflowState.isActiveFlowPaused();
                    boolean zContains = ArraysKt.toSet(new String[]{"deep_reoptimize", "revert"}).contains(workflowState.getVivoRfMode());
                    if (romProfile.getVivoRfUpgrade()) {
                        VivoNvBackup vivoNvBackup = VivoNvBackup.INSTANCE;
                        if (!VivoNvBackup.isVivoRfOptimizedOnDevice(deviceInfo, workflowState.vivoRfAppliedRev, workflowState.vivoHasRfOriginRecord) || zContains || workflowState.access == Access.Active || z5) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                    } else {
                        z2 = false;
                    }
                    if (zIsActiveFlowPaused) {
                        return new Cta((romProfile.getVivoCnCamera() && (serviceOfferOfferFor = workflowState.offerFor(romProfile.id)) != null && serviceOfferOfferFor.getRollbackOnly()) ? R.string.ue_vivo_cn_camera_maintenance_cta : R.string.ue_flow_maintenance_cta, false, false, false, null, false, null, 124);
                    }
                    if (z2) {
                        return new Cta(R.string.ue_vivo_rf_already_optimized_cta, false, false, false, null, false, null, 124);
                    }
                    if (workflowState.wipe) {
                        i3 = R.string.ue_continue_wipe;
                    } else if (romProfile.getVivoRfUpgrade()) {
                        String vivoRfMode = workflowState.getVivoRfMode();
                        if (vivoRfMode.equals("deep_reoptimize")) {
                            i3 = R.string.ue_vivo_rf_deep_continue;
                        } else if (vivoRfMode.equals("revert")) {
                            i3 = R.string.ue_vivo_rf_revert_continue;
                        }
                    } else if (romProfile.getVivoCnCamera()) {
                        if (workflowState.getVivoCnCameraMode().equals("rollback")) {
                            i3 = R.string.ue_vivo_cn_camera_rollback_continue;
                        } else {
                            i3 = deviceInfo.vivoCnCameraInstalled ? R.string.ue_vivo_cn_camera_reinstall_continue : R.string.ue_vivo_cn_camera_continue;
                        }
                    } else if (!romProfile.getVivoZaloAudio()) {
                        i3 = romProfile.getVivoDeviceNotice() ? R.string.ue_vivo_device_notice_continue : R.string.ue_continue_keep;
                    } else if (workflowState.reversibleFlow.getZaloAudioRevert() && Intrinsics.areEqual(deviceInfo.vivoZaloAudioOptimized, Boolean.TRUE)) {
                        i3 = R.string.ue_vivo_zalo_audio_revert_continue;
                    } else {
                        i3 = Intrinsics.areEqual(deviceInfo.vivoZaloAudioOptimized, Boolean.TRUE) ? R.string.ue_vivo_zalo_audio_refresh_continue : R.string.ue_vivo_zalo_audio_continue;
                    }
                    return new Cta(i3, (workflowState.getRunning() || !workflowState.supported || z20) ? false : true, false, false, null, false, function0, 60);
                }
            }
        }
        return new Cta(R.string.ue_pick_flow, false, false, true, null, false, null, 116);
    }

    public static String resolveVivoGnssActiveMethod$app(WorkflowState workflowState, VivoGnssUnifiedEvaluation vivoGnssUnifiedEvaluation) {
        boolean z = vivoGnssUnifiedEvaluation.deepV3UpgradeAvailable;
        boolean z2 = vivoGnssUnifiedEvaluation.deepActive;
        VivoGnssDeepCapability vivoGnssDeepCapability = vivoGnssUnifiedEvaluation.capability;
        boolean z3 = false;
        boolean z4 = vivoGnssDeepCapability == VivoGnssDeepCapability.STANDALONE_GNSS_V2;
        boolean z5 = vivoGnssDeepCapability == VivoGnssDeepCapability.BUNDLED_IN_RF_UPGRADE;
        boolean z6 = z5 && z2 && !z;
        if (z4 || (z5 && !z6)) {
            z3 = true;
        }
        String str = ((!z4 || z2) && !z) ? "quick" : "deep";
        String str2 = workflowState.vivoGnssMethod;
        if (Intrinsics.areEqual(str2, "deep")) {
            if (z3) {
                return "deep";
            }
        } else if (!Intrinsics.areEqual(str2, "quick")) {
            return str;
        }
        return "quick";
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0246  */
    /* JADX WARN: Code duplicated, block: B:101:0x027e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0284  */
    /* JADX WARN: Code duplicated, block: B:107:0x02c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:110:0x02ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:113:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:114:0x030e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x0310  */
    /* JADX WARN: Code duplicated, block: B:116:0x0349  */
    /* JADX WARN: Code duplicated, block: B:117:0x0380 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x0382  */
    /* JADX WARN: Code duplicated, block: B:120:0x038c  */
    /* JADX WARN: Code duplicated, block: B:123:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:128:0x040d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0414  */
    /* JADX WARN: Code duplicated, block: B:134:0x0454  */
    /* JADX WARN: Code duplicated, block: B:137:0x045e  */
    /* JADX WARN: Code duplicated, block: B:139:0x0468  */
    /* JADX WARN: Code duplicated, block: B:141:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:144:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:145:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:81:0x01df  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:93:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:95:0x0203 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0205  */
    /* JADX WARN: Code duplicated, block: B:98:0x020b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0244 A[DONT_INVERT] */
    public static JourneySnapshot syncWorkflow(JourneySnapshot journeySnapshot, WorkflowState workflowState) {
        KeepGate.Result.Hidden hidden;
        KeepGate.Result.Hidden hidden2;
        String str;
        String str2;
        String str3;
        ServiceReceipt serviceReceipt;
        String str4;
        String str5;
        String str6;
        String str7;
        JourneySnapshot journeySnapshot2;
        JourneySnapshot journeySnapshotCopy$default;
        JourneySnapshot journeySnapshotCopy$default2;
        JourneySnapshot journeySnapshot3;
        boolean z;
        boolean z2;
        String str8;
        JourneySnapshot journeySnapshotCopy$default3;
        JourneySnapshot journeySnapshotCopy$default4;
        JourneySnapshot journeySnapshot4;
        JourneySnapshot journeySnapshotCopy$default5;
        String str9;
        JourneySnapshot journeySnapshot5;
        Journey journeyResolveActiveStep;
        boolean z3;
        RomProfile romProfile = workflowState.profile;
        String str10 = romProfile.id;
        DeviceInfo deviceInfo = workflowState.device;
        ServiceReceipt serviceReceipt2 = workflowState.serviceReceipt;
        String strJoinToString$default = CollectionsKt.joinToString$default(deviceInfo.getSourceIdentity(), "\u001f", null, null, null, 62);
        String str11 = workflowState.sessionId;
        String str12 = romProfile.hash;
        String str13 = romProfile.id;
        String str14 = serviceReceipt2 != null ? serviceReceipt2.requestId : null;
        String str15 = "";
        if (str14 == null) {
            str14 = "";
        }
        KeepGate.Result.Hidden hidden3 = workflowState.keepRefusal;
        Pair pair = workflowState.keepRefusalEntry;
        if (hidden3 != null || pair != null) {
            str15 = (hidden3 != null ? hidden3.reason : null) + ":" + (hidden3 != null ? hidden3.cause : null) + ":" + (pair != null ? (String) pair.first : null) + ":" + ((pair == null || (hidden2 = (KeepGate.Result.Hidden) pair.second) == null) ? null : hidden2.reason) + ":" + ((pair == null || (hidden = (KeepGate.Result.Hidden) pair.second) == null) ? null : hidden.cause);
        }
        String str16 = str15;
        String str17 = journeySnapshot.scopeSourceIdentity;
        String str18 = journeySnapshot.scopeProfileId;
        String str19 = journeySnapshot.scopeProfileHash;
        String str20 = journeySnapshot.scopeChoiceKey;
        String str21 = journeySnapshot.scopeSessionId;
        boolean z4 = str17.length() > 0 && !journeySnapshot.scopeSourceIdentity.equals(strJoinToString$default);
        boolean z5 = str20.length() > 0 && !str20.equals(str10);
        boolean z6 = (str21.length() > 0 || str19.length() > 0) && !(str21.equals(str11) && str19.equals(str12));
        boolean z7 = str18.length() > 0 || str21.length() > 0;
        boolean z8 = z7 && !(str18.equals(str13) && str21.equals(str11));
        if (!z4) {
            str = str13;
            str2 = str10;
            str3 = strJoinToString$default;
            serviceReceipt = serviceReceipt2;
            str4 = str11;
            str5 = str12;
            str6 = str14;
            str7 = str16;
            if (z5) {
                journeySnapshot2 = journeySnapshot;
                journeySnapshotCopy$default2 = JourneySnapshot.copy$default(journeySnapshot2, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16777210);
            } else {
                journeySnapshot2 = journeySnapshot;
                journeySnapshotCopy$default = journeySnapshot2;
            }
            if (z6) {
                journeySnapshotCopy$default = JourneySnapshot.copy$default(journeySnapshotCopy$default, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16752415);
            }
            journeySnapshot3 = journeySnapshotCopy$default;
            if (serviceReceipt != null) {
                z = true;
            } else {
                z = false;
            }
            if (StringsKt.isBlank(str6)) {
                z2 = false;
            } else if (serviceReceipt != null) {
                z2 = true;
                if (serviceReceipt.getRenewable()) {
                    z2 = false;
                }
            } else {
                z2 = true;
            }
            List list = JourneyKt.ueSteps;
            if (!z7) {
                if (StringsKt.isBlank(str6)) {
                    if ((serviceReceipt != null ? serviceReceipt.usdtClaim : null) == null) {
                        journeySnapshotCopy$default3 = JourneySnapshot.copy$default(journeySnapshot3, false, false, false, false, null, false, 0, false, null, null, null, false, 1, true, false, false, null, null, null, null, null, null, null, null, 16764927);
                    } else if (z) {
                        journeySnapshotCopy$default3 = JourneySnapshot.copy$default(journeySnapshot3, false, false, false, false, null, false, 0, false, null, null, null, false, 0, true, false, false, null, null, null, null, null, null, null, null, 16769023);
                    } else {
                        journeySnapshotCopy$default4 = journeySnapshot3;
                        if (!journeySnapshotCopy$default4.activationTabUserSelected) {
                            journeySnapshotCopy$default3 = JourneySnapshot.copy$default(journeySnapshotCopy$default4, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16773119);
                        }
                    }
                } else if (z) {
                    journeySnapshotCopy$default3 = JourneySnapshot.copy$default(journeySnapshot3, false, false, false, false, null, false, 0, false, null, null, null, false, 0, true, false, false, null, null, null, null, null, null, null, null, 16769023);
                } else {
                    journeySnapshotCopy$default4 = journeySnapshot3;
                    if (!journeySnapshotCopy$default4.activationTabUserSelected) {
                        journeySnapshotCopy$default3 = JourneySnapshot.copy$default(journeySnapshotCopy$default4, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16773119);
                    }
                }
                str8 = str6;
                journeySnapshot4 = journeySnapshotCopy$default3;
                if (workflowState.connectionReady || !journeySnapshot4.connectForChoice) {
                    journeySnapshotCopy$default5 = journeySnapshot4;
                } else {
                    journeySnapshotCopy$default5 = JourneySnapshot.copy$default(journeySnapshot4, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16777207);
                }
                if (str7.length() > 0) {
                    str9 = str7;
                    if (!str9.equals(journeySnapshot2.scopeKeepRefusalKey)) {
                        journeySnapshotCopy$default5 = JourneySnapshot.copy$default(journeySnapshotCopy$default5, false, true, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16775676);
                    }
                } else {
                    str9 = str7;
                }
                journeySnapshot5 = journeySnapshotCopy$default5;
                journeyResolveActiveStep = resolveActiveStep(journeySnapshot5, workflowState);
                if (journeyResolveActiveStep == Journey.Activate) {
                    z3 = journeySnapshot5.requestConfirmation;
                } else {
                    z3 = false;
                }
                return JourneySnapshot.copy$default(journeySnapshot5, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, z3, journeyResolveActiveStep, str2, str3, str4, str5, str, str9, str8, 32767);
            }
            if (z8) {
                if (z2) {
                    str8 = str6;
                    if (!str8.equals(journeySnapshot2.scopeRequestId)) {
                        journeySnapshotCopy$default3 = JourneySnapshot.copy$default(journeySnapshot3, false, false, false, false, null, false, 0, false, null, null, null, false, 1, true, false, false, null, null, null, null, null, null, null, null, 16764927);
                    }
                } else {
                    str8 = str6;
                }
                if (z || journeySnapshot3.activationMethodConfirmed) {
                    journeySnapshotCopy$default3 = journeySnapshot3;
                } else {
                    journeySnapshotCopy$default3 = JourneySnapshot.copy$default(journeySnapshot3, false, false, false, false, null, false, 0, false, null, null, null, false, 0, true, false, false, null, null, null, null, null, null, null, null, 16769023);
                }
            } else if (StringsKt.isBlank(str6)) {
                if ((serviceReceipt != null ? serviceReceipt.usdtClaim : null) == null) {
                    journeySnapshotCopy$default4 = JourneySnapshot.copy$default(journeySnapshot3, false, false, false, false, null, false, 0, false, null, null, null, false, 1, true, false, false, null, null, null, null, null, null, null, null, 16715775);
                } else if (z) {
                    journeySnapshotCopy$default4 = JourneySnapshot.copy$default(journeySnapshot3, false, false, false, false, null, false, 0, false, null, null, null, false, 0, true, false, false, null, null, null, null, null, null, null, null, 16715775);
                } else {
                    journeySnapshotCopy$default4 = JourneySnapshot.copy$default(journeySnapshot3, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16715775);
                }
            } else if (z) {
                journeySnapshotCopy$default4 = JourneySnapshot.copy$default(journeySnapshot3, false, false, false, false, null, false, 0, false, null, null, null, false, 0, true, false, false, null, null, null, null, null, null, null, null, 16715775);
            } else {
                journeySnapshotCopy$default4 = JourneySnapshot.copy$default(journeySnapshot3, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16715775);
            }
            journeySnapshot4 = journeySnapshotCopy$default3;
            if (workflowState.connectionReady) {
                journeySnapshotCopy$default5 = journeySnapshot4;
            } else {
                journeySnapshotCopy$default5 = journeySnapshot4;
            }
            if (str7.length() > 0) {
                str9 = str7;
                if (!str9.equals(journeySnapshot2.scopeKeepRefusalKey)) {
                    journeySnapshotCopy$default5 = JourneySnapshot.copy$default(journeySnapshotCopy$default5, false, true, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16775676);
                }
            } else {
                str9 = str7;
            }
            journeySnapshot5 = journeySnapshotCopy$default5;
            journeyResolveActiveStep = resolveActiveStep(journeySnapshot5, workflowState);
            if (journeyResolveActiveStep == Journey.Activate) {
                z3 = journeySnapshot5.requestConfirmation;
            } else {
                z3 = false;
            }
            return JourneySnapshot.copy$default(journeySnapshot5, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, z3, journeyResolveActiveStep, str2, str3, str4, str5, str, str9, str8, 32767);
            journeySnapshotCopy$default3 = journeySnapshotCopy$default4;
            str8 = str6;
            journeySnapshot4 = journeySnapshotCopy$default3;
            if (workflowState.connectionReady) {
                journeySnapshotCopy$default5 = journeySnapshot4;
            } else {
                journeySnapshotCopy$default5 = journeySnapshot4;
            }
            if (str7.length() > 0) {
                str9 = str7;
                if (!str9.equals(journeySnapshot2.scopeKeepRefusalKey)) {
                    journeySnapshotCopy$default5 = JourneySnapshot.copy$default(journeySnapshotCopy$default5, false, true, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16775676);
                }
            } else {
                str9 = str7;
            }
            journeySnapshot5 = journeySnapshotCopy$default5;
            journeyResolveActiveStep = resolveActiveStep(journeySnapshot5, workflowState);
            if (journeyResolveActiveStep == Journey.Activate) {
                z3 = journeySnapshot5.requestConfirmation;
            } else {
                z3 = false;
            }
            return JourneySnapshot.copy$default(journeySnapshot5, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, z3, journeyResolveActiveStep, str2, str3, str4, str5, str, str9, str8, 32767);
        }
        str6 = str14;
        str7 = str16;
        str = str13;
        str2 = str10;
        str3 = strJoinToString$default;
        str4 = str11;
        str5 = str12;
        serviceReceipt = serviceReceipt2;
        journeySnapshotCopy$default2 = JourneySnapshot.copy$default(journeySnapshot, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16775418);
        journeySnapshot2 = journeySnapshot;
        journeySnapshotCopy$default = journeySnapshotCopy$default2;
        if (z6) {
            journeySnapshotCopy$default = JourneySnapshot.copy$default(journeySnapshotCopy$default, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16752415);
        }
        journeySnapshot3 = journeySnapshotCopy$default;
        if (serviceReceipt != null) {
            z = true;
        } else {
            z = false;
        }
        if (StringsKt.isBlank(str6)) {
            z2 = false;
        } else if (serviceReceipt != null) {
            z2 = true;
            if (serviceReceipt.getRenewable()) {
                z2 = false;
            }
        } else {
            z2 = true;
        }
        List list2 = JourneyKt.ueSteps;
        if (!z7) {
            if (StringsKt.isBlank(str6)) {
                if ((serviceReceipt != null ? serviceReceipt.usdtClaim : null) == null) {
                    journeySnapshotCopy$default3 = JourneySnapshot.copy$default(journeySnapshot3, false, false, false, false, null, false, 0, false, null, null, null, false, 1, true, false, false, null, null, null, null, null, null, null, null, 16764927);
                } else if (z) {
                    journeySnapshotCopy$default3 = JourneySnapshot.copy$default(journeySnapshot3, false, false, false, false, null, false, 0, false, null, null, null, false, 0, true, false, false, null, null, null, null, null, null, null, null, 16769023);
                } else {
                    journeySnapshotCopy$default4 = journeySnapshot3;
                    if (!journeySnapshotCopy$default4.activationTabUserSelected) {
                        journeySnapshotCopy$default3 = JourneySnapshot.copy$default(journeySnapshotCopy$default4, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16773119);
                    }
                }
            } else if (z) {
                journeySnapshotCopy$default3 = JourneySnapshot.copy$default(journeySnapshot3, false, false, false, false, null, false, 0, false, null, null, null, false, 0, true, false, false, null, null, null, null, null, null, null, null, 16769023);
            } else {
                journeySnapshotCopy$default4 = journeySnapshot3;
                if (!journeySnapshotCopy$default4.activationTabUserSelected) {
                    journeySnapshotCopy$default3 = JourneySnapshot.copy$default(journeySnapshotCopy$default4, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16773119);
                }
            }
            str8 = str6;
            journeySnapshot4 = journeySnapshotCopy$default3;
            if (workflowState.connectionReady) {
                journeySnapshotCopy$default5 = journeySnapshot4;
            } else {
                journeySnapshotCopy$default5 = journeySnapshot4;
            }
            if (str7.length() > 0) {
                str9 = str7;
                if (!str9.equals(journeySnapshot2.scopeKeepRefusalKey)) {
                    journeySnapshotCopy$default5 = JourneySnapshot.copy$default(journeySnapshotCopy$default5, false, true, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16775676);
                }
            } else {
                str9 = str7;
            }
            journeySnapshot5 = journeySnapshotCopy$default5;
            journeyResolveActiveStep = resolveActiveStep(journeySnapshot5, workflowState);
            if (journeyResolveActiveStep == Journey.Activate) {
                z3 = journeySnapshot5.requestConfirmation;
            } else {
                z3 = false;
            }
            return JourneySnapshot.copy$default(journeySnapshot5, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, z3, journeyResolveActiveStep, str2, str3, str4, str5, str, str9, str8, 32767);
        }
        if (z8) {
            if (z2) {
                str8 = str6;
                if (!str8.equals(journeySnapshot2.scopeRequestId)) {
                    journeySnapshotCopy$default3 = JourneySnapshot.copy$default(journeySnapshot3, false, false, false, false, null, false, 0, false, null, null, null, false, 1, true, false, false, null, null, null, null, null, null, null, null, 16764927);
                }
            } else {
                str8 = str6;
            }
            if (z) {
                journeySnapshotCopy$default3 = journeySnapshot3;
            } else {
                journeySnapshotCopy$default3 = journeySnapshot3;
            }
        } else if (StringsKt.isBlank(str6)) {
            if ((serviceReceipt != null ? serviceReceipt.usdtClaim : null) == null) {
                journeySnapshotCopy$default4 = JourneySnapshot.copy$default(journeySnapshot3, false, false, false, false, null, false, 0, false, null, null, null, false, 1, true, false, false, null, null, null, null, null, null, null, null, 16715775);
            } else if (z) {
                journeySnapshotCopy$default4 = JourneySnapshot.copy$default(journeySnapshot3, false, false, false, false, null, false, 0, false, null, null, null, false, 0, true, false, false, null, null, null, null, null, null, null, null, 16715775);
            } else {
                journeySnapshotCopy$default4 = JourneySnapshot.copy$default(journeySnapshot3, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16715775);
            }
        } else if (z) {
            journeySnapshotCopy$default4 = JourneySnapshot.copy$default(journeySnapshot3, false, false, false, false, null, false, 0, false, null, null, null, false, 0, true, false, false, null, null, null, null, null, null, null, null, 16715775);
        } else {
            journeySnapshotCopy$default4 = JourneySnapshot.copy$default(journeySnapshot3, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16715775);
        }
        journeySnapshot4 = journeySnapshotCopy$default3;
        if (workflowState.connectionReady) {
            journeySnapshotCopy$default5 = journeySnapshot4;
        } else {
            journeySnapshotCopy$default5 = journeySnapshot4;
        }
        if (str7.length() > 0) {
            str9 = str7;
            if (!str9.equals(journeySnapshot2.scopeKeepRefusalKey)) {
                journeySnapshotCopy$default5 = JourneySnapshot.copy$default(journeySnapshotCopy$default5, false, true, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16775676);
            }
        } else {
            str9 = str7;
        }
        journeySnapshot5 = journeySnapshotCopy$default5;
        journeyResolveActiveStep = resolveActiveStep(journeySnapshot5, workflowState);
        if (journeyResolveActiveStep == Journey.Activate) {
            z3 = journeySnapshot5.requestConfirmation;
        } else {
            z3 = false;
        }
        return JourneySnapshot.copy$default(journeySnapshot5, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, z3, journeyResolveActiveStep, str2, str3, str4, str5, str, str9, str8, 32767);
        journeySnapshotCopy$default3 = journeySnapshotCopy$default4;
        str8 = str6;
        journeySnapshot4 = journeySnapshotCopy$default3;
        if (workflowState.connectionReady) {
            journeySnapshotCopy$default5 = journeySnapshot4;
        } else {
            journeySnapshotCopy$default5 = journeySnapshot4;
        }
        if (str7.length() > 0) {
            str9 = str7;
            if (!str9.equals(journeySnapshot2.scopeKeepRefusalKey)) {
                journeySnapshotCopy$default5 = JourneySnapshot.copy$default(journeySnapshotCopy$default5, false, true, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, null, null, null, null, null, null, null, null, 16775676);
            }
        } else {
            str9 = str7;
        }
        journeySnapshot5 = journeySnapshotCopy$default5;
        journeyResolveActiveStep = resolveActiveStep(journeySnapshot5, workflowState);
        if (journeyResolveActiveStep == Journey.Activate) {
            z3 = journeySnapshot5.requestConfirmation;
        } else {
            z3 = false;
        }
        return JourneySnapshot.copy$default(journeySnapshot5, false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, z3, journeyResolveActiveStep, str2, str3, str4, str5, str, str9, str8, 32767);
    }

    public static boolean ueHasVisibleTargetCards(WorkflowState workflowState) {
        ArrayList arrayListSelectableProfiles$1 = RomProfileKt.selectableProfiles$1(workflowState.profiles, false);
        ArrayList arrayList = new ArrayList();
        int size = arrayListSelectableProfiles$1.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListSelectableProfiles$1.get(i);
            i++;
            RomProfile romProfile = (RomProfile) obj;
            if (WorkflowUiKt.offered$default(workflowState, romProfile, false, 2)) {
                Map map = UeWorkflowUiKt.VN_CARRIER_VOLTE_SMS_MAP;
                Map map2 = ReversibleFlowSession.BUILTIN_BOM_CAL_PLANS;
                if (!SimUpgrade.isDeepGnssFlow(romProfile)) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayListUeReleaseGroups = Trace.ueReleaseGroups(arrayList);
        if (!arrayListUeReleaseGroups.isEmpty()) {
            int size2 = arrayListUeReleaseGroups.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayListUeReleaseGroups.get(i2);
                i2++;
                UeReleaseGroup ueReleaseGroup = (UeReleaseGroup) obj2;
                if (ueReleaseGroup.enabled(workflowState.device, workflowState.keepRefusalEntry) || ueReleaseGroup.keepProfile != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public static Cta unsupportedBuildCta(WorkflowState workflowState, int i, Function1 function1) {
        RemoteLabInvite remoteLabInvite = workflowState.remoteLabInvite;
        boolean z = workflowState.reporting;
        if (remoteLabInvite == null) {
            TicketCardState ticketCardState = workflowState.ticket;
            TicketCardState ticketCardState2 = null;
            if (ticketCardState != null) {
                TicketStatus ticketStatus = ticketCardState.status;
                if (ticketStatus != null && !ticketStatus.getOpen()) {
                    ticketCardState = null;
                }
                ticketCardState2 = ticketCardState;
            }
            if (ticketCardState2 == null) {
                int i2 = z ? R.string.ue_new_build_request_sending : i;
                boolean z2 = (workflowState.getRunning() || z) ? false : true;
                RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda22 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 5);
                remoteLabUiKt$$ExternalSyntheticLambda22.f$0 = function1;
                VarHandle.storeStoreFence();
                return new Cta(i2, z2, false, false, null, false, remoteLabUiKt$$ExternalSyntheticLambda22, 60);
            }
        }
        boolean z3 = (workflowState.getRunning() || workflowState.catalogLoading) ? false : true;
        RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda23 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 13);
        remoteLabUiKt$$ExternalSyntheticLambda23.f$0 = function1;
        VarHandle.storeStoreFence();
        return new Cta(R.string.ue_new_build_recheck_cta, z3, false, false, null, true, remoteLabUiKt$$ExternalSyntheticLambda23, 28);
    }
}
