package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.CmtopusTimeline;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$jobReconciler$2$uploadTimeline$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ File $jobDir;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ CmtopusTimeline.Trigger $trigger;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainViewModel$jobReconciler$2$uploadTimeline$2(MainViewModel mainViewModel, File file, CmtopusTimeline.Trigger trigger, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.this$0 = mainViewModel;
        this.$jobDir = file;
        this.$trigger = trigger;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                return new MainViewModel$jobReconciler$2$uploadTimeline$2(this.this$0, this.$jobDir, this.$trigger, continuation, (byte) 0);
            default:
                return new MainViewModel$jobReconciler$2$uploadTimeline$2(this.this$0, this.$jobDir, this.$trigger, continuation, (byte) 1);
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
                return ((MainViewModel$jobReconciler$2$uploadTimeline$2) create(coroutineScope, continuation)).invokeSuspend(unit);
            default:
                ((MainViewModel$jobReconciler$2$uploadTimeline$2) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.$r8$classId;
        CmtopusTimeline.Trigger trigger = this.$trigger;
        File file = this.$jobDir;
        MainViewModel mainViewModel = this.this$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                return Boolean.valueOf(mainViewModel.uploadTimeline(file, trigger));
            default:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                mainViewModel.uploadTimeline(file, trigger);
                return Unit.INSTANCE;
        }
    }
}
