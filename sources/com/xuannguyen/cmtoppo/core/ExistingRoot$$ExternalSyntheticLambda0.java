package com.xuannguyen.cmtoppo.core;

import com.xuannguyen.cmtoppo.service.AppUpdate;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExistingRoot$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ long f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ExistingRoot$$ExternalSyntheticLambda0(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws SocketException, SocketTimeoutException {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                long j = this.f$0;
                Socket socket = (Socket) this.f$1;
                long jNanoTime = (j - System.nanoTime()) / 1000000;
                if (jNanoTime <= 0) {
                    throw new SocketTimeoutException("Root operation deadline; query outcome before retry");
                }
                if (jNanoTime > 2147483647L) {
                    jNanoTime = 2147483647L;
                }
                int i = (int) jNanoTime;
                if (i < 1) {
                    i = 1;
                }
                socket.setSoTimeout(i);
                return Unit.INSTANCE;
            default:
                return Float.valueOf(UnsignedKt.coerceIn(this.f$0 / ((AppUpdate) this.f$1).bytes, 0.0f, 1.0f));
        }
    }
}
