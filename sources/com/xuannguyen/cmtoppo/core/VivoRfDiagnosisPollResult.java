package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoRfDiagnosisPollResult {
    public final boolean canFollowUp;
    public final List conversationTurns;
    public final String customerSummaryVi;
    public final String diagId;
    public final int followUpRemaining;
    public final VivoRfVerifySummary lastVerifySummary;
    public final String modelUsed;
    public final VivoRfPendingUserPrompt pendingUserPrompt;
    public final VivoSignedRfProbeBundle probePlan;
    public final List progressLogs;
    public final VivoSignedRfRecipeBundle recipe;
    public final boolean rfTelemetryDegraded;
    public final String rootCauseCategory;
    public final int round;
    public final String status;
    public final List unprovisionedVolteSims;
    public final boolean voiceCallConsent;

    public VivoRfDiagnosisPollResult(String str, String str2, int i, boolean z, String str3, String str4, String str5, VivoSignedRfProbeBundle vivoSignedRfProbeBundle, VivoSignedRfRecipeBundle vivoSignedRfRecipeBundle, List list, VivoRfPendingUserPrompt vivoRfPendingUserPrompt, List list2, VivoRfVerifySummary vivoRfVerifySummary, boolean z2, int i2, boolean z3, List list3) {
        str2.getClass();
        this.diagId = str;
        this.status = str2;
        this.round = i;
        this.voiceCallConsent = z;
        this.rootCauseCategory = str3;
        this.customerSummaryVi = str4;
        this.modelUsed = str5;
        this.probePlan = vivoSignedRfProbeBundle;
        this.recipe = vivoSignedRfRecipeBundle;
        this.progressLogs = list;
        this.pendingUserPrompt = vivoRfPendingUserPrompt;
        this.conversationTurns = list2;
        this.lastVerifySummary = vivoRfVerifySummary;
        this.canFollowUp = z2;
        this.followUpRemaining = i2;
        this.rfTelemetryDegraded = z3;
        this.unprovisionedVolteSims = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoRfDiagnosisPollResult)) {
            return false;
        }
        VivoRfDiagnosisPollResult vivoRfDiagnosisPollResult = (VivoRfDiagnosisPollResult) obj;
        return this.diagId.equals(vivoRfDiagnosisPollResult.diagId) && Intrinsics.areEqual(this.status, vivoRfDiagnosisPollResult.status) && this.round == vivoRfDiagnosisPollResult.round && this.voiceCallConsent == vivoRfDiagnosisPollResult.voiceCallConsent && Intrinsics.areEqual(this.rootCauseCategory, vivoRfDiagnosisPollResult.rootCauseCategory) && Intrinsics.areEqual(this.customerSummaryVi, vivoRfDiagnosisPollResult.customerSummaryVi) && Intrinsics.areEqual(this.modelUsed, vivoRfDiagnosisPollResult.modelUsed) && Intrinsics.areEqual(this.probePlan, vivoRfDiagnosisPollResult.probePlan) && Intrinsics.areEqual(this.recipe, vivoRfDiagnosisPollResult.recipe) && this.progressLogs.equals(vivoRfDiagnosisPollResult.progressLogs) && Intrinsics.areEqual(this.pendingUserPrompt, vivoRfDiagnosisPollResult.pendingUserPrompt) && this.conversationTurns.equals(vivoRfDiagnosisPollResult.conversationTurns) && Intrinsics.areEqual(this.lastVerifySummary, vivoRfDiagnosisPollResult.lastVerifySummary) && this.canFollowUp == vivoRfDiagnosisPollResult.canFollowUp && this.followUpRemaining == vivoRfDiagnosisPollResult.followUpRemaining && this.rfTelemetryDegraded == vivoRfDiagnosisPollResult.rfTelemetryDegraded && this.unprovisionedVolteSims.equals(vivoRfDiagnosisPollResult.unprovisionedVolteSims);
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.round, ObjectListKt$$ExternalSyntheticOutline0.m(this.diagId.hashCode() * 31, 31, this.status), 31), 31, this.voiceCallConsent);
        String str = this.rootCauseCategory;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.customerSummaryVi;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.modelUsed;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        VivoSignedRfProbeBundle vivoSignedRfProbeBundle = this.probePlan;
        int iHashCode4 = (iHashCode3 + (vivoSignedRfProbeBundle == null ? 0 : vivoSignedRfProbeBundle.hashCode())) * 31;
        VivoSignedRfRecipeBundle vivoSignedRfRecipeBundle = this.recipe;
        int iM2 = ObjectListKt$$ExternalSyntheticOutline0.m(this.progressLogs, (iHashCode4 + (vivoSignedRfRecipeBundle == null ? 0 : vivoSignedRfRecipeBundle.hashCode())) * 31, 31);
        VivoRfPendingUserPrompt vivoRfPendingUserPrompt = this.pendingUserPrompt;
        int iM3 = ObjectListKt$$ExternalSyntheticOutline0.m(this.conversationTurns, (iM2 + (vivoRfPendingUserPrompt == null ? 0 : vivoRfPendingUserPrompt.hashCode())) * 31, 31);
        VivoRfVerifySummary vivoRfVerifySummary = this.lastVerifySummary;
        return this.unprovisionedVolteSims.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.followUpRemaining, ObjectListKt$$ExternalSyntheticOutline0.m((iM3 + (vivoRfVerifySummary != null ? vivoRfVerifySummary.hashCode() : 0)) * 31, 31, this.canFollowUp), 31), 31, this.rfTelemetryDegraded);
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("VivoRfDiagnosisPollResult(diagId=", this.diagId, ", status=", this.status, ", round=");
        sbM3m.append(this.round);
        sbM3m.append(", voiceCallConsent=");
        sbM3m.append(this.voiceCallConsent);
        sbM3m.append(", rootCauseCategory=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.rootCauseCategory, ", customerSummaryVi=", this.customerSummaryVi, ", modelUsed=");
        sbM3m.append(this.modelUsed);
        sbM3m.append(", probePlan=");
        sbM3m.append(this.probePlan);
        sbM3m.append(", recipe=");
        sbM3m.append(this.recipe);
        sbM3m.append(", progressLogs=");
        sbM3m.append(this.progressLogs);
        sbM3m.append(", pendingUserPrompt=");
        sbM3m.append(this.pendingUserPrompt);
        sbM3m.append(", conversationTurns=");
        sbM3m.append(this.conversationTurns);
        sbM3m.append(", lastVerifySummary=");
        sbM3m.append(this.lastVerifySummary);
        sbM3m.append(", canFollowUp=");
        sbM3m.append(this.canFollowUp);
        sbM3m.append(", followUpRemaining=");
        sbM3m.append(this.followUpRemaining);
        sbM3m.append(", rfTelemetryDegraded=");
        sbM3m.append(this.rfTelemetryDegraded);
        sbM3m.append(", unprovisionedVolteSims=");
        sbM3m.append(this.unprovisionedVolteSims);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
