package com.xuannguyen.cmtoppo.core;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.lazy.LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListState$scrollToItem$2;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode;
import androidx.compose.ui.platform.WeakCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ShellBroker$connect$3$4 extends SuspendLambda implements Function2 {
    public final /* synthetic */ byte $r8$classId = 1;
    public /* synthetic */ int I$0;
    public boolean label;
    public final /* synthetic */ Object this$0;

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.ShellBroker$connect$3$4$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ int $currentPort;
        public byte label;
        public final /* synthetic */ ShellBroker this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ShellBroker shellBroker, int i, Continuation continuation) {
            super(2, continuation);
            this.this$0 = shellBroker;
            this.$currentPort = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$currentPort, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x003d  */
        /* JADX WARN: Code duplicated, block: B:18:0x0048 A[PHI: r8
          0x0048: PHI (r8v5 java.lang.Object) = (r8v4 java.lang.Object), (r8v0 java.lang.Object) binds: [B:16:0x0045, B:10:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:20:0x0050  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0058 -> B:15:0x003d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                byte r1 = r7.label
                com.xuannguyen.cmtoppo.core.ShellBroker r2 = r7.this$0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L21
                if (r1 == r5) goto L1d
                if (r1 == r4) goto L19
                if (r1 != r3) goto L12
                goto L1d
            L12:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okhttp3.internal.Util$$ExternalSyntheticLambda2.m$1(r7)
                r7 = 0
                return r7
            L19:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L48
            L1d:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L3d
            L21:
                kotlin.ResultKt.throwOnFailure(r8)
                androidx.compose.runtime.snapshots.SnapshotStateList$$ExternalSyntheticLambda1 r8 = new androidx.compose.runtime.snapshots.SnapshotStateList$$ExternalSyntheticLambda1
                r8.<init>(r5)
                int r1 = r7.$currentPort
                r8.f$0 = r1
                r8.f$1 = r2
                java.lang.invoke.VarHandle.storeStoreFence()
                r7.label = r5
                java.util.concurrent.atomic.AtomicInteger r1 = com.xuannguyen.cmtoppo.core.ShellBroker.workerSeq
                java.lang.Object r8 = r2.io(r8, r7)
                if (r8 != r0) goto L3d
                goto L5a
            L3d:
                r7.label = r4
                java.util.concurrent.atomic.AtomicInteger r8 = com.xuannguyen.cmtoppo.core.ShellBroker.workerSeq
                java.lang.Object r8 = r2.attach(r7)
                if (r8 != r0) goto L48
                goto L5a
            L48:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 != 0) goto L5b
                r7.label = r3
                r5 = 200(0xc8, double:9.9E-322)
                java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r5, r7)
                if (r8 != r0) goto L3d
            L5a:
                return r0
            L5b:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.ShellBroker$connect$3$4.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShellBroker$connect$3$4(LazyLayoutSemanticsModifierNode lazyLayoutSemanticsModifierNode, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = lazyLayoutSemanticsModifierNode;
        this.I$0 = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.this$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ShellBroker$connect$3$4 shellBroker$connect$3$4 = new ShellBroker$connect$3$4((ShellBroker) obj2, continuation);
                shellBroker$connect$3$4.I$0 = ((Number) obj).intValue();
                return shellBroker$connect$3$4;
            default:
                return new ShellBroker$connect$3$4((LazyLayoutSemanticsModifierNode) obj2, this.I$0, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return ((ShellBroker$connect$3$4) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(unit);
            default:
                return ((ShellBroker$connect$3$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                int i = this.I$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z = this.label;
                if (!z) {
                    ResultKt.throwOnFailure(obj);
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1((ShellBroker) this.this$0, i, null);
                    this.I$0 = i;
                    this.label = true;
                    if (DelayKt.withTimeout(30000L, anonymousClass1, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (!z) {
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                IShellBridge iShellBridge = ((ShellBroker) this.this$0).bridge;
                iShellBridge.getClass();
                return iShellBridge;
            default:
                Unit unit = Unit.INSTANCE;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                boolean z2 = this.label;
                if (!z2) {
                    ResultKt.throwOnFailure(obj);
                    LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1 lazyLayoutSemanticStateKt$LazyLayoutSemanticState$1 = ((LazyLayoutSemanticsModifierNode) this.this$0).state;
                    int i2 = this.I$0;
                    this.label = true;
                    LazyListState lazyListState = lazyLayoutSemanticStateKt$LazyLayoutSemanticState$1.$state;
                    WeakCache weakCache = LazyListState.Saver;
                    lazyListState.getClass();
                    Object objScroll = lazyListState.scroll(MutatePriority.Default, new LazyListState$scrollToItem$2(lazyListState, i2, null), this);
                    if (objScroll != coroutineSingletons2) {
                        objScroll = unit;
                    }
                    if (objScroll != coroutineSingletons2) {
                        objScroll = unit;
                    }
                    if (objScroll == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                } else {
                    if (!z2) {
                        Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShellBroker$connect$3$4(ShellBroker shellBroker, Continuation continuation) {
        super(2, continuation);
        this.this$0 = shellBroker;
    }
}
