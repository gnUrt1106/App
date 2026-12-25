package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class WorkflowUiKt$WorkflowContent$28$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean $needsStage2RebootCountdown;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ Object $stage2RebootWaitSeconds$delegate;
    public boolean label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkflowUiKt$WorkflowContent$28$1(TextFieldSelectionManager textFieldSelectionManager, boolean z, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 2;
        this.$stage2RebootWaitSeconds$delegate = textFieldSelectionManager;
        this.$needsStage2RebootCountdown = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        boolean z = this.$needsStage2RebootCountdown;
        Object obj2 = this.$stage2RebootWaitSeconds$delegate;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return new WorkflowUiKt$WorkflowContent$28$1(z, (ParcelableSnapshotMutableIntState) obj2, continuation, (byte) 0);
            case 1:
                return new WorkflowUiKt$WorkflowContent$28$1(z, (ParcelableSnapshotMutableIntState) obj2, continuation, (byte) 1);
            default:
                return new WorkflowUiKt$WorkflowContent$28$1((TextFieldSelectionManager) obj2, z, continuation);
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
        }
        return ((WorkflowUiKt$WorkflowContent$28$1) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ef  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00ab -> B:38:0x00af). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00e2 -> B:53:0x00e6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.ui.WorkflowUiKt$WorkflowContent$28$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ WorkflowUiKt$WorkflowContent$28$1(boolean z, ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$needsStage2RebootCountdown = z;
        this.$stage2RebootWaitSeconds$delegate = parcelableSnapshotMutableIntState;
    }
}
