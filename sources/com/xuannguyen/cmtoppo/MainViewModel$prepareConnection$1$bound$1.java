package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$prepareConnection$1$bound$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ IShellBridge $connected;
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object L$0;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainViewModel$prepareConnection$1$bound$1(byte b, MainViewModel mainViewModel, IShellBridge iShellBridge, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = b;
        this.this$0 = mainViewModel;
        this.$connected = iShellBridge;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        IShellBridge iShellBridge = this.$connected;
        MainViewModel mainViewModel = this.this$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                MainViewModel$prepareConnection$1$bound$1 mainViewModel$prepareConnection$1$bound$1 = new MainViewModel$prepareConnection$1$bound$1((byte) 0, mainViewModel, iShellBridge, continuation);
                mainViewModel$prepareConnection$1$bound$1.L$0 = obj;
                return mainViewModel$prepareConnection$1$bound$1;
            default:
                MainViewModel$prepareConnection$1$bound$1 mainViewModel$prepareConnection$1$bound$2 = new MainViewModel$prepareConnection$1$bound$1((byte) 1, mainViewModel, iShellBridge, continuation);
                mainViewModel$prepareConnection$1$bound$2.L$0 = obj;
                return mainViewModel$prepareConnection$1$bound$2;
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
        return ((MainViewModel$prepareConnection$1$bound$1) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objCreateFailure;
        Object objCreateFailure2;
        byte b = this.$r8$classId;
        IShellBridge iShellBridge = this.$connected;
        MainViewModel mainViewModel = this.this$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                try {
                    String strDeviceBinding = iShellBridge.deviceBinding();
                    strDeviceBinding.getClass();
                    objCreateFailure = mainViewModel.rememberDeviceBinding(mainViewModel.getJob(), strDeviceBinding);
                    break;
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
                if (objCreateFailure instanceof Result.Failure) {
                    return null;
                }
                return objCreateFailure;
            default:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                try {
                    String strDeviceBinding2 = iShellBridge.deviceBinding();
                    strDeviceBinding2.getClass();
                    objCreateFailure2 = mainViewModel.rememberDeviceBinding(mainViewModel.getJob(), strDeviceBinding2);
                    break;
                } catch (Throwable th2) {
                    objCreateFailure2 = ResultKt.createFailure(th2);
                }
                if (objCreateFailure2 instanceof Result.Failure) {
                    return null;
                }
                return objCreateFailure2;
        }
    }
}
