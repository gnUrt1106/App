package com.xuannguyen.cmtoppo.service;

import java.io.InputStream;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Result;
import kotlin.ResultKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UrlConnectionTransportAdapter$UrlConnectionHttpResponse implements HttpResponse {
    public AtomicBoolean closed;
    public int code;
    public HttpsURLConnection conn;

    @Override // com.xuannguyen.cmtoppo.service.HttpResponse
    public final void abort() {
        this.closed.set(true);
        try {
            this.conn.disconnect();
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }

    @Override // com.xuannguyen.cmtoppo.service.HttpResponse
    public final InputStream bodyStream() {
        if (this.code < 400) {
            return this.conn.getInputStream();
        }
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.closed.compareAndSet(false, true)) {
            try {
                if (this.code >= 400) {
                    InputStream err = this.conn.getErrorStream();
                    if (err != null) {
                        err.close();
                    }
                } else {
                    InputStream in = this.conn.getInputStream();
                    if (in != null) {
                        in.close();
                    }
                }
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
            try {
                this.conn.disconnect();
            } catch (Throwable th2) {
                ResultKt.createFailure(th2);
            }
        }
    }

    @Override // com.xuannguyen.cmtoppo.service.HttpResponse
    public final void drainAndClose() {
        Object objCreateFailure;
        Object objCreateFailure2;
        if (this.closed.compareAndSet(false, true)) {
            int i = this.code;
            HttpsURLConnection httpsURLConnection = this.conn;
            if (i >= 400) {
                httpsURLConnection.getClass();
                try {
                    objCreateFailure2 = httpsURLConnection.getErrorStream();
                } catch (Throwable th) {
                    objCreateFailure2 = ResultKt.createFailure(th);
                }
                InputStream inputStream = (InputStream) (objCreateFailure2 instanceof Result.Failure ? null : objCreateFailure2);
                if (inputStream == null || PayloadDelivery.drainBounded(inputStream)) {
                    return;
                }
                try {
                    httpsURLConnection.disconnect();
                    return;
                } catch (Throwable th2) {
                    ResultKt.createFailure(th2);
                    return;
                }
            }
            httpsURLConnection.getClass();
            try {
                objCreateFailure = httpsURLConnection.getInputStream();
            } catch (Throwable th3) {
                objCreateFailure = ResultKt.createFailure(th3);
            }
            InputStream inputStream2 = (InputStream) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
            if (inputStream2 == null || PayloadDelivery.drainBounded(inputStream2)) {
                return;
            }
            try {
                httpsURLConnection.disconnect();
            } catch (Throwable th4) {
                ResultKt.createFailure(th4);
            }
        }
    }

    @Override // com.xuannguyen.cmtoppo.service.HttpResponse
    public final InputStream errorStream() {
        if (this.code >= 400) {
            return this.conn.getErrorStream();
        }
        return null;
    }

    @Override // com.xuannguyen.cmtoppo.service.HttpResponse
    public final int getCode() {
        return this.code;
    }

    @Override // com.xuannguyen.cmtoppo.service.HttpResponse
    public final String header(String str) {
        return this.conn.getHeaderField(str);
    }

    @Override // com.xuannguyen.cmtoppo.service.HttpResponse
    public final boolean isSuccessful() {
        int code = getCode();
        return 200 <= code && code < 300;
    }
}
