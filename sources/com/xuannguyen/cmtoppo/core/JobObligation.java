package com.xuannguyen.cmtoppo.core;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public interface JobObligation {

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ObserveKeepDisplay implements JobObligation {
        public File jobDir;
        public SessionReceipt receipt;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ObserveKeepDisplay)) {
                return false;
            }
            ObserveKeepDisplay observeKeepDisplay = (ObserveKeepDisplay) obj;
            return Intrinsics.areEqual(this.jobDir, observeKeepDisplay.jobDir) && this.receipt.equals(observeKeepDisplay.receipt);
        }

        public final int hashCode() {
            return this.receipt.hashCode() + (this.jobDir.hashCode() * 31);
        }

        public final String toString() {
            return "ObserveKeepDisplay(jobDir=" + this.jobDir + ", receipt=" + this.receipt + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ObserveKeepLabBoot implements JobObligation {
        public boolean archivedSpaceTrial;
        public File jobDir;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ObserveKeepLabBoot)) {
                return false;
            }
            ObserveKeepLabBoot observeKeepLabBoot = (ObserveKeepLabBoot) obj;
            return Intrinsics.areEqual(this.jobDir, observeKeepLabBoot.jobDir) && this.archivedSpaceTrial == observeKeepLabBoot.archivedSpaceTrial;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.archivedSpaceTrial) + (this.jobDir.hashCode() * 31);
        }

        public final String toString() {
            return "ObserveKeepLabBoot(jobDir=" + this.jobDir + ", archivedSpaceTrial=" + this.archivedSpaceTrial + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class PollSimPostboot implements JobObligation {
        public File jobDir;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PollSimPostboot) && Intrinsics.areEqual(this.jobDir, ((PollSimPostboot) obj).jobDir);
        }

        public final int hashCode() {
            return this.jobDir.hashCode();
        }

        public final String toString() {
            return "PollSimPostboot(jobDir=" + this.jobDir + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ProbeVivoZaloAudioPostboot implements JobObligation {
        public File jobDir;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ProbeVivoZaloAudioPostboot) && Intrinsics.areEqual(this.jobDir, ((ProbeVivoZaloAudioPostboot) obj).jobDir);
        }

        public final int hashCode() {
            return this.jobDir.hashCode();
        }

        public final String toString() {
            return "ProbeVivoZaloAudioPostboot(jobDir=" + this.jobDir + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ReportOrderCompletion implements JobObligation {
        public File jobDir;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ReportOrderCompletion) && Intrinsics.areEqual(this.jobDir, ((ReportOrderCompletion) obj).jobDir);
        }

        public final int hashCode() {
            return this.jobDir.hashCode();
        }

        public final String toString() {
            return "ReportOrderCompletion(jobDir=" + this.jobDir + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class RestoreStockOta implements JobObligation {
        public File jobDir;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RestoreStockOta) && Intrinsics.areEqual(this.jobDir, ((RestoreStockOta) obj).jobDir);
        }

        public final int hashCode() {
            return this.jobDir.hashCode();
        }

        public final String toString() {
            return "RestoreStockOta(jobDir=" + this.jobDir + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class RunPrebootFinalization implements JobObligation {
        public File jobDir;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RunPrebootFinalization) && Intrinsics.areEqual(this.jobDir, ((RunPrebootFinalization) obj).jobDir);
        }

        public final int hashCode() {
            return this.jobDir.hashCode();
        }

        public final String toString() {
            return "RunPrebootFinalization(jobDir=" + this.jobDir + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class RunVivoAutoGnssQuickFix implements JobObligation {
        public File jobDir;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RunVivoAutoGnssQuickFix) && Intrinsics.areEqual(this.jobDir, ((RunVivoAutoGnssQuickFix) obj).jobDir);
        }

        public final int hashCode() {
            return this.jobDir.hashCode();
        }

        public final String toString() {
            return "RunVivoAutoGnssQuickFix(jobDir=" + this.jobDir + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class VerifyVivoDeviceNoticePostboot implements JobObligation {
        public File jobDir;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof VerifyVivoDeviceNoticePostboot) && Intrinsics.areEqual(this.jobDir, ((VerifyVivoDeviceNoticePostboot) obj).jobDir);
        }

        public final int hashCode() {
            return this.jobDir.hashCode();
        }

        public final String toString() {
            return "VerifyVivoDeviceNoticePostboot(jobDir=" + this.jobDir + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class VerifyVivoRfPostboot implements JobObligation {
        public String deviceId;
        public File jobDir;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VerifyVivoRfPostboot)) {
                return false;
            }
            VerifyVivoRfPostboot verifyVivoRfPostboot = (VerifyVivoRfPostboot) obj;
            return Intrinsics.areEqual(this.jobDir, verifyVivoRfPostboot.jobDir) && Intrinsics.areEqual(this.deviceId, verifyVivoRfPostboot.deviceId);
        }

        public final int hashCode() {
            return this.deviceId.hashCode() + (this.jobDir.hashCode() * 31);
        }

        public final String toString() {
            return "VerifyVivoRfPostboot(jobDir=" + this.jobDir + ", deviceId=" + this.deviceId + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class VerifyVivoStage2Postboot implements JobObligation {
        public File jobDir;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof VerifyVivoStage2Postboot) && Intrinsics.areEqual(this.jobDir, ((VerifyVivoStage2Postboot) obj).jobDir);
        }

        public final int hashCode() {
            return this.jobDir.hashCode();
        }

        public final String toString() {
            return "VerifyVivoStage2Postboot(jobDir=" + this.jobDir + ")";
        }
    }
}
