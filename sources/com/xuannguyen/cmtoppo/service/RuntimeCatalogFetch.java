package com.xuannguyen.cmtoppo.service;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RuntimeCatalogFetch {
    public final String body;
    public final String etag;
    public final boolean notModified;

    public RuntimeCatalogFetch(String str, String str2, boolean z) {
        this.body = str;
        this.etag = str2;
        this.notModified = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RuntimeCatalogFetch)) {
            return false;
        }
        RuntimeCatalogFetch runtimeCatalogFetch = (RuntimeCatalogFetch) obj;
        return Intrinsics.areEqual(this.body, runtimeCatalogFetch.body) && Intrinsics.areEqual(this.etag, runtimeCatalogFetch.etag) && this.notModified == runtimeCatalogFetch.notModified;
    }

    public final int hashCode() {
        String str = this.body;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.etag;
        return Boolean.hashCode(this.notModified) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m3m("RuntimeCatalogFetch(body=", this.body, ", etag=", this.etag, ", notModified="), this.notModified, ")");
    }
}
