package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda210 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Journey f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = this.f$0;
                Function1 function1 = this.f$1;
                Function1 function2 = this.f$2;
                Journey journey = this.f$3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    KitKt.LiveRepairTrackerCard(workflowState, function1, function2, journey != Journey.Connection, RepairCardDisplayMode.COLLAPSED_BELOW, false, composerImpl, 24576, 32);
                }
                break;
            default:
                WorkflowState workflowState2 = this.f$0;
                Function1 function3 = this.f$1;
                Function1 function4 = this.f$2;
                Journey journey2 = this.f$3;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    KitKt.LiveRepairTrackerCard(workflowState2, function3, function4, journey2 != Journey.Connection, RepairCardDisplayMode.EXPANDED_TOP, false, composerImpl2, 24576, 32);
                }
                break;
        }
        return unit;
    }
}
