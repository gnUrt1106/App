package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class KeepPostbootSummary {
    public final String artOutcome;
    public final String recoveryPhase;
    public final List users;

    public KeepPostbootSummary(String str, String str2, List list) {
        this.recoveryPhase = str;
        this.artOutcome = str2;
        this.users = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeepPostbootSummary)) {
            return false;
        }
        KeepPostbootSummary keepPostbootSummary = (KeepPostbootSummary) obj;
        return Intrinsics.areEqual(this.recoveryPhase, keepPostbootSummary.recoveryPhase) && Intrinsics.areEqual(this.artOutcome, keepPostbootSummary.artOutcome) && Intrinsics.areEqual(this.users, keepPostbootSummary.users);
    }

    public final int hashCode() {
        return this.users.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.recoveryPhase.hashCode() * 31, 31, this.artOutcome);
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("KeepPostbootSummary(recoveryPhase=", this.recoveryPhase, ", artOutcome=", this.artOutcome, ", users=");
        sbM3m.append(this.users);
        sbM3m.append(")");
        return sbM3m.toString();
    }

    public /* synthetic */ KeepPostbootSummary() {
        this("", "", EmptyList.INSTANCE);
    }
}
