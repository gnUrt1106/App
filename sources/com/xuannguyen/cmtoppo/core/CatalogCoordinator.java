package com.xuannguyen.cmtoppo.core;

import androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope;
import com.xuannguyen.cmtoppo.MainViewModel$jobReconciler$1;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DeferredCoroutine;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.sync.MutexImpl;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class CatalogCoordinator {
    public long appUpdateCheckedAtMs;
    public long catalogCheckedAtMs;
    public Function0 clockMs;
    public DeferredCoroutine inFlightAppUpdate;
    public InFlightCatalog inFlightCatalog;
    public HashMap inFlightFlows;
    public DeferredCoroutine inFlightOffers;
    public MutexImpl lock;
    public MainViewModel$jobReconciler$1 port;
    public CloseableCoroutineScope scope;

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class InFlightCatalog {
        public boolean bypassEtag;
        public DeferredCoroutine deferred;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InFlightCatalog)) {
                return false;
            }
            InFlightCatalog inFlightCatalog = (InFlightCatalog) obj;
            return this.bypassEtag == inFlightCatalog.bypassEtag && this.deferred.equals(inFlightCatalog.deferred);
        }

        public final int hashCode() {
            return this.deferred.hashCode() + (Boolean.hashCode(this.bypassEtag) * 31);
        }

        public final String toString() {
            return "InFlightCatalog(bypassEtag=" + this.bypassEtag + ", deferred=" + this.deferred + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class InFlightFlow {
        public boolean bypassEtag;
        public DeferredCoroutine deferred;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InFlightFlow)) {
                return false;
            }
            InFlightFlow inFlightFlow = (InFlightFlow) obj;
            return this.bypassEtag == inFlightFlow.bypassEtag && this.deferred.equals(inFlightFlow.deferred);
        }

        public final int hashCode() {
            return this.deferred.hashCode() + (Boolean.hashCode(this.bypassEtag) * 31);
        }

        public final String toString() {
            return "InFlightFlow(bypassEtag=" + this.bypassEtag + ", deferred=" + this.deferred + ")";
        }
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.CatalogCoordinator$checkAppUpdate$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AnonymousClass1 extends ContinuationImpl {
        public long J$0;
        public MutexImpl L$0;
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CatalogCoordinator.this.checkAppUpdate(false, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.CatalogCoordinator$ensureFlowRuntime$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class C00771 extends ContinuationImpl {
        public String L$0;
        public Ref$ObjectRef L$1;
        public Ref$ObjectRef L$2;
        public MutexImpl L$3;
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        public C00771(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CatalogCoordinator.this.ensureFlowRuntime(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.CatalogCoordinator$invalidateCatalogTtl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class C00781 extends ContinuationImpl {
        public MutexImpl L$0;
        public int label;
        public /* synthetic */ Object result;

        public C00781(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CatalogCoordinator.this.invalidateCatalogTtl(this);
        }
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.CatalogCoordinator$refreshCatalog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class C00791 extends ContinuationImpl {
        public Ref$ObjectRef L$0;
        public Ref$ObjectRef L$1;
        public MutexImpl L$2;
        public boolean Z$0;
        public boolean Z$1;
        public int label;
        public /* synthetic */ Object result;

        public C00791(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CatalogCoordinator.this.refreshCatalog(false, false, this);
        }
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.CatalogCoordinator$refreshOffers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class C00801 extends ContinuationImpl {
        public MutexImpl L$0;
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        public C00801(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CatalogCoordinator.this.refreshOffers(false, this);
        }
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.CatalogCoordinator$shouldRefreshCatalog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class C00811 extends ContinuationImpl {
        public long J$0;
        public MutexImpl L$0;
        public boolean Z$0;
        public boolean Z$1;
        public boolean Z$2;
        public boolean Z$3;
        public int label;
        public /* synthetic */ Object result;

        public C00811(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CatalogCoordinator.this.shouldRefreshCatalog(false, false, false, false, 0L, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ad, code lost:
    
        if (r11.awaitInternal(r0) == r1) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object checkAppUpdate(boolean r12, long r13, kotlin.coroutines.jvm.internal.ContinuationImpl r15) throws java.lang.Throwable {
        /*
            r11 = this;
            boolean r0 = r15 instanceof com.xuannguyen.cmtoppo.core.CatalogCoordinator.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r15
            com.xuannguyen.cmtoppo.core.CatalogCoordinator$checkAppUpdate$1 r0 = (com.xuannguyen.cmtoppo.core.CatalogCoordinator.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.xuannguyen.cmtoppo.core.CatalogCoordinator$checkAppUpdate$1 r0 = new com.xuannguyen.cmtoppo.core.CatalogCoordinator$checkAppUpdate$1
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2f
            kotlinx.coroutines.sync.MutexImpl r11 = r0.L$0
            kotlinx.coroutines.Deferred r11 = (kotlinx.coroutines.Deferred) r11
            kotlin.ResultKt.throwOnFailure(r15)
            goto Lb0
        L2f:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okhttp3.internal.Util$$ExternalSyntheticLambda2.m$1(r11)
            r11 = 0
            return r11
        L36:
            long r13 = r0.J$0
            boolean r12 = r0.Z$0
            kotlinx.coroutines.sync.MutexImpl r2 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r15)
        L3f:
            r6 = r12
            goto L55
        L41:
            kotlin.ResultKt.throwOnFailure(r15)
            kotlinx.coroutines.sync.MutexImpl r2 = r11.lock
            r0.L$0 = r2
            r0.Z$0 = r12
            r0.J$0 = r13
            r0.label = r4
            java.lang.Object r15 = r2.lock(r0)
            if (r15 != r1) goto L3f
            goto Laf
        L55:
            r8 = 0
            kotlinx.coroutines.DeferredCoroutine r12 = r11.inFlightAppUpdate     // Catch: java.lang.Throwable -> L66
            if (r12 == 0) goto L69
            boolean r12 = r12.isActive()     // Catch: java.lang.Throwable -> L66
            if (r12 == 0) goto L69
            java.lang.Boolean r11 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L66
            r2.unlock(r8)
            return r11
        L66:
            r0 = move-exception
            r11 = r0
            goto Lb3
        L69:
            long r4 = r11.appUpdateCheckedAtMs     // Catch: java.lang.Throwable -> L66
            r9 = -9223372036854775808
            int r12 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r12 != 0) goto L77
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L79
        L77:
            long r4 = r13 - r4
        L79:
            if (r6 != 0) goto L88
            r9 = 300000(0x493e0, double:1.482197E-318)
            int r12 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r12 >= 0) goto L88
            java.lang.Boolean r11 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L66
            r2.unlock(r8)
            return r11
        L88:
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: java.lang.Throwable -> L66
            r7.<init>()     // Catch: java.lang.Throwable -> L66
            androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope r12 = r11.scope     // Catch: java.lang.Throwable -> L66
            com.xuannguyen.cmtoppo.core.CatalogCoordinator$refreshOffers$deferred$1$next$1 r4 = new com.xuannguyen.cmtoppo.core.CatalogCoordinator$refreshOffers$deferred$1$next$1     // Catch: java.lang.Throwable -> L66
            r9 = 1
            r5 = r11
            r4.<init>(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L66
            kotlinx.coroutines.DeferredCoroutine r11 = kotlinx.coroutines.DelayKt.async$default(r12, r4)     // Catch: java.lang.Throwable -> L66
            r7.element = r11     // Catch: java.lang.Throwable -> L66
            r5.inFlightAppUpdate = r11     // Catch: java.lang.Throwable -> L66
            r2.unlock(r8)
            r0.L$0 = r8
            r0.Z$0 = r6
            r0.J$0 = r13
            r0.label = r3
            java.lang.Object r11 = r11.awaitInternal(r0)
            if (r11 != r1) goto Lb0
        Laf:
            return r1
        Lb0:
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            return r11
        Lb3:
            r2.unlock(r8)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.CatalogCoordinator.checkAppUpdate(boolean, long, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00cc A[Catch: all -> 0x00c4, TRY_LEAVE, TryCatch #3 {all -> 0x00c4, blocks: (B:36:0x00a8, B:38:0x00b0, B:41:0x00ba, B:44:0x00bf, B:47:0x00c7, B:48:0x00cc), top: B:91:0x00a8 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x012b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0145 A[Catch: all -> 0x0143, TRY_LEAVE, TryCatch #2 {all -> 0x0143, blocks: (B:68:0x012c, B:70:0x0134, B:72:0x013c, B:74:0x0140, B:77:0x0145), top: B:90:0x012c }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0163 A[RETURN] */
    public final Object ensureFlowRuntime(String str, boolean z, ContinuationImpl continuationImpl) throws Throwable {
        C00771 c00771;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        boolean z2;
        String str2;
        MutexImpl mutexImpl;
        String str3;
        String str4;
        InFlightFlow inFlightFlow;
        DeferredCoroutine deferredCoroutineLaunchFlowLocked;
        Object objAwaitInternal;
        HashMap map = this.inFlightFlows;
        MutexImpl mutexImpl2 = this.lock;
        if (continuationImpl instanceof C00771) {
            c00771 = (C00771) continuationImpl;
            int i = c00771.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00771.label = i - Integer.MIN_VALUE;
            } else {
                c00771 = new C00771(continuationImpl);
            }
        } else {
            c00771 = new C00771(continuationImpl);
        }
        Object objAwait = c00771.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = c00771.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwait);
                if (StringsKt.isBlank(str)) {
                    return Boolean.TRUE;
                }
                ref$ObjectRef = new Ref$ObjectRef();
                ref$ObjectRef2 = new Ref$ObjectRef();
                c00771.L$0 = str;
                c00771.L$1 = ref$ObjectRef;
                c00771.L$2 = ref$ObjectRef2;
                c00771.L$3 = mutexImpl2;
                z2 = z;
                c00771.Z$0 = z2;
                c00771.label = 1;
                if (mutexImpl2.lock(c00771) != coroutineSingletons) {
                    str2 = str;
                    mutexImpl = mutexImpl2;
                }
                return coroutineSingletons;
            }
            try {
                if (i2 == 1) {
                    z2 = c00771.Z$0;
                    mutexImpl = c00771.L$3;
                    ref$ObjectRef2 = c00771.L$2;
                    ref$ObjectRef = c00771.L$1;
                    str2 = c00771.L$0;
                    ResultKt.throwOnFailure(objAwait);
                } else {
                    if (i2 == 2) {
                        ResultKt.throwOnFailure(objAwait);
                        return objAwait;
                    }
                    if (i2 == 3) {
                        z2 = c00771.Z$0;
                        str3 = c00771.L$0;
                        try {
                            ResultKt.throwOnFailure(objAwait);
                            ((Boolean) objAwait).getClass();
                        } catch (Throwable th) {
                            th = th;
                            ResultKt.createFailure(th);
                        }
                        c00771.L$0 = str3;
                        c00771.L$1 = null;
                        c00771.L$2 = null;
                        c00771.L$3 = mutexImpl2;
                        c00771.Z$0 = z2;
                        c00771.label = 4;
                        if (mutexImpl2.lock(c00771) != coroutineSingletons) {
                            str4 = str3;
                        }
                        return coroutineSingletons;
                    }
                    if (i2 != 4) {
                        if (i2 != 5) {
                            Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(objAwait);
                        return objAwait;
                    }
                    boolean z3 = c00771.Z$0;
                    MutexImpl mutexImpl3 = c00771.L$3;
                    str4 = c00771.L$0;
                    ResultKt.throwOnFailure(objAwait);
                    z2 = z3;
                    mutexImpl2 = mutexImpl3;
                }
                inFlightFlow = (InFlightFlow) map.get(str4);
                if (inFlightFlow == null && inFlightFlow.deferred.isActive() && inFlightFlow.bypassEtag) {
                    deferredCoroutineLaunchFlowLocked = inFlightFlow.deferred;
                } else {
                    deferredCoroutineLaunchFlowLocked = launchFlowLocked(str4, true);
                }
                mutexImpl2.unlock(null);
                c00771.L$0 = null;
                c00771.L$1 = null;
                c00771.L$2 = null;
                c00771.L$3 = null;
                c00771.Z$0 = z2;
                c00771.label = 5;
                objAwaitInternal = deferredCoroutineLaunchFlowLocked.awaitInternal(c00771);
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objAwaitInternal != coroutineSingletons) {
                    return coroutineSingletons;
                }
                return objAwaitInternal;
            } catch (Throwable th2) {
                mutexImpl2.unlock(null);
                throw th2;
            }
            InFlightFlow inFlightFlow2 = (InFlightFlow) map.get(str2);
            if (inFlightFlow2 != null) {
                DeferredCoroutine deferredCoroutine = inFlightFlow2.deferred;
                if (!deferredCoroutine.isActive()) {
                    ref$ObjectRef.element = null;
                    ref$ObjectRef2.element = launchFlowLocked(str2, z2);
                } else if (!z2 || inFlightFlow2.bypassEtag) {
                    ref$ObjectRef.element = null;
                    ref$ObjectRef2.element = deferredCoroutine;
                } else {
                    ref$ObjectRef.element = deferredCoroutine;
                    ref$ObjectRef2.element = null;
                }
            } else {
                ref$ObjectRef.element = null;
                ref$ObjectRef2.element = launchFlowLocked(str2, z2);
            }
            mutexImpl.unlock(null);
            Object obj = ref$ObjectRef2.element;
            if (obj != null) {
                c00771.L$0 = null;
                c00771.L$1 = null;
                c00771.L$2 = null;
                c00771.L$3 = null;
                c00771.Z$0 = z2;
                c00771.label = 2;
                Object objAwait2 = ((Deferred) obj).await(c00771);
                if (objAwait2 != coroutineSingletons) {
                    return objAwait2;
                }
            } else {
                try {
                    Object obj2 = ref$ObjectRef.element;
                    obj2.getClass();
                    c00771.L$0 = str2;
                    c00771.L$1 = null;
                    c00771.L$2 = null;
                    c00771.L$3 = null;
                    c00771.Z$0 = z2;
                    c00771.label = 3;
                    objAwait = ((Deferred) obj2).await(c00771);
                    if (objAwait != coroutineSingletons) {
                        str3 = str2;
                        ((Boolean) objAwait).getClass();
                        c00771.L$0 = str3;
                        c00771.L$1 = null;
                        c00771.L$2 = null;
                        c00771.L$3 = mutexImpl2;
                        c00771.Z$0 = z2;
                        c00771.label = 4;
                        if (mutexImpl2.lock(c00771) != coroutineSingletons) {
                            str4 = str3;
                            inFlightFlow = (InFlightFlow) map.get(str4);
                            if (inFlightFlow == null) {
                                deferredCoroutineLaunchFlowLocked = launchFlowLocked(str4, true);
                            } else {
                                deferredCoroutineLaunchFlowLocked = launchFlowLocked(str4, true);
                            }
                            mutexImpl2.unlock(null);
                            c00771.L$0 = null;
                            c00771.L$1 = null;
                            c00771.L$2 = null;
                            c00771.L$3 = null;
                            c00771.Z$0 = z2;
                            c00771.label = 5;
                            objAwaitInternal = deferredCoroutineLaunchFlowLocked.awaitInternal(c00771);
                            CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                            if (objAwaitInternal != coroutineSingletons) {
                                return objAwaitInternal;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str3 = str2;
                    ResultKt.createFailure(th);
                }
            }
            return coroutineSingletons;
        } catch (Throwable th4) {
            mutexImpl.unlock(null);
            throw th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object invalidateCatalogTtl(ContinuationImpl continuationImpl) throws Throwable {
        C00781 c00781;
        MutexImpl mutexImpl;
        if (continuationImpl instanceof C00781) {
            c00781 = (C00781) continuationImpl;
            int i = c00781.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00781.label = i - Integer.MIN_VALUE;
            } else {
                c00781 = new C00781(continuationImpl);
            }
        } else {
            c00781 = new C00781(continuationImpl);
        }
        Object obj = c00781.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = c00781.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            MutexImpl mutexImpl2 = this.lock;
            c00781.L$0 = mutexImpl2;
            c00781.label = 1;
            if (mutexImpl2.lock(c00781) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutexImpl = mutexImpl2;
        } else {
            if (i2 != 1) {
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mutexImpl = c00781.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            this.catalogCheckedAtMs = Long.MIN_VALUE;
            return Unit.INSTANCE;
        } finally {
            mutexImpl.unlock(null);
        }
    }

    public final DeferredCoroutine launchCatalogLocked(boolean z, boolean z2) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        DeferredCoroutine deferredCoroutineAsync$default = DelayKt.async$default(this.scope, new CatalogCoordinator$launchCatalogLocked$deferred$1(this, z, z2, ref$ObjectRef, null));
        ref$ObjectRef.element = deferredCoroutineAsync$default;
        InFlightCatalog inFlightCatalog = new InFlightCatalog();
        inFlightCatalog.bypassEtag = z2;
        inFlightCatalog.deferred = deferredCoroutineAsync$default;
        VarHandle.storeStoreFence();
        this.inFlightCatalog = inFlightCatalog;
        return deferredCoroutineAsync$default;
    }

    public final DeferredCoroutine launchFlowLocked(String str, boolean z) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        DeferredCoroutine deferredCoroutineAsync$default = DelayKt.async$default(this.scope, new CatalogCoordinator$launchFlowLocked$deferred$1(this, str, z, ref$ObjectRef, null));
        ref$ObjectRef.element = deferredCoroutineAsync$default;
        HashMap map = this.inFlightFlows;
        InFlightFlow inFlightFlow = new InFlightFlow();
        inFlightFlow.bypassEtag = z;
        inFlightFlow.deferred = deferredCoroutineAsync$default;
        VarHandle.storeStoreFence();
        map.put(str, inFlightFlow);
        return deferredCoroutineAsync$default;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00bb A[Catch: all -> 0x00b3, TRY_LEAVE, TryCatch #1 {all -> 0x00b3, blocks: (B:32:0x009b, B:34:0x009f, B:37:0x00a9, B:40:0x00ae, B:43:0x00b6, B:44:0x00bb), top: B:83:0x009b }] */
    /* JADX WARN: Code duplicated, block: B:72:0x012f A[Catch: all -> 0x012d, TRY_LEAVE, TryCatch #2 {all -> 0x012d, blocks: (B:63:0x011a, B:65:0x011e, B:67:0x0126, B:69:0x012a, B:72:0x012f), top: B:84:0x011a }] */
    /* JADX WARN: Code duplicated, block: B:76:0x014c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object refreshCatalog(boolean z, boolean z2, ContinuationImpl continuationImpl) throws Throwable {
        C00791 c00791;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        boolean z3;
        boolean z4;
        MutexImpl mutexImpl;
        boolean z5;
        InFlightCatalog inFlightCatalog;
        DeferredCoroutine deferredCoroutineLaunchCatalogLocked;
        Object objAwaitInternal;
        MutexImpl mutexImpl2 = this.lock;
        if (continuationImpl instanceof C00791) {
            c00791 = (C00791) continuationImpl;
            int i = c00791.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00791.label = i - Integer.MIN_VALUE;
            } else {
                c00791 = new C00791(continuationImpl);
            }
        } else {
            c00791 = new C00791(continuationImpl);
        }
        Object objAwait = c00791.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = c00791.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwait);
                ref$ObjectRef = new Ref$ObjectRef();
                ref$ObjectRef2 = new Ref$ObjectRef();
                c00791.L$0 = ref$ObjectRef;
                c00791.L$1 = ref$ObjectRef2;
                c00791.L$2 = mutexImpl2;
                c00791.Z$0 = z;
                z3 = z2;
                c00791.Z$1 = z3;
                c00791.label = 1;
                if (mutexImpl2.lock(c00791) != coroutineSingletons) {
                    z4 = z;
                    mutexImpl = mutexImpl2;
                }
                return coroutineSingletons;
            }
            try {
                if (i2 == 1) {
                    z3 = c00791.Z$1;
                    z4 = c00791.Z$0;
                    mutexImpl = c00791.L$2;
                    ref$ObjectRef2 = c00791.L$1;
                    ref$ObjectRef = c00791.L$0;
                    ResultKt.throwOnFailure(objAwait);
                } else {
                    if (i2 == 2) {
                        ResultKt.throwOnFailure(objAwait);
                        return objAwait;
                    }
                    if (i2 == 3) {
                        z3 = c00791.Z$1;
                        z5 = c00791.Z$0;
                        try {
                            ResultKt.throwOnFailure(objAwait);
                            ((Boolean) objAwait).getClass();
                        } catch (Throwable th) {
                            th = th;
                            ResultKt.createFailure(th);
                        }
                        c00791.L$0 = null;
                        c00791.L$1 = null;
                        c00791.L$2 = mutexImpl2;
                        c00791.Z$0 = z5;
                        c00791.Z$1 = z3;
                        c00791.label = 4;
                        if (mutexImpl2.lock(c00791) != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                    if (i2 != 4) {
                        if (i2 != 5) {
                            Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(objAwait);
                        return objAwait;
                    }
                    boolean z6 = c00791.Z$1;
                    boolean z7 = c00791.Z$0;
                    MutexImpl mutexImpl3 = c00791.L$2;
                    ResultKt.throwOnFailure(objAwait);
                    z5 = z7;
                    z3 = z6;
                    mutexImpl2 = mutexImpl3;
                }
                inFlightCatalog = this.inFlightCatalog;
                if (inFlightCatalog == null && inFlightCatalog.deferred.isActive() && inFlightCatalog.bypassEtag) {
                    deferredCoroutineLaunchCatalogLocked = inFlightCatalog.deferred;
                } else {
                    deferredCoroutineLaunchCatalogLocked = launchCatalogLocked(z5, true);
                }
                mutexImpl2.unlock(null);
                c00791.L$0 = null;
                c00791.L$1 = null;
                c00791.L$2 = null;
                c00791.Z$0 = z5;
                c00791.Z$1 = z3;
                c00791.label = 5;
                objAwaitInternal = deferredCoroutineLaunchCatalogLocked.awaitInternal(c00791);
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objAwaitInternal != coroutineSingletons) {
                    return coroutineSingletons;
                }
                return objAwaitInternal;
            } catch (Throwable th2) {
                mutexImpl2.unlock(null);
                throw th2;
            }
            InFlightCatalog inFlightCatalog2 = this.inFlightCatalog;
            if (inFlightCatalog2 != null) {
                DeferredCoroutine deferredCoroutine = inFlightCatalog2.deferred;
                if (!deferredCoroutine.isActive()) {
                    ref$ObjectRef.element = null;
                    ref$ObjectRef2.element = launchCatalogLocked(z4, z3);
                } else if (!z3 || inFlightCatalog2.bypassEtag) {
                    ref$ObjectRef.element = null;
                    ref$ObjectRef2.element = deferredCoroutine;
                } else {
                    ref$ObjectRef.element = deferredCoroutine;
                    ref$ObjectRef2.element = null;
                }
            } else {
                ref$ObjectRef.element = null;
                ref$ObjectRef2.element = launchCatalogLocked(z4, z3);
            }
            mutexImpl.unlock(null);
            Object obj = ref$ObjectRef2.element;
            if (obj != null) {
                c00791.L$0 = null;
                c00791.L$1 = null;
                c00791.L$2 = null;
                c00791.Z$0 = z4;
                c00791.Z$1 = z3;
                c00791.label = 2;
                Object objAwait2 = ((Deferred) obj).await(c00791);
                if (objAwait2 != coroutineSingletons) {
                    return objAwait2;
                }
            } else {
                try {
                    Object obj2 = ref$ObjectRef.element;
                    obj2.getClass();
                    c00791.L$0 = null;
                    c00791.L$1 = null;
                    c00791.L$2 = null;
                    c00791.Z$0 = z4;
                    c00791.Z$1 = z3;
                    c00791.label = 3;
                    objAwait = ((Deferred) obj2).await(c00791);
                    if (objAwait != coroutineSingletons) {
                        z5 = z4;
                        ((Boolean) objAwait).getClass();
                        c00791.L$0 = null;
                        c00791.L$1 = null;
                        c00791.L$2 = mutexImpl2;
                        c00791.Z$0 = z5;
                        c00791.Z$1 = z3;
                        c00791.label = 4;
                        if (mutexImpl2.lock(c00791) != coroutineSingletons) {
                            inFlightCatalog = this.inFlightCatalog;
                            if (inFlightCatalog == null) {
                                deferredCoroutineLaunchCatalogLocked = launchCatalogLocked(z5, true);
                            } else {
                                deferredCoroutineLaunchCatalogLocked = launchCatalogLocked(z5, true);
                            }
                            mutexImpl2.unlock(null);
                            c00791.L$0 = null;
                            c00791.L$1 = null;
                            c00791.L$2 = null;
                            c00791.Z$0 = z5;
                            c00791.Z$1 = z3;
                            c00791.label = 5;
                            objAwaitInternal = deferredCoroutineLaunchCatalogLocked.awaitInternal(c00791);
                            CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                            if (objAwaitInternal != coroutineSingletons) {
                                return objAwaitInternal;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z5 = z4;
                    ResultKt.createFailure(th);
                }
            }
            return coroutineSingletons;
        } catch (Throwable th4) {
            mutexImpl.unlock(null);
            throw th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0082, code lost:
    
        if (r11.awaitInternal(r0) == r1) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object refreshOffers(boolean r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.xuannguyen.cmtoppo.core.CatalogCoordinator.C00801
            if (r0 == 0) goto L13
            r0 = r12
            com.xuannguyen.cmtoppo.core.CatalogCoordinator$refreshOffers$1 r0 = (com.xuannguyen.cmtoppo.core.CatalogCoordinator.C00801) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.xuannguyen.cmtoppo.core.CatalogCoordinator$refreshOffers$1 r0 = new com.xuannguyen.cmtoppo.core.CatalogCoordinator$refreshOffers$1
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2e
            kotlinx.coroutines.sync.MutexImpl r10 = r0.L$0
            kotlinx.coroutines.Deferred r10 = (kotlinx.coroutines.Deferred) r10
            kotlin.ResultKt.throwOnFailure(r12)
            goto L85
        L2e:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okhttp3.internal.Util$$ExternalSyntheticLambda2.m$1(r10)
            r10 = 0
            return r10
        L35:
            boolean r11 = r0.Z$0
            kotlinx.coroutines.sync.MutexImpl r2 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r12)
        L3c:
            r6 = r11
            goto L50
        L3e:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlinx.coroutines.sync.MutexImpl r2 = r10.lock
            r0.L$0 = r2
            r0.Z$0 = r11
            r0.label = r4
            java.lang.Object r12 = r2.lock(r0)
            if (r12 != r1) goto L3c
            goto L84
        L50:
            r8 = 0
            kotlinx.coroutines.DeferredCoroutine r11 = r10.inFlightOffers     // Catch: java.lang.Throwable -> L5c
            if (r11 == 0) goto L5f
            boolean r12 = r11.isActive()     // Catch: java.lang.Throwable -> L5c
            if (r12 == 0) goto L5f
            goto L75
        L5c:
            r0 = move-exception
            r10 = r0
            goto L88
        L5f:
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: java.lang.Throwable -> L5c
            r7.<init>()     // Catch: java.lang.Throwable -> L5c
            androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope r11 = r10.scope     // Catch: java.lang.Throwable -> L5c
            com.xuannguyen.cmtoppo.core.CatalogCoordinator$refreshOffers$deferred$1$next$1 r4 = new com.xuannguyen.cmtoppo.core.CatalogCoordinator$refreshOffers$deferred$1$next$1     // Catch: java.lang.Throwable -> L5c
            r9 = 0
            r5 = r10
            r4.<init>(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L5c
            kotlinx.coroutines.DeferredCoroutine r11 = kotlinx.coroutines.DelayKt.async$default(r11, r4)     // Catch: java.lang.Throwable -> L5c
            r7.element = r11     // Catch: java.lang.Throwable -> L5c
            r5.inFlightOffers = r11     // Catch: java.lang.Throwable -> L5c
        L75:
            r2.unlock(r8)
            r0.L$0 = r8
            r0.Z$0 = r6
            r0.label = r3
            java.lang.Object r10 = r11.awaitInternal(r0)
            if (r10 != r1) goto L85
        L84:
            return r1
        L85:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L88:
            r2.unlock(r8)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.CatalogCoordinator.refreshOffers(boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object shouldRefreshCatalog(boolean z, boolean z2, boolean z3, boolean z4, long j, ContinuationImpl continuationImpl) {
        C00811 c00811;
        MutexImpl mutexImpl;
        if (continuationImpl instanceof C00811) {
            c00811 = (C00811) continuationImpl;
            int i = c00811.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00811.label = i - Integer.MIN_VALUE;
            } else {
                c00811 = new C00811(continuationImpl);
            }
        } else {
            c00811 = new C00811(continuationImpl);
        }
        Object obj = c00811.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = c00811.label;
        boolean z5 = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            MutexImpl mutexImpl2 = this.lock;
            c00811.L$0 = mutexImpl2;
            c00811.Z$0 = z;
            c00811.Z$1 = z2;
            c00811.Z$2 = z3;
            c00811.Z$3 = z4;
            c00811.J$0 = j;
            c00811.label = 1;
            if (mutexImpl2.lock(c00811) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutexImpl = mutexImpl2;
        } else {
            if (i2 != 1) {
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = c00811.J$0;
            z4 = c00811.Z$3;
            z3 = c00811.Z$2;
            z2 = c00811.Z$1;
            z = c00811.Z$0;
            mutexImpl = c00811.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (z || z2) {
            try {
                this.catalogCheckedAtMs = Long.MIN_VALUE;
            } finally {
                mutexImpl.unlock(null);
            }
        }
        if (!z && !z2 && !z3 && z4) {
            long j2 = this.catalogCheckedAtMs;
            if (j2 != Long.MIN_VALUE && j - j2 < 300000) {
                z5 = false;
            }
        }
        return Boolean.valueOf(z5);
    }
}
