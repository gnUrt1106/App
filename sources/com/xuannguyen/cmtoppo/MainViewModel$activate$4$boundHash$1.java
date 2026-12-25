package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.service.ServiceClient;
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
public final class MainViewModel$activate$4$boundHash$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ File $j;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ IShellBridge $recoveryService;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$activate$4$boundHash$1(MainViewModel mainViewModel, IShellBridge iShellBridge, File file, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 0;
        this.this$0 = mainViewModel;
        this.$recoveryService = iShellBridge;
        this.$j = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                return new MainViewModel$activate$4$boundHash$1(this.this$0, this.$recoveryService, this.$j, continuation);
            case 1:
                return new MainViewModel$activate$4$boundHash$1(this.this$0, this.$j, this.$recoveryService, continuation, (byte) 1);
            default:
                return new MainViewModel$activate$4$boundHash$1(this.this$0, this.$j, this.$recoveryService, continuation, (byte) 2);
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
        }
        return ((MainViewModel$activate$4$boundHash$1) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.$r8$classId;
        IShellBridge iShellBridge = this.$recoveryService;
        MainViewModel mainViewModel = this.this$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                String strDeviceBinding = iShellBridge.deviceBinding();
                strDeviceBinding.getClass();
                return mainViewModel.rememberDeviceBinding(this.$j, strDeviceBinding);
            case 1:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                ServiceClient serviceClient = mainViewModel.getServiceClient();
                RomProfile profile = mainViewModel.getProfile();
                String strDeviceBinding2 = iShellBridge.deviceBinding();
                strDeviceBinding2.getClass();
                return ServiceClient.request$default(serviceClient, this.$j, profile, strDeviceBinding2, "recovery-enroll", null, false, this.$recoveryService, 48);
            default:
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                ServiceClient serviceClient2 = mainViewModel.getServiceClient();
                RomProfile profile2 = mainViewModel.getProfile();
                String strDeviceBinding3 = iShellBridge.deviceBinding();
                strDeviceBinding3.getClass();
                return ServiceClient.request$default(serviceClient2, this.$j, profile2, strDeviceBinding3, "recovery-restore", null, false, this.$recoveryService, 48);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainViewModel$activate$4$boundHash$1(MainViewModel mainViewModel, File file, IShellBridge iShellBridge, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.this$0 = mainViewModel;
        this.$j = file;
        this.$recoveryService = iShellBridge;
    }
}
