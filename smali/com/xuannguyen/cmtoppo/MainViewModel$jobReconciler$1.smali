###### Class com.xuannguyen.cmtoppo.MainViewModel$jobReconciler$1 (com.xuannguyen.cmtoppo.MainViewModel$jobReconciler$1)
.class public final Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public synthetic this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;


# direct methods
.method public synthetic constructor <init>(Lcom/xuannguyen/cmtoppo/MainViewModel;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public maybeRunBundledVivoZaloAudioFix(Lcom/xuannguyen/cmtoppo/core/IShellBridge;Ljava/lang/String;)V
    .registers 25

    .line 1
    move-object/from16 v1, p2

    .line 2
    .line 3
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-object/from16 v0, p0

    .line 7
    .line 8
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 9
    .line 10
    const-string v3, ""

    .line 11
    .line 12
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/VivoZaloAudioFix;->TIER_A_DEVICE_IDS:Ljava/util/Set;

    .line 13
    .line 14
    invoke-virtual {v2}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getInfo()Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v2}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfiles()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->selectableProfiles$default(Ljava/util/List;)Ljava/util/ArrayList;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    invoke-virtual {v2}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getOffers()Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    invoke-virtual {v2}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 31
    .line 32
    .line 33
    move-result-object v6

    .line 34
    iget-object v6, v6, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/DeviceInfo;->isVivo()Z

    .line 46
    .line 47
    .line 48
    move-result v7

    .line 49
    if-eqz v7, :cond_184

    .line 50
    .line 51
    iget-object v7, v0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->region:Ljava/lang/String;

    .line 52
    .line 53
    const-string v8, "GLO"

    .line 54
    .line 55
    invoke-static {v7, v8}, Lkotlin/text/StringsKt__StringsJVMKt;->equals(Ljava/lang/String;Ljava/lang/String;)Z

    .line 56
    .line 57
    .line 58
    move-result v7

    .line 59
    if-nez v7, :cond_3e

    .line 60
    .line 61
    goto/16 :goto_184

    .line 62
    .line 63
    :cond_3e
    iget-object v7, v0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->projectId:Ljava/lang/String;

    .line 64
    .line 65
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->modelCode:Ljava/lang/String;

    .line 66
    .line 67
    invoke-static {v6, v7, v0}, Lcom/xuannguyen/cmtoppo/core/VivoZaloAudioFix;->resolveTierADeviceId(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    if-nez v0, :cond_4a

    .line 72
    .line 73
    goto/16 :goto_184

    .line 74
    .line 75
    :cond_4a
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 76
    .line 77
    .line 78
    move-result v6

    .line 79
    const/4 v7, 0x0

    .line 80
    move v8, v7

    .line 81
    :cond_50
    const/4 v9, 0x0

    .line 82
    if-ge v8, v6, :cond_6b

    .line 83
    .line 84
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v10

    .line 88
    add-int/lit8 v8, v8, 0x1

    .line 89
    .line 90
    move-object v11, v10

    .line 91
    check-cast v11, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 92
    .line 93
    invoke-virtual {v11}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoZaloAudio()Z

    .line 94
    .line 95
    .line 96
    move-result v12

    .line 97
    if-eqz v12, :cond_50

    .line 98
    .line 99
    iget-object v11, v11, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 100
    .line 101
    invoke-static {v11, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v11

    .line 105
    if-eqz v11, :cond_50

    .line 106
    .line 107
    goto :goto_6c

    .line 108
    :cond_6b
    move-object v10, v9

    .line 109
    :goto_6c
    check-cast v10, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 110
    .line 111
    if-nez v10, :cond_72

    .line 112
    .line 113
    goto/16 :goto_184

    .line 114
    .line 115
    :cond_72
    iget-object v0, v10, Lcom/xuannguyen/cmtoppo/core/RomProfile;->ueLite:Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;

    .line 116
    .line 117
    iget-object v4, v10, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 118
    .line 119
    if-eqz v4, :cond_7b

    .line 120
    .line 121
    iget-boolean v6, v4, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->enabled:Z

    .line 122
    .line 123
    goto :goto_81

    .line 124
    :cond_7b
    if-eqz v0, :cond_80

    .line 125
    .line 126
    iget-boolean v6, v0, Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;->enabled:Z

    .line 127
    .line 128
    goto :goto_81

    .line 129
    :cond_80
    move v6, v7

    .line 130
    :goto_81
    if-eqz v4, :cond_86

    .line 131
    .line 132
    iget-boolean v0, v4, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->approvalOnly:Z

    .line 133
    .line 134
    goto :goto_8c

    .line 135
    :cond_86
    if-eqz v0, :cond_8b

    .line 136
    .line 137
    iget-boolean v0, v0, Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;->approvalOnly:Z

    .line 138
    .line 139
    goto :goto_8c

    .line 140
    :cond_8b
    const/4 v0, 0x1

    .line 141
    :goto_8c
    if-eqz v6, :cond_184

    .line 142
    .line 143
    if-eqz v0, :cond_92

    .line 144
    .line 145
    goto/16 :goto_184

    .line 146
    .line 147
    :cond_92
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    :cond_96
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 152
    .line 153
    .line 154
    move-result v4

    .line 155
    if-eqz v4, :cond_ae

    .line 156
    .line 157
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    move-object v5, v4

    .line 162
    check-cast v5, Lcom/xuannguyen/cmtoppo/service/ServiceOffer;

    .line 163
    .line 164
    iget-object v5, v5, Lcom/xuannguyen/cmtoppo/service/ServiceOffer;->id:Ljava/lang/String;

    .line 165
    .line 166
    iget-object v6, v10, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 167
    .line 168
    invoke-virtual {v5, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v5

    .line 172
    if-eqz v5, :cond_96

    .line 173
    .line 174
    goto :goto_af

    .line 175
    :cond_ae
    move-object v4, v9

    .line 176
    :goto_af
    check-cast v4, Lcom/xuannguyen/cmtoppo/service/ServiceOffer;

    .line 177
    .line 178
    if-eqz v4, :cond_bf

    .line 179
    .line 180
    iget-boolean v0, v4, Lcom/xuannguyen/cmtoppo/service/ServiceOffer;->paused:Z

    .line 181
    .line 182
    if-nez v0, :cond_184

    .line 183
    .line 184
    iget-boolean v0, v4, Lcom/xuannguyen/cmtoppo/service/ServiceOffer;->qrAvailable:Z

    .line 185
    .line 186
    if-nez v0, :cond_bf

    .line 187
    .line 188
    iget-boolean v0, v4, Lcom/xuannguyen/cmtoppo/service/ServiceOffer;->usdtAvailable:Z

    .line 189
    .line 190
    if-eqz v0, :cond_184

    .line 191
    .line 192
    :cond_bf
    move-object/from16 v0, p1

    .line 193
    .line 194
    :try_start_c1
    invoke-interface {v0, v3, v7}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->runVivoZaloAudioFix(Ljava/lang/String;Z)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 199
    .line 200
    .line 201
    invoke-static {v0}, Lkotlin/TuplesKt;->fromJson(Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/VivoZaloAudioFixResult;

    .line 202
    .line 203
    .line 204
    move-result-object v0
    :try_end_cc
    .catchall {:try_start_c1 .. :try_end_cc} :catchall_cd

    .line 205
    goto :goto_d2

    .line 206
    :catchall_cd
    move-exception v0

    .line 207
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    :goto_d2
    instance-of v4, v0, Lkotlin/Result$Failure;

    .line 212
    .line 213
    if-nez v4, :cond_14b

    .line 214
    .line 215
    move-object v15, v0

    .line 216
    check-cast v15, Lcom/xuannguyen/cmtoppo/core/VivoZaloAudioFixResult;

    .line 217
    .line 218
    iget-object v5, v2, Lcom/xuannguyen/cmtoppo/MainViewModel;->vivoZaloAudioResult$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 219
    .line 220
    invoke-virtual {v5, v15}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v2}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getInfo()Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    iget-object v5, v5, Lcom/xuannguyen/cmtoppo/DeviceInfo;->version:Ljava/lang/String;

    .line 228
    .line 229
    invoke-static {v5}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 230
    .line 231
    .line 232
    move-result-object v5

    .line 233
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v13

    .line 237
    iget-object v10, v2, Lcom/xuannguyen/cmtoppo/MainViewModel;->reversibleFlowSession:Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession;

    .line 238
    .line 239
    iget v5, v2, Lcom/xuannguyen/cmtoppo/MainViewModel;->bootCount:I

    .line 240
    .line 241
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 242
    .line 243
    .line 244
    move-result-object v14

    .line 245
    const/4 v11, 0x1

    .line 246
    const-string v12, "auto_hook"

    .line 247
    .line 248
    invoke-virtual/range {v10 .. v15}, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession;->persistZaloAudioStatusToDisk(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/xuannguyen/cmtoppo/core/VivoZaloAudioFixResult;)Lcom/xuannguyen/cmtoppo/core/VivoZaloAudioPersistedState;

    .line 249
    .line 250
    .line 251
    new-instance v5, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;

    .line 252
    .line 253
    const/16 v6, 0xe

    .line 254
    .line 255
    invoke-direct {v5, v6}, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;-><init>(B)V

    .line 256
    .line 257
    .line 258
    iput-object v2, v5, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;->f$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 259
    .line 260
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v2, v5}, Lcom/xuannguyen/cmtoppo/MainViewModel;->postMain(Lkotlin/jvm/functions/Function0;)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v15}, Lcom/xuannguyen/cmtoppo/core/VivoZaloAudioFixResult;->getAllPassed()Z

    .line 267
    .line 268
    .line 269
    move-result v5

    .line 270
    iget-object v6, v15, Lcom/xuannguyen/cmtoppo/core/VivoZaloAudioFixResult;->product:Ljava/lang/String;

    .line 271
    .line 272
    iget-object v7, v15, Lcom/xuannguyen/cmtoppo/core/VivoZaloAudioFixResult;->voipPatchedIds:Ljava/util/List;

    .line 273
    .line 274
    const/16 v20, 0x0

    .line 275
    .line 276
    const/16 v21, 0x3e

    .line 277
    .line 278
    const-string v17, ","

    .line 279
    .line 280
    const/16 v18, 0x0

    .line 281
    .line 282
    const/16 v19, 0x0

    .line 283
    .line 284
    move-object/from16 v16, v7

    .line 285
    .line 286
    invoke-static/range {v16 .. v21}, Lkotlin/collections/CollectionsKt;->joinToString$default(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v7

    .line 290
    iget-boolean v8, v15, Lcom/xuannguyen/cmtoppo/core/VivoZaloAudioFixResult;->halReloadObserved:Z

    .line 291
    .line 292
    new-instance v10, Ljava/lang/StringBuilder;

    .line 293
    .line 294
    const-string v11, "VIVO_ZALO_AUDIO_AUTO_HOOK source="

    .line 295
    .line 296
    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 300
    .line 301
    .line 302
    const-string v11, " passed="

    .line 303
    .line 304
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 308
    .line 309
    .line 310
    const-string v5, " prod="

    .line 311
    .line 312
    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 313
    .line 314
    .line 315
    const-string v5, " ids="

    .line 316
    .line 317
    const-string v11, " reload="

    .line 318
    .line 319
    invoke-static {v10, v6, v5, v7, v11}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 323
    .line 324
    .line 325
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v5

    .line 329
    invoke-virtual {v2, v5}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    :cond_14b
    invoke-static {v0}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 333
    .line 334
    .line 335
    move-result-object v5

    .line 336
    if-eqz v5, :cond_17e

    .line 337
    .line 338
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/ErrorReport;->files:Ljava/util/List;

    .line 339
    .line 340
    invoke-virtual {v5}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v5

    .line 344
    if-nez v5, :cond_15a

    .line 345
    .line 346
    goto :goto_15b

    .line 347
    :cond_15a
    move-object v3, v5

    .line 348
    :goto_15b
    invoke-static {v3}, Lcom/xuannguyen/cmtoppo/core/ErrorReport;->redact$app(Ljava/lang/String;)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v3

    .line 352
    const/16 v5, 0xc8

    .line 353
    .line 354
    invoke-static {v5, v3}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v3

    .line 358
    new-instance v5, Ljava/lang/StringBuilder;

    .line 359
    .line 360
    const-string v6, "VIVO_ZALO_AUDIO_AUTO_HOOK_SKIPPED source="

    .line 361
    .line 362
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 366
    .line 367
    .line 368
    const-string v1, " "

    .line 369
    .line 370
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 371
    .line 372
    .line 373
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 374
    .line 375
    .line 376
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v1

    .line 380
    invoke-virtual {v2, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V

    .line 381
    .line 382
    .line 383
    :cond_17e
    if-eqz v4, :cond_181

    .line 384
    .line 385
    goto :goto_182

    .line 386
    :cond_181
    move-object v9, v0

    .line 387
    :goto_182
    check-cast v9, Lcom/xuannguyen/cmtoppo/core/VivoZaloAudioFixResult;

    .line 388
    .line 389
    :cond_184
    :goto_184
    return-void
.end method

.method public observeLiveEngineProgress(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 7

    .line 1
    instance-of v0, p1, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1$observeLiveEngineProgress$1;

    .line 2
    .line 3
    if-eqz v0, :cond_13

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1$observeLiveEngineProgress$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1$observeLiveEngineProgress$1;->label:I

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
    iput v1, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1$observeLiveEngineProgress$1;->label:I

    .line 18
    .line 19
    goto :goto_18

    .line 20
    :cond_13
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1$observeLiveEngineProgress$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1$observeLiveEngineProgress$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 23
    .line 24
    .line 25
    :goto_18
    iget-object p1, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1$observeLiveEngineProgress$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 28
    .line 29
    iget v2, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1$observeLiveEngineProgress$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v2, :cond_30

    .line 34
    .line 35
    if-ne v2, v3, :cond_2a

    .line 36
    .line 37
    :try_start_24
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_27
    .catchall {:try_start_24 .. :try_end_27} :catchall_28

    .line 38
    .line 39
    .line 40
    goto :goto_42

    .line 41
    :catchall_28
    move-exception p0

    .line 42
    goto :goto_4e

    .line 43
    :cond_2a
    const-string p0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    .line 45
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    return-object v4

    .line 49
    :cond_30
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 53
    .line 54
    :try_start_35
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel;->broker:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 55
    .line 56
    iput v3, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1$observeLiveEngineProgress$1;->label:I

    .line 57
    .line 58
    sget-object p1, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->workerSeq:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 59
    .line 60
    invoke-virtual {p0, v4, v0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->connect(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-ne p1, v1, :cond_42

    .line 65
    .line 66
    return-object v1

    .line 67
    :cond_42
    :goto_42
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 68
    .line 69
    invoke-interface {p1}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->observeEngineProgress()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    new-instance p1, Lorg/json/JSONObject;

    .line 74
    .line 75
    invoke-direct {p1, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_4d
    .catchall {:try_start_35 .. :try_end_4d} :catchall_28

    .line 76
    .line 77
    .line 78
    goto :goto_52

    .line 79
    :goto_4e
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    :goto_52
    instance-of p0, p1, Lkotlin/Result$Failure;

    .line 84
    .line 85
    if-eqz p0, :cond_57

    .line 86
    .line 87
    goto :goto_58

    .line 88
    :cond_57
    move-object v4, p1

    .line 89
    :goto_58
    return-object v4
.end method

.method public onLog(Ljava/lang/String;)V
    .registers 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onPhaseProgress(Lcom/xuannguyen/cmtoppo/core/FlashPhaseProgress;)V
    .registers 5

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/xuannguyen/cmtoppo/core/FlashPhaseProgress;->key:Lcom/xuannguyen/cmtoppo/core/FlashPhaseKey;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    packed-switch v0, :pswitch_data_136

    .line 11
    .line 12
    .line 13
    invoke-static {}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m$1()V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :pswitch_10
    const v0, 0x7f0b0b19

    .line 18
    .line 19
    .line 20
    new-array v1, v1, [Ljava/lang/Object;

    .line 21
    .line 22
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    goto/16 :goto_122

    .line 27
    .line 28
    :pswitch_1b
    const v0, 0x7f0b0b16

    .line 29
    .line 30
    .line 31
    new-array v1, v1, [Ljava/lang/Object;

    .line 32
    .line 33
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    goto/16 :goto_122

    .line 38
    .line 39
    :pswitch_26
    const v0, 0x7f0b0b1a

    .line 40
    .line 41
    .line 42
    new-array v1, v1, [Ljava/lang/Object;

    .line 43
    .line 44
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    goto/16 :goto_122

    .line 49
    .line 50
    :pswitch_31
    const v0, 0x7f0b0b17

    .line 51
    .line 52
    .line 53
    new-array v1, v1, [Ljava/lang/Object;

    .line 54
    .line 55
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    goto/16 :goto_122

    .line 60
    .line 61
    :pswitch_3c
    const v0, 0x7f0b0b18

    .line 62
    .line 63
    .line 64
    new-array v1, v1, [Ljava/lang/Object;

    .line 65
    .line 66
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    goto/16 :goto_122

    .line 71
    .line 72
    :pswitch_47
    const v0, 0x7f0b0b0e

    .line 73
    .line 74
    .line 75
    new-array v1, v1, [Ljava/lang/Object;

    .line 76
    .line 77
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    goto/16 :goto_122

    .line 82
    .line 83
    :pswitch_52
    const v0, 0x7f0b0b0d

    .line 84
    .line 85
    .line 86
    new-array v1, v1, [Ljava/lang/Object;

    .line 87
    .line 88
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    goto/16 :goto_122

    .line 93
    .line 94
    :pswitch_5d
    const v0, 0x7f0b0b22

    .line 95
    .line 96
    .line 97
    new-array v1, v1, [Ljava/lang/Object;

    .line 98
    .line 99
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    goto/16 :goto_122

    .line 104
    .line 105
    :pswitch_68
    const v0, 0x7f0b0b23

    .line 106
    .line 107
    .line 108
    new-array v1, v1, [Ljava/lang/Object;

    .line 109
    .line 110
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    goto/16 :goto_122

    .line 115
    .line 116
    :pswitch_73
    const v0, 0x7f0b0b21

    .line 117
    .line 118
    .line 119
    new-array v1, v1, [Ljava/lang/Object;

    .line 120
    .line 121
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    goto/16 :goto_122

    .line 126
    .line 127
    :pswitch_7e
    const v0, 0x7f0b0b0b

    .line 128
    .line 129
    .line 130
    new-array v1, v1, [Ljava/lang/Object;

    .line 131
    .line 132
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    goto/16 :goto_122

    .line 137
    .line 138
    :pswitch_89
    const v0, 0x7f0b0b0c

    .line 139
    .line 140
    .line 141
    new-array v1, v1, [Ljava/lang/Object;

    .line 142
    .line 143
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    goto/16 :goto_122

    .line 148
    .line 149
    :pswitch_94
    const v0, 0x7f0b0b09

    .line 150
    .line 151
    .line 152
    new-array v1, v1, [Ljava/lang/Object;

    .line 153
    .line 154
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    goto/16 :goto_122

    .line 159
    .line 160
    :pswitch_9f
    const v0, 0x7f0b0b0a

    .line 161
    .line 162
    .line 163
    new-array v1, v1, [Ljava/lang/Object;

    .line 164
    .line 165
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    goto/16 :goto_122

    .line 170
    .line 171
    :pswitch_aa
    const v0, 0x7f0b0b14

    .line 172
    .line 173
    .line 174
    new-array v1, v1, [Ljava/lang/Object;

    .line 175
    .line 176
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    goto/16 :goto_122

    .line 181
    .line 182
    :pswitch_b5
    const v0, 0x7f0b0b12

    .line 183
    .line 184
    .line 185
    new-array v1, v1, [Ljava/lang/Object;

    .line 186
    .line 187
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    goto :goto_122

    .line 192
    :pswitch_bf
    const v0, 0x7f0b0b13

    .line 193
    .line 194
    .line 195
    new-array v1, v1, [Ljava/lang/Object;

    .line 196
    .line 197
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    goto :goto_122

    .line 202
    :pswitch_c9
    const v0, 0x7f0b0b1e

    .line 203
    .line 204
    .line 205
    new-array v1, v1, [Ljava/lang/Object;

    .line 206
    .line 207
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    goto :goto_122

    .line 212
    :pswitch_d3
    const v0, 0x7f0b0b1f

    .line 213
    .line 214
    .line 215
    new-array v1, v1, [Ljava/lang/Object;

    .line 216
    .line 217
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    goto :goto_122

    .line 222
    :pswitch_dd
    const v0, 0x7f0b0b1d

    .line 223
    .line 224
    .line 225
    new-array v1, v1, [Ljava/lang/Object;

    .line 226
    .line 227
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    goto :goto_122

    .line 232
    :pswitch_e7
    const v0, 0x7f0b0b1b

    .line 233
    .line 234
    .line 235
    new-array v1, v1, [Ljava/lang/Object;

    .line 236
    .line 237
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    goto :goto_122

    .line 242
    :pswitch_f1
    const v0, 0x7f0b0b1c

    .line 243
    .line 244
    .line 245
    new-array v1, v1, [Ljava/lang/Object;

    .line 246
    .line 247
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    goto :goto_122

    .line 252
    :pswitch_fb
    const v0, 0x7f0b0b15

    .line 253
    .line 254
    .line 255
    new-array v1, v1, [Ljava/lang/Object;

    .line 256
    .line 257
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    goto :goto_122

    .line 262
    :pswitch_105
    const v0, 0x7f0b0b0f

    .line 263
    .line 264
    .line 265
    new-array v1, v1, [Ljava/lang/Object;

    .line 266
    .line 267
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    goto :goto_122

    .line 272
    :pswitch_10f
    const v0, 0x7f0b0688

    .line 273
    .line 274
    .line 275
    new-array v1, v1, [Ljava/lang/Object;

    .line 276
    .line 277
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    goto :goto_122

    .line 282
    :pswitch_119
    const v0, 0x7f0b066c

    .line 283
    .line 284
    .line 285
    new-array v1, v1, [Ljava/lang/Object;

    .line 286
    .line 287
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    :goto_122
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda2;

    .line 292
    .line 293
    const/16 v2, 0xb

    .line 294
    .line 295
    invoke-direct {v1, v2}, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda2;-><init>(B)V

    .line 296
    .line 297
    .line 298
    iput-object p0, v1, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda2;->f$0:Ljava/lang/Object;

    .line 299
    .line 300
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda2;->f$1:Ljava/lang/Object;

    .line 301
    .line 302
    iput-object p1, v1, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda2;->f$2:Ljava/lang/Object;

    .line 303
    .line 304
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 305
    .line 306
    .line 307
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->postMain(Lkotlin/jvm/functions/Function0;)V

    .line 308
    .line 309
    .line 310
    return-void

    .line 311
    :pswitch_data_136
    .packed-switch 0x0
        :pswitch_119
        :pswitch_10f
        :pswitch_105
        :pswitch_fb
        :pswitch_f1
        :pswitch_e7
        :pswitch_dd
        :pswitch_d3
        :pswitch_c9
        :pswitch_bf
        :pswitch_b5
        :pswitch_aa
        :pswitch_9f
        :pswitch_94
        :pswitch_89
        :pswitch_7e
        :pswitch_73
        :pswitch_68
        :pswitch_5d
        :pswitch_52
        :pswitch_47
        :pswitch_3c
        :pswitch_31
        :pswitch_26
        :pswitch_1b
        :pswitch_10
    .end packed-switch
.end method

.method public onVivoRfAiStateChanged(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V
    .registers 4

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 2
    .line 3
    new-instance v0, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda6;

    .line 4
    .line 5
    const/16 v1, 0x16

    .line 6
    .line 7
    invoke-direct {v0, v1}, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda6;-><init>(B)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda6;->f$0:Ljava/lang/Object;

    .line 11
    .line 12
    iput-object p0, v0, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda6;->f$1:Ljava/lang/Object;

    .line 13
    .line 14
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->postMain(Lkotlin/jvm/functions/Function0;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onVivoRfLiveLog(Ljava/lang/String;)V
    .registers 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->appendVivoRfLiveLog(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onVivoRfLiveLogReset()V
    .registers 3

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iput-wide v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel;->vivoRfRunStartedAtMs:J

    .line 8
    .line 9
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel;->pendingVivoRfUserCommand:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel;->vivoRfFollowUpTask:Lkotlinx/coroutines/StandaloneCoroutine;

    .line 16
    .line 17
    if-eqz v0, :cond_15

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lkotlinx/coroutines/JobSupport;->cancel(Ljava/util/concurrent/CancellationException;)V

    .line 20
    .line 21
    .line 22
    :cond_15
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;

    .line 23
    .line 24
    const/16 v1, 0xf

    .line 25
    .line 26
    invoke-direct {v0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;-><init>(B)V

    .line 27
    .line 28
    .line 29
    iput-object p0, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;->f$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 30
    .line 31
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->postMain(Lkotlin/jvm/functions/Function0;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public onVivoRfVerifiedProfilesFetched(Lcom/xuannguyen/cmtoppo/core/VivoVerifiedBomsBundle;)V
    .registers 4

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 2
    .line 3
    iput-object p1, v0, Lcom/xuannguyen/cmtoppo/MainViewModel;->cachedVerifiedBoms:Lcom/xuannguyen/cmtoppo/core/VivoVerifiedBomsBundle;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 6
    .line 7
    new-instance v0, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda6;

    .line 8
    .line 9
    const/16 v1, 0x15

    .line 10
    .line 11
    invoke-direct {v0, v1}, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda6;-><init>(B)V

    .line 12
    .line 13
    .line 14
    iput-object p0, v0, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda6;->f$0:Ljava/lang/Object;

    .line 15
    .line 16
    iput-object p1, v0, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda6;->f$1:Ljava/lang/Object;

    .line 17
    .line 18
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->postMain(Lkotlin/jvm/functions/Function0;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public requireNoPendingStagedSessions(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 9

    .line 1
    instance-of v0, p1, Lcom/xuannguyen/cmtoppo/MainViewModel$createFlashLaunchCoordinator$1$requireNoPendingStagedSessions$1;

    .line 2
    .line 3
    if-eqz v0, :cond_13

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/xuannguyen/cmtoppo/MainViewModel$createFlashLaunchCoordinator$1$requireNoPendingStagedSessions$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$createFlashLaunchCoordinator$1$requireNoPendingStagedSessions$1;->label:I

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
    iput v1, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$createFlashLaunchCoordinator$1$requireNoPendingStagedSessions$1;->label:I

    .line 18
    .line 19
    goto :goto_18

    .line 20
    :cond_13
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainViewModel$createFlashLaunchCoordinator$1$requireNoPendingStagedSessions$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel$createFlashLaunchCoordinator$1$requireNoPendingStagedSessions$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 23
    .line 24
    .line 25
    :goto_18
    iget-object p1, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$createFlashLaunchCoordinator$1$requireNoPendingStagedSessions$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 28
    .line 29
    iget v2, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$createFlashLaunchCoordinator$1$requireNoPendingStagedSessions$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    sget-object v4, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 33
    .line 34
    const/4 v5, 0x2

    .line 35
    const/4 v6, 0x1

    .line 36
    if-eqz v2, :cond_37

    .line 37
    .line 38
    if-eq v2, v6, :cond_33

    .line 39
    .line 40
    if-ne v2, v5, :cond_2d

    .line 41
    .line 42
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_5e

    .line 46
    :cond_2d
    const-string p0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return-object v3

    .line 52
    :cond_33
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    return-object v4

    .line 56
    :cond_37
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 60
    .line 61
    iget-boolean p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel;->ue:Z

    .line 62
    .line 63
    if-eqz p1, :cond_51

    .line 64
    .line 65
    new-instance p1, Lcom/xuannguyen/cmtoppo/UiTextKt$$ExternalSyntheticLambda0;

    .line 66
    .line 67
    const/16 v2, 0x8

    .line 68
    .line 69
    invoke-direct {p1, v2}, Lcom/xuannguyen/cmtoppo/UiTextKt$$ExternalSyntheticLambda0;-><init>(B)V

    .line 70
    .line 71
    .line 72
    iput v6, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$createFlashLaunchCoordinator$1$requireNoPendingStagedSessions$1;->label:I

    .line 73
    .line 74
    invoke-virtual {p0, p1, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->withWritableShellBridge(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    if-ne p0, v1, :cond_50

    .line 79
    .line 80
    goto :goto_5d

    .line 81
    :cond_50
    return-object v4

    .line 82
    :cond_51
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel;->broker:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 83
    .line 84
    iput v5, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$createFlashLaunchCoordinator$1$requireNoPendingStagedSessions$1;->label:I

    .line 85
    .line 86
    sget-object p1, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->workerSeq:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 87
    .line 88
    invoke-virtual {p0, v3, v0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->connect(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    if-ne p1, v1, :cond_5e

    .line 93
    .line 94
    :goto_5d
    return-object v1

    .line 95
    :cond_5e
    :goto_5e
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 96
    .line 97
    invoke-interface {p1}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->requireNoPendingStagedSessions()V

    .line 98
    .line 99
    .line 100
    return-object v4
.end method

.method public runInPlaceAutoGnssQuickFix(Lcom/xuannguyen/cmtoppo/core/IShellBridge;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/VivoGnssQuickFixResult;
    .registers 12

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 5
    .line 6
    :try_start_5
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel;->uiPrefs:Landroid/content/SharedPreferences;

    .line 7
    .line 8
    const-string v1, "vivo_gnss_isolate_car_gps"

    .line 9
    .line 10
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel;->vivoGnssIsolateCarGps$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 11
    .line 12
    invoke-virtual {v2}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->getValue()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 23
    .line 24
    .line 25
    move-result v0
    :try_end_19
    .catchall {:try_start_5 .. :try_end_19} :catchall_39

    .line 26
    const/4 v1, 0x0

    .line 27
    :try_start_1a
    invoke-interface {p1, v1, v0}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->runVivoGnssQuickFixV3(ZZ)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0
    :try_end_1e
    .catchall {:try_start_1a .. :try_end_1e} :catchall_1f

    .line 31
    goto :goto_24

    .line 32
    :catchall_1f
    move-exception v0

    .line 33
    :try_start_20
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    :goto_24
    invoke-static {v0}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    if-nez v2, :cond_2b

    .line 42
    .line 43
    goto :goto_2f

    .line 44
    :cond_2b
    invoke-interface {p1, v1}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->runVivoGnssQuickFixEx(Z)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    :goto_2f
    check-cast v0, Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    invoke-static {v0}, Lkotlin/ResultKt;->fromJson(Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/VivoGnssQuickFixResult;

    .line 54
    .line 55
    .line 56
    move-result-object p1
    :try_end_38
    .catchall {:try_start_20 .. :try_end_38} :catchall_39

    .line 57
    goto :goto_3f

    .line 58
    :catchall_39
    move-exception v0

    .line 59
    move-object p1, v0

    .line 60
    invoke-static {p1}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    :goto_3f
    instance-of v0, p1, Lkotlin/Result$Failure;

    .line 65
    .line 66
    if-nez v0, :cond_ad

    .line 67
    .line 68
    move-object v1, p1

    .line 69
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/VivoGnssQuickFixResult;

    .line 70
    .line 71
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel;->app:Landroid/app/Application;

    .line 72
    .line 73
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/DeviceKt;->probeVivoGnssTier1LiveReady(Landroid/content/Context;)Ljava/lang/Boolean;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getInfo()Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/DeviceInfo;->vivoGnssTier1LiveReady:Ljava/lang/Boolean;

    .line 82
    .line 83
    invoke-static {v5, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    if-nez v2, :cond_68

    .line 88
    .line 89
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getInfo()Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    const/4 v7, -0x1

    .line 94
    const/16 v8, 0xeff

    .line 95
    .line 96
    const/4 v4, 0x0

    .line 97
    const/4 v6, 0x0

    .line 98
    invoke-static/range {v3 .. v8}, Lcom/xuannguyen/cmtoppo/DeviceInfo;->copy$default(Lcom/xuannguyen/cmtoppo/DeviceInfo;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;II)Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-virtual {p0, v2}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setInfo(Lcom/xuannguyen/cmtoppo/DeviceInfo;)V

    .line 103
    .line 104
    .line 105
    :cond_68
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getInfo()Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/DeviceInfo;->version:Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {p0, v1, v2}, Lcom/xuannguyen/cmtoppo/MainViewModel;->persistVivoGnssQuickFixResult(Lcom/xuannguyen/cmtoppo/core/VivoGnssQuickFixResult;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/VivoGnssQuickFixResult;->getAllPassed()Z

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    iget-object v3, v1, Lcom/xuannguyen/cmtoppo/core/VivoGnssQuickFixResult;->suplHost:Ljava/lang/String;

    .line 119
    .line 120
    iget-object v4, v1, Lcom/xuannguyen/cmtoppo/core/VivoGnssQuickFixResult;->suplPort:Ljava/lang/String;

    .line 121
    .line 122
    iget-object v5, v1, Lcom/xuannguyen/cmtoppo/core/VivoGnssQuickFixResult;->carrierLocationState:Ljava/lang/String;

    .line 123
    .line 124
    iget-boolean v1, v1, Lcom/xuannguyen/cmtoppo/core/VivoGnssQuickFixResult;->satelliteL1CutSuspected:Z

    .line 125
    .line 126
    new-instance v6, Ljava/lang/StringBuilder;

    .line 127
    .line 128
    const-string v7, "VIVO_GNSS_QUICKFIX auto=true source="

    .line 129
    .line 130
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v6, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string v7, " passed="

    .line 137
    .line 138
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    const-string v2, " supl="

    .line 145
    .line 146
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    const-string v2, ":"

    .line 150
    .line 151
    const-string v7, " nfw="

    .line 152
    .line 153
    invoke-static {v6, v3, v2, v4, v7}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    const-string v2, " satL1Cut="

    .line 160
    .line 161
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    :cond_ad
    invoke-static {p1}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    if-eqz v1, :cond_e0

    .line 179
    .line 180
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/ErrorReport;->files:Ljava/util/List;

    .line 181
    .line 182
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    if-nez v1, :cond_bd

    .line 187
    .line 188
    const-string v1, ""

    .line 189
    .line 190
    :cond_bd
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/ErrorReport;->redact$app(Ljava/lang/String;)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    const/16 v2, 0xc8

    .line 195
    .line 196
    invoke-static {v2, v1}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    new-instance v2, Ljava/lang/StringBuilder;

    .line 201
    .line 202
    const-string v3, "VIVO_GNSS_QUICKFIX_ERROR auto=true source="

    .line 203
    .line 204
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    const-string p2, " "

    .line 211
    .line 212
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object p2

    .line 222
    invoke-virtual {p0, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    :cond_e0
    if-eqz v0, :cond_e3

    .line 226
    .line 227
    const/4 p1, 0x0

    .line 228
    :cond_e3
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/VivoGnssQuickFixResult;

    .line 229
    .line 230
    return-object p1
.end method

.method public waitOrderChange(Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 15

    .line 1
    instance-of v0, p4, Lcom/xuannguyen/cmtoppo/MainViewModel$paymentOrderMonitor$2$1$waitOrderChange$1;

    .line 2
    .line 3
    if-eqz v0, :cond_13

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lcom/xuannguyen/cmtoppo/MainViewModel$paymentOrderMonitor$2$1$waitOrderChange$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$paymentOrderMonitor$2$1$waitOrderChange$1;->label:I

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
    iput v1, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$paymentOrderMonitor$2$1$waitOrderChange$1;->label:I

    .line 18
    .line 19
    goto :goto_18

    .line 20
    :cond_13
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainViewModel$paymentOrderMonitor$2$1$waitOrderChange$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Lcom/xuannguyen/cmtoppo/MainViewModel$paymentOrderMonitor$2$1$waitOrderChange$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 23
    .line 24
    .line 25
    :goto_18
    iget-object p4, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$paymentOrderMonitor$2$1$waitOrderChange$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 28
    .line 29
    iget v2, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$paymentOrderMonitor$2$1$waitOrderChange$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2e

    .line 33
    .line 34
    if-ne v2, v3, :cond_27

    .line 35
    .line 36
    invoke-static {p4}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_49

    .line 40
    :cond_27
    const-string p0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 41
    .line 42
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const/4 p0, 0x0

    .line 46
    return-object p0

    .line 47
    :cond_2e
    invoke-static {p4}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    sget-object p4, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 51
    .line 52
    sget-object p4, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 53
    .line 54
    new-instance v4, Lcom/xuannguyen/cmtoppo/MainViewModel$paymentOrderMonitor$2$1$res$1;

    .line 55
    .line 56
    iget-object v5, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 57
    .line 58
    const/4 v9, 0x0

    .line 59
    move-object v6, p1

    .line 60
    move-object v7, p2

    .line 61
    move v8, p3

    .line 62
    invoke-direct/range {v4 .. v9}, Lcom/xuannguyen/cmtoppo/MainViewModel$paymentOrderMonitor$2$1$res$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)V

    .line 63
    .line 64
    .line 65
    iput v3, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$paymentOrderMonitor$2$1$waitOrderChange$1;->label:I

    .line 66
    .line 67
    invoke-static {p4, v4, v0}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p4

    .line 71
    if-ne p4, v1, :cond_49

    .line 72
    .line 73
    return-object v1

    .line 74
    :cond_49
    :goto_49
    check-cast p4, Lkotlin/Pair;

    .line 75
    .line 76
    if-nez p4, :cond_53

    .line 77
    .line 78
    new-instance p0, Lcom/xuannguyen/cmtoppo/core/OrderWakeupResult$Failed;

    .line 79
    .line 80
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 81
    .line 82
    .line 83
    return-object p0

    .line 84
    :cond_53
    new-instance p0, Lcom/xuannguyen/cmtoppo/core/OrderWakeupResult$Ok;

    .line 85
    .line 86
    iget-object p1, p4, Lkotlin/Pair;->first:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast p1, Ljava/lang/String;

    .line 89
    .line 90
    iget-object p2, p4, Lkotlin/Pair;->second:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast p2, Ljava/lang/Boolean;

    .line 93
    .line 94
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 95
    .line 96
    .line 97
    move-result p2

    .line 98
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    .line 100
    .line 101
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 102
    .line 103
    .line 104
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/OrderWakeupResult$Ok;->etag:Ljava/lang/String;

    .line 105
    .line 106
    iput-boolean p2, p0, Lcom/xuannguyen/cmtoppo/core/OrderWakeupResult$Ok;->changed:Z

    .line 107
    .line 108
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 109
    .line 110
    .line 111
    return-object p0
.end method
