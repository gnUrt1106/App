package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoNvBackupReceipt {
    public final String backupId;
    public final String calibrat19Sha256;
    public final String cnPreloadMetaSha256;
    public final String deviceHash;
    public final long expiresAt;
    public final long issuedAt;
    public final long localPropBytes;
    public final String localPropSha256;
    public final String nvdataMdSha256;
    public final String orderId;
    public final boolean origPreloadAbsent;
    public final String preloadCommonSha256;
    public final String profileHash;
    public final String protectFMdSha256;
    public final String protectSMdSha256;
    public final int receiptVersion;
    public final long reservedBytes;
    public final String reservedSha256;
    public final String sessionId;
    public final byte[] signature;
    public final String sm31MintedSha256;
    public final String targetOem;
    public final String wire;

    public VivoNvBackupReceipt(String str, String str2, byte[] bArr, String str3, String str4, String str5, String str6, String str7, String str8, long j, String str9, long j2, long j3, long j4, int i, boolean z, String str10, String str11, String str12, String str13, String str14, String str15, String str16) {
        this.backupId = str;
        this.wire = str2;
        this.signature = bArr;
        this.orderId = str3;
        this.sessionId = str4;
        this.deviceHash = str5;
        this.profileHash = str6;
        this.targetOem = str7;
        this.reservedSha256 = str8;
        this.reservedBytes = j;
        this.localPropSha256 = str9;
        this.localPropBytes = j2;
        this.issuedAt = j3;
        this.expiresAt = j4;
        this.receiptVersion = i;
        this.origPreloadAbsent = z;
        this.preloadCommonSha256 = str10;
        this.cnPreloadMetaSha256 = str11;
        this.calibrat19Sha256 = str12;
        this.protectFMdSha256 = str13;
        this.protectSMdSha256 = str14;
        this.nvdataMdSha256 = str15;
        this.sm31MintedSha256 = str16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoNvBackupReceipt)) {
            return false;
        }
        VivoNvBackupReceipt vivoNvBackupReceipt = (VivoNvBackupReceipt) obj;
        return this.backupId.equals(vivoNvBackupReceipt.backupId) && this.wire.equals(vivoNvBackupReceipt.wire) && Arrays.equals(this.signature, vivoNvBackupReceipt.signature) && this.orderId.equals(vivoNvBackupReceipt.orderId) && this.sessionId.equals(vivoNvBackupReceipt.sessionId) && this.deviceHash.equals(vivoNvBackupReceipt.deviceHash) && this.profileHash.equals(vivoNvBackupReceipt.profileHash) && this.targetOem.equals(vivoNvBackupReceipt.targetOem) && this.reservedSha256.equals(vivoNvBackupReceipt.reservedSha256) && this.reservedBytes == vivoNvBackupReceipt.reservedBytes && this.localPropSha256.equals(vivoNvBackupReceipt.localPropSha256) && this.localPropBytes == vivoNvBackupReceipt.localPropBytes && this.issuedAt == vivoNvBackupReceipt.issuedAt && this.expiresAt == vivoNvBackupReceipt.expiresAt && this.receiptVersion == vivoNvBackupReceipt.receiptVersion && this.origPreloadAbsent == vivoNvBackupReceipt.origPreloadAbsent && Intrinsics.areEqual(this.preloadCommonSha256, vivoNvBackupReceipt.preloadCommonSha256) && Intrinsics.areEqual(this.cnPreloadMetaSha256, vivoNvBackupReceipt.cnPreloadMetaSha256) && Intrinsics.areEqual(this.calibrat19Sha256, vivoNvBackupReceipt.calibrat19Sha256) && Intrinsics.areEqual(this.protectFMdSha256, vivoNvBackupReceipt.protectFMdSha256) && Intrinsics.areEqual(this.protectSMdSha256, vivoNvBackupReceipt.protectSMdSha256) && Intrinsics.areEqual(this.nvdataMdSha256, vivoNvBackupReceipt.nvdataMdSha256) && Intrinsics.areEqual(this.sm31MintedSha256, vivoNvBackupReceipt.sm31MintedSha256);
    }

    public final int hashCode() {
        return ((Arrays.hashCode(this.signature) + ObjectListKt$$ExternalSyntheticOutline0.m(this.backupId.hashCode() * 31, 31, this.wire)) * 31) + this.receiptVersion;
    }

    public final String toString() {
        String string = Arrays.toString(this.signature);
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("VivoNvBackupReceipt(backupId=", this.backupId, ", wire=", this.wire, ", signature=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, string, ", orderId=", this.orderId, ", sessionId=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.sessionId, ", deviceHash=", this.deviceHash, ", profileHash=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.profileHash, ", targetOem=", this.targetOem, ", reservedSha256=");
        sbM3m.append(this.reservedSha256);
        sbM3m.append(", reservedBytes=");
        sbM3m.append(this.reservedBytes);
        sbM3m.append(", localPropSha256=");
        sbM3m.append(this.localPropSha256);
        sbM3m.append(", localPropBytes=");
        sbM3m.append(this.localPropBytes);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", issuedAt=", this.issuedAt, ", expiresAt=");
        sbM3m.append(this.expiresAt);
        sbM3m.append(", receiptVersion=");
        sbM3m.append(this.receiptVersion);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", origPreloadAbsent=", this.origPreloadAbsent, ", preloadCommonSha256=", this.preloadCommonSha256);
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, ", cnPreloadMetaSha256=", this.cnPreloadMetaSha256, ", calibrat19Sha256=", this.calibrat19Sha256);
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, ", protectFMdSha256=", this.protectFMdSha256, ", protectSMdSha256=", this.protectSMdSha256);
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, ", nvdataMdSha256=", this.nvdataMdSha256, ", sm31MintedSha256=", this.sm31MintedSha256);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
