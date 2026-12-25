package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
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
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda17 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ UeWorkflowUiKt$$ExternalSyntheticLambda17(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                boolean z = this.f$0;
                boolean z2 = this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(Modifier.Companion.$$INSTANCE, 12.0f, 11.0f);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), Alignment.Companion.Start, composerImpl, 6);
                    int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierM119paddingVpY3zN4);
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
                    String strStringResource = DpKt.stringResource(z ? R.string.ue_vivo_xfold3p_two_phase_card_title : R.string.ue_vivo_x200_two_phase_card_title, composerImpl);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                    TextStyle textStyle = ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).titleSmall;
                    FontWeight fontWeight = FontWeight.Bold;
                    long j = ColorKt.Brand;
                    TextKt.m246TextNvy7gAk(strStringResource, null, j, 0L, fontWeight, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl, 1573248, 0, 131002);
                    UeWorkflowUiKt.UeVivoPhaseRow("1", DpKt.stringResource(z ? R.string.ue_vivo_xfold3p_phase1_title : R.string.ue_vivo_x200_phase1_title, composerImpl), DpKt.stringResource(z ? R.string.ue_vivo_xfold3p_phase1_body : R.string.ue_vivo_x200_phase1_body, composerImpl), composerImpl, 6);
                    UeWorkflowUiKt.UeVivoPhaseRow("2", DpKt.stringResource(z ? R.string.ue_vivo_xfold3p_phase2_title : R.string.ue_vivo_x200_phase2_title, composerImpl), DpKt.stringResource(z ? R.string.ue_vivo_xfold3p_phase2_body : R.string.ue_vivo_x200_phase2_body, composerImpl), composerImpl, 6);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(z ? R.string.ue_vivo_xfold3p_two_phase_arb_note : R.string.ue_vivo_x200_two_phase_arb_note, composerImpl), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl, 384, 0, 131066);
                    if (z2) {
                        composerImpl.startReplaceGroup(1133532282);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_vivo_x200_two_phase_support_hint, composerImpl), null, j, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl, 1573248, 0, 131002);
                    } else {
                        composerImpl.startReplaceGroup(861113148);
                    }
                    composerImpl.end(false);
                    composerImpl.end(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.RadioDot(this.f$0, this.f$1, (Composer) obj, Updater.updateChangedFlags(1));
                break;
        }
        return unit;
    }
}
