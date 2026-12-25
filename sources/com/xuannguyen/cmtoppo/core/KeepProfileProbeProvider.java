package com.xuannguyen.cmtoppo.core;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Process;
import android.os.UserManager;
import android.provider.Settings;
import androidx.compose.ui.unit.DpKt;
import androidx.core.os.BundleKt;
import java.io.File;
import java.io.FileInputStream;
import java.nio.file.Files;
import java.security.SecureRandom;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.io.FilesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import org.conscrypt.PSKKeyManager;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class KeepProfileProbeProvider extends ContentProvider {
    public static final Regex HEX64 = new Regex("[a-f0-9]{64}");

    public static final void call$safe(File file) {
        File parentFile = file.getParentFile();
        parentFile.getClass();
        if (Files.isSymbolicLink(parentFile.toPath()) || Files.isSymbolicLink(file.toPath())) {
            Util$$ExternalSyntheticLambda2.m$1("Check failed.");
            return;
        }
        File grandParent = parentFile.getParentFile();
        if (grandParent != null && Files.isSymbolicLink(grandParent.toPath())) {
            Util$$ExternalSyntheticLambda2.m$1("Check failed.");
            return;
        }
        if (!(file.isDirectory() || file.mkdirs()) || Files.isSymbolicLink(parentFile.toPath()) || Files.isSymbolicLink(file.toPath())) {
            Util$$ExternalSyntheticLambda2.m$1("Check failed.");
        }
    }

    @Override // android.content.ContentProvider
    public final synchronized Bundle call(String str, String str2, Bundle bundle) {
        try {
            str.getClass();
            if (!ArraysKt.toSet(new Integer[]{0, 2000}).contains(Integer.valueOf(Binder.getCallingUid()))) {
                throw new IllegalStateException("Only the existing privileged bridge may request a probe");
            }
            if (!ArraysKt.toSet(new String[]{"prepare", "observe"}).contains(str) || str2 == null || str2.length() > 8192 || bundle != null) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            JSONObject jSONObject = new JSONObject(str2);
            KeepProfileProof.validateBinding(jSONObject);
            String strResolveObserverHash$app = DpKt.resolveObserverHash$app(str, jSONObject);
            Context context = getContext();
            if (context == null) {
                throw new IllegalStateException("Required value was null.");
            }
            int iMyUid = Process.myUid();
            int i = iMyUid / 100000;
            if (!RomProfileKt.sha256(new FileInputStream(new File(context.getApplicationInfo().sourceDir))).equals(strResolveObserverHash$app)) {
                throw new IllegalStateException("CMT_USERS_PROBE_CODE_CHANGED");
            }
            if (i != jSONObject.getInt("userId") || !ArraysKt.toSet(new Integer[]{0, 995, 996, 997, 998, 999}).contains(Integer.valueOf(i)) || iMyUid % 100000 < 10000) {
                throw new IllegalArgumentException("Probe user differs");
            }
            UserManager userManager = (UserManager) context.getSystemService(UserManager.class);
            if (userManager.getSerialNumberForUser(Process.myUserHandle()) != jSONObject.getLong("serial")) {
                throw new IllegalArgumentException("Probe user was recreated");
            }
            File file = new File(context.createDeviceProtectedStorageContext().getNoBackupFilesDir(), "keep-profile-probes/" + jSONObject.getString("session"));
            File file2 = new File(file, "request.json");
            File file3 = new File(file, "canary.bin");
            if (str.equals("prepare")) {
                if (!userManager.isUserUnlocked()) {
                    throw new IllegalArgumentException("CMT_USERS_UNLOCK_REQUIRED");
                }
                if (Settings.Global.getInt(context.getContentResolver(), "boot_count") != jSONObject.getInt("sourceBoot")) {
                    throw new IllegalArgumentException("Cannot prepare a new key after source boot");
                }
                File file4 = new File(context.getNoBackupFilesDir(), "keep-profile-probes/" + jSONObject.getString("session"));
                call$safe(file);
                call$safe(file4);
                boolean zExists = file2.exists();
                if (!zExists) {
                    SimUpgrade simUpgrade = JobStore.Companion;
                    String string = jSONObject.toString();
                    string.getClass();
                    SimUpgrade.atomic(file2, string);
                } else if (!KeepProfileProof.binding(new JSONObject(FilesKt.readText(file2, Charsets.UTF_8))).equals(KeepProfileProof.binding(jSONObject))) {
                    throw new IllegalStateException("Probe intent differs");
                }
                if (Files.isSymbolicLink(file3.toPath())) {
                    throw new IllegalStateException("Check failed.");
                }
                if (!file3.exists()) {
                    if (zExists) {
                        throw new IllegalStateException("Original DE canary unavailable");
                    }
                    SimUpgrade simUpgrade2 = JobStore.Companion;
                    byte[] bArr = new byte[PSKKeyManager.MAX_KEY_LENGTH_BYTES];
                    new SecureRandom().nextBytes(bArr);
                    SimUpgrade.atomic(file3, bArr);
                }
                if (file3.length() != 256) {
                    throw new IllegalStateException("Check failed.");
                }
                String string2 = jSONObject.getString("profileSha256");
                string2.getClass();
                String string3 = jSONObject.getString("contractSha256");
                string3.getClass();
                BundleKt.prepare(context, file4, string2, string3, true);
            }
            if (!Files.isSymbolicLink(file2.toPath()) && file2.isFile()) {
                long length = file2.length();
                if (1 <= length && length < 8193) {
                    if (!KeepProfileProof.binding(new JSONObject(FilesKt.readText(file2, Charsets.UTF_8))).equals(KeepProfileProof.binding(jSONObject))) {
                        throw new IllegalArgumentException("Probe binding differs");
                    }
                    JSONObject jSONObjectPut = new JSONObject().put("schema", 1).put("binding", KeepProfileProof.binding(jSONObject)).put("userId", i).put("serial", jSONObject.getLong("serial")).put("uid", iMyUid).put("unlocked", userManager.isUserUnlocked()).put("nonce", jSONObject.getString("nonce"));
                    if (Files.isSymbolicLink(file3.toPath()) || !file3.isFile() || file3.length() != 256) {
                        throw new IllegalArgumentException("Original DE canary unavailable");
                    }
                    jSONObjectPut.put("deSha256", RomProfileKt.sha256(new FileInputStream(file3)));
                    if (!userManager.isUserUnlocked()) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("result", jSONObjectPut.put("state", "LOCKED").toString());
                        return bundle2;
                    }
                    File file5 = new File(context.getNoBackupFilesDir(), "keep-profile-probes/" + jSONObject.getString("session"));
                    String strSha256 = RomProfileKt.sha256(new FileInputStream(new File(file5, "keep-canary.bin")));
                    String string4 = jSONObject.getString("profileSha256");
                    string4.getClass();
                    String string5 = jSONObject.getString("contractSha256");
                    string5.getClass();
                    String string6 = jSONObjectPut.getString("deSha256");
                    string6.getClass();
                    JSONObject jSONObjectResponse = BundleKt.response(file5, string4, string5, KeepProfileProof.challenge(jSONObject, string6, strSha256));
                    for (String str3 : UnsignedKt.listOf((Object[]) new String[]{"publicKey", "signature", "ceSha256"})) {
                        jSONObjectPut.put(str3, jSONObjectResponse.getString(str3));
                    }
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("result", jSONObjectPut.put("state", "READY").toString());
                    return bundle3;
                }
            }
            throw new IllegalArgumentException("Original probe intent unavailable");
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        uri.getClass();
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        uri.getClass();
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        uri.getClass();
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        uri.getClass();
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        uri.getClass();
        throw new UnsupportedOperationException();
    }
}
