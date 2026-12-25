package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.ShellBroker;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.util.concurrent.atomic.AtomicInteger;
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
public final class MainViewModel$checkVivoRfHistory$1$devHash$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object L$0;
    public MainViewModel L$2;
    public boolean label;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainViewModel$checkVivoRfHistory$1$devHash$1(MainViewModel mainViewModel, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.this$0 = mainViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        MainViewModel mainViewModel = this.this$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                MainViewModel$checkVivoRfHistory$1$devHash$1 mainViewModel$checkVivoRfHistory$1$devHash$1 = new MainViewModel$checkVivoRfHistory$1$devHash$1(mainViewModel, continuation, (byte) 0);
                mainViewModel$checkVivoRfHistory$1$devHash$1.L$0 = obj;
                return mainViewModel$checkVivoRfHistory$1$devHash$1;
            case 1:
                MainViewModel$checkVivoRfHistory$1$devHash$1 mainViewModel$checkVivoRfHistory$1$devHash$2 = new MainViewModel$checkVivoRfHistory$1$devHash$1(mainViewModel, continuation, (byte) 1);
                mainViewModel$checkVivoRfHistory$1$devHash$2.L$0 = obj;
                return mainViewModel$checkVivoRfHistory$1$devHash$2;
            case 2:
                MainViewModel$checkVivoRfHistory$1$devHash$1 mainViewModel$checkVivoRfHistory$1$devHash$3 = new MainViewModel$checkVivoRfHistory$1$devHash$1(mainViewModel, continuation, (byte) 2);
                mainViewModel$checkVivoRfHistory$1$devHash$3.L$0 = obj;
                return mainViewModel$checkVivoRfHistory$1$devHash$3;
            default:
                MainViewModel$checkVivoRfHistory$1$devHash$1 mainViewModel$checkVivoRfHistory$1$devHash$4 = new MainViewModel$checkVivoRfHistory$1$devHash$1(mainViewModel, continuation, (byte) 3);
                mainViewModel$checkVivoRfHistory$1$devHash$4.L$0 = obj;
                return mainViewModel$checkVivoRfHistory$1$devHash$4;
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
            case 1:
                break;
            case 2:
                break;
        }
        return ((MainViewModel$checkVivoRfHistory$1$devHash$1) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        Object objCreateFailure4;
        byte b = this.$r8$classId;
        MainViewModel mainViewModel = this.this$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z = this.label;
                try {
                    if (!z) {
                        ResultKt.throwOnFailure(obj);
                        ShellBroker shellBroker = mainViewModel.broker;
                        this.L$0 = null;
                        this.L$2 = mainViewModel;
                        this.label = true;
                        AtomicInteger atomicInteger = ShellBroker.workerSeq;
                        obj = shellBroker.connect(null, this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (!z) {
                            Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mainViewModel = this.L$2;
                        ResultKt.throwOnFailure(obj);
                    }
                    String strDeviceBinding = ((IShellBridge) obj).deviceBinding();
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
            case 1:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z2 = this.label;
                try {
                    if (!z2) {
                        ResultKt.throwOnFailure(obj);
                        if (!mainViewModel.getConnectionReady()) {
                            return null;
                        }
                        ShellBroker shellBroker2 = mainViewModel.broker;
                        this.L$0 = null;
                        this.L$2 = mainViewModel;
                        this.label = true;
                        AtomicInteger atomicInteger2 = ShellBroker.workerSeq;
                        obj = shellBroker2.connect(null, this);
                        if (obj == coroutineSingletons2) {
                            return coroutineSingletons2;
                        }
                    } else {
                        if (!z2) {
                            Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mainViewModel = this.L$2;
                        ResultKt.throwOnFailure(obj);
                    }
                    String strDeviceBinding2 = ((IShellBridge) obj).deviceBinding();
                    strDeviceBinding2.getClass();
                    objCreateFailure2 = mainViewModel.rememberDeviceBinding(mainViewModel.getJob(), strDeviceBinding2);
                    break;
                } catch (Throwable th2) {
                    objCreateFailure2 = ResultKt.createFailure(th2);
                }
                return (String) (objCreateFailure2 instanceof Result.Failure ? null : objCreateFailure2);
            case 2:
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z3 = this.label;
                try {
                    if (!z3) {
                        ResultKt.throwOnFailure(obj);
                        if (!mainViewModel.getConnectionReady()) {
                            return null;
                        }
                        ShellBroker shellBroker3 = mainViewModel.broker;
                        this.L$0 = null;
                        this.L$2 = mainViewModel;
                        this.label = true;
                        AtomicInteger atomicInteger3 = ShellBroker.workerSeq;
                        obj = shellBroker3.connect(null, this);
                        if (obj == coroutineSingletons3) {
                            return coroutineSingletons3;
                        }
                    } else {
                        if (!z3) {
                            Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mainViewModel = this.L$2;
                        ResultKt.throwOnFailure(obj);
                    }
                    String strDeviceBinding3 = ((IShellBridge) obj).deviceBinding();
                    strDeviceBinding3.getClass();
                    objCreateFailure3 = mainViewModel.rememberDeviceBinding(mainViewModel.getJob(), strDeviceBinding3);
                    break;
                } catch (Throwable th3) {
                    objCreateFailure3 = ResultKt.createFailure(th3);
                }
                return (String) (objCreateFailure3 instanceof Result.Failure ? null : objCreateFailure3);
            default:
                CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z4 = this.label;
                try {
                    if (!z4) {
                        ResultKt.throwOnFailure(obj);
                        if (!mainViewModel.getConnectionReady()) {
                            return null;
                        }
                        ShellBroker shellBroker4 = mainViewModel.broker;
                        this.L$0 = null;
                        this.L$2 = mainViewModel;
                        this.label = true;
                        AtomicInteger atomicInteger4 = ShellBroker.workerSeq;
                        obj = shellBroker4.connect(null, this);
                        if (obj == coroutineSingletons4) {
                            return coroutineSingletons4;
                        }
                    } else {
                        if (!z4) {
                            Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mainViewModel = this.L$2;
                        ResultKt.throwOnFailure(obj);
                    }
                    String strDeviceBinding4 = ((IShellBridge) obj).deviceBinding();
                    strDeviceBinding4.getClass();
                    objCreateFailure4 = mainViewModel.rememberDeviceBinding(mainViewModel.getJob(), strDeviceBinding4);
                    break;
                } catch (Throwable th4) {
                    objCreateFailure4 = ResultKt.createFailure(th4);
                }
                return (String) (objCreateFailure4 instanceof Result.Failure ? null : objCreateFailure4);
        }
    }
}
