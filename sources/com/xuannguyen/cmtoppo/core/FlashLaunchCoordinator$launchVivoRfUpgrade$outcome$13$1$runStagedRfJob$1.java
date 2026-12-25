package com.xuannguyen.cmtoppo.core;

import java.io.Serializable;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import okhttp3.Dispatcher;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1 extends ContinuationImpl {
    public int I$0;
    public String L$0;
    public Dispatcher L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1(FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1 flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = flashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Serializable serializableM657runStagedRfJobgIAlus = this.this$0.m657runStagedRfJobgIAlus(null, this);
        return serializableM657runStagedRfJobgIAlus == CoroutineSingletons.COROUTINE_SUSPENDED ? serializableM657runStagedRfJobgIAlus : Result.m690boximpl(serializableM657runStagedRfJobgIAlus);
    }
}
