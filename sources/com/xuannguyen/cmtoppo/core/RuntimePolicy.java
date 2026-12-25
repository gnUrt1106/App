package com.xuannguyen.cmtoppo.core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.sequences.ConstrainedOnceSequence;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RuntimePolicy {
    public static final Set DIAGNOSTICS = ArraysKt.toSet(new String[]{"identity", "libraries", "partitions", "storage", "network", "snapshot", "engine"});
    public final int apiConnectMs;
    public final int apiReadMs;
    public final int connectMs;
    public final int diagnosticBytes;
    public final List diagnostics;
    public final int downloadConnections;
    public final int downloadRetries;
    public final boolean factoryIdentityFromApp;
    public final JSONObject json;
    public final JSONObject messages;
    public final int readMs;
    public final int retryDelayMs;
    public final long rootAttemptTimeoutMs;
    public final long rootMinUptimeSeconds;
    public final long rootSettleSeconds;
    public final long rootTimeoutMs;

    public RuntimePolicy(String str, JSONObject jSONObject) throws JSONException {
        List list;
        int length;
        this.json = jSONObject;
        this.factoryIdentityFromApp = jSONObject.optBoolean("factoryIdentityFromApp", false);
        this.connectMs = number("connectMs", 30000, new IntRange(1000, 30000, 1));
        this.readMs = number("readMs", 60000, new IntRange(5000, 120000, 1));
        this.apiConnectMs = number("apiConnectMs", 15000, new IntRange(1000, 30000, 1));
        this.apiReadMs = number("apiReadMs", 30000, new IntRange(5000, 60000, 1));
        this.downloadConnections = number("downloadConnections", 4, new IntRange(1, 4, 1));
        this.retryDelayMs = number("retryDelayMs", 2000, new IntRange(1000, 30000, 1));
        this.downloadRetries = number("downloadRetries", 3, new IntRange(0, 5, 1));
        int iNumber = number("rootTimeoutSeconds", 600, new IntRange(60, 1200, 1));
        long j = ((long) (iNumber > 600 ? 600 : iNumber)) * 1000;
        this.rootTimeoutMs = j;
        long jNumber = number("rootSettleSeconds", 0, new IntRange(0, 100, 1));
        this.rootSettleSeconds = jNumber;
        this.rootAttemptTimeoutMs = (jNumber * 1000) + j;
        this.rootMinUptimeSeconds = number("rootMinUptimeSeconds", str.equals("find_x10_pro_max") ? 300 : 40, new IntRange(40, 600, 1));
        this.diagnosticBytes = number("diagnosticBytes", 32768, new IntRange(1024, 65536, 1));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("diagnostics");
        Set set = DIAGNOSTICS;
        if (jSONArrayOptJSONArray != null) {
            int size = set.size();
            int length2 = jSONArrayOptJSONArray.length();
            if (1 > length2 || length2 > size) {
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                throw null;
            }
            IntRange intRangeUntil = UnsignedKt.until(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
            Iterator it = intRangeUntil.iterator();
            while (true) {
                IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
                if (!intProgressionIterator.hasNext) {
                    int size2 = CollectionsKt.distinct(arrayList).size();
                    int size3 = arrayList.size();
                    list = arrayList;
                    if (size2 == size3) {
                        break;
                    }
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    throw null;
                }
                String string = jSONArrayOptJSONArray.getString(intProgressionIterator.nextInt());
                if (!set.contains(string)) {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    throw null;
                }
                arrayList.add(string);
            }
        } else {
            list = CollectionsKt.toList(set);
        }
        this.diagnostics = list;
        JSONObject jSONObjectOptJSONObject = this.json.optJSONObject("messages");
        this.messages = jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
        if (this.json.has("rootSettleSeconds") && (!(this.json.get("rootSettleSeconds") instanceof Number) || !str.equals("find_x10") || this.rootSettleSeconds != 100)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            throw null;
        }
        if (this.json.has("rootMinUptimeSeconds") && !(this.json.get("rootMinUptimeSeconds") instanceof Number)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            throw null;
        }
        if (this.json.has("factoryIdentityFromApp") && !(this.json.get("factoryIdentityFromApp") instanceof Boolean)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            throw null;
        }
        if (this.factoryIdentityFromApp && !str.equals("find_x9_ultra")) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            throw null;
        }
        Iterator<String> itKeys = this.json.keys();
        itKeys.getClass();
        Iterator it2 = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys)).iterator();
        while (it2.hasNext()) {
            if (!ArraysKt.toSet(new String[]{"connectMs", "readMs", "apiConnectMs", "apiReadMs", "downloadConnections", "retryDelayMs", "downloadRetries", "rootTimeoutSeconds", "rootSettleSeconds", "rootMinUptimeSeconds", "diagnosticBytes", "diagnostics", "messages", "factoryIdentityFromApp"}).contains((String) it2.next())) {
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                throw null;
            }
        }
        if (this.messages.length() > 32) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            throw null;
        }
        Iterator<String> itKeys2 = this.messages.keys();
        itKeys2.getClass();
        while (itKeys2.hasNext()) {
            String next = itKeys2.next();
            if (!ErrorCode$EnumUnboxingLocalUtility.m$1(next, "[A-Z_]{1,64}", next)) {
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                throw null;
            }
            JSONObject jSONObject2 = this.messages.getJSONObject(next);
            int length3 = jSONObject2.length();
            if (1 <= length3 && length3 < 3) {
                Iterator<String> itKeys3 = jSONObject2.keys();
                itKeys3.getClass();
                for (String str2 : (ConstrainedOnceSequence) SequencesKt.asSequence(itKeys3)) {
                    if (!ArraysKt.toSet(new String[]{"vi", "en"}).contains(str2) || 1 > (length = jSONObject2.getString(str2).length()) || length >= 513) {
                    }
                }
            }
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            throw null;
        }
        if (this.rootTimeoutMs >= 600000 || this.messages.has("ROOT_TIMEOUT")) {
            return;
        }
        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
        throw null;
    }

    public final String clipDiagnostic(String str) {
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        int iMin = Math.min(bytes.length, this.diagnosticBytes);
        if (iMin < bytes.length) {
            while (iMin > 0 && (bytes[iMin] & 192) == 128) {
                iMin--;
            }
        }
        return new String(Arrays.copyOf(bytes, iMin), Charsets.UTF_8);
    }

    public final Map message(String str) {
        LinkedHashMap linkedHashMap;
        JSONObject jSONObjectOptJSONObject = this.messages.optJSONObject(str);
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            itKeys.getClass();
            Sequence sequenceAsSequence = SequencesKt.asSequence(itKeys);
            linkedHashMap = new LinkedHashMap();
            for (Object obj : (ConstrainedOnceSequence) sequenceAsSequence) {
                linkedHashMap.put(obj, jSONObjectOptJSONObject.getString((String) obj));
            }
        } else {
            linkedHashMap = null;
        }
        return linkedHashMap == null ? EmptyMap.INSTANCE : linkedHashMap;
    }

    public final int number(String str, int i, IntRange intRange) throws JSONException {
        JSONObject jSONObject = this.json;
        if (!jSONObject.has(str)) {
            return i;
        }
        int i2 = jSONObject.getInt(str);
        if (Intrinsics.areEqual(jSONObject.get(str).toString(), String.valueOf(i2))) {
            int i3 = intRange.first;
            if (i2 <= intRange.last && i3 <= i2) {
                return i2;
            }
        }
        Util$$ExternalSyntheticLambda2.m$1((Object) "Policy limit: ".concat(str));
        return 0;
    }

    public /* synthetic */ RuntimePolicy() {
        this("", new JSONObject());
    }
}
