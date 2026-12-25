package com.xuannguyen.cmtoppo.lab;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.app.Service;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.BuildConfig;
import com.xuannguyen.cmtoppo.MainActivity;
import com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda3;
import com.xuannguyen.cmtoppo.core.RomProfile$$ExternalSyntheticLambda0;
import com.xuannguyen.cmtoppo.ui.Cta$$ExternalSyntheticLambda0;
import java.io.Closeable;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.MediaType;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteLabService extends Service {
    public static final MediaType JSON_MEDIA;
    public static final StateFlowImpl _pairFeedback;
    public static final StateFlowImpl _pairFeedbackOk;
    public static final StateFlowImpl _pairSuccessCount;
    public static final StateFlowImpl _pairWatchActive;
    public static final StateFlowImpl _startError;
    public static final RemoteLabController controller;
    public static final ReadonlyStateFlow pairFeedback;
    public static final ReadonlyStateFlow pairFeedbackOk;
    public static final ReadonlyStateFlow pairSuccessCount;
    public static final ReadonlyStateFlow pairWatchActive;
    public static final ReadonlyStateFlow startError;
    public final SynchronizedLazyImpl env$delegate;
    public volatile Integer lastDetectedPairPort;
    public volatile int lastSessionStartId;
    public volatile ScheduledFuture pairTimeoutTask;
    public volatile Closeable pairWatcher;
    public final ScheduledExecutorService scheduler;
    public PowerManager.WakeLock wakeLock;
    public volatile RemoteLabService$registerWifiReconnectCallback$cb$1 wifiCallback;
    public WifiManager.WifiLock wifiLock;
    public final SynchronizedLazyImpl wsHttpClient$delegate;
    public final Handler mainHandler = new Handler(Looper.getMainLooper());
    public final ExecutorService worker = Executors.newSingleThreadExecutor();

    static {
        Pattern pattern = MediaType.TYPE_SUBTYPE;
        JSON_MEDIA = TuplesKt.get("application/json; charset=utf-8");
        RemoteLabController remoteLabController = new RemoteLabController();
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(new RemoteLabState(null, null, false, null, null, null, 32767));
        remoteLabController._state = stateFlowImplMutableStateFlow;
        remoteLabController.state = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        remoteLabController.generation = new AtomicLong(0L);
        remoteLabController.txBytes = new AtomicLong(0L);
        remoteLabController.rxBytes = new AtomicLong(0L);
        remoteLabController.lastUiMetricsSyncMs = new AtomicLong(0L);
        remoteLabController.reconnectAttempt = new AtomicInteger(0);
        VarHandle.storeStoreFence();
        controller = remoteLabController;
        Boolean bool = Boolean.FALSE;
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        _pairWatchActive = stateFlowImplMutableStateFlow2;
        pairWatchActive = new ReadonlyStateFlow(stateFlowImplMutableStateFlow2);
        StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(0);
        _pairSuccessCount = stateFlowImplMutableStateFlow3;
        pairSuccessCount = new ReadonlyStateFlow(stateFlowImplMutableStateFlow3);
        StateFlowImpl stateFlowImplMutableStateFlow4 = StateFlowKt.MutableStateFlow("");
        _pairFeedback = stateFlowImplMutableStateFlow4;
        pairFeedback = new ReadonlyStateFlow(stateFlowImplMutableStateFlow4);
        StateFlowImpl stateFlowImplMutableStateFlow5 = StateFlowKt.MutableStateFlow(bool);
        _pairFeedbackOk = stateFlowImplMutableStateFlow5;
        pairFeedbackOk = new ReadonlyStateFlow(stateFlowImplMutableStateFlow5);
        StateFlowImpl stateFlowImplMutableStateFlow6 = StateFlowKt.MutableStateFlow("");
        _startError = stateFlowImplMutableStateFlow6;
        startError = new ReadonlyStateFlow(stateFlowImplMutableStateFlow6);
    }

    public RemoteLabService() {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.getClass();
        this.scheduler = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        this.lastSessionStartId = -1;
        this.wsHttpClient$delegate = new SynchronizedLazyImpl(new Cta$$ExternalSyntheticLambda0((byte) 5));
        RomProfile$$ExternalSyntheticLambda0 romProfile$$ExternalSyntheticLambda0 = new RomProfile$$ExternalSyntheticLambda0((byte) 1);
        romProfile$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.env$delegate = new SynchronizedLazyImpl(romProfile$$ExternalSyntheticLambda0);
    }

    public final Notification buildNotification(String str, String str2) {
        PendingIntent activity = PendingIntent.getActivity(this, 439, new Intent(this, (Class<?>) MainActivity.class).addFlags(603979776), 201326592);
        PendingIntent service = PendingIntent.getService(this, 440, new Intent(this, (Class<?>) RemoteLabService.class).setAction("com.xuannguyen.cmtoppo.lab.STOP"), 201326592);
        String string = !StringsKt.isBlank(str2) ? getString(R.string.remote_lab_notif_title_with_code, str2) : getString(R.string.remote_lab_notif_channel_name);
        string.getClass();
        Notification notificationBuild = new Notification.Builder(this, "remote-lab-ue").setSmallIcon(android.R.drawable.stat_notify_sync).setContentTitle(string).setContentText(str).setOngoing(true).setContentIntent(activity).addAction(new Notification.Action.Builder((Icon) null, getString(R.string.remote_lab_notif_stop_now), service).build()).build();
        notificationBuild.getClass();
        return notificationBuild;
    }

    public final Notification buildPairNotification(Integer num, String str, boolean z) {
        PendingIntent activity = PendingIntent.getActivity(this, 439, new Intent(this, (Class<?>) MainActivity.class).addFlags(603979776), 201326592);
        PendingIntent service = PendingIntent.getService(this, 441, new Intent(this, (Class<?>) RemoteLabService.class).setAction("com.xuannguyen.cmtoppo.lab.PAIR_CANCEL"), 201326592);
        Notification.Builder contentIntent = new Notification.Builder(this, (!z || num == null) ? "remote-lab-ue" : "remote-lab-pair-ue").setSmallIcon(android.R.drawable.stat_notify_sync).setContentTitle(num != null ? getString(R.string.remote_lab_pair_notif_ready_title) : getString(R.string.remote_lab_pair_notif_waiting_title)).setContentText(str).setStyle(new Notification.BigTextStyle().bigText(str)).setOngoing(true).setOnlyAlertOnce(!z).setContentIntent(activity);
        contentIntent.getClass();
        if (num != null) {
            String string = getString(R.string.remote_lab_pair_notif_enter_code);
            string.getClass();
            RemoteInput remoteInputBuild = new RemoteInput.Builder("pair_code").setLabel(string).setAllowFreeFormInput(true).build();
            remoteInputBuild.getClass();
            Notification.Action actionBuild = new Notification.Action.Builder((Icon) null, string, PendingIntent.getService(this, 442, new Intent(this, (Class<?>) RemoteLabService.class).setAction("com.xuannguyen.cmtoppo.lab.PAIR_SUBMIT").putExtra("pair_port", num.intValue()), 167772160)).addRemoteInput(remoteInputBuild).build();
            actionBuild.getClass();
            contentIntent.addAction(actionBuild);
        }
        contentIntent.addAction(new Notification.Action.Builder((Icon) null, getString(R.string.remote_lab_cancel), service).build());
        Notification notificationBuild = contentIntent.build();
        notificationBuild.getClass();
        return notificationBuild;
    }

    public final void cancelFallbackNotification() {
        try {
            NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.cancel(441);
            }
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }

    public final void ensureChannel() {
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        NotificationChannel notificationChannel = new NotificationChannel("remote-lab-ue", getString(R.string.remote_lab_notif_channel_name), 3);
        notificationChannel.setDescription(getString(R.string.remote_lab_notif_channel_desc));
        notificationManager.createNotificationChannel(notificationChannel);
    }

    public final void ensurePairChannel() {
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        NotificationChannel notificationChannel = new NotificationChannel("remote-lab-pair-ue", getString(R.string.remote_lab_pair_channel_name), 4);
        notificationChannel.setDescription(getString(R.string.remote_lab_pair_channel_desc));
        notificationManager.createNotificationChannel(notificationChannel);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        Object value;
        stopPairWatchInternal();
        RemoteLabService$createAndroidEnvironment$1 remoteLabService$createAndroidEnvironment$1 = (RemoteLabService$createAndroidEnvironment$1) this.env$delegate.getValue();
        RemoteLabController remoteLabController = controller;
        StateFlowImpl stateFlowImpl = remoteLabController._state;
        if (((RemoteLabState) stateFlowImpl.getValue()).getActive()) {
            remoteLabController.generation.incrementAndGet();
            if (remoteLabService$createAndroidEnvironment$1 != null) {
                remoteLabService$createAndroidEnvironment$1.onWifiReconnectWatch(false, new MainViewModel$$ExternalSyntheticLambda3((byte) 28));
                remoteLabController.teardownHandlesOnly(remoteLabService$createAndroidEnvironment$1, 1001, "GOING_AWAY");
            }
            do {
                value = stateFlowImpl.getValue();
            } while (!stateFlowImpl.compareAndSet(value, new RemoteLabState(RemoteLabPhase.Idle, null, false, null, "", ((RemoteLabState) value).logs, 12286)));
        }
        unregisterWifiReconnectCallback();
        releaseLocks();
        try {
            this.worker.shutdownNow();
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        try {
            this.scheduler.shutdownNow();
        } catch (Throwable th2) {
            ResultKt.createFailure(th2);
        }
        try {
            if (this.wsHttpClient$delegate.isInitialized()) {
                OkHttpClient client = (OkHttpClient) this.wsHttpClient$delegate.getValue();
                client.dispatcher.executorService().shutdown();
                client.connectionPool.evictAll();
            }
        } catch (Throwable th3) {
            ResultKt.createFailure(th3);
        }
        super.onDestroy();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        Object value;
        PostbootReadiness postbootReadiness;
        Object value2;
        String str;
        CharSequence charSequence;
        PostbootReadiness postbootReadiness2;
        Object objCreateFailure = Unit.INSTANCE;
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            byte b = 0;
            switch (action.hashCode()) {
                case -2048310120:
                    if (action.equals("com.xuannguyen.cmtoppo.lab.STOP")) {
                        this.lastSessionStartId = i2;
                        stopPairWatchInternal();
                        cancelFallbackNotification();
                        RemoteLabController remoteLabController = controller;
                        RemoteLabService$createAndroidEnvironment$1 remoteLabService$createAndroidEnvironment$1 = (RemoteLabService$createAndroidEnvironment$1) this.env$delegate.getValue();
                        String string = getString(R.string.remote_lab_status_disconnected);
                        string.getClass();
                        remoteLabController.getClass();
                        remoteLabService$createAndroidEnvironment$1.getClass();
                        long jIncrementAndGet = remoteLabController.generation.incrementAndGet();
                        remoteLabController.activeLease = null;
                        Regex regex = RemoteLabLeaseStore.HEX_64_REGEX;
                        RemoteLabLeaseStore.clear(remoteLabService$createAndroidEnvironment$1.this$0);
                        remoteLabService$createAndroidEnvironment$1.onWifiReconnectWatch(false, new Cta$$ExternalSyntheticLambda0((byte) 4));
                        remoteLabController.teardownHandlesOnly(remoteLabService$createAndroidEnvironment$1, 4004, "USER_STOP");
                        StateFlowImpl stateFlowImpl = remoteLabController._state;
                        do {
                            value = stateFlowImpl.getValue();
                        } while (!stateFlowImpl.compareAndSet(value, new RemoteLabState(RemoteLabPhase.Idle, null, false, null, string, ((RemoteLabState) value).logs, 12286)));
                        remoteLabService$createAndroidEnvironment$1.onServiceShouldStop(jIncrementAndGet);
                    }
                    break;
                case -1373359293:
                    if (action.equals("com.xuannguyen.cmtoppo.lab.RESUME")) {
                        this.lastSessionStartId = i2;
                        Regex regex2 = RemoteLabLeaseStore.HEX_64_REGEX;
                        RemoteLabLease valid$default = RemoteLabLeaseStore.readValid$default(this);
                        if (valid$default == null) {
                            ensureChannel();
                            RemoteLabController remoteLabController2 = controller;
                            if (!((RemoteLabState) remoteLabController2.state.$$delegate_0.getValue()).getActive() && !((Boolean) _pairWatchActive.getValue()).booleanValue()) {
                                try {
                                    String string2 = getString(R.string.remote_lab_status_disconnected);
                                    string2.getClass();
                                    startForegroundSpecialUse(string2, "");
                                    stopForeground(1);
                                } catch (Throwable th) {
                                    ResultKt.createFailure(th);
                                }
                                stopSelfResult(i2);
                            } else if (((RemoteLabState) remoteLabController2.state.$$delegate_0.getValue()).getActive()) {
                                try {
                                    String string3 = ((RemoteLabState) remoteLabController2.state.$$delegate_0.getValue()).statusMessage;
                                    if (StringsKt.isBlank(string3)) {
                                        string3 = getString(R.string.remote_lab_status_connecting_session);
                                        string3.getClass();
                                    }
                                    startForegroundSpecialUse(string3, ((RemoteLabState) remoteLabController2.state.$$delegate_0.getValue()).code);
                                } catch (Throwable th2) {
                                    objCreateFailure = ResultKt.createFailure(th2);
                                }
                                Result.m690boximpl(objCreateFailure);
                            } else {
                                ensurePairChannel();
                                try {
                                    Integer num = this.lastDetectedPairPort;
                                    String string4 = getString(R.string.remote_lab_pair_notif_open_guide);
                                    string4.getClass();
                                    startForeground(439, buildPairNotification(num, string4, false), 1073741824);
                                } catch (Throwable th3) {
                                    objCreateFailure = ResultKt.createFailure(th3);
                                }
                                Result.m690boximpl(objCreateFailure);
                            }
                            break;
                        } else {
                            ensureChannel();
                            cancelFallbackNotification();
                            String string5 = getString(R.string.remote_lab_status_resuming_boot);
                            string5.getClass();
                            startForegroundSpecialUse(string5, valid$default.code);
                            RemoteLabController remoteLabController3 = controller;
                            RemoteLabService$createAndroidEnvironment$1 remoteLabService$createAndroidEnvironment$2 = (RemoteLabService$createAndroidEnvironment$1) this.env$delegate.getValue();
                            remoteLabController3.getClass();
                            remoteLabService$createAndroidEnvironment$2.getClass();
                            long jIncrementAndGet2 = remoteLabController3.generation.incrementAndGet();
                            remoteLabService$createAndroidEnvironment$2.onWifiReconnectWatch(false, new Cta$$ExternalSyntheticLambda0((byte) 2));
                            remoteLabController3.teardownHandlesOnly(remoteLabService$createAndroidEnvironment$2, 1001, "RECONNECTING");
                            remoteLabController3.reconnectAttempt.set(0);
                            if (valid$default.expiresAtMs - System.currentTimeMillis() <= 5000) {
                                remoteLabController3.appendLog(remoteLabService$createAndroidEnvironment$2, remoteLabService$createAndroidEnvironment$2.strings.logExpiredCleanup);
                                remoteLabController3.finishIdle(jIncrementAndGet2, remoteLabService$createAndroidEnvironment$2, remoteLabService$createAndroidEnvironment$2.strings.statusExpired, 1000, "CLIENT_STOP");
                            } else {
                                remoteLabController3.activeLease = valid$default;
                                boolean z = valid$default.autoResumeAfterReboot;
                                ExecutorService executorService = RemoteLabAdbHelper.nsdExecutor;
                                RemoteLabService remoteLabService = remoteLabService$createAndroidEnvironment$2.this$0;
                                if (!z) {
                                    postbootReadiness = PostbootReadiness.Disabled;
                                } else if (RemoteLabAdbHelper.hasWriteSecureSettings(remoteLabService)) {
                                    postbootReadiness = RemoteLabAdbHelper.isDeviceSecure(remoteLabService) ? PostbootReadiness.ArmedNeedsUnlock : PostbootReadiness.ArmedHandsFree;
                                } else {
                                    postbootReadiness = PostbootReadiness.NeedsPermissionMonitoringOff;
                                }
                                PostbootReadiness postbootReadiness3 = postbootReadiness;
                                StateFlowImpl stateFlowImpl2 = remoteLabController3._state;
                                do {
                                    value2 = stateFlowImpl2.getValue();
                                } while (!stateFlowImpl2.compareAndSet(value2, RemoteLabState.copy$default((RemoteLabState) value2, RemoteLabPhase.Connecting, valid$default.code, valid$default.sessionId, null, valid$default.expiresAtMs, 0, 0L, 0L, valid$default.autoResumeAfterReboot, postbootReadiness3, true, false, remoteLabService$createAndroidEnvironment$2.strings.statusResumingWifiAdb, "", null, 18664)));
                                RemoteLabController$$ExternalSyntheticLambda2 remoteLabController$$ExternalSyntheticLambda2 = new RemoteLabController$$ExternalSyntheticLambda2(b);
                                remoteLabController$$ExternalSyntheticLambda2.f$0 = remoteLabController3;
                                remoteLabController$$ExternalSyntheticLambda2.f$1 = jIncrementAndGet2;
                                remoteLabController$$ExternalSyntheticLambda2.f$2 = remoteLabService$createAndroidEnvironment$2;
                                remoteLabController$$ExternalSyntheticLambda2.f$3 = valid$default;
                                VarHandle.storeStoreFence();
                                remoteLabService$createAndroidEnvironment$2.executeWork(remoteLabController$$ExternalSyntheticLambda2);
                            }
                        }
                    }
                    break;
                case -1122483671:
                    if (action.equals("com.xuannguyen.cmtoppo.lab.PAIR_CANCEL")) {
                        stopPairWatchInternal();
                        if (!((RemoteLabState) controller.state.$$delegate_0.getValue()).getActive()) {
                            try {
                                stopForeground(1);
                            } catch (Throwable th4) {
                                ResultKt.createFailure(th4);
                            }
                            stopSelfResult(i2);
                        }
                    }
                    break;
                case -646294585:
                    if (action.equals("com.xuannguyen.cmtoppo.lab.PAIR_SUBMIT")) {
                        Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
                        String string6 = (resultsFromIntent == null || (charSequence = resultsFromIntent.getCharSequence("pair_code")) == null) ? null : charSequence.toString();
                        str = string6 != null ? string6 : "";
                        StringBuilder sb = new StringBuilder();
                        int length = str.length();
                        for (int i3 = 0; i3 < length; i3++) {
                            char cCharAt = str.charAt(i3);
                            if (Character.isDigit(cCharAt)) {
                                sb.append(cCharAt);
                            }
                        }
                        String string7 = sb.toString();
                        int intExtra = intent.getIntExtra("pair_port", -1);
                        Integer numValueOf = Integer.valueOf(intExtra);
                        if (1024 > intExtra || intExtra >= 65536) {
                            numValueOf = null;
                        }
                        if (numValueOf == null) {
                            numValueOf = this.lastDetectedPairPort;
                        }
                        if (string7.length() != 6 || numValueOf == null) {
                            String string8 = numValueOf == null ? getString(R.string.remote_lab_pair_err_no_port) : getString(R.string.remote_lab_pair_err_code_len);
                            string8.getClass();
                            StateFlowImpl stateFlowImpl3 = _pairFeedbackOk;
                            Boolean bool = Boolean.FALSE;
                            stateFlowImpl3.getClass();
                            stateFlowImpl3.updateState(null, bool);
                            StateFlowImpl stateFlowImpl4 = _pairFeedback;
                            stateFlowImpl4.getClass();
                            stateFlowImpl4.updateState(null, string8);
                            ((NotificationManager) getSystemService(NotificationManager.class)).notify(439, buildPairNotification(numValueOf, string8, true));
                        } else {
                            NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
                            String string9 = getString(R.string.remote_lab_pair_notif_working);
                            string9.getClass();
                            notificationManager.notify(439, buildPairNotification(numValueOf, string9, false));
                            ExecutorService executorService2 = this.worker;
                            RemoteLabUiKt$$ExternalSyntheticLambda47 remoteLabUiKt$$ExternalSyntheticLambda47 = new RemoteLabUiKt$$ExternalSyntheticLambda47((byte) 5);
                            remoteLabUiKt$$ExternalSyntheticLambda47.f$0 = this;
                            remoteLabUiKt$$ExternalSyntheticLambda47.f$1 = numValueOf;
                            remoteLabUiKt$$ExternalSyntheticLambda47.f$2 = string7;
                            VarHandle.storeStoreFence();
                            executorService2.execute(remoteLabUiKt$$ExternalSyntheticLambda47);
                        }
                    }
                    break;
                case 120814368:
                    if (action.equals("com.xuannguyen.cmtoppo.lab.PAIR_WATCH")) {
                        RemoteLabController remoteLabController4 = controller;
                        if (!((RemoteLabState) remoteLabController4.state.$$delegate_0.getValue()).getActive()) {
                            stopPairWatchInternal();
                            ensureChannel();
                            ensurePairChannel();
                            StateFlowImpl stateFlowImpl5 = _pairWatchActive;
                            Boolean bool2 = Boolean.TRUE;
                            stateFlowImpl5.getClass();
                            stateFlowImpl5.updateState(null, bool2);
                            StateFlowImpl stateFlowImpl6 = _pairFeedback;
                            stateFlowImpl6.getClass();
                            stateFlowImpl6.updateState(null, "");
                            StateFlowImpl stateFlowImpl7 = _pairFeedbackOk;
                            Boolean bool3 = Boolean.FALSE;
                            stateFlowImpl7.getClass();
                            stateFlowImpl7.updateState(null, bool3);
                            this.lastDetectedPairPort = null;
                            String string10 = getString(R.string.remote_lab_pair_notif_open_guide);
                            string10.getClass();
                            startForeground(439, buildPairNotification(null, string10, false), 1073741824);
                            ExecutorService executorService3 = RemoteLabAdbHelper.nsdExecutor;
                            RemoteLabService$$ExternalSyntheticLambda2 remoteLabService$$ExternalSyntheticLambda2 = new RemoteLabService$$ExternalSyntheticLambda2(b);
                            remoteLabService$$ExternalSyntheticLambda2.f$0 = this;
                            VarHandle.storeStoreFence();
                            this.pairWatcher = RemoteLabAdbHelper.watchPorts(this, remoteLabService$$ExternalSyntheticLambda2);
                            ScheduledExecutorService scheduledExecutorService = this.scheduler;
                            RemoteLabService$$ExternalSyntheticLambda3 remoteLabService$$ExternalSyntheticLambda3 = new RemoteLabService$$ExternalSyntheticLambda3(b);
                            remoteLabService$$ExternalSyntheticLambda3.f$0 = this;
                            remoteLabService$$ExternalSyntheticLambda3.f$1 = i2;
                            VarHandle.storeStoreFence();
                            this.pairTimeoutTask = scheduledExecutorService.schedule(remoteLabService$$ExternalSyntheticLambda3, 180L, TimeUnit.SECONDS);
                        } else {
                            ensureChannel();
                            try {
                                String string11 = ((RemoteLabState) remoteLabController4.state.$$delegate_0.getValue()).statusMessage;
                                if (StringsKt.isBlank(string11)) {
                                    string11 = getString(R.string.remote_lab_status_connecting_session);
                                    string11.getClass();
                                }
                                startForegroundSpecialUse(string11, ((RemoteLabState) remoteLabController4.state.$$delegate_0.getValue()).code);
                            } catch (Throwable th5) {
                                ResultKt.createFailure(th5);
                                return 2;
                            }
                        }
                    }
                    break;
                case 926882412:
                    if (action.equals("com.xuannguyen.cmtoppo.lab.START")) {
                        this.lastSessionStartId = i2;
                        stopPairWatchInternal();
                        String stringExtra = intent.getStringExtra("code");
                        str = stringExtra != null ? stringExtra : "";
                        int intExtra2 = intent.getIntExtra("connect_port", -1);
                        Integer numValueOf2 = Integer.valueOf(intExtra2);
                        if (1024 > intExtra2 || intExtra2 >= 65536) {
                            numValueOf2 = null;
                        }
                        boolean booleanExtra = intent.getBooleanExtra("auto_resume", true);
                        ensureChannel();
                        cancelFallbackNotification();
                        String string12 = getString(R.string.remote_lab_status_connecting_session);
                        string12.getClass();
                        startForegroundSpecialUse(string12, str);
                        RemoteLabController remoteLabController5 = controller;
                        RemoteLabService$createAndroidEnvironment$1 remoteLabService$createAndroidEnvironment$3 = (RemoteLabService$createAndroidEnvironment$1) this.env$delegate.getValue();
                        remoteLabController5.getClass();
                        remoteLabService$createAndroidEnvironment$3.getClass();
                        long jIncrementAndGet3 = remoteLabController5.generation.incrementAndGet();
                        remoteLabService$createAndroidEnvironment$3.onWifiReconnectWatch(false, new Cta$$ExternalSyntheticLambda0((byte) 3));
                        remoteLabController5.teardownHandlesOnly(remoteLabService$createAndroidEnvironment$3, 1000, "RESTART");
                        remoteLabController5.activeLease = null;
                        remoteLabController5.reconnectAttempt.set(0);
                        remoteLabController5.txBytes.set(0L);
                        remoteLabController5.rxBytes.set(0L);
                        Regex regex3 = RemoteLabProtocol.DEEP_LINK_CODE_REGEX;
                        String strNormalizeCode = RemoteLabProtocol.normalizeCode(str);
                        if (strNormalizeCode == null) {
                            remoteLabController5.fail(jIncrementAndGet3, remoteLabService$createAndroidEnvironment$3, remoteLabService$createAndroidEnvironment$3.strings.errCodeInvalid, true, false);
                        } else {
                            String code = RemoteLabProtocol.formatCode(strNormalizeCode);
                            StateFlowImpl stateFlowImpl8 = remoteLabController5._state;
                            while (true) {
                                Object value3 = stateFlowImpl8.getValue();
                                RemoteLabState remoteLabState = (RemoteLabState) value3;
                                RemoteLabPhase remoteLabPhase = RemoteLabPhase.Connecting;
                                ExecutorService executorService4 = RemoteLabAdbHelper.nsdExecutor;
                                RemoteLabService remoteLabService2 = remoteLabService$createAndroidEnvironment$3.this$0;
                                if (!booleanExtra) {
                                    postbootReadiness2 = PostbootReadiness.Disabled;
                                } else if (RemoteLabAdbHelper.hasWriteSecureSettings(remoteLabService2)) {
                                    postbootReadiness2 = RemoteLabAdbHelper.isDeviceSecure(remoteLabService2) ? PostbootReadiness.ArmedNeedsUnlock : PostbootReadiness.ArmedHandsFree;
                                } else {
                                    postbootReadiness2 = PostbootReadiness.NeedsPermissionMonitoringOff;
                                }
                                RemoteLabState remoteLabState2 = new RemoteLabState(remoteLabPhase, code, booleanExtra, postbootReadiness2, remoteLabService$createAndroidEnvironment$3.strings.statusFindingPort, remoteLabState.logs, 11516);
                                String str2 = code;
                                boolean z2 = booleanExtra;
                                if (stateFlowImpl8.compareAndSet(value3, remoteLabState2)) {
                                    remoteLabController5.appendLog(remoteLabService$createAndroidEnvironment$3, (String) remoteLabService$createAndroidEnvironment$3.strings.logStarting.invoke(str2));
                                    RemoteLabController$$ExternalSyntheticLambda4 remoteLabController$$ExternalSyntheticLambda4 = new RemoteLabController$$ExternalSyntheticLambda4();
                                    remoteLabController$$ExternalSyntheticLambda4.f$0 = remoteLabController5;
                                    remoteLabController$$ExternalSyntheticLambda4.f$1 = jIncrementAndGet3;
                                    remoteLabController$$ExternalSyntheticLambda4.f$2 = remoteLabService$createAndroidEnvironment$3;
                                    remoteLabController$$ExternalSyntheticLambda4.f$3 = strNormalizeCode;
                                    remoteLabController$$ExternalSyntheticLambda4.f$4 = str2;
                                    remoteLabController$$ExternalSyntheticLambda4.f$5 = numValueOf2;
                                    remoteLabController$$ExternalSyntheticLambda4.f$6 = z2;
                                    VarHandle.storeStoreFence();
                                    remoteLabService$createAndroidEnvironment$3.executeWork(remoteLabController$$ExternalSyntheticLambda4);
                                } else {
                                    booleanExtra = z2;
                                    code = str2;
                                }
                            }
                        }
                    }
                    break;
            }
            return 2;
        }
        if (((RemoteLabState) controller.state.$$delegate_0.getValue()).getActive() || ((Boolean) _pairWatchActive.getValue()).booleanValue()) {
            return 2;
        }
        stopSelfResult(i2);
        return 2;
    }

    public final void releaseLocks() {
        try {
            PowerManager.WakeLock wakeLock = this.wakeLock;
            if (wakeLock != null) {
                if (!wakeLock.isHeld()) {
                    wakeLock = null;
                }
                if (wakeLock != null) {
                    wakeLock.release();
                }
            }
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        this.wakeLock = null;
        try {
            WifiManager.WifiLock wifiLock = this.wifiLock;
            if (wifiLock != null) {
                if (!wifiLock.isHeld()) {
                    wifiLock = null;
                }
                if (wifiLock != null) {
                    wifiLock.release();
                }
            }
        } catch (Throwable th2) {
            ResultKt.createFailure(th2);
        }
        this.wifiLock = null;
    }

    public final String serviceBaseUrl() {
        String strTrimEnd = StringsKt.trimEnd(StringsKt.trim(BuildConfig.SERVICE_URL).toString(), '/');
        if (StringsKt__StringsJVMKt.startsWith(strTrimEnd, "https://", false)) {
            return strTrimEnd;
        }
        String string = getString(R.string.remote_lab_err_service_url);
        string.getClass();
        Util$$ExternalSyntheticLambda2.m((Object) string);
        return null;
    }

    public final void startForegroundSpecialUse(String str, String str2) {
        startForeground(439, buildNotification(str, str2), 1073741824);
    }

    public final void stopPairWatchInternal() {
        StateFlowImpl stateFlowImpl = _pairWatchActive;
        Boolean bool = Boolean.FALSE;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
        this.lastDetectedPairPort = null;
        try {
            ScheduledFuture scheduledFuture = this.pairTimeoutTask;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        this.pairTimeoutTask = null;
        Closeable closeable = this.pairWatcher;
        this.pairWatcher = null;
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th2) {
                ResultKt.createFailure(th2);
            }
        }
        try {
            NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.cancel(442);
            }
        } catch (Throwable th3) {
            ResultKt.createFailure(th3);
        }
    }

    public final void unregisterWifiReconnectCallback() {
        RemoteLabService$registerWifiReconnectCallback$cb$1 remoteLabService$registerWifiReconnectCallback$cb$1 = this.wifiCallback;
        if (remoteLabService$registerWifiReconnectCallback$cb$1 == null) {
            return;
        }
        this.wifiCallback = null;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(ConnectivityManager.class);
            if (connectivityManager != null) {
                connectivityManager.unregisterNetworkCallback(remoteLabService$registerWifiReconnectCallback$cb$1);
            }
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }
}
