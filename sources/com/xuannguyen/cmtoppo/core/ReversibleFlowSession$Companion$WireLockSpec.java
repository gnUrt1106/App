package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ReversibleFlowSession$Companion$WireLockSpec {
    public final List extraForbiddenMarkers;
    public final String fileName;
    public final String lockedError;
    public final short maxBytes;

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public ReversibleFlowSession$Companion$WireLockSpec(long j, String str, String str2, List list) {
        this.fileName = str;
        this.maxBytes = (int) j;
        this.extraForbiddenMarkers = list;
        this.lockedError = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReversibleFlowSession$Companion$WireLockSpec)) {
            return false;
        }
        ReversibleFlowSession$Companion$WireLockSpec reversibleFlowSession$Companion$WireLockSpec = (ReversibleFlowSession$Companion$WireLockSpec) obj;
        return this.fileName.equals(reversibleFlowSession$Companion$WireLockSpec.fileName) && ((long) this.maxBytes) == ((long) reversibleFlowSession$Companion$WireLockSpec.maxBytes) && this.extraForbiddenMarkers.equals(reversibleFlowSession$Companion$WireLockSpec.extraForbiddenMarkers) && this.lockedError.equals(reversibleFlowSession$Companion$WireLockSpec.lockedError);
    }

    public final int hashCode() {
        return this.lockedError.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.extraForbiddenMarkers, ObjectListKt$$ExternalSyntheticOutline0.m(this.maxBytes, this.fileName.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "WireLockSpec(fileName=" + this.fileName + ", maxBytes=" + this.maxBytes + ", extraForbiddenMarkers=" + this.extraForbiddenMarkers + ", lockedError=" + this.lockedError + ")";
    }
}
