package com.xuannguyen.cmtoppo.service;

import android.app.job.JobParameters;
import android.os.Handler;
import android.util.Log;
import android.util.LongSparseArray;
import androidx.activity.ComponentDialog$$ExternalSyntheticLambda0;
import androidx.compose.ui.contentcapture.AndroidContentCaptureManager;
import com.xuannguyen.cmtoppo.MainActivityKt$App$11$1$2$6$1;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.download.DownloadState;
import com.xuannguyen.cmtoppo.download.RomDownloadService;
import com.xuannguyen.cmtoppo.download.RomDownloadService$$ExternalSyntheticLambda6;
import com.xuannguyen.cmtoppo.download.RomDownloadService$execute$7;
import com.xuannguyen.cmtoppo.download.RomStagingPipeline;
import com.xuannguyen.cmtoppo.lab.RemoteLabAdbHelper;
import com.xuannguyen.cmtoppo.lab.RemoteLabBootJobService;
import com.xuannguyen.cmtoppo.lab.RemoteLabLease;
import com.xuannguyen.cmtoppo.lab.RemoteLabLeaseStore;
import com.xuannguyen.cmtoppo.lab.RemoteLabService;
import com.xuannguyen.cmtoppo.lab.RemoteLabState;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.AbstractMap$$ExternalSyntheticLambda0;
import kotlin.math.MathKt;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CrashTelemetry$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ CrashTelemetry$$ExternalSyntheticLambda0(byte b) {
        this.$r8$classId = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        RomStagingPipeline romStagingPipeline;
        boolean z = false;
        Object[] objArr = 0;
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                try {
                    CrashTelemetry.flushPendingSync$app((File) this.f$0, (String) this.f$1);
                    return;
                } catch (Throwable th) {
                    ResultKt.createFailure(th);
                    return;
                }
            case 1:
                MathKt.doTranslation((AndroidContentCaptureManager) this.f$0, (LongSparseArray) this.f$1);
                return;
            case 2:
                RomDownloadService romDownloadService = (RomDownloadService) this.f$0;
                DownloadState downloadState = (DownloadState) this.f$1;
                AtomicBoolean atomicBoolean = RomDownloadService.running;
                romDownloadService.getClass();
                byte b = 13;
                try {
                    AbstractMap$$ExternalSyntheticLambda0 abstractMap$$ExternalSyntheticLambda0 = new AbstractMap$$ExternalSyntheticLambda0((byte) 14);
                    abstractMap$$ExternalSyntheticLambda0.f$0 = romDownloadService;
                    VarHandle.storeStoreFence();
                    Class<RomDownloadService> cls = RomDownloadService.class;
                    MainActivityKt$App$11$1$2$6$1 mainActivityKt$App$11$1$2$6$1 = new MainActivityKt$App$11$1$2$6$1(0, romDownloadService, cls, "checkStopped", "checkStopped()V", 0, (byte) 11);
                    RomDownloadService$$ExternalSyntheticLambda6 romDownloadService$$ExternalSyntheticLambda6 = new RomDownloadService$$ExternalSyntheticLambda6(objArr == true ? 1 : 0);
                    romDownloadService$$ExternalSyntheticLambda6.f$0 = romDownloadService;
                    VarHandle.storeStoreFence();
                    RomDownloadService$$ExternalSyntheticLambda6 romDownloadService$$ExternalSyntheticLambda7 = new RomDownloadService$$ExternalSyntheticLambda6((byte) 1);
                    romDownloadService$$ExternalSyntheticLambda7.f$0 = romDownloadService;
                    VarHandle.storeStoreFence();
                    RomDownloadService$$ExternalSyntheticLambda6 romDownloadService$$ExternalSyntheticLambda8 = new RomDownloadService$$ExternalSyntheticLambda6((byte) 2);
                    romDownloadService$$ExternalSyntheticLambda8.f$0 = romDownloadService;
                    VarHandle.storeStoreFence();
                    try {
                        romStagingPipeline = null;
                        try {
                            TuplesKt.runStagingSession$app(romDownloadService, downloadState, abstractMap$$ExternalSyntheticLambda0, mainActivityKt$App$11$1$2$6$1, romDownloadService$$ExternalSyntheticLambda6, romDownloadService$$ExternalSyntheticLambda7, romDownloadService$$ExternalSyntheticLambda8, new ServiceClient$post$1(1, romDownloadService, cls, "update", "update(Lcom/xuannguyen/cmtoppo/download/DownloadState;)V", 0, (byte) 27), new RomDownloadService$execute$7(4, romDownloadService, cls, "progress", "progress(Ljava/lang/String;JJLcom/xuannguyen/cmtoppo/UiText;)V", 0, (byte) 0), new MainActivityKt$App$11$1$2$6$1(0, romDownloadService, cls, "networkAvailable", "networkAvailable()Z", 0, (byte) 12), new MainActivityKt$App$11$1$2$6$1(0, romDownloadService, cls, "isNetworkConnected", "isNetworkConnected()Z", 0, (byte) 13), new ServiceClient$post$1(1, romDownloadService, cls, "sleepChecked", "sleepChecked(J)V", 0, (byte) 26), false);
                            RomStagingPipeline romStagingPipeline2 = romDownloadService.activePipeline;
                            if (romStagingPipeline2 != null) {
                                romStagingPipeline2.disconnect();
                            }
                            romDownloadService.activePipeline = null;
                            romDownloadService.releaseLocks();
                            Handler handler = new Handler(romDownloadService.getMainLooper());
                            ComponentDialog$$ExternalSyntheticLambda0 componentDialog$$ExternalSyntheticLambda0 = new ComponentDialog$$ExternalSyntheticLambda0(b);
                            componentDialog$$ExternalSyntheticLambda0.f$0 = romDownloadService;
                            VarHandle.storeStoreFence();
                            handler.post(componentDialog$$ExternalSyntheticLambda0);
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            romDownloadService = romDownloadService;
                            RomStagingPipeline romStagingPipeline3 = romDownloadService.activePipeline;
                            if (romStagingPipeline3 != null) {
                                romStagingPipeline3.disconnect();
                            }
                            romDownloadService.activePipeline = romStagingPipeline;
                            romDownloadService.releaseLocks();
                            Handler handler2 = new Handler(romDownloadService.getMainLooper());
                            ComponentDialog$$ExternalSyntheticLambda0 componentDialog$$ExternalSyntheticLambda1 = new ComponentDialog$$ExternalSyntheticLambda0(b);
                            componentDialog$$ExternalSyntheticLambda1.f$0 = romDownloadService;
                            VarHandle.storeStoreFence();
                            handler2.post(componentDialog$$ExternalSyntheticLambda1);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        romStagingPipeline = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    romStagingPipeline = null;
                }
                break;
            default:
                RemoteLabBootJobService remoteLabBootJobService = (RemoteLabBootJobService) this.f$0;
                JobParameters jobParameters = (JobParameters) this.f$1;
                int i = RemoteLabBootJobService.$r8$clinit;
                try {
                    Regex regex = RemoteLabLeaseStore.HEX_64_REGEX;
                    RemoteLabLease valid$default = RemoteLabLeaseStore.readValid$default(remoteLabBootJobService);
                    if (valid$default == null) {
                        RemoteLabLeaseStore.clear(remoteLabBootJobService);
                    } else if (!((RemoteLabState) RemoteLabService.controller.state.$$delegate_0.getValue()).getActive()) {
                        boolean zEnsureWirelessAdbEnabled = RemoteLabAdbHelper.ensureWirelessAdbEnabled(remoteLabBootJobService);
                        Log.i("CMT_REMOTE_LAB", "BootJob lease=" + valid$default.code + " wifiAdbEnabled=" + zEnsureWirelessAdbEnabled);
                        if (zEnsureWirelessAdbEnabled) {
                            RemoteLabAdbHelper.discoverPorts(remoteLabBootJobService, 6000L);
                        }
                        try {
                            RemoteLabUiKt.resume$app(remoteLabBootJobService);
                        } catch (Exception e) {
                            Log.w("CMT_REMOTE_LAB", "Failed to auto-start RemoteLabService after boot: " + e.getMessage(), e);
                            remoteLabBootJobService.postManualResumeFallbackNotification(valid$default.code);
                        }
                        break;
                    }
                    return;
                } finally {
                    remoteLabBootJobService.jobFinished(jobParameters, false);
                }
        }
    }
}
