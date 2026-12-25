package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.jvm.functions.Function0;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda150 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ String f$0;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda150(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        String str = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                break;
            case 1:
                break;
            case 2:
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                break;
        }
        return Updater.mutableStateOf$default(str);
    }
}
