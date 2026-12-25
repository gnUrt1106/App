package com.xuannguyen.cmtoppo;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$createFlashLaunchCoordinator$1$requireNoPendingStagedSessions$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MainViewModel$jobReconciler$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$createFlashLaunchCoordinator$1$requireNoPendingStagedSessions$1(MainViewModel$jobReconciler$1 mainViewModel$jobReconciler$1, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = mainViewModel$jobReconciler$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.requireNoPendingStagedSessions(this);
    }
}
