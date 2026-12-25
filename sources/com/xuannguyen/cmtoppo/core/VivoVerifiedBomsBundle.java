package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.Arrays;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoVerifiedBomsBundle {
    public LinkedHashSet b28Models;
    public int count;
    public byte[] signature;
    public int version;
    public String wire;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoVerifiedBomsBundle)) {
            return false;
        }
        VivoVerifiedBomsBundle vivoVerifiedBomsBundle = (VivoVerifiedBomsBundle) obj;
        return this.version == vivoVerifiedBomsBundle.version && this.count == vivoVerifiedBomsBundle.count && this.b28Models.equals(vivoVerifiedBomsBundle.b28Models) && this.wire.equals(vivoVerifiedBomsBundle.wire) && this.signature.equals(vivoVerifiedBomsBundle.signature);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.signature) + ObjectListKt$$ExternalSyntheticOutline0.m((this.b28Models.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.count, Integer.hashCode(this.version) * 31, 31)) * 31, 31, this.wire);
    }

    public final String toString() {
        int i = this.version;
        int i2 = this.count;
        LinkedHashSet linkedHashSet = this.b28Models;
        String str = this.wire;
        String string = Arrays.toString(this.signature);
        StringBuilder sbM = ObjectListKt$$ExternalSyntheticOutline0.m("VivoVerifiedBomsBundle(version=", i, ", count=", i2, ", b28Models=");
        sbM.append(linkedHashSet);
        sbM.append(", wire=");
        sbM.append(str);
        sbM.append(", signature=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sbM, string, ")");
    }
}
