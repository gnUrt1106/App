package com.xuannguyen.cmtoppo.core;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class KeepCompletion$PrebootFinalization {
    public final JSONObject display;
    public final JSONObject ota;

    public KeepCompletion$PrebootFinalization(JSONObject jSONObject, JSONObject jSONObject2) {
        this.display = jSONObject;
        this.ota = jSONObject2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeepCompletion$PrebootFinalization)) {
            return false;
        }
        KeepCompletion$PrebootFinalization keepCompletion$PrebootFinalization = (KeepCompletion$PrebootFinalization) obj;
        return Intrinsics.areEqual(this.display, keepCompletion$PrebootFinalization.display) && Intrinsics.areEqual(this.ota, keepCompletion$PrebootFinalization.ota);
    }

    public final int hashCode() {
        JSONObject jSONObject = this.display;
        int iHashCode = (jSONObject == null ? 0 : jSONObject.hashCode()) * 31;
        JSONObject jSONObject2 = this.ota;
        return iHashCode + (jSONObject2 != null ? jSONObject2.hashCode() : 0);
    }

    public final String toString() {
        return "PrebootFinalization(display=" + this.display + ", ota=" + this.ota + ")";
    }
}
