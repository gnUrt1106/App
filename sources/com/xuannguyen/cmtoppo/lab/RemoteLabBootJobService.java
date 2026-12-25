package com.xuannguyen.cmtoppo.lab;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.graphics.drawable.Icon;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.MainActivity;
import com.xuannguyen.cmtoppo.service.CrashTelemetry$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.ResultKt;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteLabBootJobService extends JobService {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final ExecutorService worker = Executors.newSingleThreadExecutor();

    @Override // android.app.Service
    public final void onDestroy() {
        try {
            this.worker.shutdownNow();
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        super.onDestroy();
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        jobParameters.getClass();
        CrashTelemetry$$ExternalSyntheticLambda0 crashTelemetry$$ExternalSyntheticLambda0 = new CrashTelemetry$$ExternalSyntheticLambda0((byte) 3);
        crashTelemetry$$ExternalSyntheticLambda0.f$0 = this;
        crashTelemetry$$ExternalSyntheticLambda0.f$1 = jobParameters;
        VarHandle.storeStoreFence();
        this.worker.execute(crashTelemetry$$ExternalSyntheticLambda0);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        jobParameters.getClass();
        Regex regex = RemoteLabLeaseStore.HEX_64_REGEX;
        return (RemoteLabLeaseStore.readValid$default(this) == null || ((RemoteLabState) RemoteLabService.controller.state.$$delegate_0.getValue()).getActive()) ? false : true;
    }

    public final void postManualResumeFallbackNotification(String str) {
        try {
            NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(new NotificationChannel("remote-lab-ue", getString(R.string.remote_lab_notif_channel_name), 3));
            Notification notificationBuild = new Notification.Builder(this, "remote-lab-ue").setSmallIcon(android.R.drawable.stat_notify_sync).setContentTitle(getString(R.string.remote_lab_notif_boot_waiting_title, str)).setContentText(getString(R.string.remote_lab_notif_boot_waiting_text)).setAutoCancel(true).setContentIntent(PendingIntent.getActivity(this, 441, new Intent(this, (Class<?>) MainActivity.class).addFlags(603979776), 201326592)).addAction(new Notification.Action.Builder((Icon) null, getString(R.string.remote_lab_notif_stop_now), PendingIntent.getService(this, 442, new Intent(this, (Class<?>) RemoteLabService.class).setAction("com.xuannguyen.cmtoppo.lab.STOP"), 201326592)).build()).build();
            notificationBuild.getClass();
            notificationManager.notify(441, notificationBuild);
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }
}
