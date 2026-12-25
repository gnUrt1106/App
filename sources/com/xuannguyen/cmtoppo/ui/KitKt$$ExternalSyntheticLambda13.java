package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KitKt$$ExternalSyntheticLambda13 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ byte f$2;

    public /* synthetic */ KitKt$$ExternalSyntheticLambda13(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                String str = (String) this.f$0;
                ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.f$1;
                byte b2 = this.f$2;
                ((Integer) obj2).getClass();
                KitKt.MenuGroup(str, composableLambdaImpl, (Composer) obj, Updater.updateChangedFlags(b2 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeNumberedStepRow(this.f$2, (String) this.f$0, (String) this.f$1, (Composer) obj, Updater.updateChangedFlags(7));
                break;
            default:
                WorkflowState workflowState = (WorkflowState) this.f$0;
                Function1 function1 = (Function1) this.f$1;
                byte b3 = this.f$2;
                ((Integer) obj2).getClass();
                WorkflowUiKt.SimPrerequisite(workflowState, function1, (Composer) obj, Updater.updateChangedFlags(b3 | 1));
                break;
        }
        return unit;
    }
}
