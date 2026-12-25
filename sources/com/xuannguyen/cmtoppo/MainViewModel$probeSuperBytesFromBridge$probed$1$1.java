package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.ShellBroker;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$probeSuperBytesFromBridge$probed$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ IShellBridge $existingBridge;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ MainViewModel $this_runCatching;
    public boolean label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainViewModel$probeSuperBytesFromBridge$probed$1$1(byte b, MainViewModel mainViewModel, IShellBridge iShellBridge, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$existingBridge = iShellBridge;
        this.$this_runCatching = mainViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        MainViewModel mainViewModel = this.$this_runCatching;
        IShellBridge iShellBridge = this.$existingBridge;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return new MainViewModel$probeSuperBytesFromBridge$probed$1$1((byte) 0, mainViewModel, iShellBridge, continuation);
            case 1:
                return new MainViewModel$probeSuperBytesFromBridge$probed$1$1((byte) 1, mainViewModel, iShellBridge, continuation);
            default:
                return new MainViewModel$probeSuperBytesFromBridge$probed$1$1((byte) 2, mainViewModel, iShellBridge, continuation);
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
        return ((MainViewModel$probeSuperBytesFromBridge$probed$1$1) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.$r8$classId;
        MainViewModel mainViewModel = this.$this_runCatching;
        IShellBridge iShellBridge = this.$existingBridge;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z = this.label;
                if (!z) {
                    ResultKt.throwOnFailure(obj);
                    if (iShellBridge == null) {
                        ShellBroker shellBroker = mainViewModel.broker;
                        this.label = true;
                        AtomicInteger atomicInteger = ShellBroker.workerSeq;
                        obj = shellBroker.connect(null, this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return new Long(new JSONObject(iShellBridge.enginePackageProbe()).optLong("superBytes", 0L));
                }
                if (!z) {
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                iShellBridge = (IShellBridge) obj;
                return new Long(new JSONObject(iShellBridge.enginePackageProbe()).optLong("superBytes", 0L));
            case 1:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z2 = this.label;
                if (!z2) {
                    ResultKt.throwOnFailure(obj);
                    if (iShellBridge == null) {
                        ShellBroker shellBroker2 = mainViewModel.broker;
                        this.label = true;
                        AtomicInteger atomicInteger2 = ShellBroker.workerSeq;
                        obj = shellBroker2.connect(null, this);
                        if (obj == coroutineSingletons2) {
                            return coroutineSingletons2;
                        }
                    }
                    return Boolean.valueOf(iShellBridge.fullRootAvailable());
                }
                if (!z2) {
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                iShellBridge = (IShellBridge) obj;
                return Boolean.valueOf(iShellBridge.fullRootAvailable());
            default:
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z3 = this.label;
                if (!z3) {
                    ResultKt.throwOnFailure(obj);
                    if (iShellBridge == null) {
                        ShellBroker shellBroker3 = mainViewModel.broker;
                        this.label = true;
                        AtomicInteger atomicInteger3 = ShellBroker.workerSeq;
                        obj = shellBroker3.connect(null, this);
                        if (obj == coroutineSingletons3) {
                            return coroutineSingletons3;
                        }
                    }
                    String strVerifyVivoZaloAudioFix = iShellBridge.verifyVivoZaloAudioFix();
                    strVerifyVivoZaloAudioFix.getClass();
                    return TuplesKt.m697fromJson(strVerifyVivoZaloAudioFix);
                }
                if (!z3) {
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                iShellBridge = (IShellBridge) obj;
                String strVerifyVivoZaloAudioFix2 = iShellBridge.verifyVivoZaloAudioFix();
                strVerifyVivoZaloAudioFix2.getClass();
                return TuplesKt.m697fromJson(strVerifyVivoZaloAudioFix2);
        }
    }
}
