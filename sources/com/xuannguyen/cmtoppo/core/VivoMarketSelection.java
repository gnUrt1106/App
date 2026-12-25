package com.xuannguyen.cmtoppo.core;

import androidx.tracing.Trace;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.AbstractMap$$ExternalSyntheticLambda0;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoMarketSelection {
    public static final Map LABELS = MapsKt__MapsKt.mapOf(new Pair("VN", new Pair("Việt Nam", "Vietnam")), new Pair("HK", new Pair("Hồng Kông", "Hong Kong")), new Pair("ID", new Pair("Indonesia", "Indonesia")), new Pair("TH", new Pair("Thái Lan", "Thailand")), new Pair("TW", new Pair("Đài Loan", "Taiwan")), new Pair("MY", new Pair("Malaysia", "Malaysia")), new Pair("PH", new Pair("Philippines", "Philippines")), new Pair("RU", new Pair("Nga", "Russia")), new Pair("SA", new Pair("Ả Rập Xê Út", "Saudi Arabia")), new Pair("MEA", new Pair("Trung Đông & Châu Phi", "Middle East & Africa")), new Pair("BD", new Pair("Bangladesh", "Bangladesh")), new Pair("KZ", new Pair("Kazakhstan", "Kazakhstan")), new Pair("PK", new Pair("Pakistan", "Pakistan")), new Pair("PSA", new Pair("Nam Á (PSA)", "South Asia (PSA)")), new Pair("GL", new Pair("Quốc tế (N)", "Global (N)")), new Pair("CN", new Pair("Nội địa CN", "China (CN)")));

    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:47:0x008e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0099  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    public static String defaultMarketFor(RomProfile romProfile, String str) {
        String upperCase;
        List enginePackages;
        String str2;
        String vivoDefaultMarket;
        Object next;
        VivoPackageSpec vivoPackageSpec;
        String string;
        romProfile.getClass();
        Object obj = null;
        if (str == null || (string = StringsKt.trim(str).toString()) == null) {
            upperCase = null;
        } else {
            upperCase = string.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            if (upperCase.length() <= 0) {
                upperCase = null;
            }
        }
        RuntimePackage runtimePackage = romProfile.runtime;
        if (runtimePackage == null || (enginePackages = runtimePackage.getEnginePackages()) == null) {
            UeCatalog.LiteRuntime liteRuntime = romProfile.ueLite;
            enginePackages = liteRuntime != null ? liteRuntime.enginePackages : null;
        }
        if (enginePackages != null) {
            Iterator it = enginePackages.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((EnginePackage) next).vivoPackage == null);
            EnginePackage enginePackage = (EnginePackage) next;
            if (enginePackage == null || (vivoPackageSpec = enginePackage.vivoPackage) == null) {
                str2 = null;
            } else {
                str2 = vivoPackageSpec.defaultMarket;
            }
        } else {
            str2 = null;
        }
        String str3 = "CN";
        if (!romProfile.getVivoDirection().equals("global_to_cn") && !romProfile.getTargetRegion().equals("CN")) {
            GeneratedVivoModelPolicy generatedVivoModelPolicy = (GeneratedVivoModelPolicy) GeneratedOemPolicy.VIVO_MODEL_POLICIES.get(romProfile.deviceId);
            str3 = generatedVivoModelPolicy != null ? generatedVivoModelPolicy.defaultMarket : "VN";
        }
        if (str2 == null) {
            vivoDefaultMarket = romProfile.getVivoDefaultMarket();
            if (!StringsKt.isBlank(vivoDefaultMarket)) {
                str3 = vivoDefaultMarket;
            }
            str2 = str3;
        } else {
            if (StringsKt.isBlank(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                vivoDefaultMarket = romProfile.getVivoDefaultMarket();
                if (!StringsKt.isBlank(vivoDefaultMarket)) {
                    str3 = vivoDefaultMarket;
                }
                str2 = str3;
            }
        }
        if (upperCase != null && str2.equalsIgnoreCase(upperCase)) {
            for (Object obj2 : orderedOptions(romProfile)) {
                if (!((VivoMarketOption) obj2).code.equalsIgnoreCase(upperCase)) {
                    obj = obj2;
                    break;
                }
            }
            VivoMarketOption vivoMarketOption = (VivoMarketOption) obj;
            if (vivoMarketOption != null) {
                return vivoMarketOption.code;
            }
        }
        return str2;
    }

    public static boolean isValidTargetOem(String str, String str2, String str3) {
        str.getClass();
        return EnginePackageKt.isValidVivoTargetOem(str, str2, str3);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0049  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.util.ArrayList] */
    public static Map marketsFor(RomProfile romProfile) {
        List enginePackages;
        Map vivoTargetMarkets;
        JSONObject jSONObjectOptJSONObject;
        Object next;
        VivoPackageSpec vivoPackageSpec;
        romProfile.getClass();
        String str = romProfile.deviceId;
        RuntimePackage runtimePackage = romProfile.runtime;
        if (runtimePackage == null || (enginePackages = runtimePackage.getEnginePackages()) == null) {
            UeCatalog.LiteRuntime liteRuntime = romProfile.ueLite;
            enginePackages = liteRuntime != null ? liteRuntime.enginePackages : null;
        }
        if (enginePackages != null) {
            Iterator it = enginePackages.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((EnginePackage) next).vivoPackage == null);
            EnginePackage enginePackage = (EnginePackage) next;
            if (enginePackage == null || (vivoPackageSpec = enginePackage.vivoPackage) == null) {
                vivoTargetMarkets = null;
            } else {
                vivoTargetMarkets = vivoPackageSpec.targetMarkets;
            }
        } else {
            vivoTargetMarkets = null;
        }
        if (vivoTargetMarkets == null) {
            vivoTargetMarkets = romProfile.getVivoTargetMarkets();
        } else {
            if (vivoTargetMarkets.isEmpty()) {
                vivoTargetMarkets = null;
            }
            if (vivoTargetMarkets == null) {
                vivoTargetMarkets = romProfile.getVivoTargetMarkets();
            }
        }
        if (vivoTargetMarkets.isEmpty()) {
            return EmptyMap.INSTANCE;
        }
        JSONObject jSONObject = romProfile.json;
        VivoPackageSpec primaryVivoPackage = romProfile.getPrimaryVivoPackage();
        List list = primaryVivoPackage != null ? primaryVivoPackage.avoidOems : null;
        ?? arrayList = EmptyList.INSTANCE;
        ?? r4 = list;
        if (list == null) {
            r4 = arrayList;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("avoidOems");
        if (jSONArrayOptJSONArray == null) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("device");
            jSONArrayOptJSONArray = (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("vivoConfig")) == null) ? null : jSONObjectOptJSONObject.optJSONArray("avoidOems");
        }
        if (jSONArrayOptJSONArray != null) {
            IntRange intRangeUntil = UnsignedKt.until(0, jSONArrayOptJSONArray.length());
            arrayList = new ArrayList();
            Iterator it2 = intRangeUntil.iterator();
            while (true) {
                IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it2;
                if (!intProgressionIterator.hasNext) {
                    break;
                }
                String strOptString = jSONArrayOptJSONArray.optString(intProgressionIterator.nextInt());
                if (StringsKt.isBlank(strOptString)) {
                    strOptString = null;
                }
                if (strOptString != null) {
                    arrayList.add(strOptString);
                }
            }
        }
        List listDistinct = CollectionsKt.distinct(CollectionsKt.plus((Collection) r4, (Iterable) arrayList));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it3 = listDistinct.iterator();
        while (it3.hasNext()) {
            String upperCase = StringsKt.trim((String) it3.next()).toString().toUpperCase(Locale.ROOT);
            upperCase.getClass();
            linkedHashSet.add(upperCase);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : vivoTargetMarkets.entrySet()) {
            String string = StringsKt.trim((String) entry.getValue()).toString();
            String upperCase2 = string.toUpperCase(Locale.ROOT);
            upperCase2.getClass();
            if (!linkedHashSet.contains(upperCase2) && !DeviceCatalogPolicy.isTargetOemRejected(str, string) && EnginePackageKt.isValidVivoTargetOem(string, romProfile.getVivoDirection(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0083  */
    /* JADX WARN: Code duplicated, block: B:35:0x0095  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List, kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Iterable] */
    public static List orderedOptions(RomProfile romProfile) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        romProfile.getClass();
        String str = romProfile.deviceId;
        Map mapMarketsFor = marketsFor(romProfile);
        boolean zIsEmpty = mapMarketsFor.isEmpty();
        ?? ListOf = EmptyList.INSTANCE;
        if (zIsEmpty) {
            return ListOf;
        }
        List listUeMarketOrder = Trace.ueMarketOrder(str);
        JSONObject jSONObject = romProfile.json;
        VivoPackageSpec primaryVivoPackage = romProfile.getPrimaryVivoPackage();
        if (primaryVivoPackage != null) {
            List list = primaryVivoPackage.advancedMarkets;
            if (list.isEmpty()) {
                list = null;
            }
            if (list == null) {
                jSONArrayOptJSONArray = jSONObject.optJSONArray("advancedMarkets");
                if (jSONArrayOptJSONArray == null) {
                    jSONObjectOptJSONObject = jSONObject.optJSONObject("device");
                    if (jSONObjectOptJSONObject != null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("vivoConfig")) == null) {
                        jSONArrayOptJSONArray = null;
                    } else {
                        jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("advancedMarkets");
                    }
                }
                if (jSONArrayOptJSONArray == null && jSONArrayOptJSONArray.length() > 0) {
                    IntRange intRangeUntil = UnsignedKt.until(0, jSONArrayOptJSONArray.length());
                    ListOf = new ArrayList();
                    Iterator it = intRangeUntil.iterator();
                    while (true) {
                        IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
                        if (!intProgressionIterator.hasNext) {
                            break;
                        }
                        String strOptString = jSONArrayOptJSONArray.optString(intProgressionIterator.nextInt());
                        if (StringsKt.isBlank(strOptString)) {
                            strOptString = null;
                        }
                        if (strOptString != null) {
                            ListOf.add(strOptString);
                        }
                    }
                } else if (ArraysKt.toSet(new String[]{"vivo_x200", "vivo_x200_pro"}).contains(str)) {
                    ListOf = UnsignedKt.listOf((Object[]) new String[]{"MY", "PH"});
                }
            } else {
                ListOf = list;
            }
        } else {
            jSONArrayOptJSONArray = jSONObject.optJSONArray("advancedMarkets");
            if (jSONArrayOptJSONArray == null) {
                jSONObjectOptJSONObject = jSONObject.optJSONObject("device");
                if (jSONObjectOptJSONObject != null) {
                    jSONArrayOptJSONArray = null;
                } else {
                    jSONArrayOptJSONArray = null;
                }
            }
            if (jSONArrayOptJSONArray == null) {
                if (ArraysKt.toSet(new String[]{"vivo_x200", "vivo_x200_pro"}).contains(str)) {
                    ListOf = UnsignedKt.listOf((Object[]) new String[]{"MY", "PH"});
                }
            } else if (ArraysKt.toSet(new String[]{"vivo_x200", "vivo_x200_pro"}).contains(str)) {
                ListOf = UnsignedKt.listOf((Object[]) new String[]{"MY", "PH"});
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = ListOf.iterator();
        while (it2.hasNext()) {
            String upperCase = StringsKt.trim((String) it2.next()).toString().toUpperCase(Locale.ROOT);
            upperCase.getClass();
            linkedHashSet.add(upperCase);
        }
        Set setKeySet = mapMarketsFor.keySet();
        AbstractMap$$ExternalSyntheticLambda0 abstractMap$$ExternalSyntheticLambda0 = new AbstractMap$$ExternalSyntheticLambda0((byte) 12);
        abstractMap$$ExternalSyntheticLambda0.f$0 = listUeMarketOrder;
        VarHandle.storeStoreFence();
        List<String> listSortedWith = CollectionsKt.sortedWith(setKeySet, ResultKt.compareBy(abstractMap$$ExternalSyntheticLambda0, new RootLog$$ExternalSyntheticLambda0((byte) 22)));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith));
        for (String str2 : listSortedWith) {
            Pair pair = (Pair) LABELS.get(str2);
            if (pair == null) {
                pair = new Pair(str2, str2);
            }
            String str3 = (String) pair.first;
            String str4 = (String) pair.second;
            String str5 = (String) MapsKt__MapsKt.getValue(mapMarketsFor, str2);
            String upperCase2 = str2.toUpperCase(Locale.ROOT);
            upperCase2.getClass();
            boolean zContains = linkedHashSet.contains(upperCase2);
            str5.getClass();
            str3.getClass();
            str4.getClass();
            VivoMarketOption vivoMarketOption = new VivoMarketOption();
            vivoMarketOption.code = str2;
            vivoMarketOption.targetOem = str5;
            vivoMarketOption.labelVi = str3;
            vivoMarketOption.labelEn = str4;
            vivoMarketOption.advanced = zContains;
            VarHandle.storeStoreFence();
            arrayList.add(vivoMarketOption);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    public static Pair resolve(RomProfile romProfile, String str, String str2) {
        String upperCase;
        String str3;
        Object next;
        VivoMarketOption vivoMarketOption;
        String string;
        romProfile.getClass();
        Map mapMarketsFor = marketsFor(romProfile);
        if (!mapMarketsFor.isEmpty()) {
            if (str2 == null || (string = StringsKt.trim(str2).toString()) == null) {
                upperCase = null;
            } else {
                upperCase = string.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                if (upperCase.length() <= 0) {
                    upperCase = null;
                }
            }
            Pair pairResolveStrict = resolveStrict(romProfile, str, upperCase);
            if (pairResolveStrict != null) {
                return pairResolveStrict;
            }
            String strDefaultMarketFor = defaultMarketFor(romProfile, upperCase);
            if ((upperCase == null || !strDefaultMarketFor.equalsIgnoreCase(upperCase)) && (str3 = (String) mapMarketsFor.get(strDefaultMarketFor)) != null) {
                if (!EnginePackageKt.isValidVivoTargetOem(str3, romProfile.getVivoDirection(), romProfile.deviceId)) {
                    str3 = null;
                }
                if (str3 != null) {
                    return new Pair(strDefaultMarketFor, str3);
                }
            }
            Iterator it = orderedOptions(romProfile).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                vivoMarketOption = (VivoMarketOption) next;
                if (upperCase == null) {
                    break;
                }
            } while (vivoMarketOption.code.equalsIgnoreCase(upperCase));
            VivoMarketOption vivoMarketOption2 = (VivoMarketOption) next;
            if (vivoMarketOption2 != null) {
                return new Pair(vivoMarketOption2.code, vivoMarketOption2.targetOem);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    public static Pair resolveStrict(RomProfile romProfile, String str, String str2) {
        String upperCase;
        String upperCase2;
        String str3;
        String string;
        String string2;
        romProfile.getClass();
        if (str == null || (string2 = StringsKt.trim(str).toString()) == null) {
            upperCase = null;
        } else {
            upperCase = string2.toUpperCase(Locale.ROOT);
            upperCase.getClass();
        }
        if (upperCase == null) {
            upperCase = "";
        }
        if (upperCase.length() != 0) {
            if (str2 == null || (string = StringsKt.trim(str2).toString()) == null) {
                upperCase2 = null;
            } else {
                upperCase2 = string.toUpperCase(Locale.ROOT);
                upperCase2.getClass();
                if (upperCase2.length() <= 0) {
                    upperCase2 = null;
                }
            }
            if ((upperCase2 == null || !upperCase.equalsIgnoreCase(upperCase2)) && (str3 = (String) marketsFor(romProfile).get(upperCase)) != null && EnginePackageKt.isValidVivoTargetOem(str3, romProfile.getVivoDirection(), romProfile.deviceId)) {
                return new Pair(upperCase, str3);
            }
        }
        return null;
    }
}
