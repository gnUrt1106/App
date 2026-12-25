package com.xuannguyen.cmtoppo.download;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.net.wifi.WifiManager;
import android.os.PowerManager;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.UiTextKt;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda1;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt$$ExternalSyntheticLambda47;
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
public final class RomDownloadJobService extends JobService {
    public static volatile RomDownloadJobService activeInstance;
    public static final AtomicBoolean running = new AtomicBoolean(false);
    public volatile JobParameters activeParams;
    public volatile RomStagingPipeline activePipeline;
    public volatile boolean destroyed;
    public ExecutorService executor;
    public long progressAt;
    public volatile DownloadState state;
    public volatile boolean stoppedBySystem;
    public PowerManager.WakeLock wake;
    public WifiManager.WifiLock wifiLock;
    public volatile String control = "";
    public final ConnectionPool transferRate = new ConnectionPool();

    public final void checkStopped() throws RomDownloadService$Companion$StoppedSignal {
        if (this.control.length() > 0 || this.stoppedBySystem || this.destroyed) {
            throw new RomDownloadService$Companion$StoppedSignal();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.destroyed = true;
        RomStagingPipeline romStagingPipeline = this.activePipeline;
        if (romStagingPipeline != null) {
            romStagingPipeline.disconnect();
        }
        releaseLocks();
        ExecutorService executorService = this.executor;
        if (executorService != null) {
            executorService.shutdownNow();
        }
        this.executor = null;
        if (activeInstance == this) {
            activeInstance = null;
        }
        running.set(false);
        super.onDestroy();
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        WifiManager.WifiLock wifiLockCreateWifiLock;
        PowerManager.WakeLock wakeLockNewWakeLock;
        jobParameters.getClass();
        AtomicBoolean atomicBoolean = RomDownloadService.running;
        TuplesKt.ensureChannels$app(this);
        try {
            Regex regex = DownloadState.HOST_LABEL_RE;
            objCreateFailure = UnsignedKt.read(this);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = null;
        }
        DownloadState downloadState = (DownloadState) objCreateFailure;
        if (downloadState == null || !downloadState.getPending() || RomDownloadService.running.get() || !running.compareAndSet(false, true)) {
            return false;
        }
        this.destroyed = false;
        this.stoppedBySystem = false;
        this.control = "";
        this.state = downloadState;
        this.activeParams = jobParameters;
        activeInstance = this;
        try {
            setNotification(jobParameters, 412, TuplesKt.notification$app(this, downloadState), 0);
        } catch (Throwable th2) {
            ResultKt.createFailure(th2);
        }
        try {
            PowerManager powerManager = (PowerManager) getSystemService(PowerManager.class);
            if (powerManager == null || (wakeLockNewWakeLock = powerManager.newWakeLock(1, "CMTOppo:rom-uidt-job-ue")) == null) {
                objCreateFailure2 = null;
            } else {
                wakeLockNewWakeLock.acquire(21600000L);
                objCreateFailure2 = wakeLockNewWakeLock;
            }
        } catch (Throwable th3) {
            objCreateFailure2 = ResultKt.createFailure(th3);
        }
        boolean z = objCreateFailure2 instanceof Result.Failure;
        Object obj = objCreateFailure2;
        if (z) {
            obj = null;
        }
        this.wake = (PowerManager.WakeLock) obj;
        byte b = 4;
        try {
            WifiManager wifiManager = (WifiManager) getApplicationContext().getSystemService(WifiManager.class);
            if (wifiManager == null || (wifiLockCreateWifiLock = wifiManager.createWifiLock(4, "CMTOppo:rom-uidt-wifi-ue")) == null) {
                objCreateFailure3 = null;
            } else {
                wifiLockCreateWifiLock.setReferenceCounted(false);
                wifiLockCreateWifiLock.acquire();
                objCreateFailure3 = wifiLockCreateWifiLock;
            }
        } catch (Throwable th4) {
            objCreateFailure3 = ResultKt.createFailure(th4);
        }
        this.wifiLock = (WifiManager.WifiLock) (objCreateFailure3 instanceof Result.Failure ? null : objCreateFailure3);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new JobStore$$ExternalSyntheticLambda1((byte) 2));
        this.executor = executorServiceNewSingleThreadExecutor;
        RemoteLabUiKt$$ExternalSyntheticLambda47 remoteLabUiKt$$ExternalSyntheticLambda47 = new RemoteLabUiKt$$ExternalSyntheticLambda47(b);
        remoteLabUiKt$$ExternalSyntheticLambda47.f$0 = this;
        remoteLabUiKt$$ExternalSyntheticLambda47.f$1 = jobParameters;
        remoteLabUiKt$$ExternalSyntheticLambda47.f$2 = downloadState;
        VarHandle.storeStoreFence();
        executorServiceNewSingleThreadExecutor.execute(remoteLabUiKt$$ExternalSyntheticLambda47);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        DownloadState downloadState;
        jobParameters.getClass();
        this.stoppedBySystem = true;
        RomStagingPipeline romStagingPipeline = this.activePipeline;
        if (romStagingPipeline != null) {
            romStagingPipeline.disconnect();
        }
        releaseLocks();
        boolean reschedule = this.control.length() <= 0 && (downloadState = this.state) != null && downloadState.getPending();
        if (reschedule) {
            running.set(false);
        }
        return reschedule;
    }

    public final void onUserControl(String str) {
        if (!str.equals("download.cancel")) {
            if (!str.equals("download.pause")) {
                return;
            }
            Set set = ArraysKt.toSet(new String[]{"downloading", "waiting", "waiting_wifi", "queued"});
            DownloadState downloadState = this.state;
            if (!CollectionsKt.contains(set, downloadState != null ? downloadState.stage : null)) {
                return;
            }
        }
        this.control = str;
        DownloadState downloadState2 = this.state;
        if (downloadState2 != null) {
            update(DownloadState.copy$default(downloadState2, "stopping", 0L, 0L, 0L, UiTextKt.text(R.string.download_stopping, new Object[0]), 3831));
        }
        RomStagingPipeline romStagingPipeline = this.activePipeline;
        if (romStagingPipeline != null) {
            romStagingPipeline.disconnect();
        }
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
        JobParameters jobParameters = this.activeParams;
        if (!this.destroyed && !this.stoppedBySystem && jobParameters != null) {
            try {
                AtomicBoolean atomicBoolean = RomDownloadService.running;
                setNotification(jobParameters, 412, TuplesKt.notification$app(this, downloadState), 0);
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
        }
    }
}
