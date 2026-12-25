package com.xuannguyen.cmtoppo.core;

import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.MainViewModel$jobReconciler$1;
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
public final class JobReconciler$reconcile$fresh$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public boolean label;
    public final /* synthetic */ JobReconciler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ JobReconciler$reconcile$fresh$1(JobReconciler jobReconciler, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.this$0 = jobReconciler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                return new JobReconciler$reconcile$fresh$1(this.this$0, continuation, (byte) 0);
            default:
                return new JobReconciler$reconcile$fresh$1(this.this$0, continuation, (byte) 1);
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
        return ((JobReconciler$reconcile$fresh$1) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.$r8$classId;
        JobReconciler jobReconciler = this.this$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z = this.label;
                if (z) {
                    if (z) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                MainViewModel$jobReconciler$1 mainViewModel$jobReconciler$1 = jobReconciler.workerRuntime;
                this.label = true;
                DeviceInfo deviceInfoRefreshDeviceInfo = mainViewModel$jobReconciler$1.this$0.refreshDeviceInfo();
                return deviceInfoRefreshDeviceInfo == coroutineSingletons ? coroutineSingletons : deviceInfoRefreshDeviceInfo;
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
                MainViewModel$jobReconciler$1 mainViewModel$jobReconciler$2 = jobReconciler.workerRuntime;
                this.label = true;
                DeviceInfo deviceInfoRefreshDeviceInfo2 = mainViewModel$jobReconciler$2.this$0.refreshDeviceInfo();
                return deviceInfoRefreshDeviceInfo2 == coroutineSingletons2 ? coroutineSingletons2 : deviceInfoRefreshDeviceInfo2;
        }
    }
}
