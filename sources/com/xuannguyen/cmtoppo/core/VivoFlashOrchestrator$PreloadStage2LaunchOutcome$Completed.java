package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.UnsignedKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoFlashOrchestrator$PreloadStage2LaunchOutcome$Completed extends UnsignedKt {
    public String dryRunOutput;
    public long localPropBytes;
    public String localPropSha256;
    public String purgeOutput;
    public VivoNvBackupReceipt receipt;
    public String runOutput;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoFlashOrchestrator$PreloadStage2LaunchOutcome$Completed)) {
            return false;
        }
        VivoFlashOrchestrator$PreloadStage2LaunchOutcome$Completed vivoFlashOrchestrator$PreloadStage2LaunchOutcome$Completed = (VivoFlashOrchestrator$PreloadStage2LaunchOutcome$Completed) obj;
        return Intrinsics.areEqual(this.receipt, vivoFlashOrchestrator$PreloadStage2LaunchOutcome$Completed.receipt) && Intrinsics.areEqual(this.localPropSha256, vivoFlashOrchestrator$PreloadStage2LaunchOutcome$Completed.localPropSha256) && this.localPropBytes == vivoFlashOrchestrator$PreloadStage2LaunchOutcome$Completed.localPropBytes && Intrinsics.areEqual(this.dryRunOutput, vivoFlashOrchestrator$PreloadStage2LaunchOutcome$Completed.dryRunOutput) && Intrinsics.areEqual(this.runOutput, vivoFlashOrchestrator$PreloadStage2LaunchOutcome$Completed.runOutput) && this.purgeOutput.equals(vivoFlashOrchestrator$PreloadStage2LaunchOutcome$Completed.purgeOutput);
    }

    public final int hashCode() {
        return this.purgeOutput.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.localPropBytes, ObjectListKt$$ExternalSyntheticOutline0.m(this.receipt.hashCode() * 31, 31, this.localPropSha256), 31), 31, this.dryRunOutput), 31, this.runOutput);
    }

    public final String toString() {
        VivoNvBackupReceipt vivoNvBackupReceipt = this.receipt;
        String str = this.localPropSha256;
        long j = this.localPropBytes;
        String str2 = this.dryRunOutput;
        String str3 = this.runOutput;
        String str4 = this.purgeOutput;
        StringBuilder sb = new StringBuilder("Completed(receipt=");
        sb.append(vivoNvBackupReceipt);
        sb.append(", localPropSha256=");
        sb.append(str);
        sb.append(", localPropBytes=");
        sb.append(j);
        sb.append(", dryRunOutput=");
        sb.append(str2);
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, ", runOutput=", str3, ", purgeOutput=", str4);
        sb.append(")");
        return sb.toString();
    }
}
