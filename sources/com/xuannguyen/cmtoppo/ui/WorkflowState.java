package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.Check;
import com.xuannguyen.cmtoppo.CheckKind;
import com.xuannguyen.cmtoppo.CompletionBoot;
import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.ErrorKind;
import com.xuannguyen.cmtoppo.ErrorSource;
import com.xuannguyen.cmtoppo.Screen;
import com.xuannguyen.cmtoppo.UiText;
import com.xuannguyen.cmtoppo.core.CnCameraMode;
import com.xuannguyen.cmtoppo.core.ConnectionSetup;
import com.xuannguyen.cmtoppo.core.EngineResume;
import com.xuannguyen.cmtoppo.core.KeepGate;
import com.xuannguyen.cmtoppo.core.ReversibleFlowUi;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.SimLockState;
import com.xuannguyen.cmtoppo.core.SourceCompatibility;
import com.xuannguyen.cmtoppo.core.UeCatalog;
import com.xuannguyen.cmtoppo.core.UeKernelMismatch;
import com.xuannguyen.cmtoppo.core.VivoDeviceNoticeFixResult;
import com.xuannguyen.cmtoppo.core.VivoGnssQuickFix;
import com.xuannguyen.cmtoppo.core.VivoGnssQuickFixResult;
import com.xuannguyen.cmtoppo.core.VivoGnssUnifiedEvaluation;
import com.xuannguyen.cmtoppo.core.VivoRfPendingUserPrompt;
import com.xuannguyen.cmtoppo.core.VivoRfPostbootResult;
import com.xuannguyen.cmtoppo.core.VivoRfVerifySummary;
import com.xuannguyen.cmtoppo.core.VivoStage2PostbootResult;
import com.xuannguyen.cmtoppo.core.VivoZaloAudioFixResult;
import com.xuannguyen.cmtoppo.core.WorkerObservation;
import com.xuannguyen.cmtoppo.download.DownloadState;
import com.xuannguyen.cmtoppo.service.Access;
import com.xuannguyen.cmtoppo.service.AppUpdate;
import com.xuannguyen.cmtoppo.service.DebugSessionView;
import com.xuannguyen.cmtoppo.service.RemoteLabInvite;
import com.xuannguyen.cmtoppo.service.ServiceOffer;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import com.xuannguyen.cmtoppo.service.TicketCardState;
import com.xuannguyen.cmtoppo.service.UpdateStage;
import com.xuannguyen.cmtoppo.service.UsdtClaimReceipt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class WorkflowState {
    public final Access access;
    public final boolean accessRecoveryBlocked;
    public final String accessRecoveryNotice;
    public final boolean activationBusy;
    public final boolean activationPolling;
    public final UeCatalog.UpgradeHint activeUpgradeHint;
    public final boolean allOk;
    public final AppUpdate appUpdate;
    public final List basicChecks;
    public final boolean bootDiagnosticAttempted;
    public final String bootDiagnosticStatus;
    public final long bootWaitSeconds;
    public final boolean busy;
    public final boolean canCancelUpdate;
    public final boolean canReplace;
    public final boolean canRun;
    public final boolean canUpdateApp;
    public final String catalogError;
    public final boolean catalogLoading;
    public final boolean checking;
    public final List checks;
    public final boolean completedSession;
    public final CompletionBoot completionBoot;
    public final String connectPortInput;
    public final boolean connectionBusy;
    public final String connectionCode;
    public final String connectionDetail;
    public final String connectionError;
    public final String connectionPermissionError;
    public final boolean connectionReady;
    public final ConnectionSetup connectionSetup;
    public final String connectionStatus;
    public final boolean developerOptions;
    public final DeviceInfo device;
    public final long downloadBytes;
    public final DownloadState downloadState;
    public final boolean downloadsEnabled;
    public final boolean dryRunPassed;
    public final boolean engineCancelVisible;
    public final EngineResume engineResume;
    public final String error;
    public final String errorDetail;
    public final ErrorKind errorKind;
    public final UiText errorMessage;
    public final ErrorSource errorSource;
    public final boolean exportFailed;
    public final String exportStatus;
    public final boolean exporting;
    public final long flashElapsed;
    public final int flashStep;
    public final boolean hasPlan;
    public final long imageBytes;
    public final int imageCount;
    public final int imagesDone;
    public final Long importBytes;
    public final String importName;
    public final boolean installCommitted;
    public final boolean interruptedRoot;
    public final String keepArt;
    public final boolean keepCleanupDone;
    public final boolean keepDataVerified;
    public final String keepRecovery;
    public final KeepGate.Result.Hidden keepRefusal;
    public final Pair keepRefusalEntry;
    public final List keepUsers;
    public final boolean languageChangeAllowed;
    public final DebugSessionView liveDebugSession;
    public final List logs;
    public final ServiceOffer offer;
    public final List offers;
    public final boolean packageReady;
    public final String pairingPortInput;
    public final String paymentCheckError;
    public final long paymentCheckedAt;
    public final Float phaseProgress;
    public final List phaseRemaining;
    public final boolean photosAiLabelApplied;
    public final String photosAiLabelApproval;
    public final boolean photosAiLabelInstalled;
    public final boolean photosAiLabelReady;
    public final boolean photosAiLabelRootReady;
    public final String photosAiLabelStatus;
    public final long prepDone;
    public final int prepStage;
    public final long prepStartedAt;
    public final long prepTotal;
    public final boolean preservationReviewPending;
    public final RomProfile profile;
    public final List profiles;
    public final float progress;
    public final String progressDetail;
    public final boolean rebootPending;
    public final String rebootStatus;
    public final boolean receiptWarning;
    public final String recoveryDisplay;
    public final String recoverySaveStatus;
    public final RemoteLabInvite remoteLabInvite;
    public final String reportCode;
    public final boolean reportContactPending;
    public final boolean reportFailed;
    public final String reportStatus;
    public final boolean reporting;
    public final boolean rescueEditable;
    public final boolean rescueEnabled;
    public final boolean restartedSinceConnected;
    public final ReversibleFlowUi reversibleFlow;
    public final boolean rootBusy;
    public final List rootLines;
    public final boolean rootProbed;
    public final long rootSeconds;
    public final String rootStatus;
    public final boolean runtimePending;
    public final Screen screen;
    public final ServiceReceipt serviceReceipt;
    public final String sessionId;
    public final boolean simFixDetected;
    public final boolean simLockCheckFailed;
    public final boolean simLockChecking;
    public final boolean simLockConfirmed;
    public final SimLockState simLockState;
    public final String simNetworkStatus;
    public final boolean snapshotCleanupAllowed;
    public final String sourceSlot;
    public final String sourceVersion;
    public final boolean startedSession;
    public final String status;
    public final boolean supported;
    public final String targetSlot;
    public final String targetVersion;
    public final boolean temporaryRootReady;
    public final String temporaryRootStatus;
    public final TicketCardState ticket;
    public final Long totalRemaining;
    public final boolean ueCatalogLive;
    public final Integer ueInstallPercent;
    public final UeKernelMismatch ueKernelMismatch;
    public final List ueKernelRoots;
    public final boolean ueNewKernelPending;
    public final boolean updateChecking;
    public final long updateDownloadedBytes;
    public final boolean updateDownloading;
    public final boolean updateInstalling;
    public final UpdateStage updateStage;
    public final String updateStatus;
    public final boolean vivoArbConfirmed;
    public final boolean vivoDeepGnssCandidateAvailable;
    public final boolean vivoDeepGnssStepAdvanceReady;
    public final String vivoDeviceNoticeInitMode;
    public final VivoDeviceNoticeFixResult vivoDeviceNoticeResult;
    public final int vivoDeviceNoticeUptimeWaitSec;
    public final boolean vivoGnssColdReset;
    public final boolean vivoGnssDeepRevert;
    public final boolean vivoGnssIsolateCarGps;
    public final String vivoGnssMethod;
    public final String vivoGnssQuickFixError;
    public final VivoGnssQuickFixResult vivoGnssQuickFixResult;
    public final boolean vivoGnssQuickFixRunning;
    public final boolean vivoGnssSelected;
    public final boolean vivoHasRfOriginRecord;
    public final boolean vivoLiveFullRoot;
    public final boolean vivoPostFixRetryable;
    public final String vivoRfAiDiagCategory;
    public final String vivoRfAiDiagError;
    public final String vivoRfAiDiagId;
    public final int vivoRfAiDiagRound;
    public final boolean vivoRfAiDiagRunning;
    public final String vivoRfAiDiagStatus;
    public final String vivoRfAiDiagSummary;
    public final int vivoRfAppliedRev;
    public final boolean vivoRfCanFollowUp;
    public final boolean vivoRfCandidateAvailable;
    public final List vivoRfChatMessages;
    public final boolean vivoRfEscalationRecommended;
    public final boolean vivoRfFollowUpBusy;
    public final int vivoRfFollowUpRemaining;
    public final boolean vivoRfHasPendingRecipe;
    public final VivoRfHistoryEligibility vivoRfHistoryEligibility;
    public final List vivoRfLiveLogs;
    public final Set vivoRfOtaB28Models;
    public final VivoRfPendingUserPrompt vivoRfPendingPrompt;
    public final VivoRfPostbootResult vivoRfPostbootResult;
    public final boolean vivoRfQuickRecheckRunning;
    public final boolean vivoRfTelemetryDegraded;
    public final List vivoRfUnprovisionedVolteSims;
    public final boolean vivoRfUserRevertedToStock;
    public final String vivoRfUserSymptom;
    public final int vivoRfVerifyRemainingSec;
    public final VivoRfVerifySummary vivoRfVerifySummary;
    public final boolean vivoRfVoiceCallConsent;
    public final boolean vivoSatGpsConfirmed;
    public final boolean vivoStage2Ea56Missing;
    public final VivoStage2PostbootResult vivoStage2PostbootCheck;
    public final boolean vivoStage2PostbootChecking;
    public final VivoZaloAudioFixResult vivoZaloAudioResult;
    public final boolean wipe;
    public final boolean wipeAccepted;
    public final boolean workerAccessRecovery;
    public final String workerCheckFeedback;
    public final WorkerObservation workerObservation;
    public final boolean workerRunning;
    public final boolean writesEnabled;

    public WorkflowState(DeviceInfo deviceInfo, RomProfile romProfile, List list, String str, String str2, String str3, String str4, int i, long j, Screen screen, String str5, boolean z, List list2, Access access, ServiceReceipt serviceReceipt, boolean z2, boolean z3, String str6, boolean z4, String str7, String str8, ServiceOffer serviceOffer, List list3, boolean z5, String str9, AppUpdate appUpdate, boolean z6, boolean z7, boolean z8, boolean z9, UpdateStage updateStage, long j2, boolean z10, String str10, List list4, long j3, boolean z11, long j4, String str11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, WorkerObservation workerObservation, String str12, boolean z21, boolean z22, boolean z23, boolean z24, boolean z25, boolean z26, EngineResume engineResume, boolean z27, boolean z28, CompletionBoot completionBoot, String str13, String str14, List list5, boolean z29, boolean z30, boolean z31, boolean z32, boolean z33, boolean z34, SimLockState simLockState, boolean z35, boolean z36, boolean z37, boolean z38, String str15, boolean z39, boolean z40, boolean z41, ConnectionSetup connectionSetup, String str16, String str17, String str18, boolean z42, String str19, String str20, String str21, String str22, boolean z43, long j5, boolean z44, long j6, String str23, List list6, float f, int i2, String str24, String str25, Float f2, int i3, List list7, Long l, long j7, Integer num, DownloadState downloadState, int i4, long j8, long j9, long j10, boolean z45, String str26, UiText uiText, ErrorKind errorKind, ErrorSource errorSource, String str27, boolean z46, String str28, boolean z47, String str29, boolean z48, boolean z49, boolean z50, boolean z51, String str30, String str31, boolean z52, String str32, boolean z53, boolean z54, String str33, Long l2, boolean z55, String str34, boolean z56, boolean z57, String str35, String str36, boolean z58, boolean z59, TicketCardState ticketCardState, DebugSessionView debugSessionView, RemoteLabInvite remoteLabInvite, List list8, KeepGate.Result.Hidden hidden, Pair pair, boolean z60, UeKernelMismatch ueKernelMismatch, UeCatalog.UpgradeHint upgradeHint, boolean z61, List list9, boolean z62, boolean z63, ReversibleFlowUi reversibleFlowUi, boolean z64, boolean z65, boolean z66, VivoStage2PostbootResult vivoStage2PostbootResult, boolean z67, boolean z68, String str37, Set set, int i5, boolean z69, String str38, String str39, int i6, boolean z70, String str40, String str41, boolean z71, String str42, List list10, List list11, VivoRfPendingUserPrompt vivoRfPendingUserPrompt, VivoRfVerifySummary vivoRfVerifySummary, int i7, boolean z72, boolean z73, boolean z74, int i8, boolean z75, List list12, VivoRfPostbootResult vivoRfPostbootResult, boolean z76, VivoRfHistoryEligibility vivoRfHistoryEligibility, boolean z77, VivoZaloAudioFixResult vivoZaloAudioFixResult, VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult, String str43, int i9, VivoGnssQuickFixResult vivoGnssQuickFixResult, boolean z78, String str44, boolean z79, boolean z80, boolean z81, String str45, boolean z82, boolean z83, boolean z84, boolean z85, boolean z86) {
        deviceInfo.getClass();
        romProfile.getClass();
        list.getClass();
        str.getClass();
        str2.getClass();
        screen.getClass();
        str5.getClass();
        list2.getClass();
        access.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        list3.getClass();
        str9.getClass();
        str10.getClass();
        list4.getClass();
        str11.getClass();
        workerObservation.getClass();
        str12.getClass();
        engineResume.getClass();
        str13.getClass();
        str14.getClass();
        list5.getClass();
        simLockState.getClass();
        str15.getClass();
        connectionSetup.getClass();
        str16.getClass();
        str17.getClass();
        str18.getClass();
        str19.getClass();
        str20.getClass();
        str21.getClass();
        str22.getClass();
        str23.getClass();
        list6.getClass();
        str24.getClass();
        str25.getClass();
        list7.getClass();
        str26.getClass();
        uiText.getClass();
        str27.getClass();
        str28.getClass();
        str29.getClass();
        str30.getClass();
        str31.getClass();
        str32.getClass();
        str33.getClass();
        str34.getClass();
        str35.getClass();
        list8.getClass();
        reversibleFlowUi.getClass();
        str37.getClass();
        set.getClass();
        str38.getClass();
        str39.getClass();
        str40.getClass();
        str41.getClass();
        str42.getClass();
        list10.getClass();
        list11.getClass();
        list12.getClass();
        vivoRfHistoryEligibility.getClass();
        str43.getClass();
        str44.getClass();
        str45.getClass();
        this.device = deviceInfo;
        this.profile = romProfile;
        this.profiles = list;
        this.sourceVersion = str;
        this.targetVersion = str2;
        this.sourceSlot = str3;
        this.targetSlot = str4;
        this.imageCount = i;
        this.imageBytes = j;
        this.screen = screen;
        this.sessionId = str5;
        this.preservationReviewPending = z;
        this.checks = list2;
        this.access = access;
        this.serviceReceipt = serviceReceipt;
        this.activationBusy = z2;
        this.activationPolling = z3;
        this.recoveryDisplay = str6;
        this.accessRecoveryBlocked = z4;
        this.accessRecoveryNotice = str7;
        this.recoverySaveStatus = str8;
        this.offer = serviceOffer;
        this.offers = list3;
        this.catalogLoading = z5;
        this.catalogError = str9;
        this.appUpdate = appUpdate;
        this.canUpdateApp = z6;
        this.updateChecking = z7;
        this.updateDownloading = z8;
        this.updateInstalling = z9;
        this.updateStage = updateStage;
        this.updateDownloadedBytes = j2;
        this.canCancelUpdate = z10;
        this.updateStatus = str10;
        this.basicChecks = list4;
        this.downloadBytes = j3;
        this.checking = z11;
        this.paymentCheckedAt = j4;
        this.paymentCheckError = str11;
        this.writesEnabled = z12;
        this.runtimePending = z13;
        this.downloadsEnabled = z14;
        this.supported = z15;
        this.canReplace = z16;
        this.canRun = z17;
        this.allOk = z18;
        this.busy = z19;
        this.workerRunning = z20;
        this.workerObservation = workerObservation;
        this.workerCheckFeedback = str12;
        this.workerAccessRecovery = z21;
        this.startedSession = z22;
        this.interruptedRoot = z23;
        this.completedSession = z24;
        this.snapshotCleanupAllowed = z25;
        this.installCommitted = z26;
        this.engineResume = engineResume;
        this.engineCancelVisible = z27;
        this.keepDataVerified = z28;
        this.completionBoot = completionBoot;
        this.keepRecovery = str13;
        this.keepArt = str14;
        this.keepUsers = list5;
        this.packageReady = z29;
        this.hasPlan = z30;
        this.wipe = z31;
        this.wipeAccepted = z32;
        this.rescueEnabled = z33;
        this.rescueEditable = z34;
        this.simLockState = simLockState;
        this.simFixDetected = z35;
        this.simLockConfirmed = z36;
        this.simLockChecking = z37;
        this.simLockCheckFailed = z38;
        this.simNetworkStatus = str15;
        this.connectionReady = z39;
        this.restartedSinceConnected = z40;
        this.developerOptions = z41;
        this.connectionSetup = connectionSetup;
        this.connectionCode = str16;
        this.pairingPortInput = str17;
        this.connectPortInput = str18;
        this.connectionBusy = z42;
        this.connectionStatus = str19;
        this.connectionDetail = str20;
        this.connectionError = str21;
        this.connectionPermissionError = str22;
        this.rootProbed = z43;
        this.bootWaitSeconds = j5;
        this.rootBusy = z44;
        this.rootSeconds = j6;
        this.rootStatus = str23;
        this.rootLines = list6;
        this.progress = f;
        this.flashStep = i2;
        this.status = str24;
        this.progressDetail = str25;
        this.phaseProgress = f2;
        this.imagesDone = i3;
        this.phaseRemaining = list7;
        this.totalRemaining = l;
        this.flashElapsed = j7;
        this.ueInstallPercent = num;
        this.downloadState = downloadState;
        this.prepStage = i4;
        this.prepDone = j8;
        this.prepTotal = j9;
        this.prepStartedAt = j10;
        this.dryRunPassed = z45;
        this.error = str26;
        this.errorMessage = uiText;
        this.errorKind = errorKind;
        this.errorSource = errorSource;
        this.errorDetail = str27;
        this.languageChangeAllowed = z46;
        this.temporaryRootStatus = str28;
        this.temporaryRootReady = z47;
        this.photosAiLabelStatus = str29;
        this.photosAiLabelReady = z48;
        this.photosAiLabelApplied = z49;
        this.photosAiLabelInstalled = z50;
        this.photosAiLabelRootReady = z51;
        this.photosAiLabelApproval = str30;
        this.bootDiagnosticStatus = str31;
        this.bootDiagnosticAttempted = z52;
        this.rebootStatus = str32;
        this.receiptWarning = z53;
        this.rebootPending = z54;
        this.importName = str33;
        this.importBytes = l2;
        this.exporting = z55;
        this.exportStatus = str34;
        this.exportFailed = z56;
        this.reporting = z57;
        this.reportStatus = str35;
        this.reportCode = str36;
        this.reportFailed = z58;
        this.reportContactPending = z59;
        this.ticket = ticketCardState;
        this.liveDebugSession = debugSessionView;
        this.remoteLabInvite = remoteLabInvite;
        this.logs = list8;
        this.keepRefusal = hidden;
        this.keepRefusalEntry = pair;
        this.ueNewKernelPending = z60;
        this.ueKernelMismatch = ueKernelMismatch;
        this.activeUpgradeHint = upgradeHint;
        this.ueCatalogLive = z61;
        this.ueKernelRoots = list9;
        this.vivoLiveFullRoot = z62;
        this.keepCleanupDone = z63;
        this.reversibleFlow = reversibleFlowUi;
        this.vivoPostFixRetryable = z64;
        this.vivoArbConfirmed = z65;
        this.vivoSatGpsConfirmed = z66;
        this.vivoStage2PostbootCheck = vivoStage2PostbootResult;
        this.vivoStage2PostbootChecking = z67;
        this.vivoStage2Ea56Missing = z68;
        this.vivoRfUserSymptom = str37;
        this.vivoRfOtaB28Models = set;
        this.vivoRfAppliedRev = i5;
        this.vivoRfAiDiagRunning = z69;
        this.vivoRfAiDiagId = str38;
        this.vivoRfAiDiagStatus = str39;
        this.vivoRfAiDiagRound = i6;
        this.vivoRfVoiceCallConsent = z70;
        this.vivoRfAiDiagCategory = str40;
        this.vivoRfAiDiagSummary = str41;
        this.vivoRfEscalationRecommended = z71;
        this.vivoRfAiDiagError = str42;
        this.vivoRfLiveLogs = list10;
        this.vivoRfChatMessages = list11;
        this.vivoRfPendingPrompt = vivoRfPendingUserPrompt;
        this.vivoRfVerifySummary = vivoRfVerifySummary;
        this.vivoRfVerifyRemainingSec = i7;
        this.vivoRfQuickRecheckRunning = z72;
        this.vivoRfFollowUpBusy = z73;
        this.vivoRfCanFollowUp = z74;
        this.vivoRfFollowUpRemaining = i8;
        this.vivoRfTelemetryDegraded = z75;
        this.vivoRfUnprovisionedVolteSims = list12;
        this.vivoRfPostbootResult = vivoRfPostbootResult;
        this.vivoRfHasPendingRecipe = z76;
        this.vivoRfHistoryEligibility = vivoRfHistoryEligibility;
        this.vivoRfCandidateAvailable = z77;
        this.vivoZaloAudioResult = vivoZaloAudioFixResult;
        this.vivoDeviceNoticeResult = vivoDeviceNoticeFixResult;
        this.vivoDeviceNoticeInitMode = str43;
        this.vivoDeviceNoticeUptimeWaitSec = i9;
        this.vivoGnssQuickFixResult = vivoGnssQuickFixResult;
        this.vivoGnssQuickFixRunning = z78;
        this.vivoGnssQuickFixError = str44;
        this.vivoHasRfOriginRecord = z79;
        this.vivoRfUserRevertedToStock = z80;
        this.vivoGnssSelected = z81;
        this.vivoGnssMethod = str45;
        this.vivoGnssColdReset = z82;
        this.vivoGnssIsolateCarGps = z83;
        this.vivoGnssDeepRevert = z84;
        this.vivoDeepGnssCandidateAvailable = z85;
        this.vivoDeepGnssStepAdvanceReady = z86;
    }

    public static WorkflowState copy$default(WorkflowState workflowState, RomProfile romProfile, boolean z, ConnectionSetup connectionSetup, ReversibleFlowUi reversibleFlowUi, int i, int i2, int i3, int i4) {
        Screen screen = Screen.Home;
        DeviceInfo deviceInfo = workflowState.device;
        RomProfile romProfile2 = (i & 2) != 0 ? workflowState.profile : romProfile;
        List list = workflowState.profiles;
        String str = workflowState.sourceVersion;
        String str2 = workflowState.targetVersion;
        String str3 = workflowState.sourceSlot;
        String str4 = workflowState.targetSlot;
        int i5 = workflowState.imageCount;
        long j = workflowState.imageBytes;
        if ((i & 512) != 0) {
            screen = workflowState.screen;
        }
        Screen screen2 = screen;
        String str5 = workflowState.sessionId;
        boolean z2 = workflowState.preservationReviewPending;
        List list2 = workflowState.checks;
        Access access = workflowState.access;
        ServiceReceipt serviceReceipt = workflowState.serviceReceipt;
        boolean z3 = workflowState.activationBusy;
        boolean z4 = workflowState.activationPolling;
        String str6 = workflowState.recoveryDisplay;
        boolean z5 = workflowState.accessRecoveryBlocked;
        String str7 = workflowState.accessRecoveryNotice;
        String str8 = workflowState.recoverySaveStatus;
        ServiceOffer serviceOffer = workflowState.offer;
        List list3 = workflowState.offers;
        boolean z6 = workflowState.catalogLoading;
        String str9 = workflowState.catalogError;
        AppUpdate appUpdate = workflowState.appUpdate;
        boolean z7 = workflowState.canUpdateApp;
        boolean z8 = workflowState.updateChecking;
        boolean z9 = workflowState.updateDownloading;
        boolean z10 = workflowState.updateInstalling;
        UpdateStage updateStage = workflowState.updateStage;
        long j2 = workflowState.updateDownloadedBytes;
        boolean z11 = workflowState.canCancelUpdate;
        String str10 = workflowState.updateStatus;
        List list4 = workflowState.basicChecks;
        long j3 = workflowState.downloadBytes;
        boolean z12 = workflowState.checking;
        long j4 = workflowState.paymentCheckedAt;
        String str11 = workflowState.paymentCheckError;
        boolean z13 = workflowState.writesEnabled;
        boolean z14 = workflowState.runtimePending;
        boolean z15 = workflowState.downloadsEnabled;
        boolean z16 = workflowState.supported;
        boolean z17 = workflowState.canReplace;
        boolean z18 = workflowState.canRun;
        boolean z19 = workflowState.allOk;
        boolean z20 = workflowState.busy;
        boolean z21 = workflowState.workerRunning;
        WorkerObservation workerObservation = workflowState.workerObservation;
        String str12 = workflowState.workerCheckFeedback;
        boolean z22 = workflowState.workerAccessRecovery;
        boolean z23 = workflowState.startedSession;
        boolean z24 = workflowState.interruptedRoot;
        boolean z25 = workflowState.completedSession;
        boolean z26 = workflowState.snapshotCleanupAllowed;
        boolean z27 = workflowState.installCommitted;
        EngineResume engineResume = workflowState.engineResume;
        boolean z28 = workflowState.engineCancelVisible;
        boolean z29 = workflowState.keepDataVerified;
        CompletionBoot completionBoot = workflowState.completionBoot;
        String str13 = workflowState.keepRecovery;
        String str14 = workflowState.keepArt;
        List list5 = workflowState.keepUsers;
        boolean z30 = workflowState.packageReady;
        boolean z31 = workflowState.hasPlan;
        boolean z32 = workflowState.wipe;
        boolean z33 = workflowState.wipeAccepted;
        boolean z34 = workflowState.rescueEnabled;
        boolean z35 = workflowState.rescueEditable;
        SimLockState simLockState = workflowState.simLockState;
        boolean z36 = workflowState.simFixDetected;
        boolean z37 = workflowState.simLockConfirmed;
        boolean z38 = workflowState.simLockChecking;
        boolean z39 = workflowState.simLockCheckFailed;
        String str15 = workflowState.simNetworkStatus;
        boolean z40 = workflowState.connectionReady;
        boolean z41 = workflowState.restartedSinceConnected;
        boolean z42 = (i2 & 8192) != 0 ? workflowState.developerOptions : z;
        ConnectionSetup connectionSetup2 = (i2 & 16384) != 0 ? workflowState.connectionSetup : connectionSetup;
        String str16 = workflowState.connectionCode;
        String str17 = workflowState.pairingPortInput;
        String str18 = workflowState.connectPortInput;
        boolean z43 = workflowState.connectionBusy;
        String str19 = workflowState.connectionStatus;
        String str20 = workflowState.connectionDetail;
        String str21 = workflowState.connectionError;
        String str22 = workflowState.connectionPermissionError;
        boolean z44 = workflowState.rootProbed;
        long j5 = workflowState.bootWaitSeconds;
        boolean z45 = workflowState.rootBusy;
        long j6 = workflowState.rootSeconds;
        String str23 = workflowState.rootStatus;
        List list6 = workflowState.rootLines;
        float f = workflowState.progress;
        int i6 = workflowState.flashStep;
        String str24 = workflowState.status;
        String str25 = workflowState.progressDetail;
        Float f2 = workflowState.phaseProgress;
        int i7 = workflowState.imagesDone;
        List list7 = workflowState.phaseRemaining;
        Long l = workflowState.totalRemaining;
        long j7 = workflowState.flashElapsed;
        Integer num = workflowState.ueInstallPercent;
        DownloadState downloadState = workflowState.downloadState;
        int i8 = workflowState.prepStage;
        long j8 = workflowState.prepDone;
        long j9 = workflowState.prepTotal;
        long j10 = workflowState.prepStartedAt;
        boolean z46 = workflowState.dryRunPassed;
        String str26 = workflowState.error;
        UiText uiText = workflowState.errorMessage;
        ErrorKind errorKind = workflowState.errorKind;
        ErrorSource errorSource = workflowState.errorSource;
        String str27 = workflowState.errorDetail;
        boolean z47 = workflowState.languageChangeAllowed;
        String str28 = workflowState.temporaryRootStatus;
        boolean z48 = workflowState.temporaryRootReady;
        String str29 = workflowState.photosAiLabelStatus;
        boolean z49 = workflowState.photosAiLabelReady;
        boolean z50 = workflowState.photosAiLabelApplied;
        boolean z51 = workflowState.photosAiLabelInstalled;
        boolean z52 = workflowState.photosAiLabelRootReady;
        String str30 = workflowState.photosAiLabelApproval;
        String str31 = workflowState.bootDiagnosticStatus;
        boolean z53 = workflowState.bootDiagnosticAttempted;
        String str32 = workflowState.rebootStatus;
        boolean z54 = workflowState.receiptWarning;
        boolean z55 = workflowState.rebootPending;
        String str33 = workflowState.importName;
        Long l2 = workflowState.importBytes;
        boolean z56 = workflowState.exporting;
        String str34 = workflowState.exportStatus;
        boolean z57 = workflowState.exportFailed;
        boolean z58 = workflowState.reporting;
        String str35 = workflowState.reportStatus;
        String str36 = workflowState.reportCode;
        boolean z59 = workflowState.reportFailed;
        boolean z60 = workflowState.reportContactPending;
        TicketCardState ticketCardState = workflowState.ticket;
        DebugSessionView debugSessionView = workflowState.liveDebugSession;
        RemoteLabInvite remoteLabInvite = workflowState.remoteLabInvite;
        List list8 = workflowState.logs;
        KeepGate.Result.Hidden hidden = workflowState.keepRefusal;
        Pair pair = workflowState.keepRefusalEntry;
        boolean z61 = workflowState.ueNewKernelPending;
        UeKernelMismatch ueKernelMismatch = workflowState.ueKernelMismatch;
        UeCatalog.UpgradeHint upgradeHint = workflowState.activeUpgradeHint;
        boolean z62 = workflowState.ueCatalogLive;
        List list9 = workflowState.ueKernelRoots;
        boolean z63 = workflowState.vivoLiveFullRoot;
        boolean z64 = workflowState.keepCleanupDone;
        ReversibleFlowUi reversibleFlowUi2 = (i3 & 16777216) != 0 ? workflowState.reversibleFlow : reversibleFlowUi;
        boolean z65 = workflowState.vivoPostFixRetryable;
        boolean z66 = workflowState.vivoArbConfirmed;
        boolean z67 = workflowState.vivoSatGpsConfirmed;
        VivoStage2PostbootResult vivoStage2PostbootResult = workflowState.vivoStage2PostbootCheck;
        boolean z68 = workflowState.vivoStage2PostbootChecking;
        boolean z69 = workflowState.vivoStage2Ea56Missing;
        String str37 = workflowState.vivoRfUserSymptom;
        Set set = workflowState.vivoRfOtaB28Models;
        int i9 = workflowState.vivoRfAppliedRev;
        boolean z70 = workflowState.vivoRfAiDiagRunning;
        String str38 = workflowState.vivoRfAiDiagId;
        String str39 = workflowState.vivoRfAiDiagStatus;
        int i10 = workflowState.vivoRfAiDiagRound;
        boolean z71 = workflowState.vivoRfVoiceCallConsent;
        String str40 = workflowState.vivoRfAiDiagCategory;
        String str41 = workflowState.vivoRfAiDiagSummary;
        boolean z72 = workflowState.vivoRfEscalationRecommended;
        String str42 = workflowState.vivoRfAiDiagError;
        List list10 = workflowState.vivoRfLiveLogs;
        List list11 = workflowState.vivoRfChatMessages;
        VivoRfPendingUserPrompt vivoRfPendingUserPrompt = workflowState.vivoRfPendingPrompt;
        VivoRfVerifySummary vivoRfVerifySummary = workflowState.vivoRfVerifySummary;
        int i11 = workflowState.vivoRfVerifyRemainingSec;
        boolean z73 = workflowState.vivoRfQuickRecheckRunning;
        boolean z74 = workflowState.vivoRfFollowUpBusy;
        boolean z75 = workflowState.vivoRfCanFollowUp;
        int i12 = workflowState.vivoRfFollowUpRemaining;
        boolean z76 = workflowState.vivoRfTelemetryDegraded;
        List list12 = workflowState.vivoRfUnprovisionedVolteSims;
        VivoRfPostbootResult vivoRfPostbootResult = workflowState.vivoRfPostbootResult;
        boolean z77 = workflowState.vivoRfHasPendingRecipe;
        VivoRfHistoryEligibility vivoRfHistoryEligibility = workflowState.vivoRfHistoryEligibility;
        boolean z78 = workflowState.vivoRfCandidateAvailable;
        VivoZaloAudioFixResult vivoZaloAudioFixResult = workflowState.vivoZaloAudioResult;
        VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult = workflowState.vivoDeviceNoticeResult;
        String str43 = workflowState.vivoDeviceNoticeInitMode;
        int i13 = workflowState.vivoDeviceNoticeUptimeWaitSec;
        VivoGnssQuickFixResult vivoGnssQuickFixResult = workflowState.vivoGnssQuickFixResult;
        boolean z79 = workflowState.vivoGnssQuickFixRunning;
        String str44 = workflowState.vivoGnssQuickFixError;
        boolean z80 = workflowState.vivoHasRfOriginRecord;
        boolean z81 = workflowState.vivoRfUserRevertedToStock;
        boolean z82 = (i4 & 8) != 0 ? workflowState.vivoGnssSelected : false;
        String str45 = workflowState.vivoGnssMethod;
        boolean z83 = workflowState.vivoGnssColdReset;
        boolean z84 = workflowState.vivoGnssIsolateCarGps;
        boolean z85 = workflowState.vivoGnssDeepRevert;
        boolean z86 = workflowState.vivoDeepGnssCandidateAvailable;
        boolean z87 = workflowState.vivoDeepGnssStepAdvanceReady;
        deviceInfo.getClass();
        romProfile2.getClass();
        list.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        screen2.getClass();
        str5.getClass();
        list2.getClass();
        access.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        list3.getClass();
        str9.getClass();
        str10.getClass();
        list4.getClass();
        str11.getClass();
        workerObservation.getClass();
        str12.getClass();
        engineResume.getClass();
        completionBoot.getClass();
        str13.getClass();
        str14.getClass();
        list5.getClass();
        simLockState.getClass();
        str15.getClass();
        connectionSetup2.getClass();
        str16.getClass();
        str17.getClass();
        str18.getClass();
        str19.getClass();
        str20.getClass();
        str21.getClass();
        str22.getClass();
        str23.getClass();
        list6.getClass();
        str24.getClass();
        str25.getClass();
        list7.getClass();
        str26.getClass();
        uiText.getClass();
        errorKind.getClass();
        str27.getClass();
        str28.getClass();
        str29.getClass();
        str30.getClass();
        str31.getClass();
        str32.getClass();
        str33.getClass();
        str34.getClass();
        str35.getClass();
        str36.getClass();
        list8.getClass();
        list9.getClass();
        reversibleFlowUi2.getClass();
        str37.getClass();
        set.getClass();
        str38.getClass();
        str39.getClass();
        str40.getClass();
        str41.getClass();
        str42.getClass();
        list10.getClass();
        list11.getClass();
        list12.getClass();
        vivoRfHistoryEligibility.getClass();
        str43.getClass();
        str44.getClass();
        str45.getClass();
        return new WorkflowState(deviceInfo, romProfile2, list, str, str2, str3, str4, i5, j, screen2, str5, z2, list2, access, serviceReceipt, z3, z4, str6, z5, str7, str8, serviceOffer, list3, z6, str9, appUpdate, z7, z8, z9, z10, updateStage, j2, z11, str10, list4, j3, z12, j4, str11, z13, z14, z15, z16, z17, z18, z19, z20, z21, workerObservation, str12, z22, z23, z24, z25, z26, z27, engineResume, z28, z29, completionBoot, str13, str14, list5, z30, z31, z32, z33, z34, z35, simLockState, z36, z37, z38, z39, str15, z40, z41, z42, connectionSetup2, str16, str17, str18, z43, str19, str20, str21, str22, z44, j5, z45, j6, str23, list6, f, i6, str24, str25, f2, i7, list7, l, j7, num, downloadState, i8, j8, j9, j10, z46, str26, uiText, errorKind, errorSource, str27, z47, str28, z48, str29, z49, z50, z51, z52, str30, str31, z53, str32, z54, z55, str33, l2, z56, str34, z57, z58, str35, str36, z59, z60, ticketCardState, debugSessionView, remoteLabInvite, list8, hidden, pair, z61, ueKernelMismatch, upgradeHint, z62, list9, z63, z64, reversibleFlowUi2, z65, z66, z67, vivoStage2PostbootResult, z68, z69, str37, set, i9, z70, str38, str39, i10, z71, str40, str41, z72, str42, list10, list11, vivoRfPendingUserPrompt, vivoRfVerifySummary, i11, z73, z74, z75, i12, z76, list12, vivoRfPostbootResult, z77, vivoRfHistoryEligibility, z78, vivoZaloAudioFixResult, vivoDeviceNoticeFixResult, str43, i13, vivoGnssQuickFixResult, z79, str44, z80, z81, z82, str45, z83, z84, z85, z86, z87);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WorkflowState)) {
            return false;
        }
        WorkflowState workflowState = (WorkflowState) obj;
        return Intrinsics.areEqual(this.device, workflowState.device) && Intrinsics.areEqual(this.profile, workflowState.profile) && Intrinsics.areEqual(this.profiles, workflowState.profiles) && Intrinsics.areEqual(this.sourceVersion, workflowState.sourceVersion) && Intrinsics.areEqual(this.targetVersion, workflowState.targetVersion) && Intrinsics.areEqual(this.sourceSlot, workflowState.sourceSlot) && Intrinsics.areEqual(this.targetSlot, workflowState.targetSlot) && this.imageCount == workflowState.imageCount && this.imageBytes == workflowState.imageBytes && this.screen == workflowState.screen && Intrinsics.areEqual(this.sessionId, workflowState.sessionId) && this.preservationReviewPending == workflowState.preservationReviewPending && Intrinsics.areEqual(this.checks, workflowState.checks) && this.access == workflowState.access && Intrinsics.areEqual(this.serviceReceipt, workflowState.serviceReceipt) && this.activationBusy == workflowState.activationBusy && this.activationPolling == workflowState.activationPolling && Intrinsics.areEqual(this.recoveryDisplay, workflowState.recoveryDisplay) && this.accessRecoveryBlocked == workflowState.accessRecoveryBlocked && Intrinsics.areEqual(this.accessRecoveryNotice, workflowState.accessRecoveryNotice) && Intrinsics.areEqual(this.recoverySaveStatus, workflowState.recoverySaveStatus) && Intrinsics.areEqual(this.offer, workflowState.offer) && Intrinsics.areEqual(this.offers, workflowState.offers) && this.catalogLoading == workflowState.catalogLoading && Intrinsics.areEqual(this.catalogError, workflowState.catalogError) && Intrinsics.areEqual(this.appUpdate, workflowState.appUpdate) && this.canUpdateApp == workflowState.canUpdateApp && this.updateChecking == workflowState.updateChecking && this.updateDownloading == workflowState.updateDownloading && this.updateInstalling == workflowState.updateInstalling && this.updateStage == workflowState.updateStage && this.updateDownloadedBytes == workflowState.updateDownloadedBytes && this.canCancelUpdate == workflowState.canCancelUpdate && Intrinsics.areEqual(this.updateStatus, workflowState.updateStatus) && Intrinsics.areEqual(this.basicChecks, workflowState.basicChecks) && this.downloadBytes == workflowState.downloadBytes && this.checking == workflowState.checking && this.paymentCheckedAt == workflowState.paymentCheckedAt && Intrinsics.areEqual(this.paymentCheckError, workflowState.paymentCheckError) && this.writesEnabled == workflowState.writesEnabled && this.runtimePending == workflowState.runtimePending && this.downloadsEnabled == workflowState.downloadsEnabled && this.supported == workflowState.supported && this.canReplace == workflowState.canReplace && this.canRun == workflowState.canRun && this.allOk == workflowState.allOk && this.busy == workflowState.busy && this.workerRunning == workflowState.workerRunning && this.workerObservation == workflowState.workerObservation && Intrinsics.areEqual(this.workerCheckFeedback, workflowState.workerCheckFeedback) && this.workerAccessRecovery == workflowState.workerAccessRecovery && this.startedSession == workflowState.startedSession && this.interruptedRoot == workflowState.interruptedRoot && this.completedSession == workflowState.completedSession && this.snapshotCleanupAllowed == workflowState.snapshotCleanupAllowed && this.installCommitted == workflowState.installCommitted && this.engineResume == workflowState.engineResume && this.engineCancelVisible == workflowState.engineCancelVisible && this.keepDataVerified == workflowState.keepDataVerified && this.completionBoot == workflowState.completionBoot && Intrinsics.areEqual(this.keepRecovery, workflowState.keepRecovery) && Intrinsics.areEqual(this.keepArt, workflowState.keepArt) && Intrinsics.areEqual(this.keepUsers, workflowState.keepUsers) && this.packageReady == workflowState.packageReady && this.hasPlan == workflowState.hasPlan && this.wipe == workflowState.wipe && this.wipeAccepted == workflowState.wipeAccepted && this.rescueEnabled == workflowState.rescueEnabled && this.rescueEditable == workflowState.rescueEditable && this.simLockState == workflowState.simLockState && this.simFixDetected == workflowState.simFixDetected && this.simLockConfirmed == workflowState.simLockConfirmed && this.simLockChecking == workflowState.simLockChecking && this.simLockCheckFailed == workflowState.simLockCheckFailed && Intrinsics.areEqual(this.simNetworkStatus, workflowState.simNetworkStatus) && this.connectionReady == workflowState.connectionReady && this.restartedSinceConnected == workflowState.restartedSinceConnected && this.developerOptions == workflowState.developerOptions && Intrinsics.areEqual(this.connectionSetup, workflowState.connectionSetup) && Intrinsics.areEqual(this.connectionCode, workflowState.connectionCode) && Intrinsics.areEqual(this.pairingPortInput, workflowState.pairingPortInput) && Intrinsics.areEqual(this.connectPortInput, workflowState.connectPortInput) && this.connectionBusy == workflowState.connectionBusy && Intrinsics.areEqual(this.connectionStatus, workflowState.connectionStatus) && Intrinsics.areEqual(this.connectionDetail, workflowState.connectionDetail) && Intrinsics.areEqual(this.connectionError, workflowState.connectionError) && Intrinsics.areEqual(this.connectionPermissionError, workflowState.connectionPermissionError) && this.rootProbed == workflowState.rootProbed && this.bootWaitSeconds == workflowState.bootWaitSeconds && this.rootBusy == workflowState.rootBusy && this.rootSeconds == workflowState.rootSeconds && Intrinsics.areEqual(this.rootStatus, workflowState.rootStatus) && Intrinsics.areEqual(this.rootLines, workflowState.rootLines) && Float.compare(this.progress, workflowState.progress) == 0 && this.flashStep == workflowState.flashStep && Intrinsics.areEqual(this.status, workflowState.status) && Intrinsics.areEqual(this.progressDetail, workflowState.progressDetail) && Intrinsics.areEqual(this.phaseProgress, workflowState.phaseProgress) && this.imagesDone == workflowState.imagesDone && Intrinsics.areEqual(this.phaseRemaining, workflowState.phaseRemaining) && Intrinsics.areEqual(this.totalRemaining, workflowState.totalRemaining) && this.flashElapsed == workflowState.flashElapsed && Intrinsics.areEqual(this.ueInstallPercent, workflowState.ueInstallPercent) && Intrinsics.areEqual(this.downloadState, workflowState.downloadState) && this.prepStage == workflowState.prepStage && this.prepDone == workflowState.prepDone && this.prepTotal == workflowState.prepTotal && this.prepStartedAt == workflowState.prepStartedAt && this.dryRunPassed == workflowState.dryRunPassed && Intrinsics.areEqual(this.error, workflowState.error) && Intrinsics.areEqual(this.errorMessage, workflowState.errorMessage) && this.errorKind == workflowState.errorKind && this.errorSource == workflowState.errorSource && Intrinsics.areEqual(this.errorDetail, workflowState.errorDetail) && this.languageChangeAllowed == workflowState.languageChangeAllowed && Intrinsics.areEqual(this.temporaryRootStatus, workflowState.temporaryRootStatus) && this.temporaryRootReady == workflowState.temporaryRootReady && Intrinsics.areEqual(this.photosAiLabelStatus, workflowState.photosAiLabelStatus) && this.photosAiLabelReady == workflowState.photosAiLabelReady && this.photosAiLabelApplied == workflowState.photosAiLabelApplied && this.photosAiLabelInstalled == workflowState.photosAiLabelInstalled && this.photosAiLabelRootReady == workflowState.photosAiLabelRootReady && Intrinsics.areEqual(this.photosAiLabelApproval, workflowState.photosAiLabelApproval) && Intrinsics.areEqual(this.bootDiagnosticStatus, workflowState.bootDiagnosticStatus) && this.bootDiagnosticAttempted == workflowState.bootDiagnosticAttempted && Intrinsics.areEqual(this.rebootStatus, workflowState.rebootStatus) && this.receiptWarning == workflowState.receiptWarning && this.rebootPending == workflowState.rebootPending && Intrinsics.areEqual(this.importName, workflowState.importName) && Intrinsics.areEqual(this.importBytes, workflowState.importBytes) && this.exporting == workflowState.exporting && Intrinsics.areEqual(this.exportStatus, workflowState.exportStatus) && this.exportFailed == workflowState.exportFailed && this.reporting == workflowState.reporting && Intrinsics.areEqual(this.reportStatus, workflowState.reportStatus) && Intrinsics.areEqual(this.reportCode, workflowState.reportCode) && this.reportFailed == workflowState.reportFailed && this.reportContactPending == workflowState.reportContactPending && Intrinsics.areEqual(this.ticket, workflowState.ticket) && Intrinsics.areEqual(this.liveDebugSession, workflowState.liveDebugSession) && Intrinsics.areEqual(this.remoteLabInvite, workflowState.remoteLabInvite) && Intrinsics.areEqual(this.logs, workflowState.logs) && Intrinsics.areEqual(this.keepRefusal, workflowState.keepRefusal) && Intrinsics.areEqual(this.keepRefusalEntry, workflowState.keepRefusalEntry) && this.ueNewKernelPending == workflowState.ueNewKernelPending && Intrinsics.areEqual(this.ueKernelMismatch, workflowState.ueKernelMismatch) && Intrinsics.areEqual(this.activeUpgradeHint, workflowState.activeUpgradeHint) && this.ueCatalogLive == workflowState.ueCatalogLive && Intrinsics.areEqual(this.ueKernelRoots, workflowState.ueKernelRoots) && this.vivoLiveFullRoot == workflowState.vivoLiveFullRoot && this.keepCleanupDone == workflowState.keepCleanupDone && Intrinsics.areEqual(this.reversibleFlow, workflowState.reversibleFlow) && this.vivoPostFixRetryable == workflowState.vivoPostFixRetryable && this.vivoArbConfirmed == workflowState.vivoArbConfirmed && this.vivoSatGpsConfirmed == workflowState.vivoSatGpsConfirmed && Intrinsics.areEqual(this.vivoStage2PostbootCheck, workflowState.vivoStage2PostbootCheck) && this.vivoStage2PostbootChecking == workflowState.vivoStage2PostbootChecking && this.vivoStage2Ea56Missing == workflowState.vivoStage2Ea56Missing && Intrinsics.areEqual(this.vivoRfUserSymptom, workflowState.vivoRfUserSymptom) && Intrinsics.areEqual(this.vivoRfOtaB28Models, workflowState.vivoRfOtaB28Models) && this.vivoRfAppliedRev == workflowState.vivoRfAppliedRev && this.vivoRfAiDiagRunning == workflowState.vivoRfAiDiagRunning && Intrinsics.areEqual(this.vivoRfAiDiagId, workflowState.vivoRfAiDiagId) && Intrinsics.areEqual(this.vivoRfAiDiagStatus, workflowState.vivoRfAiDiagStatus) && this.vivoRfAiDiagRound == workflowState.vivoRfAiDiagRound && this.vivoRfVoiceCallConsent == workflowState.vivoRfVoiceCallConsent && Intrinsics.areEqual(this.vivoRfAiDiagCategory, workflowState.vivoRfAiDiagCategory) && Intrinsics.areEqual(this.vivoRfAiDiagSummary, workflowState.vivoRfAiDiagSummary) && this.vivoRfEscalationRecommended == workflowState.vivoRfEscalationRecommended && Intrinsics.areEqual(this.vivoRfAiDiagError, workflowState.vivoRfAiDiagError) && Intrinsics.areEqual(this.vivoRfLiveLogs, workflowState.vivoRfLiveLogs) && Intrinsics.areEqual(this.vivoRfChatMessages, workflowState.vivoRfChatMessages) && Intrinsics.areEqual(this.vivoRfPendingPrompt, workflowState.vivoRfPendingPrompt) && Intrinsics.areEqual(this.vivoRfVerifySummary, workflowState.vivoRfVerifySummary) && this.vivoRfVerifyRemainingSec == workflowState.vivoRfVerifyRemainingSec && this.vivoRfQuickRecheckRunning == workflowState.vivoRfQuickRecheckRunning && this.vivoRfFollowUpBusy == workflowState.vivoRfFollowUpBusy && this.vivoRfCanFollowUp == workflowState.vivoRfCanFollowUp && this.vivoRfFollowUpRemaining == workflowState.vivoRfFollowUpRemaining && this.vivoRfTelemetryDegraded == workflowState.vivoRfTelemetryDegraded && Intrinsics.areEqual(this.vivoRfUnprovisionedVolteSims, workflowState.vivoRfUnprovisionedVolteSims) && Intrinsics.areEqual(this.vivoRfPostbootResult, workflowState.vivoRfPostbootResult) && this.vivoRfHasPendingRecipe == workflowState.vivoRfHasPendingRecipe && this.vivoRfHistoryEligibility == workflowState.vivoRfHistoryEligibility && this.vivoRfCandidateAvailable == workflowState.vivoRfCandidateAvailable && Intrinsics.areEqual(this.vivoZaloAudioResult, workflowState.vivoZaloAudioResult) && Intrinsics.areEqual(this.vivoDeviceNoticeResult, workflowState.vivoDeviceNoticeResult) && Intrinsics.areEqual(this.vivoDeviceNoticeInitMode, workflowState.vivoDeviceNoticeInitMode) && this.vivoDeviceNoticeUptimeWaitSec == workflowState.vivoDeviceNoticeUptimeWaitSec && Intrinsics.areEqual(this.vivoGnssQuickFixResult, workflowState.vivoGnssQuickFixResult) && this.vivoGnssQuickFixRunning == workflowState.vivoGnssQuickFixRunning && Intrinsics.areEqual(this.vivoGnssQuickFixError, workflowState.vivoGnssQuickFixError) && this.vivoHasRfOriginRecord == workflowState.vivoHasRfOriginRecord && this.vivoRfUserRevertedToStock == workflowState.vivoRfUserRevertedToStock && this.vivoGnssSelected == workflowState.vivoGnssSelected && Intrinsics.areEqual(this.vivoGnssMethod, workflowState.vivoGnssMethod) && this.vivoGnssColdReset == workflowState.vivoGnssColdReset && this.vivoGnssIsolateCarGps == workflowState.vivoGnssIsolateCarGps && this.vivoGnssDeepRevert == workflowState.vivoGnssDeepRevert && this.vivoDeepGnssCandidateAvailable == workflowState.vivoDeepGnssCandidateAvailable && this.vivoDeepGnssStepAdvanceReady == workflowState.vivoDeepGnssStepAdvanceReady;
    }

    public final boolean getActivationForegroundBusy() {
        return this.activationBusy && !this.activationPolling;
    }

    public final boolean getBasicReady() {
        if (!this.checking) {
            List list = this.basicChecks;
            if (!list.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((Check) obj).kind != CheckKind.Battery) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    return true;
                }
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    if (!((Check) obj2).ok) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final boolean getCanCreateQr() {
        if (!getCommercialSessionReady() || isIntl()) {
            return false;
        }
        ServiceOffer serviceOffer = this.offer;
        if ((serviceOffer == null || !serviceOffer.qrAvailable) && !isVivoCnCameraRollbackAllowedUnderPause()) {
            return false;
        }
        ServiceReceipt serviceReceipt = this.serviceReceipt;
        return serviceReceipt == null || serviceReceipt.getRenewable() || serviceReceipt.canCreateQr;
    }

    public final boolean getCanCreateUsdt() {
        if (!isIntl() || !getCommercialSessionReady()) {
            return false;
        }
        ServiceOffer serviceOffer = this.offer;
        if ((serviceOffer == null || !serviceOffer.usdtAvailable) && getUsdtWallets().isEmpty() && !isVivoCnCameraRollbackAllowedUnderPause()) {
            return false;
        }
        ServiceReceipt serviceReceipt = this.serviceReceipt;
        return serviceReceipt == null || serviceReceipt.getRenewable() || serviceReceipt.canCreateUsdt;
    }

    public final boolean getCanPair() {
        boolean z;
        String str = this.connectionCode;
        str.getClass();
        if (str.length() != 6) {
            z = false;
            break;
        }
        int i = 0;
        while (true) {
            if (i >= str.length()) {
                z = true;
                break;
            }
            char cCharAt = str.charAt(i);
            if ('0' > cCharAt || cCharAt >= ':') {
                z = false;
                break;
            }
            i++;
        }
        return z && getPairingPort() != null;
    }

    public final boolean getCanPrepareRom() {
        RomProfile romProfile = this.profile;
        if (romProfile.getSimLockUpgrade() && !this.simLockConfirmed) {
            return false;
        }
        if (!this.supported) {
            DeviceInfo deviceInfo = this.device;
            if (!romProfile.acceptsArchive(deviceInfo.fingerprint, deviceInfo.version, deviceInfo.projectId)) {
                return false;
            }
        }
        return !romProfile.getSimUpgrade() || getSimLockAllowsUpgrade();
    }

    public final boolean getCanProbe() {
        if (this.engineResume != EngineResume.NONE || ArraysKt.toSet(new ErrorKind[]{ErrorKind.RootRestart, ErrorKind.ManualRestart}).contains(this.errorKind)) {
            return false;
        }
        Access access = this.access;
        Access access2 = Access.Active;
        boolean z = this.packageReady;
        if ((access != access2 && (!getEffectiveLocalPreparation() || z)) || !this.supported || !this.connectionReady || getRunning() || this.startedSession || this.completedSession) {
            return false;
        }
        if ((!z && !getEffectiveLocalPreparation()) || !this.workerObservation.getAllowsPreparation()) {
            return false;
        }
        RomProfile romProfile = this.profile;
        if (!romProfile.getSimUpgrade() || getSimLockAllowsUpgrade()) {
            return !romProfile.getSimLockUpgrade() || this.simLockConfirmed;
        }
        return false;
    }

    public final boolean getCanResetOta() {
        return this.bootWaitSeconds == 0 && getNeedsOtaReset() && !getRunning() && this.supported && this.connectionReady && this.access == Access.Active;
    }

    public final boolean getCanResume() {
        RomProfile romProfile = this.profile;
        if ((romProfile.getUsesUeFlowUi() && !ArraysKt.toSet(new EngineResume[]{EngineResume.NONE, EngineResume.CONTINUE}).contains(this.engineResume)) || this.workerObservation != WorkerObservation.IDLE || romProfile.getSimUpgrade() || getRunning() || !this.packageReady || this.access != Access.Active) {
            return false;
        }
        if (!this.wipe || this.wipeAccepted) {
            return this.startedSession || this.canRun;
        }
        return false;
    }

    public final boolean getCanSubmitUsdt() {
        if (!isIntl() || !getCommercialSessionReady() || getUsdtWallets().isEmpty()) {
            return false;
        }
        ServiceReceipt serviceReceipt = this.serviceReceipt;
        if (serviceReceipt == null) {
            ServiceOffer serviceOffer = this.offer;
            if (serviceOffer == null || !serviceOffer.usdtAvailable) {
                return false;
            }
        } else {
            if (serviceReceipt.getRenewable()) {
                return false;
            }
            UsdtClaimReceipt usdtClaimReceipt = serviceReceipt.usdtClaim;
            String str = usdtClaimReceipt != null ? usdtClaimReceipt.state : null;
            if (str == null) {
                str = "";
            }
            if (!serviceReceipt.canSubmitUsdt) {
                return false;
            }
            if (str.length() != 0 && !ArraysKt.toSet(new String[]{"REJECTED", "EXPIRED"}).contains(str)) {
                return false;
            }
        }
        return true;
    }

    public final boolean getCommercialPaymentAvailable() {
        ServiceReceipt serviceReceipt;
        if (!isVivoCnCameraRollbackAllowedUnderPause()) {
            boolean zIsIntl = isIntl();
            ServiceOffer serviceOffer = this.offer;
            if (zIsIntl) {
                if ((serviceOffer == null || !serviceOffer.usdtAvailable) && ((serviceReceipt = this.serviceReceipt) == null || !(!serviceReceipt.usdtWallets.isEmpty()))) {
                    if ((serviceReceipt != null ? serviceReceipt.usdtClaim : null) == null) {
                        return false;
                    }
                }
            } else if (serviceOffer != null && !serviceOffer.qrAvailable) {
                return false;
            }
        }
        return true;
    }

    public final boolean getCommercialSessionReady() {
        if (getRunning() || this.rootBusy || !this.connectionReady) {
            return false;
        }
        boolean z = this.packageReady;
        RomProfile romProfile = this.profile;
        if ((!z && (!romProfile.getSuperSync() || !getEffectiveLocalPreparation())) || !this.supported || !this.writesEnabled) {
            return false;
        }
        if (romProfile.getSimUpgrade() && !getSimLockAllowsUpgrade()) {
            return false;
        }
        if ((romProfile.getSimLockUpgrade() && !this.simLockConfirmed) || this.accessRecoveryBlocked) {
            return false;
        }
        ServiceReceipt serviceReceipt = this.serviceReceipt;
        return serviceReceipt == null || !serviceReceipt.ownerApprovalOnly;
    }

    public final boolean getCompletionVerified() {
        RomProfile romProfile = this.profile;
        boolean usesUeFlowUi = romProfile.getUsesUeFlowUi();
        CompletionBoot completionBoot = this.completionBoot;
        boolean z = this.installCommitted;
        if (usesUeFlowUi) {
            return z && completionBoot == CompletionBoot.BootedTarget;
        }
        if (romProfile.getInstallCommittedCompletion()) {
            return z;
        }
        return completionBoot == CompletionBoot.BootedTarget;
    }

    public final Integer getConnectPort() {
        int iIntValue;
        String str = this.connectPortInput;
        if (StringsKt.isBlank(str)) {
            return this.connectionSetup.connectPort;
        }
        str.getClass();
        Integer intOrNull = StringsKt__StringsJVMKt.toIntOrNull(str);
        if (intOrNull == null || 1024 > (iIntValue = intOrNull.intValue()) || iIntValue >= 65536) {
            return null;
        }
        return intOrNull;
    }

    public final boolean getEditable() {
        if (!this.canReplace || getRunning() || this.startedSession) {
            return false;
        }
        DownloadState downloadState = this.downloadState;
        return downloadState == null || !downloadState.getPending();
    }

    public final boolean getEffectiveLocalPreparation() {
        ReversibleFlowUi reversibleFlowUi = this.reversibleFlow;
        reversibleFlowUi.getClass();
        RomProfile romProfile = this.profile;
        romProfile.getClass();
        if (romProfile.getLocalPreparation()) {
            return true;
        }
        return romProfile.getVivoCnCamera() && reversibleFlowUi.cnCameraMode == CnCameraMode.Rollback;
    }

    public final boolean getNeedsBootDiagnostic() {
        RomProfile romProfile = this.profile;
        if (!romProfile.getUsesUeFlowUi() && this.completedSession && this.completionBoot == CompletionBoot.NeedsSupport) {
            return (romProfile.getInstallCommittedCompletion() && this.installCommitted && this.access == Access.Active) ? false : true;
        }
        return false;
    }

    public final boolean getNeedsOtaReset() {
        SourceCompatibility sourceCompatibility;
        JSONObject jSONObjectOptJSONObject;
        if (this.engineResume == EngineResume.NONE) {
            RomProfile romProfile = this.profile;
            if (!romProfile.getOemEngine() && (sourceCompatibility = romProfile.sourceCompatibility) != null && (jSONObjectOptJSONObject = sourceCompatibility.policy.optJSONObject("behavior")) != null && jSONObjectOptJSONObject.optBoolean("otaReset", false) && this.errorKind == ErrorKind.Snapshot && !this.hasPlan && !this.startedSession && !this.completedSession && StringsKt.contains(this.errorDetail, "unexpected snapshot state: expected=0 actual=1", false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean getNeedsPairing() {
        return this.connectionCode.length() > 0 || !this.connectionSetup.paired;
    }

    public final Integer getPairingPort() {
        int iIntValue;
        String str = this.pairingPortInput;
        if (StringsKt.isBlank(str)) {
            return this.connectionSetup.pairingPort;
        }
        str.getClass();
        Integer intOrNull = StringsKt__StringsJVMKt.toIntOrNull(str);
        if (intOrNull == null || 1024 > (iIntValue = intOrNull.intValue()) || iIntValue >= 65536) {
            return null;
        }
        return intOrNull;
    }

    public final boolean getRecoveryAvailable() {
        ServiceReceipt serviceReceipt;
        return ArraysKt.toSet(new Access[]{Access.None, Access.Pending}).contains(this.access) || ((serviceReceipt = this.serviceReceipt) != null && serviceReceipt.activationPending) || (serviceReceipt != null && serviceReceipt.getRenewable());
    }

    public final boolean getRequestOnly() {
        ServiceReceipt serviceReceipt;
        return !getCommercialPaymentAvailable() || ((serviceReceipt = this.serviceReceipt) != null && serviceReceipt.ownerApprovalOnly);
    }

    public final boolean getRetryRepeatsFailure() {
        if (this.engineResume.getSupportOnly()) {
            return true;
        }
        return !StringsKt.isBlank(this.error) && ArraysKt.toSet(new Integer[]{Integer.valueOf(R.string.error_super_size), Integer.valueOf(R.string.error_super_size_unsupported), Integer.valueOf(R.string.error_art_unsupported), Integer.valueOf(R.string.error_art_unconfirmed), Integer.valueOf(R.string.error_art_changed), Integer.valueOf(R.string.error_source_inventory), Integer.valueOf(R.string.error_source_radio_changed), Integer.valueOf(R.string.keep_secondary_user_needs_check)}).contains(Integer.valueOf(this.errorMessage.resource));
    }

    public final int getRootRestartTitle() {
        int i = this.errorMessage.resource;
        if (i == R.string.error_root_timeout_restarting) {
            return R.string.error_root_timeout_restarting;
        }
        if (i == R.string.error_root_health_reboot) {
            return R.string.error_root_health_reboot;
        }
        return i == R.string.error_root_health_blocked ? R.string.root_health_title : R.string.root_restart_title;
    }

    public final boolean getRunning() {
        return this.busy || this.workerRunning || getActivationForegroundBusy();
    }

    public final boolean getShowsRescueChoice() {
        RomProfile romProfile = this.profile;
        if (romProfile.rescueSetupHash != null) {
            return this.rescueEnabled || romProfile.getBootSetupRequired() || !Intrinsics.areEqual(romProfile.deviceId, "find_x9_ultra");
        }
        return false;
    }

    public final boolean getSimLockAllowsUpgrade() {
        return this.simLockState == SimLockState.Locked;
    }

    public final List getUsdtWallets() {
        List list;
        ServiceOffer serviceOffer = this.offer;
        ServiceReceipt serviceReceipt = this.serviceReceipt;
        if (serviceReceipt != null) {
            List list2 = serviceReceipt.usdtWallets;
            if (!list2.isEmpty()) {
                return list2;
            }
            list = serviceOffer != null ? serviceOffer.usdtWallets : null;
            if (list != null) {
                return list;
            }
        } else {
            list = serviceOffer != null ? serviceOffer.usdtWallets : null;
            if (list != null) {
                return list;
            }
        }
        return EmptyList.INSTANCE;
    }

    public final String getVivoCnCameraMode() {
        return this.reversibleFlow.cnCameraMode.wire;
    }

    public final String getVivoRfMode() {
        return this.reversibleFlow.rfMode.wire;
    }

    public final int hashCode() {
        int iHashCode = (this.access.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.checks, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.screen.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.imageBytes, ObjectListKt$$ExternalSyntheticOutline0.m(this.imageCount, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.profiles, (this.profile.hashCode() + (this.device.hashCode() * 31)) * 31, 31), 31, this.sourceVersion), 31, this.targetVersion), 31, this.sourceSlot), 31, this.targetSlot), 31), 31)) * 31, 31, this.sessionId), 31, this.preservationReviewPending), 31)) * 31;
        ServiceReceipt serviceReceipt = this.serviceReceipt;
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode + (serviceReceipt == null ? 0 : serviceReceipt.hashCode())) * 31, 31, this.activationBusy), 31, this.activationPolling), 31, this.recoveryDisplay), 31, this.accessRecoveryBlocked), 31, this.accessRecoveryNotice), 31, this.recoverySaveStatus);
        ServiceOffer serviceOffer = this.offer;
        int iM2 = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.offers, (iM + (serviceOffer == null ? 0 : serviceOffer.hashCode())) * 31, 31), 31, this.catalogLoading), 31, this.catalogError);
        AppUpdate appUpdate = this.appUpdate;
        int iM3 = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iM2 + (appUpdate == null ? 0 : appUpdate.hashCode())) * 31, 31, this.canUpdateApp), 31, this.updateChecking), 31, this.updateDownloading), 31, this.updateInstalling);
        UpdateStage updateStage = this.updateStage;
        int iM4 = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.flashStep, ObjectListKt$$ExternalSyntheticOutline0.m(this.progress, ObjectListKt$$ExternalSyntheticOutline0.m(this.rootLines, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.rootSeconds, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.bootWaitSeconds, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.connectionSetup.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.simLockState.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.keepUsers, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.completionBoot.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.engineResume.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.workerObservation.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.paymentCheckedAt, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.downloadBytes, ObjectListKt$$ExternalSyntheticOutline0.m(this.basicChecks, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.updateDownloadedBytes, (iM3 + (updateStage == null ? 0 : updateStage.hashCode())) * 31, 31), 31, this.canCancelUpdate), 31, this.updateStatus), 31), 31), 31, this.checking), 31), 31, this.paymentCheckError), 31, this.writesEnabled), 31, this.runtimePending), 31, this.downloadsEnabled), 31, this.supported), 31, this.canReplace), 31, this.canRun), 31, this.allOk), 31, this.busy), 31, this.workerRunning)) * 31, 31, this.workerCheckFeedback), 31, this.workerAccessRecovery), 31, this.startedSession), 31, this.interruptedRoot), 31, this.completedSession), 31, this.snapshotCleanupAllowed), 31, this.installCommitted)) * 31, 31, this.engineCancelVisible), 31, this.keepDataVerified)) * 31, 31, this.keepRecovery), 31, this.keepArt), 31), 31, this.packageReady), 31, this.hasPlan), 31, this.wipe), 31, this.wipeAccepted), 31, this.rescueEnabled), 31, this.rescueEditable)) * 31, 31, this.simFixDetected), 31, this.simLockConfirmed), 31, this.simLockChecking), 31, this.simLockCheckFailed), 31, this.simNetworkStatus), 31, this.connectionReady), 31, this.restartedSinceConnected), 31, this.developerOptions)) * 31, 31, this.connectionCode), 31, this.pairingPortInput), 31, this.connectPortInput), 31, this.connectionBusy), 31, this.connectionStatus), 31, this.connectionDetail), 31, this.connectionError), 31, this.connectionPermissionError), 31, this.rootProbed), 31), 31, this.rootBusy), 31), 31, this.rootStatus), 31), 31), 31), 31, this.status), 31, this.progressDetail);
        Float f = this.phaseProgress;
        int iM5 = ObjectListKt$$ExternalSyntheticOutline0.m(this.phaseRemaining, ObjectListKt$$ExternalSyntheticOutline0.m(this.imagesDone, (iM4 + (f == null ? 0 : f.hashCode())) * 31, 31), 31);
        Long l = this.totalRemaining;
        int iM6 = ObjectListKt$$ExternalSyntheticOutline0.m(this.flashElapsed, (iM5 + (l == null ? 0 : l.hashCode())) * 31, 31);
        Integer num = this.ueInstallPercent;
        int iHashCode2 = (iM6 + (num == null ? 0 : num.hashCode())) * 31;
        DownloadState downloadState = this.downloadState;
        int iHashCode3 = (this.errorKind.hashCode() + ((this.errorMessage.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.prepStartedAt, ObjectListKt$$ExternalSyntheticOutline0.m(this.prepTotal, ObjectListKt$$ExternalSyntheticOutline0.m(this.prepDone, ObjectListKt$$ExternalSyntheticOutline0.m(this.prepStage, (iHashCode2 + (downloadState == null ? 0 : downloadState.hashCode())) * 31, 31), 31), 31), 31), 31, this.dryRunPassed), 31, this.error)) * 31)) * 31;
        ErrorSource errorSource = this.errorSource;
        int iM7 = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode3 + (errorSource == null ? 0 : errorSource.hashCode())) * 31, 31, this.errorDetail), 31, this.languageChangeAllowed), 31, this.temporaryRootStatus), 31, this.temporaryRootReady), 31, this.photosAiLabelStatus), 31, this.photosAiLabelReady), 31, this.photosAiLabelApplied), 31, this.photosAiLabelInstalled), 31, this.photosAiLabelRootReady), 31, this.photosAiLabelApproval), 31, this.bootDiagnosticStatus), 31, this.bootDiagnosticAttempted), 31, this.rebootStatus), 31, this.receiptWarning), 31, this.rebootPending), 31, this.importName);
        Long l2 = this.importBytes;
        int iM8 = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iM7 + (l2 == null ? 0 : l2.hashCode())) * 31, 31, this.exporting), 31, this.exportStatus), 31, this.exportFailed), 31, this.reporting), 31, this.reportStatus), 31, this.reportCode), 31, this.reportFailed), 31, this.reportContactPending);
        TicketCardState ticketCardState = this.ticket;
        int iHashCode4 = (iM8 + (ticketCardState == null ? 0 : ticketCardState.hashCode())) * 31;
        DebugSessionView debugSessionView = this.liveDebugSession;
        int iHashCode5 = (iHashCode4 + (debugSessionView == null ? 0 : debugSessionView.hashCode())) * 31;
        RemoteLabInvite remoteLabInvite = this.remoteLabInvite;
        int iM9 = ObjectListKt$$ExternalSyntheticOutline0.m(this.logs, (iHashCode5 + (remoteLabInvite == null ? 0 : remoteLabInvite.hashCode())) * 31, 31);
        KeepGate.Result.Hidden hidden = this.keepRefusal;
        int iHashCode6 = (iM9 + (hidden == null ? 0 : hidden.hashCode())) * 31;
        Pair pair = this.keepRefusalEntry;
        int iM10 = ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode6 + (pair == null ? 0 : pair.hashCode())) * 31, 31, this.ueNewKernelPending);
        UeKernelMismatch ueKernelMismatch = this.ueKernelMismatch;
        int iHashCode7 = (iM10 + (ueKernelMismatch == null ? 0 : ueKernelMismatch.hashCode())) * 31;
        UeCatalog.UpgradeHint upgradeHint = this.activeUpgradeHint;
        int iM11 = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.reversibleFlow.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.ueKernelRoots, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode7 + (upgradeHint == null ? 0 : upgradeHint.hashCode())) * 31, 31, this.ueCatalogLive), 31, false), 31), 31, this.vivoLiveFullRoot), 31, this.keepCleanupDone)) * 31, 31, this.vivoPostFixRetryable), 31, this.vivoArbConfirmed), 31, this.vivoSatGpsConfirmed);
        VivoStage2PostbootResult vivoStage2PostbootResult = this.vivoStage2PostbootCheck;
        int iM12 = ObjectListKt$$ExternalSyntheticOutline0.m(this.vivoRfChatMessages, ObjectListKt$$ExternalSyntheticOutline0.m(this.vivoRfLiveLogs, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.vivoRfAiDiagRound, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.vivoRfAppliedRev, (this.vivoRfOtaB28Models.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iM11 + (vivoStage2PostbootResult == null ? 0 : vivoStage2PostbootResult.hashCode())) * 31, 31, this.vivoStage2PostbootChecking), 31, this.vivoStage2Ea56Missing), 31, this.vivoRfUserSymptom)) * 31, 31), 31, this.vivoRfAiDiagRunning), 31, this.vivoRfAiDiagId), 31, this.vivoRfAiDiagStatus), 31), 31, this.vivoRfVoiceCallConsent), 31, this.vivoRfAiDiagCategory), 31, this.vivoRfAiDiagSummary), 31, this.vivoRfEscalationRecommended), 31, this.vivoRfAiDiagError), 31), 31);
        VivoRfPendingUserPrompt vivoRfPendingUserPrompt = this.vivoRfPendingPrompt;
        int iHashCode8 = (iM12 + (vivoRfPendingUserPrompt == null ? 0 : vivoRfPendingUserPrompt.hashCode())) * 31;
        VivoRfVerifySummary vivoRfVerifySummary = this.vivoRfVerifySummary;
        int iM13 = ObjectListKt$$ExternalSyntheticOutline0.m(this.vivoRfUnprovisionedVolteSims, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.vivoRfFollowUpRemaining, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.vivoRfVerifyRemainingSec, (iHashCode8 + (vivoRfVerifySummary == null ? 0 : vivoRfVerifySummary.hashCode())) * 31, 31), 31, this.vivoRfQuickRecheckRunning), 31, this.vivoRfFollowUpBusy), 31, this.vivoRfCanFollowUp), 31), 31, this.vivoRfTelemetryDegraded), 31);
        VivoRfPostbootResult vivoRfPostbootResult = this.vivoRfPostbootResult;
        int iM14 = ObjectListKt$$ExternalSyntheticOutline0.m((this.vivoRfHistoryEligibility.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m((iM13 + (vivoRfPostbootResult == null ? 0 : vivoRfPostbootResult.hashCode())) * 31, 31, this.vivoRfHasPendingRecipe)) * 31, 31, this.vivoRfCandidateAvailable);
        VivoZaloAudioFixResult vivoZaloAudioFixResult = this.vivoZaloAudioResult;
        int iHashCode9 = (iM14 + (vivoZaloAudioFixResult == null ? 0 : vivoZaloAudioFixResult.hashCode())) * 31;
        VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult = this.vivoDeviceNoticeResult;
        int iM15 = ObjectListKt$$ExternalSyntheticOutline0.m(this.vivoDeviceNoticeUptimeWaitSec, ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode9 + (vivoDeviceNoticeFixResult == null ? 0 : vivoDeviceNoticeFixResult.hashCode())) * 31, 31, this.vivoDeviceNoticeInitMode), 31);
        VivoGnssQuickFixResult vivoGnssQuickFixResult = this.vivoGnssQuickFixResult;
        return Boolean.hashCode(false) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iM15 + (vivoGnssQuickFixResult == null ? 0 : vivoGnssQuickFixResult.hashCode())) * 31, 31, this.vivoGnssQuickFixRunning), 31, this.vivoGnssQuickFixError), 31, this.vivoHasRfOriginRecord), 31, this.vivoRfUserRevertedToStock), 31, this.vivoGnssSelected), 31, this.vivoGnssMethod), 31, this.vivoGnssColdReset), 31, this.vivoGnssIsolateCarGps), 31, this.vivoGnssDeepRevert), 31, this.vivoDeepGnssCandidateAvailable), 31, this.vivoDeepGnssStepAdvanceReady);
    }

    public final boolean isActiveFlowPaused() {
        ServiceOffer serviceOfferOfferFor = offerFor(this.profile.id);
        return (serviceOfferOfferFor == null || !serviceOfferOfferFor.paused || this.access == Access.Active || this.startedSession || isVivoCnCameraRollbackAllowedUnderPause()) ? false : true;
    }

    public final boolean isIntl() {
        ServiceReceipt serviceReceipt = this.serviceReceipt;
        if (serviceReceipt == null || !serviceReceipt.isIntl()) {
            ServiceOffer serviceOffer = this.offer;
            if (!Intrinsics.areEqual(serviceOffer != null ? serviceOffer.region : null, "INTL")) {
                if (!Intrinsics.areEqual(serviceOffer != null ? serviceOffer.currency : null, "USD")) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean isVivoCnCameraRollbackAllowedUnderPause() {
        ServiceOffer serviceOfferOfferFor;
        RomProfile romProfile = this.profile;
        return romProfile.getVivoCnCamera() && (serviceOfferOfferFor = offerFor(romProfile.id)) != null && serviceOfferOfferFor.getRollbackOnly() && this.device.vivoCnCameraInstalled && getVivoCnCameraMode().equals("rollback");
    }

    public final ServiceOffer offerFor(String str) {
        Object next;
        str.getClass();
        Iterator it = this.offers.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((ServiceOffer) next).id.equals(str));
        ServiceOffer serviceOffer = (ServiceOffer) next;
        if (serviceOffer != null) {
            return serviceOffer;
        }
        ServiceOffer serviceOffer2 = this.offer;
        if (serviceOffer2 == null || !serviceOffer2.id.equals(str)) {
            return null;
        }
        return serviceOffer2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WorkflowState(device=");
        sb.append(this.device);
        sb.append(", profile=");
        sb.append(this.profile);
        sb.append(", profiles=");
        sb.append(this.profiles);
        sb.append(", sourceVersion=");
        sb.append(this.sourceVersion);
        sb.append(", targetVersion=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.targetVersion, ", sourceSlot=", this.sourceSlot, ", targetSlot=");
        sb.append(this.targetSlot);
        sb.append(", imageCount=");
        sb.append(this.imageCount);
        sb.append(", imageBytes=");
        sb.append(this.imageBytes);
        sb.append(", screen=");
        sb.append(this.screen);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", sessionId=", this.sessionId, ", preservationReviewPending=", this.preservationReviewPending);
        sb.append(", checks=");
        sb.append(this.checks);
        sb.append(", access=");
        sb.append(this.access);
        sb.append(", serviceReceipt=");
        sb.append(this.serviceReceipt);
        sb.append(", activationBusy=");
        sb.append(this.activationBusy);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", activationPolling=", this.activationPolling, ", recoveryDisplay=", this.recoveryDisplay);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", accessRecoveryBlocked=", this.accessRecoveryBlocked, ", accessRecoveryNotice=", this.accessRecoveryNotice);
        sb.append(", recoverySaveStatus=");
        sb.append(this.recoverySaveStatus);
        sb.append(", offer=");
        sb.append(this.offer);
        sb.append(", offers=");
        sb.append(this.offers);
        sb.append(", catalogLoading=");
        sb.append(this.catalogLoading);
        sb.append(", catalogError=");
        sb.append(this.catalogError);
        sb.append(", appUpdate=");
        sb.append(this.appUpdate);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", canUpdateApp=", this.canUpdateApp, ", updateChecking=", this.updateChecking);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", updateDownloading=", this.updateDownloading, ", updateInstalling=", this.updateInstalling);
        sb.append(", updateStage=");
        sb.append(this.updateStage);
        sb.append(", updateDownloadedBytes=");
        sb.append(this.updateDownloadedBytes);
        sb.append(", canCancelUpdate=");
        sb.append(this.canCancelUpdate);
        sb.append(", updateStatus=");
        sb.append(this.updateStatus);
        sb.append(", basicChecks=");
        sb.append(this.basicChecks);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", downloadBytes=", this.downloadBytes, ", checking=");
        sb.append(this.checking);
        sb.append(", paymentCheckedAt=");
        sb.append(this.paymentCheckedAt);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", paymentCheckError=", this.paymentCheckError, ", writesEnabled=", this.writesEnabled);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", runtimePending=", this.runtimePending, ", downloadsEnabled=", this.downloadsEnabled);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", supported=", this.supported, ", canReplace=", this.canReplace);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", canRun=", this.canRun, ", allOk=", this.allOk);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", busy=", this.busy, ", workerRunning=", this.workerRunning);
        sb.append(", workerObservation=");
        sb.append(this.workerObservation);
        sb.append(", workerCheckFeedback=");
        sb.append(this.workerCheckFeedback);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", workerAccessRecovery=", this.workerAccessRecovery, ", startedSession=", this.startedSession);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", interruptedRoot=", this.interruptedRoot, ", completedSession=", this.completedSession);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", snapshotCleanupAllowed=", this.snapshotCleanupAllowed, ", installCommitted=", this.installCommitted);
        sb.append(", engineResume=");
        sb.append(this.engineResume);
        sb.append(", engineCancelVisible=");
        sb.append(this.engineCancelVisible);
        sb.append(", keepDataVerified=");
        sb.append(this.keepDataVerified);
        sb.append(", completionBoot=");
        sb.append(this.completionBoot);
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, ", keepRecovery=", this.keepRecovery, ", keepArt=", this.keepArt);
        sb.append(", keepUsers=");
        sb.append(this.keepUsers);
        sb.append(", packageReady=");
        sb.append(this.packageReady);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", hasPlan=", this.hasPlan, ", wipe=", this.wipe);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", wipeAccepted=", this.wipeAccepted, ", rescueEnabled=", this.rescueEnabled);
        sb.append(", rescueEditable=");
        sb.append(this.rescueEditable);
        sb.append(", simLockState=");
        sb.append(this.simLockState);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", simFixDetected=", this.simFixDetected, ", simLockConfirmed=", this.simLockConfirmed);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", simLockChecking=", this.simLockChecking, ", simLockCheckFailed=", this.simLockCheckFailed);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", simNetworkStatus=", this.simNetworkStatus, ", connectionReady=", this.connectionReady);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", restartedSinceConnected=", this.restartedSinceConnected, ", developerOptions=", this.developerOptions);
        sb.append(", connectionSetup=");
        sb.append(this.connectionSetup);
        sb.append(", connectionCode=");
        sb.append(this.connectionCode);
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, ", pairingPortInput=", this.pairingPortInput, ", connectPortInput=", this.connectPortInput);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", connectionBusy=", this.connectionBusy, ", connectionStatus=", this.connectionStatus);
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, ", connectionDetail=", this.connectionDetail, ", connectionError=", this.connectionError);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", connectionPermissionError=", this.connectionPermissionError, ", rootProbed=", this.rootProbed);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", bootWaitSeconds=", this.bootWaitSeconds, ", rootBusy=");
        sb.append(this.rootBusy);
        sb.append(", rootSeconds=");
        sb.append(this.rootSeconds);
        sb.append(", rootStatus=");
        sb.append(this.rootStatus);
        sb.append(", rootLines=");
        sb.append(this.rootLines);
        sb.append(", progress=");
        sb.append(this.progress);
        sb.append(", flashStep=");
        sb.append(this.flashStep);
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, ", status=", this.status, ", progressDetail=", this.progressDetail);
        sb.append(", phaseProgress=");
        sb.append(this.phaseProgress);
        sb.append(", imagesDone=");
        sb.append(this.imagesDone);
        sb.append(", phaseRemaining=");
        sb.append(this.phaseRemaining);
        sb.append(", totalRemaining=");
        sb.append(this.totalRemaining);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", flashElapsed=", this.flashElapsed, ", ueInstallPercent=");
        sb.append(this.ueInstallPercent);
        sb.append(", downloadState=");
        sb.append(this.downloadState);
        sb.append(", prepStage=");
        sb.append(this.prepStage);
        sb.append(", prepDone=");
        sb.append(this.prepDone);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", prepTotal=", this.prepTotal, ", prepStartedAt=");
        sb.append(this.prepStartedAt);
        sb.append(", dryRunPassed=");
        sb.append(this.dryRunPassed);
        sb.append(", error=");
        sb.append(this.error);
        sb.append(", errorMessage=");
        sb.append(this.errorMessage);
        sb.append(", errorKind=");
        sb.append(this.errorKind);
        sb.append(", errorSource=");
        sb.append(this.errorSource);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", errorDetail=", this.errorDetail, ", languageChangeAllowed=", this.languageChangeAllowed);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", temporaryRootStatus=", this.temporaryRootStatus, ", temporaryRootReady=", this.temporaryRootReady);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", photosAiLabelStatus=", this.photosAiLabelStatus, ", photosAiLabelReady=", this.photosAiLabelReady);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", photosAiLabelApplied=", this.photosAiLabelApplied, ", photosAiLabelInstalled=", this.photosAiLabelInstalled);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", photosAiLabelRootReady=", this.photosAiLabelRootReady, ", photosAiLabelApproval=", this.photosAiLabelApproval);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", bootDiagnosticStatus=", this.bootDiagnosticStatus, ", bootDiagnosticAttempted=", this.bootDiagnosticAttempted);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", rebootStatus=", this.rebootStatus, ", receiptWarning=", this.receiptWarning);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", rebootPending=", this.rebootPending, ", importName=", this.importName);
        sb.append(", importBytes=");
        sb.append(this.importBytes);
        sb.append(", exporting=");
        sb.append(this.exporting);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", exportStatus=", this.exportStatus, ", exportFailed=", this.exportFailed);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", reporting=", this.reporting, ", reportStatus=", this.reportStatus);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", reportCode=", this.reportCode, ", reportFailed=", this.reportFailed);
        sb.append(", reportContactPending=");
        sb.append(this.reportContactPending);
        sb.append(", ticket=");
        sb.append(this.ticket);
        sb.append(", liveDebugSession=");
        sb.append(this.liveDebugSession);
        sb.append(", remoteLabInvite=");
        sb.append(this.remoteLabInvite);
        sb.append(", logs=");
        sb.append(this.logs);
        sb.append(", keepRefusal=");
        sb.append(this.keepRefusal);
        sb.append(", keepRefusalEntry=");
        sb.append(this.keepRefusalEntry);
        sb.append(", ueNewKernelPending=");
        sb.append(this.ueNewKernelPending);
        sb.append(", ueKernelMismatch=");
        sb.append(this.ueKernelMismatch);
        sb.append(", activeUpgradeHint=");
        sb.append(this.activeUpgradeHint);
        sb.append(", ueCatalogLive=");
        sb.append(this.ueCatalogLive);
        sb.append(", legacyCmtInstalled=false, ueKernelRoots=");
        sb.append(this.ueKernelRoots);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", vivoLiveFullRoot=", this.vivoLiveFullRoot, ", keepCleanupDone=", this.keepCleanupDone);
        sb.append(", reversibleFlow=");
        sb.append(this.reversibleFlow);
        sb.append(", vivoPostFixRetryable=");
        sb.append(this.vivoPostFixRetryable);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", vivoArbConfirmed=", this.vivoArbConfirmed, ", vivoSatGpsConfirmed=", this.vivoSatGpsConfirmed);
        sb.append(", vivoStage2PostbootCheck=");
        sb.append(this.vivoStage2PostbootCheck);
        sb.append(", vivoStage2PostbootChecking=");
        sb.append(this.vivoStage2PostbootChecking);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", vivoStage2Ea56Missing=", this.vivoStage2Ea56Missing, ", vivoRfUserSymptom=", this.vivoRfUserSymptom);
        sb.append(", vivoRfOtaB28Models=");
        sb.append(this.vivoRfOtaB28Models);
        sb.append(", vivoRfAppliedRev=");
        sb.append(this.vivoRfAppliedRev);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", vivoRfAiDiagRunning=", this.vivoRfAiDiagRunning, ", vivoRfAiDiagId=", this.vivoRfAiDiagId);
        sb.append(", vivoRfAiDiagStatus=");
        sb.append(this.vivoRfAiDiagStatus);
        sb.append(", vivoRfAiDiagRound=");
        sb.append(this.vivoRfAiDiagRound);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", vivoRfVoiceCallConsent=", this.vivoRfVoiceCallConsent, ", vivoRfAiDiagCategory=", this.vivoRfAiDiagCategory);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", vivoRfAiDiagSummary=", this.vivoRfAiDiagSummary, ", vivoRfEscalationRecommended=", this.vivoRfEscalationRecommended);
        sb.append(", vivoRfAiDiagError=");
        sb.append(this.vivoRfAiDiagError);
        sb.append(", vivoRfLiveLogs=");
        sb.append(this.vivoRfLiveLogs);
        sb.append(", vivoRfChatMessages=");
        sb.append(this.vivoRfChatMessages);
        sb.append(", vivoRfPendingPrompt=");
        sb.append(this.vivoRfPendingPrompt);
        sb.append(", vivoRfVerifySummary=");
        sb.append(this.vivoRfVerifySummary);
        sb.append(", vivoRfVerifyRemainingSec=");
        sb.append(this.vivoRfVerifyRemainingSec);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", vivoRfQuickRecheckRunning=", this.vivoRfQuickRecheckRunning, ", vivoRfFollowUpBusy=", this.vivoRfFollowUpBusy);
        sb.append(", vivoRfCanFollowUp=");
        sb.append(this.vivoRfCanFollowUp);
        sb.append(", vivoRfFollowUpRemaining=");
        sb.append(this.vivoRfFollowUpRemaining);
        sb.append(", vivoRfTelemetryDegraded=");
        sb.append(this.vivoRfTelemetryDegraded);
        sb.append(", vivoRfUnprovisionedVolteSims=");
        sb.append(this.vivoRfUnprovisionedVolteSims);
        sb.append(", vivoRfPostbootResult=");
        sb.append(this.vivoRfPostbootResult);
        sb.append(", vivoRfHasPendingRecipe=");
        sb.append(this.vivoRfHasPendingRecipe);
        sb.append(", vivoRfHistoryEligibility=");
        sb.append(this.vivoRfHistoryEligibility);
        sb.append(", vivoRfCandidateAvailable=");
        sb.append(this.vivoRfCandidateAvailable);
        sb.append(", vivoZaloAudioResult=");
        sb.append(this.vivoZaloAudioResult);
        sb.append(", vivoDeviceNoticeResult=");
        sb.append(this.vivoDeviceNoticeResult);
        StringBuilder sb2 = new StringBuilder(ObjectListKt$$ExternalSyntheticOutline0.m(sb, ", vivoDeviceNoticeInitMode=", this.vivoDeviceNoticeInitMode));
        sb2.append(", vivoDeviceNoticeUptimeWaitSec=");
        sb2.append(this.vivoDeviceNoticeUptimeWaitSec);
        sb2.append(", vivoGnssQuickFixResult=");
        sb2.append(this.vivoGnssQuickFixResult);
        ErrorCode$EnumUnboxingLocalUtility.m(sb2, ", vivoGnssQuickFixRunning=", this.vivoGnssQuickFixRunning, ", vivoGnssQuickFixError=", this.vivoGnssQuickFixError);
        ErrorCode$EnumUnboxingLocalUtility.m(sb2, ", vivoHasRfOriginRecord=", this.vivoHasRfOriginRecord, ", vivoRfUserRevertedToStock=", this.vivoRfUserRevertedToStock);
        ErrorCode$EnumUnboxingLocalUtility.m(sb2, ", vivoGnssSelected=", this.vivoGnssSelected, ", vivoGnssMethod=", this.vivoGnssMethod);
        ErrorCode$EnumUnboxingLocalUtility.m(sb2, ", vivoGnssColdReset=", this.vivoGnssColdReset, ", vivoGnssIsolateCarGps=", this.vivoGnssIsolateCarGps);
        ErrorCode$EnumUnboxingLocalUtility.m(sb2, ", vivoGnssDeepRevert=", this.vivoGnssDeepRevert, ", vivoDeepGnssCandidateAvailable=", this.vivoDeepGnssCandidateAvailable);
        sb2.append(", vivoDeepGnssStepAdvanceReady=");
        sb2.append(this.vivoDeepGnssStepAdvanceReady);
        sb2.append(", initialVivoGnssSheetOpen=false)");
        return sb2.toString();
    }

    public final VivoGnssUnifiedEvaluation vivoGnssEvaluation() {
        Regex regex = VivoGnssQuickFix.PACKAGE_NAME_RE;
        return VivoGnssQuickFix.evaluateUnifiedState(this.device, this.vivoGnssQuickFixResult, this.vivoRfAppliedRev, this.vivoHasRfOriginRecord, this.vivoRfHistoryEligibility == VivoRfHistoryEligibility.Ineligible);
    }
}
