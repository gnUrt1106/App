package com.xuannguyen.cmtoppo.ui;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda17 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ WorkflowState f$1;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda17(byte b, WorkflowState workflowState, Function1 function1) {
        this.$r8$classId = b;
        this.f$0 = function1;
        this.f$1 = workflowState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        UiAction.Check check = UiAction.Check.INSTANCE;
        UiAction.Start start = UiAction.Start.INSTANCE;
        Object obj = UiAction.ProbeRoot.INSTANCE;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Function1 function1 = this.f$0;
                WorkflowState workflowState = this.f$1;
                JourneyEvent.AcceptBasics acceptBasics = new JourneyEvent.AcceptBasics();
                acceptBasics.state = workflowState;
                VarHandle.storeStoreFence();
                function1.invoke(acceptBasics);
                break;
            case 1:
                WorkflowState workflowState2 = this.f$1;
                Function1 function2 = this.f$0;
                if (workflowState2.getCanResume()) {
                    function2.invoke(start);
                } else if (!workflowState2.getCanProbe()) {
                    function2.invoke(check);
                } else {
                    function2.invoke(obj);
                }
                break;
            case 2:
                WorkflowState workflowState3 = this.f$1;
                Function1 function3 = this.f$0;
                if (workflowState3.getCanResume()) {
                    function3.invoke(start);
                } else if (!workflowState3.getCanProbe()) {
                    function3.invoke(check);
                } else {
                    function3.invoke(obj);
                }
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                WorkflowState workflowState4 = this.f$1;
                Function1 function4 = this.f$0;
                if (workflowState4.getCanResume()) {
                    function4.invoke(start);
                } else if (!workflowState4.getCanProbe()) {
                    function4.invoke(check);
                } else {
                    function4.invoke(obj);
                }
                break;
            case 4:
                WorkflowState workflowState5 = this.f$1;
                Function1 function5 = this.f$0;
                if (workflowState5.getCanResume()) {
                    function5.invoke(start);
                } else if (!workflowState5.getCanProbe()) {
                    function5.invoke(check);
                } else {
                    function5.invoke(obj);
                }
                break;
            case 5:
                this.f$0.invoke(Boolean.valueOf(!this.f$1.reversibleFlow.getZaloAudioRevert()));
                break;
            case 6:
                this.f$0.invoke(new UiAction.SetVivoGnssIsolateCarGps(!this.f$1.vivoGnssIsolateCarGps));
                break;
            case 7:
                Function1 function6 = this.f$0;
                boolean z = !this.f$1.vivoGnssColdReset;
                UiAction.SetVivoGnssColdReset setVivoGnssColdReset = new UiAction.SetVivoGnssColdReset();
                setVivoGnssColdReset.enabled = z;
                VarHandle.storeStoreFence();
                function6.invoke(setVivoGnssColdReset);
                break;
            case 8:
                Function1 function7 = this.f$0;
                boolean z2 = !this.f$1.vivoGnssDeepRevert;
                UiAction.SetVivoGnssDeepRevert setVivoGnssDeepRevert = new UiAction.SetVivoGnssDeepRevert();
                setVivoGnssDeepRevert.revert = z2;
                VarHandle.storeStoreFence();
                function7.invoke(setVivoGnssDeepRevert);
                break;
            case 9:
                this.f$0.invoke(this.f$1.connectionReady ? UiAction.CleanTemporaryRoot.INSTANCE : UiAction.CheckTemporaryRoot.INSTANCE);
                break;
            case 10:
                this.f$0.invoke(new UiAction.SetVivoGnssIsolateCarGps(!this.f$1.vivoGnssIsolateCarGps));
                break;
            case 11:
                this.f$0.invoke(new JourneyEvent.OpenConnectionForChoice(this.f$1));
                break;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                this.f$0.invoke(new JourneyEvent.DismissConnectionOnly(this.f$1));
                break;
            case 13:
                Function1 function8 = this.f$0;
                WorkflowState workflowState6 = this.f$1;
                JourneyEvent.NavigateBack navigateBack = new JourneyEvent.NavigateBack();
                navigateBack.state = workflowState6;
                VarHandle.storeStoreFence();
                function8.invoke(navigateBack);
                break;
            case 14:
                Function1 function9 = this.f$0;
                WorkflowState workflowState7 = this.f$1;
                JourneyEvent.NavigateBack navigateBack2 = new JourneyEvent.NavigateBack();
                navigateBack2.state = workflowState7;
                VarHandle.storeStoreFence();
                function9.invoke(navigateBack2);
                break;
            case 15:
                Function1 function10 = this.f$0;
                if (!this.f$1.profile.copiesDevice) {
                    obj = UiAction.ChooseRom.INSTANCE;
                }
                function10.invoke(obj);
                break;
            default:
                Function1 function11 = this.f$0;
                WorkflowState workflowState8 = this.f$1;
                JourneyEvent.ToggleAdvancedOptions toggleAdvancedOptions = new JourneyEvent.ToggleAdvancedOptions();
                toggleAdvancedOptions.state = workflowState8;
                VarHandle.storeStoreFence();
                function11.invoke(toggleAdvancedOptions);
                break;
        }
        return unit;
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda17(byte b) {
        this.$r8$classId = b;
    }
}
