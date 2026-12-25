package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowRowScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.CompletionBoot;
import com.xuannguyen.cmtoppo.core.EngineResume;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.WorkerObservation;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda81 implements Function3 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ WorkflowState f$0;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda81(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i;
        byte b = this.$r8$classId;
        int i2 = R.string.temp_root_check;
        Unit unit = Unit.INSTANCE;
        WorkflowState workflowState = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((RowScope) obj).getClass();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(workflowState.preservationReviewPending ? R.string.keep_system_space_send_report : R.string.report_send_now, composerImpl), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl, 0, 0, 262142);
                }
                break;
            case 1:
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_handoff_body, composerImpl2), null, ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(TypographyKt.LocalTypography)).bodyMedium, composerImpl2, 384, 0, 131066);
                    workflowState.getClass();
                    composerImpl2.startReplaceGroup(-1166294012);
                    composerImpl2.end(false);
                }
                break;
            case 2:
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((FlowRowScopeInstance) obj).getClass();
                ComposerImpl composerImpl3 = (ComposerImpl) composer3;
                if (!composerImpl3.shouldExecute((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.review_title, composerImpl3), OffsetKt.m122paddingqDBjuR0$default(Modifier.Companion.$$INSTANCE, 0.0f, 0.0f, 8.0f, 0.0f, 11), ColorKt.Ink, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl3.consume(TypographyKt.LocalTypography)).titleMedium, composerImpl3, 432, 0, 131064);
                    RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
                    long j = workflowState.wipe ? ColorKt.WarningContainer : ColorKt.SuccessContainer;
                    WorkflowUiKt$$ExternalSyntheticLambda52 workflowUiKt$$ExternalSyntheticLambda52 = new WorkflowUiKt$$ExternalSyntheticLambda52((byte) 13);
                    workflowUiKt$$ExternalSyntheticLambda52.f$0 = workflowState;
                    VarHandle.storeStoreFence();
                    SurfaceKt.m242SurfaceT9BRK9s(null, roundedCornerShape, j, 0L, 0.0f, null, Thread_jvmKt.rememberComposableLambda(1814786147, workflowUiKt$$ExternalSyntheticLambda52, composerImpl3), composerImpl3, 12582912, 121);
                }
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                Composer composer4 = (Composer) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((RowScope) obj).getClass();
                ComposerImpl composerImpl4 = (ComposerImpl) composer4;
                if (!composerImpl4.shouldExecute((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    boolean z = workflowState.connectionReady;
                    String str = workflowState.photosAiLabelApproval;
                    boolean z2 = workflowState.photosAiLabelReady;
                    if (!z) {
                        i2 = R.string.action_open_connection;
                    } else if (z2 && Intrinsics.areEqual(str, "ACTIVE") && !workflowState.photosAiLabelApplied) {
                        i2 = R.string.photos_ai_apply;
                    } else if (z2 && !ArraysKt.toSet(new String[]{"ACTIVE", "PENDING"}).contains(str)) {
                        i2 = R.string.photos_ai_request;
                    }
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(i2, composerImpl4), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl4, 0, 0, 262142);
                }
                break;
            case 4:
                Composer composer5 = (Composer) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((RowScope) obj).getClass();
                ComposerImpl composerImpl5 = (ComposerImpl) composer5;
                if (!composerImpl5.shouldExecute((iIntValue5 & 17) != 16, iIntValue5 & 1)) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    if (!workflowState.connectionReady) {
                        i2 = R.string.action_open_connection;
                    } else if (workflowState.temporaryRootReady) {
                        i2 = R.string.temp_root_clean;
                    }
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(i2, composerImpl5), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl5, 0, 0, 262142);
                }
                break;
            case 5:
                Composer composer6 = (Composer) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((RowScope) obj).getClass();
                ComposerImpl composerImpl6 = (ComposerImpl) composer6;
                if (!composerImpl6.shouldExecute((iIntValue6 & 17) != 16, iIntValue6 & 1)) {
                    composerImpl6.skipToGroupEnd();
                } else {
                    String strStringResource = DpKt.stringResource(R.string.help_title, composerImpl6);
                    TextStyle textStyle = ((Typography) composerImpl6.consume(TypographyKt.LocalTypography)).titleSmall;
                    long j2 = ColorKt.Brand;
                    TextKt.m246TextNvy7gAk(strStringResource, null, j2, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, textStyle, composerImpl6, 384, 24576, 114682);
                    if (workflowState.appUpdate != null) {
                        composerImpl6.startReplaceGroup(1432517851);
                        BoxKt.Box(TestTagKt.testTag(ImageKt.m38backgroundbw27NRU(SizeKt.m132size3ABfNKs(OffsetKt.m122paddingqDBjuR0$default(Modifier.Companion.$$INSTANCE, 6.0f, 0.0f, 0.0f, 0.0f, 14), 9.0f), j2, RoundedCornerShapeKt.CircleShape), "update_dot"), composerImpl6, 0);
                    } else {
                        composerImpl6.startReplaceGroup(1321494250);
                    }
                    composerImpl6.end(false);
                }
                break;
            case 6:
                Composer composer7 = (Composer) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl7 = (ComposerImpl) composer7;
                if (!composerImpl7.shouldExecute((iIntValue7 & 17) != 16, iIntValue7 & 1)) {
                    composerImpl7.skipToGroupEnd();
                } else {
                    KitKt.m676Notice3IgeMak(workflowState.exportStatus, workflowState.exportFailed ? ColorKt.Warning : ColorKt.Brand, null, composerImpl7, 0, 4);
                }
                break;
            case 7:
                RomProfile romProfile = workflowState.profile;
                Composer composer8 = (Composer) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl8 = (ComposerImpl) composer8;
                if (!composerImpl8.shouldExecute((iIntValue8 & 17) != 16, iIntValue8 & 1)) {
                    composerImpl8.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(romProfile.getDevicePolicy() ? R.string.x10_policy_help : romProfile.getCapacityGuard() ? R.string.capacity_prepare_help : R.string.sim2_prepare_help, composerImpl8), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl8, 0, 0, 262142);
                }
                break;
            case 8:
                Composer composer9 = (Composer) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl9 = (ComposerImpl) composer9;
                if (!composerImpl9.shouldExecute((iIntValue9 & 17) != 16, iIntValue9 & 1)) {
                    composerImpl9.skipToGroupEnd();
                } else {
                    String str2 = workflowState.keepArt;
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(Intrinsics.areEqual(str2, "ART_BOOT_READY") ? R.string.keep_art_ready : Intrinsics.areEqual(str2, "FAILED") ? R.string.keep_art_failed : R.string.keep_art_pending, composerImpl9), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl9, 0, 0, 262142);
                }
                break;
            case 9:
                Composer composer10 = (Composer) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl10 = (ComposerImpl) composer10;
                if (!composerImpl10.shouldExecute((iIntValue10 & 17) != 16, iIntValue10 & 1)) {
                    composerImpl10.skipToGroupEnd();
                } else {
                    String str3 = workflowState.keepRecovery;
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(Intrinsics.areEqual(str3, "SOURCE_RECOVERED") ? R.string.keep_recovery_source : Intrinsics.areEqual(str3, "ROLLBACK_DATA_PENDING") ? R.string.keep_recovery_data_pending : R.string.keep_recovery_required, composerImpl10), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl10, 0, 0, 262142);
                }
                break;
            case 10:
                Composer composer11 = (Composer) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl11 = (ComposerImpl) composer11;
                if (!composerImpl11.shouldExecute((iIntValue11 & 17) != 16, iIntValue11 & 1)) {
                    composerImpl11.skipToGroupEnd();
                } else {
                    KitKt.InfoRow(DpKt.stringResource(R.string.engine_result_install, composerImpl11), DpKt.stringResource(workflowState.installCommitted ? R.string.engine_commit_confirmed : R.string.keep_install_unconfirmed, composerImpl11), composerImpl11, 0);
                    String strStringResource2 = DpKt.stringResource(R.string.engine_result_boot, composerImpl11);
                    int iOrdinal = workflowState.completionBoot.ordinal();
                    KitKt.InfoRow(strStringResource2, DpKt.stringResource(iOrdinal != 2 ? iOrdinal != 3 ? R.string.engine_unobserved : R.string.boot_needs_support : R.string.boot_target_done, composerImpl11), composerImpl11, 0);
                }
                break;
            case 11:
                Composer composer12 = (Composer) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl12 = (ComposerImpl) composer12;
                if (!composerImpl12.shouldExecute((iIntValue12 & 17) != 16, iIntValue12 & 1)) {
                    composerImpl12.skipToGroupEnd();
                } else {
                    String str4 = workflowState.status;
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                    TextKt.m246TextNvy7gAk(str4, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl12.consume(staticProvidableCompositionLocal)).bodyLarge, composerImpl12, 0, 0, 131070);
                    CompletionBoot completionBoot = workflowState.completionBoot;
                    if (completionBoot != CompletionBoot.AwaitingReboot) {
                        if (completionBoot == CompletionBoot.NeedsSupport) {
                            composerImpl12.startReplaceGroup(-1292995248);
                            TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.boot_diagnostic_help, composerImpl12), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl12.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl12, 0, 0, 131070);
                        } else {
                            composerImpl12.startReplaceGroup(-1636258578);
                        }
                        composerImpl12.end(false);
                    } else {
                        composerImpl12.startReplaceGroup(-1293001225);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.keep_install_manual_restart, composerImpl12), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl12.consume(staticProvidableCompositionLocal)).bodySmall, composerImpl12, 0, 0, 131070);
                        composerImpl12.end(false);
                    }
                }
                break;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                Composer composer13 = (Composer) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl13 = (ComposerImpl) composer13;
                if (!composerImpl13.shouldExecute((iIntValue13 & 17) != 16, iIntValue13 & 1)) {
                    composerImpl13.skipToGroupEnd();
                } else {
                    if (StringsKt.isBlank(workflowState.simNetworkStatus)) {
                        composerImpl13.startReplaceGroup(42575826);
                    } else {
                        composerImpl13.startReplaceGroup(-1792978356);
                        TextKt.m246TextNvy7gAk(workflowState.simNetworkStatus, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl13, 0, 0, 262142);
                    }
                    composerImpl13.end(false);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(workflowState.completionBoot == CompletionBoot.BootedTarget ? R.string.sim_test_calls : R.string.sim_postboot_help, composerImpl13), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl13, 0, 0, 262142);
                }
                break;
            case 13:
                Composer composer14 = (Composer) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl14 = (ComposerImpl) composer14;
                if (!composerImpl14.shouldExecute((iIntValue14 & 17) != 16, iIntValue14 & 1)) {
                    composerImpl14.skipToGroupEnd();
                } else {
                    KitKt.m676Notice3IgeMak(workflowState.rebootStatus, ColorKt.Brand, null, composerImpl14, 48, 4);
                }
                break;
            case 14:
                Composer composer15 = (Composer) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl15 = (ComposerImpl) composer15;
                if (!composerImpl15.shouldExecute((iIntValue15 & 17) != 16, iIntValue15 & 1)) {
                    composerImpl15.skipToGroupEnd();
                } else {
                    if (workflowState.engineResume == EngineResume.CONTINUE) {
                        i = R.string.engine_continue;
                    } else if (workflowState.profile.getSimUpgrade()) {
                        i = R.string.sim_session_stopped;
                    } else {
                        WorkerObservation workerObservation = workflowState.workerObservation;
                        if (workerObservation == WorkerObservation.UNKNOWN) {
                            i = R.string.worker_status_unknown;
                        } else if (workerObservation == WorkerObservation.RUNNING_OTHER_JOB) {
                            i = R.string.worker_status_other;
                        } else {
                            i = workflowState.getCanResume() ? R.string.resume_help : R.string.resume_missing;
                        }
                    }
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(i, composerImpl15), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl15.consume(TypographyKt.LocalTypography)).bodyMedium, composerImpl15, 0, 0, 131070);
                    KitKt.Hairline(null, composerImpl15, 0);
                    KitKt.InfoRow(DpKt.stringResource(R.string.label_target, composerImpl15), workflowState.targetVersion, composerImpl15, 0);
                    KitKt.Hairline(null, composerImpl15, 0);
                    KitKt.InfoRow(DpKt.stringResource(R.string.label_data, composerImpl15), DpKt.stringResource(workflowState.wipe ? R.string.data_wipe : R.string.data_keep, composerImpl15), composerImpl15, 0);
                }
                break;
            case 15:
                Composer composer16 = (Composer) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl16 = (ComposerImpl) composer16;
                if (!composerImpl16.shouldExecute((iIntValue16 & 17) != 16, iIntValue16 & 1)) {
                    composerImpl16.skipToGroupEnd();
                } else {
                    KitKt.m676Notice3IgeMak(workflowState.workerCheckFeedback, ColorKt.Brand, null, composerImpl16, 48, 4);
                }
                break;
            case 16:
                Composer composer17 = (Composer) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                ((RowScope) obj).getClass();
                ComposerImpl composerImpl17 = (ComposerImpl) composer17;
                if (!composerImpl17.shouldExecute((iIntValue17 & 17) != 16, iIntValue17 & 1)) {
                    composerImpl17.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(workflowState.profile.copiesDevice ? R.string.action_check_source : R.string.action_choose_rom, composerImpl17), null, ColorKt.Brand, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl17, 384, 0, 262138);
                }
                break;
            default:
                boolean z3 = workflowState.wipe;
                Composer composer18 = (Composer) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                ((RowScope) obj).getClass();
                ComposerImpl composerImpl18 = (ComposerImpl) composer18;
                if (!composerImpl18.shouldExecute((iIntValue18 & 17) != 16, iIntValue18 & 1)) {
                    composerImpl18.skipToGroupEnd();
                } else {
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(z3 ? R.string.action_reboot_wipe : R.string.action_reboot, composerImpl18), null, z3 ? ColorKt.Danger : ColorKt.Brand, 0L, FontWeight.SemiBold, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl18, 1572864, 0, 262074);
                }
                break;
        }
        return unit;
    }
}
