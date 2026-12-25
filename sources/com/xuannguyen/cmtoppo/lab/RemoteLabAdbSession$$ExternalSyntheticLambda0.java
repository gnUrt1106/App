package com.xuannguyen.cmtoppo.lab;

import io.github.muntashirakon.adb.AdbStream;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabAdbSession$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ RemoteLabAdbSession f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        RemoteLabAdbSession remoteLabAdbSession = this.f$0;
        String str = this.f$1;
        int i = this.f$2;
        AtomicBoolean atomicBoolean = remoteLabAdbSession.closed;
        RemoteLabController$$ExternalSyntheticLambda7 remoteLabController$$ExternalSyntheticLambda7 = remoteLabAdbSession.onSendFrame;
        RemoteLabController$$ExternalSyntheticLambda7 remoteLabController$$ExternalSyntheticLambda8 = remoteLabAdbSession.onEvent;
        if (atomicBoolean.get()) {
            return;
        }
        try {
            AdbStream adbStreamOpen = remoteLabAdbSession.adb.open(str);
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            executorServiceNewSingleThreadExecutor.getClass();
            RemoteLabAdbSession.StreamHandle streamHandle = new RemoteLabAdbSession.StreamHandle();
            streamHandle.id = i;
            streamHandle.stream = adbStreamOpen;
            streamHandle.writer = executorServiceNewSingleThreadExecutor;
            streamHandle.closed = new AtomicBoolean(false);
            VarHandle.storeStoreFence();
            remoteLabAdbSession.streams.put(Integer.valueOf(i), streamHandle);
            remoteLabAdbSession.onStreamCountChanged.invoke(Integer.valueOf(remoteLabAdbSession.streamCounter.incrementAndGet()));
            remoteLabController$$ExternalSyntheticLambda8.invoke("OPEN #" + i + " " + StringsKt.take(64, str));
            Regex regex = RemoteLabProtocol.DEEP_LINK_CODE_REGEX;
            remoteLabController$$ExternalSyntheticLambda7.invoke(RemoteLabProtocol.encode((byte) 2, i, new byte[0]));
            ExecutorService executorService = remoteLabAdbSession.readerPool;
            RemoteLabAdbSession$$ExternalSyntheticLambda2 remoteLabAdbSession$$ExternalSyntheticLambda2 = new RemoteLabAdbSession$$ExternalSyntheticLambda2((byte) 1);
            remoteLabAdbSession$$ExternalSyntheticLambda2.f$0 = remoteLabAdbSession;
            remoteLabAdbSession$$ExternalSyntheticLambda2.f$1 = streamHandle;
            VarHandle.storeStoreFence();
            executorService.execute(remoteLabAdbSession$$ExternalSyntheticLambda2);
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            String strTake = StringsKt.take(160, message);
            remoteLabController$$ExternalSyntheticLambda8.invoke("OPEN_ERR #" + i + " " + strTake);
            Regex regex2 = RemoteLabProtocol.DEEP_LINK_CODE_REGEX;
            byte[] bytes = strTake.getBytes(Charsets.UTF_8);
            bytes.getClass();
            remoteLabController$$ExternalSyntheticLambda7.invoke(RemoteLabProtocol.encode((byte) 3, i, bytes));
        }
    }
}
