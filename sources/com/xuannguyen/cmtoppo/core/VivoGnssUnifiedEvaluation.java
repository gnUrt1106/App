package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoGnssUnifiedEvaluation {
    public VivoGnssDeepCapability capability;
    public boolean deepActive;
    public boolean deepV3UpgradeAvailable;
    public VivoGnssUnifiedStatus status;
    public boolean tier1Active;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoGnssUnifiedEvaluation)) {
            return false;
        }
        VivoGnssUnifiedEvaluation vivoGnssUnifiedEvaluation = (VivoGnssUnifiedEvaluation) obj;
        return this.capability == vivoGnssUnifiedEvaluation.capability && this.tier1Active == vivoGnssUnifiedEvaluation.tier1Active && this.deepActive == vivoGnssUnifiedEvaluation.deepActive && this.status == vivoGnssUnifiedEvaluation.status && this.deepV3UpgradeAvailable == vivoGnssUnifiedEvaluation.deepV3UpgradeAvailable;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.deepV3UpgradeAvailable) + ((this.status.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.capability.hashCode() * 31, 31, this.tier1Active), 31, this.deepActive)) * 31);
    }

    public final String toString() {
        VivoGnssDeepCapability vivoGnssDeepCapability = this.capability;
        boolean z = this.tier1Active;
        boolean z2 = this.deepActive;
        VivoGnssUnifiedStatus vivoGnssUnifiedStatus = this.status;
        boolean z3 = this.deepV3UpgradeAvailable;
        StringBuilder sb = new StringBuilder("VivoGnssUnifiedEvaluation(capability=");
        sb.append(vivoGnssDeepCapability);
        sb.append(", tier1Active=");
        sb.append(z);
        sb.append(", deepActive=");
        sb.append(z2);
        sb.append(", status=");
        sb.append(vivoGnssUnifiedStatus);
        sb.append(", deepV3UpgradeAvailable=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sb, z3, ")");
    }
}
