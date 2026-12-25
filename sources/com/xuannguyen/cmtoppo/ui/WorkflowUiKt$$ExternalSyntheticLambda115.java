package com.xuannguyen.cmtoppo.ui;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda115 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Function1 f$1;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda115(Function0 function0, Function1 function1, byte b) {
        this.$r8$classId = b;
        this.f$0 = function0;
        this.f$1 = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        UiAction.ChooseRom chooseRom = UiAction.ChooseRom.INSTANCE;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Function0 function0 = this.f$0;
                Function1 function1 = this.f$1;
                function0.invoke();
                function1.invoke(chooseRom);
                break;
            case 1:
                Function0 function2 = this.f$0;
                Function1 function3 = this.f$1;
                function2.invoke();
                function3.invoke(chooseRom);
                break;
            case 2:
                WorkflowUiKt.HelpSheet$run(this.f$0, this.f$1, UiAction.OpenSupport.INSTANCE);
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                WorkflowUiKt.HelpSheet$run(this.f$0, this.f$1, UiAction.OpenTelegramSupport.INSTANCE);
                break;
            case 4:
                WorkflowUiKt.HelpSheet$run(this.f$0, this.f$1, UiAction.SendReport.INSTANCE);
                break;
            case 5:
                WorkflowUiKt.HelpSheet$run(this.f$0, this.f$1, UiAction.RequestSupport.INSTANCE);
                break;
            case 6:
                WorkflowUiKt.HelpSheet$run(this.f$0, this.f$1, UiAction.OpenTutorial.INSTANCE);
                break;
            case 7:
                WorkflowUiKt.HelpSheet$run(this.f$0, this.f$1, UiAction.ShowRecovery.INSTANCE);
                break;
            case 8:
                Function0 function4 = this.f$0;
                Function1 function5 = this.f$1;
                function4.invoke();
                function5.invoke("recover");
                break;
            case 9:
                WorkflowUiKt.HelpSheet$run(this.f$0, this.f$1, UiAction.CopySupport.INSTANCE);
                break;
            case 10:
                WorkflowUiKt.HelpSheet$run(this.f$0, this.f$1, UiAction.ExportLogs.INSTANCE);
                break;
            case 11:
                Function0 function6 = this.f$0;
                Function1 function7 = this.f$1;
                function6.invoke();
                function7.invoke("update");
                break;
            default:
                WorkflowUiKt.HelpSheet$run(this.f$0, this.f$1, UiAction.CheckTemporaryRoot.INSTANCE);
                break;
        }
        return unit;
    }
}
