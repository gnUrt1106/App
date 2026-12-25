package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class GeneratedVivoCnCameraPolicy {
    public final int apkBytes;
    public final String apkSha256;
    public final int archiveBytes;
    public final String archiveFilename;
    public final String archiveSha256;
    public final String archiveUrl;
    public final String bundleId;
    public final String family;
    public final int jniBytes;
    public final String jniHookMode;
    public final String jniSha256;
    public final String modelCode;
    public final boolean portrait200mm;

    public GeneratedVivoCnCameraPolicy(String str, String str2, String str3, boolean z, String str4, String str5, long j, String str6, String str7, long j2, String str8, long j3, String str9) {
        this.modelCode = str;
        this.family = str2;
        this.bundleId = str3;
        this.portrait200mm = z;
        this.jniHookMode = str4;
        this.archiveFilename = str5;
        this.archiveBytes = (int) j;
        this.archiveSha256 = str6;
        this.archiveUrl = str7;
        this.apkBytes = (int) j2;
        this.apkSha256 = str8;
        this.jniBytes = (int) j3;
        this.jniSha256 = str9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GeneratedVivoCnCameraPolicy)) {
            return false;
        }
        GeneratedVivoCnCameraPolicy generatedVivoCnCameraPolicy = (GeneratedVivoCnCameraPolicy) obj;
        return this.modelCode.equals(generatedVivoCnCameraPolicy.modelCode) && this.family.equals(generatedVivoCnCameraPolicy.family) && this.bundleId.equals(generatedVivoCnCameraPolicy.bundleId) && this.portrait200mm == generatedVivoCnCameraPolicy.portrait200mm && this.jniHookMode.equals(generatedVivoCnCameraPolicy.jniHookMode) && this.archiveFilename.equals(generatedVivoCnCameraPolicy.archiveFilename) && ((long) this.archiveBytes) == ((long) generatedVivoCnCameraPolicy.archiveBytes) && this.archiveSha256.equals(generatedVivoCnCameraPolicy.archiveSha256) && this.archiveUrl.equals(generatedVivoCnCameraPolicy.archiveUrl) && ((long) this.apkBytes) == ((long) generatedVivoCnCameraPolicy.apkBytes) && this.apkSha256.equals(generatedVivoCnCameraPolicy.apkSha256) && ((long) this.jniBytes) == ((long) generatedVivoCnCameraPolicy.jniBytes) && this.jniSha256.equals(generatedVivoCnCameraPolicy.jniSha256);
    }

    public final int hashCode() {
        return this.jniSha256.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.jniBytes, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.apkBytes, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.archiveBytes, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.modelCode.hashCode() * 31, 31, this.family), 31, this.bundleId), 31, this.portrait200mm), 31, this.jniHookMode), 31, this.archiveFilename), 31), 31, this.archiveSha256), 31, this.archiveUrl), 31), 31, this.apkSha256), 31);
    }

    public final String toString() {
        long j = this.archiveBytes;
        long j2 = this.apkBytes;
        long j3 = this.jniBytes;
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("GeneratedVivoCnCameraPolicy(modelCode=", this.modelCode, ", family=", this.family, ", bundleId=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.bundleId, ", portrait200mm=", this.portrait200mm, ", jniHookMode=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.jniHookMode, ", archiveFilename=", this.archiveFilename, ", archiveBytes=");
        sbM3m.append(j);
        sbM3m.append(", archiveSha256=");
        sbM3m.append(this.archiveSha256);
        sbM3m.append(", archiveUrl=");
        sbM3m.append(this.archiveUrl);
        sbM3m.append(", apkBytes=");
        sbM3m.append(j2);
        sbM3m.append(", apkSha256=");
        sbM3m.append(this.apkSha256);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", jniBytes=", j3, ", jniSha256=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.jniSha256, ")");
    }
}
