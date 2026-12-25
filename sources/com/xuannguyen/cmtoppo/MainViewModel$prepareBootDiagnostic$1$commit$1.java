package com.xuannguyen.cmtoppo;

import androidx.compose.ui.unit.DpKt;
import androidx.tracing.Trace;
import com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy;
import com.xuannguyen.cmtoppo.core.RomProfile;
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
public final class MainViewModel$prepareBootDiagnostic$1$commit$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $boot;
    public final /* synthetic */ File $j;
    public final /* synthetic */ boolean $restoringWorker;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$prepareBootDiagnostic$1$commit$1(boolean z, File file, MainViewModel mainViewModel, int i, Continuation continuation) {
        super(2, continuation);
        this.$restoringWorker = z;
        this.$j = file;
        this.this$0 = mainViewModel;
        this.$boot = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MainViewModel$prepareBootDiagnostic$1$commit$1(this.$restoringWorker, this.$j, this.this$0, this.$boot, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainViewModel$prepareBootDiagnostic$1$commit$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ResultKt.throwOnFailure(obj);
        HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
        MainViewModel mainViewModel = this.this$0;
        RomProfile profile = mainViewModel.getProfile();
        DeviceInfo info = mainViewModel.getInfo();
        profile.getClass();
        info.getClass();
        boolean z = this.$restoringWorker;
        File file = this.$j;
        int i = this.$boot;
        return z ? Trace.receipt(file, profile, info, i) : DpKt.receipt(file, profile, info, i);
    }
}
