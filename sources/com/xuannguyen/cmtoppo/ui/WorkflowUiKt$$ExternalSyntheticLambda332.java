package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowRowScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CheckboxKt$$ExternalSyntheticLambda0;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.Check;
import com.xuannguyen.cmtoppo.core.CrossRegionDirection;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.UeReleaseGroup;
import com.xuannguyen.cmtoppo.core.UpgradeHintPolicy;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda332 implements Function3 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ Function1 f$4;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda332(MutableState mutableState, UeReleaseGroup ueReleaseGroup, WorkflowState workflowState, Function1 function1, Function1 function2) {
        this.$r8$classId = (byte) 3;
        this.f$0 = ueReleaseGroup;
        this.f$3 = workflowState;
        this.f$2 = mutableState;
        this.f$4 = function1;
        this.f$1 = function2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4;
        String strStringResource;
        byte b = this.$r8$classId;
        byte b2 = 10;
        Unit unit = Unit.INSTANCE;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        boolean z = false;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ArrayList arrayList = (ArrayList) this.f$0;
                ArrayList arrayList2 = (ArrayList) this.f$1;
                MutableState mutableState = (MutableState) this.f$2;
                WorkflowState workflowState = (WorkflowState) this.f$3;
                Function1 function1 = this.f$4;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    if (arrayList.isEmpty()) {
                        composerImpl.startReplaceGroup(-1100205093);
                        RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(14.0f), Alignment.Companion.CenterVertically, composerImpl, 54);
                        int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, companion);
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
                        KitKt.m683StatusGlyphuFdPcIQ(Status.Running, 0.0f, false, composerImpl, 6, 6);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.checks_running, composerImpl), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).bodyLarge, composerImpl, 384, 0, 131066);
                        composerImpl.end(true);
                        composerImpl.end(false);
                    } else {
                        composerImpl.startReplaceGroup(2042728577);
                        KitKt.m676Notice3IgeMak(DpKt.stringResource(R.string.checks_summary, new Object[]{Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size())}, composerImpl), arrayList2.size() < arrayList.size() ? ColorKt.Danger : ColorKt.Success, TestTagKt.testTag(companion, "checks_summary"), composerImpl, 384, 0);
                        composerImpl.end(false);
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        if (!arrayList2.contains((Check) obj5)) {
                            arrayList3.add(obj5);
                        }
                    }
                    ArrayList arrayListPlus = CollectionsKt.plus((Collection) arrayList3, ((Boolean) mutableState.getValue()).booleanValue() ? arrayList2 : EmptyList.INSTANCE);
                    if (arrayListPlus.isEmpty()) {
                        composerImpl.startReplaceGroup(-1293477972);
                    } else {
                        composerImpl.startReplaceGroup(-1099632368);
                        KitKt.Hairline(null, composerImpl, 0);
                        WorkflowUiKt$$ExternalSyntheticLambda36 workflowUiKt$$ExternalSyntheticLambda36 = new WorkflowUiKt$$ExternalSyntheticLambda36(b2);
                        workflowUiKt$$ExternalSyntheticLambda36.f$0 = workflowState;
                        workflowUiKt$$ExternalSyntheticLambda36.f$1 = function1;
                        VarHandle.storeStoreFence();
                        KitKt.Rows(arrayListPlus, Thread_jvmKt.rememberComposableLambda(-702487939, workflowUiKt$$ExternalSyntheticLambda36, composerImpl), composerImpl, 48);
                    }
                    composerImpl.end(false);
                    if (arrayList2.isEmpty()) {
                        composerImpl.startReplaceGroup(-1293477972);
                    } else {
                        composerImpl.startReplaceGroup(-1099532579);
                        KitKt.Hairline(null, composerImpl, 0);
                        boolean zChanged = composerImpl.changed(mutableState);
                        Object objRememberedValue = composerImpl.rememberedValue();
                        if (zChanged || objRememberedValue == neverEqualPolicy) {
                            obj4 = objRememberedValue;
                            WorkflowUiKt$$ExternalSyntheticLambda33 workflowUiKt$$ExternalSyntheticLambda33 = new WorkflowUiKt$$ExternalSyntheticLambda33((byte) 28);
                            workflowUiKt$$ExternalSyntheticLambda33.f$0 = mutableState;
                            VarHandle.storeStoreFence();
                            composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda33);
                            obj4 = workflowUiKt$$ExternalSyntheticLambda33;
                        }
                        Function0 function0 = (Function0) obj4;
                        PaddingValuesImpl paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        WorkflowUiKt$$ExternalSyntheticLambda158 workflowUiKt$$ExternalSyntheticLambda158 = new WorkflowUiKt$$ExternalSyntheticLambda158((byte) 13);
                        workflowUiKt$$ExternalSyntheticLambda158.f$0 = arrayList2;
                        workflowUiKt$$ExternalSyntheticLambda158.f$1 = mutableState;
                        VarHandle.storeStoreFence();
                        ButtonKt.TextButton(function0, null, false, null, null, paddingValuesImpl, Thread_jvmKt.rememberComposableLambda(1982951014, workflowUiKt$$ExternalSyntheticLambda158, composerImpl), composerImpl, 817889280, 382);
                    }
                    composerImpl.end(false);
                }
                break;
            case 1:
                UeReconnectGuideSpec ueReconnectGuideSpec = (UeReconnectGuideSpec) this.f$0;
                MutableState mutableState2 = (MutableState) this.f$2;
                MutableState mutableState3 = (MutableState) this.f$1;
                WorkflowState workflowState2 = (WorkflowState) this.f$3;
                Function1 function2 = this.f$4;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((FlowRowScopeInstance) obj).getClass();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    if (ueReconnectGuideSpec.showColorOsPhotos) {
                        composerImpl2.startReplaceGroup(-244522078);
                        String strStringResource2 = DpKt.stringResource(((Boolean) mutableState2.getValue()).booleanValue() ? R.string.ue_conn_photos_hide : R.string.ue_conn_photos_show, composerImpl2);
                        boolean zChanged2 = composerImpl2.changed(mutableState2);
                        Object objRememberedValue2 = composerImpl2.rememberedValue();
                        Object obj6 = objRememberedValue2;
                        if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                            WorkflowUiKt$$ExternalSyntheticLambda33 workflowUiKt$$ExternalSyntheticLambda34 = new WorkflowUiKt$$ExternalSyntheticLambda33((byte) 9);
                            workflowUiKt$$ExternalSyntheticLambda34.f$0 = mutableState2;
                            VarHandle.storeStoreFence();
                            composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda34);
                            obj6 = workflowUiKt$$ExternalSyntheticLambda34;
                        }
                        UeWorkflowUiKt.m688UeTextLinkcf5BqRc(strStringResource2, null, 0L, (Function0) obj6, composerImpl2, 0, 6);
                    } else {
                        composerImpl2.startReplaceGroup(-581026055);
                    }
                    composerImpl2.end(false);
                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), Alignment.Companion.CenterVertically, composerImpl2, 54);
                    int iHashCode2 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl2, companion);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$2);
                    } else {
                        composerImpl2.useNode();
                    }
                    Updater.m259setimpl(composerImpl2, rowMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl2, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl2, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier2, ComposeUiNode.Companion.SetModifier);
                    String strStringResource3 = DpKt.stringResource(((Boolean) mutableState3.getValue()).booleanValue() ? R.string.ue_conn_manual_port_hide : R.string.ue_conn_manual_port_show, composerImpl2);
                    boolean zChanged3 = composerImpl2.changed(mutableState3);
                    Object objRememberedValue3 = composerImpl2.rememberedValue();
                    Object obj7 = objRememberedValue3;
                    if (zChanged3 || objRememberedValue3 == neverEqualPolicy) {
                        WorkflowUiKt$$ExternalSyntheticLambda33 workflowUiKt$$ExternalSyntheticLambda35 = new WorkflowUiKt$$ExternalSyntheticLambda33((byte) 10);
                        workflowUiKt$$ExternalSyntheticLambda35.f$0 = mutableState3;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda35);
                        obj7 = workflowUiKt$$ExternalSyntheticLambda35;
                    }
                    UeWorkflowUiKt.m688UeTextLinkcf5BqRc(strStringResource3, "manual_ports", 0L, (Function0) obj7, composerImpl2, 48, 4);
                    boolean z2 = workflowState2.connectionBusy || workflowState2.connectionSetup.discovering;
                    String strStringResource4 = DpKt.stringResource(z2 ? R.string.connection_cancel : R.string.connection_search_again, composerImpl2);
                    long j = ColorKt.Ink;
                    boolean zChanged4 = composerImpl2.changed(function2) | composerImpl2.changed(z2);
                    Object objRememberedValue4 = composerImpl2.rememberedValue();
                    Object obj8 = objRememberedValue4;
                    if (zChanged4 || objRememberedValue4 == neverEqualPolicy) {
                        CheckboxKt$$ExternalSyntheticLambda0 checkboxKt$$ExternalSyntheticLambda0 = new CheckboxKt$$ExternalSyntheticLambda0((byte) 6);
                        checkboxKt$$ExternalSyntheticLambda0.f$0 = function2;
                        checkboxKt$$ExternalSyntheticLambda0.f$1 = z2;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(checkboxKt$$ExternalSyntheticLambda0);
                        obj8 = checkboxKt$$ExternalSyntheticLambda0;
                    }
                    UeWorkflowUiKt.m688UeTextLinkcf5BqRc(strStringResource4, null, j, (Function0) obj8, composerImpl2, 384, 2);
                    composerImpl2.end(true);
                }
                break;
            case 2:
                String str = (String) this.f$0;
                String str2 = (String) this.f$1;
                String str3 = (String) this.f$2;
                String str4 = (String) this.f$3;
                Function1 function3 = this.f$4;
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (!composerImpl3.shouldExecute((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    if (str != null && !StringsKt.isBlank(str) && str2 != null && !StringsKt.isBlank(str2)) {
                        composerImpl3.startReplaceGroup(-635537403);
                        strStringResource = DpKt.stringResource(R.string.ue_old_kernel_body_range, new Object[]{str3, str4, str, str2}, composerImpl3);
                        composerImpl3.end(false);
                    } else if (str == null || StringsKt.isBlank(str)) {
                        composerImpl3.startReplaceGroup(-635526430);
                        strStringResource = DpKt.stringResource(R.string.ue_old_kernel_body, new Object[]{str3}, composerImpl3);
                        composerImpl3.end(false);
                    } else {
                        composerImpl3.startReplaceGroup(-635531520);
                        strStringResource = DpKt.stringResource(R.string.ue_old_kernel_body_with_min, new Object[]{str3, str4, str}, composerImpl3);
                        composerImpl3.end(false);
                    }
                    TextKt.m246TextNvy7gAk(strStringResource, null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(TypographyKt.LocalTypography)).bodyMedium, composerImpl3, 384, 0, 131066);
                    String strStringResource5 = DpKt.stringResource(R.string.ue_open_system_update, composerImpl3);
                    Modifier modifierTestTag = TestTagKt.testTag(companion, "ue_old_kernel_update_btn");
                    long j2 = ColorKt.CanvasSurface;
                    boolean zChanged5 = composerImpl3.changed(function3);
                    Object objRememberedValue5 = composerImpl3.rememberedValue();
                    Object obj9 = objRememberedValue5;
                    if (zChanged5 || objRememberedValue5 == neverEqualPolicy) {
                        UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda8 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 23);
                        ueWorkflowUiKt$$ExternalSyntheticLambda8.f$0 = function3;
                        VarHandle.storeStoreFence();
                        composerImpl3.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda8);
                        obj9 = ueWorkflowUiKt$$ExternalSyntheticLambda8;
                    }
                    KitKt.m679SecondaryButtonfWhpE4E(strStringResource5, modifierTestTag, false, j2, null, (Function0) obj9, composerImpl3, 3120, 20);
                    UeWorkflowUiKt.UeSupportChannelsRow(function3, null, true, R.string.ue_support_direct_copy_label, composerImpl3, 384, 2);
                }
                break;
            default:
                UeReleaseGroup ueReleaseGroup = (UeReleaseGroup) this.f$0;
                WorkflowState workflowState3 = (WorkflowState) this.f$3;
                MutableState mutableState4 = (MutableState) this.f$2;
                Function1 function4 = this.f$4;
                Function1 function5 = (Function1) this.f$1;
                Composer composer4 = (Composer) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl4 = (ComposerImpl) composer4;
                if (!composerImpl4.shouldExecute((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    Modifier modifierTestTag2 = TestTagKt.testTag(OffsetKt.m122paddingqDBjuR0$default(OffsetKt.m120paddingVpY3zN4$default(ImageKt.scroll$default(SizeKt.fillMaxWidth(companion, 1.0f), ImageKt.rememberScrollState(composerImpl4), true), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 24.0f, 7), "keep_warning");
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), Alignment.Companion.Start, composerImpl4, 6);
                    int iHashCode3 = Long.hashCode(composerImpl4.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl4.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl4, modifierTestTag2);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$3 = ComposeUiNode.Companion.Constructor;
                    composerImpl4.startReusableNode();
                    if (composerImpl4.inserting) {
                        composerImpl4.createNode(layoutNode$Companion$Constructor$3);
                    } else {
                        composerImpl4.useNode();
                    }
                    Updater.m259setimpl(composerImpl4, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl4, Integer.valueOf(iHashCode3), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl4, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl4, modifierMaterializeModifier3, ComposeUiNode.Companion.SetModifier);
                    String strStringResource6 = DpKt.stringResource(R.string.ue_keep_sheet_title, composerImpl4);
                    Object objRememberedValue6 = composerImpl4.rememberedValue();
                    Object obj10 = objRememberedValue6;
                    if (objRememberedValue6 == neverEqualPolicy) {
                        KitKt$$ExternalSyntheticLambda0 kitKt$$ExternalSyntheticLambda0 = new KitKt$$ExternalSyntheticLambda0((byte) 22);
                        composerImpl4.updateRememberedValue(kitKt$$ExternalSyntheticLambda0);
                        obj10 = kitKt$$ExternalSyntheticLambda0;
                    }
                    Modifier modifierSemantics = SemanticsModifierKt.semantics(companion, false, (Function1) obj10);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                    TextKt.m246TextNvy7gAk(strStringResource6, modifierSemantics, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl4.consume(staticProvidableCompositionLocal)).titleLarge, composerImpl4, 384, 0, 131064);
                    Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                    RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
                    SurfaceKt.m242SurfaceT9BRK9s(modifierFillMaxWidth, roundedCornerShape, ColorKt.SuccessContainer, 0L, 0.0f, null, KitKt.lambda$1647338935, composerImpl4, 12583302, 120);
                    if (ueReleaseGroup.getPrimary().isVivo()) {
                        composerImpl4.startReplaceGroup(-77214746);
                    } else {
                        composerImpl4.startReplaceGroup(-27485786);
                        SurfaceKt.m242SurfaceT9BRK9s(SizeKt.fillMaxWidth(companion, 1.0f), roundedCornerShape, ColorKt.WarningContainer, 0L, 0.0f, null, KitKt.f66lambda$462788142, composerImpl4, 12583302, 120);
                    }
                    composerImpl4.end(false);
                    Set set = UpgradeHintPolicy.ROOT_PREPARE_FAILURE_RESOURCES;
                    RomProfile primary = ueReleaseGroup.keepProfile;
                    if (primary == null) {
                        primary = ueReleaseGroup.getPrimary();
                    }
                    CrossRegionDirection crossRegionDirection = UpgradeHintPolicy.crossRegionDirection(primary);
                    if (crossRegionDirection != null) {
                        composerImpl4.startReplaceGroup(-26904443);
                        Modifier modifierTestTag3 = TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "ue_keep_sheet_cross_region_caveats");
                        long j3 = ColorKt.Canvas;
                        UeWorkflowUiKt$$ExternalSyntheticLambda104 ueWorkflowUiKt$$ExternalSyntheticLambda104 = new UeWorkflowUiKt$$ExternalSyntheticLambda104(z ? 1 : 0);
                        ueWorkflowUiKt$$ExternalSyntheticLambda104.f$0 = crossRegionDirection;
                        VarHandle.storeStoreFence();
                        SurfaceKt.m242SurfaceT9BRK9s(modifierTestTag3, roundedCornerShape, j3, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-1503935479, ueWorkflowUiKt$$ExternalSyntheticLambda104, composerImpl4), composerImpl4, 12583302, 120);
                    } else {
                        composerImpl4.startReplaceGroup(-77214746);
                    }
                    composerImpl4.end(false);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(UeWorkflowUiKt.ueKeepNoteRes(ueReleaseGroup.getPrimary()), composerImpl4), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl4.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl4, 384, 0, 131066);
                    String strStringResource7 = DpKt.stringResource(R.string.ue_keep_continue, composerImpl4);
                    boolean editable = workflowState3.getEditable();
                    Modifier modifierTestTag4 = TestTagKt.testTag(companion, "ue_keep_continue");
                    boolean zChangedInstance = composerImpl4.changedInstance(ueReleaseGroup) | composerImpl4.changed(mutableState4) | composerImpl4.changed(function4) | composerImpl4.changedInstance(workflowState3) | composerImpl4.changed(function5);
                    Object objRememberedValue7 = composerImpl4.rememberedValue();
                    Object obj11 = objRememberedValue7;
                    if (zChangedInstance || objRememberedValue7 == neverEqualPolicy) {
                        UeWorkflowUiKt$$ExternalSyntheticLambda41 ueWorkflowUiKt$$ExternalSyntheticLambda41 = new UeWorkflowUiKt$$ExternalSyntheticLambda41((byte) 1);
                        ueWorkflowUiKt$$ExternalSyntheticLambda41.f$0 = ueReleaseGroup;
                        ueWorkflowUiKt$$ExternalSyntheticLambda41.f$1 = function4;
                        ueWorkflowUiKt$$ExternalSyntheticLambda41.f$2 = workflowState3;
                        ueWorkflowUiKt$$ExternalSyntheticLambda41.f$3 = function5;
                        ueWorkflowUiKt$$ExternalSyntheticLambda41.f$4 = mutableState4;
                        VarHandle.storeStoreFence();
                        composerImpl4.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda41);
                        obj11 = ueWorkflowUiKt$$ExternalSyntheticLambda41;
                    }
                    KitKt.PrimaryButton(strStringResource7, editable, modifierTestTag4, false, (Function0) obj11, composerImpl4, 384, 8);
                    String strStringResource8 = DpKt.stringResource(R.string.ue_keep_sheet_stay_wipe, composerImpl4);
                    long j4 = ColorKt.Canvas;
                    boolean zChangedInstance2 = composerImpl4.changedInstance(ueReleaseGroup) | composerImpl4.changed(mutableState4) | composerImpl4.changed(function4) | composerImpl4.changedInstance(workflowState3) | composerImpl4.changed(function5);
                    Object objRememberedValue8 = composerImpl4.rememberedValue();
                    Object obj12 = objRememberedValue8;
                    if (zChangedInstance2 || objRememberedValue8 == neverEqualPolicy) {
                        UeWorkflowUiKt$$ExternalSyntheticLambda41 ueWorkflowUiKt$$ExternalSyntheticLambda42 = new UeWorkflowUiKt$$ExternalSyntheticLambda41((byte) 2);
                        ueWorkflowUiKt$$ExternalSyntheticLambda42.f$0 = ueReleaseGroup;
                        ueWorkflowUiKt$$ExternalSyntheticLambda42.f$1 = function4;
                        ueWorkflowUiKt$$ExternalSyntheticLambda42.f$2 = workflowState3;
                        ueWorkflowUiKt$$ExternalSyntheticLambda42.f$3 = function5;
                        ueWorkflowUiKt$$ExternalSyntheticLambda42.f$4 = mutableState4;
                        VarHandle.storeStoreFence();
                        composerImpl4.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda42);
                        obj12 = ueWorkflowUiKt$$ExternalSyntheticLambda42;
                    }
                    KitKt.m679SecondaryButtonfWhpE4E(strStringResource8, null, false, j4, null, (Function0) obj12, composerImpl4, 3072, 22);
                    composerImpl4.end(true);
                }
                break;
        }
        return unit;
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda332(byte b) {
        this.$r8$classId = b;
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda332(String str, String str2, String str3, String str4, Function1 function1) {
        this.$r8$classId = (byte) 2;
        this.f$0 = str;
        this.f$1 = str2;
        this.f$2 = str3;
        this.f$3 = str4;
        this.f$4 = function1;
    }
}
