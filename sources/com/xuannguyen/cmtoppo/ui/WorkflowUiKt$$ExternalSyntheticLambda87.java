package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.MutableState;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda87 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ MutableState f$1;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda87(Function1 function1, MutableState mutableState) {
        this.$r8$classId = (byte) 2;
        this.f$0 = function1;
        this.f$1 = mutableState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Function1 function1 = this.f$0;
                this.f$1.setValue(Boolean.FALSE);
                function1.invoke(UiAction.Reboot.INSTANCE);
                break;
            case 1:
                this.f$0.invoke((String) this.f$1.getValue());
                break;
            case 2:
                Function1 function2 = this.f$0;
                this.f$1.setValue(Boolean.FALSE);
                function2.invoke(UiAction.CancelConnection.INSTANCE);
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                Function1 function3 = this.f$0;
                this.f$1.setValue(Boolean.FALSE);
                function3.invoke(UiAction.CheckTemporaryRoot.INSTANCE);
                break;
            case 4:
                Function1 function4 = this.f$0;
                this.f$1.setValue(Boolean.FALSE);
                function4.invoke(UiAction.CleanupSnapshot.INSTANCE);
                break;
            default:
                Function1 function5 = this.f$0;
                this.f$1.setValue(Boolean.FALSE);
                function5.invoke(UiAction.ResetPendingOta.INSTANCE);
                break;
        }
        return unit;
    }
}
