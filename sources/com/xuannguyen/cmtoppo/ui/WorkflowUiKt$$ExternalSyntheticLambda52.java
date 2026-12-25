package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.EngineResume;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.WorkerObservation;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda52 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ WorkflowState f$0;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda52(WorkflowState workflowState, byte b) {
        this.$r8$classId = b;
        this.f$0 = workflowState;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        int i;
        byte b = this.$r8$classId;
        byte b2 = 6;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = this.f$0;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    Modifier modifierScroll$default = ImageKt.scroll$default(companion, ImageKt.rememberScrollState(composerImpl), true);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), Alignment.Companion.Start, composerImpl, 6);
                    int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierScroll$default);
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
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.temp_root_help, composerImpl), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl, 0, 0, 262142);
                    if (StringsKt.isBlank(workflowState.temporaryRootStatus)) {
                        z = false;
                        composerImpl.startReplaceGroup(115953185);
                    } else {
                        composerImpl.startReplaceGroup(-270391136);
                        TextKt.m246TextNvy7gAk(workflowState.temporaryRootStatus, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl, 0, 0, 262142);
                        z = false;
                    }
                    composerImpl.end(z);
                    if (workflowState.connectionReady) {
                        z2 = false;
                        composerImpl.startReplaceGroup(115953185);
                    } else {
                        composerImpl.startReplaceGroup(-270388879);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.temp_root_connect, composerImpl), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl, 0, 0, 262142);
                        z2 = false;
                    }
                    composerImpl.end(z2);
                    composerImpl.end(true);
                }
                break;
            case 1:
                WorkflowState workflowState2 = this.f$0;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(workflowState2.vivoGnssQuickFixError, OffsetKt.m118padding3ABfNKs(companion, 10.0f), ColorKt.Danger, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl2, 432, 0, 131064);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UePrepareInstallCard(this.f$0, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                WorkflowState workflowState3 = this.f$0;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (!composerImpl3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion, 16.0f, 14.0f);
                    ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(4.0f), Alignment.Companion.Start, composerImpl3, 6);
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
                    Updater.m259setimpl(composerImpl3, columnMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl3, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl3, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl3, modifierMaterializeModifier2, ComposeUiNode.Companion.SetModifier);
                    String strStringResource = DpKt.stringResource(R.string.ue_inst_resume_card_title, composerImpl3);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                    TextKt.m246TextNvy7gAk(strStringResource, null, ColorKt.Warning, 0L, FontWeight.Bold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).titleSmall, composerImpl3, 1573248, 0, 131002);
                    if (workflowState3.engineResume == EngineResume.CONTINUE) {
                        i = R.string.engine_continue;
                    } else {
                        WorkerObservation workerObservation = workflowState3.workerObservation;
                        if (workerObservation == WorkerObservation.UNKNOWN) {
                            i = R.string.worker_status_unknown;
                        } else if (workerObservation == WorkerObservation.RUNNING_OTHER_JOB) {
                            i = R.string.worker_status_other;
                        } else {
                            i = workflowState3.getCanResume() ? R.string.ue_inst_resume_body : R.string.resume_missing;
                        }
                    }
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(i, composerImpl3), null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl3, 384, 0, 131066);
                    composerImpl3.end(true);
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeResumeInstallCard(this.f$0, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeDownloadIntroScreen(this.f$0, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            case 6:
                WorkflowState workflowState4 = this.f$0;
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl4 = (ComposerImpl) composer4;
                if (!composerImpl4.shouldExecute((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(workflowState4.vivoGnssQuickFixError, OffsetKt.m118padding3ABfNKs(companion, 12.0f), ColorKt.Danger, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl4.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl4, 432, 0, 131064);
                }
                break;
            case 7:
                WorkflowState workflowState5 = this.f$0;
                Composer composer5 = (Composer) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl5 = (ComposerImpl) composer5;
                if (!composerImpl5.shouldExecute((iIntValue5 & 3) != 2, iIntValue5 & 1)) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                    Modifier modifierM119paddingVpY3zN5 = OffsetKt.m119paddingVpY3zN4(companion2, 14.0f, 11.0f);
                    ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), Alignment.Companion.Start, composerImpl5, 6);
                    int iHashCode3 = Long.hashCode(composerImpl5.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl5.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl5, modifierM119paddingVpY3zN5);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$3 = ComposeUiNode.Companion.Constructor;
                    composerImpl5.startReusableNode();
                    if (composerImpl5.inserting) {
                        composerImpl5.createNode(layoutNode$Companion$Constructor$3);
                    } else {
                        composerImpl5.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl5, columnMeasurePolicy3, composeUiNode$Companion$SetModifier$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl5, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
                    Integer numValueOf = Integer.valueOf(iHashCode3);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl5, numValueOf, composeUiNode$Companion$SetModifier$3);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl5, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl5, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
                    Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion2, 1.0f);
                    BoxScopeInstance boxScopeInstance = OffsetKt.SpaceBetween;
                    BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(boxScopeInstance, vertical, composerImpl5, 54);
                    int iHashCode4 = Long.hashCode(composerImpl5.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl5.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl5, modifierFillMaxWidth);
                    composerImpl5.startReusableNode();
                    if (composerImpl5.inserting) {
                        composerImpl5.createNode(layoutNode$Companion$Constructor$3);
                    } else {
                        composerImpl5.useNode();
                    }
                    Updater.m259setimpl(composerImpl5, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl5, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode4, composerImpl5, composeUiNode$Companion$SetModifier$3, composerImpl5, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl5, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$4);
                    String strStringResource2 = DpKt.stringResource(R.string.label_device, composerImpl5);
                    Modifier modifierM122paddingqDBjuR0$default = OffsetKt.m122paddingqDBjuR0$default(companion2, 0.0f, 0.0f, 12.0f, 0.0f, 11);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = TypographyKt.LocalTypography;
                    TextStyle textStyle = ((Typography) composerImpl5.consume(staticProvidableCompositionLocal2)).bodySmall;
                    long j = ColorKt.Muted;
                    TextKt.m246TextNvy7gAk(strStringResource2, modifierM122paddingqDBjuR0$default, j, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, textStyle, composerImpl5, 432, 27648, 106488);
                    String str = workflowState5.device.name;
                    Modifier modifierWeight$default = RowScope.weight$default();
                    TextStyle textStyle2 = ((Typography) composerImpl5.consume(staticProvidableCompositionLocal2)).bodySmall;
                    FontWeight fontWeight = FontWeight.SemiBold;
                    long j2 = ColorKt.Ink;
                    TextKt.m246TextNvy7gAk(str, modifierWeight$default, j2, 0L, fontWeight, null, 0L, TextAlign.m582boximpl(6), 0L, 0, false, 0, 0, textStyle2, composerImpl5, 1573248, 0, 129976);
                    composerImpl5.end(true);
                    KitKt.Hairline(null, composerImpl5, 0);
                    Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion2, 1.0f);
                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(boxScopeInstance, vertical, composerImpl5, 54);
                    int iHashCode5 = Long.hashCode(composerImpl5.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = composerImpl5.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier5 = AbsoluteAlignment.materializeModifier(composerImpl5, modifierFillMaxWidth2);
                    composerImpl5.startReusableNode();
                    if (composerImpl5.inserting) {
                        composerImpl5.createNode(layoutNode$Companion$Constructor$3);
                    } else {
                        composerImpl5.useNode();
                    }
                    Updater.m259setimpl(composerImpl5, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl5, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode5, composerImpl5, composeUiNode$Companion$SetModifier$3, composerImpl5, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl5, modifierMaterializeModifier5, composeUiNode$Companion$SetModifier$4);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_done_data_label, composerImpl5), OffsetKt.m122paddingqDBjuR0$default(companion2, 0.0f, 0.0f, 12.0f, 0.0f, 11), j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl5.consume(staticProvidableCompositionLocal2)).bodySmall, composerImpl5, 432, 0, 131064);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(workflowState5.wipe ? R.string.ue_done_data_wiped : R.string.ue_done_data_kept, composerImpl5), RowScope.weight$default(), j2, 0L, fontWeight, null, 0L, TextAlign.m582boximpl(6), 0L, 0, false, 0, 0, ((Typography) composerImpl5.consume(staticProvidableCompositionLocal2)).bodySmall, composerImpl5, 1573248, 0, 129976);
                    composerImpl5.end(true);
                    composerImpl5.end(true);
                }
                break;
            case 8:
                WorkflowState workflowState6 = this.f$0;
                Composer composer6 = (Composer) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl6 = (ComposerImpl) composer6;
                if (!composerImpl6.shouldExecute((iIntValue6 & 3) != 2, iIntValue6 & 1)) {
                    composerImpl6.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_vivo_rf_chat_round_badge_fmt, new Object[]{Integer.valueOf(UnsignedKt.coerceIn(workflowState6.vivoRfAiDiagRound, 1, 4))}, composerImpl6), OffsetKt.m119paddingVpY3zN4(companion, 8.0f, 3.0f), ColorKt.Ink, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl6.consume(TypographyKt.LocalTypography)).labelSmall.merge(WorkflowUiKt.Tabular), composerImpl6, 1573296, 0, 131000);
                }
                break;
            case 9:
                WorkflowState workflowState7 = this.f$0;
                Composer composer7 = (Composer) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl7 = (ComposerImpl) composer7;
                if (!composerImpl7.shouldExecute((iIntValue7 & 3) != 2, iIntValue7 & 1)) {
                    composerImpl7.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(workflowState7.wipe ? R.string.ue_done_pill_wipe : R.string.ue_done_pill_keep, composerImpl7), OffsetKt.m119paddingVpY3zN4(companion, 11.0f, 4.0f), workflowState7.wipe ? ColorKt.Warning : ColorKt.Success, 0L, FontWeight.Bold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl7.consume(TypographyKt.LocalTypography)).labelSmall, composerImpl7, 1572912, 0, 131000);
                }
                break;
            case 10:
                WorkflowState workflowState8 = this.f$0;
                Composer composer8 = (Composer) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl8 = (ComposerImpl) composer8;
                if (!composerImpl8.shouldExecute((iIntValue8 & 3) != 2, iIntValue8 & 1)) {
                    composerImpl8.skipToGroupEnd();
                } else {
                    Modifier.Companion companion3 = Modifier.Companion.$$INSTANCE;
                    Modifier modifierM119paddingVpY3zN6 = OffsetKt.m119paddingVpY3zN4(SizeKt.fillMaxWidth(companion3, 1.0f), 14.0f, 11.0f);
                    RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(OffsetKt.SpaceBetween, Alignment.Companion.CenterVertically, composerImpl8, 54);
                    int iHashCode6 = Long.hashCode(composerImpl8.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope6 = composerImpl8.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier6 = AbsoluteAlignment.materializeModifier(composerImpl8, modifierM119paddingVpY3zN6);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$4 = ComposeUiNode.Companion.Constructor;
                    composerImpl8.startReusableNode();
                    if (composerImpl8.inserting) {
                        composerImpl8.createNode(layoutNode$Companion$Constructor$4);
                    } else {
                        composerImpl8.useNode();
                    }
                    Updater.m259setimpl(composerImpl8, rowMeasurePolicy3, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl8, persistentCompositionLocalHashMapCurrentCompositionLocalScope6, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl8, Integer.valueOf(iHashCode6), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl8, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl8, modifierMaterializeModifier6, ComposeUiNode.Companion.SetModifier);
                    String strStringResource3 = DpKt.stringResource(R.string.label_device, composerImpl8);
                    Modifier modifierM122paddingqDBjuR0$default2 = OffsetKt.m122paddingqDBjuR0$default(companion3, 0.0f, 0.0f, 12.0f, 0.0f, 11);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = TypographyKt.LocalTypography;
                    TextKt.m246TextNvy7gAk(strStringResource3, modifierM122paddingqDBjuR0$default2, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((Typography) composerImpl8.consume(staticProvidableCompositionLocal3)).bodySmall, composerImpl8, 432, 27648, 106488);
                    TextKt.m246TextNvy7gAk(workflowState8.device.name, new LayoutWeightElement(1.0f, true), ColorKt.Ink, 0L, FontWeight.SemiBold, null, 0L, TextAlign.m582boximpl(6), 0L, 0, false, 0, 0, ((Typography) composerImpl8.consume(staticProvidableCompositionLocal3)).bodySmall.merge(WorkflowUiKt.Tabular), composerImpl8, 1573248, 0, 129976);
                    composerImpl8.end(true);
                }
                break;
            case 11:
                WorkflowState workflowState9 = this.f$0;
                Composer composer9 = (Composer) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl9 = (ComposerImpl) composer9;
                if (!composerImpl9.shouldExecute((iIntValue9 & 3) != 2, iIntValue9 & 1)) {
                    composerImpl9.skipToGroupEnd();
                } else {
                    Integer num = workflowState9.connectionSetup.pairingPort;
                    String string = num != null ? num.toString() : null;
                    TextKt.m246TextNvy7gAk(string == null ? "" : string, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl9, 0, 0, 262142);
                }
                break;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                WorkflowState workflowState10 = this.f$0;
                Composer composer10 = (Composer) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl10 = (ComposerImpl) composer10;
                if (!composerImpl10.shouldExecute((iIntValue10 & 3) != 2, iIntValue10 & 1)) {
                    composerImpl10.skipToGroupEnd();
                } else {
                    Integer num2 = workflowState10.connectionSetup.connectPort;
                    String string2 = num2 != null ? num2.toString() : null;
                    TextKt.m246TextNvy7gAk(string2 == null ? "" : string2, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl10, 0, 0, 262142);
                }
                break;
            case 13:
                boolean z3 = this.f$0.wipe;
                Composer composer11 = (Composer) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl11 = (ComposerImpl) composer11;
                if (!composerImpl11.shouldExecute((iIntValue11 & 3) != 2, iIntValue11 & 1)) {
                    composerImpl11.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(z3 ? R.string.data_wipe_short : R.string.data_keep, composerImpl11), OffsetKt.m119paddingVpY3zN4(companion, 10.0f, 4.0f), z3 ? ColorKt.Warning : ColorKt.Success, 0L, FontWeight.Bold, null, 0L, null, 0L, 0, false, 1, 0, ((Typography) composerImpl11.consume(TypographyKt.LocalTypography)).labelSmall, composerImpl11, 1572912, 27648, 106424);
                }
                break;
            case 14:
                WorkflowState workflowState11 = this.f$0;
                Composer composer12 = (Composer) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl12 = (ComposerImpl) composer12;
                if (!composerImpl12.shouldExecute((iIntValue12 & 3) != 2, iIntValue12 & 1)) {
                    composerImpl12.skipToGroupEnd();
                } else {
                    long j3 = workflowState11.exportFailed ? ColorKt.WarningContainer : ColorKt.CanvasSurface;
                    WorkflowUiKt$$ExternalSyntheticLambda81 workflowUiKt$$ExternalSyntheticLambda81 = new WorkflowUiKt$$ExternalSyntheticLambda81(b2);
                    workflowUiKt$$ExternalSyntheticLambda81.f$0 = workflowState11;
                    VarHandle.storeStoreFence();
                    KitKt.m680Section8V94_ZQ("", j3, null, null, Thread_jvmKt.rememberComposableLambda(2093504390, workflowUiKt$$ExternalSyntheticLambda81, composerImpl12), composerImpl12, 24582, 12);
                }
                break;
            case 15:
                WorkflowState workflowState12 = this.f$0;
                Composer composer13 = (Composer) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl13 = (ComposerImpl) composer13;
                if (!composerImpl13.shouldExecute((iIntValue13 & 3) != 2, iIntValue13 & 1)) {
                    composerImpl13.skipToGroupEnd();
                } else {
                    WorkflowUiKt$$ExternalSyntheticLambda81 workflowUiKt$$ExternalSyntheticLambda82 = new WorkflowUiKt$$ExternalSyntheticLambda81((byte) 15);
                    workflowUiKt$$ExternalSyntheticLambda82.f$0 = workflowState12;
                    VarHandle.storeStoreFence();
                    KitKt.m680Section8V94_ZQ("", 0L, null, null, Thread_jvmKt.rememberComposableLambda(-385688859, workflowUiKt$$ExternalSyntheticLambda82, composerImpl13), composerImpl13, 24582, 14);
                }
                break;
            case 16:
                WorkflowState workflowState13 = this.f$0;
                Composer composer14 = (Composer) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl14 = (ComposerImpl) composer14;
                if (!composerImpl14.shouldExecute((iIntValue14 & 3) != 2, iIntValue14 & 1)) {
                    composerImpl14.skipToGroupEnd();
                } else {
                    UeWorkflowUiKt.UeResumeInstallCard(workflowState13, composerImpl14, 0);
                }
                break;
            case 17:
                WorkflowState workflowState14 = this.f$0;
                Composer composer15 = (Composer) obj;
                int iIntValue15 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl15 = (ComposerImpl) composer15;
                if (!composerImpl15.shouldExecute((iIntValue15 & 3) != 2, iIntValue15 & 1)) {
                    composerImpl15.skipToGroupEnd();
                } else {
                    String strStringResource4 = DpKt.stringResource(R.string.resume_title, composerImpl15);
                    WorkflowUiKt$$ExternalSyntheticLambda81 workflowUiKt$$ExternalSyntheticLambda83 = new WorkflowUiKt$$ExternalSyntheticLambda81((byte) 14);
                    workflowUiKt$$ExternalSyntheticLambda83.f$0 = workflowState14;
                    VarHandle.storeStoreFence();
                    KitKt.m680Section8V94_ZQ(strStringResource4, 0L, null, null, Thread_jvmKt.rememberComposableLambda(1132628992, workflowUiKt$$ExternalSyntheticLambda83, composerImpl15), composerImpl15, 24576, 14);
                }
                break;
            case 18:
                WorkflowState workflowState15 = this.f$0;
                Composer composer16 = (Composer) obj;
                int iIntValue16 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl16 = (ComposerImpl) composer16;
                if (!composerImpl16.shouldExecute((iIntValue16 & 3) != 2, iIntValue16 & 1)) {
                    composerImpl16.skipToGroupEnd();
                } else {
                    String strStringResource5 = DpKt.stringResource(R.string.keep_recovery_title, composerImpl16);
                    WorkflowUiKt$$ExternalSyntheticLambda81 workflowUiKt$$ExternalSyntheticLambda84 = new WorkflowUiKt$$ExternalSyntheticLambda81((byte) 9);
                    workflowUiKt$$ExternalSyntheticLambda84.f$0 = workflowState15;
                    VarHandle.storeStoreFence();
                    KitKt.m680Section8V94_ZQ(strStringResource5, 0L, null, null, Thread_jvmKt.rememberComposableLambda(-1483682187, workflowUiKt$$ExternalSyntheticLambda84, composerImpl16), composerImpl16, 24576, 14);
                }
                break;
            case 19:
                WorkflowState workflowState16 = this.f$0;
                Composer composer17 = (Composer) obj;
                int iIntValue17 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl17 = (ComposerImpl) composer17;
                if (!composerImpl17.shouldExecute((iIntValue17 & 3) != 2, iIntValue17 & 1)) {
                    composerImpl17.skipToGroupEnd();
                } else {
                    String strStringResource6 = DpKt.stringResource(R.string.keep_art_title, composerImpl17);
                    WorkflowUiKt$$ExternalSyntheticLambda81 workflowUiKt$$ExternalSyntheticLambda85 = new WorkflowUiKt$$ExternalSyntheticLambda81((byte) 8);
                    workflowUiKt$$ExternalSyntheticLambda85.f$0 = workflowState16;
                    VarHandle.storeStoreFence();
                    KitKt.m680Section8V94_ZQ(strStringResource6, 0L, null, null, Thread_jvmKt.rememberComposableLambda(-971604076, workflowUiKt$$ExternalSyntheticLambda85, composerImpl17), composerImpl17, 24576, 14);
                }
                break;
            case 20:
                WorkflowState workflowState17 = this.f$0;
                Composer composer18 = (Composer) obj;
                int iIntValue18 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl18 = (ComposerImpl) composer18;
                if (!composerImpl18.shouldExecute((iIntValue18 & 3) != 2, iIntValue18 & 1)) {
                    composerImpl18.skipToGroupEnd();
                } else {
                    WorkflowUiKt$$ExternalSyntheticLambda81 workflowUiKt$$ExternalSyntheticLambda86 = new WorkflowUiKt$$ExternalSyntheticLambda81((byte) 13);
                    workflowUiKt$$ExternalSyntheticLambda86.f$0 = workflowState17;
                    VarHandle.storeStoreFence();
                    KitKt.m680Section8V94_ZQ("", 0L, null, null, Thread_jvmKt.rememberComposableLambda(564630257, workflowUiKt$$ExternalSyntheticLambda86, composerImpl18), composerImpl18, 24582, 14);
                }
                break;
            case 21:
                WorkflowState workflowState18 = this.f$0;
                Composer composer19 = (Composer) obj;
                int iIntValue19 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl19 = (ComposerImpl) composer19;
                if (!composerImpl19.shouldExecute((iIntValue19 & 3) != 2, iIntValue19 & 1)) {
                    composerImpl19.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(workflowState18.preservationReviewPending ? R.string.keep_system_space_send_report : R.string.report_confirm_title, composerImpl19), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl19, 0, 0, 262142);
                }
                break;
            case 22:
                WorkflowState workflowState19 = this.f$0;
                Composer composer20 = (Composer) obj;
                int iIntValue20 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl20 = (ComposerImpl) composer20;
                if (!composerImpl20.shouldExecute((iIntValue20 & 3) != 2, iIntValue20 & 1)) {
                    composerImpl20.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(workflowState19.wipe ? R.string.reboot_confirm_wipe : R.string.reboot_confirm_title, composerImpl20), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl20, 0, 0, 262142);
                }
                break;
            default:
                WorkflowState workflowState20 = this.f$0;
                Composer composer21 = (Composer) obj;
                int iIntValue21 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl21 = (ComposerImpl) composer21;
                if (!composerImpl21.shouldExecute((iIntValue21 & 3) != 2, iIntValue21 & 1)) {
                    composerImpl21.skipToGroupEnd();
                } else {
                    Modifier modifierScroll$default2 = ImageKt.scroll$default(companion, ImageKt.rememberScrollState(composerImpl21), true);
                    ColumnMeasurePolicy columnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), Alignment.Companion.Start, composerImpl21, 6);
                    int iHashCode7 = Long.hashCode(composerImpl21.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope7 = composerImpl21.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier7 = AbsoluteAlignment.materializeModifier(composerImpl21, modifierScroll$default2);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$5 = ComposeUiNode.Companion.Constructor;
                    composerImpl21.startReusableNode();
                    if (composerImpl21.inserting) {
                        composerImpl21.createNode(layoutNode$Companion$Constructor$5);
                    } else {
                        composerImpl21.useNode();
                    }
                    Updater.m259setimpl(composerImpl21, columnMeasurePolicy4, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl21, persistentCompositionLocalHashMapCurrentCompositionLocalScope7, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl21, Integer.valueOf(iHashCode7), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl21, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl21, modifierMaterializeModifier7, ComposeUiNode.Companion.SetModifier);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.reboot_confirm_body, new Object[]{workflowState20.targetVersion}, composerImpl21), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl21, 0, 0, 262142);
                    if (workflowState20.wipe) {
                        composerImpl21.startReplaceGroup(-1556995830);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.wipe_warning, composerImpl21), null, ColorKt.Danger, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl21, 384, 0, 262138);
                        composerImpl21.end(false);
                    } else {
                        if (workflowState20.profile.copiesDevice) {
                            composerImpl21.startReplaceGroup(-1126982541);
                        } else {
                            composerImpl21.startReplaceGroup(-1556992062);
                            TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.first_boot_keep_help, composerImpl21), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl21, 0, 0, 262142);
                        }
                        composerImpl21.end(false);
                    }
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.boot_unconfirmed, composerImpl21), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl21, 0, 0, 262142);
                    composerImpl21.end(true);
                }
                break;
        }
        return unit;
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda52(byte b) {
        this.$r8$classId = b;
    }
}
