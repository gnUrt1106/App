package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ProfileRegistration {
    public final String channel;
    public final String deviceId;
    public final String flow;
    public final String hiddenBy;
    public final String name;
    public final boolean optionalSourceOki;
    public final boolean preferred;
    public final boolean requireKernelForSelection;
    public final int selectionTitleResource;
    public final boolean sortLast;
    public final int titleResource;

    public ProfileRegistration(String str, String str2, String str3, String str4, int i, int i2, boolean z, boolean z2, String str5, boolean z3, boolean z4) {
        this.name = str;
        this.deviceId = str2;
        this.flow = str3;
        this.channel = str4;
        this.titleResource = i;
        this.selectionTitleResource = i2;
        this.preferred = z;
        this.sortLast = z2;
        this.hiddenBy = str5;
        this.requireKernelForSelection = z3;
        this.optionalSourceOki = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileRegistration)) {
            return false;
        }
        ProfileRegistration profileRegistration = (ProfileRegistration) obj;
        return this.name.equals(profileRegistration.name) && this.deviceId.equals(profileRegistration.deviceId) && this.flow.equals(profileRegistration.flow) && this.channel.equals(profileRegistration.channel) && this.titleResource == profileRegistration.titleResource && this.selectionTitleResource == profileRegistration.selectionTitleResource && this.preferred == profileRegistration.preferred && this.sortLast == profileRegistration.sortLast && this.hiddenBy.equals(profileRegistration.hiddenBy) && this.requireKernelForSelection == profileRegistration.requireKernelForSelection && this.optionalSourceOki == profileRegistration.optionalSourceOki;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.optionalSourceOki) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.selectionTitleResource, ObjectListKt$$ExternalSyntheticOutline0.m(this.titleResource, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.deviceId), 31, this.flow), 31, this.channel), 31), 31), 31, this.preferred), 31, this.sortLast), 31, this.hiddenBy), 31, this.requireKernelForSelection);
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("ProfileRegistration(name=", this.name, ", deviceId=", this.deviceId, ", flow=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.flow, ", channel=", this.channel, ", titleResource=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.titleResource, ", selectionTitleResource=", this.selectionTitleResource, ", preferred=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.preferred, ", sortLast=", this.sortLast, ", hiddenBy=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.hiddenBy, ", requireKernelForSelection=", this.requireKernelForSelection, ", optionalSourceOki=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.optionalSourceOki, ")");
    }
}
