package com.xuannguyen.cmtoppo.service;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class TicketUpdate {
    public final long at;
    public final String role;
    public final String state;
    public final String text;

    public TicketUpdate(long j, String str, String str2, String str3) {
        str2.getClass();
        this.at = j;
        this.state = str;
        this.text = str2;
        this.role = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TicketUpdate)) {
            return false;
        }
        TicketUpdate ticketUpdate = (TicketUpdate) obj;
        return this.at == ticketUpdate.at && this.state.equals(ticketUpdate.state) && Intrinsics.areEqual(this.text, ticketUpdate.text) && this.role.equals(ticketUpdate.role);
    }

    public final int hashCode() {
        return this.role.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(Long.hashCode(this.at) * 31, 31, this.state), 31, this.text);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TicketUpdate(at=");
        sb.append(this.at);
        sb.append(", state=");
        sb.append(this.state);
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, ", text=", this.text, ", role=", this.role);
        sb.append(")");
        return sb.toString();
    }
}
