package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class PersistedVivoRfAiSummary {
    public final boolean canFollowUp;
    public final String diagId;
    public final int followUpRemaining;
    public final boolean noRebootRequired;
    public final String recipeCalPlan;
    public final boolean rfTelemetryDegraded;
    public final int round;
    public final String status;
    public final String vivoRfAiDiagRootCause;
    public final String vivoRfAiDiagSummary;
    public final List vivoRfChatMessages;
    public final boolean vivoRfEscalationRecommended;
    public final List vivoRfUnprovisionedVolteSims;

    public PersistedVivoRfAiSummary(String str, String str2, int i, String str3, String str4, List list, boolean z, List list2, boolean z2, boolean z3, int i2, boolean z4, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        list.getClass();
        list2.getClass();
        this.diagId = str;
        this.status = str2;
        this.round = i;
        this.vivoRfAiDiagSummary = str3;
        this.vivoRfAiDiagRootCause = str4;
        this.vivoRfUnprovisionedVolteSims = list;
        this.vivoRfEscalationRecommended = z;
        this.vivoRfChatMessages = list2;
        this.noRebootRequired = z2;
        this.canFollowUp = z3;
        this.followUpRemaining = i2;
        this.rfTelemetryDegraded = z4;
        this.recipeCalPlan = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PersistedVivoRfAiSummary)) {
            return false;
        }
        PersistedVivoRfAiSummary persistedVivoRfAiSummary = (PersistedVivoRfAiSummary) obj;
        return Intrinsics.areEqual(this.diagId, persistedVivoRfAiSummary.diagId) && Intrinsics.areEqual(this.status, persistedVivoRfAiSummary.status) && this.round == persistedVivoRfAiSummary.round && Intrinsics.areEqual(this.vivoRfAiDiagSummary, persistedVivoRfAiSummary.vivoRfAiDiagSummary) && Intrinsics.areEqual(this.vivoRfAiDiagRootCause, persistedVivoRfAiSummary.vivoRfAiDiagRootCause) && Intrinsics.areEqual(this.vivoRfUnprovisionedVolteSims, persistedVivoRfAiSummary.vivoRfUnprovisionedVolteSims) && this.vivoRfEscalationRecommended == persistedVivoRfAiSummary.vivoRfEscalationRecommended && Intrinsics.areEqual(this.vivoRfChatMessages, persistedVivoRfAiSummary.vivoRfChatMessages) && this.noRebootRequired == persistedVivoRfAiSummary.noRebootRequired && this.canFollowUp == persistedVivoRfAiSummary.canFollowUp && this.followUpRemaining == persistedVivoRfAiSummary.followUpRemaining && this.rfTelemetryDegraded == persistedVivoRfAiSummary.rfTelemetryDegraded && this.recipeCalPlan.equals(persistedVivoRfAiSummary.recipeCalPlan);
    }

    public final int hashCode() {
        return this.recipeCalPlan.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.followUpRemaining, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.vivoRfChatMessages, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.vivoRfUnprovisionedVolteSims, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.round, ObjectListKt$$ExternalSyntheticOutline0.m(this.diagId.hashCode() * 31, 31, this.status), 31), 31, this.vivoRfAiDiagSummary), 31, this.vivoRfAiDiagRootCause), 31), 31, this.vivoRfEscalationRecommended), 31), 31, this.noRebootRequired), 31, this.canFollowUp), 31), 31, this.rfTelemetryDegraded);
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("PersistedVivoRfAiSummary(diagId=", this.diagId, ", status=", this.status, ", round=");
        sbM3m.append(this.round);
        sbM3m.append(", vivoRfAiDiagSummary=");
        sbM3m.append(this.vivoRfAiDiagSummary);
        sbM3m.append(", vivoRfAiDiagRootCause=");
        sbM3m.append(this.vivoRfAiDiagRootCause);
        sbM3m.append(", vivoRfUnprovisionedVolteSims=");
        sbM3m.append(this.vivoRfUnprovisionedVolteSims);
        sbM3m.append(", vivoRfEscalationRecommended=");
        sbM3m.append(this.vivoRfEscalationRecommended);
        sbM3m.append(", vivoRfChatMessages=");
        sbM3m.append(this.vivoRfChatMessages);
        sbM3m.append(", noRebootRequired=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.noRebootRequired, ", canFollowUp=", this.canFollowUp, ", followUpRemaining=");
        sbM3m.append(this.followUpRemaining);
        sbM3m.append(", rfTelemetryDegraded=");
        sbM3m.append(this.rfTelemetryDegraded);
        sbM3m.append(", recipeCalPlan=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.recipeCalPlan, ")");
    }
}
