package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import com.xuannguyen.cmtoppo.DeviceInfo;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.LinesIterator;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoGnssQuickFix {
    public static final String BG_THROTTLE_WHITELIST_CSV;
    public static final List DEFAULT_NAV_PACKAGES;
    public static final List FULL_BG_NAV_PACKAGES;
    public static final Regex PACKAGE_NAME_RE = new Regex("^[a-zA-Z][a-zA-Z0-9_]*(\\.[a-zA-Z0-9_]+)+$");

    static {
        List listListOf = UnsignedKt.listOf((Object[]) new String[]{"com.google.android.apps.maps", "com.waze", "vn.vietmap.live", "vn.vietmap.s2", "com.vietmap.s2", "com.vietmap.motrak", "com.here.app.maps", "com.sygic.aura", "net.osmand", "net.osmand.plus"});
        FULL_BG_NAV_PACKAGES = listListOf;
        BG_THROTTLE_WHITELIST_CSV = CollectionsKt.joinToString$default(UnsignedKt.listOf((Object[]) new String[]{"com.google.android.projection.gearhead", "com.google.android.apps.maps", "com.waze", "vn.vietmap.live", "vn.vietmap.s2", "com.vietmap.s2", "com.here.app.maps", "com.vivo.carrierlocation"}), ",", null, null, null, 62);
        DEFAULT_NAV_PACKAGES = CollectionsKt.distinct(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) UnsignedKt.listOf((Object[]) new String[]{"com.google.android.gms", "com.google.android.projection.gearhead"}), (Iterable) listListOf), (Iterable) UnsignedKt.listOf((Object[]) new String[]{"com.grabtaxi.passenger", "com.grabtaxi.driver2", "com.be.app", "xyz.be.customer", "com.gsm.customer", "com.zing.zalo", "com.vivo.carrierlocation"})));
    }

    public static String buildQuickFixScript$default(boolean z, boolean z2) {
        ArrayList arrayListPlus = CollectionsKt.plus((Collection) DEFAULT_NAV_PACKAGES, (Iterable) EmptyList.INSTANCE);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListPlus));
        int size = arrayListPlus.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListPlus.get(i2);
            i2++;
            arrayList.add(StringsKt.trim((String) obj).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            if (PACKAGE_NAME_RE.matches((String) obj2)) {
                arrayList2.add(obj2);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.distinct(arrayList2), " ", null, null, null, 62);
        String strJoinToString$default2 = CollectionsKt.joinToString$default(FULL_BG_NAV_PACKAGES, " ", null, null, null, 62);
        String str = z ? "\n            /system/bin/cmd location providers send-extra-command gps delete_aiding_data >/dev/null 2>&1 || true" : "";
        String str2 = z2 ? "if /system/bin/pm path com.google.android.projection.gearhead >/dev/null 2>&1; then\n  /system/bin/pm revoke com.google.android.projection.gearhead android.permission.ACCESS_FINE_LOCATION >/dev/null 2>&1 || true\n  /system/bin/pm revoke com.google.android.projection.gearhead android.permission.ACCESS_COARSE_LOCATION >/dev/null 2>&1 || true\n  /system/bin/appops set com.google.android.projection.gearhead FINE_LOCATION ignore >/dev/null 2>&1 || true\n  /system/bin/appops set com.google.android.projection.gearhead COARSE_LOCATION ignore >/dev/null 2>&1 || true\n  car_gps_isolated=1\nelse\n  car_gps_isolated=1\nfi" : "if /system/bin/pm path com.google.android.projection.gearhead >/dev/null 2>&1; then\n  /system/bin/pm grant com.google.android.projection.gearhead android.permission.ACCESS_FINE_LOCATION >/dev/null 2>&1 || true\n  /system/bin/pm grant com.google.android.projection.gearhead android.permission.ACCESS_COARSE_LOCATION >/dev/null 2>&1 || true\n  /system/bin/appops set com.google.android.projection.gearhead FINE_LOCATION allow >/dev/null 2>&1 || true\n  /system/bin/appops set com.google.android.projection.gearhead COARSE_LOCATION allow >/dev/null 2>&1 || true\n  car_gps_isolated=0\nelse\n  car_gps_isolated=0\nfi";
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("\n            /system/bin/settings put secure location_mode 3 >/dev/null 2>&1 || true\n            /system/bin/settings put global assisted_gps_enabled 1 >/dev/null 2>&1 || true\n            /system/bin/settings put global assisted_gps_supl_host supl.google.com >/dev/null 2>&1 || true\n            /system/bin/settings put global assisted_gps_supl_port 7275 >/dev/null 2>&1 || true\n            /system/bin/settings delete system agps_slp_address >/dev/null 2>&1 || true\n            /system/bin/settings delete system agps_slp_port >/dev/null 2>&1 || true\n            /system/bin/settings put global wifi_scan_always_enabled 1 >/dev/null 2>&1 || true\n            /system/bin/settings put global ble_scan_always_enabled 1 >/dev/null 2>&1 || true\n            /system/bin/settings put global ntp_server 0.pool.ntp.org >/dev/null 2>&1 || true\n            /system/bin/settings put global auto_time 1 >/dev/null 2>&1 || true\n            /system/bin/settings put global auto_time_zone 1 >/dev/null 2>&1 || true\n            /system/bin/settings put global force_time_injection 1 >/dev/null 2>&1 || true\n            /system/bin/settings put global force_psds_injection 1 >/dev/null 2>&1 || true\n            /system/bin/settings put global enable_gnss_raw_meas_full_tracking 0 >/dev/null 2>&1 || true\n            /system/bin/settings put global location_background_throttle_package_whitelist ", BG_THROTTLE_WHITELIST_CSV, " >/dev/null 2>&1 || true\n            /system/bin/settings delete global gnss_satellite_blocklist >/dev/null 2>&1 || true\n            if /system/bin/pm path com.vivo.carrierlocation >/dev/null 2>&1; then\n              /system/bin/pm grant com.vivo.carrierlocation android.permission.ACCESS_FINE_LOCATION >/dev/null 2>&1 || true\n              /system/bin/pm grant com.vivo.carrierlocation android.permission.ACCESS_COARSE_LOCATION >/dev/null 2>&1 || true\n              /system/bin/pm grant com.vivo.carrierlocation android.permission.ACCESS_BACKGROUND_LOCATION >/dev/null 2>&1 || true\n              /system/bin/appops set com.vivo.carrierlocation FINE_LOCATION allow >/dev/null 2>&1 || true\n              /system/bin/appops set com.vivo.carrierlocation COARSE_LOCATION allow >/dev/null 2>&1 || true\n              /system/bin/appops set com.vivo.carrierlocation MONITOR_HIGH_POWER_LOCATION allow >/dev/null 2>&1 || true\n              if /system/bin/dumpsys package com.vivo.carrierlocation 2>/dev/null | grep -q 'ACCESS_FINE_LOCATION: granted=true'; then\n                carrier_loc_state=granted\n              else\n                carrier_loc_state=denied\n              fi\n            else\n              carrier_loc_state=absent\n            fi\n            nav_bg_granted=\"\"\n            for nav_pkg in ", strJoinToString$default2, "; do\n              if /system/bin/pm path \"$nav_pkg\" >/dev/null 2>&1; then\n                /system/bin/pm grant \"$nav_pkg\" android.permission.ACCESS_FINE_LOCATION >/dev/null 2>&1 || true\n                /system/bin/pm grant \"$nav_pkg\" android.permission.ACCESS_COARSE_LOCATION >/dev/null 2>&1 || true\n                /system/bin/pm grant \"$nav_pkg\" android.permission.ACCESS_BACKGROUND_LOCATION >/dev/null 2>&1 || true\n                /system/bin/pm grant \"$nav_pkg\" android.permission.ACTIVITY_RECOGNITION >/dev/null 2>&1 || true\n                /system/bin/appops set \"$nav_pkg\" FINE_LOCATION allow >/dev/null 2>&1 || true\n                /system/bin/appops set \"$nav_pkg\" COARSE_LOCATION allow >/dev/null 2>&1 || true\n                /system/bin/appops set \"$nav_pkg\" MONITOR_LOCATION allow >/dev/null 2>&1 || true\n                /system/bin/appops set \"$nav_pkg\" MONITOR_HIGH_POWER_LOCATION allow >/dev/null 2>&1 || true\n                /system/bin/appops set \"$nav_pkg\" RUN_IN_BACKGROUND allow >/dev/null 2>&1 || true\n                /system/bin/appops set \"$nav_pkg\" WAKE_LOCK allow >/dev/null 2>&1 || true\n                if /system/bin/dumpsys package \"$nav_pkg\" 2>/dev/null | grep -q 'ACCESS_BACKGROUND_LOCATION: granted=true'; then\n                  if test -z \"$nav_bg_granted\"; then nav_bg_granted=\"$nav_pkg\"; else nav_bg_granted=\"$nav_bg_granted,$nav_pkg\"; fi\n                fi\n              fi\n            done\n            ");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str2, str, "\n            /system/bin/cmd location providers send-extra-command gps force_time_injection >/dev/null 2>&1 || true\n            /system/bin/cmd location providers send-extra-command gps force_psds_injection >/dev/null 2>&1 || true\n            whitelisted=\"\"\n            for pkg in ", strJoinToString$default);
        sbM3m.append("; do\n              if /system/bin/pm path \"$pkg\" >/dev/null 2>&1; then\n                /system/bin/dumpsys deviceidle whitelist +\"$pkg\" >/dev/null 2>&1 || true\n                /system/bin/appops set \"$pkg\" RUN_IN_BACKGROUND allow >/dev/null 2>&1 || true\n                /system/bin/appops set \"$pkg\" RUN_ANY_IN_BACKGROUND allow >/dev/null 2>&1 || true\n                /system/bin/appops set \"$pkg\" WAKE_LOCK allow >/dev/null 2>&1 || true\n                /system/bin/am set-standby-bucket \"$pkg\" active >/dev/null 2>&1 || true\n                if test -z \"$whitelisted\"; then whitelisted=\"$pkg\"; else whitelisted=\"$whitelisted,$pkg\"; fi\n              fi\n            done\n            printf 'location_mode=%s\\n' \"$(/system/bin/settings get secure location_mode 2>/dev/null)\"\n            printf 'assisted_gps=%s\\n' \"$(/system/bin/settings get global assisted_gps_enabled 2>/dev/null)\"\n            printf 'supl_host=%s\\n' \"$(/system/bin/settings get global assisted_gps_supl_host 2>/dev/null)\"\n            printf 'supl_port=%s\\n' \"$(/system/bin/settings get global assisted_gps_supl_port 2>/dev/null)\"\n            printf 'stale_cn_slp=%s\\n' \"$(/system/bin/settings get system agps_slp_address 2>/dev/null)\"\n            printf 'carrier_loc_state=%s\\n' \"$carrier_loc_state\"\n            printf 'wifi_scan=%s\\n' \"$(/system/bin/settings get global wifi_scan_always_enabled 2>/dev/null)\"\n            printf 'ble_scan=%s\\n' \"$(/system/bin/settings get global ble_scan_always_enabled 2>/dev/null)\"\n            printf 'ntp_server=%s\\n' \"$(/system/bin/settings get global ntp_server 2>/dev/null)\"\n            printf 'blocklist=%s\\n' \"$(/system/bin/settings get global gnss_satellite_blocklist 2>/dev/null)\"\n            printf 'raw_meas_tracking=%s\\n' \"$(/system/bin/settings get global enable_gnss_raw_meas_full_tracking 2>/dev/null)\"\n            printf 'bg_throttle_wl=%s\\n' \"$(/system/bin/settings get global location_background_throttle_package_whitelist 2>/dev/null)\"\n            if /system/bin/pm path com.google.android.apps.maps >/dev/null 2>&1; then\n              printf 'maps_installed=1\\n'\n            else\n              printf 'maps_installed=0\\n'\n            fi\n            printf 'maps_bucket=%s\\n' \"$(/system/bin/am get-standby-bucket com.google.android.apps.maps 2>/dev/null || echo N/A)\"\n            printf 'maps_wl=%s\\n' \"$(/system/bin/dumpsys deviceidle whitelist 2>/dev/null | grep -c ',com.google.android.apps.maps,' || true)\"\n            if /system/bin/pm path com.google.android.projection.gearhead >/dev/null 2>&1; then\n              printf 'aa_installed=1\\n'\n            else\n              printf 'aa_installed=0\\n'\n            fi\n            printf 'aa_bucket=%s\\n' \"$(/system/bin/am get-standby-bucket com.google.android.projection.gearhead 2>/dev/null || echo N/A)\"\n            printf 'aa_wl=%s\\n' \"$(/system/bin/dumpsys deviceidle whitelist 2>/dev/null | grep -c ',com.google.android.projection.gearhead,' || true)\"\n            printf 'car_gps_isolated=%s\\n' \"$car_gps_isolated\"\n            printf 'nav_bg_granted=%s\\n' \"$nav_bg_granted\"\n            printf 'whitelisted=%s\\n' \"$whitelisted\"\n            /system/bin/dumpsys location 2>/dev/null | sed -n '/GNSS_KPI_START/,/GNSS_KPI_END/p' | head -n 40 || true\n        ");
        return StringsKt__IndentKt.trimIndent(sbM3m.toString());
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ed  */
    public static VivoGnssUnifiedEvaluation evaluateUnifiedState(DeviceInfo deviceInfo, VivoGnssQuickFixResult vivoGnssQuickFixResult, int i, boolean z, boolean z2) {
        String strVivoDeviceId;
        GeneratedVivoRfUpgradePolicy generatedVivoRfUpgradePolicy;
        VivoGnssDeepCapability vivoGnssDeepCapability;
        ArrayList arrayList;
        boolean zIsVivoRfOptimizedOnDevice;
        VivoGnssUnifiedStatus vivoGnssUnifiedStatus;
        deviceInfo.getClass();
        if (deviceInfo.isVivo()) {
            Regex regex = DeviceIdentityResolver.GETPROP_LINE_REGEX;
            strVivoDeviceId = DeviceIdentityResolver.vivoDeviceId(deviceInfo.projectId, deviceInfo.modelCode);
        } else {
            strVivoDeviceId = null;
        }
        boolean z3 = false;
        if (strVivoDeviceId == null || (generatedVivoRfUpgradePolicy = (GeneratedVivoRfUpgradePolicy) GeneratedOemPolicy.VIVO_RF_UPGRADE_POLICIES.get(strVivoDeviceId)) == null) {
            vivoGnssDeepCapability = VivoGnssDeepCapability.NONE;
        } else {
            String str = generatedVivoRfUpgradePolicy.mode;
            if (str.equals("gnss_v2")) {
                String str2 = deviceInfo.version;
                str2.getClass();
                MatcherMatchResult matcherMatchResultFind$default = Regex.find$default(RomProfileKt.FIRMWARE_VERSION_REGEX, str2);
                if (matcherMatchResultFind$default != null) {
                    List listSplit$default = StringsKt.split$default(matcherMatchResultFind$default.getValue(), new char[]{'.'});
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default));
                    Iterator it = listSplit$default.iterator();
                    while (it.hasNext()) {
                        ErrorCode$EnumUnboxingLocalUtility.m((String) it.next(), arrayList);
                    }
                } else {
                    arrayList = null;
                }
                Integer num = arrayList != null ? (Integer) CollectionsKt.firstOrNull((List) arrayList) : null;
                boolean hasLiveMtkModem = deviceInfo.getHasLiveMtkModem();
                int i2 = deviceInfo.sdkInt;
                vivoGnssDeepCapability = ((1 > i2 || i2 >= 37) && (num == null || num.intValue() >= 17) && hasLiveMtkModem) ? VivoGnssDeepCapability.STANDALONE_GNSS_V2 : VivoGnssDeepCapability.NONE;
            } else {
                vivoGnssDeepCapability = str.equals("mipc_v8") ? VivoGnssDeepCapability.BUNDLED_IN_RF_UPGRADE : VivoGnssDeepCapability.NONE;
            }
        }
        int iOrdinal = vivoGnssDeepCapability.ordinal();
        if (iOrdinal == 0) {
            zIsVivoRfOptimizedOnDevice = false;
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                return null;
            }
            VivoNvBackup vivoNvBackup = VivoNvBackup.INSTANCE;
            zIsVivoRfOptimizedOnDevice = VivoNvBackup.isVivoRfOptimizedOnDevice(deviceInfo, i, z);
        } else if (i >= 8) {
            zIsVivoRfOptimizedOnDevice = true;
        } else if (z) {
            zIsVivoRfOptimizedOnDevice = false;
        } else {
            zIsVivoRfOptimizedOnDevice = deviceInfo.vivoRfAolMipc;
        }
        boolean z4 = vivoGnssDeepCapability != VivoGnssDeepCapability.NONE && zIsVivoRfOptimizedOnDevice && Intrinsics.areEqual(deviceInfo.vivoGnssV3SystemReady, Boolean.FALSE);
        Boolean bool = deviceInfo.vivoGnssTier1LiveReady;
        if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                z3 = true;
            } else {
                if (bool != null) {
                    ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                    return null;
                }
                if ((vivoGnssQuickFixResult != null && vivoGnssQuickFixResult.getAllPassed()) || zIsVivoRfOptimizedOnDevice) {
                    z3 = true;
                }
            }
        }
        if (!z3 && !zIsVivoRfOptimizedOnDevice) {
            vivoGnssUnifiedStatus = VivoGnssUnifiedStatus.NEEDS_OPTIMIZATION;
        } else if (vivoGnssDeepCapability != VivoGnssDeepCapability.STANDALONE_GNSS_V2 || zIsVivoRfOptimizedOnDevice || z2) {
            vivoGnssUnifiedStatus = (!z4 || z2) ? VivoGnssUnifiedStatus.OPTIMIZED : VivoGnssUnifiedStatus.TIER1_ACTIVE_DEEP_AVAILABLE;
        } else {
            vivoGnssUnifiedStatus = VivoGnssUnifiedStatus.TIER1_ACTIVE_DEEP_AVAILABLE;
        }
        VivoGnssUnifiedEvaluation vivoGnssUnifiedEvaluation = new VivoGnssUnifiedEvaluation();
        vivoGnssUnifiedEvaluation.capability = vivoGnssDeepCapability;
        vivoGnssUnifiedEvaluation.tier1Active = z3;
        vivoGnssUnifiedEvaluation.deepActive = zIsVivoRfOptimizedOnDevice;
        vivoGnssUnifiedEvaluation.status = vivoGnssUnifiedStatus;
        vivoGnssUnifiedEvaluation.deepV3UpgradeAvailable = z4;
        VarHandle.storeStoreFence();
        return vivoGnssUnifiedEvaluation;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x020a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0212  */
    /* JADX WARN: Code duplicated, block: B:99:0x0249  */
    public static VivoGnssQuickFixResult parseQuickFixOutput(String str) {
        Regex regex;
        String str2;
        boolean z;
        boolean zContains;
        int i;
        String str3;
        Integer intOrNull;
        Integer intOrNull2;
        Long longOrNull;
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        Iterator it = StringsKt.lineSequence(str).iterator();
        long jLongValue = -1;
        boolean z2 = false;
        long jLongValue2 = -1;
        long jLongValue3 = -1;
        while (true) {
            LinesIterator linesIterator = (LinesIterator) it;
            if (!linesIterator.hasNext()) {
                break;
            }
            String string = StringsKt.trim((String) linesIterator.next()).toString();
            if (StringsKt.contains(string, "GNSS_KPI_START", false)) {
                z2 = true;
            } else if (StringsKt.contains(string, "GNSS_KPI_END", false)) {
                z2 = false;
            } else if (z2) {
                if (string.length() > 0 && arrayList.size() < 25) {
                    arrayList.add(StringsKt.take(160, string));
                }
                int iLastIndexOf$default = StringsKt.lastIndexOf$default(string, ':', 0, 6);
                if (iLastIndexOf$default > 0 && (longOrNull = StringsKt__StringsJVMKt.toLongOrNull(StringsKt.trim(string.substring(iLastIndexOf$default + 1)).toString())) != null) {
                    if (StringsKt__StringsJVMKt.startsWith(string, "Total number of sv status messages processed:", false)) {
                        jLongValue = longOrNull.longValue();
                    } else if (StringsKt__StringsJVMKt.startsWith(string, "Total number of sv status messages processed, where sv is used in fix:", false)) {
                        jLongValue2 = longOrNull.longValue();
                    } else if (StringsKt__StringsJVMKt.startsWith(string, "Total number of L5 sv status messages processed, where sv is used in fix:", false)) {
                        jLongValue3 = longOrNull.longValue();
                    }
                }
            } else {
                int iIndexOf$default = StringsKt.indexOf$default(string, '=', 0, 6);
                if (iIndexOf$default > 0) {
                    String string2 = StringsKt.trim(string.substring(0, iIndexOf$default)).toString();
                    if (ArraysKt.toSet(new String[]{"location_mode", "assisted_gps", "supl_host", "supl_port", "stale_cn_slp", "carrier_loc_state", "wifi_scan", "ble_scan", "ntp_server", "blocklist", "maps_installed", "maps_bucket", "maps_wl", "whitelisted", "raw_meas_tracking", "bg_throttle_wl", "aa_installed", "aa_bucket", "aa_wl", "car_gps_isolated", "nav_bg_granted"}).contains(string2)) {
                        linkedHashMap.put(string2, StringsKt.trim(string.substring(iIndexOf$default + 1)).toString());
                    }
                }
            }
        }
        String str4 = (String) linkedHashMap.get("whitelisted");
        if (str4 == null) {
            str4 = "";
        }
        char c = ',';
        List listSplit$default = StringsKt.split$default(str4, new char[]{','});
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList2.add(StringsKt.trim((String) it2.next()).toString());
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int iIntValue = 0;
        int i2 = 0;
        while (true) {
            regex = PACKAGE_NAME_RE;
            if (i2 >= size) {
                break;
            }
            char c2 = c;
            Object obj = arrayList2.get(i2);
            i2++;
            if (regex.matches((String) obj)) {
                arrayList3.add(obj);
            }
            c = c2;
        }
        char c3 = c;
        List listDistinct = CollectionsKt.distinct(arrayList3);
        String str5 = (String) linkedHashMap.get("nav_bg_granted");
        if (str5 == null) {
            str5 = "";
        }
        List listSplit$default2 = StringsKt.split$default(str5, new char[]{c3});
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default2));
        Iterator it3 = listSplit$default2.iterator();
        while (it3.hasNext()) {
            arrayList4.add(StringsKt.trim((String) it3.next()).toString());
        }
        ArrayList arrayList5 = new ArrayList();
        int size2 = arrayList4.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList4.get(i3);
            i3++;
            ArrayList arrayList6 = arrayList;
            if (regex.matches((String) obj2)) {
                arrayList5.add(obj2);
            }
            arrayList = arrayList6;
        }
        ArrayList arrayList7 = arrayList;
        List listDistinct2 = CollectionsKt.distinct(arrayList5);
        String str6 = (String) linkedHashMap.get("maps_installed");
        if (str6 == null) {
            if (!listDistinct.contains("com.google.android.apps.maps")) {
                str2 = (String) linkedHashMap.get("maps_bucket");
                if (str2 == null) {
                    str2 = "";
                }
                z = str2.length() <= 0 && !str2.equalsIgnoreCase("N/A");
            }
        } else {
            int iHashCode = str6.hashCode();
            if (iHashCode != 48) {
                if (iHashCode != 49 || !str6.equals("1")) {
                }
            } else {
                if (!str6.equals("0")) {
                }
            }
            if (!listDistinct.contains("com.google.android.apps.maps")) {
                str2 = (String) linkedHashMap.get("maps_bucket");
                if (str2 == null) {
                    str2 = "";
                }
                if (str2.length() <= 0) {
                }
            }
        }
        String str7 = (String) linkedHashMap.get("aa_installed");
        boolean z3 = z;
        if (str7 == null) {
            zContains = listDistinct.contains("com.google.android.projection.gearhead");
        } else {
            int iHashCode2 = str7.hashCode();
            if (iHashCode2 != 48) {
                if (iHashCode2 == 49 && str7.equals("1")) {
                    zContains = true;
                } else {
                    zContains = listDistinct.contains("com.google.android.projection.gearhead");
                }
            } else if (str7.equals("0")) {
                zContains = false;
            } else {
                zContains = listDistinct.contains("com.google.android.projection.gearhead");
            }
        }
        boolean z4 = jLongValue >= 500 && jLongValue2 > 50 && jLongValue2 == jLongValue3;
        boolean z5 = zContains;
        String str8 = (String) linkedHashMap.get("location_mode");
        if (str8 == null) {
            str8 = "";
        }
        String str9 = (String) linkedHashMap.get("assisted_gps");
        if (str9 == null) {
            str9 = "";
        }
        String str10 = (String) linkedHashMap.get("supl_host");
        if (str10 == null) {
            str10 = "";
        }
        String str11 = (String) linkedHashMap.get("supl_port");
        if (str11 == null) {
            str11 = "";
        }
        String str12 = (String) linkedHashMap.get("stale_cn_slp");
        if (str12 == null) {
            str12 = "";
        }
        String str13 = (String) linkedHashMap.get("carrier_loc_state");
        if (str13 == null) {
            str13 = "";
        }
        String str14 = (String) linkedHashMap.get("wifi_scan");
        if (str14 == null) {
            str14 = "";
        }
        String str15 = (String) linkedHashMap.get("ble_scan");
        if (str15 == null) {
            str15 = "";
        }
        String str16 = (String) linkedHashMap.get("ntp_server");
        String str17 = str16 == null ? "" : str16;
        String str18 = (String) linkedHashMap.get("blocklist");
        if (str18 == null) {
            str18 = "";
        }
        String str19 = (String) linkedHashMap.get("maps_bucket");
        if (str19 == null) {
            str19 = "";
        }
        String str20 = str18;
        String str21 = (String) linkedHashMap.get("maps_wl");
        int iIntValue2 = (str21 == null || (intOrNull2 = StringsKt__StringsJVMKt.toIntOrNull(str21)) == null) ? 0 : intOrNull2.intValue();
        String str22 = (String) linkedHashMap.get("aa_bucket");
        String str23 = str22 == null ? "" : str22;
        String str24 = (String) linkedHashMap.get("aa_wl");
        if (str24 != null && (intOrNull = StringsKt__StringsJVMKt.toIntOrNull(str24)) != null) {
            iIntValue = intOrNull.intValue();
        }
        boolean zAreEqual = Intrinsics.areEqual(linkedHashMap.get("car_gps_isolated"), "1");
        String str25 = (String) linkedHashMap.get("raw_meas_tracking");
        String str26 = str25 != null ? str25 : "0";
        String str27 = (String) linkedHashMap.get("bg_throttle_wl");
        if (str27 == null) {
            i = iIntValue2;
            str3 = "";
        } else {
            i = iIntValue2;
            str3 = str27;
        }
        return new VivoGnssQuickFixResult(str8, str9, str10, str11, str12, str13, str14, str15, str17, str20, z3, str19, i, listDistinct, arrayList7, z4, z5, str23, iIntValue, zAreEqual, str26, str3, listDistinct2);
    }
}
