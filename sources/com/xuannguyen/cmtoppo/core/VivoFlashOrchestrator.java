package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoFlashOrchestrator {
    public static final VivoFlashOrchestrator INSTANCE = new VivoFlashOrchestrator();
    public static final Regex SPL_DATE_REGEX = new Regex("^[0-9]{4}-[0-9]{2}-[0-9]{2}$");

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class CnCameraPhase {
        public static final /* synthetic */ CnCameraPhase[] $VALUES;

        /* JADX INFO: Fake field, exist only in values array */
        CnCameraPhase EF5;

        static {
            CnCameraPhase[] cnCameraPhaseArr = {new CnCameraPhase("DUMPING_NV", 0), new CnCameraPhase("UPLOADING_NV", 1), new CnCameraPhase("DRY_RUN", 2), new CnCameraPhase("APPLYING_CN_CAMERA", 3), new CnCameraPhase("PURGING_ROOT_ARTIFACTS", 4)};
            $VALUES = cnCameraPhaseArr;
            ResultKt.enumEntries(cnCameraPhaseArr);
        }

        public static CnCameraPhase valueOf(String str) {
            return (CnCameraPhase) Enum.valueOf(CnCameraPhase.class, str);
        }

        public static CnCameraPhase[] values() {
            return (CnCameraPhase[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class DeviceNoticePhase {
        public static final /* synthetic */ DeviceNoticePhase[] $VALUES;

        /* JADX INFO: Fake field, exist only in values array */
        DeviceNoticePhase EF5;

        static {
            DeviceNoticePhase[] deviceNoticePhaseArr = {new DeviceNoticePhase("DRY_RUN", 0), new DeviceNoticePhase("APPLYING_DEVICE_NOTICE", 1), new DeviceNoticePhase("PURGING_ROOT_ARTIFACTS", 2)};
            $VALUES = deviceNoticePhaseArr;
            ResultKt.enumEntries(deviceNoticePhaseArr);
        }

        public static DeviceNoticePhase valueOf(String str) {
            return (DeviceNoticePhase) Enum.valueOf(DeviceNoticePhase.class, str);
        }

        public static DeviceNoticePhase[] values() {
            return (DeviceNoticePhase[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public abstract class LaunchOutcome {

        /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
        public final class DryRunPassed extends LaunchOutcome {
            public String dryRunOutput;
            public VivoNvBackupReceipt receipt;
            public boolean splDowngrade;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof DryRunPassed)) {
                    return false;
                }
                DryRunPassed dryRunPassed = (DryRunPassed) obj;
                return Intrinsics.areEqual(this.receipt, dryRunPassed.receipt) && this.dryRunOutput.equals(dryRunPassed.dryRunOutput) && this.splDowngrade == dryRunPassed.splDowngrade;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.splDowngrade) + ObjectListKt$$ExternalSyntheticOutline0.m(this.receipt.hashCode() * 31, 31, this.dryRunOutput);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("DryRunPassed(receipt=");
                sb.append(this.receipt);
                sb.append(", dryRunOutput=");
                sb.append(this.dryRunOutput);
                sb.append(", splDowngrade=");
                return ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.splDowngrade, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
        public final class Started extends LaunchOutcome {
            public String dryRunOutput;
            public VivoNvBackupReceipt receipt;
            public boolean splDowngrade;
            public String startOutput;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Started)) {
                    return false;
                }
                Started started = (Started) obj;
                return Intrinsics.areEqual(this.receipt, started.receipt) && Intrinsics.areEqual(this.dryRunOutput, started.dryRunOutput) && this.startOutput.equals(started.startOutput) && this.splDowngrade == started.splDowngrade;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.splDowngrade) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.receipt.hashCode() * 31, 31, this.dryRunOutput), 31, this.startOutput);
            }

            public final String toString() {
                return "Started(receipt=" + this.receipt + ", dryRunOutput=" + this.dryRunOutput + ", startOutput=" + this.startOutput + ", splDowngrade=" + this.splDowngrade + ")";
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Phase {
        public static final /* synthetic */ Phase[] $VALUES;

        /* JADX INFO: Fake field, exist only in values array */
        Phase EF5;

        static {
            Phase[] phaseArr = {new Phase("DUMPING_NV", 0), new Phase("UPLOADING_NV", 1), new Phase("FETCHING_RESTORE_BACKUP", 2), new Phase("DRY_RUN", 3), new Phase("STARTING_RUN", 4)};
            $VALUES = phaseArr;
            ResultKt.enumEntries(phaseArr);
        }

        public static Phase valueOf(String str) {
            return (Phase) Enum.valueOf(Phase.class, str);
        }

        public static Phase[] values() {
            return (Phase[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class PostFixRetryOutcome {
        public boolean accepted;
        public String output;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PostFixRetryOutcome)) {
                return false;
            }
            PostFixRetryOutcome postFixRetryOutcome = (PostFixRetryOutcome) obj;
            return this.accepted == postFixRetryOutcome.accepted && this.output.equals(postFixRetryOutcome.output);
        }

        public final int hashCode() {
            return this.output.hashCode() + (Boolean.hashCode(this.accepted) * 31);
        }

        public final String toString() {
            return "PostFixRetryOutcome(accepted=" + this.accepted + ", output=" + this.output + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class PreloadStage2Phase {
        public static final /* synthetic */ PreloadStage2Phase[] $VALUES;

        /* JADX INFO: Fake field, exist only in values array */
        PreloadStage2Phase EF5;

        static {
            PreloadStage2Phase[] preloadStage2PhaseArr = {new PreloadStage2Phase("DUMPING_NV", 0), new PreloadStage2Phase("UPLOADING_NV", 1), new PreloadStage2Phase("DRY_RUN", 2), new PreloadStage2Phase("APPLYING_PRELOAD_STAGE2", 3), new PreloadStage2Phase("PURGING_ROOT_ARTIFACTS", 4)};
            $VALUES = preloadStage2PhaseArr;
            ResultKt.enumEntries(preloadStage2PhaseArr);
        }

        public static PreloadStage2Phase valueOf(String str) {
            return (PreloadStage2Phase) Enum.valueOf(PreloadStage2Phase.class, str);
        }

        public static PreloadStage2Phase[] values() {
            return (PreloadStage2Phase[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class RfUpgradePhase {
        public static final /* synthetic */ RfUpgradePhase[] $VALUES;

        /* JADX INFO: Fake field, exist only in values array */
        RfUpgradePhase EF5;

        static {
            RfUpgradePhase[] rfUpgradePhaseArr = {new RfUpgradePhase("DUMPING_NV", 0), new RfUpgradePhase("UPLOADING_NV", 1), new RfUpgradePhase("DRY_RUN", 2), new RfUpgradePhase("APPLYING_RF", 3), new RfUpgradePhase("AI_OPTIMIZING", 4), new RfUpgradePhase("PURGING_ROOT_ARTIFACTS", 5)};
            $VALUES = rfUpgradePhaseArr;
            ResultKt.enumEntries(rfUpgradePhaseArr);
        }

        public static RfUpgradePhase valueOf(String str) {
            return (RfUpgradePhase) Enum.valueOf(RfUpgradePhase.class, str);
        }

        public static RfUpgradePhase[] values() {
            return (RfUpgradePhase[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Stage2Phase {
        public static final /* synthetic */ Stage2Phase[] $VALUES;

        /* JADX INFO: Fake field, exist only in values array */
        Stage2Phase EF5;

        static {
            Stage2Phase[] stage2PhaseArr = {new Stage2Phase("FETCHING_STAGE1_CALIBRAT", 0), new Stage2Phase("DUMPING_PREMINT_NV", 1), new Stage2Phase("UPLOADING_PREMINT_NV", 2), new Stage2Phase("DRY_RUN", 3), new Stage2Phase("MINTING_SM31", 4), new Stage2Phase("UPLOADING_SM31_MINTED", 5), new Stage2Phase("PURGING_ROOT_ARTIFACTS", 6)};
            $VALUES = stage2PhaseArr;
            ResultKt.enumEntries(stage2PhaseArr);
        }

        public static Stage2Phase valueOf(String str) {
            return (Stage2Phase) Enum.valueOf(Stage2Phase.class, str);
        }

        public static Stage2Phase[] values() {
            return (Stage2Phase[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ZaloAudioPhase {
        public static final /* synthetic */ ZaloAudioPhase[] $VALUES;

        /* JADX INFO: Fake field, exist only in values array */
        ZaloAudioPhase EF5;

        static {
            ZaloAudioPhase[] zaloAudioPhaseArr = {new ZaloAudioPhase("DRY_RUN", 0), new ZaloAudioPhase("APPLYING_ZALO_AUDIO", 1), new ZaloAudioPhase("PURGING_ROOT_ARTIFACTS", 2)};
            $VALUES = zaloAudioPhaseArr;
            ResultKt.enumEntries(zaloAudioPhaseArr);
        }

        public static ZaloAudioPhase valueOf(String str) {
            return (ZaloAudioPhase) Enum.valueOf(ZaloAudioPhase.class, str);
        }

        public static ZaloAudioPhase[] values() {
            return (ZaloAudioPhase[]) $VALUES.clone();
        }
    }

    public static boolean canReboot(RomProfile romProfile, File file) {
        romProfile.getClass();
        if (!romProfile.isVivo()) {
            return Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, "done"), LinkOption.NOFOLLOW_LINKS);
        }
        boolean zAccepted = InstallCompletion.accepted(romProfile, file);
        if (zAccepted) {
            VivoNvBackup vivoNvBackup = VivoNvBackup.INSTANCE;
            VivoNvBackup.purgeRestoredStaging(file);
        }
        return zAccepted;
    }

    public static void stageRfRuntimeInputs(File file, String str, boolean z, String str2, VivoVerifiedBomsBundle vivoVerifiedBomsBundle, VivoSignedRfRecipeBundle vivoSignedRfRecipeBundle, VivoSignedRfProbeBundle vivoSignedRfProbeBundle) {
        file.getClass();
        str.getClass();
        JSONObject jSONObjectPut = new JSONObject().put("mode", str).put("skipNvramGz", z);
        if (str2 != null && !StringsKt.isBlank(str2)) {
            jSONObjectPut.put("stockNt00Origin", str2);
        }
        String string = jSONObjectPut.toString();
        string.getClass();
        SimUpgrade simUpgrade = JobStore.Companion;
        SimUpgrade.atomic(new File(file, "vivo-rf-request.json"), string.concat("\n"));
        if (vivoVerifiedBomsBundle != null && vivoVerifiedBomsBundle.count > 0) {
            File file2 = new File(file, "verified-boms.wire");
            byte[] bytes = vivoVerifiedBomsBundle.wire.getBytes(Charsets.UTF_8);
            bytes.getClass();
            SimUpgrade.atomic(file2, bytes);
            SimUpgrade.atomic(new File(file, "verified-boms.sig"), vivoVerifiedBomsBundle.signature);
        }
        if (str.equals("apply_recipe")) {
            if (vivoSignedRfRecipeBundle == null) {
                Util$$ExternalSyntheticLambda2.m("VIVO_RF_RECIPE_REQUIRED");
                return;
            }
            File file3 = new File(file, "signed-recipe.wire");
            byte[] bytes2 = vivoSignedRfRecipeBundle.wire.getBytes(Charsets.UTF_8);
            bytes2.getClass();
            SimUpgrade.atomic(file3, bytes2);
            SimUpgrade.atomic(new File(file, "signed-recipe.sig"), vivoSignedRfRecipeBundle.signature);
        }
        if (str.equals("run_probe")) {
            if (vivoSignedRfProbeBundle == null) {
                Util$$ExternalSyntheticLambda2.m("VIVO_RF_PROBE_REQUIRED");
                return;
            }
            File file4 = new File(file, "signed-probe.wire");
            byte[] bytes3 = vivoSignedRfProbeBundle.wire.getBytes(Charsets.UTF_8);
            bytes3.getClass();
            SimUpgrade.atomic(file4, bytes3);
            SimUpgrade.atomic(new File(file, "signed-probe.sig"), vivoSignedRfProbeBundle.signature);
        }
    }
}
