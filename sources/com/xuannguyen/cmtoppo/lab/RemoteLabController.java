package com.xuannguyen.cmtoppo.lab;

import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.PowerManager;
import android.os.SystemClock;
import android.system.Os;
import android.util.Log;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.text.MultiParagraph$$ExternalSyntheticLambda0;
import androidx.compose.ui.text.input.PartialGapBuffer;
import androidx.emoji2.text.EmojiProcessor;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.ErrorState;
import com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda3;
import com.xuannguyen.cmtoppo.ui.Cta$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.net.ProtocolException;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.Date;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import okhttp3.Dispatcher;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import okhttp3.internal.ws.RealWebSocket;
import okio.ByteString;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteLabController {
    public StateFlowImpl _state;
    public volatile RemoteLabLease activeLease;
    public volatile PartialGapBuffer adbHandle;
    public AtomicLong generation;
    public volatile RemoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3 heartbeatTask;
    public AtomicLong lastUiMetricsSyncMs;
    public AtomicInteger reconnectAttempt;
    public volatile RemoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3 reconnectTask;
    public AtomicLong rxBytes;
    public ReadonlyStateFlow state;
    public volatile RemoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3 ttlTask;
    public AtomicLong txBytes;
    public volatile RemoteLabService$createAndroidEnvironment$1$openWebSocket$handle$1 wsHandle;

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.lab.RemoteLabController$attachWebSocket$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AnonymousClass2 {
        public /* synthetic */ PartialGapBuffer $adb;
        public /* synthetic */ RemoteLabService$createAndroidEnvironment$1 $env;
        public /* synthetic */ String $fallbackClaimNormalizedCode;
        public /* synthetic */ long $gen;
        public /* synthetic */ RemoteLabLease $lease;
        public /* synthetic */ boolean $resumed;
        public /* synthetic */ RemoteLabController this$0;
    }

    public final void appendLog(RemoteLabService$createAndroidEnvironment$1 remoteLabService$createAndroidEnvironment$1, String str) {
        Object value;
        RemoteLabState remoteLabState;
        remoteLabService$createAndroidEnvironment$1.getClass();
        str.getClass();
        Log.i("CMT_REMOTE_LAB", str);
        String strM = ErrorCode$EnumUnboxingLocalUtility.m("[", new SimpleDateFormat("HH:mm:ss", Locale.US).format(new Date(System.currentTimeMillis())), "] ", str);
        StateFlowImpl stateFlowImpl = this._state;
        do {
            value = stateFlowImpl.getValue();
            remoteLabState = (RemoteLabState) value;
        } while (!stateFlowImpl.compareAndSet(value, RemoteLabState.copy$default(remoteLabState, null, null, null, null, 0L, 0, 0L, 0L, false, null, false, false, null, null, CollectionsKt.takeLast(28, CollectionsKt.plus(remoteLabState.logs, strM)), 16383)));
    }

    /* JADX WARN: Type inference failed for: r8v7, types: [int, short] */
    public final void attachWebSocket(long j, RemoteLabService$createAndroidEnvironment$1 remoteLabService$createAndroidEnvironment$1, RemoteLabLease remoteLabLease, PartialGapBuffer partialGapBuffer, boolean z, String str) throws JSONException {
        Object value;
        String strConcat;
        Object objCreateFailure;
        if (isStale(j)) {
            partialGapBuffer.closeQuietly();
            return;
        }
        long jCurrentTimeMillis = remoteLabLease.expiresAtMs - System.currentTimeMillis();
        long j2 = jCurrentTimeMillis < 10000 ? 10000L : jCurrentTimeMillis;
        RemoteLabService remoteLabService = remoteLabService$createAndroidEnvironment$1.this$0;
        MediaType mediaType = RemoteLabService.JSON_MEDIA;
        remoteLabService.releaseLocks();
        long jCoerceIn = UnsignedKt.coerceIn(j2, 60000L, 10800000L);
        try {
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) remoteLabService.getSystemService(PowerManager.class)).newWakeLock(1, "CMT:RemoteLab");
            wakeLockNewWakeLock.setReferenceCounted(false);
            wakeLockNewWakeLock.acquire(jCoerceIn);
            remoteLabService.wakeLock = wakeLockNewWakeLock;
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        try {
            WifiManager.WifiLock wifiLockCreateWifiLock = ((WifiManager) remoteLabService.getApplicationContext().getSystemService(WifiManager.class)).createWifiLock(4, "CMT:RemoteLabWifi");
            wifiLockCreateWifiLock.setReferenceCounted(false);
            wifiLockCreateWifiLock.acquire();
            remoteLabService.wifiLock = wifiLockCreateWifiLock;
        } catch (Throwable th2) {
            ResultKt.createFailure(th2);
        }
        StateFlowImpl stateFlowImpl = this._state;
        do {
            value = stateFlowImpl.getValue();
        } while (!stateFlowImpl.compareAndSet(value, RemoteLabState.copy$default((RemoteLabState) value, null, null, remoteLabLease.sessionId, Integer.valueOf(partialGapBuffer.bufStart), remoteLabLease.expiresAtMs, 0, 0L, 0L, false, null, false, false, remoteLabService$createAndroidEnvironment$1.strings.statusOpeningWs, null, null, 28643)));
        PostbootReadiness postbootReadiness = ((RemoteLabState) this._state.getValue()).postbootReadiness;
        boolean z2 = postbootReadiness == PostbootReadiness.ArmedHandsFree || postbootReadiness == PostbootReadiness.ArmedNeedsUnlock;
        int i = partialGapBuffer.bufStart;
        int i2 = partialGapBuffer.bufEnd;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$gen = j;
        anonymousClass2.$lease = remoteLabLease;
        anonymousClass2.$env = remoteLabService$createAndroidEnvironment$1;
        anonymousClass2.$resumed = z;
        anonymousClass2.$fallbackClaimNormalizedCode = str;
        anonymousClass2.$adb = partialGapBuffer;
        VarHandle.storeStoreFence();
        RemoteLabService remoteLabService2 = remoteLabService$createAndroidEnvironment$1.this$0;
        MediaType mediaType2 = RemoteLabService.JSON_MEDIA;
        String strServiceBaseUrl = remoteLabService2.serviceBaseUrl();
        Regex regex = RemoteLabProtocol.DEEP_LINK_CODE_REGEX;
        String strConcat2 = remoteLabLease.wsPath;
        String str2 = remoteLabLease.sessionId;
        String strTrimEnd = StringsKt.trimEnd(ErrorCode$EnumUnboxingLocalUtility.m(str2, strServiceBaseUrl), '/');
        if (StringsKt__StringsJVMKt.startsWith(strTrimEnd, "https://", false)) {
            strConcat = "wss://".concat(StringsKt.removePrefix("https://", strTrimEnd));
        } else {
            if (!StringsKt__StringsJVMKt.startsWith(strTrimEnd, "http://", false)) {
                Util$$ExternalSyntheticLambda2.m("Unsupported service URL: ".concat(strServiceBaseUrl));
                return;
            }
            strConcat = "ws://".concat(StringsKt.removePrefix("http://", strTrimEnd));
        }
        if (!StringsKt__StringsJVMKt.startsWith(strConcat2, "/", false)) {
            strConcat2 = "/".concat(strConcat2);
        }
        String encodedSession;
        try {
            encodedSession = java.net.URLEncoder.encode(str2, "UTF-8");
        } catch (Exception unusedEnc) {
            encodedSession = str2;
        }
        String strM = ErrorCode$EnumUnboxingLocalUtility.m(strConcat, strConcat2, "?role=phone&session=", encodedSession);
        Request.Builder builder = new Request.Builder((byte) 0);
        builder.url(strM);
        builder.header("Authorization", "Bearer ".concat(remoteLabLease.phoneToken));
        builder.header("User-Agent", "CMT-Lab-Android/709");
        Request requestBuild = builder.build();
        try {
            objCreateFailure = Os.uname().release;
        } catch (Throwable th3) {
            objCreateFailure = ResultKt.createFailure(th3);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = "";
        }
        String str3 = (String) objCreateFailure;
        ExecutorService executorService = RemoteLabAdbHelper.nsdExecutor;
        int iCurrentBootCount = RemoteLabAdbHelper.currentBootCount(remoteLabService$createAndroidEnvironment$1.this$0);
        long jElapsedRealtime = SystemClock.elapsedRealtime() / 1000;
        JSONObject jSONObject = new JSONObject();
        String str4 = Build.MODEL;
        if (str4 == null) {
            str4 = "";
        }
        JSONObject jSONObjectPut = jSONObject.put("model", str4);
        String str5 = Build.PRODUCT;
        if (str5 == null) {
            str5 = "";
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("product", str5);
        String str6 = Build.DEVICE;
        if (str6 == null) {
            str6 = "";
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("device", str6).put("kernel", str3);
        String str7 = Build.VERSION.RELEASE;
        if (str7 == null) {
            str7 = "";
        }
        String string = jSONObjectPut3.put("androidVersion", str7).put("sdkInt", Build.VERSION.SDK_INT).put("maxData", i2).put("features", "shell_v2,cmd,stat_v2,ls_v2,fixed_push_mkdir,abb_exec").put("connectPort", i).put("bootCount", iCurrentBootCount).put("uptimeSeconds", jElapsedRealtime).put("resumed", z).put("postbootArmed", z2).toString();
        string.getClass();
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        bytes.getClass();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        OkHttpClient okHttpClient = (OkHttpClient) remoteLabService$createAndroidEnvironment$1.this$0.wsHttpClient$delegate.getValue();
        EmojiProcessor emojiProcessor = new EmojiProcessor();
        emojiProcessor.mSpanFactory = ref$ObjectRef;
        emojiProcessor.mMetadataRepo = bytes;
        emojiProcessor.mGlyphChecker = anonymousClass2;
        VarHandle.storeStoreFence();
        okHttpClient.getClass();
        TaskRunner taskRunner = TaskRunner.INSTANCE;
        Random random = new Random();
        long j3 = okHttpClient.minWebSocketMessageToCompress;
        taskRunner.getClass();
        RealWebSocket realWebSocket = new RealWebSocket();
        realWebSocket.listener = emojiProcessor;
        realWebSocket.random = random;
        realWebSocket.pingIntervalMillis = 0L;
        realWebSocket.extensions = null;
        realWebSocket.minimumDeflateSize = (int) j3;
        realWebSocket.taskQueue = taskRunner.newQueue();
        realWebSocket.pongQueue = new ArrayDeque();
        realWebSocket.messageAndCloseQueue = new ArrayDeque();
        realWebSocket.receivedCloseCode = -1;
        String str8 = requestBuild.method;
        if (!"GET".equals(str8)) {
            Util$$ExternalSyntheticLambda2.m$1((Object) ObjectListKt$$ExternalSyntheticOutline0.m("Request must be GET: ", str8));
            return;
        }
        ByteString byteString = ByteString.EMPTY;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        String strBase64 = ByteString.Companion.of(-1234567890, bArr).base64();
        realWebSocket.key = strBase64;
        VarHandle.storeStoreFence();
        if (requestBuild.headers.get("Sec-WebSocket-Extensions") != null) {
            realWebSocket.failWebSocket(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
        } else {
            OkHttpClient.Builder builderNewBuilder = okHttpClient.newBuilder();
            Util$$ExternalSyntheticLambda2 util$$ExternalSyntheticLambda2 = new Util$$ExternalSyntheticLambda2();
            VarHandle.storeStoreFence();
            builderNewBuilder.eventListenerFactory = util$$ExternalSyntheticLambda2;
            builderNewBuilder.protocols(RealWebSocket.ONLY_HTTP1);
            OkHttpClient okHttpClientBuild = builderNewBuilder.build();
            Request.Builder builderNewBuilder2 = requestBuild.newBuilder();
            builderNewBuilder2.header("Upgrade", "websocket");
            builderNewBuilder2.header("Connection", "Upgrade");
            builderNewBuilder2.header("Sec-WebSocket-Key", strBase64);
            builderNewBuilder2.header("Sec-WebSocket-Version", "13");
            builderNewBuilder2.header("Sec-WebSocket-Extensions", "permessage-deflate");
            Request requestBuild2 = builderNewBuilder2.build();
            RealCall realCall = new RealCall(okHttpClientBuild, requestBuild2, true);
            realWebSocket.call = realCall;
            ErrorState errorState = new ErrorState();
            errorState.active$delegate = realWebSocket;
            errorState.revision$delegate = requestBuild2;
            VarHandle.storeStoreFence();
            if (!realCall.executed.compareAndSet(false, true)) {
                Util$$ExternalSyntheticLambda2.m$1("Already Executed");
                return;
            }
            realCall.callStart();
            Dispatcher dispatcher = okHttpClientBuild.dispatcher;
            RealCall.AsyncCall asyncCall = new RealCall.AsyncCall();
            asyncCall.this$0 = realCall;
            asyncCall.responseCallback = errorState;
            asyncCall.callsPerHost = new AtomicInteger(0);
            VarHandle.storeStoreFence();
            dispatcher.getClass();
            synchronized (dispatcher) {
                ((ArrayDeque) dispatcher.readyAsyncCalls).add(asyncCall);
            }
            dispatcher.promoteAndExecute();
        }
        RemoteLabService$createAndroidEnvironment$1$openWebSocket$handle$1 remoteLabService$createAndroidEnvironment$1$openWebSocket$handle$1 = new RemoteLabService$createAndroidEnvironment$1$openWebSocket$handle$1();
        remoteLabService$createAndroidEnvironment$1$openWebSocket$handle$1.$rawWs = realWebSocket;
        VarHandle.storeStoreFence();
        ref$ObjectRef.element = remoteLabService$createAndroidEnvironment$1$openWebSocket$handle$1;
        this.wsHandle = remoteLabService$createAndroidEnvironment$1$openWebSocket$handle$1;
    }

    public final void claimAndAttach(long j, RemoteLabService$createAndroidEnvironment$1 remoteLabService$createAndroidEnvironment$1, String str, String str2, boolean z, PartialGapBuffer partialGapBuffer) {
        RemoteLabController remoteLabController = this;
        if (isStale(j)) {
            partialGapBuffer.closeQuietly();
            return;
        }
        try {
            StateFlowImpl stateFlowImpl = remoteLabController._state;
            while (true) {
                Object value = stateFlowImpl.getValue();
                if (stateFlowImpl.compareAndSet(value, RemoteLabState.copy$default((RemoteLabState) value, null, null, null, null, 0L, 0, 0L, 0L, false, null, false, false, remoteLabService$createAndroidEnvironment$1.strings.statusVerifyingCode, null, null, 28671))) {
                    break;
                } else {
                    remoteLabController = this;
                }
            }
            ClaimedLabSession claimedLabSessionClaimSession = remoteLabService$createAndroidEnvironment$1.claimSession(str, remoteLabService$createAndroidEnvironment$1.clientProof());
            if (isStale(j)) {
                partialGapBuffer.closeQuietly();
                return;
            }
            long j2 = claimedLabSessionClaimSession.ttlSeconds;
            if (j2 < 60) {
                j2 = 60;
            }
            long jCurrentTimeMillis = (j2 * 1000) + System.currentTimeMillis();
            String str3 = claimedLabSessionClaimSession.sessionId;
            String str4 = claimedLabSessionClaimSession.phoneToken;
            String str5 = claimedLabSessionClaimSession.wsPath;
            ExecutorService executorService = RemoteLabAdbHelper.nsdExecutor;
            RemoteLabLease remoteLabLease = new RemoteLabLease(str3, str2, str4, str5, jCurrentTimeMillis, z, RemoteLabAdbHelper.currentBootCount(remoteLabService$createAndroidEnvironment$1.this$0));
            remoteLabController.activeLease = remoteLabLease;
            remoteLabService$createAndroidEnvironment$1.saveLease(remoteLabLease);
            remoteLabController.attachWebSocket(j, remoteLabService$createAndroidEnvironment$1, remoteLabLease, partialGapBuffer, false, null);
        } catch (Exception e) {
            if (isStale(j)) {
                return;
            }
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            fail(j, remoteLabService$createAndroidEnvironment$1, message, true, e instanceof RemoteLabPairingRequiredException);
        }
    }

    public final void clearError() {
        Object value;
        RemoteLabState remoteLabState;
        StateFlowImpl stateFlowImpl = this._state;
        do {
            value = stateFlowImpl.getValue();
            remoteLabState = (RemoteLabState) value;
            if (remoteLabState.phase == RemoteLabPhase.Error) {
                remoteLabState = new RemoteLabState(null, null, false, null, null, remoteLabState.logs, 16383);
            }
        } while (!stateFlowImpl.compareAndSet(value, remoteLabState));
    }

    public final void fail(long j, RemoteLabService$createAndroidEnvironment$1 remoteLabService$createAndroidEnvironment$1, String str, boolean z, boolean z2) {
        Object value;
        if (isStale(j)) {
            return;
        }
        remoteLabService$createAndroidEnvironment$1.onWifiReconnectWatch(false, new Cta$$ExternalSyntheticLambda0((byte) 1));
        if (z) {
            this.activeLease = null;
            Regex regex = RemoteLabLeaseStore.HEX_64_REGEX;
            RemoteLabLeaseStore.clear(remoteLabService$createAndroidEnvironment$1.this$0);
        }
        teardownHandlesOnly(remoteLabService$createAndroidEnvironment$1, 1000, "FAILED");
        StateFlowImpl stateFlowImpl = this._state;
        do {
            value = stateFlowImpl.getValue();
        } while (!stateFlowImpl.compareAndSet(value, RemoteLabState.copy$default((RemoteLabState) value, RemoteLabPhase.Error, null, null, null, 0L, 0, 0L, 0L, false, null, false, z2, "", str, null, 17374)));
        remoteLabService$createAndroidEnvironment$1.onServiceShouldStop(j);
    }

    public final void finishIdle(long j, RemoteLabService$createAndroidEnvironment$1 remoteLabService$createAndroidEnvironment$1, String str, int i, String str2) {
        if (isStale(j)) {
            return;
        }
        remoteLabService$createAndroidEnvironment$1.onWifiReconnectWatch(false, new MainViewModel$$ExternalSyntheticLambda3((byte) 29));
        this.activeLease = null;
        Regex regex = RemoteLabLeaseStore.HEX_64_REGEX;
        RemoteLabLeaseStore.clear(remoteLabService$createAndroidEnvironment$1.this$0);
        teardownHandlesOnly(remoteLabService$createAndroidEnvironment$1, i, str2);
        StateFlowImpl stateFlowImpl = this._state;
        while (true) {
            Object value = stateFlowImpl.getValue();
            String str3 = str;
            if (stateFlowImpl.compareAndSet(value, new RemoteLabState(RemoteLabPhase.Idle, null, false, null, str3, ((RemoteLabState) value).logs, 12286))) {
                remoteLabService$createAndroidEnvironment$1.onServiceShouldStop(j);
                return;
            }
            str = str3;
        }
    }

    public final boolean isStale(long j) {
        return this.generation.get() != j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final PartialGapBuffer openAdbForGeneration(long j, RemoteLabService$createAndroidEnvironment$1 remoteLabService$createAndroidEnvironment$1, String str, Integer num, long j2) throws Exception {
        Integer num2;
        int i = 0;
        RemoteLabController$$ExternalSyntheticLambda7 remoteLabController$$ExternalSyntheticLambda7 = new RemoteLabController$$ExternalSyntheticLambda7(0 == true ? 1 : 0);
        remoteLabController$$ExternalSyntheticLambda7.f$0 = this;
        remoteLabController$$ExternalSyntheticLambda7.f$1 = j;
        remoteLabController$$ExternalSyntheticLambda7.f$2 = remoteLabService$createAndroidEnvironment$1;
        VarHandle.storeStoreFence();
        RemoteLabController$$ExternalSyntheticLambda7 remoteLabController$$ExternalSyntheticLambda8 = new RemoteLabController$$ExternalSyntheticLambda7((byte) 1);
        remoteLabController$$ExternalSyntheticLambda8.f$0 = this;
        remoteLabController$$ExternalSyntheticLambda8.f$1 = j;
        remoteLabController$$ExternalSyntheticLambda8.f$2 = remoteLabService$createAndroidEnvironment$1;
        VarHandle.storeStoreFence();
        MultiParagraph$$ExternalSyntheticLambda0 multiParagraph$$ExternalSyntheticLambda0 = new MultiParagraph$$ExternalSyntheticLambda0((byte) 4);
        multiParagraph$$ExternalSyntheticLambda0.f$1 = this;
        multiParagraph$$ExternalSyntheticLambda0.f$0 = j;
        multiParagraph$$ExternalSyntheticLambda0.f$2 = remoteLabService$createAndroidEnvironment$1;
        multiParagraph$$ExternalSyntheticLambda0.f$3 = str;
        VarHandle.storeStoreFence();
        str.getClass();
        ExecutorService executorService = RemoteLabAdbHelper.nsdExecutor;
        RemoteLabService remoteLabService = remoteLabService$createAndroidEnvironment$1.this$0;
        if (!RemoteLabAdbHelper.hasLocalNetworkPermission(remoteLabService)) {
            String string = remoteLabService.getString(R.string.remote_lab_err_local_network_missing);
            string.getClass();
            Util$$ExternalSyntheticLambda2.m((Object) string);
            return null;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() + (j2 >= 0 ? j2 : 0L);
        Exception exc = null;
        while (!isStale(j)) {
            int i2 = i + 1;
            RemoteLabAdbHelper.ensureWirelessAdbEnabled(remoteLabService);
            long j3 = jElapsedRealtime;
            Integer num3 = num == null ? RemoteLabAdbHelper.discoverPorts(remoteLabService, 4500L).connectPort : num;
            if (num3 != null) {
                if (isStale(j)) {
                    num2 = num3;
                } else {
                    StateFlowImpl stateFlowImpl = this._state;
                    while (true) {
                        Object value = stateFlowImpl.getValue();
                        Integer num4 = num3;
                        num2 = num4;
                        if (stateFlowImpl.compareAndSet(value, RemoteLabState.copy$default((RemoteLabState) value, null, null, null, num4, 0L, 0, 0L, 0L, false, null, false, false, (String) remoteLabService$createAndroidEnvironment$1.strings.statusConnectingLocalAdb.invoke(num3), null, null, 28663))) {
                            break;
                        }
                        num3 = num2;
                    }
                }
                String string2 = remoteLabService.getString(R.string.remote_lab_log_adb_found, num2);
                string2.getClass();
                remoteLabController$$ExternalSyntheticLambda7.invoke(string2);
                try {
                    RemoteLabAdbSession remoteLabAdbSessionConnect = RemoteLabUiKt.connect(remoteLabService$createAndroidEnvironment$1.this$0, num2.intValue(), remoteLabController$$ExternalSyntheticLambda8, remoteLabController$$ExternalSyntheticLambda7, multiParagraph$$ExternalSyntheticLambda0);
                    PartialGapBuffer partialGapBuffer = new PartialGapBuffer((byte) 2);
                    partialGapBuffer.text = remoteLabAdbSessionConnect;
                    partialGapBuffer.buffer = remoteLabService;
                    partialGapBuffer.bufStart = num2.intValue();
                    partialGapBuffer.bufEnd = remoteLabAdbSessionConnect.maxData;
                    VarHandle.storeStoreFence();
                    if (isStale(j)) {
                        partialGapBuffer.closeQuietly();
                        return null;
                    }
                    this.adbHandle = partialGapBuffer;
                    return partialGapBuffer;
                } catch (Exception e) {
                    exc = e;
                    if (exc instanceof RemoteLabPairingRequiredException) {
                        throw exc;
                    }
                    String message = exc.getMessage();
                    if (message == null) {
                        message = exc.getClass().getSimpleName();
                    }
                    String string3 = remoteLabService.getString(R.string.remote_lab_log_adb_error, num2, message);
                    string3.getClass();
                    remoteLabController$$ExternalSyntheticLambda7.invoke(string3);
                }
            }
            if (SystemClock.elapsedRealtime() >= j3) {
                break;
            }
            String string4 = remoteLabService.getString(R.string.remote_lab_log_port_retry, Integer.valueOf(i2));
            string4.getClass();
            remoteLabController$$ExternalSyntheticLambda7.invoke(string4);
            try {
                Thread.sleep(2000L);
                jElapsedRealtime = j3;
                i = i2;
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        if (exc != null) {
            throw exc;
        }
        throw new IllegalStateException(remoteLabService.getString(R.string.remote_lab_err_port_not_found));
    }

    public final void runResumeAttempt(long j, RemoteLabService$createAndroidEnvironment$1 remoteLabService$createAndroidEnvironment$1, RemoteLabLease remoteLabLease, boolean z) {
        PostbootReadiness postbootReadiness;
        RemoteLabController remoteLabController = this;
        RemoteLabService$createAndroidEnvironment$1 remoteLabService$createAndroidEnvironment$2 = remoteLabService$createAndroidEnvironment$1;
        RemoteLabLease remoteLabLease2 = remoteLabLease;
        if (isStale(j)) {
            return;
        }
        if (remoteLabLease2.expiresAtMs - System.currentTimeMillis() <= 5000) {
            remoteLabController.appendLog(remoteLabService$createAndroidEnvironment$2, remoteLabService$createAndroidEnvironment$2.strings.logExpiredCleanup);
            remoteLabController.finishIdle(j, remoteLabService$createAndroidEnvironment$2, remoteLabService$createAndroidEnvironment$2.strings.statusExpired, 1000, "CLIENT_STOP");
            return;
        }
        remoteLabController.teardownHandlesOnly(remoteLabService$createAndroidEnvironment$2, 1001, "RECONNECTING");
        remoteLabController.activeLease = remoteLabLease2;
        boolean z2 = remoteLabLease2.autoResumeAfterReboot;
        ExecutorService executorService = RemoteLabAdbHelper.nsdExecutor;
        RemoteLabService remoteLabService = remoteLabService$createAndroidEnvironment$2.this$0;
        if (!z2) {
            postbootReadiness = PostbootReadiness.Disabled;
        } else if (RemoteLabAdbHelper.hasWriteSecureSettings(remoteLabService)) {
            postbootReadiness = RemoteLabAdbHelper.isDeviceSecure(remoteLabService) ? PostbootReadiness.ArmedNeedsUnlock : PostbootReadiness.ArmedHandsFree;
        } else {
            postbootReadiness = PostbootReadiness.NeedsPermissionMonitoringOff;
        }
        PostbootReadiness postbootReadiness2 = postbootReadiness;
        StateFlowImpl stateFlowImpl = remoteLabController._state;
        while (true) {
            Object value = stateFlowImpl.getValue();
            RemoteLabState remoteLabStateCopy$default = (RemoteLabState) value;
            if (!isStale(j)) {
                RemoteLabPhase remoteLabPhase = RemoteLabPhase.Connecting;
                String str = remoteLabLease2.code;
                String str2 = remoteLabLease2.sessionId;
                long j2 = remoteLabLease2.expiresAtMs;
                boolean z3 = remoteLabLease2.autoResumeAfterReboot;
                RemoteLabStrings remoteLabStrings = remoteLabService$createAndroidEnvironment$2.strings;
                remoteLabStateCopy$default = RemoteLabState.copy$default(remoteLabStateCopy$default, remoteLabPhase, str, str2, null, j2, 0, 0L, 0L, z3, postbootReadiness2, true, false, z ? remoteLabStrings.statusResumingWifiAdb : remoteLabStrings.statusReconnectingServer, "", null, 18664);
            }
            if (stateFlowImpl.compareAndSet(value, remoteLabStateCopy$default)) {
                break;
            }
            remoteLabController = this;
            remoteLabService$createAndroidEnvironment$2 = remoteLabService$createAndroidEnvironment$1;
            remoteLabLease2 = remoteLabLease;
        }
        RemoteLabStrings remoteLabStrings2 = remoteLabService$createAndroidEnvironment$2.strings;
        remoteLabController.appendLog(remoteLabService$createAndroidEnvironment$2, (String) (z ? remoteLabStrings2.logResumingBoot : remoteLabStrings2.logReconnecting).invoke(remoteLabLease2.code));
        try {
            PartialGapBuffer partialGapBufferOpenAdbForGeneration = remoteLabController.openAdbForGeneration(j, remoteLabService$createAndroidEnvironment$2, remoteLabLease2.code, null, z ? 35000L : 12000L);
            if (partialGapBufferOpenAdbForGeneration == null) {
                return;
            }
            remoteLabController.appendLog(remoteLabService$createAndroidEnvironment$2, (String) remoteLabService$createAndroidEnvironment$2.strings.logAdbReconnected.invoke(Integer.valueOf(partialGapBufferOpenAdbForGeneration.bufStart), Integer.valueOf(partialGapBufferOpenAdbForGeneration.bufEnd)));
            Regex regex = RemoteLabProtocol.DEEP_LINK_CODE_REGEX;
            remoteLabController.attachWebSocket(j, remoteLabService$createAndroidEnvironment$2, remoteLabLease2, partialGapBufferOpenAdbForGeneration, true, RemoteLabProtocol.normalizeCode(remoteLabLease2.code));
        } catch (Exception e) {
            if (isStale(j)) {
                return;
            }
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            String str3 = message;
            remoteLabController.appendLog(remoteLabService$createAndroidEnvironment$2, (String) remoteLabService$createAndroidEnvironment$2.strings.logAdbResumeFailed.invoke(str3));
            if (e instanceof RemoteLabPairingRequiredException) {
                remoteLabController.fail(j, remoteLabService$createAndroidEnvironment$2, str3, true, true);
            } else {
                remoteLabController.scheduleReconnect(j, remoteLabService$createAndroidEnvironment$2, remoteLabLease, str3);
            }
        }
    }

    public final void scheduleReconnect(long j, RemoteLabService$createAndroidEnvironment$1 remoteLabService$createAndroidEnvironment$1, RemoteLabLease remoteLabLease, String str) {
        long j2;
        Object value;
        if (isStale(j)) {
            return;
        }
        if (System.currentTimeMillis() >= remoteLabLease.expiresAtMs - 5000) {
            finishIdle(j, remoteLabService$createAndroidEnvironment$1, remoteLabService$createAndroidEnvironment$1.strings.statusExpired, 1000, "CLIENT_STOP");
            return;
        }
        teardownHandlesOnly(remoteLabService$createAndroidEnvironment$1, 1001, "RECONNECTING");
        int andIncrement = this.reconnectAttempt.getAndIncrement();
        Regex regex = RemoteLabProtocol.DEEP_LINK_CODE_REGEX;
        if (andIncrement <= 0) {
            j2 = 3000;
        } else if (andIncrement == 1) {
            j2 = 6000;
        } else {
            j2 = andIncrement == 2 ? 12000L : 20000L;
        }
        StateFlowImpl stateFlowImpl = this._state;
        do {
            value = stateFlowImpl.getValue();
        } while (!stateFlowImpl.compareAndSet(value, RemoteLabState.copy$default((RemoteLabState) value, RemoteLabPhase.Connecting, null, null, null, 0L, 0, 0L, 0L, false, null, true, false, (String) remoteLabService$createAndroidEnvironment$1.strings.statusReconnectingIn.invoke(Long.valueOf(j2 / 1000), str), null, null, 27614)));
        remoteLabService$createAndroidEnvironment$1.onNotificationUpdate(remoteLabService$createAndroidEnvironment$1.strings.notifReconnectingNetwork, remoteLabLease.code);
        try {
            RemoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3 remoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3 = this.reconnectTask;
            if (remoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3 != null) {
                remoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3.cancel();
            }
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        RemoteLabController$$ExternalSyntheticLambda2 remoteLabController$$ExternalSyntheticLambda2 = new RemoteLabController$$ExternalSyntheticLambda2((byte) 2);
        remoteLabController$$ExternalSyntheticLambda2.f$0 = this;
        remoteLabController$$ExternalSyntheticLambda2.f$1 = j;
        remoteLabController$$ExternalSyntheticLambda2.f$2 = remoteLabService$createAndroidEnvironment$1;
        remoteLabController$$ExternalSyntheticLambda2.f$3 = remoteLabLease;
        VarHandle.storeStoreFence();
        this.reconnectTask = remoteLabService$createAndroidEnvironment$1.scheduleOnce(j2, remoteLabController$$ExternalSyntheticLambda2);
    }

    public final void syncMetricsToState(RemoteLabService$createAndroidEnvironment$1 remoteLabService$createAndroidEnvironment$1, boolean z) {
        Object value;
        remoteLabService$createAndroidEnvironment$1.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        AtomicLong atomicLong = this.lastUiMetricsSyncMs;
        long j = atomicLong.get();
        if (z || jElapsedRealtime - j >= 250) {
            if (z || atomicLong.compareAndSet(j, jElapsedRealtime)) {
                if (z) {
                    atomicLong.set(jElapsedRealtime);
                }
                long j2 = this.txBytes.get();
                long j3 = this.rxBytes.get();
                StateFlowImpl stateFlowImpl = this._state;
                do {
                    value = stateFlowImpl.getValue();
                } while (!stateFlowImpl.compareAndSet(value, RemoteLabState.copy$default((RemoteLabState) value, null, null, null, null, 0L, 0, j2, j3, false, null, false, false, null, null, null, 32575)));
            }
        }
    }

    public final void teardownHandlesOnly(RemoteLabService$createAndroidEnvironment$1 remoteLabService$createAndroidEnvironment$1, int i, String str) {
        try {
            RemoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3 remoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3 = this.heartbeatTask;
            if (remoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3 != null) {
                remoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3.cancel();
            }
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        this.heartbeatTask = null;
        try {
            RemoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3 remoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda4 = this.ttlTask;
            if (remoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda4 != null) {
                remoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda4.cancel();
            }
        } catch (Throwable th2) {
            ResultKt.createFailure(th2);
        }
        this.ttlTask = null;
        try {
            RemoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3 remoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda5 = this.reconnectTask;
            if (remoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda5 != null) {
                remoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda5.cancel();
            }
        } catch (Throwable th3) {
            ResultKt.createFailure(th3);
        }
        this.reconnectTask = null;
        RemoteLabService$createAndroidEnvironment$1$openWebSocket$handle$1 remoteLabService$createAndroidEnvironment$1$openWebSocket$handle$1 = this.wsHandle;
        this.wsHandle = null;
        if (remoteLabService$createAndroidEnvironment$1$openWebSocket$handle$1 != null) {
            try {
                try {
                    remoteLabService$createAndroidEnvironment$1$openWebSocket$handle$1.$rawWs.close(i, str);
                } catch (Throwable th4) {
                    ResultKt.createFailure(th4);
                }
            } catch (Throwable th5) {
                ResultKt.createFailure(th5);
            }
        }
        PartialGapBuffer partialGapBuffer = this.adbHandle;
        this.adbHandle = null;
        if (partialGapBuffer != null) {
            try {
                partialGapBuffer.closeQuietly();
            } catch (Throwable th6) {
                ResultKt.createFailure(th6);
            }
        }
        RemoteLabService remoteLabService = remoteLabService$createAndroidEnvironment$1.this$0;
        MediaType mediaType = RemoteLabService.JSON_MEDIA;
        remoteLabService.releaseLocks();
    }
}
