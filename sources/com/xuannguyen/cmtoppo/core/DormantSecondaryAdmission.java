package com.xuannguyen.cmtoppo.core;

import android.system.ErrnoException;
import android.system.Os;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.unit.DpKt;
import androidx.core.os.BundleKt;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class DormantSecondaryAdmission {
    public static final LinkedHashMap original = MapsKt__MapsKt.linkedMapOf(new Pair("session", "68e93028-3805-44ff-aa02-0ac9a151fe0c"), new Pair("profileSha256", "ac56b032921ec0c6a974272decd6dfeee44c4ed92fd795ee558f5521ce1bfc94"), new Pair("contractSha256", "47641f7dae6208ed47f5a1d5267946f89f6c381c5ea403a15ac7d5a28771e22f"), new Pair("planSha256", "5718b10e901f3858ff109d10d2ff38ee4d39cbcb04225f3a7aa29c9c2377b3cf"), new Pair("probeApkSha256", "3366111b7566806ef909485d81988b6189c614a4e93518f29d78a8ea504414a2"));
    public static final LinkedHashMap x8Original = MapsKt__MapsKt.linkedMapOf(new Pair("session", "acbf366d-2104-4851-9f6c-3f9b88bedd2d"), new Pair("profileSha256", "5f81e870a3f5aa32f9f897593ea22ab7619065ab1f8df0ccd23d2771f8407df5"), new Pair("contractSha256", "e697499f9bec10b14702013a68015b7fe95fa8b432a7a1834d8eb5b381b2c15f"), new Pair("planSha256", "fb3899ca3ede1b56a16f92d466c5b46314ea6e563cebed4b25fdf7d8897a8bbd"), new Pair("probeApkSha256", "256e93c777b50c882dd13d65aa88130b9312465cf361e897da9c58aef1cc4aff"));
    public static final LinkedHashMap x8Cn16Original = MapsKt__MapsKt.linkedMapOf(new Pair("session", "4e0ebb8e-e566-488d-a872-2c817b0a3f15"), new Pair("profileSha256", "6f2dda3719b1e895b86761a998bfbb842dccfdf4f54ff48665d444cac575e2a3"), new Pair("contractSha256", "13a4513466b5ceece5eb0d8e9e64d6f200a550f42a08c4e98b7c94dc298a7389"), new Pair("planSha256", "26c6d3f336c6966dac5d2449e1f6be09dddbbab3b01f1b7c6a8380257e31b7a0"), new Pair("probeApkSha256", "2256a0c5cd9c95c81b34af4c1b01ffb04a81346f99f934d01aef2de3c4a6f5c7"));
    public static final LinkedHashMap x8ProReviewedOriginal = MapsKt__MapsKt.linkedMapOf(new Pair("session", "0474cca1-3b7c-423b-86ae-428851778d95"), new Pair("profileSha256", "5f81e870a3f5aa32f9f897593ea22ab7619065ab1f8df0ccd23d2771f8407df5"), new Pair("contractSha256", "e697499f9bec10b14702013a68015b7fe95fa8b432a7a1834d8eb5b381b2c15f"), new Pair("planSha256", "c217c3bc0e319955108a8b6892860425ff1c53918ead6d87b972e53e7f401e9a"), new Pair("probeApkSha256", "d6dfd7a17dd4778d547d57b41dc52e5d14fde0f09f7bd6c530a24005031131c2"));
    public static final LinkedHashMap gloOriginal = MapsKt__MapsKt.linkedMapOf(new Pair("session", "9a08f0d7-8391-4fbb-8e30-96403c803276"), new Pair("profileSha256", "e0f17ea14809f19281abe5b89eeb99a327edfb2e1a96acbbe411c1ffb4ce2aa0"), new Pair("contractSha256", "7ee0a15f0fff4285d10c8815faf49190b490fc0c2d86c479fcdc4ba4d2b053ba"), new Pair("planSha256", "a3e96cf9d09fe48ec46219683284ded0d9fb7ce3e8d293f26dd586bda1ed8e64"), new Pair("probeApkSha256", "4ff0d5db1537b06fa3d5da2467cb0d07a40b99baf028ddea63ceb09a05d32fa1"));

    public static boolean applies(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.optInt("schema", 1) == 2;
    }

    public static JSONObject binding(String str) throws JSONException {
        JSONObject jSONObjectM = ErrorCode$EnumUnboxingLocalUtility.m(1, "schema");
        for (Map.Entry entry : originalFor(str).entrySet()) {
            jSONObjectM.put((String) entry.getKey(), (String) entry.getValue());
        }
        return jSONObjectM;
    }

    public static String checkedTree(File file, String str) throws JSONException, IOException, ErrnoException {
        Object objCreateFailure;
        JSONObject jSONObjectInspect = PrivateTreeBackup.inspect(BundleKt.rootsForUser(10));
        String strFingerprint = PrivateTreeBackup.fingerprint(jSONObjectInspect);
        if (strFingerprint.equals(str)) {
            return strFingerprint;
        }
        JSONObject jSONObject = record(file, "preservation.backup.json", 2097152L).getJSONObject("backup");
        Path pathM = ErrorCode$EnumUnboxingLocalUtility.m(file, "preservation-private/user10.zip");
        String name = file.getName();
        name.getClass();
        JSONObject jSONObjectVerify = PrivateTreeBackup.verify(pathM, jSONObject, binding(name));
        if (Intrinsics.areEqual(file.getName(), "0474cca1-3b7c-423b-86ae-428851778d95") && str.equals("d8877075b218d6c175c28f47c1bd8e6a2c6dc2ff24ed671e6f5cf4390c8d3eef")) {
            try {
                objCreateFailure = Boolean.valueOf(PrivateTreeBackup.matchesSecureSettingsIds(new File(file, "preservation-private/user10.zip").toPath(), jSONObjectVerify, jSONObjectInspect, Paths.get("/data/system/users/10/settings_secure.xml", new String[0])));
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            Object obj = Boolean.FALSE;
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = obj;
            }
            if (((Boolean) objCreateFailure).booleanValue()) {
                if (PrivateTreeBackup.fingerprint(PrivateTreeBackup.inspect(BundleKt.rootsForUser(10))).equals(strFingerprint)) {
                    return str;
                }
                Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_ADMISSION_DE_CHANGED");
                return null;
            }
        }
        JSONObject jSONObjectPut = PrivateTreeBackup.difference(jSONObjectVerify, jSONObjectInspect).put("check", "CMT_SPACE_ADMISSION_DE_CHANGED");
        File file2 = new File(file, "preservation.de-diagnostic.json");
        if (Files.isSymbolicLink(file2.toPath())) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_ADMISSION_RECORD");
            return null;
        }
        SimUpgrade simUpgrade = JobStore.Companion;
        String string = jSONObjectPut.toString();
        string.getClass();
        SimUpgrade.atomic(file2, string);
        Os.chown(file2.getPath(), Os.stat(file.getPath()).st_uid, -1);
        Os.chmod(file2.getPath(), 384);
        ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$2(jSONObjectPut, "CMT_SPACE_ADMISSION_DE_CHANGED ");
        return null;
    }

    public static boolean glo(String str, String str2) {
        str2.getClass();
        return str.equals("9a08f0d7-8391-4fbb-8e30-96403c803276") && str2.equals("e0f17ea14809f19281abe5b89eeb99a327edfb2e1a96acbbe411c1ffb4ce2aa0");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static LinkedHashMap originalFor(String str) {
        switch (str.hashCode()) {
            case -1276465181:
                if (str.equals("0474cca1-3b7c-423b-86ae-428851778d95")) {
                    return x8ProReviewedOriginal;
                }
                break;
            case -10046946:
                if (str.equals("4e0ebb8e-e566-488d-a872-2c817b0a3f15")) {
                    return x8Cn16Original;
                }
                break;
            case 311517835:
                if (str.equals("acbf366d-2104-4851-9f6c-3f9b88bedd2d")) {
                    return x8Original;
                }
                break;
            case 1309950977:
                if (str.equals("9a08f0d7-8391-4fbb-8e30-96403c803276")) {
                    return gloOriginal;
                }
                break;
        }
        return original;
    }

    public static JSONObject record(File file, String str, long j) {
        File file2 = new File(file, str);
        if (Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS)) {
            long length = file2.length();
            if (1 <= length && length <= j) {
                return new JSONObject(FilesKt.readText(file2, Charsets.UTF_8));
            }
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_ADMISSION_RECORD");
        return null;
    }

    public static JSONObject requireArchive(File file) {
        String str;
        String str2;
        long j;
        List listListOf;
        file.getClass();
        boolean zAreEqual = Intrinsics.areEqual(file.getName(), "9a08f0d7-8391-4fbb-8e30-96403c803276");
        boolean zAreEqual2 = Intrinsics.areEqual(file.getName(), "0474cca1-3b7c-423b-86ae-428851778d95");
        boolean zAreEqual3 = Intrinsics.areEqual(file.getName(), "4e0ebb8e-e566-488d-a872-2c817b0a3f15");
        boolean zAreEqual4 = Intrinsics.areEqual(file.getName(), "acbf366d-2104-4851-9f6c-3f9b88bedd2d");
        if (!zAreEqual && !zAreEqual2 && !zAreEqual3 && !zAreEqual4 && !Intrinsics.areEqual(file.getName(), "68e93028-3805-44ff-aa02-0ac9a151fe0c")) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_ADMISSION_SESSION");
            return null;
        }
        JSONObject jSONObjectRecord = record(file, "preservation.prepared.json", 16384L);
        requireOriginal(jSONObjectRecord);
        if (Intrinsics.areEqual(jSONObjectRecord.getString("session"), file.getName()) && Intrinsics.areEqual(jSONObjectRecord.getString("state"), "PREPARATION_ONLY") && jSONObjectRecord.getBoolean("backupVerified") && !jSONObjectRecord.getBoolean("romWriteAllowed") && !jSONObjectRecord.getBoolean("dataRetentionAccepted")) {
            String string = jSONObjectRecord.getString("archiveSha256");
            if (zAreEqual2) {
                str = "77c95dcc6eec922b0703869a314e9af327a87dae4638d5c2fde1decdf379a64e";
            } else if (zAreEqual3) {
                str = "799707e92be7e14edd1fbab935a85d0868efb0fbb12d81d4074f0f8fc3304fe6";
            } else if (zAreEqual4) {
                str = "12dab71a65e7bd7d6091a325eca194617460228bc0007ea32967b19c9301b077";
            } else {
                str = zAreEqual ? "bbc64635deba6208fbd496cbff63ad5b64f20604a47db94dce6e5f0a527ca60d" : "e0a05ffd1fd9ca30ad906dbe12fa977a1cd4a5e73859d91699b7c35de4a00da2";
            }
            if (Intrinsics.areEqual(string, str)) {
                String string2 = jSONObjectRecord.getString("deTreeSha256");
                if (zAreEqual2) {
                    str2 = "d8877075b218d6c175c28f47c1bd8e6a2c6dc2ff24ed671e6f5cf4390c8d3eef";
                } else if (zAreEqual3) {
                    str2 = "3416b590a5ee591dd5db96834fb896c31f2ab038a47d895b9b76afe1aab5708c";
                } else if (zAreEqual4) {
                    str2 = "4af7be72aa1f5121b10665b748d376067721d88ac7cf7255a6f5eecc5b974198";
                } else {
                    str2 = zAreEqual ? "1ddb9b775e6ebf0aa37d9c883f10f67459c14821d0bfac31acb1a558c3da14b7" : "59da44acd836b995662caa9394e2d0bcbcec27be9325f3ae3aa2f4411e056474";
                }
                if (!Intrinsics.areEqual(string2, str2)) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_ADMISSION_DE_CHANGED");
                    return null;
                }
                long j2 = jSONObjectRecord.getLong("archiveBytes");
                if (zAreEqual2) {
                    j = 462134;
                } else if (zAreEqual3) {
                    j = 429242;
                } else if (zAreEqual4) {
                    j = 533182;
                } else {
                    j = zAreEqual ? 464015L : 469809L;
                }
                if (j2 != j) {
                    Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_ADMISSION_PREPARATION");
                    return null;
                }
                JSONArray jSONArray = jSONObjectRecord.getJSONArray("protectedUsers");
                if (zAreEqual2) {
                    listListOf = UnsignedKt.listOf((Object[]) new Integer[]{0, 996, 997, 998, 999});
                } else {
                    listListOf = zAreEqual4 ? UnsignedKt.listOf((Object) 0) : UnsignedKt.listOf((Object[]) new Integer[]{0, 999});
                }
                if (jSONArray.length() == listListOf.size()) {
                    IntRange intRangeUntil = UnsignedKt.until(0, jSONArray.length());
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
                    Iterator it = intRangeUntil.iterator();
                    while (true) {
                        IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
                        if (!intProgressionIterator.hasNext) {
                            break;
                        }
                        arrayList.add(Integer.valueOf(jSONArray.getJSONObject(intProgressionIterator.nextInt()).getInt("id")));
                    }
                    if (arrayList.equals(listListOf)) {
                        Iterable iterableUntil = UnsignedKt.until(0, jSONArray.length());
                        if (!(iterableUntil instanceof Collection) || !((Collection) iterableUntil).isEmpty()) {
                            Iterator it2 = iterableUntil.iterator();
                            while (true) {
                                IntProgressionIterator intProgressionIterator2 = (IntProgressionIterator) it2;
                                if (!intProgressionIterator2.hasNext) {
                                    break;
                                }
                                if (Intrinsics.areEqual(jSONArray.getJSONObject(intProgressionIterator2.nextInt()).getString("state"), "VERIFIED")) {
                                }
                            }
                        }
                        JSONObject jSONObjectRecord2 = record(file, "preservation.backup.json", 2097152L);
                        requireOriginal(jSONObjectRecord2);
                        if (!Intrinsics.areEqual(jSONObjectRecord2.getString("session"), file.getName())) {
                            Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                            return null;
                        }
                        JSONObject jSONObject = jSONObjectRecord2.getJSONObject("backup");
                        if (!Intrinsics.areEqual(jSONObject.getString("sha256"), jSONObjectRecord.getString("archiveSha256")) || !Intrinsics.areEqual(jSONObject.getString("treeSha256"), jSONObjectRecord.getString("deTreeSha256")) || jSONObject.getLong("bytes") != jSONObjectRecord.getLong("archiveBytes")) {
                            Util$$ExternalSyntheticLambda2.m$1("Check failed.");
                            return null;
                        }
                        Path pathM = ErrorCode$EnumUnboxingLocalUtility.m(file, "preservation-private/user10.zip");
                        String name = file.getName();
                        name.getClass();
                        PrivateTreeBackup.verify(pathM, jSONObject, binding(name));
                        return jSONObjectRecord;
                    }
                }
                Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_ADMISSION_PROOFS");
                return null;
            }
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_ADMISSION_PREPARATION");
        return null;
    }

    public static void requireOriginal(JSONObject jSONObject) {
        if (Intrinsics.areEqual(jSONObject.optString("session"), "9aa16818-799f-4fbe-996b-3e78d5083d1b")) {
            DpKt.requireProbe(jSONObject);
            return;
        }
        if (jSONObject.getInt("schema") == 1) {
            String string = jSONObject.getString("session");
            string.getClass();
            LinkedHashMap linkedHashMapOriginalFor = originalFor(string);
            if (linkedHashMapOriginalFor.isEmpty()) {
                return;
            }
            for (Map.Entry entry : linkedHashMapOriginalFor.entrySet()) {
                String str = (String) entry.getKey();
                if (Intrinsics.areEqual(jSONObject.getString(str), (String) entry.getValue())) {
                }
            }
            return;
        }
        Util$$ExternalSyntheticLambda2.m("CMT_SPACE_ADMISSION_BINDING");
    }

    public static void validate(JSONObject jSONObject) {
        String str;
        String str2;
        String str3;
        long j;
        String str4;
        jSONObject.getClass();
        if (DpKt.applies(jSONObject)) {
            DpKt.validate(jSONObject);
            return;
        }
        if (!ErrorCode$EnumUnboxingLocalUtility.m(jSONObject).equals(ArraysKt.toSet(new String[]{"schema", "session", "installation", "sourceBinding", "archiveSha256", "archiveBytes", "deTreeSha256"}))) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return;
        }
        boolean zX8ProReviewed = x8ProReviewed(jSONObject);
        boolean zX8Cn16 = x8Cn16(jSONObject);
        boolean zX8 = x8(jSONObject);
        if (applies(jSONObject)) {
            String string = jSONObject.getString("session");
            if (zX8ProReviewed) {
                str = "0474cca1-3b7c-423b-86ae-428851778d95";
            } else if (zX8Cn16) {
                str = "4e0ebb8e-e566-488d-a872-2c817b0a3f15";
            } else {
                str = zX8 ? "acbf366d-2104-4851-9f6c-3f9b88bedd2d" : "68e93028-3805-44ff-aa02-0ac9a151fe0c";
            }
            if (Intrinsics.areEqual(string, str)) {
                String string2 = jSONObject.getString("installation");
                if (zX8ProReviewed) {
                    str2 = "92af20f54a44d741991be117db7c18f444d6341c43e3ae91a2e0d2b60c49dd5f";
                } else if (zX8Cn16) {
                    str2 = "3806a6af854d435223a1e4d082ef5ac85c45a2433741b45bdaca1b26f0818bc5";
                } else {
                    str2 = zX8 ? "f7a67cc7c7b2473d1de4e6608a58a46327d92d6a52b9e2a7b794fc494aeea90b" : "4c879e44267d2ee0a8322f01f46acb7d7fcdeed157cb76969f919671bdf1cf12";
                }
                if (!Intrinsics.areEqual(string2, str2)) {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    return;
                }
                String string3 = jSONObject.getString("archiveSha256");
                if (zX8ProReviewed) {
                    str3 = "77c95dcc6eec922b0703869a314e9af327a87dae4638d5c2fde1decdf379a64e";
                } else if (zX8Cn16) {
                    str3 = "799707e92be7e14edd1fbab935a85d0868efb0fbb12d81d4074f0f8fc3304fe6";
                } else {
                    str3 = zX8 ? "12dab71a65e7bd7d6091a325eca194617460228bc0007ea32967b19c9301b077" : "e0a05ffd1fd9ca30ad906dbe12fa977a1cd4a5e73859d91699b7c35de4a00da2";
                }
                if (!Intrinsics.areEqual(string3, str3)) {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    return;
                }
                long j2 = jSONObject.getLong("archiveBytes");
                if (zX8ProReviewed) {
                    j = 462134;
                } else if (zX8Cn16) {
                    j = 429242;
                } else {
                    j = zX8 ? 533182L : 469809L;
                }
                if (j2 != j) {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    return;
                }
                String string4 = jSONObject.getString("deTreeSha256");
                if (zX8ProReviewed) {
                    str4 = "d8877075b218d6c175c28f47c1bd8e6a2c6dc2ff24ed671e6f5cf4390c8d3eef";
                } else if (zX8Cn16) {
                    str4 = "3416b590a5ee591dd5db96834fb896c31f2ab038a47d895b9b76afe1aab5708c";
                } else {
                    str4 = zX8 ? "4af7be72aa1f5121b10665b748d376067721d88ac7cf7255a6f5eecc5b974198" : "59da44acd836b995662caa9394e2d0bcbcec27be9325f3ae3aa2f4411e056474";
                }
                if (!Intrinsics.areEqual(string4, str4)) {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    return;
                }
                JSONObject jSONObject2 = jSONObject.getJSONObject("sourceBinding");
                Set setM = ErrorCode$EnumUnboxingLocalUtility.m(jSONObject2);
                String string5 = jSONObject.getString("session");
                string5.getClass();
                Set setKeySet = originalFor(string5).keySet();
                setKeySet.getClass();
                LinkedHashSet linkedHashSet = new LinkedHashSet(MapsKt__MapsKt.mapCapacity(setKeySet.size() + 1));
                linkedHashSet.addAll(setKeySet);
                linkedHashSet.add("schema");
                if (!setM.equals(linkedHashSet)) {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    return;
                }
                requireOriginal(jSONObject2);
                if (Intrinsics.areEqual(jSONObject2.getString("session"), jSONObject.getString("session"))) {
                    return;
                }
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                return;
            }
        }
        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
    }

    public static boolean x8(JSONObject jSONObject) {
        if (applies(jSONObject)) {
            return CollectionsKt.contains(ArraysKt.toSet(new String[]{"acbf366d-2104-4851-9f6c-3f9b88bedd2d", "4e0ebb8e-e566-488d-a872-2c817b0a3f15", "0474cca1-3b7c-423b-86ae-428851778d95"}), jSONObject != null ? jSONObject.optString("session") : null);
        }
        return false;
    }

    public static boolean x8Cn16(JSONObject jSONObject) {
        if (applies(jSONObject)) {
            return Intrinsics.areEqual(jSONObject != null ? jSONObject.optString("session") : null, "4e0ebb8e-e566-488d-a872-2c817b0a3f15");
        }
        return false;
    }

    public static boolean x8ProReviewed(JSONObject jSONObject) {
        if (applies(jSONObject)) {
            return Intrinsics.areEqual(jSONObject != null ? jSONObject.optString("session") : null, "0474cca1-3b7c-423b-86ae-428851778d95");
        }
        return false;
    }

    public static void requireArchive(File file, JSONObject jSONObject) {
        file.getClass();
        jSONObject.getClass();
        if (DpKt.applies(jSONObject)) {
            DpKt.requireArchive(file, jSONObject);
            return;
        }
        validate(jSONObject);
        if (Intrinsics.areEqual(file.getName(), jSONObject.getString("session"))) {
            requireArchive(file);
        } else {
            Util$$ExternalSyntheticLambda2.m$1("Check failed.");
        }
    }
}
