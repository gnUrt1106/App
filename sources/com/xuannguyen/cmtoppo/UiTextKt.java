package com.xuannguyen.cmtoppo;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.LocaleList;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ErrorReport;
import com.xuannguyen.cmtoppo.core.LedgerQuery;
import com.xuannguyen.cmtoppo.core.PrivateCacheFailure;
import com.xuannguyen.cmtoppo.core.SessionLedger;
import com.xuannguyen.cmtoppo.core.ShellBroker;
import com.xuannguyen.cmtoppo.core.SimPreparation;
import com.xuannguyen.cmtoppo.download.RomDownload;
import com.xuannguyen.cmtoppo.service.KeyGenerationFailure;
import com.xuannguyen.cmtoppo.service.KeyOperationFailure;
import com.xuannguyen.cmtoppo.service.ServiceClient;
import com.xuannguyen.cmtoppo.service.ServiceFailure;
import java.io.EOFException;
import java.io.File;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UnsignedKt;
import kotlin.collections.AbstractCollection;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.collections.ReversedListReadOnly;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import okhttp3.internal.http2.StreamResetException;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class UiTextKt {
    public static final Regex superSizeLine = new Regex("block path=/dev/block/by-name/super valid=1 actual_bytes=(\\d+) expected_bytes=(\\d+)");
    public static final Regex unsupportedUser = new Regex("\\bCMT_USERS_UNSUPPORTED\\b");
    public static final Regex secondaryUserLine = new Regex("(?m)^CMT_USER_PROFILE id=[1-9]\\d* type=(?:android\\.os\\.usertype\\.)?full\\.(?:SECONDARY|GUEST)(?: |$)");
    public static final Regex dormantUser10Line = new Regex("(?m)^CMT_USER_PROFILE id=10 type=(?:android\\.os\\.usertype\\.)?full\\.SECONDARY running=no initialized=no$");

    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    public static final UiText customer(UiText uiText) {
        UiText uiTextRootRecoveryText;
        UiText uiTextCustomer;
        Collection collectionValues;
        Iterator it;
        int length;
        uiText.getClass();
        int i = uiText.resource;
        Map map = uiText.translations;
        List list = uiText.args;
        if (uiText.isEmpty()) {
            return uiText;
        }
        if (!map.isEmpty()) {
            Set setKeySet = map.keySet();
            if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
                collectionValues = map.values();
                if (collectionValues instanceof Collection) {
                }
                it = collectionValues.iterator();
                while (it.hasNext()) {
                    length = ((String) it.next()).length();
                    if (1 <= length) {
                    }
                }
                return UiText.copy$default(uiText, 0, EmptyList.INSTANCE, "", null, 9);
            }
            Iterator it2 = setKeySet.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (!ArraysKt.toSet(new String[]{"vi", "en"}).contains((String) it2.next())) {
                }
            }
            collectionValues = map.values();
            if ((collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                it = collectionValues.iterator();
                while (it.hasNext()) {
                    length = ((String) it.next()).length();
                    if (1 <= length || length >= 513) {
                    }
                }
            }
            return UiText.copy$default(uiText, 0, EmptyList.INSTANCE, "", null, 9);
            return customer(UiText.copy$default(uiText, 0, null, null, EmptyMap.INSTANCE, 7));
        }
        if ((i == 0 || i == R.string.error_generic) && (uiTextRootRecoveryText = rootRecoveryText(uiText.raw)) != null) {
            return uiTextRootRecoveryText;
        }
        String str = null;
        str = null;
        if (i == R.string.report_sent) {
            Object objFirstOrNull = CollectionsKt.firstOrNull(list);
            String str2 = objFirstOrNull instanceof String ? (String) objFirstOrNull : null;
            if (str2 != null) {
                String str3 = ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9]{12,64}", str2) ? str2 : null;
                if (str3 != null) {
                    return text(R.string.report_sent, StringsKt.take(12, str3));
                }
            }
            return text(R.string.customer_report_sent, new Object[0]);
        }
        if (i == R.string.sim_card_network) {
            if (list.size() == 2 && (list.get(0) instanceof Number)) {
                Object obj = list.get(1);
                String str4 = obj instanceof String ? (String) obj : null;
                if (str4 != null && str4.length() <= 64) {
                    for (int i2 = 0; i2 < str4.length(); i2++) {
                        if (!Character.isISOControl(str4.charAt(i2))) {
                        }
                    }
                    return UiText.copy$default(uiText, 0, null, "", null, 11);
                }
            }
            Object objFirstOrNull2 = CollectionsKt.firstOrNull(list);
            Object obj2 = objFirstOrNull2 instanceof Number ? (Number) objFirstOrNull2 : null;
            if (obj2 == null) {
                obj2 = 1;
            }
            return text(R.string.sim_card_ready, obj2);
        }
        if (i == R.string.event_image) {
            Object orNull = CollectionsKt.getOrNull(0, list);
            UiText uiText2 = orNull instanceof UiText ? (UiText) orNull : null;
            if (uiText2 == null || (uiTextCustomer = customer(uiText2)) == null) {
                return new UiText(0, (List) null, (String) null, 15);
            }
            Object orNull2 = CollectionsKt.getOrNull(1, list);
            String str5 = orNull2 instanceof String ? (String) orNull2 : null;
            if (str5 == null) {
                return uiTextCustomer;
            }
            if (list.size() == 2 && ErrorCode$EnumUnboxingLocalUtility.m726m("[A-Za-z0-9_.-]{1,64}", str5)) {
                str = str5;
            }
            return str != null ? text(R.string.event_image, uiTextCustomer, str) : uiTextCustomer;
        }
        if (i == R.string.event_unknown) {
            return new UiText(0, (List) null, (String) null, 15);
        }
        if (i == R.string.report_failed) {
            return text(R.string.customer_report_failed, new Object[0]);
        }
        if (i == R.string.error_export_partial) {
            return text(R.string.customer_report_partial, new Object[0]);
        }
        if (i == R.string.error_export) {
            return text(R.string.customer_report_prepare_failed, new Object[0]);
        }
        if (i == R.string.error_reboot_unconfirmed) {
            return text(R.string.customer_restart_failed, new Object[0]);
        }
        if (i == R.string.error_download_http || i == R.string.error_download_http_retry) {
            return text(R.string.error_network_help, new Object[0]);
        }
        if (i == R.string.service_unknown) {
            return text(R.string.error_generic, new Object[0]);
        }
        if (i == R.string.download_extract_image) {
            return text(R.string.download_extracting, new Object[0]);
        }
        if (i == R.string.error_download_encoding || i == R.string.error_download_range || i == R.string.error_download_offset || i == R.string.error_download_changed || i == R.string.error_download_size || i == R.string.error_download_excess || i == R.string.error_download_cut) {
            return text(R.string.error_network_help, new Object[0]);
        }
        if (i != 0) {
            if (list == null || !list.isEmpty()) {
                for (Object obj3 : list) {
                    if ((obj3 instanceof Number) || (obj3 instanceof Boolean) || (obj3 instanceof UiText)) {
                    }
                }
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list));
            for (Object objCustomer : list) {
                if (objCustomer instanceof UiText) {
                    objCustomer = customer((UiText) objCustomer);
                }
                arrayList.add(objCustomer);
            }
            return UiText.copy$default(uiText, 0, arrayList, "", null, 9);
        }
        return text(R.string.error_generic, new Object[0]);
    }

    public static final Locale displayLocale(Context context) {
        Object obj;
        context.getClass();
        LocaleList locales = context.getResources().getConfiguration().getLocales();
        locales.getClass();
        int i = 0;
        IntRange intRangeUntil = UnsignedKt.until(0, locales.size());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
        Iterator it = intRangeUntil.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
            if (!intProgressionIterator.hasNext) {
                break;
            }
            arrayList.add(locales.get(intProgressionIterator.nextInt()));
        }
        int size = arrayList.size();
        do {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
        } while (!ArraysKt.toSet(new String[]{"en", "vi"}).contains(((Locale) obj).getLanguage()));
        Locale localeForLanguageTag = (Locale) obj;
        if (localeForLanguageTag != null) {
            if (Intrinsics.areEqual(localeForLanguageTag.getLanguage(), "vi")) {
                localeForLanguageTag = Locale.forLanguageTag("vi-VN");
            }
            if (localeForLanguageTag != null) {
                return localeForLanguageTag;
            }
        }
        Locale locale = Locale.ENGLISH;
        locale.getClass();
        return locale;
    }

    public static final void failText(int i, Object... objArr) {
        throw new UserFacingFailure(text(i, Arrays.copyOf(objArr, objArr.length)));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:117:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:154:0x0215  */
    /* JADX WARN: Code duplicated, block: B:157:0x0221  */
    /* JADX WARN: Code duplicated, block: B:158:0x0225  */
    /* JADX WARN: Code duplicated, block: B:329:0x0480  */
    /* JADX WARN: Code duplicated, block: B:333:0x048e  */
    /* JADX WARN: Code duplicated, block: B:337:0x049b  */
    /* JADX WARN: Code duplicated, block: B:344:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:348:0x04be  */
    /* JADX WARN: Code duplicated, block: B:355:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:358:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:359:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:578:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:633:0x08b4  */
    /* JADX WARN: Code duplicated, block: B:685:0x0968  */
    /* JADX WARN: Code duplicated, block: B:710:0x09bd  */
    /* JADX WARN: Code duplicated, block: B:717:0x09d6  */
    /* JADX WARN: Code duplicated, block: B:724:0x09ef  */
    /* JADX WARN: Code duplicated, block: B:749:0x0a44  */
    /* JADX WARN: Code duplicated, block: B:757:0x0a62  */
    /* JADX WARN: Code duplicated, block: B:832:0x0b61  */
    /* JADX WARN: Code duplicated, block: B:839:0x0b78  */
    /* JADX WARN: Code duplicated, block: B:865:0x0bd2  */
    /* JADX WARN: Code duplicated, block: B:875:0x0bf5  */
    /* JADX WARN: Code duplicated, block: B:898:0x0c45  */
    /* JADX WARN: Code duplicated, block: B:902:0x0c54  */
    /* JADX WARN: Code duplicated, block: B:906:0x0c61  */
    /* JADX WARN: Code duplicated, block: B:922:0x0c96  */
    /* JADX WARN: Code duplicated, block: B:926:0x0ca5  */
    /* JADX WARN: Code duplicated, block: B:930:0x0cb4  */
    /* JADX WARN: Code duplicated, block: B:934:0x0cc1  */
    /* JADX WARN: Code duplicated, block: B:938:0x0cce  */
    /* JADX WARN: Code duplicated, block: B:942:0x0cdd  */
    /* JADX WARN: Code duplicated, block: B:946:0x0cec  */
    /* JADX WARN: Code duplicated, block: B:950:0x0cf9  */
    /* JADX WARN: Code duplicated, block: B:954:0x0d07  */
    /* JADX WARN: Code duplicated, block: B:958:0x0d13  */
    /* JADX WARN: Code duplicated, block: B:965:0x0d2a  */
    /* JADX WARN: Code duplicated, block: B:975:0x0d4a  */
    /* JADX WARN: Code duplicated, block: B:981:0x0d5f  */
    /* JADX WARN: Code duplicated, block: B:984:0x0d69  */
    /* JADX WARN: Code duplicated, block: B:987:0x0d73  */
    /* JADX WARN: Code duplicated, block: B:990:0x0d7c  */
    /* JADX WARN: Code duplicated, block: B:993:0x0d86  */
    /* JADX WARN: Code duplicated, block: B:996:0x0d8f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final UiText failureText(String str) {
        int i;
        int i2;
        RegexOption regexOption = RegexOption.IGNORE_CASE;
        int iEnsureUnicodeCase = UnsignedKt.ensureUnicodeCase(8);
        Pattern patternCompile = Pattern.compile("(?:REFUSED/FAILED: |^)(engine_[a-z0-9_]+)\\b", iEnsureUnicodeCase);
        patternCompile.getClass();
        Matcher matcher = patternCompile.matcher(str);
        matcher.getClass();
        MatcherMatchResult matcherMatchResultFindNext = ResultKt.findNext(matcher, 0, str);
        ArrayList arrayList = null;
        String str2 = matcherMatchResultFindNext != null ? (String) ((ReversedListReadOnly) matcherMatchResultFindNext.getGroupValues()).get(1) : null;
        if (str2 != null) {
            switch (str2) {
                case "engine_cohort":
                    i2 = R.string.engine_source_mismatch;
                    break;
                case "engine_switch_policy":
                case "engine_client_flags":
                case "engine_profile_binding":
                    i2 = R.string.engine_input_mismatch;
                    break;
                case "engine_layout":
                    i2 = R.string.engine_source_mismatch;
                    break;
                case "engine_payload":
                case "engine_payload_not_applicable":
                case "engine_review":
                    i2 = R.string.engine_input_mismatch;
                    break;
                case "engine_source":
                    i2 = R.string.engine_source_mismatch;
                    break;
                case "engine_capacity_requires_coordinator":
                case "engine_metadata_hash":
                case "engine_properties_hash":
                case "engine_profile":
                    i2 = R.string.engine_input_mismatch;
                    break;
                case "engine_staged_sessions":
                    i2 = R.string.engine_busy;
                    break;
                case "engine_capacity_allocation":
                    i2 = R.string.engine_input_mismatch;
                    break;
                case "engine_source_hash":
                    i2 = R.string.engine_source_mismatch;
                    break;
                case "engine_approval_pin":
                case "engine_contract":
                case "engine_protected":
                case "engine_metadata":
                case "engine_postinstall":
                case "engine_capacity_post_gpt_hash":
                case "engine_capacity_method":
                case "engine_properties":
                case "engine_capacity_layout_schema":
                case "engine_capacity_schema":
                case "engine_outside_payload":
                case "engine_capacity_target":
                case "engine_capacity_layout_list":
                case "engine_write_disabled":
                    i2 = R.string.engine_input_mismatch;
                    break;
                case "engine_free_space":
                    i2 = R.string.engine_space;
                    break;
                case "engine_powerwash":
                case "engine_approval":
                    i2 = R.string.engine_input_mismatch;
                    break;
                case "engine_source_slot_binding":
                    i2 = R.string.engine_source_mismatch;
                    break;
                case "engine_bcb":
                    i2 = R.string.engine_pending_recovery;
                    break;
                case "engine_capacity_direction":
                case "engine_payload_hash":
                case "engine_capacity_group":
                    i2 = R.string.engine_input_mismatch;
                    break;
                case "engine_idle":
                    i2 = R.string.engine_busy;
                    break;
                case "engine_json":
                case "engine_name":
                case "engine_path":
                case "engine_plan":
                case "engine_image_graph":
                case "engine_allocation_quota":
                case "engine_temporary_cert":
                case "engine_binary_hash":
                case "engine_plan_hash":
                    i2 = R.string.engine_input_mismatch;
                    break;
                default:
                    i2 = R.string.engine_outcome_uncertain;
                    break;
            }
            return UiText.copy$default(text(i2, new Object[0]), 0, null, str, null, 11);
        }
        Pattern patternCompile2 = Pattern.compile("(?:REFUSED/FAILED: |^)(x9u_[a-z0-9_]+)\\b", iEnsureUnicodeCase);
        patternCompile2.getClass();
        Matcher matcher2 = patternCompile2.matcher(str);
        matcher2.getClass();
        MatcherMatchResult matcherMatchResultFindNext2 = ResultKt.findNext(matcher2, 0, str);
        String str3 = matcherMatchResultFindNext2 != null ? (String) ((ReversedListReadOnly) matcherMatchResultFindNext2.getGroupValues()).get(1) : null;
        if (str3 != null) {
            switch (str3) {
                case "x9u_gpt_backup_entries_lba":
                    i = R.string.x9u_error_gpt_layout;
                    break;
                case "x9u_hybridswap_crypto_busy":
                case "x9u_hybridswap_dm_status":
                    i = R.string.x9u_error_hybridswap_busy;
                    break;
                case "x9u_kernel_unavailable":
                    i = R.string.x9u_error_device_guard;
                    break;
                case "x9u_snapshot_metadata_busy":
                    i = R.string.x9u_error_snapshot_active;
                    break;
                case "x9u_zram_reset_write":
                    i = R.string.x9u_error_hybridswap_busy;
                    break;
                case "x9u_fresh_dry_run_required":
                    i = R.string.x9u_error_session_state;
                    break;
                case "x9u_cow_extent_corrupted":
                    i = R.string.x9u_error_cow_overlap;
                    break;
                case "x9u_insufficient_metadata_space":
                    i = R.string.x9u_error_metadata_space;
                    break;
                case "x9u_unsupported_source_version":
                case "x9u_root_required":
                    i = R.string.x9u_error_device_guard;
                    break;
                case "x9u_gpt_gap_occupied":
                    i = R.string.x9u_error_gpt_layout;
                    break;
                case "x9u_zram_reset_open":
                case "x9u_zram_reset_path":
                    i = R.string.x9u_error_hybridswap_busy;
                    break;
                case "x9u_snapshot_active":
                    i = R.string.x9u_error_snapshot_active;
                    break;
                case "x9u_swaps_read":
                case "x9u_hybridswap_crypto_remove_failed":
                    i = R.string.x9u_error_hybridswap_busy;
                    break;
                case "x9u_unsupported_disk_capacity":
                    i = R.string.x9u_error_gpt_layout;
                    break;
                case "x9u_cow_consumed_by_super":
                    i = R.string.x9u_error_cow_overlap;
                    break;
                case "x9u_metadata_statvfs":
                    i = R.string.x9u_error_metadata_space;
                    break;
                case "x9u_snapshots_dir_stat":
                case "x9u_snapshot_state_stat":
                case "x9u_snapshot_state_type":
                    i = R.string.x9u_error_snapshot_active;
                    break;
                case "x9u_meminfo_read":
                case "x9u_zram_disable_open":
                    i = R.string.x9u_error_hybridswap_busy;
                    break;
                case "x9u_backup_gpt_corrupt":
                    i = R.string.x9u_error_gpt_layout;
                    break;
                case "x9u_metadata_low_space":
                    i = R.string.x9u_error_metadata_space;
                    break;
                case "x9u_gpt_overlap_or_duplicate":
                    i = R.string.x9u_error_gpt_layout;
                    break;
                case "x9u_cow_limit":
                    i = R.string.x9u_error_cow_overlap;
                    break;
                case "x9u_source_slot_changed":
                    i = R.string.x9u_error_device_guard;
                    break;
                case "x9u_gpt_usable_or_guid_mismatch":
                    i = R.string.x9u_error_gpt_layout;
                    break;
                case "x9u_session_already_started":
                    i = R.string.x9u_error_session_state;
                    break;
                case "x9u_gpt_hybridswap_start":
                    i = R.string.x9u_error_gpt_layout;
                    break;
                case "x9u_android_device_guard":
                    i = R.string.x9u_error_device_guard;
                    break;
                case "x9u_gpt_entries_crc_or_conflict":
                case "x9u_gpt_header_crc":
                    i = R.string.x9u_error_gpt_layout;
                    break;
                case "x9u_boot_incomplete":
                    i = R.string.x9u_error_device_guard;
                    break;
                case "x9u_foreign_gpt_layout":
                    i = R.string.x9u_error_gpt_layout;
                    break;
                case "x9u_cow_postcommit_changed":
                    i = R.string.x9u_error_cow_overlap;
                    break;
                case "x9u_insufficient_ram_to_quiesce_zram":
                    i = R.string.x9u_error_ram_quiesce;
                    break;
                case "x9u_zram_swapoff_failed":
                    i = R.string.x9u_error_hybridswap_busy;
                    break;
                case "x9u_unsupported_page_size":
                    i = R.string.x9u_error_device_guard;
                    break;
                case "x9u_zram_disable_write":
                    i = R.string.x9u_error_hybridswap_busy;
                    break;
                case "x9u_cow_physical_address_changed":
                    i = R.string.x9u_error_cow_overlap;
                    break;
                case "x9u_hybridswap_swapoff_failed":
                    i = R.string.x9u_error_hybridswap_busy;
                    break;
                case "x9u_fresh_probe_required":
                case "x9u_session_layout_changed":
                    i = R.string.x9u_error_session_state;
                    break;
                case "x9u_unowned_snapshot_active":
                    i = R.string.x9u_error_snapshot_active;
                    break;
                case "x9u_wipe_not_authorized":
                    i = R.string.x9u_error_session_state;
                    break;
                case "x9u_unsupported_boot_state":
                    i = R.string.x9u_error_device_guard;
                    break;
                case "x9u_hybridswap_swap_active":
                    i = R.string.x9u_error_hybridswap_busy;
                    break;
                case "x9u_gpt_missing_required_partitions":
                    i = R.string.x9u_error_gpt_layout;
                    break;
                case "x9u_data_policy_mismatch":
                    i = R.string.x9u_error_session_state;
                    break;
                case "x9u_gpt_metadata_bounds":
                    i = R.string.x9u_error_gpt_layout;
                    break;
                case "x9u_zram_sysfs_path":
                case "x9u_zram_sysfs_read":
                    i = R.string.x9u_error_hybridswap_busy;
                    break;
                case "x9u_gpt_header_geometry":
                case "x9u_gpt_partition_bounds":
                case "x9u_non_calibrated_gpt_layout":
                    i = R.string.x9u_error_gpt_layout;
                    break;
                case "x9u_wrong_device_product":
                case "x9u_wrong_device_project":
                    i = R.string.x9u_error_device_guard;
                    break;
                default:
                    i = R.string.x9u_error_super_sync_refused;
                    break;
            }
            return UiText.copy$default(text(i, new Object[0]), 0, null, str, null, 11);
        }
        Pattern patternCompile3 = Pattern.compile("(?:REFUSED/FAILED: |^)(vivo_[a-z0-9_]+)\\b", iEnsureUnicodeCase);
        patternCompile3.getClass();
        Matcher matcher3 = patternCompile3.matcher(str);
        matcher3.getClass();
        MatcherMatchResult matcherMatchResultFindNext3 = ResultKt.findNext(matcher3, 0, str);
        String str4 = matcherMatchResultFindNext3 != null ? (String) ((ReversedListReadOnly) matcherMatchResultFindNext3.getGroupValues()).get(1) : null;
        int i3 = R.string.vivo_error_device_notice_failed;
        if (str4 == null) {
            Pattern patternCompile4 = Pattern.compile("\\b(VIVO_[A-Z0-9_]+)\\b");
            patternCompile4.getClass();
            Matcher matcher4 = patternCompile4.matcher(str);
            matcher4.getClass();
            MatcherMatchResult matcherMatchResultFindNext4 = ResultKt.findNext(matcher4, 0, str);
            String str5 = matcherMatchResultFindNext4 != null ? (String) ((ReversedListReadOnly) matcherMatchResultFindNext4.getGroupValues()).get(1) : null;
            if (str5 != null) {
                UiText uiTextMessage = ServiceClient.Companion.message(str5);
                if (uiTextMessage.resource != R.string.service_unknown) {
                    return UiText.copy$default(uiTextMessage, 0, null, str, null, 11);
                }
            }
            MatcherMatchResult matcherMatchResultFind$default = Regex.find$default(superSizeLine, str);
            if (matcherMatchResultFind$default != null) {
                if (!StringsKt.contains(str, "block capacity/type", false)) {
                    matcherMatchResultFind$default = null;
                }
                if (matcherMatchResultFind$default != null) {
                    AbstractList.SubList subList = new AbstractList.SubList((AbstractList) matcherMatchResultFind$default.getGroupValues(), 1, ((AbstractCollection) matcherMatchResultFind$default.getGroupValues()).size());
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(subList));
                    Iterator it = subList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(Double.valueOf(Double.parseDouble((String) it.next()) / 1.073741824E9d));
                    }
                    if (((Number) arrayList2.get(0)).doubleValue() != ((Number) arrayList2.get(1)).doubleValue()) {
                        arrayList = arrayList2;
                    }
                }
            }
            UiText uiTextRootRecoveryText = rootRecoveryText(str);
            if (uiTextRootRecoveryText != null) {
                return UiText.copy$default(uiTextRootRecoveryText, 0, null, str, null, 11);
            }
            if (arrayList != null) {
                return UiText.copy$default(text(R.string.error_super_size, arrayList.get(0), arrayList.get(1)), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "SUPER_SIZE_UNSUPPORTED", false)) {
                return UiText.copy$default(text(R.string.error_super_size_unsupported, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "ART compatibility unsupported", false) || StringsKt.contains(str, "ART target-boot evidence unconfirmed", false)) {
                return UiText.copy$default(text(R.string.error_art_unsupported, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "CMT_ROOT_REBOOT_WRITE_PENDING", false)) {
                return UiText.copy$default(text(R.string.error_root_resume_pending, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt__StringsJVMKt.startsWith(str, "CMT_FACTORY_IDENTITY_NETWORK:", false)) {
                return UiText.copy$default(text(R.string.error_key_network, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt__StringsJVMKt.startsWith(str, "CMT_FACTORY_IDENTITY_UNCONFIRMED:", false)) {
                return UiText.copy$default(text(R.string.error_factory_identity, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "CMT_SPACE_PRESERVATION_PREPARED", false)) {
                return UiText.copy$default(text(R.string.keep_system_space_prepared, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "CMT_SPACE_PRESERVATION_", false) || StringsKt.contains(str, "CMT_SPACE_BACKUP_", false) || StringsKt.contains(str, "CMT_SPACE_ADMISSION_", false)) {
                return UiText.copy$default(text(R.string.keep_system_space_prepare_failed, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "CMT_USERS_SYSTEM_SPACE_IDENTITY", false)) {
                return UiText.copy$default(text(R.string.keep_system_space_identity_failed, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "CMT_SYSTEM_SPACE_FIRMWARE", false)) {
                return UiText.copy$default(text(R.string.keep_system_space_firmware, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "CMT_USERS_UNLOCK_REQUIRED", false)) {
                return UiText.copy$default(text(R.string.keep_profiles_pending, new Object[0]), 0, null, str, null, 11);
            }
            Regex regex = unsupportedUser;
            if (regex.containsMatchIn(str) && dormantUser10Line.containsMatchIn(str)) {
                return UiText.copy$default(text(R.string.keep_secondary_user_needs_check, new Object[0]), 0, null, str, null, 11);
            }
            if (regex.containsMatchIn(str) && secondaryUserLine.containsMatchIn(str)) {
                return UiText.copy$default(text(R.string.keep_secondary_user_unsupported, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "CMT_USERS_", false)) {
                return UiText.copy$default(text(R.string.keep_profiles_failed, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "CMT_STAGED_READY", false)) {
                return UiText.copy$default(text(R.string.error_staged_ready, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "CMT_STAGED_PREPARING", false)) {
                return UiText.copy$default(text(R.string.error_staged_preparing, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "CMT_STAGED_UNRESOLVED", false)) {
                return UiText.copy$default(text(R.string.error_staged_unresolved, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "ART preparation interrupted", false)) {
                return UiText.copy$default(text(R.string.error_art_interrupted, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "CMT_ERROR=ART_RESTORE_WAIT", false)) {
                return UiText.copy$default(text(R.string.error_art_restart, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "ART hybrid capability changed", false) || StringsKt.contains(str, "ART setup capability changed", false)) {
                return UiText.copy$default(text(R.string.error_art_changed, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "pending recovery command", false)) {
                return UiText.copy$default(text(R.string.error_pending_recovery, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "keep-data trial source MCF", false)) {
                return UiText.copy$default(text(R.string.error_source_radio_changed, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "unsupported source partition inventory", false)) {
                return UiText.copy$default(text(R.string.error_source_inventory, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "active slot changed", false) || StringsKt.contains(str, "target activation flags", false) || StringsKt.contains(str, "critical COW readback changed", false) || StringsKt.contains(str, "critical readback changed", false)) {
                return UiText.copy$default(text(R.string.error_reboot_state_changed, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "OTA_GUARD", false)) {
                return UiText.copy$default(text(R.string.error_conversion_ota_guard, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "CMT_ERROR=X8PRO_BOOT_CHAIN", false)) {
                return UiText.copy$default(text(R.string.error_x8pro_boot_chain, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "CMT_LICENSE_SIGNATURE", false)) {
                return UiText.copy$default(text(R.string.error_license_signature, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "CMT_LICENSE_BINDING", false)) {
                return UiText.copy$default(text(R.string.error_license_binding, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "CMT_LICENSE_TOKEN_EXPIRED", false)) {
                return UiText.copy$default(text(R.string.error_token_expired, new Object[0]), 0, null, str, null, 11);
            }
            if (StringsKt.contains(str, "CMT_LICENSE_CLOCK", false)) {
                return UiText.copy$default(text(R.string.error_device_clock, new Object[0]), 0, null, str, null, 11);
            }
            if (!StringsKt.contains(str, "CMT_UI_TEXT_RES:", false)) {
                Pattern patternCompile5 = Pattern.compile("\\bmessage=\\d{7,}\\b");
                patternCompile5.getClass();
                if (!patternCompile5.matcher(str).find()) {
                    if (StringsKt.contains(str, "CMT_PLAY_INTEGRITY_PURGE_", false)) {
                        return UiText.copy$default(text(R.string.vivo_error_play_integrity_purge, new Object[0]), 0, null, str, null, 11);
                    }
                    if (StringsKt.contains(str, "CMT_DEVICE_ID_UNREADABLE", false)) {
                        return UiText.copy$default(text(R.string.error_device_id_unreadable, new Object[0]), 0, null, str, null, 11);
                    }
                    if (StringsKt.contains(str, "CMT_VIVO_ZALO_AUDIO_", false)) {
                        return UiText.copy$default(text(R.string.vivo_error_zalo_audio_failed, new Object[0]), 0, null, str, null, 11);
                    }
                    if (StringsKt.contains(str, "CMT_VIVO_DEVICE_NOTICE_", false) || StringsKt.contains(str, "CMT_NOTICE_", false)) {
                        return UiText.copy$default(text(R.string.vivo_error_device_notice_failed, new Object[0]), 0, null, str, null, 11);
                    }
                    if (StringsKt.contains(str, "HELPER_REPAIR_INVALID", false)) {
                        return UiText.copy$default(text(R.string.service_helper_repair_invalid, new Object[0]), 0, null, str, null, 11);
                    }
                    if (StringsKt.contains(str, "RF_DIAG_", false)) {
                        return UiText.copy$default(text(R.string.vivo_error_rf_diag_service, new Object[0]), 0, null, str, null, 11);
                    }
                    if (StringsKt.contains(str, "RF_PROBE_", false)) {
                        return UiText.copy$default(text(R.string.vivo_error_rf_probe_service, new Object[0]), 0, null, str, null, 11);
                    }
                    if (StringsKt.contains(str, "SIM_PREPARATION_BLOCKED", false)) {
                        return UiText.copy$default(text(R.string.sim_ota_help, new Object[0]), 0, null, str, null, 11);
                    }
                    if (StringsKt.contains(str, "SIM_LOCK_BOOT_MISMATCH", false)) {
                        return UiText.copy$default(text(R.string.sim_lock_boot_mismatch, new Object[0]), 0, null, str, null, 11);
                    }
                    if (StringsKt.contains(str, "Enable OEM unlocking", false)) {
                        return UiText.copy$default(text(R.string.sim_oem_required, new Object[0]), 0, null, str, null, 11);
                    }
                    if (SimPreparation.INSTANCE.sourceChanged(str)) {
                        return UiText.copy$default(text(R.string.sim_source_changed, new Object[0]), 0, null, str, null, 11);
                    }
                    if (StringsKt.contains(str, "Insufficient space for original and patched images", false)) {
                        return UiText.copy$default(text(R.string.sim_storage_plan, new Object[0]), 0, null, str, null, 11);
                    }
                    return (StringsKt.contains(str, "kernel_match=0", false) || StringsKt.contains(str, "slide-init-failed", false)) ? UiText.copy$default(text(R.string.sim_root_failed, new Object[0]), 0, null, str, null, 11) : UiText.copy$default(text(R.string.error_generic, new Object[0]), 0, null, str, null, 11);
                }
            }
            return UiText.copy$default(text(R.string.error_generic, new Object[0]), 0, null, str, null, 11);
        }
        switch (str4.hashCode()) {
            case -2095258403:
                if (str4.equals("vivo_cap_sys_admin")) {
                    i3 = R.string.vivo_error_cap_sys_admin;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -2071873554:
                if (!str4.equals("vivo_device_notice_args")) {
                    if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                        i3 = R.string.vivo_error_sm31_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                        i3 = R.string.vivo_error_rf_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                        i3 = R.string.vivo_error_cn_camera_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                        i3 = R.string.vivo_error_zalo_audio_failed;
                    } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                        i3 = R.string.vivo_error_postfix_failed;
                    }
                }
                break;
            case -2070367137:
                if (str4.equals("vivo_trust_mount")) {
                    i3 = R.string.vivo_error_trust_restore;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -2002777083:
                if (str4.equals("vivo_rf_nv_dirs")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1994487995:
                if (str4.equals("vivo_contract")) {
                    i3 = R.string.vivo_error_package_integrity;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1946600210:
                if (str4.equals("vivo_sm31_md1_wait")) {
                    i3 = R.string.vivo_error_sm31_md1_not_ready;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1907969017:
                if (str4.equals("vivo_trust_watchdog")) {
                    i3 = R.string.vivo_error_trust_restore;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1861997094:
                if (str4.equals("vivo_rf_el8l_missing")) {
                    i3 = R.string.vivo_error_rf_tas_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1851296361:
                if (str4.equals("vivo_cn_camera_incomplete")) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1823758472:
                if (str4.equals("vivo_nv_backup_required")) {
                    i3 = R.string.vivo_error_nv_backup_required;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1820311253:
                if (str4.equals("vivo_preload_stage2_dir")) {
                    i3 = R.string.vivo_error_postfix_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1777384147:
                if (str4.equals("vivo_cn_camera_space")) {
                    i3 = R.string.vivo_error_storage;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1774518582:
                if (str4.equals("vivo_single_fire_reboot")) {
                    i3 = R.string.vivo_error_carrier_boot_locked;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1749190666:
                if (str4.equals("vivo_cn_camera_jni_hook")) {
                    i3 = R.string.vivo_error_package_integrity;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1736609776:
                if (str4.equals("vivo_zalo_audio_identity_missing")) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1684926306:
                if (str4.equals("vivo_engine_idle")) {
                    i3 = R.string.vivo_error_engine_busy;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1677498933:
                if (str4.equals("vivo_rf_atci_failed")) {
                    i3 = R.string.vivo_error_rf_atci_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1653829044:
                if (str4.equals("vivo_approval_pin")) {
                    i3 = R.string.vivo_error_package_integrity;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1653229080:
                if (str4.equals("vivo_storage")) {
                    i3 = R.string.vivo_error_storage;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1594174114:
                if (str4.equals("vivo_sm31_md1_not_ready")) {
                    i3 = R.string.vivo_error_sm31_md1_not_ready;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1553996950:
                if (str4.equals("vivo_zalo_audio_job_invalid")) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1549640490:
                if (str4.equals("vivo_region_switch_not_w20")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1509093781:
                if (str4.equals("vivo_sm31_invalid_bin")) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1489624552:
                if (str4.equals("vivo_factory_global_blocked")) {
                    i3 = R.string.vivo_error_factory_global_revert;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1438866959:
                if (str4.equals("vivo_cn_camera_stage2_required")) {
                    i3 = R.string.vivo_error_cn_camera_stage2_pending;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1431175436:
                if (str4.equals("vivo_device_identity")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1430072638:
                if (str4.equals("vivo_region_switch_w20")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1378688070:
                if (str4.equals("vivo_zalo_audio_unknown_cmd")) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1333419583:
                if (str4.equals("vivo_preload_stage2_required")) {
                    i3 = R.string.vivo_error_postfix_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1320421396:
                if (!str4.equals("vivo_device_notice_serial_missing")) {
                    if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                        i3 = R.string.vivo_error_sm31_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                        i3 = R.string.vivo_error_rf_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                        i3 = R.string.vivo_error_cn_camera_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                        i3 = R.string.vivo_error_zalo_audio_failed;
                    } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                        i3 = R.string.vivo_error_postfix_failed;
                    }
                }
                break;
            case -1295769193:
                if (str4.equals("vivo_update_engine_failed")) {
                    i3 = R.string.vivo_error_update_engine_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1268268185:
                if (str4.equals("vivo_preload_stage2_clean")) {
                    i3 = R.string.vivo_error_postfix_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1265935366:
                if (str4.equals("vivo_local_prop_meta")) {
                    i3 = R.string.vivo_error_postfix_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1265926248:
                if (str4.equals("vivo_local_prop_mode")) {
                    i3 = R.string.vivo_error_local_prop_invalid;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1265863626:
                if (str4.equals("vivo_local_prop_orig")) {
                    i3 = R.string.vivo_error_postfix_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1258944441:
                if (str4.equals("vivo_preload_stage2_model")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1248623585:
                if (str4.equals("vivo_arb_confirm_required")) {
                    i3 = R.string.vivo_error_arb_confirm_required;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1248353652:
                if (str4.equals("vivo_cn_camera_jni_verify")) {
                    i3 = R.string.vivo_error_package_integrity;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1234854839:
                if (str4.equals("vivo_session_binding")) {
                    i3 = R.string.vivo_error_package_integrity;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1222676995:
                if (str4.equals("vivo_contract_approval")) {
                    i3 = R.string.vivo_error_package_integrity;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1198370476:
                if (str4.equals("vivo_trust_restore")) {
                    i3 = R.string.vivo_error_trust_restore;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1183791016:
                if (str4.equals("vivo_sm31_mint_timeout")) {
                    i3 = R.string.vivo_error_sm31_mint_timeout;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1143666417:
                if (str4.equals("vivo_cn_camera_jni_archive")) {
                    i3 = R.string.vivo_error_package_integrity;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1141825286:
                if (str4.equals("vivo_rf_upgrade_required")) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1128896671:
                if (str4.equals("vivo_zalo_audio_slot_invalid")) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1106247904:
                if (str4.equals("vivo_stock_cert")) {
                    i3 = R.string.vivo_error_trust_restore;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1086454638:
                if (str4.equals("vivo_ksuccess_missing")) {
                    i3 = R.string.vivo_error_update_engine_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1063198801:
                if (!str4.equals("vivo_device_notice_incomplete")) {
                    if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                        i3 = R.string.vivo_error_sm31_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                        i3 = R.string.vivo_error_rf_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                        i3 = R.string.vivo_error_cn_camera_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                        i3 = R.string.vivo_error_zalo_audio_failed;
                    } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                        i3 = R.string.vivo_error_postfix_failed;
                    }
                }
                break;
            case -1048385837:
                if (str4.equals("vivo_cn_camera_pm_grant")) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1021697558:
                if (str4.equals("vivo_rf_autotune_rolled_back")) {
                    i3 = R.string.vivo_error_rf_autotune_rolled_back;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -1000904399:
                if (str4.equals("vivo_boot_completed")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -898245649:
                if (str4.equals("vivo_n6root_pkl")) {
                    i3 = R.string.vivo_error_n6root_pkl;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -845724992:
                if (str4.equals("vivo_nv_backup_verifier_unavailable")) {
                    i3 = R.string.vivo_error_nv_backup_required;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -799164014:
                if (str4.equals("vivo_cn_camera_pm_install")) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -742067781:
                if (!str4.equals("vivo_device_notice_policy_invalid")) {
                    if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                        i3 = R.string.vivo_error_sm31_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                        i3 = R.string.vivo_error_rf_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                        i3 = R.string.vivo_error_cn_camera_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                        i3 = R.string.vivo_error_zalo_audio_failed;
                    } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                        i3 = R.string.vivo_error_postfix_failed;
                    }
                }
                break;
            case -735278833:
                if (str4.equals("vivo_zlib_unavailable")) {
                    i3 = R.string.vivo_error_package_integrity;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -707049412:
                if (str4.equals("vivo_system_dyn_verify")) {
                    i3 = R.string.vivo_error_postfix_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -702572906:
                if (str4.equals("vivo_sm31_backup")) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -674652787:
                if (str4.equals("vivo_rf_el8l_still_locked")) {
                    i3 = R.string.vivo_error_rf_tas_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -658587507:
                if (str4.equals("vivo_preload_stage2_common")) {
                    i3 = R.string.vivo_error_postfix_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -652506743:
                if (str4.equals("vivo_stage_copy")) {
                    i3 = R.string.vivo_error_package_integrity;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -652218343:
                if (str4.equals("vivo_stage_meta")) {
                    i3 = R.string.vivo_error_package_integrity;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -598982887:
                if (str4.equals("vivo_local_prop_build")) {
                    i3 = R.string.vivo_error_postfix_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -592721258:
                if (str4.equals("vivo_local_prop_inode")) {
                    i3 = R.string.vivo_error_postfix_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -587877103:
                if (str4.equals("vivo_sm31_failed")) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -585749793:
                if (str4.equals("vivo_preload_stage2_failed")) {
                    i3 = R.string.vivo_error_postfix_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -579678070:
                if (str4.equals("vivo_local_prop_write")) {
                    i3 = R.string.vivo_error_postfix_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -562996736:
                if (str4.equals("vivo_zalo_audio_audio_param_missing")) {
                    i3 = R.string.vivo_error_zalo_audio_policy_missing;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -550500090:
                if (str4.equals("vivo_rf_b28_unsupported")) {
                    i3 = R.string.vivo_error_rf_b28_unsupported;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -518499559:
                if (str4.equals("vivo_region_switch_oem_dir_missing")) {
                    i3 = R.string.vivo_error_target_oem_invalid;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -513387727:
                if (!str4.equals("vivo_device_notice_abe_db_missing")) {
                    if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                        i3 = R.string.vivo_error_sm31_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                        i3 = R.string.vivo_error_rf_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                        i3 = R.string.vivo_error_cn_camera_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                        i3 = R.string.vivo_error_zalo_audio_failed;
                    } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                        i3 = R.string.vivo_error_postfix_failed;
                    }
                }
                break;
            case -434943898:
                if (str4.equals("vivo_rf_etxant_failed")) {
                    i3 = R.string.vivo_error_rf_tas_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -422546648:
                if (str4.equals("vivo_zalo_audio_failed")) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -410257670:
                if (str4.equals("vivo_preload_stage2_overseas")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -334628986:
                if (str4.equals("vivo_rf_nr_tas_locked")) {
                    i3 = R.string.vivo_error_rf_tas_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -334609252:
                if (str4.equals("vivo_cn_camera_mode")) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -307239944:
                if (str4.equals("vivo_blkro_unlock")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -300215480:
                if (str4.equals("vivo_calibrat19_backup")) {
                    i3 = R.string.vivo_error_calibrat19;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -283494486:
                if (str4.equals("vivo_sm31_stage")) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -276212454:
                if (str4.equals("vivo_rf_md1_not_ready")) {
                    i3 = R.string.vivo_error_rf_md1_not_ready;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -269719137:
                if (str4.equals("vivo_slot_suffix")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -266485683:
                if (str4.equals("vivo_target_slot_sha256")) {
                    i3 = R.string.vivo_error_target_slot_verify;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -245802557:
                if (str4.equals("vivo_boot_control")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -220370605:
                if (str4.equals("vivo_ota_overlay_mismatch")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -203793596:
                if (!str4.equals("vivo_device_notice_job_invalid")) {
                    if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                        i3 = R.string.vivo_error_sm31_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                        i3 = R.string.vivo_error_rf_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                        i3 = R.string.vivo_error_cn_camera_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                        i3 = R.string.vivo_error_zalo_audio_failed;
                    } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                        i3 = R.string.vivo_error_postfix_failed;
                    }
                }
                break;
            case -196681678:
                if (str4.equals("vivo_sm31_incomplete")) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -182807905:
                if (str4.equals("vivo_target_slot_verify")) {
                    i3 = R.string.vivo_error_target_slot_verify;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -182787647:
                if (str4.equals("vivo_package_integrity")) {
                    i3 = R.string.vivo_error_package_integrity;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -136922423:
                if (str4.equals("vivo_zalo_audio_incomplete")) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -124321640:
                if (str4.equals("vivo_target_oem_unchanged")) {
                    i3 = R.string.vivo_error_target_oem_unchanged;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -107338664:
                if (str4.equals("vivo_rf_upgrade_failed")) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -51862136:
                if (str4.equals("vivo_namespace")) {
                    i3 = R.string.vivo_error_engine_busy;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -51671488:
                if (str4.equals("vivo_preload_clean")) {
                    i3 = R.string.vivo_error_postfix_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -47275978:
                if (str4.equals("vivo_sm31_stage2_required")) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -28747920:
                if (str4.equals("vivo_rf_overseas")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case -28484716:
                if (!str4.equals("vivo_device_notice_unknown_cmd")) {
                    if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                        i3 = R.string.vivo_error_sm31_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                        i3 = R.string.vivo_error_rf_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                        i3 = R.string.vivo_error_cn_camera_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                        i3 = R.string.vivo_error_zalo_audio_failed;
                    } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                        i3 = R.string.vivo_error_postfix_failed;
                    }
                }
                break;
            case -8415874:
                if (str4.equals("vivo_nvram_backup")) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 26518140:
                if (!str4.equals("vivo_device_notice_dyn_type_mismatch")) {
                    if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                        i3 = R.string.vivo_error_sm31_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                        i3 = R.string.vivo_error_rf_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                        i3 = R.string.vivo_error_cn_camera_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                        i3 = R.string.vivo_error_zalo_audio_failed;
                    } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                        i3 = R.string.vivo_error_postfix_failed;
                    }
                }
                break;
            case 55469295:
                if (str4.equals("vivo_local_prop_encrypted")) {
                    i3 = R.string.vivo_error_local_prop_encrypted;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 66050788:
                if (str4.equals("vivo_target_oem_whitelist")) {
                    i3 = R.string.vivo_error_target_oem_invalid;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 107991416:
                if (str4.equals("vivo_zalo_audio_verify_failed")) {
                    i3 = R.string.vivo_error_zalo_audio_verify_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 147888921:
                if (str4.equals("vivo_cn_camera_pm_uninstall")) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 150327414:
                if (!str4.equals("vivo_device_notice_identity_missing")) {
                    if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                        i3 = R.string.vivo_error_sm31_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                        i3 = R.string.vivo_error_rf_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                        i3 = R.string.vivo_error_cn_camera_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                        i3 = R.string.vivo_error_zalo_audio_failed;
                    } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                        i3 = R.string.vivo_error_postfix_failed;
                    }
                }
                break;
            case 156765990:
                if (str4.equals("vivo_getprop")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 160571294:
                if (str4.equals("vivo_update_engine_overheat")) {
                    i3 = R.string.vivo_error_update_engine_overheat;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 173822407:
                if (str4.equals("vivo_arb_check")) {
                    i3 = R.string.vivo_error_arb_blocked;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 197870287:
                if (str4.equals("vivo_write_disabled")) {
                    i3 = R.string.vivo_error_package_integrity;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 264935849:
                if (str4.equals("vivo_boot_stamp")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 264936055:
                if (str4.equals("vivo_boot_state")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 277703546:
                if (str4.equals("vivo_reserved_blkro")) {
                    i3 = R.string.vivo_error_postfix_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 297274363:
                if (str4.equals("vivo_reserved_write")) {
                    i3 = R.string.vivo_error_postfix_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 349881590:
                if (str4.equals("vivo_cn_camera_failed")) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 350367750:
                if (str4.equals("vivo_rf_md1_reload_failed")) {
                    i3 = R.string.vivo_error_rf_md1_not_ready;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 361056314:
                if (str4.equals("vivo_postfix_failed")) {
                    i3 = R.string.vivo_error_postfix_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 381445661:
                if (str4.equals("vivo_carrier_boot_locked")) {
                    i3 = R.string.vivo_error_carrier_boot_locked;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 390979637:
                if (str4.equals("vivo_cn_camera_apk_verify")) {
                    i3 = R.string.vivo_error_package_integrity;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 433186473:
                if (str4.equals("vivo_reserved_precheck")) {
                    i3 = R.string.vivo_error_reserved_invalid;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 479268960:
                if (!str4.equals("vivo_device_notice_dyn_asset_missing")) {
                    if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                        i3 = R.string.vivo_error_sm31_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                        i3 = R.string.vivo_error_rf_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                        i3 = R.string.vivo_error_cn_camera_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                        i3 = R.string.vivo_error_zalo_audio_failed;
                    } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                        i3 = R.string.vivo_error_postfix_failed;
                    }
                }
                break;
            case 495047860:
                if (str4.equals("vivo_hardware_version")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 556114975:
                if (str4.equals("vivo_sat_gps_confirm_required")) {
                    i3 = R.string.vivo_error_sat_gps_confirm_required;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 564604715:
                if (str4.equals("vivo_boot_hardware_mismatch")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 573291218:
                if (str4.equals("vivo_device_notice_verify_failed")) {
                    i3 = R.string.vivo_error_device_notice_verify_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 617841061:
                if (str4.equals("vivo_reboot_requires_android")) {
                    i3 = R.string.error_reboot_unconfirmed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 649188843:
                if (str4.equals("vivo_cn_camera_policy")) {
                    i3 = R.string.vivo_error_package_integrity;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 665687004:
                if (str4.equals("vivo_temp_cert")) {
                    i3 = R.string.vivo_error_trust_restore;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 703797658:
                if (!str4.equals("vivo_device_notice_plan_write")) {
                    if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                        i3 = R.string.vivo_error_sm31_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                        i3 = R.string.vivo_error_rf_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                        i3 = R.string.vivo_error_cn_camera_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                        i3 = R.string.vivo_error_zalo_audio_failed;
                    } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                        i3 = R.string.vivo_error_postfix_failed;
                    }
                }
                break;
            case 707448598:
                if (str4.equals("vivo_launcher_layout")) {
                    i3 = R.string.vivo_error_postfix_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 727967176:
                if (str4.equals("vivo_calibrat19_restore")) {
                    i3 = R.string.vivo_error_calibrat19;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 759560571:
                if (str4.equals("vivo_ota_overlay_parts")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 830224808:
                if (str4.equals("vivo_postfix_local_prop_failed")) {
                    i3 = R.string.vivo_error_postfix_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 857418209:
                if (str4.equals("vivo_reserved_readback")) {
                    i3 = R.string.vivo_error_postfix_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 857679284:
                if (str4.equals("vivo_arb_downgrade")) {
                    i3 = R.string.vivo_error_arb_blocked;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 871502964:
                if (str4.equals("vivo_cn_camera_backup_receipt")) {
                    i3 = R.string.vivo_error_nv_backup_required;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 889072136:
                if (str4.equals("vivo_sm31_arm")) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 923884171:
                if (str4.equals("vivo_sm31_hash_mismatch")) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 927082832:
                if (str4.equals("vivo_source_slot_writable")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1026352883:
                if (str4.equals("vivo_headers")) {
                    i3 = R.string.vivo_error_package_integrity;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1057248249:
                if (str4.equals("vivo_rf_upgrade_incomplete")) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1062149245:
                if (str4.equals("vivo_rf_sim_required_for_autotune")) {
                    i3 = R.string.vivo_error_rf_sim_required;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1083336529:
                if (str4.equals("vivo_cn_camera_overseas")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1122359762:
                if (str4.equals("vivo_factory_global_rejected")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1123172164:
                if (str4.equals("vivo_zalo_audio_policy_missing")) {
                    i3 = R.string.vivo_error_zalo_audio_policy_missing;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1139788858:
                if (str4.equals("vivo_sm31_restore")) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1182597318:
                if (str4.equals("vivo_region_switch_source_oem")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1237553108:
                if (str4.equals("vivo_target_oem_invalid")) {
                    i3 = R.string.vivo_error_target_oem_invalid;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1271822334:
                if (str4.equals("vivo_bkdzj_guard")) {
                    i3 = R.string.vivo_error_factory_global_revert;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1294342084:
                if (str4.equals("vivo_reboot_failed")) {
                    i3 = R.string.error_reboot_unconfirmed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1304212886:
                if (str4.equals("vivo_cn_camera_algo_clean")) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1314202071:
                if (str4.equals("vivo_postfix_reserved_failed")) {
                    i3 = R.string.vivo_error_postfix_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1393090978:
                if (str4.equals("vivo_contract_json")) {
                    i3 = R.string.vivo_error_package_integrity;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1396049599:
                if (str4.equals("vivo_rf_aa01_verify")) {
                    i3 = R.string.vivo_error_rf_aa01_verify;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1429316538:
                if (str4.equals("vivo_local_prop_precheck")) {
                    i3 = R.string.vivo_error_local_prop_invalid;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1435153926:
                if (str4.equals("vivo_zalo_audio_serial_missing")) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1448091558:
                if (str4.equals("vivo_rf_restore_mask_unavailable")) {
                    i3 = R.string.vivo_error_rf_atci_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1492966880:
                if (str4.equals("vivo_reserved_readback_adjacent")) {
                    i3 = R.string.vivo_error_postfix_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1519391429:
                if (str4.equals("vivo_sm31_nv_backup")) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1583526845:
                if (str4.equals("vivo_sm31_discover")) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1606868991:
                if (str4.equals("vivo_cn_camera_jni_entry")) {
                    i3 = R.string.vivo_error_package_integrity;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1618722560:
                if (str4.equals("vivo_preload_stage2_incomplete")) {
                    i3 = R.string.vivo_error_postfix_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1623601004:
                if (str4.equals("vivo_cn_camera_jni_write")) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1630074036:
                if (str4.equals("vivo_zalo_audio_plan_write")) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1653898818:
                if (str4.equals("vivo_boot_hardware")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1670934152:
                if (str4.equals("vivo_zalo_audio_args")) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1673967951:
                if (str4.equals("vivo_rf_etxant_unlock_failed")) {
                    i3 = R.string.vivo_error_rf_tas_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1721021948:
                if (str4.equals("vivo_cn_camera_app_path")) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1728878399:
                if (str4.equals("vivo_nv_backup_receipt")) {
                    i3 = R.string.vivo_error_nv_backup_required;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1729541851:
                if (str4.equals("vivo_postfix_incomplete")) {
                    i3 = R.string.vivo_error_postfix_incomplete;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1730417637:
                if (str4.equals("vivo_session_plan")) {
                    i3 = R.string.vivo_error_package_integrity;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1771684680:
                if (!str4.equals("vivo_device_notice_init_missing")) {
                    if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                        i3 = R.string.vivo_error_sm31_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                        i3 = R.string.vivo_error_rf_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                        i3 = R.string.vivo_error_cn_camera_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                        i3 = R.string.vivo_error_zalo_audio_failed;
                    } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                        i3 = R.string.vivo_error_postfix_failed;
                    }
                }
                break;
            case 1789334106:
                if (str4.equals("vivo_rf_backup")) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1791269599:
                if (str4.equals("vivo_sm31_discover_timeout")) {
                    i3 = R.string.vivo_error_sm31_mint_timeout;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1791781430:
                if (str4.equals("vivo_sm31_mint")) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1810466469:
                if (str4.equals("vivo_reserved_orig")) {
                    i3 = R.string.vivo_error_postfix_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1820339247:
                if (str4.equals("vivo_device_guard")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1825704115:
                if (str4.equals("vivo_device_model")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1853548274:
                if (str4.equals("vivo_local_prop_readback")) {
                    i3 = R.string.vivo_error_postfix_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1883233114:
                if (str4.equals("vivo_cn_camera_jni_dir")) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1883234156:
                if (str4.equals("vivo_cn_camera_jni_elf")) {
                    i3 = R.string.vivo_error_package_integrity;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1887251124:
                if (str4.equals("vivo_cn_oem_name")) {
                    i3 = R.string.vivo_error_device_guard;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 1921841934:
                if (!str4.equals("vivo_device_notice_failed")) {
                    if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                        i3 = R.string.vivo_error_sm31_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                        i3 = R.string.vivo_error_rf_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                        i3 = R.string.vivo_error_cn_camera_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                        i3 = R.string.vivo_error_zalo_audio_failed;
                    } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                        i3 = R.string.vivo_error_postfix_failed;
                    }
                }
                break;
            case 1994143860:
                if (str4.equals("vivo_binder_prefix")) {
                    i3 = R.string.vivo_error_engine_busy;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 2002054051:
                if (str4.equals("vivo_sm31_invalid")) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 2013507541:
                if (str4.equals("vivo_zalo_audio_policy_invalid")) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 2030842289:
                if (str4.equals("vivo_ksuccess_binding")) {
                    i3 = R.string.vivo_error_update_engine_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 2072701639:
                if (!str4.equals("vivo_device_notice_slot_invalid")) {
                    if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                        i3 = R.string.vivo_error_sm31_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                        i3 = R.string.vivo_error_rf_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                        i3 = R.string.vivo_error_cn_camera_failed;
                    } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                        i3 = R.string.vivo_error_zalo_audio_failed;
                    } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                        i3 = R.string.vivo_error_postfix_failed;
                    }
                }
                break;
            case 2079206905:
                if (str4.equals("vivo_reserved_readback_oem")) {
                    i3 = R.string.vivo_error_postfix_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 2088432025:
                if (str4.equals("vivo_calibrat19_write")) {
                    i3 = R.string.vivo_error_calibrat19;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 2123382859:
                if (str4.equals("vivo_root_caps")) {
                    i3 = R.string.vivo_error_cap_sys_admin;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 2125964034:
                if (str4.equals("vivo_region_switch_same_market")) {
                    i3 = R.string.vivo_error_target_oem_unchanged;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            case 2135993739:
                if (str4.equals("vivo_rf_etxant_unlock_verify")) {
                    i3 = R.string.vivo_error_rf_tas_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
            default:
                if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_sm31_", false)) {
                    i3 = R.string.vivo_error_sm31_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_rf_", false)) {
                    i3 = R.string.vivo_error_rf_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_cn_camera_", false)) {
                    i3 = R.string.vivo_error_cn_camera_failed;
                } else if (StringsKt__StringsJVMKt.startsWith(str4, "vivo_zalo_audio_", false)) {
                    i3 = R.string.vivo_error_zalo_audio_failed;
                } else if (!StringsKt__StringsJVMKt.startsWith(str4, "vivo_device_notice_", false)) {
                    i3 = R.string.vivo_error_postfix_failed;
                }
                break;
        }
        return UiText.copy$default(text(i3, new Object[0]), 0, null, str, null, 11);
    }

    public static final UiText forJob(UiText uiText, File file) {
        uiText.getClass();
        int i = uiText.resource;
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        if (i == R.string.error_art_unsupported && file != null) {
            Regex regex = SessionLedger.HEX64;
            if (SessionLedger.isOemEngineOwned$default(SessionLedger.scanDiskFacts(file))) {
                return UiText.copy$default(uiText, R.string.error_art_unconfirmed, null, null, emptyMap, 6);
            }
        }
        if (i == R.string.engine_pending_recovery && file != null) {
            Regex regex2 = SessionLedger.HEX64;
            if (SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).oemUpdateStarted) {
                return UiText.copy$default(uiText, R.string.engine_outcome_uncertain, null, null, emptyMap, 6);
            }
        }
        if (i == R.string.vivo_error_update_engine_failed && file != null) {
            Regex regex3 = SessionLedger.HEX64;
            if (SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).vivoUeOverheatAbort) {
                return UiText.copy$default(uiText, R.string.vivo_error_update_engine_overheat, null, null, emptyMap, 6);
            }
        }
        return uiText;
    }

    public static final boolean isTransientNetworkError(Throwable th) {
        th.getClass();
        if ((th instanceof UnknownHostException) || (th instanceof SocketException) || (th instanceof SocketTimeoutException) || (th instanceof EOFException) || (th instanceof StreamResetException) || (th instanceof ConnectionShutdownException)) {
            return true;
        }
        byte b = 0;
        if ((th instanceof SSLException) && !(th instanceof SSLPeerUnverifiedException)) {
            Iterator it = SequencesKt.generateSequence(th, new UiTextKt$$ExternalSyntheticLambda0(b)).iterator();
            while (it.hasNext()) {
                if (((Throwable) it.next()) instanceof CertificateException) {
                }
            }
            return true;
        }
        return false;
    }

    public static final UiText rootRecoveryText(String str) {
        if (StringsKt.contains(str, "CMT_ROOT_PROFILE_REJECTED", false)) {
            return text(R.string.error_root_profile_rejected, new Object[0]);
        }
        if (StringsKt.contains(str, "CMT_N6_ROOT_FAILED", false) || StringsKt.contains(str, "CMT_P98260_ROOT_FAILED", false)) {
            return text(R.string.error_root_supervisor_failed, new Object[0]);
        }
        if (StringsKt.contains(str, "CMT_N6_ROOT_REBOOTING", false)) {
            return text(R.string.error_root_timeout_restarting, new Object[0]);
        }
        if (StringsKt.contains(str, "CMT_ROOT_PROBE_UNCONFIRMED", false)) {
            return text(R.string.error_root_probe_unconfirmed, new Object[0]);
        }
        if (StringsKt.contains(str, "DeadObjectException", false)) {
            return text(R.string.error_root_connection_lost, new Object[0]);
        }
        if (StringsKt.contains(str, "CMT_ROOT_HEALTH_REBOOT_SENT", false) || StringsKt.contains(str, "CMT_ROOT_HEALTH_BLOCKED", false)) {
            return text(R.string.error_root_health_blocked, new Object[0]);
        }
        if (StringsKt.contains(str, "CMT_ROOT_TIMEOUT", false) || StringsKt.contains(str, "Chưa lấy được quyền hệ thống sau 30 phút", false) || StringsKt.contains(str, "Chưa lấy được quyền hệ thống sau 20 phút", false)) {
            return text(R.string.error_root_timeout, new Object[0]);
        }
        if (StringsKt.contains(str, "CMT_ROOT_ATTEMPTS_EXHAUSTED", false) || StringsKt.contains(str, "CMT_ROOT_RESTART_REQUIRED", false) || StringsKt.contains(str, "root attempt already running", true) || StringsKt.contains(str, "Payload trước có thể còn chạy", false) || StringsKt.contains(str, "Lần root trước vẫn có thể đang chạy", false) || StringsKt.contains(str, "Preload trước còn chạy", false)) {
            return text(R.string.error_root_restart_required, new Object[0]);
        }
        return null;
    }

    public static final UiText text(int i, Object... objArr) {
        return new UiText(i, ArraysKt.toList(objArr), (String) null, 12);
    }

    public static final UiText userText(Throwable th) {
        String message;
        th.getClass();
        if (th instanceof UserFacingFailure) {
            return ((UserFacingFailure) th).text;
        }
        if (th instanceof ShellBroker.ConnectionFailure) {
            return ((ShellBroker.ConnectionFailure) th).text;
        }
        if (th instanceof PrivateCacheFailure) {
            return UiText.copy$default(text(R.string.error_private_cache, new Object[0]), 0, null, TuplesKt.stackTraceToString(th), null, 11);
        }
        if (th instanceof ServiceFailure) {
            ServiceFailure serviceFailure = (ServiceFailure) th;
            return UiText.copy$default(ServiceClient.Companion.message(serviceFailure.code), 0, null, serviceFailure.code, null, 11);
        }
        boolean z = th instanceof KeyOperationFailure;
        int i = R.string.error_key_operation;
        int i2 = R.string.error_key_binder_dead;
        if (z) {
            if (((KeyOperationFailure) th).detail.transportFailure) {
                i = R.string.error_key_binder_dead;
            }
            UiText uiTextText = text(i, new Object[0]);
            String message2 = th.getMessage();
            return UiText.copy$default(uiTextText, 0, null, message2 == null ? "" : message2, null, 11);
        }
        if (th instanceof KeyGenerationFailure) {
            KeyGenerationFailure keyGenerationFailure = (KeyGenerationFailure) th;
            Integer num = keyGenerationFailure.retryPolicy;
            if (num != null && num.intValue() == 3) {
                i2 = R.string.error_key_network;
            } else if (keyGenerationFailure.keyMintNotProvisioned) {
                i2 = R.string.error_attestation_not_provisioned;
            } else if (!keyGenerationFailure.transportFailure) {
                i2 = R.string.error_key_generation;
            }
            UiText uiTextText2 = text(i2, new Object[0]);
            String message3 = th.getMessage();
            return UiText.copy$default(uiTextText2, 0, null, message3 == null ? "" : message3, null, 11);
        }
        if (th instanceof RomDownload.Rejected) {
            return ((RomDownload.Rejected) th).text;
        }
        if (th instanceof RomDownload.Retryable) {
            return ((RomDownload.Retryable) th).text;
        }
        if (th instanceof DeadObjectException) {
            return UiText.copy$default(text(R.string.error_root_connection_lost, new Object[0]), 0, null, TuplesKt.stackTraceToString(th), null, 11);
        }
        if (isTransientNetworkError(th)) {
            UiText uiTextText3 = text(R.string.error_network_help, new Object[0]);
            String message4 = th.getMessage();
            return UiText.copy$default(uiTextText3, 0, null, message4 == null ? "" : message4, null, 11);
        }
        if (Intrinsics.areEqual(th.getMessage(), "Keystore operation failed")) {
            List list = ErrorReport.files;
            message = StringsKt.take(8000, ErrorReport.redact$app(TuplesKt.stackTraceToString(th)));
        } else {
            message = th.getMessage();
            if (message == null) {
                message = th.getClass().getSimpleName();
            }
        }
        String str = message;
        if (!Intrinsics.areEqual(th.getMessage(), "Keystore operation failed")) {
            return failureText(str);
        }
        UiText uiTextRootRecoveryText = rootRecoveryText(str);
        return uiTextRootRecoveryText != null ? UiText.copy$default(uiTextRootRecoveryText, 0, null, str, null, 11) : UiText.copy$default(text(R.string.error_key_operation, new Object[0]), 0, null, str, null, 11);
    }
}
