###### Class com.xuannguyen.cmtoppo.core.InstallCompletion (com.xuannguyen.cmtoppo.core.InstallCompletion)
.class public abstract Lcom/xuannguyen/cmtoppo/core/InstallCompletion;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# static fields
.field public static final HEX64:Lkotlin/text/Regex;

.field public static final cacheLock:Ljava/lang/Object;

.field public static final evidenceFiles:Ljava/util/List;

.field public static final verdictCache:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;


# direct methods
.method static constructor <clinit>()V
    .registers 62

    .line 1
    new-instance v0, Lkotlin/text/Regex;

    .line 2
    .line 3
    const-string v1, "^[a-f0-9]{64}$"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->HEX64:Lkotlin/text/Regex;

    .line 9
    .line 10
    const-string v60, "vivo_rf_mode.json"

    .line 11
    .line 12
    const-string v61, "license.wire"

    .line 13
    .line 14
    const-string v2, "effective-contract.json"

    .line 15
    .line 16
    const-string v3, "effective-contract.sha"

    .line 17
    .line 18
    const-string v4, "profile.sha"

    .line 19
    .line 20
    const-string v5, "session.sha"

    .line 21
    .line 22
    const-string v6, "session.plan"

    .line 23
    .line 24
    const-string v7, "users.profile.json"

    .line 25
    .line 26
    const-string v8, "data.policy"

    .line 27
    .line 28
    const-string v9, "install.commit.json"

    .line 29
    .line 30
    const-string v10, "executor.request"

    .line 31
    .line 32
    const-string v11, "source.slot"

    .line 33
    .line 34
    const-string v12, "verified.ok"

    .line 35
    .line 36
    const-string v13, "engine-postinstall.json"

    .line 37
    .line 38
    const-string v14, "art-target-boot.json"

    .line 39
    .line 40
    const-string v15, "finalized.ok"

    .line 41
    .line 42
    const-string v16, "activated.ok"

    .line 43
    .line 44
    const-string v17, "done"

    .line 45
    .line 46
    const-string v18, "operation.verify"

    .line 47
    .line 48
    const-string v19, "operation.art"

    .line 49
    .line 50
    const-string v20, "operation.finalize"

    .line 51
    .line 52
    const-string v21, "operation.activate"

    .line 53
    .line 54
    const-string v22, "operation.install"

    .line 55
    .line 56
    const-string v23, "preloader.requested"

    .line 57
    .line 58
    const-string v24, "preloader.target.after.sha"

    .line 59
    .line 60
    const-string v25, "preloader.kept"

    .line 61
    .line 62
    const-string v26, "vivo.ue.ksuccess"

    .line 63
    .line 64
    const-string v27, "vivo.region_switch.started"

    .line 65
    .line 66
    const-string v28, "vivo.postfix.ok"

    .line 67
    .line 68
    const-string v29, "vivo.postfix.failed"

    .line 69
    .line 70
    const-string v30, "vivo.trust.failed"

    .line 71
    .line 72
    const-string v31, "vivo.sm31.started"

    .line 73
    .line 74
    const-string v32, "vivo.sm31.ok"

    .line 75
    .line 76
    const-string v33, "vivo.sm31.failed"

    .line 77
    .line 78
    const-string v34, "vivo.sm31.finalized.json"

    .line 79
    .line 80
    const-string v35, "vivo.rf_upgrade.started"

    .line 81
    .line 82
    const-string v36, "vivo.rf_upgrade.ok"

    .line 83
    .line 84
    const-string v37, "vivo.rf_upgrade.failed"

    .line 85
    .line 86
    const-string v38, "vivo.rf_upgrade.finalized.json"

    .line 87
    .line 88
    const-string v39, "vivo.preload_stage2.started"

    .line 89
    .line 90
    const-string v40, "vivo.preload_stage2.ok"

    .line 91
    .line 92
    const-string v41, "vivo.preload_stage2.failed"

    .line 93
    .line 94
    const-string v42, "vivo.preload_stage2.finalized.json"

    .line 95
    .line 96
    const-string v43, "vivo.cn_camera.started"

    .line 97
    .line 98
    const-string v44, "vivo.cn_camera.ok"

    .line 99
    .line 100
    const-string v45, "vivo.cn_camera.failed"

    .line 101
    .line 102
    const-string v46, "vivo.cn_camera.finalized.json"

    .line 103
    .line 104
    const-string v47, "vivo.zalo_audio.started"

    .line 105
    .line 106
    const-string v48, "vivo.zalo_audio.ok"

    .line 107
    .line 108
    const-string v49, "vivo.zalo_audio.failed"

    .line 109
    .line 110
    const-string v50, "vivo.zalo_audio.finalized.json"

    .line 111
    .line 112
    const-string v51, "vivo.device_notice.started"

    .line 113
    .line 114
    const-string v52, "vivo.device_notice.ok"

    .line 115
    .line 116
    const-string v53, "vivo.device_notice.failed"

    .line 117
    .line 118
    const-string v54, "vivo.device_notice.finalized.json"

    .line 119
    .line 120
    const-string v55, "vivo_nv_backup.wire"

    .line 121
    .line 122
    const-string v56, "vivo_nv_backup.sig"

    .line 123
    .line 124
    const-string v57, "vivo_target_oem.txt"

    .line 125
    .line 126
    const-string v58, "vivo_cn_camera_request.json"

    .line 127
    .line 128
    const-string v59, "vivo_zalo_audio_request.json"

    .line 129
    .line 130
    filled-new-array/range {v2 .. v61}, [Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->evidenceFiles:Ljava/util/List;

    .line 139
    .line 140
    new-instance v0, Ljava/lang/Object;

    .line 141
    .line 142
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 143
    .line 144
    .line 145
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheLock:Ljava/lang/Object;

    .line 146
    .line 147
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;

    .line 148
    .line 149
    const/high16 v1, 0x3f400000    # 0.75f

    .line 150
    .line 151
    const/4 v2, 0x1

    .line 152
    const/16 v3, 0x10

    .line 153
    .line 154
    invoke-direct {v0, v3, v1, v2}, Ljava/util/LinkedHashMap;-><init>(IFZ)V

    .line 155
    .line 156
    .line 157
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->verdictCache:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;

    .line 158
    .line 159
    return-void
.end method

.method public static accepted(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z
    .registers 14

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoRegionSwitch()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_160

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoRegionSwitch()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x0

    .line 18
    if-nez v0, :cond_14

    .line 19
    .line 20
    return v1

    .line 21
    :cond_14
    const-string v0, "vivo_region_switch_accepted"

    .line 22
    .line 23
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {p1, v0, v2}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheKey(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheLock:Ljava/lang/Object;

    .line 30
    .line 31
    monitor-enter v3

    .line 32
    :try_start_1f
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->verdictCache:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;

    .line 33
    .line 34
    invoke-virtual {v0, v2}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Ljava/lang/Boolean;

    .line 39
    .line 40
    if-eqz v0, :cond_33

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 43
    .line 44
    .line 45
    move-result p0
    :try_end_2d
    .catchall {:try_start_1f .. :try_end_2d} :catchall_2f

    .line 46
    monitor-exit v3

    .line 47
    return p0

    .line 48
    :catchall_2f
    move-exception v0

    .line 49
    move-object p0, v0

    .line 50
    goto/16 :goto_15e

    .line 51
    .line 52
    :cond_33
    monitor-exit v3

    .line 53
    :try_start_34
    const-string v6, "vivo.postfix.failed"

    .line 54
    .line 55
    const-string v7, "vivo_postfix_incomplete"

    .line 56
    .line 57
    const/4 v9, 0x0

    .line 58
    const-wide/16 v10, 0x7ff

    .line 59
    .line 60
    const/4 v8, 0x0

    .line 61
    move-object v5, p0

    .line 62
    move-object v4, p1

    .line 63
    invoke-static/range {v4 .. v11}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->verifyVivoStandaloneSessionAndReceipt(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/String;ZZJ)Ljava/util/ArrayList;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    sget-object p1, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 68
    .line 69
    sget-object p1, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession;->BUILTIN_BOM_CAL_PLANS:Ljava/util/Map;

    .line 70
    .line 71
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->readTargetOem(Ljava/io/File;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    if-eqz p1, :cond_137

    .line 76
    .line 77
    invoke-static {p1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-nez v0, :cond_137

    .line 82
    .line 83
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/VivoMarketSelection;->LABELS:Ljava/util/Map;

    .line 84
    .line 85
    invoke-virtual {v5}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDirection()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    iget-object v3, v5, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 90
    .line 91
    invoke-static {p1, v0, v3}, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->isValidVivoTargetOem(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_137

    .line 96
    .line 97
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    move v3, v1

    .line 102
    :cond_65
    const/4 v6, 0x0

    .line 103
    if-ge v3, v0, :cond_7e

    .line 104
    .line 105
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v7

    .line 109
    add-int/lit8 v3, v3, 0x1

    .line 110
    .line 111
    move-object v8, v7

    .line 112
    check-cast v8, Ljava/lang/String;

    .line 113
    .line 114
    const-string v9, "target_oem="

    .line 115
    .line 116
    invoke-static {v8, v9, v1}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 117
    .line 118
    .line 119
    move-result v8

    .line 120
    if-eqz v8, :cond_65

    .line 121
    .line 122
    goto :goto_7f

    .line 123
    :catchall_7a
    move-exception v0

    .line 124
    move-object p0, v0

    .line 125
    goto/16 :goto_13f

    .line 126
    .line 127
    :cond_7e
    move-object v7, v6

    .line 128
    :goto_7f
    check-cast v7, Ljava/lang/String;

    .line 129
    .line 130
    if-eqz v7, :cond_89

    .line 131
    .line 132
    const-string p0, "target_oem="

    .line 133
    .line 134
    invoke-static {p0, v7}, Lkotlin/text/StringsKt;->removePrefix(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v6

    .line 138
    :cond_89
    invoke-static {v6, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result p0

    .line 142
    if-eqz p0, :cond_12f

    .line 143
    .line 144
    new-instance p0, Lorg/json/JSONObject;

    .line 145
    .line 146
    const-string v0, "vivo.postfix.ok"

    .line 147
    .line 148
    const-wide/16 v6, 0x1000

    .line 149
    .line 150
    invoke-static {v4, v0, v6, v7}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    invoke-direct {p0, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    const-string v0, "targetOem"

    .line 158
    .line 159
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    const-string v3, "localPropSha256"

    .line 164
    .line 165
    invoke-virtual {p0, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    const-string v6, "reserved256Sha256"

    .line 170
    .line 171
    invoke-virtual {p0, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v6

    .line 175
    const-string v7, "localPropBytes"

    .line 176
    .line 177
    const-wide/16 v8, -0x1

    .line 178
    .line 179
    invoke-virtual {p0, v7, v8, v9}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    .line 180
    .line 181
    .line 182
    move-result-wide v7

    .line 183
    const-string v9, "schema"

    .line 184
    .line 185
    invoke-virtual {p0, v9, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 186
    .line 187
    .line 188
    move-result v9

    .line 189
    const/4 v10, 0x1

    .line 190
    if-ne v9, v10, :cond_127

    .line 191
    .line 192
    const-string v9, "verified"

    .line 193
    .line 194
    invoke-virtual {p0, v9, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 195
    .line 196
    .line 197
    move-result p0

    .line 198
    if-eqz p0, :cond_127

    .line 199
    .line 200
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result p0

    .line 204
    if-eqz p0, :cond_127

    .line 205
    .line 206
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/VivoMarketSelection;->LABELS:Ljava/util/Map;

    .line 207
    .line 208
    invoke-virtual {v5}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDirection()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    iget-object p1, v5, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 213
    .line 214
    invoke-static {v0, p0, p1}, Lcom/xuannguyen/cmtoppo/core/VivoMarketSelection;->isValidTargetOem(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 215
    .line 216
    .line 217
    move-result p0

    .line 218
    if-eqz p0, :cond_127

    .line 219
    .line 220
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->HEX64:Lkotlin/text/Regex;

    .line 221
    .line 222
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 223
    .line 224
    .line 225
    invoke-virtual {p0, v3}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 226
    .line 227
    .line 228
    move-result p1

    .line 229
    if-eqz p1, :cond_127

    .line 230
    .line 231
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 232
    .line 233
    .line 234
    invoke-virtual {p0, v6}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 235
    .line 236
    .line 237
    move-result p0

    .line 238
    if-eqz p0, :cond_127

    .line 239
    .line 240
    const-wide/16 p0, 0x0

    .line 241
    .line 242
    cmp-long p0, v7, p0

    .line 243
    .line 244
    if-lez p0, :cond_127

    .line 245
    .line 246
    const-string p0, "done"

    .line 247
    .line 248
    const-wide/16 v5, 0x400

    .line 249
    .line 250
    invoke-static {v4, p0, v5, v6}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object p0

    .line 254
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 255
    .line 256
    .line 257
    move-result-object p0

    .line 258
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object p0

    .line 262
    new-instance p1, Ljava/lang/StringBuilder;

    .line 263
    .line 264
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 265
    .line 266
    .line 267
    const-string v3, "INSTALL_COMMITTED; vivo_postfix_ok; target_oem="

    .line 268
    .line 269
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 270
    .line 271
    .line 272
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 273
    .line 274
    .line 275
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object p1

    .line 279
    invoke-static {p0, p1, v1}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 280
    .line 281
    .line 282
    move-result p0

    .line 283
    if-eqz p0, :cond_11f

    .line 284
    .line 285
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 286
    .line 287
    goto :goto_143

    .line 288
    :cond_11f
    const-string p0, "vivo_postfix_incomplete"

    .line 289
    .line 290
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 291
    .line 292
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    throw p1

    .line 296
    :cond_127
    const-string p0, "vivo_postfix_incomplete"

    .line 297
    .line 298
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 299
    .line 300
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    throw p1

    .line 304
    :cond_12f
    const-string p0, "vivo_nv_backup_receipt"

    .line 305
    .line 306
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 307
    .line 308
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    throw p1

    .line 312
    :cond_137
    const-string p0, "vivo_target_oem_whitelist"

    .line 313
    .line 314
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 315
    .line 316
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    throw p1
    :try_end_13f
    .catchall {:try_start_34 .. :try_end_13f} :catchall_7a

    .line 320
    :goto_13f
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 321
    .line 322
    .line 323
    move-result-object p0

    .line 324
    :goto_143
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 325
    .line 326
    instance-of v0, p0, Lkotlin/Result$Failure;

    .line 327
    .line 328
    if-eqz v0, :cond_14a

    .line 329
    .line 330
    move-object p0, p1

    .line 331
    :cond_14a
    check-cast p0, Ljava/lang/Boolean;

    .line 332
    .line 333
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 334
    .line 335
    .line 336
    move-result p1

    .line 337
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheLock:Ljava/lang/Object;

    .line 338
    .line 339
    monitor-enter v1

    .line 340
    :try_start_153
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->verdictCache:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;

    .line 341
    .line 342
    invoke-virtual {v0, v2, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_158
    .catchall {:try_start_153 .. :try_end_158} :catchall_15a

    .line 343
    .line 344
    .line 345
    monitor-exit v1

    .line 346
    return p1

    .line 347
    :catchall_15a
    move-exception v0

    .line 348
    move-object p0, v0

    .line 349
    monitor-exit v1

    .line 350
    throw p0

    .line 351
    :goto_15e
    monitor-exit v3

    .line 352
    throw p0

    .line 353
    :cond_160
    move-object v5, p0

    .line 354
    move-object v4, p1

    .line 355
    invoke-virtual {v5}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoSm31Stage2()Z

    .line 356
    .line 357
    .line 358
    move-result p0

    .line 359
    if-eqz p0, :cond_16d

    .line 360
    .line 361
    invoke-static {v5, v4}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->vivoSm31Stage2Accepted(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z

    .line 362
    .line 363
    .line 364
    move-result p0

    .line 365
    return p0

    .line 366
    :cond_16d
    invoke-virtual {v5}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoRfUpgrade()Z

    .line 367
    .line 368
    .line 369
    move-result p0

    .line 370
    if-eqz p0, :cond_178

    .line 371
    .line 372
    invoke-static {v5, v4}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->vivoRfUpgradeAccepted(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z

    .line 373
    .line 374
    .line 375
    move-result p0

    .line 376
    return p0

    .line 377
    :cond_178
    invoke-virtual {v5}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoPreloadStage2()Z

    .line 378
    .line 379
    .line 380
    move-result p0

    .line 381
    if-eqz p0, :cond_183

    .line 382
    .line 383
    invoke-static {v5, v4}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->vivoPreloadStage2Accepted(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z

    .line 384
    .line 385
    .line 386
    move-result p0

    .line 387
    return p0

    .line 388
    :cond_183
    invoke-virtual {v5}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoCnCamera()Z

    .line 389
    .line 390
    .line 391
    move-result p0

    .line 392
    if-eqz p0, :cond_18e

    .line 393
    .line 394
    invoke-static {v5, v4}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->vivoCnCameraAccepted(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z

    .line 395
    .line 396
    .line 397
    move-result p0

    .line 398
    return p0

    .line 399
    :cond_18e
    invoke-virtual {v5}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoZaloAudio()Z

    .line 400
    .line 401
    .line 402
    move-result p0

    .line 403
    if-eqz p0, :cond_199

    .line 404
    .line 405
    invoke-static {v5, v4}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->vivoZaloAudioAccepted(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z

    .line 406
    .line 407
    .line 408
    move-result p0

    .line 409
    return p0

    .line 410
    :cond_199
    invoke-virtual {v5}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDeviceNotice()Z

    .line 411
    .line 412
    .line 413
    move-result p0

    .line 414
    if-eqz p0, :cond_1a4

    .line 415
    .line 416
    invoke-static {v5, v4}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->vivoDeviceNoticeAccepted(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z

    .line 417
    .line 418
    .line 419
    move-result p0

    .line 420
    return p0

    .line 421
    :cond_1a4
    invoke-virtual {v5}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getInstallCommittedCompletion()Z

    .line 422
    .line 423
    .line 424
    move-result p0

    .line 425
    if-nez p0, :cond_1af

    .line 426
    .line 427
    invoke-static {v5, v4}, Lcom/xuannguyen/cmtoppo/core/KeepLabAcceptance;->accepted(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z

    .line 428
    .line 429
    .line 430
    move-result p0

    .line 431
    return p0

    .line 432
    :cond_1af
    const-string p0, "accepted"

    .line 433
    .line 434
    iget-object p1, v5, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 435
    .line 436
    invoke-static {v4, p0, p1}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheKey(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;

    .line 437
    .line 438
    .line 439
    move-result-object p0

    .line 440
    sget-object p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheLock:Ljava/lang/Object;

    .line 441
    .line 442
    monitor-enter p1

    .line 443
    :try_start_1ba
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->verdictCache:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;

    .line 444
    .line 445
    invoke-virtual {v0, p0}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 446
    .line 447
    .line 448
    move-result-object v0

    .line 449
    check-cast v0, Ljava/lang/Boolean;

    .line 450
    .line 451
    if-eqz v0, :cond_1cd

    .line 452
    .line 453
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 454
    .line 455
    .line 456
    move-result p0
    :try_end_1c8
    .catchall {:try_start_1ba .. :try_end_1c8} :catchall_1ca

    .line 457
    monitor-exit p1

    .line 458
    return p0

    .line 459
    :catchall_1ca
    move-exception v0

    .line 460
    move-object p0, v0

    .line 461
    goto :goto_204

    .line 462
    :cond_1cd
    monitor-exit p1

    .line 463
    :try_start_1ce
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->receipt(Ljava/io/File;)Lorg/json/JSONObject;

    .line 464
    .line 465
    .line 466
    move-result-object p1

    .line 467
    const-string v0, "profileSha256"

    .line 468
    .line 469
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 470
    .line 471
    .line 472
    move-result-object p1

    .line 473
    iget-object v0, v5, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 474
    .line 475
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 476
    .line 477
    .line 478
    move-result p1

    .line 479
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 480
    .line 481
    .line 482
    move-result-object p1
    :try_end_1e2
    .catchall {:try_start_1ce .. :try_end_1e2} :catchall_1e3

    .line 483
    goto :goto_1e9

    .line 484
    :catchall_1e3
    move-exception v0

    .line 485
    move-object p1, v0

    .line 486
    invoke-static {p1}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 487
    .line 488
    .line 489
    move-result-object p1

    .line 490
    :goto_1e9
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 491
    .line 492
    instance-of v1, p1, Lkotlin/Result$Failure;

    .line 493
    .line 494
    if-eqz v1, :cond_1f0

    .line 495
    .line 496
    move-object p1, v0

    .line 497
    :cond_1f0
    check-cast p1, Ljava/lang/Boolean;

    .line 498
    .line 499
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 500
    .line 501
    .line 502
    move-result v0

    .line 503
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheLock:Ljava/lang/Object;

    .line 504
    .line 505
    monitor-enter v1

    .line 506
    :try_start_1f9
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->verdictCache:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;

    .line 507
    .line 508
    invoke-virtual {v2, p0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1fe
    .catchall {:try_start_1f9 .. :try_end_1fe} :catchall_200

    .line 509
    .line 510
    .line 511
    monitor-exit v1

    .line 512
    return v0

    .line 513
    :catchall_200
    move-exception v0

    .line 514
    move-object p0, v0

    .line 515
    monitor-exit v1

    .line 516
    throw p0

    .line 517
    :goto_204
    monitor-exit p1

    .line 518
    throw p0
.end method

.method public static acceptedRecord(Ljava/io/File;)Z
    .registers 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const-string v0, "record"

    .line 5
    .line 6
    const-string v1, ""

    .line 7
    .line 8
    invoke-static {p0, v0, v1}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheKey(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheLock:Ljava/lang/Object;

    .line 13
    .line 14
    monitor-enter v1

    .line 15
    :try_start_e
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->verdictCache:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;

    .line 16
    .line 17
    invoke-virtual {v2, v0}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Ljava/lang/Boolean;

    .line 22
    .line 23
    if-eqz v2, :cond_20

    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 26
    .line 27
    .line 28
    move-result p0
    :try_end_1c
    .catchall {:try_start_e .. :try_end_1c} :catchall_1e

    .line 29
    monitor-exit v1

    .line 30
    return p0

    .line 31
    :catchall_1e
    move-exception p0

    .line 32
    goto :goto_5b

    .line 33
    :cond_20
    monitor-exit v1

    .line 34
    :try_start_21
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->policy(Ljava/io/File;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const-string v2, "install_committed"

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_34

    .line 45
    .line 46
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->receipt(Ljava/io/File;)Lorg/json/JSONObject;

    .line 47
    .line 48
    .line 49
    const/4 p0, 0x1

    .line 50
    goto :goto_38

    .line 51
    :catchall_32
    move-exception p0

    .line 52
    goto :goto_3d

    .line 53
    :cond_34
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/KeepLabAcceptance;->acceptedRecord(Ljava/io/File;)Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    :goto_38
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 58
    .line 59
    .line 60
    move-result-object p0
    :try_end_3c
    .catchall {:try_start_21 .. :try_end_3c} :catchall_32

    .line 61
    goto :goto_41

    .line 62
    :goto_3d
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    :goto_41
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 67
    .line 68
    instance-of v2, p0, Lkotlin/Result$Failure;

    .line 69
    .line 70
    if-eqz v2, :cond_48

    .line 71
    .line 72
    move-object p0, v1

    .line 73
    :cond_48
    check-cast p0, Ljava/lang/Boolean;

    .line 74
    .line 75
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheLock:Ljava/lang/Object;

    .line 80
    .line 81
    monitor-enter v2

    .line 82
    :try_start_51
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->verdictCache:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;

    .line 83
    .line 84
    invoke-virtual {v3, v0, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_56
    .catchall {:try_start_51 .. :try_end_56} :catchall_58

    .line 85
    .line 86
    .line 87
    monitor-exit v2

    .line 88
    return v1

    .line 89
    :catchall_58
    move-exception p0

    .line 90
    monitor-exit v2

    .line 91
    throw p0

    .line 92
    :goto_5b
    monitor-exit v1

    .line 93
    throw p0
.end method

.method public static cacheKey(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;
    .registers 20

    .line 1
    invoke-virtual/range {p0 .. p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    new-instance v1, Ljava/util/ArrayList;

    .line 9
    .line 10
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->evidenceFiles:Ljava/util/List;

    .line 11
    .line 12
    invoke-static {v2}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 17
    .line 18
    .line 19
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    :goto_16
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_6b

    .line 28
    .line 29
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    check-cast v3, Ljava/lang/String;

    .line 34
    .line 35
    new-instance v4, Ljava/io/File;

    .line 36
    .line 37
    move-object/from16 v5, p0

    .line 38
    .line 39
    invoke-direct {v4, v5, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v4}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    sget-object v6, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 47
    .line 48
    filled-new-array {v6}, [Ljava/nio/file/LinkOption;

    .line 49
    .line 50
    .line 51
    move-result-object v7

    .line 52
    invoke-static {v3, v7}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 53
    .line 54
    .line 55
    move-result v7

    .line 56
    if-eqz v7, :cond_45

    .line 57
    .line 58
    new-instance v8, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;

    .line 59
    .line 60
    const-wide/16 v11, 0x0

    .line 61
    .line 62
    const-wide/16 v13, 0x0

    .line 63
    .line 64
    const/4 v9, 0x0

    .line 65
    const/4 v10, 0x0

    .line 66
    invoke-direct/range {v8 .. v14}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;-><init>(ZZJJ)V

    .line 67
    .line 68
    .line 69
    goto :goto_67

    .line 70
    :cond_45
    filled-new-array {v6}, [Ljava/nio/file/LinkOption;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    invoke-static {v3, v6}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 75
    .line 76
    .line 77
    move-result v9

    .line 78
    new-instance v7, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;

    .line 79
    .line 80
    const-wide/16 v10, -0x1

    .line 81
    .line 82
    if-eqz v9, :cond_58

    .line 83
    .line 84
    invoke-virtual {v4}, Ljava/io/File;->length()J

    .line 85
    .line 86
    .line 87
    move-result-wide v12

    .line 88
    goto :goto_59

    .line 89
    :cond_58
    move-wide v12, v10

    .line 90
    :goto_59
    if-eqz v9, :cond_5f

    .line 91
    .line 92
    invoke-virtual {v4}, Ljava/io/File;->lastModified()J

    .line 93
    .line 94
    .line 95
    move-result-wide v10

    .line 96
    :cond_5f
    const/4 v8, 0x1

    .line 97
    move-wide v15, v12

    .line 98
    move-wide v12, v10

    .line 99
    move-wide v10, v15

    .line 100
    invoke-direct/range {v7 .. v13}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;-><init>(ZZJJ)V

    .line 101
    .line 102
    .line 103
    move-object v8, v7

    .line 104
    :goto_67
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    goto :goto_16

    .line 108
    :cond_6b
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;

    .line 109
    .line 110
    invoke-virtual/range {p2 .. p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    .line 112
    .line 113
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 114
    .line 115
    .line 116
    move-object/from16 v3, p1

    .line 117
    .line 118
    iput-object v3, v2, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;->kind:Ljava/lang/String;

    .line 119
    .line 120
    iput-object v0, v2, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;->jobPath:Ljava/lang/String;

    .line 121
    .line 122
    move-object/from16 v0, p2

    .line 123
    .line 124
    iput-object v0, v2, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;->profileHash:Ljava/lang/String;

    .line 125
    .line 126
    iput-object v1, v2, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;->stamps:Ljava/util/ArrayList;

    .line 127
    .line 128
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 129
    .line 130
    .line 131
    return-object v2
.end method

.method public static parseVivoRfUpgradeOk$app(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;
    .registers 23

    .line 1
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    new-instance v0, Lorg/json/JSONObject;

    .line 8
    .line 9
    const-string v1, "vivo.rf_upgrade.ok"

    .line 10
    .line 11
    const-wide/16 v2, 0x2000

    .line 12
    .line 13
    move-object/from16 v4, p1

    .line 14
    .line 15
    invoke-static {v4, v1, v2, v3}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {v0, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v1, "schema"

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    const-string v1, "verified"

    .line 30
    .line 31
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    const-string v3, "verdict"

    .line 36
    .line 37
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    const-string v6, "applied"

    .line 46
    .line 47
    if-eqz v5, :cond_32

    .line 48
    .line 49
    move-object v5, v6

    .line 50
    goto :goto_33

    .line 51
    :cond_32
    move-object v5, v3

    .line 52
    :goto_33
    const-string v17, "hygiene_only"

    .line 53
    .line 54
    const-string v18, "gated_skipped"

    .line 55
    .line 56
    const-string v7, "applied"

    .line 57
    .line 58
    const-string v8, "restored"

    .line 59
    .line 60
    const-string v9, "mipc_fast_applied"

    .line 61
    .line 62
    const-string v10, "mipc_autotuned"

    .line 63
    .line 64
    const-string v11, "recipe_applied"

    .line 65
    .line 66
    const-string v12, "recipe_rolled_back"

    .line 67
    .line 68
    const-string v13, "diagnosed"

    .line 69
    .line 70
    const-string v14, "probe_completed"

    .line 71
    .line 72
    const-string v15, "reverted"

    .line 73
    .line 74
    const-string v16, "native_global_skipped"

    .line 75
    .line 76
    filled-new-array/range {v7 .. v18}, [Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-static {v3}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    const/4 v7, 0x1

    .line 85
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 86
    .line 87
    .line 88
    move-result-object v8

    .line 89
    const/4 v9, 0x2

    .line 90
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object v9

    .line 94
    filled-new-array {v8, v9}, [Ljava/lang/Integer;

    .line 95
    .line 96
    .line 97
    move-result-object v8

    .line 98
    invoke-static {v8}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 103
    .line 104
    .line 105
    move-result-object v9

    .line 106
    invoke-interface {v8, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v8

    .line 110
    const-string v10, "vivo_rf_upgrade_incomplete"

    .line 111
    .line 112
    if-eqz v8, :cond_202

    .line 113
    .line 114
    if-eqz v1, :cond_202

    .line 115
    .line 116
    invoke-interface {v3, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-eqz v1, :cond_202

    .line 121
    .line 122
    const-string v1, "mode"

    .line 123
    .line 124
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    const-string v8, "restored"

    .line 133
    .line 134
    const-string v11, "reverted"

    .line 135
    .line 136
    if-eqz v3, :cond_9d

    .line 137
    .line 138
    invoke-virtual {v5, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-eqz v1, :cond_92

    .line 143
    .line 144
    const-string v1, "revert"

    .line 145
    .line 146
    goto :goto_9d

    .line 147
    :cond_92
    invoke-virtual {v5, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    if-eqz v1, :cond_9b

    .line 152
    .line 153
    const-string v1, "restore"

    .line 154
    .line 155
    goto :goto_9d

    .line 156
    :cond_9b
    const-string v1, "apply"

    .line 157
    .line 158
    :cond_9d
    :goto_9d
    const-string v3, "bomVariant"

    .line 159
    .line 160
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 165
    .line 166
    .line 167
    move-result v12

    .line 168
    if-eqz v12, :cond_ab

    .line 169
    .line 170
    const-string v3, "unknown"

    .line 171
    .line 172
    :cond_ab
    const-string v12, "pcbSet"

    .line 173
    .line 174
    invoke-virtual {v0, v12}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v12

    .line 178
    invoke-static {v12}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 179
    .line 180
    .line 181
    move-result v13

    .line 182
    if-eqz v13, :cond_b9

    .line 183
    .line 184
    const-string v12, "na"

    .line 185
    .line 186
    :cond_b9
    const-string v13, "lteTasLocked"

    .line 187
    .line 188
    invoke-virtual {v0, v13, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 189
    .line 190
    .line 191
    move-result v13

    .line 192
    const-string v14, "nrTasDynamic"

    .line 193
    .line 194
    invoke-virtual {v0, v14}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 195
    .line 196
    .line 197
    move-result v15

    .line 198
    if-eqz v15, :cond_d1

    .line 199
    .line 200
    invoke-virtual {v0, v14, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 201
    .line 202
    .line 203
    move-result v14

    .line 204
    if-eqz v14, :cond_ce

    .line 205
    .line 206
    goto :goto_d1

    .line 207
    :cond_ce
    move-object v14, v10

    .line 208
    move v10, v2

    .line 209
    goto :goto_d3

    .line 210
    :cond_d1
    :goto_d1
    move-object v14, v10

    .line 211
    move v10, v7

    .line 212
    :goto_d3
    const-string v15, "bandsRestored"

    .line 213
    .line 214
    invoke-virtual {v0, v15, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 215
    .line 216
    .line 217
    move-result v15

    .line 218
    const-string v7, "tasUnlocked"

    .line 219
    .line 220
    invoke-virtual {v0, v7, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 221
    .line 222
    .line 223
    move-result v7

    .line 224
    const/16 v16, 0x0

    .line 225
    .line 226
    const-string v9, "gpsAidingPurgedCount"

    .line 227
    .line 228
    invoke-virtual {v0, v9, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 229
    .line 230
    .line 231
    move-result v9

    .line 232
    if-gez v9, :cond_ea

    .line 233
    .line 234
    move v9, v2

    .line 235
    :cond_ea
    move-object/from16 v17, v1

    .line 236
    .line 237
    const-string v1, "n41FallbackApplied"

    .line 238
    .line 239
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 240
    .line 241
    .line 242
    move-result v1

    .line 243
    invoke-virtual {v5, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    move-result v8

    .line 247
    const-string v18, "vivo_rf_aa01_verify"

    .line 248
    .line 249
    const-string v2, "aa01DualVerified"

    .line 250
    .line 251
    move/from16 v20, v1

    .line 252
    .line 253
    const-string v1, "aa01MirrorEqual"

    .line 254
    .line 255
    if-nez v8, :cond_1c7

    .line 256
    .line 257
    invoke-virtual {v5, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    move-result v8

    .line 261
    if-eqz v8, :cond_112

    .line 262
    .line 263
    move-object v6, v3

    .line 264
    move-object v3, v14

    .line 265
    move-object/from16 v11, v17

    .line 266
    .line 267
    const/4 v8, 0x0

    .line 268
    move v14, v9

    .line 269
    move v9, v13

    .line 270
    move v13, v7

    .line 271
    move-object v7, v12

    .line 272
    move v12, v15

    .line 273
    goto/16 :goto_1d1

    .line 274
    .line 275
    :cond_112
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 276
    .line 277
    .line 278
    move-result v8

    .line 279
    const v11, -0x32be06b6

    .line 280
    .line 281
    .line 282
    if-eq v8, v11, :cond_143

    .line 283
    .line 284
    const v11, -0x33b3093

    .line 285
    .line 286
    .line 287
    if-eq v8, v11, :cond_13a

    .line 288
    .line 289
    const v11, 0x765ebecc

    .line 290
    .line 291
    .line 292
    if-eq v8, v11, :cond_12f

    .line 293
    .line 294
    :cond_125
    :goto_125
    move v14, v9

    .line 295
    move v9, v13

    .line 296
    move-object/from16 v11, v17

    .line 297
    .line 298
    move v13, v7

    .line 299
    move-object v7, v12

    .line 300
    move v12, v15

    .line 301
    move/from16 v15, v20

    .line 302
    .line 303
    goto :goto_186

    .line 304
    :cond_12f
    const-string v8, "recipe_applied"

    .line 305
    .line 306
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    move-result v8

    .line 310
    if-nez v8, :cond_138

    .line 311
    .line 312
    goto :goto_125

    .line 313
    :cond_138
    :goto_138
    const/4 v6, 0x0

    .line 314
    goto :goto_14c

    .line 315
    :cond_13a
    const-string v8, "mipc_autotuned"

    .line 316
    .line 317
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    move-result v8

    .line 321
    if-nez v8, :cond_138

    .line 322
    .line 323
    goto :goto_125

    .line 324
    :cond_143
    const-string v8, "mipc_fast_applied"

    .line 325
    .line 326
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    move-result v8

    .line 330
    if-eqz v8, :cond_125

    .line 331
    .line 332
    goto :goto_138

    .line 333
    :goto_14c
    invoke-virtual {v0, v2, v6}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 334
    .line 335
    .line 336
    move-result v2

    .line 337
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 338
    .line 339
    .line 340
    move-result v8

    .line 341
    if-eqz v8, :cond_160

    .line 342
    .line 343
    invoke-virtual {v0, v1, v6}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 344
    .line 345
    .line 346
    move-result v0

    .line 347
    if-eqz v0, :cond_15d

    .line 348
    .line 349
    goto :goto_160

    .line 350
    :cond_15d
    const/16 v19, 0x0

    .line 351
    .line 352
    goto :goto_162

    .line 353
    :cond_160
    :goto_160
    const/16 v19, 0x1

    .line 354
    .line 355
    :goto_162
    if-eqz v2, :cond_182

    .line 356
    .line 357
    if-eqz v19, :cond_182

    .line 358
    .line 359
    if-eqz v7, :cond_17e

    .line 360
    .line 361
    if-nez v13, :cond_17e

    .line 362
    .line 363
    if-eqz v10, :cond_17e

    .line 364
    .line 365
    move-object v6, v3

    .line 366
    new-instance v3, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    .line 367
    .line 368
    const/4 v10, 0x1

    .line 369
    const/4 v13, 0x1

    .line 370
    const/4 v8, 0x1

    .line 371
    move v14, v9

    .line 372
    const/4 v9, 0x0

    .line 373
    move-object v7, v12

    .line 374
    move v12, v15

    .line 375
    move-object/from16 v11, v17

    .line 376
    .line 377
    move/from16 v15, v20

    .line 378
    .line 379
    invoke-direct/range {v3 .. v15}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;ZZIZ)V

    .line 380
    .line 381
    .line 382
    return-object v3

    .line 383
    :cond_17e
    invoke-static {v14}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    return-object v16

    .line 387
    :cond_182
    invoke-static/range {v18 .. v18}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 388
    .line 389
    .line 390
    return-object v16

    .line 391
    :goto_186
    invoke-virtual {v5, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 392
    .line 393
    .line 394
    move-result v6

    .line 395
    if-eqz v6, :cond_1bf

    .line 396
    .line 397
    const/4 v6, 0x0

    .line 398
    invoke-virtual {v0, v2, v6}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 399
    .line 400
    .line 401
    move-result v2

    .line 402
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 403
    .line 404
    .line 405
    move-result v8

    .line 406
    if-eqz v8, :cond_1a1

    .line 407
    .line 408
    invoke-virtual {v0, v1, v6}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 409
    .line 410
    .line 411
    move-result v0

    .line 412
    if-eqz v0, :cond_19e

    .line 413
    .line 414
    goto :goto_1a1

    .line 415
    :cond_19e
    const/16 v19, 0x0

    .line 416
    .line 417
    goto :goto_1a3

    .line 418
    :cond_1a1
    :goto_1a1
    const/16 v19, 0x1

    .line 419
    .line 420
    :goto_1a3
    if-eqz v2, :cond_1bb

    .line 421
    .line 422
    if-eqz v19, :cond_1bb

    .line 423
    .line 424
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/GeneratedOemPolicy;->VIVO_RF_UPGRADE_POLICIES:Ljava/util/Map;

    .line 425
    .line 426
    move-object/from16 v1, p0

    .line 427
    .line 428
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 429
    .line 430
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 431
    .line 432
    .line 433
    move-result-object v0

    .line 434
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoRfUpgradePolicy;

    .line 435
    .line 436
    move-object v6, v3

    .line 437
    new-instance v3, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    .line 438
    .line 439
    const/4 v8, 0x1

    .line 440
    invoke-direct/range {v3 .. v15}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;ZZIZ)V

    .line 441
    .line 442
    .line 443
    return-object v3

    .line 444
    :cond_1bb
    invoke-static/range {v18 .. v18}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 445
    .line 446
    .line 447
    return-object v16

    .line 448
    :cond_1bf
    move-object v6, v3

    .line 449
    new-instance v3, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    .line 450
    .line 451
    const/4 v8, 0x0

    .line 452
    invoke-direct/range {v3 .. v15}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;ZZIZ)V

    .line 453
    .line 454
    .line 455
    return-object v3

    .line 456
    :cond_1c7
    move-object v6, v3

    .line 457
    move-object v3, v14

    .line 458
    move-object/from16 v11, v17

    .line 459
    .line 460
    move v14, v9

    .line 461
    move v9, v13

    .line 462
    move v13, v7

    .line 463
    move-object v7, v12

    .line 464
    move v12, v15

    .line 465
    const/4 v8, 0x0

    .line 466
    :goto_1d1
    invoke-virtual {v0, v2, v8}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 467
    .line 468
    .line 469
    move-result v2

    .line 470
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 471
    .line 472
    .line 473
    move-result v15

    .line 474
    if-eqz v15, :cond_1e1

    .line 475
    .line 476
    invoke-virtual {v0, v1, v8}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 477
    .line 478
    .line 479
    move-result v0

    .line 480
    if-eqz v0, :cond_1e2

    .line 481
    .line 482
    :cond_1e1
    const/4 v8, 0x1

    .line 483
    :cond_1e2
    if-eqz v2, :cond_1fe

    .line 484
    .line 485
    if-eqz v8, :cond_1fe

    .line 486
    .line 487
    if-eqz v12, :cond_1fa

    .line 488
    .line 489
    if-eqz v13, :cond_1fa

    .line 490
    .line 491
    if-nez v9, :cond_1fa

    .line 492
    .line 493
    if-eqz v10, :cond_1fa

    .line 494
    .line 495
    new-instance v3, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    .line 496
    .line 497
    const/4 v13, 0x1

    .line 498
    const/4 v15, 0x0

    .line 499
    const/4 v8, 0x1

    .line 500
    const/4 v9, 0x0

    .line 501
    const/4 v10, 0x1

    .line 502
    const/4 v12, 0x1

    .line 503
    invoke-direct/range {v3 .. v15}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;ZZIZ)V

    .line 504
    .line 505
    .line 506
    return-object v3

    .line 507
    :cond_1fa
    invoke-static {v3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 508
    .line 509
    .line 510
    return-object v16

    .line 511
    :cond_1fe
    invoke-static/range {v18 .. v18}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 512
    .line 513
    .line 514
    return-object v16

    .line 515
    :cond_202
    move-object v3, v10

    .line 516
    const/16 v16, 0x0

    .line 517
    .line 518
    invoke-static {v3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 519
    .line 520
    .line 521
    return-object v16
.end method

.method public static policy(Ljava/io/File;)Ljava/lang/String;
    .registers 7

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/io/File;

    .line 5
    .line 6
    const-string v1, "effective-contract.json"

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v2, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 16
    .line 17
    filled-new-array {v2}, [Ljava/nio/file/LinkOption;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-static {v0, v2}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const-string v2, "postboot_accepted"

    .line 26
    .line 27
    if-eqz v0, :cond_1d

    .line 28
    .line 29
    return-object v2

    .line 30
    :cond_1d
    const-wide/32 v3, 0x40000

    .line 31
    .line 32
    .line 33
    invoke-static {p0, v1, v3, v4}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    sget-object v1, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    const-string v3, "effective-contract.sha"

    .line 51
    .line 52
    const-wide/16 v4, 0x1000

    .line 53
    .line 54
    invoke-static {p0, v3, v4, v5}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {v1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    const/4 v1, 0x0

    .line 71
    const-string v3, "Check failed."

    .line 72
    .line 73
    if-eqz p0, :cond_6d

    .line 74
    .line 75
    new-instance p0, Lorg/json/JSONObject;

    .line 76
    .line 77
    invoke-direct {p0, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    const-string v0, "completionPolicy"

    .line 81
    .line 82
    invoke-virtual {p0, v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    const-string v0, "install_committed"

    .line 87
    .line 88
    filled-new-array {v0, v2}, [Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-interface {v0, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-eqz v0, :cond_69

    .line 101
    .line 102
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    return-object p0

    .line 106
    :cond_69
    invoke-static {v3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    return-object v1

    .line 110
    :cond_6d
    invoke-static {v3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    return-object v1
.end method

.method public static read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;
    .registers 9

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    sget-object v1, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 11
    .line 12
    filled-new-array {v1}, [Ljava/nio/file/LinkOption;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {p0, v1}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-eqz p0, :cond_2a

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 23
    .line 24
    .line 25
    move-result-wide v1

    .line 26
    const-wide/16 v3, 0x1

    .line 27
    .line 28
    cmp-long p0, v3, v1

    .line 29
    .line 30
    if-gtz p0, :cond_2a

    .line 31
    .line 32
    cmp-long p0, v1, p2

    .line 33
    .line 34
    if-gtz p0, :cond_2a

    .line 35
    .line 36
    sget-object p0, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 37
    .line 38
    invoke-static {v0, p0}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :cond_2a
    const-string p0, "CMT_INSTALL_EVIDENCE_MISSING:"

    .line 44
    .line 45
    invoke-static {p0, p1}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    const/4 p0, 0x0

    .line 53
    return-object p0
.end method

.method public static receipt(Ljava/io/File;)Lorg/json/JSONObject;
    .registers 57

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v2, "run"

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->policy(Ljava/io/File;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v3, "install_committed"

    .line 13
    .line 14
    invoke-virtual {v0, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const-string v4, "Check failed."

    .line 19
    .line 20
    if-eqz v0, :cond_a4d

    .line 21
    .line 22
    const-string v0, "profile.sha"

    .line 23
    .line 24
    const-wide/16 v5, 0x1000

    .line 25
    .line 26
    invoke-static {v1, v0, v5, v6}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v7

    .line 38
    const-string v0, "effective-contract.sha"

    .line 39
    .line 40
    invoke-static {v1, v0, v5, v6}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v8

    .line 52
    const-string v0, "session.sha"

    .line 53
    .line 54
    invoke-static {v1, v0, v5, v6}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v9

    .line 66
    const-string v0, "users.profile.json"

    .line 67
    .line 68
    const-wide/32 v10, 0x40000

    .line 69
    .line 70
    .line 71
    invoke-static {v1, v0, v10, v11}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    sget-object v10, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 76
    .line 77
    invoke-virtual {v0, v10}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 78
    .line 79
    .line 80
    move-result-object v11

    .line 81
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    invoke-static {v11}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v11

    .line 88
    invoke-virtual {v11, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v11

    .line 92
    if-eqz v11, :cond_a45

    .line 93
    .line 94
    new-instance v12, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 95
    .line 96
    invoke-virtual {v0, v10}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 97
    .line 98
    .line 99
    move-result-object v13

    .line 100
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    const/16 v17, 0x0

    .line 104
    .line 105
    const/16 v18, 0x1e

    .line 106
    .line 107
    const/4 v14, 0x0

    .line 108
    const/4 v15, 0x0

    .line 109
    const/16 v16, 0x0

    .line 110
    .line 111
    invoke-direct/range {v12 .. v18}, Lcom/xuannguyen/cmtoppo/core/RomProfile;-><init>([BLjava/lang/String;Lcom/xuannguyen/cmtoppo/core/RuntimePackage;Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;Ljava/lang/String;I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getInstallCommittedCompletion()Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-eqz v0, :cond_a3d

    .line 119
    .line 120
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContractHash:Ljava/lang/String;

    .line 121
    .line 122
    invoke-static {v0, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-eqz v0, :cond_a3d

    .line 127
    .line 128
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    const-string v11, "activationSha256"

    .line 133
    .line 134
    const-string v13, "finalizeSha256"

    .line 135
    .line 136
    const-string v14, "artHandoffSha256"

    .line 137
    .line 138
    const-string v15, "verificationSha256"

    .line 139
    .line 140
    const/16 v16, 0x0

    .line 141
    .line 142
    const-string v3, "data"

    .line 143
    .line 144
    const-string v5, "boot"

    .line 145
    .line 146
    const-string v6, "helperSha256"

    .line 147
    .line 148
    move-object/from16 v19, v4

    .line 149
    .line 150
    const-string v4, "planSha256"

    .line 151
    .line 152
    move-object/from16 v20, v11

    .line 153
    .line 154
    const-string v11, "contractSha256"

    .line 155
    .line 156
    move-object/from16 v21, v13

    .line 157
    .line 158
    const-string v13, "profileSha256"

    .line 159
    .line 160
    move-object/from16 v22, v14

    .line 161
    .line 162
    const-string v14, "CMTOppo|"

    .line 163
    .line 164
    move-object/from16 v23, v15

    .line 165
    .line 166
    const-string v15, "deviceHash"

    .line 167
    .line 168
    move-object/from16 v24, v3

    .line 169
    .line 170
    const-string v3, "INSTALL_COMMITTED"

    .line 171
    .line 172
    move-object/from16 v25, v5

    .line 173
    .line 174
    const-string v5, "phase"

    .line 175
    .line 176
    move/from16 v26, v0

    .line 177
    .line 178
    const-string v0, "done"

    .line 179
    .line 180
    move-object/from16 v27, v6

    .line 181
    .line 182
    const-string v6, "target"

    .line 183
    .line 184
    move-object/from16 v28, v4

    .line 185
    .line 186
    const-string v4, "data.policy"

    .line 187
    .line 188
    move-object/from16 v29, v8

    .line 189
    .line 190
    const-string v8, "source.slot"

    .line 191
    .line 192
    move-object/from16 v30, v11

    .line 193
    .line 194
    const-string v11, ""

    .line 195
    .line 196
    move-object/from16 v32, v11

    .line 197
    .line 198
    const-string v11, "session.plan"

    .line 199
    .line 200
    move-object/from16 v33, v13

    .line 201
    .line 202
    const/16 v34, 0xa

    .line 203
    .line 204
    const-string v13, "session"

    .line 205
    .line 206
    move-object/from16 v35, v15

    .line 207
    .line 208
    const-string v15, "schema"

    .line 209
    .line 210
    move-object/from16 v36, v14

    .line 211
    .line 212
    const-string v14, "targetSlot"

    .line 213
    .line 214
    move-object/from16 v37, v14

    .line 215
    .line 216
    const-string v14, "sourceSlot"

    .line 217
    .line 218
    move-object/from16 v38, v14

    .line 219
    .line 220
    const-string v14, "wipe"

    .line 221
    .line 222
    move-object/from16 v39, v3

    .line 223
    .line 224
    const-string v3, "b"

    .line 225
    .line 226
    move-object/from16 v40, v5

    .line 227
    .line 228
    const-string v5, "UNOBSERVED"

    .line 229
    .line 230
    move-object/from16 v41, v5

    .line 231
    .line 232
    const-string v5, "a"

    .line 233
    .line 234
    move-object/from16 v42, v2

    .line 235
    .line 236
    if-eqz v26, :cond_54c

    .line 237
    .line 238
    const-string v2, "vivo.postfix.failed"

    .line 239
    .line 240
    invoke-static {v1, v2}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 241
    .line 242
    .line 243
    move-result-object v2

    .line 244
    sget-object v45, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 245
    .line 246
    move-object/from16 v46, v0

    .line 247
    .line 248
    filled-new-array/range {v45 .. v45}, [Ljava/nio/file/LinkOption;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    invoke-static {v2, v0}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 253
    .line 254
    .line 255
    move-result v0

    .line 256
    const-string v2, "vivo_postfix_incomplete"

    .line 257
    .line 258
    if-eqz v0, :cond_546

    .line 259
    .line 260
    const-string v0, "vivo.trust.failed"

    .line 261
    .line 262
    invoke-static {v1, v0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    move-object/from16 v47, v2

    .line 267
    .line 268
    filled-new-array/range {v45 .. v45}, [Ljava/nio/file/LinkOption;

    .line 269
    .line 270
    .line 271
    move-result-object v2

    .line 272
    invoke-static {v0, v2}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 273
    .line 274
    .line 275
    move-result v0

    .line 276
    if-eqz v0, :cond_540

    .line 277
    .line 278
    move-object v2, v12

    .line 279
    move-object/from16 v45, v13

    .line 280
    .line 281
    const-wide/16 v12, 0x1000

    .line 282
    .line 283
    invoke-static {v1, v11, v12, v13}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    invoke-virtual {v0, v10}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 288
    .line 289
    .line 290
    move-result-object v10

    .line 291
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 292
    .line 293
    .line 294
    invoke-static {v10}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v10

    .line 298
    invoke-virtual {v10, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    move-result v10

    .line 302
    if-eqz v10, :cond_53c

    .line 303
    .line 304
    invoke-static {v0}, Lkotlin/text/StringsKt;->lineSequence(Ljava/lang/CharSequence;)Lkotlin/io/LinesSequence;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    invoke-static {v0}, Lkotlin/sequences/SequencesKt;->toList(Lkotlin/sequences/Sequence;)Ljava/util/List;

    .line 309
    .line 310
    .line 311
    move-result-object v10

    .line 312
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 313
    .line 314
    .line 315
    move-result v0

    .line 316
    const/4 v11, 0x7

    .line 317
    if-ne v0, v11, :cond_538

    .line 318
    .line 319
    const/4 v0, 0x0

    .line 320
    invoke-interface {v10, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v11

    .line 324
    const-string v0, "CMT_VIVO_SESSION_1"

    .line 325
    .line 326
    invoke-static {v11, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    move-result v0

    .line 330
    if-eqz v0, :cond_538

    .line 331
    .line 332
    const/4 v11, 0x1

    .line 333
    invoke-interface {v10, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    invoke-static {v0, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 338
    .line 339
    .line 340
    move-result v0

    .line 341
    if-eqz v0, :cond_538

    .line 342
    .line 343
    const/4 v11, 0x3

    .line 344
    invoke-interface {v10, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    check-cast v0, Ljava/lang/CharSequence;

    .line 349
    .line 350
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 351
    .line 352
    .line 353
    move-result v0

    .line 354
    if-nez v0, :cond_538

    .line 355
    .line 356
    const/4 v0, 0x5

    .line 357
    invoke-interface {v10, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move-result-object v0

    .line 361
    invoke-static {v0, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 362
    .line 363
    .line 364
    move-result v0

    .line 365
    if-eqz v0, :cond_538

    .line 366
    .line 367
    const-wide/16 v12, 0x1000

    .line 368
    .line 369
    invoke-static {v1, v8, v12, v13}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object v0

    .line 373
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v8

    .line 381
    filled-new-array {v5, v3}, [Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    invoke-interface {v0, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 390
    .line 391
    .line 392
    move-result v0

    .line 393
    if-eqz v0, :cond_534

    .line 394
    .line 395
    const/4 v0, 0x4

    .line 396
    invoke-interface {v10, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 397
    .line 398
    .line 399
    move-result-object v0

    .line 400
    invoke-static {v0, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 401
    .line 402
    .line 403
    move-result v0

    .line 404
    if-eqz v0, :cond_534

    .line 405
    .line 406
    invoke-static {v8, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 407
    .line 408
    .line 409
    move-result v0

    .line 410
    if-eqz v0, :cond_19e

    .line 411
    .line 412
    :goto_19b
    const-wide/16 v12, 0x1000

    .line 413
    .line 414
    goto :goto_1a0

    .line 415
    :cond_19e
    move-object v3, v5

    .line 416
    goto :goto_19b

    .line 417
    :goto_1a0
    invoke-static {v1, v4, v12, v13}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 426
    .line 427
    .line 428
    move-result-object v0

    .line 429
    invoke-static {v0, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 430
    .line 431
    .line 432
    move-result v0

    .line 433
    if-eqz v0, :cond_530

    .line 434
    .line 435
    const-string v0, "vivo.ue.ksuccess"

    .line 436
    .line 437
    invoke-static {v1, v0, v12, v13}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v4

    .line 441
    const/4 v5, 0x1

    .line 442
    new-array v0, v5, [C

    .line 443
    .line 444
    const/4 v12, 0x0

    .line 445
    aput-char v34, v0, v12

    .line 446
    .line 447
    invoke-static {v4, v0}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/String;[C)Ljava/lang/String;

    .line 448
    .line 449
    .line 450
    move-result-object v0

    .line 451
    new-array v13, v5, [C

    .line 452
    .line 453
    aput-char v34, v13, v12

    .line 454
    .line 455
    invoke-static {v0, v13}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 456
    .line 457
    .line 458
    move-result-object v0

    .line 459
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 460
    .line 461
    .line 462
    move-result v13

    .line 463
    const-string v14, "vivo_ksuccess_binding"

    .line 464
    .line 465
    const/16 v11, 0x8

    .line 466
    .line 467
    if-lt v13, v11, :cond_52c

    .line 468
    .line 469
    invoke-interface {v0, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 470
    .line 471
    .line 472
    move-result-object v11

    .line 473
    const-string v12, "CMT_VIVO_UE_KSUCCESS_1"

    .line 474
    .line 475
    invoke-static {v11, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 476
    .line 477
    .line 478
    move-result v11

    .line 479
    if-eqz v11, :cond_52c

    .line 480
    .line 481
    invoke-static {v0, v5}, Lkotlin/collections/CollectionsKt;->drop(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 482
    .line 483
    .line 484
    move-result-object v0

    .line 485
    invoke-static {v0}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 486
    .line 487
    .line 488
    move-result v5

    .line 489
    invoke-static {v5}, Lkotlin/collections/MapsKt__MapsKt;->mapCapacity(I)I

    .line 490
    .line 491
    .line 492
    move-result v5

    .line 493
    const/16 v11, 0x10

    .line 494
    .line 495
    if-ge v5, v11, :cond_1f1

    .line 496
    .line 497
    move v5, v11

    .line 498
    :cond_1f1
    new-instance v11, Ljava/util/LinkedHashMap;

    .line 499
    .line 500
    invoke-direct {v11, v5}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 501
    .line 502
    .line 503
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 504
    .line 505
    .line 506
    move-result-object v0

    .line 507
    :goto_1fa
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 508
    .line 509
    .line 510
    move-result v5

    .line 511
    if-eqz v5, :cond_226

    .line 512
    .line 513
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 514
    .line 515
    .line 516
    move-result-object v5

    .line 517
    check-cast v5, Ljava/lang/String;

    .line 518
    .line 519
    const/16 v12, 0x3d

    .line 520
    .line 521
    move-object/from16 v19, v0

    .line 522
    .line 523
    const/4 v0, 0x0

    .line 524
    const/4 v13, 0x6

    .line 525
    invoke-static {v5, v12, v0, v13}, Lkotlin/text/StringsKt;->indexOf$default(Ljava/lang/CharSequence;CII)I

    .line 526
    .line 527
    .line 528
    move-result v12

    .line 529
    if-lez v12, :cond_222

    .line 530
    .line 531
    invoke-virtual {v5, v0, v12}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object v13

    .line 535
    add-int/lit8 v12, v12, 0x1

    .line 536
    .line 537
    invoke-virtual {v5, v12}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 538
    .line 539
    .line 540
    move-result-object v0

    .line 541
    invoke-interface {v11, v13, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 542
    .line 543
    .line 544
    move-object/from16 v0, v19

    .line 545
    .line 546
    goto :goto_1fa

    .line 547
    :cond_222
    invoke-static {v14}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 548
    .line 549
    .line 550
    return-object v16

    .line 551
    :cond_226
    const-string v0, "target_oem"

    .line 552
    .line 553
    invoke-virtual {v11, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 554
    .line 555
    .line 556
    move-result-object v0

    .line 557
    check-cast v0, Ljava/lang/String;

    .line 558
    .line 559
    if-nez v0, :cond_232

    .line 560
    .line 561
    move-object/from16 v0, v32

    .line 562
    .line 563
    :cond_232
    move-object/from16 v12, v45

    .line 564
    .line 565
    invoke-virtual {v11, v12}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 566
    .line 567
    .line 568
    move-result-object v5

    .line 569
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 570
    .line 571
    .line 572
    move-result-object v13

    .line 573
    invoke-static {v5, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 574
    .line 575
    .line 576
    move-result v5

    .line 577
    if-eqz v5, :cond_528

    .line 578
    .line 579
    const-string v5, "source"

    .line 580
    .line 581
    invoke-virtual {v11, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 582
    .line 583
    .line 584
    move-result-object v5

    .line 585
    invoke-static {v5, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 586
    .line 587
    .line 588
    move-result v5

    .line 589
    if-eqz v5, :cond_528

    .line 590
    .line 591
    invoke-virtual {v11, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 592
    .line 593
    .line 594
    move-result-object v5

    .line 595
    invoke-static {v5, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 596
    .line 597
    .line 598
    move-result v5

    .line 599
    if-eqz v5, :cond_528

    .line 600
    .line 601
    sget-object v5, Lcom/xuannguyen/cmtoppo/core/VivoMarketSelection;->LABELS:Ljava/util/Map;

    .line 602
    .line 603
    invoke-virtual {v2}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDirection()Ljava/lang/String;

    .line 604
    .line 605
    .line 606
    move-result-object v5

    .line 607
    iget-object v6, v2, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 608
    .line 609
    invoke-static {v0, v5, v6}, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->isValidVivoTargetOem(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 610
    .line 611
    .line 612
    move-result v5

    .line 613
    if-eqz v5, :cond_528

    .line 614
    .line 615
    const-string v5, "vivo.postfix.ok"

    .line 616
    .line 617
    const-wide/16 v13, 0x1000

    .line 618
    .line 619
    invoke-static {v1, v5, v13, v14}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 620
    .line 621
    .line 622
    move-result-object v5

    .line 623
    new-instance v11, Lorg/json/JSONObject;

    .line 624
    .line 625
    invoke-direct {v11, v5}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 626
    .line 627
    .line 628
    const-string v13, "targetOem"

    .line 629
    .line 630
    invoke-virtual {v11, v13}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 631
    .line 632
    .line 633
    move-result-object v14

    .line 634
    move-object/from16 v17, v4

    .line 635
    .line 636
    const-string v4, "localPropSha256"

    .line 637
    .line 638
    invoke-virtual {v11, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 639
    .line 640
    .line 641
    move-result-object v4

    .line 642
    move-object/from16 v18, v13

    .line 643
    .line 644
    const-string v13, "reserved256Sha256"

    .line 645
    .line 646
    invoke-virtual {v11, v13}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 647
    .line 648
    .line 649
    move-result-object v13

    .line 650
    move-object/from16 v43, v3

    .line 651
    .line 652
    const-string v3, "localPropBytes"

    .line 653
    .line 654
    move-object/from16 v48, v8

    .line 655
    .line 656
    move-object/from16 v45, v9

    .line 657
    .line 658
    const-wide/16 v8, -0x1

    .line 659
    .line 660
    invoke-virtual {v11, v3, v8, v9}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    .line 661
    .line 662
    .line 663
    move-result-wide v8

    .line 664
    invoke-virtual {v2}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDirection()Ljava/lang/String;

    .line 665
    .line 666
    .line 667
    move-result-object v3

    .line 668
    move-wide/from16 v31, v8

    .line 669
    .line 670
    const-string v8, "global_to_cn"

    .line 671
    .line 672
    invoke-virtual {v3, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 673
    .line 674
    .line 675
    move-result v3

    .line 676
    const-wide/16 v49, 0x0

    .line 677
    .line 678
    if-nez v3, :cond_2c5

    .line 679
    .line 680
    const-string v3, "direction"

    .line 681
    .line 682
    invoke-virtual {v11, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 683
    .line 684
    .line 685
    move-result-object v3

    .line 686
    invoke-static {v3, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 687
    .line 688
    .line 689
    move-result v3

    .line 690
    if-nez v3, :cond_2c5

    .line 691
    .line 692
    const-string v3, "origPreloadAbsent"

    .line 693
    .line 694
    const/4 v8, 0x0

    .line 695
    invoke-virtual {v11, v3, v8}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 696
    .line 697
    .line 698
    move-result v3

    .line 699
    if-eqz v3, :cond_2bd

    .line 700
    .line 701
    goto :goto_2c5

    .line 702
    :cond_2bd
    cmp-long v3, v31, v49

    .line 703
    .line 704
    if-lez v3, :cond_2c3

    .line 705
    .line 706
    :goto_2c1
    const/4 v3, 0x1

    .line 707
    goto :goto_2ca

    .line 708
    :cond_2c3
    const/4 v3, 0x0

    .line 709
    goto :goto_2ca

    .line 710
    :cond_2c5
    :goto_2c5
    cmp-long v3, v31, v49

    .line 711
    .line 712
    if-ltz v3, :cond_2c3

    .line 713
    .line 714
    goto :goto_2c1

    .line 715
    :goto_2ca
    invoke-virtual {v2}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoCalibrat19Required()Z

    .line 716
    .line 717
    .line 718
    move-result v8

    .line 719
    if-nez v8, :cond_2ed

    .line 720
    .line 721
    const-string v8, "mt6993_39"

    .line 722
    .line 723
    const-string v9, "mt6995_39"

    .line 724
    .line 725
    move/from16 v19, v3

    .line 726
    .line 727
    const-string v3, "mt6991_39"

    .line 728
    .line 729
    filled-new-array {v3, v8, v9}, [Ljava/lang/String;

    .line 730
    .line 731
    .line 732
    move-result-object v3

    .line 733
    invoke-static {v3}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 734
    .line 735
    .line 736
    move-result-object v3

    .line 737
    invoke-virtual {v2}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoCalibratMode()Ljava/lang/String;

    .line 738
    .line 739
    .line 740
    move-result-object v8

    .line 741
    invoke-interface {v3, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 742
    .line 743
    .line 744
    move-result v3

    .line 745
    if-eqz v3, :cond_2eb

    .line 746
    .line 747
    goto :goto_2ef

    .line 748
    :cond_2eb
    const/4 v8, 0x0

    .line 749
    goto :goto_303

    .line 750
    :cond_2ed
    move/from16 v19, v3

    .line 751
    .line 752
    :goto_2ef
    const-string v3, "calibrat19Verified"

    .line 753
    .line 754
    const/4 v8, 0x0

    .line 755
    invoke-virtual {v11, v3, v8}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 756
    .line 757
    .line 758
    move-result v3

    .line 759
    if-nez v3, :cond_303

    .line 760
    .line 761
    const-string v3, "calibratVerified"

    .line 762
    .line 763
    invoke-virtual {v11, v3, v8}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 764
    .line 765
    .line 766
    move-result v3

    .line 767
    if-eqz v3, :cond_301

    .line 768
    .line 769
    goto :goto_303

    .line 770
    :cond_301
    move v3, v8

    .line 771
    goto :goto_304

    .line 772
    :cond_303
    :goto_303
    const/4 v3, 0x1

    .line 773
    :goto_304
    invoke-virtual {v11, v15, v8}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 774
    .line 775
    .line 776
    move-result v9

    .line 777
    const/4 v8, 0x1

    .line 778
    if-ne v9, v8, :cond_524

    .line 779
    .line 780
    const-string v8, "verified"

    .line 781
    .line 782
    const/4 v9, 0x0

    .line 783
    invoke-virtual {v11, v8, v9}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 784
    .line 785
    .line 786
    move-result v11

    .line 787
    if-eqz v11, :cond_524

    .line 788
    .line 789
    invoke-static {v14, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 790
    .line 791
    .line 792
    move-result v0

    .line 793
    if-eqz v0, :cond_524

    .line 794
    .line 795
    invoke-virtual {v2}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDirection()Ljava/lang/String;

    .line 796
    .line 797
    .line 798
    move-result-object v0

    .line 799
    invoke-static {v14, v0, v6}, Lcom/xuannguyen/cmtoppo/core/VivoMarketSelection;->isValidTargetOem(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 800
    .line 801
    .line 802
    move-result v0

    .line 803
    if-eqz v0, :cond_524

    .line 804
    .line 805
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 806
    .line 807
    .line 808
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->HEX64:Lkotlin/text/Regex;

    .line 809
    .line 810
    invoke-virtual {v6, v4}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 811
    .line 812
    .line 813
    move-result v0

    .line 814
    if-eqz v0, :cond_524

    .line 815
    .line 816
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 817
    .line 818
    .line 819
    invoke-virtual {v6, v13}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 820
    .line 821
    .line 822
    move-result v0

    .line 823
    if-eqz v0, :cond_524

    .line 824
    .line 825
    if-eqz v19, :cond_524

    .line 826
    .line 827
    if-eqz v3, :cond_524

    .line 828
    .line 829
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 830
    .line 831
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession;->BUILTIN_BOM_CAL_PLANS:Ljava/util/Map;

    .line 832
    .line 833
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->readTargetOem(Ljava/io/File;)Ljava/lang/String;

    .line 834
    .line 835
    .line 836
    move-result-object v0

    .line 837
    if-eqz v0, :cond_353

    .line 838
    .line 839
    invoke-virtual {v0, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 840
    .line 841
    .line 842
    move-result v0

    .line 843
    if-eqz v0, :cond_34d

    .line 844
    .line 845
    goto :goto_353

    .line 846
    :cond_34d
    const-string v0, "vivo_target_oem_whitelist"

    .line 847
    .line 848
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 849
    .line 850
    .line 851
    return-object v16

    .line 852
    :cond_353
    :goto_353
    new-instance v0, Ljava/io/File;

    .line 853
    .line 854
    const-string v3, "vivo_nv_backup.wire"

    .line 855
    .line 856
    invoke-direct {v0, v1, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 857
    .line 858
    .line 859
    invoke-virtual {v0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 860
    .line 861
    .line 862
    move-result-object v3

    .line 863
    sget-object v9, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 864
    .line 865
    filled-new-array {v9}, [Ljava/nio/file/LinkOption;

    .line 866
    .line 867
    .line 868
    move-result-object v9

    .line 869
    invoke-static {v3, v9}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 870
    .line 871
    .line 872
    move-result v3

    .line 873
    if-eqz v3, :cond_3a7

    .line 874
    .line 875
    invoke-static {v0}, Lkotlin/io/FilesKt;->readLines$default(Ljava/io/File;)Ljava/util/ArrayList;

    .line 876
    .line 877
    .line 878
    move-result-object v0

    .line 879
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 880
    .line 881
    .line 882
    move-result v3

    .line 883
    const/4 v9, 0x0

    .line 884
    :goto_373
    const-string v11, "target_oem="

    .line 885
    .line 886
    if-ge v9, v3, :cond_392

    .line 887
    .line 888
    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 889
    .line 890
    .line 891
    move-result-object v19

    .line 892
    add-int/lit8 v9, v9, 0x1

    .line 893
    .line 894
    move-object/from16 v31, v0

    .line 895
    .line 896
    move-object/from16 v0, v19

    .line 897
    .line 898
    check-cast v0, Ljava/lang/String;

    .line 899
    .line 900
    move/from16 v32, v3

    .line 901
    .line 902
    const/4 v3, 0x0

    .line 903
    invoke-static {v0, v11, v3}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 904
    .line 905
    .line 906
    move-result v0

    .line 907
    if-eqz v0, :cond_38d

    .line 908
    .line 909
    goto :goto_394

    .line 910
    :cond_38d
    move-object/from16 v0, v31

    .line 911
    .line 912
    move/from16 v3, v32

    .line 913
    .line 914
    goto :goto_373

    .line 915
    :cond_392
    move-object/from16 v19, v16

    .line 916
    .line 917
    :goto_394
    move-object/from16 v0, v19

    .line 918
    .line 919
    check-cast v0, Ljava/lang/String;

    .line 920
    .line 921
    if-eqz v0, :cond_39f

    .line 922
    .line 923
    invoke-static {v11, v0}, Lkotlin/text/StringsKt;->removePrefix(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    .line 924
    .line 925
    .line 926
    move-result-object v0

    .line 927
    goto :goto_3a1

    .line 928
    :cond_39f
    move-object/from16 v0, v16

    .line 929
    .line 930
    :goto_3a1
    invoke-static {v0, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 931
    .line 932
    .line 933
    move-result v0

    .line 934
    if-eqz v0, :cond_3a9

    .line 935
    .line 936
    :cond_3a7
    move-object v9, v4

    .line 937
    goto :goto_3af

    .line 938
    :cond_3a9
    const-string v0, "vivo_nv_backup_receipt"

    .line 939
    .line 940
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 941
    .line 942
    .line 943
    return-object v16

    .line 944
    :goto_3af
    const-wide/16 v3, 0x400

    .line 945
    .line 946
    move-object/from16 v0, v46

    .line 947
    .line 948
    invoke-static {v1, v0, v3, v4}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 949
    .line 950
    .line 951
    move-result-object v0

    .line 952
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 953
    .line 954
    .line 955
    move-result-object v0

    .line 956
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 957
    .line 958
    .line 959
    move-result-object v0

    .line 960
    const-string v3, "INSTALL_COMMITTED; vivo_postfix_ok; target_oem="

    .line 961
    .line 962
    invoke-virtual {v3, v14}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 963
    .line 964
    .line 965
    move-result-object v3

    .line 966
    const/4 v4, 0x0

    .line 967
    invoke-static {v0, v3, v4}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 968
    .line 969
    .line 970
    move-result v0

    .line 971
    if-eqz v0, :cond_520

    .line 972
    .line 973
    :try_start_3cc
    const-string v0, "license.wire"
    :try_end_3ce
    .catchall {:try_start_3cc .. :try_end_3ce} :catchall_425

    .line 974
    .line 975
    move/from16 v44, v4

    .line 976
    .line 977
    move-object v3, v5

    .line 978
    const-wide/16 v4, 0x800

    .line 979
    .line 980
    :try_start_3d3
    invoke-static {v1, v0, v4, v5}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 981
    .line 982
    .line 983
    move-result-object v0

    .line 984
    const/4 v5, 0x1

    .line 985
    new-array v4, v5, [C

    .line 986
    .line 987
    aput-char v34, v4, v44

    .line 988
    .line 989
    invoke-static {v0, v4}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 990
    .line 991
    .line 992
    move-result-object v0

    .line 993
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 994
    .line 995
    .line 996
    move-result v4

    .line 997
    const/16 v5, 0xc

    .line 998
    .line 999
    if-ne v4, v5, :cond_40b

    .line 1000
    .line 1001
    move/from16 v4, v44

    .line 1002
    .line 1003
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1004
    .line 1005
    .line 1006
    move-result-object v4

    .line 1007
    const-string v5, "CMT_LICENSE_1"

    .line 1008
    .line 1009
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1010
    .line 1011
    .line 1012
    move-result v4

    .line 1013
    if-eqz v4, :cond_40b

    .line 1014
    .line 1015
    const/16 v11, 0x8

    .line 1016
    .line 1017
    invoke-interface {v0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1018
    .line 1019
    .line 1020
    move-result-object v4
    :try_end_3fc
    .catchall {:try_start_3d3 .. :try_end_3fc} :catchall_407

    .line 1021
    move-object/from16 v5, v42

    .line 1022
    .line 1023
    :try_start_3fe
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1024
    .line 1025
    .line 1026
    move-result v4

    .line 1027
    if-eqz v4, :cond_40d

    .line 1028
    .line 1029
    goto :goto_40f

    .line 1030
    :catchall_405
    move-exception v0

    .line 1031
    goto :goto_428

    .line 1032
    :catchall_407
    move-exception v0

    .line 1033
    :goto_408
    move-object/from16 v5, v42

    .line 1034
    .line 1035
    goto :goto_428

    .line 1036
    :cond_40b
    move-object/from16 v5, v42

    .line 1037
    .line 1038
    :cond_40d
    move-object/from16 v0, v16

    .line 1039
    .line 1040
    :goto_40f
    if-eqz v0, :cond_422

    .line 1041
    .line 1042
    move/from16 v4, v34

    .line 1043
    .line 1044
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1045
    .line 1046
    .line 1047
    move-result-object v0

    .line 1048
    check-cast v0, Ljava/lang/String;

    .line 1049
    .line 1050
    if-eqz v0, :cond_422

    .line 1051
    .line 1052
    invoke-virtual {v6, v0}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 1053
    .line 1054
    .line 1055
    move-result v4
    :try_end_41f
    .catchall {:try_start_3fe .. :try_end_41f} :catchall_405

    .line 1056
    if-eqz v4, :cond_422

    .line 1057
    .line 1058
    goto :goto_42c

    .line 1059
    :cond_422
    move-object/from16 v0, v16

    .line 1060
    .line 1061
    goto :goto_42c

    .line 1062
    :catchall_425
    move-exception v0

    .line 1063
    move-object v3, v5

    .line 1064
    goto :goto_408

    .line 1065
    :goto_428
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 1066
    .line 1067
    .line 1068
    move-result-object v0

    .line 1069
    :goto_42c
    instance-of v4, v0, Lkotlin/Result$Failure;

    .line 1070
    .line 1071
    if-eqz v4, :cond_432

    .line 1072
    .line 1073
    move-object/from16 v0, v16

    .line 1074
    .line 1075
    :cond_432
    check-cast v0, Ljava/lang/String;

    .line 1076
    .line 1077
    if-nez v0, :cond_45f

    .line 1078
    .line 1079
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 1080
    .line 1081
    if-eqz v0, :cond_44e

    .line 1082
    .line 1083
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 1084
    .line 1085
    .line 1086
    move-result-object v2

    .line 1087
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1088
    .line 1089
    .line 1090
    invoke-virtual {v0, v5, v2}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->deploymentHelperHash(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1091
    .line 1092
    .line 1093
    move-result-object v0

    .line 1094
    if-eqz v0, :cond_44e

    .line 1095
    .line 1096
    invoke-virtual {v6, v0}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 1097
    .line 1098
    .line 1099
    move-result v2

    .line 1100
    if-eqz v2, :cond_44e

    .line 1101
    .line 1102
    goto :goto_450

    .line 1103
    :cond_44e
    move-object/from16 v0, v16

    .line 1104
    .line 1105
    :goto_450
    if-nez v0, :cond_45f

    .line 1106
    .line 1107
    sget-object v0, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 1108
    .line 1109
    invoke-virtual {v3, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 1110
    .line 1111
    .line 1112
    move-result-object v0

    .line 1113
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1114
    .line 1115
    .line 1116
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 1117
    .line 1118
    .line 1119
    move-result-object v0

    .line 1120
    :cond_45f
    new-instance v2, Lorg/json/JSONObject;

    .line 1121
    .line 1122
    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    .line 1123
    .line 1124
    .line 1125
    const/4 v5, 0x1

    .line 1126
    invoke-virtual {v2, v15, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 1127
    .line 1128
    .line 1129
    move-result-object v2

    .line 1130
    move-object/from16 v4, v39

    .line 1131
    .line 1132
    move-object/from16 v5, v40

    .line 1133
    .line 1134
    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1135
    .line 1136
    .line 1137
    move-result-object v2

    .line 1138
    const-string v4, "oem"

    .line 1139
    .line 1140
    const-string v5, "vivo"

    .line 1141
    .line 1142
    invoke-virtual {v2, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1143
    .line 1144
    .line 1145
    move-result-object v2

    .line 1146
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 1147
    .line 1148
    .line 1149
    move-result-object v1

    .line 1150
    invoke-virtual {v2, v12, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1151
    .line 1152
    .line 1153
    move-result-object v1

    .line 1154
    const/4 v2, 0x3

    .line 1155
    invoke-interface {v10, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1156
    .line 1157
    .line 1158
    move-result-object v2

    .line 1159
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1160
    .line 1161
    move-object/from16 v5, v36

    .line 1162
    .line 1163
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1164
    .line 1165
    .line 1166
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1167
    .line 1168
    .line 1169
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1170
    .line 1171
    .line 1172
    move-result-object v2

    .line 1173
    sget-object v4, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 1174
    .line 1175
    invoke-virtual {v2, v4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 1176
    .line 1177
    .line 1178
    move-result-object v2

    .line 1179
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1180
    .line 1181
    .line 1182
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 1183
    .line 1184
    .line 1185
    move-result-object v2

    .line 1186
    move-object/from16 v5, v35

    .line 1187
    .line 1188
    invoke-virtual {v1, v5, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1189
    .line 1190
    .line 1191
    move-result-object v1

    .line 1192
    move-object/from16 v2, v33

    .line 1193
    .line 1194
    invoke-virtual {v1, v2, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1195
    .line 1196
    .line 1197
    move-result-object v1

    .line 1198
    move-object/from16 v2, v29

    .line 1199
    .line 1200
    move-object/from16 v5, v30

    .line 1201
    .line 1202
    invoke-virtual {v1, v5, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1203
    .line 1204
    .line 1205
    move-result-object v1

    .line 1206
    move-object/from16 v5, v28

    .line 1207
    .line 1208
    move-object/from16 v2, v45

    .line 1209
    .line 1210
    invoke-virtual {v1, v5, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1211
    .line 1212
    .line 1213
    move-result-object v1

    .line 1214
    move-object/from16 v2, v27

    .line 1215
    .line 1216
    invoke-virtual {v1, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1217
    .line 1218
    .line 1219
    move-result-object v0

    .line 1220
    move-object/from16 v2, v38

    .line 1221
    .line 1222
    move-object/from16 v1, v48

    .line 1223
    .line 1224
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1225
    .line 1226
    .line 1227
    move-result-object v0

    .line 1228
    move-object/from16 v1, v37

    .line 1229
    .line 1230
    move-object/from16 v5, v43

    .line 1231
    .line 1232
    invoke-virtual {v0, v1, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1233
    .line 1234
    .line 1235
    move-result-object v0

    .line 1236
    move-object/from16 v1, v18

    .line 1237
    .line 1238
    invoke-virtual {v0, v1, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1239
    .line 1240
    .line 1241
    move-result-object v0

    .line 1242
    const/4 v5, 0x1

    .line 1243
    invoke-virtual {v0, v8, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 1244
    .line 1245
    .line 1246
    move-result-object v0

    .line 1247
    move-object/from16 v1, v25

    .line 1248
    .line 1249
    move-object/from16 v2, v41

    .line 1250
    .line 1251
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1252
    .line 1253
    .line 1254
    move-result-object v0

    .line 1255
    move-object/from16 v1, v24

    .line 1256
    .line 1257
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1258
    .line 1259
    .line 1260
    move-result-object v0

    .line 1261
    move-object/from16 v1, v17

    .line 1262
    .line 1263
    invoke-virtual {v1, v4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 1264
    .line 1265
    .line 1266
    move-result-object v1

    .line 1267
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1268
    .line 1269
    .line 1270
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 1271
    .line 1272
    .line 1273
    move-result-object v1

    .line 1274
    move-object/from16 v2, v23

    .line 1275
    .line 1276
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1277
    .line 1278
    .line 1279
    move-result-object v0

    .line 1280
    invoke-virtual {v3, v4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 1281
    .line 1282
    .line 1283
    move-result-object v1

    .line 1284
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1285
    .line 1286
    .line 1287
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 1288
    .line 1289
    .line 1290
    move-result-object v1

    .line 1291
    move-object/from16 v2, v22

    .line 1292
    .line 1293
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1294
    .line 1295
    .line 1296
    move-result-object v0

    .line 1297
    move-object/from16 v1, v21

    .line 1298
    .line 1299
    invoke-virtual {v0, v1, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1300
    .line 1301
    .line 1302
    move-result-object v0

    .line 1303
    move-object/from16 v9, v20

    .line 1304
    .line 1305
    invoke-virtual {v0, v9, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1306
    .line 1307
    .line 1308
    move-result-object v0

    .line 1309
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1310
    .line 1311
    .line 1312
    return-object v0

    .line 1313
    :cond_520
    invoke-static/range {v47 .. v47}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1314
    .line 1315
    .line 1316
    return-object v16

    .line 1317
    :cond_524
    invoke-static/range {v47 .. v47}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1318
    .line 1319
    .line 1320
    return-object v16

    .line 1321
    :cond_528
    invoke-static {v14}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1322
    .line 1323
    .line 1324
    return-object v16

    .line 1325
    :cond_52c
    invoke-static {v14}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1326
    .line 1327
    .line 1328
    return-object v16

    .line 1329
    :cond_530
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1330
    .line 1331
    .line 1332
    return-object v16

    .line 1333
    :cond_534
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1334
    .line 1335
    .line 1336
    return-object v16

    .line 1337
    :cond_538
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1338
    .line 1339
    .line 1340
    return-object v16

    .line 1341
    :cond_53c
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1342
    .line 1343
    .line 1344
    return-object v16

    .line 1345
    :cond_540
    const-string v0, "vivo_trust_restore"

    .line 1346
    .line 1347
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1348
    .line 1349
    .line 1350
    return-object v16

    .line 1351
    :cond_546
    move-object/from16 v47, v2

    .line 1352
    .line 1353
    invoke-static/range {v47 .. v47}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1354
    .line 1355
    .line 1356
    return-object v16

    .line 1357
    :cond_54c
    move-object/from16 v2, v27

    .line 1358
    .line 1359
    move-object/from16 v27, v5

    .line 1360
    .line 1361
    move-object/from16 v5, v30

    .line 1362
    .line 1363
    move-object/from16 v30, v12

    .line 1364
    .line 1365
    move-object v12, v13

    .line 1366
    move-object/from16 v13, v29

    .line 1367
    .line 1368
    move-object/from16 v29, v2

    .line 1369
    .line 1370
    move-object/from16 v46, v0

    .line 1371
    .line 1372
    move-object/from16 v51, v24

    .line 1373
    .line 1374
    move-object/from16 v52, v25

    .line 1375
    .line 1376
    move-object/from16 v53, v37

    .line 1377
    .line 1378
    move-object/from16 v54, v38

    .line 1379
    .line 1380
    move-object/from16 v2, v40

    .line 1381
    .line 1382
    move-object/from16 v55, v41

    .line 1383
    .line 1384
    move-object/from16 v25, v3

    .line 1385
    .line 1386
    move-object/from16 v24, v23

    .line 1387
    .line 1388
    move-object/from16 v3, v28

    .line 1389
    .line 1390
    move-object/from16 v28, v8

    .line 1391
    .line 1392
    move-object/from16 v23, v22

    .line 1393
    .line 1394
    move-object/from16 v8, v33

    .line 1395
    .line 1396
    move-object/from16 v22, v21

    .line 1397
    .line 1398
    move-object/from16 v21, v20

    .line 1399
    .line 1400
    move-object/from16 v20, v6

    .line 1401
    .line 1402
    move-object v6, v9

    .line 1403
    move-object/from16 v9, v39

    .line 1404
    .line 1405
    new-instance v0, Lorg/json/JSONObject;

    .line 1406
    .line 1407
    move-object/from16 v33, v14

    .line 1408
    .line 1409
    const-string v14, "install.commit.json"

    .line 1410
    .line 1411
    move-object/from16 v39, v4

    .line 1412
    .line 1413
    move-object/from16 v38, v10

    .line 1414
    .line 1415
    move-object/from16 v37, v11

    .line 1416
    .line 1417
    const-wide/16 v10, 0x1000

    .line 1418
    .line 1419
    invoke-static {v1, v14, v10, v11}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 1420
    .line 1421
    .line 1422
    move-result-object v4

    .line 1423
    invoke-direct {v0, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 1424
    .line 1425
    .line 1426
    invoke-virtual {v0, v15}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 1427
    .line 1428
    .line 1429
    move-result v4

    .line 1430
    const/4 v11, 0x1

    .line 1431
    if-ne v4, v11, :cond_a39

    .line 1432
    .line 1433
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1434
    .line 1435
    .line 1436
    move-result-object v2

    .line 1437
    invoke-static {v2, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1438
    .line 1439
    .line 1440
    move-result v2

    .line 1441
    if-eqz v2, :cond_a39

    .line 1442
    .line 1443
    invoke-virtual {v0, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1444
    .line 1445
    .line 1446
    move-result-object v2

    .line 1447
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 1448
    .line 1449
    .line 1450
    move-result-object v4

    .line 1451
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1452
    .line 1453
    .line 1454
    move-result v2

    .line 1455
    if-eqz v2, :cond_a35

    .line 1456
    .line 1457
    invoke-virtual {v0, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1458
    .line 1459
    .line 1460
    move-result-object v2

    .line 1461
    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1462
    .line 1463
    .line 1464
    move-result v2

    .line 1465
    if-eqz v2, :cond_a35

    .line 1466
    .line 1467
    invoke-virtual {v0, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1468
    .line 1469
    .line 1470
    move-result-object v2

    .line 1471
    invoke-static {v2, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1472
    .line 1473
    .line 1474
    move-result v2

    .line 1475
    if-eqz v2, :cond_a35

    .line 1476
    .line 1477
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1478
    .line 1479
    .line 1480
    move-result-object v2

    .line 1481
    invoke-static {v2, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1482
    .line 1483
    .line 1484
    move-result v2

    .line 1485
    if-eqz v2, :cond_a35

    .line 1486
    .line 1487
    const-wide/32 v2, 0x10000

    .line 1488
    .line 1489
    .line 1490
    move-object/from16 v4, v37

    .line 1491
    .line 1492
    invoke-static {v1, v4, v2, v3}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 1493
    .line 1494
    .line 1495
    move-result-object v4

    .line 1496
    move-object/from16 v5, v38

    .line 1497
    .line 1498
    invoke-virtual {v4, v5}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 1499
    .line 1500
    .line 1501
    move-result-object v8

    .line 1502
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1503
    .line 1504
    .line 1505
    invoke-static {v8}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 1506
    .line 1507
    .line 1508
    move-result-object v8

    .line 1509
    invoke-virtual {v8, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1510
    .line 1511
    .line 1512
    move-result v8

    .line 1513
    if-eqz v8, :cond_a31

    .line 1514
    .line 1515
    invoke-static {v4}, Lkotlin/text/StringsKt;->lineSequence(Ljava/lang/CharSequence;)Lkotlin/io/LinesSequence;

    .line 1516
    .line 1517
    .line 1518
    move-result-object v4

    .line 1519
    invoke-static {v4}, Lkotlin/sequences/SequencesKt;->toList(Lkotlin/sequences/Sequence;)Ljava/util/List;

    .line 1520
    .line 1521
    .line 1522
    move-result-object v4

    .line 1523
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1524
    .line 1525
    .line 1526
    move-result v8

    .line 1527
    const/16 v11, 0x8

    .line 1528
    .line 1529
    if-le v8, v11, :cond_a2d

    .line 1530
    .line 1531
    const/4 v8, 0x0

    .line 1532
    invoke-interface {v4, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1533
    .line 1534
    .line 1535
    move-result-object v9

    .line 1536
    const-string v8, "CMT_SESSION_2"

    .line 1537
    .line 1538
    invoke-static {v9, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1539
    .line 1540
    .line 1541
    move-result v8

    .line 1542
    if-eqz v8, :cond_a2d

    .line 1543
    .line 1544
    const/4 v11, 0x1

    .line 1545
    invoke-interface {v4, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1546
    .line 1547
    .line 1548
    move-result-object v8

    .line 1549
    invoke-static {v8, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1550
    .line 1551
    .line 1552
    move-result v8

    .line 1553
    if-eqz v8, :cond_a2d

    .line 1554
    .line 1555
    const/4 v8, 0x5

    .line 1556
    invoke-interface {v4, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1557
    .line 1558
    .line 1559
    move-result-object v9

    .line 1560
    check-cast v9, Ljava/lang/CharSequence;

    .line 1561
    .line 1562
    invoke-static {v9}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 1563
    .line 1564
    .line 1565
    move-result v8

    .line 1566
    if-nez v8, :cond_a2d

    .line 1567
    .line 1568
    invoke-virtual/range {v30 .. v30}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    .line 1569
    .line 1570
    .line 1571
    move-result v8

    .line 1572
    const-string v9, "keep"

    .line 1573
    .line 1574
    if-eqz v8, :cond_66a

    .line 1575
    .line 1576
    move-object/from16 v8, v39

    .line 1577
    .line 1578
    const-wide/16 v10, 0x1000

    .line 1579
    .line 1580
    invoke-static {v1, v8, v10, v11}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 1581
    .line 1582
    .line 1583
    move-result-object v8

    .line 1584
    invoke-static {v8}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1585
    .line 1586
    .line 1587
    move-result-object v8

    .line 1588
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1589
    .line 1590
    .line 1591
    move-result-object v8

    .line 1592
    move-object/from16 v10, v33

    .line 1593
    .line 1594
    filled-new-array {v9, v10}, [Ljava/lang/String;

    .line 1595
    .line 1596
    .line 1597
    move-result-object v11

    .line 1598
    invoke-static {v11}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 1599
    .line 1600
    .line 1601
    move-result-object v11

    .line 1602
    invoke-interface {v11, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 1603
    .line 1604
    .line 1605
    move-result v11

    .line 1606
    if-eqz v11, :cond_666

    .line 1607
    .line 1608
    const/4 v11, 0x7

    .line 1609
    invoke-interface {v4, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1610
    .line 1611
    .line 1612
    move-result-object v12

    .line 1613
    invoke-static {v12, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1614
    .line 1615
    .line 1616
    move-result v11

    .line 1617
    if-eqz v11, :cond_666

    .line 1618
    .line 1619
    move-object/from16 v12, v30

    .line 1620
    .line 1621
    iget-boolean v11, v12, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    .line 1622
    .line 1623
    if-nez v11, :cond_663

    .line 1624
    .line 1625
    iget-boolean v11, v12, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    .line 1626
    .line 1627
    if-eqz v11, :cond_65d

    .line 1628
    .line 1629
    move-object v9, v10

    .line 1630
    :cond_65d
    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1631
    .line 1632
    .line 1633
    move-result v8

    .line 1634
    if-eqz v8, :cond_666

    .line 1635
    .line 1636
    :cond_663
    :goto_663
    move-object/from16 v8, v35

    .line 1637
    .line 1638
    goto :goto_678

    .line 1639
    :cond_666
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1640
    .line 1641
    .line 1642
    return-object v16

    .line 1643
    :cond_66a
    move-object/from16 v12, v30

    .line 1644
    .line 1645
    const/4 v11, 0x7

    .line 1646
    invoke-interface {v4, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1647
    .line 1648
    .line 1649
    move-result-object v8

    .line 1650
    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1651
    .line 1652
    .line 1653
    move-result v8

    .line 1654
    if-eqz v8, :cond_a29

    .line 1655
    .line 1656
    goto :goto_663

    .line 1657
    :goto_678
    invoke-virtual {v0, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1658
    .line 1659
    .line 1660
    move-result-object v8

    .line 1661
    const/4 v9, 0x5

    .line 1662
    invoke-interface {v4, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1663
    .line 1664
    .line 1665
    move-result-object v4

    .line 1666
    new-instance v9, Ljava/lang/StringBuilder;

    .line 1667
    .line 1668
    move-object/from16 v10, v36

    .line 1669
    .line 1670
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1671
    .line 1672
    .line 1673
    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1674
    .line 1675
    .line 1676
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1677
    .line 1678
    .line 1679
    move-result-object v4

    .line 1680
    invoke-virtual {v4, v5}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 1681
    .line 1682
    .line 1683
    move-result-object v4

    .line 1684
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1685
    .line 1686
    .line 1687
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 1688
    .line 1689
    .line 1690
    move-result-object v4

    .line 1691
    invoke-static {v8, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1692
    .line 1693
    .line 1694
    move-result v4

    .line 1695
    if-eqz v4, :cond_a25

    .line 1696
    .line 1697
    move-object/from16 v4, v29

    .line 1698
    .line 1699
    invoke-virtual {v0, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1700
    .line 1701
    .line 1702
    move-result-object v4

    .line 1703
    const-string v5, "[a-f0-9]{64}"

    .line 1704
    .line 1705
    invoke-static {v4, v5, v4}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m$1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 1706
    .line 1707
    .line 1708
    move-result v8

    .line 1709
    if-eqz v8, :cond_a21

    .line 1710
    .line 1711
    const-string v8, "executor.request"

    .line 1712
    .line 1713
    const-wide/16 v10, 0x1000

    .line 1714
    .line 1715
    invoke-static {v1, v8, v10, v11}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 1716
    .line 1717
    .line 1718
    move-result-object v8

    .line 1719
    invoke-static {v8}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1720
    .line 1721
    .line 1722
    move-result-object v8

    .line 1723
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1724
    .line 1725
    .line 1726
    move-result-object v8

    .line 1727
    invoke-static {v8}, Lkotlin/text/StringsKt;->lines(Ljava/lang/String;)Ljava/util/List;

    .line 1728
    .line 1729
    .line 1730
    move-result-object v8

    .line 1731
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 1732
    .line 1733
    .line 1734
    move-result v9

    .line 1735
    const/4 v11, 0x7

    .line 1736
    if-ne v9, v11, :cond_a1d

    .line 1737
    .line 1738
    const/4 v9, 0x0

    .line 1739
    invoke-interface {v8, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1740
    .line 1741
    .line 1742
    move-result-object v10

    .line 1743
    const-string v9, "CMT_EXECUTOR_REQUEST_2"

    .line 1744
    .line 1745
    invoke-static {v10, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1746
    .line 1747
    .line 1748
    move-result v9

    .line 1749
    if-eqz v9, :cond_a1d

    .line 1750
    .line 1751
    const/4 v9, 0x5

    .line 1752
    const/4 v11, 0x1

    .line 1753
    invoke-interface {v8, v11, v9}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 1754
    .line 1755
    .line 1756
    move-result-object v8

    .line 1757
    filled-new-array {v7, v13, v6, v4}, [Ljava/lang/String;

    .line 1758
    .line 1759
    .line 1760
    move-result-object v9

    .line 1761
    invoke-static {v9}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 1762
    .line 1763
    .line 1764
    move-result-object v9

    .line 1765
    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1766
    .line 1767
    .line 1768
    move-result v8

    .line 1769
    if-eqz v8, :cond_a1d

    .line 1770
    .line 1771
    move-object/from16 v8, v28

    .line 1772
    .line 1773
    const-wide/16 v10, 0x1000

    .line 1774
    .line 1775
    invoke-static {v1, v8, v10, v11}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 1776
    .line 1777
    .line 1778
    move-result-object v8

    .line 1779
    invoke-static {v8}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1780
    .line 1781
    .line 1782
    move-result-object v8

    .line 1783
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1784
    .line 1785
    .line 1786
    move-result-object v8

    .line 1787
    move-object/from16 v9, v25

    .line 1788
    .line 1789
    move-object/from16 v10, v27

    .line 1790
    .line 1791
    filled-new-array {v10, v9}, [Ljava/lang/String;

    .line 1792
    .line 1793
    .line 1794
    move-result-object v11

    .line 1795
    invoke-static {v11}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 1796
    .line 1797
    .line 1798
    move-result-object v11

    .line 1799
    invoke-interface {v11, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 1800
    .line 1801
    .line 1802
    move-result v11

    .line 1803
    if-eqz v11, :cond_a19

    .line 1804
    .line 1805
    move-object/from16 v11, v54

    .line 1806
    .line 1807
    invoke-virtual {v0, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1808
    .line 1809
    .line 1810
    move-result-object v15

    .line 1811
    invoke-static {v15, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1812
    .line 1813
    .line 1814
    move-result v15

    .line 1815
    if-eqz v15, :cond_a19

    .line 1816
    .line 1817
    move-object/from16 v15, v53

    .line 1818
    .line 1819
    invoke-virtual {v0, v15}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1820
    .line 1821
    .line 1822
    move-result-object v2

    .line 1823
    invoke-static {v8, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1824
    .line 1825
    .line 1826
    move-result v3

    .line 1827
    if-eqz v3, :cond_726

    .line 1828
    .line 1829
    move-object v3, v9

    .line 1830
    goto :goto_727

    .line 1831
    :cond_726
    move-object v3, v10

    .line 1832
    :goto_727
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1833
    .line 1834
    .line 1835
    move-result v2

    .line 1836
    if-eqz v2, :cond_a19

    .line 1837
    .line 1838
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    .line 1839
    .line 1840
    .line 1841
    move-result v2

    .line 1842
    if-eqz v2, :cond_740

    .line 1843
    .line 1844
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getTargetBootArt()Z

    .line 1845
    .line 1846
    .line 1847
    move-result v2

    .line 1848
    if-nez v2, :cond_740

    .line 1849
    .line 1850
    iget-boolean v2, v12, Lcom/xuannguyen/cmtoppo/core/RomProfile;->preparesArt:Z

    .line 1851
    .line 1852
    if-nez v2, :cond_740

    .line 1853
    .line 1854
    const-string v2, "engine-postinstall.json"

    .line 1855
    .line 1856
    goto :goto_742

    .line 1857
    :cond_740
    const-string v2, "art-target-boot.json"

    .line 1858
    .line 1859
    :goto_742
    new-instance v3, Lkotlin/Pair;

    .line 1860
    .line 1861
    const-string v8, "verified.ok"

    .line 1862
    .line 1863
    move-object/from16 v9, v24

    .line 1864
    .line 1865
    invoke-direct {v3, v8, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1866
    .line 1867
    .line 1868
    new-instance v8, Lkotlin/Pair;

    .line 1869
    .line 1870
    const-string v9, "verify"

    .line 1871
    .line 1872
    invoke-direct {v8, v9, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1873
    .line 1874
    .line 1875
    new-instance v3, Lkotlin/Pair;

    .line 1876
    .line 1877
    move-object/from16 v10, v23

    .line 1878
    .line 1879
    invoke-direct {v3, v2, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1880
    .line 1881
    .line 1882
    new-instance v2, Lkotlin/Pair;

    .line 1883
    .line 1884
    const-string v10, "art"

    .line 1885
    .line 1886
    invoke-direct {v2, v10, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1887
    .line 1888
    .line 1889
    new-instance v3, Lkotlin/Pair;

    .line 1890
    .line 1891
    move-object/from16 v23, v5

    .line 1892
    .line 1893
    const-string v5, "finalized.ok"

    .line 1894
    .line 1895
    move-object/from16 v37, v15

    .line 1896
    .line 1897
    move-object/from16 v15, v22

    .line 1898
    .line 1899
    invoke-direct {v3, v5, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1900
    .line 1901
    .line 1902
    new-instance v5, Lkotlin/Pair;

    .line 1903
    .line 1904
    const-string v15, "finalize"

    .line 1905
    .line 1906
    invoke-direct {v5, v15, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1907
    .line 1908
    .line 1909
    new-instance v3, Lkotlin/Pair;

    .line 1910
    .line 1911
    move-object/from16 v38, v11

    .line 1912
    .line 1913
    const-string v11, "activated.ok"

    .line 1914
    .line 1915
    move-object/from16 v30, v12

    .line 1916
    .line 1917
    move-object/from16 v12, v21

    .line 1918
    .line 1919
    invoke-direct {v3, v11, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1920
    .line 1921
    .line 1922
    new-instance v12, Lkotlin/Pair;

    .line 1923
    .line 1924
    move-object/from16 v21, v11

    .line 1925
    .line 1926
    const-string v11, "activate"

    .line 1927
    .line 1928
    invoke-direct {v12, v11, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1929
    .line 1930
    .line 1931
    new-instance v3, Lkotlin/Pair;

    .line 1932
    .line 1933
    move-object/from16 v22, v4

    .line 1934
    .line 1935
    move-object/from16 v4, v32

    .line 1936
    .line 1937
    invoke-direct {v3, v14, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1938
    .line 1939
    .line 1940
    new-instance v4, Lkotlin/Pair;

    .line 1941
    .line 1942
    const-string v14, "install"

    .line 1943
    .line 1944
    invoke-direct {v4, v14, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1945
    .line 1946
    .line 1947
    filled-new-array {v8, v2, v5, v12, v4}, [Lkotlin/Pair;

    .line 1948
    .line 1949
    .line 1950
    move-result-object v2

    .line 1951
    invoke-static {v2}, Lkotlin/collections/MapsKt__MapsKt;->mapOf([Lkotlin/Pair;)Ljava/util/Map;

    .line 1952
    .line 1953
    .line 1954
    move-result-object v2

    .line 1955
    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 1956
    .line 1957
    .line 1958
    move-result-object v2

    .line 1959
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 1960
    .line 1961
    .line 1962
    move-result-object v2

    .line 1963
    :goto_7aa
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 1964
    .line 1965
    .line 1966
    move-result v3

    .line 1967
    if-eqz v3, :cond_929

    .line 1968
    .line 1969
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1970
    .line 1971
    .line 1972
    move-result-object v3

    .line 1973
    check-cast v3, Ljava/util/Map$Entry;

    .line 1974
    .line 1975
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1976
    .line 1977
    .line 1978
    move-result-object v4

    .line 1979
    check-cast v4, Ljava/lang/String;

    .line 1980
    .line 1981
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 1982
    .line 1983
    .line 1984
    move-result-object v3

    .line 1985
    check-cast v3, Lkotlin/Pair;

    .line 1986
    .line 1987
    iget-object v5, v3, Lkotlin/Pair;->first:Ljava/lang/Object;

    .line 1988
    .line 1989
    check-cast v5, Ljava/lang/String;

    .line 1990
    .line 1991
    move-object v8, v11

    .line 1992
    const-wide/32 v11, 0x10000

    .line 1993
    .line 1994
    .line 1995
    invoke-static {v1, v5, v11, v12}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 1996
    .line 1997
    .line 1998
    move-result-object v5

    .line 1999
    sget-object v11, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 2000
    .line 2001
    invoke-virtual {v5, v11}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 2002
    .line 2003
    .line 2004
    move-result-object v5

    .line 2005
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2006
    .line 2007
    .line 2008
    invoke-static {v5}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 2009
    .line 2010
    .line 2011
    move-result-object v5

    .line 2012
    iget-object v12, v3, Lkotlin/Pair;->second:Ljava/lang/Object;

    .line 2013
    .line 2014
    check-cast v12, Ljava/lang/CharSequence;

    .line 2015
    .line 2016
    invoke-interface {v12}, Ljava/lang/CharSequence;->length()I

    .line 2017
    .line 2018
    .line 2019
    move-result v12

    .line 2020
    if-lez v12, :cond_7f8

    .line 2021
    .line 2022
    iget-object v3, v3, Lkotlin/Pair;->second:Ljava/lang/Object;

    .line 2023
    .line 2024
    check-cast v3, Ljava/lang/String;

    .line 2025
    .line 2026
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 2027
    .line 2028
    .line 2029
    move-result-object v3

    .line 2030
    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2031
    .line 2032
    .line 2033
    move-result v3

    .line 2034
    if-eqz v3, :cond_7f4

    .line 2035
    .line 2036
    goto :goto_7f8

    .line 2037
    :cond_7f4
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2038
    .line 2039
    .line 2040
    return-object v16

    .line 2041
    :cond_7f8
    :goto_7f8
    new-instance v3, Ljava/lang/StringBuilder;

    .line 2042
    .line 2043
    const-string v12, "operation."

    .line 2044
    .line 2045
    invoke-direct {v3, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2046
    .line 2047
    .line 2048
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2049
    .line 2050
    .line 2051
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2052
    .line 2053
    .line 2054
    move-result-object v3

    .line 2055
    move-object/from16 v24, v14

    .line 2056
    .line 2057
    move-object v12, v15

    .line 2058
    const-wide/16 v14, 0x1000

    .line 2059
    .line 2060
    invoke-static {v1, v3, v14, v15}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 2061
    .line 2062
    .line 2063
    move-result-object v3

    .line 2064
    invoke-static {v3}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 2065
    .line 2066
    .line 2067
    move-result-object v3

    .line 2068
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2069
    .line 2070
    .line 2071
    move-result-object v3

    .line 2072
    invoke-static {v3}, Lkotlin/text/StringsKt;->lines(Ljava/lang/String;)Ljava/util/List;

    .line 2073
    .line 2074
    .line 2075
    move-result-object v3

    .line 2076
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 2077
    .line 2078
    .line 2079
    move-result v14

    .line 2080
    const/16 v15, 0xb

    .line 2081
    .line 2082
    if-ne v14, v15, :cond_925

    .line 2083
    .line 2084
    const/4 v14, 0x0

    .line 2085
    invoke-interface {v3, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2086
    .line 2087
    .line 2088
    move-result-object v15

    .line 2089
    const-string v14, "CMT_OPERATION_2"

    .line 2090
    .line 2091
    invoke-static {v15, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2092
    .line 2093
    .line 2094
    move-result v14

    .line 2095
    if-eqz v14, :cond_925

    .line 2096
    .line 2097
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 2098
    .line 2099
    .line 2100
    move-result-object v14

    .line 2101
    new-instance v15, Ljava/lang/StringBuilder;

    .line 2102
    .line 2103
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 2104
    .line 2105
    .line 2106
    invoke-virtual {v15, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2107
    .line 2108
    .line 2109
    const-string v14, "|"

    .line 2110
    .line 2111
    invoke-virtual {v15, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2112
    .line 2113
    .line 2114
    invoke-virtual {v15, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2115
    .line 2116
    .line 2117
    invoke-virtual {v15, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2118
    .line 2119
    .line 2120
    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2121
    .line 2122
    .line 2123
    invoke-virtual {v15, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2124
    .line 2125
    .line 2126
    invoke-virtual {v15, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2127
    .line 2128
    .line 2129
    invoke-virtual {v15, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2130
    .line 2131
    .line 2132
    invoke-virtual {v15, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2133
    .line 2134
    .line 2135
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2136
    .line 2137
    .line 2138
    move-result-object v14

    .line 2139
    invoke-virtual {v14, v11}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 2140
    .line 2141
    .line 2142
    move-result-object v11

    .line 2143
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2144
    .line 2145
    .line 2146
    invoke-static {v11}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 2147
    .line 2148
    .line 2149
    move-result-object v11

    .line 2150
    new-instance v14, Lkotlin/Pair;

    .line 2151
    .line 2152
    const-string v15, "5"

    .line 2153
    .line 2154
    invoke-direct {v14, v9, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2155
    .line 2156
    .line 2157
    new-instance v15, Lkotlin/Pair;

    .line 2158
    .line 2159
    move-object/from16 v25, v2

    .line 2160
    .line 2161
    const-string v2, "6"

    .line 2162
    .line 2163
    invoke-direct {v15, v10, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2164
    .line 2165
    .line 2166
    new-instance v2, Lkotlin/Pair;

    .line 2167
    .line 2168
    move-object/from16 v29, v8

    .line 2169
    .line 2170
    const-string v8, "7"

    .line 2171
    .line 2172
    invoke-direct {v2, v12, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2173
    .line 2174
    .line 2175
    new-instance v8, Lkotlin/Pair;

    .line 2176
    .line 2177
    move-object/from16 v32, v9

    .line 2178
    .line 2179
    const-string v9, "9"

    .line 2180
    .line 2181
    move-object/from16 v33, v10

    .line 2182
    .line 2183
    move-object/from16 v10, v29

    .line 2184
    .line 2185
    invoke-direct {v8, v10, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2186
    .line 2187
    .line 2188
    new-instance v9, Lkotlin/Pair;

    .line 2189
    .line 2190
    const-string v10, "11"

    .line 2191
    .line 2192
    move-object/from16 v35, v12

    .line 2193
    .line 2194
    move-object/from16 v12, v24

    .line 2195
    .line 2196
    invoke-direct {v9, v12, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2197
    .line 2198
    .line 2199
    filled-new-array {v14, v15, v2, v8, v9}, [Lkotlin/Pair;

    .line 2200
    .line 2201
    .line 2202
    move-result-object v2

    .line 2203
    invoke-static {v2}, Lkotlin/collections/MapsKt__MapsKt;->mapOf([Lkotlin/Pair;)Ljava/util/Map;

    .line 2204
    .line 2205
    .line 2206
    move-result-object v2

    .line 2207
    invoke-static {v2, v4}, Lkotlin/collections/MapsKt__MapsKt;->getValue(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2208
    .line 2209
    .line 2210
    move-result-object v2

    .line 2211
    check-cast v2, Ljava/lang/String;

    .line 2212
    .line 2213
    const/4 v8, 0x1

    .line 2214
    invoke-interface {v3, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2215
    .line 2216
    .line 2217
    move-result-object v9

    .line 2218
    invoke-static {v9, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2219
    .line 2220
    .line 2221
    move-result v9

    .line 2222
    if-eqz v9, :cond_921

    .line 2223
    .line 2224
    const/4 v9, 0x2

    .line 2225
    const/4 v10, 0x6

    .line 2226
    invoke-interface {v3, v9, v10}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 2227
    .line 2228
    .line 2229
    move-result-object v9

    .line 2230
    move-object/from16 v11, v22

    .line 2231
    .line 2232
    filled-new-array {v7, v13, v6, v11}, [Ljava/lang/String;

    .line 2233
    .line 2234
    .line 2235
    move-result-object v14

    .line 2236
    invoke-static {v14}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 2237
    .line 2238
    .line 2239
    move-result-object v14

    .line 2240
    invoke-static {v9, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2241
    .line 2242
    .line 2243
    move-result v9

    .line 2244
    if-eqz v9, :cond_921

    .line 2245
    .line 2246
    invoke-interface {v3, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2247
    .line 2248
    .line 2249
    move-result-object v9

    .line 2250
    invoke-static {v9, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2251
    .line 2252
    .line 2253
    move-result v4

    .line 2254
    if-eqz v4, :cond_921

    .line 2255
    .line 2256
    const/4 v4, 0x7

    .line 2257
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2258
    .line 2259
    .line 2260
    move-result-object v9

    .line 2261
    invoke-static {v9, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2262
    .line 2263
    .line 2264
    move-result v2

    .line 2265
    if-eqz v2, :cond_921

    .line 2266
    .line 2267
    const/16 v2, 0x8

    .line 2268
    .line 2269
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2270
    .line 2271
    .line 2272
    move-result-object v9

    .line 2273
    check-cast v9, Ljava/lang/CharSequence;

    .line 2274
    .line 2275
    const-string v14, "[a-f0-9]{32}"

    .line 2276
    .line 2277
    invoke-static {v14}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 2278
    .line 2279
    .line 2280
    move-result-object v14

    .line 2281
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2282
    .line 2283
    .line 2284
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2285
    .line 2286
    .line 2287
    invoke-virtual {v14, v9}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 2288
    .line 2289
    .line 2290
    move-result-object v9

    .line 2291
    invoke-virtual {v9}, Ljava/util/regex/Matcher;->matches()Z

    .line 2292
    .line 2293
    .line 2294
    move-result v9

    .line 2295
    if-eqz v9, :cond_921

    .line 2296
    .line 2297
    const/16 v9, 0x9

    .line 2298
    .line 2299
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2300
    .line 2301
    .line 2302
    move-result-object v9

    .line 2303
    const-string v14, "COMMITTED"

    .line 2304
    .line 2305
    invoke-static {v9, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2306
    .line 2307
    .line 2308
    move-result v9

    .line 2309
    if-eqz v9, :cond_921

    .line 2310
    .line 2311
    const/16 v9, 0xa

    .line 2312
    .line 2313
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2314
    .line 2315
    .line 2316
    move-result-object v3

    .line 2317
    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2318
    .line 2319
    .line 2320
    move-result v3

    .line 2321
    if-eqz v3, :cond_921

    .line 2322
    .line 2323
    move-object/from16 v22, v11

    .line 2324
    .line 2325
    move-object v14, v12

    .line 2326
    move-object/from16 v2, v25

    .line 2327
    .line 2328
    move-object/from16 v11, v29

    .line 2329
    .line 2330
    move-object/from16 v9, v32

    .line 2331
    .line 2332
    move-object/from16 v10, v33

    .line 2333
    .line 2334
    move-object/from16 v15, v35

    .line 2335
    .line 2336
    goto/16 :goto_7aa

    .line 2337
    .line 2338
    :cond_921
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2339
    .line 2340
    .line 2341
    return-object v16

    .line 2342
    :cond_925
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2343
    .line 2344
    .line 2345
    return-object v16

    .line 2346
    :cond_929
    invoke-virtual/range {v30 .. v30}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getFamilyKeep()Z

    .line 2347
    .line 2348
    .line 2349
    move-result v2

    .line 2350
    if-eqz v2, :cond_9de

    .line 2351
    .line 2352
    move-object/from16 v12, v30

    .line 2353
    .line 2354
    iget-boolean v2, v12, Lcom/xuannguyen/cmtoppo/core/RomProfile;->managesTargetPreloader:Z

    .line 2355
    .line 2356
    if-eqz v2, :cond_9de

    .line 2357
    .line 2358
    move-object/from16 v2, v38

    .line 2359
    .line 2360
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 2361
    .line 2362
    .line 2363
    move-result-object v2

    .line 2364
    move-object/from16 v15, v37

    .line 2365
    .line 2366
    invoke-virtual {v0, v15}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 2367
    .line 2368
    .line 2369
    move-result-object v3

    .line 2370
    const-string v4, "excluded.preloader_raw_"

    .line 2371
    .line 2372
    const-string v5, ".sha"

    .line 2373
    .line 2374
    invoke-static {v4, v2, v5}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 2375
    .line 2376
    .line 2377
    move-result-object v4

    .line 2378
    const-wide/16 v10, 0x1000

    .line 2379
    .line 2380
    invoke-static {v1, v4, v10, v11}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 2381
    .line 2382
    .line 2383
    move-result-object v4

    .line 2384
    invoke-static {v4}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 2385
    .line 2386
    .line 2387
    move-result-object v4

    .line 2388
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2389
    .line 2390
    .line 2391
    move-result-object v4

    .line 2392
    const-string v5, "preloader.requested"

    .line 2393
    .line 2394
    invoke-static {v1, v5}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 2395
    .line 2396
    .line 2397
    move-result-object v5

    .line 2398
    sget-object v6, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 2399
    .line 2400
    filled-new-array {v6}, [Ljava/nio/file/LinkOption;

    .line 2401
    .line 2402
    .line 2403
    move-result-object v6

    .line 2404
    invoke-static {v5, v6}, Ljava/nio/file/Files;->exists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 2405
    .line 2406
    .line 2407
    move-result v5

    .line 2408
    if-eqz v5, :cond_96e

    .line 2409
    .line 2410
    const-string v5, "preloader.target.after.sha"

    .line 2411
    .line 2412
    :goto_96b
    const-wide/16 v10, 0x1000

    .line 2413
    .line 2414
    goto :goto_971

    .line 2415
    :cond_96e
    const-string v5, "preloader.kept"

    .line 2416
    .line 2417
    goto :goto_96b

    .line 2418
    :goto_971
    invoke-static {v1, v5, v10, v11}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 2419
    .line 2420
    .line 2421
    move-result-object v5

    .line 2422
    invoke-static {v5}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 2423
    .line 2424
    .line 2425
    move-result-object v5

    .line 2426
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2427
    .line 2428
    .line 2429
    move-result-object v5

    .line 2430
    invoke-static/range {v23 .. v23}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 2431
    .line 2432
    .line 2433
    move-result-object v6

    .line 2434
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2435
    .line 2436
    .line 2437
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2438
    .line 2439
    .line 2440
    invoke-virtual {v6, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 2441
    .line 2442
    .line 2443
    move-result-object v7

    .line 2444
    invoke-virtual {v7}, Ljava/util/regex/Matcher;->matches()Z

    .line 2445
    .line 2446
    .line 2447
    move-result v7

    .line 2448
    if-eqz v7, :cond_9e9

    .line 2449
    .line 2450
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2451
    .line 2452
    .line 2453
    invoke-virtual {v6, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 2454
    .line 2455
    .line 2456
    move-result-object v6

    .line 2457
    invoke-virtual {v6}, Ljava/util/regex/Matcher;->matches()Z

    .line 2458
    .line 2459
    .line 2460
    move-result v6

    .line 2461
    if-eqz v6, :cond_9e9

    .line 2462
    .line 2463
    new-instance v6, Lorg/json/JSONObject;

    .line 2464
    .line 2465
    iget-object v7, v12, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContract:Ljava/lang/String;

    .line 2466
    .line 2467
    invoke-direct {v6, v7}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 2468
    .line 2469
    .line 2470
    const-string v7, "bootChain"

    .line 2471
    .line 2472
    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 2473
    .line 2474
    .line 2475
    move-result-object v6

    .line 2476
    move-object/from16 v7, v20

    .line 2477
    .line 2478
    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 2479
    .line 2480
    .line 2481
    move-result-object v6

    .line 2482
    const-string v7, "sha256"

    .line 2483
    .line 2484
    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 2485
    .line 2486
    .line 2487
    move-result-object v6

    .line 2488
    move-object/from16 v7, v21

    .line 2489
    .line 2490
    const-wide/16 v10, 0x1000

    .line 2491
    .line 2492
    invoke-static {v1, v7, v10, v11}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 2493
    .line 2494
    .line 2495
    move-result-object v7

    .line 2496
    const-string v8, "confirmed\npreloader "

    .line 2497
    .line 2498
    const-string v9, " "

    .line 2499
    .line 2500
    invoke-static {v8, v2, v9, v4, v9}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2501
    .line 2502
    .line 2503
    move-result-object v2

    .line 2504
    const-string v4, " image "

    .line 2505
    .line 2506
    invoke-static {v2, v3, v9, v5, v4}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2507
    .line 2508
    .line 2509
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2510
    .line 2511
    .line 2512
    const-string v3, "\n"

    .line 2513
    .line 2514
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2515
    .line 2516
    .line 2517
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2518
    .line 2519
    .line 2520
    move-result-object v2

    .line 2521
    invoke-virtual {v7, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 2522
    .line 2523
    .line 2524
    move-result v2

    .line 2525
    if-eqz v2, :cond_9e3

    .line 2526
    .line 2527
    :cond_9de
    move-object/from16 v2, v46

    .line 2528
    .line 2529
    const-wide/16 v10, 0x1000

    .line 2530
    .line 2531
    goto :goto_9ed

    .line 2532
    :cond_9e3
    const-string v0, "CMT_INSTALL_PRELOADER_EVIDENCE"

    .line 2533
    .line 2534
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2535
    .line 2536
    .line 2537
    return-object v16

    .line 2538
    :cond_9e9
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2539
    .line 2540
    .line 2541
    return-object v16

    .line 2542
    :goto_9ed
    invoke-static {v1, v2, v10, v11}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 2543
    .line 2544
    .line 2545
    move-result-object v1

    .line 2546
    const-string v2, "INSTALL_COMMITTED;"

    .line 2547
    .line 2548
    const/4 v8, 0x0

    .line 2549
    invoke-static {v1, v2, v8}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 2550
    .line 2551
    .line 2552
    move-result v1

    .line 2553
    if-eqz v1, :cond_a15

    .line 2554
    .line 2555
    move-object/from16 v1, v52

    .line 2556
    .line 2557
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 2558
    .line 2559
    .line 2560
    move-result-object v1

    .line 2561
    move-object/from16 v2, v55

    .line 2562
    .line 2563
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2564
    .line 2565
    .line 2566
    move-result v1

    .line 2567
    if-eqz v1, :cond_a15

    .line 2568
    .line 2569
    move-object/from16 v1, v51

    .line 2570
    .line 2571
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 2572
    .line 2573
    .line 2574
    move-result-object v1

    .line 2575
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2576
    .line 2577
    .line 2578
    move-result v1

    .line 2579
    if-eqz v1, :cond_a15

    .line 2580
    .line 2581
    return-object v0

    .line 2582
    :cond_a15
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2583
    .line 2584
    .line 2585
    return-object v16

    .line 2586
    :cond_a19
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2587
    .line 2588
    .line 2589
    return-object v16

    .line 2590
    :cond_a1d
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2591
    .line 2592
    .line 2593
    return-object v16

    .line 2594
    :cond_a21
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2595
    .line 2596
    .line 2597
    return-object v16

    .line 2598
    :cond_a25
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2599
    .line 2600
    .line 2601
    return-object v16

    .line 2602
    :cond_a29
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2603
    .line 2604
    .line 2605
    return-object v16

    .line 2606
    :cond_a2d
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2607
    .line 2608
    .line 2609
    return-object v16

    .line 2610
    :cond_a31
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2611
    .line 2612
    .line 2613
    return-object v16

    .line 2614
    :cond_a35
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2615
    .line 2616
    .line 2617
    return-object v16

    .line 2618
    :cond_a39
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2619
    .line 2620
    .line 2621
    return-object v16

    .line 2622
    :cond_a3d
    move-object/from16 v19, v4

    .line 2623
    .line 2624
    const/16 v16, 0x0

    .line 2625
    .line 2626
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2627
    .line 2628
    .line 2629
    return-object v16

    .line 2630
    :cond_a45
    move-object/from16 v19, v4

    .line 2631
    .line 2632
    const/16 v16, 0x0

    .line 2633
    .line 2634
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2635
    .line 2636
    .line 2637
    return-object v16

    .line 2638
    :cond_a4d
    move-object/from16 v19, v4

    .line 2639
    .line 2640
    const/16 v16, 0x0

    .line 2641
    .line 2642
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2643
    .line 2644
    .line 2645
    return-object v16
.end method

.method public static verifyVivoStandaloneSessionAndReceipt(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/String;ZZJ)Ljava/util/ArrayList;
    .registers 15

    .line 1
    invoke-static {p0, p2}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    sget-object v0, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 6
    .line 7
    filled-new-array {v0}, [Ljava/nio/file/LinkOption;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {p2, v1}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz p2, :cond_184

    .line 17
    .line 18
    const-string p2, "vivo.trust.failed"

    .line 19
    .line 20
    invoke-static {p0, p2}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    filled-new-array {v0}, [Ljava/nio/file/LinkOption;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    invoke-static {p2, p3}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    if-eqz p2, :cond_17e

    .line 33
    .line 34
    const-string p2, "session.plan"

    .line 35
    .line 36
    const-wide/16 v2, 0x1000

    .line 37
    .line 38
    invoke-static {p0, p2, v2, v3}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    const-string p3, "session.sha"

    .line 43
    .line 44
    invoke-static {p0, p3, v2, v3}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p3

    .line 48
    invoke-static {p3}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 49
    .line 50
    .line 51
    move-result-object p3

    .line 52
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p3

    .line 56
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->HEX64:Lkotlin/text/Regex;

    .line 57
    .line 58
    invoke-virtual {v4, p3}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    const-string v5, "vivo_plan_binding"

    .line 63
    .line 64
    if-eqz v4, :cond_17a

    .line 65
    .line 66
    sget-object v4, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 67
    .line 68
    invoke-virtual {p2, v4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    invoke-virtual {v4, p3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result p3

    .line 83
    if-eqz p3, :cond_17a

    .line 84
    .line 85
    invoke-static {p2}, Lkotlin/text/StringsKt;->lineSequence(Ljava/lang/CharSequence;)Lkotlin/io/LinesSequence;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    invoke-static {p2}, Lkotlin/sequences/SequencesKt;->toList(Lkotlin/sequences/Sequence;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 94
    .line 95
    .line 96
    move-result p3

    .line 97
    const/4 v4, 0x7

    .line 98
    if-ne p3, v4, :cond_176

    .line 99
    .line 100
    const/4 p3, 0x0

    .line 101
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p3

    .line 105
    const-string v4, "CMT_VIVO_SESSION_1"

    .line 106
    .line 107
    invoke-static {p3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result p3

    .line 111
    if-eqz p3, :cond_176

    .line 112
    .line 113
    const/4 p3, 0x1

    .line 114
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p3

    .line 118
    iget-object v4, p1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 119
    .line 120
    invoke-static {p3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result p3

    .line 124
    if-eqz p3, :cond_176

    .line 125
    .line 126
    const/4 p3, 0x3

    .line 127
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object p3

    .line 131
    check-cast p3, Ljava/lang/CharSequence;

    .line 132
    .line 133
    invoke-static {p3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 134
    .line 135
    .line 136
    move-result p3

    .line 137
    if-nez p3, :cond_176

    .line 138
    .line 139
    const-string p3, "source.slot"

    .line 140
    .line 141
    invoke-static {p0, p3, v2, v3}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p3

    .line 145
    invoke-static {p3}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 146
    .line 147
    .line 148
    move-result-object p3

    .line 149
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p3

    .line 153
    const-string v4, "a"

    .line 154
    .line 155
    const-string v6, "b"

    .line 156
    .line 157
    filled-new-array {v4, v6}, [Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    invoke-static {v4}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 162
    .line 163
    .line 164
    move-result-object v4

    .line 165
    invoke-interface {v4, p3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v4

    .line 169
    if-eqz v4, :cond_172

    .line 170
    .line 171
    const/4 v4, 0x4

    .line 172
    invoke-interface {p2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    invoke-static {v4, p3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result p3

    .line 180
    if-eqz p3, :cond_172

    .line 181
    .line 182
    const-string p3, "data.policy"

    .line 183
    .line 184
    invoke-static {p0, p3, v2, v3}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object p3

    .line 188
    invoke-static {p3}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 189
    .line 190
    .line 191
    move-result-object p3

    .line 192
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object p3

    .line 196
    const/4 v2, 0x5

    .line 197
    const-string v3, "keep"

    .line 198
    .line 199
    if-eqz p4, :cond_dd

    .line 200
    .line 201
    invoke-static {p3, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result p1

    .line 205
    if-eqz p1, :cond_d9

    .line 206
    .line 207
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result p1

    .line 215
    if-eqz p1, :cond_d9

    .line 216
    .line 217
    goto :goto_108

    .line 218
    :cond_d9
    invoke-static {v5}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    return-object v1

    .line 222
    :cond_dd
    iget-boolean p4, p1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    .line 223
    .line 224
    const-string v4, "wipe"

    .line 225
    .line 226
    if-eqz p4, :cond_e5

    .line 227
    .line 228
    move-object p4, v4

    .line 229
    goto :goto_e6

    .line 230
    :cond_e5
    move-object p4, v3

    .line 231
    :goto_e6
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v3

    .line 235
    invoke-static {v3}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 236
    .line 237
    .line 238
    move-result-object v3

    .line 239
    invoke-interface {v3, p3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v3

    .line 243
    if-eqz v3, :cond_16e

    .line 244
    .line 245
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object p2

    .line 249
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    move-result p2

    .line 253
    if-eqz p2, :cond_16e

    .line 254
    .line 255
    iget-boolean p1, p1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    .line 256
    .line 257
    if-nez p1, :cond_108

    .line 258
    .line 259
    invoke-static {p3, p4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    move-result p1

    .line 263
    if-eqz p1, :cond_16e

    .line 264
    .line 265
    :cond_108
    :goto_108
    new-instance p1, Ljava/io/File;

    .line 266
    .line 267
    const-string p2, "vivo_nv_backup.wire"

    .line 268
    .line 269
    invoke-direct {p1, p0, p2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    new-instance p2, Ljava/io/File;

    .line 273
    .line 274
    const-string p3, "vivo_nv_backup.sig"

    .line 275
    .line 276
    invoke-direct {p2, p0, p3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {p1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 280
    .line 281
    .line 282
    move-result-object p0

    .line 283
    filled-new-array {v0}, [Ljava/nio/file/LinkOption;

    .line 284
    .line 285
    .line 286
    move-result-object p3

    .line 287
    invoke-static {p0, p3}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 288
    .line 289
    .line 290
    move-result p0

    .line 291
    const-string p3, "vivo_nv_backup_receipt"

    .line 292
    .line 293
    if-eqz p0, :cond_16a

    .line 294
    .line 295
    invoke-virtual {p1}, Ljava/io/File;->length()J

    .line 296
    .line 297
    .line 298
    move-result-wide v2

    .line 299
    const-wide/16 v4, 0x1

    .line 300
    .line 301
    cmp-long p0, v4, v2

    .line 302
    .line 303
    if-gtz p0, :cond_16a

    .line 304
    .line 305
    cmp-long p0, v2, p6

    .line 306
    .line 307
    if-gtz p0, :cond_16a

    .line 308
    .line 309
    invoke-virtual {p2}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 310
    .line 311
    .line 312
    move-result-object p0

    .line 313
    filled-new-array {v0}, [Ljava/nio/file/LinkOption;

    .line 314
    .line 315
    .line 316
    move-result-object p4

    .line 317
    invoke-static {p0, p4}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 318
    .line 319
    .line 320
    move-result p0

    .line 321
    if-eqz p0, :cond_16a

    .line 322
    .line 323
    invoke-virtual {p2}, Ljava/io/File;->length()J

    .line 324
    .line 325
    .line 326
    move-result-wide p6

    .line 327
    const-wide/16 v2, 0x100

    .line 328
    .line 329
    cmp-long p0, p6, v2

    .line 330
    .line 331
    if-nez p0, :cond_16a

    .line 332
    .line 333
    invoke-static {p1}, Lkotlin/io/FilesKt;->readLines$default(Ljava/io/File;)Ljava/util/ArrayList;

    .line 334
    .line 335
    .line 336
    move-result-object p0

    .line 337
    if-eqz p5, :cond_169

    .line 338
    .line 339
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->firstOrNull(Ljava/util/List;)Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object p1

    .line 343
    check-cast p1, Ljava/lang/String;

    .line 344
    .line 345
    if-nez p1, :cond_15c

    .line 346
    .line 347
    const-string p1, ""

    .line 348
    .line 349
    :cond_15c
    const-string p2, "CMT_VIVO_NV_BACKUP_3"

    .line 350
    .line 351
    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 352
    .line 353
    .line 354
    move-result p1

    .line 355
    if-eqz p1, :cond_165

    .line 356
    .line 357
    goto :goto_169

    .line 358
    :cond_165
    invoke-static {p3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    return-object v1

    .line 362
    :cond_169
    :goto_169
    return-object p0

    .line 363
    :cond_16a
    invoke-static {p3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    return-object v1

    .line 367
    :cond_16e
    invoke-static {v5}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 368
    .line 369
    .line 370
    return-object v1

    .line 371
    :cond_172
    invoke-static {v5}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 372
    .line 373
    .line 374
    return-object v1

    .line 375
    :cond_176
    invoke-static {v5}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    return-object v1

    .line 379
    :cond_17a
    invoke-static {v5}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 380
    .line 381
    .line 382
    return-object v1

    .line 383
    :cond_17e
    const-string p0, "vivo_trust_restore"

    .line 384
    .line 385
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 386
    .line 387
    .line 388
    return-object v1

    .line 389
    :cond_184
    invoke-static {p3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/Object;)V

    .line 390
    .line 391
    .line 392
    return-object v1
.end method

.method public static vivoCnCameraAccepted(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z
    .registers 15

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoCnCamera()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_e

    .line 13
    .line 14
    return v1

    .line 15
    :cond_e
    const-string v0, "vivo_cn_camera_accepted"

    .line 16
    .line 17
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 18
    .line 19
    invoke-static {p1, v0, v2}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheKey(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheLock:Ljava/lang/Object;

    .line 24
    .line 25
    monitor-enter v3

    .line 26
    :try_start_19
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->verdictCache:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Ljava/lang/Boolean;

    .line 33
    .line 34
    if-eqz v0, :cond_2d

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 37
    .line 38
    .line 39
    move-result p0
    :try_end_27
    .catchall {:try_start_19 .. :try_end_27} :catchall_29

    .line 40
    monitor-exit v3

    .line 41
    return p0

    .line 42
    :catchall_29
    move-exception v0

    .line 43
    move-object p0, v0

    .line 44
    goto/16 :goto_16f

    .line 45
    .line 46
    :cond_2d
    monitor-exit v3

    .line 47
    :try_start_2e
    const-string v6, "vivo.cn_camera.failed"

    .line 48
    .line 49
    const-string v7, "vivo_cn_camera_failed"

    .line 50
    .line 51
    const/4 v9, 0x1

    .line 52
    const-wide/16 v10, 0xfff

    .line 53
    .line 54
    const/4 v8, 0x1

    .line 55
    move-object v5, p0

    .line 56
    move-object v4, p1

    .line 57
    invoke-static/range {v4 .. v11}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->verifyVivoStandaloneSessionAndReceipt(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/String;ZZJ)Ljava/util/ArrayList;

    .line 58
    .line 59
    .line 60
    new-instance p0, Lorg/json/JSONObject;

    .line 61
    .line 62
    const-string p1, "vivo.cn_camera.ok"

    .line 63
    .line 64
    const-wide/16 v5, 0x1000

    .line 65
    .line 66
    invoke-static {v4, p1, v5, v6}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-direct {p0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    const-string p1, "mode"

    .line 74
    .line 75
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    const-string v0, "localPropSha256"

    .line 80
    .line 81
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    const-string v0, "localPropBytes"

    .line 86
    .line 87
    const-wide/16 v5, -0x1

    .line 88
    .line 89
    invoke-virtual {p0, v0, v5, v6}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    .line 90
    .line 91
    .line 92
    move-result-wide v5

    .line 93
    new-instance v0, Ljava/io/File;

    .line 94
    .line 95
    const-string v7, "vivo.cn_camera.finalized.json"

    .line 96
    .line 97
    invoke-direct {v0, v4, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    sget-object v8, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 105
    .line 106
    filled-new-array {v8}, [Ljava/nio/file/LinkOption;

    .line 107
    .line 108
    .line 109
    move-result-object v8

    .line 110
    invoke-static {v7, v8}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 111
    .line 112
    .line 113
    move-result v7

    .line 114
    const/4 v8, 0x0

    .line 115
    if-eqz v7, :cond_89

    .line 116
    .line 117
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 118
    .line 119
    .line 120
    move-result-wide v9
    :try_end_78
    .catchall {:try_start_2e .. :try_end_78} :catchall_85

    .line 121
    const-wide/16 v11, 0x1

    .line 122
    .line 123
    cmp-long v7, v11, v9

    .line 124
    .line 125
    if-gtz v7, :cond_89

    .line 126
    .line 127
    const-wide/16 v11, 0x1001

    .line 128
    .line 129
    cmp-long v7, v9, v11

    .line 130
    .line 131
    if-gez v7, :cond_89

    .line 132
    .line 133
    goto :goto_8a

    .line 134
    :catchall_85
    move-exception v0

    .line 135
    move-object p0, v0

    .line 136
    goto/16 :goto_150

    .line 137
    .line 138
    :cond_89
    move-object v0, v8

    .line 139
    :goto_8a
    if-eqz v0, :cond_a5

    .line 140
    .line 141
    :try_start_8c
    new-instance v7, Lorg/json/JSONObject;

    .line 142
    .line 143
    sget-object v9, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 144
    .line 145
    invoke-static {v0, v9}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-direct {v7, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_97
    .catchall {:try_start_8c .. :try_end_97} :catchall_98

    .line 150
    .line 151
    .line 152
    goto :goto_9d

    .line 153
    :catchall_98
    move-exception v0

    .line 154
    :try_start_99
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 155
    .line 156
    .line 157
    move-result-object v7

    .line 158
    :goto_9d
    instance-of v0, v7, Lkotlin/Result$Failure;

    .line 159
    .line 160
    if-eqz v0, :cond_a2

    .line 161
    .line 162
    goto :goto_a3

    .line 163
    :cond_a2
    move-object v8, v7

    .line 164
    :goto_a3
    check-cast v8, Lorg/json/JSONObject;

    .line 165
    .line 166
    :cond_a5
    const/4 v0, 0x1

    .line 167
    if-eqz v8, :cond_be

    .line 168
    .line 169
    const-string v7, "schema"

    .line 170
    .line 171
    invoke-virtual {v8, v7, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 172
    .line 173
    .line 174
    move-result v7

    .line 175
    if-ne v7, v0, :cond_be

    .line 176
    .line 177
    const-string v7, "localPropSha256"

    .line 178
    .line 179
    invoke-virtual {v8, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v7

    .line 183
    invoke-static {v7, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v7

    .line 187
    if-eqz v7, :cond_be

    .line 188
    .line 189
    move v7, v0

    .line 190
    goto :goto_bf

    .line 191
    :cond_be
    move v7, v1

    .line 192
    :goto_bf
    const-string v9, "rootPurged"

    .line 193
    .line 194
    invoke-virtual {p0, v9, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 195
    .line 196
    .line 197
    move-result v9

    .line 198
    if-nez v9, :cond_df

    .line 199
    .line 200
    if-eqz v7, :cond_dd

    .line 201
    .line 202
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 203
    .line 204
    .line 205
    const-string v7, "rootPurged"

    .line 206
    .line 207
    invoke-virtual {v8, v7, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 208
    .line 209
    .line 210
    move-result v7

    .line 211
    if-eqz v7, :cond_dd

    .line 212
    .line 213
    const-string v7, "vaultUploaded"

    .line 214
    .line 215
    invoke-virtual {v8, v7, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 216
    .line 217
    .line 218
    move-result v7

    .line 219
    if-eqz v7, :cond_dd

    .line 220
    .line 221
    goto :goto_df

    .line 222
    :cond_dd
    move v7, v1

    .line 223
    goto :goto_e0

    .line 224
    :cond_df
    :goto_df
    move v7, v0

    .line 225
    :goto_e0
    const-string v8, "schema"

    .line 226
    .line 227
    invoke-virtual {p0, v8, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 228
    .line 229
    .line 230
    move-result v8

    .line 231
    if-ne v8, v0, :cond_148

    .line 232
    .line 233
    const-string v0, "verified"

    .line 234
    .line 235
    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 236
    .line 237
    .line 238
    move-result v0

    .line 239
    if-eqz v0, :cond_148

    .line 240
    .line 241
    const-string v0, "install"

    .line 242
    .line 243
    const-string v8, "rollback"

    .line 244
    .line 245
    filled-new-array {v0, v8}, [Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    if-eqz v0, :cond_148

    .line 258
    .line 259
    const-string v0, "rollback"

    .line 260
    .line 261
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result p1

    .line 265
    if-nez p1, :cond_112

    .line 266
    .line 267
    const-string p1, "jniCount"

    .line 268
    .line 269
    invoke-virtual {p0, p1, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 270
    .line 271
    .line 272
    move-result p0

    .line 273
    if-lez p0, :cond_148

    .line 274
    .line 275
    :cond_112
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->HEX64:Lkotlin/text/Regex;

    .line 276
    .line 277
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 278
    .line 279
    .line 280
    invoke-virtual {p0, v3}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 281
    .line 282
    .line 283
    move-result p0

    .line 284
    if-eqz p0, :cond_148

    .line 285
    .line 286
    const-wide/16 p0, 0x0

    .line 287
    .line 288
    cmp-long p0, v5, p0

    .line 289
    .line 290
    if-lez p0, :cond_148

    .line 291
    .line 292
    if-eqz v7, :cond_148

    .line 293
    .line 294
    const-string p0, "done"

    .line 295
    .line 296
    const-wide/16 v5, 0x400

    .line 297
    .line 298
    invoke-static {v4, p0, v5, v6}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object p0

    .line 302
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 303
    .line 304
    .line 305
    move-result-object p0

    .line 306
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object p0

    .line 310
    const-string p1, "INSTALL_COMMITTED; vivo_cn_camera_ok"

    .line 311
    .line 312
    invoke-static {p0, p1, v1}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 313
    .line 314
    .line 315
    move-result p0

    .line 316
    if-eqz p0, :cond_140

    .line 317
    .line 318
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 319
    .line 320
    goto :goto_154

    .line 321
    :cond_140
    const-string p0, "vivo_cn_camera_incomplete"

    .line 322
    .line 323
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 324
    .line 325
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    throw p1

    .line 329
    :cond_148
    const-string p0, "vivo_cn_camera_incomplete"

    .line 330
    .line 331
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 332
    .line 333
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 334
    .line 335
    .line 336
    throw p1
    :try_end_150
    .catchall {:try_start_99 .. :try_end_150} :catchall_85

    .line 337
    :goto_150
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 338
    .line 339
    .line 340
    move-result-object p0

    .line 341
    :goto_154
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 342
    .line 343
    instance-of v0, p0, Lkotlin/Result$Failure;

    .line 344
    .line 345
    if-eqz v0, :cond_15b

    .line 346
    .line 347
    move-object p0, p1

    .line 348
    :cond_15b
    check-cast p0, Ljava/lang/Boolean;

    .line 349
    .line 350
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 351
    .line 352
    .line 353
    move-result p1

    .line 354
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheLock:Ljava/lang/Object;

    .line 355
    .line 356
    monitor-enter v1

    .line 357
    :try_start_164
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->verdictCache:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;

    .line 358
    .line 359
    invoke-virtual {v0, v2, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_169
    .catchall {:try_start_164 .. :try_end_169} :catchall_16b

    .line 360
    .line 361
    .line 362
    monitor-exit v1

    .line 363
    return p1

    .line 364
    :catchall_16b
    move-exception v0

    .line 365
    move-object p0, v0

    .line 366
    monitor-exit v1

    .line 367
    throw p0

    .line 368
    :goto_16f
    monitor-exit v3

    .line 369
    throw p0
.end method

.method public static vivoDeviceNoticeAcceptanceFailure(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Ljava/lang/String;
    .registers 13

    .line 1
    const-string v0, "rootPurged"

    .line 2
    .line 3
    const-string v1, "keep"

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDeviceNotice()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_13

    .line 16
    .line 17
    const-string p0, "not_device_notice_profile"

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_13
    :try_start_13
    new-instance v2, Ljava/io/File;

    .line 21
    .line 22
    const-string v3, "vivo.device_notice.failed"

    .line 23
    .line 24
    invoke-direct {v2, p1, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    sget-object v3, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 32
    .line 33
    filled-new-array {v3}, [Ljava/nio/file/LinkOption;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-static {v2, v4}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_1c0

    .line 42
    .line 43
    new-instance v2, Ljava/io/File;

    .line 44
    .line 45
    const-string v4, "vivo.trust.failed"

    .line 46
    .line 47
    invoke-direct {v2, p1, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v2}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    filled-new-array {v3}, [Ljava/nio/file/LinkOption;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-static {v2, v4}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_1b8

    .line 63
    .line 64
    const-string v2, "session.plan"

    .line 65
    .line 66
    const-wide/16 v4, 0x1000

    .line 67
    .line 68
    invoke-static {p1, v2, v4, v5}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    const-string v6, "session.sha"

    .line 73
    .line 74
    invoke-static {p1, v6, v4, v5}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v6

    .line 78
    invoke-static {v6}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    sget-object v7, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->HEX64:Lkotlin/text/Regex;

    .line 87
    .line 88
    invoke-virtual {v7, v6}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 89
    .line 90
    .line 91
    move-result v7

    .line 92
    if-eqz v7, :cond_1b0

    .line 93
    .line 94
    sget-object v7, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 95
    .line 96
    invoke-virtual {v2, v7}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 97
    .line 98
    .line 99
    move-result-object v8

    .line 100
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    invoke-static {v8}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v8

    .line 107
    invoke-virtual {v8, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v6

    .line 111
    if-eqz v6, :cond_1b0

    .line 112
    .line 113
    invoke-static {v2}, Lkotlin/text/StringsKt;->lineSequence(Ljava/lang/CharSequence;)Lkotlin/io/LinesSequence;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    invoke-static {v2}, Lkotlin/sequences/SequencesKt;->toList(Lkotlin/sequences/Sequence;)Ljava/util/List;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 122
    .line 123
    .line 124
    move-result v6

    .line 125
    const/4 v8, 0x7

    .line 126
    if-ne v6, v8, :cond_1a8

    .line 127
    .line 128
    const/4 v6, 0x0

    .line 129
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v8

    .line 133
    const-string v9, "CMT_VIVO_SESSION_1"

    .line 134
    .line 135
    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v8

    .line 139
    if-eqz v8, :cond_1a8

    .line 140
    .line 141
    const/4 v8, 0x1

    .line 142
    invoke-interface {v2, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v9

    .line 146
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 147
    .line 148
    invoke-static {v9, p0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result p0

    .line 152
    if-eqz p0, :cond_1a8

    .line 153
    .line 154
    const/4 p0, 0x3

    .line 155
    invoke-interface {v2, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    check-cast p0, Ljava/lang/CharSequence;

    .line 160
    .line 161
    invoke-static {p0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 162
    .line 163
    .line 164
    move-result p0

    .line 165
    if-nez p0, :cond_1a8

    .line 166
    .line 167
    const-string p0, "source.slot"

    .line 168
    .line 169
    invoke-static {p1, p0, v4, v5}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    const-string v9, "a"

    .line 182
    .line 183
    const-string v10, "b"

    .line 184
    .line 185
    filled-new-array {v9, v10}, [Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v9

    .line 189
    invoke-static {v9}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 190
    .line 191
    .line 192
    move-result-object v9

    .line 193
    invoke-interface {v9, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v9

    .line 197
    if-eqz v9, :cond_1a0

    .line 198
    .line 199
    const/4 v9, 0x4

    .line 200
    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v9

    .line 204
    invoke-static {v9, p0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result p0

    .line 208
    if-eqz p0, :cond_1a0

    .line 209
    .line 210
    const-string p0, "data.policy"

    .line 211
    .line 212
    invoke-static {p1, p0, v4, v5}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object p0

    .line 216
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object p0

    .line 224
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result p0

    .line 228
    if-eqz p0, :cond_198

    .line 229
    .line 230
    const/4 p0, 0x5

    .line 231
    invoke-interface {v2, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result p0

    .line 239
    if-eqz p0, :cond_198

    .line 240
    .line 241
    new-instance p0, Lorg/json/JSONObject;

    .line 242
    .line 243
    const-string v1, "vivo.device_notice.ok"

    .line 244
    .line 245
    invoke-static {p1, v1, v4, v5}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    invoke-direct {p0, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    new-instance v1, Ljava/io/File;

    .line 253
    .line 254
    const-string v2, "vivo.device_notice.finalized.json"

    .line 255
    .line 256
    invoke-direct {v1, p1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 260
    .line 261
    .line 262
    move-result-object v2

    .line 263
    filled-new-array {v3}, [Ljava/nio/file/LinkOption;

    .line 264
    .line 265
    .line 266
    move-result-object v3

    .line 267
    invoke-static {v2, v3}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 268
    .line 269
    .line 270
    move-result v2

    .line 271
    const/4 v3, 0x0

    .line 272
    if-eqz v2, :cond_122

    .line 273
    .line 274
    invoke-virtual {v1}, Ljava/io/File;->length()J

    .line 275
    .line 276
    .line 277
    move-result-wide v4
    :try_end_115
    .catchall {:try_start_13 .. :try_end_115} :catchall_1c8

    .line 278
    const-wide/16 v9, 0x1

    .line 279
    .line 280
    cmp-long v2, v9, v4

    .line 281
    .line 282
    if-gtz v2, :cond_122

    .line 283
    .line 284
    const-wide/16 v9, 0x1001

    .line 285
    .line 286
    cmp-long v2, v4, v9

    .line 287
    .line 288
    if-gez v2, :cond_122

    .line 289
    .line 290
    goto :goto_123

    .line 291
    :cond_122
    move-object v1, v3

    .line 292
    :goto_123
    if-eqz v1, :cond_13c

    .line 293
    .line 294
    :try_start_125
    new-instance v2, Lorg/json/JSONObject;

    .line 295
    .line 296
    invoke-static {v1, v7}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    invoke-direct {v2, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_12e
    .catchall {:try_start_125 .. :try_end_12e} :catchall_12f

    .line 301
    .line 302
    .line 303
    goto :goto_134

    .line 304
    :catchall_12f
    move-exception v1

    .line 305
    :try_start_130
    invoke-static {v1}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 306
    .line 307
    .line 308
    move-result-object v2

    .line 309
    :goto_134
    instance-of v1, v2, Lkotlin/Result$Failure;

    .line 310
    .line 311
    if-eqz v1, :cond_139

    .line 312
    .line 313
    move-object v2, v3

    .line 314
    :cond_139
    check-cast v2, Lorg/json/JSONObject;

    .line 315
    .line 316
    goto :goto_13d

    .line 317
    :cond_13c
    move-object v2, v3

    .line 318
    :goto_13d
    invoke-virtual {p0, v0, v6}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 319
    .line 320
    .line 321
    move-result v1
    :try_end_141
    .catchall {:try_start_130 .. :try_end_141} :catchall_1c8

    .line 322
    const-string v4, "schema"

    .line 323
    .line 324
    if-nez v1, :cond_156

    .line 325
    .line 326
    if-eqz v2, :cond_154

    .line 327
    .line 328
    :try_start_147
    invoke-virtual {v2, v4, v6}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 329
    .line 330
    .line 331
    move-result v1

    .line 332
    if-ne v1, v8, :cond_154

    .line 333
    .line 334
    invoke-virtual {v2, v0, v6}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 335
    .line 336
    .line 337
    move-result v0

    .line 338
    if-eqz v0, :cond_154

    .line 339
    .line 340
    goto :goto_156

    .line 341
    :cond_154
    move v0, v6

    .line 342
    goto :goto_157

    .line 343
    :cond_156
    :goto_156
    move v0, v8

    .line 344
    :goto_157
    invoke-virtual {p0, v4, v6}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 345
    .line 346
    .line 347
    move-result v1

    .line 348
    if-ne v1, v8, :cond_190

    .line 349
    .line 350
    const-string v1, "verified"

    .line 351
    .line 352
    invoke-virtual {p0, v1, v6}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 353
    .line 354
    .line 355
    move-result p0

    .line 356
    if-eqz p0, :cond_190

    .line 357
    .line 358
    if-eqz v0, :cond_188

    .line 359
    .line 360
    const-string p0, "done"

    .line 361
    .line 362
    const-wide/16 v0, 0x400

    .line 363
    .line 364
    invoke-static {p1, p0, v0, v1}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object p0

    .line 368
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 369
    .line 370
    .line 371
    move-result-object p0

    .line 372
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object p0

    .line 376
    const-string p1, "INSTALL_COMMITTED; vivo_device_notice_ok"

    .line 377
    .line 378
    invoke-static {p0, p1, v6}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 379
    .line 380
    .line 381
    move-result p0

    .line 382
    if-eqz p0, :cond_180

    .line 383
    .line 384
    goto :goto_1cd

    .line 385
    :cond_180
    const-string p0, "vivo_device_notice_done_invalid"

    .line 386
    .line 387
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 388
    .line 389
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    throw p1

    .line 393
    :cond_188
    const-string p0, "vivo_device_notice_root_purge_missing"

    .line 394
    .line 395
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 396
    .line 397
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 398
    .line 399
    .line 400
    throw p1

    .line 401
    :cond_190
    const-string p0, "vivo_device_notice_ok_invalid"

    .line 402
    .line 403
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 404
    .line 405
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 406
    .line 407
    .line 408
    throw p1

    .line 409
    :cond_198
    const-string p0, "vivo_plan_binding_policy"

    .line 410
    .line 411
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 412
    .line 413
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 414
    .line 415
    .line 416
    throw p1

    .line 417
    :cond_1a0
    const-string p0, "vivo_plan_binding_slot"

    .line 418
    .line 419
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 420
    .line 421
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 422
    .line 423
    .line 424
    throw p1

    .line 425
    :cond_1a8
    const-string p0, "vivo_plan_binding_header"

    .line 426
    .line 427
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 428
    .line 429
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 430
    .line 431
    .line 432
    throw p1

    .line 433
    :cond_1b0
    const-string p0, "vivo_plan_binding_sha"

    .line 434
    .line 435
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 436
    .line 437
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 438
    .line 439
    .line 440
    throw p1

    .line 441
    :cond_1b8
    const-string p0, "vivo_trust_restore"

    .line 442
    .line 443
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 444
    .line 445
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 446
    .line 447
    .line 448
    throw p1

    .line 449
    :cond_1c0
    const-string p0, "vivo_device_notice_failed"

    .line 450
    .line 451
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 452
    .line 453
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 454
    .line 455
    .line 456
    throw p1
    :try_end_1c8
    .catchall {:try_start_147 .. :try_end_1c8} :catchall_1c8

    .line 457
    :catchall_1c8
    move-exception p0

    .line 458
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 459
    .line 460
    .line 461
    move-result-object v3

    .line 462
    :goto_1cd
    invoke-static {v3}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 463
    .line 464
    .line 465
    move-result-object p0

    .line 466
    if-nez p0, :cond_1d4

    .line 467
    .line 468
    goto :goto_1e9

    .line 469
    :cond_1d4
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 470
    .line 471
    .line 472
    move-result-object p1

    .line 473
    if-eqz p1, :cond_1e1

    .line 474
    .line 475
    const/16 p0, 0x78

    .line 476
    .line 477
    invoke-static {p0, p1}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    .line 478
    .line 479
    .line 480
    move-result-object v3

    .line 481
    goto :goto_1e9

    .line 482
    :cond_1e1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 483
    .line 484
    .line 485
    move-result-object p0

    .line 486
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 487
    .line 488
    .line 489
    move-result-object v3

    .line 490
    :goto_1e9
    check-cast v3, Ljava/lang/String;

    .line 491
    .line 492
    return-object v3
.end method

.method public static vivoDeviceNoticeAccepted(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z
    .registers 7

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDeviceNotice()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_e

    .line 13
    .line 14
    return v1

    .line 15
    :cond_e
    const-string v0, "vivo_device_notice_accepted"

    .line 16
    .line 17
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 18
    .line 19
    invoke-static {p1, v0, v2}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheKey(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheLock:Ljava/lang/Object;

    .line 24
    .line 25
    monitor-enter v2

    .line 26
    :try_start_19
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->verdictCache:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;

    .line 27
    .line 28
    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    check-cast v4, Ljava/lang/Boolean;

    .line 33
    .line 34
    if-eqz v4, :cond_2b

    .line 35
    .line 36
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 37
    .line 38
    .line 39
    move-result p0
    :try_end_27
    .catchall {:try_start_19 .. :try_end_27} :catchall_29

    .line 40
    monitor-exit v2

    .line 41
    return p0

    .line 42
    :catchall_29
    move-exception p0

    .line 43
    goto :goto_40

    .line 44
    :cond_2b
    monitor-exit v2

    .line 45
    invoke-static {p0, p1}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->vivoDeviceNoticeAcceptanceFailure(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    if-nez p0, :cond_33

    .line 50
    .line 51
    const/4 v1, 0x1

    .line 52
    :cond_33
    monitor-enter v2

    .line 53
    :try_start_34
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-virtual {v3, v0, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3b
    .catchall {:try_start_34 .. :try_end_3b} :catchall_3d

    .line 58
    .line 59
    .line 60
    monitor-exit v2

    .line 61
    return v1

    .line 62
    :catchall_3d
    move-exception p0

    .line 63
    monitor-exit v2

    .line 64
    throw p0

    .line 65
    :goto_40
    monitor-exit v2

    .line 66
    throw p0
.end method

.method public static vivoPostFixRetryable(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z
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
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_d

    .line 12
    .line 13
    goto :goto_7a

    .line 14
    :cond_d
    const-string v0, "vivo.postfix.failed"

    .line 15
    .line 16
    invoke-static {p1, v0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 21
    .line 22
    filled-new-array {v1}, [Ljava/nio/file/LinkOption;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-static {v0, v2}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoRegionSwitch()Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-eqz p0, :cond_36

    .line 35
    .line 36
    if-nez v0, :cond_48

    .line 37
    .line 38
    const-string p0, "vivo.region_switch.started"

    .line 39
    .line 40
    invoke-static {p1, p0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    filled-new-array {v1}, [Ljava/nio/file/LinkOption;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-static {p0, v0}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    if-eqz p0, :cond_7a

    .line 53
    .line 54
    goto :goto_48

    .line 55
    :cond_36
    if-eqz v0, :cond_7a

    .line 56
    .line 57
    const-string p0, "vivo.ue.ksuccess"

    .line 58
    .line 59
    invoke-static {p1, p0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    filled-new-array {v1}, [Ljava/nio/file/LinkOption;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {p0, v0}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    if-eqz p0, :cond_7a

    .line 72
    .line 73
    :cond_48
    :goto_48
    const-string p0, "done"

    .line 74
    .line 75
    invoke-static {p1, p0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    filled-new-array {v1}, [Ljava/nio/file/LinkOption;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-static {p0, v0}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    if-eqz p0, :cond_7a

    .line 88
    .line 89
    const-string p0, "vivo.postfix.ok"

    .line 90
    .line 91
    invoke-static {p1, p0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    filled-new-array {v1}, [Ljava/nio/file/LinkOption;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-static {p0, v0}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    if-eqz p0, :cond_7a

    .line 104
    .line 105
    const-string p0, "vivo.trust.failed"

    .line 106
    .line 107
    invoke-static {p1, p0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    filled-new-array {v1}, [Ljava/nio/file/LinkOption;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-static {p0, p1}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 116
    .line 117
    .line 118
    move-result p0

    .line 119
    if-eqz p0, :cond_7a

    .line 120
    .line 121
    const/4 p0, 0x1

    .line 122
    return p0

    .line 123
    :cond_7a
    :goto_7a
    const/4 p0, 0x0

    .line 124
    return p0
.end method

.method public static vivoPreloadStage2Accepted(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z
    .registers 14

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoPreloadStage2()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_e

    .line 13
    .line 14
    return v1

    .line 15
    :cond_e
    const-string v0, "vivo_preload_stage2_accepted"

    .line 16
    .line 17
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 18
    .line 19
    invoke-static {p1, v0, v2}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheKey(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheLock:Ljava/lang/Object;

    .line 24
    .line 25
    monitor-enter v3

    .line 26
    :try_start_19
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->verdictCache:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Ljava/lang/Boolean;

    .line 33
    .line 34
    if-eqz v0, :cond_2d

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 37
    .line 38
    .line 39
    move-result p0
    :try_end_27
    .catchall {:try_start_19 .. :try_end_27} :catchall_29

    .line 40
    monitor-exit v3

    .line 41
    return p0

    .line 42
    :catchall_29
    move-exception v0

    .line 43
    move-object p0, v0

    .line 44
    goto/16 :goto_147

    .line 45
    .line 46
    :cond_2d
    monitor-exit v3

    .line 47
    :try_start_2e
    const-string v6, "vivo.preload_stage2.failed"

    .line 48
    .line 49
    const-string v7, "vivo_preload_stage2_failed"

    .line 50
    .line 51
    const/4 v9, 0x1

    .line 52
    const-wide/16 v10, 0xfff

    .line 53
    .line 54
    const/4 v8, 0x1

    .line 55
    move-object v5, p0

    .line 56
    move-object v4, p1

    .line 57
    invoke-static/range {v4 .. v11}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->verifyVivoStandaloneSessionAndReceipt(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/String;ZZJ)Ljava/util/ArrayList;

    .line 58
    .line 59
    .line 60
    new-instance p0, Lorg/json/JSONObject;

    .line 61
    .line 62
    const-string p1, "vivo.preload_stage2.ok"

    .line 63
    .line 64
    const-wide/16 v5, 0x1000

    .line 65
    .line 66
    invoke-static {v4, p1, v5, v6}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-direct {p0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    const-string p1, "localPropSha256"

    .line 74
    .line 75
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    const-string v0, "localPropBytes"

    .line 80
    .line 81
    const-wide/16 v5, -0x1

    .line 82
    .line 83
    invoke-virtual {p0, v0, v5, v6}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    .line 84
    .line 85
    .line 86
    move-result-wide v5

    .line 87
    new-instance v0, Ljava/io/File;

    .line 88
    .line 89
    const-string v3, "vivo.preload_stage2.finalized.json"

    .line 90
    .line 91
    invoke-direct {v0, v4, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    sget-object v7, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 99
    .line 100
    filled-new-array {v7}, [Ljava/nio/file/LinkOption;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    invoke-static {v3, v7}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    const/4 v7, 0x0

    .line 109
    if-eqz v3, :cond_83

    .line 110
    .line 111
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 112
    .line 113
    .line 114
    move-result-wide v8
    :try_end_72
    .catchall {:try_start_2e .. :try_end_72} :catchall_7f

    .line 115
    const-wide/16 v10, 0x1

    .line 116
    .line 117
    cmp-long v3, v10, v8

    .line 118
    .line 119
    if-gtz v3, :cond_83

    .line 120
    .line 121
    const-wide/16 v10, 0x1001

    .line 122
    .line 123
    cmp-long v3, v8, v10

    .line 124
    .line 125
    if-gez v3, :cond_83

    .line 126
    .line 127
    goto :goto_84

    .line 128
    :catchall_7f
    move-exception v0

    .line 129
    move-object p0, v0

    .line 130
    goto/16 :goto_128

    .line 131
    .line 132
    :cond_83
    move-object v0, v7

    .line 133
    :goto_84
    if-eqz v0, :cond_9f

    .line 134
    .line 135
    :try_start_86
    new-instance v3, Lorg/json/JSONObject;

    .line 136
    .line 137
    sget-object v8, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 138
    .line 139
    invoke-static {v0, v8}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-direct {v3, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_91
    .catchall {:try_start_86 .. :try_end_91} :catchall_92

    .line 144
    .line 145
    .line 146
    goto :goto_97

    .line 147
    :catchall_92
    move-exception v0

    .line 148
    :try_start_93
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    :goto_97
    instance-of v0, v3, Lkotlin/Result$Failure;

    .line 153
    .line 154
    if-eqz v0, :cond_9c

    .line 155
    .line 156
    goto :goto_9d

    .line 157
    :cond_9c
    move-object v7, v3

    .line 158
    :goto_9d
    check-cast v7, Lorg/json/JSONObject;

    .line 159
    .line 160
    :cond_9f
    const/4 v0, 0x1

    .line 161
    if-eqz v7, :cond_b8

    .line 162
    .line 163
    const-string v3, "schema"

    .line 164
    .line 165
    invoke-virtual {v7, v3, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 166
    .line 167
    .line 168
    move-result v3

    .line 169
    if-ne v3, v0, :cond_b8

    .line 170
    .line 171
    const-string v3, "localPropSha256"

    .line 172
    .line 173
    invoke-virtual {v7, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v3

    .line 177
    invoke-static {v3, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v3

    .line 181
    if-eqz v3, :cond_b8

    .line 182
    .line 183
    move v3, v0

    .line 184
    goto :goto_b9

    .line 185
    :cond_b8
    move v3, v1

    .line 186
    :goto_b9
    const-string v8, "rootPurged"

    .line 187
    .line 188
    invoke-virtual {p0, v8, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 189
    .line 190
    .line 191
    move-result v8

    .line 192
    if-nez v8, :cond_d9

    .line 193
    .line 194
    if-eqz v3, :cond_d7

    .line 195
    .line 196
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 197
    .line 198
    .line 199
    const-string v3, "rootPurged"

    .line 200
    .line 201
    invoke-virtual {v7, v3, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 202
    .line 203
    .line 204
    move-result v3

    .line 205
    if-eqz v3, :cond_d7

    .line 206
    .line 207
    const-string v3, "vaultUploaded"

    .line 208
    .line 209
    invoke-virtual {v7, v3, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 210
    .line 211
    .line 212
    move-result v3

    .line 213
    if-eqz v3, :cond_d7

    .line 214
    .line 215
    goto :goto_d9

    .line 216
    :cond_d7
    move v3, v1

    .line 217
    goto :goto_da

    .line 218
    :cond_d9
    :goto_d9
    move v3, v0

    .line 219
    :goto_da
    const-string v7, "schema"

    .line 220
    .line 221
    invoke-virtual {p0, v7, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 222
    .line 223
    .line 224
    move-result v7

    .line 225
    if-ne v7, v0, :cond_120

    .line 226
    .line 227
    const-string v0, "verified"

    .line 228
    .line 229
    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 230
    .line 231
    .line 232
    move-result p0

    .line 233
    if-eqz p0, :cond_120

    .line 234
    .line 235
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->HEX64:Lkotlin/text/Regex;

    .line 236
    .line 237
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 238
    .line 239
    .line 240
    invoke-virtual {p0, p1}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 241
    .line 242
    .line 243
    move-result p0

    .line 244
    if-eqz p0, :cond_120

    .line 245
    .line 246
    const-wide/16 p0, 0x0

    .line 247
    .line 248
    cmp-long p0, v5, p0

    .line 249
    .line 250
    if-lez p0, :cond_120

    .line 251
    .line 252
    if-eqz v3, :cond_120

    .line 253
    .line 254
    const-string p0, "done"

    .line 255
    .line 256
    const-wide/16 v5, 0x400

    .line 257
    .line 258
    invoke-static {v4, p0, v5, v6}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object p0

    .line 262
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object p0

    .line 270
    const-string p1, "INSTALL_COMMITTED; vivo_preload_stage2_ok"

    .line 271
    .line 272
    invoke-static {p0, p1, v1}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 273
    .line 274
    .line 275
    move-result p0

    .line 276
    if-eqz p0, :cond_118

    .line 277
    .line 278
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 279
    .line 280
    goto :goto_12c

    .line 281
    :cond_118
    const-string p0, "vivo_preload_stage2_incomplete"

    .line 282
    .line 283
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 284
    .line 285
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    throw p1

    .line 289
    :cond_120
    const-string p0, "vivo_preload_stage2_incomplete"

    .line 290
    .line 291
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 292
    .line 293
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    throw p1
    :try_end_128
    .catchall {:try_start_93 .. :try_end_128} :catchall_7f

    .line 297
    :goto_128
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 298
    .line 299
    .line 300
    move-result-object p0

    .line 301
    :goto_12c
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 302
    .line 303
    instance-of v0, p0, Lkotlin/Result$Failure;

    .line 304
    .line 305
    if-eqz v0, :cond_133

    .line 306
    .line 307
    move-object p0, p1

    .line 308
    :cond_133
    check-cast p0, Ljava/lang/Boolean;

    .line 309
    .line 310
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 311
    .line 312
    .line 313
    move-result p1

    .line 314
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheLock:Ljava/lang/Object;

    .line 315
    .line 316
    monitor-enter v1

    .line 317
    :try_start_13c
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->verdictCache:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;

    .line 318
    .line 319
    invoke-virtual {v0, v2, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_141
    .catchall {:try_start_13c .. :try_end_141} :catchall_143

    .line 320
    .line 321
    .line 322
    monitor-exit v1

    .line 323
    return p1

    .line 324
    :catchall_143
    move-exception v0

    .line 325
    move-object p0, v0

    .line 326
    monitor-exit v1

    .line 327
    throw p0

    .line 328
    :goto_147
    monitor-exit v3

    .line 329
    throw p0
.end method

.method public static vivoRfUpgradeAccepted(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z
    .registers 14

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoRfUpgrade()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_e

    .line 13
    .line 14
    return v1

    .line 15
    :cond_e
    const-string v0, "vivo_rf_upgrade_accepted"

    .line 16
    .line 17
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 18
    .line 19
    invoke-static {p1, v0, v2}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheKey(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheLock:Ljava/lang/Object;

    .line 24
    .line 25
    monitor-enter v3

    .line 26
    :try_start_19
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->verdictCache:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Ljava/lang/Boolean;

    .line 33
    .line 34
    if-eqz v0, :cond_2d

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 37
    .line 38
    .line 39
    move-result p0
    :try_end_27
    .catchall {:try_start_19 .. :try_end_27} :catchall_29

    .line 40
    monitor-exit v3

    .line 41
    return p0

    .line 42
    :catchall_29
    move-exception v0

    .line 43
    move-object p0, v0

    .line 44
    goto/16 :goto_103

    .line 45
    .line 46
    :cond_2d
    monitor-exit v3

    .line 47
    :try_start_2e
    const-string v6, "vivo.rf_upgrade.failed"

    .line 48
    .line 49
    const-string v7, "vivo_rf_upgrade_failed"

    .line 50
    .line 51
    const/4 v9, 0x1

    .line 52
    const-wide/16 v10, 0xfff

    .line 53
    .line 54
    const/4 v8, 0x1

    .line 55
    move-object v5, p0

    .line 56
    move-object v4, p1

    .line 57
    invoke-static/range {v4 .. v11}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->verifyVivoStandaloneSessionAndReceipt(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/String;ZZJ)Ljava/util/ArrayList;

    .line 58
    .line 59
    .line 60
    invoke-static {v5, v4}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->parseVivoRfUpgradeOk$app(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    .line 61
    .line 62
    .line 63
    new-instance p0, Lorg/json/JSONObject;

    .line 64
    .line 65
    const-string p1, "vivo.rf_upgrade.ok"

    .line 66
    .line 67
    const-wide/16 v5, 0x2000

    .line 68
    .line 69
    invoke-static {v4, p1, v5, v6}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-direct {p0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    new-instance p1, Ljava/io/File;

    .line 77
    .line 78
    const-string v0, "vivo.rf_upgrade.finalized.json"

    .line 79
    .line 80
    invoke-direct {p1, v4, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    sget-object v3, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 88
    .line 89
    filled-new-array {v3}, [Ljava/nio/file/LinkOption;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-static {v0, v3}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    const/4 v3, 0x0

    .line 98
    if-eqz v0, :cond_78

    .line 99
    .line 100
    invoke-virtual {p1}, Ljava/io/File;->length()J

    .line 101
    .line 102
    .line 103
    move-result-wide v5
    :try_end_67
    .catchall {:try_start_2e .. :try_end_67} :catchall_74

    .line 104
    const-wide/16 v7, 0x1

    .line 105
    .line 106
    cmp-long v0, v7, v5

    .line 107
    .line 108
    if-gtz v0, :cond_78

    .line 109
    .line 110
    const-wide/16 v7, 0x1001

    .line 111
    .line 112
    cmp-long v0, v5, v7

    .line 113
    .line 114
    if-gez v0, :cond_78

    .line 115
    .line 116
    goto :goto_79

    .line 117
    :catchall_74
    move-exception v0

    .line 118
    move-object p0, v0

    .line 119
    goto/16 :goto_e4

    .line 120
    .line 121
    :cond_78
    move-object p1, v3

    .line 122
    :goto_79
    if-eqz p1, :cond_95

    .line 123
    .line 124
    :try_start_7b
    new-instance v0, Lorg/json/JSONObject;

    .line 125
    .line 126
    sget-object v5, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 127
    .line 128
    invoke-static {p1, v5}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_86
    .catchall {:try_start_7b .. :try_end_86} :catchall_87

    .line 133
    .line 134
    .line 135
    goto :goto_8d

    .line 136
    :catchall_87
    move-exception v0

    .line 137
    move-object p1, v0

    .line 138
    :try_start_89
    invoke-static {p1}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    :goto_8d
    instance-of p1, v0, Lkotlin/Result$Failure;

    .line 143
    .line 144
    if-eqz p1, :cond_92

    .line 145
    .line 146
    goto :goto_93

    .line 147
    :cond_92
    move-object v3, v0

    .line 148
    :goto_93
    check-cast v3, Lorg/json/JSONObject;

    .line 149
    .line 150
    :cond_95
    const-string p1, "rootPurged"

    .line 151
    .line 152
    invoke-virtual {p0, p1, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 153
    .line 154
    .line 155
    move-result p0

    .line 156
    if-nez p0, :cond_c1

    .line 157
    .line 158
    if-eqz v3, :cond_b9

    .line 159
    .line 160
    const-string p0, "schema"

    .line 161
    .line 162
    invoke-virtual {v3, p0, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 163
    .line 164
    .line 165
    move-result p0

    .line 166
    const/4 p1, 0x1

    .line 167
    if-ne p0, p1, :cond_b9

    .line 168
    .line 169
    const-string p0, "rootPurged"

    .line 170
    .line 171
    invoke-virtual {v3, p0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 172
    .line 173
    .line 174
    move-result p0

    .line 175
    if-eqz p0, :cond_b9

    .line 176
    .line 177
    const-string p0, "vaultUploaded"

    .line 178
    .line 179
    invoke-virtual {v3, p0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 180
    .line 181
    .line 182
    move-result p0

    .line 183
    if-eqz p0, :cond_b9

    .line 184
    .line 185
    goto :goto_c1

    .line 186
    :cond_b9
    const-string p0, "vivo_rf_upgrade_incomplete"

    .line 187
    .line 188
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 189
    .line 190
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    throw p1

    .line 194
    :cond_c1
    :goto_c1
    const-string p0, "done"

    .line 195
    .line 196
    const-wide/16 v5, 0x400

    .line 197
    .line 198
    invoke-static {v4, p0, v5, v6}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    const-string p1, "INSTALL_COMMITTED; vivo_rf_upgrade_ok;"

    .line 211
    .line 212
    invoke-static {p0, p1, v1}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 213
    .line 214
    .line 215
    move-result p0

    .line 216
    if-eqz p0, :cond_dc

    .line 217
    .line 218
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 219
    .line 220
    goto :goto_e8

    .line 221
    :cond_dc
    const-string p0, "vivo_rf_upgrade_incomplete"

    .line 222
    .line 223
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 224
    .line 225
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    throw p1
    :try_end_e4
    .catchall {:try_start_89 .. :try_end_e4} :catchall_74

    .line 229
    :goto_e4
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 230
    .line 231
    .line 232
    move-result-object p0

    .line 233
    :goto_e8
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 234
    .line 235
    instance-of v0, p0, Lkotlin/Result$Failure;

    .line 236
    .line 237
    if-eqz v0, :cond_ef

    .line 238
    .line 239
    move-object p0, p1

    .line 240
    :cond_ef
    check-cast p0, Ljava/lang/Boolean;

    .line 241
    .line 242
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 243
    .line 244
    .line 245
    move-result p1

    .line 246
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheLock:Ljava/lang/Object;

    .line 247
    .line 248
    monitor-enter v1

    .line 249
    :try_start_f8
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->verdictCache:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;

    .line 250
    .line 251
    invoke-virtual {v0, v2, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_fd
    .catchall {:try_start_f8 .. :try_end_fd} :catchall_ff

    .line 252
    .line 253
    .line 254
    monitor-exit v1

    .line 255
    return p1

    .line 256
    :catchall_ff
    move-exception v0

    .line 257
    move-object p0, v0

    .line 258
    monitor-exit v1

    .line 259
    throw p0

    .line 260
    :goto_103
    monitor-exit v3

    .line 261
    throw p0
.end method

.method public static vivoSm31Stage2Accepted(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z
    .registers 15

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoSm31Stage2()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_e

    .line 13
    .line 14
    return v1

    .line 15
    :cond_e
    const-string v0, "vivo_sm31_stage2_accepted"

    .line 16
    .line 17
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 18
    .line 19
    invoke-static {p1, v0, v2}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheKey(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheLock:Ljava/lang/Object;

    .line 24
    .line 25
    monitor-enter v3

    .line 26
    :try_start_19
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->verdictCache:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Ljava/lang/Boolean;

    .line 33
    .line 34
    if-eqz v0, :cond_2d

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 37
    .line 38
    .line 39
    move-result p0
    :try_end_27
    .catchall {:try_start_19 .. :try_end_27} :catchall_29

    .line 40
    monitor-exit v3

    .line 41
    return p0

    .line 42
    :catchall_29
    move-exception v0

    .line 43
    move-object p0, v0

    .line 44
    goto/16 :goto_199

    .line 45
    .line 46
    :cond_2d
    monitor-exit v3

    .line 47
    :try_start_2e
    const-string v6, "vivo.sm31.failed"

    .line 48
    .line 49
    const-string v7, "vivo_sm31_failed"

    .line 50
    .line 51
    const/4 v9, 0x1

    .line 52
    const-wide/16 v10, 0xfff

    .line 53
    .line 54
    const/4 v8, 0x1

    .line 55
    move-object v5, p0

    .line 56
    move-object v4, p1

    .line 57
    invoke-static/range {v4 .. v11}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->verifyVivoStandaloneSessionAndReceipt(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/String;ZZJ)Ljava/util/ArrayList;

    .line 58
    .line 59
    .line 60
    new-instance p0, Lorg/json/JSONObject;

    .line 61
    .line 62
    const-string p1, "vivo.sm31.ok"

    .line 63
    .line 64
    const-wide/16 v5, 0x1000

    .line 65
    .line 66
    invoke-static {v4, p1, v5, v6}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-direct {p0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    const-string p1, "sm31Sha256"

    .line 74
    .line 75
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-nez v0, :cond_5f

    .line 84
    .line 85
    const-string p1, "sm31_sha256"

    .line 86
    .line 87
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    goto :goto_5f

    .line 92
    :catchall_5b
    move-exception v0

    .line 93
    move-object p0, v0

    .line 94
    goto/16 :goto_17a

    .line 95
    .line 96
    :cond_5f
    :goto_5f
    const-string v0, "alreadyHealthy"

    .line 97
    .line 98
    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    const/4 v3, 0x1

    .line 103
    if-nez v0, :cond_73

    .line 104
    .line 105
    const-string v0, "already_healthy"

    .line 106
    .line 107
    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_71

    .line 112
    .line 113
    goto :goto_73

    .line 114
    :cond_71
    move v5, v1

    .line 115
    goto :goto_74

    .line 116
    :cond_73
    :goto_73
    move v5, v3

    .line 117
    :goto_74
    const-string v0, "md1Ready"

    .line 118
    .line 119
    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-nez v0, :cond_9b

    .line 124
    .line 125
    const-string v0, "md1_status"

    .line 126
    .line 127
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    const-string v6, "ready"

    .line 132
    .line 133
    invoke-static {v0, v6}, Lkotlin/text/StringsKt__StringsJVMKt;->equals(Ljava/lang/String;Ljava/lang/String;)Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-nez v0, :cond_9b

    .line 138
    .line 139
    const-string v0, "md1Status"

    .line 140
    .line 141
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    const-string v6, "ready"

    .line 146
    .line 147
    invoke-static {v0, v6}, Lkotlin/text/StringsKt__StringsJVMKt;->equals(Ljava/lang/String;Ljava/lang/String;)Z

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    if-eqz v0, :cond_99

    .line 152
    .line 153
    goto :goto_9b

    .line 154
    :cond_99
    move v6, v1

    .line 155
    goto :goto_9c

    .line 156
    :cond_9b
    :goto_9b
    move v6, v3

    .line 157
    :goto_9c
    new-instance v0, Ljava/io/File;

    .line 158
    .line 159
    const-string v7, "vivo.sm31.finalized.json"

    .line 160
    .line 161
    invoke-direct {v0, v4, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 165
    .line 166
    .line 167
    move-result-object v7

    .line 168
    sget-object v8, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 169
    .line 170
    filled-new-array {v8}, [Ljava/nio/file/LinkOption;

    .line 171
    .line 172
    .line 173
    move-result-object v8

    .line 174
    invoke-static {v7, v8}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 175
    .line 176
    .line 177
    move-result v7

    .line 178
    const/4 v8, 0x0

    .line 179
    if-eqz v7, :cond_c5

    .line 180
    .line 181
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 182
    .line 183
    .line 184
    move-result-wide v9
    :try_end_b8
    .catchall {:try_start_2e .. :try_end_b8} :catchall_5b

    .line 185
    const-wide/16 v11, 0x1

    .line 186
    .line 187
    cmp-long v7, v11, v9

    .line 188
    .line 189
    if-gtz v7, :cond_c5

    .line 190
    .line 191
    const-wide/16 v11, 0x1001

    .line 192
    .line 193
    cmp-long v7, v9, v11

    .line 194
    .line 195
    if-gez v7, :cond_c5

    .line 196
    .line 197
    goto :goto_c6

    .line 198
    :cond_c5
    move-object v0, v8

    .line 199
    :goto_c6
    if-eqz v0, :cond_e1

    .line 200
    .line 201
    :try_start_c8
    new-instance v7, Lorg/json/JSONObject;

    .line 202
    .line 203
    sget-object v9, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 204
    .line 205
    invoke-static {v0, v9}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-direct {v7, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_d3
    .catchall {:try_start_c8 .. :try_end_d3} :catchall_d4

    .line 210
    .line 211
    .line 212
    goto :goto_d9

    .line 213
    :catchall_d4
    move-exception v0

    .line 214
    :try_start_d5
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 215
    .line 216
    .line 217
    move-result-object v7

    .line 218
    :goto_d9
    instance-of v0, v7, Lkotlin/Result$Failure;

    .line 219
    .line 220
    if-eqz v0, :cond_de

    .line 221
    .line 222
    goto :goto_df

    .line 223
    :cond_de
    move-object v8, v7

    .line 224
    :goto_df
    check-cast v8, Lorg/json/JSONObject;

    .line 225
    .line 226
    :cond_e1
    if-eqz v8, :cond_f9

    .line 227
    .line 228
    const-string v0, "schema"

    .line 229
    .line 230
    invoke-virtual {v8, v0, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 231
    .line 232
    .line 233
    move-result v0

    .line 234
    if-ne v0, v3, :cond_f9

    .line 235
    .line 236
    const-string v0, "sm31Sha256"

    .line 237
    .line 238
    invoke-virtual {v8, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result v0

    .line 246
    if-eqz v0, :cond_f9

    .line 247
    .line 248
    move v0, v3

    .line 249
    goto :goto_fa

    .line 250
    :cond_f9
    move v0, v1

    .line 251
    :goto_fa
    const-string v7, "vaultUploaded"

    .line 252
    .line 253
    invoke-virtual {p0, v7, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 254
    .line 255
    .line 256
    move-result v7

    .line 257
    if-nez v7, :cond_114

    .line 258
    .line 259
    if-eqz v0, :cond_10f

    .line 260
    .line 261
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 262
    .line 263
    .line 264
    const-string v7, "vaultUploaded"

    .line 265
    .line 266
    invoke-virtual {v8, v7, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 267
    .line 268
    .line 269
    move-result v7

    .line 270
    if-nez v7, :cond_114

    .line 271
    .line 272
    :cond_10f
    if-eqz v5, :cond_112

    .line 273
    .line 274
    goto :goto_114

    .line 275
    :cond_112
    move v5, v1

    .line 276
    goto :goto_115

    .line 277
    :cond_114
    :goto_114
    move v5, v3

    .line 278
    :goto_115
    const-string v7, "rootPurged"

    .line 279
    .line 280
    invoke-virtual {p0, v7, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 281
    .line 282
    .line 283
    move-result v7

    .line 284
    if-nez v7, :cond_12d

    .line 285
    .line 286
    if-eqz v0, :cond_12b

    .line 287
    .line 288
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 289
    .line 290
    .line 291
    const-string v0, "rootPurged"

    .line 292
    .line 293
    invoke-virtual {v8, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 294
    .line 295
    .line 296
    move-result v0

    .line 297
    if-eqz v0, :cond_12b

    .line 298
    .line 299
    goto :goto_12d

    .line 300
    :cond_12b
    move v0, v1

    .line 301
    goto :goto_12e

    .line 302
    :cond_12d
    :goto_12d
    move v0, v3

    .line 303
    :goto_12e
    const-string v7, "schema"

    .line 304
    .line 305
    invoke-virtual {p0, v7, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 306
    .line 307
    .line 308
    move-result v7

    .line 309
    if-ne v7, v3, :cond_172

    .line 310
    .line 311
    const-string v3, "verified"

    .line 312
    .line 313
    invoke-virtual {p0, v3, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 314
    .line 315
    .line 316
    move-result p0

    .line 317
    if-eqz p0, :cond_172

    .line 318
    .line 319
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->HEX64:Lkotlin/text/Regex;

    .line 320
    .line 321
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 322
    .line 323
    .line 324
    invoke-virtual {p0, p1}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 325
    .line 326
    .line 327
    move-result p0

    .line 328
    if-eqz p0, :cond_172

    .line 329
    .line 330
    if-eqz v6, :cond_172

    .line 331
    .line 332
    if-eqz v5, :cond_172

    .line 333
    .line 334
    if-eqz v0, :cond_172

    .line 335
    .line 336
    const-string p0, "done"

    .line 337
    .line 338
    const-wide/16 v5, 0x400

    .line 339
    .line 340
    invoke-static {v4, p0, v5, v6}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object p0

    .line 344
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 345
    .line 346
    .line 347
    move-result-object p0

    .line 348
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object p0

    .line 352
    const-string p1, "INSTALL_COMMITTED; vivo_sm31_ok;"

    .line 353
    .line 354
    invoke-static {p0, p1, v1}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 355
    .line 356
    .line 357
    move-result p0

    .line 358
    if-eqz p0, :cond_16a

    .line 359
    .line 360
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 361
    .line 362
    goto :goto_17e

    .line 363
    :cond_16a
    const-string p0, "vivo_sm31_incomplete"

    .line 364
    .line 365
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 366
    .line 367
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 368
    .line 369
    .line 370
    throw p1

    .line 371
    :cond_172
    const-string p0, "vivo_sm31_incomplete"

    .line 372
    .line 373
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 374
    .line 375
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    throw p1
    :try_end_17a
    .catchall {:try_start_d5 .. :try_end_17a} :catchall_5b

    .line 379
    :goto_17a
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 380
    .line 381
    .line 382
    move-result-object p0

    .line 383
    :goto_17e
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 384
    .line 385
    instance-of v0, p0, Lkotlin/Result$Failure;

    .line 386
    .line 387
    if-eqz v0, :cond_185

    .line 388
    .line 389
    move-object p0, p1

    .line 390
    :cond_185
    check-cast p0, Ljava/lang/Boolean;

    .line 391
    .line 392
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 393
    .line 394
    .line 395
    move-result p1

    .line 396
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheLock:Ljava/lang/Object;

    .line 397
    .line 398
    monitor-enter v1

    .line 399
    :try_start_18e
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->verdictCache:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;

    .line 400
    .line 401
    invoke-virtual {v0, v2, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_193
    .catchall {:try_start_18e .. :try_end_193} :catchall_195

    .line 402
    .line 403
    .line 404
    monitor-exit v1

    .line 405
    return p1

    .line 406
    :catchall_195
    move-exception v0

    .line 407
    move-object p0, v0

    .line 408
    monitor-exit v1

    .line 409
    throw p0

    .line 410
    :goto_199
    monitor-exit v3

    .line 411
    throw p0
.end method

.method public static vivoZaloAudioAccepted(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z
    .registers 14

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoZaloAudio()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_e

    .line 13
    .line 14
    return v1

    .line 15
    :cond_e
    const-string v0, "vivo_zalo_audio_accepted"

    .line 16
    .line 17
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 18
    .line 19
    invoke-static {p1, v0, v2}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheKey(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheLock:Ljava/lang/Object;

    .line 24
    .line 25
    monitor-enter v2

    .line 26
    :try_start_19
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->verdictCache:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;

    .line 27
    .line 28
    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Ljava/lang/Boolean;

    .line 33
    .line 34
    if-eqz v3, :cond_2c

    .line 35
    .line 36
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 37
    .line 38
    .line 39
    move-result p0
    :try_end_27
    .catchall {:try_start_19 .. :try_end_27} :catchall_29

    .line 40
    monitor-exit v2

    .line 41
    return p0

    .line 42
    :catchall_29
    move-exception p0

    .line 43
    goto/16 :goto_229

    .line 44
    .line 45
    :cond_2c
    monitor-exit v2

    .line 46
    :try_start_2d
    new-instance v2, Ljava/io/File;

    .line 47
    .line 48
    const-string v3, "vivo.zalo_audio.failed"

    .line 49
    .line 50
    invoke-direct {v2, p1, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    sget-object v3, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 58
    .line 59
    filled-new-array {v3}, [Ljava/nio/file/LinkOption;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-static {v2, v4}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_203

    .line 68
    .line 69
    new-instance v2, Ljava/io/File;

    .line 70
    .line 71
    const-string v4, "vivo.trust.failed"

    .line 72
    .line 73
    invoke-direct {v2, p1, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    filled-new-array {v3}, [Ljava/nio/file/LinkOption;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    invoke-static {v2, v4}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    if-eqz v2, :cond_1fb

    .line 89
    .line 90
    const-string v2, "session.plan"

    .line 91
    .line 92
    const-wide/16 v4, 0x1000

    .line 93
    .line 94
    invoke-static {p1, v2, v4, v5}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    const-string v6, "session.sha"

    .line 99
    .line 100
    invoke-static {p1, v6, v4, v5}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    invoke-static {v6}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v6

    .line 112
    sget-object v7, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->HEX64:Lkotlin/text/Regex;

    .line 113
    .line 114
    invoke-virtual {v7, v6}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 115
    .line 116
    .line 117
    move-result v7

    .line 118
    if-eqz v7, :cond_1f3

    .line 119
    .line 120
    sget-object v7, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 121
    .line 122
    invoke-virtual {v2, v7}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 123
    .line 124
    .line 125
    move-result-object v8

    .line 126
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 127
    .line 128
    .line 129
    invoke-static {v8}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v8

    .line 133
    invoke-virtual {v8, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v6

    .line 137
    if-eqz v6, :cond_1f3

    .line 138
    .line 139
    invoke-static {v2}, Lkotlin/text/StringsKt;->lineSequence(Ljava/lang/CharSequence;)Lkotlin/io/LinesSequence;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-static {v2}, Lkotlin/sequences/SequencesKt;->toList(Lkotlin/sequences/Sequence;)Ljava/util/List;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 148
    .line 149
    .line 150
    move-result v6

    .line 151
    const/4 v8, 0x7

    .line 152
    if-ne v6, v8, :cond_1eb

    .line 153
    .line 154
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v6

    .line 158
    const-string v8, "CMT_VIVO_SESSION_1"

    .line 159
    .line 160
    invoke-static {v6, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v6

    .line 164
    if-eqz v6, :cond_1eb

    .line 165
    .line 166
    const/4 v6, 0x1

    .line 167
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v8

    .line 171
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 172
    .line 173
    invoke-static {v8, p0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result p0

    .line 177
    if-eqz p0, :cond_1eb

    .line 178
    .line 179
    const/4 p0, 0x3

    .line 180
    invoke-interface {v2, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    check-cast p0, Ljava/lang/CharSequence;

    .line 185
    .line 186
    invoke-static {p0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 187
    .line 188
    .line 189
    move-result p0

    .line 190
    if-nez p0, :cond_1eb

    .line 191
    .line 192
    const-string p0, "source.slot"

    .line 193
    .line 194
    invoke-static {p1, p0, v4, v5}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    const-string v8, "a"

    .line 207
    .line 208
    const-string v9, "b"

    .line 209
    .line 210
    filled-new-array {v8, v9}, [Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v8

    .line 214
    invoke-static {v8}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 215
    .line 216
    .line 217
    move-result-object v8

    .line 218
    invoke-interface {v8, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v8

    .line 222
    if-eqz v8, :cond_1e3

    .line 223
    .line 224
    const/4 v8, 0x4

    .line 225
    invoke-interface {v2, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v8

    .line 229
    invoke-static {v8, p0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result p0

    .line 233
    if-eqz p0, :cond_1e3

    .line 234
    .line 235
    const-string p0, "data.policy"

    .line 236
    .line 237
    invoke-static {p1, p0, v4, v5}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 242
    .line 243
    .line 244
    move-result-object p0

    .line 245
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object p0

    .line 249
    const-string v8, "keep"

    .line 250
    .line 251
    invoke-static {p0, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    move-result p0

    .line 255
    if-eqz p0, :cond_1db

    .line 256
    .line 257
    const/4 p0, 0x5

    .line 258
    invoke-interface {v2, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object p0

    .line 262
    const-string v2, "keep"

    .line 263
    .line 264
    invoke-static {p0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    move-result p0

    .line 268
    if-eqz p0, :cond_1db

    .line 269
    .line 270
    new-instance p0, Lorg/json/JSONObject;

    .line 271
    .line 272
    const-string v2, "vivo.zalo_audio.ok"

    .line 273
    .line 274
    invoke-static {p1, v2, v4, v5}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v2

    .line 278
    invoke-direct {p0, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    const-string v2, "mode"

    .line 282
    .line 283
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v2

    .line 287
    new-instance v4, Ljava/io/File;

    .line 288
    .line 289
    const-string v5, "vivo.zalo_audio.finalized.json"

    .line 290
    .line 291
    invoke-direct {v4, p1, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    invoke-virtual {v4}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 295
    .line 296
    .line 297
    move-result-object v5

    .line 298
    filled-new-array {v3}, [Ljava/nio/file/LinkOption;

    .line 299
    .line 300
    .line 301
    move-result-object v3

    .line 302
    invoke-static {v5, v3}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 303
    .line 304
    .line 305
    move-result v3

    .line 306
    const/4 v5, 0x0

    .line 307
    if-eqz v3, :cond_148

    .line 308
    .line 309
    invoke-virtual {v4}, Ljava/io/File;->length()J

    .line 310
    .line 311
    .line 312
    move-result-wide v8
    :try_end_138
    .catchall {:try_start_2d .. :try_end_138} :catchall_145

    .line 313
    const-wide/16 v10, 0x1

    .line 314
    .line 315
    cmp-long v3, v10, v8

    .line 316
    .line 317
    if-gtz v3, :cond_148

    .line 318
    .line 319
    const-wide/16 v10, 0x1001

    .line 320
    .line 321
    cmp-long v3, v8, v10

    .line 322
    .line 323
    if-gez v3, :cond_148

    .line 324
    .line 325
    goto :goto_149

    .line 326
    :catchall_145
    move-exception p0

    .line 327
    goto/16 :goto_20b

    .line 328
    .line 329
    :cond_148
    move-object v4, v5

    .line 330
    :goto_149
    if-eqz v4, :cond_162

    .line 331
    .line 332
    :try_start_14b
    new-instance v3, Lorg/json/JSONObject;

    .line 333
    .line 334
    invoke-static {v4, v7}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v4

    .line 338
    invoke-direct {v3, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_154
    .catchall {:try_start_14b .. :try_end_154} :catchall_155

    .line 339
    .line 340
    .line 341
    goto :goto_15a

    .line 342
    :catchall_155
    move-exception v3

    .line 343
    :try_start_156
    invoke-static {v3}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 344
    .line 345
    .line 346
    move-result-object v3

    .line 347
    :goto_15a
    instance-of v4, v3, Lkotlin/Result$Failure;

    .line 348
    .line 349
    if-eqz v4, :cond_15f

    .line 350
    .line 351
    goto :goto_160

    .line 352
    :cond_15f
    move-object v5, v3

    .line 353
    :goto_160
    check-cast v5, Lorg/json/JSONObject;

    .line 354
    .line 355
    :cond_162
    const-string v3, "rootPurged"

    .line 356
    .line 357
    invoke-virtual {p0, v3, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 358
    .line 359
    .line 360
    move-result v3

    .line 361
    if-nez v3, :cond_18b

    .line 362
    .line 363
    if-eqz v5, :cond_189

    .line 364
    .line 365
    const-string v3, "schema"

    .line 366
    .line 367
    invoke-virtual {v5, v3, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 368
    .line 369
    .line 370
    move-result v3

    .line 371
    if-ne v3, v6, :cond_189

    .line 372
    .line 373
    const-string v3, "mode"

    .line 374
    .line 375
    invoke-virtual {v5, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object v3

    .line 379
    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 380
    .line 381
    .line 382
    move-result v3

    .line 383
    if-eqz v3, :cond_189

    .line 384
    .line 385
    const-string v3, "rootPurged"

    .line 386
    .line 387
    invoke-virtual {v5, v3, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 388
    .line 389
    .line 390
    move-result v3

    .line 391
    if-eqz v3, :cond_189

    .line 392
    .line 393
    goto :goto_18b

    .line 394
    :cond_189
    move v3, v1

    .line 395
    goto :goto_18c

    .line 396
    :cond_18b
    :goto_18b
    move v3, v6

    .line 397
    :goto_18c
    const-string v4, "schema"

    .line 398
    .line 399
    invoke-virtual {p0, v4, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 400
    .line 401
    .line 402
    move-result v4

    .line 403
    if-ne v4, v6, :cond_1d3

    .line 404
    .line 405
    const-string v4, "verified"

    .line 406
    .line 407
    invoke-virtual {p0, v4, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 408
    .line 409
    .line 410
    move-result p0

    .line 411
    if-eqz p0, :cond_1d3

    .line 412
    .line 413
    const-string p0, "apply"

    .line 414
    .line 415
    const-string v4, "revert"

    .line 416
    .line 417
    filled-new-array {p0, v4}, [Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object p0

    .line 421
    invoke-static {p0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 422
    .line 423
    .line 424
    move-result-object p0

    .line 425
    invoke-interface {p0, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 426
    .line 427
    .line 428
    move-result p0

    .line 429
    if-eqz p0, :cond_1d3

    .line 430
    .line 431
    if-eqz v3, :cond_1d3

    .line 432
    .line 433
    const-string p0, "done"

    .line 434
    .line 435
    const-wide/16 v2, 0x400

    .line 436
    .line 437
    invoke-static {p1, p0, v2, v3}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object p0

    .line 441
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 442
    .line 443
    .line 444
    move-result-object p0

    .line 445
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 446
    .line 447
    .line 448
    move-result-object p0

    .line 449
    const-string p1, "INSTALL_COMMITTED; vivo_zalo_audio_ok"

    .line 450
    .line 451
    invoke-static {p0, p1, v1}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 452
    .line 453
    .line 454
    move-result p0

    .line 455
    if-eqz p0, :cond_1cb

    .line 456
    .line 457
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 458
    .line 459
    goto :goto_20f

    .line 460
    :cond_1cb
    const-string p0, "vivo_zalo_audio_incomplete"

    .line 461
    .line 462
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 463
    .line 464
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 465
    .line 466
    .line 467
    throw p1

    .line 468
    :cond_1d3
    const-string p0, "vivo_zalo_audio_incomplete"

    .line 469
    .line 470
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 471
    .line 472
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 473
    .line 474
    .line 475
    throw p1

    .line 476
    :cond_1db
    const-string p0, "vivo_plan_binding"

    .line 477
    .line 478
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 479
    .line 480
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 481
    .line 482
    .line 483
    throw p1

    .line 484
    :cond_1e3
    const-string p0, "vivo_plan_binding"

    .line 485
    .line 486
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 487
    .line 488
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 489
    .line 490
    .line 491
    throw p1

    .line 492
    :cond_1eb
    const-string p0, "vivo_plan_binding"

    .line 493
    .line 494
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 495
    .line 496
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 497
    .line 498
    .line 499
    throw p1

    .line 500
    :cond_1f3
    const-string p0, "vivo_plan_binding"

    .line 501
    .line 502
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 503
    .line 504
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 505
    .line 506
    .line 507
    throw p1

    .line 508
    :cond_1fb
    const-string p0, "vivo_trust_restore"

    .line 509
    .line 510
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 511
    .line 512
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 513
    .line 514
    .line 515
    throw p1

    .line 516
    :cond_203
    const-string p0, "vivo_zalo_audio_failed"

    .line 517
    .line 518
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 519
    .line 520
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 521
    .line 522
    .line 523
    throw p1
    :try_end_20b
    .catchall {:try_start_156 .. :try_end_20b} :catchall_145

    .line 524
    :goto_20b
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 525
    .line 526
    .line 527
    move-result-object p0

    .line 528
    :goto_20f
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 529
    .line 530
    instance-of v1, p0, Lkotlin/Result$Failure;

    .line 531
    .line 532
    if-eqz v1, :cond_216

    .line 533
    .line 534
    move-object p0, p1

    .line 535
    :cond_216
    check-cast p0, Ljava/lang/Boolean;

    .line 536
    .line 537
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 538
    .line 539
    .line 540
    move-result p1

    .line 541
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->cacheLock:Ljava/lang/Object;

    .line 542
    .line 543
    monitor-enter v1

    .line 544
    :try_start_21f
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->verdictCache:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$verdictCache$1;

    .line 545
    .line 546
    invoke-virtual {v2, v0, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_224
    .catchall {:try_start_21f .. :try_end_224} :catchall_226

    .line 547
    .line 548
    .line 549
    monitor-exit v1

    .line 550
    return p1

    .line 551
    :catchall_226
    move-exception p0

    .line 552
    monitor-exit v1

    .line 553
    throw p0

    .line 554
    :goto_229
    monitor-exit v2

    .line 555
    throw p0
.end method

###### Class com.xuannguyen.cmtoppo.core.InstallCompletion.CacheKey (com.xuannguyen.cmtoppo.core.InstallCompletion$CacheKey)
.class public final Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public jobPath:Ljava/lang/String;

.field public kind:Ljava/lang/String;

.field public profileHash:Ljava/lang/String;

.field public stamps:Ljava/util/ArrayList;


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .registers 4

    .line 1
    if-ne p0, p1, :cond_3

    .line 2
    .line 3
    goto :goto_37

    .line 4
    :cond_3
    instance-of v0, p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;

    .line 5
    .line 6
    if-nez v0, :cond_8

    .line 7
    .line 8
    goto :goto_35

    .line 9
    :cond_8
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;->kind:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v1, p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;->kind:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_15

    .line 20
    .line 21
    goto :goto_35

    .line 22
    :cond_15
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;->jobPath:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v1, p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;->jobPath:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_20

    .line 31
    .line 32
    goto :goto_35

    .line 33
    :cond_20
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;->profileHash:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v1, p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;->profileHash:Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_2b

    .line 42
    .line 43
    goto :goto_35

    .line 44
    :cond_2b
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;->stamps:Ljava/util/ArrayList;

    .line 45
    .line 46
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;->stamps:Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    if-nez p0, :cond_37

    .line 53
    .line 54
    :goto_35
    const/4 p0, 0x0

    .line 55
    return p0

    .line 56
    :cond_37
    :goto_37
    const/4 p0, 0x1

    .line 57
    return p0
.end method

.method public final hashCode()I
    .registers 4

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;->kind:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;->jobPath:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IILjava/lang/String;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;->profileHash:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {v0, v1, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IILjava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;->stamps:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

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
    .registers 7

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;->kind:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;->jobPath:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;->profileHash:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$CacheKey;->stamps:Ljava/util/ArrayList;

    .line 8
    .line 9
    const-string v3, ", jobPath="

    .line 10
    .line 11
    const-string v4, ", profileHash="

    .line 12
    .line 13
    const-string v5, "CacheKey(kind="

    .line 14
    .line 15
    invoke-static {v5, v0, v3, v1, v4}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v1, ", stamps="

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p0, ")"

    .line 31
    .line 32
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.core.InstallCompletion.FileStamp (com.xuannguyen.cmtoppo.core.InstallCompletion$FileStamp)
.class public final Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public final exists:Z

.field public final length:J

.field public final mtime:J

.field public final regular:Z


# direct methods
.method public constructor <init>(ZZJJ)V
    .registers 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;->exists:Z

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;->regular:Z

    .line 7
    .line 8
    iput-wide p3, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;->length:J

    .line 9
    .line 10
    iput-wide p5, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;->mtime:J

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .registers 6

    .line 1
    if-ne p0, p1, :cond_3

    .line 2
    .line 3
    goto :goto_2b

    .line 4
    :cond_3
    instance-of v0, p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;

    .line 5
    .line 6
    if-nez v0, :cond_8

    .line 7
    .line 8
    goto :goto_29

    .line 9
    :cond_8
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;

    .line 10
    .line 11
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;->exists:Z

    .line 12
    .line 13
    iget-boolean v1, p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;->exists:Z

    .line 14
    .line 15
    if-eq v0, v1, :cond_11

    .line 16
    .line 17
    goto :goto_29

    .line 18
    :cond_11
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;->regular:Z

    .line 19
    .line 20
    iget-boolean v1, p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;->regular:Z

    .line 21
    .line 22
    if-eq v0, v1, :cond_18

    .line 23
    .line 24
    goto :goto_29

    .line 25
    :cond_18
    iget-wide v0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;->length:J

    .line 26
    .line 27
    iget-wide v2, p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;->length:J

    .line 28
    .line 29
    cmp-long v0, v0, v2

    .line 30
    .line 31
    if-eqz v0, :cond_21

    .line 32
    .line 33
    goto :goto_29

    .line 34
    :cond_21
    iget-wide v0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;->mtime:J

    .line 35
    .line 36
    iget-wide p0, p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;->mtime:J

    .line 37
    .line 38
    cmp-long p0, v0, p0

    .line 39
    .line 40
    if-eqz p0, :cond_2b

    .line 41
    .line 42
    :goto_29
    const/4 p0, 0x0

    .line 43
    return p0

    .line 44
    :cond_2b
    :goto_2b
    const/4 p0, 0x1

    .line 45
    return p0
.end method

.method public final hashCode()I
    .registers 5

    .line 1
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;->exists:Z

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-boolean v2, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;->regular:Z

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IIZ)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-wide v2, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;->length:J

    .line 17
    .line 18
    invoke-static {v2, v3, v0, v1}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(JII)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-wide v1, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;->mtime:J

    .line 23
    .line 24
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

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
    .registers 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "FileStamp(exists="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;->exists:Z

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", regular="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;->regular:Z

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", length="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-wide v1, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;->length:J

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", mtime="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-wide v1, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$FileStamp;->mtime:J

    .line 39
    .line 40
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string p0, ")"

    .line 44
    .line 45
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.core.InstallCompletion.VivoRfUpgradeEvidence (com.xuannguyen.cmtoppo.core.InstallCompletion$VivoRfUpgradeEvidence)
.class public final Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public final aa01DualVerified:Z

.field public final bandsRestored:Z

.field public final bomVariant:Ljava/lang/String;

.field public final gpsAidingPurgedCount:I

.field public final lteTasLocked:Z

.field public final mode:Ljava/lang/String;

.field public final n41FallbackApplied:Z

.field public final nrTasDynamic:Z

.field public final pcbSet:Ljava/lang/String;

.field public final schema:I

.field public final tasUnlocked:Z

.field public final verdict:Ljava/lang/String;


# direct methods
.method public constructor <init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;ZZIZ)V
    .registers 13

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->schema:I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->verdict:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->bomVariant:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->pcbSet:Ljava/lang/String;

    .line 11
    .line 12
    iput-boolean p5, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->aa01DualVerified:Z

    .line 13
    .line 14
    iput-boolean p6, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->lteTasLocked:Z

    .line 15
    .line 16
    iput-boolean p7, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->nrTasDynamic:Z

    .line 17
    .line 18
    iput-object p8, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->mode:Ljava/lang/String;

    .line 19
    .line 20
    iput-boolean p9, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->bandsRestored:Z

    .line 21
    .line 22
    iput-boolean p10, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->tasUnlocked:Z

    .line 23
    .line 24
    iput p11, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->gpsAidingPurgedCount:I

    .line 25
    .line 26
    iput-boolean p12, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->n41FallbackApplied:Z

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .registers 4

    .line 1
    if-ne p0, p1, :cond_4

    .line 2
    .line 3
    goto/16 :goto_71

    .line 4
    .line 5
    :cond_4
    instance-of v0, p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    .line 6
    .line 7
    if-nez v0, :cond_a

    .line 8
    .line 9
    goto/16 :goto_6f

    .line 10
    .line 11
    :cond_a
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    .line 12
    .line 13
    iget v0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->schema:I

    .line 14
    .line 15
    iget v1, p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->schema:I

    .line 16
    .line 17
    if-eq v0, v1, :cond_13

    .line 18
    .line 19
    goto :goto_6f

    .line 20
    :cond_13
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->verdict:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v1, p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->verdict:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1e

    .line 29
    .line 30
    goto :goto_6f

    .line 31
    :cond_1e
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->bomVariant:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v1, p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->bomVariant:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_29

    .line 40
    .line 41
    goto :goto_6f

    .line 42
    :cond_29
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->pcbSet:Ljava/lang/String;

    .line 43
    .line 44
    iget-object v1, p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->pcbSet:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_34

    .line 51
    .line 52
    goto :goto_6f

    .line 53
    :cond_34
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->aa01DualVerified:Z

    .line 54
    .line 55
    iget-boolean v1, p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->aa01DualVerified:Z

    .line 56
    .line 57
    if-eq v0, v1, :cond_3b

    .line 58
    .line 59
    goto :goto_6f

    .line 60
    :cond_3b
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->lteTasLocked:Z

    .line 61
    .line 62
    iget-boolean v1, p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->lteTasLocked:Z

    .line 63
    .line 64
    if-eq v0, v1, :cond_42

    .line 65
    .line 66
    goto :goto_6f

    .line 67
    :cond_42
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->nrTasDynamic:Z

    .line 68
    .line 69
    iget-boolean v1, p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->nrTasDynamic:Z

    .line 70
    .line 71
    if-eq v0, v1, :cond_49

    .line 72
    .line 73
    goto :goto_6f

    .line 74
    :cond_49
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->mode:Ljava/lang/String;

    .line 75
    .line 76
    iget-object v1, p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->mode:Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-nez v0, :cond_54

    .line 83
    .line 84
    goto :goto_6f

    .line 85
    :cond_54
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->bandsRestored:Z

    .line 86
    .line 87
    iget-boolean v1, p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->bandsRestored:Z

    .line 88
    .line 89
    if-eq v0, v1, :cond_5b

    .line 90
    .line 91
    goto :goto_6f

    .line 92
    :cond_5b
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->tasUnlocked:Z

    .line 93
    .line 94
    iget-boolean v1, p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->tasUnlocked:Z

    .line 95
    .line 96
    if-eq v0, v1, :cond_62

    .line 97
    .line 98
    goto :goto_6f

    .line 99
    :cond_62
    iget v0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->gpsAidingPurgedCount:I

    .line 100
    .line 101
    iget v1, p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->gpsAidingPurgedCount:I

    .line 102
    .line 103
    if-eq v0, v1, :cond_69

    .line 104
    .line 105
    goto :goto_6f

    .line 106
    :cond_69
    iget-boolean p0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->n41FallbackApplied:Z

    .line 107
    .line 108
    iget-boolean p1, p1, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->n41FallbackApplied:Z

    .line 109
    .line 110
    if-eq p0, p1, :cond_71

    .line 111
    .line 112
    :goto_6f
    const/4 p0, 0x0

    .line 113
    return p0

    .line 114
    :cond_71
    :goto_71
    const/4 p0, 0x1

    .line 115
    return p0
.end method

.method public final hashCode()I
    .registers 5

    .line 1
    iget v0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->schema:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-static {v0, v1, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IIZ)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->verdict:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v0, v1, v3}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IILjava/lang/String;)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->bomVariant:Ljava/lang/String;

    .line 22
    .line 23
    invoke-static {v0, v1, v3}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IILjava/lang/String;)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->pcbSet:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {v0, v1, v3}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IILjava/lang/String;)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget-boolean v3, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->aa01DualVerified:Z

    .line 34
    .line 35
    invoke-static {v0, v1, v3}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IIZ)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    invoke-static {v0, v1, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IIZ)I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    iget-boolean v2, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->lteTasLocked:Z

    .line 44
    .line 45
    invoke-static {v0, v1, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IIZ)I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    iget-boolean v2, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->nrTasDynamic:Z

    .line 50
    .line 51
    invoke-static {v0, v1, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IIZ)I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->mode:Ljava/lang/String;

    .line 56
    .line 57
    invoke-static {v0, v1, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IILjava/lang/String;)I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    iget-boolean v2, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->bandsRestored:Z

    .line 62
    .line 63
    invoke-static {v0, v1, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IIZ)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    iget-boolean v2, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->tasUnlocked:Z

    .line 68
    .line 69
    invoke-static {v0, v1, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IIZ)I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    iget v2, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->gpsAidingPurgedCount:I

    .line 74
    .line 75
    invoke-static {v2, v0, v1}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(III)I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    iget-boolean p0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->n41FallbackApplied:Z

    .line 80
    .line 81
    invoke-static {p0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 82
    .line 83
    .line 84
    move-result p0

    .line 85
    add-int/2addr p0, v0

    .line 86
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .registers 6

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "VivoRfUpgradeEvidence(schema="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->schema:I

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", verified=true, verdict="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->verdict:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", bomVariant="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v1, ", pcbSet="

    .line 29
    .line 30
    const-string v2, ", aa01DualVerified="

    .line 31
    .line 32
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->bomVariant:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->pcbSet:Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {v0, v3, v1, v4, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const-string v1, ", aa01MirrorEqual=true, lteTasLocked="

    .line 40
    .line 41
    const-string v2, ", nrTasDynamic="

    .line 42
    .line 43
    iget-boolean v3, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->aa01DualVerified:Z

    .line 44
    .line 45
    iget-boolean v4, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->lteTasLocked:Z

    .line 46
    .line 47
    invoke-static {v0, v3, v1, v4, v2}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/StringBuilder;ZLjava/lang/String;ZLjava/lang/String;)V

    .line 48
    .line 49
    .line 50
    const-string v1, ", mode="

    .line 51
    .line 52
    const-string v2, ", bandsRestored="

    .line 53
    .line 54
    iget-boolean v3, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->nrTasDynamic:Z

    .line 55
    .line 56
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->mode:Ljava/lang/String;

    .line 57
    .line 58
    invoke-static {v0, v3, v1, v4, v2}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/StringBuilder;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    const-string v1, ", tasUnlocked="

    .line 62
    .line 63
    const-string v2, ", gpsAidingPurgedCount="

    .line 64
    .line 65
    iget-boolean v3, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->bandsRestored:Z

    .line 66
    .line 67
    iget-boolean v4, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->tasUnlocked:Z

    .line 68
    .line 69
    invoke-static {v0, v3, v1, v4, v2}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/StringBuilder;ZLjava/lang/String;ZLjava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iget v1, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->gpsAidingPurgedCount:I

    .line 73
    .line 74
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v1, ", n41FallbackApplied="

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    iget-boolean p0, p0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->n41FallbackApplied:Z

    .line 83
    .line 84
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string p0, ")"

    .line 88
    .line 89
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0
.end method
