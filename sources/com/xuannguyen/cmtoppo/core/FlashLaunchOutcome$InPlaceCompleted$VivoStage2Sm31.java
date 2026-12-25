package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class FlashLaunchOutcome$InPlaceCompleted$VivoStage2Sm31 implements FlashLaunchOutcome {
    public final VivoGnssQuickFixResult autoGnss;
    public final boolean ea56Missing;
    public final VivoFlashOrchestrator$Stage2LaunchOutcome$Completed outcome;

    public FlashLaunchOutcome$InPlaceCompleted$VivoStage2Sm31(VivoFlashOrchestrator$Stage2LaunchOutcome$Completed vivoFlashOrchestrator$Stage2LaunchOutcome$Completed, boolean z, VivoGnssQuickFixResult vivoGnssQuickFixResult) {
        this.outcome = vivoFlashOrchestrator$Stage2LaunchOutcome$Completed;
        this.ea56Missing = z;
        this.autoGnss = vivoGnssQuickFixResult;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlashLaunchOutcome$InPlaceCompleted$VivoStage2Sm31)) {
            return false;
        }
        FlashLaunchOutcome$InPlaceCompleted$VivoStage2Sm31 flashLaunchOutcome$InPlaceCompleted$VivoStage2Sm31 = (FlashLaunchOutcome$InPlaceCompleted$VivoStage2Sm31) obj;
        return this.outcome.equals(flashLaunchOutcome$InPlaceCompleted$VivoStage2Sm31.outcome) && this.ea56Missing == flashLaunchOutcome$InPlaceCompleted$VivoStage2Sm31.ea56Missing && Intrinsics.areEqual(this.autoGnss, flashLaunchOutcome$InPlaceCompleted$VivoStage2Sm31.autoGnss);
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(this.outcome.hashCode() * 31, 31, this.ea56Missing);
        VivoGnssQuickFixResult vivoGnssQuickFixResult = this.autoGnss;
        return iM + (vivoGnssQuickFixResult == null ? 0 : vivoGnssQuickFixResult.hashCode());
    }

    public final String toString() {
        return "VivoStage2Sm31(outcome=" + this.outcome + ", ea56Missing=" + this.ea56Missing + ", autoGnss=" + this.autoGnss + ")";
    }
}
