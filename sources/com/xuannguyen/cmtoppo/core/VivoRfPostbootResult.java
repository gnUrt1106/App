package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoRfPostbootResult {
    public static final SimUpgrade Companion = new SimUpgrade();
    public final List activeLteBands;
    public final List activeNrBands;
    public final String ciregSim1;
    public final String ciregSim2;
    public final String dataRegState;
    public final String deviceId;
    public final List disabledBandHits;
    public final int dsrsStallCount;
    public final int e5goptSim1;
    public final int e5goptSim2;
    public final String eratSim1;
    public final String eratSim2;
    public final String imsIface;
    public final Boolean imsRegistered;
    public final boolean imsValidated;
    public final String inetIface;
    public final int inetLossPct;
    public final boolean inetValidated;
    public final int maxFbrx;
    public final String mmfailE;
    public final String n1Dis;
    public final int rsrp;
    public final int rxC0Rsrp;
    public final int rxC1Rsrp;
    public final String simOperatorNumeric;
    public final int sinr10;
    public final int targetPwr;
    public final boolean vietnamobileDetected;
    public final String voiceRegState;
    public final Boolean vopsSupported;
    public final boolean wifiUp;

    public VivoRfPostbootResult(String str, String str2, String str3, String str4, List list, List list2, List list3, Boolean bool, Boolean bool2, boolean z, boolean z2, String str5, boolean z3, int i, String str6, boolean z4, int i2, int i3, int i4, int i5, int i6, int i7, int i8, String str7, String str8, String str9, String str10, int i9, int i10, String str11, String str12) {
        str2.getClass();
        str3.getClass();
        str4.getClass();
        list3.getClass();
        str5.getClass();
        ErrorCode$EnumUnboxingLocalUtility.m(str6, str11, str12);
        this.deviceId = str;
        this.simOperatorNumeric = str2;
        this.voiceRegState = str3;
        this.dataRegState = str4;
        this.activeLteBands = list;
        this.activeNrBands = list2;
        this.disabledBandHits = list3;
        this.imsRegistered = bool;
        this.vopsSupported = bool2;
        this.vietnamobileDetected = z;
        this.wifiUp = z2;
        this.inetIface = str5;
        this.inetValidated = z3;
        this.inetLossPct = i;
        this.imsIface = str6;
        this.imsValidated = z4;
        this.dsrsStallCount = i2;
        this.rsrp = i3;
        this.rxC0Rsrp = i4;
        this.rxC1Rsrp = i5;
        this.sinr10 = i6;
        this.targetPwr = i7;
        this.maxFbrx = i8;
        this.n1Dis = str7;
        this.mmfailE = str8;
        this.eratSim1 = str9;
        this.eratSim2 = str10;
        this.e5goptSim1 = i9;
        this.e5goptSim2 = i10;
        this.ciregSim1 = str11;
        this.ciregSim2 = str12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoRfPostbootResult)) {
            return false;
        }
        VivoRfPostbootResult vivoRfPostbootResult = (VivoRfPostbootResult) obj;
        return this.deviceId.equals(vivoRfPostbootResult.deviceId) && Intrinsics.areEqual(this.simOperatorNumeric, vivoRfPostbootResult.simOperatorNumeric) && Intrinsics.areEqual(this.voiceRegState, vivoRfPostbootResult.voiceRegState) && Intrinsics.areEqual(this.dataRegState, vivoRfPostbootResult.dataRegState) && this.activeLteBands.equals(vivoRfPostbootResult.activeLteBands) && this.activeNrBands.equals(vivoRfPostbootResult.activeNrBands) && this.disabledBandHits.equals(vivoRfPostbootResult.disabledBandHits) && Intrinsics.areEqual(this.imsRegistered, vivoRfPostbootResult.imsRegistered) && Intrinsics.areEqual(this.vopsSupported, vivoRfPostbootResult.vopsSupported) && this.vietnamobileDetected == vivoRfPostbootResult.vietnamobileDetected && this.wifiUp == vivoRfPostbootResult.wifiUp && Intrinsics.areEqual(this.inetIface, vivoRfPostbootResult.inetIface) && this.inetValidated == vivoRfPostbootResult.inetValidated && this.inetLossPct == vivoRfPostbootResult.inetLossPct && Intrinsics.areEqual(this.imsIface, vivoRfPostbootResult.imsIface) && this.imsValidated == vivoRfPostbootResult.imsValidated && this.dsrsStallCount == vivoRfPostbootResult.dsrsStallCount && this.rsrp == vivoRfPostbootResult.rsrp && this.rxC0Rsrp == vivoRfPostbootResult.rxC0Rsrp && this.rxC1Rsrp == vivoRfPostbootResult.rxC1Rsrp && this.sinr10 == vivoRfPostbootResult.sinr10 && this.targetPwr == vivoRfPostbootResult.targetPwr && this.maxFbrx == vivoRfPostbootResult.maxFbrx && this.n1Dis.equals(vivoRfPostbootResult.n1Dis) && this.mmfailE.equals(vivoRfPostbootResult.mmfailE) && this.eratSim1.equals(vivoRfPostbootResult.eratSim1) && this.eratSim2.equals(vivoRfPostbootResult.eratSim2) && this.e5goptSim1 == vivoRfPostbootResult.e5goptSim1 && this.e5goptSim2 == vivoRfPostbootResult.e5goptSim2 && Intrinsics.areEqual(this.ciregSim1, vivoRfPostbootResult.ciregSim1) && Intrinsics.areEqual(this.ciregSim2, vivoRfPostbootResult.ciregSim2);
    }

    public final boolean getHealthy() {
        return (StringsKt.contains(this.voiceRegState, "IN_SERVICE", true) || StringsKt.contains(this.dataRegState, "IN_SERVICE", true)) && this.disabledBandHits.isEmpty();
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(this.disabledBandHits, ObjectListKt$$ExternalSyntheticOutline0.m(this.activeNrBands, ObjectListKt$$ExternalSyntheticOutline0.m(this.activeLteBands, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.deviceId.hashCode() * 31, 31, this.simOperatorNumeric), 31, this.voiceRegState), 31, this.dataRegState), 31), 31), 31);
        Boolean bool = this.imsRegistered;
        int iHashCode = (iM + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.vopsSupported;
        return this.ciregSim2.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.e5goptSim2, ObjectListKt$$ExternalSyntheticOutline0.m(this.e5goptSim1, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.maxFbrx, ObjectListKt$$ExternalSyntheticOutline0.m(this.targetPwr, ObjectListKt$$ExternalSyntheticOutline0.m(this.sinr10, ObjectListKt$$ExternalSyntheticOutline0.m(this.rxC1Rsrp, ObjectListKt$$ExternalSyntheticOutline0.m(this.rxC0Rsrp, ObjectListKt$$ExternalSyntheticOutline0.m(this.rsrp, ObjectListKt$$ExternalSyntheticOutline0.m(this.dsrsStallCount, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.inetLossPct, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode + (bool2 != null ? bool2.hashCode() : 0)) * 31, 31, this.vietnamobileDetected), 31, this.wifiUp), 31, this.inetIface), 31, this.inetValidated), 31), 31, this.imsIface), 31, this.imsValidated), 31), 31), 31), 31), 31), 31), 31), 31, this.n1Dis), 31, this.mmfailE), 31, this.eratSim1), 31, this.eratSim2), 31), 31), 31, this.ciregSim1);
    }

    public final String toJson() throws JSONException {
        JSONObject jSONObjectPut = ErrorCode$EnumUnboxingLocalUtility.m(1, "schema").put("deviceId", this.deviceId).put("simOperatorNumeric", this.simOperatorNumeric).put("voiceRegState", this.voiceRegState).put("dataRegState", this.dataRegState).put("activeLteBands", new JSONArray((Collection) this.activeLteBands)).put("activeNrBands", new JSONArray((Collection) this.activeNrBands)).put("disabledBandHits", new JSONArray((Collection) this.disabledBandHits));
        Object obj = this.imsRegistered;
        if (obj == null) {
            obj = JSONObject.NULL;
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("imsRegistered", obj);
        Object obj2 = this.vopsSupported;
        if (obj2 == null) {
            obj2 = JSONObject.NULL;
        }
        String string = jSONObjectPut2.put("vopsSupported", obj2).put("vietnamobileDetected", this.vietnamobileDetected).put("healthy", getHealthy()).put("wifiUp", this.wifiUp).put("inetIface", this.inetIface).put("inetValidated", this.inetValidated).put("inetLossPct", this.inetLossPct).put("imsIface", this.imsIface).put("imsValidated", this.imsValidated).put("dsrsStallCount", this.dsrsStallCount).put("rsrp", this.rsrp).put("rxC0Rsrp", this.rxC0Rsrp).put("rxC1Rsrp", this.rxC1Rsrp).put("sinr10", this.sinr10).put("targetPwr", this.targetPwr).put("maxFbrx", this.maxFbrx).put("n1Dis", this.n1Dis).put("mmfailE", this.mmfailE).put("eratSim1", this.eratSim1).put("eratSim2", this.eratSim2).put("e5goptSim1", this.e5goptSim1).put("e5goptSim2", this.e5goptSim2).put("ciregSim1", this.ciregSim1).put("ciregSim2", this.ciregSim2).toString();
        string.getClass();
        return string;
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("VivoRfPostbootResult(deviceId=", this.deviceId, ", simOperatorNumeric=", this.simOperatorNumeric, ", voiceRegState=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.voiceRegState, ", dataRegState=", this.dataRegState, ", activeLteBands=");
        sbM3m.append(this.activeLteBands);
        sbM3m.append(", activeNrBands=");
        sbM3m.append(this.activeNrBands);
        sbM3m.append(", disabledBandHits=");
        sbM3m.append(this.disabledBandHits);
        sbM3m.append(", imsRegistered=");
        sbM3m.append(this.imsRegistered);
        sbM3m.append(", vopsSupported=");
        sbM3m.append(this.vopsSupported);
        sbM3m.append(", vietnamobileDetected=");
        sbM3m.append(this.vietnamobileDetected);
        sbM3m.append(", wifiUp=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.wifiUp, ", inetIface=", this.inetIface, ", inetValidated=");
        sbM3m.append(this.inetValidated);
        sbM3m.append(", inetLossPct=");
        sbM3m.append(this.inetLossPct);
        sbM3m.append(", imsIface=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.imsIface, ", imsValidated=", this.imsValidated, ", dsrsStallCount=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.dsrsStallCount, ", rsrp=", this.rsrp, ", rxC0Rsrp=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.rxC0Rsrp, ", rxC1Rsrp=", this.rxC1Rsrp, ", sinr10=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.sinr10, ", targetPwr=", this.targetPwr, ", maxFbrx=");
        sbM3m.append(this.maxFbrx);
        sbM3m.append(", n1Dis=");
        sbM3m.append(this.n1Dis);
        sbM3m.append(", mmfailE=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.mmfailE, ", eratSim1=", this.eratSim1, ", eratSim2=");
        sbM3m.append(this.eratSim2);
        sbM3m.append(", e5goptSim1=");
        sbM3m.append(this.e5goptSim1);
        sbM3m.append(", e5goptSim2=");
        sbM3m.append(this.e5goptSim2);
        sbM3m.append(", ciregSim1=");
        sbM3m.append(this.ciregSim1);
        sbM3m.append(", ciregSim2=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.ciregSim2, ")");
    }
}
