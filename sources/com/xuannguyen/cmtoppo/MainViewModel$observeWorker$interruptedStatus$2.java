package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.service.ServiceClient;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$observeWorker$interruptedStatus$2 extends SuspendLambda implements Function3 {
    public final /* synthetic */ File $j;
    public final /* synthetic */ RomProfile $targetProfile;
    public /* synthetic */ IShellBridge L$0;
    public /* synthetic */ String L$1;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$observeWorker$interruptedStatus$2(MainViewModel mainViewModel, File file, RomProfile romProfile, Continuation continuation) {
        super(3, continuation);
        this.this$0 = mainViewModel;
        this.$j = file;
        this.$targetProfile = romProfile;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        File file = this.$j;
        RomProfile romProfile = this.$targetProfile;
        MainViewModel$observeWorker$interruptedStatus$2 mainViewModel$observeWorker$interruptedStatus$2 = new MainViewModel$observeWorker$interruptedStatus$2(this.this$0, file, romProfile, (Continuation) obj3);
        mainViewModel$observeWorker$interruptedStatus$2.L$0 = (IShellBridge) obj;
        mainViewModel$observeWorker$interruptedStatus$2.L$1 = (String) obj2;
        Unit unit = Unit.INSTANCE;
        mainViewModel$observeWorker$interruptedStatus$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IShellBridge iShellBridge = this.L$0;
        String str = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ResultKt.throwOnFailure(obj);
        ServiceClient serviceClient = this.this$0.getServiceClient();
        String strDeviceBinding = iShellBridge.deviceBinding();
        strDeviceBinding.getClass();
        JSONObject jSONObjectPut = new JSONObject().put("phase", "check-root-finished").put("tokenId", str);
        jSONObjectPut.getClass();
        ServiceClient.request$default(serviceClient, this.$j, this.$targetProfile, strDeviceBinding, "status", jSONObjectPut, false, null, 96);
        return Unit.INSTANCE;
    }
}
