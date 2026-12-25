package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RuntimePackage;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import com.xuannguyen.cmtoppo.ui.theme.ShapeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.ct.CTConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda68 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Object f$3;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda68(WorkflowState workflowState, boolean z, boolean z2, MutableState mutableState) {
        this.$r8$classId = (byte) 0;
        this.f$0 = workflowState;
        this.f$1 = z;
        this.f$2 = z2;
        this.f$3 = mutableState;
    }

    /* JADX WARN: Code duplicated, block: B:84:0x02ec  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        int i;
        byte b = this.$r8$classId;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                RomProfile romProfile = ((WorkflowState) this.f$0).profile;
                boolean z = this.f$1;
                boolean z2 = this.f$2;
                MutableState mutableState = (MutableState) this.f$3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    Modifier modifierScroll$default = ImageKt.scroll$default(companion, ImageKt.rememberScrollState(composerImpl), true);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(12.0f), Alignment.Companion.Start, composerImpl, 6);
                    int iHashCode = Long.hashCode(composerImpl.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = AbsoluteAlignment.materializeModifier(composerImpl, modifierScroll$default);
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
                    String strStringResource = DpKt.stringResource(R.string.wipe_warning, composerImpl);
                    if (romProfile.managesTargetPreloader) {
                        composerImpl.startReplaceGroup(-871227106);
                        RuntimePackage runtimePackage = romProfile.runtime;
                        if ((runtimePackage != null ? runtimePackage.targetPreloaderHash : null) != null) {
                            i = R.string.x8pro_boot_chain_notice;
                        } else {
                            JSONObject jSONObjectOptJSONObject = romProfile.json.optJSONObject("bootChain");
                            if (Intrinsics.areEqual(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("mode") : null, "target_preloader_v1")) {
                                i = R.string.x8pro_boot_chain_notice;
                            } else {
                                i = R.string.x8pro_preloader_keep_notice;
                            }
                        }
                        str = "\n\n" + DpKt.stringResource(i, composerImpl);
                        composerImpl.end(false);
                    } else {
                        composerImpl.startReplaceGroup(-1238094995);
                        composerImpl.end(false);
                        str = "";
                    }
                    TextKt.m246TextNvy7gAk(ErrorCode$EnumUnboxingLocalUtility.m$1(strStringResource, str), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl, 0, 0, 262142);
                    if (z) {
                        composerImpl.startReplaceGroup(-1237997436);
                        SurfaceKt.m242SurfaceT9BRK9s(TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "confirm_arb_note"), ShapeKt.ControlShape, ColorKt.Canvas, 0L, 0.0f, ImageKt.m36BorderStrokecXLIe8U(1.0f, ColorKt.Outline), KitKt.lambda$729204379, composerImpl, 14156166, 56);
                    } else {
                        composerImpl.startReplaceGroup(-1335327919);
                    }
                    composerImpl.end(false);
                    if (z2) {
                        composerImpl.startReplaceGroup(-1236794822);
                        Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth(companion, 1.0f), "confirm_mtk_satellite_gps_note");
                        RoundedCornerShape roundedCornerShape = ShapeKt.ControlShape;
                        long j = ColorKt.DangerContainer;
                        long j2 = ColorKt.Danger;
                        BorderStroke borderStrokeM36BorderStrokecXLIe8U = ImageKt.m36BorderStrokecXLIe8U(1.0f, androidx.compose.ui.graphics.ColorKt.Color(Color.m352getRedimpl(j2), Color.m351getGreenimpl(j2), Color.m349getBlueimpl(j2), 0.32f, Color.m350getColorSpaceimpl(j2)));
                        WorkflowUiKt$$ExternalSyntheticLambda45 workflowUiKt$$ExternalSyntheticLambda45 = new WorkflowUiKt$$ExternalSyntheticLambda45((byte) 13);
                        workflowUiKt$$ExternalSyntheticLambda45.f$0 = mutableState;
                        VarHandle.storeStoreFence();
                        SurfaceKt.m242SurfaceT9BRK9s(modifierTestTag, roundedCornerShape, j, 0L, 0.0f, borderStrokeM36BorderStrokecXLIe8U, Thread_jvmKt.rememberComposableLambda(-243529724, workflowUiKt$$ExternalSyntheticLambda45, composerImpl), composerImpl, 12583302, 56);
                    } else {
                        composerImpl.startReplaceGroup(-1335327919);
                    }
                    composerImpl.end(false);
                    composerImpl.end(true);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                RemoteLabUiKt.CodeSlotBox((Character) this.f$0, this.f$1, this.f$2, (Modifier) this.f$3, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeCheckRow((String) this.f$0, this.f$1, this.f$2, (Function0) this.f$3, (Composer) obj, Updater.updateChangedFlags(3073));
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                boolean z3 = this.f$1;
                boolean z4 = this.f$2;
                WorkflowState workflowState = (WorkflowState) this.f$0;
                Function0 function0 = (Function0) this.f$3;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Modifier modifierM119paddingVpY3zN4 = OffsetKt.m119paddingVpY3zN4(companion, 16.0f, 14.0f);
                    ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.m123spacedBy0680j_4(8.0f), Alignment.Companion.Start, composerImpl2, 6);
                    int iHashCode2 = Long.hashCode(composerImpl2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = AbsoluteAlignment.materializeModifier(composerImpl2, modifierM119paddingVpY3zN4);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$2 = ComposeUiNode.Companion.Constructor;
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$2);
                    } else {
                        composerImpl2.useNode();
                    }
                    Updater.m259setimpl(composerImpl2, columnMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m259setimpl(composerImpl2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m257initimpl(composerImpl2, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m258reconcileimpl(composerImpl2, ComposeUiNode.Companion.ApplyOnDeactivatedNodeAssertion);
                    Updater.m259setimpl(composerImpl2, modifierMaterializeModifier2, ComposeUiNode.Companion.SetModifier);
                    String strStringResource2 = DpKt.stringResource(R.string.ue_vivo_rf_history_card_title, composerImpl2);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                    TextKt.m246TextNvy7gAk(strStringResource2, null, ColorKt.Ink, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).titleSmall, composerImpl2, 1573248, 0, 131002);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(z3 ? R.string.ue_vivo_rf_history_card_error : R.string.ue_vivo_rf_history_card_body, composerImpl2), null, z3 ? ColorKt.Danger : ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl2, 0, 0, 131066);
                    if (z4) {
                        composerImpl2.startReplaceGroup(-1353319589);
                        ProgressIndicatorKt.m235LinearProgressIndicatorrIrjwxo(SizeKt.fillMaxWidth(companion, 1.0f), 0L, 0L, 0, 0.0f, composerImpl2, 6, 30);
                    } else {
                        composerImpl2.startReplaceGroup(-1433799061);
                    }
                    composerImpl2.end(false);
                    KitKt.m679SecondaryButtonfWhpE4E(DpKt.stringResource(z4 ? R.string.ue_vivo_rf_history_checking : z3 ? R.string.ue_vivo_rf_history_retry : R.string.ue_vivo_rf_history_action, composerImpl2), TestTagKt.testTag(companion, "ue_vivo_rf_history_check_btn"), (z4 || workflowState.getRunning()) ? false : true, ColorKt.BrandContainer, null, function0, composerImpl2, 3120, 16);
                    composerImpl2.end(true);
                }
                break;
            default:
                Journey journey = (Journey) this.f$3;
                boolean z5 = this.f$1;
                boolean z6 = this.f$2;
                WorkflowState workflowState2 = (WorkflowState) this.f$0;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (!composerImpl3.shouldExecute((iIntValue3 & 3) != 2, 1 & iIntValue3)) {
                    composerImpl3.skipToGroupEnd();
                } else if (journey == Journey.Connection && (z5 || z6)) {
                    composerImpl3.startReplaceGroup(1773681069);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.journey_connection, composerImpl3), TestTagKt.testTag(companion, "step_title"), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(TypographyKt.LocalTypography)).titleMedium, composerImpl3, 48, 0, 131068);
                    composerImpl3.end(false);
                } else {
                    composerImpl3.startReplaceGroup(1773685989);
                    WorkflowUiKt.StepIntro(workflowState2, journey, composerImpl3, 0);
                    composerImpl3.end(false);
                }
                break;
        }
        return unit;
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda68(byte b) {
        this.$r8$classId = b;
    }
}
