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
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda265 implements Function3 {
    public /* synthetic */ FlashStepSlice f$0;
    public /* synthetic */ ElapsedTimerSlice f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ List f$3;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v31, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        char c;
        int i;
        ComposerImpl composerImpl;
        ?? r6;
        boolean z;
        boolean z2;
        ComposerImpl composerImpl2;
        boolean z3;
        ComposerImpl composerImpl3;
        ComposerImpl composerImpl4;
        ComposerImpl composerImpl5;
        ComposerImpl composerImpl6;
        String strRemainingText;
        FlashStepSlice flashStepSlice = this.f$0;
        ElapsedTimerSlice elapsedTimerSlice = this.f$1;
        int i2 = this.f$2;
        List list = this.f$3;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        TextStyle textStyle = WorkflowUiKt.Tabular;
        ((ColumnScopeInstance) obj).getClass();
        ComposerImpl composerImpl7 = (ComposerImpl) composer;
        if (composerImpl7.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            boolean z4 = flashStepSlice.writesEnabled;
            boolean z5 = flashStepSlice.rootBusy;
            boolean z6 = flashStepSlice.running;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            if (z4 && z6 && !flashStepSlice.profileSimUpgrade) {
                composerImpl7.startReplaceGroup(-1891839946);
                String strStringResource = DpKt.stringResource(R.string.flash_total_eta, composerImpl7);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                TextKt.m246TextNvy7gAk(strStringResource, null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl7.consume(staticProvidableCompositionLocal)).bodyMedium, composerImpl7, 384, 0, 131066);
                Long l = flashStepSlice.totalRemaining;
                if (l == null || z5) {
                    l = null;
                }
                if (l == null) {
                    composerImpl7.startReplaceGroup(-1891669261);
                    composerImpl7.end(false);
                    strRemainingText = null;
                } else {
                    composerImpl7.startReplaceGroup(-1891669260);
                    strRemainingText = WorkflowUiKt.remainingText(l.longValue(), composerImpl7);
                    composerImpl7.end(false);
                }
                if (strRemainingText == null) {
                    strRemainingText = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl7, -1030851972, R.string.eta_estimating, composerImpl7, false);
                } else {
                    composerImpl7.startReplaceGroup(-1030854514);
                    composerImpl7.end(false);
                }
                TextKt.m246TextNvy7gAk(strRemainingText, TestTagKt.testTag(companion, "total_eta"), ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl7.consume(staticProvidableCompositionLocal)).headlineSmall.merge(textStyle), composerImpl7, 432, 0, 131064);
                float f = flashStepSlice.progress;
                if (f > 0.99f) {
                    f = 0.99f;
                }
                WorkflowUiKt.Progress(f, DpKt.stringResource(R.string.flash_total_progress, composerImpl7), false, 0, "overall_progress", composerImpl7, 24960, 8);
                ComposerImpl composerImpl8 = composerImpl7;
                c = '0';
                WorkflowUiKt.FlashElapsedLine(elapsedTimerSlice, true, composerImpl8, 48);
                KitKt.Hairline(null, composerImpl8, 0);
                composerImpl8.end(false);
                i = -2092810931;
                composerImpl = composerImpl8;
            } else {
                c = '0';
                i = -2092810931;
                composerImpl7.startReplaceGroup(-2092810931);
                composerImpl7.end(false);
                composerImpl = composerImpl7;
            }
            if (flashStepSlice.dryRunPassed) {
                composerImpl.startReplaceGroup(-1030837203);
                ComposerImpl composerImpl9 = composerImpl;
                KitKt.m676Notice3IgeMak(DpKt.stringResource(R.string.dry_run_passed, composerImpl), ColorKt.Success, null, composerImpl9, 48, 4);
                composerImpl6 = composerImpl9;
                composerImpl6.end(false);
                r6 = 0;
            } else {
                if (z5) {
                    composerImpl.startReplaceGroup(-1891079764);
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
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl, numValueOf, composeUiNode$Companion$SetModifier$3);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
                    KitKt.m683StatusGlyphuFdPcIQ(Status.Running, 0.0f, false, composerImpl, 390, 2);
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, composerImpl, 0);
                    int iHashCode2 = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl, layoutWeightElement);
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    Updater.m259setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
                    String strStringResource2 = DpKt.stringResource(R.string.status_root_acquire, composerImpl);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = TypographyKt.LocalTypography;
                    ComposerImpl composerImpl10 = composerImpl;
                    TextKt.m246TextNvy7gAk(strStringResource2, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal2)).bodyLarge, composerImpl10, 0, 0, 131070);
                    WorkflowUiKt.RootElapsedLine(elapsedTimerSlice, true, composerImpl10, 48, 0);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.root_wait_help, new Object[]{Long.valueOf(flashStepSlice.rootAttemptTimeoutMinutes)}, composerImpl10), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl10.consume(staticProvidableCompositionLocal2)).bodySmall, composerImpl10, 384, 0, 131066);
                    ComposerImpl composerImpl11 = composerImpl10;
                    composerImpl11.end(true);
                    composerImpl11.end(true);
                    z = false;
                    composerImpl11.end(false);
                    composerImpl4 = composerImpl11;
                } else if (z4 && z6) {
                    composerImpl.startReplaceGroup(-1890448263);
                    String strStringResource3 = DpKt.stringResource(R.string.flash_step, new Object[]{Integer.valueOf(i2 + 1), Integer.valueOf(list.size()), DpKt.stringResource(((Number) list.get(i2)).intValue(), composerImpl)}, composerImpl);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = TypographyKt.LocalTypography;
                    TextStyle textStyle2 = ((Typography) composerImpl.consume(staticProvidableCompositionLocal3)).titleMedium;
                    ComposerImpl composerImpl12 = composerImpl;
                    long j = ColorKt.Ink;
                    WorkflowUiKt.m689FadingTextcf5BqRc(strStringResource3, textStyle2, j, null, composerImpl12, 384, 8);
                    ComposerImpl composerImpl13 = composerImpl12;
                    if (StringsKt.isBlank(flashStepSlice.status)) {
                        z2 = false;
                        composerImpl13.startReplaceGroup(-2092810931);
                        composerImpl2 = composerImpl13;
                    } else {
                        composerImpl13.startReplaceGroup(-1890116594);
                        TextKt.m246TextNvy7gAk(flashStepSlice.status, TestTagKt.testTag(companion, "flash_activity"), j, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((Typography) composerImpl13.consume(staticProvidableCompositionLocal3)).bodyMedium, composerImpl13, 432, 24960, 110584);
                        composerImpl2 = composerImpl13;
                        z2 = false;
                    }
                    composerImpl2.end(z2);
                    if (StringsKt.isBlank(flashStepSlice.progressDetail)) {
                        z3 = false;
                        composerImpl2.startReplaceGroup(-2092810931);
                        composerImpl3 = composerImpl2;
                    } else {
                        composerImpl2.startReplaceGroup(-1889872097);
                        ComposerImpl composerImpl14 = composerImpl2;
                        TextKt.m246TextNvy7gAk(flashStepSlice.progressDetail, TestTagKt.testTag(companion, "flash_activity_detail"), ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal3)).bodySmall.merge(textStyle), composerImpl14, 432, 0, 131064);
                        composerImpl3 = composerImpl14;
                        z3 = false;
                    }
                    composerImpl3.end(z3);
                    composerImpl3.end(z3);
                    z = z3;
                    composerImpl4 = composerImpl3;
                } else if (z6) {
                    composerImpl.startReplaceGroup(-1030788112);
                    KitKt.m683StatusGlyphuFdPcIQ(Status.Running, 0.0f, false, composerImpl, 6, 6);
                    z = false;
                    composerImpl.end(false);
                    composerImpl4 = composerImpl;
                } else {
                    r6 = 0;
                    i = -2092810931;
                    composerImpl.startReplaceGroup(-2092810931);
                    composerImpl.end(false);
                }
                i = -2092810931;
                r6 = z;
                composerImpl5 = composerImpl4;
            }
            if (z4) {
                composerImpl5 = composerImpl;
                composerImpl5 = composerImpl6;
                composerImpl5.startReplaceGroup(-1889588726);
                WorkflowUiKt.FlashPhaseList(flashStepSlice, list, i2, composerImpl5, r6);
            } else {
                composerImpl5 = composerImpl;
                composerImpl5 = composerImpl6;
                composerImpl5.startReplaceGroup(i);
            }
            composerImpl5.end(r6);
        } else {
            composerImpl7.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
