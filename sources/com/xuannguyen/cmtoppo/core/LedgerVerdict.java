package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.ErrorState;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class LedgerVerdict {
    public static final LedgerVerdict EMPTY = new LedgerVerdict(null, 0 == true ? 1 : 0, -1);
    public final boolean allowsReplaceWhenNotDone;
    public final boolean canCancelEngine;
    public final CleanRecovery cleanRecovery;
    public ErrorState contextToken;
    public final boolean crossedWriteBoundary;
    public final String diagnosticMarkersJson;
    public final String effectiveBootStamp;
    public final boolean engineCancelled;
    public final boolean engineOwned;
    public final EngineResume engineResume;
    public final boolean hasActiveMarkersWhenNotDone;
    public final boolean hasEngineJournal;
    public final boolean hasPreflightOk;
    public final boolean hasProbeBoot;
    public final boolean hasQuarantineRequested;
    public final boolean hasRootRequested;
    public final boolean hasWorkerRequested;
    public final boolean incompleteLauncherPrepare;
    public final boolean isOem;
    public final File jobDir;
    public final boolean keepRefused;
    public final LeaseProof lease;
    public final boolean needsBridgeProbe;
    public final boolean oemUpdateStarted;
    public final PrepProgress prep;
    public final String rawStatusJsonText;
    public final Boolean rebooted;
    public final Boolean rebootedByBootCount;
    public final String savedBootStamp;
    public final String sourceSlot;
    public final LedgerStage stage;
    public final int statusPid;
    public final boolean vivoInPlaceReboot;
    public final boolean vivoSm31CleanRollback;
    public final boolean vivoUeOverheatAbort;
    public final boolean vivoUePreKSuccessReboot;
    public final WorkerObservation worker;
    public final int writtenBootCount;

    public LedgerVerdict(File file, LedgerStage ledgerStage, PrepProgress prepProgress, boolean z, WorkerObservation workerObservation, LeaseProof leaseProof, CleanRecovery cleanRecovery, EngineResume engineResume, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, String str, String str2, String str3, int i, Boolean bool, Boolean bool2, int i2, String str4, boolean z18, boolean z19, boolean z20, boolean z21, String str5) {
        ledgerStage.getClass();
        workerObservation.getClass();
        leaseProof.getClass();
        str2.getClass();
        str3.getClass();
        this.jobDir = file;
        this.stage = ledgerStage;
        this.prep = prepProgress;
        this.crossedWriteBoundary = z;
        this.worker = workerObservation;
        this.lease = leaseProof;
        this.cleanRecovery = cleanRecovery;
        this.engineResume = engineResume;
        this.isOem = z2;
        this.hasEngineJournal = z3;
        this.engineOwned = z4;
        this.engineCancelled = z5;
        this.oemUpdateStarted = z6;
        this.canCancelEngine = z7;
        this.vivoSm31CleanRollback = z8;
        this.vivoUeOverheatAbort = z9;
        this.vivoUePreKSuccessReboot = z10;
        this.vivoInPlaceReboot = z11;
        this.hasPreflightOk = z12;
        this.hasProbeBoot = z13;
        this.hasWorkerRequested = z14;
        this.hasQuarantineRequested = z15;
        this.hasRootRequested = z16;
        this.keepRefused = z17;
        this.sourceSlot = str;
        this.savedBootStamp = str2;
        this.effectiveBootStamp = str3;
        this.writtenBootCount = i;
        this.rebootedByBootCount = bool;
        this.rebooted = bool2;
        this.statusPid = i2;
        this.rawStatusJsonText = str4;
        this.hasActiveMarkersWhenNotDone = z18;
        this.allowsReplaceWhenNotDone = z19;
        this.incompleteLauncherPrepare = z20;
        this.needsBridgeProbe = z21;
        this.diagnosticMarkersJson = str5;
    }

    public final boolean canCleanupCowSnapshot(String str, ArrayList arrayList) {
        str.getClass();
        Regex regex = SessionLedger.HEX64;
        RawJobDiskFacts facts = UnsignedKt.getFacts(this);
        if (facts.isDirectory && !SessionLedger.isOemEngineOwned$default(facts) && Intrinsics.areEqual(facts.profileSha, str)) {
            List listListOf = UnsignedKt.listOf((Object[]) new String[]{"write.started", "verified.ok", "finalize.requested", "finalized.ok", "activate.requested", "activated.ok", "wipe.requested", "wipe.ok", "done"});
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                String str2 = (String) obj;
                CollectionsKt__MutableCollectionsKt.addAll(UnsignedKt.listOf((Object[]) new String[]{ErrorCode$EnumUnboxingLocalUtility.m$1(str2, ".requested"), ErrorCode$EnumUnboxingLocalUtility.m$1(str2, ".ok")}), arrayList2);
            }
            ArrayList arrayListPlus = CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList2);
            if (arrayListPlus.isEmpty()) {
                return true;
            }
            int size2 = arrayListPlus.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayListPlus.get(i2);
                i2++;
                if (facts.has((String) obj2)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LedgerVerdict)) {
            return false;
        }
        LedgerVerdict ledgerVerdict = (LedgerVerdict) obj;
        return Intrinsics.areEqual(this.jobDir, ledgerVerdict.jobDir) && this.stage == ledgerVerdict.stage && this.prep == ledgerVerdict.prep && this.crossedWriteBoundary == ledgerVerdict.crossedWriteBoundary && this.worker == ledgerVerdict.worker && Intrinsics.areEqual(this.lease, ledgerVerdict.lease) && this.cleanRecovery == ledgerVerdict.cleanRecovery && this.engineResume == ledgerVerdict.engineResume && this.isOem == ledgerVerdict.isOem && this.hasEngineJournal == ledgerVerdict.hasEngineJournal && this.engineOwned == ledgerVerdict.engineOwned && this.engineCancelled == ledgerVerdict.engineCancelled && this.oemUpdateStarted == ledgerVerdict.oemUpdateStarted && this.canCancelEngine == ledgerVerdict.canCancelEngine && this.vivoSm31CleanRollback == ledgerVerdict.vivoSm31CleanRollback && this.vivoUeOverheatAbort == ledgerVerdict.vivoUeOverheatAbort && this.vivoUePreKSuccessReboot == ledgerVerdict.vivoUePreKSuccessReboot && this.vivoInPlaceReboot == ledgerVerdict.vivoInPlaceReboot && this.hasPreflightOk == ledgerVerdict.hasPreflightOk && this.hasProbeBoot == ledgerVerdict.hasProbeBoot && this.hasWorkerRequested == ledgerVerdict.hasWorkerRequested && this.hasQuarantineRequested == ledgerVerdict.hasQuarantineRequested && this.hasRootRequested == ledgerVerdict.hasRootRequested && this.keepRefused == ledgerVerdict.keepRefused && Intrinsics.areEqual(this.sourceSlot, ledgerVerdict.sourceSlot) && Intrinsics.areEqual(this.savedBootStamp, ledgerVerdict.savedBootStamp) && Intrinsics.areEqual(this.effectiveBootStamp, ledgerVerdict.effectiveBootStamp) && this.writtenBootCount == ledgerVerdict.writtenBootCount && Intrinsics.areEqual(this.rebootedByBootCount, ledgerVerdict.rebootedByBootCount) && Intrinsics.areEqual(this.rebooted, ledgerVerdict.rebooted) && this.statusPid == ledgerVerdict.statusPid && Intrinsics.areEqual(this.rawStatusJsonText, ledgerVerdict.rawStatusJsonText) && this.hasActiveMarkersWhenNotDone == ledgerVerdict.hasActiveMarkersWhenNotDone && this.allowsReplaceWhenNotDone == ledgerVerdict.allowsReplaceWhenNotDone && this.incompleteLauncherPrepare == ledgerVerdict.incompleteLauncherPrepare && this.needsBridgeProbe == ledgerVerdict.needsBridgeProbe && Intrinsics.areEqual(this.diagnosticMarkersJson, ledgerVerdict.diagnosticMarkersJson);
    }

    public final boolean getCanEditRescueChoiceMarkers() {
        List listListOf = UnsignedKt.listOf((Object[]) new String[]{"run.admission.requested", "worker.requested", "quarantine.requested", "done", "snapshot.cleanup.requested", "snapshot.cleanup.plan", "snapshot.cleanup.ok"});
        if (listListOf.isEmpty()) {
            return true;
        }
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            if (UnsignedKt.getFacts(this).has((String) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean getCanRestagePaidPackage() {
        if (this.stage != LedgerStage.UNSTARTED) {
            return false;
        }
        RawJobDiskFacts facts = UnsignedKt.getFacts(this);
        facts.getClass();
        if (facts.entries.containsKey("users.before.json")) {
            return false;
        }
        RawJobDiskFacts facts2 = UnsignedKt.getFacts(this);
        facts2.getClass();
        if (facts2.entries.containsKey("users.prepared.json") || this.keepRefused) {
            return false;
        }
        RawJobDiskFacts facts3 = UnsignedKt.getFacts(this);
        facts3.getClass();
        if (facts3.entries.containsKey("preload-upgrade.json")) {
            return false;
        }
        RawJobDiskFacts facts4 = UnsignedKt.getFacts(this);
        facts4.getClass();
        return !facts4.entries.containsKey("reboot.pending");
    }

    public final int hashCode() {
        File file = this.jobDir;
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.engineResume.hashCode() + ((this.cleanRecovery.hashCode() + ((this.lease.hashCode() + ((this.worker.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m((this.prep.hashCode() + ((this.stage.hashCode() + ((file == null ? 0 : file.hashCode()) * 31)) * 31)) * 31, 31, this.crossedWriteBoundary)) * 31)) * 31)) * 31)) * 31, 31, this.isOem), 31, this.hasEngineJournal), 31, this.engineOwned), 31, this.engineCancelled), 31, this.oemUpdateStarted), 31, this.canCancelEngine), 31, this.vivoSm31CleanRollback), 31, this.vivoUeOverheatAbort), 31, this.vivoUePreKSuccessReboot), 31, this.vivoInPlaceReboot), 31, this.hasPreflightOk), 31, this.hasProbeBoot), 31, this.hasWorkerRequested), 31, this.hasQuarantineRequested), 31, this.hasRootRequested), 31, this.keepRefused);
        String str = this.sourceSlot;
        int iM2 = ObjectListKt$$ExternalSyntheticOutline0.m(this.writtenBootCount, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.savedBootStamp), 31, this.effectiveBootStamp), 31);
        Boolean bool = this.rebootedByBootCount;
        int iHashCode = (iM2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.rebooted;
        int iM3 = ObjectListKt$$ExternalSyntheticOutline0.m(this.statusPid, (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31, 31);
        String str2 = this.rawStatusJsonText;
        return this.diagnosticMarkersJson.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iM3 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.hasActiveMarkersWhenNotDone), 31, this.allowsReplaceWhenNotDone), 31, this.incompleteLauncherPrepare), 31, this.needsBridgeProbe);
    }

    public final boolean isUnstartedBeforeKeepOrDataPolicyChange() {
        if (this.hasWorkerRequested || this.hasQuarantineRequested) {
            return false;
        }
        RawJobDiskFacts facts = UnsignedKt.getFacts(this);
        facts.getClass();
        return !facts.entries.containsKey("done");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LedgerVerdict(jobDir=");
        sb.append(this.jobDir);
        sb.append(", stage=");
        sb.append(this.stage);
        sb.append(", prep=");
        sb.append(this.prep);
        sb.append(", crossedWriteBoundary=");
        sb.append(this.crossedWriteBoundary);
        sb.append(", worker=");
        sb.append(this.worker);
        sb.append(", lease=");
        sb.append(this.lease);
        sb.append(", cleanRecovery=");
        sb.append(this.cleanRecovery);
        sb.append(", engineResume=");
        sb.append(this.engineResume);
        sb.append(", isOem=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.isOem, ", hasEngineJournal=", this.hasEngineJournal, ", engineOwned=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.engineOwned, ", engineCancelled=", this.engineCancelled, ", oemUpdateStarted=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.oemUpdateStarted, ", canCancelEngine=", this.canCancelEngine, ", vivoSm31CleanRollback=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.vivoSm31CleanRollback, ", vivoUeOverheatAbort=", this.vivoUeOverheatAbort, ", vivoUePreKSuccessReboot=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.vivoUePreKSuccessReboot, ", vivoInPlaceReboot=", this.vivoInPlaceReboot, ", hasPreflightOk=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.hasPreflightOk, ", hasProbeBoot=", this.hasProbeBoot, ", hasWorkerRequested=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.hasWorkerRequested, ", hasQuarantineRequested=", this.hasQuarantineRequested, ", hasRootRequested=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.hasRootRequested, ", keepRefused=", this.keepRefused, ", sourceSlot=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.sourceSlot, ", savedBootStamp=", this.savedBootStamp, ", effectiveBootStamp=");
        sb.append(this.effectiveBootStamp);
        sb.append(", writtenBootCount=");
        sb.append(this.writtenBootCount);
        sb.append(", rebootedByBootCount=");
        sb.append(this.rebootedByBootCount);
        sb.append(", rebooted=");
        sb.append(this.rebooted);
        sb.append(", statusPid=");
        sb.append(this.statusPid);
        sb.append(", rawStatusJsonText=");
        sb.append(this.rawStatusJsonText);
        sb.append(", hasActiveMarkersWhenNotDone=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.hasActiveMarkersWhenNotDone, ", allowsReplaceWhenNotDone=", this.allowsReplaceWhenNotDone, ", incompleteLauncherPrepare=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.incompleteLauncherPrepare, ", needsBridgeProbe=", this.needsBridgeProbe, ", diagnosticMarkersJson=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.diagnosticMarkersJson, ")");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LedgerVerdict(File file, WorkerObservation workerObservation, int i) {
        LedgerStage ledgerStage = LedgerStage.ABSENT;
        this((i & 1) != 0 ? null : file, ledgerStage, PrepProgress.CLEAN_DRAFT, false, (i & 16) != 0 ? WorkerObservation.NOT_STARTED : workerObservation, LeaseProof.Absent.INSTANCE, CleanRecovery.NONE, EngineResume.NONE, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, "", "", -1, null, null, 0, null, false, true, false, false, "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}");
    }
}
