package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda163 implements Function2 {
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ Function1 f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        WorkflowState workflowState = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        boolean z3 = this.f$3;
        Function1 function1 = this.f$4;
        Function0 function0 = this.f$5;
        Function1 function2 = this.f$6;
        int i = this.f$7;
        ((Integer) obj2).getClass();
        UeWorkflowUiKt.UePairStepsCard(workflowState, z, z2, z3, function1, function0, function2, (Composer) obj, Updater.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
