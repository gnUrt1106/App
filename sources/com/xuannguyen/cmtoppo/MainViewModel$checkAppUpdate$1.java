package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.CatalogCoordinator;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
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
public final class MainViewModel$checkAppUpdate$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean $manual;
    public final /* synthetic */ byte $r8$classId;
    public boolean label;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainViewModel$checkAppUpdate$1(MainViewModel mainViewModel, boolean z, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.this$0 = mainViewModel;
        this.$manual = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                return new MainViewModel$checkAppUpdate$1(this.this$0, this.$manual, continuation, (byte) 0);
            case 1:
                return new MainViewModel$checkAppUpdate$1(this.this$0, this.$manual, continuation, (byte) 1);
            default:
                return new MainViewModel$checkAppUpdate$1(this.this$0, this.$manual, continuation, (byte) 2);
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
        return ((MainViewModel$checkAppUpdate$1) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        boolean z = this.$manual;
        MainViewModel mainViewModel = this.this$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z2 = this.label;
                if (!z2) {
                    ResultKt.throwOnFailure(obj);
                    CatalogCoordinator catalogCoordinator = mainViewModel.getCatalogCoordinator();
                    this.label = true;
                    return catalogCoordinator.checkAppUpdate(z, ((Number) catalogCoordinator.clockMs.invoke()).longValue(), this) == coroutineSingletons ? coroutineSingletons : unit;
                }
                if (z2) {
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z3 = this.label;
                if (!z3) {
                    ResultKt.throwOnFailure(obj);
                    this.label = true;
                    return mainViewModel.refreshOffersCatalog(z, this) == coroutineSingletons2 ? coroutineSingletons2 : unit;
                }
                if (z3) {
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z4 = this.label;
                if (!z4) {
                    ResultKt.throwOnFailure(obj);
                    boolean z5 = z || !mainViewModel.getUeCatalogLive();
                    this.label = true;
                    return mainViewModel.refreshRuntimeCatalog(z5, this) == coroutineSingletons3 ? coroutineSingletons3 : unit;
                }
                if (z4) {
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
