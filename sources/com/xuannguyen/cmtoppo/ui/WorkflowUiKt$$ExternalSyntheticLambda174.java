package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ReversibleFlowUi;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda174 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ Function1 f$1;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda174(byte b) {
        this.$r8$classId = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v8 */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ?? r14;
        boolean z;
        Object obj3;
        byte b = this.$r8$classId;
        byte b2 = 7;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = this.f$0;
                Function1 function1 = this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    long j = workflowState.reportFailed ? ColorKt.DangerContainer : ColorKt.CanvasSurface;
                    WorkflowUiKt$$ExternalSyntheticLambda36 workflowUiKt$$ExternalSyntheticLambda36 = new WorkflowUiKt$$ExternalSyntheticLambda36((byte) 4);
                    workflowUiKt$$ExternalSyntheticLambda36.f$0 = workflowState;
                    workflowUiKt$$ExternalSyntheticLambda36.f$1 = function1;
                    VarHandle.storeStoreFence();
                    KitKt.m680Section8V94_ZQ("", j, null, null, Thread_jvmKt.rememberComposableLambda(277730343, workflowUiKt$$ExternalSyntheticLambda36, composerImpl), composerImpl, 24582, 12);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                KitKt.RecoveryDetails(this.f$0, this.f$1, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            case 2:
                WorkflowState workflowState2 = this.f$0;
                Function1 function2 = this.f$1;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion, 16.0f, 16.0f);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), Alignment.Companion.Start, composerImpl2, 6);
                    int iHashCode = Long.hashCode(composerImpl2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl2, modifierM119paddingVpY3zN4);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl2.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl2, numValueOf, composeUiNode$Companion$SetModifier$3);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), Alignment.Companion.CenterVertically, composerImpl2, 54);
                    int iHashCode2 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl2, companion);
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl2.useNode();
                    }
                    Updater.m259setimpl(composerImpl2, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl2, composeUiNode$Companion$SetModifier$3, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
                    Modifier modifierM38backgroundbw27NRU = ImageKt.m38backgroundbw27NRU(SizeKt.m132size3ABfNKs(companion, 32.0f), ColorKt.WarningContainer, ShapeKt.TagShape);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                    int iHashCode3 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierM38backgroundbw27NRU);
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl2.useNode();
                    }
                    Updater.m259setimpl(composerImpl2, measurePolicyMaybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl2, composeUiNode$Companion$SetModifier$3, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
                    IconKt.m225Iconww6aTOc(MathKt.getErrorOutline(), null, SizeKt.m132size3ABfNKs(companion, 18.0f), ColorKt.Warning, composerImpl2, 3504, 0);
                    composerImpl2.end(true);
                    String strStringResource = DpKt.stringResource(R.string.vivo_postfix_retry_title, composerImpl2);
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                    TextStyle textStyle = ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).titleMedium;
                    FontWeight fontWeight = FontWeight.Bold;
                    long j2 = ColorKt.Ink;
                    TextKt.m246TextNvy7gAk(strStringResource, layoutWeightElement, j2, 0L, fontWeight, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl2, 1573248, 0, 131000);
                    composerImpl2.end(true);
                    RomProfile romProfile = workflowState2.profile;
                    ReversibleFlowUi reversibleFlowUi = workflowState2.reversibleFlow;
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(romProfile.getVivoRegionSwitch() ? R.string.ue_vivo_rs_postfix_retry_body : R.string.vivo_postfix_retry_body, composerImpl2), null, j2, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).bodyMedium, composerImpl2, 384, 0, 131066);
                    if (StringsKt.isBlank(reversibleFlowUi.targetOem)) {
                        r14 = 0;
                        composerImpl2.startReplaceGroup(-1371527273);
                    } else {
                        composerImpl2.startReplaceGroup(-1114387512);
                        r14 = 0;
                        KitKt.InfoRow(DpKt.stringResource(R.string.ue_vivo_confirm_market_label, composerImpl2), ObjectListKt$$ExternalSyntheticOutline0.m(reversibleFlowUi.targetMarket, " · ", reversibleFlowUi.targetOem), composerImpl2, 0);
                    }
                    composerImpl2.end(r14);
                    UeWorkflowUiKt.UeSupportSessionBox(workflowState2.sessionId, function2, composerImpl2, r14);
                    composerImpl2.end(true);
                }
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeVivoPostFixRetryCard(this.f$0, this.f$1, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            case 4:
                WorkflowState workflowState3 = this.f$0;
                Function1 function3 = this.f$1;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (!composerImpl3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    Modifier modifierM118padding3ABfNKs = OffsetKt.m118padding3ABfNKs(companion, 16.0f);
                    Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_4 = OffsetKt.m123spacedBy0680j_4(12.0f);
                    BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
                    ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement$SpacedAlignedM123spacedBy0680j_4, horizontal, composerImpl3, 6);
                    int iHashCode4 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl3.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierM118padding3ABfNKs);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$2);
                    } else {
                        composerImpl3.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$5 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl3, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$5);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$6 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$6);
                    Integer numValueOf2 = Integer.valueOf(iHashCode4);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$7 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl3, numValueOf2, composeUiNode$Companion$SetModifier$7);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$2 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$2);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$8 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl3, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$8);
                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(11.0f), Alignment.Companion.Top, composerImpl3, 54);
                    int iHashCode5 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = composerImpl3.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier5 = AbsoluteAlignment.materializeModifier(composerImpl3, companion);
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$2);
                    } else {
                        composerImpl3.useNode();
                    }
                    Updater.m259setimpl(composerImpl3, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$5);
                    Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, composeUiNode$Companion$SetModifier$6);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode5, composerImpl3, composeUiNode$Companion$SetModifier$7, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$2);
                    Updater.m259setimpl(composerImpl3, modifierMaterializeModifier5, composeUiNode$Companion$SetModifier$8);
                    Modifier modifierM132size3ABfNKs = SizeKt.m132size3ABfNKs(companion, 32.0f);
                    long j3 = ColorKt.WarningContainer;
                    Modifier modifierM38backgroundbw27NRU2 = ImageKt.m38backgroundbw27NRU(modifierM132size3ABfNKs, j3, ShapeKt.TagShape);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                    int iHashCode6 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope6 = composerImpl3.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier6 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierM38backgroundbw27NRU2);
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$2);
                    } else {
                        composerImpl3.useNode();
                    }
                    Updater.m259setimpl(composerImpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, composeUiNode$Companion$SetModifier$5);
                    Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope6, composeUiNode$Companion$SetModifier$6);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode6, composerImpl3, composeUiNode$Companion$SetModifier$7, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$2);
                    Updater.m259setimpl(composerImpl3, modifierMaterializeModifier6, composeUiNode$Companion$SetModifier$8);
                    ImageVector errorOutline = MathKt.getErrorOutline();
                    Modifier modifierM132size3ABfNKs2 = SizeKt.m132size3ABfNKs(companion, 18.0f);
                    long j4 = ColorKt.Warning;
                    IconKt.m225Iconww6aTOc(errorOutline, null, modifierM132size3ABfNKs2, j4, composerImpl3, 3504, 0);
                    composerImpl3.end(true);
                    LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(1.0f, true);
                    ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(2.0f), horizontal, composerImpl3, 6);
                    int iHashCode7 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope7 = composerImpl3.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier7 = AbsoluteAlignment.materializeModifier(composerImpl3, layoutWeightElement2);
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$2);
                    } else {
                        composerImpl3.useNode();
                    }
                    Updater.m259setimpl(composerImpl3, columnMeasurePolicy3, composeUiNode$Companion$SetModifier$5);
                    Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope7, composeUiNode$Companion$SetModifier$6);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode7, composerImpl3, composeUiNode$Companion$SetModifier$7, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$2);
                    Updater.m259setimpl(composerImpl3, modifierMaterializeModifier7, composeUiNode$Companion$SetModifier$8);
                    String strStringResource2 = DpKt.stringResource(R.string.ue_done_keep_cleanup_pending_title, composerImpl3);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = TypographyKt.LocalTypography;
                    TextKt.m246TextNvy7gAk(strStringResource2, null, j4, 0L, FontWeight.Bold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(staticProvidableCompositionLocal2)).titleSmall, composerImpl3, 1573248, 0, 131002);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_done_keep_cleanup_pending_body, composerImpl3), null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(staticProvidableCompositionLocal2)).bodySmall, composerImpl3, 384, 0, 131066);
                    composerImpl3.end(true);
                    composerImpl3.end(true);
                    if (StringsKt.isBlank(workflowState3.temporaryRootStatus)) {
                        z = false;
                        composerImpl3.startReplaceGroup(-182486774);
                    } else {
                        composerImpl3.startReplaceGroup(110734817);
                        TextKt.m246TextNvy7gAk(workflowState3.temporaryRootStatus, null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(staticProvidableCompositionLocal2)).bodySmall, composerImpl3, 384, 0, 131066);
                        z = false;
                    }
                    composerImpl3.end(z);
                    String strStringResource3 = DpKt.stringResource(workflowState3.connectionReady ? R.string.ue_done_keep_cleanup_now_btn : R.string.ue_done_keep_cleanup_connect_btn, composerImpl3);
                    Modifier modifierTestTag = TestTagKt.testTag(companion, "ue_cleanup_temp_root_btn");
                    boolean z2 = (workflowState3.getRunning() || workflowState3.rootBusy) ? false : true;
                    boolean zChanged = composerImpl3.changed(function3) | composerImpl3.changedInstance(workflowState3);
                    Object objRememberedValue = composerImpl3.rememberedValue();
                    if (zChanged || objRememberedValue == neverEqualPolicy) {
                        obj3 = objRememberedValue;
                        WorkflowUiKt$$ExternalSyntheticLambda17 workflowUiKt$$ExternalSyntheticLambda17 = new WorkflowUiKt$$ExternalSyntheticLambda17((byte) 9);
                        workflowUiKt$$ExternalSyntheticLambda17.f$0 = function3;
                        workflowUiKt$$ExternalSyntheticLambda17.f$1 = workflowState3;
                        VarHandle.storeStoreFence();
                        composerImpl3.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda17);
                        obj3 = workflowUiKt$$ExternalSyntheticLambda17;
                    }
                    obj3 = objRememberedValue;
                    KitKt.m679SecondaryButtonfWhpE4E(strStringResource3, modifierTestTag, z2, j3, null, (Function0) obj3, composerImpl3, 3120, 16);
                    composerImpl3.end(true);
                }
                break;
            case 5:
                WorkflowState workflowState4 = this.f$0;
                Function1 function4 = this.f$1;
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl4 = (ComposerImpl) composer4;
                if (!composerImpl4.shouldExecute((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    Modifier modifierM119paddingVpY3zN5 = OffsetKt.m119paddingVpY3zN4(companion, 16.0f, 14.0f);
                    Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_5 = OffsetKt.m123spacedBy0680j_4(10.0f);
                    BiasAlignment.Horizontal horizontal2 = Alignment.Companion.Start;
                    ColumnMeasurePolicy columnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(arrangement$SpacedAlignedM123spacedBy0680j_5, horizontal2, composerImpl4, 6);
                    int iHashCode8 = Long.hashCode(composerImpl4.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope8 = composerImpl4.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier8 = AbsoluteAlignment.materializeModifier(composerImpl4, modifierM119paddingVpY3zN5);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$3 = ComposeUiNode.Companion.Constructor;
                    composerImpl4.startReusableNode();
                    if (composerImpl4.inserting) {
                        composerImpl4.createNode(layoutNode$Companion$Constructor$3);
                    } else {
                        composerImpl4.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$9 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl4, columnMeasurePolicy4, composeUiNode$Companion$SetModifier$9);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$10 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope8, composeUiNode$Companion$SetModifier$10);
                    Integer numValueOf3 = Integer.valueOf(iHashCode8);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$11 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl4, numValueOf3, composeUiNode$Companion$SetModifier$11);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$3 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$3);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl4, modifierMaterializeModifier8, composeUiNode$Companion$SetModifier$12);
                    RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(11.0f), Alignment.Companion.Top, composerImpl4, 54);
                    int iHashCode9 = Long.hashCode(composerImpl4.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope9 = composerImpl4.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier9 = AbsoluteAlignment.materializeModifier(composerImpl4, companion);
                    composerImpl4.startReusableNode();
                    if (composerImpl4.inserting) {
                        composerImpl4.createNode(layoutNode$Companion$Constructor$3);
                    } else {
                        composerImpl4.useNode();
                    }
                    Updater.m259setimpl(composerImpl4, rowMeasurePolicy3, composeUiNode$Companion$SetModifier$9);
                    Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope9, composeUiNode$Companion$SetModifier$10);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode9, composerImpl4, composeUiNode$Companion$SetModifier$11, composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$3);
                    Updater.m259setimpl(composerImpl4, modifierMaterializeModifier9, composeUiNode$Companion$SetModifier$12);
                    Modifier modifierM132size3ABfNKs3 = SizeKt.m132size3ABfNKs(companion, 32.0f);
                    long j5 = ColorKt.WarningContainer;
                    Modifier modifierM38backgroundbw27NRU3 = ImageKt.m38backgroundbw27NRU(modifierM132size3ABfNKs3, j5, ShapeKt.TagShape);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                    int iHashCode10 = Long.hashCode(composerImpl4.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope10 = composerImpl4.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier10 = AbsoluteAlignment.materializeModifier(composerImpl4, modifierM38backgroundbw27NRU3);
                    composerImpl4.startReusableNode();
                    if (composerImpl4.inserting) {
                        composerImpl4.createNode(layoutNode$Companion$Constructor$3);
                    } else {
                        composerImpl4.useNode();
                    }
                    Updater.m259setimpl(composerImpl4, measurePolicyMaybeCachedBoxMeasurePolicy3, composeUiNode$Companion$SetModifier$9);
                    Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope10, composeUiNode$Companion$SetModifier$10);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode10, composerImpl4, composeUiNode$Companion$SetModifier$11, composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$3);
                    Updater.m259setimpl(composerImpl4, modifierMaterializeModifier10, composeUiNode$Companion$SetModifier$12);
                    ImageVector errorOutline2 = MathKt.getErrorOutline();
                    Modifier modifierM132size3ABfNKs4 = SizeKt.m132size3ABfNKs(companion, 18.0f);
                    long j6 = ColorKt.Warning;
                    IconKt.m225Iconww6aTOc(errorOutline2, null, modifierM132size3ABfNKs4, j6, composerImpl4, 3504, 0);
                    composerImpl4.end(true);
                    LayoutWeightElement layoutWeightElement3 = new LayoutWeightElement(1.0f, true);
                    ColumnMeasurePolicy columnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(4.0f), horizontal2, composerImpl4, 6);
                    int iHashCode11 = Long.hashCode(composerImpl4.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope11 = composerImpl4.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier11 = AbsoluteAlignment.materializeModifier(composerImpl4, layoutWeightElement3);
                    composerImpl4.startReusableNode();
                    if (composerImpl4.inserting) {
                        composerImpl4.createNode(layoutNode$Companion$Constructor$3);
                    } else {
                        composerImpl4.useNode();
                    }
                    Updater.m259setimpl(composerImpl4, columnMeasurePolicy5, composeUiNode$Companion$SetModifier$9);
                    Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope11, composeUiNode$Companion$SetModifier$10);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode11, composerImpl4, composeUiNode$Companion$SetModifier$11, composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$3);
                    Updater.m259setimpl(composerImpl4, modifierMaterializeModifier11, composeUiNode$Companion$SetModifier$12);
                    String strStringResource4 = DpKt.stringResource(R.string.ue_done_reboot_retry_title, composerImpl4);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = TypographyKt.LocalTypography;
                    TextKt.m246TextNvy7gAk(strStringResource4, null, j6, 0L, FontWeight.Bold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl4.consume(staticProvidableCompositionLocal3)).titleSmall, composerImpl4, 1573248, 0, 131002);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(workflowState4.wipe ? R.string.ue_done_reboot_retry_wipe_body : R.string.ue_done_reboot_retry_keep_body, composerImpl4), null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl4.consume(staticProvidableCompositionLocal3)).bodySmall, composerImpl4, 384, 0, 131066);
                    TextKt.m246TextNvy7gAk(workflowState4.error, null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl4.consume(staticProvidableCompositionLocal3)).bodySmall, composerImpl4, 384, 0, 131066);
                    composerImpl4.end(true);
                    composerImpl4.end(true);
                    String strStringResource5 = DpKt.stringResource(R.string.ue_done_reboot_send_report_btn, composerImpl4);
                    boolean z3 = (workflowState4.reporting || workflowState4.busy) ? false : true;
                    boolean zChanged2 = composerImpl4.changed(function4);
                    Object objRememberedValue2 = composerImpl4.rememberedValue();
                    Object obj4 = objRememberedValue2;
                    if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                        UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda8 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 7);
                        ueWorkflowUiKt$$ExternalSyntheticLambda8.f$0 = function4;
                        VarHandle.storeStoreFence();
                        composerImpl4.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda8);
                        obj4 = ueWorkflowUiKt$$ExternalSyntheticLambda8;
                    }
                    KitKt.m679SecondaryButtonfWhpE4E(strStringResource5, null, z3, j5, null, (Function0) obj4, composerImpl4, 3072, 18);
                    composerImpl4.end(true);
                }
                break;
            case 6:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeVivoRfInteractiveChatCard(this.f$0, this.f$1, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeUnsupportedBuildRemoteSupportBox(this.f$0, this.f$1, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            case 8:
                WorkflowState workflowState5 = this.f$0;
                Function1 function5 = this.f$1;
                Composer composer5 = (Composer) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl5 = (ComposerImpl) composer5;
                if (!composerImpl5.shouldExecute((iIntValue5 & 3) != 2, iIntValue5 & 1)) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    Modifier modifierM119paddingVpY3zN6 = OffsetKt.m119paddingVpY3zN4(companion, 16.0f, 14.0f);
                    ColumnMeasurePolicy columnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), Alignment.Companion.Start, composerImpl5, 6);
                    int iHashCode12 = Long.hashCode(composerImpl5.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope12 = composerImpl5.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier12 = AbsoluteAlignment.materializeModifier(composerImpl5, modifierM119paddingVpY3zN6);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$4 = ComposeUiNode.Companion.Constructor;
                    composerImpl5.startReusableNode();
                    if (composerImpl5.inserting) {
                        composerImpl5.createNode(layoutNode$Companion$Constructor$4);
                    } else {
                        composerImpl5.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl5, columnMeasurePolicy6, composeUiNode$Companion$SetModifier$13);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl5, persistentCompositionLocalHashMapCurrentCompositionLocalScope12, composeUiNode$Companion$SetModifier$14);
                    Integer numValueOf4 = Integer.valueOf(iHashCode12);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl5, numValueOf4, composeUiNode$Companion$SetModifier$15);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$4 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl5, ownerSnapshotObserver$onCommitAffectingLayout$4);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl5, modifierMaterializeModifier12, composeUiNode$Companion$SetModifier$16);
                    Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                    RowMeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), Alignment.Companion.CenterVertically, composerImpl5, 54);
                    int iHashCode13 = Long.hashCode(composerImpl5.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope13 = composerImpl5.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier13 = AbsoluteAlignment.materializeModifier(composerImpl5, modifierFillMaxWidth);
                    composerImpl5.startReusableNode();
                    if (composerImpl5.inserting) {
                        composerImpl5.createNode(layoutNode$Companion$Constructor$4);
                    } else {
                        composerImpl5.useNode();
                    }
                    Updater.m259setimpl(composerImpl5, rowMeasurePolicy4, composeUiNode$Companion$SetModifier$13);
                    Updater.m259setimpl(composerImpl5, persistentCompositionLocalHashMapCurrentCompositionLocalScope13, composeUiNode$Companion$SetModifier$14);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode13, composerImpl5, composeUiNode$Companion$SetModifier$15, composerImpl5, ownerSnapshotObserver$onCommitAffectingLayout$4);
                    Updater.m259setimpl(composerImpl5, modifierMaterializeModifier13, composeUiNode$Companion$SetModifier$16);
                    Modifier modifierM38backgroundbw27NRU4 = ImageKt.m38backgroundbw27NRU(SizeKt.m132size3ABfNKs(companion, 32.0f), ColorKt.SuccessContainer, ShapeKt.TagShape);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                    int iHashCode14 = Long.hashCode(composerImpl5.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope14 = composerImpl5.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier14 = AbsoluteAlignment.materializeModifier(composerImpl5, modifierM38backgroundbw27NRU4);
                    composerImpl5.startReusableNode();
                    if (composerImpl5.inserting) {
                        composerImpl5.createNode(layoutNode$Companion$Constructor$4);
                    } else {
                        composerImpl5.useNode();
                    }
                    Updater.m259setimpl(composerImpl5, measurePolicyMaybeCachedBoxMeasurePolicy4, composeUiNode$Companion$SetModifier$13);
                    Updater.m259setimpl(composerImpl5, persistentCompositionLocalHashMapCurrentCompositionLocalScope14, composeUiNode$Companion$SetModifier$14);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode14, composerImpl5, composeUiNode$Companion$SetModifier$15, composerImpl5, ownerSnapshotObserver$onCommitAffectingLayout$4);
                    Updater.m259setimpl(composerImpl5, modifierMaterializeModifier14, composeUiNode$Companion$SetModifier$16);
                    IconKt.m225Iconww6aTOc(androidx.compose.ui.geometry.SizeKt.getCheck(), null, SizeKt.m132size3ABfNKs(companion, 18.0f), ColorKt.Success, composerImpl5, 3504, 0);
                    composerImpl5.end(true);
                    String strStringResource6 = DpKt.stringResource(R.string.vivo_cn_camera_active_card_title, composerImpl5);
                    LayoutWeightElement layoutWeightElement4 = new LayoutWeightElement(1.0f, true);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal4 = TypographyKt.LocalTypography;
                    TextKt.m246TextNvy7gAk(strStringResource6, layoutWeightElement4, ColorKt.Ink, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl5.consume(staticProvidableCompositionLocal4)).titleSmall, composerImpl5, 1573248, 0, 131000);
                    composerImpl5.end(true);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.vivo_cn_camera_active_card_desc, composerImpl5), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl5.consume(staticProvidableCompositionLocal4)).bodySmall, composerImpl5, 384, 0, 131066);
                    String strStringResource7 = DpKt.stringResource(R.string.vivo_cn_camera_action_rollback, composerImpl5);
                    boolean z4 = workflowState5.getEditable() && !workflowState5.getRunning();
                    Modifier modifierTestTag2 = TestTagKt.testTag(companion, "ue_vivo_cn_camera_rollback_btn");
                    long j7 = ColorKt.Canvas;
                    boolean zChanged3 = composerImpl5.changed(function5);
                    Object objRememberedValue3 = composerImpl5.rememberedValue();
                    Object obj5 = objRememberedValue3;
                    if (zChanged3 || objRememberedValue3 == neverEqualPolicy) {
                        UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda9 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 4);
                        ueWorkflowUiKt$$ExternalSyntheticLambda9.f$0 = function5;
                        VarHandle.storeStoreFence();
                        composerImpl5.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda9);
                        obj5 = ueWorkflowUiKt$$ExternalSyntheticLambda9;
                    }
                    KitKt.m679SecondaryButtonfWhpE4E(strStringResource7, modifierTestTag2, z4, j7, null, (Function0) obj5, composerImpl5, 3120, 16);
                    composerImpl5.end(true);
                }
                break;
            case 9:
                WorkflowState workflowState6 = this.f$0;
                Function1 function6 = this.f$1;
                Composer composer6 = (Composer) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl6 = (ComposerImpl) composer6;
                if (!composerImpl6.shouldExecute((iIntValue6 & 3) != 2, iIntValue6 & 1)) {
                    composerImpl6.skipToGroupEnd();
                } else {
                    String strStringResource8 = DpKt.stringResource(R.string.connection_required_title, composerImpl6);
                    long j8 = ColorKt.DangerContainer;
                    Modifier modifierTestTag3 = TestTagKt.testTag(companion, "connection_required");
                    WorkflowUiKt$$ExternalSyntheticLambda36 workflowUiKt$$ExternalSyntheticLambda37 = new WorkflowUiKt$$ExternalSyntheticLambda36((byte) 5);
                    workflowUiKt$$ExternalSyntheticLambda37.f$0 = workflowState6;
                    workflowUiKt$$ExternalSyntheticLambda37.f$1 = function6;
                    VarHandle.storeStoreFence();
                    KitKt.m680Section8V94_ZQ(strStringResource8, j8, modifierTestTag3, null, Thread_jvmKt.rememberComposableLambda(-1977318035, workflowUiKt$$ExternalSyntheticLambda37, composerImpl6), composerImpl6, 25008, 8);
                }
                break;
            case 10:
                WorkflowState workflowState7 = this.f$0;
                Function1 function7 = this.f$1;
                Composer composer7 = (Composer) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl7 = (ComposerImpl) composer7;
                if (!composerImpl7.shouldExecute((iIntValue7 & 3) != 2, iIntValue7 & 1)) {
                    composerImpl7.skipToGroupEnd();
                } else {
                    UeWorkflowUiKt.UeVivoPostFixRetryCard(workflowState7, function7, composerImpl7, 0);
                }
                break;
            case 11:
                WorkflowState workflowState8 = this.f$0;
                Function1 function8 = this.f$1;
                Composer composer8 = (Composer) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl8 = (ComposerImpl) composer8;
                if (!composerImpl8.shouldExecute((iIntValue8 & 3) != 2, iIntValue8 & 1)) {
                    composerImpl8.skipToGroupEnd();
                } else {
                    WorkflowUiKt.SimPrerequisite(workflowState8, function8, composerImpl8, 0);
                }
                break;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                WorkflowState workflowState9 = this.f$0;
                Function1 function9 = this.f$1;
                Composer composer9 = (Composer) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl9 = (ComposerImpl) composer9;
                if (!composerImpl9.shouldExecute((iIntValue9 & 3) != 2, iIntValue9 & 1)) {
                    composerImpl9.skipToGroupEnd();
                } else {
                    WorkflowUiKt.CompletionCard(workflowState9, function9, composerImpl9, 0);
                }
                break;
            case 13:
                WorkflowState workflowState10 = this.f$0;
                Function1 function10 = this.f$1;
                Composer composer10 = (Composer) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl10 = (ComposerImpl) composer10;
                if (!composerImpl10.shouldExecute((iIntValue10 & 3) != 2, iIntValue10 & 1)) {
                    composerImpl10.skipToGroupEnd();
                } else {
                    WorkflowUiKt.KeepUsersCard(workflowState10, function10, composerImpl10, 0);
                }
                break;
            case 14:
                WorkflowState workflowState11 = this.f$0;
                Function1 function11 = this.f$1;
                Composer composer11 = (Composer) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl11 = (ComposerImpl) composer11;
                if (!composerImpl11.shouldExecute((iIntValue11 & 3) != 2, iIntValue11 & 1)) {
                    composerImpl11.skipToGroupEnd();
                } else {
                    WorkflowUiKt$$ExternalSyntheticLambda36 workflowUiKt$$ExternalSyntheticLambda38 = new WorkflowUiKt$$ExternalSyntheticLambda36(b2);
                    workflowUiKt$$ExternalSyntheticLambda38.f$0 = workflowState11;
                    workflowUiKt$$ExternalSyntheticLambda38.f$1 = function11;
                    VarHandle.storeStoreFence();
                    KitKt.m680Section8V94_ZQ("", 0L, null, null, Thread_jvmKt.rememberComposableLambda(751275338, workflowUiKt$$ExternalSyntheticLambda38, composerImpl11), composerImpl11, 24582, 14);
                }
                break;
            case 15:
                WorkflowState workflowState12 = this.f$0;
                Function1 function12 = this.f$1;
                Composer composer12 = (Composer) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl12 = (ComposerImpl) composer12;
                if (!composerImpl12.shouldExecute((iIntValue12 & 3) != 2, iIntValue12 & 1)) {
                    composerImpl12.skipToGroupEnd();
                } else {
                    String strStringResource9 = DpKt.stringResource(R.string.connection_title, composerImpl12);
                    long j9 = ColorKt.DangerContainer;
                    WorkflowUiKt$$ExternalSyntheticLambda36 workflowUiKt$$ExternalSyntheticLambda39 = new WorkflowUiKt$$ExternalSyntheticLambda36((byte) 8);
                    workflowUiKt$$ExternalSyntheticLambda39.f$0 = workflowState12;
                    workflowUiKt$$ExternalSyntheticLambda39.f$1 = function12;
                    VarHandle.storeStoreFence();
                    KitKt.m680Section8V94_ZQ(strStringResource9, j9, null, null, Thread_jvmKt.rememberComposableLambda(-874624502, workflowUiKt$$ExternalSyntheticLambda39, composerImpl12), composerImpl12, 24624, 12);
                }
                break;
            case 16:
                ((Integer) obj2).getClass();
                WorkflowUiKt.KeepUsersCard(this.f$0, this.f$1, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            default:
                ((Integer) obj2).getClass();
                WorkflowUiKt.ChecksCard(this.f$0, this.f$1, (Composer) obj, Updater.updateChangedFlags(1));
                break;
        }
        return unit;
    }
}
