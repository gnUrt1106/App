package com.xuannguyen.cmtoppo;

import android.view.View;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.lab.RemoteLabState;
import com.xuannguyen.cmtoppo.service.HttpRequest;
import com.xuannguyen.cmtoppo.service.HttpResponse;
import com.xuannguyen.cmtoppo.service.OffersCatalogFetch;
import com.xuannguyen.cmtoppo.service.PayloadDelivery;
import com.xuannguyen.cmtoppo.service.ServiceClient;
import com.xuannguyen.cmtoppo.service.TransientHttpException;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainActivityKt$$ExternalSyntheticLambda8 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ Object f$4;
    public /* synthetic */ Object f$5;

    public /* synthetic */ MainActivityKt$$ExternalSyntheticLambda8(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IOException {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                View view = (View) this.f$0;
                boolean z = this.f$1;
                MainViewModel mainViewModel = (MainViewModel) this.f$2;
                view.setKeepScreenOn(z || mainViewModel.getRootBusy() || mainViewModel.getVivoRfAiDiagRunning() || ((Boolean) mainViewModel.vivoRfQuickRecheckRunning$delegate.getValue()).booleanValue() || mainViewModel.getScreen() == Screen.Flash || mainViewModel.getConnectionReady() || MainActivityKt.App$lambda$36((MutableState) this.f$3) || ((RemoteLabState) ((MutableState) this.f$4).getValue()).getActive() || ((Boolean) ((State) this.f$5).getValue()).booleanValue());
                return Unit.INSTANCE;
            default:
                ServiceClient serviceClient = (ServiceClient) this.f$0;
                String str = (String) this.f$2;
                Map map = (Map) this.f$3;
                String str2 = (String) this.f$4;
                boolean z2 = this.f$1;
                MainViewModel$$ExternalSyntheticLambda8 mainViewModel$$ExternalSyntheticLambda8 = (MainViewModel$$ExternalSyntheticLambda8) this.f$5;
                HttpResponse httpResponseExecute = serviceClient.transportFor(str).execute(new HttpRequest(str, "GET", map, null, 15000, 20000, 1176));
                try {
                    int code = httpResponseExecute.getCode();
                    if (code == 304) {
                        httpResponseExecute.drainAndClose();
                        String strHeader = httpResponseExecute.header("ETag");
                        if (strHeader != null) {
                            str2 = strHeader;
                        }
                        OffersCatalogFetch offersCatalogFetch = new OffersCatalogFetch(null, str2, true);
                        httpResponseExecute.close();
                        return offersCatalogFetch;
                    }
                    if (code == 429 || code == 502 || code == 503 || code == 504 || (520 <= code && code < 531)) {
                        Long retryAfterMs$default = PayloadDelivery.parseRetryAfterMs$default(httpResponseExecute.header("Retry-After"));
                        httpResponseExecute.drainAndClose();
                        TransientHttpException transientHttpException = new TransientHttpException("Catalog HTTP " + code);
                        transientHttpException.retryAfterMs = retryAfterMs$default;
                        VarHandle.storeStoreFence();
                        throw transientHttpException;
                    }
                    if (200 > code || code >= 300) {
                        httpResponseExecute.drainAndClose();
                        UiTextKt.failText(R.string.catalog_failed, new Object[0]);
                        throw null;
                    }
                    byte[] boundedBytes$default = PayloadDelivery.readBoundedBytes$default(httpResponseExecute, z2 ? 131072 : 65536, null, 6);
                    if (boundedBytes$default == null) {
                        UiTextKt.failText(R.string.catalog_failed, new Object[0]);
                        throw null;
                    }
                    OffersCatalogFetch offersCatalogFetch2 = new OffersCatalogFetch(PayloadDelivery.parseCatalog(new JSONObject((String) mainViewModel$$ExternalSyntheticLambda8.invoke(new String(boundedBytes$default, Charsets.UTF_8)))), httpResponseExecute.header("ETag"), false);
                    httpResponseExecute.close();
                    return offersCatalogFetch2;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ResultKt.closeFinally(httpResponseExecute, th);
                        throw th2;
                    }
                }
        }
    }
}
