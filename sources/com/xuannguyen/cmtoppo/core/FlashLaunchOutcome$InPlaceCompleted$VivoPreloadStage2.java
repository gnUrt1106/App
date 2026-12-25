package com.xuannguyen.cmtoppo.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class FlashLaunchOutcome$InPlaceCompleted$VivoPreloadStage2 implements FlashLaunchOutcome {
    public VivoGnssQuickFixResult autoGnss;
    public VivoFlashOrchestrator$PreloadStage2LaunchOutcome$Completed outcome;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlashLaunchOutcome$InPlaceCompleted$VivoPreloadStage2)) {
            return false;
        }
        FlashLaunchOutcome$InPlaceCompleted$VivoPreloadStage2 flashLaunchOutcome$InPlaceCompleted$VivoPreloadStage2 = (FlashLaunchOutcome$InPlaceCompleted$VivoPreloadStage2) obj;
        return this.outcome.equals(flashLaunchOutcome$InPlaceCompleted$VivoPreloadStage2.outcome) && Intrinsics.areEqual(this.autoGnss, flashLaunchOutcome$InPlaceCompleted$VivoPreloadStage2.autoGnss);
    }

    public final int hashCode() {
        int iHashCode = this.outcome.hashCode() * 31;
        VivoGnssQuickFixResult vivoGnssQuickFixResult = this.autoGnss;
        return iHashCode + (vivoGnssQuickFixResult == null ? 0 : vivoGnssQuickFixResult.hashCode());
    }

    public final String toString() {
        return "VivoPreloadStage2(outcome=" + this.outcome + ", autoGnss=" + this.autoGnss + ")";
    }
}
