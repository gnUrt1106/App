package com.xuannguyen.cmtoppo.service;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class PendingAppUpdate {
    public long downloaded;
    public AppUpdate release;
    public UpdateStage stage;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PendingAppUpdate)) {
            return false;
        }
        PendingAppUpdate pendingAppUpdate = (PendingAppUpdate) obj;
        return Intrinsics.areEqual(this.release, pendingAppUpdate.release) && this.stage == pendingAppUpdate.stage && this.downloaded == pendingAppUpdate.downloaded;
    }

    public final int hashCode() {
        return Long.hashCode(this.downloaded) + ((this.stage.hashCode() + (this.release.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PendingAppUpdate(release=" + this.release + ", stage=" + this.stage + ", downloaded=" + this.downloaded + ")";
    }
}
