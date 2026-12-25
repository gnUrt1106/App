package com.xuannguyen.cmtoppo.lab;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteLabLease {
    public final boolean autoResumeAfterReboot;
    public final String code;
    public final long expiresAtMs;
    public final String phoneToken;
    public final int savedAtBootCount;
    public final String sessionId;
    public final String wsPath;

    public RemoteLabLease(String str, String str2, String str3, String str4, long j, boolean z, int i) {
        str.getClass();
        str2.getClass();
        this.sessionId = str;
        this.code = str2;
        this.phoneToken = str3;
        this.wsPath = str4;
        this.expiresAtMs = j;
        this.autoResumeAfterReboot = z;
        this.savedAtBootCount = i;
    }

    public static RemoteLabLease copy$default(RemoteLabLease remoteLabLease, boolean z, int i, int i2) {
        String str = remoteLabLease.sessionId;
        String str2 = remoteLabLease.code;
        String str3 = remoteLabLease.phoneToken;
        String str4 = remoteLabLease.wsPath;
        long j = remoteLabLease.expiresAtMs;
        if ((i2 & 32) != 0) {
            z = remoteLabLease.autoResumeAfterReboot;
        }
        remoteLabLease.getClass();
        str.getClass();
        str2.getClass();
        return new RemoteLabLease(str, str2, str3, str4, j, z, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemoteLabLease)) {
            return false;
        }
        RemoteLabLease remoteLabLease = (RemoteLabLease) obj;
        return Intrinsics.areEqual(this.sessionId, remoteLabLease.sessionId) && Intrinsics.areEqual(this.code, remoteLabLease.code) && this.phoneToken.equals(remoteLabLease.phoneToken) && this.wsPath.equals(remoteLabLease.wsPath) && this.expiresAtMs == remoteLabLease.expiresAtMs && this.autoResumeAfterReboot == remoteLabLease.autoResumeAfterReboot && this.savedAtBootCount == remoteLabLease.savedAtBootCount;
    }

    public final int hashCode() {
        return Integer.hashCode(this.savedAtBootCount) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.expiresAtMs, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.sessionId.hashCode() * 31, 31, this.code), 31, this.phoneToken), 31, this.wsPath), 31), 31, this.autoResumeAfterReboot);
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("RemoteLabLease(sessionId=", this.sessionId, ", code=", this.code, ", phoneToken=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.phoneToken, ", wsPath=", this.wsPath, ", expiresAtMs=");
        sbM3m.append(this.expiresAtMs);
        sbM3m.append(", autoResumeAfterReboot=");
        sbM3m.append(this.autoResumeAfterReboot);
        sbM3m.append(", savedAtBootCount=");
        sbM3m.append(this.savedAtBootCount);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
