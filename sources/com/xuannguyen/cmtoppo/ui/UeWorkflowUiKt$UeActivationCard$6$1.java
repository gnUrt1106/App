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
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UeWorkflowUiKt$UeActivationCard$6$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Function1 $onQrFailed;
    public boolean $qrMissing;
    public final /* synthetic */ byte $r8$classId = 1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UeWorkflowUiKt$UeActivationCard$6$1(Function1 function1, boolean z, Continuation continuation) {
        super(2, continuation);
        this.$onQrFailed = function1;
        this.$qrMissing = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Function1 function1 = this.$onQrFailed;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return new UeWorkflowUiKt$UeActivationCard$6$1(function1, this.$qrMissing, continuation);
            default:
                return new UeWorkflowUiKt$UeActivationCard$6$1(function1, continuation);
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
                ((UeWorkflowUiKt$UeActivationCard$6$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
            default:
                return ((UeWorkflowUiKt$UeActivationCard$6$1) create(coroutineScope, continuation)).invokeSuspend(unit);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Function1 function1 = this.$onQrFailed;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                function1.invoke(Boolean.valueOf(this.$qrMissing));
                return unit;
            default:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z = this.$qrMissing;
                if (!z) {
                    ResultKt.throwOnFailure(obj);
                    this.$qrMissing = true;
                    return function1.invoke(this) == coroutineSingletons2 ? coroutineSingletons2 : unit;
                }
                if (z) {
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UeWorkflowUiKt$UeActivationCard$6$1(Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.$onQrFailed = function1;
    }
}
