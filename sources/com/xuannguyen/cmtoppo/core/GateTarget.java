package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class GateTarget {
    public int androidMajor;
    public boolean downgrade;
    public long maxTimestamp;
    public LinkedHashMap partitionTimestamps;
    public String securityPatch;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GateTarget)) {
            return false;
        }
        GateTarget gateTarget = (GateTarget) obj;
        return this.securityPatch.equals(gateTarget.securityPatch) && this.maxTimestamp == gateTarget.maxTimestamp && this.partitionTimestamps.equals(gateTarget.partitionTimestamps) && this.androidMajor == gateTarget.androidMajor && this.downgrade == gateTarget.downgrade;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.downgrade) + ObjectListKt$$ExternalSyntheticOutline0.m(this.androidMajor, (this.partitionTimestamps.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.maxTimestamp, this.securityPatch.hashCode() * 31, 31)) * 31, 31);
    }

    public final String toString() {
        return "GateTarget(securityPatch=" + this.securityPatch + ", maxTimestamp=" + this.maxTimestamp + ", partitionTimestamps=" + this.partitionTimestamps + ", androidMajor=" + this.androidMajor + ", downgrade=" + this.downgrade + ")";
    }
}
