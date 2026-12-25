package com.xuannguyen.cmtoppo.service;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class DebugTimelineItem {
    public long atEpochMs;
    public String id;
    public String kind;
    public String stage;
    public String text;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DebugTimelineItem)) {
            return false;
        }
        DebugTimelineItem debugTimelineItem = (DebugTimelineItem) obj;
        return Intrinsics.areEqual(this.id, debugTimelineItem.id) && this.atEpochMs == debugTimelineItem.atEpochMs && Intrinsics.areEqual(this.kind, debugTimelineItem.kind) && Intrinsics.areEqual(this.stage, debugTimelineItem.stage) && Intrinsics.areEqual(this.text, debugTimelineItem.text);
    }

    public final int hashCode() {
        return this.text.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.atEpochMs, this.id.hashCode() * 31, 31), 31, this.kind), 31, this.stage);
    }

    public final String toString() {
        String str = this.id;
        long j = this.atEpochMs;
        String str2 = this.kind;
        String str3 = this.stage;
        String str4 = this.text;
        StringBuilder sb = new StringBuilder("DebugTimelineItem(id=");
        sb.append(str);
        sb.append(", atEpochMs=");
        sb.append(j);
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, ", kind=", str2, ", stage=", str3);
        sb.append(", text=");
        sb.append(str4);
        sb.append(")");
        return sb.toString();
    }
}
