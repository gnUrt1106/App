package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.tracing.Trace;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class OplusExSystemServiceRestore$PostbootGate$Skip extends Trace {
    public String reason;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OplusExSystemServiceRestore$PostbootGate$Skip) && this.reason.equals(((OplusExSystemServiceRestore$PostbootGate$Skip) obj).reason);
    }

    public final int hashCode() {
        return this.reason.hashCode();
    }

    public final String toString() {
        return ObjectListKt$$ExternalSyntheticOutline0.m("Skip(reason=", this.reason, ")");
    }
}
