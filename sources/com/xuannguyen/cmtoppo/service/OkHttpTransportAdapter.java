package com.xuannguyen.cmtoppo.service;

import java.io.File;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UnsignedKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class OkHttpTransportAdapter implements HttpTransport {
    public static final CacheControl NO_STORE_CACHE_CONTROL = new CacheControl(true, true, -1, -1, false, false, false, -1, -1, false, false, false, null);
    public volatile OkHttpClient baseClient;
    public volatile File cacheDirectory;
    public final Object cacheLock = new Object();

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class OkHttpHttpResponse implements HttpResponse {
        public RealCall call;
        public AtomicBoolean closed;
        public int code;
        public Response response;

        @Override // com.xuannguyen.cmtoppo.service.HttpResponse
        public final void abort() {
            try {
                this.call.cancel();
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
            close();
        }

        @Override // com.xuannguyen.cmtoppo.service.HttpResponse
        public final InputStream bodyStream() {
            ResponseBody responseBody;
            if (this.code >= 400 || (responseBody = this.response.body) == null) {
                return null;
            }
            return responseBody.source().inputStream();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.closed.compareAndSet(false, true)) {
                try {
                    this.response.close();
                } catch (Throwable th) {
                    ResultKt.createFailure(th);
                }
            }
        }

        @Override // com.xuannguyen.cmtoppo.service.HttpResponse
        public final void drainAndClose() {
            Response response = this.response;
            if (this.closed.compareAndSet(false, true)) {
                try {
                    ResponseBody responseBody = response.body;
                    InputStream inputStream = responseBody != null ? responseBody.source().inputStream() : null;
                    if (inputStream == null) {
                        break;
                    }
                    byte[] bArr = new byte[2048];
                    int i = 16384;
                    while (i > 0) {
                        int i2 = inputStream.read(bArr, 0, Math.min(2048, i));
                        if (i2 < 0) {
                            break;
                        } else {
                            i -= i2;
                        }
                    }
                } catch (Throwable th) {
                    ResultKt.createFailure(th);
                    break;
                }
                try {
                    response.close();
                } catch (Throwable th2) {
                    ResultKt.createFailure(th2);
                }
            }
        }

        @Override // com.xuannguyen.cmtoppo.service.HttpResponse
        public final InputStream errorStream() {
            ResponseBody responseBody;
            if (this.code < 400 || (responseBody = this.response.body) == null) {
                return null;
            }
            return responseBody.source().inputStream();
        }

        @Override // com.xuannguyen.cmtoppo.service.HttpResponse
        public final int getCode() {
            return this.code;
        }

        @Override // com.xuannguyen.cmtoppo.service.HttpResponse
        public final String header(String str) {
            return Response.header$default(str, this.response);
        }

        @Override // com.xuannguyen.cmtoppo.service.HttpResponse
        public final boolean isSuccessful() {
            int code = getCode();
            return 200 <= code && code < 300;
        }
    }

    public OkHttpTransportAdapter(OkHttpClient okHttpClient) {
        this.baseClient = okHttpClient;
    }

    @Override // com.xuannguyen.cmtoppo.service.HttpTransport
    public final HttpResponse execute(HttpRequest httpRequest) {
        Object next;
        httpRequest.getClass();
        OkHttpClient okHttpClientBuild = this.baseClient;
        boolean z = httpRequest.isolateConnection;
        if (z || httpRequest.connectTimeoutMs != okHttpClientBuild.connectTimeoutMillis || httpRequest.readTimeoutMs != okHttpClientBuild.readTimeoutMillis || httpRequest.writeTimeoutMs != okHttpClientBuild.writeTimeoutMillis || okHttpClientBuild.followRedirects) {
            OkHttpClient.Builder builderNewBuilder = okHttpClientBuild.newBuilder();
            long j = httpRequest.connectTimeoutMs;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            timeUnit.getClass();
            builderNewBuilder.connectTimeout = Util.checkDuration(j, timeUnit);
            long j2 = httpRequest.readTimeoutMs;
            timeUnit.getClass();
            builderNewBuilder.readTimeout = Util.checkDuration(j2, timeUnit);
            builderNewBuilder.writeTimeout = Util.checkDuration(httpRequest.writeTimeoutMs, timeUnit);
            builderNewBuilder.followRedirects = false;
            builderNewBuilder.followSslRedirects = false;
            if (z) {
                builderNewBuilder.protocols(UnsignedKt.listOf(Protocol.HTTP_1_1));
            }
            okHttpClientBuild = builderNewBuilder.build();
        }
        Request.Builder builder = new Request.Builder((byte) 0);
        builder.url(httpRequest.url);
        for (Map.Entry entry : httpRequest.headers.entrySet()) {
            builder.header((String) entry.getKey(), (String) entry.getValue());
        }
        if (httpRequest.isolateConnection) {
            builder.header("Connection", "close");
        }
        CacheControl cacheControl = NO_STORE_CACHE_CONTROL;
        cacheControl.getClass();
        String string = cacheControl.toString();
        if (string.length() == 0) {
            ((Headers.Builder) builder.headers).removeAll("Cache-Control");
        } else {
            builder.header("Cache-Control", string);
        }
        String upperCase = httpRequest.method.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        MediaType mediaType = null;
        if (upperCase.equals("GET") || upperCase.equals("HEAD")) {
            builder.method(upperCase, null);
        } else {
            String str = httpRequest.contentType;
            if (str == null) {
                Iterator it = httpRequest.headers.entrySet().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!StringsKt__StringsJVMKt.equals((String) ((Map.Entry) next).getKey(), "Content-Type"));
                Map.Entry entry2 = (Map.Entry) next;
                str = entry2 != null ? (String) entry2.getValue() : null;
            }
            byte[] bArr = httpRequest.body;
            if (bArr == null) {
                bArr = new byte[0];
            }
            if (str != null) {
                Pattern pattern = MediaType.TYPE_SUBTYPE;
                try {
                    mediaType = TuplesKt.get(str);
                } catch (IllegalArgumentException unused) {
                }
            }
            int length = bArr.length;
            Util.checkOffsetAndCount(bArr.length, 0L, length);
            StatusLine statusLine = new StatusLine((byte) 7);
            statusLine.protocol = mediaType;
            statusLine.code = length;
            statusLine.message = bArr;
            VarHandle.storeStoreFence();
            builder.method(upperCase, statusLine);
        }
        RealCall realCall = new RealCall(okHttpClientBuild, builder.build(), false);
        Response responseExecute = realCall.execute();
        OkHttpHttpResponse okHttpHttpResponse = new OkHttpHttpResponse();
        okHttpHttpResponse.call = realCall;
        okHttpHttpResponse.response = responseExecute;
        okHttpHttpResponse.closed = new AtomicBoolean(false);
        okHttpHttpResponse.code = responseExecute.code;
        VarHandle.storeStoreFence();
        return okHttpHttpResponse;
    }
}
