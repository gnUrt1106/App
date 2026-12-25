###### Class com.xuannguyen.cmtoppo.core.X509SelfSignedCert (com.xuannguyen.cmtoppo.core.X509SelfSignedCert)
.class public final Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# static fields
.field public static final GENERALIZED_TIME_FMT:Ljava/time/format/DateTimeFormatter;

.field public static final OID_COMMON_NAME:[B

.field public static final OID_SHA256_WITH_ECDSA:[B

.field public static final OID_SHA256_WITH_RSA:[B

.field public static final UTC_TIME_FMT:Ljava/time/format/DateTimeFormatter;


# direct methods
.method static constructor <clinit>()V
    .registers 2

    .line 1
    const/4 v0, 0x3

    .line 2
    new-array v0, v0, [B

    .line 3
    .line 4
    fill-array-data v0, :array_2e

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->OID_COMMON_NAME:[B

    .line 8
    .line 9
    const/16 v0, 0x9

    .line 10
    .line 11
    new-array v0, v0, [B

    .line 12
    .line 13
    fill-array-data v0, :array_34

    .line 14
    .line 15
    .line 16
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->OID_SHA256_WITH_RSA:[B

    .line 17
    .line 18
    const/16 v0, 0x8

    .line 19
    .line 20
    new-array v0, v0, [B

    .line 21
    .line 22
    fill-array-data v0, :array_3e

    .line 23
    .line 24
    .line 25
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->OID_SHA256_WITH_ECDSA:[B

    .line 26
    .line 27
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 28
    .line 29
    const-string v1, "yyMMddHHmmss\'Z\'"

    .line 30
    .line 31
    invoke-static {v1, v0}, Ljava/time/format/DateTimeFormatter;->ofPattern(Ljava/lang/String;Ljava/util/Locale;)Ljava/time/format/DateTimeFormatter;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    sput-object v1, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->UTC_TIME_FMT:Ljava/time/format/DateTimeFormatter;

    .line 36
    .line 37
    const-string v1, "yyyyMMddHHmmss\'Z\'"

    .line 38
    .line 39
    invoke-static {v1, v0}, Ljava/time/format/DateTimeFormatter;->ofPattern(Ljava/lang/String;Ljava/util/Locale;)Ljava/time/format/DateTimeFormatter;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->GENERALIZED_TIME_FMT:Ljava/time/format/DateTimeFormatter;

    .line 44
    .line 45
    return-void

    .line 46
    nop

    .line 47
    :array_2e
    .array-data 1
        0x55t
        0x4t
        0x3t
    .end array-data

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    :array_34
    .array-data 1
        0x2at
        -0x7at
        0x48t
        -0x7at
        -0x9t
        0xdt
        0x1t
        0x1t
        0xbt
    .end array-data

    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    nop

    .line 63
    :array_3e
    .array-data 1
        0x2at
        -0x7at
        0x48t
        -0x32t
        0x3dt
        0x4t
        0x3t
        0x2t
    .end array-data
.end method

.method public static varargs concat([[B)[B
    .registers 8

    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    move v3, v2

    .line 5
    :goto_4
    if-ge v2, v0, :cond_d

    .line 6
    .line 7
    aget-object v4, p0, v2

    .line 8
    .line 9
    array-length v4, v4

    .line 10
    add-int/2addr v3, v4

    .line 11
    add-int/lit8 v2, v2, 0x1

    .line 12
    .line 13
    goto :goto_4

    .line 14
    :cond_d
    new-array v0, v3, [B

    .line 15
    .line 16
    array-length v2, p0

    .line 17
    move v3, v1

    .line 18
    move v4, v3

    .line 19
    :goto_12
    if-ge v3, v2, :cond_1f

    .line 20
    .line 21
    aget-object v5, p0, v3

    .line 22
    .line 23
    array-length v6, v5

    .line 24
    invoke-static {v5, v1, v0, v4, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 25
    .line 26
    .line 27
    array-length v5, v5

    .line 28
    add-int/2addr v4, v5

    .line 29
    add-int/lit8 v3, v3, 0x1

    .line 30
    .line 31
    goto :goto_12

    .line 32
    :cond_1f
    return-object v0
.end method

.method public static varargs derSequence([[B)[B
    .registers 2

    .line 1
    array-length v0, p0

    .line 2
    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    check-cast p0, [[B

    .line 7
    .line 8
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->concat([[B)[B

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const/16 v0, 0x30

    .line 13
    .line 14
    invoke-static {v0, p0}, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->derTag(I[B)[B

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static derTag(I[B)[B
    .registers 5

    .line 1
    array-length v0, p1

    .line 2
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    .line 3
    .line 4
    add-int/lit8 v2, v0, 0x6

    .line 5
    .line 6
    invoke-direct {v1, v2}, Ljava/io/ByteArrayOutputStream;-><init>(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v1, p0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 10
    .line 11
    .line 12
    const/16 p0, 0x80

    .line 13
    .line 14
    if-ge v0, p0, :cond_13

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 17
    .line 18
    .line 19
    goto :goto_68

    .line 20
    :cond_13
    const/16 p0, 0xff

    .line 21
    .line 22
    if-gt v0, p0, :cond_20

    .line 23
    .line 24
    const/16 p0, 0x81

    .line 25
    .line 26
    invoke-virtual {v1, p0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 30
    .line 31
    .line 32
    goto :goto_68

    .line 33
    :cond_20
    const v2, 0xffff

    .line 34
    .line 35
    .line 36
    if-gt v0, v2, :cond_34

    .line 37
    .line 38
    const/16 v2, 0x82

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 41
    .line 42
    .line 43
    ushr-int/lit8 v2, v0, 0x8

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 46
    .line 47
    .line 48
    and-int/2addr p0, v0

    .line 49
    invoke-virtual {v1, p0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 50
    .line 51
    .line 52
    goto :goto_68

    .line 53
    :cond_34
    const v2, 0xffffff

    .line 54
    .line 55
    .line 56
    if-gt v0, v2, :cond_4e

    .line 57
    .line 58
    const/16 v2, 0x83

    .line 59
    .line 60
    invoke-virtual {v1, v2}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 61
    .line 62
    .line 63
    ushr-int/lit8 v2, v0, 0x10

    .line 64
    .line 65
    invoke-virtual {v1, v2}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 66
    .line 67
    .line 68
    ushr-int/lit8 v2, v0, 0x8

    .line 69
    .line 70
    and-int/2addr v2, p0

    .line 71
    invoke-virtual {v1, v2}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 72
    .line 73
    .line 74
    and-int/2addr p0, v0

    .line 75
    invoke-virtual {v1, p0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 76
    .line 77
    .line 78
    goto :goto_68

    .line 79
    :cond_4e
    const/16 v2, 0x84

    .line 80
    .line 81
    invoke-virtual {v1, v2}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 82
    .line 83
    .line 84
    ushr-int/lit8 v2, v0, 0x18

    .line 85
    .line 86
    invoke-virtual {v1, v2}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 87
    .line 88
    .line 89
    ushr-int/lit8 v2, v0, 0x10

    .line 90
    .line 91
    and-int/2addr v2, p0

    .line 92
    invoke-virtual {v1, v2}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 93
    .line 94
    .line 95
    ushr-int/lit8 v2, v0, 0x8

    .line 96
    .line 97
    and-int/2addr v2, p0

    .line 98
    invoke-virtual {v1, v2}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 99
    .line 100
    .line 101
    and-int/2addr p0, v0

    .line 102
    invoke-virtual {v1, p0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 103
    .line 104
    .line 105
    :goto_68
    invoke-virtual {v1, p1}, Ljava/io/OutputStream;->write([B)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    .line 114
    .line 115
    return-object p0
.end method

.method public static derTime(Ljava/util/Date;)[B
    .registers 3

    .line 1
    invoke-virtual {p0}, Ljava/util/Date;->toInstant()Ljava/time/Instant;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Ljava/time/ZoneOffset;->UTC:Ljava/time/ZoneOffset;

    .line 6
    .line 7
    invoke-static {p0, v0}, Ljava/time/ZonedDateTime;->ofInstant(Ljava/time/Instant;Ljava/time/ZoneId;)Ljava/time/ZonedDateTime;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Ljava/time/ZonedDateTime;->getYear()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/16 v1, 0x79e

    .line 16
    .line 17
    if-gt v1, v0, :cond_2f

    .line 18
    .line 19
    const/16 v1, 0x802

    .line 20
    .line 21
    if-ge v0, v1, :cond_2f

    .line 22
    .line 23
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->UTC_TIME_FMT:Ljava/time/format/DateTimeFormatter;

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Ljava/time/format/DateTimeFormatter;->format(Ljava/time/temporal/TemporalAccessor;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    sget-object v0, Lkotlin/text/Charsets;->US_ASCII:Ljava/nio/charset/Charset;

    .line 33
    .line 34
    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    const/16 v0, 0x17

    .line 42
    .line 43
    invoke-static {v0, p0}, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->derTag(I[B)[B

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :cond_2f
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->GENERALIZED_TIME_FMT:Ljava/time/format/DateTimeFormatter;

    .line 49
    .line 50
    invoke-virtual {v0, p0}, Ljava/time/format/DateTimeFormatter;->format(Ljava/time/temporal/TemporalAccessor;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    sget-object v0, Lkotlin/text/Charsets;->US_ASCII:Ljava/nio/charset/Charset;

    .line 58
    .line 59
    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    const/16 v0, 0x18

    .line 67
    .line 68
    invoke-static {v0, p0}, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->derTag(I[B)[B

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    return-object p0
.end method

.method public static generate$default(Ljava/security/KeyPair;Ljava/util/Date;Ljava/util/Date;)Ljava/security/cert/X509Certificate;
    .registers 18

    .line 1
    new-instance v0, Ljava/security/SecureRandom;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/security/SecureRandom;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/math/BigInteger;

    .line 7
    .line 8
    const/16 v2, 0x7f

    .line 9
    .line 10
    invoke-direct {v1, v2, v0}, Ljava/math/BigInteger;-><init>(ILjava/util/Random;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/math/BigInteger;->signum()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-lez v0, :cond_13

    .line 18
    .line 19
    goto :goto_18

    .line 20
    :cond_13
    sget-object v1, Ljava/math/BigInteger;->ONE:Ljava/math/BigInteger;

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    :goto_18
    invoke-virtual {p0}, Ljava/security/KeyPair;->getPrivate()Ljava/security/PrivateKey;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-interface {v0}, Ljava/security/Key;->getAlgorithm()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v2}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    const/16 v5, 0x89e

    .line 53
    .line 54
    const/4 v6, 0x0

    .line 55
    if-eq v4, v5, :cond_56

    .line 56
    .line 57
    const v5, 0x13e20

    .line 58
    .line 59
    .line 60
    if-eq v4, v5, :cond_4b

    .line 61
    .line 62
    const v5, 0x3ebd434

    .line 63
    .line 64
    .line 65
    if-ne v4, v5, :cond_1bb

    .line 66
    .line 67
    const-string v4, "ECDSA"

    .line 68
    .line 69
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-eqz v3, :cond_1bb

    .line 74
    .line 75
    goto :goto_5e

    .line 76
    :cond_4b
    const-string v4, "RSA"

    .line 77
    .line 78
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    if-eqz v3, :cond_1bb

    .line 83
    .line 84
    const-string v0, "SHA256withRSA"

    .line 85
    .line 86
    goto :goto_60

    .line 87
    :cond_56
    const-string v4, "EC"

    .line 88
    .line 89
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    if-eqz v3, :cond_1bb

    .line 94
    .line 95
    :goto_5e
    const-string v0, "SHA256withECDSA"

    .line 96
    .line 97
    :goto_60
    const-string v3, "CMT Oppo"

    .line 98
    .line 99
    invoke-static {v3}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    if-lez v4, :cond_1b5

    .line 112
    .line 113
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    const/16 v5, 0x40

    .line 118
    .line 119
    if-gt v4, v5, :cond_1b5

    .line 120
    .line 121
    move-object/from16 v4, p1

    .line 122
    .line 123
    move-object/from16 v5, p2

    .line 124
    .line 125
    invoke-virtual {v5, v4}, Ljava/util/Date;->after(Ljava/util/Date;)Z

    .line 126
    .line 127
    .line 128
    move-result v7

    .line 129
    if-eqz v7, :cond_1af

    .line 130
    .line 131
    invoke-virtual {v1}, Ljava/math/BigInteger;->signum()I

    .line 132
    .line 133
    .line 134
    move-result v7

    .line 135
    if-lez v7, :cond_1a9

    .line 136
    .line 137
    invoke-virtual {v1}, Ljava/math/BigInteger;->toByteArray()[B

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    array-length v7, v7

    .line 142
    const/16 v8, 0x14

    .line 143
    .line 144
    if-gt v7, v8, :cond_1a9

    .line 145
    .line 146
    invoke-virtual {p0}, Ljava/security/KeyPair;->getPublic()Ljava/security/PublicKey;

    .line 147
    .line 148
    .line 149
    move-result-object v7

    .line 150
    invoke-interface {v7}, Ljava/security/Key;->getEncoded()[B

    .line 151
    .line 152
    .line 153
    move-result-object v14

    .line 154
    if-eqz v14, :cond_1a3

    .line 155
    .line 156
    array-length v7, v14

    .line 157
    if-eqz v7, :cond_1a3

    .line 158
    .line 159
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 160
    .line 161
    .line 162
    invoke-virtual {v0, v2}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 167
    .line 168
    .line 169
    const-string v7, "SHA256WITHRSA"

    .line 170
    .line 171
    invoke-virtual {v2, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v7

    .line 175
    const/4 v8, 0x2

    .line 176
    const/4 v9, 0x6

    .line 177
    if-eqz v7, :cond_c7

    .line 178
    .line 179
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->OID_SHA256_WITH_RSA:[B

    .line 180
    .line 181
    invoke-static {v9, v2}, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->derTag(I[B)[B

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    new-array v6, v8, [B

    .line 186
    .line 187
    fill-array-data v6, :array_1c6

    .line 188
    .line 189
    .line 190
    filled-new-array {v2, v6}, [[B

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->derSequence([[B)[B

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    :goto_c5
    move-object v10, v2

    .line 199
    goto :goto_de

    .line 200
    :cond_c7
    const-string v7, "SHA256WITHECDSA"

    .line 201
    .line 202
    invoke-virtual {v2, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v2

    .line 206
    if-eqz v2, :cond_199

    .line 207
    .line 208
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->OID_SHA256_WITH_ECDSA:[B

    .line 209
    .line 210
    invoke-static {v9, v2}, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->derTag(I[B)[B

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    filled-new-array {v2}, [[B

    .line 215
    .line 216
    .line 217
    move-result-object v2

    .line 218
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->derSequence([[B)[B

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    goto :goto_c5

    .line 223
    :goto_de
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->OID_COMMON_NAME:[B

    .line 224
    .line 225
    invoke-static {v9, v2}, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->derTag(I[B)[B

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    sget-object v6, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 230
    .line 231
    invoke-virtual {v3, v6}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 232
    .line 233
    .line 234
    move-result-object v3

    .line 235
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 236
    .line 237
    .line 238
    const/16 v6, 0xc

    .line 239
    .line 240
    invoke-static {v6, v3}, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->derTag(I[B)[B

    .line 241
    .line 242
    .line 243
    move-result-object v3

    .line 244
    filled-new-array {v2, v3}, [[B

    .line 245
    .line 246
    .line 247
    move-result-object v2

    .line 248
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->derSequence([[B)[B

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    filled-new-array {v2}, [[B

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    const/4 v3, 0x1

    .line 257
    invoke-static {v2, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v2

    .line 261
    check-cast v2, [[B

    .line 262
    .line 263
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->concat([[B)[B

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    const/16 v6, 0x31

    .line 268
    .line 269
    invoke-static {v6, v2}, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->derTag(I[B)[B

    .line 270
    .line 271
    .line 272
    move-result-object v2

    .line 273
    filled-new-array {v2}, [[B

    .line 274
    .line 275
    .line 276
    move-result-object v2

    .line 277
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->derSequence([[B)[B

    .line 278
    .line 279
    .line 280
    move-result-object v11

    .line 281
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->derTime(Ljava/util/Date;)[B

    .line 282
    .line 283
    .line 284
    move-result-object v2

    .line 285
    invoke-static {v5}, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->derTime(Ljava/util/Date;)[B

    .line 286
    .line 287
    .line 288
    move-result-object v4

    .line 289
    filled-new-array {v2, v4}, [[B

    .line 290
    .line 291
    .line 292
    move-result-object v2

    .line 293
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->derSequence([[B)[B

    .line 294
    .line 295
    .line 296
    move-result-object v12

    .line 297
    const-wide/16 v4, 0x2

    .line 298
    .line 299
    invoke-static {v4, v5}, Ljava/math/BigInteger;->valueOf(J)Ljava/math/BigInteger;

    .line 300
    .line 301
    .line 302
    move-result-object v2

    .line 303
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 304
    .line 305
    .line 306
    invoke-virtual {v2}, Ljava/math/BigInteger;->toByteArray()[B

    .line 307
    .line 308
    .line 309
    move-result-object v2

    .line 310
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 311
    .line 312
    .line 313
    invoke-static {v8, v2}, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->derTag(I[B)[B

    .line 314
    .line 315
    .line 316
    move-result-object v2

    .line 317
    const/16 v4, 0xa0

    .line 318
    .line 319
    invoke-static {v4, v2}, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->derTag(I[B)[B

    .line 320
    .line 321
    .line 322
    move-result-object v2

    .line 323
    invoke-virtual {v1}, Ljava/math/BigInteger;->toByteArray()[B

    .line 324
    .line 325
    .line 326
    move-result-object v1

    .line 327
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 328
    .line 329
    .line 330
    invoke-static {v8, v1}, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->derTag(I[B)[B

    .line 331
    .line 332
    .line 333
    move-result-object v9

    .line 334
    move-object v13, v11

    .line 335
    move-object v8, v2

    .line 336
    filled-new-array/range {v8 .. v14}, [[B

    .line 337
    .line 338
    .line 339
    move-result-object v1

    .line 340
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->derSequence([[B)[B

    .line 341
    .line 342
    .line 343
    move-result-object v1

    .line 344
    invoke-static {v0}, Ljava/security/Signature;->getInstance(Ljava/lang/String;)Ljava/security/Signature;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    invoke-virtual {p0}, Ljava/security/KeyPair;->getPrivate()Ljava/security/PrivateKey;

    .line 349
    .line 350
    .line 351
    move-result-object p0

    .line 352
    invoke-virtual {v0, p0}, Ljava/security/Signature;->initSign(Ljava/security/PrivateKey;)V

    .line 353
    .line 354
    .line 355
    invoke-virtual {v0, v1}, Ljava/security/Signature;->update([B)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v0}, Ljava/security/Signature;->sign()[B

    .line 359
    .line 360
    .line 361
    move-result-object p0

    .line 362
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 363
    .line 364
    .line 365
    array-length v0, p0

    .line 366
    add-int/2addr v0, v3

    .line 367
    new-array v0, v0, [B

    .line 368
    .line 369
    const/4 v2, 0x0

    .line 370
    aput-byte v2, v0, v2

    .line 371
    .line 372
    array-length v4, p0

    .line 373
    invoke-static {p0, v2, v0, v3, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 374
    .line 375
    .line 376
    const/4 p0, 0x3

    .line 377
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->derTag(I[B)[B

    .line 378
    .line 379
    .line 380
    move-result-object p0

    .line 381
    filled-new-array {v1, v10, p0}, [[B

    .line 382
    .line 383
    .line 384
    move-result-object p0

    .line 385
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/X509SelfSignedCert;->derSequence([[B)[B

    .line 386
    .line 387
    .line 388
    move-result-object p0

    .line 389
    const-string v0, "X.509"

    .line 390
    .line 391
    invoke-static {v0}, Ljava/security/cert/CertificateFactory;->getInstance(Ljava/lang/String;)Ljava/security/cert/CertificateFactory;

    .line 392
    .line 393
    .line 394
    move-result-object v0

    .line 395
    new-instance v1, Ljava/io/ByteArrayInputStream;

    .line 396
    .line 397
    invoke-direct {v1, p0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 398
    .line 399
    .line 400
    invoke-virtual {v0, v1}, Ljava/security/cert/CertificateFactory;->generateCertificate(Ljava/io/InputStream;)Ljava/security/cert/Certificate;

    .line 401
    .line 402
    .line 403
    move-result-object p0

    .line 404
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 405
    .line 406
    .line 407
    check-cast p0, Ljava/security/cert/X509Certificate;

    .line 408
    .line 409
    return-object p0

    .line 410
    :cond_199
    const-string p0, "Unsupported signature algorithm: "

    .line 411
    .line 412
    invoke-virtual {p0, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 413
    .line 414
    .line 415
    move-result-object p0

    .line 416
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    return-object v6

    .line 420
    :cond_1a3
    const-string p0, "Public key must provide X.509 SPKI DER encoding"

    .line 421
    .line 422
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 423
    .line 424
    .line 425
    return-object v6

    .line 426
    :cond_1a9
    const-string p0, "X.509 serialNumber must be positive and at most 20 octets"

    .line 427
    .line 428
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 429
    .line 430
    .line 431
    return-object v6

    .line 432
    :cond_1af
    const-string p0, "notAfter must be after notBefore"

    .line 433
    .line 434
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 435
    .line 436
    .line 437
    return-object v6

    .line 438
    :cond_1b5
    const-string p0, "Invalid X.509 Common Name"

    .line 439
    .line 440
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 441
    .line 442
    .line 443
    return-object v6

    .line 444
    :cond_1bb
    const-string p0, "Unsupported key algorithm: "

    .line 445
    .line 446
    invoke-virtual {p0, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 447
    .line 448
    .line 449
    move-result-object p0

    .line 450
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 451
    .line 452
    .line 453
    return-object v6

    .line 454
    nop

    .line 455
    :array_1c6
    .array-data 1
        0x5t
        0x0t
    .end array-data
.end method
