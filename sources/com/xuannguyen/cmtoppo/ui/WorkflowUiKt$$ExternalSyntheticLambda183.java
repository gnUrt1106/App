package com.xuannguyen.cmtoppo.ui;

import android.content.Context;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.Recomposer$$ExternalSyntheticLambda4;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.MainViewModel;
import com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda31;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.VivoRfChatBubble;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda183 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ Object f$4;
    public /* synthetic */ Object f$5;
    public /* synthetic */ boolean f$6;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda183(byte b) {
        this.$r8$classId = b;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x052c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0567  */
    /* JADX WARN: Code duplicated, block: B:108:0x056b  */
    /* JADX WARN: Code duplicated, block: B:112:0x058a  */
    /* JADX WARN: Code duplicated, block: B:114:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:116:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:119:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:120:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:123:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:125:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:127:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:128:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:132:0x063f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r26v7, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r26v9, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r28v2, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r31v2, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r31v3, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r35v3, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r59v2, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r59v3, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r59v4, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r59v5, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r5v11, types: [androidx.compose.runtime.Composer, androidx.compose.runtime.ComposerImpl] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r6v36, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v39, types: [com.xuannguyen.cmtoppo.ui.UeWorkflowUiKt$$ExternalSyntheticLambda242, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        RoundedCornerShape roundedCornerShape;
        boolean z;
        boolean z2;
        Function1 function1;
        String str;
        float f;
        ?? r5;
        Object obj3;
        boolean z3;
        boolean z4;
        boolean zAreEqual;
        Arrangement$End$1 arrangement$End$1;
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1;
        long j;
        BorderStroke borderStrokeM36BorderStrokecXLIe8U;
        Object obj4;
        Function1 function2;
        boolean z5;
        boolean z6;
        Object obj5;
        boolean z7;
        boolean z8;
        Object obj6;
        boolean z9;
        Object obj7;
        byte b = this.$r8$classId;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Journey journey = (Journey) this.f$1;
                WorkflowState workflowState = (WorkflowState) this.f$2;
                Function1 function3 = this.f$3;
                Function1 function4 = (Function1) this.f$4;
                RepairStepSlice repairStepSlice = (RepairStepSlice) this.f$5;
                boolean z10 = this.f$6;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else if (KitKt.shouldShowUnifiedUeRepairCenter(journey, workflowState, false)) {
                    composerImpl.startReplaceGroup(-1608001280);
                    KitKt.LiveRepairTrackerCard(workflowState, function3, function4, false, null, false, composerImpl, 3072, 48);
                    composerImpl.end(false);
                } else {
                    composerImpl.startReplaceGroup(-1607857254);
                    WorkflowUiKt.ErrorSummary(repairStepSlice, workflowState, function3, z10, false, composerImpl, 24576);
                    composerImpl.end(false);
                }
                return unit;
            case 1:
                Function0 function0 = (Function0) this.f$1;
                boolean z11 = this.f$6;
                String str2 = (String) this.f$2;
                Function1 function5 = this.f$3;
                Integer num = (Integer) this.f$4;
                Function0 function6 = (Function0) this.f$5;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion, 14.0f, 10.0f);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, composerImpl2, 0);
                    int iHashCode = Long.hashCode(composerImpl2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl2, modifierM119paddingVpY3zN4);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$2);
                    } else {
                        composerImpl2.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl2, numValueOf, composeUiNode$Companion$SetModifier$3);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$4);
                    Modifier modifierM120paddingVpY3zN4$default = OffsetKt.m120paddingVpY3zN4$default(ImageKt.m44clickableoSLSa3U$default(SizeKt.m128heightInVpY3zN4$default(SizeKt.fillMaxWidth(companion, 1.0f), 48.0f, 0.0f, 2), false, null, Role.m528boximpl(0), function0, 11), 0.0f, 4.0f, 1);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.SpaceBetween, Alignment.Companion.CenterVertically, composerImpl2, 54);
                    int iHashCode2 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierM120paddingVpY3zN4$default);
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$2);
                    } else {
                        composerImpl2.useNode();
                    }
                    Updater.m259setimpl(composerImpl2, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl2, composeUiNode$Companion$SetModifier$3, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
                    String strStringResource = DpKt.stringResource(R.string.remote_lab_advanced_options, composerImpl2);
                    TextStyle textStyle = ((Typography) composerImpl2.consume(TypographyKt.LocalTypography)).labelMedium;
                    long j2 = ColorKt.Muted;
                    TextKt.m246TextNvy7gAk(strStringResource, null, j2, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, textStyle, composerImpl2, 384, 24576, 114682);
                    IconKt.m225Iconww6aTOc(z11 ? androidx.compose.ui.geometry.SizeKt.getExpandLess() : RectKt.getExpandMore(), null, SizeKt.m132size3ABfNKs(companion, 18.0f), j2, composerImpl2, 3504, 0);
                    composerImpl2.end(true);
                    WorkflowUiKt$$ExternalSyntheticLambda54 workflowUiKt$$ExternalSyntheticLambda54 = new WorkflowUiKt$$ExternalSyntheticLambda54((byte) 3);
                    workflowUiKt$$ExternalSyntheticLambda54.f$1 = str2;
                    workflowUiKt$$ExternalSyntheticLambda54.f$2 = function5;
                    workflowUiKt$$ExternalSyntheticLambda54.f$0 = num;
                    workflowUiKt$$ExternalSyntheticLambda54.f$3 = function6;
                    VarHandle.storeStoreFence();
                    AnimatedContentKt.AnimatedVisibility(z11, null, null, null, null, Thread_jvmKt.rememberComposableLambda(-45379963, workflowUiKt$$ExternalSyntheticLambda54, composerImpl2), composerImpl2, 1572870, 30);
                    composerImpl2.end(true);
                } else {
                    composerImpl2.skipToGroupEnd();
                }
                return unit;
            default:
                boolean z12 = this.f$6;
                String str3 = (String) this.f$1;
                WorkflowState workflowState2 = (WorkflowState) this.f$2;
                Function1 function7 = this.f$3;
                String str4 = (String) this.f$4;
                Context context = (Context) this.f$5;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                BiasAlignment.Vertical vertical = Alignment.Companion.Top;
                BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (!composerImpl3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    composerImpl3.skipToGroupEnd();
                    return unit;
                }
                Modifier modifierM119paddingVpY3zN5 = OffsetKt.m119paddingVpY3zN4(companion, 16.0f, 14.0f);
                ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), horizontal, composerImpl3, 6);
                int iHashCode3 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl3.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierM119paddingVpY3zN5);
                ComposeUiNode.Companion.getClass();
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$3 = ComposeUiNode.Companion.Constructor;
                composerImpl3.startReusableNode();
                if (composerImpl3.inserting) {
                    composerImpl3.createNode(layoutNode$Companion$Constructor$3);
                } else {
                    composerImpl3.useNode();
                }
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$5 = ComposeUiNode.Companion.SetMeasurePolicy;
                Updater.m259setimpl(composerImpl3, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$5);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$6 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$6);
                Integer numValueOf2 = Integer.valueOf(iHashCode3);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$7 = ComposeUiNode.Companion.SetCompositeKeyHash;
                Updater.m257initimpl(composerImpl3, numValueOf2, composeUiNode$Companion$SetModifier$7);
                OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$2 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                Updater.m258reconcileimpl(composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$2);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$8 = ComposeUiNode.Companion.SetModifier;
                Updater.m259setimpl(composerImpl3, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$8);
                RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(11.0f), vertical, composerImpl3, 54);
                int iHashCode4 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl3.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl3, companion);
                composerImpl3.startReusableNode();
                BiasAlignment.Vertical vertical2 = vertical;
                if (composerImpl3.inserting) {
                    composerImpl3.createNode(layoutNode$Companion$Constructor$3);
                } else {
                    composerImpl3.useNode();
                }
                Updater.m259setimpl(composerImpl3, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$5);
                Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$6);
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode4, composerImpl3, composeUiNode$Companion$SetModifier$7, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$2);
                Updater.m259setimpl(composerImpl3, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$8);
                Modifier modifierM132size3ABfNKs = SizeKt.m132size3ABfNKs(companion, 32.0f);
                long j3 = z12 ? ColorKt.WarningContainer : ColorKt.SuccessContainer;
                RoundedCornerShape roundedCornerShape2 = ShapeKt.ControlShape;
                Modifier modifierM38backgroundbw27NRU = ImageKt.m38backgroundbw27NRU(modifierM132size3ABfNKs, j3, roundedCornerShape2);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                int iHashCode5 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = composerImpl3.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier5 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierM38backgroundbw27NRU);
                composerImpl3.startReusableNode();
                if (composerImpl3.inserting) {
                    composerImpl3.createNode(layoutNode$Companion$Constructor$3);
                } else {
                    composerImpl3.useNode();
                }
                Updater.m259setimpl(composerImpl3, measurePolicyMaybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$5);
                Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, composeUiNode$Companion$SetModifier$6);
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode5, composerImpl3, composeUiNode$Companion$SetModifier$7, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$2);
                Updater.m259setimpl(composerImpl3, modifierMaterializeModifier5, composeUiNode$Companion$SetModifier$8);
                IconKt.m225Iconww6aTOc(z12 ? MathKt.getErrorOutline() : MathKt.getCheckCircle(), null, SizeKt.m132size3ABfNKs(companion, 18.0f), z12 ? ColorKt.Warning : ColorKt.Success, composerImpl3, 432, 0);
                composerImpl3.end(true);
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
                BiasAlignment.Horizontal horizontal2 = horizontal;
                ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(4.0f), horizontal2, composerImpl3, 6);
                int iHashCode6 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope6 = composerImpl3.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier6 = AbsoluteAlignment.materializeModifier(composerImpl3, layoutWeightElement);
                composerImpl3.startReusableNode();
                if (composerImpl3.inserting) {
                    composerImpl3.createNode(layoutNode$Companion$Constructor$3);
                } else {
                    composerImpl3.useNode();
                }
                Updater.m259setimpl(composerImpl3, columnMeasurePolicy3, composeUiNode$Companion$SetModifier$5);
                Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope6, composeUiNode$Companion$SetModifier$6);
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode6, composerImpl3, composeUiNode$Companion$SetModifier$7, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$2);
                Updater.m259setimpl(composerImpl3, modifierMaterializeModifier6, composeUiNode$Companion$SetModifier$8);
                String strStringResource2 = DpKt.stringResource(R.string.ue_vivo_rf_ai_summary_title, composerImpl3);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                TextStyle textStyle2 = ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).titleSmall;
                FontWeight fontWeight = FontWeight.Bold;
                long j4 = ColorKt.Ink;
                TextKt.m246TextNvy7gAk(strStringResource2, null, j4, 0L, fontWeight, null, 0L, null, 0L, 0, false, 0, 0, textStyle2, composerImpl3, 1573248, 0, 131002);
                TextKt.m246TextNvy7gAk(str4, null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl3, 384, 0, 131066);
                boolean z13 = workflowState2.vivoRfTelemetryDegraded;
                List<VivoRfChatBubble> list = workflowState2.vivoRfChatMessages;
                boolean z14 = workflowState2.vivoRfFollowUpBusy;
                if (z13) {
                    composerImpl3.startReplaceGroup(788703672);
                    SurfaceKt.m242SurfaceT9BRK9s(OffsetKt.m122paddingqDBjuR0$default(SizeKt.fillMaxWidth(companion, 1.0f), 0.0f, 4.0f, 0.0f, 0.0f, 13), roundedCornerShape2, ColorKt.WarningContainer, 0L, 0.0f, null, KitKt.lambda$1333462184, composerImpl3, 12583302, 120);
                    roundedCornerShape = roundedCornerShape2;
                    z = false;
                } else {
                    roundedCornerShape = roundedCornerShape2;
                    z = false;
                    composerImpl3.startReplaceGroup(606542340);
                }
                composerImpl3.end(z);
                if (!z12 || str3.length() <= 0) {
                    z2 = false;
                    composerImpl3.startReplaceGroup(606542340);
                } else {
                    composerImpl3.startReplaceGroup(789398971);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_vivo_rf_diag_code_fmt, new Object[]{str3}, composerImpl3), null, j4, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).labelSmall.merge(WorkflowUiKt.Tabular), composerImpl3, 384, 0, 131066);
                    z2 = false;
                }
                composerImpl3.end(z2);
                composerImpl3.end(true);
                composerImpl3.end(true);
                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                if (z12) {
                    f = 8.0f;
                    composerImpl3.startReplaceGroup(355256779);
                    ColumnMeasurePolicy columnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), horizontal2, composerImpl3, 6);
                    int iHashCode7 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope7 = composerImpl3.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier7 = AbsoluteAlignment.materializeModifier(composerImpl3, companion);
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$3);
                    } else {
                        composerImpl3.useNode();
                    }
                    Updater.m259setimpl(composerImpl3, columnMeasurePolicy4, composeUiNode$Companion$SetModifier$5);
                    Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope7, composeUiNode$Companion$SetModifier$6);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode7, composerImpl3, composeUiNode$Companion$SetModifier$7, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$2);
                    Updater.m259setimpl(composerImpl3, modifierMaterializeModifier7, composeUiNode$Companion$SetModifier$8);
                    if (str3.length() > 0) {
                        composerImpl3.startReplaceGroup(-1363051611);
                        str = str3;
                        boolean zChangedInstance = composerImpl3.changedInstance(context) | composerImpl3.changed(str);
                        Object objRememberedValue = composerImpl3.rememberedValue();
                        if (zChangedInstance || objRememberedValue == neverEqualPolicy) {
                            obj7 = objRememberedValue;
                            UeWorkflowUiKt$$ExternalSyntheticLambda340 ueWorkflowUiKt$$ExternalSyntheticLambda340 = new UeWorkflowUiKt$$ExternalSyntheticLambda340((byte) 1);
                            ueWorkflowUiKt$$ExternalSyntheticLambda340.f$0 = context;
                            ueWorkflowUiKt$$ExternalSyntheticLambda340.f$1 = str;
                            VarHandle.storeStoreFence();
                            composerImpl3.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda340);
                            obj7 = ueWorkflowUiKt$$ExternalSyntheticLambda340;
                        }
                        SurfaceKt.m243Surfaceo_FOJdg((Function0) obj7, TestTagKt.testTag(SizeKt.m128heightInVpY3zN4$default(SizeKt.fillMaxWidth(companion, 1.0f), 48.0f, 0.0f, 2), "ue_vivo_rf_copy_diag_id"), false, roundedCornerShape, ColorKt.Canvas, 0L, 0.0f, ImageKt.m36BorderStrokecXLIe8U(1.0f, ColorKt.Separator), null, KitKt.lambda$1783068129, composerImpl3, 100687920, 740);
                        z9 = false;
                    } else {
                        str = str3;
                        z9 = false;
                        composerImpl3.startReplaceGroup(-1546423493);
                    }
                    composerImpl3.end(z9);
                    function1 = function7;
                    boolean zChanged = composerImpl3.changed(function1);
                    Object objRememberedValue2 = composerImpl3.rememberedValue();
                    Object obj8 = objRememberedValue2;
                    if (zChanged || objRememberedValue2 == neverEqualPolicy) {
                        UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda8 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 16);
                        ueWorkflowUiKt$$ExternalSyntheticLambda8.f$0 = function1;
                        VarHandle.storeStoreFence();
                        composerImpl3.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda8);
                        obj8 = ueWorkflowUiKt$$ExternalSyntheticLambda8;
                    }
                    SurfaceKt.m243Surfaceo_FOJdg((Function0) obj8, TestTagKt.testTag(SizeKt.m128heightInVpY3zN4$default(SizeKt.fillMaxWidth(companion, 1.0f), 48.0f, 0.0f, 2), "ue_vivo_rf_open_remote_lab"), false, roundedCornerShape, ColorKt.Brand, 0L, 0.0f, null, null, KitKt.f36lambda$1260114468, composerImpl3, 24624, 996);
                    ComposerImpl composerImpl4 = composerImpl3;
                    composerImpl4.end(true);
                    composerImpl4.end(false);
                    r5 = composerImpl4;
                } else {
                    function1 = function7;
                    str = str3;
                    f = 8.0f;
                    composerImpl3.startReplaceGroup(171973898);
                    composerImpl3.end(false);
                    r5 = composerImpl3;
                }
                boolean zM727m = ErrorCode$EnumUnboxingLocalUtility.m727m("^[0-9a-f]{12}$", str, str);
                if (list.size() >= 2 || z14) {
                    r5.startReplaceGroup(358099758);
                    Object[] objArr = {str};
                    boolean zChangedInstance2 = r5.changedInstance(workflowState2);
                    Object objRememberedValue3 = r5.rememberedValue();
                    Object obj9 = objRememberedValue3;
                    if (zChangedInstance2 || objRememberedValue3 == neverEqualPolicy) {
                        WorkflowUiKt$$ExternalSyntheticLambda8 workflowUiKt$$ExternalSyntheticLambda8 = new WorkflowUiKt$$ExternalSyntheticLambda8((byte) 2);
                        workflowUiKt$$ExternalSyntheticLambda8.f$0 = workflowState2;
                        VarHandle.storeStoreFence();
                        r5.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda8);
                        obj9 = workflowUiKt$$ExternalSyntheticLambda8;
                    }
                    MutableState mutableState = (MutableState) androidx.compose.ui.geometry.SizeKt.rememberSaveable(objArr, (Function0) obj9, (Composer) r5, 0);
                    Integer numValueOf3 = Integer.valueOf(list.size());
                    Boolean boolValueOf = Boolean.valueOf(z14);
                    boolean zChangedInstance3 = r5.changedInstance(workflowState2) | r5.changed(mutableState);
                    Object objRememberedValue4 = r5.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue4 == neverEqualPolicy) {
                        objRememberedValue4 = new MainViewModel.C00553(workflowState2, mutableState, null, (byte) 13);
                        r5.updateRememberedValue(objRememberedValue4);
                    }
                    Updater.LaunchedEffect(numValueOf3, boolValueOf, (Function2) objRememberedValue4, r5);
                    ColumnMeasurePolicy columnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(6.0f), horizontal2, r5, 6);
                    int iHashCode8 = Long.hashCode(r5.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope8 = r5.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier8 = AbsoluteAlignment.materializeModifier(r5, companion);
                    r5.startReusableNode();
                    if (r5.inserting) {
                        r5.createNode(layoutNode$Companion$Constructor$3);
                    } else {
                        r5.useNode();
                    }
                    Updater.m259setimpl(r5, columnMeasurePolicy5, composeUiNode$Companion$SetModifier$5);
                    Updater.m259setimpl(r5, persistentCompositionLocalHashMapCurrentCompositionLocalScope8, composeUiNode$Companion$SetModifier$6);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode8, (ComposerImpl) r5, composeUiNode$Companion$SetModifier$7, (ComposerImpl) r5, ownerSnapshotObserver$onCommitAffectingLayout$2);
                    Updater.m259setimpl(r5, modifierMaterializeModifier8, composeUiNode$Companion$SetModifier$8);
                    String strStringResource3 = DpKt.stringResource(((Boolean) mutableState.getValue()).booleanValue() ? R.string.ue_vivo_rf_history_hide_btn : R.string.ue_vivo_rf_history_show_btn_fmt, new Object[]{Integer.valueOf(list.size())}, r5);
                    TextStyle textStyle3 = ((Typography) r5.consume(staticProvidableCompositionLocal)).labelMedium;
                    FontWeight fontWeight2 = FontWeight.SemiBold;
                    long j5 = ColorKt.Brand;
                    Modifier modifierTestTag = TestTagKt.testTag(companion, "ue_vivo_rf_history_toggle");
                    Role roleM528boximpl = Role.m528boximpl(0);
                    boolean zChanged2 = r5.changed(mutableState);
                    Object objRememberedValue5 = r5.rememberedValue();
                    if (zChanged2) {
                        obj3 = neverEqualPolicy;
                    } else {
                        obj3 = neverEqualPolicy;
                        if (objRememberedValue5 == obj3) {
                        }
                        obj = objRememberedValue5;
                        TextKt.m246TextNvy7gAk(strStringResource3, SizeKt.wrapContentHeight$default(SizeKt.m128heightInVpY3zN4$default(ImageKt.m44clickableoSLSa3U$default(modifierTestTag, false, null, roleM528boximpl, (Function0) obj, 11), 48.0f, 0.0f, 2)), j5, 0L, fontWeight2, null, 0L, null, 0L, 0, false, 0, 0, textStyle3, r5, 1573248, 0, 131000);
                        if (((Boolean) mutableState.getValue()).booleanValue()) {
                            r5.startReplaceGroup(-29904549);
                            Modifier modifierScroll$default = ImageKt.scroll$default(SizeKt.m128heightInVpY3zN4$default(SizeKt.fillMaxWidth(companion, 1.0f), 0.0f, 260.0f, 1), ImageKt.rememberScrollState(r5), true);
                            ColumnMeasurePolicy columnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(6.0f), horizontal2, r5, 6);
                            int iHashCode9 = Long.hashCode(r5.compositeKeyHashCode);
                            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope9 = r5.currentCompositionLocalScope();
                            Modifier modifierMaterializeModifier9 = AbsoluteAlignment.materializeModifier(r5, modifierScroll$default);
                            r5.startReusableNode();
                            if (r5.inserting) {
                                r5.createNode(layoutNode$Companion$Constructor$3);
                            } else {
                                r5.useNode();
                            }
                            Updater.m259setimpl(r5, columnMeasurePolicy6, composeUiNode$Companion$SetModifier$5);
                            Updater.m259setimpl(r5, persistentCompositionLocalHashMapCurrentCompositionLocalScope9, composeUiNode$Companion$SetModifier$6);
                            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode9, (ComposerImpl) r5, composeUiNode$Companion$SetModifier$7, (ComposerImpl) r5, ownerSnapshotObserver$onCommitAffectingLayout$2);
                            Updater.m259setimpl(r5, modifierMaterializeModifier9, composeUiNode$Companion$SetModifier$8);
                            r5.startReplaceGroup(-2077115152);
                            for (VivoRfChatBubble vivoRfChatBubble : list) {
                                zAreEqual = Intrinsics.areEqual(vivoRfChatBubble.role, "user");
                                Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                if (zAreEqual) {
                                    arrangement$End$1 = OffsetKt.f7End;
                                } else {
                                    arrangement$End$1 = OffsetKt.f10Start;
                                }
                                BiasAlignment.Vertical vertical3 = vertical2;
                                RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement$End$1, vertical3, r5, 0);
                                int iHashCode10 = Long.hashCode(r5.compositeKeyHashCode);
                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope10 = r5.currentCompositionLocalScope();
                                Modifier modifierMaterializeModifier10 = AbsoluteAlignment.materializeModifier(r5, modifierFillMaxWidth);
                                ComposeUiNode.Companion.getClass();
                                layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                r5.startReusableNode();
                                if (r5.inserting) {
                                    r5.createNode(layoutNode$Companion$Constructor$1);
                                } else {
                                    r5.useNode();
                                }
                                Updater.m259setimpl(r5, rowMeasurePolicy3, ComposeUiNode.Companion.SetMeasurePolicy);
                                Updater.m259setimpl(r5, persistentCompositionLocalHashMapCurrentCompositionLocalScope10, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                Updater.m257initimpl(r5, Integer.valueOf(iHashCode10), ComposeUiNode.Companion.SetCompositeKeyHash);
                                Updater.m258reconcileimpl(r5, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                                Updater.m259setimpl(r5, modifierMaterializeModifier10, ComposeUiNode.Companion.SetModifier);
                                RoundedCornerShape roundedCornerShape3 = ShapeKt.ControlShape;
                                if (zAreEqual) {
                                    j = ColorKt.Brand;
                                } else {
                                    j = ColorKt.Canvas;
                                }
                                long j6 = j;
                                if (zAreEqual) {
                                    borderStrokeM36BorderStrokecXLIe8U = null;
                                } else {
                                    borderStrokeM36BorderStrokecXLIe8U = ImageKt.m36BorderStrokecXLIe8U(1.0f, ColorKt.Separator);
                                }
                                UeWorkflowUiKt$$ExternalSyntheticLambda6 ueWorkflowUiKt$$ExternalSyntheticLambda6 = new UeWorkflowUiKt$$ExternalSyntheticLambda6((byte) 1);
                                ueWorkflowUiKt$$ExternalSyntheticLambda6.f$0 = vivoRfChatBubble;
                                ueWorkflowUiKt$$ExternalSyntheticLambda6.f$1 = zAreEqual;
                                VarHandle.storeStoreFence();
                                SurfaceKt.m242SurfaceT9BRK9s(null, roundedCornerShape3, j6, 0L, 0.0f, borderStrokeM36BorderStrokecXLIe8U, Thread_jvmKt.rememberComposableLambda(840292923, ueWorkflowUiKt$$ExternalSyntheticLambda6, r5), r5, 12582912, 57);
                                r5.end(true);
                                vertical2 = vertical3;
                            }
                            z3 = true;
                            z4 = false;
                            r5.end(false);
                            r5.end(true);
                        } else {
                            z3 = true;
                            z4 = false;
                            r5.startReplaceGroup(-217202798);
                        }
                        r5.end(z4);
                        r5.end(z3);
                        r5.end(z4);
                    }
                    obj = objRememberedValue5;
                    WorkflowUiKt$$ExternalSyntheticLambda33 workflowUiKt$$ExternalSyntheticLambda33 = new WorkflowUiKt$$ExternalSyntheticLambda33((byte) 8);
                    workflowUiKt$$ExternalSyntheticLambda33.f$0 = mutableState;
                    VarHandle.storeStoreFence();
                    r5.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda33);
                    Object obj10 = workflowUiKt$$ExternalSyntheticLambda33;
                    obj10 = objRememberedValue5;
                    TextKt.m246TextNvy7gAk(strStringResource3, SizeKt.wrapContentHeight$default(SizeKt.m128heightInVpY3zN4$default(ImageKt.m44clickableoSLSa3U$default(modifierTestTag, false, null, roleM528boximpl, (Function0) obj10, 11), 48.0f, 0.0f, 2)), j5, 0L, fontWeight2, null, 0L, null, 0L, 0, false, 0, 0, textStyle3, r5, 1573248, 0, 131000);
                    if (((Boolean) mutableState.getValue()).booleanValue()) {
                        r5.startReplaceGroup(-29904549);
                        Modifier modifierScroll$default2 = ImageKt.scroll$default(SizeKt.m128heightInVpY3zN4$default(SizeKt.fillMaxWidth(companion, 1.0f), 0.0f, 260.0f, 1), ImageKt.rememberScrollState(r5), true);
                        ColumnMeasurePolicy columnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(6.0f), horizontal2, r5, 6);
                        int iHashCode11 = Long.hashCode(r5.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope11 = r5.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier11 = AbsoluteAlignment.materializeModifier(r5, modifierScroll$default2);
                        r5.startReusableNode();
                        if (r5.inserting) {
                            r5.createNode(layoutNode$Companion$Constructor$3);
                        } else {
                            r5.useNode();
                        }
                        Updater.m259setimpl(r5, columnMeasurePolicy7, composeUiNode$Companion$SetModifier$5);
                        Updater.m259setimpl(r5, persistentCompositionLocalHashMapCurrentCompositionLocalScope11, composeUiNode$Companion$SetModifier$6);
                        ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode11, (ComposerImpl) r5, composeUiNode$Companion$SetModifier$7, (ComposerImpl) r5, ownerSnapshotObserver$onCommitAffectingLayout$2);
                        Updater.m259setimpl(r5, modifierMaterializeModifier11, composeUiNode$Companion$SetModifier$8);
                        r5.startReplaceGroup(-2077115152);
                        while (r0.hasNext()) {
                            zAreEqual = Intrinsics.areEqual(vivoRfChatBubble.role, "user");
                            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                            if (zAreEqual) {
                                arrangement$End$1 = OffsetKt.f7End;
                            } else {
                                arrangement$End$1 = OffsetKt.f10Start;
                            }
                            BiasAlignment.Vertical vertical4 = vertical2;
                            RowMeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(arrangement$End$1, vertical4, r5, 0);
                            int iHashCode12 = Long.hashCode(r5.compositeKeyHashCode);
                            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope12 = r5.currentCompositionLocalScope();
                            Modifier modifierMaterializeModifier12 = AbsoluteAlignment.materializeModifier(r5, modifierFillMaxWidth2);
                            ComposeUiNode.Companion.getClass();
                            layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                            r5.startReusableNode();
                            if (r5.inserting) {
                                r5.createNode(layoutNode$Companion$Constructor$1);
                            } else {
                                r5.useNode();
                            }
                            Updater.m259setimpl(r5, rowMeasurePolicy4, ComposeUiNode.Companion.SetMeasurePolicy);
                            Updater.m259setimpl(r5, persistentCompositionLocalHashMapCurrentCompositionLocalScope12, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                            Updater.m257initimpl(r5, Integer.valueOf(iHashCode12), ComposeUiNode.Companion.SetCompositeKeyHash);
                            Updater.m258reconcileimpl(r5, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                            Updater.m259setimpl(r5, modifierMaterializeModifier12, ComposeUiNode.Companion.SetModifier);
                            RoundedCornerShape roundedCornerShape4 = ShapeKt.ControlShape;
                            if (zAreEqual) {
                                j = ColorKt.Brand;
                            } else {
                                j = ColorKt.Canvas;
                            }
                            long j7 = j;
                            if (zAreEqual) {
                                borderStrokeM36BorderStrokecXLIe8U = null;
                            } else {
                                borderStrokeM36BorderStrokecXLIe8U = ImageKt.m36BorderStrokecXLIe8U(1.0f, ColorKt.Separator);
                            }
                            UeWorkflowUiKt$$ExternalSyntheticLambda6 ueWorkflowUiKt$$ExternalSyntheticLambda7 = new UeWorkflowUiKt$$ExternalSyntheticLambda6((byte) 1);
                            ueWorkflowUiKt$$ExternalSyntheticLambda7.f$0 = vivoRfChatBubble;
                            ueWorkflowUiKt$$ExternalSyntheticLambda7.f$1 = zAreEqual;
                            VarHandle.storeStoreFence();
                            SurfaceKt.m242SurfaceT9BRK9s(null, roundedCornerShape4, j7, 0L, 0.0f, borderStrokeM36BorderStrokecXLIe8U, Thread_jvmKt.rememberComposableLambda(840292923, ueWorkflowUiKt$$ExternalSyntheticLambda7, r5), r5, 12582912, 57);
                            r5.end(true);
                            vertical2 = vertical4;
                        }
                        z3 = true;
                        z4 = false;
                        r5.end(false);
                        r5.end(true);
                    } else {
                        z3 = true;
                        z4 = false;
                        r5.startReplaceGroup(-217202798);
                    }
                    r5.end(z4);
                    r5.end(z3);
                    r5.end(z4);
                } else {
                    r5.startReplaceGroup(171973898);
                    r5.end(false);
                    function1 = function1;
                    horizontal2 = horizontal2;
                    obj3 = neverEqualPolicy;
                }
                if (workflowState2.vivoRfCanFollowUp && zM727m) {
                    r5.startReplaceGroup(361093986);
                    Object[] objArr2 = {str};
                    Object objRememberedValue6 = r5.rememberedValue();
                    if (objRememberedValue6 == obj3) {
                        objRememberedValue6 = new WorkflowUiKt$$ExternalSyntheticLambda0((byte) 9);
                        r5.updateRememberedValue(objRememberedValue6);
                    }
                    MutableState mutableState2 = (MutableState) androidx.compose.ui.geometry.SizeKt.rememberSaveable(objArr2, (Function0) objRememberedValue6, (Composer) r5, 48);
                    SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) r5.consume(CompositionLocalsKt.LocalSoftwareKeyboardController);
                    Function1 function8 = function1;
                    boolean zChangedInstance4 = r5.changedInstance(workflowState2) | r5.changed(softwareKeyboardController) | r5.changed(mutableState2) | r5.changed(function8);
                    Object objRememberedValue7 = r5.rememberedValue();
                    Object obj11 = objRememberedValue7;
                    if (zChangedInstance4 || objRememberedValue7 == obj3) {
                        WorkflowUiKt$$ExternalSyntheticLambda28 workflowUiKt$$ExternalSyntheticLambda28 = new WorkflowUiKt$$ExternalSyntheticLambda28((byte) 8);
                        workflowUiKt$$ExternalSyntheticLambda28.f$4 = workflowState2;
                        workflowUiKt$$ExternalSyntheticLambda28.f$1 = softwareKeyboardController;
                        workflowUiKt$$ExternalSyntheticLambda28.f$2 = function8;
                        workflowUiKt$$ExternalSyntheticLambda28.f$5 = mutableState2;
                        VarHandle.storeStoreFence();
                        r5.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda28);
                        obj11 = workflowUiKt$$ExternalSyntheticLambda28;
                    }
                    Function1 function9 = (Function1) obj11;
                    Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "ue_vivo_rf_followup_box");
                    ColumnMeasurePolicy columnMeasurePolicy8 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(7.0f), horizontal2, r5, 6);
                    int iHashCode13 = Long.hashCode(r5.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope13 = r5.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier13 = AbsoluteAlignment.materializeModifier(r5, modifierTestTag2);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$4 = ComposeUiNode.Companion.Constructor;
                    r5.startReusableNode();
                    if (r5.inserting) {
                        r5.createNode(layoutNode$Companion$Constructor$4);
                    } else {
                        r5.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$9 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(r5, columnMeasurePolicy8, composeUiNode$Companion$SetModifier$9);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$10 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(r5, persistentCompositionLocalHashMapCurrentCompositionLocalScope13, composeUiNode$Companion$SetModifier$10);
                    Integer numValueOf4 = Integer.valueOf(iHashCode13);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$11 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(r5, numValueOf4, composeUiNode$Companion$SetModifier$11);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$3 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(r5, ownerSnapshotObserver$onCommitAffectingLayout$3);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(r5, modifierMaterializeModifier13, composeUiNode$Companion$SetModifier$12);
                    int i = workflowState2.vivoRfFollowUpRemaining;
                    if (i < 1) {
                        i = 1;
                    }
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_vivo_rf_followup_title_fmt, new Object[]{Integer.valueOf(i)}, r5), null, ColorKt.Ink, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) r5.consume(TypographyKt.LocalTypography)).labelLarge, r5, 1573248, 0, 131002);
                    String strStringResource4 = DpKt.stringResource(R.string.ue_vivo_rf_followup_chip_no5g, r5);
                    String strStringResource5 = DpKt.stringResource(R.string.ue_vivo_rf_followup_chip_weak, r5);
                    function2 = function8;
                    ColumnMeasurePolicy columnMeasurePolicy9 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(5.0f), horizontal2, r5, 6);
                    Object obj12 = obj3;
                    int iHashCode14 = Long.hashCode(r5.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope14 = r5.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier14 = AbsoluteAlignment.materializeModifier(r5, companion);
                    r5.startReusableNode();
                    if (r5.inserting) {
                        r5.createNode(layoutNode$Companion$Constructor$4);
                    } else {
                        r5.useNode();
                    }
                    Updater.m259setimpl(r5, columnMeasurePolicy9, composeUiNode$Companion$SetModifier$9);
                    Updater.m259setimpl(r5, persistentCompositionLocalHashMapCurrentCompositionLocalScope14, composeUiNode$Companion$SetModifier$10);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode14, (ComposerImpl) r5, composeUiNode$Companion$SetModifier$11, (ComposerImpl) r5, ownerSnapshotObserver$onCommitAffectingLayout$3);
                    Updater.m259setimpl(r5, modifierMaterializeModifier14, composeUiNode$Companion$SetModifier$12);
                    r5.startReplaceGroup(767767757);
                    Iterator it = UnsignedKt.listOf((Object[]) new String[]{strStringResource4, strStringResource5}).iterator();
                    int i2 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            obj4 = obj12;
                            r5.end(false);
                            r5.end(true);
                            if (z14) {
                                r5.startReplaceGroup(1480846427);
                                ProgressIndicatorKt.m235LinearProgressIndicatorrIrjwxo(SizeKt.fillMaxWidth(companion, 1.0f), 0L, 0L, 0, 0.0f, r5, 6, 30);
                                TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_vivo_rf_ai_replying, r5), null, ColorKt.Brand, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) r5.consume(TypographyKt.LocalTypography)).bodySmall, r5, 384, 0, 131066);
                                z7 = false;
                            } else {
                                z7 = false;
                                r5.startReplaceGroup(1289585107);
                            }
                            r5.end(z7);
                            workflowState2 = workflowState2;
                            if (StringsKt.isBlank(workflowState2.vivoRfAiDiagError)) {
                                z8 = false;
                                r5.startReplaceGroup(1289585107);
                            } else {
                                r5.startReplaceGroup(1481247195);
                                TextKt.m246TextNvy7gAk(workflowState2.vivoRfAiDiagError, null, ColorKt.Danger, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) r5.consume(TypographyKt.LocalTypography)).bodySmall, r5, 384, 0, 131066);
                                z8 = false;
                            }
                            r5.end(z8);
                            Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                            RowMeasurePolicy rowMeasurePolicy5 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(f), Alignment.Companion.CenterVertically, r5, 54);
                            int iHashCode15 = Long.hashCode(r5.compositeKeyHashCode);
                            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope15 = r5.currentCompositionLocalScope();
                            Modifier modifierMaterializeModifier15 = AbsoluteAlignment.materializeModifier(r5, modifierFillMaxWidth3);
                            ComposeUiNode.Companion.getClass();
                            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$5 = ComposeUiNode.Companion.Constructor;
                            r5.startReusableNode();
                            if (r5.inserting) {
                                r5.createNode(layoutNode$Companion$Constructor$5);
                            } else {
                                r5.useNode();
                            }
                            Updater.m259setimpl(r5, rowMeasurePolicy5, ComposeUiNode.Companion.SetMeasurePolicy);
                            Updater.m259setimpl(r5, persistentCompositionLocalHashMapCurrentCompositionLocalScope15, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                            Updater.m257initimpl(r5, Integer.valueOf(iHashCode15), ComposeUiNode.Companion.SetCompositeKeyHash);
                            Updater.m258reconcileimpl(r5, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                            Updater.m259setimpl(r5, modifierMaterializeModifier15, ComposeUiNode.Companion.SetModifier);
                            String str5 = (String) mutableState2.getValue();
                            boolean z15 = !z14;
                            KeyboardOptions keyboardOptions = new KeyboardOptions(0, 4, 119);
                            boolean zChanged3 = r5.changed(function9) | r5.changed(mutableState2);
                            Object objRememberedValue8 = r5.rememberedValue();
                            Object obj13 = objRememberedValue8;
                            if (zChanged3 || objRememberedValue8 == obj4) {
                                Recomposer$$ExternalSyntheticLambda4 recomposer$$ExternalSyntheticLambda4 = new Recomposer$$ExternalSyntheticLambda4((byte) 23);
                                recomposer$$ExternalSyntheticLambda4.f$0 = function9;
                                recomposer$$ExternalSyntheticLambda4.f$1 = mutableState2;
                                VarHandle.storeStoreFence();
                                r5.updateRememberedValue(recomposer$$ExternalSyntheticLambda4);
                                obj13 = recomposer$$ExternalSyntheticLambda4;
                            }
                            KeyboardActions keyboardActions = new KeyboardActions(null, (Function1) obj13, 31);
                            Modifier modifierTestTag3 = TestTagKt.testTag(new LayoutWeightElement(1.0f, true), "ue_vivo_rf_followup_input");
                            boolean zChanged4 = r5.changed(mutableState2);
                            Object objRememberedValue9 = r5.rememberedValue();
                            Object obj14 = objRememberedValue9;
                            if (zChanged4 || objRememberedValue9 == obj4) {
                                WorkflowUiKt$$ExternalSyntheticLambda94 workflowUiKt$$ExternalSyntheticLambda94 = new WorkflowUiKt$$ExternalSyntheticLambda94((byte) 25);
                                workflowUiKt$$ExternalSyntheticLambda94.f$0 = mutableState2;
                                VarHandle.storeStoreFence();
                                r5.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda94);
                                obj14 = workflowUiKt$$ExternalSyntheticLambda94;
                            }
                            ButtonKt.OutlinedTextField(str5, (Function1) obj14, modifierTestTag3, z15, null, null, KitKt.f32lambda$1051914862, null, null, keyboardOptions, keyboardActions, true, 0, 0, null, null, r5, 12582912, 12779520, 8159088);
                            boolean z16 = (StringsKt.isBlank((String) mutableState2.getValue()) || z14) ? false : true;
                            RoundedCornerShape roundedCornerShape5 = ShapeKt.ControlShape;
                            long j8 = (StringsKt.isBlank((String) mutableState2.getValue()) || z14) ? ColorKt.Separator : ColorKt.Brand;
                            Modifier modifierTestTag4 = TestTagKt.testTag(companion, "ue_vivo_rf_followup_send_btn");
                            boolean zChanged5 = r5.changed(function9) | r5.changed(mutableState2);
                            Object objRememberedValue10 = r5.rememberedValue();
                            Object obj15 = objRememberedValue10;
                            if (zChanged5 || objRememberedValue10 == obj4) {
                                WorkflowUiKt$$ExternalSyntheticLambda87 workflowUiKt$$ExternalSyntheticLambda87 = new WorkflowUiKt$$ExternalSyntheticLambda87((byte) 1);
                                workflowUiKt$$ExternalSyntheticLambda87.f$0 = function9;
                                workflowUiKt$$ExternalSyntheticLambda87.f$1 = mutableState2;
                                VarHandle.storeStoreFence();
                                r5.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda87);
                                obj15 = workflowUiKt$$ExternalSyntheticLambda87;
                            }
                            KitKt$$ExternalSyntheticLambda27 kitKt$$ExternalSyntheticLambda27 = new KitKt$$ExternalSyntheticLambda27((byte) 27);
                            kitKt$$ExternalSyntheticLambda27.f$0 = workflowState2;
                            kitKt$$ExternalSyntheticLambda27.f$1 = mutableState2;
                            VarHandle.storeStoreFence();
                            SurfaceKt.m243Surfaceo_FOJdg((Function0) obj15, modifierTestTag4, z16, roundedCornerShape5, j8, 0L, 0.0f, null, null, Thread_jvmKt.rememberComposableLambda(1907559360, kitKt$$ExternalSyntheticLambda27, r5), r5, 48, 992);
                            r5.end(true);
                            r5.end(true);
                            z5 = false;
                            break;
                        }
                        Object next = it.next();
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            UnsignedKt.throwIndexOverflow();
                            throw null;
                        }
                        String str6 = (String) next;
                        boolean z17 = !z14;
                        RoundedCornerShape roundedCornerShape6 = ShapeKt.ControlShape;
                        long j9 = ColorKt.Canvas;
                        long j10 = ColorKt.Brand;
                        BorderStroke borderStrokeM36BorderStrokecXLIe8U2 = ImageKt.m36BorderStrokecXLIe8U(1.0f, androidx.compose.ui.graphics.ColorKt.Color(Color.m352getRedimpl(j10), Color.m351getGreenimpl(j10), Color.m349getBlueimpl(j10), 0.32f, Color.m350getColorSpaceimpl(j10)));
                        Modifier modifierTestTag5 = TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "ue_vivo_rf_followup_chip_" + i2);
                        boolean zChanged6 = r5.changed(function9) | r5.changed(str6);
                        ?? RememberedValue = r5.rememberedValue();
                        if (zChanged6) {
                            obj6 = obj12;
                        } else {
                            obj6 = obj12;
                            if (RememberedValue == obj6) {
                            }
                            MainViewModel$$ExternalSyntheticLambda31 mainViewModel$$ExternalSyntheticLambda31 = new MainViewModel$$ExternalSyntheticLambda31((byte) 7);
                            mainViewModel$$ExternalSyntheticLambda31.f$0 = str6;
                            VarHandle.storeStoreFence();
                            SurfaceKt.m243Surfaceo_FOJdg((Function0) RememberedValue, modifierTestTag5, z17, roundedCornerShape6, j9, 0L, 0.0f, borderStrokeM36BorderStrokecXLIe8U2, null, Thread_jvmKt.rememberComposableLambda(-1516633272, mainViewModel$$ExternalSyntheticLambda31, r5), r5, 24576, 736);
                            obj12 = obj6;
                            i2 = i3;
                        }
                        RememberedValue = new UeWorkflowUiKt$$ExternalSyntheticLambda242((byte) 4);
                        RememberedValue.f$0 = function9;
                        RememberedValue.f$1 = str6;
                        VarHandle.storeStoreFence();
                        r5.updateRememberedValue(RememberedValue);
                        MainViewModel$$ExternalSyntheticLambda31 mainViewModel$$ExternalSyntheticLambda32 = new MainViewModel$$ExternalSyntheticLambda31((byte) 7);
                        mainViewModel$$ExternalSyntheticLambda32.f$0 = str6;
                        VarHandle.storeStoreFence();
                        SurfaceKt.m243Surfaceo_FOJdg((Function0) RememberedValue, modifierTestTag5, z17, roundedCornerShape6, j9, 0L, 0.0f, borderStrokeM36BorderStrokecXLIe8U2, null, Thread_jvmKt.rememberComposableLambda(-1516633272, mainViewModel$$ExternalSyntheticLambda32, r5), r5, 24576, 736);
                        obj12 = obj6;
                        i2 = i3;
                    }
                } else {
                    obj4 = obj3;
                    function2 = function1;
                    z5 = false;
                    r5.startReplaceGroup(171973898);
                }
                r5.end(z5);
                if (!z12 && workflowState2.profile.getVivoRfUpgrade() && zM727m) {
                    r5.startReplaceGroup(366299010);
                    String strStringResource6 = DpKt.stringResource(R.string.ue_vivo_rf_rerun_deep_btn, r5);
                    Modifier modifierTestTag6 = TestTagKt.testTag(companion, "ue_vivo_rf_rerun_deep_btn");
                    long j11 = ColorKt.Canvas;
                    Function1 function10 = function2;
                    boolean zChanged7 = r5.changed(function10);
                    Object objRememberedValue11 = r5.rememberedValue();
                    if (zChanged7 || objRememberedValue11 == obj4) {
                        obj5 = objRememberedValue11;
                        UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda9 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 15);
                        ueWorkflowUiKt$$ExternalSyntheticLambda9.f$0 = function10;
                        VarHandle.storeStoreFence();
                        r5.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda9);
                        obj5 = ueWorkflowUiKt$$ExternalSyntheticLambda9;
                    }
                    KitKt.m679SecondaryButtonfWhpE4E(strStringResource6, modifierTestTag6, false, j11, null, (Function0) obj5, r5, 3120, 20);
                    z6 = false;
                } else {
                    z6 = false;
                    r5.startReplaceGroup(171973898);
                }
                r5.end(z6);
                r5.end(true);
                return unit;
        }
    }
}
