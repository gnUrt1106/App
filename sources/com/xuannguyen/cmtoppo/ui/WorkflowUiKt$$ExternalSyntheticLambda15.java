package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.MutableState;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda15 implements Function0 {
    public final /* synthetic */ byte $r8$classId = 1;
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ MutableState f$3;
    public /* synthetic */ MutableState f$4;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda15(MutableState mutableState, MutableState mutableState2, WorkflowState workflowState, Function1 function1) {
        this.f$0 = workflowState;
        this.f$1 = function1;
        this.f$3 = mutableState;
        this.f$4 = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = this.f$0;
                Function1 function1 = this.f$1;
                MutableState mutableState = this.f$3;
                MutableState mutableState2 = this.f$4;
                RomProfile romProfile = workflowState.profile;
                String str = (String) mutableState.getValue();
                romProfile.getClass();
                str.getClass();
                if (ArraysKt.toSet(new String[]{"stage2_sm31", "stage2_preload"}).contains(romProfile.getVivoPostRebootOtaNotice()) && !str.equals(romProfile.hash)) {
                    mutableState2.setValue(Boolean.TRUE);
                } else {
                    function1.invoke(new JourneyEvent.LeaveChoice(workflowState));
                }
                break;
            default:
                WorkflowState workflowState2 = this.f$0;
                Function1 function2 = this.f$1;
                MutableState mutableState3 = this.f$3;
                MutableState mutableState4 = this.f$4;
                mutableState3.setValue(workflowState2.profile.hash);
                mutableState4.setValue(Boolean.FALSE);
                function2.invoke(new JourneyEvent.LeaveChoice(workflowState2));
                break;
        }
        return unit;
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda15() {
    }
}
