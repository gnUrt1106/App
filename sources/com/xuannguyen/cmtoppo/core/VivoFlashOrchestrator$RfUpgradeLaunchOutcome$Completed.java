package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed extends ResultKt {
    public final boolean bandsRestored;
    public final String bomVariant;
    public final String dryRunOutput;
    public final int gpsAidingPurgedCount;
    public final boolean lteTasLocked;
    public final String mode;
    public final boolean n41FallbackApplied;
    public final boolean nrTasDynamic;
    public final String pcbSet;
    public final String purgeOutput;
    public final VivoNvBackupReceipt receipt;
    public final String runOutput;
    public final boolean tasUnlocked;
    public final String verdict;

    public VivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed(VivoNvBackupReceipt vivoNvBackupReceipt, String str, boolean z, String str2, String str3, String str4, String str5, String str6, boolean z2, String str7, boolean z3, boolean z4, int i, boolean z5) {
        vivoNvBackupReceipt.getClass();
        str2.getClass();
        str3.getClass();
        this.receipt = vivoNvBackupReceipt;
        this.pcbSet = str;
        this.lteTasLocked = z;
        this.dryRunOutput = str2;
        this.runOutput = str3;
        this.purgeOutput = str4;
        this.verdict = str5;
        this.bomVariant = str6;
        this.nrTasDynamic = z2;
        this.mode = str7;
        this.bandsRestored = z3;
        this.tasUnlocked = z4;
        this.gpsAidingPurgedCount = i;
        this.n41FallbackApplied = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed)) {
            return false;
        }
        VivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed = (VivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed) obj;
        return Intrinsics.areEqual(this.receipt, vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed.receipt) && this.pcbSet.equals(vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed.pcbSet) && this.lteTasLocked == vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed.lteTasLocked && Intrinsics.areEqual(this.dryRunOutput, vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed.dryRunOutput) && Intrinsics.areEqual(this.runOutput, vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed.runOutput) && this.purgeOutput.equals(vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed.purgeOutput) && this.verdict.equals(vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed.verdict) && this.bomVariant.equals(vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed.bomVariant) && this.nrTasDynamic == vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed.nrTasDynamic && this.mode.equals(vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed.mode) && this.bandsRestored == vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed.bandsRestored && this.tasUnlocked == vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed.tasUnlocked && this.gpsAidingPurgedCount == vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed.gpsAidingPurgedCount && this.n41FallbackApplied == vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed.n41FallbackApplied;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.n41FallbackApplied) + ObjectListKt$$ExternalSyntheticOutline0.m(this.gpsAidingPurgedCount, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.receipt.hashCode() * 31, 31, this.pcbSet), 31, this.lteTasLocked), 31, false), 31, this.dryRunOutput), 31, this.runOutput), 31, this.purgeOutput), 31, this.verdict), 31, this.bomVariant), 31, this.nrTasDynamic), 31, true), 31, this.mode), 31, this.bandsRestored), 31, this.tasUnlocked), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Completed(receipt=");
        sb.append(this.receipt);
        sb.append(", pcbSet=");
        sb.append(this.pcbSet);
        sb.append(", lteTasLocked=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.lteTasLocked, ", fiveArgFallback=false, dryRunOutput=", this.dryRunOutput, ", runOutput=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.runOutput, ", purgeOutput=", this.purgeOutput, ", verdict=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.verdict, ", bomVariant=", this.bomVariant, ", nrTasDynamic=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.nrTasDynamic, ", aa01MirrorEqual=true, mode=", this.mode, ", bandsRestored=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.bandsRestored, ", tasUnlocked=", this.tasUnlocked, ", gpsAidingPurgedCount=");
        sb.append(this.gpsAidingPurgedCount);
        sb.append(", n41FallbackApplied=");
        sb.append(this.n41FallbackApplied);
        sb.append(")");
        return sb.toString();
    }
}
