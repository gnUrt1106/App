package com.xuannguyen.cmtoppo.service;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class DebugSessionClient$PollResult {
    public final Long retryAfterMs;
    public final DebugSessionView view;

    public DebugSessionClient$PollResult(DebugSessionView debugSessionView, Long l) {
        this.view = debugSessionView;
        this.retryAfterMs = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DebugSessionClient$PollResult)) {
            return false;
        }
        DebugSessionClient$PollResult debugSessionClient$PollResult = (DebugSessionClient$PollResult) obj;
        return Intrinsics.areEqual(this.view, debugSessionClient$PollResult.view) && Intrinsics.areEqual(this.retryAfterMs, debugSessionClient$PollResult.retryAfterMs);
    }

    public final int hashCode() {
        DebugSessionView debugSessionView = this.view;
        int iHashCode = (debugSessionView == null ? 0 : debugSessionView.hashCode()) * 31;
        Long l = this.retryAfterMs;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "PollResult(view=" + this.view + ", retryAfterMs=" + this.retryAfterMs + ")";
    }
}
