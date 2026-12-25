package com.xuannguyen.cmtoppo.ui;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda242 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ String f$1;

    public /* synthetic */ UeWorkflowUiKt$$ExternalSyntheticLambda242(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                this.f$0.invoke(this.f$1);
                break;
            case 1:
                this.f$0.invoke(this.f$1);
                break;
            case 2:
                this.f$0.invoke(!StringsKt.isBlank(this.f$1) ? UiAction.ContactTicket.INSTANCE : UiAction.OpenSupport.INSTANCE);
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                this.f$0.invoke(this.f$1);
                break;
            default:
                this.f$0.invoke(this.f$1);
                break;
        }
        return unit;
    }
}
