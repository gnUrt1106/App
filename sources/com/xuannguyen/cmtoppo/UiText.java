package com.xuannguyen.cmtoppo;

import android.content.Context;
import android.content.res.Resources;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.devsync.app.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.IllegalFormatException;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UiText {
    public final List args;
    public final String raw;
    public final int resource;
    public final Map translations;

    public /* synthetic */ UiText(int i, List list, String str, int i2) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? EmptyList.INSTANCE : list, (i2 & 4) != 0 ? "" : str, EmptyMap.INSTANCE);
    }

    public static UiText copy$default(UiText uiText, int i, List list, String str, Map map, int i2) {
        if ((i2 & 1) != 0) {
            i = uiText.resource;
        }
        if ((i2 & 2) != 0) {
            list = uiText.args;
        }
        if ((i2 & 4) != 0) {
            str = uiText.raw;
        }
        if ((i2 & 8) != 0) {
            map = uiText.translations;
        }
        uiText.getClass();
        list.getClass();
        str.getClass();
        map.getClass();
        return new UiText(i, list, str, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UiText)) {
            return false;
        }
        UiText uiText = (UiText) obj;
        return this.resource == uiText.resource && Intrinsics.areEqual(this.args, uiText.args) && Intrinsics.areEqual(this.raw, uiText.raw) && Intrinsics.areEqual(this.translations, uiText.translations);
    }

    public final ErrorKind getKind() {
        int i = this.resource;
        if (i == R.string.error_art_restart) {
            return ErrorKind.ManualRestart;
        }
        if (i == R.string.error_art_interrupted || i == R.string.error_root_resume_pending) {
            return ErrorKind.Compatibility;
        }
        if (i == R.string.error_art_changed || i == R.string.error_source_radio_changed || i == R.string.error_source_inventory || i == R.string.error_session_source_changed) {
            return ErrorKind.Compatibility;
        }
        if (i == R.string.keep_secondary_user_unsupported || i == R.string.keep_secondary_user_needs_check || i == R.string.keep_system_space_prepared || i == R.string.keep_system_space_prepare_failed || i == R.string.keep_system_space_identity_failed) {
            return ErrorKind.Compatibility;
        }
        if (i == R.string.error_pending_recovery) {
            return ErrorKind.Snapshot;
        }
        if (i == R.string.error_root_timeout || i == R.string.error_root_timeout_restarting || i == R.string.error_root_restart_required || i == R.string.error_root_supervisor_failed || i == R.string.vivo_error_cap_sys_admin || i == R.string.vivo_error_carrier_boot_locked || i == R.string.vivo_error_n6root_pkl) {
            return ErrorKind.RootRestart;
        }
        if (i == R.string.error_root_probe_unconfirmed) {
            return ErrorKind.Generic;
        }
        if (i == R.string.status_battery_low || i == R.string.error_battery_required || i == R.string.status_battery_minimum_low || i == R.string.error_battery_minimum) {
            return ErrorKind.Battery;
        }
        if (i == R.string.error_import_storage || i == R.string.error_copy_storage || i == R.string.error_download_storage || i == R.string.error_extract_storage || i == R.string.error_storage_changed) {
            return ErrorKind.Storage;
        }
        if (i == R.string.preparation_canceled) {
            return ErrorKind.Cancelled;
        }
        if (i == R.string.error_network_help || i == R.string.payment_check_failed || i == R.string.error_download_http_retry || i == R.string.error_download_cut || i == R.string.error_key_network) {
            return ErrorKind.Network;
        }
        if (i == R.string.error_root_profile_rejected || i == R.string.error_kernel_unsupported || i == R.string.error_device_mismatch || i == R.string.error_rom_download_device || i == R.string.error_zip_unsupported) {
            return ErrorKind.Compatibility;
        }
        if (i == R.string.error_zip_entries || i == R.string.error_zip_profile || i == R.string.error_manifest_missing || i == R.string.error_manifest_size || i == R.string.error_manifest_mismatch || i == R.string.error_image_size || i == R.string.error_image_limit || i == R.string.error_image_truncated || i == R.string.error_image_hash || i == R.string.error_image_save || i == R.string.error_zip_hash || i == R.string.error_zip_size || i == R.string.error_download_zip_size || i == R.string.error_download_hash || i == R.string.error_download_excess || i == R.string.error_download_size || i == R.string.error_zip_large || i == R.string.error_zip_truncated || i == R.string.error_zip_open || i == R.string.error_rom_unreadable) {
            return ErrorKind.Zip;
        }
        if (i == R.string.error_cleanup_missing || i == R.string.error_cleanup_refused || i == R.string.error_cleanup_helper || i == R.string.error_cleanup_unsupported || i == R.string.error_cleanup_plan || i == R.string.error_cleanup_recheck || i == R.string.sim_ota_help || i == R.string.x9u_error_snapshot_active || i == R.string.x9u_error_cow_overlap) {
            return ErrorKind.Snapshot;
        }
        if (i == R.string.sim_storage_required || i == R.string.error_private_cache || i == R.string.x9u_error_metadata_space) {
            return ErrorKind.Storage;
        }
        if (i == R.string.x9u_error_gpt_layout || i == R.string.x9u_error_device_guard || i == R.string.x9u_error_ram_quiesce || i == R.string.x9u_error_hybridswap_busy || i == R.string.x9u_error_session_state || i == R.string.vivo_error_target_oem_invalid || i == R.string.vivo_error_target_oem_unchanged || i == R.string.vivo_error_reserved_invalid || i == R.string.vivo_error_local_prop_invalid || i == R.string.vivo_error_local_prop_encrypted || i == R.string.vivo_error_device_guard || i == R.string.vivo_error_arb_blocked || i == R.string.vivo_error_arb_confirm_required || i == R.string.vivo_error_sat_gps_confirm_required || i == R.string.vivo_error_factory_global_revert) {
            return ErrorKind.Compatibility;
        }
        if (i == R.string.vivo_error_engine_busy) {
            return ErrorKind.Snapshot;
        }
        if (i == R.string.vivo_error_storage) {
            return ErrorKind.Storage;
        }
        if (i == R.string.vivo_error_package_integrity || i == R.string.vivo_error_target_slot_verify) {
            return ErrorKind.Zip;
        }
        if (i == R.string.download_failed_detail) {
            Object objFirstOrNull = CollectionsKt.firstOrNull(this.args);
            UiText uiText = objFirstOrNull instanceof UiText ? (UiText) objFirstOrNull : null;
            return uiText != null ? uiText.getKind() : ErrorKind.Generic;
        }
        Regex regex = UiTextKt.superSizeLine;
        String str = this.raw;
        str.getClass();
        if (StringsKt.contains(str, "CMT_ROOT_REBOOT_WRITE_PENDING", false) || StringsKt.contains(str, "ART preparation interrupted", false)) {
            return ErrorKind.Compatibility;
        }
        if (StringsKt.contains(str, "CMT_ERROR=ART_RESTORE_WAIT", false)) {
            return ErrorKind.ManualRestart;
        }
        if (StringsKt.contains(str, "CMT_USERS_", false) || StringsKt.contains(str, "ART hybrid capability changed", false) || StringsKt.contains(str, "ART setup capability changed", false) || StringsKt.contains(str, "keep-data trial source MCF", false) || StringsKt.contains(str, "unsupported source partition inventory", false)) {
            return ErrorKind.Compatibility;
        }
        if (StringsKt.contains(str, "pending recovery command", false)) {
            return ErrorKind.Snapshot;
        }
        if (StringsKt.contains(str, "CMT_ROOT_PROFILE_REJECTED", false)) {
            return ErrorKind.Compatibility;
        }
        if (StringsKt.contains(str, "DeadObjectException", false)) {
            return ErrorKind.Generic;
        }
        if (StringsKt.contains(str, "CMT_ROOT_PROBE_UNCONFIRMED", false) || StringsKt.contains(str, "CMT_ROOT_HEALTH_REBOOT_SENT", false) || StringsKt.contains(str, "CMT_ROOT_HEALTH_BLOCKED", false)) {
            return ErrorKind.Generic;
        }
        if (UiTextKt.rootRecoveryText(str) != null) {
            return ErrorKind.RootRestart;
        }
        if (StringsKt.contains(str, "snapshot", true) || StringsKt.contains(str, "COW", true)) {
            return ErrorKind.Snapshot;
        }
        if (StringsKt.contains(str, "Pin dưới", true) || StringsKt.contains(str, "Cần pin", true) || StringsKt.contains(str, "Battery below", true) || StringsKt.contains(str, "Need battery", true) || StringsKt.contains(str, "battery", true)) {
            return ErrorKind.Battery;
        }
        if (StringsKt.contains(str, "dung lượng", true) || StringsKt.contains(str, "No space left", true) || StringsKt.contains(str, "storage", true) || StringsKt.contains(str, "free space", true)) {
            return ErrorKind.Storage;
        }
        if (StringsKt.contains(str, "Đã hủy chuẩn bị ROM", false) || StringsKt.contains(str, "cancelled", true) || StringsKt.contains(str, "canceled", true)) {
            return ErrorKind.Cancelled;
        }
        return (StringsKt.contains(str, "ZIP", true) || StringsKt.contains(str, "giải nén", true) || StringsKt.contains(str, "extract", true) || StringsKt.contains(str, "unzip", true)) ? ErrorKind.Zip : ErrorKind.Generic;
    }

    public final int hashCode() {
        return this.translations.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.args, Integer.hashCode(this.resource) * 31, 31), 31, this.raw);
    }

    public final boolean isEmpty() {
        return this.resource == 0 && this.raw.length() == 0 && this.translations.isEmpty();
    }

    public final String resolve(Context context) {
        Object objCreateFailure;
        List list = this.args;
        context.getClass();
        String language = context.getResources().getConfiguration().getLocales().get(0).getLanguage();
        Map map = this.translations;
        String str = (String) map.get(language);
        if (str != null) {
            return str;
        }
        String str2 = (String) map.get("en");
        if (str2 != null) {
            return str2;
        }
        String str3 = (String) CollectionsKt.firstOrNull(map.values());
        if (str3 != null) {
            return str3;
        }
        String str4 = this.raw;
        int i = this.resource;
        if (i == 0) {
            return str4;
        }
        try {
            if (list.isEmpty()) {
                String string = context.getString(i);
                string.getClass();
                return string;
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list));
            int i2 = 0;
            for (Object objRemoveSuffix : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    UnsignedKt.throwIndexOverflow();
                    throw null;
                }
                if (objRemoveSuffix instanceof UiText) {
                    objRemoveSuffix = ((UiText) objRemoveSuffix).resolve(context);
                }
                if (i2 == 0 && i == R.string.download_failed_detail && (objRemoveSuffix instanceof String)) {
                    objRemoveSuffix = StringsKt.removeSuffix(StringsKt.trimEnd((String) objRemoveSuffix).toString(), ".");
                }
                arrayList.add(objRemoveSuffix);
                i2 = i3;
            }
            Object[] array = arrayList.toArray(new Object[0]);
            String string2 = context.getString(i, Arrays.copyOf(array, array.length));
            string2.getClass();
            return string2;
        } catch (Resources.NotFoundException unused) {
            return str4;
        } catch (IllegalFormatException unused2) {
            if (i != 0) {
                try {
                    objCreateFailure = context.getString(i);
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
            } else {
                objCreateFailure = null;
            }
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = null;
            }
            String str5 = (String) objCreateFailure;
            if (str5 == null) {
                return str4;
            }
            String str6 = StringsKt.isBlank(str5) ? null : str5;
            return str6 != null ? str6 : str4;
        }
    }

    public final JSONObject toJson(Context context) throws JSONException {
        context.getClass();
        JSONObject jSONObject = new JSONObject();
        int i = this.resource;
        JSONObject jSONObjectPut = jSONObject.put("key", i == 0 ? "" : context.getResources().getResourceEntryName(i));
        List list = this.args;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list));
        for (Object json : list) {
            if (json instanceof UiText) {
                json = ((UiText) json).toJson(context);
            }
            arrayList.add(json);
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("args", new JSONArray((Collection) arrayList)).put("raw", this.raw).put("translations", new JSONObject(this.translations));
        jSONObjectPut2.getClass();
        return jSONObjectPut2;
    }

    public final String toString() {
        return "UiText(resource=" + this.resource + ", args=" + this.args + ", raw=" + this.raw + ", translations=" + this.translations + ")";
    }

    public UiText(int i, List list, String str, Map map) {
        list.getClass();
        str.getClass();
        this.resource = i;
        this.args = list;
        this.raw = str;
        this.translations = map;
    }
}
