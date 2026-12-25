package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda234 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ WorkflowState f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ short f$5;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda234(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                RepairStepSlice repairStepSlice = (RepairStepSlice) this.f$0;
                WorkflowState workflowState = this.f$1;
                Function1 function1 = this.f$2;
                boolean z = this.f$3;
                boolean z2 = this.f$4;
                short s = this.f$5;
                ((Integer) obj2).getClass();
                WorkflowUiKt.ErrorSummary(repairStepSlice, workflowState, function1, z, z2, (Composer) obj, Updater.updateChangedFlags(s | 1));
                break;
            case 1:
                RepairStepSlice repairStepSlice2 = (RepairStepSlice) this.f$0;
                WorkflowState workflowState2 = this.f$1;
                Function1 function2 = this.f$2;
                boolean z3 = this.f$3;
                boolean z4 = this.f$4;
                short s2 = this.f$5;
                ((Integer) obj2).getClass();
                WorkflowUiKt.ErrorSummary(repairStepSlice2, workflowState2, function2, z3, z4, (Composer) obj, Updater.updateChangedFlags(s2 | 1));
                break;
            case 2:
                RepairStepSlice repairStepSlice3 = (RepairStepSlice) this.f$0;
                WorkflowState workflowState3 = this.f$1;
                Function1 function3 = this.f$2;
                boolean z5 = this.f$3;
                boolean z6 = this.f$4;
                short s3 = this.f$5;
                ((Integer) obj2).getClass();
                WorkflowUiKt.ErrorSummary(repairStepSlice3, workflowState3, function3, z5, z6, (Composer) obj, Updater.updateChangedFlags(s3 | 1));
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                RepairStepSlice repairStepSlice4 = (RepairStepSlice) this.f$0;
                WorkflowState workflowState4 = this.f$1;
                Function1 function4 = this.f$2;
                boolean z7 = this.f$3;
                boolean z8 = this.f$4;
                short s4 = this.f$5;
                ((Integer) obj2).getClass();
                WorkflowUiKt.ErrorSummary(repairStepSlice4, workflowState4, function4, z7, z8, (Composer) obj, Updater.updateChangedFlags(s4 | 1));
                break;
            default:
                WorkflowState workflowState5 = this.f$1;
                boolean z9 = this.f$3;
                boolean z10 = this.f$4;
                Function3 function5 = (Function3) this.f$0;
                Function1 function6 = this.f$2;
                short s5 = this.f$5;
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeConnectionFeedbackAndPorts(workflowState5, z9, z10, function5, function6, (Composer) obj, Updater.updateChangedFlags(s5 | 1));
                break;
        }
        return unit;
    }
}
