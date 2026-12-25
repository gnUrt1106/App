package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RootDeploymentSpec {
    public final boolean allowKeepEnvMaterialize;
    public final String helperHash;
    public final boolean isVivoProfile;
    public final String jobPath;
    public final boolean keepLab;
    public final Integer kernelRootMinUptimeSeconds;
    public final boolean kernelRootSingleFire;
    public final String n6SuPath;
    public final String n6WorkDir;
    public final boolean needsMemfd;
    public final String payloadHash;
    public final String phase;
    public final String profileHash;
    public final String rootKind;
    public final Long runtimeAttemptTimeoutMs;
    public final Long runtimeSettleSeconds;
    public final Long runtimeTimeoutMs;
    public final int ueSettleSeconds;
    public final boolean verifyOwnerRootRoute;

    public RootDeploymentSpec(String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str7, String str8, boolean z6, Integer num, int i, Long l, Long l2, Long l3) {
        str2.getClass();
        this.jobPath = str;
        this.profileHash = str2;
        this.phase = str3;
        this.helperHash = str4;
        this.payloadHash = str5;
        this.rootKind = str6;
        this.isVivoProfile = z;
        this.keepLab = z2;
        this.allowKeepEnvMaterialize = z3;
        this.verifyOwnerRootRoute = z4;
        this.needsMemfd = z5;
        this.n6WorkDir = str7;
        this.n6SuPath = str8;
        this.kernelRootSingleFire = z6;
        this.kernelRootMinUptimeSeconds = num;
        this.ueSettleSeconds = i;
        this.runtimeAttemptTimeoutMs = l;
        this.runtimeTimeoutMs = l2;
        this.runtimeSettleSeconds = l3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RootDeploymentSpec)) {
            return false;
        }
        RootDeploymentSpec rootDeploymentSpec = (RootDeploymentSpec) obj;
        return this.jobPath.equals(rootDeploymentSpec.jobPath) && Intrinsics.areEqual(this.profileHash, rootDeploymentSpec.profileHash) && this.phase.equals(rootDeploymentSpec.phase) && this.helperHash.equals(rootDeploymentSpec.helperHash) && this.payloadHash.equals(rootDeploymentSpec.payloadHash) && this.rootKind.equals(rootDeploymentSpec.rootKind) && this.isVivoProfile == rootDeploymentSpec.isVivoProfile && this.keepLab == rootDeploymentSpec.keepLab && this.allowKeepEnvMaterialize == rootDeploymentSpec.allowKeepEnvMaterialize && this.verifyOwnerRootRoute == rootDeploymentSpec.verifyOwnerRootRoute && this.needsMemfd == rootDeploymentSpec.needsMemfd && Intrinsics.areEqual(this.n6WorkDir, rootDeploymentSpec.n6WorkDir) && Intrinsics.areEqual(this.n6SuPath, rootDeploymentSpec.n6SuPath) && this.kernelRootSingleFire == rootDeploymentSpec.kernelRootSingleFire && Intrinsics.areEqual(this.kernelRootMinUptimeSeconds, rootDeploymentSpec.kernelRootMinUptimeSeconds) && this.ueSettleSeconds == rootDeploymentSpec.ueSettleSeconds && Intrinsics.areEqual(this.runtimeAttemptTimeoutMs, rootDeploymentSpec.runtimeAttemptTimeoutMs) && Intrinsics.areEqual(this.runtimeTimeoutMs, rootDeploymentSpec.runtimeTimeoutMs) && Intrinsics.areEqual(this.runtimeSettleSeconds, rootDeploymentSpec.runtimeSettleSeconds);
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.jobPath.hashCode() * 31, 31, this.profileHash), 31, this.phase), 31, this.helperHash), 31, this.payloadHash), 31, this.rootKind), 31, this.isVivoProfile), 31, this.keepLab), 31, this.allowKeepEnvMaterialize), 31, true), 31, this.verifyOwnerRootRoute), 31, this.needsMemfd);
        String str = this.n6WorkDir;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.n6SuPath;
        int iM2 = ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.kernelRootSingleFire);
        Integer num = this.kernelRootMinUptimeSeconds;
        int iM3 = ObjectListKt$$ExternalSyntheticOutline0.m(this.ueSettleSeconds, (iM2 + (num == null ? 0 : num.hashCode())) * 31, 31);
        Long l = this.runtimeAttemptTimeoutMs;
        int iHashCode2 = (iM3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.runtimeTimeoutMs;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.runtimeSettleSeconds;
        return iHashCode3 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("RootDeploymentSpec(jobPath=", this.jobPath, ", profileHash=", this.profileHash, ", phase=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.phase, ", helperHash=", this.helperHash, ", payloadHash=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.payloadHash, ", rootKind=", this.rootKind, ", isVivoProfile=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.isVivoProfile, ", keepLab=", this.keepLab, ", allowKeepEnvMaterialize=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.allowKeepEnvMaterialize, ", allowPreloadRoot=true, verifyOwnerRootRoute=", this.verifyOwnerRootRoute, ", needsMemfd=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.needsMemfd, ", n6WorkDir=", this.n6WorkDir, ", n6SuPath=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.n6SuPath, ", kernelRootSingleFire=", this.kernelRootSingleFire, ", kernelRootMinUptimeSeconds=");
        sbM3m.append(this.kernelRootMinUptimeSeconds);
        sbM3m.append(", ueSettleSeconds=");
        sbM3m.append(this.ueSettleSeconds);
        sbM3m.append(", runtimeAttemptTimeoutMs=");
        sbM3m.append(this.runtimeAttemptTimeoutMs);
        sbM3m.append(", runtimeTimeoutMs=");
        sbM3m.append(this.runtimeTimeoutMs);
        sbM3m.append(", runtimeSettleSeconds=");
        sbM3m.append(this.runtimeSettleSeconds);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
