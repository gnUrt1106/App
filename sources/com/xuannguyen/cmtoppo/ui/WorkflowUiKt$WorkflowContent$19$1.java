package com.xuannguyen.cmtoppo.ui;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class WorkflowUiKt$WorkflowContent$19$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Function1 $onAction;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ WorkflowState $state;
    public final /* synthetic */ Journey $step;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ WorkflowUiKt$WorkflowContent$19$1(Journey journey, WorkflowState workflowState, Function1 function1, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$step = journey;
        this.$state = workflowState;
        this.$onAction = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                return new WorkflowUiKt$WorkflowContent$19$1(this.$step, this.$state, this.$onAction, continuation, (byte) 0);
            case 1:
                return new WorkflowUiKt$WorkflowContent$19$1(this.$step, this.$state, this.$onAction, continuation, (byte) 1);
            default:
                return new WorkflowUiKt$WorkflowContent$19$1(this.$step, this.$state, this.$onAction, continuation, (byte) 2);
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
                ((WorkflowUiKt$WorkflowContent$19$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                break;
            case 1:
                ((WorkflowUiKt$WorkflowContent$19$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                break;
            default:
                ((WorkflowUiKt$WorkflowContent$19$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                break;
        }
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.$r8$classId;
        UiAction.PrepareDevicePackage prepareDevicePackage = UiAction.PrepareDevicePackage.INSTANCE;
        Unit unit = Unit.INSTANCE;
        Function1 function1 = this.$onAction;
        WorkflowState workflowState = this.$state;
        Journey journey = this.$step;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                if (journey == Journey.Check) {
                    if ((workflowState.packageReady ? workflowState.checks : workflowState.basicChecks).isEmpty() && !workflowState.getRunning() && !workflowState.checking) {
                        function1.invoke(UiAction.Check.INSTANCE);
                    }
                }
                break;
            case 1:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                if (journey == Journey.Download && workflowState.getEffectiveLocalPreparation() && !workflowState.packageReady && !workflowState.getRunning()) {
                    function1.invoke(prepareDevicePackage);
                }
                break;
            default:
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                List list = JourneyKt.ueSteps;
                journey.getClass();
                if (journey == Journey.Activate && workflowState.profile.getSuperSync() && workflowState.getEffectiveLocalPreparation() && ((StringsKt.isBlank(workflowState.sessionId) || !workflowState.packageReady) && workflowState.connectionReady && workflowState.supported && !workflowState.getRunning())) {
                    function1.invoke(prepareDevicePackage);
                }
                break;
        }
        return unit;
    }
}
