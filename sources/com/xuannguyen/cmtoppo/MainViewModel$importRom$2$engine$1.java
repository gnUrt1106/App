package com.xuannguyen.cmtoppo;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.text.TextStyle;
import androidx.lifecycle.Lifecycle;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RuntimePackage;
import com.xuannguyen.cmtoppo.core.RuntimeStore;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.ui.JourneyEvent;
import com.xuannguyen.cmtoppo.ui.VivoRfHistoryEligibility;
import com.xuannguyen.cmtoppo.ui.WorkflowUiKt;
import java.io.File;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$importRom$2$engine$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ Object $targetProfile;
    public final /* synthetic */ boolean $targetWipe;
    public boolean label;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$importRom$2$engine$1(boolean z, Function1 function1, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 3;
        this.$targetWipe = z;
        this.this$0 = function1;
        this.$targetProfile = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.$targetProfile;
        Object obj3 = this.this$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return new MainViewModel$importRom$2$engine$1((MainViewModel) obj3, (RomProfile) obj2, this.$targetWipe, continuation, (byte) 0);
            case 1:
                return new MainViewModel$importRom$2$engine$1((MainViewModel) obj3, (File) obj2, this.$targetWipe, continuation, (byte) 1);
            case 2:
                return new MainViewModel$importRom$2$engine$1((MainViewModel) obj3, (String) obj2, this.$targetWipe, continuation, (byte) 2);
            default:
                return new MainViewModel$importRom$2$engine$1(this.$targetWipe, (Function1) obj3, (MutableState) obj2, continuation);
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
        return ((MainViewModel$importRom$2$engine$1) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0113  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        Object objWithContext;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Object obj2 = this.this$0;
        Object obj3 = this.$targetProfile;
        boolean z = this.$targetWipe;
        boolean z2 = true;
        Continuation continuation = null;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z3 = this.label;
                if (!z3) {
                    ResultKt.throwOnFailure(obj);
                    this.label = true;
                    Object objSelectEnginePackage = ((MainViewModel) obj2).selectEnginePackage((RomProfile) obj3, z, this);
                    return objSelectEnginePackage == coroutineSingletons ? coroutineSingletons : objSelectEnginePackage;
                }
                if (z3) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                MainViewModel mainViewModel = (MainViewModel) obj2;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z4 = this.label;
                if (!z4) {
                    ResultKt.throwOnFailure(obj);
                    String str2 = mainViewModel.getProfile().id;
                    this.label = true;
                    if (mainViewModel.ensureFullRuntimeFor(str2, true, this) == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                } else {
                    if (!z4) {
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                RomProfile profile = mainViewModel.getProfile();
                MainViewModel$$ExternalSyntheticLambda8 mainViewModel$$ExternalSyntheticLambda8 = new MainViewModel$$ExternalSyntheticLambda8((byte) 12);
                mainViewModel$$ExternalSyntheticLambda8.f$0 = mainViewModel;
                VarHandle.storeStoreFence();
                RomProfile romProfileRefreshSessionHelper$default = RuntimeStore.refreshSessionHelper$default(mainViewModel.getRuntimeStore(), (File) obj3, profile, mainViewModel$$ExternalSyntheticLambda8, null, false, 48);
                if (romProfileRefreshSessionHelper$default == null) {
                    return null;
                }
                RuntimePackage runtimePackage = romProfileRefreshSessionHelper$default.runtime;
                mainViewModel.setProfile(romProfileRefreshSessionHelper$default);
                if (z) {
                    runtimePackage.getClass();
                    if (runtimePackage.getHasDebugRepair()) {
                        str = "SIGNED_RUNTIME_BOUND";
                    } else {
                        str = "DEBUG_REPAIR_UNPINNED";
                    }
                } else {
                    str = "SIGNED_RUNTIME_BOUND";
                }
                runtimePackage.getClass();
                mainViewModel.log(str + " reason=HELPER_REPAIR_INVALID revision=" + runtimePackage.revision);
                return romProfileRefreshSessionHelper$default;
            case 2:
                String str3 = (String) obj3;
                MainViewModel mainViewModel2 = (MainViewModel) obj2;
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z5 = this.label;
                if (z5) {
                    if (z5) {
                        ResultKt.throwOnFailure(obj);
                        objWithContext = obj;
                    } else {
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                DefaultScheduler defaultScheduler = Dispatchers.Default;
                DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                MainViewModel$photosAiLabel$1$result$1.AnonymousClass9 anonymousClass9 = new MainViewModel$photosAiLabel$1$result$1.AnonymousClass9(mainViewModel2, str3, continuation, (byte) 5);
                this.label = true;
                objWithContext = DelayKt.withContext(defaultIoScheduler, anonymousClass9, this);
                if (objWithContext == coroutineSingletons3) {
                    return coroutineSingletons3;
                }
                Boolean bool = (Boolean) objWithContext;
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    mainViewModel2.vivoRfHistoryCheckedHash = str3;
                    mainViewModel2.setVivoRfHistoryEligibility(VivoRfHistoryEligibility.Eligible);
                    if (!z && !mainViewModel2.vivoRfHistoryAutoSelectPending) {
                        z2 = false;
                    }
                    mainViewModel2.vivoRfHistoryAutoSelectPending = false;
                    if (!z2) {
                        return unit;
                    }
                    mainViewModel2.autoSelectVivoRfIfEligible();
                    return unit;
                }
                if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                    mainViewModel2.vivoRfHistoryCheckedHash = str3;
                    mainViewModel2.setVivoRfHistoryEligibility(VivoRfHistoryEligibility.Ineligible);
                    mainViewModel2.vivoRfHistoryAutoSelectPending = false;
                    return unit;
                }
                if (bool == null) {
                    mainViewModel2.setVivoRfHistoryEligibility(VivoRfHistoryEligibility.Error);
                    return unit;
                }
                ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                return null;
            default:
                CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z6 = this.label;
                if (!z6) {
                    ResultKt.throwOnFailure(obj);
                    if (!z) {
                        return unit;
                    }
                    TextStyle textStyle = WorkflowUiKt.Tabular;
                    if (((Lifecycle.State) ((MutableState) obj3).getValue()) != Lifecycle.State.RESUMED) {
                        return unit;
                    }
                    this.label = true;
                    if (DelayKt.delay(3000L, this) == coroutineSingletons4) {
                        return coroutineSingletons4;
                    }
                } else {
                    if (!z6) {
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                ((Function1) obj2).invoke(JourneyEvent.RetryOrderInit.INSTANCE);
                return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainViewModel$importRom$2$engine$1(MainViewModel mainViewModel, Object obj, boolean z, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.this$0 = mainViewModel;
        this.$targetProfile = obj;
        this.$targetWipe = z;
    }
}
