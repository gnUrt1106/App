package com.xuannguyen.cmtoppo.ui;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda225 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Function3 f$0;
    public /* synthetic */ WorkflowState f$1;

    public /* synthetic */ UeWorkflowUiKt$$ExternalSyntheticLambda225(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Function3 function3 = this.f$0;
                WorkflowState workflowState = this.f$1;
                String str = (String) obj;
                str.getClass();
                function3.invoke(str, workflowState.pairingPortInput, workflowState.connectPortInput);
                break;
            case 1:
                Function3 function4 = this.f$0;
                WorkflowState workflowState2 = this.f$1;
                String str2 = (String) obj;
                str2.getClass();
                function4.invoke(workflowState2.connectionCode, str2, workflowState2.connectPortInput);
                break;
            default:
                Function3 function5 = this.f$0;
                WorkflowState workflowState3 = this.f$1;
                String str3 = (String) obj;
                str3.getClass();
                function5.invoke(workflowState3.connectionCode, workflowState3.pairingPortInput, str3);
                break;
        }
        return unit;
    }
}
