package com.xuannguyen.cmtoppo.core;

import android.content.Context;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeepLabAcceptance {
    public static final List required = UnsignedKt.listOf((Object[]) new String[]{"target_boot", "ce_user_0", "canary", "existing_key", "odsign", "deferred_packages", "slot_successful", "merge_complete", "image_graph"});

    public static boolean accepted(RomProfile romProfile, File file) {
        Object objCreateFailure;
        file.getClass();
        romProfile.getClass();
        try {
            File file2 = new File(file, "profile.sha");
            Charset charset = Charsets.UTF_8;
            objCreateFailure = Boolean.valueOf(Intrinsics.areEqual(StringsKt.trim(FilesKt.readText(file2, charset)).toString(), romProfile.hash) && Intrinsics.areEqual(StringsKt.trim(FilesKt.readText(new File(file, "effective-contract.sha"), charset)).toString(), romProfile.effectiveContractHash) && acceptedRecord(file));
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.FALSE;
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = obj;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:73:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a6 A[Catch: all -> 0x01eb, TryCatch #0 {all -> 0x01eb, blocks: (B:3:0x000d, B:6:0x0020, B:10:0x0030, B:13:0x008a, B:15:0x0094, B:19:0x00a3, B:21:0x00b2, B:23:0x00c8, B:26:0x00d4, B:30:0x00e2, B:34:0x00f4, B:39:0x00fe, B:41:0x0108, B:43:0x0112, B:45:0x011c, B:47:0x012a, B:50:0x0134, B:61:0x0164, B:63:0x016a, B:65:0x0178, B:67:0x0186, B:69:0x0190, B:71:0x019a, B:74:0x01a6, B:76:0x01b4, B:53:0x013d, B:54:0x0141, B:56:0x0147, B:79:0x01e0, B:31:0x00e9, B:32:0x00ee, B:80:0x01e5, B:81:0x01ea), top: B:89:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01b4 A[Catch: all -> 0x01eb, TryCatch #0 {all -> 0x01eb, blocks: (B:3:0x000d, B:6:0x0020, B:10:0x0030, B:13:0x008a, B:15:0x0094, B:19:0x00a3, B:21:0x00b2, B:23:0x00c8, B:26:0x00d4, B:30:0x00e2, B:34:0x00f4, B:39:0x00fe, B:41:0x0108, B:43:0x0112, B:45:0x011c, B:47:0x012a, B:50:0x0134, B:61:0x0164, B:63:0x016a, B:65:0x0178, B:67:0x0186, B:69:0x0190, B:71:0x019a, B:74:0x01a6, B:76:0x01b4, B:53:0x013d, B:54:0x0141, B:56:0x0147, B:79:0x01e0, B:31:0x00e9, B:32:0x00ee, B:80:0x01e5, B:81:0x01ea), top: B:89:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01de  */
    public static boolean acceptedRecord(File file) {
        Object objCreateFailure;
        int i;
        int i2;
        boolean zHas;
        boolean z;
        boolean z2;
        JSONObject jSONObjectPreparedUsers$app;
        JSONArray jSONArray;
        JSONObject jSONObjectOptJSONObject;
        file.getClass();
        try {
            File file2 = new File(file, "postboot.json");
            if (!Files.isSymbolicLink(file2.toPath())) {
                long length = file2.length();
                if (1 <= length && length < 12001) {
                    Charset charset = Charsets.UTF_8;
                    JSONObject jSONObject = new JSONObject(FilesKt.readText(file2, charset));
                    String string = StringsKt.trim(FilesKt.readText(new File(file, "profile.sha"), charset)).toString();
                    String string2 = StringsKt.trim(FilesKt.readText(new File(file, "effective-contract.sha"), charset)).toString();
                    String string3 = StringsKt.trim(FilesKt.readText(new File(file, "session.sha"), charset)).toString();
                    File file3 = new File(file, "effective-contract.json");
                    boolean z3 = false;
                    if (file3.isFile()) {
                        if (!Files.isSymbolicLink(file3.toPath())) {
                            long length2 = file3.length();
                            if (1 <= length2 && length2 < 262145 && RomProfileKt.sha256(new FileInputStream(file3)).equals(string2)) {
                                JSONObject jSONObject2 = new JSONObject(FilesKt.readText(file3, charset));
                                i = 3;
                                i2 = 2;
                                IntRange intRange = new IntRange(2, 3, 1);
                                JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("art");
                                Integer numValueOf = jSONObjectOptJSONObject2 != null ? Integer.valueOf(jSONObjectOptJSONObject2.optInt("schema")) : null;
                                z = numValueOf != null && intRange.contains(numValueOf.intValue());
                                zHas = jSONObject2.has("userPolicy");
                            }
                        }
                        throw new IllegalStateException("Check failed.");
                    }
                    i = 3;
                    i2 = 2;
                    zHas = false;
                    z = false;
                    int i3 = jSONObject.getInt("schema");
                    if (!zHas) {
                        i = i2;
                    }
                    if (i3 == i && Intrinsics.areEqual(jSONObject.getString("profileSha256"), string) && Intrinsics.areEqual(jSONObject.getString("contractSha256"), string2) && Intrinsics.areEqual(jSONObject.getString("planSha256"), string3) && Intrinsics.areEqual(jSONObject.getString("phase"), "POSTBOOT_ACCEPTED")) {
                        List listRequired = required(z);
                        if (listRequired == null || !listRequired.isEmpty()) {
                            Iterator it = listRequired.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    boolean z4 = zHas;
                                    if (Intrinsics.areEqual(jSONObject.getJSONObject("checks").optString((String) it.next()), "PASSED")) {
                                        zHas = z4;
                                    }
                                } else {
                                    z2 = zHas;
                                    if (z || ((jSONObjectOptJSONObject = jSONObject.optJSONObject("art")) != null && Intrinsics.areEqual(jSONObjectOptJSONObject.optString("mode"), "target_boot") && Intrinsics.areEqual(jSONObjectOptJSONObject.optString("outcome"), "ART_BOOT_READY") && Intrinsics.areEqual(jSONObjectOptJSONObject.optString("profileSha256"), string) && Intrinsics.areEqual(jSONObjectOptJSONObject.optString("contractSha256"), string2) && Intrinsics.areEqual(jSONObjectOptJSONObject.optString("planSha256"), string3))) {
                                        if (!z2) {
                                            z3 = true;
                                        } else if (Intrinsics.areEqual(jSONObject.getJSONObject("checks").getString("users"), "PASSED")) {
                                            List list = KeepUserAcceptance.regular;
                                            jSONObjectPreparedUsers$app = preparedUsers$app(file, string, string2, string3);
                                            jSONArray = jSONObject.getJSONArray("users");
                                            jSONArray.getClass();
                                            if (KeepUserAcceptance.state(KeepUserAcceptance.normalize(jSONObjectPreparedUsers$app, new JSONObject(jSONObjectPreparedUsers$app.toString()).put("rows", jSONArray))).equals("PASSED")) {
                                                z3 = true;
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            z2 = zHas;
                            if (z) {
                                if (!z2) {
                                    z3 = true;
                                } else if (Intrinsics.areEqual(jSONObject.getJSONObject("checks").getString("users"), "PASSED")) {
                                    List list2 = KeepUserAcceptance.regular;
                                    jSONObjectPreparedUsers$app = preparedUsers$app(file, string, string2, string3);
                                    jSONArray = jSONObject.getJSONArray("users");
                                    jSONArray.getClass();
                                    if (KeepUserAcceptance.state(KeepUserAcceptance.normalize(jSONObjectPreparedUsers$app, new JSONObject(jSONObjectPreparedUsers$app.toString()).put("rows", jSONArray))).equals("PASSED")) {
                                        z3 = true;
                                    }
                                }
                            } else if (!z2) {
                                z3 = true;
                            } else if (Intrinsics.areEqual(jSONObject.getJSONObject("checks").getString("users"), "PASSED")) {
                                List list3 = KeepUserAcceptance.regular;
                                jSONObjectPreparedUsers$app = preparedUsers$app(file, string, string2, string3);
                                jSONArray = jSONObject.getJSONArray("users");
                                jSONArray.getClass();
                                if (KeepUserAcceptance.state(KeepUserAcceptance.normalize(jSONObjectPreparedUsers$app, new JSONObject(jSONObjectPreparedUsers$app.toString()).put("rows", jSONArray))).equals("PASSED")) {
                                    z3 = true;
                                }
                            }
                        }
                    }
                    objCreateFailure = Boolean.valueOf(z3);
                    Object obj = Boolean.FALSE;
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = obj;
                    }
                    return ((Boolean) objCreateFailure).booleanValue();
                }
            }
            throw new IllegalStateException("Check failed.");
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0049  */
    public static String inspect(File file, RomProfile romProfile, Function0 function0) throws JSONException, IOException {
        String strSha256;
        file.getClass();
        String str = romProfile.effectiveContractHash;
        if (!romProfile.getTargetBootArt()) {
            return (String) function0.invoke();
        }
        File file2 = new File(file, "art-inspect.json");
        Path path = file2.toPath();
        LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
        if (Files.isRegularFile(path, linkOption)) {
            long length = file2.length();
            if (1 > length || length >= 262145) {
                strSha256 = null;
            } else {
                strSha256 = RomProfileKt.sha256(new FileInputStream(file2));
            }
        } else {
            strSha256 = null;
        }
        String str2 = (String) function0.invoke();
        String str3 = (String) SequencesKt.last(StringsKt.lineSequence(StringsKt.trimEnd(str2).toString()));
        if (!StringsKt__StringsJVMKt.startsWith(str3, "{", false)) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_KEEP_INSPECTION_UNCONFIRMED: missing native result");
            return null;
        }
        JSONObject jSONObject = new JSONObject(str3);
        File file3 = new File(file, "session.sha");
        Charset charset = Charsets.UTF_8;
        String strM = ErrorCode$EnumUnboxingLocalUtility.m(file3, charset);
        if (jSONObject.getInt("executorProtocol") != 2 || !jSONObject.getBoolean("compatible") || !Intrinsics.areEqual(jSONObject.getString("contractSha256"), str) || !Intrinsics.areEqual(jSONObject.getString("planSha256"), strM)) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_KEEP_INSPECTION_UNCONFIRMED: session binding");
            return null;
        }
        if (Files.isRegularFile(file2.toPath(), linkOption)) {
            long length2 = file2.length();
            if (1 <= length2 && length2 < 262145) {
                byte[] bytes = FilesKt.readBytes(file2);
                if (RomProfileKt.sha256(bytes).equals(strSha256)) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_ART_INSPECTION_STALE");
                    return null;
                }
                JSONObject jSONObject2 = new JSONObject(new String(bytes, charset));
                UUID.fromString(jSONObject2.getString("inspectionId"));
                if (!Intrinsics.areEqual(jSONObject2.getString("session"), file.getName()) || !Intrinsics.areEqual(jSONObject2.getString("profileSha256"), romProfile.hash) || !Intrinsics.areEqual(jSONObject2.getString("contractSha256"), str) || !Intrinsics.areEqual(jSONObject2.getString("planSha256"), strM) || !Intrinsics.areEqual(jSONObject2.getString("probeApkSha256"), StringsKt.trim(FilesKt.readText(new File(file, "users.apk.sha"), charset)).toString())) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_ART_INSPECTION_BINDING");
                    return null;
                }
                if (!jSONObject2.getBoolean("compatible")) {
                    String string = jSONObject2.getString("reason");
                    string.getClass();
                    Util$$ExternalSyntheticLambda2.m((Object) string);
                    return null;
                }
                SynchronizedLazyImpl synchronizedLazyImpl = ArtPolicy.glo16UprobestatsAnchors$delegate;
                JSONObject jSONObject3 = romProfile.artPolicy;
                if (jSONObject3 == null) {
                    Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                    return null;
                }
                JSONObject jSONObject4 = jSONObject2.getJSONObject("facts");
                jSONObject4.getClass();
                ArtPolicy.admit(jSONObject3, jSONObject4, false);
                return str2;
            }
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_ART_INSPECTION_MISSING");
        return null;
    }

    public static JSONObject preparedUsers$app(File file, String str, String str2, String str3) throws JSONException {
        file.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        File file2 = new File(file, "users.prepared.json");
        if (!Files.isSymbolicLink(file2.toPath())) {
            long length = file2.length();
            if (1 <= length && length < 2097153) {
                Charset charset = Charsets.UTF_8;
                JSONObject jSONObject = new JSONObject(FilesKt.readText(file2, charset));
                if (!Intrinsics.areEqual(jSONObject.getString("profileSha256"), str) || !Intrinsics.areEqual(jSONObject.getString("contractSha256"), str2) || !Intrinsics.areEqual(jSONObject.getString("planSha256"), str3) || !Intrinsics.areEqual(jSONObject.getString("session"), file.getName())) {
                    Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                    return null;
                }
                String string = StringsKt.trim(FilesKt.readText(new File(file, "users.apk.sha"), charset)).toString();
                String string2 = jSONObject.getString("probeApkSha256");
                if (!Intrinsics.areEqual(string2, string)) {
                    KeepUsersMain keepUsersMain = KeepUsersMain.INSTANCE;
                    string2.getClass();
                    if (!keepUsersMain.priorObserverApk$app(file, string2, string)) {
                        Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                        return null;
                    }
                }
                JSONObject jSONObject2 = new JSONObject(FilesKt.readText(new File(file, "effective-contract.json"), charset));
                JSONObject jSONObject3 = jSONObject2.getJSONObject("userPolicy");
                Set set = KeepUserPolicy.STOPPED_SECONDARY_TYPES;
                JSONObject jSONObject4 = jSONObject.getJSONObject("snapshot");
                jSONObject4.getClass();
                jSONObject3.getClass();
                OemDormantSecondary oemDormantSecondary = OemDormantSecondary.INSTANCE;
                KeepUserPolicy.classify(jSONObject4, jSONObject3, OemDormantSecondary.appliesToContract(jSONObject2), OemDormantSecondary.appliesToContract(jSONObject2), OemDormantSecondary.appliesToContract(jSONObject2));
                String string3 = jSONObject.getString("inventorySha256");
                JSONObject jSONObject5 = jSONObject.getJSONObject("snapshot");
                jSONObject5.getClass();
                byte[] bytes = KeepUserPolicy.stable(jSONObject5).getBytes(charset);
                bytes.getClass();
                if (Intrinsics.areEqual(string3, RomProfileKt.sha256(bytes))) {
                    return jSONObject;
                }
                Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                return null;
            }
        }
        Util$$ExternalSyntheticLambda2.m$1("Check failed.");
        return null;
    }

    public static List required(boolean z) {
        List list = required;
        if (!z) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!ArraysKt.toSet(new String[]{"odsign", "deferred_packages"}).contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.plus(arrayList, "art_boot_ready");
    }

    public static boolean requiresObservation(RomProfile romProfile) {
        romProfile.getClass();
        return romProfile.getKeepLab() && !romProfile.getInstallCommittedCompletion();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x025c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0296  */
    /* JADX WARN: Code duplicated, block: B:107:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:108:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:116:0x02db  */
    /* JADX WARN: Code duplicated, block: B:118:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:129:0x034a  */
    /* JADX WARN: Code duplicated, block: B:130:0x0354  */
    /* JADX WARN: Code duplicated, block: B:132:0x0362  */
    /* JADX WARN: Code duplicated, block: B:137:0x0385  */
    /* JADX WARN: Code duplicated, block: B:142:0x0397  */
    /* JADX WARN: Code duplicated, block: B:146:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:159:0x0419 A[LOOP:5: B:157:0x0413->B:159:0x0419, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:185:0x024b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x0237 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x02cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x02c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:? A[LOOP:3: B:103:0x0290->B:191:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x040b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x03a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x0405 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x0391 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x0391 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:77:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:78:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:87:0x0215  */
    /* JADX WARN: Code duplicated, block: B:91:0x021e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0229  */
    /* JADX WARN: Code duplicated, block: B:97:0x023d  */
    public static void stageProbe(Context context, File file, RomProfile romProfile) throws JSONException, IOException {
        JSONObject jSONObject;
        boolean z;
        String str;
        boolean z2;
        boolean z3;
        Iterator it;
        String str2;
        File file2;
        String text;
        File file3;
        Path path;
        LinkOption linkOption;
        Iterator it2;
        String string;
        File file4;
        Path path2;
        LinkOption linkOption2;
        String str3;
        String string2;
        String strM;
        File file5;
        String[] list;
        String[] strArr;
        RawJobDiskFacts rawJobDiskFactsScanDiskFacts;
        boolean zEvaluateIncompleteLauncherPrepare;
        context.getClass();
        file.getClass();
        romProfile.getClass();
        if (!romProfile.getPublicOem() && romProfile.cloneUserPolicy == null && !romProfile.getTargetBootArt()) {
            return;
        }
        List listListOf = UnsignedKt.listOf((Object[]) new String[]{"worker.requested", "write.started", "quarantine.requested", "done"});
        String str4 = "Check failed.";
        if (!listListOf.isEmpty()) {
            Iterator it3 = listListOf.iterator();
            while (it3.hasNext()) {
                if (ErrorCode$EnumUnboxingLocalUtility.m725m(file, (String) it3.next())) {
                    Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                    return;
                }
            }
        }
        String str5 = context.getApplicationInfo().sourceDir;
        File file6 = new File(context.createDeviceProtectedStorageContext().getNoBackupFilesDir(), ObjectListKt$$ExternalSyntheticOutline0.m("keep-profile-probes/", file.getName()));
        str5.getClass();
        String strSha256 = RomProfileKt.sha256(new FileInputStream(new File(str5)));
        JSONObject jSONObject2 = romProfile.dormantSecondaryTrial;
        HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
        String name = file.getName();
        name.getClass();
        String str6 = romProfile.hash;
        str6.getClass();
        boolean zGlo = DormantSecondaryAdmission.glo(name, str6);
        SimUpgrade simUpgrade = JobStore.Companion;
        Map mapMapOf = MapsKt__MapsKt.mapOf(new Pair("users.apk", str5), new Pair("users.apk.sha", strSha256));
        Iterator it4 = mapMapOf.keySet().iterator();
        while (true) {
            String str7 = "CMT_USERS_PROBE_CODE_CHANGED";
            if (it4.hasNext()) {
                File file7 = new File(file, (String) it4.next());
                Path path3 = file7.toPath();
                LinkOption linkOption3 = LinkOption.NOFOLLOW_LINKS;
                String str8 = str4;
                if (!Files.notExists(path3, linkOption3)) {
                    if (Files.isRegularFile(file7.toPath(), linkOption3)) {
                        long length = file7.length();
                        if (1 > length || length >= 4097) {
                        }
                    }
                    Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_PROBE_CODE_CHANGED");
                    return;
                }
                str4 = str8;
            } else {
                String str9 = str4;
                File file8 = new File(file, "users.before.json");
                HistoricalSessionPolicy historicalSessionPolicy2 = HistoricalSessionPolicy.INSTANCE;
                boolean z4 = DormantSecondaryAdmission.applies(jSONObject2) && ErrorCode$EnumUnboxingLocalUtility.m725m(file, "users.before.json");
                if (z4) {
                    if (Files.isRegularFile(file8.toPath(), LinkOption.NOFOLLOW_LINKS)) {
                        long length2 = file8.length();
                        jSONObject = (1 <= length2 && length2 < 2097153) ? new JSONObject(FilesKt.readText(file8, Charsets.UTF_8)) : null;
                    }
                    Util$$ExternalSyntheticLambda2.m$1(str9);
                    return;
                }
                if (!mapMapOf.isEmpty()) {
                    Iterator it5 = mapMapOf.entrySet().iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            Map.Entry entry = (Map.Entry) it5.next();
                            z = z4;
                            String str10 = (String) entry.getKey();
                            str = str7;
                            String str11 = (String) entry.getValue();
                            Iterator it6 = it5;
                            File file9 = new File(file, str10);
                            if (!file9.exists()) {
                                file9 = null;
                            }
                            String text2 = file9 != null ? FilesKt.readText(file9, Charsets.UTF_8) : null;
                            if (text2 == null || text2.equals(str11)) {
                                it5 = it6;
                                str7 = str;
                                z4 = z;
                            }
                        } else {
                            z = z4;
                            str = str7;
                            if (jSONObject != null) {
                            }
                        }
                        if (!z) {
                            SimUpgrade simUpgrade2 = JobStore.Companion;
                            rawJobDiskFactsScanDiskFacts = SessionLedger.scanDiskFacts(file);
                            if (rawJobDiskFactsScanDiskFacts.isDirectory) {
                                z2 = true;
                                zEvaluateIncompleteLauncherPrepare = SessionLedger.evaluateIncompleteLauncherPrepare(file, rawJobDiskFactsScanDiskFacts, true);
                            } else {
                                zEvaluateIncompleteLauncherPrepare = false;
                                z2 = true;
                            }
                            if (zEvaluateIncompleteLauncherPrepare) {
                            }
                            SimUpgrade simUpgrade3 = JobStore.Companion;
                            SimUpgrade.requireObserverRefreshReady(file, jSONObject2, zGlo, z2);
                            if (z3) {
                                file5 = new File(file, ObjectListKt$$ExternalSyntheticOutline0.m("launcher-prepare-before-", ErrorCode$EnumUnboxingLocalUtility.m(new File(file, "users.apk.sha"), Charsets.UTF_8)));
                                stageProbeCode$backupAndRemove(file5, new File(file6, "request.json"), "user0.request.json", 16384L);
                                stageProbeCode$backupAndRemove(file5, new File(file, "users.0.proof.json"), "users.0.proof.json", 16384L);
                                list = file.list();
                                if (list == null) {
                                    list = new String[0];
                                }
                                strArr = list;
                                if (strArr.length != 0) {
                                    strArr = (Comparable[]) Arrays.copyOf(strArr, strArr.length);
                                    if (strArr.length > 1) {
                                        Arrays.sort(strArr);
                                    }
                                }
                                List<String> listAsList = Arrays.asList(strArr);
                                listAsList.getClass();
                                for (String str12 : listAsList) {
                                    if (ErrorCode$EnumUnboxingLocalUtility.m$1(str12, "users\\.(0|995|996|997|998|999)\\.intent\\.json", str12)) {
                                        stageProbeCode$backupAndRemove(file5, new File(file, str12), str12, 16384L);
                                    }
                                }
                                stageProbeCode$backupAndRemove(file5, file8, "users.before.json", 2097152L);
                            }
                            if (jSONObject != null) {
                                it2 = MapsKt__MapsKt.mapOf(new Pair("session", ""), new Pair("profileSha256", "profile.sha"), new Pair("contractSha256", "effective-contract.sha"), new Pair("planSha256", "session.sha")).entrySet().iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        string = jSONObject.getString("probeApkSha256");
                                        if (ErrorCode$EnumUnboxingLocalUtility.m$1(string, "[a-f0-9]{64}", string)) {
                                            Util$$ExternalSyntheticLambda2.m$1(str9);
                                            return;
                                        }
                                        Charset charset = Charsets.UTF_8;
                                        byte[] bytes = string.getBytes(charset);
                                        bytes.getClass();
                                        File file10 = new File(file, "users.apk.sha.before-".concat(RomProfileKt.sha256(bytes)));
                                        if (string.equals(strSha256)) {
                                        }
                                        file4 = new File(file, "users.before.json.before-".concat(RomProfileKt.sha256(FilesKt.readBytes(file8))));
                                        path2 = file4.toPath();
                                        linkOption2 = LinkOption.NOFOLLOW_LINKS;
                                        if (Files.exists(path2, linkOption2)) {
                                            if (Files.isRegularFile(file4.toPath(), linkOption2)) {
                                            }
                                            Util$$ExternalSyntheticLambda2.m$1(str9);
                                            return;
                                        } else {
                                            SimUpgrade simUpgrade4 = JobStore.Companion;
                                            SimUpgrade.atomic(file4, FilesKt.readBytes(file8));
                                        }
                                        SimUpgrade simUpgrade5 = JobStore.Companion;
                                        String string3 = jSONObject.put("probeApkSha256", strSha256).toString();
                                        string3.getClass();
                                        SimUpgrade.atomic(file8, string3);
                                        break;
                                    }
                                    Map.Entry entry2 = (Map.Entry) it2.next();
                                    String str13 = (String) entry2.getKey();
                                    str3 = (String) entry2.getValue();
                                    string2 = jSONObject.getString(str13);
                                    if (str3.length() == 0) {
                                        strM = file.getName();
                                    } else {
                                        strM = ErrorCode$EnumUnboxingLocalUtility.m(new File(file, str3), Charsets.UTF_8);
                                    }
                                    if (Intrinsics.areEqual(string2, strM)) {
                                        Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_SESSION_CHANGED");
                                        return;
                                    }
                                }
                            }
                            it = mapMapOf.keySet().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    for (Map.Entry entry3 : mapMapOf.entrySet()) {
                                        String str14 = (String) entry3.getKey();
                                        String str15 = (String) entry3.getValue();
                                        SimUpgrade simUpgrade6 = JobStore.Companion;
                                        SimUpgrade.atomic(new File(file, str14), str15);
                                    }
                                    break;
                                    break;
                                }
                                str2 = (String) it.next();
                                file2 = new File(file, str2);
                                if (file2.exists()) {
                                    Charset charset2 = Charsets.UTF_8;
                                    text = FilesKt.readText(file2, charset2);
                                    byte[] bytes2 = text.getBytes(charset2);
                                    bytes2.getClass();
                                    file3 = new File(file, str2 + ".before-" + RomProfileKt.sha256(bytes2));
                                    path = file3.toPath();
                                    linkOption = LinkOption.NOFOLLOW_LINKS;
                                    if (Files.notExists(path, linkOption)) {
                                    }
                                    if (!file3.exists()) {
                                        SimUpgrade simUpgrade7 = JobStore.Companion;
                                        SimUpgrade.atomic(file3, text);
                                    }
                                }
                            }
                        } else {
                            z2 = true;
                        }
                        SimUpgrade simUpgrade8 = JobStore.Companion;
                        SimUpgrade.requireObserverRefreshReady(file, jSONObject2, zGlo, z2);
                        if (z3) {
                            file5 = new File(file, ObjectListKt$$ExternalSyntheticOutline0.m("launcher-prepare-before-", ErrorCode$EnumUnboxingLocalUtility.m(new File(file, "users.apk.sha"), Charsets.UTF_8)));
                            stageProbeCode$backupAndRemove(file5, new File(file6, "request.json"), "user0.request.json", 16384L);
                            stageProbeCode$backupAndRemove(file5, new File(file, "users.0.proof.json"), "users.0.proof.json", 16384L);
                            list = file.list();
                            if (list == null) {
                                list = new String[0];
                            }
                            strArr = list;
                            if (strArr.length != 0) {
                                strArr = (Comparable[]) Arrays.copyOf(strArr, strArr.length);
                                if (strArr.length > 1) {
                                    Arrays.sort(strArr);
                                }
                            }
                            List<String> listAsList2 = Arrays.asList(strArr);
                            listAsList2.getClass();
                            while (r3.hasNext()) {
                                if (ErrorCode$EnumUnboxingLocalUtility.m$1(str12, "users\\.(0|995|996|997|998|999)\\.intent\\.json", str12)) {
                                    stageProbeCode$backupAndRemove(file5, new File(file, str12), str12, 16384L);
                                }
                            }
                            stageProbeCode$backupAndRemove(file5, file8, "users.before.json", 2097152L);
                        }
                        if (jSONObject != null) {
                            it2 = MapsKt__MapsKt.mapOf(new Pair("session", ""), new Pair("profileSha256", "profile.sha"), new Pair("contractSha256", "effective-contract.sha"), new Pair("planSha256", "session.sha")).entrySet().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    string = jSONObject.getString("probeApkSha256");
                                    if (ErrorCode$EnumUnboxingLocalUtility.m$1(string, "[a-f0-9]{64}", string)) {
                                        Util$$ExternalSyntheticLambda2.m$1(str9);
                                        return;
                                    }
                                    Charset charset3 = Charsets.UTF_8;
                                    byte[] bytes3 = string.getBytes(charset3);
                                    bytes3.getClass();
                                    File file11 = new File(file, "users.apk.sha.before-".concat(RomProfileKt.sha256(bytes3)));
                                    if (string.equals(strSha256)) {
                                    }
                                    file4 = new File(file, "users.before.json.before-".concat(RomProfileKt.sha256(FilesKt.readBytes(file8))));
                                    path2 = file4.toPath();
                                    linkOption2 = LinkOption.NOFOLLOW_LINKS;
                                    if (Files.exists(path2, linkOption2)) {
                                        if (Files.isRegularFile(file4.toPath(), linkOption2)) {
                                        }
                                        Util$$ExternalSyntheticLambda2.m$1(str9);
                                        return;
                                    } else {
                                        SimUpgrade simUpgrade9 = JobStore.Companion;
                                        SimUpgrade.atomic(file4, FilesKt.readBytes(file8));
                                    }
                                    SimUpgrade simUpgrade10 = JobStore.Companion;
                                    String string4 = jSONObject.put("probeApkSha256", strSha256).toString();
                                    string4.getClass();
                                    SimUpgrade.atomic(file8, string4);
                                    break;
                                }
                                Map.Entry entry4 = (Map.Entry) it2.next();
                                String str16 = (String) entry4.getKey();
                                str3 = (String) entry4.getValue();
                                string2 = jSONObject.getString(str16);
                                if (str3.length() == 0) {
                                    strM = file.getName();
                                } else {
                                    strM = ErrorCode$EnumUnboxingLocalUtility.m(new File(file, str3), Charsets.UTF_8);
                                }
                                if (Intrinsics.areEqual(string2, strM)) {
                                    Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_SESSION_CHANGED");
                                    return;
                                }
                            }
                        }
                        it = mapMapOf.keySet().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                while (r3.hasNext()) {
                                    String str17 = (String) entry3.getKey();
                                    String str18 = (String) entry3.getValue();
                                    SimUpgrade simUpgrade11 = JobStore.Companion;
                                    SimUpgrade.atomic(new File(file, str17), str18);
                                }
                                break;
                                break;
                            }
                            str2 = (String) it.next();
                            file2 = new File(file, str2);
                            if (file2.exists()) {
                                Charset charset4 = Charsets.UTF_8;
                                text = FilesKt.readText(file2, charset4);
                                byte[] bytes4 = text.getBytes(charset4);
                                bytes4.getClass();
                                file3 = new File(file, str2 + ".before-" + RomProfileKt.sha256(bytes4));
                                path = file3.toPath();
                                linkOption = LinkOption.NOFOLLOW_LINKS;
                                if (Files.notExists(path, linkOption)) {
                                }
                                if (!file3.exists()) {
                                    SimUpgrade simUpgrade12 = JobStore.Companion;
                                    SimUpgrade.atomic(file3, text);
                                }
                            }
                        }
                    }
                } else {
                    z = z4;
                    str = str7;
                    if (jSONObject != null && !Intrinsics.areEqual(jSONObject.getString("probeApkSha256"), strSha256)) {
                        if (!z) {
                            SimUpgrade simUpgrade13 = JobStore.Companion;
                            rawJobDiskFactsScanDiskFacts = SessionLedger.scanDiskFacts(file);
                            if (rawJobDiskFactsScanDiskFacts.isDirectory) {
                                zEvaluateIncompleteLauncherPrepare = false;
                                z2 = true;
                            } else {
                                z2 = true;
                                zEvaluateIncompleteLauncherPrepare = SessionLedger.evaluateIncompleteLauncherPrepare(file, rawJobDiskFactsScanDiskFacts, true);
                            }
                            z3 = zEvaluateIncompleteLauncherPrepare ? z2 : false;
                            SimUpgrade simUpgrade14 = JobStore.Companion;
                            SimUpgrade.requireObserverRefreshReady(file, jSONObject2, zGlo, z2);
                            if (z3) {
                                file5 = new File(file, ObjectListKt$$ExternalSyntheticOutline0.m("launcher-prepare-before-", ErrorCode$EnumUnboxingLocalUtility.m(new File(file, "users.apk.sha"), Charsets.UTF_8)));
                                stageProbeCode$backupAndRemove(file5, new File(file6, "request.json"), "user0.request.json", 16384L);
                                stageProbeCode$backupAndRemove(file5, new File(file, "users.0.proof.json"), "users.0.proof.json", 16384L);
                                list = file.list();
                                if (list == null) {
                                    list = new String[0];
                                }
                                strArr = list;
                                if (strArr.length != 0) {
                                    strArr = (Comparable[]) Arrays.copyOf(strArr, strArr.length);
                                    if (strArr.length > 1) {
                                        Arrays.sort(strArr);
                                    }
                                }
                                List<String> listAsList3 = Arrays.asList(strArr);
                                listAsList3.getClass();
                                while (r3.hasNext()) {
                                    if (ErrorCode$EnumUnboxingLocalUtility.m$1(str12, "users\\.(0|995|996|997|998|999)\\.intent\\.json", str12)) {
                                        stageProbeCode$backupAndRemove(file5, new File(file, str12), str12, 16384L);
                                    }
                                }
                                stageProbeCode$backupAndRemove(file5, file8, "users.before.json", 2097152L);
                            }
                            if (jSONObject != null) {
                                it2 = MapsKt__MapsKt.mapOf(new Pair("session", ""), new Pair("profileSha256", "profile.sha"), new Pair("contractSha256", "effective-contract.sha"), new Pair("planSha256", "session.sha")).entrySet().iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        string = jSONObject.getString("probeApkSha256");
                                        if (ErrorCode$EnumUnboxingLocalUtility.m$1(string, "[a-f0-9]{64}", string)) {
                                            Util$$ExternalSyntheticLambda2.m$1(str9);
                                            return;
                                        }
                                        Charset charset5 = Charsets.UTF_8;
                                        byte[] bytes5 = string.getBytes(charset5);
                                        bytes5.getClass();
                                        File file12 = new File(file, "users.apk.sha.before-".concat(RomProfileKt.sha256(bytes5)));
                                        if (string.equals(strSha256) && !string.equals(FilesKt.readText(new File(file, "users.apk.sha"), charset5)) && (!Files.isRegularFile(file12.toPath(), LinkOption.NOFOLLOW_LINKS) || !FilesKt.readText(file12, charset5).equals(string))) {
                                            Util$$ExternalSyntheticLambda2.m$1(str);
                                            return;
                                        }
                                        file4 = new File(file, "users.before.json.before-".concat(RomProfileKt.sha256(FilesKt.readBytes(file8))));
                                        path2 = file4.toPath();
                                        linkOption2 = LinkOption.NOFOLLOW_LINKS;
                                        if (Files.exists(path2, linkOption2)) {
                                            SimUpgrade simUpgrade15 = JobStore.Companion;
                                            SimUpgrade.atomic(file4, FilesKt.readBytes(file8));
                                        } else if (Files.isRegularFile(file4.toPath(), linkOption2) || !Arrays.equals(FilesKt.readBytes(file4), FilesKt.readBytes(file8))) {
                                            Util$$ExternalSyntheticLambda2.m$1(str9);
                                            return;
                                        }
                                        SimUpgrade simUpgrade16 = JobStore.Companion;
                                        String string5 = jSONObject.put("probeApkSha256", strSha256).toString();
                                        string5.getClass();
                                        SimUpgrade.atomic(file8, string5);
                                        break;
                                    }
                                    Map.Entry entry5 = (Map.Entry) it2.next();
                                    String str19 = (String) entry5.getKey();
                                    str3 = (String) entry5.getValue();
                                    string2 = jSONObject.getString(str19);
                                    if (str3.length() == 0) {
                                        strM = file.getName();
                                    } else {
                                        strM = ErrorCode$EnumUnboxingLocalUtility.m(new File(file, str3), Charsets.UTF_8);
                                    }
                                    if (Intrinsics.areEqual(string2, strM)) {
                                        Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_SESSION_CHANGED");
                                        return;
                                    }
                                }
                            }
                            it = mapMapOf.keySet().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    while (r3.hasNext()) {
                                        String str110 = (String) entry3.getKey();
                                        String str111 = (String) entry3.getValue();
                                        SimUpgrade simUpgrade17 = JobStore.Companion;
                                        SimUpgrade.atomic(new File(file, str110), str111);
                                    }
                                    break;
                                }
                                str2 = (String) it.next();
                                file2 = new File(file, str2);
                                if (file2.exists()) {
                                    Charset charset6 = Charsets.UTF_8;
                                    text = FilesKt.readText(file2, charset6);
                                    byte[] bytes6 = text.getBytes(charset6);
                                    bytes6.getClass();
                                    file3 = new File(file, str2 + ".before-" + RomProfileKt.sha256(bytes6));
                                    path = file3.toPath();
                                    linkOption = LinkOption.NOFOLLOW_LINKS;
                                    if (Files.notExists(path, linkOption) && !(Files.isRegularFile(file3.toPath(), linkOption) && FilesKt.readText(file3, charset6).equals(text))) {
                                        Util$$ExternalSyntheticLambda2.m$1(str9);
                                        return;
                                    } else if (!file3.exists()) {
                                        SimUpgrade simUpgrade18 = JobStore.Companion;
                                        SimUpgrade.atomic(file3, text);
                                    }
                                }
                            }
                        } else {
                            z2 = true;
                        }
                        SimUpgrade simUpgrade19 = JobStore.Companion;
                        SimUpgrade.requireObserverRefreshReady(file, jSONObject2, zGlo, z2);
                        if (z3) {
                            file5 = new File(file, ObjectListKt$$ExternalSyntheticOutline0.m("launcher-prepare-before-", ErrorCode$EnumUnboxingLocalUtility.m(new File(file, "users.apk.sha"), Charsets.UTF_8)));
                            stageProbeCode$backupAndRemove(file5, new File(file6, "request.json"), "user0.request.json", 16384L);
                            stageProbeCode$backupAndRemove(file5, new File(file, "users.0.proof.json"), "users.0.proof.json", 16384L);
                            list = file.list();
                            if (list == null) {
                                list = new String[0];
                            }
                            strArr = list;
                            if (strArr.length != 0) {
                                strArr = (Comparable[]) Arrays.copyOf(strArr, strArr.length);
                                if (strArr.length > 1) {
                                    Arrays.sort(strArr);
                                }
                            }
                            List<String> listAsList4 = Arrays.asList(strArr);
                            listAsList4.getClass();
                            while (r3.hasNext()) {
                                if (ErrorCode$EnumUnboxingLocalUtility.m$1(str12, "users\\.(0|995|996|997|998|999)\\.intent\\.json", str12)) {
                                    stageProbeCode$backupAndRemove(file5, new File(file, str12), str12, 16384L);
                                }
                            }
                            stageProbeCode$backupAndRemove(file5, file8, "users.before.json", 2097152L);
                        }
                        if (jSONObject != null) {
                            it2 = MapsKt__MapsKt.mapOf(new Pair("session", ""), new Pair("profileSha256", "profile.sha"), new Pair("contractSha256", "effective-contract.sha"), new Pair("planSha256", "session.sha")).entrySet().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    string = jSONObject.getString("probeApkSha256");
                                    if (ErrorCode$EnumUnboxingLocalUtility.m$1(string, "[a-f0-9]{64}", string)) {
                                        Util$$ExternalSyntheticLambda2.m$1(str9);
                                        return;
                                    }
                                    Charset charset7 = Charsets.UTF_8;
                                    byte[] bytes7 = string.getBytes(charset7);
                                    bytes7.getClass();
                                    File file13 = new File(file, "users.apk.sha.before-".concat(RomProfileKt.sha256(bytes7)));
                                    if (string.equals(strSha256)) {
                                    }
                                    file4 = new File(file, "users.before.json.before-".concat(RomProfileKt.sha256(FilesKt.readBytes(file8))));
                                    path2 = file4.toPath();
                                    linkOption2 = LinkOption.NOFOLLOW_LINKS;
                                    if (Files.exists(path2, linkOption2)) {
                                        if (Files.isRegularFile(file4.toPath(), linkOption2)) {
                                        }
                                        Util$$ExternalSyntheticLambda2.m$1(str9);
                                        return;
                                    } else {
                                        SimUpgrade simUpgrade110 = JobStore.Companion;
                                        SimUpgrade.atomic(file4, FilesKt.readBytes(file8));
                                    }
                                    SimUpgrade simUpgrade111 = JobStore.Companion;
                                    String string6 = jSONObject.put("probeApkSha256", strSha256).toString();
                                    string6.getClass();
                                    SimUpgrade.atomic(file8, string6);
                                    break;
                                }
                                Map.Entry entry6 = (Map.Entry) it2.next();
                                String str112 = (String) entry6.getKey();
                                str3 = (String) entry6.getValue();
                                string2 = jSONObject.getString(str112);
                                if (str3.length() == 0) {
                                    strM = file.getName();
                                } else {
                                    strM = ErrorCode$EnumUnboxingLocalUtility.m(new File(file, str3), Charsets.UTF_8);
                                }
                                if (Intrinsics.areEqual(string2, strM)) {
                                    Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_SESSION_CHANGED");
                                    return;
                                }
                            }
                        }
                        it = mapMapOf.keySet().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                while (r3.hasNext()) {
                                    String str113 = (String) entry3.getKey();
                                    String str114 = (String) entry3.getValue();
                                    SimUpgrade simUpgrade112 = JobStore.Companion;
                                    SimUpgrade.atomic(new File(file, str113), str114);
                                }
                                break;
                                break;
                            }
                            str2 = (String) it.next();
                            file2 = new File(file, str2);
                            if (file2.exists()) {
                                Charset charset8 = Charsets.UTF_8;
                                text = FilesKt.readText(file2, charset8);
                                byte[] bytes8 = text.getBytes(charset8);
                                bytes8.getClass();
                                file3 = new File(file, str2 + ".before-" + RomProfileKt.sha256(bytes8));
                                path = file3.toPath();
                                linkOption = LinkOption.NOFOLLOW_LINKS;
                                if (Files.notExists(path, linkOption)) {
                                }
                                if (!file3.exists()) {
                                    SimUpgrade simUpgrade113 = JobStore.Companion;
                                    SimUpgrade.atomic(file3, text);
                                }
                            }
                        }
                    }
                }
                Iterator it7 = MapsKt__MapsKt.mapOf(new Pair("users.profile.json", new String(romProfile.raw, Charsets.UTF_8)), new Pair("users.apk", str5), new Pair("users.apk.sha", RomProfileKt.sha256(new FileInputStream(new File(str5))))).entrySet().iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        return;
                    }
                    Map.Entry entry7 = (Map.Entry) it7.next();
                    String str20 = (String) entry7.getKey();
                    String str21 = (String) entry7.getValue();
                    File file14 = new File(file, str20);
                    if (Files.isSymbolicLink(file14.toPath())) {
                        Util$$ExternalSyntheticLambda2.m$1(str9);
                        return;
                    } else if (!file14.exists()) {
                        SimUpgrade simUpgrade20 = JobStore.Companion;
                        str21.getClass();
                        SimUpgrade.atomic(file14, str21);
                    } else if (!FilesKt.readText(file14, Charsets.UTF_8).equals(str21)) {
                        Util$$ExternalSyntheticLambda2.m$1(str);
                        return;
                    }
                }
            }
        }
    }

    public static final void stageProbeCode$backupAndRemove(File file, File file2, String str, long j) throws IOException {
        Path path = file2.toPath();
        LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
        if (Files.notExists(path, linkOption)) {
            return;
        }
        if (Files.isRegularFile(file2.toPath(), linkOption)) {
            long length = file2.length();
            if (1 <= length && length <= j) {
                byte[] bytes = FilesKt.readBytes(file2);
                File file3 = new File(file, str);
                if (Files.notExists(file3.toPath(), linkOption)) {
                    SimUpgrade simUpgrade = JobStore.Companion;
                    SimUpgrade.atomic(file3, bytes);
                } else if (!Files.isRegularFile(file3.toPath(), linkOption) || !Arrays.equals(FilesKt.readBytes(file3), bytes)) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_PROBE_CODE_CHANGED");
                    return;
                }
                Files.delete(file2.toPath());
                return;
            }
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_PROBE_CODE_CHANGED");
    }
}
