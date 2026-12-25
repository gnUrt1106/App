package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RegularFileStat {
    public final long nlink;
    public final long size;
    public final int uid;

    public RegularFileStat(int i, long j, long j2) {
        this.uid = i;
        this.nlink = j;
        this.size = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegularFileStat)) {
            return false;
        }
        RegularFileStat regularFileStat = (RegularFileStat) obj;
        return this.uid == regularFileStat.uid && this.nlink == regularFileStat.nlink && this.size == regularFileStat.size;
    }

    public final int hashCode() {
        return Long.hashCode(this.size) + ObjectListKt$$ExternalSyntheticOutline0.m(this.nlink, Integer.hashCode(this.uid) * 31, 31);
    }

    public final String toString() {
        return "RegularFileStat(uid=" + this.uid + ", nlink=" + this.nlink + ", size=" + this.size + ")";
    }
}
