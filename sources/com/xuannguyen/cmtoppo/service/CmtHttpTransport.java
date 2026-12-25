package com.xuannguyen.cmtoppo.service;

import androidx.compose.ui.draw.DrawResult;
import com.xuannguyen.cmtoppo.UiTextKt;
import com.xuannguyen.cmtoppo.core.RootLog$$ExternalSyntheticLambda0;
import com.xuannguyen.cmtoppo.ui.KitKt$$ExternalSyntheticLambda0;
import com.xuannguyen.cmtoppo.ui.WorkflowUiKt$$ExternalSyntheticLambda16;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.net.URL;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.internal.Util;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.StreamResetException;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class CmtHttpTransport {
    public static final OkHttpTransportAdapter sharedOkHttp;

    static {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.connectionPool = new ConnectionPool(8);
        builder.protocols(UnsignedKt.listOf((Object[]) new Protocol[]{Protocol.HTTP_2, Protocol.HTTP_1_1}));
        builder.followRedirects = false;
        builder.followSslRedirects = false;
        builder.retryOnConnectionFailure = false;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        builder.connectTimeout = Util.checkDuration(15000L, timeUnit);
        builder.readTimeout = Util.checkDuration(30000L, timeUnit);
        builder.writeTimeout = Util.checkDuration(30000L, timeUnit);
        sharedOkHttp = new OkHttpTransportAdapter(builder.build());
    }

    public static Object executeWithRetry$app$default(WorkflowUiKt$$ExternalSyntheticLambda16 workflowUiKt$$ExternalSyntheticLambda16, ConnectionPool connectionPool, KitKt$$ExternalSyntheticLambda0 kitKt$$ExternalSyntheticLambda0) throws IOException {
        long j;
        long j2;
        int i;
        HttpResponse httpResponse;
        Throwable th;
        long jCoerceIn;
        Set set = ArraysKt.toSet(new Integer[]{429, 502, 503, 504});
        CmtHttpTransport$executeWithRetry$1 cmtHttpTransport$executeWithRetry$1 = CmtHttpTransport$executeWithRetry$1.INSTANCE;
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        threadLocalRandomCurrent.getClass();
        int i2 = 0;
        boolean z = false;
        while (true) {
            try {
                HttpRequest httpRequestCopy$default = (HttpRequest) workflowUiKt$$ExternalSyntheticLambda16.invoke();
                if (z) {
                    httpRequestCopy$default = HttpRequest.copy$default(httpRequestCopy$default);
                }
                j2 = 0;
                try {
                    try {
                        HttpResponse httpResponseExecute = connectionPool.execute(httpRequestCopy$default);
                        try {
                            if (!set.contains(Integer.valueOf(httpResponseExecute.getCode()))) {
                                httpResponse = httpResponseExecute;
                                j = 15000;
                                try {
                                    Object objInvoke = kitKt$$ExternalSyntheticLambda0.invoke(httpResponse);
                                    httpResponse.close();
                                    return objInvoke;
                                } catch (Throwable th2) {
                                    th = th2;
                                    th = th;
                                    throw th;
                                }
                            }
                            try {
                                Long retryAfterMs$default = PayloadDelivery.parseRetryAfterMs$default(httpResponseExecute.header("Retry-After"));
                                httpResponseExecute.drainAndClose();
                                int i3 = i2 + 1;
                                if (i3 >= 3) {
                                    httpResponseExecute = httpResponseExecute;
                                    j = 15000;
                                    TransientHttpException transientHttpException = new TransientHttpException("HTTP " + httpResponseExecute.getCode());
                                    transientHttpException.retryAfterMs = retryAfterMs$default;
                                    VarHandle.storeStoreFence();
                                    throw transientHttpException;
                                }
                                if (retryAfterMs$default != null) {
                                    try {
                                        jCoerceIn = UnsignedKt.coerceIn(retryAfterMs$default.longValue(), 0L, 30000L);
                                        j = 15000;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        httpResponse = httpResponseExecute;
                                        j = 15000;
                                        throw th;
                                    }
                                } else {
                                    try {
                                        j = 15000;
                                        jCoerceIn = PayloadDelivery.fullJitterDelayMs(i2, 600L, 15000L, threadLocalRandomCurrent, Math.min(300L, 250L));
                                    } catch (Throwable th4) {
                                        th = th4;
                                        j = 15000;
                                        th = th;
                                        httpResponse = httpResponseExecute;
                                        throw th;
                                    }
                                }
                                if (jCoerceIn > 0) {
                                    try {
                                        cmtHttpTransport$executeWithRetry$1.invoke(Long.valueOf(jCoerceIn));
                                    } catch (Throwable th5) {
                                        th = th5;
                                        th = th;
                                        httpResponse = httpResponseExecute;
                                        throw th;
                                    }
                                }
                                try {
                                    httpResponseExecute.close();
                                    i2 = i3;
                                } catch (IOException e) {
                                    e = e;
                                    i2 = i3;
                                    if ((e instanceof StreamResetException) || (e instanceof ConnectionShutdownException)) {
                                        z = true;
                                    }
                                    if ((e instanceof TransientHttpException) || !UiTextKt.isTransientNetworkError(e) || (i = i2 + 1) >= 3) {
                                        throw e;
                                    }
                                    long jFullJitterDelayMs = PayloadDelivery.fullJitterDelayMs(i2, 600L, j, threadLocalRandomCurrent, Math.min(300L, 250L));
                                    if (jFullJitterDelayMs > j2) {
                                        cmtHttpTransport$executeWithRetry$1.invoke(Long.valueOf(jFullJitterDelayMs));
                                    }
                                    i2 = i;
                                }
                                th = th5;
                            } catch (Throwable th6) {
                                th = th6;
                            }
                            th = th;
                            httpResponse = httpResponseExecute;
                            try {
                                throw th;
                            } catch (Throwable th7) {
                                ResultKt.closeFinally(httpResponse, th);
                                throw th7;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            httpResponse = httpResponseExecute;
                            j = 15000;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        j = 15000;
                    }
                } catch (IOException e3) {
                    e = e3;
                }
            } catch (IOException e4) {
                e = e4;
                j = 15000;
                j2 = 0;
            }
        }
    }

    public static HttpTransport resolveForUrl$app(String str) {
        Object objCreateFailure;
        try {
            objCreateFailure = new URL(str);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = null;
        }
        URL url = (URL) objCreateFailure;
        if (url == null || !StringsKt__StringsJVMKt.equals(url.getProtocol(), "https") || url.getDefaultPort() == 443) {
            return sharedOkHttp;
        }
        RootLog$$ExternalSyntheticLambda0 rootLog$$ExternalSyntheticLambda0 = new RootLog$$ExternalSyntheticLambda0((byte) 28);
        DrawResult drawResult = new DrawResult();
        drawResult.block = rootLog$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        return drawResult;
    }
}
