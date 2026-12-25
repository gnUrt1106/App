package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class SessionReceipt {
    public final String hash;
    public final List images;
    public final Map postbootHashes;
    public final String sourceFingerprint;
    public final String sourceVersion;
    public final boolean wipeData;

    public SessionReceipt(String str, boolean z, String str2, List list, String str3, Map map) {
        str3.getClass();
        this.hash = str;
        this.wipeData = z;
        this.sourceVersion = str2;
        this.images = list;
        this.sourceFingerprint = str3;
        this.postbootHashes = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionReceipt)) {
            return false;
        }
        SessionReceipt sessionReceipt = (SessionReceipt) obj;
        return Intrinsics.areEqual(this.hash, sessionReceipt.hash) && this.wipeData == sessionReceipt.wipeData && Intrinsics.areEqual(this.sourceVersion, sessionReceipt.sourceVersion) && Intrinsics.areEqual(this.images, sessionReceipt.images) && Intrinsics.areEqual(this.sourceFingerprint, sessionReceipt.sourceFingerprint) && Intrinsics.areEqual(this.postbootHashes, sessionReceipt.postbootHashes);
    }

    public final int hashCode() {
        return this.postbootHashes.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.images, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.hash.hashCode() * 31, 31, this.wipeData), 31, this.sourceVersion), 31), 31, this.sourceFingerprint);
    }

    public final String toString() {
        return "SessionReceipt(hash=" + this.hash + ", wipeData=" + this.wipeData + ", sourceVersion=" + this.sourceVersion + ", images=" + this.images + ", sourceFingerprint=" + this.sourceFingerprint + ", postbootHashes=" + this.postbootHashes + ")";
    }

    public /* synthetic */ SessionReceipt(String str, boolean z, String str2, List list, String str3) {
        this(str, z, str2, list, str3, EmptyMap.INSTANCE);
    }
}
