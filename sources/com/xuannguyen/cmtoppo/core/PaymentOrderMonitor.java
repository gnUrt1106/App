package com.xuannguyen.cmtoppo.core;

import androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope;
import com.xuannguyen.cmtoppo.MainViewModel$jobReconciler$1;
import java.util.Random;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.flow.StateFlow;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class PaymentOrderMonitor {
    public Function0 clockMs;
    public Function2 delayFn;
    public Function0 enabled;
    public StateFlow inForeground;
    public long lastPaymentPollAtMs;
    public long lastStatusCheckAtMs;
    public Object lock;
    public long paymentPollJitterMs;
    public MainViewModel$jobReconciler$1 port;
    public Random random;
    public CloseableCoroutineScope scope;
    public volatile boolean wakeupHealthy;
    public StandaloneCoroutine wakeupJob;
    public String wakeupOrderId;

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.PaymentOrderMonitor$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AnonymousClass3 extends SuspendLambda implements Function2 {
        public final /* synthetic */ byte $r8$classId;
        public /* synthetic */ long J$0;
        public boolean label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass3(int i, Continuation continuation, byte b) {
            super(i, continuation);
            this.$r8$classId = b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            int i = 2;
            switch (this.$r8$classId) {
                case ShellDaemon.$stable /* 0 */:
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(i, continuation, (byte) 0);
                    anonymousClass3.J$0 = ((Number) obj).longValue();
                    return anonymousClass3;
                default:
                    AnonymousClass3 anonymousClass4 = new AnonymousClass3(i, continuation, (byte) 1);
                    anonymousClass4.J$0 = ((Number) obj).longValue();
                    return anonymousClass4;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            long jLongValue = ((Number) obj).longValue();
            Continuation continuation = (Continuation) obj2;
            switch (b) {
                case ShellDaemon.$stable /* 0 */:
                    break;
            }
            return ((AnonymousClass3) create(Long.valueOf(jLongValue), continuation)).invokeSuspend(unit);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            long j = this.J$0;
            switch (b) {
                case ShellDaemon.$stable /* 0 */:
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z = this.label;
                    if (!z) {
                        ResultKt.throwOnFailure(obj);
                        this.J$0 = j;
                        this.label = true;
                        return DelayKt.delay(j, this) == coroutineSingletons ? coroutineSingletons : unit;
                    }
                    if (z) {
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    }
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                default:
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z2 = this.label;
                    if (!z2) {
                        ResultKt.throwOnFailure(obj);
                        this.J$0 = j;
                        this.label = true;
                        return DelayKt.delay(j, this) == coroutineSingletons2 ? coroutineSingletons2 : unit;
                    }
                    if (z2) {
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    }
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.xuannguyen.cmtoppo.core.PaymentOrderMonitor$runWakeupLoop$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AnonymousClass1 extends ContinuationImpl {
        public int I$0;
        public long J$0;
        public String L$0;
        public Function0 L$1;
        public Function0 L$2;
        public String L$3;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PaymentOrderMonitor.this.runWakeupLoop(null, null, null, this);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:156|54|149|55|(10:58|147|59|60|68|(2:79|(4:81|(2:83|85)|87|1c0)(2:105|106))(4:70|(1:72)(1:73)|74|(1:76)(2:77|78))|158|144|37|(2:39|b8)(1:153))(1:IC)) */
    /* JADX WARN: Code duplicated, block: B:100:0x0204  */
    /* JADX WARN: Code duplicated, block: B:101:0x0208  */
    /* JADX WARN: Code duplicated, block: B:105:0x0213 A[Catch: all -> 0x00f7, TryCatch #8 {all -> 0x00f7, blocks: (B:37:0x00ab, B:39:0x00b6, B:40:0x00b8, B:42:0x00bb, B:43:0x00bc, B:45:0x00c2, B:47:0x00ce, B:49:0x00dc, B:54:0x00fb, B:55:0x0107, B:68:0x014f, B:70:0x0153, B:74:0x016b, B:79:0x0190, B:81:0x0194, B:83:0x01a2, B:85:0x01a8, B:92:0x01c9, B:97:0x01e4, B:87:0x01b2, B:88:0x01c0, B:90:0x01c5, B:91:0x01c6, B:103:0x0211, B:104:0x0212, B:105:0x0213, B:106:0x0218, B:109:0x021b, B:110:0x021c, B:89:0x01c1, B:41:0x00b9), top: B:144:0x00ab, inners: #5, #10 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0228 A[Catch: all -> 0x022c, TRY_LEAVE, TryCatch #4 {, blocks: (B:113:0x0220, B:115:0x0228), top: B:140:0x0220 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x023f A[Catch: all -> 0x0243, TRY_LEAVE, TryCatch #0 {, blocks: (B:126:0x0237, B:128:0x023f), top: B:137:0x0237 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0237 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0220 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x01c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x021d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x021d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b6 A[Catch: all -> 0x00f7, TryCatch #8 {all -> 0x00f7, blocks: (B:37:0x00ab, B:39:0x00b6, B:40:0x00b8, B:42:0x00bb, B:43:0x00bc, B:45:0x00c2, B:47:0x00ce, B:49:0x00dc, B:54:0x00fb, B:55:0x0107, B:68:0x014f, B:70:0x0153, B:74:0x016b, B:79:0x0190, B:81:0x0194, B:83:0x01a2, B:85:0x01a8, B:92:0x01c9, B:97:0x01e4, B:87:0x01b2, B:88:0x01c0, B:90:0x01c5, B:91:0x01c6, B:103:0x0211, B:104:0x0212, B:105:0x0213, B:106:0x0218, B:109:0x021b, B:110:0x021c, B:89:0x01c1, B:41:0x00b9), top: B:144:0x00ab, inners: #5, #10 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c2 A[Catch: all -> 0x00f7, TryCatch #8 {all -> 0x00f7, blocks: (B:37:0x00ab, B:39:0x00b6, B:40:0x00b8, B:42:0x00bb, B:43:0x00bc, B:45:0x00c2, B:47:0x00ce, B:49:0x00dc, B:54:0x00fb, B:55:0x0107, B:68:0x014f, B:70:0x0153, B:74:0x016b, B:79:0x0190, B:81:0x0194, B:83:0x01a2, B:85:0x01a8, B:92:0x01c9, B:97:0x01e4, B:87:0x01b2, B:88:0x01c0, B:90:0x01c5, B:91:0x01c6, B:103:0x0211, B:104:0x0212, B:105:0x0213, B:106:0x0218, B:109:0x021b, B:110:0x021c, B:89:0x01c1, B:41:0x00b9), top: B:144:0x00ab, inners: #5, #10 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0153 A[Catch: all -> 0x00f7, TryCatch #8 {all -> 0x00f7, blocks: (B:37:0x00ab, B:39:0x00b6, B:40:0x00b8, B:42:0x00bb, B:43:0x00bc, B:45:0x00c2, B:47:0x00ce, B:49:0x00dc, B:54:0x00fb, B:55:0x0107, B:68:0x014f, B:70:0x0153, B:74:0x016b, B:79:0x0190, B:81:0x0194, B:83:0x01a2, B:85:0x01a8, B:92:0x01c9, B:97:0x01e4, B:87:0x01b2, B:88:0x01c0, B:90:0x01c5, B:91:0x01c6, B:103:0x0211, B:104:0x0212, B:105:0x0213, B:106:0x0218, B:109:0x021b, B:110:0x021c, B:89:0x01c1, B:41:0x00b9), top: B:144:0x00ab, inners: #5, #10 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0169  */
    /* JADX WARN: Code duplicated, block: B:73:0x016a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0186 A[EDGE_INSN: B:76:0x0186->B:99:0x0203 BREAK  A[LOOP:0: B:144:0x00ab->B:159:?]] */
    /* JADX WARN: Code duplicated, block: B:77:0x0188  */
    /* JADX WARN: Code duplicated, block: B:79:0x0190 A[Catch: all -> 0x00f7, TryCatch #8 {all -> 0x00f7, blocks: (B:37:0x00ab, B:39:0x00b6, B:40:0x00b8, B:42:0x00bb, B:43:0x00bc, B:45:0x00c2, B:47:0x00ce, B:49:0x00dc, B:54:0x00fb, B:55:0x0107, B:68:0x014f, B:70:0x0153, B:74:0x016b, B:79:0x0190, B:81:0x0194, B:83:0x01a2, B:85:0x01a8, B:92:0x01c9, B:97:0x01e4, B:87:0x01b2, B:88:0x01c0, B:90:0x01c5, B:91:0x01c6, B:103:0x0211, B:104:0x0212, B:105:0x0213, B:106:0x0218, B:109:0x021b, B:110:0x021c, B:89:0x01c1, B:41:0x00b9), top: B:144:0x00ab, inners: #5, #10 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x0194 A[Catch: all -> 0x00f7, TryCatch #8 {all -> 0x00f7, blocks: (B:37:0x00ab, B:39:0x00b6, B:40:0x00b8, B:42:0x00bb, B:43:0x00bc, B:45:0x00c2, B:47:0x00ce, B:49:0x00dc, B:54:0x00fb, B:55:0x0107, B:68:0x014f, B:70:0x0153, B:74:0x016b, B:79:0x0190, B:81:0x0194, B:83:0x01a2, B:85:0x01a8, B:92:0x01c9, B:97:0x01e4, B:87:0x01b2, B:88:0x01c0, B:90:0x01c5, B:91:0x01c6, B:103:0x0211, B:104:0x0212, B:105:0x0213, B:106:0x0218, B:109:0x021b, B:110:0x021c, B:89:0x01c1, B:41:0x00b9), top: B:144:0x00ab, inners: #5, #10 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01a2 A[Catch: all -> 0x00f7, TryCatch #8 {all -> 0x00f7, blocks: (B:37:0x00ab, B:39:0x00b6, B:40:0x00b8, B:42:0x00bb, B:43:0x00bc, B:45:0x00c2, B:47:0x00ce, B:49:0x00dc, B:54:0x00fb, B:55:0x0107, B:68:0x014f, B:70:0x0153, B:74:0x016b, B:79:0x0190, B:81:0x0194, B:83:0x01a2, B:85:0x01a8, B:92:0x01c9, B:97:0x01e4, B:87:0x01b2, B:88:0x01c0, B:90:0x01c5, B:91:0x01c6, B:103:0x0211, B:104:0x0212, B:105:0x0213, B:106:0x0218, B:109:0x021b, B:110:0x021c, B:89:0x01c1, B:41:0x00b9), top: B:144:0x00ab, inners: #5, #10 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e4 A[Catch: all -> 0x00f7, TryCatch #8 {all -> 0x00f7, blocks: (B:37:0x00ab, B:39:0x00b6, B:40:0x00b8, B:42:0x00bb, B:43:0x00bc, B:45:0x00c2, B:47:0x00ce, B:49:0x00dc, B:54:0x00fb, B:55:0x0107, B:68:0x014f, B:70:0x0153, B:74:0x016b, B:79:0x0190, B:81:0x0194, B:83:0x01a2, B:85:0x01a8, B:92:0x01c9, B:97:0x01e4, B:87:0x01b2, B:88:0x01c0, B:90:0x01c5, B:91:0x01c6, B:103:0x0211, B:104:0x0212, B:105:0x0213, B:106:0x0218, B:109:0x021b, B:110:0x021c, B:89:0x01c1, B:41:0x00b9), top: B:144:0x00ab, inners: #5, #10 }] */
    /* JADX WARN: Code restructure failed: missing block: B:160:?, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x013b, code lost:
    
        r14 = r2;
        r2 = r5;
        r5 = r4;
        r4 = r11;
        r11 = r14;
        r15 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0145, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Path cross not found for [B:83:0x01a2, B:87:0x01b2], limit reached: 152 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:100:0x0204 -> B:78:0x018b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x0208 -> B:144:0x00ab). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x0188 -> B:78:0x018b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object runWakeupLoop(java.lang.String r27, com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda4 r28, com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda4 r29, kotlin.coroutines.jvm.internal.ContinuationImpl r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 585
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.PaymentOrderMonitor.runWakeupLoop(java.lang.String, com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda4, com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda4, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void stop() {
        synchronized (this.lock) {
            try {
                StandaloneCoroutine standaloneCoroutine = this.wakeupJob;
                if (standaloneCoroutine != null) {
                    standaloneCoroutine.cancel(null);
                }
                this.wakeupJob = null;
                this.wakeupOrderId = "";
                this.wakeupHealthy = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
