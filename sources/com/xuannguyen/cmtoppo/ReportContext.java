package com.xuannguyen.cmtoppo;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ReportContext {
    public final String profile;
    public final long revision;
    public final String session;

    public ReportContext(String str, String str2, long j) {
        str.getClass();
        this.revision = j;
        this.profile = str;
        this.session = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReportContext)) {
            return false;
        }
        ReportContext reportContext = (ReportContext) obj;
        return this.revision == reportContext.revision && Intrinsics.areEqual(this.profile, reportContext.profile) && Intrinsics.areEqual(this.session, reportContext.session);
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(Long.hashCode(this.revision) * 31, 31, this.profile);
        String str = this.session;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ReportContext(revision=" + this.revision + ", profile=" + this.profile + ", session=" + this.session + ")";
    }
}
