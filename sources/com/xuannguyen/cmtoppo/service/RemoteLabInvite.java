package com.xuannguyen.cmtoppo.service;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteLabInvite {
    public boolean claimed;
    public String code;
    public boolean connected;
    public long expiresAtMs;
    public long requestedAtMs;
    public String sessionId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemoteLabInvite)) {
            return false;
        }
        RemoteLabInvite remoteLabInvite = (RemoteLabInvite) obj;
        return this.sessionId.equals(remoteLabInvite.sessionId) && this.code.equals(remoteLabInvite.code) && this.expiresAtMs == remoteLabInvite.expiresAtMs && this.requestedAtMs == remoteLabInvite.requestedAtMs && this.claimed == remoteLabInvite.claimed && this.connected == remoteLabInvite.connected;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.connected) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.requestedAtMs, ObjectListKt$$ExternalSyntheticOutline0.m(this.expiresAtMs, ObjectListKt$$ExternalSyntheticOutline0.m(this.sessionId.hashCode() * 31, 31, this.code), 31), 31), 31, this.claimed);
    }

    public final String toString() {
        String str = this.sessionId;
        String str2 = this.code;
        long j = this.expiresAtMs;
        long j2 = this.requestedAtMs;
        boolean z = this.claimed;
        boolean z2 = this.connected;
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("RemoteLabInvite(sessionId=", str, ", code=", str2, ", expiresAtMs=");
        sbM3m.append(j);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", requestedAtMs=", j2, ", claimed=");
        sbM3m.append(z);
        sbM3m.append(", connected=");
        sbM3m.append(z2);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
