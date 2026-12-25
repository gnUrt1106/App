package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class LiveRepairTrackerCardKt$LiveRepairTrackerCard$3$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ParcelableSnapshotMutableLongState $elapsedSec$delegate;
    public final /* synthetic */ boolean $resolved;
    public final /* synthetic */ long $startMs;
    public boolean label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveRepairTrackerCardKt$LiveRepairTrackerCard$3$1(boolean z, long j, ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState, Continuation continuation) {
        super(2, continuation);
        this.$resolved = z;
        this.$startMs = j;
        this.$elapsedSec$delegate = parcelableSnapshotMutableLongState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LiveRepairTrackerCardKt$LiveRepairTrackerCard$3$1(this.$resolved, this.$startMs, this.$elapsedSec$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LiveRepairTrackerCardKt$LiveRepairTrackerCard$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        boolean z = this.label;
        if (z && !z) {
            Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        while (!this.$resolved) {
            long jCurrentTimeMillis = (System.currentTimeMillis() - this.$startMs) / 1000;
            if (jCurrentTimeMillis < 0) {
                jCurrentTimeMillis = 0;
            }
            this.$elapsedSec$delegate.setLongValue(jCurrentTimeMillis);
            this.label = true;
            if (DelayKt.delay(1000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.INSTANCE;
    }
}
