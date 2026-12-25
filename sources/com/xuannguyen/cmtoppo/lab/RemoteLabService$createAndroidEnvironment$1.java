package com.xuannguyen.cmtoppo.lab;

import android.app.NotificationManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Handler;
import android.system.Os;
import android.util.AtomicFile;
import androidx.compose.ui.window.PopupLayout$snapshotStateObserver$1$$ExternalSyntheticLambda0;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.BuildConfig;
import com.xuannguyen.cmtoppo.service.DebugSessionService$$ExternalSyntheticLambda0;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.invoke.VarHandle;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.http.StatusLine;
import okio.BufferedSource;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteLabService$createAndroidEnvironment$1 {
    public RemoteLabStrings strings;
    public /* synthetic */ RemoteLabService this$0;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ClaimedLabSession claimSession(String str, String str2) throws JSONException {
        Object objCreateFailure;
        Object objCreateFailure2;
        String string;
        Charset charset;
        RemoteLabService remoteLabService = this.this$0;
        str.getClass();
        try {
            objCreateFailure = Os.uname().release;
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        Object obj = "";
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = "";
        }
        String str3 = (String) objCreateFailure;
        MediaType mediaType = RemoteLabService.JSON_MEDIA;
        String strServiceBaseUrl = remoteLabService.serviceBaseUrl();
        JSONObject jSONObjectPut = new JSONObject().put("code", str).put("clientProof", str2);
        JSONObject jSONObject = new JSONObject();
        String str4 = Build.MODEL;
        if (str4 == null) {
            str4 = "";
        }
        JSONObject jSONObjectPut2 = jSONObject.put("model", str4);
        String str5 = Build.PRODUCT;
        if (str5 == null) {
            str5 = "";
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("product", str5);
        String str6 = Build.DEVICE;
        if (str6 == null) {
            str6 = "";
        }
        JSONObject jSONObjectPut4 = jSONObjectPut3.put("device", str6).put("kernel", str3);
        String str7 = Build.VERSION.RELEASE;
        if (str7 == null) {
            str7 = "";
        }
        JSONObject jSONObjectPut5 = jSONObjectPut.put("deviceInfo", jSONObjectPut4.put("androidVersion", str7).put("sdkInt", Build.VERSION.SDK_INT).put("appVersion", BuildConfig.VERSION_NAME));
        Request.Builder builder = new Request.Builder((byte) 0);
        builder.url(strServiceBaseUrl.concat("/api/cmt/tester-lab/claim"));
        builder.header("User-Agent", "CMT-Lab-Android/709");
        String string2 = jSONObjectPut5.toString();
        string2.getClass();
        MediaType mediaType2 = RemoteLabService.JSON_MEDIA;
        Charset charset2 = Charsets.UTF_8;
        String string3 = null;
        if (mediaType2 != null) {
            Pattern pattern = MediaType.TYPE_SUBTYPE;
            Charset charset3 = mediaType2.charset(null);
            if (charset3 == null) {
                try {
                    mediaType2 = TuplesKt.get(mediaType2 + "; charset=utf-8");
                } catch (IllegalArgumentException unused) {
                    mediaType2 = null;
                }
            } else {
                charset2 = charset3;
            }
        }
        byte[] bytes = string2.getBytes(charset2);
        bytes.getClass();
        int length = bytes.length;
        Util.checkOffsetAndCount(bytes.length, 0L, length);
        StatusLine statusLine = new StatusLine((byte) 7);
        statusLine.protocol = mediaType2;
        statusLine.code = length;
        statusLine.message = bytes;
        VarHandle.storeStoreFence();
        builder.method("POST", statusLine);
        Request requestBuild = builder.build();
        OkHttpClient okHttpClient = (OkHttpClient) remoteLabService.wsHttpClient$delegate.getValue();
        okHttpClient.getClass();
        OkHttpClient.Builder claimClientBuilder = okHttpClient.newBuilder();
        claimClientBuilder.readTimeout = Util.checkDuration(20L, TimeUnit.SECONDS);
        claimClientBuilder.followRedirects = false;
        claimClientBuilder.followSslRedirects = false;
        Response responseExecute = new RealCall(claimClientBuilder.build(), requestBuild, false).execute();
        int i = responseExecute.code;
        try {
            ResponseBody responseBody = responseExecute.body;
            if (responseBody != null) {
                BufferedSource bufferedSourceSource = responseBody.source();
                try {
                    MediaType mediaTypeContentType = responseBody.contentType();
                    if (mediaTypeContentType == null || (charset = mediaTypeContentType.charset(Charsets.UTF_8)) == null) {
                        charset = Charsets.UTF_8;
                    }
                    Charset effectiveCharset = Util.readBomAsCharset(bufferedSourceSource, charset);
                    InputStream claimIn = bufferedSourceSource.inputStream();
                    ByteArrayOutputStream claimOut = new ByteArrayOutputStream();
                    byte[] claimBuf = new byte[4096];
                    int totalRead = 0;
                    while (true) {
                        int n = claimIn.read(claimBuf, 0, Math.min(claimBuf.length, 65537 - totalRead));
                        if (n < 0) {
                            break;
                        }
                        totalRead += n;
                        if (totalRead > 65536) {
                            throw new IOException("Response too large");
                        }
                        claimOut.write(claimBuf, 0, n);
                    }
                    string3 = claimOut.toString(effectiveCharset.name());
                    bufferedSourceSource.close();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        ResultKt.closeFinally(bufferedSourceSource, th2);
                        throw th3;
                    }
                }
            }
            if (string3 == null) {
                string3 = "";
            }
            if (200 <= i && i < 300) {
                JSONObject jSONObject2 = new JSONObject(string3);
                responseExecute.close();
                String string4 = jSONObject2.getString("sessionId");
                string4.getClass();
                String string5 = jSONObject2.getString("phoneToken");
                string5.getClass();
                String strOptString = jSONObject2.optString("wsPath", "/api/cmt/tester-lab/ws");
                strOptString.getClass();
                long jOptLong = jSONObject2.optLong("ttlSeconds", 2700L);
                if (jOptLong < 60) {
                    jOptLong = 60;
                }
                ClaimedLabSession claimedLabSession = new ClaimedLabSession();
                claimedLabSession.sessionId = string4;
                claimedLabSession.phoneToken = string5;
                claimedLabSession.wsPath = strOptString;
                claimedLabSession.ttlSeconds = jOptLong;
                VarHandle.storeStoreFence();
                return claimedLabSession;
            }
            try {
                objCreateFailure2 = new JSONObject(string3).optString("error");
            } catch (Throwable th4) {
                objCreateFailure2 = ResultKt.createFailure(th4);
            }
            if (!(objCreateFailure2 instanceof Result.Failure)) {
                obj = objCreateFailure2;
            }
            String str8 = (String) obj;
            if (str8 != null) {
                switch (str8.hashCode()) {
                    case -1087864763:
                        string = !str8.equals("LAB_CODE_EXPIRED") ? remoteLabService.getString(R.string.remote_lab_err_server_rejected, Integer.valueOf(i), str8) : remoteLabService.getString(R.string.remote_lab_err_code_expired);
                        break;
                    case -398049756:
                        if (str8.equals("LAB_CODE_ALREADY_USED")) {
                            string = remoteLabService.getString(R.string.remote_lab_err_code_used);
                        }
                        break;
                    case 241630320:
                        if (str8.equals("LAB_CLAIM_RATE_LIMITED")) {
                            string = remoteLabService.getString(R.string.remote_lab_err_rate_limited);
                        }
                        break;
                    case 520494102:
                        if (str8.equals("LAB_CODE_NOT_FOUND")) {
                            string = remoteLabService.getString(R.string.remote_lab_err_code_not_found);
                        }
                        break;
                    default:
                        break;
                }
            }
            string.getClass();
            throw new IllegalStateException(string);
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                ResultKt.closeFinally(responseExecute, th5);
                throw th6;
            }
        }
    }

    public final String clientProof() {
        Object objCreateFailure;
        String str;
        String strNormalizeOrGenerateClientProof$app$default;
        String string;
        Regex regex = RemoteLabLeaseStore.HEX_64_REGEX;
        RemoteLabService remoteLabService = this.this$0;
        synchronized (RemoteLabLeaseStore.lock) {
            try {
                File file = new File(remoteLabService.getNoBackupFilesDir(), "remote-lab-client.key");
                String lowerCase = null;
                if (file.isFile()) {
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
                    }
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = null;
                    }
                    str = (String) objCreateFailure;
                } else {
                    str = null;
                }
                Regex regex2 = RemoteLabLeaseStore.HEX_64_REGEX;
                strNormalizeOrGenerateClientProof$app$default = RemoteLabLeaseStore.normalizeOrGenerateClientProof$app$default(str);
                if (str != null && (string = StringsKt.trim(str).toString()) != null) {
                    Locale locale = Locale.US;
                    locale.getClass();
                    lowerCase = string.toLowerCase(locale);
                    lowerCase.getClass();
                }
                if (!Intrinsics.areEqual(lowerCase, strNormalizeOrGenerateClientProof$app$default)) {
                    File parentFile = file.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    AtomicFile atomicFile = new AtomicFile(file);
                    FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
                    try {
                        byte[] bytes = strNormalizeOrGenerateClientProof$app$default.getBytes(Charsets.UTF_8);
                        bytes.getClass();
                        fileOutputStreamStartWrite.write(bytes);
                        atomicFile.finishWrite(fileOutputStreamStartWrite);
                        try {
                            Os.chmod(file.getAbsolutePath(), 384);
                        } catch (Throwable th4) {
                            ResultKt.createFailure(th4);
                        }
                    } catch (Exception e) {
                        atomicFile.failWrite(fileOutputStreamStartWrite);
                        throw e;
                    }
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return strNormalizeOrGenerateClientProof$app$default;
    }

    public final void executeWork(Function0 function0) {
        try {
            ExecutorService executorService = this.this$0.worker;
            PopupLayout$snapshotStateObserver$1$$ExternalSyntheticLambda0 popupLayout$snapshotStateObserver$1$$ExternalSyntheticLambda0 = new PopupLayout$snapshotStateObserver$1$$ExternalSyntheticLambda0((byte) 3);
            popupLayout$snapshotStateObserver$1$$ExternalSyntheticLambda0.f$0 = function0;
            VarHandle.storeStoreFence();
            executorService.execute(popupLayout$snapshotStateObserver$1$$ExternalSyntheticLambda0);
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }

    public final void onNotificationUpdate(String str, String str2) {
        str.getClass();
        str2.getClass();
        RemoteLabService remoteLabService = this.this$0;
        MediaType mediaType = RemoteLabService.JSON_MEDIA;
        try {
            ((NotificationManager) remoteLabService.getSystemService(NotificationManager.class)).notify(439, remoteLabService.buildNotification(str, str2));
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }

    public final void onServiceShouldStop(long j) {
        RemoteLabService remoteLabService = this.this$0;
        Handler handler = remoteLabService.mainHandler;
        DebugSessionService$$ExternalSyntheticLambda0 debugSessionService$$ExternalSyntheticLambda0 = new DebugSessionService$$ExternalSyntheticLambda0((byte) 1);
        debugSessionService$$ExternalSyntheticLambda0.f$1 = j;
        debugSessionService$$ExternalSyntheticLambda0.f$0 = remoteLabService;
        VarHandle.storeStoreFence();
        handler.post(debugSessionService$$ExternalSyntheticLambda0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.net.ConnectivityManager$NetworkCallback, com.xuannguyen.cmtoppo.lab.RemoteLabService$registerWifiReconnectCallback$cb$1] */
    public final void onWifiReconnectWatch(boolean z, final Function0 function0) {
        RemoteLabService remoteLabService = this.this$0;
        if (!z) {
            MediaType mediaType = RemoteLabService.JSON_MEDIA;
            remoteLabService.unregisterWifiReconnectCallback();
            return;
        }
        MediaType mediaType2 = RemoteLabService.JSON_MEDIA;
        remoteLabService.unregisterWifiReconnectCallback();
        ConnectivityManager connectivityManager = (ConnectivityManager) remoteLabService.getSystemService(ConnectivityManager.class);
        if (connectivityManager == 0) {
            return;
        }
        ?? r0 = new ConnectivityManager.NetworkCallback() { // from class: com.xuannguyen.cmtoppo.lab.RemoteLabService$registerWifiReconnectCallback$cb$1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onAvailable(Network network) {
                network.getClass();
                function0.invoke();
            }
        };
        try {
            connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), (ConnectivityManager.NetworkCallback) r0);
            remoteLabService.wifiCallback = r0;
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }

    public final void saveLease(RemoteLabLease remoteLabLease) {
        Regex regex = RemoteLabLeaseStore.HEX_64_REGEX;
        RemoteLabService remoteLabService = this.this$0;
        if (remoteLabLease.expiresAtMs <= System.currentTimeMillis()) {
            RemoteLabLeaseStore.clear(remoteLabService);
            return;
        }
        synchronized (RemoteLabLeaseStore.lock) {
            try {
                File file = new File(remoteLabService.getNoBackupFilesDir(), "remote-lab-lease.json");
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                AtomicFile atomicFile = new AtomicFile(file);
                FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
                try {
                    byte[] bytes = RemoteLabLeaseStore.serialize$app(remoteLabLease).getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    fileOutputStreamStartWrite.write(bytes);
                    atomicFile.finishWrite(fileOutputStreamStartWrite);
                    try {
                        Os.chmod(file.getAbsolutePath(), 384);
                    } catch (Throwable th) {
                        ResultKt.createFailure(th);
                    }
                } catch (Exception e) {
                    atomicFile.failWrite(fileOutputStreamStartWrite);
                    throw e;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final RemoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3 scheduleOnce(long j, Function0 function0) {
        Object objCreateFailure;
        try {
            ScheduledExecutorService scheduledExecutorService = this.this$0.scheduler;
            PopupLayout$snapshotStateObserver$1$$ExternalSyntheticLambda0 popupLayout$snapshotStateObserver$1$$ExternalSyntheticLambda0 = new PopupLayout$snapshotStateObserver$1$$ExternalSyntheticLambda0((byte) 4);
            popupLayout$snapshotStateObserver$1$$ExternalSyntheticLambda0.f$0 = function0;
            VarHandle.storeStoreFence();
            if (j < 0) {
                j = 0;
            }
            objCreateFailure = scheduledExecutorService.schedule(popupLayout$snapshotStateObserver$1$$ExternalSyntheticLambda0, j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = null;
        }
        RemoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3 remoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3 = new RemoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3((byte) 0);
        remoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3.f$1 = (ScheduledFuture) objCreateFailure;
        VarHandle.storeStoreFence();
        return remoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3;
    }
}
