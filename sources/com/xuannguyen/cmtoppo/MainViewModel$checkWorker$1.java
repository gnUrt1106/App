package com.xuannguyen.cmtoppo;

import android.content.Context;
import android.net.Uri;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.gestures.ScrollingLogic$nestedScrollScope$1;
import androidx.compose.material3.internal.AnchoredDraggableState$draggableState$1$dragScope$1;
import androidx.compose.material3.internal.MapDraggableAnchors;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProduceStateScopeImpl;
import androidx.lifecycle.Lifecycle;
import com.xuannguyen.cmtoppo.core.JobReconciler;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellBroker$connect$3$2;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.VivoFlashOrchestrator$ZaloAudioLaunchOutcome$Completed;
import com.xuannguyen.cmtoppo.lab.RemoteLabAdbHelper;
import com.xuannguyen.cmtoppo.lab.RemoteLabLease;
import com.xuannguyen.cmtoppo.lab.RemoteLabService;
import com.xuannguyen.cmtoppo.lab.RemoteLabState;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt$RemoteSupportScreen$6$1$1;
import com.xuannguyen.cmtoppo.ui.WorkflowState;
import java.io.File;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.MediaType;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$checkWorker$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Object $j;
    public final /* synthetic */ byte $r8$classId;
    public Object L$0;
    public boolean label;
    public Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$checkWorker$1(MainViewModel mainViewModel, RomProfile romProfile, Ref$ObjectRef ref$ObjectRef, boolean z, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 24;
        this.this$0 = mainViewModel;
        this.L$0 = romProfile;
        this.$j = ref$ObjectRef;
        this.label = z;
    }

    private final Object invokeSuspend$com$xuannguyen$cmtoppo$lab$RemoteLabUiKt$RemoteLabOverlay$3$1(Object obj) throws Throwable {
        Context context = (Context) this.$j;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        boolean z = this.label;
        Continuation continuation = null;
        byte b = 1;
        if (!z) {
            ResultKt.throwOnFailure(obj);
            if (!((RemoteLabState) ((MutableState) this.this$0).getValue()).getActive()) {
                DefaultScheduler defaultScheduler = Dispatchers.Default;
                DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                RemoteLabUiKt$RemoteSupportScreen$6$1$1 remoteLabUiKt$RemoteSupportScreen$6$1$1 = new RemoteLabUiKt$RemoteSupportScreen$6$1$1(context, continuation, b);
                this.L$0 = coroutineScope;
                this.label = true;
                obj = DelayKt.withContext(defaultIoScheduler, remoteLabUiKt$RemoteSupportScreen$6$1$1, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.INSTANCE;
        }
        if (!z) {
            Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (((RemoteLabLease) obj) != null) {
            try {
                MediaType mediaType = RemoteLabService.JSON_MEDIA;
                RemoteLabUiKt.resume$app(context);
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
        }
        return Unit.INSTANCE;
    }

    private final Object invokeSuspend$com$xuannguyen$cmtoppo$lab$RemoteLabUiKt$RemoteSupportScreen$refreshLocalState$1(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        boolean z = this.label;
        if (!z) {
            ResultKt.throwOnFailure(obj);
            ExecutorService executorService = RemoteLabAdbHelper.nsdExecutor;
            boolean zIsPaired = RemoteLabAdbHelper.isPaired((Context) this.L$0);
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            HandlerContext handlerContext = MainDispatcherLoader.dispatcher;
            ShellBroker$connect$3$2 shellBroker$connect$3$2 = new ShellBroker$connect$3$2(zIsPaired, (WorkflowState) this.this$0, (MutableState) this.$j, (Continuation) null);
            this.label = true;
            if (DelayKt.withContext(handlerContext, shellBroker$connect$3$2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (!z) {
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.$j;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return new MainViewModel$checkWorker$1(this.this$0, obj2, continuation, (byte) 0);
            case 1:
                MainViewModel$checkWorker$1 mainViewModel$checkWorker$1 = new MainViewModel$checkWorker$1(this.this$0, obj2, continuation, (byte) 1);
                mainViewModel$checkWorker$1.L$0 = obj;
                return mainViewModel$checkWorker$1;
            case 2:
                return new MainViewModel$checkWorker$1(this.L$0, this.this$0, obj2, continuation, (byte) 2);
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                return new MainViewModel$checkWorker$1(this.L$0, this.this$0, obj2, continuation, (byte) 3);
            case 4:
                MainViewModel$checkWorker$1 mainViewModel$checkWorker$2 = new MainViewModel$checkWorker$1(this.this$0, obj2, continuation, (byte) 4);
                mainViewModel$checkWorker$2.L$0 = obj;
                return mainViewModel$checkWorker$2;
            case 5:
                return new MainViewModel$checkWorker$1(this.L$0, this.this$0, obj2, continuation, (byte) 5);
            case 6:
                MainViewModel$checkWorker$1 mainViewModel$checkWorker$3 = new MainViewModel$checkWorker$1(this.this$0, obj2, continuation, (byte) 6);
                mainViewModel$checkWorker$3.L$0 = obj;
                return mainViewModel$checkWorker$3;
            case 7:
                MainViewModel$checkWorker$1 mainViewModel$checkWorker$4 = new MainViewModel$checkWorker$1(this.this$0, obj2, continuation, (byte) 7);
                mainViewModel$checkWorker$4.L$0 = obj;
                return mainViewModel$checkWorker$4;
            case 8:
                MainViewModel$checkWorker$1 mainViewModel$checkWorker$5 = new MainViewModel$checkWorker$1(this.this$0, obj2, continuation, (byte) 8);
                mainViewModel$checkWorker$5.L$0 = obj;
                return mainViewModel$checkWorker$5;
            case 9:
                MainViewModel$checkWorker$1 mainViewModel$checkWorker$6 = new MainViewModel$checkWorker$1(this.this$0, obj2, continuation, (byte) 9);
                mainViewModel$checkWorker$6.L$0 = obj;
                return mainViewModel$checkWorker$6;
            case 10:
                return new MainViewModel$checkWorker$1(this.L$0, this.this$0, obj2, continuation, (byte) 10);
            case 11:
                return new MainViewModel$checkWorker$1(this.L$0, this.this$0, obj2, continuation, (byte) 11);
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                MainViewModel$checkWorker$1 mainViewModel$checkWorker$7 = new MainViewModel$checkWorker$1(this.this$0, obj2, continuation, (byte) 12);
                mainViewModel$checkWorker$7.L$0 = obj;
                return mainViewModel$checkWorker$7;
            case 13:
                return new MainViewModel$checkWorker$1(this.L$0, this.this$0, obj2, continuation, (byte) 13);
            case 14:
                MainViewModel$checkWorker$1 mainViewModel$checkWorker$8 = new MainViewModel$checkWorker$1(this.this$0, obj2, continuation, (byte) 14);
                mainViewModel$checkWorker$8.L$0 = obj;
                return mainViewModel$checkWorker$8;
            case 15:
                MainViewModel$checkWorker$1 mainViewModel$checkWorker$9 = new MainViewModel$checkWorker$1(this.this$0, obj2, continuation, (byte) 15);
                mainViewModel$checkWorker$9.L$0 = obj;
                return mainViewModel$checkWorker$9;
            case 16:
                MainViewModel$checkWorker$1 mainViewModel$checkWorker$10 = new MainViewModel$checkWorker$1(this.this$0, obj2, continuation, (byte) 16);
                mainViewModel$checkWorker$10.L$0 = obj;
                return mainViewModel$checkWorker$10;
            case 17:
                MainViewModel$checkWorker$1 mainViewModel$checkWorker$11 = new MainViewModel$checkWorker$1(this.this$0, obj2, continuation, (byte) 17);
                mainViewModel$checkWorker$11.L$0 = obj;
                return mainViewModel$checkWorker$11;
            case 18:
                return new MainViewModel$checkWorker$1((BufferedChannel) obj2, continuation);
            case 19:
                Lifecycle lifecycle = (Lifecycle) this.this$0;
                Lifecycle.State state = Lifecycle.State.DESTROYED;
                MainViewModel$checkWorker$1 mainViewModel$checkWorker$12 = new MainViewModel$checkWorker$1(lifecycle, (Function2) obj2, continuation);
                mainViewModel$checkWorker$12.L$0 = obj;
                return mainViewModel$checkWorker$12;
            case 20:
                return new MainViewModel$checkWorker$1((MainViewModel) this.this$0, this.label, (VivoFlashOrchestrator$ZaloAudioLaunchOutcome$Completed) this.L$0, (String) obj2, continuation);
            case 21:
                return new MainViewModel$checkWorker$1((MainViewModel) this.this$0, (File) obj2, (Uri) this.L$0, continuation);
            case 22:
                return new MainViewModel$checkWorker$1((MainViewModel) this.this$0, (String) this.L$0, (String) obj2, continuation);
            case 23:
                MainViewModel$checkWorker$1 mainViewModel$checkWorker$13 = new MainViewModel$checkWorker$1(this.this$0, obj2, continuation, (byte) 23);
                mainViewModel$checkWorker$13.L$0 = obj;
                return mainViewModel$checkWorker$13;
            case 24:
                return new MainViewModel$checkWorker$1((MainViewModel) this.this$0, (RomProfile) this.L$0, (Ref$ObjectRef) obj2, this.label, continuation);
            case 25:
                return new MainViewModel$checkWorker$1((JobReconciler) this.L$0, (File) obj2, (RomProfile) this.this$0, continuation);
            case 26:
                MainViewModel$checkWorker$1 mainViewModel$checkWorker$14 = new MainViewModel$checkWorker$1(this.this$0, obj2, continuation, (byte) 26);
                mainViewModel$checkWorker$14.L$0 = obj;
                return mainViewModel$checkWorker$14;
            case 27:
                return new MainViewModel$checkWorker$1(this.L$0, this.this$0, obj2, continuation, (byte) 27);
            default:
                MainViewModel$checkWorker$1 mainViewModel$checkWorker$15 = new MainViewModel$checkWorker$1(this.this$0, obj2, continuation, (byte) 28);
                mainViewModel$checkWorker$15.L$0 = obj;
                return mainViewModel$checkWorker$15;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return ((MainViewModel$checkWorker$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 1:
                return ((MainViewModel$checkWorker$1) create((ProduceStateScopeImpl) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 2:
                return ((MainViewModel$checkWorker$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                return ((MainViewModel$checkWorker$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 4:
                return ((MainViewModel$checkWorker$1) create((ScrollScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 5:
                return ((MainViewModel$checkWorker$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 6:
                return ((MainViewModel$checkWorker$1) create((AnchoredDraggableState$draggableState$1$dragScope$1) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 7:
                return ((MainViewModel$checkWorker$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 8:
                return ((MainViewModel$checkWorker$1) create((ScrollingLogic$nestedScrollScope$1) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 9:
                return ((MainViewModel$checkWorker$1) create((ScrollScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 10:
                return ((MainViewModel$checkWorker$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 11:
                return ((MainViewModel$checkWorker$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                return ((MainViewModel$checkWorker$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 13:
                return ((MainViewModel$checkWorker$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 14:
                return ((MainViewModel$checkWorker$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 15:
                return ((MainViewModel$checkWorker$1) create((MapDraggableAnchors) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 16:
                return ((MainViewModel$checkWorker$1) create((Pair) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 17:
                return ((MainViewModel$checkWorker$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 18:
                return ((MainViewModel$checkWorker$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 19:
                return ((MainViewModel$checkWorker$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 20:
                return ((MainViewModel$checkWorker$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 21:
                return ((MainViewModel$checkWorker$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 22:
                return ((MainViewModel$checkWorker$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 23:
                return ((MainViewModel$checkWorker$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 24:
                ((MainViewModel$checkWorker$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                return unit;
            case 25:
                return ((MainViewModel$checkWorker$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 26:
                return ((MainViewModel$checkWorker$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            case 27:
                return ((MainViewModel$checkWorker$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
            default:
                return ((MainViewModel$checkWorker$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x024d */
    /* JADX WARN: Code duplicated, block: B:109:0x026e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0278 A[Catch: all -> 0x024d, TryCatch #7 {, blocks: (B:100:0x0247, B:110:0x0270, B:112:0x0278, B:113:0x0285, B:120:0x0295, B:107:0x0262, B:122:0x0298, B:124:0x029d, B:125:0x029e, B:106:0x025e, B:114:0x0286, B:116:0x028c), top: B:449:0x023b, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x028c A[Catch: all -> 0x029c, TRY_LEAVE, TryCatch #13 {all -> 0x029c, blocks: (B:114:0x0286, B:116:0x028c), top: B:455:0x0286, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0298 A[Catch: all -> 0x024d, TryCatch #7 {, blocks: (B:100:0x0247, B:110:0x0270, B:112:0x0278, B:113:0x0285, B:120:0x0295, B:107:0x0262, B:122:0x0298, B:124:0x029d, B:125:0x029e, B:106:0x025e, B:114:0x0286, B:116:0x028c), top: B:449:0x023b, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:231:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:455:0x0286 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:116:0x028c, B:119:0x0294], limit reached: 507 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v124 */
    /* JADX WARN: Type inference failed for: r1v125 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3, types: [com.xuannguyen.cmtoppo.MainViewModel] */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r3v100 */
    /* JADX WARN: Type inference failed for: r3v74 */
    /* JADX WARN: Type inference failed for: r3v75, types: [java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r3v76, types: [java.lang.Throwable, java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.xuannguyen.cmtoppo.MainViewModel] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [com.xuannguyen.cmtoppo.MainViewModel] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.xuannguyen.cmtoppo.MainViewModel] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.xuannguyen.cmtoppo.MainViewModel] */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.xuannguyen.cmtoppo.MainViewModel] */
    /* JADX WARN: Type inference failed for: r5v74 */
    /* JADX WARN: Type inference failed for: r5v75 */
    /* JADX WARN: Type inference failed for: r5v76 */
    /* JADX WARN: Type inference failed for: r5v77 */
    /* JADX WARN: Type inference failed for: r5v78 */
    /* JADX WARN: Type inference failed for: r5v79 */
    /* JADX WARN: Type inference failed for: r5v80 */
    /* JADX WARN: Type inference failed for: r5v81 */
    /* JADX WARN: Type inference failed for: r5v82 */
    /* JADX WARN: Type inference failed for: r5v83 */
    /* JADX WARN: Type inference failed for: r5v84 */
    /* JADX WARN: Type inference failed for: r5v85 */
    /* JADX WARN: Type inference failed for: r5v86 */
    /* JADX WARN: Type inference failed for: r5v87 */
    /* JADX WARN: Type inference failed for: r5v88 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v23, types: [kotlinx.coroutines.channels.BufferedChannel] */
    /* JADX WARN: Type inference failed for: r6v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v25, types: [kotlinx.coroutines.channels.Channel] */
    /* JADX WARN: Type inference failed for: r6v42, types: [kotlinx.coroutines.AbstractCoroutine, kotlinx.coroutines.channels.ProducerCoroutine] */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x026c -> B:110:0x0270). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2378
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.MainViewModel$checkWorker$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$checkWorker$1(Lifecycle lifecycle, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 19;
        Lifecycle.State state = Lifecycle.State.DESTROYED;
        this.this$0 = lifecycle;
        this.$j = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$checkWorker$1(MainViewModel mainViewModel, File file, Uri uri, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 21;
        this.this$0 = mainViewModel;
        this.$j = file;
        this.L$0 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$checkWorker$1(MainViewModel mainViewModel, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 22;
        this.this$0 = mainViewModel;
        this.L$0 = str;
        this.$j = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$checkWorker$1(MainViewModel mainViewModel, boolean z, VivoFlashOrchestrator$ZaloAudioLaunchOutcome$Completed vivoFlashOrchestrator$ZaloAudioLaunchOutcome$Completed, String str, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 20;
        this.this$0 = mainViewModel;
        this.label = z;
        this.L$0 = vivoFlashOrchestrator$ZaloAudioLaunchOutcome$Completed;
        this.$j = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$checkWorker$1(JobReconciler jobReconciler, File file, RomProfile romProfile, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 25;
        this.L$0 = jobReconciler;
        this.$j = file;
        this.this$0 = romProfile;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainViewModel$checkWorker$1(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.L$0 = obj;
        this.this$0 = obj2;
        this.$j = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainViewModel$checkWorker$1(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.this$0 = obj;
        this.$j = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$checkWorker$1(BufferedChannel bufferedChannel, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 18;
        this.$j = bufferedChannel;
    }
}
