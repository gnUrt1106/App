package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class LedgerQuery {
    public final boolean allowLauncherRecovery;
    public final int bootCount;
    public final WorkerObservation bridgeObservation;
    public final boolean bridgeRetained;
    public final Boolean completedOverride;
    public final String currentSlot;
    public final JSONObject dormantSecondaryTrial;
    public final Boolean explicitRebooted;
    public final boolean gloArchive;
    public final String knownBootStamp;
    public final String localProcBootStamp;
    public final RomProfile profile;

    /* JADX WARN: Illegal instructions before constructor call */
    public LedgerQuery(RomProfile romProfile, String str, int i, String str2, String str3, WorkerObservation workerObservation, boolean z, Boolean bool, JSONObject jSONObject, int i2) {
        RomProfile romProfile2 = (i2 & 1) != 0 ? null : romProfile;
        String str4 = (i2 & 2) != 0 ? "" : str;
        int i3 = (i2 & 4) != 0 ? -1 : i;
        String str5 = (i2 & 8) != 0 ? "" : str2;
        String str6 = (i2 & 16) != 0 ? null : str3;
        WorkerObservation workerObservation2 = (i2 & 32) != 0 ? WorkerObservation.UNKNOWN : workerObservation;
        boolean z2 = (i2 & 64) != 0 ? false : z;
        Boolean bool2 = (i2 & 128) != 0 ? null : bool;
        JSONObject jSONObject2 = (i2 & 512) != 0 ? null : jSONObject;
        SimUpgrade simUpgrade = JobStore.Companion;
        this(romProfile2, str4, i3, str5, str6, workerObservation2, z2, bool2, null, jSONObject2, false, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LedgerQuery)) {
            return false;
        }
        LedgerQuery ledgerQuery = (LedgerQuery) obj;
        return Intrinsics.areEqual(this.profile, ledgerQuery.profile) && Intrinsics.areEqual(this.currentSlot, ledgerQuery.currentSlot) && this.bootCount == ledgerQuery.bootCount && Intrinsics.areEqual(this.knownBootStamp, ledgerQuery.knownBootStamp) && Intrinsics.areEqual(this.localProcBootStamp, ledgerQuery.localProcBootStamp) && this.bridgeObservation == ledgerQuery.bridgeObservation && this.bridgeRetained == ledgerQuery.bridgeRetained && Intrinsics.areEqual(this.completedOverride, ledgerQuery.completedOverride) && Intrinsics.areEqual(this.explicitRebooted, ledgerQuery.explicitRebooted) && Intrinsics.areEqual(this.dormantSecondaryTrial, ledgerQuery.dormantSecondaryTrial) && this.gloArchive == ledgerQuery.gloArchive && this.allowLauncherRecovery == ledgerQuery.allowLauncherRecovery;
    }

    public final int hashCode() {
        RomProfile romProfile = this.profile;
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.bootCount, ObjectListKt$$ExternalSyntheticOutline0.m((romProfile == null ? 0 : romProfile.hashCode()) * 31, 31, this.currentSlot), 31), 31, this.knownBootStamp);
        String str = this.localProcBootStamp;
        int iM2 = ObjectListKt$$ExternalSyntheticOutline0.m((this.bridgeObservation.hashCode() + ((iM + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31, this.bridgeRetained);
        Boolean bool = this.completedOverride;
        int iHashCode = (iM2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.explicitRebooted;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        JSONObject jSONObject = this.dormantSecondaryTrial;
        return Boolean.hashCode(this.allowLauncherRecovery) + ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode2 + (jSONObject != null ? jSONObject.hashCode() : 0)) * 31, 31, this.gloArchive);
    }

    public final String toString() {
        return "LedgerQuery(profile=" + this.profile + ", currentSlot=" + this.currentSlot + ", bootCount=" + this.bootCount + ", knownBootStamp=" + this.knownBootStamp + ", localProcBootStamp=" + this.localProcBootStamp + ", bridgeObservation=" + this.bridgeObservation + ", bridgeRetained=" + this.bridgeRetained + ", completedOverride=" + this.completedOverride + ", explicitRebooted=" + this.explicitRebooted + ", dormantSecondaryTrial=" + this.dormantSecondaryTrial + ", gloArchive=" + this.gloArchive + ", allowLauncherRecovery=" + this.allowLauncherRecovery + ")";
    }

    public LedgerQuery(RomProfile romProfile, String str, int i, String str2, String str3, WorkerObservation workerObservation, boolean z, Boolean bool, Boolean bool2, JSONObject jSONObject, boolean z2, boolean z3) {
        str.getClass();
        str2.getClass();
        workerObservation.getClass();
        this.profile = romProfile;
        this.currentSlot = str;
        this.bootCount = i;
        this.knownBootStamp = str2;
        this.localProcBootStamp = str3;
        this.bridgeObservation = workerObservation;
        this.bridgeRetained = z;
        this.completedOverride = bool;
        this.explicitRebooted = bool2;
        this.dormantSecondaryTrial = jSONObject;
        this.gloArchive = z2;
        this.allowLauncherRecovery = z3;
    }
}
