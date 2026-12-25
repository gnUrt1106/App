package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransitionImpl;
import androidx.compose.animation.ExitTransitionImpl;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement$Top$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda1;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.RectangleShapeKt$RectangleShape$1;
import androidx.compose.ui.graphics.vector.ImageVector;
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
import com.xuannguyen.cmtoppo.MainActivityKt$$ExternalSyntheticLambda32;
import com.xuannguyen.cmtoppo.lab.RemoteLabService;
import com.xuannguyen.cmtoppo.lab.RemoteLabState;
import com.xuannguyen.cmtoppo.service.DebugSessionView;
import com.xuannguyen.cmtoppo.service.RemoteLabInvite;
import com.xuannguyen.cmtoppo.service.TicketCardState;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LiveRepairTrackerCardKt$$ExternalSyntheticLambda15 implements Function2 {
    public /* synthetic */ MutableState f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ long f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ DebugSessionView f$13;
    public /* synthetic */ TicketCardState f$14;
    public /* synthetic */ MutableState f$15;
    public /* synthetic */ Function1 f$16;
    public /* synthetic */ Function1 f$17;
    public /* synthetic */ WorkflowState f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ long f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ State f$6;
    public /* synthetic */ List f$7;
    public /* synthetic */ boolean f$8;
    public /* synthetic */ boolean f$9;

    /* JADX WARN: Code duplicated, block: B:102:0x0653  */
    /* JADX WARN: Code duplicated, block: B:64:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:65:0x0400  */
    /* JADX WARN: Code duplicated, block: B:68:0x0421  */
    /* JADX WARN: Code duplicated, block: B:69:0x0426  */
    /* JADX WARN: Code duplicated, block: B:72:0x045a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0488  */
    /* JADX WARN: Code duplicated, block: B:75:0x048c  */
    /* JADX WARN: Code duplicated, block: B:79:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:81:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:83:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:87:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:88:0x0502  */
    /* JADX WARN: Code duplicated, block: B:90:0x05ac  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BiasAlignment biasAlignment;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
        RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$1;
        RoundedCornerShape roundedCornerShape;
        boolean z;
        int i;
        int i2;
        long j;
        boolean z2;
        String str;
        ComposerImpl composerImpl;
        int i3;
        int i4;
        String strStringResource;
        long j2;
        ComposerImpl composerImpl2;
        ImageVector keyboardArrowDown;
        RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$2;
        boolean zIsBlank;
        int i5;
        long j3;
        ComposerImpl composerImpl3;
        RemoteLabInvite remoteLabInvite;
        boolean z3;
        Object obj3;
        int i6;
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1;
        long j4;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
        ComposerImpl composerImpl4 = (ComposerImpl) composer;
        if (composerImpl4.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
            Arrangement$Top$1 arrangement$Top$1 = OffsetKt.Top;
            BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl4, 0);
            int iHashCode = Long.hashCode(composerImpl4.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl4.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl4, modifierFillMaxWidth);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
            composerImpl4.startReusableNode();
            if (composerImpl4.inserting) {
                composerImpl4.createNode(layoutNode$Companion$Constructor$2);
            } else {
                composerImpl4.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetMeasurePolicy;
            Updater.m259setimpl(composerImpl4, columnMeasurePolicy, composeUiNode$Companion$SetModifier$2);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope, composeUiNode$Companion$SetModifier$3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Updater.m257initimpl(composerImpl4, numValueOf, composeUiNode$Companion$SetModifier$4);
            OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
            Updater.m258reconcileimpl(composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$5 = ComposeUiNode.Companion.SetModifier;
            Updater.m259setimpl(composerImpl4, modifierMaterializeModifier, composeUiNode$Companion$SetModifier$5);
            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
            MutableState mutableState = this.f$0;
            boolean zChanged = composerImpl4.changed(mutableState);
            Object objRememberedValue = composerImpl4.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            Object obj4 = objRememberedValue;
            if (zChanged || objRememberedValue == neverEqualPolicy) {
                TooltipKt$$ExternalSyntheticLambda1 tooltipKt$$ExternalSyntheticLambda1 = new TooltipKt$$ExternalSyntheticLambda1((byte) 14);
                tooltipKt$$ExternalSyntheticLambda1.f$0 = mutableState;
                VarHandle.storeStoreFence();
                composerImpl4.updateRememberedValue(tooltipKt$$ExternalSyntheticLambda1);
                obj4 = tooltipKt$$ExternalSyntheticLambda1;
            }
            Modifier modifierTestTag = TestTagKt.testTag(OffsetKt.m119paddingVpY3zN4(ImageKt.m44clickableoSLSa3U$default(modifierFillMaxWidth2, false, null, null, (Function0) obj4, 15), 16.0f, 14.0f), "repair_accordion_toggle");
            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), horizontal, composerImpl4, 6);
            int iHashCode2 = Long.hashCode(composerImpl4.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl4.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl4, modifierTestTag);
            composerImpl4.startReusableNode();
            if (composerImpl4.inserting) {
                composerImpl4.createNode(layoutNode$Companion$Constructor$2);
            } else {
                composerImpl4.useNode();
            }
            Updater.m259setimpl(composerImpl4, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$2);
            Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$3);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl4, composeUiNode$Companion$SetModifier$4, composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl4, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$5);
            Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), vertical, composerImpl4, 54);
            int iHashCode3 = Long.hashCode(composerImpl4.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl4.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl4, modifierFillMaxWidth3);
            composerImpl4.startReusableNode();
            if (composerImpl4.inserting) {
                composerImpl4.createNode(layoutNode$Companion$Constructor$2);
            } else {
                composerImpl4.useNode();
            }
            Updater.m259setimpl(composerImpl4, rowMeasurePolicy, composeUiNode$Companion$SetModifier$2);
            Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$3);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl4, composeUiNode$Companion$SetModifier$4, composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl4, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$5);
            Modifier modifierM132size3ABfNKs = SizeKt.m132size3ABfNKs(companion, 26.0f);
            RoundedCornerShape roundedCornerShape2 = RoundedCornerShapeKt.CircleShape;
            Modifier modifierClip = ClipKt.clip(modifierM132size3ABfNKs, roundedCornerShape2);
            long j5 = this.f$4;
            RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$3 = ColorKt.RectangleShape;
            Modifier modifierM38backgroundbw27NRU = ImageKt.m38backgroundbw27NRU(modifierClip, j5, rectangleShapeKt$RectangleShape$3);
            BiasAlignment biasAlignment2 = Alignment.Companion.Center;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment2, false);
            int iHashCode4 = Long.hashCode(composerImpl4.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl4.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl4, modifierM38backgroundbw27NRU);
            composerImpl4.startReusableNode();
            if (composerImpl4.inserting) {
                composerImpl4.createNode(layoutNode$Companion$Constructor$2);
            } else {
                composerImpl4.useNode();
            }
            Updater.m259setimpl(composerImpl4, measurePolicyMaybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$2);
            Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$3);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode4, composerImpl4, composeUiNode$Companion$SetModifier$4, composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl4, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$5);
            if (this.f$5) {
                composerImpl4.startReplaceGroup(-381116641);
                rectangleShapeKt$RectangleShape$1 = rectangleShapeKt$RectangleShape$3;
                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$5;
                biasAlignment = biasAlignment2;
                IconKt.m225Iconww6aTOc(androidx.compose.ui.geometry.SizeKt.getCheck(), null, SizeKt.m132size3ABfNKs(companion, 15.0f), com.xuannguyen.cmtoppo.ui.theme.ColorKt.Success, composerImpl4, 3504, 0);
                composerImpl4.end(false);
                roundedCornerShape = roundedCornerShape2;
            } else {
                biasAlignment = biasAlignment2;
                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$5;
                rectangleShapeKt$RectangleShape$1 = rectangleShapeKt$RectangleShape$3;
                composerImpl4.startReplaceGroup(-380972150);
                roundedCornerShape = roundedCornerShape2;
                BoxKt.Box(ImageKt.m38backgroundbw27NRU(ClipKt.clip(ClipKt.alpha(SizeKt.m132size3ABfNKs(companion, 8.0f), ((Number) this.f$6.getValue()).floatValue()), roundedCornerShape), com.xuannguyen.cmtoppo.ui.theme.ColorKt.Brand, rectangleShapeKt$RectangleShape$1), composerImpl4, 0);
                composerImpl4.end(false);
            }
            composerImpl4.end(true);
            Modifier modifierWeight$default = RowScope.weight$default();
            ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(2.0f), horizontal, composerImpl4, 6);
            int iHashCode5 = Long.hashCode(composerImpl4.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = composerImpl4.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier5 = AbsoluteAlignment.materializeModifier(composerImpl4, modifierWeight$default);
            composerImpl4.startReusableNode();
            if (composerImpl4.inserting) {
                composerImpl4.createNode(layoutNode$Companion$Constructor$2);
            } else {
                composerImpl4.useNode();
            }
            Updater.m259setimpl(composerImpl4, columnMeasurePolicy3, composeUiNode$Companion$SetModifier$2);
            Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, composeUiNode$Companion$SetModifier$3);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode5, composerImpl4, composeUiNode$Companion$SetModifier$4, composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$6 = composeUiNode$Companion$SetModifier$1;
            Updater.m259setimpl(composerImpl4, modifierMaterializeModifier5, composeUiNode$Companion$SetModifier$6);
            RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(6.0f), vertical, composerImpl4, 54);
            int iHashCode6 = Long.hashCode(composerImpl4.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope6 = composerImpl4.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier6 = AbsoluteAlignment.materializeModifier(composerImpl4, companion);
            composerImpl4.startReusableNode();
            RoundedCornerShape roundedCornerShape3 = roundedCornerShape;
            if (composerImpl4.inserting) {
                composerImpl4.createNode(layoutNode$Companion$Constructor$2);
            } else {
                composerImpl4.useNode();
            }
            Updater.m259setimpl(composerImpl4, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$2);
            Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope6, composeUiNode$Companion$SetModifier$3);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode6, composerImpl4, composeUiNode$Companion$SetModifier$4, composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl4, modifierMaterializeModifier6, composeUiNode$Companion$SetModifier$6);
            boolean z4 = this.f$8;
            boolean z5 = this.f$9;
            if (z4) {
                i = 2014308395;
                i2 = R.string.repair_collapsed_resolved_title;
                z = false;
            } else {
                z = false;
                if (z5) {
                    i = 2014311886;
                    i2 = R.string.repair_collapsed_patch_ready_title;
                } else {
                    i = 2014315339;
                    i2 = R.string.repair_collapsed_tracking_title;
                }
            }
            String strM = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl4, i, i2, composerImpl4, z);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            TextKt.m246TextNvy7gAk(strM, null, com.xuannguyen.cmtoppo.ui.theme.ColorKt.Ink, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((Typography) composerImpl4.consume(staticProvidableCompositionLocal)).titleSmall, composerImpl4, 384, 24960, 110586);
            ComposerImpl composerImpl5 = composerImpl4;
            String str2 = this.f$1;
            boolean zIsBlank2 = StringsKt.isBlank(str2);
            long j6 = this.f$10;
            if (zIsBlank2) {
                j = j5;
                z2 = false;
                str = str2;
                composerImpl5.startReplaceGroup(-2008663441);
                composerImpl = composerImpl5;
            } else {
                composerImpl5.startReplaceGroup(-1980267782);
                RoundedCornerShape roundedCornerShape4 = ShapeKt.TagShape;
                Modifier modifierTestTag2 = TestTagKt.testTag(companion, "repair_canonical_code");
                LiveRepairTrackerCardKt$$ExternalSyntheticLambda17 liveRepairTrackerCardKt$$ExternalSyntheticLambda17 = new LiveRepairTrackerCardKt$$ExternalSyntheticLambda17((byte) 0);
                liveRepairTrackerCardKt$$ExternalSyntheticLambda17.f$0 = str2;
                liveRepairTrackerCardKt$$ExternalSyntheticLambda17.f$1 = j6;
                VarHandle.storeStoreFence();
                str = str2;
                SurfaceKt.m242SurfaceT9BRK9s(modifierTestTag2, roundedCornerShape4, j5, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-931046231, liveRepairTrackerCardKt$$ExternalSyntheticLambda17, composerImpl5), composerImpl5, 12582918, 120);
                j = j5;
                composerImpl = composerImpl5;
                z2 = false;
            }
            composerImpl.end(z2);
            composerImpl.end(true);
            boolean zLiveRepairTrackerCard$lambda$32 = KitKt.LiveRepairTrackerCard$lambda$32(mutableState);
            List list = this.f$7;
            if (zLiveRepairTrackerCard$lambda$32) {
                i3 = 1275895430;
                i4 = R.string.repair_accordion_collapse_hint;
            } else {
                if (list.isEmpty()) {
                    i3 = 1275903364;
                    i4 = R.string.repair_accordion_expand_hint;
                } else {
                    composerImpl.startReplaceGroup(1275899391);
                    strStringResource = DpKt.stringResource(R.string.repair_accordion_expand_count_hint, new Object[]{Integer.valueOf(list.size())}, composerImpl);
                    composerImpl.end(z2);
                }
                TextStyle textStyle = ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall;
                j2 = com.xuannguyen.cmtoppo.ui.theme.ColorKt.Muted;
                composerImpl2 = composerImpl;
                long j7 = j;
                TextKt.m246TextNvy7gAk(strStringResource, null, j2, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, textStyle, composerImpl2, 384, 24960, 110586);
                composerImpl2.end(true);
                Modifier modifierM38backgroundbw27NRU2 = ImageKt.m38backgroundbw27NRU(ClipKt.clip(SizeKt.m132size3ABfNKs(companion, 28.0f), roundedCornerShape3), com.xuannguyen.cmtoppo.ui.theme.ColorKt.Canvas, rectangleShapeKt$RectangleShape$1);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                int iHashCode7 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope7 = composerImpl2.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier7 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierM38backgroundbw27NRU2);
                composerImpl2.startReusableNode();
                if (composerImpl2.inserting) {
                    composerImpl2.createNode(layoutNode$Companion$Constructor$2);
                } else {
                    composerImpl2.useNode();
                }
                Updater.m259setimpl(composerImpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, composeUiNode$Companion$SetModifier$2);
                Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope7, composeUiNode$Companion$SetModifier$3);
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode7, composerImpl2, composeUiNode$Companion$SetModifier$4, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
                Updater.m259setimpl(composerImpl2, modifierMaterializeModifier7, composeUiNode$Companion$SetModifier$6);
                if (((Boolean) mutableState.getValue()).booleanValue()) {
                    keyboardArrowDown = MathKt.getKeyboardArrowUp();
                } else {
                    keyboardArrowDown = RectKt.getKeyboardArrowDown();
                }
                rectangleShapeKt$RectangleShape$2 = rectangleShapeKt$RectangleShape$1;
                IconKt.m225Iconww6aTOc(keyboardArrowDown, null, SizeKt.m132size3ABfNKs(companion, 18.0f), j2, composerImpl2, 3504, 0);
                composerImpl2.end(true);
                composerImpl2.end(true);
                zIsBlank = StringsKt.isBlank(str);
                i5 = this.f$11;
                if (zIsBlank) {
                    j3 = j6;
                    composerImpl2.startReplaceGroup(-397331951);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.repair_safety_short, composerImpl2), null, j2, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).labelSmall, composerImpl2, 384, 24960, 110586);
                    ComposerImpl composerImpl6 = composerImpl2;
                    composerImpl6.end(false);
                    composerImpl3 = composerImpl6;
                } else {
                    composerImpl2.startReplaceGroup(-399231321);
                    Modifier modifierFillMaxWidth4 = SizeKt.fillMaxWidth(companion, 1.0f);
                    RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(4.0f), Alignment.Companion.Top, composerImpl2, 6);
                    int iHashCode8 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope8 = composerImpl2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier8 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierFillMaxWidth4);
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$2);
                    } else {
                        composerImpl2.useNode();
                    }
                    Updater.m259setimpl(composerImpl2, rowMeasurePolicy3, composeUiNode$Companion$SetModifier$2);
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope8, composeUiNode$Companion$SetModifier$3);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode8, composerImpl2, composeUiNode$Companion$SetModifier$4, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier8, composeUiNode$Companion$SetModifier$6);
                    composerImpl2.startReplaceGroup(863546929);
                    i6 = 0;
                    while (i6 < 4) {
                        Modifier modifierClip2 = ClipKt.clip(SizeKt.m126height3ABfNKs(RowScope.weight$default(), 4.0f), RoundedCornerShapeKt.CircleShape);
                        if (i6 <= i5) {
                            j4 = j6;
                        } else {
                            j4 = com.xuannguyen.cmtoppo.ui.theme.ColorKt.Separator;
                        }
                        RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$4 = rectangleShapeKt$RectangleShape$2;
                        BoxKt.Box(ImageKt.m38backgroundbw27NRU(modifierClip2, j4, rectangleShapeKt$RectangleShape$4), composerImpl2, 0);
                        i6++;
                        rectangleShapeKt$RectangleShape$2 = rectangleShapeKt$RectangleShape$4;
                    }
                    composerImpl2.end(false);
                    composerImpl2.end(true);
                    Modifier modifierFillMaxWidth5 = SizeKt.fillMaxWidth(companion, 1.0f);
                    RowMeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(OffsetKt.SpaceBetween, vertical, composerImpl2, 54);
                    int iHashCode9 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope9 = composerImpl2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier9 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierFillMaxWidth5);
                    ComposeUiNode.Companion.getClass();
                    layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl2.useNode();
                    }
                    Updater.m259setimpl(composerImpl2, rowMeasurePolicy4, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope9, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl2, Integer.valueOf(iHashCode9), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl2, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier9, ComposeUiNode.Companion.SetModifier);
                    String strStringResource2 = DpKt.stringResource(R.string.repair_steps_done_fmt, new Object[]{Integer.valueOf(this.f$12)}, composerImpl2);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = TypographyKt.LocalTypography;
                    TextKt.m246TextNvy7gAk(strStringResource2, null, j6, 0L, FontWeight.Medium, null, 0L, null, 0L, 0, false, 1, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal2)).labelSmall.merge(WorkflowUiKt.Tabular), composerImpl2, 1572864, 27648, 106426);
                    j3 = j6;
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.repair_safety_short, composerImpl2), OffsetKt.m122paddingqDBjuR0$default(companion, 8.0f, 0.0f, 0.0f, 0.0f, 14), com.xuannguyen.cmtoppo.ui.theme.ColorKt.Muted, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal2)).labelSmall, composerImpl2, 432, 24960, 110584);
                    ComposerImpl composerImpl7 = composerImpl2;
                    composerImpl7.end(true);
                    composerImpl7.end(false);
                    composerImpl3 = composerImpl7;
                }
                MutableState mutableStateCollectAsState = Updater.collectAsState(RemoteLabService.controller.state, composerImpl3);
                WorkflowState workflowState = this.f$2;
                remoteLabInvite = workflowState.remoteLabInvite;
                Function1 function1 = this.f$3;
                if (remoteLabInvite != null || ((RemoteLabState) mutableStateCollectAsState.getValue()).getActive()) {
                    z3 = false;
                    composerImpl3.startReplaceGroup(-430093619);
                } else {
                    composerImpl3.startReplaceGroup(-396720259);
                    String strStringResource3 = DpKt.stringResource(R.string.remote_lab_invite_chip, composerImpl3);
                    Modifier modifierTestTag3 = TestTagKt.testTag(companion, "repair_accept_remote_invite");
                    boolean zChanged2 = composerImpl3.changed(function1) | composerImpl3.changed(remoteLabInvite);
                    Object objRememberedValue2 = composerImpl3.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                        obj3 = objRememberedValue2;
                        MainActivityKt$$ExternalSyntheticLambda32 mainActivityKt$$ExternalSyntheticLambda32 = new MainActivityKt$$ExternalSyntheticLambda32((byte) 2);
                        mainActivityKt$$ExternalSyntheticLambda32.f$0 = function1;
                        mainActivityKt$$ExternalSyntheticLambda32.f$1 = remoteLabInvite;
                        VarHandle.storeStoreFence();
                        composerImpl3.updateRememberedValue(mainActivityKt$$ExternalSyntheticLambda32);
                        obj3 = mainActivityKt$$ExternalSyntheticLambda32;
                    }
                    obj3 = objRememberedValue2;
                    KitKt.PrimaryButton(strStringResource3, true, modifierTestTag3, false, (Function0) obj3, composerImpl3, 432, 8);
                    z3 = false;
                }
                composerImpl3.end(z3);
                composerImpl3.end(true);
                boolean zBooleanValue = ((Boolean) mutableState.getValue()).booleanValue();
                EnterTransitionImpl enterTransitionImplPlus = EnterExitTransitionKt.expandVertically$default().plus(EnterExitTransitionKt.fadeIn$default(null, 3));
                ExitTransitionImpl exitTransitionImplPlus = EnterExitTransitionKt.shrinkVertically$default().plus(EnterExitTransitionKt.fadeOut$default(null, 3));
                LiveRepairTrackerCardKt$$ExternalSyntheticLambda19 liveRepairTrackerCardKt$$ExternalSyntheticLambda19 = new LiveRepairTrackerCardKt$$ExternalSyntheticLambda19();
                liveRepairTrackerCardKt$$ExternalSyntheticLambda19.f$0 = str;
                liveRepairTrackerCardKt$$ExternalSyntheticLambda19.f$1 = i5;
                liveRepairTrackerCardKt$$ExternalSyntheticLambda19.f$2 = j3;
                liveRepairTrackerCardKt$$ExternalSyntheticLambda19.f$3 = this.f$13;
                liveRepairTrackerCardKt$$ExternalSyntheticLambda19.f$4 = z5;
                liveRepairTrackerCardKt$$ExternalSyntheticLambda19.f$5 = workflowState;
                liveRepairTrackerCardKt$$ExternalSyntheticLambda19.f$6 = function1;
                liveRepairTrackerCardKt$$ExternalSyntheticLambda19.f$7 = z4;
                liveRepairTrackerCardKt$$ExternalSyntheticLambda19.f$8 = this.f$14;
                liveRepairTrackerCardKt$$ExternalSyntheticLambda19.f$9 = list;
                liveRepairTrackerCardKt$$ExternalSyntheticLambda19.f$10 = this.f$15;
                liveRepairTrackerCardKt$$ExternalSyntheticLambda19.f$11 = this.f$16;
                liveRepairTrackerCardKt$$ExternalSyntheticLambda19.f$12 = j7;
                liveRepairTrackerCardKt$$ExternalSyntheticLambda19.f$13 = this.f$17;
                VarHandle.storeStoreFence();
                ComposerImpl composerImpl8 = composerImpl3;
                AnimatedContentKt.AnimatedVisibility(zBooleanValue, null, enterTransitionImplPlus, exitTransitionImplPlus, null, Thread_jvmKt.rememberComposableLambda(2015177111, liveRepairTrackerCardKt$$ExternalSyntheticLambda19, composerImpl3), composerImpl8, 1600518, 18);
                composerImpl8.end(true);
            }
            strStringResource = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl, i3, i4, composerImpl, z2);
            TextStyle textStyle2 = ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall;
            j2 = com.xuannguyen.cmtoppo.ui.theme.ColorKt.Muted;
            composerImpl2 = composerImpl;
            long j8 = j;
            TextKt.m246TextNvy7gAk(strStringResource, null, j2, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, textStyle2, composerImpl2, 384, 24960, 110586);
            composerImpl2.end(true);
            Modifier modifierM38backgroundbw27NRU3 = ImageKt.m38backgroundbw27NRU(ClipKt.clip(SizeKt.m132size3ABfNKs(companion, 28.0f), roundedCornerShape3), com.xuannguyen.cmtoppo.ui.theme.ColorKt.Canvas, rectangleShapeKt$RectangleShape$1);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int iHashCode10 = Long.hashCode(composerImpl2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope10 = composerImpl2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier10 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierM38backgroundbw27NRU3);
            composerImpl2.startReusableNode();
            if (composerImpl2.inserting) {
                composerImpl2.createNode(layoutNode$Companion$Constructor$2);
            } else {
                composerImpl2.useNode();
            }
            Updater.m259setimpl(composerImpl2, measurePolicyMaybeCachedBoxMeasurePolicy3, composeUiNode$Companion$SetModifier$2);
            Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope10, composeUiNode$Companion$SetModifier$3);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode10, composerImpl2, composeUiNode$Companion$SetModifier$4, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl2, modifierMaterializeModifier10, composeUiNode$Companion$SetModifier$6);
            if (((Boolean) mutableState.getValue()).booleanValue()) {
                keyboardArrowDown = MathKt.getKeyboardArrowUp();
            } else {
                keyboardArrowDown = RectKt.getKeyboardArrowDown();
            }
            rectangleShapeKt$RectangleShape$2 = rectangleShapeKt$RectangleShape$1;
            IconKt.m225Iconww6aTOc(keyboardArrowDown, null, SizeKt.m132size3ABfNKs(companion, 18.0f), j2, composerImpl2, 3504, 0);
            composerImpl2.end(true);
            composerImpl2.end(true);
            zIsBlank = StringsKt.isBlank(str);
            i5 = this.f$11;
            if (zIsBlank) {
                composerImpl2.startReplaceGroup(-399231321);
                Modifier modifierFillMaxWidth6 = SizeKt.fillMaxWidth(companion, 1.0f);
                RowMeasurePolicy rowMeasurePolicy5 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(4.0f), Alignment.Companion.Top, composerImpl2, 6);
                int iHashCode11 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope11 = composerImpl2.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier11 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierFillMaxWidth6);
                composerImpl2.startReusableNode();
                if (composerImpl2.inserting) {
                    composerImpl2.createNode(layoutNode$Companion$Constructor$2);
                } else {
                    composerImpl2.useNode();
                }
                Updater.m259setimpl(composerImpl2, rowMeasurePolicy5, composeUiNode$Companion$SetModifier$2);
                Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope11, composeUiNode$Companion$SetModifier$3);
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode11, composerImpl2, composeUiNode$Companion$SetModifier$4, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
                Updater.m259setimpl(composerImpl2, modifierMaterializeModifier11, composeUiNode$Companion$SetModifier$6);
                composerImpl2.startReplaceGroup(863546929);
                i6 = 0;
                while (i6 < 4) {
                    Modifier modifierClip3 = ClipKt.clip(SizeKt.m126height3ABfNKs(RowScope.weight$default(), 4.0f), RoundedCornerShapeKt.CircleShape);
                    if (i6 <= i5) {
                        j4 = j6;
                    } else {
                        j4 = com.xuannguyen.cmtoppo.ui.theme.ColorKt.Separator;
                    }
                    RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$5 = rectangleShapeKt$RectangleShape$2;
                    BoxKt.Box(ImageKt.m38backgroundbw27NRU(modifierClip3, j4, rectangleShapeKt$RectangleShape$5), composerImpl2, 0);
                    i6++;
                    rectangleShapeKt$RectangleShape$2 = rectangleShapeKt$RectangleShape$5;
                }
                composerImpl2.end(false);
                composerImpl2.end(true);
                Modifier modifierFillMaxWidth7 = SizeKt.fillMaxWidth(companion, 1.0f);
                RowMeasurePolicy rowMeasurePolicy6 = RowKt.rowMeasurePolicy(OffsetKt.SpaceBetween, vertical, composerImpl2, 54);
                int iHashCode12 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope12 = composerImpl2.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier12 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierFillMaxWidth7);
                ComposeUiNode.Companion.getClass();
                layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                composerImpl2.startReusableNode();
                if (composerImpl2.inserting) {
                    composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                } else {
                    composerImpl2.useNode();
                }
                Updater.m259setimpl(composerImpl2, rowMeasurePolicy6, ComposeUiNode.Companion.SetMeasurePolicy);
                Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope12, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                Updater.m257initimpl(composerImpl2, Integer.valueOf(iHashCode12), ComposeUiNode.Companion.SetCompositeKeyHash);
                Updater.m258reconcileimpl(composerImpl2, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                Updater.m259setimpl(composerImpl2, modifierMaterializeModifier12, ComposeUiNode.Companion.SetModifier);
                String strStringResource4 = DpKt.stringResource(R.string.repair_steps_done_fmt, new Object[]{Integer.valueOf(this.f$12)}, composerImpl2);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = TypographyKt.LocalTypography;
                TextKt.m246TextNvy7gAk(strStringResource4, null, j6, 0L, FontWeight.Medium, null, 0L, null, 0L, 0, false, 1, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal3)).labelSmall.merge(WorkflowUiKt.Tabular), composerImpl2, 1572864, 27648, 106426);
                j3 = j6;
                TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.repair_safety_short, composerImpl2), OffsetKt.m122paddingqDBjuR0$default(companion, 8.0f, 0.0f, 0.0f, 0.0f, 14), com.xuannguyen.cmtoppo.ui.theme.ColorKt.Muted, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal3)).labelSmall, composerImpl2, 432, 24960, 110584);
                ComposerImpl composerImpl9 = composerImpl2;
                composerImpl9.end(true);
                composerImpl9.end(false);
                composerImpl3 = composerImpl9;
            } else {
                j3 = j6;
                composerImpl2.startReplaceGroup(-397331951);
                TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.repair_safety_short, composerImpl2), null, j2, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).labelSmall, composerImpl2, 384, 24960, 110586);
                ComposerImpl composerImpl10 = composerImpl2;
                composerImpl10.end(false);
                composerImpl3 = composerImpl10;
            }
            MutableState mutableStateCollectAsState2 = Updater.collectAsState(RemoteLabService.controller.state, composerImpl3);
            WorkflowState workflowState2 = this.f$2;
            remoteLabInvite = workflowState2.remoteLabInvite;
            Function1 function2 = this.f$3;
            if (remoteLabInvite != null) {
                z3 = false;
                composerImpl3.startReplaceGroup(-430093619);
            } else {
                z3 = false;
                composerImpl3.startReplaceGroup(-430093619);
            }
            composerImpl3.end(z3);
            composerImpl3.end(true);
            boolean zBooleanValue2 = ((Boolean) mutableState.getValue()).booleanValue();
            EnterTransitionImpl enterTransitionImplPlus2 = EnterExitTransitionKt.expandVertically$default().plus(EnterExitTransitionKt.fadeIn$default(null, 3));
            ExitTransitionImpl exitTransitionImplPlus2 = EnterExitTransitionKt.shrinkVertically$default().plus(EnterExitTransitionKt.fadeOut$default(null, 3));
            LiveRepairTrackerCardKt$$ExternalSyntheticLambda19 liveRepairTrackerCardKt$$ExternalSyntheticLambda110 = new LiveRepairTrackerCardKt$$ExternalSyntheticLambda19();
            liveRepairTrackerCardKt$$ExternalSyntheticLambda110.f$0 = str;
            liveRepairTrackerCardKt$$ExternalSyntheticLambda110.f$1 = i5;
            liveRepairTrackerCardKt$$ExternalSyntheticLambda110.f$2 = j3;
            liveRepairTrackerCardKt$$ExternalSyntheticLambda110.f$3 = this.f$13;
            liveRepairTrackerCardKt$$ExternalSyntheticLambda110.f$4 = z5;
            liveRepairTrackerCardKt$$ExternalSyntheticLambda110.f$5 = workflowState2;
            liveRepairTrackerCardKt$$ExternalSyntheticLambda110.f$6 = function2;
            liveRepairTrackerCardKt$$ExternalSyntheticLambda110.f$7 = z4;
            liveRepairTrackerCardKt$$ExternalSyntheticLambda110.f$8 = this.f$14;
            liveRepairTrackerCardKt$$ExternalSyntheticLambda110.f$9 = list;
            liveRepairTrackerCardKt$$ExternalSyntheticLambda110.f$10 = this.f$15;
            liveRepairTrackerCardKt$$ExternalSyntheticLambda110.f$11 = this.f$16;
            liveRepairTrackerCardKt$$ExternalSyntheticLambda110.f$12 = j8;
            liveRepairTrackerCardKt$$ExternalSyntheticLambda110.f$13 = this.f$17;
            VarHandle.storeStoreFence();
            ComposerImpl composerImpl11 = composerImpl3;
            AnimatedContentKt.AnimatedVisibility(zBooleanValue2, null, enterTransitionImplPlus2, exitTransitionImplPlus2, null, Thread_jvmKt.rememberComposableLambda(2015177111, liveRepairTrackerCardKt$$ExternalSyntheticLambda110, composerImpl3), composerImpl11, 1600518, 18);
            composerImpl11.end(true);
        } else {
            composerImpl4.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
