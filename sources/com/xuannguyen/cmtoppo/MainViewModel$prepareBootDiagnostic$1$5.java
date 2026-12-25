package com.xuannguyen.cmtoppo;

import androidx.compose.foundation.gestures.BringIntoViewSpec;
import androidx.compose.foundation.gestures.ContentInViewNode;
import androidx.compose.foundation.gestures.UpdatableAnimationState;
import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$prepareBootDiagnostic$1$5 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Object $j;
    public final /* synthetic */ byte $r8$classId = 0;
    public final /* synthetic */ Object $service;
    public final /* synthetic */ long $started;
    public /* synthetic */ Object L$0;
    public boolean label;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$prepareBootDiagnostic$1$5(long j, MainViewModel mainViewModel, IShellBridge iShellBridge, File file, Continuation continuation) {
        super(2, continuation);
        this.$started = j;
        this.this$0 = mainViewModel;
        this.$service = iShellBridge;
        this.$j = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.$j;
        Object obj3 = this.$service;
        Object obj4 = this.this$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                MainViewModel$prepareBootDiagnostic$1$5 mainViewModel$prepareBootDiagnostic$1$5 = new MainViewModel$prepareBootDiagnostic$1$5(this.$started, (MainViewModel) obj4, (IShellBridge) obj3, (File) obj2, continuation);
                mainViewModel$prepareBootDiagnostic$1$5.L$0 = obj;
                return mainViewModel$prepareBootDiagnostic$1$5;
            default:
                MainViewModel$prepareBootDiagnostic$1$5 mainViewModel$prepareBootDiagnostic$1$6 = new MainViewModel$prepareBootDiagnostic$1$5((ContentInViewNode) obj4, (UpdatableAnimationState) obj3, (BringIntoViewSpec) obj2, this.$started, continuation);
                mainViewModel$prepareBootDiagnostic$1$6.L$0 = obj;
                return mainViewModel$prepareBootDiagnostic$1$6;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                break;
        }
        return ((MainViewModel$prepareBootDiagnostic$1$5) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:53:0x0110  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x010e -> B:54:0x0112). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.MainViewModel$prepareBootDiagnostic$1$5.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$prepareBootDiagnostic$1$5(ContentInViewNode contentInViewNode, UpdatableAnimationState updatableAnimationState, BringIntoViewSpec bringIntoViewSpec, long j, Continuation continuation) {
        super(2, continuation);
        this.this$0 = contentInViewNode;
        this.$service = updatableAnimationState;
        this.$j = bringIntoViewSpec;
        this.$started = j;
    }
}
