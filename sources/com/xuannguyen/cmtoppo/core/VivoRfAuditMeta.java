package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoRfAuditMeta {
    public String bomVariant;
    public Integer missingDeviceNum;
    public String origEpbsehSim0;
    public String origEpbsehSim1;
    public String origEtxant;
    public String pcbSet;
    public String stockNt00Origin;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoRfAuditMeta)) {
            return false;
        }
        VivoRfAuditMeta vivoRfAuditMeta = (VivoRfAuditMeta) obj;
        return Intrinsics.areEqual(this.pcbSet, vivoRfAuditMeta.pcbSet) && Intrinsics.areEqual(this.bomVariant, vivoRfAuditMeta.bomVariant) && Intrinsics.areEqual(this.missingDeviceNum, vivoRfAuditMeta.missingDeviceNum) && Intrinsics.areEqual(this.origEtxant, vivoRfAuditMeta.origEtxant) && Intrinsics.areEqual(this.origEpbsehSim0, vivoRfAuditMeta.origEpbsehSim0) && Intrinsics.areEqual(this.origEpbsehSim1, vivoRfAuditMeta.origEpbsehSim1) && Intrinsics.areEqual(this.stockNt00Origin, vivoRfAuditMeta.stockNt00Origin);
    }

    public final int hashCode() {
        String str = this.pcbSet;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bomVariant;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.missingDeviceNum;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.origEtxant;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.origEpbsehSim0;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.origEpbsehSim1;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.stockNt00Origin;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final JSONObject toJsonOrNull() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.pcbSet;
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                jSONObject.put("pcbSet", StringsKt.take(32, str));
            }
        }
        String str2 = this.bomVariant;
        if (str2 != null) {
            if (StringsKt.isBlank(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                jSONObject.put("bomVariant", StringsKt.take(48, str2));
            }
        }
        Integer num = this.missingDeviceNum;
        if (num != null) {
            int iIntValue = num.intValue();
            if (-1 > iIntValue || iIntValue >= 129) {
                num = null;
            }
            if (num != null) {
                jSONObject.put("missingDeviceNum", num.intValue());
            }
        }
        String str3 = this.origEtxant;
        if (str3 != null) {
            if (StringsKt.isBlank(str3)) {
                str3 = null;
            }
            if (str3 != null) {
                jSONObject.put("origEtxant", StringsKt.take(128, str3));
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        String str4 = this.origEpbsehSim0;
        if (str4 != null) {
            if (StringsKt.isBlank(str4)) {
                str4 = null;
            }
            if (str4 != null) {
                jSONObject2.put("sim0", StringsKt.take(512, str4));
            }
        }
        String str5 = this.origEpbsehSim1;
        if (str5 != null) {
            if (StringsKt.isBlank(str5)) {
                str5 = null;
            }
            if (str5 != null) {
                jSONObject2.put("sim1", StringsKt.take(512, str5));
            }
        }
        if (jSONObject2.length() > 0) {
            jSONObject.put("origEpbsehMasks", jSONObject2);
        }
        String str6 = this.stockNt00Origin;
        if (str6 != null) {
            if (StringsKt.isBlank(str6) || !ErrorCode$EnumUnboxingLocalUtility.m726m("^[0-9a-fA-F:;]+$", str6)) {
                str6 = null;
            }
            if (str6 != null) {
                jSONObject.put("stockNt00Origin", StringsKt.take(2048, str6));
            }
        }
        if (jSONObject.length() > 0) {
            return jSONObject;
        }
        return null;
    }

    public final String toString() {
        String str = this.pcbSet;
        String str2 = this.bomVariant;
        Integer num = this.missingDeviceNum;
        String str3 = this.origEtxant;
        String str4 = this.origEpbsehSim0;
        String str5 = this.origEpbsehSim1;
        String str6 = this.stockNt00Origin;
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("VivoRfAuditMeta(pcbSet=", str, ", bomVariant=", str2, ", missingDeviceNum=");
        sbM3m.append(num);
        sbM3m.append(", origEtxant=");
        sbM3m.append(str3);
        sbM3m.append(", origEpbsehSim0=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str4, ", origEpbsehSim1=", str5, ", stockNt00Origin=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str6, ")");
    }
}
