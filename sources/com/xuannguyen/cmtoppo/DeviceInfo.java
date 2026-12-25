package com.xuannguyen.cmtoppo;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.core.DeviceIdentityResolver;
import java.util.List;
import java.util.Map;
import kotlin.UnsignedKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.PSKKeyManager;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceInfo {
    public final String androidRelease;
    public final String baseband;
    public final boolean bootCompleted;
    public final String bootHardware;
    public final String bootReason;
    public final String buildDateUtc;
    public final String cachedVersion;
    public final String cameraCountryCode;
    public final String fingerprint;
    public final String firmwareMarket;
    public final boolean green;
    public final String hardwareVersion;
    public final String kernel;
    public final boolean locked;
    public final String modelCode;
    public final String mtkMd1Status;
    public final String name;
    public final String oem;
    public final String oemName;
    public final String otaOverlayParts;
    public final long pageSize;
    public final Map partitionDates;
    public final String projectId;
    public final String region;
    public final String reportedName;
    public final String satelliteSupport;
    public final int sdkInt;
    public final String securityPatch;
    public final String simOperatorNumeric;
    public final String slot;
    public final String snapshotMergeStatus;
    public final Long superBytes;
    public final boolean unlocked;
    public final String vbmetaDeviceState;
    public final String version;
    public final boolean vivoCnCameraInstalled;
    public final Boolean vivoGnssTier1LiveReady;
    public final Boolean vivoGnssV3SystemReady;
    public final String vivoOverseas;
    public final boolean vivoRfAolMipc;
    public final Boolean vivoRfApSmart5gDisabled;
    public final String vivoSysUVersion;
    public final boolean vivoTelecomVideoSpeakerProp;
    public final Boolean vivoZaloAudioOptimized;

    public /* synthetic */ DeviceInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2, boolean z3, String str8, String str9, boolean z4, String str10, long j, String str11, String str12, String str13, Map map, String str14, String str15, Long l, String str16, String str17, String str18, String str19, String str20, String str21, String str22, int i, String str23, String str24, String str25, String str26, String str27, String str28, String str29, boolean z5, boolean z6, Boolean bool, Boolean bool2, Boolean bool3, boolean z7, int i2, int i3) {
        this(str, str2, str3, str4, str5, str6, str7, (i2 & 128) != 0 ? false : z, (i2 & PSKKeyManager.MAX_KEY_LENGTH_BYTES) != 0 ? false : z2, (i2 & 512) != 0 ? false : z3, (i2 & 1024) != 0 ? "" : str8, (i2 & 2048) != 0 ? "" : str9, (i2 & 4096) != 0 ? false : z4, str10, j, (32768 & i2) != 0 ? "" : str11, str12, (131072 & i2) != 0 ? "" : str13, (262144 & i2) != 0 ? EmptyMap.INSTANCE : map, str14, (1048576 & i2) != 0 ? "" : str15, (2097152 & i2) != 0 ? null : l, str16, str17, (16777216 & i2) != 0 ? "" : str18, (33554432 & i2) != 0 ? "" : str19, (67108864 & i2) != 0 ? "" : str20, (134217728 & i2) != 0 ? "" : str21, (268435456 & i2) != 0 ? "" : str22, i, (1073741824 & i2) != 0 ? "" : str23, (i2 & Integer.MIN_VALUE) != 0 ? "" : str24, (i3 & 1) != 0 ? "" : str25, (i3 & 2) != 0 ? "" : str26, (i3 & 4) != 0 ? "" : str27, (i3 & 8) != 0 ? "" : str28, (i3 & 16) != 0 ? "" : str29, (i3 & 32) != 0 ? false : z5, (i3 & 64) != 0 ? false : z6, (i3 & 128) != 0 ? null : bool, (i3 & PSKKeyManager.MAX_KEY_LENGTH_BYTES) != 0 ? null : bool2, (i3 & 512) != 0 ? null : bool3, null, (i3 & 2048) != 0 ? false : z7);
    }

    public static DeviceInfo copy$default(DeviceInfo deviceInfo, Long l, Boolean bool, Boolean bool2, int i, int i2) {
        String str = deviceInfo.name;
        String str2 = deviceInfo.projectId;
        String str3 = deviceInfo.version;
        String str4 = deviceInfo.kernel;
        String str5 = deviceInfo.region;
        String str6 = deviceInfo.slot;
        String str7 = deviceInfo.fingerprint;
        boolean z = deviceInfo.locked;
        boolean z2 = deviceInfo.green;
        boolean z3 = deviceInfo.bootCompleted;
        String str8 = deviceInfo.bootReason;
        String str9 = deviceInfo.snapshotMergeStatus;
        boolean z4 = deviceInfo.unlocked;
        String str10 = deviceInfo.reportedName;
        long j = deviceInfo.pageSize;
        String str11 = deviceInfo.cachedVersion;
        String str12 = deviceInfo.securityPatch;
        String str13 = deviceInfo.buildDateUtc;
        Map map = deviceInfo.partitionDates;
        String str14 = deviceInfo.androidRelease;
        String str15 = deviceInfo.firmwareMarket;
        if ((i & 2097152) != 0) {
            l = deviceInfo.superBytes;
        }
        String str16 = deviceInfo.oem;
        String str17 = deviceInfo.modelCode;
        String str18 = deviceInfo.hardwareVersion;
        String str19 = deviceInfo.oemName;
        String str20 = deviceInfo.vbmetaDeviceState;
        String str21 = deviceInfo.satelliteSupport;
        String str22 = deviceInfo.cameraCountryCode;
        int i3 = deviceInfo.sdkInt;
        String str23 = deviceInfo.vivoOverseas;
        String str24 = deviceInfo.mtkMd1Status;
        String str25 = deviceInfo.baseband;
        String str26 = deviceInfo.bootHardware;
        String str27 = deviceInfo.simOperatorNumeric;
        String str28 = deviceInfo.otaOverlayParts;
        String str29 = deviceInfo.vivoSysUVersion;
        boolean z5 = deviceInfo.vivoCnCameraInstalled;
        boolean z6 = deviceInfo.vivoRfAolMipc;
        Boolean bool3 = deviceInfo.vivoRfApSmart5gDisabled;
        if ((i2 & PSKKeyManager.MAX_KEY_LENGTH_BYTES) != 0) {
            bool = deviceInfo.vivoGnssTier1LiveReady;
        }
        Boolean bool4 = deviceInfo.vivoGnssV3SystemReady;
        Boolean bool5 = (i2 & 1024) != 0 ? deviceInfo.vivoZaloAudioOptimized : bool2;
        boolean z7 = deviceInfo.vivoTelecomVideoSpeakerProp;
        deviceInfo.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        str10.getClass();
        str11.getClass();
        str12.getClass();
        str13.getClass();
        map.getClass();
        str14.getClass();
        str15.getClass();
        str16.getClass();
        str17.getClass();
        str18.getClass();
        str19.getClass();
        str20.getClass();
        str21.getClass();
        str22.getClass();
        str23.getClass();
        str24.getClass();
        str25.getClass();
        str26.getClass();
        str27.getClass();
        str28.getClass();
        str29.getClass();
        return new DeviceInfo(str, str2, str3, str4, str5, str6, str7, z, z2, z3, str8, str9, z4, str10, j, str11, str12, str13, map, str14, str15, l, str16, str17, str18, str19, str20, str21, str22, i3, str23, str24, str25, str26, str27, str28, str29, z5, z6, bool3, bool, bool4, bool5, z7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceInfo)) {
            return false;
        }
        DeviceInfo deviceInfo = (DeviceInfo) obj;
        return Intrinsics.areEqual(this.name, deviceInfo.name) && Intrinsics.areEqual(this.projectId, deviceInfo.projectId) && Intrinsics.areEqual(this.version, deviceInfo.version) && Intrinsics.areEqual(this.kernel, deviceInfo.kernel) && Intrinsics.areEqual(this.region, deviceInfo.region) && Intrinsics.areEqual(this.slot, deviceInfo.slot) && Intrinsics.areEqual(this.fingerprint, deviceInfo.fingerprint) && this.locked == deviceInfo.locked && this.green == deviceInfo.green && this.bootCompleted == deviceInfo.bootCompleted && Intrinsics.areEqual(this.bootReason, deviceInfo.bootReason) && Intrinsics.areEqual(this.snapshotMergeStatus, deviceInfo.snapshotMergeStatus) && this.unlocked == deviceInfo.unlocked && Intrinsics.areEqual(this.reportedName, deviceInfo.reportedName) && this.pageSize == deviceInfo.pageSize && Intrinsics.areEqual(this.cachedVersion, deviceInfo.cachedVersion) && Intrinsics.areEqual(this.securityPatch, deviceInfo.securityPatch) && Intrinsics.areEqual(this.buildDateUtc, deviceInfo.buildDateUtc) && Intrinsics.areEqual(this.partitionDates, deviceInfo.partitionDates) && Intrinsics.areEqual(this.androidRelease, deviceInfo.androidRelease) && Intrinsics.areEqual(this.firmwareMarket, deviceInfo.firmwareMarket) && Intrinsics.areEqual(this.superBytes, deviceInfo.superBytes) && Intrinsics.areEqual(this.oem, deviceInfo.oem) && Intrinsics.areEqual(this.modelCode, deviceInfo.modelCode) && Intrinsics.areEqual(this.hardwareVersion, deviceInfo.hardwareVersion) && Intrinsics.areEqual(this.oemName, deviceInfo.oemName) && Intrinsics.areEqual(this.vbmetaDeviceState, deviceInfo.vbmetaDeviceState) && Intrinsics.areEqual(this.satelliteSupport, deviceInfo.satelliteSupport) && Intrinsics.areEqual(this.cameraCountryCode, deviceInfo.cameraCountryCode) && this.sdkInt == deviceInfo.sdkInt && Intrinsics.areEqual(this.vivoOverseas, deviceInfo.vivoOverseas) && Intrinsics.areEqual(this.mtkMd1Status, deviceInfo.mtkMd1Status) && Intrinsics.areEqual(this.baseband, deviceInfo.baseband) && Intrinsics.areEqual(this.bootHardware, deviceInfo.bootHardware) && Intrinsics.areEqual(this.simOperatorNumeric, deviceInfo.simOperatorNumeric) && Intrinsics.areEqual(this.otaOverlayParts, deviceInfo.otaOverlayParts) && Intrinsics.areEqual(this.vivoSysUVersion, deviceInfo.vivoSysUVersion) && this.vivoCnCameraInstalled == deviceInfo.vivoCnCameraInstalled && this.vivoRfAolMipc == deviceInfo.vivoRfAolMipc && Intrinsics.areEqual(this.vivoRfApSmart5gDisabled, deviceInfo.vivoRfApSmart5gDisabled) && Intrinsics.areEqual(this.vivoGnssTier1LiveReady, deviceInfo.vivoGnssTier1LiveReady) && Intrinsics.areEqual(this.vivoGnssV3SystemReady, deviceInfo.vivoGnssV3SystemReady) && Intrinsics.areEqual(this.vivoZaloAudioOptimized, deviceInfo.vivoZaloAudioOptimized) && this.vivoTelecomVideoSpeakerProp == deviceInfo.vivoTelecomVideoSpeakerProp;
    }

    public final boolean getHasLiveMtkModem() {
        boolean zHasValidBasebandVersion = DeviceKt.hasValidBasebandVersion(this.baseband);
        String string = StringsKt.trim(this.mtkMd1Status).toString();
        if (string.length() > 0) {
            return string.equalsIgnoreCase("ready") && zHasValidBasebandVersion;
        }
        return zHasValidBasebandVersion;
    }

    public final boolean getHasMtkSatelliteGpsRisk() {
        Regex regex = DeviceIdentityResolver.GETPROP_LINE_REGEX;
        boolean zIsVivo = isVivo();
        String str = this.modelCode;
        String str2 = this.satelliteSupport;
        String str3 = this.bootHardware;
        ErrorCode$EnumUnboxingLocalUtility.m(str, str2, str3);
        if (!DeviceIdentityResolver.hasVivoSatellite(str, str2, zIsVivo)) {
            return false;
        }
        String strNormalizeModelCode = DeviceIdentityResolver.normalizeModelCode(str);
        if (DeviceIdentityResolver.qcomVivoSatelliteModels.contains(strNormalizeModelCode)) {
            return false;
        }
        return DeviceIdentityResolver.mtkVivoSatelliteModels.contains(strNormalizeModelCode) || StringsKt__StringsJVMKt.startsWith(StringsKt.trim(str3).toString(), "mt", true);
    }

    public final String getOtherSlot() {
        String str = this.slot;
        if (Intrinsics.areEqual(str, "A")) {
            return "B";
        }
        return Intrinsics.areEqual(str, "B") ? "A" : "?";
    }

    public final List getSourceIdentity() {
        return UnsignedKt.listOf((Object[]) new String[]{this.projectId, this.fingerprint, this.version, this.kernel, this.slot, this.vivoOverseas, String.valueOf(this.sdkInt)});
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.partitionDates.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.pageSize, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.projectId), 31, this.version), 31, this.kernel), 31, this.region), 31, this.slot), 31, this.fingerprint), 31, this.locked), 31, this.green), 31, this.bootCompleted), 31, this.bootReason), 31, this.snapshotMergeStatus), 31, this.unlocked), 31, this.reportedName), 31), 31, this.cachedVersion), 31, this.securityPatch), 31, this.buildDateUtc)) * 31, 31, this.androidRelease), 31, this.firmwareMarket);
        Long l = this.superBytes;
        int iM2 = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.sdkInt, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iM + (l == null ? 0 : l.hashCode())) * 31, 31, this.oem), 31, this.modelCode), 31, this.hardwareVersion), 31, this.oemName), 31, this.vbmetaDeviceState), 31, this.satelliteSupport), 31, this.cameraCountryCode), 31), 31, this.vivoOverseas), 31, this.mtkMd1Status), 31, this.baseband), 31, this.bootHardware), 31, this.simOperatorNumeric), 31, this.otaOverlayParts), 31, this.vivoSysUVersion), 31, this.vivoCnCameraInstalled), 31, this.vivoRfAolMipc);
        Boolean bool = this.vivoRfApSmart5gDisabled;
        int iHashCode = (iM2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.vivoGnssTier1LiveReady;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.vivoGnssV3SystemReady;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.vivoZaloAudioOptimized;
        return Boolean.hashCode(this.vivoTelecomVideoSpeakerProp) + ((iHashCode3 + (bool4 != null ? bool4.hashCode() : 0)) * 31);
    }

    public final boolean isVivo() {
        return Intrinsics.areEqual(this.oem, "vivo");
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("DeviceInfo(name=", this.name, ", projectId=", this.projectId, ", version=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.version, ", kernel=", this.kernel, ", region=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.region, ", slot=", this.slot, ", fingerprint=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.fingerprint, ", locked=", this.locked, ", green=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.green, ", bootCompleted=", this.bootCompleted, ", bootReason=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.bootReason, ", snapshotMergeStatus=", this.snapshotMergeStatus, ", unlocked=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.unlocked, ", reportedName=", this.reportedName, ", pageSize=");
        sbM3m.append(this.pageSize);
        sbM3m.append(", cachedVersion=");
        sbM3m.append(this.cachedVersion);
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, ", securityPatch=", this.securityPatch, ", buildDateUtc=", this.buildDateUtc);
        sbM3m.append(", partitionDates=");
        sbM3m.append(this.partitionDates);
        sbM3m.append(", androidRelease=");
        sbM3m.append(this.androidRelease);
        sbM3m.append(", firmwareMarket=");
        sbM3m.append(this.firmwareMarket);
        sbM3m.append(", superBytes=");
        sbM3m.append(this.superBytes);
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, ", oem=", this.oem, ", modelCode=", this.modelCode);
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, ", hardwareVersion=", this.hardwareVersion, ", oemName=", this.oemName);
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, ", vbmetaDeviceState=", this.vbmetaDeviceState, ", satelliteSupport=", this.satelliteSupport);
        sbM3m.append(", cameraCountryCode=");
        sbM3m.append(this.cameraCountryCode);
        sbM3m.append(", sdkInt=");
        sbM3m.append(this.sdkInt);
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, ", vivoOverseas=", this.vivoOverseas, ", mtkMd1Status=", this.mtkMd1Status);
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, ", baseband=", this.baseband, ", bootHardware=", this.bootHardware);
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, ", simOperatorNumeric=", this.simOperatorNumeric, ", otaOverlayParts=", this.otaOverlayParts);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", vivoSysUVersion=", this.vivoSysUVersion, ", vivoCnCameraInstalled=", this.vivoCnCameraInstalled);
        sbM3m.append(", vivoRfAolMipc=");
        sbM3m.append(this.vivoRfAolMipc);
        sbM3m.append(", vivoRfApSmart5gDisabled=");
        sbM3m.append(this.vivoRfApSmart5gDisabled);
        sbM3m.append(", vivoGnssTier1LiveReady=");
        sbM3m.append(this.vivoGnssTier1LiveReady);
        sbM3m.append(", vivoGnssV3SystemReady=");
        sbM3m.append(this.vivoGnssV3SystemReady);
        sbM3m.append(", vivoZaloAudioOptimized=");
        sbM3m.append(this.vivoZaloAudioOptimized);
        sbM3m.append(", vivoTelecomVideoSpeakerProp=");
        sbM3m.append(this.vivoTelecomVideoSpeakerProp);
        sbM3m.append(")");
        return sbM3m.toString();
    }

    public DeviceInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2, boolean z3, String str8, String str9, boolean z4, String str10, long j, String str11, String str12, String str13, Map map, String str14, String str15, Long l, String str16, String str17, String str18, String str19, String str20, String str21, String str22, int i, String str23, String str24, String str25, String str26, String str27, String str28, String str29, boolean z5, boolean z6, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, boolean z7) {
        str4.getClass();
        str8.getClass();
        str9.getClass();
        str11.getClass();
        str13.getClass();
        map.getClass();
        str15.getClass();
        str18.getClass();
        str19.getClass();
        str20.getClass();
        str21.getClass();
        str22.getClass();
        str23.getClass();
        str24.getClass();
        str25.getClass();
        str26.getClass();
        str27.getClass();
        str28.getClass();
        str29.getClass();
        this.name = str;
        this.projectId = str2;
        this.version = str3;
        this.kernel = str4;
        this.region = str5;
        this.slot = str6;
        this.fingerprint = str7;
        this.locked = z;
        this.green = z2;
        this.bootCompleted = z3;
        this.bootReason = str8;
        this.snapshotMergeStatus = str9;
        this.unlocked = z4;
        this.reportedName = str10;
        this.pageSize = j;
        this.cachedVersion = str11;
        this.securityPatch = str12;
        this.buildDateUtc = str13;
        this.partitionDates = map;
        this.androidRelease = str14;
        this.firmwareMarket = str15;
        this.superBytes = l;
        this.oem = str16;
        this.modelCode = str17;
        this.hardwareVersion = str18;
        this.oemName = str19;
        this.vbmetaDeviceState = str20;
        this.satelliteSupport = str21;
        this.cameraCountryCode = str22;
        this.sdkInt = i;
        this.vivoOverseas = str23;
        this.mtkMd1Status = str24;
        this.baseband = str25;
        this.bootHardware = str26;
        this.simOperatorNumeric = str27;
        this.otaOverlayParts = str28;
        this.vivoSysUVersion = str29;
        this.vivoCnCameraInstalled = z5;
        this.vivoRfAolMipc = z6;
        this.vivoRfApSmart5gDisabled = bool;
        this.vivoGnssTier1LiveReady = bool2;
        this.vivoGnssV3SystemReady = bool3;
        this.vivoZaloAudioOptimized = bool4;
        this.vivoTelecomVideoSpeakerProp = z7;
    }
}
