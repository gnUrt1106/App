package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda109 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ short f$3;
    public /* synthetic */ byte f$4;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda109(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = (WorkflowState) this.f$0;
                Function1 function1 = (Function1) this.f$1;
                boolean z = this.f$2;
                short s = this.f$3;
                ((Integer) obj2).getClass();
                WorkflowUiKt.AppUpdatePanel(Updater.updateChangedFlags(s | 1), this.f$4, (Composer) obj, workflowState, function1, z);
                break;
            default:
                String str = (String) this.f$0;
                String str2 = (String) this.f$1;
                boolean z2 = this.f$2;
                short s2 = this.f$3;
                byte b2 = this.f$4;
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeCopyChip(str, str2, z2, (Composer) obj, Updater.updateChangedFlags(s2 | 1), b2);
                break;
        }
        return unit;
    }
}
