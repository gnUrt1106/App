package com.xuannguyen.cmtoppo.core;

import com.xuannguyen.cmtoppo.MainActivityKt$App$2$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.StateFlowImpl;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ShellBroker$discover$1$4 extends SuspendLambda implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public boolean label;
    public final /* synthetic */ ShellBroker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ShellBroker$discover$1$4(ShellBroker shellBroker, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.this$0 = shellBroker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        ShellBroker shellBroker = this.this$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return new ShellBroker$discover$1$4(shellBroker, continuation, (byte) 0);
            default:
                return new ShellBroker$discover$1$4(shellBroker, continuation, (byte) 1);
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
        return ((ShellBroker$discover$1$4) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object value;
        ConnectionSetup connectionSetup;
        byte b = this.$r8$classId;
        ShellBroker shellBroker = this.this$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z = this.label;
                if (!z) {
                    ResultKt.throwOnFailure(obj);
                    this.label = true;
                    if (DelayKt.delay(15000L, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (!z) {
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                StateFlowImpl stateFlowImpl = shellBroker.setup;
                do {
                    value = stateFlowImpl.getValue();
                    connectionSetup = (ConnectionSetup) value;
                } while (!stateFlowImpl.compareAndSet(value, ConnectionSetup.copy$default(connectionSetup, null, null, false, connectionSetup.pairingPort == null || connectionSetup.connectPort == null, false, 19)));
                return Unit.INSTANCE;
            default:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z2 = this.label;
                if (z2) {
                    if (z2) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                MainActivityKt$App$2$1 mainActivityKt$App$2$1 = new MainActivityKt$App$2$1(shellBroker, null);
                this.label = true;
                Object objCoroutineScope = DelayKt.coroutineScope(mainActivityKt$App$2$1, this);
                return objCoroutineScope == coroutineSingletons2 ? coroutineSingletons2 : objCoroutineScope;
        }
    }
}
