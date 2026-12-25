package com.xuannguyen.cmtoppo;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.StatFs;
import android.provider.Settings;
import android.system.Os;
import android.system.OsConstants;
import androidx.tracing.Trace;
import com.xuannguyen.cmtoppo.core.DeviceIdentityResolver;
import com.xuannguyen.cmtoppo.core.EnginePackage;
import com.xuannguyen.cmtoppo.core.EnginePackageKt;
import com.xuannguyen.cmtoppo.core.FileBlockFsAdapter;
import com.xuannguyen.cmtoppo.core.GeneratedDeviceIdentity;
import com.xuannguyen.cmtoppo.core.GeneratedOemPolicy;
import com.xuannguyen.cmtoppo.core.GeneratedX9uSuperSyncSpec;
import com.xuannguyen.cmtoppo.core.N6RootLifecycle;
import com.xuannguyen.cmtoppo.core.ProfileRegistration;
import com.xuannguyen.cmtoppo.core.ProfileRegistry;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RuntimePackage;
import com.xuannguyen.cmtoppo.core.RuntimePolicy;
import com.xuannguyen.cmtoppo.core.SuperLayoutProbe;
import com.xuannguyen.cmtoppo.core.UeCatalog;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.ReversedListReadOnly;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class DeviceKt {
    public static final Regex PARTITION_DATE_REGEX = new Regex("ro\\.([a-z0-9_]+)\\.build\\.date\\.utc");
    public static final Regex VIVO_W20_VERSION_REGEX = new Regex("^PD[A-Z0-9]+_EX_[A-Z]_\\d+\\.\\d+\\.\\d+\\.\\d+\\.W20(?:\\.[A-Za-z0-9_]+)*$");
    public static volatile Long cachedSuperBytes;

    public static final boolean allowUnlockedBoot(RomProfile romProfile) {
        romProfile.getClass();
        Regex regex = DeviceIdentityResolver.GETPROP_LINE_REGEX;
        String str = romProfile.deviceId;
        boolean publicOem = romProfile.getPublicOem();
        boolean superSync = romProfile.getSuperSync();
        boolean simLockUpgrade = romProfile.getSimLockUpgrade();
        String str2 = romProfile.sourceVersion;
        String str3 = romProfile.targetVersion;
        ErrorCode$EnumUnboxingLocalUtility.m(str, str2, str3);
        GeneratedDeviceIdentity generatedDeviceIdentity = (GeneratedDeviceIdentity) DeviceIdentityResolver.identities.get(str);
        if (generatedDeviceIdentity != null) {
            String str4 = generatedDeviceIdentity.unlockedSimLockTargetPrefix;
            String str5 = generatedDeviceIdentity.unlockedSimLockSourcePrefix;
            if (generatedDeviceIdentity.allowUnlockedBootAlways) {
                return true;
            }
            if (generatedDeviceIdentity.allowUnlockedBootOemOrSuperSync) {
                if (publicOem || superSync) {
                    return true;
                }
                if (simLockUpgrade && str5.length() > 0 && str4.length() > 0 && StringsKt__StringsJVMKt.startsWith(str2, str5, false) && StringsKt__StringsJVMKt.startsWith(str3, str4, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final int batteryLevel(Context context) {
        context.getClass();
        return ((BatteryManager) context.getSystemService(BatteryManager.class)).getIntProperty(4);
    }

    public static final boolean bootStateAllowed(DeviceInfo deviceInfo, RomProfile romProfile) {
        deviceInfo.getClass();
        long j = deviceInfo.pageSize;
        String str = deviceInfo.vbmetaDeviceState;
        boolean z = deviceInfo.unlocked;
        boolean z2 = deviceInfo.green;
        romProfile.getClass();
        boolean zIsVivo = romProfile.isVivo();
        boolean z3 = deviceInfo.locked;
        if (zIsVivo) {
            return z3 && z2 && !z && (str.length() == 0 || Intrinsics.areEqual(str, "locked")) && kernelPageSizeAllowed(j, romProfile);
        }
        return ((z3 && z2) || (allowUnlockedBoot(romProfile) && z)) && kernelPageSizeAllowed(j, romProfile);
    }

    public static final CompletionBoot completionBoot(DeviceInfo deviceInfo, boolean z, String str, String str2, boolean z2, boolean z3, boolean z4) {
        deviceInfo.getClass();
        String str3 = deviceInfo.slot;
        str.getClass();
        str2.getClass();
        if (!z) {
            return CompletionBoot.AwaitingReboot;
        }
        if (!UnsignedKt.listOf((Object[]) new String[]{"A", "B"}).contains(str) || !UnsignedKt.listOf((Object[]) new String[]{"A", "B"}).contains(str3)) {
            return CompletionBoot.NeedsSupport;
        }
        if (!Intrinsics.areEqual(str3, str)) {
            return z2 ? CompletionBoot.NeedsSupport : CompletionBoot.AwaitingReboot;
        }
        if (StringsKt.isBlank(str2) || !Intrinsics.areEqual(deviceInfo.fingerprint, str2) || ((!deviceInfo.locked || !deviceInfo.green) && (!z3 || !deviceInfo.unlocked))) {
            return CompletionBoot.NeedsSupport;
        }
        if (!z4 || z2) {
            return !deviceInfo.bootCompleted ? CompletionBoot.StartingTarget : CompletionBoot.BootedTarget;
        }
        return CompletionBoot.AwaitingReboot;
    }

    public static final String deviceInfoFromProps$first(Map map, String... strArr) {
        String str;
        int length = strArr.length;
        int i = 0;
        while (true) {
            str = null;
            if (i < length) {
                String str2 = (String) map.get(strArr[i]);
                if (str2 != null && !StringsKt.isBlank(str2)) {
                    str = str2;
                }
                if (str != null) {
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        return str == null ? "" : str;
    }

    public static final DeviceInfo fastInitialDeviceInfo() {
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        String str;
        Object objCreateFailure4;
        Object objCreateFailure5;
        Object objCreateFailure6;
        Object objCreateFailure7;
        Object objCreateFailure8;
        try {
            objCreateFailure = Build.FINGERPRINT;
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = "";
        }
        String str2 = (String) objCreateFailure;
        try {
            objCreateFailure2 = Build.MODEL;
        } catch (Throwable th2) {
            objCreateFailure2 = ResultKt.createFailure(th2);
        }
        if (objCreateFailure2 instanceof Result.Failure) {
            objCreateFailure2 = "";
        }
        String str3 = (String) objCreateFailure2;
        try {
            objCreateFailure3 = Build.BRAND;
        } catch (Throwable th3) {
            objCreateFailure3 = ResultKt.createFailure(th3);
        }
        if (objCreateFailure3 instanceof Result.Failure) {
            objCreateFailure3 = "";
        }
        String str4 = "vivo";
        if (!StringsKt__StringsJVMKt.equals((String) objCreateFailure3, "vivo")) {
            str2.getClass();
            if (!StringsKt__StringsJVMKt.startsWith(str2, "vivo/", true)) {
                str4 = "oplus";
            }
        }
        String str5 = str4;
        List list = ProfileRegistry.chinaProducts;
        if (list != null && list.isEmpty()) {
            str = "";
            break;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                str = "";
                break;
            }
            String str6 = (String) it.next();
            str2.getClass();
            if (StringsKt__StringsJVMKt.startsWith(str2, str6, false)) {
                str = "CN";
                break;
            }
        }
        str3.getClass();
        try {
            objCreateFailure4 = Build.DISPLAY;
        } catch (Throwable th4) {
            objCreateFailure4 = ResultKt.createFailure(th4);
        }
        if (objCreateFailure4 instanceof Result.Failure) {
            objCreateFailure4 = "";
        }
        objCreateFailure4.getClass();
        String str7 = (String) objCreateFailure4;
        String kernelRelease = readKernelRelease();
        str2.getClass();
        try {
            objCreateFailure5 = Long.valueOf(Os.sysconf(OsConstants._SC_PAGESIZE));
        } catch (Throwable th5) {
            objCreateFailure5 = ResultKt.createFailure(th5);
        }
        if (objCreateFailure5 instanceof Result.Failure) {
            objCreateFailure5 = 0L;
        }
        long jLongValue = ((Number) objCreateFailure5).longValue();
        try {
            objCreateFailure6 = Build.VERSION.SECURITY_PATCH;
        } catch (Throwable th6) {
            objCreateFailure6 = ResultKt.createFailure(th6);
        }
        if (objCreateFailure6 instanceof Result.Failure) {
            objCreateFailure6 = "";
        }
        objCreateFailure6.getClass();
        String str8 = (String) objCreateFailure6;
        try {
            objCreateFailure7 = Build.VERSION.RELEASE;
        } catch (Throwable th7) {
            objCreateFailure7 = ResultKt.createFailure(th7);
        }
        Object obj = objCreateFailure7 instanceof Result.Failure ? "" : objCreateFailure7;
        obj.getClass();
        String str9 = (String) obj;
        try {
            objCreateFailure8 = Integer.valueOf(Build.VERSION.SDK_INT);
        } catch (Throwable th8) {
            objCreateFailure8 = ResultKt.createFailure(th8);
        }
        if (objCreateFailure8 instanceof Result.Failure) {
            objCreateFailure8 = 0;
        }
        return new DeviceInfo(str3, "", str7, kernelRelease, str, "", str2, false, false, false, null, null, false, str3, jLongValue, null, str8, null, null, str9, null, null, str5, str3, null, null, null, null, null, ((Number) objCreateFailure8).intValue(), null, null, null, null, null, null, null, false, false, null, null, null, false, -550068352, 4095);
    }

    public static final long freeBytes(Context context) {
        context.getClass();
        return new StatFs(context.getNoBackupFilesDir().getAbsolutePath()).getAvailableBytes();
    }

    public static final boolean hasValidBasebandVersion(String str) {
        str.getClass();
        List listSplit$default = StringsKt.split$default(str, new char[]{','});
        if (!listSplit$default.isEmpty()) {
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                String string = StringsKt.trim((String) it.next()).toString();
                if (string.length() > 0 && !string.equalsIgnoreCase("unknown")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean kernelPageSizeAllowed(long j, RomProfile romProfile) {
        romProfile.getClass();
        String str = romProfile.id;
        str.getClass();
        return !ArraysKt.toSet(new String[]{"v2_x9u_sim_glo17", "v2_x9u_glo600_sim_glo17", "v2_x9u_glo16_full17_keep", "v2_x9u_glo600_full17_keep"}).contains(str) || j == 4096;
    }

    public static final int minimumBattery(String str) {
        str.getClass();
        ProfileRegistration profileRegistration = (ProfileRegistration) ProfileRegistry.entries.get(str);
        return Intrinsics.areEqual(profileRegistration != null ? profileRegistration.flow : null, "sim_sms") ? 10 : 20;
    }

    public static final LinkedHashMap parseGetprop(String str) {
        Regex regex = DeviceIdentityResolver.GETPROP_LINE_REGEX;
        FilteringSequence filteringSequenceMapNotNull = SequencesKt.mapNotNull(StringsKt.lineSequence(str), new UiTextKt$$ExternalSyntheticLambda0((byte) 26));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = filteringSequenceMapNotNull.iterator();
        while (true) {
            FilteringSequence.AnonymousClass1 anonymousClass1 = (FilteringSequence.AnonymousClass1) it;
            if (!anonymousClass1.hasNext()) {
                return linkedHashMap;
            }
            MatcherMatchResult matcherMatchResult = (MatcherMatchResult) anonymousClass1.next();
            linkedHashMap.put(((ReversedListReadOnly) matcherMatchResult.getGroupValues()).get(1), ((ReversedListReadOnly) matcherMatchResult.getGroupValues()).get(2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x007b  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0063, code lost:
    
        if (r3.equals("false") != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006c, code lost:
    
        if (r3.equals("true") == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0075, code lost:
    
        if (r3.equals("1") == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007a, code lost:
    
        return java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0081, code lost:
    
        if (r3.equals("0") == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0086, code lost:
    
        return java.lang.Boolean.TRUE;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Boolean parseVivoRfApSmart5gDisabledSetting(java.lang.String r3, java.lang.String r4) {
        /*
            java.lang.String r0 = "null"
            r1 = 0
            if (r3 == 0) goto L1c
            java.lang.CharSequence r3 = kotlin.text.StringsKt.trim(r3)
            java.lang.String r3 = r3.toString()
            if (r3 == 0) goto L1c
            int r2 = r3.length()
            if (r2 <= 0) goto L1c
            boolean r2 = r3.equalsIgnoreCase(r0)
            if (r2 != 0) goto L1c
            goto L1d
        L1c:
            r3 = r1
        L1d:
            if (r4 == 0) goto L36
            java.lang.CharSequence r4 = kotlin.text.StringsKt.trim(r4)
            java.lang.String r4 = r4.toString()
            if (r4 == 0) goto L36
            int r2 = r4.length()
            if (r2 <= 0) goto L36
            boolean r0 = r4.equalsIgnoreCase(r0)
            if (r0 != 0) goto L36
            goto L37
        L36:
            r4 = r1
        L37:
            if (r3 != 0) goto L3d
            if (r4 != 0) goto L3c
            goto L83
        L3c:
            r3 = r4
        L3d:
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r3 = r3.toLowerCase(r4)
            r3.getClass()
            int r4 = r3.hashCode()
            r0 = 48
            if (r4 == r0) goto L7b
            r0 = 49
            if (r4 == r0) goto L6f
            r0 = 3569038(0x36758e, float:5.001287E-39)
            if (r4 == r0) goto L66
            r0 = 97196323(0x5cb1923, float:1.9099262E-35)
            if (r4 == r0) goto L5d
            goto L83
        L5d:
            java.lang.String r4 = "false"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L84
            goto L83
        L66:
            java.lang.String r4 = "true"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L78
            goto L83
        L6f:
            java.lang.String r4 = "1"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L78
            goto L83
        L78:
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            return r3
        L7b:
            java.lang.String r4 = "0"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L84
        L83:
            return r1
        L84:
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.DeviceKt.parseVivoRfApSmart5gDisabledSetting(java.lang.String, java.lang.String):java.lang.Boolean");
    }

    public static final Boolean probeVivoGnssTier1LiveReady(Context context) {
        PackageManager packageManager;
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        Object objCreateFailure4;
        Object objCreateFailure5;
        Object objCreateFailure6;
        Object objCreateFailure7;
        Object objCreateFailure8;
        Object objCreateFailure9;
        String[] strArr;
        if (context == null || (packageManager = context.getPackageManager()) == null) {
            return null;
        }
        boolean z = true;
        try {
            objCreateFailure = Boolean.valueOf(Settings.Secure.getInt(context.getContentResolver(), "location_mode") == 3);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (Result.m691exceptionOrNullimpl(objCreateFailure) != null) {
            try {
                LocationManager locationManager = (LocationManager) context.getSystemService(LocationManager.class);
                if (locationManager == null || !locationManager.isLocationEnabled()) {
                    z = false;
                }
                objCreateFailure2 = Boolean.valueOf(z);
            } catch (Throwable th2) {
                objCreateFailure2 = ResultKt.createFailure(th2);
            }
            Object obj = Boolean.FALSE;
            if (objCreateFailure2 instanceof Result.Failure) {
                objCreateFailure2 = obj;
            }
            objCreateFailure = (Boolean) objCreateFailure2;
        }
        if (!((Boolean) objCreateFailure).booleanValue()) {
            return Boolean.FALSE;
        }
        try {
            packageManager.getPackageInfo("com.vivo.carrierlocation", 0);
            objCreateFailure3 = Boolean.TRUE;
        } catch (Throwable th3) {
            objCreateFailure3 = ResultKt.createFailure(th3);
        }
        Boolean bool = Boolean.FALSE;
        if (objCreateFailure3 instanceof Result.Failure) {
            objCreateFailure3 = bool;
        }
        boolean zBooleanValue = ((Boolean) objCreateFailure3).booleanValue();
        if (zBooleanValue && packageManager.checkPermission("android.permission.ACCESS_FINE_LOCATION", "com.vivo.carrierlocation") != 0) {
            return bool;
        }
        try {
            objCreateFailure4 = Settings.Global.getString(context.getContentResolver(), "assisted_gps_supl_host");
        } catch (Throwable th4) {
            objCreateFailure4 = ResultKt.createFailure(th4);
        }
        if (objCreateFailure4 instanceof Result.Failure) {
            objCreateFailure4 = null;
        }
        String str = (String) objCreateFailure4;
        if (str != null && !StringsKt.isBlank(str) && !str.equalsIgnoreCase("null") && !str.equals("supl.google.com")) {
            return Boolean.FALSE;
        }
        try {
            objCreateFailure5 = Settings.System.getString(context.getContentResolver(), "agps_slp_address");
        } catch (Throwable th5) {
            objCreateFailure5 = ResultKt.createFailure(th5);
        }
        if (objCreateFailure5 instanceof Result.Failure) {
            objCreateFailure5 = null;
        }
        String str2 = (String) objCreateFailure5;
        if (str2 != null && !StringsKt.isBlank(str2) && !str2.equalsIgnoreCase("null")) {
            return Boolean.FALSE;
        }
        try {
            objCreateFailure6 = Settings.Global.getString(context.getContentResolver(), "enable_gnss_raw_meas_full_tracking");
        } catch (Throwable th6) {
            objCreateFailure6 = ResultKt.createFailure(th6);
        }
        if (objCreateFailure6 instanceof Result.Failure) {
            objCreateFailure6 = null;
        }
        String str3 = (String) objCreateFailure6;
        if (str3 != null && Intrinsics.areEqual(StringsKt.trim(str3).toString(), "1")) {
            return Boolean.FALSE;
        }
        try {
            objCreateFailure7 = Settings.Global.getString(context.getContentResolver(), "location_background_throttle_package_whitelist");
        } catch (Throwable th7) {
            objCreateFailure7 = ResultKt.createFailure(th7);
        }
        if (objCreateFailure7 instanceof Result.Failure) {
            objCreateFailure7 = null;
        }
        String str4 = (String) objCreateFailure7;
        if (str4 != null && !StringsKt.isBlank(str4) && !str4.equalsIgnoreCase("null") && !StringsKt.contains(str4, "com.google.android.projection.gearhead", false)) {
            return Boolean.FALSE;
        }
        for (String str5 : UnsignedKt.listOf((Object[]) new String[]{"com.google.android.apps.maps", "vn.vietmap.live"})) {
            try {
                objCreateFailure9 = packageManager.getPackageInfo(str5, 4096);
            } catch (Throwable th8) {
                objCreateFailure9 = ResultKt.createFailure(th8);
            }
            if (objCreateFailure9 instanceof Result.Failure) {
                objCreateFailure9 = null;
            }
            PackageInfo packageInfo = (PackageInfo) objCreateFailure9;
            if (packageInfo != null && (strArr = packageInfo.requestedPermissions) != null && ArraysKt.indexOf(strArr, "android.permission.ACCESS_BACKGROUND_LOCATION") >= 0 && packageManager.checkPermission("android.permission.ACCESS_BACKGROUND_LOCATION", str5) != 0) {
                return Boolean.FALSE;
            }
        }
        try {
            objCreateFailure8 = Settings.Global.getString(context.getContentResolver(), "ntp_server");
        } catch (Throwable th9) {
            objCreateFailure8 = ResultKt.createFailure(th9);
        }
        if (objCreateFailure8 instanceof Result.Failure) {
            objCreateFailure8 = null;
        }
        String str6 = (String) objCreateFailure8;
        if (zBooleanValue || Intrinsics.areEqual(str, "supl.google.com") || Intrinsics.areEqual(str6, "0.pool.ntp.org")) {
            return Boolean.TRUE;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0318  */
    /* JADX WARN: Code duplicated, block: B:128:0x032e  */
    /* JADX WARN: Code duplicated, block: B:143:0x0387  */
    /* JADX WARN: Code duplicated, block: B:170:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:252:0x056c  */
    /* JADX WARN: Code duplicated, block: B:354:0x0816  */
    /* JADX WARN: Code duplicated, block: B:356:0x0830  */
    /* JADX WARN: Code duplicated, block: B:357:0x0832  */
    /* JADX WARN: Code duplicated, block: B:360:0x0837 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:364:0x0842  */
    /* JADX WARN: Code duplicated, block: B:366:0x0848  */
    /* JADX WARN: Code duplicated, block: B:369:0x0863  */
    /* JADX WARN: Code duplicated, block: B:371:0x0867  */
    /* JADX WARN: Code duplicated, block: B:372:0x0886  */
    /* JADX WARN: Code duplicated, block: B:374:0x088a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:375:0x088c  */
    /* JADX WARN: Code duplicated, block: B:376:0x0891  */
    /* JADX WARN: Code duplicated, block: B:378:0x08a9  */
    /* JADX WARN: Code duplicated, block: B:379:0x08ac  */
    /* JADX WARN: Code duplicated, block: B:382:0x08b6  */
    /* JADX WARN: Code duplicated, block: B:384:0x08ba  */
    /* JADX WARN: Code duplicated, block: B:386:0x08f8  */
    /* JADX WARN: Code duplicated, block: B:387:0x0903  */
    /* JADX WARN: Code duplicated, block: B:388:0x0907  */
    /* JADX WARN: Code duplicated, block: B:392:0x0937  */
    /* JADX WARN: Code duplicated, block: B:396:0x0966  */
    /* JADX WARN: Code duplicated, block: B:398:0x098a  */
    /* JADX WARN: Code duplicated, block: B:399:0x099b  */
    /* JADX WARN: Code duplicated, block: B:401:0x099e  */
    /* JADX WARN: Code duplicated, block: B:405:0x09be  */
    /* JADX WARN: Code duplicated, block: B:406:0x09c1  */
    /* JADX WARN: Code duplicated, block: B:408:0x09c5  */
    /* JADX WARN: Code duplicated, block: B:409:0x09c8  */
    /* JADX WARN: Code duplicated, block: B:430:0x09a1 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r34v2 */
    /* JADX WARN: Type inference failed for: r34v3, types: [int] */
    /* JADX WARN: Type inference failed for: r34v4 */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.Object[], java.lang.String[]] */
    public static final DeviceInfo readDeviceInfo(Context context) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Boolean bool;
        Boolean bool2;
        Object objCreateFailure3;
        String str;
        Boolean bool3;
        Boolean bool4;
        String str2;
        String str3;
        String strTrim;
        String strResolveFromProps$first$55;
        String str4;
        String str5;
        String str6;
        String upperCase;
        String str7;
        String str8;
        boolean zAreEqual;
        boolean z;
        int i;
        String strPadStart;
        boolean z2;
        String str9;
        boolean z3;
        boolean z4;
        Boolean boolValueOf;
        boolean z5;
        String str10;
        Long l;
        Long l2;
        String strDeviceInfoFromProps$first;
        String str11;
        ArrayList arrayList;
        Boolean bool5;
        Boolean bool6;
        String str12;
        MatcherMatchResult matcherMatchResultMatchEntire;
        Pair pair;
        boolean zAreEqual2;
        Object next;
        MatcherMatchResult matcherMatchResultMatchEntire2;
        Object objCreateFailure4;
        Boolean bool7;
        PackageManager packageManager;
        Object objCreateFailure5;
        String str13;
        try {
            InputStream inputStream = new ProcessBuilder("getprop").start().getInputStream();
            inputStream.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192);
            try {
                String text = UnsignedKt.readText(bufferedReader);
                bufferedReader.close();
                objCreateFailure = parseGetprop(text);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ResultKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            objCreateFailure = ResultKt.createFailure(th3);
        }
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        boolean z6 = objCreateFailure instanceof Result.Failure;
        Object obj = objCreateFailure;
        if (z6) {
            obj = emptyMap;
        }
        Map map = (Map) obj;
        String kernelRelease = readKernelRelease();
        try {
            objCreateFailure2 = Long.valueOf(Os.sysconf(OsConstants._SC_PAGESIZE));
        } catch (Throwable th4) {
            objCreateFailure2 = ResultKt.createFailure(th4);
        }
        boolean z7 = objCreateFailure2 instanceof Result.Failure;
        Object obj2 = objCreateFailure2;
        if (z7) {
            obj2 = 0L;
        }
        long jLongValue = ((Number) obj2).longValue();
        boolean zIsVivoProps = DeviceIdentityResolver.isVivoProps(map);
        String str14 = Build.MODEL;
        str14.getClass();
        if (context == null || (packageManager = context.getPackageManager()) == null) {
            bool = null;
        } else {
            try {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo("com.android.camera", 0);
                applicationInfo.getClass();
                objCreateFailure5 = Boolean.valueOf((applicationInfo.flags & 128) != 0 || ((str13 = applicationInfo.sourceDir) != null && StringsKt__StringsJVMKt.startsWith(str13, "/data/app/", false)));
            } catch (Throwable th5) {
                objCreateFailure5 = ResultKt.createFailure(th5);
            }
            if (objCreateFailure5 instanceof Result.Failure) {
                objCreateFailure5 = null;
            }
            bool = (Boolean) objCreateFailure5;
        }
        Boolean boolProbeVivoGnssTier1LiveReady = zIsVivoProps ? probeVivoGnssTier1LiveReady(context) : null;
        if (zIsVivoProps) {
            if (context == null) {
                bool7 = null;
            } else {
                try {
                    objCreateFailure4 = parseVivoRfApSmart5gDisabledSetting(Settings.Global.getString(context.getContentResolver(), "data_network_access_change"), Settings.Global.getString(context.getContentResolver(), "vivo_smart_5g"));
                } catch (Throwable th6) {
                    objCreateFailure4 = ResultKt.createFailure(th6);
                }
                if (objCreateFailure4 instanceof Result.Failure) {
                    objCreateFailure4 = null;
                }
                bool7 = (Boolean) objCreateFailure4;
            }
            bool2 = bool7;
        } else {
            bool2 = null;
        }
        try {
            String radioVersion = Build.getRadioVersion();
            objCreateFailure3 = radioVersion;
            if (radioVersion == null) {
                objCreateFailure3 = "";
            }
        } catch (Throwable th7) {
            objCreateFailure3 = ResultKt.createFailure(th7);
        }
        boolean z8 = objCreateFailure3 instanceof Result.Failure;
        Object obj3 = objCreateFailure3;
        if (z8) {
            obj3 = "";
        }
        String str15 = (String) obj3;
        kernelRelease.getClass();
        boolean zIsVivoProps2 = DeviceIdentityResolver.isVivoProps(map);
        String str16 = zIsVivoProps2 ? "vivo" : "oplus";
        String strResolveFromProps$first$56 = DeviceIdentityResolver.resolveFromProps$first$55(map, "ro.product.model");
        DeviceIdentityResolver.normalizeModelCode(strResolveFromProps$first$56);
        String strResolveFromProps$first$57 = DeviceIdentityResolver.resolveFromProps$first$55(map, "ro.vivo.hardware.version", "ro.hardware.bbk");
        String strResolveFromProps$first$58 = DeviceIdentityResolver.resolveFromProps$first$55(map, "ro.boot.oem_name", "ro.vivo.oem.name");
        String strResolveFromProps$first$59 = DeviceIdentityResolver.resolveFromProps$first$55(map, "ro.boot.vbmeta.device_state");
        Locale locale = Locale.ROOT;
        String lowerCase = strResolveFromProps$first$59.toLowerCase(locale);
        lowerCase.getClass();
        String lowerCase2 = StringsKt.trim(DeviceIdentityResolver.resolveFromProps$first$55(map, "ro.vivo.product.overseas")).toString().toLowerCase(locale);
        lowerCase2.getClass();
        String string = StringsKt.trim(DeviceIdentityResolver.resolveFromProps$first$55(map, "ro.boot.ota_overlay_parts")).toString();
        String strResolveFromProps$first$510 = DeviceIdentityResolver.resolveFromProps$first$55(map, "ro.build.fingerprint");
        Boolean bool8 = bool2;
        String str17 = "IN";
        if (DeviceIdentityResolver.isVivoProps(map)) {
            str = kernelRelease;
            bool3 = bool;
            bool4 = boolProbeVivoGnssTier1LiveReady;
            Iterator it = UnsignedKt.listOf((Object[]) new String[]{"ro.vivo.product.version", "ro.vivo.build.version", "ro.vivo.os.build.display.id", "ro.build.display.id"}).iterator();
            while (true) {
                if (!it.hasNext()) {
                    str2 = "ro.build.fingerprint";
                    strTrim = "";
                    break;
                }
                String str18 = (String) map.get((String) it.next());
                if (str18 == null) {
                    str18 = "";
                }
                char[] cArr = EnginePackageKt.DISPLAY_LABEL_TRIM;
                strTrim = StringsKt.trim(str18, Arrays.copyOf(cArr, cArr.length));
                if (!StringsKt.isBlank(strTrim)) {
                    str2 = "ro.build.fingerprint";
                    break;
                }
            }
        } else {
            str = kernelRelease;
            bool3 = bool;
            bool4 = boolProbeVivoGnssTier1LiveReady;
            String str19 = (String) map.get("ro.build.display.id");
            if (str19 == null) {
                str19 = "";
            }
            char[] cArr2 = EnginePackageKt.DISPLAY_LABEL_TRIM;
            String strTrim2 = StringsKt.trim(str19, Arrays.copyOf(cArr2, cArr2.length));
            String str20 = (String) map.get("ro.build.fingerprint");
            if (str20 == null) {
                str20 = "";
            }
            String str21 = (String) map.get("persist.sys.oplus.ota_ver_display");
            if (str21 == null) {
                str21 = "";
            }
            str2 = "ro.build.fingerprint";
            String strTrim3 = StringsKt.trim(str21, Arrays.copyOf(cArr2, cArr2.length));
            Regex regex = DeviceIdentityResolver.DISPLAY_LABEL_REGEX;
            MatcherMatchResult matcherMatchResultMatchEntire3 = regex.matchEntire(strTrim2);
            MatcherMatchResult matcherMatchResultMatchEntire4 = regex.matchEntire(strTrim3);
            MatcherMatchResult matcherMatchResultMatchEntire5 = DeviceIdentityResolver.oplusFingerprintRegex.matchEntire(str20);
            if (matcherMatchResultMatchEntire3 == null || matcherMatchResultMatchEntire5 == null) {
                str3 = strTrim3;
            } else {
                str3 = strTrim3;
                if (UnsignedKt.listOf((Object[]) new String[]{((ReversedListReadOnly) matcherMatchResultMatchEntire3.getGroupValues()).get(1), ((ReversedListReadOnly) matcherMatchResultMatchEntire3.getGroupValues()).get(1) + "IN", ((ReversedListReadOnly) matcherMatchResultMatchEntire3.getGroupValues()).get(1) + "EEA"}).contains(((ReversedListReadOnly) matcherMatchResultMatchEntire5.getGroupValues()).get(1)) && Intrinsics.areEqual(((ReversedListReadOnly) matcherMatchResultMatchEntire5.getGroupValues()).get(2), ((ReversedListReadOnly) matcherMatchResultMatchEntire3.getGroupValues()).get(2)) && ((StringsKt__StringsJVMKt.startsWith((String) ((ReversedListReadOnly) matcherMatchResultMatchEntire3.getGroupValues()).get(1), "CPH", false) && Intrinsics.areEqual(((ReversedListReadOnly) matcherMatchResultMatchEntire3.getGroupValues()).get(2), "17")) || (matcherMatchResultMatchEntire4 != null && (!Intrinsics.areEqual(((ReversedListReadOnly) matcherMatchResultMatchEntire4.getGroupValues()).get(1), ((ReversedListReadOnly) matcherMatchResultMatchEntire3.getGroupValues()).get(1)) || !Intrinsics.areEqual(Trace.parts(str3), Trace.parts(strTrim2)))))) {
                    strTrim = strTrim2;
                }
            }
            strTrim = !StringsKt.isBlank(str3) ? str3 : null;
            if (strTrim == null) {
                strTrim = strTrim2;
            }
        }
        if (zIsVivoProps2) {
            strResolveFromProps$first$55 = DeviceIdentityResolver.resolveFromProps$first$55(map, "ro.vivo.market.name", "ro.product.marketname", "ro.product.model");
            if (strResolveFromProps$first$55.length() == 0) {
                strResolveFromProps$first$55 = str14;
            }
        } else {
            strResolveFromProps$first$55 = DeviceIdentityResolver.resolveFromProps$first$55(map, "ro.vendor.oplus.market.name", "ro.oppo.market.name");
            if (strResolveFromProps$first$55.length() == 0) {
                strResolveFromProps$first$55 = str14;
            }
        }
        String strResolveFromProps$first$511 = DeviceIdentityResolver.resolveFromProps$first$55(map, "ro.boot.prjname");
        String string2 = zIsVivoProps2 ? StringsKt.trim(DeviceIdentityResolver.resolveFromProps$first$55(map, "ro.vivo.product.model", "ro.vivo.system.product.model")).toString() : "";
        String strResolveFromProps$first$512 = !zIsVivoProps2 ? DeviceIdentityResolver.resolveFromProps$first$55(map, "ro.separate.soft") : "";
        if (zIsVivoProps2) {
            if (StringsKt.isBlank(strResolveFromProps$first$511)) {
                strResolveFromProps$first$512 = DeviceIdentityResolver.resolveVivoProjectInternal(strResolveFromProps$first$57, string2, strResolveFromProps$first$56, string, strResolveFromProps$first$58, true);
            } else {
                strResolveFromProps$first$512 = strResolveFromProps$first$511;
            }
        } else if (!StringsKt.isBlank(strResolveFromProps$first$511)) {
            strResolveFromProps$first$512 = strResolveFromProps$first$511;
        } else if (DeviceIdentityResolver.globalDeviceByFingerprint(strResolveFromProps$first$510) != null) {
            strResolveFromProps$first$512 = "";
        }
        if (zIsVivoProps2 && StringsKt.isBlank(strResolveFromProps$first$511)) {
            DeviceIdentityResolver.resolveVivoProjectInternal(strResolveFromProps$first$57, string2, strResolveFromProps$first$56, string, strResolveFromProps$first$58, false);
        }
        if (zIsVivoProps2) {
            str4 = (String) DeviceIdentityResolver.labelByProjectAlias.get(StringsKt.trim(strResolveFromProps$first$512).toString());
            if (str4 == null) {
                str4 = strResolveFromProps$first$55;
            } else {
                if (!StringsKt.isBlank(strResolveFromProps$first$55) && !strResolveFromProps$first$55.equalsIgnoreCase(strResolveFromProps$first$56)) {
                    str4 = null;
                }
                if (str4 == null) {
                    str4 = strResolveFromProps$first$55;
                }
            }
        } else if (!DeviceIdentityResolver.hasManifestMismatch(strResolveFromProps$first$510, strResolveFromProps$first$511) || (str4 = (String) DeviceIdentityResolver.labelByProjectAlias.get(StringsKt.trim(strResolveFromProps$first$511).toString())) == null) {
            str4 = strResolveFromProps$first$55;
        }
        String str22 = strResolveFromProps$first$55;
        if (zIsVivoProps2) {
            str6 = str4;
            upperCase = "GLO";
            if (lowerCase2.equalsIgnoreCase("yes")) {
                str5 = lowerCase2;
            } else {
                if (DeviceIdentityResolver.isVivoCnOemName(strResolveFromProps$first$58)) {
                    str5 = lowerCase2;
                } else {
                    String string3 = StringsKt.trim(strResolveFromProps$first$58).toString();
                    if (string3.length() > 0) {
                        str5 = lowerCase2;
                        if (DeviceIdentityResolver.vivoGloOemRegex.matches(string3)) {
                        }
                    } else {
                        str5 = lowerCase2;
                    }
                    if (!DeviceIdentityResolver.VIVO_CN_VERSION_REGEX.matches(strTrim)) {
                        if (!DeviceIdentityResolver.VIVO_GLO_VERSION_REGEX.matches(strTrim)) {
                            List list = ProfileRegistry.chinaProducts;
                            if (list == null || !list.isEmpty()) {
                                Iterator it2 = list.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        Iterator it3 = it2;
                                        if (!StringsKt__StringsJVMKt.startsWith(strResolveFromProps$first$510, (String) it2.next(), false)) {
                                            it2 = it3;
                                        }
                                    }
                                }
                            }
                            if (DeviceIdentityResolver.globalDeviceByFingerprint(strResolveFromProps$first$510) == null) {
                                str7 = "";
                            }
                        }
                    }
                }
                str7 = "CN";
            }
            str7 = upperCase;
        } else {
            str5 = lowerCase2;
            str6 = str4;
            List list2 = ProfileRegistry.chinaProducts;
            if (list2 == null || !list2.isEmpty()) {
                Iterator it4 = list2.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        Iterator it5 = it4;
                        if (StringsKt__StringsJVMKt.startsWith(strResolveFromProps$first$510, (String) it4.next(), false)) {
                            str7 = "CN";
                        } else {
                            it4 = it5;
                        }
                    }
                }
            }
            upperCase = DeviceIdentityResolver.resolveFromProps$first$55(map, "persist.sys.oplus.region", "ro.vendor.oplus.regionmark").toUpperCase(Locale.ROOT);
            upperCase.getClass();
            str7 = upperCase;
        }
        String str23 = strTrim;
        String str24 = str7;
        if (zIsVivoProps2) {
            str8 = strResolveFromProps$first$56;
            zAreEqual = (lowerCase.equals("unlocked") || Intrinsics.areEqual(map.get("ro.boot.flash.locked"), "0") || (!lowerCase.equals("locked") && !Intrinsics.areEqual(map.get("ro.boot.flash.locked"), "1"))) ? false : true;
        } else {
            str8 = strResolveFromProps$first$56;
            zAreEqual = Intrinsics.areEqual(map.get("ro.boot.flash.locked"), "1");
        }
        boolean zAreEqual3 = Intrinsics.areEqual(map.get("ro.boot.verifiedbootstate"), "green");
        boolean z9 = !zIsVivoProps2 ? !(Intrinsics.areEqual(map.get("ro.boot.flash.locked"), "0") && Intrinsics.areEqual(map.get("ro.boot.verifiedbootstate"), "orange")) : !(lowerCase.equals("unlocked") || Intrinsics.areEqual(map.get("ro.boot.flash.locked"), "0") || Intrinsics.areEqual(map.get("ro.boot.verifiedbootstate"), "orange"));
        DeviceIdentityResolver.deviceByProject(strResolveFromProps$first$512);
        String strDetectFirmwareMarket$first = DeviceIdentityResolver.detectFirmwareMarket$first(map, str2);
        if (DeviceIdentityResolver.isVivoProps(map)) {
            String string4 = StringsKt.trim(DeviceIdentityResolver.detectFirmwareMarket$first(map, "ro.boot.oem_name", "ro.vivo.oem.name")).toString();
            String string5 = StringsKt.trim(string4).toString();
            if (string5.length() == 0) {
                str17 = null;
            } else {
                Iterator it6 = GeneratedOemPolicy.VIVO_OEM_MARKET_PREFIXES.iterator();
                do {
                    if (!it6.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it6.next();
                } while (!StringsKt__StringsJVMKt.startsWith(string5, (String) next, false));
                String str25 = (String) next;
                if (str25 == null || (matcherMatchResultMatchEntire2 = DeviceIdentityResolver.VIVO_OEM_MARKET_TAIL_REGEX.matchEntire(StringsKt.removePrefix(str25, string5))) == null || (str17 = (String) ((ReversedListReadOnly) matcherMatchResultMatchEntire2.getGroupValues()).get(1)) == null) {
                    str17 = null;
                } else {
                    String str26 = (String) GeneratedOemPolicy.VIVO_OEM_MARKET_ALIASES.get(str17);
                    if (str26 != null) {
                        str17 = str26;
                    }
                }
            }
            if (str17 == null) {
                if (DeviceIdentityResolver.isVivoCnOemName(string4)) {
                    str17 = "CN";
                } else {
                    List list3 = ProfileRegistry.chinaProducts;
                    if (list3 == null || !list3.isEmpty()) {
                        Iterator it7 = list3.iterator();
                        while (true) {
                            if (it7.hasNext()) {
                                if (StringsKt__StringsJVMKt.startsWith(strDetectFirmwareMarket$first, (String) it7.next(), false)) {
                                    str17 = "CN";
                                }
                            }
                        }
                    }
                    str17 = "";
                }
            }
            z = false;
        } else {
            List list4 = ProfileRegistry.chinaProducts;
            if (list4 == null || !list4.isEmpty()) {
                Iterator it8 = list4.iterator();
                while (true) {
                    if (it8.hasNext()) {
                        z = false;
                        if (StringsKt__StringsJVMKt.startsWith(strDetectFirmwareMarket$first, (String) it8.next(), false)) {
                            str17 = "CN";
                        }
                    } else {
                        z = false;
                        i = 1;
                    }
                }
            } else {
                i = 1;
                z = false;
            }
            char[] cArr3 = new char[i];
            cArr3[z ? 1 : 0] = '/';
            String str27 = (String) CollectionsKt.getOrNull(i, StringsKt.split$default(strDetectFirmwareMarket$first, cArr3));
            if (str27 == null) {
                str27 = "";
            }
            if (StringsKt__StringsJVMKt.endsWith(str27, "EEA", z)) {
                str17 = "EU";
            } else if (!StringsKt__StringsJVMKt.endsWith(str27, "IN", z)) {
                String string6 = StringsKt.trim(DeviceIdentityResolver.detectFirmwareMarket$first(map, "ro.build.oplus_nv_id", "ro.oplus.nv_id", "ro.vendor.oplus.nv_id", "persist.sys.oplus.nv_id")).toString();
                Locale locale2 = Locale.ROOT;
                String upperCase2 = string6.toUpperCase(locale2);
                upperCase2.getClass();
                if (DeviceIdentityResolver.NV_BIN_REGEX.matches(upperCase2)) {
                    TuplesKt.checkRadix(2);
                    int i2 = Integer.parseInt(upperCase2, 2);
                    TuplesKt.checkRadix(16);
                    String string7 = Integer.toString(i2, 16);
                    string7.getClass();
                    String upperCase3 = string7.toUpperCase(locale2);
                    upperCase3.getClass();
                    strPadStart = StringsKt.padStart(upperCase3);
                } else {
                    strPadStart = DeviceIdentityResolver.NV_HEX_REGEX.matches(upperCase2) ? StringsKt.padStart(upperCase2) : "";
                }
                String str28 = (String) GeneratedOemPolicy.OPLUS_NV_ID_MARKETS.get(strPadStart);
                if (str28 != null) {
                    str17 = str28;
                } else {
                    String upperCase4 = StringsKt.trim(DeviceIdentityResolver.detectFirmwareMarket$first(map, "ro.vendor.oplus.regionmark", "ro.oplus.pipeline.region", "persist.sys.oplus.region")).toString().toUpperCase(locale2);
                    upperCase4.getClass();
                    str17 = (String) GeneratedOemPolicy.OPLUS_REGIONMARK_MARKETS.get(upperCase4);
                    if (str17 == null) {
                        str17 = "";
                    }
                }
            }
        }
        String strRemovePrefix = StringsKt.removePrefix("_", DeviceIdentityResolver.resolveFromProps$first$55(map, "ro.boot.slot_suffix"));
        Locale locale3 = Locale.ROOT;
        String upperCase5 = strRemovePrefix.toUpperCase(locale3);
        upperCase5.getClass();
        string.getClass();
        String string8 = StringsKt.trim(deviceInfoFromProps$first(map, "ro.boot.vivo.satellite.support")).toString();
        String string9 = StringsKt.trim(deviceInfoFromProps$first(map, "debug.camera.country.code")).toString();
        Integer intOrNull = StringsKt__StringsJVMKt.toIntOrNull(StringsKt.trim(deviceInfoFromProps$first(map, "ro.build.version.sdk")).toString());
        ?? IntValue = intOrNull != null ? intOrNull.intValue() : z;
        String lowerCase3 = StringsKt.trim(deviceInfoFromProps$first(map, "vendor.mtk.md1.status")).toString().toLowerCase(locale3);
        lowerCase3.getClass();
        String string10 = StringsKt.trim(deviceInfoFromProps$first(map, "gsm.version.baseband")).toString();
        if (string10.length() == 0) {
            string10 = StringsKt.trim(str15).toString();
            if (!hasValidBasebandVersion(string10)) {
                string10 = null;
            }
            if (string10 == null) {
                string10 = "";
            }
        }
        String string11 = StringsKt.trim(deviceInfoFromProps$first(map, "ro.boot.hardware")).toString();
        String string12 = StringsKt.trim(deviceInfoFromProps$first(map, "gsm.sim.operator.numeric")).toString();
        String string13 = StringsKt.trim(deviceInfoFromProps$first(map, "persist.sys.u.version")).toString();
        boolean z10 = zIsVivoProps2 && Intrinsics.areEqual(StringsKt.trim(deviceInfoFromProps$first(map, "persist.sys.u.convert_hold")).toString(), "1");
        if (zIsVivoProps2) {
            z2 = zAreEqual3;
            boolean z11 = Intrinsics.areEqual(StringsKt.trim(deviceInfoFromProps$first(map, "persist.sys.u.rf_hold")).toString(), "1") || StringsKt.trim(deviceInfoFromProps$first(map, "persist.vendor.radio.nr_display_rule")).toString().length() > 0 || StringsKt.trim(deviceInfoFromProps$first(map, "persist.vendor.radio.nr_display_rule.2")).toString().length() > 0;
            if (zIsVivoProps2) {
                str9 = upperCase5;
                boolean z12 = StringsKt__StringsJVMKt.equals(StringsKt.trim(deviceInfoFromProps$first(map, "persist.vivo.support.aol_mipc")).toString(), "true");
                if (zIsVivoProps2 || (!z11 && (!z12 || z10))) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (zIsVivoProps2 || !StringsKt__StringsJVMKt.equals(StringsKt.trim(deviceInfoFromProps$first(map, "bluetooth.sco.managed_by_audio")).toString(), "true")) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (zIsVivoProps2) {
                    boolValueOf = Boolean.valueOf(Intrinsics.areEqual(StringsKt.trim(deviceInfoFromProps$first(map, "ro.vivo.sensor.gyro_bias_model_algo_init_tmp")).toString(), "30"));
                } else {
                    boolValueOf = null;
                }
                if (zIsVivoProps2) {
                    if (bool3 != null) {
                        zAreEqual2 = bool3.booleanValue();
                    } else {
                        zAreEqual2 = Intrinsics.areEqual(StringsKt.trim(deviceInfoFromProps$first(map, "debug.camera.thread_monitor")).toString(), "1");
                    }
                    if (zAreEqual2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                } else {
                    z5 = false;
                }
                if (X9uSuperSync.PROJECTS.contains(strResolveFromProps$first$512)) {
                    l2 = cachedSuperBytes;
                    if (l2 == null) {
                        GeneratedX9uSuperSyncSpec generatedX9uSuperSyncSpec = X9uSuperSync.spec;
                        File file = new File("/sys/class/block");
                        File file2 = new File("/sys/block");
                        str10 = str9;
                        File file3 = new File("/proc/partitions");
                        File file4 = new File("/dev/block/by-name/super");
                        Regex regex2 = SuperLayoutProbe.WHITESPACE_REGEX;
                        FileBlockFsAdapter fileBlockFsAdapter = new FileBlockFsAdapter(file, file2, file3, file4, null, 16);
                        l = null;
                        l2 = SuperLayoutProbe.probe(fileBlockFsAdapter, null).superBytes;
                        if (l2 != null) {
                            cachedSuperBytes = Long.valueOf(l2.longValue());
                        }
                    } else {
                        str10 = str9;
                    }
                    boolean zAreEqual4 = Intrinsics.areEqual(map.get("sys.boot_completed"), "1");
                    strDeviceInfoFromProps$first = deviceInfoFromProps$first(map, "sys.boot.reason", "ro.boot.bootreason");
                    String strDeviceInfoFromProps$first2 = deviceInfoFromProps$first(map, "ro.boot.snapshot_merge.status");
                    Long l3 = l2;
                    str11 = (String) map.get("persist.sys.oplus.ota_ver_display");
                    if (str11 == null) {
                        str11 = "";
                    }
                    String str29 = str11;
                    String strDeviceInfoFromProps$first3 = deviceInfoFromProps$first(map, "ro.build.version.security_patch");
                    String strDeviceInfoFromProps$first4 = deviceInfoFromProps$first(map, "ro.build.date.utc");
                    arrayList = new ArrayList();
                    for (Map.Entry entry : map.entrySet()) {
                        String str30 = strDeviceInfoFromProps$first;
                        String str31 = (String) entry.getKey();
                        String str32 = str17;
                        str12 = (String) entry.getValue();
                        String str33 = lowerCase3;
                        matcherMatchResultMatchEntire = PARTITION_DATE_REGEX.matchEntire(str31);
                        if (matcherMatchResultMatchEntire != null) {
                            pair = new Pair(((ReversedListReadOnly) matcherMatchResultMatchEntire.getGroupValues()).get(1), str12);
                        } else {
                            pair = null;
                        }
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                        lowerCase3 = str33;
                        str17 = str32;
                        strDeviceInfoFromProps$first = str30;
                    }
                    String str34 = strDeviceInfoFromProps$first;
                    String str35 = str17;
                    String str36 = lowerCase3;
                    Map map2 = MapsKt__MapsKt.toMap(arrayList);
                    String strDeviceInfoFromProps$first5 = deviceInfoFromProps$first(map, "ro.build.version.release");
                    if (zIsVivoProps2) {
                        bool5 = bool8;
                    } else {
                        bool5 = null;
                    }
                    if (zIsVivoProps2) {
                        bool6 = bool4;
                    } else {
                        bool6 = null;
                    }
                    return new DeviceInfo(str6, strResolveFromProps$first$512, str23, str, str24, str10, strResolveFromProps$first$510, zAreEqual, z2, zAreEqual4, str34, strDeviceInfoFromProps$first2, z9, str22, jLongValue, str29, strDeviceInfoFromProps$first3, strDeviceInfoFromProps$first4, map2, strDeviceInfoFromProps$first5, str35, l3, str16, str8, strResolveFromProps$first$57, strResolveFromProps$first$58, lowerCase, string8, string9, IntValue, str5, str36, string10, string11, string12, string, string13, z5, z3, bool5, bool6, boolValueOf, z4, 0, 1024);
                }
                str10 = str9;
                l = null;
                l2 = l;
                boolean zAreEqual5 = Intrinsics.areEqual(map.get("sys.boot_completed"), "1");
                strDeviceInfoFromProps$first = deviceInfoFromProps$first(map, "sys.boot.reason", "ro.boot.bootreason");
                String strDeviceInfoFromProps$first6 = deviceInfoFromProps$first(map, "ro.boot.snapshot_merge.status");
                Long l4 = l2;
                str11 = (String) map.get("persist.sys.oplus.ota_ver_display");
                if (str11 == null) {
                    str11 = "";
                }
                String str210 = str11;
                String strDeviceInfoFromProps$first7 = deviceInfoFromProps$first(map, "ro.build.version.security_patch");
                String strDeviceInfoFromProps$first8 = deviceInfoFromProps$first(map, "ro.build.date.utc");
                arrayList = new ArrayList();
                while (r44.hasNext()) {
                    String str37 = strDeviceInfoFromProps$first;
                    String str38 = (String) entry.getKey();
                    String str39 = str17;
                    str12 = (String) entry.getValue();
                    String str310 = lowerCase3;
                    matcherMatchResultMatchEntire = PARTITION_DATE_REGEX.matchEntire(str38);
                    if (matcherMatchResultMatchEntire != null) {
                        pair = new Pair(((ReversedListReadOnly) matcherMatchResultMatchEntire.getGroupValues()).get(1), str12);
                    } else {
                        pair = null;
                    }
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                    lowerCase3 = str310;
                    str17 = str39;
                    strDeviceInfoFromProps$first = str37;
                }
                String str311 = strDeviceInfoFromProps$first;
                String str312 = str17;
                String str313 = lowerCase3;
                Map map3 = MapsKt__MapsKt.toMap(arrayList);
                String strDeviceInfoFromProps$first9 = deviceInfoFromProps$first(map, "ro.build.version.release");
                if (zIsVivoProps2) {
                    bool5 = bool8;
                } else {
                    bool5 = null;
                }
                if (zIsVivoProps2) {
                    bool6 = bool4;
                } else {
                    bool6 = null;
                }
                return new DeviceInfo(str6, strResolveFromProps$first$512, str23, str, str24, str10, strResolveFromProps$first$510, zAreEqual, z2, zAreEqual5, str311, strDeviceInfoFromProps$first6, z9, str22, jLongValue, str210, strDeviceInfoFromProps$first7, strDeviceInfoFromProps$first8, map3, strDeviceInfoFromProps$first9, str312, l4, str16, str8, strResolveFromProps$first$57, strResolveFromProps$first$58, lowerCase, string8, string9, IntValue, str5, str313, string10, string11, string12, string, string13, z5, z3, bool5, bool6, boolValueOf, z4, 0, 1024);
            }
            str9 = upperCase5;
            if (zIsVivoProps2) {
                z3 = false;
            } else {
                z3 = false;
            }
            if (zIsVivoProps2) {
                z4 = false;
            } else {
                z4 = false;
            }
            if (zIsVivoProps2) {
                boolValueOf = Boolean.valueOf(Intrinsics.areEqual(StringsKt.trim(deviceInfoFromProps$first(map, "ro.vivo.sensor.gyro_bias_model_algo_init_tmp")).toString(), "30"));
            } else {
                boolValueOf = null;
            }
            if (zIsVivoProps2) {
                z5 = false;
            } else {
                if (bool3 != null) {
                    zAreEqual2 = bool3.booleanValue();
                } else {
                    zAreEqual2 = Intrinsics.areEqual(StringsKt.trim(deviceInfoFromProps$first(map, "debug.camera.thread_monitor")).toString(), "1");
                }
                if (zAreEqual2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            }
            if (X9uSuperSync.PROJECTS.contains(strResolveFromProps$first$512)) {
                l2 = cachedSuperBytes;
                if (l2 == null) {
                    GeneratedX9uSuperSyncSpec generatedX9uSuperSyncSpec2 = X9uSuperSync.spec;
                    File file5 = new File("/sys/class/block");
                    File file6 = new File("/sys/block");
                    str10 = str9;
                    File file7 = new File("/proc/partitions");
                    File file8 = new File("/dev/block/by-name/super");
                    Regex regex3 = SuperLayoutProbe.WHITESPACE_REGEX;
                    FileBlockFsAdapter fileBlockFsAdapter2 = new FileBlockFsAdapter(file5, file6, file7, file8, null, 16);
                    l = null;
                    l2 = SuperLayoutProbe.probe(fileBlockFsAdapter2, null).superBytes;
                    if (l2 != null) {
                        cachedSuperBytes = Long.valueOf(l2.longValue());
                    }
                } else {
                    str10 = str9;
                }
                boolean zAreEqual6 = Intrinsics.areEqual(map.get("sys.boot_completed"), "1");
                strDeviceInfoFromProps$first = deviceInfoFromProps$first(map, "sys.boot.reason", "ro.boot.bootreason");
                String strDeviceInfoFromProps$first10 = deviceInfoFromProps$first(map, "ro.boot.snapshot_merge.status");
                Long l5 = l2;
                str11 = (String) map.get("persist.sys.oplus.ota_ver_display");
                if (str11 == null) {
                    str11 = "";
                }
                String str211 = str11;
                String strDeviceInfoFromProps$first11 = deviceInfoFromProps$first(map, "ro.build.version.security_patch");
                String strDeviceInfoFromProps$first12 = deviceInfoFromProps$first(map, "ro.build.date.utc");
                arrayList = new ArrayList();
                while (r44.hasNext()) {
                    String str314 = strDeviceInfoFromProps$first;
                    String str315 = (String) entry.getKey();
                    String str316 = str17;
                    str12 = (String) entry.getValue();
                    String str317 = lowerCase3;
                    matcherMatchResultMatchEntire = PARTITION_DATE_REGEX.matchEntire(str315);
                    if (matcherMatchResultMatchEntire != null) {
                        pair = new Pair(((ReversedListReadOnly) matcherMatchResultMatchEntire.getGroupValues()).get(1), str12);
                    } else {
                        pair = null;
                    }
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                    lowerCase3 = str317;
                    str17 = str316;
                    strDeviceInfoFromProps$first = str314;
                }
                String str318 = strDeviceInfoFromProps$first;
                String str319 = str17;
                String str3110 = lowerCase3;
                Map map4 = MapsKt__MapsKt.toMap(arrayList);
                String strDeviceInfoFromProps$first13 = deviceInfoFromProps$first(map, "ro.build.version.release");
                if (zIsVivoProps2) {
                    bool5 = bool8;
                } else {
                    bool5 = null;
                }
                if (zIsVivoProps2) {
                    bool6 = bool4;
                } else {
                    bool6 = null;
                }
                return new DeviceInfo(str6, strResolveFromProps$first$512, str23, str, str24, str10, strResolveFromProps$first$510, zAreEqual, z2, zAreEqual6, str318, strDeviceInfoFromProps$first10, z9, str22, jLongValue, str211, strDeviceInfoFromProps$first11, strDeviceInfoFromProps$first12, map4, strDeviceInfoFromProps$first13, str319, l5, str16, str8, strResolveFromProps$first$57, strResolveFromProps$first$58, lowerCase, string8, string9, IntValue, str5, str3110, string10, string11, string12, string, string13, z5, z3, bool5, bool6, boolValueOf, z4, 0, 1024);
            }
            str10 = str9;
            l = null;
            l2 = l;
            boolean zAreEqual7 = Intrinsics.areEqual(map.get("sys.boot_completed"), "1");
            strDeviceInfoFromProps$first = deviceInfoFromProps$first(map, "sys.boot.reason", "ro.boot.bootreason");
            String strDeviceInfoFromProps$first14 = deviceInfoFromProps$first(map, "ro.boot.snapshot_merge.status");
            Long l6 = l2;
            str11 = (String) map.get("persist.sys.oplus.ota_ver_display");
            if (str11 == null) {
                str11 = "";
            }
            String str212 = str11;
            String strDeviceInfoFromProps$first15 = deviceInfoFromProps$first(map, "ro.build.version.security_patch");
            String strDeviceInfoFromProps$first16 = deviceInfoFromProps$first(map, "ro.build.date.utc");
            arrayList = new ArrayList();
            while (r44.hasNext()) {
                String str3111 = strDeviceInfoFromProps$first;
                String str3112 = (String) entry.getKey();
                String str3113 = str17;
                str12 = (String) entry.getValue();
                String str3114 = lowerCase3;
                matcherMatchResultMatchEntire = PARTITION_DATE_REGEX.matchEntire(str3112);
                if (matcherMatchResultMatchEntire != null) {
                    pair = new Pair(((ReversedListReadOnly) matcherMatchResultMatchEntire.getGroupValues()).get(1), str12);
                } else {
                    pair = null;
                }
                if (pair != null) {
                    arrayList.add(pair);
                }
                lowerCase3 = str3114;
                str17 = str3113;
                strDeviceInfoFromProps$first = str3111;
            }
            String str3115 = strDeviceInfoFromProps$first;
            String str3116 = str17;
            String str3117 = lowerCase3;
            Map map5 = MapsKt__MapsKt.toMap(arrayList);
            String strDeviceInfoFromProps$first17 = deviceInfoFromProps$first(map, "ro.build.version.release");
            if (zIsVivoProps2) {
                bool5 = bool8;
            } else {
                bool5 = null;
            }
            if (zIsVivoProps2) {
                bool6 = bool4;
            } else {
                bool6 = null;
            }
            return new DeviceInfo(str6, strResolveFromProps$first$512, str23, str, str24, str10, strResolveFromProps$first$510, zAreEqual, z2, zAreEqual7, str3115, strDeviceInfoFromProps$first14, z9, str22, jLongValue, str212, strDeviceInfoFromProps$first15, strDeviceInfoFromProps$first16, map5, strDeviceInfoFromProps$first17, str3116, l6, str16, str8, strResolveFromProps$first$57, strResolveFromProps$first$58, lowerCase, string8, string9, IntValue, str5, str3117, string10, string11, string12, string, string13, z5, z3, bool5, bool6, boolValueOf, z4, 0, 1024);
        }
        z2 = zAreEqual3;
        if (zIsVivoProps2) {
            str9 = upperCase5;
            if (StringsKt__StringsJVMKt.equals(StringsKt.trim(deviceInfoFromProps$first(map, "persist.vivo.support.aol_mipc")).toString(), "true")) {
            }
            if (zIsVivoProps2) {
                z3 = false;
            } else {
                z3 = false;
            }
            if (zIsVivoProps2) {
                z4 = false;
            } else {
                z4 = false;
            }
            if (zIsVivoProps2) {
                boolValueOf = Boolean.valueOf(Intrinsics.areEqual(StringsKt.trim(deviceInfoFromProps$first(map, "ro.vivo.sensor.gyro_bias_model_algo_init_tmp")).toString(), "30"));
            } else {
                boolValueOf = null;
            }
            if (zIsVivoProps2) {
                z5 = false;
            } else {
                if (bool3 != null) {
                    zAreEqual2 = bool3.booleanValue();
                } else {
                    zAreEqual2 = Intrinsics.areEqual(StringsKt.trim(deviceInfoFromProps$first(map, "debug.camera.thread_monitor")).toString(), "1");
                }
                if (zAreEqual2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            }
            if (X9uSuperSync.PROJECTS.contains(strResolveFromProps$first$512)) {
                l2 = cachedSuperBytes;
                if (l2 == null) {
                    GeneratedX9uSuperSyncSpec generatedX9uSuperSyncSpec3 = X9uSuperSync.spec;
                    File file9 = new File("/sys/class/block");
                    File file10 = new File("/sys/block");
                    str10 = str9;
                    File file11 = new File("/proc/partitions");
                    File file12 = new File("/dev/block/by-name/super");
                    Regex regex4 = SuperLayoutProbe.WHITESPACE_REGEX;
                    FileBlockFsAdapter fileBlockFsAdapter3 = new FileBlockFsAdapter(file9, file10, file11, file12, null, 16);
                    l = null;
                    l2 = SuperLayoutProbe.probe(fileBlockFsAdapter3, null).superBytes;
                    if (l2 != null) {
                        cachedSuperBytes = Long.valueOf(l2.longValue());
                    }
                } else {
                    str10 = str9;
                }
                boolean zAreEqual8 = Intrinsics.areEqual(map.get("sys.boot_completed"), "1");
                strDeviceInfoFromProps$first = deviceInfoFromProps$first(map, "sys.boot.reason", "ro.boot.bootreason");
                String strDeviceInfoFromProps$first18 = deviceInfoFromProps$first(map, "ro.boot.snapshot_merge.status");
                Long l7 = l2;
                str11 = (String) map.get("persist.sys.oplus.ota_ver_display");
                if (str11 == null) {
                    str11 = "";
                }
                String str213 = str11;
                String strDeviceInfoFromProps$first19 = deviceInfoFromProps$first(map, "ro.build.version.security_patch");
                String strDeviceInfoFromProps$first110 = deviceInfoFromProps$first(map, "ro.build.date.utc");
                arrayList = new ArrayList();
                while (r44.hasNext()) {
                    String str3118 = strDeviceInfoFromProps$first;
                    String str3119 = (String) entry.getKey();
                    String str31110 = str17;
                    str12 = (String) entry.getValue();
                    String str31111 = lowerCase3;
                    matcherMatchResultMatchEntire = PARTITION_DATE_REGEX.matchEntire(str3119);
                    if (matcherMatchResultMatchEntire != null) {
                        pair = new Pair(((ReversedListReadOnly) matcherMatchResultMatchEntire.getGroupValues()).get(1), str12);
                    } else {
                        pair = null;
                    }
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                    lowerCase3 = str31111;
                    str17 = str31110;
                    strDeviceInfoFromProps$first = str3118;
                }
                String str31112 = strDeviceInfoFromProps$first;
                String str31113 = str17;
                String str31114 = lowerCase3;
                Map map6 = MapsKt__MapsKt.toMap(arrayList);
                String strDeviceInfoFromProps$first111 = deviceInfoFromProps$first(map, "ro.build.version.release");
                if (zIsVivoProps2) {
                    bool5 = bool8;
                } else {
                    bool5 = null;
                }
                if (zIsVivoProps2) {
                    bool6 = bool4;
                } else {
                    bool6 = null;
                }
                return new DeviceInfo(str6, strResolveFromProps$first$512, str23, str, str24, str10, strResolveFromProps$first$510, zAreEqual, z2, zAreEqual8, str31112, strDeviceInfoFromProps$first18, z9, str22, jLongValue, str213, strDeviceInfoFromProps$first19, strDeviceInfoFromProps$first110, map6, strDeviceInfoFromProps$first111, str31113, l7, str16, str8, strResolveFromProps$first$57, strResolveFromProps$first$58, lowerCase, string8, string9, IntValue, str5, str31114, string10, string11, string12, string, string13, z5, z3, bool5, bool6, boolValueOf, z4, 0, 1024);
            }
            str10 = str9;
            l = null;
            l2 = l;
            boolean zAreEqual9 = Intrinsics.areEqual(map.get("sys.boot_completed"), "1");
            strDeviceInfoFromProps$first = deviceInfoFromProps$first(map, "sys.boot.reason", "ro.boot.bootreason");
            String strDeviceInfoFromProps$first112 = deviceInfoFromProps$first(map, "ro.boot.snapshot_merge.status");
            Long l8 = l2;
            str11 = (String) map.get("persist.sys.oplus.ota_ver_display");
            if (str11 == null) {
                str11 = "";
            }
            String str214 = str11;
            String strDeviceInfoFromProps$first113 = deviceInfoFromProps$first(map, "ro.build.version.security_patch");
            String strDeviceInfoFromProps$first114 = deviceInfoFromProps$first(map, "ro.build.date.utc");
            arrayList = new ArrayList();
            while (r44.hasNext()) {
                String str31115 = strDeviceInfoFromProps$first;
                String str31116 = (String) entry.getKey();
                String str31117 = str17;
                str12 = (String) entry.getValue();
                String str31118 = lowerCase3;
                matcherMatchResultMatchEntire = PARTITION_DATE_REGEX.matchEntire(str31116);
                if (matcherMatchResultMatchEntire != null) {
                    pair = new Pair(((ReversedListReadOnly) matcherMatchResultMatchEntire.getGroupValues()).get(1), str12);
                } else {
                    pair = null;
                }
                if (pair != null) {
                    arrayList.add(pair);
                }
                lowerCase3 = str31118;
                str17 = str31117;
                strDeviceInfoFromProps$first = str31115;
            }
            String str31119 = strDeviceInfoFromProps$first;
            String str311110 = str17;
            String str311111 = lowerCase3;
            Map map7 = MapsKt__MapsKt.toMap(arrayList);
            String strDeviceInfoFromProps$first115 = deviceInfoFromProps$first(map, "ro.build.version.release");
            if (zIsVivoProps2) {
                bool5 = bool8;
            } else {
                bool5 = null;
            }
            if (zIsVivoProps2) {
                bool6 = bool4;
            } else {
                bool6 = null;
            }
            return new DeviceInfo(str6, strResolveFromProps$first$512, str23, str, str24, str10, strResolveFromProps$first$510, zAreEqual, z2, zAreEqual9, str31119, strDeviceInfoFromProps$first112, z9, str22, jLongValue, str214, strDeviceInfoFromProps$first113, strDeviceInfoFromProps$first114, map7, strDeviceInfoFromProps$first115, str311110, l8, str16, str8, strResolveFromProps$first$57, strResolveFromProps$first$58, lowerCase, string8, string9, IntValue, str5, str311111, string10, string11, string12, string, string13, z5, z3, bool5, bool6, boolValueOf, z4, 0, 1024);
        }
        str9 = upperCase5;
        if (zIsVivoProps2) {
            z3 = false;
        } else {
            z3 = false;
        }
        if (zIsVivoProps2) {
            z4 = false;
        } else {
            z4 = false;
        }
        if (zIsVivoProps2) {
            boolValueOf = Boolean.valueOf(Intrinsics.areEqual(StringsKt.trim(deviceInfoFromProps$first(map, "ro.vivo.sensor.gyro_bias_model_algo_init_tmp")).toString(), "30"));
        } else {
            boolValueOf = null;
        }
        if (zIsVivoProps2) {
            z5 = false;
        } else {
            if (bool3 != null) {
                zAreEqual2 = bool3.booleanValue();
            } else {
                zAreEqual2 = Intrinsics.areEqual(StringsKt.trim(deviceInfoFromProps$first(map, "debug.camera.thread_monitor")).toString(), "1");
            }
            if (zAreEqual2) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        if (X9uSuperSync.PROJECTS.contains(strResolveFromProps$first$512)) {
            l2 = cachedSuperBytes;
            if (l2 == null) {
                GeneratedX9uSuperSyncSpec generatedX9uSuperSyncSpec4 = X9uSuperSync.spec;
                File file13 = new File("/sys/class/block");
                File file14 = new File("/sys/block");
                str10 = str9;
                File file15 = new File("/proc/partitions");
                File file16 = new File("/dev/block/by-name/super");
                Regex regex5 = SuperLayoutProbe.WHITESPACE_REGEX;
                FileBlockFsAdapter fileBlockFsAdapter4 = new FileBlockFsAdapter(file13, file14, file15, file16, null, 16);
                l = null;
                l2 = SuperLayoutProbe.probe(fileBlockFsAdapter4, null).superBytes;
                if (l2 != null) {
                    cachedSuperBytes = Long.valueOf(l2.longValue());
                }
            } else {
                str10 = str9;
            }
            boolean zAreEqual10 = Intrinsics.areEqual(map.get("sys.boot_completed"), "1");
            strDeviceInfoFromProps$first = deviceInfoFromProps$first(map, "sys.boot.reason", "ro.boot.bootreason");
            String strDeviceInfoFromProps$first116 = deviceInfoFromProps$first(map, "ro.boot.snapshot_merge.status");
            Long l9 = l2;
            str11 = (String) map.get("persist.sys.oplus.ota_ver_display");
            if (str11 == null) {
                str11 = "";
            }
            String str215 = str11;
            String strDeviceInfoFromProps$first117 = deviceInfoFromProps$first(map, "ro.build.version.security_patch");
            String strDeviceInfoFromProps$first118 = deviceInfoFromProps$first(map, "ro.build.date.utc");
            arrayList = new ArrayList();
            while (r44.hasNext()) {
                String str311112 = strDeviceInfoFromProps$first;
                String str311113 = (String) entry.getKey();
                String str311114 = str17;
                str12 = (String) entry.getValue();
                String str311115 = lowerCase3;
                matcherMatchResultMatchEntire = PARTITION_DATE_REGEX.matchEntire(str311113);
                if (matcherMatchResultMatchEntire != null) {
                    pair = new Pair(((ReversedListReadOnly) matcherMatchResultMatchEntire.getGroupValues()).get(1), str12);
                } else {
                    pair = null;
                }
                if (pair != null) {
                    arrayList.add(pair);
                }
                lowerCase3 = str311115;
                str17 = str311114;
                strDeviceInfoFromProps$first = str311112;
            }
            String str311116 = strDeviceInfoFromProps$first;
            String str311117 = str17;
            String str311118 = lowerCase3;
            Map map8 = MapsKt__MapsKt.toMap(arrayList);
            String strDeviceInfoFromProps$first119 = deviceInfoFromProps$first(map, "ro.build.version.release");
            if (zIsVivoProps2) {
                bool5 = bool8;
            } else {
                bool5 = null;
            }
            if (zIsVivoProps2) {
                bool6 = bool4;
            } else {
                bool6 = null;
            }
            return new DeviceInfo(str6, strResolveFromProps$first$512, str23, str, str24, str10, strResolveFromProps$first$510, zAreEqual, z2, zAreEqual10, str311116, strDeviceInfoFromProps$first116, z9, str22, jLongValue, str215, strDeviceInfoFromProps$first117, strDeviceInfoFromProps$first118, map8, strDeviceInfoFromProps$first119, str311117, l9, str16, str8, strResolveFromProps$first$57, strResolveFromProps$first$58, lowerCase, string8, string9, IntValue, str5, str311118, string10, string11, string12, string, string13, z5, z3, bool5, bool6, boolValueOf, z4, 0, 1024);
        }
        str10 = str9;
        l = null;
        l2 = l;
        boolean zAreEqual11 = Intrinsics.areEqual(map.get("sys.boot_completed"), "1");
        strDeviceInfoFromProps$first = deviceInfoFromProps$first(map, "sys.boot.reason", "ro.boot.bootreason");
        String strDeviceInfoFromProps$first1110 = deviceInfoFromProps$first(map, "ro.boot.snapshot_merge.status");
        Long l10 = l2;
        str11 = (String) map.get("persist.sys.oplus.ota_ver_display");
        if (str11 == null) {
            str11 = "";
        }
        String str216 = str11;
        String strDeviceInfoFromProps$first1111 = deviceInfoFromProps$first(map, "ro.build.version.security_patch");
        String strDeviceInfoFromProps$first1112 = deviceInfoFromProps$first(map, "ro.build.date.utc");
        arrayList = new ArrayList();
        while (r44.hasNext()) {
            String str311119 = strDeviceInfoFromProps$first;
            String str3111110 = (String) entry.getKey();
            String str3111111 = str17;
            str12 = (String) entry.getValue();
            String str3111112 = lowerCase3;
            matcherMatchResultMatchEntire = PARTITION_DATE_REGEX.matchEntire(str3111110);
            if (matcherMatchResultMatchEntire != null) {
                pair = new Pair(((ReversedListReadOnly) matcherMatchResultMatchEntire.getGroupValues()).get(1), str12);
            } else {
                pair = null;
            }
            if (pair != null) {
                arrayList.add(pair);
            }
            lowerCase3 = str3111112;
            str17 = str3111111;
            strDeviceInfoFromProps$first = str311119;
        }
        String str3111113 = strDeviceInfoFromProps$first;
        String str3111114 = str17;
        String str3111115 = lowerCase3;
        Map map9 = MapsKt__MapsKt.toMap(arrayList);
        String strDeviceInfoFromProps$first1113 = deviceInfoFromProps$first(map, "ro.build.version.release");
        if (zIsVivoProps2) {
            bool5 = bool8;
        } else {
            bool5 = null;
        }
        if (zIsVivoProps2) {
            bool6 = bool4;
        } else {
            bool6 = null;
        }
        return new DeviceInfo(str6, strResolveFromProps$first$512, str23, str, str24, str10, strResolveFromProps$first$510, zAreEqual, z2, zAreEqual11, str3111113, strDeviceInfoFromProps$first1110, z9, str22, jLongValue, str216, strDeviceInfoFromProps$first1111, strDeviceInfoFromProps$first1112, map9, strDeviceInfoFromProps$first1113, str3111114, l10, str16, str8, strResolveFromProps$first$57, strResolveFromProps$first$58, lowerCase, string8, string9, IntValue, str5, str3111115, string10, string11, string12, string, string13, z5, z3, bool5, bool6, boolValueOf, z4, 0, 1024);
    }

    public static /* synthetic */ DeviceInfo readDeviceInfo$default() {
        return readDeviceInfo(null);
    }

    public static final String readKernelRelease() {
        Object objCreateFailure;
        Object objCreateFailure2;
        try {
            objCreateFailure = Os.uname().release;
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = "";
        }
        CharSequence charSequence = (CharSequence) objCreateFailure;
        if (StringsKt.isBlank(charSequence)) {
            try {
                InputStream inputStream = new ProcessBuilder("uname", "-r").start().getInputStream();
                inputStream.getClass();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192);
                try {
                    objCreateFailure2 = StringsKt.trim(UnsignedKt.readText(bufferedReader)).toString();
                    bufferedReader.close();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        ResultKt.closeFinally(bufferedReader, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                objCreateFailure2 = ResultKt.createFailure(th4);
            }
            charSequence = (String) (objCreateFailure2 instanceof Result.Failure ? "" : objCreateFailure2);
        }
        return (String) charSequence;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x005f  */
    public static final long remainingBootWait(long j, RomProfile romProfile, Long l) {
        long jLongValue;
        UeCatalog.LiteRuntime liteRuntime;
        RuntimePackage runtimePackage;
        UeCatalog.LiteRuntime liteRuntime2;
        RuntimePolicy runtimePolicy;
        RuntimePackage runtimePackage2;
        RuntimePolicy runtimePolicy2;
        Regex regex = N6RootLifecycle.NC_SOCKET_SU_REGEX;
        if (l != null) {
            jLongValue = l.longValue();
        } else if (romProfile != null && (runtimePackage2 = romProfile.runtime) != null && (runtimePolicy2 = runtimePackage2.policy) != null) {
            jLongValue = runtimePolicy2.rootMinUptimeSeconds;
        } else if (romProfile == null || (liteRuntime2 = romProfile.ueLite) == null || (runtimePolicy = liteRuntime2.policy) == null) {
            if (Intrinsics.areEqual(null, "n6root")) {
                jLongValue = 120;
            } else {
                if (Intrinsics.areEqual((romProfile == null || (runtimePackage = romProfile.runtime) == null) ? null : runtimePackage.rootKind, "n6root")) {
                    jLongValue = 120;
                } else {
                    if (Intrinsics.areEqual((romProfile == null || (liteRuntime = romProfile.ueLite) == null) ? null : liteRuntime.rootKind, "n6root")) {
                        jLongValue = 120;
                    } else {
                        jLongValue = Intrinsics.areEqual(romProfile != null ? romProfile.deviceId : null, "find_x10_pro_max") ? 300L : 40L;
                    }
                }
            }
        } else {
            jLongValue = runtimePolicy.rootMinUptimeSeconds;
        }
        if (j < 0) {
            j = 0;
        }
        long j2 = jLongValue - (j / 1000);
        if (j2 < 0) {
            return 0L;
        }
        return j2;
    }

    public static long requiredStorageBytes$default(RomProfile romProfile, boolean z, long j, EnginePackage enginePackage, boolean z2, int i) {
        long j2;
        if ((i & 8) != 0) {
            enginePackage = null;
        }
        if ((i & 16) != 0) {
            z2 = romProfile.getLocalPreparation();
        }
        if (z || z2) {
            j2 = 0;
        } else {
            j2 = j + (enginePackage != null ? enginePackage.unpackedBytes : romProfile.totalBytes);
        }
        return j2 + romProfile.cowBudget + romProfile.reserve;
    }

    public static final boolean requiresVivoMtkSatelliteGpsConfirmation(DeviceInfo deviceInfo, RomProfile romProfile) {
        romProfile.getClass();
        deviceInfo.getClass();
        return romProfile.isVivo() && romProfile.getVivoDirection().equals("cn_to_global") && deviceInfo.getHasMtkSatelliteGpsRisk();
    }

    public static final CompletionBoot vivoCnCameraCompletionBoot(DeviceInfo deviceInfo, boolean z, boolean z2) {
        deviceInfo.getClass();
        if (!z) {
            return CompletionBoot.AwaitingReboot;
        }
        if (!UnsignedKt.listOf((Object[]) new String[]{"A", "B"}).contains(deviceInfo.slot)) {
            return CompletionBoot.NeedsSupport;
        }
        if (!deviceInfo.locked || !deviceInfo.green) {
            return CompletionBoot.NeedsSupport;
        }
        if (!z2) {
            return CompletionBoot.AwaitingReboot;
        }
        if (deviceInfo.bootCompleted) {
            return (StringsKt__StringsJVMKt.equals(deviceInfo.vivoOverseas, "yes") || StringsKt__StringsJVMKt.equals(deviceInfo.region, "GLO")) ? CompletionBoot.BootedTarget : CompletionBoot.NeedsSupport;
        }
        return CompletionBoot.StartingTarget;
    }

    public static final boolean vivoMtkMd1WarmingUp(DeviceInfo deviceInfo, long j) {
        deviceInfo.getClass();
        if (0 > j || j >= 90000) {
            return false;
        }
        String lowerCase = StringsKt.trim(deviceInfo.mtkMd1Status).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return ArraysKt.toSet(new String[]{"", "init", "bootup", "booting", "starting", "handshake", "reset", "sub_reset", "ready"}).contains(lowerCase);
    }

    public static final boolean vivoPostOtaSlotSwitchAllowed(DeviceInfo deviceInfo, String str) {
        ArrayList arrayListParts;
        if (!StringsKt.isBlank(str)) {
            String str2 = deviceInfo.region;
            String str3 = deviceInfo.version;
            if (Intrinsics.areEqual(str2, "GLO") && StringsKt.contains(str3, ".W20", true)) {
                Integer numValueOf = 0;
                ArrayList arrayListParts2 = Trace.parts(str3);
                if (arrayListParts2 == null || (arrayListParts = Trace.parts(str)) == null) {
                    numValueOf = null;
                } else {
                    int iMax = Math.max(arrayListParts2.size(), arrayListParts.size());
                    int i = 0;
                    while (i < iMax) {
                        int iCompare = Intrinsics.compare(((Number) ((i < 0 || i >= arrayListParts2.size()) ? numValueOf : arrayListParts2.get(i))).intValue(), ((Number) ((i < 0 || i >= arrayListParts.size()) ? numValueOf : arrayListParts.get(i))).intValue());
                        if (iCompare != 0) {
                            numValueOf = Integer.valueOf(iCompare);
                            break;
                        }
                        i++;
                    }
                }
                if (numValueOf != null && numValueOf.intValue() > 0) {
                    return true;
                }
            }
        }
        return false;
    }
}
