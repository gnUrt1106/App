package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda38 implements Function3 {
    public final /* synthetic */ byte $r8$classId = 1;
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Function3 f$3;
    public /* synthetic */ Function0 f$4;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda38(WorkflowState workflowState, String str, Function1 function1, Function3 function3, Function0 function0) {
        this.f$0 = workflowState;
        this.f$1 = str;
        this.f$2 = function1;
        this.f$3 = function3;
        this.f$4 = function0;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = this.f$0;
                String str = this.f$1;
                Function1 function1 = this.f$2;
                Function3 function3 = this.f$3;
                Function0 function0 = this.f$4;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    WorkflowUiKt.DetailSheet(workflowState, str, function1, function3, function0, composerImpl, 0);
                }
                break;
            default:
                String str2 = this.f$1;
                WorkflowState workflowState2 = this.f$0;
                Function1 function2 = this.f$2;
                Function3 function4 = this.f$3;
                Function0 function5 = this.f$4;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((LazyItemScopeImpl) obj).getClass();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 17) != 16, 1 & iIntValue2)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    if (str2.equals("recovery")) {
                        composerImpl2.startReplaceGroup(-889905620);
                        KitKt.RecoveryDetails(workflowState2, function2, composerImpl2, 0);
                    } else {
                        composerImpl2.startReplaceGroup(-889904364);
                        boolean zChanged = composerImpl2.changed(function4) | composerImpl2.changed(function5);
                        Object objRememberedValue = composerImpl2.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                            obj4 = objRememberedValue;
                            WorkflowUiKt$$ExternalSyntheticLambda40 workflowUiKt$$ExternalSyntheticLambda40 = new WorkflowUiKt$$ExternalSyntheticLambda40((byte) 3);
                            workflowUiKt$$ExternalSyntheticLambda40.f$0 = function4;
                            workflowUiKt$$ExternalSyntheticLambda40.f$1 = function5;
                            VarHandle.storeStoreFence();
                            composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda40);
                            obj4 = workflowUiKt$$ExternalSyntheticLambda40;
                        }
                        obj4 = objRememberedValue;
                        KitKt.RecoveryForm(workflowState2, (Function2) obj4, composerImpl2, 0);
                    }
                    composerImpl2.end(false);
                }
                break;
        }
        return unit;
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda38() {
    }
}
