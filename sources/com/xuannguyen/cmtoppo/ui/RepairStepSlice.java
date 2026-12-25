package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.ErrorKind;
import com.xuannguyen.cmtoppo.ErrorSource;
import com.xuannguyen.cmtoppo.UiText;
import com.xuannguyen.cmtoppo.core.EngineResume;
import com.xuannguyen.cmtoppo.service.Access;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RepairStepSlice {
    public Access access;
    public boolean bootWaitZero;
    public boolean canResetOta;
    public boolean completedSession;
    public String connectionError;
    public boolean connectionReady;
    public boolean editable;
    public boolean engineCancelVisible;
    public EngineResume engineResume;
    public String error;
    public ErrorKind errorKind;
    public UiText errorMessage;
    public ErrorSource errorSource;
    public boolean exportFailed;
    public String exportStatus;
    public boolean exporting;
    public boolean hasLiveDebugSession;
    public boolean needsOtaReset;
    public String profileId;
    public boolean profileModern;
    public boolean profileOemEngine;
    public boolean profileSimUpgrade;
    public boolean profileUsesUeFlowUi;
    public String reportCode;
    public boolean reportFailed;
    public String reportStatus;
    public boolean reporting;
    public boolean retryRepeatsFailure;
    public boolean rootBusy;
    public int rootRestartTitle;
    public boolean running;
    public String sessionId;
    public boolean snapshotCleanupAllowed;
    public boolean startedSession;
    public String status;
    public boolean supported;
    public String ticketCode;
    public boolean ticketOpen;
    public String upgradeHintMax;
    public boolean upgradeHintSupportsKeep;
    public String upgradeHintTarget;
    public boolean upgradeHintTrial;
    public boolean wipe;
    public boolean writesEnabled;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RepairStepSlice)) {
            return false;
        }
        RepairStepSlice repairStepSlice = (RepairStepSlice) obj;
        return Intrinsics.areEqual(this.sessionId, repairStepSlice.sessionId) && Intrinsics.areEqual(this.error, repairStepSlice.error) && Intrinsics.areEqual(this.errorMessage, repairStepSlice.errorMessage) && this.errorKind == repairStepSlice.errorKind && this.errorSource == repairStepSlice.errorSource && this.rootRestartTitle == repairStepSlice.rootRestartTitle && Intrinsics.areEqual(this.connectionError, repairStepSlice.connectionError) && this.running == repairStepSlice.running && this.rootBusy == repairStepSlice.rootBusy && this.reporting == repairStepSlice.reporting && this.exporting == repairStepSlice.exporting && this.supported == repairStepSlice.supported && this.editable == repairStepSlice.editable && this.startedSession == repairStepSlice.startedSession && this.completedSession == repairStepSlice.completedSession && this.writesEnabled == repairStepSlice.writesEnabled && this.wipe == repairStepSlice.wipe && this.engineResume == repairStepSlice.engineResume && this.engineCancelVisible == repairStepSlice.engineCancelVisible && this.retryRepeatsFailure == repairStepSlice.retryRepeatsFailure && this.needsOtaReset == repairStepSlice.needsOtaReset && this.canResetOta == repairStepSlice.canResetOta && this.snapshotCleanupAllowed == repairStepSlice.snapshotCleanupAllowed && this.connectionReady == repairStepSlice.connectionReady && this.access == repairStepSlice.access && this.profileUsesUeFlowUi == repairStepSlice.profileUsesUeFlowUi && this.profileOemEngine == repairStepSlice.profileOemEngine && this.profileSimUpgrade == repairStepSlice.profileSimUpgrade && this.profileModern == repairStepSlice.profileModern && Intrinsics.areEqual(this.profileId, repairStepSlice.profileId) && this.bootWaitZero == repairStepSlice.bootWaitZero && Intrinsics.areEqual(this.status, repairStepSlice.status) && Intrinsics.areEqual(this.reportStatus, repairStepSlice.reportStatus) && Intrinsics.areEqual(this.reportCode, repairStepSlice.reportCode) && this.reportFailed == repairStepSlice.reportFailed && Intrinsics.areEqual(this.exportStatus, repairStepSlice.exportStatus) && this.exportFailed == repairStepSlice.exportFailed && this.hasLiveDebugSession == repairStepSlice.hasLiveDebugSession && Intrinsics.areEqual(this.ticketCode, repairStepSlice.ticketCode) && this.ticketOpen == repairStepSlice.ticketOpen && Intrinsics.areEqual(this.upgradeHintTarget, repairStepSlice.upgradeHintTarget) && Intrinsics.areEqual(this.upgradeHintMax, repairStepSlice.upgradeHintMax) && this.upgradeHintSupportsKeep == repairStepSlice.upgradeHintSupportsKeep && this.upgradeHintTrial == repairStepSlice.upgradeHintTrial;
    }

    public final int hashCode() {
        int iHashCode = (this.errorKind.hashCode() + ((this.errorMessage.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.sessionId.hashCode() * 31, 31, this.error)) * 31)) * 31;
        ErrorSource errorSource = this.errorSource;
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.access.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.engineResume.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.rootRestartTitle, (iHashCode + (errorSource == null ? 0 : errorSource.hashCode())) * 31, 31), 31, this.connectionError), 31, this.running), 31, this.rootBusy), 31, this.reporting), 31, this.exporting), 31, this.supported), 31, this.editable), 31, this.startedSession), 31, this.completedSession), 31, this.writesEnabled), 31, this.wipe)) * 31, 31, this.engineCancelVisible), 31, this.retryRepeatsFailure), 31, this.needsOtaReset), 31, this.canResetOta), 31, this.snapshotCleanupAllowed), 31, this.connectionReady)) * 31, 31, this.profileUsesUeFlowUi), 31, this.profileOemEngine), 31, this.profileSimUpgrade), 31, this.profileModern), 31, this.profileId), 31, this.bootWaitZero), 31, this.status), 31, this.reportStatus), 31, this.reportCode), 31, this.reportFailed), 31, this.exportStatus), 31, this.exportFailed), 31, this.hasLiveDebugSession);
        String str = this.ticketCode;
        int iM2 = ObjectListKt$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.ticketOpen);
        String str2 = this.upgradeHintTarget;
        int iHashCode2 = (iM2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.upgradeHintMax;
        return Boolean.hashCode(this.upgradeHintTrial) + ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.upgradeHintSupportsKeep);
    }

    public final String toString() {
        String str = this.sessionId;
        String str2 = this.error;
        UiText uiText = this.errorMessage;
        ErrorKind errorKind = this.errorKind;
        ErrorSource errorSource = this.errorSource;
        int i = this.rootRestartTitle;
        String str3 = this.connectionError;
        boolean z = this.running;
        boolean z2 = this.rootBusy;
        boolean z3 = this.reporting;
        boolean z4 = this.exporting;
        boolean z5 = this.supported;
        boolean z6 = this.editable;
        boolean z7 = this.startedSession;
        boolean z8 = this.completedSession;
        boolean z9 = this.writesEnabled;
        boolean z10 = this.wipe;
        EngineResume engineResume = this.engineResume;
        boolean z11 = this.engineCancelVisible;
        boolean z12 = this.retryRepeatsFailure;
        boolean z13 = this.needsOtaReset;
        boolean z14 = this.canResetOta;
        boolean z15 = this.snapshotCleanupAllowed;
        boolean z16 = this.connectionReady;
        Access access = this.access;
        boolean z17 = this.profileUsesUeFlowUi;
        boolean z18 = this.profileOemEngine;
        boolean z19 = this.profileSimUpgrade;
        boolean z20 = this.profileModern;
        String str4 = this.profileId;
        boolean z21 = this.bootWaitZero;
        String str5 = this.status;
        String str6 = this.reportStatus;
        String str7 = this.reportCode;
        boolean z22 = this.reportFailed;
        String str8 = this.exportStatus;
        boolean z23 = this.exportFailed;
        boolean z24 = this.hasLiveDebugSession;
        String str9 = this.ticketCode;
        boolean z25 = this.ticketOpen;
        String str10 = this.upgradeHintTarget;
        String str11 = this.upgradeHintMax;
        boolean z26 = this.upgradeHintSupportsKeep;
        boolean z27 = this.upgradeHintTrial;
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("RepairStepSlice(sessionId=", str, ", error=", str2, ", errorMessage=");
        sbM3m.append(uiText);
        sbM3m.append(", errorKind=");
        sbM3m.append(errorKind);
        sbM3m.append(", errorSource=");
        sbM3m.append(errorSource);
        sbM3m.append(", rootRestartTitle=");
        sbM3m.append(i);
        sbM3m.append(", connectionError=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, str3, ", running=", z, ", rootBusy=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z2, ", reporting=", z3, ", exporting=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z4, ", supported=", z5, ", editable=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z6, ", startedSession=", z7, ", completedSession=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z8, ", writesEnabled=", z9, ", wipe=");
        sbM3m.append(z10);
        sbM3m.append(", engineResume=");
        sbM3m.append(engineResume);
        sbM3m.append(", engineCancelVisible=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z11, ", retryRepeatsFailure=", z12, ", needsOtaReset=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z13, ", canResetOta=", z14, ", snapshotCleanupAllowed=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z15, ", connectionReady=", z16, ", access=");
        sbM3m.append(access);
        sbM3m.append(", profileUsesUeFlowUi=");
        sbM3m.append(z17);
        sbM3m.append(", profileOemEngine=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z18, ", profileSimUpgrade=", z19, ", profileModern=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z20, ", profileId=", str4, ", bootWaitZero=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z21, ", status=", str5, ", reportStatus=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str6, ", reportCode=", str7, ", reportFailed=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z22, ", exportStatus=", str8, ", exportFailed=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z23, ", hasLiveDebugSession=", z24, ", ticketCode=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, str9, ", ticketOpen=", z25, ", upgradeHintTarget=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str10, ", upgradeHintMax=", str11, ", upgradeHintSupportsKeep=");
        sbM3m.append(z26);
        sbM3m.append(", upgradeHintTrial=");
        sbM3m.append(z27);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
