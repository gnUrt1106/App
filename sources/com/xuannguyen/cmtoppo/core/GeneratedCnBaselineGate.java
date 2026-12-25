package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class GeneratedCnBaselineGate {
    public final String deviceId;
    public final String fingerprintPrefix;
    public final String outdatedVersionMax;
    public final String outdatedVersionMin;
    public final String projectId;
    public final String requiredKernel;
    public final String requiredVersionMax;
    public final String requiredVersionMin;

    public GeneratedCnBaselineGate(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.deviceId = str;
        this.projectId = str2;
        this.fingerprintPrefix = str3;
        this.outdatedVersionMin = str4;
        this.outdatedVersionMax = str5;
        this.requiredVersionMin = str6;
        this.requiredVersionMax = str7;
        this.requiredKernel = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GeneratedCnBaselineGate)) {
            return false;
        }
        GeneratedCnBaselineGate generatedCnBaselineGate = (GeneratedCnBaselineGate) obj;
        return this.deviceId.equals(generatedCnBaselineGate.deviceId) && this.projectId.equals(generatedCnBaselineGate.projectId) && this.fingerprintPrefix.equals(generatedCnBaselineGate.fingerprintPrefix) && this.outdatedVersionMin.equals(generatedCnBaselineGate.outdatedVersionMin) && this.outdatedVersionMax.equals(generatedCnBaselineGate.outdatedVersionMax) && this.requiredVersionMin.equals(generatedCnBaselineGate.requiredVersionMin) && this.requiredVersionMax.equals(generatedCnBaselineGate.requiredVersionMax) && this.requiredKernel.equals(generatedCnBaselineGate.requiredKernel);
    }

    public final int hashCode() {
        return this.requiredKernel.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.deviceId.hashCode() * 31, 31, this.projectId), 31, this.fingerprintPrefix), 31, this.outdatedVersionMin), 31, this.outdatedVersionMax), 31, this.requiredVersionMin), 31, this.requiredVersionMax);
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("GeneratedCnBaselineGate(deviceId=", this.deviceId, ", projectId=", this.projectId, ", fingerprintPrefix=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.fingerprintPrefix, ", outdatedVersionMin=", this.outdatedVersionMin, ", outdatedVersionMax=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.outdatedVersionMax, ", requiredVersionMin=", this.requiredVersionMin, ", requiredVersionMax=");
        sbM3m.append(this.requiredVersionMax);
        sbM3m.append(", requiredKernel=");
        sbM3m.append(this.requiredKernel);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
