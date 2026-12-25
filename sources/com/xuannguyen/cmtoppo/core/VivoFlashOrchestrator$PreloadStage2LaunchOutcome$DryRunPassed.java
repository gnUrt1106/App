package com.xuannguyen.cmtoppo.core;

import kotlin.UnsignedKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoFlashOrchestrator$PreloadStage2LaunchOutcome$DryRunPassed extends UnsignedKt {
    public String dryRunOutput;
    public VivoNvBackupReceipt receipt;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoFlashOrchestrator$PreloadStage2LaunchOutcome$DryRunPassed)) {
            return false;
        }
        VivoFlashOrchestrator$PreloadStage2LaunchOutcome$DryRunPassed vivoFlashOrchestrator$PreloadStage2LaunchOutcome$DryRunPassed = (VivoFlashOrchestrator$PreloadStage2LaunchOutcome$DryRunPassed) obj;
        return Intrinsics.areEqual(this.receipt, vivoFlashOrchestrator$PreloadStage2LaunchOutcome$DryRunPassed.receipt) && this.dryRunOutput.equals(vivoFlashOrchestrator$PreloadStage2LaunchOutcome$DryRunPassed.dryRunOutput);
    }

    public final int hashCode() {
        return this.dryRunOutput.hashCode() + (this.receipt.hashCode() * 31);
    }

    public final String toString() {
        return "DryRunPassed(receipt=" + this.receipt + ", dryRunOutput=" + this.dryRunOutput + ")";
    }
}
