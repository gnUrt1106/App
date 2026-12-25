package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.UnsignedKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoFlashOrchestrator$ZaloAudioLaunchOutcome$Completed extends UnsignedKt {
    public String dryRunOutput;
    public String mode;
    public String purgeOutput;
    public VivoZaloAudioFixResult result;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoFlashOrchestrator$ZaloAudioLaunchOutcome$Completed)) {
            return false;
        }
        VivoFlashOrchestrator$ZaloAudioLaunchOutcome$Completed vivoFlashOrchestrator$ZaloAudioLaunchOutcome$Completed = (VivoFlashOrchestrator$ZaloAudioLaunchOutcome$Completed) obj;
        return this.mode.equals(vivoFlashOrchestrator$ZaloAudioLaunchOutcome$Completed.mode) && this.result.equals(vivoFlashOrchestrator$ZaloAudioLaunchOutcome$Completed.result) && this.dryRunOutput.equals(vivoFlashOrchestrator$ZaloAudioLaunchOutcome$Completed.dryRunOutput) && this.purgeOutput.equals(vivoFlashOrchestrator$ZaloAudioLaunchOutcome$Completed.purgeOutput);
    }

    public final int hashCode() {
        return this.purgeOutput.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m((this.result.hashCode() + (this.mode.hashCode() * 31)) * 31, 31, this.dryRunOutput);
    }

    public final String toString() {
        return "Completed(mode=" + this.mode + ", result=" + this.result + ", dryRunOutput=" + this.dryRunOutput + ", purgeOutput=" + this.purgeOutput + ")";
    }
}
