package com.xuannguyen.cmtoppo.lab;

import android.content.Context;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabUiKt$$ExternalSyntheticLambda27 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ String f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ MutableState f$10;
    public /* synthetic */ SoftwareKeyboardController f$2;
    public /* synthetic */ Integer f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ ManagedActivityResultLauncher f$5;
    public /* synthetic */ MutableState f$6;
    public /* synthetic */ MutableState f$7;
    public /* synthetic */ MutableState f$8;
    public /* synthetic */ MutableState f$9;

    public /* synthetic */ RemoteLabUiKt$$ExternalSyntheticLambda27(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Exception {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                RemoteLabUiKt.RemoteSupportScreen$startSupportSession(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, this.f$10);
                break;
            default:
                String str = this.f$0;
                Context context = this.f$1;
                SoftwareKeyboardController softwareKeyboardController = this.f$2;
                Integer num = this.f$3;
                String str2 = this.f$4;
                ManagedActivityResultLauncher managedActivityResultLauncher = this.f$5;
                MutableState mutableState = this.f$6;
                MutableState mutableState2 = this.f$7;
                MutableState mutableState3 = this.f$8;
                MutableState mutableState4 = this.f$9;
                MutableState mutableState5 = this.f$10;
                if (str != null) {
                    RemoteLabUiKt.RemoteSupportScreen$startSupportSession(str, context, softwareKeyboardController, num, str2, managedActivityResultLauncher, mutableState, mutableState2, mutableState3, mutableState4, mutableState5);
                }
                break;
        }
        return unit;
    }
}
