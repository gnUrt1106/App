package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.ShellBroker;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Result;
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
public final class MainViewModel$runVivoGnssQuickFix$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean $isolateCar;
    public final /* synthetic */ boolean $resetAiding;
    public /* synthetic */ Object L$0;
    public boolean label;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$runVivoGnssQuickFix$1$1(MainViewModel mainViewModel, boolean z, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mainViewModel;
        this.$resetAiding = z;
        this.$isolateCar = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MainViewModel$runVivoGnssQuickFix$1$1 mainViewModel$runVivoGnssQuickFix$1$1 = new MainViewModel$runVivoGnssQuickFix$1$1(this.this$0, this.$resetAiding, this.$isolateCar, continuation);
        mainViewModel$runVivoGnssQuickFix$1$1.L$0 = obj;
        return mainViewModel$runVivoGnssQuickFix$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainViewModel$runVivoGnssQuickFix$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objCreateFailure;
        boolean z = this.$resetAiding;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        boolean z2 = this.label;
        MainViewModel mainViewModel = this.this$0;
        if (!z2) {
            ResultKt.throwOnFailure(obj);
            ShellBroker shellBroker = mainViewModel.broker;
            this.L$0 = coroutineScope;
            this.label = true;
            AtomicInteger atomicInteger = ShellBroker.workerSeq;
            obj = shellBroker.connect(null, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (!z2) {
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        IShellBridge iShellBridge = (IShellBridge) obj;
        try {
            objCreateFailure = iShellBridge.runVivoGnssQuickFixV3(z, this.$isolateCar);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (Result.m691exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = iShellBridge.runVivoGnssQuickFixEx(z);
        }
        String str = (String) objCreateFailure;
        str.getClass();
        return new Pair(ResultKt.fromJson(str), DeviceKt.probeVivoGnssTier1LiveReady(mainViewModel.app));
    }
}
