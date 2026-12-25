package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.util.List;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda240 implements Function3 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ FlashStepSlice f$0;
    public /* synthetic */ ElapsedTimerSlice f$1;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda240(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i;
        String strM;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                FlashStepSlice flashStepSlice = this.f$0;
                boolean z = flashStepSlice.busy;
                ElapsedTimerSlice elapsedTimerSlice = this.f$1;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    String strStringResource = DpKt.stringResource(R.string.root_reboot_warning, composerImpl);
                    long j = ColorKt.Warning;
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    KitKt.m676Notice3IgeMak(strStringResource, j, TestTagKt.testTag(companion, "preparation_restart_notice"), composerImpl, 432, 0);
                    boolean z2 = flashStepSlice.rootBusy;
                    String strStringResource2 = DpKt.stringResource(z ? R.string.phone_prepare_instruction : R.string.phone_prepare_before, composerImpl);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                    TextKt.m246TextNvy7gAk(strStringResource2, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodyMedium, composerImpl, 0, 0, 131070);
                    ComposerImpl composerImpl2 = composerImpl;
                    if (z) {
                        composerImpl2.startReplaceGroup(-1759370433);
                        RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(14.0f), Alignment.Companion.CenterVertically, composerImpl2, 54);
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
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                        Updater.m259setimpl(composerImpl2, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                        Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        Updater.m257initimpl(composerImpl2, numValueOf, composeUiNode$Companion$SetModifier$3);
                        OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                        Updater.m258reconcileimpl(composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
                        Updater.m259setimpl(composerImpl2, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
                        KitKt.m683StatusGlyphuFdPcIQ(Status.Running, 0.0f, !z2, composerImpl2, 6, 2);
                        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
                        ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, composerImpl2, 0);
                        int iHashCode2 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl2, layoutWeightElement);
                        composerImpl2.startReusableNode();
                        if (composerImpl2.inserting) {
                            composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                        } else {
                            composerImpl2.useNode();
                        }
                        Updater.m259setimpl(composerImpl2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                        Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
                        ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl2, composeUiNode$Companion$SetModifier$3, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
                        Updater.m259setimpl(composerImpl2, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
                        if (z2) {
                            composerImpl2.startReplaceGroup(1865688519);
                            strM = flashStepSlice.rootStatus;
                            if (StringsKt.isBlank(strM)) {
                                strM = DpKt.stringResource(R.string.status_root_acquire, composerImpl2);
                            }
                            composerImpl2.end(false);
                        } else {
                            strM = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl2, -1602382514, R.string.customer_preparing, composerImpl2, false);
                        }
                        TextKt.m246TextNvy7gAk(strM, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).bodyLarge, composerImpl2, 0, 0, 131070);
                        composerImpl2 = composerImpl2;
                        if (z2) {
                            composerImpl2.startReplaceGroup(-1602378520);
                            WorkflowUiKt.RootElapsedLine(elapsedTimerSlice, true, composerImpl2, 48, 0);
                        } else {
                            composerImpl2.startReplaceGroup(1698076479);
                        }
                        composerImpl2.end(false);
                        composerImpl2.end(true);
                        composerImpl2.end(true);
                        composerImpl2.end(false);
                        i = -1926724150;
                    } else {
                        i = -1926724150;
                        composerImpl2.startReplaceGroup(-1926724150);
                        composerImpl2.end(false);
                    }
                    if (z2) {
                        composerImpl2.startReplaceGroup(-1758834443);
                        ComposerImpl composerImpl3 = composerImpl2;
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.root_wait_help, new Object[]{Long.valueOf(flashStepSlice.rootAttemptTimeoutMinutes)}, composerImpl2), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl3, 384, 0, 131066);
                        composerImpl2 = composerImpl3;
                    } else {
                        composerImpl2.startReplaceGroup(i);
                    }
                    composerImpl2.end(false);
                }
                break;
            default:
                FlashStepSlice flashStepSlice2 = this.f$0;
                ElapsedTimerSlice elapsedTimerSlice2 = this.f$1;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl4 = (ComposerImpl) composer2;
                if (!composerImpl4.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(flashStepSlice2.status, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl4, 0, 0, 262142);
                    WorkflowUiKt.Progress(0.0f, null, true, 0, null, composerImpl4, 390, 26);
                    WorkflowUiKt.FlashElapsedLine(elapsedTimerSlice2, false, composerImpl4, 48);
                    List listListOf = UnsignedKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.string.engine_verifying), Integer.valueOf(R.string.engine_installing), Integer.valueOf(R.string.engine_installed), Integer.valueOf(R.string.engine_activating), Integer.valueOf(R.string.engine_activated)});
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(((Number) listListOf.get(UnsignedKt.coerceIn(flashStepSlice2.flashStep, 0, listListOf.size() - 1))).intValue(), composerImpl4), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl4, 0, 0, 262142);
                }
                break;
        }
        return unit;
    }
}
