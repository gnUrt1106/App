package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoNvBackupExpectation {
    public final boolean allowRescueOem;
    public final String calibrat19Sha256;
    public final String cnPreloadMetaSha256;
    public final String deviceHash;
    public final long localPropBytes;
    public final String localPropSha256;
    public final long nowSeconds;
    public final String nvdataMdSha256;
    public final String orderId;
    public final boolean origPreloadAbsent;
    public final String preloadCommonSha256;
    public final String profileHash;
    public final String protectFMdSha256;
    public final String protectSMdSha256;
    public final boolean requireV2;
    public final boolean requireV3;
    public final long reservedBytes;
    public final String reservedSha256;
    public final String sessionId;
    public final String targetOem;

    public VivoNvBackupExpectation(String str, String str2, String str3, String str4, String str5, String str6, long j, String str7, long j2, long j3, boolean z, String str8, String str9, String str10, boolean z2, String str11, String str12, String str13, int i) {
        String str14 = (i & 2048) != 0 ? null : str8;
        String str15 = (i & 4096) != 0 ? null : str9;
        String str16 = (i & 8192) != 0 ? null : str10;
        String str17 = (32768 & i) != 0 ? null : str11;
        String str18 = (65536 & i) != 0 ? null : str12;
        String str19 = (131072 & i) == 0 ? str13 : null;
        boolean z3 = ((524288 & i) != 0 && str17 == null && str18 == null && str19 == null) ? false : true;
        boolean z4 = (i & 1048576) == 0;
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        this.orderId = str;
        this.sessionId = str2;
        this.deviceHash = str3;
        this.profileHash = str4;
        this.targetOem = str5;
        this.reservedSha256 = str6;
        this.reservedBytes = j;
        this.localPropSha256 = str7;
        this.localPropBytes = j2;
        this.nowSeconds = j3;
        this.origPreloadAbsent = z;
        this.preloadCommonSha256 = str14;
        this.cnPreloadMetaSha256 = str15;
        this.calibrat19Sha256 = str16;
        this.requireV2 = z2;
        this.protectFMdSha256 = str17;
        this.protectSMdSha256 = str18;
        this.nvdataMdSha256 = str19;
        this.requireV3 = z3;
        this.allowRescueOem = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoNvBackupExpectation)) {
            return false;
        }
        VivoNvBackupExpectation vivoNvBackupExpectation = (VivoNvBackupExpectation) obj;
        return this.orderId.equals(vivoNvBackupExpectation.orderId) && this.sessionId.equals(vivoNvBackupExpectation.sessionId) && this.deviceHash.equals(vivoNvBackupExpectation.deviceHash) && Intrinsics.areEqual(this.profileHash, vivoNvBackupExpectation.profileHash) && Intrinsics.areEqual(this.targetOem, vivoNvBackupExpectation.targetOem) && Intrinsics.areEqual(this.reservedSha256, vivoNvBackupExpectation.reservedSha256) && this.reservedBytes == vivoNvBackupExpectation.reservedBytes && Intrinsics.areEqual(this.localPropSha256, vivoNvBackupExpectation.localPropSha256) && this.localPropBytes == vivoNvBackupExpectation.localPropBytes && this.nowSeconds == vivoNvBackupExpectation.nowSeconds && this.origPreloadAbsent == vivoNvBackupExpectation.origPreloadAbsent && Intrinsics.areEqual(this.preloadCommonSha256, vivoNvBackupExpectation.preloadCommonSha256) && Intrinsics.areEqual(this.cnPreloadMetaSha256, vivoNvBackupExpectation.cnPreloadMetaSha256) && Intrinsics.areEqual(this.calibrat19Sha256, vivoNvBackupExpectation.calibrat19Sha256) && this.requireV2 == vivoNvBackupExpectation.requireV2 && Intrinsics.areEqual(this.protectFMdSha256, vivoNvBackupExpectation.protectFMdSha256) && Intrinsics.areEqual(this.protectSMdSha256, vivoNvBackupExpectation.protectSMdSha256) && Intrinsics.areEqual(this.nvdataMdSha256, vivoNvBackupExpectation.nvdataMdSha256) && this.requireV3 == vivoNvBackupExpectation.requireV3 && this.allowRescueOem == vivoNvBackupExpectation.allowRescueOem;
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.nowSeconds, ObjectListKt$$ExternalSyntheticOutline0.m(this.localPropBytes, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.reservedBytes, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.orderId.hashCode() * 31, 31, this.sessionId), 31, this.deviceHash), 31, this.profileHash), 31, this.targetOem), 31, this.reservedSha256), 31), 31, this.localPropSha256), 31), 31), 31, this.origPreloadAbsent);
        String str = this.preloadCommonSha256;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cnPreloadMetaSha256;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.calibrat19Sha256;
        int iM2 = ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.requireV2);
        String str4 = this.protectFMdSha256;
        int iHashCode3 = (iM2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.protectSMdSha256;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.nvdataMdSha256;
        return Boolean.hashCode(this.allowRescueOem) + ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode4 + (str6 != null ? str6.hashCode() : 0)) * 961, 31, this.requireV3);
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("VivoNvBackupExpectation(orderId=", this.orderId, ", sessionId=", this.sessionId, ", deviceHash=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.deviceHash, ", profileHash=", this.profileHash, ", targetOem=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.targetOem, ", reservedSha256=", this.reservedSha256, ", reservedBytes=");
        sbM3m.append(this.reservedBytes);
        sbM3m.append(", localPropSha256=");
        sbM3m.append(this.localPropSha256);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", localPropBytes=", this.localPropBytes, ", nowSeconds=");
        sbM3m.append(this.nowSeconds);
        sbM3m.append(", origPreloadAbsent=");
        sbM3m.append(this.origPreloadAbsent);
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, ", preloadCommonSha256=", this.preloadCommonSha256, ", cnPreloadMetaSha256=", this.cnPreloadMetaSha256);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", calibrat19Sha256=", this.calibrat19Sha256, ", requireV2=", this.requireV2);
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, ", protectFMdSha256=", this.protectFMdSha256, ", protectSMdSha256=", this.protectSMdSha256);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", nvdataMdSha256=", this.nvdataMdSha256, ", sm31MintedSha256=null, requireV3=", this.requireV3);
        sbM3m.append(", allowRescueOem=");
        sbM3m.append(this.allowRescueOem);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
