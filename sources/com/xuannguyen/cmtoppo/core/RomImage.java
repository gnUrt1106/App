package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RomImage {
    public final long bytes;
    public final long capacity;
    public final String entry;
    public final String hash;
    public final String input;
    public final boolean logical;
    public final String name;

    public RomImage(String str, String str2, long j, long j2, String str3, boolean z, String str4) {
        str.getClass();
        str2.getClass();
        this.name = str;
        this.entry = str2;
        this.bytes = j;
        this.capacity = j2;
        this.hash = str3;
        this.logical = z;
        this.input = str4;
    }

    public static RomImage copy$default(RomImage romImage, long j, long j2, String str, int i) {
        String str2 = romImage.name;
        String str3 = romImage.entry;
        if ((i & 8) != 0) {
            j2 = romImage.capacity;
        }
        long j3 = j2;
        boolean z = romImage.logical;
        String str4 = (i & 64) != 0 ? romImage.input : "staged";
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new RomImage(str2, str3, j, j3, str, z, str4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RomImage)) {
            return false;
        }
        RomImage romImage = (RomImage) obj;
        return Intrinsics.areEqual(this.name, romImage.name) && Intrinsics.areEqual(this.entry, romImage.entry) && this.bytes == romImage.bytes && this.capacity == romImage.capacity && Intrinsics.areEqual(this.hash, romImage.hash) && this.logical == romImage.logical && Intrinsics.areEqual(this.input, romImage.input);
    }

    public final int hashCode() {
        return this.input.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.capacity, ObjectListKt$$ExternalSyntheticOutline0.m(this.bytes, ObjectListKt$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.entry), 31), 31), 31, this.hash), 31, this.logical);
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("RomImage(name=", this.name, ", entry=", this.entry, ", bytes=");
        sbM3m.append(this.bytes);
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, ", capacity=", this.capacity, ", hash=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM3m, this.hash, ", logical=", this.logical, ", input=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sbM3m, this.input, ")");
    }

    public /* synthetic */ RomImage(String str, String str2, long j, long j2, String str3, boolean z) {
        this(str, str2, j, j2, str3, z, "staged");
    }
}
