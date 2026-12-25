package com.xuannguyen.cmtoppo;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.service.HttpRequest;
import com.xuannguyen.cmtoppo.service.HttpResponse;
import com.xuannguyen.cmtoppo.service.PayloadDelivery;
import com.xuannguyen.cmtoppo.service.ServiceClient;
import java.net.URLEncoder;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$paymentOrderMonitor$2$1$res$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $etag;
    public final /* synthetic */ String $orderId;
    public final /* synthetic */ short $timeoutMs;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MainViewModel$paymentOrderMonitor$2$1$res$1(MainViewModel mainViewModel, String str, String str2, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mainViewModel;
        this.$orderId = str;
        this.$etag = str2;
        this.$timeoutMs = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MainViewModel$paymentOrderMonitor$2$1$res$1(this.this$0, this.$orderId, this.$etag, this.$timeoutMs, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainViewModel$paymentOrderMonitor$2$1$res$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ResultKt.throwOnFailure(obj);
        ServiceClient serviceClient = this.this$0.getServiceClient();
        serviceClient.getClass();
        String str = this.$orderId;
        str.getClass();
        String str2 = this.$etag;
        str2.getClass();
        boolean z = false;
        if (StringsKt__StringsJVMKt.startsWith(BuildConfig.SERVICE_URL, "https://", false) && ErrorCode$EnumUnboxingLocalUtility.m726m("[a-f0-9-]{36}", str)) {
            short s = this.$timeoutMs;
            String strM = ObjectListKt$$ExternalSyntheticOutline0.m("?timeout=", UnsignedKt.coerceIn((int) s, 1000, 20000), str2.length() > 0 ? ObjectListKt$$ExternalSyntheticOutline0.m("&etag=", URLEncoder.encode(str2, "UTF-8")) : "");
            String str3 = StringsKt.trimEnd(BuildConfig.SERVICE_URL, '/') + "/api/cmt/orders/" + str + "/wait" + strM;
            try {
                HttpResponse httpResponseExecute = serviceClient.transportFor(str3).execute(new HttpRequest(str3, "GET", null, null, 10000, s + 6000, 1180));
                try {
                    if (!httpResponseExecute.isSuccessful()) {
                        httpResponseExecute.drainAndClose();
                        httpResponseExecute.close();
                        return null;
                    }
                    byte[] boundedBytes$default = PayloadDelivery.readBoundedBytes$default(httpResponseExecute, 4096, null, 6);
                    if (boundedBytes$default == null) {
                        httpResponseExecute.close();
                        return null;
                    }
                    JSONObject jSONObject = new JSONObject(new String(boundedBytes$default, Charsets.UTF_8));
                    String strOptString = jSONObject.optString("etag");
                    strOptString.getClass();
                    if (StringsKt.isBlank(strOptString)) {
                        strOptString = null;
                    }
                    if (strOptString == null) {
                        httpResponseExecute.close();
                        return null;
                    }
                    if (str2.length() > 0 && !str2.equals(strOptString)) {
                        z = true;
                    }
                    Pair pair = new Pair(strOptString, Boolean.valueOf(jSONObject.optBoolean("changed", z)));
                    httpResponseExecute.close();
                    return pair;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ResultKt.closeFinally(httpResponseExecute, th);
                        throw th2;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
