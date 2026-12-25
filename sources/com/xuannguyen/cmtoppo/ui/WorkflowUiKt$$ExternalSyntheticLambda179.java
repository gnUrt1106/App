package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SheetState$$ExternalSyntheticLambda0;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda1;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda13;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda8;
import com.xuannguyen.cmtoppo.core.ShellBroker$connect$3$2;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.VivoRfChatBubble;
import com.xuannguyen.cmtoppo.core.VivoRfPendingUserPrompt;
import com.xuannguyen.cmtoppo.core.VivoRfPromptOptionUi;
import com.xuannguyen.cmtoppo.core.VivoRfVerifySummary;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda179 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ WorkflowState f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ Object f$4;
    public /* synthetic */ Object f$5;
    public /* synthetic */ Object f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ Object f$8;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda179(byte b) {
        this.$r8$classId = b;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x04da  */
    /* JADX WARN: Code duplicated, block: B:103:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:91:0x0452  */
    /* JADX WARN: Code duplicated, block: B:93:0x04b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:96:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:99:0x04d8  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        BiasAlignment.Vertical vertical;
        BiasAlignment.Horizontal horizontal;
        boolean z;
        ComposerImpl composerImpl;
        NeverEqualPolicy neverEqualPolicy;
        Function1 function1;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object obj4;
        long jColor;
        boolean z6;
        int i;
        StaticProvidableCompositionLocal staticProvidableCompositionLocal;
        boolean zChanged;
        Object objRememberedValue;
        Object obj5;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        NeverEqualPolicy neverEqualPolicy2 = Composer.Companion.Empty;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                WorkflowState workflowState = this.f$1;
                Function1 function2 = this.f$2;
                Function1 function3 = (Function1) this.f$3;
                Function1 function4 = (Function1) this.f$4;
                Function1 function5 = (Function1) this.f$5;
                Function3 function6 = (Function3) this.f$6;
                boolean z7 = this.f$7;
                Function1 function7 = (Function1) this.f$8;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer;
                if (composerImpl2.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl2.startReplaceGroup(-650066587);
                    boolean zChanged2 = composerImpl2.changed(function3) | composerImpl2.changed(function4);
                    Object objRememberedValue2 = composerImpl2.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == neverEqualPolicy2) {
                        obj3 = objRememberedValue2;
                        WorkflowUiKt$$ExternalSyntheticLambda110 workflowUiKt$$ExternalSyntheticLambda110 = new WorkflowUiKt$$ExternalSyntheticLambda110((byte) 3);
                        workflowUiKt$$ExternalSyntheticLambda110.f$0 = function3;
                        workflowUiKt$$ExternalSyntheticLambda110.f$1 = function4;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda110);
                        obj3 = workflowUiKt$$ExternalSyntheticLambda110;
                    }
                    UeWorkflowUiKt.UeChooseScreen(workflowState, function2, (Function1) obj3, function5, function6, z7, function7, composerImpl2, 0, 0);
                    composerImpl2.end(false);
                } else {
                    composerImpl2.skipToGroupEnd();
                }
                break;
            default:
                List<VivoRfChatBubble> list = (List) this.f$3;
                VivoRfPendingUserPrompt vivoRfPendingUserPrompt = (VivoRfPendingUserPrompt) this.f$4;
                ScrollState scrollState = (ScrollState) this.f$5;
                boolean z8 = this.f$7;
                WorkflowState workflowState2 = this.f$1;
                Function1 function8 = this.f$2;
                MutableState mutableState = (MutableState) this.f$8;
                SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) this.f$6;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                BiasAlignment.Vertical vertical2 = Alignment.Companion.CenterVertically;
                BiasAlignment.Horizontal horizontal2 = Alignment.Companion.Start;
                ComposerImpl composerImpl3 = (ComposerImpl) composer2;
                if (composerImpl3.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion, 13.0f, 12.0f);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), horizontal2, composerImpl3, 6);
                    int iHashCode = Long.hashCode(composerImpl3.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl3.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl3, modifierM119paddingVpY3zN4);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl3.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl3, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    MutableState mutableState2 = mutableState;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl3, numValueOf, composeUiNode$Companion$SetModifier$3);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    SoftwareKeyboardController softwareKeyboardController2 = softwareKeyboardController;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl3, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
                    Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.SpaceBetween, vertical2, composerImpl3, 54);
                    int iHashCode2 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl3.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierFillMaxWidth);
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl3.useNode();
                    }
                    Updater.m259setimpl(composerImpl3, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl3, composeUiNode$Companion$SetModifier$3, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    LayoutWeightElement layoutWeightElementM = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl3, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4, 1.0f, true);
                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(7.0f), vertical2, composerImpl3, 54);
                    int iHashCode3 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl3.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl3, layoutWeightElementM);
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl3.useNode();
                    }
                    Updater.m259setimpl(composerImpl3, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl3, composeUiNode$Companion$SetModifier$3, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl3, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
                    Modifier modifierM132size3ABfNKs = SizeKt.m132size3ABfNKs(companion, 8.0f);
                    long j = z8 ? ColorKt.Success : ColorKt.Brand;
                    RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
                    BoxKt.Box(ImageKt.m38backgroundbw27NRU(modifierM132size3ABfNKs, j, roundedCornerShape), composerImpl3, 0);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(z8 ? R.string.ue_vivo_rf_chat_verify_title : R.string.ue_vivo_rf_chat_card_title, composerImpl3), null, ColorKt.Ink, 0L, FontWeight.Bold, null, 0L, null, 0L, 2, false, 1, 0, ((Typography) composerImpl3.consume(TypographyKt.LocalTypography)).labelLarge, composerImpl3, 1573248, 24960, 110522);
                    composerImpl3.end(true);
                    long j2 = ColorKt.CanvasSurface;
                    long j3 = ColorKt.Separator;
                    BorderStroke borderStrokeM36BorderStrokecXLIe8U = ImageKt.m36BorderStrokecXLIe8U(1.0f, j3);
                    WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda52 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 8);
                    workflowUiKt$$ExternalSyntheticLambda52.f$0 = workflowState2;
                    VarHandle.storeStoreFence();
                    SurfaceKt.m242SurfaceT9BRK9s(null, roundedCornerShape, j2, 0L, 0.0f, borderStrokeM36BorderStrokecXLIe8U, Thread_jvmKt.rememberComposableLambda(-168815147, workflowUiKt$$ExternalSyntheticLambda52, composerImpl3), composerImpl3, 14156160, 57);
                    composerImpl3.end(true);
                    if (list.isEmpty() && vivoRfPendingUserPrompt == null) {
                        composerImpl3.startReplaceGroup(1299937153);
                        Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "ue_vivo_rf_chat_connecting_box");
                        ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), horizontal2, composerImpl3, 6);
                        int iHashCode4 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl3.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierTestTag);
                        composerImpl3.startReusableNode();
                        vertical = vertical2;
                        if (composerImpl3.inserting) {
                            composerImpl3.createNode(layoutNode$Companion$Constructor$1);
                        } else {
                            composerImpl3.useNode();
                        }
                        Updater.m259setimpl(composerImpl3, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                        Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$2);
                        ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode4, composerImpl3, composeUiNode$Companion$SetModifier$3, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$1);
                        Updater.m259setimpl(composerImpl3, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$4);
                        SurfaceKt.m242SurfaceT9BRK9s(null, ShapeKt.ControlShape, j2, 0L, 0.0f, ImageKt.m36BorderStrokecXLIe8U(1.0f, j3), KitKt.f59lambda$2107751864, composerImpl3, 14156160, 57);
                        ProgressIndicatorKt.m235LinearProgressIndicatorrIrjwxo(SizeKt.fillMaxWidth(companion, 1.0f), 0L, 0L, 0, 0.0f, composerImpl3, 6, 30);
                        ComposerImpl composerImpl4 = composerImpl3;
                        composerImpl4.end(true);
                        composerImpl4.end(false);
                        horizontal = horizontal2;
                        composerImpl = composerImpl4;
                    } else {
                        vertical = vertical2;
                        if (list.isEmpty()) {
                            horizontal = horizontal2;
                            z = false;
                            composerImpl3.startReplaceGroup(1134309454);
                        } else {
                            composerImpl3.startReplaceGroup(1300871524);
                            Modifier modifierScroll$default = ImageKt.scroll$default(SizeKt.m128heightInVpY3zN4$default(SizeKt.fillMaxWidth(companion, 1.0f), 0.0f, 280.0f, 1), scrollState, true);
                            horizontal = horizontal2;
                            ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(7.0f), horizontal, composerImpl3, 6);
                            int iHashCode5 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = composerImpl3.currentCompositionLocalScope();
                            Modifier modifierMaterializeModifier5 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierScroll$default);
                            composerImpl3.startReusableNode();
                            if (composerImpl3.inserting) {
                                composerImpl3.createNode(layoutNode$Companion$Constructor$1);
                            } else {
                                composerImpl3.useNode();
                            }
                            Updater.m259setimpl(composerImpl3, columnMeasurePolicy3, composeUiNode$Companion$SetModifier$1);
                            Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, composeUiNode$Companion$SetModifier$2);
                            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode5, composerImpl3, composeUiNode$Companion$SetModifier$3, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$1);
                            Updater.m259setimpl(composerImpl3, modifierMaterializeModifier5, composeUiNode$Companion$SetModifier$4);
                            composerImpl3.startReplaceGroup(1778605993);
                            for (VivoRfChatBubble vivoRfChatBubble : list) {
                                boolean zAreEqual = Intrinsics.areEqual(vivoRfChatBubble.role, "user");
                                Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                ColumnMeasurePolicy columnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(OffsetKt.Top, zAreEqual ? Alignment.Companion.End : horizontal, composerImpl3, 0);
                                int iHashCode6 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope6 = composerImpl3.currentCompositionLocalScope();
                                Modifier modifierMaterializeModifier6 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierFillMaxWidth2);
                                ComposeUiNode.Companion.getClass();
                                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
                                composerImpl3.startReusableNode();
                                if (composerImpl3.inserting) {
                                    composerImpl3.createNode(layoutNode$Companion$Constructor$2);
                                } else {
                                    composerImpl3.useNode();
                                }
                                Updater.m259setimpl(composerImpl3, columnMeasurePolicy4, ComposeUiNode.Companion.SetMeasurePolicy);
                                Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope6, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                Updater.m257initimpl(composerImpl3, Integer.valueOf(iHashCode6), ComposeUiNode.Companion.SetCompositeKeyHash);
                                Updater.m258reconcileimpl(composerImpl3, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                                Updater.m259setimpl(composerImpl3, modifierMaterializeModifier6, ComposeUiNode.Companion.SetModifier);
                                TextKt.m246TextNvy7gAk(DpKt.stringResource(zAreEqual ? R.string.ue_vivo_rf_chat_user_sender : R.string.ue_vivo_rf_chat_ai_sender, composerImpl3), OffsetKt.m119paddingVpY3zN4(companion, 4.0f, 1.0f), ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(TypographyKt.LocalTypography)).labelSmall, composerImpl3, 432, 0, 131064);
                                RoundedCornerShape roundedCornerShape2 = ShapeKt.ControlShape;
                                long j4 = zAreEqual ? ColorKt.Brand : ColorKt.CanvasSurface;
                                BorderStroke borderStrokeM36BorderStrokecXLIe8U2 = zAreEqual ? null : ImageKt.m36BorderStrokecXLIe8U(1.0f, ColorKt.Separator);
                                UeWorkflowUiKt$$ExternalSyntheticLambda6 ueWorkflowUiKt$$ExternalSyntheticLambda6 = new UeWorkflowUiKt$$ExternalSyntheticLambda6((byte) 0);
                                ueWorkflowUiKt$$ExternalSyntheticLambda6.f$0 = vivoRfChatBubble;
                                ueWorkflowUiKt$$ExternalSyntheticLambda6.f$1 = zAreEqual;
                                VarHandle.storeStoreFence();
                                SurfaceKt.m242SurfaceT9BRK9s(null, roundedCornerShape2, j4, 0L, 0.0f, borderStrokeM36BorderStrokecXLIe8U2, Thread_jvmKt.rememberComposableLambda(828424968, ueWorkflowUiKt$$ExternalSyntheticLambda6, composerImpl3), composerImpl3, 12582912, 57);
                                composerImpl3.end(true);
                            }
                            z = false;
                            composerImpl3.end(false);
                            composerImpl3.end(true);
                        }
                        composerImpl3.end(z);
                        composerImpl = composerImpl3;
                    }
                    if (z8) {
                        composerImpl.startReplaceGroup(1302796190);
                        VivoRfVerifySummary vivoRfVerifySummary = workflowState2.vivoRfVerifySummary;
                        if (vivoRfVerifySummary != null) {
                            if (vivoRfVerifySummary.dlKbps > 0 || vivoRfVerifySummary.postRsrp > -999 || vivoRfVerifySummary.postLossPct >= 0) {
                                composerImpl.startReplaceGroup(1302908286);
                                Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "ue_vivo_rf_verify_metrics_box");
                                RoundedCornerShape roundedCornerShape3 = ShapeKt.ControlShape;
                                long j5 = ColorKt.CanvasSurface;
                                BorderStroke borderStrokeM36BorderStrokecXLIe8U3 = ImageKt.m36BorderStrokecXLIe8U(1.0f, ColorKt.Separator);
                                ComposerKt$$ExternalSyntheticLambda1 composerKt$$ExternalSyntheticLambda1 = new ComposerKt$$ExternalSyntheticLambda1((byte) 27);
                                composerKt$$ExternalSyntheticLambda1.f$0 = vivoRfVerifySummary;
                                VarHandle.storeStoreFence();
                                SurfaceKt.m242SurfaceT9BRK9s(modifierTestTag2, roundedCornerShape3, j5, 0L, 0.0f, borderStrokeM36BorderStrokecXLIe8U3, Thread_jvmKt.rememberComposableLambda(-1231227028, composerKt$$ExternalSyntheticLambda1, composerImpl), composerImpl, 14156166, 56);
                                z6 = false;
                            } else {
                                i = 1134309454;
                                z6 = false;
                            }
                            composerImpl.end(z6);
                            String strStringResource = DpKt.stringResource(R.string.ue_vivo_rf_chat_wifi_safe_hint, composerImpl);
                            staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                            TextKt.m246TextNvy7gAk(strStringResource, null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl, 384, 0, 131066);
                            if (workflowState2.vivoRfQuickRecheckRunning) {
                                composerImpl.startReplaceGroup(1304218253);
                                ProgressIndicatorKt.m235LinearProgressIndicatorrIrjwxo(SizeKt.fillMaxWidth(companion, 1.0f), 0L, 0L, 0, 0.0f, composerImpl, 6, 30);
                                TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_vivo_rf_chat_rechecking, composerImpl), null, ColorKt.Brand, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).labelSmall, composerImpl, 384, 0, 131066);
                                z2 = false;
                                composerImpl.end(false);
                                neverEqualPolicy = neverEqualPolicy2;
                                function1 = function8;
                            } else if (vivoRfPendingUserPrompt != null) {
                                composerImpl.startReplaceGroup(1304563996);
                                String strStringResource2 = DpKt.stringResource(R.string.ue_vivo_rf_chat_recheck_btn, composerImpl);
                                Modifier modifierTestTag3 = TestTagKt.testTag(companion, "ue_vivo_rf_quick_recheck_btn");
                                long j6 = ColorKt.CanvasSurface;
                                function1 = function8;
                                zChanged = composerImpl.changed(function1);
                                objRememberedValue = composerImpl.rememberedValue();
                                if (zChanged) {
                                    neverEqualPolicy = neverEqualPolicy2;
                                } else {
                                    neverEqualPolicy = neverEqualPolicy2;
                                    if (objRememberedValue == neverEqualPolicy) {
                                        z2 = false;
                                        obj5 = objRememberedValue;
                                    }
                                    KitKt.m679SecondaryButtonfWhpE4E(strStringResource2, modifierTestTag3, false, j6, null, (Function0) obj5, composerImpl, 3120, 20);
                                    composerImpl.end(z2);
                                }
                                z2 = false;
                                UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda8 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 0);
                                ueWorkflowUiKt$$ExternalSyntheticLambda8.f$0 = function1;
                                VarHandle.storeStoreFence();
                                composerImpl.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda8);
                                obj5 = ueWorkflowUiKt$$ExternalSyntheticLambda8;
                                KitKt.m679SecondaryButtonfWhpE4E(strStringResource2, modifierTestTag3, false, j6, null, (Function0) obj5, composerImpl, 3120, 20);
                                composerImpl.end(z2);
                            } else {
                                neverEqualPolicy = neverEqualPolicy2;
                                function1 = function8;
                                z2 = false;
                                composerImpl.startReplaceGroup(1134309454);
                                composerImpl.end(false);
                            }
                        } else {
                            z6 = false;
                            i = 1134309454;
                        }
                        composerImpl.startReplaceGroup(i);
                        composerImpl.end(z6);
                        String strStringResource3 = DpKt.stringResource(R.string.ue_vivo_rf_chat_wifi_safe_hint, composerImpl);
                        staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                        TextKt.m246TextNvy7gAk(strStringResource3, null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl, 384, 0, 131066);
                        if (workflowState2.vivoRfQuickRecheckRunning) {
                            composerImpl.startReplaceGroup(1304218253);
                            ProgressIndicatorKt.m235LinearProgressIndicatorrIrjwxo(SizeKt.fillMaxWidth(companion, 1.0f), 0L, 0L, 0, 0.0f, composerImpl, 6, 30);
                            TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_vivo_rf_chat_rechecking, composerImpl), null, ColorKt.Brand, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).labelSmall, composerImpl, 384, 0, 131066);
                            z2 = false;
                            composerImpl.end(false);
                            neverEqualPolicy = neverEqualPolicy2;
                            function1 = function8;
                        } else if (vivoRfPendingUserPrompt != null) {
                            composerImpl.startReplaceGroup(1304563996);
                            String strStringResource4 = DpKt.stringResource(R.string.ue_vivo_rf_chat_recheck_btn, composerImpl);
                            Modifier modifierTestTag4 = TestTagKt.testTag(companion, "ue_vivo_rf_quick_recheck_btn");
                            long j7 = ColorKt.CanvasSurface;
                            function1 = function8;
                            zChanged = composerImpl.changed(function1);
                            objRememberedValue = composerImpl.rememberedValue();
                            if (zChanged) {
                                neverEqualPolicy = neverEqualPolicy2;
                                if (objRememberedValue == neverEqualPolicy) {
                                    z2 = false;
                                    obj5 = objRememberedValue;
                                }
                                KitKt.m679SecondaryButtonfWhpE4E(strStringResource4, modifierTestTag4, false, j7, null, (Function0) obj5, composerImpl, 3120, 20);
                                composerImpl.end(z2);
                            } else {
                                neverEqualPolicy = neverEqualPolicy2;
                            }
                            z2 = false;
                            UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda9 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 0);
                            ueWorkflowUiKt$$ExternalSyntheticLambda9.f$0 = function1;
                            VarHandle.storeStoreFence();
                            composerImpl.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda9);
                            obj5 = ueWorkflowUiKt$$ExternalSyntheticLambda9;
                            KitKt.m679SecondaryButtonfWhpE4E(strStringResource4, modifierTestTag4, false, j7, null, (Function0) obj5, composerImpl, 3120, 20);
                            composerImpl.end(z2);
                        } else {
                            neverEqualPolicy = neverEqualPolicy2;
                            function1 = function8;
                            z2 = false;
                            composerImpl.startReplaceGroup(1134309454);
                            composerImpl.end(false);
                        }
                    } else {
                        neverEqualPolicy = neverEqualPolicy2;
                        function1 = function8;
                        z2 = false;
                        composerImpl.startReplaceGroup(1134309454);
                    }
                    composerImpl.end(z2);
                    if (vivoRfPendingUserPrompt != null) {
                        String str = vivoRfPendingUserPrompt.promptId;
                        composerImpl.startReplaceGroup(1305181764);
                        Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                        ColumnMeasurePolicy columnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(7.0f), horizontal, composerImpl, 6);
                        int iHashCode7 = Long.hashCode(composerImpl.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope7 = composerImpl.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier7 = AbsoluteAlignment.materializeModifier(composerImpl, modifierFillMaxWidth3);
                        ComposeUiNode.Companion.getClass();
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$3 = ComposeUiNode.Companion.Constructor;
                        composerImpl.startReusableNode();
                        if (composerImpl.inserting) {
                            composerImpl.createNode(layoutNode$Companion$Constructor$3);
                        } else {
                            composerImpl.useNode();
                        }
                        Updater.m259setimpl(composerImpl, columnMeasurePolicy5, ComposeUiNode.Companion.SetMeasurePolicy);
                        Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope7, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        Updater.m257initimpl(composerImpl, Integer.valueOf(iHashCode7), ComposeUiNode.Companion.SetCompositeKeyHash);
                        Updater.m258reconcileimpl(composerImpl, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                        Updater.m259setimpl(composerImpl, modifierMaterializeModifier7, ComposeUiNode.Companion.SetModifier);
                        composerImpl.startReplaceGroup(1302476565);
                        for (VivoRfPromptOptionUi vivoRfPromptOptionUi : vivoRfPendingUserPrompt.options) {
                            boolean z9 = z8 && (vivoRfPromptOptionUi.resolvesVerifyPass || Intrinsics.areEqual(vivoRfPromptOptionUi.id, "verify_ok"));
                            SoftwareKeyboardController softwareKeyboardController3 = softwareKeyboardController2;
                            MutableState mutableState3 = mutableState2;
                            boolean zChanged3 = composerImpl.changed(softwareKeyboardController3) | composerImpl.changed(mutableState3) | composerImpl.changed(function1) | composerImpl.changed(vivoRfPromptOptionUi) | composerImpl.changed(z9);
                            Object objRememberedValue3 = composerImpl.rememberedValue();
                            Object obj6 = objRememberedValue3;
                            if (zChanged3 || objRememberedValue3 == neverEqualPolicy) {
                                JobStore$$ExternalSyntheticLambda13 jobStore$$ExternalSyntheticLambda13 = new JobStore$$ExternalSyntheticLambda13((byte) 2);
                                jobStore$$ExternalSyntheticLambda13.f$0 = softwareKeyboardController3;
                                jobStore$$ExternalSyntheticLambda13.f$1 = function1;
                                jobStore$$ExternalSyntheticLambda13.f$2 = vivoRfPromptOptionUi;
                                jobStore$$ExternalSyntheticLambda13.f$4 = z9;
                                jobStore$$ExternalSyntheticLambda13.f$3 = mutableState3;
                                VarHandle.storeStoreFence();
                                composerImpl.updateRememberedValue(jobStore$$ExternalSyntheticLambda13);
                                obj6 = jobStore$$ExternalSyntheticLambda13;
                            }
                            Function0 function0 = (Function0) obj6;
                            Modifier modifierTestTag5 = TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "ue_vivo_rf_opt_" + vivoRfPromptOptionUi.id);
                            RoundedCornerShape roundedCornerShape4 = ShapeKt.ControlShape;
                            long j8 = z9 ? ColorKt.Success : ColorKt.CanvasSurface;
                            if (z9) {
                                jColor = ColorKt.Success;
                            } else {
                                long j9 = ColorKt.Brand;
                                jColor = androidx.compose.ui.graphics.ColorKt.Color(Color.m352getRedimpl(j9), Color.m351getGreenimpl(j9), Color.m349getBlueimpl(j9), 0.32f, Color.m350getColorSpaceimpl(j9));
                            }
                            BorderStroke borderStrokeM36BorderStrokecXLIe8U4 = ImageKt.m36BorderStrokecXLIe8U(1.0f, jColor);
                            WorkflowUiKt$$ExternalSyntheticLambda218 workflowUiKt$$ExternalSyntheticLambda218 = new WorkflowUiKt$$ExternalSyntheticLambda218((byte) 4);
                            workflowUiKt$$ExternalSyntheticLambda218.f$1 = vivoRfPromptOptionUi;
                            workflowUiKt$$ExternalSyntheticLambda218.f$0 = z9;
                            VarHandle.storeStoreFence();
                            SurfaceKt.m243Surfaceo_FOJdg(function0, modifierTestTag5, false, roundedCornerShape4, j8, 0L, 0.0f, borderStrokeM36BorderStrokecXLIe8U4, null, Thread_jvmKt.rememberComposableLambda(-1310039670, workflowUiKt$$ExternalSyntheticLambda218, composerImpl), composerImpl, 0, 740);
                            softwareKeyboardController2 = softwareKeyboardController3;
                            workflowState2 = workflowState2;
                            mutableState2 = mutableState3;
                        }
                        WorkflowState workflowState3 = workflowState2;
                        MutableState mutableState4 = mutableState2;
                        SoftwareKeyboardController softwareKeyboardController4 = softwareKeyboardController2;
                        composerImpl.end(false);
                        composerImpl.end(true);
                        if (vivoRfPendingUserPrompt.allowFreeText) {
                            composerImpl.startReplaceGroup(1307204049);
                            z4 = z8;
                            boolean zChanged4 = composerImpl.changed(mutableState4) | composerImpl.changed(softwareKeyboardController4) | composerImpl.changed(function1) | composerImpl.changed(z4);
                            Object objRememberedValue4 = composerImpl.rememberedValue();
                            if (zChanged4 || objRememberedValue4 == neverEqualPolicy) {
                                obj4 = objRememberedValue4;
                                JobStore$$ExternalSyntheticLambda8 jobStore$$ExternalSyntheticLambda8 = new JobStore$$ExternalSyntheticLambda8((byte) 1);
                                jobStore$$ExternalSyntheticLambda8.f$0 = softwareKeyboardController4;
                                jobStore$$ExternalSyntheticLambda8.f$2 = function1;
                                jobStore$$ExternalSyntheticLambda8.f$1 = z4;
                                jobStore$$ExternalSyntheticLambda8.f$3 = mutableState4;
                                VarHandle.storeStoreFence();
                                composerImpl.updateRememberedValue(jobStore$$ExternalSyntheticLambda8);
                                obj4 = jobStore$$ExternalSyntheticLambda8;
                            }
                            Function0 function9 = (Function0) obj4;
                            Modifier modifierFillMaxWidth4 = SizeKt.fillMaxWidth(companion, 1.0f);
                            RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), vertical, composerImpl, 54);
                            int iHashCode8 = Long.hashCode(composerImpl.compositeKeyHashCode);
                            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope8 = composerImpl.currentCompositionLocalScope();
                            Modifier modifierMaterializeModifier8 = AbsoluteAlignment.materializeModifier(composerImpl, modifierFillMaxWidth4);
                            ComposeUiNode.Companion.getClass();
                            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$4 = ComposeUiNode.Companion.Constructor;
                            composerImpl.startReusableNode();
                            if (composerImpl.inserting) {
                                composerImpl.createNode(layoutNode$Companion$Constructor$4);
                            } else {
                                composerImpl.useNode();
                            }
                            Updater.m259setimpl(composerImpl, rowMeasurePolicy3, ComposeUiNode.Companion.SetMeasurePolicy);
                            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope8, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                            Updater.m257initimpl(composerImpl, Integer.valueOf(iHashCode8), ComposeUiNode.Companion.SetCompositeKeyHash);
                            Updater.m258reconcileimpl(composerImpl, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                            Updater.m259setimpl(composerImpl, modifierMaterializeModifier8, ComposeUiNode.Companion.SetModifier);
                            String str2 = (String) mutableState4.getValue();
                            KeyboardOptions keyboardOptions = new KeyboardOptions(0, 4, 119);
                            boolean zChanged5 = composerImpl.changed(function9);
                            Object objRememberedValue5 = composerImpl.rememberedValue();
                            Object obj7 = objRememberedValue5;
                            if (zChanged5 || objRememberedValue5 == neverEqualPolicy) {
                                SheetState$$ExternalSyntheticLambda0 sheetState$$ExternalSyntheticLambda0 = new SheetState$$ExternalSyntheticLambda0((byte) 6);
                                sheetState$$ExternalSyntheticLambda0.f$0 = function9;
                                VarHandle.storeStoreFence();
                                composerImpl.updateRememberedValue(sheetState$$ExternalSyntheticLambda0);
                                obj7 = sheetState$$ExternalSyntheticLambda0;
                            }
                            KeyboardActions keyboardActions = new KeyboardActions(null, (Function1) obj7, 31);
                            Modifier modifierTestTag6 = TestTagKt.testTag(new LayoutWeightElement(1.0f, true), "ue_vivo_rf_chat_input");
                            boolean zChanged6 = composerImpl.changed(mutableState4);
                            Object objRememberedValue6 = composerImpl.rememberedValue();
                            Object obj8 = objRememberedValue6;
                            if (zChanged6 || objRememberedValue6 == neverEqualPolicy) {
                                WorkflowUiKt$$ExternalSyntheticLambda94 workflowUiKt$$ExternalSyntheticLambda94 = new WorkflowUiKt$$ExternalSyntheticLambda94((byte) 18);
                                workflowUiKt$$ExternalSyntheticLambda94.f$0 = mutableState4;
                                VarHandle.storeStoreFence();
                                composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda94);
                                obj8 = workflowUiKt$$ExternalSyntheticLambda94;
                            }
                            WorkflowUiKt$$ExternalSyntheticLambda72 workflowUiKt$$ExternalSyntheticLambda72 = new WorkflowUiKt$$ExternalSyntheticLambda72((byte) 3);
                            workflowUiKt$$ExternalSyntheticLambda72.f$0 = z4;
                            VarHandle.storeStoreFence();
                            ButtonKt.OutlinedTextField(str2, (Function1) obj8, modifierTestTag6, false, null, null, Thread_jvmKt.rememberComposableLambda(1676896137, workflowUiKt$$ExternalSyntheticLambda72, composerImpl), null, null, keyboardOptions, keyboardActions, true, 0, 0, null, null, composerImpl, 12582912, 12779520, 8159096);
                            boolean z10 = !StringsKt.isBlank((String) mutableState4.getValue());
                            RoundedCornerShape roundedCornerShape5 = ShapeKt.ControlShape;
                            long j10 = !StringsKt.isBlank((String) mutableState4.getValue()) ? ColorKt.Brand : ColorKt.Separator;
                            Modifier modifierTestTag7 = TestTagKt.testTag(companion, "ue_vivo_rf_chat_send_btn");
                            boolean zChanged7 = composerImpl.changed(function9);
                            Object objRememberedValue7 = composerImpl.rememberedValue();
                            Object obj9 = objRememberedValue7;
                            if (zChanged7 || objRememberedValue7 == neverEqualPolicy) {
                                WorkflowUiKt$$ExternalSyntheticLambda26 workflowUiKt$$ExternalSyntheticLambda26 = new WorkflowUiKt$$ExternalSyntheticLambda26((byte) 13);
                                workflowUiKt$$ExternalSyntheticLambda26.f$0 = function9;
                                VarHandle.storeStoreFence();
                                composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda26);
                                obj9 = workflowUiKt$$ExternalSyntheticLambda26;
                            }
                            WorkflowUiKt$$ExternalSyntheticLambda45 workflowUiKt$$ExternalSyntheticLambda45 = new WorkflowUiKt$$ExternalSyntheticLambda45((byte) 5);
                            workflowUiKt$$ExternalSyntheticLambda45.f$0 = mutableState4;
                            VarHandle.storeStoreFence();
                            SurfaceKt.m243Surfaceo_FOJdg((Function0) obj9, modifierTestTag7, z10, roundedCornerShape5, j10, 0L, 0.0f, null, null, Thread_jvmKt.rememberComposableLambda(904651959, workflowUiKt$$ExternalSyntheticLambda45, composerImpl), composerImpl, 48, 992);
                            composerImpl.end(true);
                            z5 = false;
                        } else {
                            z4 = z8;
                            z5 = false;
                            composerImpl.startReplaceGroup(1134309454);
                        }
                        composerImpl.end(z5);
                        int iCoerceIn = UnsignedKt.coerceIn(vivoRfPendingUserPrompt.idleAutoCommitSec, 30, 900);
                        Object[] objArr = {str, Boolean.valueOf(z4)};
                        boolean zChangedInstance = composerImpl.changedInstance(workflowState3) | composerImpl.changed(iCoerceIn);
                        Object objRememberedValue8 = composerImpl.rememberedValue();
                        Object obj10 = objRememberedValue8;
                        if (zChangedInstance || objRememberedValue8 == neverEqualPolicy) {
                            WorkflowUiKt$$ExternalSyntheticLambda29 workflowUiKt$$ExternalSyntheticLambda29 = new WorkflowUiKt$$ExternalSyntheticLambda29((byte) 2);
                            workflowUiKt$$ExternalSyntheticLambda29.f$0 = workflowState3;
                            workflowUiKt$$ExternalSyntheticLambda29.f$1 = iCoerceIn;
                            VarHandle.storeStoreFence();
                            composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda29);
                            obj10 = workflowUiKt$$ExternalSyntheticLambda29;
                        }
                        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) androidx.compose.ui.geometry.SizeKt.rememberSaveable(objArr, (Function0) obj10, composerImpl, 0);
                        Boolean boolValueOf = Boolean.valueOf(z4);
                        Integer numValueOf2 = Integer.valueOf(workflowState3.vivoRfVerifyRemainingSec);
                        boolean zChangedInstance2 = composerImpl.changedInstance(workflowState3) | composerImpl.changed(parcelableSnapshotMutableIntState);
                        Object objRememberedValue9 = composerImpl.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue9 == neverEqualPolicy) {
                            objRememberedValue9 = new ShellBroker$connect$3$2(workflowState3, parcelableSnapshotMutableIntState, (Continuation) null, (byte) 7);
                            composerImpl.updateRememberedValue(objRememberedValue9);
                        }
                        Updater.LaunchedEffect(str, boolValueOf, numValueOf2, (Function2) objRememberedValue9, composerImpl);
                        int intValue = workflowState3.vivoRfVerifyRemainingSec;
                        if (intValue <= 0) {
                            intValue = parcelableSnapshotMutableIntState.getIntValue();
                        }
                        if (intValue > 0) {
                            composerImpl.startReplaceGroup(1311389390);
                            TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_vivo_rf_chat_autocommit_fmt, new Object[]{StringsKt.padStart(String.valueOf(intValue / 60)) + ":" + StringsKt.padStart(String.valueOf(intValue % 60))}, composerImpl), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).labelSmall.merge(WorkflowUiKt.Tabular), composerImpl, 384, 0, 131066);
                            z3 = false;
                        } else {
                            z3 = false;
                            composerImpl.startReplaceGroup(1134309454);
                        }
                        composerImpl.end(z3);
                    } else {
                        z3 = false;
                        composerImpl.startReplaceGroup(1134309454);
                    }
                    composerImpl.end(z3);
                    composerImpl.end(true);
                } else {
                    composerImpl3.skipToGroupEnd();
                }
                break;
        }
        return unit;
    }
}
