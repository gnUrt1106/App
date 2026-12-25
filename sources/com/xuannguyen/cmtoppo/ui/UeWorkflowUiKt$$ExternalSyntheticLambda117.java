package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda117 implements Function3 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ WorkflowState f$2;
    public /* synthetic */ Function0 f$3;

    public /* synthetic */ UeWorkflowUiKt$$ExternalSyntheticLambda117(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        boolean z = false;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                boolean z2 = this.f$0;
                boolean z3 = this.f$1;
                WorkflowState workflowState = this.f$2;
                Function0 function0 = this.f$3;
                Modifier modifier = (Modifier) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                modifier.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((ComposerImpl) composer).changed(modifier) ? 4 : 2;
                }
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    UeWorkflowUiKt.UeDataTile(DpKt.stringResource(z2 ? R.string.ue_vivo_device_notice_wipe_policy_label : R.string.ue_data_wipe_title, composerImpl), DpKt.stringResource(z2 ? R.string.ue_vivo_device_notice_wipe_note : R.string.ue_data_wipe_desc, composerImpl), z3, workflowState.getEditable(), "data_wipe", modifier, false, function0, composerImpl, (458752 & (iIntValue << 15)) | 24576, 64);
                }
                break;
            default:
                boolean z4 = this.f$0;
                boolean z5 = this.f$1;
                WorkflowState workflowState2 = this.f$2;
                Function0 function1 = this.f$3;
                Modifier modifier2 = (Modifier) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                modifier2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((ComposerImpl) composer2).changed(modifier2) ? 4 : 2;
                }
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    String strStringResource = DpKt.stringResource(R.string.ue_data_keep_title, composerImpl2);
                    String strStringResource2 = DpKt.stringResource(R.string.ue_data_keep_desc, composerImpl2);
                    if (z5 && workflowState2.getEditable()) {
                        z = true;
                    }
                    UeWorkflowUiKt.UeDataTile(strStringResource, strStringResource2, z4, z, "data_keep", modifier2, false, function1, composerImpl2, ((iIntValue2 << 15) & 458752) | 24576, 64);
                }
                break;
        }
        return unit;
    }
}
