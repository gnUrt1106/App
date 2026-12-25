package com.xuannguyen.cmtoppo.lab;

import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteLabUiKt$RemoteLabOverlay$2$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean $autoDismissOnConnected;
    public final /* synthetic */ Object $onDismiss;
    public final /* synthetic */ byte $r8$classId = 1;
    public final /* synthetic */ MutableState $sawPreConnected$delegate;
    public boolean $showScreen;
    public MutableState $state$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteLabUiKt$RemoteLabOverlay$2$1(boolean z, boolean z2, Function0 function0, MutableState mutableState, MutableState mutableState2, Continuation continuation) {
        super(2, continuation);
        this.$showScreen = z;
        this.$autoDismissOnConnected = z2;
        this.$onDismiss = function0;
        this.$state$delegate = mutableState;
        this.$sawPreConnected$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        MutableState mutableState = this.$sawPreConnected$delegate;
        Object obj2 = this.$onDismiss;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                MutableState mutableState2 = this.$state$delegate;
                MutableState mutableState3 = this.$sawPreConnected$delegate;
                return new RemoteLabUiKt$RemoteLabOverlay$2$1(this.$showScreen, this.$autoDismissOnConnected, (Function0) obj2, mutableState2, mutableState3, continuation);
            case 1:
                return new RemoteLabUiKt$RemoteLabOverlay$2$1(mutableState, this.$autoDismissOnConnected, (MutableInteractionSourceImpl) obj2, continuation);
            default:
                return new RemoteLabUiKt$RemoteLabOverlay$2$1(this.$autoDismissOnConnected, (Function1) obj2, this.$state$delegate, (ParcelableSnapshotMutableIntState) mutableState, continuation);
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
                ((RemoteLabUiKt$RemoteLabOverlay$2$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
            case 1:
                return ((RemoteLabUiKt$RemoteLabOverlay$2$1) create(coroutineScope, continuation)).invokeSuspend(unit);
            default:
                return ((RemoteLabUiKt$RemoteLabOverlay$2$1) create(coroutineScope, continuation)).invokeSuspend(unit);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004b -> B:19:0x004f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.lab.RemoteLabUiKt$RemoteLabOverlay$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteLabUiKt$RemoteLabOverlay$2$1(boolean z, Function1 function1, MutableState mutableState, ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState, Continuation continuation) {
        super(2, continuation);
        this.$autoDismissOnConnected = z;
        this.$onDismiss = function1;
        this.$state$delegate = mutableState;
        this.$sawPreConnected$delegate = parcelableSnapshotMutableIntState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteLabUiKt$RemoteLabOverlay$2$1(MutableState mutableState, boolean z, MutableInteractionSourceImpl mutableInteractionSourceImpl, Continuation continuation) {
        super(2, continuation);
        this.$sawPreConnected$delegate = mutableState;
        this.$autoDismissOnConnected = z;
        this.$onDismiss = mutableInteractionSourceImpl;
    }
}
