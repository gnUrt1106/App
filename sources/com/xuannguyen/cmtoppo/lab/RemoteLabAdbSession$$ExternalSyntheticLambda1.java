package com.xuannguyen.cmtoppo.lab;

import java.util.ArrayList;
import java.util.List;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabAdbSession$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ RemoteLabAdbSession.StreamHandle f$0;
    public /* synthetic */ RemoteLabAdbSession f$1;
    public /* synthetic */ byte[] f$2;
    public /* synthetic */ int f$3;

    @Override // java.lang.Runnable
    public final void run() {
        List<byte[]> listListOf;
        RemoteLabAdbSession.StreamHandle streamHandle = this.f$0;
        RemoteLabAdbSession remoteLabAdbSession = this.f$1;
        byte[] bArr = this.f$2;
        int i = this.f$3;
        if (streamHandle.closed.get() || remoteLabAdbSession.closed.get()) {
            return;
        }
        try {
            Regex regex = RemoteLabProtocol.DEEP_LINK_CODE_REGEX;
            int i2 = remoteLabAdbSession.maxData;
            bArr.getClass();
            if (i2 < 4096) {
                i2 = 4096;
            }
            int iMin = Math.min(245760, i2);
            if (bArr.length <= iMin) {
                listListOf = UnsignedKt.listOf(bArr);
            } else {
                ArrayList arrayList = new ArrayList(((bArr.length + iMin) - 1) / iMin);
                int i3 = 0;
                while (i3 < bArr.length) {
                    int iMin2 = Math.min(iMin, bArr.length - i3) + i3;
                    arrayList.add(ArraysKt.copyOfRange(i3, iMin2, bArr));
                    i3 = iMin2;
                }
                listListOf = arrayList;
            }
            for (byte[] bArr2 : listListOf) {
                if (bArr2.length != 0) {
                    streamHandle.stream.write(bArr2, 0, bArr2.length);
                }
            }
            RemoteLabController$$ExternalSyntheticLambda7 remoteLabController$$ExternalSyntheticLambda7 = remoteLabAdbSession.onSendFrame;
            Regex regex2 = RemoteLabProtocol.DEEP_LINK_CODE_REGEX;
            remoteLabController$$ExternalSyntheticLambda7.invoke(RemoteLabProtocol.encode((byte) 9, i, new byte[0]));
        } catch (Exception unused) {
            remoteLabAdbSession.closeHandle(streamHandle, true);
        }
    }
}
