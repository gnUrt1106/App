package com.xuannguyen.cmtoppo.lab;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.Recomposer;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2;
import androidx.lifecycle.LifecycleOwner;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteLabUiKt$RemoteSupportScreen$5$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Object $context;
    public /* synthetic */ Object $forceStep1$delegate;
    public Object $onAction;
    public Object $pairSuccessCount$delegate;
    public Object $paired$delegate;
    public final /* synthetic */ byte $r8$classId = 4;
    public final /* synthetic */ Object $scanTick$delegate;
    public boolean label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteLabUiKt$RemoteSupportScreen$5$1(Function1 function1, MutableState mutableState, Context context, MutableState mutableState2, MutableState mutableState3, ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState, Continuation continuation) {
        super(2, continuation);
        this.$onAction = function1;
        this.$pairSuccessCount$delegate = mutableState;
        this.$context = context;
        this.$paired$delegate = mutableState2;
        this.$forceStep1$delegate = mutableState3;
        this.$scanTick$delegate = parcelableSnapshotMutableIntState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.$scanTick$delegate;
        Object obj3 = this.$context;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return new RemoteLabUiKt$RemoteSupportScreen$5$1((Function1) this.$onAction, (MutableState) this.$pairSuccessCount$delegate, (Context) obj3, (MutableState) this.$paired$delegate, (MutableState) this.$forceStep1$delegate, (ParcelableSnapshotMutableIntState) obj2, continuation);
            case 1:
                RemoteLabUiKt$RemoteSupportScreen$5$1 remoteLabUiKt$RemoteSupportScreen$5$1 = new RemoteLabUiKt$RemoteSupportScreen$5$1((Channel) obj3, (Animatable) obj2, (MutableState) this.$pairSuccessCount$delegate, (MutableState) this.$paired$delegate, continuation);
                remoteLabUiKt$RemoteSupportScreen$5$1.$forceStep1$delegate = obj;
                return remoteLabUiKt$RemoteSupportScreen$5$1;
            case 2:
                RemoteLabUiKt$RemoteSupportScreen$5$1 remoteLabUiKt$RemoteSupportScreen$5$2 = new RemoteLabUiKt$RemoteSupportScreen$5$1((PointerInputScope) this.$paired$delegate, (Function3) this.$forceStep1$delegate, (Function1) this.$onAction, (Function1) obj3, (Function1) obj2, continuation);
                remoteLabUiKt$RemoteSupportScreen$5$2.$pairSuccessCount$delegate = obj;
                return remoteLabUiKt$RemoteSupportScreen$5$2;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                RemoteLabUiKt$RemoteSupportScreen$5$1 remoteLabUiKt$RemoteSupportScreen$5$3 = new RemoteLabUiKt$RemoteSupportScreen$5$1((Ref$ObjectRef) this.$pairSuccessCount$delegate, (Recomposer) this.$paired$delegate, (LifecycleOwner) this.$forceStep1$delegate, (WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2) obj3, (View) obj2, continuation);
                remoteLabUiKt$RemoteSupportScreen$5$3.$onAction = obj;
                return remoteLabUiKt$RemoteSupportScreen$5$3;
            default:
                return new RemoteLabUiKt$RemoteSupportScreen$5$1((Context) obj3, (Bitmap) this.$onAction, (MutableState) this.$forceStep1$delegate, (MutableState) obj2, continuation);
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
            case 1:
                break;
            case 2:
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                break;
        }
        return ((RemoteLabUiKt$RemoteSupportScreen$5$1) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0192  */
    /* JADX WARN: Code duplicated, block: B:76:0x019c  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ae  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [kotlinx.coroutines.Job] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v21, types: [kotlinx.coroutines.Job] */
    /* JADX WARN: Type inference failed for: r2v23, types: [kotlinx.coroutines.Job] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x0190 -> B:74:0x0194). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 576
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.lab.RemoteLabUiKt$RemoteSupportScreen$5$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteLabUiKt$RemoteSupportScreen$5$1(PointerInputScope pointerInputScope, Function3 function3, Function1 function1, Function1 function2, Function1 function4, Continuation continuation) {
        super(2, continuation);
        this.$paired$delegate = pointerInputScope;
        this.$forceStep1$delegate = function3;
        this.$onAction = function1;
        this.$context = function2;
        this.$scanTick$delegate = function4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteLabUiKt$RemoteSupportScreen$5$1(Context context, Bitmap bitmap, MutableState mutableState, MutableState mutableState2, Continuation continuation) {
        super(2, continuation);
        this.$context = context;
        this.$onAction = bitmap;
        this.$forceStep1$delegate = mutableState;
        this.$scanTick$delegate = mutableState2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteLabUiKt$RemoteSupportScreen$5$1(Ref$ObjectRef ref$ObjectRef, Recomposer recomposer, LifecycleOwner lifecycleOwner, WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2, View view, Continuation continuation) {
        super(2, continuation);
        this.$pairSuccessCount$delegate = ref$ObjectRef;
        this.$paired$delegate = recomposer;
        this.$forceStep1$delegate = lifecycleOwner;
        this.$context = windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2;
        this.$scanTick$delegate = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteLabUiKt$RemoteSupportScreen$5$1(Channel channel, Animatable animatable, MutableState mutableState, MutableState mutableState2, Continuation continuation) {
        super(2, continuation);
        this.$context = channel;
        this.$scanTick$delegate = animatable;
        this.$pairSuccessCount$delegate = mutableState;
        this.$paired$delegate = mutableState2;
    }
}
