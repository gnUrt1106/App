package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.selection.SimpleLayoutKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.IconKt$$ExternalSyntheticLambda1;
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
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.VivoGnssQuickFixResult;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda168 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ int f$3;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda168(byte b) {
        this.$r8$classId = b;
    }

    /* JADX WARN: Code duplicated, block: B:132:0x04f5  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier.Companion companion;
        boolean z;
        boolean z2;
        Object obj3;
        byte b = this.$r8$classId;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                String str = (String) this.f$0;
                boolean z3 = this.f$1;
                Function0 function0 = (Function0) this.f$2;
                int i = this.f$3;
                ((Integer) obj2).getClass();
                WorkflowUiKt.HeaderLanguageButton(str, z3, function0, (Composer) obj, Updater.updateChangedFlags(i | 1));
                break;
            case 1:
                boolean z4 = this.f$1;
                ResolvedTextDirection resolvedTextDirection = (ResolvedTextDirection) this.f$0;
                TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) this.f$2;
                int i2 = this.f$3;
                ((Integer) obj2).getClass();
                SimpleLayoutKt.TextFieldSelectionHandle(z4, resolvedTextDirection, textFieldSelectionManager, (Composer) obj, Updater.updateChangedFlags(i2 | 1));
                break;
            case 2:
                VivoGnssQuickFixResult vivoGnssQuickFixResult = (VivoGnssQuickFixResult) this.f$0;
                MutableState mutableState = (MutableState) this.f$2;
                boolean z5 = this.f$1;
                int i3 = this.f$3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion2, 12.0f, 10.0f);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), horizontal, composerImpl, 6);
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
                    BoxScopeInstance boxScopeInstance = OffsetKt.SpaceBetween;
                    BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(boxScopeInstance, vertical, composerImpl, 54);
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
                    Modifier modifierM122paddingqDBjuR0$default = OffsetKt.m122paddingqDBjuR0$default(ErrorCode$EnumUnboxingLocalUtility.m(composerImpl, modifierMaterializeModifier2, composeUiNode$Companion$SetModifier$4, 1.0f, true), 0.0f, 0.0f, 8.0f, 0.0f, 11);
                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), vertical, composerImpl, 54);
                    int iHashCode3 = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl, modifierM122paddingqDBjuR0$default);
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    Updater.m259setimpl(composerImpl, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
                    IconKt.m225Iconww6aTOc(z5 ? MathKt.getErrorOutline() : androidx.compose.ui.geometry.SizeKt.getCheck(), null, SizeKt.m132size3ABfNKs(companion2, 17.0f), z5 ? ColorKt.Warning : ColorKt.Success, composerImpl, 432, 0);
                    String strStringResource = DpKt.stringResource(i3, composerImpl);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                    TextStyle textStyle = ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).labelLarge;
                    FontWeight fontWeight = FontWeight.SemiBold;
                    TextKt.m246TextNvy7gAk(strStringResource, null, z5 ? ColorKt.Warning : ColorKt.Success, 0L, fontWeight, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composerImpl, 1572864, 0, 131002);
                    composerImpl.end(true);
                    if (vivoGnssQuickFixResult != null) {
                        composerImpl.startReplaceGroup(1690499628);
                        String strStringResource2 = DpKt.stringResource(((Boolean) mutableState.getValue()).booleanValue() ? R.string.vivo_gnss_toggle_checks_hide : R.string.vivo_gnss_toggle_checks_show, composerImpl);
                        Role roleM528boximpl = Role.m528boximpl(0);
                        boolean zChanged = composerImpl.changed(mutableState);
                        Object objRememberedValue = composerImpl.rememberedValue();
                        Object obj4 = objRememberedValue;
                        if (zChanged || objRememberedValue == neverEqualPolicy) {
                            WorkflowUiKt$$ExternalSyntheticLambda33 workflowUiKt$$ExternalSyntheticLambda33 = new WorkflowUiKt$$ExternalSyntheticLambda33((byte) 14);
                            workflowUiKt$$ExternalSyntheticLambda33.f$0 = mutableState;
                            VarHandle.storeStoreFence();
                            composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda33);
                            obj4 = workflowUiKt$$ExternalSyntheticLambda33;
                        }
                        companion = companion2;
                        TextKt.m246TextNvy7gAk(strStringResource2, TestTagKt.testTag(OffsetKt.m120paddingVpY3zN4$default(SizeKt.wrapContentHeight$default(SizeKt.m128heightInVpY3zN4$default(ImageKt.m44clickableoSLSa3U$default(companion2, false, null, roleM528boximpl, (Function0) obj4, 11), 48.0f, 0.0f, 2)), 4.0f, 0.0f, 2), "vivo_gnss_toggle_checks"), z5 ? ColorKt.Warning : ColorKt.Success, 0L, fontWeight, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).labelMedium, composerImpl, 1572864, 0, 131000);
                    } else {
                        companion = companion2;
                        composerImpl.startReplaceGroup(1552356591);
                    }
                    composerImpl.end(false);
                    composerImpl.end(true);
                    if (vivoGnssQuickFixResult != null) {
                        String str2 = vivoGnssQuickFixResult.ntpServer;
                        String str3 = vivoGnssQuickFixResult.locationMode;
                        if (((Boolean) mutableState.getValue()).booleanValue()) {
                            composerImpl.startReplaceGroup(276622357);
                            List listListOf = UnsignedKt.listOf((Object[]) new String[]{vivoGnssQuickFixResult.suplHost, vivoGnssQuickFixResult.suplPort});
                            ArrayList arrayList = new ArrayList();
                            for (Object obj5 : listListOf) {
                                if (!StringsKt.isBlank((String) obj5)) {
                                    arrayList.add(obj5);
                                }
                            }
                            String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, ":", null, null, null, 62);
                            if (StringsKt.isBlank(strJoinToString$default)) {
                                strJoinToString$default = "default";
                            }
                            String strStringResource3 = DpKt.stringResource(vivoGnssQuickFixResult.carGpsIsolated ? R.string.vivo_gnss_check_aa_isolated : R.string.vivo_gnss_check_aa_std, composerImpl);
                            Boolean boolValueOf = Boolean.valueOf(str3.equals("3"));
                            if (StringsKt.isBlank(str3)) {
                                str3 = "?";
                            }
                            Pair pair = new Pair(boolValueOf, DpKt.stringResource(R.string.vivo_gnss_check_mode, new Object[]{str3}, composerImpl));
                            Pair pair2 = new Pair(Boolean.valueOf(vivoGnssQuickFixResult.assistedGps.equals("1") && vivoGnssQuickFixResult.getScanAssistOk()), DpKt.stringResource(R.string.vivo_gnss_check_agps, composerImpl));
                            Pair pair3 = new Pair(Boolean.valueOf(vivoGnssQuickFixResult.getSuplOk()), DpKt.stringResource(R.string.vivo_gnss_check_supl, new Object[]{strJoinToString$default}, composerImpl));
                            Boolean boolValueOf2 = Boolean.valueOf(vivoGnssQuickFixResult.getNfwProxyOk());
                            String str4 = vivoGnssQuickFixResult.carrierLocationState;
                            Pair pair4 = new Pair(boolValueOf2, DpKt.stringResource(R.string.vivo_gnss_check_nfw, new Object[]{StringsKt.isBlank(str4) ? "?" : str4}, composerImpl));
                            Boolean boolValueOf3 = Boolean.valueOf(str2.equals("0.pool.ntp.org"));
                            if (StringsKt.isBlank(str2)) {
                                str2 = "default";
                            }
                            Pair pair5 = new Pair(boolValueOf3, DpKt.stringResource(R.string.vivo_gnss_check_ntp, new Object[]{str2}, composerImpl));
                            Pair pair6 = new Pair(Boolean.valueOf(vivoGnssQuickFixResult.getBlocklistClean()), DpKt.stringResource(R.string.vivo_gnss_check_blocklist, composerImpl));
                            Boolean boolValueOf4 = Boolean.valueOf(vivoGnssQuickFixResult.getMapsExemptOk());
                            Integer numValueOf2 = Integer.valueOf(vivoGnssQuickFixResult.whitelistedPackages.size());
                            String str5 = vivoGnssQuickFixResult.mapsBucket;
                            if (StringsKt.isBlank(str5)) {
                                str5 = "N/A";
                            }
                            List<Pair> listListOf2 = UnsignedKt.listOf((Object[]) new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, new Pair(boolValueOf4, DpKt.stringResource(R.string.vivo_gnss_check_apps, new Object[]{numValueOf2, str5}, composerImpl)), new Pair(Boolean.valueOf(vivoGnssQuickFixResult.getAndroidAutoExemptOk() && vivoGnssQuickFixResult.getRawMeasTrackingOk()), strStringResource3)});
                            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(4.0f), horizontal, composerImpl, 6);
                            int iHashCode4 = Long.hashCode(composerImpl.compositeKeyHashCode);
                            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl.currentCompositionLocalScope();
                            Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl, companion);
                            ComposeUiNode.Companion.getClass();
                            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
                            composerImpl.startReusableNode();
                            if (composerImpl.inserting) {
                                composerImpl.createNode(layoutNode$Companion$Constructor$2);
                            } else {
                                composerImpl.useNode();
                            }
                            Updater.m259setimpl(composerImpl, columnMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                            Updater.m257initimpl(composerImpl, Integer.valueOf(iHashCode4), ComposeUiNode.Companion.SetCompositeKeyHash);
                            Updater.m258reconcileimpl(composerImpl, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                            Updater.m259setimpl(composerImpl, modifierMaterializeModifier4, ComposeUiNode.Companion.SetModifier);
                            composerImpl.startReplaceGroup(832459517);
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
                            composerImpl.startReplaceGroup(137373395);
                        }
                    } else {
                        z = false;
                        z2 = true;
                        composerImpl.startReplaceGroup(137373395);
                    }
                    composerImpl.end(z);
                    composerImpl.end(z2);
                } else {
                    composerImpl.skipToGroupEnd();
                }
                break;
            default:
                AndroidImageBitmap androidImageBitmap = (AndroidImageBitmap) this.f$2;
                int i4 = this.f$3;
                String str6 = (String) this.f$0;
                boolean z6 = this.f$1;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (composerImpl2.shouldExecute((iIntValue2 & 3) != 2, 1 & iIntValue2)) {
                    Modifier modifierTestTag = TestTagKt.testTag(OffsetKt.aspectRatio$default(SizeKt.fillMaxWidth(Modifier.Companion.$$INSTANCE, 1.0f), androidImageBitmap.bitmap.getWidth() / i4), "guide_photo");
                    boolean zChanged2 = composerImpl2.changed(str6);
                    Object objRememberedValue2 = composerImpl2.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                        obj3 = objRememberedValue2;
                        IconKt$$ExternalSyntheticLambda1 iconKt$$ExternalSyntheticLambda1 = new IconKt$$ExternalSyntheticLambda1((byte) 14);
                        iconKt$$ExternalSyntheticLambda1.f$0 = str6;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(iconKt$$ExternalSyntheticLambda1);
                        obj3 = iconKt$$ExternalSyntheticLambda1;
                    }
                    Modifier modifierSemantics = SemanticsModifierKt.semantics(modifierTestTag, false, (Function1) obj3);
                    boolean zChangedInstance = composerImpl2.changedInstance(androidImageBitmap) | composerImpl2.changed(i4) | composerImpl2.changed(z6) | composerImpl2.changed(false);
                    Object objRememberedValue3 = composerImpl2.rememberedValue();
                    Object obj6 = objRememberedValue3;
                    if (zChangedInstance || objRememberedValue3 == neverEqualPolicy) {
                        UeWorkflowUiKt$$ExternalSyntheticLambda393 ueWorkflowUiKt$$ExternalSyntheticLambda393 = new UeWorkflowUiKt$$ExternalSyntheticLambda393();
                        ueWorkflowUiKt$$ExternalSyntheticLambda393.f$0 = androidImageBitmap;
                        ueWorkflowUiKt$$ExternalSyntheticLambda393.f$1 = i4;
                        ueWorkflowUiKt$$ExternalSyntheticLambda393.f$2 = z6;
                        VarHandle.storeStoreFence();
                        composerImpl2.updateRememberedValue(ueWorkflowUiKt$$ExternalSyntheticLambda393);
                        obj6 = ueWorkflowUiKt$$ExternalSyntheticLambda393;
                    }
                    ImageKt.Canvas(modifierSemantics, (Function1) obj6, composerImpl2, 0);
                } else {
                    composerImpl2.skipToGroupEnd();
                }
                break;
        }
        return unit;
    }
}
