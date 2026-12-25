package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda72 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ boolean f$0;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda72(byte b, boolean z) {
        this.$r8$classId = b;
        this.f$0 = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                boolean z = this.f$0;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(z ? R.string.ue_vivo_xfold3p_two_phase_dialog_title : R.string.ue_vivo_x200_two_phase_dialog_title, composerImpl), null, 0L, 0L, FontWeight.Bold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).titleMedium, composerImpl, 1572864, 0, 131006);
                }
                break;
            case 1:
                boolean z2 = this.f$0;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(z2 ? R.string.remote_lab_step_2_of_2 : R.string.remote_lab_step_1_of_2, composerImpl2), OffsetKt.m119paddingVpY3zN4(companion, 10.0f, 4.0f), ColorKt.Brand, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((Typography) composerImpl2.consume(TypographyKt.LocalTypography)).labelSmall, composerImpl2, 432, 27648, 106488);
                }
                break;
            case 2:
                boolean z3 = this.f$0;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (!composerImpl3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    Modifier modifierM118padding3ABfNKs = OffsetKt.m118padding3ABfNKs(companion, 12.0f);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(3.0f), Alignment.Companion.Start, composerImpl3, 6);
                    int iHashCode = Long.hashCode(composerImpl3.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl3.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl3, modifierM118padding3ABfNKs);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl3.useNode();
                    }
                    Updater.m259setimpl(composerImpl3, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl3, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl3, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl3, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                    String strStringResource = DpKt.stringResource(z3 ? R.string.ue_vivo_cn_camera_maintenance_badge : R.string.ue_flow_maintenance_badge, composerImpl3);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                    TextKt.m246TextNvy7gAk(strStringResource, null, ColorKt.Warning, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).titleSmall, composerImpl3, 384, 0, 131066);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(z3 ? R.string.ue_vivo_cn_camera_maintenance_body : R.string.ue_flow_maintenance_body, composerImpl3), null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).bodyMedium, composerImpl3, 384, 0, 131066);
                    composerImpl3.end(true);
                }
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                boolean z4 = this.f$0;
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl4 = (ComposerImpl) composer4;
                if (!composerImpl4.shouldExecute((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(z4 ? R.string.ue_vivo_rf_chat_verify_input_placeholder : R.string.ue_vivo_rf_chat_input_placeholder, composerImpl4), null, 0L, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((Typography) composerImpl4.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl4, 0, 24960, 110590);
                }
                break;
            case 4:
                boolean z5 = this.f$0;
                Composer composer5 = (Composer) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl5 = (ComposerImpl) composer5;
                if (!composerImpl5.shouldExecute((iIntValue5 & 3) != 2, iIntValue5 & 1)) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(z5 ? R.string.ue_vivo_sm31_md1_ready_badge : R.string.ue_vivo_sm31_md1_pending_banner, composerImpl5), OffsetKt.m119paddingVpY3zN4(companion, 10.0f, 7.0f), z5 ? ColorKt.Success : ColorKt.Warning, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl5.consume(TypographyKt.LocalTypography)).labelSmall, composerImpl5, 1572912, 0, 131000);
                }
                break;
            case 5:
                boolean z6 = this.f$0;
                Composer composer6 = (Composer) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl6 = (ComposerImpl) composer6;
                if (!composerImpl6.shouldExecute((iIntValue6 & 3) != 2, iIntValue6 & 1)) {
                    composerImpl6.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk("VI", OffsetKt.m119paddingVpY3zN4(companion, 7.0f, 3.0f), !z6 ? ColorKt.Ink : ColorKt.Muted, 0L, !z6 ? FontWeight.Bold : FontWeight.Medium, null, 0L, null, 0L, 0, false, 1, 0, ((Typography) composerImpl6.consume(TypographyKt.LocalTypography)).labelSmall, composerImpl6, 54, 27648, 106424);
                }
                break;
            case 6:
                boolean z7 = this.f$0;
                Composer composer7 = (Composer) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl7 = (ComposerImpl) composer7;
                if (!composerImpl7.shouldExecute((iIntValue7 & 3) != 2, iIntValue7 & 1)) {
                    composerImpl7.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk("EN", OffsetKt.m119paddingVpY3zN4(companion, 7.0f, 3.0f), z7 ? ColorKt.Ink : ColorKt.Muted, 0L, z7 ? FontWeight.Bold : FontWeight.Medium, null, 0L, null, 0L, 0, false, 1, 0, ((Typography) composerImpl7.consume(TypographyKt.LocalTypography)).labelSmall, composerImpl7, 54, 27648, 106424);
                }
                break;
            case 7:
                boolean z8 = this.f$0;
                Composer composer8 = (Composer) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl8 = (ComposerImpl) composer8;
                if (!composerImpl8.shouldExecute((iIntValue8 & 3) != 2, iIntValue8 & 1)) {
                    composerImpl8.skipToGroupEnd();
                } else {
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion, 12.0f, 10.0f);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), Alignment.Companion.CenterVertically, composerImpl8, 54);
                    int iHashCode2 = Long.hashCode(composerImpl8.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl8.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl8, modifierM119paddingVpY3zN4);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
                    composerImpl8.startReusableNode();
                    if (composerImpl8.inserting) {
                        composerImpl8.createNode(layoutNode$Companion$Constructor$2);
                    } else {
                        composerImpl8.useNode();
                    }
                    Updater.m259setimpl(composerImpl8, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl8, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl8, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl8, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl8, modifierMaterializeModifier2, ComposeUiNode.Companion.SetModifier);
                    ImageKt.Image(RectKt.painterResource(R.drawable.cmt_logo, composerImpl8), null, SizeKt.m132size3ABfNKs(companion, 22.0f), null, null, 0.0f, composerImpl8, 440, 120);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.support_reply_app, composerImpl8), null, ColorKt.Ink, 0L, z8 ? FontWeight.SemiBold : FontWeight.Normal, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl8.consume(TypographyKt.LocalTypography)).bodyMedium, composerImpl8, 384, 0, 131002);
                    composerImpl8.end(true);
                }
                break;
            default:
                boolean z9 = this.f$0;
                Composer composer9 = (Composer) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl9 = (ComposerImpl) composer9;
                if (!composerImpl9.shouldExecute((iIntValue9 & 3) != 2, iIntValue9 & 1)) {
                    composerImpl9.skipToGroupEnd();
                } else {
                    Modifier modifierScroll$default = ImageKt.scroll$default(companion, ImageKt.rememberScrollState(composerImpl9), true);
                    ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), Alignment.Companion.Start, composerImpl9, 6);
                    int iHashCode3 = Long.hashCode(composerImpl9.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl9.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl9, modifierScroll$default);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$3 = ComposeUiNode.Companion.Constructor;
                    composerImpl9.startReusableNode();
                    if (composerImpl9.inserting) {
                        composerImpl9.createNode(layoutNode$Companion$Constructor$3);
                    } else {
                        composerImpl9.useNode();
                    }
                    Updater.m259setimpl(composerImpl9, columnMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl9, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl9, Integer.valueOf(iHashCode3), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl9, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl9, modifierMaterializeModifier3, ComposeUiNode.Companion.SetModifier);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(z9 ? R.string.ue_vivo_xfold3p_two_phase_dialog_lead : R.string.ue_vivo_x200_two_phase_dialog_lead, composerImpl9), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl9.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl9, 384, 0, 131066);
                    UeWorkflowUiKt.UeVivoTwoPhaseOverviewCard(TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "vivo_two_phase_intro_card"), true, z9, composerImpl9, 54, 0);
                    composerImpl9.end(true);
                }
                break;
        }
        return unit;
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda72(byte b) {
        this.$r8$classId = b;
    }
}
