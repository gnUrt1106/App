package com.xuannguyen.cmtoppo.service;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.Arrays;
import java.util.Map;
import kotlin.collections.EmptyMap;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class HttpRequest {
    public final byte[] body;
    public final int connectTimeoutMs;
    public final String contentType;
    public final Map headers;
    public final boolean isolateConnection;
    public final String method;
    public final int readTimeoutMs;
    public final String url;
    public final int writeTimeoutMs;

    public /* synthetic */ HttpRequest(String str, String str2, Map map, byte[] bArr, int i, int i2, int i3) {
        this(str, str2, (i3 & 4) != 0 ? EmptyMap.INSTANCE : map, (i3 & 8) != 0 ? null : bArr, (i3 & 16) == 0 ? "application/json" : null, i, i2, (i3 & 128) != 0 ? 30000 : 10000, false);
    }

    public static HttpRequest copy$default(HttpRequest httpRequest) {
        String str = httpRequest.url;
        String str2 = httpRequest.method;
        Map map = httpRequest.headers;
        byte[] bArr = httpRequest.body;
        String str3 = httpRequest.contentType;
        int i = httpRequest.connectTimeoutMs;
        int i2 = httpRequest.readTimeoutMs;
        int i3 = httpRequest.writeTimeoutMs;
        httpRequest.getClass();
        httpRequest.getClass();
        httpRequest.getClass();
        str.getClass();
        str2.getClass();
        map.getClass();
        return new HttpRequest(str, str2, map, bArr, str3, i, i2, i3, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HttpRequest)) {
            return false;
        }
        HttpRequest httpRequest = (HttpRequest) obj;
        return Intrinsics.areEqual(this.url, httpRequest.url) && Intrinsics.areEqual(this.method, httpRequest.method) && Intrinsics.areEqual(this.headers, httpRequest.headers) && Arrays.equals(this.body, httpRequest.body) && Intrinsics.areEqual(this.contentType, httpRequest.contentType) && this.connectTimeoutMs == httpRequest.connectTimeoutMs && this.readTimeoutMs == httpRequest.readTimeoutMs && this.writeTimeoutMs == httpRequest.writeTimeoutMs && this.isolateConnection == httpRequest.isolateConnection;
    }

    public final int hashCode() {
        int iHashCode = (this.headers.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.url.hashCode() * 31, 31, this.method)) * 31;
        byte[] bArr = this.body;
        int iHashCode2 = (iHashCode + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31;
        String str = this.contentType;
        return Boolean.hashCode(this.isolateConnection) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.connectTimeoutMs) * 31) + this.readTimeoutMs) * 31) + this.writeTimeoutMs) * 31, 31, false), 31, false);
    }

    public final String toString() {
        String string = Arrays.toString(this.body);
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("HttpRequest(url=", this.url, ", method=", this.method, ", headers=");
        sbM3m.append(this.headers);
        sbM3m.append(", body=");
        sbM3m.append(string);
        sbM3m.append(", contentType=");
        sbM3m.append(this.contentType);
        sbM3m.append(", connectTimeoutMs=");
        sbM3m.append(this.connectTimeoutMs);
        sbM3m.append(", readTimeoutMs=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.readTimeoutMs, ", writeTimeoutMs=", this.writeTimeoutMs, ", followRedirects=false, useCache=false, isolateConnection=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.isolateConnection, ")");
    }

    public HttpRequest(String str, String str2, Map map, byte[] bArr, String str3, int i, int i2, int i3, boolean z) {
        str.getClass();
        map.getClass();
        this.url = str;
        this.method = str2;
        this.headers = map;
        this.body = bArr;
        this.contentType = str3;
        this.connectTimeoutMs = i;
        this.readTimeoutMs = i2;
        this.writeTimeoutMs = i3;
        this.isolateConnection = z;
    }
}
