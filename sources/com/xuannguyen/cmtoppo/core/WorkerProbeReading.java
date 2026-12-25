package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class WorkerProbeReading {
    public final String bootStamp;
    public final String rawStatusJson;

    public WorkerProbeReading(String str, String str2) {
        str.getClass();
        this.rawStatusJson = str;
        this.bootStamp = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WorkerProbeReading)) {
            return false;
        }
        WorkerProbeReading workerProbeReading = (WorkerProbeReading) obj;
        return Intrinsics.areEqual(this.rawStatusJson, workerProbeReading.rawStatusJson) && Intrinsics.areEqual(this.bootStamp, workerProbeReading.bootStamp);
    }

    public final int hashCode() {
        int iHashCode = this.rawStatusJson.hashCode() * 31;
        String str = this.bootStamp;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return ObjectListKt$$ExternalSyntheticOutline0.m("WorkerProbeReading(rawStatusJson=", this.rawStatusJson, ", bootStamp=", this.bootStamp, ")");
    }
}
