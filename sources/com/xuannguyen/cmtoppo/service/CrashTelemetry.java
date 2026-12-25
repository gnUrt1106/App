package com.xuannguyen.cmtoppo.service;

import com.xuannguyen.cmtoppo.BuildConfig;
import com.xuannguyen.cmtoppo.core.RomProfileKt;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.io.FilesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class CrashTelemetry {
    public static final AtomicBoolean installed = new AtomicBoolean(false);
    public static final Regex LICENSE_KEY_RE = new Regex("\\b(?:[a-fA-F0-9]{8}[- ]){5}[a-fA-F0-9]{8}\\b");
    public static final Regex HEX64_RE = new Regex("\\b[a-fA-F0-9]{64}\\b");
    public static final Regex HEX48_RE = new Regex("\\b[a-fA-F0-9]{48}\\b");
    public static final Regex HEX32_RE = new Regex("\\b[a-fA-F0-9]{32}\\b");
    public static final Regex UUID_RE = new Regex("\\b[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}\\b");
    public static final Regex EMAIL_RE = new Regex("\\b[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}\\b");
    public static final Regex IPV4_RE = new Regex("\\b(?:\\d{1,3}\\.){3}\\d{1,3}\\b");
    public static final Regex IPV6_RE = new Regex("\\b(?:[0-9a-fA-F]{1,4}:){2,7}[0-9a-fA-F]{1,4}\\b");
    public static final Regex SECRET_KV_RE = new Regex("((?:authorization|bearer|token|secret|password|recoverySecret|resumeToken|serial(?:no)?|imei|imsi|iccid|cookie|x-cmt-[a-z0-9-]+)[\"']?\\s*[=:]\\s*[\"']?(?:Bearer\\s+)?)[^\\s\"',});]+", RegexOption.IGNORE_CASE);
    public static final Regex DATA_USER_PATH_RE = new Regex("/data/(?:user|user_de|misc_de|misc_ce|system_ce|system_de)/\\d+/[^\\s\"':,)]*");
    public static final Regex DATA_DATA_PATH_RE = new Regex("/data/data/[^\\s\"':,)]*");
    public static final Regex STORAGE_EMULATED_RE = new Regex("/storage/emulated/\\d+/[^\\s\"':,)]*");
    public static final Regex HOST_HOME_PATH_RE = new Regex("/(?:Users|home)/[^/\\s\"':,)]+");
    public static final Regex LONG_DIGIT_ID_RE = new Regex("\\b\\d{9,15}\\b");

    public static JSONObject buildCrashRecord$app(Throwable th, String str, String str2, int i) throws JSONException {
        StringBuilder sb = new StringBuilder();
        Throwable th2 = th;
        int i2 = 0;
        while (true) {
            if (th2 == null || i2 >= 3) {
                break;
            }
            if (i2 > 0) {
                sb.append("|cause:");
            }
            sb.append(th2.getClass().getName());
            StackTraceElement[] stackTrace = th2.getStackTrace();
            int iMin = Math.min(stackTrace.length, 8);
            for (int i3 = 0; i3 < iMin; i3++) {
                StackTraceElement stackTraceElement = stackTrace[i3];
                sb.append('\n');
                sb.append(stackTraceElement.getClassName());
                sb.append('#');
                sb.append(stackTraceElement.getMethodName());
                sb.append(':');
                sb.append(stackTraceElement.getLineNumber());
            }
            Throwable cause = th2.getCause();
            th2 = (cause == null || cause == th2) ? null : cause;
            i2++;
        }
        byte[] bytes = sb.toString().getBytes(Charsets.UTF_8);
        bytes.getClass();
        String strSha256 = RomProfileKt.sha256(bytes);
        StringBuilder sb2 = new StringBuilder(th.getClass().getName());
        String message = th.getMessage();
        String string = message != null ? StringsKt.trim(message).toString() : null;
        if (string != null && string.length() != 0) {
            sb2.append(": ");
            sb2.append(string);
        }
        JSONObject jSONObjectPut = new JSONObject().put("appVersionCode", BuildConfig.VERSION_CODE).put("channel", str).put("kind", "crash").put("fingerprint", strSha256).put("deviceModel", StringsKt.take(64, redact$app(str2))).put("androidApi", i).put("summary", StringsKt.take(240, redact$app(sb2.toString()))).put("stackExcerpt", StringsKt.take(4096, redact$app(TuplesKt.stackTraceToString(th))));
        jSONObjectPut.getClass();
        return jSONObjectPut;
    }

    public static void flushPendingSync$app(File file, String str) {
        Object objCreateFailure;
        if (!file.isFile() || Files.isSymbolicLink(file.toPath())) {
            return;
        }
        long length = file.length();
        if (length <= 0 || length > 16384) {
            try {
                file.delete();
                return;
            } catch (Throwable th) {
                ResultKt.createFailure(th);
                return;
            }
        }
        String strTrimEnd = StringsKt.trimEnd(str, '/');
        if (StringsKt__StringsJVMKt.startsWith(strTrimEnd, "https://", false)) {
            try {
                byte[] bytes = FilesKt.readBytes(file);
                new JSONObject(new String(bytes, Charsets.UTF_8));
                objCreateFailure = bytes;
            } catch (Throwable th2) {
                objCreateFailure = ResultKt.createFailure(th2);
            }
            if (Result.m691exceptionOrNullimpl(objCreateFailure) != null) {
                try {
                    file.delete();
                    return;
                } catch (Throwable th3) {
                    ResultKt.createFailure(th3);
                    return;
                }
            }
            byte[] bArr = (byte[]) objCreateFailure;
            String strConcat = strTrimEnd.concat("/api/cmt/telemetry/crash");
            OkHttpTransportAdapter okHttpTransportAdapter = CmtHttpTransport.sharedOkHttp;
            HttpTransport httpTransportResolveForUrl$app = CmtHttpTransport.resolveForUrl$app(strConcat);
            try {
                Map mapSingletonMap = Collections.singletonMap("Content-Type", "application/json");
                mapSingletonMap.getClass();
                HttpResponse httpResponseExecute = httpTransportResolveForUrl$app.execute(new HttpRequest(strConcat, "POST", mapSingletonMap, bArr, 8000, 10000, 1024));
                try {
                    httpResponseExecute.drainAndClose();
                    int code = httpResponseExecute.getCode();
                    if (200 <= code && code < 300) {
                        try {
                            file.delete();
                        } catch (Throwable th4) {
                            ResultKt.createFailure(th4);
                        }
                    } else if (400 <= code && code < 500) {
                        try {
                            file.delete();
                        } catch (Throwable th5) {
                            ResultKt.createFailure(th5);
                        }
                    }
                    httpResponseExecute.close();
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        ResultKt.closeFinally(httpResponseExecute, th6);
                        throw th7;
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void persistRecord$app(File file, JSONObject jSONObject) throws IOException {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        String string = jSONObject.toString();
        string.getClass();
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        bytes.getClass();
        if (bytes.length > 16384) {
            return;
        }
        File file2 = new File(file.getParentFile(), ErrorCode$EnumUnboxingLocalUtility.m$1(file.getName(), ".tmp"));
        FilesKt.writeBytes(file2, bytes);
        if (file2.renameTo(file)) {
            return;
        }
        FilesKt.writeBytes(file, bytes);
        try {
            file2.delete();
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }

    public static String redact$app(String str) {
        return LONG_DIGIT_ID_RE.replace(HOST_HOME_PATH_RE.replace(STORAGE_EMULATED_RE.replace(DATA_DATA_PATH_RE.replace(DATA_USER_PATH_RE.replace(IPV6_RE.replace(IPV4_RE.replace(EMAIL_RE.replace(HEX32_RE.replace(HEX48_RE.replace(HEX64_RE.replace(UUID_RE.replace(SECRET_KV_RE.replace(LICENSE_KEY_RE.replace(str, "[KEY]"), "$1[REDACTED]"), "[UUID]"), "[HEX64]"), "[HEX48]"), "[HEX32]"), "[EMAIL]"), "[IP]"), "[IP]"), "/data/user/[UID]/[PATH]"), "/data/data/[PATH]"), "/storage/emulated/[UID]/[PATH]"), "/home/[USER]"), "[ID]");
    }
}
