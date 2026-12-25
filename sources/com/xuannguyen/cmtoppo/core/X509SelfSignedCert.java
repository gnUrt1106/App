package com.xuannguyen.cmtoppo.core;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class X509SelfSignedCert {
    public static final DateTimeFormatter GENERALIZED_TIME_FMT;
    public static final DateTimeFormatter UTC_TIME_FMT;
    public static final byte[] OID_COMMON_NAME = {85, 4, 3};
    public static final byte[] OID_SHA256_WITH_RSA = {42, -122, 72, -122, -9, 13, 1, 1, 11};
    public static final byte[] OID_SHA256_WITH_ECDSA = {42, -122, 72, -50, 61, 4, 3, 2};

    static {
        Locale locale = Locale.ROOT;
        UTC_TIME_FMT = DateTimeFormatter.ofPattern("yyMMddHHmmss'Z'", locale);
        GENERALIZED_TIME_FMT = DateTimeFormatter.ofPattern("yyyyMMddHHmmss'Z'", locale);
    }

    public static byte[] concat(byte[]... bArr) {
        int length = 0;
        for (byte[] bArr2 : bArr) {
            length += bArr2.length;
        }
        byte[] bArr3 = new byte[length];
        int length2 = 0;
        for (byte[] bArr4 : bArr) {
            System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
            length2 += bArr4.length;
        }
        return bArr3;
    }

    public static byte[] derSequence(byte[]... bArr) {
        return derTag(48, concat((byte[][]) Arrays.copyOf(bArr, bArr.length)));
    }

    public static byte[] derTag(int i, byte[] bArr) throws IOException {
        int length = bArr.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length + 6);
        byteArrayOutputStream.write(i);
        if (length < 128) {
            byteArrayOutputStream.write(length);
        } else if (length <= 255) {
            byteArrayOutputStream.write(129);
            byteArrayOutputStream.write(length);
        } else if (length <= 65535) {
            byteArrayOutputStream.write(130);
            byteArrayOutputStream.write(length >>> 8);
            byteArrayOutputStream.write(255 & length);
        } else if (length <= 16777215) {
            byteArrayOutputStream.write(131);
            byteArrayOutputStream.write(length >>> 16);
            byteArrayOutputStream.write((length >>> 8) & 255);
            byteArrayOutputStream.write(255 & length);
        } else {
            byteArrayOutputStream.write(132);
            byteArrayOutputStream.write(length >>> 24);
            byteArrayOutputStream.write((length >>> 16) & 255);
            byteArrayOutputStream.write((length >>> 8) & 255);
            byteArrayOutputStream.write(255 & length);
        }
        byteArrayOutputStream.write(bArr);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArray.getClass();
        return byteArray;
    }

    public static byte[] derTime(Date date) {
        ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(date.toInstant(), ZoneOffset.UTC);
        int year = zonedDateTimeOfInstant.getYear();
        if (1950 > year || year >= 2050) {
            String str = GENERALIZED_TIME_FMT.format(zonedDateTimeOfInstant);
            str.getClass();
            byte[] bytes = str.getBytes(Charsets.US_ASCII);
            bytes.getClass();
            return derTag(24, bytes);
        }
        String str2 = UTC_TIME_FMT.format(zonedDateTimeOfInstant);
        str2.getClass();
        byte[] bytes2 = str2.getBytes(Charsets.US_ASCII);
        bytes2.getClass();
        return derTag(23, bytes2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0048, code lost:
    
        if (r3.equals("ECDSA") != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
    
        if (r3.equals("EC") != false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.security.cert.X509Certificate generate$default(java.security.KeyPair r15, java.util.Date r16, java.util.Date r17) throws java.security.NoSuchAlgorithmException, java.security.SignatureException, java.io.IOException, java.security.InvalidKeyException, java.security.cert.CertificateException {
        /*
            Method dump skipped, instruction units count: 459
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.core.X509SelfSignedCert.generate$default(java.security.KeyPair, java.util.Date, java.util.Date):java.security.cert.X509Certificate");
    }
}
