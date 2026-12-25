package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoFlashOrchestrator$DeviceNoticeLaunchOutcome$Completed extends TuplesKt {
    public String dryRunOutput;
    public String purgeOutput;
    public VivoDeviceNoticeFixResult result;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoFlashOrchestrator$DeviceNoticeLaunchOutcome$Completed)) {
            return false;
        }
        VivoFlashOrchestrator$DeviceNoticeLaunchOutcome$Completed vivoFlashOrchestrator$DeviceNoticeLaunchOutcome$Completed = (VivoFlashOrchestrator$DeviceNoticeLaunchOutcome$Completed) obj;
        return this.result.equals(vivoFlashOrchestrator$DeviceNoticeLaunchOutcome$Completed.result) && Intrinsics.areEqual(this.dryRunOutput, vivoFlashOrchestrator$DeviceNoticeLaunchOutcome$Completed.dryRunOutput) && this.purgeOutput.equals(vivoFlashOrchestrator$DeviceNoticeLaunchOutcome$Completed.purgeOutput);
    }

    public final int hashCode() {
        return this.purgeOutput.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.result.hashCode() * 31, 31, this.dryRunOutput);
    }

    public final String toString() {
        VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult = this.result;
        String str = this.dryRunOutput;
        String str2 = this.purgeOutput;
        StringBuilder sb = new StringBuilder("Completed(result=");
        sb.append(vivoDeviceNoticeFixResult);
        sb.append(", dryRunOutput=");
        sb.append(str);
        sb.append(", purgeOutput=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sb, str2, ")");
    }
}
