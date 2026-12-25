package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.CompletionBoot;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class SessionProjection {
    public long bootWaitSeconds;
    public boolean canReboot;
    public boolean canReplace;
    public boolean canRun;
    public boolean canUpdateApp;
    public CompletionBoot completionBoot;
    public SessionDiskSnapshot disk;
    public boolean interruptedRoot;
    public boolean isCommittedForRebootScreen;
    public boolean keepPostbootPending;
    public boolean packageReady;
    public boolean preservationReviewPending;
    public boolean rebootPending;
    public SessionReceipt receipt;
    public boolean rescueEditable;
    public boolean romAllowsUpdate;
    public String sourceSlot;
    public boolean supported;
    public String targetFingerprint;
    public String targetSlot;
    public boolean vivoPostFixRetryable;
    public boolean wipeAccepted;
    public boolean workerAccessRecovery;
    public boolean workerBlocked;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionProjection)) {
            return false;
        }
        SessionProjection sessionProjection = (SessionProjection) obj;
        return Intrinsics.areEqual(this.disk, sessionProjection.disk) && this.sourceSlot.equals(sessionProjection.sourceSlot) && this.targetSlot.equals(sessionProjection.targetSlot) && this.targetFingerprint.equals(sessionProjection.targetFingerprint) && this.completionBoot == sessionProjection.completionBoot && this.rebootPending == sessionProjection.rebootPending && this.keepPostbootPending == sessionProjection.keepPostbootPending && this.canReplace == sessionProjection.canReplace && this.supported == sessionProjection.supported && this.bootWaitSeconds == sessionProjection.bootWaitSeconds && this.preservationReviewPending == sessionProjection.preservationReviewPending && this.packageReady == sessionProjection.packageReady && this.wipeAccepted == sessionProjection.wipeAccepted && Intrinsics.areEqual(this.receipt, sessionProjection.receipt) && this.vivoPostFixRetryable == sessionProjection.vivoPostFixRetryable && this.canRun == sessionProjection.canRun && this.interruptedRoot == sessionProjection.interruptedRoot && this.romAllowsUpdate == sessionProjection.romAllowsUpdate && this.canUpdateApp == sessionProjection.canUpdateApp && this.rescueEditable == sessionProjection.rescueEditable && this.workerAccessRecovery == sessionProjection.workerAccessRecovery && this.workerBlocked == sessionProjection.workerBlocked && this.isCommittedForRebootScreen == sessionProjection.isCommittedForRebootScreen && this.canReboot == sessionProjection.canReboot;
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.bootWaitSeconds, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.completionBoot.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.disk.hashCode() * 31, 31, this.sourceSlot), 31, this.targetSlot), 31, this.targetFingerprint)) * 31, 31, this.rebootPending), 31, this.keepPostbootPending), 31, this.canReplace), 31, this.supported), 31), 31, this.preservationReviewPending), 31, this.packageReady), 31, this.wipeAccepted);
        SessionReceipt sessionReceipt = this.receipt;
        return Boolean.hashCode(this.canReboot) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iM + (sessionReceipt == null ? 0 : sessionReceipt.hashCode())) * 31, 31, this.vivoPostFixRetryable), 31, this.canRun), 31, this.interruptedRoot), 31, this.romAllowsUpdate), 31, this.canUpdateApp), 31, this.rescueEditable), 31, this.workerAccessRecovery), 31, this.workerBlocked), 31, this.isCommittedForRebootScreen);
    }

    public final String toString() {
        SessionDiskSnapshot sessionDiskSnapshot = this.disk;
        String str = this.sourceSlot;
        String str2 = this.targetSlot;
        String str3 = this.targetFingerprint;
        CompletionBoot completionBoot = this.completionBoot;
        boolean z = this.rebootPending;
        boolean z2 = this.keepPostbootPending;
        boolean z3 = this.canReplace;
        boolean z4 = this.supported;
        long j = this.bootWaitSeconds;
        boolean z5 = this.preservationReviewPending;
        boolean z6 = this.packageReady;
        boolean z7 = this.wipeAccepted;
        SessionReceipt sessionReceipt = this.receipt;
        boolean z8 = this.vivoPostFixRetryable;
        boolean z9 = this.canRun;
        boolean z10 = this.interruptedRoot;
        boolean z11 = this.romAllowsUpdate;
        boolean z12 = this.canUpdateApp;
        boolean z13 = this.rescueEditable;
        boolean z14 = this.workerAccessRecovery;
        boolean z15 = this.workerBlocked;
        boolean z16 = this.isCommittedForRebootScreen;
        boolean z17 = this.canReboot;
        StringBuilder sb = new StringBuilder("SessionProjection(disk=");
        sb.append(sessionDiskSnapshot);
        sb.append(", sourceSlot=");
        sb.append(str);
        sb.append(", targetSlot=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, str2, ", targetFingerprint=", str3, ", completionBoot=");
        sb.append(completionBoot);
        sb.append(", rebootPending=");
        sb.append(z);
        sb.append(", keepPostbootPending=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, z2, ", canReplace=", z3, ", supported=");
        sb.append(z4);
        sb.append(", bootWaitSeconds=");
        sb.append(j);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", preservationReviewPending=", z5, ", packageReady=", z6);
        sb.append(", wipeAccepted=");
        sb.append(z7);
        sb.append(", receipt=");
        sb.append(sessionReceipt);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", vivoPostFixRetryable=", z8, ", canRun=", z9);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", interruptedRoot=", z10, ", romAllowsUpdate=", z11);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", canUpdateApp=", z12, ", rescueEditable=", z13);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", workerAccessRecovery=", z14, ", workerBlocked=", z15);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", isCommittedForRebootScreen=", z16, ", canReboot=", z17);
        sb.append(")");
        return sb.toString();
    }
}
