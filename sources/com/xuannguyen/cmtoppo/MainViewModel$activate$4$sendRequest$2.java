package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.CnCameraMode;
import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.InstallCompletion;
import com.xuannguyen.cmtoppo.core.ReversibleFlowSession;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellBroker;
import com.xuannguyen.cmtoppo.service.ServiceClient;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$activate$4$sendRequest$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $action;
    public final /* synthetic */ File $j;
    public final /* synthetic */ String $network;
    public final /* synthetic */ String $orderId;
    public final /* synthetic */ long $requestStarted;
    public final /* synthetic */ String $secret;
    public final /* synthetic */ String $txId;
    public /* synthetic */ Object L$0;
    public String L$1;
    public byte label;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$activate$4$sendRequest$2(File file, String str, MainViewModel mainViewModel, String str2, String str3, String str4, String str5, long j, Continuation continuation) {
        super(2, continuation);
        this.$j = file;
        this.$action = str;
        this.this$0 = mainViewModel;
        this.$network = str2;
        this.$txId = str3;
        this.$orderId = str4;
        this.$secret = str5;
        this.$requestStarted = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MainViewModel$activate$4$sendRequest$2 mainViewModel$activate$4$sendRequest$2 = new MainViewModel$activate$4$sendRequest$2(this.$j, this.$action, this.this$0, this.$network, this.$txId, this.$orderId, this.$secret, this.$requestStarted, continuation);
        mainViewModel$activate$4$sendRequest$2.L$0 = obj;
        return mainViewModel$activate$4$sendRequest$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainViewModel$activate$4$sendRequest$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:79:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0147  */
    /* JADX WARN: Code duplicated, block: B:82:0x014c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String strCachedDeviceBinding;
        Object objConnect;
        Object objConnect2;
        String strRememberDeviceBinding;
        IShellBridge iShellBridge;
        String str;
        Throwable th;
        Object objCreateFailure;
        Throwable thM691exceptionOrNullimpl;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        byte b = this.label;
        File file = this.$j;
        String str2 = this.$action;
        MainViewModel mainViewModel = this.this$0;
        if (b == 0) {
            ResultKt.throwOnFailure(obj);
            MainViewModel.activate$traceRequest(str2, this.this$0, this.$requestStarted, this.$j, "connect_start");
            strCachedDeviceBinding = (str2.equals("status") || (str2.equals("complete") && (mainViewModel.getProfile().getVivoRegionSwitch() || mainViewModel.getProfile().getVivoSm31Stage2() || mainViewModel.getProfile().getVivoRfUpgrade() || mainViewModel.getProfile().getVivoPreloadStage2() || mainViewModel.getProfile().getVivoCnCamera() || mainViewModel.getProfile().getVivoZaloAudio() || mainViewModel.getProfile().getVivoDeviceNotice()))) ? mainViewModel.cachedDeviceBinding(file) : null;
            if (!(str2.equals("complete") && mainViewModel.getProfile().getInstallCommittedCompletion()) && ((!str2.equals("complete") || (!(mainViewModel.getProfile().getVivoRegionSwitch() || mainViewModel.getProfile().getVivoSm31Stage2() || mainViewModel.getProfile().getVivoRfUpgrade() || mainViewModel.getProfile().getVivoPreloadStage2() || mainViewModel.getProfile().getVivoCnCamera() || mainViewModel.getProfile().getVivoZaloAudio() || mainViewModel.getProfile().getVivoDeviceNotice()) || mainViewModel.broker.getReady() || strCachedDeviceBinding == null)) && (!str2.equals("status") || mainViewModel.broker.getReady() || strCachedDeviceBinding == null))) {
                if (str2.equals("status")) {
                    try {
                        ShellBroker shellBroker = mainViewModel.broker;
                        this.L$0 = null;
                        this.L$1 = strCachedDeviceBinding;
                        this.label = (byte) 1;
                        AtomicInteger atomicInteger = ShellBroker.workerSeq;
                        objConnect = shellBroker.connect(null, this);
                        if (objConnect == coroutineSingletons) {
                        }
                        objCreateFailure = (IShellBridge) objConnect;
                    } catch (Throwable th2) {
                        th = th2;
                        str = strCachedDeviceBinding;
                        strCachedDeviceBinding = str;
                        objCreateFailure = ResultKt.createFailure(th);
                    }
                    thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure);
                    if (thM691exceptionOrNullimpl != null) {
                        if (strCachedDeviceBinding != null) {
                            throw thM691exceptionOrNullimpl;
                        }
                        objCreateFailure = null;
                    }
                    iShellBridge = (IShellBridge) objCreateFailure;
                    strRememberDeviceBinding = strCachedDeviceBinding;
                } else {
                    ShellBroker shellBroker2 = mainViewModel.broker;
                    this.L$0 = null;
                    this.L$1 = strCachedDeviceBinding;
                    this.label = (byte) 2;
                    AtomicInteger atomicInteger2 = ShellBroker.workerSeq;
                    objConnect2 = shellBroker2.connect(null, this);
                    if (objConnect2 != coroutineSingletons) {
                        strRememberDeviceBinding = strCachedDeviceBinding;
                        iShellBridge = (IShellBridge) objConnect2;
                    }
                }
                return coroutineSingletons;
            }
            strRememberDeviceBinding = strCachedDeviceBinding;
            iShellBridge = null;
        } else if (b == 1) {
            str = this.L$1;
            try {
                ResultKt.throwOnFailure(obj);
                strCachedDeviceBinding = str;
                objConnect = obj;
                objCreateFailure = (IShellBridge) objConnect;
            } catch (Throwable th3) {
                th = th3;
                strCachedDeviceBinding = str;
                objCreateFailure = ResultKt.createFailure(th);
            }
            thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure);
            if (thM691exceptionOrNullimpl != null) {
                if (strCachedDeviceBinding != null) {
                    throw thM691exceptionOrNullimpl;
                }
                objCreateFailure = null;
            }
            iShellBridge = (IShellBridge) objCreateFailure;
            strRememberDeviceBinding = strCachedDeviceBinding;
        } else {
            if (b != 2) {
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            strRememberDeviceBinding = this.L$1;
            ResultKt.throwOnFailure(obj);
            objConnect2 = obj;
            iShellBridge = (IShellBridge) objConnect2;
        }
        MainViewModel.activate$traceRequest(str2, this.this$0, this.$requestStarted, this.$j, "connected");
        JSONObject jSONObject = new JSONObject();
        if (ArraysKt.toSet(new String[]{"request", "create", "usdt-create", "usdt-submit"}).contains(str2)) {
            DeviceInfo deviceInfo = DeviceKt.readDeviceInfo(null);
            MainViewModel.activate$traceRequest(str2, this.this$0, this.$requestStarted, this.$j, "device_ready");
            JSONObject jSONObjectPut = new JSONObject().put("model", deviceInfo.name).put("rom", deviceInfo.version).put("fingerprint", deviceInfo.fingerprint);
            RomProfile profile = mainViewModel.getProfile();
            ReversibleFlowSession reversibleFlowSession = mainViewModel.reversibleFlowSession;
            if (profile.getVivoCnCamera() && reversibleFlowSession.getUi().cnCameraMode == CnCameraMode.Rollback) {
                jSONObjectPut.put("vivoCnCameraMode", "rollback");
            }
            if (mainViewModel.getProfile().getVivoZaloAudio() && reversibleFlowSession.getUi().getZaloAudioRevert()) {
                jSONObjectPut.put("vivoZaloAudioMode", "revert");
            }
            jSONObject.put("deviceInfo", jSONObjectPut.toString());
        }
        if (str2.equals("usdt-submit")) {
            jSONObject.put("network", this.$network).put("txId", StringsKt.trim(this.$txId).toString());
        }
        String str3 = this.$orderId;
        if (!StringsKt.isBlank(str3)) {
            jSONObject.put("orderId", str3).put("recoverySecret", this.$secret);
        }
        if (str2.equals("complete") && iShellBridge == null && mainViewModel.getProfile().getInstallCommittedCompletion()) {
            strRememberDeviceBinding = InstallCompletion.receipt(file).getString("deviceHash");
        } else if (iShellBridge != null) {
            String strDeviceBinding = iShellBridge.deviceBinding();
            strDeviceBinding.getClass();
            strRememberDeviceBinding = mainViewModel.rememberDeviceBinding(file, strDeviceBinding);
        } else if (strRememberDeviceBinding == null) {
            Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
            return null;
        }
        MainViewModel.activate$traceRequest(str2, this.this$0, this.$requestStarted, this.$j, "binding_ready");
        ServiceClient serviceClient = mainViewModel.getServiceClient();
        RomProfile profile2 = mainViewModel.getProfile();
        strRememberDeviceBinding.getClass();
        JSONObject jSONObjectRequest$default = ServiceClient.request$default(serviceClient, this.$j, profile2, strRememberDeviceBinding, str2, jSONObject, str2.equals("claim"), null, 64);
        MainViewModel.activate$traceRequest(str2, this.this$0, this.$requestStarted, this.$j, "response");
        return jSONObjectRequest$default;
    }
}
