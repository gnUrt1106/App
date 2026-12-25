package com.xuannguyen.cmtoppo.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RfOptimizationBadges {
    public String bomVariant;
    public boolean n41FallbackApplied;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RfOptimizationBadges)) {
            return false;
        }
        RfOptimizationBadges rfOptimizationBadges = (RfOptimizationBadges) obj;
        return Intrinsics.areEqual(this.bomVariant, rfOptimizationBadges.bomVariant) && this.n41FallbackApplied == rfOptimizationBadges.n41FallbackApplied;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.n41FallbackApplied) + (this.bomVariant.hashCode() * 31);
    }

    public final String toString() {
        return "RfOptimizationBadges(bomVariant=" + this.bomVariant + ", n41FallbackApplied=" + this.n41FallbackApplied + ")";
    }
}
