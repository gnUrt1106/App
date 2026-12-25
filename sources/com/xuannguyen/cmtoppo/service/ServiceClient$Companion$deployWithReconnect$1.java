package com.xuannguyen.cmtoppo.service;

import com.xuannguyen.cmtoppo.core.ShellBridge$$ExternalSyntheticLambda18;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceClient$Companion$deployWithReconnect$1 extends ContinuationImpl {
    public ShellBridge$$ExternalSyntheticLambda18 L$2;
    public ServiceClient$$ExternalSyntheticLambda10 L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ServiceClient.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceClient$Companion$deployWithReconnect$1(ServiceClient.Companion companion, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.deployWithReconnect$app(null, null, null, null, null, this);
    }
}
