package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.BuildConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UeCatalog$Store$CachedEnvelope {
    public final UeCatalog.Accepted accepted;
    public final String keySha256;
    public final long length;
    public final long mtime;
    public final String sha256;

    public UeCatalog$Store$CachedEnvelope(long j, long j2, String str, String str2, UeCatalog.Accepted accepted) {
        accepted.getClass();
        this.mtime = j;
        this.length = j2;
        this.sha256 = str;
        this.keySha256 = str2;
        this.accepted = accepted;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UeCatalog$Store$CachedEnvelope)) {
            return false;
        }
        UeCatalog$Store$CachedEnvelope ueCatalog$Store$CachedEnvelope = (UeCatalog$Store$CachedEnvelope) obj;
        return this.mtime == ueCatalog$Store$CachedEnvelope.mtime && this.length == ueCatalog$Store$CachedEnvelope.length && this.sha256.equals(ueCatalog$Store$CachedEnvelope.sha256) && this.keySha256.equals(ueCatalog$Store$CachedEnvelope.keySha256) && Intrinsics.areEqual(this.accepted, ueCatalog$Store$CachedEnvelope.accepted);
    }

    public final int hashCode() {
        return this.accepted.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(BuildConfig.VERSION_CODE, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.length, Long.hashCode(this.mtime) * 31, 31), 31, this.sha256), 31, this.keySha256), 31);
    }

    public final String toString() {
        return "CachedEnvelope(mtime=" + this.mtime + ", length=" + this.length + ", sha256=" + this.sha256 + ", keySha256=" + this.keySha256 + ", appVersion=709, accepted=" + this.accepted + ")";
    }
}
