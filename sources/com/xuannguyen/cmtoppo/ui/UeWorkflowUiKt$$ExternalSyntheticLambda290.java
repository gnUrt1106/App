package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda290 implements Function2 {
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ long f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ Function1 f$7;
    public /* synthetic */ Function2 f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        WorkflowState workflowState = this.f$0;
        String str = this.f$1;
        String str2 = this.f$2;
        String str3 = this.f$3;
        long j = this.f$4;
        boolean z = this.f$5;
        boolean z2 = this.f$6;
        Function1 function1 = this.f$7;
        Function2 function2 = this.f$8;
        int i = this.f$9;
        ((Integer) obj2).getClass();
        UeWorkflowUiKt.m686UeRequestApprovalSectionNpZTi58(workflowState, str, str2, str3, j, z, z2, function1, function2, (Composer) obj, Updater.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
