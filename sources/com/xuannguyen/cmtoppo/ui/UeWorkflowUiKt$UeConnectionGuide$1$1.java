package com.xuannguyen.cmtoppo.ui;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UeWorkflowUiKt$UeConnectionGuide$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Function1 $onAction;
    public final /* synthetic */ byte $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UeWorkflowUiKt$UeConnectionGuide$1$1(Function1 function1, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$onAction = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                return new UeWorkflowUiKt$UeConnectionGuide$1$1(this.$onAction, continuation, (byte) 0);
            default:
                return new UeWorkflowUiKt$UeConnectionGuide$1$1(this.$onAction, continuation, (byte) 1);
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
                ((UeWorkflowUiKt$UeConnectionGuide$1$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                break;
            default:
                ((UeWorkflowUiKt$UeConnectionGuide$1$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                break;
        }
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        UiAction.PrepareConnection prepareConnection = UiAction.PrepareConnection.INSTANCE;
        Function1 function1 = this.$onAction;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                function1.invoke(prepareConnection);
                break;
            default:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                function1.invoke(prepareConnection);
                break;
        }
        return unit;
    }
}
