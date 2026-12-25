package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoRfVerifySummary {
    public final boolean all6GatesPass;
    public final int dlKbps;
    public final boolean imsClean;
    public final int postLossPct;
    public final int postRsrp;
    public final int preLossPct;
    public final int preRsrp;
    public final int ulKbps;

    public /* synthetic */ VivoRfVerifySummary(boolean z, int i, int i2, int i3, int i4, int i5) {
        this((i5 & 1) != 0 ? true : z, (i5 & 2) != 0 ? -1 : i, (i5 & 4) != 0 ? -1 : i2, (i5 & 8) != 0 ? -999 : i3, (i5 & 16) != 0 ? -999 : i4, -1, -1, true);
    }

    public static VivoRfVerifySummary copy$default(VivoRfVerifySummary vivoRfVerifySummary, int i, int i2, int i3, int i4, int i5) {
        boolean z = vivoRfVerifySummary.all6GatesPass;
        int i6 = vivoRfVerifySummary.preLossPct;
        if ((i5 & 4) != 0) {
            i = vivoRfVerifySummary.postLossPct;
        }
        int i7 = i;
        int i8 = vivoRfVerifySummary.preRsrp;
        if ((i5 & 16) != 0) {
            i2 = vivoRfVerifySummary.postRsrp;
        }
        boolean z2 = vivoRfVerifySummary.imsClean;
        vivoRfVerifySummary.getClass();
        return new VivoRfVerifySummary(z, i6, i7, i8, i2, i3, i4, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoRfVerifySummary)) {
            return false;
        }
        VivoRfVerifySummary vivoRfVerifySummary = (VivoRfVerifySummary) obj;
        return this.all6GatesPass == vivoRfVerifySummary.all6GatesPass && this.preLossPct == vivoRfVerifySummary.preLossPct && this.postLossPct == vivoRfVerifySummary.postLossPct && this.preRsrp == vivoRfVerifySummary.preRsrp && this.postRsrp == vivoRfVerifySummary.postRsrp && this.dlKbps == vivoRfVerifySummary.dlKbps && this.ulKbps == vivoRfVerifySummary.ulKbps && this.imsClean == vivoRfVerifySummary.imsClean;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.imsClean) + ObjectListKt$$ExternalSyntheticOutline0.m(this.ulKbps, ObjectListKt$$ExternalSyntheticOutline0.m(this.dlKbps, ObjectListKt$$ExternalSyntheticOutline0.m(this.postRsrp, ObjectListKt$$ExternalSyntheticOutline0.m(this.preRsrp, ObjectListKt$$ExternalSyntheticOutline0.m(this.postLossPct, ObjectListKt$$ExternalSyntheticOutline0.m(this.preLossPct, Boolean.hashCode(this.all6GatesPass) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VivoRfVerifySummary(all6GatesPass=");
        sb.append(this.all6GatesPass);
        sb.append(", preLossPct=");
        sb.append(this.preLossPct);
        sb.append(", postLossPct=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.postLossPct, ", preRsrp=", this.preRsrp, ", postRsrp=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.postRsrp, ", dlKbps=", this.dlKbps, ", ulKbps=");
        sb.append(this.ulKbps);
        sb.append(", imsClean=");
        sb.append(this.imsClean);
        sb.append(")");
        return sb.toString();
    }

    public VivoRfVerifySummary(boolean z, int i, int i2, int i3, int i4, int i5, int i6, boolean z2) {
        this.all6GatesPass = z;
        this.preLossPct = i;
        this.postLossPct = i2;
        this.preRsrp = i3;
        this.postRsrp = i4;
        this.dlKbps = i5;
        this.ulKbps = i6;
        this.imsClean = z2;
    }
}
