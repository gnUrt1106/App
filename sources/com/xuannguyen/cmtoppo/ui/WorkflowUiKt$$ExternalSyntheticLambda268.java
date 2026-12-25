package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda268 implements Function3 {
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Function0 f$4;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String strM;
        WorkflowState workflowState = this.f$0;
        Function0 function0 = this.f$1;
        Function1 function1 = this.f$2;
        boolean z = this.f$3;
        Function0 function2 = this.f$4;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((ColumnScopeInstance) obj).getClass();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM128heightInVpY3zN4$default = SizeKt.m128heightInVpY3zN4$default(SizeKt.fillMaxWidth(companion, 1.0f), 56.0f, 0.0f, 2);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), Alignment.Companion.CenterVertically, composerImpl, 54);
            int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierM128heightInVpY3zN4$default);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            Updater.m259setimpl(composerImpl, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Updater.m257initimpl(composerImpl, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Updater.m258reconcileimpl(composerImpl, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.help_chat, composerImpl), new LayoutWeightElement(1.0f, true), ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).bodyLarge, composerImpl, 384, 0, 131064);
            String strStringResource = DpKt.stringResource(R.string.support_zalo_short, composerImpl);
            boolean zChanged = composerImpl.changed(function0) | composerImpl.changed(function1);
            Object objRememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            Object obj4 = objRememberedValue;
            if (zChanged || objRememberedValue == neverEqualPolicy) {
                WorkflowUiKt$$ExternalSyntheticLambda115 workflowUiKt$$ExternalSyntheticLambda115 = new WorkflowUiKt$$ExternalSyntheticLambda115((byte) 2);
                workflowUiKt$$ExternalSyntheticLambda115.f$0 = function0;
                workflowUiKt$$ExternalSyntheticLambda115.f$1 = function1;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda115);
                obj4 = workflowUiKt$$ExternalSyntheticLambda115;
            }
            UeWorkflowUiKt.UeBrandIconButton(R.drawable.ic_zalo, strStringResource, "zalo_support_menu", null, (Function0) obj4, composerImpl, 384);
            String strStringResource2 = DpKt.stringResource(R.string.support_telegram, composerImpl);
            boolean zChanged2 = composerImpl.changed(function0) | composerImpl.changed(function1);
            Object objRememberedValue2 = composerImpl.rememberedValue();
            Object obj5 = objRememberedValue2;
            if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                WorkflowUiKt$$ExternalSyntheticLambda115 workflowUiKt$$ExternalSyntheticLambda116 = new WorkflowUiKt$$ExternalSyntheticLambda115((byte) 3);
                workflowUiKt$$ExternalSyntheticLambda116.f$0 = function0;
                workflowUiKt$$ExternalSyntheticLambda116.f$1 = function1;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda116);
                obj5 = workflowUiKt$$ExternalSyntheticLambda116;
            }
            UeWorkflowUiKt.UeBrandIconButton(R.drawable.ic_telegram, strStringResource2, "telegram_support_menu", null, (Function0) obj5, composerImpl, 384);
            composerImpl.end(true);
            KitKt.Hairline(null, composerImpl, 0);
            boolean z2 = workflowState.reporting;
            String strStringResource3 = DpKt.stringResource(z2 ? R.string.report_sending : R.string.report_send, composerImpl);
            Modifier modifierTestTag = TestTagKt.testTag(companion, "report_menu");
            boolean z3 = (z2 || workflowState.getRunning()) ? false : true;
            boolean zChanged3 = composerImpl.changed(function0) | composerImpl.changed(function1);
            Object objRememberedValue3 = composerImpl.rememberedValue();
            Object obj6 = objRememberedValue3;
            if (zChanged3 || objRememberedValue3 == neverEqualPolicy) {
                WorkflowUiKt$$ExternalSyntheticLambda115 workflowUiKt$$ExternalSyntheticLambda117 = new WorkflowUiKt$$ExternalSyntheticLambda115((byte) 4);
                workflowUiKt$$ExternalSyntheticLambda117.f$0 = function0;
                workflowUiKt$$ExternalSyntheticLambda117.f$1 = function1;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda117);
                obj6 = workflowUiKt$$ExternalSyntheticLambda117;
            }
            KitKt.m675MenuRowZF1XI0o(strStringResource3, modifierTestTag, z3, null, 0L, null, null, 0L, (Function0) obj6, composerImpl, 48, 248);
            KitKt.Hairline(null, composerImpl, 0);
            String strStringResource4 = DpKt.stringResource(R.string.support_request_menu, composerImpl);
            Modifier modifierTestTag2 = TestTagKt.testTag(companion, "support_request_menu");
            boolean z4 = !z2;
            boolean zChanged4 = composerImpl.changed(function0) | composerImpl.changed(function1);
            Object objRememberedValue4 = composerImpl.rememberedValue();
            Object obj7 = objRememberedValue4;
            if (zChanged4 || objRememberedValue4 == neverEqualPolicy) {
                WorkflowUiKt$$ExternalSyntheticLambda115 workflowUiKt$$ExternalSyntheticLambda118 = new WorkflowUiKt$$ExternalSyntheticLambda115((byte) 5);
                workflowUiKt$$ExternalSyntheticLambda118.f$0 = function0;
                workflowUiKt$$ExternalSyntheticLambda118.f$1 = function1;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda118);
                obj7 = workflowUiKt$$ExternalSyntheticLambda118;
            }
            KitKt.m675MenuRowZF1XI0o(strStringResource4, modifierTestTag2, z4, null, 0L, null, null, 0L, (Function0) obj7, composerImpl, 48, 248);
            KitKt.Hairline(null, composerImpl, 0);
            String strStringResource5 = DpKt.stringResource(R.string.remote_lab_title, composerImpl);
            Modifier modifierTestTag3 = TestTagKt.testTag(companion, "remote_support_menu");
            if (z) {
                strM = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl, 1988502993, R.string.remote_lab_status_connected, composerImpl, false);
            } else {
                composerImpl.startReplaceGroup(1514106688);
                composerImpl.end(false);
                strM = null;
            }
            long j = ColorKt.Success;
            boolean zChanged5 = composerImpl.changed(function0) | composerImpl.changed(function2);
            Object objRememberedValue5 = composerImpl.rememberedValue();
            Object obj8 = objRememberedValue5;
            if (zChanged5 || objRememberedValue5 == neverEqualPolicy) {
                WorkflowUiKt$$ExternalSyntheticLambda291 workflowUiKt$$ExternalSyntheticLambda291 = new WorkflowUiKt$$ExternalSyntheticLambda291((byte) 0);
                workflowUiKt$$ExternalSyntheticLambda291.f$0 = function0;
                workflowUiKt$$ExternalSyntheticLambda291.f$1 = function2;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda291);
                obj8 = workflowUiKt$$ExternalSyntheticLambda291;
            }
            KitKt.m675MenuRowZF1XI0o(strStringResource5, modifierTestTag3, false, strM, j, null, null, 0L, (Function0) obj8, composerImpl, 24624, 228);
            KitKt.Hairline(null, composerImpl, 0);
            String strStringResource6 = DpKt.stringResource(R.string.action_watch_tutorial, composerImpl);
            Modifier modifierTestTag4 = TestTagKt.testTag(companion, "tutorial_menu");
            boolean z5 = (workflowState.getRunning() || workflowState.rootBusy) ? false : true;
            boolean zChanged6 = composerImpl.changed(function0) | composerImpl.changed(function1);
            Object objRememberedValue6 = composerImpl.rememberedValue();
            Object obj9 = objRememberedValue6;
            if (zChanged6 || objRememberedValue6 == neverEqualPolicy) {
                WorkflowUiKt$$ExternalSyntheticLambda115 workflowUiKt$$ExternalSyntheticLambda119 = new WorkflowUiKt$$ExternalSyntheticLambda115((byte) 6);
                workflowUiKt$$ExternalSyntheticLambda119.f$0 = function0;
                workflowUiKt$$ExternalSyntheticLambda119.f$1 = function1;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda119);
                obj9 = workflowUiKt$$ExternalSyntheticLambda119;
            }
            KitKt.m675MenuRowZF1XI0o(strStringResource6, modifierTestTag4, z5, null, 0L, null, null, 0L, (Function0) obj9, composerImpl, 48, 248);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
