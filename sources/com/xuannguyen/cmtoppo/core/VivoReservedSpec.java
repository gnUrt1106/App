package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.Iterator;
import java.util.List;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoReservedSpec {
    public final boolean allowAllZeroOem;
    public final String expectedPrefix;
    public final List expectedPrefixes;
    public final int oemOffset;
    public final int verifySize;

    public VivoReservedSpec(int i, int i2, String str, List list, boolean z) {
        this.oemOffset = i;
        this.verifySize = i2;
        this.expectedPrefix = str;
        this.expectedPrefixes = list;
        this.allowAllZeroOem = z;
        if (i < 0 || i2 < 64 || str.length() <= 0 || str.length() > i2) {
            Util$$ExternalSyntheticLambda2.m("vivo_reserved_spec_invalid");
            throw null;
        }
        if (!list.isEmpty()) {
            if (list.isEmpty()) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (str2.length() <= 0 || str2.length() > this.verifySize) {
                }
            }
            return;
        }
        Util$$ExternalSyntheticLambda2.m("vivo_reserved_spec_invalid");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoReservedSpec)) {
            return false;
        }
        VivoReservedSpec vivoReservedSpec = (VivoReservedSpec) obj;
        return this.oemOffset == vivoReservedSpec.oemOffset && this.verifySize == vivoReservedSpec.verifySize && this.expectedPrefix.equals(vivoReservedSpec.expectedPrefix) && this.expectedPrefixes.equals(vivoReservedSpec.expectedPrefixes) && this.allowAllZeroOem == vivoReservedSpec.allowAllZeroOem;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.allowAllZeroOem) + ObjectListKt$$ExternalSyntheticOutline0.m(this.expectedPrefixes, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.verifySize, Integer.hashCode(this.oemOffset) * 31, 31), 31, this.expectedPrefix), 31);
    }

    public final String toString() {
        StringBuilder sbM = ObjectListKt$$ExternalSyntheticOutline0.m("VivoReservedSpec(oemOffset=", this.oemOffset, ", verifySize=", this.verifySize, ", expectedPrefix=");
        sbM.append(this.expectedPrefix);
        sbM.append(", expectedPrefixes=");
        sbM.append(this.expectedPrefixes);
        sbM.append(", allowAllZeroOem=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sbM, this.allowAllZeroOem, ")");
    }
}
