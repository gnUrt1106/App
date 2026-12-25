package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.io.File;
import java.util.Map;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.PSKKeyManager;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoNvBackupDump {
    public final String bkdzjFactoryCnOem;
    public final String calibrat19ArchiveB64;
    public final Map calibrat19Manifest;
    public final String calibrat19Sha256;
    public final String calibratMode;
    public final String cnPreloadMetaB64;
    public final String cnPreloadMetaSha256;
    public final boolean ea56Present;
    public final String localPropB64;
    public final long localPropBytes;
    public final String localPropSha256;
    public final String nvAllFileArchiveB64;
    public final String nvAllFileSha256;
    public final String nvdataMdArchiveB64;
    public final String nvdataMdSha256;
    public final Long nvramGzBytes;
    public final File nvramGzFile;
    public final String nvramGzSha256;
    public final Long nvramRawBytes;
    public final String nvramRawSha256;
    public final boolean origPreloadAbsent;
    public final String preloadCommonPropB64;
    public final String preloadCommonSha256;
    public final String protectFMdArchiveB64;
    public final String protectFMdSha256;
    public final String protectSMdArchiveB64;
    public final String protectSMdSha256;
    public final long reservedBytes;
    public final String reservedSha256;
    public final String reservedZlibB64;
    public final VivoRfAuditMeta rfAuditMeta;
    public final String sm31MintedB64;
    public final String sm31MintedSha256;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ VivoNvBackupDump(String str, long j, String str2, String str3, long j2, String str4, boolean z, String str5, String str6, String str7, String str8, String str9, String str10, MapBuilder mapBuilder, String str11, String str12, boolean z2, String str13, String str14, String str15, String str16, String str17, String str18, File file, String str19, Long l, String str20, Long l2, String str21, String str22, int i) {
        boolean z3;
        String str23 = (i & 128) != 0 ? null : str5;
        String str24 = (i & PSKKeyManager.MAX_KEY_LENGTH_BYTES) != 0 ? null : str6;
        String str25 = (i & 512) != 0 ? null : str7;
        String str26 = (i & 1024) != 0 ? null : str8;
        String str27 = (i & 2048) != 0 ? null : str9;
        String str28 = (i & 4096) != 0 ? null : str10;
        MapBuilder mapBuilder2 = (i & 8192) != 0 ? null : mapBuilder;
        String str29 = (i & 16384) != 0 ? null : str11;
        if ((65536 & i) != 0) {
            boolean z4 = false;
            if (mapBuilder2 != null && mapBuilder2.containsKey("EA56_001")) {
                z4 = true;
            }
            z3 = z4;
        } else {
            z3 = z2;
        }
        this(str, j, str2, str3, j2, str4, z, str23, str24, str25, str26, str27, str28, mapBuilder2, str29, str12, z3, (131072 & i) != 0 ? null : str13, (262144 & i) != 0 ? null : str14, (524288 & i) != 0 ? null : str15, (1048576 & i) != 0 ? null : str16, (2097152 & i) != 0 ? null : str17, (4194304 & i) != 0 ? null : str18, (8388608 & i) != 0 ? null : file, (16777216 & i) != 0 ? null : str19, (33554432 & i) != 0 ? null : l, (67108864 & i) != 0 ? null : str20, (134217728 & i) != 0 ? null : l2, (268435456 & i) != 0 ? null : str21, (i & 536870912) != 0 ? null : str22, null, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoNvBackupDump)) {
            return false;
        }
        VivoNvBackupDump vivoNvBackupDump = (VivoNvBackupDump) obj;
        return Intrinsics.areEqual(this.reservedSha256, vivoNvBackupDump.reservedSha256) && this.reservedBytes == vivoNvBackupDump.reservedBytes && Intrinsics.areEqual(this.reservedZlibB64, vivoNvBackupDump.reservedZlibB64) && Intrinsics.areEqual(this.localPropSha256, vivoNvBackupDump.localPropSha256) && this.localPropBytes == vivoNvBackupDump.localPropBytes && Intrinsics.areEqual(this.localPropB64, vivoNvBackupDump.localPropB64) && this.origPreloadAbsent == vivoNvBackupDump.origPreloadAbsent && Intrinsics.areEqual(this.preloadCommonPropB64, vivoNvBackupDump.preloadCommonPropB64) && Intrinsics.areEqual(this.preloadCommonSha256, vivoNvBackupDump.preloadCommonSha256) && Intrinsics.areEqual(this.cnPreloadMetaB64, vivoNvBackupDump.cnPreloadMetaB64) && Intrinsics.areEqual(this.cnPreloadMetaSha256, vivoNvBackupDump.cnPreloadMetaSha256) && Intrinsics.areEqual(this.calibrat19ArchiveB64, vivoNvBackupDump.calibrat19ArchiveB64) && Intrinsics.areEqual(this.calibrat19Sha256, vivoNvBackupDump.calibrat19Sha256) && Intrinsics.areEqual(this.calibrat19Manifest, vivoNvBackupDump.calibrat19Manifest) && Intrinsics.areEqual(this.bkdzjFactoryCnOem, vivoNvBackupDump.bkdzjFactoryCnOem) && Intrinsics.areEqual(this.calibratMode, vivoNvBackupDump.calibratMode) && this.ea56Present == vivoNvBackupDump.ea56Present && Intrinsics.areEqual(this.protectFMdArchiveB64, vivoNvBackupDump.protectFMdArchiveB64) && Intrinsics.areEqual(this.protectFMdSha256, vivoNvBackupDump.protectFMdSha256) && Intrinsics.areEqual(this.protectSMdArchiveB64, vivoNvBackupDump.protectSMdArchiveB64) && Intrinsics.areEqual(this.protectSMdSha256, vivoNvBackupDump.protectSMdSha256) && Intrinsics.areEqual(this.nvdataMdArchiveB64, vivoNvBackupDump.nvdataMdArchiveB64) && Intrinsics.areEqual(this.nvdataMdSha256, vivoNvBackupDump.nvdataMdSha256) && Intrinsics.areEqual(this.nvramGzFile, vivoNvBackupDump.nvramGzFile) && Intrinsics.areEqual(this.nvramGzSha256, vivoNvBackupDump.nvramGzSha256) && Intrinsics.areEqual(this.nvramGzBytes, vivoNvBackupDump.nvramGzBytes) && Intrinsics.areEqual(this.nvramRawSha256, vivoNvBackupDump.nvramRawSha256) && Intrinsics.areEqual(this.nvramRawBytes, vivoNvBackupDump.nvramRawBytes) && Intrinsics.areEqual(this.nvAllFileArchiveB64, vivoNvBackupDump.nvAllFileArchiveB64) && Intrinsics.areEqual(this.nvAllFileSha256, vivoNvBackupDump.nvAllFileSha256) && Intrinsics.areEqual(this.sm31MintedB64, vivoNvBackupDump.sm31MintedB64) && Intrinsics.areEqual(this.sm31MintedSha256, vivoNvBackupDump.sm31MintedSha256) && Intrinsics.areEqual(this.rfAuditMeta, vivoNvBackupDump.rfAuditMeta);
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.localPropBytes, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.reservedBytes, this.reservedSha256.hashCode() * 31, 31), 31, this.reservedZlibB64), 31, this.localPropSha256), 31), 31, this.localPropB64), 31, this.origPreloadAbsent);
        String str = this.preloadCommonPropB64;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.preloadCommonSha256;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cnPreloadMetaB64;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cnPreloadMetaSha256;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.calibrat19ArchiveB64;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.calibrat19Sha256;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Map map = this.calibrat19Manifest;
        int iHashCode7 = (iHashCode6 + (map == null ? 0 : map.hashCode())) * 31;
        String str7 = this.bkdzjFactoryCnOem;
        int iM2 = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.calibratMode), 31, this.ea56Present);
        String str8 = this.protectFMdArchiveB64;
        int iHashCode8 = (iM2 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.protectFMdSha256;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.protectSMdArchiveB64;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.protectSMdSha256;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.nvdataMdArchiveB64;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.nvdataMdSha256;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        File file = this.nvramGzFile;
        int iHashCode14 = (iHashCode13 + (file == null ? 0 : file.hashCode())) * 31;
        String str14 = this.nvramGzSha256;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Long l = this.nvramGzBytes;
        int iHashCode16 = (iHashCode15 + (l == null ? 0 : l.hashCode())) * 31;
        String str15 = this.nvramRawSha256;
        int iHashCode17 = (iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31;
        Long l2 = this.nvramRawBytes;
        int iHashCode18 = (iHashCode17 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str16 = this.nvAllFileArchiveB64;
        int iHashCode19 = (iHashCode18 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.nvAllFileSha256;
        int iHashCode20 = (iHashCode19 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.sm31MintedB64;
        int iHashCode21 = (iHashCode20 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.sm31MintedSha256;
        int iHashCode22 = (iHashCode21 + (str19 == null ? 0 : str19.hashCode())) * 31;
        VivoRfAuditMeta vivoRfAuditMeta = this.rfAuditMeta;
        return iHashCode22 + (vivoRfAuditMeta != null ? vivoRfAuditMeta.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VivoNvBackupDump(reservedSha256=");
        sb.append(this.reservedSha256);
        sb.append(", reservedBytes=");
        sb.append(this.reservedBytes);
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, ", reservedZlibB64=", this.reservedZlibB64, ", localPropSha256=", this.localPropSha256);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", localPropBytes=", this.localPropBytes, ", localPropB64=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.localPropB64, ", origPreloadAbsent=", this.origPreloadAbsent, ", preloadCommonPropB64=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.preloadCommonPropB64, ", preloadCommonSha256=", this.preloadCommonSha256, ", cnPreloadMetaB64=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.cnPreloadMetaB64, ", cnPreloadMetaSha256=", this.cnPreloadMetaSha256, ", calibrat19ArchiveB64=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.calibrat19ArchiveB64, ", calibrat19Sha256=", this.calibrat19Sha256, ", calibrat19Manifest=");
        sb.append(this.calibrat19Manifest);
        sb.append(", bkdzjFactoryCnOem=");
        sb.append(this.bkdzjFactoryCnOem);
        sb.append(", calibratMode=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.calibratMode, ", ea56Present=", this.ea56Present, ", protectFMdArchiveB64=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.protectFMdArchiveB64, ", protectFMdSha256=", this.protectFMdSha256, ", protectSMdArchiveB64=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.protectSMdArchiveB64, ", protectSMdSha256=", this.protectSMdSha256, ", nvdataMdArchiveB64=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.nvdataMdArchiveB64, ", nvdataMdSha256=", this.nvdataMdSha256, ", nvramGzFile=");
        sb.append(this.nvramGzFile);
        sb.append(", nvramGzSha256=");
        sb.append(this.nvramGzSha256);
        sb.append(", nvramGzBytes=");
        sb.append(this.nvramGzBytes);
        sb.append(", nvramRawSha256=");
        sb.append(this.nvramRawSha256);
        sb.append(", nvramRawBytes=");
        sb.append(this.nvramRawBytes);
        sb.append(", nvAllFileArchiveB64=");
        sb.append(this.nvAllFileArchiveB64);
        sb.append(", nvAllFileSha256=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.nvAllFileSha256, ", sm31MintedB64=", this.sm31MintedB64, ", sm31MintedSha256=");
        sb.append(this.sm31MintedSha256);
        sb.append(", rfAuditMeta=");
        sb.append(this.rfAuditMeta);
        sb.append(")");
        return sb.toString();
    }

    public VivoNvBackupDump(String str, long j, String str2, String str3, long j2, String str4, boolean z, String str5, String str6, String str7, String str8, String str9, String str10, Map map, String str11, String str12, boolean z2, String str13, String str14, String str15, String str16, String str17, String str18, File file, String str19, Long l, String str20, Long l2, String str21, String str22, String str23, String str24, VivoRfAuditMeta vivoRfAuditMeta) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.reservedSha256 = str;
        this.reservedBytes = j;
        this.reservedZlibB64 = str2;
        this.localPropSha256 = str3;
        this.localPropBytes = j2;
        this.localPropB64 = str4;
        this.origPreloadAbsent = z;
        this.preloadCommonPropB64 = str5;
        this.preloadCommonSha256 = str6;
        this.cnPreloadMetaB64 = str7;
        this.cnPreloadMetaSha256 = str8;
        this.calibrat19ArchiveB64 = str9;
        this.calibrat19Sha256 = str10;
        this.calibrat19Manifest = map;
        this.bkdzjFactoryCnOem = str11;
        this.calibratMode = str12;
        this.ea56Present = z2;
        this.protectFMdArchiveB64 = str13;
        this.protectFMdSha256 = str14;
        this.protectSMdArchiveB64 = str15;
        this.protectSMdSha256 = str16;
        this.nvdataMdArchiveB64 = str17;
        this.nvdataMdSha256 = str18;
        this.nvramGzFile = file;
        this.nvramGzSha256 = str19;
        this.nvramGzBytes = l;
        this.nvramRawSha256 = str20;
        this.nvramRawBytes = l2;
        this.nvAllFileArchiveB64 = str21;
        this.nvAllFileSha256 = str22;
        this.sm31MintedB64 = str23;
        this.sm31MintedSha256 = str24;
        this.rfAuditMeta = vivoRfAuditMeta;
    }
}
