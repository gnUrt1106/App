package com.xuannguyen.cmtoppo.download;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class TransferResult {
    public final long bytesDownloaded;
    public final int chunksCompleted;
    public final int fsyncCount;
    public final int mirrorFailovers;
    public final ArrayList mirrorSnapshots;

    public TransferResult(long j, int i, int i2, int i3, ArrayList arrayList) {
        this.bytesDownloaded = j;
        this.fsyncCount = i;
        this.chunksCompleted = i2;
        this.mirrorFailovers = i3;
        this.mirrorSnapshots = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransferResult)) {
            return false;
        }
        TransferResult transferResult = (TransferResult) obj;
        return this.bytesDownloaded == transferResult.bytesDownloaded && this.fsyncCount == transferResult.fsyncCount && this.chunksCompleted == transferResult.chunksCompleted && this.mirrorFailovers == transferResult.mirrorFailovers && this.mirrorSnapshots.equals(transferResult.mirrorSnapshots);
    }

    public final int hashCode() {
        return this.mirrorSnapshots.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.mirrorFailovers, ObjectListKt$$ExternalSyntheticOutline0.m(this.chunksCompleted, ObjectListKt$$ExternalSyntheticOutline0.m(this.fsyncCount, Long.hashCode(this.bytesDownloaded) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "TransferResult(bytesDownloaded=" + this.bytesDownloaded + ", fsyncCount=" + this.fsyncCount + ", chunksCompleted=" + this.chunksCompleted + ", mirrorFailovers=" + this.mirrorFailovers + ", mirrorSnapshots=" + this.mirrorSnapshots + ")";
    }
}
