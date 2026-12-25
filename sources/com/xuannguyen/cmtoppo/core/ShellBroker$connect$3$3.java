package com.xuannguyen.cmtoppo.core;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ShellBroker$connect$3$3 extends SuspendLambda implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public boolean label;
    public final /* synthetic */ ShellBroker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ShellBroker$connect$3$3(ShellBroker shellBroker, Continuation continuation, byte b) {
        super(1, continuation);
        this.$r8$classId = b;
        this.this$0 = shellBroker;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        ShellBroker shellBroker = this.this$0;
        Continuation continuation = (Continuation) obj;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return new ShellBroker$connect$3$3(shellBroker, continuation, (byte) 0).invokeSuspend(unit);
            default:
                return new ShellBroker$connect$3$3(shellBroker, continuation, (byte) 1).invokeSuspend(unit);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object value;
        Continuation continuation = null;
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z = this.label;
                if (!z) {
                    ResultKt.throwOnFailure(obj);
                    if (!this.this$0.getReady()) {
                        ShellBroker shellBroker = this.this$0;
                        this.label = true;
                        obj = shellBroker.attach(this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return this.this$0.bridge;
                }
                if (!z) {
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                if (!((Boolean) obj).booleanValue()) {
                    return null;
                }
                return this.this$0.bridge;
            default:
                ShellBroker shellBroker2 = this.this$0;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z2 = this.label;
                if (!z2) {
                    ResultKt.throwOnFailure(obj);
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                    ShellBroker$connect$3$6$1 shellBroker$connect$3$6$1 = new ShellBroker$connect$3$6$1(shellBroker2, continuation, (byte) 0);
                    this.label = true;
                    if (DelayKt.withContext(defaultIoScheduler, shellBroker$connect$3$6$1, this) == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                } else {
                    if (!z2) {
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                StateFlowImpl stateFlowImpl = shellBroker2.setup;
                do {
                    value = stateFlowImpl.getValue();
                } while (!stateFlowImpl.compareAndSet(value, ConnectionSetup.copy$default((ConnectionSetup) value, null, null, false, false, false, 15)));
                return Unit.INSTANCE;
        }
    }
}
