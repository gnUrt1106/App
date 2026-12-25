package com.xuannguyen.cmtoppo.core;

import java.io.File;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class HistoricalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1 extends ContinuationImpl {
    public File L$2;
    public int label;
    public /* synthetic */ Object result;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return HistoricalSessionPolicy.probeInterruptedWriteIfEligible$finishInspection(null, null, null, null, this);
    }
}
