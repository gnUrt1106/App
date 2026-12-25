package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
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
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.Headers;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda89 implements Function2 {
    public /* synthetic */ long f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ String f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ boolean f$8;
    public /* synthetic */ boolean f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        float f;
        Object obj3;
        long j;
        BorderStroke borderStrokeM36BorderStrokecXLIe8U;
        boolean z;
        boolean z2;
        boolean z3;
        ComposerImpl composerImpl;
        long j2 = this.f$0;
        Function1 function1 = this.f$1;
        boolean z4 = this.f$2;
        int i = this.f$3;
        String str = this.f$4;
        int i2 = this.f$5;
        String str2 = this.f$6;
        boolean z5 = this.f$7;
        boolean z6 = this.f$8;
        boolean z7 = this.f$9;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        ComposerImpl composerImpl2 = (ComposerImpl) composer;
        if (composerImpl2.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion, 12.0f, 10.0f);
            Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_4 = OffsetKt.m123spacedBy0680j_4(8.0f);
            BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$SpacedAlignedM123spacedBy0680j_4, horizontal, composerImpl2, 6);
            int iHashCode = Long.hashCode(composerImpl2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl2, modifierM119paddingVpY3zN4);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl2.startReusableNode();
            if (composerImpl2.inserting) {
                composerImpl2.createNode(layoutNode$Companion$Constructor$1);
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
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(10.0f), Alignment.Companion.CenterVertically, composerImpl2, 54);
            int iHashCode2 = Long.hashCode(composerImpl2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierFillMaxWidth);
            composerImpl2.startReusableNode();
            if (composerImpl2.inserting) {
                composerImpl2.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl2.useNode();
            }
            Updater.m259setimpl(composerImpl2, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl2, composeUiNode$Companion$SetModifier$3, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl2, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
            ImageVector imageVectorBuild = androidx.compose.ui.geometry.SizeKt._arrowUpward;
            if (imageVectorBuild != null) {
                f = 20.0f;
            } else {
                ImageVector.Builder builder = new ImageVector.Builder("Filled.ArrowUpward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i3 = VectorKt.$r8$clinit;
                SolidColor solidColor = new SolidColor(Color.Black);
                Headers.Builder builder2 = new Headers.Builder((byte) 1);
                builder2.moveTo(4.0f, 12.0f);
                builder2.lineToRelative(1.41f, 1.41f);
                builder2.lineTo(11.0f, 7.83f);
                f = 20.0f;
                builder2.verticalLineTo(20.0f);
                builder2.horizontalLineToRelative(2.0f);
                builder2.verticalLineTo(7.83f);
                builder2.lineToRelative(5.58f, 5.59f);
                builder2.lineTo(20.0f, 12.0f);
                builder2.lineToRelative(-8.0f, -8.0f);
                builder2.lineToRelative(-8.0f, 8.0f);
                builder2.close();
                builder.m416addPathoIyEayM(builder2.namesAndValues, 0, "", solidColor, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
                imageVectorBuild = builder.build();
                androidx.compose.ui.geometry.SizeKt._arrowUpward = imageVectorBuild;
            }
            ImageVector imageVector = imageVectorBuild;
            Modifier modifierM132size3ABfNKs = SizeKt.m132size3ABfNKs(companion, f);
            long j3 = ColorKt.Warning;
            IconKt.m225Iconww6aTOc(imageVector, null, modifierM132size3ABfNKs, j3, composerImpl2, 3504, 0);
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(2.0f), horizontal, composerImpl2, 6);
            int iHashCode3 = Long.hashCode(composerImpl2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl2, layoutWeightElement);
            composerImpl2.startReusableNode();
            if (composerImpl2.inserting) {
                composerImpl2.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl2.useNode();
            }
            Updater.m259setimpl(composerImpl2, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl2, composeUiNode$Companion$SetModifier$3, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl2, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
            String strStringResource = DpKt.stringResource(i, new Object[]{str}, composerImpl2);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            TextStyle textStyle = ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).titleSmall;
            FontWeight fontWeight = FontWeight.SemiBold;
            long j4 = ColorKt.Ink;
            TextKt.m246TextNvy7gAk(strStringResource, null, j4, 0L, fontWeight, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl2, 1573248, 0, 131002);
            String strStringResource2 = DpKt.stringResource(i2, composerImpl2);
            TextStyle textStyle2 = ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).bodySmall;
            if (!z4) {
                j4 = ColorKt.Muted;
            }
            TextKt.m246TextNvy7gAk(strStringResource2, null, j4, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle2, composerImpl2, 0, 0, 131066);
            composerImpl2.end(true);
            boolean zChanged = composerImpl2.changed(function1);
            Object objRememberedValue = composerImpl2.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                obj3 = objRememberedValue;
                UeWorkflowUiKt$$ExternalSyntheticLambda8 ueWorkflowUiKt$$ExternalSyntheticLambda8 = new UeWorkflowUiKt$$ExternalSyntheticLambda8((byte) 1);
                ueWorkflowUiKt$$ExternalSyntheticLambda8.f$0 = function1;
                VarHandle.storeStoreFence();
                composerImpl2.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda8);
                obj3 = ueWorkflowUiKt$$ExternalSyntheticLambda8;
            }
            obj3 = objRememberedValue;
            Function0 function0 = (Function0) obj3;
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m128heightInVpY3zN4$default(companion, 48.0f, 0.0f, 2), "ue_upgrade_hint_update_btn");
            RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
            long j5 = z4 ? ColorKt.CanvasSurface : ColorKt.BrandContainer;
            if (z4) {
                j = j3;
                borderStrokeM36BorderStrokecXLIe8U = ImageKt.m36BorderStrokecXLIe8U(1.0f, androidx.compose.ui.graphics.ColorKt.Color(Color.m352getRedimpl(j), Color.m351getGreenimpl(j), Color.m349getBlueimpl(j), 0.32f, Color.m350getColorSpaceimpl(j)));
            } else {
                j = j3;
                borderStrokeM36BorderStrokecXLIe8U = null;
            }
            SurfaceKt.m243Surfaceo_FOJdg(function0, modifierTestTag, false, roundedCornerShape, j5, 0L, 0.0f, borderStrokeM36BorderStrokecXLIe8U, null, KitKt.lambda$1205048821, composerImpl2, 48, 740);
            ComposerImpl composerImpl3 = composerImpl2;
            composerImpl3.end(true);
            long j6 = j;
            ButtonKt.m217HorizontalDivider9IZ8Weo(null, 0.5f, j2, composerImpl3, 48, 1);
            ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(4.0f), horizontal, composerImpl3, 6);
            int iHashCode4 = Long.hashCode(composerImpl3.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl3.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl3, companion);
            composerImpl3.startReusableNode();
            if (composerImpl3.inserting) {
                composerImpl3.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl3.useNode();
            }
            Updater.m259setimpl(composerImpl3, columnMeasurePolicy3, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode4, composerImpl3, composeUiNode$Companion$SetModifier$3, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl3, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$4);
            String strStringResource3 = DpKt.stringResource(R.string.ue_upgrade_hint_ceiling, new Object[]{str2}, composerImpl3);
            TextStyle textStyle3 = ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).bodySmall;
            long j7 = ColorKt.Muted;
            TextKt.m246TextNvy7gAk(strStringResource3, null, j7, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle3, composerImpl3, 384, 0, 131066);
            if (z5) {
                composerImpl3.startReplaceGroup(-1081322918);
                TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_upgrade_hint_trial_tip, composerImpl3), null, j7, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl3, 384, 0, 131066);
                z = false;
            } else {
                z = false;
                composerImpl3.startReplaceGroup(-1094376460);
            }
            composerImpl3.end(z);
            if (z6) {
                composerImpl3.startReplaceGroup(-1081029720);
                TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_upgrade_hint_active_order, composerImpl3), TestTagKt.testTag(companion, "ue_upgrade_hint_active_order"), j6, 0L, FontWeight.Medium, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl3, 1573296, 0, 131000);
                z2 = false;
            } else {
                z2 = false;
                composerImpl3.startReplaceGroup(-1094376460);
            }
            composerImpl3.end(z2);
            if (z7) {
                composerImpl3.startReplaceGroup(-1080612336);
                OffsetKt.Spacer(composerImpl3, SizeKt.m126height3ABfNKs(companion, 2.0f));
                UeWorkflowUiKt.UeSupportChannelsRow(function1, null, true, R.string.ue_support_direct_copy_label, composerImpl3, 384, 2);
                composerImpl = composerImpl3;
                z3 = false;
            } else {
                z3 = false;
                composerImpl3.startReplaceGroup(-1094376460);
                composerImpl = composerImpl3;
            }
            composerImpl.end(z3);
            composerImpl.end(true);
            composerImpl.end(true);
        } else {
            composerImpl2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
