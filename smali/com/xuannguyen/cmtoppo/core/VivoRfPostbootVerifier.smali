###### Class com.xuannguyen.cmtoppo.core.VivoRfPostbootVerifier (com.xuannguyen.cmtoppo.core.VivoRfPostbootVerifier)
.class public abstract Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# static fields
.field public static final CIREG_LOG_RE:Lkotlin/text/Regex;

.field public static final DATA_REG_RE:Lkotlin/text/Regex;

.field public static final E5GOPT_LOG_RE:Lkotlin/text/Regex;

.field public static final ERAT_LOG_RE:Lkotlin/text/Regex;

.field public static final EXACT_UNPROVISIONED_CIREG_RE:Lkotlin/text/Regex;

.field public static final IFACE_RE:Lkotlin/text/Regex;

.field public static final JSON_FIELD_RE:Lkotlin/text/Regex;

.field public static final LTE_BANDS_RE:Lkotlin/text/Regex;

.field public static final NR_BANDS_RE:Lkotlin/text/Regex;

.field public static final PING_LOSS_RE:Lkotlin/text/Regex;

.field public static final VN_CARRIER_VOLTE_SPECS:Ljava/util/Map;

.field public static final VOICE_REG_RE:Lkotlin/text/Regex;

.field public static final VOPS_RE:Lkotlin/text/Regex;


