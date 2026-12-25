package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoFlashOrchestrator$CnCameraLaunchOutcome$Completed extends ResultKt {
    public String dryRunOutput;
    public int jniCount;
    public long localPropBytes;
    public String localPropSha256;
    public String mode;
    public String purgeOutput;
    public VivoNvBackupReceipt receipt;
    public String runOutput;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoFlashOrchestrator$CnCameraLaunchOutcome$Completed)) {
            return false;
        }
        VivoFlashOrchestrator$CnCameraLaunchOutcome$Completed vivoFlashOrchestrator$CnCameraLaunchOutcome$Completed = (VivoFlashOrchestrator$CnCameraLaunchOutcome$Completed) obj;
        return Intrinsics.areEqual(this.receipt, vivoFlashOrchestrator$CnCameraLaunchOutcome$Completed.receipt) && Intrinsics.areEqual(this.mode, vivoFlashOrchestrator$CnCameraLaunchOutcome$Completed.mode) && Intrinsics.areEqual(this.localPropSha256, vivoFlashOrchestrator$CnCameraLaunchOutcome$Completed.localPropSha256) && this.localPropBytes == vivoFlashOrchestrator$CnCameraLaunchOutcome$Completed.localPropBytes && this.jniCount == vivoFlashOrchestrator$CnCameraLaunchOutcome$Completed.jniCount && Intrinsics.areEqual(this.dryRunOutput, vivoFlashOrchestrator$CnCameraLaunchOutcome$Completed.dryRunOutput) && Intrinsics.areEqual(this.runOutput, vivoFlashOrchestrator$CnCameraLaunchOutcome$Completed.runOutput) && this.purgeOutput.equals(vivoFlashOrchestrator$CnCameraLaunchOutcome$Completed.purgeOutput);
    }

    public final int hashCode() {
        return this.purgeOutput.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.jniCount, ObjectListKt$$ExternalSyntheticOutline0.m(this.localPropBytes, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.receipt.hashCode() * 31, 31, this.mode), 31, this.localPropSha256), 31), 31), 31, this.dryRunOutput), 31, this.runOutput);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Completed(receipt=");
        sb.append(this.receipt);
        sb.append(", mode=");
        sb.append(this.mode);
        sb.append(", localPropSha256=");
        sb.append(this.localPropSha256);
        sb.append(", localPropBytes=");
        sb.append(this.localPropBytes);
        sb.append(", jniCount=");
        sb.append(this.jniCount);
        sb.append(", dryRunOutput=");
        sb.append(this.dryRunOutput);
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, ", runOutput=", this.runOutput, ", purgeOutput=", this.purgeOutput);
        sb.append(")");
        return sb.toString();
    }
}
