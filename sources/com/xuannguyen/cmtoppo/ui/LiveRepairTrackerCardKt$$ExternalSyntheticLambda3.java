package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda1;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda1;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.MainActivityKt$$ExternalSyntheticLambda32;
import com.xuannguyen.cmtoppo.lab.RemoteLabService;
import com.xuannguyen.cmtoppo.lab.RemoteLabState;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt$$ExternalSyntheticLambda22;
import com.xuannguyen.cmtoppo.service.DebugActiveFix;
import com.xuannguyen.cmtoppo.service.DebugSessionView;
import com.xuannguyen.cmtoppo.service.RemoteLabInvite;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LiveRepairTrackerCardKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ List f$10;
    public /* synthetic */ MutableState f$11;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ DebugSessionView f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ String f$6;
    public /* synthetic */ Function1 f$7;
    public /* synthetic */ ParcelableSnapshotMutableLongState f$8;
    public /* synthetic */ int f$9;

    /* JADX WARN: Code duplicated, block: B:123:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:64:0x039a  */
    /* JADX WARN: Code duplicated, block: B:66:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:67:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:75:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:77:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:79:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:81:0x0432  */
    /* JADX WARN: Code duplicated, block: B:83:0x0436  */
    /* JADX WARN: Code duplicated, block: B:85:0x043a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0472  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier.Companion companion;
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
        NeverEqualPolicy neverEqualPolicy;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2;
        OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1;
        boolean z;
        BiasAlignment.Horizontal horizontal;
        boolean z2;
        ComposerImpl composerImpl;
        ComposerImpl composerImpl2;
        boolean z3;
        ComposerImpl composerImpl3;
        ComposerImpl composerImpl4;
        BiasAlignment.Vertical vertical;
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2;
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$3;
        Integer num;
        ComposerImpl composerImpl5;
        int i;
        boolean z4;
        ComposerImpl composerImpl6;
        ComposerImpl composerImpl7;
        long j;
        boolean z5;
        WorkflowState workflowState;
        boolean z6;
        ComposerImpl composerImpl8;
        boolean z7;
        ComposerImpl composerImpl9;
        ComposerImpl composerImpl10;
        int i2;
        String strM;
        Object obj3;
        int i3;
        Integer num2;
        LiveRepairTrackerCardKt$$ExternalSyntheticLambda3 liveRepairTrackerCardKt$$ExternalSyntheticLambda3 = this;
        BoxScopeInstance boxScopeInstance = OffsetKt.SpaceBetween;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        BiasAlignment.Vertical vertical2 = Alignment.Companion.CenterVertically;
        ComposerImpl composerImpl11 = (ComposerImpl) composer;
        if (composerImpl11.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion2, 15.0f, 13.0f);
            Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_4 = OffsetKt.m123spacedBy0680j_4(10.0f);
            BiasAlignment.Horizontal horizontal2 = Alignment.Companion.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$SpacedAlignedM123spacedBy0680j_4, horizontal2, composerImpl11, 6);
            int iHashCode = Long.hashCode(composerImpl11.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl11.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl11, modifierM119paddingVpY3zN4);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$4 = ComposeUiNode.Companion.Constructor;
            composerImpl11.startReusableNode();
            if (composerImpl11.inserting) {
                composerImpl11.createNode(layoutNode$Companion$Constructor$4);
            } else {
                composerImpl11.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetMeasurePolicy;
            Updater.m259setimpl(composerImpl11, columnMeasurePolicy, composeUiNode$Companion$SetModifier$3);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Updater.m259setimpl(composerImpl11, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$5 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Updater.m257initimpl(composerImpl11, numValueOf, composeUiNode$Companion$SetModifier$5);
            OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$2 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
            Updater.m258reconcileimpl(composerImpl11, ownerSnapshotObserver$onCommitAffectingLayout$2);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$6 = ComposeUiNode.Companion.SetModifier;
            Updater.m259setimpl(composerImpl11, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$6);
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion2, 1.0f);
            Object objRememberedValue = composerImpl11.rememberedValue();
            NeverEqualPolicy neverEqualPolicy2 = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy2) {
                objRememberedValue = new KitKt$$ExternalSyntheticLambda0((byte) 17);
                composerImpl11.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierSemantics = SemanticsModifierKt.semantics(modifierFillMaxWidth, true, (Function1) objRememberedValue);
            Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_5 = OffsetKt.m123spacedBy0680j_4(4.0f);
            float f = 4.0f;
            WorkflowUiKt$$ExternalSyntheticLambda124 workflowUiKt$$ExternalSyntheticLambda124 = new WorkflowUiKt$$ExternalSyntheticLambda124((byte) 1);
            workflowUiKt$$ExternalSyntheticLambda124.f$1 = liveRepairTrackerCardKt$$ExternalSyntheticLambda3.f$6;
            String str = liveRepairTrackerCardKt$$ExternalSyntheticLambda3.f$4;
            workflowUiKt$$ExternalSyntheticLambda124.f$3 = str;
            boolean z8 = liveRepairTrackerCardKt$$ExternalSyntheticLambda3.f$1;
            workflowUiKt$$ExternalSyntheticLambda124.f$0 = z8;
            workflowUiKt$$ExternalSyntheticLambda124.f$2 = liveRepairTrackerCardKt$$ExternalSyntheticLambda3.f$7;
            VarHandle.storeStoreFence();
            OffsetKt.FlowRow(modifierSemantics, boxScopeInstance, arrangement$SpacedAlignedM123spacedBy0680j_5, vertical2, 0, 0, Thread_jvmKt.rememberComposableLambda(1922587031, workflowUiKt$$ExternalSyntheticLambda124, composerImpl11), composerImpl11, 1576368, 48);
            WorkflowState workflowState2 = liveRepairTrackerCardKt$$ExternalSyntheticLambda3.f$0;
            boolean z9 = workflowState2.reporting;
            boolean z10 = workflowState2.reportFailed;
            String str2 = workflowState2.error;
            boolean z11 = liveRepairTrackerCardKt$$ExternalSyntheticLambda3.f$2;
            if (z9) {
                composerImpl11.startReplaceGroup(861704810);
                RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), vertical2, composerImpl11, 54);
                int iHashCode2 = Long.hashCode(composerImpl11.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl11.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl11, companion2);
                composerImpl11.startReusableNode();
                if (composerImpl11.inserting) {
                    layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$4;
                    composerImpl11.createNode(layoutNode$Companion$Constructor$1);
                } else {
                    layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$4;
                    composerImpl11.useNode();
                }
                Updater.m259setimpl(composerImpl11, rowMeasurePolicy, composeUiNode$Companion$SetModifier$3);
                Updater.m259setimpl(composerImpl11, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$4);
                ownerSnapshotObserver$onCommitAffectingLayout$1 = ownerSnapshotObserver$onCommitAffectingLayout$2;
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl11, composeUiNode$Companion$SetModifier$5, composerImpl11, ownerSnapshotObserver$onCommitAffectingLayout$1);
                composeUiNode$Companion$SetModifier$2 = composeUiNode$Companion$SetModifier$6;
                Updater.m259setimpl(composerImpl11, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$2);
                Modifier modifierM132size3ABfNKs = SizeKt.m132size3ABfNKs(companion2, 15.0f);
                neverEqualPolicy = neverEqualPolicy2;
                long j2 = ColorKt.Brand;
                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$4;
                companion = companion2;
                ProgressIndicatorKt.m233CircularProgressIndicator4lLiAd8(modifierM132size3ABfNKs, j2, 2.0f, 0L, 0, 0.0f, composerImpl11, 438, 56);
                z = z11;
                TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.repair_uploading_auto, composerImpl11), null, j2, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl11.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl11, 384, 0, 131066);
                ComposerImpl composerImpl12 = composerImpl11;
                composerImpl12.end(true);
                composerImpl12.end(false);
                boxScopeInstance = boxScopeInstance;
                vertical2 = vertical2;
                horizontal = horizontal2;
                workflowState2 = workflowState2;
                composerImpl4 = composerImpl12;
            } else {
                ComposerImpl composerImpl13 = composerImpl11;
                companion = companion2;
                layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$4;
                neverEqualPolicy = neverEqualPolicy2;
                composeUiNode$Companion$SetModifier$2 = composeUiNode$Companion$SetModifier$6;
                ownerSnapshotObserver$onCommitAffectingLayout$1 = ownerSnapshotObserver$onCommitAffectingLayout$2;
                z = z11;
                boolean zIsBlank = StringsKt.isBlank(str2);
                ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState = liveRepairTrackerCardKt$$ExternalSyntheticLambda3.f$8;
                if (zIsBlank || z8 || z) {
                    composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$4;
                    horizontal = horizontal2;
                    if (z8 || z) {
                        z2 = false;
                        composerImpl13.startReplaceGroup(821496880);
                        composerImpl = composerImpl13;
                    } else {
                        composerImpl13.startReplaceGroup(863009662);
                        String strStringResource = DpKt.stringResource(R.string.repair_bg_report_sub_fmt, new Object[]{KitKt.formatElapsedCompact(parcelableSnapshotMutableLongState.getLongValue())}, composerImpl13);
                        TextStyle textStyleMerge = ((Typography) composerImpl13.consume(TypographyKt.LocalTypography)).bodySmall.merge(WorkflowUiKt.Tabular);
                        long j3 = ColorKt.Muted;
                        Modifier modifierTestTag = TestTagKt.testTag(companion, "repair_eta_headline");
                        Object objRememberedValue2 = composerImpl13.rememberedValue();
                        if (objRememberedValue2 == neverEqualPolicy) {
                            objRememberedValue2 = new KitKt$$ExternalSyntheticLambda0((byte) 19);
                            composerImpl13.updateRememberedValue(objRememberedValue2);
                        }
                        TextKt.m246TextNvy7gAk(strStringResource, SemanticsModifierKt.semantics(modifierTestTag, false, (Function1) objRememberedValue2), j3, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyleMerge, composerImpl13, 384, 0, 131064);
                        composerImpl = composerImpl13;
                        z2 = false;
                    }
                    composerImpl.end(z2);
                    composerImpl2 = composerImpl;
                } else {
                    composerImpl13.startReplaceGroup(862166803);
                    ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(3.0f), horizontal2, composerImpl13, 6);
                    horizontal = horizontal2;
                    int iHashCode3 = Long.hashCode(composerImpl13.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl13.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl13, companion);
                    composerImpl13.startReusableNode();
                    if (composerImpl13.inserting) {
                        composerImpl13.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl13.useNode();
                    }
                    Updater.m259setimpl(composerImpl13, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$3);
                    Updater.m259setimpl(composerImpl13, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$1);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl13, composeUiNode$Companion$SetModifier$5, composerImpl13, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl13, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$2);
                    String strRepairErrorText = KitKt.repairErrorText(str2, str, composerImpl13);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                    TextStyle textStyle = ((Typography) composerImpl13.consume(staticProvidableCompositionLocal)).bodyMedium;
                    long j4 = ColorKt.Ink;
                    Object objRememberedValue3 = composerImpl13.rememberedValue();
                    if (objRememberedValue3 == neverEqualPolicy) {
                        objRememberedValue3 = new KitKt$$ExternalSyntheticLambda0((byte) 18);
                        composerImpl13.updateRememberedValue(objRememberedValue3);
                    }
                    TextKt.m246TextNvy7gAk(strRepairErrorText, SemanticsModifierKt.semantics(companion, false, (Function1) objRememberedValue3), j4, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl13, 384, 0, 131064);
                    ComposerImpl composerImpl14 = composerImpl13;
                    if (StringsKt.isBlank(str)) {
                        z3 = false;
                        composerImpl14.startReplaceGroup(992040822);
                        composerImpl3 = composerImpl14;
                    } else {
                        composerImpl14.startReplaceGroup(1033145086);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.repair_active_step_wait_fmt, new Object[]{KitKt.formatElapsedCompact(parcelableSnapshotMutableLongState.getLongValue())}, composerImpl14), TestTagKt.testTag(companion, "repair_eta_headline"), ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl14.consume(staticProvidableCompositionLocal)).bodySmall.merge(WorkflowUiKt.Tabular), composerImpl14, 432, 0, 131064);
                        composerImpl3 = composerImpl14;
                        z3 = false;
                    }
                    composerImpl3.end(z3);
                    composerImpl3.end(true);
                    composerImpl3.end(z3);
                    composerImpl2 = composerImpl3;
                }
                liveRepairTrackerCardKt$$ExternalSyntheticLambda3 = this;
                composerImpl4 = composerImpl2;
            }
            DebugSessionView debugSessionView = liveRepairTrackerCardKt$$ExternalSyntheticLambda3.f$3;
            if (((debugSessionView == null || (num2 = debugSessionView.queuePosition) == null) ? 0 : num2.intValue()) > 1) {
                composerImpl4.startReplaceGroup(863570111);
                vertical = vertical2;
                RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(6.0f), vertical, composerImpl4, 54);
                layoutNode$Companion$Constructor$2 = layoutNode$Companion$Constructor$1;
                int iHashCode4 = Long.hashCode(composerImpl4.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl4.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl4, companion);
                composerImpl4.startReusableNode();
                if (composerImpl4.inserting) {
                    layoutNode$Companion$Constructor$3 = layoutNode$Companion$Constructor$2;
                    composerImpl4.createNode(layoutNode$Companion$Constructor$3);
                } else {
                    layoutNode$Companion$Constructor$3 = layoutNode$Companion$Constructor$2;
                    composerImpl4.useNode();
                }
                Updater.m259setimpl(composerImpl4, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$3);
                Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$1);
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode4, composerImpl4, composeUiNode$Companion$SetModifier$5, composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$1);
                Updater.m259setimpl(composerImpl4, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$2);
                if (debugSessionView != null || (num = debugSessionView.queuePosition) == null || num.intValue() <= 1) {
                    num = null;
                }
                if (num == null) {
                    composerImpl4.startReplaceGroup(-1639933779);
                    composerImpl5 = composerImpl4;
                } else {
                    composerImpl4.startReplaceGroup(-1639933778);
                    int iIntValue2 = num.intValue();
                    RoundedCornerShape roundedCornerShape = ShapeKt.TagShape;
                    long j5 = ColorKt.WarningContainer;
                    UeWorkflowUiKt$$ExternalSyntheticLambda232 ueWorkflowUiKt$$ExternalSyntheticLambda232 = new UeWorkflowUiKt$$ExternalSyntheticLambda232((byte) 1);
                    ueWorkflowUiKt$$ExternalSyntheticLambda232.f$0 = iIntValue2;
                    VarHandle.storeStoreFence();
                    ComposerImpl composerImpl15 = composerImpl4;
                    SurfaceKt.m242SurfaceT9BRK9s(null, roundedCornerShape, j5, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(963252813, ueWorkflowUiKt$$ExternalSyntheticLambda232, composerImpl4), composerImpl15, 12583296, 121);
                    composerImpl5 = composerImpl15;
                }
                composerImpl5.end(false);
                if (debugSessionView != null) {
                    i = debugSessionView.clusterSize;
                } else {
                    i = 1;
                }
                if (i > 1) {
                    composerImpl5.startReplaceGroup(-1639390844);
                    RoundedCornerShape roundedCornerShape2 = ShapeKt.TagShape;
                    long j6 = ColorKt.BrandContainer;
                    ComposerKt$$ExternalSyntheticLambda1 composerKt$$ExternalSyntheticLambda1 = new ComposerKt$$ExternalSyntheticLambda1((byte) 26);
                    composerKt$$ExternalSyntheticLambda1.f$0 = debugSessionView;
                    VarHandle.storeStoreFence();
                    ComposerImpl composerImpl16 = composerImpl5;
                    SurfaceKt.m242SurfaceT9BRK9s(null, roundedCornerShape2, j6, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-169368482, composerKt$$ExternalSyntheticLambda1, composerImpl5), composerImpl16, 12583296, 121);
                    composerImpl6 = composerImpl16;
                    z4 = false;
                } else {
                    z4 = false;
                    composerImpl5.startReplaceGroup(-1682165574);
                    composerImpl6 = composerImpl5;
                }
                composerImpl6.end(z4);
                composerImpl6.end(true);
                composerImpl6.end(z4);
                composerImpl7 = composerImpl6;
            } else {
                if ((debugSessionView != null ? debugSessionView.clusterSize : 1) > 1) {
                    composerImpl4.startReplaceGroup(863570111);
                    vertical = vertical2;
                    RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(6.0f), vertical, composerImpl4, 54);
                    layoutNode$Companion$Constructor$2 = layoutNode$Companion$Constructor$1;
                    int iHashCode5 = Long.hashCode(composerImpl4.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = composerImpl4.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier5 = AbsoluteAlignment.materializeModifier(composerImpl4, companion);
                    composerImpl4.startReusableNode();
                    if (composerImpl4.inserting) {
                        layoutNode$Companion$Constructor$3 = layoutNode$Companion$Constructor$2;
                        composerImpl4.createNode(layoutNode$Companion$Constructor$3);
                    } else {
                        layoutNode$Companion$Constructor$3 = layoutNode$Companion$Constructor$2;
                        composerImpl4.useNode();
                    }
                    Updater.m259setimpl(composerImpl4, rowMeasurePolicy3, composeUiNode$Companion$SetModifier$3);
                    Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, composeUiNode$Companion$SetModifier$1);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode5, composerImpl4, composeUiNode$Companion$SetModifier$5, composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl4, modifierMaterializeModifier5, composeUiNode$Companion$SetModifier$2);
                    if (debugSessionView != null) {
                        num = null;
                    } else {
                        num = null;
                    }
                    if (num == null) {
                        composerImpl4.startReplaceGroup(-1639933779);
                        composerImpl5 = composerImpl4;
                    } else {
                        composerImpl4.startReplaceGroup(-1639933778);
                        int iIntValue3 = num.intValue();
                        RoundedCornerShape roundedCornerShape3 = ShapeKt.TagShape;
                        long j7 = ColorKt.WarningContainer;
                        UeWorkflowUiKt$$ExternalSyntheticLambda232 ueWorkflowUiKt$$ExternalSyntheticLambda233 = new UeWorkflowUiKt$$ExternalSyntheticLambda232((byte) 1);
                        ueWorkflowUiKt$$ExternalSyntheticLambda233.f$0 = iIntValue3;
                        VarHandle.storeStoreFence();
                        ComposerImpl composerImpl17 = composerImpl4;
                        SurfaceKt.m242SurfaceT9BRK9s(null, roundedCornerShape3, j7, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(963252813, ueWorkflowUiKt$$ExternalSyntheticLambda233, composerImpl4), composerImpl17, 12583296, 121);
                        composerImpl5 = composerImpl17;
                    }
                    composerImpl5.end(false);
                    if (debugSessionView != null) {
                        i = debugSessionView.clusterSize;
                    } else {
                        i = 1;
                    }
                    if (i > 1) {
                        composerImpl5.startReplaceGroup(-1639390844);
                        RoundedCornerShape roundedCornerShape4 = ShapeKt.TagShape;
                        long j8 = ColorKt.BrandContainer;
                        ComposerKt$$ExternalSyntheticLambda1 composerKt$$ExternalSyntheticLambda2 = new ComposerKt$$ExternalSyntheticLambda1((byte) 26);
                        composerKt$$ExternalSyntheticLambda2.f$0 = debugSessionView;
                        VarHandle.storeStoreFence();
                        ComposerImpl composerImpl18 = composerImpl5;
                        SurfaceKt.m242SurfaceT9BRK9s(null, roundedCornerShape4, j8, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-169368482, composerKt$$ExternalSyntheticLambda2, composerImpl5), composerImpl18, 12583296, 121);
                        composerImpl6 = composerImpl18;
                        z4 = false;
                    } else {
                        z4 = false;
                        composerImpl5.startReplaceGroup(-1682165574);
                        composerImpl6 = composerImpl5;
                    }
                    composerImpl6.end(z4);
                    composerImpl6.end(true);
                    composerImpl6.end(z4);
                    composerImpl7 = composerImpl6;
                } else {
                    composerImpl4.startReplaceGroup(821496880);
                    composerImpl4.end(false);
                    vertical = vertical2;
                    layoutNode$Companion$Constructor$3 = layoutNode$Companion$Constructor$1;
                }
            }
            if (z || z8) {
                composerImpl7 = composerImpl4;
                j = ColorKt.Success;
            } else {
                j = ColorKt.Brand;
            }
            if (StringsKt.isBlank(str)) {
                z5 = false;
                composerImpl7.startReplaceGroup(821496880);
            } else {
                composerImpl7.startReplaceGroup(-1357568486);
                ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(4.0f), horizontal, composerImpl7, 6);
                long j9 = j;
                int iHashCode6 = Long.hashCode(composerImpl7.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope6 = composerImpl7.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier6 = AbsoluteAlignment.materializeModifier(composerImpl7, companion);
                composerImpl7.startReusableNode();
                if (composerImpl7.inserting) {
                    composerImpl7.createNode(layoutNode$Companion$Constructor$3);
                } else {
                    composerImpl7.useNode();
                }
                Updater.m259setimpl(composerImpl7, columnMeasurePolicy3, composeUiNode$Companion$SetModifier$3);
                Updater.m259setimpl(composerImpl7, persistentCompositionLocalHashMapCurrentCompositionLocalScope6, composeUiNode$Companion$SetModifier$1);
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode6, composerImpl7, composeUiNode$Companion$SetModifier$5, composerImpl7, ownerSnapshotObserver$onCommitAffectingLayout$1);
                Updater.m259setimpl(composerImpl7, modifierMaterializeModifier6, composeUiNode$Companion$SetModifier$2);
                Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                RowMeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(4.0f), Alignment.Companion.Top, composerImpl7, 6);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$7 = composeUiNode$Companion$SetModifier$1;
                int iHashCode7 = Long.hashCode(composerImpl7.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope7 = composerImpl7.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier7 = AbsoluteAlignment.materializeModifier(composerImpl7, modifierFillMaxWidth2);
                composerImpl7.startReusableNode();
                if (composerImpl7.inserting) {
                    composerImpl7.createNode(layoutNode$Companion$Constructor$3);
                } else {
                    composerImpl7.useNode();
                }
                Updater.m259setimpl(composerImpl7, rowMeasurePolicy4, composeUiNode$Companion$SetModifier$3);
                Updater.m259setimpl(composerImpl7, persistentCompositionLocalHashMapCurrentCompositionLocalScope7, composeUiNode$Companion$SetModifier$7);
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode7, composerImpl7, composeUiNode$Companion$SetModifier$5, composerImpl7, ownerSnapshotObserver$onCommitAffectingLayout$1);
                Updater.m259setimpl(composerImpl7, modifierMaterializeModifier7, composeUiNode$Companion$SetModifier$2);
                composerImpl7.startReplaceGroup(-523284325);
                int i4 = 0;
                while (true) {
                    i3 = liveRepairTrackerCardKt$$ExternalSyntheticLambda3.f$9;
                    if (i4 >= 4) {
                        break;
                    }
                    BoxKt.Box(ImageKt.m38backgroundbw27NRU(ClipKt.clip(SizeKt.m126height3ABfNKs(new LayoutWeightElement(1.0f, true), f), RoundedCornerShapeKt.CircleShape), i4 <= i3 ? j9 : ColorKt.Separator, androidx.compose.ui.graphics.ColorKt.RectangleShape), composerImpl7, 0);
                    i4++;
                    f = 4.0f;
                }
                z5 = false;
                composerImpl7.end(false);
                composerImpl7.end(true);
                KitKt.m678RepairStageLabelsRPmYEkk(i3, j9, composerImpl7, 0);
                composerImpl7.end(true);
            }
            composerImpl7.end(z5);
            Function1 function1 = liveRepairTrackerCardKt$$ExternalSyntheticLambda3.f$5;
            if (z8) {
                if ((debugSessionView != null ? debugSessionView.activeFix : null) != null) {
                    composerImpl7.startReplaceGroup(865912254);
                    DebugActiveFix debugActiveFix = debugSessionView.activeFix;
                    Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "repair_canary_cta_box");
                    RoundedCornerShape roundedCornerShape5 = ShapeKt.ControlShape;
                    long j10 = ColorKt.CanvasSurface;
                    long j11 = ColorKt.Brand;
                    BorderStroke borderStrokeM36BorderStrokecXLIe8U = ImageKt.m36BorderStrokecXLIe8U(1.0f, androidx.compose.ui.graphics.ColorKt.Color(Color.m352getRedimpl(j11), Color.m351getGreenimpl(j11), Color.m349getBlueimpl(j11), 0.32f, Color.m350getColorSpaceimpl(j11)));
                    WorkflowUiKt$$ExternalSyntheticLambda148 workflowUiKt$$ExternalSyntheticLambda148 = new WorkflowUiKt$$ExternalSyntheticLambda148((byte) 9);
                    workflowUiKt$$ExternalSyntheticLambda148.f$0 = debugActiveFix;
                    workflowState = workflowState2;
                    workflowUiKt$$ExternalSyntheticLambda148.f$2 = workflowState;
                    workflowUiKt$$ExternalSyntheticLambda148.f$1 = function1;
                    VarHandle.storeStoreFence();
                    ComposerImpl composerImpl19 = composerImpl7;
                    SurfaceKt.m242SurfaceT9BRK9s(modifierTestTag2, roundedCornerShape5, j10, 0L, 0.0f, borderStrokeM36BorderStrokecXLIe8U, Thread_jvmKt.rememberComposableLambda(406902561, workflowUiKt$$ExternalSyntheticLambda148, composerImpl7), composerImpl19, 12583302, 56);
                    composerImpl8 = composerImpl19;
                    z6 = false;
                } else {
                    workflowState = workflowState2;
                    z6 = false;
                    composerImpl7.startReplaceGroup(821496880);
                    composerImpl8 = composerImpl7;
                }
            } else {
                workflowState = workflowState2;
                z6 = false;
                composerImpl7.startReplaceGroup(821496880);
                composerImpl8 = composerImpl7;
            }
            composerImpl8.end(z6);
            MutableState mutableStateCollectAsState = Updater.collectAsState(RemoteLabService.controller.state, composerImpl8);
            RemoteLabInvite remoteLabInvite = workflowState.remoteLabInvite;
            if (remoteLabInvite == null || ((RemoteLabState) mutableStateCollectAsState.getValue()).getActive()) {
                z7 = false;
                composerImpl8.startReplaceGroup(821496880);
                composerImpl9 = composerImpl8;
            } else {
                composerImpl8.startReplaceGroup(869533984);
                String strStringResource2 = DpKt.stringResource(R.string.remote_lab_invite_chip, composerImpl8);
                Modifier modifierTestTag3 = TestTagKt.testTag(companion, "repair_accept_remote_invite");
                boolean zChanged = composerImpl8.changed(function1) | composerImpl8.changed(remoteLabInvite);
                Object objRememberedValue4 = composerImpl8.rememberedValue();
                if (zChanged || objRememberedValue4 == neverEqualPolicy) {
                    obj3 = objRememberedValue4;
                    MainActivityKt$$ExternalSyntheticLambda32 mainActivityKt$$ExternalSyntheticLambda32 = new MainActivityKt$$ExternalSyntheticLambda32((byte) 3);
                    mainActivityKt$$ExternalSyntheticLambda32.f$0 = function1;
                    mainActivityKt$$ExternalSyntheticLambda32.f$1 = remoteLabInvite;
                    VarHandle.storeStoreFence();
                    composerImpl8.updateRememberedValue(mainActivityKt$$ExternalSyntheticLambda32);
                    obj3 = mainActivityKt$$ExternalSyntheticLambda32;
                }
                ComposerImpl composerImpl20 = composerImpl8;
                KitKt.PrimaryButton(strStringResource2, true, modifierTestTag3, false, (Function0) obj3, composerImpl20, 432, 8);
                composerImpl9 = composerImpl20;
                z7 = false;
            }
            composerImpl9.end(z7);
            if (z10 || !(!StringsKt.isBlank(str) || z9 || StringsKt.isBlank(str2))) {
                composerImpl9.startReplaceGroup(870010578);
                String strStringResource3 = DpKt.stringResource(z10 ? R.string.report_retry : R.string.report_send_now, composerImpl9);
                boolean z12 = (z9 || workflowState.getRunning()) ? false : true;
                boolean zChanged2 = composerImpl9.changed(function1);
                Object objRememberedValue5 = composerImpl9.rememberedValue();
                Object obj4 = objRememberedValue5;
                if (zChanged2 || objRememberedValue5 == neverEqualPolicy) {
                    RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda22 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 14);
                    remoteLabUiKt$$ExternalSyntheticLambda22.f$0 = function1;
                    VarHandle.storeStoreFence();
                    composerImpl9.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda22);
                    obj4 = remoteLabUiKt$$ExternalSyntheticLambda22;
                }
                ComposerImpl composerImpl21 = composerImpl9;
                KitKt.m679SecondaryButtonfWhpE4E(strStringResource3, null, z12, 0L, null, (Function0) obj4, composerImpl21, 0, 26);
                composerImpl10 = composerImpl21;
            } else {
                composerImpl9.startReplaceGroup(821496880);
                composerImpl10 = composerImpl9;
            }
            composerImpl10.end(false);
            KitKt.Hairline(null, composerImpl10, 0);
            Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
            RowMeasurePolicy rowMeasurePolicy5 = RowKt.rowMeasurePolicy(boxScopeInstance, vertical, composerImpl10, 54);
            int iHashCode8 = Long.hashCode(composerImpl10.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope8 = composerImpl10.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier8 = AbsoluteAlignment.materializeModifier(composerImpl10, modifierFillMaxWidth3);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$5 = ComposeUiNode.Companion.Constructor;
            composerImpl10.startReusableNode();
            if (composerImpl10.inserting) {
                composerImpl10.createNode(layoutNode$Companion$Constructor$5);
            } else {
                composerImpl10.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$8 = ComposeUiNode.Companion.SetMeasurePolicy;
            Updater.m259setimpl(composerImpl10, rowMeasurePolicy5, composeUiNode$Companion$SetModifier$8);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$9 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Updater.m259setimpl(composerImpl10, persistentCompositionLocalHashMapCurrentCompositionLocalScope8, composeUiNode$Companion$SetModifier$9);
            Integer numValueOf2 = Integer.valueOf(iHashCode8);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$10 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Updater.m257initimpl(composerImpl10, numValueOf2, composeUiNode$Companion$SetModifier$10);
            OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$3 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
            Updater.m258reconcileimpl(composerImpl10, ownerSnapshotObserver$onCommitAffectingLayout$3);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$11 = ComposeUiNode.Companion.SetModifier;
            Modifier modifierM122paddingqDBjuR0$default = OffsetKt.m122paddingqDBjuR0$default(ErrorCode$EnumUnboxingLocalUtility.m(composerImpl10, modifierMaterializeModifier8, composeUiNode$Companion$SetModifier$11, 1.0f, true), 0.0f, 0.0f, 8.0f, 0.0f, 11);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.CenterStart, false);
            int iHashCode9 = Long.hashCode(composerImpl10.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope9 = composerImpl10.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier9 = AbsoluteAlignment.materializeModifier(composerImpl10, modifierM122paddingqDBjuR0$default);
            composerImpl10.startReusableNode();
            if (composerImpl10.inserting) {
                composerImpl10.createNode(layoutNode$Companion$Constructor$5);
            } else {
                composerImpl10.useNode();
            }
            Updater.m259setimpl(composerImpl10, measurePolicyMaybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$8);
            Updater.m259setimpl(composerImpl10, persistentCompositionLocalHashMapCurrentCompositionLocalScope9, composeUiNode$Companion$SetModifier$9);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode9, composerImpl10, composeUiNode$Companion$SetModifier$10, composerImpl10, ownerSnapshotObserver$onCommitAffectingLayout$3);
            Updater.m259setimpl(composerImpl10, modifierMaterializeModifier9, composeUiNode$Companion$SetModifier$11);
            RoundedCornerShape roundedCornerShape6 = ShapeKt.TagShape;
            ComposerImpl composerImpl22 = composerImpl10;
            SurfaceKt.m242SurfaceT9BRK9s(TestTagKt.testTag(companion, "repair_safety_banner"), roundedCornerShape6, ColorKt.SuccessContainer, 0L, 0.0f, null, KitKt.f50lambda$1759439561, composerImpl22, 12583302, 120);
            composerImpl22.end(true);
            List list = liveRepairTrackerCardKt$$ExternalSyntheticLambda3.f$10;
            if (list.isEmpty()) {
                i2 = 0;
                strM = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl22, 64163344, R.string.repair_chat_trigger, composerImpl22, false);
            } else {
                composerImpl22.startReplaceGroup(64040181);
                strM = DpKt.stringResource(R.string.repair_chat_trigger_count, new Object[]{Integer.valueOf(list.size())}, composerImpl22);
                i2 = 0;
                composerImpl22.end(false);
            }
            Modifier modifierClip = ClipKt.clip(companion, roundedCornerShape6);
            Role roleM528boximpl = Role.m528boximpl(i2);
            MutableState mutableState = liveRepairTrackerCardKt$$ExternalSyntheticLambda3.f$11;
            boolean zChanged3 = composerImpl22.changed(mutableState);
            Object objRememberedValue6 = composerImpl22.rememberedValue();
            Object obj5 = objRememberedValue6;
            if (zChanged3 || objRememberedValue6 == neverEqualPolicy) {
                TooltipKt$$ExternalSyntheticLambda1 tooltipKt$$ExternalSyntheticLambda1 = new TooltipKt$$ExternalSyntheticLambda1((byte) 15);
                tooltipKt$$ExternalSyntheticLambda1.f$0 = mutableState;
                VarHandle.storeStoreFence();
                composerImpl22.updateRememberedValue(tooltipKt$$ExternalSyntheticLambda1);
                obj5 = tooltipKt$$ExternalSyntheticLambda1;
            }
            TextKt.m246TextNvy7gAk(strM, TestTagKt.testTag(OffsetKt.m120paddingVpY3zN4$default(SizeKt.wrapContentHeight$default(SizeKt.m128heightInVpY3zN4$default(ImageKt.m44clickableoSLSa3U$default(modifierClip, false, null, roleM528boximpl, (Function0) obj5, 11), 48.0f, 0.0f, 2)), 4.0f, 0.0f, 2), "repair_open_chat_sheet"), ColorKt.Brand, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 1, 0, ((Typography) composerImpl22.consume(TypographyKt.LocalTypography)).labelMedium, composerImpl22, 1573248, 27648, 106424);
            composerImpl22.end(true);
            composerImpl22.end(true);
        } else {
            composerImpl11.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
