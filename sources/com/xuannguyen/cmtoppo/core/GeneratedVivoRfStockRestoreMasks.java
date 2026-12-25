package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class GeneratedVivoRfStockRestoreMasks {
    public final String lte;
    public final String nrEndc;
    public final String nrSa;

    public GeneratedVivoRfStockRestoreMasks(String str, String str2, String str3) {
        this.lte = str;
        this.nrSa = str2;
        this.nrEndc = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GeneratedVivoRfStockRestoreMasks)) {
            return false;
        }
        GeneratedVivoRfStockRestoreMasks generatedVivoRfStockRestoreMasks = (GeneratedVivoRfStockRestoreMasks) obj;
        return this.lte.equals(generatedVivoRfStockRestoreMasks.lte) && this.nrSa.equals(generatedVivoRfStockRestoreMasks.nrSa) && this.nrEndc.equals(generatedVivoRfStockRestoreMasks.nrEndc);
    }

    public final int hashCode() {
        return this.nrEndc.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(-612239585, 31, this.lte), 31, this.nrSa);
    }

    public final String toString() {
        return ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m3m("GeneratedVivoRfStockRestoreMasks(gsm=0000009a, umts=0000009b, lte=", this.lte, ", nrSa=", this.nrSa, ", nrEndc="), this.nrEndc, ")");
    }
}
