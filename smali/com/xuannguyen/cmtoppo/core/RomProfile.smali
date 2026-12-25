###### Class com.xuannguyen.cmtoppo.core.RomProfile (com.xuannguyen.cmtoppo.core.RomProfile)
.class public final Lcom/xuannguyen/cmtoppo/core/RomProfile;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# static fields
.field public static final NEVER_WRITE:Ljava/util/Set;

.field public static final ULTRA_KEEP_PARENTS:Ljava/util/Map;

.field public static final X9_SIM2:Ljava/util/Map;


# instance fields
.field public final archiveFiles:Ljava/util/List;

.field public final archiveManifest:[B

.field public final artPolicy:Lorg/json/JSONObject;

.field public final artTrial:Z

.field public final assetDirectory:Ljava/lang/String;

.field public final cloneUserPolicy:Lorg/json/JSONObject;

.field public final completionPolicy:Ljava/lang/String;

.field public final copiesDevice:Z

.field public final cowBudget:J

.field public final declaredPrebootDisplaySync:Z

.field public final deliveryFormat:Ljava/lang/String;

.field public final deviceId:Ljava/lang/String;

.field public final dormantSecondaryTrial:Lorg/json/JSONObject;

.field public final effectiveContract:Ljava/lang/String;

.field public final effectiveContractHash:Ljava/lang/String;

.field public final excludedImages:Ljava/util/Set;

.field public final executorProtocol:I

.field public final flow:Ljava/lang/String;

.field public final hash:Ljava/lang/String;

.field public final id:Ljava/lang/String;

.field public final images:Ljava/util/List;

.field public final isHistorical:Z

.field public final isLiteProfile:Z

.field public final json:Lorg/json/JSONObject;

.field public final keepDataEngine:Ljava/lang/String;

.field public final keepLayout:Z

.field public final keepOptionalSourceOki:Z

.field public final legacyOtaRestoreDevices:Ljava/util/Set;

.field public final managesTargetPreloader:Z

.field public final manualRoot:Z

.field public final oem:Ljava/lang/String;

.field public final optionalWipe:Z

.field public final packageRetentionPolicy:Ljava/lang/String;

.field public final preparationOnly:Z

.field public final preparesArt:Z

.field public final raw:[B

.field public final recoveryPolicy:Lorg/json/JSONObject;

.field public final releaseStatus:Ljava/lang/String;

.field public final replacementAssets:Ljava/util/Map;

.field public final replacements:Ljava/util/Map;

.field public final rescueImages:Ljava/util/List;

.field public final rescueSetupAsset:Ljava/lang/String;

.field public final rescueSetupHash:Ljava/lang/String;

.field public final rescueSetupManifest:[B

.field public final reserve:J

.field public final resizeTargetBytes:Ljava/lang/Long;

.field public final resizeTargetGroupBytes:Ljava/lang/Long;

.field public final rootHash:Ljava/lang/String;

.field public final rootLabel:Ljava/lang/String;

.field public final runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

.field public final runtimeReady:Z

.field public final runtimeRevision:I

.field public final schema:I

.field public final simLockPostbootHashes:Ljava/util/Map;

.field public final simManifest:[B

.field public final sourceCompatibility:Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;

.field public final sourceFingerprint:Ljava/lang/String;

.field public final sourceKernel:Ljava/lang/String;

.field public final sourceNames:Ljava/util/List;

.field public final sourceSizes:Ljava/util/List;

.field public final sourceVersion:Ljava/lang/String;

.field public final systemSpacePolicy:Ljava/lang/String;

.field public final targetFingerprint:Ljava/lang/String;

.field public final targetVersion:Ljava/lang/String;

.field public final totalBytes:J

.field public final ueExtraOtaRestoreDevices:Ljava/util/Set;

.field public final ueLite:Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;

.field public final ueSourceCompatibility$delegate:Lkotlin/SynchronizedLazyImpl;

.field public final userspaceCow:Z

.field public final wipeData:Z


# direct methods
.method static constructor <clinit>()V
    .registers 13

    .line 1
    new-instance v0, Lkotlin/Pair;

    .line 2
    .line 3
    const-string v1, "v2_x9u_cn16_glo17_keep"

    .line 4
    .line 5
    const-string v2, "v2_x9u_cn16_glo17_ota"

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lkotlin/Pair;

    .line 11
    .line 12
    const-string v2, "v2_x9u_cn17_glo17_keep"

    .line 13
    .line 14
    const-string v3, "v2_x9u_cn17_glo17_ota"

    .line 15
    .line 16
    invoke-direct {v1, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    new-instance v2, Lkotlin/Pair;

    .line 20
    .line 21
    const-string v3, "v2_x9u_glo16_glo17_keep"

    .line 22
    .line 23
    const-string v4, "v2_x9u_glo16_glo17_ota"

    .line 24
    .line 25
    invoke-direct {v2, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    new-instance v3, Lkotlin/Pair;

    .line 29
    .line 30
    const-string v4, "v2_x9u_glo600_glo17_keep"

    .line 31
    .line 32
    const-string v5, "v2_x9u_glo600_glo17_ota"

    .line 33
    .line 34
    invoke-direct {v3, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    new-instance v4, Lkotlin/Pair;

    .line 38
    .line 39
    const-string v5, "v2_x9u_glo17_glo17_keep"

    .line 40
    .line 41
    const-string v6, "v2_x9u_glo17_glo17_ota"

    .line 42
    .line 43
    invoke-direct {v4, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    new-instance v5, Lkotlin/Pair;

    .line 47
    .line 48
    const-string v6, "v2_x9u_glo16_cn17_keep"

    .line 49
    .line 50
    const-string v7, "v2_x9u_glo16_cn17"

    .line 51
    .line 52
    invoke-direct {v5, v6, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    new-instance v6, Lkotlin/Pair;

    .line 56
    .line 57
    const-string v7, "v2_x9u_glo600_cn17_keep"

    .line 58
    .line 59
    const-string v8, "v2_x9u_glo600_cn17"

    .line 60
    .line 61
    invoke-direct {v6, v7, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    new-instance v7, Lkotlin/Pair;

    .line 65
    .line 66
    const-string v8, "v2_x9u_glo17_cn17_keep"

    .line 67
    .line 68
    const-string v9, "v2_x9u_glo17_cn17"

    .line 69
    .line 70
    invoke-direct {v7, v8, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    new-instance v8, Lkotlin/Pair;

    .line 74
    .line 75
    const-string v9, "v2_x9u_glo16_full17_keep"

    .line 76
    .line 77
    const-string v10, "v2_x9u_sim_glo17"

    .line 78
    .line 79
    invoke-direct {v8, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    new-instance v9, Lkotlin/Pair;

    .line 83
    .line 84
    const-string v10, "v2_x9u_glo600_full17_keep"

    .line 85
    .line 86
    const-string v11, "v2_x9u_glo600_sim_glo17"

    .line 87
    .line 88
    invoke-direct {v9, v10, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    new-instance v10, Lkotlin/Pair;

    .line 92
    .line 93
    const-string v11, "v2_x9u_glo17_full17_keep"

    .line 94
    .line 95
    const-string v12, "v2_x9u_glo17_sim_fix"

    .line 96
    .line 97
    invoke-direct {v10, v11, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    filled-new-array/range {v0 .. v10}, [Lkotlin/Pair;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-static {v0}, Lkotlin/collections/MapsKt__MapsKt;->mapOf([Lkotlin/Pair;)Ljava/util/Map;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->ULTRA_KEEP_PARENTS:Ljava/util/Map;

    .line 109
    .line 110
    new-instance v0, Lkotlin/Pair;

    .line 111
    .line 112
    const-string v1, "mcf_ota"

    .line 113
    .line 114
    const-string v2, "e2ddae765fa79fb0b8bb8560b59afc12a571894bb603976a1746274ba2dce42c"

    .line 115
    .line 116
    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    new-instance v1, Lkotlin/Pair;

    .line 120
    .line 121
    const-string v2, "modem"

    .line 122
    .line 123
    const-string v3, "b534baa56b78c76cd55f12544672211a61ee39d7245ad2c563fc1aedd309c13b"

    .line 124
    .line 125
    invoke-direct {v1, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    new-instance v2, Lkotlin/Pair;

    .line 129
    .line 130
    const-string v3, "lk"

    .line 131
    .line 132
    const-string v4, "37b41ed1c6d32273d92ce5a9167a785332a320f59d35cef15e8ffd63d80fafb1"

    .line 133
    .line 134
    invoke-direct {v2, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    filled-new-array {v0, v1, v2}, [Lkotlin/Pair;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-static {v0}, Lkotlin/collections/MapsKt__MapsKt;->mapOf([Lkotlin/Pair;)Ljava/util/Map;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->X9_SIM2:Ljava/util/Map;

    .line 146
    .line 147
    const-string v9, "nvcfg"

    .line 148
    .line 149
    const-string v10, "persist"

    .line 150
    .line 151
    const-string v1, "preloader_raw"

    .line 152
    .line 153
    const-string v2, "rot_boot_fmc"

    .line 154
    .line 155
    const-string v3, "rot_boot_fw"

    .line 156
    .line 157
    const-string v4, "oplusstanvbk"

    .line 158
    .line 159
    const-string v5, "protect1"

    .line 160
    .line 161
    const-string v6, "protect2"

    .line 162
    .line 163
    const-string v7, "nvram"

    .line 164
    .line 165
    const-string v8, "nvdata"

    .line 166
    .line 167
    filled-new-array/range {v1 .. v10}, [Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->NEVER_WRITE:Ljava/util/Set;

    .line 176
    .line 177
    return-void
.end method

.method public constructor <init>([BLjava/lang/String;Lcom/xuannguyen/cmtoppo/core/RuntimePackage;Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;Ljava/lang/String;)V
    .registers 64

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p4

    move-object/from16 v3, p5

    .line 1
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->raw:[B

    move-object/from16 v4, p3

    .line 3
    iput-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 4
    iput-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->ueLite:Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz p2, :cond_19

    move v6, v4

    goto :goto_1a

    :cond_19
    move v6, v5

    .line 5
    :goto_1a
    iput-boolean v6, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isHistorical:Z

    .line 6
    new-instance v6, Lorg/json/JSONObject;

    new-instance v7, Ljava/lang/String;

    sget-object v8, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v7, v1, v8}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    invoke-direct {v6, v7}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    iput-object v6, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    if-eqz v2, :cond_36

    .line 7
    const-string v2, "liteProfile"

    invoke-virtual {v6, v2, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_36

    move v2, v4

    goto :goto_37

    :cond_36
    move v2, v5

    :goto_37
    iput-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isLiteProfile:Z

    .line 8
    const-string v7, "Required value was null."

    const/4 v9, 0x0

    const-string v10, "Failed requirement."

    if-eqz v2, :cond_54

    if-eqz v3, :cond_50

    .line 9
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->PROFILE_HEX64_REGEX:Lkotlin/text/Regex;

    .line 10
    invoke-virtual {v1, v3}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_4c

    move-object v1, v3

    goto :goto_58

    :cond_4c
    invoke-static {v10}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw v9

    :cond_50
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw v9

    :cond_54
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    move-result-object v1

    :goto_58
    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 11
    const-string v3, "schemaVersion"

    invoke-virtual {v6, v3}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v3

    iput v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->schema:I

    .line 12
    const-string v3, "keepDataEngine"

    invoke-virtual {v6, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    iput-object v11, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->keepDataEngine:Ljava/lang/String;

    const/4 v11, 0x4

    .line 13
    const-string v12, "schema"

    const-string v13, "artPreparation"

    const/4 v14, 0x2

    if-eqz v2, :cond_77

    move-object/from16 p3, v9

    :cond_74
    move-object/from16 v15, p3

    goto :goto_8f

    :cond_77
    invoke-virtual {v6, v13}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v15

    move-object/from16 p3, v9

    if-eqz v15, :cond_74

    invoke-virtual {v15, v12}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    move-result v9

    if-gt v14, v9, :cond_88

    if-ge v9, v11, :cond_88

    goto :goto_8a

    :cond_88
    move-object/from16 v15, p3

    :goto_8a
    if-eqz v15, :cond_74

    invoke-static {v15}, Lcom/xuannguyen/cmtoppo/core/ArtPolicy;->validate(Lorg/json/JSONObject;)V

    :goto_8f
    iput-object v15, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->artPolicy:Lorg/json/JSONObject;

    .line 14
    const-string v9, "oem"

    invoke-virtual {v6, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v15

    const-string v11, "device"

    if-eqz v15, :cond_b2

    invoke-virtual {v6, v11}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v9

    if-eqz v9, :cond_ac

    const-string v15, "oem"

    invoke-virtual {v9, v15}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    goto :goto_ae

    :cond_ac
    move-object/from16 v9, p3

    :goto_ae
    if-nez v9, :cond_b2

    const-string v9, ""

    :cond_b2
    invoke-static {v9}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v15

    if-eqz v15, :cond_ba

    const-string v9, "oplus"

    :cond_ba
    iput-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->oem:Ljava/lang/String;

    .line 15
    const-string v9, "deliveryFormat"

    const-string v15, "extracted_payload"

    invoke-virtual {v6, v9, v15}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v15

    if-eqz v15, :cond_cc

    const-string v9, "extracted_payload"

    :cond_cc
    iput-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deliveryFormat:Ljava/lang/String;

    .line 16
    const-string v9, "recoveryPolicy"

    invoke-virtual {v6, v9}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v9

    iput-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->recoveryPolicy:Lorg/json/JSONObject;

    .line 17
    const-string v9, "completionPolicy"

    const-string v15, "postboot_accepted"

    invoke-virtual {v6, v9, v15}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    iput-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->completionPolicy:Ljava/lang/String;

    .line 18
    const-string v9, "artTrial"

    invoke-virtual {v6, v9}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    move-result v9

    iput-boolean v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->artTrial:Z

    .line 19
    invoke-virtual {v6, v13}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v9

    if-nez v9, :cond_fb

    if-eqz v2, :cond_f9

    const-string v9, "litePreparesArt"

    invoke-virtual {v6, v9, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v9

    if-eqz v9, :cond_f9

    goto :goto_fb

    :cond_f9
    move v9, v5

    goto :goto_fc

    :cond_fb
    :goto_fb
    move v9, v4

    :goto_fc
    iput-boolean v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->preparesArt:Z

    .line 20
    const-string v9, "executorProtocol"

    invoke-virtual {v6, v9, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v9

    iput v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->executorProtocol:I

    .line 21
    const-string v15, "effectiveContract"

    invoke-virtual {v6, v15}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    iput-object v15, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContract:Ljava/lang/String;

    .line 22
    const-string v5, "effectiveContractSha256"

    invoke-virtual {v6, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContractHash:Ljava/lang/String;

    .line 23
    const-string v5, "keepUserPolicy"

    invoke-virtual {v6, v5}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v5

    iput-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->cloneUserPolicy:Lorg/json/JSONObject;

    .line 24
    const-string v14, "packageRetentionPolicy"

    const-string v4, "all_private_v1"

    invoke-virtual {v6, v14, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    iput-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->packageRetentionPolicy:Ljava/lang/String;

    .line 25
    const-string v4, "displayCachePolicy"

    invoke-virtual {v6, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    move-object/from16 p5, v1

    const-string v1, "before_reboot_v1"

    invoke-static {v14, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    iput-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->declaredPrebootDisplaySync:Z

    if-eqz v5, :cond_149

    .line 26
    const-string v1, "initializedSystemSpace"

    invoke-virtual {v5, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_149

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v14

    if-lez v14, :cond_149

    goto :goto_14b

    :cond_149
    move-object/from16 v1, p3

    :goto_14b
    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->systemSpacePolicy:Ljava/lang/String;

    if-eqz v5, :cond_156

    .line 27
    const-string v1, "dormantSecondaryTrial"

    invoke-virtual {v5, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    goto :goto_158

    :cond_156
    move-object/from16 v1, p3

    :goto_158
    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->dormantSecondaryTrial:Lorg/json/JSONObject;

    .line 28
    const-string v1, "dataPolicy"

    const-string v5, "[a-f0-9]{64}"

    const-string v14, "global_to_cn"

    move/from16 v17, v2

    const-string v2, "images"

    move-object/from16 v18, v7

    const-string v7, "global_repair"

    move-object/from16 v19, v10

    const-string v10, "global_upgrade"

    move-object/from16 v20, v3

    const-string v3, "userspace_cow_v3"

    move-object/from16 v21, v2

    const-string v2, "find_x9_pro"

    move-object/from16 v22, v2

    const-string v2, "keep"

    move-object/from16 v23, v13

    const-string v13, "snapshotBackend"

    move-object/from16 v24, v2

    const-string v2, "cn_to_global"

    move-object/from16 v25, v1

    const-string v1, "resize"

    move-object/from16 v26, v4

    const-string v4, "mode"

    move-object/from16 v27, v4

    const-string v4, "id"

    if-nez v17, :cond_199

    .line 29
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    move-result v17

    if-eqz v17, :cond_1b1

    sget-object v8, Lcom/xuannguyen/cmtoppo/core/OemProfilePolicy;->fields:Ljava/util/Set;

    invoke-static {v6}, Lcom/xuannguyen/cmtoppo/core/OemProfilePolicy;->validate(Lorg/json/JSONObject;)V

    :cond_199
    move-object/from16 p5, v2

    move-object v8, v5

    move-object/from16 v17, v14

    move-object/from16 v9, v21

    move-object/from16 v15, v22

    move-object/from16 v12, v27

    move-object v5, v1

    move-object/from16 v21, v7

    move-object/from16 v1, v25

    move-object/from16 v25, v23

    move-object/from16 v23, v24

    move-object/from16 v24, v10

    goto/16 :goto_885

    .line 30
    :cond_1b1
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getRegionalGlo17()Z

    move-result v17

    move-object/from16 v28, v12

    const-string v12, "engineApprovalSha256"

    if-eqz v17, :cond_233

    .line 31
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    move-result v17

    if-eqz v17, :cond_213

    move-object/from16 v17, v5

    .line 32
    new-instance v5, Lorg/json/JSONObject;

    move-object/from16 v29, v1

    invoke-virtual {v6}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v5, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v13, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v1

    .line 33
    invoke-virtual {v1, v12}, Lorg/json/JSONObject;->remove(Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5, v15}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v13, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v5

    .line 35
    invoke-virtual {v5, v12}, Lorg/json/JSONObject;->remove(Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    const-string v15, "effectiveContract"

    invoke-static {v5}, Landroidx/tracing/Trace;->encode(Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v15, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 37
    const-string v5, "effectiveContract"

    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5, v8}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v5}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    move-result-object v5

    const-string v15, "effectiveContractSha256"

    invoke-virtual {v1, v15, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 38
    invoke-static {v1}, Landroidx/tracing/Trace;->encode(Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v8}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    move-result-object v1

    goto :goto_219

    :cond_213
    move-object/from16 v29, v1

    move-object/from16 v17, v5

    move-object/from16 v1, p5

    .line 39
    :goto_219
    sget-object v5, Lcom/xuannguyen/cmtoppo/core/ProfileRegistryKt;->regionalProfileHashes:Ljava/util/Map;

    .line 40
    invoke-virtual {v6, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-interface {v5, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Set;

    if-eqz v5, :cond_22f

    invoke-interface {v5, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    const/4 v5, 0x1

    if-ne v1, v5, :cond_22f

    goto :goto_238

    :cond_22f
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_233
    move-object/from16 v29, v1

    move-object/from16 v17, v5

    const/4 v5, 0x1

    :goto_238
    if-gt v5, v9, :cond_881

    const/4 v1, 0x3

    if-ge v9, v1, :cond_881

    .line 41
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    move-result v1

    if-eqz v1, :cond_2f3

    .line 42
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/OemModelsKt;->oemModels:Ljava/util/List;

    .line 43
    new-instance v5, Ljava/util/ArrayList;

    invoke-static {v1}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    move-result v6

    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 44
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_252
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_264

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    .line 45
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/OemModel;

    .line 46
    iget-object v6, v6, Lcom/xuannguyen/cmtoppo/core/OemModel;->id:Ljava/lang/String;

    .line 47
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_252

    .line 48
    :cond_264
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v1, v11}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2ef

    iget v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->schema:I

    const/4 v5, 0x2

    if-ne v1, v5, :cond_2ef

    iget v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->executorProtocol:I

    if-ne v1, v5, :cond_2ef

    .line 49
    filled-new-array {v2, v14, v10, v7}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v6, "flow"

    invoke-virtual {v5, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-interface {v1, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2ef

    .line 50
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v5, v29

    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_2ef

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v6, "capacity"

    invoke-virtual {v1, v6}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_2ef

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getInstallCommittedCompletion()Z

    move-result v1

    if-eqz v1, :cond_2ef

    .line 51
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v1, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v8, v17

    .line 52
    invoke-static {v1, v8, v1}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m$1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_2eb

    .line 53
    const-string v6, "0"

    const/16 v9, 0x40

    invoke-static {v9, v6}, Lkotlin/text/StringsKt__StringsJVMKt;->repeat(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v1, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_2eb

    .line 54
    new-instance v6, Lorg/json/JSONObject;

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContract:Ljava/lang/String;

    invoke-direct {v6, v9}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 55
    invoke-virtual {v6, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2e7

    invoke-virtual {v6, v13}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v6, "oem_update_engine"

    invoke-static {v1, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2e7

    goto :goto_2fd

    :cond_2e7
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 56
    :cond_2eb
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 57
    :cond_2ef
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_2f3
    move-object/from16 v8, v17

    move-object/from16 v5, v29

    .line 58
    invoke-virtual {v6, v12}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_87d

    .line 59
    :goto_2fd
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getKeepLab()Z

    move-result v1

    if-eqz v1, :cond_81c

    .line 60
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->proKeepIds:Ljava/util/LinkedHashSet;

    .line 61
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v6, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-interface {v1, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_818

    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContract:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {v6, v9}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v6}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    move-result-object v6

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContractHash:Ljava/lang/String;

    invoke-static {v6, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_818

    .line 62
    new-instance v6, Lorg/json/JSONObject;

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContract:Ljava/lang/String;

    invoke-direct {v6, v9}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 63
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->recoveryPolicy:Lorg/json/JSONObject;

    if-eqz v9, :cond_3c2

    .line 64
    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->cloneUserPolicy:Lorg/json/JSONObject;

    if-eqz v12, :cond_3be

    iget-boolean v12, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->artTrial:Z

    if-eqz v12, :cond_3be

    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v12, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    const-string v15, "v2_x9pro_glo17_102_full_keep"

    invoke-static {v12, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_3be

    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v15, "sourceFingerprint"

    invoke-virtual {v12, v15}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    iget-object v15, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 p5, v2

    const-string v2, "targetFingerprint"

    invoke-virtual {v15, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v12, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3be

    .line 65
    invoke-virtual {v9}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v12, "recovery"

    invoke-virtual {v6, v12}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v12

    invoke-virtual {v12}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v12

    invoke-static {v2, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3ba

    move-object/from16 v2, v28

    invoke-virtual {v9, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v12

    const/4 v15, 0x1

    if-ne v12, v15, :cond_3ba

    move-object/from16 v12, v27

    invoke-virtual {v9, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    move-object/from16 v17, v14

    const-string v14, "oem_ab_checkpoint_v1"

    invoke-static {v15, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_3ba

    .line 66
    const-string v14, "commitOwner"

    invoke-virtual {v9, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    const-string v15, "oem_vold"

    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_3b6

    const-string v14, "mergeOwner"

    invoke-virtual {v9, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    const-string v15, "oem_update_engine"

    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_3b6

    const-string v14, "automaticReflash"

    invoke-virtual {v9, v14}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    move-result v9

    if-nez v9, :cond_3b6

    goto :goto_3ca

    :cond_3b6
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 67
    :cond_3ba
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 68
    :cond_3be
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_3c2
    move-object/from16 p5, v2

    move-object/from16 v17, v14

    move-object/from16 v12, v27

    move-object/from16 v2, v28

    .line 69
    :goto_3ca
    const-string v9, "profile"

    invoke-virtual {v6, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    iget-object v14, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v14, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    invoke-static {v9, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_814

    .line 70
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v14, "sourceCowPolicy"

    invoke-virtual {v9, v14}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_425

    .line 71
    sget-object v9, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->x10pmGlo201KeepIds:Ljava/util/Set;

    .line 72
    iget-object v15, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v15, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    invoke-interface {v9, v15}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_421

    .line 73
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v15, "runtimeRevision"

    invoke-virtual {v9, v15}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v9

    const/4 v15, 0x3

    if-gt v15, v9, :cond_421

    const/4 v15, 0x5

    if-ge v9, v15, :cond_421

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const-string v15, "unmap_idle_source_v1"

    invoke-static {v9, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_421

    .line 74
    invoke-virtual {v6, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    iget-object v15, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v15, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    invoke-static {v9, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_421

    goto :goto_425

    .line 75
    :cond_421
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 76
    :cond_425
    :goto_425
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v14, "packageRetentionPolicy"

    invoke-virtual {v9, v14}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_48f

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->packageRetentionPolicy:Ljava/lang/String;

    const-string v14, "data_apps_v1"

    invoke-static {v9, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_46a

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->packageRetentionPolicy:Ljava/lang/String;

    const-string v14, "data_apps_user_v2"

    invoke-static {v9, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_48b

    .line 77
    sget-object v9, Lcom/xuannguyen/cmtoppo/core/ProfileRegistryKt;->familyKeepHashes:Ljava/util/Map;

    .line 78
    iget-object v14, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v14, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    invoke-interface {v9, v14}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_45f

    .line 79
    sget-object v9, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->pro16KeepVersions:Ljava/util/Map;

    .line 80
    iget-object v14, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v14, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    invoke-interface {v9, v14}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_48b

    :cond_45f
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v14, "runtimeRevision"

    invoke-virtual {v9, v14}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v9

    const/4 v14, 0x2

    if-lt v9, v14, :cond_48b

    :cond_46a
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-interface {v1, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_48b

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetBootArt()Z

    move-result v9

    if-eqz v9, :cond_48b

    const-string v9, "packageRetentionPolicy"

    invoke-virtual {v6, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    iget-object v14, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->packageRetentionPolicy:Ljava/lang/String;

    invoke-static {v9, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_48b

    goto :goto_48f

    :cond_48b
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 81
    :cond_48f
    :goto_48f
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v14, v26

    invoke-virtual {v9, v14}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_4ca

    iget-boolean v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->declaredPrebootDisplaySync:Z

    if-eqz v9, :cond_4c6

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getInstallCommittedCompletion()Z

    move-result v9

    if-eqz v9, :cond_4c6

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetBootArt()Z

    move-result v9

    if-eqz v9, :cond_4c6

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-interface {v1, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_4c6

    invoke-virtual {v6, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    iget-object v15, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v15, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    invoke-static {v9, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_4c6

    goto :goto_4ca

    :cond_4c6
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 82
    :cond_4ca
    :goto_4ca
    const-string v9, "install_committed"

    const-string v14, "postboot_accepted"

    filled-new-array {v9, v14}, [Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v9

    iget-object v14, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->completionPolicy:Ljava/lang/String;

    invoke-interface {v9, v14}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_810

    .line 83
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getInstallCommittedCompletion()Z

    move-result v9

    if-eqz v9, :cond_50e

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->artPolicy:Lorg/json/JSONObject;

    if-eqz v9, :cond_50a

    invoke-virtual {v9, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v9

    const/4 v15, 0x3

    if-ne v9, v15, :cond_50a

    const-string v9, "completionPolicy"

    invoke-virtual {v6, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    iget-object v14, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->completionPolicy:Ljava/lang/String;

    invoke-static {v9, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_50a

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-interface {v1, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_50a

    goto :goto_50e

    :cond_50a
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 84
    :cond_50e
    :goto_50e
    iget-boolean v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->artTrial:Z

    const-string v14, "channel"

    if-eqz v9, :cond_542

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetBootArt()Z

    move-result v1

    if-eqz v1, :cond_53e

    const-string v1, "artTrial"

    invoke-virtual {v6, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_53e

    invoke-virtual {v6, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v9, "x9pro-keep-trial"

    invoke-static {v1, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_53e

    const-string v1, "admission"

    invoke-virtual {v6, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v9, "allowlisted_lab"

    invoke-static {v1, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_53e

    goto/16 :goto_5fd

    :cond_53e
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 85
    :cond_542
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getQrKeep()Z

    move-result v9

    if-eqz v9, :cond_58e

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->cloneUserPolicy:Lorg/json/JSONObject;

    if-eqz v1, :cond_552

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicCloneUsers()Z

    move-result v1

    if-eqz v1, :cond_58a

    .line 86
    :cond_552
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->pro17KeepIds:Ljava/util/Set;

    .line 87
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-interface {v1, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_56e

    .line 88
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->x10KeepIds:Ljava/util/Set;

    .line 89
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-interface {v1, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_58a

    :cond_56e
    invoke-virtual {v6, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v9, "public"

    invoke-static {v1, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_58a

    const-string v1, "admission"

    invoke-virtual {v6, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v9, "payment_or_approval"

    invoke-static {v1, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_58a

    goto/16 :goto_5fd

    :cond_58a
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 90
    :cond_58e
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getApprovalOnlyKeep()Z

    move-result v9

    .line 91
    iget-object v15, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    if-eqz v9, :cond_5e9

    .line 92
    invoke-virtual {v15, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-interface {v1, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5e5

    .line 93
    invoke-virtual {v6, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getN6Lab()Z

    move-result v9

    if-eqz v9, :cond_5ad

    const-string v9, "n6-trial"

    goto :goto_5bc

    :cond_5ad
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->cloneUserPolicy:Lorg/json/JSONObject;

    if-eqz v9, :cond_5ba

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicCloneUsers()Z

    move-result v9

    if-nez v9, :cond_5ba

    const-string v9, "x9pro-keep-trial"

    goto :goto_5bc

    :cond_5ba
    const-string v9, "public"

    :goto_5bc
    invoke-static {v1, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5e5

    .line 94
    const-string v1, "admission"

    invoke-virtual {v6, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getN6Lab()Z

    move-result v9

    if-nez v9, :cond_5dc

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->cloneUserPolicy:Lorg/json/JSONObject;

    if-eqz v9, :cond_5d9

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicCloneUsers()Z

    move-result v9

    if-nez v9, :cond_5d9

    goto :goto_5dc

    :cond_5d9
    const-string v9, "approval_only"

    goto :goto_5de

    :cond_5dc
    :goto_5dc
    const-string v9, "allowlisted_lab"

    :goto_5de
    invoke-static {v1, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5e5

    goto :goto_5fd

    :cond_5e5
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 95
    :cond_5e9
    const-string v1, "keepDataRelease"

    invoke-virtual {v15, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_80c

    invoke-virtual {v6, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v9, "x9pro-keep-trial"

    invoke-static {v1, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_80c

    .line 96
    :goto_5fd
    const-string v1, "executorProtocol"

    invoke-virtual {v6, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v1

    const/4 v14, 0x2

    if-ne v1, v14, :cond_808

    move-object/from16 v1, v25

    invoke-virtual {v6, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    move-object/from16 v14, v24

    invoke-static {v9, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_808

    .line 97
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_808

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v15, "wipeData"

    invoke-virtual {v9, v15}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    move-result v9

    if-nez v9, :cond_808

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v5}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v9

    if-nez v9, :cond_808

    .line 98
    const-string v9, "art"

    invoke-virtual {v6, v9}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v9

    invoke-virtual {v9}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v9

    iget-object v15, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v24, v10

    move-object/from16 v10, v23

    invoke-virtual {v15, v10}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v15

    invoke-virtual {v15}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v15

    invoke-static {v9, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_804

    move-object/from16 v9, v21

    .line 99
    invoke-virtual {v6, v9}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v15

    invoke-virtual {v15}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v15

    move-object/from16 v21, v7

    iget-object v7, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v7, v9}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v7

    invoke-virtual {v7}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v15, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_800

    .line 100
    iget-object v7, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->cloneUserPolicy:Lorg/json/JSONObject;

    if-eqz v7, :cond_7f9

    .line 101
    iget-object v15, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v23, v14

    const-string v14, "keepUserRelease"

    invoke-virtual {v15, v14}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v14

    if-eqz v14, :cond_687

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicCloneUsers()Z

    move-result v14

    if-eqz v14, :cond_683

    goto :goto_687

    :cond_683
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 102
    :cond_687
    :goto_687
    invoke-static {v7}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Lorg/json/JSONObject;)Ljava/util/Set;

    move-result-object v14

    .line 103
    const-string v29, "probeProtocol"

    const-string v30, "dormantTemplates"

    const-string v25, "id"

    const-string v26, "allowedCloneIds"

    const-string v27, "type"

    const-string v28, "parent"

    filled-new-array/range {v25 .. v30}, [Ljava/lang/String;

    move-result-object v15

    invoke-static {v15}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v15

    move-object/from16 v25, v10

    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->dormantSecondaryTrial:Lorg/json/JSONObject;

    if-eqz v10, :cond_6ac

    const-string v10, "dormantSecondaryTrial"

    :goto_6a7
    invoke-static {v10}, Lkotlin/TuplesKt;->setOf(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v10

    goto :goto_6b5

    :cond_6ac
    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->systemSpacePolicy:Ljava/lang/String;

    if-eqz v10, :cond_6b3

    const-string v10, "initializedSystemSpace"

    goto :goto_6a7

    :cond_6b3
    sget-object v10, Lkotlin/collections/EmptySet;->INSTANCE:Lkotlin/collections/EmptySet;

    :goto_6b5
    check-cast v10, Ljava/lang/Iterable;

    invoke-static {v15, v10}, Lkotlin/collections/SetsKt;->plus(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    move-result-object v10

    invoke-static {v14, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_7f5

    .line 104
    invoke-virtual {v7, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const-string v14, "coloros17_clone_999_v1"

    invoke-static {v10, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_7f1

    const-string v10, "probeProtocol"

    invoke-virtual {v7, v10}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v10

    const/4 v15, 0x1

    if-ne v10, v15, :cond_7f1

    .line 105
    const-string v10, "allowedCloneIds"

    invoke-virtual {v7, v10}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v10

    invoke-virtual {v10}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v10

    const-string v14, "[995,996,997,998,999]"

    invoke-static {v10, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_7ed

    const-string v10, "type"

    invoke-virtual {v7, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const-string v14, "android.os.usertype.profile.CLONE"

    invoke-static {v10, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_7ed

    const-string v10, "parent"

    invoke-virtual {v7, v10}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v10

    if-nez v10, :cond_7ed

    const-string v10, "dormantTemplates"

    invoke-virtual {v7, v10}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v10

    invoke-virtual {v10}, Lorg/json/JSONArray;->length()I

    move-result v10

    if-nez v10, :cond_7ed

    .line 106
    const-string v10, "supportedUsers"

    invoke-virtual {v6, v10}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v10

    invoke-virtual {v10}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v10

    iget-object v14, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->dormantSecondaryTrial:Lorg/json/JSONObject;

    if-nez v14, :cond_720

    iget-object v14, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->systemSpacePolicy:Ljava/lang/String;

    if-eqz v14, :cond_71d

    goto :goto_720

    :cond_71d
    const-string v14, "[0,995,996,997,998,999]"

    goto :goto_722

    :cond_720
    :goto_720
    const-string v14, "[0,10,995,996,997,998,999]"

    :goto_722
    invoke-static {v10, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_7e9

    .line 107
    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->systemSpacePolicy:Ljava/lang/String;

    if-eqz v10, :cond_7ad

    .line 108
    iget-object v14, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->dormantSecondaryTrial:Lorg/json/JSONObject;

    if-nez v14, :cond_7a9

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetBootArt()Z

    move-result v14

    if-eqz v14, :cond_7a9

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicCloneUsers()Z

    move-result v14

    if-eqz v14, :cond_7a9

    iget-object v14, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v14, v11}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v14

    invoke-virtual {v14, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    move-object/from16 v15, v22

    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_7a9

    .line 109
    const-string v14, "oplus_system_space_same_build_v1"

    invoke-static {v10, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_7a5

    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v10, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const-string v14, "v2_x9pro_glo17_102_full_keep"

    invoke-static {v10, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_7a5

    .line 110
    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v14, "sourceFingerprint"

    invoke-virtual {v10, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    iget-object v14, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v22, v7

    const-string v7, "targetFingerprint"

    invoke-virtual {v14, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v10, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_7a5

    .line 111
    iget-object v7, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v10, "sourceVersion"

    invoke-virtual {v7, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v14, "targetVersion"

    invoke-virtual {v10, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-static {v7, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_7a5

    .line 112
    const-string v7, "systemSpaceFirmwarePolicy"

    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v10, "x9pro_glo102_fbe_v1"

    invoke-static {v7, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_7a1

    goto :goto_7b1

    :cond_7a1
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 113
    :cond_7a5
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 114
    :cond_7a9
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_7ad
    move-object/from16 v15, v22

    move-object/from16 v22, v7

    .line 115
    :goto_7b1
    iget-object v7, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->dormantSecondaryTrial:Lorg/json/JSONObject;

    if-eqz v7, :cond_7d0

    .line 116
    invoke-static {v7}, Landroidx/tracing/Trace;->validate(Lorg/json/JSONObject;)V

    .line 117
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetBootArt()Z

    move-result v10

    if-eqz v10, :cond_7cc

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicCloneUsers()Z

    move-result v10

    if-eqz v10, :cond_7cc

    .line 118
    sget-object v10, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-static {v10, v7}, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->validateProfileTrialRecipe(Lorg/json/JSONObject;Lorg/json/JSONObject;)V

    goto :goto_7d0

    .line 119
    :cond_7cc
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 120
    :cond_7d0
    :goto_7d0
    const-string v7, "userPolicy"

    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v6

    invoke-virtual {v6}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual/range {v22 .. v22}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7e5

    goto :goto_848

    :cond_7e5
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 121
    :cond_7e9
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 122
    :cond_7ed
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 123
    :cond_7f1
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 124
    :cond_7f5
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_7f9
    move-object/from16 v25, v10

    move-object/from16 v23, v14

    move-object/from16 v15, v22

    goto :goto_848

    .line 125
    :cond_800
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 126
    :cond_804
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 127
    :cond_808
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 128
    :cond_80c
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 129
    :cond_810
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 130
    :cond_814
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 131
    :cond_818
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_81c
    move-object/from16 p5, v2

    move-object/from16 v17, v14

    move-object/from16 v9, v21

    move-object/from16 v15, v22

    move-object/from16 v1, v25

    move-object/from16 v12, v27

    move-object/from16 v2, v28

    move-object/from16 v21, v7

    move-object/from16 v25, v23

    move-object/from16 v23, v24

    move-object/from16 v24, v10

    .line 132
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContract:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-nez v6, :cond_879

    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContractHash:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-nez v6, :cond_879

    .line 133
    :goto_848
    iget-boolean v6, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->artTrial:Z

    if-eqz v6, :cond_852

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetBootArt()Z

    move-result v6

    if-eqz v6, :cond_875

    :cond_852
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetBootArt()Z

    move-result v6

    if-eqz v6, :cond_85e

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getKeepLab()Z

    move-result v6

    if-eqz v6, :cond_875

    :cond_85e
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetBootArt()Z

    move-result v6

    if-eqz v6, :cond_885

    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->artPolicy:Lorg/json/JSONObject;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v2

    const/4 v6, 0x3

    if-eq v2, v6, :cond_885

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->artTrial:Z

    if-eqz v2, :cond_875

    goto :goto_885

    :cond_875
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 134
    :cond_879
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 135
    :cond_87d
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 136
    :cond_881
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 137
    :cond_885
    :goto_885
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->keepDataEngine:Ljava/lang/String;

    const-string v6, "coloros17_ultra_v1"

    invoke-static {v2, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    iput-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->keepLayout:Z

    .line 138
    const-string v6, "source"

    if-eqz v2, :cond_8b3

    const-string v2, "x9u_sim16"

    const-string v7, "x9u_glo17_sim"

    const-string v10, "x9u_cn17"

    filled-new-array {v10, v2, v7}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v2

    iget-object v7, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v7, v6}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v7

    invoke-virtual {v7, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-interface {v2, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_8b3

    const/4 v2, 0x1

    goto :goto_8b4

    :cond_8b3
    const/4 v2, 0x0

    :goto_8b4
    iput-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->keepOptionalSourceOki:Z

    .line 139
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v7, "runtimeReady"

    const/4 v10, 0x1

    invoke-virtual {v2, v7, v10}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v2

    iput-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtimeReady:Z

    .line 140
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v2, v11}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    if-eqz v2, :cond_8ce

    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    goto :goto_8d0

    :cond_8ce
    move-object/from16 v2, p3

    :goto_8d0
    if-nez v2, :cond_8d4

    const-string v2, ""

    :cond_8d4
    iput-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 141
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v2, v11}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    if-eqz v2, :cond_8ea

    const-string v7, "preparationOnly"

    const/4 v10, 0x0

    invoke-virtual {v2, v7, v10}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v2

    const/4 v10, 0x1

    if-ne v2, v10, :cond_8ea

    const/4 v2, 0x1

    goto :goto_8eb

    :cond_8ea
    const/4 v2, 0x0

    :goto_8eb
    iput-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->preparationOnly:Z

    .line 142
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v7, "rescueSetupManifest"

    invoke-virtual {v2, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {v2, v7}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueSetupManifest:[B

    .line 143
    array-length v10, v2

    if-nez v10, :cond_909

    move-object/from16 v10, p3

    goto :goto_90a

    :cond_909
    move-object v10, v2

    :goto_90a
    if-eqz v10, :cond_911

    invoke-static {v10}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    move-result-object v10

    goto :goto_913

    :cond_911
    move-object/from16 v10, p3

    :goto_913
    iput-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueSetupHash:Ljava/lang/String;

    .line 144
    iget-object v14, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v14, v11}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v14

    move-object/from16 v22, v10

    if-eqz v14, :cond_926

    const-string v10, "rescueSetupAsset"

    invoke-virtual {v14, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    goto :goto_928

    :cond_926
    move-object/from16 v10, p3

    :goto_928
    if-nez v10, :cond_92c

    const-string v10, ""

    :cond_92c
    iput-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueSetupAsset:Ljava/lang/String;

    .line 145
    const-string v10, "entry"

    const-string v14, "name"

    move-object/from16 v26, v15

    const-string v15, "sha256"

    move-object/from16 v27, v12

    const-string v12, "bytes"

    if-eqz v22, :cond_99f

    move-object/from16 v22, v8

    .line 146
    new-instance v8, Lorg/json/JSONObject;

    move-object/from16 v28, v6

    new-instance v6, Ljava/lang/String;

    invoke-direct {v6, v2, v7}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    invoke-direct {v8, v6}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v9}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v2

    .line 147
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    move-result v6

    const/4 v7, 0x0

    invoke-static {v7, v6}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    move-result-object v6

    .line 148
    new-instance v7, Ljava/util/ArrayList;

    invoke-static {v6}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    move-result v8

    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 149
    invoke-virtual {v6}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_964
    move-object v8, v6

    check-cast v8, Lkotlin/ranges/IntProgressionIterator;

    invoke-virtual {v8}, Lkotlin/ranges/IntProgressionIterator;->hasNext()Z

    move-result v29

    if-eqz v29, :cond_9a5

    invoke-virtual {v8}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    move-result v8

    .line 150
    invoke-virtual {v2, v8}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v8

    .line 151
    new-instance v29, Lcom/xuannguyen/cmtoppo/core/RomImage;

    invoke-virtual {v8, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v30

    invoke-virtual/range {v30 .. v30}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v8, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v31

    invoke-virtual/range {v31 .. v31}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v8, v12}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v32

    invoke-virtual {v8, v12}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v34

    invoke-virtual {v8, v15}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v36

    invoke-virtual/range {v36 .. v36}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v37, 0x0

    invoke-direct/range {v29 .. v37}, Lcom/xuannguyen/cmtoppo/core/RomImage;-><init>(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Z)V

    move-object/from16 v8, v29

    .line 152
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_964

    :cond_99f
    move-object/from16 v28, v6

    move-object/from16 v22, v8

    move-object/from16 v7, p3

    .line 153
    :cond_9a5
    sget-object v2, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    if-nez v7, :cond_9aa

    move-object v7, v2

    :cond_9aa
    iput-object v7, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueImages:Ljava/util/List;

    .line 154
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v6, v5}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v6

    if-eqz v6, :cond_9bf

    const-string v7, "targetSuperBytes"

    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    goto :goto_9c1

    :cond_9bf
    move-object/from16 v6, p3

    :goto_9c1
    iput-object v6, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    .line 155
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v6, v5}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v6

    if-eqz v6, :cond_9d6

    const-string v7, "targetGroupBytes"

    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    goto :goto_9d8

    :cond_9d6
    move-object/from16 v6, p3

    :goto_9d8
    iput-object v6, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetGroupBytes:Ljava/lang/Long;

    .line 156
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v6, v11}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v6

    if-eqz v6, :cond_9e7

    const-string v7, "label"

    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 157
    :cond_9e7
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v6, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v6, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 158
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v7, "wipeData"

    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_9ff

    move-object/from16 v7, v17

    goto :goto_a01

    :cond_9ff
    move-object/from16 v7, p5

    :goto_a01
    const-string v8, "flow"

    invoke-virtual {v6, v8, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v6, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    .line 159
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v7, "bundle"

    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v6

    if-eqz v6, :cond_a5e

    const-string v8, "simFix"

    invoke-virtual {v6, v8}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v6

    if-eqz v6, :cond_a5e

    const-string v8, "postboot"

    invoke-virtual {v6, v8}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v6

    if-eqz v6, :cond_a5e

    .line 160
    invoke-virtual {v6}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v8}, Lkotlin/sequences/SequencesKt;->asSequence(Ljava/util/Iterator;)Lkotlin/sequences/Sequence;

    move-result-object v8

    move-object/from16 v29, v2

    .line 161
    new-instance v2, Ljava/util/LinkedHashMap;

    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 162
    check-cast v8, Lkotlin/sequences/ConstrainedOnceSequence;

    invoke-virtual {v8}, Lkotlin/sequences/ConstrainedOnceSequence;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_a3e
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v30

    if-eqz v30, :cond_a5b

    move-object/from16 v30, v8

    invoke-interface/range {v30 .. v30}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object/from16 v31, v4

    .line 163
    move-object v4, v8

    check-cast v4, Ljava/lang/String;

    .line 164
    invoke-virtual {v6, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 165
    invoke-interface {v2, v8, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v8, v30

    move-object/from16 v4, v31

    goto :goto_a3e

    :cond_a5b
    move-object/from16 v31, v4

    goto :goto_a64

    :cond_a5e
    move-object/from16 v29, v2

    move-object/from16 v31, v4

    move-object/from16 v2, p3

    :goto_a64
    if-nez v2, :cond_a68

    .line 166
    sget-object v2, Lkotlin/collections/EmptyMap;->INSTANCE:Lkotlin/collections/EmptyMap;

    :cond_a68
    iput-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->simLockPostbootHashes:Ljava/util/Map;

    .line 167
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v4, "simPackageManifest"

    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {v2, v4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->simManifest:[B

    .line 168
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v4, "displayTitle"

    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 169
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/ProfileRegistryKt;->familyTitles:Ljava/util/Map;

    .line 170
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    invoke-interface {v4, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    if-nez v4, :cond_a95

    goto :goto_a96

    :cond_a95
    move-object v2, v4

    .line 171
    :goto_a96
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 172
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v4, "wipeData"

    const/4 v6, 0x0

    invoke-virtual {v2, v4, v6}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v2

    iput-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    .line 173
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v2

    if-eqz v2, :cond_aba

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v2, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v4, "optional"

    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_aba

    const/4 v2, 0x1

    goto :goto_abb

    :cond_aba
    const/4 v2, 0x0

    :goto_abb
    iput-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    .line 174
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v2

    if-eqz v2, :cond_acf

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    const-string v4, "sim2"

    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_acf

    const/4 v2, 0x1

    goto :goto_ad0

    :cond_acf
    const/4 v2, 0x0

    :goto_ad0
    iput-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->copiesDevice:Z

    .line 175
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v6, "replacementAssets"

    invoke-virtual {v4, v6}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v4

    const-string v6, "mcf_ota"

    if-eqz v4, :cond_b14

    .line 176
    invoke-virtual {v4}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Lkotlin/sequences/SequencesKt;->asSequence(Ljava/util/Iterator;)Lkotlin/sequences/Sequence;

    move-result-object v2

    .line 177
    new-instance v8, Ljava/util/LinkedHashMap;

    invoke-direct {v8}, Ljava/util/LinkedHashMap;-><init>()V

    .line 178
    check-cast v2, Lkotlin/sequences/ConstrainedOnceSequence;

    invoke-virtual {v2}, Lkotlin/sequences/ConstrainedOnceSequence;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_af4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v30

    if-eqz v30, :cond_b11

    move-object/from16 v30, v2

    invoke-interface/range {v30 .. v30}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v32, v1

    .line 179
    move-object v1, v2

    check-cast v1, Ljava/lang/String;

    .line 180
    invoke-virtual {v4, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 181
    invoke-interface {v8, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v2, v30

    move-object/from16 v1, v32

    goto :goto_af4

    :cond_b11
    move-object/from16 v32, v1

    goto :goto_b2b

    :cond_b14
    move-object/from16 v32, v1

    if-eqz v2, :cond_b29

    .line 182
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v2, "mcfAsset"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v6, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    invoke-static {v1}, Lkotlin/collections/MapsKt__MapsKt;->mapOf(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v8

    goto :goto_b2b

    :cond_b29
    sget-object v8, Lkotlin/collections/EmptyMap;->INSTANCE:Lkotlin/collections/EmptyMap;

    .line 183
    :goto_b2b
    iput-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->replacementAssets:Ljava/util/Map;

    .line 184
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isLiteProfile:Z

    if-eqz v1, :cond_b35

    const/4 v1, 0x0

    new-array v2, v1, [B

    goto :goto_b52

    :cond_b35
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v1

    if-eqz v1, :cond_b50

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v2, "bundleManifest"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {v1, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_b52

    :cond_b50
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->raw:[B

    :goto_b52
    iput-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->archiveManifest:[B

    .line 185
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v2, "sourceLogical"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v1

    if-eqz v1, :cond_b8d

    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    move-result v2

    const/4 v4, 0x0

    invoke-static {v4, v2}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    move-result-object v2

    .line 186
    new-instance v4, Ljava/util/ArrayList;

    invoke-static {v2}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    move-result v8

    invoke-direct {v4, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 187
    invoke-virtual {v2}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_b74
    move-object v8, v2

    check-cast v8, Lkotlin/ranges/IntProgressionIterator;

    invoke-virtual {v8}, Lkotlin/ranges/IntProgressionIterator;->hasNext()Z

    move-result v30

    if-eqz v30, :cond_b8f

    invoke-virtual {v8}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    move-result v8

    .line 188
    invoke-virtual {v1, v8}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v8

    invoke-virtual {v8, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    .line 189
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_b74

    :cond_b8d
    move-object/from16 v4, p3

    :cond_b8f
    if-nez v4, :cond_b93

    move-object/from16 v4, v29

    .line 190
    :cond_b93
    iput-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceNames:Ljava/util/List;

    .line 191
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v2, "sourceLogical"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v1

    if-eqz v1, :cond_bde

    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    move-result v2

    const/4 v4, 0x0

    invoke-static {v4, v2}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    move-result-object v2

    .line 192
    new-instance v4, Ljava/util/ArrayList;

    invoke-static {v2}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    move-result v8

    invoke-direct {v4, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 193
    invoke-virtual {v2}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_bb5
    move-object v8, v2

    check-cast v8, Lkotlin/ranges/IntProgressionIterator;

    invoke-virtual {v8}, Lkotlin/ranges/IntProgressionIterator;->hasNext()Z

    move-result v30

    if-eqz v30, :cond_be0

    invoke-virtual {v8}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    move-result v8

    .line 194
    invoke-virtual {v1, v8}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v8

    move-object/from16 v30, v1

    invoke-virtual {v8, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v8, v12}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v33

    invoke-static/range {v33 .. v34}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    invoke-static {v1, v8}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    .line 195
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v1, v30

    goto :goto_bb5

    :cond_bde
    move-object/from16 v4, p3

    :cond_be0
    if-nez v4, :cond_be4

    move-object/from16 v4, v29

    .line 196
    :cond_be4
    iput-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceSizes:Ljava/util/List;

    if-nez p2, :cond_bfd

    .line 197
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-eqz v2, :cond_bf1

    const-string v2, "core/cn400"

    goto :goto_bf3

    :cond_bf1
    const-string v2, "core"

    :goto_bf3
    const-string v4, "assetDirectory"

    invoke-virtual {v1, v4, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_bff

    :cond_bfd
    move-object/from16 v1, p2

    :goto_bff
    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->assetDirectory:Ljava/lang/String;

    .line 198
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-eqz v2, :cond_c0a

    const-string v2, "Global .600 \u00b7 preload_daemon_cve64560.so v3"

    goto :goto_c0c

    :cond_c0a
    const-string v2, "CN .400 \u00b7 x9.so"

    :goto_c0c
    const-string v4, "rootLabel"

    invoke-virtual {v1, v4, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rootLabel:Ljava/lang/String;

    .line 199
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v2, "excludedImages"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v1

    if-eqz v1, :cond_c49

    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    move-result v2

    const/4 v4, 0x0

    invoke-static {v4, v2}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    move-result-object v2

    .line 200
    new-instance v4, Ljava/util/ArrayList;

    invoke-static {v2}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    move-result v8

    invoke-direct {v4, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 201
    invoke-virtual {v2}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_c37
    move-object v8, v2

    check-cast v8, Lkotlin/ranges/IntProgressionIterator;

    invoke-virtual {v8}, Lkotlin/ranges/IntProgressionIterator;->hasNext()Z

    move-result v30

    if-eqz v30, :cond_c44

    .line 202
    invoke-static {v8, v1, v4}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m$1(Lkotlin/ranges/IntProgressionIterator;Lorg/json/JSONArray;Ljava/util/ArrayList;)V

    goto :goto_c37

    .line 203
    :cond_c44
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->toSet(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v1

    goto :goto_c4b

    :cond_c49
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->NEVER_WRITE:Ljava/util/Set;

    :goto_c4b
    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->excludedImages:Ljava/util/Set;

    .line 204
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v2, "replacements"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    if-eqz v1, :cond_c86

    invoke-virtual {v1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Lkotlin/sequences/SequencesKt;->asSequence(Ljava/util/Iterator;)Lkotlin/sequences/Sequence;

    move-result-object v2

    .line 205
    new-instance v4, Ljava/util/LinkedHashMap;

    invoke-direct {v4}, Ljava/util/LinkedHashMap;-><init>()V

    .line 206
    check-cast v2, Lkotlin/sequences/ConstrainedOnceSequence;

    invoke-virtual {v2}, Lkotlin/sequences/ConstrainedOnceSequence;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_c6d
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_c99

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object/from16 p2, v2

    .line 207
    move-object v2, v8

    check-cast v2, Ljava/lang/String;

    .line 208
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 209
    invoke-interface {v4, v8, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v2, p2

    goto :goto_c6d

    .line 210
    :cond_c86
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v1

    if-eqz v1, :cond_c8f

    sget-object v4, Lkotlin/collections/EmptyMap;->INSTANCE:Lkotlin/collections/EmptyMap;

    goto :goto_c99

    :cond_c8f
    const-string v1, "2028c6433c4f9310d0f165b800b26316f649a5c6d9e75c0c4a8387038e4882f3"

    invoke-static {v6, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    invoke-static {v1}, Lkotlin/collections/MapsKt__MapsKt;->mapOf(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v4

    :cond_c99
    :goto_c99
    iput-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->replacements:Ljava/util/Map;

    .line 211
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v2, "sourceFingerprint"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceFingerprint:Ljava/lang/String;

    .line 212
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v2, "sourceKernel"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceKernel:Ljava/lang/String;

    .line 213
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v2, "sourceVersion"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceVersion:Ljava/lang/String;

    .line 214
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v2, "targetVersion"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetVersion:Ljava/lang/String;

    .line 215
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v2, "targetFingerprint"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetFingerprint:Ljava/lang/String;

    .line 216
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v2, "rootSha256"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rootHash:Ljava/lang/String;

    .line 217
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v2, "bootChain"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    iput-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->managesTargetPreloader:Z

    .line 218
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v2, "runtimeRevision"

    const/4 v4, 0x0

    invoke-virtual {v1, v2, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v1

    iput v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtimeRevision:I

    .line 219
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v2, "rootKind"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v4, "manual"

    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    iput-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->manualRoot:Z

    .line 220
    const-string v1, "userspace_cow_v2"

    filled-new-array {v1, v3}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v4, v13}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-interface {v1, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    iput-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->userspaceCow:Z

    .line 221
    const-string v38, "find_x10_pro_max"

    const-string v39, "oppo_pad_mini"

    const-string v33, "find_x8"

    const-string v34, "find_x8_pro"

    const-string v35, "find_x9"

    const-string v36, "find_x9_pro"

    const-string v37, "find_x10"

    filled-new-array/range {v33 .. v39}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->legacyOtaRestoreDevices:Ljava/util/Set;

    .line 222
    const-string v1, "oneplus_ace_6t"

    const-string v4, "oppo_pad_mini"

    const-string v8, "find_x9_ultra"

    move-object/from16 v30, v3

    const-string v3, "find_n6"

    move-object/from16 v33, v11

    const-string v11, "oneplus_15"

    filled-new-array {v8, v3, v11, v1, v4}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->ueExtraOtaRestoreDevices:Ljava/util/Set;

    .line 223
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v4, "releaseStatus"

    const-string v11, "accepted"

    invoke-virtual {v1, v4, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->releaseStatus:Ljava/lang/String;

    .line 224
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v1

    if-eqz v1, :cond_d8c

    new-instance v1, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;

    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    iget-object v11, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    if-eqz v11, :cond_d7b

    invoke-virtual {v11}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->getManifestIdentityRepair()Z

    move-result v11

    move-object/from16 p2, v3

    const/4 v3, 0x1

    if-ne v11, v3, :cond_d7d

    goto :goto_d83

    :cond_d7b
    move-object/from16 p2, v3

    :cond_d7d
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemManifestAlias()Z

    move-result v3

    if-eqz v3, :cond_d86

    :goto_d83
    const/4 v3, 0x1

    :goto_d84
    const/4 v11, 0x0

    goto :goto_d88

    :cond_d86
    const/4 v3, 0x0

    goto :goto_d84

    :goto_d88
    invoke-direct {v1, v4, v3, v11}, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;-><init>(Lorg/json/JSONObject;ZI)V

    goto :goto_d91

    :cond_d8c
    move-object/from16 p2, v3

    const/4 v11, 0x0

    move-object/from16 v1, p3

    :goto_d91
    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceCompatibility:Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;

    .line 225
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/RomProfile$$ExternalSyntheticLambda0;

    invoke-direct {v1, v0, v11}, Lcom/xuannguyen/cmtoppo/core/RomProfile$$ExternalSyntheticLambda0;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1}, Lkotlin/UnsignedKt;->lazy(Lkotlin/jvm/functions/Function0;)Lkotlin/SynchronizedLazyImpl;

    move-result-object v1

    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->ueSourceCompatibility$delegate:Lkotlin/SynchronizedLazyImpl;

    .line 226
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v3, "reserveBytes"

    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v3

    iput-wide v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->reserve:J

    .line 227
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v3, "cowBudgetBytes"

    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v3

    iput-wide v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->cowBudget:J

    .line 228
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isLiteProfile:Z

    const-string v3, "staged"

    const-wide/16 v34, 0x0

    if-eqz v1, :cond_dc0

    move-object/from16 v11, v29

    :cond_dbc
    move-object/from16 v48, v6

    goto/16 :goto_e46

    :cond_dc0
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v1, v9}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v1

    .line 229
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    move-result v4

    const/4 v11, 0x0

    invoke-static {v11, v4}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    move-result-object v4

    .line 230
    new-instance v11, Ljava/util/ArrayList;

    move-object/from16 v36, v4

    invoke-static/range {v36 .. v36}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    move-result v4

    invoke-direct {v11, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 231
    invoke-virtual/range {v36 .. v36}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_dde
    move-object/from16 v36, v4

    check-cast v36, Lkotlin/ranges/IntProgressionIterator;

    invoke-virtual/range {v36 .. v36}, Lkotlin/ranges/IntProgressionIterator;->hasNext()Z

    move-result v37

    if-eqz v37, :cond_dbc

    move-object/from16 v37, v4

    invoke-virtual/range {v36 .. v36}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    move-result v4

    .line 232
    invoke-virtual {v1, v4}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v4

    .line 233
    new-instance v38, Lcom/xuannguyen/cmtoppo/core/RomImage;

    invoke-virtual {v4, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v39

    invoke-virtual/range {v39 .. v39}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v4, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v40

    invoke-virtual/range {v40 .. v40}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v4, v12}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v41

    move-object/from16 v36, v1

    const-string v1, "capacity"

    invoke-virtual {v4, v1}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_e13

    move-wide/from16 v43, v34

    goto :goto_e19

    :cond_e13
    const-string v1, "capacity"

    invoke-virtual {v4, v1}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v43

    :goto_e19
    invoke-virtual {v4, v15}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v45

    invoke-virtual/range {v45 .. v45}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "kind"

    invoke-virtual {v4, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v48, v6

    const-string v6, "logical"

    invoke-static {v1, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v46

    const-string v1, "input"

    invoke-virtual {v4, v1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v47

    invoke-virtual/range {v47 .. v47}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct/range {v38 .. v47}, Lcom/xuannguyen/cmtoppo/core/RomImage;-><init>(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;ZLjava/lang/String;)V

    move-object/from16 v1, v38

    .line 234
    invoke-virtual {v11, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v1, v36

    move-object/from16 v4, v37

    move-object/from16 v6, v48

    goto :goto_dde

    .line 235
    :goto_e46
    iput-object v11, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    .line 236
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isLiteProfile:Z

    if-eqz v1, :cond_e58

    move-object/from16 v37, v10

    move-object/from16 v10, v22

    move-object/from16 v6, v28

    move-object/from16 v28, v9

    move-object/from16 v9, v29

    goto/16 :goto_fee

    :cond_e58
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->copiesDevice:Z

    if-nez v1, :cond_fe4

    .line 237
    invoke-interface {v11}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_e64

    goto/16 :goto_fe4

    .line 238
    :cond_e64
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_e68
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_fe4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 239
    iget-object v4, v4, Lcom/xuannguyen/cmtoppo/core/RomImage;->input:Ljava/lang/String;

    move-object/from16 v6, v28

    .line 240
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_fde

    .line 241
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    invoke-virtual {v1, v9}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v1

    .line 242
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    move-result v11

    move-object/from16 v28, v9

    const/4 v9, 0x1

    if-gt v9, v11, :cond_fda

    if-gt v11, v4, :cond_fda

    .line 243
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    move-result v4

    const/4 v11, 0x0

    invoke-static {v11, v4}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    move-result-object v4

    .line 244
    new-instance v9, Ljava/util/ArrayList;

    invoke-static {v4}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    move-result v11

    invoke-direct {v9, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 245
    invoke-virtual {v4}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_eaf
    move-object v11, v4

    check-cast v11, Lkotlin/ranges/IntProgressionIterator;

    invoke-virtual {v11}, Lkotlin/ranges/IntProgressionIterator;->hasNext()Z

    move-result v36

    if-eqz v36, :cond_f54

    invoke-virtual {v11}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    move-result v11

    .line 246
    invoke-virtual {v1, v11}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v11

    move-object/from16 v36, v1

    .line 247
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    .line 248
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move-object/from16 v38, p3

    const/16 v37, 0x0

    :goto_ecc
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v39

    if-eqz v39, :cond_efd

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v39

    move-object/from16 v40, v1

    .line 249
    move-object/from16 v1, v39

    check-cast v1, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 250
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    move-object/from16 v41, v4

    .line 251
    invoke-virtual {v11, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_ef8

    if-eqz v37, :cond_eef

    :goto_eec
    move-object/from16 v38, p3

    goto :goto_f02

    :cond_eef
    move-object/from16 v38, v39

    move-object/from16 v1, v40

    move-object/from16 v4, v41

    const/16 v37, 0x1

    goto :goto_ecc

    :cond_ef8
    move-object/from16 v1, v40

    move-object/from16 v4, v41

    goto :goto_ecc

    :cond_efd
    move-object/from16 v41, v4

    if-nez v37, :cond_f02

    goto :goto_eec

    :cond_f02
    :goto_f02
    if-eqz v38, :cond_f50

    move-object/from16 v1, v38

    check-cast v1, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 252
    invoke-virtual {v11, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v37, v10

    .line 253
    iget-object v10, v1, Lcom/xuannguyen/cmtoppo/core/RomImage;->entry:Ljava/lang/String;

    .line 254
    invoke-static {v4, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_f4c

    invoke-virtual {v11, v12}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v38

    cmp-long v4, v38, v34

    if-lez v4, :cond_f4c

    .line 255
    invoke-virtual {v11, v15}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v10, v22

    .line 256
    invoke-static {v4, v10, v4}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m$1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_f4c

    .line 257
    invoke-virtual {v11, v12}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v50

    invoke-virtual {v11, v15}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v54

    invoke-virtual/range {v54 .. v54}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v55, 0x2b

    const-wide/16 v52, 0x0

    move-object/from16 v49, v1

    invoke-static/range {v49 .. v55}, Lcom/xuannguyen/cmtoppo/core/RomImage;->copy$default(Lcom/xuannguyen/cmtoppo/core/RomImage;JJLjava/lang/String;I)Lcom/xuannguyen/cmtoppo/core/RomImage;

    move-result-object v1

    .line 258
    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v22, v10

    move-object/from16 v1, v36

    move-object/from16 v10, v37

    move-object/from16 v4, v41

    goto/16 :goto_eaf

    .line 259
    :cond_f4c
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 260
    :cond_f50
    invoke-static/range {v18 .. v18}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_f54
    move-object/from16 v37, v10

    move-object/from16 v10, v22

    .line 261
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    .line 262
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 263
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_f63
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_f80

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    move-object/from16 v22, v1

    move-object v1, v11

    check-cast v1, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 264
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/RomImage;->input:Ljava/lang/String;

    .line 265
    invoke-static {v1, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f7d

    .line 266
    invoke-virtual {v4, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_f7d
    move-object/from16 v1, v22

    goto :goto_f63

    .line 267
    :cond_f80
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_f89

    :cond_f86
    move-object/from16 v39, v9

    goto :goto_fd7

    .line 268
    :cond_f89
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v11, 0x0

    :goto_f8e
    if-ge v11, v1, :cond_f86

    invoke-virtual {v4, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v22

    add-int/lit8 v11, v11, 0x1

    move/from16 v36, v1

    move-object/from16 v1, v22

    check-cast v1, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 269
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v22

    if-nez v22, :cond_fd3

    move-object/from16 v22, v4

    .line 270
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v4

    move/from16 v38, v11

    const/4 v11, 0x0

    :goto_fab
    if-ge v11, v4, :cond_fd3

    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v39

    add-int/lit8 v11, v11, 0x1

    move/from16 v40, v4

    move-object/from16 v4, v39

    check-cast v4, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 271
    iget-object v4, v4, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    move-object/from16 v39, v9

    iget-object v9, v1, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 272
    invoke-static {v4, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_fce

    move-object/from16 v4, v22

    move/from16 v1, v36

    move/from16 v11, v38

    move-object/from16 v9, v39

    goto :goto_f8e

    :cond_fce
    move-object/from16 v9, v39

    move/from16 v4, v40

    goto :goto_fab

    :cond_fd3
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :goto_fd7
    move-object/from16 v9, v39

    goto :goto_fee

    .line 273
    :cond_fda
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_fde
    move-object/from16 v37, v10

    move-object/from16 v28, v6

    goto/16 :goto_e68

    :cond_fe4
    :goto_fe4
    move-object/from16 v37, v10

    move-object/from16 v10, v22

    move-object/from16 v6, v28

    move-object/from16 v28, v9

    .line 274
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    .line 275
    :goto_fee
    iput-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->archiveFiles:Ljava/util/List;

    .line 276
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isLiteProfile:Z

    if-eqz v1, :cond_1009

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v4, "liteTotalBytes"

    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v38

    cmp-long v1, v38, v34

    if-ltz v1, :cond_1005

    :cond_1000
    move-object v9, v14

    move-object v11, v15

    move-wide/from16 v14, v38

    goto :goto_1024

    :cond_1005
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_1009
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move-wide/from16 v38, v34

    :goto_100f
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1000

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/xuannguyen/cmtoppo/core/RomImage;

    move-object v9, v14

    move-object v11, v15

    .line 277
    iget-wide v14, v4, Lcom/xuannguyen/cmtoppo/core/RomImage;->bytes:J

    add-long v38, v38, v14

    move-object v14, v9

    move-object v15, v11

    goto :goto_100f

    .line 278
    :goto_1024
    iput-wide v14, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->totalBytes:J

    .line 279
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isLiteProfile:Z

    if-eqz v1, :cond_1092

    .line 280
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->ueLite:Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;

    if-eqz v1, :cond_108e

    .line 281
    iget v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->schema:I

    const/4 v14, 0x2

    if-ne v1, v14, :cond_108a

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_108a

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_108a

    .line 282
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/ProfileRegistry;->flowTitles:Ljava/util/Map;

    .line 283
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    invoke-interface {v1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1086

    .line 284
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    move-result v1

    if-nez v1, :cond_105e

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSuperSync()Z

    move-result v1

    if-eqz v1, :cond_105a

    goto :goto_105e

    :cond_105a
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 285
    :cond_105e
    :goto_105e
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->assetDirectory:Ljava/lang/String;

    const-string v2, "core(/[a-z0-9_]+)?"

    .line 286
    invoke-static {v2, v1, v1}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1082

    .line 287
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    move-result v1

    if-eqz v1, :cond_39a5

    sget-object v1, Lcom/xuannguyen/cmtoppo/core/OemProfilePolicy;->fields:Ljava/util/Set;

    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/OemProfilePolicy;->approvals(Lorg/json/JSONObject;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_107e

    goto/16 :goto_39a5

    :cond_107e
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 288
    :cond_1082
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 289
    :cond_1086
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 290
    :cond_108a
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 291
    :cond_108e
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 292
    :cond_1092
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->keepLayout:Z

    const-string v4, "system"

    const-string v14, "system_ext"

    const-string v15, "target"

    move/from16 v22, v1

    const-string v1, "exactFingerprint"

    move-object/from16 v36, v9

    const-string v9, "find_x10_pro_max"

    move-object/from16 v38, v11

    const-string v11, "preserveUserdata"

    move-object/from16 v39, v7

    const-string v7, "modem"

    move-object/from16 v40, v12

    const-string v12, "odm"

    move-object/from16 v41, v4

    const-string v4, "projectIds"

    move-object/from16 v42, v14

    const-string v14, "superBytes"

    move-object/from16 v43, v15

    const-string v15, "rootAsset"

    const-string v44, "Collection contains no element matching the predicate."

    const-string v45, "Collection contains more than one matching element."

    move-object/from16 v46, v1

    const-string v1, "async"

    move-object/from16 v47, v4

    const-string v4, "CN"

    move-object/from16 v49, v7

    const-string v7, "GLO"

    if-eqz v22, :cond_12ca

    move-object/from16 v22, v12

    .line 293
    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    invoke-static {v12, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_12c6

    iget-boolean v12, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-nez v12, :cond_12c6

    iget-boolean v12, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    if-nez v12, :cond_12c6

    .line 294
    sget-object v12, Lcom/xuannguyen/cmtoppo/core/RomProfile;->ULTRA_KEEP_PARENTS:Ljava/util/Map;

    move-object/from16 v50, v8

    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    invoke-interface {v12, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v51, v9

    const-string v9, "keepDataParent"

    invoke-virtual {v12, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_12c2

    .line 295
    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v9, "keepDataParentSha256"

    invoke-virtual {v8, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    .line 296
    invoke-static {v8, v10, v8}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m$1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_12be

    .line 297
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSourceRegion()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_1116

    const-wide v8, 0x494800000L

    goto :goto_111b

    :cond_1116
    const-wide v8, 0x4c3000000L

    .line 298
    :goto_111b
    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v12, v5}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v12

    move-wide/from16 v52, v8

    move-object/from16 v8, v27

    invoke-virtual {v12, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const-string v12, "preserve_userdata"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_12ba

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v5}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v9

    invoke-virtual {v9, v11}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_12ba

    .line 299
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-eqz v9, :cond_12b6

    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    move-result-wide v54

    cmp-long v9, v54, v52

    if-nez v9, :cond_12b6

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v14}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v54

    cmp-long v9, v54, v52

    if-nez v9, :cond_12b6

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetGroupBytes:Ljava/lang/Long;

    const-wide/32 v54, 0x400000

    sub-long v52, v52, v54

    if-eqz v9, :cond_12b6

    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    move-result-wide v54

    cmp-long v9, v54, v52

    if-nez v9, :cond_12b6

    .line 300
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetVersion:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_1173

    const-string v12, "PMA110_17.0.0.106(CN01)"

    goto :goto_1175

    :cond_1173
    const-string v12, "CPH2841_17.0.0.101(EX01)"

    :goto_1175
    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_12b2

    .line 301
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v12, "keepDataMaxSourcePatch"

    invoke-virtual {v9, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_1190

    const-string v12, "2026-09-01"

    goto :goto_1192

    :cond_1190
    const-string v12, "2026-10-01"

    :goto_1192
    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_12ae

    .line 302
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v9

    const/16 v12, 0x43

    if-gt v12, v9, :cond_12aa

    const/16 v12, 0x45

    if-ge v9, v12, :cond_12aa

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    if-eqz v9, :cond_11b1

    .line 303
    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    move-result v12

    if-eqz v12, :cond_11b1

    goto :goto_11ca

    .line 304
    :cond_11b1
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_11b5
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_11ca

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 305
    iget-object v12, v12, Lcom/xuannguyen/cmtoppo/core/RomImage;->input:Ljava/lang/String;

    .line 306
    invoke-static {v12, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_12aa

    goto :goto_11b5

    .line 307
    :cond_11ca
    :goto_11ca
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSourceRegion()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_11e6

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v6}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v9

    const-string v12, "cowReaderAbi"

    invoke-virtual {v9, v12}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v9

    const/16 v12, 0x11

    if-ne v9, v12, :cond_11e6

    const/4 v9, 0x1

    goto :goto_11e7

    :cond_11e6
    const/4 v9, 0x0

    .line 308
    :goto_11e7
    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v12, v13}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    if-eqz v9, :cond_11f4

    move/from16 v27, v9

    move-object/from16 v9, v30

    goto :goto_11fa

    :cond_11f4
    const-string v20, "userspace_cow_v2"

    move/from16 v27, v9

    move-object/from16 v9, v20

    :goto_11fa
    invoke-static {v12, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_12a6

    .line 309
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v12, v25

    invoke-virtual {v9, v12}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v9

    .line 310
    invoke-virtual {v9, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    if-eqz v27, :cond_1215

    const-string v20, "hybrid_v3"

    :goto_1210
    move-object/from16 v25, v11

    move-object/from16 v11, v20

    goto :goto_1218

    :cond_1215
    const-string v20, "target_boot"

    goto :goto_1210

    :goto_1218
    invoke-static {v12, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_12a2

    if-eqz v27, :cond_123f

    .line 311
    const-string v11, "sourceView"

    invoke-virtual {v9, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    const-string v12, "stock"

    invoke-static {v11, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_123b

    const-string v11, "deferredPackages"

    invoke-virtual {v9, v11}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v9

    invoke-virtual {v9}, Lorg/json/JSONArray;->length()I

    move-result v9

    if-nez v9, :cond_123b

    goto :goto_123f

    :cond_123b
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 312
    :cond_123f
    :goto_123f
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1259

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v11, "apexBootPolicy"

    invoke-virtual {v9, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const-string v11, "late_for_capex"

    invoke-static {v9, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_126d

    :cond_1259
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_129e

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v11, "apexBootPolicy"

    invoke-virtual {v9, v11}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v9

    if-nez v9, :cond_129e

    .line 313
    :cond_126d
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimLockUpgrade()Z

    move-result v9

    if-nez v9, :cond_127d

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueSetupHash:Ljava/lang/String;

    if-nez v9, :cond_129a

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getBootSetupRequired()Z

    move-result v9

    if-nez v9, :cond_129a

    :cond_127d
    move-object/from16 v27, v5

    move-object v12, v8

    move-object/from16 v52, v15

    move-object/from16 v15, v22

    move-object/from16 v9, v26

    move-object/from16 v26, v47

    move-object/from16 v8, v49

    move-object/from16 v22, v10

    move-object/from16 v47, v14

    move-object/from16 v14, v33

    move-object/from16 v10, v46

    move-object/from16 v46, v13

    move-object/from16 v13, v43

    move-object/from16 v43, v1

    goto/16 :goto_1bbd

    :cond_129a
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 314
    :cond_129e
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 315
    :cond_12a2
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 316
    :cond_12a6
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 317
    :cond_12aa
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 318
    :cond_12ae
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 319
    :cond_12b2
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 320
    :cond_12b6
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 321
    :cond_12ba
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 322
    :cond_12be
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 323
    :cond_12c2
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 324
    :cond_12c6
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_12ca
    move-object/from16 v50, v8

    move-object/from16 v51, v9

    move-object/from16 v22, v12

    move-object/from16 v12, v25

    move-object/from16 v8, v27

    move-object/from16 v25, v11

    .line 325
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    move-result v9

    if-nez v9, :cond_1719

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getFamilyKeep()Z

    move-result v9

    if-eqz v9, :cond_1719

    .line 326
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    const-string v11, "v2_x9_cn16_502_glo17_keep"

    invoke-static {v9, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1328

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceVersion:Ljava/lang/String;

    const-string v11, "PLJ110_16.0.10.502(CN01)"

    invoke-static {v9, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1328

    .line 327
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceKernel:Ljava/lang/String;

    const-string v11, "6.12.23-android16-5-g82efd98459a2-ab14457512-4k"

    invoke-static {v9, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1328

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const-string v11, "x9"

    invoke-static {v9, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1328

    .line 328
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rootHash:Ljava/lang/String;

    const-string v11, "61830ea88b8ef653c0e1f729d2ef792c32f5aef680b21ea8d7c13414bb4a955e"

    invoke-static {v9, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1328

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v15}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const-string v11, "core/x9_fixed.so"

    invoke-static {v9, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1328

    const/4 v9, 0x1

    goto :goto_1329

    :cond_1328
    const/4 v9, 0x0

    .line 329
    :goto_1329
    iget-object v11, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    const-string v12, "v2_x9_cn17_101_glo17_keep"

    invoke-static {v11, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_1359

    iget-object v11, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v11, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    invoke-static {v11, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_1359

    .line 330
    iget-object v11, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rootHash:Ljava/lang/String;

    const-string v12, "87163996077d1b4d69209549e65e4cee1e36cce85865fad01dd65840a3180a25"

    invoke-static {v11, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_1359

    iget-object v11, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v11, v15}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    const-string v12, "core/v2_x9_cn17_global170100/x9_fixed.so"

    invoke-static {v11, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_1359

    const/4 v11, 0x1

    goto :goto_135a

    :cond_1359
    const/4 v11, 0x0

    .line 331
    :goto_135a
    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    move/from16 v20, v9

    const-string v9, "v2_x9_glo17_100_full_keep"

    invoke-static {v12, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_138c

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_138c

    .line 332
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rootHash:Ljava/lang/String;

    const-string v12, "87163996077d1b4d69209549e65e4cee1e36cce85865fad01dd65840a3180a25"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_138c

    .line 333
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v15}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const-string v12, "core/v2_x9_glo17_global170100/x9_fixed.so"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_138c

    const/4 v9, 0x1

    goto :goto_138d

    :cond_138c
    const/4 v9, 0x0

    .line 334
    :goto_138d
    sget-object v12, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->x10KeepIds:Ljava/util/Set;

    move/from16 v27, v9

    .line 335
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    invoke-interface {v12, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_13cb

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v12, "rootSettleSeconds"

    invoke-virtual {v9, v12}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    move-result v9

    const/16 v12, 0x64

    if-ne v9, v12, :cond_13cb

    .line 336
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_13cb

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rootHash:Ljava/lang/String;

    const-string v12, "e445a348db6f0a8d89f9bde6f75e12527b6cd9ccddfaea254e8e81bb2cbb1a1e"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_13cb

    .line 337
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v15}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const-string v12, "core/x10_cos17_98260/x9_fixed.so"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_13cb

    const/4 v9, 0x1

    goto :goto_13cc

    :cond_13cb
    const/4 v9, 0x0

    .line 338
    :goto_13cc
    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    move/from16 v30, v9

    const-string v9, "v2_x8_cn16_500_glo17_keep"

    invoke-static {v12, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1412

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceVersion:Ljava/lang/String;

    const-string v12, "PKB110_16.0.10.500(CN01)"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1412

    .line 339
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceKernel:Ljava/lang/String;

    const-string v12, "6.6.118-android15-8-gebdfad32d749-ab15099304-4k"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1412

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1412

    .line 340
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rootHash:Ljava/lang/String;

    const-string v12, "9c247f79b4f309460ea4ce228cae4f75060d67fd9ac2806b4604b81e0eb6adbb"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1412

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v15}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const-string v12, "core/x8x8pro_98260_16_0810/x9_fixed.so"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1412

    const/4 v9, 0x1

    goto :goto_1413

    :cond_1412
    const/4 v9, 0x0

    .line 341
    :goto_1413
    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    move/from16 v52, v9

    const-string v9, "v2_x8pro_cn17_103_glo17_keep"

    invoke-static {v12, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1433

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceVersion:Ljava/lang/String;

    const-string v12, "PKC110_17.0.0.103(CN01)"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1433

    .line 342
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceFingerprint:Ljava/lang/String;

    const-string v12, "OPPO/PKC110/OP5A41L1:17/CP2A.260605.016/V.2ac7be7-47fd95-49f612:user/release-keys"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_1451

    .line 343
    :cond_1433
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    const-string v12, "v2_x8_cn17_120_glo17_keep"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1477

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceVersion:Ljava/lang/String;

    const-string v12, "PKB110_17.0.0.120(CN01)"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1477

    .line 344
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceFingerprint:Ljava/lang/String;

    const-string v12, "OPPO/PKB110/OP5A3DL1:17/CP2A.260605.016/V.239ff1d_2a7f44_288ed6:user/release-keys"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1477

    .line 345
    :cond_1451
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1477

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rootHash:Ljava/lang/String;

    const-string v12, "9bfc8cec461ba53640be9608f3de71b3b738a8a3aa608f7b6cb09b02ad6047e5"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1477

    .line 346
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v15}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const-string v12, "core/x8x8pro_98260_17/x9_fixed.so"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1477

    const/4 v9, 0x1

    goto :goto_1478

    :cond_1477
    const/4 v9, 0x0

    .line 347
    :goto_1478
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getRegionalGlo17()Z

    move-result v12

    if-eqz v12, :cond_14d8

    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    move/from16 v53, v9

    const-string v9, "v2_x8_glo17_121_vn_keep"

    invoke-static {v12, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1494

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceVersion:Ljava/lang/String;

    const-string v12, "CPH2651_17.0.0.121(EX01)"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_14a8

    .line 348
    :cond_1494
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    const-string v12, "v2_x8pro_glo17_101_th_keep"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_14da

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceVersion:Ljava/lang/String;

    const-string v12, "CPH2659_17.0.0.101(EX01)"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_14da

    .line 349
    :cond_14a8
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceKernel:Ljava/lang/String;

    const-string v12, "6.6.118-android15-8-gc4127a25dcf3-ab15863337-4k"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_14da

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_14da

    .line 350
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rootHash:Ljava/lang/String;

    const-string v12, "9bfc8cec461ba53640be9608f3de71b3b738a8a3aa608f7b6cb09b02ad6047e5"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_14da

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v15}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const-string v12, "core/x8x8pro_98260_17/x9_fixed.so"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_14da

    const/4 v9, 0x1

    goto :goto_14db

    :cond_14d8
    move/from16 v53, v9

    :cond_14da
    const/4 v9, 0x0

    .line 351
    :goto_14db
    const-string v12, "PMX110_17.0.1.202(CN01)"

    move/from16 v54, v9

    const-string v9, "CPH2913_17.0.1.201(EX01)"

    filled-new-array {v12, v9}, [Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v9

    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceVersion:Ljava/lang/String;

    invoke-interface {v9, v12}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v9

    .line 352
    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    move/from16 v55, v9

    const-string v9, "v2_x10pm_glo106_full_v2_keep"

    invoke-static {v12, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_1505

    .line 353
    sget-object v9, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->x10pmGlo201KeepIds:Ljava/util/Set;

    .line 354
    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    invoke-interface {v9, v12}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1535

    :cond_1505
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1535

    .line 355
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rootHash:Ljava/lang/String;

    if-eqz v55, :cond_1518

    const-string v12, "bd5a8e2218511304e6d7656c980fdea8bc13855b3403802d623659e3c185f0ea"

    goto :goto_151a

    :cond_1518
    const-string v12, "a93ffb4b4b1373ad713d6cff9b316e3bff787101bc663d66df8dd57a79c37481"

    :goto_151a
    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1535

    .line 356
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v15}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v55, :cond_152b

    const-string v12, "core/x10pm_cos17_201/x9_fixed.so"

    goto :goto_152d

    :cond_152b
    const-string v12, "core/x10pm_cos17_98260/x9_fixed.so"

    :goto_152d
    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1535

    const/4 v9, 0x1

    goto :goto_1536

    :cond_1535
    const/4 v9, 0x0

    .line 357
    :goto_1536
    sget-object v12, Lcom/xuannguyen/cmtoppo/core/ProfileRegistryKt;->familyKeepHashes:Ljava/util/Map;

    move/from16 v55, v9

    .line 358
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    invoke-interface {v12, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/util/Set;

    if-eqz v9, :cond_16f6

    move/from16 v56, v11

    iget-object v11, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    invoke-interface {v9, v11}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v9

    const/4 v11, 0x1

    if-ne v9, v11, :cond_16f6

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getKeepLab()Z

    move-result v9

    if-eqz v9, :cond_16f6

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getApprovalOnlyKeep()Z

    move-result v9

    if-nez v9, :cond_1563

    if-eqz v30, :cond_16f6

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getQrKeep()Z

    move-result v9

    if-eqz v9, :cond_16f6

    .line 359
    :cond_1563
    iget-boolean v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->artTrial:Z

    if-eqz v9, :cond_157b

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    const-string v11, "v2_x10pm_glo106_full_v2_keep"

    invoke-static {v9, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_157b

    .line 360
    sget-object v9, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->x10pmGlo201KeepIds:Ljava/util/Set;

    .line 361
    iget-object v11, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    invoke-interface {v9, v11}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_16f6

    :cond_157b
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetBootArt()Z

    move-result v9

    if-eqz v9, :cond_16f6

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicCloneUsers()Z

    move-result v9

    if-eqz v9, :cond_16f6

    iget-boolean v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->manualRoot:Z

    if-nez v9, :cond_15a1

    if-nez v52, :cond_15a1

    if-nez v20, :cond_15a1

    if-nez v56, :cond_15a1

    if-nez v27, :cond_15a1

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getN6Preload()Z

    move-result v9

    if-nez v9, :cond_15a1

    if-nez v30, :cond_15a1

    if-nez v55, :cond_15a1

    if-nez v53, :cond_15a1

    if-eqz v54, :cond_16f6

    .line 362
    :cond_15a1
    sget-object v9, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->x10pmGlo201KeepIds:Ljava/util/Set;

    .line 363
    iget-object v11, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    invoke-interface {v9, v11}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1635

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    move-object/from16 v11, v51

    invoke-static {v9, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1631

    iget-boolean v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->artTrial:Z

    if-nez v9, :cond_15de

    iget v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtimeRevision:I

    const/4 v12, 0x4

    if-ne v9, v12, :cond_1631

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v12, "releaseStatus"

    invoke-virtual {v9, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    move-object/from16 v27, v5

    const-string v5, "v2_x10pm_glo201_full_keep"

    invoke-static {v12, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_15d5

    const-string v5, "accepted"

    goto :goto_15d7

    :cond_15d5
    const-string v5, "pending_hardware"

    :goto_15d7
    invoke-static {v9, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1631

    goto :goto_15e0

    :cond_15de
    move-object/from16 v27, v5

    :goto_15e0
    if-eqz v55, :cond_1631

    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetVersion:Ljava/lang/String;

    const-string v9, "CPH2913_17.0.1.201(EX01)"

    invoke-static {v5, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1631

    .line 364
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    const/16 v9, 0x2c

    if-ne v5, v9, :cond_1631

    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->replacements:Ljava/util/Map;

    invoke-interface {v5}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v5

    move-object/from16 v12, v22

    move-object/from16 v9, v49

    move-object/from16 v22, v10

    move-object/from16 v10, v48

    filled-new-array {v12, v9, v10}, [Ljava/lang/String;

    move-result-object v20

    move-object/from16 v30, v12

    invoke-static/range {v20 .. v20}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v12

    invoke-static {v5, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1631

    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v12, v33

    invoke-virtual {v5, v12}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v5

    move-object/from16 v51, v11

    move-object/from16 v11, v47

    invoke-virtual {v5, v11}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v5

    invoke-virtual {v5}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v5

    const-string v12, "[\"26015\"]"

    invoke-static {v5, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1631

    goto :goto_1641

    .line 365
    :cond_1631
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_1635
    move-object/from16 v27, v5

    move-object/from16 v30, v22

    move-object/from16 v11, v47

    move-object/from16 v9, v49

    move-object/from16 v22, v10

    move-object/from16 v10, v48

    .line 366
    :goto_1641
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getInstallCommittedCompletion()Z

    move-result v5

    if-eqz v5, :cond_16f2

    iget-boolean v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-nez v5, :cond_16f2

    iget-boolean v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    if-nez v5, :cond_16f2

    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-nez v5, :cond_16f2

    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->recoveryPolicy:Lorg/json/JSONObject;

    if-nez v5, :cond_16f2

    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    if-eqz v5, :cond_1662

    .line 367
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v12

    if-eqz v12, :cond_1662

    goto :goto_167b

    .line 368
    :cond_1662
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_1666
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_167b

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 369
    iget-object v12, v12, Lcom/xuannguyen/cmtoppo/core/RomImage;->input:Ljava/lang/String;

    .line 370
    invoke-static {v12, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_16f2

    goto :goto_1666

    .line 371
    :cond_167b
    :goto_167b
    new-instance v5, Lorg/json/JSONObject;

    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContract:Ljava/lang/String;

    invoke-direct {v5, v12}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 372
    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v48, v10

    const-string v10, "originPolicy"

    invoke-virtual {v12, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const-string v12, "attested_cn_factory_ids"

    invoke-static {v10, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_16ee

    const-string v10, "originPolicy"

    invoke-virtual {v5, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v47, v14

    const-string v14, "originPolicy"

    invoke-virtual {v12, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-static {v10, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_16ee

    const-string v10, "qualificationSha256"

    invoke-virtual {v5, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v12, "familyProofSha256"

    invoke-virtual {v10, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-static {v5, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_16ee

    .line 373
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v10, v46

    invoke-virtual {v5, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceFingerprint:Ljava/lang/String;

    invoke-static {v5, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_16ea

    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceFingerprint:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-lez v5, :cond_16ea

    move-object v12, v8

    move-object v8, v9

    move-object/from16 v46, v13

    move-object/from16 v52, v15

    move-object/from16 v9, v26

    move-object/from16 v15, v30

    move-object/from16 v14, v33

    move-object/from16 v13, v43

    :goto_16e4
    move-object/from16 v43, v1

    :goto_16e6
    move-object/from16 v26, v11

    goto/16 :goto_1bbd

    :cond_16ea
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 374
    :cond_16ee
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 375
    :cond_16f2
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 376
    :cond_16f6
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    invoke-interface {v12, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const-string v3, " hash="

    const-string v4, " expected="

    .line 377
    const-string v5, "family keep rejected id="

    invoke-static {v5, v1, v3, v0, v4}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    .line 378
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 379
    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1719
    move-object/from16 v27, v5

    move-object/from16 v5, v22

    move-object/from16 v11, v47

    move-object/from16 v9, v49

    move-object/from16 v22, v10

    move-object/from16 v47, v14

    move-object/from16 v14, v33

    move-object/from16 v10, v46

    .line 380
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    move-result v33

    if-nez v33, :cond_1bae

    move-object/from16 v49, v9

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v33, v5

    move-object/from16 v5, v20

    invoke-virtual {v9, v5}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v9

    if-nez v9, :cond_175d

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v13}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    move-object/from16 v20, v8

    move-object/from16 v8, v30

    invoke-static {v9, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_174e

    goto :goto_1761

    :cond_174e
    move-object/from16 v46, v13

    move-object/from16 v52, v15

    move-object/from16 v12, v20

    move-object/from16 v9, v26

    move-object/from16 v15, v33

    move-object/from16 v13, v43

    move-object/from16 v8, v49

    goto :goto_16e4

    :cond_175d
    move-object/from16 v20, v8

    move-object/from16 v8, v30

    .line 381
    :goto_1761
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v9, "coloros17_v1"

    invoke-static {v5, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1baa

    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    move-object/from16 v9, v26

    invoke-static {v5, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1baa

    .line 382
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v5, v14}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v5

    invoke-virtual {v5, v11}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v5

    move-object/from16 v30, v8

    invoke-virtual {v5}, Lorg/json/JSONArray;->length()I

    move-result v8

    move-object/from16 v26, v11

    const/4 v11, 0x1

    if-ne v8, v11, :cond_1ba6

    const/4 v11, 0x0

    invoke-virtual {v5, v11}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    move-result-object v5

    const-string v8, "24081"

    invoke-static {v5, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1ba6

    .line 383
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    const-string v8, "v2_x9pro_[a-z0-9_]+_keep"

    .line 384
    invoke-static {v8, v5, v5}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_1ba2

    .line 385
    filled-new-array {v4, v7}, [Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v5

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSourceRegion()Ljava/lang/String;

    move-result-object v8

    invoke-interface {v5, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1ba2

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1ba2

    .line 386
    iget-boolean v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-nez v5, :cond_1b9e

    iget-boolean v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    if-nez v5, :cond_1b9e

    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-nez v5, :cond_1b9e

    iget-boolean v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->userspaceCow:Z

    if-nez v5, :cond_17d7

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    move-result v5

    if-eqz v5, :cond_1b9e

    .line 387
    :cond_17d7
    const-string v5, "v2_x9pro_glo16_400_glo17_102_keep"

    const-string v8, "v2_x9pro_glo16_500_glo17_102_keep"

    filled-new-array {v5, v8}, [Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v5

    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    invoke-interface {v5, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1813

    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v5, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v8, "x9"

    invoke-static {v5, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1813

    .line 388
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rootHash:Ljava/lang/String;

    const-string v8, "61830ea88b8ef653c0e1f729d2ef792c32f5aef680b21ea8d7c13414bb4a955e"

    invoke-static {v5, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1813

    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v5, v15}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v8, "core/x9_fixed.so"

    invoke-static {v5, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1813

    const/4 v5, 0x1

    goto :goto_1814

    :cond_1813
    const/4 v5, 0x0

    .line 389
    :goto_1814
    const-string v8, "manual"

    filled-new-array {v8, v1}, [Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v8

    iget-object v11, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v11, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    invoke-interface {v8, v11}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_1831

    if-eqz v5, :cond_182d

    goto :goto_1831

    :cond_182d
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 390
    :cond_1831
    :goto_1831
    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v8, v13}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    move-result v11

    if-eqz v11, :cond_1840

    const-string v11, "oem_update_engine"

    goto :goto_184b

    :cond_1840
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPro16Keep()Z

    move-result v11

    if-eqz v11, :cond_1849

    const-string v11, "userspace_cow_v2"

    goto :goto_184b

    :cond_1849
    move-object/from16 v11, v30

    :goto_184b
    invoke-static {v8, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_1b9a

    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v11, "apexBootPolicy"

    invoke-virtual {v8, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const-string v11, "late_for_capex"

    invoke-static {v8, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_1b9a

    .line 391
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPro16Keep()Z

    move-result v8

    if-eqz v8, :cond_1a75

    .line 392
    sget-object v8, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->pro16KeepVersions:Ljava/util/Map;

    .line 393
    iget-object v11, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    invoke-static {v8, v11}, Lkotlin/collections/MapsKt__MapsKt;->getValue(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    iget-object v11, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v11, v6}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v11

    move/from16 v30, v5

    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    move-object/from16 v46, v13

    const-string v13, "v2_x9pro_cn16_400_glo17_102_keep"

    invoke-static {v5, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    .line 394
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getKeepLab()Z

    move-result v13

    if-eqz v13, :cond_1a71

    iget-boolean v13, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->artTrial:Z

    if-nez v13, :cond_1a71

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicCloneUsers()Z

    move-result v13

    if-eqz v13, :cond_1a71

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getApprovalOnlyKeep()Z

    move-result v13

    if-eqz v13, :cond_1a71

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getInstallCommittedCompletion()Z

    move-result v13

    if-eqz v13, :cond_1a71

    iget-boolean v13, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->manualRoot:Z

    if-nez v13, :cond_18a5

    if-eqz v30, :cond_1a71

    :cond_18a5
    iget-object v13, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    move/from16 v30, v5

    if-eqz v5, :cond_18ae

    move-object/from16 v5, p5

    goto :goto_18b0

    :cond_18ae
    move-object/from16 v5, v24

    :goto_18b0
    invoke-static {v13, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1a71

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSourceRegion()Ljava/lang/String;

    move-result-object v5

    if-eqz v30, :cond_18be

    move-object v13, v4

    goto :goto_18bf

    :cond_18be
    move-object v13, v7

    :goto_18bf
    invoke-static {v5, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1a71

    .line 395
    const-string v5, "versionMin"

    invoke-virtual {v11, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1a6d

    const-string v5, "versionMax"

    invoke-virtual {v11, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1a6d

    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceVersion:Ljava/lang/String;

    if-eqz v30, :cond_18ec

    const-string v13, "PLG110_"

    move-object/from16 v52, v15

    const-string v15, "(CN01)"

    .line 396
    :goto_18e7
    invoke-static {v13, v8, v15}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    goto :goto_18f3

    :cond_18ec
    move-object/from16 v52, v15

    .line 397
    const-string v13, "CPH2791_"

    const-string v15, "(EX01)"

    goto :goto_18e7

    :goto_18f3
    invoke-static {v5, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1a6d

    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v5, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceFingerprint:Ljava/lang/String;

    invoke-static {v5, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1a6d

    if-nez v30, :cond_191c

    .line 398
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->packageRetentionPolicy:Ljava/lang/String;

    const-string v8, "data_apps_user_v2"

    invoke-static {v5, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1914

    goto :goto_191c

    :cond_1914
    move-object/from16 v8, v42

    move-object/from16 v13, v43

    move-object/from16 v43, v1

    goto/16 :goto_1a0e

    .line 399
    :cond_191c
    :goto_191c
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v8, "identityLoaders"

    invoke-virtual {v5, v8}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v5

    .line 400
    invoke-virtual {v5, v6}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v8

    move-object/from16 v13, v43

    invoke-virtual {v5, v13}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v15

    move-object/from16 v30, v5

    .line 401
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->packageRetentionPolicy:Ljava/lang/String;

    move-object/from16 v43, v1

    const-string v1, "data_apps_user_v2"

    invoke-static {v5, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1a69

    iget v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtimeRevision:I

    const/4 v5, 0x5

    if-eq v1, v5, :cond_1947

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getRegionalGlo17()Z

    move-result v1

    if-eqz v1, :cond_1a69

    :cond_1947
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    if-eqz v1, :cond_1952

    .line 402
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_1952

    goto :goto_196b

    .line 403
    :cond_1952
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1956
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_196b

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 404
    iget-object v5, v5, Lcom/xuannguyen/cmtoppo/core/RomImage;->input:Ljava/lang/String;

    .line 405
    invoke-static {v5, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1a69

    goto :goto_1956

    .line 406
    :cond_196b
    :goto_196b
    const-string v1, "firmware"

    invoke-virtual {v8, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceVersion:Ljava/lang/String;

    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1a65

    const-string v1, "fingerprint"

    invoke-virtual {v8, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceFingerprint:Ljava/lang/String;

    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1a65

    .line 407
    const-string v1, "firmware"

    invoke-virtual {v15, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetVersion:Ljava/lang/String;

    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1a65

    const-string v1, "fingerprint"

    invoke-virtual {v15, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetFingerprint:Ljava/lang/String;

    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1a65

    .line 408
    const-string v1, "systemExt"

    invoke-virtual {v15, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    .line 409
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    move-object/from16 v15, p3

    const/4 v8, 0x0

    :goto_19b2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v53

    if-eqz v53, :cond_19e3

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v53

    move-object/from16 v54, v5

    .line 410
    move-object/from16 v5, v53

    check-cast v5, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 411
    iget-object v5, v5, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    move/from16 v55, v8

    move-object/from16 v8, v42

    .line 412
    invoke-static {v5, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_19dc

    if-nez v55, :cond_19d8

    move-object/from16 v42, v8

    move-object/from16 v15, v53

    move-object/from16 v5, v54

    const/4 v8, 0x1

    goto :goto_19b2

    .line 413
    :cond_19d8
    invoke-static/range {v45 .. v45}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_19dc
    move-object/from16 v42, v8

    move-object/from16 v5, v54

    move/from16 v8, v55

    goto :goto_19b2

    :cond_19e3
    move/from16 v55, v8

    move-object/from16 v8, v42

    if-eqz v55, :cond_1a61

    .line 414
    check-cast v15, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 415
    iget-object v5, v15, Lcom/xuannguyen/cmtoppo/core/RomImage;->hash:Ljava/lang/String;

    .line 416
    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1a65

    .line 417
    new-instance v1, Lorg/json/JSONObject;

    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContract:Ljava/lang/String;

    invoke-direct {v1, v5}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v5, "identityLoaders"

    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual/range {v30 .. v30}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1a65

    .line 418
    :goto_1a0e
    const-string v1, "cowReaderAbi"

    invoke-virtual {v11, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v1

    const/16 v5, 0x10

    if-ne v1, v5, :cond_1a5d

    const-string v1, "protobufAbi"

    invoke-virtual {v11, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v5, "legacy_arena"

    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1a5d

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v5, "snapshotLibrarySha256"

    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v5, "2969ceb09a654225ce1abcbacafb2e3b5dc18d55ff30b5aad9f2c896b8f20c79"

    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1a5d

    .line 419
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->artPolicy:Lorg/json/JSONObject;

    if-eqz v1, :cond_1a59

    const-string v5, "sourceSdk"

    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v1

    const/16 v5, 0x24

    if-ne v1, v5, :cond_1a59

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->artPolicy:Lorg/json/JSONObject;

    const-string v5, "targetSdk"

    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v1

    const/16 v5, 0x25

    if-ne v1, v5, :cond_1a59

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->cloneUserPolicy:Lorg/json/JSONObject;

    if-eqz v1, :cond_1a59

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->recoveryPolicy:Lorg/json/JSONObject;

    if-nez v1, :cond_1a59

    goto :goto_1a7f

    :cond_1a59
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 420
    :cond_1a5d
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 421
    :cond_1a61
    invoke-static/range {v44 .. v44}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m(Ljava/lang/String;)V

    throw p3

    .line 422
    :cond_1a65
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 423
    :cond_1a69
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 424
    :cond_1a6d
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 425
    :cond_1a71
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_1a75
    move-object/from16 v46, v13

    move-object/from16 v52, v15

    move-object/from16 v8, v42

    move-object/from16 v13, v43

    move-object/from16 v43, v1

    .line 426
    :goto_1a7f
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetBootArt()Z

    move-result v1

    if-nez v1, :cond_1a9e

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v1, v12}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    move-object/from16 v12, v20

    invoke-virtual {v1, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v5, "hybrid_v3"

    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1a9a

    goto :goto_1aa0

    :cond_1a9a
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_1a9e
    move-object/from16 v12, v20

    .line 427
    :goto_1aa0
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetVersion:Ljava/lang/String;

    const-string v5, "CPH2791_17.0.0.102(EX01)"

    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1b96

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    const/16 v5, 0x31

    if-ne v1, v5, :cond_1b96

    .line 428
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getRegionalGlo17()Z

    move-result v1

    if-nez v1, :cond_1b07

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    .line 429
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move-object/from16 v11, p3

    const/4 v5, 0x0

    :goto_1ac3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_1aee

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    move-object/from16 v20, v1

    .line 430
    move-object v1, v15

    check-cast v1, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 431
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    move/from16 v30, v5

    .line 432
    const-string v5, "my_preload"

    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1ae9

    if-nez v30, :cond_1ae5

    move-object v11, v15

    move-object/from16 v1, v20

    const/4 v5, 0x1

    goto :goto_1ac3

    .line 433
    :cond_1ae5
    invoke-static/range {v45 .. v45}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_1ae9
    move-object/from16 v1, v20

    move/from16 v5, v30

    goto :goto_1ac3

    :cond_1aee
    move/from16 v30, v5

    if-eqz v30, :cond_1b03

    .line 434
    check-cast v11, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 435
    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/RomImage;->hash:Ljava/lang/String;

    .line 436
    const-string v5, "fe2e299d4b46cfd7255c8f2effac60aaf982bd1a3603ca51316eb66ef5ddc5e2"

    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1aff

    goto :goto_1b07

    :cond_1aff
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 437
    :cond_1b03
    invoke-static/range {v44 .. v44}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m(Ljava/lang/String;)V

    throw p3

    .line 438
    :cond_1b07
    :goto_1b07
    const-string v1, "9a7824a772401dc560e2feed4a7412b20c9629068c2ee95824279293e94e9d35"

    move-object/from16 v5, v41

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    .line 439
    const-string v11, "02615a4b09723328f937d777502dfb3d0097c523ac83cf090c569ffdeaa5546c"

    move-object/from16 v15, v33

    invoke-static {v15, v11}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v11

    .line 440
    const-string v5, "caf4113e8b0f374e48bddf1aa95e8560eb7a2fc3ad380fed234fe4ced4cef30e"

    move-object/from16 v42, v8

    move-object/from16 v8, v49

    invoke-static {v8, v5}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v5

    filled-new-array {v1, v11, v5}, [Lkotlin/Pair;

    move-result-object v1

    .line 441
    invoke-static {v1}, Lkotlin/collections/MapsKt__MapsKt;->mapOf([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1b31
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1bbd

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    move-object/from16 v20, v1

    .line 442
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    .line 443
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move-object/from16 v33, p3

    const/16 v30, 0x0

    :goto_1b55
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v49

    if-eqz v49, :cond_1b7d

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v49

    move-object/from16 v53, v1

    .line 444
    move-object/from16 v1, v49

    check-cast v1, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 445
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 446
    invoke-static {v1, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1b7a

    if-nez v30, :cond_1b76

    move-object/from16 v33, v49

    move-object/from16 v1, v53

    const/16 v30, 0x1

    goto :goto_1b55

    .line 447
    :cond_1b76
    invoke-static/range {v45 .. v45}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_1b7a
    move-object/from16 v1, v53

    goto :goto_1b55

    :cond_1b7d
    if-eqz v30, :cond_1b92

    .line 448
    move-object/from16 v1, v33

    check-cast v1, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 449
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/RomImage;->hash:Ljava/lang/String;

    .line 450
    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1b8e

    move-object/from16 v1, v20

    goto :goto_1b31

    :cond_1b8e
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 451
    :cond_1b92
    invoke-static/range {v44 .. v44}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m(Ljava/lang/String;)V

    throw p3

    .line 452
    :cond_1b96
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 453
    :cond_1b9a
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 454
    :cond_1b9e
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 455
    :cond_1ba2
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 456
    :cond_1ba6
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 457
    :cond_1baa
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_1bae
    move-object v12, v8

    move-object v8, v9

    move-object/from16 v46, v13

    move-object/from16 v52, v15

    move-object/from16 v9, v26

    move-object/from16 v13, v43

    move-object/from16 v43, v1

    move-object v15, v5

    goto/16 :goto_16e6

    .line 458
    :cond_1bbd
    :goto_1bbd
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v5, "optionalSourceOki"

    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1bd8

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v5, "optionalSourceOki"

    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    instance-of v1, v1, Ljava/lang/Boolean;

    if-eqz v1, :cond_1bd4

    goto :goto_1bd8

    :cond_1bd4
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 459
    :cond_1bd8
    :goto_1bd8
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v5, "optionalSourceOki"

    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1bf5

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceNames:Ljava/util/List;

    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->lastOrNull(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    const-string v5, "system_dlkm_oki"

    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1bf1

    goto :goto_1bf5

    :cond_1bf1
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 460
    :cond_1bf5
    :goto_1bf5
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOptionalSourceOki()Z

    move-result v1

    if-eqz v1, :cond_1c7c

    .line 461
    const-string v1, "find_x9"

    const-string v5, "oneplus_15"

    move-object/from16 v11, p2

    filled-new-array {v1, v9, v11, v5}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    invoke-interface {v1, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1c78

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceNames:Ljava/util/List;

    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->lastOrNull(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    const-string v5, "system_dlkm_oki"

    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1c78

    .line 462
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    .line 463
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 464
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1c2a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v20

    if-eqz v20, :cond_1c51

    move-object/from16 p2, v1

    invoke-interface/range {p2 .. p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v20, v11

    move-object v11, v1

    check-cast v11, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 465
    iget-object v11, v11, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    move-object/from16 v30, v9

    .line 466
    const-string v9, "system_dlkm_oki"

    invoke-static {v11, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1c4a

    .line 467
    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1c4a
    move-object/from16 v1, p2

    move-object/from16 v11, v20

    move-object/from16 v9, v30

    goto :goto_1c2a

    :cond_1c51
    move-object/from16 v30, v9

    move-object/from16 v20, v11

    .line 468
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1c5c

    goto :goto_1c80

    .line 469
    :cond_1c5c
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v9, 0x0

    :goto_1c61
    if-ge v9, v1, :cond_1c80

    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    add-int/lit8 v9, v9, 0x1

    check-cast v11, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 470
    iget-object v11, v11, Lcom/xuannguyen/cmtoppo/core/RomImage;->input:Ljava/lang/String;

    .line 471
    invoke-static {v11, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_1c74

    goto :goto_1c61

    :cond_1c74
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 472
    :cond_1c78
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_1c7c
    move-object/from16 v20, p2

    move-object/from16 v30, v9

    .line 473
    :cond_1c80
    :goto_1c80
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->managesTargetPreloader:Z

    if-eqz v1, :cond_1fad

    .line 474
    iget v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtimeRevision:I

    const/4 v11, 0x1

    if-gt v11, v1, :cond_1fa9

    const v5, 0xf4241

    if-ge v1, v5, :cond_1fa9

    .line 475
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v5, "bootChain"

    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    .line 476
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    const-string v9, "find_x8"

    invoke-static {v5, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    .line 477
    const-string v9, "find_x8"

    const-string v11, "find_x8_pro"

    filled-new-array {v9, v11}, [Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v9

    iget-object v11, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    invoke-interface {v9, v11}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1fa5

    iget-boolean v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-nez v9, :cond_1cbc

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getFamilyKeep()Z

    move-result v9

    if-eqz v9, :cond_1fa5

    :cond_1cbc
    iget-boolean v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    if-nez v9, :cond_1fa5

    if-nez v5, :cond_1cce

    .line 478
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getFamilyKeep()Z

    move-result v9

    if-eqz v9, :cond_1cc9

    goto :goto_1cce

    :cond_1cc9
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getInlineCapacityGuard()Z

    move-result v9

    goto :goto_1cd5

    :cond_1cce
    :goto_1cce
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-nez v9, :cond_1cd4

    const/4 v9, 0x1

    goto :goto_1cd5

    :cond_1cd4
    const/4 v9, 0x0

    :goto_1cd5
    if-eqz v9, :cond_1fa1

    .line 479
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v14}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v9

    move-object/from16 v11, v26

    invoke-virtual {v9, v11}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v9

    invoke-virtual {v9}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v9

    if-eqz v5, :cond_1cf0

    const-string v26, "[\"23101\"]"

    :goto_1ceb
    move/from16 p2, v5

    move-object/from16 v5, v26

    goto :goto_1cf3

    :cond_1cf0
    const-string v26, "[\"23105\"]"

    goto :goto_1ceb

    :goto_1cf3
    invoke-static {v9, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1f9d

    .line 480
    const-string v5, "partitionBytes"

    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v53

    const-wide/32 v55, 0x3ff000

    cmp-long v5, v53, v55

    if-nez v5, :cond_1f99

    .line 481
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    .line 482
    const-string v9, "pair"

    invoke-virtual {v1, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v5, :cond_1d1d

    const-string v26, "cn16"

    :goto_1d18
    move/from16 v33, v5

    move-object/from16 v5, v26

    goto :goto_1d20

    :cond_1d1d
    const-string v26, "global17"

    goto :goto_1d18

    :goto_1d20
    invoke-static {v9, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1f95

    if-eqz p2, :cond_1d2f

    if-nez v33, :cond_1d2b

    goto :goto_1d2f

    .line 483
    :cond_1d2b
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 484
    :cond_1d2f
    :goto_1d2f
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetVersion:Ljava/lang/String;

    if-eqz p2, :cond_1d36

    const-string v9, "CPH2651_17.0.0.121(EX01)"

    goto :goto_1d3d

    :cond_1d36
    if-eqz v33, :cond_1d3b

    const-string v9, "PKC110_16.0.10.500(CN01)"

    goto :goto_1d3d

    :cond_1d3b
    const-string v9, "CPH2659_17.0.0.101(EX01)"

    :goto_1d3d
    invoke-static {v5, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1f91

    .line 485
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getFamilyKeep()Z

    move-result v5

    if-eqz v5, :cond_1dc2

    .line 486
    invoke-virtual {v1, v13}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v5

    if-nez v33, :cond_1dbe

    .line 487
    invoke-virtual {v1, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    move-object/from16 v26, v4

    const-string v4, "target_preloader_v1"

    invoke-static {v9, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1dbe

    move-object/from16 v4, v31

    invoke-virtual {v5, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    move-object/from16 v31, v6

    const-string v6, "glo17"

    invoke-static {v9, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1dbe

    const-string v6, "rom"

    invoke-virtual {v5, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetVersion:Ljava/lang/String;

    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1dbe

    move-object/from16 v5, v23

    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v6

    invoke-virtual {v6}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v6

    const-string v9, "[\"glo17\"]"

    invoke-static {v6, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1dbe

    .line 488
    new-instance v6, Lorg/json/JSONObject;

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContract:Ljava/lang/String;

    invoke-direct {v6, v9}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v9, "bootChain"

    invoke-virtual {v6, v9}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v6

    invoke-virtual {v6}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1dba

    move-object/from16 v53, v2

    move-object/from16 v49, v8

    move-object/from16 v54, v10

    move-object/from16 v23, v13

    move-object/from16 v13, v38

    move-object/from16 v9, v40

    move-object/from16 v40, v3

    :goto_1db6
    move-object/from16 v38, v15

    goto/16 :goto_1fc7

    :cond_1dba
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 489
    :cond_1dbe
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_1dc2
    move-object/from16 v26, v4

    move-object/from16 v5, v23

    move-object/from16 v4, v31

    move-object/from16 v31, v6

    if-nez v33, :cond_1dda

    if-eqz p2, :cond_1dec

    .line 490
    invoke-virtual {v1, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v9, "preserve_preloader_v1"

    invoke-static {v6, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1dec

    :cond_1dda
    move-object/from16 v53, v2

    move-object/from16 v49, v8

    move-object/from16 v54, v10

    move-object/from16 v23, v13

    move-object/from16 v13, v38

    move-object/from16 v9, v40

    move-object/from16 v40, v3

    move-object/from16 v38, v15

    goto/16 :goto_1f53

    .line 491
    :cond_1dec
    invoke-virtual {v1, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v9, "target_preloader_v1"

    invoke-static {v6, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1f4f

    .line 492
    invoke-virtual {v1, v13}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v6

    .line 493
    invoke-virtual {v6, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    move-object/from16 v23, v13

    const-string v13, "cn17"

    invoke-static {v9, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1f4b

    move-object/from16 v9, v40

    .line 494
    invoke-virtual {v6, v9}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v53

    const-wide/32 v55, 0x10d000

    cmp-long v13, v53, v55

    if-nez v13, :cond_1f47

    move-object/from16 v49, v8

    move-object/from16 v13, v38

    .line 495
    invoke-virtual {v6, v13}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    if-eqz p2, :cond_1e28

    const-string v33, "24c532e6baf0659bff1e37669b71879f2d772024b4b39b1c36d666d59ae38f74"

    :goto_1e23
    move-object/from16 v38, v15

    move-object/from16 v15, v33

    goto :goto_1e2b

    :cond_1e28
    const-string v33, "7fff37158f4282ee572a9fea2a4871d4869ce19c135ae3e1d989c560268f6f25"

    goto :goto_1e23

    :goto_1e2b
    invoke-static {v8, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_1f43

    .line 496
    const-string v8, "asset"

    invoke-virtual {v6, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    if-eqz p2, :cond_1e3c

    const-string v15, "x8"

    goto :goto_1e3e

    :cond_1e3c
    const-string v15, "x8pro"

    :goto_1e3e
    invoke-virtual {v6, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    move-object/from16 v40, v3

    const-string v3, "_preloader_"

    move-object/from16 v53, v2

    const-string v2, ".img"

    move-object/from16 v54, v10

    .line 497
    const-string v10, "core/catalog/images/"

    invoke-static {v10, v15, v3, v6, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 498
    invoke-static {v8, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1f3f

    .line 499
    const-string v2, "recognized"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v2

    .line 500
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    move-result v3

    const/4 v6, 0x4

    if-ne v3, v6, :cond_1f3b

    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    move-result v3

    const/4 v10, 0x0

    invoke-static {v10, v3}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    move-result-object v3

    .line 501
    new-instance v6, Ljava/util/ArrayList;

    invoke-static {v3}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    move-result v8

    invoke-direct {v6, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 502
    invoke-virtual {v3}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1e7b
    move-object v8, v3

    check-cast v8, Lkotlin/ranges/IntProgressionIterator;

    invoke-virtual {v8}, Lkotlin/ranges/IntProgressionIterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_1e94

    invoke-virtual {v8}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    move-result v8

    .line 503
    invoke-virtual {v2, v8}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v8

    invoke-virtual {v8, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    .line 504
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1e7b

    .line 505
    :cond_1e94
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->toSet(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v3

    const-string v6, "glo16"

    const-string v8, "glo17"

    const-string v10, "cn16"

    const-string v15, "cn17"

    filled-new-array {v10, v15, v6, v8}, [Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v6

    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1f3b

    if-eqz p2, :cond_1fc7

    .line 506
    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v1

    invoke-virtual {v1}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v3, "[\"cn17\",\"glo17\"]"

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1f37

    .line 507
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    move-result v1

    const/4 v10, 0x0

    invoke-static {v10, v1}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    move-result-object v1

    .line 508
    new-instance v3, Ljava/util/ArrayList;

    invoke-static {v1}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    move-result v6

    invoke-direct {v3, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 509
    invoke-virtual {v1}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1ed6
    move-object v6, v1

    check-cast v6, Lkotlin/ranges/IntProgressionIterator;

    invoke-virtual {v6}, Lkotlin/ranges/IntProgressionIterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_1ee3

    .line 510
    invoke-static {v6, v2, v3}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Lkotlin/ranges/IntProgressionIterator;Lorg/json/JSONArray;Ljava/util/ArrayList;)V

    goto :goto_1ed6

    .line 511
    :cond_1ee3
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v1

    move-object/from16 v8, p3

    const/4 v2, 0x0

    const/4 v6, 0x0

    :goto_1eeb
    if-ge v6, v1, :cond_1f12

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    add-int/lit8 v6, v6, 0x1

    .line 512
    move-object v15, v10

    check-cast v15, Lorg/json/JSONObject;

    .line 513
    invoke-virtual {v15, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    move/from16 p1, v1

    const-string v1, "glo17"

    invoke-static {v15, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1f0f

    if-nez v2, :cond_1f0b

    move/from16 v1, p1

    move-object v8, v10

    const/4 v2, 0x1

    goto :goto_1eeb

    .line 514
    :cond_1f0b
    invoke-static/range {v45 .. v45}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_1f0f
    move/from16 v1, p1

    goto :goto_1eeb

    :cond_1f12
    if-eqz v2, :cond_1f33

    .line 515
    check-cast v8, Lorg/json/JSONObject;

    .line 516
    invoke-virtual {v8, v9}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v1

    const-wide/32 v55, 0x10d000

    cmp-long v1, v1, v55

    if-nez v1, :cond_1f2f

    invoke-virtual {v8, v13}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "767f04a61fd63cb27a6ebba27e03a966ae3f03e2d5a67c58c86b45691ffd5acf"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1f2f

    goto/16 :goto_1fc7

    :cond_1f2f
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 517
    :cond_1f33
    invoke-static/range {v44 .. v44}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m(Ljava/lang/String;)V

    throw p3

    .line 518
    :cond_1f37
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 519
    :cond_1f3b
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 520
    :cond_1f3f
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 521
    :cond_1f43
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 522
    :cond_1f47
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 523
    :cond_1f4b
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 524
    :cond_1f4f
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :goto_1f53
    if-nez v33, :cond_1f5f

    .line 525
    iget v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtimeRevision:I

    const/4 v3, 0x2

    if-lt v2, v3, :cond_1f5b

    goto :goto_1f5f

    :cond_1f5b
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 526
    :cond_1f5f
    :goto_1f5f
    invoke-virtual {v1, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "preserve_preloader_v1"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1f82

    .line 527
    invoke-static {v1}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Lorg/json/JSONObject;)Ljava/util/Set;

    move-result-object v1

    .line 528
    const-string v2, "pair"

    const-string v3, "partitionBytes"

    filled-new-array {v12, v2, v3}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1f82

    goto :goto_1fc7

    .line 529
    :cond_1f82
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    const-string v2, "907129b8f721fc357a7878963d765710e82aa21f30cdd19ae27c49cab3a20f29"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1f8d

    goto :goto_1fc7

    :cond_1f8d
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 530
    :cond_1f91
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 531
    :cond_1f95
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 532
    :cond_1f99
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 533
    :cond_1f9d
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 534
    :cond_1fa1
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 535
    :cond_1fa5
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 536
    :cond_1fa9
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_1fad
    move-object/from16 v53, v2

    move-object/from16 v49, v8

    move-object/from16 v54, v10

    move-object/from16 v5, v23

    move-object/from16 v11, v26

    move-object/from16 v9, v40

    move-object/from16 v40, v3

    move-object/from16 v26, v4

    move-object/from16 v23, v13

    move-object/from16 v4, v31

    move-object/from16 v13, v38

    move-object/from16 v31, v6

    goto/16 :goto_1db6

    .line 537
    :cond_1fc7
    :goto_1fc7
    iget v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->schema:I

    const/4 v10, 0x1

    if-gt v10, v1, :cond_39ba

    const/4 v15, 0x3

    if-ge v1, v15, :cond_39ba

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1fff

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getCapacityGuard()Z

    move-result v1

    if-nez v1, :cond_1fff

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getDevicePolicy()Z

    move-result v1

    if-nez v1, :cond_1fff

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSuperSync()Z

    move-result v1

    if-nez v1, :cond_1fff

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    move-result v1

    if-eqz v1, :cond_39ba

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    move-result v1

    if-eqz v1, :cond_39ba

    .line 538
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deliveryFormat:Ljava/lang/String;

    const-string v2, "raw_zip"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_39ba

    .line 539
    :cond_1fff
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v2, "dataFiles"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_39b6

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v2, v39

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    if-eqz v1, :cond_201c

    const-string v3, "dataFiles"

    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    const/4 v10, 0x1

    if-eq v1, v10, :cond_39b6

    .line 540
    :cond_201c
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v1

    if-nez v1, :cond_205f

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    const/16 v3, 0x31

    if-ne v1, v3, :cond_205b

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    if-eqz v1, :cond_2038

    .line 541
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_2038

    const/4 v3, 0x0

    goto :goto_2056

    .line 542
    :cond_2038
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v3, 0x0

    :cond_203d
    :goto_203d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_2056

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 543
    iget-boolean v6, v6, Lcom/xuannguyen/cmtoppo/core/RomImage;->logical:Z

    if-eqz v6, :cond_203d

    add-int/lit8 v3, v3, 0x1

    if-ltz v3, :cond_2052

    goto :goto_203d

    .line 544
    :cond_2052
    invoke-static {}, Lkotlin/UnsignedKt;->throwCountOverflow()V

    throw p3

    :cond_2056
    :goto_2056
    const/16 v1, 0x12

    if-ne v3, v1, :cond_205b

    goto :goto_205f

    .line 545
    :cond_205b
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 546
    :cond_205f
    :goto_205f
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    .line 547
    new-instance v3, Ljava/util/ArrayList;

    invoke-static {v1}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    move-result v6

    invoke-direct {v3, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 548
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_206e
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_2080

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    .line 549
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 550
    iget-object v6, v6, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 551
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_206e

    .line 552
    :cond_2080
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->toSet(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->size()I

    move-result v1

    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ne v1, v3, :cond_39b2

    .line 553
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    move-result v1

    if-nez v1, :cond_2311

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    const-string v3, "find_x10"

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2311

    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtimeReady:Z

    if-eqz v1, :cond_2311

    .line 554
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    .line 555
    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    move-object/from16 v6, v21

    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    .line 556
    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v8, v14}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v8

    invoke-virtual {v8, v11}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v8

    invoke-virtual {v8}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v8

    const-string v10, "[\"26011\"]"

    invoke-static {v8, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_230d

    .line 557
    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceVersion:Ljava/lang/String;

    const-string v10, "PMW110_17.0.0.116(CN01)"

    const-string v15, "CPH2911_17.0.0.103(EX01)"

    if-nez v3, :cond_20d9

    if-nez v1, :cond_20d5

    goto :goto_20d9

    :cond_20d5
    move/from16 p1, v1

    move-object v1, v10

    goto :goto_20dc

    :cond_20d9
    :goto_20d9
    move/from16 p1, v1

    move-object v1, v15

    :goto_20dc
    invoke-static {v8, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2309

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetVersion:Ljava/lang/String;

    if-eqz p1, :cond_20e7

    move-object v10, v15

    :cond_20e7
    invoke-static {v1, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2309

    .line 558
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    if-eqz v3, :cond_20f3

    move-object v8, v6

    goto :goto_20fa

    :cond_20f3
    if-eqz p1, :cond_20f8

    move-object/from16 v8, p5

    goto :goto_20fa

    :cond_20f8
    move-object/from16 v8, v17

    :goto_20fa
    invoke-static {v1, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2305

    if-eqz v3, :cond_2129

    if-eqz p1, :cond_2125

    .line 559
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSourceRegion()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2125

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    iget-boolean v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-eqz v8, :cond_2117

    const-string v8, "wipe"

    goto :goto_2118

    :cond_2117
    move-object v8, v5

    :goto_2118
    const-string v10, "v2_x10_glo103_full_"

    invoke-virtual {v10, v8}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-static {v1, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2125

    goto :goto_2129

    :cond_2125
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 560
    :cond_2129
    :goto_2129
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v10, v54

    invoke-virtual {v1, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceFingerprint:Ljava/lang/String;

    invoke-static {v1, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2301

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceFingerprint:Ljava/lang/String;

    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_2301

    .line 561
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v8, "rootSettleSeconds"

    invoke-virtual {v1, v8}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v1

    const/16 v8, 0x64

    if-ne v1, v8, :cond_22fd

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v8, v53

    invoke-virtual {v1, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v15, v43

    invoke-static {v1, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_22fd

    .line 562
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rootHash:Ljava/lang/String;

    move/from16 p2, v3

    const-string v3, "e445a348db6f0a8d89f9bde6f75e12527b6cd9ccddfaea254e8e81bb2cbb1a1e"

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_22fd

    .line 563
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v3, v52

    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v3, "core/x10_cos17_98260/x9_fixed.so"

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_22fd

    .line 564
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v1, v14}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    .line 565
    const-string v3, "sourceLayout"

    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v3

    move-object/from16 v21, v4

    .line 566
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-nez v4, :cond_22f9

    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    move-object/from16 v33, v9

    const/16 v9, 0x30

    if-ne v4, v9, :cond_22f9

    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    if-eqz v4, :cond_21a4

    .line 567
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_21a4

    :cond_21a1
    move-object/from16 v4, v40

    goto :goto_21c5

    .line 568
    :cond_21a4
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_21a8
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_21a1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 569
    iget-object v9, v9, Lcom/xuannguyen/cmtoppo/core/RomImage;->input:Ljava/lang/String;

    move-object/from16 v39, v4

    move-object/from16 v4, v40

    .line 570
    invoke-static {v9, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_22f9

    move-object/from16 v40, v4

    move-object/from16 v4, v39

    goto :goto_21a8

    :goto_21c5
    if-nez v3, :cond_21e2

    .line 571
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v9, v47

    invoke-virtual {v1, v9}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v39

    const-wide v52, 0x52d800000L

    cmp-long v1, v39, v52

    if-nez v1, :cond_21de

    move-object/from16 v40, v4

    move-object/from16 v39, v13

    goto/16 :goto_225d

    :cond_21de
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_21e2
    move-object/from16 v40, v4

    move-object/from16 v9, v47

    .line 572
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    move-object/from16 v39, v13

    const-string v13, "v2_x10_cn116_glo103_wipe_source21088"

    invoke-static {v4, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_22f5

    if-eqz p1, :cond_22f5

    iget-boolean v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-eqz v4, :cond_22f5

    .line 573
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v4, v9}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v52

    const-wide v54, 0x4e9000000L

    cmp-long v4, v52, v54

    if-nez v4, :cond_22f1

    invoke-virtual {v1, v9}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v52

    const-wide v54, 0x4e9000000L

    cmp-long v4, v52, v54

    if-nez v4, :cond_22f1

    .line 574
    const-string v4, "groupBytes"

    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v52

    const-wide v54, 0x4e8c00000L

    cmp-long v1, v52, v54

    if-nez v1, :cond_22f1

    .line 575
    invoke-virtual {v3, v9}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v52

    const-wide v54, 0x4e9000000L

    cmp-long v1, v52, v54

    if-nez v1, :cond_22ed

    const-string v1, "superStartBytes"

    invoke-virtual {v3, v1}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v52

    const-wide v54, 0xfb000000L

    cmp-long v1, v52, v54

    if-nez v1, :cond_22ed

    .line 576
    const-string v1, "userdataStartBytes"

    invoke-virtual {v3, v1}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v52

    const-wide v54, 0x5e4000000L

    cmp-long v1, v52, v54

    if-nez v1, :cond_22ed

    const-string v1, "userdataBytes"

    invoke-virtual {v3, v1}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v3

    const-wide v52, 0x71357f8000L

    cmp-long v1, v3, v52

    if-nez v1, :cond_22ed

    .line 577
    :goto_225d
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->replacements:Ljava/util/Map;

    move-object/from16 v3, v48

    invoke-interface {v1, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    .line 578
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->replacements:Ljava/util/Map;

    invoke-interface {v4}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v4

    move-object/from16 v13, v38

    move/from16 v38, v1

    if-eqz v1, :cond_227f

    move-object v1, v13

    move-object/from16 v13, v49

    filled-new-array {v1, v13, v3}, [Ljava/lang/String;

    move-result-object v43

    invoke-static/range {v43 .. v43}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v43

    :goto_227c
    move-object/from16 v13, v43

    goto :goto_2292

    :cond_227f
    move-object v1, v13

    move-object/from16 v13, v49

    if-eqz p1, :cond_228f

    filled-new-array {v1, v13}, [Ljava/lang/String;

    move-result-object v43

    invoke-static/range {v43 .. v43}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v43

    :goto_228c
    move-object/from16 v49, v13

    goto :goto_227c

    :cond_228f
    sget-object v43, Lkotlin/collections/EmptySet;->INSTANCE:Lkotlin/collections/EmptySet;

    goto :goto_228c

    :goto_2292
    invoke-static {v4, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_22e9

    if-eqz v38, :cond_22af

    if-eqz p1, :cond_22ab

    .line 579
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->replacements:Ljava/util/Map;

    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    const-string v13, "40f3777159988f9bfc02299542019cad4bc3e33c86f20efc6b07272f84fb8c7e"

    invoke-static {v4, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_22ab

    goto :goto_22af

    :cond_22ab
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_22af
    :goto_22af
    if-eqz p2, :cond_22b8

    if-eqz v38, :cond_22b4

    goto :goto_22b8

    .line 580
    :cond_22b4
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 581
    :cond_22b8
    :goto_22b8
    iget-boolean v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-eqz v4, :cond_22cf

    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v13, "wipeTargetBoot"

    invoke-virtual {v4, v13}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v4

    invoke-virtual {v4, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v13, "target_boot"

    invoke-static {v4, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    goto :goto_22e2

    .line 582
    :cond_22cf
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->x10KeepIds:Ljava/util/Set;

    .line 583
    iget-object v13, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    invoke-interface {v4, v13}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_22e1

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetBootArt()Z

    move-result v4

    if-eqz v4, :cond_22e1

    const/4 v4, 0x1

    goto :goto_22e2

    :cond_22e1
    const/4 v4, 0x0

    :goto_22e2
    if-eqz v4, :cond_22e5

    goto :goto_2325

    :cond_22e5
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 584
    :cond_22e9
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 585
    :cond_22ed
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 586
    :cond_22f1
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 587
    :cond_22f5
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 588
    :cond_22f9
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 589
    :cond_22fd
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 590
    :cond_2301
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 591
    :cond_2305
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 592
    :cond_2309
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 593
    :cond_230d
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_2311
    move-object/from16 v33, v9

    move-object/from16 v39, v13

    move-object/from16 v6, v21

    move-object/from16 v1, v38

    move-object/from16 v15, v43

    move-object/from16 v9, v47

    move-object/from16 v3, v48

    move-object/from16 v8, v53

    move-object/from16 v10, v54

    move-object/from16 v21, v4

    .line 594
    :goto_2325
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->archiveFiles:Ljava/util/List;

    .line 595
    new-instance v13, Ljava/util/ArrayList;

    move-object/from16 v38, v4

    invoke-static/range {v38 .. v38}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    move-result v4

    invoke-direct {v13, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 596
    invoke-interface/range {v38 .. v38}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_2336
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v38

    if-eqz v38, :cond_234e

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v38

    move-object/from16 p1, v4

    .line 597
    move-object/from16 v4, v38

    check-cast v4, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 598
    iget-object v4, v4, Lcom/xuannguyen/cmtoppo/core/RomImage;->entry:Ljava/lang/String;

    .line 599
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v4, p1

    goto :goto_2336

    .line 600
    :cond_234e
    invoke-static {v13}, Lkotlin/collections/CollectionsKt;->toSet(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Set;->size()I

    move-result v4

    iget-object v13, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->archiveFiles:Ljava/util/List;

    invoke-interface {v13}, Ljava/util/List;->size()I

    move-result v13

    if-ne v4, v13, :cond_39ae

    .line 601
    iget-boolean v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->preparationOnly:Z

    if-eqz v4, :cond_2375

    iget-boolean v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtimeReady:Z

    if-nez v4, :cond_2371

    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    move-object/from16 v13, v51

    invoke-static {v4, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2371

    goto :goto_2377

    :cond_2371
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_2375
    move-object/from16 v13, v51

    .line 602
    :goto_2377
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->assetDirectory:Ljava/lang/String;

    move-object/from16 v38, v2

    const-string v2, "core(/[a-z0-9_]+)?"

    .line 603
    invoke-static {v2, v4, v4}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_39aa

    .line 604
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/ProfileRegistry;->flowTitles:Ljava/util/Map;

    .line 605
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    invoke-interface {v2, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_39a6

    .line 606
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getDevicePolicy()Z

    move-result v2

    const-string v4, "protect"

    if-eqz v2, :cond_2434

    .line 607
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v2

    if-eqz v2, :cond_2430

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    move-object/from16 v47, v9

    const-string v9, "v2_x10pm_glo17_integrity_ota"

    invoke-static {v2, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2430

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    invoke-static {v2, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2430

    .line 608
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_242c

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceNames:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_242c

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-nez v2, :cond_242c

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    if-nez v2, :cond_242c

    .line 609
    const-string v2, "manual"

    const-string v9, "async_tcp"

    filled-new-array {v2, v9, v15}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v2

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v9, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-interface {v2, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2428

    .line 610
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSourceRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2424

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2424

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getX10Policy()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2424

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-nez v2, :cond_2424

    .line 611
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceVersion:Ljava/lang/String;

    const-string v8, "CPH2913_17.0.0.106(EX01)"

    invoke-static {v2, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2420

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetVersion:Ljava/lang/String;

    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceVersion:Ljava/lang/String;

    invoke-static {v2, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2420

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceFingerprint:Ljava/lang/String;

    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetFingerprint:Ljava/lang/String;

    invoke-static {v2, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2420

    goto :goto_2436

    :cond_2420
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 612
    :cond_2424
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 613
    :cond_2428
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 614
    :cond_242c
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 615
    :cond_2430
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_2434
    move-object/from16 v47, v9

    .line 616
    :goto_2436
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSuperSync()Z

    move-result v2

    if-eqz v2, :cond_28a9

    .line 617
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoRegionSwitch()Z

    move-result v2

    if-eqz v2, :cond_24c7

    .line 618
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v2

    if-eqz v2, :cond_24c3

    const-string v2, "vivo_x300_pro"

    const-string v8, "vivo_x300_ultra"

    const-string v9, "vivo_x300"

    filled-new-array {v9, v2, v8}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v2

    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    invoke-interface {v2, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_24c3

    .line 619
    const-string v2, "v2_vivo_x300p_glo_region_switch"

    const-string v8, "v2_vivo_x300u_glo_region_switch"

    const-string v9, "v2_vivo_x300_glo_region_switch"

    filled-new-array {v9, v2, v8}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v2

    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    invoke-interface {v2, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_24bf

    .line 620
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_24bb

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceNames:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_24bb

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    if-nez v2, :cond_24bb

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-nez v2, :cond_24bb

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueSetupHash:Ljava/lang/String;

    if-nez v2, :cond_24bb

    .line 621
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSourceRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_24b7

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_24b7

    .line 622
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoTargetMarkets()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_24b3

    .line 623
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoReservedSpec()Lcom/xuannguyen/cmtoppo/core/VivoReservedSpec;

    goto/16 :goto_28a9

    .line 624
    :cond_24b3
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 625
    :cond_24b7
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 626
    :cond_24bb
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 627
    :cond_24bf
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 628
    :cond_24c3
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 629
    :cond_24c7
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoSm31Stage2()Z

    move-result v2

    if-eqz v2, :cond_253e

    .line 630
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v2

    if-eqz v2, :cond_253a

    const-string v2, "vivo_x200"

    const-string v8, "vivo_x200_pro"

    filled-new-array {v2, v8}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v2

    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    invoke-interface {v2, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_253a

    .line 631
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/GeneratedOemPolicy;->VIVO_SM31_STAGE2_DEVICES:Ljava/util/Map;

    .line 632
    invoke-interface {v2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v2

    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    invoke-interface {v2, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2536

    .line 633
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_2532

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceNames:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_2532

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-nez v2, :cond_2532

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    if-nez v2, :cond_2532

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-nez v2, :cond_2532

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueSetupHash:Ljava/lang/String;

    if-nez v2, :cond_2532

    .line 634
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSourceRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_252e

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_252e

    .line 635
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoReservedSpec()Lcom/xuannguyen/cmtoppo/core/VivoReservedSpec;

    goto/16 :goto_28a9

    .line 636
    :cond_252e
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 637
    :cond_2532
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 638
    :cond_2536
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 639
    :cond_253a
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 640
    :cond_253e
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoRfUpgrade()Z

    move-result v2

    if-eqz v2, :cond_259f

    .line 641
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v2

    if-eqz v2, :cond_259b

    .line 642
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/GeneratedOemPolicy;->VIVO_RF_UPGRADE_DEVICES:Ljava/util/Map;

    .line 643
    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    invoke-interface {v2, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    invoke-static {v2, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_259b

    .line 644
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_2597

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceNames:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_2597

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-nez v2, :cond_2597

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    if-nez v2, :cond_2597

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-nez v2, :cond_2597

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueSetupHash:Ljava/lang/String;

    if-nez v2, :cond_2597

    .line 645
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSourceRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2593

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2593

    .line 646
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoReservedSpec()Lcom/xuannguyen/cmtoppo/core/VivoReservedSpec;

    goto/16 :goto_28a9

    .line 647
    :cond_2593
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 648
    :cond_2597
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 649
    :cond_259b
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 650
    :cond_259f
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoPreloadStage2()Z

    move-result v2

    if-eqz v2, :cond_260e

    .line 651
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v2

    if-eqz v2, :cond_260a

    .line 652
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/GeneratedOemPolicy;->VIVO_PRELOAD_STAGE2_DEVICES:Ljava/util/Map;

    .line 653
    invoke-interface {v2}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v8

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    invoke-interface {v8, v9}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_260a

    .line 654
    invoke-interface {v2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v2

    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    invoke-interface {v2, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2606

    .line 655
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_2602

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceNames:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_2602

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-nez v2, :cond_2602

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    if-nez v2, :cond_2602

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-nez v2, :cond_2602

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueSetupHash:Ljava/lang/String;

    if-nez v2, :cond_2602

    .line 656
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSourceRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_25fe

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_25fe

    .line 657
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoReservedSpec()Lcom/xuannguyen/cmtoppo/core/VivoReservedSpec;

    goto/16 :goto_28a9

    .line 658
    :cond_25fe
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 659
    :cond_2602
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 660
    :cond_2606
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 661
    :cond_260a
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 662
    :cond_260e
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoCnCamera()Z

    move-result v2

    if-eqz v2, :cond_270e

    .line 663
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    invoke-static {v2, v8}, Lcom/xuannguyen/cmtoppo/core/RuntimePackageKt;->resolveVivoCnCameraPolicy(Ljava/lang/String;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/GeneratedVivoCnCameraPolicy;

    move-result-object v2

    if-eqz v2, :cond_270a

    .line 664
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v8

    if-eqz v8, :cond_2706

    .line 665
    sget-object v8, Lcom/xuannguyen/cmtoppo/core/GeneratedOemPolicy;->VIVO_CN_CAMERA_DEVICES:Ljava/util/Map;

    .line 666
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    invoke-interface {v8, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2706

    .line 667
    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    .line 668
    new-instance v9, Ljava/util/ArrayList;

    move-object/from16 v18, v8

    invoke-static/range {v18 .. v18}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    move-result v8

    invoke-direct {v9, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 669
    invoke-interface/range {v18 .. v18}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_2645
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v18

    if-eqz v18, :cond_265d

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v18

    move-object/from16 p1, v8

    .line 670
    move-object/from16 v8, v18

    check-cast v8, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 671
    iget-object v8, v8, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 672
    invoke-virtual {v9, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v8, p1

    goto :goto_2645

    .line 673
    :cond_265d
    const-string v8, "vivo_camera_apk"

    move-object/from16 v43, v15

    const-string v15, "vivo_camera_jni"

    filled-new-array {v8, v15}, [Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    invoke-static {v9, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2702

    .line 674
    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    const/4 v9, 0x0

    invoke-interface {v8, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/xuannguyen/cmtoppo/core/RomImage;

    move-object/from16 v54, v10

    .line 675
    iget-wide v9, v8, Lcom/xuannguyen/cmtoppo/core/RomImage;->bytes:J

    .line 676
    iget v8, v2, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoCnCameraPolicy;->apkBytes:I

    move-wide/from16 v51, v9

    int-to-long v8, v8

    cmp-long v8, v51, v8

    if-nez v8, :cond_26fe

    .line 677
    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    const/4 v10, 0x0

    invoke-interface {v8, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 678
    iget-object v8, v8, Lcom/xuannguyen/cmtoppo/core/RomImage;->hash:Ljava/lang/String;

    .line 679
    iget-object v9, v2, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoCnCameraPolicy;->apkSha256:Ljava/lang/String;

    .line 680
    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_26fe

    .line 681
    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    const/4 v10, 0x1

    invoke-interface {v8, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 682
    iget-wide v8, v8, Lcom/xuannguyen/cmtoppo/core/RomImage;->bytes:J

    .line 683
    iget v15, v2, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoCnCameraPolicy;->jniBytes:I

    move-object/from16 v48, v11

    int-to-long v10, v15

    cmp-long v8, v8, v10

    if-nez v8, :cond_26fa

    .line 684
    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    const/4 v10, 0x1

    invoke-interface {v8, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 685
    iget-object v8, v8, Lcom/xuannguyen/cmtoppo/core/RomImage;->hash:Ljava/lang/String;

    .line 686
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoCnCameraPolicy;->jniSha256:Ljava/lang/String;

    .line 687
    invoke-static {v8, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_26fa

    .line 688
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceNames:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_26f6

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-nez v2, :cond_26f6

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    if-nez v2, :cond_26f6

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-nez v2, :cond_26f6

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueSetupHash:Ljava/lang/String;

    if-nez v2, :cond_26f6

    .line 689
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSourceRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_26f2

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_26f2

    .line 690
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoReservedSpec()Lcom/xuannguyen/cmtoppo/core/VivoReservedSpec;

    goto/16 :goto_28af

    .line 691
    :cond_26f2
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 692
    :cond_26f6
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 693
    :cond_26fa
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 694
    :cond_26fe
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 695
    :cond_2702
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 696
    :cond_2706
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 697
    :cond_270a
    invoke-static/range {v18 .. v18}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_270e
    move-object/from16 v54, v10

    move-object/from16 v48, v11

    move-object/from16 v43, v15

    .line 698
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoZaloAudio()Z

    move-result v2

    if-eqz v2, :cond_2775

    .line 699
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v2

    if-eqz v2, :cond_2771

    .line 700
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/GeneratedOemPolicy;->VIVO_ZALO_AUDIO_DEVICES:Ljava/util/Map;

    .line 701
    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    invoke-interface {v2, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    invoke-static {v2, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2771

    .line 702
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_276d

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceNames:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_276d

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-nez v2, :cond_276d

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    if-nez v2, :cond_276d

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-nez v2, :cond_276d

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueSetupHash:Ljava/lang/String;

    if-nez v2, :cond_276d

    .line 703
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSourceRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2769

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2769

    .line 704
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoReservedSpec()Lcom/xuannguyen/cmtoppo/core/VivoReservedSpec;

    goto/16 :goto_28af

    .line 705
    :cond_2769
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 706
    :cond_276d
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 707
    :cond_2771
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 708
    :cond_2775
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDeviceNotice()Z

    move-result v2

    if-eqz v2, :cond_27d6

    .line 709
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v2

    if-eqz v2, :cond_27d2

    .line 710
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/GeneratedOemPolicy;->VIVO_DEVICE_NOTICE_DEVICES:Ljava/util/Map;

    .line 711
    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    invoke-interface {v2, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    invoke-static {v2, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_27d2

    .line 712
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_27ce

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceNames:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_27ce

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-nez v2, :cond_27ce

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    if-nez v2, :cond_27ce

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-nez v2, :cond_27ce

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueSetupHash:Ljava/lang/String;

    if-nez v2, :cond_27ce

    .line 713
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSourceRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_27ca

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_27ca

    .line 714
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoReservedSpec()Lcom/xuannguyen/cmtoppo/core/VivoReservedSpec;

    goto/16 :goto_28af

    .line 715
    :cond_27ca
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 716
    :cond_27ce
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 717
    :cond_27d2
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 718
    :cond_27d6
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v2

    if-eqz v2, :cond_28a5

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    move-object/from16 v8, v50

    invoke-static {v2, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_28a5

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v9, v46

    invoke-virtual {v2, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v9, "x9u_super_sync"

    invoke-static {v2, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_28a5

    .line 719
    const-string v2, "v2_x9u_glo_super_sync_wipe"

    const-string v9, "v2_x9u_glo_super_sync_keep"

    filled-new-array {v2, v9}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v2

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    invoke-interface {v2, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_28a1

    .line 720
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_289d

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceNames:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_289d

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    if-nez v2, :cond_289d

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-nez v2, :cond_289d

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueSetupHash:Ljava/lang/String;

    if-nez v2, :cond_289d

    .line 721
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSourceRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2899

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2899

    .line 722
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v9, "x9uSuperSync"

    invoke-virtual {v2, v9}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    .line 723
    invoke-virtual {v2, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const-string v10, "standalone_v1"

    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_2895

    move-object/from16 v9, v23

    invoke-virtual {v2, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_2895

    .line 724
    const-string v9, "policy"

    invoke-virtual {v2, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    iget-boolean v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-eqz v10, :cond_2867

    const-string v10, "wipe"

    goto :goto_2868

    :cond_2867
    move-object v10, v5

    :goto_2868
    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_2891

    .line 725
    const-string v9, "sourceSuperBytes"

    invoke-virtual {v2, v9}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v9

    const-wide v50, 0x494800000L

    cmp-long v9, v9, v50

    if-nez v9, :cond_288d

    const-string v9, "targetSuperBytes"

    invoke-virtual {v2, v9}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v9

    const-wide v50, 0x4c3000000L

    cmp-long v2, v9, v50

    if-nez v2, :cond_288d

    goto :goto_28b1

    :cond_288d
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 726
    :cond_2891
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 727
    :cond_2895
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 728
    :cond_2899
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 729
    :cond_289d
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 730
    :cond_28a1
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 731
    :cond_28a5
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_28a9
    :goto_28a9
    move-object/from16 v54, v10

    move-object/from16 v48, v11

    move-object/from16 v43, v15

    :goto_28af
    move-object/from16 v8, v50

    .line 732
    :goto_28b1
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getCapacityGuard()Z

    move-result v2

    if-eqz v2, :cond_2964

    .line 733
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v2

    if-eqz v2, :cond_2960

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    move-object/from16 v15, v30

    invoke-static {v2, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2960

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_2960

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceNames:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_2960

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-nez v2, :cond_2960

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    if-nez v2, :cond_2960

    .line 734
    const-string v2, "lock"

    const-string v9, "unlock"

    filled-new-array {v2, v9}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v2

    .line 735
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v10, "capacityOperation"

    invoke-virtual {v9, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    .line 736
    invoke-interface {v2, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_295c

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 737
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v10, "capacityOperation"

    invoke-virtual {v9, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    .line 738
    new-instance v10, Ljava/lang/StringBuilder;

    const-string v11, "v2_x9pro_ota_"

    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-static {v2, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_295c

    .line 739
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSourceRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2958

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2958

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceVersion:Ljava/lang/String;

    const-string v9, "CPH2791_17.0.0.102(EX01)"

    invoke-static {v2, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2958

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetVersion:Ljava/lang/String;

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceVersion:Ljava/lang/String;

    invoke-static {v2, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2958

    .line 740
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-nez v2, :cond_2954

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueSetupHash:Ljava/lang/String;

    if-nez v2, :cond_2954

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->manualRoot:Z

    if-eqz v2, :cond_2954

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rootHash:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_2954

    goto :goto_2966

    :cond_2954
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 741
    :cond_2958
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 742
    :cond_295c
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 743
    :cond_2960
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_2964
    move-object/from16 v15, v30

    .line 744
    :goto_2966
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    const-string v9, "v2_padmini_glo16_601_global16_601_cnodm_wipe"

    invoke-static {v2, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_29bd

    .line 745
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    const-string v9, "oppo_pad_mini"

    invoke-static {v2, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_29b9

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getInlineCapacityGuard()Z

    move-result v2

    if-eqz v2, :cond_29b9

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-eqz v2, :cond_29b9

    .line 746
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceKernel:Ljava/lang/String;

    const-string v9, "6.12.58-android16-6-g925a103d123c-ab15898589-4k"

    invoke-static {v2, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_29b5

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rootHash:Ljava/lang/String;

    const-string v9, "0a53ee60478ebd702da0b973393503911b2b7e227f226da6de90697032295195"

    invoke-static {v2, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_29b5

    .line 747
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v2, v14}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    move-object/from16 v11, v48

    invoke-virtual {v2, v11}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v2

    invoke-virtual {v2}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v9, "[\"25928\"]"

    invoke-static {v2, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_29b1

    goto :goto_29bf

    :cond_29b1
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 748
    :cond_29b5
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 749
    :cond_29b9
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_29bd
    move-object/from16 v11, v48

    .line 750
    :goto_29bf
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    invoke-static {v2, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2ae4

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    move-result v2

    if-nez v2, :cond_2ae4

    .line 751
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->x10pmGlo201KeepIds:Ljava/util/Set;

    .line 752
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    invoke-interface {v2, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2ae4

    const-string v2, "v2_x10_glo103_full_wipe"

    const-string v9, "v2_padmini_glo16_601_global16_601_cnodm_wipe"

    const-string v10, "v2_x10pm_glo106_full_v2_keep"

    move-object/from16 p1, v4

    const-string v4, "v2_x10_glo103_full_keep"

    filled-new-array {v10, v4, v2, v9}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v2

    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    invoke-interface {v2, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2ae1

    .line 753
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v2

    if-eqz v2, :cond_2add

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    invoke-static {v2, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2add

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v4, v32

    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2add

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-nez v2, :cond_2add

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    if-nez v2, :cond_2add

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-nez v2, :cond_2add

    .line 754
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v2, v14}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    invoke-virtual {v2, v11}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v2

    .line 755
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    move-result v4

    const/4 v10, 0x1

    if-ne v4, v10, :cond_2ad9

    const/4 v10, 0x0

    invoke-virtual {v2, v10}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    move-result-object v2

    const-string v4, "24081"

    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2ad9

    .line 756
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSourceRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2ad5

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2ad5

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetVersion:Ljava/lang/String;

    const-string v4, "CPH2791_17.0.0.102(EX01)"

    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2ad5

    .line 757
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v4, v31

    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    .line 758
    const-string v5, "versionMin"

    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v9, "17.0.0.102"

    invoke-static {v5, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2ad1

    const-string v5, "versionMax"

    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v9, "17.0.0.102"

    invoke-static {v5, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2ad1

    .line 759
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getRegionalGlo17()Z

    move-result v5

    if-eqz v5, :cond_2a82

    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceFingerprint:Ljava/lang/String;

    goto :goto_2a84

    :cond_2a82
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetFingerprint:Ljava/lang/String;

    .line 760
    :goto_2a84
    const-string v9, "sampleVersion"

    invoke-virtual {v2, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetVersion:Ljava/lang/String;

    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_2acd

    const-string v9, "sampleFingerprint"

    invoke-virtual {v2, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2acd

    .line 761
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v10, v54

    invoke-virtual {v2, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2acd

    .line 762
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->replacements:Ljava/util/Map;

    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const-string v5, "02615a4b09723328f937d777502dfb3d0097c523ac83cf090c569ffdeaa5546c"

    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2ac9

    .line 763
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->replacements:Ljava/util/Map;

    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const-string v5, "1b97361c42fd1db855f463aa9b84b86f72962209222b08e9c03425e481920b7f"

    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2ac9

    goto :goto_2ae7

    :cond_2ac9
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 764
    :cond_2acd
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 765
    :cond_2ad1
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 766
    :cond_2ad5
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 767
    :cond_2ad9
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 768
    :cond_2add
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_2ae1
    :goto_2ae1
    move-object/from16 v4, v31

    goto :goto_2ae7

    :cond_2ae4
    move-object/from16 p1, v4

    goto :goto_2ae1

    .line 769
    :goto_2ae7
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    move-object/from16 v5, v24

    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2b68

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    move-result v2

    if-nez v2, :cond_2b68

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v2

    if-eqz v2, :cond_2b64

    const-string v56, "find_n6"

    const-string v57, "find_x9_ultra"

    const-string v50, "find_x9"

    const-string v51, "find_x9_pro"

    const-string v52, "find_x8_pro"

    const-string v53, "find_x8"

    const-string v54, "realme_gt8_pro"

    const-string v55, "find_n5"

    filled-new-array/range {v50 .. v57}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v2

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    invoke-interface {v2, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2b64

    .line 770
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSourceRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2b64

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2b64

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-nez v2, :cond_2b4b

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->keepLayout:Z

    if-nez v2, :cond_2b4b

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getKeepReserve()Z

    move-result v2

    if-nez v2, :cond_2b4b

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPro16Keep()Z

    move-result v2

    if-nez v2, :cond_2b4b

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getFamilyKeep()Z

    move-result v2

    if-eqz v2, :cond_2b64

    :cond_2b4b
    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    if-nez v2, :cond_2b64

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    const-string v9, "find_x8"

    invoke-static {v2, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2b68

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->managesTargetPreloader:Z

    if-nez v2, :cond_2b68

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    move-result v2

    if-eqz v2, :cond_2b64

    goto :goto_2b68

    .line 771
    :cond_2b64
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 772
    :cond_2b68
    :goto_2b68
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimLockUpgrade()Z

    move-result v2

    const-string v9, "abl"

    if-eqz v2, :cond_2c97

    .line 773
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v2

    if-eqz v2, :cond_2c93

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    invoke-static {v2, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2c93

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    if-nez v2, :cond_2b86

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->keepLayout:Z

    if-eqz v2, :cond_2c93

    :cond_2b86
    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-nez v2, :cond_2c93

    .line 774
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v18, v2

    move-object/from16 v2, v47

    invoke-virtual {v10, v2}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v23

    if-eqz v18, :cond_2c8f

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Long;->longValue()J

    move-result-wide v30

    cmp-long v10, v30, v23

    if-nez v10, :cond_2c8f

    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueSetupHash:Ljava/lang/String;

    if-eqz v10, :cond_2c8f

    .line 775
    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    .line 776
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v10

    move-object/from16 v23, p3

    const/16 v18, 0x0

    :goto_2bae
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v24

    if-eqz v24, :cond_2bd6

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v24

    move-object/from16 p2, v10

    .line 777
    move-object/from16 v10, v24

    check-cast v10, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 778
    iget-object v10, v10, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 779
    invoke-static {v10, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_2bd3

    if-nez v18, :cond_2bcf

    move-object/from16 v10, p2

    move-object/from16 v23, v24

    const/16 v18, 0x1

    goto :goto_2bae

    .line 780
    :cond_2bcf
    invoke-static/range {v45 .. v45}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_2bd3
    move-object/from16 v10, p2

    goto :goto_2bae

    :cond_2bd6
    if-eqz v18, :cond_2c8b

    .line 781
    move-object/from16 v10, v23

    check-cast v10, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 782
    iget-object v10, v10, Lcom/xuannguyen/cmtoppo/core/RomImage;->hash:Ljava/lang/String;

    move-object/from16 v48, v3

    .line 783
    const-string v3, "7c2698b0464a9056582fbc02013e3ca2bf5ea7f1047049708b1957c93a39e0cb"

    invoke-static {v10, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2c87

    .line 784
    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->replacements:Ljava/util/Map;

    invoke-interface {v3}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v3

    const-string v10, "vendor_boot"

    move-object/from16 v30, v1

    move-object/from16 v50, v8

    move-object/from16 v8, v41

    move-object/from16 v1, v42

    filled-new-array {v9, v8, v1, v10}, [Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v10

    check-cast v10, Ljava/util/Collection;

    invoke-interface {v3, v10}, Ljava/util/Set;->containsAll(Ljava/util/Collection;)Z

    move-result v3

    if-eqz v3, :cond_2c83

    .line 785
    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v10, v38

    invoke-virtual {v3, v10}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v3

    const-string v10, "simFix"

    invoke-virtual {v3, v10}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v3

    const-string v10, "efispSha256"

    invoke-virtual {v3, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v10, "b2e0a8c4e54418ba09bf0c08d71724020030b11f6416e409002aab0fa73bfee0"

    invoke-static {v3, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2c7f

    .line 786
    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->simLockPostbootHashes:Ljava/util/Map;

    invoke-interface {v3}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v3

    const-string v10, "otaApkSha256"

    move-object/from16 v51, v13

    const-string v13, "otaConfigSha256"

    move-object/from16 v18, v15

    const-string v15, "pluginSha256"

    move-object/from16 p2, v7

    const-string v7, "servicesSha256"

    filled-new-array {v15, v7, v10, v13}, [Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v7

    invoke-static {v3, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2c7b

    .line 787
    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->simLockPostbootHashes:Ljava/util/Map;

    invoke-interface {v3}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    .line 788
    instance-of v7, v3, Ljava/util/Collection;

    if-eqz v7, :cond_2c5c

    move-object v7, v3

    check-cast v7, Ljava/util/Collection;

    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_2c5c

    goto :goto_2ca9

    .line 789
    :cond_2c5c
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_2c60
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_2ca9

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    move-object/from16 v10, v22

    .line 790
    invoke-static {v10, v7, v7}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_2c77

    move-object/from16 v22, v10

    goto :goto_2c60

    .line 791
    :cond_2c77
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 792
    :cond_2c7b
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 793
    :cond_2c7f
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 794
    :cond_2c83
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 795
    :cond_2c87
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 796
    :cond_2c8b
    invoke-static/range {v44 .. v44}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m(Ljava/lang/String;)V

    throw p3

    .line 797
    :cond_2c8f
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 798
    :cond_2c93
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_2c97
    move-object/from16 v30, v1

    move-object/from16 v48, v3

    move-object/from16 p2, v7

    move-object/from16 v50, v8

    move-object/from16 v51, v13

    move-object/from16 v18, v15

    move-object/from16 v8, v41

    move-object/from16 v1, v42

    move-object/from16 v2, v47

    .line 799
    :cond_2ca9
    :goto_2ca9
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimUpgrade()Z

    move-result v3

    const-string v7, "efisp"

    if-eqz v3, :cond_2d36

    .line 800
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v3

    if-eqz v3, :cond_2d32

    iget-boolean v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-nez v3, :cond_2d32

    iget-boolean v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    if-nez v3, :cond_2d32

    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-nez v3, :cond_2d32

    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueSetupHash:Ljava/lang/String;

    if-nez v3, :cond_2d32

    .line 801
    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->simManifest:[B

    array-length v3, v3

    if-eqz v3, :cond_2d2e

    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    .line 802
    new-instance v10, Ljava/util/ArrayList;

    invoke-static {v3}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    move-result v13

    invoke-direct {v10, v13}, Ljava/util/ArrayList;-><init>(I)V

    .line 803
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_2cdb
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_2ced

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    .line 804
    check-cast v13, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 805
    iget-object v13, v13, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 806
    invoke-virtual {v10, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2cdb

    .line 807
    :cond_2ced
    invoke-static {v10}, Lkotlin/collections/CollectionsKt;->toSet(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v3

    const-string v10, "vendor_boot"

    filled-new-array {v9, v7, v10, v1, v8}, [Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v10

    invoke-static {v3, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2d2e

    .line 808
    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v3

    const-string v10, "versionMin"

    invoke-virtual {v3, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v10, "16.0.6.0"

    invoke-static {v3, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2d2a

    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v3

    const-string v10, "versionMax"

    invoke-virtual {v3, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v10, "16.0.10.500"

    invoke-static {v3, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2d2a

    goto :goto_2d36

    :cond_2d2a
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 809
    :cond_2d2e
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 810
    :cond_2d32
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 811
    :cond_2d36
    :goto_2d36
    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v10, "n5Policy"

    invoke-virtual {v3, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 812
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    move-result v10

    if-nez v10, :cond_2e89

    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    move-object/from16 v13, v20

    invoke-static {v10, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_2e7e

    .line 813
    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v10, v14}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v10

    invoke-virtual {v10, v11}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v10

    .line 814
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getN6Lab()Z

    move-result v11

    if-nez v11, :cond_2d64

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getN6PublicTrial()Z

    move-result v11

    if-eqz v11, :cond_2da6

    :cond_2d64
    const-string v11, "v2_n6_cn17_glo17"

    const-string v15, "v2_n6_cn17_109_glo17_101_keep"

    filled-new-array {v11, v15}, [Ljava/lang/String;

    move-result-object v11

    invoke-static {v11}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v11

    iget-object v15, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    invoke-interface {v11, v15}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_2e7a

    .line 815
    iget-object v11, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceVersion:Ljava/lang/String;

    const-string v15, "PLP110_17.0.0.109(CN01)"

    invoke-static {v11, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_2e7a

    iget-object v11, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetVersion:Ljava/lang/String;

    const-string v15, "CPH2765_17.0.0.101(EX01)"

    invoke-static {v11, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_2e7a

    .line 816
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getFamilyKeep()Z

    move-result v11

    if-nez v11, :cond_2da6

    iget-object v11, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v15, "wipeTargetBoot"

    invoke-virtual {v11, v15}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v11

    invoke-virtual {v11, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    const-string v15, "target_boot"

    invoke-static {v11, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_2e7a

    .line 817
    :cond_2da6
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v11

    if-eqz v11, :cond_2e76

    iget-boolean v11, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->manualRoot:Z

    if-nez v11, :cond_2db6

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getN6Preload()Z

    move-result v11

    if-eqz v11, :cond_2e76

    :cond_2db6
    iget-boolean v11, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    if-nez v11, :cond_2e76

    invoke-virtual {v10}, Lorg/json/JSONArray;->length()I

    move-result v11

    const/4 v15, 0x1

    if-ne v11, v15, :cond_2e76

    const/4 v11, 0x0

    invoke-virtual {v10, v11}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    move-result-object v10

    const-string v11, "25001"

    invoke-static {v10, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_2e76

    .line 818
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getFamilyKeep()Z

    move-result v10

    if-eqz v10, :cond_2e13

    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    const-string v11, "v2_n6_cn17_109_glo17_101_keep"

    invoke-static {v10, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_2e0f

    iget-boolean v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-nez v10, :cond_2e0f

    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v10, v2}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v10

    const-wide v22, 0x4a9000000L

    cmp-long v10, v10, v22

    if-nez v10, :cond_2e0f

    .line 819
    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v10, v14}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v10

    const-string v11, "groupBytes"

    invoke-virtual {v10, v11}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v10

    const-wide v22, 0x4a8c00000L

    cmp-long v10, v10, v22

    if-nez v10, :cond_2e0f

    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-nez v10, :cond_2e0f

    :goto_2e0a
    move-object/from16 v11, p5

    move-object/from16 v10, v17

    goto :goto_2e18

    :cond_2e0f
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 820
    :cond_2e13
    iget-boolean v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-eqz v10, :cond_2e72

    goto :goto_2e0a

    .line 821
    :goto_2e18
    filled-new-array {v11, v5, v10}, [Ljava/lang/String;

    move-result-object v15

    invoke-static {v15}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v15

    move-object/from16 v17, v14

    iget-object v14, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    invoke-interface {v15, v14}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_2e6e

    iget-object v14, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueSetupHash:Ljava/lang/String;

    if-nez v14, :cond_2e6e

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v14

    if-nez v14, :cond_2e6e

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getX10Policy()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v14}, Ljava/lang/String;->length()I

    move-result v14

    if-nez v14, :cond_2e6e

    .line 822
    iget-object v14, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    const-string v15, "factoryAttestation"

    invoke-virtual {v14, v15}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v14

    invoke-virtual {v14, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v15

    move-object/from16 p5, v7

    move-object/from16 v7, v26

    invoke-static {v15, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_2e61

    const-string v15, "restore"

    goto :goto_2e63

    :cond_2e61
    move-object/from16 v15, p1

    :goto_2e63
    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_2e6a

    goto :goto_2e92

    :cond_2e6a
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 823
    :cond_2e6e
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 824
    :cond_2e72
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 825
    :cond_2e76
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 826
    :cond_2e7a
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_2e7e
    move-object/from16 v11, p5

    move-object/from16 p5, v7

    move-object/from16 v10, v17

    :goto_2e84
    move-object/from16 v7, v26

    move-object/from16 v17, v14

    goto :goto_2e92

    :cond_2e89
    move-object/from16 v11, p5

    move-object/from16 p5, v7

    move-object/from16 v10, v17

    move-object/from16 v13, v20

    goto :goto_2e84

    .line 827
    :goto_2e92
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v14

    if-lez v14, :cond_2ed5

    iget-object v14, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    const-string v15, "find_n5"

    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_2ed1

    filled-new-array {v11, v5, v6, v10}, [Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v10

    iget-object v14, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    invoke-interface {v10, v14}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_2ed1

    iget-boolean v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-eqz v10, :cond_2ed1

    .line 828
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v10

    move-object/from16 v14, p2

    invoke-static {v10, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_2ec8

    move-object/from16 v10, p1

    goto :goto_2eca

    :cond_2ec8
    const-string v10, "restore"

    :goto_2eca
    invoke-static {v3, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_2ed1

    goto :goto_2ed7

    .line 829
    :cond_2ed1
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_2ed5
    move-object/from16 v14, p2

    .line 830
    :goto_2ed7
    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    if-eqz v10, :cond_2ee7

    .line 831
    invoke-interface {v10}, Ljava/util/Collection;->isEmpty()Z

    move-result v15

    if-eqz v15, :cond_2ee7

    :cond_2ee1
    move-object/from16 p2, v3

    move-object/from16 v22, v9

    goto/16 :goto_2f79

    .line 832
    :cond_2ee7
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_2eeb
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_2ee1

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lcom/xuannguyen/cmtoppo/core/RomImage;

    move-object/from16 p2, v3

    .line 833
    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    move-object/from16 v20, v10

    const-string v10, "find_n5"

    invoke-static {v3, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2f14

    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    invoke-static {v3, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2f16

    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_2f14

    goto :goto_2f16

    :cond_2f14
    move-object v3, v9

    goto :goto_2f40

    .line 834
    :cond_2f16
    :goto_2f16
    iget-object v3, v15, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 835
    const-string v10, "oplusstanvbk"

    invoke-static {v3, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2f14

    .line 836
    iget-object v3, v15, Lcom/xuannguyen/cmtoppo/core/RomImage;->input:Ljava/lang/String;

    .line 837
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2f14

    .line 838
    iget-boolean v3, v15, Lcom/xuannguyen/cmtoppo/core/RomImage;->logical:Z

    if-nez v3, :cond_2f14

    move-object v3, v9

    .line 839
    iget-wide v9, v15, Lcom/xuannguyen/cmtoppo/core/RomImage;->bytes:J

    const-wide/32 v22, 0x1400000

    cmp-long v22, v9, v22

    if-nez v22, :cond_2f40

    move-wide/from16 v22, v9

    .line 840
    iget-wide v9, v15, Lcom/xuannguyen/cmtoppo/core/RomImage;->capacity:J

    cmp-long v9, v9, v22

    if-nez v9, :cond_2f40

    const/4 v9, 0x1

    goto :goto_2f41

    :cond_2f40
    :goto_2f40
    const/4 v9, 0x0

    .line 841
    :goto_2f41
    sget-object v10, Lcom/xuannguyen/cmtoppo/core/RomProfile;->NEVER_WRITE:Ljava/util/Set;

    move-object/from16 v22, v3

    .line 842
    iget-object v3, v15, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 843
    invoke-interface {v10, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2f4f

    if-eqz v9, :cond_2f75

    :cond_2f4f
    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->excludedImages:Ljava/util/Set;

    .line 844
    iget-object v9, v15, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 845
    invoke-interface {v3, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2f75

    .line 846
    iget-object v3, v15, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 847
    const-string v9, "preloader"

    invoke-static {v3, v9}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith$default(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_2f75

    .line 848
    iget-object v3, v15, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 849
    const-string v9, "pl"

    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2f75

    move-object/from16 v3, p2

    move-object/from16 v10, v20

    move-object/from16 v9, v22

    goto/16 :goto_2eeb

    .line 850
    :cond_2f75
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 851
    :goto_2f79
    iget-boolean v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->copiesDevice:Z

    if-nez v3, :cond_3087

    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    if-eqz v3, :cond_2f89

    .line 852
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_2f89

    goto/16 :goto_3087

    .line 853
    :cond_2f89
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_2f8d
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_3087

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 854
    iget-object v9, v9, Lcom/xuannguyen/cmtoppo/core/RomImage;->input:Ljava/lang/String;

    .line 855
    invoke-static {v9, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_2f8d

    .line 856
    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v9

    move-object/from16 v15, v18

    sparse-switch v9, :sswitch_data_39be

    :goto_2fac
    move-object/from16 v9, v51

    goto :goto_2ffe

    :sswitch_2faf
    invoke-virtual {v3, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2fb6

    :goto_2fb5
    goto :goto_2fac

    .line 857
    :cond_2fb6
    invoke-static/range {v48 .. v48}, Lkotlin/UnsignedKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    :goto_2fba
    move-object/from16 v9, v51

    goto :goto_3005

    .line 858
    :sswitch_2fbd
    const-string v9, "find_x8_pro"

    invoke-virtual {v3, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2fc6

    goto :goto_2fb5

    .line 859
    :cond_2fc6
    invoke-static/range {v49 .. v49}, Lkotlin/UnsignedKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    goto :goto_2fba

    .line 860
    :sswitch_2fcb
    const-string v9, "find_n5"

    invoke-virtual {v3, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2fd4

    goto :goto_2fb5

    .line 861
    :cond_2fd4
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_2fe9

    const-string v3, "my_region"

    const-string v9, "oplusstanvbk"

    const-string v10, "aop_config"

    filled-new-array {v10, v3, v9}, [Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    goto :goto_2fba

    :cond_2fe9
    const-string v3, "aop_config"

    const-string v9, "oplusstanvbk"

    filled-new-array {v3, v9}, [Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    goto :goto_2fba

    :sswitch_2ff6
    move-object/from16 v9, v51

    .line 862
    invoke-virtual {v3, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3001

    :goto_2ffe
    move-object/from16 v3, v29

    goto :goto_3005

    .line 863
    :cond_3001
    invoke-static/range {v49 .. v49}, Lkotlin/UnsignedKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    .line 864
    :goto_3005
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v10

    if-eqz v10, :cond_3083

    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->length()I

    move-result v10

    if-lez v10, :cond_3012

    goto :goto_3024

    :cond_3012
    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    invoke-static {v10, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_3083

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSourceRegion()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_3083

    :goto_3024
    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    move-object/from16 v18, v10

    .line 865
    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 866
    invoke-interface/range {v18 .. v18}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v18

    :goto_3031
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    move-result v20

    if-eqz v20, :cond_3052

    move-object/from16 v24, v5

    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object/from16 v20, v11

    move-object v11, v5

    check-cast v11, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 867
    iget-object v11, v11, Lcom/xuannguyen/cmtoppo/core/RomImage;->input:Ljava/lang/String;

    .line 868
    invoke-static {v11, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_304d

    .line 869
    invoke-virtual {v10, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_304d
    move-object/from16 v11, v20

    move-object/from16 v5, v24

    goto :goto_3031

    :cond_3052
    move-object/from16 v24, v5

    move-object/from16 v20, v11

    .line 870
    new-instance v5, Ljava/util/ArrayList;

    invoke-static {v10}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    move-result v11

    invoke-direct {v5, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 871
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v11

    move-object/from16 v31, v4

    const/4 v4, 0x0

    :goto_3066
    if-ge v4, v11, :cond_307c

    invoke-virtual {v10, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v18

    add-int/lit8 v4, v4, 0x1

    move/from16 p2, v4

    .line 872
    move-object/from16 v4, v18

    check-cast v4, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 873
    iget-object v4, v4, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 874
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move/from16 v4, p2

    goto :goto_3066

    .line 875
    :cond_307c
    invoke-static {v5, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3083

    goto :goto_3091

    :cond_3083
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_3087
    :goto_3087
    move-object/from16 v31, v4

    move-object/from16 v24, v5

    move-object/from16 v20, v11

    move-object/from16 v15, v18

    move-object/from16 v9, v51

    .line 876
    :goto_3091
    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    if-eqz v3, :cond_309d

    .line 877
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_309d

    goto/16 :goto_312c

    .line 878
    :cond_309d
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_30a1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_312c

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 879
    iget-object v5, v4, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 880
    sget-object v10, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->IMAGE_NAME_REGEX:Lkotlin/text/Regex;

    .line 881
    invoke-virtual {v10, v5}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_3128

    .line 882
    iget-object v5, v4, Lcom/xuannguyen/cmtoppo/core/RomImage;->entry:Ljava/lang/String;

    .line 883
    iget-object v10, v4, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 884
    new-instance v11, Ljava/lang/StringBuilder;

    move-object/from16 p2, v3

    const-string v3, "images/"

    invoke-direct {v11, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ".img"

    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v5, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3128

    .line 885
    iget-wide v10, v4, Lcom/xuannguyen/cmtoppo/core/RomImage;->bytes:J

    cmp-long v3, v10, v34

    if-lez v3, :cond_3128

    move-wide/from16 v41, v10

    .line 886
    iget-wide v10, v4, Lcom/xuannguyen/cmtoppo/core/RomImage;->capacity:J

    cmp-long v3, v10, v41

    if-gez v3, :cond_30f0

    .line 887
    iget-boolean v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtimeReady:Z

    if-nez v3, :cond_3128

    .line 888
    iget-boolean v3, v4, Lcom/xuannguyen/cmtoppo/core/RomImage;->logical:Z

    if-nez v3, :cond_3128

    cmp-long v3, v10, v34

    if-nez v3, :cond_3128

    .line 889
    :cond_30f0
    iget-object v3, v4, Lcom/xuannguyen/cmtoppo/core/RomImage;->hash:Ljava/lang/String;

    .line 890
    sget-object v5, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->PROFILE_HEX64_REGEX:Lkotlin/text/Regex;

    .line 891
    invoke-virtual {v5, v3}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_3124

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimUpgrade()Z

    move-result v3

    if-eqz v3, :cond_3128

    const-string v3, "vendor_boot"

    filled-new-array {v3, v1, v8}, [Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v3

    .line 892
    iget-object v5, v4, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 893
    invoke-interface {v3, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3128

    .line 894
    iget-object v3, v4, Lcom/xuannguyen/cmtoppo/core/RomImage;->input:Ljava/lang/String;

    .line 895
    const-string v5, "generated"

    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3128

    .line 896
    iget-object v3, v4, Lcom/xuannguyen/cmtoppo/core/RomImage;->hash:Ljava/lang/String;

    .line 897
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_3128

    :cond_3124
    move-object/from16 v3, p2

    goto/16 :goto_30a1

    .line 898
    :cond_3128
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 899
    :cond_312c
    :goto_312c
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtimeReady:Z

    if-nez v1, :cond_3155

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v1

    if-eqz v1, :cond_3151

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->releaseStatus:Ljava/lang/String;

    const-string v3, "pending_inputs"

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3151

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rootHash:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_3151

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceKernel:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_3151

    goto :goto_3155

    :cond_3151
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 900
    :cond_3155
    :goto_3155
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    const-string v3, "realme_gt8_pro"

    if-eqz v1, :cond_3493

    .line 901
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v4

    sparse-switch v4, :sswitch_data_39d0

    goto/16 :goto_33f2

    :sswitch_3166
    invoke-virtual {v1, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_316e

    goto/16 :goto_33f2

    .line 902
    :cond_316e
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getInlineCapacityGuard()Z

    move-result v1

    if-eqz v1, :cond_31bb

    filled-new-array {v7, v14}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_31bb

    .line 903
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3198

    const-wide v4, 0x480000000L

    goto :goto_319d

    :cond_3198
    const-wide v4, 0x47fc00000L

    :goto_319d
    if-nez v1, :cond_31a0

    goto :goto_31bb

    :cond_31a0
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    cmp-long v1, v1, v4

    if-nez v1, :cond_31bb

    .line 904
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v5, v27

    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    move-object/from16 v2, v25

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_31bb

    :cond_31b8
    :goto_31b8
    const/4 v1, 0x1

    goto/16 :goto_343c

    :cond_31bb
    :goto_31bb
    const/4 v1, 0x0

    goto/16 :goto_343c

    :sswitch_31be
    move-object/from16 v2, v25

    move-object/from16 v5, v27

    .line 905
    const-string v4, "find_x8_pro"

    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_31cc

    goto/16 :goto_33f2

    .line 906
    :cond_31cc
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getInlineCapacityGuard()Z

    move-result v1

    if-eqz v1, :cond_31bb

    filled-new-array {v7, v14}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v1, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_31bb

    .line 907
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_31f6

    const-wide v6, 0x395000000L

    goto :goto_31fb

    :cond_31f6
    const-wide v6, 0x394c00000L

    :goto_31fb
    if-nez v1, :cond_31fe

    goto :goto_3206

    :cond_31fe
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v8

    cmp-long v1, v8, v6

    if-eqz v1, :cond_3222

    .line 908
    :goto_3206
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    const-string v4, "fb089a8b86bb559452e7e80d0e8b8d548b1ac10f1afadc779193fe5b54bce64d"

    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_31bb

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-nez v1, :cond_3215

    goto :goto_31bb

    :cond_3215
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    const-wide v8, 0x394c00000L

    cmp-long v1, v6, v8

    if-nez v1, :cond_31bb

    .line 909
    :cond_3222
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_31bb

    goto :goto_31b8

    :sswitch_322f
    move-object/from16 v2, v25

    move-object/from16 v5, v27

    .line 910
    const-string v4, "oppo_pad_mini"

    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_323d

    goto/16 :goto_33f2

    .line 911
    :cond_323d
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    const-string v4, "v2_padmini_glo16_601_global16_601_cnodm_wipe"

    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_31bb

    .line 912
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getInlineCapacityGuard()Z

    move-result v1

    if-eqz v1, :cond_31bb

    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-eqz v1, :cond_31bb

    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    if-nez v1, :cond_31bb

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    invoke-static {v1, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_31bb

    .line 913
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSourceRegion()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_31bb

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_31bb

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceVersion:Ljava/lang/String;

    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetVersion:Ljava/lang/String;

    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_31bb

    .line 914
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetVersion:Ljava/lang/String;

    const-string v4, "OPD2516_16.0.10.601(EX01)"

    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_31bb

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceFingerprint:Ljava/lang/String;

    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetFingerprint:Ljava/lang/String;

    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_31bb

    .line 915
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-nez v1, :cond_3295

    goto/16 :goto_31bb

    :cond_3295
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    const-wide v8, 0x3cec00000L

    cmp-long v1, v6, v8

    if-nez v1, :cond_31bb

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetGroupBytes:Ljava/lang/Long;

    if-nez v1, :cond_32a8

    goto/16 :goto_31bb

    :cond_32a8
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    const-wide v8, 0x3ce800000L

    cmp-long v1, v6, v8

    if-nez v1, :cond_31bb

    .line 916
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->replacements:Ljava/util/Map;

    const-string v4, "d8de2e8c8660eedd337cce822305dbf8d78d1c830af4c46e384d386de1d2dfa3"

    move-object/from16 v12, v30

    invoke-static {v12, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v4

    invoke-static {v4}, Lkotlin/collections/MapsKt__MapsKt;->mapOf(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v4

    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_31bb

    .line 917
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_31bb

    goto/16 :goto_31b8

    :sswitch_32d7
    move-object/from16 v2, v25

    move-object/from16 v5, v27

    .line 918
    const-string v4, "find_x9"

    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_32e5

    goto/16 :goto_33f2

    .line 919
    :cond_32e5
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getInlineCapacityGuard()Z

    move-result v1

    if-eqz v1, :cond_31bb

    filled-new-array {v7, v14}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v1, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_31bb

    .line 920
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_330f

    const-wide v6, 0x480000000L

    goto :goto_3314

    :cond_330f
    const-wide v6, 0x47fc00000L

    :goto_3314
    if-nez v1, :cond_3318

    goto/16 :goto_31bb

    :cond_3318
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v8

    cmp-long v1, v8, v6

    if-nez v1, :cond_31bb

    .line 921
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_31bb

    goto/16 :goto_31b8

    .line 922
    :sswitch_332e
    invoke-virtual {v1, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3336

    goto/16 :goto_33f2

    .line 923
    :cond_3336
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3348

    const-wide v4, 0x4a9000000L

    goto :goto_334d

    :cond_3348
    const-wide v4, 0x4b6000000L

    :goto_334d
    if-nez v1, :cond_3351

    goto/16 :goto_31bb

    :cond_3351
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    cmp-long v1, v1, v4

    if-nez v1, :cond_31bb

    goto/16 :goto_31b8

    :sswitch_335b
    move-object/from16 v5, v27

    .line 924
    invoke-virtual {v1, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3365

    goto/16 :goto_33f2

    .line 925
    :cond_3365
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getX10Policy()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_3387

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-nez v1, :cond_3378

    goto/16 :goto_31bb

    :cond_3378
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    const-wide v4, 0x553000000L

    cmp-long v1, v1, v4

    if-nez v1, :cond_31bb

    goto/16 :goto_31b8

    .line 926
    :cond_3387
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    invoke-virtual {v1, v12}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "x10_ota"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_31bb

    .line 927
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getX10Policy()Ljava/lang/String;

    move-result-object v1

    move-object/from16 v2, p1

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_33c1

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_33c1

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-nez v1, :cond_33b4

    goto :goto_33c1

    :cond_33b4
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    const-wide v4, 0x552c00000L

    cmp-long v1, v1, v4

    if-eqz v1, :cond_31b8

    .line 928
    :cond_33c1
    :goto_33c1
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getX10Policy()Ljava/lang/String;

    move-result-object v1

    const-string v2, "restore"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_31bb

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_31bb

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-nez v1, :cond_33dd

    goto/16 :goto_31bb

    :cond_33dd
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    const-wide v4, 0x514000000L

    cmp-long v1, v1, v4

    if-nez v1, :cond_31bb

    goto/16 :goto_31b8

    .line 929
    :sswitch_33ec
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3413

    :goto_33f2
    const-wide v1, 0x494800000L

    .line 930
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    const-wide v4, 0x4c3000000L

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    filled-new-array {v1, v2}, [Ljava/lang/Long;

    move-result-object v1

    invoke-static {v1}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    invoke-interface {v1, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_343c

    .line 931
    :cond_3413
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    if-nez v1, :cond_3419

    goto/16 :goto_31bb

    :cond_3419
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    const-wide v6, 0x467000000L

    cmp-long v1, v4, v6

    if-nez v1, :cond_31bb

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-virtual {v4, v2}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v4

    if-nez v1, :cond_3432

    goto/16 :goto_31bb

    :cond_3432
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    cmp-long v1, v1, v4

    if-nez v1, :cond_31bb

    goto/16 :goto_31b8

    .line 932
    :goto_343c
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimLockUpgrade()Z

    move-result v2

    if-nez v2, :cond_3476

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->keepLayout:Z

    if-nez v2, :cond_3476

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-eqz v2, :cond_344e

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    if-eqz v2, :cond_3476

    :cond_344e
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    move-result v2

    if-eqz v2, :cond_348f

    sget-object v2, Lcom/xuannguyen/cmtoppo/core/OemProfilePolicy;->fields:Ljava/util/Set;

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/OemProfilePolicy;->keepRestore(Lorg/json/JSONObject;)Z

    move-result v2

    if-nez v2, :cond_3476

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/OemProfilePolicy;->keepReserve(Lorg/json/JSONObject;)Z

    move-result v2

    if-nez v2, :cond_3476

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/OemProfilePolicy;->restoreWipe(Lorg/json/JSONObject;)Z

    move-result v2

    if-nez v2, :cond_3476

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/OemProfilePolicy;->x9uSuperSync(Lorg/json/JSONObject;)Z

    move-result v2

    if-eqz v2, :cond_348f

    :cond_3476
    if-eqz v1, :cond_348f

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetGroupBytes:Ljava/lang/Long;

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    const-wide/32 v6, 0x400000

    sub-long/2addr v4, v6

    if-eqz v1, :cond_348f

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    cmp-long v1, v1, v4

    if-nez v1, :cond_348f

    goto :goto_3493

    :cond_348f
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 933
    :cond_3493
    :goto_3493
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueSetupHash:Ljava/lang/String;

    if-eqz v1, :cond_36ef

    .line 934
    new-instance v1, Lorg/json/JSONObject;

    new-instance v2, Ljava/lang/String;

    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueSetupManifest:[B

    sget-object v5, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v2, v4, v5}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    invoke-direct {v1, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 935
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v2

    if-eqz v2, :cond_36eb

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimLockUpgrade()Z

    move-result v2

    if-nez v2, :cond_34b5

    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-eqz v2, :cond_36eb

    :cond_34b5
    move-object/from16 v8, v50

    filled-new-array {v8, v3}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v2

    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    invoke-interface {v2, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_36eb

    .line 936
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_34d2

    const-string v2, "core/shared/realme_gt8pro_boot_v1.zip"

    goto :goto_34dd

    :cond_34d2
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimLockUpgrade()Z

    move-result v2

    if-eqz v2, :cond_34db

    const-string v2, "core/shared/x9ultra_sms_boot_v1.zip"

    goto :goto_34dd

    :cond_34db
    const-string v2, "core/shared/x9ultra_rescue_setup_v1.zip"

    .line 937
    :goto_34dd
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueSetupAsset:Ljava/lang/String;

    invoke-static {v4, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_36e7

    .line 938
    const-string v2, "deviceId"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_36e3

    const-string v2, "sessionSchema"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v2

    const/4 v15, 0x3

    if-ne v2, v15, :cond_36e3

    const-string v2, "wipeRequired"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    move-result v2

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimLockUpgrade()Z

    move-result v4

    const/16 v16, 0x1

    xor-int/lit8 v4, v4, 0x1

    if-ne v2, v4, :cond_36e3

    move-object/from16 v9, v28

    .line 939
    invoke-virtual {v1, v9}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v2

    .line 940
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    move-result v4

    const/4 v5, 0x2

    if-ne v4, v5, :cond_36df

    .line 941
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    move-result v4

    const/4 v10, 0x0

    invoke-static {v10, v4}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    move-result-object v4

    .line 942
    invoke-static {v4}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    move-result v5

    invoke-static {v5}, Lkotlin/collections/MapsKt__MapsKt;->mapCapacity(I)I

    move-result v5

    const/16 v6, 0x10

    invoke-static {v5, v6}, Lkotlin/UnsignedKt;->coerceAtLeast(II)I

    move-result v5

    .line 943
    new-instance v6, Ljava/util/LinkedHashMap;

    invoke-direct {v6, v5}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 944
    invoke-virtual {v4}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_3539
    move-object v5, v4

    check-cast v5, Lkotlin/ranges/IntProgressionIterator;

    invoke-virtual {v5}, Lkotlin/ranges/IntProgressionIterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_35e5

    invoke-virtual {v5}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    move-result v5

    .line 945
    invoke-virtual {v2, v5}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v5

    move-object/from16 v9, v36

    invoke-virtual {v5, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    move-object/from16 v8, v37

    .line 946
    invoke-virtual {v5, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    new-instance v11, Ljava/lang/StringBuilder;

    const-string v12, "images/"

    invoke-direct {v11, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v12, ".img"

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-static {v10, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_35e1

    move-object/from16 v11, v39

    invoke-virtual {v5, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 947
    sget-object v12, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->PROFILE_HEX64_REGEX:Lkotlin/text/Regex;

    .line 948
    invoke-virtual {v12, v10}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_35e1

    move-object/from16 v10, v33

    .line 949
    invoke-virtual {v5, v10}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v12

    move-object/from16 v15, v22

    invoke-static {v7, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_3592

    const-wide/32 v22, 0x100000

    goto :goto_3595

    :cond_3592
    const-wide/32 v22, 0x300000

    :goto_3595
    cmp-long v12, v12, v22

    if-nez v12, :cond_35dd

    .line 950
    const-string v12, "partitions"

    invoke-virtual {v5, v12}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v5

    .line 951
    invoke-virtual {v5}, Lorg/json/JSONArray;->length()I

    move-result v12

    const/4 v13, 0x0

    invoke-static {v13, v12}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    move-result-object v12

    .line 952
    new-instance v13, Ljava/util/ArrayList;

    move-object/from16 p1, v2

    invoke-static {v12}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    move-result v2

    invoke-direct {v13, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 953
    invoke-virtual {v12}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_35b7
    move-object v12, v2

    check-cast v12, Lkotlin/ranges/IntProgressionIterator;

    invoke-virtual {v12}, Lkotlin/ranges/IntProgressionIterator;->hasNext()Z

    move-result v18

    if-eqz v18, :cond_35c4

    .line 954
    invoke-static {v12, v5, v13}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m$1(Lkotlin/ranges/IntProgressionIterator;Lorg/json/JSONArray;Ljava/util/ArrayList;)V

    goto :goto_35b7

    .line 955
    :cond_35c4
    invoke-static {v7, v13}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v2

    .line 956
    iget-object v5, v2, Lkotlin/Pair;->first:Ljava/lang/Object;

    .line 957
    iget-object v2, v2, Lkotlin/Pair;->second:Ljava/lang/Object;

    .line 958
    invoke-interface {v6, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v2, p1

    move-object/from16 v37, v8

    move-object/from16 v36, v9

    move-object/from16 v33, v10

    move-object/from16 v39, v11

    move-object/from16 v22, v15

    goto/16 :goto_3539

    .line 959
    :cond_35dd
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 960
    :cond_35e1
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_35e5
    move-object/from16 v15, v22

    .line 961
    const-string v2, "abl_a"

    const-string v4, "abl_b"

    filled-new-array {v2, v4}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    invoke-static {v15, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v2

    invoke-static/range {p5 .. p5}, Lkotlin/UnsignedKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    move-object/from16 v5, p5

    invoke-static {v5, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v4

    filled-new-array {v2, v4}, [Lkotlin/Pair;

    move-result-object v2

    invoke-static {v2}, Lkotlin/collections/MapsKt__MapsKt;->mapOf([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v2

    invoke-static {v6, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_36db

    .line 962
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimLockUpgrade()Z

    move-result v2

    if-eqz v2, :cond_36bf

    .line 963
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueImages:Ljava/util/List;

    .line 964
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    move-object/from16 v6, p3

    const/4 v4, 0x0

    :cond_361e
    :goto_361e
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_363c

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    .line 965
    move-object v8, v7

    check-cast v8, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 966
    iget-object v8, v8, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 967
    invoke-static {v8, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_361e

    if-nez v4, :cond_3638

    move-object v6, v7

    const/4 v4, 0x1

    goto :goto_361e

    .line 968
    :cond_3638
    invoke-static/range {v45 .. v45}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_363c
    if-eqz v4, :cond_36bb

    .line 969
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 970
    iget-object v2, v6, Lcom/xuannguyen/cmtoppo/core/RomImage;->hash:Ljava/lang/String;

    .line 971
    const-string v4, "b2e0a8c4e54418ba09bf0c08d71724020030b11f6416e409002aab0fa73bfee0"

    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_36b7

    .line 972
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueImages:Ljava/util/List;

    .line 973
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    move-object/from16 v4, p3

    const/4 v5, 0x0

    :cond_3653
    :goto_3653
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_3671

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    .line 974
    move-object v7, v6

    check-cast v7, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 975
    iget-object v7, v7, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 976
    invoke-static {v7, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_3653

    if-nez v5, :cond_366d

    move-object v4, v6

    const/4 v5, 0x1

    goto :goto_3653

    .line 977
    :cond_366d
    invoke-static/range {v45 .. v45}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_3671
    if-eqz v5, :cond_36b3

    .line 978
    check-cast v4, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 979
    iget-object v2, v4, Lcom/xuannguyen/cmtoppo/core/RomImage;->hash:Ljava/lang/String;

    .line 980
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    .line 981
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    move-object/from16 v6, p3

    const/4 v5, 0x0

    :cond_3680
    :goto_3680
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_369e

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    .line 982
    move-object v8, v7

    check-cast v8, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 983
    iget-object v8, v8, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 984
    invoke-static {v8, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_3680

    if-nez v5, :cond_369a

    move-object v6, v7

    const/4 v5, 0x1

    goto :goto_3680

    .line 985
    :cond_369a
    invoke-static/range {v45 .. v45}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_369e
    if-eqz v5, :cond_36af

    .line 986
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 987
    iget-object v4, v6, Lcom/xuannguyen/cmtoppo/core/RomImage;->hash:Ljava/lang/String;

    .line 988
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_36ab

    goto :goto_36bf

    :cond_36ab
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 989
    :cond_36af
    invoke-static/range {v44 .. v44}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m(Ljava/lang/String;)V

    throw p3

    :cond_36b3
    invoke-static/range {v44 .. v44}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m(Ljava/lang/String;)V

    throw p3

    .line 990
    :cond_36b7
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 991
    :cond_36bb
    invoke-static/range {v44 .. v44}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m(Ljava/lang/String;)V

    throw p3

    .line 992
    :cond_36bf
    :goto_36bf
    const-string v2, "romImageOverrides"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    invoke-virtual {v1}, Lorg/json/JSONObject;->length()I

    move-result v2

    const/4 v10, 0x1

    if-ne v2, v10, :cond_36d7

    invoke-virtual {v1, v15}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_36d7

    goto :goto_370c

    :cond_36d7
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 993
    :cond_36db
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 994
    :cond_36df
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 995
    :cond_36e3
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 996
    :cond_36e7
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 997
    :cond_36eb
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_36ef
    move-object/from16 v15, v22

    const/4 v10, 0x1

    .line 998
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueSetupAsset:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_36fb

    goto :goto_370c

    :cond_36fb
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    move-result v1

    if-nez v1, :cond_370c

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSuperSync()Z

    move-result v1

    if-eqz v1, :cond_3708

    goto :goto_370c

    :cond_3708
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 999
    :cond_370c
    :goto_370c
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3801

    .line 1000
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v4, v31

    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    const-string v2, "fingerprintBrand"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "realme"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_37fd

    .line 1001
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    move-result v1

    if-nez v1, :cond_3803

    .line 1002
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    move-object/from16 v11, v20

    invoke-static {v1, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_375a

    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->manualRoot:Z

    if-nez v1, :cond_377c

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    if-eqz v1, :cond_3747

    .line 1003
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->rootKind:Ljava/lang/String;

    :goto_3744
    move-object/from16 v2, v43

    goto :goto_374a

    :cond_3747
    move-object/from16 v1, p3

    goto :goto_3744

    .line 1004
    :goto_374a
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_377c

    .line 1005
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    const-string v2, "d119df47c0944294ad242a2e6b155406e47f26663d3d464e1c45db97423c2562"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_377c

    .line 1006
    :cond_375a
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    move-object/from16 v5, v24

    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_37f9

    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->manualRoot:Z

    if-eqz v1, :cond_37f9

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSourceRegion()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_37f9

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_37f9

    .line 1007
    :cond_377c
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-eqz v1, :cond_37f5

    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    if-nez v1, :cond_37f5

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueSetupHash:Ljava/lang/String;

    if-eqz v1, :cond_37f5

    .line 1008
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueImages:Ljava/util/List;

    .line 1009
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move-object/from16 v2, p3

    const/4 v5, 0x0

    :cond_3791
    :goto_3791
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_37af

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 1010
    move-object v6, v3

    check-cast v6, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 1011
    iget-object v6, v6, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 1012
    invoke-static {v6, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3791

    if-nez v5, :cond_37ab

    move-object v2, v3

    move v5, v10

    goto :goto_3791

    .line 1013
    :cond_37ab
    invoke-static/range {v45 .. v45}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_37af
    if-eqz v5, :cond_37f1

    .line 1014
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 1015
    iget-object v1, v2, Lcom/xuannguyen/cmtoppo/core/RomImage;->hash:Ljava/lang/String;

    .line 1016
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    .line 1017
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    move-object/from16 v3, p3

    const/4 v5, 0x0

    :cond_37be
    :goto_37be
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_37dc

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    .line 1018
    move-object v7, v6

    check-cast v7, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 1019
    iget-object v7, v7, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 1020
    invoke-static {v7, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_37be

    if-nez v5, :cond_37d8

    move-object v3, v6

    move v5, v10

    goto :goto_37be

    .line 1021
    :cond_37d8
    invoke-static/range {v45 .. v45}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_37dc
    if-eqz v5, :cond_37ed

    .line 1022
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 1023
    iget-object v2, v3, Lcom/xuannguyen/cmtoppo/core/RomImage;->hash:Ljava/lang/String;

    .line 1024
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_37e9

    goto :goto_3803

    :cond_37e9
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 1025
    :cond_37ed
    invoke-static/range {v44 .. v44}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m(Ljava/lang/String;)V

    throw p3

    :cond_37f1
    invoke-static/range {v44 .. v44}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m(Ljava/lang/String;)V

    throw p3

    .line 1026
    :cond_37f5
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 1027
    :cond_37f9
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 1028
    :cond_37fd
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_3801
    move-object/from16 v4, v31

    .line 1029
    :cond_3803
    :goto_3803
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    const-string v2, "sim2"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_38d1

    .line 1030
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    if-nez v1, :cond_38cd

    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v1

    if-eqz v1, :cond_381b

    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    if-nez v1, :cond_38cd

    .line 1031
    :cond_381b
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v1

    if-nez v1, :cond_383a

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceFingerprint:Ljava/lang/String;

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetFingerprint:Ljava/lang/String;

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3836

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceVersion:Ljava/lang/String;

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetVersion:Ljava/lang/String;

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3836

    goto :goto_383a

    :cond_3836
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 1032
    :cond_383a
    :goto_383a
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    move-result v1

    if-eqz v1, :cond_3859

    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    move-object/from16 v12, v17

    invoke-virtual {v1, v12}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    move-object/from16 v2, v21

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "find_x9"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3859

    sget-object v1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->X9_SIM2:Ljava/util/Map;

    goto :goto_3865

    :cond_3859
    const-string v1, "2028c6433c4f9310d0f165b800b26316f649a5c6d9e75c0c4a8387038e4882f3"

    move-object/from16 v3, v48

    invoke-static {v3, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    invoke-static {v1}, Lkotlin/collections/MapsKt__MapsKt;->mapOf(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v1

    .line 1033
    :goto_3865
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->replacements:Ljava/util/Map;

    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_38c9

    .line 1034
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_3875
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_38d1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    .line 1035
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    move-object/from16 v7, p3

    const/4 v6, 0x0

    :cond_3896
    :goto_3896
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_38b4

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    .line 1036
    move-object v9, v8

    check-cast v9, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 1037
    iget-object v9, v9, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 1038
    invoke-static {v9, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_3896

    if-nez v6, :cond_38b0

    move-object v7, v8

    move v6, v10

    goto :goto_3896

    .line 1039
    :cond_38b0
    invoke-static/range {v45 .. v45}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_38b4
    if-eqz v6, :cond_38c5

    .line 1040
    check-cast v7, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 1041
    iget-object v3, v7, Lcom/xuannguyen/cmtoppo/core/RomImage;->hash:Ljava/lang/String;

    .line 1042
    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_38c1

    goto :goto_3875

    :cond_38c1
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 1043
    :cond_38c5
    invoke-static/range {v44 .. v44}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m(Ljava/lang/String;)V

    throw p3

    .line 1044
    :cond_38c9
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 1045
    :cond_38cd
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 1046
    :cond_38d1
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->copiesDevice:Z

    if-eqz v1, :cond_3954

    .line 1047
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->replacementAssets:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v1

    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->replacements:Ljava/util/Map;

    invoke-interface {v2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3950

    .line 1048
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->replacementAssets:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    .line 1049
    instance-of v2, v1, Ljava/util/Collection;

    if-eqz v2, :cond_38fd

    move-object v2, v1

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_38fd

    goto :goto_391a

    .line 1050
    :cond_38fd
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_3901
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_391a

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 1051
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->SHARED_ASSET_REGEX:Lkotlin/text/Regex;

    .line 1052
    invoke-virtual {v3, v2}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_3916

    goto :goto_3901

    :cond_3916
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 1053
    :cond_391a
    :goto_391a
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    if-eqz v1, :cond_3925

    .line 1054
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_3925

    goto :goto_3954

    .line 1055
    :cond_3925
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_3929
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3954

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 1056
    iget-object v3, v2, Lcom/xuannguyen/cmtoppo/core/RomImage;->input:Ljava/lang/String;

    .line 1057
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->replacements:Ljava/util/Map;

    .line 1058
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 1059
    invoke-interface {v5, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3944

    move-object/from16 v2, v40

    goto :goto_3945

    :cond_3944
    move-object v2, v4

    :goto_3945
    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_394c

    goto :goto_3929

    :cond_394c
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 1060
    :cond_3950
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 1061
    :cond_3954
    :goto_3954
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->replacements:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_395e
    :goto_395e
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_39a5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_397c
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3992

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 1062
    iget-object v6, v6, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 1063
    invoke-static {v6, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_397c

    goto :goto_3994

    :cond_3992
    move-object/from16 v5, p3

    :goto_3994
    check-cast v5, Lcom/xuannguyen/cmtoppo/core/RomImage;

    if-eqz v5, :cond_395e

    .line 1064
    iget-object v3, v5, Lcom/xuannguyen/cmtoppo/core/RomImage;->hash:Ljava/lang/String;

    .line 1065
    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_39a1

    goto :goto_395e

    :cond_39a1
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :cond_39a5
    :goto_39a5
    return-void

    .line 1066
    :cond_39a6
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 1067
    :cond_39aa
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 1068
    :cond_39ae
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 1069
    :cond_39b2
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 1070
    :cond_39b6
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    .line 1071
    :cond_39ba
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    throw p3

    :sswitch_data_39be
    .sparse-switch
        -0x5d49285c -> :sswitch_2ff6
        -0x32da8a33 -> :sswitch_2fcb
        0x401365f4 -> :sswitch_2fbd
        0x40217d75 -> :sswitch_2faf
    .end sparse-switch

    :sswitch_data_39d0
    .sparse-switch
        -0x7614f230 -> :sswitch_33ec
        -0x5d49285c -> :sswitch_335b
        -0x32da8a32 -> :sswitch_332e
        -0x32da88f9 -> :sswitch_32d7
        0xba62e42 -> :sswitch_322f
        0x401365f4 -> :sswitch_31be
        0x40217d75 -> :sswitch_3166
    .end sparse-switch
.end method

.method public constructor <init>([BLjava/lang/String;Lcom/xuannguyen/cmtoppo/core/RuntimePackage;Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;Ljava/lang/String;I)V
    .registers 9

    and-int/lit8 v0, p6, 0x2

    const/4 v1, 0x0

    if-eqz v0, :cond_6

    move-object p2, v1

    :cond_6
    and-int/lit8 v0, p6, 0x4

    if-eqz v0, :cond_b

    move-object p3, v1

    :cond_b
    and-int/lit8 v0, p6, 0x8

    if-eqz v0, :cond_10

    move-object p4, v1

    :cond_10
    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_15

    move-object p5, v1

    .line 1072
    :cond_15
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1073
    invoke-direct/range {p0 .. p5}, Lcom/xuannguyen/cmtoppo/core/RomProfile;-><init>([BLjava/lang/String;Lcom/xuannguyen/cmtoppo/core/RuntimePackage;Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final acceptsArchive(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
    .registers 12

    .line 1
    invoke-static {p1, p2, p3}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceCompatibility:Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;

    .line 6
    .line 7
    if-eqz p0, :cond_ff

    .line 8
    .line 9
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->policy:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->source:Lorg/json/JSONObject;

    .line 12
    .line 13
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->profile:Lorg/json/JSONObject;

    .line 14
    .line 15
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->family:Lkotlin/Pair;

    .line 16
    .line 17
    if-nez v4, :cond_4d

    .line 18
    .line 19
    const-string v4, "snapshotBackend"

    .line 20
    .line 21
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    const-string v5, "oem_update_engine"

    .line 26
    .line 27
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_4d

    .line 32
    .line 33
    const-string v4, "exactFingerprint"

    .line 34
    .line 35
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    invoke-static {v5}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    if-nez v5, :cond_4d

    .line 47
    .line 48
    const-string v5, "manifestFingerprint"

    .line 49
    .line 50
    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    invoke-static {v5}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    if-eqz v5, :cond_4d

    .line 62
    .line 63
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, p1, v4}, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->exactBuildMatches(Ljava/lang/String;Ljava/lang/String;)Z

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    if-nez v4, :cond_4d

    .line 75
    .line 76
    goto/16 :goto_ff

    .line 77
    .line 78
    :cond_4d
    invoke-static {p1}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->globalDeviceByFingerprint(Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    const/4 v5, 0x1

    .line 83
    if-eqz v4, :cond_6b

    .line 84
    .line 85
    invoke-static {p3}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->deviceByProject(Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    if-eqz v4, :cond_6b

    .line 90
    .line 91
    iget-object v6, p0, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->device:Lorg/json/JSONObject;

    .line 92
    .line 93
    const-string v7, "id"

    .line 94
    .line 95
    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    invoke-virtual {v4, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v4

    .line 103
    xor-int/2addr v4, v5

    .line 104
    if-ne v4, v5, :cond_6b

    .line 105
    .line 106
    goto/16 :goto_ff

    .line 107
    .line 108
    :cond_6b
    const-string v4, "flow"

    .line 109
    .line 110
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    const-string v4, "sim2"

    .line 115
    .line 116
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v3

    .line 120
    if-eqz v3, :cond_7b

    .line 121
    .line 122
    goto/16 :goto_ff

    .line 123
    .line 124
    :cond_7b
    const-string v3, "archive"

    .line 125
    .line 126
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    if-eqz v3, :cond_f0

    .line 131
    .line 132
    const-string p0, "fingerprintBrand"

    .line 133
    .line 134
    const-string p3, "OPPO"

    .line 135
    .line 136
    invoke-virtual {v2, p0, p3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    const-string p3, "products"

    .line 141
    .line 142
    invoke-static {p3, v3}, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->strings(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/util/List;

    .line 143
    .line 144
    .line 145
    move-result-object p3

    .line 146
    invoke-interface {p3}, Ljava/util/Collection;->isEmpty()Z

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    if-eqz v1, :cond_98

    .line 151
    .line 152
    goto :goto_ff

    .line 153
    :cond_98
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 154
    .line 155
    .line 156
    move-result-object p3

    .line 157
    :cond_9c
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    if-eqz v1, :cond_ff

    .line 162
    .line 163
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    check-cast v1, Ljava/lang/String;

    .line 168
    .line 169
    new-instance v2, Ljava/lang/StringBuilder;

    .line 170
    .line 171
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    const-string v4, "/"

    .line 178
    .line 179
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    invoke-static {p1, v1, v0}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 193
    .line 194
    .line 195
    move-result v1

    .line 196
    if-eqz v1, :cond_9c

    .line 197
    .line 198
    const-string p0, "versionPattern"

    .line 199
    .line 200
    invoke-virtual {v3, p0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    new-instance p1, Ljava/lang/StringBuilder;

    .line 205
    .line 206
    const-string p3, "(?<![0-9.])"

    .line 207
    .line 208
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    const-string p0, "(?![0-9.])"

    .line 215
    .line 216
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object p0

    .line 223
    invoke-static {p0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 228
    .line 229
    .line 230
    invoke-virtual {p0, p2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 231
    .line 232
    .line 233
    move-result-object p0

    .line 234
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 235
    .line 236
    .line 237
    move-result p0

    .line 238
    if-eqz p0, :cond_ff

    .line 239
    .line 240
    goto :goto_fe

    .line 241
    :cond_f0
    const-string v2, "archiveRecognized"

    .line 242
    .line 243
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 244
    .line 245
    .line 246
    move-result v1

    .line 247
    if-eqz v1, :cond_ff

    .line 248
    .line 249
    invoke-virtual {p0, p1, p2, p3}, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->recognizes(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 250
    .line 251
    .line 252
    move-result p0

    .line 253
    if-eqz p0, :cond_ff

    .line 254
    .line 255
    :goto_fe
    return v5

    .line 256
    :cond_ff
    :goto_ff
    return v0
.end method

.method public final acceptsKernel(Ljava/lang/String;Ljava/lang/String;)Z
    .registers 4

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceCompatibility:Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;

    .line 8
    .line 9
    if-eqz v0, :cond_f

    .line 10
    .line 11
    invoke-virtual {v0, p1, p2}, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->acceptsKernel(Ljava/lang/String;Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_f
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    if-lez p2, :cond_1f

    .line 21
    .line 22
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceKernel:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-eqz p0, :cond_1f

    .line 29
    .line 30
    const/4 p0, 0x1

    .line 31
    return p0

    .line 32
    :cond_1f
    const/4 p0, 0x0

    .line 33
    return p0
.end method

.method public final getApprovalOnlyKeep()Z
    .registers 2

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getKeepLab()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_18

    .line 6
    .line 7
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 8
    .line 9
    const-string v0, "keepDataRelease"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string v0, "approval_only_trial"

    .line 16
    .line 17
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_18

    .line 22
    .line 23
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_18
    const/4 p0, 0x0

    .line 26
    return p0
.end method

.method public final getBootSetupRequired()Z
    .registers 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceCompatibility:Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;

    .line 3
    .line 4
    if-eqz p0, :cond_19

    .line 5
    .line 6
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->policy:Lorg/json/JSONObject;

    .line 7
    .line 8
    const-string v1, "behavior"

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-eqz p0, :cond_19

    .line 15
    .line 16
    const-string v1, "bootSetupRequired"

    .line 17
    .line 18
    invoke-virtual {p0, v1, v0}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    const/4 v1, 0x1

    .line 23
    if-ne p0, v1, :cond_19

    .line 24
    .line 25
    return v1

    .line 26
    :cond_19
    return v0
.end method

.method public final getCapacityGuard()Z
    .registers 2

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "capacity_guard"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final getDevicePolicy()Z
    .registers 2

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "device_policy"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final getEngineApprovals$app()Ljava/util/List;
    .registers 2

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 6
    .line 7
    if-eqz v0, :cond_f

    .line 8
    .line 9
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/OemProfilePolicy;->fields:Ljava/util/Set;

    .line 10
    .line 11
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/OemProfilePolicy;->approvals(Lorg/json/JSONObject;)Ljava/util/ArrayList;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_f
    const-string v0, "engineApprovalSha256"

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-static {p0}, Lkotlin/UnsignedKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public final getFamilyKeep()Z
    .registers 2

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->keepDataEngine:Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "coloros_target_boot_v1"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final getInlineCapacityGuard()Z
    .registers 2

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 2
    .line 3
    const-string v0, "resize"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_11

    .line 10
    .line 11
    const-string v0, "mode"

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    goto :goto_12

    .line 18
    :cond_11
    const/4 p0, 0x0

    .line 19
    :goto_12
    const-string v0, "ota_capacity"

    .line 20
    .line 21
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0
.end method

.method public final getInstallCommittedCompletion()Z
    .registers 2

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->completionPolicy:Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "install_committed"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final getKeepLab()Z
    .registers 2

    .line 1
    iget p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->executorProtocol:I

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    if-ne p0, v0, :cond_7

    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :cond_7
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public final getKeepReserve()Z
    .registers 2

    .line 1
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/OemProfilePolicy;->fields:Ljava/util/Set;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 4
    .line 5
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/OemProfilePolicy;->keepReserve(Lorg/json/JSONObject;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final getLegacyLayoutSession()Z
    .registers 2

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    .line 2
    .line 3
    if-eqz v0, :cond_c

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-nez p0, :cond_c

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_c
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public final getLocalPreparation()Z
    .registers 2

    .line 1
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->copiesDevice:Z

    .line 2
    .line 3
    if-nez v0, :cond_1f

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getCapacityGuard()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1f

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getDevicePolicy()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1f

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSuperSync()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1d

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoCnCamera()Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-nez p0, :cond_1d

    .line 28
    .line 29
    goto :goto_1f

    .line 30
    :cond_1d
    const/4 p0, 0x0

    .line 31
    return p0

    .line 32
    :cond_1f
    :goto_1f
    const/4 p0, 0x1

    .line 33
    return p0
.end method

.method public final getModern()Z
    .registers 2

    .line 1
    iget p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->schema:I

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    if-ne p0, v0, :cond_7

    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :cond_7
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public final getN6Lab()Z
    .registers 2

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 2
    .line 3
    const-string v0, "labChannel"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "n6-trial"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public final getN6Preload()Z
    .registers 4

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "find_n6"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_48

    .line 10
    .line 11
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceVersion:Ljava/lang/String;

    .line 12
    .line 13
    const-string v1, "PLP110_17.0.0.109(CN01)"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_48

    .line 20
    .line 21
    const-string v0, "rootKind"

    .line 22
    .line 23
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v2, "async"

    .line 30
    .line 31
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_48

    .line 36
    .line 37
    const-string v0, "eebcfa7c5997c5c929434ef2d7eabf92a0a240f6be26bef6248360bbf904ffd3"

    .line 38
    .line 39
    const-string v2, "4d43e8ab421b92eb9e4614cdfe92369291f10ccbbf99b2d0f0edde90bf429074"

    .line 40
    .line 41
    filled-new-array {v0, v2}, [Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rootHash:Ljava/lang/String;

    .line 50
    .line 51
    invoke-interface {v0, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    if-eqz p0, :cond_48

    .line 56
    .line 57
    const-string p0, "rootAsset"

    .line 58
    .line 59
    invoke-virtual {v1, p0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    const-string v0, "core/n6_preload/x9_fixed.so"

    .line 64
    .line 65
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    if-eqz p0, :cond_48

    .line 70
    .line 71
    const/4 p0, 0x1

    .line 72
    return p0

    .line 73
    :cond_48
    const/4 p0, 0x0

    .line 74
    return p0
.end method

.method public final getN6PublicTrial()Z
    .registers 3

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "find_n6"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_22

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getN6Lab()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_22

    .line 16
    .line 17
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 18
    .line 19
    const-string v0, "releaseStatus"

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    const-string v0, "approval_only_trial"

    .line 26
    .line 27
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_22

    .line 32
    .line 33
    const/4 p0, 0x1

    .line 34
    return p0

    .line 35
    :cond_22
    const/4 p0, 0x0

    .line 36
    return p0
.end method

.method public final getOemEngine()Z
    .registers 2

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 2
    .line 3
    const-string v0, "snapshotBackend"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "oem_update_engine"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public final getOemManifestAlias()Z
    .registers 6

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_50

    .line 7
    .line 8
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 9
    .line 10
    const-string v2, "exactFingerprint"

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_50

    .line 24
    .line 25
    const-string v0, "_ue_wipe"

    .line 26
    .line 27
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {v2, v0, v1}, Lkotlin/text/StringsKt__StringsJVMKt;->endsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_2a

    .line 34
    .line 35
    const-string v0, "_ue_keep"

    .line 36
    .line 37
    invoke-static {v2, v0, v1}, Lkotlin/text/StringsKt__StringsJVMKt;->endsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_50

    .line 42
    .line 43
    :cond_2a
    const-string v0, "find_x9"

    .line 44
    .line 45
    const-string v2, "find_x9_pro"

    .line 46
    .line 47
    const-string v3, "find_x8"

    .line 48
    .line 49
    const-string v4, "find_x8_pro"

    .line 50
    .line 51
    filled-new-array {v3, v4, v0, v2}, [Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 60
    .line 61
    invoke-interface {v0, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_50

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSourceRegion()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    const-string v0, "GLO"

    .line 72
    .line 73
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    if-eqz p0, :cond_50

    .line 78
    .line 79
    const/4 p0, 0x1

    .line 80
    return p0

    .line 81
    :cond_50
    return v1
.end method

.method public final getOemReady()Z
    .registers 6

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 2
    .line 3
    const-string v1, "id"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "v2_x9pro_glo17_102_full_keep"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->ueLite:Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;

    .line 17
    .line 18
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 19
    .line 20
    const/4 v4, 0x1

    .line 21
    if-eqz v0, :cond_1d

    .line 22
    .line 23
    if-nez v3, :cond_1c

    .line 24
    .line 25
    if-eqz v2, :cond_1b

    .line 26
    .line 27
    goto :goto_1c

    .line 28
    :cond_1b
    return v1

    .line 29
    :cond_1c
    :goto_1c
    return v4

    .line 30
    :cond_1d
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-eqz p0, :cond_3c

    .line 35
    .line 36
    if-eqz v3, :cond_2b

    .line 37
    .line 38
    invoke-virtual {v3}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->getEnginePackages()Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    if-nez p0, :cond_31

    .line 43
    .line 44
    :cond_2b
    if-eqz v2, :cond_30

    .line 45
    .line 46
    iget-object p0, v2, Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;->enginePackages:Ljava/util/List;

    .line 47
    .line 48
    goto :goto_31

    .line 49
    :cond_30
    const/4 p0, 0x0

    .line 50
    :cond_31
    :goto_31
    if-eqz p0, :cond_3b

    .line 51
    .line 52
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    xor-int/2addr p0, v4

    .line 57
    if-ne p0, v4, :cond_3b

    .line 58
    .line 59
    goto :goto_3c

    .line 60
    :cond_3b
    return v1

    .line 61
    :cond_3c
    :goto_3c
    return v4
.end method

.method public final getOptionalSourceOki()Z
    .registers 6

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getRegistration()Lcom/xuannguyen/cmtoppo/core/ProfileRegistration;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v0, :cond_e

    .line 8
    .line 9
    iget-boolean v0, v0, Lcom/xuannguyen/cmtoppo/core/ProfileRegistration;->optionalSourceOki:Z

    .line 10
    .line 11
    if-ne v0, v1, :cond_e

    .line 12
    .line 13
    move v0, v1

    .line 14
    goto :goto_f

    .line 15
    :cond_e
    move v0, v2

    .line 16
    :goto_f
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 17
    .line 18
    const-string v4, "optionalSourceOki"

    .line 19
    .line 20
    invoke-virtual {v3, v4, v0}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_33

    .line 25
    .line 26
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isLiteProfile:Z

    .line 27
    .line 28
    if-eqz v0, :cond_24

    .line 29
    .line 30
    const-string p0, "liteOptionalSourceOki"

    .line 31
    .line 32
    invoke-virtual {v3, p0, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    goto :goto_30

    .line 37
    :cond_24
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceNames:Ljava/util/List;

    .line 38
    .line 39
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->lastOrNull(Ljava/util/List;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    const-string v0, "system_dlkm_oki"

    .line 44
    .line 45
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    :goto_30
    if-eqz p0, :cond_33

    .line 50
    .line 51
    return v1

    .line 52
    :cond_33
    return v2
.end method

.method public final getPrimaryVivoPackage()Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;
    .registers 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 3
    .line 4
    if-eqz v1, :cond_b

    .line 5
    .line 6
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->getEnginePackages()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-nez v1, :cond_13

    .line 11
    .line 12
    :cond_b
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->ueLite:Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;

    .line 13
    .line 14
    if-eqz p0, :cond_12

    .line 15
    .line 16
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;->enginePackages:Ljava/util/List;

    .line 17
    .line 18
    goto :goto_13

    .line 19
    :cond_12
    move-object v1, v0

    .line 20
    :cond_13
    :goto_13
    if-eqz v1, :cond_33

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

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
    move-result v1

    .line 30
    if-eqz v1, :cond_2b

    .line 31
    .line 32
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    move-object v2, v1

    .line 37
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/EnginePackage;

    .line 38
    .line 39
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->vivoPackage:Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;

    .line 40
    .line 41
    if-eqz v2, :cond_19

    .line 42
    .line 43
    goto :goto_2c

    .line 44
    :cond_2b
    move-object v1, v0

    .line 45
    :goto_2c
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/EnginePackage;

    .line 46
    .line 47
    if-eqz v1, :cond_33

    .line 48
    .line 49
    iget-object p0, v1, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->vivoPackage:Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;

    .line 50
    .line 51
    return-object p0

    .line 52
    :cond_33
    return-object v0
.end method

.method public final getPro16Keep()Z
    .registers 3

    .line 1
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->pro16KeepVersions:Ljava/util/Map;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 4
    .line 5
    const-string v1, "id"

    .line 6
    .line 7
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-interface {v0, p0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public final getProtectsConversionFromOta()Z
    .registers 5

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getRegionalGlo17()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    .line 6
    .line 7
    if-eqz v0, :cond_a

    .line 8
    .line 9
    if-nez v1, :cond_87

    .line 10
    .line 11
    :cond_a
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimLockUpgrade()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1a

    .line 16
    .line 17
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceVersion:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetVersion:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_87

    .line 26
    .line 27
    :cond_1a
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getX10Policy()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-lez v0, :cond_28

    .line 39
    .line 40
    goto :goto_87

    .line 41
    :cond_28
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 42
    .line 43
    const-string v2, "v2_padmini_glo16_601_global16_601_cnodm_wipe"

    .line 44
    .line 45
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_87

    .line 50
    .line 51
    const-string v0, "find_x10"

    .line 52
    .line 53
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 54
    .line 55
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_48

    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_48

    .line 66
    .line 67
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtimeReady:Z

    .line 68
    .line 69
    if-eqz v0, :cond_48

    .line 70
    .line 71
    if-nez v1, :cond_87

    .line 72
    .line 73
    :cond_48
    const-string v0, "find_n5"

    .line 74
    .line 75
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_6a

    .line 80
    .line 81
    const-string v0, "protect"

    .line 82
    .line 83
    const-string v1, "restore"

    .line 84
    .line 85
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 94
    .line 95
    const-string v3, "n5Policy"

    .line 96
    .line 97
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-nez v0, :cond_87

    .line 106
    .line 107
    :cond_6a
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_85

    .line 112
    .line 113
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    const-string v0, "GLO"

    .line 118
    .line 119
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result p0

    .line 123
    if-eqz p0, :cond_85

    .line 124
    .line 125
    const-string p0, "oppo_pad_mini"

    .line 126
    .line 127
    invoke-static {v2, p0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result p0

    .line 131
    if-eqz p0, :cond_85

    .line 132
    .line 133
    goto :goto_87

    .line 134
    :cond_85
    const/4 p0, 0x0

    .line 135
    return p0

    .line 136
    :cond_87
    :goto_87
    const/4 p0, 0x1

    .line 137
    return p0
.end method

.method public final getPublicCloneUsers()Z
    .registers 2

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->cloneUserPolicy:Lorg/json/JSONObject;

    .line 2
    .line 3
    if-eqz v0, :cond_16

    .line 4
    .line 5
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 6
    .line 7
    const-string v0, "keepUserRelease"

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string v0, "public"

    .line 14
    .line 15
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_16

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_16
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public final getPublicKeep()Z
    .registers 2

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getApprovalOnlyKeep()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_f

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getQrKeep()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_d

    .line 12
    .line 13
    goto :goto_f

    .line 14
    :cond_d
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_f
    :goto_f
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method public final getPublicOem()Z
    .registers 3

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 2
    .line 3
    const-string v0, "enginePolicy"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p0, :cond_16

    .line 11
    .line 12
    const-string v1, "schema"

    .line 13
    .line 14
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    const/4 v1, 0x2

    .line 19
    if-ne p0, v1, :cond_16

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_16
    return v0
.end method

.method public final getQrKeep()Z
    .registers 2

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getKeepLab()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_18

    .line 6
    .line 7
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 8
    .line 9
    const-string v0, "keepDataRelease"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string v0, "qr_public"

    .line 16
    .line 17
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_18

    .line 22
    .line 23
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_18
    const/4 p0, 0x0

    .line 26
    return p0
.end method

.method public final getRegionalGlo17()Z
    .registers 2

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 2
    .line 3
    const-string v0, "regionalVariant"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final getRegistration()Lcom/xuannguyen/cmtoppo/core/ProfileRegistration;
    .registers 2

    .line 1
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/ProfileRegistry;->entries:Ljava/util/Map;

    .line 2
    .line 3
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/ProfileRegistry;->entries:Ljava/util/Map;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/ProfileRegistration;

    .line 12
    .line 13
    return-object p0
.end method

.method public final getRestoresOta()Z
    .registers 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->restoresOtaFor(Z)Z

    .line 3
    .line 4
    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method public final getRuntimeChannel()Ljava/lang/String;
    .registers 4

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_9

    .line 6
    .line 7
    const-string p0, "ue"

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_9
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getN6Lab()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_12

    .line 15
    .line 16
    const-string p0, "n6-trial"

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_12
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->artTrial:Z

    .line 20
    .line 21
    const-string v1, "x9pro-keep-trial"

    .line 22
    .line 23
    if-nez v0, :cond_34

    .line 24
    .line 25
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->cloneUserPolicy:Lorg/json/JSONObject;

    .line 26
    .line 27
    if-eqz v0, :cond_23

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicCloneUsers()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_23

    .line 34
    .line 35
    goto :goto_34

    .line 36
    :cond_23
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicKeep()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    const-string v2, ""

    .line 41
    .line 42
    if-eqz v0, :cond_2c

    .line 43
    .line 44
    return-object v2

    .line 45
    :cond_2c
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getKeepLab()Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_33

    .line 50
    .line 51
    return-object v1

    .line 52
    :cond_33
    return-object v2

    .line 53
    :cond_34
    :goto_34
    return-object v1
.end method

.method public final getSameSlot()Z
    .registers 2

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimUpgrade()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1b

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getCapacityGuard()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1b

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getDevicePolicy()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1b

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSuperSync()Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_19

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

.method public final getSeparateFinalVerification()Z
    .registers 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceCompatibility:Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;

    .line 3
    .line 4
    if-eqz p0, :cond_19

    .line 5
    .line 6
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->policy:Lorg/json/JSONObject;

    .line 7
    .line 8
    const-string v1, "behavior"

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-eqz p0, :cond_19

    .line 15
    .line 16
    const-string v1, "separateFinalVerification"

    .line 17
    .line 18
    invoke-virtual {p0, v1, v0}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    const/4 v1, 0x1

    .line 23
    if-ne p0, v1, :cond_19

    .line 24
    .line 25
    return v1

    .line 26
    :cond_19
    return v0
.end method

.method public final getSignedIdentity()Z
    .registers 3

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getKeepLab()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_25

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-eqz v0, :cond_24

    .line 13
    .line 14
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 15
    .line 16
    const-string v0, "enginePolicy"

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const-string v0, "baseFields"

    .line 23
    .line 24
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const-string v0, "executorProtocol"

    .line 29
    .line 30
    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    const/4 v0, 0x2

    .line 35
    if-ne p0, v0, :cond_25

    .line 36
    .line 37
    :cond_24
    return v1

    .line 38
    :cond_25
    const/4 p0, 0x0

    .line 39
    return p0
.end method

.method public final getSimLockUpgrade()Z
    .registers 2

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "sim_lock_upgrade"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final getSimUpgrade()Z
    .registers 2

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "sim_sms"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final getSourceFamilies$app()Ljava/util/List;
    .registers 5

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 2
    .line 3
    const-string v0, "source"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_33

    .line 10
    .line 11
    const-string v0, "families"

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_33

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    invoke-static {v0, v1}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v1, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-static {v0}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    :goto_28
    move-object v2, v0

    .line 42
    check-cast v2, Lkotlin/ranges/IntProgressionIterator;

    .line 43
    .line 44
    iget-boolean v3, v2, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 45
    .line 46
    if-eqz v3, :cond_34

    .line 47
    .line 48
    invoke-static {v2, p0, v1}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m$1(Lkotlin/ranges/IntProgressionIterator;Lorg/json/JSONArray;Ljava/util/ArrayList;)V

    .line 49
    .line 50
    .line 51
    goto :goto_28

    .line 52
    :cond_33
    const/4 v1, 0x0

    .line 53
    :cond_34
    if-nez v1, :cond_39

    .line 54
    .line 55
    sget-object p0, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 56
    .line 57
    return-object p0

    .line 58
    :cond_39
    return-object v1
.end method

.method public final getSourceRegion()Ljava/lang/String;
    .registers 3

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 2
    .line 3
    const-string v1, "sourceRegion"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1f

    .line 14
    .line 15
    const-string v0, "OPPO/PLG110/"

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceFingerprint:Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {p0, v0, v1}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_1c

    .line 25
    .line 26
    const-string p0, "CN"

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_1c
    const-string p0, "GLO"

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_1f
    return-object v0
.end method

.method public final getSuperSync()Z
    .registers 2

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "super_sync"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final getTargetBootArt()Z
    .registers 3

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->artPolicy:Lorg/json/JSONObject;

    .line 2
    .line 3
    if-nez v0, :cond_15

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isLiteProfile:Z

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_14

    .line 9
    .line 10
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 11
    .line 12
    const-string v0, "liteTargetBootArt"

    .line 13
    .line 14
    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_14

    .line 19
    .line 20
    goto :goto_15

    .line 21
    :cond_14
    return v1

    .line 22
    :cond_15
    :goto_15
    const/4 p0, 0x1

    .line 23
    return p0
.end method

.method public final getTargetMarket()Ljava/lang/String;
    .registers 3

    .line 1
    const-string v0, "targetMarket"

    .line 2
    .line 3
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_23

    .line 14
    .line 15
    const-string v0, "regionalVariant"

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    if-eqz p0, :cond_1d

    .line 22
    .line 23
    const-string v0, "region"

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    goto :goto_1e

    .line 30
    :cond_1d
    const/4 p0, 0x0

    .line 31
    :goto_1e
    if-nez p0, :cond_22

    .line 32
    .line 33
    const-string p0, ""

    .line 34
    .line 35
    :cond_22
    return-object p0

    .line 36
    :cond_23
    return-object v0
.end method

.method public final getTargetRegion()Ljava/lang/String;
    .registers 3

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 2
    .line 3
    const-string v1, "targetRegion"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1f

    .line 14
    .line 15
    const-string v0, "OPPO/PLG110/"

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetFingerprint:Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {p0, v0, v1}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_1c

    .line 25
    .line 26
    const-string p0, "CN"

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_1c
    const-string p0, "GLO"

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_1f
    return-object v0
.end method

.method public final getUeMarket()Ljava/lang/String;
    .registers 11

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "GLO"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const-string v1, ""

    .line 12
    .line 13
    if-nez v0, :cond_f

    .line 14
    .line 15
    return-object v1

    .line 16
    :cond_f
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetMarket()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1e

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetMarket()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_1e
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_29

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDefaultMarket()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0

    .line 42
    :cond_29
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetFingerprint:Ljava/lang/String;

    .line 43
    .line 44
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->inferOplusFingerprintMarket(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-nez v2, :cond_3a

    .line 53
    .line 54
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->inferOplusFingerprintMarket(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0

    .line 59
    :cond_3a
    const-string v0, "oppo_pad_mini"

    .line 60
    .line 61
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 62
    .line 63
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-nez v0, :cond_89

    .line 68
    .line 69
    const-string v0, "oneplus_15"

    .line 70
    .line 71
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-nez v0, :cond_89

    .line 76
    .line 77
    const-string v0, "oneplus_ace_6t"

    .line 78
    .line 79
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_55

    .line 84
    .line 85
    goto :goto_89

    .line 86
    :cond_55
    const-string v0, "find_n6"

    .line 87
    .line 88
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    const-string v2, "TH"

    .line 93
    .line 94
    if-eqz v0, :cond_60

    .line 95
    .line 96
    return-object v2

    .line 97
    :cond_60
    const-string v0, "find_x8_pro"

    .line 98
    .line 99
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_69

    .line 104
    .line 105
    return-object v2

    .line 106
    :cond_69
    const-string v8, "find_x9_ultra"

    .line 107
    .line 108
    const-string v9, "find_n3"

    .line 109
    .line 110
    const-string v3, "find_x8"

    .line 111
    .line 112
    const-string v4, "find_x9"

    .line 113
    .line 114
    const-string v5, "find_x9_pro"

    .line 115
    .line 116
    const-string v6, "find_x10"

    .line 117
    .line 118
    const-string v7, "find_x10_pro_max"

    .line 119
    .line 120
    filled-new-array/range {v3 .. v9}, [Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-interface {v0, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result p0

    .line 132
    if-eqz p0, :cond_88

    .line 133
    .line 134
    const-string p0, "VN"

    .line 135
    .line 136
    return-object p0

    .line 137
    :cond_88
    return-object v1

    .line 138
    :cond_89
    :goto_89
    const-string p0, "IN"

    .line 139
    .line 140
    return-object p0
.end method

.method public final getUsesUeFlowUi()Z
    .registers 2

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_f

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoInPlaceFlow()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_d

    .line 12
    .line 13
    goto :goto_f

    .line 14
    :cond_d
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_f
    :goto_f
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method public final getVivoBootHardware()Ljava/lang/String;
    .registers 4

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPrimaryVivoPackage()Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_c

    .line 6
    .line 7
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;->bootHardware:Ljava/lang/String;

    .line 8
    .line 9
    if-nez v0, :cond_b

    .line 10
    .line 11
    goto :goto_c

    .line 12
    :cond_b
    return-object v0

    .line 13
    :cond_c
    :goto_c
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 14
    .line 15
    const-string v0, "bootHardware"

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_35

    .line 26
    .line 27
    const-string v1, "device"

    .line 28
    .line 29
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    if-eqz p0, :cond_2f

    .line 34
    .line 35
    const-string v1, "vivoConfig"

    .line 36
    .line 37
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    if-eqz p0, :cond_2f

    .line 42
    .line 43
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    goto :goto_30

    .line 48
    :cond_2f
    const/4 p0, 0x0

    .line 49
    :goto_30
    if-nez p0, :cond_34

    .line 50
    .line 51
    const-string p0, ""

    .line 52
    .line 53
    :cond_34
    move-object v1, p0

    .line 54
    :cond_35
    invoke-static {v1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0
.end method

.method public final getVivoCalibrat19Required()Z
    .registers 5

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoNoCalibratFlow()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_8

    .line 7
    .line 8
    return v1

    .line 9
    :cond_8
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPrimaryVivoPackage()Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_17

    .line 14
    .line 15
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;->calibrat19Required:Ljava/lang/Boolean;

    .line 16
    .line 17
    if-eqz v0, :cond_17

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    return p0

    .line 24
    :cond_17
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 25
    .line 26
    const-string v2, "calibrat19Required"

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_2c

    .line 33
    .line 34
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-nez v3, :cond_2c

    .line 39
    .line 40
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    return p0

    .line 45
    :cond_2c
    const-string v0, "vivo_x300_pro"

    .line 46
    .line 47
    const-string v2, "vivo_x300"

    .line 48
    .line 49
    filled-new-array {v0, v2}, [Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 58
    .line 59
    invoke-interface {v0, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_4e

    .line 64
    .line 65
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDirection()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    const-string v0, "cn_to_global"

    .line 70
    .line 71
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    if-eqz p0, :cond_4e

    .line 76
    .line 77
    const/4 p0, 0x1

    .line 78
    return p0

    .line 79
    :cond_4e
    return v1
.end method

.method public final getVivoCalibratMode()Ljava/lang/String;
    .registers 5

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoNoCalibratFlow()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_7

    .line 6
    .line 7
    goto :goto_5a

    .line 8
    :cond_7
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPrimaryVivoPackage()Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_13

    .line 13
    .line 14
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;->calibratMode:Ljava/lang/String;

    .line 15
    .line 16
    if-nez v0, :cond_12

    .line 17
    .line 18
    goto :goto_13

    .line 19
    :cond_12
    return-object v0

    .line 20
    :cond_13
    :goto_13
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 21
    .line 22
    const-string v1, "calibratMode"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_3c

    .line 33
    .line 34
    const-string v2, "device"

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    if-eqz v0, :cond_36

    .line 41
    .line 42
    const-string v2, "vivoConfig"

    .line 43
    .line 44
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_36

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    goto :goto_37

    .line 55
    :cond_36
    const/4 v0, 0x0

    .line 56
    :goto_37
    if-nez v0, :cond_3b

    .line 57
    .line 58
    const-string v0, ""

    .line 59
    .line 60
    :cond_3b
    move-object v2, v0

    .line 61
    :cond_3c
    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_5d

    .line 66
    .line 67
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/GeneratedOemPolicy;->VIVO_MODEL_POLICIES:Ljava/util/Map;

    .line 68
    .line 69
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 70
    .line 71
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoModelPolicy;

    .line 76
    .line 77
    if-eqz v0, :cond_51

    .line 78
    .line 79
    iget-object p0, v0, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoModelPolicy;->calibratMode:Ljava/lang/String;

    .line 80
    .line 81
    return-object p0

    .line 82
    :cond_51
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoCalibrat19Required()Z

    .line 83
    .line 84
    .line 85
    move-result p0

    .line 86
    if-eqz p0, :cond_5a

    .line 87
    .line 88
    const-string p0, "calibrat19"

    .line 89
    .line 90
    return-object p0

    .line 91
    :cond_5a
    :goto_5a
    const-string p0, "none"

    .line 92
    .line 93
    return-object p0

    .line 94
    :cond_5d
    return-object v2
.end method

.method public final getVivoCnCamera()Z
    .registers 2

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1e

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSuperSync()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1e

    .line 12
    .line 13
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 14
    .line 15
    const-string v0, "snapshotBackend"

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v0, "vivo_cn_camera"

    .line 22
    .line 23
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_1e

    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_1e
    const/4 p0, 0x0

    .line 32
    return p0
.end method

.method public final getVivoDefaultMarket()Ljava/lang/String;
    .registers 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 3
    .line 4
    if-eqz v1, :cond_b

    .line 5
    .line 6
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->getEnginePackages()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-nez v1, :cond_13

    .line 11
    .line 12
    :cond_b
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->ueLite:Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;

    .line 13
    .line 14
    if-eqz v1, :cond_12

    .line 15
    .line 16
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;->enginePackages:Ljava/util/List;

    .line 17
    .line 18
    goto :goto_13

    .line 19
    :cond_12
    move-object v1, v0

    .line 20
    :cond_13
    :goto_13
    if-eqz v1, :cond_36

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    :cond_19
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_2b

    .line 31
    .line 32
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    move-object v3, v2

    .line 37
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/EnginePackage;

    .line 38
    .line 39
    iget-object v3, v3, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->vivoPackage:Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;

    .line 40
    .line 41
    if-eqz v3, :cond_19

    .line 42
    .line 43
    move-object v0, v2

    .line 44
    :cond_2b
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;

    .line 45
    .line 46
    if-eqz v0, :cond_36

    .line 47
    .line 48
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->vivoPackage:Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;

    .line 49
    .line 50
    if-eqz v0, :cond_36

    .line 51
    .line 52
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;->defaultMarket:Ljava/lang/String;

    .line 53
    .line 54
    goto :goto_5f

    .line 55
    :cond_36
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 56
    .line 57
    const-string v1, "defaultMarket"

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_48

    .line 68
    .line 69
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetMarket()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    :cond_48
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_5f

    .line 78
    .line 79
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/GeneratedOemPolicy;->VIVO_MODEL_POLICIES:Ljava/util/Map;

    .line 80
    .line 81
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 82
    .line 83
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoModelPolicy;

    .line 88
    .line 89
    if-eqz v0, :cond_5d

    .line 90
    .line 91
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoModelPolicy;->defaultMarket:Ljava/lang/String;

    .line 92
    .line 93
    goto :goto_5f

    .line 94
    :cond_5d
    const-string v0, "VN"

    .line 95
    .line 96
    :cond_5f
    :goto_5f
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoTargetMarkets()Ljava/util/Map;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-nez v1, :cond_7d

    .line 105
    .line 106
    invoke-interface {p0, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    if-eqz v1, :cond_70

    .line 111
    .line 112
    goto :goto_7d

    .line 113
    :cond_70
    invoke-interface {p0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    check-cast p0, Ljava/lang/Iterable;

    .line 118
    .line 119
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->first(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    check-cast p0, Ljava/lang/String;

    .line 124
    .line 125
    return-object p0

    .line 126
    :cond_7d
    :goto_7d
    return-object v0
.end method

.method public final getVivoDeviceNotice()Z
    .registers 2

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1e

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSuperSync()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1e

    .line 12
    .line 13
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 14
    .line 15
    const-string v0, "snapshotBackend"

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v0, "vivo_device_notice"

    .line 22
    .line 23
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_1e

    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_1e
    const/4 p0, 0x0

    .line 32
    return p0
.end method

.method public final getVivoDeviceNoticeWipe()Z
    .registers 5

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_27

    .line 7
    .line 8
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    .line 9
    .line 10
    const-string v2, "global_repair"

    .line 11
    .line 12
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_27

    .line 17
    .line 18
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 19
    .line 20
    const-string v3, "_device_notice_wipe"

    .line 21
    .line 22
    invoke-static {v0, v3, v1}, Lkotlin/text/StringsKt__StringsJVMKt;->endsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_25

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDirection()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {p0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-eqz p0, :cond_27

    .line 37
    .line 38
    :cond_25
    const/4 p0, 0x1

    .line 39
    return p0

    .line 40
    :cond_27
    return v1
.end method

.method public final getVivoDirection()Ljava/lang/String;
    .registers 4

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPrimaryVivoPackage()Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_c

    .line 6
    .line 7
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;->direction:Ljava/lang/String;

    .line 8
    .line 9
    if-nez v0, :cond_b

    .line 10
    .line 11
    goto :goto_c

    .line 12
    :cond_b
    return-object v0

    .line 13
    :cond_c
    :goto_c
    const-string v0, "direction"

    .line 14
    .line 15
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_20

    .line 26
    .line 27
    const-string v0, "flow"

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :cond_20
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_38

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetRegion()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    const-string v0, "CN"

    .line 44
    .line 45
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_35

    .line 50
    .line 51
    const-string p0, "global_to_cn"

    .line 52
    .line 53
    return-object p0

    .line 54
    :cond_35
    const-string p0, "cn_to_global"

    .line 55
    .line 56
    return-object p0

    .line 57
    :cond_38
    return-object v0
.end method

.method public final getVivoInPlaceFlow()Z
    .registers 2

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoRegionSwitch()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2d

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoSm31Stage2()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_2d

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoRfUpgrade()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_2d

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoPreloadStage2()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_2d

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoCnCamera()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_2d

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoZaloAudio()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_2d

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDeviceNotice()Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-eqz p0, :cond_2b

    .line 42
    .line 43
    goto :goto_2d

    .line 44
    :cond_2b
    const/4 p0, 0x0

    .line 45
    return p0

    .line 46
    :cond_2d
    :goto_2d
    const/4 p0, 0x1

    .line 47
    return p0
.end method

.method public final getVivoNoCalibratFlow()Z
    .registers 10

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoRegionSwitch()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_55

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoSm31Stage2()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_55

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoRfUpgrade()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_55

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoPreloadStage2()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_55

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoCnCamera()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_55

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoZaloAudio()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_55

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDeviceNotice()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_55

    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDeviceNoticeWipe()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_55

    .line 48
    .line 49
    const-string v7, "global_device_notice"

    .line 50
    .line 51
    const-string v8, "global_repair"

    .line 52
    .line 53
    const-string v1, "global_region_switch"

    .line 54
    .line 55
    const-string v2, "global_sm31_stage2"

    .line 56
    .line 57
    const-string v3, "global_rf_upgrade"

    .line 58
    .line 59
    const-string v4, "global_preload_stage2"

    .line 60
    .line 61
    const-string v5, "global_cn_camera"

    .line 62
    .line 63
    const-string v6, "global_zalo_audio"

    .line 64
    .line 65
    filled-new-array/range {v1 .. v8}, [Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDirection()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-interface {v0, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    if-eqz p0, :cond_53

    .line 82
    .line 83
    goto :goto_55

    .line 84
    :cond_53
    const/4 p0, 0x0

    .line 85
    return p0

    .line 86
    :cond_55
    :goto_55
    const/4 p0, 0x1

    .line 87
    return p0
.end method

.method public final getVivoPostRebootOtaNotice()Ljava/lang/String;
    .registers 2

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPrimaryVivoPackage()Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_c

    .line 6
    .line 7
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;->postRebootOtaNotice:Ljava/lang/String;

    .line 8
    .line 9
    if-nez v0, :cond_b

    .line 10
    .line 11
    goto :goto_c

    .line 12
    :cond_b
    return-object v0

    .line 13
    :cond_c
    :goto_c
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 14
    .line 15
    const-string v0, "postRebootOtaNotice"

    .line 16
    .line 17
    invoke-static {v0, p0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public final getVivoPreloadStage2()Z
    .registers 2

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1e

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSuperSync()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1e

    .line 12
    .line 13
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 14
    .line 15
    const-string v0, "snapshotBackend"

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v0, "vivo_preload_stage2"

    .line 22
    .line 23
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_1e

    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_1e
    const/4 p0, 0x0

    .line 32
    return p0
.end method

.method public final getVivoRegionSwitch()Z
    .registers 2

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1e

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSuperSync()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1e

    .line 12
    .line 13
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 14
    .line 15
    const-string v0, "snapshotBackend"

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v0, "vivo_region_switch"

    .line 22
    .line 23
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_1e

    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_1e
    const/4 p0, 0x0

    .line 32
    return p0
.end method

.method public final getVivoRequiresArbConfirmation()Z
    .registers 4

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_2c

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoTargetArb()Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_12

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    goto :goto_13

    .line 19
    :cond_12
    move v0, v1

    .line 20
    :goto_13
    const/4 v2, 0x4

    .line 21
    if-lt v0, v2, :cond_2c

    .line 22
    .line 23
    const-string v0, "vivo_x200"

    .line 24
    .line 25
    const-string v2, "vivo_x200_pro"

    .line 26
    .line 27
    filled-new-array {v0, v2}, [Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 36
    .line 37
    invoke-interface {v0, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-eqz p0, :cond_2c

    .line 42
    .line 43
    const/4 p0, 0x1

    .line 44
    return p0

    .line 45
    :cond_2c
    return v1
.end method

.method public final getVivoReservedSpec()Lcom/xuannguyen/cmtoppo/core/VivoReservedSpec;
    .registers 14

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_12e

    .line 7
    .line 8
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 9
    .line 10
    const-string v2, "device"

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_20

    .line 17
    .line 18
    const-string v2, "vivoConfig"

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_20

    .line 25
    .line 26
    const-string v2, "reserved"

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    goto :goto_21

    .line 33
    :cond_20
    move-object v0, v1

    .line 34
    :goto_21
    const-string v2, "vivo_reserved_spec_invalid"

    .line 35
    .line 36
    if-eqz v0, :cond_12a

    .line 37
    .line 38
    const-string v3, "expectedPrefix"

    .line 39
    .line 40
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    if-eqz v3, :cond_12a

    .line 45
    .line 46
    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-nez v4, :cond_35

    .line 51
    .line 52
    move-object v8, v3

    .line 53
    goto :goto_36

    .line 54
    :cond_35
    move-object v8, v1

    .line 55
    :goto_36
    if-eqz v8, :cond_12a

    .line 56
    .line 57
    const-string v3, "expectedPrefixes"

    .line 58
    .line 59
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    if-eqz v3, :cond_7c

    .line 64
    .line 65
    const/4 v4, 0x0

    .line 66
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    invoke-static {v4, v5}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    new-instance v5, Ljava/util/ArrayList;

    .line 75
    .line 76
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v4}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    :cond_52
    :goto_52
    move-object v6, v4

    .line 84
    check-cast v6, Lkotlin/ranges/IntProgressionIterator;

    .line 85
    .line 86
    iget-boolean v7, v6, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 87
    .line 88
    if-eqz v7, :cond_6f

    .line 89
    .line 90
    invoke-virtual {v6}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    invoke-virtual {v3, v6}, Lorg/json/JSONArray;->optString(I)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    invoke-static {v6}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 99
    .line 100
    .line 101
    move-result v7

    .line 102
    if-nez v7, :cond_68

    .line 103
    .line 104
    goto :goto_69

    .line 105
    :cond_68
    move-object v6, v1

    .line 106
    :goto_69
    if-eqz v6, :cond_52

    .line 107
    .line 108
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    goto :goto_52

    .line 112
    :cond_6f
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    if-nez v3, :cond_76

    .line 117
    .line 118
    goto :goto_77

    .line 119
    :cond_76
    move-object v5, v1

    .line 120
    :goto_77
    if-nez v5, :cond_7a

    .line 121
    .line 122
    goto :goto_7c

    .line 123
    :cond_7a
    :goto_7a
    move-object v9, v5

    .line 124
    goto :goto_9c

    .line 125
    :cond_7c
    :goto_7c
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/GeneratedOemPolicy;->VIVO_MODEL_POLICIES:Ljava/util/Map;

    .line 126
    .line 127
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 128
    .line 129
    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoModelPolicy;

    .line 134
    .line 135
    if-eqz v3, :cond_94

    .line 136
    .line 137
    iget-object v3, v3, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoModelPolicy;->productPrefixes:Ljava/util/List;

    .line 138
    .line 139
    invoke-interface {v3, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v4

    .line 143
    if-eqz v4, :cond_91

    .line 144
    .line 145
    goto :goto_92

    .line 146
    :cond_91
    move-object v3, v1

    .line 147
    :goto_92
    move-object v5, v3

    .line 148
    goto :goto_95

    .line 149
    :cond_94
    move-object v5, v1

    .line 150
    :goto_95
    if-nez v5, :cond_7a

    .line 151
    .line 152
    invoke-static {v8}, Lkotlin/UnsignedKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    .line 153
    .line 154
    .line 155
    move-result-object v5

    .line 156
    goto :goto_7a

    .line 157
    :goto_9c
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 158
    .line 159
    if-eqz v3, :cond_a6

    .line 160
    .line 161
    invoke-virtual {v3}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->getEnginePackages()Ljava/util/List;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    if-nez v3, :cond_ae

    .line 166
    .line 167
    :cond_a6
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->ueLite:Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;

    .line 168
    .line 169
    if-eqz v3, :cond_ad

    .line 170
    .line 171
    iget-object v3, v3, Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;->enginePackages:Ljava/util/List;

    .line 172
    .line 173
    goto :goto_ae

    .line 174
    :cond_ad
    move-object v3, v1

    .line 175
    :cond_ae
    :goto_ae
    if-eqz v3, :cond_ce

    .line 176
    .line 177
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    :cond_b4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 182
    .line 183
    .line 184
    move-result v4

    .line 185
    if-eqz v4, :cond_c6

    .line 186
    .line 187
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v4

    .line 191
    move-object v5, v4

    .line 192
    check-cast v5, Lcom/xuannguyen/cmtoppo/core/EnginePackage;

    .line 193
    .line 194
    iget-object v5, v5, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->vivoPackage:Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;

    .line 195
    .line 196
    if-eqz v5, :cond_b4

    .line 197
    .line 198
    goto :goto_c7

    .line 199
    :cond_c6
    move-object v4, v1

    .line 200
    :goto_c7
    check-cast v4, Lcom/xuannguyen/cmtoppo/core/EnginePackage;

    .line 201
    .line 202
    if-eqz v4, :cond_ce

    .line 203
    .line 204
    iget-object v3, v4, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->vivoPackage:Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;

    .line 205
    .line 206
    goto :goto_cf

    .line 207
    :cond_ce
    move-object v3, v1

    .line 208
    :goto_cf
    const-wide v4, 0x80000000L

    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    const-wide/16 v6, 0x0

    .line 214
    .line 215
    if-eqz v3, :cond_ff

    .line 216
    .line 217
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoSkipReservedOemWrite()Z

    .line 218
    .line 219
    .line 220
    move-result v10

    .line 221
    iget-wide v11, v3, Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;->reservedOemOffset:J

    .line 222
    .line 223
    cmp-long p0, v6, v11

    .line 224
    .line 225
    if-gtz p0, :cond_f9

    .line 226
    .line 227
    cmp-long p0, v11, v4

    .line 228
    .line 229
    if-gez p0, :cond_f9

    .line 230
    .line 231
    long-to-int v6, v11

    .line 232
    iget v7, v3, Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;->reservedVerifySize:I

    .line 233
    .line 234
    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    .line 235
    .line 236
    .line 237
    move-result p0

    .line 238
    if-eqz p0, :cond_f3

    .line 239
    .line 240
    invoke-static {v8}, Lkotlin/UnsignedKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    .line 241
    .line 242
    .line 243
    move-result-object v9

    .line 244
    :cond_f3
    new-instance v5, Lcom/xuannguyen/cmtoppo/core/VivoReservedSpec;

    .line 245
    .line 246
    invoke-direct/range {v5 .. v10}, Lcom/xuannguyen/cmtoppo/core/VivoReservedSpec;-><init>(IILjava/lang/String;Ljava/util/List;Z)V

    .line 247
    .line 248
    .line 249
    return-object v5

    .line 250
    :cond_f9
    const-string p0, "vivo_reserved_bounds"

    .line 251
    .line 252
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    return-object v1

    .line 256
    :cond_ff
    const-string v3, "oemOffset"

    .line 257
    .line 258
    const-wide/16 v10, -0x1

    .line 259
    .line 260
    invoke-virtual {v0, v3, v10, v11}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    .line 261
    .line 262
    .line 263
    move-result-wide v10

    .line 264
    const-string v3, "verifySize"

    .line 265
    .line 266
    const/4 v12, -0x1

    .line 267
    invoke-virtual {v0, v3, v12}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 268
    .line 269
    .line 270
    move-result v0

    .line 271
    cmp-long v3, v6, v10

    .line 272
    .line 273
    if-gtz v3, :cond_126

    .line 274
    .line 275
    cmp-long v3, v10, v4

    .line 276
    .line 277
    if-gez v3, :cond_126

    .line 278
    .line 279
    const/16 v3, 0x40

    .line 280
    .line 281
    if-lt v0, v3, :cond_126

    .line 282
    .line 283
    new-instance v5, Lcom/xuannguyen/cmtoppo/core/VivoReservedSpec;

    .line 284
    .line 285
    long-to-int v6, v10

    .line 286
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoSkipReservedOemWrite()Z

    .line 287
    .line 288
    .line 289
    move-result v10

    .line 290
    move v7, v0

    .line 291
    invoke-direct/range {v5 .. v10}, Lcom/xuannguyen/cmtoppo/core/VivoReservedSpec;-><init>(IILjava/lang/String;Ljava/util/List;Z)V

    .line 292
    .line 293
    .line 294
    return-object v5

    .line 295
    :cond_126
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    return-object v1

    .line 299
    :cond_12a
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    return-object v1

    .line 303
    :cond_12e
    const-string p0, "VIVO_FLOW_REQUIRED"

    .line 304
    .line 305
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    return-object v1
.end method

.method public final getVivoRfUpgrade()Z
    .registers 2

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1e

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSuperSync()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1e

    .line 12
    .line 13
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 14
    .line 15
    const-string v0, "snapshotBackend"

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v0, "vivo_rf_upgrade"

    .line 22
    .line 23
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_1e

    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_1e
    const/4 p0, 0x0

    .line 32
    return p0
.end method

.method public final getVivoSkipReservedOemWrite()Z
    .registers 4

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPrimaryVivoPackage()Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_f

    .line 6
    .line 7
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;->skipReservedOemWrite:Ljava/lang/Boolean;

    .line 8
    .line 9
    if-eqz v0, :cond_f

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_f
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 17
    .line 18
    const-string v0, "skipReservedOemWrite"

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_24

    .line 25
    .line 26
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_24

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    return p0

    .line 37
    :cond_24
    const-string v1, "device"

    .line 38
    .line 39
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    const/4 v1, 0x0

    .line 44
    if-eqz p0, :cond_3d

    .line 45
    .line 46
    const-string v2, "vivoConfig"

    .line 47
    .line 48
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    if-eqz p0, :cond_3d

    .line 53
    .line 54
    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    const/4 v0, 0x1

    .line 59
    if-ne p0, v0, :cond_3d

    .line 60
    .line 61
    return v0

    .line 62
    :cond_3d
    return v1
.end method

.method public final getVivoSm31Stage2()Z
    .registers 2

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1e

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSuperSync()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1e

    .line 12
    .line 13
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 14
    .line 15
    const-string v0, "snapshotBackend"

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v0, "vivo_sm31_stage2"

    .line 22
    .line 23
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_1e

    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_1e
    const/4 p0, 0x0

    .line 32
    return p0
.end method

.method public final getVivoSocFamily()Ljava/lang/String;
    .registers 12

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPrimaryVivoPackage()Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_c

    .line 6
    .line 7
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;->socFamily:Ljava/lang/String;

    .line 8
    .line 9
    if-nez v0, :cond_b

    .line 10
    .line 11
    goto :goto_c

    .line 12
    :cond_b
    return-object v0

    .line 13
    :cond_c
    :goto_c
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 14
    .line 15
    const-string v1, "socFamily"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_35

    .line 26
    .line 27
    const-string v2, "device"

    .line 28
    .line 29
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_2f

    .line 34
    .line 35
    const-string v2, "vivoConfig"

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    if-eqz v0, :cond_2f

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    goto :goto_30

    .line 48
    :cond_2f
    const/4 v0, 0x0

    .line 49
    :goto_30
    if-nez v0, :cond_34

    .line 50
    .line 51
    const-string v0, ""

    .line 52
    .line 53
    :cond_34
    move-object v2, v0

    .line 54
    :cond_35
    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_61

    .line 59
    .line 60
    const-string v9, "vivo_x500_pro"

    .line 61
    .line 62
    const-string v10, "vivo_x500"

    .line 63
    .line 64
    const-string v3, "vivo_x300_pro"

    .line 65
    .line 66
    const-string v4, "vivo_x300"

    .line 67
    .line 68
    const-string v5, "vivo_x200"

    .line 69
    .line 70
    const-string v6, "vivo_x200_pro"

    .line 71
    .line 72
    const-string v7, "vivo_x_fold6"

    .line 73
    .line 74
    const-string v8, "vivo_x500_pro_max"

    .line 75
    .line 76
    filled-new-array/range {v3 .. v10}, [Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 85
    .line 86
    invoke-interface {v0, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result p0

    .line 90
    if-eqz p0, :cond_5e

    .line 91
    .line 92
    const-string p0, "mtk"

    .line 93
    .line 94
    return-object p0

    .line 95
    :cond_5e
    const-string p0, "qcom"

    .line 96
    .line 97
    return-object p0

    .line 98
    :cond_61
    return-object v2
.end method

.method public final getVivoSystemDynSha256()Ljava/lang/String;
    .registers 4

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPrimaryVivoPackage()Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_c

    .line 6
    .line 7
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;->systemDynSha256:Ljava/lang/String;

    .line 8
    .line 9
    if-nez v0, :cond_b

    .line 10
    .line 11
    goto :goto_c

    .line 12
    :cond_b
    return-object v0

    .line 13
    :cond_c
    :goto_c
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 14
    .line 15
    const-string v0, "systemDynSha256"

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_35

    .line 26
    .line 27
    const-string v1, "device"

    .line 28
    .line 29
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    if-eqz p0, :cond_2f

    .line 34
    .line 35
    const-string v1, "vivoConfig"

    .line 36
    .line 37
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    if-eqz p0, :cond_2f

    .line 42
    .line 43
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    goto :goto_30

    .line 48
    :cond_2f
    const/4 p0, 0x0

    .line 49
    :goto_30
    if-nez p0, :cond_34

    .line 50
    .line 51
    const-string p0, ""

    .line 52
    .line 53
    :cond_34
    move-object v1, p0

    .line 54
    :cond_35
    invoke-static {v1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0
.end method

.method public final getVivoTargetArb()Ljava/lang/Integer;
    .registers 3

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPrimaryVivoPackage()Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_c

    .line 6
    .line 7
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;->targetArb:Ljava/lang/Integer;

    .line 8
    .line 9
    if-nez v0, :cond_b

    .line 10
    .line 11
    goto :goto_c

    .line 12
    :cond_b
    return-object v0

    .line 13
    :cond_c
    :goto_c
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 14
    .line 15
    const-string v0, "targetArb"

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_25

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_25

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :cond_25
    const/4 p0, 0x0

    .line 39
    return-object p0
.end method

.method public final getVivoTargetMarkets()Ljava/util/Map;
    .registers 8

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPrimaryVivoPackage()Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_14

    .line 7
    .line 8
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;->targetMarkets:Ljava/util/LinkedHashMap;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-nez v2, :cond_10

    .line 15
    .line 16
    goto :goto_11

    .line 17
    :cond_10
    move-object v0, v1

    .line 18
    :goto_11
    if-eqz v0, :cond_14

    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_14
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 22
    .line 23
    const-string v2, "targetMarkets"

    .line 24
    .line 25
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    if-nez v3, :cond_38

    .line 30
    .line 31
    const-string v3, "device"

    .line 32
    .line 33
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_32

    .line 38
    .line 39
    const-string v3, "vivoConfig"

    .line 40
    .line 41
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    if-eqz v0, :cond_32

    .line 46
    .line 47
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    :cond_32
    if-nez v1, :cond_37

    .line 52
    .line 53
    sget-object p0, Lkotlin/collections/EmptyMap;->INSTANCE:Lkotlin/collections/EmptyMap;

    .line 54
    .line 55
    return-object p0

    .line 56
    :cond_37
    move-object v3, v1

    .line 57
    :cond_38
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 58
    .line 59
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 60
    .line 61
    .line 62
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 63
    .line 64
    invoke-static {v1}, Landroidx/tracing/Trace;->ueMarketOrder(Ljava/lang/String;)Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v3}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    invoke-static {v4}, Lkotlin/sequences/SequencesKt;->asSequence(Ljava/util/Iterator;)Lkotlin/sequences/Sequence;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    invoke-static {v4}, Lkotlin/sequences/SequencesKt;->toList(Lkotlin/sequences/Sequence;)Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    new-instance v5, Lcom/xuannguyen/cmtoppo/core/RomProfile$special$$inlined$compareBy$1;

    .line 84
    .line 85
    const/4 v6, 0x0

    .line 86
    invoke-direct {v5, v6}, Lcom/xuannguyen/cmtoppo/core/RomProfile$special$$inlined$compareBy$1;-><init>(B)V

    .line 87
    .line 88
    .line 89
    iput-object v2, v5, Lcom/xuannguyen/cmtoppo/core/RomProfile$special$$inlined$compareBy$1;->$order$inlined:Ljava/util/List;

    .line 90
    .line 91
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 92
    .line 93
    .line 94
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/RomProfile$special$$inlined$thenBy$1;

    .line 95
    .line 96
    invoke-direct {v2, v6}, Lcom/xuannguyen/cmtoppo/core/RomProfile$special$$inlined$thenBy$1;-><init>(B)V

    .line 97
    .line 98
    .line 99
    iput-object v5, v2, Lcom/xuannguyen/cmtoppo/core/RomProfile$special$$inlined$thenBy$1;->$this_thenBy:Ljava/lang/Object;

    .line 100
    .line 101
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 102
    .line 103
    .line 104
    invoke-static {v4, v2}, Lkotlin/collections/CollectionsKt;->sortedWith(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    :cond_6f
    :goto_6f
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    if-eqz v4, :cond_92

    .line 117
    .line 118
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    check-cast v4, Ljava/lang/String;

    .line 123
    .line 124
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/VivoMarketSelection;->LABELS:Ljava/util/Map;

    .line 129
    .line 130
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDirection()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v6

    .line 137
    invoke-static {v5, v6, v1}, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->isValidVivoTargetOem(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 138
    .line 139
    .line 140
    move-result v6

    .line 141
    if-eqz v6, :cond_6f

    .line 142
    .line 143
    invoke-interface {v0, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    goto :goto_6f

    .line 147
    :cond_92
    return-object v0
.end method

.method public final getVivoZaloAudio()Z
    .registers 2

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1e

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSuperSync()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1e

    .line 12
    .line 13
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 14
    .line 15
    const-string v0, "snapshotBackend"

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v0, "vivo_zalo_audio"

    .line 22
    .line 23
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_1e

    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_1e
    const/4 p0, 0x0

    .line 32
    return p0
.end method

.method public final getX10Policy()Ljava/lang/String;
    .registers 2

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 2
    .line 3
    const-string v0, "x10Policy"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final getX10WipeTrial()Z
    .registers 3

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "find_x10_pro_max"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_21

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getX10Policy()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-lez v0, :cond_21

    .line 23
    .line 24
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    .line 25
    .line 26
    if-eqz v0, :cond_21

    .line 27
    .line 28
    iget-boolean p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtimeReady:Z

    .line 29
    .line 30
    if-eqz p0, :cond_21

    .line 31
    .line 32
    const/4 p0, 0x1

    .line 33
    return p0

    .line 34
    :cond_21
    const/4 p0, 0x0

    .line 35
    return p0
.end method

.method public final isVivo()Z
    .registers 2

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->oem:Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "vivo"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final isVivoDeviceNoticeFamily()Z
    .registers 2

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDeviceNotice()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_f

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDeviceNoticeWipe()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_d

    .line 12
    .line 13
    goto :goto_f

    .line 14
    :cond_d
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_f
    :goto_f
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method public final matches(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
    .registers 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    const/4 v5, 0x1

    .line 24
    const/4 v6, 0x0

    .line 25
    iget-object v7, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceCompatibility:Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;

    .line 26
    .line 27
    if-eqz v7, :cond_ea

    .line 28
    .line 29
    iget-object v0, v7, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->projects:Ljava/util/List;

    .line 30
    .line 31
    iget-object v8, v7, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->source:Lorg/json/JSONObject;

    .line 32
    .line 33
    iget-object v9, v7, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->profile:Lorg/json/JSONObject;

    .line 34
    .line 35
    const-string v10, "runtimeReady"

    .line 36
    .line 37
    invoke-virtual {v9, v10, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 38
    .line 39
    .line 40
    move-result v9

    .line 41
    if-eqz v9, :cond_fd

    .line 42
    .line 43
    invoke-virtual {v7, v1, v3, v4}, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->recognizes(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 44
    .line 45
    .line 46
    move-result v9

    .line 47
    if-eqz v9, :cond_fd

    .line 48
    .line 49
    invoke-virtual {v7, v2, v3}, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->acceptsKernel(Ljava/lang/String;Ljava/lang/String;)Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-nez v2, :cond_38

    .line 54
    .line 55
    goto/16 :goto_fd

    .line 56
    .line 57
    :cond_38
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->FIRMWARE_VERSION_REGEX:Lkotlin/text/Regex;

    .line 58
    .line 59
    invoke-static {v2, v3}, Lkotlin/text/Regex;->find$default(Lkotlin/text/Regex;Ljava/lang/CharSequence;)Lkotlin/text/MatcherMatchResult;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    const/4 v9, 0x0

    .line 64
    if-eqz v2, :cond_6e

    .line 65
    .line 66
    invoke-virtual {v2}, Lkotlin/text/MatcherMatchResult;->getValue()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    new-array v10, v5, [C

    .line 71
    .line 72
    const/16 v11, 0x2e

    .line 73
    .line 74
    aput-char v11, v10, v6

    .line 75
    .line 76
    invoke-static {v2, v10}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    new-instance v10, Ljava/util/ArrayList;

    .line 81
    .line 82
    invoke-static {v2}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 83
    .line 84
    .line 85
    move-result v11

    .line 86
    invoke-direct {v10, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 87
    .line 88
    .line 89
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    :goto_5c
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 94
    .line 95
    .line 96
    move-result v11

    .line 97
    if-eqz v11, :cond_6c

    .line 98
    .line 99
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v11

    .line 103
    check-cast v11, Ljava/lang/String;

    .line 104
    .line 105
    invoke-static {v11, v10}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 106
    .line 107
    .line 108
    goto :goto_5c

    .line 109
    :cond_6c
    move-object v12, v10

    .line 110
    goto :goto_6f

    .line 111
    :cond_6e
    move-object v12, v9

    .line 112
    :goto_6f
    if-eqz v12, :cond_7d

    .line 113
    .line 114
    const/16 v16, 0x0

    .line 115
    .line 116
    const/16 v17, 0x3e

    .line 117
    .line 118
    const-string v13, "."

    .line 119
    .line 120
    const/4 v14, 0x0

    .line 121
    const/4 v15, 0x0

    .line 122
    invoke-static/range {v12 .. v17}, Lkotlin/collections/CollectionsKt;->joinToString$default(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v9

    .line 126
    :cond_7d
    iget-object v2, v7, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->family:Lkotlin/Pair;

    .line 127
    .line 128
    if-nez v2, :cond_dd

    .line 129
    .line 130
    const-string v2, "verifiedVersions"

    .line 131
    .line 132
    invoke-virtual {v8, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 133
    .line 134
    .line 135
    move-result v10

    .line 136
    if-eqz v10, :cond_dd

    .line 137
    .line 138
    invoke-virtual {v7, v1, v3, v4}, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->x10pmCn116Alias(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 139
    .line 140
    .line 141
    move-result v10

    .line 142
    if-nez v10, :cond_dd

    .line 143
    .line 144
    invoke-virtual {v7, v1, v3, v4}, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->n5Glo302Alias(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 145
    .line 146
    .line 147
    move-result v10

    .line 148
    if-nez v10, :cond_dd

    .line 149
    .line 150
    invoke-virtual {v7, v1, v3}, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->n6Cn108Alias(Ljava/lang/String;Ljava/lang/String;)Z

    .line 151
    .line 152
    .line 153
    move-result v10

    .line 154
    if-nez v10, :cond_dd

    .line 155
    .line 156
    invoke-virtual {v7, v1, v3, v4}, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->padMini604Alias(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    if-nez v1, :cond_dd

    .line 161
    .line 162
    invoke-static {v2, v8}, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->strings(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/util/List;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    iget-object v8, v7, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->policy:Lorg/json/JSONObject;

    .line 167
    .line 168
    invoke-static {v2, v8}, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->strings(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/util/List;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    invoke-static {v1, v2}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-static {v1, v9}, Lkotlin/collections/CollectionsKt;->contains(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v1

    .line 180
    if-nez v1, :cond_dd

    .line 181
    .line 182
    iget-object v1, v7, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->rules:Ljava/util/ArrayList;

    .line 183
    .line 184
    if-eqz v1, :cond_c0

    .line 185
    .line 186
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    if-eqz v2, :cond_c0

    .line 191
    .line 192
    goto :goto_fd

    .line 193
    :cond_c0
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 194
    .line 195
    .line 196
    move-result v2

    .line 197
    move v8, v6

    .line 198
    :cond_c5
    if-ge v8, v2, :cond_fd

    .line 199
    .line 200
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v9

    .line 204
    add-int/lit8 v8, v8, 0x1

    .line 205
    .line 206
    check-cast v9, Lorg/json/JSONObject;

    .line 207
    .line 208
    const-string v10, "allowUnlistedVersions"

    .line 209
    .line 210
    invoke-virtual {v9, v10}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 211
    .line 212
    .line 213
    move-result v10

    .line 214
    if-eqz v10, :cond_c5

    .line 215
    .line 216
    invoke-virtual {v7, v3, v9}, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->versionMatches(Ljava/lang/String;Lorg/json/JSONObject;)Z

    .line 217
    .line 218
    .line 219
    move-result v9

    .line 220
    if-eqz v9, :cond_c5

    .line 221
    .line 222
    :cond_dd
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    if-nez v1, :cond_fc

    .line 227
    .line 228
    invoke-interface {v0, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    if-eqz v0, :cond_fd

    .line 233
    .line 234
    goto :goto_fc

    .line 235
    :cond_ea
    iget-boolean v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtimeReady:Z

    .line 236
    .line 237
    if-eqz v4, :cond_fd

    .line 238
    .line 239
    const-string v4, ""

    .line 240
    .line 241
    invoke-virtual {v0, v1, v3, v4}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->recognizes(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 242
    .line 243
    .line 244
    move-result v1

    .line 245
    if-eqz v1, :cond_fd

    .line 246
    .line 247
    invoke-virtual {v0, v2, v3}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->acceptsKernel(Ljava/lang/String;Ljava/lang/String;)Z

    .line 248
    .line 249
    .line 250
    move-result v0

    .line 251
    if-eqz v0, :cond_fd

    .line 252
    .line 253
    :cond_fc
    :goto_fc
    return v5

    .line 254
    :cond_fd
    :goto_fd
    return v6
.end method

.method public final prebootDisplaySyncFor(Z)Z
    .registers 4

    .line 1
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->declaredPrebootDisplaySync:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_4f

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    if-eqz p1, :cond_4e

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_4e

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_4a

    .line 20
    .line 21
    iget-boolean p1, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    .line 22
    .line 23
    if-nez p1, :cond_4a

    .line 24
    .line 25
    if-eqz p1, :cond_1e

    .line 26
    .line 27
    iget-boolean p1, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    .line 28
    .line 29
    if-eqz p1, :cond_4a

    .line 30
    .line 31
    :cond_1e
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSameSlot()Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-nez p1, :cond_4a

    .line 36
    .line 37
    iget-boolean p1, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->copiesDevice:Z

    .line 38
    .line 39
    if-nez p1, :cond_4a

    .line 40
    .line 41
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetFingerprint:Ljava/lang/String;

    .line 42
    .line 43
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-lez p1, :cond_4a

    .line 48
    .line 49
    const-string p1, "[A-Z][A-Z0-9]+_\\d+\\.\\d+\\.\\d+\\.\\d+\\([A-Za-z0-9]+\\)"

    .line 50
    .line 51
    invoke-static {p1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetVersion:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->matches()Z

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    if-eqz p0, :cond_4a

    .line 72
    .line 73
    move p0, v1

    .line 74
    goto :goto_4b

    .line 75
    :cond_4a
    move p0, v0

    .line 76
    :goto_4b
    if-eqz p0, :cond_4e

    .line 77
    .line 78
    goto :goto_4f

    .line 79
    :cond_4e
    return v0

    .line 80
    :cond_4f
    :goto_4f
    return v1
.end method

.method public final recognizes(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
    .registers 5

    .line 1
    invoke-static {p1, p2, p3}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceCompatibility:Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;

    .line 5
    .line 6
    if-eqz v0, :cond_c

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2, p3}, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->recognizes(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0

    .line 13
    :cond_c
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceFingerprint:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public final recognizesUe$app(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
    .registers 5

    .line 1
    invoke-static {p1, p2, p3}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->ueSourceCompatibility$delegate:Lkotlin/SynchronizedLazyImpl;

    .line 5
    .line 6
    invoke-virtual {v0}, Lkotlin/SynchronizedLazyImpl;->getValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;

    .line 11
    .line 12
    if-eqz v0, :cond_12

    .line 13
    .line 14
    invoke-virtual {v0, p1, p2, p3}, Lcom/xuannguyen/cmtoppo/core/SourceCompatibility;->recognizes(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0

    .line 19
    :cond_12
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceFingerprint:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0
.end method

.method public final restoresOtaFor(Z)Z
    .registers 4

    .line 1
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/OemProfilePolicy;->fields:Ljava/util/Set;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->json:Lorg/json/JSONObject;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/OemProfilePolicy;->keepRestore(Lorg/json/JSONObject;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_31

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2f

    .line 16
    .line 17
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    .line 18
    .line 19
    const-string v1, "global_to_cn"

    .line 20
    .line 21
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_2f

    .line 26
    .line 27
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->legacyOtaRestoreDevices:Ljava/util/Set;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 30
    .line 31
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_31

    .line 36
    .line 37
    if-eqz p1, :cond_2f

    .line 38
    .line 39
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->ueExtraOtaRestoreDevices:Ljava/util/Set;

    .line 40
    .line 41
    invoke-interface {p0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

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
    const/4 p0, 0x1

    .line 51
    return p0
.end method
