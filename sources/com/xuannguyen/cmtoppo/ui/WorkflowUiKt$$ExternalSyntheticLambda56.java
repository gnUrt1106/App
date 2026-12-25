package com.xuannguyen.cmtoppo.ui;

import android.graphics.Bitmap;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda1;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.RulerKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.service.UsdtWallet;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda56 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda56(MutableState mutableState, MutableState mutableState2, WorkflowState workflowState, Function1 function1) {
        this.$r8$classId = (byte) 5;
        this.f$3 = mutableState;
        this.f$0 = workflowState;
        this.f$2 = mutableState2;
        this.f$1 = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        Modifier.Companion companion;
        boolean z;
        Object obj4;
        byte b = this.$r8$classId;
        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = (WorkflowState) this.f$0;
                Function1 function1 = (Function1) this.f$1;
                Journey journey = (Journey) this.f$2;
                MutableState mutableState = (MutableState) this.f$3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    boolean z2 = (workflowState.reporting || workflowState.getRunning()) ? false : true;
                    boolean zChanged = composerImpl.changed(function1) | composerImpl.changed(journey.ordinal());
                    Object objRememberedValue = composerImpl.rememberedValue();
                    Object obj5 = objRememberedValue;
                    if (zChanged || objRememberedValue == neverEqualPolicy) {
                        WorkflowUiKt$$ExternalSyntheticLambda37 workflowUiKt$$ExternalSyntheticLambda37 = new WorkflowUiKt$$ExternalSyntheticLambda37();
                        workflowUiKt$$ExternalSyntheticLambda37.f$0 = function1;
                        workflowUiKt$$ExternalSyntheticLambda37.f$1 = journey;
                        workflowUiKt$$ExternalSyntheticLambda37.f$2 = mutableState;
                        VarHandle.storeStoreFence();
                        composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda37);
                        obj5 = workflowUiKt$$ExternalSyntheticLambda37;
                    }
                    WorkflowUiKt$$ExternalSyntheticLambda81 workflowUiKt$$ExternalSyntheticLambda81 = new WorkflowUiKt$$ExternalSyntheticLambda81((byte) 0);
                    workflowUiKt$$ExternalSyntheticLambda81.f$0 = workflowState;
                    VarHandle.storeStoreFence();
                    ButtonKt.TextButton((Function0) obj5, null, z2, null, null, null, Thread_jvmKt.rememberComposableLambda(-1040279871, workflowUiKt$$ExternalSyntheticLambda81, composerImpl), composerImpl, 805306368, 506);
                }
                break;
            case 1:
                Modifier modifier = (Modifier) this.f$0;
                MutableState mutableState2 = (MutableState) this.f$3;
                ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.f$1;
                BasicTextContextMenuProvider basicTextContextMenuProvider = (BasicTextContextMenuProvider) this.f$2;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Object objRememberedValue2 = composerImpl2.rememberedValue();
                    byte b2 = 7;
                    if (objRememberedValue2 == neverEqualPolicy) {
                        obj3 = objRememberedValue2;
                        WorkflowUiKt$$ExternalSyntheticLambda94 workflowUiKt$$ExternalSyntheticLambda94 = new WorkflowUiKt$$ExternalSyntheticLambda94((byte) 7);
                        workflowUiKt$$ExternalSyntheticLambda94.f$0 = mutableState2;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda94);
                        obj3 = workflowUiKt$$ExternalSyntheticLambda94;
                    }
                    obj3 = objRememberedValue2;
                    Modifier modifierOnGloballyPositioned = RulerKt.onGloballyPositioned(modifier, (Function1) obj3);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, true);
                    int iHashCode = Long.hashCode(composerImpl2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl2, modifierOnGloballyPositioned);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl2.useNode();
                    }
                    Updater.m259setimpl(composerImpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl2, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl2, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                    composableLambdaImpl.invoke((Object) composerImpl2, (Object) 0);
                    Object objRememberedValue3 = composerImpl2.rememberedValue();
                    Object obj6 = objRememberedValue3;
                    if (objRememberedValue3 == neverEqualPolicy) {
                        TooltipKt$$ExternalSyntheticLambda1 tooltipKt$$ExternalSyntheticLambda1 = new TooltipKt$$ExternalSyntheticLambda1(b2);
                        tooltipKt$$ExternalSyntheticLambda1.f$0 = mutableState2;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(tooltipKt$$ExternalSyntheticLambda1);
                        obj6 = tooltipKt$$ExternalSyntheticLambda1;
                    }
                    basicTextContextMenuProvider.ContextMenu((Function0) obj6, composerImpl2, 6);
                    composerImpl2.end(true);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeQrZoomDialog((Bitmap) this.f$0, (String) this.f$1, (String) this.f$2, (Function0) this.f$3, (Composer) obj, Updater.updateChangedFlags(3073));
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                Long l = (Long) this.f$0;
                String str = (String) this.f$1;
                UsdtWallet usdtWallet = (UsdtWallet) this.f$2;
                String str2 = (String) this.f$3;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (!composerImpl3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion2, 16.0f, 14.0f);
                    Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_4 = OffsetKt.m123spacedBy0680j_4(10.0f);
                    BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$SpacedAlignedM123spacedBy0680j_4, horizontal, composerImpl3, 6);
                    int iHashCode2 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl3.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierM119paddingVpY3zN4);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$2);
                    } else {
                        composerImpl3.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl3, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl3, numValueOf, composeUiNode$Companion$SetModifier$3);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl3, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
                    String strStringResource = DpKt.stringResource(R.string.ue_act_usdt_card_title, composerImpl3);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                    TextStyle textStyle = ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).labelMedium;
                    long j = ColorKt.Muted;
                    TextKt.m246TextNvy7gAk(strStringResource, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl3, 384, 0, 131066);
                    Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion2, 1.0f);
                    BoxScopeInstance boxScopeInstance = OffsetKt.SpaceBetween;
                    BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(boxScopeInstance, vertical, composerImpl3, 54);
                    int iHashCode3 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl3.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierFillMaxWidth);
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$2);
                    } else {
                        composerImpl3.useNode();
                    }
                    Updater.m259setimpl(composerImpl3, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl3, composeUiNode$Companion$SetModifier$3, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl3, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.usdt_network_label, composerImpl3), OffsetKt.m122paddingqDBjuR0$default(RowScope.weight$default(), 0.0f, 0.0f, 8.0f, 0.0f, 11), j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl3, 384, 0, 131064);
                    String strStringResource2 = DpKt.stringResource(usdtWallet.network.equals("TRC20") ? R.string.usdt_network_trc20 : R.string.usdt_network_bep20, composerImpl3);
                    TextStyle textStyle2 = ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).titleSmall;
                    long j2 = ColorKt.Ink;
                    TextKt.m246TextNvy7gAk(strStringResource2, null, j2, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, textStyle2, composerImpl3, 384, 27648, 106490);
                    ComposerImpl composerImpl4 = composerImpl3;
                    composerImpl4.end(true);
                    if (l == null || l.longValue() <= 0 || str == null) {
                        companion = companion2;
                        z = false;
                        composerImpl4.startReplaceGroup(-273020976);
                    } else {
                        composerImpl4.startReplaceGroup(150307336);
                        KitKt.Hairline(null, composerImpl4, 0);
                        Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion2, 1.0f);
                        RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(boxScopeInstance, vertical, composerImpl4, 54);
                        int iHashCode4 = Long.hashCode(composerImpl4.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl4.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl4, modifierFillMaxWidth2);
                        composerImpl4.startReusableNode();
                        if (composerImpl4.inserting) {
                            composerImpl4.createNode(layoutNode$Companion$Constructor$2);
                        } else {
                            composerImpl4.useNode();
                        }
                        Updater.m259setimpl(composerImpl4, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                        Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$2);
                        ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode4, composerImpl4, composeUiNode$Companion$SetModifier$3, composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$1);
                        Updater.m259setimpl(composerImpl4, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$4);
                        Modifier modifierM122paddingqDBjuR0$default = OffsetKt.m122paddingqDBjuR0$default(RowScope.weight$default(), 0.0f, 0.0f, 10.0f, 0.0f, 11);
                        ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(1.0f), horizontal, composerImpl4, 6);
                        int iHashCode5 = Long.hashCode(composerImpl4.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = composerImpl4.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier5 = AbsoluteAlignment.materializeModifier(composerImpl4, modifierM122paddingqDBjuR0$default);
                        composerImpl4.startReusableNode();
                        if (composerImpl4.inserting) {
                            composerImpl4.createNode(layoutNode$Companion$Constructor$2);
                        } else {
                            composerImpl4.useNode();
                        }
                        Updater.m259setimpl(composerImpl4, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                        Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, composeUiNode$Companion$SetModifier$2);
                        ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode5, composerImpl4, composeUiNode$Companion$SetModifier$3, composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$1);
                        Updater.m259setimpl(composerImpl4, modifierMaterializeModifier5, composeUiNode$Companion$SetModifier$4);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_act_usdt_net_amount, composerImpl4), null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl4.consume(staticProvidableCompositionLocal)).labelSmall, composerImpl4, 384, 0, 131066);
                        companion = companion2;
                        TextKt.m246TextNvy7gAk(str, null, j2, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl4.consume(staticProvidableCompositionLocal)).titleSmall.merge(WorkflowUiKt.Tabular), composerImpl4, 384, 0, 131066);
                        composerImpl4 = composerImpl4;
                        composerImpl4.end(true);
                        UeWorkflowUiKt.UeCopyChip(l.toString(), "usdt_copy_amount", false, composerImpl4, 48, 4);
                        composerImpl4.end(true);
                        z = false;
                    }
                    composerImpl4.end(z);
                    Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                    RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
                    long j3 = ColorKt.Canvas;
                    UeWorkflowUiKt$$ExternalSyntheticLambda1 ueWorkflowUiKt$$ExternalSyntheticLambda1 = new UeWorkflowUiKt$$ExternalSyntheticLambda1((byte) 1);
                    ueWorkflowUiKt$$ExternalSyntheticLambda1.f$0 = usdtWallet;
                    VarHandle.storeStoreFence();
                    ComposerImpl composerImpl5 = composerImpl4;
                    SurfaceKt.m242SurfaceT9BRK9s(modifierFillMaxWidth3, roundedCornerShape, j3, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-1569785299, ueWorkflowUiKt$$ExternalSyntheticLambda1, composerImpl4), composerImpl5, 12583302, 120);
                    Modifier modifierFillMaxWidth4 = SizeKt.fillMaxWidth(companion, 1.0f);
                    long j4 = ColorKt.WarningContainer;
                    KitKt$$ExternalSyntheticLambda27 kitKt$$ExternalSyntheticLambda27 = new KitKt$$ExternalSyntheticLambda27((byte) 28);
                    kitKt$$ExternalSyntheticLambda27.f$0 = str2;
                    kitKt$$ExternalSyntheticLambda27.f$1 = usdtWallet;
                    VarHandle.storeStoreFence();
                    SurfaceKt.m242SurfaceT9BRK9s(modifierFillMaxWidth4, roundedCornerShape, j4, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(1702744228, kitKt$$ExternalSyntheticLambda27, composerImpl5), composerImpl5, 12583302, 120);
                    composerImpl5.end(true);
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                WorkflowUiKt.PreparationCard((DownloadStepSlice) this.f$0, (ElapsedTimerSlice) this.f$2, (Cta) this.f$3, (Function1) this.f$1, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            default:
                MutableState mutableState3 = (MutableState) this.f$3;
                WorkflowState workflowState2 = (WorkflowState) this.f$0;
                MutableState mutableState4 = (MutableState) this.f$2;
                Function1 function2 = (Function1) this.f$1;
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl6 = (ComposerImpl) composer4;
                if (!composerImpl6.shouldExecute((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                    composerImpl6.skipToGroupEnd();
                } else {
                    boolean zChanged2 = composerImpl6.changed(mutableState3) | composerImpl6.changedInstance(workflowState2) | composerImpl6.changed(mutableState4) | composerImpl6.changed(function2);
                    Object objRememberedValue4 = composerImpl6.rememberedValue();
                    if (zChanged2 || objRememberedValue4 == neverEqualPolicy) {
                        obj4 = objRememberedValue4;
                        WorkflowUiKt$$ExternalSyntheticLambda15 workflowUiKt$$ExternalSyntheticLambda15 = new WorkflowUiKt$$ExternalSyntheticLambda15();
                        workflowUiKt$$ExternalSyntheticLambda15.f$0 = workflowState2;
                        workflowUiKt$$ExternalSyntheticLambda15.f$1 = function2;
                        workflowUiKt$$ExternalSyntheticLambda15.f$3 = mutableState3;
                        workflowUiKt$$ExternalSyntheticLambda15.f$4 = mutableState4;
                        VarHandle.storeStoreFence();
                        composerImpl6.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda15);
                        obj4 = workflowUiKt$$ExternalSyntheticLambda15;
                    }
                    ButtonKt.TextButton((Function0) obj4, TestTagKt.testTag(companion2, "confirm_two_phase_intro"), false, null, null, null, KitKt.f73lambda$76114386, composerImpl6, 805306416, 508);
                }
                break;
        }
        return unit;
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda56(byte b) {
        this.$r8$classId = b;
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda56(WorkflowState workflowState, Function1 function1, Journey journey, MutableState mutableState) {
        this.$r8$classId = (byte) 0;
        this.f$0 = workflowState;
        this.f$1 = function1;
        this.f$2 = journey;
        this.f$3 = mutableState;
    }
}
