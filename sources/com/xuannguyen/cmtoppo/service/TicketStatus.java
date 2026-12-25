package com.xuannguyen.cmtoppo.service;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.UnsignedKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class TicketStatus {
    public static final List STATES = UnsignedKt.listOf((Object[]) new String[]{"received", "investigating", "cause_found", "fixing", "need_user", "awaiting_boot", "resolved"});
    public final AutoGuidedInfo autoGuided;
    public final Long etaAt;
    public final RemoteLabInvite remoteLabInvite;
    public final String state;
    public final List updates;

    public /* synthetic */ TicketStatus(String str, Long l, List list, RemoteLabInvite remoteLabInvite, int i) {
        this(str, l, list, (AutoGuidedInfo) null, (i & 16) != 0 ? null : remoteLabInvite);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TicketStatus)) {
            return false;
        }
        TicketStatus ticketStatus = (TicketStatus) obj;
        return Intrinsics.areEqual(this.state, ticketStatus.state) && Intrinsics.areEqual(this.etaAt, ticketStatus.etaAt) && Intrinsics.areEqual(this.updates, ticketStatus.updates) && Intrinsics.areEqual(this.autoGuided, ticketStatus.autoGuided) && Intrinsics.areEqual(this.remoteLabInvite, ticketStatus.remoteLabInvite);
    }

    public final boolean getOpen() {
        return !Intrinsics.areEqual(this.state, "resolved");
    }

    public final int hashCode() {
        int iHashCode = this.state.hashCode() * 31;
        Long l = this.etaAt;
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(this.updates, (iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31);
        AutoGuidedInfo autoGuidedInfo = this.autoGuided;
        int iHashCode2 = (iM + (autoGuidedInfo == null ? 0 : autoGuidedInfo.hashCode())) * 31;
        RemoteLabInvite remoteLabInvite = this.remoteLabInvite;
        return iHashCode2 + (remoteLabInvite != null ? remoteLabInvite.hashCode() : 0);
    }

    public final String toString() {
        return "TicketStatus(state=" + this.state + ", etaAt=" + this.etaAt + ", updates=" + this.updates + ", autoGuided=" + this.autoGuided + ", remoteLabInvite=" + this.remoteLabInvite + ")";
    }

    public TicketStatus(String str, Long l, List list, AutoGuidedInfo autoGuidedInfo, RemoteLabInvite remoteLabInvite) {
        this.state = str;
        this.etaAt = l;
        this.updates = list;
        this.autoGuided = autoGuidedInfo;
        this.remoteLabInvite = remoteLabInvite;
    }
}
