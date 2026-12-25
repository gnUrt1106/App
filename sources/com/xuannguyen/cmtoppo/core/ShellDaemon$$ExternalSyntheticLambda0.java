package com.xuannguyen.cmtoppo.core;

import android.app.NotificationManager;
import android.content.Context;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.UiTextKt;
import com.xuannguyen.cmtoppo.download.DownloadState;
import com.xuannguyen.cmtoppo.download.RomDownloadService;
import com.xuannguyen.cmtoppo.download.RomStagingPipeline;
import java.io.IOException;
import java.net.ServerSocket;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.TuplesKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShellDaemon$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;

    public /* synthetic */ ShellDaemon$$ExternalSyntheticLambda0(byte b) {
        this.$r8$classId = b;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                ShellDaemon.main$lambda$4((ServerSocket) this.f$0, (String) this.f$1, (String) this.f$2, (ShellBridge) this.f$3);
                break;
            default:
                RomDownloadService romDownloadService = (RomDownloadService) this.f$0;
                DownloadState downloadState = (DownloadState) this.f$1;
                RomStagingPipeline romStagingPipeline = (RomStagingPipeline) this.f$2;
                Context context = (Context) this.f$3;
                AtomicBoolean atomicBoolean = RomDownloadService.running;
                if (romStagingPipeline != null) {
                    try {
                        romStagingPipeline.disconnect();
                    } catch (Throwable th) {
                        ResultKt.createFailure(th);
                    }
                }
                if (downloadState != null) {
                    try {
                        DownloadState downloadStateCopy$default = DownloadState.copy$default(downloadState, "paused", 0L, 0L, 0L, UiTextKt.text(R.string.download_timeout, new Object[0]), 3703);
                        romDownloadService.state = downloadStateCopy$default;
                        context.getClass();
                        downloadStateCopy$default.save(context);
                        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                        if (notificationManager != null) {
                            AtomicBoolean atomicBoolean2 = RomDownloadService.running;
                            notificationManager.notify(410, TuplesKt.notification$app(context, downloadStateCopy$default));
                        }
                    } catch (Throwable th2) {
                        ResultKt.createFailure(th2);
                    }
                }
                break;
        }
    }
}
