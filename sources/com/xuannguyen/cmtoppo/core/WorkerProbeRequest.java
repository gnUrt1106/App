package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.service.Access;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class WorkerProbeRequest {
    public final Access access;
    public final boolean bootCompleted;
    public final int bootCount;
    public final boolean bootStateAllowed;
    public final long bootWaitSeconds;
    public final String bootstrapHash;
    public final String currentSlot;
    public final boolean inspectInterruptedWrite;
    public final File jobDir;
    public final int lastStatusPid;
    public final boolean needsBootStamp;
    public final RomProfile profile;
    public final String retainedPlanHash;

    public WorkerProbeRequest(File file, RomProfile romProfile, String str, String str2, int i, boolean z, boolean z2, String str3, int i2, Access access, boolean z3, boolean z4, long j) {
        file.getClass();
        romProfile.getClass();
        str3.getClass();
        access.getClass();
        this.jobDir = file;
        this.profile = romProfile;
        this.retainedPlanHash = str;
        this.bootstrapHash = str2;
        this.lastStatusPid = i;
        this.needsBootStamp = z;
        this.inspectInterruptedWrite = z2;
        this.currentSlot = str3;
        this.bootCount = i2;
        this.access = access;
        this.bootCompleted = z3;
        this.bootStateAllowed = z4;
        this.bootWaitSeconds = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WorkerProbeRequest)) {
            return false;
        }
        WorkerProbeRequest workerProbeRequest = (WorkerProbeRequest) obj;
        return Intrinsics.areEqual(this.jobDir, workerProbeRequest.jobDir) && Intrinsics.areEqual(this.profile, workerProbeRequest.profile) && Intrinsics.areEqual(this.retainedPlanHash, workerProbeRequest.retainedPlanHash) && Intrinsics.areEqual(this.bootstrapHash, workerProbeRequest.bootstrapHash) && this.lastStatusPid == workerProbeRequest.lastStatusPid && this.needsBootStamp == workerProbeRequest.needsBootStamp && this.inspectInterruptedWrite == workerProbeRequest.inspectInterruptedWrite && Intrinsics.areEqual(this.currentSlot, workerProbeRequest.currentSlot) && this.bootCount == workerProbeRequest.bootCount && this.access == workerProbeRequest.access && this.bootCompleted == workerProbeRequest.bootCompleted && this.bootStateAllowed == workerProbeRequest.bootStateAllowed && this.bootWaitSeconds == workerProbeRequest.bootWaitSeconds;
    }

    public final int hashCode() {
        int iHashCode = (this.profile.hashCode() + (this.jobDir.hashCode() * 31)) * 31;
        String str = this.retainedPlanHash;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bootstrapHash;
        return Long.hashCode(this.bootWaitSeconds) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.access.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.bootCount, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.lastStatusPid, (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31, this.needsBootStamp), 31, this.inspectInterruptedWrite), 31, this.currentSlot), 31)) * 31, 31, this.bootCompleted), 31, this.bootStateAllowed);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WorkerProbeRequest(jobDir=");
        sb.append(this.jobDir);
        sb.append(", profile=");
        sb.append(this.profile);
        sb.append(", retainedPlanHash=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.retainedPlanHash, ", bootstrapHash=", this.bootstrapHash, ", lastStatusPid=");
        sb.append(this.lastStatusPid);
        sb.append(", needsBootStamp=");
        sb.append(this.needsBootStamp);
        sb.append(", inspectInterruptedWrite=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.inspectInterruptedWrite, ", currentSlot=", this.currentSlot, ", bootCount=");
        sb.append(this.bootCount);
        sb.append(", access=");
        sb.append(this.access);
        sb.append(", bootCompleted=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.bootCompleted, ", bootStateAllowed=", this.bootStateAllowed, ", bootWaitSeconds=");
        sb.append(this.bootWaitSeconds);
        sb.append(")");
        return sb.toString();
    }
}
