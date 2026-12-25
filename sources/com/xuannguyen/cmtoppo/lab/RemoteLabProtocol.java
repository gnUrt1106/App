package com.xuannguyen.cmtoppo.lab;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteLabProtocol {
    public static final Regex DEEP_LINK_CODE_REGEX = new Regex("(?:[/?&](?:lab/|code=))(\\d{4}[-\\s–—]?\\d{4})(?!\\d)", RegexOption.IGNORE_CASE);
    public static final Regex GROUPED_EIGHT_DIGITS_REGEX = new Regex("(?<!\\d)(\\d{4})[-\\s–—](\\d{4})(?!\\d)");
    public static final Regex STANDALONE_EIGHT_DIGITS_REGEX = new Regex("(?<![\\d.+:])(\\d{8})(?!\\d)");

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Frame {
        public byte[] payload;
        public int streamId;
        public byte type;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Frame)) {
                return false;
            }
            Frame frame = (Frame) obj;
            return this.type == frame.type && this.streamId == frame.streamId && Arrays.equals(this.payload, frame.payload);
        }

        public final int hashCode() {
            return Arrays.hashCode(this.payload) + ObjectListKt$$ExternalSyntheticOutline0.m(this.streamId, Byte.hashCode(this.type) * 31, 31);
        }

        public final String toString() {
            byte b = this.type;
            int i = this.streamId;
            return ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m("Frame(type=", b, ", streamId=", i, ", payload="), Arrays.toString(this.payload), ")");
        }
    }

    public static byte[] encode(byte b, int i, byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length + 5];
        bArr2[0] = b;
        bArr2[1] = (byte) ((i >>> 24) & 255);
        bArr2[2] = (byte) ((i >>> 16) & 255);
        bArr2[3] = (byte) ((i >>> 8) & 255);
        bArr2[4] = (byte) (i & 255);
        if (bArr.length == 0) {
            return bArr2;
        }
        System.arraycopy(bArr, 0, bArr2, 5, bArr.length);
        return bArr2;
    }

    public static Pair filterCodeChars(String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (!TuplesKt.isWhitespace(cCharAt) && cCharAt != '-' && cCharAt != 8211 && cCharAt != 8212 && cCharAt != '.') {
                if ('0' > cCharAt || cCharAt >= ':') {
                    z = true;
                } else {
                    sb.append(cCharAt);
                }
            }
        }
        return new Pair(StringsKt.take(8, sb.toString()), Boolean.valueOf(z));
    }

    public static String formatCode(String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ('0' <= cCharAt && cCharAt < ':') {
                sb.append(cCharAt);
            }
        }
        String strTake = StringsKt.take(8, sb.toString());
        return strTake.length() > 4 ? ObjectListKt$$ExternalSyntheticOutline0.m(strTake.substring(0, 4), "-", strTake.substring(4)) : strTake;
    }

    public static String normalizeCode(String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (!TuplesKt.isWhitespace(cCharAt) && cCharAt != '-' && cCharAt != 8211 && cCharAt != 8212 && cCharAt != '.') {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        if (string.length() == 8) {
            for (int i2 = 0; i2 < string.length(); i2++) {
                char cCharAt2 = string.charAt(i2);
                if ('0' <= cCharAt2 && cCharAt2 < ':') {
                }
            }
            return string;
        }
        return null;
    }
}
