package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.core.UeReleaseGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda72 implements Function2 {
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ UeReleaseGroup f$1;
    public /* synthetic */ Function1 f$10;
    public /* synthetic */ Function1 f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ Function0 f$6;
    public /* synthetic */ Function1 f$7;
    public /* synthetic */ Function1 f$8;
    public /* synthetic */ Function1 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        WorkflowState workflowState = this.f$0;
        UeReleaseGroup ueReleaseGroup = this.f$1;
        boolean z = this.f$2;
        boolean z2 = this.f$3;
        Function0 function0 = this.f$4;
        Function0 function1 = this.f$5;
        Function0 function2 = this.f$6;
        Function1 function3 = this.f$7;
        Function1 function4 = this.f$8;
        Function1 function5 = this.f$9;
        Function1 function6 = this.f$10;
        Function1 function7 = this.f$11;
        int i = this.f$12;
        ((Integer) obj2).getClass();
        UeWorkflowUiKt.UeUnifiedReleaseCard(workflowState, ueReleaseGroup, z, z2, function0, function1, function2, function3, function4, function5, function6, function7, (Composer) obj, Updater.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
