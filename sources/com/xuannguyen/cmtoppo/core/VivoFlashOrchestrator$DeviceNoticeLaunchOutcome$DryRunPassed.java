package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.TuplesKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoFlashOrchestrator$DeviceNoticeLaunchOutcome$DryRunPassed extends TuplesKt {
    public String dryRunOutput;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VivoFlashOrchestrator$DeviceNoticeLaunchOutcome$DryRunPassed) && this.dryRunOutput.equals(((VivoFlashOrchestrator$DeviceNoticeLaunchOutcome$DryRunPassed) obj).dryRunOutput);
    }

    public final int hashCode() {
        return this.dryRunOutput.hashCode();
    }

    public final String toString() {
        return ObjectListKt$$ExternalSyntheticOutline0.m("DryRunPassed(dryRunOutput=", this.dryRunOutput, ")");
    }
}
