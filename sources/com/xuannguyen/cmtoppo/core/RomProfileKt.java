package com.xuannguyen.cmtoppo.core;

import android.content.Context;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.tracing.Trace;
import com.xuannguyen.cmtoppo.DeviceInfo;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.invoke.VarHandle;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.ConstrainedOnceSequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class RomProfileKt {
    public static final Regex FIRMWARE_VERSION_REGEX;
    public static final char[] HEX_CHARS;
    public static final Regex IMAGE_NAME_REGEX;
    public static final Regex PROFILE_HEX64_REGEX;
    public static final Regex SHARED_ASSET_REGEX;
    public static final Set oemLegacyHiddenIds;
    public static final Map pro16KeepVersions;
    public static final Set pro17KeepIds;
    public static final LinkedHashSet proKeepIds;
    public static final Set x10KeepIds;
    public static final Set x10pmGlo201KeepIds;

    static {
        Set set = ArraysKt.toSet(new String[]{"v2_x9pro_cn17_102_glo17_102_keep", "v2_x9pro_cn17_105_glo17_102_keep", "v2_x9pro_glo17_102_full_keep"});
        pro17KeepIds = set;
        oemLegacyHiddenIds = ArraysKt.toSet(new String[]{"v2_cn16_global600", "v2_cn17_global600", "v2_glo400_cn400", "v2_glo500_cn400", "v2_glo600_cn400", "v2_x9_cn16_global600", "v2_x9_cn17_global600", "v2_x9_glo600_cn502", "v2_glo17_cn170102", "v2_cn17_global170102_cnmcf", "v2_cn16_global170102_cnmcf", "v2_glo500_global170102_cnmcf", "v2_glo600_global170102_cnmcf", "v2_glo17_display_repair", "v2_x9pro_cn17_102_glo17_102_keep", "v2_x9pro_cn17_105_glo17_102_keep", "v2_x9pro_cn16_400_glo17_102_keep", "v2_x9pro_glo16_400_glo17_102_keep", "v2_x9pro_glo16_500_glo17_102_keep", "v2_x9pro_glo16_600_glo17_102_keep", "v2_x9pro_glo17_102_full_keep", "v2_x9_cn16_502_glo17_keep", "v2_x9_cn17_101_glo17_keep", "v2_x9_glo16_600_glo17_keep", "v2_x9_glo17_100_full_keep"});
        x10KeepIds = ArraysKt.toSet(new String[]{"v2_x10_cn116_glo103_keep", "v2_x10_glo103_cn116_keep", "v2_x10_glo103_full_keep"});
        x10pmGlo201KeepIds = ArraysKt.toSet(new String[]{"v2_x10pm_cn114_glo201_keep", "v2_x10pm_cn202_glo201_keep", "v2_x10pm_glo106_glo201_keep", "v2_x10pm_glo201_full_keep"});
        Map mapMapOf = MapsKt__MapsKt.mapOf(new Pair("v2_x9pro_cn16_400_glo17_102_keep", "16.0.9.400"), new Pair("v2_x9pro_glo16_400_glo17_102_keep", "16.0.9.400"), new Pair("v2_x9pro_glo16_500_glo17_102_keep", "16.0.10.500"), new Pair("v2_x9pro_glo16_600_glo17_102_keep", "16.0.10.600"));
        pro16KeepVersions = mapMapOf;
        proKeepIds = SetsKt.plus(SetsKt.plus(set, mapMapOf.keySet()), ProfileRegistryKt.familyKeepHashes.keySet());
        HEX_CHARS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        IMAGE_NAME_REGEX = new Regex("[a-z0-9_][a-z0-9_-]*");
        PROFILE_HEX64_REGEX = new Regex("[a-f0-9]{64}");
        SHARED_ASSET_REGEX = new Regex("core/shared/[a-z0-9_]+\\.img");
        FIRMWARE_VERSION_REGEX = new Regex("(?<![0-9.])[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,4}(?![0-9]|\\.[0-9])");
    }

    public static final RomProfile defaultProfile(List list, DeviceInfo deviceInfo) {
        Object obj;
        Object next;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        UeCatalog.LiteRuntime liteRuntime;
        ProfileRegistration registration;
        Object next2;
        list.getClass();
        deviceInfo.getClass();
        String str = deviceInfo.kernel;
        String str2 = deviceInfo.version;
        String str3 = deviceInfo.fingerprint;
        String str4 = deviceInfo.projectId;
        int i = 0;
        ArrayList arrayListSelectableProfiles$1 = selectableProfiles$1(list, false);
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            RomProfile romProfile = (RomProfile) next;
            RuntimePackage runtimePackage = romProfile.runtime;
            if (runtimePackage != null && runtimePackage.engine < 3 && romProfile.matches(str3, str, str2, str4)) {
                break;
            }
        }
        RomProfile romProfile2 = (RomProfile) next;
        if (romProfile2 != null) {
            return romProfile2;
        }
        if (arrayListSelectableProfiles$1.isEmpty()) {
            str4.getClass();
            String strDeviceByProject = DeviceIdentityResolver.deviceByProject(str4);
            if (strDeviceByProject == null) {
                str3.getClass();
                strDeviceByProject = DeviceIdentityResolver.globalDeviceByFingerprint(str3);
            }
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                RomProfile romProfile3 = (RomProfile) next2;
                if (romProfile3.getModern() && !Intrinsics.areEqual(romProfile3.deviceId, strDeviceByProject) && !romProfile3.recognizes(str3, str2, str4)) {
                    break;
                }
            }
            RomProfile romProfile4 = (RomProfile) next2;
            if (romProfile4 != null) {
                return romProfile4;
            }
            ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m("No selectable profile");
            return null;
        }
        int size = arrayListSelectableProfiles$1.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj2 = null;
                break;
            }
            obj2 = arrayListSelectableProfiles$1.get(i2);
            i2++;
            RomProfile romProfile5 = (RomProfile) obj2;
            if (romProfile5.getFamilyKeep() || romProfile5.getPro16Keep()) {
                if (romProfile5.matches(str3, str, str2, str4)) {
                    break;
                }
            }
        }
        RomProfile romProfile6 = (RomProfile) obj2;
        if (romProfile6 == null) {
            int size2 = arrayListSelectableProfiles$1.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    obj3 = null;
                    break;
                }
                obj3 = arrayListSelectableProfiles$1.get(i3);
                i3++;
                RomProfile romProfile7 = (RomProfile) obj3;
                RuntimePackage runtimePackage2 = romProfile7.runtime;
                if ((runtimePackage2 != null && runtimePackage2.preferred) || (((liteRuntime = romProfile7.ueLite) != null && liteRuntime.preferred) || ((registration = romProfile7.getRegistration()) != null && registration.preferred))) {
                    if (romProfile7.matches(str3, str, str2, str4)) {
                        break;
                    }
                }
            }
            romProfile6 = (RomProfile) obj3;
            if (romProfile6 == null) {
                int size3 = arrayListSelectableProfiles$1.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        obj4 = null;
                        break;
                    }
                    obj4 = arrayListSelectableProfiles$1.get(i4);
                    i4++;
                    RomProfile romProfile8 = (RomProfile) obj4;
                    if (romProfile8.getModern() && romProfile8.matches(str3, str, str2, str4)) {
                        break;
                    }
                }
                romProfile6 = (RomProfile) obj4;
                if (romProfile6 == null) {
                    int size4 = arrayListSelectableProfiles$1.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 >= size4) {
                            obj5 = null;
                            break;
                        }
                        obj5 = arrayListSelectableProfiles$1.get(i5);
                        i5++;
                        RomProfile romProfile9 = (RomProfile) obj5;
                        if (romProfile9.getModern() && (romProfile9.recognizes(str3, str2, str4) || romProfile9.acceptsArchive(str3, str2, str4))) {
                            break;
                        }
                    }
                    RomProfile romProfile10 = (RomProfile) obj5;
                    if (romProfile10 == null) {
                        int size5 = arrayListSelectableProfiles$1.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size5) {
                                obj6 = null;
                                break;
                            }
                            obj6 = arrayListSelectableProfiles$1.get(i6);
                            i6++;
                            RomProfile romProfile11 = (RomProfile) obj6;
                            if (romProfile11.getModern()) {
                                String str5 = romProfile11.deviceId;
                                str4.getClass();
                                if (Intrinsics.areEqual(str5, DeviceIdentityResolver.deviceByProject(str4))) {
                                    String sourceRegion = romProfile11.getSourceRegion();
                                    str3.getClass();
                                    if (sourceRegion.equals(DeviceIdentityResolver.globalDeviceByFingerprint(str3) != null ? "GLO" : deviceInfo.region) && Intrinsics.areEqual(Trace.parts(str2), Trace.parts(romProfile11.sourceVersion))) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        romProfile10 = (RomProfile) obj6;
                        if (romProfile10 == null) {
                            int size6 = arrayListSelectableProfiles$1.size();
                            while (i < size6) {
                                Object obj7 = arrayListSelectableProfiles$1.get(i);
                                i++;
                                RomProfile romProfile12 = (RomProfile) obj7;
                                if (romProfile12.getModern()) {
                                    String str6 = romProfile12.deviceId;
                                    str4.getClass();
                                    if (Intrinsics.areEqual(str6, DeviceIdentityResolver.deviceByProject(str4))) {
                                        obj = obj7;
                                        break;
                                    }
                                }
                            }
                            RomProfile romProfile13 = (RomProfile) obj;
                            return romProfile13 == null ? (RomProfile) CollectionsKt.first((List) arrayListSelectableProfiles$1) : romProfile13;
                        }
                    }
                    return romProfile10;
                }
            }
        }
        return romProfile6;
    }

    public static final String inferOplusFingerprintMarket(String str) {
        str.getClass();
        String str2 = (String) CollectionsKt.getOrNull(1, StringsKt.split$default(str, new char[]{'/'}));
        if (str2 == null) {
            str2 = "";
        }
        String upperCase = str2.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        if (StringsKt__StringsJVMKt.endsWith(upperCase, "EEA", false)) {
            return "EU";
        }
        return StringsKt__StringsJVMKt.endsWith(upperCase, "IN", false) ? "IN" : "";
    }

    public static final List loadProfiles(Context context) throws IOException {
        Object objCreateFailure;
        context.getClass();
        try {
            InputStream inputStreamOpen = context.getAssets().open("catalog-release.json");
            inputStreamOpen.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
            try {
                String text = UnsignedKt.readText(bufferedReader);
                bufferedReader.close();
                JSONObject jSONObject = new JSONObject(text);
                JSONObject jSONObject2 = jSONObject.getJSONObject("profiles");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("assets");
                ListBuilder listBuilderCreateListBuilder = UnsignedKt.createListBuilder();
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("core/profile.json")) {
                    listBuilderCreateListBuilder.add("core");
                }
                Iterator<String> itKeys = jSONObject2.keys();
                itKeys.getClass();
                Iterator it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys)).iterator();
                while (it.hasNext()) {
                    listBuilderCreateListBuilder.add("core/" + ((String) it.next()));
                }
                objCreateFailure = UnsignedKt.build(listBuilderCreateListBuilder);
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
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = null;
        }
        Iterable<String> iterablePlus = (List) objCreateFailure;
        int i = 0;
        if (iterablePlus == null) {
            String[] list = context.getAssets().list("core");
            if (list == null) {
                list = new String[0];
            }
            Collection collectionListOf = ArraysKt.indexOf(list, "profile.json") >= 0 ? UnsignedKt.listOf("core") : EmptyList.INSTANCE;
            ArrayList arrayList = new ArrayList(list.length);
            for (String str : list) {
                arrayList.add("core/" + str);
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                String str2 = (String) obj;
                if (!StringsKt__StringsJVMKt.startsWith(str2, "core/sim_sms_legacy_", false) && !StringsKt__StringsJVMKt.startsWith(str2, "core/session_legacy_", false)) {
                    String[] list2 = context.getAssets().list(str2);
                    if (list2 == null) {
                        list2 = new String[0];
                    }
                    if (ArraysKt.indexOf(list2, "profile.json") >= 0) {
                        arrayList2.add(obj);
                    }
                }
            }
            iterablePlus = CollectionsKt.plus(collectionListOf, (Iterable) arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterablePlus));
        for (String str3 : iterablePlus) {
            InputStream inputStreamOpen2 = context.getAssets().open(str3 + "/profile.json");
            try {
                inputStreamOpen2.getClass();
                byte[] bytes = UnsignedKt.readBytes(inputStreamOpen2);
                inputStreamOpen2.close();
                RomProfile romProfile = new RomProfile(bytes, null, null, null, null, 30);
                if (!Intrinsics.areEqual(romProfile.assetDirectory, str3)) {
                    Util$$ExternalSyntheticLambda2.m("Profile sai thư mục asset");
                    return null;
                }
                arrayList3.add(romProfile);
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    ResultKt.closeFinally(inputStreamOpen2, th4);
                    throw th5;
                }
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            ProfileRegistration registration = ((RomProfile) obj2).getRegistration();
            if (Intrinsics.areEqual(registration != null ? registration.channel : null, "public")) {
                arrayList4.add(obj2);
            }
        }
        byte b = 7;
        RuntimeStore$profiles$$inlined$sortedBy$1 runtimeStore$profiles$$inlined$sortedBy$1 = new RuntimeStore$profiles$$inlined$sortedBy$1(b);
        RomProfile$special$$inlined$thenBy$1 romProfile$special$$inlined$thenBy$1 = new RomProfile$special$$inlined$thenBy$1((byte) 6);
        romProfile$special$$inlined$thenBy$1.$this_thenBy = runtimeStore$profiles$$inlined$sortedBy$1;
        VarHandle.storeStoreFence();
        RomProfile$special$$inlined$thenBy$1 romProfile$special$$inlined$thenBy$2 = new RomProfile$special$$inlined$thenBy$1(b);
        romProfile$special$$inlined$thenBy$2.$this_thenBy = romProfile$special$$inlined$thenBy$1;
        VarHandle.storeStoreFence();
        RomProfile$special$$inlined$thenBy$1 romProfile$special$$inlined$thenBy$3 = new RomProfile$special$$inlined$thenBy$1((byte) 8);
        romProfile$special$$inlined$thenBy$3.$this_thenBy = romProfile$special$$inlined$thenBy$2;
        VarHandle.storeStoreFence();
        return CollectionsKt.sortedWith(arrayList4, romProfile$special$$inlined$thenBy$3);
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x0091 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x014b  */
    public static final ArrayList selectableProfiles$1(List list, boolean z) {
        String str;
        ProfileRegistration registration;
        String str2;
        ArrayList arrayList;
        list.getClass();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            RomProfile romProfile = (RomProfile) obj;
            if (romProfile.getOemEngine() || romProfile.getSuperSync()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            RomProfile romProfile2 = (RomProfile) obj2;
            if (!ArraysKt.toSet(new String[]{"v2_glo16_sim2", "v2_glo600_sim2"}).contains(romProfile2.id) && (!oemLegacyHiddenIds.contains(romProfile2.id) || romProfile2.getOemEngine())) {
                if (!Intrinsics.areEqual(romProfile2.deviceId, "find_x8") || !romProfile2.getKeepLab() || romProfile2.getPublicOem()) {
                    if (romProfile2.getOemReady()) {
                        arrayList3.add(obj2);
                    }
                }
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                break;
            }
            Object obj3 = arrayList3.get(i2);
            i2++;
            RomProfile romProfile3 = (RomProfile) obj3;
            boolean publicOem = romProfile3.getPublicOem();
            RuntimePackage runtimePackage = romProfile3.runtime;
            if (!publicOem && !romProfile3.getSuperSync()) {
                if (!romProfile3.getN6Lab()) {
                    boolean z2 = true;
                    if (Intrinsics.areEqual(romProfile3.deviceId, "find_x10_pro_max") && romProfile3.getTargetRegion().equals("GLO")) {
                        String str3 = romProfile3.targetVersion;
                        str3.getClass();
                        MatcherMatchResult matcherMatchResultFind$default = Regex.find$default(FIRMWARE_VERSION_REGEX, str3);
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
                        if (!Intrinsics.areEqual(arrayList != null ? CollectionsKt.take(arrayList, 3) : null, UnsignedKt.listOf((Object[]) new Integer[]{17, 0, 0}))) {
                        }
                    }
                    if (!romProfile3.getPublicKeep() || romProfile3.getRuntimeChannel().length() != 0) {
                        str2 = romProfile3.keepDataEngine;
                        str2.getClass();
                        if (str2.length() == 0 || romProfile3.preparesArt || (!z && (romProfile3.getCapacityGuard() || romProfile3.getSimUpgrade() || romProfile3.getSimLockUpgrade()))) {
                        }
                    } else if (runtimePackage != null) {
                        String str4 = runtimePackage.channel;
                        str4.getClass();
                        if (str4.length() == 0) {
                            boolean z3 = runtimePackage.approvalOnly;
                            if (!romProfile3.getOemEngine() && !romProfile3.getApprovalOnlyKeep()) {
                                z2 = false;
                            }
                            if (z3 != z2) {
                                str2 = romProfile3.keepDataEngine;
                                str2.getClass();
                                if (str2.length() == 0) {
                                }
                            }
                        } else {
                            str2 = romProfile3.keepDataEngine;
                            str2.getClass();
                            if (str2.length() == 0) {
                            }
                        }
                    }
                }
            }
            arrayList4.add(obj3);
        }
        if (z) {
            return arrayList4;
        }
        ArrayList arrayList5 = new ArrayList();
        int size3 = arrayList4.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj4 = arrayList4.get(i3);
            i3++;
            RomProfile romProfile4 = (RomProfile) obj4;
            if (!arrayList4.isEmpty()) {
                int size4 = arrayList4.size();
                int i4 = 0;
                do {
                    if (i4 < size4) {
                        Object obj5 = arrayList4.get(i4);
                        i4++;
                        str = ((RomProfile) obj5).id;
                        registration = romProfile4.getRegistration();
                    }
                } while (!Intrinsics.areEqual(str, registration != null ? registration.hiddenBy : null));
            }
            arrayList5.add(obj4);
        }
        return arrayList5;
    }

    public static ArrayList selectableProfiles$default(List list) {
        list.getClass();
        return selectableProfiles$1(list, false);
    }

    public static final String sha256(InputStream inputStream) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bArr = new byte[65536];
            while (true) {
                int i = inputStream.read(bArr);
                if (i < 0) {
                    byte[] bArrDigest = messageDigest.digest();
                    bArrDigest.getClass();
                    String hexString = toHexString(bArrDigest);
                    inputStream.close();
                    return hexString;
                }
                messageDigest.update(bArr, 0, i);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ResultKt.closeFinally(inputStream, th);
                throw th2;
            }
        }
    }

    public static final String toHexString(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            byte b = bArr[i];
            int i2 = i * 2;
            char[] cArr2 = HEX_CHARS;
            cArr[i2] = cArr2[(b & 255) >>> 4];
            cArr[i2 + 1] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public static final String sha256(byte[] bArr) {
        bArr.getClass();
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
        bArrDigest.getClass();
        return toHexString(bArrDigest);
    }
}
