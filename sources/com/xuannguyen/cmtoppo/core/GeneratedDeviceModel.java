package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class GeneratedDeviceModel {
    public final String brand;
    public final List cnModels;
    public final List globalModels;
    public final String id;
    public final String label;
    public final String oem;
    public final List profilePrefixes;
    public final List projectIds;
    public final String shortLabel;

    public GeneratedDeviceModel(String str, String str2, String str3, String str4, String str5, List list, List list2, List list3, List list4) {
        this.id = str;
        this.oem = str2;
        this.brand = str3;
        this.label = str4;
        this.shortLabel = str5;
        this.profilePrefixes = list;
        this.projectIds = list2;
        this.cnModels = list3;
        this.globalModels = list4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GeneratedDeviceModel)) {
            return false;
        }
        GeneratedDeviceModel generatedDeviceModel = (GeneratedDeviceModel) obj;
        return this.id.equals(generatedDeviceModel.id) && this.oem.equals(generatedDeviceModel.oem) && this.brand.equals(generatedDeviceModel.brand) && this.label.equals(generatedDeviceModel.label) && this.shortLabel.equals(generatedDeviceModel.shortLabel) && this.profilePrefixes.equals(generatedDeviceModel.profilePrefixes) && this.projectIds.equals(generatedDeviceModel.projectIds) && this.cnModels.equals(generatedDeviceModel.cnModels) && this.globalModels.equals(generatedDeviceModel.globalModels);
    }

    public final int hashCode() {
        return this.globalModels.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.cnModels, ObjectListKt$$ExternalSyntheticOutline0.m(this.projectIds, ObjectListKt$$ExternalSyntheticOutline0.m(this.profilePrefixes, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.oem), 31, this.brand), 31, this.label), 31, this.shortLabel), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("GeneratedDeviceModel(id=", this.id, ", oem=", this.oem, ", brand=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.brand, ", label=", this.label, ", shortLabel=");
        sbM3m.append(this.shortLabel);
        sbM3m.append(", profilePrefixes=");
        sbM3m.append(this.profilePrefixes);
        sbM3m.append(", projectIds=");
        sbM3m.append(this.projectIds);
        sbM3m.append(", cnModels=");
        sbM3m.append(this.cnModels);
        sbM3m.append(", globalModels=");
        sbM3m.append(this.globalModels);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
