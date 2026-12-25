package com.xuannguyen.cmtoppo.ui;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.BoxKt;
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
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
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
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import com.xuannguyen.cmtoppo.service.UsdtWallet;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda351 implements Function2 {
    public /* synthetic */ ServiceReceipt f$0;
    public /* synthetic */ WorkflowState f$1;
    public /* synthetic */ UsdtWallet f$10;
    public /* synthetic */ Function2 f$11;
    public /* synthetic */ Bitmap f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ MutableState f$5;
    public /* synthetic */ MutableState f$6;
    public /* synthetic */ CoroutineScope f$7;
    public /* synthetic */ Context f$8;
    public /* synthetic */ String f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1;
        ServiceReceipt serviceReceipt = this.f$0;
        RomProfile romProfile = this.f$1.profile;
        Bitmap bitmap = this.f$2;
        String str = this.f$3;
        boolean z3 = this.f$4;
        MutableState mutableState = this.f$5;
        MutableState mutableState2 = this.f$6;
        CoroutineScope coroutineScope = this.f$7;
        Context context = this.f$8;
        String str2 = this.f$9;
        UsdtWallet usdtWallet = this.f$10;
        Function2 function2 = this.f$11;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM118padding3ABfNKs = OffsetKt.m118padding3ABfNKs(companion, 14.0f);
            Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_4 = OffsetKt.m123spacedBy0680j_4(10.0f);
            BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$SpacedAlignedM123spacedBy0680j_4, horizontal, composerImpl, 6);
            int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierM118padding3ABfNKs);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$2);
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
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), Alignment.Companion.CenterVertically, composerImpl, 54);
            int iHashCode2 = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl, modifierFillMaxWidth);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$2);
            } else {
                composerImpl.useNode();
            }
            Updater.m259setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
            LayoutWeightElement layoutWeightElementM = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4, 1.0f, true);
            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(6.0f), horizontal, composerImpl, 6);
            int iHashCode3 = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl, layoutWeightElementM);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$2);
            } else {
                composerImpl.useNode();
            }
            Updater.m259setimpl(composerImpl, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            TextStyle textStyle = ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall;
            long j = ColorKt.Muted;
            boolean z4 = false;
            TextKt.m246TextNvy7gAk(str, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl, 384, 0, 131066);
            Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_5 = OffsetKt.m123spacedBy0680j_4(8.0f);
            Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_6 = OffsetKt.m123spacedBy0680j_4(4.0f);
            WorkflowUiKt$$ExternalSyntheticLambda158 workflowUiKt$$ExternalSyntheticLambda158 = new WorkflowUiKt$$ExternalSyntheticLambda158((byte) 7);
            workflowUiKt$$ExternalSyntheticLambda158.f$0 = str2;
            workflowUiKt$$ExternalSyntheticLambda158.f$1 = usdtWallet;
            VarHandle.storeStoreFence();
            OffsetKt.FlowRow(null, arrangement$SpacedAlignedM123spacedBy0680j_5, arrangement$SpacedAlignedM123spacedBy0680j_6, null, 0, 0, Thread_jvmKt.rememberComposableLambda(1279522792, workflowUiKt$$ExternalSyntheticLambda158, composerImpl), composerImpl, 1573296, 57);
            if (z3) {
                composerImpl.startReplaceGroup(2110448970);
                TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_act_checking_free_history, composerImpl), null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl, 384, 0, 131066);
                composerImpl.end(false);
            } else {
                j = j;
                if (romProfile.getSuperSync() && serviceReceipt == null) {
                    composerImpl.startReplaceGroup(2110777291);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_act_super_sync_free_hint, composerImpl), null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl, 384, 0, 131066);
                } else {
                    composerImpl.startReplaceGroup(1692481023);
                }
                composerImpl.end(false);
            }
            boolean z5 = (bitmap == null || ((Boolean) mutableState.getValue()).booleanValue()) ? false : true;
            RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
            long j2 = ColorKt.BrandContainer;
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m128heightInVpY3zN4$default(companion, 48.0f, 0.0f, 2), "usdt_save_qr");
            boolean zChanged = composerImpl.changed(mutableState) | composerImpl.changed(mutableState2) | composerImpl.changedInstance(coroutineScope) | composerImpl.changedInstance(context) | composerImpl.changedInstance(bitmap);
            Object objRememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            Object obj3 = objRememberedValue;
            if (zChanged || objRememberedValue == neverEqualPolicy) {
                WorkflowUiKt$$ExternalSyntheticLambda16 workflowUiKt$$ExternalSyntheticLambda16 = new WorkflowUiKt$$ExternalSyntheticLambda16((byte) 4);
                workflowUiKt$$ExternalSyntheticLambda16.f$1 = coroutineScope;
                workflowUiKt$$ExternalSyntheticLambda16.f$2 = mutableState;
                workflowUiKt$$ExternalSyntheticLambda16.f$3 = mutableState2;
                workflowUiKt$$ExternalSyntheticLambda16.f$4 = context;
                workflowUiKt$$ExternalSyntheticLambda16.f$5 = bitmap;
                VarHandle.storeStoreFence();
                composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda16);
                obj3 = workflowUiKt$$ExternalSyntheticLambda16;
            }
            WorkflowUiKt$$ExternalSyntheticLambda45 workflowUiKt$$ExternalSyntheticLambda45 = new WorkflowUiKt$$ExternalSyntheticLambda45((byte) 3);
            workflowUiKt$$ExternalSyntheticLambda45.f$0 = mutableState;
            VarHandle.storeStoreFence();
            SurfaceKt.m243Surfaceo_FOJdg((Function0) obj3, modifierTestTag, z5, roundedCornerShape, j2, 0L, 0.0f, null, null, Thread_jvmKt.rememberComposableLambda(-1288986162, workflowUiKt$$ExternalSyntheticLambda45, composerImpl), composerImpl, 24624, 992);
            composerImpl.end(true);
            if (bitmap != null) {
                composerImpl.startReplaceGroup(58573763);
                boolean zChanged2 = composerImpl.changed(bitmap);
                Object objRememberedValue2 = composerImpl.rememberedValue();
                if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                    objRememberedValue2 = new AndroidImageBitmap(bitmap);
                    composerImpl.updateRememberedValue(objRememberedValue2);
                }
                AndroidImageBitmap androidImageBitmap = (AndroidImageBitmap) objRememberedValue2;
                ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(3.0f), Alignment.Companion.CenterHorizontally, composerImpl, 54);
                int iHashCode4 = Long.hashCode(composerImpl.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl, companion);
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$2;
                    composerImpl.createNode(layoutNode$Companion$Constructor$1);
                } else {
                    layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$2;
                    composerImpl.useNode();
                }
                Updater.m259setimpl(composerImpl, columnMeasurePolicy3, composeUiNode$Companion$SetModifier$1);
                Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$2);
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode4, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                Updater.m259setimpl(composerImpl, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$4);
                long j3 = j;
                String strStringResource = DpKt.stringResource(R.string.usdt_wallet_qr, composerImpl);
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$3 = layoutNode$Companion$Constructor$1;
                Modifier modifierM39borderxT4_qwU = ImageKt.m39borderxT4_qwU(ImageKt.m38backgroundbw27NRU(SizeKt.m132size3ABfNKs(companion, 112.0f), ColorKt.CanvasSurface, roundedCornerShape), 1.0f, ColorKt.Separator, roundedCornerShape);
                boolean zChanged3 = composerImpl.changed(function2) | composerImpl.changedInstance(bitmap) | composerImpl.changed(strStringResource);
                Object objRememberedValue3 = composerImpl.rememberedValue();
                Object obj4 = objRememberedValue3;
                if (zChanged3 || objRememberedValue3 == neverEqualPolicy) {
                    UeWorkflowUiKt$$ExternalSyntheticLambda366 ueWorkflowUiKt$$ExternalSyntheticLambda366 = new UeWorkflowUiKt$$ExternalSyntheticLambda366((byte) 0);
                    ueWorkflowUiKt$$ExternalSyntheticLambda366.f$0 = function2;
                    ueWorkflowUiKt$$ExternalSyntheticLambda366.f$1 = bitmap;
                    ueWorkflowUiKt$$ExternalSyntheticLambda366.f$2 = strStringResource;
                    VarHandle.storeStoreFence();
                    composerImpl.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda366);
                    obj4 = ueWorkflowUiKt$$ExternalSyntheticLambda366;
                }
                Modifier modifierM118padding3ABfNKs2 = OffsetKt.m118padding3ABfNKs(ImageKt.m44clickableoSLSa3U$default(modifierM39borderxT4_qwU, false, null, null, (Function0) obj4, 15), 6.0f);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                int iHashCode5 = Long.hashCode(composerImpl.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = composerImpl.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier5 = AbsoluteAlignment.materializeModifier(composerImpl, modifierM118padding3ABfNKs2);
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.createNode(layoutNode$Companion$Constructor$3);
                } else {
                    composerImpl.useNode();
                }
                Updater.m259setimpl(composerImpl, measurePolicyMaybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, composeUiNode$Companion$SetModifier$2);
                ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode5, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                Updater.m259setimpl(composerImpl, modifierMaterializeModifier5, composeUiNode$Companion$SetModifier$4);
                ImageKt.m37Image5hnEew(androidImageBitmap, DpKt.stringResource(R.string.usdt_wallet_qr, composerImpl), TestTagKt.testTag(SizeKt.FillWholeMaxSize, "usdt_wallet_qr"), composerImpl, 384);
                composerImpl.end(true);
                TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_act_zoom_hint, composerImpl), null, j3, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).labelSmall, composerImpl, 384, 0, 131066);
                z = true;
                composerImpl.end(true);
                z4 = false;
            } else {
                z = true;
                composerImpl.startReplaceGroup(-361761995);
            }
            composerImpl.end(z4);
            composerImpl.end(z);
            if (serviceReceipt != null && serviceReceipt.discountReason.equals("prior_activation_free") && serviceReceipt.amount == 0) {
                composerImpl.startReplaceGroup(956441123);
                KitKt.m676Notice3IgeMak(DpKt.stringResource(KitKt.priorActivationFreeBadgeRes(romProfile.flow, true), composerImpl), ColorKt.Success, TestTagKt.testTag(companion, "prior_activation_free_badge"), composerImpl, 432, 0);
                z2 = false;
            } else {
                z2 = false;
                composerImpl.startReplaceGroup(534818617);
            }
            composerImpl.end(z2);
            Integer num = (Integer) mutableState2.getValue();
            if (num == null) {
                composerImpl.startReplaceGroup(956712527);
            } else {
                composerImpl.startReplaceGroup(956712528);
                int iIntValue2 = num.intValue();
                TextKt.m246TextNvy7gAk(DpKt.stringResource(iIntValue2, composerImpl), null, iIntValue2 == R.string.qr_save_failed ? ColorKt.Danger : ColorKt.Success, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl, 0, 0, 131066);
                z2 = false;
            }
            composerImpl.end(z2);
            composerImpl.end(true);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
