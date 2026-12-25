package com.xuannguyen.cmtoppo.core;

import com.xuannguyen.cmtoppo.DeviceInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class DeviceCatalogPolicy {
    public static final Set X200_SERIES_DEVICES;
    public static final List allGlobalW20SourcePrefixes;
    public static final LinkedHashMap cnOemPrefixRegexByDevice;

    static {
        Map map = GeneratedOemPolicy.VIVO_MODEL_POLICIES;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), new Regex(((GeneratedVivoModelPolicy) entry.getValue()).cnOemPrefixPattern));
        }
        cnOemPrefixRegexByDevice = linkedHashMap;
        Collection collectionValues = GeneratedOemPolicy.VIVO_GLOBAL_W20_SOURCE_PREFIXES.values();
        collectionValues.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll((Iterable) it.next(), arrayList);
        }
        allGlobalW20SourcePrefixes = CollectionsKt.distinct(arrayList);
        X200_SERIES_DEVICES = ArraysKt.toSet(new String[]{"vivo_x200", "vivo_x200_pro"});
    }

    public static VivoRejectionReason evaluateVivoRejection(DeviceInfo deviceInfo, boolean z) {
        deviceInfo.getClass();
        if (deviceInfo.isVivo()) {
            if (deviceInfo.unlocked || !deviceInfo.locked || !deviceInfo.green) {
                return VivoRejectionReason.BOOTLOADER_UNSUPPORTED;
            }
            if (!z) {
                String string = StringsKt.trim(deviceInfo.oemName).toString();
                if (!StringsKt__StringsJVMKt.equals(deviceInfo.region, "GLO")) {
                    List list = allGlobalW20SourcePrefixes;
                    if (list == null || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (StringsKt__StringsJVMKt.startsWith(string, (String) it.next(), false)) {
                            }
                        }
                    }
                    Regex regex = DeviceIdentityResolver.GETPROP_LINE_REGEX;
                    String str = deviceInfo.modelCode;
                    str.getClass();
                    String strNormalizeModelCode = DeviceIdentityResolver.normalizeModelCode(str);
                    if (strNormalizeModelCode.length() <= 0 || !DeviceIdentityResolver.vivoOwnerByGlobalModel.containsKey(strNormalizeModelCode)) {
                        return null;
                    }
                    return VivoRejectionReason.FACTORY_GLOBAL;
                }
                return VivoRejectionReason.ALREADY_GLOBAL;
            }
        }
        return null;
    }

    public static boolean isAllowedVivoModelForDevice(String str, String str2) {
        return str.length() == 0 || DeviceIdentityResolver.globalModelCodesFor(str2).contains(str) || DeviceIdentityResolver.cnModelCodesFor(str2).contains(str);
    }

    public static boolean isTargetOemRejected(String str, String str2) {
        str.getClass();
        str2.getClass();
        String string = StringsKt.trim(str2).toString();
        if (string.length() != 0) {
            GeneratedVivoModelPolicy generatedVivoModelPolicy = (GeneratedVivoModelPolicy) GeneratedOemPolicy.VIVO_MODEL_POLICIES.get(str);
            if (generatedVivoModelPolicy != null) {
                List list = generatedVivoModelPolicy.rejectedTargetOemPrefixes;
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (StringsKt__StringsJVMKt.startsWith(string, (String) it.next(), false)) {
                            return true;
                        }
                    }
                }
                List list2 = GeneratedOemPolicy.VIVO_DEFAULT_REJECTED_PREFIXES;
                if (list2 == null || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (StringsKt__StringsJVMKt.startsWith(string, (String) it2.next(), false)) {
                            return true;
                        }
                    }
                }
                List list3 = generatedVivoModelPolicy.globalW20SourcePrefixes;
                if (!list3.isEmpty()) {
                    Iterator it3 = list3.iterator();
                    do {
                        if (!it3.hasNext()) {
                            if (generatedVivoModelPolicy.targetMarkets.values().contains(string)) {
                                break;
                            }
                            return true;
                        }
                    } while (!StringsKt__StringsJVMKt.startsWith(string, (String) it3.next(), false));
                } else if (generatedVivoModelPolicy.targetMarkets.values().contains(string) && EnginePackageKt.VIVO_REJECTED_TARGET_OEM_REGEX.containsMatchIn(string)) {
                    return true;
                }
            } else {
                List list4 = GeneratedOemPolicy.VIVO_DEFAULT_REJECTED_PREFIXES;
                if (list4 == null || !list4.isEmpty()) {
                    Iterator it4 = list4.iterator();
                    while (it4.hasNext()) {
                        if (StringsKt__StringsJVMKt.startsWith(string, (String) it4.next(), false)) {
                            return true;
                        }
                    }
                }
                if (EnginePackageKt.VIVO_REJECTED_TARGET_OEM_REGEX.containsMatchIn(string)) {
                    return true;
                }
            }
        }
        return false;
    }
}
