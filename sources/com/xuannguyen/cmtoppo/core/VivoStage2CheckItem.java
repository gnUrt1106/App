package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoStage2CheckItem {
    public final String id;
    public final String observed;
    public final boolean ok;

    public VivoStage2CheckItem(String str, boolean z, String str2) {
        str2.getClass();
        this.id = str;
        this.ok = z;
        this.observed = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoStage2CheckItem)) {
            return false;
        }
        VivoStage2CheckItem vivoStage2CheckItem = (VivoStage2CheckItem) obj;
        return this.id.equals(vivoStage2CheckItem.id) && this.ok == vivoStage2CheckItem.ok && Intrinsics.areEqual(this.observed, vivoStage2CheckItem.observed);
    }

    public final int hashCode() {
        return this.observed.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.ok);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VivoStage2CheckItem(id=");
        sb.append(this.id);
        sb.append(", ok=");
        sb.append(this.ok);
        sb.append(", observed=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.observed, ")");
    }
}
