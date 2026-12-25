package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda188 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ FlashStepSlice f$1;
    public /* synthetic */ ElapsedTimerSlice f$2;
    public /* synthetic */ Function1 f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = this.f$0;
                FlashStepSlice flashStepSlice = this.f$1;
                ElapsedTimerSlice elapsedTimerSlice = this.f$2;
                Function1 function1 = this.f$3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    String strStringResource = DpKt.stringResource(R.string.worker_status_check, composerImpl);
                    WorkflowUiKt$$ExternalSyntheticLambda54 workflowUiKt$$ExternalSyntheticLambda54 = new WorkflowUiKt$$ExternalSyntheticLambda54((byte) 7);
                    workflowUiKt$$ExternalSyntheticLambda54.f$0 = workflowState;
                    workflowUiKt$$ExternalSyntheticLambda54.f$1 = flashStepSlice;
                    workflowUiKt$$ExternalSyntheticLambda54.f$3 = elapsedTimerSlice;
                    workflowUiKt$$ExternalSyntheticLambda54.f$2 = function1;
                    VarHandle.storeStoreFence();
                    KitKt.m680Section8V94_ZQ(strStringResource, 0L, null, null, Thread_jvmKt.rememberComposableLambda(-1587722237, workflowUiKt$$ExternalSyntheticLambda54, composerImpl), composerImpl, 24576, 14);
                }
                break;
            default:
                FlashStepSlice flashStepSlice2 = this.f$1;
                ElapsedTimerSlice elapsedTimerSlice2 = this.f$2;
                WorkflowState workflowState2 = this.f$0;
                Function1 function2 = this.f$3;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    if (!flashStepSlice2.profileUsesUeFlowUi) {
                        workflowState2 = null;
                    }
                    WorkflowUiKt.FlashProgress(flashStepSlice2, elapsedTimerSlice2, workflowState2, function2, composerImpl2, 0, 0);
                }
                break;
        }
        return unit;
    }
}
