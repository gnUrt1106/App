package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoFlashOrchestrator$Stage2LaunchOutcome$DryRunPassed extends TuplesKt {
    public final CalibratSource calibratSource;
    public final String dryRunOutput;
    public final VivoNvBackupReceipt receipt;

    public VivoFlashOrchestrator$Stage2LaunchOutcome$DryRunPassed(VivoNvBackupReceipt vivoNvBackupReceipt, CalibratSource calibratSource, String str) {
        vivoNvBackupReceipt.getClass();
        calibratSource.getClass();
        this.receipt = vivoNvBackupReceipt;
        this.calibratSource = calibratSource;
        this.dryRunOutput = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoFlashOrchestrator$Stage2LaunchOutcome$DryRunPassed)) {
            return false;
        }
        VivoFlashOrchestrator$Stage2LaunchOutcome$DryRunPassed vivoFlashOrchestrator$Stage2LaunchOutcome$DryRunPassed = (VivoFlashOrchestrator$Stage2LaunchOutcome$DryRunPassed) obj;
        return Intrinsics.areEqual(this.receipt, vivoFlashOrchestrator$Stage2LaunchOutcome$DryRunPassed.receipt) && Intrinsics.areEqual(this.calibratSource, vivoFlashOrchestrator$Stage2LaunchOutcome$DryRunPassed.calibratSource) && this.dryRunOutput.equals(vivoFlashOrchestrator$Stage2LaunchOutcome$DryRunPassed.dryRunOutput);
    }

    public final int hashCode() {
        return this.dryRunOutput.hashCode() + ((this.calibratSource.hashCode() + (this.receipt.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DryRunPassed(receipt=");
        sb.append(this.receipt);
        sb.append(", calibratSource=");
        sb.append(this.calibratSource);
        sb.append(", dryRunOutput=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.dryRunOutput, ")");
    }
}
