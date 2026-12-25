package com.xuannguyen.cmtoppo.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda394 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Context f$1;
    public /* synthetic */ ServiceReceipt f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                try {
                    this.f$1.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.f$2.ctvApproveUrl)));
                } catch (Throwable th) {
                    ResultKt.createFailure(th);
                }
                break;
            default:
                try {
                    this.f$1.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.f$2.ctvApproveUrl)));
                } catch (Throwable th2) {
                    ResultKt.createFailure(th2);
                }
                break;
        }
        return unit;
        return unit;
    }
}
