package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda200 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ FlashStepSlice f$0;
    public /* synthetic */ ElapsedTimerSlice f$1;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda200(byte b) {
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
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    WorkflowUiKt.FlashProgress(flashStepSlice, elapsedTimerSlice, null, null, composerImpl, 384, 8);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                WorkflowUiKt.RootWait(this.f$0, this.f$1, (Composer) obj, Updater.updateChangedFlags(1));
                break;
        }
        return unit;
    }
}
