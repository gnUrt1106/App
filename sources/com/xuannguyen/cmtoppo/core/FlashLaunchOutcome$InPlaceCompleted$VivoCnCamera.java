package com.xuannguyen.cmtoppo.core;

import com.xuannguyen.cmtoppo.DeviceInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class FlashLaunchOutcome$InPlaceCompleted$VivoCnCamera implements FlashLaunchOutcome {
    public DeviceInfo freshInfo;
    public VivoFlashOrchestrator$CnCameraLaunchOutcome$Completed outcome;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlashLaunchOutcome$InPlaceCompleted$VivoCnCamera)) {
            return false;
        }
        FlashLaunchOutcome$InPlaceCompleted$VivoCnCamera flashLaunchOutcome$InPlaceCompleted$VivoCnCamera = (FlashLaunchOutcome$InPlaceCompleted$VivoCnCamera) obj;
        return Intrinsics.areEqual(this.outcome, flashLaunchOutcome$InPlaceCompleted$VivoCnCamera.outcome) && Intrinsics.areEqual(this.freshInfo, flashLaunchOutcome$InPlaceCompleted$VivoCnCamera.freshInfo);
    }

    public final int hashCode() {
        return this.freshInfo.hashCode() + (this.outcome.hashCode() * 31);
    }

    public final String toString() {
        return "VivoCnCamera(outcome=" + this.outcome + ", freshInfo=" + this.freshInfo + ")";
    }
}
