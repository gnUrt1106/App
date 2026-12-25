package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.text.KeyboardActionRunner;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda324 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ SoftwareKeyboardController f$1;
    public /* synthetic */ Function1 f$2;

    public /* synthetic */ UeWorkflowUiKt$$ExternalSyntheticLambda324(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = this.f$0;
                SoftwareKeyboardController softwareKeyboardController = this.f$1;
                Function1 function1 = this.f$2;
                ((KeyboardActionRunner) obj).getClass();
                if (!workflowState.connectionBusy && !workflowState.getRunning() && workflowState.getCanPair()) {
                    if (softwareKeyboardController != null) {
                        ((DelegatingSoftwareKeyboardController) softwareKeyboardController).hide();
                    }
                    function1.invoke(UiAction.PairPhone.INSTANCE);
                }
                break;
            default:
                WorkflowState workflowState2 = this.f$0;
                SoftwareKeyboardController softwareKeyboardController2 = this.f$1;
                Function1 function2 = this.f$2;
                ((KeyboardActionRunner) obj).getClass();
                if (!workflowState2.connectionBusy && !workflowState2.getRunning() && workflowState2.getConnectPort() != null) {
                    if (softwareKeyboardController2 != null) {
                        ((DelegatingSoftwareKeyboardController) softwareKeyboardController2).hide();
                    }
                    function2.invoke(UiAction.ConnectPhone.INSTANCE);
                }
                break;
        }
        return unit;
    }
}
