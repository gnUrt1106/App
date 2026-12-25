package com.xuannguyen.cmtoppo.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class FlashPhaseProgress {
    public final FlashPhaseKey key;
    public final Integer minPercent;
    public final Integer stepIndex;

    public FlashPhaseProgress(FlashPhaseKey flashPhaseKey, Integer num, Integer num2) {
        flashPhaseKey.getClass();
        this.key = flashPhaseKey;
        this.stepIndex = num;
        this.minPercent = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlashPhaseProgress)) {
            return false;
        }
        FlashPhaseProgress flashPhaseProgress = (FlashPhaseProgress) obj;
        return this.key == flashPhaseProgress.key && Intrinsics.areEqual(this.stepIndex, flashPhaseProgress.stepIndex) && Intrinsics.areEqual(this.minPercent, flashPhaseProgress.minPercent);
    }

    public final int hashCode() {
        int iHashCode = this.key.hashCode() * 31;
        Integer num = this.stepIndex;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.minPercent;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "FlashPhaseProgress(key=" + this.key + ", stepIndex=" + this.stepIndex + ", minPercent=" + this.minPercent + ")";
    }
}
