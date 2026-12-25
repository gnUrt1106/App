package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement$Horizontal;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.CheckboxKt$$ExternalSyntheticLambda0;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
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
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda162 implements Function2 {
    public /* synthetic */ UePairGuideSpec f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ WorkflowState f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ Function1 f$6;
    public /* synthetic */ Function0 f$7;
    public /* synthetic */ MutableState f$8;

    /* JADX WARN: Code duplicated, block: B:32:0x01e8  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        MutableState mutableState;
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1;
        int i;
        boolean z2;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
        ComposerImpl composerImpl;
        boolean z3;
        boolean z4;
        WorkflowState workflowState;
        Object obj3;
        ComposerImpl composerImpl2;
        UePairGuideSpec uePairGuideSpec = this.f$0;
        boolean z5 = this.f$1;
        WorkflowState workflowState2 = this.f$2;
        Function1 function1 = this.f$3;
        boolean z6 = this.f$4;
        boolean z7 = this.f$5;
        Function1 function2 = this.f$6;
        Function0 function0 = this.f$7;
        MutableState mutableState2 = this.f$8;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        ComposerImpl composerImpl3 = (ComposerImpl) composer;
        if (composerImpl3.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion, 16.0f, 14.0f);
            Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_4 = OffsetKt.m123spacedBy0680j_4(10.0f);
            BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$SpacedAlignedM123spacedBy0680j_4, horizontal, composerImpl3, 6);
            int iHashCode = Long.hashCode(composerImpl3.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl3.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl3, modifierM119paddingVpY3zN4);
            ComposeUiNode.Companion.getClass();
            BiasAlignment.Horizontal horizontal2 = horizontal;
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
            composerImpl3.startReusableNode();
            if (composerImpl3.inserting) {
                composerImpl3.createNode(layoutNode$Companion$Constructor$2);
            } else {
                composerImpl3.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetMeasurePolicy;
            Updater.m259setimpl(composerImpl3, columnMeasurePolicy, composeUiNode$Companion$SetModifier$2);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Updater.m257initimpl(composerImpl3, numValueOf, composeUiNode$Companion$SetModifier$4);
            OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
            Updater.m258reconcileimpl(composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$5 = ComposeUiNode.Companion.SetModifier;
            Updater.m259setimpl(composerImpl3, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$5);
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
            BoxScopeInstance boxScopeInstance = OffsetKt.SpaceBetween;
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(boxScopeInstance, Alignment.Companion.CenterVertically, composerImpl3, 54);
            int iHashCode2 = Long.hashCode(composerImpl3.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl3.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierFillMaxWidth);
            composerImpl3.startReusableNode();
            if (composerImpl3.inserting) {
                composerImpl3.createNode(layoutNode$Companion$Constructor$2);
            } else {
                composerImpl3.useNode();
            }
            Updater.m259setimpl(composerImpl3, rowMeasurePolicy, composeUiNode$Companion$SetModifier$2);
            Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$3);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl3, composeUiNode$Companion$SetModifier$4, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl3, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$5);
            String strStringResource = DpKt.stringResource(R.string.ue_conn_steps_card_title, composerImpl3);
            Modifier modifierM122paddingqDBjuR0$default = OffsetKt.m122paddingqDBjuR0$default(new LayoutWeightElement(1.0f, true), 0.0f, 0.0f, 8.0f, 0.0f, 11);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            TextStyle textStyle = ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).titleMedium;
            long j = ColorKt.Ink;
            TextKt.m246TextNvy7gAk(strStringResource, modifierM122paddingqDBjuR0$default, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl3, 384, 0, 131064);
            UeWorkflowUiKt.UeSettingsLanguagePill(z7, function2, composerImpl3, 0);
            composerImpl3.end(true);
            int i2 = uePairGuideSpec.s1Title;
            boolean z8 = uePairGuideSpec.showColorOsPhotos;
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$6 = composeUiNode$Companion$SetModifier$4;
            Arrangement$Horizontal arrangement$Horizontal = boxScopeInstance;
            UeWorkflowUiKt.UeNumberedStepRow(1, DpKt.stringResource(i2, composerImpl3), DpKt.stringResource(uePairGuideSpec.s1Body, composerImpl3), composerImpl3, 6);
            UeWorkflowUiKt.UeNumberedStepRow(2, DpKt.stringResource(uePairGuideSpec.s2Title, composerImpl3), DpKt.stringResource(uePairGuideSpec.s2Body, composerImpl3), composerImpl3, 6);
            UeWorkflowUiKt.UeNumberedStepRow(3, DpKt.stringResource(R.string.ue_conn_pair_s3_title, composerImpl3), DpKt.stringResource(uePairGuideSpec.s3Body, composerImpl3), composerImpl3, 6);
            if (z8 || z5) {
                composerImpl3.startReplaceGroup(139241110);
                KitKt.Hairline(null, composerImpl3, 0);
                Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                if (!z8) {
                    arrangement$Horizontal = OffsetKt.f7End;
                }
                Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_5 = OffsetKt.m123spacedBy0680j_4(4.0f);
                UeWorkflowUiKt$$ExternalSyntheticLambda342 ueWorkflowUiKt$$ExternalSyntheticLambda342 = new UeWorkflowUiKt$$ExternalSyntheticLambda342();
                ueWorkflowUiKt$$ExternalSyntheticLambda342.f$0 = uePairGuideSpec;
                ueWorkflowUiKt$$ExternalSyntheticLambda342.f$1 = z6;
                ueWorkflowUiKt$$ExternalSyntheticLambda342.f$2 = function0;
                z = z5;
                ueWorkflowUiKt$$ExternalSyntheticLambda342.f$3 = z;
                mutableState = mutableState2;
                ueWorkflowUiKt$$ExternalSyntheticLambda342.f$4 = mutableState;
                VarHandle.storeStoreFence();
                OffsetKt.FlowRow(modifierFillMaxWidth2, arrangement$Horizontal, arrangement$SpacedAlignedM123spacedBy0680j_5, null, 0, 0, Thread_jvmKt.rememberComposableLambda(-1077983276, ueWorkflowUiKt$$ExternalSyntheticLambda342, composerImpl3), composerImpl3, 1573254, 56);
                composerImpl3.end(false);
            } else {
                composerImpl3.startReplaceGroup(-191353554);
                composerImpl3.end(false);
                mutableState = mutableState2;
                z = z5;
            }
            if (z) {
                if (((Boolean) mutableState.getValue()).booleanValue()) {
                    workflowState = workflowState2;
                } else {
                    workflowState = workflowState2;
                    if (!workflowState.connectionBusy) {
                        staticProvidableCompositionLocal = staticProvidableCompositionLocal;
                        layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$2;
                        z6 = z6;
                        z7 = z7;
                        horizontal2 = horizontal2;
                        composeUiNode$Companion$SetModifier$6 = composeUiNode$Companion$SetModifier$6;
                        i = -191353554;
                        z2 = false;
                        composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$3;
                        composerImpl3.startReplaceGroup(-191353554);
                        composerImpl = composerImpl3;
                    }
                }
                composerImpl3.startReplaceGroup(140025441);
                boolean z9 = workflowState.connectionBusy || workflowState.connectionSetup.discovering;
                if (((Boolean) mutableState.getValue()).booleanValue()) {
                    composerImpl3.startReplaceGroup(140124641);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_conn_no_code_help, composerImpl3), null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).bodyMedium, composerImpl3, 384, 0, 131066);
                    composerImpl3.end(false);
                } else {
                    composerImpl3.startReplaceGroup(-191353554);
                    composerImpl3.end(false);
                }
                String strStringResource2 = DpKt.stringResource(z9 ? R.string.connection_cancel : R.string.connection_search_again, composerImpl3);
                long j2 = ColorKt.Canvas;
                boolean zChanged = composerImpl3.changed(function1) | composerImpl3.changed(z9);
                Object objRememberedValue = composerImpl3.rememberedValue();
                if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                    obj3 = objRememberedValue;
                    CheckboxKt$$ExternalSyntheticLambda0 checkboxKt$$ExternalSyntheticLambda0 = new CheckboxKt$$ExternalSyntheticLambda0((byte) 5);
                    checkboxKt$$ExternalSyntheticLambda0.f$0 = function1;
                    checkboxKt$$ExternalSyntheticLambda0.f$1 = z9;
                    VarHandle.storeStoreFence();
                    composerImpl3.updateRememberedValue(checkboxKt$$ExternalSyntheticLambda0);
                    obj3 = checkboxKt$$ExternalSyntheticLambda0;
                }
                obj3 = objRememberedValue;
                KitKt.m679SecondaryButtonfWhpE4E(strStringResource2, null, false, j2, null, (Function0) obj3, composerImpl3, 3072, 22);
                if (((Boolean) mutableState.getValue()).booleanValue()) {
                    composerImpl3.startReplaceGroup(-688203822);
                    layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$2;
                    i = -191353554;
                    composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$3;
                    UeWorkflowUiKt.UeSupportChannelsRow(function1, null, false, 0, composerImpl3, 0, 14);
                    composerImpl2 = composerImpl3;
                    z2 = false;
                } else {
                    layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$2;
                    i = -191353554;
                    z2 = false;
                    composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$3;
                    composerImpl3.startReplaceGroup(-191353554);
                    composerImpl2 = composerImpl3;
                }
                composerImpl2.end(z2);
                composerImpl = composerImpl2;
            } else {
                staticProvidableCompositionLocal = staticProvidableCompositionLocal;
                layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$2;
                z6 = z6;
                z7 = z7;
                horizontal2 = horizontal2;
                composeUiNode$Companion$SetModifier$6 = composeUiNode$Companion$SetModifier$6;
                i = -191353554;
                z2 = false;
                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$3;
                composerImpl3.startReplaceGroup(-191353554);
                composerImpl = composerImpl3;
            }
            composerImpl.end(z2);
            if (z8 && z6) {
                composerImpl.startReplaceGroup(140652013);
                ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), horizontal2, composerImpl, 6);
                int iHashCode3 = Long.hashCode(composerImpl.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl, companion);
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.createNode(layoutNode$Companion$Constructor$1);
                } else {
                    composerImpl.useNode();
                }
                Updater.m259setimpl(composerImpl, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$2);
                Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$1);
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl, composeUiNode$Companion$SetModifier$6, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                Updater.m259setimpl(composerImpl, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$5);
                UeWorkflowUiKt.UeAnnotatedGuidePhoto(z7 ? R.drawable.guide_wireless_page_en : R.drawable.guide_wireless_page_vi, DpKt.stringResource(R.string.ue_conn_pair_photo_1, composerImpl), true, composerImpl, 384, 8);
                UeWorkflowUiKt.UeAnnotatedGuidePhoto(z7 ? R.drawable.guide_split_en : R.drawable.guide_split_vi, DpKt.stringResource(R.string.ue_conn_pair_photo_2, composerImpl), false, composerImpl, 0, 12);
                UeWorkflowUiKt.UeAnnotatedGuidePhoto(z7 ? R.drawable.guide_pair_entry_en : R.drawable.guide_pair_entry_vi, DpKt.stringResource(R.string.ue_conn_pair_photo_3, composerImpl), false, composerImpl, 0, 12);
                TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.guide_photo_note, composerImpl), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl, 384, 0, 131066);
                z3 = true;
                composerImpl.end(true);
                z4 = false;
            } else {
                z3 = true;
                z4 = false;
                composerImpl.startReplaceGroup(i);
            }
            composerImpl.end(z4);
            composerImpl.end(z3);
        } else {
            composerImpl3.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
