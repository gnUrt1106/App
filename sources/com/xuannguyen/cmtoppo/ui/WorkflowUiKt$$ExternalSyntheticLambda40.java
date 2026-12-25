package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.Regex$$ExternalSyntheticLambda0;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda40 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda40(Cta cta, Function1 function1) {
        this.$r8$classId = (byte) 0;
        this.f$0 = cta;
        this.f$1 = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        byte b = this.$r8$classId;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Cta cta = (Cta) this.f$0;
                Function1 function1 = (Function1) this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    String strStringResource = DpKt.stringResource(cta.label, composerImpl);
                    boolean z = cta.enabled;
                    Modifier modifierTestTag = TestTagKt.testTag(companion, "request_continue");
                    boolean zChanged = composerImpl.changed(function1) | composerImpl.changed(cta);
                    Object objRememberedValue = composerImpl.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                        obj3 = objRememberedValue;
                        Regex$$ExternalSyntheticLambda0 regex$$ExternalSyntheticLambda0 = new Regex$$ExternalSyntheticLambda0((byte) 3);
                        regex$$ExternalSyntheticLambda0.f$0 = function1;
                        regex$$ExternalSyntheticLambda0.f$1 = cta;
                        VarHandle.storeStoreFence();
                        composerImpl.updateRememberedValue(regex$$ExternalSyntheticLambda0);
                        obj3 = regex$$ExternalSyntheticLambda0;
                    }
                    obj3 = objRememberedValue;
                    KitKt.PrimaryButton(strStringResource, z, modifierTestTag, false, (Function0) obj3, composerImpl, 384, 8);
                }
                break;
            case 1:
                WorkflowState workflowState = (WorkflowState) this.f$0;
                DownloadStepSlice downloadStepSlice = (DownloadStepSlice) this.f$1;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    boolean effectiveLocalPreparation = workflowState.getEffectiveLocalPreparation();
                    RomProfile romProfile = workflowState.profile;
                    if (effectiveLocalPreparation) {
                        composerImpl2.startReplaceGroup(279394317);
                        String strStringResource2 = DpKt.stringResource(R.string.prepare_service, composerImpl2);
                        WorkflowUiKt$$ExternalSyntheticLambda81 workflowUiKt$$ExternalSyntheticLambda81 = new WorkflowUiKt$$ExternalSyntheticLambda81((byte) 7);
                        workflowUiKt$$ExternalSyntheticLambda81.f$0 = workflowState;
                        VarHandle.storeStoreFence();
                        KitKt.m680Section8V94_ZQ(strStringResource2, 0L, null, null, Thread_jvmKt.rememberComposableLambda(-331171101, workflowUiKt$$ExternalSyntheticLambda81, composerImpl2), composerImpl2, 24576, 14);
                        composerImpl2.end(false);
                    } else if (!romProfile.getOemEngine()) {
                        composerImpl2.startReplaceGroup(279406232);
                        ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), Alignment.Companion.Start, composerImpl2, 6);
                        int iHashCode = Long.hashCode(composerImpl2.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl2, companion);
                        ComposeUiNode.Companion.getClass();
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                        composerImpl2.startReusableNode();
                        if (composerImpl2.inserting) {
                            composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                        } else {
                            composerImpl2.useNode();
                        }
                        Updater.m259setimpl(composerImpl2, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                        Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        Updater.m257initimpl(composerImpl2, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                        Updater.m258reconcileimpl(composerImpl2, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                        Updater.m259setimpl(composerImpl2, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                        WorkflowUiKt.RomPackageInfo(downloadStepSlice, composerImpl2, 0);
                        composerImpl2.startReplaceGroup(590220824);
                        composerImpl2.end(false);
                        composerImpl2.end(true);
                        composerImpl2.end(false);
                    } else {
                        composerImpl2.startReplaceGroup(279403776);
                        UeWorkflowUiKt.UeDownloadIntroScreen(workflowState, composerImpl2, 0);
                        composerImpl2.end(false);
                    }
                }
                break;
            case 2:
                WorkflowState workflowState2 = (WorkflowState) this.f$0;
                ElapsedTimerSlice elapsedTimerSlice = (ElapsedTimerSlice) this.f$1;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (!composerImpl3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    String strStringResource3 = DpKt.stringResource(R.string.boot_diagnostic_prepare, composerImpl3);
                    WorkflowUiKt$$ExternalSyntheticLambda158 workflowUiKt$$ExternalSyntheticLambda158 = new WorkflowUiKt$$ExternalSyntheticLambda158((byte) 12);
                    workflowUiKt$$ExternalSyntheticLambda158.f$0 = workflowState2;
                    workflowUiKt$$ExternalSyntheticLambda158.f$1 = elapsedTimerSlice;
                    VarHandle.storeStoreFence();
                    KitKt.m680Section8V94_ZQ(strStringResource3, 0L, null, null, Thread_jvmKt.rememberComposableLambda(1042041932, workflowUiKt$$ExternalSyntheticLambda158, composerImpl3), composerImpl3, 24576, 14);
                }
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                Function3 function3 = (Function3) this.f$0;
                Function0 function0 = (Function0) this.f$1;
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                function3.invoke(str, str2, function0);
                break;
            default:
                ((Integer) obj2).getClass();
                WorkflowUiKt.StepIntro((WorkflowState) this.f$0, (Journey) this.f$1, (Composer) obj, Updater.updateChangedFlags(1));
                break;
        }
        return unit;
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda40(byte b) {
        this.$r8$classId = b;
    }
}
