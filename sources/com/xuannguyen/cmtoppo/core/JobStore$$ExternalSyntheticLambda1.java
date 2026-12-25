package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.download.RomDownloadJobService;
import com.xuannguyen.cmtoppo.download.RomDownloadService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class JobStore$$ExternalSyntheticLambda1 implements ThreadFactory {
    public final /* synthetic */ byte $r8$classId;

    public /* synthetic */ JobStore$$ExternalSyntheticLambda1(byte b) {
        this.$r8$classId = b;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                Thread thread = new Thread(runnable, "cmt-job-log-writer");
                thread.setDaemon(true);
                return thread;
            case 1:
                Thread thread2 = new Thread(runnable, ObjectListKt$$ExternalSyntheticOutline0.m(ShellBroker.workerSeq.incrementAndGet(), "cmt-connection-"));
                thread2.setDaemon(true);
                return thread2;
            case 2:
                AtomicBoolean atomicBoolean = RomDownloadJobService.running;
                Thread thread3 = new Thread(runnable, "cmt-rom-uidt-job-ue");
                thread3.setDaemon(false);
                return thread3;
            default:
                AtomicBoolean atomicBoolean2 = RomDownloadService.running;
                Thread thread4 = new Thread(runnable, "cmt-rom-dl-timeout-ue");
                thread4.setDaemon(true);
                return thread4;
        }
    }
}
