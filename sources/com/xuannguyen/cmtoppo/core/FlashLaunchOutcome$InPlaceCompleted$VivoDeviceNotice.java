package com.xuannguyen.cmtoppo.core;

import com.xuannguyen.cmtoppo.DeviceInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class FlashLaunchOutcome$InPlaceCompleted$VivoDeviceNotice implements FlashLaunchOutcome {
    public DeviceInfo freshInfo;
    public VivoFlashOrchestrator$DeviceNoticeLaunchOutcome$Completed outcome;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlashLaunchOutcome$InPlaceCompleted$VivoDeviceNotice)) {
            return false;
        }
        FlashLaunchOutcome$InPlaceCompleted$VivoDeviceNotice flashLaunchOutcome$InPlaceCompleted$VivoDeviceNotice = (FlashLaunchOutcome$InPlaceCompleted$VivoDeviceNotice) obj;
        return Intrinsics.areEqual(this.outcome, flashLaunchOutcome$InPlaceCompleted$VivoDeviceNotice.outcome) && Intrinsics.areEqual(this.freshInfo, flashLaunchOutcome$InPlaceCompleted$VivoDeviceNotice.freshInfo);
    }

    public final int hashCode() {
        return this.freshInfo.hashCode() + (this.outcome.hashCode() * 31);
    }

    public final String toString() {
        return "VivoDeviceNotice(outcome=" + this.outcome + ", freshInfo=" + this.freshInfo + ")";
    }
}
