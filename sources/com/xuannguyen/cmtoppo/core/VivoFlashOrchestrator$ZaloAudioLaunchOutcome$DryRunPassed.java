package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.UnsignedKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoFlashOrchestrator$ZaloAudioLaunchOutcome$DryRunPassed extends UnsignedKt {
    public String dryRunOutput;
    public String mode;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoFlashOrchestrator$ZaloAudioLaunchOutcome$DryRunPassed)) {
            return false;
        }
        VivoFlashOrchestrator$ZaloAudioLaunchOutcome$DryRunPassed vivoFlashOrchestrator$ZaloAudioLaunchOutcome$DryRunPassed = (VivoFlashOrchestrator$ZaloAudioLaunchOutcome$DryRunPassed) obj;
        return this.mode.equals(vivoFlashOrchestrator$ZaloAudioLaunchOutcome$DryRunPassed.mode) && this.dryRunOutput.equals(vivoFlashOrchestrator$ZaloAudioLaunchOutcome$DryRunPassed.dryRunOutput);
    }

    public final int hashCode() {
        return this.dryRunOutput.hashCode() + (this.mode.hashCode() * 31);
    }

    public final String toString() {
        return ObjectListKt$$ExternalSyntheticOutline0.m("DryRunPassed(mode=", this.mode, ", dryRunOutput=", this.dryRunOutput, ")");
    }
}
