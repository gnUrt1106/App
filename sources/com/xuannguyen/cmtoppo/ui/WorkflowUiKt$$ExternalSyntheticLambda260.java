package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda260 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ FlashStepSlice f$0;
    public /* synthetic */ ElapsedTimerSlice f$1;
    public /* synthetic */ WorkflowState f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ short f$4;
    public /* synthetic */ byte f$5;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda260(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                FlashStepSlice flashStepSlice = this.f$0;
                ElapsedTimerSlice elapsedTimerSlice = this.f$1;
                WorkflowState workflowState = this.f$2;
                Function1 function1 = this.f$3;
                short s = this.f$4;
                byte b2 = this.f$5;
                ((Integer) obj2).getClass();
                WorkflowUiKt.FlashProgress(flashStepSlice, elapsedTimerSlice, workflowState, function1, (Composer) obj, Updater.updateChangedFlags(s | 1), b2);
                break;
            case 1:
                FlashStepSlice flashStepSlice2 = this.f$0;
                ElapsedTimerSlice elapsedTimerSlice2 = this.f$1;
                WorkflowState workflowState2 = this.f$2;
                Function1 function2 = this.f$3;
                short s2 = this.f$4;
                byte b3 = this.f$5;
                ((Integer) obj2).getClass();
                WorkflowUiKt.FlashProgress(flashStepSlice2, elapsedTimerSlice2, workflowState2, function2, (Composer) obj, Updater.updateChangedFlags(s2 | 1), b3);
                break;
            case 2:
                FlashStepSlice flashStepSlice3 = this.f$0;
                ElapsedTimerSlice elapsedTimerSlice3 = this.f$1;
                WorkflowState workflowState3 = this.f$2;
                Function1 function3 = this.f$3;
                short s3 = this.f$4;
                byte b4 = this.f$5;
                ((Integer) obj2).getClass();
                WorkflowUiKt.FlashProgress(flashStepSlice3, elapsedTimerSlice3, workflowState3, function3, (Composer) obj, Updater.updateChangedFlags(s3 | 1), b4);
                break;
            default:
                FlashStepSlice flashStepSlice4 = this.f$0;
                ElapsedTimerSlice elapsedTimerSlice4 = this.f$1;
                WorkflowState workflowState4 = this.f$2;
                Function1 function4 = this.f$3;
                short s4 = this.f$4;
                byte b5 = this.f$5;
                ((Integer) obj2).getClass();
                WorkflowUiKt.FlashProgress(flashStepSlice4, elapsedTimerSlice4, workflowState4, function4, (Composer) obj, Updater.updateChangedFlags(s4 | 1), b5);
                break;
        }
        return unit;
    }
}
