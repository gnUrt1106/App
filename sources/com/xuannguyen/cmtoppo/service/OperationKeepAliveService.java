package com.xuannguyen.cmtoppo.service;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.IBinder;
import android.os.PowerManager;
import android.os.SystemClock;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.ui.Cta$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.concurrent.TaskRunner$runnable$1;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class OperationKeepAliveService extends Service {
    public static volatile OperationSnapshot latestSnapshot;
    public final SynchronizedLazyImpl renewHandler$delegate = new SynchronizedLazyImpl(new Cta$$ExternalSyntheticLambda0((byte) 13));
    public PowerManager.WakeLock wakeLock;
    public final TaskRunner$runnable$1 wakeRenewRunnable;
    public long wakeSessionStartedElapsedMs;
    public WifiManager.WifiLock wifiLock;
    public static final AtomicBoolean running = new AtomicBoolean(false);
    public static final AtomicBoolean dataSyncTimedOut = new AtomicBoolean(false);

    public OperationKeepAliveService() {
        TaskRunner$runnable$1 taskRunner$runnable$1 = new TaskRunner$runnable$1((byte) 3);
        taskRunner$runnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wakeRenewRunnable = taskRunner$runnable$1;
    }

    public final void acquireLocks() {
        Object objCreateFailure;
        Object objCreateFailure2;
        WifiManager.WifiLock wifiLockCreateWifiLock;
        releaseLocks();
        this.wakeSessionStartedElapsedMs = SystemClock.elapsedRealtime();
        try {
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) getSystemService(PowerManager.class)).newWakeLock(1, "CMTOplus:operation-ue");
            wakeLockNewWakeLock.setReferenceCounted(false);
            wakeLockNewWakeLock.acquire(2700000L);
            objCreateFailure = wakeLockNewWakeLock;
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        boolean z = objCreateFailure instanceof Result.Failure;
        Object obj = objCreateFailure;
        if (z) {
            obj = null;
        }
        this.wakeLock = (PowerManager.WakeLock) obj;
        try {
            WifiManager wifiManager = (WifiManager) getApplicationContext().getSystemService(WifiManager.class);
            if (wifiManager == null || (wifiLockCreateWifiLock = wifiManager.createWifiLock(4, "CMTOplus:operation-wifi-ue")) == null) {
                objCreateFailure2 = null;
            } else {
                wifiLockCreateWifiLock.setReferenceCounted(false);
                wifiLockCreateWifiLock.acquire();
                objCreateFailure2 = wifiLockCreateWifiLock;
            }
        } catch (Throwable th2) {
            objCreateFailure2 = ResultKt.createFailure(th2);
        }
        this.wifiLock = (WifiManager.WifiLock) (objCreateFailure2 instanceof Result.Failure ? null : objCreateFailure2);
        if (this.wakeLock != null) {
            try {
                ((Handler) this.renewHandler$delegate.getValue()).postDelayed(this.wakeRenewRunnable, 1200000L);
            } catch (Throwable th3) {
                ResultKt.createFailure(th3);
            }
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel("operation-progress-ue", getString(R.string.operation_channel), 2));
    }

    @Override // android.app.Service
    public final void onDestroy() {
        running.set(false);
        releaseLocks();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "operation.keepalive.stop")) {
            running.set(false);
            releaseLocks();
            try {
                stopForeground(1);
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
            stopSelf(i2);
            return 2;
        }
        OperationSnapshot operationSnapshot = latestSnapshot;
        if (operationSnapshot != null && !dataSyncTimedOut.get()) {
            try {
                startForeground(430, PayloadDelivery.buildNotification(this, operationSnapshot), 1);
                running.set(true);
                acquireLocks();
                return 2;
            } catch (Exception unused) {
                running.set(false);
                releaseLocks();
                try {
                    stopForeground(1);
                } catch (Throwable th2) {
                    ResultKt.createFailure(th2);
                }
                stopSelf(i2);
                return 2;
            }
        }
        if (dataSyncTimedOut.get()) {
            try {
                stopForeground(1);
            } catch (Throwable th3) {
                ResultKt.createFailure(th3);
            }
        } else {
            try {
                startForeground(430, PayloadDelivery.buildNotification(this, new OperationSnapshot("preparing", null, 1, false)), 1);
                stopForeground(1);
            } catch (Throwable th4) {
                ResultKt.createFailure(th4);
            }
        }
        running.set(false);
        releaseLocks();
        stopSelf(i2);
        return 2;
    }

    @Override // android.app.Service
    public final void onTimeout(int i) {
        dataSyncTimedOut.set(true);
        running.set(false);
        releaseLocks();
        try {
            stopForeground(1);
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        stopSelf();
    }

    public final void releaseLocks() {
        try {
            ((Handler) this.renewHandler$delegate.getValue()).removeCallbacksAndMessages(null);
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        try {
            PowerManager.WakeLock wakeLock = this.wakeLock;
            if (wakeLock != null && wakeLock.isHeld()) {
                wakeLock.release();
            }
        } catch (Throwable th2) {
            ResultKt.createFailure(th2);
        }
        this.wakeLock = null;
        try {
            WifiManager.WifiLock wifiLock = this.wifiLock;
            if (wifiLock != null && wifiLock.isHeld()) {
                wifiLock.release();
            }
        } catch (Throwable th3) {
            ResultKt.createFailure(th3);
        }
        this.wifiLock = null;
    }

    public final void onTimeout(int i, int i2) {
        dataSyncTimedOut.set(true);
        running.set(false);
        releaseLocks();
        try {
            stopForeground(1);
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        stopSelf();
    }
}
