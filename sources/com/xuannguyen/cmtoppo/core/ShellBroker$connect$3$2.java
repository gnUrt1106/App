package com.xuannguyen.cmtoppo.core;

import androidx.compose.runtime.MutableState;
import com.xuannguyen.cmtoppo.ui.WorkflowState;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ShellBroker$connect$3$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object L$0;
    public boolean label;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShellBroker$connect$3$2(boolean z, WorkflowState workflowState, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 6;
        this.label = z;
        this.L$0 = workflowState;
        this.this$0 = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.this$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ShellBroker$connect$3$2 shellBroker$connect$3$2 = new ShellBroker$connect$3$2((ShellBroker) obj2, continuation, (byte) 0);
                shellBroker$connect$3$2.L$0 = obj;
                return shellBroker$connect$3$2;
            case 1:
                ShellBroker$connect$3$2 shellBroker$connect$3$3 = new ShellBroker$connect$3$2((JobReconciler) obj2, continuation, (byte) 1);
                shellBroker$connect$3$3.L$0 = obj;
                return shellBroker$connect$3$3;
            case 2:
                return new ShellBroker$connect$3$2(this.L$0, obj2, continuation, (byte) 2);
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                return new ShellBroker$connect$3$2((ShellBroker) obj2, this.L$0, continuation, (byte) 3);
            case 4:
                return new ShellBroker$connect$3$2((ShellBroker) obj2, this.L$0, continuation, (byte) 4);
            case 5:
                return new ShellBroker$connect$3$2((ShellBroker) obj2, this.L$0, continuation, (byte) 5);
            case 6:
                return new ShellBroker$connect$3$2(this.label, (WorkflowState) this.L$0, (MutableState) obj2, continuation);
            case 7:
                return new ShellBroker$connect$3$2(this.L$0, obj2, continuation, (byte) 7);
            default:
                ShellBroker$connect$3$2 shellBroker$connect$3$4 = new ShellBroker$connect$3$2((FlowCollector) obj2, continuation, (byte) 8);
                shellBroker$connect$3$4.L$0 = obj;
                return shellBroker$connect$3$4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return ((ShellBroker$connect$3$2) create((Integer) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 1:
                return ((ShellBroker$connect$3$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 2:
                return ((ShellBroker$connect$3$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                return ((ShellBroker$connect$3$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 4:
                return ((ShellBroker$connect$3$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 5:
                return ((ShellBroker$connect$3$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 6:
                ((ShellBroker$connect$3$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                return unit;
            case 7:
                return ((ShellBroker$connect$3$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            default:
                return ((ShellBroker$connect$3$2) create(obj, (Continuation) obj2)).invokeSuspend(unit);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0063 -> B:26:0x0067). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 512
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.ShellBroker$connect$3$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ShellBroker$connect$3$2(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.L$0 = obj;
        this.this$0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ShellBroker$connect$3$2(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.this$0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ShellBroker$connect$3$2(ShellBroker shellBroker, Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.this$0 = shellBroker;
        this.L$0 = obj;
    }
}
