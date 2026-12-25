package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt$$ExternalSyntheticLambda1;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.NeverEqualPolicy;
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
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda325 implements Function3 {
    public /* synthetic */ int f$0;
    public /* synthetic */ FlashStepSlice f$1;
    public /* synthetic */ List f$2;

    /* JADX WARN: Code duplicated, block: B:122:0x0491  */
    /* JADX WARN: Code duplicated, block: B:69:0x023a  */
    /* JADX WARN: Code duplicated, block: B:70:0x023d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0243  */
    /* JADX WARN: Code duplicated, block: B:74:0x0254  */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i;
        Status status;
        FlashStepSlice flashStepSlice;
        String strStringResource;
        long j;
        float f;
        Modifier modifierM119paddingVpY3zN4;
        boolean z;
        boolean z2;
        ComposerImpl composerImpl;
        ComposerImpl composerImpl2;
        boolean z3;
        ComposerImpl composerImpl3;
        String strStringResource2;
        ComposerImpl composerImpl4;
        int i2 = this.f$0;
        FlashStepSlice flashStepSlice2 = this.f$1;
        List list = this.f$2;
        int iIntValue = ((Integer) obj).intValue();
        Composer composer = (Composer) obj2;
        int iIntValue2 = ((Integer) obj3).intValue();
        if ((iIntValue2 & 6) == 0) {
            iIntValue2 |= ((ComposerImpl) composer).changed(iIntValue) ? 4 : 2;
        }
        ComposerImpl composerImpl5 = (ComposerImpl) composer;
        if (composerImpl5.shouldExecute((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
            if (iIntValue < i2) {
                i = R.string.phase_done;
            } else if (iIntValue == i2 && flashStepSlice2.running) {
                i = R.string.phase_running;
            } else {
                i = iIntValue == i2 ? R.string.phase_paused : R.string.phase_waiting;
            }
            String strStringResource3 = DpKt.stringResource(i, composerImpl5);
            if (iIntValue < i2) {
                status = Status.Ok;
            } else {
                status = (iIntValue == i2 && flashStepSlice2.running) ? Status.Running : Status.Pending;
            }
            Status status2 = status;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "phase_" + iIntValue);
            boolean zChanged = composerImpl5.changed(strStringResource3);
            Object objRememberedValue = composerImpl5.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            Object obj4 = objRememberedValue;
            if (zChanged || objRememberedValue == neverEqualPolicy) {
                IconKt$$ExternalSyntheticLambda1 iconKt$$ExternalSyntheticLambda1 = new IconKt$$ExternalSyntheticLambda1((byte) 17);
                iconKt$$ExternalSyntheticLambda1.f$0 = strStringResource3;
                VarHandle.storeStoreFence();
                composerImpl5.updateRememberedValue(iconKt$$ExternalSyntheticLambda1);
                obj4 = iconKt$$ExternalSyntheticLambda1;
            }
            Modifier modifierSemantics = SemanticsModifierKt.semantics(modifierTestTag, true, (Function1) obj4);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), Alignment.Companion.Start, composerImpl5, 6);
            int iHashCode = Long.hashCode(composerImpl5.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl5.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl5, modifierSemantics);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl5.startReusableNode();
            if (composerImpl5.inserting) {
                composerImpl5.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl5.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
            Updater.m259setimpl(composerImpl5, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Updater.m259setimpl(composerImpl5, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Updater.m257initimpl(composerImpl5, numValueOf, composeUiNode$Companion$SetModifier$3);
            OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
            Updater.m258reconcileimpl(composerImpl5, ownerSnapshotObserver$onCommitAffectingLayout$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
            Updater.m259setimpl(composerImpl5, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(14.0f), Alignment.Companion.CenterVertically, composerImpl5, 54);
            int iHashCode2 = Long.hashCode(composerImpl5.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl5.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl5, companion);
            composerImpl5.startReusableNode();
            if (composerImpl5.inserting) {
                composerImpl5.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl5.useNode();
            }
            Updater.m259setimpl(composerImpl5, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl5, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl5, composeUiNode$Companion$SetModifier$3, composerImpl5, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl5, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
            Object objRememberedValue2 = composerImpl5.rememberedValue();
            if (objRememberedValue2 == neverEqualPolicy) {
                objRememberedValue2 = new WorkflowUiKt$$ExternalSyntheticLambda83((byte) 18);
                composerImpl5.updateRememberedValue(objRememberedValue2);
            }
            AnimatedContentKt.AnimatedContent(status2, null, (Function1) objRememberedValue2, null, "phase", null, KitKt.lambda$505396153, composerImpl5, 1597824, 42);
            String strStringResource4 = DpKt.stringResource(((Number) list.get(iIntValue)).intValue(), composerImpl5);
            Modifier modifierWeight$default = RowScope.weight$default();
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            TextKt.m246TextNvy7gAk(strStringResource4, modifierWeight$default, status2 == Status.Pending ? ColorKt.Muted : ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl5.consume(staticProvidableCompositionLocal)).bodyLarge, composerImpl5, 0, 0, 131064);
            if (iIntValue < i2) {
                composerImpl5.startReplaceGroup(-629685540);
                strStringResource = DpKt.stringResource(R.string.progress_percent, new Object[]{100}, composerImpl5);
                composerImpl5.end(false);
            } else {
                if (iIntValue > i2) {
                    composerImpl5.startReplaceGroup(-629682758);
                    strStringResource = DpKt.stringResource(R.string.progress_percent, new Object[]{0}, composerImpl5);
                    composerImpl5.end(false);
                } else {
                    flashStepSlice = flashStepSlice2;
                    boolean z4 = flashStepSlice.running;
                    Float f2 = flashStepSlice.phaseProgress;
                    if (!z4 || f2 == null) {
                        composerImpl5.startReplaceGroup(-629675117);
                        composerImpl5.end(false);
                        strStringResource = strStringResource3;
                    } else {
                        composerImpl5.startReplaceGroup(-629679088);
                        float fFloatValue = f2.floatValue();
                        if (fFloatValue > 0.99f) {
                            fFloatValue = 0.99f;
                        }
                        strStringResource = DpKt.stringResource(R.string.progress_percent, new Object[]{Integer.valueOf((int) (fFloatValue * 100.0f))}, composerImpl5);
                        composerImpl5.end(false);
                    }
                }
                TextStyle textStyle = ((Typography) composerImpl5.consume(staticProvidableCompositionLocal)).bodySmall;
                TextStyle textStyle2 = WorkflowUiKt.Tabular;
                TextStyle textStyleMerge = textStyle.merge(textStyle2);
                if (iIntValue == i2) {
                    j = ColorKt.Brand;
                } else {
                    j = ColorKt.Muted;
                }
                if (iIntValue == i2) {
                    f = 10.0f;
                    modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(ImageKt.m38backgroundbw27NRU(companion, ColorKt.BrandContainer, ShapeKt.TagShape), 10.0f, 4.0f);
                } else {
                    f = 10.0f;
                    modifierM119paddingVpY3zN4 = companion;
                }
                FlashStepSlice flashStepSlice3 = flashStepSlice;
                float f3 = f;
                TextKt.m246TextNvy7gAk(strStringResource, modifierM119paddingVpY3zN4, j, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, textStyleMerge, composerImpl5, 0, 27648, 106488);
                composerImpl5.end(true);
                if (iIntValue >= i2 || !flashStepSlice3.running || flashStepSlice3.rootBusy || flashStepSlice3.profileSimUpgrade) {
                    ComposerImpl composerImpl6 = composerImpl5;
                    z = true;
                    z2 = false;
                    composerImpl6.startReplaceGroup(-524868744);
                    composerImpl = composerImpl6;
                } else {
                    composerImpl5.startReplaceGroup(-319361808);
                    Long l = (Long) CollectionsKt.getOrNull(iIntValue, flashStepSlice3.phaseRemaining);
                    Modifier modifierM122paddingqDBjuR0$default = OffsetKt.m122paddingqDBjuR0$default(SizeKt.fillMaxWidth(companion, 1.0f), 36.0f, 0.0f, 0.0f, 0.0f, 14);
                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(f3), Alignment.Companion.Top, composerImpl5, 6);
                    int iHashCode3 = Long.hashCode(composerImpl5.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl5.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl5, modifierM122paddingqDBjuR0$default);
                    composerImpl5.startReusableNode();
                    if (composerImpl5.inserting) {
                        composerImpl5.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl5.useNode();
                    }
                    Updater.m259setimpl(composerImpl5, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl5, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl5, composeUiNode$Companion$SetModifier$3, composerImpl5, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl5, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
                    if (iIntValue == i2 && iIntValue == 2) {
                        composerImpl5.startReplaceGroup(-429124206);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.flash_images_done, new Object[]{Integer.valueOf(flashStepSlice3.imagesDone), Integer.valueOf(flashStepSlice3.imageCount)}, composerImpl5), RowScope.weight$default(), ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl5.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl5, 384, 0, 131064);
                        composerImpl4 = composerImpl5;
                        z3 = false;
                        composerImpl4.end(false);
                    } else {
                        composerImpl2 = composerImpl5;
                        if (iIntValue > i2) {
                            composerImpl2.startReplaceGroup(-428880298);
                            TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.phase_not_started, composerImpl2), RowScope.weight$default(), ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl2, 384, 0, 131064);
                            z3 = false;
                            composerImpl2.end(false);
                        } else {
                            z3 = false;
                            composerImpl2.startReplaceGroup(401813060);
                            OffsetKt.Spacer(composerImpl2, RowScope.weight$default());
                            composerImpl2.end(false);
                        }
                    }
                    if (l == null) {
                        composerImpl3 = composerImpl2;
                        composerImpl3 = composerImpl2;
                        composerImpl3.startReplaceGroup(-428632919);
                        composerImpl3.end(z3);
                        strStringResource2 = null;
                    } else {
                        composerImpl3 = composerImpl2;
                        composerImpl3 = composerImpl2;
                        composerImpl3.startReplaceGroup(-428632918);
                        long jLongValue = l.longValue();
                        if (iIntValue == i2) {
                            composerImpl3 = composerImpl4;
                            composerImpl3.startReplaceGroup(-381177636);
                            strStringResource2 = WorkflowUiKt.remainingText(jLongValue, composerImpl3);
                        } else {
                            composerImpl3.startReplaceGroup(-381176892);
                            if (jLongValue < 60) {
                                composerImpl3.startReplaceGroup(-2049666975);
                                long j2 = 15;
                                long j3 = ((jLongValue + 14) / 15) * 15;
                                if (j3 >= 15) {
                                    composerImpl3 = composerImpl4;
                                    j2 = j3;
                                }
                                composerImpl3 = composerImpl4;
                                strStringResource2 = DpKt.stringResource(R.string.phase_estimate_seconds, new Object[]{Long.valueOf(j2)}, composerImpl3);
                                z3 = false;
                                composerImpl3.end(false);
                            } else {
                                composerImpl3 = composerImpl4;
                                z3 = false;
                                composerImpl3.startReplaceGroup(-2049663704);
                                strStringResource2 = DpKt.stringResource(R.string.phase_estimate_minutes, new Object[]{Long.valueOf((jLongValue + 59) / 60)}, composerImpl3);
                                composerImpl3.end(false);
                            }
                        }
                        composerImpl3.end(z3);
                        composerImpl3.end(z3);
                    }
                    if (strStringResource2 == null) {
                        composerImpl3 = composerImpl4;
                        strStringResource2 = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl3, 401817744, R.string.eta_estimating, composerImpl3, z3);
                    } else {
                        composerImpl3 = composerImpl4;
                        composerImpl3.startReplaceGroup(401814861);
                        composerImpl3.end(z3);
                    }
                    TextKt.m246TextNvy7gAk(strStringResource2, TestTagKt.testTag(companion, iIntValue == i2 ? "flash_eta" : ObjectListKt$$ExternalSyntheticOutline0.m(iIntValue, "phase_eta_")), ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).bodySmall.merge(textStyle2), composerImpl3, 384, 27648, 106488);
                    z = true;
                    composerImpl3.end(true);
                    z2 = false;
                    composerImpl = composerImpl3;
                }
                composerImpl.end(z2);
                composerImpl.end(z);
            }
            flashStepSlice = flashStepSlice2;
            TextStyle textStyle3 = ((Typography) composerImpl5.consume(staticProvidableCompositionLocal)).bodySmall;
            TextStyle textStyle4 = WorkflowUiKt.Tabular;
            TextStyle textStyleMerge2 = textStyle3.merge(textStyle4);
            if (iIntValue == i2) {
                j = ColorKt.Brand;
            } else {
                j = ColorKt.Muted;
            }
            if (iIntValue == i2) {
                f = 10.0f;
                modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(ImageKt.m38backgroundbw27NRU(companion, ColorKt.BrandContainer, ShapeKt.TagShape), 10.0f, 4.0f);
            } else {
                f = 10.0f;
                modifierM119paddingVpY3zN4 = companion;
            }
            FlashStepSlice flashStepSlice4 = flashStepSlice;
            float f4 = f;
            TextKt.m246TextNvy7gAk(strStringResource, modifierM119paddingVpY3zN4, j, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, textStyleMerge2, composerImpl5, 0, 27648, 106488);
            composerImpl5.end(true);
            if (iIntValue >= i2) {
                ComposerImpl composerImpl7 = composerImpl5;
                z = true;
                z2 = false;
                composerImpl7.startReplaceGroup(-524868744);
                composerImpl = composerImpl7;
            } else {
                ComposerImpl composerImpl8 = composerImpl5;
                z = true;
                z2 = false;
                composerImpl8.startReplaceGroup(-524868744);
                composerImpl = composerImpl8;
            }
            composerImpl.end(z2);
            composerImpl.end(z);
        } else {
            composerImpl5.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
