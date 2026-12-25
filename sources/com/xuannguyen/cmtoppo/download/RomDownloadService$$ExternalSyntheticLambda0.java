package com.xuannguyen.cmtoppo.download;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RomDownloadService$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ RomStagingPipeline f$1;

    public /* synthetic */ RomDownloadService$$ExternalSyntheticLambda0(byte b) {
        this.$r8$classId = b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.$r8$classId;
        RomStagingPipeline romStagingPipeline = this.f$1;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                AtomicBoolean atomicBoolean = RomDownloadService.running;
                try {
                    romStagingPipeline.disconnect();
                } catch (Throwable th) {
                    ResultKt.createFailure(th);
                    return;
                }
                break;
            default:
                AtomicBoolean atomicBoolean2 = RomDownloadService.running;
                try {
                    romStagingPipeline.disconnect();
                } catch (Throwable th2) {
                    ResultKt.createFailure(th2);
                }
                break;
        }
    }
}
