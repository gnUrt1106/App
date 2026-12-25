package com.xuannguyen.cmtoppo.core;

import android.os.Process;
import android.system.ErrnoException;
import android.system.Os;
import androidx.core.os.BundleKt;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class OemDormantSecondary {
    public static final OemDormantSecondary INSTANCE = new OemDormantSecondary();
    public static final Regex HEX64 = new Regex("[a-f0-9]{64}");
    public static final Regex ARCHIVE_NAME_RE = new Regex("user[0-9]{1,3}\\.zip");
    public static final List BINDING_KEYS = UnsignedKt.listOf((Object[]) new String[]{"session", "profileSha256", "contractSha256", "planSha256", "probeApkSha256"});

    public static boolean applies(RomProfile romProfile) {
        romProfile.getClass();
        return romProfile.getPublicOem() && romProfile.getOemEngine() && !romProfile.wipeData && romProfile.cloneUserPolicy != null && romProfile.dormantSecondaryTrial == null && romProfile.systemSpacePolicy == null;
    }

    public static boolean appliesToContract(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        return (!Intrinsics.areEqual(jSONObject.optString("snapshotBackend"), "oem_update_engine") || (jSONObjectOptJSONObject = jSONObject.optJSONObject("enginePolicy")) == null || jSONObjectOptJSONObject.optInt("schema") != 2 || !Intrinsics.areEqual(jSONObject.optString("dataPolicy"), "keep") || (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("userPolicy")) == null || jSONObjectOptJSONObject2.has("dormantSecondaryTrial") || jSONObjectOptJSONObject2.has("initializedSystemSpace")) ? false : true;
    }

    public static Integer dormantUserId(JSONObject jSONObject) throws JSONException {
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
            JSONObject jSONObject2 = (JSONObject) obj;
            int i3 = jSONObject2.getInt("id");
            if (10 <= i3 && i3 < 995 && (!jSONObject2.has("systemSpace") || jSONObject2.has("dormantEvidence"))) {
                if (!Intrinsics.areEqual(jSONObject2.optString("kind"), "STOPPED_SECONDARY") && (isDormantOemObservation(jSONObject2) || jSONObject2.has("dormantEvidence") || (i3 == 10 && !jSONObject2.has("preservationEvidence") && !Intrinsics.areEqual(jSONObject2.optString("type"), "android.os.usertype.full.GUEST")))) {
                    arrayList2.add(obj);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2));
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            arrayList3.add(Integer.valueOf(((JSONObject) obj2).getInt("id")));
        }
        return (Integer) CollectionsKt.singleOrNull(arrayList3);
    }

    public static boolean hasDormantUser(JSONObject jSONObject) {
        jSONObject.getClass();
        return dormantUserId(jSONObject) != null;
    }

    public static boolean isAndroidRoot() {
        Object objCreateFailure;
        try {
            objCreateFailure = Boolean.valueOf(Process.myUid() == 0);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.FALSE;
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = obj;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    public static boolean isDormantOemObservation(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        int iOptInt = jSONObject.optInt("id", -1);
        return 10 <= iOptInt && iOptInt < 995 && (jSONObjectOptJSONObject = jSONObject.optJSONObject("preservationEvidence")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("identity")) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("oem")) != null && jSONObjectOptJSONObject2.optBoolean("present") && jSONObjectOptJSONObject2.optInt("id", -1) == iOptInt && !jSONObjectOptJSONObject2.optBoolean("initialized") && !Intrinsics.areEqual(jSONObjectOptJSONObject.opt("credentialAbsent"), Boolean.FALSE) && jSONObjectOptJSONObject3.optInt("user", -1) == iOptInt && jSONObjectOptJSONObject3.optBoolean("confirmed");
    }

    public static JSONObject readRecord$default(OemDormantSecondary oemDormantSecondary, File file) throws IOException {
        File file2 = new File(file, "preservation.backup.json");
        Path path = file2.toPath();
        LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
        if (Files.isRegularFile(path, linkOption)) {
            Object attribute = Files.getAttribute(file2.toPath(), "unix:nlink", linkOption);
            attribute.getClass();
            if (((Number) attribute).longValue() == 1) {
                long length = file2.length();
                if (1 <= length && length <= 2097152) {
                    return new JSONObject(FilesKt.readText(file2, Charsets.UTF_8));
                }
            }
        }
        Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_ADMISSION_RECORD");
        return null;
    }

    public static void requireBinding(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject.optInt("schema") != 1) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_SESSION_CHANGED");
            return;
        }
        for (String str : BINDING_KEYS) {
            if (!Intrinsics.areEqual(jSONObject.optString(str), jSONObject2.getString(str))) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_USERS_SESSION_CHANGED");
                return;
            }
        }
    }

    public static void requireDormant(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        int iOptInt = jSONObject.optInt("id", -1);
        if (10 > iOptInt || iOptInt >= 995) {
            Util$$ExternalSyntheticLambda2.m("CMT_USERS_UNSUPPORTED");
            return;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("preservationEvidence");
        if (jSONObjectOptJSONObject2 == null) {
            Util$$ExternalSyntheticLambda2.m("CMT_USERS_UNSUPPORTED");
            return;
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("identity");
        if (jSONObjectOptJSONObject3 != null && jSONObjectOptJSONObject3.optBoolean("initialized")) {
            Util$$ExternalSyntheticLambda2.m("CMT_USERS_UNSUPPORTED");
            return;
        }
        BundleKt.requireDormantState(jSONObject, iOptInt);
        int i = jSONObject.getInt("unknownDataDirectories");
        if (i < 0 || i >= 5) {
            Util$$ExternalSyntheticLambda2.m("CMT_SPACE_PRESERVATION_PACKAGES_CHANGED");
            return;
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("dormantEvidence");
        String strOptString = (jSONObjectOptJSONObject4 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("deBaseline")) == null) ? null : jSONObjectOptJSONObject.optString("sha256");
        if (strOptString == null) {
            strOptString = "";
        }
        if (HEX64.matches(strOptString)) {
            return;
        }
        Util$$ExternalSyntheticLambda2.m("CMT_SPACE_PRESERVATION_SOURCE_CHANGED");
    }

    public static void saveRecord(File file, String str, JSONObject jSONObject) throws IOException, ErrnoException {
        File file2 = new File(file, str);
        if (Files.isSymbolicLink(file2.toPath())) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_SPACE_ADMISSION_RECORD");
            return;
        }
        SimUpgrade simUpgrade = JobStore.Companion;
        String string = jSONObject.toString();
        string.getClass();
        SimUpgrade.atomic(file2, string);
        syncPermissionsAndOwner(file2, file, false);
    }

    public static void syncPermissionsAndOwner(File file, File file2, boolean z) throws IOException, ErrnoException {
        Files.setPosixFilePermissions(file.toPath(), PosixFilePermissions.fromString(z ? "rwx------" : "rw-------"));
        if (isAndroidRoot()) {
            Os.chown(file.getPath(), Os.stat(file2.getPath()).st_uid, -1);
        }
    }

    public final void requireBackupVerified(File file, JSONObject jSONObject) throws JSONException, IOException {
        file.getClass();
        JSONObject record$default = readRecord$default(this, file);
        requireBinding(record$default, jSONObject);
        JSONObject jSONObject2 = record$default.getJSONObject("backup");
        String strOptString = jSONObject2.optString("file");
        strOptString.getClass();
        if (!ARCHIVE_NAME_RE.matches(strOptString)) {
            strOptString = null;
        }
        if (strOptString == null) {
            strOptString = "user10.zip";
        }
        PrivateTreeBackup.verify(new File(file, "preservation-private/".concat(strOptString)).toPath(), jSONObject2, jSONObject);
    }
}
