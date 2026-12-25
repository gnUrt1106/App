package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda184 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ DownloadStepSlice f$2;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda184(byte b) {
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
                DownloadStepSlice downloadStepSlice = this.f$2;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                byte b2 = 0;
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, 1 & iIntValue)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    RomProfile romProfile = workflowState.profile;
                    boolean z = workflowState.packageReady;
                    if (romProfile.preparationOnly && z) {
                        composerImpl.startReplaceGroup(2063403585);
                        String strStringResource = DpKt.stringResource(R.string.x10_preparation_complete, composerImpl);
                        WorkflowUiKt$$ExternalSyntheticLambda271 workflowUiKt$$ExternalSyntheticLambda271 = new WorkflowUiKt$$ExternalSyntheticLambda271(b2);
                        workflowUiKt$$ExternalSyntheticLambda271.f$0 = downloadStepSlice;
                        VarHandle.storeStoreFence();
                        KitKt.m680Section8V94_ZQ(strStringResource, 0L, null, null, Thread_jvmKt.rememberComposableLambda(-1635464439, workflowUiKt$$ExternalSyntheticLambda271, composerImpl), composerImpl, 24576, 14);
                        composerImpl.end(false);
                    } else {
                        if (z) {
                            composerImpl.startReplaceGroup(2063412164);
                            WorkflowUiKt.ChecksCard(workflowState, function1, composerImpl, 0);
                        } else {
                            composerImpl.startReplaceGroup(2063413207);
                            WorkflowUiKt.BasicChecksCard(workflowState, downloadStepSlice, function1, composerImpl, 0);
                        }
                        composerImpl.end(false);
                    }
                }
                break;
            default:
                ((Integer) obj2).getClass();
                WorkflowUiKt.BasicChecksCard(this.f$0, this.f$2, this.f$1, (Composer) obj, Updater.updateChangedFlags(1));
                break;
        }
        return unit;
    }
}
