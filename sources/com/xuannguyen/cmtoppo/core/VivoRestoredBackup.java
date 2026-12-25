package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoRestoredBackup {
    public String backupId;
    public String calibrat19ArchiveB64;
    public MapBuilder calibrat19Manifest;
    public String calibrat19Sha256;
    public String cnPreloadMetaB64;
    public String cnPreloadMetaSha256;
    public String createdAt;
    public String deviceHash;
    public String deviceId;
    public String localPropSha256;
    public String orderId;
    public boolean origPreloadAbsent;
    public String preloadCommonPropB64;
    public String preloadCommonSha256;
    public String profile;
    public String reservedSha256;
    public String sessionId;
    public String targetOem;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoRestoredBackup)) {
            return false;
        }
        VivoRestoredBackup vivoRestoredBackup = (VivoRestoredBackup) obj;
        return this.backupId.equals(vivoRestoredBackup.backupId) && this.orderId.equals(vivoRestoredBackup.orderId) && this.sessionId.equals(vivoRestoredBackup.sessionId) && this.profile.equals(vivoRestoredBackup.profile) && this.deviceId.equals(vivoRestoredBackup.deviceId) && this.deviceHash.equals(vivoRestoredBackup.deviceHash) && this.targetOem.equals(vivoRestoredBackup.targetOem) && this.origPreloadAbsent == vivoRestoredBackup.origPreloadAbsent && this.reservedSha256.equals(vivoRestoredBackup.reservedSha256) && this.localPropSha256.equals(vivoRestoredBackup.localPropSha256) && Intrinsics.areEqual(this.preloadCommonPropB64, vivoRestoredBackup.preloadCommonPropB64) && Intrinsics.areEqual(this.preloadCommonSha256, vivoRestoredBackup.preloadCommonSha256) && Intrinsics.areEqual(this.cnPreloadMetaB64, vivoRestoredBackup.cnPreloadMetaB64) && Intrinsics.areEqual(this.cnPreloadMetaSha256, vivoRestoredBackup.cnPreloadMetaSha256) && Intrinsics.areEqual(this.calibrat19ArchiveB64, vivoRestoredBackup.calibrat19ArchiveB64) && Intrinsics.areEqual(this.calibrat19Sha256, vivoRestoredBackup.calibrat19Sha256) && Intrinsics.areEqual(this.calibrat19Manifest, vivoRestoredBackup.calibrat19Manifest) && this.createdAt.equals(vivoRestoredBackup.createdAt);
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.backupId.hashCode() * 31, 31, this.orderId), 31, this.sessionId), 31, this.profile), 31, this.deviceId), 31, this.deviceHash), 31, this.targetOem), 31, this.origPreloadAbsent), 31, this.reservedSha256), 31, this.localPropSha256);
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
        MapBuilder mapBuilder = this.calibrat19Manifest;
        return this.createdAt.hashCode() + ((iHashCode6 + (mapBuilder != null ? mapBuilder.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.backupId;
        String str2 = this.orderId;
        String str3 = this.sessionId;
        String str4 = this.profile;
        String str5 = this.deviceId;
        String str6 = this.deviceHash;
        String str7 = this.targetOem;
        boolean z = this.origPreloadAbsent;
        String str8 = this.reservedSha256;
        String str9 = this.localPropSha256;
        String str10 = this.preloadCommonPropB64;
        String str11 = this.preloadCommonSha256;
        String str12 = this.cnPreloadMetaB64;
        String str13 = this.cnPreloadMetaSha256;
        String str14 = this.calibrat19ArchiveB64;
        String str15 = this.calibrat19Sha256;
        MapBuilder mapBuilder = this.calibrat19Manifest;
        String str16 = this.createdAt;
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("VivoRestoredBackup(backupId=", str, ", orderId=", str2, ", sessionId=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str3, ", profile=", str4, ", deviceId=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str5, ", deviceHash=", str6, ", targetOem=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, str7, ", origPreloadAbsent=", z, ", reservedSha256=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str8, ", localPropSha256=", str9, ", preloadCommonPropB64=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str10, ", preloadCommonSha256=", str11, ", cnPreloadMetaB64=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str12, ", cnPreloadMetaSha256=", str13, ", calibrat19ArchiveB64=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str14, ", calibrat19Sha256=", str15, ", calibrat19Manifest=");
        sbM3m.append(mapBuilder);
        sbM3m.append(", createdAt=");
        sbM3m.append(str16);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
