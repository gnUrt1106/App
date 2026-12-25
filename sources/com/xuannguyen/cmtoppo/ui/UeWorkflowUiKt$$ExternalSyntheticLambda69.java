package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.core.KeepGate;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.UeReleaseGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda69 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ UeReleaseGroup f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ KeepGate.Result.Hidden f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ Function0 f$6;

    public /* synthetic */ UeWorkflowUiKt$$ExternalSyntheticLambda69(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = this.f$0;
                UeReleaseGroup ueReleaseGroup = this.f$1;
                boolean z = this.f$2;
                boolean z2 = this.f$3;
                KeepGate.Result.Hidden hidden = this.f$4;
                Function0 function0 = this.f$5;
                Function0 function1 = this.f$6;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    UeWorkflowUiKt.UeDataPolicy(workflowState, ueReleaseGroup, z, z2, hidden, function0, function1, composerImpl, 64);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeDataPolicy(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, (Composer) obj, Updater.updateChangedFlags(65));
                break;
        }
        return unit;
    }
}
