package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.text.TextStyle;
import androidx.lifecycle.Lifecycle;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.util.Map;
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
public final class UeWorkflowUiKt$UeChooseScreen$3$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Function1 $onAction;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ MutableState $showCmtHistoryConnectSheet$delegate;
    public final /* synthetic */ WorkflowState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UeWorkflowUiKt$UeChooseScreen$3$1(WorkflowState workflowState, Function1 function1, MutableState mutableState, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$state = workflowState;
        this.$onAction = function1;
        this.$showCmtHistoryConnectSheet$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                return new UeWorkflowUiKt$UeChooseScreen$3$1(this.$state, this.$onAction, this.$showCmtHistoryConnectSheet$delegate, continuation, (byte) 0);
            default:
                return new UeWorkflowUiKt$UeChooseScreen$3$1(this.$state, this.$onAction, this.$showCmtHistoryConnectSheet$delegate, continuation, (byte) 1);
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
                ((UeWorkflowUiKt$UeChooseScreen$3$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                break;
            default:
                ((UeWorkflowUiKt$UeChooseScreen$3$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                break;
        }
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Function1 function1 = this.$onAction;
        MutableState mutableState = this.$showCmtHistoryConnectSheet$delegate;
        WorkflowState workflowState = this.$state;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                VivoRfHistoryEligibility vivoRfHistoryEligibility = workflowState.vivoRfHistoryEligibility;
                if (vivoRfHistoryEligibility == VivoRfHistoryEligibility.Eligible || vivoRfHistoryEligibility == VivoRfHistoryEligibility.Ineligible) {
                    Map map = UeWorkflowUiKt.VN_CARRIER_VOLTE_SMS_MAP;
                    mutableState.setValue(Boolean.FALSE);
                } else {
                    Map map2 = UeWorkflowUiKt.VN_CARRIER_VOLTE_SMS_MAP;
                    if (((Boolean) mutableState.getValue()).booleanValue() && workflowState.connectionReady && vivoRfHistoryEligibility == VivoRfHistoryEligibility.Unknown) {
                        function1.invoke(UiAction.CheckVivoRfHistory.INSTANCE);
                    }
                }
                break;
            default:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                if (workflowState.reportContactPending && ((!StringsKt.isBlank(workflowState.reportCode) || workflowState.ticket != null) && !workflowState.getRunning() && !workflowState.rootBusy)) {
                    TextStyle textStyle = WorkflowUiKt.Tabular;
                    if (((Lifecycle.State) mutableState.getValue()) == Lifecycle.State.RESUMED) {
                        function1.invoke(UiAction.OpenReportSupport.INSTANCE);
                    }
                }
                break;
        }
        return unit;
    }
}
