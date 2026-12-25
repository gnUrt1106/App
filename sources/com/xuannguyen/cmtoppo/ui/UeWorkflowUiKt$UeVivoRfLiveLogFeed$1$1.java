package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.ScrollState;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UeWorkflowUiKt$UeVivoRfLiveLogFeed$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ ScrollState $scrollState;
    public boolean label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UeWorkflowUiKt$UeVivoRfLiveLogFeed$1$1(ScrollState scrollState, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$scrollState = scrollState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                return new UeWorkflowUiKt$UeVivoRfLiveLogFeed$1$1(this.$scrollState, continuation, (byte) 0);
            default:
                return new UeWorkflowUiKt$UeVivoRfLiveLogFeed$1$1(this.$scrollState, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                break;
        }
        return ((UeWorkflowUiKt$UeVivoRfLiveLogFeed$1$1) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        ScrollState scrollState = this.$scrollState;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z = this.label;
                if (!z) {
                    ResultKt.throwOnFailure(obj);
                    int intValue = scrollState._maxValueState.getIntValue();
                    int current = scrollState.getValue();
                    if (intValue - current > 200 && current != 0) {
                        return unit;
                    }
                    this.label = true;
                    return ScrollState.animateScrollTo$default(scrollState, intValue, this) == coroutineSingletons ? coroutineSingletons : unit;
                }
                if (z) {
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z2 = this.label;
                if (!z2) {
                    ResultKt.throwOnFailure(obj);
                    int intValue2 = scrollState._maxValueState.getIntValue();
                    int current2 = scrollState.getValue();
                    if (intValue2 - current2 > 200 && current2 != 0) {
                        return unit;
                    }
                    this.label = true;
                    return ScrollState.animateScrollTo$default(scrollState, intValue2, this) == coroutineSingletons2 ? coroutineSingletons2 : unit;
                }
                if (z2) {
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
