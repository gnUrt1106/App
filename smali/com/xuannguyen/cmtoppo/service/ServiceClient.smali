###### Class com.xuannguyen.cmtoppo.service.ServiceClient (com.xuannguyen.cmtoppo.service.ServiceClient)
.class public final Lcom/xuannguyen/cmtoppo/service/ServiceClient;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# static fields
.field public static final Companion:Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;


# instance fields
.field public app:Landroid/app/Application;

.field public networkWaiter:Lokhttp3/ConnectionPool;

.field public volatile onNetworkWaitChanged:Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda8;

.field public pendingKeyRecoveries:Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

.field public usdtCreateLocks:Ljava/util/concurrent/ConcurrentHashMap;

.field public usdtCreateRecentCache:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    .line 1
    new-instance v0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->Companion:Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;

    .line 7
    .line 8
    return-void
.end method

.method public static alias(Ljava/io/File;)Ljava/lang/String;
    .registers 2

    .line 1
    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "cmt-"

    .line 6
    .line 7
    invoke-static {v0, p0}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static cleanupHash(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Ljava/lang/String;
    .registers 5

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    new-instance v0, Ljava/io/File;

    .line 8
    .line 9
    const-string v1, "snapshot.cleanup.plan"

    .line 10
    .line 11
    invoke-direct {v0, p1, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x0

    .line 19
    if-eqz v1, :cond_1b

    .line 20
    .line 21
    sget-object p0, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 22
    .line 23
    invoke-static {v0, p0}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    goto :goto_25

    .line 28
    :cond_1b
    invoke-static {p0, p1}, Lkotlin/ResultKt;->read(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/SessionReceipt;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    if-eqz p0, :cond_24

    .line 33
    .line 34
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/SessionReceipt;->hash:Ljava/lang/String;

    .line 35
    .line 36
    goto :goto_25

    .line 37
    :cond_24
    move-object p0, v2

    .line 38
    :goto_25
    if-eqz p0, :cond_30

    .line 39
    .line 40
    const-string p1, "[a-f0-9]{64}"

    .line 41
    .line 42
    invoke-static {p1, p0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_30

    .line 47
    .line 48
    return-object p0

    .line 49
    :cond_30
    const/4 p0, 0x0

    .line 50
    new-array p0, p0, [Ljava/lang/Object;

    .line 51
    .line 52
    const p1, 0x7f0b012a

    .line 53
    .line 54
    .line 55
    invoke-static {p1, p0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->failText(I[Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    throw v2
.end method

.method public static synthetic deploy$default(Lcom/xuannguyen/cmtoppo/service/ServiceClient;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/core/IShellBridge;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 15

    .line 1
    const/4 v6, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p4

    .line 7
    move-object v5, p5

    .line 8
    move-object v7, p6

    .line 9
    invoke-virtual/range {v0 .. v7}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->deploy(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/core/IShellBridge;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static final finishCleanup$confirm(Lcom/xuannguyen/cmtoppo/service/ServiceClient;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/SessionReceipt;Ljava/lang/String;)Lorg/json/JSONObject;
    .registers 21

    .line 1
    const/4 v1, 0x0

    .line 2
    move v2, v1

    .line 3
    :goto_2
    const/4 v0, 0x2

    .line 4
    if-ge v2, v0, :cond_53

    .line 5
    .line 6
    const/4 v3, 0x1

    .line 7
    :try_start_6
    invoke-virtual/range {p3 .. p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const-string v8, "replan"

    .line 11
    .line 12
    new-instance v0, Lorg/json/JSONObject;

    .line 13
    .line 14
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v4, "sessionHash"
    :try_end_12
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_12} :catch_45
    .catch Lorg/json/JSONException; {:try_start_6 .. :try_end_12} :catch_41

    .line 18
    .line 19
    move-object/from16 v13, p4

    .line 20
    .line 21
    :try_start_14
    iget-object v5, v13, Lcom/xuannguyen/cmtoppo/core/SessionReceipt;->hash:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v4, "tokenId"
    :try_end_1c
    .catch Ljava/io/IOException; {:try_start_14 .. :try_end_1c} :catch_3d
    .catch Lorg/json/JSONException; {:try_start_14 .. :try_end_1c} :catch_39

    .line 28
    .line 29
    move-object/from16 v14, p5

    .line 30
    .line 31
    :try_start_1e
    invoke-virtual {v0, v4, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 32
    .line 33
    .line 34
    move-result-object v9

    .line 35
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    const/4 v11, 0x0

    .line 39
    const/16 v12, 0x60

    .line 40
    .line 41
    const/4 v10, 0x0

    .line 42
    move-object v4, p0

    .line 43
    move-object/from16 v5, p1

    .line 44
    .line 45
    move-object/from16 v6, p2

    .line 46
    .line 47
    move-object/from16 v7, p3

    .line 48
    .line 49
    invoke-static/range {v4 .. v12}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->request$default(Lcom/xuannguyen/cmtoppo/service/ServiceClient;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ZLcom/xuannguyen/cmtoppo/core/IShellBridge;I)Lorg/json/JSONObject;

    .line 50
    .line 51
    .line 52
    move-result-object p0
    :try_end_34
    .catch Ljava/io/IOException; {:try_start_1e .. :try_end_34} :catch_37
    .catch Lorg/json/JSONException; {:try_start_1e .. :try_end_34} :catch_35

    .line 53
    return-object p0

    .line 54
    :catch_35
    move-exception v0

    .line 55
    goto :goto_49

    .line 56
    :catch_37
    move-exception v0

    .line 57
    goto :goto_4d

    .line 58
    :catch_39
    move-exception v0

    .line 59
    :goto_3a
    move-object/from16 v14, p5

    .line 60
    .line 61
    goto :goto_49

    .line 62
    :catch_3d
    move-exception v0

    .line 63
    :goto_3e
    move-object/from16 v14, p5

    .line 64
    .line 65
    goto :goto_4d

    .line 66
    :catch_41
    move-exception v0

    .line 67
    move-object/from16 v13, p4

    .line 68
    .line 69
    goto :goto_3a

    .line 70
    :catch_45
    move-exception v0

    .line 71
    move-object/from16 v13, p4

    .line 72
    .line 73
    goto :goto_3e

    .line 74
    :goto_49
    if-eq v2, v3, :cond_4c

    .line 75
    .line 76
    goto :goto_4f

    .line 77
    :cond_4c
    throw v0

    .line 78
    :goto_4d
    if-eq v2, v3, :cond_52

    .line 79
    .line 80
    :goto_4f
    add-int/lit8 v2, v2, 0x1

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_52
    throw v0

    .line 84
    :cond_53
    const p0, 0x7f0b0167

    .line 85
    .line 86
    .line 87
    new-array v0, v1, [Ljava/lang/Object;

    .line 88
    .line 89
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->failText(I[Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    const/4 p0, 0x0

    .line 93
    throw p0
.end method

.method public static generateKeyOnce(Ljava/io/File;[BZ)V
    .registers 9

    .line 1
    const-string v0, "RSA"

    .line 2
    .line 3
    const-string v1, "AndroidKeyStore"

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/security/KeyPairGenerator;->getInstance(Ljava/lang/String;Ljava/lang/String;)Ljava/security/KeyPairGenerator;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    new-instance v3, Landroid/security/keystore/KeyGenParameterSpec$Builder;

    .line 10
    .line 11
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->alias(Ljava/io/File;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    const/4 v5, 0x6

    .line 16
    invoke-direct {v3, v4, v5}, Landroid/security/keystore/KeyGenParameterSpec$Builder;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    const/16 v4, 0x800

    .line 20
    .line 21
    invoke-virtual {v3, v4}, Landroid/security/keystore/KeyGenParameterSpec$Builder;->setKeySize(I)Landroid/security/keystore/KeyGenParameterSpec$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    const-string v4, "SHA-256"

    .line 26
    .line 27
    const-string v5, "SHA-1"

    .line 28
    .line 29
    filled-new-array {v4, v5}, [Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {v3, v4}, Landroid/security/keystore/KeyGenParameterSpec$Builder;->setDigests([Ljava/lang/String;)Landroid/security/keystore/KeyGenParameterSpec$Builder;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    const-string v4, "PKCS1"

    .line 38
    .line 39
    filled-new-array {v4}, [Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    invoke-virtual {v3, v4}, Landroid/security/keystore/KeyGenParameterSpec$Builder;->setSignaturePaddings([Ljava/lang/String;)Landroid/security/keystore/KeyGenParameterSpec$Builder;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    const-string v4, "OAEPPadding"

    .line 48
    .line 49
    filled-new-array {v4}, [Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {v3, v4}, Landroid/security/keystore/KeyGenParameterSpec$Builder;->setEncryptionPaddings([Ljava/lang/String;)Landroid/security/keystore/KeyGenParameterSpec$Builder;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {v3, p1}, Landroid/security/keystore/KeyGenParameterSpec$Builder;->setAttestationChallenge([B)Landroid/security/keystore/KeyGenParameterSpec$Builder;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1, p2}, Landroid/security/keystore/KeyGenParameterSpec$Builder;->setIsStrongBoxBacked(Z)Landroid/security/keystore/KeyGenParameterSpec$Builder;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Landroid/security/keystore/KeyGenParameterSpec$Builder;->build()Landroid/security/keystore/KeyGenParameterSpec;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {v2, p1}, Ljava/security/KeyPairGenerator;->initialize(Ljava/security/spec/AlgorithmParameterSpec;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v2}, Ljava/security/KeyPairGenerator;->generateKeyPair()Ljava/security/KeyPair;

    .line 73
    .line 74
    .line 75
    if-eqz p2, :cond_b0

    .line 76
    .line 77
    :try_start_4c
    invoke-static {}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->getKeys()Ljava/security/KeyStore;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->alias(Ljava/io/File;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    const/4 v2, 0x0

    .line 86
    invoke-virtual {p1, p2, v2}, Ljava/security/KeyStore;->getKey(Ljava/lang/String;[C)Ljava/security/Key;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    check-cast p1, Ljava/security/PrivateKey;

    .line 94
    .line 95
    invoke-static {v0, v1}, Ljava/security/KeyFactory;->getInstance(Ljava/lang/String;Ljava/lang/String;)Ljava/security/KeyFactory;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    const-class v0, Landroid/security/keystore/KeyInfo;

    .line 100
    .line 101
    invoke-virtual {p2, p1, v0}, Ljava/security/KeyFactory;->getKeySpec(Ljava/security/Key;Ljava/lang/Class;)Ljava/security/spec/KeySpec;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    check-cast p2, Landroid/security/keystore/KeyInfo;

    .line 106
    .line 107
    invoke-interface {p1}, Ljava/security/Key;->getEncoded()[B

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    if-nez p1, :cond_97

    .line 112
    .line 113
    invoke-virtual {p2}, Landroid/security/keystore/KeyInfo;->getSecurityLevel()I

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    const/4 p2, 0x2

    .line 118
    if-ne p1, p2, :cond_97

    .line 119
    .line 120
    invoke-static {}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->getKeys()Ljava/security/KeyStore;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->alias(Ljava/io/File;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-virtual {p1, v0}, Ljava/security/KeyStore;->getCertificateChain(Ljava/lang/String;)[Ljava/security/cert/Certificate;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    if-eqz p1, :cond_8f

    .line 133
    .line 134
    array-length p1, p1

    .line 135
    if-gt p2, p1, :cond_8f

    .line 136
    .line 137
    const/16 p2, 0x9

    .line 138
    .line 139
    if-ge p1, p2, :cond_8f

    .line 140
    .line 141
    goto :goto_b0

    .line 142
    :catch_8d
    move-exception p1

    .line 143
    goto :goto_9f

    .line 144
    :cond_8f
    const-string p1, "StrongBox attestation chain is missing"

    .line 145
    .line 146
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 147
    .line 148
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    throw p2

    .line 152
    :cond_97
    const-string p1, "Requested StrongBox key was not generated in StrongBox"

    .line 153
    .line 154
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 155
    .line 156
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    throw p2
    :try_end_9f
    .catch Ljava/lang/Exception; {:try_start_4c .. :try_end_9f} :catch_8d

    .line 160
    :goto_9f
    :try_start_9f
    invoke-static {}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->getKeys()Ljava/security/KeyStore;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->alias(Ljava/io/File;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    invoke-virtual {p2, p0}, Ljava/security/KeyStore;->deleteEntry(Ljava/lang/String;)V
    :try_end_aa
    .catchall {:try_start_9f .. :try_end_aa} :catchall_ab

    .line 169
    .line 170
    .line 171
    goto :goto_af

    .line 172
    :catchall_ab
    move-exception p0

    .line 173
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 174
    .line 175
    .line 176
    :goto_af
    throw p1

    .line 177
    :cond_b0
    :goto_b0
    return-void
.end method

.method public static getKeys()Ljava/security/KeyStore;
    .registers 2

    .line 1
    const-string v0, "AndroidKeyStore"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/security/KeyStore;->getInstance(Ljava/lang/String;)Ljava/security/KeyStore;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Ljava/security/KeyStore;->load(Ljava/security/KeyStore$LoadStoreParameter;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static parseUsdtCacheExpiryMs(Lorg/json/JSONObject;)Ljava/lang/Long;
    .registers 6

    .line 1
    const-string v0, "expiresAt"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const-string v2, ""

    .line 8
    .line 9
    if-nez v1, :cond_1a

    .line 10
    .line 11
    invoke-virtual {p0, v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    invoke-static {v1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    goto :goto_1b

    .line 27
    :cond_1a
    move-object v1, v2

    .line 28
    :goto_1b
    const-string v3, "usdtClaim"

    .line 29
    .line 30
    invoke-virtual {p0, v3}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    const/4 v3, 0x0

    .line 35
    if-eqz p0, :cond_3d

    .line 36
    .line 37
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-nez v4, :cond_2b

    .line 42
    .line 43
    goto :goto_2c

    .line 44
    :cond_2b
    move-object p0, v3

    .line 45
    :goto_2c
    if-eqz p0, :cond_3d

    .line 46
    .line 47
    invoke-virtual {p0, v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    if-eqz p0, :cond_3d

    .line 52
    .line 53
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    goto :goto_3e

    .line 62
    :cond_3d
    move-object p0, v3

    .line 63
    :goto_3e
    if-nez p0, :cond_41

    .line 64
    .line 65
    goto :goto_42

    .line 66
    :cond_41
    move-object v2, p0

    .line 67
    :goto_42
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    if-nez p0, :cond_4f

    .line 72
    .line 73
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    if-nez p0, :cond_4f

    .line 78
    .line 79
    return-object v3

    .line 80
    :cond_4f
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-static {p0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    new-instance v0, Ljava/util/ArrayList;

    .line 89
    .line 90
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 91
    .line 92
    .line 93
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    :cond_60
    :goto_60
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    if-eqz v1, :cond_77

    .line 102
    .line 103
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    move-object v2, v1

    .line 108
    check-cast v2, Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    if-lez v2, :cond_60

    .line 115
    .line 116
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    goto :goto_60

    .line 120
    :cond_77
    new-instance p0, Ljava/util/ArrayList;

    .line 121
    .line 122
    invoke-static {v0}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    invoke-direct {p0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    const/4 v2, 0x0

    .line 134
    :goto_85
    if-ge v2, v1, :cond_bc

    .line 135
    .line 136
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    add-int/lit8 v2, v2, 0x1

    .line 141
    .line 142
    check-cast v3, Ljava/lang/String;

    .line 143
    .line 144
    :try_start_8f
    invoke-static {v3}, Ljava/time/Instant;->parse(Ljava/lang/CharSequence;)Ljava/time/Instant;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    invoke-virtual {v3}, Ljava/time/Instant;->toEpochMilli()J

    .line 149
    .line 150
    .line 151
    move-result-wide v3

    .line 152
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 153
    .line 154
    .line 155
    move-result-object v3
    :try_end_9b
    .catchall {:try_start_8f .. :try_end_9b} :catchall_9c

    .line 156
    goto :goto_a1

    .line 157
    :catchall_9c
    move-exception v3

    .line 158
    invoke-static {v3}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    :goto_a1
    invoke-static {v3}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 163
    .line 164
    .line 165
    move-result-object v4

    .line 166
    if-nez v4, :cond_a8

    .line 167
    .line 168
    goto :goto_ae

    .line 169
    :cond_a8
    const-wide/16 v3, -0x1

    .line 170
    .line 171
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    :goto_ae
    check-cast v3, Ljava/lang/Number;

    .line 176
    .line 177
    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    .line 178
    .line 179
    .line 180
    move-result-wide v3

    .line 181
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    goto :goto_85

    .line 189
    :cond_bc
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->minOrNull(Ljava/util/List;)Ljava/lang/Comparable;

    .line 190
    .line 191
    .line 192
    move-result-object p0

    .line 193
    check-cast p0, Ljava/lang/Long;

    .line 194
    .line 195
    return-object p0
.end method

.method public static redactCustomerInputPii(ILjava/lang/String;)Ljava/lang/String;
    .registers 5

    .line 1
    const-string v0, "[\\u0000-\\u001F\\u007F]+"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const-string v0, " "

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    const-string v1, "(?:\\+?\\d[\\d\\s.-]{7,}\\d|(?<!\\d)\\d{9,}(?!\\d))"

    .line 24
    .line 25
    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    const-string v2, "[REDACTED]"

    .line 33
    .line 34
    invoke-virtual {v1, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1, v2}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    const-string v1, "\\s+"

    .line 46
    .line 47
    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1, v0}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    invoke-static {p1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-static {p0, p1}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    return-object p0
.end method

.method public static synthetic request$default(Lcom/xuannguyen/cmtoppo/service/ServiceClient;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ZLcom/xuannguyen/cmtoppo/core/IShellBridge;I)Lorg/json/JSONObject;
    .registers 17

    .line 1
    and-int/lit8 v0, p8, 0x10

    .line 2
    .line 3
    if-eqz v0, :cond_9

    .line 4
    .line 5
    new-instance p5, Lorg/json/JSONObject;

    .line 6
    .line 7
    invoke-direct {p5}, Lorg/json/JSONObject;-><init>()V

    .line 8
    .line 9
    .line 10
    :cond_9
    move-object v5, p5

    .line 11
    and-int/lit8 p5, p8, 0x20

    .line 12
    .line 13
    if-eqz p5, :cond_f

    .line 14
    .line 15
    const/4 p6, 0x0

    .line 16
    :cond_f
    move v6, p6

    .line 17
    and-int/lit8 p5, p8, 0x40

    .line 18
    .line 19
    if-eqz p5, :cond_1c

    .line 20
    .line 21
    const/4 p5, 0x0

    .line 22
    move-object v7, p5

    .line 23
    :goto_16
    move-object v0, p0

    .line 24
    move-object v1, p1

    .line 25
    move-object v2, p2

    .line 26
    move-object v3, p3

    .line 27
    move-object v4, p4

    .line 28
    goto :goto_1e

    .line 29
    :cond_1c
    move-object v7, p7

    .line 30
    goto :goto_16

    .line 31
    :goto_1e
    invoke-virtual/range {v0 .. v7}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->request(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ZLcom/xuannguyen/cmtoppo/core/IShellBridge;)Lorg/json/JSONObject;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public static final requestOnce$trace(Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/lang/String;Ljava/io/File;JLjava/lang/String;)V
    .registers 7

    .line 1
    const-string v0, "REQUEST_TIMING owner=service stage="

    .line 2
    .line 3
    iput-object p5, p0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 4
    .line 5
    const-string p0, "request"

    .line 6
    .line 7
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_2f

    .line 12
    .line 13
    :try_start_c
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 14
    .line 15
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 16
    .line 17
    .line 18
    move-result-wide p0

    .line 19
    sub-long/2addr p0, p3

    .line 20
    new-instance p3, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p3, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string p4, " elapsedMs="

    .line 29
    .line 30
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p3, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-static {p2, p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->log$default(Ljava/io/File;Ljava/lang/String;)V
    :try_end_2a
    .catchall {:try_start_c .. :try_end_2a} :catchall_2b

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :catchall_2b
    move-exception p0

    .line 45
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 46
    .line 47
    .line 48
    :cond_2f
    return-void
.end method

.method public static retryOnTransientIo$default(Lcom/xuannguyen/cmtoppo/service/ServiceClient;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
    .registers 20

    .line 1
    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    new-instance v1, Lcom/xuannguyen/cmtoppo/service/NetworkRetryBudget;

    .line 5
    .line 6
    const-wide/16 v2, 0x7530

    .line 7
    .line 8
    const/4 v4, 0x2

    .line 9
    invoke-direct {v1, v2, v3, v4}, Lcom/xuannguyen/cmtoppo/service/NetworkRetryBudget;-><init>(JI)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    move v5, v0

    .line 14
    :goto_d
    :try_start_d
    invoke-interface/range {p1 .. p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0
    :try_end_11
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_11} :catch_12

    .line 18
    return-object v0

    .line 19
    :catch_12
    move-exception v0

    .line 20
    instance-of v2, v0, Lcom/xuannguyen/cmtoppo/service/TransientHttpException;

    .line 21
    .line 22
    if-nez v2, :cond_5d

    .line 23
    .line 24
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->isTransientNetworkError(Ljava/lang/Throwable;)Z

    .line 25
    .line 26
    .line 27
    move-result v6

    .line 28
    if-eqz v6, :cond_5d

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/service/NetworkRetryBudget;->canWait()Z

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    if-eqz v6, :cond_5d

    .line 35
    .line 36
    move-object/from16 v9, p0

    .line 37
    .line 38
    iget-object v6, v9, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->networkWaiter:Lokhttp3/ConnectionPool;

    .line 39
    .line 40
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/service/NetworkRetryBudget;->remainingMs()J

    .line 41
    .line 42
    .line 43
    move-result-wide v7

    .line 44
    move-wide v10, v7

    .line 45
    new-instance v7, Lkotlinx/coroutines/JobKt__JobKt$invokeOnCompletion$1;

    .line 46
    .line 47
    const/4 v13, 0x0

    .line 48
    const/4 v14, 0x1

    .line 49
    const/4 v8, 0x1

    .line 50
    move-wide v11, v10

    .line 51
    const-class v10, Lcom/xuannguyen/cmtoppo/service/ServiceClient;

    .line 52
    .line 53
    move-wide v15, v11

    .line 54
    const-string v11, "notifyNetworkWait"

    .line 55
    .line 56
    const-string v12, "notifyNetworkWait(Z)V"

    .line 57
    .line 58
    move-wide v3, v15

    .line 59
    const/16 v17, 0x0

    .line 60
    .line 61
    invoke-direct/range {v7 .. v14}, Lkotlinx/coroutines/JobKt__JobKt$invokeOnCompletion$1;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v6, v0, v3, v4, v7}, Lokhttp3/ConnectionPool;->awaitValidatedNetwork(Ljava/lang/Exception;JLkotlin/jvm/functions/Function1;)Lcom/xuannguyen/cmtoppo/service/NetworkWaitOutcome;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    if-eqz v3, :cond_5b

    .line 73
    .line 74
    const/4 v2, 0x1

    .line 75
    if-eq v3, v2, :cond_54

    .line 76
    .line 77
    const/4 v4, 0x2

    .line 78
    if-eq v3, v4, :cond_53

    .line 79
    .line 80
    invoke-static {}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m$1()V

    .line 81
    .line 82
    .line 83
    return-object v17

    .line 84
    :cond_53
    throw v0

    .line 85
    :cond_54
    const/4 v4, 0x2

    .line 86
    iget v0, v1, Lcom/xuannguyen/cmtoppo/service/NetworkRetryBudget;->waitsUsed:I

    .line 87
    .line 88
    add-int/2addr v0, v2

    .line 89
    iput v0, v1, Lcom/xuannguyen/cmtoppo/service/NetworkRetryBudget;->waitsUsed:I

    .line 90
    .line 91
    goto :goto_d

    .line 92
    :cond_5b
    const/4 v4, 0x2

    .line 93
    goto :goto_5f

    .line 94
    :cond_5d
    const/16 v17, 0x0

    .line 95
    .line 96
    :goto_5f
    add-int/lit8 v3, v5, 0x1

    .line 97
    .line 98
    const/4 v6, 0x3

    .line 99
    if-ge v3, v6, :cond_a0

    .line 100
    .line 101
    if-eqz v2, :cond_69

    .line 102
    .line 103
    check-cast v0, Lcom/xuannguyen/cmtoppo/service/TransientHttpException;

    .line 104
    .line 105
    goto :goto_6b

    .line 106
    :cond_69
    move-object/from16 v0, v17

    .line 107
    .line 108
    :goto_6b
    if-eqz v0, :cond_70

    .line 109
    .line 110
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/service/TransientHttpException;->retryAfterMs:Ljava/lang/Long;

    .line 111
    .line 112
    goto :goto_72

    .line 113
    :cond_70
    move-object/from16 v0, v17

    .line 114
    .line 115
    :goto_72
    if-eqz v0, :cond_81

    .line 116
    .line 117
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 118
    .line 119
    .line 120
    move-result-wide v6

    .line 121
    const-wide/16 v8, 0x0

    .line 122
    .line 123
    const-wide/16 v10, 0x7530

    .line 124
    .line 125
    invoke-static/range {v6 .. v11}, Lkotlin/UnsignedKt;->coerceIn(JJJ)J

    .line 126
    .line 127
    .line 128
    move-result-wide v5

    .line 129
    goto :goto_94

    .line 130
    :cond_81
    const-wide/16 v6, 0x1f4

    .line 131
    .line 132
    const-wide/16 v8, 0xfa

    .line 133
    .line 134
    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->min(JJ)J

    .line 135
    .line 136
    .line 137
    move-result-wide v11

    .line 138
    const/16 v13, 0x8

    .line 139
    .line 140
    const-wide/16 v6, 0x3e8

    .line 141
    .line 142
    const-wide/16 v8, 0x3a98

    .line 143
    .line 144
    const/4 v10, 0x0

    .line 145
    invoke-static/range {v5 .. v13}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->fullJitterDelayMs$default(IJJLjava/util/Random;JI)J

    .line 146
    .line 147
    .line 148
    move-result-wide v5

    .line 149
    :goto_94
    const-wide/16 v7, 0x0

    .line 150
    .line 151
    cmp-long v0, v5, v7

    .line 152
    .line 153
    if-lez v0, :cond_9d

    .line 154
    .line 155
    invoke-static {v5, v6}, Ljava/lang/Thread;->sleep(J)V

    .line 156
    .line 157
    .line 158
    :cond_9d
    move v5, v3

    .line 159
    goto/16 :goto_d

    .line 160
    .line 161
    :cond_a0
    throw v0
.end method

.method public static runtimeCatalogFetch$default(Lcom/xuannguyen/cmtoppo/service/ServiceClient;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lcom/xuannguyen/cmtoppo/service/RuntimeCatalogFetch;
    .registers 14

    .line 1
    and-int/lit8 p2, p8, 0x40

    .line 2
    .line 3
    const-string v0, "lite"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz p2, :cond_9

    .line 7
    .line 8
    move-object p2, v1

    .line 9
    goto :goto_a

    .line 10
    :cond_9
    move-object p2, v0

    .line 11
    :goto_a
    and-int/lit16 p8, p8, 0x80

    .line 12
    .line 13
    if-eqz p8, :cond_f

    .line 14
    .line 15
    move-object p7, v1

    .line 16
    :cond_f
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    if-eqz p4, :cond_1e

    .line 23
    .line 24
    invoke-static {p4}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 25
    .line 26
    .line 27
    move-result p8

    .line 28
    if-nez p8, :cond_1e

    .line 29
    .line 30
    goto :goto_1f

    .line 31
    :cond_1e
    move-object p4, v1

    .line 32
    :goto_1f
    if-eqz p4, :cond_45

    .line 33
    .line 34
    sget-object p8, Lcom/xuannguyen/cmtoppo/core/OemModelsKt;->oemModels:Ljava/util/List;

    .line 35
    .line 36
    if-eqz p8, :cond_2c

    .line 37
    .line 38
    invoke-interface {p8}, Ljava/util/Collection;->isEmpty()Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_2c

    .line 43
    .line 44
    goto :goto_45

    .line 45
    :cond_2c
    invoke-interface {p8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object p8

    .line 49
    :cond_30
    invoke-interface {p8}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_45

    .line 54
    .line 55
    invoke-interface {p8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/OemModel;

    .line 60
    .line 61
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/OemModel;->id:Ljava/lang/String;

    .line 62
    .line 63
    invoke-static {v2, p4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_30

    .line 68
    .line 69
    goto :goto_46

    .line 70
    :cond_45
    :goto_45
    move-object p4, v1

    .line 71
    :goto_46
    const-string p8, ""

    .line 72
    .line 73
    if-nez p4, :cond_4b

    .line 74
    .line 75
    move-object p4, p8

    .line 76
    :cond_4b
    const-string v2, "https://"

    .line 77
    .line 78
    const-string v3, "https://cmtapp.choimaytau.com"

    .line 79
    .line 80
    const/4 v4, 0x0

    .line 81
    invoke-static {v3, v2, v4}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    if-eqz v2, :cond_10e

    .line 86
    .line 87
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result p2

    .line 91
    if-eqz p2, :cond_5f

    .line 92
    .line 93
    const-string p2, "&mode=lite"

    .line 94
    .line 95
    goto :goto_60

    .line 96
    :cond_5f
    move-object p2, p8

    .line 97
    :goto_60
    if-eqz p7, :cond_70

    .line 98
    .line 99
    invoke-static {p7}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_69

    .line 104
    .line 105
    goto :goto_70

    .line 106
    :cond_69
    const-string v0, "&flow="

    .line 107
    .line 108
    invoke-virtual {v0, p7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p7

    .line 112
    goto :goto_71

    .line 113
    :cond_70
    :goto_70
    move-object p7, p8

    .line 114
    :goto_71
    const/4 v0, 0x1

    .line 115
    new-array v0, v0, [C

    .line 116
    .line 117
    const/16 v1, 0x2f

    .line 118
    .line 119
    aput-char v1, v0, v4

    .line 120
    .line 121
    invoke-static {v3, v0}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/String;[C)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    if-lez v1, :cond_89

    .line 130
    .line 131
    const-string v1, "&device="

    .line 132
    .line 133
    invoke-virtual {v1, p4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p4

    .line 137
    goto :goto_8a

    .line 138
    :cond_89
    move-object p4, p8

    .line 139
    :goto_8a
    const-string v1, "CN"

    .line 140
    .line 141
    invoke-static {p3, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    if-nez v1, :cond_9d

    .line 146
    .line 147
    const-string v1, "GLO"

    .line 148
    .line 149
    invoke-static {p3, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    if-eqz v1, :cond_9b

    .line 154
    .line 155
    goto :goto_9d

    .line 156
    :cond_9b
    move-object p3, p8

    .line 157
    goto :goto_a3

    .line 158
    :cond_9d
    :goto_9d
    const-string v1, "&region="

    .line 159
    .line 160
    invoke-static {v1, p3}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p3

    .line 164
    :goto_a3
    if-eqz p5, :cond_b4

    .line 165
    .line 166
    const-string v1, "^\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}$"

    .line 167
    .line 168
    invoke-static {v1, p5}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    if-eqz v1, :cond_b4

    .line 173
    .line 174
    const-string v1, "&family="

    .line 175
    .line 176
    invoke-virtual {v1, p5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object p5

    .line 180
    goto :goto_b5

    .line 181
    :cond_b4
    move-object p5, p8

    .line 182
    :goto_b5
    const-string v1, "ue"

    .line 183
    .line 184
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/UeCatalog;->enabled(Ljava/lang/String;)Z

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    if-eqz v1, :cond_bf

    .line 189
    .line 190
    const-string p8, "&envelope=1"

    .line 191
    .line 192
    :cond_bf
    new-instance v1, Ljava/lang/StringBuilder;

    .line 193
    .line 194
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    const-string v0, "/api/cmt/runtime?engine=3&installation="

    .line 201
    .line 202
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    const-string p1, "&client=709&channel=ue"

    .line 209
    .line 210
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    invoke-static {v1, p3, p5, p2, p7}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v1, p8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    if-eqz p6, :cond_f4

    .line 227
    .line 228
    invoke-static {p6}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 229
    .line 230
    .line 231
    move-result p2

    .line 232
    if-eqz p2, :cond_ea

    .line 233
    .line 234
    goto :goto_f4

    .line 235
    :cond_ea
    const-string p2, "If-None-Match"

    .line 236
    .line 237
    invoke-static {p2, p6}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    .line 238
    .line 239
    .line 240
    move-result-object p2

    .line 241
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 242
    .line 243
    .line 244
    goto :goto_f6

    .line 245
    :cond_f4
    :goto_f4
    sget-object p2, Lkotlin/collections/EmptyMap;->INSTANCE:Lkotlin/collections/EmptyMap;

    .line 246
    .line 247
    :goto_f6
    new-instance p3, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda11;

    .line 248
    .line 249
    const/4 p4, 0x5

    .line 250
    invoke-direct {p3, p4}, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda11;-><init>(B)V

    .line 251
    .line 252
    .line 253
    iput-object p0, p3, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda11;->f$0:Ljava/lang/Object;

    .line 254
    .line 255
    iput-object p1, p3, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda11;->f$1:Ljava/lang/Object;

    .line 256
    .line 257
    iput-object p2, p3, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda11;->f$2:Ljava/lang/Object;

    .line 258
    .line 259
    iput-object p6, p3, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda11;->f$3:Ljava/lang/Object;

    .line 260
    .line 261
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 262
    .line 263
    .line 264
    invoke-static {p0, p3}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->retryOnTransientIo$default(Lcom/xuannguyen/cmtoppo/service/ServiceClient;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object p0

    .line 268
    check-cast p0, Lcom/xuannguyen/cmtoppo/service/RuntimeCatalogFetch;

    .line 269
    .line 270
    return-object p0

    .line 271
    :cond_10e
    const-string p0, "Check failed."

    .line 272
    .line 273
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    return-object v1
.end method

.method public static submitVivoRfDiagnosisVerify$default(Lcom/xuannguyen/cmtoppo/service/ServiceClient;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;)Lorg/json/JSONObject;
    .registers 9

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const-string v0, "vivo/rf-diagnose/"

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    :try_start_c
    invoke-static {p1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 22
    .line 23
    invoke-virtual {p1, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    invoke-static {p2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-virtual {p2, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    invoke-static {p3}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 46
    .line 47
    .line 48
    move-result-object p3

    .line 49
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    const-string v2, "^[0-9a-f]{12}$"

    .line 54
    .line 55
    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-eqz v2, :cond_b9

    .line 71
    .line 72
    const-string v2, "^[a-f0-9]{64}$"

    .line 73
    .line 74
    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v2, p2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-eqz v2, :cond_b9

    .line 90
    .line 91
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    if-nez v2, :cond_61

    .line 96
    .line 97
    goto :goto_b9

    .line 98
    :cond_61
    sget-object v2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 99
    .line 100
    invoke-virtual {p3, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    array-length v2, v2

    .line 108
    const/16 v3, 0x6000

    .line 109
    .line 110
    if-lt v2, v3, :cond_70

    .line 111
    .line 112
    goto :goto_b9

    .line 113
    :cond_70
    new-instance v2, Lorg/json/JSONObject;

    .line 114
    .line 115
    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    .line 116
    .line 117
    .line 118
    const-string v3, "deviceHash"

    .line 119
    .line 120
    invoke-virtual {v2, v3, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 121
    .line 122
    .line 123
    move-result-object p2

    .line 124
    const-string v2, "verify"

    .line 125
    .line 126
    new-instance v3, Lorg/json/JSONObject;

    .line 127
    .line 128
    invoke-direct {v3, p3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p2, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    const-string p3, "awaitUserConfirm"

    .line 136
    .line 137
    const/4 v2, 0x1

    .line 138
    invoke-virtual {p2, p3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    if-eqz p4, :cond_a0

    .line 143
    .line 144
    const-string p3, "licenseWire"

    .line 145
    .line 146
    iget-object v2, p4, Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;->wire:Ljava/lang/String;

    .line 147
    .line 148
    invoke-virtual {p2, p3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 149
    .line 150
    .line 151
    const-string p3, "licenseSigB64"

    .line 152
    .line 153
    iget-object p4, p4, Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;->signatureB64:Ljava/lang/String;

    .line 154
    .line 155
    invoke-virtual {p2, p3, p4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 156
    .line 157
    .line 158
    goto :goto_a0

    .line 159
    :catchall_9e
    move-exception p0

    .line 160
    goto :goto_bb

    .line 161
    :cond_a0
    :goto_a0
    new-instance p3, Ljava/lang/StringBuilder;

    .line 162
    .line 163
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    const-string p1, "/verify"

    .line 170
    .line 171
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0, p1, p2, v1}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->post$app(Ljava/lang/String;Lorg/json/JSONObject;Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;)Lorg/json/JSONObject;

    .line 182
    .line 183
    .line 184
    move-result-object p0
    :try_end_b8
    .catchall {:try_start_c .. :try_end_b8} :catchall_9e

    .line 185
    goto :goto_bf

    .line 186
    :cond_b9
    :goto_b9
    move-object p0, v1

    .line 187
    goto :goto_bf

    .line 188
    :goto_bb
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    :goto_bf
    instance-of p1, p0, Lkotlin/Result$Failure;

    .line 193
    .line 194
    if-eqz p1, :cond_c4

    .line 195
    .line 196
    goto :goto_c5

    .line 197
    :cond_c4
    move-object v1, p0

    .line 198
    :goto_c5
    check-cast v1, Lorg/json/JSONObject;

    .line 199
    .line 200
    return-object v1
.end method

.method public static submitVivoRfDiagnosticSnapshot$default(Lcom/xuannguyen/cmtoppo/service/ServiceClient;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;ZLjava/lang/String;I)Ljava/lang/String;
    .registers 12

    .line 1
    and-int/lit8 p6, p6, 0x8

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p6, :cond_6

    .line 5
    .line 6
    move p4, v0

    .line 7
    :cond_6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {p1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    sget-object p6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 28
    .line 29
    invoke-virtual {p1, p6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const-string v1, "^[a-f0-9]{64}$"

    .line 34
    .line 35
    invoke-static {p1, v1, p1}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m$1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    const/4 v2, 0x0

    .line 40
    if-eqz v1, :cond_d2

    .line 41
    .line 42
    invoke-static {p2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    const-string v3, "RF_DIAG_INVALID"

    .line 55
    .line 56
    if-lez v1, :cond_ce

    .line 57
    .line 58
    sget-object v1, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 59
    .line 60
    invoke-virtual {p2, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    array-length v1, v1

    .line 68
    const/16 v4, 0x6000

    .line 69
    .line 70
    if-ge v1, v4, :cond_ce

    .line 71
    .line 72
    const/16 v1, 0x118

    .line 73
    .line 74
    invoke-static {v1, p5}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->redactCustomerInputPii(ILjava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p5

    .line 78
    new-instance v1, Lorg/json/JSONObject;

    .line 79
    .line 80
    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 81
    .line 82
    .line 83
    const-string v4, "deviceHash"

    .line 84
    .line 85
    invoke-virtual {v1, v4, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    const-string v1, "clientProbeUiV"

    .line 90
    .line 91
    const/4 v4, 0x3

    .line 92
    invoke-virtual {p1, v1, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    new-instance v1, Lorg/json/JSONObject;

    .line 97
    .line 98
    invoke-direct {v1, p2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    const-string p2, "snapshot"

    .line 102
    .line 103
    invoke-virtual {p1, p2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    const/4 p2, 0x1

    .line 108
    if-eqz p4, :cond_72

    .line 109
    .line 110
    const-string p4, "deepReoptimize"

    .line 111
    .line 112
    invoke-virtual {p1, p4, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 113
    .line 114
    .line 115
    :cond_72
    const-string p4, "supportsProbeLoop"

    .line 116
    .line 117
    invoke-virtual {p1, p4, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 118
    .line 119
    .line 120
    const-string p4, "interactiveSupported"

    .line 121
    .line 122
    invoke-virtual {p1, p4, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 123
    .line 124
    .line 125
    invoke-virtual {p5}, Ljava/lang/String;->length()I

    .line 126
    .line 127
    .line 128
    move-result p2

    .line 129
    const/4 p4, 0x2

    .line 130
    if-lt p2, p4, :cond_88

    .line 131
    .line 132
    const-string p2, "userSymptom"

    .line 133
    .line 134
    invoke-virtual {p1, p2, p5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 135
    .line 136
    .line 137
    :cond_88
    if-eqz p3, :cond_98

    .line 138
    .line 139
    const-string p2, "licenseWire"

    .line 140
    .line 141
    iget-object p4, p3, Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;->wire:Ljava/lang/String;

    .line 142
    .line 143
    invoke-virtual {p1, p2, p4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 144
    .line 145
    .line 146
    const-string p2, "licenseSigB64"

    .line 147
    .line 148
    iget-object p3, p3, Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;->signatureB64:Ljava/lang/String;

    .line 149
    .line 150
    invoke-virtual {p1, p2, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 151
    .line 152
    .line 153
    :cond_98
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 154
    .line 155
    .line 156
    const-string p2, "vivo/rf-diagnose"

    .line 157
    .line 158
    invoke-virtual {p0, p2, p1, v2}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->post$app(Ljava/lang/String;Lorg/json/JSONObject;Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;)Lorg/json/JSONObject;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    const-string p1, "diagId"

    .line 163
    .line 164
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 169
    .line 170
    .line 171
    invoke-static {p1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    invoke-virtual {p1, p6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 184
    .line 185
    .line 186
    const-string p2, "ok"

    .line 187
    .line 188
    invoke-virtual {p0, p2, v0}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 189
    .line 190
    .line 191
    move-result p0

    .line 192
    if-eqz p0, :cond_ca

    .line 193
    .line 194
    const-string p0, "^[0-9a-f]{12}$"

    .line 195
    .line 196
    invoke-static {p0, p1}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 197
    .line 198
    .line 199
    move-result p0

    .line 200
    if-eqz p0, :cond_ca

    .line 201
    .line 202
    return-object p1

    .line 203
    :cond_ca
    invoke-static {v3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    return-object v2

    .line 207
    :cond_ce
    invoke-static {v3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    return-object v2

    .line 211
    :cond_d2
    const-string p0, "DEVICE_HASH_INVALID"

    .line 212
    .line 213
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    return-object v2
.end method

.method public static submitVivoRfUserReply$default(Lcom/xuannguyen/cmtoppo/service/ServiceClient;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;ZI)Lorg/json/JSONObject;
    .registers 16

    .line 1
    and-int/lit8 v0, p11, 0x4

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_6

    .line 5
    .line 6
    move-object p3, v1

    .line 7
    :cond_6
    and-int/lit8 v0, p11, 0x20

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v0, :cond_c

    .line 11
    .line 12
    move p6, v2

    .line 13
    :cond_c
    and-int/lit8 v0, p11, 0x40

    .line 14
    .line 15
    if-eqz v0, :cond_11

    .line 16
    .line 17
    move p7, v2

    .line 18
    :cond_11
    and-int/lit16 v0, p11, 0x80

    .line 19
    .line 20
    if-eqz v0, :cond_16

    .line 21
    .line 22
    move-object p8, v1

    .line 23
    :cond_16
    and-int/lit16 p11, p11, 0x200

    .line 24
    .line 25
    if-eqz p11, :cond_1b

    .line 26
    .line 27
    move p10, v2

    .line 28
    :cond_1b
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    const-string p11, "vivo/rf-diagnose/"

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    :try_start_26
    invoke-static {p1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 48
    .line 49
    invoke-virtual {p1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    invoke-static {p2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    invoke-virtual {p2, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    const-string v0, "^[0-9a-f]{12}$"

    .line 72
    .line 73
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-eqz v0, :cond_133

    .line 89
    .line 90
    const-string v0, "^[a-f0-9]{64}$"

    .line 91
    .line 92
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, p2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-nez v0, :cond_6e

    .line 108
    .line 109
    goto/16 :goto_133

    .line 110
    .line 111
    :cond_6e
    const/16 v0, 0x140

    .line 112
    .line 113
    invoke-static {v0, p4}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->redactCustomerInputPii(ILjava/lang/String;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p4

    .line 117
    new-instance v0, Lorg/json/JSONObject;

    .line 118
    .line 119
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 120
    .line 121
    .line 122
    const-string v3, "deviceHash"

    .line 123
    .line 124
    invoke-virtual {v0, v3, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    const-string v0, "resolved"

    .line 129
    .line 130
    invoke-virtual {p2, v0, p5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    if-eqz p3, :cond_93

    .line 135
    .line 136
    invoke-static {p3}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 137
    .line 138
    .line 139
    move-result-object p3

    .line 140
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p3
    :try_end_8f
    .catchall {:try_start_26 .. :try_end_8f} :catchall_90

    .line 144
    goto :goto_94

    .line 145
    :catchall_90
    move-exception p0

    .line 146
    goto/16 :goto_135

    .line 147
    .line 148
    :cond_93
    move-object p3, v1

    .line 149
    :goto_94
    const-string p5, ""

    .line 150
    .line 151
    if-nez p3, :cond_99

    .line 152
    .line 153
    move-object p3, p5

    .line 154
    :cond_99
    const/16 v0, 0x20

    .line 155
    .line 156
    :try_start_9b
    invoke-static {v0, p3}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object p3

    .line 160
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    if-lez v0, :cond_aa

    .line 165
    .line 166
    const-string v0, "selectedOptionId"

    .line 167
    .line 168
    invoke-virtual {p2, v0, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 169
    .line 170
    .line 171
    :cond_aa
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    .line 172
    .line 173
    .line 174
    move-result p3

    .line 175
    if-lez p3, :cond_b5

    .line 176
    .line 177
    const-string p3, "freeText"

    .line 178
    .line 179
    invoke-virtual {p2, p3, p4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 180
    .line 181
    .line 182
    :cond_b5
    const/4 p3, 0x1

    .line 183
    if-eqz p6, :cond_bd

    .line 184
    .line 185
    const-string p4, "autoTimeout"

    .line 186
    .line 187
    invoke-virtual {p2, p4, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 188
    .line 189
    .line 190
    :cond_bd
    if-eqz p7, :cond_c4

    .line 191
    .line 192
    const-string p4, "grantVoiceCallConsent"

    .line 193
    .line 194
    invoke-virtual {p2, p4, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 195
    .line 196
    .line 197
    :cond_c4
    if-eqz p10, :cond_cb

    .line 198
    .line 199
    const-string p4, "isFollowUp"

    .line 200
    .line 201
    invoke-virtual {p2, p4, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 202
    .line 203
    .line 204
    :cond_cb
    if-eqz p8, :cond_d6

    .line 205
    .line 206
    invoke-static {p8}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 207
    .line 208
    .line 209
    move-result-object p3

    .line 210
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object p3

    .line 214
    goto :goto_d7

    .line 215
    :cond_d6
    move-object p3, v1

    .line 216
    :goto_d7
    if-nez p3, :cond_da

    .line 217
    .line 218
    goto :goto_db

    .line 219
    :cond_da
    move-object p5, p3

    .line 220
    :goto_db
    const-string p3, "{"

    .line 221
    .line 222
    invoke-static {p5, p3, v2}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 223
    .line 224
    .line 225
    move-result p3

    .line 226
    if-eqz p3, :cond_10a

    .line 227
    .line 228
    sget-object p3, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 229
    .line 230
    invoke-virtual {p5, p3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 231
    .line 232
    .line 233
    move-result-object p3

    .line 234
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 235
    .line 236
    .line 237
    array-length p3, p3
    :try_end_ed
    .catchall {:try_start_9b .. :try_end_ed} :catchall_90

    .line 238
    const/16 p4, 0x4800

    .line 239
    .line 240
    if-ge p3, p4, :cond_10a

    .line 241
    .line 242
    :try_start_f1
    new-instance p3, Lorg/json/JSONObject;

    .line 243
    .line 244
    invoke-direct {p3, p5}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_f6
    .catchall {:try_start_f1 .. :try_end_f6} :catchall_f7

    .line 245
    .line 246
    .line 247
    goto :goto_fc

    .line 248
    :catchall_f7
    move-exception p3

    .line 249
    :try_start_f8
    invoke-static {p3}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 250
    .line 251
    .line 252
    move-result-object p3

    .line 253
    :goto_fc
    instance-of p4, p3, Lkotlin/Result$Failure;

    .line 254
    .line 255
    if-eqz p4, :cond_101

    .line 256
    .line 257
    move-object p3, v1

    .line 258
    :cond_101
    check-cast p3, Lorg/json/JSONObject;

    .line 259
    .line 260
    if-eqz p3, :cond_10a

    .line 261
    .line 262
    const-string p4, "freshSnapshot"

    .line 263
    .line 264
    invoke-virtual {p2, p4, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 265
    .line 266
    .line 267
    :cond_10a
    if-eqz p9, :cond_11a

    .line 268
    .line 269
    const-string p3, "licenseWire"

    .line 270
    .line 271
    iget-object p4, p9, Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;->wire:Ljava/lang/String;

    .line 272
    .line 273
    invoke-virtual {p2, p3, p4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 274
    .line 275
    .line 276
    const-string p3, "licenseSigB64"

    .line 277
    .line 278
    iget-object p4, p9, Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;->signatureB64:Ljava/lang/String;

    .line 279
    .line 280
    invoke-virtual {p2, p3, p4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 281
    .line 282
    .line 283
    :cond_11a
    new-instance p3, Ljava/lang/StringBuilder;

    .line 284
    .line 285
    invoke-direct {p3, p11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    const-string p1, "/user-reply"

    .line 292
    .line 293
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object p1

    .line 300
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 301
    .line 302
    .line 303
    invoke-virtual {p0, p1, p2, v1}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->post$app(Ljava/lang/String;Lorg/json/JSONObject;Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;)Lorg/json/JSONObject;

    .line 304
    .line 305
    .line 306
    move-result-object p0
    :try_end_132
    .catchall {:try_start_f8 .. :try_end_132} :catchall_90

    .line 307
    goto :goto_139

    .line 308
    :cond_133
    :goto_133
    move-object p0, v1

    .line 309
    goto :goto_139

    .line 310
    :goto_135
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 311
    .line 312
    .line 313
    move-result-object p0

    .line 314
    :goto_139
    instance-of p1, p0, Lkotlin/Result$Failure;

    .line 315
    .line 316
    if-eqz p1, :cond_13e

    .line 317
    .line 318
    goto :goto_13f

    .line 319
    :cond_13e
    move-object v1, p0

    .line 320
    :goto_13f
    check-cast v1, Lorg/json/JSONObject;

    .line 321
    .line 322
    return-object v1
.end method


# virtual methods
.method public final deploy(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/core/IShellBridge;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 63

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v0, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p6

    move-object/from16 v6, p7

    iget-object v10, v1, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->app:Landroid/app/Application;

    instance-of v7, v6, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;

    if-eqz v7, :cond_24

    move-object v7, v6

    check-cast v7, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;

    iget v8, v7, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->label:I

    const/high16 v9, -0x80000000

    and-int v11, v8, v9

    if-eqz v11, :cond_24

    sub-int/2addr v8, v9

    iput v8, v7, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->label:I

    :goto_22
    move-object v11, v7

    goto :goto_2a

    :cond_24
    new-instance v7, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;

    invoke-direct {v7, v1, v6}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;-><init>(Lcom/xuannguyen/cmtoppo/service/ServiceClient;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    goto :goto_22

    :goto_2a
    iget-object v6, v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->result:Ljava/lang/Object;

    .line 1
    sget-object v12, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 2
    iget v7, v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->label:I

    const-string v13, "cleanup"

    const/4 v14, 0x2

    const/4 v15, 0x0

    const/4 v8, 0x1

    const/4 v9, 0x0

    if-eqz v7, :cond_74

    if-eq v7, v8, :cond_58

    if-ne v7, v14, :cond_52

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$36:Ljava/io/File;

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$35:Ljava/io/File;

    iget-object v3, v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$33:[B

    iget-object v4, v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$32:[B

    iget-object v5, v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$24:[B

    iget-object v0, v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$3:Ljava/lang/String;

    iget-object v7, v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$0:Ljava/io/File;

    :try_start_4a
    invoke-static {v6}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_4d
    .catchall {:try_start_4a .. :try_end_4d} :catchall_4f

    goto/16 :goto_74d

    :catchall_4f
    move-exception v0

    goto/16 :goto_79c

    :cond_52
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    return-object v9

    :cond_58
    iget-object v0, v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$8:Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda12;

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$5:Lkotlin/coroutines/jvm/internal/SuspendLambda;

    check-cast v2, Lkotlin/jvm/functions/Function1;

    iget-object v3, v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$4:Ljava/lang/String;

    iget-object v4, v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$3:Ljava/lang/String;

    iget-object v5, v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    iget-object v7, v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$0:Ljava/io/File;

    invoke-static {v6}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    move-object/from16 p7, v5

    move-object v5, v2

    move-object v2, v7

    move-object v7, v3

    move-object/from16 v3, p7

    move-object/from16 p7, v9

    goto/16 :goto_11d

    :cond_74
    invoke-static {v6}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 3
    invoke-static {v4, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_a3

    new-instance v6, Lcom/xuannguyen/cmtoppo/core/JobStore;

    invoke-virtual {v2}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct {v6, v3, v7}, Lcom/xuannguyen/cmtoppo/core/JobStore;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)V

    invoke-virtual {v6, v2}, Lcom/xuannguyen/cmtoppo/core/JobStore;->canCleanupSnapshot(Ljava/io/File;)Z

    move-result v6

    if-eqz v6, :cond_9a

    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v0, v6}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->running(Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_9a

    goto :goto_a3

    :cond_9a
    const v0, 0x7f0b012c

    .line 4
    new-array v1, v15, [Ljava/lang/Object;

    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->failText(I[Ljava/lang/Object;)V

    throw v9

    .line 5
    :cond_a3
    :goto_a3
    const-string v6, "ue"

    invoke-static {v6}, Lcom/xuannguyen/cmtoppo/core/UeCatalog;->enabled(Ljava/lang/String;)Z

    move-result v6

    const-string v7, ""

    if-eqz v6, :cond_dc

    .line 6
    new-instance v6, Lcom/xuannguyen/cmtoppo/ErrorState;

    move-object/from16 p7, v9

    new-instance v9, Ljava/io/File;

    invoke-virtual {v10}, Landroid/content/Context;->getNoBackupFilesDir()Ljava/io/File;

    move-result-object v14

    const-string v15, "ue-catalog"

    invoke-direct {v9, v14, v15}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-direct {v6, v9}, Lcom/xuannguyen/cmtoppo/ErrorState;-><init>(Ljava/io/File;)V

    .line 7
    invoke-static {}, Ljava/util/Base64;->getDecoder()Ljava/util/Base64$Decoder;

    move-result-object v9

    const-string v14, "MIIBojANBgkqhkiG9w0BAQEFAAOCAY8AMIIBigKCAYEAn4xvRKg2xyWu1cf8bgc1YH0ADMwHRTRE5Yz+hTxLegFqKAPQjSZqyM7TZG094vkWysDGVQyuMyqF5b/rc5IpzUeHUShR39DfzJYTMRMJPdb3M/8cwuq4zIzRBOrglrGKrmDrQQc/CaOSiZFHwAL/uHx3aqyxewDY4QRYrtNrQbhxXqXuz37JdGpP6CWzHZKlBy6TLvtNp9FX2efCYfDo07YUmVKvL2ZyOf1QVNqviyYICnBr8c58OJ4N/ZigcjcJJcodCxyQfEf90fLvBhuj5iKuAsmxg+/He9+LezaZvF/nt8Gn3D5eQLpbUrsCZPKejvPz7QMpEf4yDKbi6BJlL4a+Ht2gJzNcnrrUjt5an90Np3kLn2PFeoVyrzMh7yZqg+tpBk/iMl2TluGksGZ0ZzmcXDjwlq4xBwwI+EJHc0c8nBScCDtGXQzlbudzuKvjfUX2rIR3yoqs46i+vSqd6V745CyQDU6y068nDP7+WXAHo0Rbbnl6JuCkSCJQlzuJAgMBAAE="

    invoke-virtual {v9, v14}, Ljava/util/Base64$Decoder;->decode(Ljava/lang/String;)[B

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/time/Instant;->now()Ljava/time/Instant;

    move-result-object v14

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v6, v9, v14}, Lcom/xuannguyen/cmtoppo/ErrorState;->rawCachedRuntime([BLjava/time/Instant;)Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_da

    goto :goto_de

    :cond_da
    move-object v7, v6

    goto :goto_de

    :cond_dc
    move-object/from16 p7, v9

    .line 8
    :goto_de
    new-instance v6, Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda12;

    invoke-direct {v6, v8}, Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda12;-><init>(B)V

    iput-object v7, v6, Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda12;->f$1:Ljava/lang/String;

    iput-object v3, v6, Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda12;->f$0:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 9
    :try_start_ea
    invoke-virtual {v6, v0}, Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda12;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;
    :try_end_f0
    .catch Landroid/os/DeadObjectException; {:try_start_ea .. :try_end_f0} :catch_f9

    move-object v14, v0

    move-object v15, v4

    move-object/from16 v19, v7

    move-object/from16 v4, p5

    :goto_f6
    move-object/from16 v27, v5

    goto :goto_12c

    :catch_f9
    move-exception v0

    if-eqz v5, :cond_990

    .line 10
    iput-object v2, v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$0:Ljava/io/File;

    iput-object v3, v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    iput-object v4, v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$3:Ljava/lang/String;

    move-object/from16 v7, p5

    iput-object v7, v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$4:Ljava/lang/String;

    move-object v0, v5

    check-cast v0, Lkotlin/coroutines/jvm/internal/SuspendLambda;

    iput-object v0, v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$5:Lkotlin/coroutines/jvm/internal/SuspendLambda;

    iput-object v6, v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$8:Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda12;

    iput v8, v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->label:I

    invoke-interface {v5, v11}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v12, :cond_118

    move-object v7, v12

    goto/16 :goto_746

    :cond_118
    move-object/from16 v54, v6

    move-object v6, v0

    move-object/from16 v0, v54

    .line 11
    :goto_11d
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 12
    invoke-interface {v0, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    move-object v15, v4

    move-object v14, v6

    move-object v4, v7

    move-object/from16 v19, v9

    move-object v6, v0

    goto :goto_f6

    .line 13
    :goto_12c
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

    .line 14
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v17

    const-wide/16 v24, 0x3e8

    div-long v20, v17, v24

    .line 15
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v5, v3, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    const-string v0, "check-root"

    .line 17
    invoke-virtual {v15, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    .line 18
    const-string v7, "worker-access"

    .line 19
    invoke-virtual {v15, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v7

    .line 20
    const-string v9, "boot-check"

    invoke-virtual {v15, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v17

    if-nez v17, :cond_162

    if-eqz v7, :cond_15e

    goto :goto_162

    :cond_15e
    move/from16 p1, v7

    const/4 v7, 0x0

    goto :goto_165

    :cond_162
    :goto_162
    move/from16 p1, v7

    move v7, v8

    .line 21
    :goto_165
    const-string v26, "root"

    if-nez v0, :cond_16f

    if-eqz v7, :cond_16c

    goto :goto_16f

    :cond_16c
    move-object/from16 v28, v15

    goto :goto_171

    :cond_16f
    :goto_16f
    move-object/from16 v28, v26

    .line 22
    :goto_171
    const-string v8, "boot_count"

    const-string v17, "Check failed."

    move/from16 p3, v0

    if-eqz p1, :cond_19a

    .line 23
    const-string v0, "6791dc93f3b637c2285a494796376819bfa8aaaac1075392bda254d7bea9cd01"

    .line 24
    invoke-virtual {v4, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_196

    .line 25
    invoke-static/range {p7 .. p7}, Lcom/xuannguyen/cmtoppo/DeviceKt;->readDeviceInfo(Landroid/content/Context;)Lcom/xuannguyen/cmtoppo/DeviceInfo;

    move-result-object v0

    move-object/from16 p4, v6

    .line 26
    invoke-virtual {v10}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v6

    move-object/from16 v30, v10

    const/4 v10, -0x1

    invoke-static {v6, v8, v10}, Landroid/provider/Settings$Global;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    move-result v6

    .line 27
    invoke-static {v2, v3, v0, v6}, Landroidx/tracing/Trace;->receipt(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;I)Lorg/json/JSONObject;

    goto :goto_19f

    .line 28
    :cond_196
    invoke-static/range {v17 .. v17}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    return-object p7

    :cond_19a
    move-object/from16 p4, v6

    move-object/from16 v30, v10

    const/4 v10, -0x1

    .line 29
    :goto_19f
    invoke-virtual {v15, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1c6

    .line 30
    invoke-static/range {p7 .. p7}, Lcom/xuannguyen/cmtoppo/DeviceKt;->readDeviceInfo(Landroid/content/Context;)Lcom/xuannguyen/cmtoppo/DeviceInfo;

    move-result-object v0

    .line 31
    invoke-virtual/range {v30 .. v30}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v6

    invoke-static {v6, v8, v10}, Landroid/provider/Settings$Global;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    move-result v6

    .line 32
    invoke-static {v2, v3, v0, v6}, Landroidx/compose/ui/unit/DpKt;->receipt(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;I)Lorg/json/JSONObject;

    move-result-object v0

    .line 33
    const-string v6, "planSha256"

    invoke-virtual {v0, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1c2

    goto :goto_1c8

    :cond_1c2
    invoke-static/range {v17 .. v17}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    return-object p7

    :cond_1c6
    move-object/from16 v0, p7

    .line 34
    :goto_1c8
    const-string v10, "license.sig"

    const-string v6, "license.wire"

    if-eqz p3, :cond_301

    if-eqz v5, :cond_2fb

    .line 35
    invoke-virtual/range {v30 .. v30}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v9

    move-object/from16 v31, v12

    const/4 v12, -0x1

    invoke-static {v9, v8, v12}, Landroid/provider/Settings$Global;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    move-result v8

    .line 36
    invoke-static/range {p7 .. p7}, Lcom/xuannguyen/cmtoppo/DeviceKt;->readDeviceInfo(Landroid/content/Context;)Lcom/xuannguyen/cmtoppo/DeviceInfo;

    move-result-object v9

    .line 37
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v12}, Landroidx/tracing/Trace;->inspects(Ljava/lang/String;)Z

    move-result v12

    const-string v32, "Failed requirement."

    if-eqz v12, :cond_2f7

    .line 38
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v8, v12}, Landroidx/tracing/Trace;->accessBootAllowed(ILjava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_2f7

    .line 39
    iget-object v12, v9, Lcom/xuannguyen/cmtoppo/DeviceInfo;->slot:Ljava/lang/String;

    move-object/from16 v33, v11

    .line 40
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v34, v13

    .line 41
    const-string v13, "02a4ce72-44a3-4dd9-a7cf-e7c441c422bd"

    invoke-virtual {v11, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v11

    move/from16 p2, v11

    .line 42
    const-string v11, "b"

    move-object/from16 p5, v14

    const-string v14, "a"

    if-eqz p2, :cond_21a

    move-object v1, v14

    goto :goto_21b

    :cond_21a
    move-object v1, v11

    .line 43
    :goto_21b
    invoke-static {v12, v1}, Lkotlin/text/StringsKt__StringsJVMKt;->equals(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2f7

    .line 44
    iget-boolean v1, v9, Lcom/xuannguyen/cmtoppo/DeviceInfo;->bootCompleted:Z

    if-eqz v1, :cond_2f7

    .line 45
    iget-object v1, v9, Lcom/xuannguyen/cmtoppo/DeviceInfo;->fingerprint:Ljava/lang/String;

    .line 46
    iget-object v12, v9, Lcom/xuannguyen/cmtoppo/DeviceInfo;->kernel:Ljava/lang/String;

    move/from16 p2, v7

    .line 47
    iget-object v7, v9, Lcom/xuannguyen/cmtoppo/DeviceInfo;->version:Ljava/lang/String;

    .line 48
    iget-object v9, v9, Lcom/xuannguyen/cmtoppo/DeviceInfo;->projectId:Ljava/lang/String;

    .line 49
    invoke-virtual {v3, v1, v12, v7, v9}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->matches(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2f7

    .line 50
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const-string v7, "cd601b2bca6c419916c6e2aaec0e26e9800d51be0ae334e8191070969c47276b"

    const-string v9, "1bb0b09f41e4a62d6eac94be1dcc98a8b3ed91d303bf09557cf691d54c42c3e0"

    if-eqz v1, :cond_248

    .line 51
    invoke-static {v2, v5, v9, v14, v8}, Landroidx/tracing/Trace;->postFinalizeOperation(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RuntimePackage;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v1

    goto :goto_24c

    .line 52
    :cond_248
    invoke-static {v2, v5, v7, v11, v8}, Landroidx/tracing/Trace;->operation(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RuntimePackage;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v1

    :goto_24c
    if-eqz v1, :cond_2f3

    .line 53
    new-instance v1, Ljava/io/File;

    invoke-direct {v1, v2, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 54
    new-instance v8, Ljava/io/File;

    invoke-direct {v8, v2, v10}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 55
    filled-new-array {v1, v8}, [Ljava/io/File;

    move-result-object v11

    invoke-static {v11}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v11

    .line 56
    invoke-interface {v11}, Ljava/util/Collection;->isEmpty()Z

    move-result v12

    if-eqz v12, :cond_269

    :cond_266
    move-object/from16 p6, v1

    goto :goto_2a2

    .line 57
    :cond_269
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :goto_26d
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_266

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/io/File;

    .line 58
    invoke-virtual {v12}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    move-result-object v14

    sget-object v17, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    move-object/from16 p6, v1

    filled-new-array/range {v17 .. v17}, [Ljava/nio/file/LinkOption;

    move-result-object v1

    invoke-static {v14, v1}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    move-result v1

    if-eqz v1, :cond_29e

    invoke-virtual {v12}, Ljava/io/File;->length()J

    move-result-wide v17

    const-wide/16 v22, 0x1

    cmp-long v1, v22, v17

    if-gtz v1, :cond_29e

    const-wide/16 v22, 0x801

    cmp-long v1, v17, v22

    if-gez v1, :cond_29e

    move-object/from16 v1, p6

    goto :goto_26d

    :cond_29e
    invoke-static/range {v32 .. v32}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    return-object p7

    .line 59
    :goto_2a2
    new-instance v1, Lcom/xuannguyen/cmtoppo/service/License;

    invoke-static/range {p6 .. p6}, Lkotlin/io/FilesKt;->readBytes(Ljava/io/File;)[B

    move-result-object v11

    invoke-static {v8}, Lkotlin/io/FilesKt;->readBytes(Ljava/io/File;)[B

    move-result-object v8

    invoke-direct {v1, v11, v8}, Lcom/xuannguyen/cmtoppo/service/License;-><init>([B[B)V

    .line 60
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v22

    invoke-virtual/range {v22 .. v22}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    invoke-virtual {v8, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2ca

    move-object/from16 v23, v9

    :goto_2c5
    move-object/from16 v17, v1

    move-object/from16 v18, v5

    goto :goto_2cd

    :cond_2ca
    move-object/from16 v23, v7

    goto :goto_2c5

    .line 62
    :goto_2cd
    invoke-static/range {v17 .. v23}, Landroidx/tracing/Trace;->consumedRun(Lcom/xuannguyen/cmtoppo/service/License;Lcom/xuannguyen/cmtoppo/core/RuntimePackage;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v11, v18

    .line 63
    new-instance v5, Ljava/io/File;

    const-string v7, "license.used."

    .line 64
    invoke-static {v7, v1}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    .line 65
    invoke-direct {v5, v2, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v5}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    move-result-object v5

    sget-object v7, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    filled-new-array {v7}, [Ljava/nio/file/LinkOption;

    move-result-object v7

    invoke-static {v5, v7}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    move-result v5

    if-eqz v5, :cond_2ef

    goto :goto_30e

    :cond_2ef
    invoke-static/range {v32 .. v32}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    return-object p7

    .line 66
    :cond_2f3
    invoke-static/range {v32 .. v32}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    return-object p7

    .line 67
    :cond_2f7
    invoke-static/range {v32 .. v32}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    return-object p7

    .line 68
    :cond_2fb
    const-string v0, "Required value was null."

    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    return-object p7

    :cond_301
    move/from16 p2, v7

    move-object/from16 v33, v11

    move-object/from16 v31, v12

    move-object/from16 v34, v13

    move-object/from16 p5, v14

    move-object v11, v5

    move-object/from16 v1, p7

    :goto_30e
    if-eqz p1, :cond_313

    .line 69
    const-string v5, "9d9719fc1aa1e617e8e7543d89298f929a2524e13138f696e050351459791ff3"

    goto :goto_31e

    :cond_313
    if-eqz v0, :cond_31c

    .line 70
    const-string v5, "helperSha256"

    invoke-virtual {v0, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    goto :goto_31e

    :cond_31c
    move-object/from16 v5, p7

    :goto_31e
    if-eqz p2, :cond_324

    .line 71
    const-string v7, "boot-check.token"

    :goto_322
    move-object v12, v7

    goto :goto_32b

    :cond_324
    if-eqz p3, :cond_329

    .line 72
    const-string v7, "interrupted-access.token"

    goto :goto_322

    :cond_329
    move-object/from16 v12, p7

    :goto_32b
    if-eqz p1, :cond_330

    move-object/from16 v7, v26

    goto :goto_331

    :cond_330
    move-object v7, v15

    :goto_331
    if-eqz v0, :cond_338

    .line 73
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_33a

    :cond_338
    move-object/from16 v0, p7

    .line 74
    :goto_33a
    const-string v8, "run"

    .line 75
    invoke-virtual {v15, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_34e

    .line 76
    sget-object v8, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    new-instance v8, Ljava/io/File;

    const-string v9, "run.admission.requested"

    invoke-direct {v8, v2, v9}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-static {v8, v4}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;Ljava/lang/String;)V

    :cond_34e
    if-nez v5, :cond_374

    if-eqz v11, :cond_376

    .line 77
    iget-object v5, v11, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->debugRepairHash:Ljava/lang/String;

    if-nez v5, :cond_374

    .line 78
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v11, v15, v5}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->deploymentHelperHash(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v11}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->getFlags()Lorg/json/JSONObject;

    move-result-object v8

    const-string v9, "cmt-core"

    invoke-virtual {v8, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-static {v5, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_372

    goto :goto_374

    :cond_372
    move-object/from16 v5, p7

    :cond_374
    :goto_374
    move-object v13, v5

    goto :goto_378

    :cond_376
    move-object/from16 v13, p7

    .line 79
    :goto_378
    new-instance v14, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda11;

    const/4 v5, 0x0

    invoke-direct {v14, v5}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda11;-><init>(B)V

    iput-object v13, v14, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda11;->f$0:Ljava/lang/String;

    iput-object v15, v14, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda11;->f$1:Ljava/lang/String;

    move/from16 v8, p2

    iput-boolean v8, v14, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda11;->f$2:Z

    iput-object v2, v14, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda11;->f$3:Ljava/lang/Object;

    move-object/from16 v5, p0

    iput-object v5, v14, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda11;->f$4:Ljava/lang/Object;

    iput-object v3, v14, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda11;->f$5:Ljava/lang/Object;

    iput-object v4, v14, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda11;->f$6:Ljava/lang/String;

    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    move-object/from16 v9, p5

    .line 80
    invoke-virtual {v14, v9}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda11;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    invoke-virtual {v3}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    move-result v17

    if-nez v17, :cond_3aa

    invoke-virtual {v3}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSuperSync()Z

    move-result v17

    if-eqz v17, :cond_3a5

    goto :goto_3aa

    :cond_3a5
    move-object/from16 p1, v6

    move-object/from16 v6, p7

    goto :goto_3b4

    :cond_3aa
    :goto_3aa
    sget-object v17, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->readPinnedRoot(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;

    move-result-object v17

    move-object/from16 p1, v6

    move-object/from16 v6, v17

    :goto_3b4
    if-eqz v6, :cond_3bd

    move/from16 p2, v8

    .line 82
    iget-object v8, v6, Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;->rootSha256:Ljava/lang/String;

    :goto_3ba
    move-object/from16 p5, v3

    goto :goto_3c2

    :cond_3bd
    move/from16 p2, v8

    .line 83
    iget-object v8, v3, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rootHash:Ljava/lang/String;

    goto :goto_3ba

    .line 84
    :goto_3c2
    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v17, v9

    const-string v9, "phase"

    invoke-virtual {v3, v9, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v3

    const-string v7, "sessionHash"

    invoke-virtual {v3, v7, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v3

    if-nez v13, :cond_3ea

    if-nez p3, :cond_3e7

    if-eqz v11, :cond_3e7

    .line 85
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v11, v15, v7}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->deploymentHelperHash(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    goto :goto_3eb

    :cond_3e7
    move-object/from16 v7, p7

    goto :goto_3eb

    :cond_3ea
    move-object v7, v13

    .line 86
    :goto_3eb
    const-string v9, "helperHash"

    if-eqz v7, :cond_3f2

    invoke-virtual {v3, v9, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_3f2
    if-eqz v6, :cond_3f7

    .line 87
    iget-object v6, v6, Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;->rootSha256:Ljava/lang/String;

    goto :goto_3f9

    :cond_3f7
    move-object/from16 v6, p7

    .line 88
    :goto_3f9
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez v6, :cond_410

    .line 89
    invoke-virtual/range {p5 .. p5}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    move-result v6

    if-eqz v6, :cond_40e

    .line 90
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/RuntimePackageKt;->VIVO_N6ROOT_PRELOAD_HASHES:Ljava/util/Set;

    .line 91
    invoke-interface {v6, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_40e

    move-object v6, v8

    goto :goto_410

    :cond_40e
    move-object/from16 v6, p7

    :cond_410
    :goto_410
    if-eqz v6, :cond_417

    .line 92
    const-string v7, "rootHash"

    invoke-virtual {v3, v7, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_417
    if-eqz v0, :cond_41e

    .line 93
    const-string v6, "installCommit"

    invoke-virtual {v3, v6, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 94
    :cond_41e
    const-string v6, "tokenId"

    if-eqz v1, :cond_425

    invoke-virtual {v3, v6, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 95
    :cond_425
    new-instance v0, Lcom/xuannguyen/cmtoppo/service/NetworkRetryBudget;

    move-object/from16 p3, v3

    move-object/from16 v22, v4

    const-wide/32 v3, 0xea60

    const/4 v1, 0x3

    invoke-direct {v0, v3, v4, v1}, Lcom/xuannguyen/cmtoppo/service/NetworkRetryBudget;-><init>(JI)V

    .line 96
    new-instance v3, Lcom/xuannguyen/cmtoppo/ui/KitKt$$ExternalSyntheticLambda27;

    const/16 v4, 0x14

    invoke-direct {v3, v4}, Lcom/xuannguyen/cmtoppo/ui/KitKt$$ExternalSyntheticLambda27;-><init>(B)V

    iput-object v2, v3, Lcom/xuannguyen/cmtoppo/ui/KitKt$$ExternalSyntheticLambda27;->f$0:Ljava/lang/Object;

    iput-object v15, v3, Lcom/xuannguyen/cmtoppo/ui/KitKt$$ExternalSyntheticLambda27;->f$1:Ljava/lang/Object;

    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    new-instance v4, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$$ExternalSyntheticLambda28;

    const/4 v7, 0x7

    invoke-direct {v4, v7}, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$$ExternalSyntheticLambda28;-><init>(B)V

    iput-object v0, v4, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$$ExternalSyntheticLambda28;->f$1:Ljava/lang/Object;

    iput-object v5, v4, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$$ExternalSyntheticLambda28;->f$2:Ljava/lang/Object;

    iput-object v2, v4, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$$ExternalSyntheticLambda28;->f$5:Ljava/lang/Object;

    iput-object v15, v4, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$$ExternalSyntheticLambda28;->f$4:Ljava/lang/Object;

    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 97
    invoke-static {}, Ljava/util/concurrent/ThreadLocalRandom;->current()Ljava/util/concurrent/ThreadLocalRandom;

    move-result-object v40

    invoke-virtual/range {v40 .. v40}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v7, 0x0

    const/16 v43, 0x0

    .line 98
    :goto_45b
    :try_start_45b
    const-string v5, "token"
    :try_end_45d
    .catch Ljava/lang/Exception; {:try_start_45b .. :try_end_45d} :catch_86a

    move-object/from16 v18, v6

    :try_start_45f
    new-instance v6, Lorg/json/JSONObject;

    invoke-virtual/range {p3 .. p3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_465
    .catch Ljava/lang/Exception; {:try_start_45f .. :try_end_465} :catch_842

    :try_start_465
    invoke-direct {v6, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_468
    .catch Ljava/lang/Exception; {:try_start_465 .. :try_end_468} :catch_817

    move-object/from16 v20, v8

    const/4 v8, 0x0

    move-object/from16 v21, v9

    const/16 v9, 0x60

    move/from16 v23, v7

    const/4 v7, 0x0

    move-object/from16 v1, p0

    move/from16 v45, p2

    move-object/from16 v46, v3

    move-object/from16 v47, v4

    move-object/from16 p2, v10

    move-object/from16 v32, v13

    move-object/from16 v29, v17

    move-object/from16 v10, v18

    move-object/from16 v4, v19

    move/from16 v44, v23

    move-object/from16 v13, p1

    move-object/from16 v18, p3

    move-object/from16 v3, p5

    move-object/from16 p1, v14

    move-object/from16 v14, v21

    :try_start_490
    invoke-static/range {v1 .. v9}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->request$default(Lcom/xuannguyen/cmtoppo/service/ServiceClient;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ZLcom/xuannguyen/cmtoppo/core/IShellBridge;I)Lorg/json/JSONObject;

    move-result-object v0
    :try_end_494
    .catch Ljava/lang/Exception; {:try_start_490 .. :try_end_494} :catch_801

    .line 99
    :try_start_494
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    const-string v5, "payload"

    new-instance v1, Lorg/json/JSONObject;

    invoke-virtual/range {v18 .. v18}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v1, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v10, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v6
    :try_end_4aa
    .catch Ljava/lang/Exception; {:try_start_494 .. :try_end_4aa} :catch_7f9

    :try_start_4aa
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_4ad
    .catch Ljava/lang/Exception; {:try_start_4aa .. :try_end_4ad} :catch_7e2

    const/4 v8, 0x0

    const/16 v9, 0x60

    const/4 v7, 0x0

    move-object/from16 v1, p0

    move-object/from16 v4, v19

    :try_start_4b5
    invoke-static/range {v1 .. v9}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->request$default(Lcom/xuannguyen/cmtoppo/service/ServiceClient;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ZLcom/xuannguyen/cmtoppo/core/IShellBridge;I)Lorg/json/JSONObject;

    move-result-object v5
    :try_end_4b9
    .catch Ljava/lang/Exception; {:try_start_4b5 .. :try_end_4b9} :catch_7cc

    .line 101
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    const-string v4, "wrappedKeySha256Mgf1Sha1"

    invoke-virtual {v5, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v6

    .line 103
    invoke-static {}, Ljava/util/Base64;->getDecoder()Ljava/util/Base64$Decoder;

    move-result-object v7

    if-eqz v6, :cond_4c9

    goto :goto_4cb

    :cond_4c9
    const-string v4, "wrappedKey"

    :goto_4cb
    invoke-virtual {v5, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v7, v4}, Ljava/util/Base64$Decoder;->decode(Ljava/lang/String;)[B

    move-result-object v4

    .line 104
    array-length v7, v4

    const/16 v8, 0x100

    if-ne v7, v8, :cond_7c4

    .line 105
    new-instance v7, Lcom/xuannguyen/cmtoppo/ErrorState;

    new-instance v8, Ljavax/crypto/spec/OAEPParameterSpec;

    if-eqz v6, :cond_4e1

    const-string v6, "SHA-256"

    goto :goto_4e3

    :cond_4e1
    const-string v6, "SHA-1"

    :goto_4e3
    sget-object v9, Ljava/security/spec/MGF1ParameterSpec;->SHA1:Ljava/security/spec/MGF1ParameterSpec;

    move-object/from16 p3, v13

    sget-object v13, Ljavax/crypto/spec/PSource$PSpecified;->DEFAULT:Ljavax/crypto/spec/PSource$PSpecified;

    move-object/from16 p5, v12

    const-string v12, "MGF1"

    invoke-direct {v8, v6, v12, v9, v13}, Ljavax/crypto/spec/OAEPParameterSpec;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/security/spec/AlgorithmParameterSpec;Ljavax/crypto/spec/PSource;)V

    .line 106
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    iput-object v4, v7, Lcom/xuannguyen/cmtoppo/ErrorState;->active$delegate:Ljava/lang/Object;

    iput-object v8, v7, Lcom/xuannguyen/cmtoppo/ErrorState;->revision$delegate:Ljava/lang/Object;

    .line 107
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 108
    const-string v4, "unwrap-"

    invoke-virtual {v4, v15}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    new-instance v6, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda2;

    const/16 v8, 0x16

    invoke-direct {v6, v8}, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda2;-><init>(B)V

    iput-object v7, v6, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda2;->f$0:Ljava/lang/Object;

    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda2;->f$2:Ljava/lang/Object;

    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda2;->f$1:Ljava/lang/Object;

    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    invoke-virtual {v1, v2, v4, v6}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->keyOperation(Ljava/io/File;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [B

    .line 109
    const-string v4, "AES/GCM/NoPadding"

    invoke-static {v4}, Ljavax/crypto/Cipher;->getInstance(Ljava/lang/String;)Ljavax/crypto/Cipher;

    move-result-object v4

    new-instance v6, Ljavax/crypto/spec/SecretKeySpec;

    const-string v7, "AES"

    invoke-direct {v6, v1, v7}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    new-instance v7, Ljavax/crypto/spec/GCMParameterSpec;

    invoke-static {}, Ljava/util/Base64;->getDecoder()Ljava/util/Base64$Decoder;

    move-result-object v8

    const-string v9, "iv"

    invoke-virtual {v5, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/util/Base64$Decoder;->decode(Ljava/lang/String;)[B

    move-result-object v8

    const/16 v9, 0x80

    invoke-direct {v7, v9, v8}, Ljavax/crypto/spec/GCMParameterSpec;-><init>(I[B)V

    const/4 v8, 0x2

    invoke-virtual {v4, v8, v6, v7}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V

    .line 110
    invoke-virtual {v0, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {v6, v7}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v4, v6}, Ljavax/crypto/Cipher;->updateAAD([B)V

    .line 111
    const-string v6, "encrypted"

    invoke-virtual {v5, v6}, Lorg/json/JSONObject;->remove(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v8

    instance-of v9, v8, Ljava/lang/String;

    if-eqz v9, :cond_55d

    move-object v9, v8

    check-cast v9, Ljava/lang/String;

    goto :goto_55f

    :cond_55d
    move-object/from16 v9, p7

    :goto_55f
    if-nez v9, :cond_565

    invoke-virtual {v5, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    .line 112
    :cond_565
    new-instance v5, Lorg/json/JSONObject;

    invoke-static {}, Ljava/util/Base64;->getDecoder()Ljava/util/Base64$Decoder;

    move-result-object v6

    invoke-virtual {v6, v9}, Ljava/util/Base64$Decoder;->decode(Ljava/lang/String;)[B

    move-result-object v6

    invoke-virtual {v4, v6}, Ljavax/crypto/Cipher;->doFinal([B)[B

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v6, Ljava/lang/String;

    invoke-direct {v6, v4, v7}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    invoke-direct {v5, v6}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 113
    const-string v4, "wire"

    invoke-virtual {v5, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 114
    const-string v6, "signature"

    invoke-virtual {v5, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 115
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    new-instance v8, Lcom/xuannguyen/cmtoppo/service/License;

    invoke-virtual {v4, v7}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/util/Base64;->getDecoder()Ljava/util/Base64$Decoder;

    move-result-object v9

    invoke-virtual {v9, v6}, Ljava/util/Base64$Decoder;->decode(Ljava/lang/String;)[B

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct {v8, v7, v9}, Lcom/xuannguyen/cmtoppo/service/License;-><init>([B[B)V

    .line 117
    invoke-static {}, Ljava/util/Base64;->getDecoder()Ljava/util/Base64$Decoder;

    move-result-object v12

    const-string v13, "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAnoEVL9TZtiYFXXMK9yBvGhe5T5xJ3C3K2/gSd6456jf3qmiTCuby1gJIyCEgdr3qqNjbMtdSoTtk1nAOTWIo6F75J3p6BYYcrwIAB7RG9Nor12Xi7T4WeZVMo0PbzBuFj/nNyR1Sd7gBAhLUGnvkVtiihdZ5Dy7KJbV6XtdYAICtxfP+jU52xQhgxTz/sy+SvSK8BVu8Wq+zPV6rd4Z5ST9omJ4OIbMz197WxnsdTCqOqDNFG7rxRB7S6tGoXB4NISbEN3wkzkcDEz6n/R05/SPbnujRjXWXYB8ePs9iOKTF4v0T7gErxrvIGr9YxsvdPxrttpIOduBtXzPpeljrTwIDAQAB"

    invoke-virtual {v12, v13}, Ljava/util/Base64$Decoder;->decode(Ljava/lang/String;)[B

    move-result-object v18

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    iget-object v3, v3, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 119
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v21

    invoke-virtual/range {v21 .. v21}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v12

    div-long v25, v12, v24

    move-object/from16 v17, v8

    move-object/from16 v24, v20

    move-object/from16 v23, v28

    move-object/from16 v20, v19

    move-object/from16 v19, v3

    invoke-virtual/range {v17 .. v26}, Lcom/xuannguyen/cmtoppo/service/License;->verify([BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    move-object/from16 v17, v1

    move-object/from16 v8, v20

    move-object/from16 v12, v22

    move-object/from16 v13, v23

    move-object/from16 v3, v24

    move-object/from16 v1, v34

    .line 120
    invoke-virtual {v15, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5f8

    .line 121
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    new-instance v1, Ljava/io/File;

    move-object/from16 p0, v6

    const-string v6, "snapshot.cleanup.token"

    invoke-direct {v1, v2, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v0, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1, v6}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;Ljava/lang/String;)V

    goto :goto_5fa

    :cond_5f8
    move-object/from16 p0, v6

    .line 122
    :goto_5fa
    invoke-virtual {v5, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 123
    invoke-static {}, Ljava/util/Base64;->getDecoder()Ljava/util/Base64$Decoder;

    move-result-object v6

    const-string v14, "helper"

    move-object/from16 p6, v4

    invoke-virtual {v5, v14}, Lorg/json/JSONObject;->remove(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v22, v12

    instance-of v12, v4, Ljava/lang/String;

    if-eqz v12, :cond_613

    check-cast v4, Ljava/lang/String;

    goto :goto_615

    :cond_613
    move-object/from16 v4, p7

    :goto_615
    if-nez v4, :cond_61b

    invoke-virtual {v5, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    :cond_61b
    invoke-virtual {v6, v4}, Ljava/util/Base64$Decoder;->decode(Ljava/lang/String;)[B

    move-result-object v4

    .line 124
    invoke-static {}, Ljava/util/Base64;->getDecoder()Ljava/util/Base64$Decoder;

    move-result-object v6

    const-string v12, "payload"

    invoke-virtual {v5, v12}, Lorg/json/JSONObject;->remove(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v14

    move-object/from16 v19, v15

    instance-of v15, v14, Ljava/lang/String;

    if-eqz v15, :cond_632

    check-cast v14, Ljava/lang/String;

    goto :goto_634

    :cond_632
    move-object/from16 v14, p7

    :goto_634
    if-nez v14, :cond_63a

    invoke-virtual {v5, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    :cond_63a
    invoke-virtual {v6, v14}, Ljava/util/Base64$Decoder;->decode(Ljava/lang/String;)[B

    move-result-object v5

    .line 125
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    move-result-object v6

    .line 126
    invoke-virtual {v6, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7b9

    .line 127
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v5}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    move-result-object v1

    .line 128
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7b9

    if-eqz v11, :cond_67f

    .line 129
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    move-result-object v1

    if-eqz v45, :cond_663

    move-object/from16 v13, v32

    goto :goto_66e

    :cond_663
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v11, v13, v3}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->deploymentHelperHash(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    .line 130
    :goto_66e
    invoke-virtual {v1, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_675

    goto :goto_67f

    :cond_675
    const v0, 0x7f0b0149

    const/4 v5, 0x0

    .line 131
    new-array v1, v5, [Ljava/lang/Object;

    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->failText(I[Ljava/lang/Object;)V

    throw p7

    :cond_67f
    :goto_67f
    if-eqz p5, :cond_695

    .line 132
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    new-instance v1, Ljava/io/File;

    move-object/from16 v7, p5

    invoke-direct {v1, v2, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v0, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1, v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;Ljava/lang/String;)V

    goto :goto_6ab

    .line 133
    :cond_695
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    new-instance v0, Ljava/io/File;

    move-object/from16 v6, p3

    invoke-direct {v0, v2, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-static {v0, v7}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;[B)V

    new-instance v0, Ljava/io/File;

    move-object/from16 v12, p2

    invoke-direct {v0, v2, v12}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-static {v0, v9}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;[B)V

    .line 134
    :goto_6ab
    new-instance v1, Ljava/io/File;

    invoke-virtual/range {v30 .. v30}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v0

    const-string v3, "deploy-helper"

    invoke-direct {v1, v0, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    new-instance v3, Ljava/io/File;

    invoke-virtual/range {v30 .. v30}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v0

    const-string v6, "deploy-root"

    invoke-direct {v3, v0, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 135
    :try_start_6c1
    invoke-static {v1, v4}, Lkotlin/io/FilesKt;->writeBytes(Ljava/io/File;[B)V

    invoke-static {v3, v5}, Lkotlin/io/FilesKt;->writeBytes(Ljava/io/File;[B)V

    .line 136
    array-length v0, v4

    const/4 v6, 0x0

    .line 137
    invoke-static {v4, v6, v0, v6}, Ljava/util/Arrays;->fill([BIIB)V

    .line 138
    array-length v0, v5

    .line 139
    invoke-static {v5, v6, v0, v6}, Ljava/util/Arrays;->fill([BIIB)V

    .line 140
    sget-object v0, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->Companion:Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;

    new-instance v6, Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda18;

    const/16 v7, 0x12

    invoke-direct {v6, v7}, Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda18;-><init>(B)V

    move-object/from16 v9, p4

    iput-object v9, v6, Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda18;->f$0:Ljava/lang/Object;

    iput-object v8, v6, Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda18;->f$1:Ljava/lang/Object;

    move-object/from16 v15, p1

    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda18;->f$2:Ljava/lang/Object;

    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    new-instance v7, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda9;

    const/4 v8, 0x0

    invoke-direct {v7, v8}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda9;-><init>(B)V

    iput-object v2, v7, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda9;->f$1:Ljava/io/File;

    move-object/from16 v8, v19

    iput-object v8, v7, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda9;->f$2:Ljava/lang/String;

    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    new-instance v9, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda10;

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    iput-object v1, v9, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda10;->f$0:Ljava/io/File;

    iput-object v3, v9, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda10;->f$1:Ljava/io/File;

    iput-object v2, v9, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda10;->f$2:Ljava/io/File;

    move-object/from16 v10, v22

    iput-object v10, v9, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda10;->f$3:Ljava/lang/String;

    iput-object v8, v9, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda10;->f$4:Ljava/lang/String;

    move-object/from16 v10, p6

    iput-object v10, v9, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda10;->f$5:Ljava/lang/String;

    move-object/from16 v10, p0

    iput-object v10, v9, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda10;->f$6:Ljava/lang/String;

    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    move-object/from16 v10, v33

    iput-object v2, v10, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$0:Ljava/io/File;

    move-object/from16 v11, p7

    iput-object v11, v10, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    iput-object v8, v10, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$3:Ljava/lang/String;

    iput-object v11, v10, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$4:Ljava/lang/String;

    iput-object v11, v10, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$5:Lkotlin/coroutines/jvm/internal/SuspendLambda;

    iput-object v11, v10, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$8:Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda12;
    :try_end_721
    .catchall {:try_start_6c1 .. :try_end_721} :catchall_798

    move-object/from16 v11, v17

    :try_start_723
    iput-object v11, v10, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$24:[B

    iput-object v4, v10, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$32:[B

    iput-object v5, v10, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$33:[B

    iput-object v1, v10, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$35:Ljava/io/File;

    iput-object v3, v10, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->L$36:Ljava/io/File;

    const/4 v12, 0x2

    iput v12, v10, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->label:I

    move-object/from16 p0, v0

    move-object/from16 p3, v6

    move-object/from16 p4, v7

    move-object/from16 p5, v9

    move-object/from16 p6, v10

    move-object/from16 p2, v27

    move-object/from16 p1, v29

    invoke-virtual/range {p0 .. p6}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->deployWithReconnect$app(Lcom/xuannguyen/cmtoppo/core/IShellBridge;Lkotlin/jvm/functions/Function1;Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda18;Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda9;Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda10;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/io/Serializable;

    move-result-object v6
    :try_end_742
    .catchall {:try_start_723 .. :try_end_742} :catchall_792

    move-object/from16 v7, v31

    if-ne v6, v7, :cond_747

    :goto_746
    return-object v7

    :cond_747
    move-object v7, v2

    move-object v0, v8

    move-object v2, v1

    move-object v1, v3

    move-object v3, v5

    move-object v5, v11

    :goto_74d
    :try_start_74d
    check-cast v6, Lkotlin/Pair;

    .line 141
    iget-object v8, v6, Lkotlin/Pair;->first:Ljava/lang/Object;

    .line 142
    check-cast v8, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 143
    iget-object v6, v6, Lkotlin/Pair;->second:Ljava/lang/Object;

    .line 144
    check-cast v6, Ljava/lang/String;

    .line 145
    sget-object v9, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "PAYLOAD_DEPLOYED phase="

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " "

    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v7, v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->log$default(Ljava/io/File;Ljava/lang/String;)V
    :try_end_775
    .catchall {:try_start_74d .. :try_end_775} :catchall_4f

    .line 146
    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 147
    array-length v0, v5

    const/4 v6, 0x0

    .line 148
    invoke-static {v5, v6, v0, v6}, Ljava/util/Arrays;->fill([BIIB)V

    .line 149
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 150
    array-length v0, v4

    .line 151
    invoke-static {v4, v6, v0, v6}, Ljava/util/Arrays;->fill([BIIB)V

    .line 152
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 153
    array-length v0, v3

    .line 154
    invoke-static {v3, v6, v0, v6}, Ljava/util/Arrays;->fill([BIIB)V

    return-object v8

    :catchall_792
    move-exception v0

    :goto_793
    move-object v2, v1

    move-object v1, v3

    move-object v3, v5

    move-object v5, v11

    goto :goto_79c

    :catchall_798
    move-exception v0

    move-object/from16 v11, v17

    goto :goto_793

    .line 155
    :goto_79c
    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    array-length v1, v5

    const/4 v2, 0x0

    .line 157
    invoke-static {v5, v2, v1, v2}, Ljava/util/Arrays;->fill([BIIB)V

    .line 158
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 159
    array-length v1, v4

    .line 160
    invoke-static {v4, v2, v1, v2}, Ljava/util/Arrays;->fill([BIIB)V

    .line 161
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 162
    array-length v1, v3

    .line 163
    invoke-static {v3, v2, v1, v2}, Ljava/util/Arrays;->fill([BIIB)V

    .line 164
    throw v0

    :cond_7b9
    const/4 v2, 0x0

    const v0, 0x7f0b0160

    .line 165
    new-array v1, v2, [Ljava/lang/Object;

    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->failText(I[Ljava/lang/Object;)V

    const/4 v11, 0x0

    throw v11

    :cond_7c4
    move-object/from16 v11, p7

    .line 166
    const-string v0, "Invalid wrapped payload key"

    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    return-object v11

    :catch_7cc
    move-exception v0

    move-object v8, v4

    move-object/from16 v9, p4

    move-object v7, v12

    move-object v6, v13

    move-object/from16 v19, v15

    move-object/from16 v5, v27

    move-object/from16 v13, v28

    move-object/from16 v1, v34

    const/16 v16, 0x0

    move-object/from16 v15, p1

    move-object/from16 v12, p2

    goto/16 :goto_890

    :catch_7e2
    move-exception v0

    move-object/from16 v8, v19

    move-object/from16 v9, p4

    move-object v7, v12

    move-object v6, v13

    :goto_7e9
    move-object/from16 v5, v27

    move-object/from16 v13, v28

    move-object/from16 v1, v34

    const/16 v16, 0x0

    move-object/from16 v12, p2

    move-object/from16 v19, v15

    move-object/from16 v15, p1

    goto/16 :goto_890

    :catch_7f9
    move-exception v0

    move-object/from16 v9, p4

    move-object v7, v12

    move-object v6, v13

    move-object/from16 v8, v19

    goto :goto_7e9

    :catch_801
    move-exception v0

    move-object v8, v4

    move-object v7, v12

    move-object v6, v13

    move-object/from16 v19, v15

    move-object/from16 v15, p1

    move-object/from16 v12, p2

    move-object/from16 v9, p4

    move-object/from16 v5, v27

    move-object/from16 v13, v28

    move-object/from16 v1, v34

    const/16 v16, 0x0

    goto/16 :goto_890

    :catch_817
    move-exception v0

    move-object/from16 v6, p1

    move/from16 v45, p2

    move-object/from16 v46, v3

    move-object/from16 v47, v4

    move/from16 v44, v7

    move-object/from16 v20, v8

    move-object v7, v12

    move-object/from16 v32, v13

    move-object/from16 v29, v17

    move-object/from16 v8, v19

    move-object/from16 v3, p5

    move-object v12, v10

    move-object/from16 v19, v15

    move-object/from16 v10, v18

    move-object/from16 v18, p3

    move-object v15, v14

    move-object v14, v9

    move-object/from16 v5, v27

    move-object/from16 v13, v28

    move-object/from16 v1, v34

    const/16 v16, 0x0

    :goto_83e
    move-object/from16 v9, p4

    goto/16 :goto_890

    :catch_842
    move-exception v0

    move-object/from16 v6, p1

    move/from16 v45, p2

    move-object/from16 v46, v3

    move-object/from16 v47, v4

    move/from16 v44, v7

    move-object/from16 v20, v8

    move-object v7, v12

    move-object/from16 v32, v13

    move-object/from16 v29, v17

    move-object/from16 v8, v19

    move-object/from16 v5, v27

    move-object/from16 v13, v28

    move-object/from16 v1, v34

    const/16 v16, 0x0

    move-object/from16 v3, p5

    move-object v12, v10

    move-object/from16 v19, v15

    move-object/from16 v10, v18

    move-object/from16 v18, p3

    move-object v15, v14

    :goto_868
    move-object v14, v9

    goto :goto_83e

    :catch_86a
    move-exception v0

    move/from16 v45, p2

    move-object/from16 v18, p3

    move-object/from16 v46, v3

    move-object/from16 v47, v4

    move/from16 v44, v7

    move-object/from16 v20, v8

    move-object v7, v12

    move-object/from16 v32, v13

    move-object/from16 v29, v17

    move-object/from16 v8, v19

    move-object/from16 v5, v27

    move-object/from16 v13, v28

    move-object/from16 v1, v34

    const/16 v16, 0x0

    move-object/from16 v3, p5

    move-object v12, v10

    move-object/from16 v19, v15

    move-object v10, v6

    move-object v15, v14

    move-object/from16 v6, p1

    goto :goto_868

    .line 167
    :goto_890
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->isTransientNetworkError(Ljava/lang/Throwable;)Z

    move-result v4

    move-object/from16 v34, v1

    if-eqz v4, :cond_8f5

    move/from16 v4, v44

    const/4 v1, 0x3

    if-ge v4, v1, :cond_8f0

    move-object/from16 v1, v47

    .line 168
    invoke-virtual {v1, v0}, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$$ExternalSyntheticLambda28;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v21

    check-cast v21, Lcom/xuannguyen/cmtoppo/service/NetworkWaitOutcome;

    invoke-virtual/range {v21 .. v21}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eqz v1, :cond_8f0

    move-object/from16 v21, v2

    const/4 v2, 0x1

    if-eq v1, v2, :cond_8b9

    const/4 v2, 0x2

    if-eq v1, v2, :cond_8b8

    invoke-static {}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m$1()V

    const/4 v1, 0x0

    return-object v1

    .line 169
    :cond_8b8
    throw v0

    :cond_8b9
    const/4 v1, 0x0

    const/4 v2, 0x2

    add-int/lit8 v4, v4, 0x1

    const-wide/16 v26, 0x0

    .line 170
    invoke-static/range {v26 .. v27}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    move-object/from16 v2, v46

    invoke-virtual {v2, v0, v1}, Lcom/xuannguyen/cmtoppo/ui/KitKt$$ExternalSyntheticLambda27;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 p5, v3

    move-object/from16 v27, v5

    move-object/from16 p1, v6

    move-object/from16 p4, v9

    move-object v6, v10

    move-object v10, v12

    move-object/from16 v28, v13

    move-object v9, v14

    move-object v14, v15

    move-object/from16 p3, v18

    move-object/from16 v15, v19

    move-object/from16 v17, v29

    move-object/from16 v13, v32

    move/from16 p2, v45

    const/16 p7, 0x0

    const/4 v1, 0x3

    move-object v3, v2

    move-object v12, v7

    move-object/from16 v19, v8

    move-object/from16 v8, v20

    move-object/from16 v2, v21

    :goto_8eb
    move v7, v4

    move-object/from16 v4, v47

    goto/16 :goto_45b

    :cond_8f0
    move-object/from16 v21, v2

    :goto_8f2
    move-object/from16 v2, v46

    goto :goto_8fa

    :cond_8f5
    move-object/from16 v21, v2

    move/from16 v4, v44

    goto :goto_8f2

    .line 171
    :goto_8fa
    instance-of v1, v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;

    move/from16 v23, v1

    if-eqz v1, :cond_91d

    const-string v1, "SERVICE_UNAVAILABLE"

    move-object/from16 p5, v3

    const-string v3, "RATE_LIMITED"

    filled-new-array {v1, v3}, [Ljava/lang/String;

    move-result-object v1

    .line 172
    invoke-static {v1}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    .line 173
    move-object v3, v0

    check-cast v3, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;

    .line 174
    iget-object v3, v3, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;->code:Ljava/lang/String;

    .line 175
    invoke-interface {v1, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_91f

    const/4 v1, 0x3

    :goto_91a
    move/from16 v3, v43

    goto :goto_925

    :cond_91d
    move-object/from16 p5, v3

    .line 176
    :cond_91f
    instance-of v1, v0, Ljava/io/IOException;

    if-eqz v1, :cond_98f

    const/4 v1, 0x2

    goto :goto_91a

    :goto_925
    if-ge v3, v1, :cond_98e

    add-int/lit8 v43, v3, 0x1

    if-eqz v23, :cond_92f

    .line 177
    move-object v1, v0

    check-cast v1, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;

    goto :goto_930

    :cond_92f
    const/4 v1, 0x0

    :goto_930
    if-eqz v1, :cond_936

    .line 178
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;->retryAfterMs:Ljava/lang/Long;

    if-nez v1, :cond_945

    .line 179
    :cond_936
    instance-of v1, v0, Lcom/xuannguyen/cmtoppo/service/TransientHttpException;

    if-eqz v1, :cond_93e

    move-object v1, v0

    check-cast v1, Lcom/xuannguyen/cmtoppo/service/TransientHttpException;

    goto :goto_93f

    :cond_93e
    const/4 v1, 0x0

    :goto_93f
    if-eqz v1, :cond_944

    .line 180
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/service/TransientHttpException;->retryAfterMs:Ljava/lang/Long;

    goto :goto_945

    :cond_944
    const/4 v1, 0x0

    :cond_945
    :goto_945
    if-eqz v1, :cond_954

    .line 181
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v48

    const-wide/16 v50, 0x0

    const-wide/16 v52, 0x3a98

    invoke-static/range {v48 .. v53}, Lkotlin/UnsignedKt;->coerceIn(JJJ)J

    move-result-wide v26

    goto :goto_964

    .line 182
    :cond_954
    sget-object v1, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->retryCapsMs:[J

    aget-wide v36, v1, v3

    .line 183
    sget-object v1, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->retryFloorsMs:[J

    aget-wide v41, v1, v3

    const/16 v35, 0x0

    move-wide/from16 v38, v36

    .line 184
    invoke-static/range {v35 .. v42}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->fullJitterDelayMs(IJJLjava/util/Random;J)J

    move-result-wide v26

    .line 185
    :goto_964
    invoke-static/range {v26 .. v27}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v2, v0, v1}, Lcom/xuannguyen/cmtoppo/ui/KitKt$$ExternalSyntheticLambda27;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v3, v2

    move-object/from16 v27, v5

    move-object/from16 p1, v6

    move-object/from16 p4, v9

    move-object v6, v10

    move-object v10, v12

    move-object/from16 v28, v13

    move-object v9, v14

    move-object v14, v15

    move-object/from16 p3, v18

    move-object/from16 v15, v19

    move-object/from16 v2, v21

    move-object/from16 v17, v29

    move-object/from16 v13, v32

    move/from16 p2, v45

    const/16 p7, 0x0

    const/4 v1, 0x3

    move-object v12, v7

    move-object/from16 v19, v8

    move-object/from16 v8, v20

    goto/16 :goto_8eb

    .line 186
    :cond_98e
    throw v0

    .line 187
    :cond_98f
    throw v0

    .line 188
    :cond_990
    throw v0
.end method

.method public final executeSyncedRequest(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ZLcom/xuannguyen/cmtoppo/core/IShellBridge;)Lorg/json/JSONObject;
    .registers 29

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v5, p4

    .line 6
    .line 7
    new-instance v9, Lorg/json/JSONObject;

    .line 8
    .line 9
    invoke-virtual/range {p5 .. p5}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-direct {v9, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v0, Lcom/xuannguyen/cmtoppo/service/SessionProfileSync;->preWriteTokenPhases:Ljava/util/Set;

    .line 17
    .line 18
    const-string v0, "phase"

    .line 19
    .line 20
    invoke-virtual {v9, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v3}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    const/4 v4, 0x1

    .line 32
    const/4 v6, 0x0

    .line 33
    if-nez v1, :cond_2b

    .line 34
    .line 35
    invoke-virtual {v3}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSuperSync()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_29

    .line 40
    .line 41
    goto :goto_2b

    .line 42
    :cond_29
    move v1, v6

    .line 43
    goto :goto_2c

    .line 44
    :cond_2b
    :goto_2b
    move v1, v4

    .line 45
    :goto_2c
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->read(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    if-eqz v7, :cond_35

    .line 50
    .line 51
    iget-object v7, v7, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->state:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 52
    .line 53
    goto :goto_36

    .line 54
    :cond_35
    const/4 v7, 0x0

    .line 55
    :goto_36
    if-nez v1, :cond_3a

    .line 56
    .line 57
    :cond_38
    :goto_38
    move v10, v6

    .line 58
    goto :goto_9a

    .line 59
    :cond_3a
    sget-object v1, Lcom/xuannguyen/cmtoppo/service/Access;->Active:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 60
    .line 61
    if-eq v7, v1, :cond_3f

    .line 62
    .line 63
    goto :goto_38

    .line 64
    :cond_3f
    const-string v1, "token"

    .line 65
    .line 66
    invoke-virtual {v5, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_4e

    .line 71
    .line 72
    sget-object v1, Lcom/xuannguyen/cmtoppo/service/SessionProfileSync;->preWriteTokenPhases:Ljava/util/Set;

    .line 73
    .line 74
    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    goto :goto_59

    .line 79
    :cond_4e
    const-string v0, "keep-identity"

    .line 80
    .line 81
    invoke-virtual {v5, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_58

    .line 86
    .line 87
    move v0, v4

    .line 88
    goto :goto_59

    .line 89
    :cond_58
    move v0, v6

    .line 90
    :goto_59
    if-nez v0, :cond_5c

    .line 91
    .line 92
    goto :goto_38

    .line 93
    :cond_5c
    const-string v0, "write.started"

    .line 94
    .line 95
    invoke-static {v2, v0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-nez v0, :cond_38

    .line 100
    .line 101
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 102
    .line 103
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->isOemEngineOwned$default(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-nez v0, :cond_38

    .line 112
    .line 113
    new-instance v10, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;

    .line 114
    .line 115
    const/16 v19, 0x0

    .line 116
    .line 117
    const/16 v20, 0xfef

    .line 118
    .line 119
    const/4 v11, 0x0

    .line 120
    const/4 v12, 0x0

    .line 121
    const/4 v13, 0x0

    .line 122
    const/4 v14, 0x0

    .line 123
    const-string v15, ""

    .line 124
    .line 125
    const/16 v16, 0x0

    .line 126
    .line 127
    const/16 v17, 0x0

    .line 128
    .line 129
    const/16 v18, 0x0

    .line 130
    .line 131
    invoke-direct/range {v10 .. v20}, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/WorkerObservation;ZLjava/lang/Boolean;Lorg/json/JSONObject;I)V

    .line 132
    .line 133
    .line 134
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-static {v0, v10}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->project(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Lcom/xuannguyen/cmtoppo/core/LedgerQuery;)Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    iget-boolean v0, v0, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;->hasEngineJournal:Z

    .line 143
    .line 144
    if-nez v0, :cond_38

    .line 145
    .line 146
    const-string v0, "done"

    .line 147
    .line 148
    invoke-static {v2, v0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Z

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    if-nez v0, :cond_38

    .line 153
    .line 154
    move v10, v4

    .line 155
    :goto_9a
    new-instance v11, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda25;

    .line 156
    .line 157
    const/4 v0, 0x3

    .line 158
    invoke-direct {v11, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda25;-><init>(B)V

    .line 159
    .line 160
    .line 161
    move-object/from16 v1, p0

    .line 162
    .line 163
    iput-object v1, v11, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda25;->f$0:Ljava/lang/Object;

    .line 164
    .line 165
    iput-object v2, v11, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda25;->f$3:Ljava/lang/Object;

    .line 166
    .line 167
    iput-object v3, v11, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda25;->f$1:Ljava/lang/Object;

    .line 168
    .line 169
    move-object/from16 v4, p3

    .line 170
    .line 171
    iput-object v4, v11, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda25;->f$4:Ljava/lang/Object;

    .line 172
    .line 173
    iput-object v5, v11, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda25;->f$2:Ljava/lang/Object;

    .line 174
    .line 175
    iput-object v9, v11, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda25;->f$5:Ljava/lang/Object;

    .line 176
    .line 177
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 178
    .line 179
    .line 180
    new-instance v12, Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda18;

    .line 181
    .line 182
    const/16 v0, 0x13

    .line 183
    .line 184
    invoke-direct {v12, v0}, Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda18;-><init>(B)V

    .line 185
    .line 186
    .line 187
    iput-object v2, v12, Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda18;->f$2:Ljava/lang/Object;

    .line 188
    .line 189
    iput-object v5, v12, Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda18;->f$1:Ljava/lang/Object;

    .line 190
    .line 191
    iput-object v3, v12, Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda18;->f$0:Ljava/lang/Object;

    .line 192
    .line 193
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 194
    .line 195
    .line 196
    :try_start_c3
    new-instance v6, Lorg/json/JSONObject;

    .line 197
    .line 198
    invoke-virtual {v9}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-direct {v6, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    move/from16 v7, p6

    .line 206
    .line 207
    move-object/from16 v8, p7

    .line 208
    .line 209
    invoke-virtual/range {v1 .. v8}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->requestOnce(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ZLcom/xuannguyen/cmtoppo/core/IShellBridge;)Lorg/json/JSONObject;

    .line 210
    .line 211
    .line 212
    move-result-object v0
    :try_end_d4
    .catch Lcom/xuannguyen/cmtoppo/service/ServiceFailure; {:try_start_c3 .. :try_end_d4} :catch_d5

    .line 213
    return-object v0

    .line 214
    :catch_d5
    move-exception v0

    .line 215
    if-eqz v10, :cond_107

    .line 216
    .line 217
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;->code:Ljava/lang/String;

    .line 218
    .line 219
    const-string v2, "SESSION_PROFILE_CHANGED"

    .line 220
    .line 221
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    if-eqz v1, :cond_107

    .line 226
    .line 227
    invoke-virtual {v11}, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda25;->invoke()Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    check-cast v0, Lorg/json/JSONObject;

    .line 232
    .line 233
    invoke-virtual {v12, v0}, Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda18;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    new-instance v6, Lorg/json/JSONObject;

    .line 237
    .line 238
    invoke-virtual {v9}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    invoke-direct {v6, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    move-object/from16 v1, p0

    .line 246
    .line 247
    move-object/from16 v2, p1

    .line 248
    .line 249
    move-object/from16 v3, p2

    .line 250
    .line 251
    move-object/from16 v4, p3

    .line 252
    .line 253
    move-object/from16 v5, p4

    .line 254
    .line 255
    move/from16 v7, p6

    .line 256
    .line 257
    move-object/from16 v8, p7

    .line 258
    .line 259
    invoke-virtual/range {v1 .. v8}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->requestOnce(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ZLcom/xuannguyen/cmtoppo/core/IShellBridge;)Lorg/json/JSONObject;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    return-object v0

    .line 264
    :cond_107
    throw v0
.end method

.method public final fetchVivoVerifiedBoms()Lcom/xuannguyen/cmtoppo/core/VivoVerifiedBomsBundle;
    .registers 13

    .line 1
    const-string v0, "https://cmtapp.choimaytau.com"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_3
    const-string v2, "https://"

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-static {v0, v2, v3}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_8a

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    new-array v2, v2, [C

    .line 15
    .line 16
    const/16 v4, 0x2f

    .line 17
    .line 18
    aput-char v4, v2, v3

    .line 19
    .line 20
    invoke-static {v0, v2}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/String;[C)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-instance v2, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v0, "/api/cmt/vivo/rf-verified-boms"

    .line 33
    .line 34
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-virtual {p0, v5}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->transportFor(Ljava/lang/String;)Lokhttp3/ConnectionPool;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    new-instance v4, Lcom/xuannguyen/cmtoppo/service/HttpRequest;

    .line 46
    .line 47
    const-string v6, "GET"

    .line 48
    .line 49
    const/16 v10, 0x3e8

    .line 50
    .line 51
    const/16 v11, 0x49c

    .line 52
    .line 53
    const/4 v7, 0x0

    .line 54
    const/4 v8, 0x0

    .line 55
    const/16 v9, 0x3e8

    .line 56
    .line 57
    invoke-direct/range {v4 .. v11}, Lcom/xuannguyen/cmtoppo/service/HttpRequest;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[BIII)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v4}, Lokhttp3/ConnectionPool;->execute(Lcom/xuannguyen/cmtoppo/service/HttpRequest;)Lcom/xuannguyen/cmtoppo/service/HttpResponse;

    .line 61
    .line 62
    .line 63
    move-result-object p0
    :try_end_3f
    .catchall {:try_start_3 .. :try_end_3f} :catchall_4d

    .line 64
    :try_start_3f
    invoke-interface {p0}, Lcom/xuannguyen/cmtoppo/service/HttpResponse;->isSuccessful()Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-nez v0, :cond_53

    .line 69
    .line 70
    invoke-interface {p0}, Lcom/xuannguyen/cmtoppo/service/HttpResponse;->drainAndClose()V
    :try_end_48
    .catchall {:try_start_3f .. :try_end_48} :catchall_50

    .line 71
    .line 72
    .line 73
    :try_start_48
    invoke-interface {p0}, Ljava/io/Closeable;->close()V
    :try_end_4b
    .catchall {:try_start_48 .. :try_end_4b} :catchall_4d

    .line 74
    .line 75
    .line 76
    :goto_4b
    move-object p0, v1

    .line 77
    goto :goto_96

    .line 78
    :catchall_4d
    move-exception v0

    .line 79
    move-object p0, v0

    .line 80
    goto :goto_92

    .line 81
    :catchall_50
    move-exception v0

    .line 82
    move-object v2, v0

    .line 83
    goto :goto_84

    .line 84
    :cond_53
    :try_start_53
    sget-object v0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$postOnce$2$bytes$1;->INSTANCE$3:Lcom/xuannguyen/cmtoppo/service/ServiceClient$postOnce$2$bytes$1;

    .line 85
    .line 86
    const/high16 v2, 0x10000

    .line 87
    .line 88
    invoke-static {p0, v2, v3, v0}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->readBoundedBytes(Lcom/xuannguyen/cmtoppo/service/HttpResponse;IZLkotlin/jvm/functions/Function0;)[B

    .line 89
    .line 90
    .line 91
    move-result-object v0
    :try_end_5b
    .catchall {:try_start_53 .. :try_end_5b} :catchall_50

    .line 92
    if-nez v0, :cond_61

    .line 93
    .line 94
    :try_start_5d
    invoke-interface {p0}, Ljava/io/Closeable;->close()V
    :try_end_60
    .catchall {:try_start_5d .. :try_end_60} :catchall_4d

    .line 95
    .line 96
    .line 97
    goto :goto_4b

    .line 98
    :cond_61
    :try_start_61
    new-instance v2, Lorg/json/JSONObject;

    .line 99
    .line 100
    new-instance v3, Ljava/lang/String;

    .line 101
    .line 102
    sget-object v4, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 103
    .line 104
    invoke-direct {v3, v0, v4}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 105
    .line 106
    .line 107
    invoke-direct {v2, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_6d
    .catchall {:try_start_61 .. :try_end_6d} :catchall_50

    .line 108
    .line 109
    .line 110
    :try_start_6d
    invoke-interface {p0}, Ljava/io/Closeable;->close()V

    .line 111
    .line 112
    .line 113
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;

    .line 114
    .line 115
    invoke-static {}, Ljava/util/Base64;->getDecoder()Ljava/util/Base64$Decoder;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    const-string v0, "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAnoEVL9TZtiYFXXMK9yBvGhe5T5xJ3C3K2/gSd6456jf3qmiTCuby1gJIyCEgdr3qqNjbMtdSoTtk1nAOTWIo6F75J3p6BYYcrwIAB7RG9Nor12Xi7T4WeZVMo0PbzBuFj/nNyR1Sd7gBAhLUGnvkVtiihdZ5Dy7KJbV6XtdYAICtxfP+jU52xQhgxTz/sy+SvSK8BVu8Wq+zPV6rd4Z5ST9omJ4OIbMz197WxnsdTCqOqDNFG7rxRB7S6tGoXB4NISbEN3wkzkcDEz6n/R05/SPbnujRjXWXYB8ePs9iOKTF4v0T7gErxrvIGr9YxsvdPxrttpIOduBtXzPpeljrTwIDAQAB"

    .line 120
    .line 121
    invoke-virtual {p0, v0}, Ljava/util/Base64$Decoder;->decode(Ljava/lang/String;)[B

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 126
    .line 127
    .line 128
    invoke-static {v2, p0}, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->verifyAndParseVerifiedBomsResponse(Lorg/json/JSONObject;[B)Lcom/xuannguyen/cmtoppo/core/VivoVerifiedBomsBundle;

    .line 129
    .line 130
    .line 131
    move-result-object p0
    :try_end_83
    .catchall {:try_start_6d .. :try_end_83} :catchall_4d

    .line 132
    goto :goto_96

    .line 133
    :goto_84
    :try_start_84
    throw v2
    :try_end_85
    .catchall {:try_start_84 .. :try_end_85} :catchall_85

    .line 134
    :catchall_85
    move-exception v0

    .line 135
    :try_start_86
    invoke-static {p0, v2}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 136
    .line 137
    .line 138
    throw v0

    .line 139
    :cond_8a
    const-string p0, "HTTPS_REQUIRED"

    .line 140
    .line 141
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 142
    .line 143
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    throw v0
    :try_end_92
    .catchall {:try_start_86 .. :try_end_92} :catchall_4d

    .line 147
    :goto_92
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    :goto_96
    instance-of v0, p0, Lkotlin/Result$Failure;

    .line 152
    .line 153
    if-eqz v0, :cond_9b

    .line 154
    .line 155
    goto :goto_9c

    .line 156
    :cond_9b
    move-object v1, p0

    .line 157
    :goto_9c
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/VivoVerifiedBomsBundle;

    .line 158
    .line 159
    return-object v1
.end method

.method public final finishCleanup(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/core/IShellBridge;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 21

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v0, p4

    .line 6
    .line 7
    instance-of v1, v0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;

    .line 8
    .line 9
    if-eqz v1, :cond_1c

    .line 10
    .line 11
    move-object v1, v0

    .line 12
    check-cast v1, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;

    .line 13
    .line 14
    iget v4, v1, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;->label:I

    .line 15
    .line 16
    const/high16 v5, -0x80000000

    .line 17
    .line 18
    and-int v6, v4, v5

    .line 19
    .line 20
    if-eqz v6, :cond_1c

    .line 21
    .line 22
    sub-int/2addr v4, v5

    .line 23
    iput v4, v1, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;->label:I

    .line 24
    .line 25
    move-object/from16 v4, p0

    .line 26
    .line 27
    :goto_1a
    move-object v8, v1

    .line 28
    goto :goto_24

    .line 29
    :cond_1c
    new-instance v1, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;

    .line 30
    .line 31
    move-object/from16 v4, p0

    .line 32
    .line 33
    invoke-direct {v1, v4, v0}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;-><init>(Lcom/xuannguyen/cmtoppo/service/ServiceClient;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 34
    .line 35
    .line 36
    goto :goto_1a

    .line 37
    :goto_24
    iget-object v0, v8, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;->result:Ljava/lang/Object;

    .line 38
    .line 39
    sget-object v9, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 40
    .line 41
    iget v1, v8, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;->label:I

    .line 42
    .line 43
    sget-object v10, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 44
    .line 45
    const/4 v7, 0x1

    .line 46
    const/4 v11, 0x0

    .line 47
    if-eqz v1, :cond_50

    .line 48
    .line 49
    if-ne v1, v7, :cond_4a

    .line 50
    .line 51
    iget-object v1, v8, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;->L$6:Ljava/io/File;

    .line 52
    .line 53
    iget-object v2, v8, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;->L$5:Ljava/lang/String;

    .line 54
    .line 55
    iget-object v3, v8, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;->L$4:Ljava/io/File;

    .line 56
    .line 57
    iget-object v5, v8, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;->L$3:Lcom/xuannguyen/cmtoppo/core/SessionReceipt;

    .line 58
    .line 59
    iget-object v6, v8, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;->L$2:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 60
    .line 61
    iget-object v7, v8, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 62
    .line 63
    iget-object v8, v8, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;->L$0:Ljava/io/File;

    .line 64
    .line 65
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    move-object v12, v3

    .line 69
    move-object v15, v5

    .line 70
    move-object v4, v7

    .line 71
    move-object v3, v8

    .line 72
    move-object v5, v2

    .line 73
    goto/16 :goto_e1

    .line 74
    .line 75
    :cond_4a
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 76
    .line 77
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    return-object v11

    .line 81
    :cond_50
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    new-instance v0, Ljava/io/File;

    .line 85
    .line 86
    const-string v1, "snapshot.cleanup.ok"

    .line 87
    .line 88
    invoke-direct {v0, v2, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-nez v0, :cond_61

    .line 96
    .line 97
    goto :goto_82

    .line 98
    :cond_61
    invoke-static {v3, v2}, Lkotlin/ResultKt;->read(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/SessionReceipt;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    if-eqz v5, :cond_114

    .line 103
    .line 104
    new-instance v12, Ljava/io/File;

    .line 105
    .line 106
    const-string v0, "snapshot.cleanup.synced"

    .line 107
    .line 108
    invoke-direct {v12, v2, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v12}, Ljava/io/File;->isFile()Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-eqz v0, :cond_83

    .line 116
    .line 117
    sget-object v0, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 118
    .line 119
    invoke-static {v12, v0}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    iget-object v1, v5, Lcom/xuannguyen/cmtoppo/core/SessionReceipt;->hash:Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-eqz v0, :cond_83

    .line 130
    .line 131
    :goto_82
    return-object v10

    .line 132
    :cond_83
    invoke-interface/range {p3 .. p3}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->deviceBinding()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    new-instance v13, Ljava/io/File;

    .line 137
    .line 138
    const-string v0, "snapshot.cleanup.token"

    .line 139
    .line 140
    invoke-direct {v13, v2, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v13}, Ljava/io/File;->isFile()Z

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    if-eqz v0, :cond_b2

    .line 148
    .line 149
    :try_start_94
    sget-object v0, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 150
    .line 151
    invoke-static {v13, v0}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v6

    .line 155
    move-object/from16 v1, p0

    .line 156
    .line 157
    invoke-static/range {v1 .. v6}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->finishCleanup$confirm(Lcom/xuannguyen/cmtoppo/service/ServiceClient;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/SessionReceipt;Ljava/lang/String;)Lorg/json/JSONObject;

    .line 158
    .line 159
    .line 160
    move-result-object v0
    :try_end_a0
    .catch Lcom/xuannguyen/cmtoppo/service/ServiceFailure; {:try_start_94 .. :try_end_a0} :catch_a3

    .line 161
    move-object v14, v4

    .line 162
    move-object v15, v5

    .line 163
    goto :goto_b5

    .line 164
    :catch_a3
    move-exception v0

    .line 165
    move-object v14, v4

    .line 166
    move-object v15, v5

    .line 167
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;->code:Ljava/lang/String;

    .line 168
    .line 169
    const-string v4, "RECOVERY_INVALID"

    .line 170
    .line 171
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v1

    .line 175
    if-eqz v1, :cond_b1

    .line 176
    .line 177
    goto :goto_b4

    .line 178
    :cond_b1
    throw v0

    .line 179
    :cond_b2
    move-object v14, v4

    .line 180
    move-object v15, v5

    .line 181
    :goto_b4
    move-object v0, v11

    .line 182
    :goto_b5
    if-nez v0, :cond_f7

    .line 183
    .line 184
    invoke-static {v3, v2}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->cleanupHash(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v6

    .line 188
    iput-object v2, v8, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;->L$0:Ljava/io/File;

    .line 189
    .line 190
    iput-object v3, v8, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 191
    .line 192
    move-object/from16 v4, p3

    .line 193
    .line 194
    iput-object v4, v8, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;->L$2:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 195
    .line 196
    iput-object v15, v8, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;->L$3:Lcom/xuannguyen/cmtoppo/core/SessionReceipt;

    .line 197
    .line 198
    iput-object v12, v8, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;->L$4:Ljava/io/File;

    .line 199
    .line 200
    iput-object v14, v8, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;->L$5:Ljava/lang/String;

    .line 201
    .line 202
    iput-object v13, v8, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;->L$6:Ljava/io/File;

    .line 203
    .line 204
    iput v7, v8, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;->label:I

    .line 205
    .line 206
    const/4 v7, 0x0

    .line 207
    const-string v5, "cleanup"

    .line 208
    .line 209
    move-object/from16 v1, p0

    .line 210
    .line 211
    invoke-virtual/range {v1 .. v8}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->deploy(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/core/IShellBridge;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    if-ne v0, v9, :cond_d9

    .line 216
    .line 217
    return-object v9

    .line 218
    :cond_d9
    move-object/from16 v3, p1

    .line 219
    .line 220
    move-object/from16 v4, p2

    .line 221
    .line 222
    move-object/from16 v6, p3

    .line 223
    .line 224
    move-object v1, v13

    .line 225
    move-object v5, v14

    .line 226
    :goto_e1
    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    invoke-interface {v6, v0}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->cleanupSnapshot(Ljava/lang/String;)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    sget-object v0, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 234
    .line 235
    invoke-static {v1, v0}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v7

    .line 239
    move-object/from16 v2, p0

    .line 240
    .line 241
    move-object v6, v15

    .line 242
    invoke-static/range {v2 .. v7}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->finishCleanup$confirm(Lcom/xuannguyen/cmtoppo/service/ServiceClient;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/SessionReceipt;Ljava/lang/String;)Lorg/json/JSONObject;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    move-object v5, v6

    .line 247
    goto :goto_fa

    .line 248
    :cond_f7
    move-object/from16 v3, p1

    .line 249
    .line 250
    move-object v5, v15

    .line 251
    :goto_fa
    if-eqz v0, :cond_10e

    .line 252
    .line 253
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 254
    .line 255
    new-instance v1, Ljava/io/File;

    .line 256
    .line 257
    const-string v2, "service.json"

    .line 258
    .line 259
    invoke-direct {v1, v3, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 260
    .line 261
    .line 262
    invoke-static {v1, v0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Lorg/json/JSONObject;)V

    .line 263
    .line 264
    .line 265
    iget-object v0, v5, Lcom/xuannguyen/cmtoppo/core/SessionReceipt;->hash:Ljava/lang/String;

    .line 266
    .line 267
    invoke-static {v12, v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    return-object v10

    .line 271
    :cond_10e
    const-string v0, "Required value was null."

    .line 272
    .line 273
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    return-object v11

    .line 277
    :cond_114
    const/4 v0, 0x0

    .line 278
    new-array v0, v0, [Ljava/lang/Object;

    .line 279
    .line 280
    const v1, 0x7f0b012b

    .line 281
    .line 282
    .line 283
    invoke-static {v1, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->failText(I[Ljava/lang/Object;)V

    .line 284
    .line 285
    .line 286
    throw v11
.end method

.method public final generateKey(Ljava/io/File;[B)V
    .registers 23

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v0, p0

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->app:Landroid/app/Application;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v3, "android.hardware.strongbox_keystore"

    .line 14
    .line 15
    invoke-virtual {v0, v3}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const/4 v4, 0x0

    .line 20
    move v5, v4

    .line 21
    move v6, v5

    .line 22
    move v7, v6

    .line 23
    move v8, v7

    .line 24
    move v9, v8

    .line 25
    :goto_18
    if-lez v5, :cond_2f

    .line 26
    .line 27
    :try_start_1a
    invoke-static {}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->getKeys()Ljava/security/KeyStore;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->alias(Ljava/io/File;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v10

    .line 35
    invoke-virtual {v0, v10}, Ljava/security/KeyStore;->deleteEntry(Ljava/lang/String;)V
    :try_end_25
    .catchall {:try_start_1a .. :try_end_25} :catchall_26

    .line 36
    .line 37
    .line 38
    goto :goto_2f

    .line 39
    :catchall_26
    move-exception v0

    .line 40
    :try_start_27
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 41
    .line 42
    .line 43
    goto :goto_2f

    .line 44
    :catch_2b
    move-exception v0

    .line 45
    move v10, v5

    .line 46
    move-object v5, v0

    .line 47
    goto :goto_35

    .line 48
    :cond_2f
    :goto_2f
    add-int/lit8 v5, v5, 0x1

    .line 49
    .line 50
    invoke-static {v1, v2, v6}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->generateKeyOnce(Ljava/io/File;[BZ)V
    :try_end_34
    .catch Ljava/lang/Exception; {:try_start_27 .. :try_end_34} :catch_2b

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :goto_35
    sget-object v0, Lcom/xuannguyen/cmtoppo/service/KeyGenerationFailure;->internalCodeSuffix:Lkotlin/text/Regex;

    .line 55
    .line 56
    invoke-static {v5}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->from(Ljava/lang/Exception;)Lcom/xuannguyen/cmtoppo/service/KeyGenerationFailure;

    .line 57
    .line 58
    .line 59
    move-result-object v11

    .line 60
    :try_start_3b
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 61
    .line 62
    add-int/lit8 v0, v10, -0x1

    .line 63
    .line 64
    if-eqz v6, :cond_46

    .line 65
    .line 66
    const-string v12, "StrongBox"

    .line 67
    .line 68
    goto :goto_48

    .line 69
    :catchall_44
    move-exception v0

    .line 70
    goto :goto_79

    .line 71
    :cond_46
    const-string v12, "default"

    .line 72
    .line 73
    :goto_48
    invoke-virtual {v11}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v13

    .line 77
    new-instance v14, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    const-string v15, "KEY_GENERATION_FAILED attempt="

    .line 83
    .line 84
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const-string v0, " backend="

    .line 91
    .line 92
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string v0, " strongBoxAvailable="

    .line 99
    .line 100
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v14, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string v0, " "

    .line 107
    .line 108
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-static {v1, v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->log$default(Ljava/io/File;Ljava/lang/String;)V
    :try_end_78
    .catchall {:try_start_3b .. :try_end_78} :catchall_44

    .line 119
    .line 120
    .line 121
    goto :goto_7c

    .line 122
    :goto_79
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 123
    .line 124
    .line 125
    :goto_7c
    if-nez v6, :cond_f6

    .line 126
    .line 127
    add-int/lit8 v0, v7, 0x1

    .line 128
    .line 129
    const/4 v14, 0x1

    .line 130
    if-nez v8, :cond_a3

    .line 131
    .line 132
    if-eqz v2, :cond_87

    .line 133
    .line 134
    move v15, v14

    .line 135
    goto :goto_88

    .line 136
    :cond_87
    move v15, v4

    .line 137
    :goto_88
    if-eqz v3, :cond_a3

    .line 138
    .line 139
    if-eqz v15, :cond_a3

    .line 140
    .line 141
    iget-object v15, v11, Lcom/xuannguyen/cmtoppo/service/KeyGenerationFailure;->publicCode:Ljava/lang/Integer;

    .line 142
    .line 143
    if-nez v15, :cond_93

    .line 144
    .line 145
    const-wide/16 v16, 0x258

    .line 146
    .line 147
    goto :goto_9d

    .line 148
    :cond_93
    invoke-virtual {v15}, Ljava/lang/Integer;->intValue()I

    .line 149
    .line 150
    .line 151
    move-result v15

    .line 152
    const-wide/16 v16, 0x258

    .line 153
    .line 154
    const/16 v12, 0x10

    .line 155
    .line 156
    if-eq v15, v12, :cond_a1

    .line 157
    .line 158
    :goto_9d
    iget-boolean v12, v11, Lcom/xuannguyen/cmtoppo/service/KeyGenerationFailure;->keyMintNotProvisioned:Z

    .line 159
    .line 160
    if-eqz v12, :cond_a5

    .line 161
    .line 162
    :cond_a1
    move v12, v14

    .line 163
    goto :goto_a6

    .line 164
    :cond_a3
    const-wide/16 v16, 0x258

    .line 165
    .line 166
    :cond_a5
    move v12, v4

    .line 167
    :goto_a6
    const-wide/16 v18, 0x0

    .line 168
    .line 169
    if-nez v7, :cond_cf

    .line 170
    .line 171
    invoke-static {v11, v5}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->isTransientKeyGenOrRkpdFailure$app(Lcom/xuannguyen/cmtoppo/service/KeyGenerationFailure;Ljava/lang/Exception;)Z

    .line 172
    .line 173
    .line 174
    move-result v13

    .line 175
    if-eqz v13, :cond_cf

    .line 176
    .line 177
    invoke-virtual {v11, v4}, Lcom/xuannguyen/cmtoppo/service/KeyGenerationFailure;->retryDelayMillis(I)Ljava/lang/Long;

    .line 178
    .line 179
    .line 180
    move-result-object v5

    .line 181
    if-eqz v5, :cond_c5

    .line 182
    .line 183
    invoke-static {v11}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->isShortRkpdRetryCandidate$app(Lcom/xuannguyen/cmtoppo/service/KeyGenerationFailure;)Z

    .line 184
    .line 185
    .line 186
    move-result v7

    .line 187
    if-nez v7, :cond_bd

    .line 188
    .line 189
    goto :goto_be

    .line 190
    :cond_bd
    const/4 v5, 0x0

    .line 191
    :goto_be
    if-eqz v5, :cond_c5

    .line 192
    .line 193
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 194
    .line 195
    .line 196
    move-result-wide v12

    .line 197
    goto :goto_c7

    .line 198
    :cond_c5
    move-wide/from16 v12, v16

    .line 199
    .line 200
    :goto_c7
    cmp-long v5, v12, v18

    .line 201
    .line 202
    if-lez v5, :cond_f1

    .line 203
    .line 204
    invoke-static {v12, v13}, Ljava/lang/Thread;->sleep(J)V

    .line 205
    .line 206
    .line 207
    goto :goto_f1

    .line 208
    :cond_cf
    if-eqz v12, :cond_dc

    .line 209
    .line 210
    invoke-static {v11, v5}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->isTransientKeyGenOrRkpdFailure$app(Lcom/xuannguyen/cmtoppo/service/KeyGenerationFailure;Ljava/lang/Exception;)Z

    .line 211
    .line 212
    .line 213
    move-result v5

    .line 214
    xor-int/lit8 v9, v5, 0x1

    .line 215
    .line 216
    move v7, v0

    .line 217
    move v5, v10

    .line 218
    move v6, v14

    .line 219
    goto/16 :goto_18

    .line 220
    .line 221
    :cond_dc
    invoke-virtual {v11, v7}, Lcom/xuannguyen/cmtoppo/service/KeyGenerationFailure;->retryDelayMillis(I)Ljava/lang/Long;

    .line 222
    .line 223
    .line 224
    move-result-object v5

    .line 225
    if-eqz v5, :cond_f5

    .line 226
    .line 227
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 228
    .line 229
    .line 230
    move-result-wide v11

    .line 231
    cmp-long v7, v11, v18

    .line 232
    .line 233
    if-lez v7, :cond_f1

    .line 234
    .line 235
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 236
    .line 237
    .line 238
    move-result-wide v11

    .line 239
    invoke-static {v11, v12}, Ljava/lang/Thread;->sleep(J)V

    .line 240
    .line 241
    .line 242
    :cond_f1
    :goto_f1
    move v7, v0

    .line 243
    :goto_f2
    move v5, v10

    .line 244
    goto/16 :goto_18

    .line 245
    .line 246
    :cond_f5
    throw v11

    .line 247
    :cond_f6
    const-wide/16 v16, 0x258

    .line 248
    .line 249
    add-int/lit8 v0, v8, 0x1

    .line 250
    .line 251
    if-nez v8, :cond_107

    .line 252
    .line 253
    invoke-static {v11, v5}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->isTransientKeyGenOrRkpdFailure$app(Lcom/xuannguyen/cmtoppo/service/KeyGenerationFailure;Ljava/lang/Exception;)Z

    .line 254
    .line 255
    .line 256
    move-result v5

    .line 257
    if-eqz v5, :cond_107

    .line 258
    .line 259
    invoke-static/range {v16 .. v17}, Ljava/lang/Thread;->sleep(J)V

    .line 260
    .line 261
    .line 262
    move v8, v0

    .line 263
    goto :goto_f2

    .line 264
    :cond_107
    if-nez v9, :cond_112

    .line 265
    .line 266
    const/4 v5, 0x2

    .line 267
    if-ge v7, v5, :cond_112

    .line 268
    .line 269
    invoke-static/range {v16 .. v17}, Ljava/lang/Thread;->sleep(J)V

    .line 270
    .line 271
    .line 272
    move v8, v0

    .line 273
    move v6, v4

    .line 274
    goto :goto_f2

    .line 275
    :cond_112
    throw v11
.end method

.method public final keyOperation(Ljava/io/File;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
    .registers 11

    .line 1
    const/4 p0, 0x0

    .line 2
    :goto_1
    :try_start_1
    invoke-interface {p3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object p0
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_5} :catch_6

    .line 6
    return-object p0

    .line 7
    :catch_6
    move-exception v0

    .line 8
    sget-object v1, Lcom/xuannguyen/cmtoppo/service/KeyGenerationFailure;->internalCodeSuffix:Lkotlin/text/Regex;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->from(Ljava/lang/Exception;)Lcom/xuannguyen/cmtoppo/service/KeyGenerationFailure;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    new-instance v2, Lcom/xuannguyen/cmtoppo/service/KeyOperationFailure;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    if-nez v3, :cond_17

    .line 21
    .line 22
    const-string v3, ""

    .line 23
    .line 24
    :cond_17
    const-string v4, "CMT_KEY_GENERATION "

    .line 25
    .line 26
    invoke-static {v4, v3}, Lkotlin/text/StringsKt;->removePrefix(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    const-string v4, "CMT_KEY_OPERATION stage="

    .line 31
    .line 32
    const-string v5, " "

    .line 33
    .line 34
    invoke-static {v4, p2, v5, v3}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-direct {v2, v3, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    iput-object v1, v2, Lcom/xuannguyen/cmtoppo/service/KeyOperationFailure;->detail:Lcom/xuannguyen/cmtoppo/service/KeyGenerationFailure;

    .line 42
    .line 43
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 44
    .line 45
    .line 46
    :try_start_2d
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    new-instance v4, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    const-string v6, "KEY_OPERATION_FAILED attempt="

    .line 58
    .line 59
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-static {p1, v3}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->log$default(Ljava/io/File;Ljava/lang/String;)V
    :try_end_4d
    .catchall {:try_start_2d .. :try_end_4d} :catchall_4e

    .line 76
    .line 77
    .line 78
    goto :goto_52

    .line 79
    :catchall_4e
    move-exception v3

    .line 80
    invoke-static {v3}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 81
    .line 82
    .line 83
    :goto_52
    add-int/lit8 v3, p0, 0x1

    .line 84
    .line 85
    invoke-virtual {v1, p0}, Lcom/xuannguyen/cmtoppo/service/KeyGenerationFailure;->retryDelayMillis(I)Ljava/lang/Long;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    if-nez v4, :cond_6a

    .line 90
    .line 91
    if-nez p0, :cond_69

    .line 92
    .line 93
    invoke-static {v1, v0}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->isTransientKeyGenOrRkpdFailure$app(Lcom/xuannguyen/cmtoppo/service/KeyGenerationFailure;Ljava/lang/Exception;)Z

    .line 94
    .line 95
    .line 96
    move-result p0

    .line 97
    if-eqz p0, :cond_69

    .line 98
    .line 99
    const-wide/16 v0, 0x258

    .line 100
    .line 101
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    goto :goto_6a

    .line 106
    :cond_69
    const/4 v4, 0x0

    .line 107
    :cond_6a
    :goto_6a
    if-eqz v4, :cond_7f

    .line 108
    .line 109
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 110
    .line 111
    .line 112
    move-result-wide v0

    .line 113
    const-wide/16 v5, 0x0

    .line 114
    .line 115
    cmp-long p0, v0, v5

    .line 116
    .line 117
    if-lez p0, :cond_7d

    .line 118
    .line 119
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 120
    .line 121
    .line 122
    move-result-wide v0

    .line 123
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V

    .line 124
    .line 125
    .line 126
    :cond_7d
    move p0, v3

    .line 127
    goto :goto_1

    .line 128
    :cond_7f
    throw v2
.end method

.method public final notifyNetworkWait(Z)V
    .registers 2

    .line 1
    :try_start_0
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->onNetworkWaitChanged:Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda8;

    .line 2
    .line 3
    if-eqz p0, :cond_b

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda8;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_b
    .catchall {:try_start_0 .. :try_end_b} :catchall_c

    .line 10
    .line 11
    .line 12
    :cond_b
    return-void

    .line 13
    :catchall_c
    move-exception p0

    .line 14
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final pollVivoRfDiagnosisStatus(Ljava/lang/String;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;
    .registers 39

    .line 1
    const-string v0, "round"

    .line 2
    .line 3
    const-string v1, "https://cmtapp.choimaytau.com"

    .line 4
    .line 5
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-virtual/range {p2 .. p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    :try_start_a
    const-string v3, "https://"

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    invoke-static {v1, v3, v4}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eqz v3, :cond_4d6

    .line 19
    .line 20
    invoke-static/range {p1 .. p1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    sget-object v5, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 29
    .line 30
    invoke-virtual {v3, v5}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v7

    .line 34
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    invoke-static/range {p2 .. p2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3, v5}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    const-string v5, "^[0-9a-f]{12}$"

    .line 53
    .line 54
    invoke-static {v5}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v5, v7}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    invoke-virtual {v5}, Ljava/util/regex/Matcher;->matches()Z

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    if-eqz v5, :cond_a6

    .line 70
    .line 71
    const-string v5, "^[a-f0-9]{64}$"

    .line 72
    .line 73
    invoke-static {v5}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v5, v3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    invoke-virtual {v5}, Ljava/util/regex/Matcher;->matches()Z

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    if-nez v5, :cond_5a

    .line 89
    .line 90
    goto :goto_a6

    .line 91
    :cond_5a
    const/4 v5, 0x1

    .line 92
    new-array v6, v5, [C

    .line 93
    .line 94
    const/16 v8, 0x2f

    .line 95
    .line 96
    aput-char v8, v6, v4

    .line 97
    .line 98
    invoke-static {v1, v6}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/String;[C)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    new-instance v6, Ljava/lang/StringBuilder;

    .line 103
    .line 104
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const-string v1, "/api/cmt/vivo/rf-diagnose/"

    .line 111
    .line 112
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    const-string v1, "?deviceHash="

    .line 119
    .line 120
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v9

    .line 130
    move-object/from16 v1, p0

    .line 131
    .line 132
    invoke-virtual {v1, v9}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->transportFor(Ljava/lang/String;)Lokhttp3/ConnectionPool;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    new-instance v8, Lcom/xuannguyen/cmtoppo/service/HttpRequest;

    .line 137
    .line 138
    const-string v10, "GET"

    .line 139
    .line 140
    const/16 v14, 0x1f40

    .line 141
    .line 142
    const/16 v15, 0x49c

    .line 143
    .line 144
    const/4 v11, 0x0

    .line 145
    const/4 v12, 0x0

    .line 146
    const/16 v13, 0x1388

    .line 147
    .line 148
    invoke-direct/range {v8 .. v15}, Lcom/xuannguyen/cmtoppo/service/HttpRequest;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[BIII)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v1, v8}, Lokhttp3/ConnectionPool;->execute(Lcom/xuannguyen/cmtoppo/service/HttpRequest;)Lcom/xuannguyen/cmtoppo/service/HttpResponse;

    .line 152
    .line 153
    .line 154
    move-result-object v1
    :try_end_9a
    .catchall {:try_start_a .. :try_end_9a} :catchall_a9

    .line 155
    :try_start_9a
    invoke-interface {v1}, Lcom/xuannguyen/cmtoppo/service/HttpResponse;->isSuccessful()Z

    .line 156
    .line 157
    .line 158
    move-result v6

    .line 159
    if-nez v6, :cond_b0

    .line 160
    .line 161
    invoke-interface {v1}, Lcom/xuannguyen/cmtoppo/service/HttpResponse;->drainAndClose()V
    :try_end_a3
    .catchall {:try_start_9a .. :try_end_a3} :catchall_ac

    .line 162
    .line 163
    .line 164
    :try_start_a3
    invoke-interface {v1}, Ljava/io/Closeable;->close()V
    :try_end_a6
    .catchall {:try_start_a3 .. :try_end_a6} :catchall_a9

    .line 165
    .line 166
    .line 167
    :cond_a6
    :goto_a6
    const/4 v6, 0x0

    .line 168
    goto/16 :goto_4e2

    .line 169
    .line 170
    :catchall_a9
    move-exception v0

    .line 171
    goto/16 :goto_4de

    .line 172
    .line 173
    :catchall_ac
    move-exception v0

    .line 174
    move-object v2, v0

    .line 175
    goto/16 :goto_4d0

    .line 176
    .line 177
    :cond_b0
    :try_start_b0
    sget-object v6, Lcom/xuannguyen/cmtoppo/service/ServiceClient$postOnce$2$bytes$1;->INSTANCE$4:Lcom/xuannguyen/cmtoppo/service/ServiceClient$postOnce$2$bytes$1;

    .line 178
    .line 179
    const/high16 v8, 0x10000

    .line 180
    .line 181
    invoke-static {v1, v8, v4, v6}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->readBoundedBytes(Lcom/xuannguyen/cmtoppo/service/HttpResponse;IZLkotlin/jvm/functions/Function0;)[B

    .line 182
    .line 183
    .line 184
    move-result-object v6
    :try_end_b8
    .catchall {:try_start_b0 .. :try_end_b8} :catchall_ac

    .line 185
    if-nez v6, :cond_be

    .line 186
    .line 187
    :try_start_ba
    invoke-interface {v1}, Ljava/io/Closeable;->close()V
    :try_end_bd
    .catchall {:try_start_ba .. :try_end_bd} :catchall_a9

    .line 188
    .line 189
    .line 190
    goto :goto_a6

    .line 191
    :cond_be
    :try_start_be
    new-instance v8, Lorg/json/JSONObject;

    .line 192
    .line 193
    new-instance v9, Ljava/lang/String;

    .line 194
    .line 195
    sget-object v10, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 196
    .line 197
    invoke-direct {v9, v6, v10}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 198
    .line 199
    .line 200
    invoke-direct {v8, v9}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_ca
    .catchall {:try_start_be .. :try_end_ca} :catchall_ac

    .line 201
    .line 202
    .line 203
    :try_start_ca
    invoke-interface {v1}, Ljava/io/Closeable;->close()V

    .line 204
    .line 205
    .line 206
    const-string v1, "ok"

    .line 207
    .line 208
    invoke-virtual {v8, v1, v4}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 209
    .line 210
    .line 211
    move-result v1

    .line 212
    if-nez v1, :cond_d6

    .line 213
    .line 214
    goto :goto_a6

    .line 215
    :cond_d6
    const-string v1, "status"

    .line 216
    .line 217
    invoke-virtual {v8, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 222
    .line 223
    .line 224
    invoke-static {v1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 225
    .line 226
    .line 227
    move-result-object v1

    .line 228
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v1

    .line 232
    invoke-virtual {v8, v0, v5}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 233
    .line 234
    .line 235
    move-result v6

    .line 236
    if-ge v6, v5, :cond_ef

    .line 237
    .line 238
    move v9, v5

    .line 239
    goto :goto_f0

    .line 240
    :cond_ef
    move v9, v6

    .line 241
    :goto_f0
    const-string v6, "voiceCallConsent"

    .line 242
    .line 243
    invoke-virtual {v8, v6, v4}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 244
    .line 245
    .line 246
    move-result v10

    .line 247
    const-string v6, "rootCauseCategory"

    .line 248
    .line 249
    invoke-virtual {v8, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v6

    .line 253
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 254
    .line 255
    .line 256
    invoke-static {v6}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 257
    .line 258
    .line 259
    move-result-object v6

    .line 260
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v6

    .line 264
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 265
    .line 266
    .line 267
    move-result v11
    :try_end_10b
    .catchall {:try_start_ca .. :try_end_10b} :catchall_a9

    .line 268
    const-string v12, "null"

    .line 269
    .line 270
    if-lez v11, :cond_117

    .line 271
    .line 272
    :try_start_10f
    invoke-virtual {v6, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    move-result v11

    .line 276
    if-nez v11, :cond_117

    .line 277
    .line 278
    move-object v11, v6

    .line 279
    goto :goto_118

    .line 280
    :cond_117
    const/4 v11, 0x0

    .line 281
    :goto_118
    const-string v6, "customerSummaryVi"

    .line 282
    .line 283
    invoke-virtual {v8, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v6

    .line 287
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 288
    .line 289
    .line 290
    invoke-static {v6}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 291
    .line 292
    .line 293
    move-result-object v6

    .line 294
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v6

    .line 298
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 299
    .line 300
    .line 301
    move-result v13

    .line 302
    if-lez v13, :cond_136

    .line 303
    .line 304
    invoke-virtual {v6, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 305
    .line 306
    .line 307
    move-result v13

    .line 308
    if-nez v13, :cond_136

    .line 309
    .line 310
    goto :goto_137

    .line 311
    :cond_136
    const/4 v6, 0x0

    .line 312
    :goto_137
    const-string v13, "modelUsed"

    .line 313
    .line 314
    invoke-virtual {v8, v13}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v13

    .line 318
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 319
    .line 320
    .line 321
    invoke-static {v13}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 322
    .line 323
    .line 324
    move-result-object v13

    .line 325
    invoke-virtual {v13}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v13

    .line 329
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 330
    .line 331
    .line 332
    move-result v14

    .line 333
    if-lez v14, :cond_155

    .line 334
    .line 335
    invoke-virtual {v13, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 336
    .line 337
    .line 338
    move-result v14

    .line 339
    if-nez v14, :cond_155

    .line 340
    .line 341
    goto :goto_156

    .line 342
    :cond_155
    const/4 v13, 0x0

    .line 343
    :goto_156
    invoke-static {}, Ljava/util/Base64;->getDecoder()Ljava/util/Base64$Decoder;

    .line 344
    .line 345
    .line 346
    move-result-object v14

    .line 347
    const-string v15, "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAnoEVL9TZtiYFXXMK9yBvGhe5T5xJ3C3K2/gSd6456jf3qmiTCuby1gJIyCEgdr3qqNjbMtdSoTtk1nAOTWIo6F75J3p6BYYcrwIAB7RG9Nor12Xi7T4WeZVMo0PbzBuFj/nNyR1Sd7gBAhLUGnvkVtiihdZ5Dy7KJbV6XtdYAICtxfP+jU52xQhgxTz/sy+SvSK8BVu8Wq+zPV6rd4Z5ST9omJ4OIbMz197WxnsdTCqOqDNFG7rxRB7S6tGoXB4NISbEN3wkzkcDEz6n/R05/SPbnujRjXWXYB8ePs9iOKTF4v0T7gErxrvIGr9YxsvdPxrttpIOduBtXzPpeljrTwIDAQAB"

    .line 348
    .line 349
    invoke-virtual {v14, v15}, Ljava/util/Base64$Decoder;->decode(Ljava/lang/String;)[B

    .line 350
    .line 351
    .line 352
    move-result-object v14

    .line 353
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 354
    .line 355
    .line 356
    move-result-wide v15

    .line 357
    const-wide/16 v17, 0x3e8

    .line 358
    .line 359
    move-object/from16 p0, v6

    .line 360
    .line 361
    div-long v5, v15, v17

    .line 362
    .line 363
    const-string v15, "probePlan"

    .line 364
    .line 365
    invoke-virtual {v8, v15}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 366
    .line 367
    .line 368
    move-result-object v15

    .line 369
    const-string v2, "PROBE_REQUESTED"

    .line 370
    .line 371
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 372
    .line 373
    .line 374
    move-result v2

    .line 375
    if-eqz v2, :cond_184

    .line 376
    .line 377
    if-eqz v15, :cond_184

    .line 378
    .line 379
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;

    .line 380
    .line 381
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 382
    .line 383
    .line 384
    invoke-static {v15, v14, v3, v5, v6}, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->verifyAndParseSignedRfProbe(Lorg/json/JSONObject;[BLjava/lang/String;J)Lcom/xuannguyen/cmtoppo/core/VivoSignedRfProbeBundle;

    .line 385
    .line 386
    .line 387
    move-result-object v2

    .line 388
    goto :goto_185

    .line 389
    :cond_184
    const/4 v2, 0x0

    .line 390
    :goto_185
    const-string v15, "recipe"

    .line 391
    .line 392
    invoke-virtual {v8, v15}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 393
    .line 394
    .line 395
    move-result-object v15

    .line 396
    const-string v4, "READY_TO_APPLY"

    .line 397
    .line 398
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 399
    .line 400
    .line 401
    move-result v4

    .line 402
    if-eqz v4, :cond_1a0

    .line 403
    .line 404
    if-eqz v15, :cond_1a0

    .line 405
    .line 406
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;

    .line 407
    .line 408
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 409
    .line 410
    .line 411
    invoke-static {v15, v14, v3, v5, v6}, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->verifyAndParseSignedRfRecipe(Lorg/json/JSONObject;[BLjava/lang/String;J)Lcom/xuannguyen/cmtoppo/core/VivoSignedRfRecipeBundle;

    .line 412
    .line 413
    .line 414
    move-result-object v3

    .line 415
    move-object v15, v3

    .line 416
    goto :goto_1a1

    .line 417
    :cond_1a0
    const/4 v15, 0x0

    .line 418
    :goto_1a1
    const-string v3, "progressLogs"

    .line 419
    .line 420
    invoke-virtual {v8, v3}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 421
    .line 422
    .line 423
    move-result-object v3

    .line 424
    if-eqz v3, :cond_1ec

    .line 425
    .line 426
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    .line 427
    .line 428
    .line 429
    move-result v4

    .line 430
    const/4 v5, 0x0

    .line 431
    invoke-static {v5, v4}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 432
    .line 433
    .line 434
    move-result-object v4

    .line 435
    new-instance v5, Ljava/util/ArrayList;

    .line 436
    .line 437
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 438
    .line 439
    .line 440
    invoke-virtual {v4}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 441
    .line 442
    .line 443
    move-result-object v4

    .line 444
    :cond_1bb
    :goto_1bb
    move-object v6, v4

    .line 445
    check-cast v6, Lkotlin/ranges/IntProgressionIterator;

    .line 446
    .line 447
    iget-boolean v6, v6, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 448
    .line 449
    if-eqz v6, :cond_1ed

    .line 450
    .line 451
    move-object v6, v4

    .line 452
    check-cast v6, Lkotlin/ranges/IntProgressionIterator;

    .line 453
    .line 454
    invoke-virtual {v6}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    .line 455
    .line 456
    .line 457
    move-result v6

    .line 458
    invoke-virtual {v3, v6}, Lorg/json/JSONArray;->optString(I)Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    move-result-object v6

    .line 462
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 463
    .line 464
    .line 465
    invoke-static {v6}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 466
    .line 467
    .line 468
    move-result-object v6

    .line 469
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 470
    .line 471
    .line 472
    move-result-object v6

    .line 473
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 474
    .line 475
    .line 476
    move-result v14

    .line 477
    if-lez v14, :cond_1e5

    .line 478
    .line 479
    invoke-virtual {v6, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 480
    .line 481
    .line 482
    move-result v14

    .line 483
    if-nez v14, :cond_1e5

    .line 484
    .line 485
    goto :goto_1e6

    .line 486
    :cond_1e5
    const/4 v6, 0x0

    .line 487
    :goto_1e6
    if-eqz v6, :cond_1bb

    .line 488
    .line 489
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1eb
    .catchall {:try_start_10f .. :try_end_1eb} :catchall_a9

    .line 490
    .line 491
    .line 492
    goto :goto_1bb

    .line 493
    :cond_1ec
    const/4 v5, 0x0

    .line 494
    :cond_1ed
    sget-object v3, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 495
    .line 496
    if-nez v5, :cond_1f2

    .line 497
    .line 498
    move-object v5, v3

    .line 499
    :cond_1f2
    :try_start_1f2
    const-string v4, "pendingUserPrompt"

    .line 500
    .line 501
    invoke-virtual {v8, v4}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 502
    .line 503
    .line 504
    move-result-object v4

    .line 505
    if-eqz v4, :cond_311

    .line 506
    .line 507
    const-string v6, "promptId"

    .line 508
    .line 509
    invoke-virtual {v4, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object v6

    .line 513
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 514
    .line 515
    .line 516
    invoke-static {v6}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 517
    .line 518
    .line 519
    move-result-object v6

    .line 520
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 521
    .line 522
    .line 523
    move-result-object v18

    .line 524
    const-string v6, "kind"

    .line 525
    .line 526
    invoke-virtual {v4, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 527
    .line 528
    .line 529
    move-result-object v6

    .line 530
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 531
    .line 532
    .line 533
    invoke-static {v6}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 534
    .line 535
    .line 536
    move-result-object v6

    .line 537
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 538
    .line 539
    .line 540
    move-result-object v19

    .line 541
    const-string v6, "questionVi"

    .line 542
    .line 543
    invoke-virtual {v4, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 544
    .line 545
    .line 546
    move-result-object v6

    .line 547
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 548
    .line 549
    .line 550
    invoke-static {v6}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 551
    .line 552
    .line 553
    move-result-object v6

    .line 554
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 555
    .line 556
    .line 557
    move-result-object v20

    .line 558
    const-string v6, "options"

    .line 559
    .line 560
    invoke-virtual {v4, v6}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 561
    .line 562
    .line 563
    move-result-object v6

    .line 564
    if-eqz v6, :cond_2d7

    .line 565
    .line 566
    invoke-virtual {v6}, Lorg/json/JSONArray;->length()I

    .line 567
    .line 568
    .line 569
    move-result v12

    .line 570
    const/4 v14, 0x0

    .line 571
    invoke-static {v14, v12}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 572
    .line 573
    .line 574
    move-result-object v12

    .line 575
    new-instance v14, Ljava/util/ArrayList;

    .line 576
    .line 577
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 578
    .line 579
    .line 580
    invoke-virtual {v12}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 581
    .line 582
    .line 583
    move-result-object v12

    .line 584
    move-object/from16 p2, v1

    .line 585
    .line 586
    :goto_249
    move-object v1, v12

    .line 587
    check-cast v1, Lkotlin/ranges/IntProgressionIterator;

    .line 588
    .line 589
    iget-boolean v1, v1, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 590
    .line 591
    if-eqz v1, :cond_2cc

    .line 592
    .line 593
    move-object v1, v12

    .line 594
    check-cast v1, Lkotlin/ranges/IntProgressionIterator;

    .line 595
    .line 596
    invoke-virtual {v1}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    .line 597
    .line 598
    .line 599
    move-result v1

    .line 600
    invoke-virtual {v6, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 601
    .line 602
    .line 603
    move-result-object v1

    .line 604
    if-nez v1, :cond_26b

    .line 605
    .line 606
    move-object/from16 v24, v2

    .line 607
    .line 608
    move-object/from16 v25, v3

    .line 609
    .line 610
    :goto_261
    move-object/from16 v26, v5

    .line 611
    .line 612
    move-object/from16 v17, v6

    .line 613
    .line 614
    move-object/from16 v27, v7

    .line 615
    .line 616
    move/from16 v28, v9

    .line 617
    .line 618
    const/4 v5, 0x0

    .line 619
    goto :goto_2b9

    .line 620
    :cond_26b
    move-object/from16 v24, v2

    .line 621
    .line 622
    const-string v2, "id"

    .line 623
    .line 624
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 625
    .line 626
    .line 627
    move-result-object v2

    .line 628
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 629
    .line 630
    .line 631
    invoke-static {v2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 632
    .line 633
    .line 634
    move-result-object v2

    .line 635
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 636
    .line 637
    .line 638
    move-result-object v2

    .line 639
    move-object/from16 v25, v3

    .line 640
    .line 641
    const-string v3, "labelVi"

    .line 642
    .line 643
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 644
    .line 645
    .line 646
    move-result-object v3

    .line 647
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 648
    .line 649
    .line 650
    invoke-static {v3}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 651
    .line 652
    .line 653
    move-result-object v3

    .line 654
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 655
    .line 656
    .line 657
    move-result-object v3

    .line 658
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 659
    .line 660
    .line 661
    move-result v17

    .line 662
    if-nez v17, :cond_298

    .line 663
    .line 664
    goto :goto_29e

    .line 665
    :cond_298
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 666
    .line 667
    .line 668
    move-result v17

    .line 669
    if-nez v17, :cond_29f

    .line 670
    .line 671
    :goto_29e
    goto :goto_261

    .line 672
    :cond_29f
    move-object/from16 v26, v5

    .line 673
    .line 674
    new-instance v5, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;

    .line 675
    .line 676
    move-object/from16 v17, v6

    .line 677
    .line 678
    const-string v6, "grantsVoiceCallTest"

    .line 679
    .line 680
    move-object/from16 v27, v7

    .line 681
    .line 682
    const/4 v7, 0x0

    .line 683
    invoke-virtual {v1, v6, v7}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 684
    .line 685
    .line 686
    move-result v6

    .line 687
    move/from16 v28, v9

    .line 688
    .line 689
    const-string v9, "resolvesVerifyPass"

    .line 690
    .line 691
    invoke-virtual {v1, v9, v7}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 692
    .line 693
    .line 694
    move-result v1

    .line 695
    invoke-direct {v5, v2, v3, v6, v1}, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;-><init>(Ljava/lang/String;Ljava/lang/String;ZZ)V

    .line 696
    .line 697
    .line 698
    :goto_2b9
    if-eqz v5, :cond_2be

    .line 699
    .line 700
    invoke-virtual {v14, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 701
    .line 702
    .line 703
    :cond_2be
    move-object/from16 v6, v17

    .line 704
    .line 705
    move-object/from16 v2, v24

    .line 706
    .line 707
    move-object/from16 v3, v25

    .line 708
    .line 709
    move-object/from16 v5, v26

    .line 710
    .line 711
    move-object/from16 v7, v27

    .line 712
    .line 713
    move/from16 v9, v28

    .line 714
    .line 715
    goto/16 :goto_249

    .line 716
    .line 717
    :cond_2cc
    :goto_2cc
    move-object/from16 v24, v2

    .line 718
    .line 719
    move-object/from16 v25, v3

    .line 720
    .line 721
    move-object/from16 v26, v5

    .line 722
    .line 723
    move-object/from16 v27, v7

    .line 724
    .line 725
    move/from16 v28, v9

    .line 726
    .line 727
    goto :goto_2db

    .line 728
    :cond_2d7
    move-object/from16 p2, v1

    .line 729
    .line 730
    const/4 v14, 0x0

    .line 731
    goto :goto_2cc

    .line 732
    :goto_2db
    if-nez v14, :cond_2e0

    .line 733
    .line 734
    move-object/from16 v21, v25

    .line 735
    .line 736
    goto :goto_2e2

    .line 737
    :cond_2e0
    move-object/from16 v21, v14

    .line 738
    .line 739
    :goto_2e2
    invoke-virtual/range {v18 .. v18}, Ljava/lang/String;->length()I

    .line 740
    .line 741
    .line 742
    move-result v1

    .line 743
    if-lez v1, :cond_31d

    .line 744
    .line 745
    invoke-virtual/range {v20 .. v20}, Ljava/lang/String;->length()I

    .line 746
    .line 747
    .line 748
    move-result v1

    .line 749
    if-lez v1, :cond_31d

    .line 750
    .line 751
    invoke-interface/range {v21 .. v21}, Ljava/util/Collection;->isEmpty()Z

    .line 752
    .line 753
    .line 754
    move-result v1

    .line 755
    if-nez v1, :cond_31d

    .line 756
    .line 757
    new-instance v17, Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;

    .line 758
    .line 759
    const-string v1, "allowFreeText"

    .line 760
    .line 761
    const/4 v2, 0x1

    .line 762
    invoke-virtual {v4, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 763
    .line 764
    .line 765
    move-result v22

    .line 766
    const-string v1, "idleAutoCommitSec"

    .line 767
    .line 768
    const/16 v2, 0x12c

    .line 769
    .line 770
    invoke-virtual {v4, v1, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 771
    .line 772
    .line 773
    move-result v1

    .line 774
    const/16 v2, 0x1e

    .line 775
    .line 776
    const/16 v3, 0x384

    .line 777
    .line 778
    invoke-static {v1, v2, v3}, Lkotlin/UnsignedKt;->coerceIn(III)I

    .line 779
    .line 780
    .line 781
    move-result v23

    .line 782
    invoke-direct/range {v17 .. v23}, Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZI)V

    .line 783
    .line 784
    .line 785
    goto :goto_31f

    .line 786
    :cond_311
    move-object/from16 p2, v1

    .line 787
    .line 788
    move-object/from16 v24, v2

    .line 789
    .line 790
    move-object/from16 v25, v3

    .line 791
    .line 792
    move-object/from16 v26, v5

    .line 793
    .line 794
    move-object/from16 v27, v7

    .line 795
    .line 796
    move/from16 v28, v9

    .line 797
    .line 798
    :cond_31d
    const/16 v17, 0x0

    .line 799
    .line 800
    :goto_31f
    const-string v1, "conversationTurns"

    .line 801
    .line 802
    invoke-virtual {v8, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 803
    .line 804
    .line 805
    move-result-object v1

    .line 806
    if-eqz v1, :cond_392

    .line 807
    .line 808
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    .line 809
    .line 810
    .line 811
    move-result v2

    .line 812
    const/4 v14, 0x0

    .line 813
    invoke-static {v14, v2}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 814
    .line 815
    .line 816
    move-result-object v2

    .line 817
    new-instance v3, Ljava/util/ArrayList;

    .line 818
    .line 819
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 820
    .line 821
    .line 822
    invoke-virtual {v2}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 823
    .line 824
    .line 825
    move-result-object v2

    .line 826
    :cond_339
    :goto_339
    move-object v4, v2

    .line 827
    check-cast v4, Lkotlin/ranges/IntProgressionIterator;

    .line 828
    .line 829
    iget-boolean v4, v4, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 830
    .line 831
    if-eqz v4, :cond_393

    .line 832
    .line 833
    move-object v4, v2

    .line 834
    check-cast v4, Lkotlin/ranges/IntProgressionIterator;

    .line 835
    .line 836
    invoke-virtual {v4}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    .line 837
    .line 838
    .line 839
    move-result v4

    .line 840
    invoke-virtual {v1, v4}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 841
    .line 842
    .line 843
    move-result-object v4

    .line 844
    if-nez v4, :cond_34f

    .line 845
    .line 846
    :goto_34d
    const/4 v7, 0x0

    .line 847
    goto :goto_38c

    .line 848
    :cond_34f
    const-string v5, "role"

    .line 849
    .line 850
    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 851
    .line 852
    .line 853
    move-result-object v5

    .line 854
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 855
    .line 856
    .line 857
    invoke-static {v5}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 858
    .line 859
    .line 860
    move-result-object v5

    .line 861
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 862
    .line 863
    .line 864
    move-result-object v5

    .line 865
    const-string v6, "textVi"

    .line 866
    .line 867
    invoke-virtual {v4, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 868
    .line 869
    .line 870
    move-result-object v6

    .line 871
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 872
    .line 873
    .line 874
    invoke-static {v6}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 875
    .line 876
    .line 877
    move-result-object v6

    .line 878
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 879
    .line 880
    .line 881
    move-result-object v6

    .line 882
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 883
    .line 884
    .line 885
    move-result v7

    .line 886
    if-nez v7, :cond_378

    .line 887
    .line 888
    goto :goto_37e

    .line 889
    :cond_378
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 890
    .line 891
    .line 892
    move-result v7

    .line 893
    if-nez v7, :cond_37f

    .line 894
    .line 895
    :goto_37e
    goto :goto_34d

    .line 896
    :cond_37f
    new-instance v7, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;

    .line 897
    .line 898
    const/4 v9, 0x1

    .line 899
    invoke-virtual {v4, v0, v9}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 900
    .line 901
    .line 902
    move-result v4

    .line 903
    if-ge v4, v9, :cond_389

    .line 904
    .line 905
    const/4 v4, 0x1

    .line 906
    :cond_389
    invoke-direct {v7, v5, v4, v6}, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 907
    .line 908
    .line 909
    :goto_38c
    if-eqz v7, :cond_339

    .line 910
    .line 911
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 912
    .line 913
    .line 914
    goto :goto_339

    .line 915
    :cond_392
    const/4 v3, 0x0

    .line 916
    :cond_393
    if-nez v3, :cond_398

    .line 917
    .line 918
    move-object/from16 v18, v25

    .line 919
    .line 920
    goto :goto_39a

    .line 921
    :cond_398
    move-object/from16 v18, v3

    .line 922
    .line 923
    :goto_39a
    const-string v0, "lastVerifySummary"

    .line 924
    .line 925
    invoke-virtual {v8, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 926
    .line 927
    .line 928
    move-result-object v0

    .line 929
    if-eqz v0, :cond_3ec

    .line 930
    .line 931
    const-string v1, "before"

    .line 932
    .line 933
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 934
    .line 935
    .line 936
    move-result-object v1

    .line 937
    const-string v2, "after"

    .line 938
    .line 939
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 940
    .line 941
    .line 942
    move-result-object v2

    .line 943
    new-instance v29, Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    .line 944
    .line 945
    const-string v3, "all6GatesPass"

    .line 946
    .line 947
    const/4 v9, 0x1

    .line 948
    invoke-virtual {v0, v3, v9}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 949
    .line 950
    .line 951
    move-result v30
    :try_end_3b7
    .catchall {:try_start_1f2 .. :try_end_3b7} :catchall_a9

    .line 952
    const-string v0, "loss_pct"

    .line 953
    .line 954
    const/4 v3, -0x1

    .line 955
    if-eqz v1, :cond_3c3

    .line 956
    .line 957
    :try_start_3bc
    invoke-virtual {v1, v0, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 958
    .line 959
    .line 960
    move-result v4

    .line 961
    move/from16 v31, v4

    .line 962
    .line 963
    goto :goto_3c5

    .line 964
    :cond_3c3
    move/from16 v31, v3

    .line 965
    .line 966
    :goto_3c5
    if-eqz v2, :cond_3cb

    .line 967
    .line 968
    invoke-virtual {v2, v0, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 969
    .line 970
    .line 971
    move-result v3
    :try_end_3cb
    .catchall {:try_start_3bc .. :try_end_3cb} :catchall_a9

    .line 972
    :cond_3cb
    move/from16 v32, v3

    .line 973
    .line 974
    const-string v0, "rsrp"

    .line 975
    .line 976
    const/16 v3, -0x3e7

    .line 977
    .line 978
    if-eqz v1, :cond_3da

    .line 979
    .line 980
    :try_start_3d3
    invoke-virtual {v1, v0, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 981
    .line 982
    .line 983
    move-result v1

    .line 984
    move/from16 v33, v1

    .line 985
    .line 986
    goto :goto_3dc

    .line 987
    :cond_3da
    move/from16 v33, v3

    .line 988
    .line 989
    :goto_3dc
    if-eqz v2, :cond_3e2

    .line 990
    .line 991
    invoke-virtual {v2, v0, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 992
    .line 993
    .line 994
    move-result v3

    .line 995
    :cond_3e2
    move/from16 v34, v3

    .line 996
    .line 997
    const/16 v35, 0xe0

    .line 998
    .line 999
    invoke-direct/range {v29 .. v35}, Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;-><init>(ZIIIII)V

    .line 1000
    .line 1001
    .line 1002
    move-object/from16 v19, v29

    .line 1003
    .line 1004
    goto :goto_3ee

    .line 1005
    :cond_3ec
    const/16 v19, 0x0

    .line 1006
    .line 1007
    :goto_3ee
    const-string v0, "unprovisionedVolteSims"

    .line 1008
    .line 1009
    invoke-virtual {v8, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 1010
    .line 1011
    .line 1012
    move-result-object v0

    .line 1013
    if-eqz v0, :cond_49c

    .line 1014
    .line 1015
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 1016
    .line 1017
    .line 1018
    move-result v1

    .line 1019
    const/4 v14, 0x0

    .line 1020
    invoke-static {v14, v1}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 1021
    .line 1022
    .line 1023
    move-result-object v1

    .line 1024
    new-instance v2, Ljava/util/ArrayList;

    .line 1025
    .line 1026
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 1027
    .line 1028
    .line 1029
    invoke-virtual {v1}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 1030
    .line 1031
    .line 1032
    move-result-object v1

    .line 1033
    :cond_408
    :goto_408
    move-object v3, v1

    .line 1034
    check-cast v3, Lkotlin/ranges/IntProgressionIterator;

    .line 1035
    .line 1036
    iget-boolean v3, v3, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 1037
    .line 1038
    if-eqz v3, :cond_49d

    .line 1039
    .line 1040
    move-object v3, v1

    .line 1041
    check-cast v3, Lkotlin/ranges/IntProgressionIterator;

    .line 1042
    .line 1043
    invoke-virtual {v3}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    .line 1044
    .line 1045
    .line 1046
    move-result v3

    .line 1047
    invoke-virtual {v0, v3}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 1048
    .line 1049
    .line 1050
    move-result-object v3

    .line 1051
    if-nez v3, :cond_420

    .line 1052
    .line 1053
    const/4 v3, 0x0

    .line 1054
    const/4 v9, 0x1

    .line 1055
    goto/16 :goto_495

    .line 1056
    .line 1057
    :cond_420
    const-string v4, "slot"

    .line 1058
    .line 1059
    const/4 v14, 0x0

    .line 1060
    invoke-virtual {v3, v4, v14}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 1061
    .line 1062
    .line 1063
    move-result v4

    .line 1064
    const/4 v9, 0x1

    .line 1065
    if-gt v9, v4, :cond_494

    .line 1066
    .line 1067
    const/4 v5, 0x3

    .line 1068
    if-ge v4, v5, :cond_494

    .line 1069
    .line 1070
    const-string v5, "carrier"

    .line 1071
    .line 1072
    invoke-virtual {v3, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 1073
    .line 1074
    .line 1075
    move-result-object v5

    .line 1076
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1077
    .line 1078
    .line 1079
    invoke-static {v5}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1080
    .line 1081
    .line 1082
    move-result-object v5

    .line 1083
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1084
    .line 1085
    .line 1086
    move-result-object v5

    .line 1087
    const-string v6, "plmn"

    .line 1088
    .line 1089
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 1090
    .line 1091
    .line 1092
    move-result-object v6

    .line 1093
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1094
    .line 1095
    .line 1096
    invoke-static {v6}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1097
    .line 1098
    .line 1099
    move-result-object v6

    .line 1100
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1101
    .line 1102
    .line 1103
    move-result-object v31

    .line 1104
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 1105
    .line 1106
    .line 1107
    move-result v6

    .line 1108
    if-nez v6, :cond_466

    .line 1109
    .line 1110
    new-instance v5, Ljava/lang/StringBuilder;

    .line 1111
    .line 1112
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 1113
    .line 1114
    .line 1115
    const-string v6, "SIM "

    .line 1116
    .line 1117
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1118
    .line 1119
    .line 1120
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1121
    .line 1122
    .line 1123
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1124
    .line 1125
    .line 1126
    move-result-object v5

    .line 1127
    :cond_466
    move-object/from16 v32, v5

    .line 1128
    .line 1129
    const-string v5, "smsNumber"

    .line 1130
    .line 1131
    invoke-virtual {v3, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 1132
    .line 1133
    .line 1134
    move-result-object v5

    .line 1135
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1136
    .line 1137
    .line 1138
    invoke-static {v5}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1139
    .line 1140
    .line 1141
    move-result-object v5

    .line 1142
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1143
    .line 1144
    .line 1145
    move-result-object v33

    .line 1146
    const-string v5, "smsBody"

    .line 1147
    .line 1148
    invoke-virtual {v3, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 1149
    .line 1150
    .line 1151
    move-result-object v3

    .line 1152
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1153
    .line 1154
    .line 1155
    invoke-static {v3}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1156
    .line 1157
    .line 1158
    move-result-object v3

    .line 1159
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1160
    .line 1161
    .line 1162
    move-result-object v34

    .line 1163
    new-instance v29, Lcom/xuannguyen/cmtoppo/core/VivoRfUnprovisionedVolteSim;

    .line 1164
    .line 1165
    move/from16 v30, v4

    .line 1166
    .line 1167
    invoke-direct/range {v29 .. v34}, Lcom/xuannguyen/cmtoppo/core/VivoRfUnprovisionedVolteSim;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1168
    .line 1169
    .line 1170
    move-object/from16 v3, v29

    .line 1171
    .line 1172
    goto :goto_495

    .line 1173
    :cond_494
    const/4 v3, 0x0

    .line 1174
    :goto_495
    if-eqz v3, :cond_408

    .line 1175
    .line 1176
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1177
    .line 1178
    .line 1179
    goto/16 :goto_408

    .line 1180
    .line 1181
    :cond_49c
    const/4 v2, 0x0

    .line 1182
    :cond_49d
    if-nez v2, :cond_4a2

    .line 1183
    .line 1184
    move-object/from16 v23, v25

    .line 1185
    .line 1186
    goto :goto_4a4

    .line 1187
    :cond_4a2
    move-object/from16 v23, v2

    .line 1188
    .line 1189
    :goto_4a4
    new-instance v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;

    .line 1190
    .line 1191
    const-string v0, "canFollowUp"

    .line 1192
    .line 1193
    const/4 v14, 0x0

    .line 1194
    invoke-virtual {v8, v0, v14}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 1195
    .line 1196
    .line 1197
    move-result v20

    .line 1198
    const-string v0, "followUpRemaining"

    .line 1199
    .line 1200
    invoke-virtual {v8, v0, v14}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 1201
    .line 1202
    .line 1203
    move-result v5

    .line 1204
    if-gez v5, :cond_4b8

    .line 1205
    .line 1206
    move/from16 v21, v14

    .line 1207
    .line 1208
    goto :goto_4ba

    .line 1209
    :cond_4b8
    move/from16 v21, v5

    .line 1210
    .line 1211
    :goto_4ba
    const-string v0, "rfTelemetryDegraded"

    .line 1212
    .line 1213
    invoke-virtual {v8, v0, v14}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 1214
    .line 1215
    .line 1216
    move-result v22

    .line 1217
    move-object/from16 v12, p0

    .line 1218
    .line 1219
    move-object/from16 v8, p2

    .line 1220
    .line 1221
    move-object/from16 v14, v24

    .line 1222
    .line 1223
    move-object/from16 v16, v26

    .line 1224
    .line 1225
    move-object/from16 v7, v27

    .line 1226
    .line 1227
    move/from16 v9, v28

    .line 1228
    .line 1229
    invoke-direct/range {v6 .. v23}, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;-><init>(Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoSignedRfProbeBundle;Lcom/xuannguyen/cmtoppo/core/VivoSignedRfRecipeBundle;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;ZIZLjava/util/List;)V
    :try_end_4cf
    .catchall {:try_start_3d3 .. :try_end_4cf} :catchall_a9

    .line 1230
    .line 1231
    .line 1232
    goto :goto_4e2

    .line 1233
    :goto_4d0
    :try_start_4d0
    throw v2
    :try_end_4d1
    .catchall {:try_start_4d0 .. :try_end_4d1} :catchall_4d1

    .line 1234
    :catchall_4d1
    move-exception v0

    .line 1235
    :try_start_4d2
    invoke-static {v1, v2}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1236
    .line 1237
    .line 1238
    throw v0

    .line 1239
    :cond_4d6
    const-string v0, "HTTPS_REQUIRED"

    .line 1240
    .line 1241
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1242
    .line 1243
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1244
    .line 1245
    .line 1246
    throw v1
    :try_end_4de
    .catchall {:try_start_4d2 .. :try_end_4de} :catchall_a9

    .line 1247
    :goto_4de
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 1248
    .line 1249
    .line 1250
    move-result-object v6

    .line 1251
    :goto_4e2
    instance-of v0, v6, Lkotlin/Result$Failure;

    .line 1252
    .line 1253
    if-eqz v0, :cond_4e8

    .line 1254
    .line 1255
    const/4 v2, 0x0

    .line 1256
    goto :goto_4e9

    .line 1257
    :cond_4e8
    move-object v2, v6

    .line 1258
    :goto_4e9
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;

    .line 1259
    .line 1260
    return-object v2
.end method

.method public final post$app(Ljava/lang/String;Lorg/json/JSONObject;Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;)Lorg/json/JSONObject;
    .registers 42

    .line 1
    move-object/from16 v2, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    invoke-virtual/range {p2 .. p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const-string v0, "vivo/nv-backup"

    .line 9
    .line 10
    const-string v1, "vivo/nv-backup/presign"

    .line 11
    .line 12
    const-string v3, "challenge"

    .line 13
    .line 14
    filled-new-array {v3, v0, v1}, [Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v9

    .line 26
    if-eqz v9, :cond_1e

    .line 27
    .line 28
    const/4 v0, 0x3

    .line 29
    move v11, v0

    .line 30
    goto :goto_1f

    .line 31
    :cond_1e
    const/4 v11, 0x1

    .line 32
    :goto_1f
    new-instance v12, Lcom/xuannguyen/cmtoppo/service/NetworkRetryBudget;

    .line 33
    .line 34
    const-wide/32 v0, 0xafc8

    .line 35
    .line 36
    .line 37
    const/4 v13, 0x2

    .line 38
    invoke-direct {v12, v0, v1, v13}, Lcom/xuannguyen/cmtoppo/service/NetworkRetryBudget;-><init>(JI)V

    .line 39
    .line 40
    .line 41
    move-object/from16 v15, p2

    .line 42
    .line 43
    move-object/from16 v1, p3

    .line 44
    .line 45
    const/4 v3, 0x0

    .line 46
    const/16 v16, 0x0

    .line 47
    .line 48
    const/16 v17, 0x0

    .line 49
    .line 50
    const/16 v18, 0x0

    .line 51
    .line 52
    :goto_33
    :try_start_33
    invoke-virtual {v2, v8, v15, v1, v3}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->postOnce(Ljava/lang/String;Lorg/json/JSONObject;Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;Z)Lorg/json/JSONObject;

    .line 53
    .line 54
    .line 55
    move-result-object v0
    :try_end_37
    .catch Ljava/lang/Exception; {:try_start_33 .. :try_end_37} :catch_38

    .line 56
    return-object v0

    .line 57
    :catch_38
    move-exception v0

    .line 58
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->isHttp2FramingOrPrefaceError$app(Ljava/lang/Exception;)Z

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    if-nez v4, :cond_4b

    .line 63
    .line 64
    instance-of v5, v0, Lokhttp3/internal/http2/StreamResetException;

    .line 65
    .line 66
    if-nez v5, :cond_4b

    .line 67
    .line 68
    instance-of v5, v0, Lokhttp3/internal/http2/ConnectionShutdownException;

    .line 69
    .line 70
    if-eqz v5, :cond_48

    .line 71
    .line 72
    goto :goto_4b

    .line 73
    :cond_48
    move/from16 v27, v3

    .line 74
    .line 75
    goto :goto_4d

    .line 76
    :cond_4b
    :goto_4b
    const/16 v27, 0x1

    .line 77
    .line 78
    :goto_4d
    if-eqz v4, :cond_56

    .line 79
    .line 80
    if-nez v16, :cond_56

    .line 81
    .line 82
    add-int/lit8 v16, v16, 0x1

    .line 83
    .line 84
    move/from16 v3, v27

    .line 85
    .line 86
    goto :goto_33

    .line 87
    :cond_56
    if-eqz v9, :cond_5d

    .line 88
    .line 89
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->isTransientNetworkError(Ljava/lang/Throwable;)Z

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    goto :goto_61

    .line 94
    :cond_5d
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->isPreConnectNetworkError(Ljava/lang/Exception;)Z

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    :goto_61
    const/16 v19, 0x0

    .line 99
    .line 100
    if-eqz v3, :cond_b8

    .line 101
    .line 102
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/service/NetworkRetryBudget;->canWait()Z

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    if-eqz v3, :cond_b8

    .line 107
    .line 108
    iget-object v3, v2, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->networkWaiter:Lokhttp3/ConnectionPool;

    .line 109
    .line 110
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/service/NetworkRetryBudget;->remainingMs()J

    .line 111
    .line 112
    .line 113
    move-result-wide v4

    .line 114
    move-object v6, v0

    .line 115
    new-instance v0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$post$1;

    .line 116
    .line 117
    move-object v7, v6

    .line 118
    const/4 v6, 0x0

    .line 119
    move-object/from16 v20, v7

    .line 120
    .line 121
    const/4 v7, 0x0

    .line 122
    const/4 v1, 0x1

    .line 123
    move-object/from16 v21, v3

    .line 124
    .line 125
    const-class v3, Lcom/xuannguyen/cmtoppo/service/ServiceClient;

    .line 126
    .line 127
    move-wide/from16 v22, v4

    .line 128
    .line 129
    const-string v4, "notifyNetworkWait"

    .line 130
    .line 131
    const-string v5, "notifyNetworkWait(Z)V"

    .line 132
    .line 133
    move/from16 v28, v11

    .line 134
    .line 135
    move-object/from16 v14, v20

    .line 136
    .line 137
    move-object/from16 v13, v21

    .line 138
    .line 139
    move-wide/from16 v10, v22

    .line 140
    .line 141
    invoke-direct/range {v0 .. v7}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$post$1;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v13, v14, v10, v11, v0}, Lokhttp3/ConnectionPool;->awaitValidatedNetwork(Ljava/lang/Exception;JLkotlin/jvm/functions/Function1;)Lcom/xuannguyen/cmtoppo/service/NetworkWaitOutcome;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    if-eqz v0, :cond_b5

    .line 153
    .line 154
    const/4 v1, 0x1

    .line 155
    if-eq v0, v1, :cond_a4

    .line 156
    .line 157
    const/4 v2, 0x2

    .line 158
    if-eq v0, v2, :cond_a3

    .line 159
    .line 160
    invoke-static {}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m$1()V

    .line 161
    .line 162
    .line 163
    return-object v19

    .line 164
    :cond_a3
    throw v14

    .line 165
    :cond_a4
    const/4 v2, 0x2

    .line 166
    iget v0, v12, Lcom/xuannguyen/cmtoppo/service/NetworkRetryBudget;->waitsUsed:I

    .line 167
    .line 168
    add-int/2addr v0, v1

    .line 169
    iput v0, v12, Lcom/xuannguyen/cmtoppo/service/NetworkRetryBudget;->waitsUsed:I

    .line 170
    .line 171
    :goto_aa
    move-object/from16 v1, p3

    .line 172
    .line 173
    move v13, v2

    .line 174
    move/from16 v3, v27

    .line 175
    .line 176
    move/from16 v11, v28

    .line 177
    .line 178
    :goto_b1
    move-object/from16 v2, p0

    .line 179
    .line 180
    goto/16 :goto_33

    .line 181
    .line 182
    :cond_b5
    const/4 v1, 0x1

    .line 183
    const/4 v2, 0x2

    .line 184
    goto :goto_bd

    .line 185
    :cond_b8
    move-object v14, v0

    .line 186
    move/from16 v28, v11

    .line 187
    .line 188
    move v2, v13

    .line 189
    const/4 v1, 0x1

    .line 190
    :goto_bd
    if-nez v9, :cond_dd

    .line 191
    .line 192
    invoke-static {v14}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->isPreConnectNetworkError(Ljava/lang/Exception;)Z

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    if-eqz v0, :cond_dd

    .line 197
    .line 198
    if-nez v17, :cond_dd

    .line 199
    .line 200
    add-int/lit8 v17, v17, 0x1

    .line 201
    .line 202
    const-wide/16 v35, 0xc8

    .line 203
    .line 204
    const/16 v37, 0x8

    .line 205
    .line 206
    const/16 v29, 0x0

    .line 207
    .line 208
    const-wide/16 v30, 0x320

    .line 209
    .line 210
    const-wide/16 v32, 0x4b0

    .line 211
    .line 212
    const/16 v34, 0x0

    .line 213
    .line 214
    invoke-static/range {v29 .. v37}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->fullJitterDelayMs$default(IJJLjava/util/Random;JI)J

    .line 215
    .line 216
    .line 217
    move-result-wide v3

    .line 218
    invoke-static {v3, v4}, Ljava/lang/Thread;->sleep(J)V

    .line 219
    .line 220
    .line 221
    goto :goto_aa

    .line 222
    :cond_dd
    instance-of v0, v14, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;

    .line 223
    .line 224
    if-eqz v0, :cond_fa

    .line 225
    .line 226
    const-string v3, "SERVICE_UNAVAILABLE"

    .line 227
    .line 228
    const-string v4, "RATE_LIMITED"

    .line 229
    .line 230
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v3

    .line 234
    invoke-static {v3}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 235
    .line 236
    .line 237
    move-result-object v3

    .line 238
    move-object v4, v14

    .line 239
    check-cast v4, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;

    .line 240
    .line 241
    iget-object v4, v4, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;->code:Ljava/lang/String;

    .line 242
    .line 243
    invoke-interface {v3, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    move-result v3

    .line 247
    if-eqz v3, :cond_fa

    .line 248
    .line 249
    move v3, v1

    .line 250
    goto :goto_fb

    .line 251
    :cond_fa
    const/4 v3, 0x0

    .line 252
    :goto_fb
    add-int/lit8 v4, v18, 0x1

    .line 253
    .line 254
    move/from16 v10, v28

    .line 255
    .line 256
    if-ge v4, v10, :cond_147

    .line 257
    .line 258
    invoke-static {v14}, Lcom/xuannguyen/cmtoppo/UiTextKt;->isTransientNetworkError(Ljava/lang/Throwable;)Z

    .line 259
    .line 260
    .line 261
    move-result v5

    .line 262
    if-nez v5, :cond_109

    .line 263
    .line 264
    if-eqz v3, :cond_147

    .line 265
    .line 266
    :cond_109
    if-eqz v0, :cond_10f

    .line 267
    .line 268
    move-object v0, v14

    .line 269
    check-cast v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;

    .line 270
    .line 271
    goto :goto_111

    .line 272
    :cond_10f
    move-object/from16 v0, v19

    .line 273
    .line 274
    :goto_111
    if-eqz v0, :cond_117

    .line 275
    .line 276
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;->retryAfterMs:Ljava/lang/Long;

    .line 277
    .line 278
    move-object/from16 v19, v0

    .line 279
    .line 280
    :cond_117
    if-eqz v19, :cond_126

    .line 281
    .line 282
    invoke-virtual/range {v19 .. v19}, Ljava/lang/Long;->longValue()J

    .line 283
    .line 284
    .line 285
    move-result-wide v20

    .line 286
    const-wide/16 v22, 0x0

    .line 287
    .line 288
    const-wide/16 v24, 0x7530

    .line 289
    .line 290
    invoke-static/range {v20 .. v25}, Lkotlin/UnsignedKt;->coerceIn(JJJ)J

    .line 291
    .line 292
    .line 293
    move-result-wide v5

    .line 294
    goto :goto_134

    .line 295
    :cond_126
    const-wide/16 v24, 0x96

    .line 296
    .line 297
    const/16 v26, 0x8

    .line 298
    .line 299
    const-wide/16 v19, 0x3e8

    .line 300
    .line 301
    const-wide/16 v21, 0x2710

    .line 302
    .line 303
    const/16 v23, 0x0

    .line 304
    .line 305
    invoke-static/range {v18 .. v26}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->fullJitterDelayMs$default(IJJLjava/util/Random;JI)J

    .line 306
    .line 307
    .line 308
    move-result-wide v5

    .line 309
    :goto_134
    const-wide/16 v13, 0x0

    .line 310
    .line 311
    cmp-long v0, v5, v13

    .line 312
    .line 313
    if-lez v0, :cond_13d

    .line 314
    .line 315
    invoke-static {v5, v6}, Ljava/lang/Thread;->sleep(J)V

    .line 316
    .line 317
    .line 318
    :cond_13d
    move-object/from16 v1, p3

    .line 319
    .line 320
    move v13, v2

    .line 321
    move/from16 v18, v4

    .line 322
    .line 323
    move v11, v10

    .line 324
    move/from16 v3, v27

    .line 325
    .line 326
    goto/16 :goto_b1

    .line 327
    .line 328
    :cond_147
    throw v14
.end method

.method public final postOnce(Ljava/lang/String;Lorg/json/JSONObject;Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;Z)Lorg/json/JSONObject;
    .registers 24

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    const-string v3, "https://cmtapp.choimaytau.com"

    .line 8
    .line 9
    const-string v4, "https://"

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    invoke-static {v3, v4, v5}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    if-eqz v4, :cond_21b

    .line 17
    .line 18
    const-string v4, "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAnoEVL9TZtiYFXXMK9yBvGhe5T5xJ3C3K2/gSd6456jf3qmiTCuby1gJIyCEgdr3qqNjbMtdSoTtk1nAOTWIo6F75J3p6BYYcrwIAB7RG9Nor12Xi7T4WeZVMo0PbzBuFj/nNyR1Sd7gBAhLUGnvkVtiihdZ5Dy7KJbV6XtdYAICtxfP+jU52xQhgxTz/sy+SvSK8BVu8Wq+zPV6rd4Z5ST9omJ4OIbMz197WxnsdTCqOqDNFG7rxRB7S6tGoXB4NISbEN3wkzkcDEz6n/R05/SPbnujRjXWXYB8ePs9iOKTF4v0T7gErxrvIGr9YxsvdPxrttpIOduBtXzPpeljrTwIDAQAB"

    .line 19
    .line 20
    invoke-static {v4}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    if-nez v4, :cond_21b

    .line 25
    .line 26
    const/4 v4, 0x1

    .line 27
    new-array v7, v4, [C

    .line 28
    .line 29
    const/16 v8, 0x2f

    .line 30
    .line 31
    aput-char v8, v7, v5

    .line 32
    .line 33
    invoke-static {v3, v7}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/String;[C)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    new-instance v7, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v3, "/api/cmt/"

    .line 46
    .line 47
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v9

    .line 57
    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    sget-object v7, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 65
    .line 66
    invoke-virtual {v3, v7}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    array-length v8, v3

    .line 74
    const-string v10, "vivo/nv-backup"

    .line 75
    .line 76
    invoke-virtual {v0, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v11

    .line 80
    if-eqz v11, :cond_57

    .line 81
    .line 82
    const/16 v11, 0x1000

    .line 83
    .line 84
    if-lt v8, v11, :cond_57

    .line 85
    .line 86
    move v8, v4

    .line 87
    goto :goto_58

    .line 88
    :cond_57
    move v8, v5

    .line 89
    :goto_58
    if-eqz v8, :cond_72

    .line 90
    .line 91
    new-instance v11, Ljava/io/ByteArrayOutputStream;

    .line 92
    .line 93
    array-length v12, v3

    .line 94
    invoke-direct {v11, v12}, Ljava/io/ByteArrayOutputStream;-><init>(I)V

    .line 95
    .line 96
    .line 97
    new-instance v12, Ljava/util/zip/GZIPOutputStream;

    .line 98
    .line 99
    invoke-direct {v12, v11}, Ljava/util/zip/GZIPOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 100
    .line 101
    .line 102
    :try_start_65
    invoke-virtual {v12, v3}, Ljava/io/OutputStream;->write([B)V
    :try_end_68
    .catchall {:try_start_65 .. :try_end_68} :catchall_74

    .line 103
    .line 104
    .line 105
    invoke-interface {v12}, Ljava/io/Closeable;->close()V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v11}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    .line 114
    .line 115
    :cond_72
    move-object v12, v3

    .line 116
    goto :goto_7c

    .line 117
    :catchall_74
    move-exception v0

    .line 118
    move-object v1, v0

    .line 119
    :try_start_76
    throw v1
    :try_end_77
    .catchall {:try_start_76 .. :try_end_77} :catchall_77

    .line 120
    :catchall_77
    move-exception v0

    .line 121
    invoke-static {v12, v1}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 122
    .line 123
    .line 124
    throw v0

    .line 125
    :goto_7c
    new-instance v3, Lkotlin/collections/builders/MapBuilder;

    .line 126
    .line 127
    invoke-direct {v3}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 128
    .line 129
    .line 130
    const-string v11, "Content-Type"

    .line 131
    .line 132
    const-string v13, "application/json"

    .line 133
    .line 134
    invoke-virtual {v3, v11, v13}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    if-eqz v8, :cond_91

    .line 138
    .line 139
    const-string v8, "Content-Encoding"

    .line 140
    .line 141
    const-string v11, "gzip"

    .line 142
    .line 143
    invoke-virtual {v3, v8, v11}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    :cond_91
    const-string v8, "guest"

    .line 147
    .line 148
    invoke-virtual {v0, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v11

    .line 152
    const-string v13, "payload"

    .line 153
    .line 154
    const-string v14, "action"

    .line 155
    .line 156
    if-eqz v11, :cond_ae

    .line 157
    .line 158
    invoke-virtual {v1, v14}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v11

    .line 162
    invoke-static {v11, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v11

    .line 166
    if-eqz v11, :cond_ae

    .line 167
    .line 168
    const-string v11, "Accept-Encoding"

    .line 169
    .line 170
    const-string v15, "identity"

    .line 171
    .line 172
    invoke-virtual {v3, v11, v15}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    :cond_ae
    invoke-virtual {v0, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v8

    .line 179
    if-eqz v8, :cond_106

    .line 180
    .line 181
    invoke-virtual {v1, v14}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v8

    .line 185
    const-string v11, "usdt-create"

    .line 186
    .line 187
    invoke-static {v8, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v8

    .line 191
    if-eqz v8, :cond_106

    .line 192
    .line 193
    const-string v8, "deviceHash"

    .line 194
    .line 195
    invoke-virtual {v1, v8}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v8

    .line 199
    const-string v11, "sessionId"

    .line 200
    .line 201
    invoke-virtual {v1, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v11

    .line 205
    const-string v15, "profile"

    .line 206
    .line 207
    invoke-virtual {v1, v15}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v15

    .line 211
    const-string v4, "profileHash"

    .line 212
    .line 213
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v4

    .line 217
    const/16 v18, 0x0

    .line 218
    .line 219
    const-string v6, "usdt-create|"

    .line 220
    .line 221
    const-string v5, "|"

    .line 222
    .line 223
    invoke-static {v6, v8, v5, v11, v5}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    move-result-object v6

    .line 227
    invoke-virtual {v6, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v4

    .line 240
    invoke-virtual {v4, v7}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 241
    .line 242
    .line 243
    move-result-object v4

    .line 244
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 245
    .line 246
    .line 247
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v4

    .line 251
    const/16 v5, 0x20

    .line 252
    .line 253
    invoke-static {v5, v4}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v4

    .line 257
    const-string v5, "X-Idempotency-Key"

    .line 258
    .line 259
    invoke-virtual {v3, v5, v4}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    goto :goto_108

    .line 263
    :cond_106
    const/16 v18, 0x0

    .line 264
    .line 265
    :goto_108
    invoke-virtual {v3}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 266
    .line 267
    .line 268
    move-result-object v11

    .line 269
    const/16 v3, 0x7530

    .line 270
    .line 271
    if-eqz v2, :cond_113

    .line 272
    .line 273
    iget v4, v2, Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;->apiReadMs:I

    .line 274
    .line 275
    goto :goto_114

    .line 276
    :cond_113
    move v4, v3

    .line 277
    :goto_114
    invoke-virtual {v0, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    move-result v5

    .line 281
    if-eqz v5, :cond_121

    .line 282
    .line 283
    const v5, 0x15f90

    .line 284
    .line 285
    .line 286
    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    .line 287
    .line 288
    .line 289
    move-result v4

    .line 290
    :cond_121
    move v15, v4

    .line 291
    move-object/from16 v4, p0

    .line 292
    .line 293
    invoke-virtual {v4, v9}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->transportFor(Ljava/lang/String;)Lokhttp3/ConnectionPool;

    .line 294
    .line 295
    .line 296
    move-result-object v4

    .line 297
    new-instance v8, Lcom/xuannguyen/cmtoppo/service/HttpRequest;

    .line 298
    .line 299
    if-eqz v2, :cond_12f

    .line 300
    .line 301
    iget v2, v2, Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;->apiConnectMs:I

    .line 302
    .line 303
    goto :goto_131

    .line 304
    :cond_12f
    const/16 v2, 0x3a98

    .line 305
    .line 306
    :goto_131
    invoke-static {v3, v15}, Ljava/lang/Math;->max(II)I

    .line 307
    .line 308
    .line 309
    move-result v3

    .line 310
    if-nez p4, :cond_146

    .line 311
    .line 312
    array-length v5, v12

    .line 313
    invoke-virtual {v0, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v0

    .line 317
    if-nez v0, :cond_146

    .line 318
    .line 319
    const/high16 v0, 0x10000

    .line 320
    .line 321
    if-lt v5, v0, :cond_143

    .line 322
    .line 323
    goto :goto_146

    .line 324
    :cond_143
    const/16 v17, 0x0

    .line 325
    .line 326
    goto :goto_148

    .line 327
    :cond_146
    :goto_146
    const/16 v17, 0x1

    .line 328
    .line 329
    :goto_148
    const-string v10, "POST"

    .line 330
    .line 331
    move-object v0, v13

    .line 332
    const-string v13, "application/json"

    .line 333
    .line 334
    move-object/from16 v16, v14

    .line 335
    .line 336
    move v14, v2

    .line 337
    move-object/from16 v2, v16

    .line 338
    .line 339
    move/from16 v16, v3

    .line 340
    .line 341
    invoke-direct/range {v8 .. v17}, Lcom/xuannguyen/cmtoppo/service/HttpRequest;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[BLjava/lang/String;IIIZ)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v4, v8}, Lokhttp3/ConnectionPool;->execute(Lcom/xuannguyen/cmtoppo/service/HttpRequest;)Lcom/xuannguyen/cmtoppo/service/HttpResponse;

    .line 345
    .line 346
    .line 347
    move-result-object v3

    .line 348
    :try_start_15b
    invoke-interface {v3}, Lcom/xuannguyen/cmtoppo/service/HttpResponse;->getCode()I

    .line 349
    .line 350
    .line 351
    move-result v4

    .line 352
    invoke-interface {v3}, Lcom/xuannguyen/cmtoppo/service/HttpResponse;->isSuccessful()Z

    .line 353
    .line 354
    .line 355
    move-result v5

    .line 356
    if-nez v5, :cond_174

    .line 357
    .line 358
    const-string v6, "Retry-After"

    .line 359
    .line 360
    invoke-interface {v3, v6}, Lcom/xuannguyen/cmtoppo/service/HttpResponse;->header(Ljava/lang/String;)Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object v6

    .line 364
    invoke-static {v6}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->parseRetryAfterMs$default(Ljava/lang/String;)Ljava/lang/Long;

    .line 365
    .line 366
    .line 367
    move-result-object v6

    .line 368
    goto :goto_176

    .line 369
    :catchall_170
    move-exception v0

    .line 370
    move-object v1, v0

    .line 371
    goto/16 :goto_215

    .line 372
    .line 373
    :cond_174
    move-object/from16 v6, v18

    .line 374
    .line 375
    :goto_176
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object v1

    .line 379
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 380
    .line 381
    .line 382
    move-result v0

    .line 383
    if-eqz v0, :cond_183

    .line 384
    .line 385
    const/high16 v0, 0x1400000

    .line 386
    .line 387
    goto :goto_185

    .line 388
    :cond_183
    const/high16 v0, 0x600000

    .line 389
    .line 390
    :goto_185
    xor-int/lit8 v1, v5, 0x1

    .line 391
    .line 392
    sget-object v2, Lcom/xuannguyen/cmtoppo/service/ServiceClient$postOnce$2$bytes$1;->INSTANCE:Lcom/xuannguyen/cmtoppo/service/ServiceClient$postOnce$2$bytes$1;

    .line 393
    .line 394
    invoke-static {v3, v0, v1, v2}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->readBoundedBytes(Lcom/xuannguyen/cmtoppo/service/HttpResponse;IZLkotlin/jvm/functions/Function0;)[B

    .line 395
    .line 396
    .line 397
    move-result-object v0
    :try_end_18d
    .catchall {:try_start_15b .. :try_end_18d} :catchall_170

    .line 398
    const-string v1, "RATE_LIMITED"

    .line 399
    .line 400
    const/16 v2, 0x1ad

    .line 401
    .line 402
    const-string v8, "SERVICE_UNAVAILABLE"

    .line 403
    .line 404
    if-nez v0, :cond_1b6

    .line 405
    .line 406
    :try_start_195
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->isTransientHttpStatus$app(I)Z

    .line 407
    .line 408
    .line 409
    move-result v0

    .line 410
    if-eqz v0, :cond_1ac

    .line 411
    .line 412
    new-instance v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;

    .line 413
    .line 414
    if-ne v4, v2, :cond_1a0

    .line 415
    .line 416
    goto :goto_1a1

    .line 417
    :cond_1a0
    move-object v1, v8

    .line 418
    :goto_1a1
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 419
    .line 420
    .line 421
    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;->code:Ljava/lang/String;

    .line 422
    .line 423
    iput-object v6, v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;->retryAfterMs:Ljava/lang/Long;

    .line 424
    .line 425
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 426
    .line 427
    .line 428
    throw v0

    .line 429
    :cond_1ac
    const/4 v0, 0x0

    .line 430
    new-array v0, v0, [Ljava/lang/Object;

    .line 431
    .line 432
    const v1, 0x7f0b0178

    .line 433
    .line 434
    .line 435
    invoke-static {v1, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->failText(I[Ljava/lang/Object;)V

    .line 436
    .line 437
    .line 438
    throw v18
    :try_end_1b6
    .catchall {:try_start_195 .. :try_end_1b6} :catchall_170

    .line 439
    :cond_1b6
    :try_start_1b6
    new-instance v9, Lorg/json/JSONObject;

    .line 440
    .line 441
    new-instance v10, Ljava/lang/String;

    .line 442
    .line 443
    invoke-direct {v10, v0, v7}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 444
    .line 445
    .line 446
    invoke-direct {v9, v10}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_1c0
    .catch Lorg/json/JSONException; {:try_start_1b6 .. :try_end_1c0} :catch_1ed
    .catchall {:try_start_1b6 .. :try_end_1c0} :catchall_170

    .line 447
    .line 448
    .line 449
    if-nez v5, :cond_1e9

    .line 450
    .line 451
    :try_start_1c2
    const-string v0, "error"

    .line 452
    .line 453
    invoke-virtual {v9, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 454
    .line 455
    .line 456
    move-result-object v0

    .line 457
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 458
    .line 459
    .line 460
    move-result v5

    .line 461
    if-eqz v5, :cond_1dc

    .line 462
    .line 463
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->isTransientHttpStatus$app(I)Z

    .line 464
    .line 465
    .line 466
    move-result v0

    .line 467
    if-eqz v0, :cond_1da

    .line 468
    .line 469
    if-ne v4, v2, :cond_1d7

    .line 470
    .line 471
    goto :goto_1d8

    .line 472
    :cond_1d7
    move-object v1, v8

    .line 473
    :goto_1d8
    move-object v0, v1

    .line 474
    goto :goto_1dc

    .line 475
    :cond_1da
    const-string v0, ""

    .line 476
    .line 477
    :cond_1dc
    :goto_1dc
    new-instance v1, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;

    .line 478
    .line 479
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 480
    .line 481
    .line 482
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;->code:Ljava/lang/String;

    .line 483
    .line 484
    iput-object v6, v1, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;->retryAfterMs:Ljava/lang/Long;

    .line 485
    .line 486
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 487
    .line 488
    .line 489
    throw v1
    :try_end_1e9
    .catchall {:try_start_1c2 .. :try_end_1e9} :catchall_170

    .line 490
    :cond_1e9
    invoke-interface {v3}, Ljava/io/Closeable;->close()V

    .line 491
    .line 492
    .line 493
    return-object v9

    .line 494
    :catch_1ed
    move-exception v0

    .line 495
    :try_start_1ee
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->isTransientHttpStatus$app(I)Z

    .line 496
    .line 497
    .line 498
    move-result v7

    .line 499
    if-nez v7, :cond_204

    .line 500
    .line 501
    if-nez v5, :cond_203

    .line 502
    .line 503
    new-instance v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;

    .line 504
    .line 505
    invoke-direct {v0, v8}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 506
    .line 507
    .line 508
    iput-object v8, v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;->code:Ljava/lang/String;

    .line 509
    .line 510
    iput-object v6, v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;->retryAfterMs:Ljava/lang/Long;

    .line 511
    .line 512
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 513
    .line 514
    .line 515
    throw v0

    .line 516
    :cond_203
    throw v0

    .line 517
    :cond_204
    new-instance v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;

    .line 518
    .line 519
    if-ne v4, v2, :cond_209

    .line 520
    .line 521
    goto :goto_20a

    .line 522
    :cond_209
    move-object v1, v8

    .line 523
    :goto_20a
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 524
    .line 525
    .line 526
    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;->code:Ljava/lang/String;

    .line 527
    .line 528
    iput-object v6, v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;->retryAfterMs:Ljava/lang/Long;

    .line 529
    .line 530
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 531
    .line 532
    .line 533
    throw v0
    :try_end_215
    .catchall {:try_start_1ee .. :try_end_215} :catchall_170

    .line 534
    :goto_215
    :try_start_215
    throw v1
    :try_end_216
    .catchall {:try_start_215 .. :try_end_216} :catchall_216

    .line 535
    :catchall_216
    move-exception v0

    .line 536
    invoke-static {v3, v1}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 537
    .line 538
    .line 539
    throw v0

    .line 540
    :cond_21b
    const/16 v18, 0x0

    .line 541
    .line 542
    const v0, 0x7f0b0177

    .line 543
    .line 544
    .line 545
    const/4 v1, 0x0

    .line 546
    new-array v1, v1, [Ljava/lang/Object;

    .line 547
    .line 548
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->failText(I[Ljava/lang/Object;)V

    .line 549
    .line 550
    .line 551
    throw v18
.end method

.method public final request(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ZLcom/xuannguyen/cmtoppo/core/IShellBridge;)Lorg/json/JSONObject;
    .registers 21

    .line 1
    move-object/from16 v0, p4

    .line 2
    .line 3
    move-object/from16 v1, p5

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-virtual/range {p3 .. p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-static/range {p3 .. p3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_1b

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    goto :goto_1d

    .line 28
    :cond_1b
    move-object/from16 v2, p3

    .line 29
    .line 30
    :goto_1d
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    iget-object v5, p2, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 35
    .line 36
    new-instance v6, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v2, "|"

    .line 45
    .line 46
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v2, "|"

    .line 53
    .line 54
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v2, "|"

    .line 61
    .line 62
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    const-string v3, "orderId"

    .line 70
    .line 71
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-nez v3, :cond_60

    .line 76
    .line 77
    const-string v3, "orderId"

    .line 78
    .line 79
    const-string v5, ""

    .line 80
    .line 81
    invoke-virtual {v1, v3, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    invoke-static {v3}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    goto :goto_62

    .line 97
    :cond_60
    const-string v3, ""

    .line 98
    .line 99
    :goto_62
    invoke-static {v2, v3}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    const-string v5, "usdt-submit"

    .line 104
    .line 105
    const-string v6, "activate"

    .line 106
    .line 107
    const-string v7, "claim"

    .line 108
    .line 109
    const-string v8, "complete"

    .line 110
    .line 111
    filled-new-array {v5, v6, v7, v8}, [Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    invoke-static {v5}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    invoke-interface {v5, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    const/4 v6, 0x0

    .line 124
    if-eqz v5, :cond_9c

    .line 125
    .line 126
    iget-object v5, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->usdtCreateRecentCache:Ljava/util/concurrent/ConcurrentHashMap;

    .line 127
    .line 128
    invoke-virtual {v5}, Ljava/util/concurrent/ConcurrentHashMap;->keySet()Ljava/util/Set;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    new-instance v7, Landroidx/compose/material3/IconKt$$ExternalSyntheticLambda1;

    .line 133
    .line 134
    const/16 v8, 0xc

    .line 135
    .line 136
    invoke-direct {v7, v8}, Landroidx/compose/material3/IconKt$$ExternalSyntheticLambda1;-><init>(B)V

    .line 137
    .line 138
    .line 139
    iput-object v2, v7, Landroidx/compose/material3/IconKt$$ExternalSyntheticLambda1;->f$0:Ljava/lang/String;

    .line 140
    .line 141
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 142
    .line 143
    .line 144
    new-instance v8, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda3;

    .line 145
    .line 146
    invoke-direct {v8, v6}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda3;-><init>(B)V

    .line 147
    .line 148
    .line 149
    iput-object v7, v8, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda3;->f$0:Lkotlin/jvm/functions/Function1;

    .line 150
    .line 151
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 152
    .line 153
    .line 154
    invoke-interface {v5, v8}, Ljava/util/Collection;->removeIf(Ljava/util/function/Predicate;)Z

    .line 155
    .line 156
    .line 157
    :cond_9c
    const-string v5, "usdt-create"

    .line 158
    .line 159
    invoke-virtual {v0, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v5

    .line 163
    if-eqz v5, :cond_16b

    .line 164
    .line 165
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->usdtCreateLocks:Ljava/util/concurrent/ConcurrentHashMap;

    .line 166
    .line 167
    new-instance v5, Lcom/xuannguyen/cmtoppo/ui/KitKt$$ExternalSyntheticLambda0;

    .line 168
    .line 169
    const/4 v7, 0x7

    .line 170
    invoke-direct {v5, v7}, Lcom/xuannguyen/cmtoppo/ui/KitKt$$ExternalSyntheticLambda0;-><init>(B)V

    .line 171
    .line 172
    .line 173
    new-instance v7, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda5;

    .line 174
    .line 175
    invoke-direct {v7, v6}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda5;-><init>(B)V

    .line 176
    .line 177
    .line 178
    iput-object v5, v7, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda5;->f$0:Lkotlin/jvm/functions/Function1;

    .line 179
    .line 180
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v2, v3, v7}, Ljava/util/concurrent/ConcurrentHashMap;->computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 188
    .line 189
    .line 190
    monitor-enter v2

    .line 191
    :try_start_be
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 192
    .line 193
    .line 194
    move-result-wide v7

    .line 195
    iget-object v5, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->usdtCreateRecentCache:Ljava/util/concurrent/ConcurrentHashMap;

    .line 196
    .line 197
    invoke-virtual {v5, v3}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v5

    .line 201
    check-cast v5, Lcom/xuannguyen/cmtoppo/service/ServiceClient$CachedUsdtCreate;

    .line 202
    .line 203
    if-eqz v5, :cond_fa

    .line 204
    .line 205
    iget-wide v9, v5, Lcom/xuannguyen/cmtoppo/service/ServiceClient$CachedUsdtCreate;->createdAtMs:J

    .line 206
    .line 207
    sub-long v9, v7, v9

    .line 208
    .line 209
    const-wide/16 v11, 0x0

    .line 210
    .line 211
    cmp-long v11, v11, v9

    .line 212
    .line 213
    if-gtz v11, :cond_fa

    .line 214
    .line 215
    const-wide/32 v11, 0xea61

    .line 216
    .line 217
    .line 218
    cmp-long v9, v9, v11

    .line 219
    .line 220
    if-gez v9, :cond_fa

    .line 221
    .line 222
    iget-object v9, v5, Lcom/xuannguyen/cmtoppo/service/ServiceClient$CachedUsdtCreate;->expiresAtMs:Ljava/lang/Long;

    .line 223
    .line 224
    if-eqz v9, :cond_f1

    .line 225
    .line 226
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 227
    .line 228
    .line 229
    move-result-wide v9

    .line 230
    const-wide/16 v11, 0x3a98

    .line 231
    .line 232
    add-long/2addr v7, v11

    .line 233
    cmp-long v7, v9, v7

    .line 234
    .line 235
    if-lez v7, :cond_fa

    .line 236
    .line 237
    goto :goto_f1

    .line 238
    :catchall_ed
    move-exception v0

    .line 239
    move-object p0, v0

    .line 240
    goto/16 :goto_169

    .line 241
    .line 242
    :cond_f1
    :goto_f1
    new-instance p0, Lorg/json/JSONObject;

    .line 243
    .line 244
    iget-object p1, v5, Lcom/xuannguyen/cmtoppo/service/ServiceClient$CachedUsdtCreate;->responseJson:Ljava/lang/String;

    .line 245
    .line 246
    invoke-direct {p0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_f8
    .catchall {:try_start_be .. :try_end_f8} :catchall_ed

    .line 247
    .line 248
    .line 249
    monitor-exit v2

    .line 250
    return-object p0

    .line 251
    :cond_fa
    if-eqz v5, :cond_101

    .line 252
    .line 253
    :try_start_fc
    iget-object v7, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->usdtCreateRecentCache:Ljava/util/concurrent/ConcurrentHashMap;

    .line 254
    .line 255
    invoke-virtual {v7, v3, v5}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    :cond_101
    invoke-virtual/range {p0 .. p7}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->executeSyncedRequest(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ZLcom/xuannguyen/cmtoppo/core/IShellBridge;)Lorg/json/JSONObject;

    .line 259
    .line 260
    .line 261
    move-result-object p1

    .line 262
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 263
    .line 264
    .line 265
    move-result-wide v0

    .line 266
    const-string v4, "state"

    .line 267
    .line 268
    const-string v5, ""

    .line 269
    .line 270
    invoke-virtual {p1, v4, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v4

    .line 274
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 275
    .line 276
    .line 277
    invoke-static {v4}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 278
    .line 279
    .line 280
    move-result-object v4

    .line 281
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v4

    .line 285
    sget-object v5, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 286
    .line 287
    invoke-virtual {v4, v5}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v4

    .line 291
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 292
    .line 293
    .line 294
    invoke-static {p1}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->parseUsdtCacheExpiryMs(Lorg/json/JSONObject;)Ljava/lang/Long;

    .line 295
    .line 296
    .line 297
    move-result-object v5

    .line 298
    const-string v7, "PENDING"

    .line 299
    .line 300
    invoke-virtual {v4, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    move-result v4

    .line 304
    if-eqz v4, :cond_162

    .line 305
    .line 306
    const-string v4, "canRenew"

    .line 307
    .line 308
    invoke-virtual {p1, v4, v6}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 309
    .line 310
    .line 311
    move-result v4

    .line 312
    if-nez v4, :cond_162

    .line 313
    .line 314
    if-eqz v5, :cond_147

    .line 315
    .line 316
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 317
    .line 318
    .line 319
    move-result-wide v6

    .line 320
    const-wide/32 v8, 0xea60

    .line 321
    .line 322
    .line 323
    add-long/2addr v8, v0

    .line 324
    cmp-long v4, v6, v8

    .line 325
    .line 326
    if-lez v4, :cond_162

    .line 327
    .line 328
    :cond_147
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->usdtCreateRecentCache:Ljava/util/concurrent/ConcurrentHashMap;

    .line 329
    .line 330
    new-instance v4, Lcom/xuannguyen/cmtoppo/service/ServiceClient$CachedUsdtCreate;

    .line 331
    .line 332
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v6

    .line 336
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 337
    .line 338
    .line 339
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 340
    .line 341
    .line 342
    iput-wide v0, v4, Lcom/xuannguyen/cmtoppo/service/ServiceClient$CachedUsdtCreate;->createdAtMs:J

    .line 343
    .line 344
    iput-object v5, v4, Lcom/xuannguyen/cmtoppo/service/ServiceClient$CachedUsdtCreate;->expiresAtMs:Ljava/lang/Long;

    .line 345
    .line 346
    iput-object v6, v4, Lcom/xuannguyen/cmtoppo/service/ServiceClient$CachedUsdtCreate;->responseJson:Ljava/lang/String;

    .line 347
    .line 348
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 349
    .line 350
    .line 351
    invoke-virtual {p0, v3, v4}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    goto :goto_167

    .line 355
    :cond_162
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->usdtCreateRecentCache:Ljava/util/concurrent/ConcurrentHashMap;

    .line 356
    .line 357
    invoke-virtual {p0, v3}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_167
    .catchall {:try_start_fc .. :try_end_167} :catchall_ed

    .line 358
    .line 359
    .line 360
    :goto_167
    monitor-exit v2

    .line 361
    return-object p1

    .line 362
    :goto_169
    monitor-exit v2

    .line 363
    throw p0

    .line 364
    :cond_16b
    invoke-virtual/range {p0 .. p7}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->executeSyncedRequest(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ZLcom/xuannguyen/cmtoppo/core/IShellBridge;)Lorg/json/JSONObject;

    .line 365
    .line 366
    .line 367
    move-result-object p1

    .line 368
    const-string v1, "status"

    .line 369
    .line 370
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    move-result v0

    .line 374
    if-eqz v0, :cond_1c3

    .line 375
    .line 376
    const-string v0, "state"

    .line 377
    .line 378
    const-string v1, ""

    .line 379
    .line 380
    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v0

    .line 384
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 385
    .line 386
    .line 387
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 388
    .line 389
    .line 390
    move-result-object v0

    .line 391
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 392
    .line 393
    .line 394
    move-result-object v0

    .line 395
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 396
    .line 397
    invoke-virtual {v0, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 402
    .line 403
    .line 404
    const-string v1, "PENDING"

    .line 405
    .line 406
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 407
    .line 408
    .line 409
    move-result v0

    .line 410
    if-eqz v0, :cond_1a3

    .line 411
    .line 412
    const-string v0, "canRenew"

    .line 413
    .line 414
    invoke-virtual {p1, v0, v6}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 415
    .line 416
    .line 417
    move-result v0

    .line 418
    if-eqz v0, :cond_1c3

    .line 419
    .line 420
    :cond_1a3
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->usdtCreateRecentCache:Ljava/util/concurrent/ConcurrentHashMap;

    .line 421
    .line 422
    invoke-virtual {p0}, Ljava/util/concurrent/ConcurrentHashMap;->keySet()Ljava/util/Set;

    .line 423
    .line 424
    .line 425
    move-result-object p0

    .line 426
    new-instance v0, Landroidx/compose/material3/IconKt$$ExternalSyntheticLambda1;

    .line 427
    .line 428
    const/16 v1, 0xd

    .line 429
    .line 430
    invoke-direct {v0, v1}, Landroidx/compose/material3/IconKt$$ExternalSyntheticLambda1;-><init>(B)V

    .line 431
    .line 432
    .line 433
    iput-object v2, v0, Landroidx/compose/material3/IconKt$$ExternalSyntheticLambda1;->f$0:Ljava/lang/String;

    .line 434
    .line 435
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 436
    .line 437
    .line 438
    new-instance v1, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda3;

    .line 439
    .line 440
    const/4 v2, 0x2

    .line 441
    invoke-direct {v1, v2}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda3;-><init>(B)V

    .line 442
    .line 443
    .line 444
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda3;->f$0:Lkotlin/jvm/functions/Function1;

    .line 445
    .line 446
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 447
    .line 448
    .line 449
    invoke-interface {p0, v1}, Ljava/util/Collection;->removeIf(Ljava/util/function/Predicate;)Z

    .line 450
    .line 451
    .line 452
    :cond_1c3
    return-object p1
.end method

.method public final requestOnce(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ZLcom/xuannguyen/cmtoppo/core/IShellBridge;)Lorg/json/JSONObject;
    .registers 51

    move-object/from16 v1, p0

    move-object/from16 v8, p2

    move-object/from16 v9, p3

    move-object/from16 v3, p4

    .line 1
    const-string v11, "sign-"

    const-string v12, "ue"

    const-string v13, "orderId"

    const-string v14, "recoverySecret"

    const-string v15, "challengeId"

    const-string v2, "challenge"

    const-string v4, "ATTESTATION_FAILED "

    new-instance v5, Lorg/json/JSONObject;

    invoke-virtual/range {p5 .. p5}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v5, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 2
    const-string v6, "recovery-enroll"

    const-string v7, "recovery-restore"

    move-object/from16 v16, v11

    const-string v11, "session-create"

    filled-new-array {v6, v7, v11}, [Ljava/lang/String;

    move-result-object v0

    .line 3
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    .line 4
    invoke-interface {v0, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    const-string v10, "none"

    move-object/from16 v17, v12

    const-string v12, "kind"

    move-object/from16 v18, v13

    const/4 v13, 0x0

    if-eqz v0, :cond_6b

    .line 5
    invoke-static {v8}, Lcom/xuannguyen/cmtoppo/DeviceKt;->allowUnlockedBoot(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    move-result v0

    if-eqz v0, :cond_6b

    .line 6
    invoke-static {v13}, Lcom/xuannguyen/cmtoppo/DeviceKt;->readDeviceInfo(Landroid/content/Context;)Lcom/xuannguyen/cmtoppo/DeviceInfo;

    move-result-object v0

    .line 7
    iget-boolean v0, v0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->unlocked:Z

    if-eqz v0, :cond_6b

    .line 8
    invoke-virtual {v3, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5f

    .line 9
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {v0, v12, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object v0

    .line 10
    :cond_5f
    new-instance v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;

    .line 11
    const-string v1, "OWNER_APPROVAL_REQUIRED"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;->code:Ljava/lang/String;

    iput-object v13, v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;->retryAfterMs:Ljava/lang/Long;

    .line 12
    throw v0

    .line 13
    :cond_6b
    filled-new-array {v7, v11}, [Ljava/lang/String;

    move-result-object v0

    .line 14
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    .line 15
    invoke-interface {v0, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 p5, v13

    const-string v13, "v2_n6_plp120_"

    move-object/from16 v19, v11

    const-string v11, "Required value was null."

    move-object/from16 v20, v11

    const/4 v11, 0x0

    if-eqz v0, :cond_95

    .line 16
    iget-object v0, v8, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-virtual {v3, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v21

    if-eqz v21, :cond_9a

    .line 19
    invoke-static {v0, v13, v11}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_9a

    :cond_95
    move-object/from16 v21, v5

    move-object/from16 v22, v6

    goto :goto_b3

    :cond_9a
    if-eqz p7, :cond_af

    .line 20
    invoke-interface/range {p7 .. p7}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->hasRecoveryKey()Z

    move-result v0

    if-nez v0, :cond_95

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {v0, v12, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object v0

    :cond_af
    invoke-static/range {v20 .. v20}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    return-object p5

    .line 21
    :goto_b3
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v5

    move-object/from16 v23, v2

    .line 22
    new-instance v2, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 23
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 24
    const-string v0, "begin"

    iput-object v0, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 25
    const-string v24, ""

    move-object/from16 v26, v7

    .line 26
    :try_start_c6
    const-string v7, "challenge_start"

    move-object/from16 v11, v26

    move-object/from16 v26, v13

    move-object v13, v11

    move-object/from16 v11, v23

    move-object/from16 v23, v12

    move-object/from16 v12, v22

    move-object/from16 v22, v21

    move-object/from16 v21, v10

    move-object v10, v4

    move-object/from16 v4, p1

    invoke-static/range {v2 .. v7}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->requestOnce$trace(Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/lang/String;Ljava/io/File;JLjava/lang/String;)V

    .line 27
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v3, p5

    .line 28
    invoke-virtual {v1, v11, v0, v3}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->post$app(Ljava/lang/String;Lorg/json/JSONObject;Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;)Lorg/json/JSONObject;

    move-result-object v4

    .line 29
    const-string v7, "challenge_ready"

    move-object/from16 v3, p4

    move-object/from16 v28, v12

    move-object v12, v4

    move-object/from16 v4, p1

    invoke-static/range {v2 .. v7}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->requestOnce$trace(Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/lang/String;Ljava/io/File;JLjava/lang/String;)V
    :try_end_f4
    .catch Ljava/lang/Exception; {:try_start_c6 .. :try_end_f4} :catch_645

    if-nez p6, :cond_113

    .line 30
    :try_start_f6
    invoke-static {}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->getKeys()Ljava/security/KeyStore;

    move-result-object v0

    invoke-static/range {p1 .. p1}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->alias(Ljava/io/File;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/security/KeyStore;->containsAlias(Ljava/lang/String;)Z

    move-result v0
    :try_end_102
    .catch Ljava/lang/Exception; {:try_start_f6 .. :try_end_102} :catch_108

    if-nez v0, :cond_105

    goto :goto_113

    :cond_105
    const/16 v29, 0x0

    goto :goto_115

    :catch_108
    move-exception v0

    :goto_109
    move-object v8, v0

    move-object v7, v1

    move-object/from16 v17, v14

    move-object/from16 v12, v18

    :goto_10f
    move-object/from16 v0, v24

    goto/16 :goto_64c

    :cond_113
    :goto_113
    const/16 v29, 0x1

    :goto_115
    const/4 v3, 0x5

    .line 31
    const-string v4, "request"

    const/4 v7, 0x2

    if-eqz v29, :cond_201

    move/from16 v30, v7

    .line 32
    :try_start_11d
    const-string v7, "attestation_start"
    :try_end_11f
    .catch Ljava/lang/Exception; {:try_start_11d .. :try_end_11f} :catch_1e4

    move-object/from16 v3, p4

    move-object/from16 v31, v13

    move/from16 p6, v30

    move-object v13, v4

    move-object/from16 v4, p1

    :try_start_128
    invoke-static/range {v2 .. v7}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->requestOnce$trace(Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/lang/String;Ljava/io/File;JLjava/lang/String;)V
    :try_end_12b
    .catch Ljava/lang/Exception; {:try_start_128 .. :try_end_12b} :catch_108

    .line 33
    :try_start_12b
    invoke-virtual {v12, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {v0, v7}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1, v4, v0}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->generateKey(Ljava/io/File;[B)V
    :try_end_13e
    .catch Ljava/lang/Exception; {:try_start_12b .. :try_end_13e} :catch_140

    goto/16 :goto_1da

    :catch_140
    move-exception v0

    const/16 p5, 0x0

    .line 34
    :try_start_143
    invoke-static/range {p5 .. p5}, Lcom/xuannguyen/cmtoppo/DeviceKt;->readDeviceInfo(Landroid/content/Context;)Lcom/xuannguyen/cmtoppo/DeviceInfo;

    move-result-object v7

    .line 35
    invoke-virtual {v3, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v32

    if-eqz v32, :cond_200

    .line 36
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->read(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    move-result-object v32

    if-nez v32, :cond_200

    .line 37
    iget-boolean v7, v7, Lcom/xuannguyen/cmtoppo/DeviceInfo;->unlocked:Z

    if-eqz v7, :cond_200

    .line 38
    invoke-static {v8}, Lcom/xuannguyen/cmtoppo/DeviceKt;->allowUnlockedBoot(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    move-result v7

    if-eqz v7, :cond_200

    .line 39
    sget-object v7, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    new-instance v7, Lcom/xuannguyen/cmtoppo/ui/KitKt$$ExternalSyntheticLambda0;
    :try_end_161
    .catch Ljava/lang/Exception; {:try_start_143 .. :try_end_161} :catch_108

    move-object/from16 v32, v2

    const/4 v2, 0x3

    :try_start_164
    invoke-direct {v7, v2}, Lcom/xuannguyen/cmtoppo/ui/KitKt$$ExternalSyntheticLambda0;-><init>(B)V

    invoke-static {v0, v7}, Lkotlin/sequences/SequencesKt;->generateSequence(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;

    move-result-object v0

    const/4 v2, 0x5

    invoke-static {v0, v2}, Lkotlin/sequences/SequencesKt;->take(Lkotlin/sequences/Sequence;I)Lkotlin/sequences/Sequence;

    move-result-object v0

    const-string v2, " | "

    new-instance v7, Lcom/xuannguyen/cmtoppo/ui/KitKt$$ExternalSyntheticLambda0;
    :try_end_174
    .catch Ljava/lang/Exception; {:try_start_164 .. :try_end_174} :catch_1fe

    const/4 v3, 0x4

    :try_start_175
    invoke-direct {v7, v3}, Lcom/xuannguyen/cmtoppo/ui/KitKt$$ExternalSyntheticLambda0;-><init>(B)V

    const/16 v3, 0x1e

    invoke-static {v0, v2, v7, v3}, Lkotlin/sequences/SequencesKt;->joinToString$default(Lkotlin/sequences/Sequence;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v10, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x1

    const/4 v3, 0x0

    .line 40
    invoke-static {v4, v0, v2, v3}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->log(Ljava/io/File;Ljava/lang/String;ZLorg/json/JSONObject;)V

    .line 41
    invoke-virtual {v1, v4, v3}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->generateKey(Ljava/io/File;[B)V

    .line 42
    invoke-static {}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->getKeys()Ljava/security/KeyStore;

    move-result-object v0

    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->alias(Ljava/io/File;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v3}, Ljava/security/KeyStore;->getKey(Ljava/lang/String;[C)Ljava/security/Key;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v0, Ljava/security/PrivateKey;

    .line 43
    const-string v2, "RSA"

    const-string v3, "AndroidKeyStore"

    invoke-static {v2, v3}, Ljava/security/KeyFactory;->getInstance(Ljava/lang/String;Ljava/lang/String;)Ljava/security/KeyFactory;

    move-result-object v2

    const-class v3, Landroid/security/keystore/KeyInfo;

    invoke-virtual {v2, v0, v3}, Ljava/security/KeyFactory;->getKeySpec(Ljava/security/Key;Ljava/lang/Class;)Ljava/security/spec/KeySpec;

    move-result-object v2

    check-cast v2, Landroid/security/keystore/KeyInfo;

    .line 44
    invoke-interface {v0}, Ljava/security/Key;->getEncoded()[B

    move-result-object v0

    if-nez v0, :cond_1f2

    const/16 v27, 0x1

    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static/range {p6 .. p6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v0, v3}, [Ljava/lang/Integer;

    move-result-object v0

    .line 45
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    .line 46
    invoke-virtual {v2}, Landroid/security/keystore/KeyInfo;->getSecurityLevel()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1f2

    .line 47
    const-string v7, "owner_key_ready"
    :try_end_1d3
    .catch Ljava/lang/Exception; {:try_start_175 .. :try_end_1d3} :catch_1eb

    move-object/from16 v3, p4

    move-object/from16 v2, v32

    :try_start_1d7
    invoke-static/range {v2 .. v7}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->requestOnce$trace(Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/lang/String;Ljava/io/File;JLjava/lang/String;)V
    :try_end_1da
    .catch Ljava/lang/Exception; {:try_start_1d7 .. :try_end_1da} :catch_108

    .line 48
    :goto_1da
    :try_start_1da
    const-string v7, "attestation_ready"
    :try_end_1dc
    .catch Ljava/lang/Exception; {:try_start_1da .. :try_end_1dc} :catch_1e4

    move-object/from16 v4, p1

    move-object/from16 v3, p4

    :try_start_1e0
    invoke-static/range {v2 .. v7}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->requestOnce$trace(Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/lang/String;Ljava/io/File;JLjava/lang/String;)V

    goto :goto_20a

    :catch_1e4
    move-exception v0

    move-object/from16 v4, p1

    move-object/from16 v3, p4

    goto/16 :goto_109

    :catch_1eb
    move-exception v0

    move-object/from16 v3, p4

    :goto_1ee
    move-object/from16 v2, v32

    goto/16 :goto_109

    :cond_1f2
    move-object/from16 v3, p4

    move-object/from16 v2, v32

    .line 49
    const-string v0, "Session key must remain in secure hardware"

    new-instance v7, Ljava/lang/IllegalStateException;

    invoke-direct {v7, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v7

    :catch_1fe
    move-exception v0

    goto :goto_1ee

    .line 50
    :cond_200
    throw v0
    :try_end_201
    .catch Ljava/lang/Exception; {:try_start_1e0 .. :try_end_201} :catch_108

    :cond_201
    move-object/from16 v3, p4

    move/from16 p6, v7

    move-object/from16 v31, v13

    move-object v13, v4

    move-object/from16 v4, p1

    .line 51
    :goto_20a
    :try_start_20a
    new-instance v0, Ljava/io/File;

    const-string v7, "recovery.secret"

    invoke-direct {v0, v4, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 52
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v7
    :try_end_215
    .catch Ljava/lang/Exception; {:try_start_20a .. :try_end_215} :catch_645

    if-nez v7, :cond_269

    :try_start_217
    const-string v32, "create"

    const-string v33, "activate"

    const-string v34, "request"

    const-string v35, "usdt-create"

    const-string v36, "usdt-submit"

    const-string v37, "recovery-restore"

    const-string v38, "session-create"

    filled-new-array/range {v32 .. v38}, [Ljava/lang/String;

    move-result-object v7

    .line 53
    invoke-static {v7}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v7

    .line 54
    invoke-interface {v7, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_269

    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->read(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    move-result-object v7

    if-nez v7, :cond_269

    sget-object v7, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    const/16 v7, 0x18

    new-array v7, v7, [B

    new-instance v10, Ljava/security/SecureRandom;

    invoke-direct {v10}, Ljava/security/SecureRandom;-><init>()V

    invoke-virtual {v10, v7}, Ljava/security/SecureRandom;->nextBytes([B)V

    new-instance v10, Lcom/xuannguyen/cmtoppo/ui/KitKt$$ExternalSyntheticLambda0;
    :try_end_249
    .catch Ljava/lang/Exception; {:try_start_217 .. :try_end_249} :catch_264

    move-object/from16 v32, v2

    const/4 v2, 0x5

    :try_start_24c
    invoke-direct {v10, v2}, Lcom/xuannguyen/cmtoppo/ui/KitKt$$ExternalSyntheticLambda0;-><init>(B)V

    invoke-static {v7, v10}, Lkotlin/collections/ArraysKt;->joinToString$default([BLkotlin/jvm/functions/Function1;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;Ljava/lang/String;)V
    :try_end_256
    .catch Ljava/lang/Exception; {:try_start_24c .. :try_end_256} :catch_257

    goto :goto_26b

    :catch_257
    move-exception v0

    :goto_258
    move-object v8, v0

    move-object v7, v1

    move-object/from16 v17, v14

    move-object/from16 v12, v18

    :goto_25e
    move-object/from16 v0, v24

    move-object/from16 v2, v32

    goto/16 :goto_64c

    :catch_264
    move-exception v0

    move-object/from16 v32, v2

    goto/16 :goto_109

    :cond_269
    move-object/from16 v32, v2

    .line 55
    :goto_26b
    :try_start_26b
    new-instance v10, Lorg/json/JSONObject;

    invoke-virtual/range {v22 .. v22}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v10, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 56
    const-string v2, "complete"

    .line 57
    invoke-virtual {v3, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2
    :try_end_27a
    .catch Ljava/lang/Exception; {:try_start_26b .. :try_end_27a} :catch_63e

    .line 58
    const-string v7, "sessionHash"

    if-eqz v2, :cond_2b1

    :try_start_27e
    invoke-virtual {v8}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getInstallCommittedCompletion()Z

    move-result v2

    if-eqz v2, :cond_2b1

    .line 59
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->receipt(Ljava/io/File;)Lorg/json/JSONObject;

    move-result-object v2
    :try_end_288
    .catch Ljava/lang/Exception; {:try_start_27e .. :try_end_288} :catch_2ad

    move-wide/from16 v33, v5

    .line 60
    :try_start_28a
    const-string v5, "planSha256"

    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v10, v7, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v5

    const-string v6, "installCommit"

    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v5, v6, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_29d
    .catch Ljava/lang/Exception; {:try_start_28a .. :try_end_29d} :catch_29e

    goto :goto_2b3

    :catch_29e
    move-exception v0

    move-object v8, v0

    move-object v7, v1

    move-object/from16 v17, v14

    move-object/from16 v12, v18

    :goto_2a5
    move-object/from16 v0, v24

    move-object/from16 v2, v32

    move-wide/from16 v5, v33

    goto/16 :goto_64c

    :catch_2ad
    move-exception v0

    move-wide/from16 v33, v5

    goto :goto_258

    :cond_2b1
    move-wide/from16 v33, v5

    .line 61
    :goto_2b3
    :try_start_2b3
    const-string v2, "action"

    invoke-virtual {v10, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v2

    invoke-virtual {v12, v15}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v15, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v2

    invoke-virtual {v12, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v11, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v2

    .line 62
    const-string v5, "profile"

    .line 63
    iget-object v6, v8, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 64
    invoke-virtual {v2, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v2

    const-string v5, "profileHash"

    .line 65
    iget-object v6, v8, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 66
    invoke-virtual {v2, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v2

    const-string v5, "deviceHash"

    invoke-virtual {v2, v5, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v2

    const-string v5, "sessionId"

    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 67
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v2
    :try_end_2ec
    .catch Ljava/lang/Exception; {:try_start_2b3 .. :try_end_2ec} :catch_637

    if-eqz v2, :cond_319

    :try_start_2ee
    invoke-virtual {v10, v14}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_319

    const-string v35, "create"

    const-string v36, "activate"

    const-string v37, "request"

    const-string v38, "usdt-create"

    const-string v39, "usdt-submit"

    const-string v40, "recovery-restore"

    const-string v41, "session-create"

    filled-new-array/range {v35 .. v41}, [Ljava/lang/String;

    move-result-object v2

    .line 68
    invoke-static {v2}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v2

    .line 69
    invoke-interface {v2, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_319

    .line 70
    sget-object v2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-static {v0, v2}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object v0

    .line 71
    invoke-virtual {v10, v14, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_319
    .catch Ljava/lang/Exception; {:try_start_2ee .. :try_end_319} :catch_29e

    .line 72
    :cond_319
    :try_start_319
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->read(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    move-result-object v0
    :try_end_31d
    .catch Ljava/lang/Exception; {:try_start_319 .. :try_end_31d} :catch_637

    if-eqz v0, :cond_334

    move-object/from16 v12, v18

    :try_start_321
    invoke-virtual {v10, v12}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_336

    .line 73
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->orderId:Ljava/lang/String;

    .line 74
    invoke-virtual {v10, v12, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_32c
    .catch Ljava/lang/Exception; {:try_start_321 .. :try_end_32c} :catch_32d

    goto :goto_336

    :catch_32d
    move-exception v0

    move-object v8, v0

    move-object v7, v1

    move-object/from16 v17, v14

    goto/16 :goto_2a5

    :cond_334
    move-object/from16 v12, v18

    .line 75
    :cond_336
    :goto_336
    :try_start_336
    const-string v0, "accessProtocol"

    move/from16 v2, p6

    invoke-virtual {v10, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 76
    const-string v0, "channel"

    move-object/from16 v2, v17

    invoke-virtual {v10, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object/from16 v6, v19

    move-object/from16 v2, v28

    move-object/from16 v5, v31

    .line 77
    filled-new-array {v2, v5, v6}, [Ljava/lang/String;

    move-result-object v0

    .line 78
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    .line 79
    invoke-interface {v0, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0
    :try_end_356
    .catch Ljava/lang/Exception; {:try_start_336 .. :try_end_356} :catch_632

    if-eqz v0, :cond_423

    .line 80
    :try_start_358
    invoke-static {}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->getKeys()Ljava/security/KeyStore;

    move-result-object v0

    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->alias(Ljava/io/File;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v6}, Ljava/security/KeyStore;->getCertificate(Ljava/lang/String;)Ljava/security/cert/Certificate;

    move-result-object v0

    invoke-virtual {v0}, Ljava/security/cert/Certificate;->getPublicKey()Ljava/security/PublicKey;

    move-result-object v0

    invoke-interface {v0}, Ljava/security/Key;->getEncoded()[B

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    move-result-object v0

    .line 81
    new-instance v6, Lorg/json/JSONArray;

    invoke-direct {v6}, Lorg/json/JSONArray;-><init>()V
    :try_end_378
    .catch Ljava/lang/Exception; {:try_start_358 .. :try_end_378} :catch_41f

    move-object/from16 v17, v14

    :try_start_37a
    const-string v14, "CMT_RECOVERY_1"

    invoke-virtual {v6, v14}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    move-result-object v6

    invoke-virtual {v6, v3}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    move-result-object v6

    invoke-virtual {v10, v15}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v6, v14}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    move-result-object v6

    .line 82
    invoke-virtual {v10, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v6, v14}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    move-result-object v6

    invoke-virtual {v6, v9}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    move-result-object v6

    .line 83
    iget-object v14, v8, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 84
    invoke-virtual {v6, v14}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    move-result-object v6

    .line 85
    iget-object v14, v8, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 86
    invoke-virtual {v6, v14}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    move-result-object v6

    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v6, v14}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    move-result-object v6

    invoke-virtual {v6, v0}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    move-result-object v0

    invoke-virtual {v0}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    new-instance v6, Lorg/json/JSONObject;

    if-eqz p7, :cond_417

    invoke-virtual {v10, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    .line 88
    invoke-virtual {v3, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3e9

    .line 89
    iget-object v2, v8, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 90
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    invoke-virtual {v3, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3db

    move-object/from16 v5, v26

    const/4 v15, 0x0

    .line 92
    invoke-static {v2, v5, v15}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_3db

    const/4 v2, 0x1

    goto :goto_3dc

    :cond_3db
    const/4 v2, 0x0

    :goto_3dc
    if-eqz v2, :cond_3df

    goto :goto_3e9

    :cond_3df
    const/4 v2, 0x0

    :goto_3e0
    move-object/from16 v15, p7

    goto :goto_3eb

    :goto_3e3
    move-object v8, v0

    move-object v7, v1

    goto/16 :goto_2a5

    :catch_3e7
    move-exception v0

    goto :goto_3e3

    :cond_3e9
    :goto_3e9
    const/4 v2, 0x1

    goto :goto_3e0

    .line 93
    :goto_3eb
    invoke-interface {v15, v14, v0, v2}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->recoveryProof(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v6, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 94
    const-string v0, "available"

    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_40b

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v2, v21

    move-object/from16 v5, v23

    invoke-virtual {v0, v5, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object v0

    .line 95
    :cond_40b
    const-string v0, "recovery"

    invoke-virtual {v6}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v10, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :goto_414
    move-object/from16 v14, v20

    goto :goto_428

    .line 96
    :cond_417
    new-instance v0, Ljava/lang/IllegalStateException;

    move-object/from16 v14, v20

    invoke-direct {v0, v14}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_41f
    .catch Ljava/lang/Exception; {:try_start_37a .. :try_end_41f} :catch_3e7

    :catch_41f
    move-exception v0

    move-object/from16 v17, v14

    goto :goto_3e3

    :cond_423
    move-object/from16 v15, p7

    move-object/from16 v17, v14

    goto :goto_414

    .line 97
    :goto_428
    :try_start_428
    const-string v0, "keep-identity"

    .line 98
    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0
    :try_end_42e
    .catch Ljava/lang/Exception; {:try_start_428 .. :try_end_42e} :catch_61f

    .line 99
    const-string v2, "contractHash"

    if-eqz v0, :cond_48e

    .line 100
    :try_start_432
    invoke-virtual {v8}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getKeepLab()Z

    move-result v0

    if-eqz v0, :cond_482

    invoke-virtual {v10, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v5, Lcom/xuannguyen/cmtoppo/core/JobStore;

    invoke-virtual {v4}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct {v5, v8, v6}, Lcom/xuannguyen/cmtoppo/core/JobStore;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)V

    invoke-virtual {v5, v4}, Lcom/xuannguyen/cmtoppo/core/JobStore;->sessionHash(Ljava/io/File;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v0, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_482

    .line 101
    iget-object v0, v8, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContractHash:Ljava/lang/String;

    .line 102
    invoke-virtual {v10, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 103
    const-string v7, "factory_identity"
    :try_end_459
    .catch Ljava/lang/Exception; {:try_start_432 .. :try_end_459} :catch_47c

    move-object v0, v2

    move-object/from16 v2, v32

    move-wide/from16 v5, v33

    :try_start_45e
    invoke-static/range {v2 .. v7}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->requestOnce$trace(Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/lang/String;Ljava/io/File;JLjava/lang/String;)V

    .line 104
    const-string v3, "identityEvidence"

    if-eqz v15, :cond_476

    invoke-virtual {v10, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-interface {v15, v4}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->factoryIdentityEvidence(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v10, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_493

    :catch_471
    move-exception v0

    :goto_472
    move-object v8, v0

    move-object v7, v1

    goto/16 :goto_10f

    :cond_476
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v14}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :catch_47c
    move-exception v0

    move-object/from16 v2, v32

    move-wide/from16 v5, v33

    goto :goto_472

    :cond_482
    move-object/from16 v2, v32

    move-wide/from16 v5, v33

    .line 105
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v3, "Check failed."

    invoke-direct {v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_48e
    .catch Ljava/lang/Exception; {:try_start_45e .. :try_end_48e} :catch_471

    :cond_48e
    move-object v0, v2

    move-object/from16 v2, v32

    move-wide/from16 v5, v33

    .line 106
    :goto_493
    :try_start_493
    invoke-virtual {v8}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getKeepLab()Z

    move-result v3
    :try_end_497
    .catch Ljava/lang/Exception; {:try_start_493 .. :try_end_497} :catch_62a

    if-nez v3, :cond_4a3

    :try_start_499
    invoke-virtual {v8}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getN6Lab()Z

    move-result v3
    :try_end_49d
    .catch Ljava/lang/Exception; {:try_start_499 .. :try_end_49d} :catch_471

    if-eqz v3, :cond_4a0

    goto :goto_4a3

    :cond_4a0
    move-object/from16 v32, v2

    goto :goto_4e8

    :cond_4a3
    :goto_4a3
    :try_start_4a3
    const-string v3, "labAdmission"

    new-instance v4, Lorg/json/JSONObject;

    invoke-direct {v4}, Lorg/json/JSONObject;-><init>()V

    const-string v7, "installationHash"

    sget-object v11, Lcom/xuannguyen/cmtoppo/core/RuntimeStore;->installationLock:Ljava/lang/Object;

    new-instance v11, Ljava/io/File;

    iget-object v14, v1, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->app:Landroid/app/Application;

    invoke-virtual {v14}, Landroid/content/Context;->getNoBackupFilesDir()Ljava/io/File;

    move-result-object v14
    :try_end_4b6
    .catch Ljava/lang/Exception; {:try_start_4a3 .. :try_end_4b6} :catch_62a

    move-object/from16 v32, v2

    :try_start_4b8
    const-string v2, "runtime"

    invoke-direct {v11, v14, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-static {v11}, Landroidx/core/os/BundleKt;->installation(Ljava/io/File;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v4, v7, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v2

    .line 107
    const-string v4, "clientVersion"

    const/16 v7, 0x2c5

    invoke-virtual {v2, v4, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-result-object v2

    invoke-virtual {v8}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getKeepLab()Z

    move-result v4
    :try_end_4d1
    .catch Ljava/lang/Exception; {:try_start_4b8 .. :try_end_4d1} :catch_62d

    if-eqz v4, :cond_4db

    .line 108
    :try_start_4d3
    iget-object v4, v8, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContractHash:Ljava/lang/String;
    :try_end_4d5
    .catch Ljava/lang/Exception; {:try_start_4d3 .. :try_end_4d5} :catch_4d6

    goto :goto_4dd

    :catch_4d6
    move-exception v0

    move-object v8, v0

    move-object v7, v1

    goto/16 :goto_25e

    .line 109
    :cond_4db
    :try_start_4db
    iget-object v4, v8, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 110
    :goto_4dd
    invoke-virtual {v2, v0, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    .line 111
    invoke-virtual {v10, v3, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 112
    :goto_4e8
    invoke-static {v10}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->proofData(Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v0

    .line 113
    const-string v2, "proofData"

    invoke-virtual {v10, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 114
    const-string v7, "proof_start"
    :try_end_4f3
    .catch Ljava/lang/Exception; {:try_start_4db .. :try_end_4f3} :catch_62d

    move-object/from16 v4, p1

    move-object/from16 v3, p4

    move-object/from16 v2, v32

    :try_start_4f9
    invoke-static/range {v2 .. v7}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->requestOnce$trace(Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/lang/String;Ljava/io/File;JLjava/lang/String;)V

    move-object/from16 v7, v16

    .line 115
    invoke-virtual {v7, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    new-instance v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda9;

    const/4 v14, 0x1

    invoke-direct {v11, v14}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda9;-><init>(B)V

    iput-object v4, v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda9;->f$1:Ljava/io/File;

    iput-object v0, v11, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda9;->f$2:Ljava/lang/String;

    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    invoke-virtual {v1, v4, v7, v11}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->keyOperation(Ljava/io/File;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    .line 116
    const-string v7, "proof"

    invoke-static {}, Ljava/util/Base64;->getEncoder()Ljava/util/Base64$Encoder;

    move-result-object v11

    invoke-virtual {v11, v0}, Ljava/util/Base64$Encoder;->encodeToString([B)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v10, v7, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 117
    invoke-static {}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->getKeys()Ljava/security/KeyStore;

    move-result-object v0

    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->alias(Ljava/io/File;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v0, v7}, Ljava/security/KeyStore;->getCertificateChain(Ljava/lang/String;)[Ljava/security/cert/Certificate;

    move-result-object v0

    const/16 v25, 0x0

    .line 118
    aget-object v7, v0, v25

    invoke-virtual {v7}, Ljava/security/cert/Certificate;->getPublicKey()Ljava/security/PublicKey;

    move-result-object v7

    invoke-interface {v7}, Ljava/security/Key;->getEncoded()[B

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    move-result-object v24

    .line 119
    invoke-virtual {v3, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v7
    :try_end_545
    .catch Ljava/lang/Exception; {:try_start_4f9 .. :try_end_545} :catch_62a

    if-eqz v7, :cond_56d

    .line 120
    :try_start_547
    array-length v7, v0

    const/4 v14, 0x1

    if-ne v7, v14, :cond_56d

    invoke-static {v8}, Lcom/xuannguyen/cmtoppo/DeviceKt;->allowUnlockedBoot(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    move-result v7

    if-eqz v7, :cond_56d

    .line 121
    const-string v7, "ownerKey"

    invoke-static {}, Ljava/util/Base64;->getEncoder()Ljava/util/Base64$Encoder;

    move-result-object v11

    const/16 v25, 0x0

    aget-object v0, v0, v25

    invoke-virtual {v0}, Ljava/security/cert/Certificate;->getPublicKey()Ljava/security/PublicKey;

    move-result-object v0

    invoke-interface {v0}, Ljava/security/Key;->getEncoded()[B

    move-result-object v0

    invoke-virtual {v11, v0}, Ljava/util/Base64$Encoder;->encodeToString([B)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v10, v7, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_56a
    .catch Ljava/lang/Exception; {:try_start_547 .. :try_end_56a} :catch_471

    :cond_56a
    move-object/from16 v32, v2

    goto :goto_5a9

    :cond_56d
    const/16 v25, 0x0

    if-eqz v29, :cond_56a

    .line 122
    :try_start_571
    const-string v7, "certificates"

    .line 123
    new-instance v11, Ljava/util/ArrayList;

    array-length v13, v0

    invoke-direct {v11, v13}, Ljava/util/ArrayList;-><init>(I)V

    .line 124
    array-length v13, v0

    move/from16 v14, v25

    :goto_57c
    if-ge v14, v13, :cond_59f

    aget-object v16, v0, v14

    move-object/from16 p6, v0

    .line 125
    invoke-static {}, Ljava/util/Base64;->getEncoder()Ljava/util/Base64$Encoder;

    move-result-object v0
    :try_end_586
    .catch Ljava/lang/Exception; {:try_start_571 .. :try_end_586} :catch_59a

    move-object/from16 v32, v2

    :try_start_588
    invoke-virtual/range {v16 .. v16}, Ljava/security/cert/Certificate;->getEncoded()[B

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/Base64$Encoder;->encodeToString([B)Ljava/lang/String;

    move-result-object v0

    .line 126
    invoke-virtual {v11, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v14, v14, 0x1

    move-object/from16 v0, p6

    move-object/from16 v2, v32

    goto :goto_57c

    :catch_59a
    move-exception v0

    move-object/from16 v32, v2

    goto/16 :goto_472

    :cond_59f
    move-object/from16 v32, v2

    .line 127
    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0, v11}, Lorg/json/JSONArray;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v10, v7, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_5a9
    .catch Ljava/lang/Exception; {:try_start_588 .. :try_end_5a9} :catch_4d6

    .line 128
    :goto_5a9
    :try_start_5a9
    const-string v7, "server_wait"
    :try_end_5ab
    .catch Ljava/lang/Exception; {:try_start_5a9 .. :try_end_5ab} :catch_62d

    move-object/from16 v2, v32

    :try_start_5ad
    invoke-static/range {v2 .. v7}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->requestOnce$trace(Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/lang/String;Ljava/io/File;JLjava/lang/String;)V
    :try_end_5b0
    .catch Ljava/lang/Exception; {:try_start_5ad .. :try_end_5b0} :catch_62a

    move-object/from16 v32, v2

    move-wide/from16 v33, v5

    .line 129
    :try_start_5b4
    const-string v0, "guest"

    .line 130
    iget-object v2, v8, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    if-eqz v2, :cond_5bf

    .line 131
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->policy:Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;

    goto :goto_5c0

    :catch_5bd
    move-exception v0

    goto :goto_5c6

    :cond_5bf
    const/4 v2, 0x0

    .line 132
    :goto_5c0
    invoke-virtual {v1, v0, v10, v2}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->post$app(Ljava/lang/String;Lorg/json/JSONObject;Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;)Lorg/json/JSONObject;

    move-result-object v0
    :try_end_5c4
    .catch Lcom/xuannguyen/cmtoppo/service/ServiceFailure; {:try_start_5b4 .. :try_end_5c4} :catch_5bd
    .catch Ljava/lang/Exception; {:try_start_5b4 .. :try_end_5c4} :catch_3e7

    move-object v7, v1

    goto :goto_605

    .line 133
    :goto_5c6
    :try_start_5c6
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;->code:Ljava/lang/String;

    .line 134
    const-string v4, "ATTESTATION_REQUIRED"

    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_622

    if-nez v29, :cond_622

    const-string v35, "create"

    const-string v36, "activate"

    const-string v37, "request"

    const-string v38, "usdt-create"

    const-string v39, "usdt-submit"

    const-string v40, "recovery-enroll"

    const-string v41, "recovery-restore"

    const-string v42, "session-create"

    filled-new-array/range {v35 .. v42}, [Ljava/lang/String;

    move-result-object v2

    .line 135
    invoke-static {v2}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v2

    .line 136
    invoke-interface {v2, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_622

    new-instance v6, Lorg/json/JSONObject;

    invoke-virtual/range {v22 .. v22}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v6, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const/4 v7, 0x1

    move-object/from16 v2, p1

    move-object v5, v3

    move-object v3, v8

    move-object v4, v9

    move-object v8, v15

    invoke-virtual/range {v1 .. v8}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->requestOnce(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ZLcom/xuannguyen/cmtoppo/core/IShellBridge;)Lorg/json/JSONObject;

    move-result-object v0
    :try_end_604
    .catch Ljava/lang/Exception; {:try_start_5c6 .. :try_end_604} :catch_61f

    move-object v7, v1

    .line 137
    :goto_605
    :try_start_605
    const-string v6, "server_ready"
    :try_end_607
    .catch Ljava/lang/Exception; {:try_start_605 .. :try_end_607} :catch_619

    move-object/from16 v3, p1

    move-object/from16 v2, p4

    move-object/from16 v1, v32

    move-wide/from16 v4, v33

    :try_start_60f
    invoke-static/range {v1 .. v6}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->requestOnce$trace(Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/lang/String;Ljava/io/File;JLjava/lang/String;)V
    :try_end_612
    .catch Ljava/lang/Exception; {:try_start_60f .. :try_end_612} :catch_613

    return-object v0

    :catch_613
    move-exception v0

    move-object v2, v1

    move-wide v5, v4

    :goto_616
    move-object v8, v0

    goto/16 :goto_10f

    :catch_619
    move-exception v0

    :goto_61a
    move-object/from16 v2, v32

    move-wide/from16 v5, v33

    goto :goto_616

    :catch_61f
    move-exception v0

    move-object v7, v1

    goto :goto_61a

    :cond_622
    move-object v7, v1

    move-object/from16 v2, v32

    move-wide/from16 v5, v33

    .line 138
    :try_start_627
    throw v0
    :try_end_628
    .catch Ljava/lang/Exception; {:try_start_627 .. :try_end_628} :catch_628

    :catch_628
    move-exception v0

    goto :goto_616

    :catch_62a
    move-exception v0

    move-object v7, v1

    goto :goto_616

    :catch_62d
    move-exception v0

    move-object v7, v1

    :goto_62f
    move-object/from16 v2, v32

    goto :goto_616

    :catch_632
    move-exception v0

    move-object v7, v1

    move-object/from16 v17, v14

    goto :goto_61a

    :catch_637
    move-exception v0

    move-object v7, v1

    move-object/from16 v17, v14

    move-object/from16 v12, v18

    goto :goto_61a

    :catch_63e
    move-exception v0

    move-object v7, v1

    move-object/from16 v17, v14

    move-object/from16 v12, v18

    goto :goto_62f

    :catch_645
    move-exception v0

    move-object v7, v1

    move-object/from16 v17, v14

    move-object/from16 v12, v18

    goto :goto_616

    .line 139
    :goto_64c
    iget-object v1, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "failed_"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    move-object/from16 v3, p1

    move-wide v4, v5

    move-object v6, v1

    move-object v1, v2

    move-object/from16 v2, p4

    invoke-static/range {v1 .. v6}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->requestOnce$trace(Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/lang/String;Ljava/io/File;JLjava/lang/String;)V

    move-object v4, v3

    move-object v3, v2

    move-object v2, v1

    .line 140
    instance-of v1, v8, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;

    const-string v5, "PROOF_INVALID"

    if-eqz v1, :cond_69d

    move-object v6, v8

    check-cast v6, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;

    .line 141
    iget-object v6, v6, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;->code:Ljava/lang/String;

    .line 142
    invoke-static {v6, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_69d

    .line 143
    :try_start_67a
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "PROOF_REJECTED action="

    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, " publicKeySha256="

    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v4, v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->log$default(Ljava/io/File;Ljava/lang/String;)V
    :try_end_698
    .catchall {:try_start_67a .. :try_end_698} :catchall_699

    goto :goto_69d

    :catchall_699
    move-exception v0

    .line 144
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 145
    :cond_69d
    :goto_69d
    :try_start_69d
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    iget-object v0, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    sget-object v2, Lcom/xuannguyen/cmtoppo/core/ErrorReport;->files:Ljava/util/List;

    invoke-static {v8}, Lkotlin/TuplesKt;->stackTraceToString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/ErrorReport;->redact$app(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/16 v6, 0x1f40

    invoke-static {v6, v2}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v2

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "SERVICE_REQUEST_FAILED action="

    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, " stage="

    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " "

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v4, v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->log$default(Ljava/io/File;Ljava/lang/String;)V
    :try_end_6d5
    .catchall {:try_start_69d .. :try_end_6d5} :catchall_6d6

    goto :goto_6da

    :catchall_6d6
    move-exception v0

    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 146
    :goto_6da
    const-string v0, "status"

    .line 147
    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_74d

    if-eqz v1, :cond_74d

    .line 148
    move-object v0, v8

    check-cast v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;

    .line 149
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;->code:Ljava/lang/String;

    .line 150
    invoke-static {v0, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_74d

    .line 151
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 152
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->read(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    move-result-object v0

    if-nez v0, :cond_6f9

    goto :goto_74a

    .line 153
    :cond_6f9
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->activationPending:Z

    if-eqz v1, :cond_74a

    .line 154
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->ownerApprovalOnly:Z

    if-nez v1, :cond_74a

    .line 155
    sget-object v1, Lcom/xuannguyen/cmtoppo/service/Access;->Pending:Lcom/xuannguyen/cmtoppo/service/Access;

    sget-object v2, Lcom/xuannguyen/cmtoppo/service/Access;->Expired:Lcom/xuannguyen/cmtoppo/service/Access;

    filled-new-array {v1, v2}, [Lcom/xuannguyen/cmtoppo/service/Access;

    move-result-object v1

    .line 156
    invoke-static {v1}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    .line 157
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->state:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 158
    invoke-interface {v1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_74a

    .line 159
    const-string v1, "write.started"

    const-string v2, "done"

    const-string v3, "run.admission.requested"

    const-string v5, "worker.requested"

    filled-new-array {v3, v5, v1, v2}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 160
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_72c

    goto :goto_743

    .line 161
    :cond_72c
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_730
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_743

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 162
    invoke-static {v4, v2}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_730

    goto :goto_74a

    .line 163
    :cond_743
    :goto_743
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->orderId:Ljava/lang/String;

    .line 164
    invoke-static {v4, v0}, Landroidx/core/os/BundleKt;->read(Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_74b

    :cond_74a
    :goto_74a
    const/4 v0, 0x0

    :goto_74b
    move-object v3, v0

    goto :goto_74e

    :cond_74d
    const/4 v3, 0x0

    :goto_74e
    if-eqz v3, :cond_7a0

    .line 165
    iget-object v0, v7, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->pendingKeyRecoveries:Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

    invoke-virtual {v4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap$KeySetView;->add(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7a0

    .line 166
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    const-string v0, "PENDING_KEY_RECOVERY_STARTED"

    const/4 v1, 0x0

    const/4 v14, 0x1

    .line 167
    invoke-static {v4, v0, v14, v1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->log(Ljava/io/File;Ljava/lang/String;ZLorg/json/JSONObject;)V

    .line 168
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->read(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 169
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->orderId:Ljava/lang/String;

    .line 170
    invoke-virtual {v0, v12, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    move-object/from16 v1, v17

    .line 171
    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "phase"

    const-string v2, "pending-key"

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 172
    const-string v5, "claim"

    const/4 v7, 0x1

    const/4 v8, 0x0

    move-object/from16 v1, p0

    move-object/from16 v3, p2

    move-object v2, v4

    move-object/from16 v4, p3

    .line 173
    invoke-virtual/range {v1 .. v8}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->requestOnce(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ZLcom/xuannguyen/cmtoppo/core/IShellBridge;)Lorg/json/JSONObject;

    move-result-object v0

    move-object v4, v2

    .line 174
    const-string v1, "PENDING_KEY_RECOVERY_CONFIRMED"

    const/4 v3, 0x0

    const/4 v14, 0x1

    .line 175
    invoke-static {v4, v1, v14, v3}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->log(Ljava/io/File;Ljava/lang/String;ZLorg/json/JSONObject;)V

    return-object v0

    .line 176
    :cond_7a0
    throw v8
.end method

.method public final ticketStatus(Lcom/xuannguyen/cmtoppo/service/SupportTicket;)Lcom/xuannguyen/cmtoppo/service/TicketStatus;
    .registers 16

    .line 1
    const-string v0, "Ticket status HTTP "

    .line 2
    .line 3
    const-string v1, "https://cmtapp.choimaytau.com"

    .line 4
    .line 5
    const-string v2, "https://"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-static {v1, v2, v3}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/4 v4, 0x0

    .line 13
    if-eqz v2, :cond_b8

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    new-array v2, v2, [C

    .line 17
    .line 18
    const/16 v5, 0x2f

    .line 19
    .line 20
    aput-char v5, v2, v3

    .line 21
    .line 22
    invoke-static {v1, v2}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/String;[C)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iget-object v2, p1, Lcom/xuannguyen/cmtoppo/service/SupportTicket;->id:Ljava/lang/String;

    .line 27
    .line 28
    new-instance v5, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, "/api/cmt/reports/"

    .line 37
    .line 38
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v1, "/status"

    .line 45
    .line 46
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    invoke-virtual {p0, v7}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->transportFor(Ljava/lang/String;)Lokhttp3/ConnectionPool;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    new-instance v6, Lcom/xuannguyen/cmtoppo/service/HttpRequest;

    .line 58
    .line 59
    const-string v1, "X-CMT-Ticket"

    .line 60
    .line 61
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/service/SupportTicket;->token:Ljava/lang/String;

    .line 62
    .line 63
    invoke-static {v1, p1}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    .line 64
    .line 65
    .line 66
    move-result-object v9

    .line 67
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    const/16 v12, 0x3a98

    .line 71
    .line 72
    const/16 v13, 0x498

    .line 73
    .line 74
    const-string v8, "GET"

    .line 75
    .line 76
    const/4 v10, 0x0

    .line 77
    const/16 v11, 0x3a98

    .line 78
    .line 79
    invoke-direct/range {v6 .. v13}, Lcom/xuannguyen/cmtoppo/service/HttpRequest;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[BIII)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0, v6}, Lokhttp3/ConnectionPool;->execute(Lcom/xuannguyen/cmtoppo/service/HttpRequest;)Lcom/xuannguyen/cmtoppo/service/HttpResponse;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    :try_start_55
    invoke-interface {p0}, Lcom/xuannguyen/cmtoppo/service/HttpResponse;->getCode()I

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    const/16 v1, 0x194

    .line 91
    .line 92
    if-ne p1, v1, :cond_67

    .line 93
    .line 94
    invoke-interface {p0}, Lcom/xuannguyen/cmtoppo/service/HttpResponse;->drainAndClose()V
    :try_end_60
    .catchall {:try_start_55 .. :try_end_60} :catchall_64

    .line 95
    .line 96
    .line 97
    invoke-interface {p0}, Ljava/io/Closeable;->close()V

    .line 98
    .line 99
    .line 100
    return-object v4

    .line 101
    :catchall_64
    move-exception v0

    .line 102
    move-object p1, v0

    .line 103
    goto :goto_b2

    .line 104
    :cond_67
    const/16 v1, 0xc8

    .line 105
    .line 106
    if-gt v1, p1, :cond_99

    .line 107
    .line 108
    const/16 v1, 0x12c

    .line 109
    .line 110
    if-ge p1, v1, :cond_99

    .line 111
    .line 112
    :try_start_6f
    sget-object p1, Lcom/xuannguyen/cmtoppo/service/ServiceClient$postOnce$2$bytes$1;->INSTANCE$7:Lcom/xuannguyen/cmtoppo/service/ServiceClient$postOnce$2$bytes$1;

    .line 113
    .line 114
    const/4 v0, 0x2

    .line 115
    const/high16 v1, 0x20000

    .line 116
    .line 117
    invoke-static {p0, v1, p1, v0}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->readBoundedBytes$default(Lcom/xuannguyen/cmtoppo/service/HttpResponse;ILkotlin/jvm/functions/Function0;I)[B

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    if-eqz p1, :cond_90

    .line 122
    .line 123
    sget-object v0, Lcom/xuannguyen/cmtoppo/service/TicketStatus;->STATES:Ljava/util/List;

    .line 124
    .line 125
    new-instance v0, Lorg/json/JSONObject;

    .line 126
    .line 127
    new-instance v1, Ljava/lang/String;

    .line 128
    .line 129
    sget-object v2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 130
    .line 131
    invoke-direct {v1, p1, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 132
    .line 133
    .line 134
    invoke-direct {v0, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->parse(Lorg/json/JSONObject;)Lcom/xuannguyen/cmtoppo/service/TicketStatus;

    .line 138
    .line 139
    .line 140
    move-result-object p1
    :try_end_8c
    .catchall {:try_start_6f .. :try_end_8c} :catchall_64

    .line 141
    invoke-interface {p0}, Ljava/io/Closeable;->close()V

    .line 142
    .line 143
    .line 144
    return-object p1

    .line 145
    :cond_90
    :try_start_90
    new-array p1, v3, [Ljava/lang/Object;

    .line 146
    .line 147
    const v0, 0x7f0b0178

    .line 148
    .line 149
    .line 150
    invoke-static {v0, p1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->failText(I[Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    throw v4

    .line 154
    :cond_99
    invoke-interface {p0}, Lcom/xuannguyen/cmtoppo/service/HttpResponse;->drainAndClose()V

    .line 155
    .line 156
    .line 157
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 158
    .line 159
    new-instance v2, Ljava/lang/StringBuilder;

    .line 160
    .line 161
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    invoke-direct {v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    throw v1
    :try_end_b2
    .catchall {:try_start_90 .. :try_end_b2} :catchall_64

    .line 179
    :goto_b2
    :try_start_b2
    throw p1
    :try_end_b3
    .catchall {:try_start_b2 .. :try_end_b3} :catchall_b3

    .line 180
    :catchall_b3
    move-exception v0

    .line 181
    invoke-static {p0, p1}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 182
    .line 183
    .line 184
    throw v0

    .line 185
    :cond_b8
    const p0, 0x7f0b0177

    .line 186
    .line 187
    .line 188
    new-array p1, v3, [Ljava/lang/Object;

    .line 189
    .line 190
    invoke-static {p0, p1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->failText(I[Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    throw v4
.end method

.method public final transportFor(Ljava/lang/String;)Lokhttp3/ConnectionPool;
    .registers 2

    .line 1
    sget-object p0, Lcom/xuannguyen/cmtoppo/service/CmtHttpTransport;->sharedOkHttp:Lcom/xuannguyen/cmtoppo/service/OkHttpTransportAdapter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/xuannguyen/cmtoppo/service/CmtHttpTransport;->resolveForUrl$app(Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/service/HttpTransport;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    new-instance p1, Lokhttp3/ConnectionPool;

    .line 8
    .line 9
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object p0, p1, Lokhttp3/ConnectionPool;->delegate:Ljava/lang/Object;

    .line 13
    .line 14
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 15
    .line 16
    .line 17
    return-object p1
.end method

.method public final tryOffloadBlobsToR2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoNvBackupDump;Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;)Ljava/util/LinkedHashMap;
    .registers 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p7

    .line 4
    .line 5
    :try_start_4
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;

    .line 6
    .line 7
    move-object/from16 v3, p5

    .line 8
    .line 9
    invoke-virtual {v0, v3}, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->buildR2BlobsToOffload(Lcom/xuannguyen/cmtoppo/core/VivoNvBackupDump;)Ljava/util/ArrayList;

    .line 10
    .line 11
    .line 12
    move-result-object v0
    :try_end_c
    .catchall {:try_start_4 .. :try_end_c} :catchall_d

    .line 13
    goto :goto_12

    .line 14
    :catchall_d
    move-exception v0

    .line 15
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :goto_12
    instance-of v3, v0, Lkotlin/Result$Failure;

    .line 20
    .line 21
    if-eqz v3, :cond_17

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    :cond_17
    check-cast v0, Ljava/util/List;

    .line 25
    .line 26
    if-nez v0, :cond_1d

    .line 27
    .line 28
    sget-object v0, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 29
    .line 30
    :cond_1d
    move-object v9, v0

    .line 31
    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_28

    .line 36
    .line 37
    :cond_24
    :goto_24
    const/16 p5, 0x0

    .line 38
    .line 39
    goto/16 :goto_1e0

    .line 40
    .line 41
    :cond_28
    :try_start_28
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;

    .line 42
    .line 43
    move-object/from16 v5, p1

    .line 44
    .line 45
    move-object/from16 v6, p2

    .line 46
    .line 47
    move-object/from16 v7, p3

    .line 48
    .line 49
    move-object/from16 v8, p4

    .line 50
    .line 51
    move-object/from16 v10, p6

    .line 52
    .line 53
    invoke-static/range {v5 .. v10}, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->buildPresignRequestBody(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;)Lorg/json/JSONObject;

    .line 54
    .line 55
    .line 56
    move-result-object v0
    :try_end_38
    .catchall {:try_start_28 .. :try_end_38} :catchall_39

    .line 57
    goto :goto_3e

    .line 58
    :catchall_39
    move-exception v0

    .line 59
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    :goto_3e
    instance-of v3, v0, Lkotlin/Result$Failure;

    .line 64
    .line 65
    if-eqz v3, :cond_43

    .line 66
    .line 67
    const/4 v0, 0x0

    .line 68
    :cond_43
    check-cast v0, Lorg/json/JSONObject;

    .line 69
    .line 70
    if-nez v0, :cond_48

    .line 71
    .line 72
    goto :goto_24

    .line 73
    :cond_48
    :try_start_48
    const-string v3, "vivo/nv-backup/presign"

    .line 74
    .line 75
    invoke-virtual {v1, v3, v0, v2}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->post$app(Ljava/lang/String;Lorg/json/JSONObject;Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;)Lorg/json/JSONObject;

    .line 76
    .line 77
    .line 78
    move-result-object v0
    :try_end_4e
    .catchall {:try_start_48 .. :try_end_4e} :catchall_4f

    .line 79
    goto :goto_54

    .line 80
    :catchall_4f
    move-exception v0

    .line 81
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    :goto_54
    instance-of v3, v0, Lkotlin/Result$Failure;

    .line 86
    .line 87
    if-eqz v3, :cond_59

    .line 88
    .line 89
    const/4 v0, 0x0

    .line 90
    :cond_59
    check-cast v0, Lorg/json/JSONObject;

    .line 91
    .line 92
    if-nez v0, :cond_5e

    .line 93
    .line 94
    goto :goto_24

    .line 95
    :cond_5e
    const-string v3, "ok"

    .line 96
    .line 97
    const/4 v5, 0x0

    .line 98
    invoke-virtual {v0, v3, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 99
    .line 100
    .line 101
    move-result v3

    .line 102
    if-eqz v3, :cond_24

    .line 103
    .line 104
    const-string v3, "presignEnabled"

    .line 105
    .line 106
    invoke-virtual {v0, v3, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    if-nez v3, :cond_70

    .line 111
    .line 112
    goto :goto_24

    .line 113
    :cond_70
    const-string v3, "uploads"

    .line 114
    .line 115
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    if-nez v3, :cond_79

    .line 120
    .line 121
    goto :goto_24

    .line 122
    :cond_79
    new-instance v6, Ljava/util/LinkedHashMap;

    .line 123
    .line 124
    invoke-direct {v6}, Ljava/util/LinkedHashMap;-><init>()V

    .line 125
    .line 126
    .line 127
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 128
    .line 129
    .line 130
    move-result-object v7

    .line 131
    :goto_82
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-eqz v0, :cond_1d3

    .line 136
    .line 137
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    move-object v8, v0

    .line 142
    check-cast v8, Lcom/xuannguyen/cmtoppo/core/EncryptedR2Blob;

    .line 143
    .line 144
    iget-object v0, v8, Lcom/xuannguyen/cmtoppo/core/EncryptedR2Blob;->kind:Ljava/lang/String;

    .line 145
    .line 146
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    if-nez v0, :cond_98

    .line 151
    .line 152
    goto :goto_24

    .line 153
    :cond_98
    const-string v9, "key"

    .line 154
    .line 155
    invoke-static {v9, v0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v10

    .line 159
    const-string v11, "putUrl"

    .line 160
    .line 161
    invoke-static {v11, v0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v11

    .line 165
    const-string v12, "grantToken"

    .line 166
    .line 167
    invoke-static {v12, v0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v13

    .line 171
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 172
    .line 173
    .line 174
    move-result v14

    .line 175
    if-nez v14, :cond_b2

    .line 176
    .line 177
    goto/16 :goto_24

    .line 178
    .line 179
    :cond_b2
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 180
    .line 181
    .line 182
    move-result v14

    .line 183
    if-nez v14, :cond_ba

    .line 184
    .line 185
    goto/16 :goto_24

    .line 186
    .line 187
    :cond_ba
    const-string v14, "https://"

    .line 188
    .line 189
    invoke-static {v11, v14, v5}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 190
    .line 191
    .line 192
    move-result v14

    .line 193
    if-nez v14, :cond_d4

    .line 194
    .line 195
    const-string v14, "http://127.0.0.1"

    .line 196
    .line 197
    invoke-static {v11, v14, v5}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 198
    .line 199
    .line 200
    move-result v14

    .line 201
    if-nez v14, :cond_d4

    .line 202
    .line 203
    const-string v14, "http://localhost"

    .line 204
    .line 205
    invoke-static {v11, v14, v5}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 206
    .line 207
    .line 208
    move-result v14

    .line 209
    if-nez v14, :cond_d4

    .line 210
    .line 211
    goto/16 :goto_24

    .line 212
    .line 213
    :cond_d4
    const-string v14, "headers"

    .line 214
    .line 215
    invoke-virtual {v0, v14}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    new-instance v14, Lkotlin/collections/builders/MapBuilder;

    .line 220
    .line 221
    invoke-direct {v14}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 222
    .line 223
    .line 224
    if-eqz v0, :cond_10a

    .line 225
    .line 226
    invoke-virtual {v0}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    .line 227
    .line 228
    .line 229
    move-result-object v15

    .line 230
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 231
    .line 232
    .line 233
    :goto_e8
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    .line 234
    .line 235
    .line 236
    move-result v16

    .line 237
    if-eqz v16, :cond_10a

    .line 238
    .line 239
    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v16

    .line 243
    const/16 p5, 0x0

    .line 244
    .line 245
    move-object/from16 v4, v16

    .line 246
    .line 247
    check-cast v4, Ljava/lang/String;

    .line 248
    .line 249
    invoke-virtual {v0, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v5

    .line 253
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 254
    .line 255
    .line 256
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 257
    .line 258
    .line 259
    move-result v16

    .line 260
    if-lez v16, :cond_108

    .line 261
    .line 262
    invoke-virtual {v14, v4, v5}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    :cond_108
    const/4 v5, 0x0

    .line 266
    goto :goto_e8

    .line 267
    :cond_10a
    const/16 p5, 0x0

    .line 268
    .line 269
    invoke-virtual {v14}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    invoke-virtual {v0}, Lkotlin/collections/builders/MapBuilder;->entrySet()Ljava/util/Set;

    .line 274
    .line 275
    .line 276
    move-result-object v4

    .line 277
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 278
    .line 279
    .line 280
    move-result-object v4

    .line 281
    :cond_118
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 282
    .line 283
    .line 284
    move-result v5

    .line 285
    if-eqz v5, :cond_134

    .line 286
    .line 287
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v5

    .line 291
    move-object v14, v5

    .line 292
    check-cast v14, Ljava/util/Map$Entry;

    .line 293
    .line 294
    invoke-interface {v14}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v14

    .line 298
    check-cast v14, Ljava/lang/String;

    .line 299
    .line 300
    const-string v15, "Content-Type"

    .line 301
    .line 302
    invoke-static {v14, v15}, Lkotlin/text/StringsKt__StringsJVMKt;->equals(Ljava/lang/String;Ljava/lang/String;)Z

    .line 303
    .line 304
    .line 305
    move-result v14

    .line 306
    if-eqz v14, :cond_118

    .line 307
    .line 308
    goto :goto_136

    .line 309
    :cond_134
    move-object/from16 v5, p5

    .line 310
    .line 311
    :goto_136
    check-cast v5, Ljava/util/Map$Entry;

    .line 312
    .line 313
    if-eqz v5, :cond_142

    .line 314
    .line 315
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v4

    .line 319
    check-cast v4, Ljava/lang/String;

    .line 320
    .line 321
    if-nez v4, :cond_144

    .line 322
    .line 323
    :cond_142
    const-string v4, "application/octet-stream"

    .line 324
    .line 325
    :cond_144
    :try_start_144
    sget-object v5, Lcom/xuannguyen/cmtoppo/service/CmtHttpTransport;->sharedOkHttp:Lcom/xuannguyen/cmtoppo/service/OkHttpTransportAdapter;

    .line 326
    .line 327
    new-instance v5, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$$ExternalSyntheticLambda16;

    .line 328
    .line 329
    const/4 v14, 0x3

    .line 330
    invoke-direct {v5, v14}, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$$ExternalSyntheticLambda16;-><init>(B)V

    .line 331
    .line 332
    .line 333
    iput-object v11, v5, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$$ExternalSyntheticLambda16;->f$1:Ljava/lang/Object;

    .line 334
    .line 335
    iput-object v0, v5, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$$ExternalSyntheticLambda16;->f$2:Ljava/lang/Object;

    .line 336
    .line 337
    iput-object v8, v5, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$$ExternalSyntheticLambda16;->f$3:Ljava/lang/Object;

    .line 338
    .line 339
    iput-object v4, v5, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$$ExternalSyntheticLambda16;->f$4:Ljava/lang/Object;

    .line 340
    .line 341
    iput-object v2, v5, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$$ExternalSyntheticLambda16;->f$5:Ljava/lang/Object;

    .line 342
    .line 343
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v1, v11}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->transportFor(Ljava/lang/String;)Lokhttp3/ConnectionPool;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    new-instance v4, Lcom/xuannguyen/cmtoppo/ui/KitKt$$ExternalSyntheticLambda0;

    .line 351
    .line 352
    const/4 v11, 0x6

    .line 353
    invoke-direct {v4, v11}, Lcom/xuannguyen/cmtoppo/ui/KitKt$$ExternalSyntheticLambda0;-><init>(B)V

    .line 354
    .line 355
    .line 356
    invoke-static {v5, v0, v4}, Lcom/xuannguyen/cmtoppo/service/CmtHttpTransport;->executeWithRetry$app$default(Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$$ExternalSyntheticLambda16;Lokhttp3/ConnectionPool;Lcom/xuannguyen/cmtoppo/ui/KitKt$$ExternalSyntheticLambda0;)Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    check-cast v0, Ljava/lang/Boolean;
    :try_end_169
    .catchall {:try_start_144 .. :try_end_169} :catchall_16a

    .line 361
    .line 362
    goto :goto_16f

    .line 363
    :catchall_16a
    move-exception v0

    .line 364
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 365
    .line 366
    .line 367
    move-result-object v0

    .line 368
    :goto_16f
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 369
    .line 370
    instance-of v5, v0, Lkotlin/Result$Failure;

    .line 371
    .line 372
    if-eqz v5, :cond_176

    .line 373
    .line 374
    move-object v0, v4

    .line 375
    :cond_176
    check-cast v0, Ljava/lang/Boolean;

    .line 376
    .line 377
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 378
    .line 379
    .line 380
    move-result v0

    .line 381
    if-nez v0, :cond_17f

    .line 382
    .line 383
    goto :goto_1e0

    .line 384
    :cond_17f
    iget-object v0, v8, Lcom/xuannguyen/cmtoppo/core/EncryptedR2Blob;->kind:Ljava/lang/String;

    .line 385
    .line 386
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;

    .line 387
    .line 388
    invoke-static {v9, v10}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;

    .line 389
    .line 390
    .line 391
    move-result-object v4

    .line 392
    iget-object v5, v8, Lcom/xuannguyen/cmtoppo/core/EncryptedR2Blob;->cipherBytes:[B

    .line 393
    .line 394
    array-length v5, v5

    .line 395
    const-string v9, "cipherBytes"

    .line 396
    .line 397
    invoke-virtual {v4, v9, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 398
    .line 399
    .line 400
    move-result-object v4

    .line 401
    const-string v5, "cipherSha256"

    .line 402
    .line 403
    iget-object v9, v8, Lcom/xuannguyen/cmtoppo/core/EncryptedR2Blob;->cipherSha256:Ljava/lang/String;

    .line 404
    .line 405
    invoke-virtual {v4, v5, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 406
    .line 407
    .line 408
    move-result-object v4

    .line 409
    const-string v5, "plainBytes"

    .line 410
    .line 411
    iget v9, v8, Lcom/xuannguyen/cmtoppo/core/EncryptedR2Blob;->plainBytes:I

    .line 412
    .line 413
    invoke-virtual {v4, v5, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 414
    .line 415
    .line 416
    move-result-object v4

    .line 417
    const-string v5, "plainSha256"

    .line 418
    .line 419
    iget-object v9, v8, Lcom/xuannguyen/cmtoppo/core/EncryptedR2Blob;->plainSha256:Ljava/lang/String;

    .line 420
    .line 421
    invoke-virtual {v4, v5, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 422
    .line 423
    .line 424
    move-result-object v4

    .line 425
    const-string v5, "aesKeyHex"

    .line 426
    .line 427
    iget-object v9, v8, Lcom/xuannguyen/cmtoppo/core/EncryptedR2Blob;->aesKeyHex:Ljava/lang/String;

    .line 428
    .line 429
    invoke-virtual {v4, v5, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 430
    .line 431
    .line 432
    move-result-object v4

    .line 433
    invoke-virtual {v4, v12, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 434
    .line 435
    .line 436
    move-result-object v4

    .line 437
    iget-object v5, v8, Lcom/xuannguyen/cmtoppo/core/EncryptedR2Blob;->rawBytes:Ljava/lang/Long;

    .line 438
    .line 439
    if-eqz v5, :cond_1c1

    .line 440
    .line 441
    invoke-virtual {v5}, Ljava/lang/Number;->longValue()J

    .line 442
    .line 443
    .line 444
    move-result-wide v9

    .line 445
    const-string v5, "rawBytes"

    .line 446
    .line 447
    invoke-virtual {v4, v5, v9, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 448
    .line 449
    .line 450
    :cond_1c1
    iget-object v5, v8, Lcom/xuannguyen/cmtoppo/core/EncryptedR2Blob;->rawSha256:Ljava/lang/String;

    .line 451
    .line 452
    if-eqz v5, :cond_1ca

    .line 453
    .line 454
    const-string v8, "rawSha256"

    .line 455
    .line 456
    invoke-virtual {v4, v8, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 457
    .line 458
    .line 459
    :cond_1ca
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 460
    .line 461
    .line 462
    invoke-interface {v6, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 463
    .line 464
    .line 465
    const/4 v5, 0x0

    .line 466
    goto/16 :goto_82

    .line 467
    .line 468
    :cond_1d3
    const/16 p5, 0x0

    .line 469
    .line 470
    invoke-interface {v6}, Ljava/util/Map;->isEmpty()Z

    .line 471
    .line 472
    .line 473
    move-result v0

    .line 474
    if-nez v0, :cond_1dd

    .line 475
    .line 476
    move-object v4, v6

    .line 477
    goto :goto_1df

    .line 478
    :cond_1dd
    move-object/from16 v4, p5

    .line 479
    .line 480
    :goto_1df
    return-object v4

    .line 481
    :goto_1e0
    return-object p5
.end method

.method public final uploadVivoV3Backup(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoNvBackupDump;Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/VivoNvBackupReceipt;
    .registers 45

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    invoke-static/range {p1 .. p1}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->read(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v13, 0x0

    .line 8
    if-eqz v1, :cond_13

    .line 9
    .line 10
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->orderId:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-nez v2, :cond_13

    .line 17
    .line 18
    move-object v15, v1

    .line 19
    goto :goto_14

    .line 20
    :cond_13
    move-object v15, v13

    .line 21
    :goto_14
    if-eqz v15, :cond_c9

    .line 22
    .line 23
    invoke-virtual/range {p1 .. p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v14, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 33
    .line 34
    if-eqz v14, :cond_30

    .line 35
    .line 36
    iget-object v1, v14, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->policy:Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;

    .line 37
    .line 38
    move-object v8, v1

    .line 39
    move-object/from16 v4, p3

    .line 40
    .line 41
    move-object/from16 v6, p5

    .line 42
    .line 43
    move-object/from16 v7, p6

    .line 44
    .line 45
    move-object v2, v15

    .line 46
    move-object/from16 v1, p0

    .line 47
    .line 48
    goto :goto_3a

    .line 49
    :cond_30
    move-object v8, v13

    .line 50
    move-object/from16 v1, p0

    .line 51
    .line 52
    move-object/from16 v4, p3

    .line 53
    .line 54
    move-object/from16 v6, p5

    .line 55
    .line 56
    move-object/from16 v7, p6

    .line 57
    .line 58
    move-object v2, v15

    .line 59
    :goto_3a
    invoke-virtual/range {v1 .. v8}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->tryOffloadBlobsToR2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoNvBackupDump;Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;)Ljava/util/LinkedHashMap;

    .line 60
    .line 61
    .line 62
    move-result-object v10

    .line 63
    move-object v15, v2

    .line 64
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;

    .line 65
    .line 66
    invoke-virtual/range {p1 .. p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 74
    .line 75
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 76
    .line 77
    const/4 v11, 0x0

    .line 78
    const/16 v12, 0x800

    .line 79
    .line 80
    move-object/from16 v3, p3

    .line 81
    .line 82
    move-object/from16 v5, p4

    .line 83
    .line 84
    move-object/from16 v6, p5

    .line 85
    .line 86
    move-object/from16 v7, p6

    .line 87
    .line 88
    move-object/from16 v8, p7

    .line 89
    .line 90
    move-object v1, v15

    .line 91
    invoke-static/range {v1 .. v12}, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->buildRequestBody$default(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoNvBackupDump;Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;ZI)Lorg/json/JSONObject;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    if-eqz v14, :cond_62

    .line 96
    .line 97
    iget-object v13, v14, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->policy:Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;

    .line 98
    .line 99
    :cond_62
    const-string v1, "vivo/nv-backup"

    .line 100
    .line 101
    move-object/from16 v3, p0

    .line 102
    .line 103
    invoke-virtual {v3, v1, v2, v13}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->post$app(Ljava/lang/String;Lorg/json/JSONObject;Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;)Lorg/json/JSONObject;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-static {}, Ljava/util/Base64;->getDecoder()Ljava/util/Base64$Decoder;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    const-string v3, "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAnoEVL9TZtiYFXXMK9yBvGhe5T5xJ3C3K2/gSd6456jf3qmiTCuby1gJIyCEgdr3qqNjbMtdSoTtk1nAOTWIo6F75J3p6BYYcrwIAB7RG9Nor12Xi7T4WeZVMo0PbzBuFj/nNyR1Sd7gBAhLUGnvkVtiihdZ5Dy7KJbV6XtdYAICtxfP+jU52xQhgxTz/sy+SvSK8BVu8Wq+zPV6rd4Z5ST9omJ4OIbMz197WxnsdTCqOqDNFG7rxRB7S6tGoXB4NISbEN3wkzkcDEz6n/R05/SPbnujRjXWXYB8ePs9iOKTF4v0T7gErxrvIGr9YxsvdPxrttpIOduBtXzPpeljrTwIDAQAB"

    .line 112
    .line 113
    invoke-virtual {v2, v3}, Ljava/util/Base64$Decoder;->decode(Ljava/lang/String;)[B

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    .line 119
    .line 120
    invoke-virtual/range {p1 .. p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v16

    .line 124
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 125
    .line 126
    .line 127
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 128
    .line 129
    iget-object v3, v6, Lcom/xuannguyen/cmtoppo/core/VivoNvBackupDump;->reservedSha256:Ljava/lang/String;

    .line 130
    .line 131
    iget-wide v4, v6, Lcom/xuannguyen/cmtoppo/core/VivoNvBackupDump;->reservedBytes:J

    .line 132
    .line 133
    iget-object v7, v6, Lcom/xuannguyen/cmtoppo/core/VivoNvBackupDump;->localPropSha256:Ljava/lang/String;

    .line 134
    .line 135
    iget-wide v8, v6, Lcom/xuannguyen/cmtoppo/core/VivoNvBackupDump;->localPropBytes:J

    .line 136
    .line 137
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 138
    .line 139
    .line 140
    move-result-wide v10

    .line 141
    const-wide/16 v12, 0x3e8

    .line 142
    .line 143
    div-long v26, v10, v12

    .line 144
    .line 145
    iget-boolean v10, v6, Lcom/xuannguyen/cmtoppo/core/VivoNvBackupDump;->origPreloadAbsent:Z

    .line 146
    .line 147
    iget-object v11, v6, Lcom/xuannguyen/cmtoppo/core/VivoNvBackupDump;->protectFMdSha256:Ljava/lang/String;

    .line 148
    .line 149
    iget-object v12, v6, Lcom/xuannguyen/cmtoppo/core/VivoNvBackupDump;->protectSMdSha256:Ljava/lang/String;

    .line 150
    .line 151
    iget-object v6, v6, Lcom/xuannguyen/cmtoppo/core/VivoNvBackupDump;->nvdataMdSha256:Ljava/lang/String;

    .line 152
    .line 153
    new-instance v14, Lcom/xuannguyen/cmtoppo/core/VivoNvBackupExpectation;

    .line 154
    .line 155
    const/16 v32, 0x1

    .line 156
    .line 157
    const v36, 0x43800

    .line 158
    .line 159
    .line 160
    const/16 v29, 0x0

    .line 161
    .line 162
    const/16 v30, 0x0

    .line 163
    .line 164
    const/16 v31, 0x0

    .line 165
    .line 166
    move-object/from16 v17, p3

    .line 167
    .line 168
    move-object/from16 v19, p4

    .line 169
    .line 170
    move-object/from16 v18, v0

    .line 171
    .line 172
    move-object/from16 v20, v3

    .line 173
    .line 174
    move-wide/from16 v21, v4

    .line 175
    .line 176
    move-object/from16 v35, v6

    .line 177
    .line 178
    move-object/from16 v23, v7

    .line 179
    .line 180
    move-wide/from16 v24, v8

    .line 181
    .line 182
    move/from16 v28, v10

    .line 183
    .line 184
    move-object/from16 v33, v11

    .line 185
    .line 186
    move-object/from16 v34, v12

    .line 187
    .line 188
    invoke-direct/range {v14 .. v36}, Lcom/xuannguyen/cmtoppo/core/VivoNvBackupExpectation;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;JJZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 189
    .line 190
    .line 191
    invoke-static {v1, v2, v14}, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->verifyAndParseReceipt(Lorg/json/JSONObject;[BLcom/xuannguyen/cmtoppo/core/VivoNvBackupExpectation;)Lcom/xuannguyen/cmtoppo/core/VivoNvBackupReceipt;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    const/4 v1, 0x1

    .line 196
    move-object/from16 v2, p1

    .line 197
    .line 198
    invoke-static {v2, v0, v1}, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->stageReceiptAndPurgeRawDumps(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/VivoNvBackupReceipt;Z)V

    .line 199
    .line 200
    .line 201
    return-object v0

    .line 202
    :cond_c9
    const-string v0, "VIVO_NV_BACKUP_REQUIRED: missing active order"

    .line 203
    .line 204
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    return-object v13
.end method

###### Class com.xuannguyen.cmtoppo.service.ServiceClient.CachedUsdtCreate (com.xuannguyen.cmtoppo.service.ServiceClient$CachedUsdtCreate)
.class public final Lcom/xuannguyen/cmtoppo/service/ServiceClient$CachedUsdtCreate;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public createdAtMs:J

.field public expiresAtMs:Ljava/lang/Long;

.field public responseJson:Ljava/lang/String;


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .registers 9

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_4

    .line 3
    .line 4
    return v0

    .line 5
    :cond_4
    instance-of v1, p1, Lcom/xuannguyen/cmtoppo/service/ServiceClient$CachedUsdtCreate;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_a

    .line 9
    .line 10
    return v2

    .line 11
    :cond_a
    check-cast p1, Lcom/xuannguyen/cmtoppo/service/ServiceClient$CachedUsdtCreate;

    .line 12
    .line 13
    iget-wide v3, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$CachedUsdtCreate;->createdAtMs:J

    .line 14
    .line 15
    iget-wide v5, p1, Lcom/xuannguyen/cmtoppo/service/ServiceClient$CachedUsdtCreate;->createdAtMs:J

    .line 16
    .line 17
    cmp-long v1, v3, v5

    .line 18
    .line 19
    if-eqz v1, :cond_15

    .line 20
    .line 21
    return v2

    .line 22
    :cond_15
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$CachedUsdtCreate;->expiresAtMs:Ljava/lang/Long;

    .line 23
    .line 24
    iget-object v3, p1, Lcom/xuannguyen/cmtoppo/service/ServiceClient$CachedUsdtCreate;->expiresAtMs:Ljava/lang/Long;

    .line 25
    .line 26
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_20

    .line 31
    .line 32
    return v2

    .line 33
    :cond_20
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$CachedUsdtCreate;->responseJson:Ljava/lang/String;

    .line 34
    .line 35
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/service/ServiceClient$CachedUsdtCreate;->responseJson:Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-nez p0, :cond_2b

    .line 42
    .line 43
    return v2

    .line 44
    :cond_2b
    return v0
.end method

.method public final hashCode()I
    .registers 3

    .line 1
    iget-wide v0, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$CachedUsdtCreate;->createdAtMs:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$CachedUsdtCreate;->expiresAtMs:Ljava/lang/Long;

    .line 10
    .line 11
    if-nez v1, :cond_e

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    goto :goto_12

    .line 15
    :cond_e
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    :goto_12
    add-int/2addr v0, v1

    .line 20
    mul-int/lit8 v0, v0, 0x1f

    .line 21
    .line 22
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$CachedUsdtCreate;->responseJson:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    add-int/2addr p0, v0

    .line 29
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .registers 6

    .line 1
    iget-wide v0, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$CachedUsdtCreate;->createdAtMs:J

    .line 2
    .line 3
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$CachedUsdtCreate;->expiresAtMs:Ljava/lang/Long;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$CachedUsdtCreate;->responseJson:Ljava/lang/String;

    .line 6
    .line 7
    new-instance v3, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v4, "CachedUsdtCreate(createdAtMs="

    .line 10
    .line 11
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v0, ", expiresAtMs="

    .line 18
    .line 19
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v0, ", responseJson="

    .line 26
    .line 27
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string p0, ")"

    .line 34
    .line 35
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.service.ServiceClient.Companion (com.xuannguyen.cmtoppo.service.ServiceClient$Companion)
.class public final Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# direct methods
.method public static isHttp2FramingOrPrefaceError$app(Ljava/lang/Exception;)Z
    .registers 5

    .line 1
    instance-of v0, p0, Ljava/io/IOException;

    .line 2
    .line 3
    if-nez v0, :cond_5

    .line 4
    .line 5
    goto :goto_53

    .line 6
    :cond_5
    new-instance v0, Lcom/xuannguyen/cmtoppo/ui/KitKt$$ExternalSyntheticLambda0;

    .line 7
    .line 8
    const/16 v1, 0x8

    .line 9
    .line 10
    invoke-direct {v0, v1}, Lcom/xuannguyen/cmtoppo/ui/KitKt$$ExternalSyntheticLambda0;-><init>(B)V

    .line 11
    .line 12
    .line 13
    invoke-static {p0, v0}, Lkotlin/sequences/SequencesKt;->generateSequence(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const/4 v0, 0x6

    .line 18
    invoke-static {p0, v0}, Lkotlin/sequences/SequencesKt;->take(Lkotlin/sequences/Sequence;I)Lkotlin/sequences/Sequence;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-interface {p0}, Lkotlin/sequences/Sequence;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    :cond_19
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_53

    .line 31
    .line 32
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Ljava/lang/Throwable;

    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    if-nez v1, :cond_2d

    .line 43
    .line 44
    const-string v1, ""

    .line 45
    .line 46
    :cond_2d
    const-string v2, "Required SETTINGS preface not received"

    .line 47
    .line 48
    const/4 v3, 0x1

    .line 49
    invoke-static {v1, v2, v3}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-nez v2, :cond_52

    .line 54
    .line 55
    const-string v2, "SETTINGS preface"

    .line 56
    .line 57
    invoke-static {v1, v2, v3}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-nez v2, :cond_52

    .line 62
    .line 63
    const-string v2, "HTTP_2"

    .line 64
    .line 65
    invoke-static {v1, v2, v3}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-nez v2, :cond_52

    .line 70
    .line 71
    instance-of v0, v0, Ljava/net/ProtocolException;

    .line 72
    .line 73
    if-eqz v0, :cond_19

    .line 74
    .line 75
    const-string v0, "HTTP/2"

    .line 76
    .line 77
    invoke-static {v1, v0, v3}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_19

    .line 82
    .line 83
    :cond_52
    return v3

    .line 84
    :cond_53
    :goto_53
    const/4 p0, 0x0

    .line 85
    return p0
.end method

.method public static isShortRkpdRetryCandidate$app(Lcom/xuannguyen/cmtoppo/service/KeyGenerationFailure;)Z
    .registers 5

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/service/KeyGenerationFailure;->retryPolicy:Ljava/lang/Integer;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_6

    .line 5
    .line 6
    goto :goto_d

    .line 7
    :cond_6
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v2, 0x3

    .line 12
    if-eq v0, v2, :cond_31

    .line 13
    .line 14
    :goto_d
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v2, ""

    .line 19
    .line 20
    if-nez v0, :cond_16

    .line 21
    .line 22
    move-object v0, v2

    .line 23
    :cond_16
    const-string v3, "REMOTE_PROVISIONING"

    .line 24
    .line 25
    invoke-static {v0, v3, v1}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_31

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    if-nez p0, :cond_25

    .line 36
    .line 37
    goto :goto_26

    .line 38
    :cond_25
    move-object v2, p0

    .line 39
    :goto_26
    const-string p0, "RKPD"

    .line 40
    .line 41
    invoke-static {v2, p0, v1}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    if-eqz p0, :cond_2f

    .line 46
    .line 47
    goto :goto_31

    .line 48
    :cond_2f
    const/4 p0, 0x0

    .line 49
    return p0

    .line 50
    :cond_31
    :goto_31
    return v1
.end method

.method public static isTransientHttpStatus$app(I)Z
    .registers 2

    .line 1
    const/16 v0, 0x1ad

    .line 2
    .line 3
    if-eq p0, v0, :cond_1b

    .line 4
    .line 5
    const/16 v0, 0x1f6

    .line 6
    .line 7
    if-eq p0, v0, :cond_1b

    .line 8
    .line 9
    const/16 v0, 0x1f7

    .line 10
    .line 11
    if-eq p0, v0, :cond_1b

    .line 12
    .line 13
    const/16 v0, 0x1f8

    .line 14
    .line 15
    if-eq p0, v0, :cond_1b

    .line 16
    .line 17
    const/16 v0, 0x208

    .line 18
    .line 19
    if-gt v0, p0, :cond_19

    .line 20
    .line 21
    const/16 v0, 0x213

    .line 22
    .line 23
    if-ge p0, v0, :cond_19

    .line 24
    .line 25
    goto :goto_1b

    .line 26
    :cond_19
    const/4 p0, 0x0

    .line 27
    return p0

    .line 28
    :cond_1b
    :goto_1b
    const/4 p0, 0x1

    .line 29
    return p0
.end method

.method public static isTransientKeyGenOrRkpdFailure$app(Lcom/xuannguyen/cmtoppo/service/KeyGenerationFailure;Ljava/lang/Exception;)Z
    .registers 5

    .line 1
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/service/KeyGenerationFailure;->transientFailure:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_6e

    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/service/KeyGenerationFailure;->transportFailure:Z

    .line 7
    .line 8
    if-nez v0, :cond_6e

    .line 9
    .line 10
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->isShortRkpdRetryCandidate$app(Lcom/xuannguyen/cmtoppo/service/KeyGenerationFailure;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_10

    .line 15
    .line 16
    goto :goto_6e

    .line 17
    :cond_10
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/service/KeyGenerationFailure;->retryPolicy:Ljava/lang/Integer;

    .line 18
    .line 19
    if-nez p0, :cond_15

    .line 20
    .line 21
    goto :goto_1d

    .line 22
    :cond_15
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    const/4 v0, 0x2

    .line 27
    if-ne p0, v0, :cond_1d

    .line 28
    .line 29
    goto :goto_6e

    .line 30
    :cond_1d
    :goto_1d
    new-instance p0, Lcom/xuannguyen/cmtoppo/ui/KitKt$$ExternalSyntheticLambda0;

    .line 31
    .line 32
    const/16 v0, 0x9

    .line 33
    .line 34
    invoke-direct {p0, v0}, Lcom/xuannguyen/cmtoppo/ui/KitKt$$ExternalSyntheticLambda0;-><init>(B)V

    .line 35
    .line 36
    .line 37
    invoke-static {p1, p0}, Lkotlin/sequences/SequencesKt;->generateSequence(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    const/4 p1, 0x6

    .line 42
    invoke-static {p0, p1}, Lkotlin/sequences/SequencesKt;->take(Lkotlin/sequences/Sequence;I)Lkotlin/sequences/Sequence;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-interface {p0}, Lkotlin/sequences/Sequence;->iterator()Ljava/util/Iterator;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    :cond_31
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_6c

    .line 55
    .line 56
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Ljava/lang/Throwable;

    .line 61
    .line 62
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-nez p1, :cond_4d

    .line 75
    .line 76
    const-string p1, ""

    .line 77
    .line 78
    :cond_4d
    const-string v2, ": "

    .line 79
    .line 80
    invoke-static {v0, v2, p1}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    const-string v0, "REMOTE_PROVISIONING"

    .line 85
    .line 86
    invoke-static {p1, v0, v1}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-nez v0, :cond_6e

    .line 91
    .line 92
    const-string v0, "RKPD"

    .line 93
    .line 94
    invoke-static {p1, v0, v1}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-nez v0, :cond_6e

    .line 99
    .line 100
    const-string v0, "retry=2"

    .line 101
    .line 102
    invoke-static {p1, v0, v1}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    if-eqz p1, :cond_31

    .line 107
    .line 108
    goto :goto_6e

    .line 109
    :cond_6c
    const/4 p0, 0x0

    .line 110
    return p0

    .line 111
    :cond_6e
    :goto_6e
    return v1
.end method

.method public static message(Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/UiText;
    .registers 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const v1, 0x7f0b0610

    .line 9
    .line 10
    .line 11
    const v2, 0x7f0b05f4

    .line 12
    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    sparse-switch v0, :sswitch_data_664

    .line 16
    .line 17
    .line 18
    goto/16 :goto_61d

    .line 19
    .line 20
    :sswitch_13
    const-string v0, "VIVO_PROTECT_S_MD_INVALID"

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_5c0

    .line 27
    .line 28
    goto/16 :goto_61d

    .line 29
    .line 30
    :sswitch_1d
    const-string v0, "VIVO_SM_MINTED_HASH_MISMATCH"

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_5c0

    .line 37
    .line 38
    goto/16 :goto_61d

    .line 39
    .line 40
    :sswitch_27
    const-string v0, "INSTALL_COMMIT_REQUIRED"

    .line 41
    .line 42
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_10d

    .line 47
    .line 48
    goto/16 :goto_61d

    .line 49
    .line 50
    :sswitch_31
    const-string v0, "VIVO_CALIBRAT19_REQUIRED"

    .line 51
    .line 52
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-nez v0, :cond_60b

    .line 57
    .line 58
    goto/16 :goto_61d

    .line 59
    .line 60
    :sswitch_3b
    const-string v0, "VIVO_RESERVED_HEADER_INVALID"

    .line 61
    .line 62
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-nez v0, :cond_466

    .line 67
    .line 68
    goto/16 :goto_61d

    .line 69
    .line 70
    :sswitch_45
    const-string v0, "VIVO_SM31_MD1_NOT_READY"

    .line 71
    .line 72
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-nez v0, :cond_4f

    .line 77
    .line 78
    goto/16 :goto_61d

    .line 79
    .line 80
    :cond_4f
    const p0, 0x7f0b0a95

    .line 81
    .line 82
    .line 83
    new-array v0, v3, [Ljava/lang/Object;

    .line 84
    .line 85
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    return-object p0

    .line 90
    :sswitch_59
    const-string v0, "FLOW_NOT_READY"

    .line 91
    .line 92
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-nez v0, :cond_63

    .line 97
    .line 98
    goto/16 :goto_61d

    .line 99
    .line 100
    :cond_63
    const p0, 0x7f0b05f8

    .line 101
    .line 102
    .line 103
    new-array v0, v3, [Ljava/lang/Object;

    .line 104
    .line 105
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    return-object p0

    .line 110
    :sswitch_6d
    const-string v0, "PAYMENT_PENDING"

    .line 111
    .line 112
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-nez v0, :cond_77

    .line 117
    .line 118
    goto/16 :goto_61d

    .line 119
    .line 120
    :cond_77
    const p0, 0x7f0b0603

    .line 121
    .line 122
    .line 123
    new-array v0, v3, [Ljava/lang/Object;

    .line 124
    .line 125
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    return-object p0

    .line 130
    :sswitch_81
    const-string v0, "RECOVERY_UNAVAILABLE"

    .line 131
    .line 132
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-nez v0, :cond_5f9

    .line 137
    .line 138
    goto/16 :goto_61d

    .line 139
    .line 140
    :sswitch_8b
    const-string v0, "VIVO_CALIBRAT_INVALID"

    .line 141
    .line 142
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    if-nez v0, :cond_60b

    .line 147
    .line 148
    goto/16 :goto_61d

    .line 149
    .line 150
    :sswitch_95
    const-string v0, "VIVO_SM31_DISCOVER_TIMEOUT"

    .line 151
    .line 152
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    if-nez v0, :cond_3f8

    .line 157
    .line 158
    goto/16 :goto_61d

    .line 159
    .line 160
    :sswitch_9f
    const-string v0, "KEY_ALREADY_ACTIVATED"

    .line 161
    .line 162
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    if-nez v0, :cond_a9

    .line 167
    .line 168
    goto/16 :goto_61d

    .line 169
    .line 170
    :cond_a9
    const p0, 0x7f0b05fa

    .line 171
    .line 172
    .line 173
    new-array v0, v3, [Ljava/lang/Object;

    .line 174
    .line 175
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    return-object p0

    .line 180
    :sswitch_b3
    const-string v0, "VIVO_TARGET_OEM_UNCHANGED"

    .line 181
    .line 182
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    if-nez v0, :cond_bd

    .line 187
    .line 188
    goto/16 :goto_61d

    .line 189
    .line 190
    :cond_bd
    const p0, 0x7f0b0a99

    .line 191
    .line 192
    .line 193
    new-array v0, v3, [Ljava/lang/Object;

    .line 194
    .line 195
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    return-object p0

    .line 200
    :sswitch_c7
    const-string v0, "SESSION_OWNED_BY_OTHER_EXECUTOR"

    .line 201
    .line 202
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v0

    .line 206
    if-nez v0, :cond_d1

    .line 207
    .line 208
    goto/16 :goto_61d

    .line 209
    .line 210
    :cond_d1
    const p0, 0x7f0b0601

    .line 211
    .line 212
    .line 213
    new-array v0, v3, [Ljava/lang/Object;

    .line 214
    .line 215
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 216
    .line 217
    .line 218
    move-result-object p0

    .line 219
    return-object p0

    .line 220
    :sswitch_db
    const-string v0, "VIVO_LOCAL_PROP_HASH_MISMATCH"

    .line 221
    .line 222
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    if-nez v0, :cond_498

    .line 227
    .line 228
    goto/16 :goto_61d

    .line 229
    .line 230
    :sswitch_e5
    const-string v0, "FACTORY_IDENTITY_MISMATCH"

    .line 231
    .line 232
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    if-nez v0, :cond_3c9

    .line 237
    .line 238
    goto/16 :goto_61d

    .line 239
    .line 240
    :sswitch_ef
    const-string v0, "VIVO_CALIBRAT_HASH_MISMATCH"

    .line 241
    .line 242
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result v0

    .line 246
    if-nez v0, :cond_60b

    .line 247
    .line 248
    goto/16 :goto_61d

    .line 249
    .line 250
    :sswitch_f9
    const-string v0, "VIVO_BACKUP_ORDER_MISMATCH"

    .line 251
    .line 252
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    move-result v0

    .line 256
    if-nez v0, :cond_4c0

    .line 257
    .line 258
    goto/16 :goto_61d

    .line 259
    .line 260
    :sswitch_103
    const-string v0, "COMPLETION_INVALID"

    .line 261
    .line 262
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    move-result v0

    .line 266
    if-nez v0, :cond_10d

    .line 267
    .line 268
    goto/16 :goto_61d

    .line 269
    .line 270
    :cond_10d
    const p0, 0x7f0b0223

    .line 271
    .line 272
    .line 273
    new-array v0, v3, [Ljava/lang/Object;

    .line 274
    .line 275
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 276
    .line 277
    .line 278
    move-result-object p0

    .line 279
    return-object p0

    .line 280
    :sswitch_117
    const-string v0, "VIVO_SM31_INVALID"

    .line 281
    .line 282
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    move-result v0

    .line 286
    if-nez v0, :cond_5c0

    .line 287
    .line 288
    goto/16 :goto_61d

    .line 289
    .line 290
    :sswitch_121
    const-string v0, "FACTORY_IDENTITY_INVALID"

    .line 291
    .line 292
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result v0

    .line 296
    if-nez v0, :cond_3c9

    .line 297
    .line 298
    goto/16 :goto_61d

    .line 299
    .line 300
    :sswitch_12b
    const-string v0, "VIVO_PREMINT_BACKUP_REQUIRED"

    .line 301
    .line 302
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    move-result v0

    .line 306
    if-nez v0, :cond_4c0

    .line 307
    .line 308
    goto/16 :goto_61d

    .line 309
    .line 310
    :sswitch_135
    const-string v0, "SESSION_PLAN_LOCKED"

    .line 311
    .line 312
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    move-result v0

    .line 316
    if-nez v0, :cond_13f

    .line 317
    .line 318
    goto/16 :goto_61d

    .line 319
    .line 320
    :cond_13f
    const p0, 0x7f0b060d

    .line 321
    .line 322
    .line 323
    new-array v0, v3, [Ljava/lang/Object;

    .line 324
    .line 325
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 326
    .line 327
    .line 328
    move-result-object p0

    .line 329
    return-object p0

    .line 330
    :sswitch_149
    const-string v0, "VIVO_SM31_BACKUP_INVALID"

    .line 331
    .line 332
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    move-result v0

    .line 336
    if-nez v0, :cond_5c0

    .line 337
    .line 338
    goto/16 :goto_61d

    .line 339
    .line 340
    :sswitch_153
    const-string v0, "VIVO_SM31_INCOMPLETE"

    .line 341
    .line 342
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 343
    .line 344
    .line 345
    move-result v0

    .line 346
    if-nez v0, :cond_5c0

    .line 347
    .line 348
    goto/16 :goto_61d

    .line 349
    .line 350
    :sswitch_15d
    const-string v0, "VIVO_PRELOAD_COMMON_HASH_MISMATCH"

    .line 351
    .line 352
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 353
    .line 354
    .line 355
    move-result v0

    .line 356
    if-nez v0, :cond_498

    .line 357
    .line 358
    goto/16 :goto_61d

    .line 359
    .line 360
    :sswitch_167
    const-string v0, "OWNER_KEY_INVALID"

    .line 361
    .line 362
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 363
    .line 364
    .line 365
    move-result v0

    .line 366
    if-nez v0, :cond_4e8

    .line 367
    .line 368
    goto/16 :goto_61d

    .line 369
    .line 370
    :sswitch_171
    const-string v0, "VIVO_SAT_GPS_CONFIRM_REQUIRED"

    .line 371
    .line 372
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 373
    .line 374
    .line 375
    move-result v0

    .line 376
    if-nez v0, :cond_17b

    .line 377
    .line 378
    goto/16 :goto_61d

    .line 379
    .line 380
    :cond_17b
    const p0, 0x7f0b0a93

    .line 381
    .line 382
    .line 383
    new-array v0, v3, [Ljava/lang/Object;

    .line 384
    .line 385
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 386
    .line 387
    .line 388
    move-result-object p0

    .line 389
    return-object p0

    .line 390
    :sswitch_185
    const-string v0, "VIVO_BACKUP_INVALID"

    .line 391
    .line 392
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    move-result v0

    .line 396
    if-nez v0, :cond_4c0

    .line 397
    .line 398
    goto/16 :goto_61d

    .line 399
    .line 400
    :sswitch_18f
    const-string v0, "REPORT_RATE_LIMITED"

    .line 401
    .line 402
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 403
    .line 404
    .line 405
    move-result v0

    .line 406
    if-nez v0, :cond_199

    .line 407
    .line 408
    goto/16 :goto_61d

    .line 409
    .line 410
    :cond_199
    const p0, 0x7f0b060a

    .line 411
    .line 412
    .line 413
    new-array v0, v3, [Ljava/lang/Object;

    .line 414
    .line 415
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 416
    .line 417
    .line 418
    move-result-object p0

    .line 419
    return-object p0

    .line 420
    :sswitch_1a3
    const-string v0, "VIVO_FACTORY_NV_BACKUP_REQUIRED"

    .line 421
    .line 422
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 423
    .line 424
    .line 425
    move-result v0

    .line 426
    if-nez v0, :cond_4c0

    .line 427
    .line 428
    goto/16 :goto_61d

    .line 429
    .line 430
    :sswitch_1ad
    const-string v0, "VIVO_CALIBRAT19_INVALID"

    .line 431
    .line 432
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 433
    .line 434
    .line 435
    move-result v0

    .line 436
    if-nez v0, :cond_60b

    .line 437
    .line 438
    goto/16 :goto_61d

    .line 439
    .line 440
    :sswitch_1b7
    const-string v0, "VIVO_CN_PRELOAD_META_HASH_MISMATCH"

    .line 441
    .line 442
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 443
    .line 444
    .line 445
    move-result v0

    .line 446
    if-nez v0, :cond_498

    .line 447
    .line 448
    goto/16 :goto_61d

    .line 449
    .line 450
    :sswitch_1c1
    const-string v0, "VIVO_SM31_VAULT_UPLOAD_FAILED"

    .line 451
    .line 452
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 453
    .line 454
    .line 455
    move-result v0

    .line 456
    if-nez v0, :cond_5c0

    .line 457
    .line 458
    goto/16 :goto_61d

    .line 459
    .line 460
    :sswitch_1cb
    const-string v0, "VIVO_SM31_HASH_MISMATCH"

    .line 461
    .line 462
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 463
    .line 464
    .line 465
    move-result v0

    .line 466
    if-nez v0, :cond_5c0

    .line 467
    .line 468
    goto/16 :goto_61d

    .line 469
    .line 470
    :sswitch_1d5
    const-string v0, "KEY_INVALID"

    .line 471
    .line 472
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 473
    .line 474
    .line 475
    move-result v0

    .line 476
    if-nez v0, :cond_1df

    .line 477
    .line 478
    goto/16 :goto_61d

    .line 479
    .line 480
    :cond_1df
    const p0, 0x7f0b05fb

    .line 481
    .line 482
    .line 483
    new-array v0, v3, [Ljava/lang/Object;

    .line 484
    .line 485
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 486
    .line 487
    .line 488
    move-result-object p0

    .line 489
    return-object p0

    .line 490
    :sswitch_1e9
    const-string v0, "FLOW_NOT_ACCEPTED"

    .line 491
    .line 492
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 493
    .line 494
    .line 495
    move-result v0

    .line 496
    if-nez v0, :cond_1f3

    .line 497
    .line 498
    goto/16 :goto_61d

    .line 499
    .line 500
    :cond_1f3
    const p0, 0x7f0b05f7

    .line 501
    .line 502
    .line 503
    new-array v0, v3, [Ljava/lang/Object;

    .line 504
    .line 505
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 506
    .line 507
    .line 508
    move-result-object p0

    .line 509
    return-object p0

    .line 510
    :sswitch_1fd
    const-string v0, "TELEGRAM_UNAVAILABLE"

    .line 511
    .line 512
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 513
    .line 514
    .line 515
    move-result v0

    .line 516
    if-nez v0, :cond_207

    .line 517
    .line 518
    goto/16 :goto_61d

    .line 519
    .line 520
    :cond_207
    const p0, 0x7f0b05d1

    .line 521
    .line 522
    .line 523
    new-array v0, v3, [Ljava/lang/Object;

    .line 524
    .line 525
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 526
    .line 527
    .line 528
    move-result-object p0

    .line 529
    return-object p0

    .line 530
    :sswitch_211
    const-string v0, "KEY_WRONG_PROFILE"

    .line 531
    .line 532
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 533
    .line 534
    .line 535
    move-result v0

    .line 536
    if-nez v0, :cond_21b

    .line 537
    .line 538
    goto/16 :goto_61d

    .line 539
    .line 540
    :cond_21b
    const p0, 0x7f0b05fd

    .line 541
    .line 542
    .line 543
    new-array v0, v3, [Ljava/lang/Object;

    .line 544
    .line 545
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 546
    .line 547
    .line 548
    move-result-object p0

    .line 549
    return-object p0

    .line 550
    :sswitch_225
    const-string v0, "RATE_LIMITED"

    .line 551
    .line 552
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 553
    .line 554
    .line 555
    move-result v0

    .line 556
    if-nez v0, :cond_22f

    .line 557
    .line 558
    goto/16 :goto_61d

    .line 559
    .line 560
    :cond_22f
    const p0, 0x7f0b0607

    .line 561
    .line 562
    .line 563
    new-array v0, v3, [Ljava/lang/Object;

    .line 564
    .line 565
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 566
    .line 567
    .line 568
    move-result-object p0

    .line 569
    return-object p0

    .line 570
    :sswitch_239
    const-string v0, "PROFILE_UNSUPPORTED"

    .line 571
    .line 572
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 573
    .line 574
    .line 575
    move-result v0

    .line 576
    if-nez v0, :cond_243

    .line 577
    .line 578
    goto/16 :goto_61d

    .line 579
    .line 580
    :cond_243
    const p0, 0x7f0b0605

    .line 581
    .line 582
    .line 583
    new-array v0, v3, [Ljava/lang/Object;

    .line 584
    .line 585
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 586
    .line 587
    .line 588
    move-result-object p0

    .line 589
    return-object p0

    .line 590
    :sswitch_24d
    const-string v0, "ORDER_NOT_PENDING"

    .line 591
    .line 592
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 593
    .line 594
    .line 595
    move-result v0

    .line 596
    if-nez v0, :cond_257

    .line 597
    .line 598
    goto/16 :goto_61d

    .line 599
    .line 600
    :cond_257
    const p0, 0x7f0b05bf

    .line 601
    .line 602
    .line 603
    new-array v0, v3, [Ljava/lang/Object;

    .line 604
    .line 605
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 606
    .line 607
    .line 608
    move-result-object p0

    .line 609
    return-object p0

    .line 610
    :sswitch_261
    const-string v0, "WALLET_ADDRESS_INVALID"

    .line 611
    .line 612
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 613
    .line 614
    .line 615
    move-result v0

    .line 616
    if-nez v0, :cond_26b

    .line 617
    .line 618
    goto/16 :goto_61d

    .line 619
    .line 620
    :cond_26b
    const p0, 0x7f0b0615

    .line 621
    .line 622
    .line 623
    new-array v0, v3, [Ljava/lang/Object;

    .line 624
    .line 625
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 626
    .line 627
    .line 628
    move-result-object p0

    .line 629
    return-object p0

    .line 630
    :sswitch_275
    const-string v0, "APP_UPDATE_REQUIRED"

    .line 631
    .line 632
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 633
    .line 634
    .line 635
    move-result v0

    .line 636
    if-nez v0, :cond_27f

    .line 637
    .line 638
    goto/16 :goto_61d

    .line 639
    .line 640
    :cond_27f
    const p0, 0x7f0b0237

    .line 641
    .line 642
    .line 643
    new-array v0, v3, [Ljava/lang/Object;

    .line 644
    .line 645
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 646
    .line 647
    .line 648
    move-result-object p0

    .line 649
    return-object p0

    .line 650
    :sswitch_289
    const-string v0, "VIVO_PROTECT_F_MD_INVALID"

    .line 651
    .line 652
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 653
    .line 654
    .line 655
    move-result v0

    .line 656
    if-nez v0, :cond_5c0

    .line 657
    .line 658
    goto/16 :goto_61d

    .line 659
    .line 660
    :sswitch_293
    const-string v0, "VIVO_NV_BACKUP_REQUIRED"

    .line 661
    .line 662
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 663
    .line 664
    .line 665
    move-result v0

    .line 666
    if-nez v0, :cond_4c0

    .line 667
    .line 668
    goto/16 :goto_61d

    .line 669
    .line 670
    :sswitch_29d
    const-string v0, "ORDER_NOT_FOUND"

    .line 671
    .line 672
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 673
    .line 674
    .line 675
    move-result v0

    .line 676
    if-nez v0, :cond_556

    .line 677
    .line 678
    goto/16 :goto_61d

    .line 679
    .line 680
    :sswitch_2a7
    const-string v0, "LICENSE_REVOKED"

    .line 681
    .line 682
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 683
    .line 684
    .line 685
    move-result v0

    .line 686
    if-nez v0, :cond_351

    .line 687
    .line 688
    goto/16 :goto_61d

    .line 689
    .line 690
    :sswitch_2b1
    const-string v0, "VIVO_NVDATA_MD_INVALID"

    .line 691
    .line 692
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 693
    .line 694
    .line 695
    move-result v0

    .line 696
    if-nez v0, :cond_5c0

    .line 697
    .line 698
    goto/16 :goto_61d

    .line 699
    .line 700
    :sswitch_2bb
    const-string v0, "RECOVERY_KEY_REVOKED"

    .line 701
    .line 702
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 703
    .line 704
    .line 705
    move-result v0

    .line 706
    if-nez v0, :cond_5f9

    .line 707
    .line 708
    goto/16 :goto_61d

    .line 709
    .line 710
    :sswitch_2c5
    const-string v0, "REPORT_INVALID"

    .line 711
    .line 712
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 713
    .line 714
    .line 715
    move-result v0

    .line 716
    if-nez v0, :cond_2cf

    .line 717
    .line 718
    goto/16 :goto_61d

    .line 719
    .line 720
    :cond_2cf
    const p0, 0x7f0b0609

    .line 721
    .line 722
    .line 723
    new-array v0, v3, [Ljava/lang/Object;

    .line 724
    .line 725
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 726
    .line 727
    .line 728
    move-result-object p0

    .line 729
    return-object p0

    .line 730
    :sswitch_2d9
    const-string v0, "SESSION_PROFILE_CHANGED"

    .line 731
    .line 732
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 733
    .line 734
    .line 735
    move-result v0

    .line 736
    if-nez v0, :cond_510

    .line 737
    .line 738
    goto/16 :goto_61d

    .line 739
    .line 740
    :sswitch_2e3
    const-string v0, "RECOVERY_SESSION_BUSY"

    .line 741
    .line 742
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 743
    .line 744
    .line 745
    move-result v0

    .line 746
    if-nez v0, :cond_542

    .line 747
    .line 748
    goto/16 :goto_61d

    .line 749
    .line 750
    :sswitch_2ed
    const-string v0, "VIVO_FACTORY_GLOBAL_REJECTED"

    .line 751
    .line 752
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 753
    .line 754
    .line 755
    move-result v0

    .line 756
    if-nez v0, :cond_2f7

    .line 757
    .line 758
    goto/16 :goto_61d

    .line 759
    .line 760
    :cond_2f7
    const p0, 0x7f0b0a7f

    .line 761
    .line 762
    .line 763
    new-array v0, v3, [Ljava/lang/Object;

    .line 764
    .line 765
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 766
    .line 767
    .line 768
    move-result-object p0

    .line 769
    return-object p0

    .line 770
    :sswitch_301
    const-string v0, "PROOF_INVALID"

    .line 771
    .line 772
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 773
    .line 774
    .line 775
    move-result v0

    .line 776
    if-nez v0, :cond_30b

    .line 777
    .line 778
    goto/16 :goto_61d

    .line 779
    .line 780
    :cond_30b
    const p0, 0x7f0b0606

    .line 781
    .line 782
    .line 783
    new-array v0, v3, [Ljava/lang/Object;

    .line 784
    .line 785
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 786
    .line 787
    .line 788
    move-result-object p0

    .line 789
    return-object p0

    .line 790
    :sswitch_315
    const-string v0, "VIVO_TARGET_OEM_INVALID"

    .line 791
    .line 792
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 793
    .line 794
    .line 795
    move-result v0

    .line 796
    if-nez v0, :cond_5d3

    .line 797
    .line 798
    goto/16 :goto_61d

    .line 799
    .line 800
    :sswitch_31f
    const-string v0, "VIVO_SM31_FAILED"

    .line 801
    .line 802
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 803
    .line 804
    .line 805
    move-result v0

    .line 806
    if-nez v0, :cond_5c0

    .line 807
    .line 808
    goto/16 :goto_61d

    .line 809
    .line 810
    :sswitch_329
    const-string v0, "VIVO_PRELOAD_COMMON_INVALID"

    .line 811
    .line 812
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 813
    .line 814
    .line 815
    move-result v0

    .line 816
    if-nez v0, :cond_498

    .line 817
    .line 818
    goto/16 :goto_61d

    .line 819
    .line 820
    :sswitch_333
    const-string v0, "VIVO_RESERVED_HASH_MISMATCH"

    .line 821
    .line 822
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 823
    .line 824
    .line 825
    move-result v0

    .line 826
    if-nez v0, :cond_466

    .line 827
    .line 828
    goto/16 :goto_61d

    .line 829
    .line 830
    :sswitch_33d
    const-string v0, "RECOVERY_KEY_CHANGED"

    .line 831
    .line 832
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 833
    .line 834
    .line 835
    move-result v0

    .line 836
    if-nez v0, :cond_5f9

    .line 837
    .line 838
    goto/16 :goto_61d

    .line 839
    .line 840
    :sswitch_347
    const-string v0, "KEY_REVOKED"

    .line 841
    .line 842
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 843
    .line 844
    .line 845
    move-result v0

    .line 846
    if-nez v0, :cond_351

    .line 847
    .line 848
    goto/16 :goto_61d

    .line 849
    .line 850
    :cond_351
    const p0, 0x7f0b060c

    .line 851
    .line 852
    .line 853
    new-array v0, v3, [Ljava/lang/Object;

    .line 854
    .line 855
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 856
    .line 857
    .line 858
    move-result-object p0

    .line 859
    return-object p0

    .line 860
    :sswitch_35b
    const-string v0, "VIVO_LOCAL_PROP_INVALID"

    .line 861
    .line 862
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 863
    .line 864
    .line 865
    move-result v0

    .line 866
    if-nez v0, :cond_498

    .line 867
    .line 868
    goto/16 :goto_61d

    .line 869
    .line 870
    :sswitch_365
    const-string v0, "HELPER_REPAIR_INVALID"

    .line 871
    .line 872
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 873
    .line 874
    .line 875
    move-result v0

    .line 876
    if-nez v0, :cond_36f

    .line 877
    .line 878
    goto/16 :goto_61d

    .line 879
    .line 880
    :cond_36f
    const p0, 0x7f0b05f9

    .line 881
    .line 882
    .line 883
    new-array v0, v3, [Ljava/lang/Object;

    .line 884
    .line 885
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 886
    .line 887
    .line 888
    move-result-object p0

    .line 889
    return-object p0

    .line 890
    :sswitch_379
    const-string v0, "USDT_CLAIM_PENDING"

    .line 891
    .line 892
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 893
    .line 894
    .line 895
    move-result v0

    .line 896
    if-nez v0, :cond_383

    .line 897
    .line 898
    goto/16 :goto_61d

    .line 899
    .line 900
    :cond_383
    const p0, 0x7f0b0614

    .line 901
    .line 902
    .line 903
    new-array v0, v3, [Ljava/lang/Object;

    .line 904
    .line 905
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 906
    .line 907
    .line 908
    move-result-object p0

    .line 909
    return-object p0

    .line 910
    :sswitch_38d
    const-string v0, "VIVO_ARB_CONFIRM_REQUIRED"

    .line 911
    .line 912
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 913
    .line 914
    .line 915
    move-result v0

    .line 916
    if-nez v0, :cond_397

    .line 917
    .line 918
    goto/16 :goto_61d

    .line 919
    .line 920
    :cond_397
    const p0, 0x7f0b0a75

    .line 921
    .line 922
    .line 923
    new-array v0, v3, [Ljava/lang/Object;

    .line 924
    .line 925
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 926
    .line 927
    .line 928
    move-result-object p0

    .line 929
    return-object p0

    .line 930
    :sswitch_3a1
    const-string v0, "VIVO_FLOW_REQUIRED"

    .line 931
    .line 932
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 933
    .line 934
    .line 935
    move-result v0

    .line 936
    if-nez v0, :cond_4c0

    .line 937
    .line 938
    goto/16 :goto_61d

    .line 939
    .line 940
    :sswitch_3ab
    const-string v0, "LICENSE_COMPLETED"

    .line 941
    .line 942
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 943
    .line 944
    .line 945
    move-result v0

    .line 946
    if-nez v0, :cond_3b5

    .line 947
    .line 948
    goto/16 :goto_61d

    .line 949
    .line 950
    :cond_3b5
    const p0, 0x7f0b05fe

    .line 951
    .line 952
    .line 953
    new-array v0, v3, [Ljava/lang/Object;

    .line 954
    .line 955
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 956
    .line 957
    .line 958
    move-result-object p0

    .line 959
    return-object p0

    .line 960
    :sswitch_3bf
    const-string v0, "FACTORY_PATCH_INVALID"

    .line 961
    .line 962
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 963
    .line 964
    .line 965
    move-result v0

    .line 966
    if-nez v0, :cond_3c9

    .line 967
    .line 968
    goto/16 :goto_61d

    .line 969
    .line 970
    :cond_3c9
    new-array p0, v3, [Ljava/lang/Object;

    .line 971
    .line 972
    invoke-static {v2, p0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 973
    .line 974
    .line 975
    move-result-object p0

    .line 976
    return-object p0

    .line 977
    :sswitch_3d0
    const-string v0, "VIVO_NVDATA_MD_HASH_MISMATCH"

    .line 978
    .line 979
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 980
    .line 981
    .line 982
    move-result v0

    .line 983
    if-nez v0, :cond_5c0

    .line 984
    .line 985
    goto/16 :goto_61d

    .line 986
    .line 987
    :sswitch_3da
    const-string v0, "TXID_INVALID"

    .line 988
    .line 989
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 990
    .line 991
    .line 992
    move-result v0

    .line 993
    if-nez v0, :cond_3e4

    .line 994
    .line 995
    goto/16 :goto_61d

    .line 996
    .line 997
    :cond_3e4
    const p0, 0x7f0b0612

    .line 998
    .line 999
    .line 1000
    new-array v0, v3, [Ljava/lang/Object;

    .line 1001
    .line 1002
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1003
    .line 1004
    .line 1005
    move-result-object p0

    .line 1006
    return-object p0

    .line 1007
    :sswitch_3ee
    const-string v0, "VIVO_SM31_MINT_TIMEOUT"

    .line 1008
    .line 1009
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1010
    .line 1011
    .line 1012
    move-result v0

    .line 1013
    if-nez v0, :cond_3f8

    .line 1014
    .line 1015
    goto/16 :goto_61d

    .line 1016
    .line 1017
    :cond_3f8
    const p0, 0x7f0b0a96

    .line 1018
    .line 1019
    .line 1020
    new-array v0, v3, [Ljava/lang/Object;

    .line 1021
    .line 1022
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1023
    .line 1024
    .line 1025
    move-result-object p0

    .line 1026
    return-object p0

    .line 1027
    :sswitch_402
    const-string v0, "VIVO_NV_ALLFILE_INVALID"

    .line 1028
    .line 1029
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1030
    .line 1031
    .line 1032
    move-result v0

    .line 1033
    if-nez v0, :cond_4c0

    .line 1034
    .line 1035
    goto/16 :goto_61d

    .line 1036
    .line 1037
    :sswitch_40c
    const-string v0, "SESSION_EXECUTOR_CHANGED"

    .line 1038
    .line 1039
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1040
    .line 1041
    .line 1042
    move-result v0

    .line 1043
    if-nez v0, :cond_510

    .line 1044
    .line 1045
    goto/16 :goto_61d

    .line 1046
    .line 1047
    :sswitch_416
    const-string v0, "VIVO_SM_MINTED_INVALID"

    .line 1048
    .line 1049
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1050
    .line 1051
    .line 1052
    move-result v0

    .line 1053
    if-nez v0, :cond_5c0

    .line 1054
    .line 1055
    goto/16 :goto_61d

    .line 1056
    .line 1057
    :sswitch_420
    const-string v0, "VIVO_BACKUP_NOT_FOUND"

    .line 1058
    .line 1059
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1060
    .line 1061
    .line 1062
    move-result v0

    .line 1063
    if-nez v0, :cond_4c0

    .line 1064
    .line 1065
    goto/16 :goto_61d

    .line 1066
    .line 1067
    :sswitch_42a
    const-string v0, "SNAPSHOT_RECOVERY_REQUIRED"

    .line 1068
    .line 1069
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1070
    .line 1071
    .line 1072
    move-result v0

    .line 1073
    if-nez v0, :cond_434

    .line 1074
    .line 1075
    goto/16 :goto_61d

    .line 1076
    .line 1077
    :cond_434
    const p0, 0x7f0b060f

    .line 1078
    .line 1079
    .line 1080
    new-array v0, v3, [Ljava/lang/Object;

    .line 1081
    .line 1082
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1083
    .line 1084
    .line 1085
    move-result-object p0

    .line 1086
    return-object p0

    .line 1087
    :sswitch_43e
    const-string v0, "VIVO_SM31_BACKUP_HASH_MISMATCH"

    .line 1088
    .line 1089
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1090
    .line 1091
    .line 1092
    move-result v0

    .line 1093
    if-nez v0, :cond_5c0

    .line 1094
    .line 1095
    goto/16 :goto_61d

    .line 1096
    .line 1097
    :sswitch_448
    const-string v0, "RECOVERY_INVALID"

    .line 1098
    .line 1099
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1100
    .line 1101
    .line 1102
    move-result v0

    .line 1103
    if-nez v0, :cond_452

    .line 1104
    .line 1105
    goto/16 :goto_61d

    .line 1106
    .line 1107
    :cond_452
    const p0, 0x7f0b0608

    .line 1108
    .line 1109
    .line 1110
    new-array v0, v3, [Ljava/lang/Object;

    .line 1111
    .line 1112
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1113
    .line 1114
    .line 1115
    move-result-object p0

    .line 1116
    return-object p0

    .line 1117
    :sswitch_45c
    const-string v0, "VIVO_RESERVED_INVALID"

    .line 1118
    .line 1119
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1120
    .line 1121
    .line 1122
    move-result v0

    .line 1123
    if-nez v0, :cond_466

    .line 1124
    .line 1125
    goto/16 :goto_61d

    .line 1126
    .line 1127
    :cond_466
    const p0, 0x7f0b0a88

    .line 1128
    .line 1129
    .line 1130
    new-array v0, v3, [Ljava/lang/Object;

    .line 1131
    .line 1132
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1133
    .line 1134
    .line 1135
    move-result-object p0

    .line 1136
    return-object p0

    .line 1137
    :sswitch_470
    const-string v0, "REPORT_STORAGE_FULL"

    .line 1138
    .line 1139
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1140
    .line 1141
    .line 1142
    move-result v0

    .line 1143
    if-nez v0, :cond_47a

    .line 1144
    .line 1145
    goto/16 :goto_61d

    .line 1146
    .line 1147
    :cond_47a
    const p0, 0x7f0b060b

    .line 1148
    .line 1149
    .line 1150
    new-array v0, v3, [Ljava/lang/Object;

    .line 1151
    .line 1152
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1153
    .line 1154
    .line 1155
    move-result-object p0

    .line 1156
    return-object p0

    .line 1157
    :sswitch_484
    const-string v0, "VIVO_BACKUP_STORAGE_UNSAFE"

    .line 1158
    .line 1159
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1160
    .line 1161
    .line 1162
    move-result v0

    .line 1163
    if-nez v0, :cond_4c0

    .line 1164
    .line 1165
    goto/16 :goto_61d

    .line 1166
    .line 1167
    :sswitch_48e
    const-string v0, "VIVO_CN_PRELOAD_META_INVALID"

    .line 1168
    .line 1169
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1170
    .line 1171
    .line 1172
    move-result v0

    .line 1173
    if-nez v0, :cond_498

    .line 1174
    .line 1175
    goto/16 :goto_61d

    .line 1176
    .line 1177
    :cond_498
    const p0, 0x7f0b0a81

    .line 1178
    .line 1179
    .line 1180
    new-array v0, v3, [Ljava/lang/Object;

    .line 1181
    .line 1182
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1183
    .line 1184
    .line 1185
    move-result-object p0

    .line 1186
    return-object p0

    .line 1187
    :sswitch_4a2
    const-string v0, "ROOT_PROFILE_UPDATE_REQUIRED"

    .line 1188
    .line 1189
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1190
    .line 1191
    .line 1192
    move-result v0

    .line 1193
    if-nez v0, :cond_4ac

    .line 1194
    .line 1195
    goto/16 :goto_61d

    .line 1196
    .line 1197
    :cond_4ac
    const p0, 0x7f0b0171

    .line 1198
    .line 1199
    .line 1200
    new-array v0, v3, [Ljava/lang/Object;

    .line 1201
    .line 1202
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1203
    .line 1204
    .line 1205
    move-result-object p0

    .line 1206
    return-object p0

    .line 1207
    :sswitch_4b6
    const-string v0, "VIVO_NV_ALLFILE_HASH_MISMATCH"

    .line 1208
    .line 1209
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1210
    .line 1211
    .line 1212
    move-result v0

    .line 1213
    if-nez v0, :cond_4c0

    .line 1214
    .line 1215
    goto/16 :goto_61d

    .line 1216
    .line 1217
    :cond_4c0
    const p0, 0x7f0b0a83

    .line 1218
    .line 1219
    .line 1220
    new-array v0, v3, [Ljava/lang/Object;

    .line 1221
    .line 1222
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1223
    .line 1224
    .line 1225
    move-result-object p0

    .line 1226
    return-object p0

    .line 1227
    :sswitch_4ca
    const-string v0, "VIVO_PROTECT_F_MD_HASH_MISMATCH"

    .line 1228
    .line 1229
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1230
    .line 1231
    .line 1232
    move-result v0

    .line 1233
    if-nez v0, :cond_5c0

    .line 1234
    .line 1235
    goto/16 :goto_61d

    .line 1236
    .line 1237
    :sswitch_4d4
    const-string v0, "SESSION_CHANGED"

    .line 1238
    .line 1239
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1240
    .line 1241
    .line 1242
    move-result v0

    .line 1243
    if-nez v0, :cond_510

    .line 1244
    .line 1245
    goto/16 :goto_61d

    .line 1246
    .line 1247
    :sswitch_4de
    const-string v0, "OWNER_APPROVAL_REQUIRED"

    .line 1248
    .line 1249
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1250
    .line 1251
    .line 1252
    move-result v0

    .line 1253
    if-nez v0, :cond_4e8

    .line 1254
    .line 1255
    goto/16 :goto_61d

    .line 1256
    .line 1257
    :cond_4e8
    const p0, 0x7f0b0602

    .line 1258
    .line 1259
    .line 1260
    new-array v0, v3, [Ljava/lang/Object;

    .line 1261
    .line 1262
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1263
    .line 1264
    .line 1265
    move-result-object p0

    .line 1266
    return-object p0

    .line 1267
    :sswitch_4f2
    const-string v0, "VIVO_PROTECT_S_MD_HASH_MISMATCH"

    .line 1268
    .line 1269
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1270
    .line 1271
    .line 1272
    move-result v0

    .line 1273
    if-nez v0, :cond_5c0

    .line 1274
    .line 1275
    goto/16 :goto_61d

    .line 1276
    .line 1277
    :sswitch_4fc
    const-string v0, "RECOVERY_PROOF_INVALID"

    .line 1278
    .line 1279
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1280
    .line 1281
    .line 1282
    move-result v0

    .line 1283
    if-nez v0, :cond_5f9

    .line 1284
    .line 1285
    goto/16 :goto_61d

    .line 1286
    .line 1287
    :sswitch_506
    const-string v0, "SESSION_KEY_CHANGED"

    .line 1288
    .line 1289
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1290
    .line 1291
    .line 1292
    move-result v0

    .line 1293
    if-nez v0, :cond_510

    .line 1294
    .line 1295
    goto/16 :goto_61d

    .line 1296
    .line 1297
    :cond_510
    const p0, 0x7f0b060e

    .line 1298
    .line 1299
    .line 1300
    new-array v0, v3, [Ljava/lang/Object;

    .line 1301
    .line 1302
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1303
    .line 1304
    .line 1305
    move-result-object p0

    .line 1306
    return-object p0

    .line 1307
    :sswitch_51a
    const-string v0, "VIVO_CALIBRAT19_HASH_MISMATCH"

    .line 1308
    .line 1309
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1310
    .line 1311
    .line 1312
    move-result v0

    .line 1313
    if-nez v0, :cond_60b

    .line 1314
    .line 1315
    goto/16 :goto_61d

    .line 1316
    .line 1317
    :sswitch_524
    const-string v0, "KEY_OTHER_DEVICE"

    .line 1318
    .line 1319
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1320
    .line 1321
    .line 1322
    move-result v0

    .line 1323
    if-nez v0, :cond_52e

    .line 1324
    .line 1325
    goto/16 :goto_61d

    .line 1326
    .line 1327
    :cond_52e
    const p0, 0x7f0b05fc

    .line 1328
    .line 1329
    .line 1330
    new-array v0, v3, [Ljava/lang/Object;

    .line 1331
    .line 1332
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1333
    .line 1334
    .line 1335
    move-result-object p0

    .line 1336
    return-object p0

    .line 1337
    :sswitch_538
    const-string v0, "RECOVERY_SESSION_REPLACED"

    .line 1338
    .line 1339
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1340
    .line 1341
    .line 1342
    move-result v0

    .line 1343
    if-nez v0, :cond_542

    .line 1344
    .line 1345
    goto/16 :goto_61d

    .line 1346
    .line 1347
    :cond_542
    const p0, 0x7f0b0003

    .line 1348
    .line 1349
    .line 1350
    new-array v0, v3, [Ljava/lang/Object;

    .line 1351
    .line 1352
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1353
    .line 1354
    .line 1355
    move-result-object p0

    .line 1356
    return-object p0

    .line 1357
    :sswitch_54c
    const-string v0, "REQUEST_NOT_FOUND"

    .line 1358
    .line 1359
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1360
    .line 1361
    .line 1362
    move-result v0

    .line 1363
    if-nez v0, :cond_556

    .line 1364
    .line 1365
    goto/16 :goto_61d

    .line 1366
    .line 1367
    :cond_556
    const p0, 0x7f0b0600

    .line 1368
    .line 1369
    .line 1370
    new-array v0, v3, [Ljava/lang/Object;

    .line 1371
    .line 1372
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1373
    .line 1374
    .line 1375
    move-result-object p0

    .line 1376
    return-object p0

    .line 1377
    :sswitch_560
    const-string v0, "CMT_HISTORY_REQUIRED"

    .line 1378
    .line 1379
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1380
    .line 1381
    .line 1382
    move-result v0

    .line 1383
    if-nez v0, :cond_56a

    .line 1384
    .line 1385
    goto/16 :goto_61d

    .line 1386
    .line 1387
    :cond_56a
    const p0, 0x7f0b05f5

    .line 1388
    .line 1389
    .line 1390
    new-array v0, v3, [Ljava/lang/Object;

    .line 1391
    .line 1392
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1393
    .line 1394
    .line 1395
    move-result-object p0

    .line 1396
    return-object p0

    .line 1397
    :sswitch_574
    const-string v0, "PAYMENT_UNAVAILABLE"

    .line 1398
    .line 1399
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1400
    .line 1401
    .line 1402
    move-result v0

    .line 1403
    if-nez v0, :cond_57e

    .line 1404
    .line 1405
    goto/16 :goto_61d

    .line 1406
    .line 1407
    :cond_57e
    const p0, 0x7f0b0604

    .line 1408
    .line 1409
    .line 1410
    new-array v0, v3, [Ljava/lang/Object;

    .line 1411
    .line 1412
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1413
    .line 1414
    .line 1415
    move-result-object p0

    .line 1416
    return-object p0

    .line 1417
    :sswitch_588
    const-string v0, "RECOVERY_DEVICE_MISMATCH"

    .line 1418
    .line 1419
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1420
    .line 1421
    .line 1422
    move-result v0

    .line 1423
    if-nez v0, :cond_5f9

    .line 1424
    .line 1425
    goto/16 :goto_61d

    .line 1426
    .line 1427
    :sswitch_592
    const-string v0, "CHALLENGE_INVALID"

    .line 1428
    .line 1429
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1430
    .line 1431
    .line 1432
    move-result v0

    .line 1433
    if-nez v0, :cond_59c

    .line 1434
    .line 1435
    goto/16 :goto_61d

    .line 1436
    .line 1437
    :cond_59c
    new-array p0, v3, [Ljava/lang/Object;

    .line 1438
    .line 1439
    invoke-static {v1, p0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1440
    .line 1441
    .line 1442
    move-result-object p0

    .line 1443
    return-object p0

    .line 1444
    :sswitch_5a3
    const-string v0, "TXID_ALREADY_USED"

    .line 1445
    .line 1446
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1447
    .line 1448
    .line 1449
    move-result v0

    .line 1450
    if-nez v0, :cond_5ad

    .line 1451
    .line 1452
    goto/16 :goto_61d

    .line 1453
    .line 1454
    :cond_5ad
    const p0, 0x7f0b0611

    .line 1455
    .line 1456
    .line 1457
    new-array v0, v3, [Ljava/lang/Object;

    .line 1458
    .line 1459
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1460
    .line 1461
    .line 1462
    move-result-object p0

    .line 1463
    return-object p0

    .line 1464
    :sswitch_5b7
    const-string v0, "VIVO_SM31_STAGE2_REQUIRED"

    .line 1465
    .line 1466
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1467
    .line 1468
    .line 1469
    move-result v0

    .line 1470
    if-nez v0, :cond_5c0

    .line 1471
    .line 1472
    goto :goto_61d

    .line 1473
    :cond_5c0
    const p0, 0x7f0b0a94

    .line 1474
    .line 1475
    .line 1476
    new-array v0, v3, [Ljava/lang/Object;

    .line 1477
    .line 1478
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1479
    .line 1480
    .line 1481
    move-result-object p0

    .line 1482
    return-object p0

    .line 1483
    :sswitch_5ca
    const-string v0, "VIVO_TARGET_OEM_CONFLICT"

    .line 1484
    .line 1485
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1486
    .line 1487
    .line 1488
    move-result v0

    .line 1489
    if-nez v0, :cond_5d3

    .line 1490
    .line 1491
    goto :goto_61d

    .line 1492
    :cond_5d3
    const p0, 0x7f0b0a98

    .line 1493
    .line 1494
    .line 1495
    new-array v0, v3, [Ljava/lang/Object;

    .line 1496
    .line 1497
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1498
    .line 1499
    .line 1500
    move-result-object p0

    .line 1501
    return-object p0

    .line 1502
    :sswitch_5dd
    const-string v0, "LICENSE_EXPIRED"

    .line 1503
    .line 1504
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1505
    .line 1506
    .line 1507
    move-result v0

    .line 1508
    if-nez v0, :cond_5e6

    .line 1509
    .line 1510
    goto :goto_61d

    .line 1511
    :cond_5e6
    const p0, 0x7f0b05ff

    .line 1512
    .line 1513
    .line 1514
    new-array v0, v3, [Ljava/lang/Object;

    .line 1515
    .line 1516
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1517
    .line 1518
    .line 1519
    move-result-object p0

    .line 1520
    return-object p0

    .line 1521
    :sswitch_5f0
    const-string v0, "RECOVERY_SESSION_CHANGED"

    .line 1522
    .line 1523
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1524
    .line 1525
    .line 1526
    move-result v0

    .line 1527
    if-nez v0, :cond_5f9

    .line 1528
    .line 1529
    goto :goto_61d

    .line 1530
    :cond_5f9
    const/high16 p0, 0x7f0b0000

    .line 1531
    .line 1532
    new-array v0, v3, [Ljava/lang/Object;

    .line 1533
    .line 1534
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1535
    .line 1536
    .line 1537
    move-result-object p0

    .line 1538
    return-object p0

    .line 1539
    :sswitch_602
    const-string v0, "VIVO_CALIBRAT_REQUIRED"

    .line 1540
    .line 1541
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1542
    .line 1543
    .line 1544
    move-result v0

    .line 1545
    if-nez v0, :cond_60b

    .line 1546
    .line 1547
    goto :goto_61d

    .line 1548
    :cond_60b
    const p0, 0x7f0b0a76

    .line 1549
    .line 1550
    .line 1551
    new-array v0, v3, [Ljava/lang/Object;

    .line 1552
    .line 1553
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1554
    .line 1555
    .line 1556
    move-result-object p0

    .line 1557
    return-object p0

    .line 1558
    :sswitch_615
    const-string v0, "SERVICE_UNAVAILABLE"

    .line 1559
    .line 1560
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1561
    .line 1562
    .line 1563
    move-result v0

    .line 1564
    if-nez v0, :cond_65c

    .line 1565
    .line 1566
    :goto_61d
    const-string v0, "RF_DIAG_"

    .line 1567
    .line 1568
    invoke-static {p0, v0, v3}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1569
    .line 1570
    .line 1571
    move-result v0

    .line 1572
    if-eqz v0, :cond_62f

    .line 1573
    .line 1574
    const p0, 0x7f0b0a8d

    .line 1575
    .line 1576
    .line 1577
    new-array v0, v3, [Ljava/lang/Object;

    .line 1578
    .line 1579
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1580
    .line 1581
    .line 1582
    move-result-object p0

    .line 1583
    return-object p0

    .line 1584
    :cond_62f
    const-string v0, "RF_PROBE_"

    .line 1585
    .line 1586
    invoke-static {p0, v0, v3}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1587
    .line 1588
    .line 1589
    move-result v0

    .line 1590
    if-eqz v0, :cond_641

    .line 1591
    .line 1592
    const p0, 0x7f0b0a90

    .line 1593
    .line 1594
    .line 1595
    new-array v0, v3, [Ljava/lang/Object;

    .line 1596
    .line 1597
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1598
    .line 1599
    .line 1600
    move-result-object p0

    .line 1601
    return-object p0

    .line 1602
    :cond_641
    const-string v0, "ATTESTATION"

    .line 1603
    .line 1604
    invoke-static {p0, v0, v3}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1605
    .line 1606
    .line 1607
    move-result v0

    .line 1608
    if-eqz v0, :cond_650

    .line 1609
    .line 1610
    new-array p0, v3, [Ljava/lang/Object;

    .line 1611
    .line 1612
    invoke-static {v2, p0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1613
    .line 1614
    .line 1615
    move-result-object p0

    .line 1616
    return-object p0

    .line 1617
    :cond_650
    const v0, 0x7f0b0613

    .line 1618
    .line 1619
    .line 1620
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 1621
    .line 1622
    .line 1623
    move-result-object p0

    .line 1624
    invoke-static {v0, p0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1625
    .line 1626
    .line 1627
    move-result-object p0

    .line 1628
    return-object p0

    .line 1629
    :cond_65c
    new-array p0, v3, [Ljava/lang/Object;

    .line 1630
    .line 1631
    invoke-static {v1, p0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1632
    .line 1633
    .line 1634
    move-result-object p0

    .line 1635
    return-object p0

    .line 1636
    nop

    .line 1637
    :sswitch_data_664
    .sparse-switch
        -0x7f831a7a -> :sswitch_615
        -0x7e0a4773 -> :sswitch_602
        -0x7b9a36df -> :sswitch_5f0
        -0x7a2fc719 -> :sswitch_5dd
        -0x76c76a4b -> :sswitch_5ca
        -0x752abbea -> :sswitch_5b7
        -0x74765afc -> :sswitch_5a3
        -0x71854225 -> :sswitch_592
        -0x6d932313 -> :sswitch_588
        -0x6d7e20a9 -> :sswitch_574
        -0x6bc7ca81 -> :sswitch_560
        -0x690266fa -> :sswitch_54c
        -0x66b3f4bd -> :sswitch_538
        -0x63e0ff7b -> :sswitch_524
        -0x57547e67 -> :sswitch_51a
        -0x4d3a8bb5 -> :sswitch_506
        -0x4aef956e -> :sswitch_4fc
        -0x4643955a -> :sswitch_4f2
        -0x44652891 -> :sswitch_4de
        -0x41e03235 -> :sswitch_4d4
        -0x41ac10ed -> :sswitch_4ca
        -0x3b804367 -> :sswitch_4b6
        -0x396bdcbe -> :sswitch_4a2
        -0x33cf070c -> :sswitch_48e
        -0x32465b2c -> :sswitch_484
        -0x29fa84e2 -> :sswitch_470
        -0x29376d0d -> :sswitch_45c
        -0x20dad0d3 -> :sswitch_448
        -0x1d321c0a -> :sswitch_43e
        -0x19ad24b2 -> :sswitch_42a
        -0x18b9ac34 -> :sswitch_420
        -0x189f6835 -> :sswitch_416
        -0x1724b62f -> :sswitch_40c
        -0x1658fbef -> :sswitch_402
        -0x151f37c8 -> :sswitch_3ee
        -0x13ce67c9 -> :sswitch_3da
        -0x1271122f -> :sswitch_3d0
        -0x102aadd5 -> :sswitch_3bf
        -0xfe2e473 -> :sswitch_3ab
        -0xed3cec3 -> :sswitch_3a1
        -0xa6bfba1 -> :sswitch_38d
        -0x925c27d -> :sswitch_379
        -0x849cc2a -> :sswitch_365
        -0x794c41e -> :sswitch_35b
        -0x47b9782 -> :sswitch_347
        -0x3fde116 -> :sswitch_33d
        -0x300e605 -> :sswitch_333
        0x101958c -> :sswitch_329
        0x5012511 -> :sswitch_31f
        0x6bdbb94 -> :sswitch_315
        0xbf791bc -> :sswitch_301
        0xd8c19b2 -> :sswitch_2ed
        0xd90428c -> :sswitch_2e3
        0xe28ca15 -> :sswitch_2d9
        0xe97f9cc -> :sswitch_2c5
        0x11897ed4 -> :sswitch_2bb
        0x15617f49 -> :sswitch_2b1
        0x156c5460 -> :sswitch_2a7
        0x16f00705 -> :sswitch_29d
        0x18b52778 -> :sswitch_293
        0x19491a0b -> :sswitch_289
        0x1994a417 -> :sswitch_275
        0x1a3cc426 -> :sswitch_261
        0x1a91205a -> :sswitch_24d
        0x2327245f -> :sswitch_239
        0x255ded1b -> :sswitch_225
        0x26f0eed7 -> :sswitch_211
        0x2b2a29f2 -> :sswitch_1fd
        0x2c5bb724 -> :sswitch_1e9
        0x2ec197d7 -> :sswitch_1d5
        0x33a1568b -> :sswitch_1cb
        0x34b6d07a -> :sswitch_1c1
        0x34e93b3c -> :sswitch_1b7
        0x374a8911 -> :sswitch_1ad
        0x395901ed -> :sswitch_1a3
        0x3a09a246 -> :sswitch_18f
        0x3d38784d -> :sswitch_185
        0x3dc5cc7f -> :sswitch_171
        0x3e45ac2b -> :sswitch_167
        0x428805d4 -> :sswitch_15d
        0x490b4832 -> :sswitch_153
        0x4a09352e -> :sswitch_149
        0x4da2dc97 -> :sswitch_135
        0x4faef80f -> :sswitch_12b
        0x509ebe0b -> :sswitch_121
        0x50b77b83 -> :sswitch_117
        0x52635874 -> :sswitch_103
        0x5408cc89 -> :sswitch_f9
        0x55ab91b1 -> :sswitch_ef
        0x55c4481a -> :sswitch_e5
        0x56f513aa -> :sswitch_db
        0x58d7ec27 -> :sswitch_c7
        0x5fb53858 -> :sswitch_b3
        0x64cac46a -> :sswitch_9f
        0x685392bf -> :sswitch_95
        0x693e8b29 -> :sswitch_8b
        0x6eae8286 -> :sswitch_81
        0x6f02341e -> :sswitch_6d
        0x6ff93326 -> :sswitch_59
        0x715c811e -> :sswitch_45
        0x73f05189 -> :sswitch_3b
        0x756977a5 -> :sswitch_31
        0x7658cee3 -> :sswitch_27
        0x76c61cd3 -> :sswitch_1d
        0x7d4e7fde -> :sswitch_13
    .end sparse-switch
.end method

.method public static parse(Lorg/json/JSONObject;)Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;
    .registers 55

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const-string v1, "amount"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    const-string v3, "source"

    .line 13
    .line 14
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    const-string v4, "paymentRegion"

    .line 19
    .line 20
    invoke-static {v4, v0}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    const-string v5, "currency"

    .line 25
    .line 26
    invoke-static {v5, v0}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    const-string v6, "VND"

    .line 31
    .line 32
    const-string v7, "USD"

    .line 33
    .line 34
    filled-new-array {v6, v7}, [Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v8

    .line 38
    invoke-static {v8}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 39
    .line 40
    .line 41
    move-result-object v8

    .line 42
    invoke-interface {v8, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v8

    .line 46
    const-string v9, "USDT"

    .line 47
    .line 48
    const-string v10, "INTL"

    .line 49
    .line 50
    if-eqz v8, :cond_34

    .line 51
    .line 52
    goto :goto_44

    .line 53
    :cond_34
    invoke-virtual {v4, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    if-nez v5, :cond_43

    .line 58
    .line 59
    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    if-eqz v5, :cond_41

    .line 64
    .line 65
    goto :goto_43

    .line 66
    :cond_41
    move-object v5, v6

    .line 67
    goto :goto_44

    .line 68
    :cond_43
    :goto_43
    move-object v5, v7

    .line 69
    :goto_44
    const-string v6, "VN"

    .line 70
    .line 71
    filled-new-array {v6, v10}, [Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v8

    .line 75
    invoke-static {v8}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 76
    .line 77
    .line 78
    move-result-object v8

    .line 79
    invoke-interface {v8, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v8

    .line 83
    if-eqz v8, :cond_55

    .line 84
    .line 85
    goto :goto_65

    .line 86
    :cond_55
    invoke-virtual {v5, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-nez v4, :cond_64

    .line 91
    .line 92
    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    if-eqz v4, :cond_62

    .line 97
    .line 98
    goto :goto_64

    .line 99
    :cond_62
    move-object v4, v6

    .line 100
    goto :goto_65

    .line 101
    :cond_64
    :goto_64
    move-object v4, v10

    .line 102
    :goto_65
    invoke-virtual {v4, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    if-nez v4, :cond_74

    .line 107
    .line 108
    invoke-virtual {v5, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    if-eqz v4, :cond_72

    .line 113
    .line 114
    goto :goto_74

    .line 115
    :cond_72
    const/4 v4, 0x0

    .line 116
    goto :goto_75

    .line 117
    :cond_74
    :goto_74
    const/4 v4, 0x1

    .line 118
    :goto_75
    const-string v7, "discountReason"

    .line 119
    .line 120
    invoke-static {v7, v0}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v7

    .line 124
    const-string v11, "prior_activation_free"

    .line 125
    .line 126
    invoke-virtual {v7, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v12

    .line 130
    if-nez v12, :cond_8f

    .line 131
    .line 132
    if-nez v4, :cond_8e

    .line 133
    .line 134
    const-string v12, "returning_device"

    .line 135
    .line 136
    invoke-virtual {v7, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v12

    .line 140
    if-eqz v12, :cond_8e

    .line 141
    .line 142
    goto :goto_8f

    .line 143
    :cond_8e
    const/4 v7, 0x0

    .line 144
    :cond_8f
    :goto_8f
    const-string v12, ""

    .line 145
    .line 146
    if-nez v7, :cond_94

    .line 147
    .line 148
    move-object v7, v12

    .line 149
    :cond_94
    if-eqz v4, :cond_9e

    .line 150
    .line 151
    invoke-virtual {v7, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v11

    .line 155
    if-nez v11, :cond_9e

    .line 156
    .line 157
    :goto_9c
    move-wide v14, v1

    .line 158
    goto :goto_a9

    .line 159
    :cond_9e
    const-string v11, "baseAmount"

    .line 160
    .line 161
    invoke-virtual {v0, v11, v1, v2}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    .line 162
    .line 163
    .line 164
    move-result-wide v14

    .line 165
    cmp-long v11, v14, v1

    .line 166
    .line 167
    if-gez v11, :cond_a9

    .line 168
    .line 169
    goto :goto_9c

    .line 170
    :cond_a9
    :goto_a9
    const-string v11, "orderId"

    .line 171
    .line 172
    invoke-virtual {v0, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v11

    .line 176
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 177
    .line 178
    .line 179
    const/16 v16, 0x0

    .line 180
    .line 181
    const-string v13, "profile"

    .line 182
    .line 183
    invoke-virtual {v0, v13}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v13

    .line 187
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 188
    .line 189
    .line 190
    const-string v9, "state"

    .line 191
    .line 192
    invoke-virtual {v0, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v8

    .line 196
    if-eqz v8, :cond_53e

    .line 197
    .line 198
    invoke-virtual {v8}, Ljava/lang/String;->hashCode()I

    .line 199
    .line 200
    .line 201
    move-result v17

    .line 202
    move/from16 v18, v4

    .line 203
    .line 204
    const-string v4, "EXPIRED"

    .line 205
    .line 206
    move-object/from16 v19, v6

    .line 207
    .line 208
    const-string v6, "PENDING"

    .line 209
    .line 210
    sparse-switch v17, :sswitch_data_548

    .line 211
    .line 212
    .line 213
    goto/16 :goto_53e

    .line 214
    .line 215
    :sswitch_d6
    move-object/from16 v17, v10

    .line 216
    .line 217
    const-string v10, "ACTIVE"

    .line 218
    .line 219
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    move-result v8

    .line 223
    if-eqz v8, :cond_53e

    .line 224
    .line 225
    sget-object v8, Lcom/xuannguyen/cmtoppo/service/Access;->Active:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 226
    .line 227
    goto :goto_112

    .line 228
    :sswitch_e3
    move-object/from16 v17, v10

    .line 229
    .line 230
    const-string v10, "REVOKED"

    .line 231
    .line 232
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v8

    .line 236
    if-eqz v8, :cond_53e

    .line 237
    .line 238
    sget-object v8, Lcom/xuannguyen/cmtoppo/service/Access;->Revoked:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 239
    .line 240
    goto :goto_112

    .line 241
    :sswitch_f0
    move-object/from16 v17, v10

    .line 242
    .line 243
    const-string v10, "COMPLETED"

    .line 244
    .line 245
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v8

    .line 249
    if-eqz v8, :cond_53e

    .line 250
    .line 251
    sget-object v8, Lcom/xuannguyen/cmtoppo/service/Access;->Completed:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 252
    .line 253
    goto :goto_112

    .line 254
    :sswitch_fd
    move-object/from16 v17, v10

    .line 255
    .line 256
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v8

    .line 260
    if-eqz v8, :cond_53e

    .line 261
    .line 262
    sget-object v8, Lcom/xuannguyen/cmtoppo/service/Access;->Pending:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 263
    .line 264
    goto :goto_112

    .line 265
    :sswitch_108
    move-object/from16 v17, v10

    .line 266
    .line 267
    invoke-virtual {v8, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    move-result v8

    .line 271
    if-eqz v8, :cond_53e

    .line 272
    .line 273
    sget-object v8, Lcom/xuannguyen/cmtoppo/service/Access;->Expired:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 274
    .line 275
    :goto_112
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 276
    .line 277
    .line 278
    const-string v10, "expiresAt"

    .line 279
    .line 280
    move-object/from16 v20, v12

    .line 281
    .line 282
    invoke-static {v10, v0}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v12

    .line 286
    move-object/from16 v21, v5

    .line 287
    .line 288
    if-eqz v18, :cond_126

    .line 289
    .line 290
    move-object/from16 v5, v20

    .line 291
    .line 292
    :goto_123
    move-object/from16 v22, v7

    .line 293
    .line 294
    goto :goto_12d

    .line 295
    :cond_126
    const-string v5, "qrUrl"

    .line 296
    .line 297
    invoke-static {v5, v0}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v5

    .line 301
    goto :goto_123

    .line 302
    :goto_12d
    const-string v7, "paymentCode"

    .line 303
    .line 304
    invoke-virtual {v0, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v7

    .line 308
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 309
    .line 310
    .line 311
    move-wide/from16 v23, v14

    .line 312
    .line 313
    invoke-virtual {v0, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v14

    .line 317
    invoke-static {v14, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    move-result v14

    .line 321
    if-nez v14, :cond_155

    .line 322
    .line 323
    invoke-virtual {v0, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v14

    .line 327
    invoke-static {v14, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 328
    .line 329
    .line 330
    move-result v14

    .line 331
    if-eqz v14, :cond_153

    .line 332
    .line 333
    invoke-virtual {v0, v10}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 334
    .line 335
    .line 336
    move-result v14

    .line 337
    if-eqz v14, :cond_153

    .line 338
    .line 339
    goto :goto_155

    .line 340
    :cond_153
    const/4 v14, 0x0

    .line 341
    goto :goto_156

    .line 342
    :cond_155
    :goto_155
    const/4 v14, 0x1

    .line 343
    :goto_156
    const-string v15, "activationPending"

    .line 344
    .line 345
    invoke-virtual {v0, v15, v14}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 346
    .line 347
    .line 348
    move-result v14

    .line 349
    const-string v15, "request"

    .line 350
    .line 351
    move/from16 v25, v14

    .line 352
    .line 353
    invoke-virtual {v0, v15}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 354
    .line 355
    .line 356
    move-result-object v14

    .line 357
    move-wide/from16 v26, v1

    .line 358
    .line 359
    const-string v1, "id"

    .line 360
    .line 361
    if-eqz v14, :cond_16f

    .line 362
    .line 363
    invoke-static {v1, v14}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object v2

    .line 367
    goto :goto_171

    .line 368
    :cond_16f
    move-object/from16 v2, v16

    .line 369
    .line 370
    :goto_171
    if-nez v2, :cond_175

    .line 371
    .line 372
    move-object/from16 v2, v20

    .line 373
    .line 374
    :cond_175
    invoke-virtual {v0, v15}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 375
    .line 376
    .line 377
    move-result-object v14

    .line 378
    if-eqz v14, :cond_180

    .line 379
    .line 380
    invoke-static {v9, v14}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v14

    .line 384
    goto :goto_182

    .line 385
    :cond_180
    move-object/from16 v14, v16

    .line 386
    .line 387
    :goto_182
    if-nez v14, :cond_187

    .line 388
    .line 389
    move-object/from16 v28, v20

    .line 390
    .line 391
    goto :goto_189

    .line 392
    :cond_187
    move-object/from16 v28, v14

    .line 393
    .line 394
    :goto_189
    invoke-virtual {v0, v15}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 395
    .line 396
    .line 397
    move-result-object v14

    .line 398
    move-object/from16 v29, v2

    .line 399
    .line 400
    if-eqz v14, :cond_198

    .line 401
    .line 402
    const-string v2, "notification"

    .line 403
    .line 404
    invoke-static {v2, v14}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v2

    .line 408
    goto :goto_19a

    .line 409
    :cond_198
    move-object/from16 v2, v16

    .line 410
    .line 411
    :goto_19a
    if-nez v2, :cond_19e

    .line 412
    .line 413
    move-object/from16 v2, v20

    .line 414
    .line 415
    :cond_19e
    invoke-virtual {v0, v15}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 416
    .line 417
    .line 418
    move-result-object v14

    .line 419
    if-eqz v14, :cond_1a9

    .line 420
    .line 421
    invoke-static {v10, v14}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v14

    .line 425
    goto :goto_1ab

    .line 426
    :cond_1a9
    move-object/from16 v14, v16

    .line 427
    .line 428
    :goto_1ab
    if-nez v14, :cond_1b0

    .line 429
    .line 430
    move-object/from16 v30, v20

    .line 431
    .line 432
    goto :goto_1b2

    .line 433
    :cond_1b0
    move-object/from16 v30, v14

    .line 434
    .line 435
    :goto_1b2
    const-string v14, "canRequest"

    .line 436
    .line 437
    move-object/from16 v31, v2

    .line 438
    .line 439
    const/4 v2, 0x1

    .line 440
    invoke-virtual {v0, v14, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 441
    .line 442
    .line 443
    move-result v14

    .line 444
    if-nez v18, :cond_1c7

    .line 445
    .line 446
    const-string v2, "canCreateQr"

    .line 447
    .line 448
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 449
    .line 450
    .line 451
    move-result v2

    .line 452
    if-eqz v2, :cond_1c7

    .line 453
    .line 454
    const/4 v2, 0x1

    .line 455
    goto :goto_1c8

    .line 456
    :cond_1c7
    const/4 v2, 0x0

    .line 457
    :goto_1c8
    move/from16 v32, v2

    .line 458
    .line 459
    if-eqz v18, :cond_1cf

    .line 460
    .line 461
    move-object/from16 v2, v20

    .line 462
    .line 463
    goto :goto_1d5

    .line 464
    :cond_1cf
    const-string v2, "qrExpiresAt"

    .line 465
    .line 466
    invoke-static {v2, v0}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 467
    .line 468
    .line 469
    move-result-object v2

    .line 470
    :goto_1d5
    move-object/from16 v33, v2

    .line 471
    .line 472
    if-eqz v18, :cond_1dc

    .line 473
    .line 474
    move-object/from16 v34, v20

    .line 475
    .line 476
    goto :goto_1e4

    .line 477
    :cond_1dc
    const-string v2, "qrImageUrl"

    .line 478
    .line 479
    invoke-static {v2, v0}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 480
    .line 481
    .line 482
    move-result-object v2

    .line 483
    move-object/from16 v34, v2

    .line 484
    .line 485
    :goto_1e4
    const-string v2, "payment"

    .line 486
    .line 487
    if-eqz v18, :cond_1ef

    .line 488
    .line 489
    move-object/from16 v36, v7

    .line 490
    .line 491
    move/from16 v35, v14

    .line 492
    .line 493
    :goto_1ec
    move-object/from16 v7, v20

    .line 494
    .line 495
    goto :goto_205

    .line 496
    :cond_1ef
    move/from16 v35, v14

    .line 497
    .line 498
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 499
    .line 500
    .line 501
    move-result-object v14

    .line 502
    move-object/from16 v36, v7

    .line 503
    .line 504
    if-eqz v14, :cond_200

    .line 505
    .line 506
    const-string v7, "bank"

    .line 507
    .line 508
    invoke-static {v7, v14}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 509
    .line 510
    .line 511
    move-result-object v7

    .line 512
    goto :goto_202

    .line 513
    :cond_200
    move-object/from16 v7, v16

    .line 514
    .line 515
    :goto_202
    if-nez v7, :cond_205

    .line 516
    .line 517
    goto :goto_1ec

    .line 518
    :cond_205
    :goto_205
    if-eqz v18, :cond_20c

    .line 519
    .line 520
    move-object/from16 v37, v7

    .line 521
    .line 522
    :goto_209
    move-object/from16 v7, v20

    .line 523
    .line 524
    goto :goto_220

    .line 525
    :cond_20c
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 526
    .line 527
    .line 528
    move-result-object v14

    .line 529
    move-object/from16 v37, v7

    .line 530
    .line 531
    if-eqz v14, :cond_21b

    .line 532
    .line 533
    const-string v7, "accountName"

    .line 534
    .line 535
    invoke-static {v7, v14}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 536
    .line 537
    .line 538
    move-result-object v7

    .line 539
    goto :goto_21d

    .line 540
    :cond_21b
    move-object/from16 v7, v16

    .line 541
    .line 542
    :goto_21d
    if-nez v7, :cond_220

    .line 543
    .line 544
    goto :goto_209

    .line 545
    :cond_220
    :goto_220
    if-eqz v18, :cond_225

    .line 546
    .line 547
    :goto_222
    move-object/from16 v2, v20

    .line 548
    .line 549
    goto :goto_237

    .line 550
    :cond_225
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 551
    .line 552
    .line 553
    move-result-object v2

    .line 554
    if-eqz v2, :cond_232

    .line 555
    .line 556
    const-string v14, "accountNumber"

    .line 557
    .line 558
    invoke-static {v14, v2}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 559
    .line 560
    .line 561
    move-result-object v2

    .line 562
    goto :goto_234

    .line 563
    :cond_232
    move-object/from16 v2, v16

    .line 564
    .line 565
    :goto_234
    if-nez v2, :cond_237

    .line 566
    .line 567
    goto :goto_222

    .line 568
    :cond_237
    :goto_237
    invoke-virtual {v0, v15}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 569
    .line 570
    .line 571
    move-result-object v14

    .line 572
    move-object/from16 v38, v2

    .line 573
    .line 574
    if-eqz v14, :cond_24e

    .line 575
    .line 576
    const-string v2, "code"

    .line 577
    .line 578
    invoke-static {v2, v14}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 579
    .line 580
    .line 581
    move-result-object v2

    .line 582
    const-string v14, "[A-HJ-NP-Z2-9]{3}"

    .line 583
    .line 584
    invoke-static {v14, v2}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 585
    .line 586
    .line 587
    move-result v14

    .line 588
    if-eqz v14, :cond_24e

    .line 589
    .line 590
    goto :goto_250

    .line 591
    :cond_24e
    move-object/from16 v2, v16

    .line 592
    .line 593
    :goto_250
    if-nez v2, :cond_254

    .line 594
    .line 595
    move-object/from16 v2, v20

    .line 596
    .line 597
    :cond_254
    invoke-virtual {v0, v15}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 598
    .line 599
    .line 600
    move-result-object v14

    .line 601
    if-eqz v14, :cond_261

    .line 602
    .line 603
    const-string v15, "codeExpiresAt"

    .line 604
    .line 605
    invoke-static {v15, v14}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 606
    .line 607
    .line 608
    move-result-object v14

    .line 609
    goto :goto_263

    .line 610
    :cond_261
    move-object/from16 v14, v16

    .line 611
    .line 612
    :goto_263
    if-nez v14, :cond_267

    .line 613
    .line 614
    move-object/from16 v14, v20

    .line 615
    .line 616
    :cond_267
    const-string v15, "deviceCode"

    .line 617
    .line 618
    invoke-static {v15, v0}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 619
    .line 620
    .line 621
    move-result-object v15

    .line 622
    move-object/from16 v39, v14

    .line 623
    .line 624
    const-string v14, "[a-f0-9]{8}"

    .line 625
    .line 626
    invoke-static {v14, v15}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 627
    .line 628
    .line 629
    move-result v14

    .line 630
    if-eqz v14, :cond_278

    .line 631
    .line 632
    goto :goto_27a

    .line 633
    :cond_278
    move-object/from16 v15, v16

    .line 634
    .line 635
    :goto_27a
    if-nez v15, :cond_27e

    .line 636
    .line 637
    move-object/from16 v15, v20

    .line 638
    .line 639
    :cond_27e
    const-string v14, "canRenew"

    .line 640
    .line 641
    invoke-virtual {v0, v14}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 642
    .line 643
    .line 644
    move-result v14

    .line 645
    move/from16 v40, v14

    .line 646
    .line 647
    const-string v14, "renewedFrom"

    .line 648
    .line 649
    invoke-static {v14, v0}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 650
    .line 651
    .line 652
    move-result-object v14

    .line 653
    move-object/from16 v41, v14

    .line 654
    .line 655
    const-string v14, "accessGrantId"

    .line 656
    .line 657
    invoke-static {v14, v0}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 658
    .line 659
    .line 660
    move-result-object v14

    .line 661
    move-object/from16 v42, v14

    .line 662
    .line 663
    const-string v14, "restoredFrom"

    .line 664
    .line 665
    invoke-static {v14, v0}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 666
    .line 667
    .line 668
    move-result-object v14

    .line 669
    move-object/from16 v43, v14

    .line 670
    .line 671
    const-string v14, "recoveryEnrolled"

    .line 672
    .line 673
    invoke-virtual {v0, v14}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 674
    .line 675
    .line 676
    move-result v14

    .line 677
    move/from16 v44, v14

    .line 678
    .line 679
    const-string v14, "ownerApprovalOnly"

    .line 680
    .line 681
    invoke-virtual {v0, v14}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 682
    .line 683
    .line 684
    move-result v14

    .line 685
    move/from16 v45, v14

    .line 686
    .line 687
    if-eqz v18, :cond_2b5

    .line 688
    .line 689
    move-object/from16 v46, v15

    .line 690
    .line 691
    :goto_2b2
    move-object/from16 v14, v20

    .line 692
    .line 693
    goto :goto_2cb

    .line 694
    :cond_2b5
    const-string v14, "ctvBotUsername"

    .line 695
    .line 696
    invoke-static {v14, v0}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 697
    .line 698
    .line 699
    move-result-object v14

    .line 700
    move-object/from16 v46, v15

    .line 701
    .line 702
    const-string v15, "[A-Za-z0-9_]{5,64}"

    .line 703
    .line 704
    invoke-static {v15, v14}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 705
    .line 706
    .line 707
    move-result v15

    .line 708
    if-eqz v15, :cond_2c6

    .line 709
    .line 710
    goto :goto_2c8

    .line 711
    :cond_2c6
    move-object/from16 v14, v16

    .line 712
    .line 713
    :goto_2c8
    if-nez v14, :cond_2cb

    .line 714
    .line 715
    goto :goto_2b2

    .line 716
    :cond_2cb
    :goto_2cb
    if-eqz v18, :cond_2d4

    .line 717
    .line 718
    move-object/from16 v48, v2

    .line 719
    .line 720
    move-object/from16 v47, v14

    .line 721
    .line 722
    :goto_2d1
    move-object/from16 v15, v20

    .line 723
    .line 724
    goto :goto_2f5

    .line 725
    :cond_2d4
    const-string v15, "ctvApproveUrl"

    .line 726
    .line 727
    invoke-static {v15, v0}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 728
    .line 729
    .line 730
    move-result-object v15

    .line 731
    move-object/from16 v47, v14

    .line 732
    .line 733
    const-string v14, "https://t.me/"

    .line 734
    .line 735
    move-object/from16 v48, v2

    .line 736
    .line 737
    const/4 v2, 0x0

    .line 738
    invoke-static {v15, v14, v2}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 739
    .line 740
    .line 741
    move-result v14

    .line 742
    if-eqz v14, :cond_2f0

    .line 743
    .line 744
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 745
    .line 746
    .line 747
    move-result v2

    .line 748
    const/16 v14, 0x8c

    .line 749
    .line 750
    if-gt v2, v14, :cond_2f0

    .line 751
    .line 752
    goto :goto_2f2

    .line 753
    :cond_2f0
    move-object/from16 v15, v16

    .line 754
    .line 755
    :goto_2f2
    if-nez v15, :cond_2f5

    .line 756
    .line 757
    goto :goto_2d1

    .line 758
    :cond_2f5
    :goto_2f5
    if-eqz v18, :cond_2fa

    .line 759
    .line 760
    move-object/from16 v2, v17

    .line 761
    .line 762
    goto :goto_2fc

    .line 763
    :cond_2fa
    move-object/from16 v2, v19

    .line 764
    .line 765
    :goto_2fc
    if-eqz v18, :cond_30b

    .line 766
    .line 767
    sget-object v14, Lcom/xuannguyen/cmtoppo/service/UsdtWallet;->SUPPORTED_NETWORKS:Ljava/util/Set;

    .line 768
    .line 769
    const-string v14, "usdtWallets"

    .line 770
    .line 771
    invoke-virtual {v0, v14}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 772
    .line 773
    .line 774
    move-result-object v14

    .line 775
    invoke-static {v14}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->parseList(Lorg/json/JSONArray;)Ljava/util/List;

    .line 776
    .line 777
    .line 778
    move-result-object v14

    .line 779
    goto :goto_30d

    .line 780
    :cond_30b
    sget-object v14, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 781
    .line 782
    :goto_30d
    if-eqz v18, :cond_480

    .line 783
    .line 784
    move-object/from16 v17, v14

    .line 785
    .line 786
    const-string v14, "usdtClaim"

    .line 787
    .line 788
    invoke-virtual {v0, v14}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 789
    .line 790
    .line 791
    move-result-object v14

    .line 792
    if-nez v14, :cond_323

    .line 793
    .line 794
    move-object/from16 v19, v2

    .line 795
    .line 796
    :goto_31b
    move-object/from16 v50, v5

    .line 797
    .line 798
    move-object/from16 v49, v7

    .line 799
    .line 800
    move-object/from16 v51, v12

    .line 801
    .line 802
    goto/16 :goto_48a

    .line 803
    .line 804
    :cond_323
    invoke-static {v1, v14}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 805
    .line 806
    .line 807
    move-result-object v1

    .line 808
    invoke-static {v1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 809
    .line 810
    .line 811
    move-result-object v1

    .line 812
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 813
    .line 814
    .line 815
    move-result-object v1

    .line 816
    invoke-static {v9, v14}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 817
    .line 818
    .line 819
    move-result-object v9

    .line 820
    invoke-static {v9}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 821
    .line 822
    .line 823
    move-result-object v9

    .line 824
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 825
    .line 826
    .line 827
    move-result-object v9

    .line 828
    move-object/from16 v19, v2

    .line 829
    .line 830
    const-string v2, "network"

    .line 831
    .line 832
    invoke-static {v2, v14}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 833
    .line 834
    .line 835
    move-result-object v2

    .line 836
    invoke-static {v2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 837
    .line 838
    .line 839
    move-result-object v2

    .line 840
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 841
    .line 842
    .line 843
    move-result-object v2

    .line 844
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 845
    .line 846
    .line 847
    move-result v20

    .line 848
    if-nez v20, :cond_352

    .line 849
    .line 850
    goto :goto_31b

    .line 851
    :cond_352
    move-object/from16 v20, v15

    .line 852
    .line 853
    const-string v15, "REJECTED"

    .line 854
    .line 855
    move-object/from16 v49, v7

    .line 856
    .line 857
    const-string v7, "SUPERSEDED"

    .line 858
    .line 859
    move-object/from16 v50, v5

    .line 860
    .line 861
    const-string v5, "APPROVED"

    .line 862
    .line 863
    filled-new-array {v6, v5, v15, v4, v7}, [Ljava/lang/String;

    .line 864
    .line 865
    .line 866
    move-result-object v4

    .line 867
    invoke-static {v4}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 868
    .line 869
    .line 870
    move-result-object v4

    .line 871
    invoke-interface {v4, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 872
    .line 873
    .line 874
    move-result v4

    .line 875
    if-eqz v4, :cond_37e

    .line 876
    .line 877
    const-string v4, "TRC20"

    .line 878
    .line 879
    const-string v5, "BEP20"

    .line 880
    .line 881
    filled-new-array {v4, v5}, [Ljava/lang/String;

    .line 882
    .line 883
    .line 884
    move-result-object v4

    .line 885
    invoke-static {v4}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 886
    .line 887
    .line 888
    move-result-object v4

    .line 889
    invoke-interface {v4, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 890
    .line 891
    .line 892
    move-result v4

    .line 893
    if-nez v4, :cond_382

    .line 894
    .line 895
    :cond_37e
    move-object/from16 v51, v12

    .line 896
    .line 897
    goto/16 :goto_47d

    .line 898
    .line 899
    :cond_382
    const-string v4, "txId"

    .line 900
    .line 901
    invoke-static {v4, v14}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 902
    .line 903
    .line 904
    move-result-object v4

    .line 905
    invoke-static {v4}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 906
    .line 907
    .line 908
    move-result-object v4

    .line 909
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 910
    .line 911
    .line 912
    move-result-object v4

    .line 913
    new-instance v5, Ljava/lang/StringBuilder;

    .line 914
    .line 915
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 916
    .line 917
    .line 918
    const/4 v6, 0x0

    .line 919
    :goto_396
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 920
    .line 921
    .line 922
    move-result v7

    .line 923
    if-ge v6, v7, :cond_3ac

    .line 924
    .line 925
    invoke-virtual {v4, v6}, Ljava/lang/String;->charAt(I)C

    .line 926
    .line 927
    .line 928
    move-result v7

    .line 929
    invoke-static {v7}, Ljava/lang/Character;->isISOControl(C)Z

    .line 930
    .line 931
    .line 932
    move-result v15

    .line 933
    if-nez v15, :cond_3a9

    .line 934
    .line 935
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/Appendable;

    .line 936
    .line 937
    .line 938
    :cond_3a9
    add-int/lit8 v6, v6, 0x1

    .line 939
    .line 940
    goto :goto_396

    .line 941
    :cond_3ac
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 942
    .line 943
    .line 944
    move-result-object v4

    .line 945
    const/16 v5, 0x80

    .line 946
    .line 947
    invoke-static {v5, v4}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    .line 948
    .line 949
    .line 950
    move-result-object v4

    .line 951
    const-string v5, "walletAddress"

    .line 952
    .line 953
    invoke-static {v5, v14}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 954
    .line 955
    .line 956
    move-result-object v5

    .line 957
    invoke-static {v5}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 958
    .line 959
    .line 960
    move-result-object v5

    .line 961
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 962
    .line 963
    .line 964
    move-result-object v5

    .line 965
    new-instance v6, Ljava/lang/StringBuilder;

    .line 966
    .line 967
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 968
    .line 969
    .line 970
    const/4 v7, 0x0

    .line 971
    :goto_3ca
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 972
    .line 973
    .line 974
    move-result v15

    .line 975
    if-ge v7, v15, :cond_3e0

    .line 976
    .line 977
    invoke-virtual {v5, v7}, Ljava/lang/String;->charAt(I)C

    .line 978
    .line 979
    .line 980
    move-result v15

    .line 981
    invoke-static {v15}, Ljava/lang/Character;->isISOControl(C)Z

    .line 982
    .line 983
    .line 984
    move-result v16

    .line 985
    if-nez v16, :cond_3dd

    .line 986
    .line 987
    invoke-virtual {v6, v15}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/Appendable;

    .line 988
    .line 989
    .line 990
    :cond_3dd
    add-int/lit8 v7, v7, 0x1

    .line 991
    .line 992
    goto :goto_3ca

    .line 993
    :cond_3e0
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 994
    .line 995
    .line 996
    move-result-object v5

    .line 997
    const/16 v6, 0x50

    .line 998
    .line 999
    invoke-static {v6, v5}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    .line 1000
    .line 1001
    .line 1002
    move-result-object v5

    .line 1003
    const-string v6, "rejectNote"

    .line 1004
    .line 1005
    invoke-static {v6, v14}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 1006
    .line 1007
    .line 1008
    move-result-object v6

    .line 1009
    new-instance v7, Ljava/lang/StringBuilder;

    .line 1010
    .line 1011
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 1012
    .line 1013
    .line 1014
    move-object/from16 v51, v12

    .line 1015
    .line 1016
    const/4 v15, 0x0

    .line 1017
    :goto_3f8
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 1018
    .line 1019
    .line 1020
    move-result v12

    .line 1021
    if-ge v15, v12, :cond_415

    .line 1022
    .line 1023
    invoke-virtual {v6, v15}, Ljava/lang/String;->charAt(I)C

    .line 1024
    .line 1025
    .line 1026
    move-result v12

    .line 1027
    invoke-static {v12}, Ljava/lang/Character;->isISOControl(C)Z

    .line 1028
    .line 1029
    .line 1030
    move-result v16

    .line 1031
    if-eqz v16, :cond_40f

    .line 1032
    .line 1033
    invoke-static {v12}, Lkotlin/TuplesKt;->isWhitespace(C)Z

    .line 1034
    .line 1035
    .line 1036
    move-result v16

    .line 1037
    if-nez v16, :cond_40f

    .line 1038
    .line 1039
    goto :goto_412

    .line 1040
    :cond_40f
    invoke-virtual {v7, v12}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/Appendable;

    .line 1041
    .line 1042
    .line 1043
    :goto_412
    add-int/lit8 v15, v15, 0x1

    .line 1044
    .line 1045
    goto :goto_3f8

    .line 1046
    :cond_415
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1047
    .line 1048
    .line 1049
    move-result-object v6

    .line 1050
    const-string v7, "\\s+"

    .line 1051
    .line 1052
    invoke-static {v7}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 1053
    .line 1054
    .line 1055
    move-result-object v7

    .line 1056
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1057
    .line 1058
    .line 1059
    const-string v12, " "

    .line 1060
    .line 1061
    invoke-virtual {v7, v6}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 1062
    .line 1063
    .line 1064
    move-result-object v6

    .line 1065
    invoke-virtual {v6, v12}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 1066
    .line 1067
    .line 1068
    move-result-object v6

    .line 1069
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1070
    .line 1071
    .line 1072
    invoke-static {v6}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1073
    .line 1074
    .line 1075
    move-result-object v6

    .line 1076
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1077
    .line 1078
    .line 1079
    move-result-object v6

    .line 1080
    const/16 v7, 0xf0

    .line 1081
    .line 1082
    invoke-static {v7, v6}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    .line 1083
    .line 1084
    .line 1085
    move-result-object v6

    .line 1086
    new-instance v7, Lcom/xuannguyen/cmtoppo/service/UsdtClaimReceipt;

    .line 1087
    .line 1088
    const-string v12, "amountUsd"

    .line 1089
    .line 1090
    move-object v15, v5

    .line 1091
    move-object/from16 v16, v6

    .line 1092
    .line 1093
    const-wide/16 v5, 0x0

    .line 1094
    .line 1095
    invoke-virtual {v14, v12, v5, v6}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    .line 1096
    .line 1097
    .line 1098
    move-result-wide v52

    .line 1099
    cmp-long v12, v52, v5

    .line 1100
    .line 1101
    if-gez v12, :cond_44f

    .line 1102
    .line 1103
    goto :goto_451

    .line 1104
    :cond_44f
    move-wide/from16 v5, v52

    .line 1105
    .line 1106
    :goto_451
    invoke-static {v10, v14}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 1107
    .line 1108
    .line 1109
    move-result-object v10

    .line 1110
    const-string v12, "decidedAt"

    .line 1111
    .line 1112
    invoke-static {v12, v14}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->optCleanString(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 1113
    .line 1114
    .line 1115
    move-result-object v12

    .line 1116
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1117
    .line 1118
    .line 1119
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1120
    .line 1121
    .line 1122
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 1123
    .line 1124
    .line 1125
    iput-object v1, v7, Lcom/xuannguyen/cmtoppo/service/UsdtClaimReceipt;->id:Ljava/lang/String;

    .line 1126
    .line 1127
    iput-object v9, v7, Lcom/xuannguyen/cmtoppo/service/UsdtClaimReceipt;->state:Ljava/lang/String;

    .line 1128
    .line 1129
    iput-object v2, v7, Lcom/xuannguyen/cmtoppo/service/UsdtClaimReceipt;->network:Ljava/lang/String;

    .line 1130
    .line 1131
    iput-object v4, v7, Lcom/xuannguyen/cmtoppo/service/UsdtClaimReceipt;->txId:Ljava/lang/String;

    .line 1132
    .line 1133
    iput-object v15, v7, Lcom/xuannguyen/cmtoppo/service/UsdtClaimReceipt;->walletAddress:Ljava/lang/String;

    .line 1134
    .line 1135
    iput-wide v5, v7, Lcom/xuannguyen/cmtoppo/service/UsdtClaimReceipt;->amountUsd:J

    .line 1136
    .line 1137
    iput-object v10, v7, Lcom/xuannguyen/cmtoppo/service/UsdtClaimReceipt;->expiresAt:Ljava/lang/String;

    .line 1138
    .line 1139
    iput-object v12, v7, Lcom/xuannguyen/cmtoppo/service/UsdtClaimReceipt;->decidedAt:Ljava/lang/String;

    .line 1140
    .line 1141
    move-object/from16 v1, v16

    .line 1142
    .line 1143
    iput-object v1, v7, Lcom/xuannguyen/cmtoppo/service/UsdtClaimReceipt;->rejectNote:Ljava/lang/String;

    .line 1144
    .line 1145
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 1146
    .line 1147
    .line 1148
    move-object/from16 v16, v7

    .line 1149
    .line 1150
    :goto_47d
    move-object/from16 v1, v16

    .line 1151
    .line 1152
    goto :goto_48d

    .line 1153
    :cond_480
    move-object/from16 v19, v2

    .line 1154
    .line 1155
    move-object/from16 v50, v5

    .line 1156
    .line 1157
    move-object/from16 v49, v7

    .line 1158
    .line 1159
    move-object/from16 v51, v12

    .line 1160
    .line 1161
    move-object/from16 v17, v14

    .line 1162
    .line 1163
    :goto_48a
    move-object/from16 v20, v15

    .line 1164
    .line 1165
    goto :goto_47d

    .line 1166
    :goto_48d
    if-eqz v18, :cond_499

    .line 1167
    .line 1168
    const-string v2, "canCreateUsdt"

    .line 1169
    .line 1170
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 1171
    .line 1172
    .line 1173
    move-result v2

    .line 1174
    if-eqz v2, :cond_499

    .line 1175
    .line 1176
    const/4 v2, 0x1

    .line 1177
    goto :goto_49a

    .line 1178
    :cond_499
    const/4 v2, 0x0

    .line 1179
    :goto_49a
    if-eqz v18, :cond_4a6

    .line 1180
    .line 1181
    const-string v4, "canSubmitUsdt"

    .line 1182
    .line 1183
    invoke-virtual {v0, v4}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 1184
    .line 1185
    .line 1186
    move-result v0

    .line 1187
    if-eqz v0, :cond_4a6

    .line 1188
    .line 1189
    const/4 v0, 0x1

    .line 1190
    goto :goto_4a7

    .line 1191
    :cond_4a6
    const/4 v0, 0x0

    .line 1192
    :goto_4a7
    new-instance v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 1193
    .line 1194
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 1195
    .line 1196
    .line 1197
    iput-object v11, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->orderId:Ljava/lang/String;

    .line 1198
    .line 1199
    iput-object v13, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->profile:Ljava/lang/String;

    .line 1200
    .line 1201
    iput-object v8, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->state:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 1202
    .line 1203
    iput-object v3, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->source:Ljava/lang/String;

    .line 1204
    .line 1205
    move-object/from16 v3, v51

    .line 1206
    .line 1207
    iput-object v3, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->expiresAt:Ljava/lang/String;

    .line 1208
    .line 1209
    move-object/from16 v5, v50

    .line 1210
    .line 1211
    iput-object v5, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->qrUrl:Ljava/lang/String;

    .line 1212
    .line 1213
    move-object/from16 v3, v36

    .line 1214
    .line 1215
    iput-object v3, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->paymentCode:Ljava/lang/String;

    .line 1216
    .line 1217
    move-wide/from16 v5, v26

    .line 1218
    .line 1219
    iput-wide v5, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->amount:J

    .line 1220
    .line 1221
    move/from16 v3, v25

    .line 1222
    .line 1223
    iput-boolean v3, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->activationPending:Z

    .line 1224
    .line 1225
    move-object/from16 v3, v29

    .line 1226
    .line 1227
    iput-object v3, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->requestId:Ljava/lang/String;

    .line 1228
    .line 1229
    move-object/from16 v14, v28

    .line 1230
    .line 1231
    iput-object v14, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->requestState:Ljava/lang/String;

    .line 1232
    .line 1233
    move-object/from16 v3, v31

    .line 1234
    .line 1235
    iput-object v3, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->requestNotification:Ljava/lang/String;

    .line 1236
    .line 1237
    move-object/from16 v14, v30

    .line 1238
    .line 1239
    iput-object v14, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->requestExpiresAt:Ljava/lang/String;

    .line 1240
    .line 1241
    move/from16 v3, v35

    .line 1242
    .line 1243
    iput-boolean v3, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->canRequest:Z

    .line 1244
    .line 1245
    move/from16 v3, v32

    .line 1246
    .line 1247
    iput-boolean v3, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->canCreateQr:Z

    .line 1248
    .line 1249
    move-object/from16 v3, v33

    .line 1250
    .line 1251
    iput-object v3, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->qrExpiresAt:Ljava/lang/String;

    .line 1252
    .line 1253
    move-object/from16 v3, v34

    .line 1254
    .line 1255
    iput-object v3, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->qrImageUrl:Ljava/lang/String;

    .line 1256
    .line 1257
    move-object/from16 v7, v37

    .line 1258
    .line 1259
    iput-object v7, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->bank:Ljava/lang/String;

    .line 1260
    .line 1261
    move-object/from16 v7, v49

    .line 1262
    .line 1263
    iput-object v7, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->accountName:Ljava/lang/String;

    .line 1264
    .line 1265
    move-object/from16 v3, v38

    .line 1266
    .line 1267
    iput-object v3, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->accountNumber:Ljava/lang/String;

    .line 1268
    .line 1269
    move-object/from16 v3, v48

    .line 1270
    .line 1271
    iput-object v3, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->requestCode:Ljava/lang/String;

    .line 1272
    .line 1273
    move-object/from16 v14, v39

    .line 1274
    .line 1275
    iput-object v14, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->requestCodeExpiresAt:Ljava/lang/String;

    .line 1276
    .line 1277
    move-object/from16 v15, v46

    .line 1278
    .line 1279
    iput-object v15, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->deviceCode:Ljava/lang/String;

    .line 1280
    .line 1281
    move/from16 v3, v40

    .line 1282
    .line 1283
    iput-boolean v3, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->canRenew:Z

    .line 1284
    .line 1285
    move-object/from16 v3, v41

    .line 1286
    .line 1287
    iput-object v3, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->renewedFrom:Ljava/lang/String;

    .line 1288
    .line 1289
    move-object/from16 v3, v42

    .line 1290
    .line 1291
    iput-object v3, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->accessGrantId:Ljava/lang/String;

    .line 1292
    .line 1293
    move-object/from16 v3, v43

    .line 1294
    .line 1295
    iput-object v3, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->restoredFrom:Ljava/lang/String;

    .line 1296
    .line 1297
    move/from16 v3, v44

    .line 1298
    .line 1299
    iput-boolean v3, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->recoveryEnrolled:Z

    .line 1300
    .line 1301
    move/from16 v3, v45

    .line 1302
    .line 1303
    iput-boolean v3, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->ownerApprovalOnly:Z

    .line 1304
    .line 1305
    move-object/from16 v14, v47

    .line 1306
    .line 1307
    iput-object v14, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->ctvBotUsername:Ljava/lang/String;

    .line 1308
    .line 1309
    move-object/from16 v15, v20

    .line 1310
    .line 1311
    iput-object v15, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->ctvApproveUrl:Ljava/lang/String;

    .line 1312
    .line 1313
    move-wide/from16 v14, v23

    .line 1314
    .line 1315
    iput-wide v14, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->baseAmount:J

    .line 1316
    .line 1317
    move-object/from16 v7, v22

    .line 1318
    .line 1319
    iput-object v7, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->discountReason:Ljava/lang/String;

    .line 1320
    .line 1321
    move-object/from16 v3, v19

    .line 1322
    .line 1323
    iput-object v3, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->paymentRegion:Ljava/lang/String;

    .line 1324
    .line 1325
    move-object/from16 v5, v21

    .line 1326
    .line 1327
    iput-object v5, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->currency:Ljava/lang/String;

    .line 1328
    .line 1329
    move-object/from16 v14, v17

    .line 1330
    .line 1331
    iput-object v14, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->usdtWallets:Ljava/util/List;

    .line 1332
    .line 1333
    iput-object v1, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->usdtClaim:Lcom/xuannguyen/cmtoppo/service/UsdtClaimReceipt;

    .line 1334
    .line 1335
    iput-boolean v2, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->canCreateUsdt:Z

    .line 1336
    .line 1337
    iput-boolean v0, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->canSubmitUsdt:Z

    .line 1338
    .line 1339
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 1340
    .line 1341
    .line 1342
    return-object v4

    .line 1343
    :cond_53e
    :goto_53e
    const v0, 0x7f0b011b

    .line 1344
    .line 1345
    .line 1346
    const/4 v2, 0x0

    .line 1347
    new-array v1, v2, [Ljava/lang/Object;

    .line 1348
    .line 1349
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->failText(I[Ljava/lang/Object;)V

    .line 1350
    .line 1351
    .line 1352
    throw v16

    .line 1353
    :sswitch_data_548
    .sparse-switch
        -0x233dccfb -> :sswitch_108
        0x21c1577 -> :sswitch_fd
        0x5279062b -> :sswitch_f0
        0x6c5e4e7e -> :sswitch_e3
        0x72c27306 -> :sswitch_d6
    .end sparse-switch
.end method

.method public static proofData(Lorg/json/JSONObject;)Ljava/lang/String;
    .registers 7

    .line 1
    const-string v0, "action"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lorg/json/JSONArray;

    .line 8
    .line 9
    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v0}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-string v2, "challengeId"

    .line 17
    .line 18
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v2, "challenge"

    .line 27
    .line 28
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const-string v2, "profile"

    .line 37
    .line 38
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const-string v2, "deviceHash"

    .line 47
    .line 48
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    const-string v2, "sessionId"

    .line 57
    .line 58
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    const-string v2, "sessionHash"

    .line 67
    .line 68
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    const-string v2, "orderId"

    .line 77
    .line 78
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    const-string v2, "key"

    .line 87
    .line 88
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    sget-object v3, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 96
    .line 97
    invoke-virtual {v2, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    const-string v2, "recoverySecret"

    .line 113
    .line 114
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 126
    .line 127
    .line 128
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    const-string v2, "phase"

    .line 137
    .line 138
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    const-string v2, "tokenId"

    .line 147
    .line 148
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    const-string v2, "profileHash"

    .line 157
    .line 158
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 159
    .line 160
    .line 161
    move-result v4

    .line 162
    if-eqz v4, :cond_aa

    .line 163
    .line 164
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 169
    .line 170
    .line 171
    :cond_aa
    const-string v2, "usdt-submit"

    .line 172
    .line 173
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v2

    .line 177
    const-string v4, "deviceInfo"

    .line 178
    .line 179
    if-eqz v2, :cond_f0

    .line 180
    .line 181
    const-string v2, "network"

    .line 182
    .line 183
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 188
    .line 189
    .line 190
    const-string v2, "txId"

    .line 191
    .line 192
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 197
    .line 198
    .line 199
    invoke-virtual {v2, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 204
    .line 205
    .line 206
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 211
    .line 212
    .line 213
    invoke-virtual {p0, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 214
    .line 215
    .line 216
    move-result v2

    .line 217
    if-eqz v2, :cond_125

    .line 218
    .line 219
    invoke-virtual {p0, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 224
    .line 225
    .line 226
    invoke-virtual {v2, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 231
    .line 232
    .line 233
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v2

    .line 237
    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 238
    .line 239
    .line 240
    goto :goto_125

    .line 241
    :cond_f0
    const-string v2, "request"

    .line 242
    .line 243
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    move-result v2

    .line 247
    if-nez v2, :cond_110

    .line 248
    .line 249
    const-string v2, "create"

    .line 250
    .line 251
    const-string v5, "usdt-create"

    .line 252
    .line 253
    filled-new-array {v2, v5}, [Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v2

    .line 257
    invoke-static {v2}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 258
    .line 259
    .line 260
    move-result-object v2

    .line 261
    invoke-interface {v2, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v2

    .line 265
    if-eqz v2, :cond_125

    .line 266
    .line 267
    invoke-virtual {p0, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 268
    .line 269
    .line 270
    move-result v2

    .line 271
    if-eqz v2, :cond_125

    .line 272
    .line 273
    :cond_110
    invoke-virtual {p0, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v2

    .line 277
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 278
    .line 279
    .line 280
    invoke-virtual {v2, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 281
    .line 282
    .line 283
    move-result-object v2

    .line 284
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 285
    .line 286
    .line 287
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v2

    .line 291
    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 292
    .line 293
    .line 294
    :cond_125
    :goto_125
    const-string v2, "accessProtocol"

    .line 295
    .line 296
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 297
    .line 298
    .line 299
    move-result v4

    .line 300
    if-eqz v4, :cond_14c

    .line 301
    .line 302
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 303
    .line 304
    .line 305
    move-result v2

    .line 306
    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->put(I)Lorg/json/JSONArray;

    .line 307
    .line 308
    .line 309
    move-result-object v2

    .line 310
    const-string v4, "recovery"

    .line 311
    .line 312
    invoke-virtual {p0, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v4

    .line 316
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 317
    .line 318
    .line 319
    invoke-virtual {v4, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 320
    .line 321
    .line 322
    move-result-object v4

    .line 323
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 324
    .line 325
    .line 326
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v4

    .line 330
    invoke-virtual {v2, v4}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 331
    .line 332
    .line 333
    :cond_14c
    const-string v2, "channel"

    .line 334
    .line 335
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 336
    .line 337
    .line 338
    move-result v4

    .line 339
    if-eqz v4, :cond_15b

    .line 340
    .line 341
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v2

    .line 345
    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 346
    .line 347
    .line 348
    :cond_15b
    const-string v2, "keep-identity"

    .line 349
    .line 350
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 351
    .line 352
    .line 353
    move-result v0

    .line 354
    if-eqz v0, :cond_184

    .line 355
    .line 356
    const-string v0, "contractHash"

    .line 357
    .line 358
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    invoke-virtual {v1, v0}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 363
    .line 364
    .line 365
    move-result-object v0

    .line 366
    const-string v2, "identityEvidence"

    .line 367
    .line 368
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object v2

    .line 372
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 373
    .line 374
    .line 375
    invoke-virtual {v2, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 376
    .line 377
    .line 378
    move-result-object v2

    .line 379
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 380
    .line 381
    .line 382
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object v2

    .line 386
    invoke-virtual {v0, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 387
    .line 388
    .line 389
    :cond_184
    const-string v0, "labAdmission"

    .line 390
    .line 391
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 392
    .line 393
    .line 394
    move-result v2

    .line 395
    if-eqz v2, :cond_1a1

    .line 396
    .line 397
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 402
    .line 403
    .line 404
    invoke-virtual {v0, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 409
    .line 410
    .line 411
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v0

    .line 415
    invoke-virtual {v1, v0}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 416
    .line 417
    .line 418
    :cond_1a1
    const-string v0, "installCommit"

    .line 419
    .line 420
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 421
    .line 422
    .line 423
    move-result v2

    .line 424
    if-eqz v2, :cond_1be

    .line 425
    .line 426
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v0

    .line 430
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 431
    .line 432
    .line 433
    invoke-virtual {v0, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 434
    .line 435
    .line 436
    move-result-object v0

    .line 437
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 438
    .line 439
    .line 440
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v0

    .line 444
    invoke-virtual {v1, v0}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 445
    .line 446
    .line 447
    :cond_1be
    const-string v0, "rootHash"

    .line 448
    .line 449
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 450
    .line 451
    .line 452
    move-result v2

    .line 453
    if-eqz v2, :cond_1cd

    .line 454
    .line 455
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object p0

    .line 459
    invoke-virtual {v1, p0}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 460
    .line 461
    .line 462
    :cond_1cd
    invoke-virtual {v1}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 463
    .line 464
    .line 465
    move-result-object p0

    .line 466
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 467
    .line 468
    .line 469
    return-object p0
.end method

.method public static read(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;
    .registers 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    :try_start_3
    new-instance v0, Lorg/json/JSONObject;

    .line 5
    .line 6
    new-instance v1, Ljava/io/File;

    .line 7
    .line 8
    const-string v2, "service.json"

    .line 9
    .line 10
    invoke-direct {v1, p0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget-object p0, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 14
    .line 15
    invoke-static {v1, p0}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-direct {v0, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->parse(Lorg/json/JSONObject;)Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 23
    .line 24
    .line 25
    move-result-object p0
    :try_end_19
    .catchall {:try_start_3 .. :try_end_19} :catchall_1a

    .line 26
    goto :goto_1f

    .line 27
    :catchall_1a
    move-exception p0

    .line 28
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    :goto_1f
    instance-of v0, p0, Lkotlin/Result$Failure;

    .line 33
    .line 34
    if-eqz v0, :cond_24

    .line 35
    .line 36
    const/4 p0, 0x0

    .line 37
    :cond_24
    check-cast p0, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 38
    .line 39
    return-object p0
.end method

.method public static refreshExpiry$default(Ljava/io/File;I)Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;
    .registers 9

    .line 1
    and-int/lit8 p1, p1, 0x2

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const/4 v1, 0x0

    .line 5
    if-eqz p1, :cond_8

    .line 6
    .line 7
    move p1, v1

    .line 8
    goto :goto_9

    .line 9
    :cond_8
    move p1, v0

    .line 10
    :goto_9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 11
    .line 12
    .line 13
    move-result-wide v2

    .line 14
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->read(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    if-nez v4, :cond_15

    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    return-object p0

    .line 22
    :cond_15
    :try_start_15
    iget-object v5, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->expiresAt:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static {v5}, Ljava/time/Instant;->parse(Ljava/lang/CharSequence;)Ljava/time/Instant;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    invoke-virtual {v5}, Ljava/time/Instant;->toEpochMilli()J

    .line 29
    .line 30
    .line 31
    move-result-wide v5

    .line 32
    cmp-long v2, v5, v2

    .line 33
    .line 34
    if-gtz v2, :cond_25

    .line 35
    .line 36
    move v2, v0

    .line 37
    goto :goto_26

    .line 38
    :cond_25
    move v2, v1

    .line 39
    :goto_26
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 40
    .line 41
    .line 42
    move-result-object v2
    :try_end_2a
    .catchall {:try_start_15 .. :try_end_2a} :catchall_2b

    .line 43
    goto :goto_30

    .line 44
    :catchall_2b
    move-exception v2

    .line 45
    invoke-static {v2}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    :goto_30
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 50
    .line 51
    instance-of v5, v2, Lkotlin/Result$Failure;

    .line 52
    .line 53
    if-eqz v5, :cond_37

    .line 54
    .line 55
    move-object v2, v3

    .line 56
    :cond_37
    check-cast v2, Ljava/lang/Boolean;

    .line 57
    .line 58
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    iget-object v3, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->state:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 63
    .line 64
    sget-object v5, Lcom/xuannguyen/cmtoppo/service/Access;->Active:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 65
    .line 66
    if-ne v3, v5, :cond_9b

    .line 67
    .line 68
    if-nez p1, :cond_48

    .line 69
    .line 70
    if-nez v2, :cond_48

    .line 71
    .line 72
    goto :goto_9b

    .line 73
    :cond_48
    new-instance p1, Lorg/json/JSONObject;

    .line 74
    .line 75
    new-instance v2, Ljava/io/File;

    .line 76
    .line 77
    const-string v3, "service.json"

    .line 78
    .line 79
    invoke-direct {v2, p0, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    sget-object v3, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 83
    .line 84
    invoke-static {v2, v3}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-direct {p1, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    const-string v2, "state"

    .line 92
    .line 93
    const-string v3, "EXPIRED"

    .line 94
    .line 95
    invoke-virtual {p1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    const-string v2, "activationPending"

    .line 100
    .line 101
    invoke-virtual {p1, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    const-string v1, "canRenew"

    .line 106
    .line 107
    invoke-virtual {p1, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    const-string v1, "canRequest"

    .line 112
    .line 113
    invoke-virtual {p1, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {v4}, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->isIntl()Z

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-eqz v1, :cond_91

    .line 122
    .line 123
    iget-boolean v1, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->ownerApprovalOnly:Z

    .line 124
    .line 125
    if-nez v1, :cond_91

    .line 126
    .line 127
    iget-object v1, v4, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->usdtWallets:Ljava/util/List;

    .line 128
    .line 129
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    if-nez v1, :cond_91

    .line 134
    .line 135
    const-string v1, "canCreateUsdt"

    .line 136
    .line 137
    invoke-virtual {p1, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    const-string v2, "canSubmitUsdt"

    .line 142
    .line 143
    invoke-virtual {v1, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 144
    .line 145
    .line 146
    :cond_91
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 147
    .line 148
    .line 149
    invoke-static {p0, p1}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->save(Ljava/io/File;Lorg/json/JSONObject;)V

    .line 150
    .line 151
    .line 152
    invoke-static {p1}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->parse(Lorg/json/JSONObject;)Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    :cond_9b
    :goto_9b
    return-object v4
.end method

.method public static save(Ljava/io/File;Lorg/json/JSONObject;)V
    .registers 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 5
    .line 6
    new-instance v0, Ljava/io/File;

    .line 7
    .line 8
    const-string v1, "service.json"

    .line 9
    .line 10
    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0, p1}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Lorg/json/JSONObject;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public deployWithReconnect$app(Lcom/xuannguyen/cmtoppo/core/IShellBridge;Lkotlin/jvm/functions/Function1;Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda18;Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda9;Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda10;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/io/Serializable;
    .registers 11

    .line 1
    instance-of v0, p6, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion$deployWithReconnect$1;

    .line 2
    .line 3
    if-eqz v0, :cond_13

    .line 4
    .line 5
    move-object v0, p6

    .line 6
    check-cast v0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion$deployWithReconnect$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion$deployWithReconnect$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_13

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion$deployWithReconnect$1;->label:I

    .line 18
    .line 19
    goto :goto_18

    .line 20
    :cond_13
    new-instance v0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion$deployWithReconnect$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p6}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion$deployWithReconnect$1;-><init>(Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 23
    .line 24
    .line 25
    :goto_18
    iget-object p0, v0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion$deployWithReconnect$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p6, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 28
    .line 29
    iget v1, v0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion$deployWithReconnect$1;->label:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_32

    .line 33
    .line 34
    if-ne v1, v2, :cond_2b

    .line 35
    .line 36
    iget-object p5, v0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion$deployWithReconnect$1;->L$4:Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda10;

    .line 37
    .line 38
    iget-object p3, v0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion$deployWithReconnect$1;->L$2:Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda18;

    .line 39
    .line 40
    invoke-static {p0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_52

    .line 44
    :cond_2b
    const-string p0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const/4 p0, 0x0

    .line 50
    return-object p0

    .line 51
    :cond_32
    invoke-static {p0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    :try_start_35
    invoke-virtual {p5, p1}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda10;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    new-instance v1, Lkotlin/Pair;

    .line 59
    .line 60
    invoke-direct {v1, p1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_3e
    .catch Landroid/os/DeadObjectException; {:try_start_35 .. :try_end_3e} :catch_3f

    .line 61
    .line 62
    .line 63
    return-object v1

    .line 64
    :catch_3f
    move-exception p0

    .line 65
    if-eqz p2, :cond_61

    .line 66
    .line 67
    invoke-virtual {p4}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda9;->invoke()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    iput-object p3, v0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion$deployWithReconnect$1;->L$2:Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda18;

    .line 71
    .line 72
    iput-object p5, v0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion$deployWithReconnect$1;->L$4:Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda10;

    .line 73
    .line 74
    iput v2, v0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion$deployWithReconnect$1;->label:I

    .line 75
    .line 76
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    if-ne p0, p6, :cond_52

    .line 81
    .line 82
    return-object p6

    .line 83
    :cond_52
    :goto_52
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 84
    .line 85
    invoke-interface {p3, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    invoke-interface {p5, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    new-instance p2, Lkotlin/Pair;

    .line 93
    .line 94
    invoke-direct {p2, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    return-object p2

    .line 98
    :cond_61
    throw p0
.end method

###### Class com.xuannguyen.cmtoppo.service.ServiceClient.AnonymousClass1 (com.xuannguyen.cmtoppo.service.ServiceClient$deploy$1)
.class public final Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public L$0:Ljava/io/File;

.field public L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

.field public L$24:[B

.field public L$3:Ljava/lang/String;

.field public L$32:[B

.field public L$33:[B

.field public L$35:Ljava/io/File;

.field public L$36:Ljava/io/File;

.field public L$4:Ljava/lang/String;

.field public L$5:Lkotlin/coroutines/jvm/internal/SuspendLambda;

.field public L$8:Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda12;

.field public label:I

.field public synthetic result:Ljava/lang/Object;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/service/ServiceClient;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/service/ServiceClient;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->this$0:Lcom/xuannguyen/cmtoppo/service/ServiceClient;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 10

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->label:I

    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$deploy$1;->this$0:Lcom/xuannguyen/cmtoppo/service/ServiceClient;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    move-object v7, p0

    .line 19
    invoke-virtual/range {v0 .. v7}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->deploy(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/core/IShellBridge;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.service.ServiceClient.C01011 (com.xuannguyen.cmtoppo.service.ServiceClient$finishCleanup$1)
.class public final Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public L$0:Ljava/io/File;

.field public L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

.field public L$2:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

.field public L$3:Lcom/xuannguyen/cmtoppo/core/SessionReceipt;

.field public L$4:Ljava/io/File;

.field public L$5:Ljava/lang/String;

.field public L$6:Ljava/io/File;

.field public label:I

.field public synthetic result:Ljava/lang/Object;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/service/ServiceClient;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/service/ServiceClient;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;->this$0:Lcom/xuannguyen/cmtoppo/service/ServiceClient;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;->label:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$finishCleanup$1;->this$0:Lcom/xuannguyen/cmtoppo/service/ServiceClient;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, v0, v0, p0}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->finishCleanup(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/core/IShellBridge;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
