package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.LinkedHashMap;
import java.util.List;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.conscrypt.PSKKeyManager;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class GeneratedVivoModelPolicy {
    public final boolean calibrat19Required;
    public final String calibratMode;
    public final List cnModels;
    public final String cnOemPrefixPattern;
    public final LinkedHashMap cnTargetMarkets;
    public final String cnTargetOemPattern;
    public final String defaultMarket;
    public final String deviceId;
    public final List globalModels;
    public final List globalW20SourcePrefixes;
    public final String label;
    public final String minCnOtaVersion;
    public final List productPrefixes;
    public final List projectIds;
    public final List rejectedTargetOemPrefixes;
    public final String reservedExpectedPrefix;
    public final String socFamily;
    public final LinkedHashMap targetMarkets;
    public final String targetOemPattern;

    public GeneratedVivoModelPolicy(String str, String str2, String str3, String str4, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, List list, List list2, List list3, List list4, List list5, List list6, String str5, String str6, String str7, String str8, String str9, boolean z, String str10) {
        this.deviceId = str;
        this.label = str2;
        this.socFamily = str3;
        this.defaultMarket = str4;
        this.targetMarkets = linkedHashMap;
        this.cnTargetMarkets = linkedHashMap2;
        this.rejectedTargetOemPrefixes = list;
        this.globalW20SourcePrefixes = list2;
        this.productPrefixes = list3;
        this.cnModels = list4;
        this.globalModels = list5;
        this.projectIds = list6;
        this.reservedExpectedPrefix = str5;
        this.targetOemPattern = str6;
        this.cnTargetOemPattern = str7;
        this.cnOemPrefixPattern = str8;
        this.minCnOtaVersion = str9;
        this.calibrat19Required = z;
        this.calibratMode = str10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GeneratedVivoModelPolicy)) {
            return false;
        }
        GeneratedVivoModelPolicy generatedVivoModelPolicy = (GeneratedVivoModelPolicy) obj;
        return this.deviceId.equals(generatedVivoModelPolicy.deviceId) && this.label.equals(generatedVivoModelPolicy.label) && this.socFamily.equals(generatedVivoModelPolicy.socFamily) && this.defaultMarket.equals(generatedVivoModelPolicy.defaultMarket) && this.targetMarkets.equals(generatedVivoModelPolicy.targetMarkets) && this.cnTargetMarkets.equals(generatedVivoModelPolicy.cnTargetMarkets) && this.rejectedTargetOemPrefixes.equals(generatedVivoModelPolicy.rejectedTargetOemPrefixes) && this.globalW20SourcePrefixes.equals(generatedVivoModelPolicy.globalW20SourcePrefixes) && this.productPrefixes.equals(generatedVivoModelPolicy.productPrefixes) && this.cnModels.equals(generatedVivoModelPolicy.cnModels) && this.globalModels.equals(generatedVivoModelPolicy.globalModels) && this.projectIds.equals(generatedVivoModelPolicy.projectIds) && this.reservedExpectedPrefix.equals(generatedVivoModelPolicy.reservedExpectedPrefix) && this.targetOemPattern.equals(generatedVivoModelPolicy.targetOemPattern) && this.cnTargetOemPattern.equals(generatedVivoModelPolicy.cnTargetOemPattern) && this.cnOemPrefixPattern.equals(generatedVivoModelPolicy.cnOemPrefixPattern) && this.minCnOtaVersion.equals(generatedVivoModelPolicy.minCnOtaVersion) && this.calibrat19Required == generatedVivoModelPolicy.calibrat19Required && this.calibratMode.equals(generatedVivoModelPolicy.calibratMode);
    }

    public final int hashCode() {
        return this.calibratMode.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(PSKKeyManager.MAX_KEY_LENGTH_BYTES, ObjectListKt$$ExternalSyntheticOutline0.m(64, ObjectListKt$$ExternalSyntheticOutline0.m(3935232, ObjectListKt$$ExternalSyntheticOutline0.m(this.projectIds, ObjectListKt$$ExternalSyntheticOutline0.m(this.globalModels, ObjectListKt$$ExternalSyntheticOutline0.m(this.cnModels, ObjectListKt$$ExternalSyntheticOutline0.m(this.productPrefixes, ObjectListKt$$ExternalSyntheticOutline0.m(this.globalW20SourcePrefixes, ObjectListKt$$ExternalSyntheticOutline0.m(this.rejectedTargetOemPrefixes, (this.cnTargetMarkets.hashCode() + ((this.targetMarkets.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.deviceId.hashCode() * 31, 31, this.label), 31, this.socFamily), 31, this.defaultMarket)) * 31)) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31, this.reservedExpectedPrefix), 31, this.targetOemPattern), 31, this.cnTargetOemPattern), 31, this.cnOemPrefixPattern), 31, this.minCnOtaVersion), 31, this.calibrat19Required);
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("GeneratedVivoModelPolicy(deviceId=", this.deviceId, ", label=", this.label, ", socFamily=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.socFamily, ", defaultMarket=", this.defaultMarket, ", targetMarkets=");
        sbM3m.append(this.targetMarkets);
        sbM3m.append(", cnTargetMarkets=");
        sbM3m.append(this.cnTargetMarkets);
        sbM3m.append(", rejectedTargetOemPrefixes=");
        sbM3m.append(this.rejectedTargetOemPrefixes);
        sbM3m.append(", globalW20SourcePrefixes=");
        sbM3m.append(this.globalW20SourcePrefixes);
        sbM3m.append(", productPrefixes=");
        sbM3m.append(this.productPrefixes);
        sbM3m.append(", cnModels=");
        sbM3m.append(this.cnModels);
        sbM3m.append(", globalModels=");
        sbM3m.append(this.globalModels);
        sbM3m.append(", projectIds=");
        sbM3m.append(this.projectIds);
        sbM3m.append(", reservedOemOffset=3935232, reservedOemSize=64, reservedVerifySize=256, reservedExpectedPrefix=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.reservedExpectedPrefix, ", targetOemPattern=", this.targetOemPattern, ", cnTargetOemPattern=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.cnTargetOemPattern, ", cnOemPrefixPattern=", this.cnOemPrefixPattern, ", minCnOtaVersion=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.minCnOtaVersion, ", calibrat19Required=", this.calibrat19Required, ", calibratMode=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.calibratMode, ")");
    }
}
