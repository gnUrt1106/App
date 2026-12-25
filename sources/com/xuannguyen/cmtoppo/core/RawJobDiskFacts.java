package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.io.File;
import java.util.Map;
import kotlin.collections.EmptyMap;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RawJobDiskFacts {
    public static final RawJobDiskFacts EMPTY = new RawJobDiskFacts(null, 1073741823);
    public final Boolean contractHasCapacity;
    public final String dataPolicy;
    public final String dryrunBoot;
    public final String effectiveContractRaw;
    public final String effectiveContractSha;
    public final String engineCancelledRaw;
    public final String engineReconcile;
    public final String engineSessionRaw;
    public final String engineStepRaw;
    public final String engineUpdateLogRaw;
    public final Map entries;
    public final String executionJsonlRaw;
    public final String executorRequestRaw;
    public final String executorStateRaw;
    public final boolean isDirectory;
    public final boolean isOemContract;
    public final boolean isVivoContract;
    public final File jobDir;
    public final LeaseProof lease;
    public final String operationEngineCancelRaw;
    public final String probeBoot;
    public final String profileSha;
    public final String sessionPlanRaw;
    public final String sessionSha;
    public final String sourceSlot;
    public final String statusJsonRaw;
    public final String usersProfileRaw;
    public final String vivoSm31FailedRaw;
    public final String workerFailureRaw;
    public final int writtenBootCount;

    public RawJobDiskFacts(File file, boolean z, Map map, LeaseProof leaseProof, String str, String str2, String str3, String str4, String str5, String str6, int i, boolean z2, boolean z3, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, Boolean bool, String str19, String str20, String str21, String str22) {
        this.jobDir = file;
        this.isDirectory = z;
        this.entries = map;
        this.lease = leaseProof;
        this.profileSha = str;
        this.effectiveContractSha = str2;
        this.sessionSha = str3;
        this.sourceSlot = str4;
        this.probeBoot = str5;
        this.dryrunBoot = str6;
        this.writtenBootCount = i;
        this.isOemContract = z2;
        this.isVivoContract = z3;
        this.engineSessionRaw = str7;
        this.engineStepRaw = str8;
        this.engineReconcile = str9;
        this.engineCancelledRaw = str10;
        this.executorRequestRaw = str11;
        this.executorStateRaw = str12;
        this.executionJsonlRaw = str13;
        this.operationEngineCancelRaw = str14;
        this.workerFailureRaw = str15;
        this.statusJsonRaw = str16;
        this.vivoSm31FailedRaw = str17;
        this.engineUpdateLogRaw = str18;
        this.contractHasCapacity = bool;
        this.usersProfileRaw = str19;
        this.effectiveContractRaw = str20;
        this.sessionPlanRaw = str21;
        this.dataPolicy = str22;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RawJobDiskFacts)) {
            return false;
        }
        RawJobDiskFacts rawJobDiskFacts = (RawJobDiskFacts) obj;
        return Intrinsics.areEqual(this.jobDir, rawJobDiskFacts.jobDir) && this.isDirectory == rawJobDiskFacts.isDirectory && Intrinsics.areEqual(this.entries, rawJobDiskFacts.entries) && Intrinsics.areEqual(this.lease, rawJobDiskFacts.lease) && Intrinsics.areEqual(this.profileSha, rawJobDiskFacts.profileSha) && Intrinsics.areEqual(this.effectiveContractSha, rawJobDiskFacts.effectiveContractSha) && Intrinsics.areEqual(this.sessionSha, rawJobDiskFacts.sessionSha) && Intrinsics.areEqual(this.sourceSlot, rawJobDiskFacts.sourceSlot) && Intrinsics.areEqual(this.probeBoot, rawJobDiskFacts.probeBoot) && Intrinsics.areEqual(this.dryrunBoot, rawJobDiskFacts.dryrunBoot) && this.writtenBootCount == rawJobDiskFacts.writtenBootCount && this.isOemContract == rawJobDiskFacts.isOemContract && this.isVivoContract == rawJobDiskFacts.isVivoContract && Intrinsics.areEqual(this.engineSessionRaw, rawJobDiskFacts.engineSessionRaw) && Intrinsics.areEqual(this.engineStepRaw, rawJobDiskFacts.engineStepRaw) && Intrinsics.areEqual(this.engineReconcile, rawJobDiskFacts.engineReconcile) && Intrinsics.areEqual(this.engineCancelledRaw, rawJobDiskFacts.engineCancelledRaw) && Intrinsics.areEqual(this.executorRequestRaw, rawJobDiskFacts.executorRequestRaw) && Intrinsics.areEqual(this.executorStateRaw, rawJobDiskFacts.executorStateRaw) && Intrinsics.areEqual(this.executionJsonlRaw, rawJobDiskFacts.executionJsonlRaw) && Intrinsics.areEqual(this.operationEngineCancelRaw, rawJobDiskFacts.operationEngineCancelRaw) && Intrinsics.areEqual(this.workerFailureRaw, rawJobDiskFacts.workerFailureRaw) && Intrinsics.areEqual(this.statusJsonRaw, rawJobDiskFacts.statusJsonRaw) && Intrinsics.areEqual(this.vivoSm31FailedRaw, rawJobDiskFacts.vivoSm31FailedRaw) && Intrinsics.areEqual(this.engineUpdateLogRaw, rawJobDiskFacts.engineUpdateLogRaw) && Intrinsics.areEqual(this.contractHasCapacity, rawJobDiskFacts.contractHasCapacity) && Intrinsics.areEqual(this.usersProfileRaw, rawJobDiskFacts.usersProfileRaw) && Intrinsics.areEqual(this.effectiveContractRaw, rawJobDiskFacts.effectiveContractRaw) && Intrinsics.areEqual(this.sessionPlanRaw, rawJobDiskFacts.sessionPlanRaw) && Intrinsics.areEqual(this.dataPolicy, rawJobDiskFacts.dataPolicy);
    }

    public final boolean has(String str) {
        str.getClass();
        return this.entries.containsKey(str);
    }

    public final int hashCode() {
        File file = this.jobDir;
        int iHashCode = (this.lease.hashCode() + ((this.entries.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m((file == null ? 0 : file.hashCode()) * 31, 31, this.isDirectory)) * 31)) * 31;
        String str = this.profileSha;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.effectiveContractSha;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sessionSha;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.sourceSlot;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.probeBoot;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.dryrunBoot;
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.writtenBootCount, (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31, 31), 31, this.isOemContract), 31, this.isVivoContract);
        String str7 = this.engineSessionRaw;
        int iHashCode7 = (iM + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.engineStepRaw;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.engineReconcile;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.engineCancelledRaw;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.executorRequestRaw;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.executorStateRaw;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.executionJsonlRaw;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.operationEngineCancelRaw;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.workerFailureRaw;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.statusJsonRaw;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.vivoSm31FailedRaw;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.engineUpdateLogRaw;
        int iHashCode18 = (iHashCode17 + (str18 == null ? 0 : str18.hashCode())) * 31;
        Boolean bool = this.contractHasCapacity;
        int iHashCode19 = (iHashCode18 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str19 = this.usersProfileRaw;
        int iHashCode20 = (iHashCode19 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.effectiveContractRaw;
        int iHashCode21 = (iHashCode20 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.sessionPlanRaw;
        int iHashCode22 = (iHashCode21 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.dataPolicy;
        return iHashCode22 + (str22 != null ? str22.hashCode() : 0);
    }

    public final boolean isRegular(String str) {
        str.getClass();
        DiskEntryMeta diskEntryMeta = (DiskEntryMeta) this.entries.get(str);
        return diskEntryMeta != null && diskEntryMeta.kind == EntryKind.REGULAR;
    }

    public final long sizeOf(String str) {
        DiskEntryMeta diskEntryMeta = (DiskEntryMeta) this.entries.get(str);
        if (diskEntryMeta != null) {
            return diskEntryMeta.size;
        }
        return 0L;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RawJobDiskFacts(jobDir=");
        sb.append(this.jobDir);
        sb.append(", isDirectory=");
        sb.append(this.isDirectory);
        sb.append(", entries=");
        sb.append(this.entries);
        sb.append(", lease=");
        sb.append(this.lease);
        sb.append(", profileSha=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.profileSha, ", effectiveContractSha=", this.effectiveContractSha, ", sessionSha=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.sessionSha, ", sourceSlot=", this.sourceSlot, ", probeBoot=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.probeBoot, ", dryrunBoot=", this.dryrunBoot, ", writtenBootCount=");
        sb.append(this.writtenBootCount);
        sb.append(", isOemContract=");
        sb.append(this.isOemContract);
        sb.append(", isVivoContract=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.isVivoContract, ", engineSessionRaw=", this.engineSessionRaw, ", engineStepRaw=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.engineStepRaw, ", engineReconcile=", this.engineReconcile, ", engineCancelledRaw=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.engineCancelledRaw, ", executorRequestRaw=", this.executorRequestRaw, ", executorStateRaw=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.executorStateRaw, ", executionJsonlRaw=", this.executionJsonlRaw, ", operationEngineCancelRaw=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.operationEngineCancelRaw, ", workerFailureRaw=", this.workerFailureRaw, ", statusJsonRaw=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.statusJsonRaw, ", vivoSm31FailedRaw=", this.vivoSm31FailedRaw, ", engineUpdateLogRaw=");
        sb.append(this.engineUpdateLogRaw);
        sb.append(", contractHasCapacity=");
        sb.append(this.contractHasCapacity);
        sb.append(", usersProfileRaw=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.usersProfileRaw, ", effectiveContractRaw=", this.effectiveContractRaw, ", sessionPlanRaw=");
        sb.append(this.sessionPlanRaw);
        sb.append(", dataPolicy=");
        sb.append(this.dataPolicy);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ RawJobDiskFacts(File file, int i) {
        this((i & 1) != 0 ? null : file, false, EmptyMap.INSTANCE, LeaseProof.Absent.INSTANCE, null, null, null, null, null, null, -1, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }
}
