package com.xuannguyen.cmtoppo.service;

import android.R;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.security.KeyStoreException;
import androidx.activity.ComponentDialog$$ExternalSyntheticLambda0;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.startup.StartupException;
import com.xuannguyen.cmtoppo.MainActivity;
import com.xuannguyen.cmtoppo.core.ErrorReport;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.PrivateCacheFailure;
import com.xuannguyen.cmtoppo.core.RootLog$$ExternalSyntheticLambda0;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import com.xuannguyen.cmtoppo.download.RomDownload;
import com.xuannguyen.cmtoppo.lab.RemoteLabProtocol;
import com.xuannguyen.cmtoppo.ui.KitKt$$ExternalSyntheticLambda0;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.net.BindException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.ReversedListReadOnly;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import okhttp3.internal.http2.StreamResetException;
import org.conscrypt.BuildConfig;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class PayloadDelivery {
    public static final long[] retryFloorsMs = {1500, 3000, 4500};
    public static final long[] retryCapsMs = {2250, 4500, 8000};

    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:62:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0113  */
    /* JADX WARN: Code duplicated, block: B:64:0x0116  */
    /* JADX WARN: Code duplicated, block: B:89:0x0158 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x015a  */
    /* JADX WARN: Code duplicated, block: B:91:0x015d  */
    public static Notification buildNotification(Context context, OperationSnapshot operationSnapshot) {
        int iIntValue;
        String str;
        String strM;
        String str2;
        String strM2;
        String str3;
        String str4;
        String str5;
        PendingIntent activity = PendingIntent.getActivity(context, 430, new Intent(context, (Class<?>) MainActivity.class).addFlags(603979776), 201326592);
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        String languageTag = locale != null ? locale.toLanguageTag() : null;
        if (languageTag == null) {
            languageTag = "";
        }
        boolean zIsVietnameseLocale = LiveNotificationBuilder.isVietnameseLocale(languageTag);
        String str6 = operationSnapshot.stage;
        Integer num = operationSnapshot.percent;
        int i = operationSnapshot.stepIndex;
        boolean z = operationSnapshot.waitingNetwork;
        int i2 = Build.VERSION.SDK_INT;
        if (z) {
            str6 = "waiting_network";
        }
        Integer numValueOf = num != null ? Integer.valueOf(UnsignedKt.coerceIn(num.intValue(), 0, 100)) : null;
        int iCoerceIn = UnsignedKt.coerceIn(i, 1, 4);
        boolean z2 = !str6.equals("installing") || numValueOf == null;
        int iHashCode = str6.hashCode();
        if (iHashCode != -2017874546) {
            if (iHashCode != 900450407) {
                if (iHashCode == 1436154428 && str6.equals("waiting_network")) {
                    iIntValue = 20;
                } else {
                    iIntValue = 15;
                }
            } else if (str6.equals("installing")) {
                iIntValue = numValueOf != null ? numValueOf.intValue() : UnsignedKt.coerceIn(iCoerceIn * 20, 10, 90);
            } else {
                iIntValue = 15;
            }
        } else if (str6.equals("acquiring_root")) {
            iIntValue = 35;
        } else {
            iIntValue = 15;
        }
        int i3 = iIntValue;
        int iHashCode2 = str6.hashCode();
        if (iHashCode2 != -2017874546) {
            if (iHashCode2 != 900450407) {
                if (iHashCode2 == 1436154428 && str6.equals("waiting_network")) {
                    str = zIsVietnameseLocale ? "Đang chờ kết nối mạng ổn định lại…" : "Waiting for network connection…";
                } else if (zIsVietnameseLocale) {
                    str = "Đang chuẩn bị cài đặt…";
                } else {
                    str = "Preparing installation…";
                }
            } else if (str6.equals("installing")) {
                if (numValueOf != null && zIsVietnameseLocale) {
                    str = "Đang cài đặt hệ thống · " + numValueOf + "%";
                } else if (numValueOf != null) {
                    str = "Installing system · " + numValueOf + "%";
                } else {
                    str = zIsVietnameseLocale ? "Đang cài đặt hệ thống…" : "Installing system…";
                }
            } else if (zIsVietnameseLocale) {
                str = "Đang chuẩn bị cài đặt…";
            } else {
                str = "Preparing installation…";
            }
        } else if (str6.equals("acquiring_root")) {
            str = zIsVietnameseLocale ? "Đang chuẩn bị quyền hệ thống…" : "Preparing system access…";
        } else if (zIsVietnameseLocale) {
            str = "Đang chuẩn bị cài đặt…";
        } else {
            str = "Preparing installation…";
        }
        int iHashCode3 = str6.hashCode();
        if (iHashCode3 != -2017874546) {
            if (iHashCode3 != 900450407) {
                if (iHashCode3 == 1436154428 && str6.equals("waiting_network")) {
                    strM = zIsVietnameseLocale ? "Tự động tiếp tục ngay khi có Wi-Fi hoặc 4G/5G" : "Resumes automatically once Wi-Fi or cellular returns";
                } else if (zIsVietnameseLocale) {
                    strM = "Đang xác minh gói và môi trường hệ thống";
                } else {
                    strM = "Verifying package and system environment";
                }
            } else if (str6.equals("installing")) {
                if (zIsVietnameseLocale) {
                    str4 = "Bước ";
                    str5 = "/4 · Không tắt nguồn hoặc khởi động lại";
                } else {
                    str4 = "Step ";
                    str5 = "/4 · Do not power off or restart";
                }
                strM = ObjectListKt$$ExternalSyntheticOutline0.m(str4, iCoerceIn, str5);
            } else if (zIsVietnameseLocale) {
                strM = "Đang xác minh gói và môi trường hệ thống";
            } else {
                strM = "Verifying package and system environment";
            }
        } else if (str6.equals("acquiring_root")) {
            strM = zIsVietnameseLocale ? "Giữ nguồn ổn định · Không tắt máy hay khởi động lại" : "Keep power steady · Do not power off or restart";
        } else if (zIsVietnameseLocale) {
            strM = "Đang xác minh gói và môi trường hệ thống";
        } else {
            strM = "Verifying package and system environment";
        }
        String str7 = strM;
        if (str6.equals("waiting_network")) {
            str2 = zIsVietnameseLocale ? "Phiên và ROM đã tải vẫn được giữ nguyên 100%." : "Your session and downloaded ROM remain 100% intact.";
        } else if (str6.equals("installing")) {
            str2 = zIsVietnameseLocale ? "Bạn có thể khóa màn hình trong lúc chờ. Bước 6 sẽ hỏi trước khi khởi động lại." : "You may lock the screen while waiting. Step 6 will ask before restarting.";
        } else {
            str2 = zIsVietnameseLocale ? "CMTOplus đang giữ kết nối chạy nền ổn định, không cần chạm màn hình." : "CMTOplus is keeping the session active in the background.";
        }
        if (str6.equals("waiting_network")) {
            strM2 = zIsVietnameseLocale ? "Mạng…" : "Wait…";
        } else if (!str6.equals("installing")) {
            strM2 = zIsVietnameseLocale ? "Xử lý" : "Prep";
        } else if (numValueOf != null) {
            strM2 = numValueOf + "%";
        } else {
            strM2 = ObjectListKt$$ExternalSyntheticOutline0.m(zIsVietnameseLocale ? "B" : "S", iCoerceIn, "/4");
        }
        String strTake = StringsKt.take(7, strM2);
        if (str6.equals("waiting_network")) {
            str3 = zIsVietnameseLocale ? "CHỜ MẠNG" : "WAIT";
        } else if (!str6.equals("installing")) {
            str3 = zIsVietnameseLocale ? "ĐANG CHẠY" : "ACTIVE";
        } else if (numValueOf != null) {
            str3 = numValueOf + "%";
        } else {
            str3 = iCoerceIn + "/4";
        }
        String str8 = str3;
        boolean z3 = i2 >= 36;
        LiveNotificationSpec liveNotificationSpec = new LiveNotificationSpec(z3 ? LiveNotificationMode.PROMOTED_PROGRESS_STYLE : LiveNotificationMode.DECORATED_CUSTOM_VIEW, str, str7, str2, str8, strTake, i3, z2, true, z3, !z3, UnsignedKt.listOf((Object[]) new LiveProgressSegment[]{new LiveProgressSegment(25, -15304705), new LiveProgressSegment(25, -16337196), new LiveProgressSegment(25, -7643914), new LiveProgressSegment(25, -15681151)}));
        activity.getClass();
        return LiveNotificationBuilder.buildAndroidNotification(context, "operation-progress-ue", liveNotificationSpec, activity, R.drawable.stat_notify_sync, EmptyList.INSTANCE);
    }

    public static AppUpdate.ErrorKind classifyError$app(Exception exc, boolean z, boolean z2) {
        if (exc instanceof PrivateCacheFailure) {
            return AppUpdate.ErrorKind.PrivateCache;
        }
        if (Intrinsics.areEqual(exc.getMessage(), "ROM_SESSION_ACTIVE")) {
            return AppUpdate.ErrorKind.RomSessionActive;
        }
        if (Intrinsics.areEqual(exc.getMessage(), "APK_STORAGE_LOW")) {
            return AppUpdate.ErrorKind.StorageLow;
        }
        if (Intrinsics.areEqual(exc.getMessage(), "APK_SIGNER_MISMATCH")) {
            return AppUpdate.ErrorKind.SignerMismatch;
        }
        if (z || (exc instanceof RomDownload.Rejected)) {
            return AppUpdate.ErrorKind.InvalidPackage;
        }
        return z2 ? AppUpdate.ErrorKind.InstallFailed : AppUpdate.ErrorKind.DownloadFailed;
    }

    public static final boolean drainBounded(InputStream inputStream) {
        Object objCreateFailure;
        boolean z;
        try {
            try {
                byte[] bArr = new byte[2048];
                int i = 16384;
                while (true) {
                    z = true;
                    if (i <= 0) {
                        if (inputStream.read() < 0) {
                            break;
                        }
                        z = false;
                        break;
                    }
                    int i2 = inputStream.read(bArr, 0, Math.min(2048, i));
                    if (i2 < 0) {
                        break;
                    }
                    i -= i2;
                }
                inputStream.close();
                objCreateFailure = Boolean.valueOf(z);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ResultKt.closeFinally(inputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            objCreateFailure = ResultKt.createFailure(th3);
        }
        Object obj = Boolean.FALSE;
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = obj;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0104  */
    public static KeyGenerationFailure from(Exception exc) {
        boolean z;
        List list = SequencesKt.toList(SequencesKt.take(SequencesKt.generateSequence(exc, new RootLog$$ExternalSyntheticLambda0((byte) 29)), 6));
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof KeyStoreException) {
                arrayList.add(obj);
            }
        }
        KeyStoreException keyStoreException = (KeyStoreException) CollectionsKt.firstOrNull((List) arrayList);
        List list2 = ErrorReport.files;
        String strRedact$app = ErrorReport.redact$app(CollectionsKt.joinToString$default(list, " | ", null, null, new KitKt$$ExternalSyntheticLambda0(1 == true ? 1 : 0), 30));
        Integer numValueOf = keyStoreException != null ? Integer.valueOf(keyStoreException.getNumericErrorCode()) : null;
        boolean z2 = keyStoreException != null && keyStoreException.isTransientFailure();
        Integer numValueOf2 = keyStoreException != null ? Integer.valueOf(keyStoreException.getRetryPolicy()) : null;
        String string = keyStoreException != null ? keyStoreException.toString() : null;
        KeyGenerationFailure keyGenerationFailure = new KeyGenerationFailure("CMT_KEY_GENERATION public=" + numValueOf + " transient=" + z2 + " retry=" + numValueOf2 + ": " + strRedact$app, exc);
        keyGenerationFailure.publicCode = numValueOf;
        keyGenerationFailure.transientFailure = z2;
        keyGenerationFailure.retryPolicy = numValueOf2;
        keyGenerationFailure.transportFailure = numValueOf != null && numValueOf.intValue() == 4 && StringsKt.contains(strRedact$app, "Transaction failed on small parcel", false);
        if (numValueOf != null && numValueOf.intValue() == 10 && string != null) {
            MatcherMatchResult matcherMatchResultFind$default = Regex.find$default(KeyGenerationFailure.internalCodeSuffix, string);
            z = matcherMatchResultFind$default != null ? Intrinsics.areEqual(((ReversedListReadOnly) matcherMatchResultFind$default.getGroupValues()).get(1), "10") && Intrinsics.areEqual(((ReversedListReadOnly) matcherMatchResultFind$default.getGroupValues()).get(2), "-74") : StringsKt__StringsJVMKt.startsWith(string, "android.security.KeyStoreException: -74 (internal Keystore code: -74 message:", false);
        }
        keyGenerationFailure.keyMintNotProvisioned = z;
        VarHandle.storeStoreFence();
        return keyGenerationFailure;
    }

    public static DebugSessionHandle fromJson(JSONObject jSONObject) {
        Object objCreateFailure;
        try {
            String string = jSONObject.getString("id");
            string.getClass();
            String string2 = jSONObject.getString("code");
            string2.getClass();
            String string3 = jSONObject.getString("bridgeSlug");
            string3.getClass();
            String string4 = jSONObject.getString("resumeToken");
            string4.getClass();
            String string5 = jSONObject.getString("flowId");
            string5.getClass();
            objCreateFailure = new DebugSessionHandle(string, string2, string3, string4, string5);
            if (!DebugSessionHandle.HEX64.matches(string) || !DebugSessionHandle.HEX32.matches(string3) || !DebugSessionHandle.HEX48.matches(string4)) {
                objCreateFailure = null;
            }
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        return (DebugSessionHandle) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
    }

    public static final long fullJitterDelayMs(int i, long j, long j2, Random random, long j3) {
        random.getClass();
        if (j2 <= 0 || j <= 0) {
            if (j3 < 0) {
                return 0L;
            }
            return j3;
        }
        int iCoerceIn = UnsignedKt.coerceIn(i, 0, 62);
        for (int i2 = 0; i2 < iCoerceIn; i2++) {
            if (j < j2) {
                j = j > j2 / 2 ? j2 : j * 2;
            }
        }
        long jMin = Math.min(j2, j);
        long j4 = jMin < 0 ? 0L : jMin;
        long jCoerceIn = UnsignedKt.coerceIn(j3, 0L, j4);
        if (jCoerceIn >= j4) {
            return j4;
        }
        long j5 = (j4 - jCoerceIn) + 1;
        return jCoerceIn + (j5 <= 2147483647L ? random.nextInt((int) j5) : (random.nextLong() & Long.MAX_VALUE) % j5);
    }

    public static /* synthetic */ long fullJitterDelayMs$default(int i, long j, long j2, Random random, long j3, int i2) {
        if ((i2 & 8) != 0) {
            random = ThreadLocalRandom.current();
            random.getClass();
        }
        return fullJitterDelayMs(i, j, j2, random, (i2 & 16) != 0 ? 0L : j3);
    }

    public static DebugSessionView getLiveView() {
        return (DebugSessionView) DebugSessionService.liveView$delegate.getValue();
    }

    public static int inferPhaseIndex(String str) {
        switch (str.hashCode()) {
            case -1554387063:
                return !str.equals("FIX_READY_TIER1") ? 0 : 3;
            case -1554387062:
                return !str.equals("FIX_READY_TIER2") ? 0 : 3;
            case -1554387061:
                return !str.equals("FIX_READY_TIER3") ? 0 : 3;
            case -1402502040:
                return !str.equals("VERIFIED_BOOTED") ? 0 : 3;
            case -1269282165:
                return !str.equals("PENDING_WRITE_APPROVAL") ? 0 : 2;
            case -1093168553:
                return !str.equals("DIAGNOSED_NEEDS_SHIP") ? 0 : 2;
            case -1066939851:
                return !str.equals("AWAITING_REINSTALL") ? 0 : 3;
            case -218438640:
                return !str.equals("OPEN_DIAGNOSING") ? 0 : 1;
            case 50302178:
                return str.equals("COMMITTED_AWAITING_BOOT") ? 3 : 0;
            case 972868437:
                return !str.equals("AWAITING_RETRY") ? 0 : 3;
            case 1336133610:
                return !str.equals("BUILDING_FIX") ? 0 : 2;
            case 1400444885:
                return !str.equals("RESOLVED_COMMITTED") ? 0 : 3;
            case 1736739552:
                return !str.equals("ESCALATED_HUMAN") ? 0 : 1;
            default:
                return 0;
        }
    }

    public static final boolean isPreConnectNetworkError(Exception exc) {
        for (Throwable th : SequencesKt.take(SequencesKt.generateSequence(exc, new KitKt$$ExternalSyntheticLambda0((byte) 2)), 6)) {
            if ((th instanceof UnknownHostException) || (th instanceof ConnectException) || (th instanceof NoRouteToHostException) || (th instanceof BindException) || (th instanceof ConnectionShutdownException)) {
                return true;
            }
            if ((th instanceof StreamResetException) && ((StreamResetException) th).errorCode == 8) {
                return true;
            }
        }
        return false;
    }

    public static DebugSessionHandle load(Context context) {
        Object objCreateFailure;
        context.getClass();
        try {
            File file = new File(context.getNoBackupFilesDir(), "debug-session-ue.json");
            objCreateFailure = (!file.isFile() || file.length() > 8192) ? null : fromJson(new JSONObject(FilesKt.readText(file, Charsets.UTF_8)));
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        return (DebugSessionHandle) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0078  */
    public static AppUpdate$Companion$PersistedEtagEntry loadPersistedEtag$app(File file, String str) {
        Object objCreateFailure;
        AppUpdate appUpdate;
        try {
            if (file.isFile()) {
                long length = file.length();
                if (1 > length || length >= 32769) {
                    objCreateFailure = null;
                } else {
                    JSONObject jSONObject = new JSONObject(FilesKt.readText(file, Charsets.UTF_8));
                    if (jSONObject.optInt("clientVersion", -1) == 709 && Intrinsics.areEqual(jSONObject.optString("channel"), str)) {
                        String strOptString = jSONObject.optString("etag");
                        strOptString.getClass();
                        String string = StringsKt.trim(strOptString).toString();
                        if (string.length() <= 0 || string.length() > 256) {
                            string = null;
                        }
                        if (string == null) {
                            objCreateFailure = null;
                        } else {
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(BuildConfig.BUILD_TYPE);
                            if (jSONObjectOptJSONObject != null) {
                                appUpdate = parse(jSONObjectOptJSONObject);
                                if (appUpdate.versionCode <= 709) {
                                    appUpdate = null;
                                }
                            } else {
                                appUpdate = null;
                            }
                            AppUpdate$Companion$PersistedEtagEntry appUpdate$Companion$PersistedEtagEntry = new AppUpdate$Companion$PersistedEtagEntry();
                            appUpdate$Companion$PersistedEtagEntry.etag = string;
                            appUpdate$Companion$PersistedEtagEntry.release = appUpdate;
                            VarHandle.storeStoreFence();
                            objCreateFailure = appUpdate$Companion$PersistedEtagEntry;
                        }
                    } else {
                        objCreateFailure = null;
                    }
                }
            } else {
                objCreateFailure = null;
            }
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        return (AppUpdate$Companion$PersistedEtagEntry) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
    }

    public static final String optCleanString(String str, JSONObject jSONObject) {
        if (!jSONObject.isNull(str)) {
            String strOptString = jSONObject.optString(str);
            if (Intrinsics.areEqual(strOptString, "null")) {
                strOptString = null;
            }
            if (strOptString != null) {
                return strOptString;
            }
        }
        return "";
    }

    /* JADX WARN: Code duplicated, block: B:127:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:129:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:130:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:146:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:148:0x0302  */
    /* JADX WARN: Code duplicated, block: B:156:0x031d  */
    /* JADX INFO: renamed from: parse, reason: collision with other method in class */
    public static DebugSessionView m672parse(JSONObject jSONObject) throws JSONException {
        DebugEtaView debugEtaView;
        DebugActiveFix debugActiveFix;
        Object objCreateFailure;
        long jLongValue;
        Object objCreateFailure2;
        Integer numValueOf;
        DebugAutoGuided debugAutoGuided;
        DebugAutoGuided debugAutoGuided2;
        DebugProgressEntry debugProgressEntry;
        DebugProgressEntry debugProgressEntry2;
        Object objCreateFailure3;
        AppUpdate appUpdate;
        Long l;
        Object objCreateFailure4;
        Object objCreateFailure5;
        Object objCreateFailure6;
        Object objCreateFailure7;
        Object objCreateFailure8;
        String string = jSONObject.getString("state");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("progress");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        JSONArray jSONArray = jSONArrayOptJSONArray;
        IntRange intRangeUntil = UnsignedKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        Iterator it = intRangeUntil.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
            if (!intProgressionIterator.hasNext) {
                break;
            }
            try {
                JSONObject jSONObject2 = jSONArray.getJSONObject(intProgressionIterator.nextInt());
                try {
                    objCreateFailure8 = Long.valueOf(Instant.parse(jSONObject2.getString("at")).toEpochMilli());
                } catch (Throwable th) {
                    objCreateFailure8 = ResultKt.createFailure(th);
                }
                Object objValueOf = Long.valueOf(System.currentTimeMillis());
                if (objCreateFailure8 instanceof Result.Failure) {
                    objCreateFailure8 = objValueOf;
                }
                long jLongValue2 = ((Number) objCreateFailure8).longValue();
                String strOptString = jSONObject2.optString("stage");
                strOptString.getClass();
                String strOptString2 = jSONObject2.optString("messageVi");
                strOptString2.getClass();
                String strTake = StringsKt.take(300, strOptString2);
                String strOptString3 = jSONObject2.optString("detail");
                strOptString3.getClass();
                String strTake2 = StringsKt.take(500, strOptString3);
                DebugProgressEntry debugProgressEntry3 = new DebugProgressEntry();
                debugProgressEntry3.atEpochMs = jLongValue2;
                debugProgressEntry3.stage = strOptString;
                debugProgressEntry3.messageVi = strTake;
                debugProgressEntry3.detail = strTake2;
                VarHandle.storeStoreFence();
                objCreateFailure7 = debugProgressEntry3;
            } catch (Throwable th2) {
                objCreateFailure7 = ResultKt.createFailure(th2);
            }
            DebugProgressEntry debugProgressEntry4 = (DebugProgressEntry) (objCreateFailure7 instanceof Result.Failure ? null : objCreateFailure7);
            if (debugProgressEntry4 != null) {
                arrayList.add(debugProgressEntry4);
            }
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("timeline");
        if (jSONArrayOptJSONArray2 == null) {
            jSONArrayOptJSONArray2 = new JSONArray();
        }
        JSONArray jSONArray2 = jSONArrayOptJSONArray2;
        IntRange intRangeUntil2 = UnsignedKt.until(0, jSONArray2.length());
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = intRangeUntil2.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator2 = (IntProgressionIterator) it2;
            if (!intProgressionIterator2.hasNext) {
                break;
            }
            int iNextInt = intProgressionIterator2.nextInt();
            try {
                JSONObject jSONObject3 = jSONArray2.getJSONObject(iNextInt);
                String strOptString4 = jSONObject3.optString("id");
                if (StringsKt.isBlank(strOptString4)) {
                    strOptString4 = "tl-" + iNextInt;
                }
                try {
                    objCreateFailure6 = Long.valueOf(Instant.parse(jSONObject3.getString("at")).toEpochMilli());
                } catch (Throwable th3) {
                    objCreateFailure6 = ResultKt.createFailure(th3);
                }
                Object objValueOf2 = Long.valueOf(System.currentTimeMillis());
                if (objCreateFailure6 instanceof Result.Failure) {
                    objCreateFailure6 = objValueOf2;
                }
                long jLongValue3 = ((Number) objCreateFailure6).longValue();
                String strOptString5 = jSONObject3.optString("kind", "system_stage");
                strOptString5.getClass();
                String strOptString6 = jSONObject3.optString("stage");
                strOptString6.getClass();
                String strOptString7 = jSONObject3.optString("text");
                strOptString7.getClass();
                String strTake3 = StringsKt.take(1000, strOptString7);
                DebugTimelineItem debugTimelineItem = new DebugTimelineItem();
                debugTimelineItem.id = strOptString4;
                debugTimelineItem.atEpochMs = jLongValue3;
                debugTimelineItem.kind = strOptString5;
                debugTimelineItem.stage = strOptString6;
                debugTimelineItem.text = strTake3;
                VarHandle.storeStoreFence();
                objCreateFailure5 = debugTimelineItem;
            } catch (Throwable th4) {
                objCreateFailure5 = ResultKt.createFailure(th4);
            }
            boolean z = objCreateFailure5 instanceof Result.Failure;
            Object obj = objCreateFailure5;
            if (z) {
                obj = null;
            }
            DebugTimelineItem debugTimelineItem2 = (DebugTimelineItem) obj;
            if (debugTimelineItem2 == null || StringsKt.isBlank(debugTimelineItem2.text)) {
                debugTimelineItem2 = null;
            }
            if (debugTimelineItem2 != null) {
                arrayList2.add(debugTimelineItem2);
            }
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("eta");
        if (jSONObjectOptJSONObject != null) {
            String strOptString8 = jSONObjectOptJSONObject.optString("mode", "none");
            strOptString8.getClass();
            Integer numValueOf2 = (!jSONObjectOptJSONObject.has("minMinutes") || jSONObjectOptJSONObject.isNull("minMinutes")) ? null : Integer.valueOf(jSONObjectOptJSONObject.optInt("minMinutes"));
            Integer numValueOf3 = (!jSONObjectOptJSONObject.has("maxMinutes") || jSONObjectOptJSONObject.isNull("maxMinutes")) ? null : Integer.valueOf(jSONObjectOptJSONObject.optInt("maxMinutes"));
            if (!jSONObjectOptJSONObject.has("targetAt") || jSONObjectOptJSONObject.isNull("targetAt")) {
                l = null;
            } else {
                try {
                    objCreateFailure4 = Long.valueOf(Instant.parse(jSONObjectOptJSONObject.getString("targetAt")).toEpochMilli());
                } catch (Throwable th5) {
                    objCreateFailure4 = ResultKt.createFailure(th5);
                }
                if (objCreateFailure4 instanceof Result.Failure) {
                    objCreateFailure4 = null;
                }
                l = (Long) objCreateFailure4;
            }
            String strOptString9 = jSONObjectOptJSONObject.optString("labelVi");
            strOptString9.getClass();
            String strTake4 = StringsKt.take(240, strOptString9);
            String strOptString10 = jSONObjectOptJSONObject.optString("labelEn");
            strOptString10.getClass();
            String strTake5 = StringsKt.take(240, strOptString10);
            debugEtaView = new DebugEtaView();
            debugEtaView.mode = strOptString8;
            debugEtaView.minMinutes = numValueOf2;
            debugEtaView.maxMinutes = numValueOf3;
            debugEtaView.targetAtEpochMs = l;
            debugEtaView.labelVi = strTake4;
            debugEtaView.labelEn = strTake5;
            VarHandle.storeStoreFence();
        } else {
            debugEtaView = null;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("activeFix");
        if (jSONObjectOptJSONObject2 != null) {
            String string2 = jSONObjectOptJSONObject2.getString("tier");
            string2.getClass();
            String strOptString11 = jSONObjectOptJSONObject2.optString("summaryVi");
            strOptString11.getClass();
            String strTake6 = StringsKt.take(500, strOptString11);
            String strOptString12 = jSONObjectOptJSONObject2.optString("helperSha256");
            String str = ErrorCode$EnumUnboxingLocalUtility.m$1(strOptString12, "[a-f0-9]{64}", strOptString12) ? strOptString12 : null;
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("apkRelease");
            if (jSONObjectOptJSONObject3 != null) {
                try {
                    Regex regex = AppUpdate.APK_HOST_RE;
                    objCreateFailure3 = parse(jSONObjectOptJSONObject3);
                } catch (Throwable th6) {
                    objCreateFailure3 = ResultKt.createFailure(th6);
                }
                if (objCreateFailure3 instanceof Result.Failure) {
                    objCreateFailure3 = null;
                }
                appUpdate = (AppUpdate) objCreateFailure3;
            } else {
                appUpdate = null;
            }
            String strOptString13 = jSONObjectOptJSONObject2.optString("publishedAt");
            strOptString13.getClass();
            debugActiveFix = new DebugActiveFix();
            debugActiveFix.tier = string2;
            debugActiveFix.summaryVi = strTake6;
            debugActiveFix.helperSha256 = str;
            debugActiveFix.apkRelease = appUpdate;
            debugActiveFix.publishedAt = strOptString13;
            VarHandle.storeStoreFence();
        } else {
            debugActiveFix = null;
        }
        String strOptString14 = jSONObject.optString("startedAt");
        strOptString14.getClass();
        if (StringsKt.isBlank(strOptString14)) {
            strOptString14 = null;
        }
        long jLongValue4 = 0;
        if (strOptString14 != null) {
            try {
                objCreateFailure = Long.valueOf(Instant.parse(strOptString14).toEpochMilli());
            } catch (Throwable th7) {
                objCreateFailure = ResultKt.createFailure(th7);
            }
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = null;
            }
            Long l2 = (Long) objCreateFailure;
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                debugProgressEntry2 = (DebugProgressEntry) CollectionsKt.firstOrNull((List) arrayList);
                if (debugProgressEntry2 != null) {
                    jLongValue = debugProgressEntry2.atEpochMs;
                } else {
                    jLongValue = 0;
                }
            }
        } else {
            debugProgressEntry2 = (DebugProgressEntry) CollectionsKt.firstOrNull((List) arrayList);
            if (debugProgressEntry2 != null) {
                jLongValue = debugProgressEntry2.atEpochMs;
            } else {
                jLongValue = 0;
            }
        }
        String strOptString15 = jSONObject.optString("updatedAt");
        strOptString15.getClass();
        if (StringsKt.isBlank(strOptString15)) {
            strOptString15 = null;
        }
        if (strOptString15 != null) {
            try {
                objCreateFailure2 = Long.valueOf(Instant.parse(strOptString15).toEpochMilli());
            } catch (Throwable th8) {
                objCreateFailure2 = ResultKt.createFailure(th8);
            }
            if (objCreateFailure2 instanceof Result.Failure) {
                objCreateFailure2 = null;
            }
            Long l3 = (Long) objCreateFailure2;
            if (l3 != null) {
                jLongValue4 = l3.longValue();
            } else {
                debugProgressEntry = (DebugProgressEntry) CollectionsKt.lastOrNull(arrayList);
                if (debugProgressEntry != null) {
                    jLongValue4 = debugProgressEntry.atEpochMs;
                }
            }
        } else {
            debugProgressEntry = (DebugProgressEntry) CollectionsKt.lastOrNull(arrayList);
            if (debugProgressEntry != null) {
                jLongValue4 = debugProgressEntry.atEpochMs;
            }
        }
        if (!jSONObject.has("queuePosition") || jSONObject.isNull("queuePosition")) {
            numValueOf = null;
        } else {
            int iOptInt = jSONObject.optInt("queuePosition");
            numValueOf = Integer.valueOf(iOptInt);
            if (iOptInt <= 0) {
                numValueOf = null;
            }
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("autoGuided");
        if (jSONObjectOptJSONObject4 != null) {
            String strM = ErrorCode$EnumUnboxingLocalUtility.m("code", jSONObjectOptJSONObject4);
            if (strM.length() > 0) {
                String strOptString16 = jSONObjectOptJSONObject4.optString("reason");
                strOptString16.getClass();
                String strTake7 = StringsKt.take(500, strOptString16);
                DebugAutoGuided debugAutoGuided3 = new DebugAutoGuided();
                debugAutoGuided3.code = strM;
                debugAutoGuided3.reason = strTake7;
                VarHandle.storeStoreFence();
                debugAutoGuided2 = debugAutoGuided3;
            } else {
                debugAutoGuided2 = null;
            }
            debugAutoGuided = debugAutoGuided2;
        } else {
            arrayList2 = arrayList2;
            debugAutoGuided = null;
        }
        RemoteLabInvite remoteLabInviteM673parse = m673parse(jSONObject.optJSONObject("remoteLabInvite"));
        String string3 = jSONObject.getString("id");
        string3.getClass();
        String string4 = jSONObject.getString("code");
        string4.getClass();
        String string5 = jSONObject.getString("flowId");
        string5.getClass();
        string.getClass();
        DebugAutoGuided debugAutoGuided4 = debugAutoGuided;
        int iOptInt2 = jSONObject.optInt("attempt", 1);
        String strOptString17 = jSONObject.optString("bridgeUrl");
        strOptString17.getClass();
        DebugEtaView debugEtaView2 = debugEtaView;
        String strOptString18 = jSONObject.optString("bridgeSlug");
        strOptString18.getClass();
        Integer num = numValueOf;
        String strOptString19 = jSONObject.optString("etag");
        strOptString19.getClass();
        long j = jLongValue4;
        int iInferPhaseIndex = (!jSONObject.has("phaseIndex") || jSONObject.isNull("phaseIndex")) ? inferPhaseIndex(string) : UnsignedKt.coerceIn(jSONObject.optInt("phaseIndex", inferPhaseIndex(string)), 0, 3);
        int iOptInt3 = jSONObject.optInt("clusterSize", 1);
        if (iOptInt3 < 1) {
            iOptInt3 = 1;
        }
        DebugSessionView debugSessionView = new DebugSessionView();
        debugSessionView.id = string3;
        debugSessionView.code = string4;
        debugSessionView.flowId = string5;
        debugSessionView.state = string;
        debugSessionView.attempt = iOptInt2;
        debugSessionView.bridgeUrl = strOptString17;
        debugSessionView.bridgeSlug = strOptString18;
        debugSessionView.etag = strOptString19;
        debugSessionView.progress = arrayList;
        debugSessionView.activeFix = debugActiveFix;
        debugSessionView.phaseIndex = iInferPhaseIndex;
        debugSessionView.startedAtEpochMs = jLongValue;
        debugSessionView.updatedAtEpochMs = j;
        debugSessionView.queuePosition = num;
        debugSessionView.clusterSize = iOptInt3;
        debugSessionView.eta = debugEtaView2;
        debugSessionView.autoGuided = debugAutoGuided4;
        debugSessionView.timeline = arrayList2;
        debugSessionView.remoteLabInvite = remoteLabInviteM673parse;
        VarHandle.storeStoreFence();
        return debugSessionView;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    /* JADX WARN: Code duplicated, block: B:4:0x000c  */
    /* JADX WARN: Code duplicated, block: B:72:0x015b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0165  */
    /* JADX WARN: Code duplicated, block: B:76:0x0168  */
    /* JADX WARN: Code duplicated, block: B:79:0x018f A[LOOP:0: B:27:0x0085->B:79:0x018f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x01ab A[SYNTHETIC] */
    public static ArrayList parseCatalog(JSONObject jSONObject) throws JSONException {
        String strOptString;
        String strOptString2;
        List list;
        String strTake;
        String str;
        String str2;
        boolean z;
        boolean z2;
        ServiceOffer serviceOffer;
        String str3;
        EmptyList emptyList;
        boolean z3;
        Iterator it;
        String str4;
        String str5 = "VN";
        if (jSONObject.isNull("region")) {
            strOptString = "VN";
        } else {
            strOptString = jSONObject.optString("region");
            if (StringsKt.isBlank(strOptString)) {
                strOptString = "VN";
            }
        }
        String str6 = "INTL";
        String str7 = "Failed requirement.";
        if (!ArraysKt.toSet(new String[]{"VN", "INTL"}).contains(strOptString)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        String str8 = "VND";
        String str9 = "USD";
        String str10 = strOptString.equals("INTL") ? "USD" : "VND";
        String str11 = "currency";
        if (jSONObject.isNull("currency")) {
            strOptString2 = str10;
        } else {
            strOptString2 = jSONObject.optString("currency");
            if (StringsKt.isBlank(strOptString2)) {
                strOptString2 = str10;
            }
        }
        if (!strOptString2.equals(str10)) {
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        boolean zEquals = strOptString.equals("INTL");
        EmptyList emptyList2 = EmptyList.INSTANCE;
        if (zEquals) {
            Set set = UsdtWallet.SUPPORTED_NETWORKS;
            list = parseList(jSONObject.optJSONArray("usdtWallets"));
        } else {
            list = emptyList2;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("items");
        IntRange intRangeUntil = UnsignedKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil));
        Iterator it2 = intRangeUntil.iterator();
        while (true) {
            IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it2;
            if (!intProgressionIterator.hasNext) {
                return arrayList;
            }
            JSONObject jSONObject2 = jSONArray.getJSONObject(intProgressionIterator.nextInt());
            jSONObject2.getClass();
            String string = jSONObject2.getString(str11);
            if (!ArraysKt.toSet(new String[]{str8, str9}).contains(string)) {
                Util$$ExternalSyntheticLambda2.m(str7);
                return null;
            }
            if (!ArraysKt.toSet(new String[]{str5, str6}).contains(strOptString)) {
                Util$$ExternalSyntheticLambda2.m(str7);
                return null;
            }
            String str12 = str5;
            List list2 = list;
            long j = jSONObject2.getLong("amount");
            if (1 > j || j >= 2147483648L) {
                Util$$ExternalSyntheticLambda2.m(str7);
                return null;
            }
            boolean z4 = strOptString.equals(str6) || Intrinsics.areEqual(string, str9);
            JSONArray jSONArray2 = jSONArray;
            List list3 = z4 ? list2 : emptyList2;
            String str13 = strOptString;
            String str14 = str6;
            boolean zOptBoolean = jSONObject2.optBoolean("paused", false);
            if (zOptBoolean) {
                String strOptString3 = jSONObject2.optString("pauseMode", "manual");
                strOptString3.getClass();
                strTake = StringsKt.take(32, strOptString3);
            } else {
                strTake = "";
            }
            boolean z5 = (zOptBoolean || z4 || !jSONObject2.getBoolean("qrAvailable")) ? false : true;
            if (zOptBoolean || !z4) {
                str = str8;
                str2 = str9;
                z = false;
            } else {
                str = str8;
                str2 = str9;
                z = false;
                if (jSONObject2.optBoolean("usdtAvailable", false)) {
                    z2 = true;
                }
                str3 = str11;
                String string2 = jSONObject2.getString("id");
                string2.getClass();
                emptyList = emptyList2;
                if (zOptBoolean && jSONObject2.getBoolean("requestAvailable")) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                it = it2;
                boolean zOptBoolean2 = jSONObject2.optBoolean("accessRecovery");
                if (z4) {
                    str4 = str14;
                } else {
                    str4 = str12;
                }
                string.getClass();
                serviceOffer = new ServiceOffer();
                serviceOffer.id = string2;
                serviceOffer.amount = j;
                serviceOffer.qrAvailable = z5;
                serviceOffer.requestAvailable = z3;
                serviceOffer.accessRecovery = zOptBoolean2;
                serviceOffer.region = str4;
                serviceOffer.currency = string;
                serviceOffer.usdtAvailable = z2;
                serviceOffer.usdtWallets = list3;
                serviceOffer.paused = zOptBoolean;
                serviceOffer.pauseMode = strTake;
                VarHandle.storeStoreFence();
                if (string.equals(strOptString2)) {
                    Util$$ExternalSyntheticLambda2.m(str7);
                    return null;
                }
                arrayList.add(serviceOffer);
                str5 = str12;
                list = list2;
                it2 = it;
                jSONArray = jSONArray2;
                strOptString = str13;
                str6 = str14;
                str7 = str7;
                str8 = str;
                str9 = str2;
                str11 = str3;
                emptyList2 = emptyList;
            }
            z2 = z;
            str3 = str11;
            String string3 = jSONObject2.getString("id");
            string3.getClass();
            emptyList = emptyList2;
            if (zOptBoolean) {
                z3 = false;
            } else {
                z3 = false;
            }
            it = it2;
            boolean zOptBoolean3 = jSONObject2.optBoolean("accessRecovery");
            if (z4) {
                str4 = str14;
            } else {
                str4 = str12;
            }
            string.getClass();
            serviceOffer = new ServiceOffer();
            serviceOffer.id = string3;
            serviceOffer.amount = j;
            serviceOffer.qrAvailable = z5;
            serviceOffer.requestAvailable = z3;
            serviceOffer.accessRecovery = zOptBoolean3;
            serviceOffer.region = str4;
            serviceOffer.currency = string;
            serviceOffer.usdtAvailable = z2;
            serviceOffer.usdtWallets = list3;
            serviceOffer.paused = zOptBoolean;
            serviceOffer.pauseMode = strTake;
            VarHandle.storeStoreFence();
            if (string.equals(strOptString2)) {
                Util$$ExternalSyntheticLambda2.m(str7);
                return null;
            }
            arrayList.add(serviceOffer);
            str5 = str12;
            list = list2;
            it2 = it;
            jSONArray = jSONArray2;
            strOptString = str13;
            str6 = str14;
            str7 = str7;
            str8 = str;
            str9 = str2;
            str11 = str3;
            emptyList2 = emptyList;
        }
    }

    public static List parseList(JSONArray jSONArray) {
        int length;
        if (jSONArray == null) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int length2 = jSONArray.length();
        int i = 0;
        for (int i2 = 0; i2 < length2; i2++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
            if (jSONObjectOptJSONObject != null) {
                String strM = ErrorCode$EnumUnboxingLocalUtility.m("network", jSONObjectOptJSONObject);
                String strM2 = ErrorCode$EnumUnboxingLocalUtility.m("address", jSONObjectOptJSONObject);
                if (UsdtWallet.SUPPORTED_NETWORKS.contains(strM) && 20 <= (length = strM2.length()) && length < 81) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= strM2.length()) {
                            strM.getClass();
                            UsdtWallet usdtWallet = new UsdtWallet();
                            usdtWallet.network = strM;
                            usdtWallet.address = strM2;
                            VarHandle.storeStoreFence();
                            arrayList.add(usdtWallet);
                            break;
                        }
                        char cCharAt = strM2.charAt(i3);
                        if (Character.isISOControl(cCharAt) || TuplesKt.isWhitespace(cCharAt)) {
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (hashSet.add(((UsdtWallet) obj).network)) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.sortedWith(arrayList2, new UsdtWallet$Companion$parseList$$inlined$sortedBy$1());
    }

    public static Long parseRetryAfterMs$default(String str) {
        String string;
        Object objCreateFailure;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && (string = StringsKt.trim(str).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                for (int i = 0; i < string.length(); i++) {
                    char cCharAt = string.charAt(i);
                    if ('0' > cCharAt || cCharAt >= ':') {
                        try {
                            objCreateFailure = Long.valueOf(ZonedDateTime.parse(string, DateTimeFormatter.RFC_1123_DATE_TIME).toInstant().toEpochMilli());
                        } catch (Throwable th) {
                            objCreateFailure = ResultKt.createFailure(th);
                        }
                        if (objCreateFailure instanceof Result.Failure) {
                            objCreateFailure = null;
                        }
                        Long l = (Long) objCreateFailure;
                        if (l != null) {
                            return Long.valueOf(UnsignedKt.coerceIn(l.longValue() - jCurrentTimeMillis, 0L, 120000L));
                        }
                        return null;
                    }
                }
                Long longOrNull = StringsKt__StringsJVMKt.toLongOrNull(10, string);
                if (longOrNull == null) {
                    return 120000L;
                }
                long jLongValue = longOrNull.longValue();
                if (jLongValue >= 120) {
                    return 120000L;
                }
                return Long.valueOf(jLongValue * 1000);
            }
        }
        return null;
    }

    public static DebugSessionClient$PollResult pollOrWaitResult$app(DebugSessionHandle debugSessionHandle, String str, String str2, int i) {
        DebugSessionClient$PollResult debugSessionClient$PollResult;
        str.getClass();
        str2.getClass();
        String strTrimEnd = StringsKt.trimEnd(com.xuannguyen.cmtoppo.BuildConfig.SERVICE_URL, '/');
        if (!StringsKt__StringsJVMKt.startsWith(strTrimEnd, "https://", false)) {
            return new DebugSessionClient$PollResult(null, null);
        }
        String encodedInst = str;
        try {
            encodedInst = URLEncoder.encode(str, "UTF-8");
        } catch (Exception unusedEnc) {
        }
        String strM = ObjectListKt$$ExternalSyntheticOutline0.m(strTrimEnd, "/api/cmt/debug-sessions/", debugSessionHandle.id, "/status", "?installation=" + encodedInst + "&timeout=" + UnsignedKt.coerceIn(i, 1000, 20000) + (str2.length() > 0 ? ObjectListKt$$ExternalSyntheticOutline0.m("&etag=", URLEncoder.encode(str2, "UTF-8")) : ""));
        try {
            OkHttpTransportAdapter okHttpTransportAdapter = CmtHttpTransport.sharedOkHttp;
            HttpTransport httpTransportResolveForUrl$app = CmtHttpTransport.resolveForUrl$app(strM);
            Map mapSingletonMap = Collections.singletonMap("X-CMT-Debug-Token", debugSessionHandle.resumeToken);
            mapSingletonMap.getClass();
            HttpResponse httpResponseExecute = httpTransportResolveForUrl$app.execute(new HttpRequest(strM, "GET", mapSingletonMap, null, 10000, i + 6000, 1176));
            try {
                if (httpResponseExecute.isSuccessful()) {
                    byte[] boundedBytes$default = readBoundedBytes$default(httpResponseExecute, 131072, null, 6);
                    if (boundedBytes$default == null) {
                        DebugSessionClient$PollResult debugSessionClient$PollResult2 = new DebugSessionClient$PollResult(null, null);
                        httpResponseExecute.close();
                        return debugSessionClient$PollResult2;
                    }
                    debugSessionClient$PollResult = new DebugSessionClient$PollResult(m672parse(new JSONObject(new String(boundedBytes$default, Charsets.UTF_8))), null);
                } else {
                    Long retryAfterMs$default = (httpResponseExecute.getCode() == 429 || httpResponseExecute.getCode() == 503) ? parseRetryAfterMs$default(httpResponseExecute.header("Retry-After")) : null;
                    httpResponseExecute.drainAndClose();
                    debugSessionClient$PollResult = new DebugSessionClient$PollResult(null, retryAfterMs$default);
                }
                httpResponseExecute.close();
                return debugSessionClient$PollResult;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ResultKt.closeFinally(httpResponseExecute, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return new DebugSessionClient$PollResult(null, null);
        }
    }

    public static void publishLiveView(DebugSessionView debugSessionView) {
        Object objCreateFailure;
        try {
            objCreateFailure = Looper.getMainLooper();
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = null;
        }
        Looper looper = (Looper) objCreateFailure;
        if (looper == null || Looper.myLooper() == looper) {
            DebugSessionService.liveView$delegate.setValue(debugSessionView);
            return;
        }
        Handler handler = new Handler(looper);
        ComponentDialog$$ExternalSyntheticLambda0 componentDialog$$ExternalSyntheticLambda0 = new ComponentDialog$$ExternalSyntheticLambda0((byte) 15);
        componentDialog$$ExternalSyntheticLambda0.f$0 = debugSessionView;
        VarHandle.storeStoreFence();
        handler.post(componentDialog$$ExternalSyntheticLambda0);
    }

    public static final byte[] readBoundedBytes(HttpResponse httpResponse, int i, boolean z, Function0 function0) throws Exception {
        if (i < 0) {
            Util$$ExternalSyntheticLambda2.m("maxBytes must be non-negative");
            return null;
        }
        InputStream inputStreamErrorStream = z ? httpResponse.errorStream() : httpResponse.bodyStream();
        if (inputStreamErrorStream == null) {
            return null;
        }
        int iMin = Math.min(i, 32768);
        if (iMin < 256) {
            iMin = 256;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(iMin);
        byte[] bArr = new byte[32768];
        int i2 = 0;
        while (true) {
            try {
                try {
                    int i3 = inputStreamErrorStream.read(bArr, 0, Math.min(32768, (i - i2) + 1));
                    if (i3 < 0) {
                        inputStreamErrorStream.close();
                        return byteArrayOutputStream.toByteArray();
                    }
                    i2 += i3;
                    if (i2 > i) {
                        httpResponse.abort();
                        if (function0 != null) {
                            function0.invoke();
                            throw new StartupException();
                        }
                        throw new ResponseTooLargeException("HTTP response exceeds " + i + " bytes");
                    }
                    byteArrayOutputStream.write(bArr, 0, i3);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ResultKt.closeFinally(inputStreamErrorStream, th);
                        throw th2;
                    }
                }
            } catch (ResponseTooLargeException e) {
                throw e;
            } catch (Exception e2) {
                httpResponse.abort();
                throw e2;
            }
        }
    }

    public static /* synthetic */ byte[] readBoundedBytes$default(HttpResponse httpResponse, int i, Function0 function0, int i2) {
        boolean z = !httpResponse.isSuccessful();
        if ((i2 & 4) != 0) {
            function0 = null;
        }
        return readBoundedBytes(httpResponse, i, z, function0);
    }

    public static void rebindAfterReinstall(String str, String str2, String str3, String str4) {
        String strTrimEnd = StringsKt.trimEnd(com.xuannguyen.cmtoppo.BuildConfig.SERVICE_URL, '/');
        if (StringsKt__StringsJVMKt.startsWith(strTrimEnd, "https://", false)) {
            String strConcat = strTrimEnd.concat("/api/cmt/debug-sessions/rebind");
            String string = new JSONObject().put("bridgeSlug", str).put("resumeToken", str2).put("newJobId", str3).put("installationHash", str4).toString();
            string.getClass();
            Charset charset = Charsets.UTF_8;
            byte[] bytes = string.getBytes(charset);
            bytes.getClass();
            try {
                OkHttpTransportAdapter okHttpTransportAdapter = CmtHttpTransport.sharedOkHttp;
                HttpTransport httpTransportResolveForUrl$app = CmtHttpTransport.resolveForUrl$app(strConcat);
                Map mapSingletonMap = Collections.singletonMap("Content-Type", "application/json");
                mapSingletonMap.getClass();
                HttpResponse httpResponseExecute = httpTransportResolveForUrl$app.execute(new HttpRequest(strConcat, "POST", mapSingletonMap, bytes, 15000, 20000, 1152));
                try {
                    if (httpResponseExecute.isSuccessful()) {
                        byte[] boundedBytes$default = readBoundedBytes$default(httpResponseExecute, 131072, null, 6);
                        if (boundedBytes$default == null) {
                            httpResponseExecute.close();
                            return;
                        }
                        m672parse(new JSONObject(new String(boundedBytes$default, charset)));
                    } else {
                        httpResponseExecute.drainAndClose();
                    }
                    httpResponseExecute.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ResultKt.closeFinally(httpResponseExecute, th);
                        throw th2;
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public static TicketStatus received(long j) {
        return new TicketStatus("received", (Long) null, UnsignedKt.listOf(new TicketUpdate(j, "received", "", "admin")), (RemoteLabInvite) null, 24);
    }

    public static void save(Context context, DebugSessionHandle debugSessionHandle) {
        context.getClass();
        File file = new File(context.getNoBackupFilesDir(), "debug-session-ue.json");
        if (debugSessionHandle == null) {
            file.delete();
            return;
        }
        SimUpgrade simUpgrade = JobStore.Companion;
        String string = debugSessionHandle.toJson().toString();
        string.getClass();
        SimUpgrade.atomic(file, string);
    }

    public static void savePersistedEtag$app(File file, String str, String str2, AppUpdate appUpdate) {
        file.getClass();
        if (StringsKt.isBlank(str2) || str2.length() > 256) {
            return;
        }
        try {
            JSONObject jSONObjectPut = new JSONObject().put("channel", str).put("clientVersion", com.xuannguyen.cmtoppo.BuildConfig.VERSION_CODE).put("etag", str2).put(BuildConfig.BUILD_TYPE, appUpdate != null ? appUpdate.toJson() : JSONObject.NULL);
            SimUpgrade simUpgrade = JobStore.Companion;
            String string = jSONObjectPut.toString();
            string.getClass();
            SimUpgrade.atomic(file, string);
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }

    public static void start(Context context) {
        context.getClass();
        if (DebugSessionService.dataSyncTimedOut.get()) {
            return;
        }
        Regex regex = DebugSessionHandle.HEX64;
        if (load(context) == null) {
            return;
        }
        try {
            context.startForegroundService(new Intent(context, (Class<?>) DebugSessionService.class).setAction("debug_session.start"));
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }

    public static void stop(Context context) {
        context.getClass();
        try {
            context.startService(new Intent(context, (Class<?>) DebugSessionService.class).setAction("debug_session.stop"));
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }

    public static void stop$app(Context context) {
        context.getClass();
        OperationKeepAliveService.latestSnapshot = null;
        if (OperationKeepAliveService.running.get()) {
            try {
                context.startService(new Intent(context, (Class<?>) OperationKeepAliveService.class).setAction("operation.keepalive.stop"));
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
        }
    }

    public static AppUpdate parse(JSONObject jSONObject) throws JSONException {
        Object objCreateFailure;
        String host;
        String rawPath;
        long j = jSONObject.getLong("versionCode");
        String string = jSONObject.getString("versionName");
        string.getClass();
        long j2 = jSONObject.getLong("bytes");
        String string2 = jSONObject.getString("sha256");
        string2.getClass();
        String string3 = jSONObject.getString("url");
        string3.getClass();
        String string4 = jSONObject.getJSONObject("notes").getString("vi");
        string4.getClass();
        String string5 = jSONObject.getJSONObject("notes").getString("en");
        string5.getClass();
        AppUpdate appUpdate = new AppUpdate();
        appUpdate.versionCode = j;
        appUpdate.versionName = string;
        appUpdate.bytes = j2;
        appUpdate.sha256 = string2;
        appUpdate.url = string3;
        appUpdate.notesVi = string4;
        appUpdate.notesEn = string5;
        VarHandle.storeStoreFence();
        if (1 <= j && j < 2147483648L && ErrorCode$EnumUnboxingLocalUtility.m726m("[A-Za-z0-9_.+-]{1,64}", string)) {
            if (1 <= j2 && j2 < 100663297 && ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9]{64}", string2)) {
                if (StringsKt__StringsJVMKt.startsWith(string3, "https://", false) && !StringsKt.contains$default((CharSequence) string3, '?') && !StringsKt.contains$default((CharSequence) string3, '#') && !StringsKt.contains$default((CharSequence) string3, '@')) {
                    try {
                        objCreateFailure = new URI(string3);
                    } catch (Throwable th) {
                        objCreateFailure = ResultKt.createFailure(th);
                    }
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = null;
                    }
                    URI uri = (URI) objCreateFailure;
                    if (uri != null && Intrinsics.areEqual(uri.getScheme(), "https") && uri.getUserInfo() == null && uri.getPort() == -1 && (host = uri.getHost()) != null) {
                        String lowerCase = host.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        if (AppUpdate.APK_HOST_RE.matches(lowerCase) && !StringsKt__StringsJVMKt.endsWith(lowerCase, ".local", false) && !StringsKt__StringsJVMKt.endsWith(lowerCase, ".localhost", false) && !StringsKt__StringsJVMKt.endsWith(lowerCase, ".internal", false) && (rawPath = uri.getRawPath()) != null) {
                            Pattern patternCompile = Pattern.compile("^/" + string2 + "/[A-Za-z0-9._-]+\\.apk$");
                            patternCompile.getClass();
                            if (patternCompile.matcher(rawPath).matches()) {
                                if (appUpdate.notesVi.length() <= 500 && appUpdate.notesEn.length() <= 500) {
                                    return appUpdate;
                                }
                                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                                return null;
                            }
                        }
                    }
                }
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                return null;
            }
            Util$$ExternalSyntheticLambda2.m("Failed requirement.");
            return null;
        }
        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
        return null;
    }

    /* JADX INFO: renamed from: parse, reason: collision with other method in class */
    public static RemoteLabInvite m673parse(JSONObject jSONObject) {
        Object objCreateFailure;
        Object objCreateFailure2;
        if (jSONObject == null) {
            return null;
        }
        String strM = ErrorCode$EnumUnboxingLocalUtility.m("sessionId", jSONObject);
        Regex regex = RemoteLabProtocol.DEEP_LINK_CODE_REGEX;
        String strOptString = jSONObject.optString("code");
        strOptString.getClass();
        String strNormalizeCode = RemoteLabProtocol.normalizeCode(strOptString);
        if (strNormalizeCode == null || StringsKt.isBlank(strM)) {
            return null;
        }
        try {
            objCreateFailure = Long.valueOf(Instant.parse(jSONObject.getString("expiresAt")).toEpochMilli());
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = null;
        }
        Long l = (Long) objCreateFailure;
        if (l == null) {
            return null;
        }
        long jLongValue = l.longValue();
        try {
            objCreateFailure2 = Long.valueOf(Instant.parse(jSONObject.optString("requestedAt")).toEpochMilli());
        } catch (Throwable th2) {
            objCreateFailure2 = ResultKt.createFailure(th2);
        }
        if (objCreateFailure2 instanceof Result.Failure) {
            objCreateFailure2 = 0L;
        }
        long jLongValue2 = ((Number) objCreateFailure2).longValue();
        String strTake = StringsKt.take(64, strM);
        Regex regex2 = RemoteLabProtocol.DEEP_LINK_CODE_REGEX;
        String code = RemoteLabProtocol.formatCode(strNormalizeCode);
        boolean zOptBoolean = jSONObject.optBoolean("claimed", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("connected", false);
        RemoteLabInvite remoteLabInvite = new RemoteLabInvite();
        remoteLabInvite.sessionId = strTake;
        remoteLabInvite.code = code;
        remoteLabInvite.expiresAtMs = jLongValue;
        remoteLabInvite.requestedAtMs = jLongValue2;
        remoteLabInvite.claimed = zOptBoolean;
        remoteLabInvite.connected = zOptBoolean2;
        VarHandle.storeStoreFence();
        return remoteLabInvite;
    }

    /* JADX INFO: renamed from: parse, reason: collision with other method in class */
    public static TicketStatus m674parse(JSONObject jSONObject) throws JSONException {
        Object objCreateFailure;
        String string = jSONObject.getString("state");
        AutoGuidedInfo autoGuidedInfo = null;
        if (TicketStatus.STATES.contains(string)) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("updates");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            JSONArray jSONArray = jSONArrayOptJSONArray;
            IntRange intRangeUntil = UnsignedKt.until(0, jSONArray.length());
            ArrayList arrayList = new ArrayList();
            Iterator it = intRangeUntil.iterator();
            while (true) {
                IntProgressionIterator intProgressionIterator = (IntProgressionIterator) it;
                if (intProgressionIterator.hasNext) {
                    int iNextInt = intProgressionIterator.nextInt();
                    List list = TicketStatus.STATES;
                    try {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(iNextInt);
                        String str = Intrinsics.areEqual(jSONObject2.optString("role", "admin"), "user") ? "user" : "admin";
                        long epochMilli = Instant.parse(jSONObject2.getString("at")).toEpochMilli();
                        String string2 = jSONObject2.getString("state");
                        if (!TicketStatus.STATES.contains(string2)) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        string2.getClass();
                        String strOptString = jSONObject2.optString("text");
                        strOptString.getClass();
                        objCreateFailure = new TicketUpdate(epochMilli, string2, StringsKt.take(1000, strOptString), str);
                    } catch (Throwable th) {
                        objCreateFailure = ResultKt.createFailure(th);
                    }
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = null;
                    }
                    TicketUpdate ticketUpdate = (TicketUpdate) objCreateFailure;
                    if (ticketUpdate != null) {
                        arrayList.add(ticketUpdate);
                    }
                } else {
                    Long lValueOf = null;
                    if (!jSONObject.isNull("etaAt")) {
                        try {
                            lValueOf = Long.valueOf(Instant.parse(jSONObject.getString("etaAt")).toEpochMilli());
                        } catch (Throwable unusedEta) {
                        }
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("autoGuided");
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString2 = jSONObjectOptJSONObject.optString("kind");
                        String strOptString3 = jSONObjectOptJSONObject.optString("code");
                        strOptString2.getClass();
                        if (!StringsKt.isBlank(strOptString2)) {
                            strOptString3.getClass();
                            if (!StringsKt.isBlank(strOptString3)) {
                                String strOptString4 = jSONObjectOptJSONObject.optString("reason");
                                strOptString4.getClass();
                                String strTake = StringsKt.take(300, strOptString4);
                                autoGuidedInfo = new AutoGuidedInfo();
                                autoGuidedInfo.kind = strOptString2;
                                autoGuidedInfo.code = strOptString3;
                                autoGuidedInfo.reason = strTake;
                                VarHandle.storeStoreFence();
                            }
                        }
                    }
                    RemoteLabInvite remoteLabInviteM673parse = m673parse(jSONObject.optJSONObject("remoteLabInvite"));
                    string.getClass();
                    return new TicketStatus(string, lValueOf, arrayList, autoGuidedInfo, remoteLabInviteM673parse);
                }
            }
        } else {
            Util$$ExternalSyntheticLambda2.m("Unknown ticket state");
            return null;
        }
    }

    public static SupportTicket parse(JSONObject jSONObject, boolean z) {
        Object objCreateFailure;
        try {
            String string = jSONObject.getString("id");
            string.getClass();
            String string2 = jSONObject.getString("code");
            string2.getClass();
            String string3 = jSONObject.getString("token");
            string3.getClass();
            objCreateFailure = new SupportTicket(string, string2, string3, z);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = null;
        }
        SupportTicket supportTicket = (SupportTicket) objCreateFailure;
        if (supportTicket == null || !ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9]{64}", supportTicket.id) || !ErrorCode$EnumUnboxingLocalUtility.m726m("CMT-[A-F0-9]{6}", supportTicket.code)) {
            return null;
        }
        String str = supportTicket.token;
        if (ErrorCode$EnumUnboxingLocalUtility.m727m("[a-f0-9]{48}", str, str)) {
            return supportTicket;
        }
        return null;
    }
}
