package com.xuannguyen.cmtoppo.ui;

import android.graphics.Bitmap;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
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
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda45 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ MutableState f$0;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda45(MutableState mutableState, byte b) {
        this.$r8$classId = b;
        this.f$0 = mutableState;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        byte b = this.$r8$classId;
        int i = R.string.ue_act_save_qr_short;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        Unit unit = Unit.INSTANCE;
        MutableState mutableState = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    boolean zChanged = composerImpl.changed(mutableState);
                    Object objRememberedValue = composerImpl.rememberedValue();
                    if (zChanged || objRememberedValue == neverEqualPolicy) {
                        obj3 = objRememberedValue;
                        WorkflowUiKt$$ExternalSyntheticLambda43 workflowUiKt$$ExternalSyntheticLambda43 = new WorkflowUiKt$$ExternalSyntheticLambda43((byte) 12);
                        workflowUiKt$$ExternalSyntheticLambda43.f$0 = mutableState;
                        VarHandle.storeStoreFence();
                        composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda43);
                        obj3 = workflowUiKt$$ExternalSyntheticLambda43;
                    }
                    ButtonKt.TextButton((Function0) obj3, null, false, null, null, null, KitKt.lambda$1195107399, composerImpl, 805306368, 510);
                }
                break;
            case 1:
                Bitmap bitmap = (Bitmap) obj;
                String str = (String) obj2;
                bitmap.getClass();
                str.getClass();
                mutableState.setValue(new Pair(bitmap, str));
                break;
            case 2:
                Bitmap bitmap2 = (Bitmap) obj;
                String str2 = (String) obj2;
                bitmap2.getClass();
                str2.getClass();
                mutableState.setValue(new Pair(bitmap2, str2));
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion, 12.0f, 8.0f);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(6.0f), Alignment.Companion.CenterVertically, composerImpl2, 54);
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
                    Updater.m259setimpl(composerImpl2, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl2, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl2, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                    ImageVector download = SizeKt.getDownload();
                    Modifier modifierM132size3ABfNKs = androidx.compose.foundation.layout.SizeKt.m132size3ABfNKs(companion, 16.0f);
                    long j = ColorKt.Brand;
                    IconKt.m225Iconww6aTOc(download, null, modifierM132size3ABfNKs, j, composerImpl2, 3504, 0);
                    if (((Boolean) mutableState.getValue()).booleanValue()) {
                        i = R.string.qr_saving;
                    }
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(i, composerImpl2), null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(TypographyKt.LocalTypography)).labelLarge, composerImpl2, 384, 0, 131066);
                    composerImpl2.end(true);
                }
                break;
            case 4:
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (!composerImpl3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    Modifier modifierM119paddingVpY3zN5 = OffsetKt.m119paddingVpY3zN4(companion, 14.0f, 8.0f);
                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(6.0f), Alignment.Companion.CenterVertically, composerImpl3, 54);
                    int iHashCode2 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl3.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierM119paddingVpY3zN5);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$2);
                    } else {
                        composerImpl3.useNode();
                    }
                    Updater.m259setimpl(composerImpl3, rowMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl3, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl3, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl3, modifierMaterializeModifier2, ComposeUiNode.Companion.SetModifier);
                    ImageVector download2 = SizeKt.getDownload();
                    Modifier modifierM132size3ABfNKs2 = androidx.compose.foundation.layout.SizeKt.m132size3ABfNKs(companion, 16.0f);
                    long j2 = ColorKt.Brand;
                    IconKt.m225Iconww6aTOc(download2, null, modifierM132size3ABfNKs2, j2, composerImpl3, 3504, 0);
                    if (((Boolean) mutableState.getValue()).booleanValue()) {
                        i = R.string.qr_saving;
                    }
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(i, composerImpl3), null, j2, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(TypographyKt.LocalTypography)).labelLarge, composerImpl3, 384, 0, 131066);
                    composerImpl3.end(true);
                }
                break;
            case 5:
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl4 = (ComposerImpl) composer4;
                if (!composerImpl4.shouldExecute((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_vivo_rf_chat_send_btn, composerImpl4), OffsetKt.m119paddingVpY3zN4(companion, 14.0f, 12.0f), !StringsKt.isBlank((String) mutableState.getValue()) ? ColorKt.OnBrand : ColorKt.Muted, 0L, FontWeight.Bold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl4.consume(TypographyKt.LocalTypography)).labelLarge, composerImpl4, 1572912, 0, 131000);
                }
                break;
            case 6:
                Composer composer5 = (Composer) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl5 = (ComposerImpl) composer5;
                if (!composerImpl5.shouldExecute((iIntValue5 & 3) != 2, iIntValue5 & 1)) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    boolean zChanged2 = composerImpl5.changed(mutableState);
                    Object objRememberedValue2 = composerImpl5.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                        obj4 = objRememberedValue2;
                        WorkflowUiKt$$ExternalSyntheticLambda33 workflowUiKt$$ExternalSyntheticLambda33 = new WorkflowUiKt$$ExternalSyntheticLambda33((byte) 15);
                        workflowUiKt$$ExternalSyntheticLambda33.f$0 = mutableState;
                        VarHandle.storeStoreFence();
                        composerImpl5.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda33);
                        obj4 = workflowUiKt$$ExternalSyntheticLambda33;
                    }
                    ButtonKt.TextButton((Function0) obj4, null, false, null, null, null, KitKt.lambda$711712773, composerImpl5, 805306368, 510);
                }
                break;
            case 7:
                Composer composer6 = (Composer) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl6 = (ComposerImpl) composer6;
                if (!composerImpl6.shouldExecute((iIntValue6 & 3) != 2, iIntValue6 & 1)) {
                    composerImpl6.skipToGroupEnd();
                } else {
                    Object objRememberedValue3 = composerImpl6.rememberedValue();
                    if (objRememberedValue3 == neverEqualPolicy) {
                        obj5 = objRememberedValue3;
                        WorkflowUiKt$$ExternalSyntheticLambda43 workflowUiKt$$ExternalSyntheticLambda44 = new WorkflowUiKt$$ExternalSyntheticLambda43((byte) 10);
                        workflowUiKt$$ExternalSyntheticLambda44.f$0 = mutableState;
                        VarHandle.storeStoreFence();
                        composerImpl6.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda44);
                        obj5 = workflowUiKt$$ExternalSyntheticLambda44;
                    }
                    obj5 = objRememberedValue3;
                    ButtonKt.TextButton((Function0) obj5, null, false, null, null, null, KitKt.lambda$228318147, composerImpl6, 805306374, 510);
                }
                break;
            case 8:
                Composer composer7 = (Composer) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl7 = (ComposerImpl) composer7;
                if (!composerImpl7.shouldExecute((iIntValue7 & 3) != 2, iIntValue7 & 1)) {
                    composerImpl7.skipToGroupEnd();
                } else {
                    Object objRememberedValue4 = composerImpl7.rememberedValue();
                    if (objRememberedValue4 == neverEqualPolicy) {
                        obj6 = objRememberedValue4;
                        WorkflowUiKt$$ExternalSyntheticLambda33 workflowUiKt$$ExternalSyntheticLambda34 = new WorkflowUiKt$$ExternalSyntheticLambda33((byte) 18);
                        workflowUiKt$$ExternalSyntheticLambda34.f$0 = mutableState;
                        VarHandle.storeStoreFence();
                        composerImpl7.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda34);
                        obj6 = workflowUiKt$$ExternalSyntheticLambda34;
                    }
                    obj6 = objRememberedValue4;
                    ButtonKt.TextButton((Function0) obj6, null, false, null, null, null, KitKt.f40lambda$13379166, composerImpl7, 805306374, 510);
                }
                break;
            case 9:
                Composer composer8 = (Composer) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl8 = (ComposerImpl) composer8;
                if (!composerImpl8.shouldExecute((iIntValue8 & 3) != 2, iIntValue8 & 1)) {
                    composerImpl8.skipToGroupEnd();
                } else {
                    Object objRememberedValue5 = composerImpl8.rememberedValue();
                    if (objRememberedValue5 == neverEqualPolicy) {
                        obj7 = objRememberedValue5;
                        WorkflowUiKt$$ExternalSyntheticLambda33 workflowUiKt$$ExternalSyntheticLambda35 = new WorkflowUiKt$$ExternalSyntheticLambda33((byte) 16);
                        workflowUiKt$$ExternalSyntheticLambda35.f$0 = mutableState;
                        VarHandle.storeStoreFence();
                        composerImpl8.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda35);
                        obj7 = workflowUiKt$$ExternalSyntheticLambda35;
                    }
                    obj7 = objRememberedValue5;
                    ButtonKt.TextButton((Function0) obj7, null, false, null, null, null, KitKt.lambda$1079113134, composerImpl8, 805306374, 510);
                }
                break;
            case 10:
                Composer composer9 = (Composer) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl9 = (ComposerImpl) composer9;
                if (!composerImpl9.shouldExecute((iIntValue9 & 3) != 2, iIntValue9 & 1)) {
                    composerImpl9.skipToGroupEnd();
                } else {
                    boolean zChanged3 = composerImpl9.changed(mutableState);
                    Object objRememberedValue6 = composerImpl9.rememberedValue();
                    if (zChanged3 || objRememberedValue6 == neverEqualPolicy) {
                        obj8 = objRememberedValue6;
                        WorkflowUiKt$$ExternalSyntheticLambda43 workflowUiKt$$ExternalSyntheticLambda45 = new WorkflowUiKt$$ExternalSyntheticLambda43((byte) 13);
                        workflowUiKt$$ExternalSyntheticLambda45.f$0 = mutableState;
                        VarHandle.storeStoreFence();
                        composerImpl9.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda45);
                        obj8 = workflowUiKt$$ExternalSyntheticLambda45;
                    }
                    ButtonKt.TextButton((Function0) obj8, null, false, null, null, null, KitKt.lambda$837415821, composerImpl9, 805306368, 510);
                }
                break;
            case 11:
                Composer composer10 = (Composer) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl10 = (ComposerImpl) composer10;
                if (!composerImpl10.shouldExecute((iIntValue10 & 3) != 2, iIntValue10 & 1)) {
                    composerImpl10.skipToGroupEnd();
                } else {
                    boolean zChanged4 = composerImpl10.changed(mutableState);
                    Object objRememberedValue7 = composerImpl10.rememberedValue();
                    if (zChanged4 || objRememberedValue7 == neverEqualPolicy) {
                        obj9 = objRememberedValue7;
                        WorkflowUiKt$$ExternalSyntheticLambda33 workflowUiKt$$ExternalSyntheticLambda36 = new WorkflowUiKt$$ExternalSyntheticLambda33((byte) 17);
                        workflowUiKt$$ExternalSyntheticLambda36.f$0 = mutableState;
                        VarHandle.storeStoreFence();
                        composerImpl10.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda36);
                        obj9 = workflowUiKt$$ExternalSyntheticLambda36;
                    }
                    ButtonKt.TextButton((Function0) obj9, null, false, null, null, null, KitKt.lambda$595718508, composerImpl10, 805306368, 510);
                }
                break;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                Composer composer11 = (Composer) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl11 = (ComposerImpl) composer11;
                if (!composerImpl11.shouldExecute((iIntValue11 & 3) != 2, iIntValue11 & 1)) {
                    composerImpl11.skipToGroupEnd();
                } else {
                    boolean zChanged5 = composerImpl11.changed(mutableState);
                    Object objRememberedValue8 = composerImpl11.rememberedValue();
                    if (zChanged5 || objRememberedValue8 == neverEqualPolicy) {
                        obj10 = objRememberedValue8;
                        WorkflowUiKt$$ExternalSyntheticLambda33 workflowUiKt$$ExternalSyntheticLambda37 = new WorkflowUiKt$$ExternalSyntheticLambda33((byte) 19);
                        workflowUiKt$$ExternalSyntheticLambda37.f$0 = mutableState;
                        VarHandle.storeStoreFence();
                        composerImpl11.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda37);
                        obj10 = workflowUiKt$$ExternalSyntheticLambda37;
                    }
                    ButtonKt.TextButton((Function0) obj10, null, false, null, null, null, KitKt.lambda$354021195, composerImpl11, 805306368, 510);
                }
                break;
            default:
                Composer composer12 = (Composer) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl12 = (ComposerImpl) composer12;
                if (!composerImpl12.shouldExecute((iIntValue12 & 3) != 2, iIntValue12 & 1)) {
                    composerImpl12.skipToGroupEnd();
                } else {
                    Modifier modifierM118padding3ABfNKs = OffsetKt.m118padding3ABfNKs(companion, 12.0f);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), Alignment.Companion.Start, composerImpl12, 6);
                    int iHashCode3 = Long.hashCode(composerImpl12.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl12.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl12, modifierM118padding3ABfNKs);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$3 = ComposeUiNode.Companion.Constructor;
                    composerImpl12.startReusableNode();
                    if (composerImpl12.inserting) {
                        composerImpl12.createNode(layoutNode$Companion$Constructor$3);
                    } else {
                        composerImpl12.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl12, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl12, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
                    Integer numValueOf = Integer.valueOf(iHashCode3);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl12, numValueOf, composeUiNode$Companion$SetModifier$3);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl12, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl12, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
                    String strStringResource = DpKt.stringResource(R.string.vivo_mtk_sat_modal_title, composerImpl12);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                    TextKt.m246TextNvy7gAk(strStringResource, null, ColorKt.Danger, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl12.consume(staticProvidableCompositionLocal)).titleSmall, composerImpl12, 1573248, 0, 131002);
                    String strStringResource2 = DpKt.stringResource(R.string.vivo_mtk_sat_modal_body, composerImpl12);
                    TextStyle textStyle = ((Typography) composerImpl12.consume(staticProvidableCompositionLocal)).bodySmall;
                    long j3 = ColorKt.Ink;
                    TextKt.m246TextNvy7gAk(strStringResource2, null, j3, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl12, 384, 0, 131066);
                    Modifier modifierFillMaxWidth = androidx.compose.foundation.layout.SizeKt.fillMaxWidth(companion, 1.0f);
                    boolean zChanged6 = composerImpl12.changed(mutableState);
                    Object objRememberedValue9 = composerImpl12.rememberedValue();
                    Object obj11 = objRememberedValue9;
                    if (zChanged6 || objRememberedValue9 == neverEqualPolicy) {
                        WorkflowUiKt$$ExternalSyntheticLambda33 workflowUiKt$$ExternalSyntheticLambda38 = new WorkflowUiKt$$ExternalSyntheticLambda33((byte) 20);
                        workflowUiKt$$ExternalSyntheticLambda38.f$0 = mutableState;
                        VarHandle.storeStoreFence();
                        composerImpl12.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda38);
                        obj11 = workflowUiKt$$ExternalSyntheticLambda38;
                    }
                    Modifier modifierTestTag = TestTagKt.testTag(ImageKt.m44clickableoSLSa3U$default(modifierFillMaxWidth, false, null, null, (Function0) obj11, 15), "confirm_mtk_satellite_gps_checkbox");
                    RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(OffsetKt.f10Start, Alignment.Companion.CenterVertically, composerImpl12, 48);
                    int iHashCode4 = Long.hashCode(composerImpl12.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl12.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl12, modifierTestTag);
                    composerImpl12.startReusableNode();
                    if (composerImpl12.inserting) {
                        composerImpl12.createNode(layoutNode$Companion$Constructor$3);
                    } else {
                        composerImpl12.useNode();
                    }
                    Updater.m259setimpl(composerImpl12, rowMeasurePolicy3, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl12, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode4, composerImpl12, composeUiNode$Companion$SetModifier$3, composerImpl12, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl12, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$4);
                    boolean zBooleanValue = ((Boolean) mutableState.getValue()).booleanValue();
                    boolean zChanged7 = composerImpl12.changed(mutableState);
                    Object objRememberedValue10 = composerImpl12.rememberedValue();
                    Object obj12 = objRememberedValue10;
                    if (zChanged7 || objRememberedValue10 == neverEqualPolicy) {
                        WorkflowUiKt$$ExternalSyntheticLambda94 workflowUiKt$$ExternalSyntheticLambda94 = new WorkflowUiKt$$ExternalSyntheticLambda94((byte) 26);
                        workflowUiKt$$ExternalSyntheticLambda94.f$0 = mutableState;
                        VarHandle.storeStoreFence();
                        composerImpl12.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda94);
                        obj12 = workflowUiKt$$ExternalSyntheticLambda94;
                    }
                    ButtonKt.Checkbox(zBooleanValue, (Function1) obj12, null, false, null, composerImpl12, 0, 60);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.vivo_mtk_sat_modal_checkbox, composerImpl12), null, j3, 0L, FontWeight.Medium, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl12.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl12, 1573248, 0, 131002);
                    composerImpl12.end(true);
                    composerImpl12.end(true);
                }
                break;
        }
        return unit;
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda45(byte b) {
        this.$r8$classId = b;
    }
}
