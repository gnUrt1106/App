package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.core.EngineResume;
import com.xuannguyen.cmtoppo.core.WorkerObservation;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class FlashStepSlice {
    public boolean busy;
    public boolean canResume;
    public String deviceName;
    public boolean dryRunPassed;
    public boolean editable;
    public EngineResume engineResume;
    public int flashStep;
    public boolean hasPlan;
    public int imageCount;
    public int imagesDone;
    public InstallStage installStage;
    public Float phaseProgress;
    public List phaseRemaining;
    public boolean profileCapacityGuard;
    public boolean profileDevicePolicy;
    public String profileId;
    public boolean profileInlineCapacityGuard;
    public boolean profileModern;
    public boolean profileOemEngine;
    public String profileRescueSetupHash;
    public boolean profileSeparateFinalVerification;
    public boolean profileSimUpgrade;
    public String profileTargetPreloaderHash;
    public String profileTargetRegion;
    public boolean profileUsesUeFlowUi;
    public String profileX10Policy;
    public float progress;
    public String progressDetail;
    public boolean receiptWarning;
    public boolean rescueEditable;
    public boolean rescueEnabled;
    public long rootAttemptTimeoutMinutes;
    public boolean rootBusy;
    public String rootStatus;
    public boolean running;
    public String sessionId;
    public String sourceVersion;
    public String status;
    public String targetVersion;
    public Long totalRemaining;
    public Integer ueInstallPercent;
    public boolean wipe;
    public boolean wipeAccepted;
    public WorkerObservation workerObservation;
    public boolean writesEnabled;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlashStepSlice)) {
            return false;
        }
        FlashStepSlice flashStepSlice = (FlashStepSlice) obj;
        return Intrinsics.areEqual(this.sessionId, flashStepSlice.sessionId) && Intrinsics.areEqual(this.profileId, flashStepSlice.profileId) && this.profileUsesUeFlowUi == flashStepSlice.profileUsesUeFlowUi && this.profileOemEngine == flashStepSlice.profileOemEngine && this.profileCapacityGuard == flashStepSlice.profileCapacityGuard && this.profileDevicePolicy == flashStepSlice.profileDevicePolicy && this.profileSimUpgrade == flashStepSlice.profileSimUpgrade && this.profileSeparateFinalVerification == flashStepSlice.profileSeparateFinalVerification && this.profileModern == flashStepSlice.profileModern && Intrinsics.areEqual(this.profileTargetPreloaderHash, flashStepSlice.profileTargetPreloaderHash) && this.profileX10Policy.equals(flashStepSlice.profileX10Policy) && this.profileInlineCapacityGuard == flashStepSlice.profileInlineCapacityGuard && this.profileTargetRegion.equals(flashStepSlice.profileTargetRegion) && Intrinsics.areEqual(this.profileRescueSetupHash, flashStepSlice.profileRescueSetupHash) && this.rootAttemptTimeoutMinutes == flashStepSlice.rootAttemptTimeoutMinutes && Intrinsics.areEqual(this.deviceName, flashStepSlice.deviceName) && Intrinsics.areEqual(this.sourceVersion, flashStepSlice.sourceVersion) && Intrinsics.areEqual(this.targetVersion, flashStepSlice.targetVersion) && this.imageCount == flashStepSlice.imageCount && this.writesEnabled == flashStepSlice.writesEnabled && this.running == flashStepSlice.running && this.busy == flashStepSlice.busy && this.rootBusy == flashStepSlice.rootBusy && this.dryRunPassed == flashStepSlice.dryRunPassed && this.wipe == flashStepSlice.wipe && this.wipeAccepted == flashStepSlice.wipeAccepted && this.rescueEnabled == flashStepSlice.rescueEnabled && this.rescueEditable == flashStepSlice.rescueEditable && this.hasPlan == flashStepSlice.hasPlan && this.editable == flashStepSlice.editable && this.receiptWarning == flashStepSlice.receiptWarning && this.canResume == flashStepSlice.canResume && this.workerObservation == flashStepSlice.workerObservation && this.engineResume == flashStepSlice.engineResume && this.installStage == flashStepSlice.installStage && Float.compare(this.progress, flashStepSlice.progress) == 0 && this.flashStep == flashStepSlice.flashStep && Intrinsics.areEqual(this.status, flashStepSlice.status) && Intrinsics.areEqual(this.progressDetail, flashStepSlice.progressDetail) && Intrinsics.areEqual(this.phaseProgress, flashStepSlice.phaseProgress) && this.imagesDone == flashStepSlice.imagesDone && Intrinsics.areEqual(this.totalRemaining, flashStepSlice.totalRemaining) && Intrinsics.areEqual(this.ueInstallPercent, flashStepSlice.ueInstallPercent) && Intrinsics.areEqual(this.rootStatus, flashStepSlice.rootStatus) && this.phaseRemaining.equals(flashStepSlice.phaseRemaining);
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.sessionId.hashCode() * 31, 31, this.profileId), 31, this.profileUsesUeFlowUi), 31, this.profileOemEngine), 31, this.profileCapacityGuard), 31, this.profileDevicePolicy), 31, this.profileSimUpgrade), 31, this.profileSeparateFinalVerification), 31, this.profileModern);
        String str = this.profileTargetPreloaderHash;
        int iM2 = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.profileX10Policy), 31, this.profileInlineCapacityGuard), 31, this.profileTargetRegion);
        String str2 = this.profileRescueSetupHash;
        int iM3 = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.flashStep, ObjectListKt$$ExternalSyntheticOutline0.m(this.progress, (this.installStage.hashCode() + ((this.engineResume.hashCode() + ((this.workerObservation.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.imageCount, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.rootAttemptTimeoutMinutes, (iM2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31, this.deviceName), 31, this.sourceVersion), 31, this.targetVersion), 31), 31, this.writesEnabled), 31, this.running), 31, this.busy), 31, this.rootBusy), 31, this.dryRunPassed), 31, this.wipe), 31, this.wipeAccepted), 31, this.rescueEnabled), 31, this.rescueEditable), 31, this.hasPlan), 31, this.editable), 31, this.receiptWarning), 31, this.canResume)) * 31)) * 31)) * 31, 31), 31), 31, this.status), 31, this.progressDetail);
        Float f = this.phaseProgress;
        int iM4 = ObjectListKt$$ExternalSyntheticOutline0.m(this.imagesDone, (iM3 + (f == null ? 0 : f.hashCode())) * 31, 31);
        Long l = this.totalRemaining;
        int iHashCode = (iM4 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.ueInstallPercent;
        return this.phaseRemaining.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode + (num != null ? num.hashCode() : 0)) * 31, 31, this.rootStatus);
    }

    public final String toString() {
        String str = this.sessionId;
        String str2 = this.profileId;
        boolean z = this.profileUsesUeFlowUi;
        boolean z2 = this.profileOemEngine;
        boolean z3 = this.profileCapacityGuard;
        boolean z4 = this.profileDevicePolicy;
        boolean z5 = this.profileSimUpgrade;
        boolean z6 = this.profileSeparateFinalVerification;
        boolean z7 = this.profileModern;
        String str3 = this.profileTargetPreloaderHash;
        String str4 = this.profileX10Policy;
        boolean z8 = this.profileInlineCapacityGuard;
        String str5 = this.profileTargetRegion;
        String str6 = this.profileRescueSetupHash;
        long j = this.rootAttemptTimeoutMinutes;
        String str7 = this.deviceName;
        String str8 = this.sourceVersion;
        String str9 = this.targetVersion;
        int i = this.imageCount;
        boolean z9 = this.writesEnabled;
        boolean z10 = this.running;
        boolean z11 = this.busy;
        boolean z12 = this.rootBusy;
        boolean z13 = this.dryRunPassed;
        boolean z14 = this.wipe;
        boolean z15 = this.wipeAccepted;
        boolean z16 = this.rescueEnabled;
        boolean z17 = this.rescueEditable;
        boolean z18 = this.hasPlan;
        boolean z19 = this.editable;
        boolean z20 = this.receiptWarning;
        boolean z21 = this.canResume;
        WorkerObservation workerObservation = this.workerObservation;
        EngineResume engineResume = this.engineResume;
        InstallStage installStage = this.installStage;
        float f = this.progress;
        int i2 = this.flashStep;
        String str10 = this.status;
        String str11 = this.progressDetail;
        Float f2 = this.phaseProgress;
        int i3 = this.imagesDone;
        Long l = this.totalRemaining;
        Integer num = this.ueInstallPercent;
        String str12 = this.rootStatus;
        List list = this.phaseRemaining;
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("FlashStepSlice(sessionId=", str, ", profileId=", str2, ", profileUsesUeFlowUi=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z, ", profileOemEngine=", z2, ", profileCapacityGuard=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z3, ", profileDevicePolicy=", z4, ", profileSimUpgrade=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z5, ", profileSeparateFinalVerification=", z6, ", profileModern=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z7, ", profileTargetPreloaderHash=", str3, ", profileX10Policy=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, str4, ", profileInlineCapacityGuard=", z8, ", profileTargetRegion=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str5, ", profileRescueSetupHash=", str6, ", rootAttemptTimeoutMinutes=");
        sbM3m.append(j);
        sbM3m.append(", deviceName=");
        sbM3m.append(str7);
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, ", sourceVersion=", str8, ", targetVersion=", str9);
        sbM3m.append(", imageCount=");
        sbM3m.append(i);
        sbM3m.append(", writesEnabled=");
        sbM3m.append(z9);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", running=", z10, ", busy=", z11);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", rootBusy=", z12, ", dryRunPassed=", z13);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", wipe=", z14, ", wipeAccepted=", z15);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", rescueEnabled=", z16, ", rescueEditable=", z17);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", hasPlan=", z18, ", editable=", z19);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", receiptWarning=", z20, ", canResume=", z21);
        sbM3m.append(", workerObservation=");
        sbM3m.append(workerObservation);
        sbM3m.append(", engineResume=");
        sbM3m.append(engineResume);
        sbM3m.append(", installStage=");
        sbM3m.append(installStage);
        sbM3m.append(", progress=");
        sbM3m.append(f);
        sbM3m.append(", flashStep=");
        sbM3m.append(i2);
        sbM3m.append(", status=");
        sbM3m.append(str10);
        sbM3m.append(", progressDetail=");
        sbM3m.append(str11);
        sbM3m.append(", phaseProgress=");
        sbM3m.append(f2);
        sbM3m.append(", imagesDone=");
        sbM3m.append(i3);
        sbM3m.append(", totalRemaining=");
        sbM3m.append(l);
        sbM3m.append(", ueInstallPercent=");
        sbM3m.append(num);
        sbM3m.append(", rootStatus=");
        sbM3m.append(str12);
        sbM3m.append(", phaseRemaining=");
        sbM3m.append(list);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
