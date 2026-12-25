package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.UnsignedKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.PSKKeyManager;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class JourneySnapshot {
    public final boolean activationMethodConfirmed;
    public final int activationTab;
    public final boolean activationTabUserSelected;
    public final Journey activeStep;
    public final boolean advancedOptions;
    public final boolean backupConfirmed;
    public final boolean basicAccepted;
    public final String choiceToConfirm;
    public final boolean choosing;
    public final boolean chose;
    public final boolean connectForChoice;
    public final String connectForToolName;
    public final boolean orderInitAttempted;
    public final int orderInitRetryCount;
    public final String pickedProfileHash;
    public final boolean requestConfirmation;
    public final String scopeChoiceKey;
    public final String scopeKeepRefusalKey;
    public final String scopeProfileHash;
    public final String scopeProfileId;
    public final String scopeRequestId;
    public final String scopeSessionId;
    public final String scopeSourceIdentity;
    public final CustomerGoal selectedGoal;

    public JourneySnapshot(boolean z, boolean z2, boolean z3, boolean z4, String str, boolean z5, int i, boolean z6, CustomerGoal customerGoal, String str2, String str3, boolean z7, int i2, boolean z8, boolean z9, boolean z10, Journey journey, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        journey.getClass();
        this.chose = z;
        this.choosing = z2;
        this.basicAccepted = z3;
        this.connectForChoice = z4;
        this.connectForToolName = str;
        this.orderInitAttempted = z5;
        this.orderInitRetryCount = i;
        this.backupConfirmed = z6;
        this.selectedGoal = customerGoal;
        this.pickedProfileHash = str2;
        this.choiceToConfirm = str3;
        this.advancedOptions = z7;
        this.activationTab = i2;
        this.activationMethodConfirmed = z8;
        this.activationTabUserSelected = z9;
        this.requestConfirmation = z10;
        this.activeStep = journey;
        this.scopeChoiceKey = str4;
        this.scopeSourceIdentity = str5;
        this.scopeSessionId = str6;
        this.scopeProfileHash = str7;
        this.scopeProfileId = str8;
        this.scopeKeepRefusalKey = str9;
        this.scopeRequestId = str10;
    }

    public static JourneySnapshot copy$default(JourneySnapshot journeySnapshot, boolean z, boolean z2, boolean z3, boolean z4, String str, boolean z5, int i, boolean z6, CustomerGoal customerGoal, String str2, String str3, boolean z7, int i2, boolean z8, boolean z9, boolean z10, Journey journey, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i3) {
        boolean z11 = (i3 & 1) != 0 ? journeySnapshot.chose : z;
        boolean z12 = (i3 & 2) != 0 ? journeySnapshot.choosing : z2;
        boolean z13 = (i3 & 4) != 0 ? journeySnapshot.basicAccepted : z3;
        boolean z14 = (i3 & 8) != 0 ? journeySnapshot.connectForChoice : z4;
        String str11 = (i3 & 16) != 0 ? journeySnapshot.connectForToolName : str;
        boolean z15 = (i3 & 32) != 0 ? journeySnapshot.orderInitAttempted : z5;
        int i4 = (i3 & 64) != 0 ? journeySnapshot.orderInitRetryCount : i;
        boolean z16 = (i3 & 128) != 0 ? journeySnapshot.backupConfirmed : z6;
        CustomerGoal customerGoal2 = (i3 & PSKKeyManager.MAX_KEY_LENGTH_BYTES) != 0 ? journeySnapshot.selectedGoal : customerGoal;
        String str12 = (i3 & 512) != 0 ? journeySnapshot.pickedProfileHash : str2;
        String str13 = (i3 & 1024) != 0 ? journeySnapshot.choiceToConfirm : str3;
        boolean z17 = (i3 & 2048) != 0 ? journeySnapshot.advancedOptions : z7;
        int i5 = (i3 & 4096) != 0 ? journeySnapshot.activationTab : i2;
        boolean z18 = (i3 & 8192) != 0 ? journeySnapshot.activationMethodConfirmed : z8;
        boolean z19 = z11;
        boolean z20 = (i3 & 16384) != 0 ? journeySnapshot.activationTabUserSelected : z9;
        boolean z21 = (i3 & 32768) != 0 ? journeySnapshot.requestConfirmation : z10;
        Journey journey2 = (i3 & 65536) != 0 ? journeySnapshot.activeStep : journey;
        String str14 = (i3 & 131072) != 0 ? journeySnapshot.scopeChoiceKey : str4;
        String str15 = (i3 & 262144) != 0 ? journeySnapshot.scopeSourceIdentity : str5;
        String str16 = (i3 & 524288) != 0 ? journeySnapshot.scopeSessionId : str6;
        String str17 = (i3 & 1048576) != 0 ? journeySnapshot.scopeProfileHash : str7;
        String str18 = (i3 & 2097152) != 0 ? journeySnapshot.scopeProfileId : str8;
        String str19 = (i3 & 4194304) != 0 ? journeySnapshot.scopeKeepRefusalKey : str9;
        String str20 = (i3 & 8388608) != 0 ? journeySnapshot.scopeRequestId : str10;
        journeySnapshot.getClass();
        journey2.getClass();
        str14.getClass();
        str16.getClass();
        str17.getClass();
        str18.getClass();
        return new JourneySnapshot(z19, z12, z13, z14, str11, z15, i4, z16, customerGoal2, str12, str13, z17, i5, z18, z20, z21, journey2, str14, str15, str16, str17, str18, str19, str20);
    }

    public final int effectivePaymentTab(WorkflowState workflowState) {
        if (workflowState.getRequestOnly()) {
            return 1;
        }
        return UnsignedKt.coerceIn(this.activationTab, 0, 1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JourneySnapshot)) {
            return false;
        }
        JourneySnapshot journeySnapshot = (JourneySnapshot) obj;
        return this.chose == journeySnapshot.chose && this.choosing == journeySnapshot.choosing && this.basicAccepted == journeySnapshot.basicAccepted && this.connectForChoice == journeySnapshot.connectForChoice && Intrinsics.areEqual(this.connectForToolName, journeySnapshot.connectForToolName) && this.orderInitAttempted == journeySnapshot.orderInitAttempted && this.orderInitRetryCount == journeySnapshot.orderInitRetryCount && this.backupConfirmed == journeySnapshot.backupConfirmed && this.selectedGoal == journeySnapshot.selectedGoal && Intrinsics.areEqual(this.pickedProfileHash, journeySnapshot.pickedProfileHash) && Intrinsics.areEqual(this.choiceToConfirm, journeySnapshot.choiceToConfirm) && this.advancedOptions == journeySnapshot.advancedOptions && this.activationTab == journeySnapshot.activationTab && this.activationMethodConfirmed == journeySnapshot.activationMethodConfirmed && this.activationTabUserSelected == journeySnapshot.activationTabUserSelected && this.requestConfirmation == journeySnapshot.requestConfirmation && this.activeStep == journeySnapshot.activeStep && this.scopeChoiceKey.equals(journeySnapshot.scopeChoiceKey) && this.scopeSourceIdentity.equals(journeySnapshot.scopeSourceIdentity) && this.scopeSessionId.equals(journeySnapshot.scopeSessionId) && this.scopeProfileHash.equals(journeySnapshot.scopeProfileHash) && this.scopeProfileId.equals(journeySnapshot.scopeProfileId) && this.scopeKeepRefusalKey.equals(journeySnapshot.scopeKeepRefusalKey) && this.scopeRequestId.equals(journeySnapshot.scopeRequestId);
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.chose) * 31, 31, this.choosing), 31, this.basicAccepted), 31, this.connectForChoice);
        String str = this.connectForToolName;
        int iM2 = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.orderInitRetryCount, ObjectListKt$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.orderInitAttempted), 31), 31, this.backupConfirmed);
        CustomerGoal customerGoal = this.selectedGoal;
        int iHashCode = (iM2 + (customerGoal == null ? 0 : customerGoal.hashCode())) * 31;
        String str2 = this.pickedProfileHash;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.choiceToConfirm;
        return this.scopeRequestId.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.activeStep.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.activationTab, ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.advancedOptions), 31), 31, this.activationMethodConfirmed), 31, this.activationTabUserSelected), 31, this.requestConfirmation)) * 31, 31, this.scopeChoiceKey), 31, this.scopeSourceIdentity), 31, this.scopeSessionId), 31, this.scopeProfileHash), 31, this.scopeProfileId), 31, this.scopeKeepRefusalKey);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JourneySnapshot(chose=");
        sb.append(this.chose);
        sb.append(", choosing=");
        sb.append(this.choosing);
        sb.append(", basicAccepted=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.basicAccepted, ", connectForChoice=", this.connectForChoice, ", connectForToolName=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.connectForToolName, ", orderInitAttempted=", this.orderInitAttempted, ", orderInitRetryCount=");
        sb.append(this.orderInitRetryCount);
        sb.append(", backupConfirmed=");
        sb.append(this.backupConfirmed);
        sb.append(", selectedGoal=");
        sb.append(this.selectedGoal);
        sb.append(", pickedProfileHash=");
        sb.append(this.pickedProfileHash);
        sb.append(", choiceToConfirm=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.choiceToConfirm, ", advancedOptions=", this.advancedOptions, ", activationTab=");
        sb.append(this.activationTab);
        sb.append(", activationMethodConfirmed=");
        sb.append(this.activationMethodConfirmed);
        sb.append(", activationTabUserSelected=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.activationTabUserSelected, ", requestConfirmation=", this.requestConfirmation, ", activeStep=");
        sb.append(this.activeStep);
        sb.append(", scopeChoiceKey=");
        sb.append(this.scopeChoiceKey);
        sb.append(", scopeSourceIdentity=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.scopeSourceIdentity, ", scopeSessionId=", this.scopeSessionId, ", scopeProfileHash=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.scopeProfileHash, ", scopeProfileId=", this.scopeProfileId, ", scopeKeepRefusalKey=");
        sb.append(this.scopeKeepRefusalKey);
        sb.append(", scopeRequestId=");
        sb.append(this.scopeRequestId);
        sb.append(")");
        return sb.toString();
    }
}
