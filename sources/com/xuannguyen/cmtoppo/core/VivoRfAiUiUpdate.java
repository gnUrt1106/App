package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.PSKKeyManager;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoRfAiUiUpdate {
    public final Boolean canFollowUp;
    public final String category;
    public final boolean clearError;
    public final boolean clearPendingPrompt;
    public final boolean clearPendingRecipe;
    public final List conversationTurns;
    public final String diagId;
    public final Boolean escalationRecommended;
    public final Integer followUpRemaining;
    public final Integer minInstallPercent;
    public final VivoRfPendingUserPrompt pendingPrompt;
    public final Boolean quickRecheckRunning;
    public final boolean resetRfModeToDefault;
    public final Boolean rfTelemetryDegraded;
    public final Integer round;
    public final Boolean running;
    public final String status;
    public final String summary;
    public final List unprovisionedVolteSims;
    public final Integer verifyRemainingSec;
    public final VivoRfVerifySummary verifySummary;
    public final Boolean voiceCallConsent;

    public VivoRfAiUiUpdate(Boolean bool, String str, String str2, Integer num, Boolean bool2, String str3, String str4, VivoRfPendingUserPrompt vivoRfPendingUserPrompt, List list, VivoRfVerifySummary vivoRfVerifySummary, Integer num2, Boolean bool3, Boolean bool4, Boolean bool5, Integer num3, Boolean bool6, List list2, Integer num4, int i) {
        Boolean bool7 = (i & 1) != 0 ? null : bool;
        boolean z = (i & 2) == 0;
        String str5 = (i & 4) != 0 ? null : str;
        String str6 = (i & 8) != 0 ? null : str2;
        Integer num5 = (i & 16) != 0 ? null : num;
        Boolean bool8 = (i & 32) != 0 ? null : bool2;
        String str7 = (i & 64) != 0 ? null : str3;
        String str8 = (i & 128) != 0 ? null : str4;
        VivoRfPendingUserPrompt vivoRfPendingUserPrompt2 = (i & PSKKeyManager.MAX_KEY_LENGTH_BYTES) != 0 ? null : vivoRfPendingUserPrompt;
        boolean z2 = (i & 512) == 0;
        List list3 = (i & 1024) != 0 ? null : list;
        VivoRfVerifySummary vivoRfVerifySummary2 = (i & 2048) != 0 ? null : vivoRfVerifySummary;
        Integer num6 = (i & 4096) != 0 ? null : num2;
        Boolean bool9 = (i & 8192) != 0 ? null : bool3;
        boolean z3 = (i & 16384) == 0;
        boolean z4 = (i & 32768) == 0;
        Boolean bool10 = (i & 65536) != 0 ? null : bool4;
        Boolean bool11 = (i & 131072) != 0 ? null : bool5;
        Integer num7 = (i & 262144) != 0 ? null : num3;
        Boolean bool12 = (i & 524288) != 0 ? null : bool6;
        List list4 = (i & 1048576) != 0 ? null : list2;
        Integer num8 = (i & 2097152) != 0 ? null : num4;
        this.running = bool7;
        this.clearError = z;
        this.diagId = str5;
        this.status = str6;
        this.round = num5;
        this.voiceCallConsent = bool8;
        this.category = str7;
        this.summary = str8;
        this.pendingPrompt = vivoRfPendingUserPrompt2;
        this.clearPendingPrompt = z2;
        this.conversationTurns = list3;
        this.verifySummary = vivoRfVerifySummary2;
        this.verifyRemainingSec = num6;
        this.quickRecheckRunning = bool9;
        this.clearPendingRecipe = z3;
        this.resetRfModeToDefault = z4;
        this.escalationRecommended = bool10;
        this.canFollowUp = bool11;
        this.followUpRemaining = num7;
        this.rfTelemetryDegraded = bool12;
        this.unprovisionedVolteSims = list4;
        this.minInstallPercent = num8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoRfAiUiUpdate)) {
            return false;
        }
        VivoRfAiUiUpdate vivoRfAiUiUpdate = (VivoRfAiUiUpdate) obj;
        return Intrinsics.areEqual(this.running, vivoRfAiUiUpdate.running) && this.clearError == vivoRfAiUiUpdate.clearError && Intrinsics.areEqual(this.diagId, vivoRfAiUiUpdate.diagId) && Intrinsics.areEqual(this.status, vivoRfAiUiUpdate.status) && Intrinsics.areEqual(this.round, vivoRfAiUiUpdate.round) && Intrinsics.areEqual(this.voiceCallConsent, vivoRfAiUiUpdate.voiceCallConsent) && Intrinsics.areEqual(this.category, vivoRfAiUiUpdate.category) && Intrinsics.areEqual(this.summary, vivoRfAiUiUpdate.summary) && Intrinsics.areEqual(this.pendingPrompt, vivoRfAiUiUpdate.pendingPrompt) && this.clearPendingPrompt == vivoRfAiUiUpdate.clearPendingPrompt && Intrinsics.areEqual(this.conversationTurns, vivoRfAiUiUpdate.conversationTurns) && Intrinsics.areEqual(this.verifySummary, vivoRfAiUiUpdate.verifySummary) && Intrinsics.areEqual(this.verifyRemainingSec, vivoRfAiUiUpdate.verifyRemainingSec) && Intrinsics.areEqual(this.quickRecheckRunning, vivoRfAiUiUpdate.quickRecheckRunning) && this.clearPendingRecipe == vivoRfAiUiUpdate.clearPendingRecipe && this.resetRfModeToDefault == vivoRfAiUiUpdate.resetRfModeToDefault && Intrinsics.areEqual(this.escalationRecommended, vivoRfAiUiUpdate.escalationRecommended) && Intrinsics.areEqual(this.canFollowUp, vivoRfAiUiUpdate.canFollowUp) && Intrinsics.areEqual(this.followUpRemaining, vivoRfAiUiUpdate.followUpRemaining) && Intrinsics.areEqual(this.rfTelemetryDegraded, vivoRfAiUiUpdate.rfTelemetryDegraded) && Intrinsics.areEqual(this.unprovisionedVolteSims, vivoRfAiUiUpdate.unprovisionedVolteSims) && Intrinsics.areEqual(this.minInstallPercent, vivoRfAiUiUpdate.minInstallPercent);
    }

    public final int hashCode() {
        Boolean bool = this.running;
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m((bool == null ? 0 : bool.hashCode()) * 31, 31, this.clearError);
        String str = this.diagId;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.status;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.round;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool2 = this.voiceCallConsent;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str3 = this.category;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.summary;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        VivoRfPendingUserPrompt vivoRfPendingUserPrompt = this.pendingPrompt;
        int iM2 = ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode6 + (vivoRfPendingUserPrompt == null ? 0 : vivoRfPendingUserPrompt.hashCode())) * 31, 31, this.clearPendingPrompt);
        List list = this.conversationTurns;
        int iHashCode7 = (iM2 + (list == null ? 0 : list.hashCode())) * 31;
        VivoRfVerifySummary vivoRfVerifySummary = this.verifySummary;
        int iHashCode8 = (iHashCode7 + (vivoRfVerifySummary == null ? 0 : vivoRfVerifySummary.hashCode())) * 31;
        Integer num2 = this.verifyRemainingSec;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool3 = this.quickRecheckRunning;
        int iM3 = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode9 + (bool3 == null ? 0 : bool3.hashCode())) * 31, 31, this.clearPendingRecipe), 31, this.resetRfModeToDefault);
        Boolean bool4 = this.escalationRecommended;
        int iHashCode10 = (iM3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.canFollowUp;
        int iHashCode11 = (iHashCode10 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Integer num3 = this.followUpRemaining;
        int iHashCode12 = (iHashCode11 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool6 = this.rfTelemetryDegraded;
        int iHashCode13 = (iHashCode12 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        List list2 = this.unprovisionedVolteSims;
        int iHashCode14 = (iHashCode13 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num4 = this.minInstallPercent;
        return iHashCode14 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VivoRfAiUiUpdate(running=");
        sb.append(this.running);
        sb.append(", clearError=");
        sb.append(this.clearError);
        sb.append(", diagId=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.diagId, ", status=", this.status, ", round=");
        sb.append(this.round);
        sb.append(", voiceCallConsent=");
        sb.append(this.voiceCallConsent);
        sb.append(", category=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.category, ", summary=", this.summary, ", pendingPrompt=");
        sb.append(this.pendingPrompt);
        sb.append(", clearPendingPrompt=");
        sb.append(this.clearPendingPrompt);
        sb.append(", conversationTurns=");
        sb.append(this.conversationTurns);
        sb.append(", verifySummary=");
        sb.append(this.verifySummary);
        sb.append(", verifyRemainingSec=");
        sb.append(this.verifyRemainingSec);
        sb.append(", quickRecheckRunning=");
        sb.append(this.quickRecheckRunning);
        sb.append(", clearPendingRecipe=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.clearPendingRecipe, ", resetRfModeToDefault=", this.resetRfModeToDefault, ", escalationRecommended=");
        sb.append(this.escalationRecommended);
        sb.append(", canFollowUp=");
        sb.append(this.canFollowUp);
        sb.append(", followUpRemaining=");
        sb.append(this.followUpRemaining);
        sb.append(", rfTelemetryDegraded=");
        sb.append(this.rfTelemetryDegraded);
        sb.append(", unprovisionedVolteSims=");
        sb.append(this.unprovisionedVolteSims);
        sb.append(", minInstallPercent=");
        sb.append(this.minInstallPercent);
        sb.append(")");
        return sb.toString();
    }
}
