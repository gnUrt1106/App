package com.xuannguyen.cmtoppo.service;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class OperationSnapshot {
    public final Integer percent;
    public final String stage;
    public final int stepIndex;
    public final boolean waitingNetwork;

    public OperationSnapshot(String str, Integer num, int i, boolean z) {
        this.stage = str;
        this.percent = num;
        this.stepIndex = i;
        this.waitingNetwork = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OperationSnapshot)) {
            return false;
        }
        OperationSnapshot operationSnapshot = (OperationSnapshot) obj;
        return this.stage.equals(operationSnapshot.stage) && Intrinsics.areEqual(this.percent, operationSnapshot.percent) && this.stepIndex == operationSnapshot.stepIndex && this.waitingNetwork == operationSnapshot.waitingNetwork;
    }

    public final int hashCode() {
        int iHashCode = this.stage.hashCode() * 31;
        Integer num = this.percent;
        return Boolean.hashCode(this.waitingNetwork) + ObjectListKt$$ExternalSyntheticOutline0.m(this.stepIndex, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31);
    }

    public final String toString() {
        return "OperationSnapshot(stage=" + this.stage + ", percent=" + this.percent + ", stepIndex=" + this.stepIndex + ", waitingNetwork=" + this.waitingNetwork + ")";
    }
}
