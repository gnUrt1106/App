package com.xuannguyen.cmtoppo.service;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class OffersCatalogFetch {
    public final String etag;
    public final boolean notModified;
    public final List offers;

    public OffersCatalogFetch(ArrayList arrayList, String str, boolean z) {
        this.offers = arrayList;
        this.etag = str;
        this.notModified = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OffersCatalogFetch)) {
            return false;
        }
        OffersCatalogFetch offersCatalogFetch = (OffersCatalogFetch) obj;
        return Intrinsics.areEqual(this.offers, offersCatalogFetch.offers) && Intrinsics.areEqual(this.etag, offersCatalogFetch.etag) && this.notModified == offersCatalogFetch.notModified;
    }

    public final int hashCode() {
        List list = this.offers;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.etag;
        return Boolean.hashCode(this.notModified) + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OffersCatalogFetch(offers=");
        sb.append(this.offers);
        sb.append(", etag=");
        sb.append(this.etag);
        sb.append(", notModified=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.notModified, ")");
    }
}
