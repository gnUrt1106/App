package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.DpKt;
import androidx.tracing.Trace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class KeepUserPolicy {
    public static final Set STOPPED_SECONDARY_TYPES = ArraysKt.toSet(new String[]{"android.os.usertype.full.GUEST", "android.os.usertype.full.SECONDARY"});

    /* JADX WARN: Code duplicated, block: B:117:0x0230  */
    /* JADX WARN: Code duplicated, block: B:139:0x027e  */
    public static String classify(JSONObject jSONObject, JSONObject jSONObject2, boolean z, boolean z2, boolean z3) {
        String str;
        String str2;
        boolean z4;
        boolean z5;
        IntProgressionIterator intProgressionIterator;
        jSONObject.getClass();
        jSONObject2.getClass();
        String str3 = "id";
        if (!Intrinsics.areEqual(jSONObject2.getString("id"), "coloros17_clone_999_v1") || jSONObject.getInt("schema") != 1) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("users");
        IntRange intRangeUntil = UnsignedKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
        Iterator it = intRangeUntil.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator2 = (IntProgressionIterator) it;
            if (!intProgressionIterator2.hasNext) {
                break;
            }
            arrayList.add(Integer.valueOf(jSONArray.getJSONObject(intProgressionIterator2.nextInt()).getInt("id")));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            int iIntValue = ((Number) obj).intValue();
            if (10 <= iIntValue && iIntValue < 995) {
                arrayList2.add(obj);
            }
        }
        String str4 = "CMT_USERS_UNSUPPORTED";
        if (arrayList.equals(CollectionsKt.sorted(CollectionsKt.distinct(arrayList))) && arrayList.contains(0) && (z3 || arrayList2.size() <= 1)) {
            if (!arrayList.isEmpty()) {
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    str = null;
                    int iIntValue2 = ((Number) obj2).intValue();
                    if (iIntValue2 == 0 || ((995 <= iIntValue2 && iIntValue2 < 1000) || ((iIntValue2 == 10 && (jSONObject2.has("dormantSecondaryTrial") || jSONObject2.has("initializedSystemSpace") || z || z2 || z3)) || (11 <= iIntValue2 && iIntValue2 < 995 && (z || z2 || z3))))) {
                    }
                }
            }
            JSONObject jSONObject3 = jSONArray.getJSONObject(0);
            if (!Intrinsics.areEqual(jSONObject3.getString("type"), "android.os.usertype.full.SYSTEM") || jSONObject3.getBoolean("partial") || jSONObject3.getBoolean("removing")) {
                Util$$ExternalSyntheticLambda2.m("CMT_USERS_PRIMARY_INVALID");
                return null;
            }
            int length = jSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObject4 = jSONArray.getJSONObject(i3);
                if (jSONObject4.getLong("serial") < 0 || !jSONObject4.getBoolean("metadataMatches") || jSONObject4.getBoolean("partial") || jSONObject4.getBoolean("removing")) {
                    Util$$ExternalSyntheticLambda2.m("CMT_USERS_INCONSISTENT");
                    return null;
                }
            }
            JSONArray jSONArray2 = jSONObject.getJSONArray("extraClones");
            int length2 = jSONArray2.length();
            boolean z6 = false;
            for (int i4 = 0; i4 < length2; i4++) {
                JSONObject jSONObject5 = jSONArray2.getJSONObject(i4);
                if (jSONObject5.getInt("packages") != 0 || jSONObject5.getInt("dataPaths") != 0 || !jSONObject5.getBoolean("metadataSafe")) {
                    Util$$ExternalSyntheticLambda2.m("CMT_USERS_ORPHAN_DATA");
                    return null;
                }
                z6 = z6 || jSONObject5.getBoolean("metadataExists");
            }
            jSONObject3.put("kind", "PRIMARY");
            int length3 = jSONArray.length();
            int i5 = 0;
            int i6 = 0;
            int i7 = 1;
            boolean z7 = false;
            while (true) {
                boolean z8 = z6;
                str2 = str4;
                boolean z9 = z7;
                if (i7 >= length3) {
                    if (i5 > 1 || i6 > 1) {
                        Util$$ExternalSyntheticLambda2.m(str2);
                        return null;
                    }
                    Iterable iterableUntil = UnsignedKt.until(0, jSONArray.length());
                    if (!(iterableUntil instanceof Collection) || !((Collection) iterableUntil).isEmpty()) {
                        Iterator it2 = iterableUntil.iterator();
                        while (true) {
                            IntProgressionIterator intProgressionIterator3 = (IntProgressionIterator) it2;
                            if (!intProgressionIterator3.hasNext) {
                                z4 = false;
                                break;
                            }
                            if (Intrinsics.areEqual(jSONArray.getJSONObject(intProgressionIterator3.nextInt()).optString("kind"), "PRESERVED_SYSTEM_SPACE")) {
                                z4 = true;
                                break;
                            }
                        }
                    } else {
                        z4 = false;
                        break;
                    }
                    Iterable iterableUntil2 = UnsignedKt.until(0, jSONArray.length());
                    if (!(iterableUntil2 instanceof Collection) || !((Collection) iterableUntil2).isEmpty()) {
                        Iterator it3 = iterableUntil2.iterator();
                        while (true) {
                            IntProgressionIterator intProgressionIterator4 = (IntProgressionIterator) it3;
                            if (!intProgressionIterator4.hasNext) {
                                z5 = false;
                                break;
                            }
                            if (ArraysKt.toSet(new String[]{"DORMANT", "DORMANT_SECONDARY"}).contains(jSONArray.getJSONObject(intProgressionIterator4.nextInt()).optString("kind"))) {
                                z5 = true;
                                break;
                            }
                        }
                    } else {
                        z5 = false;
                        break;
                    }
                    boolean z10 = false;
                    Iterable iterableUntil3 = UnsignedKt.until(0, jSONArray.length());
                    if (!(iterableUntil3 instanceof Collection) || !((Collection) iterableUntil3).isEmpty()) {
                        Iterator it4 = iterableUntil3.iterator();
                        while (true) {
                            IntProgressionIterator intProgressionIterator5 = (IntProgressionIterator) it4;
                            if (!intProgressionIterator5.hasNext) {
                                break;
                            }
                            if (Intrinsics.areEqual(jSONArray.getJSONObject(intProgressionIterator5.nextInt()).optString("kind"), "STOPPED_SECONDARY")) {
                                z10 = true;
                                break;
                            }
                        }
                    }
                    if (z9) {
                        return "ACTIVE";
                    }
                    if (z4) {
                        return "PRESERVED_SYSTEM_SPACE";
                    }
                    if (z5) {
                        return "DORMANT";
                    }
                    if (z10) {
                        return "STOPPED_SECONDARY";
                    }
                    return z8 ? "ORPHAN_METADATA" : "ABSENT";
                }
                int i8 = length3;
                JSONObject jSONObject6 = jSONArray.getJSONObject(i7);
                int i9 = i7;
                int i10 = jSONObject6.getInt(str3);
                String str5 = str3;
                if (i10 == 10) {
                    if (jSONObject2.has("initializedSystemSpace")) {
                        String string = jSONObject2.getString("initializedSystemSpace");
                        string.getClass();
                        if (!string.equals("oplus_system_space_same_build_v1")) {
                            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_SYSTEM_SPACE_POLICY");
                            return null;
                        }
                        SimUpgrade.requireIdentity(jSONObject6);
                        jSONObject6.put("kind", jSONObject6.has("dormantEvidence") ? "DORMANT_SECONDARY" : "PRESERVED_SYSTEM_SPACE");
                    } else if (jSONObject2.has("dormantSecondaryTrial")) {
                        JSONObject jSONObject7 = jSONObject2.getJSONObject("dormantSecondaryTrial");
                        jSONObject7.getClass();
                        Trace.requireDormant(jSONObject6, jSONObject7);
                        jSONObject6.put("kind", "DORMANT_SECONDARY");
                    } else {
                        if (z2 && DpKt.isPreservableOemObservation(jSONObject6)) {
                            DpKt.requireInitialized(jSONObject6);
                            i5++;
                            jSONObject6.put("kind", "PRESERVED_SYSTEM_SPACE");
                        } else {
                            if (!z) {
                                if (!z3) {
                                }
                                if (z) {
                                }
                                Util$$ExternalSyntheticLambda2.m(str2);
                                return null;
                            }
                            OemDormantSecondary oemDormantSecondary = OemDormantSecondary.INSTANCE;
                            if (OemDormantSecondary.isDormantOemObservation(jSONObject6)) {
                                OemDormantSecondary.requireDormant(jSONObject6);
                                i6++;
                                jSONObject6.put("kind", "DORMANT_SECONDARY");
                            } else if (!z3 && isStoppedSecondaryRow(jSONObject6)) {
                                jSONObject6.put("kind", "STOPPED_SECONDARY");
                            } else {
                                if (z || z3) {
                                    Util$$ExternalSyntheticLambda2.m(str2);
                                    return null;
                                }
                                OemDormantSecondary oemDormantSecondary2 = OemDormantSecondary.INSTANCE;
                                OemDormantSecondary.requireDormant(jSONObject6);
                                i6++;
                                jSONObject6.put("kind", "DORMANT_SECONDARY");
                            }
                        }
                        z7 = z9;
                    }
                    z7 = z9;
                } else {
                    if (11 > i10 || i10 >= 995) {
                        if (!Intrinsics.areEqual(jSONObject6.getString("type"), "android.os.usertype.profile.CLONE") || jSONObject6.getInt("parent") != 0) {
                            Util$$ExternalSyntheticLambda2.m("CMT_USERS_CLONE_TYPE");
                            return null;
                        }
                        if (jSONObject6.getBoolean("preCreated") && jSONObject6.getInt("privatePackages") <= 0 && jSONObject6.getInt("retainedPackages") <= 0 && jSONObject6.getInt("unknownDataDirectories") <= 0) {
                            JSONArray jSONArray3 = jSONObject2.getJSONArray("dormantTemplates");
                            Iterable iterableUntil4 = UnsignedKt.until(0, jSONArray3.length());
                            if (!(iterableUntil4 instanceof Collection) || !((Collection) iterableUntil4).isEmpty()) {
                                Iterator it5 = iterableUntil4.iterator();
                                do {
                                    intProgressionIterator = (IntProgressionIterator) it5;
                                    if (intProgressionIterator.hasNext) {
                                    }
                                } while (!Intrinsics.areEqual(jSONArray3.getString(intProgressionIterator.nextInt()), jSONObject6.getString("templateSha256")));
                                jSONObject6.put("kind", "DORMANT");
                            }
                            Util$$ExternalSyntheticLambda2.m("CMT_USERS_DORMANT_UNQUALIFIED");
                            return null;
                        }
                        jSONObject6.put("kind", "ACTIVE");
                        z7 = true;
                    } else if (z2 && DpKt.isPreservableOemObservation(jSONObject6)) {
                        DpKt.requireInitialized(jSONObject6);
                        i5++;
                        jSONObject6.put("kind", "PRESERVED_SYSTEM_SPACE");
                    } else {
                        if (!z) {
                            if (!z3) {
                                break;
                            }
                            break;
                            break;
                        }
                        OemDormantSecondary oemDormantSecondary3 = OemDormantSecondary.INSTANCE;
                        if (OemDormantSecondary.isDormantOemObservation(jSONObject6)) {
                            OemDormantSecondary.requireDormant(jSONObject6);
                            i6++;
                            jSONObject6.put("kind", "DORMANT_SECONDARY");
                        } else {
                            if (!z3 || !isStoppedSecondaryRow(jSONObject6)) {
                                break;
                            }
                            jSONObject6.put("kind", "STOPPED_SECONDARY");
                        }
                    }
                    z7 = z9;
                }
                i7 = i9 + 1;
                z6 = z8;
                str4 = str2;
                length3 = i8;
                str3 = str5;
            }
            Util$$ExternalSyntheticLambda2.m(str2);
            return null;
        }
        str = null;
        Util$$ExternalSyntheticLambda2.m("CMT_USERS_UNSUPPORTED");
        return str;
    }

    public static String diffSummary(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Object objCreateFailure;
        Object objCreateFailure2;
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = jSONObject.getJSONArray("users");
        JSONArray jSONArray2 = jSONObject2.getJSONArray("users");
        if (!identity(jSONObject).equals(identity(jSONObject2))) {
            arrayList.add("identity");
        }
        jSONArray.getClass();
        String strSystemSpaceBinding = systemSpaceBinding(jSONArray);
        jSONArray2.getClass();
        if (!strSystemSpaceBinding.equals(systemSpaceBinding(jSONArray2))) {
            arrayList.add("systemSpace");
        }
        if (!Intrinsics.areEqual(jSONObject.getJSONArray("extraClones").toString(), jSONObject2.getJSONArray("extraClones").toString())) {
            arrayList.add("extraClones");
        }
        IntRange intRangeUntil = UnsignedKt.until(0, jSONArray.length());
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
        Iterator it = intRangeUntil.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
            if (!intProgressionIterator.hasNext) {
                break;
            }
            ErrorCode$EnumUnboxingLocalUtility.m(intProgressionIterator, jSONArray, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            if (((JSONObject) obj).has("dormantEvidence")) {
                arrayList3.add(obj);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList3, "|", null, null, new RomArchive$$ExternalSyntheticLambda2((byte) 16), 30);
        IntRange intRangeUntil2 = UnsignedKt.until(0, jSONArray2.length());
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil2));
        Iterator it2 = intRangeUntil2.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator2 = (IntProgressionIterator) it2;
            if (!intProgressionIterator2.hasNext) {
                break;
            }
            ErrorCode$EnumUnboxingLocalUtility.m(intProgressionIterator2, jSONArray2, arrayList4);
        }
        ArrayList arrayList5 = new ArrayList();
        int size2 = arrayList4.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList4.get(i2);
            i2++;
            if (((JSONObject) obj2).has("dormantEvidence")) {
                arrayList5.add(obj2);
            }
        }
        if (!strJoinToString$default.equals(CollectionsKt.joinToString$default(arrayList5, "|", null, null, new RomArchive$$ExternalSyntheticLambda2((byte) 17), 30))) {
            arrayList.add("dormantEvidence");
        }
        IntRange intRangeUntil3 = UnsignedKt.until(0, jSONArray2.length());
        ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil3));
        Iterator it3 = intRangeUntil3.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator3 = (IntProgressionIterator) it3;
            if (!intProgressionIterator3.hasNext) {
                break;
            }
            ErrorCode$EnumUnboxingLocalUtility.m(intProgressionIterator3, jSONArray2, arrayList6);
        }
        int iMapCapacity = MapsKt__MapsKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList6));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity >= 16 ? iMapCapacity : 16);
        int size3 = arrayList6.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList6.get(i3);
            i3++;
            linkedHashMap.put(Integer.valueOf(((JSONObject) obj3).getInt("id")), obj3);
        }
        int length = jSONArray.length();
        for (int i4 = 0; i4 < length; i4++) {
            JSONObject jSONObject3 = jSONArray.getJSONObject(i4);
            int i5 = jSONObject3.getInt("id");
            JSONObject jSONObject4 = (JSONObject) linkedHashMap.get(Integer.valueOf(i5));
            if (jSONObject4 != null) {
                if (!Intrinsics.areEqual(jSONObject3.optString("kind"), jSONObject4.optString("kind")) || jSONObject3.getBoolean("preCreated") != jSONObject4.getBoolean("preCreated") || jSONObject3.getBoolean("partial") != jSONObject4.getBoolean("partial") || jSONObject3.getBoolean("removing") != jSONObject4.getBoolean("removing") || !Intrinsics.areEqual(jSONObject3.optString("packageRetentionPolicy"), jSONObject4.optString("packageRetentionPolicy"))) {
                    arrayList.add("flags:user=" + i5);
                }
                if ((ArraysKt.toSet(new String[]{"DORMANT", "DORMANT_SECONDARY"}).contains(jSONObject3.optString("kind")) || ArraysKt.toSet(new String[]{"DORMANT", "DORMANT_SECONDARY"}).contains(jSONObject4.optString("kind"))) && !Intrinsics.areEqual(jSONObject3.optString("templateSha256"), jSONObject4.optString("templateSha256"))) {
                    arrayList.add("dormantTemplate:user=" + i5);
                }
                if (jSONObject3.has("protectedPackageIdentities") != jSONObject4.has("protectedPackageIdentities")) {
                    arrayList.add("packages:user=" + i5);
                } else if (jSONObject3.has("protectedPackageIdentities")) {
                    try {
                        objCreateFailure = protectedPackages(jSONObject3);
                    } catch (Throwable th) {
                        objCreateFailure = ResultKt.createFailure(th);
                    }
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = null;
                    }
                    Set set = (Set) objCreateFailure;
                    try {
                        objCreateFailure2 = protectedPackages(jSONObject4);
                    } catch (Throwable th2) {
                        objCreateFailure2 = ResultKt.createFailure(th2);
                    }
                    Set set2 = (Set) (objCreateFailure2 instanceof Result.Failure ? null : objCreateFailure2);
                    if (!Intrinsics.areEqual(set, set2)) {
                        int size4 = set != null ? set.size() : -1;
                        int size5 = set2 != null ? set2.size() : -1;
                        StringBuilder sbM = ObjectListKt$$ExternalSyntheticOutline0.m("packages:user=", i5, "(", size4, "->");
                        sbM.append(size5);
                        sbM.append(")");
                        arrayList.add(sbM.toString());
                    }
                }
                if (!Intrinsics.areEqual(jSONObject3.optString("sourcePackagesSha256"), jSONObject4.optString("sourcePackagesSha256"))) {
                    arrayList.add("sourcePackages:user=" + i5);
                }
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        List listListOf = arrayList;
        if (zIsEmpty) {
            listListOf = UnsignedKt.listOf("unknown");
        }
        return CollectionsKt.joinToString$default(listListOf, ",", null, null, null, 62);
    }

    public static String identity(JSONObject jSONObject) throws JSONException {
        jSONObject.getClass();
        JSONArray jSONArray = jSONObject.getJSONArray("users");
        IntRange intRangeUntil = UnsignedKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
        Iterator it = intRangeUntil.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
            if (!intProgressionIterator.hasNext) {
                String string = new JSONArray((Collection) arrayList).toString();
                string.getClass();
                return string;
            }
            JSONObject jSONObject2 = jSONArray.getJSONObject(intProgressionIterator.nextInt());
            arrayList.add(new JSONArray((Collection) UnsignedKt.listOf(Integer.valueOf(jSONObject2.getInt("id")), Long.valueOf(jSONObject2.getLong("serial")), jSONObject2.getString("type"), Integer.valueOf(jSONObject2.getInt("parent")))));
        }
    }

    public static boolean isStoppedSecondaryRow(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("id", -1);
        if (10 > iOptInt || iOptInt >= 995) {
            return false;
        }
        return (!STOPPED_SECONDARY_TYPES.contains(jSONObject.optString("type")) || jSONObject.optBoolean("running", true) || jSONObject.optBoolean("unlocked", true) || jSONObject.optBoolean("partial", true) || jSONObject.optBoolean("removing", true)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0084  */
    public static Set protectedPackages(JSONObject jSONObject) throws JSONException {
        if (!ArraysKt.toSet(new String[]{"all_private_v1", "data_apps_v1", "data_apps_user_v2"}).contains(jSONObject.getString("packageRetentionPolicy"))) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_RECEIPT_CHANGED");
            return null;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("protectedPackageIdentities");
        if (jSONArray.length() > 4096 || jSONArray.length() != jSONObject.getInt("protectedPackageCount")) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_RECEIPT_CHANGED");
            return null;
        }
        int i = 0;
        IntRange intRangeUntil = UnsignedKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
        Iterator it = intRangeUntil.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
            if (!intProgressionIterator.hasNext) {
                break;
            }
            arrayList.add(jSONArray.getString(intProgressionIterator.nextInt()));
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                String str = (String) obj;
                if (ErrorCode$EnumUnboxingLocalUtility.m$1(str, "[a-f0-9]{64}", str)) {
                }
            }
            if (CollectionsKt.distinct(arrayList).size() == arrayList.size()) {
                return CollectionsKt.toSet(arrayList);
            }
        } else if (CollectionsKt.distinct(arrayList).size() == arrayList.size()) {
            return CollectionsKt.toSet(arrayList);
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_RECEIPT_CHANGED");
        return null;
    }

    public static void requirePrivatePackageRow(JSONObject jSONObject, JSONObject jSONObject2, Set set) {
        if (jSONObject.getInt("id") != jSONObject2.getInt("id") || jSONObject.getLong("serial") != jSONObject2.getLong("serial")) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_IDENTITY_CHANGED");
            return;
        }
        if (!jSONObject.has("protectedPackageIdentities")) {
            if (Intrinsics.areEqual(jSONObject.getString("privatePackagesSha256"), jSONObject2.getString("privatePackagesSha256"))) {
                return;
            }
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_PACKAGE_STATE_CHANGED");
            return;
        }
        Set setProtectedPackages = protectedPackages(jSONObject);
        if (set == null) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_PACKAGE_METADATA_UNOBSERVED");
        } else {
            if (set.containsAll(setProtectedPackages)) {
                return;
            }
            Util$$ExternalSyntheticLambda2.m((Object) ObjectListKt$$ExternalSyntheticOutline0.m(jSONObject.getInt("id"), SetsKt.minus(setProtectedPackages, set).size(), "CMT_USERS_PACKAGE_IDENTITY_CHANGED user=", " missing="));
        }
    }

    public static void requireSameIdentity(JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        jSONObject2.getClass();
        if (!z && !identity(jSONObject).equals(identity(jSONObject2))) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_IDENTITY_CHANGED");
            return;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("users");
        JSONArray jSONArray2 = jSONObject2.getJSONArray("users");
        IntRange intRangeUntil = UnsignedKt.until(0, jSONArray2.length());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
        Iterator it = intRangeUntil.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
            if (!intProgressionIterator.hasNext) {
                break;
            } else {
                ErrorCode$EnumUnboxingLocalUtility.m(intProgressionIterator, jSONArray2, arrayList);
            }
        }
        int iMapCapacity = MapsKt__MapsKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            linkedHashMap.put(Integer.valueOf(((JSONObject) obj).getInt("id")), obj);
        }
        if (linkedHashMap.size() != jSONArray2.length()) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_IDENTITY_CHANGED");
            return;
        }
        IntRange intRangeUntil2 = UnsignedKt.until(0, jSONArray.length());
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil2));
        Iterator it2 = intRangeUntil2.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator2 = (IntProgressionIterator) it2;
            if (!intProgressionIterator2.hasNext) {
                break;
            } else {
                arrayList2.add(Integer.valueOf(jSONArray.getJSONObject(intProgressionIterator2.nextInt()).getInt("id")));
            }
        }
        Set set = CollectionsKt.toSet(arrayList2);
        Set setKeySet = linkedHashMap.keySet();
        if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
            Iterator it3 = setKeySet.iterator();
            while (it3.hasNext()) {
                if (!set.contains(Integer.valueOf(((Number) it3.next()).intValue()))) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_IDENTITY_CHANGED");
                    return;
                }
            }
        }
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObject3 = jSONArray.getJSONObject(i2);
            JSONObject jSONObject4 = (JSONObject) linkedHashMap.get(Integer.valueOf(jSONObject3.getInt("id")));
            if (jSONObject4 == null) {
                if (!z || !Intrinsics.areEqual(jSONObject3.optString("kind"), "STOPPED_SECONDARY") || !Intrinsics.areEqual(jSONObject3.optString("type"), "android.os.usertype.full.GUEST")) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_IDENTITY_CHANGED");
                    return;
                }
            } else if (jSONObject3.getLong("serial") != jSONObject4.getLong("serial") || !Intrinsics.areEqual(jSONObject3.getString("type"), jSONObject4.getString("type")) || jSONObject3.getInt("parent") != jSONObject4.getInt("parent")) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_IDENTITY_CHANGED");
                return;
            } else if (jSONObject3.has("systemSpace")) {
                SimUpgrade.requireIdentity(jSONObject3);
                SimUpgrade.requireIdentity(jSONObject4);
                if (!Intrinsics.areEqual(jSONObject3.getJSONObject("systemSpace").getString("storageSha256"), jSONObject4.getJSONObject("systemSpace").getString("storageSha256"))) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_SYSTEM_SPACE_STORAGE_CHANGED");
                    return;
                }
            } else {
                continue;
            }
        }
        JSONArray jSONArray3 = jSONObject.getJSONArray("extraClones");
        JSONArray jSONArray4 = jSONObject2.getJSONArray("extraClones");
        int length2 = jSONArray3.length();
        for (int i3 = 0; i3 < length2; i3++) {
            JSONObject jSONObject5 = jSONArray3.getJSONObject(i3);
            if (jSONObject5.has("metadataDirectorySha256")) {
                IntRange intRangeUntil3 = UnsignedKt.until(0, jSONArray4.length());
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil3));
                Iterator it4 = intRangeUntil3.iterator();
                while (true) {
                    IntProgressionIterator intProgressionIterator3 = (IntProgressionIterator) it4;
                    if (!intProgressionIterator3.hasNext) {
                        break;
                    } else {
                        ErrorCode$EnumUnboxingLocalUtility.m(intProgressionIterator3, jSONArray4, arrayList3);
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    if (((JSONObject) obj2).getInt("id") == jSONObject5.getInt("id")) {
                        arrayList4.add(obj2);
                    }
                }
                if (arrayList4.size() != 1 || !Intrinsics.areEqual(((JSONObject) CollectionsKt.single(arrayList4)).optString("metadataDirectorySha256"), jSONObject5.getString("metadataDirectorySha256"))) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_ORPHAN_METADATA_CHANGED");
                    return;
                }
            }
        }
    }

    public static ArrayList requiredUsers(JSONObject jSONObject) {
        jSONObject.getClass();
        JSONArray jSONArray = jSONObject.getJSONArray("users");
        int i = 0;
        IntRange intRangeUntil = UnsignedKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
        Iterator it = intRangeUntil.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
            if (!intProgressionIterator.hasNext) {
                break;
            }
            ErrorCode$EnumUnboxingLocalUtility.m(intProgressionIterator, jSONArray, arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (ArraysKt.toSet(new String[]{"PRIMARY", "ACTIVE"}).contains(((JSONObject) obj).getString("kind"))) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2));
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            arrayList3.add(Integer.valueOf(((JSONObject) obj2).getInt("id")));
        }
        return arrayList3;
    }

    public static String stable(JSONObject jSONObject) {
        jSONObject.getClass();
        JSONArray jSONArray = jSONObject.getJSONArray("users");
        String strIdentity = identity(jSONObject);
        JSONArray jSONArray2 = jSONObject.getJSONArray("users");
        int i = 0;
        IntRange intRangeUntil = UnsignedKt.until(0, jSONArray2.length());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
        Iterator it = intRangeUntil.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
            if (!intProgressionIterator.hasNext) {
                break;
            }
            ErrorCode$EnumUnboxingLocalUtility.m(intProgressionIterator, jSONArray2, arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((JSONObject) obj).has("protectedPackageIdentities")) {
                arrayList2.add(obj);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList2, "", null, null, new RomArchive$$ExternalSyntheticLambda2((byte) 18), 30);
        jSONArray.getClass();
        String strSystemSpaceBinding = systemSpaceBinding(jSONArray);
        IntRange intRangeUntil2 = UnsignedKt.until(0, jSONArray.length());
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil2));
        Iterator it2 = intRangeUntil2.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator2 = (IntProgressionIterator) it2;
            if (!intProgressionIterator2.hasNext) {
                break;
            }
            JSONObject jSONObject2 = jSONArray.getJSONObject(intProgressionIterator2.nextInt());
            arrayList3.add(new JSONArray((Collection) UnsignedKt.listOf(Boolean.valueOf(jSONObject2.getBoolean("preCreated")), jSONObject2.getString("sourcePackagesSha256"), Boolean.valueOf(jSONObject2.getBoolean("partial")), Boolean.valueOf(jSONObject2.getBoolean("removing")))));
        }
        JSONArray jSONArray3 = new JSONArray((Collection) arrayList3);
        JSONArray jSONArray4 = jSONObject.getJSONArray("extraClones");
        IntRange intRangeUntil3 = UnsignedKt.until(0, jSONArray.length());
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil3));
        Iterator it3 = intRangeUntil3.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator3 = (IntProgressionIterator) it3;
            if (!intProgressionIterator3.hasNext) {
                break;
            }
            ErrorCode$EnumUnboxingLocalUtility.m(intProgressionIterator3, jSONArray, arrayList4);
        }
        ArrayList arrayList5 = new ArrayList();
        int size2 = arrayList4.size();
        while (i < size2) {
            Object obj2 = arrayList4.get(i);
            i++;
            if (((JSONObject) obj2).has("dormantEvidence")) {
                arrayList5.add(obj2);
            }
        }
        return strIdentity + strJoinToString$default + strSystemSpaceBinding + "\n" + jSONArray3 + "\n" + jSONArray4 + CollectionsKt.joinToString$default(arrayList5, "", null, null, new RomArchive$$ExternalSyntheticLambda2((byte) 13), 30);
    }

    public static String structural(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray("users");
        int i = 0;
        IntRange intRangeUntil = UnsignedKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
        Iterator it = intRangeUntil.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
            if (!intProgressionIterator.hasNext) {
                break;
            }
            JSONObject jSONObject2 = jSONArray.getJSONObject(intProgressionIterator.nextInt());
            String strOptString = jSONObject2.optString("kind");
            boolean zContains = ArraysKt.toSet(new String[]{"DORMANT", "DORMANT_SECONDARY", "PRESERVED_SYSTEM_SPACE"}).contains(strOptString);
            ListBuilder listBuilderCreateListBuilder = UnsignedKt.createListBuilder();
            listBuilderCreateListBuilder.add(Integer.valueOf(jSONObject2.getInt("id")));
            listBuilderCreateListBuilder.add(strOptString);
            listBuilderCreateListBuilder.add(Boolean.valueOf(jSONObject2.getBoolean("preCreated")));
            listBuilderCreateListBuilder.add(Boolean.valueOf(jSONObject2.getBoolean("partial")));
            listBuilderCreateListBuilder.add(Boolean.valueOf(jSONObject2.getBoolean("removing")));
            listBuilderCreateListBuilder.add(jSONObject2.optString("packageRetentionPolicy"));
            if (zContains) {
                listBuilderCreateListBuilder.add(jSONObject2.getString("sourcePackagesSha256"));
                listBuilderCreateListBuilder.add(jSONObject2.optString("templateSha256"));
                if (jSONObject2.has("protectedPackageIdentities")) {
                    listBuilderCreateListBuilder.add(new JSONArray((Collection) CollectionsKt.sorted(protectedPackages(jSONObject2))));
                }
            }
            arrayList.add(new JSONArray((Collection) UnsignedKt.build(listBuilderCreateListBuilder)));
        }
        JSONArray jSONArray2 = new JSONArray((Collection) arrayList);
        String strIdentity = identity(jSONObject);
        String strSystemSpaceBinding = systemSpaceBinding(jSONArray);
        JSONArray jSONArray3 = jSONObject.getJSONArray("extraClones");
        IntRange intRangeUntil2 = UnsignedKt.until(0, jSONArray.length());
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil2));
        Iterator it2 = intRangeUntil2.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator2 = (IntProgressionIterator) it2;
            if (!intProgressionIterator2.hasNext) {
                break;
            }
            ErrorCode$EnumUnboxingLocalUtility.m(intProgressionIterator2, jSONArray, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            if (((JSONObject) obj).has("dormantEvidence")) {
                arrayList3.add(obj);
            }
        }
        return strIdentity + strSystemSpaceBinding + "\n" + jSONArray2 + "\n" + jSONArray3 + CollectionsKt.joinToString$default(arrayList3, "", null, null, new RomArchive$$ExternalSyntheticLambda2((byte) 14), 30);
    }

    public static String systemSpaceBinding(JSONArray jSONArray) {
        int i = 0;
        IntRange intRangeUntil = UnsignedKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
        Iterator it = intRangeUntil.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
            if (!intProgressionIterator.hasNext) {
                break;
            }
            ErrorCode$EnumUnboxingLocalUtility.m(intProgressionIterator, jSONArray, arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((JSONObject) obj).has("systemSpace")) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList2, "", null, null, new RomArchive$$ExternalSyntheticLambda2((byte) 15), 30);
    }
}
