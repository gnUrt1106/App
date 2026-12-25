package com.xuannguyen.cmtoppo.ui;

import android.content.Context;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.material3.IconKt;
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
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.DeviceKt;
import com.xuannguyen.cmtoppo.ErrorKind;
import com.xuannguyen.cmtoppo.UiText;
import com.xuannguyen.cmtoppo.UiTextKt;
import com.xuannguyen.cmtoppo.core.UpgradeHintPolicy;
import com.xuannguyen.cmtoppo.service.Access;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda237 implements Function3 {
    public /* synthetic */ RepairStepSlice f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$10;
    public /* synthetic */ long f$12;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ Function1 f$8;
    public /* synthetic */ boolean f$9;

    /* JADX WARN: Code duplicated, block: B:100:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:101:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:114:0x0308  */
    /* JADX WARN: Code duplicated, block: B:126:0x0392  */
    /* JADX WARN: Code duplicated, block: B:139:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:141:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:144:0x0416  */
    /* JADX WARN: Code duplicated, block: B:147:0x043b  */
    /* JADX WARN: Code duplicated, block: B:174:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:176:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:179:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:182:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:198:0x054b  */
    /* JADX WARN: Code duplicated, block: B:206:0x056b  */
    /* JADX WARN: Code duplicated, block: B:216:0x058d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0260  */
    /* JADX WARN: Code duplicated, block: B:84:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:86:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:87:0x02c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:89:0x02c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:91:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:93:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:94:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:96:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:97:0x02dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x02df  */
    /* JADX WARN: Code duplicated, block: B:99:0x02e3 A[DONT_INVERT] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v56 */
    /* JADX WARN: Type inference failed for: r12v57, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v65 */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i;
        boolean z;
        int i2;
        String strStringResource;
        int i3;
        int i4;
        Object objRememberedValue;
        int i5;
        String strStringResource2;
        int i6;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        ?? r12;
        ComposerImpl composerImpl;
        boolean z9;
        boolean zChanged;
        Object objRememberedValue2;
        Object obj4;
        boolean zChanged2;
        Object objRememberedValue3;
        Object obj5;
        Object obj6;
        Object obj7;
        RepairStepSlice repairStepSlice = this.f$0;
        boolean z10 = this.f$1;
        boolean z11 = this.f$2;
        boolean z12 = this.f$3;
        boolean z13 = this.f$4;
        boolean z14 = this.f$5;
        boolean z15 = this.f$6;
        boolean z16 = this.f$7;
        Function1 function1 = this.f$8;
        boolean z17 = this.f$9;
        boolean z18 = this.f$10;
        long j = this.f$12;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((ColumnScopeInstance) obj).getClass();
        ComposerImpl composerImpl2 = (ComposerImpl) composer;
        if (composerImpl2.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            Object objRememberedValue4 = composerImpl2.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (objRememberedValue4 == neverEqualPolicy) {
                objRememberedValue4 = new WorkflowUiKt$$ExternalSyntheticLambda83((byte) 12);
                composerImpl2.updateRememberedValue(objRememberedValue4);
            }
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierSemantics = SemanticsModifierKt.semantics(companion, true, (Function1) objRememberedValue4);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), Alignment.Companion.CenterVertically, composerImpl2, 54);
            int iHashCode = Long.hashCode(composerImpl2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl2, modifierSemantics);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl2.startReusableNode();
            if (composerImpl2.inserting) {
                composerImpl2.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl2.useNode();
            }
            Updater.m259setimpl(composerImpl2, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Updater.m257initimpl(composerImpl2, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Updater.m258reconcileimpl(composerImpl2, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
            Updater.m259setimpl(composerImpl2, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            IconKt.m225Iconww6aTOc(z14 ? SizeKt.getInfo() : RectKt.getError(), null, androidx.compose.foundation.layout.SizeKt.m132size3ABfNKs(companion, 22.0f), j, composerImpl2, 432, 0);
            ErrorKind errorKind = repairStepSlice.errorKind;
            String str = repairStepSlice.sessionId;
            Access access = repairStepSlice.access;
            boolean z19 = repairStepSlice.connectionReady;
            boolean z20 = repairStepSlice.retryRepeatsFailure;
            String str2 = repairStepSlice.profileId;
            boolean z21 = repairStepSlice.supported;
            boolean z22 = repairStepSlice.completedSession;
            boolean z23 = repairStepSlice.needsOtaReset;
            boolean z24 = repairStepSlice.running;
            UiText uiText = repairStepSlice.errorMessage;
            boolean z25 = repairStepSlice.startedSession;
            ErrorKind errorKind2 = ErrorKind.RootRestart;
            if (errorKind == errorKind2) {
                i = repairStepSlice.rootRestartTitle;
            } else if (z23) {
                i = R.string.ota_reset_title;
            } else if (z10) {
                i = R.string.sim_ota_title;
            } else if (z12) {
                i = R.string.connection_title;
            } else if (z11) {
                i = R.string.error_battery;
            } else if (z14) {
                i = R.string.preparation_canceled;
            } else if (z13) {
                i = R.string.error_storage;
            } else {
                i = z15 ? R.string.error_zip : R.string.error_title;
            }
            String strStringResource3 = DpKt.stringResource(i, composerImpl2);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            TextKt.m246TextNvy7gAk(strStringResource3, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).titleMedium, composerImpl2, 0, 0, 131066);
            ComposerImpl composerImpl3 = composerImpl2;
            composerImpl3.end(true);
            if (z23) {
                i3 = 1539165797;
                i4 = R.string.ota_reset_help;
                z = false;
            } else {
                z = false;
                if (z10) {
                    i3 = 1539168323;
                    i4 = R.string.sim_ota_help;
                } else {
                    if (errorKind == errorKind2 && uiText.isEmpty()) {
                        i3 = 1539172530;
                        i4 = R.string.error_root_restart_required;
                    } else if (!uiText.isEmpty()) {
                        composerImpl3.startReplaceGroup(1539176763);
                        strStringResource = UiTextKt.customer(uiText).resolve((Context) composerImpl3.consume(AndroidCompositionLocals_androidKt.LocalContext));
                        composerImpl3.end(false);
                    } else if (z11) {
                        composerImpl3.startReplaceGroup(1539178732);
                        strStringResource = DpKt.stringResource(R.string.battery_minimum_help, new Object[]{Integer.valueOf(DeviceKt.minimumBattery(str2))}, composerImpl3);
                        composerImpl3.end(false);
                    } else {
                        composerImpl3.startReplaceGroup(1539182198);
                        if (z12) {
                            i2 = R.string.connection_failed;
                        } else if (z13) {
                            i2 = R.string.storage_help;
                        } else if (z14) {
                            i2 = R.string.preparation_canceled_help;
                        } else if (z15) {
                            i2 = R.string.error_zip_help;
                        } else if (z25) {
                            i2 = R.string.customer_install_stopped;
                        } else if (z22) {
                            i2 = R.string.customer_restart_failed;
                        } else if (errorKind == ErrorKind.Network) {
                            i2 = R.string.error_network_help;
                        } else {
                            i2 = errorKind == ErrorKind.Compatibility ? R.string.unsupported_help : R.string.error_generic;
                        }
                        strStringResource = DpKt.stringResource(i2, composerImpl3);
                        composerImpl3.end(false);
                    }
                    String str3 = strStringResource;
                    TextStyle textStyle = ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).bodyMedium;
                    long j2 = ColorKt.Ink;
                    objRememberedValue = composerImpl3.rememberedValue();
                    if (objRememberedValue == neverEqualPolicy) {
                        objRememberedValue = new WorkflowUiKt$$ExternalSyntheticLambda83((byte) 13);
                        composerImpl3.updateRememberedValue(objRememberedValue);
                    }
                    TextKt.m246TextNvy7gAk(str3, SemanticsModifierKt.semantics(companion, false, (Function1) objRememberedValue), j2, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl3, 384, 0, 131064);
                    if (z11 || z24) {
                        composerImpl3.startReplaceGroup(1539206969);
                        if (z11) {
                            i5 = R.string.battery_running_help;
                        } else if (z14) {
                            i5 = R.string.preparation_canceled_help;
                        } else if (z13) {
                            i5 = R.string.storage_help;
                        } else if (errorKind == ErrorKind.Network) {
                            i5 = R.string.error_network_help;
                        } else if (errorKind == ErrorKind.Compatibility) {
                            i5 = R.string.basic_device_blocked;
                        } else if (z25) {
                            i5 = R.string.error_session_help;
                        } else if (z15) {
                            i5 = R.string.error_zip_help;
                        } else {
                            i5 = R.string.error_generic;
                        }
                        strStringResource2 = DpKt.stringResource(i5, composerImpl3);
                    } else {
                        composerImpl3.startReplaceGroup(1539203852);
                        strStringResource2 = DpKt.stringResource(R.string.battery_minimum_help, new Object[]{Integer.valueOf(DeviceKt.minimumBattery(str2))}, composerImpl3);
                    }
                    composerImpl3.end(false);
                    i6 = 253919780;
                    if (errorKind != errorKind2 || z20 || Intrinsics.areEqual(strStringResource2, str3) || !(z11 || z14 || z13 || z15 || z25)) {
                        z2 = false;
                        composerImpl3.startReplaceGroup(253919780);
                    } else {
                        composerImpl3.startReplaceGroup(471438782);
                        TextKt.m246TextNvy7gAk(strStringResource2, null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).bodyMedium, composerImpl3, 384, 0, 131066);
                        z2 = false;
                    }
                    composerImpl3.end(z2);
                    if (z12 || !z16) {
                        z3 = false;
                        composerImpl3.startReplaceGroup(253919780);
                    } else {
                        composerImpl3.startReplaceGroup(471550320);
                        String strStringResource4 = DpKt.stringResource(R.string.connection_restart, composerImpl3);
                        boolean z26 = !z24;
                        Modifier modifierTestTag = TestTagKt.testTag(companion, "restart_connection");
                        long j3 = ColorKt.CanvasSurface;
                        boolean zChanged3 = composerImpl3.changed(function1);
                        Object objRememberedValue5 = composerImpl3.rememberedValue();
                        if (zChanged3 || objRememberedValue5 == neverEqualPolicy) {
                            obj7 = objRememberedValue5;
                            WorkflowUiKt$$ExternalSyntheticLambda39 workflowUiKt$$ExternalSyntheticLambda39 = new WorkflowUiKt$$ExternalSyntheticLambda39((byte) 7);
                            workflowUiKt$$ExternalSyntheticLambda39.f$0 = function1;
                            VarHandle.storeStoreFence();
                            composerImpl3.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda39);
                            obj7 = workflowUiKt$$ExternalSyntheticLambda39;
                        }
                        KitKt.m679SecondaryButtonfWhpE4E(strStringResource4, modifierTestTag, z26, j3, null, (Function0) obj7, composerImpl3, 3120, 16);
                        z3 = false;
                    }
                    composerImpl3.end(z3);
                    if (errorKind == errorKind2 || uiText.resource == R.string.error_root_timeout_restarting || !z19 || z25 || z22) {
                        z4 = false;
                        composerImpl3.startReplaceGroup(253919780);
                    } else {
                        composerImpl3.startReplaceGroup(471989187);
                        String strStringResource5 = DpKt.stringResource(R.string.action_restart_phone_now, composerImpl3);
                        boolean z27 = !z24;
                        Modifier modifierTestTag2 = TestTagKt.testTag(companion, "restart_phone_for_root");
                        long j4 = ColorKt.CanvasSurface;
                        boolean zChanged4 = composerImpl3.changed(function1);
                        Object objRememberedValue6 = composerImpl3.rememberedValue();
                        if (zChanged4 || objRememberedValue6 == neverEqualPolicy) {
                            obj6 = objRememberedValue6;
                            WorkflowUiKt$$ExternalSyntheticLambda39 workflowUiKt$$ExternalSyntheticLambda310 = new WorkflowUiKt$$ExternalSyntheticLambda39((byte) 8);
                            workflowUiKt$$ExternalSyntheticLambda310.f$0 = function1;
                            VarHandle.storeStoreFence();
                            composerImpl3.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda310);
                            obj6 = workflowUiKt$$ExternalSyntheticLambda310;
                        }
                        KitKt.m679SecondaryButtonfWhpE4E(strStringResource5, modifierTestTag2, z27, j4, null, (Function0) obj6, composerImpl3, 3120, 16);
                        z4 = false;
                    }
                    composerImpl3.end(z4);
                    if (z23) {
                        composerImpl3.startReplaceGroup(472277673);
                        String strStringResource6 = DpKt.stringResource(R.string.ota_reset_action, composerImpl3);
                        boolean z28 = repairStepSlice.canResetOta;
                        Modifier modifierTestTag3 = TestTagKt.testTag(companion, "ota_reset");
                        long j5 = ColorKt.CanvasSurface;
                        zChanged2 = composerImpl3.changed(function1);
                        objRememberedValue3 = composerImpl3.rememberedValue();
                        if (zChanged2 || objRememberedValue3 == neverEqualPolicy) {
                            obj5 = objRememberedValue3;
                            WorkflowUiKt$$ExternalSyntheticLambda39 workflowUiKt$$ExternalSyntheticLambda311 = new WorkflowUiKt$$ExternalSyntheticLambda39((byte) 9);
                            workflowUiKt$$ExternalSyntheticLambda311.f$0 = function1;
                            VarHandle.storeStoreFence();
                            composerImpl3.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda311);
                            obj5 = workflowUiKt$$ExternalSyntheticLambda311;
                        }
                        KitKt.m679SecondaryButtonfWhpE4E(strStringResource6, modifierTestTag3, z28, j5, null, (Function0) obj5, composerImpl3, 3120, 16);
                        z5 = false;
                    } else {
                        z5 = false;
                        composerImpl3.startReplaceGroup(253919780);
                    }
                    composerImpl3.end(z5);
                    if (!z17 && z18 && repairStepSlice.snapshotCleanupAllowed && repairStepSlice.profileModern && !repairStepSlice.profileSimUpgrade && repairStepSlice.writesEnabled && !z22) {
                        composerImpl3.startReplaceGroup(472695739);
                        String strStringResource7 = DpKt.stringResource(R.string.action_cleanup_snapshot, composerImpl3);
                        boolean z29 = repairStepSlice.bootWaitZero && !z24 && z21 && z19 && access == Access.Active;
                        Modifier modifierTestTag4 = TestTagKt.testTag(companion, "snapshot_cleanup");
                        long j6 = ColorKt.CanvasSurface;
                        boolean zChanged5 = composerImpl3.changed(function1);
                        Object objRememberedValue7 = composerImpl3.rememberedValue();
                        Object obj8 = objRememberedValue7;
                        if (zChanged5 || objRememberedValue7 == neverEqualPolicy) {
                            WorkflowUiKt$$ExternalSyntheticLambda39 workflowUiKt$$ExternalSyntheticLambda312 = new WorkflowUiKt$$ExternalSyntheticLambda39((byte) 10);
                            workflowUiKt$$ExternalSyntheticLambda312.f$0 = function1;
                            VarHandle.storeStoreFence();
                            composerImpl3.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda312);
                            obj8 = workflowUiKt$$ExternalSyntheticLambda312;
                        }
                        KitKt.m679SecondaryButtonfWhpE4E(strStringResource7, modifierTestTag4, z29, j6, null, (Function0) obj8, composerImpl3, 3120, 16);
                        z6 = false;
                    } else {
                        z6 = false;
                        composerImpl3.startReplaceGroup(253919780);
                    }
                    composerImpl3.end(z6);
                    if (z13) {
                        composerImpl3.startReplaceGroup(1539279930);
                        String strStringResource8 = DpKt.stringResource(R.string.storage_open, composerImpl3);
                        long j7 = ColorKt.CanvasSurface;
                        zChanged = composerImpl3.changed(function1);
                        objRememberedValue2 = composerImpl3.rememberedValue();
                        if (zChanged || objRememberedValue2 == neverEqualPolicy) {
                            obj4 = objRememberedValue2;
                            WorkflowUiKt$$ExternalSyntheticLambda39 workflowUiKt$$ExternalSyntheticLambda313 = new WorkflowUiKt$$ExternalSyntheticLambda39((byte) 11);
                            workflowUiKt$$ExternalSyntheticLambda313.f$0 = function1;
                            VarHandle.storeStoreFence();
                            composerImpl3.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda313);
                            obj4 = workflowUiKt$$ExternalSyntheticLambda313;
                        }
                        KitKt.m679SecondaryButtonfWhpE4E(strStringResource8, null, false, j7, null, (Function0) obj4, composerImpl3, 3072, 22);
                        z7 = false;
                    } else {
                        z7 = false;
                        composerImpl3.startReplaceGroup(253919780);
                    }
                    composerImpl3.end(z7);
                    composerImpl3.startReplaceGroup(253919780);
                    composerImpl3.end(z7);
                    if (!z14 || z25 || repairStepSlice.upgradeHintTarget == null || repairStepSlice.upgradeHintMax == null) {
                        i6 = 253919780;
                        z8 = true;
                        r12 = 0;
                        composerImpl3.startReplaceGroup(253919780);
                        composerImpl = composerImpl3;
                    } else {
                        Set set = UpgradeHintPolicy.ROOT_PREPARE_FAILURE_RESOURCES;
                        if (UpgradeHintPolicy.isRootPrepareFailure(uiText.resource, uiText.raw)) {
                            composerImpl3.startReplaceGroup(473666070);
                            z8 = true;
                            UeWorkflowUiKt.UeUpgradeHintStrip(repairStepSlice.upgradeHintTarget, repairStepSlice.upgradeHintMax, repairStepSlice.upgradeHintSupportsKeep, repairStepSlice.upgradeHintTrial, true, false, access == Access.Active, function1, null, composerImpl3, 24576, 288);
                            function1 = function1;
                            composerImpl = composerImpl3;
                            r12 = 0;
                        } else {
                            i6 = 253919780;
                            z8 = true;
                            r12 = 0;
                            composerImpl3.startReplaceGroup(253919780);
                            composerImpl = composerImpl3;
                        }
                    }
                    composerImpl.end(r12);
                    if (repairStepSlice.profileUsesUeFlowUi || StringsKt.isBlank(str) || z14) {
                        composerImpl.startReplaceGroup(i6);
                    } else {
                        composerImpl.startReplaceGroup(474536798);
                        UeWorkflowUiKt.UeSupportSessionBox(str, function1, composerImpl, r12);
                    }
                    composerImpl.end(r12);
                    if (!z14 || z20) {
                        z9 = false;
                        composerImpl.startReplaceGroup(i6);
                    } else {
                        composerImpl.startReplaceGroup(1539332297);
                        WorkflowUiKt.ReportButton(repairStepSlice.reporting, repairStepSlice.running, function1, (z21 || z25) ? false : z8, composerImpl, 0);
                        z9 = false;
                    }
                    composerImpl.end(z9);
                }
            }
            strStringResource = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl3, i3, i4, composerImpl3, z);
            String str4 = strStringResource;
            TextStyle textStyle2 = ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).bodyMedium;
            long j8 = ColorKt.Ink;
            objRememberedValue = composerImpl3.rememberedValue();
            if (objRememberedValue == neverEqualPolicy) {
                objRememberedValue = new WorkflowUiKt$$ExternalSyntheticLambda83((byte) 13);
                composerImpl3.updateRememberedValue(objRememberedValue);
            }
            TextKt.m246TextNvy7gAk(str4, SemanticsModifierKt.semantics(companion, false, (Function1) objRememberedValue), j8, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle2, composerImpl3, 384, 0, 131064);
            if (z11) {
                composerImpl3.startReplaceGroup(1539206969);
                if (z11) {
                    i5 = R.string.battery_running_help;
                } else if (z14) {
                    i5 = R.string.preparation_canceled_help;
                } else if (z13) {
                    i5 = R.string.storage_help;
                } else if (errorKind == ErrorKind.Network) {
                    i5 = R.string.error_network_help;
                } else if (errorKind == ErrorKind.Compatibility) {
                    i5 = R.string.basic_device_blocked;
                } else if (z25) {
                    i5 = R.string.error_session_help;
                } else if (z15) {
                    i5 = R.string.error_zip_help;
                } else {
                    i5 = R.string.error_generic;
                }
                strStringResource2 = DpKt.stringResource(i5, composerImpl3);
            } else {
                composerImpl3.startReplaceGroup(1539206969);
                if (z11) {
                    i5 = R.string.battery_running_help;
                } else if (z14) {
                    i5 = R.string.preparation_canceled_help;
                } else if (z13) {
                    i5 = R.string.storage_help;
                } else if (errorKind == ErrorKind.Network) {
                    i5 = R.string.error_network_help;
                } else if (errorKind == ErrorKind.Compatibility) {
                    i5 = R.string.basic_device_blocked;
                } else if (z25) {
                    i5 = R.string.error_session_help;
                } else if (z15) {
                    i5 = R.string.error_zip_help;
                } else {
                    i5 = R.string.error_generic;
                }
                strStringResource2 = DpKt.stringResource(i5, composerImpl3);
            }
            composerImpl3.end(false);
            i6 = 253919780;
            if (errorKind != errorKind2) {
                z2 = false;
                composerImpl3.startReplaceGroup(253919780);
            } else {
                z2 = false;
                composerImpl3.startReplaceGroup(253919780);
            }
            composerImpl3.end(z2);
            if (z12) {
                z3 = false;
                composerImpl3.startReplaceGroup(253919780);
            } else {
                z3 = false;
                composerImpl3.startReplaceGroup(253919780);
            }
            composerImpl3.end(z3);
            if (errorKind == errorKind2) {
                z4 = false;
                composerImpl3.startReplaceGroup(253919780);
            } else {
                z4 = false;
                composerImpl3.startReplaceGroup(253919780);
            }
            composerImpl3.end(z4);
            if (z23) {
                composerImpl3.startReplaceGroup(472277673);
                String strStringResource9 = DpKt.stringResource(R.string.ota_reset_action, composerImpl3);
                boolean z210 = repairStepSlice.canResetOta;
                Modifier modifierTestTag5 = TestTagKt.testTag(companion, "ota_reset");
                long j9 = ColorKt.CanvasSurface;
                zChanged2 = composerImpl3.changed(function1);
                objRememberedValue3 = composerImpl3.rememberedValue();
                if (zChanged2) {
                    obj5 = objRememberedValue3;
                    WorkflowUiKt$$ExternalSyntheticLambda39 workflowUiKt$$ExternalSyntheticLambda314 = new WorkflowUiKt$$ExternalSyntheticLambda39((byte) 9);
                    workflowUiKt$$ExternalSyntheticLambda314.f$0 = function1;
                    VarHandle.storeStoreFence();
                    composerImpl3.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda314);
                    obj5 = workflowUiKt$$ExternalSyntheticLambda314;
                } else {
                    obj5 = objRememberedValue3;
                    WorkflowUiKt$$ExternalSyntheticLambda39 workflowUiKt$$ExternalSyntheticLambda315 = new WorkflowUiKt$$ExternalSyntheticLambda39((byte) 9);
                    workflowUiKt$$ExternalSyntheticLambda315.f$0 = function1;
                    VarHandle.storeStoreFence();
                    composerImpl3.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda315);
                    obj5 = workflowUiKt$$ExternalSyntheticLambda315;
                }
                KitKt.m679SecondaryButtonfWhpE4E(strStringResource9, modifierTestTag5, z210, j9, null, (Function0) obj5, composerImpl3, 3120, 16);
                z5 = false;
            } else {
                z5 = false;
                composerImpl3.startReplaceGroup(253919780);
            }
            composerImpl3.end(z5);
            if (!z17) {
                z6 = false;
                composerImpl3.startReplaceGroup(253919780);
            } else {
                z6 = false;
                composerImpl3.startReplaceGroup(253919780);
            }
            composerImpl3.end(z6);
            if (z13) {
                composerImpl3.startReplaceGroup(1539279930);
                String strStringResource10 = DpKt.stringResource(R.string.storage_open, composerImpl3);
                long j10 = ColorKt.CanvasSurface;
                zChanged = composerImpl3.changed(function1);
                objRememberedValue2 = composerImpl3.rememberedValue();
                if (zChanged) {
                    obj4 = objRememberedValue2;
                    WorkflowUiKt$$ExternalSyntheticLambda39 workflowUiKt$$ExternalSyntheticLambda316 = new WorkflowUiKt$$ExternalSyntheticLambda39((byte) 11);
                    workflowUiKt$$ExternalSyntheticLambda316.f$0 = function1;
                    VarHandle.storeStoreFence();
                    composerImpl3.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda316);
                    obj4 = workflowUiKt$$ExternalSyntheticLambda316;
                } else {
                    obj4 = objRememberedValue2;
                    WorkflowUiKt$$ExternalSyntheticLambda39 workflowUiKt$$ExternalSyntheticLambda317 = new WorkflowUiKt$$ExternalSyntheticLambda39((byte) 11);
                    workflowUiKt$$ExternalSyntheticLambda317.f$0 = function1;
                    VarHandle.storeStoreFence();
                    composerImpl3.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda317);
                    obj4 = workflowUiKt$$ExternalSyntheticLambda317;
                }
                KitKt.m679SecondaryButtonfWhpE4E(strStringResource10, null, false, j10, null, (Function0) obj4, composerImpl3, 3072, 22);
                z7 = false;
            } else {
                z7 = false;
                composerImpl3.startReplaceGroup(253919780);
            }
            composerImpl3.end(z7);
            composerImpl3.startReplaceGroup(253919780);
            composerImpl3.end(z7);
            if (z14) {
                i6 = 253919780;
                z8 = true;
                r12 = 0;
                composerImpl3.startReplaceGroup(253919780);
                composerImpl = composerImpl3;
            } else {
                i6 = 253919780;
                z8 = true;
                r12 = 0;
                composerImpl3.startReplaceGroup(253919780);
                composerImpl = composerImpl3;
            }
            composerImpl.end(r12);
            if (repairStepSlice.profileUsesUeFlowUi) {
                composerImpl.startReplaceGroup(i6);
            } else {
                composerImpl.startReplaceGroup(i6);
            }
            composerImpl.end(r12);
            if (z14) {
                z9 = false;
                composerImpl.startReplaceGroup(i6);
            } else {
                z9 = false;
                composerImpl.startReplaceGroup(i6);
            }
            composerImpl.end(z9);
        } else {
            composerImpl2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
