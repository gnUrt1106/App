package com.xuannguyen.cmtoppo.core;

import androidx.tracing.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.sequences.ConstrainedOnceSequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class OemProfilePolicy {
    public static final Set fields = ArraysKt.toSet(new String[]{"snapshotBackend", "executorProtocol", "completionPolicy", "effectiveContract", "effectiveContractSha256", "runtimeRevision"});

    public static ArrayList approvals(JSONObject jSONObject) throws JSONException {
        jSONObject.getClass();
        JSONArray jSONArray = jSONObject.getJSONObject("enginePolicy").getJSONArray("approvalSha256s");
        int length = jSONArray.length();
        if (1 > length || length >= 65) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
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
        if (arrayList.equals(CollectionsKt.sorted(CollectionsKt.distinct(arrayList)))) {
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    String str = (String) obj;
                    if (!ErrorCode$EnumUnboxingLocalUtility.m$1(str, "[a-f0-9]{64}", str) || str.equals(StringsKt__StringsJVMKt.repeat(64, "0"))) {
                    }
                }
            }
            return arrayList;
        }
        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00fe  */
    public static JSONObject base(JSONObject jSONObject) {
        Set set;
        boolean z;
        JSONObject jSONObject2 = jSONObject.getJSONObject("enginePolicy");
        if (!ErrorCode$EnumUnboxingLocalUtility.m(jSONObject2).equals(ArraysKt.toSet(new String[]{"schema", "baseProfileSha256", "baseFields", "approvalSha256s"})) || jSONObject2.getInt("schema") != 2) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        JSONObject jSONObject3 = jSONObject2.getJSONObject("baseFields");
        Iterator<String> itKeys = jSONObject3.keys();
        itKeys.getClass();
        Iterator it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys)).iterator();
        do {
            boolean zHasNext = it.hasNext();
            set = fields;
            if (!zHasNext) {
                JSONObject jSONObject4 = new JSONObject(jSONObject.toString());
                jSONObject4.remove("enginePolicy");
                jSONObject4.remove("engineApprovalSha256");
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    jSONObject4.remove((String) it2.next());
                }
                Iterator<String> itKeys2 = jSONObject3.keys();
                itKeys2.getClass();
                while (itKeys2.hasNext()) {
                    String next = itKeys2.next();
                    jSONObject4.put(next, jSONObject3.get(next));
                }
                byte[] bytes = Trace.encode(jSONObject4).getBytes(Charsets.UTF_8);
                bytes.getClass();
                String strSha256 = RomProfileKt.sha256(bytes);
                String string = jSONObject4.getString("id");
                String str = (String) OemProfileBasesKt.oemProfileBases.get(string);
                Set set2 = (Set) OemProfileBasesKt.oemProfilePriorBases.get(string);
                if (set2 == null) {
                    set2 = EmptySet.INSTANCE;
                }
                if (str == null) {
                    List list = OemModelsKt.oemModels;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list));
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        arrayList.add(((OemModel) it3.next()).id);
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject4.optJSONObject("device");
                    if (CollectionsKt.contains(arrayList, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("id") : null)) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (strSha256.equals(jSONObject2.getString("baseProfileSha256")) && (Intrinsics.areEqual(str, strSha256) || set2.contains(strSha256) || z)) {
                    return jSONObject4;
                }
                Util$$ExternalSyntheticLambda2.m("OEM base recipe changed");
                return null;
            }
        } while (set.contains((String) it.next()));
        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:181:0x0254  */
    /* JADX WARN: Code duplicated, block: B:200:0x028d  */
    /* JADX WARN: Code duplicated, block: B:201:0x0290  */
    public static boolean keepReserve(JSONObject jSONObject) {
        String str;
        JSONObject jSONObjectOptJSONObject;
        jSONObject.getClass();
        String strOptString = jSONObject.optString("id");
        if (strOptString != null) {
            switch (strOptString) {
                case "v2_x9_cn17_glo17_100_sg_ue_keep":
                case "v2_x9pro_glo17_glo17_301_ue_keep":
                case "v2_x9pro_cn17_glo17_102_ue":
                case "v2_x9_glo17_glo17_100_eu_ue_keep":
                case "v2_x9_cn16_glo17_200_id_ue_keep":
                case "v2_x9pro_glo16_glo17_102_eu_ue_keep":
                    str = "keep";
                    break;
                case "v2_x9pro_glo_glo17_102_ue_wipe":
                case "v2_x9pro_glo_glo17_201_ue_wipe":
                case "v2_x9_glo_glo17_100_sg_ue_wipe":
                case "v2_x9pro_cn_glo17_102_eu_ue_wipe":
                    str = "wipe";
                    break;
                case "v2_x9pro_cn16_glo17_102_sg_ue_keep":
                    str = "keep";
                    break;
                case "v2_x9pro_cn17_glo17_102_ue_wipe":
                    str = "wipe";
                    break;
                case "v2_x9pro_cn17_glo17_201_ue_keep":
                    str = "keep";
                    break;
                case "v2_x9_glo_glo16_600_ue_wipe":
                    str = "wipe";
                    break;
                case "v2_x9pro_glo16_glo17_301_ue_keep":
                case "v2_x9_cn16_glo17_100_eu_ue_keep":
                    str = "keep";
                    break;
                case "v2_x9_glo_glo17_100_ue_wipe":
                    str = "wipe";
                    break;
                case "v2_x9_glo17_glo17_100_sg_ue_keep":
                case "v2_x9_cn17_glo17_100_ue_keep":
                    str = "keep";
                    break;
                case "v2_x9_cn_glo17_200_id_ue_wipe":
                case "v2_x9_cn_glo16_600_ue_wipe":
                    str = "wipe";
                    break;
                case "v2_x9_glo16_glo17_200_id_ue_keep":
                    str = "keep";
                    break;
                case "v2_x9_glo_glo17_300_ue_wipe":
                    str = "wipe";
                    break;
                case "v2_x9pro_glo16_glo17_102_sg_ue_keep":
                case "v2_x9pro_cn16_glo17_102_ue_keep":
                case "v2_x9pro_cn16_glo17_201_ue_keep":
                    str = "keep";
                    break;
                case "v2_x9_cn_glo17_100_ue_wipe":
                    str = "wipe";
                    break;
                case "v2_x9pro_glo17_glo17_102_ue_keep":
                case "v2_x9pro_glo17_glo17_201_ue_keep":
                    str = "keep";
                    break;
                case "v2_x9pro_cn_glo17_102_sg_ue_wipe":
                case "v2_x9_cn_glo17_100_eu_ue_wipe":
                    str = "wipe";
                    break;
                case "v2_x9pro_cn17_glo17_102_eu_ue_keep":
                case "v2_x9_cn17_glo17_300_ue_keep":
                case "v2_x9_cn16_glo17_100_sg_ue_keep":
                    str = "keep";
                    break;
                case "v2_x9pro_cn_glo17_301_ue_wipe":
                    str = "wipe";
                    break;
                case "v2_x9_cn16_glo17_100_ue_keep":
                    str = "keep";
                    break;
                case "v2_x9pro_glo_glo17_102_eu_ue_wipe":
                    str = "wipe";
                    break;
                case "v2_x9_glo16_glo17_100_eu_ue_keep":
                    str = "keep";
                    break;
                case "v2_x9_cn_glo17_300_ue_wipe":
                    str = "wipe";
                    break;
                case "v2_x9_cn17_glo17_200_id_ue_keep":
                case "v2_x9_glo17_glo17_100_ue_keep":
                case "v2_x9pro_glo16_glo17_102_ue_keep":
                case "v2_x9pro_glo16_glo17_201_ue_keep":
                case "v2_x9pro_glo17_glo17_102_eu_ue_keep":
                case "v2_x9_cn16_glo17_300_ue_keep":
                    str = "keep";
                    break;
                case "v2_x9_cn_glo17_100_sg_ue_wipe":
                    str = "wipe";
                    break;
                case "v2_x9pro_cn17_glo17_102_sg_ue_keep":
                    str = "keep";
                    break;
                case "v2_x9pro_cn_glo16_600_ue_wipe":
                case "v2_x9pro_glo_glo17_301_ue_wipe":
                    str = "wipe";
                    break;
                case "v2_x9_cn17_glo17_100_eu_ue_keep":
                    str = "keep";
                    break;
                case "v2_x9pro_glo_glo17_102_sg_ue_wipe":
                case "v2_x9_glo_glo17_200_id_ue_wipe":
                    str = "wipe";
                    break;
                case "v2_x9_glo17_glo17_300_ue_keep":
                case "v2_x9_glo16_glo17_100_sg_ue_keep":
                case "v2_x9pro_cn17_glo17_301_ue_keep":
                case "v2_x9_glo16_glo17_100_ue_keep":
                case "v2_x9_glo17_glo17_200_id_ue_keep":
                    str = "keep";
                    break;
                case "v2_x9_glo_glo17_100_eu_ue_wipe":
                case "v2_x9pro_cn_glo17_201_ue_wipe":
                    str = "wipe";
                    break;
                case "v2_x9pro_glo17_glo17_102_sg_ue_keep":
                case "v2_x9pro_cn16_glo17_102_eu_ue_keep":
                    str = "keep";
                    break;
                case "v2_x9pro_glo_glo16_600_ue_wipe":
                    str = "wipe";
                    break;
                case "v2_x9_glo16_glo17_300_ue_keep":
                case "v2_x9pro_cn16_glo17_301_ue_keep":
                    str = "keep";
                    break;
                default:
                    str = null;
                    break;
            }
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, jSONObject.optString("dataPolicy")) && (jSONObjectOptJSONObject = jSONObject.optJSONObject("resize")) != null && ErrorCode$EnumUnboxingLocalUtility.m(jSONObjectOptJSONObject).equals(ArraysKt.toSet(new String[]{"mode", "targetSuperBytes", "targetGroupBytes", "preserveUserdata"})) && Intrinsics.areEqual(jSONObjectOptJSONObject.get("mode"), "ota_capacity") && Intrinsics.areEqual(jSONObjectOptJSONObject.get("targetSuperBytes"), 19323158528L) && Intrinsics.areEqual(jSONObjectOptJSONObject.get("targetGroupBytes"), 19318964224L) && Intrinsics.areEqual(jSONObjectOptJSONObject.get("preserveUserdata"), Boolean.TRUE);
    }

    public static boolean keepRestore(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        jSONObject.getClass();
        return ArraysKt.toSet(new String[]{"v2_x9pro_glo17_102_cn17_201_ue_keep", "v2_x9pro_glo17_cn17_201_ue_keep"}).contains(jSONObject.optString("id")) && Intrinsics.areEqual(jSONObject.optString("dataPolicy"), "keep") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("resize")) != null && ErrorCode$EnumUnboxingLocalUtility.m(jSONObjectOptJSONObject).equals(ArraysKt.toSet(new String[]{"mode", "targetSuperBytes", "targetGroupBytes", "preserveUserdata"})) && Intrinsics.areEqual(jSONObjectOptJSONObject.get("mode"), "ota_capacity") && Intrinsics.areEqual(jSONObjectOptJSONObject.get("targetSuperBytes"), 19327352832L) && Intrinsics.areEqual(jSONObjectOptJSONObject.get("targetGroupBytes"), 19323158528L) && Intrinsics.areEqual(jSONObjectOptJSONObject.get("preserveUserdata"), Boolean.TRUE);
    }

    public static boolean restoreWipe(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        jSONObject.getClass();
        return ArraysKt.toSet(new String[]{"v2_x9pro_glo_cn17_201_ue_wipe", "v2_x9pro_cn_cn17_201_ue_wipe", "v2_x9_glo_cn16_502_ue_wipe", "v2_x9_cn_cn16_502_ue_wipe"}).contains(jSONObject.optString("id")) && Intrinsics.areEqual(jSONObject.optString("dataPolicy"), "wipe") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("resize")) != null && ErrorCode$EnumUnboxingLocalUtility.m(jSONObjectOptJSONObject).equals(ArraysKt.toSet(new String[]{"mode", "targetSuperBytes", "targetGroupBytes", "preserveUserdata"})) && Intrinsics.areEqual(jSONObjectOptJSONObject.get("mode"), "ota_capacity") && Intrinsics.areEqual(jSONObjectOptJSONObject.get("targetSuperBytes"), 19327352832L) && Intrinsics.areEqual(jSONObjectOptJSONObject.get("targetGroupBytes"), 19323158528L) && Intrinsics.areEqual(jSONObjectOptJSONObject.get("preserveUserdata"), Boolean.TRUE);
    }

    public static void validate(JSONObject jSONObject) {
        JSONObject jSONObjectBase = base(jSONObject);
        if (jSONObjectBase.getInt("schemaVersion") != 2 || !ArraysKt.toSet(new String[]{"cn_to_global", "global_to_cn", "global_upgrade", "global_repair"}).contains(jSONObjectBase.getString("flow")) || ((Intrinsics.areEqual(jSONObjectBase.getString("flow"), "global_upgrade") && (!Intrinsics.areEqual(jSONObjectBase.optString("sourceRegion"), "GLO") || !Intrinsics.areEqual(jSONObjectBase.optString("targetRegion"), "GLO"))) || ((jSONObjectBase.has("resize") && !keepRestore(jSONObjectBase) && !keepReserve(jSONObjectBase) && !restoreWipe(jSONObjectBase) && !x9uSuperSync(jSONObjectBase)) || jSONObjectBase.has("capacity") || !ArraysKt.toSet(new String[]{"keep", "wipe", "optional"}).contains(jSONObjectBase.getString("dataPolicy"))))) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return;
        }
        String string = jSONObject.get("runtimeRevision").toString();
        if (ErrorCode$EnumUnboxingLocalUtility.m727m("[1-9][0-9]*", string, string)) {
            int iOptInt = jSONObjectBase.optInt("runtimeRevision", 0) + 1;
            int i = jSONObject.getInt("runtimeRevision");
            if (iOptInt <= i && i < 1000001) {
                if (!Intrinsics.areEqual(jSONObject.getString("snapshotBackend"), "oem_update_engine") || jSONObject.getInt("executorProtocol") != 2 || !Intrinsics.areEqual(jSONObject.getString("completionPolicy"), "install_committed") || jSONObject.has("engineApprovalSha256") || jSONObject.has("capacity")) {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    return;
                }
                approvals(jSONObject);
                JSONObject jSONObject2 = jSONObjectBase.has("effectiveContract") ? new JSONObject(jSONObjectBase.getString("effectiveContract")) : ErrorCode$EnumUnboxingLocalUtility.m(1, "schema").put("profile", jSONObjectBase.getString("id")).put("device", jSONObjectBase.getJSONObject("device")).put("source", jSONObjectBase.getJSONObject("source")).put("images", jSONObjectBase.getJSONArray("images")).put("excludedImages", jSONObjectBase.getJSONArray("excludedImages")).put("dataPolicy", jSONObjectBase.getString("dataPolicy")).put("userdataLayoutMutation", "forbidden");
                jSONObject2.put("executorProtocol", 2).put("snapshotBackend", "oem_update_engine").put("completionPolicy", "install_committed").put("enginePolicy", jSONObject.getJSONObject("enginePolicy"));
                String strEncode = Trace.encode(jSONObject2);
                if (Intrinsics.areEqual(jSONObject.getString("effectiveContract"), strEncode)) {
                    String string2 = jSONObject.getString("effectiveContractSha256");
                    byte[] bytes = strEncode.getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    if (Intrinsics.areEqual(string2, RomProfileKt.sha256(bytes))) {
                        return;
                    }
                }
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                return;
            }
        }
        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
    }

    public static boolean x9uSuperSync(JSONObject jSONObject) {
        jSONObject.getClass();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("device");
        if (!Intrinsics.areEqual(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("id") : null, "find_x9_ultra")) {
            return false;
        }
        String strOptString = jSONObject.optString("dataPolicy");
        if (!Intrinsics.areEqual(strOptString, "keep") && !Intrinsics.areEqual(strOptString, "wipe")) {
            return false;
        }
        String strOptString2 = jSONObject.optString("flow");
        String strOptString3 = jSONObject.optString("sourceRegion");
        String strOptString4 = jSONObject.optString("targetRegion");
        long j = 20451426304L;
        if ((!Intrinsics.areEqual(strOptString2, "cn_to_global") || !Intrinsics.areEqual(strOptString3, "CN") || !Intrinsics.areEqual(strOptString4, "GLO")) && (!Intrinsics.areEqual(strOptString2, "global_upgrade") || !Intrinsics.areEqual(strOptString3, "GLO") || !Intrinsics.areEqual(strOptString4, "GLO"))) {
            if (!Intrinsics.areEqual(strOptString2, "global_to_cn") || !Intrinsics.areEqual(strOptString4, "CN")) {
                return false;
            }
            j = 19671285760L;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("resize");
        return jSONObjectOptJSONObject2 != null && ErrorCode$EnumUnboxingLocalUtility.m(jSONObjectOptJSONObject2).equals(ArraysKt.toSet(new String[]{"mode", "targetSuperBytes", "targetGroupBytes", "preserveUserdata"})) && Intrinsics.areEqual(jSONObjectOptJSONObject2.get("mode"), "x9u_super_sync") && Intrinsics.areEqual(jSONObjectOptJSONObject2.get("targetSuperBytes"), Long.valueOf(j)) && Intrinsics.areEqual(jSONObjectOptJSONObject2.get("targetGroupBytes"), Long.valueOf(j - 4194304)) && Intrinsics.areEqual(jSONObjectOptJSONObject2.get("preserveUserdata"), Boolean.valueOf(Intrinsics.areEqual(strOptString, "keep")));
    }
}
