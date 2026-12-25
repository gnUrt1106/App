package com.xuannguyen.cmtoppo.core;

import com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda3;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.concurrent.CountDownLatch;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.sequences.ConstrainedOnceSequence;
import kotlin.text.Charsets;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class CommandOutput extends Thread {
    public static final /* synthetic */ int $r8$clinit = 0;
    public String completionToken;
    public volatile Exception failure;
    public CountDownLatch frameDone;
    public InputStream input;
    public int limit;
    public StringBuilder output;

    public final String result() throws Exception {
        String string;
        if (isAlive()) {
            Util$$ExternalSyntheticLambda2.m$1("Chưa đọc xong kết quả lệnh; không tự chạy lại.");
            return null;
        }
        Exception exc = this.failure;
        if (exc != null) {
            throw exc;
        }
        synchronized (this.output) {
            string = this.output.toString();
        }
        return string;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            try {
                String str = this.completionToken;
                InputStream inputStream = this.input;
                if (str != null) {
                    try {
                        ExistingRoot existingRoot = ExistingRoot.INSTANCE;
                        String reply$app = ExistingRoot.readReply$app(inputStream, "\nCMT_BEGIN_" + str + "\n", "\nCMT_END_" + this.completionToken + ":", new MainViewModel$$ExternalSyntheticLambda3((byte) 17));
                        synchronized (this.output) {
                            this.output.append(reply$app);
                        }
                        this.frameDone.countDown();
                        try {
                            do {
                            } while (inputStream.read(new byte[1024]) >= 0);
                        } catch (Throwable th) {
                            ResultKt.createFailure(th);
                        }
                        inputStream.close();
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            ResultKt.closeFinally(inputStream, th2);
                            throw th3;
                        }
                    }
                } else {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192);
                    try {
                        for (String str2 : (ConstrainedOnceSequence) UnsignedKt.lineSequence(bufferedReader)) {
                            synchronized (this.output) {
                                if (this.output.length() < this.limit) {
                                    StringBuilder sb = this.output;
                                    sb.append(str2);
                                    sb.append('\n');
                                }
                            }
                        }
                        bufferedReader.close();
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            ResultKt.closeFinally(bufferedReader, th4);
                            throw th5;
                        }
                    }
                }
            } catch (Throwable th6) {
                this.frameDone.countDown();
                throw th6;
            }
        } catch (Exception e) {
            this.failure = e;
        }
        this.frameDone.countDown();
    }
}
