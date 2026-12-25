package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoMarketOption {
    public boolean advanced;
    public String code;
    public String labelEn;
    public String labelVi;
    public String targetOem;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoMarketOption)) {
            return false;
        }
        VivoMarketOption vivoMarketOption = (VivoMarketOption) obj;
        return this.code.equals(vivoMarketOption.code) && this.targetOem.equals(vivoMarketOption.targetOem) && this.labelVi.equals(vivoMarketOption.labelVi) && this.labelEn.equals(vivoMarketOption.labelEn) && this.advanced == vivoMarketOption.advanced;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.advanced) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.code.hashCode() * 31, 31, this.targetOem), 31, this.labelVi), 31, this.labelEn);
    }

    public final String toString() {
        String str = this.code;
        String str2 = this.targetOem;
        String str3 = this.labelVi;
        String str4 = this.labelEn;
        boolean z = this.advanced;
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("VivoMarketOption(code=", str, ", targetOem=", str2, ", labelVi=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, str3, ", labelEn=", str4, ", advanced=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, z, ")");
    }
}
