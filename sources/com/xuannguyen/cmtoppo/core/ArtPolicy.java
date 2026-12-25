package com.xuannguyen.cmtoppo.core;

import com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda3;
import com.xuannguyen.cmtoppo.UiTextKt$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.LinesSequence;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.sequences.ConstrainedOnceSequence;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ArtPolicy {
    public static final SynchronizedLazyImpl glo16UprobestatsAnchors$delegate = new SynchronizedLazyImpl(new MainViewModel$$ExternalSyntheticLambda3((byte) 15));

    public static void admit(JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        JSONArray jSONArray;
        Object obj;
        boolean z2 = z;
        jSONObject.getClass();
        jSONObject2.getClass();
        validate(jSONObject);
        if (jSONObject2.getInt("sdk") != jSONObject.getInt(z2 ? "targetSdk" : "sourceSdk")) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_ART_SDK_UNSUPPORTED");
            return;
        }
        if (!jSONObject2.getBoolean("apexReady") || !jSONObject2.getBoolean("namespaceReady")) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_ART_APEX_NAMESPACE_UNREADY");
            return;
        }
        if (!jSONObject2.getBoolean("noStagedUpdates")) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_ART_STAGED_UPDATE");
            return;
        }
        if (!z2 && (!Intrinsics.areEqual(jSONObject2.getString("preRebootJob"), "IDLE") || jSONObject2.getBoolean("preRebootMount"))) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_ART_FOREIGN_JOB");
            return;
        }
        JSONArray jSONArrayModules = modules(jSONObject, z2);
        IntRange intRangeUntil = UnsignedKt.until(0, jSONArrayModules.length());
        int iMapCapacity = MapsKt__MapsKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        Iterator it = intRangeUntil.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
            if (!intProgressionIterator.hasNext) {
                break;
            }
            JSONObject jSONObject3 = jSONArrayModules.getJSONObject(intProgressionIterator.nextInt());
            linkedHashMap.put(jSONObject3.getString("name"), jSONObject3);
        }
        JSONArray jSONArray2 = jSONObject2.getJSONArray("modules");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = jSONArray2.length();
        int i = 0;
        while (i < length) {
            JSONObject jSONObject4 = jSONArray2.getJSONObject(i);
            String string = jSONObject4.getString("name");
            string.getClass();
            if (!linkedHashSet.add(string)) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_ART_DUPLICATE_MODULE");
                return;
            }
            JSONObject jSONObject5 = (JSONObject) linkedHashMap.get(string);
            if (jSONObject5 != null) {
                List listSourceTrustCandidates = sourceTrustCandidates(jSONObject, z2, string, jSONObject5);
                if (!listSourceTrustCandidates.isEmpty()) {
                    Iterator it2 = listSourceTrustCandidates.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (sameTrust(jSONObject4, (JSONObject) it2.next())) {
                                if (jSONObject4.getBoolean("mounted") && jSONObject4.getBoolean("pmVerified")) {
                                    jSONArray = jSONArray2;
                                    if (jSONObject4.getInt("minSdk") <= jSONObject.getInt("targetSdk")) {
                                        if (!z2 && jSONObject.getInt("schema") == 3 && jSONObject4.getBoolean("updated")) {
                                            JSONArray jSONArrayModules2 = modules(jSONObject, true);
                                            IntRange intRangeUntil2 = UnsignedKt.until(0, jSONArrayModules2.length());
                                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil2));
                                            Iterator it3 = intRangeUntil2.iterator();
                                            while (true) {
                                                IntProgressionIterator intProgressionIterator2 = (IntProgressionIterator) it3;
                                                if (!intProgressionIterator2.hasNext) {
                                                    break;
                                                } else {
                                                    ErrorCode$EnumUnboxingLocalUtility.m(intProgressionIterator2, jSONArrayModules2, arrayList);
                                                }
                                            }
                                            int size = arrayList.size();
                                            int i2 = 0;
                                            boolean z3 = false;
                                            Object obj2 = null;
                                            while (true) {
                                                if (i2 >= size) {
                                                    if (!z3) {
                                                        break;
                                                    }
                                                    obj = obj2;
                                                    break;
                                                } else {
                                                    Object obj3 = arrayList.get(i2);
                                                    i2++;
                                                    arrayList = arrayList;
                                                    if (Intrinsics.areEqual(((JSONObject) obj3).getString("name"), string)) {
                                                        if (!z3) {
                                                            obj2 = obj3;
                                                            z3 = true;
                                                        }
                                                    }
                                                }
                                                obj = null;
                                                break;
                                            }
                                            JSONObject jSONObject6 = (JSONObject) obj;
                                            if (jSONObject.getInt("sourceSdk") > jSONObject.getInt("targetSdk")) {
                                                Util$$ExternalSyntheticLambda2.m$1("CMT_ART_UPDATED_MODULE_CANNOT_CROSS_REGION");
                                                return;
                                            } else if (jSONObject6 != null && Intrinsics.areEqual(jSONObject4.getString("publicKeySha256"), jSONObject6.getString("publicKeySha256")) && !sameTrust(jSONObject4, jSONObject6)) {
                                                Util$$ExternalSyntheticLambda2.m$1("CMT_ART_UPDATED_MODULE_CANNOT_CROSS_REGION");
                                                return;
                                            }
                                        }
                                        if (!z || jSONObject4.getLong("version") >= jSONObject5.getLong("factoryVersion")) {
                                            break;
                                        }
                                        Util$$ExternalSyntheticLambda2.m$1("CMT_ART_TARGET_MODULE_OLDER");
                                        return;
                                    }
                                }
                                Util$$ExternalSyntheticLambda2.m$1("CMT_ART_MODULE_INCOMPATIBLE");
                                return;
                            }
                            z2 = z;
                        }
                    }
                }
                Util$$ExternalSyntheticLambda2.m$1("CMT_ART_MODULE_TRUST_MISMATCH");
                return;
            }
            if (jSONObject.getInt("schema") != 2 || jSONObject4.getBoolean("updated") || z2) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_ART_UNKNOWN_TARGET_MODULE");
                return;
            }
            jSONArray = jSONArray2;
            i++;
            z2 = z;
            jSONArray2 = jSONArray;
        }
        if (linkedHashSet.contains("com.android.art")) {
            if (z || jSONObject.getInt("schema") == 3) {
                Set set = ArraysKt.toSet(new String[]{"com.android.art", "com.android.runtime", "com.android.i18n", "com.android.conscrypt"});
                if ((set instanceof Collection) && set.isEmpty()) {
                    return;
                }
                Iterator it4 = set.iterator();
                while (it4.hasNext()) {
                    if (linkedHashSet.contains((String) it4.next())) {
                    }
                }
                return;
            }
            return;
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_ART_MODULE_MISSING");
    }

    public static String canonical(Object obj) {
        if (obj instanceof JSONObject) {
            Iterator<String> itKeys = ((JSONObject) obj).keys();
            itKeys.getClass();
            LinesSequence linesSequenceSorted = SequencesKt.sorted(SequencesKt.asSequence(itKeys));
            ArtPolicy$$ExternalSyntheticLambda4 artPolicy$$ExternalSyntheticLambda4 = new ArtPolicy$$ExternalSyntheticLambda4((byte) 0);
            artPolicy$$ExternalSyntheticLambda4.f$0 = obj;
            VarHandle.storeStoreFence();
            return SequencesKt.joinToString$default(linesSequenceSorted, ",", artPolicy$$ExternalSyntheticLambda4, 24);
        }
        if (obj instanceof JSONArray) {
            IntRange intRangeUntil = UnsignedKt.until(0, ((JSONArray) obj).length());
            ArtPolicy$$ExternalSyntheticLambda4 artPolicy$$ExternalSyntheticLambda5 = new ArtPolicy$$ExternalSyntheticLambda4((byte) 2);
            artPolicy$$ExternalSyntheticLambda5.f$0 = obj;
            VarHandle.storeStoreFence();
            return CollectionsKt.joinToString$default(intRangeUntil, ",", "[", "]", artPolicy$$ExternalSyntheticLambda5, 24);
        }
        if (obj == null || obj.equals(JSONObject.NULL)) {
            return "null";
        }
        if (!(obj instanceof String)) {
            return obj.toString();
        }
        String strQuote = JSONObject.quote((String) obj);
        strQuote.getClass();
        return strQuote;
    }

    public static String jobState(int i, String str) {
        List listListOf;
        str.getClass();
        Set set = SequencesKt.toSet(new FilteringSequence(SequencesKt.map(StringsKt.lineSequence(str), new UiTextKt$$ExternalSyntheticLambda0((byte) 15)), true, new UiTextKt$$ExternalSyntheticLambda0((byte) 16)));
        if (i == 23 && set.equals(ArraysKt.toSet(new String[]{"Could not find job 27873781 in package android / user 0", "unknown(1000/jid27873781)"}))) {
            return "IDLE";
        }
        if (i == 0 && str.length() > 0) {
            Pattern patternCompile = Pattern.compile("\\s+");
            patternCompile.getClass();
            Matcher matcher = patternCompile.matcher(str);
            if (matcher.find()) {
                ArrayList arrayList = new ArrayList(10);
                int iEnd = 0;
                do {
                    arrayList.add(str.subSequence(iEnd, matcher.start()).toString());
                    iEnd = matcher.end();
                } while (matcher.find());
                arrayList.add(str.subSequence(iEnd, str.length()).toString());
                listListOf = arrayList;
            } else {
                listListOf = UnsignedKt.listOf(str.toString());
            }
            if (listListOf.isEmpty()) {
                return "BUSY";
            }
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                if (ArraysKt.toSet(new String[]{"pending", "active", "user-stopped", "backing-up", "no-component", "ready", "waiting"}).contains((String) it.next())) {
                }
            }
            return "BUSY";
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_ART_JOB_STATE_UNKNOWN");
        return null;
    }

    public static JSONArray modules(JSONObject jSONObject, boolean z) {
        String str;
        jSONObject.getClass();
        if (jSONObject.getInt("schema") == 2) {
            str = "modules";
        } else {
            str = z ? "targetModules" : "sourceModules";
        }
        return jSONObject.getJSONArray(str);
    }

    public static JSONObject observation(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        Object objCreateFailure;
        jSONObject3.getClass();
        boolean z = true;
        JSONObject jSONObjectPut = new JSONObject().put("schema", 1).put("mode", "target_boot").put("cohort", jSONObject.getString("cohort")).put("optimization", "OPTIMIZATION_PENDING");
        JSONArray jSONArray = jSONObject.getJSONArray("requiredPackages");
        try {
            admit(jSONObject, jSONObject2, true);
            if (!jSONObject2.getBoolean("bootCompleted") || !Intrinsics.areEqual(jSONObject2.getString("artBoot"), "stopped") || !jSONObject2.getBoolean("serviceReady")) {
                throw new IllegalStateException("CMT_ART_BOOT_UNREADY");
            }
            if (Intrinsics.areEqual(jSONObject.getString("odsign"), "required") && !Intrinsics.areEqual(jSONObject2.getString("odsign"), "PASSED")) {
                throw new IllegalStateException("CMT_ART_ODSIGN_UNREADY");
            }
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                if (!Intrinsics.areEqual(jSONObject3.optString(jSONArray.getString(i)), "PASSED")) {
                    throw new IllegalStateException("CMT_ART_REQUIRED_PACKAGE_UNOBSERVED");
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Throwable thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure);
            String message = thM691exceptionOrNullimpl != null ? thM691exceptionOrNullimpl.getMessage() : null;
            String str = "FAILED";
            if (!CollectionsKt.contains(ArraysKt.toSet(new String[]{"CMT_ART_MODULE_TRUST_MISMATCH", "CMT_ART_MODULE_INCOMPATIBLE", "CMT_ART_TARGET_MODULE_OLDER", "CMT_ART_DUPLICATE_MODULE"}), message) && !Intrinsics.areEqual(jSONObject2.optString("odsign"), "FAILED")) {
                Iterator<String> itKeys = jSONObject3.keys();
                itKeys.getClass();
                Iterator it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys)).iterator();
                do {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                } while (!Intrinsics.areEqual(jSONObject3.optString((String) it.next()), "FAILED"));
            }
            if (!(objCreateFailure instanceof Result.Failure)) {
                str = "ART_BOOT_READY";
            } else if (!z) {
                str = "UNOBSERVED";
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("outcome", str);
            if (message == null) {
                message = "";
            }
            JSONObject jSONObjectPut3 = jSONObjectPut2.put("reason", message).put("requiredPackages", jSONObject3);
            jSONObjectPut3.getClass();
            return jSONObjectPut3;
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
    }

    public static String packageState(String str, String str2) {
        str2.getClass();
        if (!StringsKt__StringsJVMKt.startsWith(str2, "[" + str + "]\n", false)) {
            return "UNOBSERVED";
        }
        List list = SequencesKt.toList(SequencesKt.map(Regex.findAll$default(new Regex("\\[status=([^]\\s]+)]"), str2), new UiTextKt$$ExternalSyntheticLambda0((byte) 17)));
        if (list.contains("error")) {
            return "FAILED";
        }
        if (list.isEmpty()) {
            return "UNOBSERVED";
        }
        if (list.isEmpty()) {
            return "PASSED";
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!ArraysKt.toSet(new String[]{"verify", "speed", "speed-profile", "run-from-apk", "run-from-apk-fallback", "run-from-vdex"}).contains((String) it.next())) {
                return "UNOBSERVED";
            }
        }
        return "PASSED";
    }

    public static void requireReceipt(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        for (String str : UnsignedKt.listOf((Object[]) new String[]{"session", "profileSha256", "contractSha256", "planSha256", "imageGraphSha256", "probeApkSha256"})) {
            if (!Intrinsics.areEqual(jSONObject.getString(str), jSONObject2.getString(str))) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_ART_RECEIPT_BINDING");
                return;
            }
        }
        if (Intrinsics.areEqual(jSONObject.getString("outcome"), "DEFERRED_TO_TARGET_BOOT")) {
            String string = jSONObject.getString("factsSha256");
            JSONObject jSONObject4 = new JSONObject(jSONObject3.toString());
            jSONObject4.remove("diagnostics");
            jSONObject4.remove("observedAt");
            byte[] bytes = canonical(jSONObject4).getBytes(Charsets.UTF_8);
            bytes.getClass();
            if (Intrinsics.areEqual(string, RomProfileKt.sha256(bytes))) {
                return;
            }
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_ART_FACTS_CHANGED");
    }

    public static boolean sameTrust(JSONObject jSONObject, JSONObject jSONObject2) {
        List<String> listListOf = UnsignedKt.listOf((Object[]) new String[]{"package", "publicKeySha256", "signerSha256"});
        if (listListOf.isEmpty()) {
            return true;
        }
        for (String str : listListOf) {
            if (!Intrinsics.areEqual(jSONObject.getString(str), jSONObject2.getString(str))) {
                return false;
            }
        }
        return true;
    }

    public static List sourceTrustCandidates(JSONObject jSONObject, boolean z, String str, JSONObject jSONObject2) {
        Object obj;
        jSONObject.getClass();
        String strOptString = null;
        if (!z && jSONObject.getInt("schema") == 3 && jSONObject.getInt("sourceSdk") == 36 && str.equals("com.android.uprobestats")) {
            int i = 0;
            JSONArray jSONArrayModules = modules(jSONObject, false);
            IntRange intRangeUntil = UnsignedKt.until(0, jSONArrayModules.length());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
            Iterator it = intRangeUntil.iterator();
            while (true) {
                IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
                if (!intProgressionIterator.hasNext) {
                    break;
                }
                ErrorCode$EnumUnboxingLocalUtility.m(intProgressionIterator, jSONArrayModules, arrayList);
            }
            int size = arrayList.size();
            do {
                if (i >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i);
                i++;
            } while (!Intrinsics.areEqual(((JSONObject) obj).getString("name"), "com.android.art"));
            JSONObject jSONObject3 = (JSONObject) obj;
            if (jSONObject3 != null) {
                strOptString = jSONObject3.optString("package");
            }
        }
        if (Intrinsics.areEqual(strOptString, "com.google.android.art")) {
            SynchronizedLazyImpl synchronizedLazyImpl = glo16UprobestatsAnchors$delegate;
            List<JSONObject> list = (List) synchronizedLazyImpl.getValue();
            if (list == null || !list.isEmpty()) {
                for (JSONObject jSONObject4 : list) {
                    jSONObject4.getClass();
                    if (sameTrust(jSONObject2, jSONObject4)) {
                        List listListOf = UnsignedKt.listOf(jSONObject2);
                        List list2 = (List) synchronizedLazyImpl.getValue();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : list2) {
                            JSONObject jSONObject5 = (JSONObject) obj2;
                            jSONObject5.getClass();
                            if (!sameTrust(jSONObject2, jSONObject5)) {
                                arrayList2.add(obj2);
                            }
                        }
                        return CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList2);
                    }
                }
            }
        }
        return UnsignedKt.listOf(jSONObject2);
    }

    public static void validate(JSONObject jSONObject) {
        int i;
        jSONObject.getClass();
        int i2 = jSONObject.getInt("schema");
        if (2 > i2 || i2 >= 4 || !Intrinsics.areEqual(jSONObject.getString("mode"), "target_boot")) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return;
        }
        String string = jSONObject.getString("cohort");
        if (!ErrorCode$EnumUnboxingLocalUtility.m$1(string, "[a-z0-9_]{1,80}", string)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return;
        }
        int i3 = jSONObject.getInt("sourceSdk");
        if (35 > i3 || i3 >= 38 || 35 > (i = jSONObject.getInt("targetSdk")) || i >= 38) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return;
        }
        if (jSONObject.getInt("timeoutSeconds") != 1800 || jSONObject.getInt("cleanupSeconds") != 90) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return;
        }
        if (!ArraysKt.toSet(new String[]{"required", "not_applicable"}).contains(jSONObject.getString("odsign"))) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("targetSnapshot");
        if (!Intrinsics.areEqual(jSONObject2.getString("adapter"), "oem_snapshot_v1")) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return;
        }
        Iterator it = UnsignedKt.listOf((Object[]) new String[]{"librarySha256", "cppSha256"}).iterator();
        while (it.hasNext()) {
            String string2 = jSONObject2.getString((String) it.next());
            if (!ErrorCode$EnumUnboxingLocalUtility.m$1(string2, "[a-f0-9]{64}", string2)) {
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                return;
            }
        }
        Iterator it2 = (jSONObject.getInt("schema") == 2 ? UnsignedKt.listOf(jSONObject.getJSONArray("modules")) : UnsignedKt.listOf((Object[]) new JSONArray[]{jSONObject.getJSONArray("sourceModules"), jSONObject.getJSONArray("targetModules")})).iterator();
        while (true) {
            int i4 = 0;
            if (it2.hasNext()) {
                JSONArray jSONArray = (JSONArray) it2.next();
                int length = jSONArray.length();
                if (1 > length || length >= 129) {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    return;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int length2 = jSONArray.length();
                while (true) {
                    if (i4 < length2) {
                        JSONObject jSONObject3 = jSONArray.getJSONObject(i4);
                        String string3 = jSONObject3.getString("name");
                        string3.getClass();
                        if (!linkedHashSet.add(string3)) {
                            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                            return;
                        }
                        Iterator it3 = UnsignedKt.listOf((Object[]) new String[]{"name", "package"}).iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                String string4 = jSONObject3.getString((String) it3.next());
                                if (!ErrorCode$EnumUnboxingLocalUtility.m$1(string4, "[A-Za-z0-9_.]+", string4)) {
                                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                    return;
                                }
                            }
                        }
                        Iterator it4 = UnsignedKt.listOf((Object[]) new String[]{"publicKeySha256", "signerSha256"}).iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                String string5 = jSONObject3.getString((String) it4.next());
                                if (!ErrorCode$EnumUnboxingLocalUtility.m$1(string5, "[a-f0-9]{64}", string5)) {
                                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                    return;
                                }
                            }
                        }
                        if (jSONObject3.getLong("factoryVersion") <= 0) {
                            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                            return;
                        }
                        i4++;
                    } else {
                        Set set = ArraysKt.toSet(new String[]{"com.android.art", "com.android.runtime", "com.android.i18n", "com.android.conscrypt"});
                        if (!(set instanceof Collection) || !set.isEmpty()) {
                            Iterator it5 = set.iterator();
                            while (it5.hasNext()) {
                                if (!linkedHashSet.contains((String) it5.next())) {
                                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                    return;
                                }
                            }
                        }
                    }
                }
            } else {
                JSONArray jSONArray2 = jSONObject.getJSONArray("requiredPackages");
                if (jSONArray2.length() > 32) {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    return;
                }
                IntRange intRangeUntil = UnsignedKt.until(0, jSONArray2.length());
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
                Iterator it6 = intRangeUntil.iterator();
                while (true) {
                    IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it6;
                    if (!intProgressionIterator.hasNext) {
                        if (CollectionsKt.distinct(arrayList).size() == jSONArray2.length()) {
                            return;
                        }
                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                        return;
                    } else {
                        String string6 = jSONArray2.getString(intProgressionIterator.nextInt());
                        string6.getClass();
                        if (!ErrorCode$EnumUnboxingLocalUtility.m726m("[A-Za-z0-9_.]+", string6)) {
                            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                            return;
                        }
                        arrayList.add(string6);
                    }
                }
            }
        }
    }
}
