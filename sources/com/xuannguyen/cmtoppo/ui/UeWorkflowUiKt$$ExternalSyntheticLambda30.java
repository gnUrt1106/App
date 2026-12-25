package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda1;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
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
import com.xuannguyen.cmtoppo.core.VivoGnssUnifiedEvaluation;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda30 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ VivoGnssUnifiedEvaluation f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ MutableState f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ boolean f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier.Companion companion;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
        int i;
        boolean z;
        Object obj3;
        boolean z2 = this.f$0;
        boolean z3 = this.f$1;
        VivoGnssUnifiedEvaluation vivoGnssUnifiedEvaluation = this.f$2;
        boolean z4 = this.f$3;
        MutableState mutableState = this.f$4;
        boolean z5 = this.f$5;
        boolean z6 = this.f$6;
        boolean z7 = this.f$7;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion2, 14.0f, 12.0f);
            Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_4 = OffsetKt.m123spacedBy0680j_4(8.0f);
            BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$SpacedAlignedM123spacedBy0680j_4, horizontal, composerImpl, 6);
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
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetMeasurePolicy;
            Updater.m259setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$2);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Updater.m257initimpl(composerImpl, numValueOf, composeUiNode$Companion$SetModifier$4);
            OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
            Updater.m258reconcileimpl(composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$5 = ComposeUiNode.Companion.SetModifier;
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$5);
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion2, 1.0f);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), Alignment.Companion.Top, composerImpl, 54);
            int iHashCode2 = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl, modifierFillMaxWidth);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            Updater.m259setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$2);
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$3);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl, composeUiNode$Companion$SetModifier$4, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$5);
            if (z5) {
                composerImpl.startReplaceGroup(-769223831);
                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$3;
                companion = companion2;
                Modifier modifierM38backgroundbw27NRU = ImageKt.m38backgroundbw27NRU(SizeKt.m132size3ABfNKs(OffsetKt.m122paddingqDBjuR0$default(companion2, 0.0f, 1.0f, 0.0f, 0.0f, 13), 18.0f), ColorKt.Success, RoundedCornerShapeKt.CircleShape);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                int iHashCode3 = Long.hashCode(composerImpl.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl, modifierM38backgroundbw27NRU);
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.createNode(layoutNode$Companion$Constructor$1);
                } else {
                    composerImpl.useNode();
                }
                Updater.m259setimpl(composerImpl, measurePolicyMaybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$2);
                Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$1);
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl, composeUiNode$Companion$SetModifier$4, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                Updater.m259setimpl(composerImpl, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$5);
                IconKt.m225Iconww6aTOc(androidx.compose.ui.geometry.SizeKt.getCheck(), null, SizeKt.m132size3ABfNKs(companion, 12.0f), ColorKt.OnBrand, composerImpl, 3504, 0);
                composerImpl.end(true);
                composerImpl.end(false);
            } else {
                companion = companion2;
                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$3;
                composerImpl.startReplaceGroup(-768771975);
                UeWorkflowUiKt.RadioDot(z3, z6, composerImpl, 0);
                composerImpl.end(false);
            }
            Modifier modifierWeight$default = RowScope.weight$default();
            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(3.0f), horizontal, composerImpl, 6);
            int iHashCode4 = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl, modifierWeight$default);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            Updater.m259setimpl(composerImpl, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$2);
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$1);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode4, composerImpl, composeUiNode$Companion$SetModifier$4, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$5);
            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
            BoxScopeInstance boxScopeInstance = OffsetKt.SpaceBetween;
            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
            RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(boxScopeInstance, vertical, composerImpl, 54);
            int iHashCode5 = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier5 = AbsoluteAlignment.materializeModifier(composerImpl, modifierFillMaxWidth2);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            Updater.m259setimpl(composerImpl, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$2);
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, composeUiNode$Companion$SetModifier$1);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode5, composerImpl, composeUiNode$Companion$SetModifier$4, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier5, composeUiNode$Companion$SetModifier$5);
            String strStringResource = DpKt.stringResource(R.string.vivo_gnss_method_deep_title, composerImpl);
            Modifier modifierM122paddingqDBjuR0$default = OffsetKt.m122paddingqDBjuR0$default(RowScope.weight$default(), 0.0f, 0.0f, 8.0f, 0.0f, 11);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            TextStyle textStyle = ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).labelLarge;
            FontWeight fontWeight = FontWeight.SemiBold;
            long j = ColorKt.Ink;
            TextKt.m246TextNvy7gAk(strStringResource, modifierM122paddingqDBjuR0$default, j, 0L, fontWeight, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl, 1573248, 0, 131000);
            boolean z8 = vivoGnssUnifiedEvaluation.deepV3UpgradeAvailable;
            boolean z9 = vivoGnssUnifiedEvaluation.deepActive;
            int i2 = R.string.vivo_gnss_method_deep_tag;
            if (!z8) {
                if (z9) {
                    i2 = R.string.vivo_gnss_method_tag_active;
                } else if (z7) {
                    i2 = R.string.vivo_gnss_method_deep_bundled_tag;
                }
            }
            String strStringResource2 = DpKt.stringResource(i2, composerImpl);
            TextStyle textStyleMerge = ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).labelSmall.merge(WorkflowUiKt.Tabular);
            if (z9 && !z8) {
                j = ColorKt.Success;
            } else if (z3) {
                j = ColorKt.Brand;
            }
            TextKt.m246TextNvy7gAk(strStringResource2, null, j, 0L, fontWeight, null, 0L, null, 0L, 0, false, 1, 0, textStyleMerge, composerImpl, 1572864, 27648, 106426);
            composerImpl.end(true);
            if (z5) {
                i = R.string.vivo_gnss_method_bundled_rf_active;
            } else if (z8) {
                i = R.string.vivo_gnss_method_bundled_rf_v3_hint;
            } else {
                i = z7 ? R.string.vivo_gnss_method_bundled_rf_hint : R.string.vivo_gnss_method_deep_desc;
            }
            TextKt.m246TextNvy7gAk(DpKt.stringResource(i, composerImpl), null, z5 ? ColorKt.Success : ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl, 0, 0, 131066);
            boolean z10 = true;
            composerImpl.end(true);
            composerImpl.end(true);
            if (z2 && z3 && z9) {
                composerImpl.startReplaceGroup(-1688168819);
                KitKt.Hairline(null, composerImpl, 0);
                Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                boolean z11 = !z4;
                boolean zChanged = composerImpl.changed(mutableState);
                Object objRememberedValue = composerImpl.rememberedValue();
                if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                    obj3 = objRememberedValue;
                    TooltipKt$$ExternalSyntheticLambda1 tooltipKt$$ExternalSyntheticLambda1 = new TooltipKt$$ExternalSyntheticLambda1((byte) 18);
                    tooltipKt$$ExternalSyntheticLambda1.f$0 = mutableState;
                    VarHandle.storeStoreFence();
                    composerImpl.updateRememberedValue(tooltipKt$$ExternalSyntheticLambda1);
                    obj3 = tooltipKt$$ExternalSyntheticLambda1;
                }
                obj3 = objRememberedValue;
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m128heightInVpY3zN4$default(ImageKt.m44clickableoSLSa3U$default(modifierFillMaxWidth3, z11, null, null, (Function0) obj3, 14), 48.0f, 0.0f, 2), "vivo_gnss_deep_revert_toggle");
                RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(boxScopeInstance, vertical, composerImpl, 54);
                int iHashCode6 = Long.hashCode(composerImpl.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope6 = composerImpl.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier6 = AbsoluteAlignment.materializeModifier(composerImpl, modifierTestTag);
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.createNode(layoutNode$Companion$Constructor$1);
                } else {
                    composerImpl.useNode();
                }
                Updater.m259setimpl(composerImpl, rowMeasurePolicy3, composeUiNode$Companion$SetModifier$2);
                Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope6, composeUiNode$Companion$SetModifier$1);
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode6, composerImpl, composeUiNode$Companion$SetModifier$4, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                Updater.m259setimpl(composerImpl, modifierMaterializeModifier6, composeUiNode$Companion$SetModifier$5);
                TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.vivo_gnss_method_deep_revert_opt, composerImpl), null, ((Boolean) mutableState.getValue()).booleanValue() ? ColorKt.Brand : ColorKt.Muted, 0L, fontWeight, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).labelMedium, composerImpl, 1572864, 0, 131002);
                z = false;
                UeWorkflowUiKt.RadioDot(((Boolean) mutableState.getValue()).booleanValue(), z11, composerImpl, 0);
                z10 = true;
                composerImpl.end(true);
            } else {
                z = false;
                composerImpl.startReplaceGroup(-1841975567);
            }
            composerImpl.end(z);
            composerImpl.end(z10);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
