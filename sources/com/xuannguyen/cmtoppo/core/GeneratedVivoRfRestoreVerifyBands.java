package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class GeneratedVivoRfRestoreVerifyBands {
    public final List lte;
    public final List nrEndc;
    public final List nrSa;
    public final List umts;

    public GeneratedVivoRfRestoreVerifyBands(List list, List list2, List list3, List list4) {
        this.umts = list;
        this.lte = list2;
        this.nrSa = list3;
        this.nrEndc = list4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GeneratedVivoRfRestoreVerifyBands)) {
            return false;
        }
        GeneratedVivoRfRestoreVerifyBands generatedVivoRfRestoreVerifyBands = (GeneratedVivoRfRestoreVerifyBands) obj;
        return this.umts.equals(generatedVivoRfRestoreVerifyBands.umts) && this.lte.equals(generatedVivoRfRestoreVerifyBands.lte) && this.nrSa.equals(generatedVivoRfRestoreVerifyBands.nrSa) && this.nrEndc.equals(generatedVivoRfRestoreVerifyBands.nrEndc);
    }

    public final int hashCode() {
        return this.nrEndc.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.nrSa, ObjectListKt$$ExternalSyntheticOutline0.m(this.lte, this.umts.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "GeneratedVivoRfRestoreVerifyBands(umts=" + this.umts + ", lte=" + this.lte + ", nrSa=" + this.nrSa + ", nrEndc=" + this.nrEndc + ")";
    }
}
