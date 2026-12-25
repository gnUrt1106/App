package com.xuannguyen.cmtoppo.lab;

import android.content.Context;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.runtime.MutableState;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabUiKt$$ExternalSyntheticLambda23 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Context f$0;
    public /* synthetic */ ManagedActivityResultLauncher f$1;
    public /* synthetic */ MutableState f$2;
    public /* synthetic */ MutableState f$3;

    public /* synthetic */ RemoteLabUiKt$$ExternalSyntheticLambda23(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Exception {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                RemoteLabUiKt.RemoteSupportScreen$requestMissingPermissions(this.f$0, this.f$1, this.f$2, this.f$3, true);
                break;
            default:
                RemoteLabUiKt.RemoteSupportScreen$requestMissingPermissions(this.f$0, this.f$1, this.f$2, this.f$3, true);
                break;
        }
        return unit;
    }
}
