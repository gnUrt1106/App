package com.xuannguyen.cmtoppo.download;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class StageResult {
    public long bytesVerified;
    public boolean partPurged;
    public String sha256;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StageResult)) {
            return false;
        }
        StageResult stageResult = (StageResult) obj;
        return this.sha256.equals(stageResult.sha256) && this.bytesVerified == stageResult.bytesVerified && this.partPurged == stageResult.partPurged;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.partPurged) + ObjectListKt$$ExternalSyntheticOutline0.m(this.bytesVerified, this.sha256.hashCode() * 31, 31);
    }

    public final String toString() {
        return "StageResult(sha256=" + this.sha256 + ", bytesVerified=" + this.bytesVerified + ", partPurged=" + this.partPurged + ")";
    }
}
