package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda245 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda245(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = this.f$0;
                Function1 function1 = this.f$1;
                int i = this.f$2;
                ((Integer) obj2).intValue();
                WorkflowUiKt.CompletionCard(workflowState, function1, (Composer) obj, Updater.updateChangedFlags(i | 1));
                break;
            case 1:
                WorkflowState workflowState2 = this.f$0;
                Function1 function2 = this.f$1;
                int i2 = this.f$2;
                ((Integer) obj2).intValue();
                UeWorkflowUiKt.UeOtherExecutorCard(workflowState2, function2, (Composer) obj, Updater.updateChangedFlags(i2 | 1));
                break;
            case 2:
                WorkflowState workflowState3 = this.f$0;
                Function1 function3 = this.f$1;
                int i3 = this.f$2;
                ((Integer) obj2).intValue();
                UeWorkflowUiKt.UeCompletionCard(workflowState3, function3, (Composer) obj, Updater.updateChangedFlags(i3 | 1));
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                WorkflowState workflowState4 = this.f$0;
                Function1 function4 = this.f$1;
                int i4 = this.f$2;
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeVivoRfAiSummaryCard(workflowState4, function4, (Composer) obj, Updater.updateChangedFlags(i4 | 1));
                break;
            case 4:
                WorkflowState workflowState5 = this.f$0;
                Function1 function5 = this.f$1;
                int i5 = this.f$2;
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeVivoCnCameraActiveCard(workflowState5, function5, (Composer) obj, Updater.updateChangedFlags(i5 | 1));
                break;
            case 5:
                WorkflowState workflowState6 = this.f$0;
                Function1 function6 = this.f$1;
                int i6 = this.f$2;
                ((Integer) obj2).intValue();
                WorkflowUiKt.CompletionCard(workflowState6, function6, (Composer) obj, Updater.updateChangedFlags(i6 | 1));
                break;
            case 6:
                WorkflowState workflowState7 = this.f$0;
                Function1 function7 = this.f$1;
                int i7 = this.f$2;
                ((Integer) obj2).intValue();
                WorkflowUiKt.CompletionCard(workflowState7, function7, (Composer) obj, Updater.updateChangedFlags(i7 | 1));
                break;
            case 7:
                WorkflowState workflowState8 = this.f$0;
                Function1 function8 = this.f$1;
                int i8 = this.f$2;
                ((Integer) obj2).intValue();
                WorkflowUiKt.CompletionCard(workflowState8, function8, (Composer) obj, Updater.updateChangedFlags(i8 | 1));
                break;
            case 8:
                WorkflowState workflowState9 = this.f$0;
                Function1 function9 = this.f$1;
                int i9 = this.f$2;
                ((Integer) obj2).intValue();
                WorkflowUiKt.CompletionCard(workflowState9, function9, (Composer) obj, Updater.updateChangedFlags(i9 | 1));
                break;
            case 9:
                WorkflowState workflowState10 = this.f$0;
                Function1 function10 = this.f$1;
                int i10 = this.f$2;
                ((Integer) obj2).intValue();
                WorkflowUiKt.CompletionCard(workflowState10, function10, (Composer) obj, Updater.updateChangedFlags(i10 | 1));
                break;
            case 10:
                WorkflowState workflowState11 = this.f$0;
                Function1 function11 = this.f$1;
                int i11 = this.f$2;
                ((Integer) obj2).intValue();
                WorkflowUiKt.CompletionCard(workflowState11, function11, (Composer) obj, Updater.updateChangedFlags(i11 | 1));
                break;
            default:
                WorkflowState workflowState12 = this.f$0;
                Function1 function12 = this.f$1;
                int i12 = this.f$2;
                ((Integer) obj2).intValue();
                WorkflowUiKt.CompletionCard(workflowState12, function12, (Composer) obj, Updater.updateChangedFlags(i12 | 1));
                break;
        }
        return unit;
    }
}
