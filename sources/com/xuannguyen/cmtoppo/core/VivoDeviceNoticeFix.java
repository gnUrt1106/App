package com.xuannguyen.cmtoppo.core;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.TransformingSequence$iterator$1;
import kotlin.text.LinesIterator;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoDeviceNoticeFix {
    public static final Regex DAEMON_10011_RE;
    public static final Regex DAEMON_10012_RE;
    public static final Regex HEX64_RE;
    public static final LinkedHashMap LEGACY_LOCAL_PROP_ENTRIES;
    public static final Map OFFICIAL_DYN_SPECS;
    public static final VivoOfficialDynAssetSpec PD2547_17176_DYN_SPEC = new VivoOfficialDynAssetSpec("vivo/pd2547_17176_system_dyn.img", "330cb13280114c37670f2b189ad774e443669f0e53b4fdbf7775fa7af6da816c", "PD2547F_EX_A_17.1.7.6.W20");
    public static final List SILENT_OTA_EMPTY_PROPS;
    public static final LinkedHashMap SILENT_OTA_PROPS;
    public static final Regex SYSTEM_DYN_MOUNT_RE;
    public static final List UNIFIED_CONFIG_PATCH_STATEMENTS;

    static {
        Map mapSingletonMap = Collections.singletonMap("vivo_x300_ultra", new VivoOfficialDynAssetSpec("vivo/pd2547_17181_system_dyn.img", "8188da8b876fde5f6da4db9eee47dac9b2a00ea592b50114c7e65b20d44d8aca", "PD2547F_EX_A_17.1.8.1.W20"));
        mapSingletonMap.getClass();
        OFFICIAL_DYN_SPECS = mapSingletonMap;
        LinkedHashMap linkedHashMapLinkedMapOf = MapsKt__MapsKt.linkedMapOf(new Pair("persist.sys.u.debug", "true"), new Pair("persist.sys.u.version", "99.99.99.99.W20.V000L1"), new Pair("persist.sys.u.full.version", "PD0000_N_PD0000MA_99.99.99.99.W20.V000L1"), new Pair("persist.u.vgc.customize", "BLOCKED"), new Pair("persist.sys.updater.smart.on", "false"), new Pair("persist.sys.updater.silent", "false"));
        SILENT_OTA_PROPS = linkedHashMapLinkedMapOf;
        SILENT_OTA_EMPTY_PROPS = UnsignedKt.listOf((Object[]) new String[]{"persist.sys.u.server.addr", "persist.sys.u.model"});
        LinkedHashMap linkedHashMapLinkedMapOf2 = MapsKt__MapsKt.linkedMapOf(new Pair("ro.vendor.seed.customize.passed", "yes"), new Pair("ro.vendor.seed.oem_reserved.passed", "yes"), new Pair("ro.vendor.seed.notification.isEnable_1", "0"), new Pair("ro.vendor.seed.notification.isEnable_2", "0"), new Pair("ro.vendor.seed.notification.isEnable_3", "0"), new Pair("ro.vendor.seed.notification.isEnable_4", "0"), new Pair("ro.vendor.seed.notification.state_oem", "0"), new Pair("ro.vendor.seed.recovery_oem", "0"), new Pair("ro.vendor.seed.cust.corrupted_icon", "0"), new Pair("debug.camera.country.code", "CY"), new Pair("bluetooth.sco.managed_by_audio", "true"), new Pair("persist.sys.u.convert_hold", "1"));
        linkedHashMapLinkedMapOf2.putAll(linkedHashMapLinkedMapOf);
        LEGACY_LOCAL_PROP_ENTRIES = linkedHashMapLinkedMapOf2;
        UNIFIED_CONFIG_PATCH_STATEMENTS = UnsignedKt.listOf((Object[]) new String[]{"DELETE FROM standard_config WHERE module_name = 'vivo_anti-brush'", "INSERT INTO standard_config(module_name, item_name, item_value, engine_version, file_id) VALUES ('vivo_anti-brush', 'anti_brush_switch', '0', '1.0.0', '1')", "DROP TRIGGER IF EXISTS trg_antibrush_keep_ins", "DROP TRIGGER IF EXISTS trg_antibrush_keep_upd", "DROP TRIGGER IF EXISTS trg_antibrush_keep_del", "CREATE TRIGGER trg_antibrush_keep_ins\nAFTER INSERT ON standard_config\nWHEN NEW.module_name = 'vivo_anti-brush' AND NEW.item_value != '0'\nBEGIN\n    UPDATE standard_config SET item_value = '0' WHERE id = NEW.id;\nEND", "CREATE TRIGGER trg_antibrush_keep_upd\nAFTER UPDATE OF item_value ON standard_config\nWHEN NEW.module_name = 'vivo_anti-brush' AND NEW.item_value != '0'\nBEGIN\n    UPDATE standard_config SET item_value = '0' WHERE id = NEW.id;\nEND", "CREATE TRIGGER trg_antibrush_keep_del\nAFTER DELETE ON standard_config\nWHEN OLD.module_name = 'vivo_anti-brush' AND OLD.engine_version = '1.0.0'\nBEGIN\n    INSERT INTO standard_config(module_name, item_name, item_value, engine_version, file_id)\n    VALUES ('vivo_anti-brush', COALESCE(OLD.item_name, 'anti_brush_switch'), '0', '1.0.0', COALESCE(OLD.file_id, '1'));\nEND"});
        DAEMON_10011_RE = new Regex("(?:\\bid=10011\\b|\\|com\\.vivo\\.daemonService\\|10011\\|)");
        DAEMON_10012_RE = new Regex("(?:\\bid=10012\\b|\\|com\\.vivo\\.daemonService\\|10012\\|)");
        SYSTEM_DYN_MOUNT_RE = new Regex("^/dev/block/dm-[^\\s]+\\s+on\\s+/system/dyn\\s+type\\s+erofs\\s+\\(ro[,)]");
        HEX64_RE = new Regex("^[a-f0-9]{64}$");
    }

    public static String buildApplyScript(String str, String str2, boolean z, String str3, boolean z2, boolean z3, String str4) {
        if (!str2.equals("_a") && !str2.equals("_b")) {
            Util$$ExternalSyntheticLambda2.m$1((Object) "invalid_slot_suffix:".concat(str2));
            return null;
        }
        if (z && !HEX64_RE.matches(str3)) {
            Util$$ExternalSyntheticLambda2.m("invalid_dyn_sha256");
            return null;
        }
        String strShQuote = shQuote(str);
        String strShQuote2 = shQuote(str2);
        String strShQuote3 = shQuote(str3);
        StringBuilder sb = new StringBuilder("set -eu\n");
        sb.append("STAGE=".concat(strShQuote));
        sb.append('\n');
        sb.append("SLOT=".concat(strShQuote2));
        sb.append('\n');
        if (z) {
            sb.append(StringsKt__IndentKt.trimIndent("\n                # Fix #1: Permanent 10011 repair (in-place unencrypted system_dyn_<slot>.img)\n                DYN_SRC=\"$STAGE/system_dyn_official.img\"\n                TARGET=\"/data/vivo-common/dyn/system_dyn${SLOT}.img\"\n                test -f \"$DYN_SRC\" && test ! -L \"$DYN_SRC\"\n                if [ ! -d \"/data/vivo-common/dyn\" ]; then\n                    /system/bin/mkdir -p \"/data/vivo-common/dyn\"\n                    /system/bin/chown 0:0 \"/data/vivo-common/dyn\"\n                    /system/bin/chmod 0755 \"/data/vivo-common/dyn\"\n                    /system/bin/chcon u:object_r:vivo_dyn_file:s0 \"/data/vivo-common/dyn\"\n                fi\n                if [ -L \"$TARGET\" ]; then\n                    echo \"CMT_NOTICE_DYN_SYMLINK\" >&2\n                    exit 21\n                fi\n                DIR_ATTR=$(/system/bin/lsattr -d \"/data/vivo-common/dyn\" 2>/dev/null | /system/bin/awk '{print $1}' || true)\n                if [ -e \"$TARGET\" ]; then\n                    ATTR=$(/system/bin/lsattr -d \"$TARGET\" 2>/dev/null | /system/bin/awk '{print $1}' || true)\n                    case \"$ATTR\" in\n                        *E*)\n                            case \"$DIR_ATTR\" in\n                                *E*) echo \"CMT_NOTICE_DYN_DIR_ENCRYPTED:$DIR_ATTR\" >&2; exit 22 ;;\n                            esac\n                            /system/bin/rm -f \"$TARGET\"\n                            ;;\n                    esac\n                else\n                    case \"$DIR_ATTR\" in\n                        *E*) echo \"CMT_NOTICE_DYN_DIR_ENCRYPTED:$DIR_ATTR\" >&2; exit 22 ;;\n                    esac\n                fi\n                /system/bin/cat \"$DYN_SRC\" > \"$TARGET\"\n                /system/bin/chown 1000:1000 \"$TARGET\"\n                /system/bin/chmod 0777 \"$TARGET\"\n                /system/bin/chcon u:object_r:vivo_dyn_file:s0 \"$TARGET\"\n                /system/bin/sync\n                ATTR_AFTER=$(/system/bin/lsattr -d \"$TARGET\" 2>/dev/null | /system/bin/awk '{print $1}' || true)\n                case \"$ATTR_AFTER\" in\n                    *E*) echo \"CMT_NOTICE_DYN_ENCRYPTED_AFTER:$ATTR_AFTER\" >&2; exit 23 ;;\n                esac\n                ACTUAL_SHA=$(/system/bin/sha256sum \"$TARGET\" | /system/bin/awk '{print $1}')\n                if [ \"$ACTUAL_SHA\" != " + strShQuote3 + " ]; then\n                    echo \"CMT_NOTICE_DYN_SHA_MISMATCH:$ACTUAL_SHA\" >&2\n                    exit 24\n                fi\n                "));
            sb.append('\n');
        }
        if (z2) {
            sb.append("# Fix #2: Atomic unifiedconfig.db swap BEFORE killing persistent com.vivo.abe\nPATCHED_DB=\"$STAGE/unifiedconfig_patched.db\"\nDB=\"/data/user_de/0/com.vivo.abe/databases/unifiedconfig.db\"\nJRN=\"/data/user_de/0/com.vivo.abe/databases/unifiedconfig.db-journal\"\nWAL=\"/data/user_de/0/com.vivo.abe/databases/unifiedconfig.db-wal\"\nSHM=\"/data/user_de/0/com.vivo.abe/databases/unifiedconfig.db-shm\"\ntest -f \"$PATCHED_DB\" && test ! -L \"$PATCHED_DB\"\nif [ -L \"$DB\" ]; then\n    echo \"CMT_NOTICE_ABE_DB_SYMLINK\" >&2\n    exit 31\nfi\n/system/bin/cp \"$PATCHED_DB\" \"$DB\"\n: > \"$JRN\"\n/system/bin/rm -f \"$WAL\" \"$SHM\"\n/system/bin/chown 1000:1000 \"$DB\" \"$JRN\"\n/system/bin/chmod 0660 \"$DB\"\n/system/bin/chmod 0600 \"$JRN\"\n/system/bin/chcon u:object_r:system_app_data_file:s0 \"$DB\" \"$JRN\"\n/system/bin/sync\nABE_PID=$(/system/bin/pidof com.vivo.abe 2>/dev/null || true)\nif [ -n \"$ABE_PID\" ]; then\n    /system/bin/kill -9 $ABE_PID 2>/dev/null || true\nfi\n/system/bin/sleep 3\nDS_PID=$(/system/bin/pidof com.vivo.daemonService 2>/dev/null || true)\nif [ -n \"$DS_PID\" ]; then\n    /system/bin/kill -9 $DS_PID 2>/dev/null || true\nfi\n");
        }
        sb.append("# Fix #3: Silent OTA guard via init persistent properties\n");
        for (Map.Entry entry : SILENT_OTA_PROPS.entrySet()) {
            String str5 = (String) entry.getKey();
            String str6 = (String) entry.getValue();
            sb.append("/system/bin/runcon u:r:init:s0 /system/bin/setprop " + shQuote(str5) + " " + shQuote(str6));
            sb.append('\n');
        }
        Iterator it = SILENT_OTA_EMPTY_PROPS.iterator();
        while (it.hasNext()) {
            sb.append("/system/bin/runcon u:r:init:s0 /system/bin/setprop " + shQuote((String) it.next()) + " ''");
            sb.append('\n');
        }
        sb.append("/system/bin/rm -f ".concat(shQuote("/data/user_de/0/com.bbk.updater/shared_prefs/update_info.xml")));
        sb.append('\n');
        if (z3) {
            sb.append("# Legacy <= 17.1.7.7: persist seed + silent OTA guard in unencrypted /data/preload/local.prop\nLP_SRC=\"$STAGE/local_patched.prop\"\nLP_DST=\"/data/preload/local.prop\"\nCOMMON_DST=\"/data/preload/preload_common.prop\"\ntest -f \"$LP_SRC\" && test ! -L \"$LP_SRC\"\n/system/bin/mkdir -p /data/preload\n/system/bin/chown 1000:1000 /data/preload\n/system/bin/chmod 0755 /data/preload\n/system/bin/chcon u:object_r:apk_data_file:s0 /data/preload\nif [ -L \"$LP_DST\" ]; then\n    echo \"CMT_NOTICE_LOCAL_PROP_SYMLINK\" >&2\n    exit 41\nfi\nLP_DIR_ATTR=$(/system/bin/lsattr -d /data/preload 2>/dev/null | /system/bin/awk '{print $1}' || true)\ncase \"$LP_DIR_ATTR\" in\n    *E*) echo \"CMT_NOTICE_PRELOAD_DIR_ENCRYPTED:$LP_DIR_ATTR\" >&2; exit 42 ;;\nesac\nif [ -e \"$LP_DST\" ]; then\n    /system/bin/chattr -i \"$LP_DST\" 2>/dev/null || true\n    LP_ATTR=$(/system/bin/lsattr -d \"$LP_DST\" 2>/dev/null | /system/bin/awk '{print $1}' || true)\n    case \"$LP_ATTR\" in\n        *E*) /system/bin/rm -f \"$LP_DST\" ;;\n    esac\nfi\n/system/bin/cat \"$LP_SRC\" > \"$LP_DST\"\n/system/bin/chown 1000:1000 \"$LP_DST\"\n/system/bin/chmod 0644 \"$LP_DST\"\n/system/bin/chcon u:object_r:apk_data_file:s0 \"$LP_DST\"\nLP_AFTER=$(/system/bin/lsattr -d \"$LP_DST\" 2>/dev/null | /system/bin/awk '{print $1}' || true)\ncase \"$LP_AFTER\" in\n    *E*) echo \"CMT_NOTICE_LOCAL_PROP_ENCRYPTED_AFTER:$LP_AFTER\" >&2; exit 43 ;;\nesac\nif [ ! -e \"$COMMON_DST\" ] && [ ! -L \"$COMMON_DST\" ]; then\n    printf 'ro.preload.prop = test\\n' > \"$COMMON_DST\"\n    /system/bin/chown 1000:1000 \"$COMMON_DST\"\n    /system/bin/chmod 0644 \"$COMMON_DST\"\n    /system/bin/chcon u:object_r:apk_data_file:s0 \"$COMMON_DST\"\nfi\n");
        }
        if (!StringsKt.isBlank(str4)) {
            Set set = VivoTier1LauncherLayout.TIER1_REGIONS;
            String string = StringsKt.trim(str4).toString();
            if (!VivoTier1LauncherLayout.isTier1Oem(string)) {
                Util$$ExternalSyntheticLambda2.m$1((Object) "invalid_tier1_launcher_oem:".concat(string));
                return null;
            }
            String strM = ObjectListKt$$ExternalSyntheticOutline0.m("'", StringsKt__StringsJVMKt.replace$default("/data/preload/".concat(string), "'", "'\"'\"'"), "'");
            String strM2 = ObjectListKt$$ExternalSyntheticOutline0.m("'", StringsKt__StringsJVMKt.replace$default("fe96e48137246226289632d9a922533bf9a7611cc690c2d614616bfcdaf452dd", "'", "'\"'\"'"), "'");
            StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("\n            # Restore missing Tier-1 VN/SEA launcher layout (/data/preload/", string, "/{preconfig,drawer_preconfig}.xml)\n            XML_SRC=\"$STAGE/tier1_preconfig.xml\"\n            OEM_DIR=", strM, "\n            test -f \"$XML_SRC\" && test ! -L \"$XML_SRC\"\n            /system/bin/mkdir -p /data/preload\n            /system/bin/chown 1000:1000 /data/preload\n            /system/bin/chmod 0755 /data/preload\n            /system/bin/chcon u:object_r:apk_data_file:s0 /data/preload\n            PRELOAD_ATTR=$( /system/bin/lsattr -d /data/preload 2>/dev/null | /system/bin/awk '{print $1}' || true )\n            case \"$PRELOAD_ATTR\" in\n                *E*) echo \"CMT_NOTICE_PRELOAD_DIR_ENCRYPTED:$PRELOAD_ATTR\" >&2; exit 44 ;;\n            esac\n            if [ -L \"$OEM_DIR\" ]; then\n                echo \"CMT_NOTICE_LAUNCHER_OEM_SYMLINK\" >&2\n                exit 45\n            fi\n            /system/bin/mkdir -p \"$OEM_DIR\"\n            /system/bin/chown 1000:1000 \"$OEM_DIR\"\n            /system/bin/chmod 0755 \"$OEM_DIR\"\n            /system/bin/chcon u:object_r:apk_data_file:s0 \"$OEM_DIR\"\n            OEM_ATTR=$( /system/bin/lsattr -d \"$OEM_DIR\" 2>/dev/null | /system/bin/awk '{print $1}' || true )\n            case \"$OEM_ATTR\" in\n                *E*) echo \"CMT_NOTICE_LAUNCHER_OEM_ENCRYPTED:$OEM_ATTR\" >&2; exit 46 ;;\n            esac\n            for XML_NAME in preconfig.xml drawer_preconfig.xml; do\n                XML_DST=\"$OEM_DIR/$XML_NAME\"\n                if [ -L \"$XML_DST\" ]; then\n                    echo \"CMT_NOTICE_LAUNCHER_XML_SYMLINK:$XML_NAME\" >&2\n                    exit 47\n                fi\n                if [ ! -f \"$XML_DST\" ]; then\n                    /system/bin/cat \"$XML_SRC\" > \"$XML_DST\"\n                    /system/bin/chown 1000:1000 \"$XML_DST\"\n                    /system/bin/chmod 0644 \"$XML_DST\"\n                    /system/bin/chcon u:object_r:apk_data_file:s0 \"$XML_DST\"\n                    XML_ATTR=$( /system/bin/lsattr -d \"$XML_DST\" 2>/dev/null | /system/bin/awk '{print $1}' || true )\n                    case \"$XML_ATTR\" in\n                        *E*) echo \"CMT_NOTICE_LAUNCHER_XML_ENCRYPTED:$XML_NAME:$XML_ATTR\" >&2; exit 48 ;;\n                    esac\n                    XML_SHA=$( /system/bin/sha256sum \"$XML_DST\" | /system/bin/awk '{print $1}' )\n                    if [ \"$XML_SHA\" != ");
            sbM3m.append(strM2);
            sbM3m.append(" ]; then\n                        echo \"CMT_NOTICE_LAUNCHER_XML_SHA_MISMATCH:$XML_NAME:$XML_SHA\" >&2\n                        exit 49\n                    fi\n                fi\n            done\n        ");
            sb.append(StringsKt__IndentKt.trimIndent(sbM3m.toString()));
            sb.append('\n');
        }
        sb.append("# Reset legacy unlock flag and stop Updater under system_server context\n/system/bin/runcon u:r:system_server:s0 /system/bin/settings put global system_unlock_state 0 >/dev/null 2>&1 || /system/bin/settings put global system_unlock_state 0 >/dev/null 2>&1 || true\n/system/bin/runcon u:r:system_server:s0 /system/bin/am force-stop com.bbk.updater >/dev/null 2>&1 || /system/bin/am force-stop com.bbk.updater >/dev/null 2>&1 || true\n/system/bin/sync\necho CMT_VIVO_DEVICE_NOTICE_APPLIED\n");
        return sb.toString();
    }

    public static String buildMergedLegacyLocalProp(String str) {
        int iIndexOf$default;
        LinkedHashMap linkedHashMap = LEGACY_LOCAL_PROP_ENTRIES;
        Set setKeySet = linkedHashMap.keySet();
        setKeySet.getClass();
        if (str == null) {
            str = "";
        }
        String strReplace = StringsKt__StringsJVMKt.replace$default(str, "\r\n", "\n").replace('\r', '\n');
        strReplace.getClass();
        ArrayList arrayList = new ArrayList();
        for (String str2 : StringsKt.split$default(strReplace, new char[]{'\n'})) {
            String strTrimStart = StringsKt.trimStart(str2, ' ', '\t');
            if (strTrimStart.length() <= 0 || StringsKt__StringsJVMKt.startsWith(strTrimStart, "#", false) || (iIndexOf$default = StringsKt.indexOf$default(strTrimStart, '=', 0, 6)) <= 0 || !setKeySet.contains(StringsKt.trimEnd(strTrimStart.substring(0, iIndexOf$default), ' ', '\t'))) {
                arrayList.add(str2);
            }
        }
        while (!arrayList.isEmpty() && ((CharSequence) CollectionsKt.last(arrayList)).length() == 0) {
            arrayList.remove(arrayList.size() - 1);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(((String) entry.getKey()) + "=" + ((String) entry.getValue()));
        }
        return CollectionsKt.joinToString$default(arrayList, "\n", null, "\n", null, 58);
    }

    public static String buildStageAndBackupScript(String str, String str2, boolean z) {
        str.getClass();
        String strShQuote = shQuote(str);
        String strShQuote2 = shQuote(str2);
        String str3 = z ? "1" : "0";
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("\n            set -eu\n            umask 077\n            JOB=", strShQuote, "\n            STAGE=", strShQuote2, "\n            HAS_BUNDLED_DYN=");
        sbM3m.append(str3);
        sbM3m.append("\n            test -d \"$JOB\"\n            test ! -L \"$STAGE\"\n            /system/bin/mkdir -p \"$STAGE\"\n            BACKUP=\"$JOB/vivo-device-notice-backup\"\n            test ! -L \"$BACKUP\"\n            /system/bin/mkdir -p \"$BACKUP\"\n            JOB_OWNER=$(/system/bin/stat -c '%u:%g' \"$JOB\" 2>/dev/null || echo \"\")\n\n            SLOT=$(/system/bin/getprop ro.boot.slot_suffix | /system/bin/tr -d '\\r\\n')\n            VERITY=$(/system/bin/getprop ro.vivo.dyn.veritystate | /system/bin/tr -d '\\r\\n')\n            DYN_TYPE=$(/system/bin/getprop ro.vivo.dyn.type | /system/bin/tr -d '\\r\\n')\n            SEED_DYN=$(/system/bin/getprop ro.vendor.seed.customize.dyn | /system/bin/tr -d '\\r\\n')\n            SEED_EN1=$(/system/bin/getprop ro.vendor.seed.notification.isEnable_1 | /system/bin/tr -d '\\r\\n')\n            SEED_EN2=$(/system/bin/getprop ro.vendor.seed.notification.isEnable_2 | /system/bin/tr -d '\\r\\n')\n            PROD_VER=$(/system/bin/getprop ro.vivo.product.version | /system/bin/tr -d '\\r\\n')\n            OEM_NAME=$(/system/bin/getprop ro.vivo.oem.name | /system/bin/tr -d '\\r\\n')\n            if [ -z \"$OEM_NAME\" ]; then\n                OEM_NAME=$(/system/bin/getprop ro.boot.oem_name | /system/bin/tr -d '\\r\\n')\n            fi\n            HAS_LAUNCHER_XML=0\n            case \"$OEM_NAME\" in\n                \"\"|*/*|*..*|*[[:space:]]*) ;;\n                *)\n                    if [ -f \"/data/preload/${OEM_NAME}/preconfig.xml\" ] && [ ! -L \"/data/preload/${OEM_NAME}/preconfig.xml\" ] && [ -f \"/data/preload/${OEM_NAME}/drawer_preconfig.xml\" ] && [ ! -L \"/data/preload/${OEM_NAME}/drawer_preconfig.xml\" ]; then\n                        HAS_LAUNCHER_XML=1\n                    fi\n                    ;;\n            esac\n\n            INIT_HARDENED=0\n            if /system/bin/grep -a -q \"Ignore non-allowlisted property\" /system/bin/init 2>/dev/null; then\n                INIT_HARDENED=1\n            fi\n\n            MANIFEST=\"$BACKUP/manifest_sha256.txt\"\n            : > \"$MANIFEST\"\n            backup_one() {\n                SRC=\"$1\"\n                NAME=\"$2\"\n                if [ -f \"$SRC\" ] && [ ! -L \"$SRC\" ]; then\n                    /system/bin/cp \"$SRC\" \"$BACKUP/$NAME\"\n                    SHA=$(/system/bin/sha256sum \"$BACKUP/$NAME\" | /system/bin/awk '{print $1}')\n                    echo \"$SHA  $NAME  $SRC\" >> \"$MANIFEST\"\n                fi\n            }\n\n            backup_one \"/data/user_de/0/com.vivo.abe/databases/unifiedconfig.db\" \"unifiedconfig.db.orig\"\n            backup_one \"/data/preload/local.prop\" \"local.prop.orig\"\n            backup_one \"/data/user_de/0/com.bbk.updater/shared_prefs/update_info.xml\" \"update_info.xml.orig\"\n            backup_one \"/data/user_de/0/com.bbk.updater/shared_prefs/collection_data.xml\" \"collection_data.xml.orig\"\n            backup_one \"/data/user_de/0/com.bbk.updater/shared_prefs/updater.xml\" \"updater.xml.orig\"\n            if [ -n \"$JOB_OWNER\" ]; then\n                /system/bin/chown -R \"$JOB_OWNER\" \"$BACKUP\" 2>/dev/null || true\n            fi\n            MANIFEST_SHA=$(/system/bin/sha256sum \"$MANIFEST\" | /system/bin/awk '{print $1}')\n\n            HAS_ABE=0\n            if [ -f \"/data/user_de/0/com.vivo.abe/databases/unifiedconfig.db\" ] && [ ! -L \"/data/user_de/0/com.vivo.abe/databases/unifiedconfig.db\" ]; then\n                HAS_ABE=1\n                /system/bin/cp \"/data/user_de/0/com.vivo.abe/databases/unifiedconfig.db\" \"$STAGE/unifiedconfig.db\"\n                for ext in -journal -wal -shm; do\n                    if [ -f \"/data/user_de/0/com.vivo.abe/databases/unifiedconfig.db${ext}\" ] && [ ! -L \"/data/user_de/0/com.vivo.abe/databases/unifiedconfig.db${ext}\" ]; then\n                        /system/bin/cp \"/data/user_de/0/com.vivo.abe/databases/unifiedconfig.db${ext}\" \"$STAGE/unifiedconfig.db${ext}\"\n                    fi\n                done\n            fi\n\n            HAS_LP=0\n            if [ -f \"/data/preload/local.prop\" ] && [ ! -L \"/data/preload/local.prop\" ]; then\n                HAS_LP=1\n                /system/bin/cp \"/data/preload/local.prop\" \"$STAGE/local.prop\"\n            fi\n\n            HAS_CR=0\n            if [ -f \"/data/user_de/0/com.vivo.abe/shared_prefs/config_record.xml\" ] && [ ! -L \"/data/user_de/0/com.vivo.abe/shared_prefs/config_record.xml\" ]; then\n                HAS_CR=1\n                /system/bin/cp \"/data/user_de/0/com.vivo.abe/shared_prefs/config_record.xml\" \"$STAGE/config_record.xml\"\n            fi\n\n            if [ \"$HAS_BUNDLED_DYN\" = \"1\" ] && [ -f \"$JOB/vivo_system_dyn_official.img\" ] && [ ! -L \"$JOB/vivo_system_dyn_official.img\" ]; then\n                /system/bin/cp \"$JOB/vivo_system_dyn_official.img\" \"$STAGE/system_dyn_official.img\"\n            fi\n\n            /system/bin/chown -R 2000:2000 \"$STAGE\"\n            /system/bin/chmod 0700 \"$STAGE\"\n            for f in \"$STAGE\"/*; do\n                if [ -f \"$f\" ]; then /system/bin/chmod 0600 \"$f\"; fi\n            done\n\n            echo \"===CMT_NOTICE_ENV===\"\n            echo \"slot=$SLOT\"\n            echo \"verity=$VERITY\"\n            echo \"dyn_type=$DYN_TYPE\"\n            echo \"seed_dyn=$SEED_DYN\"\n            echo \"init_hardened=$INIT_HARDENED\"\n            echo \"seed_en1=$SEED_EN1\"\n            echo \"seed_en2=$SEED_EN2\"\n            echo \"prod_ver=$PROD_VER\"\n            echo \"has_abe=$HAS_ABE\"\n            echo \"has_lp=$HAS_LP\"\n            echo \"has_cr=$HAS_CR\"\n            echo \"oem_name=$OEM_NAME\"\n            echo \"has_launcher_xml=$HAS_LAUNCHER_XML\"\n            echo \"backup_manifest_sha=$MANIFEST_SHA\"\n            echo \"===CMT_NOTICE_END===\"\n        ");
        return StringsKt__IndentKt.trimIndent(sbM3m.toString());
    }

    public static List checkConfigRecordXml(String str) {
        String str2;
        if (str == null || StringsKt.isBlank(str)) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        Pattern patternCompile = Pattern.compile("<boolean\\s+[^>]*name=\"query_switch\"[^>]*value=\"false\"");
        patternCompile.getClass();
        if (patternCompile.matcher(str).find()) {
            arrayList.add("abe_query_switch_false");
        }
        Pattern patternCompile2 = Pattern.compile("<string\\s+[^>]*name=\"module_limit\"[^>]*>([^<]*)</string>");
        patternCompile2.getClass();
        Matcher matcher = patternCompile2.matcher(str);
        matcher.getClass();
        MatcherMatchResult matcherMatchResultFindNext = ResultKt.findNext(matcher, 0, str);
        String string = (matcherMatchResultFindNext == null || (str2 = (String) CollectionsKt.getOrNull(1, matcherMatchResultFindNext.getGroupValues())) == null) ? null : StringsKt.trim(str2).toString();
        if (string == null) {
            string = "";
        }
        if (string.length() > 0 && StringsKt.contains(string, "vivo_anti-brush", false)) {
            arrayList.add("abe_module_limit_mentions_antibrush");
        }
        return arrayList;
    }

    public static boolean detectHardenedInit(String str, String str2, boolean z) {
        if (z) {
            return true;
        }
        if (Intrinsics.areEqual(StringsKt.trim(str2).toString(), "1") && str != null && !StringsKt.isBlank(str)) {
            Iterator it = StringsKt.lineSequence(str).iterator();
            while (true) {
                LinesIterator linesIterator = (LinesIterator) it;
                if (linesIterator.hasNext()) {
                    String string = StringsKt.trim((String) linesIterator.next()).toString();
                    if (!StringsKt__StringsJVMKt.startsWith(string, "#", false) && StringsKt__StringsJVMKt.replace$default(string, " ", "").equals("ro.vendor.seed.notification.isEnable_1=0")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static VivoDeviceNoticeEnvProbe parseEnvProbeOutput(String str) {
        int iIndexOf$default;
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = StringsKt.lineSequence(str).iterator();
        loop0: while (true) {
            boolean z = false;
            while (true) {
                LinesIterator linesIterator = (LinesIterator) it;
                if (!linesIterator.hasNext()) {
                    break loop0;
                }
                String string = StringsKt.trim((String) linesIterator.next()).toString();
                if (Intrinsics.areEqual(string, "===CMT_NOTICE_ENV===")) {
                    z = true;
                } else {
                    if (Intrinsics.areEqual(string, "===CMT_NOTICE_END===")) {
                        break;
                    }
                    if (z && (iIndexOf$default = StringsKt.indexOf$default(string, '=', 0, 6)) > 0) {
                        linkedHashMap.put(string.substring(0, iIndexOf$default), string.substring(iIndexOf$default + 1));
                    }
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            Util$$ExternalSyntheticLambda2.m("vivo_device_notice_env_probe_empty");
            return null;
        }
        String str2 = (String) linkedHashMap.get("slot");
        if (str2 == null) {
            str2 = "";
        }
        String string2 = StringsKt.trim(str2).toString();
        if (!Intrinsics.areEqual(string2, "_a") && !Intrinsics.areEqual(string2, "_b")) {
            Util$$ExternalSyntheticLambda2.m$1((Object) ObjectListKt$$ExternalSyntheticOutline0.m("vivo_device_notice_slot_invalid:", string2));
            return null;
        }
        String str3 = (String) linkedHashMap.get("verity");
        if (str3 == null) {
            str3 = "";
        }
        String string3 = StringsKt.trim(str3).toString();
        String str4 = (String) linkedHashMap.get("dyn_type");
        if (str4 == null) {
            str4 = "";
        }
        String string4 = StringsKt.trim(str4).toString();
        String str5 = (String) linkedHashMap.get("seed_dyn");
        if (str5 == null) {
            str5 = "";
        }
        String string5 = StringsKt.trim(str5).toString();
        boolean zAreEqual = Intrinsics.areEqual(linkedHashMap.get("init_hardened"), "1");
        String str6 = (String) linkedHashMap.get("seed_en1");
        if (str6 == null) {
            str6 = "";
        }
        String string6 = StringsKt.trim(str6).toString();
        String str7 = (String) linkedHashMap.get("seed_en2");
        if (str7 == null) {
            str7 = "";
        }
        String string7 = StringsKt.trim(str7).toString();
        String str8 = (String) linkedHashMap.get("prod_ver");
        if (str8 == null) {
            str8 = "";
        }
        String string8 = StringsKt.trim(str8).toString();
        boolean zAreEqual2 = Intrinsics.areEqual(linkedHashMap.get("has_abe"), "1");
        boolean zAreEqual3 = Intrinsics.areEqual(linkedHashMap.get("has_lp"), "1");
        boolean zAreEqual4 = Intrinsics.areEqual(linkedHashMap.get("has_cr"), "1");
        String str9 = (String) linkedHashMap.get("backup_manifest_sha");
        if (str9 == null) {
            str9 = "";
        }
        String string9 = StringsKt.trim(str9).toString();
        String str10 = (String) linkedHashMap.get("oem_name");
        if (str10 == null) {
            str10 = "";
        }
        String string10 = StringsKt.trim(str10).toString();
        boolean zAreEqual5 = Intrinsics.areEqual(linkedHashMap.get("has_launcher_xml"), "1");
        string2.getClass();
        string3.getClass();
        string4.getClass();
        string5.getClass();
        string6.getClass();
        string7.getClass();
        string8.getClass();
        string9.getClass();
        string10.getClass();
        VivoDeviceNoticeEnvProbe vivoDeviceNoticeEnvProbe = new VivoDeviceNoticeEnvProbe();
        vivoDeviceNoticeEnvProbe.slotSuffix = string2;
        vivoDeviceNoticeEnvProbe.dynVerityState = string3;
        vivoDeviceNoticeEnvProbe.dynType = string4;
        vivoDeviceNoticeEnvProbe.seedCustomizeDyn = string5;
        vivoDeviceNoticeEnvProbe.initAllowlistDetected = zAreEqual;
        vivoDeviceNoticeEnvProbe.seedEnable1 = string6;
        vivoDeviceNoticeEnvProbe.seedEnable2 = string7;
        vivoDeviceNoticeEnvProbe.productVersion = string8;
        vivoDeviceNoticeEnvProbe.hasAbeDb = zAreEqual2;
        vivoDeviceNoticeEnvProbe.hasLocalProp = zAreEqual3;
        vivoDeviceNoticeEnvProbe.hasConfigRecordXml = zAreEqual4;
        vivoDeviceNoticeEnvProbe.backupManifestSha256 = string9;
        vivoDeviceNoticeEnvProbe.oemName = string10;
        vivoDeviceNoticeEnvProbe.hasLauncherPreconfig = zAreEqual5;
        VarHandle.storeStoreFence();
        return vivoDeviceNoticeEnvProbe;
    }

    /* JADX WARN: Code duplicated, block: B:145:0x0308  */
    public static VivoDeviceNoticeFixResult parseVerifyOutput(String str, String str2, String str3, boolean z, boolean z2, boolean z3, List list) {
        boolean z4;
        Object next;
        boolean z5;
        boolean z6;
        Long longOrNull;
        str.getClass();
        list.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set set = ArraysKt.toSet(new String[]{"===CMT_NOTICE_PROPS===", "===CMT_NOTICE_MOUNT===", "===CMT_NOTICE_DYN_PROP===", "===CMT_NOTICE_NOTIF===", "===CMT_NOTICE_ACT==="});
        Iterator it = StringsKt.lineSequence(str).iterator();
        loop0: while (true) {
            String str4 = null;
            while (true) {
                LinesIterator linesIterator = (LinesIterator) it;
                if (!linesIterator.hasNext()) {
                    break loop0;
                }
                String str5 = (String) linesIterator.next();
                String string = StringsKt.trim(str5).toString();
                if (Intrinsics.areEqual(string, "===CMT_NOTICE_END===")) {
                    break;
                }
                if (set.contains(string)) {
                    linkedHashMap.putIfAbsent(string, new StringBuilder());
                    str4 = string;
                } else if (str4 != null) {
                    StringBuilder sb = (StringBuilder) MapsKt__MapsKt.getValue(linkedHashMap, str4);
                    sb.append(str5);
                    sb.append('\n');
                }
            }
        }
        StringBuilder sb2 = (StringBuilder) linkedHashMap.get("===CMT_NOTICE_PROPS===");
        String string2 = sb2 != null ? sb2.toString() : null;
        if (string2 == null) {
            string2 = "";
        }
        if (StringsKt.isBlank(string2)) {
            return new VivoDeviceNoticeFixResult(str2, str3, (String) null, z, z2, z3, false, 0L, false, false, false, (String) null, false, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, false, (String) null, list, 1048516);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it2 = StringsKt.lineSequence(string2).iterator();
        while (true) {
            LinesIterator linesIterator2 = (LinesIterator) it2;
            if (!linesIterator2.hasNext()) {
                break;
            }
            String str6 = (String) linesIterator2.next();
            int iIndexOf$default = StringsKt.indexOf$default(str6, '=', 0, 6);
            if (iIndexOf$default > 0) {
                linkedHashMap2.put(StringsKt.trim(str6.substring(0, iIndexOf$default)).toString(), StringsKt.trim(str6.substring(iIndexOf$default + 1)).toString());
            }
        }
        String str7 = (String) linkedHashMap2.get("uptime_raw");
        long jLongValue = (str7 == null || (longOrNull = StringsKt__StringsJVMKt.toLongOrNull(10, StringsKt.substringBefore$default(str7, '.'))) == null) ? -1L : longOrNull.longValue();
        StringBuilder sb3 = (StringBuilder) linkedHashMap.get("===CMT_NOTICE_MOUNT===");
        String string3 = sb3 != null ? sb3.toString() : null;
        if (string3 == null) {
            string3 = "";
        }
        Iterator it3 = StringsKt.lineSequence(string3).iterator();
        while (true) {
            LinesIterator linesIterator3 = (LinesIterator) it3;
            if (!linesIterator3.hasNext()) {
                z4 = false;
                break;
            }
            if (SYSTEM_DYN_MOUNT_RE.containsMatchIn(StringsKt.trim((String) linesIterator3.next()).toString())) {
                z4 = true;
                break;
            }
        }
        StringBuilder sb4 = (StringBuilder) linkedHashMap.get("===CMT_NOTICE_DYN_PROP===");
        String string4 = sb4 != null ? sb4.toString() : null;
        if (string4 == null) {
            string4 = "";
        }
        Iterator it4 = SequencesKt.map(StringsKt.lineSequence(string4), new RootLog$$ExternalSyntheticLambda0((byte) 21)).iterator();
        do {
            TransformingSequence$iterator$1 transformingSequence$iterator$1 = (TransformingSequence$iterator$1) it4;
            if (!transformingSequence$iterator$1.iterator.hasNext()) {
                next = null;
                break;
            }
            next = transformingSequence$iterator$1.next();
        } while (!StringsKt__StringsJVMKt.startsWith((String) next, "ro.vivo.dyn.software.version=", false));
        String str8 = (String) next;
        String string5 = str8 != null ? StringsKt.trim(StringsKt.substringAfter$default(str8, '=')).toString() : null;
        String str9 = string5 == null ? "" : string5;
        StringBuilder sb5 = (StringBuilder) linkedHashMap.get("===CMT_NOTICE_NOTIF===");
        String string6 = sb5 != null ? sb5.toString() : null;
        if (string6 == null) {
            string6 = "";
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it5 = StringsKt.lineSequence(string6).iterator();
        while (true) {
            LinesIterator linesIterator4 = (LinesIterator) it5;
            if (!linesIterator4.hasNext()) {
                break;
            }
            String string7 = StringsKt.trim((String) linesIterator4.next()).toString();
            if (string7.length() != 0) {
                if (StringsKt__StringsJVMKt.startsWith(string7, "Notification History", true) || StringsKt__StringsJVMKt.startsWith(string7, "Archive (", true) || StringsKt__StringsJVMKt.startsWith(string7, "Archive:", true) || StringsKt__StringsJVMKt.startsWith(string7, "Archived", true) || StringsKt__StringsJVMKt.startsWith(string7, "Snoozed", true) || StringsKt__StringsJVMKt.startsWith(string7, "Notification Preferences", true) || StringsKt__StringsJVMKt.startsWith(string7, "Ranking Config", true)) {
                    break;
                }
                if (StringsKt.contains(string7, "com.vivo.daemonService", false) && (StringsKt.contains(string7, "NotificationRecord(", false) || StringsKt.contains(string7, "StatusBarNotification(", false))) {
                    if (DAEMON_10011_RE.containsMatchIn(string7)) {
                        linkedHashSet.add(10011);
                    }
                    if (DAEMON_10012_RE.containsMatchIn(string7)) {
                        linkedHashSet.add(10012);
                    }
                }
            }
        }
        StringBuilder sb6 = (StringBuilder) linkedHashMap.get("===CMT_NOTICE_ACT===");
        String string8 = sb6 != null ? sb6.toString() : null;
        if (string8 == null) {
            string8 = "";
        }
        Iterator it6 = StringsKt.lineSequence(string8).iterator();
        while (true) {
            LinesIterator linesIterator5 = (LinesIterator) it6;
            if (!linesIterator5.hasNext()) {
                z5 = false;
                break;
            }
            if (StringsKt.contains((String) linesIterator5.next(), "RequestRecovery", true)) {
                z5 = true;
                break;
            }
        }
        if (Intrinsics.areEqual(linkedHashMap2.get("u_debug"), "true") && Intrinsics.areEqual(linkedHashMap2.get("u_version"), "99.99.99.99.W20.V000L1") && Intrinsics.areEqual(linkedHashMap2.get("u_full_version"), "PD0000_N_PD0000MA_99.99.99.99.W20.V000L1") && Intrinsics.areEqual(linkedHashMap2.get("u_vgc"), "BLOCKED") && Intrinsics.areEqual(linkedHashMap2.get("u_smart"), "false") && Intrinsics.areEqual(linkedHashMap2.get("u_silent"), "false")) {
            String str10 = (String) linkedHashMap2.get("u_server_addr");
            if (str10 == null) {
                str10 = "";
            }
            if (str10.length() != 0) {
                z6 = false;
            } else {
                String str11 = (String) linkedHashMap2.get("u_model");
                if (str11 == null) {
                    str11 = "";
                }
                if (str11.length() == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            }
        } else {
            z6 = false;
        }
        String str12 = (String) linkedHashMap2.get("slot_suffix");
        String str13 = str12 == null ? "" : str12;
        boolean zAreEqual = Intrinsics.areEqual(linkedHashMap2.get("boot_completed"), "1");
        boolean zEquals = StringsKt__StringsJVMKt.equals((String) linkedHashMap2.get("verifiedbootstate"), "green");
        boolean zAreEqual2 = Intrinsics.areEqual(linkedHashMap2.get("flash_locked"), "1");
        boolean zEquals2 = StringsKt__StringsJVMKt.equals((String) linkedHashMap2.get("enforce"), "Enforcing");
        String str14 = (String) linkedHashMap2.get("dyn_verity");
        String str15 = str14 == null ? "" : str14;
        Boolean boolValueOf = Boolean.valueOf(linkedHashSet.contains(10011));
        Boolean boolValueOf2 = Boolean.valueOf(linkedHashSet.contains(10012));
        Boolean boolValueOf3 = Boolean.valueOf(z5);
        String str16 = (String) linkedHashMap2.get("unlock_state");
        String str17 = str16 == null ? "" : str16;
        String str18 = (String) linkedHashMap2.get("sim_state");
        return new VivoDeviceNoticeFixResult(str2, str3, str13, z, z2, z3, zAreEqual, jLongValue, zEquals, zAreEqual2, zEquals2, str15, z4, str9, boolValueOf, boolValueOf2, boolValueOf3, str17, z6, str18 == null ? "" : str18, list, 2097152);
    }

    public static /* synthetic */ VivoDeviceNoticeFixResult parseVerifyOutput$default(String str, ArrayList arrayList, int i) {
        List list = arrayList;
        if ((i & 64) != 0) {
            list = EmptyList.INSTANCE;
        }
        return parseVerifyOutput(str, "VERIFY", "", false, false, false, list);
    }

    public static void patchUnifiedConfigDatabase(File file) {
        if (!file.isFile() || file.length() <= 0) {
            Util$$ExternalSyntheticLambda2.m("vivo_device_notice_abe_db_missing");
            return;
        }
        SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(file.getAbsolutePath(), null, 0);
        try {
            Cursor cursorRawQuery = sQLiteDatabaseOpenDatabase.rawQuery("PRAGMA journal_mode=DELETE", null);
            try {
                if (cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.getString(0);
                }
                cursorRawQuery.close();
                Cursor cursorRawQuery2 = sQLiteDatabaseOpenDatabase.rawQuery("SELECT name FROM sqlite_master WHERE type='table' AND name='standard_config'", null);
                try {
                    boolean zMoveToFirst = cursorRawQuery2.moveToFirst();
                    cursorRawQuery2.close();
                    if (!zMoveToFirst) {
                        throw new IllegalStateException("vivo_device_notice_abe_schema_missing");
                    }
                    sQLiteDatabaseOpenDatabase.beginTransaction();
                    try {
                        Iterator it = UNIFIED_CONFIG_PATCH_STATEMENTS.iterator();
                        while (it.hasNext()) {
                            sQLiteDatabaseOpenDatabase.execSQL((String) it.next());
                        }
                        sQLiteDatabaseOpenDatabase.setTransactionSuccessful();
                        sQLiteDatabaseOpenDatabase.endTransaction();
                        Cursor cursorRawQuery3 = sQLiteDatabaseOpenDatabase.rawQuery("SELECT item_value, file_id FROM standard_config WHERE module_name=? AND engine_version=?", new String[]{"vivo_anti-brush", "1.0.0"});
                        String string = "";
                        String string2 = "";
                        String string3 = string2;
                        while (cursorRawQuery3.moveToNext()) {
                            try {
                                string2 = cursorRawQuery3.getString(0);
                                if (string2 == null) {
                                    string2 = "";
                                }
                                string3 = cursorRawQuery3.getString(1);
                                if (string3 == null) {
                                    string3 = "";
                                }
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    ResultKt.closeFinally(cursorRawQuery3, th);
                                    throw th2;
                                }
                            }
                        }
                        cursorRawQuery3.close();
                        if (!string2.equals("0") || !string3.equals("1")) {
                            throw new IllegalStateException(("vivo_device_notice_abe_row_verify_failed:val=" + ((Object) string2) + ":fid=" + ((Object) string3)).toString());
                        }
                        Cursor cursorRawQuery4 = sQLiteDatabaseOpenDatabase.rawQuery("SELECT count(*) FROM sqlite_master WHERE type='trigger' AND name IN ('trg_antibrush_keep_ins','trg_antibrush_keep_upd','trg_antibrush_keep_del')", null);
                        try {
                            int i = cursorRawQuery4.moveToFirst() ? cursorRawQuery4.getInt(0) : 0;
                            cursorRawQuery4.close();
                            if (i != 3) {
                                throw new IllegalStateException(("vivo_device_notice_abe_triggers_incomplete:" + i).toString());
                            }
                            Cursor cursorRawQuery5 = sQLiteDatabaseOpenDatabase.rawQuery("PRAGMA integrity_check", null);
                            try {
                                if (cursorRawQuery5.moveToFirst()) {
                                    String string4 = cursorRawQuery5.getString(0);
                                    if (string4 != null) {
                                        string = string4;
                                    }
                                    string = StringsKt.trim(string).toString();
                                }
                                cursorRawQuery5.close();
                                if (!StringsKt__StringsJVMKt.equals(string, "ok")) {
                                    throw new IllegalStateException(("vivo_device_notice_abe_integrity_failed:" + string).toString());
                                }
                                try {
                                    sQLiteDatabaseOpenDatabase.close();
                                } catch (Throwable th3) {
                                    ResultKt.createFailure(th3);
                                }
                            } catch (Throwable th4) {
                                try {
                                    throw th4;
                                } catch (Throwable th5) {
                                    ResultKt.closeFinally(cursorRawQuery5, th4);
                                    throw th5;
                                }
                            }
                        } catch (Throwable th6) {
                            try {
                                throw th6;
                            } catch (Throwable th7) {
                                ResultKt.closeFinally(cursorRawQuery4, th6);
                                throw th7;
                            }
                        }
                    } catch (Throwable th8) {
                        sQLiteDatabaseOpenDatabase.endTransaction();
                        throw th8;
                    }
                } catch (Throwable th9) {
                    try {
                        throw th9;
                    } catch (Throwable th10) {
                        ResultKt.closeFinally(cursorRawQuery2, th9);
                        throw th10;
                    }
                }
            } catch (Throwable th11) {
                try {
                    throw th11;
                } catch (Throwable th12) {
                    ResultKt.closeFinally(cursorRawQuery, th11);
                    throw th12;
                }
            }
        } catch (Throwable th13) {
            try {
                sQLiteDatabaseOpenDatabase.close();
            } catch (Throwable th14) {
                ResultKt.createFailure(th14);
            }
            throw th13;
        }
    }

    public static String shQuote(String str) {
        return ObjectListKt$$ExternalSyntheticOutline0.m("'", StringsKt__StringsJVMKt.replace$default(str, "'", "'\"'\"'"), "'");
    }

    public static void writePersistedState(File file, VivoDeviceNoticePersistedState vivoDeviceNoticePersistedState) throws JSONException {
        if (!file.exists()) {
            file.mkdirs();
        }
        SimUpgrade simUpgrade = JobStore.Companion;
        File file2 = new File(file, "vivo-device-notice-state.json");
        JSONObject jSONObjectPut = ErrorCode$EnumUnboxingLocalUtility.m(1, "schema").put("fixed", vivoDeviceNoticePersistedState.fixed).put("initMode", vivoDeviceNoticePersistedState.initMode).put("romVersion", vivoDeviceNoticePersistedState.romVersion).put("updatedAtMs", vivoDeviceNoticePersistedState.updatedAtMs);
        VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult = vivoDeviceNoticePersistedState.result;
        if (vivoDeviceNoticeFixResult != null) {
            jSONObjectPut.put("result", new JSONObject(vivoDeviceNoticeFixResult.toJson()));
        }
        String string = jSONObjectPut.toString();
        string.getClass();
        SimUpgrade.atomic(file2, string.concat("\n"));
    }
}
