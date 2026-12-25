package com.xuannguyen.cmtoppo.lab;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.util.function.IntConsumer;
import kotlin.ResultKt;
import okhttp3.MediaType;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabService$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ RemoteLabService$$ExternalSyntheticLambda3(byte b) {
        this.$r8$classId = b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                RemoteLabService remoteLabService = (RemoteLabService) this.f$0;
                int i = this.f$1;
                MediaType mediaType = RemoteLabService.JSON_MEDIA;
                remoteLabService.stopPairWatchInternal();
                if (!((RemoteLabState) RemoteLabService.controller.state.$$delegate_0.getValue()).getActive()) {
                    try {
                        remoteLabService.stopForeground(1);
                    } catch (Throwable th) {
                        ResultKt.createFailure(th);
                    }
                    remoteLabService.stopSelfResult(i);
                }
                break;
            default:
                ((IntConsumer) this.f$0).accept(this.f$1);
                break;
        }
    }
}
