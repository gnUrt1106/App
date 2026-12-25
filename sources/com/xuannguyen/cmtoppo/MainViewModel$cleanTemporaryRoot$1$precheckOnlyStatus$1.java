package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.IShellBridge;
import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Ref$BooleanRef $dispatched;
    public final /* synthetic */ boolean $wasAlreadyVerifiedReady;
    public int I$0;
    public int I$1;
    public /* synthetic */ Object L$0;
    public IShellBridge L$1;
    public Ref$ObjectRef L$2;
    public String L$6;
    public MainViewModel L$7;
    public File L$8;
    public byte label;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1(MainViewModel mainViewModel, boolean z, Ref$BooleanRef ref$BooleanRef, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mainViewModel;
        this.$wasAlreadyVerifiedReady = z;
        this.$dispatched = ref$BooleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1 mainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1 = new MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1(this.this$0, this.$wasAlreadyVerifiedReady, this.$dispatched, continuation);
        mainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1.L$0 = obj;
        return mainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:136:0x0273  */
    /* JADX WARN: Code duplicated, block: B:142:0x0296  */
    /* JADX WARN: Code duplicated, block: B:143:0x029a  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d0  */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x028c, code lost:
    
        if (r13.syncTimeline(r4, false, r17) == r2) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0079, code lost:
    
        if (r0 == r2) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008d, code lost:
    
        if (r0 == r2) goto L138;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 762
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
