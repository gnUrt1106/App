package com.xuannguyen.cmtoppo.core;

import com.xuannguyen.cmtoppo.DeviceInfo;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class FlashLaunchOutcome$InPlaceCompleted$VivoZaloAudio implements FlashLaunchOutcome {
    public DeviceInfo freshInfo;
    public VivoFlashOrchestrator$ZaloAudioLaunchOutcome$Completed outcome;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlashLaunchOutcome$InPlaceCompleted$VivoZaloAudio)) {
            return false;
        }
        FlashLaunchOutcome$InPlaceCompleted$VivoZaloAudio flashLaunchOutcome$InPlaceCompleted$VivoZaloAudio = (FlashLaunchOutcome$InPlaceCompleted$VivoZaloAudio) obj;
        return this.outcome.equals(flashLaunchOutcome$InPlaceCompleted$VivoZaloAudio.outcome) && this.freshInfo.equals(flashLaunchOutcome$InPlaceCompleted$VivoZaloAudio.freshInfo);
    }

    public final int hashCode() {
        return this.freshInfo.hashCode() + (this.outcome.hashCode() * 31);
    }

    public final String toString() {
        return "VivoZaloAudio(outcome=" + this.outcome + ", freshInfo=" + this.freshInfo + ")";
    }
}
