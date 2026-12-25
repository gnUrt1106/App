package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import java.io.File;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class SessionDiskSnapshot {
    public final boolean accessRecoveryBlocked;
    public final boolean archivedSpaceTrial;
    public final boolean awaitingArtRestart;
    public final boolean awaitingCommitAutoRetire;
    public final boolean bootDiagnosticAttempted;
    public final CleanRecovery cleanRecovery;
    public final boolean completedSession;
    public final boolean currentDirDone;
    public final boolean currentJobAllowsReplaceWhenNotDone;
    public final boolean currentJobHasActiveMarkersWhenNotDone;
    public final boolean engineCancelVisible;
    public final boolean engineOwned;
    public final EngineResume engineResume;
    public final boolean fingerprintSeen;
    public final long flashStartedAtMs;
    public final boolean hasCancelIntent;
    public final boolean hasCurrentDir;
    public final boolean hasEngineJournal;
    public final boolean hasJob;
    public final boolean hasProbeBoot;
    public final boolean hasQuarantineRequested;
    public final boolean hasSuperSyncVerified;
    public final boolean hasWorkerRequested;
    public final boolean installCommitted;
    public final boolean interruptedRootMarker;
    public final File jobDir;
    public final String jobName;
    public final String jobPolicyText;
    public final boolean keepCleanupSettled;
    public final boolean keepDataVerified;
    public final KeepPostbootSummary keepPostbootSummary;
    public final LedgerVerdict ledger;
    public final boolean legacyWorkerAccessMatches;
    public final String otaRestoreOutcome;
    public final boolean packageReady;
    public final boolean pendingWorker;
    public final Long pinnedMinUptimeSeconds;
    public final String probeSourceFingerprint;
    public final boolean quarantineOk;
    public final String rawStatusJsonText;
    public final boolean rebootBlocked;
    public final String rebootBlockedText;
    public final boolean rebootPendingFile;
    public final SessionReceipt receipt;
    public final boolean rescueChoiceEditable;
    public final boolean resumable;
    public final String sanitizedFailureRaw;
    public final ServiceReceipt serviceReceipt;
    public final boolean sm31CleanRollback;
    public final boolean snapshotCleanupAllowed;
    public final String sourceSlot;
    public final Set verifiedImageNames;
    public final boolean verifiedOk;
    public final boolean vivoArbConfirmed;
    public final boolean vivoInPlaceReboot;
    public final boolean vivoPostFixRetryable;
    public final String vivoTargetOem;
    public final boolean vivoUeCleanAbort;
    public final boolean vivoUePreKSuccessReboot;
    public final boolean wipeAccepted;
    public final int writtenBootCount;

    public SessionDiskSnapshot(File file, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, String str2, int i, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, EngineResume engineResume, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, Long l, boolean z20, boolean z21, boolean z22, boolean z23, boolean z24, boolean z25, boolean z26, boolean z27, CleanRecovery cleanRecovery, LedgerVerdict ledgerVerdict, String str3, boolean z28, boolean z29, boolean z30, SessionReceipt sessionReceipt, ServiceReceipt serviceReceipt, boolean z31, String str4, boolean z32, boolean z33, boolean z34, boolean z35, boolean z36, boolean z37, String str5, String str6, String str7, long j, Set set, boolean z38, boolean z39, String str8, boolean z40, boolean z41, String str9, KeepPostbootSummary keepPostbootSummary) {
        engineResume.getClass();
        cleanRecovery.getClass();
        ledgerVerdict.getClass();
        this.jobDir = file;
        this.hasCurrentDir = z;
        this.currentDirDone = z2;
        this.currentJobAllowsReplaceWhenNotDone = z3;
        this.currentJobHasActiveMarkersWhenNotDone = z4;
        this.hasJob = z5;
        this.jobName = str;
        this.sourceSlot = str2;
        this.writtenBootCount = i;
        this.completedSession = z6;
        this.fingerprintSeen = z7;
        this.rebootBlocked = z8;
        this.rebootPendingFile = z9;
        this.awaitingArtRestart = z10;
        this.engineOwned = z11;
        this.engineResume = engineResume;
        this.engineCancelVisible = z12;
        this.installCommitted = z13;
        this.keepDataVerified = z14;
        this.pendingWorker = z15;
        this.resumable = z16;
        this.snapshotCleanupAllowed = z17;
        this.interruptedRootMarker = z18;
        this.rescueChoiceEditable = z19;
        this.pinnedMinUptimeSeconds = l;
        this.bootDiagnosticAttempted = z20;
        this.legacyWorkerAccessMatches = z21;
        this.archivedSpaceTrial = z22;
        this.vivoPostFixRetryable = z23;
        this.sm31CleanRollback = z24;
        this.vivoUeCleanAbort = z25;
        this.vivoUePreKSuccessReboot = z26;
        this.vivoInPlaceReboot = z27;
        this.cleanRecovery = cleanRecovery;
        this.ledger = ledgerVerdict;
        this.vivoTargetOem = str3;
        this.vivoArbConfirmed = z28;
        this.packageReady = z29;
        this.wipeAccepted = z30;
        this.receipt = sessionReceipt;
        this.serviceReceipt = serviceReceipt;
        this.accessRecoveryBlocked = z31;
        this.jobPolicyText = str4;
        this.hasProbeBoot = z32;
        this.hasEngineJournal = z33;
        this.hasCancelIntent = z34;
        this.hasWorkerRequested = z35;
        this.hasQuarantineRequested = z36;
        this.hasSuperSyncVerified = z37;
        this.rebootBlockedText = str5;
        this.probeSourceFingerprint = str6;
        this.rawStatusJsonText = str7;
        this.flashStartedAtMs = j;
        this.verifiedImageNames = set;
        this.quarantineOk = z38;
        this.verifiedOk = z39;
        this.sanitizedFailureRaw = str8;
        this.keepCleanupSettled = z40;
        this.awaitingCommitAutoRetire = z41;
        this.otaRestoreOutcome = str9;
        this.keepPostbootSummary = keepPostbootSummary;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionDiskSnapshot)) {
            return false;
        }
        SessionDiskSnapshot sessionDiskSnapshot = (SessionDiskSnapshot) obj;
        return Intrinsics.areEqual(this.jobDir, sessionDiskSnapshot.jobDir) && this.hasCurrentDir == sessionDiskSnapshot.hasCurrentDir && this.currentDirDone == sessionDiskSnapshot.currentDirDone && this.currentJobAllowsReplaceWhenNotDone == sessionDiskSnapshot.currentJobAllowsReplaceWhenNotDone && this.currentJobHasActiveMarkersWhenNotDone == sessionDiskSnapshot.currentJobHasActiveMarkersWhenNotDone && this.hasJob == sessionDiskSnapshot.hasJob && Intrinsics.areEqual(this.jobName, sessionDiskSnapshot.jobName) && Intrinsics.areEqual(this.sourceSlot, sessionDiskSnapshot.sourceSlot) && this.writtenBootCount == sessionDiskSnapshot.writtenBootCount && this.completedSession == sessionDiskSnapshot.completedSession && this.fingerprintSeen == sessionDiskSnapshot.fingerprintSeen && this.rebootBlocked == sessionDiskSnapshot.rebootBlocked && this.rebootPendingFile == sessionDiskSnapshot.rebootPendingFile && this.awaitingArtRestart == sessionDiskSnapshot.awaitingArtRestart && this.engineOwned == sessionDiskSnapshot.engineOwned && this.engineResume == sessionDiskSnapshot.engineResume && this.engineCancelVisible == sessionDiskSnapshot.engineCancelVisible && this.installCommitted == sessionDiskSnapshot.installCommitted && this.keepDataVerified == sessionDiskSnapshot.keepDataVerified && this.pendingWorker == sessionDiskSnapshot.pendingWorker && this.resumable == sessionDiskSnapshot.resumable && this.snapshotCleanupAllowed == sessionDiskSnapshot.snapshotCleanupAllowed && this.interruptedRootMarker == sessionDiskSnapshot.interruptedRootMarker && this.rescueChoiceEditable == sessionDiskSnapshot.rescueChoiceEditable && Intrinsics.areEqual(this.pinnedMinUptimeSeconds, sessionDiskSnapshot.pinnedMinUptimeSeconds) && this.bootDiagnosticAttempted == sessionDiskSnapshot.bootDiagnosticAttempted && this.legacyWorkerAccessMatches == sessionDiskSnapshot.legacyWorkerAccessMatches && this.archivedSpaceTrial == sessionDiskSnapshot.archivedSpaceTrial && this.vivoPostFixRetryable == sessionDiskSnapshot.vivoPostFixRetryable && this.sm31CleanRollback == sessionDiskSnapshot.sm31CleanRollback && this.vivoUeCleanAbort == sessionDiskSnapshot.vivoUeCleanAbort && this.vivoUePreKSuccessReboot == sessionDiskSnapshot.vivoUePreKSuccessReboot && this.vivoInPlaceReboot == sessionDiskSnapshot.vivoInPlaceReboot && this.cleanRecovery == sessionDiskSnapshot.cleanRecovery && Intrinsics.areEqual(this.ledger, sessionDiskSnapshot.ledger) && Intrinsics.areEqual(this.vivoTargetOem, sessionDiskSnapshot.vivoTargetOem) && this.vivoArbConfirmed == sessionDiskSnapshot.vivoArbConfirmed && this.packageReady == sessionDiskSnapshot.packageReady && this.wipeAccepted == sessionDiskSnapshot.wipeAccepted && Intrinsics.areEqual(this.receipt, sessionDiskSnapshot.receipt) && Intrinsics.areEqual(this.serviceReceipt, sessionDiskSnapshot.serviceReceipt) && this.accessRecoveryBlocked == sessionDiskSnapshot.accessRecoveryBlocked && Intrinsics.areEqual(this.jobPolicyText, sessionDiskSnapshot.jobPolicyText) && this.hasProbeBoot == sessionDiskSnapshot.hasProbeBoot && this.hasEngineJournal == sessionDiskSnapshot.hasEngineJournal && this.hasCancelIntent == sessionDiskSnapshot.hasCancelIntent && this.hasWorkerRequested == sessionDiskSnapshot.hasWorkerRequested && this.hasQuarantineRequested == sessionDiskSnapshot.hasQuarantineRequested && this.hasSuperSyncVerified == sessionDiskSnapshot.hasSuperSyncVerified && Intrinsics.areEqual(this.rebootBlockedText, sessionDiskSnapshot.rebootBlockedText) && Intrinsics.areEqual(this.probeSourceFingerprint, sessionDiskSnapshot.probeSourceFingerprint) && Intrinsics.areEqual(this.rawStatusJsonText, sessionDiskSnapshot.rawStatusJsonText) && this.flashStartedAtMs == sessionDiskSnapshot.flashStartedAtMs && Intrinsics.areEqual(this.verifiedImageNames, sessionDiskSnapshot.verifiedImageNames) && this.quarantineOk == sessionDiskSnapshot.quarantineOk && this.verifiedOk == sessionDiskSnapshot.verifiedOk && Intrinsics.areEqual(this.sanitizedFailureRaw, sessionDiskSnapshot.sanitizedFailureRaw) && this.keepCleanupSettled == sessionDiskSnapshot.keepCleanupSettled && this.awaitingCommitAutoRetire == sessionDiskSnapshot.awaitingCommitAutoRetire && Intrinsics.areEqual(this.otaRestoreOutcome, sessionDiskSnapshot.otaRestoreOutcome) && Intrinsics.areEqual(this.keepPostbootSummary, sessionDiskSnapshot.keepPostbootSummary);
    }

    public final CleanRecovery getEffectiveCleanRecovery() {
        CleanRecovery cleanRecovery = CleanRecovery.NONE;
        CleanRecovery cleanRecovery2 = this.cleanRecovery;
        if (cleanRecovery2 != cleanRecovery) {
            return cleanRecovery2;
        }
        if (this.engineResume == EngineResume.CANCELLED) {
            return CleanRecovery.ENGINE_CANCELLED;
        }
        if (this.vivoUePreKSuccessReboot) {
            return CleanRecovery.VIVO_UE_PRE_KSUCCESS_REBOOT;
        }
        if (this.vivoUeCleanAbort) {
            return CleanRecovery.VIVO_UE_OVERHEAT_ABORT;
        }
        if (this.sm31CleanRollback) {
            return CleanRecovery.SM31_CLEAN_ROLLBACK;
        }
        return this.vivoInPlaceReboot ? CleanRecovery.VIVO_IN_PLACE_REBOOT : cleanRecovery;
    }

    public final int hashCode() {
        File file = this.jobDir;
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((file == null ? 0 : file.hashCode()) * 31, 31, this.hasCurrentDir), 31, this.currentDirDone), 31, this.currentJobAllowsReplaceWhenNotDone), 31, this.currentJobHasActiveMarkersWhenNotDone), 31, this.hasJob), 31, this.jobName);
        String str = this.sourceSlot;
        int iM2 = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.engineResume.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.writtenBootCount, (iM + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.completedSession), 31, this.fingerprintSeen), 31, this.rebootBlocked), 31, this.rebootPendingFile), 31, this.awaitingArtRestart), 31, this.engineOwned)) * 31, 31, this.engineCancelVisible), 31, this.installCommitted), 31, this.keepDataVerified), 31, this.pendingWorker), 31, this.resumable), 31, this.snapshotCleanupAllowed), 31, this.interruptedRootMarker), 31, this.rescueChoiceEditable);
        Long l = this.pinnedMinUptimeSeconds;
        int iHashCode = (this.ledger.hashCode() + ((this.cleanRecovery.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iM2 + (l == null ? 0 : l.hashCode())) * 31, 31, this.bootDiagnosticAttempted), 31, this.legacyWorkerAccessMatches), 31, this.archivedSpaceTrial), 31, this.vivoPostFixRetryable), 31, this.sm31CleanRollback), 31, this.vivoUeCleanAbort), 31, this.vivoUePreKSuccessReboot), 31, this.vivoInPlaceReboot)) * 31)) * 31;
        String str2 = this.vivoTargetOem;
        int iM3 = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.vivoArbConfirmed), 31, this.packageReady), 31, this.wipeAccepted);
        SessionReceipt sessionReceipt = this.receipt;
        int iHashCode2 = (iM3 + (sessionReceipt == null ? 0 : sessionReceipt.hashCode())) * 31;
        ServiceReceipt serviceReceipt = this.serviceReceipt;
        int iM4 = ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode2 + (serviceReceipt == null ? 0 : serviceReceipt.hashCode())) * 31, 31, this.accessRecoveryBlocked);
        String str3 = this.jobPolicyText;
        int iM5 = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iM4 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.hasProbeBoot), 31, this.hasEngineJournal), 31, this.hasCancelIntent), 31, this.hasWorkerRequested), 31, this.hasQuarantineRequested), 31, this.hasSuperSyncVerified), 31, this.rebootBlockedText), 31, this.probeSourceFingerprint);
        String str4 = this.rawStatusJsonText;
        int iM6 = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.verifiedImageNames.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.flashStartedAtMs, (iM5 + (str4 == null ? 0 : str4.hashCode())) * 31, 31)) * 31, 31, this.quarantineOk), 31, this.verifiedOk);
        String str5 = this.sanitizedFailureRaw;
        return this.keepPostbootSummary.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iM6 + (str5 != null ? str5.hashCode() : 0)) * 31, 31, this.keepCleanupSettled), 31, this.awaitingCommitAutoRetire), 31, this.otaRestoreOutcome);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SessionDiskSnapshot(jobDir=");
        sb.append(this.jobDir);
        sb.append(", hasCurrentDir=");
        sb.append(this.hasCurrentDir);
        sb.append(", currentDirDone=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.currentDirDone, ", currentJobAllowsReplaceWhenNotDone=", this.currentJobAllowsReplaceWhenNotDone, ", currentJobHasActiveMarkersWhenNotDone=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.currentJobHasActiveMarkersWhenNotDone, ", hasJob=", this.hasJob, ", jobName=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.jobName, ", sourceSlot=", this.sourceSlot, ", writtenBootCount=");
        sb.append(this.writtenBootCount);
        sb.append(", completedSession=");
        sb.append(this.completedSession);
        sb.append(", fingerprintSeen=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.fingerprintSeen, ", rebootBlocked=", this.rebootBlocked, ", rebootPendingFile=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.rebootPendingFile, ", awaitingArtRestart=", this.awaitingArtRestart, ", engineOwned=");
        sb.append(this.engineOwned);
        sb.append(", engineResume=");
        sb.append(this.engineResume);
        sb.append(", engineCancelVisible=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.engineCancelVisible, ", installCommitted=", this.installCommitted, ", keepDataVerified=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.keepDataVerified, ", pendingWorker=", this.pendingWorker, ", resumable=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.resumable, ", snapshotCleanupAllowed=", this.snapshotCleanupAllowed, ", interruptedRootMarker=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.interruptedRootMarker, ", rescueChoiceEditable=", this.rescueChoiceEditable, ", pinnedMinUptimeSeconds=");
        sb.append(this.pinnedMinUptimeSeconds);
        sb.append(", bootDiagnosticAttempted=");
        sb.append(this.bootDiagnosticAttempted);
        sb.append(", legacyWorkerAccessMatches=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.legacyWorkerAccessMatches, ", archivedSpaceTrial=", this.archivedSpaceTrial, ", vivoPostFixRetryable=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.vivoPostFixRetryable, ", sm31CleanRollback=", this.sm31CleanRollback, ", vivoUeCleanAbort=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.vivoUeCleanAbort, ", vivoUePreKSuccessReboot=", this.vivoUePreKSuccessReboot, ", vivoInPlaceReboot=");
        sb.append(this.vivoInPlaceReboot);
        sb.append(", cleanRecovery=");
        sb.append(this.cleanRecovery);
        sb.append(", ledger=");
        sb.append(this.ledger);
        sb.append(", vivoTargetOem=");
        sb.append(this.vivoTargetOem);
        sb.append(", vivoArbConfirmed=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.vivoArbConfirmed, ", packageReady=", this.packageReady, ", wipeAccepted=");
        sb.append(this.wipeAccepted);
        sb.append(", receipt=");
        sb.append(this.receipt);
        sb.append(", serviceReceipt=");
        sb.append(this.serviceReceipt);
        sb.append(", accessRecoveryBlocked=");
        sb.append(this.accessRecoveryBlocked);
        sb.append(", jobPolicyText=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.jobPolicyText, ", hasProbeBoot=", this.hasProbeBoot, ", hasEngineJournal=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.hasEngineJournal, ", hasCancelIntent=", this.hasCancelIntent, ", hasWorkerRequested=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.hasWorkerRequested, ", hasQuarantineRequested=", this.hasQuarantineRequested, ", hasSuperSyncVerified=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.hasSuperSyncVerified, ", rebootBlockedText=", this.rebootBlockedText, ", probeSourceFingerprint=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.probeSourceFingerprint, ", rawStatusJsonText=", this.rawStatusJsonText, ", flashStartedAtMs=");
        sb.append(this.flashStartedAtMs);
        sb.append(", verifiedImageNames=");
        sb.append(this.verifiedImageNames);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", quarantineOk=", this.quarantineOk, ", verifiedOk=", this.verifiedOk);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", sanitizedFailureRaw=", this.sanitizedFailureRaw, ", keepCleanupSettled=", this.keepCleanupSettled);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", awaitingCommitAutoRetire=", this.awaitingCommitAutoRetire, ", otaRestoreOutcome=", this.otaRestoreOutcome);
        sb.append(", keepPostbootSummary=");
        sb.append(this.keepPostbootSummary);
        sb.append(")");
        return sb.toString();
    }

    public SessionDiskSnapshot(boolean z, boolean z2, boolean z3, boolean z4, Long l, boolean z5, LedgerVerdict ledgerVerdict, int i, int i2) {
        this(null, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? true : z3, (i & 16) != 0 ? false : z4, false, "", null, -1, false, false, false, false, false, false, EngineResume.NONE, false, false, false, false, false, false, false, true, (i & 16777216) != 0 ? null : l, false, false, (i & 134217728) != 0 ? false : z5, false, false, false, false, false, CleanRecovery.NONE, (i2 & 4) != 0 ? LedgerVerdict.EMPTY : ledgerVerdict, null, true, false, false, null, null, false, null, false, false, false, false, false, false, "", "", null, 0L, EmptySet.INSTANCE, false, false, null, false, false, "", new KeepPostbootSummary());
    }
}
