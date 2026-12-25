package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RfCommitSummary {
    public int appliedRev;
    public boolean clearPendingRecipe;
    public String committedMode;
    public boolean isRevert;
    public boolean noRebootRequired;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RfCommitSummary)) {
            return false;
        }
        RfCommitSummary rfCommitSummary = (RfCommitSummary) obj;
        return this.isRevert == rfCommitSummary.isRevert && this.committedMode.equals(rfCommitSummary.committedMode) && this.appliedRev == rfCommitSummary.appliedRev && this.clearPendingRecipe == rfCommitSummary.clearPendingRecipe && this.noRebootRequired == rfCommitSummary.noRebootRequired;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.noRebootRequired) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.appliedRev, ObjectListKt$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isRevert) * 31, 31, this.committedMode), 31), 31, this.clearPendingRecipe);
    }

    public final String toString() {
        boolean z = this.isRevert;
        String str = this.committedMode;
        int i = this.appliedRev;
        boolean z2 = this.clearPendingRecipe;
        boolean z3 = this.noRebootRequired;
        StringBuilder sb = new StringBuilder("RfCommitSummary(isRevert=");
        sb.append(z);
        sb.append(", committedMode=");
        sb.append(str);
        sb.append(", appliedRev=");
        sb.append(i);
        sb.append(", clearPendingRecipe=");
        sb.append(z2);
        sb.append(", noRebootRequired=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sb, z3, ")");
    }
}
