package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.text.selection.SelectableInfo;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda29 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda29(Function1 function1, int i) {
        this.$r8$classId = (byte) 0;
        this.f$0 = function1;
        this.f$1 = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                ((Function1) this.f$0).invoke(Integer.valueOf(this.f$1 == 1 ? 0 : 1));
                return Unit.INSTANCE;
            case 1:
                return Integer.valueOf(((SelectableInfo) this.f$0).textLayoutResult.multiParagraph.getLineForOffset(this.f$1));
            default:
                WorkflowState workflowState = (WorkflowState) this.f$0;
                int i = this.f$1;
                int i2 = workflowState.vivoRfVerifyRemainingSec;
                if (i2 > 0) {
                    i = i2;
                }
                return new ParcelableSnapshotMutableIntState(i);
        }
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda29(byte b) {
        this.$r8$classId = b;
    }
}
