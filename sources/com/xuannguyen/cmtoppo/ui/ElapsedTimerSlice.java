package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ElapsedTimerSlice {
    public long bootWaitSeconds;
    public boolean busy;
    public long flashElapsed;
    public boolean hasDownloadState;
    public long prepDone;
    public long prepStartedAt;
    public long prepTotal;
    public boolean rootBusy;
    public long rootSeconds;
    public boolean running;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ElapsedTimerSlice)) {
            return false;
        }
        ElapsedTimerSlice elapsedTimerSlice = (ElapsedTimerSlice) obj;
        return this.bootWaitSeconds == elapsedTimerSlice.bootWaitSeconds && this.flashElapsed == elapsedTimerSlice.flashElapsed && this.rootSeconds == elapsedTimerSlice.rootSeconds && this.busy == elapsedTimerSlice.busy && this.rootBusy == elapsedTimerSlice.rootBusy && this.running == elapsedTimerSlice.running && this.prepDone == elapsedTimerSlice.prepDone && this.prepTotal == elapsedTimerSlice.prepTotal && this.prepStartedAt == elapsedTimerSlice.prepStartedAt && this.hasDownloadState == elapsedTimerSlice.hasDownloadState;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.hasDownloadState) + ObjectListKt$$ExternalSyntheticOutline0.m(this.prepStartedAt, ObjectListKt$$ExternalSyntheticOutline0.m(this.prepTotal, ObjectListKt$$ExternalSyntheticOutline0.m(this.prepDone, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.rootSeconds, ObjectListKt$$ExternalSyntheticOutline0.m(this.flashElapsed, Long.hashCode(this.bootWaitSeconds) * 31, 31), 31), 31, this.busy), 31, this.rootBusy), 31, this.running), 31), 31), 31);
    }

    public final String toString() {
        long j = this.bootWaitSeconds;
        long j2 = this.flashElapsed;
        long j3 = this.rootSeconds;
        boolean z = this.busy;
        boolean z2 = this.rootBusy;
        boolean z3 = this.running;
        long j4 = this.prepDone;
        long j5 = this.prepTotal;
        long j6 = this.prepStartedAt;
        boolean z4 = this.hasDownloadState;
        StringBuilder sb = new StringBuilder("ElapsedTimerSlice(bootWaitSeconds=");
        sb.append(j);
        sb.append(", flashElapsed=");
        sb.append(j2);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", rootSeconds=", j3, ", busy=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, z, ", rootBusy=", z2, ", running=");
        sb.append(z3);
        sb.append(", prepDone=");
        sb.append(j4);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", prepTotal=", j5, ", prepStartedAt=");
        sb.append(j6);
        sb.append(", hasDownloadState=");
        sb.append(z4);
        sb.append(")");
        return sb.toString();
    }
}
