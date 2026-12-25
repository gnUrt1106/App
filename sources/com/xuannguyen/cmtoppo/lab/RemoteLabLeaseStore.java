package com.xuannguyen.cmtoppo.lab;

import android.app.job.JobScheduler;
import android.content.Context;
import android.util.AtomicFile;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteLabLeaseStore {
    public static final Regex HEX_64_REGEX = new Regex("^[0-9a-f]{64}$", RegexOption.IGNORE_CASE);
    public static final Object lock = new Object();

    public static void clear(Context context) {
        context.getClass();
        synchronized (lock) {
            try {
                new File(context.getNoBackupFilesDir(), "remote-lab-lease.json").delete();
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
        }
        try {
            JobScheduler jobScheduler = (JobScheduler) context.getSystemService(JobScheduler.class);
            if (jobScheduler != null) {
                jobScheduler.cancel(7439);
            }
        } catch (Throwable th2) {
            ResultKt.createFailure(th2);
        }
    }

    public static String normalizeOrGenerateClientProof$app$default(String str) {
        String string = str != null ? StringsKt.trim(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (HEX_64_REGEX.matches(string)) {
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = string.toLowerCase(locale);
            lowerCase.getClass();
            return lowerCase;
        }
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        if (bArr.length < 32) {
            Util$$ExternalSyntheticLambda2.m("clientProof requires >= 32 random bytes");
            return null;
        }
        StringBuilder sb = new StringBuilder(64);
        for (int i = 0; i < 32; i++) {
            sb.append(String.format(Locale.US, "%02x", Arrays.copyOf(new Object[]{Integer.valueOf(bArr[i] & 255)}, 1)));
        }
        return sb.toString();
    }

    public static RemoteLabLease parseUnexpired$app(long j, String str) {
        Object objCreateFailure;
        try {
            objCreateFailure = new JSONObject(str);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject != null && jSONObject.optInt("schema", -1) == 1) {
            boolean zOptBoolean = jSONObject.optBoolean("autoResumeAfterReboot", false);
            String strM = ErrorCode$EnumUnboxingLocalUtility.m("sessionId", jSONObject);
            String strM2 = ErrorCode$EnumUnboxingLocalUtility.m("code", jSONObject);
            String strM3 = ErrorCode$EnumUnboxingLocalUtility.m("phoneToken", jSONObject);
            String strOptString = jSONObject.optString("wsPath", "/api/cmt/tester-lab/ws");
            strOptString.getClass();
            String string = StringsKt.trim(strOptString).toString();
            long jOptLong = jSONObject.optLong("expiresAtMs", 0L);
            int iOptInt = jSONObject.optInt("savedAtBootCount", -1);
            if (strM.length() != 0 && strM3.length() >= 32 && jOptLong > j && StringsKt__StringsJVMKt.startsWith(string, "/", false)) {
                return new RemoteLabLease(strM, strM2, strM3, string, jOptLong, zOptBoolean, iOptInt);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0052 A[Catch: all -> 0x0057, TRY_LEAVE, TryCatch #1 {all -> 0x0057, blocks: (B:4:0x0006, B:21:0x0049, B:24:0x004e, B:26:0x0052, B:34:0x0060, B:20:0x0045, B:9:0x001a, B:11:0x0038, B:18:0x0041, B:19:0x0044, B:31:0x005b), top: B:41:0x0006, inners: #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static RemoteLabLease readUnexpired(Context context, long j) {
        Object objCreateFailure;
        RemoteLabLease unexpired$app;
        context.getClass();
        synchronized (lock) {
            try {
                File file = new File(context.getNoBackupFilesDir(), "remote-lab-lease.json");
                if (!file.isFile()) {
                    return null;
                }
                try {
                    FileInputStream fileInputStreamOpenRead = new AtomicFile(file).openRead();
                    fileInputStreamOpenRead.getClass();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStreamOpenRead, Charsets.UTF_8), 8192);
                    try {
                        objCreateFailure = UnsignedKt.readText(bufferedReader);
                        bufferedReader.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            ResultKt.closeFinally(bufferedReader, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    objCreateFailure = ResultKt.createFailure(th3);
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = null;
                    }
                    String str = (String) objCreateFailure;
                    unexpired$app = str != null ? parseUnexpired$app(j, str) : null;
                    if (unexpired$app == null) {
                        try {
                            file.delete();
                        } catch (Throwable th4) {
                            ResultKt.createFailure(th4);
                        }
                    }
                    return unexpired$app;
                }
                if (objCreateFailure instanceof Result.Failure) {
                    objCreateFailure = null;
                }
                String str2 = (String) objCreateFailure;
                if (str2 != null) {
                }
                if (unexpired$app == null) {
                    file.delete();
                }
                return unexpired$app;
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    public static RemoteLabLease readValid$default(Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        context.getClass();
        RemoteLabLease unexpired = readUnexpired(context, jCurrentTimeMillis);
        if (unexpired == null || !unexpired.autoResumeAfterReboot) {
            return null;
        }
        return unexpired;
    }

    public static String serialize$app(RemoteLabLease remoteLabLease) {
        String string = ErrorCode$EnumUnboxingLocalUtility.m(1, "schema").put("sessionId", remoteLabLease.sessionId).put("code", remoteLabLease.code).put("phoneToken", remoteLabLease.phoneToken).put("wsPath", remoteLabLease.wsPath).put("expiresAtMs", remoteLabLease.expiresAtMs).put("autoResumeAfterReboot", remoteLabLease.autoResumeAfterReboot).put("savedAtBootCount", remoteLabLease.savedAtBootCount).toString();
        string.getClass();
        return string;
    }
}
