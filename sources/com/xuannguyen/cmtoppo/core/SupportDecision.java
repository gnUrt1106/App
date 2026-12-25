package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class SupportDecision {
    public String action;
    public ArrayList checks;
    public String code;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportDecision)) {
            return false;
        }
        SupportDecision supportDecision = (SupportDecision) obj;
        return this.code.equals(supportDecision.code) && this.action.equals(supportDecision.action) && this.checks.equals(supportDecision.checks);
    }

    public final int hashCode() {
        return this.checks.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.code.hashCode() * 31, 31, this.action);
    }

    public final String toString() {
        String str = this.code;
        String str2 = this.action;
        ArrayList arrayList = this.checks;
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("SupportDecision(code=", str, ", action=", str2, ", checks=");
        sbM3m.append(arrayList);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
