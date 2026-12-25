package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter;
import androidx.compose.runtime.MutableState;
import com.xuannguyen.cmtoppo.MainViewModel;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda29 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ UeWorkflowUiKt$$ExternalSyntheticLambda29(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                boolean z = this.f$0;
                MutableState mutableState = (MutableState) this.f$1;
                if (!z) {
                    mutableState.setValue("deep");
                }
                break;
            case 1:
                boolean z2 = this.f$0;
                Function0 function0 = (Function0) this.f$1;
                if (z2) {
                    function0.invoke();
                }
                break;
            case 2:
                boolean z3 = this.f$0;
                AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter = (AndroidLegacyPlatformTextInputServiceAdapter) this.f$1;
                if (z3) {
                    SharedFlowImpl sharedFlowImplMutableSharedFlow$default = androidLegacyPlatformTextInputServiceAdapter.backingStylusHandwritingTrigger;
                    if (sharedFlowImplMutableSharedFlow$default == null) {
                        sharedFlowImplMutableSharedFlow$default = StateFlowKt.MutableSharedFlow$default(2, BufferOverflow.DROP_LATEST);
                        androidLegacyPlatformTextInputServiceAdapter.backingStylusHandwritingTrigger = sharedFlowImplMutableSharedFlow$default;
                    }
                    sharedFlowImplMutableSharedFlow$default.tryEmit(unit);
                }
                break;
            default:
                ((MainViewModel) this.f$1).receiptWarning$delegate.setValue(Boolean.valueOf(!this.f$0));
                break;
        }
        return unit;
    }
}
