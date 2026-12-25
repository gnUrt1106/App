package com.xuannguyen.cmtoppo.core;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class KeepCompletion$withWritableShellBridge$1 extends ContinuationImpl {
    public String L$0;
    public Function1 L$1;
    public Function0 L$2;
    public Function2 L$3;
    public Function1 L$4;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SimUpgrade this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeepCompletion$withWritableShellBridge$1(SimUpgrade simUpgrade, Continuation continuation) {
        super(continuation);
        this.this$0 = simUpgrade;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.withWritableShellBridge(null, null, null, null, null, this);
    }
}
