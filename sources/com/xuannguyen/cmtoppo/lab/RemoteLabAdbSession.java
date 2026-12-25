package com.xuannguyen.cmtoppo.lab;

import androidx.compose.ui.text.MultiParagraph$$ExternalSyntheticLambda0;
import io.github.muntashirakon.adb.AdbConnection;
import io.github.muntashirakon.adb.AdbStream;
import java.io.Closeable;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteLabAdbSession implements Closeable {
    public final AdbConnection adb;
    public final int maxData;
    public final RemoteLabController$$ExternalSyntheticLambda7 onEvent;
    public final RemoteLabController$$ExternalSyntheticLambda7 onSendFrame;
    public final MultiParagraph$$ExternalSyntheticLambda0 onStreamCountChanged;
    public final AtomicBoolean closed = new AtomicBoolean(false);
    public final ConcurrentHashMap streams = new ConcurrentHashMap();
    public final ExecutorService openExecutor = Executors.newFixedThreadPool(8);
    public final ExecutorService readerPool = Executors.newFixedThreadPool(16);
    public final AtomicInteger streamCounter = new AtomicInteger(0);

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class StreamHandle {
        public AtomicBoolean closed;
        public int id;
        public AdbStream stream;
        public ExecutorService writer;
    }

    public RemoteLabAdbSession(AdbConnection adbConnection, int i, RemoteLabController$$ExternalSyntheticLambda7 remoteLabController$$ExternalSyntheticLambda7, RemoteLabController$$ExternalSyntheticLambda7 remoteLabController$$ExternalSyntheticLambda8, MultiParagraph$$ExternalSyntheticLambda0 multiParagraph$$ExternalSyntheticLambda0) {
        this.adb = adbConnection;
        this.maxData = i;
        this.onSendFrame = remoteLabController$$ExternalSyntheticLambda7;
        this.onEvent = remoteLabController$$ExternalSyntheticLambda8;
        this.onStreamCountChanged = multiParagraph$$ExternalSyntheticLambda0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.closed.compareAndSet(false, true)) {
            ConcurrentHashMap concurrentHashMap = this.streams;
            Collection collectionValues = concurrentHashMap.values();
            collectionValues.getClass();
            List list = CollectionsKt.toList(collectionValues);
            concurrentHashMap.clear();
            this.streamCounter.set(0);
            this.onStreamCountChanged.invoke(0);
            for (Object obj : list) {
                obj.getClass();
                StreamHandle streamHandle = (StreamHandle) obj;
                streamHandle.closed.set(true);
                try {
                    streamHandle.stream.close();
                } catch (Throwable th) {
                    ResultKt.createFailure(th);
                }
                try {
                    streamHandle.writer.shutdownNow();
                } catch (Throwable th2) {
                    ResultKt.createFailure(th2);
                }
            }
            try {
                this.openExecutor.shutdownNow();
            } catch (Throwable th3) {
                ResultKt.createFailure(th3);
            }
            try {
                this.readerPool.shutdownNow();
            } catch (Throwable th4) {
                ResultKt.createFailure(th4);
            }
            try {
                this.adb.close();
            } catch (Throwable th5) {
                ResultKt.createFailure(th5);
            }
        }
    }

    public final void closeHandle(StreamHandle streamHandle, boolean z) {
        AtomicBoolean atomicBoolean = streamHandle.closed;
        int i = streamHandle.id;
        if (atomicBoolean.compareAndSet(false, true)) {
            if (this.streams.remove(Integer.valueOf(i), streamHandle)) {
                int iDecrementAndGet = this.streamCounter.decrementAndGet();
                if (iDecrementAndGet < 0) {
                    iDecrementAndGet = 0;
                }
                this.onStreamCountChanged.invoke(Integer.valueOf(iDecrementAndGet));
            }
            try {
                streamHandle.stream.close();
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
            try {
                streamHandle.writer.shutdownNow();
            } catch (Throwable th2) {
                ResultKt.createFailure(th2);
            }
            if (!z || this.closed.get()) {
                return;
            }
            Regex regex = RemoteLabProtocol.DEEP_LINK_CODE_REGEX;
            this.onSendFrame.invoke(RemoteLabProtocol.encode((byte) 5, i, new byte[0]));
        }
    }
}
