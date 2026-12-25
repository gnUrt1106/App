package com.xuannguyen.cmtoppo.service;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class DebugAutoGuided {
    public String code;
    public String reason;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DebugAutoGuided)) {
            return false;
        }
        DebugAutoGuided debugAutoGuided = (DebugAutoGuided) obj;
        return this.code.equals(debugAutoGuided.code) && this.reason.equals(debugAutoGuided.reason);
    }

    public final int hashCode() {
        return this.reason.hashCode() + (this.code.hashCode() * 31);
    }

    public final String toString() {
        return ObjectListKt$$ExternalSyntheticOutline0.m("DebugAutoGuided(code=", this.code, ", reason=", this.reason, ")");
    }
}
