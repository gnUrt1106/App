package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoZaloAudioPersistedState {
    public final String mode;
    public final boolean optimized;
    public final VivoZaloAudioFixResult result;
    public final String romVersion;
    public final long updatedAtMs;

    public VivoZaloAudioPersistedState(boolean z, String str, String str2, long j, VivoZaloAudioFixResult vivoZaloAudioFixResult) {
        str.getClass();
        str2.getClass();
        this.optimized = z;
        this.mode = str;
        this.romVersion = str2;
        this.updatedAtMs = j;
        this.result = vivoZaloAudioFixResult;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoZaloAudioPersistedState)) {
            return false;
        }
        VivoZaloAudioPersistedState vivoZaloAudioPersistedState = (VivoZaloAudioPersistedState) obj;
        return this.optimized == vivoZaloAudioPersistedState.optimized && Intrinsics.areEqual(this.mode, vivoZaloAudioPersistedState.mode) && Intrinsics.areEqual(this.romVersion, vivoZaloAudioPersistedState.romVersion) && this.updatedAtMs == vivoZaloAudioPersistedState.updatedAtMs && Intrinsics.areEqual(this.result, vivoZaloAudioPersistedState.result);
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(this.updatedAtMs, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.optimized) * 31, 31, this.mode), 31, this.romVersion), 31);
        VivoZaloAudioFixResult vivoZaloAudioFixResult = this.result;
        return iM + (vivoZaloAudioFixResult == null ? 0 : vivoZaloAudioFixResult.hashCode());
    }

    public final String toString() {
        return "VivoZaloAudioPersistedState(optimized=" + this.optimized + ", mode=" + this.mode + ", romVersion=" + this.romVersion + ", updatedAtMs=" + this.updatedAtMs + ", result=" + this.result + ")";
    }
}
