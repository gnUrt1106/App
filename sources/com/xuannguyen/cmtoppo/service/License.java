package com.xuannguyen.cmtoppo.service;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.security.KeyFactory;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class License {
    public final List fields;
    public final byte[] signature;
    public final byte[] wire;

    public License(byte[] bArr, byte[] bArr2) {
        this.wire = bArr;
        this.signature = bArr2;
        List listSplit$default = StringsKt.split$default(new String(bArr, Charsets.UTF_8), new char[]{'\n'});
        this.fields = listSplit$default;
        if (listSplit$default.size() == 12 && Intrinsics.areEqual(listSplit$default.get(0), "CMT_LICENSE_1") && ((CharSequence) CollectionsKt.last(listSplit$default)).length() == 0) {
            return;
        }
        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof License)) {
            return false;
        }
        License license = (License) obj;
        return Arrays.equals(this.wire, license.wire) && Arrays.equals(this.signature, license.signature);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.signature) + (Arrays.hashCode(this.wire) * 31);
    }

    public final String toString() {
        return ObjectListKt$$ExternalSyntheticOutline0.m("License(wire=", Arrays.toString(this.wire), ", signature=", Arrays.toString(this.signature), ")");
    }

    public final void verify(byte[] bArr, String str, String str2, String str3, String str4, String str5, String str6, long j) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        str6.getClass();
        Signature signature = Signature.getInstance("SHA256withRSA");
        signature.initVerify(KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArr)));
        signature.update(this.wire);
        if (!signature.verify(this.signature)) {
            Util$$ExternalSyntheticLambda2.m("CMT_LICENSE_SIGNATURE");
            return;
        }
        List list = this.fields;
        if (!Intrinsics.areEqual(list.get(2), str) || !Intrinsics.areEqual(list.get(3), str2) || !Intrinsics.areEqual(list.get(4), str3) || !Intrinsics.areEqual(list.get(5), str4) || !Intrinsics.areEqual(list.get(8), str5) || !Intrinsics.areEqual(list.get(9), str6)) {
            Util$$ExternalSyntheticLambda2.m("CMT_LICENSE_BINDING");
            return;
        }
        long j2 = Long.parseLong((String) list.get(7));
        if (j2 <= j) {
            Util$$ExternalSyntheticLambda2.m("CMT_LICENSE_TOKEN_EXPIRED");
            return;
        }
        if (j2 <= 960 + j) {
            return;
        }
        throw new IllegalArgumentException(("CMT_LICENSE_CLOCK now=" + j + " expiry=" + j2 + " deltaSeconds=" + (j2 - j)).toString());
    }
}
