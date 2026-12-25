package com.xuannguyen.cmtoppo.lab;

import com.xuannguyen.cmtoppo.core.PrivilegedRootTransport;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okhttp3.Dispatcher;
import okhttp3.internal.ws.RealWebSocket;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabController$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ RemoteLabController$$ExternalSyntheticLambda7(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j;
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                RemoteLabController remoteLabController = (RemoteLabController) this.f$0;
                long j2 = this.f$1;
                RemoteLabService$createAndroidEnvironment$1 remoteLabService$createAndroidEnvironment$1 = (RemoteLabService$createAndroidEnvironment$1) this.f$2;
                String str = (String) obj;
                str.getClass();
                if (!remoteLabController.isStale(j2)) {
                    remoteLabController.appendLog(remoteLabService$createAndroidEnvironment$1, str);
                }
                return Unit.INSTANCE;
            case 1:
                RemoteLabController remoteLabController2 = (RemoteLabController) this.f$0;
                long j3 = this.f$1;
                RemoteLabService$createAndroidEnvironment$1 remoteLabService$createAndroidEnvironment$2 = (RemoteLabService$createAndroidEnvironment$1) this.f$2;
                byte[] bArr = (byte[]) obj;
                bArr.getClass();
                RemoteLabService$createAndroidEnvironment$1$openWebSocket$handle$1 remoteLabService$createAndroidEnvironment$1$openWebSocket$handle$1 = remoteLabController2.wsHandle;
                if (remoteLabService$createAndroidEnvironment$1$openWebSocket$handle$1 != null && !remoteLabController2.isStale(j3)) {
                    long j4 = 0;
                    while (!remoteLabController2.isStale(j3)) {
                        RealWebSocket realWebSocket = remoteLabService$createAndroidEnvironment$1$openWebSocket$handle$1.$rawWs;
                        synchronized (realWebSocket) {
                            j = realWebSocket.queueSize;
                        }
                        if (j <= 2097152 || j4 >= 15000) {
                            break;
                        }
                        try {
                            Thread.sleep(5L);
                            j4 += 5;
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    if (!remoteLabController2.isStale(j3)) {
                        RealWebSocket realWebSocket2 = remoteLabService$createAndroidEnvironment$1$openWebSocket$handle$1.$rawWs;
                        ByteString byteString = ByteString.EMPTY;
                        if (realWebSocket2.send(ByteString.Companion.of(bArr.length, bArr))) {
                            remoteLabController2.txBytes.addAndGet(bArr.length);
                            remoteLabController2.syncMetricsToState(remoteLabService$createAndroidEnvironment$2, false);
                        }
                    }
                }
                return Unit.INSTANCE;
            default:
                PrivilegedRootTransport privilegedRootTransport = (PrivilegedRootTransport) this.f$0;
                String str2 = (String) this.f$2;
                long j5 = this.f$1;
                String str3 = (String) obj;
                str3.getClass();
                Dispatcher dispatcher = privilegedRootTransport.port;
                return Dispatcher.executeTcpWire(str3, str2, j5);
        }
    }
}
