package com.xuannguyen.cmtoppo.service;

import com.devsync.app.R;
import com.xuannguyen.cmtoppo.UiTextKt;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.jvm.functions.Function0;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceClient$postOnce$2$bytes$1 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public static final ServiceClient$postOnce$2$bytes$1 INSTANCE$1 = new ServiceClient$postOnce$2$bytes$1(1);
    public static final ServiceClient$postOnce$2$bytes$1 INSTANCE$2 = new ServiceClient$postOnce$2$bytes$1(2);
    public static final ServiceClient$postOnce$2$bytes$1 INSTANCE$3 = new ServiceClient$postOnce$2$bytes$1(3);
    public static final ServiceClient$postOnce$2$bytes$1 INSTANCE$4 = new ServiceClient$postOnce$2$bytes$1(4);
    public static final ServiceClient$postOnce$2$bytes$1 INSTANCE = new ServiceClient$postOnce$2$bytes$1(0);
    public static final ServiceClient$postOnce$2$bytes$1 INSTANCE$5 = new ServiceClient$postOnce$2$bytes$1(5);
    public static final ServiceClient$postOnce$2$bytes$1 INSTANCE$6 = new ServiceClient$postOnce$2$bytes$1(6);
    public static final ServiceClient$postOnce$2$bytes$1 INSTANCE$7 = new ServiceClient$postOnce$2$bytes$1(7);

    public /* synthetic */ ServiceClient$postOnce$2$bytes$1(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                UiTextKt.failText(R.string.error_server_large, new Object[0]);
                throw null;
            case 1:
                throw new IllegalStateException("RF_ELIGIBILITY_TOO_LARGE");
            case 2:
                UiTextKt.failText(R.string.error_server_large, new Object[0]);
                throw null;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                throw new IllegalStateException("VERIFIED_BOMS_TOO_LARGE");
            case 4:
                throw new IllegalStateException("RF_DIAG_RESP_TOO_LARGE");
            case 5:
                UiTextKt.failText(R.string.error_server_large, new Object[0]);
                throw null;
            case 6:
                throw new IllegalStateException("Runtime catalog exceeds the download limit");
            default:
                UiTextKt.failText(R.string.error_server_large, new Object[0]);
                throw null;
        }
    }
}
