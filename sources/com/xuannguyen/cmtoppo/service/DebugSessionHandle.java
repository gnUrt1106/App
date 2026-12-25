package com.xuannguyen.cmtoppo.service;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class DebugSessionHandle {
    public final String bridgeSlug;
    public final String code;
    public final String flowId;
    public final String id;
    public final String resumeToken;
    public static final Regex HEX64 = new Regex("^[a-f0-9]{64}$");
    public static final Regex HEX48 = new Regex("^[a-f0-9]{48}$");
    public static final Regex HEX32 = new Regex("^[a-f0-9]{32}$");

    public DebugSessionHandle(String str, String str2, String str3, String str4, String str5) {
        str5.getClass();
        this.id = str;
        this.code = str2;
        this.bridgeSlug = str3;
        this.resumeToken = str4;
        this.flowId = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DebugSessionHandle)) {
            return false;
        }
        DebugSessionHandle debugSessionHandle = (DebugSessionHandle) obj;
        return this.id.equals(debugSessionHandle.id) && this.code.equals(debugSessionHandle.code) && this.bridgeSlug.equals(debugSessionHandle.bridgeSlug) && this.resumeToken.equals(debugSessionHandle.resumeToken) && Intrinsics.areEqual(this.flowId, debugSessionHandle.flowId);
    }

    public final int hashCode() {
        return this.flowId.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.code), 31, this.bridgeSlug), 31, this.resumeToken);
    }

    public final JSONObject toJson() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("id", this.id).put("code", this.code).put("bridgeSlug", this.bridgeSlug).put("resumeToken", this.resumeToken).put("flowId", this.flowId);
        jSONObjectPut.getClass();
        return jSONObjectPut;
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("DebugSessionHandle(id=", this.id, ", code=", this.code, ", bridgeSlug=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.bridgeSlug, ", resumeToken=", this.resumeToken, ", flowId=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.flowId, ")");
    }
}
