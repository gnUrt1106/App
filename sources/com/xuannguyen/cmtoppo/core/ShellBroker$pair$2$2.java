package com.xuannguyen.cmtoppo.core;

import androidx.compose.runtime.DerivedSnapshotState$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ShellBroker$pair$2$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $code;
    public final /* synthetic */ Ref$ObjectRef $pairing;
    public final /* synthetic */ int $port;
    public boolean label;
    public final /* synthetic */ ShellBroker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShellBroker$pair$2$2(ShellBroker shellBroker, int i, String str, Ref$ObjectRef ref$ObjectRef, Continuation continuation) {
        super(2, continuation);
        this.this$0 = shellBroker;
        this.$port = i;
        this.$code = str;
        this.$pairing = ref$ObjectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShellBroker$pair$2$2(this.this$0, this.$port, this.$code, this.$pairing, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShellBroker$pair$2$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        boolean z = this.label;
        if (!z) {
            ResultKt.throwOnFailure(obj);
            DerivedSnapshotState$$ExternalSyntheticLambda0 derivedSnapshotState$$ExternalSyntheticLambda0 = new DerivedSnapshotState$$ExternalSyntheticLambda0((byte) 4);
            derivedSnapshotState$$ExternalSyntheticLambda0.f$3 = this.$port;
            derivedSnapshotState$$ExternalSyntheticLambda0.f$0 = this.$code;
            ShellBroker shellBroker = this.this$0;
            derivedSnapshotState$$ExternalSyntheticLambda0.f$1 = shellBroker;
            derivedSnapshotState$$ExternalSyntheticLambda0.f$2 = this.$pairing;
            VarHandle.storeStoreFence();
            this.label = true;
            AtomicInteger atomicInteger = ShellBroker.workerSeq;
            if (shellBroker.io(derivedSnapshotState$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (!z) {
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
