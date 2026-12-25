package com.xuannguyen.cmtoppo.core;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeepUserAcceptance {
    public static final List regular = UnsignedKt.listOf((Object[]) new String[]{"identity", "packages", "de", "ce", "canary", "existing_key"});
    public static final List dormant = UnsignedKt.listOf((Object[]) new String[]{"identity", "packages", "template"});

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static List checks(String str) {
        switch (str.hashCode()) {
            case -1734468607:
                if (str.equals("DORMANT")) {
                    return dormant;
                }
                break;
            case -1607644522:
                if (str.equals("DORMANT_SECONDARY")) {
                    return UnsignedKt.listOf((Object[]) new String[]{"identity", "packages", "de", "dormant_state"});
                }
                break;
            case -1071307454:
                if (str.equals("STOPPED_SECONDARY")) {
                    return UnsignedKt.listOf("identity");
                }
                break;
            case 774947901:
                if (str.equals("PRESERVED_SYSTEM_SPACE")) {
                    return UnsignedKt.listOf((Object[]) new String[]{"identity", "packages", "storage_shape", "ce", "existing_key"});
                }
                break;
        }
        return regular;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v3, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
    public static JSONArray normalize(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        ?? arrayList;
        int i;
        boolean z;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        JSONArray jSONArray = jSONObject.getJSONObject("snapshot").getJSONArray("users");
        if (jSONObject2 != null) {
            List listListOf = UnsignedKt.listOf((Object[]) new String[]{"session", "profileSha256", "contractSha256", "planSha256", "probeApkSha256"});
            if (!listListOf.isEmpty()) {
                Iterator it = listListOf.iterator();
                while (true) {
                    if (it.hasNext()) {
                        String str = (String) it.next();
                        if (!Intrinsics.areEqual(jSONObject2.optString(str), jSONObject.getString(str))) {
                            jSONArrayOptJSONArray = null;
                        }
                    }
                }
            }
            jSONArrayOptJSONArray = jSONObject2.optJSONArray("rows");
        } else {
            jSONArrayOptJSONArray = null;
        }
        boolean z2 = false;
        if (jSONArrayOptJSONArray != null) {
            IntRange intRangeUntil = UnsignedKt.until(0, jSONArrayOptJSONArray.length());
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
            Iterator it2 = intRangeUntil.iterator();
            while (true) {
                IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it2;
                if (!intProgressionIterator.hasNext) {
                    break;
                }
                ErrorCode$EnumUnboxingLocalUtility.m(intProgressionIterator, jSONArrayOptJSONArray, (ArrayList) arrayList);
            }
        } else {
            arrayList = 0;
        }
        if (arrayList == 0) {
            arrayList = EmptyList.INSTANCE;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList));
        Iterator it3 = arrayList.iterator();
        while (true) {
            i = -1;
            if (!it3.hasNext()) {
                break;
            }
            arrayList2.add(Integer.valueOf(((JSONObject) it3.next()).optInt("id", -1)));
        }
        IntRange intRangeUntil2 = UnsignedKt.until(0, jSONArray.length());
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil2));
        Iterator it4 = intRangeUntil2.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator2 = (IntProgressionIterator) it4;
            if (!intProgressionIterator2.hasNext) {
                break;
            }
            arrayList3.add(Integer.valueOf(jSONArray.getJSONObject(intProgressionIterator2.nextInt()).getInt("id")));
        }
        boolean z3 = (arrayList.isEmpty() || (arrayList2.equals(arrayList3) && CollectionsKt.distinct(arrayList2).size() == arrayList2.size())) ? false : true;
        IntRange intRangeUntil3 = UnsignedKt.until(0, jSONArray.length());
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil3));
        Iterator it5 = intRangeUntil3.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator3 = (IntProgressionIterator) it5;
            if (!intProgressionIterator3.hasNext) {
                return new JSONArray((Collection) arrayList4);
            }
            JSONObject jSONObject3 = jSONArray.getJSONObject(intProgressionIterator3.nextInt());
            Iterator it6 = arrayList.iterator();
            boolean z4 = z2;
            Object obj = null;
            while (true) {
                if (!it6.hasNext()) {
                    if (!z4) {
                        break;
                    }
                    break;
                }
                Object next = it6.next();
                if (((JSONObject) next).optInt("id", i) == jSONObject3.getInt("id")) {
                    if (!z4) {
                        obj = next;
                        z4 = true;
                    }
                }
                obj = null;
                break;
            }
            JSONObject jSONObject4 = (JSONObject) obj;
            String string = jSONObject3.getString("kind");
            JSONObject jSONObject5 = new JSONObject();
            Iterator it7 = it5;
            boolean z5 = z3 || !(jSONObject4 == null || (jSONObject4.optLong("serial", -1L) == jSONObject3.getLong("serial") && Intrinsics.areEqual(jSONObject4.optString("kind"), string)));
            string.getClass();
            for (String str2 : checks(string)) {
                String str3 = "FAILED";
                if (z5) {
                    z = z3;
                } else {
                    if (jSONObject4 == null || (jSONObjectOptJSONObject = jSONObject4.optJSONObject("checks")) == null || (strOptString = jSONObjectOptJSONObject.optString(str2)) == null) {
                        z = z3;
                    } else {
                        z = z3;
                        str3 = ArraysKt.toSet(new String[]{"PASSED", "FAILED"}).contains(strOptString) ? strOptString : null;
                        if (str3 == null) {
                        }
                    }
                    str3 = "UNOBSERVED";
                }
                jSONObject5.put(str2, str3);
                z3 = z;
            }
            arrayList4.add(new JSONObject().put("id", jSONObject3.getInt("id")).put("serial", jSONObject3.getLong("serial")).put("kind", string).put("checks", jSONObject5));
            it5 = it7;
            z3 = z3;
            z2 = false;
            i = -1;
        }
    }

    public static String state(JSONArray jSONArray) throws JSONException {
        if (jSONArray.length() != 0) {
            int i = 0;
            IntRange intRangeUntil = UnsignedKt.until(0, jSONArray.length());
            ArrayList arrayList = new ArrayList();
            Iterator it = intRangeUntil.iterator();
            while (true) {
                IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
                if (!intProgressionIterator.hasNext) {
                    break;
                }
                JSONObject jSONObject = jSONArray.getJSONObject(intProgressionIterator.nextInt());
                String string = jSONObject.getString("kind");
                string.getClass();
                List listChecks = checks(string);
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listChecks));
                Iterator it2 = listChecks.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(jSONObject.getJSONObject("checks").optString((String) it2.next(), "UNOBSERVED"));
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList2, arrayList);
            }
            if (arrayList.contains("FAILED")) {
                return "FAILED";
            }
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (!Intrinsics.areEqual((String) obj, "PASSED")) {
                    }
                }
            }
            return "PASSED";
        }
        return "UNOBSERVED";
    }
}
