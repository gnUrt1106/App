package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class GeneratedDeviceIdentity {
    public final boolean acceptsGlobalModelOnCnHardware;
    public final boolean allowUnlockedBootAlways;
    public final boolean allowUnlockedBootOemOrSuperSync;
    public final LinkedHashSet allowedCnFpProducts;
    public final LinkedHashSet allowedGlobalFpProducts;
    public final String brand;
    public final List canonicalProjectIds;
    public final LinkedHashSet cnFpProducts;
    public final Set cnHwVersionAliases;
    public final Set cnKernelSeedProducts;
    public final Set cnModelCodes;
    public final List cnSharedBaseOverrides;
    public final Set cnSystemProductModels;
    public final String deviceId;
    public final Set globalHwVersionAliases;
    public final Set globalModelCodes;
    public final List globalSharedBaseOverrides;
    public final Set globalSystemProductModels;
    public final String label;
    public final Set manifestAliasPeers;
    public final String oem;
    public final String otaOverlayParts;
    public final String primaryCnProjectId;
    public final LinkedHashSet primaryGlobalFpProducts;
    public final String primaryGlobalProjectId;
    public final Map projectLabels;
    public final LinkedHashSet projectLookupAliases;
    public final boolean requireNonBlankModelOnPrimaryCnMa;
    public final Set satelliteModelCodes;
    public final Set sharedGlobalBaseFpProducts;
    public final String socFamily;
    public final String unlockedSimLockSourcePrefix;
    public final String unlockedSimLockTargetPrefix;

    public GeneratedDeviceIdentity(String str, String str2, String str3, String str4, String str5, Map map, List list, String str6, String str7, LinkedHashSet linkedHashSet, Set set, Set set2, Set set3, Set set4, Set set5, Set set6, Set set7, boolean z, boolean z2, LinkedHashSet linkedHashSet2, LinkedHashSet linkedHashSet3, Set set8, LinkedHashSet linkedHashSet4, LinkedHashSet linkedHashSet5, Set set9, Set set10, List list2, List list3, String str8, boolean z3, boolean z4, String str9, String str10) {
        this.deviceId = str;
        this.oem = str2;
        this.brand = str3;
        this.label = str4;
        this.socFamily = str5;
        this.projectLabels = map;
        this.canonicalProjectIds = list;
        this.primaryCnProjectId = str6;
        this.primaryGlobalProjectId = str7;
        this.projectLookupAliases = linkedHashSet;
        this.cnHwVersionAliases = set;
        this.globalHwVersionAliases = set2;
        this.cnSystemProductModels = set3;
        this.globalSystemProductModels = set4;
        this.cnModelCodes = set5;
        this.globalModelCodes = set6;
        this.satelliteModelCodes = set7;
        this.acceptsGlobalModelOnCnHardware = z;
        this.requireNonBlankModelOnPrimaryCnMa = z2;
        this.cnFpProducts = linkedHashSet2;
        this.allowedCnFpProducts = linkedHashSet3;
        this.cnKernelSeedProducts = set8;
        this.primaryGlobalFpProducts = linkedHashSet4;
        this.allowedGlobalFpProducts = linkedHashSet5;
        this.sharedGlobalBaseFpProducts = set9;
        this.manifestAliasPeers = set10;
        this.cnSharedBaseOverrides = list2;
        this.globalSharedBaseOverrides = list3;
        this.otaOverlayParts = str8;
        this.allowUnlockedBootAlways = z3;
        this.allowUnlockedBootOemOrSuperSync = z4;
        this.unlockedSimLockSourcePrefix = str9;
        this.unlockedSimLockTargetPrefix = str10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GeneratedDeviceIdentity)) {
            return false;
        }
        GeneratedDeviceIdentity generatedDeviceIdentity = (GeneratedDeviceIdentity) obj;
        return this.deviceId.equals(generatedDeviceIdentity.deviceId) && this.oem.equals(generatedDeviceIdentity.oem) && this.brand.equals(generatedDeviceIdentity.brand) && this.label.equals(generatedDeviceIdentity.label) && this.socFamily.equals(generatedDeviceIdentity.socFamily) && this.projectLabels.equals(generatedDeviceIdentity.projectLabels) && this.canonicalProjectIds.equals(generatedDeviceIdentity.canonicalProjectIds) && this.primaryCnProjectId.equals(generatedDeviceIdentity.primaryCnProjectId) && this.primaryGlobalProjectId.equals(generatedDeviceIdentity.primaryGlobalProjectId) && this.projectLookupAliases.equals(generatedDeviceIdentity.projectLookupAliases) && this.cnHwVersionAliases.equals(generatedDeviceIdentity.cnHwVersionAliases) && this.globalHwVersionAliases.equals(generatedDeviceIdentity.globalHwVersionAliases) && this.cnSystemProductModels.equals(generatedDeviceIdentity.cnSystemProductModels) && this.globalSystemProductModels.equals(generatedDeviceIdentity.globalSystemProductModels) && this.cnModelCodes.equals(generatedDeviceIdentity.cnModelCodes) && this.globalModelCodes.equals(generatedDeviceIdentity.globalModelCodes) && this.satelliteModelCodes.equals(generatedDeviceIdentity.satelliteModelCodes) && this.acceptsGlobalModelOnCnHardware == generatedDeviceIdentity.acceptsGlobalModelOnCnHardware && this.requireNonBlankModelOnPrimaryCnMa == generatedDeviceIdentity.requireNonBlankModelOnPrimaryCnMa && this.cnFpProducts.equals(generatedDeviceIdentity.cnFpProducts) && this.allowedCnFpProducts.equals(generatedDeviceIdentity.allowedCnFpProducts) && this.cnKernelSeedProducts.equals(generatedDeviceIdentity.cnKernelSeedProducts) && this.primaryGlobalFpProducts.equals(generatedDeviceIdentity.primaryGlobalFpProducts) && this.allowedGlobalFpProducts.equals(generatedDeviceIdentity.allowedGlobalFpProducts) && this.sharedGlobalBaseFpProducts.equals(generatedDeviceIdentity.sharedGlobalBaseFpProducts) && this.manifestAliasPeers.equals(generatedDeviceIdentity.manifestAliasPeers) && this.cnSharedBaseOverrides.equals(generatedDeviceIdentity.cnSharedBaseOverrides) && this.globalSharedBaseOverrides.equals(generatedDeviceIdentity.globalSharedBaseOverrides) && this.otaOverlayParts.equals(generatedDeviceIdentity.otaOverlayParts) && this.allowUnlockedBootAlways == generatedDeviceIdentity.allowUnlockedBootAlways && this.allowUnlockedBootOemOrSuperSync == generatedDeviceIdentity.allowUnlockedBootOemOrSuperSync && this.unlockedSimLockSourcePrefix.equals(generatedDeviceIdentity.unlockedSimLockSourcePrefix) && this.unlockedSimLockTargetPrefix.equals(generatedDeviceIdentity.unlockedSimLockTargetPrefix);
    }

    public final int hashCode() {
        return this.unlockedSimLockTargetPrefix.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.globalSharedBaseOverrides, ObjectListKt$$ExternalSyntheticOutline0.m(this.cnSharedBaseOverrides, (this.manifestAliasPeers.hashCode() + ((this.sharedGlobalBaseFpProducts.hashCode() + ((this.allowedGlobalFpProducts.hashCode() + ((this.primaryGlobalFpProducts.hashCode() + ((this.cnKernelSeedProducts.hashCode() + ((this.allowedCnFpProducts.hashCode() + ((this.cnFpProducts.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.satelliteModelCodes.hashCode() + ((this.globalModelCodes.hashCode() + ((this.cnModelCodes.hashCode() + ((this.globalSystemProductModels.hashCode() + ((this.cnSystemProductModels.hashCode() + ((this.globalHwVersionAliases.hashCode() + ((this.cnHwVersionAliases.hashCode() + ((this.projectLookupAliases.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.canonicalProjectIds, (this.projectLabels.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.deviceId.hashCode() * 31, 31, this.oem), 31, this.brand), 31, this.label), 31, this.socFamily)) * 31, 31), 31, this.primaryCnProjectId), 31, this.primaryGlobalProjectId)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.acceptsGlobalModelOnCnHardware), 31, this.requireNonBlankModelOnPrimaryCnMa)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31), 31), 31, this.otaOverlayParts), 31, this.allowUnlockedBootAlways), 31, this.allowUnlockedBootOemOrSuperSync), 31, this.unlockedSimLockSourcePrefix);
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("GeneratedDeviceIdentity(deviceId=", this.deviceId, ", oem=", this.oem, ", brand=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.brand, ", label=", this.label, ", socFamily=");
        sbM3m.append(this.socFamily);
        sbM3m.append(", projectLabels=");
        sbM3m.append(this.projectLabels);
        sbM3m.append(", canonicalProjectIds=");
        sbM3m.append(this.canonicalProjectIds);
        sbM3m.append(", primaryCnProjectId=");
        sbM3m.append(this.primaryCnProjectId);
        sbM3m.append(", primaryGlobalProjectId=");
        sbM3m.append(this.primaryGlobalProjectId);
        sbM3m.append(", projectLookupAliases=");
        sbM3m.append(this.projectLookupAliases);
        sbM3m.append(", cnHwVersionAliases=");
        sbM3m.append(this.cnHwVersionAliases);
        sbM3m.append(", globalHwVersionAliases=");
        sbM3m.append(this.globalHwVersionAliases);
        sbM3m.append(", cnSystemProductModels=");
        sbM3m.append(this.cnSystemProductModels);
        sbM3m.append(", globalSystemProductModels=");
        sbM3m.append(this.globalSystemProductModels);
        sbM3m.append(", cnModelCodes=");
        sbM3m.append(this.cnModelCodes);
        sbM3m.append(", globalModelCodes=");
        sbM3m.append(this.globalModelCodes);
        sbM3m.append(", satelliteModelCodes=");
        sbM3m.append(this.satelliteModelCodes);
        sbM3m.append(", acceptsGlobalModelOnCnHardware=");
        sbM3m.append(this.acceptsGlobalModelOnCnHardware);
        sbM3m.append(", requireNonBlankModelOnPrimaryCnMa=");
        sbM3m.append(this.requireNonBlankModelOnPrimaryCnMa);
        sbM3m.append(", cnFpProducts=");
        sbM3m.append(this.cnFpProducts);
        sbM3m.append(", allowedCnFpProducts=");
        sbM3m.append(this.allowedCnFpProducts);
        sbM3m.append(", cnKernelSeedProducts=");
        sbM3m.append(this.cnKernelSeedProducts);
        sbM3m.append(", primaryGlobalFpProducts=");
        sbM3m.append(this.primaryGlobalFpProducts);
        sbM3m.append(", allowedGlobalFpProducts=");
        sbM3m.append(this.allowedGlobalFpProducts);
        sbM3m.append(", sharedGlobalBaseFpProducts=");
        sbM3m.append(this.sharedGlobalBaseFpProducts);
        sbM3m.append(", manifestAliasPeers=");
        sbM3m.append(this.manifestAliasPeers);
        sbM3m.append(", cnSharedBaseOverrides=");
        sbM3m.append(this.cnSharedBaseOverrides);
        sbM3m.append(", globalSharedBaseOverrides=");
        sbM3m.append(this.globalSharedBaseOverrides);
        sbM3m.append(", otaOverlayParts=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.otaOverlayParts, ", allowUnlockedBootAlways=", this.allowUnlockedBootAlways, ", allowUnlockedBootOemOrSuperSync=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.allowUnlockedBootOemOrSuperSync, ", unlockedSimLockSourcePrefix=", this.unlockedSimLockSourcePrefix, ", unlockedSimLockTargetPrefix=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.unlockedSimLockTargetPrefix, ")");
    }
}
