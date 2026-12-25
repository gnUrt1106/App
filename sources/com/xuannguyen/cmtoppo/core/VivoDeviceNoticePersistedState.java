package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoDeviceNoticePersistedState {
    public final boolean fixed;
    public final String initMode;
    public final VivoDeviceNoticeFixResult result;
    public final String romVersion;
    public final long updatedAtMs;

    public VivoDeviceNoticePersistedState(boolean z, String str, String str2, long j, VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult) {
        str.getClass();
        str2.getClass();
        this.fixed = z;
        this.initMode = str;
        this.romVersion = str2;
        this.updatedAtMs = j;
        this.result = vivoDeviceNoticeFixResult;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoDeviceNoticePersistedState)) {
            return false;
        }
        VivoDeviceNoticePersistedState vivoDeviceNoticePersistedState = (VivoDeviceNoticePersistedState) obj;
        return this.fixed == vivoDeviceNoticePersistedState.fixed && Intrinsics.areEqual(this.initMode, vivoDeviceNoticePersistedState.initMode) && Intrinsics.areEqual(this.romVersion, vivoDeviceNoticePersistedState.romVersion) && this.updatedAtMs == vivoDeviceNoticePersistedState.updatedAtMs && Intrinsics.areEqual(this.result, vivoDeviceNoticePersistedState.result);
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(this.updatedAtMs, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.fixed) * 31, 31, this.initMode), 31, this.romVersion), 31);
        VivoDeviceNoticeFixResult vivoDeviceNoticeFixResult = this.result;
        return iM + (vivoDeviceNoticeFixResult == null ? 0 : vivoDeviceNoticeFixResult.hashCode());
    }

    public final String toString() {
        return "VivoDeviceNoticePersistedState(fixed=" + this.fixed + ", initMode=" + this.initMode + ", romVersion=" + this.romVersion + ", updatedAtMs=" + this.updatedAtMs + ", result=" + this.result + ")";
    }
}
