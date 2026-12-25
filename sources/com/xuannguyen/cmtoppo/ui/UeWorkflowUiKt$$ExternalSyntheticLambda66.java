package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda66 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ int f$3;

    public /* synthetic */ UeWorkflowUiKt$$ExternalSyntheticLambda66(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = this.f$0;
                boolean z = this.f$1;
                Function1 function1 = this.f$2;
                int i = this.f$3;
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeDeviceAndChecksCard(workflowState, z, function1, (Composer) obj, Updater.updateChangedFlags(i | 1));
                break;
            default:
                WorkflowState workflowState2 = this.f$0;
                boolean z2 = this.f$1;
                Function1 function2 = this.f$2;
                int i2 = this.f$3;
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeVivoGnssReleaseCard(workflowState2, z2, function2, (Composer) obj, Updater.updateChangedFlags(i2 | 1));
                break;
        }
        return unit;
    }
}
