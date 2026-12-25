package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.MutableState;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.UeReleaseGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda41 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ UeReleaseGroup f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ WorkflowState f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ MutableState f$4;

    public /* synthetic */ UeWorkflowUiKt$$ExternalSyntheticLambda41(MutableState mutableState, UeReleaseGroup ueReleaseGroup, WorkflowState workflowState, Function1 function1, Function1 function2) {
        this.$r8$classId = (byte) 0;
        this.f$0 = ueReleaseGroup;
        this.f$1 = function1;
        this.f$2 = workflowState;
        this.f$3 = function2;
        this.f$4 = mutableState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                UeReleaseGroup ueReleaseGroup = this.f$0;
                Function1 function1 = this.f$1;
                WorkflowState workflowState = this.f$2;
                Function1 function2 = this.f$3;
                MutableState mutableState = this.f$4;
                if (!ueReleaseGroup.getPrimary().isVivoDeviceNoticeFamily() && (ueReleaseGroup.getCanWipe() || !(ueReleaseGroup.getPrimary().getVivoRegionSwitch() || ueReleaseGroup.getPrimary().getVivoSm31Stage2() || ueReleaseGroup.getPrimary().getVivoRfUpgrade() || ueReleaseGroup.getPrimary().getVivoPreloadStage2() || ueReleaseGroup.getPrimary().getVivoCnCamera() || ueReleaseGroup.getPrimary().getVivoZaloAudio() || ueReleaseGroup.getPrimary().getVivoDeviceNotice()))) {
                    mutableState.setValue(ueReleaseGroup.key);
                } else {
                    RomProfile romProfile = ueReleaseGroup.keepProfile;
                    if (romProfile != null) {
                        function1.invoke(romProfile);
                        if (romProfile.optionalWipe && workflowState.wipe) {
                            function2.invoke(Boolean.FALSE);
                        }
                    }
                }
                break;
            case 1:
                UeReleaseGroup ueReleaseGroup2 = this.f$0;
                Function1 function3 = this.f$1;
                WorkflowState workflowState2 = this.f$2;
                Function1 function4 = this.f$3;
                MutableState mutableState2 = this.f$4;
                RomProfile romProfile2 = ueReleaseGroup2.keepProfile;
                mutableState2.setValue(null);
                if (romProfile2 != null) {
                    function3.invoke(romProfile2);
                    if (romProfile2.optionalWipe && workflowState2.wipe) {
                        function4.invoke(Boolean.FALSE);
                    }
                }
                break;
            default:
                UeReleaseGroup ueReleaseGroup3 = this.f$0;
                Function1 function5 = this.f$1;
                WorkflowState workflowState3 = this.f$2;
                Function1 function6 = this.f$3;
                MutableState mutableState3 = this.f$4;
                RomProfile romProfile3 = ueReleaseGroup3.wipeProfile;
                mutableState3.setValue(null);
                if (romProfile3 != null) {
                    function5.invoke(romProfile3);
                    if (romProfile3.optionalWipe && !workflowState3.wipe) {
                        function6.invoke(Boolean.TRUE);
                    }
                }
                break;
        }
        return unit;
    }
}
