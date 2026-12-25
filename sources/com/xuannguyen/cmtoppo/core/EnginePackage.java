package com.xuannguyen.cmtoppo.core;

import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.download.RomSource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.SynchronizedLazyImpl;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class EnginePackage {
    public final String approval;
    public final RomSource archive;
    public final SynchronizedLazyImpl cachedGateTarget$delegate;
    public final String deliveryFormat;
    public final boolean familyPackage;
    public final JSONObject files;
    public final JSONObject json;
    public final boolean lite;
    public final Set liteProtectedPartitions;
    public final List projects;
    public final JSONObject selector;
    public final JSONObject signedFiles;
    public final List sourceFamilies;
    public final long unpackedBytes;
    public final VivoPackageSpec vivoPackage;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x0215  */
    /* JADX WARN: Code duplicated, block: B:110:0x0234  */
    /* JADX WARN: Code duplicated, block: B:112:0x023c  */
    /* JADX WARN: Code duplicated, block: B:119:0x024f  */
    /* JADX WARN: Code duplicated, block: B:127:0x028b  */
    /* JADX WARN: Code duplicated, block: B:130:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:132:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:135:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:138:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:140:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:141:0x02de  */
    /* JADX WARN: Code duplicated, block: B:144:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:145:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:147:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:148:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:151:0x0302  */
    /* JADX WARN: Code duplicated, block: B:153:0x0312  */
    /* JADX WARN: Code duplicated, block: B:182:0x0398  */
    /* JADX WARN: Code duplicated, block: B:184:0x039c  */
    /* JADX WARN: Code duplicated, block: B:197:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:199:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:203:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:232:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:235:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:240:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:259:0x053a  */
    /* JADX WARN: Code duplicated, block: B:261:0x0548  */
    /* JADX WARN: Code duplicated, block: B:328:0x0708  */
    /* JADX WARN: Code duplicated, block: B:329:0x0711  */
    /* JADX WARN: Code duplicated, block: B:332:0x071b  */
    /* JADX WARN: Code duplicated, block: B:334:0x0721  */
    /* JADX WARN: Code duplicated, block: B:335:0x072a  */
    /* JADX WARN: Code duplicated, block: B:338:0x0734  */
    /* JADX WARN: Code duplicated, block: B:365:0x07d6  */
    /* JADX WARN: Code duplicated, block: B:368:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:371:0x07e7  */
    /* JADX WARN: Code duplicated, block: B:374:0x07f9 A[EDGE_INSN: B:466:0x07f9->B:374:0x07f9 BREAK  A[LOOP:11: B:369:0x07e1->B:468:?]] */
    /* JADX WARN: Code duplicated, block: B:376:0x0806  */
    /* JADX WARN: Code duplicated, block: B:378:0x0814  */
    /* JADX WARN: Code duplicated, block: B:417:0x08c0  */
    /* JADX WARN: Code duplicated, block: B:419:0x08c4  */
    /* JADX WARN: Code duplicated, block: B:425:0x08d2  */
    /* JADX WARN: Code duplicated, block: B:432:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:433:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:435:0x038c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:436:0x0388 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:437:0x0388 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:446:0x0558 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:447:0x0558 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:448:? A[LOOP:3: B:257:0x0534->B:448:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:466:0x07f9 A[EDGE_INSN: B:466:0x07f9->B:374:0x07f9 BREAK  A[LOOP:11: B:369:0x07e1->B:468:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:467:0x08a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:468:? A[LOOP:11: B:369:0x07e1->B:468:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:469:0x04b9 A[EDGE_INSN: B:469:0x04b9->B:238:0x04b9 BREAK  A[LOOP:12: B:233:0x04a4->B:471:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:470:0x055c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:471:? A[LOOP:12: B:233:0x04a4->B:471:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x013b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0147  */
    /* JADX WARN: Code duplicated, block: B:64:0x014d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0151  */
    /* JADX WARN: Code duplicated, block: B:69:0x016f  */
    /* JADX WARN: Code duplicated, block: B:71:0x017b A[LOOP:1: B:67:0x0168->B:71:0x017b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:86:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ea  */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x0738, code lost:
    
        if (groupFits(r7) != false) goto L380;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0818, code lost:
    
        if (groupFits(r7) != false) goto L380;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r32v0, types: [com.xuannguyen.cmtoppo.core.EnginePackage, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public EnginePackage(org.json.JSONObject r33, boolean r34) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.EnginePackage.<init>(org.json.JSONObject, boolean):void");
    }

    public final List admittedSuperBytes() throws JSONException {
        JSONObject jSONObject = this.selector.getJSONObject("layout");
        Object obj = jSONObject.get("superBytes");
        if (!(obj instanceof JSONArray)) {
            return UnsignedKt.listOf(Long.valueOf(jSONObject.getLong("superBytes")));
        }
        JSONArray jSONArray = (JSONArray) obj;
        IntRange intRangeUntil = UnsignedKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
        Iterator it = intRangeUntil.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
            if (!intProgressionIterator.hasNext) {
                return arrayList;
            }
            arrayList.add(Long.valueOf(jSONArray.getLong(intProgressionIterator.nextInt())));
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:62:0x010c A[EDGE_INSN: B:62:0x010c->B:60:0x010c BREAK  A[LOOP:1: B:35:0x008a->B:66:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:? A[LOOP:0: B:54:0x00ed->B:63:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    public final boolean compatiblePreWriteSyncFor$app(EnginePackage enginePackage) throws JSONException {
        ArrayList superSizes$app;
        int size;
        int i;
        Object obj;
        enginePackage.getClass();
        JSONObject jSONObject = enginePackage.selector;
        if (compatibleRepairFor$app(enginePackage)) {
            return true;
        }
        if (this.familyPackage && enginePackage.familyPackage && getCapacityIndependent$app() && enginePackage.getCapacityIndependent$app()) {
            JSONObject jSONObject2 = this.selector;
            JSONObject jSONObject3 = jSONObject2.getJSONObject("layout");
            JSONObject jSONObject4 = jSONObject.getJSONObject("layout");
            boolean zAreEqual = Intrinsics.areEqual(jSONObject3.has("superStartBytes") ? Long.valueOf(jSONObject3.getLong("superStartBytes")) : null, jSONObject4.has("superStartBytes") ? Long.valueOf(jSONObject4.getLong("superStartBytes")) : null);
            boolean zAreEqual2 = Intrinsics.areEqual(jSONObject3.has("userdataStartBytes") ? Long.valueOf(jSONObject3.getLong("userdataStartBytes")) : null, jSONObject4.has("userdataStartBytes") ? Long.valueOf(jSONObject4.getLong("userdataStartBytes")) : null);
            List list = enginePackage.projects;
            if (list != null && list.isEmpty()) {
                if (Intrinsics.areEqual(jSONObject2.getString("sourceRegion"), jSONObject.getString("sourceRegion"))) {
                    break;
                }
                superSizes$app = enginePackage.getSuperSizes$app();
                if (superSizes$app.isEmpty()) {
                    return true;
                }
                size = superSizes$app.size();
                i = 0;
                while (i < size) {
                    obj = superSizes$app.get(i);
                    i++;
                    if (!getSuperSizes$app().contains(Long.valueOf(((Number) obj).longValue()))) {
                        break;
                        break;
                    }
                }
                return true;
            }
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    if (Intrinsics.areEqual(jSONObject2.getString("sourceRegion"), jSONObject.getString("sourceRegion")) || !Intrinsics.areEqual(this.sourceFamilies, enginePackage.sourceFamilies) || !Intrinsics.areEqual(jSONObject2.getString("dataPolicy"), jSONObject.getString("dataPolicy")) || !Intrinsics.areEqual(jSONObject3.getString("disk"), jSONObject4.getString("disk")) || !zAreEqual || !zAreEqual2) {
                        break;
                        break;
                        break;
                        break;
                        break;
                        break;
                    }
                    superSizes$app = enginePackage.getSuperSizes$app();
                    if (superSizes$app.isEmpty()) {
                        return true;
                    }
                    size = superSizes$app.size();
                    i = 0;
                    while (i < size) {
                        obj = superSizes$app.get(i);
                        i++;
                        if (!getSuperSizes$app().contains(Long.valueOf(((Number) obj).longValue()))) {
                            break;
                        }
                    }
                    return true;
                }
            } while (this.projects.contains((String) it.next()));
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:57:0x0106  */
    /* JADX WARN: Code duplicated, block: B:64:0x0123 A[EDGE_INSN: B:64:0x0123->B:62:0x0123 BREAK  A[LOOP:1: B:35:0x0092->B:68:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[LOOP:0: B:56:0x0104->B:65:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    public final boolean compatibleRepairFor$app(EnginePackage enginePackage) throws JSONException {
        ArrayList superSizes$app;
        int size;
        int i;
        Object obj;
        enginePackage.getClass();
        JSONObject jSONObject = enginePackage.selector;
        if (getRoutingKeys$app().equals(enginePackage.getRoutingKeys$app())) {
            return true;
        }
        if (this.familyPackage && enginePackage.familyPackage && getCapacityIndependent$app() && enginePackage.getCapacityIndependent$app()) {
            JSONObject jSONObject2 = this.selector;
            JSONObject jSONObject3 = jSONObject2.getJSONObject("layout");
            JSONObject jSONObject4 = jSONObject.getJSONObject("layout");
            boolean zAreEqual = Intrinsics.areEqual(jSONObject3.has("superStartBytes") ? Long.valueOf(jSONObject3.getLong("superStartBytes")) : null, jSONObject4.has("superStartBytes") ? Long.valueOf(jSONObject4.getLong("superStartBytes")) : null);
            boolean zAreEqual2 = Intrinsics.areEqual(jSONObject3.has("userdataStartBytes") ? Long.valueOf(jSONObject3.getLong("userdataStartBytes")) : null, jSONObject4.has("userdataStartBytes") ? Long.valueOf(jSONObject4.getLong("userdataStartBytes")) : null);
            List list = enginePackage.projects;
            if (list != null && list.isEmpty()) {
                if (Intrinsics.areEqual(jSONObject2.getString("sourceRegion"), jSONObject.getString("sourceRegion"))) {
                    break;
                }
                superSizes$app = enginePackage.getSuperSizes$app();
                if (superSizes$app.isEmpty()) {
                    return true;
                }
                size = superSizes$app.size();
                i = 0;
                while (i < size) {
                    obj = superSizes$app.get(i);
                    i++;
                    if (!getSuperSizes$app().contains(Long.valueOf(((Number) obj).longValue()))) {
                        break;
                        break;
                    }
                }
                return true;
            }
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    if (Intrinsics.areEqual(jSONObject2.getString("sourceRegion"), jSONObject.getString("sourceRegion")) || !Intrinsics.areEqual(this.sourceFamilies, enginePackage.sourceFamilies) || !Intrinsics.areEqual(jSONObject2.getString("dataPolicy"), jSONObject.getString("dataPolicy")) || jSONObject2.getLong("groupBytes") != jSONObject.getLong("groupBytes") || !Intrinsics.areEqual(jSONObject3.getString("disk"), jSONObject4.getString("disk")) || !zAreEqual || !zAreEqual2) {
                        break;
                        break;
                        break;
                        break;
                        break;
                        break;
                        break;
                    }
                    superSizes$app = enginePackage.getSuperSizes$app();
                    if (superSizes$app.isEmpty()) {
                        return true;
                    }
                    size = superSizes$app.size();
                    i = 0;
                    while (i < size) {
                        obj = superSizes$app.get(i);
                        i++;
                        if (!getSuperSizes$app().contains(Long.valueOf(((Number) obj).longValue()))) {
                            break;
                        }
                    }
                    return true;
                }
            } while (this.projects.contains((String) it.next()));
        }
        return false;
    }

    public final boolean getCapacityIndependent$app() {
        return this.selector.getJSONObject("layout").optInt("schema") == 3;
    }

    public final String getPayloadFileKey$app() {
        return isRawZip() ? "outer.zip" : "payload.bin";
    }

    public final JSONObject getPayloadFileSpec$app() {
        JSONObject jSONObject = this.files.getJSONObject(getPayloadFileKey$app());
        jSONObject.getClass();
        return jSONObject;
    }

    public final List getRoutingKeys$app() {
        boolean z = this.familyPackage;
        JSONObject jSONObject = this.selector;
        if (!z) {
            return UnsignedKt.listOf(UnsignedKt.listOf(jSONObject.getString("sourceFingerprint"), jSONObject.getString("dataPolicy"), jSONObject.getJSONObject("layout").get("superBytes").toString(), Long.valueOf(jSONObject.getJSONObject("layout").getLong("diskBytes"))));
        }
        List list = this.sourceFamilies;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(UnsignedKt.listOf(CollectionsKt.joinToString$default(UnsignedKt.listOf((Object[]) new String[]{"family", CollectionsKt.joinToString$default(this.projects, ",", null, null, null, 62), jSONObject.getString("sourceRegion"), (String) it.next()}), "|", null, null, null, 62), jSONObject.getString("dataPolicy"), jSONObject.getJSONObject("layout").get("superBytes").toString(), Long.valueOf(jSONObject.getJSONObject("layout").optLong("diskBytes"))));
        }
        return arrayList;
    }

    public final ArrayList getSuperSizes$app() throws JSONException {
        Object obj = this.selector.getJSONObject("layout").get("superBytes");
        if (!(obj instanceof JSONArray)) {
            obj.getClass();
            List listListOf = UnsignedKt.listOf((Number) obj);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf));
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((Number) it.next()).longValue()));
            }
            return arrayList;
        }
        JSONArray jSONArray = (JSONArray) obj;
        IntRange intRangeUntil = UnsignedKt.until(0, jSONArray.length());
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
        Iterator it2 = intRangeUntil.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it2;
            if (!intProgressionIterator.hasNext) {
                return arrayList2;
            }
            arrayList2.add(Long.valueOf(jSONArray.getLong(intProgressionIterator.nextInt())));
        }
    }

    public final boolean groupFits(List list) throws JSONException {
        long j = this.selector.getLong("groupBytes");
        Long l = (Long) CollectionsKt.minOrNull(list);
        if (l == null) {
            return false;
        }
        long jLongValue = l.longValue();
        if (!isRawZip()) {
            jLongValue -= 4194304;
        }
        return j > 0 && j % 4096 == 0 && j <= jLongValue;
    }

    public final boolean isRawZip() {
        return Intrinsics.areEqual(this.deliveryFormat, "raw_zip");
    }

    public final boolean layoutMatches(long j, long j2) throws JSONException {
        JSONObject jSONObject = this.selector.getJSONObject("layout");
        Object obj = jSONObject.get("superBytes");
        if (obj instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) obj;
            Iterable iterableUntil = UnsignedKt.until(0, jSONArray.length());
            if (!(iterableUntil instanceof Collection) || !((Collection) iterableUntil).isEmpty()) {
                Iterator it = iterableUntil.iterator();
                while (it.hasNext()) {
                    if (jSONArray.getLong(((IntProgressionIterator) it).nextInt()) == j) {
                        if (!getCapacityIndependent$app() || jSONObject.getLong("diskBytes") == j2) {
                        }
                    }
                }
            }
        } else if (jSONObject.getLong("superBytes") == j) {
            return !getCapacityIndependent$app() ? true : true;
        }
        return false;
    }

    public final boolean matches(DeviceInfo deviceInfo, boolean z, Long l, Long l2) throws JSONException {
        boolean zContains;
        deviceInfo.getClass();
        String str = deviceInfo.fingerprint;
        if (this.familyPackage) {
            Pair pairSourceRegionFamily = EnginePackageKt.sourceRegionFamily(deviceInfo.version);
            if (pairSourceRegionFamily == null) {
                return false;
            }
            if (l == null || l2 == null) {
                zContains = (l == null || !getCapacityIndependent$app()) ? true : admittedSuperBytes().contains(l);
            } else {
                zContains = layoutMatches(l.longValue(), l2.longValue());
            }
            if (!this.projects.contains(deviceInfo.projectId)) {
                return false;
            }
            JSONObject jSONObject = this.selector;
            if (!Intrinsics.areEqual(jSONObject.getString("sourceRegion"), pairSourceRegionFamily.first) || !this.sourceFamilies.contains(pairSourceRegionFamily.second)) {
                return false;
            }
            if (!Intrinsics.areEqual(jSONObject.getString("dataPolicy"), z ? "wipe" : "keep") || !zContains) {
                return false;
            }
        } else {
            if (l == null || l2 == null) {
                return matches(str, z);
            }
            long jLongValue = l.longValue();
            long jLongValue2 = l2.longValue();
            str.getClass();
            if (!matches(str, z) || !layoutMatches(jLongValue, jLongValue2)) {
                return false;
            }
        }
        return true;
    }

    public final String stagedFileName$app(String str) {
        str.getClass();
        if (!isRawZip() || !str.equals("outer.zip")) {
            return str;
        }
        VivoPackageSpec vivoPackageSpec = this.vivoPackage;
        if (vivoPackageSpec != null) {
            return vivoPackageSpec.outerZipFilename;
        }
        Util$$ExternalSyntheticLambda2.m("Required value was null.");
        return null;
    }

    public final boolean matches(String str, boolean z) {
        str.getClass();
        if (this.familyPackage) {
            return false;
        }
        JSONObject jSONObject = this.selector;
        if (Intrinsics.areEqual(jSONObject.getString("sourceFingerprint"), str)) {
            return Intrinsics.areEqual(jSONObject.getString("dataPolicy"), z ? "wipe" : "keep");
        }
        return false;
    }

    public /* synthetic */ EnginePackage(JSONObject jSONObject) {
        this(jSONObject, false);
    }
}
