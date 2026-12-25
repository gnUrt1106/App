package com.xuannguyen.cmtoppo.download;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.wifi.WifiManager;
import android.os.IBinder;
import android.os.PowerManager;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.UiText;
import com.xuannguyen.cmtoppo.UiTextKt;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda1;
import com.xuannguyen.cmtoppo.core.ShellDaemon$$ExternalSyntheticLambda0;
import com.xuannguyen.cmtoppo.service.CrashTelemetry$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.text.Regex;
import okhttp3.ConnectionPool;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RomDownloadService extends Service {
    public volatile RomStagingPipeline activePipeline;
    public volatile boolean destroyed;
    public long progressAt;
    public volatile DownloadState state;
    public PowerManager.WakeLock wake;
    public WifiManager.WifiLock wifiLock;
    public static final AtomicBoolean running = new AtomicBoolean(false);
    public static final AtomicBoolean dataSyncTimedOut = new AtomicBoolean(false);
    public static final ExecutorService timeoutCleanupExecutor = Executors.newSingleThreadExecutor(new JobStore$$ExternalSyntheticLambda1((byte) 3));
    public volatile String control = "";
    public final ConnectionPool transferRate = new ConnectionPool();

    public final void checkStopped() throws RomDownloadService$Companion$StoppedSignal {
        if (this.control.length() > 0 || this.destroyed) {
            throw new RomDownloadService$Companion$StoppedSignal();
        }
    }

    public final void handleForegroundTimeout$app() {
        Object objCreateFailure;
        byte b = 1;
        dataSyncTimedOut.set(true);
        this.control = "download.pause";
        running.set(false);
        releaseLocks();
        try {
            stopForeground(2);
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        stopSelf();
        RomStagingPipeline romStagingPipeline = this.activePipeline;
        DownloadState downloadState = this.state;
        try {
            objCreateFailure = getApplicationContext();
        } catch (Throwable th2) {
            objCreateFailure = ResultKt.createFailure(th2);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = this;
        }
        ExecutorService executorService = timeoutCleanupExecutor;
        ShellDaemon$$ExternalSyntheticLambda0 shellDaemon$$ExternalSyntheticLambda0 = new ShellDaemon$$ExternalSyntheticLambda0(b);
        shellDaemon$$ExternalSyntheticLambda0.f$0 = this;
        shellDaemon$$ExternalSyntheticLambda0.f$1 = downloadState;
        shellDaemon$$ExternalSyntheticLambda0.f$2 = romStagingPipeline;
        shellDaemon$$ExternalSyntheticLambda0.f$3 = (Context) objCreateFailure;
        VarHandle.storeStoreFence();
        executorService.execute(shellDaemon$$ExternalSyntheticLambda0);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        TuplesKt.ensureChannels$app(this);
        DownloadState downloadState = this.state;
        if (downloadState != null) {
            ((NotificationManager) getSystemService(NotificationManager.class)).notify(410, TuplesKt.notification$app(this, downloadState));
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        TuplesKt.ensureChannels$app(this);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.destroyed = true;
        RomStagingPipeline romStagingPipeline = this.activePipeline;
        releaseLocks();
        if (romStagingPipeline != null) {
            ExecutorService executorService = timeoutCleanupExecutor;
            RomDownloadService$$ExternalSyntheticLambda0 romDownloadService$$ExternalSyntheticLambda0 = new RomDownloadService$$ExternalSyntheticLambda0((byte) 0);
            romDownloadService$$ExternalSyntheticLambda0.f$1 = romStagingPipeline;
            VarHandle.storeStoreFence();
            executorService.execute(romDownloadService$$ExternalSyntheticLambda0);
        }
        super.onDestroy();
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0106  */
    /* JADX WARN: Code duplicated, block: B:73:0x010c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0127  */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        String action;
        Object objCreateFailure;
        DownloadState downloadState;
        Object objCreateFailure2;
        WifiManager.WifiLock wifiLockCreateWifiLock;
        DownloadState downloadState2;
        RomStagingPipeline romStagingPipeline;
        DownloadState downloadState3;
        RomDownloadJobService romDownloadJobService;
        RomDownloadJobService romDownloadJobService2;
        RomDownloadJobService romDownloadJobService3;
        DownloadState downloadState4;
        if (intent == null || (action = intent.getAction()) == null) {
            action = "download.start";
        }
        String str = action;
        byte b = 2;
        if (RomDownloadJobService.running.get()) {
            int iHashCode = str.hashCode();
            if (iHashCode != -466820448) {
                if (iHashCode != -418687728) {
                    if (iHashCode == 692346892 && str.equals("download.allow_metered") && (romDownloadJobService3 = RomDownloadJobService.activeInstance) != null && (downloadState4 = romDownloadJobService3.state) != null) {
                        romDownloadJobService3.update(DownloadState.copy$default(downloadState4, null, 0L, 0L, 0L, null, 3583));
                    }
                } else if (str.equals("download.pause") && (romDownloadJobService2 = RomDownloadJobService.activeInstance) != null) {
                    romDownloadJobService2.onUserControl("download.pause");
                }
            } else if (str.equals("download.cancel") && (romDownloadJobService = RomDownloadJobService.activeInstance) != null) {
                romDownloadJobService.onUserControl("download.cancel");
            }
            try {
                Notification notificationBuild = new Notification.Builder(this, "rom-download-ue").setSmallIcon(android.R.drawable.stat_sys_download).setContentTitle(getString(R.string.download_channel)).setContentText(getString(R.string.download_stopping)).build();
                notificationBuild.getClass();
                startForeground(410, notificationBuild, 1);
                stopForeground(2);
            } catch (Throwable th0) {
                ResultKt.createFailure(th0);
            }
            stopSelf(i2);
            return 2;
        }
        byte b2 = 1;
        if (dataSyncTimedOut.get()) {
            if (str.equals("download.cancel") || str.equals("download.pause")) {
                this.control = str;
                RomStagingPipeline romStagingPipeline2 = this.activePipeline;
                if (romStagingPipeline2 != null) {
                    ExecutorService executorService = timeoutCleanupExecutor;
                    RomDownloadService$$ExternalSyntheticLambda0 romDownloadService$$ExternalSyntheticLambda0 = new RomDownloadService$$ExternalSyntheticLambda0(b2);
                    romDownloadService$$ExternalSyntheticLambda0.f$1 = romStagingPipeline2;
                    VarHandle.storeStoreFence();
                    executorService.execute(romDownloadService$$ExternalSyntheticLambda0);
                }
            }
            try {
                Notification notificationBuild2 = new Notification.Builder(this, "rom-download-ue").setSmallIcon(android.R.drawable.stat_sys_download).setContentTitle(getString(R.string.download_channel)).setContentText(getString(R.string.download_stopping)).build();
                notificationBuild2.getClass();
                startForeground(410, notificationBuild2, 1);
                stopForeground(2);
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
            running.set(false);
            stopSelf(i2);
            return 2;
        }
        Object obj = null;
        if (running.get()) {
            if (str.equals("download.allow_metered") && (downloadState3 = this.state) != null) {
                update(DownloadState.copy$default(downloadState3, null, 0L, 0L, 0L, null, 3583));
            }
            if (str.equals("download.cancel")) {
                this.control = str;
                downloadState2 = this.state;
                if (downloadState2 != null) {
                    update(DownloadState.copy$default(downloadState2, "stopping", 0L, 0L, 0L, UiTextKt.text(R.string.download_stopping, new Object[0]), 3831));
                }
                romStagingPipeline = this.activePipeline;
                if (romStagingPipeline != null) {
                    romStagingPipeline.disconnect();
                    return 2;
                }
            } else if (str.equals("download.pause")) {
                Set set = ArraysKt.toSet(new String[]{"downloading", "waiting", "waiting_wifi", "queued"});
                DownloadState downloadState5 = this.state;
                if (CollectionsKt.contains(set, downloadState5 != null ? downloadState5.stage : null)) {
                    this.control = str;
                    downloadState2 = this.state;
                    if (downloadState2 != null) {
                        update(DownloadState.copy$default(downloadState2, "stopping", 0L, 0L, 0L, UiTextKt.text(R.string.download_stopping, new Object[0]), 3831));
                    }
                    romStagingPipeline = this.activePipeline;
                    if (romStagingPipeline != null) {
                        romStagingPipeline.disconnect();
                        return 2;
                    }
                }
            }
        } else {
            try {
                Regex regex = DownloadState.HOST_LABEL_RE;
                objCreateFailure = UnsignedKt.read(this);
            } catch (Throwable th2) {
                objCreateFailure = ResultKt.createFailure(th2);
            }
            boolean z = objCreateFailure instanceof Result.Failure;
            Object obj2 = objCreateFailure;
            if (z) {
                obj2 = null;
            }
            DownloadState downloadStateCopy$default = (DownloadState) obj2;
            if (downloadStateCopy$default != null) {
                if (str.equals("download.allow_metered")) {
                    downloadStateCopy$default = DownloadState.copy$default(downloadStateCopy$default, null, 0L, 0L, 0L, null, 3583);
                }
                downloadState = downloadStateCopy$default;
            } else {
                downloadState = null;
            }
            if (downloadState == null || !downloadState.getPending()) {
                try {
                    Notification notificationBuild = new Notification.Builder(this, "rom-download-ue").setSmallIcon(android.R.drawable.stat_sys_download).setContentTitle(getString(R.string.download_channel)).setContentText(getString(R.string.download_stopping)).build();
                    notificationBuild.getClass();
                    startForeground(410, notificationBuild, 1);
                    stopForeground(1);
                } catch (Throwable th3) {
                    ResultKt.createFailure(th3);
                }
                stopSelf(i2);
                return 2;
            }
            if (running.compareAndSet(false, true)) {
                this.destroyed = false;
                this.state = downloadState;
                this.control = str.equals("download.cancel") ? "download.cancel" : "";
                try {
                    startForeground(410, TuplesKt.notification$app(this, downloadState), 1);
                    PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) getSystemService(PowerManager.class)).newWakeLock(1, "CMTOppo:rom-download-ue");
                    wakeLockNewWakeLock.acquire(21600000L);
                    this.wake = wakeLockNewWakeLock;
                    try {
                        WifiManager wifiManager = (WifiManager) getApplicationContext().getSystemService(WifiManager.class);
                        if (wifiManager == null || (wifiLockCreateWifiLock = wifiManager.createWifiLock(4, "CMTOppo:rom-download-wifi-ue")) == null) {
                            objCreateFailure2 = null;
                        } else {
                            wifiLockCreateWifiLock.setReferenceCounted(false);
                            wifiLockCreateWifiLock.acquire();
                            objCreateFailure2 = wifiLockCreateWifiLock;
                        }
                    } catch (Throwable th4) {
                        objCreateFailure2 = ResultKt.createFailure(th4);
                    }
                    if (!(objCreateFailure2 instanceof Result.Failure)) {
                        obj = objCreateFailure2;
                    }
                    this.wifiLock = (WifiManager.WifiLock) obj;
                    CrashTelemetry$$ExternalSyntheticLambda0 crashTelemetry$$ExternalSyntheticLambda0 = new CrashTelemetry$$ExternalSyntheticLambda0(b);
                    crashTelemetry$$ExternalSyntheticLambda0.f$0 = this;
                    crashTelemetry$$ExternalSyntheticLambda0.f$1 = downloadState;
                    VarHandle.storeStoreFence();
                    new Thread(crashTelemetry$$ExternalSyntheticLambda0, "cmt-rom-download-ue").start();
                } catch (Exception e) {
                    update(DownloadState.copy$default(downloadState, "error", 0L, 0L, 0L, UiText.copy$default(UiTextKt.text(R.string.error_download_start, new Object[0]), 0, null, TuplesKt.stackTraceToString(e), null, 11), 3831));
                    running.set(false);
                    stopSelf();
                }
            }
        }
        return 2;
    }

    @Override // android.app.Service
    public final void onTimeout(int i) {
        handleForegroundTimeout$app();
    }

    public final void releaseLocks() {
        try {
            PowerManager.WakeLock wakeLock = this.wake;
            if (wakeLock != null && wakeLock.isHeld()) {
                wakeLock.release();
            }
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        this.wake = null;
        try {
            WifiManager.WifiLock wifiLock = this.wifiLock;
            if (wifiLock != null && wifiLock.isHeld()) {
                wifiLock.release();
            }
        } catch (Throwable th2) {
            ResultKt.createFailure(th2);
        }
        this.wifiLock = null;
    }

    public final synchronized void update(DownloadState downloadState) {
        this.state = downloadState;
        downloadState.save(this);
        if (!this.destroyed) {
            try {
                ((NotificationManager) getSystemService(NotificationManager.class)).notify(410, TuplesKt.notification$app(this, downloadState));
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
        }
    }

    public final void onTimeout(int i, int i2) {
        handleForegroundTimeout$app();
    }
}
