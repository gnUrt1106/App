package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.core.SimLockState;
import com.xuannguyen.cmtoppo.service.Access;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ChooseStepSlice {
    public Access access;
    public boolean basicChecksEmpty;
    public boolean basicReady;
    public boolean canConfirmSimLock;
    public boolean canPrepareRom;
    public boolean catalogLoading;
    public boolean completedSession;
    public boolean connectionReady;
    public String deviceFingerprint;
    public String deviceName;
    public String deviceProjectId;
    public String deviceRegion;
    public String deviceSourceIdentity;
    public String deviceVersion;
    public boolean downloadsEnabled;
    public boolean editable;
    public boolean errorBlank;
    public boolean flowPaused;
    public boolean hasPlan;
    public int imageCount;
    public boolean packageReady;
    public String profileHash;
    public String profileId;
    public boolean profileLocalPreparation;
    public boolean profileOptionalWipe;
    public boolean profilePreparationOnly;
    public String profileRescueSetupHash;
    public boolean profileSimLockUpgrade;
    public boolean profileSimUpgrade;
    public String profileTargetVersion;
    public boolean profileWipeData;
    public boolean reporting;
    public boolean rescueEditable;
    public boolean rescueEnabled;
    public boolean rootBusy;
    public boolean running;
    public boolean simFixDetected;
    public boolean simLockCheckFailed;
    public boolean simLockChecking;
    public boolean simLockConfirmed;
    public SimLockState simLockState;
    public boolean startedSession;
    public boolean supported;
    public boolean ueCatalogLive;
    public boolean ueNewKernelPending;
    public boolean ueOldKernelNeedsOta;
    public String ueUpgradeHintId;
    public boolean ueUpgradeHintRequired;
    public boolean wipe;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChooseStepSlice)) {
            return false;
        }
        ChooseStepSlice chooseStepSlice = (ChooseStepSlice) obj;
        return Intrinsics.areEqual(this.deviceName, chooseStepSlice.deviceName) && Intrinsics.areEqual(this.deviceRegion, chooseStepSlice.deviceRegion) && Intrinsics.areEqual(this.deviceVersion, chooseStepSlice.deviceVersion) && Intrinsics.areEqual(this.deviceFingerprint, chooseStepSlice.deviceFingerprint) && Intrinsics.areEqual(this.deviceProjectId, chooseStepSlice.deviceProjectId) && this.deviceSourceIdentity.equals(chooseStepSlice.deviceSourceIdentity) && Intrinsics.areEqual(this.profileId, chooseStepSlice.profileId) && Intrinsics.areEqual(this.profileHash, chooseStepSlice.profileHash) && Intrinsics.areEqual(this.profileTargetVersion, chooseStepSlice.profileTargetVersion) && this.profileOptionalWipe == chooseStepSlice.profileOptionalWipe && this.profileWipeData == chooseStepSlice.profileWipeData && this.profileSimUpgrade == chooseStepSlice.profileSimUpgrade && this.profileSimLockUpgrade == chooseStepSlice.profileSimLockUpgrade && this.profileLocalPreparation == chooseStepSlice.profileLocalPreparation && this.profilePreparationOnly == chooseStepSlice.profilePreparationOnly && Intrinsics.areEqual(this.profileRescueSetupHash, chooseStepSlice.profileRescueSetupHash) && this.supported == chooseStepSlice.supported && this.editable == chooseStepSlice.editable && this.running == chooseStepSlice.running && this.rootBusy == chooseStepSlice.rootBusy && this.reporting == chooseStepSlice.reporting && this.startedSession == chooseStepSlice.startedSession && this.completedSession == chooseStepSlice.completedSession && this.packageReady == chooseStepSlice.packageReady && this.wipe == chooseStepSlice.wipe && this.downloadsEnabled == chooseStepSlice.downloadsEnabled && this.canPrepareRom == chooseStepSlice.canPrepareRom && this.imageCount == chooseStepSlice.imageCount && this.catalogLoading == chooseStepSlice.catalogLoading && this.ueCatalogLive == chooseStepSlice.ueCatalogLive && this.ueNewKernelPending == chooseStepSlice.ueNewKernelPending && this.ueOldKernelNeedsOta == chooseStepSlice.ueOldKernelNeedsOta && Intrinsics.areEqual(this.ueUpgradeHintId, chooseStepSlice.ueUpgradeHintId) && this.ueUpgradeHintRequired == chooseStepSlice.ueUpgradeHintRequired && this.basicReady == chooseStepSlice.basicReady && this.basicChecksEmpty == chooseStepSlice.basicChecksEmpty && this.flowPaused == chooseStepSlice.flowPaused && this.access == chooseStepSlice.access && this.simLockState == chooseStepSlice.simLockState && this.simLockChecking == chooseStepSlice.simLockChecking && this.simLockCheckFailed == chooseStepSlice.simLockCheckFailed && this.simLockConfirmed == chooseStepSlice.simLockConfirmed && this.simFixDetected == chooseStepSlice.simFixDetected && this.canConfirmSimLock == chooseStepSlice.canConfirmSimLock && this.connectionReady == chooseStepSlice.connectionReady && this.rescueEnabled == chooseStepSlice.rescueEnabled && this.rescueEditable == chooseStepSlice.rescueEditable && this.hasPlan == chooseStepSlice.hasPlan && this.errorBlank == chooseStepSlice.errorBlank;
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.deviceName.hashCode() * 31, 31, this.deviceRegion), 31, this.deviceVersion), 31, this.deviceFingerprint), 31, this.deviceProjectId), 31, this.deviceSourceIdentity), 31, this.profileId), 31, this.profileHash), 31, this.profileTargetVersion), 31, this.profileOptionalWipe), 31, this.profileWipeData), 31, this.profileSimUpgrade), 31, this.profileSimLockUpgrade), 31, this.profileLocalPreparation), 31, this.profilePreparationOnly);
        String str = this.profileRescueSetupHash;
        int iM2 = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.imageCount, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.supported), 31, this.editable), 31, this.running), 31, this.rootBusy), 31, this.reporting), 31, this.startedSession), 31, this.completedSession), 31, this.packageReady), 31, this.wipe), 31, this.downloadsEnabled), 31, this.canPrepareRom), 31), 31, this.catalogLoading), 31, this.ueCatalogLive), 31, this.ueNewKernelPending), 31, this.ueOldKernelNeedsOta);
        String str2 = this.ueUpgradeHintId;
        return Boolean.hashCode(this.errorBlank) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.simLockState.hashCode() + ((this.access.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iM2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.ueUpgradeHintRequired), 31, this.basicReady), 31, this.basicChecksEmpty), 31, this.flowPaused)) * 31)) * 31, 31, this.simLockChecking), 31, this.simLockCheckFailed), 31, this.simLockConfirmed), 31, this.simFixDetected), 31, this.canConfirmSimLock), 31, this.connectionReady), 31, this.rescueEnabled), 31, this.rescueEditable), 31, this.hasPlan);
    }

    public final String toString() {
        String str = this.deviceName;
        String str2 = this.deviceRegion;
        String str3 = this.deviceVersion;
        String str4 = this.deviceFingerprint;
        String str5 = this.deviceProjectId;
        String str6 = this.deviceSourceIdentity;
        String str7 = this.profileId;
        String str8 = this.profileHash;
        String str9 = this.profileTargetVersion;
        boolean z = this.profileOptionalWipe;
        boolean z2 = this.profileWipeData;
        boolean z3 = this.profileSimUpgrade;
        boolean z4 = this.profileSimLockUpgrade;
        boolean z5 = this.profileLocalPreparation;
        boolean z6 = this.profilePreparationOnly;
        String str10 = this.profileRescueSetupHash;
        boolean z7 = this.supported;
        boolean z8 = this.editable;
        boolean z9 = this.running;
        boolean z10 = this.rootBusy;
        boolean z11 = this.reporting;
        boolean z12 = this.startedSession;
        boolean z13 = this.completedSession;
        boolean z14 = this.packageReady;
        boolean z15 = this.wipe;
        boolean z16 = this.downloadsEnabled;
        boolean z17 = this.canPrepareRom;
        int i = this.imageCount;
        boolean z18 = this.catalogLoading;
        boolean z19 = this.ueCatalogLive;
        boolean z20 = this.ueNewKernelPending;
        boolean z21 = this.ueOldKernelNeedsOta;
        String str11 = this.ueUpgradeHintId;
        boolean z22 = this.ueUpgradeHintRequired;
        boolean z23 = this.basicReady;
        boolean z24 = this.basicChecksEmpty;
        boolean z25 = this.flowPaused;
        Access access = this.access;
        SimLockState simLockState = this.simLockState;
        boolean z26 = this.simLockChecking;
        boolean z27 = this.simLockCheckFailed;
        boolean z28 = this.simLockConfirmed;
        boolean z29 = this.simFixDetected;
        boolean z30 = this.canConfirmSimLock;
        boolean z31 = this.connectionReady;
        boolean z32 = this.rescueEnabled;
        boolean z33 = this.rescueEditable;
        boolean z34 = this.hasPlan;
        boolean z35 = this.errorBlank;
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("ChooseStepSlice(deviceName=", str, ", deviceRegion=", str2, ", deviceVersion=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str3, ", deviceFingerprint=", str4, ", deviceProjectId=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str5, ", deviceSourceIdentity=", str6, ", profileId=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str7, ", profileHash=", str8, ", profileTargetVersion=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, str9, ", profileOptionalWipe=", z, ", profileWipeData=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z2, ", profileSimUpgrade=", z3, ", profileSimLockUpgrade=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z4, ", profileLocalPreparation=", z5, ", profilePreparationOnly=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z6, ", profileRescueSetupHash=", str10, ", supported=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z7, ", editable=", z8, ", running=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z9, ", rootBusy=", z10, ", reporting=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z11, ", startedSession=", z12, ", completedSession=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z13, ", packageReady=", z14, ", wipe=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z15, ", downloadsEnabled=", z16, ", canPrepareRom=");
        sbM3m.append(z17);
        sbM3m.append(", imageCount=");
        sbM3m.append(i);
        sbM3m.append(", catalogLoading=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z18, ", ueCatalogLive=", z19, ", ueNewKernelPending=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z20, ", ueOldKernelNeedsOta=", z21, ", ueUpgradeHintId=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, str11, ", ueUpgradeHintRequired=", z22, ", basicReady=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z23, ", basicChecksEmpty=", z24, ", flowPaused=");
        sbM3m.append(z25);
        sbM3m.append(", access=");
        sbM3m.append(access);
        sbM3m.append(", simLockState=");
        sbM3m.append(simLockState);
        sbM3m.append(", simLockChecking=");
        sbM3m.append(z26);
        sbM3m.append(", simLockCheckFailed=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z27, ", simLockConfirmed=", z28, ", simFixDetected=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z29, ", canConfirmSimLock=", z30, ", connectionReady=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z31, ", rescueEnabled=", z32, ", rescueEditable=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z33, ", hasPlan=", z34, ", errorBlank=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, z35, ")");
    }
}
