package com.xuannguyen.cmtoppo.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.service.Access;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda60 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ WorkflowState f$0;
    public final /* synthetic */ Function1 f$1;
    public final /* synthetic */ MutableState f$2;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda60(WorkflowState workflowState, MutableState mutableState, Function1 function1) {
        this.$r8$classId = (byte) 2;
        this.f$0 = workflowState;
        this.f$2 = mutableState;
        this.f$1 = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Function1 function1 = this.f$1;
        MutableState mutableState = this.f$2;
        WorkflowState workflowState = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    boolean canResetOta = workflowState.getCanResetOta();
                    Modifier modifierTestTag = TestTagKt.testTag(companion, "confirm_ota_reset");
                    boolean zChanged = composerImpl.changed(function1);
                    Object objRememberedValue = composerImpl.rememberedValue();
                    if (zChanged || objRememberedValue == neverEqualPolicy) {
                        obj3 = objRememberedValue;
                        WorkflowUiKt$$ExternalSyntheticLambda87 workflowUiKt$$ExternalSyntheticLambda87 = new WorkflowUiKt$$ExternalSyntheticLambda87((byte) 5);
                        workflowUiKt$$ExternalSyntheticLambda87.f$0 = function1;
                        workflowUiKt$$ExternalSyntheticLambda87.f$1 = mutableState;
                        VarHandle.storeStoreFence();
                        composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda87);
                        obj3 = workflowUiKt$$ExternalSyntheticLambda87;
                    }
                    ButtonKt.TextButton((Function0) obj3, modifierTestTag, canResetOta, null, null, null, KitKt.f38lambda$1281977184, composerImpl, 805306416, 504);
                }
                break;
            case 1:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    boolean z = workflowState.snapshotCleanupAllowed && workflowState.bootWaitSeconds == 0 && !workflowState.getRunning() && workflowState.supported && workflowState.connectionReady && workflowState.access == Access.Active;
                    Modifier modifierTestTag2 = TestTagKt.testTag(companion, "confirm_snapshot_cleanup");
                    boolean zChanged2 = composerImpl2.changed(function1);
                    Object objRememberedValue2 = composerImpl2.rememberedValue();
                    Object obj4 = objRememberedValue2;
                    if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                        WorkflowUiKt$$ExternalSyntheticLambda87 workflowUiKt$$ExternalSyntheticLambda88 = new WorkflowUiKt$$ExternalSyntheticLambda87((byte) 4);
                        workflowUiKt$$ExternalSyntheticLambda88.f$0 = function1;
                        workflowUiKt$$ExternalSyntheticLambda88.f$1 = mutableState;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda88);
                        obj4 = workflowUiKt$$ExternalSyntheticLambda88;
                    }
                    ButtonKt.TextButton((Function0) obj4, modifierTestTag2, z, null, null, null, KitKt.lambda$407280240, composerImpl2, 805306416, 504);
                }
                break;
            default:
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (!composerImpl3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    boolean z2 = (workflowState.getRunning() || workflowState.rebootPending || !StringsKt.isBlank(workflowState.rebootStatus)) ? false : true;
                    Modifier modifierTestTag3 = TestTagKt.testTag(companion, "confirm_reboot");
                    boolean zChanged3 = composerImpl3.changed(mutableState) | composerImpl3.changed(function1);
                    Object objRememberedValue3 = composerImpl3.rememberedValue();
                    Object obj5 = objRememberedValue3;
                    if (zChanged3 || objRememberedValue3 == neverEqualPolicy) {
                        WorkflowUiKt$$ExternalSyntheticLambda87 workflowUiKt$$ExternalSyntheticLambda89 = new WorkflowUiKt$$ExternalSyntheticLambda87((byte) 0);
                        workflowUiKt$$ExternalSyntheticLambda89.f$0 = function1;
                        workflowUiKt$$ExternalSyntheticLambda89.f$1 = mutableState;
                        VarHandle.storeStoreFence();
                        composerImpl3.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda89);
                        obj5 = workflowUiKt$$ExternalSyntheticLambda89;
                    }
                    WorkflowUiKt$$ExternalSyntheticLambda81 workflowUiKt$$ExternalSyntheticLambda81 = new WorkflowUiKt$$ExternalSyntheticLambda81((byte) 17);
                    workflowUiKt$$ExternalSyntheticLambda81.f$0 = workflowState;
                    VarHandle.storeStoreFence();
                    ButtonKt.TextButton((Function0) obj5, modifierTestTag3, z2, null, null, null, Thread_jvmKt.rememberComposableLambda(-317811699, workflowUiKt$$ExternalSyntheticLambda81, composerImpl3), composerImpl3, 805306416, 504);
                }
                break;
        }
        return unit;
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda60(WorkflowState workflowState, Function1 function1, MutableState mutableState, byte b) {
        this.$r8$classId = b;
        this.f$0 = workflowState;
        this.f$1 = function1;
        this.f$2 = mutableState;
    }
}
