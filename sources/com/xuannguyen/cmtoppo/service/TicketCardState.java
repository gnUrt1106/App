package com.xuannguyen.cmtoppo.service;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class TicketCardState {
    public boolean canReply;
    public String code;
    public String replyError;
    public boolean replying;
    public TicketStatus status;
    public boolean support;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TicketCardState)) {
            return false;
        }
        TicketCardState ticketCardState = (TicketCardState) obj;
        return this.code.equals(ticketCardState.code) && this.support == ticketCardState.support && Intrinsics.areEqual(this.status, ticketCardState.status) && this.replying == ticketCardState.replying && this.replyError.equals(ticketCardState.replyError) && this.canReply == ticketCardState.canReply;
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(this.code.hashCode() * 31, 31, this.support);
        TicketStatus ticketStatus = this.status;
        return Boolean.hashCode(this.canReply) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iM + (ticketStatus == null ? 0 : ticketStatus.hashCode())) * 31, 31, this.replying), 31, this.replyError);
    }

    public final String toString() {
        return "TicketCardState(code=" + this.code + ", support=" + this.support + ", status=" + this.status + ", replying=" + this.replying + ", replyError=" + this.replyError + ", canReply=" + this.canReply + ")";
    }
}
