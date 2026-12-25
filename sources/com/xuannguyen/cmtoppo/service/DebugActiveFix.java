package com.xuannguyen.cmtoppo.service;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class DebugActiveFix {
    public AppUpdate apkRelease;
    public String helperSha256;
    public String publishedAt;
    public String summaryVi;
    public String tier;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DebugActiveFix)) {
            return false;
        }
        DebugActiveFix debugActiveFix = (DebugActiveFix) obj;
        return this.tier.equals(debugActiveFix.tier) && this.summaryVi.equals(debugActiveFix.summaryVi) && Intrinsics.areEqual(this.helperSha256, debugActiveFix.helperSha256) && Intrinsics.areEqual(this.apkRelease, debugActiveFix.apkRelease) && this.publishedAt.equals(debugActiveFix.publishedAt);
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(this.tier.hashCode() * 31, 31, this.summaryVi);
        String str = this.helperSha256;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        AppUpdate appUpdate = this.apkRelease;
        return this.publishedAt.hashCode() + ((iHashCode + (appUpdate != null ? appUpdate.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.tier;
        String str2 = this.summaryVi;
        String str3 = this.helperSha256;
        AppUpdate appUpdate = this.apkRelease;
        String str4 = this.publishedAt;
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("DebugActiveFix(tier=", str, ", summaryVi=", str2, ", helperSha256=");
        sbM3m.append(str3);
        sbM3m.append(", apkRelease=");
        sbM3m.append(appUpdate);
        sbM3m.append(", publishedAt=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str4, ")");
    }
}
