package com.xuannguyen.cmtoppo.core;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class CatalogCoordinator$launchCatalogLocked$deferred$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean $bypassEtag;
    public final /* synthetic */ Ref$ObjectRef $created;
    public final /* synthetic */ boolean $force;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Ref$ObjectRef L$3;
    public boolean Z$0;
    public byte label;
    public final /* synthetic */ CatalogCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CatalogCoordinator$launchCatalogLocked$deferred$1(CatalogCoordinator catalogCoordinator, boolean z, boolean z2, Ref$ObjectRef ref$ObjectRef, Continuation continuation) {
        super(2, continuation);
        this.this$0 = catalogCoordinator;
        this.$force = z;
        this.$bypassEtag = z2;
        this.$created = ref$ObjectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CatalogCoordinator$launchCatalogLocked$deferred$1(this.this$0, this.$force, this.$bypassEtag, this.$created, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CatalogCoordinator$launchCatalogLocked$deferred$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b1, code lost:
    
        if (r1.lock(r12) == r2) goto L51;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.CatalogCoordinator$launchCatalogLocked$deferred$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
