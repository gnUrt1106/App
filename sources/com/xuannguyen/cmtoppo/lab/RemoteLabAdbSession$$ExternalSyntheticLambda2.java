package com.xuannguyen.cmtoppo.lab;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabAdbSession$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ RemoteLabAdbSession f$0;
    public /* synthetic */ RemoteLabAdbSession.StreamHandle f$1;

    public /* synthetic */ RemoteLabAdbSession$$ExternalSyntheticLambda2(byte b) {
        this.$r8$classId = b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                this.f$0.closeHandle(this.f$1, false);
                return;
            default:
                RemoteLabAdbSession remoteLabAdbSession = this.f$0;
                RemoteLabAdbSession.StreamHandle streamHandle = this.f$1;
                int i2 = remoteLabAdbSession.maxData;
                if (i2 < 4096) {
                    i2 = 4096;
                }
                int iMin = Math.min(245760, i2);
                byte[] bArr = new byte[iMin];
                while (!remoteLabAdbSession.closed.get() && !streamHandle.closed.get() && (i = streamHandle.stream.read(bArr, 0, iMin)) >= 0) {
                    try {
                        if (i > 0) {
                            byte[] bArrCopyOf = i == iMin ? Arrays.copyOf(bArr, iMin) : ArraysKt.copyOfRange(0, i, bArr);
                            RemoteLabController$$ExternalSyntheticLambda7 remoteLabController$$ExternalSyntheticLambda7 = remoteLabAdbSession.onSendFrame;
                            Regex regex = RemoteLabProtocol.DEEP_LINK_CODE_REGEX;
                            remoteLabController$$ExternalSyntheticLambda7.invoke(RemoteLabProtocol.encode((byte) 4, streamHandle.id, bArrCopyOf));
                        }
                    } catch (Exception unused) {
                    } catch (Throwable th) {
                        remoteLabAdbSession.closeHandle(streamHandle, true);
                        throw th;
                    }
                }
                remoteLabAdbSession.closeHandle(streamHandle, true);
                return;
        }
    }
}
