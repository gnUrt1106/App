package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.tracing.Trace;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class OplusExSystemServiceRestore$PostbootGate$Proceed extends Trace {
    public String trigger;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OplusExSystemServiceRestore$PostbootGate$Proceed) && this.trigger.equals(((OplusExSystemServiceRestore$PostbootGate$Proceed) obj).trigger);
    }

    public final int hashCode() {
        return this.trigger.hashCode();
    }

    public final String toString() {
        return ObjectListKt$$ExternalSyntheticOutline0.m("Proceed(trigger=", this.trigger, ")");
    }
}
