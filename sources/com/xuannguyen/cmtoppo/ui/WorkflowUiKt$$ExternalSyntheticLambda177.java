package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda177 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ WorkflowState f$1;
    public /* synthetic */ Function3 f$2;
    public /* synthetic */ Function1 f$3;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda177(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = this.f$1;
                Function3 function3 = this.f$2;
                Function1 function1 = this.f$3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    composerImpl.startReplaceGroup(1878464019);
                    UeWorkflowUiKt.UeConnectionGuide(0, composerImpl, workflowState, function1, function3);
                    composerImpl.end(false);
                }
                break;
            case 1:
                WorkflowState workflowState2 = this.f$1;
                Function1 function2 = this.f$3;
                Function3 function4 = this.f$2;
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeRebootGuideCard(Updater.updateChangedFlags(1), (Composer) obj, workflowState2, function2, function4);
                break;
            case 2:
                WorkflowState workflowState3 = this.f$1;
                Function3 function5 = this.f$2;
                Function1 function6 = this.f$3;
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeConnectionGuide(Updater.updateChangedFlags(1), (Composer) obj, workflowState3, function6, function5);
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                WorkflowState workflowState4 = this.f$1;
                Function3 function7 = this.f$2;
                Function1 function8 = this.f$3;
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeConnectionGuide(Updater.updateChangedFlags(1), (Composer) obj, workflowState4, function8, function7);
                break;
            case 4:
                WorkflowState workflowState5 = this.f$1;
                Function3 function9 = this.f$2;
                Function1 function10 = this.f$3;
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeConnectionGuide(Updater.updateChangedFlags(1), (Composer) obj, workflowState5, function10, function9);
                break;
            case 5:
                WorkflowState workflowState6 = this.f$1;
                Function3 function11 = this.f$2;
                Function1 function12 = this.f$3;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    composerImpl2.startReplaceGroup(795797539);
                    UeWorkflowUiKt.UeConnectionGuide(0, composerImpl2, workflowState6, function12, function11);
                    composerImpl2.end(false);
                }
                break;
            case 6:
                WorkflowState workflowState7 = this.f$1;
                Function1 function13 = this.f$3;
                Function3 function14 = this.f$2;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (!composerImpl3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    composerImpl3.startReplaceGroup(-2062806134);
                    UeWorkflowUiKt.UeRebootGuideCard(0, composerImpl3, workflowState7, function13, function14);
                    composerImpl3.end(false);
                }
                break;
            default:
                WorkflowState workflowState8 = this.f$1;
                Function3 function15 = this.f$2;
                Function1 function16 = this.f$3;
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl4 = (ComposerImpl) composer4;
                if (!composerImpl4.shouldExecute((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    composerImpl4.startReplaceGroup(-1830633043);
                    UeWorkflowUiKt.UeConnectionGuide(0, composerImpl4, workflowState8, function16, function15);
                    composerImpl4.end(false);
                }
                break;
        }
        return unit;
    }
}
