package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda345 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ Long f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ String f$6;
    public /* synthetic */ long f$7;
    public /* synthetic */ Function1 f$8;
    public /* synthetic */ Function2 f$9;

    public /* synthetic */ UeWorkflowUiKt$$ExternalSyntheticLambda345(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws CloneNotSupportedException {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = this.f$0;
                String str = this.f$1;
                Long l = this.f$2;
                String str2 = this.f$3;
                String str3 = this.f$4;
                boolean z = this.f$5;
                String str4 = this.f$6;
                long j = this.f$7;
                Function1 function1 = this.f$8;
                Function2 function2 = this.f$9;
                int i = this.f$10;
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.m685UeIntlUsdtSectionlmFMXvc(workflowState, str, l, str2, str3, z, str4, j, function1, function2, (Composer) obj, Updater.updateChangedFlags(i | 1));
                break;
            default:
                WorkflowState workflowState2 = this.f$0;
                String str5 = this.f$1;
                Long l2 = this.f$2;
                String str6 = this.f$3;
                String str7 = this.f$4;
                boolean z2 = this.f$5;
                String str8 = this.f$6;
                long j2 = this.f$7;
                Function1 function3 = this.f$8;
                Function2 function4 = this.f$9;
                int i2 = this.f$10;
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.m685UeIntlUsdtSectionlmFMXvc(workflowState2, str5, l2, str6, str7, z2, str8, j2, function3, function4, (Composer) obj, Updater.updateChangedFlags(i2 | 1));
                break;
        }
        return unit;
    }
}
