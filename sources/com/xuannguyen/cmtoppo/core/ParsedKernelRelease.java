package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ParsedKernelRelease {
    public Integer androidApi;
    public Integer androidGen;
    public String buildFamily;
    public Long buildNumber;
    public int major;
    public int minor;
    public int patch;

    public final int compareReleaseTo(ParsedKernelRelease parsedKernelRelease) {
        Integer num = this.androidGen;
        Integer num2 = this.androidApi;
        parsedKernelRelease.getClass();
        Integer num3 = parsedKernelRelease.androidGen;
        Integer num4 = parsedKernelRelease.androidApi;
        int i = this.major;
        int i2 = parsedKernelRelease.major;
        if (i != i2) {
            return Intrinsics.compare(i, i2);
        }
        int i3 = this.minor;
        int i4 = parsedKernelRelease.minor;
        if (i3 != i4) {
            return Intrinsics.compare(i3, i4);
        }
        int i5 = this.patch;
        int i6 = parsedKernelRelease.patch;
        if (i5 != i6) {
            return Intrinsics.compare(i5, i6);
        }
        if (num2 != null && num4 != null && !Intrinsics.areEqual(num2, num4)) {
            return Intrinsics.compare(num2.intValue(), num4.intValue());
        }
        if (num == null || num3 == null || Intrinsics.areEqual(num, num3)) {
            return 0;
        }
        return Intrinsics.compare(num.intValue(), num3.intValue());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParsedKernelRelease)) {
            return false;
        }
        ParsedKernelRelease parsedKernelRelease = (ParsedKernelRelease) obj;
        return this.major == parsedKernelRelease.major && this.minor == parsedKernelRelease.minor && this.patch == parsedKernelRelease.patch && Intrinsics.areEqual(this.androidApi, parsedKernelRelease.androidApi) && Intrinsics.areEqual(this.androidGen, parsedKernelRelease.androidGen) && Intrinsics.areEqual(this.buildFamily, parsedKernelRelease.buildFamily) && Intrinsics.areEqual(this.buildNumber, parsedKernelRelease.buildNumber);
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(this.patch, ObjectListKt$$ExternalSyntheticOutline0.m(this.minor, Integer.hashCode(this.major) * 31, 31), 31);
        Integer num = this.androidApi;
        int iHashCode = (iM + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.androidGen;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.buildFamily;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.buildNumber;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        int i = this.major;
        int i2 = this.minor;
        int i3 = this.patch;
        Integer num = this.androidApi;
        Integer num2 = this.androidGen;
        String str = this.buildFamily;
        Long l = this.buildNumber;
        StringBuilder sbM = ObjectListKt$$ExternalSyntheticOutline0.m("ParsedKernelRelease(major=", i, ", minor=", i2, ", patch=");
        sbM.append(i3);
        sbM.append(", androidApi=");
        sbM.append(num);
        sbM.append(", androidGen=");
        sbM.append(num2);
        sbM.append(", buildFamily=");
        sbM.append(str);
        sbM.append(", buildNumber=");
        sbM.append(l);
        sbM.append(")");
        return sbM.toString();
    }
}
