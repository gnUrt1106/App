package com.xuannguyen.cmtoppo;

import androidx.compose.foundation.relocation.BringIntoViewResponderNode;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.focus.FocusTargetNode$invalidateFocus$1;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.WeakCache;
import androidx.compose.ui.text.TextStyle;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda2;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.lab.RemoteLabPhase;
import com.xuannguyen.cmtoppo.lab.RemoteLabState;
import com.xuannguyen.cmtoppo.ui.JourneyEvent;
import com.xuannguyen.cmtoppo.ui.JourneySnapshot;
import com.xuannguyen.cmtoppo.ui.JourneyStateMachine;
import com.xuannguyen.cmtoppo.ui.UeWorkflowUiKt;
import com.xuannguyen.cmtoppo.ui.UiAction;
import com.xuannguyen.cmtoppo.ui.WorkflowState;
import com.xuannguyen.cmtoppo.ui.WorkflowUiKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainActivityKt$App$8$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Object $autoDismissRemoteLabOnConnected$delegate;
    public /* synthetic */ Object $backgroundAcceptedInviteCode$delegate;
    public final /* synthetic */ Object $deepLinkLabCode$delegate;
    public final /* synthetic */ byte $r8$classId = 1;
    public final /* synthetic */ Object $remoteLabState$delegate;
    public final /* synthetic */ Object $showRemoteLab$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivityKt$App$8$1(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, Continuation continuation) {
        super(2, continuation);
        this.$backgroundAcceptedInviteCode$delegate = mutableState;
        this.$remoteLabState$delegate = mutableState2;
        this.$showRemoteLab$delegate = mutableState3;
        this.$deepLinkLabCode$delegate = mutableState4;
        this.$autoDismissRemoteLabOnConnected$delegate = mutableState5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.$remoteLabState$delegate;
        Object obj3 = this.$autoDismissRemoteLabOnConnected$delegate;
        Object obj4 = this.$deepLinkLabCode$delegate;
        Object obj5 = this.$showRemoteLab$delegate;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return new MainActivityKt$App$8$1((MutableState) this.$backgroundAcceptedInviteCode$delegate, (MutableState) obj2, (MutableState) obj5, (MutableState) obj4, (MutableState) obj3, continuation);
            case 1:
                MainActivityKt$App$8$1 mainActivityKt$App$8$1 = new MainActivityKt$App$8$1((BringIntoViewResponderNode) obj2, (NodeCoordinator) obj5, (FocusTargetNode$invalidateFocus$1) obj4, (JobStore$$ExternalSyntheticLambda2) obj3, continuation);
                mainActivityKt$App$8$1.$backgroundAcceptedInviteCode$delegate = obj;
                return mainActivityKt$App$8$1;
            default:
                return new MainActivityKt$App$8$1((WorkflowState) obj5, (Function1) obj4, (JourneySnapshot) obj3, (MutableState) this.$backgroundAcceptedInviteCode$delegate, (MutableState) obj2, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ((MainActivityKt$App$8$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
            case 1:
                return ((MainActivityKt$App$8$1) create(coroutineScope, continuation)).invokeSuspend(unit);
            default:
                ((MainActivityKt$App$8$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Object obj2 = this.$remoteLabState$delegate;
        Object obj3 = this.$autoDismissRemoteLabOnConnected$delegate;
        Object obj4 = this.$deepLinkLabCode$delegate;
        Object obj5 = this.$showRemoteLab$delegate;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                MutableState mutableState = (MutableState) obj5;
                MutableState mutableState2 = (MutableState) obj2;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                MutableState mutableState3 = (MutableState) this.$backgroundAcceptedInviteCode$delegate;
                String str = (String) mutableState3.getValue();
                if (str != null && !StringsKt.isBlank(str) && ((RemoteLabState) mutableState2.getValue()).phase == RemoteLabPhase.Connected) {
                    mutableState3.setValue(null);
                } else if (str != null && !StringsKt.isBlank(str) && ((RemoteLabState) mutableState2.getValue()).phase == RemoteLabPhase.Error && ((RemoteLabState) mutableState2.getValue()).needsRepairing && !MainActivityKt.App$lambda$36(mutableState)) {
                    ((MutableState) obj4).setValue(str);
                    ((MutableState) obj3).setValue(Boolean.valueOf(true));
                    mutableState3.setValue(null);
                    mutableState.setValue(Boolean.TRUE);
                }
                return unit;
            case 1:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.$backgroundAcceptedInviteCode$delegate;
                BringIntoViewResponderNode bringIntoViewResponderNode = (BringIntoViewResponderNode) obj2;
                Continuation continuation = null;
                DelayKt.launch$default(coroutineScope, null, new MainViewModel$checkWorker$1((Object) bringIntoViewResponderNode, obj5, obj4, continuation, (byte) 11), 3);
                return DelayKt.launch$default(coroutineScope, null, new MainActivityKt$App$3$1((Object) bringIntoViewResponderNode, obj3, continuation, (byte) 6), 3);
            default:
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                WorkflowState workflowState = (WorkflowState) obj5;
                RomProfile romProfile = workflowState.profile;
                if (workflowState.vivoDeepGnssStepAdvanceReady && (UeWorkflowUiKt.isVivoDeepGnssFlow(romProfile) || romProfile.getVivoRfUpgrade())) {
                    MutableState mutableState4 = (MutableState) this.$backgroundAcceptedInviteCode$delegate;
                    TextStyle textStyle = WorkflowUiKt.Tabular;
                    mutableState4.setValue(Boolean.FALSE);
                    ((Function1) obj4).invoke(UiAction.ConsumeVivoDeepGnssAdvance.INSTANCE);
                    WeakCache weakCache = JourneyStateMachine.Saver;
                    JourneyEvent.SyncWorkflow syncWorkflow = new JourneyEvent.SyncWorkflow();
                    syncWorkflow.state = workflowState;
                    ((MutableState) obj2).setValue(JourneyStateMachine.reduce(JourneyStateMachine.reduce((JourneySnapshot) obj3, syncWorkflow), new JourneyEvent.LeaveChoice(workflowState)));
                }
                return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivityKt$App$8$1(BringIntoViewResponderNode bringIntoViewResponderNode, NodeCoordinator nodeCoordinator, FocusTargetNode$invalidateFocus$1 focusTargetNode$invalidateFocus$1, JobStore$$ExternalSyntheticLambda2 jobStore$$ExternalSyntheticLambda2, Continuation continuation) {
        super(2, continuation);
        this.$remoteLabState$delegate = bringIntoViewResponderNode;
        this.$showRemoteLab$delegate = nodeCoordinator;
        this.$deepLinkLabCode$delegate = focusTargetNode$invalidateFocus$1;
        this.$autoDismissRemoteLabOnConnected$delegate = jobStore$$ExternalSyntheticLambda2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivityKt$App$8$1(WorkflowState workflowState, Function1 function1, JourneySnapshot journeySnapshot, MutableState mutableState, MutableState mutableState2, Continuation continuation) {
        super(2, continuation);
        this.$showRemoteLab$delegate = workflowState;
        this.$deepLinkLabCode$delegate = function1;
        this.$autoDismissRemoteLabOnConnected$delegate = journeySnapshot;
        this.$backgroundAcceptedInviteCode$delegate = mutableState;
        this.$remoteLabState$delegate = mutableState2;
    }
}
