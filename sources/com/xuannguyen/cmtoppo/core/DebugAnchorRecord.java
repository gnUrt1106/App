package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.service.DebugSessionHandle;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class DebugAnchorRecord {
    public long createdAtMs;
    public DebugSessionHandle handle;
    public String installationHash;
    public String previousJobId;
    public long romBytes;
    public String romSha256;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DebugAnchorRecord)) {
            return false;
        }
        DebugAnchorRecord debugAnchorRecord = (DebugAnchorRecord) obj;
        return this.handle.equals(debugAnchorRecord.handle) && this.installationHash.equals(debugAnchorRecord.installationHash) && this.previousJobId.equals(debugAnchorRecord.previousJobId) && this.romSha256.equals(debugAnchorRecord.romSha256) && this.romBytes == debugAnchorRecord.romBytes && this.createdAtMs == debugAnchorRecord.createdAtMs;
    }

    public final int hashCode() {
        return Long.hashCode(this.createdAtMs) + ObjectListKt$$ExternalSyntheticOutline0.m(this.romBytes, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.handle.hashCode() * 31, 31, this.installationHash), 31, this.previousJobId), 31, this.romSha256), 31);
    }

    public final String toString() {
        DebugSessionHandle debugSessionHandle = this.handle;
        String str = this.installationHash;
        String str2 = this.previousJobId;
        String str3 = this.romSha256;
        long j = this.romBytes;
        long j2 = this.createdAtMs;
        StringBuilder sb = new StringBuilder("DebugAnchorRecord(handle=");
        sb.append(debugSessionHandle);
        sb.append(", installationHash=");
        sb.append(str);
        sb.append(", previousJobId=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, str2, ", romSha256=", str3, ", romBytes=");
        sb.append(j);
        sb.append(", createdAtMs=");
        sb.append(j2);
        sb.append(")");
        return sb.toString();
    }
}
