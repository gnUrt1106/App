package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ReconcileOutcome {
    public boolean invalidatePackageReady;
    public ReversibleFlowUi ui;
    public boolean yieldFromRf;
    public boolean yieldFromZalo;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReconcileOutcome)) {
            return false;
        }
        ReconcileOutcome reconcileOutcome = (ReconcileOutcome) obj;
        return this.ui.equals(reconcileOutcome.ui) && this.yieldFromRf == reconcileOutcome.yieldFromRf && this.yieldFromZalo == reconcileOutcome.yieldFromZalo && this.invalidatePackageReady == reconcileOutcome.invalidatePackageReady;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.invalidatePackageReady) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.ui.hashCode() * 31, 31, this.yieldFromRf), 31, this.yieldFromZalo);
    }

    public final String toString() {
        return "ReconcileOutcome(ui=" + this.ui + ", yieldFromRf=" + this.yieldFromRf + ", yieldFromZalo=" + this.yieldFromZalo + ", invalidatePackageReady=" + this.invalidatePackageReady + ")";
    }
}
