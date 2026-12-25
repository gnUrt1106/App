package com.xuannguyen.cmtoppo.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.provider.Settings;
import com.xuannguyen.cmtoppo.BuildConfig;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt$$ExternalSyntheticLambda47;
import com.xuannguyen.cmtoppo.service.DebugSessionService;
import com.xuannguyen.cmtoppo.service.PayloadDelivery;
import java.io.File;
import java.io.OutputStream;
import java.lang.invoke.VarHandle;
import java.net.URL;
import java.net.URLConnection;
import java.time.Instant;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.FilesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.PSKKeyManager;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class PostbootCompletionReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final AtomicBoolean inFlight = new AtomicBoolean(false);

    public static void clearInFlight() {
        inFlight.set(false);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00cd  */
    public static void handlePostbootCheck(Context context, File file) throws JSONException, InterruptedException {
        Object objCreateFailure;
        Object objCreateFailure2;
        boolean z;
        Object objCreateFailure3;
        try {
            try {
                objCreateFailure = new JSONObject(FilesKt.readText(file, Charsets.UTF_8));
            } catch (Throwable th) {
                th = th;
                objCreateFailure = ResultKt.createFailure(th);
            }
        } catch (Throwable th2) {
            th = th2;
        }
        boolean z2 = objCreateFailure instanceof Result.Failure;
        Object obj = objCreateFailure;
        if (z2) {
            obj = null;
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("jobId");
        String strOptString2 = jSONObject.optString("flowId");
        if (ErrorCode$EnumUnboxingLocalUtility.m$1(strOptString, "[a-f0-9-]{36}", strOptString)) {
            strOptString2.getClass();
            boolean z3 = false;
            if (StringsKt__StringsJVMKt.startsWith(strOptString2, "v2_", false)) {
                try {
                    objCreateFailure2 = Integer.valueOf(Settings.Global.getInt(context.getContentResolver(), "boot_count", -1));
                } catch (Throwable th3) {
                    objCreateFailure2 = ResultKt.createFailure(th3);
                }
                boolean z4 = objCreateFailure2 instanceof Result.Failure;
                Object obj2 = objCreateFailure2;
                if (z4) {
                    obj2 = -1;
                }
                int iIntValue = ((Number) obj2).intValue();
                int iOptInt = jSONObject.optInt("writtenBootCount", -1);
                if (iOptInt < 0 || iIntValue < 0 || iIntValue > iOptInt) {
                    String str = Build.FINGERPRINT;
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    String strOptString3 = jSONObject.optString("sourceFingerprint");
                    String strOptString4 = jSONObject.optString("targetFingerprint");
                    String strOptString5 = jSONObject.optString("targetFamily");
                    strOptString4.getClass();
                    boolean z5 = true;
                    if (strOptString4.length() <= 0 || !str.equals(strOptString4)) {
                        strOptString3.getClass();
                        if (strOptString3.length() > 0 && !str.equals(strOptString3)) {
                            strOptString5.getClass();
                            if (strOptString5.length() > 0) {
                                int iLastIndexOf$default = StringsKt.lastIndexOf$default(strOptString5, '.', 0, 6);
                                if (iLastIndexOf$default != -1) {
                                    strOptString5 = strOptString5.substring(0, iLastIndexOf$default);
                                }
                                if (StringsKt.contains(str, strOptString5, false)) {
                                    z = true;
                                }
                            }
                        }
                        z = false;
                    } else {
                        z = true;
                    }
                    strOptString3.getClass();
                    boolean z6 = strOptString3.length() > 0 && str.equals(strOptString3);
                    if (z || z6) {
                        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
                        int i = 0;
                        boolean z7 = z;
                        while (i < 10) {
                            NetworkCapabilities networkCapabilities = connectivityManager != null ? connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork()) : null;
                            if (networkCapabilities != null && networkCapabilities.hasCapability(16) == z5) {
                                String string = Instant.now().toString();
                                string.getClass();
                                boolean z8 = z3;
                                JSONObject jSONObjectPut = z7 ? new JSONObject().put("name", "TARGET_FINGERPRINT_SEEN").put("jobId", strOptString).put("flowId", strOptString2).put("at", string).put("stage", "POSTBOOT") : new JSONObject().put("name", "ENGINE_FAILED").put("jobId", strOptString).put("flowId", strOptString2).put("at", string).put("stage", "POSTBOOT").put("error", new JSONObject().put("code", "COMMIT_OR_SLOT_FAILED").put("message", "Postboot slot rolled back to source fingerprint"));
                                String string2 = new JSONObject().put("message", new JSONObject().put("runtimeInstallation", jSONObject.optString("installationHash")).toString()).toString();
                                string2.getClass();
                                JSONObject jSONObjectPut2 = new JSONObject().put("appVersion", BuildConfig.VERSION_NAME).put("profile", strOptString2).put("fingerprint", StringsKt.take(512, str));
                                String property = System.getProperty("os.version");
                                if (property == null) {
                                    property = str2;
                                }
                                JSONObject jSONObjectPut3 = jSONObjectPut2.put("kernel", StringsKt.take(PSKKeyManager.MAX_KEY_LENGTH_BYTES, property)).put("sessionId", strOptString).put("error", z7 ? str2 : "COMMIT_OR_SLOT_FAILED");
                                String str3 = Build.MODEL;
                                JSONObject jSONObjectPut4 = jSONObjectPut3.put("model", StringsKt.take(160, str3 == null ? str2 : str3)).put("workflowStep", z7 ? "FINGERPRINTSEEN" : "FAILURE").put("reportSchema", 3).put("files", new JSONObject().put("app-log.jsonl", string2)).put("events", new JSONArray().put(jSONObjectPut));
                                char[] cArr = new char[1];
                                cArr[z8 ? 1 : 0] = '/';
                                String strTrimEnd = StringsKt.trimEnd(BuildConfig.SERVICE_URL, cArr);
                                if (StringsKt__StringsJVMKt.startsWith(strTrimEnd, "https://", z8)) {
                                    try {
                                        URLConnection uRLConnectionOpenConnection = new URL(strTrimEnd + "/api/cmt/reports").openConnection();
                                        uRLConnectionOpenConnection.getClass();
                                        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                                        try {
                                            httpsURLConnection.setInstanceFollowRedirects(false);
                                            httpsURLConnection.setConnectTimeout(2000);
                                            httpsURLConnection.setReadTimeout(2500);
                                            httpsURLConnection.setRequestMethod("POST");
                                            httpsURLConnection.setDoOutput(true);
                                            httpsURLConnection.setRequestProperty("Content-Type", "application/json");
                                            OutputStream outputStream = httpsURLConnection.getOutputStream();
                                            try {
                                                String string3 = jSONObjectPut4.toString();
                                                string3.getClass();
                                                byte[] bytes = string3.getBytes(Charsets.UTF_8);
                                                bytes.getClass();
                                                outputStream.write(bytes);
                                                outputStream.close();
                                                int responseCode = httpsURLConnection.getResponseCode();
                                                boolean z9 = 200 <= responseCode && responseCode < 300;
                                                httpsURLConnection.disconnect();
                                                objCreateFailure3 = Boolean.valueOf(z9);
                                            } catch (Throwable th4) {
                                                try {
                                                    throw th4;
                                                } catch (Throwable th5) {
                                                    ResultKt.closeFinally(outputStream, th4);
                                                    throw th5;
                                                }
                                            }
                                        } catch (Throwable th6) {
                                            httpsURLConnection.disconnect();
                                            throw th6;
                                        }
                                    } catch (Throwable th7) {
                                        objCreateFailure3 = ResultKt.createFailure(th7);
                                    }
                                    Boolean bool = Boolean.FALSE;
                                    boolean z10 = objCreateFailure3 instanceof Result.Failure;
                                    Object obj3 = objCreateFailure3;
                                    if (z10) {
                                        obj3 = bool;
                                    }
                                    if (((Boolean) obj3).booleanValue()) {
                                        file.delete();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            Thread.sleep(500L);
                            i++;
                            z5 = z5;
                            z7 = z7;
                            str2 = str2;
                            z3 = z3;
                        }
                    }
                }
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action;
        context.getClass();
        if (intent == null || (action = intent.getAction()) == null) {
            return;
        }
        if (action.equals("android.intent.action.MY_PACKAGE_REPLACED")) {
            try {
                if (context.isDeviceProtectedStorage()) {
                    return;
                }
                AtomicBoolean atomicBoolean = DebugSessionService.running;
                PayloadDelivery.start(context);
                return;
            } catch (Throwable th) {
                ResultKt.createFailure(th);
                return;
            }
        }
        if (action.equals("android.intent.action.LOCKED_BOOT_COMPLETED") || action.equals("android.intent.action.BOOT_COMPLETED")) {
            File file = new File(context.createDeviceProtectedStorageContext().getNoBackupFilesDir(), "postboot-watch-ue.json");
            if (file.isFile() && inFlight.compareAndSet(false, true)) {
                BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
                RemoteLabUiKt$$ExternalSyntheticLambda47 remoteLabUiKt$$ExternalSyntheticLambda47 = new RemoteLabUiKt$$ExternalSyntheticLambda47((byte) 3);
                remoteLabUiKt$$ExternalSyntheticLambda47.f$0 = context;
                remoteLabUiKt$$ExternalSyntheticLambda47.f$1 = file;
                remoteLabUiKt$$ExternalSyntheticLambda47.f$2 = pendingResultGoAsync;
                VarHandle.storeStoreFence();
                new Thread(remoteLabUiKt$$ExternalSyntheticLambda47, "cmt-postboot-verify").start();
            }
        }
    }
}
