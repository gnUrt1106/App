package com.xuannguyen.cmtoppo.core;

import java.io.Serializable;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ShellConnectPolicy$connectWithRetry$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public int I$4;
    public Integer L$0;
    public Function0 L$1;
    public Serializable L$10;
    public Integer L$11;
    public Function2 L$2;
    public Function1 L$3;
    public Function2 L$4;
    public Function1 L$5;
    public Function1 L$6;
    public Function1 L$7;
    public Ref$ObjectRef L$8;
    public Ref$ObjectRef L$9;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SimUpgrade this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShellConnectPolicy$connectWithRetry$1(SimUpgrade simUpgrade, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = simUpgrade;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.connectWithRetry(null, null, null, null, null, null, null, null, this);
    }
}
