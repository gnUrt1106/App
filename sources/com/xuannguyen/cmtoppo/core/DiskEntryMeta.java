package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class DiskEntryMeta {
    public EntryKind kind;
    public long mtimeMs;
    public long size;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiskEntryMeta)) {
            return false;
        }
        DiskEntryMeta diskEntryMeta = (DiskEntryMeta) obj;
        return this.kind == diskEntryMeta.kind && this.size == diskEntryMeta.size && this.mtimeMs == diskEntryMeta.mtimeMs;
    }

    public final int hashCode() {
        return Long.hashCode(this.mtimeMs) + ObjectListKt$$ExternalSyntheticOutline0.m(this.size, this.kind.hashCode() * 31, 31);
    }

    public final String toString() {
        return "DiskEntryMeta(kind=" + this.kind + ", size=" + this.size + ", mtimeMs=" + this.mtimeMs + ")";
    }
}
