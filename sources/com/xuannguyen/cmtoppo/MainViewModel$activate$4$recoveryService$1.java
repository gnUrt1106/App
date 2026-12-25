package com.xuannguyen.cmtoppo;

import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProvider;
import androidx.compose.material3.TooltipStateImpl;
import androidx.compose.runtime.ProduceStateScopeImpl;
import com.xuannguyen.cmtoppo.core.ShellBroker;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlowImpl;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$activate$4$recoveryService$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Object $action;
    public final /* synthetic */ byte $r8$classId;
    public Object L$0;
    public byte label;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainViewModel$activate$4$recoveryService$1(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$action = obj;
        this.this$0 = obj2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.this$0;
        Object obj3 = this.$action;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                MainViewModel$activate$4$recoveryService$1 mainViewModel$activate$4$recoveryService$1 = new MainViewModel$activate$4$recoveryService$1((String) obj3, (MainViewModel) obj2, continuation, (byte) 0);
                mainViewModel$activate$4$recoveryService$1.L$0 = obj;
                return mainViewModel$activate$4$recoveryService$1;
            case 1:
                MainViewModel$activate$4$recoveryService$1 mainViewModel$activate$4$recoveryService$2 = new MainViewModel$activate$4$recoveryService$1((Job) obj3, (Function2) obj2, continuation, (byte) 1);
                mainViewModel$activate$4$recoveryService$2.L$0 = obj;
                return mainViewModel$activate$4$recoveryService$2;
            case 2:
                return new MainViewModel$activate$4$recoveryService$1((TextContextMenuToolbarHandlerNode) obj3, (TextContextMenuProvider) obj2, continuation, (byte) 2);
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                return new MainViewModel$activate$4$recoveryService$1((StateFlowImpl) obj3, (TooltipStateImpl) obj2, continuation, (byte) 3);
            case 4:
                MainViewModel$activate$4$recoveryService$1 mainViewModel$activate$4$recoveryService$3 = new MainViewModel$activate$4$recoveryService$1((CoroutineContext) obj3, (Flow) obj2, continuation, (byte) 4);
                mainViewModel$activate$4$recoveryService$3.L$0 = obj;
                return mainViewModel$activate$4$recoveryService$3;
            default:
                MainViewModel$activate$4$recoveryService$1 mainViewModel$activate$4$recoveryService$4 = new MainViewModel$activate$4$recoveryService$1((CompletableDeferredImpl) obj3, (ShellBroker) obj2, continuation, (byte) 5);
                mainViewModel$activate$4$recoveryService$4.L$0 = obj;
                return mainViewModel$activate$4$recoveryService$4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return ((MainViewModel$activate$4$recoveryService$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 1:
                return ((MainViewModel$activate$4$recoveryService$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 2:
                return ((MainViewModel$activate$4$recoveryService$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                return ((MainViewModel$activate$4$recoveryService$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 4:
                return ((MainViewModel$activate$4$recoveryService$1) create((ProduceStateScopeImpl) obj, (Continuation) obj2)).invokeSuspend(unit);
            default:
                return ((MainViewModel$activate$4$recoveryService$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    /* JADX WARN: Code duplicated, block: B:159:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    /* JADX WARN: Code duplicated, block: B:97:0x0168  */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x021e, code lost:
    
        if (r12 == r0) goto L150;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0062 -> B:12:0x002e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 564
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.MainViewModel$activate$4$recoveryService$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
