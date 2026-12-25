package com.xuannguyen.cmtoppo.core;

import com.xuannguyen.cmtoppo.MainViewModel$ensureRoot$2$recovered$3;
import com.xuannguyen.cmtoppo.UiTextKt$$ExternalSyntheticLambda0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RootChannelRecovery$requestOnce$1 extends ContinuationImpl {
    public Object L$0;
    public UiTextKt$$ExternalSyntheticLambda0 L$2;
    public MainViewModel$ensureRoot$2$recovered$3 L$3;
    public Function2 L$4;
    public Exception L$5;
    public Object L$6;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SimUpgrade this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RootChannelRecovery$requestOnce$1(SimUpgrade simUpgrade, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = simUpgrade;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.requestOnce(null, null, null, null, null, this);
    }
}
