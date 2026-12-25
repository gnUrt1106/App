package com.xuannguyen.cmtoppo;

import androidx.compose.foundation.gestures.DragGestureNode;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.service.DebugSessionHandle;
import com.xuannguyen.cmtoppo.service.SupportTicket;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StartedWhileSubscribed;
import kotlinx.coroutines.flow.StateFlowImpl;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$sendTicketReply$1 extends SuspendLambda implements Function2 {
    public Object $activeDebug;
    public /* synthetic */ Object $current;
    public final /* synthetic */ byte $r8$classId;
    public Object $trimmed;
    public byte label;
    public Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainViewModel$sendTicketReply$1(Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$activeDebug = obj;
        this.this$0 = obj2;
        this.$current = obj3;
        this.$trimmed = obj4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                return new MainViewModel$sendTicketReply$1((DebugSessionHandle) this.$activeDebug, (MainViewModel) this.this$0, (SupportTicket) this.$current, (String) this.$trimmed, continuation, (byte) 0);
            case 1:
                MainViewModel$sendTicketReply$1 mainViewModel$sendTicketReply$1 = new MainViewModel$sendTicketReply$1(this.$current, this.$trimmed, continuation, (byte) 1);
                mainViewModel$sendTicketReply$1.this$0 = obj;
                return mainViewModel$sendTicketReply$1;
            case 2:
                MainViewModel$sendTicketReply$1 mainViewModel$sendTicketReply$2 = new MainViewModel$sendTicketReply$1((DragGestureNode) this.$trimmed, continuation);
                mainViewModel$sendTicketReply$2.$current = obj;
                return mainViewModel$sendTicketReply$2;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                return new MainViewModel$sendTicketReply$1(this.$current, this.$trimmed, continuation, (byte) 3);
            case 4:
                MainViewModel$sendTicketReply$1 mainViewModel$sendTicketReply$3 = new MainViewModel$sendTicketReply$1((Function1) this.this$0, (AtomicReference) this.$current, (Function2) this.$trimmed, continuation);
                mainViewModel$sendTicketReply$3.$activeDebug = obj;
                return mainViewModel$sendTicketReply$3;
            case 5:
                return new MainViewModel$sendTicketReply$1(this.$current, this.$trimmed, continuation, (byte) 5);
            case 6:
                MainViewModel$sendTicketReply$1 mainViewModel$sendTicketReply$4 = new MainViewModel$sendTicketReply$1((MainViewModel) this.this$0, continuation);
                mainViewModel$sendTicketReply$4.$current = obj;
                return mainViewModel$sendTicketReply$4;
            case 7:
                MainViewModel$sendTicketReply$1 mainViewModel$sendTicketReply$5 = new MainViewModel$sendTicketReply$1((MainViewModel) this.this$0, (File) this.$trimmed, continuation);
                mainViewModel$sendTicketReply$5.$current = obj;
                return mainViewModel$sendTicketReply$5;
            default:
                return new MainViewModel$sendTicketReply$1((StartedWhileSubscribed) this.$activeDebug, (Flow) this.this$0, (StateFlowImpl) this.$current, (Float) this.$trimmed, continuation, (byte) 8);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return ((MainViewModel$sendTicketReply$1) create(coroutineScope, continuation)).invokeSuspend(unit);
            case 1:
                ((MainViewModel$sendTicketReply$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            case 2:
                return ((MainViewModel$sendTicketReply$1) create(coroutineScope, continuation)).invokeSuspend(unit);
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                return ((MainViewModel$sendTicketReply$1) create(coroutineScope, continuation)).invokeSuspend(unit);
            case 4:
                return ((MainViewModel$sendTicketReply$1) create(coroutineScope, continuation)).invokeSuspend(unit);
            case 5:
                return ((MainViewModel$sendTicketReply$1) create(coroutineScope, continuation)).invokeSuspend(unit);
            case 6:
                return ((MainViewModel$sendTicketReply$1) create(coroutineScope, continuation)).invokeSuspend(unit);
            case 7:
                return ((MainViewModel$sendTicketReply$1) create(coroutineScope, continuation)).invokeSuspend(unit);
            default:
                return ((MainViewModel$sendTicketReply$1) create(coroutineScope, continuation)).invokeSuspend(unit);
        }
    }

    /* JADX WARN: Code duplicated, block: B:341:0x0681 A[PHI: r2 r3
      0x0681: PHI (r2v7 kotlinx.coroutines.CoroutineScope) = 
      (r2v5 kotlinx.coroutines.CoroutineScope)
      (r2v6 kotlinx.coroutines.CoroutineScope)
      (r2v6 kotlinx.coroutines.CoroutineScope)
      (r2v13 kotlinx.coroutines.CoroutineScope)
     binds: [B:340:0x0671, B:347:0x06bf, B:349:0x06df, B:337:0x064a] A[DONT_GENERATE, DONT_INLINE]
      0x0681: PHI (r3v7 kotlin.jvm.internal.Ref$FloatRef) = 
      (r3v5 kotlin.jvm.internal.Ref$FloatRef)
      (r3v6 kotlin.jvm.internal.Ref$FloatRef)
      (r3v6 kotlin.jvm.internal.Ref$FloatRef)
      (r3v13 kotlin.jvm.internal.Ref$FloatRef)
     binds: [B:340:0x0671, B:347:0x06bf, B:349:0x06df, B:337:0x064a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:343:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:346:0x06ba A[PHI: r2 r3
      0x06ba: PHI (r2v6 kotlinx.coroutines.CoroutineScope) = (r2v7 kotlinx.coroutines.CoroutineScope), (r2v10 kotlinx.coroutines.CoroutineScope) binds: [B:344:0x06b7, B:339:0x0660] A[DONT_GENERATE, DONT_INLINE]
      0x06ba: PHI (r3v6 kotlin.jvm.internal.Ref$FloatRef) = (r3v7 kotlin.jvm.internal.Ref$FloatRef), (r3v10 kotlin.jvm.internal.Ref$FloatRef) binds: [B:344:0x06b7, B:339:0x0660] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:348:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:351:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:378:0x0743 A[Catch: all -> 0x070c, Exception -> 0x070f, TryCatch #15 {Exception -> 0x070f, blocks: (B:357:0x0704, B:364:0x0719, B:376:0x073f, B:378:0x0743, B:380:0x0752, B:381:0x075a, B:382:0x0765, B:367:0x0722, B:369:0x0728, B:373:0x0736, B:387:0x076c), top: B:430:0x06fe }] */
    /* JADX WARN: Code duplicated, block: B:380:0x0752 A[Catch: all -> 0x070c, Exception -> 0x070f, TryCatch #15 {Exception -> 0x070f, blocks: (B:357:0x0704, B:364:0x0719, B:376:0x073f, B:378:0x0743, B:380:0x0752, B:381:0x075a, B:382:0x0765, B:367:0x0722, B:369:0x0728, B:373:0x0736, B:387:0x076c), top: B:430:0x06fe }] */
    /* JADX WARN: Code duplicated, block: B:381:0x075a A[Catch: all -> 0x070c, Exception -> 0x070f, TryCatch #15 {Exception -> 0x070f, blocks: (B:357:0x0704, B:364:0x0719, B:376:0x073f, B:378:0x0743, B:380:0x0752, B:381:0x075a, B:382:0x0765, B:367:0x0722, B:369:0x0728, B:373:0x0736, B:387:0x076c), top: B:430:0x06fe }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v4, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r3v109 */
    /* JADX WARN: Type inference failed for: r3v14, types: [byte] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.lang.Object, kotlinx.coroutines.CoroutineScope] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r5v61 */
    /* JADX WARN: Type inference failed for: r5v62 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v46 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:316:0x060e -> B:291:0x05a5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:321:0x0618 -> B:291:0x05a5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:325:0x0626 -> B:291:0x05a5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:329:0x0638 -> B:291:0x05a5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:331:0x063c -> B:291:0x05a5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:347:0x06bf -> B:341:0x0681). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:349:0x06df -> B:341:0x0681). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2044
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.MainViewModel$sendTicketReply$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$sendTicketReply$1(MainViewModel mainViewModel, File file, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 7;
        this.this$0 = mainViewModel;
        this.$trimmed = file;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$sendTicketReply$1(MainViewModel mainViewModel, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 6;
        this.this$0 = mainViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$sendTicketReply$1(DragGestureNode dragGestureNode, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 2;
        this.$trimmed = dragGestureNode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainViewModel$sendTicketReply$1(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$current = obj;
        this.$trimmed = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$sendTicketReply$1(Function1 function1, AtomicReference atomicReference, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 4;
        this.this$0 = function1;
        this.$current = atomicReference;
        this.$trimmed = function2;
    }
}
