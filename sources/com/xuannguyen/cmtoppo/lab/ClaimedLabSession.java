package com.xuannguyen.cmtoppo.lab;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ClaimedLabSession {
    public String phoneToken;
    public String sessionId;
    public long ttlSeconds;
    public String wsPath;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClaimedLabSession)) {
            return false;
        }
        ClaimedLabSession claimedLabSession = (ClaimedLabSession) obj;
        return this.sessionId.equals(claimedLabSession.sessionId) && this.phoneToken.equals(claimedLabSession.phoneToken) && this.wsPath.equals(claimedLabSession.wsPath) && this.ttlSeconds == claimedLabSession.ttlSeconds;
    }

    public final int hashCode() {
        return Long.hashCode(this.ttlSeconds) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.sessionId.hashCode() * 31, 31, this.phoneToken), 31, this.wsPath);
    }

    public final String toString() {
        String str = this.sessionId;
        String str2 = this.phoneToken;
        String str3 = this.wsPath;
        long j = this.ttlSeconds;
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("ClaimedLabSession(sessionId=", str, ", phoneToken=", str2, ", wsPath=");
        sbM3m.append(str3);
        sbM3m.append(", ttlSeconds=");
        sbM3m.append(j);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
