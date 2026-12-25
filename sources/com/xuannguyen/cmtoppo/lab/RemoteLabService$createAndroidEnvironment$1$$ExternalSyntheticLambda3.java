package com.xuannguyen.cmtoppo.lab;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.util.concurrent.ScheduledFuture;
import kotlin.ResultKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ ScheduledFuture f$1;

    public /* synthetic */ RemoteLabService$createAndroidEnvironment$1$$ExternalSyntheticLambda3(byte b) {
        this.$r8$classId = b;
    }

    public final void cancel() {
        byte b = this.$r8$classId;
        ScheduledFuture scheduledFuture = this.f$1;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                if (scheduledFuture != null) {
                    try {
                        scheduledFuture.cancel(true);
                    } catch (Throwable th) {
                        ResultKt.createFailure(th);
                        return;
                    }
                }
                break;
            default:
                if (scheduledFuture != null) {
                    try {
                        scheduledFuture.cancel(true);
                    } catch (Throwable th2) {
                        ResultKt.createFailure(th2);
                    }
                }
                break;
        }
    }
}
