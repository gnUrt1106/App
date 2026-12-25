package com.xuannguyen.cmtoppo.core;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class KeepUserStatus {
    public LinkedHashMap checks;
    public int id;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeepUserStatus)) {
            return false;
        }
        KeepUserStatus keepUserStatus = (KeepUserStatus) obj;
        return this.id == keepUserStatus.id && Intrinsics.areEqual(this.checks, keepUserStatus.checks);
    }

    public final int hashCode() {
        return this.checks.hashCode() + (Integer.hashCode(this.id) * 31);
    }

    public final String toString() {
        return "KeepUserStatus(id=" + this.id + ", checks=" + this.checks + ")";
    }
}
