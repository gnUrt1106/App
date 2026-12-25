package com.xuannguyen.cmtoppo.ui;

import android.content.Context;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.Check;
import com.xuannguyen.cmtoppo.CheckKind;
import com.xuannguyen.cmtoppo.CompletionBoot;
import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.DeviceKt;
import com.xuannguyen.cmtoppo.UiTextKt;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.text.Regex$$ExternalSyntheticLambda0;
import kotlin.text.StringsKt;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda36 implements Function3 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ Function1 f$1;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda36(byte b, WorkflowState workflowState, Function1 function1) {
        this.$r8$classId = b;
        this.f$0 = workflowState;
        this.f$1 = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4;
        Object obj5;
        Object obj6;
        Object next;
        Object obj7;
        Object obj8;
        String strStringResource;
        byte b = this.$r8$classId;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        Unit unit = Unit.INSTANCE;
        boolean z = true;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = this.f$0;
                Function1 function1 = this.f$1;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (composerImpl.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    Modifier modifierTestTag = TestTagKt.testTag(OffsetKt.m122paddingqDBjuR0$default(OffsetKt.m120paddingVpY3zN4$default(ImageKt.scroll$default(SizeKt.fillMaxWidth(companion, 1.0f), ImageKt.rememberScrollState(composerImpl), true), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 24.0f, 7), "update_sheet");
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, composerImpl, 0);
                    int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierTestTag);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    Updater.m259setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                    WorkflowUiKt.AppUpdatePanel(384, 0, composerImpl, workflowState, function1, true);
                    composerImpl.end(true);
                } else {
                    composerImpl.skipToGroupEnd();
                }
                return unit;
            case 1:
                WorkflowState workflowState2 = this.f$0;
                Function1 function2 = this.f$1;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (composerImpl2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_new_build_strip_sub, composerImpl2), null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(TypographyKt.LocalTypography)).bodyMedium, composerImpl2, 384, 0, 131066);
                    UeWorkflowUiKt.UeUnsupportedBuildRemoteSupportBox(workflowState2, function2, composerImpl2, 0);
                    UeWorkflowUiKt.UeSupportChannelsRow(function2, null, true, R.string.ue_support_direct_copy_label, composerImpl2, 384, 2);
                } else {
                    composerImpl2.skipToGroupEnd();
                }
                return unit;
            case 2:
                WorkflowState workflowState3 = this.f$0;
                Function1 function3 = this.f$1;
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (composerImpl3.shouldExecute((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                    KitKt.m676Notice3IgeMak(DpKt.stringResource(R.string.ue_no_recipe, composerImpl3), ColorKt.Warning, TestTagKt.testTag(companion, "ue_no_recipe"), composerImpl3, 432, 0);
                    UeWorkflowUiKt.UeUnsupportedBuildRemoteSupportBox(workflowState3, function3, composerImpl3, 0);
                    UeWorkflowUiKt.UeSupportChannelsRow(function3, null, true, 0, composerImpl3, 384, 10);
                } else {
                    composerImpl3.skipToGroupEnd();
                }
                return unit;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                WorkflowState workflowState4 = this.f$0;
                Function1 function4 = this.f$1;
                Composer composer4 = (Composer) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl4 = (ComposerImpl) composer4;
                if (composerImpl4.shouldExecute((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                    KitKt.m676Notice3IgeMak(DpKt.stringResource(R.string.sim_lock_rom_warning, composerImpl4), ColorKt.Warning, null, composerImpl4, 48, 4);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(workflowState4.simFixDetected ? R.string.sim_fix_recognized : R.string.sim_fix_unrecognized, composerImpl4), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl4.consume(TypographyKt.LocalTypography)).bodyMedium, composerImpl4, 0, 0, 131070);
                    String strStringResource2 = DpKt.stringResource(R.string.sim_lock_rom_confirm, composerImpl4);
                    boolean z2 = workflowState4.simLockConfirmed;
                    boolean z3 = (!workflowState4.profile.getSimLockUpgrade() || workflowState4.getRunning() || workflowState4.startedSession || workflowState4.completedSession) ? false : true;
                    Modifier modifierTestTag2 = TestTagKt.testTag(companion, "sim_lock_rom_consent");
                    boolean zChanged = composerImpl4.changed(function4);
                    Object objRememberedValue = composerImpl4.rememberedValue();
                    Object obj9 = objRememberedValue;
                    if (zChanged || objRememberedValue == neverEqualPolicy) {
                        WorkflowUiKt$$ExternalSyntheticLambda19 workflowUiKt$$ExternalSyntheticLambda19 = new WorkflowUiKt$$ExternalSyntheticLambda19((byte) 12);
                        workflowUiKt$$ExternalSyntheticLambda19.f$0 = function4;
                        VarHandle.storeStoreFence();
                        composerImpl4.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda19);
                        obj9 = workflowUiKt$$ExternalSyntheticLambda19;
                    }
                    KitKt.m684SwitchRowcd68TDI(strStringResource2, z2, z3, modifierTestTag2, null, 0L, (Function1) obj9, composerImpl4, 3072, 48);
                } else {
                    composerImpl4.skipToGroupEnd();
                }
                return unit;
            case 4:
                WorkflowState workflowState5 = this.f$0;
                Function1 function5 = this.f$1;
                Composer composer5 = (Composer) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl5 = (ComposerImpl) composer5;
                if (composerImpl5.shouldExecute((iIntValue5 & 17) != 16, iIntValue5 & 1)) {
                    String str = workflowState5.reportStatus;
                    String str2 = workflowState5.reportCode;
                    boolean z4 = workflowState5.reporting;
                    boolean z5 = workflowState5.reportFailed;
                    KitKt.m676Notice3IgeMak(str, z5 ? ColorKt.Danger : !StringsKt.isBlank(str2) ? ColorKt.Success : ColorKt.Brand, null, composerImpl5, 0, 4);
                    if (StringsKt.isBlank(str2)) {
                        composerImpl5.startReplaceGroup(1692599707);
                    } else {
                        composerImpl5.startReplaceGroup(1757860256);
                        Context context = (Context) composerImpl5.consume(AndroidCompositionLocals_androidKt.LocalContext);
                        boolean zChangedInstance = composerImpl5.changedInstance(context) | composerImpl5.changedInstance(workflowState5);
                        Object objRememberedValue2 = composerImpl5.rememberedValue();
                        if (zChangedInstance || objRememberedValue2 == neverEqualPolicy) {
                            obj5 = objRememberedValue2;
                            Regex$$ExternalSyntheticLambda0 regex$$ExternalSyntheticLambda0 = new Regex$$ExternalSyntheticLambda0((byte) 5);
                            regex$$ExternalSyntheticLambda0.f$0 = context;
                            regex$$ExternalSyntheticLambda0.f$1 = workflowState5;
                            VarHandle.storeStoreFence();
                            composerImpl5.updateRememberedValue(regex$$ExternalSyntheticLambda0);
                            obj5 = regex$$ExternalSyntheticLambda0;
                        }
                        ButtonKt.TextButton((Function0) obj5, null, false, null, null, null, KitKt.f55lambda$1947086385, composerImpl5, 805306368, 510);
                    }
                    composerImpl5.end(false);
                    if (z4 || !z5) {
                        composerImpl5.startReplaceGroup(1692599707);
                    } else {
                        composerImpl5.startReplaceGroup(610911646);
                        String strStringResource3 = DpKt.stringResource(R.string.support_contact, composerImpl5);
                        boolean zChanged2 = composerImpl5.changed(function5);
                        Object objRememberedValue3 = composerImpl5.rememberedValue();
                        if (zChanged2 || objRememberedValue3 == neverEqualPolicy) {
                            obj4 = objRememberedValue3;
                            WorkflowUiKt$$ExternalSyntheticLambda39 workflowUiKt$$ExternalSyntheticLambda39 = new WorkflowUiKt$$ExternalSyntheticLambda39((byte) 14);
                            workflowUiKt$$ExternalSyntheticLambda39.f$0 = function5;
                            VarHandle.storeStoreFence();
                            composerImpl5.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda39);
                            obj4 = workflowUiKt$$ExternalSyntheticLambda39;
                        }
                        KitKt.m679SecondaryButtonfWhpE4E(strStringResource3, null, false, 0L, null, (Function0) obj4, composerImpl5, 0, 30);
                    }
                    composerImpl5.end(false);
                    if (z5) {
                        composerImpl5.startReplaceGroup(1758534010);
                        String strStringResource4 = DpKt.stringResource(R.string.report_retry, composerImpl5);
                        boolean z6 = (z4 || workflowState5.getRunning()) ? false : true;
                        boolean zChanged3 = composerImpl5.changed(function5);
                        Object objRememberedValue4 = composerImpl5.rememberedValue();
                        Object obj10 = objRememberedValue4;
                        if (zChanged3 || objRememberedValue4 == neverEqualPolicy) {
                            WorkflowUiKt$$ExternalSyntheticLambda39 workflowUiKt$$ExternalSyntheticLambda310 = new WorkflowUiKt$$ExternalSyntheticLambda39((byte) 15);
                            workflowUiKt$$ExternalSyntheticLambda310.f$0 = function5;
                            VarHandle.storeStoreFence();
                            composerImpl5.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda310);
                            obj10 = workflowUiKt$$ExternalSyntheticLambda310;
                        }
                        KitKt.m679SecondaryButtonfWhpE4E(strStringResource4, null, z6, 0L, null, (Function0) obj10, composerImpl5, 0, 26);
                    } else {
                        composerImpl5.startReplaceGroup(1692599707);
                    }
                    composerImpl5.end(false);
                    String strStringResource5 = DpKt.stringResource(R.string.action_export_log, composerImpl5);
                    boolean z7 = (workflowState5.exporting || z4) ? false : true;
                    boolean zChanged4 = composerImpl5.changed(function5);
                    Object objRememberedValue5 = composerImpl5.rememberedValue();
                    Object obj11 = objRememberedValue5;
                    if (zChanged4 || objRememberedValue5 == neverEqualPolicy) {
                        WorkflowUiKt$$ExternalSyntheticLambda39 workflowUiKt$$ExternalSyntheticLambda311 = new WorkflowUiKt$$ExternalSyntheticLambda39((byte) 16);
                        workflowUiKt$$ExternalSyntheticLambda311.f$0 = function5;
                        VarHandle.storeStoreFence();
                        composerImpl5.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda311);
                        obj11 = workflowUiKt$$ExternalSyntheticLambda311;
                    }
                    KitKt.m679SecondaryButtonfWhpE4E(strStringResource5, null, z7, 0L, null, (Function0) obj11, composerImpl5, 0, 26);
                } else {
                    composerImpl5.skipToGroupEnd();
                }
                return unit;
            case 5:
                WorkflowState workflowState6 = this.f$0;
                Function1 function6 = this.f$1;
                Composer composer6 = (Composer) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl6 = (ComposerImpl) composer6;
                if (composerImpl6.shouldExecute((iIntValue6 & 17) != 16, iIntValue6 & 1)) {
                    String strStringResource6 = DpKt.stringResource(R.string.rights_missing, composerImpl6);
                    long j = StringsKt.isBlank(workflowState6.connectionPermissionError) ? ColorKt.Ink : ColorKt.Danger;
                    TextStyle textStyle = ((Typography) composerImpl6.consume(TypographyKt.LocalTypography)).bodyMedium;
                    Object objRememberedValue6 = composerImpl6.rememberedValue();
                    if (objRememberedValue6 == neverEqualPolicy) {
                        objRememberedValue6 = new WorkflowUiKt$$ExternalSyntheticLambda83((byte) 14);
                        composerImpl6.updateRememberedValue(objRememberedValue6);
                    }
                    TextKt.m246TextNvy7gAk(strStringResource6, SemanticsModifierKt.semantics(companion, false, (Function1) objRememberedValue6), j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl6, 0, 0, 131064);
                    String strStringResource7 = DpKt.stringResource(R.string.action_open_connection, composerImpl6);
                    boolean z8 = !workflowState6.getRunning();
                    long j2 = ColorKt.CanvasSurface;
                    boolean zChanged5 = composerImpl6.changed(function6);
                    Object objRememberedValue7 = composerImpl6.rememberedValue();
                    Object obj12 = objRememberedValue7;
                    if (zChanged5 || objRememberedValue7 == neverEqualPolicy) {
                        WorkflowUiKt$$ExternalSyntheticLambda39 workflowUiKt$$ExternalSyntheticLambda312 = new WorkflowUiKt$$ExternalSyntheticLambda39((byte) 12);
                        workflowUiKt$$ExternalSyntheticLambda312.f$0 = function6;
                        VarHandle.storeStoreFence();
                        composerImpl6.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda312);
                        obj12 = workflowUiKt$$ExternalSyntheticLambda312;
                    }
                    KitKt.m679SecondaryButtonfWhpE4E(strStringResource7, null, z8, j2, null, (Function0) obj12, composerImpl6, 3072, 18);
                } else {
                    composerImpl6.skipToGroupEnd();
                }
                return unit;
            case 6:
                WorkflowState workflowState7 = this.f$0;
                Function1 function7 = this.f$1;
                Composer composer7 = (Composer) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl7 = (ComposerImpl) composer7;
                if (composerImpl7.shouldExecute((iIntValue7 & 17) != 16, iIntValue7 & 1)) {
                    CompletionBoot completionBoot = workflowState7.completionBoot;
                    boolean z9 = workflowState7.wipe;
                    int iOrdinal = completionBoot.ordinal();
                    if (iOrdinal == 0) {
                        composerImpl7.startReplaceGroup(1502694737);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(z9 ? R.string.done_wipe : R.string.done_keep, composerImpl7), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl7.consume(TypographyKt.LocalTypography)).bodyLarge, composerImpl7, 0, 0, 131070);
                        KitKt.Hairline(null, composerImpl7, 0);
                        KitKt.m676Notice3IgeMak(DpKt.stringResource(R.string.reboot_followup_help, composerImpl7), ColorKt.Brand, TestTagKt.testTag(companion, "boot_unconfirmed"), composerImpl7, 432, 0);
                        composerImpl7.end(false);
                    } else if (iOrdinal == 1) {
                        composerImpl7.startReplaceGroup(1433958150);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.boot_target_starting, composerImpl7), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl7.consume(TypographyKt.LocalTypography)).bodyLarge, composerImpl7, 0, 0, 131070);
                        composerImpl7.end(false);
                    } else if (iOrdinal == 2) {
                        composerImpl7.startReplaceGroup(1503192969);
                        String strStringResource8 = DpKt.stringResource(R.string.boot_target_detail, composerImpl7);
                        StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                        TextKt.m246TextNvy7gAk(strStringResource8, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl7.consume(staticProvidableCompositionLocal)).bodyLarge, composerImpl7, 0, 0, 131070);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.boot_checks_remaining, composerImpl7), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl7.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl7, 384, 0, 131066);
                        if (z9 || workflowState7.keepCleanupDone || workflowState7.profile.getDevicePolicy()) {
                            composerImpl7.startReplaceGroup(1292338843);
                        } else {
                            composerImpl7.startReplaceGroup(1503509665);
                            KitKt.Hairline(null, composerImpl7, 0);
                            TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_done_keep_cleanup_pending_body, composerImpl7), null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl7.consume(staticProvidableCompositionLocal)).bodyMedium, composerImpl7, 384, 0, 131066);
                            String strStringResource9 = DpKt.stringResource(workflowState7.connectionReady ? R.string.ue_done_keep_cleanup_now_btn : R.string.ue_done_keep_cleanup_connect_btn, composerImpl7);
                            Modifier modifierTestTag3 = TestTagKt.testTag(companion, "keep_cleanup_temp_root_btn");
                            long j3 = ColorKt.CanvasSurface;
                            boolean zChanged6 = composerImpl7.changed(function7);
                            Object objRememberedValue8 = composerImpl7.rememberedValue();
                            Object obj13 = objRememberedValue8;
                            if (zChanged6 || objRememberedValue8 == neverEqualPolicy) {
                                WorkflowUiKt$$ExternalSyntheticLambda39 workflowUiKt$$ExternalSyntheticLambda313 = new WorkflowUiKt$$ExternalSyntheticLambda39((byte) 6);
                                workflowUiKt$$ExternalSyntheticLambda313.f$0 = function7;
                                VarHandle.storeStoreFence();
                                composerImpl7.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda313);
                                obj13 = workflowUiKt$$ExternalSyntheticLambda313;
                            }
                            KitKt.m679SecondaryButtonfWhpE4E(strStringResource9, modifierTestTag3, false, j3, null, (Function0) obj13, composerImpl7, 3120, 20);
                        }
                        composerImpl7.end(false);
                        composerImpl7.end(false);
                    } else {
                        if (iOrdinal != 3) {
                            composerImpl7.startReplaceGroup(1433946235);
                            composerImpl7.end(false);
                            ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                            return null;
                        }
                        composerImpl7.startReplaceGroup(1433993221);
                        KitKt.m676Notice3IgeMak(DpKt.stringResource(R.string.boot_diagnostic_help, composerImpl7), ColorKt.Warning, null, composerImpl7, 48, 4);
                        composerImpl7.end(false);
                    }
                } else {
                    composerImpl7.skipToGroupEnd();
                }
                return unit;
            case 7:
                WorkflowState workflowState8 = this.f$0;
                Function1 function8 = this.f$1;
                Composer composer8 = (Composer) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                boolean z10 = (iIntValue8 & 17) != 16;
                int i = iIntValue8 & 1;
                ComposerImpl composerImpl8 = (ComposerImpl) composer8;
                if (composerImpl8.shouldExecute(z10, i)) {
                    WorkflowUiKt.AppUpdatePanel(0, 4, composerImpl8, workflowState8, function8, false);
                } else {
                    composerImpl8.skipToGroupEnd();
                }
                return unit;
            case 8:
                WorkflowState workflowState9 = this.f$0;
                Function1 function9 = this.f$1;
                Composer composer9 = (Composer) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl9 = (ComposerImpl) composer9;
                if (composerImpl9.shouldExecute((iIntValue9 & 17) != 16, iIntValue9 & 1)) {
                    TextKt.m246TextNvy7gAk(workflowState9.connectionError, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl9.consume(TypographyKt.LocalTypography)).bodyMedium, composerImpl9, 0, 0, 131070);
                    String strStringResource10 = DpKt.stringResource(R.string.connection_restart, composerImpl9);
                    boolean z11 = !workflowState9.getRunning();
                    Modifier modifierTestTag4 = TestTagKt.testTag(companion, "restart_connection");
                    boolean zChanged7 = composerImpl9.changed(function9);
                    Object objRememberedValue9 = composerImpl9.rememberedValue();
                    if (zChanged7 || objRememberedValue9 == neverEqualPolicy) {
                        obj6 = objRememberedValue9;
                        WorkflowUiKt$$ExternalSyntheticLambda39 workflowUiKt$$ExternalSyntheticLambda314 = new WorkflowUiKt$$ExternalSyntheticLambda39((byte) 13);
                        workflowUiKt$$ExternalSyntheticLambda314.f$0 = function9;
                        VarHandle.storeStoreFence();
                        composerImpl9.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda314);
                        obj6 = workflowUiKt$$ExternalSyntheticLambda314;
                    }
                    KitKt.m679SecondaryButtonfWhpE4E(strStringResource10, modifierTestTag4, z11, 0L, null, (Function0) obj6, composerImpl9, 48, 24);
                } else {
                    composerImpl9.skipToGroupEnd();
                }
                return unit;
            case 9:
                WorkflowState workflowState10 = this.f$0;
                Function1 function10 = this.f$1;
                Composer composer10 = (Composer) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl10 = (ComposerImpl) composer10;
                if (composerImpl10.shouldExecute((iIntValue10 & 17) != 16, iIntValue10 & 1)) {
                    List list = workflowState10.basicChecks;
                    if (list.isEmpty()) {
                        composerImpl10.startReplaceGroup(-2003038839);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.checks_running, composerImpl10), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl10, 0, 0, 262142);
                    } else {
                        composerImpl10.startReplaceGroup(-1964577512);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj14 : list) {
                            if (ArraysKt.toSet(new CheckKind[]{CheckKind.Device, CheckKind.Kernel, CheckKind.Boot, CheckKind.Slot}).contains(((Check) obj14).kind)) {
                                arrayList.add(obj14);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size = arrayList.size();
                            int i2 = 0;
                            while (i2 < size) {
                                Object obj15 = arrayList.get(i2);
                                i2++;
                                if (!((Check) obj15).ok) {
                                    z = false;
                                    break;
                                }
                            }
                        }
                        KitKt.m676Notice3IgeMak(DpKt.stringResource(z ? R.string.basic_device_ok : R.string.basic_device_blocked, composerImpl10), z ? ColorKt.Success : ColorKt.Danger, null, composerImpl10, 0, 4);
                        DeviceInfo deviceInfo = workflowState10.device;
                        TextKt.m246TextNvy7gAk(deviceInfo.name + " · " + deviceInfo.version, null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl10.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl10, 384, 0, 131066);
                        Iterator it = list.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (((Check) next).kind != CheckKind.Storage);
                        Check check = (Check) next;
                        if (check == null) {
                            composerImpl10.startReplaceGroup(-1964121503);
                        } else {
                            boolean z12 = check.ok;
                            composerImpl10.startReplaceGroup(-1964121502);
                            KitKt.m676Notice3IgeMak(DpKt.stringResource(R.string.check_storage, composerImpl10) + ": " + UiTextKt.customer(check.detail).resolve((Context) composerImpl10.consume(AndroidCompositionLocals_androidKt.LocalContext)), z12 ? ColorKt.Success : ColorKt.Danger, null, composerImpl10, 0, 4);
                            if (z12) {
                                composerImpl10.startReplaceGroup(-1369222099);
                            } else {
                                composerImpl10.startReplaceGroup(-177417421);
                                String strStringResource11 = DpKt.stringResource(R.string.storage_open, composerImpl10);
                                boolean zChanged8 = composerImpl10.changed(function10);
                                Object objRememberedValue10 = composerImpl10.rememberedValue();
                                if (zChanged8 || objRememberedValue10 == neverEqualPolicy) {
                                    obj7 = objRememberedValue10;
                                    WorkflowUiKt$$ExternalSyntheticLambda39 workflowUiKt$$ExternalSyntheticLambda315 = new WorkflowUiKt$$ExternalSyntheticLambda39((byte) 20);
                                    workflowUiKt$$ExternalSyntheticLambda315.f$0 = function10;
                                    VarHandle.storeStoreFence();
                                    composerImpl10.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda315);
                                    obj7 = workflowUiKt$$ExternalSyntheticLambda315;
                                }
                                KitKt.m679SecondaryButtonfWhpE4E(strStringResource11, null, false, 0L, null, (Function0) obj7, composerImpl10, 0, 30);
                            }
                            composerImpl10.end(false);
                        }
                        composerImpl10.end(false);
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                obj8 = null;
                                break;
                            }
                            Object next2 = it2.next();
                            if (((Check) next2).kind == CheckKind.Battery) {
                                obj8 = next2;
                                break;
                            }
                        }
                        Check check2 = (Check) obj8;
                        if (check2 == null) {
                            composerImpl10.startReplaceGroup(-1963758090);
                        } else {
                            boolean z13 = check2.ok;
                            composerImpl10.startReplaceGroup(-1963758089);
                            if (z13) {
                                composerImpl10.startReplaceGroup(883598944);
                                strStringResource = DpKt.stringResource(R.string.check_battery, composerImpl10) + ": " + UiTextKt.customer(check2.detail).resolve((Context) composerImpl10.consume(AndroidCompositionLocals_androidKt.LocalContext));
                            } else {
                                composerImpl10.startReplaceGroup(883602258);
                                strStringResource = DpKt.stringResource(R.string.basic_charge_minimum_help, new Object[]{Integer.valueOf(DeviceKt.minimumBattery(workflowState10.profile.id))}, composerImpl10);
                            }
                            composerImpl10.end(false);
                            KitKt.m676Notice3IgeMak(strStringResource, z13 ? ColorKt.Success : ColorKt.Warning, null, composerImpl10, 0, 4);
                        }
                        composerImpl10.end(false);
                    }
                    composerImpl10.end(false);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.basic_checks_help, composerImpl10), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl10.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl10, 384, 0, 131066);
                } else {
                    composerImpl10.skipToGroupEnd();
                }
                return unit;
            default:
                WorkflowState workflowState11 = this.f$0;
                Function1 function11 = this.f$1;
                Check check3 = (Check) obj;
                Composer composer11 = (Composer) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                check3.getClass();
                if ((iIntValue11 & 6) == 0) {
                    iIntValue11 |= (iIntValue11 & 8) == 0 ? ((ComposerImpl) composer11).changed(check3) : ((ComposerImpl) composer11).changedInstance(check3) ? 4 : 2;
                }
                ComposerImpl composerImpl11 = (ComposerImpl) composer11;
                if (composerImpl11.shouldExecute((iIntValue11 & 19) != 18, iIntValue11 & 1)) {
                    WorkflowUiKt.CheckRow(workflowState11, check3, function11, composerImpl11, ((iIntValue11 << 3) & 112) | 64);
                } else {
                    composerImpl11.skipToGroupEnd();
                }
                return unit;
        }
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda36(byte b) {
        this.$r8$classId = b;
    }
}
