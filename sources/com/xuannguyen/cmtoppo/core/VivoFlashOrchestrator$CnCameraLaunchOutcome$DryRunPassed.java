package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoFlashOrchestrator$CnCameraLaunchOutcome$DryRunPassed extends ResultKt {
    public String dryRunOutput;
    public String mode;
    public VivoNvBackupReceipt receipt;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoFlashOrchestrator$CnCameraLaunchOutcome$DryRunPassed)) {
            return false;
        }
        VivoFlashOrchestrator$CnCameraLaunchOutcome$DryRunPassed vivoFlashOrchestrator$CnCameraLaunchOutcome$DryRunPassed = (VivoFlashOrchestrator$CnCameraLaunchOutcome$DryRunPassed) obj;
        return Intrinsics.areEqual(this.receipt, vivoFlashOrchestrator$CnCameraLaunchOutcome$DryRunPassed.receipt) && Intrinsics.areEqual(this.mode, vivoFlashOrchestrator$CnCameraLaunchOutcome$DryRunPassed.mode) && this.dryRunOutput.equals(vivoFlashOrchestrator$CnCameraLaunchOutcome$DryRunPassed.dryRunOutput);
    }

    public final int hashCode() {
        return this.dryRunOutput.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.receipt.hashCode() * 31, 31, this.mode);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DryRunPassed(receipt=");
        sb.append(this.receipt);
        sb.append(", mode=");
        sb.append(this.mode);
        sb.append(", dryRunOutput=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.dryRunOutput, ")");
    }
}
