package com.xuannguyen.cmtoppo.core;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import okhttp3.Dispatcher;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class FlashLaunchCoordinator$VivoBridgeContext$call$1 extends ContinuationImpl {
    public Function1 L$0;
    public String L$2;
    public Ref$ObjectRef L$3;
    public Ref$ObjectRef L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ Dispatcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashLaunchCoordinator$VivoBridgeContext$call$1(Dispatcher dispatcher, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = dispatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.call(null, this);
    }
}
