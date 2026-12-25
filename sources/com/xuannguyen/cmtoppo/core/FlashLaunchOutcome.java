package com.xuannguyen.cmtoppo.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public interface FlashLaunchOutcome {

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AsyncWorkerStarted implements FlashLaunchOutcome {
        public final boolean alreadyRunning;

        public AsyncWorkerStarted(boolean z) {
            this.alreadyRunning = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AsyncWorkerStarted) && this.alreadyRunning == ((AsyncWorkerStarted) obj).alreadyRunning;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.alreadyRunning);
        }

        public final String toString() {
            return "AsyncWorkerStarted(alreadyRunning=" + this.alreadyRunning + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class KeepGateRefused implements FlashLaunchOutcome {
        public static final KeepGateRefused INSTANCE = new KeepGateRefused();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof KeepGateRefused);
        }

        public final int hashCode() {
            return 1457230363;
        }

        public final String toString() {
            return "KeepGateRefused";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class PreparationUpdatedRetry implements FlashLaunchOutcome {
        public static final PreparationUpdatedRetry INSTANCE = new PreparationUpdatedRetry();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PreparationUpdatedRetry);
        }

        public final int hashCode() {
            return -37299393;
        }

        public final String toString() {
            return "PreparationUpdatedRetry";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class DryRunPassed implements FlashLaunchOutcome {
        public final Boolean vivoStage2Ea56Missing;

        public DryRunPassed(Boolean bool) {
            this.vivoStage2Ea56Missing = bool;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DryRunPassed) && Intrinsics.areEqual(this.vivoStage2Ea56Missing, ((DryRunPassed) obj).vivoStage2Ea56Missing);
        }

        public final int hashCode() {
            Boolean bool = this.vivoStage2Ea56Missing;
            if (bool == null) {
                return 0;
            }
            return bool.hashCode();
        }

        public final String toString() {
            return "DryRunPassed(vivoStage2Ea56Missing=" + this.vivoStage2Ea56Missing + ")";
        }

        public /* synthetic */ DryRunPassed() {
            this(null);
        }
    }
}
