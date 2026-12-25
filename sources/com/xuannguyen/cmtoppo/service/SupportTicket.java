package com.xuannguyen.cmtoppo.service;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class SupportTicket {
    public final String code;
    public final String id;
    public final boolean support;
    public final String token;

    public SupportTicket(String str, String str2, String str3, boolean z) {
        str3.getClass();
        this.id = str;
        this.code = str2;
        this.token = str3;
        this.support = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportTicket)) {
            return false;
        }
        SupportTicket supportTicket = (SupportTicket) obj;
        return this.id.equals(supportTicket.id) && this.code.equals(supportTicket.code) && Intrinsics.areEqual(this.token, supportTicket.token) && this.support == supportTicket.support;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.support) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.code), 31, this.token);
    }

    public final String toJson() {
        String string = new JSONObject().put("id", this.id).put("code", this.code).put("token", this.token).put("support", this.support).toString();
        string.getClass();
        return string;
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("SupportTicket(id=", this.id, ", code=", this.code, ", token=");
        sbM3m.append(this.token);
        sbM3m.append(", support=");
        sbM3m.append(this.support);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
