package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoDeviceNoticeEnvProbe {
    public String backupManifestSha256;
    public String dynType;
    public String dynVerityState;
    public boolean hasAbeDb;
    public boolean hasConfigRecordXml;
    public boolean hasLauncherPreconfig;
    public boolean hasLocalProp;
    public boolean initAllowlistDetected;
    public String oemName;
    public String productVersion;
    public String seedCustomizeDyn;
    public String seedEnable1;
    public String seedEnable2;
    public String slotSuffix;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoDeviceNoticeEnvProbe)) {
            return false;
        }
        VivoDeviceNoticeEnvProbe vivoDeviceNoticeEnvProbe = (VivoDeviceNoticeEnvProbe) obj;
        return this.slotSuffix.equals(vivoDeviceNoticeEnvProbe.slotSuffix) && this.dynVerityState.equals(vivoDeviceNoticeEnvProbe.dynVerityState) && this.dynType.equals(vivoDeviceNoticeEnvProbe.dynType) && this.seedCustomizeDyn.equals(vivoDeviceNoticeEnvProbe.seedCustomizeDyn) && this.initAllowlistDetected == vivoDeviceNoticeEnvProbe.initAllowlistDetected && this.seedEnable1.equals(vivoDeviceNoticeEnvProbe.seedEnable1) && this.seedEnable2.equals(vivoDeviceNoticeEnvProbe.seedEnable2) && this.productVersion.equals(vivoDeviceNoticeEnvProbe.productVersion) && this.hasAbeDb == vivoDeviceNoticeEnvProbe.hasAbeDb && this.hasLocalProp == vivoDeviceNoticeEnvProbe.hasLocalProp && this.hasConfigRecordXml == vivoDeviceNoticeEnvProbe.hasConfigRecordXml && this.backupManifestSha256.equals(vivoDeviceNoticeEnvProbe.backupManifestSha256) && this.oemName.equals(vivoDeviceNoticeEnvProbe.oemName) && this.hasLauncherPreconfig == vivoDeviceNoticeEnvProbe.hasLauncherPreconfig;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.hasLauncherPreconfig) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.slotSuffix.hashCode() * 31, 31, this.dynVerityState), 31, this.dynType), 31, this.seedCustomizeDyn), 31, this.initAllowlistDetected), 31, this.seedEnable1), 31, this.seedEnable2), 31, this.productVersion), 31, this.hasAbeDb), 31, this.hasLocalProp), 31, this.hasConfigRecordXml), 31, this.backupManifestSha256), 31, this.oemName);
    }

    public final String toString() {
        String str = this.slotSuffix;
        String str2 = this.dynVerityState;
        String str3 = this.dynType;
        String str4 = this.seedCustomizeDyn;
        boolean z = this.initAllowlistDetected;
        String str5 = this.seedEnable1;
        String str6 = this.seedEnable2;
        String str7 = this.productVersion;
        boolean z2 = this.hasAbeDb;
        boolean z3 = this.hasLocalProp;
        boolean z4 = this.hasConfigRecordXml;
        String str8 = this.backupManifestSha256;
        String str9 = this.oemName;
        boolean z5 = this.hasLauncherPreconfig;
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("VivoDeviceNoticeEnvProbe(slotSuffix=", str, ", dynVerityState=", str2, ", dynType=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str3, ", seedCustomizeDyn=", str4, ", initAllowlistDetected=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z, ", seedEnable1=", str5, ", seedEnable2=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str6, ", productVersion=", str7, ", hasAbeDb=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z2, ", hasLocalProp=", z3, ", hasConfigRecordXml=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z4, ", backupManifestSha256=", str8, ", oemName=");
        sbM3m.append(str9);
        sbM3m.append(", hasLauncherPreconfig=");
        sbM3m.append(z5);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
