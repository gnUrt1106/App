package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.MutableState;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda85 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ Function f$4;
    public /* synthetic */ Object f$5;
    public /* synthetic */ MutableState f$6;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                boolean z = this.f$0;
                Function1 function1 = this.f$1;
                boolean z2 = this.f$2;
                Function1 function2 = this.f$3;
                Function1 function3 = (Function1) this.f$4;
                Function1 function4 = (Function1) this.f$5;
                this.f$6.setValue(Boolean.FALSE);
                if (z) {
                    function1.invoke(Boolean.TRUE);
                }
                if (z2) {
                    function2.invoke(Boolean.TRUE);
                }
                function3.invoke(Boolean.TRUE);
                function4.invoke(UiAction.Start.INSTANCE);
                break;
            default:
                boolean z3 = this.f$0;
                Function0 function0 = (Function0) this.f$4;
                Function1 function5 = this.f$1;
                boolean z4 = this.f$2;
                WorkflowState workflowState = (WorkflowState) this.f$5;
                Function1 function6 = this.f$3;
                MutableState mutableState = this.f$6;
                if (!z3) {
                    boolean z5 = workflowState.connectionReady;
                    UiAction.RunVivoGnssQuickFix runVivoGnssQuickFix = UiAction.RunVivoGnssQuickFix.INSTANCE;
                    if (!z5) {
                        function0.invoke();
                        function6.invoke(runVivoGnssQuickFix);
                    } else {
                        function5.invoke(runVivoGnssQuickFix);
                    }
                } else {
                    function0.invoke();
                    function5.invoke(new UiAction.StartVivoDeepGnss(z4 && ((Boolean) mutableState.getValue()).booleanValue()));
                }
                break;
        }
        return unit;
    }
}
