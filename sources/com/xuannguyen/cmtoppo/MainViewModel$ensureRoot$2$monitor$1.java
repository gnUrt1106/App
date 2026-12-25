package com.xuannguyen.cmtoppo;

import android.os.SystemClock;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$ensureRoot$2$monitor$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ File $j;
    public final /* synthetic */ Ref$ObjectRef $lastOutput;
    public final /* synthetic */ AtomicBoolean $readingPayloadRef;
    public final /* synthetic */ AtomicLong $requestedAtRef;
    public final /* synthetic */ Ref$ObjectRef $service;
    public final /* synthetic */ long $started;
    public /* synthetic */ Object L$0;
    public boolean label;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$ensureRoot$2$monitor$1(long j, MainViewModel mainViewModel, File file, AtomicLong atomicLong, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, AtomicBoolean atomicBoolean, Continuation continuation) {
        super(2, continuation);
        this.$started = j;
        this.this$0 = mainViewModel;
        this.$j = file;
        this.$requestedAtRef = atomicLong;
        this.$service = ref$ObjectRef;
        this.$lastOutput = ref$ObjectRef2;
        this.$readingPayloadRef = atomicBoolean;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MainViewModel$ensureRoot$2$monitor$1 mainViewModel$ensureRoot$2$monitor$1 = new MainViewModel$ensureRoot$2$monitor$1(this.$started, this.this$0, this.$j, this.$requestedAtRef, this.$service, this.$lastOutput, this.$readingPayloadRef, continuation);
        mainViewModel$ensureRoot$2$monitor$1.L$0 = obj;
        return mainViewModel$ensureRoot$2$monitor$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainViewModel$ensureRoot$2$monitor$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        boolean z = this.label;
        if (z && !z) {
            Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        while (DelayKt.isActive(coroutineScope)) {
            long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.$started) / 1000;
            MainViewModel$importRom$2$2$$ExternalSyntheticLambda6 mainViewModel$importRom$2$2$$ExternalSyntheticLambda6 = new MainViewModel$importRom$2$2$$ExternalSyntheticLambda6((byte) 1);
            MainViewModel mainViewModel = this.this$0;
            mainViewModel$importRom$2$2$$ExternalSyntheticLambda6.f$0 = mainViewModel;
            mainViewModel$importRom$2$2$$ExternalSyntheticLambda6.f$1 = jElapsedRealtime;
            VarHandle.storeStoreFence();
            mainViewModel.postMain(mainViewModel$importRom$2$2$$ExternalSyntheticLambda6);
            try {
                MainViewModel$ensureRoot$2.invokeSuspend$readProgress(this.$j, this.$requestedAtRef, this.$service, this.$lastOutput, this.$readingPayloadRef, this.this$0);
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
            this.L$0 = coroutineScope;
            this.label = true;
            if (DelayKt.delay(1000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.INSTANCE;
    }
}
