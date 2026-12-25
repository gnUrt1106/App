package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda212 implements Function2 {
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ byte f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        WorkflowState workflowState = this.f$0;
        boolean z = this.f$1;
        Function1 function1 = this.f$2;
        int i = this.f$3;
        ((Integer) obj2).getClass();
        UeWorkflowUiKt.UeInstallProgressCard(Updater.updateChangedFlags(i | 1), this.f$4, (Composer) obj, workflowState, function1, z);
        return Unit.INSTANCE;
    }
}
