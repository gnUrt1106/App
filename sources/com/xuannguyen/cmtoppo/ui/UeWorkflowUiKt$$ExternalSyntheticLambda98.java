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
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda98 implements Function2 {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ WorkflowState f$5;
    public /* synthetic */ Function0 f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        int i = this.f$0;
        int i2 = this.f$1;
        boolean z = this.f$2;
        boolean z2 = this.f$3;
        int i3 = this.f$4;
        WorkflowState workflowState = this.f$5;
        Function0 function0 = this.f$6;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion, 15.0f, 13.0f);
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
            String strStringResource = DpKt.stringResource(i, composerImpl);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            TextStyle textStyle = ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).titleSmall;
            FontWeight fontWeight = FontWeight.Bold;
            long j = ColorKt.Brand;
            TextKt.m246TextNvy7gAk(strStringResource, null, j, 0L, fontWeight, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl, 1573248, 0, 131002);
            TextKt.m246TextNvy7gAk(DpKt.stringResource(i2, composerImpl), null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl, 384, 0, 131066);
            if (z && z2) {
                composerImpl.startReplaceGroup(21868167);
                TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_vivo_rf_mimo_recommend_ready_hint, composerImpl), null, j, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).labelMedium, composerImpl, 1573248, 0, 131002);
                composerImpl.end(false);
            } else {
                composerImpl.startReplaceGroup(22168371);
                String strStringResource2 = DpKt.stringResource(i3, composerImpl);
                boolean z3 = (workflowState.getRunning() || workflowState.vivoRfHistoryEligibility == VivoRfHistoryEligibility.Checking) ? false : true;
                Modifier modifierTestTag = TestTagKt.testTag(companion, "ue_vivo_rf_mimo_recommend_cta");
                long j2 = ColorKt.CanvasSurface;
                boolean zChanged = composerImpl.changed(function0);
                Object objRememberedValue = composerImpl.rememberedValue();
                if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                    obj3 = objRememberedValue;
                    WorkflowUiKt$$ExternalSyntheticLambda26 workflowUiKt$$ExternalSyntheticLambda26 = new WorkflowUiKt$$ExternalSyntheticLambda26((byte) 12);
                    workflowUiKt$$ExternalSyntheticLambda26.f$0 = function0;
                    VarHandle.storeStoreFence();
                    composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda26);
                    obj3 = workflowUiKt$$ExternalSyntheticLambda26;
                }
                obj3 = objRememberedValue;
                KitKt.m679SecondaryButtonfWhpE4E(strStringResource2, modifierTestTag, z3, j2, null, (Function0) obj3, composerImpl, 3120, 16);
                composerImpl.end(false);
            }
            composerImpl.end(true);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
