package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class GeneratedVivoSharedBaseRule {
    public final boolean applyToHardwareVersion;
    public final String peerDeviceId;
    public final LinkedHashSet peerModelCodes;
    public final List peerOemNamePrefixes;
    public final Set peerOtaOverlayParts;
    public final String peerProjectId;

    public GeneratedVivoSharedBaseRule(String str, String str2, LinkedHashSet linkedHashSet, Set set, List list, boolean z) {
        this.peerDeviceId = str;
        this.peerProjectId = str2;
        this.peerModelCodes = linkedHashSet;
        this.peerOtaOverlayParts = set;
        this.peerOemNamePrefixes = list;
        this.applyToHardwareVersion = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GeneratedVivoSharedBaseRule)) {
            return false;
        }
        GeneratedVivoSharedBaseRule generatedVivoSharedBaseRule = (GeneratedVivoSharedBaseRule) obj;
        return this.peerDeviceId.equals(generatedVivoSharedBaseRule.peerDeviceId) && this.peerProjectId.equals(generatedVivoSharedBaseRule.peerProjectId) && this.peerModelCodes.equals(generatedVivoSharedBaseRule.peerModelCodes) && this.peerOtaOverlayParts.equals(generatedVivoSharedBaseRule.peerOtaOverlayParts) && this.peerOemNamePrefixes.equals(generatedVivoSharedBaseRule.peerOemNamePrefixes) && this.applyToHardwareVersion == generatedVivoSharedBaseRule.applyToHardwareVersion;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.applyToHardwareVersion) + ObjectListKt$$ExternalSyntheticOutline0.m(this.peerOemNamePrefixes, (this.peerOtaOverlayParts.hashCode() + ((this.peerModelCodes.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.peerDeviceId.hashCode() * 31, 31, this.peerProjectId)) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("GeneratedVivoSharedBaseRule(peerDeviceId=", this.peerDeviceId, ", peerProjectId=", this.peerProjectId, ", peerModelCodes=");
        sbM3m.append(this.peerModelCodes);
        sbM3m.append(", peerOtaOverlayParts=");
        sbM3m.append(this.peerOtaOverlayParts);
        sbM3m.append(", peerOemNamePrefixes=");
        sbM3m.append(this.peerOemNamePrefixes);
        sbM3m.append(", applyToHardwareVersion=");
        sbM3m.append(this.applyToHardwareVersion);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
