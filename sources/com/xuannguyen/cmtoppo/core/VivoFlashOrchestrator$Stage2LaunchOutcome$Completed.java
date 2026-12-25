package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoFlashOrchestrator$Stage2LaunchOutcome$Completed extends TuplesKt {
    public final boolean alreadyHealthy;
    public final CalibratSource calibratSource;
    public final String dryRunOutput;
    public final String purgeOutput;
    public final VivoNvBackupReceipt receipt;
    public final String runOutput;
    public final String sm31Sha256;

    public VivoFlashOrchestrator$Stage2LaunchOutcome$Completed(VivoNvBackupReceipt vivoNvBackupReceipt, CalibratSource calibratSource, String str, boolean z, String str2, String str3, String str4) {
        vivoNvBackupReceipt.getClass();
        calibratSource.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.receipt = vivoNvBackupReceipt;
        this.calibratSource = calibratSource;
        this.sm31Sha256 = str;
        this.alreadyHealthy = z;
        this.dryRunOutput = str2;
        this.runOutput = str3;
        this.purgeOutput = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoFlashOrchestrator$Stage2LaunchOutcome$Completed)) {
            return false;
        }
        VivoFlashOrchestrator$Stage2LaunchOutcome$Completed vivoFlashOrchestrator$Stage2LaunchOutcome$Completed = (VivoFlashOrchestrator$Stage2LaunchOutcome$Completed) obj;
        return Intrinsics.areEqual(this.receipt, vivoFlashOrchestrator$Stage2LaunchOutcome$Completed.receipt) && Intrinsics.areEqual(this.calibratSource, vivoFlashOrchestrator$Stage2LaunchOutcome$Completed.calibratSource) && Intrinsics.areEqual(this.sm31Sha256, vivoFlashOrchestrator$Stage2LaunchOutcome$Completed.sm31Sha256) && this.alreadyHealthy == vivoFlashOrchestrator$Stage2LaunchOutcome$Completed.alreadyHealthy && Intrinsics.areEqual(this.dryRunOutput, vivoFlashOrchestrator$Stage2LaunchOutcome$Completed.dryRunOutput) && Intrinsics.areEqual(this.runOutput, vivoFlashOrchestrator$Stage2LaunchOutcome$Completed.runOutput) && this.purgeOutput.equals(vivoFlashOrchestrator$Stage2LaunchOutcome$Completed.purgeOutput);
    }

    public final int hashCode() {
        return this.purgeOutput.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.calibratSource.hashCode() + (this.receipt.hashCode() * 31)) * 31, 31, this.sm31Sha256), 31, this.alreadyHealthy), 31, this.dryRunOutput), 31, this.runOutput);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Completed(receipt=");
        sb.append(this.receipt);
        sb.append(", calibratSource=");
        sb.append(this.calibratSource);
        sb.append(", sm31Sha256=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.sm31Sha256, ", alreadyHealthy=", this.alreadyHealthy, ", dryRunOutput=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.dryRunOutput, ", runOutput=", this.runOutput, ", purgeOutput=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.purgeOutput, ")");
    }
}
