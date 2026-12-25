package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoRfPendingUserPrompt {
    public final boolean allowFreeText;
    public final int idleAutoCommitSec;
    public final String kind;
    public final List options;
    public final String promptId;
    public final String questionVi;

    public VivoRfPendingUserPrompt(String str, String str2, String str3, List list, boolean z, int i) {
        ErrorCode$EnumUnboxingLocalUtility.m(str, str2, str3);
        this.promptId = str;
        this.kind = str2;
        this.questionVi = str3;
        this.options = list;
        this.allowFreeText = z;
        this.idleAutoCommitSec = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoRfPendingUserPrompt)) {
            return false;
        }
        VivoRfPendingUserPrompt vivoRfPendingUserPrompt = (VivoRfPendingUserPrompt) obj;
        return Intrinsics.areEqual(this.promptId, vivoRfPendingUserPrompt.promptId) && Intrinsics.areEqual(this.kind, vivoRfPendingUserPrompt.kind) && Intrinsics.areEqual(this.questionVi, vivoRfPendingUserPrompt.questionVi) && Intrinsics.areEqual(this.options, vivoRfPendingUserPrompt.options) && this.allowFreeText == vivoRfPendingUserPrompt.allowFreeText && this.idleAutoCommitSec == vivoRfPendingUserPrompt.idleAutoCommitSec;
    }

    public final int hashCode() {
        return Integer.hashCode(this.idleAutoCommitSec) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.options, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.promptId.hashCode() * 31, 31, this.kind), 31, this.questionVi), 31), 31, this.allowFreeText);
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("VivoRfPendingUserPrompt(promptId=", this.promptId, ", kind=", this.kind, ", questionVi=");
        sbM3m.append(this.questionVi);
        sbM3m.append(", options=");
        sbM3m.append(this.options);
        sbM3m.append(", allowFreeText=");
        sbM3m.append(this.allowFreeText);
        sbM3m.append(", idleAutoCommitSec=");
        sbM3m.append(this.idleAutoCommitSec);
        sbM3m.append(")");
        return sbM3m.toString();
    }

    public /* synthetic */ VivoRfPendingUserPrompt(String str, String str2, String str3, List list, int i) {
        this(str, str2, str3, list, true, i);
    }
}
