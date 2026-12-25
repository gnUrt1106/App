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
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda344 implements Function2 {
    public /* synthetic */ String f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ ServiceReceipt f$4;
    public /* synthetic */ WorkflowState f$5;
    public /* synthetic */ boolean f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        RomProfile romProfile;
        boolean z2;
        int i;
        String str = this.f$0;
        String str2 = this.f$1;
        String str3 = this.f$2;
        long j = this.f$3;
        ServiceReceipt serviceReceipt = this.f$4;
        WorkflowState workflowState = this.f$5;
        RomProfile romProfile2 = workflowState.profile;
        boolean z3 = this.f$6;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM118padding3ABfNKs = OffsetKt.m118padding3ABfNKs(companion, 16.0f);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), Alignment.Companion.Start, composerImpl, 6);
            int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierM118padding3ABfNKs);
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
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            TextStyle textStyle = ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall;
            long j2 = ColorKt.Muted;
            TextKt.m246TextNvy7gAk(str, null, j2, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl, 384, 0, 131066);
            ComposerImpl composerImpl2 = composerImpl;
            if (str2 == null) {
                composerImpl2.startReplaceGroup(-38853513);
                composerImpl2.end(false);
                z = false;
            } else {
                composerImpl2.startReplaceGroup(-38853512);
                z = false;
                TextKt.m246TextNvy7gAk(str2, null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).headlineSmall.merge(WorkflowUiKt.Tabular), composerImpl2, 384, 0, 131066);
                composerImpl2 = composerImpl2;
                composerImpl2.end(false);
            }
            KitKt.m676Notice3IgeMak(str3, j, null, composerImpl2, 0, 4);
            if (serviceReceipt != null && serviceReceipt.discountReason.equals("prior_activation_free") && serviceReceipt.amount == 0) {
                composerImpl2.startReplaceGroup(-38595034);
                romProfile = romProfile2;
                z2 = true;
                KitKt.m676Notice3IgeMak(DpKt.stringResource(KitKt.priorActivationFreeBadgeRes(romProfile.flow, true), composerImpl2), ColorKt.Success, TestTagKt.testTag(companion, "prior_activation_free_badge"), composerImpl2, 432, 0);
            } else {
                romProfile = romProfile2;
                z2 = true;
                composerImpl2.startReplaceGroup(-451919212);
            }
            composerImpl2.end(z);
            if (z3) {
                i = R.string.ue_act_checking_free_history;
            } else {
                i = (workflowState.getActivationForegroundBusy() || workflowState.catalogLoading) ? R.string.usdt_preparing : R.string.request_activation_none;
            }
            TextKt.m246TextNvy7gAk(DpKt.stringResource(i, composerImpl2), null, j2, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl2, 384, 0, 131066);
            if (romProfile.getSuperSync() && serviceReceipt == null && !z3) {
                composerImpl2.startReplaceGroup(-37716680);
                TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_act_super_sync_free_hint, composerImpl2), null, j2, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl2, 384, 0, 131066);
            } else {
                composerImpl2.startReplaceGroup(-451919212);
            }
            composerImpl2.end(z);
            composerImpl2.end(z2);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
