package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class EncryptedR2Blob {
    public final String aesKeyHex;
    public final byte[] cipherBytes;
    public final String cipherSha256;
    public final String kind;
    public final int plainBytes;
    public final String plainSha256;
    public final Long rawBytes;
    public final String rawSha256;

    public EncryptedR2Blob(String str, byte[] bArr, String str2, int i, String str3, String str4, Long l, String str5) {
        str4.getClass();
        this.kind = str;
        this.cipherBytes = bArr;
        this.cipherSha256 = str2;
        this.plainBytes = i;
        this.plainSha256 = str3;
        this.aesKeyHex = str4;
        this.rawBytes = l;
        this.rawSha256 = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EncryptedR2Blob)) {
            return false;
        }
        EncryptedR2Blob encryptedR2Blob = (EncryptedR2Blob) obj;
        return this.kind.equals(encryptedR2Blob.kind) && Arrays.equals(this.cipherBytes, encryptedR2Blob.cipherBytes) && this.cipherSha256.equals(encryptedR2Blob.cipherSha256) && this.plainBytes == encryptedR2Blob.plainBytes && this.plainSha256.equals(encryptedR2Blob.plainSha256) && Intrinsics.areEqual(this.aesKeyHex, encryptedR2Blob.aesKeyHex) && Intrinsics.areEqual(this.rawBytes, encryptedR2Blob.rawBytes) && Intrinsics.areEqual(this.rawSha256, encryptedR2Blob.rawSha256);
    }

    public final int hashCode() {
        return this.aesKeyHex.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m((Arrays.hashCode(this.cipherBytes) + (this.kind.hashCode() * 31)) * 31, 31, this.cipherSha256);
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("EncryptedR2Blob(kind=", this.kind, ", cipherBytes=", Arrays.toString(this.cipherBytes), ", cipherSha256=");
        sbM3m.append(this.cipherSha256);
        sbM3m.append(", plainBytes=");
        sbM3m.append(this.plainBytes);
        sbM3m.append(", plainSha256=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.plainSha256, ", aesKeyHex=", this.aesKeyHex, ", rawBytes=");
        sbM3m.append(this.rawBytes);
        sbM3m.append(", rawSha256=");
        sbM3m.append(this.rawSha256);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
