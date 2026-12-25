package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.layout.FlowRowScopeInstance;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda342 implements Function3 {
    public /* synthetic */ UePairGuideSpec f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ MutableState f$4;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4;
        UePairGuideSpec uePairGuideSpec = this.f$0;
        boolean z = this.f$1;
        Function0 function0 = this.f$2;
        boolean z2 = this.f$3;
        MutableState mutableState = this.f$4;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((FlowRowScopeInstance) obj).getClass();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (uePairGuideSpec.showColorOsPhotos) {
                composerImpl.startReplaceGroup(-729243292);
                UeWorkflowUiKt.m688UeTextLinkcf5BqRc(DpKt.stringResource(z ? R.string.ue_conn_photos_hide : R.string.ue_conn_photos_show, composerImpl), "toggle_pair_photos", 0L, function0, composerImpl, 48, 4);
            } else {
                composerImpl.startReplaceGroup(-1060182738);
            }
            composerImpl.end(false);
            if (z2) {
                composerImpl.startReplaceGroup(-854800307);
                String strStringResource = DpKt.stringResource(R.string.ue_conn_no_code, composerImpl);
                boolean zChanged = composerImpl.changed(mutableState);
                Object objRememberedValue = composerImpl.rememberedValue();
                if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                    obj4 = objRememberedValue;
                    WorkflowUiKt$$ExternalSyntheticLambda33 workflowUiKt$$ExternalSyntheticLambda33 = new WorkflowUiKt$$ExternalSyntheticLambda33((byte) 6);
                    workflowUiKt$$ExternalSyntheticLambda33.f$0 = mutableState;
                    VarHandle.storeStoreFence();
                    composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda33);
                    obj4 = workflowUiKt$$ExternalSyntheticLambda33;
                }
                obj4 = objRememberedValue;
                UeWorkflowUiKt.m688UeTextLinkcf5BqRc(strStringResource, "toggle_no_code", 0L, (Function0) obj4, composerImpl, 48, 4);
            } else {
                composerImpl.startReplaceGroup(-1060182738);
            }
            composerImpl.end(false);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
