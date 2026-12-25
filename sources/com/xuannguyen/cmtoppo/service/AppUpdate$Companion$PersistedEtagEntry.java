package com.xuannguyen.cmtoppo.service;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class AppUpdate$Companion$PersistedEtagEntry {
    public String etag;
    public AppUpdate release;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppUpdate$Companion$PersistedEtagEntry)) {
            return false;
        }
        AppUpdate$Companion$PersistedEtagEntry appUpdate$Companion$PersistedEtagEntry = (AppUpdate$Companion$PersistedEtagEntry) obj;
        return Intrinsics.areEqual(this.etag, appUpdate$Companion$PersistedEtagEntry.etag) && Intrinsics.areEqual(this.release, appUpdate$Companion$PersistedEtagEntry.release);
    }

    public final int hashCode() {
        int iHashCode = this.etag.hashCode() * 31;
        AppUpdate appUpdate = this.release;
        return iHashCode + (appUpdate == null ? 0 : appUpdate.hashCode());
    }

    public final String toString() {
        return "PersistedEtagEntry(etag=" + this.etag + ", release=" + this.release + ")";
    }
}
