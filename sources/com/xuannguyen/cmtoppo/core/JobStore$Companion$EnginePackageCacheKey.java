package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class JobStore$Companion$EnginePackageCacheKey {
    public Object fileKey;
    public String jobPath;
    public long lastModified;
    public long length;
    public String profileHash;
    public String runtimePackageHash;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JobStore$Companion$EnginePackageCacheKey)) {
            return false;
        }
        JobStore$Companion$EnginePackageCacheKey jobStore$Companion$EnginePackageCacheKey = (JobStore$Companion$EnginePackageCacheKey) obj;
        return this.jobPath.equals(jobStore$Companion$EnginePackageCacheKey.jobPath) && Intrinsics.areEqual(this.profileHash, jobStore$Companion$EnginePackageCacheKey.profileHash) && this.runtimePackageHash.equals(jobStore$Companion$EnginePackageCacheKey.runtimePackageHash) && this.lastModified == jobStore$Companion$EnginePackageCacheKey.lastModified && this.length == jobStore$Companion$EnginePackageCacheKey.length && Intrinsics.areEqual(this.fileKey, jobStore$Companion$EnginePackageCacheKey.fileKey);
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(this.length, ObjectListKt$$ExternalSyntheticOutline0.m(this.lastModified, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.jobPath.hashCode() * 31, 31, this.profileHash), 31, this.runtimePackageHash), 31), 31);
        Object obj = this.fileKey;
        return iM + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        String str = this.jobPath;
        String str2 = this.profileHash;
        String str3 = this.runtimePackageHash;
        long j = this.lastModified;
        long j2 = this.length;
        Object obj = this.fileKey;
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("EnginePackageCacheKey(jobPath=", str, ", profileHash=", str2, ", runtimePackageHash=");
        sbM3m.append(str3);
        sbM3m.append(", lastModified=");
        sbM3m.append(j);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", length=", j2, ", fileKey=");
        sbM3m.append(obj);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
