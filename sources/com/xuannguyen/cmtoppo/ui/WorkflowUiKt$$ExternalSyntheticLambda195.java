package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda195 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ FlashStepSlice f$0;
    public /* synthetic */ WorkflowState f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                FlashStepSlice flashStepSlice = this.f$0;
                WorkflowState workflowState = this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    WorkflowUiKt.SessionSummary(flashStepSlice, WorkflowUiKt.profileTitle(workflowState.profile, composerImpl), true, composerImpl, 384);
                }
                break;
            default:
                FlashStepSlice flashStepSlice2 = this.f$0;
                WorkflowState workflowState2 = this.f$1;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    WorkflowUiKt.SessionSummary(flashStepSlice2, WorkflowUiKt.profileTitle(workflowState2.profile, composerImpl2), false, composerImpl2, 384);
                }
                break;
        }
        return unit;
    }
}
