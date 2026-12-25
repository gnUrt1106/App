###### Class com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda12 (com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda12)
.class public final synthetic Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda12;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public synthetic f$0:Ljava/io/File;

.field public synthetic f$1:Lcom/xuannguyen/cmtoppo/core/JobStore;

.field public synthetic f$2:I

.field public synthetic f$3:J

.field public synthetic f$4:Ljava/lang/String;

.field public synthetic f$5:J

.field public synthetic f$6:Ljava/lang/String;


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .registers 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda12;->f$0:Ljava/io/File;

    .line 4
    .line 5
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda12;->f$1:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 6
    .line 7
    iget v3, v0, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda12;->f$2:I

    .line 8
    .line 9
    iget-wide v4, v0, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda12;->f$3:J

    .line 10
    .line 11
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda12;->f$4:Ljava/lang/String;

    .line 12
    .line 13
    iget-wide v7, v0, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda12;->f$5:J

    .line 14
    .line 15
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda12;->f$6:Ljava/lang/String;

    .line 16
    .line 17
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 18
    .line 19
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->readPinnedRoot(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;

    .line 20
    .line 21
    .line 22
    move-result-object v10

    .line 23
    if-eqz v10, :cond_21

    .line 24
    .line 25
    iget-object v11, v10, Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;->rootKind:Ljava/lang/String;

    .line 26
    .line 27
    const-string v12, "manual"

    .line 28
    .line 29
    invoke-virtual {v11, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v11

    .line 33
    goto :goto_25

    .line 34
    :cond_21
    iget-object v11, v2, Lcom/xuannguyen/cmtoppo/core/JobStore;->profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 35
    .line 36
    iget-boolean v11, v11, Lcom/xuannguyen/cmtoppo/core/RomProfile;->manualRoot:Z

    .line 37
    .line 38
    :goto_25
    const-string v12, "Failed requirement."

    .line 39
    .line 40
    if-nez v11, :cond_1e8

    .line 41
    .line 42
    if-ltz v3, :cond_1e8

    .line 43
    .line 44
    const-wide/16 v14, 0x0

    .line 45
    .line 46
    cmp-long v16, v4, v14

    .line 47
    .line 48
    if-lez v16, :cond_1e8

    .line 49
    .line 50
    move-wide/from16 v16, v14

    .line 51
    .line 52
    new-instance v14, Ljava/io/File;

    .line 53
    .line 54
    const-string v15, "profile.sha"

    .line 55
    .line 56
    invoke-direct {v14, v1, v15}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sget-object v15, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 60
    .line 61
    invoke-static {v14, v15}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v14

    .line 65
    iget-object v13, v2, Lcom/xuannguyen/cmtoppo/core/JobStore;->profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 66
    .line 67
    move-wide/from16 v18, v7

    .line 68
    .line 69
    iget-object v7, v13, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 70
    .line 71
    iget-object v8, v13, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 72
    .line 73
    invoke-virtual {v14, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v7

    .line 77
    if-eqz v7, :cond_1e1

    .line 78
    .line 79
    new-instance v7, Ljava/io/File;

    .line 80
    .line 81
    const-string v14, "root.requested"

    .line 82
    .line 83
    invoke-direct {v7, v1, v14}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v7}, Ljava/io/File;->isFile()Z

    .line 87
    .line 88
    .line 89
    move-result v7

    .line 90
    if-eqz v7, :cond_1e1

    .line 91
    .line 92
    invoke-static {v4, v5, v6}, Lcom/xuannguyen/cmtoppo/core/RootLog;->current(JLjava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v7

    .line 96
    if-eqz v7, :cond_1da

    .line 97
    .line 98
    new-instance v14, Lorg/json/JSONObject;

    .line 99
    .line 100
    invoke-direct {v14, v6}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    move-object/from16 v20, v12

    .line 104
    .line 105
    const-string v12, "startedAt"

    .line 106
    .line 107
    invoke-virtual {v14, v12}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 108
    .line 109
    .line 110
    move-result-wide v21

    .line 111
    cmp-long v12, v21, v16

    .line 112
    .line 113
    if-lez v12, :cond_1d5

    .line 114
    .line 115
    cmp-long v12, v18, v21

    .line 116
    .line 117
    if-ltz v12, :cond_1d5

    .line 118
    .line 119
    const/4 v12, 0x0

    .line 120
    invoke-static {v6, v4, v5, v12}, Lcom/xuannguyen/cmtoppo/core/RootLog;->failure(Ljava/lang/String;JLjava/lang/Integer;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    const-wide/32 v23, 0x927c0

    .line 125
    .line 126
    .line 127
    if-eqz v10, :cond_c3

    .line 128
    .line 129
    iget-object v10, v10, Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;->rootSettleSeconds:Ljava/lang/Integer;

    .line 130
    .line 131
    if-eqz v10, :cond_c3

    .line 132
    .line 133
    invoke-virtual {v10}, Ljava/lang/Number;->intValue()I

    .line 134
    .line 135
    .line 136
    move-result v10

    .line 137
    if-eqz v8, :cond_94

    .line 138
    .line 139
    iget-object v12, v8, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->policy:Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;

    .line 140
    .line 141
    if-eqz v12, :cond_94

    .line 142
    .line 143
    move-wide/from16 v25, v4

    .line 144
    .line 145
    iget-wide v4, v12, Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;->rootSettleSeconds:J

    .line 146
    .line 147
    :goto_92
    move-object v12, v9

    .line 148
    goto :goto_99

    .line 149
    :cond_94
    move-wide/from16 v25, v4

    .line 150
    .line 151
    move-wide/from16 v4, v16

    .line 152
    .line 153
    goto :goto_92

    .line 154
    :goto_99
    int-to-long v9, v10

    .line 155
    invoke-static {v4, v5, v9, v10}, Ljava/lang/Math;->max(JJ)J

    .line 156
    .line 157
    .line 158
    move-result-wide v4

    .line 159
    if-eqz v8, :cond_a7

    .line 160
    .line 161
    iget-object v9, v8, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->policy:Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;

    .line 162
    .line 163
    if-eqz v9, :cond_a7

    .line 164
    .line 165
    iget-wide v9, v9, Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;->rootAttemptTimeoutMs:J

    .line 166
    .line 167
    goto :goto_a9

    .line 168
    :cond_a7
    move-wide/from16 v9, v23

    .line 169
    .line 170
    :goto_a9
    if-eqz v8, :cond_b6

    .line 171
    .line 172
    iget-object v8, v8, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->policy:Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;

    .line 173
    .line 174
    if-eqz v8, :cond_b6

    .line 175
    .line 176
    move-wide/from16 v27, v4

    .line 177
    .line 178
    iget-wide v4, v8, Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;->rootTimeoutMs:J

    .line 179
    .line 180
    move-wide/from16 v23, v4

    .line 181
    .line 182
    goto :goto_b8

    .line 183
    :cond_b6
    move-wide/from16 v27, v4

    .line 184
    .line 185
    :goto_b8
    const-wide/16 v4, 0x3e8

    .line 186
    .line 187
    mul-long v4, v4, v27

    .line 188
    .line 189
    add-long v4, v4, v23

    .line 190
    .line 191
    invoke-static {v9, v10, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 192
    .line 193
    .line 194
    move-result-wide v23

    .line 195
    goto :goto_d0

    .line 196
    :cond_c3
    move-wide/from16 v25, v4

    .line 197
    .line 198
    move-object v12, v9

    .line 199
    if-eqz v8, :cond_d0

    .line 200
    .line 201
    iget-object v4, v8, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->policy:Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;

    .line 202
    .line 203
    if-eqz v4, :cond_d0

    .line 204
    .line 205
    iget-wide v4, v4, Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;->rootAttemptTimeoutMs:J

    .line 206
    .line 207
    move-wide/from16 v23, v4

    .line 208
    .line 209
    :cond_d0
    :goto_d0
    sub-long v4, v18, v21

    .line 210
    .line 211
    cmp-long v8, v4, v16

    .line 212
    .line 213
    if-gez v8, :cond_d8

    .line 214
    .line 215
    move-wide/from16 v4, v16

    .line 216
    .line 217
    :cond_d8
    sub-long v23, v23, v4

    .line 218
    .line 219
    cmp-long v4, v23, v16

    .line 220
    .line 221
    if-gez v4, :cond_e0

    .line 222
    .line 223
    move-wide/from16 v23, v16

    .line 224
    .line 225
    :cond_e0
    cmp-long v4, v23, v16

    .line 226
    .line 227
    const/4 v5, 0x0

    .line 228
    const/4 v8, 0x1

    .line 229
    if-nez v4, :cond_e8

    .line 230
    .line 231
    move v4, v8

    .line 232
    goto :goto_e9

    .line 233
    :cond_e8
    move v4, v5

    .line 234
    :goto_e9
    const-string v9, "CMT_ROOT_PROFILE_REJECTED"

    .line 235
    .line 236
    invoke-static {v6, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v9

    .line 240
    if-nez v9, :cond_1d0

    .line 241
    .line 242
    if-nez v4, :cond_f9

    .line 243
    .line 244
    invoke-static {v13, v6, v11}, Lcom/xuannguyen/cmtoppo/core/RootLog;->rebootsOnFailure(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Z)Z

    .line 245
    .line 246
    .line 247
    move-result v4

    .line 248
    if-eqz v4, :cond_1d0

    .line 249
    .line 250
    :cond_f9
    invoke-virtual {v2, v1, v5}, Lcom/xuannguyen/cmtoppo/core/JobStore;->packageReady(Ljava/io/File;Z)Z

    .line 251
    .line 252
    .line 253
    move-result v2

    .line 254
    if-nez v2, :cond_11b

    .line 255
    .line 256
    invoke-virtual {v13}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getLocalPreparation()Z

    .line 257
    .line 258
    .line 259
    move-result v2

    .line 260
    if-nez v2, :cond_11b

    .line 261
    .line 262
    invoke-virtual {v13}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoCnCamera()Z

    .line 263
    .line 264
    .line 265
    move-result v2

    .line 266
    if-eqz v2, :cond_11d

    .line 267
    .line 268
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession;->BUILTIN_BOM_CAL_PLANS:Ljava/util/Map;

    .line 269
    .line 270
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->readCnCameraMode(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/CnCameraMode;

    .line 271
    .line 272
    .line 273
    move-result-object v2

    .line 274
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/CnCameraMode;->wire:Ljava/lang/String;

    .line 275
    .line 276
    const-string v4, "rollback"

    .line 277
    .line 278
    invoke-virtual {v2, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    move-result v2

    .line 282
    if-eqz v2, :cond_11d

    .line 283
    .line 284
    :cond_11b
    const/4 v2, 0x0

    .line 285
    goto :goto_122

    .line 286
    :cond_11d
    invoke-static/range {v20 .. v20}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    const/4 v2, 0x0

    .line 290
    return-object v2

    .line 291
    :goto_122
    :try_start_122
    invoke-virtual {v0, v1, v8, v2}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->requirePreloadUpgradeReady(Ljava/io/File;ZLorg/json/JSONObject;)V
    :try_end_125
    .catch Ljava/lang/IllegalArgumentException; {:try_start_122 .. :try_end_125} :catch_1c7

    .line 292
    .line 293
    .line 294
    new-instance v2, Ljava/io/File;

    .line 295
    .line 296
    const-string v0, "root-exhausted-reboot."

    .line 297
    .line 298
    invoke-static {v3, v0}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(ILjava/lang/String;)Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    invoke-direct {v2, v1, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v2}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    sget-object v4, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 310
    .line 311
    filled-new-array {v4}, [Ljava/nio/file/LinkOption;

    .line 312
    .line 313
    .line 314
    move-result-object v4

    .line 315
    invoke-static {v0, v4}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 316
    .line 317
    .line 318
    move-result v0

    .line 319
    const-string v4, "requestedAt"

    .line 320
    .line 321
    const-string v6, "bootStamp"

    .line 322
    .line 323
    if-nez v0, :cond_190

    .line 324
    .line 325
    :try_start_144
    new-instance v0, Lorg/json/JSONObject;

    .line 326
    .line 327
    invoke-static {v2, v15}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object v9

    .line 331
    invoke-direct {v0, v9}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_14d
    .catchall {:try_start_144 .. :try_end_14d} :catchall_14e

    .line 332
    .line 333
    .line 334
    goto :goto_153

    .line 335
    :catchall_14e
    move-exception v0

    .line 336
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    :goto_153
    instance-of v9, v0, Lkotlin/Result$Failure;

    .line 341
    .line 342
    if-eqz v9, :cond_158

    .line 343
    .line 344
    const/4 v0, 0x0

    .line 345
    :cond_158
    check-cast v0, Lorg/json/JSONObject;

    .line 346
    .line 347
    if-eqz v0, :cond_161

    .line 348
    .line 349
    invoke-virtual {v0, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v9

    .line 353
    goto :goto_162

    .line 354
    :cond_161
    const/4 v9, 0x0

    .line 355
    :goto_162
    if-nez v9, :cond_166

    .line 356
    .line 357
    const-string v9, ""

    .line 358
    .line 359
    :cond_166
    const-wide/16 v10, -0x1

    .line 360
    .line 361
    if-eqz v0, :cond_16e

    .line 362
    .line 363
    invoke-virtual {v0, v4, v10, v11}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    .line 364
    .line 365
    .line 366
    move-result-wide v10

    .line 367
    :cond_16e
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->temporarySuHashes:Ljava/util/Set;

    .line 368
    .line 369
    invoke-static {v12}, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->validBootStamp(Ljava/lang/String;)Z

    .line 370
    .line 371
    .line 372
    move-result v0

    .line 373
    if-eqz v0, :cond_182

    .line 374
    .line 375
    invoke-static {v9}, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->validBootStamp(Ljava/lang/String;)Z

    .line 376
    .line 377
    .line 378
    move-result v0

    .line 379
    if-eqz v0, :cond_182

    .line 380
    .line 381
    invoke-virtual {v9, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 382
    .line 383
    .line 384
    move-result v0

    .line 385
    if-eqz v0, :cond_190

    .line 386
    .line 387
    :cond_182
    invoke-static {v9}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 388
    .line 389
    .line 390
    move-result v0

    .line 391
    if-eqz v0, :cond_1c2

    .line 392
    .line 393
    cmp-long v0, v10, v16

    .line 394
    .line 395
    if-lez v0, :cond_1c2

    .line 396
    .line 397
    cmp-long v0, v18, v10

    .line 398
    .line 399
    if-gez v0, :cond_1c2

    .line 400
    .line 401
    :cond_190
    new-instance v0, Ljava/io/File;

    .line 402
    .line 403
    const-string v5, "root-exhausted.log"

    .line 404
    .line 405
    invoke-direct {v0, v1, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 406
    .line 407
    .line 408
    invoke-static {v0, v7}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;Ljava/lang/String;)V

    .line 409
    .line 410
    .line 411
    new-instance v0, Lorg/json/JSONObject;

    .line 412
    .line 413
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 414
    .line 415
    .line 416
    const-string v1, "profileHash"

    .line 417
    .line 418
    iget-object v5, v13, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 419
    .line 420
    invoke-virtual {v0, v1, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 421
    .line 422
    .line 423
    move-result-object v0

    .line 424
    move-wide/from16 v9, v25

    .line 425
    .line 426
    invoke-virtual {v0, v4, v9, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 427
    .line 428
    .line 429
    move-result-object v0

    .line 430
    const-string v1, "bootCount"

    .line 431
    .line 432
    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 433
    .line 434
    .line 435
    move-result-object v0

    .line 436
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->temporarySuHashes:Ljava/util/Set;

    .line 437
    .line 438
    invoke-static {v12}, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->validBootStamp(Ljava/lang/String;)Z

    .line 439
    .line 440
    .line 441
    move-result v1

    .line 442
    if-eqz v1, :cond_1be

    .line 443
    .line 444
    invoke-virtual {v0, v6, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 445
    .line 446
    .line 447
    :cond_1be
    invoke-static {v2, v0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Lorg/json/JSONObject;)V

    .line 448
    .line 449
    .line 450
    move v5, v8

    .line 451
    :cond_1c2
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 452
    .line 453
    .line 454
    move-result-object v0

    .line 455
    return-object v0

    .line 456
    :catch_1c7
    move-exception v0

    .line 457
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 458
    .line 459
    const-string v2, "CMT_ROOT_REBOOT_WRITE_PENDING"

    .line 460
    .line 461
    invoke-direct {v1, v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 462
    .line 463
    .line 464
    throw v1

    .line 465
    :cond_1d0
    invoke-static/range {v20 .. v20}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 466
    .line 467
    .line 468
    const/4 v2, 0x0

    .line 469
    return-object v2

    .line 470
    :cond_1d5
    const/4 v2, 0x0

    .line 471
    invoke-static/range {v20 .. v20}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 472
    .line 473
    .line 474
    return-object v2

    .line 475
    :cond_1da
    const/4 v2, 0x0

    .line 476
    const-string v0, "Required value was null."

    .line 477
    .line 478
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 479
    .line 480
    .line 481
    return-object v2

    .line 482
    :cond_1e1
    move-object/from16 v20, v12

    .line 483
    .line 484
    const/4 v2, 0x0

    .line 485
    invoke-static/range {v20 .. v20}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 486
    .line 487
    .line 488
    return-object v2

    .line 489
    :cond_1e8
    move-object/from16 v20, v12

    .line 490
    .line 491
    const/4 v2, 0x0

    .line 492
    invoke-static/range {v20 .. v20}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 493
    .line 494
    .line 495
    return-object v2
.end method
