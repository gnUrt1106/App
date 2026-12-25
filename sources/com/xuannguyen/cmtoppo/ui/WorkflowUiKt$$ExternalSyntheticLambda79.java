package com.xuannguyen.cmtoppo.ui;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda2;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda79 implements Function2 {
    public final /* synthetic */ byte $r8$classId = 0;
    public final /* synthetic */ WorkflowState f$0;
    public final /* synthetic */ Function1 f$1;
    public final /* synthetic */ Object f$10;
    public final /* synthetic */ Object f$11;
    public final /* synthetic */ Object f$12;
    public final /* synthetic */ Object f$13;
    public final /* synthetic */ Object f$14;
    public final /* synthetic */ Object f$15;
    public final /* synthetic */ Object f$16;
    public final /* synthetic */ Object f$17;
    public final /* synthetic */ boolean f$18;
    public final /* synthetic */ boolean f$19;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ Object f$3;
    public final /* synthetic */ Object f$4;
    public final /* synthetic */ Object f$5;
    public final /* synthetic */ Object f$6;
    public final /* synthetic */ Object f$7;
    public final /* synthetic */ String f$8;
    public final /* synthetic */ Object f$9;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda79(WorkflowState workflowState, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function3 function5, Function0 function0, Function3 function6, String str, Function1 function7, Function1 function8, Function1 function9, Function3 function10, Function3 function11, Function1 function12, Function1 function13, Function1 function14, Function0 function15, boolean z, boolean z2, int i) {
        this.f$0 = workflowState;
        this.f$1 = function1;
        this.f$2 = function2;
        this.f$3 = function3;
        this.f$4 = function4;
        this.f$5 = function5;
        this.f$6 = function0;
        this.f$7 = function6;
        this.f$8 = str;
        this.f$9 = function7;
        this.f$10 = function8;
        this.f$11 = function9;
        this.f$12 = function10;
        this.f$13 = function11;
        this.f$14 = function12;
        this.f$15 = function13;
        this.f$16 = function14;
        this.f$17 = function15;
        this.f$18 = z;
        this.f$19 = z2;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0630  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long j;
        boolean z;
        boolean z2;
        WorkflowState workflowState;
        MutableState mutableState;
        MutableState mutableState2;
        RomProfile romProfile;
        MutableState mutableState3;
        boolean z3;
        MutableState mutableState4;
        ServiceReceipt serviceReceipt;
        WorkflowState workflowState2;
        boolean z4;
        Object obj3;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Object obj4 = this.f$17;
        Object obj5 = this.f$6;
        Object obj6 = this.f$13;
        Object obj7 = this.f$12;
        Object obj8 = this.f$7;
        Object obj9 = this.f$5;
        Object obj10 = this.f$16;
        Object obj11 = this.f$15;
        Object obj12 = this.f$14;
        Object obj13 = this.f$11;
        Object obj14 = this.f$10;
        Object obj15 = this.f$9;
        Object obj16 = this.f$4;
        Object obj17 = this.f$3;
        Object obj18 = this.f$2;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ((Integer) obj2).getClass();
                WorkflowUiKt.WorkflowContent(this.f$0, this.f$1, (Function1) obj18, (Function1) obj17, (Function1) obj16, (Function3) obj9, (Function0) obj5, (Function3) obj8, this.f$8, (Function1) obj15, (Function1) obj14, (Function1) obj13, (Function3) obj7, (Function3) obj6, (Function1) obj12, (Function1) obj11, (Function1) obj10, (Function0) obj4, this.f$18, this.f$19, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            default:
                Long l = (Long) obj18;
                String str = (String) obj17;
                AndroidImageBitmap androidImageBitmap = (AndroidImageBitmap) obj16;
                ServiceReceipt serviceReceipt2 = (ServiceReceipt) obj15;
                NumberFormat numberFormat = (NumberFormat) obj14;
                String str2 = (String) obj13;
                MutableState mutableState5 = (MutableState) obj12;
                MutableState mutableState6 = (MutableState) obj11;
                MutableState mutableState7 = (MutableState) obj10;
                MutableState mutableState8 = (MutableState) obj9;
                MutableState mutableState9 = (MutableState) obj8;
                CoroutineScope coroutineScope = (CoroutineScope) obj7;
                Context context = (Context) obj6;
                MutableState mutableState10 = (MutableState) obj5;
                MutableState mutableState11 = (MutableState) obj4;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                byte b2 = 1;
                BiasAlignment biasAlignment = Alignment.Companion.Center;
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(SizeKt.fillMaxWidth(companion, 1.0f), 16.0f, 16.0f);
                    BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), horizontal, composerImpl, 54);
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
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl, numValueOf, composeUiNode$Companion$SetModifier$3);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
                    TextStyle textStyle = ButtonKt.getTypography(composerImpl).bodySmall;
                    long j2 = ColorKt.Muted;
                    TextKt.m246TextNvy7gAk(this.f$8, null, j2, 0L, null, null, 0L, TextAlign.m582boximpl(3), 0L, 0, false, 0, 0, textStyle, composerImpl, 384, 0, 130042);
                    SaversKt$$ExternalSyntheticLambda0 saversKt$$ExternalSyntheticLambda0 = new SaversKt$$ExternalSyntheticLambda0((byte) 3);
                    VarHandle.storeStoreFence();
                    Arrangement$SpacedAligned arrangement$SpacedAligned = new Arrangement$SpacedAligned(8.0f, saversKt$$ExternalSyntheticLambda0);
                    Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_4 = OffsetKt.m123spacedBy0680j_4(4.0f);
                    WorkflowUiKt$$ExternalSyntheticLambda129 workflowUiKt$$ExternalSyntheticLambda129 = new WorkflowUiKt$$ExternalSyntheticLambda129(b2);
                    workflowUiKt$$ExternalSyntheticLambda129.f$0 = str2;
                    workflowUiKt$$ExternalSyntheticLambda129.f$2 = mutableState5;
                    workflowUiKt$$ExternalSyntheticLambda129.f$1 = mutableState6;
                    VarHandle.storeStoreFence();
                    OffsetKt.FlowRow(null, arrangement$SpacedAligned, arrangement$SpacedAlignedM123spacedBy0680j_4, null, 0, 0, Thread_jvmKt.rememberComposableLambda(1458944926, workflowUiKt$$ExternalSyntheticLambda129, composerImpl), composerImpl, 1573296, 57);
                    WorkflowState workflowState3 = this.f$0;
                    boolean z10 = workflowState3.catalogLoading;
                    RomProfile romProfile2 = workflowState3.profile;
                    if (z10 && l == null) {
                        composerImpl.startReplaceGroup(701082994);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.catalog_loading, composerImpl), null, j2, 0L, null, null, 0L, TextAlign.m582boximpl(3), 0L, 0, false, 0, 0, ButtonKt.getTypography(composerImpl).bodySmall, composerImpl, 384, 0, 130042);
                        j = j2;
                        z = false;
                    } else {
                        j = j2;
                        z = false;
                        composerImpl.startReplaceGroup(315865865);
                    }
                    composerImpl.end(z);
                    if (StringsKt.isBlank(workflowState3.catalogError) || l != null) {
                        z2 = false;
                        composerImpl.startReplaceGroup(315865865);
                    } else {
                        composerImpl.startReplaceGroup(701339302);
                        TextKt.m246TextNvy7gAk(workflowState3.catalogError, null, ColorKt.Warning, 0L, null, null, 0L, TextAlign.m582boximpl(3), 0L, 0, false, 0, 0, ButtonKt.getTypography(composerImpl).bodySmall, composerImpl, 384, 0, 130042);
                        z2 = false;
                    }
                    composerImpl.end(z2);
                    boolean zBooleanValue = ((Boolean) mutableState5.getValue()).booleanValue();
                    NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                    if (zBooleanValue || StringsKt.isBlank(str)) {
                        workflowState = workflowState3;
                        mutableState = mutableState6;
                        mutableState2 = mutableState5;
                        romProfile = romProfile2;
                        mutableState3 = mutableState7;
                        z3 = false;
                        composerImpl.startReplaceGroup(315865865);
                    } else {
                        composerImpl.startReplaceGroup(701609064);
                        if (((Bitmap) mutableState7.getValue()) == null || androidImageBitmap == null) {
                            workflowState = workflowState3;
                            mutableState = mutableState6;
                            mutableState2 = mutableState5;
                            romProfile = romProfile2;
                            mutableState3 = mutableState7;
                            if (((Boolean) mutableState9.getValue()).booleanValue()) {
                                z3 = false;
                                composerImpl.startReplaceGroup(315865865);
                                composerImpl.end(false);
                            } else {
                                composerImpl.startReplaceGroup(-392969411);
                                Modifier modifierM132size3ABfNKs = SizeKt.m132size3ABfNKs(companion, 160.0f);
                                long j3 = ColorKt.Canvas;
                                RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
                                Modifier modifierM39borderxT4_qwU = ImageKt.m39borderxT4_qwU(ImageKt.m38backgroundbw27NRU(modifierM132size3ABfNKs, j3, roundedCornerShape), 0.5f, ColorKt.Separator, roundedCornerShape);
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                                int iHashCode2 = Long.hashCode(composerImpl.compositeKeyHashCode);
                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                                Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl, modifierM39borderxT4_qwU);
                                composerImpl.startReusableNode();
                                if (composerImpl.inserting) {
                                    composerImpl.createNode(layoutNode$Companion$Constructor$1);
                                } else {
                                    composerImpl.useNode();
                                }
                                Updater.m259setimpl(composerImpl, measurePolicyMaybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                                Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
                                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                                Updater.m259setimpl(composerImpl, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
                                ProgressIndicatorKt.m233CircularProgressIndicator4lLiAd8(SizeKt.m132size3ABfNKs(companion, 26.0f), ColorKt.Brand, 2.0f, 0L, 0, 0.0f, composerImpl, 438, 56);
                                composerImpl.end(true);
                                z3 = false;
                                composerImpl.end(false);
                            }
                        } else {
                            composerImpl.startReplaceGroup(701688393);
                            mutableState2 = mutableState5;
                            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(4.0f), horizontal, composerImpl, 54);
                            int iHashCode3 = Long.hashCode(composerImpl.compositeKeyHashCode);
                            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
                            romProfile = romProfile2;
                            Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl, companion);
                            composerImpl.startReusableNode();
                            mutableState = mutableState6;
                            if (composerImpl.inserting) {
                                composerImpl.createNode(layoutNode$Companion$Constructor$1);
                            } else {
                                composerImpl.useNode();
                            }
                            Updater.m259setimpl(composerImpl, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
                            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                            Updater.m259setimpl(composerImpl, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
                            String strStringResource = DpKt.stringResource(R.string.payment_qr, composerImpl);
                            Modifier modifierM132size3ABfNKs2 = SizeKt.m132size3ABfNKs(companion, 160.0f);
                            long j4 = ColorKt.CanvasSurface;
                            RoundedCornerShape roundedCornerShape2 = ShapeKt.ControlShape;
                            workflowState = workflowState3;
                            Modifier modifierM39borderxT4_qwU2 = ImageKt.m39borderxT4_qwU(ImageKt.m38backgroundbw27NRU(modifierM132size3ABfNKs2, j4, roundedCornerShape2), 1.0f, ColorKt.Separator, roundedCornerShape2);
                            mutableState3 = mutableState7;
                            boolean zChanged = composerImpl.changed(mutableState3) | composerImpl.changed(strStringResource);
                            Object objRememberedValue = composerImpl.rememberedValue();
                            Object obj19 = objRememberedValue;
                            if (zChanged || objRememberedValue == neverEqualPolicy) {
                                JobStore$$ExternalSyntheticLambda2 jobStore$$ExternalSyntheticLambda2 = new JobStore$$ExternalSyntheticLambda2((byte) 25);
                                jobStore$$ExternalSyntheticLambda2.f$0 = strStringResource;
                                jobStore$$ExternalSyntheticLambda2.f$1 = mutableState3;
                                jobStore$$ExternalSyntheticLambda2.f$2 = mutableState8;
                                VarHandle.storeStoreFence();
                                composerImpl.updateRememberedValue(jobStore$$ExternalSyntheticLambda2);
                                obj19 = jobStore$$ExternalSyntheticLambda2;
                            }
                            Modifier modifierM118padding3ABfNKs = OffsetKt.m118padding3ABfNKs(ImageKt.m44clickableoSLSa3U$default(modifierM39borderxT4_qwU2, false, null, null, (Function0) obj19, 15), 8.0f);
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                            int iHashCode4 = Long.hashCode(composerImpl.compositeKeyHashCode);
                            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl.currentCompositionLocalScope();
                            Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl, modifierM118padding3ABfNKs);
                            composerImpl.startReusableNode();
                            if (composerImpl.inserting) {
                                composerImpl.createNode(layoutNode$Companion$Constructor$1);
                            } else {
                                composerImpl.useNode();
                            }
                            Updater.m259setimpl(composerImpl, measurePolicyMaybeCachedBoxMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$2);
                            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode4, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                            Updater.m259setimpl(composerImpl, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$4);
                            ImageKt.m37Image5hnEew(androidImageBitmap, DpKt.stringResource(R.string.payment_qr, composerImpl), TestTagKt.testTag(SizeKt.FillWholeMaxSize, "payment_qr"), composerImpl, 384);
                            composerImpl.end(true);
                            composerImpl.end(true);
                            z3 = false;
                            composerImpl.end(false);
                        }
                    }
                    composerImpl.end(z3);
                    boolean zBooleanValue2 = ((Boolean) mutableState2.getValue()).booleanValue();
                    Function1 function1 = this.f$1;
                    if (zBooleanValue2 || ((Bitmap) mutableState3.getValue()) == null) {
                        mutableState4 = mutableState11;
                        serviceReceipt = serviceReceipt2;
                        workflowState2 = workflowState;
                        if (((Boolean) mutableState2.getValue()).booleanValue() || !(serviceReceipt == null || StringsKt.isBlank(str))) {
                            if (((Boolean) mutableState9.getValue()).booleanValue()) {
                                composerImpl.startReplaceGroup(708281132);
                                TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.qr_failed, composerImpl), null, ColorKt.Danger, 0L, null, null, 0L, TextAlign.m582boximpl(3), 0L, 0, false, 0, 0, ButtonKt.getTypography(composerImpl).bodySmall, composerImpl, 384, 0, 130042);
                                String strStringResource2 = DpKt.stringResource(R.string.ue_act_check_payment, composerImpl);
                                Modifier modifierTestTag = TestTagKt.testTag(companion, "check_payment_btn");
                                boolean z11 = !workflowState2.getRunning();
                                boolean zChanged2 = composerImpl.changed(function1);
                                Object objRememberedValue2 = composerImpl.rememberedValue();
                                if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                                    obj3 = objRememberedValue2;
                                    UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda8 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 13);
                                    ueWorkflowUiKt$$ExternalSyntheticLambda8.f$0 = function1;
                                    VarHandle.storeStoreFence();
                                    composerImpl.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda8);
                                    obj3 = ueWorkflowUiKt$$ExternalSyntheticLambda8;
                                }
                                KitKt.m679SecondaryButtonfWhpE4E(strStringResource2, modifierTestTag, z11, 0L, null, (Function0) obj3, composerImpl, 48, 24);
                                z4 = false;
                            } else {
                                z4 = false;
                                composerImpl.startReplaceGroup(315865865);
                            }
                            composerImpl.end(z4);
                        } else {
                            composerImpl.startReplaceGroup(707176943);
                            boolean z12 = this.f$18;
                            j = j;
                            TextKt.m246TextNvy7gAk(DpKt.stringResource(z12 ? R.string.ue_act_checking_free_history : workflowState2.getActivationForegroundBusy() ? R.string.qr_preparing : R.string.qr_below, composerImpl), null, j, 0L, null, null, 0L, TextAlign.m582boximpl(3), 0L, 0, false, 0, 0, ButtonKt.getTypography(composerImpl).bodySmall, composerImpl, 384, 0, 130042);
                            if (romProfile.getSuperSync() && serviceReceipt == null && !z12) {
                                composerImpl.startReplaceGroup(707877791);
                                TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_act_super_sync_free_hint, composerImpl), null, j, 0L, null, null, 0L, TextAlign.m582boximpl(3), 0L, 0, false, 0, 0, ButtonKt.getTypography(composerImpl).bodySmall, composerImpl, 384, 0, 130042);
                                z5 = false;
                            } else {
                                z5 = false;
                                composerImpl.startReplaceGroup(315865865);
                            }
                            composerImpl.end(z5);
                            composerImpl.end(z5);
                        }
                    } else {
                        composerImpl.startReplaceGroup(703497398);
                        SaversKt$$ExternalSyntheticLambda0 saversKt$$ExternalSyntheticLambda1 = new SaversKt$$ExternalSyntheticLambda0((byte) 3);
                        VarHandle.storeStoreFence();
                        Arrangement$SpacedAligned arrangement$SpacedAligned2 = new Arrangement$SpacedAligned(8.0f, saversKt$$ExternalSyntheticLambda1);
                        Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_5 = OffsetKt.m123spacedBy0680j_4(6.0f);
                        UeWorkflowUiKt$$ExternalSyntheticLambda338 ueWorkflowUiKt$$ExternalSyntheticLambda338 = new UeWorkflowUiKt$$ExternalSyntheticLambda338();
                        ueWorkflowUiKt$$ExternalSyntheticLambda338.f$0 = mutableState3;
                        ueWorkflowUiKt$$ExternalSyntheticLambda338.f$1 = serviceReceipt;
                        ueWorkflowUiKt$$ExternalSyntheticLambda338.f$2 = coroutineScope;
                        ueWorkflowUiKt$$ExternalSyntheticLambda338.f$3 = context;
                        workflowState2 = workflowState;
                        ueWorkflowUiKt$$ExternalSyntheticLambda338.f$4 = workflowState2;
                        ueWorkflowUiKt$$ExternalSyntheticLambda338.f$5 = function1;
                        ueWorkflowUiKt$$ExternalSyntheticLambda338.f$6 = mutableState10;
                        mutableState4 = mutableState11;
                        ueWorkflowUiKt$$ExternalSyntheticLambda338.f$7 = mutableState4;
                        ueWorkflowUiKt$$ExternalSyntheticLambda338.f$8 = mutableState;
                        VarHandle.storeStoreFence();
                        OffsetKt.FlowRow(null, arrangement$SpacedAligned2, arrangement$SpacedAlignedM123spacedBy0680j_5, null, 0, 0, Thread_jvmKt.rememberComposableLambda(687601778, ueWorkflowUiKt$$ExternalSyntheticLambda338, composerImpl), composerImpl, 1573296, 57);
                        composerImpl.end(false);
                    }
                    if (serviceReceipt != null && serviceReceipt.discountReason.equals("prior_activation_free") && serviceReceipt.amount == 0) {
                        serviceReceipt = serviceReceipt2;
                        composerImpl.startReplaceGroup(708864304);
                        KitKt.m676Notice3IgeMak(DpKt.stringResource(KitKt.priorActivationFreeBadgeRes(romProfile.flow, this.f$19), composerImpl), ColorKt.Success, TestTagKt.testTag(companion, "prior_activation_free_badge"), composerImpl, 432, 0);
                        z6 = false;
                    } else {
                        serviceReceipt = serviceReceipt2;
                        serviceReceipt = serviceReceipt2;
                        serviceReceipt = serviceReceipt2;
                        z6 = false;
                        composerImpl.startReplaceGroup(315865865);
                    }
                    composerImpl.end(z6);
                    if (serviceReceipt != null) {
                        long j5 = serviceReceipt.amount;
                        long j6 = serviceReceipt.baseAmount;
                        if (!serviceReceipt.discountReason.equals("returning_device") || j6 <= j5) {
                            z7 = false;
                            composerImpl.startReplaceGroup(315865865);
                        } else {
                            composerImpl.startReplaceGroup(709181217);
                            String str3 = numberFormat.format(j5);
                            str3.getClass();
                            String str4 = numberFormat.format(j6);
                            str4.getClass();
                            KitKt.m676Notice3IgeMak(DpKt.stringResource(R.string.qr_returning_discount_badge, new Object[]{str3, str4}, composerImpl), ColorKt.Success, TestTagKt.testTag(companion, "returning_discount_badge"), composerImpl, 432, 0);
                            z7 = false;
                        }
                    } else {
                        z7 = false;
                        composerImpl.startReplaceGroup(315865865);
                    }
                    composerImpl.end(z7);
                    if (((Boolean) mutableState2.getValue()).booleanValue()) {
                        composerImpl.startReplaceGroup(709566795);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.payment_expired_help, composerImpl), null, ColorKt.Warning, 0L, null, null, 0L, TextAlign.m582boximpl(3), 0L, 0, false, 0, 0, ButtonKt.getTypography(composerImpl).bodySmall, composerImpl, 384, 0, 130042);
                        z8 = false;
                    } else {
                        z8 = false;
                        composerImpl.startReplaceGroup(315865865);
                    }
                    composerImpl.end(z8);
                    Integer num = (Integer) mutableState4.getValue();
                    if (num == null) {
                        composerImpl.startReplaceGroup(709795605);
                    } else {
                        composerImpl.startReplaceGroup(709795606);
                        int iIntValue2 = num.intValue();
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(iIntValue2, composerImpl), null, iIntValue2 == R.string.qr_save_failed ? ColorKt.Danger : ColorKt.Success, 0L, null, null, 0L, TextAlign.m582boximpl(3), 0L, 0, false, 0, 0, ButtonKt.getTypography(composerImpl).bodySmall, composerImpl, 0, 0, 130042);
                        z8 = false;
                    }
                    composerImpl.end(z8);
                    if (StringsKt.isBlank(workflowState2.accessRecoveryNotice)) {
                        z9 = false;
                        composerImpl.startReplaceGroup(315865865);
                    } else {
                        composerImpl.startReplaceGroup(710222848);
                        TextKt.m246TextNvy7gAk(workflowState2.accessRecoveryNotice, null, j, 0L, null, null, 0L, TextAlign.m582boximpl(3), 0L, 0, false, 0, 0, ButtonKt.getTypography(composerImpl).bodySmall, composerImpl, 384, 0, 130042);
                        z9 = false;
                    }
                    composerImpl.end(z9);
                    composerImpl.end(true);
                }
                break;
        }
        return unit;
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda79(String str, WorkflowState workflowState, Long l, String str2, AndroidImageBitmap androidImageBitmap, ServiceReceipt serviceReceipt, boolean z, Function1 function1, boolean z2, NumberFormat numberFormat, String str3, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, CoroutineScope coroutineScope, Context context, MutableState mutableState6, MutableState mutableState7) {
        this.f$8 = str;
        this.f$0 = workflowState;
        this.f$2 = l;
        this.f$3 = str2;
        this.f$4 = androidImageBitmap;
        this.f$9 = serviceReceipt;
        this.f$18 = z;
        this.f$1 = function1;
        this.f$19 = z2;
        this.f$10 = numberFormat;
        this.f$11 = str3;
        this.f$14 = mutableState;
        this.f$15 = mutableState2;
        this.f$16 = mutableState3;
        this.f$5 = mutableState4;
        this.f$7 = mutableState5;
        this.f$12 = coroutineScope;
        this.f$13 = context;
        this.f$6 = mutableState6;
        this.f$17 = mutableState7;
    }
}