# direct methods
.method static constructor <clinit>()V
    .registers 14

    .line 1
    new-instance v0, Lkotlin/text/Regex;

    .line 2
    .line 3
    const-string v1, "mVoiceRegState=([^\\s,}]+)"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->VOICE_REG_RE:Lkotlin/text/Regex;

    .line 9
    .line 10
    new-instance v0, Lkotlin/text/Regex;

    .line 11
    .line 12
    const-string v1, "mDataRegState=([^\\s,}]+)"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->DATA_REG_RE:Lkotlin/text/Regex;

    .line 18
    .line 19
    new-instance v0, Lkotlin/text/Regex;

    .line 20
    .line 21
    const-string v1, "CellIdentityLte:\\{[^}]*mBands=\\[([0-9,\\s]+)]"

    .line 22
    .line 23
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->LTE_BANDS_RE:Lkotlin/text/Regex;

    .line 27
    .line 28
    new-instance v0, Lkotlin/text/Regex;

    .line 29
    .line 30
    const-string v1, "CellIdentityNr:\\{[^}]*mBands=\\[([0-9,\\s]+)]"

    .line 31
    .line 32
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->NR_BANDS_RE:Lkotlin/text/Regex;

    .line 36
    .line 37
    new-instance v0, Lkotlin/text/Regex;

    .line 38
    .line 39
    sget-object v1, Lkotlin/text/RegexOption;->IGNORE_CASE:Lkotlin/text/RegexOption;

    .line 40
    .line 41
    const-string v2, "vopsSupport=(true|false)"

    .line 42
    .line 43
    invoke-direct {v0, v2, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;Lkotlin/text/RegexOption;)V

    .line 44
    .line 45
    .line 46
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->VOPS_RE:Lkotlin/text/Regex;

    .line 47
    .line 48
    new-instance v0, Lkotlin/text/Regex;

    .line 49
    .line 50
    const-string v2, "InterfaceName:\\s*([A-Za-z0-9_.-]{1,31})"

    .line 51
    .line 52
    invoke-direct {v0, v2}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->IFACE_RE:Lkotlin/text/Regex;

    .line 56
    .line 57
    new-instance v0, Lkotlin/text/Regex;

    .line 58
    .line 59
    const-string v2, "([0-9]+(?:\\.[0-9]+)?)%\\s+packet\\s+loss"

    .line 60
    .line 61
    invoke-direct {v0, v2}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->PING_LOSS_RE:Lkotlin/text/Regex;

    .line 65
    .line 66
    new-instance v0, Lkotlin/text/Regex;

    .line 67
    .line 68
    const-string v2, "\"(RSRP|rxC0_rsrp|rxC1_rsrp|SINR_10|target_txPwr|fbrx_delta|n1_dis|mmfail_e)\"\\s*:\\s*\"([^\"]*)\""

    .line 69
    .line 70
    invoke-direct {v0, v2}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->JSON_FIELD_RE:Lkotlin/text/Regex;

    .line 74
    .line 75
    new-instance v0, Lkotlin/text/Regex;

    .line 76
    .line 77
    const-string v2, "\\bAT< \\+ERAT:\\s*([0-9,\\s]+)"

    .line 78
    .line 79
    invoke-direct {v0, v2}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->ERAT_LOG_RE:Lkotlin/text/Regex;

    .line 83
    .line 84
    new-instance v0, Lkotlin/text/Regex;

    .line 85
    .line 86
    const-string v2, "\\bAT< \\+E5GOPT:\\s*([0-9]+)"

    .line 87
    .line 88
    invoke-direct {v0, v2}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->E5GOPT_LOG_RE:Lkotlin/text/Regex;

    .line 92
    .line 93
    new-instance v0, Lkotlin/text/Regex;

    .line 94
    .line 95
    const-string v2, "\\bAT< (\\+CIREG:\\s*[0-9,\\s]+)"

    .line 96
    .line 97
    invoke-direct {v0, v2}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->CIREG_LOG_RE:Lkotlin/text/Regex;

    .line 101
    .line 102
    new-instance v0, Lkotlin/text/Regex;

    .line 103
    .line 104
    const-string v2, "^\\+CIREG:\\s*\\d+\\s*,\\s*0(?:\\s*,\\s*0)?$"

    .line 105
    .line 106
    invoke-direct {v0, v2, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;Lkotlin/text/RegexOption;)V

    .line 107
    .line 108
    .line 109
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->EXACT_UNPROVISIONED_CIREG_RE:Lkotlin/text/Regex;

    .line 110
    .line 111
    new-instance v0, Lkotlin/Triple;

    .line 112
    .line 113
    const-string v1, "999"

    .line 114
    .line 115
    const-string v2, "DK VOLTE"

    .line 116
    .line 117
    const-string v3, "MobiFone"

    .line 118
    .line 119
    invoke-direct {v0, v3, v1, v2}, Lkotlin/Triple;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    new-instance v4, Lkotlin/Pair;

    .line 123
    .line 124
    const-string v1, "45201"

    .line 125
    .line 126
    invoke-direct {v4, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    new-instance v0, Lkotlin/Triple;

    .line 130
    .line 131
    const-string v1, "VinaPhone"

    .line 132
    .line 133
    const-string v2, "888"

    .line 134
    .line 135
    const-string v3, "HD"

    .line 136
    .line 137
    invoke-direct {v0, v1, v2, v3}, Lkotlin/Triple;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    new-instance v5, Lkotlin/Pair;

    .line 141
    .line 142
    const-string v1, "45202"

    .line 143
    .line 144
    invoke-direct {v5, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    new-instance v0, Lkotlin/Triple;

    .line 148
    .line 149
    const-string v1, "MVNO VN"

    .line 150
    .line 151
    const-string v6, ""

    .line 152
    .line 153
    invoke-direct {v0, v1, v6, v6}, Lkotlin/Triple;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    move-object v1, v6

    .line 157
    new-instance v6, Lkotlin/Pair;

    .line 158
    .line 159
    const-string v7, "45203"

    .line 160
    .line 161
    invoke-direct {v6, v7, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    new-instance v0, Lkotlin/Triple;

    .line 165
    .line 166
    const-string v7, "Viettel"

    .line 167
    .line 168
    const-string v8, "191"

    .line 169
    .line 170
    const-string v9, "HDCALL"

    .line 171
    .line 172
    invoke-direct {v0, v7, v8, v9}, Lkotlin/Triple;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    move-object v10, v7

    .line 176
    new-instance v7, Lkotlin/Pair;

    .line 177
    .line 178
    const-string v11, "45204"

    .line 179
    .line 180
    invoke-direct {v7, v11, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    new-instance v0, Lkotlin/Triple;

    .line 184
    .line 185
    const-string v11, "123"

    .line 186
    .line 187
    const-string v12, "ON"

    .line 188
    .line 189
    const-string v13, "Vietnamobile"

    .line 190
    .line 191
    invoke-direct {v0, v13, v11, v12}, Lkotlin/Triple;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    move-object v11, v8

    .line 195
    new-instance v8, Lkotlin/Pair;

    .line 196
    .line 197
    const-string v12, "45205"

    .line 198
    .line 199
    invoke-direct {v8, v12, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    new-instance v0, Lkotlin/Triple;

    .line 203
    .line 204
    invoke-direct {v0, v10, v11, v9}, Lkotlin/Triple;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    new-instance v9, Lkotlin/Pair;

    .line 208
    .line 209
    const-string v10, "45206"

    .line 210
    .line 211
    invoke-direct {v9, v10, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    new-instance v0, Lkotlin/Triple;

    .line 215
    .line 216
    const-string v10, "Gmobile"

    .line 217
    .line 218
    invoke-direct {v0, v10, v1, v1}, Lkotlin/Triple;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 219
    .line 220
    .line 221
    new-instance v10, Lkotlin/Pair;

    .line 222
    .line 223
    const-string v11, "45207"

    .line 224
    .line 225
    invoke-direct {v10, v11, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    new-instance v0, Lkotlin/Triple;

    .line 229
    .line 230
    const-string v11, "iTel"

    .line 231
    .line 232
    invoke-direct {v0, v11, v2, v3}, Lkotlin/Triple;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    new-instance v11, Lkotlin/Pair;

    .line 236
    .line 237
    const-string v2, "45208"

    .line 238
    .line 239
    invoke-direct {v11, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    new-instance v0, Lkotlin/Triple;

    .line 243
    .line 244
    const-string v2, "Wintel"

    .line 245
    .line 246
    invoke-direct {v0, v2, v1, v1}, Lkotlin/Triple;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 247
    .line 248
    .line 249
    new-instance v12, Lkotlin/Pair;

    .line 250
    .line 251
    const-string v1, "45209"

    .line 252
    .line 253
    invoke-direct {v12, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 254
    .line 255
    .line 256
    filled-new-array/range {v4 .. v12}, [Lkotlin/Pair;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    invoke-static {v0}, Lkotlin/collections/MapsKt__MapsKt;->mapOf([Lkotlin/Pair;)Ljava/util/Map;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->VN_CARRIER_VOLTE_SPECS:Ljava/util/Map;

    .line 265
    .line 266
    return-void
.end method

.method public static buildDiagnosticSnapshotJson(Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Ljava/lang/String;
    .registers 30

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v2, p3

    .line 4
    .line 5
    iget-object v3, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->imsIface:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v4, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->inetIface:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v5, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->mmfailE:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v6, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->n1Dis:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v7, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->activeNrBands:Ljava/util/List;

    .line 14
    .line 15
    const/4 v8, 0x2

    .line 16
    invoke-static {v8}, Lkotlin/UnsignedKt;->ensureUnicodeCase(I)I

    .line 17
    .line 18
    .line 19
    move-result v9

    .line 20
    iget-object v10, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->ciregSim1:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual/range {p2 .. p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    invoke-virtual/range {p4 .. p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    invoke-virtual/range {p5 .. p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    if-eqz p0, :cond_3b

    .line 35
    .line 36
    :try_start_23
    invoke-static/range {p0 .. p0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_2c

    .line 41
    .line 42
    move-object/from16 v0, p0

    .line 43
    .line 44
    goto :goto_2d

    .line 45
    :cond_2c
    const/4 v0, 0x0

    .line 46
    :goto_2d
    if-eqz v0, :cond_3b

    .line 47
    .line 48
    new-instance v12, Lorg/json/JSONObject;

    .line 49
    .line 50
    invoke-direct {v12, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_34
    .catchall {:try_start_23 .. :try_end_34} :catchall_35

    .line 51
    .line 52
    .line 53
    goto :goto_3c

    .line 54
    :catchall_35
    move-exception v0

    .line 55
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    goto :goto_3d

    .line 60
    :cond_3b
    const/4 v12, 0x0

    .line 61
    :goto_3c
    move-object v0, v12

    .line 62
    :goto_3d
    instance-of v12, v0, Lkotlin/Result$Failure;

    .line 63
    .line 64
    if-eqz v12, :cond_42

    .line 65
    .line 66
    const/4 v0, 0x0

    .line 67
    :cond_42
    check-cast v0, Lorg/json/JSONObject;

    .line 68
    .line 69
    const-string v12, "schema_version"

    .line 70
    .line 71
    const/4 v13, 0x1

    .line 72
    const/4 v14, 0x0

    .line 73
    if-eqz v0, :cond_55

    .line 74
    .line 75
    invoke-virtual {v0, v12, v14}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 76
    .line 77
    .line 78
    move-result v15

    .line 79
    if-ne v15, v13, :cond_51

    .line 80
    .line 81
    goto :goto_52

    .line 82
    :cond_51
    const/4 v0, 0x0

    .line 83
    :goto_52
    if-eqz v0, :cond_55

    .line 84
    .line 85
    goto :goto_5a

    .line 86
    :cond_55
    new-instance v0, Lorg/json/JSONObject;

    .line 87
    .line 88
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 89
    .line 90
    .line 91
    :goto_5a
    sget-object v15, Lkotlin/text/RegexOption;->IGNORE_CASE:Lkotlin/text/RegexOption;

    .line 92
    .line 93
    const-string v15, "(PD[0-9]{4})"

    .line 94
    .line 95
    invoke-static {v15, v9}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 96
    .line 97
    .line 98
    move-result-object v15

    .line 99
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    new-instance v11, Ljava/lang/StringBuilder;

    .line 103
    .line 104
    move-object/from16 v8, p2

    .line 105
    .line 106
    invoke-direct {v11, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    const-string v8, " "

    .line 110
    .line 111
    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v8

    .line 121
    invoke-virtual {v15, v8}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 122
    .line 123
    .line 124
    move-result-object v11

    .line 125
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 126
    .line 127
    .line 128
    invoke-static {v11, v14, v8}, Lkotlin/ResultKt;->findNext(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Lkotlin/text/MatcherMatchResult;

    .line 129
    .line 130
    .line 131
    move-result-object v8

    .line 132
    const-string v11, "model"

    .line 133
    .line 134
    const-string v15, "PD2509"

    .line 135
    .line 136
    const-string v14, "PD2502"

    .line 137
    .line 138
    const-string v13, "fingerprint"

    .line 139
    .line 140
    move-object/from16 v18, v7

    .line 141
    .line 142
    const-string v7, ""

    .line 143
    .line 144
    if-eqz v8, :cond_ad

    .line 145
    .line 146
    invoke-virtual {v8}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 147
    .line 148
    .line 149
    move-result-object v8

    .line 150
    check-cast v8, Lkotlin/collections/ReversedListReadOnly;

    .line 151
    .line 152
    move-object/from16 v19, v3

    .line 153
    .line 154
    const/4 v3, 0x1

    .line 155
    invoke-virtual {v8, v3}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v8

    .line 159
    check-cast v8, Ljava/lang/String;

    .line 160
    .line 161
    if-eqz v8, :cond_af

    .line 162
    .line 163
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 164
    .line 165
    invoke-virtual {v8, v3}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 170
    .line 171
    .line 172
    goto/16 :goto_120

    .line 173
    .line 174
    :cond_ad
    move-object/from16 v19, v3

    .line 175
    .line 176
    :cond_af
    iget-object v3, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->deviceId:Ljava/lang/String;

    .line 177
    .line 178
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 179
    .line 180
    .line 181
    move-result v8

    .line 182
    sparse-switch v8, :sswitch_data_4f6

    .line 183
    .line 184
    .line 185
    goto :goto_e2

    .line 186
    :sswitch_b9
    const-string v8, "vivo_x300_pro"

    .line 187
    .line 188
    invoke-virtual {v3, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v3

    .line 192
    if-nez v3, :cond_c2

    .line 193
    .line 194
    goto :goto_e2

    .line 195
    :cond_c2
    move-object v3, v14

    .line 196
    goto :goto_120

    .line 197
    :sswitch_c4
    const-string v8, "vivo_x300"

    .line 198
    .line 199
    invoke-virtual {v3, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v3

    .line 203
    if-eqz v3, :cond_e2

    .line 204
    .line 205
    move-object v3, v15

    .line 206
    goto :goto_120

    .line 207
    :sswitch_ce
    const-string v8, "vivo_x200"

    .line 208
    .line 209
    invoke-virtual {v3, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v3

    .line 213
    if-nez v3, :cond_d7

    .line 214
    .line 215
    goto :goto_e2

    .line 216
    :cond_d7
    const-string v3, "PD2415"

    .line 217
    .line 218
    goto :goto_120

    .line 219
    :sswitch_da
    const-string v8, "vivo_x200_pro"

    .line 220
    .line 221
    invoke-virtual {v3, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v3

    .line 225
    if-nez v3, :cond_11e

    .line 226
    .line 227
    :cond_e2
    :goto_e2
    invoke-virtual {v0, v13}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    if-eqz v3, :cond_119

    .line 232
    .line 233
    invoke-virtual {v3, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v3

    .line 237
    if-eqz v3, :cond_119

    .line 238
    .line 239
    invoke-static {v3}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 240
    .line 241
    .line 242
    move-result-object v3

    .line 243
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v3

    .line 247
    if-eqz v3, :cond_119

    .line 248
    .line 249
    const-string v8, "^PD[0-9]{4}$"

    .line 250
    .line 251
    invoke-static {v8, v9}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 252
    .line 253
    .line 254
    move-result-object v8

    .line 255
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 256
    .line 257
    .line 258
    invoke-virtual {v8, v3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 259
    .line 260
    .line 261
    move-result-object v8

    .line 262
    invoke-virtual {v8}, Ljava/util/regex/Matcher;->matches()Z

    .line 263
    .line 264
    .line 265
    move-result v8

    .line 266
    if-eqz v8, :cond_10c

    .line 267
    .line 268
    goto :goto_10d

    .line 269
    :cond_10c
    const/4 v3, 0x0

    .line 270
    :goto_10d
    if-eqz v3, :cond_119

    .line 271
    .line 272
    sget-object v8, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 273
    .line 274
    invoke-virtual {v3, v8}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 279
    .line 280
    .line 281
    goto :goto_11a

    .line 282
    :cond_119
    const/4 v3, 0x0

    .line 283
    :goto_11a
    if-nez v3, :cond_120

    .line 284
    .line 285
    move-object v3, v7

    .line 286
    goto :goto_120

    .line 287
    :cond_11e
    const-string v3, "PD2405"

    .line 288
    .line 289
    :cond_120
    :goto_120
    invoke-static/range {p4 .. p4}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 290
    .line 291
    .line 292
    move-result-object v8

    .line 293
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v8

    .line 297
    sget-object v9, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 298
    .line 299
    invoke-virtual {v8, v9}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v8

    .line 303
    const-string v9, "^mt[0-9]{4}$"

    .line 304
    .line 305
    invoke-static {v8, v9, v8}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m$1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 306
    .line 307
    .line 308
    move-result v9

    .line 309
    if-eqz v9, :cond_137

    .line 310
    .line 311
    goto :goto_138

    .line 312
    :cond_137
    const/4 v8, 0x0

    .line 313
    :goto_138
    if-nez v8, :cond_169

    .line 314
    .line 315
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 316
    .line 317
    .line 318
    move-result v8

    .line 319
    const v9, -0x73a68887

    .line 320
    .line 321
    .line 322
    if-eq v8, v9, :cond_15e

    .line 323
    .line 324
    const v9, -0x73a68880

    .line 325
    .line 326
    .line 327
    if-eq v8, v9, :cond_157

    .line 328
    .line 329
    const v9, -0x73a68808

    .line 330
    .line 331
    .line 332
    if-eq v8, v9, :cond_14e

    .line 333
    .line 334
    goto :goto_164

    .line 335
    :cond_14e
    const-string v8, "PD2545"

    .line 336
    .line 337
    invoke-virtual {v3, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 338
    .line 339
    .line 340
    move-result v8

    .line 341
    if-nez v8, :cond_167

    .line 342
    .line 343
    goto :goto_164

    .line 344
    :cond_157
    invoke-virtual {v3, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 345
    .line 346
    .line 347
    move-result v8

    .line 348
    if-eqz v8, :cond_164

    .line 349
    .line 350
    goto :goto_167

    .line 351
    :cond_15e
    invoke-virtual {v3, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 352
    .line 353
    .line 354
    move-result v8

    .line 355
    if-nez v8, :cond_167

    .line 356
    .line 357
    :cond_164
    :goto_164
    const-string v8, "mt6991"

    .line 358
    .line 359
    goto :goto_169

    .line 360
    :cond_167
    :goto_167
    const-string v8, "mt6993"

    .line 361
    .line 362
    :cond_169
    :goto_169
    const-string v9, "core_trigger"

    .line 363
    .line 364
    invoke-static {v9, v0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v14

    .line 368
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 369
    .line 370
    .line 371
    move-result v15

    .line 372
    move-object/from16 p2, v14

    .line 373
    .line 374
    const-string v14, "trigger"

    .line 375
    .line 376
    if-nez v15, :cond_181

    .line 377
    .line 378
    invoke-static {v14, v0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v15

    .line 382
    :goto_17d
    move-object/from16 v16, v4

    .line 383
    .line 384
    const/4 v4, 0x1

    .line 385
    goto :goto_184

    .line 386
    :cond_181
    move-object/from16 v15, p2

    .line 387
    .line 388
    goto :goto_17d

    .line 389
    :goto_184
    invoke-virtual {v0, v12, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 390
    .line 391
    .line 392
    const-string v4, "manual_diagnose"

    .line 393
    .line 394
    invoke-virtual {v0, v14, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 395
    .line 396
    .line 397
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 398
    .line 399
    .line 400
    move-result v12

    .line 401
    if-lez v12, :cond_19b

    .line 402
    .line 403
    invoke-virtual {v15, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 404
    .line 405
    .line 406
    move-result v4

    .line 407
    if-nez v4, :cond_19b

    .line 408
    .line 409
    invoke-virtual {v0, v9, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 410
    .line 411
    .line 412
    :cond_19b
    const-string v4, "n41_fallback_applied"

    .line 413
    .line 414
    if-nez p7, :cond_1a9

    .line 415
    .line 416
    const/4 v9, 0x0

    .line 417
    invoke-virtual {v0, v4, v9}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 418
    .line 419
    .line 420
    move-result v12

    .line 421
    if-eqz v12, :cond_1a7

    .line 422
    .line 423
    goto :goto_1a9

    .line 424
    :cond_1a7
    const/4 v9, 0x0

    .line 425
    goto :goto_1aa

    .line 426
    :cond_1a9
    :goto_1a9
    const/4 v9, 0x1

    .line 427
    :goto_1aa
    invoke-virtual {v0, v4, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 428
    .line 429
    .line 430
    invoke-virtual {v0, v13}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 431
    .line 432
    .line 433
    move-result-object v4

    .line 434
    if-nez v4, :cond_1b8

    .line 435
    .line 436
    new-instance v4, Lorg/json/JSONObject;

    .line 437
    .line 438
    invoke-direct {v4}, Lorg/json/JSONObject;-><init>()V

    .line 439
    .line 440
    .line 441
    :cond_1b8
    invoke-virtual {v4, v11, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 442
    .line 443
    .line 444
    const-string v3, "hardware"

    .line 445
    .line 446
    invoke-virtual {v4, v3, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 447
    .line 448
    .line 449
    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 450
    .line 451
    .line 452
    move-result v3

    .line 453
    const/16 v8, 0x6e

    .line 454
    .line 455
    if-nez v3, :cond_1d1

    .line 456
    .line 457
    const-string v3, "display_id"

    .line 458
    .line 459
    invoke-static {v8, v2}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    move-result-object v2

    .line 463
    invoke-virtual {v4, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 464
    .line 465
    .line 466
    :cond_1d1
    invoke-static/range {p5 .. p5}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 467
    .line 468
    .line 469
    move-result v2

    .line 470
    if-nez v2, :cond_1e2

    .line 471
    .line 472
    const-string v2, "baseband"

    .line 473
    .line 474
    move-object/from16 v3, p5

    .line 475
    .line 476
    invoke-static {v8, v3}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    .line 477
    .line 478
    .line 479
    move-result-object v3

    .line 480
    invoke-virtual {v4, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 481
    .line 482
    .line 483
    :cond_1e2
    const-string v2, "ota_shield_active"

    .line 484
    .line 485
    const/4 v9, 0x0

    .line 486
    if-nez p6, :cond_1f0

    .line 487
    .line 488
    invoke-virtual {v4, v2, v9}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 489
    .line 490
    .line 491
    move-result v3

    .line 492
    if-eqz v3, :cond_1ee

    .line 493
    .line 494
    goto :goto_1f0

    .line 495
    :cond_1ee
    move v3, v9

    .line 496
    goto :goto_1f1

    .line 497
    :cond_1f0
    :goto_1f0
    const/4 v3, 0x1

    .line 498
    :goto_1f1
    invoke-virtual {v4, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 499
    .line 500
    .line 501
    invoke-virtual {v0, v13, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 502
    .line 503
    .line 504
    iget-object v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->simOperatorNumeric:Ljava/lang/String;

    .line 505
    .line 506
    const/4 v3, 0x1

    .line 507
    new-array v8, v3, [C

    .line 508
    .line 509
    const/16 v3, 0x2c

    .line 510
    .line 511
    aput-char v3, v8, v9

    .line 512
    .line 513
    invoke-static {v2, v8}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 514
    .line 515
    .line 516
    move-result-object v2

    .line 517
    new-instance v8, Ljava/util/ArrayList;

    .line 518
    .line 519
    invoke-static {v2}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 520
    .line 521
    .line 522
    move-result v9

    .line 523
    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 524
    .line 525
    .line 526
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 527
    .line 528
    .line 529
    move-result-object v2

    .line 530
    :goto_211
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 531
    .line 532
    .line 533
    move-result v9

    .line 534
    if-eqz v9, :cond_229

    .line 535
    .line 536
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 537
    .line 538
    .line 539
    move-result-object v9

    .line 540
    check-cast v9, Ljava/lang/String;

    .line 541
    .line 542
    invoke-static {v9}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 543
    .line 544
    .line 545
    move-result-object v9

    .line 546
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 547
    .line 548
    .line 549
    move-result-object v9

    .line 550
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 551
    .line 552
    .line 553
    goto :goto_211

    .line 554
    :cond_229
    const-string v2, "sims"

    .line 555
    .line 556
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 557
    .line 558
    .line 559
    move-result-object v9

    .line 560
    new-instance v11, Lorg/json/JSONArray;

    .line 561
    .line 562
    invoke-direct {v11}, Lorg/json/JSONArray;-><init>()V

    .line 563
    .line 564
    .line 565
    const/4 v12, 0x0

    .line 566
    :goto_235
    const-string v13, "cireg"

    .line 567
    .line 568
    const-string v14, "plmn"

    .line 569
    .line 570
    const/4 v15, 0x2

    .line 571
    if-ge v12, v15, :cond_3b8

    .line 572
    .line 573
    if-eqz v9, :cond_248

    .line 574
    .line 575
    invoke-virtual {v9, v12}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 576
    .line 577
    .line 578
    move-result-object v15

    .line 579
    if-nez v15, :cond_245

    .line 580
    .line 581
    goto :goto_248

    .line 582
    :cond_245
    :goto_245
    move/from16 p2, v3

    .line 583
    .line 584
    goto :goto_24e

    .line 585
    :cond_248
    :goto_248
    new-instance v15, Lorg/json/JSONObject;

    .line 586
    .line 587
    invoke-direct {v15}, Lorg/json/JSONObject;-><init>()V

    .line 588
    .line 589
    .line 590
    goto :goto_245

    .line 591
    :goto_24e
    invoke-static {v14, v15}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 592
    .line 593
    .line 594
    move-result-object v3

    .line 595
    invoke-static {v12, v8}, Lkotlin/collections/CollectionsKt;->getOrNull(ILjava/util/List;)Ljava/lang/Object;

    .line 596
    .line 597
    .line 598
    move-result-object v20

    .line 599
    check-cast v20, Ljava/lang/String;

    .line 600
    .line 601
    if-nez v20, :cond_25d

    .line 602
    .line 603
    move-object/from16 p3, v7

    .line 604
    .line 605
    goto :goto_25f

    .line 606
    :cond_25d
    move-object/from16 p3, v20

    .line 607
    .line 608
    :goto_25f
    invoke-virtual/range {p3 .. p3}, Ljava/lang/String;->length()I

    .line 609
    .line 610
    .line 611
    move-result v20

    .line 612
    move-object/from16 p4, v8

    .line 613
    .line 614
    move-object/from16 v8, p3

    .line 615
    .line 616
    if-lez v20, :cond_272

    .line 617
    .line 618
    invoke-virtual {v8, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 619
    .line 620
    .line 621
    move-result v20

    .line 622
    if-nez v20, :cond_272

    .line 623
    .line 624
    const/16 v20, 0x1

    .line 625
    .line 626
    goto :goto_274

    .line 627
    :cond_272
    const/16 v20, 0x0

    .line 628
    .line 629
    :goto_274
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 630
    .line 631
    .line 632
    move-result v21

    .line 633
    if-nez v21, :cond_27b

    .line 634
    .line 635
    goto :goto_27c

    .line 636
    :cond_27b
    move-object v3, v8

    .line 637
    :goto_27c
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 638
    .line 639
    .line 640
    move-result v21

    .line 641
    move-object/from16 p3, v8

    .line 642
    .line 643
    const-string v8, "present"

    .line 644
    .line 645
    move-object/from16 p5, v9

    .line 646
    .line 647
    if-lez v21, :cond_289

    .line 648
    .line 649
    goto :goto_290

    .line 650
    :cond_289
    const/4 v9, 0x0

    .line 651
    invoke-virtual {v15, v8, v9}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 652
    .line 653
    .line 654
    move-result v21

    .line 655
    if-eqz v21, :cond_292

    .line 656
    .line 657
    :goto_290
    const/4 v9, 0x1

    .line 658
    goto :goto_293

    .line 659
    :cond_292
    const/4 v9, 0x0

    .line 660
    :goto_293
    move/from16 v21, v12

    .line 661
    .line 662
    add-int/lit8 v12, v21, 0x1

    .line 663
    .line 664
    move-object/from16 p7, v4

    .line 665
    .line 666
    const-string v4, "slot"

    .line 667
    .line 668
    invoke-virtual {v15, v4, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 669
    .line 670
    .line 671
    invoke-virtual {v15, v8, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 672
    .line 673
    .line 674
    invoke-virtual {v15, v14, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 675
    .line 676
    .line 677
    invoke-static {v12, v3}, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->resolveVnCarrierVolteSim(ILjava/lang/String;)Lcom/xuannguyen/cmtoppo/core/VivoRfUnprovisionedVolteSim;

    .line 678
    .line 679
    .line 680
    move-result-object v3

    .line 681
    const-string v4, "carrier"

    .line 682
    .line 683
    invoke-static {v4, v15}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 684
    .line 685
    .line 686
    move-result-object v8

    .line 687
    invoke-virtual/range {p3 .. p3}, Ljava/lang/String;->length()I

    .line 688
    .line 689
    .line 690
    move-result v9

    .line 691
    if-lez v9, :cond_2b5

    .line 692
    .line 693
    goto :goto_2bb

    .line 694
    :cond_2b5
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 695
    .line 696
    .line 697
    move-result v9

    .line 698
    if-nez v9, :cond_2c8

    .line 699
    .line 700
    :goto_2bb
    if-eqz v3, :cond_2c3

    .line 701
    .line 702
    iget-object v9, v3, Lcom/xuannguyen/cmtoppo/core/VivoRfUnprovisionedVolteSim;->carrier:Ljava/lang/String;

    .line 703
    .line 704
    invoke-virtual {v15, v4, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 705
    .line 706
    .line 707
    goto :goto_2c8

    .line 708
    :cond_2c3
    if-eqz v20, :cond_2c8

    .line 709
    .line 710
    invoke-virtual {v15, v4, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 711
    .line 712
    .line 713
    :cond_2c8
    :goto_2c8
    if-nez v21, :cond_2cd

    .line 714
    .line 715
    iget-object v4, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->eratSim1:Ljava/lang/String;

    .line 716
    .line 717
    goto :goto_2cf

    .line 718
    :cond_2cd
    iget-object v4, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->eratSim2:Ljava/lang/String;

    .line 719
    .line 720
    :goto_2cf
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 721
    .line 722
    .line 723
    move-result v9

    .line 724
    const-string v14, "erat_raw"

    .line 725
    .line 726
    if-nez v9, :cond_2db

    .line 727
    .line 728
    invoke-virtual {v15, v14}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 729
    .line 730
    .line 731
    move-result-object v4

    .line 732
    :cond_2db
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 733
    .line 734
    .line 735
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 736
    .line 737
    .line 738
    move-result v9

    .line 739
    if-lez v9, :cond_34c

    .line 740
    .line 741
    invoke-virtual {v15, v14, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 742
    .line 743
    .line 744
    const-string v9, ":"

    .line 745
    .line 746
    invoke-static {v4, v9, v7}, Lkotlin/text/StringsKt;->substringAfter(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 747
    .line 748
    .line 749
    move-result-object v4

    .line 750
    const/4 v9, 0x1

    .line 751
    new-array v14, v9, [C

    .line 752
    .line 753
    const/4 v9, 0x0

    .line 754
    aput-char p2, v14, v9

    .line 755
    .line 756
    invoke-static {v4, v14}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 757
    .line 758
    .line 759
    move-result-object v4

    .line 760
    new-instance v9, Ljava/util/ArrayList;

    .line 761
    .line 762
    invoke-static {v4}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 763
    .line 764
    .line 765
    move-result v14

    .line 766
    invoke-direct {v9, v14}, Ljava/util/ArrayList;-><init>(I)V

    .line 767
    .line 768
    .line 769
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 770
    .line 771
    .line 772
    move-result-object v4

    .line 773
    :goto_304
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 774
    .line 775
    .line 776
    move-result v14

    .line 777
    if-eqz v14, :cond_31c

    .line 778
    .line 779
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 780
    .line 781
    .line 782
    move-result-object v14

    .line 783
    check-cast v14, Ljava/lang/String;

    .line 784
    .line 785
    invoke-static {v14}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 786
    .line 787
    .line 788
    move-result-object v14

    .line 789
    invoke-virtual {v14}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 790
    .line 791
    .line 792
    move-result-object v14

    .line 793
    invoke-virtual {v9, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 794
    .line 795
    .line 796
    goto :goto_304

    .line 797
    :cond_31c
    const/4 v14, 0x2

    .line 798
    invoke-static {v14, v9}, Lkotlin/collections/CollectionsKt;->getOrNull(ILjava/util/List;)Ljava/lang/Object;

    .line 799
    .line 800
    .line 801
    move-result-object v4

    .line 802
    check-cast v4, Ljava/lang/String;

    .line 803
    .line 804
    if-eqz v4, :cond_334

    .line 805
    .line 806
    invoke-static {v4}, Lkotlin/text/StringsKt__StringsJVMKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    .line 807
    .line 808
    .line 809
    move-result-object v4

    .line 810
    if-eqz v4, :cond_334

    .line 811
    .line 812
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 813
    .line 814
    .line 815
    move-result v4

    .line 816
    const-string v14, "erat_mode"

    .line 817
    .line 818
    invoke-virtual {v15, v14, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 819
    .line 820
    .line 821
    :cond_334
    const/4 v4, 0x3

    .line 822
    invoke-static {v4, v9}, Lkotlin/collections/CollectionsKt;->getOrNull(ILjava/util/List;)Ljava/lang/Object;

    .line 823
    .line 824
    .line 825
    move-result-object v4

    .line 826
    check-cast v4, Ljava/lang/String;

    .line 827
    .line 828
    if-eqz v4, :cond_34c

    .line 829
    .line 830
    invoke-static {v4}, Lkotlin/text/StringsKt__StringsJVMKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    .line 831
    .line 832
    .line 833
    move-result-object v4

    .line 834
    if-eqz v4, :cond_34c

    .line 835
    .line 836
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 837
    .line 838
    .line 839
    move-result v4

    .line 840
    const-string v9, "erat_pref"

    .line 841
    .line 842
    invoke-virtual {v15, v9, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 843
    .line 844
    .line 845
    :cond_34c
    if-nez v21, :cond_351

    .line 846
    .line 847
    iget v4, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->e5goptSim1:I

    .line 848
    .line 849
    goto :goto_353

    .line 850
    :cond_351
    iget v4, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->e5goptSim2:I

    .line 851
    .line 852
    :goto_353
    if-ltz v4, :cond_35a

    .line 853
    .line 854
    const-string v9, "e5gopt"

    .line 855
    .line 856
    invoke-virtual {v15, v9, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 857
    .line 858
    .line 859
    :cond_35a
    if-nez v21, :cond_35e

    .line 860
    .line 861
    move-object v4, v10

    .line 862
    goto :goto_360

    .line 863
    :cond_35e
    iget-object v4, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->ciregSim2:Ljava/lang/String;

    .line 864
    .line 865
    :goto_360
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 866
    .line 867
    .line 868
    move-result v9

    .line 869
    if-nez v9, :cond_379

    .line 870
    .line 871
    if-nez v21, :cond_375

    .line 872
    .line 873
    iget-object v4, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->imsRegistered:Ljava/lang/Boolean;

    .line 874
    .line 875
    sget-object v9, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 876
    .line 877
    invoke-static {v4, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 878
    .line 879
    .line 880
    move-result v4

    .line 881
    if-eqz v4, :cond_375

    .line 882
    .line 883
    const-string v4, "+CIREG: 2,1,7"

    .line 884
    .line 885
    goto :goto_379

    .line 886
    :cond_375
    invoke-virtual {v15, v13}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 887
    .line 888
    .line 889
    move-result-object v4

    .line 890
    :cond_379
    :goto_379
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 891
    .line 892
    .line 893
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 894
    .line 895
    .line 896
    move-result v9

    .line 897
    if-lez v9, :cond_385

    .line 898
    .line 899
    invoke-virtual {v15, v13, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 900
    .line 901
    .line 902
    :cond_385
    const-string v9, "volte_unprovisioned"

    .line 903
    .line 904
    if-nez v20, :cond_39d

    .line 905
    .line 906
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 907
    .line 908
    .line 909
    move-result v8

    .line 910
    if-nez v8, :cond_390

    .line 911
    .line 912
    goto :goto_39d

    .line 913
    :cond_390
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 914
    .line 915
    .line 916
    move-result v8

    .line 917
    if-lez v8, :cond_397

    .line 918
    .line 919
    goto :goto_39d

    .line 920
    :cond_397
    invoke-virtual {v15, v9}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 921
    .line 922
    .line 923
    move-result v8

    .line 924
    if-eqz v8, :cond_3ab

    .line 925
    .line 926
    :cond_39d
    :goto_39d
    if-eqz v3, :cond_3a7

    .line 927
    .line 928
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->isExactUnprovisionedVolteCireg(Ljava/lang/String;)Z

    .line 929
    .line 930
    .line 931
    move-result v3

    .line 932
    if-eqz v3, :cond_3a7

    .line 933
    .line 934
    const/4 v3, 0x1

    .line 935
    goto :goto_3a8

    .line 936
    :cond_3a7
    const/4 v3, 0x0

    .line 937
    :goto_3a8
    invoke-virtual {v15, v9, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 938
    .line 939
    .line 940
    :cond_3ab
    invoke-virtual {v11, v15}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 941
    .line 942
    .line 943
    move/from16 v3, p2

    .line 944
    .line 945
    move-object/from16 v8, p4

    .line 946
    .line 947
    move-object/from16 v9, p5

    .line 948
    .line 949
    move-object/from16 v4, p7

    .line 950
    .line 951
    goto/16 :goto_235

    .line 952
    .line 953
    :cond_3b8
    move-object/from16 p7, v4

    .line 954
    .line 955
    move-object/from16 p4, v8

    .line 956
    .line 957
    invoke-virtual {v0, v2, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 958
    .line 959
    .line 960
    const-string v2, "radio_health"

    .line 961
    .line 962
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 963
    .line 964
    .line 965
    move-result-object v3

    .line 966
    if-nez v3, :cond_3cc

    .line 967
    .line 968
    new-instance v3, Lorg/json/JSONObject;

    .line 969
    .line 970
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 971
    .line 972
    .line 973
    :cond_3cc
    invoke-static/range {v18 .. v18}, Lkotlin/collections/CollectionsKt;->firstOrNull(Ljava/util/List;)Ljava/lang/Object;

    .line 974
    .line 975
    .line 976
    move-result-object v4

    .line 977
    check-cast v4, Ljava/lang/Integer;

    .line 978
    .line 979
    if-nez v4, :cond_3dc

    .line 980
    .line 981
    iget-object v4, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->activeLteBands:Ljava/util/List;

    .line 982
    .line 983
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->firstOrNull(Ljava/util/List;)Ljava/lang/Object;

    .line 984
    .line 985
    .line 986
    move-result-object v4

    .line 987
    check-cast v4, Ljava/lang/Integer;

    .line 988
    .line 989
    :cond_3dc
    if-eqz v4, :cond_3e7

    .line 990
    .line 991
    const-string v7, "band"

    .line 992
    .line 993
    invoke-virtual {v4}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 994
    .line 995
    .line 996
    move-result-object v4

    .line 997
    invoke-virtual {v3, v7, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 998
    .line 999
    .line 1000
    :cond_3e7
    invoke-interface/range {v18 .. v18}, Ljava/util/Collection;->isEmpty()Z

    .line 1001
    .line 1002
    .line 1003
    move-result v4

    .line 1004
    if-nez v4, :cond_3f3

    .line 1005
    .line 1006
    const-string v4, "is_5g"

    .line 1007
    .line 1008
    const/4 v9, 0x1

    .line 1009
    invoke-virtual {v3, v4, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 1010
    .line 1011
    .line 1012
    :cond_3f3
    invoke-static/range {p4 .. p4}, Lkotlin/collections/CollectionsKt;->firstOrNull(Ljava/util/List;)Ljava/lang/Object;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v4

    .line 1016
    check-cast v4, Ljava/lang/String;

    .line 1017
    .line 1018
    if-eqz v4, :cond_408

    .line 1019
    .line 1020
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 1021
    .line 1022
    .line 1023
    move-result v4

    .line 1024
    if-lez v4, :cond_408

    .line 1025
    .line 1026
    invoke-static/range {p4 .. p4}, Lkotlin/collections/CollectionsKt;->first(Ljava/util/List;)Ljava/lang/Object;

    .line 1027
    .line 1028
    .line 1029
    move-result-object v4

    .line 1030
    invoke-virtual {v3, v14, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1031
    .line 1032
    .line 1033
    :cond_408
    iget v4, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->rsrp:I

    .line 1034
    .line 1035
    const/16 v7, -0x3e7

    .line 1036
    .line 1037
    if-le v4, v7, :cond_413

    .line 1038
    .line 1039
    const-string v8, "rsrp"

    .line 1040
    .line 1041
    invoke-virtual {v3, v8, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 1042
    .line 1043
    .line 1044
    :cond_413
    iget v4, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->rxC0Rsrp:I

    .line 1045
    .line 1046
    if-le v4, v7, :cond_41c

    .line 1047
    .line 1048
    const-string v8, "rx_c0_rsrp"

    .line 1049
    .line 1050
    invoke-virtual {v3, v8, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 1051
    .line 1052
    .line 1053
    :cond_41c
    iget v4, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->rxC1Rsrp:I

    .line 1054
    .line 1055
    if-le v4, v7, :cond_425

    .line 1056
    .line 1057
    const-string v8, "rx_c1_rsrp"

    .line 1058
    .line 1059
    invoke-virtual {v3, v8, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 1060
    .line 1061
    .line 1062
    :cond_425
    iget v4, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->sinr10:I

    .line 1063
    .line 1064
    if-le v4, v7, :cond_42e

    .line 1065
    .line 1066
    const-string v8, "sinr_10"

    .line 1067
    .line 1068
    invoke-virtual {v3, v8, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 1069
    .line 1070
    .line 1071
    :cond_42e
    iget v4, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->targetPwr:I

    .line 1072
    .line 1073
    if-le v4, v7, :cond_437

    .line 1074
    .line 1075
    const-string v7, "target_pwr"

    .line 1076
    .line 1077
    invoke-virtual {v3, v7, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 1078
    .line 1079
    .line 1080
    :cond_437
    iget v4, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->maxFbrx:I

    .line 1081
    .line 1082
    if-ltz v4, :cond_440

    .line 1083
    .line 1084
    const-string v7, "max_fbrx"

    .line 1085
    .line 1086
    invoke-virtual {v3, v7, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 1087
    .line 1088
    .line 1089
    :cond_440
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 1090
    .line 1091
    .line 1092
    move-result v4

    .line 1093
    if-lez v4, :cond_44b

    .line 1094
    .line 1095
    const-string v4, "n1_dis"

    .line 1096
    .line 1097
    invoke-virtual {v3, v4, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1098
    .line 1099
    .line 1100
    :cond_44b
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 1101
    .line 1102
    .line 1103
    move-result v4

    .line 1104
    if-lez v4, :cond_456

    .line 1105
    .line 1106
    const-string v4, "mmfail_e"

    .line 1107
    .line 1108
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1109
    .line 1110
    .line 1111
    :cond_456
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 1112
    .line 1113
    .line 1114
    move-result v4

    .line 1115
    if-lez v4, :cond_45f

    .line 1116
    .line 1117
    invoke-virtual {v3, v13, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1118
    .line 1119
    .line 1120
    :cond_45f
    invoke-virtual {v0, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1121
    .line 1122
    .line 1123
    const-string v2, "pdn_health"

    .line 1124
    .line 1125
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 1126
    .line 1127
    .line 1128
    move-result-object v3

    .line 1129
    if-nez v3, :cond_46f

    .line 1130
    .line 1131
    new-instance v3, Lorg/json/JSONObject;

    .line 1132
    .line 1133
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 1134
    .line 1135
    .line 1136
    :cond_46f
    const-string v4, "wifi_up"

    .line 1137
    .line 1138
    iget-boolean v5, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->wifiUp:Z

    .line 1139
    .line 1140
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 1141
    .line 1142
    .line 1143
    invoke-virtual/range {v16 .. v16}, Ljava/lang/String;->length()I

    .line 1144
    .line 1145
    .line 1146
    move-result v4

    .line 1147
    if-lez v4, :cond_48a

    .line 1148
    .line 1149
    const-string v4, "inet_iface"

    .line 1150
    .line 1151
    move-object/from16 v5, v16

    .line 1152
    .line 1153
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1154
    .line 1155
    .line 1156
    const-string v4, "inet_validated"

    .line 1157
    .line 1158
    iget-boolean v5, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->inetValidated:Z

    .line 1159
    .line 1160
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 1161
    .line 1162
    .line 1163
    :cond_48a
    iget v4, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->inetLossPct:I

    .line 1164
    .line 1165
    if-ltz v4, :cond_493

    .line 1166
    .line 1167
    const-string v5, "inet_loss_pct"

    .line 1168
    .line 1169
    invoke-virtual {v3, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 1170
    .line 1171
    .line 1172
    :cond_493
    invoke-virtual/range {v19 .. v19}, Ljava/lang/String;->length()I

    .line 1173
    .line 1174
    .line 1175
    move-result v4

    .line 1176
    if-lez v4, :cond_4a7

    .line 1177
    .line 1178
    const-string v4, "ims_iface"

    .line 1179
    .line 1180
    move-object/from16 v5, v19

    .line 1181
    .line 1182
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1183
    .line 1184
    .line 1185
    const-string v4, "ims_validated"

    .line 1186
    .line 1187
    iget-boolean v5, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->imsValidated:Z

    .line 1188
    .line 1189
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 1190
    .line 1191
    .line 1192
    :cond_4a7
    iget v1, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->dsrsStallCount:I

    .line 1193
    .line 1194
    const-string v4, "dsrs_stall_count"

    .line 1195
    .line 1196
    const/4 v9, 0x0

    .line 1197
    invoke-virtual {v3, v4, v9}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 1198
    .line 1199
    .line 1200
    move-result v5

    .line 1201
    invoke-static {v1, v5}, Ljava/lang/Math;->max(II)I

    .line 1202
    .line 1203
    .line 1204
    move-result v1

    .line 1205
    invoke-virtual {v3, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 1206
    .line 1207
    .line 1208
    invoke-virtual {v0, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1209
    .line 1210
    .line 1211
    const-string v12, "imsi"

    .line 1212
    .line 1213
    const-string v13, "deviceHash"

    .line 1214
    .line 1215
    const-string v5, "serial"

    .line 1216
    .line 1217
    const-string v6, "serialno"

    .line 1218
    .line 1219
    const-string v7, "ro_serialno"

    .line 1220
    .line 1221
    const-string v8, "imei"

    .line 1222
    .line 1223
    const-string v9, "imei1"

    .line 1224
    .line 1225
    const-string v10, "imei2"

    .line 1226
    .line 1227
    const-string v11, "iccid"

    .line 1228
    .line 1229
    filled-new-array/range {v5 .. v13}, [Ljava/lang/String;

    .line 1230
    .line 1231
    .line 1232
    move-result-object v1

    .line 1233
    invoke-static {v1}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 1234
    .line 1235
    .line 1236
    move-result-object v1

    .line 1237
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1238
    .line 1239
    .line 1240
    move-result-object v1

    .line 1241
    :goto_4d8
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1242
    .line 1243
    .line 1244
    move-result v2

    .line 1245
    if-eqz v2, :cond_4ed

    .line 1246
    .line 1247
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1248
    .line 1249
    .line 1250
    move-result-object v2

    .line 1251
    check-cast v2, Ljava/lang/String;

    .line 1252
    .line 1253
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->remove(Ljava/lang/String;)Ljava/lang/Object;

    .line 1254
    .line 1255
    .line 1256
    move-object/from16 v4, p7

    .line 1257
    .line 1258
    invoke-virtual {v4, v2}, Lorg/json/JSONObject;->remove(Ljava/lang/String;)Ljava/lang/Object;

    .line 1259
    .line 1260
    .line 1261
    goto :goto_4d8

    .line 1262
    :cond_4ed
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 1263
    .line 1264
    .line 1265
    move-result-object v0

    .line 1266
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1267
    .line 1268
    .line 1269
    return-object v0

    .line 1270
    nop

    .line 1271
    :sswitch_data_4f6
    .sparse-switch
        0x627f95b -> :sswitch_da
        0x17e1d5ed -> :sswitch_ce
        0x17e1d9ae -> :sswitch_c4
        0x3b0e349c -> :sswitch_b9
    .end sparse-switch
.end method

.method public static extractUnprovisionedVnVolteSims(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;
    .registers 6

    .line 1
    invoke-static {p0, p1, p2}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    new-array v0, v0, [C

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/16 v2, 0x2c

    .line 9
    .line 10
    aput-char v2, v0, v1

    .line 11
    .line 12
    invoke-static {p0, v0}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-static {p0}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 23
    .line 24
    .line 25
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    :goto_1c
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_34

    .line 34
    .line 35
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {v2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    goto :goto_1c

    .line 53
    :cond_34
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-static {p0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    new-instance p1, Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 64
    .line 65
    .line 66
    :goto_41
    const/4 p2, 0x2

    .line 67
    if-ge v1, p2, :cond_70

    .line 68
    .line 69
    invoke-static {v1, v0}, Lkotlin/collections/CollectionsKt;->getOrNull(ILjava/util/List;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    check-cast p2, Ljava/lang/String;

    .line 74
    .line 75
    if-nez p2, :cond_4e

    .line 76
    .line 77
    const-string p2, ""

    .line 78
    .line 79
    :cond_4e
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-nez v2, :cond_55

    .line 84
    .line 85
    goto :goto_6d

    .line 86
    :cond_55
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    check-cast v2, Ljava/lang/String;

    .line 91
    .line 92
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->isExactUnprovisionedVolteCireg(Ljava/lang/String;)Z

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-nez v2, :cond_62

    .line 97
    .line 98
    goto :goto_6d

    .line 99
    :cond_62
    add-int/lit8 v2, v1, 0x1

    .line 100
    .line 101
    invoke-static {v2, p2}, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->resolveVnCarrierVolteSim(ILjava/lang/String;)Lcom/xuannguyen/cmtoppo/core/VivoRfUnprovisionedVolteSim;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    if-eqz p2, :cond_6d

    .line 106
    .line 107
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    :cond_6d
    :goto_6d
    add-int/lit8 v1, v1, 0x1

    .line 111
    .line 112
    goto :goto_41

    .line 113
    :cond_70
    return-object p1
.end method

.method public static isExactUnprovisionedVolteCireg(Ljava/lang/String;)Z
    .registers 2

    .line 1
    if-eqz p0, :cond_14

    .line 2
    .line 3
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->EXACT_UNPROVISIONED_CIREG_RE:Lkotlin/text/Regex;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_14

    .line 18
    .line 19
    const/4 p0, 0x1

    .line 20
    return p0

    .line 21
    :cond_14
    const/4 p0, 0x0

    .line 22
    return p0
.end method

.method public static parse(Ljava/lang/String;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;
    .registers 44

    .line 1
    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-static/range {p0 .. p0}, Lkotlin/text/StringsKt;->lineSequence(Ljava/lang/CharSequence;)Lkotlin/io/LinesSequence;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v2}, Lkotlin/io/LinesSequence;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const-string v3, ""

    .line 23
    .line 24
    const/4 v5, 0x0

    .line 25
    const/16 v7, -0x3e7

    .line 26
    .line 27
    move-object v10, v3

    .line 28
    move-object v11, v10

    .line 29
    move-object v12, v11

    .line 30
    move-object/from16 v20, v12

    .line 31
    .line 32
    move-object/from16 v23, v20

    .line 33
    .line 34
    move-object/from16 v32, v23

    .line 35
    .line 36
    move-object/from16 v33, v32

    .line 37
    .line 38
    move-object/from16 v34, v33

    .line 39
    .line 40
    move-object/from16 v35, v34

    .line 41
    .line 42
    move-object/from16 v38, v35

    .line 43
    .line 44
    move-object/from16 v39, v38

    .line 45
    .line 46
    move/from16 v19, v5

    .line 47
    .line 48
    move/from16 v21, v19

    .line 49
    .line 50
    move/from16 v24, v21

    .line 51
    .line 52
    move/from16 v25, v24

    .line 53
    .line 54
    move/from16 v26, v7

    .line 55
    .line 56
    move/from16 v27, v26

    .line 57
    .line 58
    move/from16 v28, v27

    .line 59
    .line 60
    move/from16 v29, v28

    .line 61
    .line 62
    move/from16 v30, v29

    .line 63
    .line 64
    const/4 v7, 0x0

    .line 65
    const/16 v17, 0x0

    .line 66
    .line 67
    const/16 v22, -0x1

    .line 68
    .line 69
    const/16 v31, -0x1

    .line 70
    .line 71
    const/16 v36, -0x1

    .line 72
    .line 73
    const/16 v37, -0x1

    .line 74
    .line 75
    :cond_4a
    :goto_4a
    move-object v8, v2

    .line 76
    check-cast v8, Lkotlin/text/LinesIterator;

    .line 77
    .line 78
    invoke-virtual {v8}, Lkotlin/text/LinesIterator;->hasNext()Z

    .line 79
    .line 80
    .line 81
    move-result v9

    .line 82
    const/16 v13, 0x2c

    .line 83
    .line 84
    const/4 v14, 0x1

    .line 85
    if-eqz v9, :cond_540

    .line 86
    .line 87
    invoke-virtual {v8}, Lkotlin/text/LinesIterator;->next()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v8

    .line 91
    check-cast v8, Ljava/lang/String;

    .line 92
    .line 93
    invoke-static {v8}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 94
    .line 95
    .line 96
    move-result-object v8

    .line 97
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v8

    .line 101
    const-string v9, "sim_operator="

    .line 102
    .line 103
    invoke-static {v8, v9, v5}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 104
    .line 105
    .line 106
    move-result v15

    .line 107
    if-eqz v15, :cond_79

    .line 108
    .line 109
    invoke-static {v9, v8}, Lkotlin/text/StringsKt;->removePrefix(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v8

    .line 113
    invoke-static {v8}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 114
    .line 115
    .line 116
    move-result-object v8

    .line 117
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v10

    .line 121
    goto :goto_4a

    .line 122
    :cond_79
    const-string v9, "cmt_inet_ping_iface="

    .line 123
    .line 124
    invoke-static {v8, v9, v5}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 125
    .line 126
    .line 127
    move-result v15

    .line 128
    if-eqz v15, :cond_96

    .line 129
    .line 130
    invoke-static {v9, v8}, Lkotlin/text/StringsKt;->removePrefix(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v8

    .line 134
    invoke-static {v8}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 135
    .line 136
    .line 137
    move-result-object v8

    .line 138
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v8

    .line 142
    invoke-virtual/range {v20 .. v20}, Ljava/lang/String;->length()I

    .line 143
    .line 144
    .line 145
    move-result v9

    .line 146
    if-nez v9, :cond_4a

    .line 147
    .line 148
    move-object/from16 v20, v8

    .line 149
    .line 150
    goto :goto_4a

    .line 151
    :cond_96
    sget-object v9, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->PING_LOSS_RE:Lkotlin/text/Regex;

    .line 152
    .line 153
    invoke-static {v9, v8}, Lkotlin/text/Regex;->find$default(Lkotlin/text/Regex;Ljava/lang/CharSequence;)Lkotlin/text/MatcherMatchResult;

    .line 154
    .line 155
    .line 156
    move-result-object v9

    .line 157
    if-eqz v9, :cond_c9

    .line 158
    .line 159
    invoke-virtual {v9}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 160
    .line 161
    .line 162
    move-result-object v9

    .line 163
    check-cast v9, Lkotlin/collections/ReversedListReadOnly;

    .line 164
    .line 165
    invoke-virtual {v9, v14}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v9

    .line 169
    check-cast v9, Ljava/lang/String;

    .line 170
    .line 171
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 172
    .line 173
    .line 174
    :try_start_ad
    invoke-static {v9}, Lkotlin/text/StringsKt__StringNumberConversionsJVMKt;->isValidFloat$StringsKt__StringNumberConversionsJVMKt(Ljava/lang/String;)Z

    .line 175
    .line 176
    .line 177
    move-result v15

    .line 178
    if-eqz v15, :cond_bc

    .line 179
    .line 180
    invoke-static {v9}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 181
    .line 182
    .line 183
    move-result-wide v15

    .line 184
    invoke-static/range {v15 .. v16}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 185
    .line 186
    .line 187
    move-result-object v9
    :try_end_bb
    .catch Ljava/lang/NumberFormatException; {:try_start_ad .. :try_end_bb} :catch_bc

    .line 188
    goto :goto_bd

    .line 189
    :catch_bc
    :cond_bc
    const/4 v9, 0x0

    .line 190
    :goto_bd
    if-eqz v9, :cond_c9

    .line 191
    .line 192
    move-object/from16 v16, v7

    .line 193
    .line 194
    invoke-virtual {v9}, Ljava/lang/Double;->doubleValue()D

    .line 195
    .line 196
    .line 197
    move-result-wide v6

    .line 198
    double-to-int v6, v6

    .line 199
    move/from16 v22, v6

    .line 200
    .line 201
    goto :goto_cb

    .line 202
    :cond_c9
    move-object/from16 v16, v7

    .line 203
    .line 204
    :goto_cb
    const-string v6, "NetworkAgentInfo"

    .line 205
    .line 206
    invoke-static {v8, v6, v5}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 207
    .line 208
    .line 209
    move-result v6

    .line 210
    if-eqz v6, :cond_185

    .line 211
    .line 212
    const-string v6, "TRANSPORT_WIFI"

    .line 213
    .line 214
    invoke-static {v8, v6, v5}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 215
    .line 216
    .line 217
    move-result v6

    .line 218
    if-nez v6, :cond_e6

    .line 219
    .line 220
    const-string v6, "Transports: WIFI"

    .line 221
    .line 222
    invoke-static {v8, v6, v5}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 223
    .line 224
    .line 225
    move-result v6

    .line 226
    if-eqz v6, :cond_e4

    .line 227
    .line 228
    goto :goto_e6

    .line 229
    :cond_e4
    move v6, v5

    .line 230
    goto :goto_e7

    .line 231
    :cond_e6
    :goto_e6
    move v6, v14

    .line 232
    :goto_e7
    const-string v7, "TRANSPORT_CELLULAR"

    .line 233
    .line 234
    invoke-static {v8, v7, v5}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 235
    .line 236
    .line 237
    move-result v7

    .line 238
    if-nez v7, :cond_fa

    .line 239
    .line 240
    const-string v7, "Transports: CELLULAR"

    .line 241
    .line 242
    invoke-static {v8, v7, v5}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 243
    .line 244
    .line 245
    move-result v7

    .line 246
    if-eqz v7, :cond_f8

    .line 247
    .line 248
    goto :goto_fa

    .line 249
    :cond_f8
    move v7, v5

    .line 250
    goto :goto_fb

    .line 251
    :cond_fa
    :goto_fa
    move v7, v14

    .line 252
    :goto_fb
    if-eqz v6, :cond_109

    .line 253
    .line 254
    const-string v6, "CONNECTED"

    .line 255
    .line 256
    invoke-static {v8, v6, v5}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 257
    .line 258
    .line 259
    move-result v6

    .line 260
    if-eqz v6, :cond_109

    .line 261
    .line 262
    move/from16 v19, v14

    .line 263
    .line 264
    goto/16 :goto_185

    .line 265
    .line 266
    :cond_109
    if-eqz v7, :cond_185

    .line 267
    .line 268
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->IFACE_RE:Lkotlin/text/Regex;

    .line 269
    .line 270
    invoke-static {v6, v8}, Lkotlin/text/Regex;->find$default(Lkotlin/text/Regex;Ljava/lang/CharSequence;)Lkotlin/text/MatcherMatchResult;

    .line 271
    .line 272
    .line 273
    move-result-object v6

    .line 274
    if-eqz v6, :cond_120

    .line 275
    .line 276
    invoke-virtual {v6}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 277
    .line 278
    .line 279
    move-result-object v6

    .line 280
    check-cast v6, Lkotlin/collections/ReversedListReadOnly;

    .line 281
    .line 282
    invoke-virtual {v6, v14}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v6

    .line 286
    check-cast v6, Ljava/lang/String;

    .line 287
    .line 288
    goto :goto_121

    .line 289
    :cond_120
    const/4 v6, 0x0

    .line 290
    :goto_121
    if-nez v6, :cond_124

    .line 291
    .line 292
    move-object v6, v3

    .line 293
    :cond_124
    const-string v7, "VALIDATED"

    .line 294
    .line 295
    invoke-static {v8, v7, v5}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 296
    .line 297
    .line 298
    move-result v7

    .line 299
    if-eqz v7, :cond_136

    .line 300
    .line 301
    const-string v7, "NOT_VALIDATED"

    .line 302
    .line 303
    invoke-static {v8, v7, v5}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 304
    .line 305
    .line 306
    move-result v7

    .line 307
    if-nez v7, :cond_136

    .line 308
    .line 309
    move v7, v14

    .line 310
    goto :goto_137

    .line 311
    :cond_136
    move v7, v5

    .line 312
    :goto_137
    const-string v9, "extra: ims"

    .line 313
    .line 314
    invoke-static {v8, v9, v14}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 315
    .line 316
    .line 317
    move-result v9

    .line 318
    const-string v15, "INTERNET"

    .line 319
    .line 320
    if-nez v9, :cond_152

    .line 321
    .line 322
    const-string v9, "IMS"

    .line 323
    .line 324
    invoke-static {v8, v9, v5}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 325
    .line 326
    .line 327
    move-result v9

    .line 328
    if-eqz v9, :cond_150

    .line 329
    .line 330
    invoke-static {v8, v15, v5}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 331
    .line 332
    .line 333
    move-result v9

    .line 334
    if-nez v9, :cond_150

    .line 335
    .line 336
    goto :goto_152

    .line 337
    :cond_150
    move v9, v5

    .line 338
    goto :goto_153

    .line 339
    :cond_152
    :goto_152
    move v9, v14

    .line 340
    :goto_153
    if-nez v9, :cond_165

    .line 341
    .line 342
    const-string v4, "extra: v-internet"

    .line 343
    .line 344
    invoke-static {v8, v4, v14}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 345
    .line 346
    .line 347
    move-result v4

    .line 348
    if-nez v4, :cond_163

    .line 349
    .line 350
    invoke-static {v8, v15, v5}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 351
    .line 352
    .line 353
    move-result v4

    .line 354
    if-eqz v4, :cond_165

    .line 355
    .line 356
    :cond_163
    move v4, v14

    .line 357
    goto :goto_166

    .line 358
    :cond_165
    move v4, v5

    .line 359
    :goto_166
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 360
    .line 361
    .line 362
    move-result v15

    .line 363
    if-lez v15, :cond_185

    .line 364
    .line 365
    if-eqz v9, :cond_179

    .line 366
    .line 367
    invoke-virtual/range {v23 .. v23}, Ljava/lang/String;->length()I

    .line 368
    .line 369
    .line 370
    move-result v9

    .line 371
    if-nez v9, :cond_179

    .line 372
    .line 373
    move-object/from16 v23, v6

    .line 374
    .line 375
    move/from16 v24, v7

    .line 376
    .line 377
    goto :goto_185

    .line 378
    :cond_179
    if-eqz v4, :cond_185

    .line 379
    .line 380
    invoke-virtual/range {v20 .. v20}, Ljava/lang/String;->length()I

    .line 381
    .line 382
    .line 383
    move-result v4

    .line 384
    if-nez v4, :cond_185

    .line 385
    .line 386
    move-object/from16 v20, v6

    .line 387
    .line 388
    move/from16 v21, v7

    .line 389
    .line 390
    :cond_185
    :goto_185
    const-string v4, "DSRS-"

    .line 391
    .line 392
    invoke-static {v8, v4, v5}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 393
    .line 394
    .line 395
    move-result v4

    .line 396
    if-nez v4, :cond_19d

    .line 397
    .line 398
    const-string v4, "DSRM-"

    .line 399
    .line 400
    invoke-static {v8, v4, v5}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 401
    .line 402
    .line 403
    move-result v4

    .line 404
    if-nez v4, :cond_19d

    .line 405
    .line 406
    const-string v4, "Recovered: false"

    .line 407
    .line 408
    invoke-static {v8, v4, v5}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 409
    .line 410
    .line 411
    move-result v4

    .line 412
    if-eqz v4, :cond_19f

    .line 413
    .line 414
    :cond_19d
    add-int/lit8 v25, v25, 0x1

    .line 415
    .line 416
    :cond_19f
    const-string v4, "+EDMFAPP:"

    .line 417
    .line 418
    invoke-static {v8, v4, v5}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 419
    .line 420
    .line 421
    move-result v4

    .line 422
    if-eqz v4, :cond_2d2

    .line 423
    .line 424
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->JSON_FIELD_RE:Lkotlin/text/Regex;

    .line 425
    .line 426
    invoke-static {v4, v8}, Lkotlin/text/Regex;->findAll$default(Lkotlin/text/Regex;Ljava/lang/CharSequence;)Lkotlin/sequences/GeneratorSequence;

    .line 427
    .line 428
    .line 429
    move-result-object v4

    .line 430
    invoke-virtual {v4}, Lkotlin/sequences/GeneratorSequence;->iterator()Ljava/util/Iterator;

    .line 431
    .line 432
    .line 433
    move-result-object v4

    .line 434
    :cond_1b1
    :goto_1b1
    move-object v6, v4

    .line 435
    check-cast v6, Lkotlin/sequences/SubSequence$iterator$1;

    .line 436
    .line 437
    invoke-virtual {v6}, Lkotlin/sequences/SubSequence$iterator$1;->hasNext()Z

    .line 438
    .line 439
    .line 440
    move-result v7

    .line 441
    if-eqz v7, :cond_2d2

    .line 442
    .line 443
    invoke-virtual {v6}, Lkotlin/sequences/SubSequence$iterator$1;->next()Ljava/lang/Object;

    .line 444
    .line 445
    .line 446
    move-result-object v6

    .line 447
    check-cast v6, Lkotlin/text/MatcherMatchResult;

    .line 448
    .line 449
    invoke-virtual {v6}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 450
    .line 451
    .line 452
    move-result-object v7

    .line 453
    check-cast v7, Lkotlin/collections/ReversedListReadOnly;

    .line 454
    .line 455
    invoke-virtual {v7, v14}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 456
    .line 457
    .line 458
    move-result-object v7

    .line 459
    check-cast v7, Ljava/lang/String;

    .line 460
    .line 461
    invoke-virtual {v6}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 462
    .line 463
    .line 464
    move-result-object v6

    .line 465
    check-cast v6, Lkotlin/collections/ReversedListReadOnly;

    .line 466
    .line 467
    const/4 v9, 0x2

    .line 468
    invoke-virtual {v6, v9}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 469
    .line 470
    .line 471
    move-result-object v6

    .line 472
    check-cast v6, Ljava/lang/String;

    .line 473
    .line 474
    invoke-static {v6}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 475
    .line 476
    .line 477
    move-result-object v6

    .line 478
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object v6

    .line 482
    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    .line 483
    .line 484
    .line 485
    move-result v9

    .line 486
    const/16 v15, 0x40

    .line 487
    .line 488
    sparse-switch v9, :sswitch_data_62a

    .line 489
    .line 490
    .line 491
    goto :goto_1b1

    .line 492
    :sswitch_1eb
    const-string v9, "mmfail_e"

    .line 493
    .line 494
    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 495
    .line 496
    .line 497
    move-result v7

    .line 498
    if-nez v7, :cond_1f4

    .line 499
    .line 500
    goto :goto_1b1

    .line 501
    :cond_1f4
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 502
    .line 503
    .line 504
    move-result v7

    .line 505
    if-lez v7, :cond_1b1

    .line 506
    .line 507
    invoke-static {v15, v6}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    .line 508
    .line 509
    .line 510
    move-result-object v33

    .line 511
    goto :goto_1b1

    .line 512
    :sswitch_1ff
    const-string v9, "RSRP"

    .line 513
    .line 514
    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 515
    .line 516
    .line 517
    move-result v7

    .line 518
    if-nez v7, :cond_208

    .line 519
    .line 520
    goto :goto_1b1

    .line 521
    :cond_208
    invoke-static {v6}, Lkotlin/text/StringsKt__StringsJVMKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    .line 522
    .line 523
    .line 524
    move-result-object v6

    .line 525
    if-eqz v6, :cond_1b1

    .line 526
    .line 527
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 528
    .line 529
    .line 530
    move-result v6

    .line 531
    move/from16 v26, v6

    .line 532
    .line 533
    goto :goto_1b1

    .line 534
    :sswitch_215
    const-string v9, "target_txPwr"

    .line 535
    .line 536
    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 537
    .line 538
    .line 539
    move-result v7

    .line 540
    if-nez v7, :cond_21e

    .line 541
    .line 542
    goto :goto_1b1

    .line 543
    :cond_21e
    invoke-static {v6}, Lkotlin/text/StringsKt__StringsJVMKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    .line 544
    .line 545
    .line 546
    move-result-object v6

    .line 547
    if-eqz v6, :cond_1b1

    .line 548
    .line 549
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 550
    .line 551
    .line 552
    move-result v6

    .line 553
    move/from16 v30, v6

    .line 554
    .line 555
    goto :goto_1b1

    .line 556
    :sswitch_22b
    const-string v9, "rxC1_rsrp"

    .line 557
    .line 558
    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 559
    .line 560
    .line 561
    move-result v7

    .line 562
    if-nez v7, :cond_235

    .line 563
    .line 564
    goto/16 :goto_1b1

    .line 565
    .line 566
    :cond_235
    invoke-static {v6}, Lkotlin/text/StringsKt__StringsJVMKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    .line 567
    .line 568
    .line 569
    move-result-object v6

    .line 570
    if-eqz v6, :cond_1b1

    .line 571
    .line 572
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 573
    .line 574
    .line 575
    move-result v6

    .line 576
    move/from16 v28, v6

    .line 577
    .line 578
    goto/16 :goto_1b1

    .line 579
    .line 580
    :sswitch_243
    const-string v9, "rxC0_rsrp"

    .line 581
    .line 582
    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 583
    .line 584
    .line 585
    move-result v7

    .line 586
    if-nez v7, :cond_24d

    .line 587
    .line 588
    goto/16 :goto_1b1

    .line 589
    .line 590
    :cond_24d
    invoke-static {v6}, Lkotlin/text/StringsKt__StringsJVMKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    .line 591
    .line 592
    .line 593
    move-result-object v6

    .line 594
    if-eqz v6, :cond_1b1

    .line 595
    .line 596
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 597
    .line 598
    .line 599
    move-result v6

    .line 600
    move/from16 v27, v6

    .line 601
    .line 602
    goto/16 :goto_1b1

    .line 603
    .line 604
    :sswitch_25b
    const-string v9, "fbrx_delta"

    .line 605
    .line 606
    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 607
    .line 608
    .line 609
    move-result v7

    .line 610
    if-nez v7, :cond_265

    .line 611
    .line 612
    goto/16 :goto_1b1

    .line 613
    .line 614
    :cond_265
    new-array v7, v14, [C

    .line 615
    .line 616
    aput-char v13, v7, v5

    .line 617
    .line 618
    invoke-static {v6, v7}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 619
    .line 620
    .line 621
    move-result-object v6

    .line 622
    new-instance v7, Ljava/util/ArrayList;

    .line 623
    .line 624
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 625
    .line 626
    .line 627
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 628
    .line 629
    .line 630
    move-result-object v6

    .line 631
    :cond_276
    :goto_276
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 632
    .line 633
    .line 634
    move-result v9

    .line 635
    if-eqz v9, :cond_294

    .line 636
    .line 637
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 638
    .line 639
    .line 640
    move-result-object v9

    .line 641
    check-cast v9, Ljava/lang/String;

    .line 642
    .line 643
    invoke-static {v9}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 644
    .line 645
    .line 646
    move-result-object v9

    .line 647
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 648
    .line 649
    .line 650
    move-result-object v9

    .line 651
    invoke-static {v9}, Lkotlin/text/StringsKt__StringsJVMKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    .line 652
    .line 653
    .line 654
    move-result-object v9

    .line 655
    if-eqz v9, :cond_276

    .line 656
    .line 657
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 658
    .line 659
    .line 660
    goto :goto_276

    .line 661
    :cond_294
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->maxOrNull(Ljava/util/List;)Ljava/lang/Comparable;

    .line 662
    .line 663
    .line 664
    move-result-object v6

    .line 665
    check-cast v6, Ljava/lang/Integer;

    .line 666
    .line 667
    if-eqz v6, :cond_1b1

    .line 668
    .line 669
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 670
    .line 671
    .line 672
    move-result v6

    .line 673
    move/from16 v31, v6

    .line 674
    .line 675
    goto/16 :goto_1b1

    .line 676
    .line 677
    :sswitch_2a4
    const-string v9, "n1_dis"

    .line 678
    .line 679
    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 680
    .line 681
    .line 682
    move-result v7

    .line 683
    if-nez v7, :cond_2ae

    .line 684
    .line 685
    goto/16 :goto_1b1

    .line 686
    .line 687
    :cond_2ae
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 688
    .line 689
    .line 690
    move-result v7

    .line 691
    if-lez v7, :cond_1b1

    .line 692
    .line 693
    invoke-static {v15, v6}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    .line 694
    .line 695
    .line 696
    move-result-object v32

    .line 697
    goto/16 :goto_1b1

    .line 698
    .line 699
    :sswitch_2ba
    const-string v9, "SINR_10"

    .line 700
    .line 701
    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 702
    .line 703
    .line 704
    move-result v7

    .line 705
    if-nez v7, :cond_2c4

    .line 706
    .line 707
    goto/16 :goto_1b1

    .line 708
    .line 709
    :cond_2c4
    invoke-static {v6}, Lkotlin/text/StringsKt__StringsJVMKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    .line 710
    .line 711
    .line 712
    move-result-object v6

    .line 713
    if-eqz v6, :cond_1b1

    .line 714
    .line 715
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 716
    .line 717
    .line 718
    move-result v6

    .line 719
    move/from16 v29, v6

    .line 720
    .line 721
    goto/16 :goto_1b1

    .line 722
    .line 723
    :cond_2d2
    const-string v4, "RILJ"

    .line 724
    .line 725
    invoke-static {v8, v4, v5}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 726
    .line 727
    .line 728
    move-result v4

    .line 729
    if-eqz v4, :cond_2ea

    .line 730
    .line 731
    const-string v4, "[SUB1]"

    .line 732
    .line 733
    invoke-static {v8, v4, v5}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 734
    .line 735
    .line 736
    move-result v4

    .line 737
    if-nez v4, :cond_2fd

    .line 738
    .line 739
    const-string v4, "[1]"

    .line 740
    .line 741
    invoke-static {v8, v4, v5}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 742
    .line 743
    .line 744
    move-result v4

    .line 745
    if-nez v4, :cond_2fd

    .line 746
    .line 747
    :cond_2ea
    const-string v4, "AT_2"

    .line 748
    .line 749
    invoke-static {v8, v4, v5}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 750
    .line 751
    .line 752
    move-result v4

    .line 753
    if-nez v4, :cond_2fd

    .line 754
    .line 755
    const-string v4, "SIM2"

    .line 756
    .line 757
    invoke-static {v8, v4, v5}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 758
    .line 759
    .line 760
    move-result v4

    .line 761
    if-eqz v4, :cond_2fb

    .line 762
    .line 763
    goto :goto_2fd

    .line 764
    :cond_2fb
    move v4, v5

    .line 765
    goto :goto_2fe

    .line 766
    :cond_2fd
    :goto_2fd
    move v4, v14

    .line 767
    :goto_2fe
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->ERAT_LOG_RE:Lkotlin/text/Regex;

    .line 768
    .line 769
    invoke-static {v6, v8}, Lkotlin/text/Regex;->find$default(Lkotlin/text/Regex;Ljava/lang/CharSequence;)Lkotlin/text/MatcherMatchResult;

    .line 770
    .line 771
    .line 772
    move-result-object v6

    .line 773
    if-eqz v6, :cond_327

    .line 774
    .line 775
    invoke-virtual {v6}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 776
    .line 777
    .line 778
    move-result-object v6

    .line 779
    check-cast v6, Lkotlin/collections/ReversedListReadOnly;

    .line 780
    .line 781
    invoke-virtual {v6, v14}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 782
    .line 783
    .line 784
    move-result-object v6

    .line 785
    check-cast v6, Ljava/lang/String;

    .line 786
    .line 787
    invoke-static {v6}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 788
    .line 789
    .line 790
    move-result-object v6

    .line 791
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 792
    .line 793
    .line 794
    move-result-object v6

    .line 795
    const-string v7, "+ERAT: "

    .line 796
    .line 797
    invoke-static {v7, v6}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 798
    .line 799
    .line 800
    move-result-object v6

    .line 801
    if-eqz v4, :cond_325

    .line 802
    .line 803
    move-object/from16 v35, v6

    .line 804
    .line 805
    goto :goto_327

    .line 806
    :cond_325
    move-object/from16 v34, v6

    .line 807
    .line 808
    :cond_327
    :goto_327
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->E5GOPT_LOG_RE:Lkotlin/text/Regex;

    .line 809
    .line 810
    invoke-static {v6, v8}, Lkotlin/text/Regex;->find$default(Lkotlin/text/Regex;Ljava/lang/CharSequence;)Lkotlin/text/MatcherMatchResult;

    .line 811
    .line 812
    .line 813
    move-result-object v6

    .line 814
    if-eqz v6, :cond_350

    .line 815
    .line 816
    invoke-virtual {v6}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 817
    .line 818
    .line 819
    move-result-object v6

    .line 820
    check-cast v6, Lkotlin/collections/ReversedListReadOnly;

    .line 821
    .line 822
    invoke-virtual {v6, v14}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 823
    .line 824
    .line 825
    move-result-object v6

    .line 826
    check-cast v6, Ljava/lang/String;

    .line 827
    .line 828
    invoke-static {v6}, Lkotlin/text/StringsKt__StringsJVMKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    .line 829
    .line 830
    .line 831
    move-result-object v6

    .line 832
    if-eqz v6, :cond_346

    .line 833
    .line 834
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 835
    .line 836
    .line 837
    move-result v6

    .line 838
    goto :goto_347

    .line 839
    :cond_346
    const/4 v6, -0x1

    .line 840
    :goto_347
    if-ltz v6, :cond_350

    .line 841
    .line 842
    if-eqz v4, :cond_34e

    .line 843
    .line 844
    move/from16 v37, v6

    .line 845
    .line 846
    goto :goto_350

    .line 847
    :cond_34e
    move/from16 v36, v6

    .line 848
    .line 849
    :cond_350
    :goto_350
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->CIREG_LOG_RE:Lkotlin/text/Regex;

    .line 850
    .line 851
    invoke-static {v6, v8}, Lkotlin/text/Regex;->find$default(Lkotlin/text/Regex;Ljava/lang/CharSequence;)Lkotlin/text/MatcherMatchResult;

    .line 852
    .line 853
    .line 854
    move-result-object v6

    .line 855
    if-eqz v6, :cond_373

    .line 856
    .line 857
    invoke-virtual {v6}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 858
    .line 859
    .line 860
    move-result-object v6

    .line 861
    check-cast v6, Lkotlin/collections/ReversedListReadOnly;

    .line 862
    .line 863
    invoke-virtual {v6, v14}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 864
    .line 865
    .line 866
    move-result-object v6

    .line 867
    check-cast v6, Ljava/lang/String;

    .line 868
    .line 869
    invoke-static {v6}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 870
    .line 871
    .line 872
    move-result-object v6

    .line 873
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 874
    .line 875
    .line 876
    move-result-object v6

    .line 877
    if-eqz v4, :cond_371

    .line 878
    .line 879
    move-object/from16 v39, v6

    .line 880
    .line 881
    goto :goto_373

    .line 882
    :cond_371
    move-object/from16 v38, v6

    .line 883
    .line 884
    :cond_373
    :goto_373
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->VOICE_REG_RE:Lkotlin/text/Regex;

    .line 885
    .line 886
    invoke-static {v4, v8}, Lkotlin/text/Regex;->find$default(Lkotlin/text/Regex;Ljava/lang/CharSequence;)Lkotlin/text/MatcherMatchResult;

    .line 887
    .line 888
    .line 889
    move-result-object v4

    .line 890
    const-string v6, "IN_SERVICE"

    .line 891
    .line 892
    if-eqz v4, :cond_397

    .line 893
    .line 894
    invoke-virtual {v4}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 895
    .line 896
    .line 897
    move-result-object v4

    .line 898
    check-cast v4, Lkotlin/collections/ReversedListReadOnly;

    .line 899
    .line 900
    invoke-virtual {v4, v14}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 901
    .line 902
    .line 903
    move-result-object v4

    .line 904
    check-cast v4, Ljava/lang/String;

    .line 905
    .line 906
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 907
    .line 908
    .line 909
    move-result v7

    .line 910
    if-nez v7, :cond_390

    .line 911
    .line 912
    goto :goto_396

    .line 913
    :cond_390
    invoke-static {v4, v6, v14}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 914
    .line 915
    .line 916
    move-result v7

    .line 917
    if-eqz v7, :cond_397

    .line 918
    .line 919
    :goto_396
    move-object v11, v4

    .line 920
    :cond_397
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->DATA_REG_RE:Lkotlin/text/Regex;

    .line 921
    .line 922
    invoke-static {v4, v8}, Lkotlin/text/Regex;->find$default(Lkotlin/text/Regex;Ljava/lang/CharSequence;)Lkotlin/text/MatcherMatchResult;

    .line 923
    .line 924
    .line 925
    move-result-object v4

    .line 926
    if-eqz v4, :cond_3b9

    .line 927
    .line 928
    invoke-virtual {v4}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 929
    .line 930
    .line 931
    move-result-object v4

    .line 932
    check-cast v4, Lkotlin/collections/ReversedListReadOnly;

    .line 933
    .line 934
    invoke-virtual {v4, v14}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 935
    .line 936
    .line 937
    move-result-object v4

    .line 938
    check-cast v4, Ljava/lang/String;

    .line 939
    .line 940
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 941
    .line 942
    .line 943
    move-result v7

    .line 944
    if-nez v7, :cond_3b2

    .line 945
    .line 946
    goto :goto_3b8

    .line 947
    :cond_3b2
    invoke-static {v4, v6, v14}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 948
    .line 949
    .line 950
    move-result v6

    .line 951
    if-eqz v6, :cond_3b9

    .line 952
    .line 953
    :goto_3b8
    move-object v12, v4

    .line 954
    :cond_3b9
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->LTE_BANDS_RE:Lkotlin/text/Regex;

    .line 955
    .line 956
    invoke-static {v4, v8}, Lkotlin/text/Regex;->findAll$default(Lkotlin/text/Regex;Ljava/lang/CharSequence;)Lkotlin/sequences/GeneratorSequence;

    .line 957
    .line 958
    .line 959
    move-result-object v4

    .line 960
    invoke-virtual {v4}, Lkotlin/sequences/GeneratorSequence;->iterator()Ljava/util/Iterator;

    .line 961
    .line 962
    .line 963
    move-result-object v4

    .line 964
    :goto_3c3
    move-object v6, v4

    .line 965
    check-cast v6, Lkotlin/sequences/SubSequence$iterator$1;

    .line 966
    .line 967
    invoke-virtual {v6}, Lkotlin/sequences/SubSequence$iterator$1;->hasNext()Z

    .line 968
    .line 969
    .line 970
    move-result v7

    .line 971
    if-eqz v7, :cond_452

    .line 972
    .line 973
    invoke-virtual {v6}, Lkotlin/sequences/SubSequence$iterator$1;->next()Ljava/lang/Object;

    .line 974
    .line 975
    .line 976
    move-result-object v6

    .line 977
    check-cast v6, Lkotlin/text/MatcherMatchResult;

    .line 978
    .line 979
    invoke-virtual {v6}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 980
    .line 981
    .line 982
    move-result-object v6

    .line 983
    check-cast v6, Lkotlin/collections/ReversedListReadOnly;

    .line 984
    .line 985
    invoke-virtual {v6, v14}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 986
    .line 987
    .line 988
    move-result-object v6

    .line 989
    check-cast v6, Ljava/lang/CharSequence;

    .line 990
    .line 991
    new-array v7, v14, [C

    .line 992
    .line 993
    aput-char v13, v7, v5

    .line 994
    .line 995
    invoke-static {v6, v7}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 996
    .line 997
    .line 998
    move-result-object v6

    .line 999
    new-instance v7, Ljava/util/ArrayList;

    .line 1000
    .line 1001
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 1002
    .line 1003
    .line 1004
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1005
    .line 1006
    .line 1007
    move-result-object v6

    .line 1008
    :cond_3ef
    :goto_3ef
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 1009
    .line 1010
    .line 1011
    move-result v9

    .line 1012
    if-eqz v9, :cond_40d

    .line 1013
    .line 1014
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1015
    .line 1016
    .line 1017
    move-result-object v9

    .line 1018
    check-cast v9, Ljava/lang/String;

    .line 1019
    .line 1020
    invoke-static {v9}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1021
    .line 1022
    .line 1023
    move-result-object v9

    .line 1024
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1025
    .line 1026
    .line 1027
    move-result-object v9

    .line 1028
    invoke-static {v9}, Lkotlin/text/StringsKt__StringsJVMKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    .line 1029
    .line 1030
    .line 1031
    move-result-object v9

    .line 1032
    if-eqz v9, :cond_3ef

    .line 1033
    .line 1034
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1035
    .line 1036
    .line 1037
    goto :goto_3ef

    .line 1038
    :cond_40d
    new-instance v6, Ljava/util/ArrayList;

    .line 1039
    .line 1040
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 1041
    .line 1042
    .line 1043
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 1044
    .line 1045
    .line 1046
    move-result v9

    .line 1047
    move v15, v5

    .line 1048
    :goto_417
    if-ge v15, v9, :cond_431

    .line 1049
    .line 1050
    move/from16 v40, v13

    .line 1051
    .line 1052
    invoke-virtual {v7, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1053
    .line 1054
    .line 1055
    move-result-object v13

    .line 1056
    add-int/lit8 v15, v15, 0x1

    .line 1057
    .line 1058
    move-object/from16 v41, v13

    .line 1059
    .line 1060
    check-cast v41, Ljava/lang/Number;

    .line 1061
    .line 1062
    invoke-virtual/range {v41 .. v41}, Ljava/lang/Number;->intValue()I

    .line 1063
    .line 1064
    .line 1065
    move-result v41

    .line 1066
    if-lez v41, :cond_42e

    .line 1067
    .line 1068
    invoke-virtual {v6, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1069
    .line 1070
    .line 1071
    :cond_42e
    move/from16 v13, v40

    .line 1072
    .line 1073
    goto :goto_417

    .line 1074
    :cond_431
    move/from16 v40, v13

    .line 1075
    .line 1076
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 1077
    .line 1078
    .line 1079
    move-result v7

    .line 1080
    move v9, v5

    .line 1081
    :goto_438
    if-ge v9, v7, :cond_44e

    .line 1082
    .line 1083
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1084
    .line 1085
    .line 1086
    move-result-object v13

    .line 1087
    add-int/lit8 v9, v9, 0x1

    .line 1088
    .line 1089
    check-cast v13, Ljava/lang/Number;

    .line 1090
    .line 1091
    invoke-virtual {v13}, Ljava/lang/Number;->intValue()I

    .line 1092
    .line 1093
    .line 1094
    move-result v13

    .line 1095
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1096
    .line 1097
    .line 1098
    move-result-object v13

    .line 1099
    invoke-virtual {v0, v13}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 1100
    .line 1101
    .line 1102
    goto :goto_438

    .line 1103
    :cond_44e
    move/from16 v13, v40

    .line 1104
    .line 1105
    goto/16 :goto_3c3

    .line 1106
    .line 1107
    :cond_452
    move/from16 v40, v13

    .line 1108
    .line 1109
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->NR_BANDS_RE:Lkotlin/text/Regex;

    .line 1110
    .line 1111
    invoke-static {v4, v8}, Lkotlin/text/Regex;->findAll$default(Lkotlin/text/Regex;Ljava/lang/CharSequence;)Lkotlin/sequences/GeneratorSequence;

    .line 1112
    .line 1113
    .line 1114
    move-result-object v4

    .line 1115
    invoke-virtual {v4}, Lkotlin/sequences/GeneratorSequence;->iterator()Ljava/util/Iterator;

    .line 1116
    .line 1117
    .line 1118
    move-result-object v4

    .line 1119
    :cond_45e
    move-object v6, v4

    .line 1120
    check-cast v6, Lkotlin/sequences/SubSequence$iterator$1;

    .line 1121
    .line 1122
    invoke-virtual {v6}, Lkotlin/sequences/SubSequence$iterator$1;->hasNext()Z

    .line 1123
    .line 1124
    .line 1125
    move-result v7

    .line 1126
    if-eqz v7, :cond_4e3

    .line 1127
    .line 1128
    invoke-virtual {v6}, Lkotlin/sequences/SubSequence$iterator$1;->next()Ljava/lang/Object;

    .line 1129
    .line 1130
    .line 1131
    move-result-object v6

    .line 1132
    check-cast v6, Lkotlin/text/MatcherMatchResult;

    .line 1133
    .line 1134
    invoke-virtual {v6}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 1135
    .line 1136
    .line 1137
    move-result-object v6

    .line 1138
    check-cast v6, Lkotlin/collections/ReversedListReadOnly;

    .line 1139
    .line 1140
    invoke-virtual {v6, v14}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 1141
    .line 1142
    .line 1143
    move-result-object v6

    .line 1144
    check-cast v6, Ljava/lang/CharSequence;

    .line 1145
    .line 1146
    new-array v7, v14, [C

    .line 1147
    .line 1148
    aput-char v40, v7, v5

    .line 1149
    .line 1150
    invoke-static {v6, v7}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 1151
    .line 1152
    .line 1153
    move-result-object v6

    .line 1154
    new-instance v7, Ljava/util/ArrayList;

    .line 1155
    .line 1156
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 1157
    .line 1158
    .line 1159
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1160
    .line 1161
    .line 1162
    move-result-object v6

    .line 1163
    :cond_48a
    :goto_48a
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 1164
    .line 1165
    .line 1166
    move-result v9

    .line 1167
    if-eqz v9, :cond_4a8

    .line 1168
    .line 1169
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1170
    .line 1171
    .line 1172
    move-result-object v9

    .line 1173
    check-cast v9, Ljava/lang/String;

    .line 1174
    .line 1175
    invoke-static {v9}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1176
    .line 1177
    .line 1178
    move-result-object v9

    .line 1179
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1180
    .line 1181
    .line 1182
    move-result-object v9

    .line 1183
    invoke-static {v9}, Lkotlin/text/StringsKt__StringsJVMKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    .line 1184
    .line 1185
    .line 1186
    move-result-object v9

    .line 1187
    if-eqz v9, :cond_48a

    .line 1188
    .line 1189
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1190
    .line 1191
    .line 1192
    goto :goto_48a

    .line 1193
    :cond_4a8
    new-instance v6, Ljava/util/ArrayList;

    .line 1194
    .line 1195
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 1196
    .line 1197
    .line 1198
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 1199
    .line 1200
    .line 1201
    move-result v9

    .line 1202
    move v13, v5

    .line 1203
    :cond_4b2
    :goto_4b2
    if-ge v13, v9, :cond_4c8

    .line 1204
    .line 1205
    invoke-virtual {v7, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1206
    .line 1207
    .line 1208
    move-result-object v15

    .line 1209
    add-int/lit8 v13, v13, 0x1

    .line 1210
    .line 1211
    move-object/from16 v41, v15

    .line 1212
    .line 1213
    check-cast v41, Ljava/lang/Number;

    .line 1214
    .line 1215
    invoke-virtual/range {v41 .. v41}, Ljava/lang/Number;->intValue()I

    .line 1216
    .line 1217
    .line 1218
    move-result v41

    .line 1219
    if-lez v41, :cond_4b2

    .line 1220
    .line 1221
    invoke-virtual {v6, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1222
    .line 1223
    .line 1224
    goto :goto_4b2

    .line 1225
    :cond_4c8
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 1226
    .line 1227
    .line 1228
    move-result v7

    .line 1229
    move v9, v5

    .line 1230
    :goto_4cd
    if-ge v9, v7, :cond_45e

    .line 1231
    .line 1232
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1233
    .line 1234
    .line 1235
    move-result-object v13

    .line 1236
    add-int/lit8 v9, v9, 0x1

    .line 1237
    .line 1238
    check-cast v13, Ljava/lang/Number;

    .line 1239
    .line 1240
    invoke-virtual {v13}, Ljava/lang/Number;->intValue()I

    .line 1241
    .line 1242
    .line 1243
    move-result v13

    .line 1244
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1245
    .line 1246
    .line 1247
    move-result-object v13

    .line 1248
    invoke-virtual {v1, v13}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 1249
    .line 1250
    .line 1251
    goto :goto_4cd

    .line 1252
    :cond_4e3
    const-string v4, "mImsMmTelRegistrationState"

    .line 1253
    .line 1254
    invoke-static {v8, v4, v14}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 1255
    .line 1256
    .line 1257
    move-result v4

    .line 1258
    const-string v6, "IMS_REGISTERED"

    .line 1259
    .line 1260
    if-nez v4, :cond_4f7

    .line 1261
    .line 1262
    invoke-static {v8, v6, v5}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 1263
    .line 1264
    .line 1265
    move-result v4

    .line 1266
    if-eqz v4, :cond_4f4

    .line 1267
    .line 1268
    goto :goto_4f7

    .line 1269
    :cond_4f4
    move-object/from16 v7, v16

    .line 1270
    .line 1271
    goto :goto_51c

    .line 1272
    :cond_4f7
    :goto_4f7
    invoke-static {v8, v6, v14}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 1273
    .line 1274
    .line 1275
    move-result v4

    .line 1276
    const-string v6, "NOT_REGISTERED"

    .line 1277
    .line 1278
    if-eqz v4, :cond_509

    .line 1279
    .line 1280
    invoke-static {v8, v6, v14}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 1281
    .line 1282
    .line 1283
    move-result v4

    .line 1284
    if-nez v4, :cond_509

    .line 1285
    .line 1286
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 1287
    .line 1288
    :goto_507
    move-object v7, v4

    .line 1289
    goto :goto_51c

    .line 1290
    :cond_509
    invoke-static {v8, v6, v14}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 1291
    .line 1292
    .line 1293
    move-result v4

    .line 1294
    if-eqz v4, :cond_4f4

    .line 1295
    .line 1296
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 1297
    .line 1298
    move-object/from16 v7, v16

    .line 1299
    .line 1300
    invoke-static {v7, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1301
    .line 1302
    .line 1303
    move-result v4

    .line 1304
    if-nez v4, :cond_51c

    .line 1305
    .line 1306
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1307
    .line 1308
    goto :goto_507

    .line 1309
    :cond_51c
    :goto_51c
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->VOPS_RE:Lkotlin/text/Regex;

    .line 1310
    .line 1311
    invoke-static {v4, v8}, Lkotlin/text/Regex;->find$default(Lkotlin/text/Regex;Ljava/lang/CharSequence;)Lkotlin/text/MatcherMatchResult;

    .line 1312
    .line 1313
    .line 1314
    move-result-object v4

    .line 1315
    if-eqz v4, :cond_4a

    .line 1316
    .line 1317
    invoke-virtual {v4}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 1318
    .line 1319
    .line 1320
    move-result-object v4

    .line 1321
    check-cast v4, Lkotlin/collections/ReversedListReadOnly;

    .line 1322
    .line 1323
    invoke-virtual {v4, v14}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 1324
    .line 1325
    .line 1326
    move-result-object v4

    .line 1327
    check-cast v4, Ljava/lang/String;

    .line 1328
    .line 1329
    const-string v6, "true"

    .line 1330
    .line 1331
    invoke-static {v4, v6}, Lkotlin/text/StringsKt__StringsJVMKt;->equals(Ljava/lang/String;Ljava/lang/String;)Z

    .line 1332
    .line 1333
    .line 1334
    move-result v4

    .line 1335
    if-eqz v17, :cond_53a

    .line 1336
    .line 1337
    if-eqz v4, :cond_4a

    .line 1338
    .line 1339
    :cond_53a
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1340
    .line 1341
    .line 1342
    move-result-object v17

    .line 1343
    goto/16 :goto_4a

    .line 1344
    .line 1345
    :cond_540
    move/from16 v40, v13

    .line 1346
    .line 1347
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/GeneratedOemPolicy;->VIVO_RF_UPGRADE_POLICIES:Ljava/util/Map;

    .line 1348
    .line 1349
    move-object/from16 v9, p1

    .line 1350
    .line 1351
    invoke-interface {v2, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1352
    .line 1353
    .line 1354
    move-result-object v2

    .line 1355
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoRfUpgradePolicy;

    .line 1356
    .line 1357
    sget-object v3, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 1358
    .line 1359
    if-eqz v2, :cond_555

    .line 1360
    .line 1361
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->toSet(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 1362
    .line 1363
    .line 1364
    move-result-object v4

    .line 1365
    goto :goto_556

    .line 1366
    :cond_555
    const/4 v4, 0x0

    .line 1367
    :goto_556
    if-nez v4, :cond_55a

    .line 1368
    .line 1369
    sget-object v4, Lkotlin/collections/EmptySet;->INSTANCE:Lkotlin/collections/EmptySet;

    .line 1370
    .line 1371
    :cond_55a
    if-eqz v2, :cond_55e

    .line 1372
    .line 1373
    move-object v6, v3

    .line 1374
    goto :goto_55f

    .line 1375
    :cond_55e
    const/4 v6, 0x0

    .line 1376
    :goto_55f
    if-nez v6, :cond_562

    .line 1377
    .line 1378
    move-object v6, v3

    .line 1379
    :cond_562
    if-eqz v2, :cond_567

    .line 1380
    .line 1381
    move-object/from16 v18, v3

    .line 1382
    .line 1383
    goto :goto_569

    .line 1384
    :cond_567
    const/16 v18, 0x0

    .line 1385
    .line 1386
    :goto_569
    if-nez v18, :cond_56c

    .line 1387
    .line 1388
    goto :goto_56e

    .line 1389
    :cond_56c
    move-object/from16 v3, v18

    .line 1390
    .line 1391
    :goto_56e
    invoke-static {v6, v3}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 1392
    .line 1393
    .line 1394
    move-result-object v2

    .line 1395
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->toSet(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 1396
    .line 1397
    .line 1398
    move-result-object v2

    .line 1399
    invoke-static {}, Lkotlin/UnsignedKt;->createListBuilder()Lkotlin/collections/builders/ListBuilder;

    .line 1400
    .line 1401
    .line 1402
    move-result-object v3

    .line 1403
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->sorted(Ljava/lang/Iterable;)Ljava/util/List;

    .line 1404
    .line 1405
    .line 1406
    move-result-object v6

    .line 1407
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1408
    .line 1409
    .line 1410
    move-result-object v6

    .line 1411
    :cond_582
    :goto_582
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 1412
    .line 1413
    .line 1414
    move-result v8

    .line 1415
    if-eqz v8, :cond_5ae

    .line 1416
    .line 1417
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1418
    .line 1419
    .line 1420
    move-result-object v8

    .line 1421
    check-cast v8, Ljava/lang/Number;

    .line 1422
    .line 1423
    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    .line 1424
    .line 1425
    .line 1426
    move-result v8

    .line 1427
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1428
    .line 1429
    .line 1430
    move-result-object v13

    .line 1431
    invoke-interface {v4, v13}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 1432
    .line 1433
    .line 1434
    move-result v13

    .line 1435
    if-eqz v13, :cond_582

    .line 1436
    .line 1437
    new-instance v13, Ljava/lang/StringBuilder;

    .line 1438
    .line 1439
    const-string v15, "LTE:"

    .line 1440
    .line 1441
    invoke-direct {v13, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1442
    .line 1443
    .line 1444
    invoke-virtual {v13, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1445
    .line 1446
    .line 1447
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1448
    .line 1449
    .line 1450
    move-result-object v8

    .line 1451
    invoke-virtual {v3, v8}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 1452
    .line 1453
    .line 1454
    goto :goto_582

    .line 1455
    :cond_5ae
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->sorted(Ljava/lang/Iterable;)Ljava/util/List;

    .line 1456
    .line 1457
    .line 1458
    move-result-object v4

    .line 1459
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1460
    .line 1461
    .line 1462
    move-result-object v4

    .line 1463
    :cond_5b6
    :goto_5b6
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 1464
    .line 1465
    .line 1466
    move-result v6

    .line 1467
    if-eqz v6, :cond_5e2

    .line 1468
    .line 1469
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1470
    .line 1471
    .line 1472
    move-result-object v6

    .line 1473
    check-cast v6, Ljava/lang/Number;

    .line 1474
    .line 1475
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 1476
    .line 1477
    .line 1478
    move-result v6

    .line 1479
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1480
    .line 1481
    .line 1482
    move-result-object v8

    .line 1483
    invoke-interface {v2, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 1484
    .line 1485
    .line 1486
    move-result v8

    .line 1487
    if-eqz v8, :cond_5b6

    .line 1488
    .line 1489
    new-instance v8, Ljava/lang/StringBuilder;

    .line 1490
    .line 1491
    const-string v13, "NR:"

    .line 1492
    .line 1493
    invoke-direct {v8, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1494
    .line 1495
    .line 1496
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1497
    .line 1498
    .line 1499
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1500
    .line 1501
    .line 1502
    move-result-object v6

    .line 1503
    invoke-virtual {v3, v6}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 1504
    .line 1505
    .line 1506
    goto :goto_5b6

    .line 1507
    :cond_5e2
    invoke-static {v3}, Lkotlin/UnsignedKt;->build(Lkotlin/collections/builders/ListBuilder;)Lkotlin/collections/builders/ListBuilder;

    .line 1508
    .line 1509
    .line 1510
    move-result-object v15

    .line 1511
    new-array v2, v14, [C

    .line 1512
    .line 1513
    aput-char v40, v2, v5

    .line 1514
    .line 1515
    invoke-static {v10, v2}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 1516
    .line 1517
    .line 1518
    move-result-object v2

    .line 1519
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 1520
    .line 1521
    .line 1522
    move-result v3

    .line 1523
    if-eqz v3, :cond_5f7

    .line 1524
    .line 1525
    :cond_5f4
    move/from16 v18, v5

    .line 1526
    .line 1527
    goto :goto_619

    .line 1528
    :cond_5f7
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1529
    .line 1530
    .line 1531
    move-result-object v2

    .line 1532
    :cond_5fb
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 1533
    .line 1534
    .line 1535
    move-result v3

    .line 1536
    if-eqz v3, :cond_5f4

    .line 1537
    .line 1538
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1539
    .line 1540
    .line 1541
    move-result-object v3

    .line 1542
    check-cast v3, Ljava/lang/String;

    .line 1543
    .line 1544
    invoke-static {v3}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1545
    .line 1546
    .line 1547
    move-result-object v3

    .line 1548
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1549
    .line 1550
    .line 1551
    move-result-object v3

    .line 1552
    const-string v4, "45205"

    .line 1553
    .line 1554
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1555
    .line 1556
    .line 1557
    move-result v3

    .line 1558
    if-eqz v3, :cond_5fb

    .line 1559
    .line 1560
    move/from16 v18, v14

    .line 1561
    .line 1562
    :goto_619
    new-instance v8, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;

    .line 1563
    .line 1564
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->sorted(Ljava/lang/Iterable;)Ljava/util/List;

    .line 1565
    .line 1566
    .line 1567
    move-result-object v13

    .line 1568
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->sorted(Ljava/lang/Iterable;)Ljava/util/List;

    .line 1569
    .line 1570
    .line 1571
    move-result-object v14

    .line 1572
    move-object/from16 v16, v7

    .line 1573
    .line 1574
    invoke-direct/range {v8 .. v39}, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;ZZLjava/lang/String;ZILjava/lang/String;ZIIIIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V

    .line 1575
    .line 1576
    .line 1577
    return-object v8

    .line 1578
    nop

    .line 1579
    :sswitch_data_62a
    .sparse-switch
        -0x58572a1c -> :sswitch_2ba
        -0x416bb82e -> :sswitch_2a4
        -0x328b8ec5 -> :sswitch_25b
        -0x185f2015 -> :sswitch_243
        -0x16aa4776 -> :sswitch_22b
        -0xbbbee07 -> :sswitch_215
        0x26883f -> :sswitch_1ff
        0x747de924 -> :sswitch_1eb
    .end sparse-switch
.end method

.method public static resolveVnCarrierVolteSim(ILjava/lang/String;)Lcom/xuannguyen/cmtoppo/core/VivoRfUnprovisionedVolteSim;
    .registers 12

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    const/4 v1, 0x0

    .line 6
    if-gt v0, p0, :cond_7f

    .line 7
    .line 8
    const/4 v0, 0x3

    .line 9
    if-ge p0, v0, :cond_7f

    .line 10
    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x0

    .line 21
    move v4, v3

    .line 22
    :goto_15
    if-ge v4, v2, :cond_27

    .line 23
    .line 24
    invoke-virtual {p1, v4}, Ljava/lang/String;->charAt(I)C

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    invoke-static {v5}, Ljava/lang/Character;->isDigit(C)Z

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    if-eqz v6, :cond_24

    .line 33
    .line 34
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/Appendable;

    .line 35
    .line 36
    .line 37
    :cond_24
    add-int/lit8 v4, v4, 0x1

    .line 38
    .line 39
    goto :goto_15

    .line 40
    :cond_27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const/4 v0, 0x6

    .line 45
    invoke-static {v0, p1}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    const-string p1, "452"

    .line 50
    .line 51
    invoke-static {v6, p1, v3}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_7f

    .line 56
    .line 57
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    const/4 v0, 0x5

    .line 62
    if-ge p1, v0, :cond_40

    .line 63
    .line 64
    goto :goto_7f

    .line 65
    :cond_40
    sget-object p1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->VN_CARRIER_VOLTE_SPECS:Ljava/util/Map;

    .line 66
    .line 67
    invoke-interface {p1, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, Lkotlin/Triple;

    .line 72
    .line 73
    new-instance v4, Lcom/xuannguyen/cmtoppo/core/VivoRfUnprovisionedVolteSim;

    .line 74
    .line 75
    if-eqz p1, :cond_55

    .line 76
    .line 77
    iget-object v0, p1, Lkotlin/Triple;->first:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v0, Ljava/lang/String;

    .line 80
    .line 81
    if-nez v0, :cond_53

    .line 82
    .line 83
    goto :goto_55

    .line 84
    :cond_53
    :goto_53
    move-object v7, v0

    .line 85
    goto :goto_5e

    .line 86
    :cond_55
    :goto_55
    const-string v0, "VN ("

    .line 87
    .line 88
    const-string v2, ")"

    .line 89
    .line 90
    invoke-static {v0, v6, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    goto :goto_53

    .line 95
    :goto_5e
    if-eqz p1, :cond_65

    .line 96
    .line 97
    iget-object v0, p1, Lkotlin/Triple;->second:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v0, Ljava/lang/String;

    .line 100
    .line 101
    goto :goto_66

    .line 102
    :cond_65
    move-object v0, v1

    .line 103
    :goto_66
    const-string v2, ""

    .line 104
    .line 105
    if-nez v0, :cond_6c

    .line 106
    .line 107
    move-object v8, v2

    .line 108
    goto :goto_6d

    .line 109
    :cond_6c
    move-object v8, v0

    .line 110
    :goto_6d
    if-eqz p1, :cond_74

    .line 111
    .line 112
    iget-object p1, p1, Lkotlin/Triple;->third:Ljava/lang/Object;

    .line 113
    .line 114
    move-object v1, p1

    .line 115
    check-cast v1, Ljava/lang/String;

    .line 116
    .line 117
    :cond_74
    if-nez v1, :cond_79

    .line 118
    .line 119
    move-object v9, v2

    .line 120
    :goto_77
    move v5, p0

    .line 121
    goto :goto_7b

    .line 122
    :cond_79
    move-object v9, v1

    .line 123
    goto :goto_77

    .line 124
    :goto_7b
    invoke-direct/range {v4 .. v9}, Lcom/xuannguyen/cmtoppo/core/VivoRfUnprovisionedVolteSim;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    return-object v4

    .line 128
    :cond_7f
    :goto_7f
    return-object v1
.end method
