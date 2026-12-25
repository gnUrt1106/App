package com.xuannguyen.cmtoppo.lab;

import android.content.Context;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.runtime.MutableState;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabUiKt$$ExternalSyntheticLambda24 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Context f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ MutableState f$2;
    public /* synthetic */ ManagedActivityResultLauncher f$3;
    public /* synthetic */ MutableState f$4;
    public /* synthetic */ MutableState f$5;

    public /* synthetic */ RemoteLabUiKt$$ExternalSyntheticLambda24(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Exception {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                RemoteLabUiKt.RemoteSupportScreen$launchNotificationPairFlow(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5);
                break;
            default:
                RemoteLabUiKt.RemoteSupportScreen$launchNotificationPairFlow(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5);
                break;
        }
        return unit;
    }
}
