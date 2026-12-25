package com.xuannguyen.cmtoppo.service;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class AutoGuidedInfo {
    public String code;
    public String kind;
    public String reason;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AutoGuidedInfo)) {
            return false;
        }
        AutoGuidedInfo autoGuidedInfo = (AutoGuidedInfo) obj;
        return this.kind.equals(autoGuidedInfo.kind) && this.code.equals(autoGuidedInfo.code) && this.reason.equals(autoGuidedInfo.reason);
    }

    public final int hashCode() {
        return this.reason.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.kind.hashCode() * 31, 31, this.code);
    }

    public final String toString() {
        String str = this.kind;
        String str2 = this.code;
        return ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m3m("AutoGuidedInfo(kind=", str, ", code=", str2, ", reason="), this.reason, ")");
    }
}
