package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.service.OffersCatalogFetch;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$refreshOffersCatalog$nextOffers$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ OffersCatalogFetch $fetched;
    public final /* synthetic */ String $offersScope;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainViewModel$refreshOffersCatalog$nextOffers$1(MainViewModel mainViewModel, String str, OffersCatalogFetch offersCatalogFetch, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.this$0 = mainViewModel;
        this.$offersScope = str;
        this.$fetched = offersCatalogFetch;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                return new MainViewModel$refreshOffersCatalog$nextOffers$1(this.this$0, this.$offersScope, this.$fetched, continuation, (byte) 0);
            default:
                return new MainViewModel$refreshOffersCatalog$nextOffers$1(this.this$0, this.$offersScope, this.$fetched, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ((MainViewModel$refreshOffersCatalog$nextOffers$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                break;
            default:
                ((MainViewModel$refreshOffersCatalog$nextOffers$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                break;
        }
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        OffersCatalogFetch offersCatalogFetch = this.$fetched;
        String str = this.$offersScope;
        MainViewModel mainViewModel = this.this$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                mainViewModel.ueStore.saveEtag("cmtopus-ue-offers", str, offersCatalogFetch.etag);
                break;
            default:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                mainViewModel.ueStore.saveEtag("cmtopus-ue-offers", str, offersCatalogFetch.etag);
                break;
        }
        return unit;
    }
}
