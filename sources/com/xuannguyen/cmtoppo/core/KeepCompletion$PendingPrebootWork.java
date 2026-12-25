package com.xuannguyen.cmtoppo.core;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class KeepCompletion$PendingPrebootWork {
    public final boolean display;
    public final boolean ota;

    public KeepCompletion$PendingPrebootWork(boolean z, boolean z2) {
        this.display = z;
        this.ota = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeepCompletion$PendingPrebootWork)) {
            return false;
        }
        KeepCompletion$PendingPrebootWork keepCompletion$PendingPrebootWork = (KeepCompletion$PendingPrebootWork) obj;
        return this.display == keepCompletion$PendingPrebootWork.display && this.ota == keepCompletion$PendingPrebootWork.ota;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.ota) + (Boolean.hashCode(this.display) * 31);
    }

    public final String toString() {
        return "PendingPrebootWork(display=" + this.display + ", ota=" + this.ota + ")";
    }
}
