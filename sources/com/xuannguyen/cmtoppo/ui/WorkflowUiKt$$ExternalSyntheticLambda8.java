package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Updater;
import androidx.compose.ui.platform.WeakCache;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda8 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ WorkflowState f$0;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda8(WorkflowState workflowState) {
        this.$r8$classId = (byte) 0;
        this.f$0 = workflowState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        WorkflowState workflowState = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WeakCache weakCache = JourneyStateMachine.Saver;
                JourneySnapshot journeySnapshot = new JourneySnapshot(false, false, false, false, null, false, 0, false, null, null, null, false, 0, false, false, false, Journey.Choose, "", "", "", "", "", "", "");
                JourneyEvent.SyncWorkflow syncWorkflow = new JourneyEvent.SyncWorkflow();
                syncWorkflow.state = workflowState;
                VarHandle.storeStoreFence();
                return Updater.mutableStateOf$default(JourneyStateMachine.reduce(journeySnapshot, syncWorkflow));
            case 1:
                return Updater.mutableStateOf$default(Boolean.valueOf(workflowState.connectionCode.length() > 0));
            default:
                return Updater.mutableStateOf$default(Boolean.valueOf(workflowState.vivoRfFollowUpBusy));
        }
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda8(byte b) {
        this.$r8$classId = b;
    }
}
