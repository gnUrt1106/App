package com.xuannguyen.cmtoppo.service;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class DebugEtaView {
    public String labelEn;
    public String labelVi;
    public Integer maxMinutes;
    public Integer minMinutes;
    public String mode;
    public Long targetAtEpochMs;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DebugEtaView)) {
            return false;
        }
        DebugEtaView debugEtaView = (DebugEtaView) obj;
        return this.mode.equals(debugEtaView.mode) && Intrinsics.areEqual(this.minMinutes, debugEtaView.minMinutes) && Intrinsics.areEqual(this.maxMinutes, debugEtaView.maxMinutes) && Intrinsics.areEqual(this.targetAtEpochMs, debugEtaView.targetAtEpochMs) && this.labelVi.equals(debugEtaView.labelVi) && this.labelEn.equals(debugEtaView.labelEn);
    }

    public final int hashCode() {
        int iHashCode = this.mode.hashCode() * 31;
        Integer num = this.minMinutes;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.maxMinutes;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.targetAtEpochMs;
        return this.labelEn.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode3 + (l != null ? l.hashCode() : 0)) * 31, 31, this.labelVi);
    }

    public final String toString() {
        return "DebugEtaView(mode=" + this.mode + ", minMinutes=" + this.minMinutes + ", maxMinutes=" + this.maxMinutes + ", targetAtEpochMs=" + this.targetAtEpochMs + ", labelVi=" + this.labelVi + ", labelEn=" + this.labelEn + ")";
    }
}
