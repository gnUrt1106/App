package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda192 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function1 f$2;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda192(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = this.f$0;
                boolean z = this.f$1;
                Function1 function1 = this.f$2;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    boolean zChanged = composerImpl.changed(function1);
                    Object objRememberedValue = composerImpl.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                        obj3 = objRememberedValue;
                        WorkflowUiKt$$ExternalSyntheticLambda19 workflowUiKt$$ExternalSyntheticLambda19 = new WorkflowUiKt$$ExternalSyntheticLambda19((byte) 11);
                        workflowUiKt$$ExternalSyntheticLambda19.f$0 = function1;
                        VarHandle.storeStoreFence();
                        composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda19);
                        obj3 = workflowUiKt$$ExternalSyntheticLambda19;
                    }
                    obj3 = objRememberedValue;
                    UeWorkflowUiKt.UeConfirmInstallCard(workflowState, z, (Function1) obj3, composerImpl, 0);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeConfirmInstallCard(this.f$0, this.f$1, this.f$2, (Composer) obj, Updater.updateChangedFlags(1));
                break;
        }
        return unit;
    }
}
