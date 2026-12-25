package com.xuannguyen.cmtoppo.core;

import androidx.tracing.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class SourceCompatibility {
    public final boolean allowManifestAlias;
    public final Set approvedKernels;
    public final JSONObject device;
    public final Set explicitFamilies;
    public final Pair family;
    public final JSONObject legacyPolicy;
    public final String manifestFingerprint;
    public final String maximum;
    public final String minimum;
    public final JSONObject policy;
    public final List products;
    public final JSONObject profile;
    public final List projects;
    public final ArrayList rules;
    public final JSONObject source;
    public final String sourceRegion;

    public SourceCompatibility(JSONObject jSONObject, boolean z) throws JSONException {
        Pair pairSourceRegionFamily;
        ArrayList arrayList;
        jSONObject.getClass();
        this.profile = jSONObject;
        this.allowManifestAlias = z;
        JSONObject jSONObject2 = jSONObject.getJSONObject("source");
        this.source = jSONObject2;
        JSONObject jSONObject3 = jSONObject.getJSONObject("device");
        this.device = jSONObject3;
        this.sourceRegion = jSONObject.optString("sourceRegion");
        JSONObject jSONObject4 = LegacyCompatibility.policies;
        String string = jSONObject.getString("id");
        string.getClass();
        JSONObject jSONObjectOptJSONObject = LegacyCompatibility.policies.optJSONObject(string);
        jSONObjectOptJSONObject = jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
        this.legacyPolicy = jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("compatibility");
        jSONObjectOptJSONObject2 = jSONObjectOptJSONObject2 == null ? jSONObjectOptJSONObject : jSONObjectOptJSONObject2;
        this.policy = jSONObjectOptJSONObject2;
        jSONObject2.getClass();
        List listStrings = strings("fingerprintProducts", jSONObject2);
        this.products = CollectionsKt.distinct(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) (listStrings.isEmpty() ? UnsignedKt.listOf(jSONObject2.getString("fingerprintProduct")) : listStrings), (Iterable) strings("products", jSONObjectOptJSONObject2)), (Iterable) strings("products", jSONObjectOptJSONObject)));
        this.explicitFamilies = CollectionsKt.toSet(strings("families", jSONObject2));
        ArrayList arrayList2 = null;
        if (ArraysKt.toSet(new String[]{"oem_update_engine", "x9u_super_sync", "vivo_region_switch", "vivo_sm31_stage2", "vivo_rf_upgrade", "vivo_preload_stage2"}).contains(jSONObject.optString("snapshotBackend"))) {
            String string2 = jSONObject.getString("sourceVersion");
            string2.getClass();
            pairSourceRegionFamily = EnginePackageKt.sourceRegionFamily(string2);
        } else {
            pairSourceRegionFamily = null;
        }
        this.family = pairSourceRegionFamily;
        jSONObject3.getClass();
        List listDistinct = CollectionsKt.distinct(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) strings("projectIds", jSONObject3), (Iterable) strings("projects", jSONObjectOptJSONObject2)), (Iterable) strings("projects", jSONObjectOptJSONObject)));
        this.projects = listDistinct;
        String strOptString = jSONObject2.optString("manifestFingerprint");
        strOptString.getClass();
        strOptString = strOptString.length() <= 0 ? null : strOptString;
        if (strOptString == null) {
            strOptString = null;
        } else if (!Intrinsics.areEqual(jSONObject.getString("id"), "v2_x9pro_glo16_500_glo17_102_keep") || !listDistinct.equals(UnsignedKt.listOf("24081")) || !StringsKt__StringsJVMKt.startsWith(strOptString, "OPPO/CPH2797/OP5E8BL1:16/", false) || !StringsKt__StringsJVMKt.endsWith(strOptString, ":user/release-keys", false)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            throw null;
        }
        this.manifestFingerprint = strOptString;
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("kernelRules");
        if (jSONArrayOptJSONArray != null) {
            IntRange intRangeUntil = UnsignedKt.until(0, jSONArrayOptJSONArray.length());
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
            Iterator it = intRangeUntil.iterator();
            while (true) {
                IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
                if (!intProgressionIterator.hasNext) {
                    break;
                } else {
                    ErrorCode$EnumUnboxingLocalUtility.m(intProgressionIterator, jSONArrayOptJSONArray, arrayList);
                }
            }
        } else {
            arrayList = null;
        }
        Collection collection = EmptyList.INSTANCE;
        Collection collection2 = arrayList == null ? collection : arrayList;
        JSONArray jSONArrayOptJSONArray2 = this.source.optJSONArray("kernelRules");
        if (jSONArrayOptJSONArray2 != null) {
            IntRange intRangeUntil2 = UnsignedKt.until(0, jSONArrayOptJSONArray2.length());
            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil2));
            Iterator it2 = intRangeUntil2.iterator();
            while (true) {
                IntProgressionIterator intProgressionIterator2 = (IntProgressionIterator) it2;
                if (!intProgressionIterator2.hasNext) {
                    break;
                } else {
                    ErrorCode$EnumUnboxingLocalUtility.m(intProgressionIterator2, jSONArrayOptJSONArray2, arrayList2);
                }
            }
        }
        this.rules = CollectionsKt.plus(collection2, (Iterable) (arrayList2 != null ? arrayList2 : collection));
        JSONObject jSONObject5 = this.source;
        jSONObject5.getClass();
        this.approvedKernels = CollectionsKt.toSet(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) strings("kernels", jSONObject5), (Iterable) strings("kernels", this.policy)), (Iterable) strings("kernels", this.legacyPolicy)));
        this.minimum = this.source.getString("versionMin");
        this.maximum = this.policy.optString("versionMax", this.source.getString("versionMax"));
    }

    public static List strings(String str, JSONObject jSONObject) {
        ArrayList arrayList;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray != null) {
            IntRange intRangeUntil = UnsignedKt.until(0, jSONArrayOptJSONArray.length());
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
            Iterator it = intRangeUntil.iterator();
            while (true) {
                IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
                if (!intProgressionIterator.hasNext) {
                    break;
                }
                arrayList.add(jSONArrayOptJSONArray.getString(intProgressionIterator.nextInt()));
            }
        } else {
            arrayList = null;
        }
        return arrayList == null ? EmptyList.INSTANCE : arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0135  */
    public final boolean acceptsKernel(String str, String str2) throws JSONException {
        boolean zM726m;
        String str3;
        ArrayList arrayList;
        str.getClass();
        str2.getClass();
        if (str.length() > 0) {
            JSONObject jSONObject = this.profile;
            String string = jSONObject.getString("id");
            string.getClass();
            if (!ArraysKt.toSet(new String[]{"v2_x9u_sim_glo17", "v2_x9u_glo600_sim_glo17", "v2_x9u_glo16_full17_keep", "v2_x9u_glo600_full17_keep"}).contains(string) || !ErrorCode$EnumUnboxingLocalUtility.m726m("6\\.12\\.58(?:-[A-Za-z0-9._+\\-]+)?", str)) {
                ArrayList arrayList2 = null;
                if (Intrinsics.areEqual(jSONObject.getString("id"), "v2_n5_glo200_glo17") && str.equals("6.6.89-android15-8-g5a0ffb447c1d-ab13771415-4k")) {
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
                    if (!Intrinsics.areEqual(arrayList, UnsignedKt.listOf((Object[]) new Integer[]{16, 0, 1, 302}))) {
                    }
                }
                if (!str.equals(jSONObject.getString("sourceKernel")) && !this.approvedKernels.contains(str)) {
                    if (Intrinsics.areEqual(this.device.getString("id"), "oppo_pad_mini")) {
                        String string2 = jSONObject.getString("sourceKernel");
                        string2.getClass();
                        int iIndexOf$default = StringsKt.indexOf$default(string2, "-g", 0, false, 6);
                        int i = iIndexOf$default + 2;
                        int iIndexOf$default2 = StringsKt.indexOf$default(string2, '-', i, 4);
                        if (Intrinsics.areEqual(this.sourceRegion, "GLO")) {
                            MatcherMatchResult matcherMatchResultFind$default2 = Regex.find$default(RomProfileKt.FIRMWARE_VERSION_REGEX, str2);
                            if (matcherMatchResultFind$default2 != null) {
                                List listSplit$default2 = StringsKt.split$default(matcherMatchResultFind$default2.getValue(), new char[]{'.'});
                                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default2));
                                Iterator it2 = listSplit$default2.iterator();
                                while (it2.hasNext()) {
                                    ErrorCode$EnumUnboxingLocalUtility.m((String) it2.next(), arrayList2);
                                }
                            }
                            if (Intrinsics.areEqual(arrayList2, UnsignedKt.listOf((Object[]) new Integer[]{16, 0, 10, 604}))) {
                                str3 = "90638cdb448f";
                            } else {
                                str3 = "3b948f5efb6c";
                            }
                        } else {
                            str3 = "3b948f5efb6c";
                        }
                        if (iIndexOf$default >= 0 && iIndexOf$default2 > iIndexOf$default) {
                            if (!str.equals(string2.substring(0, i) + str3 + string2.substring(iIndexOf$default2))) {
                            }
                        }
                    }
                    ArrayList arrayList3 = this.rules;
                    if (arrayList3 == null || !arrayList3.isEmpty()) {
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            JSONObject jSONObject2 = (JSONObject) obj;
                            jSONObject2.getClass();
                            if (versionMatches(str2, jSONObject2)) {
                                if (!strings("kernels", jSONObject2).contains(str)) {
                                    String strOptString = jSONObject2.optString("family");
                                    if (Intrinsics.areEqual(strOptString, "android16_6_12_58_4k")) {
                                        zM726m = ErrorCode$EnumUnboxingLocalUtility.m726m("6\\.12\\.58-android16-6-[A-Za-z0-9-]+-4k", str);
                                    } else {
                                        zM726m = Intrinsics.areEqual(strOptString, "android15_6_6_4k") ? ErrorCode$EnumUnboxingLocalUtility.m726m("6\\.6\\.[0-9]+-android15-8-[A-Za-z0-9-]+-4k", str) : false;
                                    }
                                    if (zM726m) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean exactBuildMatches(String str, String str2) {
        Object obj;
        Object obj2;
        if (StringsKt.isBlank(str2) || str2.equals(str)) {
            return true;
        }
        if (Intrinsics.areEqual(this.device.getString("id"), "find_x9_pro")) {
            String strOptString = this.source.optString("fingerprintBrand", "OPPO");
            List list = this.products;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(strOptString + "/" + ((String) it.next()) + "/");
            }
            int size = arrayList.size();
            int i = 0;
            do {
                obj = null;
                if (i >= size) {
                    obj2 = null;
                    break;
                }
                obj2 = arrayList.get(i);
                i++;
            } while (!StringsKt__StringsJVMKt.startsWith(str2, (String) obj2, false));
            String str3 = (String) obj2;
            if (str3 != null) {
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    if (StringsKt__StringsJVMKt.startsWith(str, (String) obj3, false)) {
                        obj = obj3;
                        break;
                    }
                }
                String str4 = (String) obj;
                if (str4 != null) {
                    return StringsKt.removePrefix(str3, str2).equals(StringsKt.removePrefix(str4, str));
                }
            }
        }
        return false;
    }

    public final boolean n5Glo302Alias(String str, String str2, String str3) {
        ArrayList arrayList;
        if (Intrinsics.areEqual(this.profile.getString("id"), "v2_n5_glo200_glo17") && Intrinsics.areEqual(this.device.getString("id"), "find_n5") && Intrinsics.areEqual(this.sourceRegion, "GLO") && Intrinsics.areEqual(str3, "24001") && this.projects.contains(str3) && Intrinsics.areEqual(str, "OPPO/CPH2671/OP5E89L1:16/AP3A.240617.008/V.R4T3.31b6e6a-10e1a77-10ec14e:user/release-keys")) {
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
            if (Intrinsics.areEqual(arrayList, UnsignedKt.listOf((Object[]) new Integer[]{16, 0, 1, 302}))) {
                return true;
            }
        }
        return false;
    }

    public final boolean n6Cn108Alias(String str, String str2) {
        ArrayList arrayList;
        Set set = ArraysKt.toSet(new String[]{"v2_n6_cn17_glo17", "v2_n6_cn17_109_glo17_101_keep"});
        JSONObject jSONObject = this.profile;
        if (set.contains(jSONObject.getString("id")) && Intrinsics.areEqual(this.device.getString("id"), "find_n6")) {
            String str3 = this.minimum;
            if (Intrinsics.areEqual(str3, "17.0.0.109") && Intrinsics.areEqual(this.maximum, str3) && Intrinsics.areEqual(jSONObject.getString("rootSha256"), "eebcfa7c5997c5c929434ef2d7eabf92a0a240f6be26bef6248360bbf904ffd3") && Intrinsics.areEqual(jSONObject.getString("sourceKernel"), "6.12.69-android16-6-g242e1a07f878-ab15865446-4k") && Intrinsics.areEqual(jSONObject.optString("exactFingerprint"), "OPPO/PLP110/OP61A9L1:17/BP2A.250605.015/B.2a873cc-443f2b-48b08c:user/release-keys") && Intrinsics.areEqual(str, "OPPO/PLP110/OP61A9L1:17/BP2A.250605.015/B.3b8c59f-157e7de-159025f:user/release-keys")) {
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
                if (Intrinsics.areEqual(arrayList, UnsignedKt.listOf((Object[]) new Integer[]{17, 0, 0, 108}))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean padMini604Alias(String str, String str2, String str3) {
        ArrayList arrayList;
        if (ArraysKt.toSet(new String[]{"v2_padmini_glo16_601_cn17_104", "v2_padmini_glo16_601_global16_601_cnodm_wipe"}).contains(this.profile.getString("id")) && Intrinsics.areEqual(this.device.getString("id"), "oppo_pad_mini") && Intrinsics.areEqual(this.sourceRegion, "GLO") && Intrinsics.areEqual(str3, "25928") && this.projects.contains(str3)) {
            String str4 = this.minimum;
            if (Intrinsics.areEqual(str4, "16.0.10.601") && Intrinsics.areEqual(this.maximum, str4) && Intrinsics.areEqual(str, "OPPO/OPD2516IN/OP657BL1:16/BP2A.250605.015/B.R5T1.47fc696-2141f32-223ae9b:user/release-keys")) {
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
                if (Intrinsics.areEqual(arrayList, UnsignedKt.listOf((Object[]) new Integer[]{16, 0, 10, 604}))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009e  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x00db  */
    /* JADX WARN: Code duplicated, block: B:46:0x00dd  */
    public final boolean productAllowed(String str, String str2) throws JSONException {
        boolean z;
        Set set;
        Regex regex = DeviceIdentityResolver.GETPROP_LINE_REGEX;
        String string = this.device.getString("id");
        string.getClass();
        String str3 = this.sourceRegion;
        str3.getClass();
        String strOptString = this.source.optString("fingerprintBrand", "OPPO");
        strOptString.getClass();
        List list = this.products;
        list.getClass();
        str.getClass();
        str2.getClass();
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (StringsKt__StringsJVMKt.startsWith(str, ErrorCode$EnumUnboxingLocalUtility.m(strOptString, "/", (String) it.next(), "/"), false)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        String strDeviceByProject = DeviceIdentityResolver.deviceByProject(str2);
        String strGlobalDeviceByFingerprint = DeviceIdentityResolver.globalDeviceByFingerprint(str);
        GeneratedDeviceIdentity generatedDeviceIdentity = (GeneratedDeviceIdentity) DeviceIdentityResolver.identities.get(string);
        if (generatedDeviceIdentity == null || !generatedDeviceIdentity.oem.equals("vivo") || z) {
            if (strGlobalDeviceByFingerprint != null && generatedDeviceIdentity != null) {
                set = generatedDeviceIdentity.manifestAliasPeers;
                if (!set.isEmpty()) {
                    if ((strDeviceByProject == null && !strDeviceByProject.equals(string)) || (!z && (!this.allowManifestAlias || !str3.equals("GLO") || !Intrinsics.areEqual(strDeviceByProject, string) || !set.contains(strGlobalDeviceByFingerprint) || strGlobalDeviceByFingerprint.equals(string)))) {
                        return false;
                    }
                }
            }
            return z;
        }
        if (!str3.equals("CN")) {
            if (str3.equals("GLO")) {
                if (strGlobalDeviceByFingerprint != null) {
                    set = generatedDeviceIdentity.manifestAliasPeers;
                    if (!set.isEmpty()) {
                        if (strDeviceByProject == null) {
                        }
                    }
                }
                return z;
            }
            if (strGlobalDeviceByFingerprint != null) {
                set = generatedDeviceIdentity.manifestAliasPeers;
                if (!set.isEmpty()) {
                    if (strDeviceByProject == null) {
                    }
                }
            }
            return z;
        }
        LinkedHashSet linkedHashSet = generatedDeviceIdentity.allowedCnFpProducts;
        if (!linkedHashSet.isEmpty()) {
            Iterator it2 = linkedHashSet.iterator();
            do {
                if (!it2.hasNext()) {
                    if (str3.equals("GLO")) {
                        if (strGlobalDeviceByFingerprint != null) {
                            set = generatedDeviceIdentity.manifestAliasPeers;
                            if (!set.isEmpty()) {
                                if (strDeviceByProject == null) {
                                }
                            }
                        }
                        return z;
                    }
                    if (strGlobalDeviceByFingerprint != null) {
                        set = generatedDeviceIdentity.manifestAliasPeers;
                        if (!set.isEmpty()) {
                            if (strDeviceByProject == null) {
                            }
                        }
                    }
                    return z;
                }
            } while (!StringsKt__StringsJVMKt.startsWith(str, ErrorCode$EnumUnboxingLocalUtility.m(strOptString, "/", (String) it2.next(), "/"), false));
        } else {
            if (str3.equals("GLO") || !Intrinsics.areEqual(strDeviceByProject, string)) {
                if (strGlobalDeviceByFingerprint != null) {
                    set = generatedDeviceIdentity.manifestAliasPeers;
                    if (!set.isEmpty()) {
                        if (strDeviceByProject == null) {
                        }
                    }
                }
                return z;
            }
            LinkedHashSet linkedHashSet2 = generatedDeviceIdentity.allowedGlobalFpProducts;
            if (linkedHashSet2.isEmpty()) {
                if (strGlobalDeviceByFingerprint != null) {
                    set = generatedDeviceIdentity.manifestAliasPeers;
                    if (!set.isEmpty()) {
                        if (strDeviceByProject == null) {
                        }
                    }
                }
                return z;
            }
            Iterator it3 = linkedHashSet2.iterator();
            do {
                if (!it3.hasNext()) {
                    if (strGlobalDeviceByFingerprint != null) {
                        set = generatedDeviceIdentity.manifestAliasPeers;
                        if (!set.isEmpty()) {
                            if (strDeviceByProject == null) {
                            }
                        }
                    }
                    return z;
                }
            } while (!StringsKt__StringsJVMKt.startsWith(str, ErrorCode$EnumUnboxingLocalUtility.m(strOptString, "/", (String) it3.next(), "/"), false));
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0208  */
    /* JADX WARN: Code duplicated, block: B:102:0x0213  */
    /* JADX WARN: Code duplicated, block: B:104:0x0219 A[EDGE_INSN: B:104:0x0219->B:111:0x0278 BREAK  A[LOOP:1: B:106:0x021f->B:155:?]] */
    /* JADX WARN: Code duplicated, block: B:105:0x021b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0225  */
    /* JADX WARN: Code duplicated, block: B:112:0x027a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0288  */
    /* JADX WARN: Code duplicated, block: B:120:0x0291  */
    /* JADX WARN: Code duplicated, block: B:123:0x0299  */
    /* JADX WARN: Code duplicated, block: B:126:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:13:0x0051  */
    /* JADX WARN: Code duplicated, block: B:142:0x010e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x0110 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x0219 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x0277 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:? A[LOOP:1: B:106:0x021f->B:155:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0085  */
    /* JADX WARN: Code duplicated, block: B:30:0x0091  */
    /* JADX WARN: Code duplicated, block: B:32:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0099  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:54:0x010e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0112  */
    /* JADX WARN: Code duplicated, block: B:58:0x011a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0189  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:87:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:98:0x01dc  */
    /* JADX WARN: Instruction removed from duplicated block: B:108:0x0225, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:98:0x01dc, please report this as an issue */
    public final boolean recognizes(String str, String str2, String str3) throws JSONException {
        boolean z;
        List listStrings;
        Iterator it;
        Pattern patternCompile;
        boolean zInRange;
        boolean z2;
        boolean z3;
        String str4;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        Set set;
        boolean z8;
        Set set2;
        Triple familyTriple;
        Object obj;
        Iterator it2;
        Triple familyTriple2;
        Object obj2;
        Number number;
        Number number2;
        ErrorCode$EnumUnboxingLocalUtility.m(str, str2, str3);
        char[] cArr = EnginePackageKt.DISPLAY_LABEL_TRIM;
        String strTrim = StringsKt.trim(str2, Arrays.copyOf(cArr, cArr.length));
        String str5 = this.maximum;
        String str6 = this.minimum;
        List list = this.projects;
        JSONObject jSONObject = this.profile;
        Pair pair = this.family;
        if (pair != null) {
            Pair pairSourceRegionFamily = EnginePackageKt.sourceRegionFamily(strTrim);
            if (pairSourceRegionFamily == null) {
                return false;
            }
            Object obj3 = pairSourceRegionFamily.second;
            String strOptString = jSONObject.optString("snapshotBackend");
            if (Intrinsics.areEqual(jSONObject.optString("oem"), "vivo")) {
                z4 = true;
            } else {
                strOptString.getClass();
                if (StringsKt__StringsJVMKt.startsWith(strOptString, "vivo_", false)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            }
            if (z4) {
                z5 = z4;
            } else {
                z5 = z4;
                if (!ArraysKt.toSet(new String[]{"vivo_region_switch", "vivo_sm31_stage2", "vivo_rf_upgrade", "vivo_preload_stage2"}).contains(strOptString)) {
                    z6 = false;
                }
                if (z5 && Intrinsics.areEqual(strOptString, "oem_update_engine") && jSONObject.optBoolean("wipeData", false)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                set = this.explicitFamilies;
                if (set.isEmpty()) {
                    if (!Intrinsics.areEqual(obj3, pair.second)) {
                        str6.getClass();
                        str5.getClass();
                        if (Trace.inRange(strTrim, str6, str5)) {
                            z8 = false;
                        }
                    }
                    z8 = true;
                } else {
                    if (!set.contains(obj3)) {
                        if (z6) {
                            str6.getClass();
                            str5.getClass();
                            if (!Trace.inRange(strTrim, str6, str5)) {
                                if (z7) {
                                    String str7 = (String) obj3;
                                    set2 = set;
                                    str7.getClass();
                                    familyTriple = TuplesKt.parseFamilyTriple(str7);
                                    if (familyTriple != null) {
                                        obj = familyTriple.second;
                                        it2 = set2.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                familyTriple2 = TuplesKt.parseFamilyTriple((String) it2.next());
                                                if (familyTriple2 == null) {
                                                    obj2 = familyTriple2.second;
                                                    if (((Number) familyTriple2.first).intValue() == ((Number) familyTriple.first).intValue()) {
                                                        number = (Number) obj;
                                                        number2 = (Number) obj2;
                                                        if (number.intValue() <= number2.intValue() || (number.intValue() == number2.intValue() && ((Number) familyTriple.third).intValue() >= ((Number) familyTriple2.third).intValue())) {
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                z8 = false;
                            }
                        } else {
                            if (z7) {
                                String str8 = (String) obj3;
                                set2 = set;
                                str8.getClass();
                                familyTriple = TuplesKt.parseFamilyTriple(str8);
                                if (familyTriple != null) {
                                    obj = familyTriple.second;
                                    it2 = set2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            familyTriple2 = TuplesKt.parseFamilyTriple((String) it2.next());
                                            if (familyTriple2 == null) {
                                                obj2 = familyTriple2.second;
                                                if (((Number) familyTriple2.first).intValue() == ((Number) familyTriple.first).intValue()) {
                                                    number = (Number) obj;
                                                    number2 = (Number) obj2;
                                                    if (number.intValue() <= number2.intValue()) {
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            z8 = false;
                        }
                    }
                    z8 = true;
                }
                if (!Intrinsics.areEqual(pairSourceRegionFamily.first, pair.first) && z8 && ((list.isEmpty() || list.contains(str3)) && productAllowed(str, str3))) {
                    return true;
                }
            }
            z6 = true;
            if (z5) {
                z7 = false;
            } else {
                z7 = false;
            }
            set = this.explicitFamilies;
            if (set.isEmpty()) {
                if (!set.contains(obj3)) {
                    if (z6) {
                        str6.getClass();
                        str5.getClass();
                        if (!Trace.inRange(strTrim, str6, str5)) {
                            if (z7) {
                                String str9 = (String) obj3;
                                set2 = set;
                                str9.getClass();
                                familyTriple = TuplesKt.parseFamilyTriple(str9);
                                if (familyTriple != null) {
                                    obj = familyTriple.second;
                                    it2 = set2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            familyTriple2 = TuplesKt.parseFamilyTriple((String) it2.next());
                                            if (familyTriple2 == null) {
                                                obj2 = familyTriple2.second;
                                                if (((Number) familyTriple2.first).intValue() == ((Number) familyTriple.first).intValue()) {
                                                    number = (Number) obj;
                                                    number2 = (Number) obj2;
                                                    if (number.intValue() <= number2.intValue()) {
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            z8 = false;
                        }
                    } else {
                        if (z7) {
                            String str10 = (String) obj3;
                            set2 = set;
                            str10.getClass();
                            familyTriple = TuplesKt.parseFamilyTriple(str10);
                            if (familyTriple != null) {
                                obj = familyTriple.second;
                                it2 = set2.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        familyTriple2 = TuplesKt.parseFamilyTriple((String) it2.next());
                                        if (familyTriple2 == null) {
                                            obj2 = familyTriple2.second;
                                            if (((Number) familyTriple2.first).intValue() == ((Number) familyTriple.first).intValue()) {
                                                number = (Number) obj;
                                                number2 = (Number) obj2;
                                                if (number.intValue() <= number2.intValue()) {
                                                }
                                            } else {
                                                continue;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        z8 = false;
                    }
                }
                z8 = true;
            } else {
                if (!Intrinsics.areEqual(obj3, pair.second)) {
                    str6.getClass();
                    str5.getClass();
                    if (Trace.inRange(strTrim, str6, str5)) {
                        z8 = false;
                    }
                }
                z8 = true;
            }
            if (!Intrinsics.areEqual(pairSourceRegionFamily.first, pair.first)) {
            }
        } else {
            boolean zAreEqual = Intrinsics.areEqual(jSONObject.optString("snapshotBackend"), "oem_update_engine");
            JSONObject jSONObject2 = this.source;
            if (!zAreEqual) {
                if (ArraysKt.toSet(new String[]{"find_n6", "oppo_pad_mini"}).contains(this.device.getString("id"))) {
                    z = this.allowManifestAlias;
                    if (z) {
                        str4 = (String) CollectionsKt.getOrNull(1, StringsKt.split$default(str, new char[]{'/'}));
                        if (str4 == null) {
                            str4 = "";
                        }
                        if (StringsKt__StringsJVMKt.startsWith(strTrim, str4.concat("_"), false)) {
                            strTrim = CollectionsKt.first(this.products) + StringsKt.removePrefix(str4, strTrim);
                        }
                    }
                    String strOptString2 = jSONObject.optString("exactFingerprint");
                    jSONObject2.getClass();
                    listStrings = strings("versionPrefixes", jSONObject2);
                    if (!jSONObject2.has("versionPrefixes")) {
                        str6.getClass();
                        str5.getClass();
                        zInRange = Trace.inRange(strTrim, str6, str5);
                    } else if (!listStrings.isEmpty()) {
                        it = listStrings.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                zInRange = false;
                                break;
                            }
                            String str11 = (String) it.next();
                            String strJoinToString$default = CollectionsKt.joinToString$default(this.products, "|", null, null, new RootLog$$ExternalSyntheticLambda0((byte) 17), 30);
                            str11.getClass();
                            String strQuote = Pattern.quote(str11);
                            strQuote.getClass();
                            patternCompile = Pattern.compile("(?:(?:" + strJoinToString$default + ")_)?" + strQuote + "(?:\\.[0-9]+[A-Za-z0-9._()-]*)?");
                            patternCompile.getClass();
                            strTrim.getClass();
                            if (patternCompile.matcher(strTrim).matches()) {
                                zInRange = true;
                                break;
                            }
                        }
                    } else {
                        zInRange = false;
                        break;
                    }
                    if (!z) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (str.equals(this.manifestFingerprint)) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    if (x10pmCn116Alias(str, strTrim, str3)) {
                        return true;
                    }
                    return true;
                }
                z = this.allowManifestAlias;
                if (z) {
                    str4 = (String) CollectionsKt.getOrNull(1, StringsKt.split$default(str, new char[]{'/'}));
                    if (str4 == null) {
                        str4 = "";
                    }
                    if (StringsKt__StringsJVMKt.startsWith(strTrim, str4.concat("_"), false)) {
                        strTrim = CollectionsKt.first(this.products) + StringsKt.removePrefix(str4, strTrim);
                    }
                }
                String strOptString3 = jSONObject.optString("exactFingerprint");
                jSONObject2.getClass();
                listStrings = strings("versionPrefixes", jSONObject2);
                if (!jSONObject2.has("versionPrefixes")) {
                    if (!listStrings.isEmpty()) {
                        it = listStrings.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                zInRange = false;
                                break;
                            }
                            String str12 = (String) it.next();
                            String strJoinToString$default2 = CollectionsKt.joinToString$default(this.products, "|", null, null, new RootLog$$ExternalSyntheticLambda0((byte) 17), 30);
                            str12.getClass();
                            String strQuote2 = Pattern.quote(str12);
                            strQuote2.getClass();
                            patternCompile = Pattern.compile("(?:(?:" + strJoinToString$default2 + ")_)?" + strQuote2 + "(?:\\.[0-9]+[A-Za-z0-9._()-]*)?");
                            patternCompile.getClass();
                            strTrim.getClass();
                            if (patternCompile.matcher(strTrim).matches()) {
                                zInRange = true;
                                break;
                            }
                        }
                    } else {
                        zInRange = false;
                        break;
                    }
                } else {
                    str6.getClass();
                    str5.getClass();
                    zInRange = Trace.inRange(strTrim, str6, str5);
                }
                if (!z) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (str.equals(this.manifestFingerprint)) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                if (x10pmCn116Alias(str, strTrim, str3)) {
                    return true;
                }
                return true;
            }
            String strOptString4 = jSONObject.optString("exactFingerprint");
            strOptString4.getClass();
            if (StringsKt.isBlank(strOptString4)) {
                if (ArraysKt.toSet(new String[]{"find_n6", "oppo_pad_mini"}).contains(this.device.getString("id"))) {
                    z = this.allowManifestAlias;
                    if (z) {
                        str4 = (String) CollectionsKt.getOrNull(1, StringsKt.split$default(str, new char[]{'/'}));
                        if (str4 == null) {
                            str4 = "";
                        }
                        if (StringsKt__StringsJVMKt.startsWith(strTrim, str4.concat("_"), false)) {
                            strTrim = CollectionsKt.first(this.products) + StringsKt.removePrefix(str4, strTrim);
                        }
                    }
                    String strOptString5 = jSONObject.optString("exactFingerprint");
                    jSONObject2.getClass();
                    listStrings = strings("versionPrefixes", jSONObject2);
                    if (!jSONObject2.has("versionPrefixes")) {
                        if (!listStrings.isEmpty()) {
                            it = listStrings.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    zInRange = false;
                                    break;
                                }
                                String str13 = (String) it.next();
                                String strJoinToString$default3 = CollectionsKt.joinToString$default(this.products, "|", null, null, new RootLog$$ExternalSyntheticLambda0((byte) 17), 30);
                                str13.getClass();
                                String strQuote3 = Pattern.quote(str13);
                                strQuote3.getClass();
                                patternCompile = Pattern.compile("(?:(?:" + strJoinToString$default3 + ")_)?" + strQuote3 + "(?:\\.[0-9]+[A-Za-z0-9._()-]*)?");
                                patternCompile.getClass();
                                strTrim.getClass();
                                if (patternCompile.matcher(strTrim).matches()) {
                                    zInRange = true;
                                    break;
                                }
                            }
                        } else {
                            zInRange = false;
                            break;
                        }
                    } else {
                        str6.getClass();
                        str5.getClass();
                        zInRange = Trace.inRange(strTrim, str6, str5);
                    }
                    if (!z) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (str.equals(this.manifestFingerprint)) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    if (x10pmCn116Alias(str, strTrim, str3)) {
                        return true;
                    }
                    return true;
                }
                z = this.allowManifestAlias;
                if (z) {
                    str4 = (String) CollectionsKt.getOrNull(1, StringsKt.split$default(str, new char[]{'/'}));
                    if (str4 == null) {
                        str4 = "";
                    }
                    if (StringsKt__StringsJVMKt.startsWith(strTrim, str4.concat("_"), false)) {
                        strTrim = CollectionsKt.first(this.products) + StringsKt.removePrefix(str4, strTrim);
                    }
                }
                String strOptString6 = jSONObject.optString("exactFingerprint");
                jSONObject2.getClass();
                listStrings = strings("versionPrefixes", jSONObject2);
                if (!jSONObject2.has("versionPrefixes")) {
                    if (!listStrings.isEmpty()) {
                        it = listStrings.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                zInRange = false;
                                break;
                            }
                            String str14 = (String) it.next();
                            String strJoinToString$default4 = CollectionsKt.joinToString$default(this.products, "|", null, null, new RootLog$$ExternalSyntheticLambda0((byte) 17), 30);
                            str14.getClass();
                            String strQuote4 = Pattern.quote(str14);
                            strQuote4.getClass();
                            patternCompile = Pattern.compile("(?:(?:" + strJoinToString$default4 + ")_)?" + strQuote4 + "(?:\\.[0-9]+[A-Za-z0-9._()-]*)?");
                            patternCompile.getClass();
                            strTrim.getClass();
                            if (patternCompile.matcher(strTrim).matches()) {
                                zInRange = true;
                                break;
                            }
                        }
                    } else {
                        zInRange = false;
                        break;
                    }
                } else {
                    str6.getClass();
                    str5.getClass();
                    zInRange = Trace.inRange(strTrim, str6, str5);
                }
                if (!z) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (str.equals(this.manifestFingerprint)) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                if (x10pmCn116Alias(str, strTrim, str3)) {
                    return true;
                }
                return true;
            }
            String strOptString7 = jSONObject2.optString("manifestFingerprint");
            strOptString7.getClass();
            if (!StringsKt.isBlank(strOptString7)) {
                if (ArraysKt.toSet(new String[]{"find_n6", "oppo_pad_mini"}).contains(this.device.getString("id"))) {
                    z = this.allowManifestAlias;
                    if (z) {
                        str4 = (String) CollectionsKt.getOrNull(1, StringsKt.split$default(str, new char[]{'/'}));
                        if (str4 == null) {
                            str4 = "";
                        }
                        if (StringsKt__StringsJVMKt.startsWith(strTrim, str4.concat("_"), false)) {
                            strTrim = CollectionsKt.first(this.products) + StringsKt.removePrefix(str4, strTrim);
                        }
                    }
                    String strOptString8 = jSONObject.optString("exactFingerprint");
                    jSONObject2.getClass();
                    listStrings = strings("versionPrefixes", jSONObject2);
                    if (!jSONObject2.has("versionPrefixes")) {
                        if (!listStrings.isEmpty()) {
                            it = listStrings.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    zInRange = false;
                                    break;
                                }
                                String str15 = (String) it.next();
                                String strJoinToString$default5 = CollectionsKt.joinToString$default(this.products, "|", null, null, new RootLog$$ExternalSyntheticLambda0((byte) 17), 30);
                                str15.getClass();
                                String strQuote5 = Pattern.quote(str15);
                                strQuote5.getClass();
                                patternCompile = Pattern.compile("(?:(?:" + strJoinToString$default5 + ")_)?" + strQuote5 + "(?:\\.[0-9]+[A-Za-z0-9._()-]*)?");
                                patternCompile.getClass();
                                strTrim.getClass();
                                if (patternCompile.matcher(strTrim).matches()) {
                                    zInRange = true;
                                    break;
                                }
                            }
                        } else {
                            zInRange = false;
                            break;
                        }
                    } else {
                        str6.getClass();
                        str5.getClass();
                        zInRange = Trace.inRange(strTrim, str6, str5);
                    }
                    if (!z) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (str.equals(this.manifestFingerprint)) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    if (x10pmCn116Alias(str, strTrim, str3)) {
                        return true;
                    }
                    return true;
                }
                z = this.allowManifestAlias;
                if (z) {
                    str4 = (String) CollectionsKt.getOrNull(1, StringsKt.split$default(str, new char[]{'/'}));
                    if (str4 == null) {
                        str4 = "";
                    }
                    if (StringsKt__StringsJVMKt.startsWith(strTrim, str4.concat("_"), false)) {
                        strTrim = CollectionsKt.first(this.products) + StringsKt.removePrefix(str4, strTrim);
                    }
                }
                String strOptString9 = jSONObject.optString("exactFingerprint");
                jSONObject2.getClass();
                listStrings = strings("versionPrefixes", jSONObject2);
                if (!jSONObject2.has("versionPrefixes")) {
                    if (!listStrings.isEmpty()) {
                        it = listStrings.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                zInRange = false;
                                break;
                            }
                            String str16 = (String) it.next();
                            String strJoinToString$default6 = CollectionsKt.joinToString$default(this.products, "|", null, null, new RootLog$$ExternalSyntheticLambda0((byte) 17), 30);
                            str16.getClass();
                            String strQuote6 = Pattern.quote(str16);
                            strQuote6.getClass();
                            patternCompile = Pattern.compile("(?:(?:" + strJoinToString$default6 + ")_)?" + strQuote6 + "(?:\\.[0-9]+[A-Za-z0-9._()-]*)?");
                            patternCompile.getClass();
                            strTrim.getClass();
                            if (patternCompile.matcher(strTrim).matches()) {
                                zInRange = true;
                                break;
                            }
                        }
                    } else {
                        zInRange = false;
                        break;
                    }
                } else {
                    str6.getClass();
                    str5.getClass();
                    zInRange = Trace.inRange(strTrim, str6, str5);
                }
                if (!z) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (str.equals(this.manifestFingerprint)) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                if (x10pmCn116Alias(str, strTrim, str3)) {
                    return true;
                }
                return true;
            }
            String string = jSONObject.getString("exactFingerprint");
            string.getClass();
            if (exactBuildMatches(str, string)) {
                if (ArraysKt.toSet(new String[]{"find_n6", "oppo_pad_mini"}).contains(this.device.getString("id")) || list.contains(str3)) {
                    z = this.allowManifestAlias;
                    if (z && DeviceIdentityResolver.hasManifestMismatch(str, str3) && productAllowed(str, str3)) {
                        str4 = (String) CollectionsKt.getOrNull(1, StringsKt.split$default(str, new char[]{'/'}));
                        if (str4 == null) {
                            str4 = "";
                        }
                        if (StringsKt__StringsJVMKt.startsWith(strTrim, str4.concat("_"), false)) {
                            strTrim = CollectionsKt.first(this.products) + StringsKt.removePrefix(str4, strTrim);
                        }
                    }
                    String strOptString10 = jSONObject.optString("exactFingerprint");
                    jSONObject2.getClass();
                    listStrings = strings("versionPrefixes", jSONObject2);
                    if (!jSONObject2.has("versionPrefixes")) {
                        if (!listStrings.isEmpty()) {
                            it = listStrings.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    zInRange = false;
                                    break;
                                }
                                String str17 = (String) it.next();
                                String strJoinToString$default7 = CollectionsKt.joinToString$default(this.products, "|", null, null, new RootLog$$ExternalSyntheticLambda0((byte) 17), 30);
                                str17.getClass();
                                String strQuote7 = Pattern.quote(str17);
                                strQuote7.getClass();
                                patternCompile = Pattern.compile("(?:(?:" + strJoinToString$default7 + ")_)?" + strQuote7 + "(?:\\.[0-9]+[A-Za-z0-9._()-]*)?");
                                patternCompile.getClass();
                                strTrim.getClass();
                                if (patternCompile.matcher(strTrim).matches()) {
                                    zInRange = true;
                                    break;
                                }
                            }
                        } else {
                            zInRange = false;
                            break;
                        }
                    } else {
                        str6.getClass();
                        str5.getClass();
                        zInRange = Trace.inRange(strTrim, str6, str5);
                    }
                    if (!z && DeviceIdentityResolver.hasManifestMismatch(str, str3) && productAllowed(str, str3)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (str.equals(this.manifestFingerprint) || !list.contains(str3)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (x10pmCn116Alias(str, strTrim, str3) || n5Glo302Alias(str, strTrim, str3) || n6Cn108Alias(str, strTrim) || padMini604Alias(str, strTrim, str3)) {
                        return true;
                    }
                    if (zInRange) {
                        if (z3) {
                            return true;
                        }
                        if (productAllowed(str, str3)) {
                            strOptString10.getClass();
                            if (exactBuildMatches(str, strOptString10) || z2) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean versionMatches(String str, JSONObject jSONObject) {
        ArrayList arrayList;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("versionPrefix");
        if (jSONArrayOptJSONArray == null) {
            if (jSONObject.optBoolean("requireVersionRange")) {
                String str2 = this.minimum;
                str2.getClass();
                String str3 = this.maximum;
                str3.getClass();
                if (!Trace.inRange(str, str2, str3)) {
                    return false;
                }
            }
            return true;
        }
        str.getClass();
        MatcherMatchResult matcherMatchResultFind$default = Regex.find$default(RomProfileKt.FIRMWARE_VERSION_REGEX, str);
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
        List listTake = arrayList != null ? CollectionsKt.take(arrayList, 3) : null;
        IntRange intRangeUntil = UnsignedKt.until(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
        Iterator it2 = intRangeUntil.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it2;
            if (!intProgressionIterator.hasNext) {
                return Intrinsics.areEqual(listTake, arrayList2);
            }
            arrayList2.add(Integer.valueOf(jSONArrayOptJSONArray.getInt(intProgressionIterator.nextInt())));
        }
    }

    public final boolean x10pmCn116Alias(String str, String str2, String str3) {
        ArrayList arrayList;
        if (Intrinsics.areEqual(this.profile.getString("id"), "v2_x10pm_cn114_glo201_keep") && Intrinsics.areEqual(str3, "26015") && this.projects.contains(str3)) {
            String str4 = this.minimum;
            if (Intrinsics.areEqual(str4, "17.0.0.114") && Intrinsics.areEqual(this.maximum, str4) && Intrinsics.areEqual(str, "OPPO/PMX110/OP659FL1:17/CP2A.260605.016/C.34208f1-dbc5d7-d921b4:user/release-keys")) {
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
                if (Intrinsics.areEqual(arrayList, UnsignedKt.listOf((Object[]) new Integer[]{17, 0, 0, 116}))) {
                    return true;
                }
            }
        }
        return false;
    }

    public /* synthetic */ SourceCompatibility(JSONObject jSONObject, boolean z, int i) {
        this(jSONObject, z);
    }
}
