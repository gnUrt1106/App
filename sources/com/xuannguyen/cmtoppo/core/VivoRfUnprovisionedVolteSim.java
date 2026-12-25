package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoRfUnprovisionedVolteSim {
    public final String carrier;
    public final String plmn;
    public final int slot;
    public final String smsBody;
    public final String smsNumber;

    public VivoRfUnprovisionedVolteSim(int i, String str, String str2, String str3, String str4) {
        ErrorCode$EnumUnboxingLocalUtility.m(str, str3, str4);
        this.slot = i;
        this.plmn = str;
        this.carrier = str2;
        this.smsNumber = str3;
        this.smsBody = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoRfUnprovisionedVolteSim)) {
            return false;
        }
        VivoRfUnprovisionedVolteSim vivoRfUnprovisionedVolteSim = (VivoRfUnprovisionedVolteSim) obj;
        return this.slot == vivoRfUnprovisionedVolteSim.slot && Intrinsics.areEqual(this.plmn, vivoRfUnprovisionedVolteSim.plmn) && this.carrier.equals(vivoRfUnprovisionedVolteSim.carrier) && Intrinsics.areEqual(this.smsNumber, vivoRfUnprovisionedVolteSim.smsNumber) && Intrinsics.areEqual(this.smsBody, vivoRfUnprovisionedVolteSim.smsBody);
    }

    public final int hashCode() {
        return this.smsBody.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(Integer.hashCode(this.slot) * 31, 31, this.plmn), 31, this.carrier), 31, this.smsNumber);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VivoRfUnprovisionedVolteSim(slot=");
        sb.append(this.slot);
        sb.append(", plmn=");
        sb.append(this.plmn);
        sb.append(", carrier=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.carrier, ", smsNumber=", this.smsNumber, ", smsBody=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.smsBody, ")");
    }
}
