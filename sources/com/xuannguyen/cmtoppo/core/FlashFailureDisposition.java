package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class FlashFailureDisposition {
    public boolean cleanedStagedVivoOuter;
    public boolean eligibleForPreWriteKeepRefusal;
    public WorkerObservation nextWorkerObservation;
    public boolean simSourceChangedReset;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlashFailureDisposition)) {
            return false;
        }
        FlashFailureDisposition flashFailureDisposition = (FlashFailureDisposition) obj;
        return this.eligibleForPreWriteKeepRefusal == flashFailureDisposition.eligibleForPreWriteKeepRefusal && this.simSourceChangedReset == flashFailureDisposition.simSourceChangedReset && this.cleanedStagedVivoOuter == flashFailureDisposition.cleanedStagedVivoOuter && this.nextWorkerObservation == flashFailureDisposition.nextWorkerObservation;
    }

    public final int hashCode() {
        return this.nextWorkerObservation.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.eligibleForPreWriteKeepRefusal) * 31, 31, this.simSourceChangedReset), 31, this.cleanedStagedVivoOuter);
    }

    public final String toString() {
        return "FlashFailureDisposition(eligibleForPreWriteKeepRefusal=" + this.eligibleForPreWriteKeepRefusal + ", simSourceChangedReset=" + this.simSourceChangedReset + ", cleanedStagedVivoOuter=" + this.cleanedStagedVivoOuter + ", nextWorkerObservation=" + this.nextWorkerObservation + ")";
    }
}
