package com.xuannguyen.cmtoppo.core;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UeTargetCard {
    public final String key;
    public final List markets;

    public UeTargetCard(String str, List list) {
        str.getClass();
        this.key = str;
        this.markets = list;
    }

    public static UeTargetCard copy$default(UeTargetCard ueTargetCard, ArrayList arrayList) {
        String str = ueTargetCard.key;
        str.getClass();
        return new UeTargetCard(str, arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UeTargetCard)) {
            return false;
        }
        UeTargetCard ueTargetCard = (UeTargetCard) obj;
        return Intrinsics.areEqual(this.key, ueTargetCard.key) && this.markets.equals(ueTargetCard.markets);
    }

    public final UeReleaseGroup getDefaultGroup() {
        return (UeReleaseGroup) CollectionsKt.first(this.markets);
    }

    public final int hashCode() {
        return this.markets.hashCode() + (this.key.hashCode() * 31);
    }

    public final String toString() {
        return "UeTargetCard(key=" + this.key + ", markets=" + this.markets + ")";
    }
}
