package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoSignedRfRecipeBundle {
    public String bom;
    public long expiresAt;
    public String recipeId;
    public byte[] signature;
    public String tier;
    public String wire;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoSignedRfRecipeBundle)) {
            return false;
        }
        VivoSignedRfRecipeBundle vivoSignedRfRecipeBundle = (VivoSignedRfRecipeBundle) obj;
        return this.recipeId.equals(vivoSignedRfRecipeBundle.recipeId) && this.tier.equals(vivoSignedRfRecipeBundle.tier) && this.bom.equals(vivoSignedRfRecipeBundle.bom) && this.wire.equals(vivoSignedRfRecipeBundle.wire) && this.signature.equals(vivoSignedRfRecipeBundle.signature) && this.expiresAt == vivoSignedRfRecipeBundle.expiresAt;
    }

    public final int hashCode() {
        return Long.hashCode(this.expiresAt) + ((Arrays.hashCode(this.signature) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.recipeId.hashCode() * 31, 31, this.tier), 31, this.bom), 31, this.wire)) * 31);
    }

    public final String toString() {
        String str = this.recipeId;
        String str2 = this.tier;
        String str3 = this.bom;
        String str4 = this.wire;
        String string = Arrays.toString(this.signature);
        long j = this.expiresAt;
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("VivoSignedRfRecipeBundle(recipeId=", str, ", tier=", str2, ", bom=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str3, ", wire=", str4, ", signature=");
        sbM3m.append(string);
        sbM3m.append(", expiresAt=");
        sbM3m.append(j);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
