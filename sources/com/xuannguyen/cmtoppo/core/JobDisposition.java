package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.CompletionBoot;
import com.xuannguyen.cmtoppo.UiText;
import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public interface JobDisposition {

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ActiveOrPreparing implements JobDisposition {
        public final CleanRecovery cleanRecovery;
        public final boolean clearStaleCleanAbortErrors;
        public final FlashTelemetry flashTelemetry;
        public final File jobDir;
        public final SessionProjection projection;
        public final boolean releaseUnfixedDebugSession;
        public final Boolean resolvedSelectedWipe;
        public final UiText retryStatusOverride;
        public final boolean returnHomeWithRetryStatus;
        public final String stoppedFailureRaw;
        public final UiText stoppedStatusOverride;
        public final UiText workerStatusOverride;

        public ActiveOrPreparing(SessionProjection sessionProjection, File file, CleanRecovery cleanRecovery, boolean z, boolean z2, boolean z3, UiText uiText, Boolean bool, UiText uiText2, FlashTelemetry flashTelemetry, UiText uiText3, String str) {
            sessionProjection.getClass();
            file.getClass();
            cleanRecovery.getClass();
            this.projection = sessionProjection;
            this.jobDir = file;
            this.cleanRecovery = cleanRecovery;
            this.clearStaleCleanAbortErrors = z;
            this.releaseUnfixedDebugSession = z2;
            this.returnHomeWithRetryStatus = z3;
            this.retryStatusOverride = uiText;
            this.resolvedSelectedWipe = bool;
            this.workerStatusOverride = uiText2;
            this.flashTelemetry = flashTelemetry;
            this.stoppedStatusOverride = uiText3;
            this.stoppedFailureRaw = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ActiveOrPreparing)) {
                return false;
            }
            ActiveOrPreparing activeOrPreparing = (ActiveOrPreparing) obj;
            return Intrinsics.areEqual(this.projection, activeOrPreparing.projection) && Intrinsics.areEqual(this.jobDir, activeOrPreparing.jobDir) && this.cleanRecovery == activeOrPreparing.cleanRecovery && this.clearStaleCleanAbortErrors == activeOrPreparing.clearStaleCleanAbortErrors && this.releaseUnfixedDebugSession == activeOrPreparing.releaseUnfixedDebugSession && this.returnHomeWithRetryStatus == activeOrPreparing.returnHomeWithRetryStatus && Intrinsics.areEqual(this.retryStatusOverride, activeOrPreparing.retryStatusOverride) && Intrinsics.areEqual(this.resolvedSelectedWipe, activeOrPreparing.resolvedSelectedWipe) && Intrinsics.areEqual(this.workerStatusOverride, activeOrPreparing.workerStatusOverride) && Intrinsics.areEqual(this.flashTelemetry, activeOrPreparing.flashTelemetry) && Intrinsics.areEqual(this.stoppedStatusOverride, activeOrPreparing.stoppedStatusOverride) && Intrinsics.areEqual(this.stoppedFailureRaw, activeOrPreparing.stoppedFailureRaw);
        }

        @Override // com.xuannguyen.cmtoppo.core.JobDisposition
        public final SessionProjection getProjection() {
            return this.projection;
        }

        public final int hashCode() {
            int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.cleanRecovery.hashCode() + ((this.jobDir.hashCode() + (this.projection.hashCode() * 31)) * 31)) * 31, 31, this.clearStaleCleanAbortErrors), 31, this.releaseUnfixedDebugSession), 31, this.returnHomeWithRetryStatus);
            UiText uiText = this.retryStatusOverride;
            int iHashCode = (iM + (uiText == null ? 0 : uiText.hashCode())) * 31;
            Boolean bool = this.resolvedSelectedWipe;
            int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            UiText uiText2 = this.workerStatusOverride;
            int iHashCode3 = (iHashCode2 + (uiText2 == null ? 0 : uiText2.hashCode())) * 31;
            FlashTelemetry flashTelemetry = this.flashTelemetry;
            int iHashCode4 = (iHashCode3 + (flashTelemetry == null ? 0 : flashTelemetry.hashCode())) * 31;
            UiText uiText3 = this.stoppedStatusOverride;
            int iHashCode5 = (iHashCode4 + (uiText3 == null ? 0 : uiText3.hashCode())) * 31;
            String str = this.stoppedFailureRaw;
            return iHashCode5 + (str != null ? str.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ActiveOrPreparing(projection=");
            sb.append(this.projection);
            sb.append(", jobDir=");
            sb.append(this.jobDir);
            sb.append(", cleanRecovery=");
            sb.append(this.cleanRecovery);
            sb.append(", clearStaleCleanAbortErrors=");
            sb.append(this.clearStaleCleanAbortErrors);
            sb.append(", releaseUnfixedDebugSession=");
            ErrorCode$EnumUnboxingLocalUtility.m(sb, this.releaseUnfixedDebugSession, ", returnHomeWithRetryStatus=", this.returnHomeWithRetryStatus, ", retryStatusOverride=");
            sb.append(this.retryStatusOverride);
            sb.append(", resolvedSelectedWipe=");
            sb.append(this.resolvedSelectedWipe);
            sb.append(", workerStatusOverride=");
            sb.append(this.workerStatusOverride);
            sb.append(", flashTelemetry=");
            sb.append(this.flashTelemetry);
            sb.append(", stoppedStatusOverride=");
            sb.append(this.stoppedStatusOverride);
            sb.append(", stoppedFailureRaw=");
            sb.append(this.stoppedFailureRaw);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class CancellingInFlight implements JobDisposition {
        public final Integer flashStep;
        public final SessionProjection projection;
        public final UiText statusText;

        public CancellingInFlight(SessionProjection sessionProjection, UiText uiText, Integer num) {
            sessionProjection.getClass();
            this.projection = sessionProjection;
            this.statusText = uiText;
            this.flashStep = num;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CancellingInFlight)) {
                return false;
            }
            CancellingInFlight cancellingInFlight = (CancellingInFlight) obj;
            return Intrinsics.areEqual(this.projection, cancellingInFlight.projection) && Intrinsics.areEqual(this.statusText, cancellingInFlight.statusText) && Intrinsics.areEqual(this.flashStep, cancellingInFlight.flashStep);
        }

        @Override // com.xuannguyen.cmtoppo.core.JobDisposition
        public final SessionProjection getProjection() {
            return this.projection;
        }

        public final int hashCode() {
            int iHashCode = this.projection.hashCode() * 31;
            UiText uiText = this.statusText;
            int iHashCode2 = (iHashCode + (uiText == null ? 0 : uiText.hashCode())) * 31;
            Integer num = this.flashStep;
            return iHashCode2 + (num != null ? num.hashCode() : 0);
        }

        public final String toString() {
            return "CancellingInFlight(projection=" + this.projection + ", statusText=" + this.statusText + ", flashStep=" + this.flashStep + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Committed implements JobDisposition {
        public final boolean clearRebootStatus;
        public final CompletionBoot completionBoot;
        public final File jobDir;
        public final boolean keepCleanupDone;
        public final KeepPostbootSummary keepPostbootSummary;
        public final ArrayList obligations;
        public final SessionProjection projection;
        public final String rebootBlockedText;
        public final Boolean resolvedSelectedWipe;
        public final UiText statusText;

        public Committed(SessionProjection sessionProjection, File file, CompletionBoot completionBoot, UiText uiText, String str, boolean z, boolean z2, KeepPostbootSummary keepPostbootSummary, Boolean bool, ArrayList arrayList) {
            sessionProjection.getClass();
            file.getClass();
            str.getClass();
            keepPostbootSummary.getClass();
            this.projection = sessionProjection;
            this.jobDir = file;
            this.completionBoot = completionBoot;
            this.statusText = uiText;
            this.rebootBlockedText = str;
            this.clearRebootStatus = z;
            this.keepCleanupDone = z2;
            this.keepPostbootSummary = keepPostbootSummary;
            this.resolvedSelectedWipe = bool;
            this.obligations = arrayList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Committed)) {
                return false;
            }
            Committed committed = (Committed) obj;
            return Intrinsics.areEqual(this.projection, committed.projection) && Intrinsics.areEqual(this.jobDir, committed.jobDir) && this.completionBoot == committed.completionBoot && this.statusText.equals(committed.statusText) && Intrinsics.areEqual(this.rebootBlockedText, committed.rebootBlockedText) && this.clearRebootStatus == committed.clearRebootStatus && this.keepCleanupDone == committed.keepCleanupDone && Intrinsics.areEqual(this.keepPostbootSummary, committed.keepPostbootSummary) && Intrinsics.areEqual(this.resolvedSelectedWipe, committed.resolvedSelectedWipe) && this.obligations.equals(committed.obligations);
        }

        @Override // com.xuannguyen.cmtoppo.core.JobDisposition
        public final SessionProjection getProjection() {
            return this.projection;
        }

        public final int hashCode() {
            int iHashCode = (this.keepPostbootSummary.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.statusText.hashCode() + ((this.completionBoot.hashCode() + ((this.jobDir.hashCode() + (this.projection.hashCode() * 31)) * 31)) * 31)) * 31, 31, this.rebootBlockedText), 31, this.clearRebootStatus), 31, this.keepCleanupDone)) * 31;
            Boolean bool = this.resolvedSelectedWipe;
            return this.obligations.hashCode() + ((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Committed(projection=");
            sb.append(this.projection);
            sb.append(", jobDir=");
            sb.append(this.jobDir);
            sb.append(", completionBoot=");
            sb.append(this.completionBoot);
            sb.append(", statusText=");
            sb.append(this.statusText);
            sb.append(", rebootBlockedText=");
            ErrorCode$EnumUnboxingLocalUtility.m(sb, this.rebootBlockedText, ", clearRebootStatus=", this.clearRebootStatus, ", keepCleanupDone=");
            sb.append(this.keepCleanupDone);
            sb.append(", keepPostbootSummary=");
            sb.append(this.keepPostbootSummary);
            sb.append(", resolvedSelectedWipe=");
            sb.append(this.resolvedSelectedWipe);
            sb.append(", obligations=");
            sb.append(this.obligations);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class EngineCancelled implements JobDisposition {
        public final SessionProjection projection;
        public final UiText statusText;

        public EngineCancelled(SessionProjection sessionProjection, UiText uiText) {
            sessionProjection.getClass();
            this.projection = sessionProjection;
            this.statusText = uiText;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EngineCancelled)) {
                return false;
            }
            EngineCancelled engineCancelled = (EngineCancelled) obj;
            return Intrinsics.areEqual(this.projection, engineCancelled.projection) && this.statusText.equals(engineCancelled.statusText);
        }

        @Override // com.xuannguyen.cmtoppo.core.JobDisposition
        public final SessionProjection getProjection() {
            return this.projection;
        }

        public final int hashCode() {
            return this.statusText.hashCode() + (this.projection.hashCode() * 31);
        }

        public final String toString() {
            return "EngineCancelled(projection=" + this.projection + ", statusText=" + this.statusText + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class NoActiveJob implements JobDisposition {
        public final SessionProjection projection;

        public NoActiveJob(SessionProjection sessionProjection) {
            this.projection = sessionProjection;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof NoActiveJob) && this.projection.equals(((NoActiveJob) obj).projection);
        }

        @Override // com.xuannguyen.cmtoppo.core.JobDisposition
        public final SessionProjection getProjection() {
            return this.projection;
        }

        public final int hashCode() {
            return this.projection.hashCode();
        }

        public final String toString() {
            return "NoActiveJob(projection=" + this.projection + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class SupportRequired implements JobDisposition {
        public final SessionProjection projection;
        public final EngineResume resume;
        public final UiText statusText;

        public SupportRequired(SessionProjection sessionProjection, EngineResume engineResume, UiText uiText) {
            sessionProjection.getClass();
            engineResume.getClass();
            this.projection = sessionProjection;
            this.resume = engineResume;
            this.statusText = uiText;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SupportRequired)) {
                return false;
            }
            SupportRequired supportRequired = (SupportRequired) obj;
            return Intrinsics.areEqual(this.projection, supportRequired.projection) && this.resume == supportRequired.resume && this.statusText.equals(supportRequired.statusText);
        }

        @Override // com.xuannguyen.cmtoppo.core.JobDisposition
        public final SessionProjection getProjection() {
            return this.projection;
        }

        public final int hashCode() {
            return this.statusText.hashCode() + ((this.resume.hashCode() + (this.projection.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "SupportRequired(projection=" + this.projection + ", resume=" + this.resume + ", statusText=" + this.statusText + ")";
        }
    }

    SessionProjection getProjection();
}
