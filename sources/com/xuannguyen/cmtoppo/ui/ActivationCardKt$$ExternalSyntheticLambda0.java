package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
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
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda31;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RuntimePackage;
import com.xuannguyen.cmtoppo.core.RuntimePolicy;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.UeCatalog;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ActivationCardKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ String f$0;
    public /* synthetic */ WorkflowState f$1;

    public /* synthetic */ ActivationCardKt$$ExternalSyntheticLambda0(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        float f;
        ComposerImpl composerImpl;
        boolean z3;
        boolean z4;
        RuntimePolicy runtimePolicy;
        RuntimePolicy runtimePolicy2;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                String str = this.f$0;
                WorkflowState workflowState = this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer;
                if (!composerImpl2.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), Alignment.Companion.Start, composerImpl2, 6);
                    int iHashCode = Long.hashCode(composerImpl2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl2, companion);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl2.useNode();
                    }
                    Updater.m259setimpl(composerImpl2, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl2, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl2, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                    KitKt.InfoRow(DpKt.stringResource(R.string.order_id, composerImpl2), str, composerImpl2, 0);
                    KitKt.InfoRow(DpKt.stringResource(R.string.recovery_secret, composerImpl2), workflowState.recoveryDisplay, composerImpl2, 0);
                    composerImpl2.end(true);
                }
                break;
            default:
                WorkflowState workflowState2 = this.f$1;
                ServiceReceipt serviceReceipt = workflowState2.serviceReceipt;
                String str2 = this.f$0;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl3 = (ComposerImpl) composer2;
                if (!composerImpl3.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion, 16.0f, 16.0f);
                    Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_4 = OffsetKt.m123spacedBy0680j_4(12.0f);
                    BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
                    ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement$SpacedAlignedM123spacedBy0680j_4, horizontal, composerImpl3, 6);
                    int iHashCode2 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl3.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierM119paddingVpY3zN4);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$2);
                    } else {
                        composerImpl3.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl3, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl3, numValueOf, composeUiNode$Companion$SetModifier$3);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl3, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
                    RoundedCornerShape roundedCornerShape = ShapeKt.TagShape;
                    long j = ColorKt.Canvas;
                    MainViewModel$$ExternalSyntheticLambda31 mainViewModel$$ExternalSyntheticLambda31 = new MainViewModel$$ExternalSyntheticLambda31((byte) 4);
                    mainViewModel$$ExternalSyntheticLambda31.f$0 = str2;
                    VarHandle.storeStoreFence();
                    SurfaceKt.m242SurfaceT9BRK9s(null, roundedCornerShape, j, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-2061549266, mainViewModel$$ExternalSyntheticLambda31, composerImpl3), composerImpl3, 12583296, 121);
                    String strStringResource = DpKt.stringResource(R.string.ue_inst_prep_card_title, composerImpl3);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                    TextStyle textStyle = ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).titleMedium;
                    long j2 = ColorKt.Ink;
                    TextKt.m246TextNvy7gAk(strStringResource, null, j2, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl3, 384, 0, 131066);
                    ComposerImpl composerImpl4 = composerImpl3;
                    RomProfile romProfile = workflowState2.profile;
                    boolean z5 = workflowState2.rootBusy;
                    if (Intrinsics.areEqual(serviceReceipt != null ? serviceReceipt.discountReason : null, "prior_activation_free") && serviceReceipt.amount == 0) {
                        composerImpl4.startReplaceGroup(338936369);
                        z = z5;
                        KitKt.m676Notice3IgeMak(DpKt.stringResource(KitKt.priorActivationFreeBadgeRes(romProfile.flow, workflowState2.isIntl()), composerImpl4), ColorKt.Success, TestTagKt.testTag(companion, "prior_activation_free_badge"), composerImpl4, 432, 0);
                        composerImpl4 = composerImpl4;
                        z2 = false;
                    } else {
                        z = z5;
                        z2 = false;
                        composerImpl4.startReplaceGroup(93952111);
                    }
                    composerImpl4.end(z2);
                    if (workflowState2.busy) {
                        composerImpl4.startReplaceGroup(339261466);
                        Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                        RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), Alignment.Companion.CenterVertically, composerImpl4, 54);
                        int iHashCode3 = Long.hashCode(composerImpl4.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl4.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl4, modifierFillMaxWidth);
                        composerImpl4.startReusableNode();
                        if (composerImpl4.inserting) {
                            composerImpl4.createNode(layoutNode$Companion$Constructor$2);
                        } else {
                            composerImpl4.useNode();
                        }
                        Updater.m259setimpl(composerImpl4, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                        Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
                        ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl4, composeUiNode$Companion$SetModifier$3, composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$1);
                        Updater.m259setimpl(composerImpl4, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
                        f = 1.0f;
                        KitKt.m683StatusGlyphuFdPcIQ(Status.Running, 0.0f, !z, composerImpl4, 6, 2);
                        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
                        ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(2.0f), horizontal, composerImpl4, 6);
                        int iHashCode4 = Long.hashCode(composerImpl4.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl4.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl4, layoutWeightElement);
                        composerImpl4.startReusableNode();
                        if (composerImpl4.inserting) {
                            composerImpl4.createNode(layoutNode$Companion$Constructor$2);
                        } else {
                            composerImpl4.useNode();
                        }
                        Updater.m259setimpl(composerImpl4, columnMeasurePolicy3, composeUiNode$Companion$SetModifier$1);
                        Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$2);
                        ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode4, composerImpl4, composeUiNode$Companion$SetModifier$3, composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$1);
                        Updater.m259setimpl(composerImpl4, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$4);
                        ComposerImpl composerImpl5 = composerImpl4;
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_inst_prep_running_title, composerImpl4), null, j2, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl4.consume(staticProvidableCompositionLocal)).bodyMedium, composerImpl5, 1573248, 0, 131002);
                        composerImpl = composerImpl5;
                        if (z) {
                            composerImpl.startReplaceGroup(-617403943);
                            TextKt.m246TextNvy7gAk(WorkflowUiKt.rootElapsedText(workflowState2.rootSeconds, composerImpl), null, ColorKt.Brand, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).labelSmall.merge(WorkflowUiKt.Tabular), composerImpl, 384, 0, 131066);
                            composerImpl = composerImpl;
                            z3 = false;
                        } else {
                            z3 = false;
                            composerImpl.startReplaceGroup(-863426205);
                        }
                        composerImpl.end(z3);
                        composerImpl.end(true);
                        composerImpl.end(true);
                        if (z) {
                            composerImpl.startReplaceGroup(340353689);
                            RuntimePackage runtimePackage = romProfile.runtime;
                            if (runtimePackage == null || (runtimePolicy2 = runtimePackage.policy) == null) {
                                UeCatalog.LiteRuntime liteRuntime = romProfile.ueLite;
                                runtimePolicy = liteRuntime != null ? liteRuntime.policy : null;
                            } else {
                                runtimePolicy = runtimePolicy2;
                            }
                            ComposerImpl composerImpl6 = composerImpl;
                            TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.root_wait_help, new Object[]{Long.valueOf(runtimePolicy != null ? (runtimePolicy.rootAttemptTimeoutMs + 59999) / 60000 : 10L)}, composerImpl), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl6, 384, 0, 131066);
                            composerImpl = composerImpl6;
                            z4 = false;
                        } else {
                            z4 = false;
                            composerImpl.startReplaceGroup(93952111);
                        }
                        composerImpl.end(z4);
                        composerImpl.end(z4);
                    } else {
                        f = 1.0f;
                        composerImpl4.startReplaceGroup(340891260);
                        ComposerImpl composerImpl7 = composerImpl4;
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_inst_prep_before_body, composerImpl4), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl4.consume(staticProvidableCompositionLocal)).bodyMedium, composerImpl7, 384, 0, 131066);
                        composerImpl = composerImpl7;
                        composerImpl.end(false);
                    }
                    ComposerImpl composerImpl8 = composerImpl;
                    SurfaceKt.m242SurfaceT9BRK9s(TestTagKt.testTag(SizeKt.fillMaxWidth(companion, f), "preparation_restart_notice"), ShapeKt.ControlShape, ColorKt.WarningContainer, 0L, 0.0f, null, KitKt.f48lambda$1712553627, composerImpl8, 12583302, 120);
                    composerImpl8.end(true);
                }
                break;
        }
        return unit;
    }
}
