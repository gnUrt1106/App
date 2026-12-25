package com.xuannguyen.cmtoppo;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ReportResult {
    public final ReportContext context;
    public final boolean failed;
    public final UiText message;
    public final String reportId;

    public ReportResult(ReportContext reportContext, UiText uiText, boolean z, String str) {
        this.context = reportContext;
        this.message = uiText;
        this.failed = z;
        this.reportId = str;
    }

    public static ReportResult copy$default(ReportResult reportResult, UiText uiText, boolean z, String str, int i) {
        ReportContext reportContext = reportResult.context;
        if ((i & 4) != 0) {
            z = reportResult.failed;
        }
        if ((i & 8) != 0) {
            str = reportResult.reportId;
        }
        reportContext.getClass();
        str.getClass();
        return new ReportResult(reportContext, uiText, z, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReportResult)) {
            return false;
        }
        ReportResult reportResult = (ReportResult) obj;
        return Intrinsics.areEqual(this.context, reportResult.context) && Intrinsics.areEqual(this.message, reportResult.message) && this.failed == reportResult.failed && Intrinsics.areEqual(this.reportId, reportResult.reportId);
    }

    public final int hashCode() {
        return this.reportId.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m((this.message.hashCode() + (this.context.hashCode() * 31)) * 31, 31, this.failed);
    }

    public final String toString() {
        return "ReportResult(context=" + this.context + ", message=" + this.message + ", failed=" + this.failed + ", reportId=" + this.reportId + ")";
    }
}
