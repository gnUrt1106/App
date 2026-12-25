package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.service.AppUpdate;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda270 implements Function3 {
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ Function1 f$5;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String strM;
        boolean z;
        Object obj4;
        int i;
        Object obj5;
        WorkflowState workflowState = this.f$0;
        String str = this.f$1;
        Function0 function0 = this.f$2;
        Function0 function1 = this.f$3;
        Function1 function2 = this.f$4;
        Function1 function3 = this.f$5;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((ColumnScopeInstance) obj).getClass();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            boolean z2 = workflowState.languageChangeAllowed;
            boolean z3 = workflowState.rootBusy;
            boolean z4 = workflowState.updateChecking;
            boolean z5 = z2 && !workflowState.getRunning();
            String strStringResource = DpKt.stringResource(R.string.language, composerImpl);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierTestTag = TestTagKt.testTag(companion, "language_menu");
            String strStringResource2 = DpKt.stringResource(str.equals("vi") ? R.string.language_vi : R.string.language_en, composerImpl);
            if (z5) {
                composerImpl.startReplaceGroup(-804658648);
                composerImpl.end(false);
                strM = null;
            } else {
                strM = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl, -441598373, R.string.language_busy, composerImpl, false);
            }
            boolean zChanged = composerImpl.changed(function0) | composerImpl.changed(function1);
            Object objRememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (zChanged || objRememberedValue == neverEqualPolicy) {
                z = true;
                WorkflowUiKt$$ExternalSyntheticLambda291 workflowUiKt$$ExternalSyntheticLambda291 = new WorkflowUiKt$$ExternalSyntheticLambda291((byte) 1);
                workflowUiKt$$ExternalSyntheticLambda291.f$0 = function0;
                workflowUiKt$$ExternalSyntheticLambda291.f$1 = function1;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda291);
                obj4 = workflowUiKt$$ExternalSyntheticLambda291;
            } else {
                z = true;
                obj4 = objRememberedValue;
            }
            KitKt.m675MenuRowZF1XI0o(strStringResource, modifierTestTag, z5, strStringResource2, 0L, strM, null, 0L, (Function0) obj4, composerImpl, 48, 208);
            KitKt.Hairline(null, composerImpl, 0);
            AppUpdate appUpdate = workflowState.appUpdate;
            if (appUpdate != null) {
                composerImpl.startReplaceGroup(-441592626);
                String strStringResource3 = DpKt.stringResource(R.string.update_available, new Object[]{appUpdate.versionName}, composerImpl);
                Modifier modifierTestTag2 = TestTagKt.testTag(companion, "update_menu");
                long j = ColorKt.Brand;
                boolean zChanged2 = composerImpl.changed(function0) | composerImpl.changed(function2);
                Object objRememberedValue2 = composerImpl.rememberedValue();
                if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                    obj5 = objRememberedValue2;
                    WorkflowUiKt$$ExternalSyntheticLambda115 workflowUiKt$$ExternalSyntheticLambda115 = new WorkflowUiKt$$ExternalSyntheticLambda115((byte) 11);
                    workflowUiKt$$ExternalSyntheticLambda115.f$0 = function0;
                    workflowUiKt$$ExternalSyntheticLambda115.f$1 = function2;
                    VarHandle.storeStoreFence();
                    composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda115);
                    obj5 = workflowUiKt$$ExternalSyntheticLambda115;
                }
                KitKt.m675MenuRowZF1XI0o(strStringResource3, modifierTestTag2, false, null, 0L, null, null, j, (Function0) obj5, composerImpl, 12582960, 124);
                i = 0;
                composerImpl.end(false);
            } else {
                composerImpl.startReplaceGroup(-441583972);
                String strStringResource4 = DpKt.stringResource(z4 ? R.string.update_checking : R.string.update_check, composerImpl);
                Modifier modifierTestTag3 = TestTagKt.testTag(companion, "update_menu");
                boolean z6 = (!workflowState.canUpdateApp || z4) ? false : z;
                String str2 = workflowState.updateStatus;
                String str3 = (z4 || StringsKt.isBlank(str2)) ? null : str2;
                boolean zChanged3 = composerImpl.changed(function3);
                Object objRememberedValue3 = composerImpl.rememberedValue();
                Object obj6 = objRememberedValue3;
                if (zChanged3 || objRememberedValue3 == neverEqualPolicy) {
                    WorkflowUiKt$$ExternalSyntheticLambda39 workflowUiKt$$ExternalSyntheticLambda39 = new WorkflowUiKt$$ExternalSyntheticLambda39((byte) 17);
                    workflowUiKt$$ExternalSyntheticLambda39.f$0 = function3;
                    VarHandle.storeStoreFence();
                    composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda39);
                    obj6 = workflowUiKt$$ExternalSyntheticLambda39;
                }
                KitKt.m675MenuRowZF1XI0o(strStringResource4, modifierTestTag3, z6, null, 0L, str3, null, 0L, (Function0) obj6, composerImpl, 48, 216);
                i = 0;
                composerImpl.end(false);
            }
            KitKt.Hairline(null, composerImpl, i);
            String strStringResource5 = DpKt.stringResource(R.string.temp_root_title, composerImpl);
            Modifier modifierTestTag4 = TestTagKt.testTag(companion, "temporary_root_menu");
            boolean z7 = (workflowState.getRunning() || z3 || (workflowState.profile.getUsesUeFlowUi() && workflowState.completedSession && !workflowState.getCompletionVerified())) ? false : z;
            boolean zChanged4 = composerImpl.changed(function0) | composerImpl.changed(function3);
            Object objRememberedValue4 = composerImpl.rememberedValue();
            Object obj7 = objRememberedValue4;
            if (zChanged4 || objRememberedValue4 == neverEqualPolicy) {
                WorkflowUiKt$$ExternalSyntheticLambda115 workflowUiKt$$ExternalSyntheticLambda116 = new WorkflowUiKt$$ExternalSyntheticLambda115((byte) 12);
                workflowUiKt$$ExternalSyntheticLambda116.f$0 = function0;
                workflowUiKt$$ExternalSyntheticLambda116.f$1 = function3;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda116);
                obj7 = workflowUiKt$$ExternalSyntheticLambda116;
            }
            KitKt.m675MenuRowZF1XI0o(strStringResource5, modifierTestTag4, z7, null, 0L, null, null, 0L, (Function0) obj7, composerImpl, 48, 248);
            composerImpl.startReplaceGroup(-946064403);
            composerImpl.end(false);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
