package com.xuannguyen.cmtoppo.service;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class DebugProgressEntry {
    public long atEpochMs;
    public String detail;
    public String messageVi;
    public String stage;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DebugProgressEntry)) {
            return false;
        }
        DebugProgressEntry debugProgressEntry = (DebugProgressEntry) obj;
        return this.atEpochMs == debugProgressEntry.atEpochMs && Intrinsics.areEqual(this.stage, debugProgressEntry.stage) && Intrinsics.areEqual(this.messageVi, debugProgressEntry.messageVi) && Intrinsics.areEqual(this.detail, debugProgressEntry.detail);
    }

    public final int hashCode() {
        return this.detail.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(Long.hashCode(this.atEpochMs) * 31, 31, this.stage), 31, this.messageVi);
    }

    public final String toString() {
        long j = this.atEpochMs;
        String str = this.stage;
        String str2 = this.messageVi;
        String str3 = this.detail;
        StringBuilder sb = new StringBuilder("DebugProgressEntry(atEpochMs=");
        sb.append(j);
        sb.append(", stage=");
        sb.append(str);
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, ", messageVi=", str2, ", detail=", str3);
        sb.append(")");
        return sb.toString();
    }
}
