package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.PSKKeyManager;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoDeviceNoticeFixResult {
    public final boolean abePatched;
    public final String action;
    public final boolean bootCompleted;
    public final boolean dynApplied;
    public final String dynVerityState;
    public final String error;
    public final boolean flashLocked;
    public final String initMode;
    public final boolean legacyLocalPropWritten;
    public final Boolean notice10011Present;
    public final Boolean notice10012Present;
    public final boolean otaPropsApplied;
    public final Boolean requestRecoveryPresent;
    public final boolean selinuxEnforcing;
    public final String simState;
    public final String slotSuffix;
    public final boolean systemDynMountedErofsRo;
    public final String systemDynPropVersion;
    public final String systemUnlockState;
    public final long uptimeSeconds;
    public final boolean verifiedBootGreen;
    public final List warnings;

    public /* synthetic */ VivoDeviceNoticeFixResult(String str, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, long j, boolean z5, boolean z6, boolean z7, String str4, boolean z8, String str5, Boolean bool, Boolean bool2, Boolean bool3, String str6, boolean z9, String str7, List list, int i) {
        this(str, str2, (i & 4) != 0 ? "" : str3, z, z2, z3, (i & 64) != 0 ? false : z4, (i & 128) != 0 ? -1L : j, (i & PSKKeyManager.MAX_KEY_LENGTH_BYTES) != 0 ? false : z5, (i & 512) != 0 ? false : z6, (i & 1024) != 0 ? false : z7, (i & 2048) != 0 ? "" : str4, (i & 4096) != 0 ? false : z8, (i & 8192) != 0 ? "" : str5, (i & 16384) != 0 ? null : bool, (32768 & i) != 0 ? null : bool2, (65536 & i) != 0 ? null : bool3, (131072 & i) != 0 ? "" : str6, (262144 & i) != 0 ? false : z9, (524288 & i) != 0 ? "" : str7, list, (i & 2097152) == 0 ? "vivo_device_notice_verify_empty" : "");
    }

    public static VivoDeviceNoticeFixResult copy$default(VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult, List list) {
        String str = vivoDeviceNoticeFixResult.action;
        String str2 = vivoDeviceNoticeFixResult.initMode;
        String str3 = vivoDeviceNoticeFixResult.slotSuffix;
        boolean z = vivoDeviceNoticeFixResult.dynApplied;
        boolean z2 = vivoDeviceNoticeFixResult.abePatched;
        boolean z3 = vivoDeviceNoticeFixResult.legacyLocalPropWritten;
        boolean z4 = vivoDeviceNoticeFixResult.bootCompleted;
        long j = vivoDeviceNoticeFixResult.uptimeSeconds;
        boolean z5 = vivoDeviceNoticeFixResult.verifiedBootGreen;
        boolean z6 = vivoDeviceNoticeFixResult.flashLocked;
        boolean z7 = vivoDeviceNoticeFixResult.selinuxEnforcing;
        String str4 = vivoDeviceNoticeFixResult.dynVerityState;
        boolean z8 = vivoDeviceNoticeFixResult.systemDynMountedErofsRo;
        String str5 = vivoDeviceNoticeFixResult.systemDynPropVersion;
        Boolean bool = vivoDeviceNoticeFixResult.notice10011Present;
        Boolean bool2 = vivoDeviceNoticeFixResult.notice10012Present;
        Boolean bool3 = vivoDeviceNoticeFixResult.requestRecoveryPresent;
        String str6 = vivoDeviceNoticeFixResult.systemUnlockState;
        boolean z9 = vivoDeviceNoticeFixResult.otaPropsApplied;
        String str7 = vivoDeviceNoticeFixResult.simState;
        String str8 = vivoDeviceNoticeFixResult.error;
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        return new VivoDeviceNoticeFixResult(str, str2, str3, z, z2, z3, z4, j, z5, z6, z7, str4, z8, str5, bool, bool2, bool3, str6, z9, str7, list, str8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoDeviceNoticeFixResult)) {
            return false;
        }
        VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult = (VivoDeviceNoticeFixResult) obj;
        return Intrinsics.areEqual(this.action, vivoDeviceNoticeFixResult.action) && Intrinsics.areEqual(this.initMode, vivoDeviceNoticeFixResult.initMode) && Intrinsics.areEqual(this.slotSuffix, vivoDeviceNoticeFixResult.slotSuffix) && this.dynApplied == vivoDeviceNoticeFixResult.dynApplied && this.abePatched == vivoDeviceNoticeFixResult.abePatched && this.legacyLocalPropWritten == vivoDeviceNoticeFixResult.legacyLocalPropWritten && this.bootCompleted == vivoDeviceNoticeFixResult.bootCompleted && this.uptimeSeconds == vivoDeviceNoticeFixResult.uptimeSeconds && this.verifiedBootGreen == vivoDeviceNoticeFixResult.verifiedBootGreen && this.flashLocked == vivoDeviceNoticeFixResult.flashLocked && this.selinuxEnforcing == vivoDeviceNoticeFixResult.selinuxEnforcing && Intrinsics.areEqual(this.dynVerityState, vivoDeviceNoticeFixResult.dynVerityState) && this.systemDynMountedErofsRo == vivoDeviceNoticeFixResult.systemDynMountedErofsRo && Intrinsics.areEqual(this.systemDynPropVersion, vivoDeviceNoticeFixResult.systemDynPropVersion) && Intrinsics.areEqual(this.notice10011Present, vivoDeviceNoticeFixResult.notice10011Present) && Intrinsics.areEqual(this.notice10012Present, vivoDeviceNoticeFixResult.notice10012Present) && Intrinsics.areEqual(this.requestRecoveryPresent, vivoDeviceNoticeFixResult.requestRecoveryPresent) && Intrinsics.areEqual(this.systemUnlockState, vivoDeviceNoticeFixResult.systemUnlockState) && this.otaPropsApplied == vivoDeviceNoticeFixResult.otaPropsApplied && Intrinsics.areEqual(this.simState, vivoDeviceNoticeFixResult.simState) && Intrinsics.areEqual(this.warnings, vivoDeviceNoticeFixResult.warnings) && Intrinsics.areEqual(this.error, vivoDeviceNoticeFixResult.error);
    }

    public final boolean getDynVerityEnforcing() {
        return StringsKt__StringsJVMKt.equals(this.dynVerityState, "enforcing");
    }

    public final boolean getLiveApplyPassed() {
        if (!StringsKt.isBlank(this.error)) {
            return false;
        }
        Boolean bool = Boolean.FALSE;
        boolean zAreEqual = Intrinsics.areEqual(this.notice10011Present, bool);
        boolean z = this.dynApplied;
        if ((zAreEqual || (z && !getDynVerityEnforcing())) && Intrinsics.areEqual(this.notice10012Present, bool) && Intrinsics.areEqual(this.requestRecoveryPresent, bool)) {
            return (Intrinsics.areEqual(this.systemUnlockState, "0") || (z && !getDynVerityEnforcing())) && this.otaPropsApplied;
        }
        return false;
    }

    public final boolean getPostBootAllPassed() {
        if (!StringsKt.isBlank(this.error) || !this.bootCompleted || this.uptimeSeconds < 65 || !this.verifiedBootGreen || !this.flashLocked || !this.selinuxEnforcing || !getDynVerityEnforcing() || !this.systemDynMountedErofsRo || StringsKt.isBlank(this.systemDynPropVersion)) {
            return false;
        }
        Boolean bool = Boolean.FALSE;
        return Intrinsics.areEqual(this.notice10011Present, bool) && Intrinsics.areEqual(this.notice10012Present, bool) && Intrinsics.areEqual(this.requestRecoveryPresent, bool) && Intrinsics.areEqual(this.systemUnlockState, "0") && this.otaPropsApplied;
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.uptimeSeconds, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.action.hashCode() * 31, 31, this.initMode), 31, this.slotSuffix), 31, this.dynApplied), 31, this.abePatched), 31, this.legacyLocalPropWritten), 31, this.bootCompleted), 31), 31, this.verifiedBootGreen), 31, this.flashLocked), 31, this.selinuxEnforcing), 31, this.dynVerityState), 31, this.systemDynMountedErofsRo), 31, this.systemDynPropVersion);
        Boolean bool = this.notice10011Present;
        int iHashCode = (iM + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.notice10012Present;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.requestRecoveryPresent;
        return this.error.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.warnings, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode2 + (bool3 != null ? bool3.hashCode() : 0)) * 31, 31, this.systemUnlockState), 31, this.otaPropsApplied), 31, this.simState), 31);
    }

    public final String toJson() throws JSONException {
        JSONObject jSONObjectM = ErrorCode$EnumUnboxingLocalUtility.m(1, "schema");
        String str = this.action;
        JSONObject jSONObjectPut = jSONObjectM.put("action", str).put("initMode", this.initMode).put("slotSuffix", this.slotSuffix).put("dynApplied", this.dynApplied).put("abePatched", this.abePatched).put("legacyLocalPropWritten", this.legacyLocalPropWritten).put("bootCompleted", this.bootCompleted);
        long j = this.uptimeSeconds;
        JSONObject jSONObjectPut2 = jSONObjectPut.put("uptimeSeconds", j).put("uptimeReady", j >= 65).put("verifiedBootGreen", this.verifiedBootGreen).put("flashLocked", this.flashLocked).put("selinuxEnforcing", this.selinuxEnforcing).put("dynVerityState", this.dynVerityState).put("dynVerityEnforcing", getDynVerityEnforcing()).put("systemDynMountedErofsRo", this.systemDynMountedErofsRo).put("systemDynPropVersion", this.systemDynPropVersion);
        Object obj = this.notice10011Present;
        if (obj == null) {
            obj = JSONObject.NULL;
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("notice10011Present", obj);
        Object obj2 = this.notice10012Present;
        if (obj2 == null) {
            obj2 = JSONObject.NULL;
        }
        JSONObject jSONObjectPut4 = jSONObjectPut3.put("notice10012Present", obj2);
        Object obj3 = this.requestRecoveryPresent;
        if (obj3 == null) {
            obj3 = JSONObject.NULL;
        }
        JSONObject jSONObjectPut5 = jSONObjectPut4.put("requestRecoveryPresent", obj3).put("systemUnlockState", this.systemUnlockState).put("otaPropsApplied", this.otaPropsApplied).put("simState", this.simState).put("warnings", new JSONArray((Collection) this.warnings)).put("error", this.error).put("liveApplyPassed", getLiveApplyPassed()).put("postBootAllPassed", getPostBootAllPassed());
        String upperCase = str.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        String string = jSONObjectPut5.put("allPassed", upperCase.equals("APPLY") ? getLiveApplyPassed() : getPostBootAllPassed()).toString();
        string.getClass();
        return string;
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("VivoDeviceNoticeFixResult(action=", this.action, ", initMode=", this.initMode, ", slotSuffix=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.slotSuffix, ", dynApplied=", this.dynApplied, ", abePatched=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.abePatched, ", legacyLocalPropWritten=", this.legacyLocalPropWritten, ", bootCompleted=");
        sbM3m.append(this.bootCompleted);
        sbM3m.append(", uptimeSeconds=");
        sbM3m.append(this.uptimeSeconds);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", verifiedBootGreen=", this.verifiedBootGreen, ", flashLocked=", this.flashLocked);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", selinuxEnforcing=", this.selinuxEnforcing, ", dynVerityState=", this.dynVerityState);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", systemDynMountedErofsRo=", this.systemDynMountedErofsRo, ", systemDynPropVersion=", this.systemDynPropVersion);
        sbM3m.append(", notice10011Present=");
        sbM3m.append(this.notice10011Present);
        sbM3m.append(", notice10012Present=");
        sbM3m.append(this.notice10012Present);
        sbM3m.append(", requestRecoveryPresent=");
        sbM3m.append(this.requestRecoveryPresent);
        sbM3m.append(", systemUnlockState=");
        sbM3m.append(this.systemUnlockState);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", otaPropsApplied=", this.otaPropsApplied, ", simState=", this.simState);
        sbM3m.append(", warnings=");
        sbM3m.append(this.warnings);
        sbM3m.append(", error=");
        sbM3m.append(this.error);
        sbM3m.append(")");
        return sbM3m.toString();
    }

    public VivoDeviceNoticeFixResult(String str, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, long j, boolean z5, boolean z6, boolean z7, String str4, boolean z8, String str5, Boolean bool, Boolean bool2, Boolean bool3, String str6, boolean z9, String str7, List list, String str8) {
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        list.getClass();
        str8.getClass();
        this.action = str;
        this.initMode = str2;
        this.slotSuffix = str3;
        this.dynApplied = z;
        this.abePatched = z2;
        this.legacyLocalPropWritten = z3;
        this.bootCompleted = z4;
        this.uptimeSeconds = j;
        this.verifiedBootGreen = z5;
        this.flashLocked = z6;
        this.selinuxEnforcing = z7;
        this.dynVerityState = str4;
        this.systemDynMountedErofsRo = z8;
        this.systemDynPropVersion = str5;
        this.notice10011Present = bool;
        this.notice10012Present = bool2;
        this.requestRecoveryPresent = bool3;
        this.systemUnlockState = str6;
        this.otaPropsApplied = z9;
        this.simState = str7;
        this.warnings = list;
        this.error = str8;
    }
}
