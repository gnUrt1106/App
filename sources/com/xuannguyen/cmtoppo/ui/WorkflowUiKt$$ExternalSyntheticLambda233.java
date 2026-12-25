package com.xuannguyen.cmtoppo.ui;

import android.content.res.Configuration;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.selection.SimpleLayoutKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda1;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.core.ReversibleFlowCopy;
import com.xuannguyen.cmtoppo.core.ReversibleFlowUi;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.VivoGnssQuickFixResult;
import com.xuannguyen.cmtoppo.core.VivoMarketSelection;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda233 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ boolean f$2;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda233(byte b) {
        this.$r8$classId = b;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0282  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v38 */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        boolean z;
        boolean z2;
        ?? r3;
        int i;
        ReversibleFlowCopy reversibleFlowCopyCopyFor;
        String str;
        String strM;
        byte b = this.$r8$classId;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ((Integer) obj2).getClass();
                WorkflowUiKt.SessionSummary((FlashStepSlice) this.f$0, (String) this.f$1, this.f$2, (Composer) obj, Updater.updateChangedFlags(385));
                break;
            case 1:
                VivoGnssQuickFixResult vivoGnssQuickFixResult = (VivoGnssQuickFixResult) this.f$0;
                boolean z3 = this.f$2;
                MutableState mutableState = (MutableState) this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion2, 11.0f, 8.0f);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(6.0f), horizontal, composerImpl, 6);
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
                    Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion2, 1.0f);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.SpaceBetween, Alignment.Companion.CenterVertically, composerImpl, 54);
                    int iHashCode2 = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl, modifierFillMaxWidth);
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    Updater.m259setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4);
                    String strM2 = ObjectListKt$$ExternalSyntheticOutline0.m(z3 ? "! " : "✓ ", DpKt.stringResource(z3 ? R.string.vivo_gnss_status_warn : R.string.vivo_gnss_status_passed, composerImpl));
                    Modifier modifierM122paddingqDBjuR0$default = OffsetKt.m122paddingqDBjuR0$default(new LayoutWeightElement(1.0f, true), 0.0f, 0.0f, 8.0f, 0.0f, 11);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                    TextStyle textStyle = ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).labelMedium;
                    FontWeight fontWeight = FontWeight.SemiBold;
                    TextKt.m246TextNvy7gAk(strM2, modifierM122paddingqDBjuR0$default, z3 ? ColorKt.Warning : ColorKt.Success, 0L, fontWeight, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl, 1572864, 0, 131000);
                    String strStringResource = DpKt.stringResource(((Boolean) mutableState.getValue()).booleanValue() ? R.string.vivo_gnss_toggle_checks_hide : R.string.vivo_gnss_toggle_checks_show, composerImpl);
                    Role roleM528boximpl = Role.m528boximpl(0);
                    boolean zChanged = composerImpl.changed(mutableState);
                    Object objRememberedValue = composerImpl.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                        obj3 = objRememberedValue;
                        TooltipKt$$ExternalSyntheticLambda1 tooltipKt$$ExternalSyntheticLambda1 = new TooltipKt$$ExternalSyntheticLambda1((byte) 28);
                        tooltipKt$$ExternalSyntheticLambda1.f$0 = mutableState;
                        VarHandle.storeStoreFence();
                        composerImpl.updateRememberedValue(tooltipKt$$ExternalSyntheticLambda1);
                        obj3 = tooltipKt$$ExternalSyntheticLambda1;
                    }
                    obj3 = objRememberedValue;
                    TextKt.m246TextNvy7gAk(strStringResource, TestTagKt.testTag(OffsetKt.m120paddingVpY3zN4$default(SizeKt.wrapContentHeight$default(SizeKt.m128heightInVpY3zN4$default(ImageKt.m44clickableoSLSa3U$default(companion2, false, null, roleM528boximpl, (Function0) obj3, 11), 48.0f, 0.0f, 2)), 4.0f, 0.0f, 2), "vivo_gnss_toggle_checks"), z3 ? ColorKt.Warning : ColorKt.Success, 0L, fontWeight, null, 0L, null, 0L, 0, false, 1, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).labelSmall, composerImpl, 1572864, 27648, 106424);
                    composerImpl.end(true);
                    if (((Boolean) mutableState.getValue()).booleanValue()) {
                        composerImpl.startReplaceGroup(594931427);
                        String str2 = vivoGnssQuickFixResult.suplHost;
                        String str3 = vivoGnssQuickFixResult.ntpServer;
                        String str4 = vivoGnssQuickFixResult.locationMode;
                        List listListOf = UnsignedKt.listOf((Object[]) new String[]{str2, vivoGnssQuickFixResult.suplPort});
                        ArrayList arrayList = new ArrayList();
                        for (Object obj4 : listListOf) {
                            if (!StringsKt.isBlank((String) obj4)) {
                                arrayList.add(obj4);
                            }
                        }
                        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, ":", null, null, null, 62);
                        if (StringsKt.isBlank(strJoinToString$default)) {
                            strJoinToString$default = "default";
                        }
                        String strStringResource2 = DpKt.stringResource(vivoGnssQuickFixResult.carGpsIsolated ? R.string.vivo_gnss_check_aa_isolated : R.string.vivo_gnss_check_aa_std, composerImpl);
                        Boolean boolValueOf = Boolean.valueOf(str4.equals("3"));
                        if (StringsKt.isBlank(str4)) {
                            str4 = "?";
                        }
                        Pair pair = new Pair(boolValueOf, DpKt.stringResource(R.string.vivo_gnss_check_mode, new Object[]{str4}, composerImpl));
                        Pair pair2 = new Pair(Boolean.valueOf(vivoGnssQuickFixResult.assistedGps.equals("1") && vivoGnssQuickFixResult.getScanAssistOk()), DpKt.stringResource(R.string.vivo_gnss_check_agps, composerImpl));
                        Pair pair3 = new Pair(Boolean.valueOf(vivoGnssQuickFixResult.getSuplOk()), DpKt.stringResource(R.string.vivo_gnss_check_supl, new Object[]{strJoinToString$default}, composerImpl));
                        Boolean boolValueOf2 = Boolean.valueOf(vivoGnssQuickFixResult.getNfwProxyOk());
                        String str5 = vivoGnssQuickFixResult.carrierLocationState;
                        Pair pair4 = new Pair(boolValueOf2, DpKt.stringResource(R.string.vivo_gnss_check_nfw, new Object[]{StringsKt.isBlank(str5) ? "?" : str5}, composerImpl));
                        Boolean boolValueOf3 = Boolean.valueOf(str3.equals("0.pool.ntp.org"));
                        if (StringsKt.isBlank(str3)) {
                            str3 = "default";
                        }
                        Pair pair5 = new Pair(boolValueOf3, DpKt.stringResource(R.string.vivo_gnss_check_ntp, new Object[]{str3}, composerImpl));
                        Pair pair6 = new Pair(Boolean.valueOf(vivoGnssQuickFixResult.getBlocklistClean()), DpKt.stringResource(R.string.vivo_gnss_check_blocklist, composerImpl));
                        Boolean boolValueOf4 = Boolean.valueOf(vivoGnssQuickFixResult.getMapsExemptOk());
                        Integer numValueOf2 = Integer.valueOf(vivoGnssQuickFixResult.whitelistedPackages.size());
                        String str6 = vivoGnssQuickFixResult.mapsBucket;
                        if (StringsKt.isBlank(str6)) {
                            str6 = "N/A";
                        }
                        List<Pair> listListOf2 = UnsignedKt.listOf((Object[]) new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, new Pair(boolValueOf4, DpKt.stringResource(R.string.vivo_gnss_check_apps, new Object[]{numValueOf2, str6}, composerImpl)), new Pair(Boolean.valueOf(vivoGnssQuickFixResult.getAndroidAutoExemptOk() && vivoGnssQuickFixResult.getRawMeasTrackingOk()), strStringResource2)});
                        ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(3.0f), horizontal, composerImpl, 6);
                        int iHashCode3 = Long.hashCode(composerImpl.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl, companion2);
                        ComposeUiNode.Companion.getClass();
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
                        composerImpl.startReusableNode();
                        if (composerImpl.inserting) {
                            composerImpl.createNode(layoutNode$Companion$Constructor$2);
                        } else {
                            composerImpl.useNode();
                        }
                        Updater.m259setimpl(composerImpl, columnMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                        Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        Updater.m257initimpl(composerImpl, Integer.valueOf(iHashCode3), ComposeUiNode.Companion.SetCompositeKeyHash);
                        Updater.m258reconcileimpl(composerImpl, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                        Updater.m259setimpl(composerImpl, modifierMaterializeModifier3, ComposeUiNode.Companion.SetModifier);
                        composerImpl.startReplaceGroup(535121663);
                        for (Pair pair7 : listListOf2) {
                            boolean zBooleanValue = ((Boolean) pair7.first).booleanValue();
                            TextKt.m246TextNvy7gAk(ObjectListKt$$ExternalSyntheticOutline0.m(zBooleanValue ? "✓ " : "! ", (String) pair7.second), null, zBooleanValue ? ColorKt.Success : ColorKt.Warning, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl, 0, 0, 131066);
                        }
                        z = false;
                        composerImpl.end(false);
                        z2 = true;
                        composerImpl.end(true);
                    } else {
                        z = false;
                        z2 = true;
                        composerImpl.startReplaceGroup(483904865);
                    }
                    composerImpl.end(z);
                    composerImpl.end(z2);
                } else {
                    composerImpl.skipToGroupEnd();
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeVivoRfSymptomBox((String) this.f$1, this.f$2, (Function1) this.f$0, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                WorkflowState workflowState = (WorkflowState) this.f$0;
                String str7 = (String) this.f$1;
                boolean z4 = this.f$2;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    Locale locale = ((Configuration) composerImpl2.consume(AndroidCompositionLocals_androidKt.LocalConfiguration)).getLocales().get(0);
                    boolean zAreEqual = !Intrinsics.areEqual(locale != null ? locale.getLanguage() : null, "vi");
                    Modifier modifierM119paddingVpY3zN5 = OffsetKt.m119paddingVpY3zN4(companion, 14.0f, 12.0f);
                    ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), Alignment.Companion.Start, composerImpl2, 6);
                    int iHashCode4 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierM119paddingVpY3zN5);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$3 = ComposeUiNode.Companion.Constructor;
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$3);
                    } else {
                        composerImpl2.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$5 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl2, columnMeasurePolicy3, composeUiNode$Companion$SetModifier$5);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$6 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$6);
                    Integer numValueOf3 = Integer.valueOf(iHashCode4);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$7 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl2, numValueOf3, composeUiNode$Companion$SetModifier$7);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$2 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$2);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$8 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$8);
                    String strStringResource3 = DpKt.stringResource(R.string.label_device, composerImpl2);
                    DeviceInfo deviceInfo = workflowState.device;
                    ReversibleFlowUi reversibleFlowUi = workflowState.reversibleFlow;
                    RomProfile romProfile = workflowState.profile;
                    KitKt.InfoRow(strStringResource3, deviceInfo.name, composerImpl2, 0);
                    KitKt.Hairline(null, composerImpl2, 0);
                    KitKt.InfoRow(DpKt.stringResource(R.string.ue_inst_confirm_route_label, composerImpl2), str7, composerImpl2, 0);
                    if (!romProfile.isVivo() || romProfile.getVivoSm31Stage2() || romProfile.getVivoRfUpgrade() || romProfile.getVivoPreloadStage2() || romProfile.getVivoCnCamera() || romProfile.getVivoZaloAudio() || romProfile.getVivoDeviceNotice()) {
                        r3 = 0;
                        composerImpl2.startReplaceGroup(1990086522);
                    } else {
                        composerImpl2.startReplaceGroup(-2053247357);
                        KitKt.Hairline(null, composerImpl2, 0);
                        Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "ue_confirm_vivo_market");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                        int iHashCode5 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = composerImpl2.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier5 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierTestTag);
                        composerImpl2.startReusableNode();
                        if (composerImpl2.inserting) {
                            composerImpl2.createNode(layoutNode$Companion$Constructor$3);
                        } else {
                            composerImpl2.useNode();
                        }
                        Updater.m259setimpl(composerImpl2, measurePolicyMaybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$5);
                        Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, composeUiNode$Companion$SetModifier$6);
                        ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode5, composerImpl2, composeUiNode$Companion$SetModifier$7, composerImpl2, ownerSnapshotObserver$onCommitAffectingLayout$2);
                        Updater.m259setimpl(composerImpl2, modifierMaterializeModifier5, composeUiNode$Companion$SetModifier$8);
                        if (romProfile.getVivoRegionSwitch()) {
                            str = deviceInfo.firmwareMarket;
                            if (StringsKt.isBlank(str)) {
                                str = null;
                            }
                        } else {
                            str = null;
                        }
                        String strStringResource4 = DpKt.stringResource(R.string.ue_vivo_confirm_market_label, composerImpl2);
                        Map map = VivoMarketSelection.LABELS;
                        String str8 = reversibleFlowUi.targetMarket;
                        if (romProfile.getVivoRfUpgrade()) {
                            strM = !zAreEqual ? "Nâng cấp ổn định SIM sóng (MIMO 4G/5G & VoLTE) · Giữ dữ liệu" : "SIM & Signal Stability Upgrade (4G/5G MIMO & VoLTE) · Keep data";
                        } else if (romProfile.getVivoSm31Stage2()) {
                            strM = !zAreEqual ? "Bước 2 · Kích hoạt SIM/5G Quốc tế (SM31)" : "Stage 2 · Activate Global SIM/5G (SM31)";
                        } else if (romProfile.getVivoPreloadStage2()) {
                            strM = !zAreEqual ? "Bước 2 · Hoàn tất vùng Quốc tế & Gỡ ứng dụng CN" : "Stage 2 · Finalize Global Region & Remove CN Bloat";
                        } else if (romProfile.getVivoCnCamera()) {
                            strM = !zAreEqual ? "Nâng cấp Camera nội địa · Giữ dữ liệu" : "OriginOS CN Camera Upgrade · Keep data";
                        } else if (romProfile.getVivoZaloAudio()) {
                            strM = !zAreEqual ? "Nâng cấp chất lượng âm thanh Zalo · Giữ dữ liệu" : "Zalo Audio Quality Upgrade · Keep data";
                        } else if (romProfile.getVivoDeviceNotice()) {
                            strM = !zAreEqual ? "Sửa lỗi thông báo thiết bị · Giữ dữ liệu" : "Fix Device Notice · Keep data";
                        } else {
                            Pair pairResolve = VivoMarketSelection.resolve(romProfile, str8, str);
                            if (pairResolve == null) {
                                strM = "";
                            } else {
                                String str9 = (String) pairResolve.first;
                                String str10 = (String) pairResolve.second;
                                Pair pair8 = (Pair) VivoMarketSelection.LABELS.get(str9);
                                if (pair8 == null) {
                                    pair8 = new Pair(str9, str9);
                                }
                                String str11 = (String) pair8.first;
                                String str12 = (String) pair8.second;
                                if (zAreEqual) {
                                    str11 = str12;
                                }
                                if (romProfile.getVivoDirection().equals("global_to_cn") || romProfile.getTargetRegion().equals("CN")) {
                                    strM = ObjectListKt$$ExternalSyntheticOutline0.m(!zAreEqual ? "Hoàn nguyên về nội địa · " : "China stock revert · ", str11, " (", str10, ")");
                                } else {
                                    strM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m3m(romProfile.getVivoRegionSwitch() ? !zAreEqual ? "Chuyển thị trường quốc tế W20 · " : "Global W20 Market Switch · " : !zAreEqual ? "Quốc tế W20 · " : "Global W20 · ", str11, " (", str9, " · "), str10, ")");
                                }
                            }
                        }
                        if (StringsKt.isBlank(strM)) {
                            strM = reversibleFlowUi.targetMarket;
                        }
                        r3 = 0;
                        KitKt.InfoRow(strStringResource4, strM, composerImpl2, 0);
                        composerImpl2.end(true);
                    }
                    composerImpl2.end(r3);
                    KitKt.Hairline(null, composerImpl2, r3);
                    String strStringResource5 = DpKt.stringResource(R.string.ue_inst_confirm_method_label, composerImpl2);
                    if (reversibleFlowUi != null && (reversibleFlowCopyCopyFor = reversibleFlowUi.copyFor(deviceInfo, romProfile)) != null) {
                        i = reversibleFlowCopyCopyFor.confirmMethodKeepRes;
                    } else if (romProfile.getVivoRfUpgrade()) {
                        i = z4 ? R.string.ue_vivo_rf_revert_confirm_method_keep : R.string.ue_vivo_rf_confirm_method_keep;
                    } else if (romProfile.getVivoSm31Stage2()) {
                        i = R.string.ue_vivo_sm31_confirm_method_keep;
                    } else if (romProfile.getVivoPreloadStage2()) {
                        i = R.string.ue_vivo_preload_stage2_confirm_method_keep;
                    } else if (romProfile.getVivoCnCamera()) {
                        i = R.string.ue_vivo_cn_camera_confirm_method_keep;
                    } else if (romProfile.getVivoZaloAudio()) {
                        i = R.string.ue_vivo_zalo_audio_confirm_method_keep;
                    } else if (romProfile.getVivoDeviceNotice()) {
                        i = R.string.ue_vivo_device_notice_confirm_method_keep;
                    } else if (romProfile.getVivoRegionSwitch()) {
                        i = romProfile.wipeData ? R.string.ue_vivo_rs_confirm_method_wipe : R.string.ue_vivo_rs_confirm_method_keep;
                    } else {
                        i = romProfile.isVivo() ? R.string.ue_vivo_confirm_method_val : R.string.ue_inst_confirm_method_val;
                    }
                    KitKt.InfoRow(strStringResource5, DpKt.stringResource(i, composerImpl2), composerImpl2, 0);
                    composerImpl2.end(true);
                } else {
                    composerImpl2.skipToGroupEnd();
                }
                break;
            default:
                boolean z5 = this.f$2;
                ScrollState scrollState = (ScrollState) this.f$0;
                List list = (List) this.f$1;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (composerImpl3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    Modifier modifierM119paddingVpY3zN6 = OffsetKt.m119paddingVpY3zN4(companion, 12.0f, 10.0f);
                    ColumnMeasurePolicy columnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(7.0f), Alignment.Companion.Start, composerImpl3, 6);
                    int iHashCode6 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope6 = composerImpl3.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier6 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierM119paddingVpY3zN6);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$4 = ComposeUiNode.Companion.Constructor;
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$4);
                    } else {
                        composerImpl3.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$9 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Updater.m259setimpl(composerImpl3, columnMeasurePolicy4, composeUiNode$Companion$SetModifier$9);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$10 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope6, composeUiNode$Companion$SetModifier$10);
                    Integer numValueOf4 = Integer.valueOf(iHashCode6);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$11 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Updater.m257initimpl(composerImpl3, numValueOf4, composeUiNode$Companion$SetModifier$11);
                    OwnerSnapshotObserver$onCommitAffectingLayout$1 ownerSnapshotObserver$onCommitAffectingLayout$3 = ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion;
                    Updater.m258reconcileimpl(composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$3);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetModifier;
                    Updater.m259setimpl(composerImpl3, modifierMaterializeModifier6, composeUiNode$Companion$SetModifier$12);
                    Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(7.0f), Alignment.Companion.CenterVertically, composerImpl3, 54);
                    int iHashCode7 = Long.hashCode(composerImpl3.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope7 = composerImpl3.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier7 = AbsoluteAlignment.materializeModifier(composerImpl3, modifierFillMaxWidth2);
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$4);
                    } else {
                        composerImpl3.useNode();
                    }
                    Updater.m259setimpl(composerImpl3, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$9);
                    Updater.m259setimpl(composerImpl3, persistentCompositionLocalHashMapCurrentCompositionLocalScope7, composeUiNode$Companion$SetModifier$10);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode7, composerImpl3, composeUiNode$Companion$SetModifier$11, composerImpl3, ownerSnapshotObserver$onCommitAffectingLayout$3);
                    Updater.m259setimpl(composerImpl3, modifierMaterializeModifier7, composeUiNode$Companion$SetModifier$12);
                    BoxKt.Box(ImageKt.m38backgroundbw27NRU(SizeKt.m132size3ABfNKs(companion, 8.0f), ColorKt.Brand, RoundedCornerShapeKt.CircleShape), composerImpl3, 0);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(z5 ? R.string.ue_vivo_rf_revert_live_log_title : R.string.ue_vivo_rf_live_log_title, composerImpl3), null, ColorKt.Ink, 0L, FontWeight.Bold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(TypographyKt.LocalTypography)).labelMedium, composerImpl3, 1573248, 0, 131002);
                    composerImpl3.end(true);
                    KitKt$$ExternalSyntheticLambda27 kitKt$$ExternalSyntheticLambda27 = new KitKt$$ExternalSyntheticLambda27((byte) 22);
                    kitKt$$ExternalSyntheticLambda27.f$1 = scrollState;
                    kitKt$$ExternalSyntheticLambda27.f$0 = list;
                    VarHandle.storeStoreFence();
                    SimpleLayoutKt.SelectionContainer(null, Thread_jvmKt.rememberComposableLambda(891048532, kitKt$$ExternalSyntheticLambda27, composerImpl3), composerImpl3, 48);
                    composerImpl3.end(true);
                } else {
                    composerImpl3.skipToGroupEnd();
                }
                break;
        }
        return unit;
    }
}
