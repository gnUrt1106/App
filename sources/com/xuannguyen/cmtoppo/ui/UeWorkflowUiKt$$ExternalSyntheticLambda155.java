package com.xuannguyen.cmtoppo.ui;

import android.content.Context;
import android.os.SystemClock;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ImageKt;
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
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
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
import com.xuannguyen.cmtoppo.UiText;
import com.xuannguyen.cmtoppo.UiTextKt;
import com.xuannguyen.cmtoppo.download.DownloadState;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda155 implements Function2 {
    public /* synthetic */ List f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Function1 f$10;
    public /* synthetic */ Context f$11;
    public /* synthetic */ long f$12;
    public /* synthetic */ long f$13;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ DownloadState f$8;
    public /* synthetic */ WorkflowState f$9;

    /* JADX WARN: Code duplicated, block: B:159:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:162:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:164:0x0745  */
    /* JADX WARN: Code duplicated, block: B:166:0x074c  */
    /* JADX WARN: Code duplicated, block: B:169:0x079c  */
    /* JADX WARN: Code duplicated, block: B:173:0x07c6  */
    /* JADX WARN: Code duplicated, block: B:175:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:176:0x0808  */
    /* JADX WARN: Code duplicated, block: B:186:0x082e  */
    /* JADX WARN: Code duplicated, block: B:188:0x0834  */
    /* JADX WARN: Code duplicated, block: B:191:0x083e  */
    /* JADX WARN: Code duplicated, block: B:193:0x084c  */
    /* JADX WARN: Code duplicated, block: B:195:0x0851  */
    /* JADX WARN: Code duplicated, block: B:198:0x087d  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        long j;
        ComposerImpl composerImpl;
        TextStyle textStyle;
        Triple triple;
        ComposerImpl composerImpl2;
        Modifier.Companion companion;
        Context context;
        Function1 function1;
        float f;
        DownloadState downloadState;
        BiasAlignment.Horizontal horizontal;
        boolean z2;
        boolean z3;
        long j2;
        Object obj3;
        String strRemainingText;
        boolean z4;
        long j3;
        boolean z5;
        int i;
        boolean z6;
        ListBuilder listBuilderBuild;
        boolean z7;
        String strResolve;
        String str;
        long j4;
        UiText uiTextCustomer;
        boolean zChanged;
        Object objRememberedValue;
        Object obj4;
        List list = this.f$0;
        int i2 = this.f$1;
        boolean z8 = this.f$2;
        boolean z9 = this.f$3;
        boolean z10 = this.f$4;
        boolean z11 = this.f$5;
        boolean z12 = this.f$6;
        float f2 = this.f$7;
        DownloadState downloadState2 = this.f$8;
        WorkflowState workflowState = this.f$9;
        long j5 = workflowState.prepStartedAt;
        Function1 function2 = this.f$10;
        Context context2 = this.f$11;
        long j6 = this.f$12;
        long j7 = this.f$13;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        BiasAlignment biasAlignment = Alignment.Companion.Center;
        BiasAlignment.Horizontal horizontal2 = Alignment.Companion.Start;
        boolean z13 = true;
        ComposerImpl composerImpl3 = (ComposerImpl) composer;
        if (composerImpl3.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            Modifier modifierM118padding3ABfNKs = OffsetKt.m118padding3ABfNKs(companion2, 16.0f);
            Context context3 = context2;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), horizontal2, composerImpl3, 6);
            int iHashCode = Long.hashCode(composerImpl3.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl3.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl3, modifierM118padding3ABfNKs);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl3.startReusableNode();
            Function1 function3 = function2;
            if (composerImpl3.inserting) {
                composerImpl3.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl3.useNode();
            }
            Updater.m259setimpl(composerImpl3, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Updater.m257initimpl(composerImpl3, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Updater.m258reconcileimpl(composerImpl3, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
            Updater.m259setimpl(composerImpl3, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            composerImpl3.startReplaceGroup(2025715747);
            Iterator it = list.iterator();
            int i3 = 0;
            ComposerImpl composerImpl4 = composerImpl3;
            while (it.hasNext()) {
                Object next = it.next();
                int i4 = i3 + 1;
                Iterator it2 = it;
                if (i3 < 0) {
                    UnsignedKt.throwIndexOverflow();
                    throw null;
                }
                int iIntValue2 = ((Number) next).intValue();
                if (i3 > 0) {
                    composerImpl4.startReplaceGroup(-1551032739);
                    KitKt.Hairline(null, composerImpl4, 0);
                    composerImpl4.end(false);
                } else {
                    composerImpl4.startReplaceGroup(-1195141745);
                    composerImpl4.end(false);
                }
                boolean z14 = i3 < i2 ? z13 : false;
                boolean z15 = i3 == i2 ? z13 : false;
                boolean z16 = i3 > i2 ? z13 : false;
                int i5 = i2;
                boolean z17 = z14;
                boolean z18 = z15;
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth(companion2, 1.0f), "ue_dl_stage_" + i3);
                ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), horizontal2, composerImpl4, 6);
                float f3 = f2;
                int iHashCode2 = Long.hashCode(composerImpl4.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl4.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl4, modifierTestTag);
                ComposeUiNode.Companion.getClass();
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
                composerImpl4.startReusableNode();
                if (composerImpl4.inserting) {
                    composerImpl4.createNode(layoutNode$Companion$Constructor$2);
                } else {
                    composerImpl4.useNode();
                }
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                Updater.m259setimpl(composerImpl4, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
                Integer numValueOf = Integer.valueOf(iHashCode2);
                long j8 = j6;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
                Updater.m257initimpl(composerImpl4, numValueOf, composeUiNode$Companion$SetModifier$3);
                OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                Updater.m258reconcileimpl(composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$1);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
                Updater.m259setimpl(composerImpl4, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
                long j9 = j7;
                Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion2, 1.0f);
                WorkflowState workflowState2 = workflowState;
                RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), Alignment.Companion.CenterVertically, composerImpl4, 54);
                DownloadState downloadState3 = downloadState2;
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
                if (z17) {
                    composerImpl4.startReplaceGroup(-1889788438);
                    Modifier modifierM38backgroundbw27NRU = ImageKt.m38backgroundbw27NRU(SizeKt.m132size3ABfNKs(companion2, 22.0f), ColorKt.Success, RoundedCornerShapeKt.CircleShape);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                    int iHashCode4 = Long.hashCode(composerImpl4.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl4.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl4, modifierM38backgroundbw27NRU);
                    composerImpl4.startReusableNode();
                    if (composerImpl4.inserting) {
                        composerImpl4.createNode(layoutNode$Companion$Constructor$2);
                    } else {
                        composerImpl4.useNode();
                    }
                    Updater.m259setimpl(composerImpl4, measurePolicyMaybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl4, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode4, composerImpl4, composeUiNode$Companion$SetModifier$3, composerImpl4, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl4, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$4);
                    ComposerImpl composerImpl5 = composerImpl4;
                    IconKt.m225Iconww6aTOc(androidx.compose.ui.geometry.SizeKt.getCheck(), null, SizeKt.m132size3ABfNKs(companion2, 14.0f), ColorKt.CanvasSurface, composerImpl5, 3504, 0);
                    ComposerImpl composerImpl6 = composerImpl5;
                    composerImpl6.end(z13);
                    composerImpl6.end(false);
                    z = false;
                    composerImpl = composerImpl6;
                } else {
                    ComposerImpl composerImpl7 = composerImpl4;
                    if (z18) {
                        composerImpl7.startReplaceGroup(1546504777);
                        if (z8) {
                            j = ColorKt.Danger;
                        } else {
                            j = (z9 || z10 || z11) ? ColorKt.Warning : ColorKt.Brand;
                        }
                        Modifier modifierM132size3ABfNKs = SizeKt.m132size3ABfNKs(companion2, 22.0f);
                        BorderStroke borderStrokeM36BorderStrokecXLIe8U = ImageKt.m36BorderStrokecXLIe8U(2.5f, j);
                        RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
                        Modifier modifierM40borderziNgDLE = ImageKt.m40borderziNgDLE(modifierM132size3ABfNKs, borderStrokeM36BorderStrokecXLIe8U.width, borderStrokeM36BorderStrokecXLIe8U.brush, roundedCornerShape);
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                        long j10 = j;
                        int iHashCode5 = Long.hashCode(composerImpl7.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = composerImpl7.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier5 = AbsoluteAlignment.materializeModifier(composerImpl7, modifierM40borderziNgDLE);
                        composerImpl7.startReusableNode();
                        if (composerImpl7.inserting) {
                            composerImpl7.createNode(layoutNode$Companion$Constructor$2);
                        } else {
                            composerImpl7.useNode();
                        }
                        Updater.m259setimpl(composerImpl7, measurePolicyMaybeCachedBoxMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                        Updater.m259setimpl(composerImpl7, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, composeUiNode$Companion$SetModifier$2);
                        ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode5, composerImpl7, composeUiNode$Companion$SetModifier$3, composerImpl7, ownerSnapshotObserver$onCommitAffectingLayout$1);
                        Updater.m259setimpl(composerImpl7, modifierMaterializeModifier5, composeUiNode$Companion$SetModifier$4);
                        z = false;
                        BoxKt.Box(ImageKt.m38backgroundbw27NRU(SizeKt.m132size3ABfNKs(companion2, 8.0f), j10, roundedCornerShape), composerImpl7, 0);
                        composerImpl7.end(true);
                        composerImpl7.end(false);
                        composerImpl = composerImpl7;
                    } else {
                        composerImpl7.startReplaceGroup(-1889750825);
                        Modifier modifierM132size3ABfNKs2 = SizeKt.m132size3ABfNKs(companion2, 22.0f);
                        BorderStroke borderStrokeM36BorderStrokecXLIe8U2 = ImageKt.m36BorderStrokecXLIe8U(2.0f, ColorKt.Outline);
                        Modifier modifierM40borderziNgDLE2 = ImageKt.m40borderziNgDLE(modifierM132size3ABfNKs2, borderStrokeM36BorderStrokecXLIe8U2.width, borderStrokeM36BorderStrokecXLIe8U2.brush, RoundedCornerShapeKt.CircleShape);
                        z = false;
                        BoxKt.Box(modifierM40borderziNgDLE2, composerImpl7, 0);
                        composerImpl7.end(false);
                        composerImpl = composerImpl7;
                    }
                }
                String strStringResource = DpKt.stringResource(iIntValue2, composerImpl);
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
                if (z18) {
                    composerImpl.startReplaceGroup(-1889740297);
                    textStyle = ButtonKt.getTypography(composerImpl).titleSmall;
                } else {
                    composerImpl.startReplaceGroup(-1889738985);
                    textStyle = ButtonKt.getTypography(composerImpl).bodyMedium;
                }
                composerImpl.end(z);
                TextKt.m246TextNvy7gAk(strStringResource, layoutWeightElement, z16 ? ColorKt.Muted : ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl, 0, 0, 131064);
                if (z17) {
                    composerImpl.startReplaceGroup(1547836816);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_dl_badge_done, composerImpl), OffsetKt.m119paddingVpY3zN4(ImageKt.m38backgroundbw27NRU(companion2, ColorKt.SuccessContainer, ShapeKt.TagShape), 8.0f, 3.0f), ColorKt.Success, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ButtonKt.getTypography(composerImpl).labelSmall, composerImpl, 384, 27648, 106488);
                    composerImpl.end(false);
                    composerImpl2 = composerImpl;
                } else if (z16) {
                    composerImpl.startReplaceGroup(1548359507);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_dl_badge_wait, composerImpl), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ButtonKt.getTypography(composerImpl).labelSmall, composerImpl, 384, 27648, 106490);
                    composerImpl.end(false);
                    composerImpl2 = composerImpl;
                } else if (z8 || z10 || z9 || z12) {
                    composerImpl.startReplaceGroup(1549172358);
                    if (z8) {
                        composerImpl.startReplaceGroup(-1889686280);
                        triple = new Triple(DpKt.stringResource(R.string.ue_dl_badge_error, composerImpl), Color.m345boximpl(ColorKt.DangerContainer), Color.m345boximpl(ColorKt.Danger));
                        composerImpl.end(false);
                    } else if (z10) {
                        composerImpl.startReplaceGroup(-1889682023);
                        triple = new Triple(DpKt.stringResource(R.string.ue_dl_badge_wifi, composerImpl), Color.m345boximpl(ColorKt.WarningContainer), Color.m345boximpl(ColorKt.Warning));
                        composerImpl.end(false);
                    } else if (z9) {
                        composerImpl.startReplaceGroup(-1889677893);
                        triple = new Triple(DpKt.stringResource(R.string.ue_dl_badge_paused, composerImpl), Color.m345boximpl(ColorKt.WarningContainer), Color.m345boximpl(ColorKt.Warning));
                        composerImpl.end(false);
                    } else {
                        composerImpl.startReplaceGroup(-1889673832);
                        triple = new Triple(DpKt.stringResource(R.string.ue_dl_badge_running, composerImpl), Color.m345boximpl(ColorKt.BrandContainer), Color.m345boximpl(ColorKt.Brand));
                        composerImpl.end(false);
                    }
                    ComposerImpl composerImpl8 = composerImpl;
                    TextKt.m246TextNvy7gAk((String) triple.first, OffsetKt.m119paddingVpY3zN4(ImageKt.m38backgroundbw27NRU(companion2, ((Color) triple.second).value, ShapeKt.TagShape), 9.0f, 3.0f), ((Color) triple.third).value, 0L, FontWeight.Bold, null, 0L, null, 0L, 0, false, 1, 0, ButtonKt.getTypography(composerImpl8).labelSmall.merge(WorkflowUiKt.Tabular), composerImpl8, 1572864, 27648, 106424);
                    ComposerImpl composerImpl9 = composerImpl8;
                    composerImpl9.end(false);
                    composerImpl2 = composerImpl9;
                } else {
                    composerImpl.startReplaceGroup(1548805194);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.progress_percent, new Object[]{Integer.valueOf((int) (100.0f * f3))}, composerImpl), null, ColorKt.Brand, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ButtonKt.getTypography(composerImpl).headlineSmall.merge(WorkflowUiKt.Tabular), composerImpl, 384, 0, 131066);
                    composerImpl.end(false);
                    composerImpl2 = composerImpl;
                }
                composerImpl2.end(true);
                if (z18) {
                    composerImpl2.startReplaceGroup(1539077067);
                    if (z8) {
                        j2 = ColorKt.Danger;
                    } else {
                        j2 = (z9 || z10 || z11) ? ColorKt.Warning : ColorKt.Brand;
                    }
                    long j11 = j2;
                    Modifier modifierM122paddingqDBjuR0$default = OffsetKt.m122paddingqDBjuR0$default(SizeKt.fillMaxWidth(companion2, 1.0f), 34.0f, 0.0f, 0.0f, 0.0f, 14);
                    horizontal = horizontal2;
                    ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(6.0f), horizontal, composerImpl2, 6);
                    Modifier.Companion companion3 = companion2;
                    int iHashCode6 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope6 = composerImpl2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier6 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierM122paddingqDBjuR0$default);
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$2);
                    } else {
                        composerImpl2.useNode();
                    }
                    Updater.m259setimpl(composerImpl2, columnMeasurePolicy3, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope6, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode6, composerImpl2, composeUiNode$Companion$SetModifier$3, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier6, composeUiNode$Companion$SetModifier$4);
                    companion = companion3;
                    Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.m126height3ABfNKs(SizeKt.fillMaxWidth(companion, 1.0f), 6.0f), "progress");
                    NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                    if (z12) {
                        composerImpl2.startReplaceGroup(1454291052);
                        ProgressIndicatorKt.m235LinearProgressIndicatorrIrjwxo(modifierTestTag2, j11, ColorKt.Separator, 1, 0.0f, composerImpl2, 24966, 0);
                        composerImpl2.end(false);
                        f = f3;
                    } else {
                        composerImpl2.startReplaceGroup(1454741606);
                        boolean zChanged2 = composerImpl2.changed(f);
                        Object objRememberedValue2 = composerImpl2.rememberedValue();
                        if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                            f = f3;
                            obj3 = objRememberedValue2;
                            UeWorkflowUiKt$$ExternalSyntheticLambda213 ueWorkflowUiKt$$ExternalSyntheticLambda213 = new UeWorkflowUiKt$$ExternalSyntheticLambda213();
                            ueWorkflowUiKt$$ExternalSyntheticLambda213.f$0 = f;
                            VarHandle.storeStoreFence();
                            composerImpl2.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda213);
                            obj3 = ueWorkflowUiKt$$ExternalSyntheticLambda213;
                        }
                        Function0 function0 = (Function0) obj3;
                        long j12 = ColorKt.Separator;
                        Object objRememberedValue3 = composerImpl2.rememberedValue();
                        if (objRememberedValue3 == neverEqualPolicy) {
                            objRememberedValue3 = new KitKt$$ExternalSyntheticLambda0((byte) 26);
                            composerImpl2.updateRememberedValue(objRememberedValue3);
                        }
                        ProgressIndicatorKt.m234LinearProgressIndicatorGJbTh5U(function0, modifierTestTag2, j11, j12, 1, 0.0f, (Function1) objRememberedValue3, composerImpl2, 1772592, 0);
                        composerImpl2.end(false);
                    }
                    downloadState = downloadState3;
                    if (Intrinsics.areEqual(downloadState3 != null ? downloadState.stage : null, "downloading") && downloadState.bytesPerSecond > 0) {
                        composerImpl2.startReplaceGroup(-507237836);
                        long j13 = downloadState.total - downloadState.done;
                        if (j13 < 0) {
                            j13 = 0;
                        }
                        strRemainingText = WorkflowUiKt.remainingText(j13 / downloadState.bytesPerSecond, composerImpl2);
                        composerImpl2.end(false);
                        workflowState = workflowState2;
                    } else if (downloadState != null || j5 <= 0) {
                        workflowState = workflowState2;
                        composerImpl2.startReplaceGroup(1455872547);
                        composerImpl2.end(false);
                        strRemainingText = null;
                    } else {
                        composerImpl2.startReplaceGroup(1455803759);
                        workflowState = workflowState2;
                        Long lEtaSeconds = WorkflowUiKt.etaSeconds(workflowState.prepDone, workflowState.prepTotal, SystemClock.elapsedRealtime() - j5);
                        if (lEtaSeconds == null) {
                            composerImpl2.startReplaceGroup(1455803758);
                            z4 = false;
                            composerImpl2.end(false);
                            strRemainingText = null;
                        } else {
                            z4 = false;
                            composerImpl2.startReplaceGroup(1455803759);
                            strRemainingText = WorkflowUiKt.remainingText(lEtaSeconds.longValue(), composerImpl2);
                            composerImpl2.end(false);
                        }
                        composerImpl2.end(z4);
                    }
                    composerImpl2.startReplaceGroup(-507222401);
                    ListBuilder listBuilderCreateListBuilder = UnsignedKt.createListBuilder();
                    if (j8 > 0) {
                        composerImpl2.startReplaceGroup(2024383014);
                        j3 = j8;
                        listBuilderCreateListBuilder.add(DpKt.stringResource(R.string.prepare_bytes, new Object[]{WorkflowUiKt.gigabytes(j9, composerImpl2), WorkflowUiKt.gigabytes(j3, composerImpl2)}, composerImpl2));
                        z5 = false;
                    } else {
                        j3 = j8;
                        z5 = false;
                        composerImpl2.startReplaceGroup(-2033852615);
                    }
                    composerImpl2.end(z5);
                    j8 = j3;
                    if (Intrinsics.areEqual(downloadState != null ? downloadState.stage : null, "downloading")) {
                        if (downloadState.bytesPerSecond > 0) {
                            composerImpl2.startReplaceGroup(2024389334);
                            z6 = false;
                            listBuilderCreateListBuilder.add(WorkflowUiKt.fileSize(downloadState.bytesPerSecond, composerImpl2, 0).concat("/s"));
                        } else {
                            i = -2033852615;
                        }
                        composerImpl2.end(z6);
                        if (strRemainingText != null) {
                            listBuilderCreateListBuilder.add(strRemainingText);
                        }
                        listBuilderBuild = UnsignedKt.build(listBuilderCreateListBuilder);
                        composerImpl2.end(z6);
                        if (listBuilderBuild.isEmpty()) {
                            z7 = false;
                            composerImpl2.startReplaceGroup(1090820392);
                        } else {
                            composerImpl2.startReplaceGroup(1456455658);
                            TextKt.m246TextNvy7gAk(CollectionsKt.joinToString$default(listBuilderBuild, " · ", null, null, null, 62), TestTagKt.testTag(companion, "prepare_eta"), ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ButtonKt.getTypography(composerImpl2).bodyMedium.merge(WorkflowUiKt.Tabular), composerImpl2, 432, 0, 131064);
                            z7 = false;
                        }
                        composerImpl2.end(z7);
                        if (z10) {
                            composerImpl2.startReplaceGroup(1456919232);
                            TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.download_waiting_wifi, composerImpl2), null, ColorKt.Warning, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ButtonKt.getTypography(composerImpl2).bodySmall, composerImpl2, 384, 0, 131066);
                            String strStringResource2 = DpKt.stringResource(R.string.download_allow_mobile, composerImpl2);
                            long j14 = ColorKt.Canvas;
                            function1 = function3;
                            zChanged = composerImpl2.changed(function1);
                            objRememberedValue = composerImpl2.rememberedValue();
                            if (zChanged || objRememberedValue == neverEqualPolicy) {
                                obj4 = objRememberedValue;
                                UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda8 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 5);
                                ueWorkflowUiKt$$ExternalSyntheticLambda8.f$0 = function1;
                                VarHandle.storeStoreFence();
                                composerImpl2.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda8);
                                obj4 = ueWorkflowUiKt$$ExternalSyntheticLambda8;
                            }
                            KitKt.m679SecondaryButtonfWhpE4E(strStringResource2, null, false, j14, null, (Function0) obj4, composerImpl2, 3072, 22);
                            z2 = false;
                            composerImpl2.end(false);
                        } else {
                            function1 = function3;
                            if (z9) {
                                composerImpl2.startReplaceGroup(1457352147);
                                TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_dl_paused_hint, composerImpl2), null, ColorKt.Warning, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ButtonKt.getTypography(composerImpl2).bodySmall, composerImpl2, 384, 0, 131066);
                                z2 = false;
                                composerImpl2.end(false);
                            } else {
                                z2 = false;
                                if (!z11 || z8) {
                                    composerImpl2.startReplaceGroup(1457573518);
                                    if (downloadState != null || (uiTextCustomer = UiTextKt.customer(downloadState.getDisplayText())) == null) {
                                        context = context3;
                                        strResolve = null;
                                    } else {
                                        context = context3;
                                        strResolve = uiTextCustomer.resolve(context);
                                    }
                                    if (strResolve == null) {
                                        strResolve = "";
                                    }
                                    str = strResolve;
                                    if (StringsKt.isBlank(str)) {
                                        z2 = false;
                                        composerImpl2.startReplaceGroup(1090820392);
                                    } else {
                                        composerImpl2.startReplaceGroup(1457733912);
                                        TextStyle textStyle2 = ButtonKt.getTypography(composerImpl2).bodySmall;
                                        if (z8) {
                                            j4 = ColorKt.Danger;
                                        } else {
                                            j4 = ColorKt.Warning;
                                        }
                                        TextKt.m246TextNvy7gAk(str, null, j4, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle2, composerImpl2, 0, 0, 131066);
                                        z2 = false;
                                    }
                                    composerImpl2.end(z2);
                                    composerImpl2.end(z2);
                                } else {
                                    composerImpl2.startReplaceGroup(1090820392);
                                    composerImpl2.end(false);
                                }
                                z3 = true;
                                composerImpl2.end(true);
                            }
                        }
                        context = context3;
                        z3 = true;
                        composerImpl2.end(true);
                    } else {
                        i = -2033852615;
                    }
                    z6 = false;
                    composerImpl2.startReplaceGroup(i);
                    composerImpl2.end(z6);
                    if (strRemainingText != null) {
                        listBuilderCreateListBuilder.add(strRemainingText);
                    }
                    listBuilderBuild = UnsignedKt.build(listBuilderCreateListBuilder);
                    composerImpl2.end(z6);
                    if (listBuilderBuild.isEmpty()) {
                        composerImpl2.startReplaceGroup(1456455658);
                        TextKt.m246TextNvy7gAk(CollectionsKt.joinToString$default(listBuilderBuild, " · ", null, null, null, 62), TestTagKt.testTag(companion, "prepare_eta"), ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ButtonKt.getTypography(composerImpl2).bodyMedium.merge(WorkflowUiKt.Tabular), composerImpl2, 432, 0, 131064);
                        z7 = false;
                    } else {
                        z7 = false;
                        composerImpl2.startReplaceGroup(1090820392);
                    }
                    composerImpl2.end(z7);
                    if (z10) {
                        composerImpl2.startReplaceGroup(1456919232);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.download_waiting_wifi, composerImpl2), null, ColorKt.Warning, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ButtonKt.getTypography(composerImpl2).bodySmall, composerImpl2, 384, 0, 131066);
                        String strStringResource3 = DpKt.stringResource(R.string.download_allow_mobile, composerImpl2);
                        long j15 = ColorKt.Canvas;
                        function1 = function3;
                        zChanged = composerImpl2.changed(function1);
                        objRememberedValue = composerImpl2.rememberedValue();
                        if (zChanged) {
                            obj4 = objRememberedValue;
                            UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda9 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 5);
                            ueWorkflowUiKt$$ExternalSyntheticLambda9.f$0 = function1;
                            VarHandle.storeStoreFence();
                            composerImpl2.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda9);
                            obj4 = ueWorkflowUiKt$$ExternalSyntheticLambda9;
                        } else {
                            obj4 = objRememberedValue;
                            UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda10 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 5);
                            ueWorkflowUiKt$$ExternalSyntheticLambda10.f$0 = function1;
                            VarHandle.storeStoreFence();
                            composerImpl2.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda10);
                            obj4 = ueWorkflowUiKt$$ExternalSyntheticLambda10;
                        }
                        KitKt.m679SecondaryButtonfWhpE4E(strStringResource3, null, false, j15, null, (Function0) obj4, composerImpl2, 3072, 22);
                        z2 = false;
                        composerImpl2.end(false);
                    } else {
                        function1 = function3;
                        if (z9) {
                            composerImpl2.startReplaceGroup(1457352147);
                            TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_dl_paused_hint, composerImpl2), null, ColorKt.Warning, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ButtonKt.getTypography(composerImpl2).bodySmall, composerImpl2, 384, 0, 131066);
                            z2 = false;
                            composerImpl2.end(false);
                        } else {
                            z2 = false;
                            if (z11) {
                            }
                            composerImpl2.startReplaceGroup(1457573518);
                            if (downloadState != null) {
                                context = context3;
                                strResolve = null;
                            } else {
                                context = context3;
                                strResolve = null;
                            }
                            if (strResolve == null) {
                                strResolve = "";
                            }
                            str = strResolve;
                            if (StringsKt.isBlank(str)) {
                                composerImpl2.startReplaceGroup(1457733912);
                                TextStyle textStyle3 = ButtonKt.getTypography(composerImpl2).bodySmall;
                                if (z8) {
                                    j4 = ColorKt.Danger;
                                } else {
                                    j4 = ColorKt.Warning;
                                }
                                TextKt.m246TextNvy7gAk(str, null, j4, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle3, composerImpl2, 0, 0, 131066);
                                z2 = false;
                            } else {
                                z2 = false;
                                composerImpl2.startReplaceGroup(1090820392);
                            }
                            composerImpl2.end(z2);
                            composerImpl2.end(z2);
                            z3 = true;
                            composerImpl2.end(true);
                        }
                    }
                    context = context3;
                    z3 = true;
                    composerImpl2.end(true);
                } else {
                    companion = companion2;
                    context = context3;
                    function1 = function3;
                    f = f3;
                    workflowState = workflowState2;
                    downloadState = downloadState3;
                    horizontal = horizontal2;
                    z2 = false;
                    z3 = true;
                    composerImpl2.startReplaceGroup(1176131609);
                }
                composerImpl2.end(z2);
                composerImpl2.end(z3);
                companion2 = companion;
                composerImpl4 = composerImpl2;
                function3 = function1;
                z13 = z3;
                context3 = context;
                horizontal2 = horizontal;
                f2 = f;
                it = it2;
                i3 = i4;
                i2 = i5;
                j7 = j9;
                downloadState2 = downloadState;
                j6 = j8;
            }
            ComposerImpl composerImpl10 = composerImpl4;
            composerImpl10.end(false);
            composerImpl10.end(z13);
        } else {
            composerImpl3.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
