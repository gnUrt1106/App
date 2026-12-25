package com.xuannguyen.cmtoppo.service;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CmtHttpTransport$executeWithRetry$1 extends FunctionReferenceImpl implements Function1 {
    public static final CmtHttpTransport$executeWithRetry$1 INSTANCE = new CmtHttpTransport$executeWithRetry$1(1, Thread.class, "sleep", "sleep(J)V", 0);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Thread.sleep(((Number) obj).longValue());
        return Unit.INSTANCE;
    }
}
