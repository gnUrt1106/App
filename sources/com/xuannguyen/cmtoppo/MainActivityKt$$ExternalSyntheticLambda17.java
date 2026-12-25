package com.xuannguyen.cmtoppo;

import androidx.compose.runtime.MutableState;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.service.RemoteLabInvite;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainActivityKt$$ExternalSyntheticLambda17 implements Function0 {
    public final /* synthetic */ byte $r8$classId = 1;
    public /* synthetic */ RemoteLabInvite f$0;
    public /* synthetic */ MutableState f$1;

    public /* synthetic */ MainActivityKt$$ExternalSyntheticLambda17(RemoteLabInvite remoteLabInvite, MutableState mutableState) {
        this.f$0 = remoteLabInvite;
        this.f$1 = mutableState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                this.f$1.setValue(this.f$0.sessionId);
                break;
            default:
                this.f$1.setValue(this.f$0.sessionId);
                break;
        }
        return unit;
    }

    public /* synthetic */ MainActivityKt$$ExternalSyntheticLambda17() {
    }
}
