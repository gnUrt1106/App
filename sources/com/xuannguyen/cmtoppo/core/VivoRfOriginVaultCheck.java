package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoRfOriginVaultCheck {
    public final boolean found;
    public final boolean hasOriginNvramBackup;
    public final VivoNvBackupReceipt receipt;
    public final String stockNt00Origin;

    public VivoRfOriginVaultCheck(boolean z, boolean z2, VivoNvBackupReceipt vivoNvBackupReceipt, String str) {
        this.found = z;
        this.hasOriginNvramBackup = z2;
        this.receipt = vivoNvBackupReceipt;
        this.stockNt00Origin = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoRfOriginVaultCheck)) {
            return false;
        }
        VivoRfOriginVaultCheck vivoRfOriginVaultCheck = (VivoRfOriginVaultCheck) obj;
        return this.found == vivoRfOriginVaultCheck.found && this.hasOriginNvramBackup == vivoRfOriginVaultCheck.hasOriginNvramBackup && Intrinsics.areEqual(this.receipt, vivoRfOriginVaultCheck.receipt) && Intrinsics.areEqual(this.stockNt00Origin, vivoRfOriginVaultCheck.stockNt00Origin);
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.found) * 31, 31, this.hasOriginNvramBackup);
        VivoNvBackupReceipt vivoNvBackupReceipt = this.receipt;
        int iHashCode = (iM + (vivoNvBackupReceipt == null ? 0 : vivoNvBackupReceipt.hashCode())) * 31;
        String str = this.stockNt00Origin;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "VivoRfOriginVaultCheck(found=" + this.found + ", hasOriginNvramBackup=" + this.hasOriginNvramBackup + ", receipt=" + this.receipt + ", stockNt00Origin=" + this.stockNt00Origin + ")";
    }
}
