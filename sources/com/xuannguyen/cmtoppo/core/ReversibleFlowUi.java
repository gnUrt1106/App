package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.core.os.BundleKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.DeviceInfo;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ReversibleFlowUi {
    public static final ReversibleFlowUi Idle = BundleKt.create$app(RfMode.Vn, "", "", false, false, CnCameraMode.Install, null, ZaloAudioMode.Apply, null, "VN", "");
    public CnCameraMode cnCameraMode;
    public CnCameraMode committedCnCameraMode;
    public String committedRfRawMode;
    public ZaloAudioMode committedZaloAudioMode;
    public String rawRfBomVariant;
    public boolean rawRfN41FallbackApplied;
    public boolean rawRfNoRebootRequired;
    public RfMode rfMode;
    public String targetMarket;
    public String targetOem;
    public ZaloAudioMode zaloAudioMode;

    public static /* synthetic */ ReversibleFlowUi withRf$default(ReversibleFlowUi reversibleFlowUi, RfMode rfMode, int i) {
        if ((i & 1) != 0) {
            rfMode = reversibleFlowUi.rfMode;
        }
        return reversibleFlowUi.withRf(rfMode, (i & 2) != 0 ? reversibleFlowUi.committedRfRawMode : "", (i & 4) != 0 ? reversibleFlowUi.rawRfBomVariant : "", (i & 8) != 0 ? reversibleFlowUi.rawRfN41FallbackApplied : false, (i & 16) != 0 ? reversibleFlowUi.rawRfNoRebootRequired : false);
    }

    public static ReversibleFlowUi withRfWire$default(ReversibleFlowUi reversibleFlowUi, String str, int i) {
        String str2 = (i & 2) != 0 ? reversibleFlowUi.committedRfRawMode : "";
        String str3 = reversibleFlowUi.rawRfBomVariant;
        boolean z = reversibleFlowUi.rawRfN41FallbackApplied;
        boolean z2 = reversibleFlowUi.rawRfNoRebootRequired;
        reversibleFlowUi.getClass();
        str3.getClass();
        SimUpgrade simUpgrade = RfMode.Companion;
        RfMode rfMode = RfMode.Vn;
        simUpgrade.getClass();
        RfMode rfModeM669fromWire = SimUpgrade.m669fromWire(str);
        return reversibleFlowUi.withRf(rfModeM669fromWire == null ? rfMode : rfModeM669fromWire, str2, str3, z, z2);
    }

    public final ReversibleFlowCopy copyFor(DeviceInfo deviceInfo, RomProfile romProfile) {
        romProfile.getClass();
        FlowDirection flowDirectionDirectionFor = directionFor(deviceInfo, romProfile);
        boolean z = flowDirectionDirectionFor == FlowDirection.RestoreStock;
        if (romProfile.getVivoRfUpgrade()) {
            Map map = ReversibleFlowSession.BUILTIN_BOM_CAL_PLANS;
            if (SimUpgrade.isDeepGnssFlow(romProfile)) {
                return z ? new ReversibleFlowCopy(flowDirectionDirectionFor, R.string.ue_vivo_gnss_deep_revert_pill, R.string.ue_vivo_gnss_deep_revert_confirm_desc, R.string.ue_vivo_gnss_deep_revert_confirm_method_keep, R.string.ue_vivo_gnss_deep_revert_action_start, R.string.ue_vivo_gnss_deep_revert_stage_1_title, R.string.ue_vivo_gnss_deep_revert_stage_1_sub, R.string.ue_vivo_gnss_deep_revert_done_hero_recorded, R.string.ue_vivo_gnss_deep_revert_done_await_reboot_title, R.string.ue_vivo_gnss_deep_revert_done_await_reboot_body, R.string.ue_vivo_gnss_deep_revert_done_booted_title, R.string.ue_vivo_gnss_deep_revert_done_booted_body) : new ReversibleFlowCopy(flowDirectionDirectionFor, R.string.ue_vivo_gnss_deep_pill, R.string.ue_vivo_gnss_deep_confirm_desc, R.string.ue_vivo_gnss_deep_confirm_method_keep, R.string.ue_vivo_gnss_deep_action_start, R.string.ue_vivo_gnss_deep_stage_1_title, R.string.ue_vivo_gnss_deep_stage_1_sub, R.string.ue_vivo_gnss_deep_done_hero_recorded, R.string.ue_vivo_gnss_deep_done_await_reboot_title, R.string.ue_vivo_gnss_deep_done_await_reboot_body, R.string.ue_vivo_gnss_deep_done_booted_title, R.string.ue_vivo_gnss_deep_done_booted_body);
            }
        }
        if (romProfile.getVivoRfUpgrade()) {
            if (z) {
                return new ReversibleFlowCopy(flowDirectionDirectionFor, R.string.ue_vivo_rf_revert_pill, R.string.ue_vivo_rf_revert_confirm_desc, R.string.ue_vivo_rf_revert_confirm_method_keep, R.string.ue_vivo_rf_revert_action_start, R.string.ue_vivo_rf_revert_stage_1_title, R.string.ue_vivo_rf_revert_stage_1_sub, R.string.ue_vivo_rf_revert_done_hero_recorded, R.string.ue_vivo_rf_revert_done_keep_await_reboot_title, R.string.ue_vivo_rf_revert_done_keep_await_reboot_body, R.string.ue_vivo_rf_revert_done_booted_title, R.string.ue_vivo_rf_revert_done_booted_body);
            }
            boolean zSanitizedRfNoRebootRequired = sanitizedRfNoRebootRequired(romProfile);
            return new ReversibleFlowCopy(flowDirectionDirectionFor, R.string.ue_vivo_rf_pill, R.string.ue_vivo_rf_confirm_desc, R.string.ue_vivo_rf_confirm_method_keep, R.string.ue_vivo_rf_action_start, R.string.ue_vivo_rf_stage_1_title, R.string.ue_vivo_rf_stage_1_sub, R.string.ue_vivo_rf_done_hero_recorded, R.string.ue_vivo_rf_done_keep_await_reboot_title, R.string.ue_vivo_rf_done_keep_await_reboot_body, zSanitizedRfNoRebootRequired ? R.string.ue_vivo_rf_done_no_reboot_title : R.string.ue_vivo_rf_done_booted_title, zSanitizedRfNoRebootRequired ? R.string.ue_vivo_rf_done_no_reboot_body : R.string.ue_vivo_rf_done_booted_body);
        }
        if (romProfile.getVivoCnCamera()) {
            return z ? new ReversibleFlowCopy(flowDirectionDirectionFor, R.string.ue_vivo_cn_camera_rollback_pill, R.string.ue_vivo_cn_camera_rollback_confirm_desc, R.string.ue_vivo_cn_camera_rollback_confirm_method_keep, R.string.ue_vivo_cn_camera_action_rollback_start, R.string.ue_vivo_cn_camera_rollback_stage_1_title, R.string.ue_vivo_cn_camera_rollback_stage_1_sub, R.string.ue_vivo_cn_camera_rollback_done_hero_recorded, R.string.ue_vivo_cn_camera_rollback_done_keep_await_reboot_title, R.string.ue_vivo_cn_camera_rollback_done_keep_await_reboot_body, R.string.ue_vivo_cn_camera_rollback_done_title, R.string.ue_vivo_cn_camera_rollback_done_body) : new ReversibleFlowCopy(flowDirectionDirectionFor, R.string.ue_vivo_cn_camera_pill, R.string.ue_vivo_cn_camera_confirm_desc, R.string.ue_vivo_cn_camera_confirm_method_keep, R.string.ue_vivo_cn_camera_action_start, R.string.ue_vivo_cn_camera_stage_1_title, R.string.ue_vivo_cn_camera_stage_1_sub, R.string.ue_vivo_cn_camera_done_hero_recorded, R.string.ue_vivo_cn_camera_done_keep_await_reboot_title, R.string.ue_vivo_cn_camera_done_keep_await_reboot_body, R.string.ue_vivo_cn_camera_done_booted_title, R.string.ue_vivo_cn_camera_done_booted_body);
        }
        if (romProfile.getVivoZaloAudio()) {
            return z ? new ReversibleFlowCopy(flowDirectionDirectionFor, R.string.ue_vivo_zalo_audio_revert_pill, R.string.ue_vivo_zalo_audio_revert_confirm_desc, R.string.ue_vivo_zalo_audio_revert_confirm_method_keep, R.string.ue_vivo_zalo_audio_action_revert_start, R.string.ue_vivo_zalo_audio_revert_stage_1_title, R.string.ue_vivo_zalo_audio_revert_stage_1_sub, R.string.ue_vivo_zalo_audio_revert_done_hero_recorded, R.string.ue_vivo_zalo_audio_revert_done_await_reboot_title, R.string.ue_vivo_zalo_audio_revert_done_await_reboot_body, R.string.ue_vivo_zalo_audio_revert_verified_title, R.string.ue_vivo_zalo_audio_revert_verified_body) : new ReversibleFlowCopy(flowDirectionDirectionFor, R.string.ue_vivo_zalo_audio_pill, R.string.ue_vivo_zalo_audio_confirm_desc, R.string.ue_vivo_zalo_audio_confirm_method_keep, R.string.ue_vivo_zalo_audio_action_start, R.string.ue_vivo_zalo_audio_stage_1_title, R.string.ue_vivo_zalo_audio_stage_1_sub, R.string.ue_vivo_zalo_audio_done_hero_recorded, R.string.ue_vivo_zalo_audio_done_await_reboot_title, R.string.ue_vivo_zalo_audio_done_await_reboot_body, R.string.ue_vivo_zalo_audio_done_verified_title, R.string.ue_vivo_zalo_audio_done_verified_body);
        }
        return null;
    }

    public final FlowDirection directionFor(DeviceInfo deviceInfo, RomProfile romProfile) {
        romProfile.getClass();
        if (romProfile.getVivoRfUpgrade()) {
            String str = this.committedRfRawMode;
            return (str.equals("revert") || (StringsKt.isBlank(str) && this.rfMode == RfMode.Revert)) ? FlowDirection.RestoreStock : FlowDirection.Optimize;
        }
        if (romProfile.getVivoCnCamera()) {
            CnCameraMode cnCameraMode = this.committedCnCameraMode;
            if (cnCameraMode == null) {
                cnCameraMode = this.cnCameraMode;
            }
            return cnCameraMode == CnCameraMode.Rollback ? FlowDirection.RestoreStock : FlowDirection.Optimize;
        }
        if (!romProfile.getVivoZaloAudio()) {
            return FlowDirection.Optimize;
        }
        ZaloAudioMode zaloAudioMode = this.committedZaloAudioMode;
        return (zaloAudioMode == null ? (deviceInfo == null || Intrinsics.areEqual(deviceInfo.vivoZaloAudioOptimized, Boolean.TRUE)) && this.zaloAudioMode == ZaloAudioMode.Revert : zaloAudioMode == ZaloAudioMode.Revert) ? FlowDirection.RestoreStock : FlowDirection.Optimize;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReversibleFlowUi)) {
            return false;
        }
        ReversibleFlowUi reversibleFlowUi = (ReversibleFlowUi) obj;
        return this.rfMode == reversibleFlowUi.rfMode && this.committedRfRawMode.equals(reversibleFlowUi.committedRfRawMode) && Intrinsics.areEqual(this.rawRfBomVariant, reversibleFlowUi.rawRfBomVariant) && this.rawRfN41FallbackApplied == reversibleFlowUi.rawRfN41FallbackApplied && this.rawRfNoRebootRequired == reversibleFlowUi.rawRfNoRebootRequired && this.cnCameraMode == reversibleFlowUi.cnCameraMode && this.committedCnCameraMode == reversibleFlowUi.committedCnCameraMode && this.zaloAudioMode == reversibleFlowUi.zaloAudioMode && this.committedZaloAudioMode == reversibleFlowUi.committedZaloAudioMode && this.targetMarket.equals(reversibleFlowUi.targetMarket) && Intrinsics.areEqual(this.targetOem, reversibleFlowUi.targetOem);
    }

    public final boolean getZaloAudioRevert() {
        return this.zaloAudioMode == ZaloAudioMode.Revert;
    }

    public final int hashCode() {
        int iHashCode = (this.cnCameraMode.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.rfMode.hashCode() * 31, 31, this.committedRfRawMode), 31, this.rawRfBomVariant), 31, this.rawRfN41FallbackApplied), 31, this.rawRfNoRebootRequired)) * 31;
        CnCameraMode cnCameraMode = this.committedCnCameraMode;
        int iHashCode2 = (this.zaloAudioMode.hashCode() + ((iHashCode + (cnCameraMode != null ? cnCameraMode.hashCode() : 0)) * 31)) * 31;
        ZaloAudioMode zaloAudioMode = this.committedZaloAudioMode;
        return this.targetOem.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode2 + (zaloAudioMode != null ? zaloAudioMode.hashCode() : 0)) * 31, 31, this.targetMarket);
    }

    public final boolean isStockRestore(DeviceInfo deviceInfo, RomProfile romProfile) {
        romProfile.getClass();
        return directionFor(deviceInfo, romProfile) == FlowDirection.RestoreStock;
    }

    public final RfOptimizationBadges rfOptimizationBadges(RomProfile romProfile) {
        boolean z = this.rawRfN41FallbackApplied;
        String str = this.rawRfBomVariant;
        romProfile.getClass();
        if (isStockRestore(null, romProfile) || (StringsKt.isBlank(str) && !z)) {
            return null;
        }
        RfOptimizationBadges rfOptimizationBadges = new RfOptimizationBadges();
        rfOptimizationBadges.bomVariant = str;
        rfOptimizationBadges.n41FallbackApplied = z;
        VarHandle.storeStoreFence();
        return rfOptimizationBadges;
    }

    public final boolean sanitizedRfNoRebootRequired(RomProfile romProfile) {
        romProfile.getClass();
        if (!romProfile.getVivoRfUpgrade() || isStockRestore(null, romProfile)) {
            return false;
        }
        Map map = ReversibleFlowSession.BUILTIN_BOM_CAL_PLANS;
        return !SimUpgrade.isDeepGnssFlow(romProfile) && this.rawRfNoRebootRequired;
    }

    public final String toString() {
        String str = this.rfMode.wire;
        String str2 = this.committedRfRawMode;
        boolean z = this.rawRfNoRebootRequired;
        String str3 = this.cnCameraMode.wire;
        CnCameraMode cnCameraMode = this.committedCnCameraMode;
        String str4 = cnCameraMode != null ? cnCameraMode.wire : null;
        if (str4 == null) {
            str4 = "";
        }
        String str5 = this.zaloAudioMode.wire;
        ZaloAudioMode zaloAudioMode = this.committedZaloAudioMode;
        String str6 = zaloAudioMode != null ? zaloAudioMode.wire : null;
        String str7 = str6 != null ? str6 : "";
        String str8 = this.targetMarket;
        String str9 = this.targetOem;
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("ReversibleFlowUi(rf=", str, "/", str2, "/noReboot=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, z, ", cnCam=", str3, "/");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str4, ", zalo=", str5, "/");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str7, ", market=", str8, "/");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str9, ")");
    }

    public final ReversibleFlowUi withCnCamera(CnCameraMode cnCameraMode, CnCameraMode cnCameraMode2) {
        cnCameraMode.getClass();
        return BundleKt.create$app(this.rfMode, this.committedRfRawMode, this.rawRfBomVariant, this.rawRfN41FallbackApplied, this.rawRfNoRebootRequired, cnCameraMode, cnCameraMode2, this.zaloAudioMode, this.committedZaloAudioMode, this.targetMarket, this.targetOem);
    }

    public final ReversibleFlowUi withMarket(String str, String str2) {
        str.getClass();
        str2.getClass();
        return BundleKt.create$app(this.rfMode, this.committedRfRawMode, this.rawRfBomVariant, this.rawRfN41FallbackApplied, this.rawRfNoRebootRequired, this.cnCameraMode, this.committedCnCameraMode, this.zaloAudioMode, this.committedZaloAudioMode, str, str2);
    }

    public final ReversibleFlowUi withRf(RfMode rfMode, String str, String str2, boolean z, boolean z2) {
        rfMode.getClass();
        str.getClass();
        str2.getClass();
        return BundleKt.create$app(rfMode, str, str2, z, z2, this.cnCameraMode, this.committedCnCameraMode, this.zaloAudioMode, this.committedZaloAudioMode, this.targetMarket, this.targetOem);
    }

    public final ReversibleFlowUi withZaloAudio(ZaloAudioMode zaloAudioMode, ZaloAudioMode zaloAudioMode2) {
        zaloAudioMode.getClass();
        return BundleKt.create$app(this.rfMode, this.committedRfRawMode, this.rawRfBomVariant, this.rawRfN41FallbackApplied, this.rawRfNoRebootRequired, this.cnCameraMode, this.committedCnCameraMode, zaloAudioMode, zaloAudioMode2, this.targetMarket, this.targetOem);
    }
}
