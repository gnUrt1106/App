package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.service.Access;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class SessionLiveState {
    public final Access access;
    public final boolean activationBusy;
    public final boolean activationPolling;
    public final boolean allOk;
    public final boolean apkInstallerRunning;
    public final boolean appUpdateRunning;
    public final int bootCount;
    public final long bootElapsedMillis;
    public final boolean busy;
    public final boolean checksBusy;
    public final boolean connectionBusy;
    public final DeviceInfo device;
    public final boolean downloadPending;
    public final boolean downloadServiceRunning;
    public final Boolean livePackageReady;
    public final SessionReceipt liveReceipt;
    public final Boolean liveWipeAccepted;
    public final boolean operationBusy;
    public final Pair preservationPrepared;
    public final RomProfile profile;
    public final List profiles;
    public final boolean rescueEnabled;
    public final boolean rootBusy;
    public final boolean rootProbed;
    public final boolean runtimeRecoverySuccess;
    public final String selectedVivoTargetOem;
    public final int sessionSchema;
    public final boolean sessionSourceChanged;
    public final boolean simLockRomAllowed;
    public final JSONObject simPostboot;
    public final boolean ueChannel;
    public final List ueKernelRoots;
    public final boolean updateDownloading;
    public final boolean useLiveReceiptOverride;
    public final boolean vivoLiveFullRoot;
    public final WorkerObservation workerObservation;

    public SessionLiveState(RomProfile romProfile, List list, DeviceInfo deviceInfo, int i, long j, boolean z, List list2, boolean z2, String str, JSONObject jSONObject, boolean z3, boolean z4, boolean z5, boolean z6, int i2, boolean z7, boolean z8, Access access, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, WorkerObservation workerObservation, Pair pair, Boolean bool, Boolean bool2, SessionReceipt sessionReceipt, boolean z21) {
        romProfile.getClass();
        list.getClass();
        deviceInfo.getClass();
        list2.getClass();
        str.getClass();
        access.getClass();
        workerObservation.getClass();
        this.profile = romProfile;
        this.profiles = list;
        this.device = deviceInfo;
        this.bootCount = i;
        this.bootElapsedMillis = j;
        this.ueChannel = z;
        this.ueKernelRoots = list2;
        this.vivoLiveFullRoot = z2;
        this.selectedVivoTargetOem = str;
        this.simPostboot = jSONObject;
        this.runtimeRecoverySuccess = z3;
        this.sessionSourceChanged = z4;
        this.simLockRomAllowed = z5;
        this.rescueEnabled = z6;
        this.sessionSchema = i2;
        this.checksBusy = z7;
        this.allOk = z8;
        this.access = access;
        this.busy = z9;
        this.operationBusy = z10;
        this.connectionBusy = z11;
        this.rootBusy = z12;
        this.rootProbed = z13;
        this.activationBusy = z14;
        this.activationPolling = z15;
        this.downloadPending = z16;
        this.downloadServiceRunning = z17;
        this.updateDownloading = z18;
        this.appUpdateRunning = z19;
        this.apkInstallerRunning = z20;
        this.workerObservation = workerObservation;
        this.preservationPrepared = pair;
        this.livePackageReady = bool;
        this.liveWipeAccepted = bool2;
        this.liveReceipt = sessionReceipt;
        this.useLiveReceiptOverride = z21;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionLiveState)) {
            return false;
        }
        SessionLiveState sessionLiveState = (SessionLiveState) obj;
        return Intrinsics.areEqual(this.profile, sessionLiveState.profile) && Intrinsics.areEqual(this.profiles, sessionLiveState.profiles) && Intrinsics.areEqual(this.device, sessionLiveState.device) && this.bootCount == sessionLiveState.bootCount && this.bootElapsedMillis == sessionLiveState.bootElapsedMillis && this.ueChannel == sessionLiveState.ueChannel && Intrinsics.areEqual(this.ueKernelRoots, sessionLiveState.ueKernelRoots) && this.vivoLiveFullRoot == sessionLiveState.vivoLiveFullRoot && Intrinsics.areEqual(this.selectedVivoTargetOem, sessionLiveState.selectedVivoTargetOem) && Intrinsics.areEqual(this.simPostboot, sessionLiveState.simPostboot) && this.runtimeRecoverySuccess == sessionLiveState.runtimeRecoverySuccess && this.sessionSourceChanged == sessionLiveState.sessionSourceChanged && this.simLockRomAllowed == sessionLiveState.simLockRomAllowed && this.rescueEnabled == sessionLiveState.rescueEnabled && this.sessionSchema == sessionLiveState.sessionSchema && this.checksBusy == sessionLiveState.checksBusy && this.allOk == sessionLiveState.allOk && this.access == sessionLiveState.access && this.busy == sessionLiveState.busy && this.operationBusy == sessionLiveState.operationBusy && this.connectionBusy == sessionLiveState.connectionBusy && this.rootBusy == sessionLiveState.rootBusy && this.rootProbed == sessionLiveState.rootProbed && this.activationBusy == sessionLiveState.activationBusy && this.activationPolling == sessionLiveState.activationPolling && this.downloadPending == sessionLiveState.downloadPending && this.downloadServiceRunning == sessionLiveState.downloadServiceRunning && this.updateDownloading == sessionLiveState.updateDownloading && this.appUpdateRunning == sessionLiveState.appUpdateRunning && this.apkInstallerRunning == sessionLiveState.apkInstallerRunning && this.workerObservation == sessionLiveState.workerObservation && Intrinsics.areEqual(this.preservationPrepared, sessionLiveState.preservationPrepared) && Intrinsics.areEqual(this.livePackageReady, sessionLiveState.livePackageReady) && Intrinsics.areEqual(this.liveWipeAccepted, sessionLiveState.liveWipeAccepted) && Intrinsics.areEqual(this.liveReceipt, sessionLiveState.liveReceipt) && this.useLiveReceiptOverride == sessionLiveState.useLiveReceiptOverride;
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.ueKernelRoots, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.bootElapsedMillis, ObjectListKt$$ExternalSyntheticOutline0.m(this.bootCount, (this.device.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.profiles, this.profile.hashCode() * 31, 31)) * 31, 31), 31), 31, this.ueChannel), 31), 31, this.vivoLiveFullRoot), 31, this.selectedVivoTargetOem);
        JSONObject jSONObject = this.simPostboot;
        int iHashCode = (this.workerObservation.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.access.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.sessionSchema, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iM + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31, 31, this.runtimeRecoverySuccess), 31, this.sessionSourceChanged), 31, this.simLockRomAllowed), 31, this.rescueEnabled), 31), 31, this.checksBusy), 31, this.allOk)) * 31, 31, this.busy), 31, this.operationBusy), 31, this.connectionBusy), 31, this.rootBusy), 31, this.rootProbed), 31, this.activationBusy), 31, this.activationPolling), 31, this.downloadPending), 31, this.downloadServiceRunning), 31, this.updateDownloading), 31, this.appUpdateRunning), 31, this.apkInstallerRunning)) * 31;
        Pair pair = this.preservationPrepared;
        int iHashCode2 = (iHashCode + (pair == null ? 0 : pair.hashCode())) * 31;
        Boolean bool = this.livePackageReady;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.liveWipeAccepted;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        SessionReceipt sessionReceipt = this.liveReceipt;
        return Boolean.hashCode(this.useLiveReceiptOverride) + ((iHashCode4 + (sessionReceipt != null ? sessionReceipt.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SessionLiveState(profile=");
        sb.append(this.profile);
        sb.append(", profiles=");
        sb.append(this.profiles);
        sb.append(", device=");
        sb.append(this.device);
        sb.append(", bootCount=");
        sb.append(this.bootCount);
        sb.append(", bootElapsedMillis=");
        sb.append(this.bootElapsedMillis);
        sb.append(", ueChannel=");
        sb.append(this.ueChannel);
        sb.append(", ueKernelRoots=");
        sb.append(this.ueKernelRoots);
        sb.append(", vivoLiveFullRoot=");
        sb.append(this.vivoLiveFullRoot);
        sb.append(", selectedVivoTargetOem=");
        sb.append(this.selectedVivoTargetOem);
        sb.append(", simPostboot=");
        sb.append(this.simPostboot);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", runtimeRecoverySuccess=", this.runtimeRecoverySuccess, ", sessionSourceChanged=", this.sessionSourceChanged);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", simLockRomAllowed=", this.simLockRomAllowed, ", rescueEnabled=", this.rescueEnabled);
        sb.append(", sessionSchema=");
        sb.append(this.sessionSchema);
        sb.append(", checksBusy=");
        sb.append(this.checksBusy);
        sb.append(", allOk=");
        sb.append(this.allOk);
        sb.append(", access=");
        sb.append(this.access);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", busy=", this.busy, ", operationBusy=", this.operationBusy);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", connectionBusy=", this.connectionBusy, ", rootBusy=", this.rootBusy);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", rootProbed=", this.rootProbed, ", activationBusy=", this.activationBusy);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", activationPolling=", this.activationPolling, ", downloadPending=", this.downloadPending);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", downloadServiceRunning=", this.downloadServiceRunning, ", updateDownloading=", this.updateDownloading);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", appUpdateRunning=", this.appUpdateRunning, ", apkInstallerRunning=", this.apkInstallerRunning);
        sb.append(", workerObservation=");
        sb.append(this.workerObservation);
        sb.append(", preservationPrepared=");
        sb.append(this.preservationPrepared);
        sb.append(", livePackageReady=");
        sb.append(this.livePackageReady);
        sb.append(", liveWipeAccepted=");
        sb.append(this.liveWipeAccepted);
        sb.append(", liveReceipt=");
        sb.append(this.liveReceipt);
        sb.append(", useLiveReceiptOverride=");
        sb.append(this.useLiveReceiptOverride);
        sb.append(")");
        return sb.toString();
    }
}
