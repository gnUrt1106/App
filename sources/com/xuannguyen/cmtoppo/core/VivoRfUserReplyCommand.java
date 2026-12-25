package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoRfUserReplyCommand {
    public final String freeTextVi;
    public final boolean grantVoiceCallConsent;
    public final boolean quickRecheckOnly;
    public final boolean resolved;
    public final String selectedOptionId;

    public VivoRfUserReplyCommand(String str, String str2, boolean z, boolean z2, boolean z3) {
        this.selectedOptionId = str;
        this.freeTextVi = str2;
        this.resolved = z;
        this.grantVoiceCallConsent = z2;
        this.quickRecheckOnly = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoRfUserReplyCommand)) {
            return false;
        }
        VivoRfUserReplyCommand vivoRfUserReplyCommand = (VivoRfUserReplyCommand) obj;
        return Intrinsics.areEqual(this.selectedOptionId, vivoRfUserReplyCommand.selectedOptionId) && this.freeTextVi.equals(vivoRfUserReplyCommand.freeTextVi) && this.resolved == vivoRfUserReplyCommand.resolved && this.grantVoiceCallConsent == vivoRfUserReplyCommand.grantVoiceCallConsent && this.quickRecheckOnly == vivoRfUserReplyCommand.quickRecheckOnly;
    }

    public final int hashCode() {
        String str = this.selectedOptionId;
        return Boolean.hashCode(this.quickRecheckOnly) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((str == null ? 0 : str.hashCode()) * 31, 31, this.freeTextVi), 31, this.resolved), 31, this.grantVoiceCallConsent);
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("VivoRfUserReplyCommand(selectedOptionId=", this.selectedOptionId, ", freeTextVi=", this.freeTextVi, ", resolved=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.resolved, ", grantVoiceCallConsent=", this.grantVoiceCallConsent, ", quickRecheckOnly=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.quickRecheckOnly, ")");
    }
}
