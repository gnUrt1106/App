package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.tracing.Trace;
import com.xuannguyen.cmtoppo.UiTextKt$$ExternalSyntheticLambda0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.MapBuilder;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class DeviceIdentityResolver {
    public static final Regex DISPLAY_LABEL_REGEX;
    public static final Regex GETPROP_LINE_REGEX = new Regex("^\\[(.+?)]: \\[(.*)]$");
    public static final Regex NV_BIN_REGEX;
    public static final Regex NV_HEX_REGEX;
    public static final Regex VIVO_CN_VERSION_REGEX;
    public static final Regex VIVO_GLO_VERSION_REGEX;
    public static final Regex VIVO_OEM_MARKET_TAIL_REGEX;
    public static final LinkedHashSet allVivoSatelliteModels;
    public static final Map identities;
    public static final MapBuilder identityByProjectAlias;
    public static final MapBuilder labelByProjectAlias;
    public static final LinkedHashSet mtkVivoSatelliteModels;
    public static final Regex oplusFingerprintRegex;
    public static final MapBuilder primaryGlobalOwnerByBrandProduct;
    public static final LinkedHashSet qcomVivoSatelliteModels;
    public static final MapBuilder vivoCnHwOwner;
    public static final ArrayList vivoCnOemRegexes;
    public static final MapBuilder vivoCnSysProductOwner;
    public static final MapBuilder vivoGloHwOwner;
    public static final Regex vivoGloOemRegex;
    public static final MapBuilder vivoGloSysProductOwner;
    public static final MapBuilder vivoOwnerByCnModel;
    public static final MapBuilder vivoOwnerByGlobalModel;

    static {
        Pattern.compile("\\d+\\.\\d+\\.\\d+\\.\\d+").getClass();
        DISPLAY_LABEL_REGEX = new Regex("([A-Z][A-Z0-9]+)_(\\d+)\\.\\d+\\.\\d+\\.\\d+\\([A-Za-z0-9]+\\)");
        NV_BIN_REGEX = new Regex("[01]{8}");
        NV_HEX_REGEX = new Regex("[0-9A-F]{1,2}");
        VIVO_OEM_MARKET_TAIL_REGEX = new Regex("^([A-Z0-9]+)_NULL_NULL$");
        VIVO_CN_VERSION_REGEX = new Regex("^PD[A-Z0-9]+_[A-Z]_\\d+\\.\\d+\\.\\d+\\.\\d+\\.W10(?:\\.[A-Za-z0-9]+)?$");
        VIVO_GLO_VERSION_REGEX = new Regex("^PD[A-Z0-9]+_EX_[A-Z]_\\d+\\.\\d+\\.\\d+\\.\\d+\\.W\\d{2}(?:\\.[A-Za-z0-9_]+)*$");
        Map map = GeneratedOemPolicy.DEVICE_IDENTITIES;
        identities = map;
        Collection collectionValues = map.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((GeneratedDeviceIdentity) obj).oem.equals("oplus")) {
                arrayList.add(obj);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            linkedHashSet.add(((GeneratedDeviceIdentity) obj2).brand);
        }
        oplusFingerprintRegex = new Regex(ObjectListKt$$ExternalSyntheticOutline0.m("(?:", CollectionsKt.joinToString$default(linkedHashSet, "|", null, null, new UiTextKt$$ExternalSyntheticLambda0((byte) 24), 30), ")/([^/]+)/[^:]+:(\\d+)/.*"));
        MapBuilder mapBuilder = new MapBuilder();
        for (GeneratedDeviceIdentity generatedDeviceIdentity : identities.values()) {
            Iterator it = generatedDeviceIdentity.projectLookupAliases.iterator();
            while (it.hasNext()) {
                mapBuilder.put((String) it.next(), generatedDeviceIdentity);
            }
        }
        identityByProjectAlias = mapBuilder.build();
        MapBuilder mapBuilder2 = new MapBuilder();
        for (GeneratedDeviceIdentity generatedDeviceIdentity2 : identities.values()) {
            for (String str : generatedDeviceIdentity2.projectLookupAliases) {
                String str2 = (String) generatedDeviceIdentity2.projectLabels.get(str);
                if (str2 == null) {
                    str2 = generatedDeviceIdentity2.label;
                }
                mapBuilder2.put(str, str2);
            }
        }
        labelByProjectAlias = mapBuilder2.build();
        MapBuilder mapBuilder3 = new MapBuilder();
        for (GeneratedDeviceIdentity generatedDeviceIdentity3 : identities.values()) {
            Iterator it2 = generatedDeviceIdentity3.primaryGlobalFpProducts.iterator();
            while (it2.hasNext()) {
                mapBuilder3.put(generatedDeviceIdentity3.brand + "/" + ((String) it2.next()), generatedDeviceIdentity3);
            }
        }
        primaryGlobalOwnerByBrandProduct = mapBuilder3.build();
        MapBuilder mapBuilder4 = new MapBuilder();
        for (GeneratedDeviceIdentity generatedDeviceIdentity4 : identities.values()) {
            if (generatedDeviceIdentity4.oem.equals("vivo")) {
                Iterator it3 = generatedDeviceIdentity4.cnHwVersionAliases.iterator();
                while (it3.hasNext()) {
                    mapBuilder4.put((String) it3.next(), generatedDeviceIdentity4);
                }
            }
        }
        vivoCnHwOwner = mapBuilder4.build();
        MapBuilder mapBuilder5 = new MapBuilder();
        for (GeneratedDeviceIdentity generatedDeviceIdentity5 : identities.values()) {
            if (generatedDeviceIdentity5.oem.equals("vivo")) {
                Iterator it4 = generatedDeviceIdentity5.globalHwVersionAliases.iterator();
                while (it4.hasNext()) {
                    mapBuilder5.put((String) it4.next(), generatedDeviceIdentity5);
                }
            }
        }
        vivoGloHwOwner = mapBuilder5.build();
        MapBuilder mapBuilder6 = new MapBuilder();
        for (GeneratedDeviceIdentity generatedDeviceIdentity6 : identities.values()) {
            if (generatedDeviceIdentity6.oem.equals("vivo")) {
                Iterator it5 = generatedDeviceIdentity6.cnSystemProductModels.iterator();
                while (it5.hasNext()) {
                    mapBuilder6.put((String) it5.next(), generatedDeviceIdentity6);
                }
            }
        }
        vivoCnSysProductOwner = mapBuilder6.build();
        MapBuilder mapBuilder7 = new MapBuilder();
        for (GeneratedDeviceIdentity generatedDeviceIdentity7 : identities.values()) {
            if (generatedDeviceIdentity7.oem.equals("vivo")) {
                Iterator it6 = generatedDeviceIdentity7.globalSystemProductModels.iterator();
                while (it6.hasNext()) {
                    mapBuilder7.put((String) it6.next(), generatedDeviceIdentity7);
                }
            }
        }
        vivoGloSysProductOwner = mapBuilder7.build();
        MapBuilder mapBuilder8 = new MapBuilder();
        for (GeneratedDeviceIdentity generatedDeviceIdentity8 : identities.values()) {
            if (generatedDeviceIdentity8.oem.equals("vivo")) {
                Iterator it7 = generatedDeviceIdentity8.cnModelCodes.iterator();
                while (it7.hasNext()) {
                    mapBuilder8.put((String) it7.next(), generatedDeviceIdentity8);
                }
            }
        }
        vivoOwnerByCnModel = mapBuilder8.build();
        MapBuilder mapBuilder9 = new MapBuilder();
        for (GeneratedDeviceIdentity generatedDeviceIdentity9 : identities.values()) {
            if (generatedDeviceIdentity9.oem.equals("vivo")) {
                Iterator it8 = generatedDeviceIdentity9.globalModelCodes.iterator();
                while (it8.hasNext()) {
                    mapBuilder9.put((String) it8.next(), generatedDeviceIdentity9);
                }
            }
        }
        vivoOwnerByGlobalModel = mapBuilder9.build();
        Collection collectionValues2 = identities.values();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : collectionValues2) {
            if (((GeneratedDeviceIdentity) obj3).oem.equals("vivo")) {
                arrayList2.add(obj3);
            }
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList2.get(i3);
            i3++;
            CollectionsKt__MutableCollectionsKt.addAll(((GeneratedDeviceIdentity) obj4).satelliteModelCodes, linkedHashSet2);
        }
        allVivoSatelliteModels = linkedHashSet2;
        Collection collectionValues3 = identities.values();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj5 : collectionValues3) {
            GeneratedDeviceIdentity generatedDeviceIdentity10 = (GeneratedDeviceIdentity) obj5;
            if (generatedDeviceIdentity10.oem.equals("vivo") && generatedDeviceIdentity10.socFamily.equals("mtk")) {
                arrayList3.add(obj5);
            }
        }
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        int size3 = arrayList3.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj6 = arrayList3.get(i4);
            i4++;
            CollectionsKt__MutableCollectionsKt.addAll(((GeneratedDeviceIdentity) obj6).satelliteModelCodes, linkedHashSet3);
        }
        mtkVivoSatelliteModels = linkedHashSet3;
        Collection collectionValues4 = identities.values();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj7 : collectionValues4) {
            GeneratedDeviceIdentity generatedDeviceIdentity11 = (GeneratedDeviceIdentity) obj7;
            if (generatedDeviceIdentity11.oem.equals("vivo") && generatedDeviceIdentity11.socFamily.equals("qcom")) {
                arrayList4.add(obj7);
            }
        }
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        int size4 = arrayList4.size();
        while (i < size4) {
            Object obj8 = arrayList4.get(i);
            i++;
            CollectionsKt__MutableCollectionsKt.addAll(((GeneratedDeviceIdentity) obj8).satelliteModelCodes, linkedHashSet4);
        }
        qcomVivoSatelliteModels = linkedHashSet4;
        Collection collectionValues5 = GeneratedOemPolicy.VIVO_MODEL_POLICIES.values();
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues5));
        Iterator it9 = collectionValues5.iterator();
        while (it9.hasNext()) {
            arrayList5.add(new Regex(((GeneratedVivoModelPolicy) it9.next()).cnOemPrefixPattern));
        }
        vivoCnOemRegexes = arrayList5;
        Collection collectionValues6 = GeneratedOemPolicy.VIVO_MODEL_POLICIES.values();
        ArrayList arrayList6 = new ArrayList();
        Iterator it10 = collectionValues6.iterator();
        while (it10.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(((GeneratedVivoModelPolicy) it10.next()).productPrefixes, arrayList6);
        }
        vivoGloOemRegex = new Regex(ObjectListKt$$ExternalSyntheticOutline0.m("^(?:", CollectionsKt.joinToString$default(CollectionsKt.distinct(arrayList6), "|", null, null, new UiTextKt$$ExternalSyntheticLambda0((byte) 25), 30), ")[A-Z]*_EX_.*"));
    }

    public static Set cnModelCodesFor(String str) {
        str.getClass();
        GeneratedDeviceIdentity generatedDeviceIdentity = (GeneratedDeviceIdentity) identities.get(str);
        Set set = generatedDeviceIdentity != null ? generatedDeviceIdentity.cnModelCodes : null;
        return set == null ? EmptySet.INSTANCE : set;
    }

    public static final String detectFirmwareMarket$first(Map map, String... strArr) {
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

    public static String deviceByProject(String str) {
        str.getClass();
        GeneratedDeviceIdentity generatedDeviceIdentity = (GeneratedDeviceIdentity) identityByProjectAlias.get(StringsKt.trim(str).toString());
        if (generatedDeviceIdentity != null) {
            return generatedDeviceIdentity.deviceId;
        }
        return null;
    }

    public static String globalDeviceByFingerprint(String str) {
        str.getClass();
        List listSplit$default = StringsKt.split$default(str, new char[]{'/'});
        if (listSplit$default.size() < 3 || StringsKt.isBlank((CharSequence) listSplit$default.get(0)) || StringsKt.isBlank((CharSequence) listSplit$default.get(1))) {
            return null;
        }
        GeneratedDeviceIdentity generatedDeviceIdentity = (GeneratedDeviceIdentity) primaryGlobalOwnerByBrandProduct.get(listSplit$default.get(0) + "/" + listSplit$default.get(1));
        if (generatedDeviceIdentity != null) {
            return generatedDeviceIdentity.deviceId;
        }
        return null;
    }

    public static Set globalModelCodesFor(String str) {
        str.getClass();
        GeneratedDeviceIdentity generatedDeviceIdentity = (GeneratedDeviceIdentity) identities.get(str);
        Set set = generatedDeviceIdentity != null ? generatedDeviceIdentity.globalModelCodes : null;
        return set == null ? EmptySet.INSTANCE : set;
    }

    public static boolean hasManifestMismatch(String str, String str2) {
        String strGlobalDeviceByFingerprint;
        str.getClass();
        str2.getClass();
        GeneratedDeviceIdentity generatedDeviceIdentity = (GeneratedDeviceIdentity) identityByProjectAlias.get(StringsKt.trim(str2).toString());
        if (generatedDeviceIdentity == null || (strGlobalDeviceByFingerprint = globalDeviceByFingerprint(str)) == null || generatedDeviceIdentity.deviceId.equals(strGlobalDeviceByFingerprint)) {
            return false;
        }
        String str3 = (String) CollectionsKt.getOrNull(1, StringsKt.split$default(str, new char[]{'/'}));
        if (str3 == null) {
            str3 = "";
        }
        return !generatedDeviceIdentity.sharedGlobalBaseFpProducts.contains(str3);
    }

    public static boolean hasVivoSatellite(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        if (!z) {
            return false;
        }
        if (StringsKt.isBlank(str2) || str2.equals("0")) {
            return allVivoSatelliteModels.contains(normalizeModelCode(str));
        }
        return true;
    }

    public static boolean isVivoCnOemName(String str) {
        ArrayList arrayList;
        String string = StringsKt.trim(str).toString();
        if (string.length() > 0 && ((arrayList = vivoCnOemRegexes) == null || !arrayList.isEmpty())) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((Regex) obj).containsMatchIn(string)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isVivoProps(Map map) {
        String str;
        String str2;
        String str3 = (String) map.get("ro.vivo.hardware.version");
        return (str3 != null && (StringsKt.isBlank(str3) ^ true)) || ((str = (String) map.get("ro.vivo.os.version")) != null && (StringsKt.isBlank(str) ^ true)) || (((str2 = (String) map.get("ro.vivo.product.version")) != null && (StringsKt.isBlank(str2) ^ true)) || StringsKt__StringsJVMKt.equals((String) map.get("ro.product.brand"), "vivo") || StringsKt__StringsJVMKt.equals((String) map.get("ro.product.manufacturer"), "vivo"));
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00d6  */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00da, code lost:
    
        if (r10.equals("CN") == false) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean matchesKernelRootProduct(java.lang.String r7, java.lang.String r8, java.util.Collection r9, java.lang.String r10, java.lang.String r11, java.lang.String r12) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.DeviceIdentityResolver.matchesKernelRootProduct(java.lang.String, java.lang.String, java.util.Collection, java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    public static boolean needsCnBaselineUpdate(String str, String str2, String str3, String str4, String str5, String str6) {
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        GeneratedCnBaselineGate generatedCnBaselineGate = (GeneratedCnBaselineGate) GeneratedOemPolicy.CN_BASELINE_GATES.get(str);
        if (generatedCnBaselineGate != null) {
            String str7 = generatedCnBaselineGate.requiredKernel;
            String str8 = generatedCnBaselineGate.requiredVersionMax;
            String str9 = generatedCnBaselineGate.requiredVersionMin;
            String str10 = generatedCnBaselineGate.outdatedVersionMax;
            String str11 = generatedCnBaselineGate.outdatedVersionMin;
            if (str2.equals(generatedCnBaselineGate.projectId) && StringsKt__StringsJVMKt.startsWith(str3, generatedCnBaselineGate.fingerprintPrefix, false) && str4.equals("CN")) {
                if (str11.length() > 0 && str10.length() > 0) {
                    return Trace.inRange(str5, str11, str10);
                }
                boolean z = str9.length() > 0 && str8.length() > 0 && !Trace.inRange(str5, str9, str8);
                boolean z2 = str7.length() > 0 && !str6.equals(str7);
                if (z || z2) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String normalizeModelCode(String str) {
        String upperCase = ErrorCode$EnumUnboxingLocalUtility.m(str, str).toUpperCase(Locale.ROOT);
        upperCase.getClass();
        return StringsKt.removeSuffix(upperCase, "_RU");
    }

    public static final String resolveFromProps$first$55(Map map, String... strArr) {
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

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static String resolveVivoProjectInternal(String str, String str2, String str3, String str4, String str5, boolean z) {
        Object next;
        GeneratedDeviceIdentity generatedDeviceIdentity;
        String string = StringsKt.trim(str).toString();
        String string2 = StringsKt.trim(str2).toString();
        String strNormalizeModelCode = normalizeModelCode(str3);
        String string3 = StringsKt.trim(str4).toString();
        String string4 = StringsKt.trim(str5).toString();
        int length = string.length();
        MapBuilder mapBuilder = vivoOwnerByGlobalModel;
        Object obj = null;
        if (length > 0) {
            GeneratedDeviceIdentity generatedDeviceIdentity2 = (GeneratedDeviceIdentity) vivoCnHwOwner.get(string);
            if (generatedDeviceIdentity2 != null) {
                String str6 = generatedDeviceIdentity2.primaryCnProjectId;
                for (Object obj2 : generatedDeviceIdentity2.cnSharedBaseOverrides) {
                    if (resolveVivoProjectInternal$matchesSharedOverride(strNormalizeModelCode, string3, string4, (GeneratedVivoSharedBaseRule) obj2, true)) {
                        obj = obj2;
                        break;
                    }
                }
                GeneratedVivoSharedBaseRule generatedVivoSharedBaseRule = (GeneratedVivoSharedBaseRule) obj;
                if (generatedVivoSharedBaseRule != null) {
                    return generatedVivoSharedBaseRule.peerProjectId;
                }
                if (resolveVivoProjectInternal$modelAllowedForCn(z, strNormalizeModelCode, generatedDeviceIdentity2, string.equals(str6))) {
                    return str6;
                }
            } else {
                GeneratedDeviceIdentity generatedDeviceIdentity3 = (GeneratedDeviceIdentity) vivoGloHwOwner.get(string);
                if (generatedDeviceIdentity3 != null) {
                    for (Object obj3 : generatedDeviceIdentity3.globalSharedBaseOverrides) {
                        if (resolveVivoProjectInternal$matchesSharedOverride(strNormalizeModelCode, string3, string4, (GeneratedVivoSharedBaseRule) obj3, true)) {
                            obj = obj3;
                            break;
                        }
                    }
                    GeneratedVivoSharedBaseRule generatedVivoSharedBaseRule2 = (GeneratedVivoSharedBaseRule) obj;
                    if (generatedVivoSharedBaseRule2 != null) {
                        return generatedVivoSharedBaseRule2.peerProjectId;
                    }
                    return (!z || strNormalizeModelCode.length() == 0 || generatedDeviceIdentity3.globalModelCodes.contains(strNormalizeModelCode) || generatedDeviceIdentity3.cnModelCodes.contains(strNormalizeModelCode)) ? generatedDeviceIdentity3.primaryGlobalProjectId : "";
                }
                if (StringsKt.contains(string, "_EX", false) && (generatedDeviceIdentity = (GeneratedDeviceIdentity) mapBuilder.get(strNormalizeModelCode)) != null) {
                    return generatedDeviceIdentity.primaryGlobalProjectId;
                }
                if (!z) {
                    return string;
                }
            }
        } else {
            if (string2.length() > 0) {
                GeneratedDeviceIdentity generatedDeviceIdentity4 = (GeneratedDeviceIdentity) vivoCnSysProductOwner.get(string2);
                if (generatedDeviceIdentity4 != null) {
                    Iterator it = generatedDeviceIdentity4.cnSharedBaseOverrides.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!resolveVivoProjectInternal$matchesSharedOverride(strNormalizeModelCode, string3, string4, (GeneratedVivoSharedBaseRule) next, false));
                    GeneratedVivoSharedBaseRule generatedVivoSharedBaseRule3 = (GeneratedVivoSharedBaseRule) next;
                    if (generatedVivoSharedBaseRule3 != null) {
                        return generatedVivoSharedBaseRule3.peerProjectId;
                    }
                    if (resolveVivoProjectInternal$modelAllowedForCn(z, strNormalizeModelCode, generatedDeviceIdentity4, false)) {
                        return generatedDeviceIdentity4.primaryCnProjectId;
                    }
                }
                GeneratedDeviceIdentity generatedDeviceIdentity5 = (GeneratedDeviceIdentity) vivoGloSysProductOwner.get(string2);
                if (generatedDeviceIdentity5 != null) {
                    for (Object obj4 : generatedDeviceIdentity5.globalSharedBaseOverrides) {
                        if (resolveVivoProjectInternal$matchesSharedOverride(strNormalizeModelCode, string3, string4, (GeneratedVivoSharedBaseRule) obj4, false)) {
                            obj = obj4;
                            break;
                        }
                    }
                    GeneratedVivoSharedBaseRule generatedVivoSharedBaseRule4 = (GeneratedVivoSharedBaseRule) obj;
                    if (generatedVivoSharedBaseRule4 != null) {
                        return generatedVivoSharedBaseRule4.peerProjectId;
                    }
                    if (!z || strNormalizeModelCode.length() == 0 || generatedDeviceIdentity5.globalModelCodes.contains(strNormalizeModelCode) || generatedDeviceIdentity5.cnModelCodes.contains(strNormalizeModelCode)) {
                        return generatedDeviceIdentity5.primaryGlobalProjectId;
                    }
                }
            }
            GeneratedDeviceIdentity generatedDeviceIdentity6 = (GeneratedDeviceIdentity) mapBuilder.get(strNormalizeModelCode);
            if (generatedDeviceIdentity6 != null) {
                return generatedDeviceIdentity6.primaryGlobalProjectId;
            }
            GeneratedDeviceIdentity generatedDeviceIdentity7 = (GeneratedDeviceIdentity) vivoOwnerByCnModel.get(strNormalizeModelCode);
            if (generatedDeviceIdentity7 != null) {
                return generatedDeviceIdentity7.primaryCnProjectId;
            }
        }
        return "";
    }

    public static final boolean resolveVivoProjectInternal$matchesSharedOverride(String str, String str2, String str3, GeneratedVivoSharedBaseRule generatedVivoSharedBaseRule, boolean z) {
        if (!z || generatedVivoSharedBaseRule.applyToHardwareVersion) {
            if (str.length() > 0 && generatedVivoSharedBaseRule.peerModelCodes.contains(str)) {
                return true;
            }
            if (str2.length() > 0 && generatedVivoSharedBaseRule.peerOtaOverlayParts.contains(str2)) {
                return true;
            }
            if (str3.length() > 0) {
                List list = generatedVivoSharedBaseRule.peerOemNamePrefixes;
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (StringsKt__StringsJVMKt.startsWith(str3, (String) it.next(), false)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean resolveVivoProjectInternal$modelAllowedForCn(boolean z, String str, GeneratedDeviceIdentity generatedDeviceIdentity, boolean z2) {
        if (!z) {
            return true;
        }
        if (str.length() == 0) {
            return (z2 && generatedDeviceIdentity.requireNonBlankModelOnPrimaryCnMa) ? false : true;
        }
        if (generatedDeviceIdentity.cnModelCodes.contains(str)) {
            return true;
        }
        return generatedDeviceIdentity.acceptsGlobalModelOnCnHardware && generatedDeviceIdentity.globalModelCodes.contains(str);
    }

    public static String vivoDeviceByModelCode(String str) {
        str.getClass();
        String strNormalizeModelCode = normalizeModelCode(str);
        if (strNormalizeModelCode.length() == 0) {
            return null;
        }
        GeneratedDeviceIdentity generatedDeviceIdentity = (GeneratedDeviceIdentity) vivoOwnerByCnModel.get(strNormalizeModelCode);
        if (generatedDeviceIdentity == null) {
            generatedDeviceIdentity = (GeneratedDeviceIdentity) vivoOwnerByGlobalModel.get(strNormalizeModelCode);
        }
        if (generatedDeviceIdentity != null) {
            return generatedDeviceIdentity.deviceId;
        }
        return null;
    }

    public static String vivoDeviceId(String str, String str2) {
        str.getClass();
        str2.getClass();
        GeneratedDeviceIdentity generatedDeviceIdentity = (GeneratedDeviceIdentity) identityByProjectAlias.get(StringsKt.trim(str).toString());
        String str3 = null;
        if (generatedDeviceIdentity != null) {
            if (!generatedDeviceIdentity.oem.equals("vivo")) {
                generatedDeviceIdentity = null;
            }
            if (generatedDeviceIdentity != null) {
                str3 = generatedDeviceIdentity.deviceId;
            }
        }
        return str3 == null ? vivoDeviceByModelCode(str2) : str3;
    }
}
