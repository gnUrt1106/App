package com.xuannguyen.cmtoppo.ui;

import android.content.Context;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.DeviceKt;
import com.xuannguyen.cmtoppo.UiText;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda2;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.UeCatalog;
import com.xuannguyen.cmtoppo.core.UpgradeHintPolicy;
import com.xuannguyen.cmtoppo.core.VivoMarketOption;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt$$ExternalSyntheticLambda2;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt$$ExternalSyntheticLambda22;
import com.xuannguyen.cmtoppo.service.Access;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;
import okhttp3.Headers;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda191 implements Function3 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ WorkflowState f$5;
    public /* synthetic */ String f$6;
    public /* synthetic */ Function1 f$7;
    public /* synthetic */ Object f$8;

    public /* synthetic */ UeWorkflowUiKt$$ExternalSyntheticLambda191(byte b) {
        this.$r8$classId = b;
    }

    /* JADX WARN: Code duplicated, block: B:221:0x092c  */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String strStringResource;
        boolean z;
        String strStringResource2;
        Unit unit;
        String strStringResource3;
        boolean z2;
        int i;
        int i2;
        boolean z3;
        String strM;
        boolean z4;
        boolean z5;
        Object obj4;
        Object obj5;
        boolean z6;
        Object obj6;
        boolean z7;
        Object obj7;
        boolean z8;
        Object obj8;
        boolean z9;
        int i3;
        int i4;
        byte b = this.$r8$classId;
        Unit unit2 = Unit.INSTANCE;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                RomProfile romProfile = (RomProfile) this.f$0;
                List list = (List) this.f$1;
                VivoMarketOption vivoMarketOption = (VivoMarketOption) this.f$2;
                boolean z10 = this.f$3;
                String str = this.f$4;
                WorkflowState workflowState = this.f$5;
                String str2 = this.f$6;
                Function1 function1 = this.f$7;
                MutableState mutableState = (MutableState) this.f$8;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (composerImpl.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    Modifier modifierTestTag = TestTagKt.testTag(OffsetKt.m122paddingqDBjuR0$default(OffsetKt.m120paddingVpY3zN4$default(ImageKt.scroll$default(SizeKt.fillMaxWidth(companion, 1.0f), ImageKt.rememberScrollState(composerImpl), true), 16.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 24.0f, 7), "ue_vivo_market_sheet");
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), Alignment.Companion.Start, composerImpl, 6);
                    int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierTestTag);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    Updater.m259setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                    String strStringResource4 = DpKt.stringResource(R.string.ue_vivo_market_sheet_title, composerImpl);
                    Object objRememberedValue = composerImpl.rememberedValue();
                    if (objRememberedValue == neverEqualPolicy) {
                        objRememberedValue = new KitKt$$ExternalSyntheticLambda0((byte) 28);
                        composerImpl.updateRememberedValue(objRememberedValue);
                    }
                    Modifier modifierSemantics = SemanticsModifierKt.semantics(companion, false, (Function1) objRememberedValue);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                    TextKt.m246TextNvy7gAk(strStringResource4, modifierSemantics, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).titleLarge, composerImpl, 384, 0, 131064);
                    if (romProfile.getVivoRegionSwitch()) {
                        composerImpl.startReplaceGroup(1697900796);
                        strStringResource = DpKt.stringResource(R.string.ue_vivo_rs_market_picker_hint, new Object[]{Integer.valueOf(list.size())}, composerImpl);
                        composerImpl.end(false);
                    } else {
                        composerImpl.startReplaceGroup(1697903685);
                        strStringResource = DpKt.stringResource(R.string.ue_vivo_market_picker_hint_default, new Object[]{z10 ? vivoMarketOption.labelVi : vivoMarketOption.labelEn}, composerImpl);
                        composerImpl.end(false);
                    }
                    TextKt.m246TextNvy7gAk(strStringResource, null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodyMedium, composerImpl, 384, 0, 131066);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj9 : list) {
                        if (((VivoMarketOption) obj9).advanced) {
                            arrayList.add(obj9);
                        } else {
                            arrayList2.add(obj9);
                        }
                    }
                    composerImpl.startReplaceGroup(1697915400);
                    for (Pair pair : UnsignedKt.listOf((Object[]) new Pair[]{new Pair(arrayList2, null), new Pair(arrayList, Integer.valueOf(R.string.ue_vivo_advanced_markets_hint))})) {
                        List list2 = (List) pair.first;
                        Integer num = (Integer) pair.second;
                        if (list2.isEmpty()) {
                            z = false;
                            composerImpl.startReplaceGroup(-1585336079);
                        } else {
                            composerImpl.startReplaceGroup(-1568758386);
                            if (num == null) {
                                composerImpl.startReplaceGroup(-1386875754);
                                composerImpl.end(false);
                                strStringResource2 = null;
                            } else {
                                composerImpl.startReplaceGroup(-1386875753);
                                strStringResource2 = DpKt.stringResource(num.intValue(), composerImpl);
                                composerImpl.end(false);
                            }
                            if (strStringResource2 == null) {
                                strStringResource2 = "";
                            }
                            UeWorkflowUiKt$$ExternalSyntheticLambda292 ueWorkflowUiKt$$ExternalSyntheticLambda292 = new UeWorkflowUiKt$$ExternalSyntheticLambda292();
                            ueWorkflowUiKt$$ExternalSyntheticLambda292.f$0 = list2;
                            ueWorkflowUiKt$$ExternalSyntheticLambda292.f$1 = str;
                            ueWorkflowUiKt$$ExternalSyntheticLambda292.f$2 = workflowState;
                            ueWorkflowUiKt$$ExternalSyntheticLambda292.f$3 = str2;
                            ueWorkflowUiKt$$ExternalSyntheticLambda292.f$4 = function1;
                            ueWorkflowUiKt$$ExternalSyntheticLambda292.f$5 = mutableState;
                            ueWorkflowUiKt$$ExternalSyntheticLambda292.f$6 = z10;
                            VarHandle.storeStoreFence();
                            KitKt.MenuGroup(strStringResource2, Thread_jvmKt.rememberComposableLambda(-1708364078, ueWorkflowUiKt$$ExternalSyntheticLambda292, composerImpl), composerImpl, 48);
                            z = false;
                        }
                        composerImpl.end(z);
                    }
                    composerImpl.end(false);
                    composerImpl.end(true);
                } else {
                    composerImpl.skipToGroupEnd();
                }
                return unit2;
            default:
                String str3 = this.f$4;
                WorkflowState workflowState2 = this.f$5;
                NonCodeChecklistKind nonCodeChecklistKind = (NonCodeChecklistKind) this.f$0;
                Function1 function2 = this.f$7;
                boolean z11 = this.f$3;
                Function0 function0 = (Function0) this.f$1;
                Context context = (Context) this.f$2;
                String str4 = this.f$6;
                Function1 function3 = (Function1) this.f$8;
                ColumnScopeInstance columnScopeInstance = (ColumnScopeInstance) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                columnScopeInstance.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((ComposerImpl) composer2).changed(columnScopeInstance) ? 4 : 2;
                }
                int i5 = iIntValue2;
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (composerImpl2.shouldExecute((i5 & 19) != 18, i5 & 1)) {
                    Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                    Object objRememberedValue2 = composerImpl2.rememberedValue();
                    if (objRememberedValue2 == neverEqualPolicy) {
                        objRememberedValue2 = new KitKt$$ExternalSyntheticLambda0((byte) 20);
                        composerImpl2.updateRememberedValue(objRememberedValue2);
                    }
                    Modifier modifierSemantics2 = SemanticsModifierKt.semantics(modifierFillMaxWidth, true, (Function1) objRememberedValue2);
                    BoxScopeInstance boxScopeInstance = OffsetKt.SpaceBetween;
                    BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(boxScopeInstance, vertical, composerImpl2, 54);
                    int iHashCode2 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierSemantics2);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
                    composerImpl2.startReusableNode();
                    unit = unit2;
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$2);
                    } else {
                        composerImpl2.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl2, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$2 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$3 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl2, numValueOf, composeUiNode$Companion$SetModifier$3);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$1 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$4 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
                    Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_4 = OffsetKt.m123spacedBy0680j_4(8.0f);
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement$SpacedAlignedM123spacedBy0680j_4, vertical, composerImpl2, 54);
                    int iHashCode3 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl2, layoutWeightElement);
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$2);
                    } else {
                        composerImpl2.useNode();
                    }
                    Updater.m259setimpl(composerImpl2, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl2, composeUiNode$Companion$SetModifier$3, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
                    ImageVector imageVectorBuild = RectKt._build;
                    if (imageVectorBuild == null) {
                        ImageVector.Builder builder = new ImageVector.Builder("Filled.Build", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i6 = VectorKt.$r8$clinit;
                        SolidColor solidColor = new SolidColor(Color.Black);
                        Headers.Builder builder2 = new Headers.Builder((byte) 1);
                        builder2.moveTo(22.7f, 19.0f);
                        builder2.lineToRelative(-9.1f, -9.1f);
                        builder2.curveToRelative(0.9f, -2.3f, 0.4f, -5.0f, -1.5f, -6.9f);
                        builder2.curveToRelative(-2.0f, -2.0f, -5.0f, -2.4f, -7.4f, -1.3f);
                        builder2.lineTo(9.0f, 6.0f);
                        builder2.lineTo(6.0f, 9.0f);
                        builder2.lineTo(1.6f, 4.7f);
                        builder2.curveTo(0.4f, 7.1f, 0.9f, 10.1f, 2.9f, 12.1f);
                        builder2.curveToRelative(1.9f, 1.9f, 4.6f, 2.4f, 6.9f, 1.5f);
                        builder2.lineToRelative(9.1f, 9.1f);
                        builder2.curveToRelative(0.4f, 0.4f, 1.0f, 0.4f, 1.4f, 0.0f);
                        builder2.lineToRelative(2.3f, -2.3f);
                        builder2.curveToRelative(0.5f, -0.4f, 0.5f, -1.1f, 0.1f, -1.4f);
                        builder2.close();
                        builder.m416addPathoIyEayM(builder2.namesAndValues, 0, "", solidColor, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
                        imageVectorBuild = builder.build();
                        RectKt._build = imageVectorBuild;
                    }
                    ImageVector imageVector = imageVectorBuild;
                    Modifier modifierM132size3ABfNKs = SizeKt.m132size3ABfNKs(companion, 20.0f);
                    long j = ColorKt.Warning;
                    IconKt.m225Iconww6aTOc(imageVector, null, modifierM132size3ABfNKs, j, composerImpl2, 3504, 0);
                    switch (nonCodeChecklistKind.ordinal()) {
                        case ShellDaemon.$stable /* 0 */:
                            composerImpl2.startReplaceGroup(-650928615);
                            strStringResource3 = DpKt.stringResource(workflowState2.getRootRestartTitle(), composerImpl2);
                            composerImpl2.end(false);
                            break;
                        case 1:
                            z2 = false;
                            i = -650925575;
                            i2 = R.string.error_storage;
                            strStringResource3 = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl2, i, i2, composerImpl2, z2);
                            break;
                        case 2:
                            z2 = false;
                            i = -650922535;
                            i2 = R.string.error_battery;
                            strStringResource3 = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl2, i, i2, composerImpl2, z2);
                            break;
                        case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                            z2 = false;
                            i = -650919396;
                            i2 = R.string.connection_title;
                            strStringResource3 = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl2, i, i2, composerImpl2, z2);
                            break;
                        case 4:
                        default:
                            i = -650902942;
                            i2 = R.string.repair_checklist_title;
                            z2 = false;
                            strStringResource3 = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl2, i, i2, composerImpl2, z2);
                            break;
                        case 5:
                            z2 = false;
                            i = -650916312;
                            i2 = R.string.repair_checklist_users_title;
                            strStringResource3 = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl2, i, i2, composerImpl2, z2);
                            break;
                        case 6:
                            z2 = false;
                            i = -650912695;
                            i2 = R.string.repair_checklist_update_title;
                            strStringResource3 = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl2, i, i2, composerImpl2, z2);
                            break;
                        case 7:
                            z2 = false;
                            i = -650908951;
                            i2 = R.string.repair_checklist_staged_title;
                            strStringResource3 = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl2, i, i2, composerImpl2, z2);
                            break;
                        case 8:
                            z2 = false;
                            i = -650905285;
                            i2 = R.string.ota_reset_title;
                            strStringResource3 = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl2, i, i2, composerImpl2, z2);
                            break;
                    }
                    String str5 = strStringResource3;
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = TypographyKt.LocalTypography;
                    TextKt.m246TextNvy7gAk(str5, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal2)).titleMedium, composerImpl2, 384, 0, 131066);
                    composerImpl2.end(true);
                    if (StringsKt.isBlank(str4)) {
                        z3 = false;
                        composerImpl2.startReplaceGroup(-1480484917);
                    } else {
                        composerImpl2.startReplaceGroup(-1415406648);
                        KitKt.m677RepairCopyCodeChipRIQooxk(str4, ColorKt.CanvasSurface, ColorKt.Brand, function3, composerImpl2, 432);
                        z3 = false;
                    }
                    composerImpl2.end(z3);
                    composerImpl2.end(true);
                    if (str3 == null) {
                        strM = workflowState2.error;
                        if (StringsKt.isBlank(strM)) {
                            strM = null;
                        }
                    } else {
                        strM = str3;
                    }
                    if (strM == null) {
                        composerImpl2.startReplaceGroup(1692085868);
                        int iOrdinal = nonCodeChecklistKind.ordinal();
                        if (iOrdinal == 0) {
                            z9 = false;
                            i3 = -1053793745;
                            i4 = R.string.error_root_restart_required;
                        } else if (iOrdinal != 1) {
                            if (iOrdinal == 2) {
                                z9 = false;
                                composerImpl2.startReplaceGroup(-1053787734);
                                strM = DpKt.stringResource(R.string.battery_minimum_help, new Object[]{Integer.valueOf(DeviceKt.minimumBattery(workflowState2.profile.id))}, composerImpl2);
                                composerImpl2.end(false);
                            } else if (iOrdinal == 3) {
                                z9 = false;
                                i3 = -1053783579;
                                i4 = R.string.connection_failed;
                            } else if (iOrdinal == 7) {
                                z9 = false;
                                i3 = -1053780474;
                                i4 = R.string.error_staged_ready;
                            } else if (iOrdinal != 8) {
                                i3 = -1053775354;
                                i4 = R.string.error_network_help;
                                z9 = false;
                            } else {
                                z9 = false;
                                i3 = -1053777406;
                                i4 = R.string.ota_reset_help;
                            }
                            composerImpl2.end(z9);
                        } else {
                            z9 = false;
                            i3 = -1053790528;
                            i4 = R.string.storage_help;
                        }
                        strM = ErrorCode$EnumUnboxingLocalUtility.m(composerImpl2, i3, i4, composerImpl2, z9);
                        composerImpl2.end(z9);
                    } else {
                        composerImpl2.startReplaceGroup(-1053797908);
                        composerImpl2.end(false);
                    }
                    TextKt.m246TextNvy7gAk(strM, null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal2)).bodyMedium, composerImpl2, 384, 0, 131066);
                    int iOrdinal2 = nonCodeChecklistKind.ordinal();
                    byte b2 = 23;
                    int i7 = R.string.repair_checklist_retry_cta;
                    switch (iOrdinal2) {
                        case ShellDaemon.$stable /* 0 */:
                            composerImpl2.startReplaceGroup(1692971259);
                            UiText uiText = workflowState2.errorMessage;
                            boolean z12 = workflowState2.startedSession;
                            if (uiText.resource == R.string.error_root_timeout_restarting || z12 || workflowState2.completedSession) {
                                z4 = false;
                                composerImpl2.startReplaceGroup(1626770759);
                            } else {
                                composerImpl2.startReplaceGroup(1693136241);
                                if (workflowState2.connectionReady) {
                                    composerImpl2.startReplaceGroup(1693170124);
                                    String strStringResource5 = DpKt.stringResource(R.string.action_restart_phone_now, composerImpl2);
                                    boolean z13 = !workflowState2.getRunning();
                                    Modifier modifierTestTag2 = TestTagKt.testTag(companion, "restart_phone_for_root");
                                    boolean zChanged = composerImpl2.changed(function2);
                                    Object objRememberedValue3 = composerImpl2.rememberedValue();
                                    if (zChanged || objRememberedValue3 == neverEqualPolicy) {
                                        obj5 = objRememberedValue3;
                                        RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda22 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 17);
                                        remoteLabUiKt$$ExternalSyntheticLambda22.f$0 = function2;
                                        VarHandle.storeStoreFence();
                                        composerImpl2.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda22);
                                        obj5 = remoteLabUiKt$$ExternalSyntheticLambda22;
                                    }
                                    KitKt.PrimaryButton(strStringResource5, z13, modifierTestTag2, false, (Function0) obj5, composerImpl2, 384, 8);
                                    z4 = false;
                                    composerImpl2.end(false);
                                } else {
                                    if (z11) {
                                        composerImpl2.startReplaceGroup(1693536420);
                                        String strStringResource6 = DpKt.stringResource(R.string.connection_restart, composerImpl2);
                                        boolean z14 = !workflowState2.getRunning();
                                        long j2 = ColorKt.CanvasSurface;
                                        Modifier modifierTestTag3 = TestTagKt.testTag(companion, "restart_connection");
                                        boolean zChanged2 = composerImpl2.changed(function2);
                                        Object objRememberedValue4 = composerImpl2.rememberedValue();
                                        if (zChanged2 || objRememberedValue4 == neverEqualPolicy) {
                                            obj4 = objRememberedValue4;
                                            RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda23 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 18);
                                            remoteLabUiKt$$ExternalSyntheticLambda23.f$0 = function2;
                                            VarHandle.storeStoreFence();
                                            composerImpl2.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda23);
                                            obj4 = remoteLabUiKt$$ExternalSyntheticLambda23;
                                        }
                                        KitKt.m679SecondaryButtonfWhpE4E(strStringResource6, modifierTestTag3, z14, j2, null, (Function0) obj4, composerImpl2, 3120, 16);
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                        composerImpl2.startReplaceGroup(1626770759);
                                    }
                                    composerImpl2.end(z4);
                                }
                            }
                            composerImpl2.end(z4);
                            UeCatalog.UpgradeHint upgradeHint = workflowState2.activeUpgradeHint;
                            if (z12 || upgradeHint == null) {
                                z5 = false;
                                composerImpl2.startReplaceGroup(1626770759);
                            } else {
                                Set set = UpgradeHintPolicy.ROOT_PREPARE_FAILURE_RESOURCES;
                                UiText uiText2 = workflowState2.errorMessage;
                                if (UpgradeHintPolicy.isRootPrepareFailure(uiText2.resource, uiText2.raw)) {
                                    composerImpl2.startReplaceGroup(1694316225);
                                    UeWorkflowUiKt.UeUpgradeHintStrip(upgradeHint.targetVersion, upgradeHint.maxSupportedVersion, upgradeHint.supportsKeep, upgradeHint.isTrialHint, true, false, workflowState2.access == Access.Active, function2, null, composerImpl2, 24576, 288);
                                    z5 = false;
                                } else {
                                    z5 = false;
                                    composerImpl2.startReplaceGroup(1626770759);
                                }
                            }
                            composerImpl2.end(z5);
                            composerImpl2.end(z5);
                            break;
                        case 1:
                            composerImpl2.startReplaceGroup(1694922678);
                            String strStringResource7 = DpKt.stringResource(R.string.storage_open, composerImpl2);
                            long j3 = ColorKt.CanvasSurface;
                            Modifier modifierTestTag4 = TestTagKt.testTag(companion, "checklist_open_storage");
                            boolean zChanged3 = composerImpl2.changed(function2);
                            Object objRememberedValue5 = composerImpl2.rememberedValue();
                            Object obj10 = objRememberedValue5;
                            if (zChanged3 || objRememberedValue5 == neverEqualPolicy) {
                                RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda24 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 19);
                                remoteLabUiKt$$ExternalSyntheticLambda24.f$0 = function2;
                                VarHandle.storeStoreFence();
                                composerImpl2.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda24);
                                obj10 = remoteLabUiKt$$ExternalSyntheticLambda24;
                            }
                            KitKt.m679SecondaryButtonfWhpE4E(strStringResource7, modifierTestTag4, false, j3, null, (Function0) obj10, composerImpl2, 3120, 20);
                            String strStringResource8 = DpKt.stringResource(R.string.repair_checklist_retry_cta, composerImpl2);
                            boolean z15 = !workflowState2.getRunning();
                            Modifier modifierTestTag5 = TestTagKt.testTag(companion, "checklist_retry");
                            boolean zChanged4 = composerImpl2.changed(function0);
                            Object objRememberedValue6 = composerImpl2.rememberedValue();
                            Object obj11 = objRememberedValue6;
                            if (zChanged4 || objRememberedValue6 == neverEqualPolicy) {
                                WorkflowUiKt$$ExternalSyntheticLambda26 workflowUiKt$$ExternalSyntheticLambda26 = new WorkflowUiKt$$ExternalSyntheticLambda26((byte) 9);
                                workflowUiKt$$ExternalSyntheticLambda26.f$0 = function0;
                                VarHandle.storeStoreFence();
                                composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda26);
                                obj11 = workflowUiKt$$ExternalSyntheticLambda26;
                            }
                            KitKt.m679SecondaryButtonfWhpE4E(strStringResource8, modifierTestTag5, z15, j3, null, (Function0) obj11, composerImpl2, 3120, 16);
                            composerImpl2.end(false);
                            break;
                        case 2:
                            composerImpl2.startReplaceGroup(1695557062);
                            String strStringResource9 = DpKt.stringResource(R.string.repair_open_battery_settings, composerImpl2);
                            long j4 = ColorKt.CanvasSurface;
                            Modifier modifierTestTag6 = TestTagKt.testTag(companion, "checklist_open_battery");
                            boolean zChanged5 = composerImpl2.changed(function2);
                            Object objRememberedValue7 = composerImpl2.rememberedValue();
                            Object obj12 = objRememberedValue7;
                            if (zChanged5 || objRememberedValue7 == neverEqualPolicy) {
                                RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda25 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 20);
                                remoteLabUiKt$$ExternalSyntheticLambda25.f$0 = function2;
                                VarHandle.storeStoreFence();
                                composerImpl2.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda25);
                                obj12 = remoteLabUiKt$$ExternalSyntheticLambda25;
                            }
                            KitKt.m679SecondaryButtonfWhpE4E(strStringResource9, modifierTestTag6, false, j4, null, (Function0) obj12, composerImpl2, 3120, 20);
                            String strStringResource10 = DpKt.stringResource(R.string.repair_checklist_retry_cta, composerImpl2);
                            boolean z16 = !workflowState2.getRunning();
                            Modifier modifierTestTag7 = TestTagKt.testTag(companion, "checklist_retry");
                            boolean zChanged6 = composerImpl2.changed(function0);
                            Object objRememberedValue8 = composerImpl2.rememberedValue();
                            Object obj13 = objRememberedValue8;
                            if (zChanged6 || objRememberedValue8 == neverEqualPolicy) {
                                WorkflowUiKt$$ExternalSyntheticLambda26 workflowUiKt$$ExternalSyntheticLambda27 = new WorkflowUiKt$$ExternalSyntheticLambda26((byte) 10);
                                workflowUiKt$$ExternalSyntheticLambda27.f$0 = function0;
                                VarHandle.storeStoreFence();
                                composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda27);
                                obj13 = workflowUiKt$$ExternalSyntheticLambda27;
                            }
                            KitKt.m679SecondaryButtonfWhpE4E(strStringResource10, modifierTestTag7, z16, j4, null, (Function0) obj13, composerImpl2, 3120, 16);
                            composerImpl2.end(false);
                            break;
                        case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                            composerImpl2.startReplaceGroup(1696212681);
                            if (z11) {
                                composerImpl2.startReplaceGroup(1696234784);
                                String strStringResource11 = DpKt.stringResource(R.string.connection_restart, composerImpl2);
                                boolean z17 = !workflowState2.getRunning();
                                long j5 = ColorKt.CanvasSurface;
                                Modifier modifierTestTag8 = TestTagKt.testTag(companion, "restart_connection");
                                boolean zChanged7 = composerImpl2.changed(function2);
                                Object objRememberedValue9 = composerImpl2.rememberedValue();
                                if (zChanged7 || objRememberedValue9 == neverEqualPolicy) {
                                    obj6 = objRememberedValue9;
                                    RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda26 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 21);
                                    remoteLabUiKt$$ExternalSyntheticLambda26.f$0 = function2;
                                    VarHandle.storeStoreFence();
                                    composerImpl2.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda26);
                                    obj6 = remoteLabUiKt$$ExternalSyntheticLambda26;
                                }
                                KitKt.m679SecondaryButtonfWhpE4E(strStringResource11, modifierTestTag8, z17, j5, null, (Function0) obj6, composerImpl2, 3120, 16);
                                z6 = false;
                            } else {
                                z6 = false;
                                composerImpl2.startReplaceGroup(1626770759);
                            }
                            composerImpl2.end(z6);
                            String strStringResource12 = DpKt.stringResource(R.string.repair_open_developer_settings, composerImpl2);
                            long j6 = ColorKt.CanvasSurface;
                            Modifier modifierTestTag9 = TestTagKt.testTag(companion, "checklist_open_wireless");
                            boolean zChanged8 = composerImpl2.changed(function2);
                            Object objRememberedValue10 = composerImpl2.rememberedValue();
                            Object obj14 = objRememberedValue10;
                            if (zChanged8 || objRememberedValue10 == neverEqualPolicy) {
                                RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda27 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 22);
                                remoteLabUiKt$$ExternalSyntheticLambda27.f$0 = function2;
                                VarHandle.storeStoreFence();
                                composerImpl2.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda27);
                                obj14 = remoteLabUiKt$$ExternalSyntheticLambda27;
                            }
                            KitKt.m679SecondaryButtonfWhpE4E(strStringResource12, modifierTestTag9, false, j6, null, (Function0) obj14, composerImpl2, 3120, 20);
                            composerImpl2.end(false);
                            break;
                        case 4:
                            composerImpl2.startReplaceGroup(1696951535);
                            String strStringResource13 = DpKt.stringResource(R.string.repair_open_wifi_settings, composerImpl2);
                            long j7 = ColorKt.CanvasSurface;
                            Modifier modifierTestTag10 = TestTagKt.testTag(companion, "checklist_open_wifi");
                            boolean zChanged9 = composerImpl2.changed(function2);
                            Object objRememberedValue11 = composerImpl2.rememberedValue();
                            Object obj15 = objRememberedValue11;
                            if (zChanged9 || objRememberedValue11 == neverEqualPolicy) {
                                RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda28 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 23);
                                remoteLabUiKt$$ExternalSyntheticLambda28.f$0 = function2;
                                VarHandle.storeStoreFence();
                                composerImpl2.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda28);
                                obj15 = remoteLabUiKt$$ExternalSyntheticLambda28;
                            }
                            KitKt.m679SecondaryButtonfWhpE4E(strStringResource13, modifierTestTag10, false, j7, null, (Function0) obj15, composerImpl2, 3120, 20);
                            String strStringResource14 = DpKt.stringResource(R.string.repair_checklist_retry_cta, composerImpl2);
                            boolean z18 = !workflowState2.getRunning();
                            Modifier modifierTestTag11 = TestTagKt.testTag(companion, "checklist_retry");
                            boolean zChanged10 = composerImpl2.changed(function0);
                            Object objRememberedValue12 = composerImpl2.rememberedValue();
                            Object obj16 = objRememberedValue12;
                            if (zChanged10 || objRememberedValue12 == neverEqualPolicy) {
                                WorkflowUiKt$$ExternalSyntheticLambda26 workflowUiKt$$ExternalSyntheticLambda28 = new WorkflowUiKt$$ExternalSyntheticLambda26((byte) 5);
                                workflowUiKt$$ExternalSyntheticLambda28.f$0 = function0;
                                VarHandle.storeStoreFence();
                                composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda28);
                                obj16 = workflowUiKt$$ExternalSyntheticLambda28;
                            }
                            KitKt.m679SecondaryButtonfWhpE4E(strStringResource14, modifierTestTag11, z18, j7, null, (Function0) obj16, composerImpl2, 3120, 16);
                            composerImpl2.end(false);
                            break;
                        case 5:
                            composerImpl2.startReplaceGroup(1697602411);
                            String strStringResource15 = DpKt.stringResource(R.string.repair_open_users_settings, composerImpl2);
                            long j8 = ColorKt.CanvasSurface;
                            Modifier modifierTestTag12 = TestTagKt.testTag(companion, "checklist_open_users");
                            boolean zChangedInstance = ((i5 & 14) == 4) | composerImpl2.changedInstance(context);
                            Object objRememberedValue13 = composerImpl2.rememberedValue();
                            Object obj17 = objRememberedValue13;
                            if (zChangedInstance || objRememberedValue13 == neverEqualPolicy) {
                                RemoteLabUiKt$$ExternalSyntheticLambda2 remoteLabUiKt$$ExternalSyntheticLambda2 = new RemoteLabUiKt$$ExternalSyntheticLambda2((byte) 4);
                                remoteLabUiKt$$ExternalSyntheticLambda2.f$0 = context;
                                VarHandle.storeStoreFence();
                                composerImpl2.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda2);
                                obj17 = remoteLabUiKt$$ExternalSyntheticLambda2;
                            }
                            KitKt.m679SecondaryButtonfWhpE4E(strStringResource15, modifierTestTag12, false, j8, null, (Function0) obj17, composerImpl2, 3120, 20);
                            String strStringResource16 = DpKt.stringResource(R.string.repair_checklist_retry_cta, composerImpl2);
                            boolean z19 = !workflowState2.getRunning();
                            Modifier modifierTestTag13 = TestTagKt.testTag(companion, "checklist_retry");
                            boolean zChanged11 = composerImpl2.changed(function0);
                            Object objRememberedValue14 = composerImpl2.rememberedValue();
                            Object obj18 = objRememberedValue14;
                            if (zChanged11 || objRememberedValue14 == neverEqualPolicy) {
                                WorkflowUiKt$$ExternalSyntheticLambda26 workflowUiKt$$ExternalSyntheticLambda29 = new WorkflowUiKt$$ExternalSyntheticLambda26((byte) 6);
                                workflowUiKt$$ExternalSyntheticLambda29.f$0 = function0;
                                VarHandle.storeStoreFence();
                                composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda29);
                                obj18 = workflowUiKt$$ExternalSyntheticLambda29;
                            }
                            KitKt.m679SecondaryButtonfWhpE4E(strStringResource16, modifierTestTag13, z19, j8, null, (Function0) obj18, composerImpl2, 3120, 16);
                            composerImpl2.end(false);
                            break;
                        case 6:
                            composerImpl2.startReplaceGroup(-1053584661);
                            if (workflowState2.appUpdate != null) {
                                i7 = R.string.repair_cta_tier2;
                            }
                            String strStringResource17 = DpKt.stringResource(i7, composerImpl2);
                            boolean z20 = (workflowState2.getRunning() || workflowState2.updateDownloading || workflowState2.updateInstalling) ? false : true;
                            Modifier modifierTestTag14 = TestTagKt.testTag(companion, "checklist_update_app");
                            boolean zChangedInstance2 = composerImpl2.changedInstance(workflowState2) | composerImpl2.changed(function2) | composerImpl2.changed(function0);
                            Object objRememberedValue15 = composerImpl2.rememberedValue();
                            Object obj19 = objRememberedValue15;
                            if (zChangedInstance2 || objRememberedValue15 == neverEqualPolicy) {
                                JobStore$$ExternalSyntheticLambda2 jobStore$$ExternalSyntheticLambda2 = new JobStore$$ExternalSyntheticLambda2(b2);
                                jobStore$$ExternalSyntheticLambda2.f$0 = workflowState2;
                                jobStore$$ExternalSyntheticLambda2.f$1 = function2;
                                jobStore$$ExternalSyntheticLambda2.f$2 = function0;
                                VarHandle.storeStoreFence();
                                composerImpl2.updateRememberedValue(jobStore$$ExternalSyntheticLambda2);
                                obj19 = jobStore$$ExternalSyntheticLambda2;
                            }
                            KitKt.PrimaryButton(strStringResource17, z20, modifierTestTag14, false, (Function0) obj19, composerImpl2, 384, 8);
                            composerImpl2.end(false);
                            break;
                        case 7:
                            composerImpl2.startReplaceGroup(1699119985);
                            if (workflowState2.errorMessage.resource == R.string.error_staged_preparing || workflowState2.startedSession || workflowState2.completedSession || !workflowState2.connectionReady) {
                                composerImpl2.startReplaceGroup(1699994061);
                                String strStringResource18 = DpKt.stringResource(R.string.repair_checklist_retry_cta, composerImpl2);
                                boolean z21 = !workflowState2.getRunning();
                                long j9 = ColorKt.CanvasSurface;
                                Modifier modifierTestTag15 = TestTagKt.testTag(companion, "checklist_retry");
                                boolean zChanged12 = composerImpl2.changed(function0);
                                Object objRememberedValue16 = composerImpl2.rememberedValue();
                                Object obj20 = objRememberedValue16;
                                if (zChanged12 || objRememberedValue16 == neverEqualPolicy) {
                                    WorkflowUiKt$$ExternalSyntheticLambda26 workflowUiKt$$ExternalSyntheticLambda210 = new WorkflowUiKt$$ExternalSyntheticLambda26((byte) 8);
                                    workflowUiKt$$ExternalSyntheticLambda210.f$0 = function0;
                                    VarHandle.storeStoreFence();
                                    composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda210);
                                    obj20 = workflowUiKt$$ExternalSyntheticLambda210;
                                }
                                KitKt.m679SecondaryButtonfWhpE4E(strStringResource18, modifierTestTag15, z21, j9, null, (Function0) obj20, composerImpl2, 3120, 16);
                                z7 = false;
                                composerImpl2.end(false);
                            } else {
                                composerImpl2.startReplaceGroup(1699339279);
                                String strStringResource19 = DpKt.stringResource(R.string.repair_checklist_staged_reboot_cta, composerImpl2);
                                boolean z22 = !workflowState2.getRunning();
                                Modifier modifierTestTag16 = TestTagKt.testTag(companion, "checklist_staged_reboot");
                                boolean zChanged13 = composerImpl2.changed(function2);
                                Object objRememberedValue17 = composerImpl2.rememberedValue();
                                if (zChanged13 || objRememberedValue17 == neverEqualPolicy) {
                                    obj7 = objRememberedValue17;
                                    RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda29 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 15);
                                    remoteLabUiKt$$ExternalSyntheticLambda29.f$0 = function2;
                                    VarHandle.storeStoreFence();
                                    composerImpl2.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda29);
                                    obj7 = remoteLabUiKt$$ExternalSyntheticLambda29;
                                }
                                KitKt.PrimaryButton(strStringResource19, z22, modifierTestTag16, false, (Function0) obj7, composerImpl2, 384, 8);
                                String strStringResource20 = DpKt.stringResource(R.string.repair_checklist_retry_cta, composerImpl2);
                                boolean z23 = !workflowState2.getRunning();
                                long j10 = ColorKt.CanvasSurface;
                                Modifier modifierTestTag17 = TestTagKt.testTag(companion, "checklist_retry");
                                boolean zChanged14 = composerImpl2.changed(function0);
                                Object objRememberedValue18 = composerImpl2.rememberedValue();
                                Object obj21 = objRememberedValue18;
                                if (zChanged14 || objRememberedValue18 == neverEqualPolicy) {
                                    WorkflowUiKt$$ExternalSyntheticLambda26 workflowUiKt$$ExternalSyntheticLambda211 = new WorkflowUiKt$$ExternalSyntheticLambda26((byte) 7);
                                    workflowUiKt$$ExternalSyntheticLambda211.f$0 = function0;
                                    VarHandle.storeStoreFence();
                                    composerImpl2.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda211);
                                    obj21 = workflowUiKt$$ExternalSyntheticLambda211;
                                }
                                KitKt.m679SecondaryButtonfWhpE4E(strStringResource20, modifierTestTag17, z23, j10, null, (Function0) obj21, composerImpl2, 3120, 16);
                                z7 = false;
                                composerImpl2.end(false);
                            }
                            composerImpl2.end(z7);
                            break;
                        case 8:
                            composerImpl2.startReplaceGroup(-1053527014);
                            if (workflowState2.getNeedsOtaReset()) {
                                composerImpl2.startReplaceGroup(1700424961);
                                String strStringResource21 = DpKt.stringResource(R.string.ota_reset_action, composerImpl2);
                                boolean canResetOta = workflowState2.getCanResetOta();
                                long j11 = ColorKt.CanvasSurface;
                                Modifier modifierTestTag18 = TestTagKt.testTag(companion, "ota_reset");
                                boolean zChanged15 = composerImpl2.changed(function2);
                                Object objRememberedValue19 = composerImpl2.rememberedValue();
                                if (zChanged15 || objRememberedValue19 == neverEqualPolicy) {
                                    obj8 = objRememberedValue19;
                                    RemoteLabUiKt$$ExternalSyntheticLambda22 remoteLabUiKt$$ExternalSyntheticLambda210 = new RemoteLabUiKt$$ExternalSyntheticLambda22((byte) 16);
                                    remoteLabUiKt$$ExternalSyntheticLambda210.f$0 = function2;
                                    VarHandle.storeStoreFence();
                                    composerImpl2.updateRememberedValue(remoteLabUiKt$$ExternalSyntheticLambda210);
                                    obj8 = remoteLabUiKt$$ExternalSyntheticLambda210;
                                }
                                KitKt.m679SecondaryButtonfWhpE4E(strStringResource21, modifierTestTag18, canResetOta, j11, null, (Function0) obj8, composerImpl2, 3120, 16);
                                z8 = false;
                            } else {
                                z8 = false;
                                composerImpl2.startReplaceGroup(1626770759);
                            }
                            composerImpl2.end(z8);
                            composerImpl2.end(z8);
                            break;
                        case 9:
                            composerImpl2.startReplaceGroup(-1053514753);
                            composerImpl2.end(false);
                            break;
                        default:
                            composerImpl2.startReplaceGroup(-1053762650);
                            composerImpl2.end(false);
                            ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                            return null;
                    }
                } else {
                    unit = unit2;
                    composerImpl2.skipToGroupEnd();
                }
                return unit;
        }
    }
}
