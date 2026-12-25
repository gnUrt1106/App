package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.Arrangement$Top$1;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.AbsoluteAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.DpKt;
import androidx.tracing.Trace;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.DeviceInfo;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda71 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ long f$10;
    public /* synthetic */ boolean f$11;
    public /* synthetic */ Function1 f$12;
    public /* synthetic */ boolean f$13;
    public /* synthetic */ boolean f$14;
    public /* synthetic */ Function1 f$15;
    public /* synthetic */ boolean f$16;
    public /* synthetic */ Function1 f$17;
    public /* synthetic */ boolean f$18;
    public /* synthetic */ Function1 f$19;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$20;
    public /* synthetic */ RomProfile f$21;
    public /* synthetic */ boolean f$22;
    public /* synthetic */ ComposableLambdaImpl f$23;
    public /* synthetic */ boolean f$24;
    public /* synthetic */ boolean f$25;
    public /* synthetic */ boolean f$26;
    public /* synthetic */ String f$27;
    public /* synthetic */ Integer f$28;
    public /* synthetic */ Function1 f$29;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ WorkflowState f$6;
    public /* synthetic */ RomProfile f$7;
    public /* synthetic */ boolean f$8;
    public /* synthetic */ Integer f$9;

    /* JADX WARN: Code duplicated, block: B:133:0x0443  */
    /* JADX WARN: Code duplicated, block: B:69:0x0254  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v57 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ComposerImpl composerImpl;
        WorkflowState workflowState;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        WorkflowState workflowState2;
        ?? r6;
        int i;
        boolean z8;
        Object obj3;
        Pair pair;
        ArrayList arrayListParts;
        Integer num;
        Integer num2;
        ArrayList arrayListParts2;
        Integer num3;
        Integer num4;
        boolean z9;
        Arrangement$Top$1 arrangement$Top$1 = OffsetKt.Top;
        boolean z10 = this.f$0;
        boolean z11 = this.f$1;
        boolean z12 = this.f$2;
        boolean z13 = this.f$3;
        boolean z14 = this.f$4;
        boolean z15 = this.f$5;
        WorkflowState workflowState3 = this.f$6;
        RomProfile romProfile = this.f$7;
        boolean z16 = this.f$8;
        Integer num5 = this.f$9;
        long j = this.f$10;
        boolean z17 = this.f$11;
        Function1 function1 = this.f$12;
        boolean z18 = this.f$13;
        boolean z19 = this.f$14;
        Function1 function2 = this.f$15;
        boolean z20 = this.f$16;
        Function1 function3 = this.f$17;
        boolean z21 = this.f$18;
        Function1 function4 = this.f$19;
        boolean z22 = this.f$20;
        RomProfile romProfile2 = this.f$21;
        boolean z23 = this.f$22;
        ComposableLambdaImpl composableLambdaImpl = this.f$23;
        boolean z24 = this.f$24;
        boolean z25 = this.f$25;
        boolean z26 = this.f$26;
        String str = this.f$27;
        Integer num6 = this.f$28;
        Function1 function5 = this.f$29;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        ComposerImpl composerImpl2 = (ComposerImpl) composer;
        if (composerImpl2.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            float f = (z10 && z11 && (z12 || z13)) ? 4.0f : 16.0f;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM121paddingqDBjuR0 = OffsetKt.m121paddingqDBjuR0(companion, 16.0f, 16.0f, 16.0f, f);
            Arrangement$SpacedAligned arrangement$SpacedAlignedM123spacedBy0680j_4 = OffsetKt.m123spacedBy0680j_4(10.0f);
            BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$SpacedAlignedM123spacedBy0680j_4, horizontal, composerImpl2, 6);
            int iHashCode = Long.hashCode(composerImpl2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl2, modifierM121paddingqDBjuR0);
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
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), Alignment.Companion.Top, composerImpl2, 54);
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
            if (z24 || (z25 && !z10)) {
                composerImpl2.startReplaceGroup(2057818602);
                IconKt.m225Iconww6aTOc(MathKt.getCheckCircle(), null, SizeKt.m132size3ABfNKs(OffsetKt.m122paddingqDBjuR0$default(companion, 0.0f, 1.0f, 0.0f, 0.0f, 13), 20.0f), ColorKt.Success, composerImpl2, 3504, 0);
                ComposerImpl composerImpl3 = composerImpl2;
                composerImpl3.end(false);
                composerImpl = composerImpl3;
            } else {
                if (z11 && z10) {
                    composerImpl2.startReplaceGroup(1848774225);
                    z9 = false;
                } else {
                    z9 = false;
                    composerImpl2.startReplaceGroup(2058021900);
                    UeWorkflowUiKt.RadioDot(z10, z19, composerImpl2, 0);
                }
                composerImpl2.end(z9);
                composerImpl = composerImpl2;
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(4.0f), horizontal, composerImpl, 6);
            int iHashCode3 = Long.hashCode(composerImpl.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier3 = AbsoluteAlignment.materializeModifier(composerImpl, layoutWeightElement);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            Updater.m259setimpl(composerImpl, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
            Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, composeUiNode$Companion$SetModifier$2);
            ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
            Updater.m259setimpl(composerImpl, modifierMaterializeModifier3, composeUiNode$Companion$SetModifier$4);
            DeviceInfo deviceInfo = workflowState3.device;
            String str2 = deviceInfo.firmwareMarket;
            String str3 = deviceInfo.version;
            if (Intrinsics.areEqual(deviceInfo.region, "CN") || StringsKt.isBlank(str2) || str2.equals("CN")) {
                str2 = null;
            }
            boolean zIsVivo = romProfile.isVivo();
            RomProfile romProfile3 = romProfile;
            String str4 = romProfile3.targetVersion;
            if (zIsVivo) {
                workflowState = workflowState3;
                z = false;
            } else {
                str3.getClass();
                if (romProfile3.getSuperSync() || str2 == null) {
                    workflowState = workflowState3;
                } else {
                    workflowState = workflowState3;
                    if (romProfile3.getTargetRegion().equals("GLO") && Intrinsics.areEqual(romProfile3.getUeMarket(), str2) && (arrayListParts2 = Trace.parts(str3)) != null && (num3 = (Integer) CollectionsKt.firstOrNull((List) arrayListParts2)) != null) {
                        int iIntValue2 = num3.intValue();
                        ArrayList arrayListParts3 = Trace.parts(str4);
                        if (arrayListParts3 != null && (num4 = (Integer) CollectionsKt.firstOrNull((List) arrayListParts3)) != null && iIntValue2 == num4.intValue()) {
                            z = true;
                        }
                    }
                }
                z = false;
            }
            boolean z27 = z;
            String strUeCleanTitle = UeWorkflowUiKt.ueCleanTitle(romProfile3, z26, z17 && z26, composerImpl, 0);
            if (z27) {
                composerImpl.startReplaceGroup(1177087097);
                strUeCleanTitle = strUeCleanTitle + " · " + DpKt.stringResource(R.string.ue_market_current_badge, composerImpl);
                z2 = false;
            } else {
                z2 = false;
                composerImpl.startReplaceGroup(1177089216);
            }
            composerImpl.end(z2);
            String str5 = strUeCleanTitle;
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
            TextKt.m246TextNvy7gAk(str5, null, (z19 || z24) ? ColorKt.Ink : ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).titleMedium, composerImpl, 0, 0, 131066);
            if (z24) {
                composerImpl.startReplaceGroup(1177097579);
                UeWorkflowUiKt.UeActiveBadge(R.string.ue_vivo_rf_optimized_badge, "ue_vivo_rf_optimized_badge", composerImpl, 48);
                composerImpl.end(false);
            } else if (!z26 || z17) {
                if (z25) {
                    composerImpl.startReplaceGroup(1177106741);
                    UeWorkflowUiKt.UeActiveBadge(R.string.ue_vivo_zalo_audio_badge_active, "ue_vivo_zalo_audio_active_badge", composerImpl, 48);
                } else {
                    composerImpl.startReplaceGroup(1920000935);
                }
                composerImpl.end(false);
            } else {
                composerImpl.startReplaceGroup(1177102419);
                UeWorkflowUiKt.UeActiveBadge(R.string.ue_vivo_cn_camera_active_badge, "ue_vivo_cn_camera_active_badge", composerImpl, 48);
                composerImpl.end(false);
            }
            TextKt.m246TextNvy7gAk(str, null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodyMedium.merge(WorkflowUiKt.Tabular), composerImpl, 384, 0, 131066);
            if (num6 == null) {
                composerImpl.startReplaceGroup(2130827036);
            } else {
                composerImpl.startReplaceGroup(2130827037);
                TextKt.m246TextNvy7gAk(DpKt.stringResource(num6.intValue(), composerImpl), null, z10 ? ColorKt.Ink : ColorKt.Success, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl.consume(staticProvidableCompositionLocal)).bodyMedium, composerImpl, 0, 0, 131066);
            }
            composerImpl.end(false);
            composerImpl.end(true);
            composerImpl.end(true);
            if (z14 && z15) {
                composerImpl.startReplaceGroup(619872766);
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "ue_flow_maintenance");
                RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
                long j2 = ColorKt.WarningContainer;
                WorkflowUiKt$$ExternalSyntheticLambda72 workflowUiKt$$ExternalSyntheticLambda72 = new WorkflowUiKt$$ExternalSyntheticLambda72((byte) 2);
                z3 = z17;
                workflowUiKt$$ExternalSyntheticLambda72.f$0 = z3;
                VarHandle.storeStoreFence();
                SurfaceKt.m242SurfaceT9BRK9s(modifierTestTag, roundedCornerShape, j2, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(-1408845281, workflowUiKt$$ExternalSyntheticLambda72, composerImpl), composerImpl, 12583302, 120);
                z4 = false;
            } else {
                z3 = z17;
                z4 = false;
                composerImpl.startReplaceGroup(408779661);
            }
            composerImpl.end(z4);
            if (z14) {
                composerImpl.startReplaceGroup(435668257);
                if (romProfile3.isVivo() || romProfile3.getSuperSync() || (arrayListParts = Trace.parts(str3)) == null || (num = (Integer) CollectionsKt.firstOrNull((List) arrayListParts)) == null) {
                    pair = null;
                } else {
                    int iIntValue3 = num.intValue();
                    ArrayList arrayListParts4 = Trace.parts(str4);
                    if (arrayListParts4 == null || (num2 = (Integer) CollectionsKt.firstOrNull((List) arrayListParts4)) == null || iIntValue3 <= num2.intValue()) {
                        pair = null;
                    } else {
                        pair = new Pair(num, num2);
                    }
                }
                if (pair == null) {
                    composerImpl.startReplaceGroup(620876111);
                } else {
                    composerImpl.startReplaceGroup(620876112);
                    UeWorkflowUiKt.UeCardNote(DpKt.stringResource(R.string.ue_downgrade_cos16_note, new Object[]{Integer.valueOf(((Number) pair.first).intValue()), Integer.valueOf(((Number) pair.second).intValue())}, composerImpl), "ue_downgrade_cos16_note", composerImpl, 48);
                }
                z5 = false;
                composerImpl.end(false);
            } else {
                z5 = false;
                composerImpl.startReplaceGroup(408779661);
            }
            composerImpl.end(z5);
            if (z10) {
                composerImpl.startReplaceGroup(621194017);
                if (z16) {
                    composerImpl.startReplaceGroup(621148106);
                    UeWorkflowUiKt.UeVivoTwoPhaseOverviewCard(TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "ue_vivo_ota_note"), false, Intrinsics.areEqual(romProfile3.getVivoPostRebootOtaNotice(), "stage2_preload"), composerImpl, 6, 2);
                    z7 = false;
                } else {
                    z7 = false;
                    composerImpl.startReplaceGroup(408779661);
                }
                composerImpl.end(z7);
                if (num5 == null || z13) {
                    composerImpl.startReplaceGroup(408779661);
                } else {
                    composerImpl.startReplaceGroup(435689008);
                    UeWorkflowUiKt.UeCardNote(DpKt.stringResource(num5.intValue(), composerImpl), "ue_vivo_ota_note", composerImpl, 48);
                }
                composerImpl.end(z7);
                Integer numUeVivoSatelliteNoticeRes = UeWorkflowUiKt.ueVivoSatelliteNoticeRes(deviceInfo, romProfile3);
                if (numUeVivoSatelliteNoticeRes == null) {
                    composerImpl.startReplaceGroup(621581578);
                } else {
                    composerImpl.startReplaceGroup(621581579);
                    UeWorkflowUiKt.UeCardNote(DpKt.stringResource(numUeVivoSatelliteNoticeRes.intValue(), composerImpl), "ue_vivo_satellite_notice", composerImpl, 48);
                }
                composerImpl.end(z7);
                if (romProfile3.getVivoCnCamera()) {
                    composerImpl.startReplaceGroup(621698635);
                    workflowState2 = workflowState;
                    UeWorkflowUiKt.UeVivoCnCameraModeSelector(workflowState2, romProfile3, j, z3, function1, composerImpl, 0);
                    romProfile3 = romProfile3;
                } else {
                    workflowState2 = workflowState;
                    composerImpl.startReplaceGroup(408779661);
                }
                composerImpl.end(z7);
                if (z18) {
                    composerImpl.startReplaceGroup(622097512);
                    String strStringResource = DpKt.stringResource(R.string.ue_vivo_zalo_audio_mode_revert_opt, composerImpl);
                    boolean zaloAudioRevert = workflowState2.reversibleFlow.getZaloAudioRevert();
                    boolean zChanged = composerImpl.changed(function2) | composerImpl.changedInstance(workflowState2);
                    Object objRememberedValue = composerImpl.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                        obj3 = objRememberedValue;
                        WorkflowUiKt$$ExternalSyntheticLambda17 workflowUiKt$$ExternalSyntheticLambda17 = new WorkflowUiKt$$ExternalSyntheticLambda17((byte) 5);
                        workflowUiKt$$ExternalSyntheticLambda17.f$0 = function2;
                        workflowUiKt$$ExternalSyntheticLambda17.f$1 = workflowState2;
                        VarHandle.storeStoreFence();
                        composerImpl.updateRememberedValue(workflowUiKt$$ExternalSyntheticLambda17);
                        obj3 = workflowUiKt$$ExternalSyntheticLambda17;
                    }
                    obj3 = objRememberedValue;
                    UeWorkflowUiKt.UeCheckRow(strStringResource, zaloAudioRevert, z19, (Function0) obj3, composerImpl, 3072);
                    r6 = 0;
                    composerImpl.end(false);
                    i = 408779661;
                } else {
                    r6 = 0;
                    i = 408779661;
                    composerImpl.startReplaceGroup(408779661);
                    composerImpl.end(false);
                }
                if (z20) {
                    composerImpl.startReplaceGroup(622512168);
                    UeWorkflowUiKt.UeVivoRfDeepModeSelector(workflowState2, romProfile3, function3, composerImpl, r6);
                } else {
                    composerImpl.startReplaceGroup(i);
                }
                composerImpl.end(r6);
                if (z21) {
                    composerImpl.startReplaceGroup(622685613);
                    UeWorkflowUiKt.UeVivoRfSymptomBox(workflowState2.vivoRfUserSymptom, workflowState2.getEditable(), function4, composerImpl, r6);
                } else {
                    composerImpl.startReplaceGroup(i);
                }
                composerImpl.end(r6);
                if (z12 || z13) {
                    composerImpl.startReplaceGroup(622990870);
                    ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl, 0);
                    int iHashCode4 = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier4 = AbsoluteAlignment.materializeModifier(composerImpl, companion);
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    Updater.m259setimpl(composerImpl, columnMeasurePolicy3, composeUiNode$Companion$SetModifier$1);
                    Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, composeUiNode$Companion$SetModifier$2);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode4, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                    Updater.m259setimpl(composerImpl, modifierMaterializeModifier4, composeUiNode$Companion$SetModifier$4);
                    z6 = false;
                    KitKt.Hairline(null, composerImpl, 0);
                    if (UeWorkflowUiKt.ueShowVivoMarketPicker(romProfile3)) {
                        composerImpl.startReplaceGroup(528123672);
                        UeWorkflowUiKt.UeVivoMarketRow(workflowState2, romProfile3, function5, composerImpl, 0);
                        KitKt.Hairline(null, composerImpl, 0);
                    } else {
                        composerImpl.startReplaceGroup(313794477);
                    }
                    composerImpl.end(false);
                    UeWorkflowUiKt.UeReleaseDetails(romProfile3, z13 ? num5 : null, composerImpl, 0);
                    composerImpl.end(true);
                    composerImpl.end(false);
                } else {
                    if (romProfile3.isVivoDeviceNoticeFamily() && z22 && romProfile2.getVivoDeviceNoticeWipe() && UeWorkflowUiKt.ueShowVivoMarketPicker(romProfile2)) {
                        composerImpl.startReplaceGroup(623557519);
                        ColumnMeasurePolicy columnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl, 0);
                        int iHashCode5 = Long.hashCode(composerImpl.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = composerImpl.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier5 = AbsoluteAlignment.materializeModifier(composerImpl, companion);
                        composerImpl.startReusableNode();
                        if (composerImpl.inserting) {
                            composerImpl.createNode(layoutNode$Companion$Constructor$1);
                        } else {
                            composerImpl.useNode();
                        }
                        Updater.m259setimpl(composerImpl, columnMeasurePolicy4, composeUiNode$Companion$SetModifier$1);
                        Updater.m259setimpl(composerImpl, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, composeUiNode$Companion$SetModifier$2);
                        ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode5, composerImpl, composeUiNode$Companion$SetModifier$3, composerImpl, ownerSnapshotObserver$onCommitAffectingLayout$1);
                        Updater.m259setimpl(composerImpl, modifierMaterializeModifier5, composeUiNode$Companion$SetModifier$4);
                        z8 = false;
                        KitKt.Hairline(null, composerImpl, 0);
                        UeWorkflowUiKt.UeVivoMarketRow(workflowState2, romProfile2, function5, composerImpl, 0);
                        composerImpl.end(true);
                    } else {
                        z8 = false;
                        composerImpl.startReplaceGroup(408779661);
                    }
                    composerImpl.end(z8);
                    z6 = z8;
                }
                if (!z23 || z11) {
                    composerImpl.startReplaceGroup(408779661);
                } else {
                    composerImpl.startReplaceGroup(435765377);
                    composableLambdaImpl.invoke((Object) composerImpl, (Object) 6);
                }
                composerImpl.end(z6);
            } else {
                z6 = false;
                composerImpl.startReplaceGroup(408779661);
            }
            composerImpl.end(z6);
            composerImpl.end(true);
        } else {
            composerImpl2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
