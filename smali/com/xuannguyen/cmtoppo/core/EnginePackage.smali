###### Class com.xuannguyen.cmtoppo.core.EnginePackage (com.xuannguyen.cmtoppo.core.EnginePackage)
.class public final Lcom/xuannguyen/cmtoppo/core/EnginePackage;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public final approval:Ljava/lang/String;

.field public final archive:Lcom/xuannguyen/cmtoppo/download/RomSource;

.field public final cachedGateTarget$delegate:Lkotlin/SynchronizedLazyImpl;

.field public final deliveryFormat:Ljava/lang/String;

.field public final familyPackage:Z

.field public final files:Lorg/json/JSONObject;

.field public final json:Lorg/json/JSONObject;

.field public final lite:Z

.field public final liteProtectedPartitions:Ljava/util/Set;

.field public final projects:Ljava/util/List;

.field public final selector:Lorg/json/JSONObject;

.field public final signedFiles:Lorg/json/JSONObject;

.field public final sourceFamilies:Ljava/util/List;

.field public final unpackedBytes:J

.field public final vivoPackage:Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;


# direct methods
.method public synthetic constructor <init>(Lorg/json/JSONObject;)V
    .registers 3

    const/4 v0, 0x0

    .line 2279
    invoke-direct {p0, p1, v0}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;-><init>(Lorg/json/JSONObject;Z)V

    return-void
.end method

.method public constructor <init>(Lorg/json/JSONObject;Z)V
    .registers 35

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->json:Lorg/json/JSONObject;

    .line 11
    .line 12
    iput-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->lite:Z

    .line 13
    .line 14
    const-string v3, "archive"

    .line 15
    .line 16
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-static {v3}, Lkotlin/UnsignedKt;->fromJson(Lorg/json/JSONObject;)Lcom/xuannguyen/cmtoppo/download/RomSource;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    iput-object v3, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->archive:Lcom/xuannguyen/cmtoppo/download/RomSource;

    .line 28
    .line 29
    const-string v3, "selector"

    .line 30
    .line 31
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    iput-object v3, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 36
    .line 37
    const-string v3, "approvalSha256"

    .line 38
    .line 39
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    iput-object v3, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->approval:Ljava/lang/String;

    .line 44
    .line 45
    const-string v3, "files"

    .line 46
    .line 47
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    iput-object v3, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->files:Lorg/json/JSONObject;

    .line 52
    .line 53
    if-eqz v2, :cond_3c

    .line 54
    .line 55
    new-instance v3, Lorg/json/JSONObject;

    .line 56
    .line 57
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 58
    .line 59
    .line 60
    goto :goto_45

    .line 61
    :cond_3c
    const-string v3, "signedFiles"

    .line 62
    .line 63
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    :goto_45
    iput-object v3, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->signedFiles:Lorg/json/JSONObject;

    .line 71
    .line 72
    const-string v3, "deliveryFormat"

    .line 73
    .line 74
    const-string v4, "extracted_payload"

    .line 75
    .line 76
    invoke-virtual {v1, v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    invoke-static {v5}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    if-eqz v6, :cond_56

    .line 85
    .line 86
    goto :goto_57

    .line 87
    :cond_56
    move-object v4, v5

    .line 88
    :goto_57
    iput-object v4, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->deliveryFormat:Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->isRawZip()Z

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    const-string v5, "vivoPackage"

    .line 95
    .line 96
    if-eqz v4, :cond_6d

    .line 97
    .line 98
    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    invoke-static {v4}, Lkotlin/TuplesKt;->fromJson(Lorg/json/JSONObject;)Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    goto :goto_6e

    .line 110
    :cond_6d
    const/4 v4, 0x0

    .line 111
    :goto_6e
    iput-object v4, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->vivoPackage:Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;

    .line 112
    .line 113
    const-string v4, "protectedPartitions"

    .line 114
    .line 115
    sget-object v7, Lkotlin/collections/EmptySet;->INSTANCE:Lkotlin/collections/EmptySet;

    .line 116
    .line 117
    const/4 v8, 0x0

    .line 118
    if-nez v2, :cond_78

    .line 119
    .line 120
    goto :goto_a7

    .line 121
    :cond_78
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    if-eqz v1, :cond_a2

    .line 126
    .line 127
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    .line 128
    .line 129
    .line 130
    move-result v2

    .line 131
    invoke-static {v8, v2}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    new-instance v9, Ljava/util/LinkedHashSet;

    .line 136
    .line 137
    invoke-direct {v9}, Ljava/util/LinkedHashSet;-><init>()V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v2}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    :goto_8f
    move-object v10, v2

    .line 145
    check-cast v10, Lkotlin/ranges/IntProgressionIterator;

    .line 146
    .line 147
    iget-boolean v11, v10, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 148
    .line 149
    if-eqz v11, :cond_a3

    .line 150
    .line 151
    invoke-virtual {v10}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    .line 152
    .line 153
    .line 154
    move-result v10

    .line 155
    invoke-virtual {v1, v10}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v10

    .line 159
    invoke-interface {v9, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    goto :goto_8f

    .line 163
    :cond_a2
    const/4 v9, 0x0

    .line 164
    :cond_a3
    if-nez v9, :cond_a6

    .line 165
    .line 166
    goto :goto_a7

    .line 167
    :cond_a6
    move-object v7, v9

    .line 168
    :goto_a7
    iput-object v7, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->liteProtectedPartitions:Ljava/util/Set;

    .line 169
    .line 170
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 171
    .line 172
    const-string v2, "schema"

    .line 173
    .line 174
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    const/4 v7, 0x2

    .line 179
    const/4 v9, 0x1

    .line 180
    if-ne v1, v7, :cond_b7

    .line 181
    .line 182
    move v1, v9

    .line 183
    goto :goto_b8

    .line 184
    :cond_b7
    move v1, v8

    .line 185
    :goto_b8
    iput-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->familyPackage:Z

    .line 186
    .line 187
    sget-object v10, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 188
    .line 189
    const-string v11, "engine_package_selector"

    .line 190
    .line 191
    if-nez v1, :cond_c5

    .line 192
    .line 193
    move-object v1, v10

    .line 194
    :goto_c1
    const/16 v16, 0x0

    .line 195
    .line 196
    goto/16 :goto_134

    .line 197
    .line 198
    :cond_c5
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 199
    .line 200
    const-string v12, "sourceFamily"

    .line 201
    .line 202
    invoke-virtual {v1, v12}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->isRawZip()Z

    .line 207
    .line 208
    .line 209
    move-result v12

    .line 210
    if-eqz v12, :cond_d6

    .line 211
    .line 212
    const/16 v12, 0x20

    .line 213
    .line 214
    goto :goto_d8

    .line 215
    :cond_d6
    const/16 v12, 0x10

    .line 216
    .line 217
    :goto_d8
    instance-of v13, v1, Ljava/lang/String;

    .line 218
    .line 219
    if-eqz v13, :cond_e1

    .line 220
    .line 221
    invoke-static {v1}, Lkotlin/UnsignedKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    goto :goto_c1

    .line 226
    :cond_e1
    instance-of v13, v1, Lorg/json/JSONArray;

    .line 227
    .line 228
    if-eqz v13, :cond_8de

    .line 229
    .line 230
    check-cast v1, Lorg/json/JSONArray;

    .line 231
    .line 232
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    .line 233
    .line 234
    .line 235
    move-result v13

    .line 236
    invoke-static {v8, v13}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 237
    .line 238
    .line 239
    move-result-object v13

    .line 240
    new-instance v14, Ljava/util/ArrayList;

    .line 241
    .line 242
    invoke-static {v13}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 243
    .line 244
    .line 245
    move-result v15

    .line 246
    invoke-direct {v14, v15}, Ljava/util/ArrayList;-><init>(I)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {v13}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 250
    .line 251
    .line 252
    move-result-object v13

    .line 253
    :goto_fc
    move-object v15, v13

    .line 254
    check-cast v15, Lkotlin/ranges/IntProgressionIterator;

    .line 255
    .line 256
    const/16 v16, 0x0

    .line 257
    .line 258
    iget-boolean v6, v15, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 259
    .line 260
    if-eqz v6, :cond_11d

    .line 261
    .line 262
    invoke-virtual {v15}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    .line 263
    .line 264
    .line 265
    move-result v6

    .line 266
    invoke-virtual {v1, v6}, Lorg/json/JSONArray;->get(I)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v15

    .line 270
    instance-of v15, v15, Ljava/lang/String;

    .line 271
    .line 272
    if-eqz v15, :cond_119

    .line 273
    .line 274
    invoke-virtual {v1, v6}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v6

    .line 278
    invoke-virtual {v14, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    goto :goto_fc

    .line 282
    :cond_119
    invoke-static {v11}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    throw v16

    .line 286
    :cond_11d
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 287
    .line 288
    .line 289
    move-result v1

    .line 290
    if-gt v9, v1, :cond_8d8

    .line 291
    .line 292
    if-gt v1, v12, :cond_8d8

    .line 293
    .line 294
    invoke-static {v14}, Lkotlin/collections/CollectionsKt;->distinct(Ljava/lang/Iterable;)Ljava/util/List;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->sorted(Ljava/lang/Iterable;)Ljava/util/List;

    .line 299
    .line 300
    .line 301
    move-result-object v1

    .line 302
    invoke-virtual {v14, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    move-result v1

    .line 306
    if-eqz v1, :cond_8d8

    .line 307
    .line 308
    move-object v1, v14

    .line 309
    :goto_134
    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->sourceFamilies:Ljava/util/List;

    .line 310
    .line 311
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->familyPackage:Z

    .line 312
    .line 313
    if-nez v1, :cond_13b

    .line 314
    .line 315
    goto :goto_19f

    .line 316
    :cond_13b
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 317
    .line 318
    const-string v6, "project"

    .line 319
    .line 320
    invoke-virtual {v1, v6}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v1

    .line 324
    instance-of v6, v1, Ljava/lang/String;

    .line 325
    .line 326
    if-eqz v6, :cond_14d

    .line 327
    .line 328
    invoke-static {v1}, Lkotlin/UnsignedKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    .line 329
    .line 330
    .line 331
    move-result-object v1

    .line 332
    move-object v10, v1

    .line 333
    goto :goto_19f

    .line 334
    :cond_14d
    instance-of v6, v1, Lorg/json/JSONArray;

    .line 335
    .line 336
    if-eqz v6, :cond_8d2

    .line 337
    .line 338
    check-cast v1, Lorg/json/JSONArray;

    .line 339
    .line 340
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    .line 341
    .line 342
    .line 343
    move-result v6

    .line 344
    invoke-static {v8, v6}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 345
    .line 346
    .line 347
    move-result-object v6

    .line 348
    new-instance v10, Ljava/util/ArrayList;

    .line 349
    .line 350
    invoke-static {v6}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 351
    .line 352
    .line 353
    move-result v12

    .line 354
    invoke-direct {v10, v12}, Ljava/util/ArrayList;-><init>(I)V

    .line 355
    .line 356
    .line 357
    invoke-virtual {v6}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 358
    .line 359
    .line 360
    move-result-object v6

    .line 361
    :goto_168
    move-object v12, v6

    .line 362
    check-cast v12, Lkotlin/ranges/IntProgressionIterator;

    .line 363
    .line 364
    iget-boolean v13, v12, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 365
    .line 366
    if-eqz v13, :cond_187

    .line 367
    .line 368
    invoke-virtual {v12}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    .line 369
    .line 370
    .line 371
    move-result v12

    .line 372
    invoke-virtual {v1, v12}, Lorg/json/JSONArray;->get(I)Ljava/lang/Object;

    .line 373
    .line 374
    .line 375
    move-result-object v13

    .line 376
    instance-of v13, v13, Ljava/lang/String;

    .line 377
    .line 378
    if-eqz v13, :cond_183

    .line 379
    .line 380
    invoke-virtual {v1, v12}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v12

    .line 384
    invoke-virtual {v10, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 385
    .line 386
    .line 387
    goto :goto_168

    .line 388
    :cond_183
    invoke-static {v11}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 389
    .line 390
    .line 391
    throw v16

    .line 392
    :cond_187
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 393
    .line 394
    .line 395
    move-result v1

    .line 396
    if-gt v7, v1, :cond_8cc

    .line 397
    .line 398
    const/16 v6, 0x9

    .line 399
    .line 400
    if-ge v1, v6, :cond_8cc

    .line 401
    .line 402
    invoke-static {v10}, Lkotlin/collections/CollectionsKt;->distinct(Ljava/lang/Iterable;)Ljava/util/List;

    .line 403
    .line 404
    .line 405
    move-result-object v1

    .line 406
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->sorted(Ljava/lang/Iterable;)Ljava/util/List;

    .line 407
    .line 408
    .line 409
    move-result-object v1

    .line 410
    invoke-virtual {v10, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 411
    .line 412
    .line 413
    move-result v1

    .line 414
    if-eqz v1, :cond_8cc

    .line 415
    .line 416
    :goto_19f
    iput-object v10, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->projects:Ljava/util/List;

    .line 417
    .line 418
    new-instance v1, Landroidx/compose/material3/SheetState$$ExternalSyntheticLambda1;

    .line 419
    .line 420
    const/16 v6, 0x1d

    .line 421
    .line 422
    invoke-direct {v1, v6}, Landroidx/compose/material3/SheetState$$ExternalSyntheticLambda1;-><init>(B)V

    .line 423
    .line 424
    .line 425
    iput-object v0, v1, Landroidx/compose/material3/SheetState$$ExternalSyntheticLambda1;->f$0:Ljava/lang/Object;

    .line 426
    .line 427
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 428
    .line 429
    .line 430
    new-instance v6, Lkotlin/SynchronizedLazyImpl;

    .line 431
    .line 432
    invoke-direct {v6, v1}, Lkotlin/SynchronizedLazyImpl;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 433
    .line 434
    .line 435
    iput-object v6, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->cachedGateTarget$delegate:Lkotlin/SynchronizedLazyImpl;

    .line 436
    .line 437
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->json:Lorg/json/JSONObject;

    .line 438
    .line 439
    invoke-static {v1}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Lorg/json/JSONObject;)Ljava/util/Set;

    .line 440
    .line 441
    .line 442
    move-result-object v1

    .line 443
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->isRawZip()Z

    .line 444
    .line 445
    .line 446
    move-result v6

    .line 447
    if-eqz v6, :cond_1c3

    .line 448
    .line 449
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_RAW_ZIP_INPUTS:Ljava/util/Set;

    .line 450
    .line 451
    goto :goto_1c5

    .line 452
    :cond_1c3
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/SupportBundle;->engineInputs:Ljava/util/Set;

    .line 453
    .line 454
    :goto_1c5
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->isRawZip()Z

    .line 455
    .line 456
    .line 457
    move-result v10

    .line 458
    const-string v12, "payload.bin"

    .line 459
    .line 460
    if-eqz v10, :cond_1d0

    .line 461
    .line 462
    sget-object v10, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_RAW_ZIP_SIGNED_INPUTS:Ljava/util/Set;

    .line 463
    .line 464
    goto :goto_1dc

    .line 465
    :cond_1d0
    sget-object v10, Lcom/xuannguyen/cmtoppo/core/SupportBundle;->engineInputs:Ljava/util/Set;

    .line 466
    .line 467
    invoke-static {v12}, Lkotlin/TuplesKt;->setOf(Ljava/lang/Object;)Ljava/util/Set;

    .line 468
    .line 469
    .line 470
    move-result-object v13

    .line 471
    check-cast v13, Ljava/lang/Iterable;

    .line 472
    .line 473
    invoke-static {v10, v13}, Lkotlin/collections/SetsKt;->minus(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 474
    .line 475
    .line 476
    move-result-object v10

    .line 477
    :goto_1dc
    iget-boolean v13, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->lite:Z

    .line 478
    .line 479
    const-string v14, "Failed requirement."

    .line 480
    .line 481
    if-eqz v13, :cond_234

    .line 482
    .line 483
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->isRawZip()Z

    .line 484
    .line 485
    .line 486
    move-result v10

    .line 487
    iget-object v13, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->json:Lorg/json/JSONObject;

    .line 488
    .line 489
    if-eqz v10, :cond_215

    .line 490
    .line 491
    invoke-virtual {v13, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 492
    .line 493
    .line 494
    move-result v10

    .line 495
    if-ne v10, v9, :cond_211

    .line 496
    .line 497
    sget-object v10, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_LITE_BASE_KEYS:Ljava/util/Set;

    .line 498
    .line 499
    filled-new-array {v3, v5}, [Ljava/lang/String;

    .line 500
    .line 501
    .line 502
    move-result-object v3

    .line 503
    invoke-static {v3}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 504
    .line 505
    .line 506
    move-result-object v3

    .line 507
    check-cast v3, Ljava/lang/Iterable;

    .line 508
    .line 509
    invoke-static {v10, v3}, Lkotlin/collections/SetsKt;->plus(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    .line 510
    .line 511
    .line 512
    move-result-object v3

    .line 513
    invoke-interface {v1, v3}, Ljava/util/Set;->containsAll(Ljava/util/Collection;)Z

    .line 514
    .line 515
    .line 516
    move-result v3

    .line 517
    if-eqz v3, :cond_211

    .line 518
    .line 519
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_RAW_ZIP_LITE_ALLOWED_KEYS:Ljava/util/LinkedHashSet;

    .line 520
    .line 521
    check-cast v1, Ljava/util/Collection;

    .line 522
    .line 523
    invoke-interface {v3, v1}, Ljava/util/Set;->containsAll(Ljava/util/Collection;)Z

    .line 524
    .line 525
    .line 526
    move-result v1

    .line 527
    if-eqz v1, :cond_211

    .line 528
    .line 529
    goto :goto_274

    .line 530
    :cond_211
    invoke-static {v14}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 531
    .line 532
    .line 533
    throw v16

    .line 534
    :cond_215
    invoke-virtual {v13, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 535
    .line 536
    .line 537
    move-result v3

    .line 538
    if-ne v3, v9, :cond_230

    .line 539
    .line 540
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_LITE_BASE_KEYS:Ljava/util/Set;

    .line 541
    .line 542
    check-cast v3, Ljava/util/Collection;

    .line 543
    .line 544
    invoke-interface {v1, v3}, Ljava/util/Set;->containsAll(Ljava/util/Collection;)Z

    .line 545
    .line 546
    .line 547
    move-result v3

    .line 548
    if-eqz v3, :cond_230

    .line 549
    .line 550
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_LITE_ALLOWED_KEYS:Ljava/util/LinkedHashSet;

    .line 551
    .line 552
    check-cast v1, Ljava/util/Collection;

    .line 553
    .line 554
    invoke-interface {v3, v1}, Ljava/util/Set;->containsAll(Ljava/util/Collection;)Z

    .line 555
    .line 556
    .line 557
    move-result v1

    .line 558
    if-eqz v1, :cond_230

    .line 559
    .line 560
    goto :goto_274

    .line 561
    :cond_230
    invoke-static {v14}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 562
    .line 563
    .line 564
    throw v16

    .line 565
    :cond_234
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->isRawZip()Z

    .line 566
    .line 567
    .line 568
    move-result v3

    .line 569
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->json:Lorg/json/JSONObject;

    .line 570
    .line 571
    if-eqz v3, :cond_24f

    .line 572
    .line 573
    invoke-virtual {v5, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 574
    .line 575
    .line 576
    move-result v3

    .line 577
    if-ne v3, v9, :cond_24b

    .line 578
    .line 579
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_RAW_ZIP_FULL_KEYS:Ljava/util/LinkedHashSet;

    .line 580
    .line 581
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 582
    .line 583
    .line 584
    move-result v1

    .line 585
    if-eqz v1, :cond_24b

    .line 586
    .line 587
    goto :goto_25d

    .line 588
    :cond_24b
    invoke-static {v14}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 589
    .line 590
    .line 591
    throw v16

    .line 592
    :cond_24f
    invoke-virtual {v5, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 593
    .line 594
    .line 595
    move-result v3

    .line 596
    if-ne v3, v9, :cond_8c8

    .line 597
    .line 598
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_FULL_KEYS:Ljava/util/Set;

    .line 599
    .line 600
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 601
    .line 602
    .line 603
    move-result v1

    .line 604
    if-eqz v1, :cond_8c8

    .line 605
    .line 606
    :goto_25d
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->signedFiles:Lorg/json/JSONObject;

    .line 607
    .line 608
    invoke-virtual {v1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    .line 609
    .line 610
    .line 611
    move-result-object v1

    .line 612
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 613
    .line 614
    .line 615
    invoke-static {v1}, Lkotlin/sequences/SequencesKt;->asSequence(Ljava/util/Iterator;)Lkotlin/sequences/Sequence;

    .line 616
    .line 617
    .line 618
    move-result-object v1

    .line 619
    invoke-static {v1}, Lkotlin/sequences/SequencesKt;->toSet(Lkotlin/sequences/Sequence;)Ljava/util/Set;

    .line 620
    .line 621
    .line 622
    move-result-object v1

    .line 623
    invoke-virtual {v1, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 624
    .line 625
    .line 626
    move-result v1

    .line 627
    if-eqz v1, :cond_8c4

    .line 628
    .line 629
    :goto_274
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->files:Lorg/json/JSONObject;

    .line 630
    .line 631
    invoke-virtual {v1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    .line 632
    .line 633
    .line 634
    move-result-object v1

    .line 635
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 636
    .line 637
    .line 638
    invoke-static {v1}, Lkotlin/sequences/SequencesKt;->asSequence(Ljava/util/Iterator;)Lkotlin/sequences/Sequence;

    .line 639
    .line 640
    .line 641
    move-result-object v1

    .line 642
    invoke-static {v1}, Lkotlin/sequences/SequencesKt;->toSet(Lkotlin/sequences/Sequence;)Ljava/util/Set;

    .line 643
    .line 644
    .line 645
    move-result-object v1

    .line 646
    invoke-virtual {v1, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 647
    .line 648
    .line 649
    move-result v1

    .line 650
    if-eqz v1, :cond_8c0

    .line 651
    .line 652
    invoke-interface {v6}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 653
    .line 654
    .line 655
    move-result-object v1

    .line 656
    const-wide/16 p1, 0x0

    .line 657
    .line 658
    const-wide/16 v5, 0x0

    .line 659
    .line 660
    const-wide/16 v7, 0x0

    .line 661
    .line 662
    :goto_295
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 663
    .line 664
    .line 665
    move-result v13

    .line 666
    const-string v15, "outer.zip"

    .line 667
    .line 668
    const-string v3, "sha256"

    .line 669
    .line 670
    const-string v10, "bytes"

    .line 671
    .line 672
    if-eqz v13, :cond_390

    .line 673
    .line 674
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 675
    .line 676
    .line 677
    move-result-object v13

    .line 678
    check-cast v13, Ljava/lang/String;

    .line 679
    .line 680
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->files:Lorg/json/JSONObject;

    .line 681
    .line 682
    invoke-virtual {v9, v13}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 683
    .line 684
    .line 685
    move-result-object v9

    .line 686
    move-object/from16 v17, v1

    .line 687
    .line 688
    invoke-static {v9}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Lorg/json/JSONObject;)Ljava/util/Set;

    .line 689
    .line 690
    .line 691
    move-result-object v1

    .line 692
    filled-new-array {v10, v3}, [Ljava/lang/String;

    .line 693
    .line 694
    .line 695
    move-result-object v18

    .line 696
    move-object/from16 v19, v11

    .line 697
    .line 698
    invoke-static/range {v18 .. v18}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 699
    .line 700
    .line 701
    move-result-object v11

    .line 702
    invoke-virtual {v1, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 703
    .line 704
    .line 705
    move-result v1

    .line 706
    if-eqz v1, :cond_38c

    .line 707
    .line 708
    invoke-virtual {v13}, Ljava/lang/String;->hashCode()I

    .line 709
    .line 710
    .line 711
    move-result v1

    .line 712
    sparse-switch v1, :sswitch_data_8e6

    .line 713
    .line 714
    .line 715
    goto :goto_2f3

    .line 716
    :sswitch_2cb
    invoke-virtual {v13, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 717
    .line 718
    .line 719
    move-result v1

    .line 720
    if-nez v1, :cond_2d8

    .line 721
    .line 722
    goto :goto_2f3

    .line 723
    :sswitch_2d2
    invoke-virtual {v13, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 724
    .line 725
    .line 726
    move-result v1

    .line 727
    if-eqz v1, :cond_2f3

    .line 728
    .line 729
    :cond_2d8
    const-wide v20, 0x1000000000L

    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    goto :goto_2fa

    .line 735
    :sswitch_2de
    const-string v1, "otacerts.zip"

    .line 736
    .line 737
    invoke-virtual {v13, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 738
    .line 739
    .line 740
    move-result v1

    .line 741
    if-nez v1, :cond_2e7

    .line 742
    .line 743
    goto :goto_2f3

    .line 744
    :cond_2e7
    const-wide/32 v20, 0x400000

    .line 745
    .line 746
    .line 747
    goto :goto_2fa

    .line 748
    :sswitch_2eb
    const-string v1, "payload-metadata.bin"

    .line 749
    .line 750
    invoke-virtual {v13, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 751
    .line 752
    .line 753
    move-result v1

    .line 754
    if-nez v1, :cond_2f7

    .line 755
    .line 756
    :cond_2f3
    :goto_2f3
    const-wide/32 v20, 0x40000

    .line 757
    .line 758
    .line 759
    goto :goto_2fa

    .line 760
    :cond_2f7
    const-wide/32 v20, 0x4000000

    .line 761
    .line 762
    .line 763
    :goto_2fa
    invoke-virtual {v9, v10}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 764
    .line 765
    .line 766
    move-result-object v1

    .line 767
    instance-of v1, v1, Ljava/lang/Number;

    .line 768
    .line 769
    if-eqz v1, :cond_388

    .line 770
    .line 771
    invoke-virtual {v9, v10}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 772
    .line 773
    .line 774
    move-result-object v1

    .line 775
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 776
    .line 777
    .line 778
    move-result-object v1

    .line 779
    sget-object v11, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_POSITIVE_INT_REGEX:Lkotlin/text/Regex;

    .line 780
    .line 781
    invoke-virtual {v11, v1}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 782
    .line 783
    .line 784
    move-result v1

    .line 785
    if-eqz v1, :cond_388

    .line 786
    .line 787
    invoke-virtual {v9, v10}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 788
    .line 789
    .line 790
    move-result-wide v22

    .line 791
    const-wide/16 v24, 0x1

    .line 792
    .line 793
    cmp-long v1, v24, v22

    .line 794
    .line 795
    if-gtz v1, :cond_388

    .line 796
    .line 797
    cmp-long v1, v22, v20

    .line 798
    .line 799
    if-gtz v1, :cond_388

    .line 800
    .line 801
    invoke-virtual {v9, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 802
    .line 803
    .line 804
    move-result-object v1

    .line 805
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 806
    .line 807
    .line 808
    sget-object v11, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_HEX64_REGEX:Lkotlin/text/Regex;

    .line 809
    .line 810
    invoke-virtual {v11, v1}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 811
    .line 812
    .line 813
    move-result v1

    .line 814
    if-eqz v1, :cond_384

    .line 815
    .line 816
    invoke-virtual {v9, v10}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 817
    .line 818
    .line 819
    move-result-wide v10

    .line 820
    invoke-static {v5, v6, v10, v11}, Ljava/lang/Math;->addExact(JJ)J

    .line 821
    .line 822
    .line 823
    move-result-wide v5

    .line 824
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->getPayloadFileKey$app()Ljava/lang/String;

    .line 825
    .line 826
    .line 827
    move-result-object v1

    .line 828
    invoke-virtual {v13, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 829
    .line 830
    .line 831
    move-result v1

    .line 832
    if-nez v1, :cond_37d

    .line 833
    .line 834
    invoke-static {v7, v8, v10, v11}, Ljava/lang/Math;->addExact(JJ)J

    .line 835
    .line 836
    .line 837
    move-result-wide v7

    .line 838
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->lite:Z

    .line 839
    .line 840
    if-nez v1, :cond_372

    .line 841
    .line 842
    invoke-static {}, Ljava/util/Base64;->getDecoder()Ljava/util/Base64$Decoder;

    .line 843
    .line 844
    .line 845
    move-result-object v1

    .line 846
    iget-object v15, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->signedFiles:Lorg/json/JSONObject;

    .line 847
    .line 848
    invoke-virtual {v15, v13}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 849
    .line 850
    .line 851
    move-result-object v13

    .line 852
    invoke-virtual {v1, v13}, Ljava/util/Base64$Decoder;->decode(Ljava/lang/String;)[B

    .line 853
    .line 854
    .line 855
    move-result-object v1

    .line 856
    array-length v13, v1

    .line 857
    move-wide/from16 v20, v5

    .line 858
    .line 859
    int-to-long v5, v13

    .line 860
    cmp-long v5, v5, v10

    .line 861
    .line 862
    if-nez v5, :cond_36e

    .line 863
    .line 864
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 865
    .line 866
    .line 867
    move-result-object v1

    .line 868
    invoke-virtual {v9, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 869
    .line 870
    .line 871
    move-result-object v3

    .line 872
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 873
    .line 874
    .line 875
    move-result v1

    .line 876
    if-eqz v1, :cond_36e

    .line 877
    .line 878
    goto :goto_374

    .line 879
    :cond_36e
    invoke-static {v14}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 880
    .line 881
    .line 882
    throw v16

    .line 883
    :cond_372
    move-wide/from16 v20, v5

    .line 884
    .line 885
    :goto_374
    move-object/from16 v1, v17

    .line 886
    .line 887
    move-object/from16 v11, v19

    .line 888
    .line 889
    move-wide/from16 v5, v20

    .line 890
    .line 891
    :goto_37a
    const/4 v9, 0x1

    .line 892
    goto/16 :goto_295

    .line 893
    .line 894
    :cond_37d
    move-wide/from16 v20, v5

    .line 895
    .line 896
    move-object/from16 v1, v17

    .line 897
    .line 898
    move-object/from16 v11, v19

    .line 899
    .line 900
    goto :goto_37a

    .line 901
    :cond_384
    invoke-static {v14}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 902
    .line 903
    .line 904
    throw v16

    .line 905
    :cond_388
    invoke-static {v14}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 906
    .line 907
    .line 908
    throw v16

    .line 909
    :cond_38c
    invoke-static {v14}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 910
    .line 911
    .line 912
    throw v16

    .line 913
    :cond_390
    move-object/from16 v19, v11

    .line 914
    .line 915
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->isRawZip()Z

    .line 916
    .line 917
    .line 918
    move-result v1

    .line 919
    if-eqz v1, :cond_3ed

    .line 920
    .line 921
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->vivoPackage:Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;

    .line 922
    .line 923
    if-eqz v1, :cond_3e7

    .line 924
    .line 925
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->files:Lorg/json/JSONObject;

    .line 926
    .line 927
    invoke-virtual {v9, v15}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 928
    .line 929
    .line 930
    move-result-object v9

    .line 931
    iget-object v11, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->archive:Lcom/xuannguyen/cmtoppo/download/RomSource;

    .line 932
    .line 933
    iget-object v11, v11, Lcom/xuannguyen/cmtoppo/download/RomSource;->filename:Ljava/lang/String;

    .line 934
    .line 935
    iget-object v12, v1, Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;->outerZipFilename:Ljava/lang/String;

    .line 936
    .line 937
    invoke-static {v11, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 938
    .line 939
    .line 940
    move-result v11

    .line 941
    if-eqz v11, :cond_3e1

    .line 942
    .line 943
    invoke-virtual {v9, v10}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 944
    .line 945
    .line 946
    move-result-wide v11

    .line 947
    iget-object v13, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->archive:Lcom/xuannguyen/cmtoppo/download/RomSource;

    .line 948
    .line 949
    move-wide/from16 v17, v5

    .line 950
    .line 951
    iget-wide v5, v13, Lcom/xuannguyen/cmtoppo/download/RomSource;->bytes:J

    .line 952
    .line 953
    cmp-long v5, v11, v5

    .line 954
    .line 955
    if-nez v5, :cond_3e1

    .line 956
    .line 957
    invoke-virtual {v9, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 958
    .line 959
    .line 960
    move-result-object v5

    .line 961
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->archive:Lcom/xuannguyen/cmtoppo/download/RomSource;

    .line 962
    .line 963
    iget-object v6, v6, Lcom/xuannguyen/cmtoppo/download/RomSource;->hash:Ljava/lang/String;

    .line 964
    .line 965
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 966
    .line 967
    .line 968
    move-result v5

    .line 969
    if-eqz v5, :cond_3e1

    .line 970
    .line 971
    iget-wide v5, v1, Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;->payloadOffset:J

    .line 972
    .line 973
    iget-wide v11, v1, Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;->payloadSize:J

    .line 974
    .line 975
    invoke-static {v5, v6, v11, v12}, Ljava/lang/Math;->addExact(JJ)J

    .line 976
    .line 977
    .line 978
    move-result-wide v5

    .line 979
    invoke-virtual {v9, v10}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 980
    .line 981
    .line 982
    move-result-wide v9

    .line 983
    cmp-long v1, v5, v9

    .line 984
    .line 985
    if-gtz v1, :cond_3db

    .line 986
    .line 987
    goto :goto_3ef

    .line 988
    :cond_3db
    const-string v0, "vivo_payload_bounds"

    .line 989
    .line 990
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 991
    .line 992
    .line 993
    throw v16

    .line 994
    :cond_3e1
    const-string v0, "vivo_raw_zip_archive_mismatch"

    .line 995
    .line 996
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 997
    .line 998
    .line 999
    throw v16

    .line 1000
    :cond_3e7
    const-string v0, "Required value was null."

    .line 1001
    .line 1002
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 1003
    .line 1004
    .line 1005
    throw v16

    .line 1006
    :cond_3ed
    move-wide/from16 v17, v5

    .line 1007
    .line 1008
    :goto_3ef
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->isRawZip()Z

    .line 1009
    .line 1010
    .line 1011
    move-result v1

    .line 1012
    if-eqz v1, :cond_3f6

    .line 1013
    .line 1014
    goto :goto_3f8

    .line 1015
    :cond_3f6
    move-wide/from16 v7, v17

    .line 1016
    .line 1017
    :goto_3f8
    iput-wide v7, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->unpackedBytes:J

    .line 1018
    .line 1019
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->archive:Lcom/xuannguyen/cmtoppo/download/RomSource;

    .line 1020
    .line 1021
    iget-wide v5, v1, Lcom/xuannguyen/cmtoppo/download/RomSource;->bytes:J

    .line 1022
    .line 1023
    const-wide/32 v7, 0x100000

    .line 1024
    .line 1025
    .line 1026
    add-long v7, v17, v7

    .line 1027
    .line 1028
    cmp-long v1, v5, v7

    .line 1029
    .line 1030
    if-gtz v1, :cond_8bc

    .line 1031
    .line 1032
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->approval:Ljava/lang/String;

    .line 1033
    .line 1034
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->files:Lorg/json/JSONObject;

    .line 1035
    .line 1036
    const-string v6, "engine.approval"

    .line 1037
    .line 1038
    invoke-virtual {v5, v6}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 1039
    .line 1040
    .line 1041
    move-result-object v5

    .line 1042
    invoke-virtual {v5, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1043
    .line 1044
    .line 1045
    move-result-object v5

    .line 1046
    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1047
    .line 1048
    .line 1049
    move-result v1

    .line 1050
    if-eqz v1, :cond_8bc

    .line 1051
    .line 1052
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->familyPackage:Z

    .line 1053
    .line 1054
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 1055
    .line 1056
    const-string v6, "wipe"

    .line 1057
    .line 1058
    const-string v7, "dataPolicy"

    .line 1059
    .line 1060
    if-eqz v1, :cond_564

    .line 1061
    .line 1062
    invoke-static {v5}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Lorg/json/JSONObject;)Ljava/util/Set;

    .line 1063
    .line 1064
    .line 1065
    move-result-object v1

    .line 1066
    const-string v30, "androidMajor"

    .line 1067
    .line 1068
    const-string v31, "downgrade"

    .line 1069
    .line 1070
    const-string v20, "schema"

    .line 1071
    .line 1072
    const-string v21, "project"

    .line 1073
    .line 1074
    const-string v22, "sourceRegion"

    .line 1075
    .line 1076
    const-string v23, "sourceFamily"

    .line 1077
    .line 1078
    const-string v24, "dataPolicy"

    .line 1079
    .line 1080
    const-string v25, "groupBytes"

    .line 1081
    .line 1082
    const-string v26, "layout"

    .line 1083
    .line 1084
    const-string v27, "targetSecurityPatch"

    .line 1085
    .line 1086
    const-string v28, "maxTimestamp"

    .line 1087
    .line 1088
    const-string v29, "partitionTimestamps"

    .line 1089
    .line 1090
    filled-new-array/range {v20 .. v31}, [Ljava/lang/String;

    .line 1091
    .line 1092
    .line 1093
    move-result-object v5

    .line 1094
    invoke-static {v5}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 1095
    .line 1096
    .line 1097
    move-result-object v5

    .line 1098
    invoke-virtual {v1, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1099
    .line 1100
    .line 1101
    move-result v1

    .line 1102
    if-eqz v1, :cond_560

    .line 1103
    .line 1104
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->projects:Ljava/util/List;

    .line 1105
    .line 1106
    if-eqz v1, :cond_45a

    .line 1107
    .line 1108
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 1109
    .line 1110
    .line 1111
    move-result v5

    .line 1112
    if-eqz v5, :cond_45a

    .line 1113
    .line 1114
    goto :goto_473

    .line 1115
    :cond_45a
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1116
    .line 1117
    .line 1118
    move-result-object v1

    .line 1119
    :goto_45e
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1120
    .line 1121
    .line 1122
    move-result v5

    .line 1123
    if-eqz v5, :cond_473

    .line 1124
    .line 1125
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1126
    .line 1127
    .line 1128
    move-result-object v5

    .line 1129
    check-cast v5, Ljava/lang/String;

    .line 1130
    .line 1131
    sget-object v8, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_PROJECT_REGEX:Lkotlin/text/Regex;

    .line 1132
    .line 1133
    invoke-virtual {v8, v5}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 1134
    .line 1135
    .line 1136
    move-result v5

    .line 1137
    if-eqz v5, :cond_55c

    .line 1138
    .line 1139
    goto :goto_45e

    .line 1140
    :cond_473
    :goto_473
    const-string v1, "CN"

    .line 1141
    .line 1142
    const-string v5, "GLO"

    .line 1143
    .line 1144
    filled-new-array {v1, v5}, [Ljava/lang/String;

    .line 1145
    .line 1146
    .line 1147
    move-result-object v1

    .line 1148
    invoke-static {v1}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 1149
    .line 1150
    .line 1151
    move-result-object v1

    .line 1152
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 1153
    .line 1154
    const-string v8, "sourceRegion"

    .line 1155
    .line 1156
    invoke-virtual {v5, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1157
    .line 1158
    .line 1159
    move-result-object v5

    .line 1160
    invoke-interface {v1, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 1161
    .line 1162
    .line 1163
    move-result v1

    .line 1164
    if-eqz v1, :cond_55c

    .line 1165
    .line 1166
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->sourceFamilies:Ljava/util/List;

    .line 1167
    .line 1168
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 1169
    .line 1170
    .line 1171
    move-result v1

    .line 1172
    if-nez v1, :cond_55c

    .line 1173
    .line 1174
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->sourceFamilies:Ljava/util/List;

    .line 1175
    .line 1176
    if-eqz v1, :cond_4a0

    .line 1177
    .line 1178
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 1179
    .line 1180
    .line 1181
    move-result v5

    .line 1182
    if-eqz v5, :cond_4a0

    .line 1183
    .line 1184
    goto :goto_4b9

    .line 1185
    :cond_4a0
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1186
    .line 1187
    .line 1188
    move-result-object v1

    .line 1189
    :goto_4a4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1190
    .line 1191
    .line 1192
    move-result v5

    .line 1193
    if-eqz v5, :cond_4b9

    .line 1194
    .line 1195
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1196
    .line 1197
    .line 1198
    move-result-object v5

    .line 1199
    check-cast v5, Ljava/lang/String;

    .line 1200
    .line 1201
    sget-object v8, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_FAMILY_REGEX:Lkotlin/text/Regex;

    .line 1202
    .line 1203
    invoke-virtual {v8, v5}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 1204
    .line 1205
    .line 1206
    move-result v5

    .line 1207
    if-eqz v5, :cond_55c

    .line 1208
    .line 1209
    goto :goto_4a4

    .line 1210
    :cond_4b9
    :goto_4b9
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 1211
    .line 1212
    const-string v5, "targetSecurityPatch"

    .line 1213
    .line 1214
    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1215
    .line 1216
    .line 1217
    move-result-object v1

    .line 1218
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1219
    .line 1220
    .line 1221
    sget-object v5, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_SPL_REGEX:Lkotlin/text/Regex;

    .line 1222
    .line 1223
    invoke-virtual {v5, v1}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 1224
    .line 1225
    .line 1226
    move-result v1

    .line 1227
    if-eqz v1, :cond_55c

    .line 1228
    .line 1229
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 1230
    .line 1231
    const-string v5, "maxTimestamp"

    .line 1232
    .line 1233
    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 1234
    .line 1235
    .line 1236
    move-result-object v1

    .line 1237
    instance-of v1, v1, Ljava/lang/Number;

    .line 1238
    .line 1239
    if-eqz v1, :cond_55c

    .line 1240
    .line 1241
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 1242
    .line 1243
    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 1244
    .line 1245
    .line 1246
    move-result-wide v8

    .line 1247
    cmp-long v1, v8, p1

    .line 1248
    .line 1249
    if-lez v1, :cond_55c

    .line 1250
    .line 1251
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 1252
    .line 1253
    const-string v5, "androidMajor"

    .line 1254
    .line 1255
    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 1256
    .line 1257
    .line 1258
    move-result-object v1

    .line 1259
    instance-of v1, v1, Ljava/lang/Integer;

    .line 1260
    .line 1261
    if-eqz v1, :cond_55c

    .line 1262
    .line 1263
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 1264
    .line 1265
    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 1266
    .line 1267
    .line 1268
    move-result v1

    .line 1269
    const/4 v5, 0x1

    .line 1270
    if-gt v5, v1, :cond_55c

    .line 1271
    .line 1272
    const/16 v5, 0x64

    .line 1273
    .line 1274
    if-ge v1, v5, :cond_55c

    .line 1275
    .line 1276
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 1277
    .line 1278
    const-string v5, "downgrade"

    .line 1279
    .line 1280
    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 1281
    .line 1282
    .line 1283
    move-result-object v1

    .line 1284
    instance-of v1, v1, Ljava/lang/Boolean;

    .line 1285
    .line 1286
    if-eqz v1, :cond_55c

    .line 1287
    .line 1288
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 1289
    .line 1290
    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 1291
    .line 1292
    .line 1293
    move-result v1

    .line 1294
    if-eqz v1, :cond_51b

    .line 1295
    .line 1296
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 1297
    .line 1298
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1299
    .line 1300
    .line 1301
    move-result-object v1

    .line 1302
    invoke-static {v1, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1303
    .line 1304
    .line 1305
    move-result v1

    .line 1306
    if-eqz v1, :cond_55c

    .line 1307
    .line 1308
    :cond_51b
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 1309
    .line 1310
    const-string v5, "partitionTimestamps"

    .line 1311
    .line 1312
    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 1313
    .line 1314
    .line 1315
    move-result-object v1

    .line 1316
    invoke-virtual {v1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    .line 1317
    .line 1318
    .line 1319
    move-result-object v5

    .line 1320
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1321
    .line 1322
    .line 1323
    invoke-static {v5}, Lkotlin/sequences/SequencesKt;->asSequence(Ljava/util/Iterator;)Lkotlin/sequences/Sequence;

    .line 1324
    .line 1325
    .line 1326
    move-result-object v5

    .line 1327
    check-cast v5, Lkotlin/sequences/ConstrainedOnceSequence;

    .line 1328
    .line 1329
    invoke-virtual {v5}, Lkotlin/sequences/ConstrainedOnceSequence;->iterator()Ljava/util/Iterator;

    .line 1330
    .line 1331
    .line 1332
    move-result-object v5

    .line 1333
    :goto_534
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 1334
    .line 1335
    .line 1336
    move-result v8

    .line 1337
    if-eqz v8, :cond_5a1

    .line 1338
    .line 1339
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1340
    .line 1341
    .line 1342
    move-result-object v8

    .line 1343
    check-cast v8, Ljava/lang/String;

    .line 1344
    .line 1345
    invoke-virtual {v1, v8}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 1346
    .line 1347
    .line 1348
    move-result-object v9

    .line 1349
    instance-of v9, v9, Ljava/lang/String;

    .line 1350
    .line 1351
    if-eqz v9, :cond_558

    .line 1352
    .line 1353
    invoke-virtual {v1, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1354
    .line 1355
    .line 1356
    move-result-object v8

    .line 1357
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1358
    .line 1359
    .line 1360
    sget-object v9, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_DECIMAL_REGEX:Lkotlin/text/Regex;

    .line 1361
    .line 1362
    invoke-virtual {v9, v8}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 1363
    .line 1364
    .line 1365
    move-result v8

    .line 1366
    if-eqz v8, :cond_558

    .line 1367
    .line 1368
    goto :goto_534

    .line 1369
    :cond_558
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 1370
    .line 1371
    .line 1372
    throw v16

    .line 1373
    :cond_55c
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 1374
    .line 1375
    .line 1376
    throw v16

    .line 1377
    :cond_560
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 1378
    .line 1379
    .line 1380
    throw v16

    .line 1381
    :cond_564
    invoke-static {v5}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Lorg/json/JSONObject;)Ljava/util/Set;

    .line 1382
    .line 1383
    .line 1384
    move-result-object v1

    .line 1385
    const-string v12, "protectedPartitions"

    .line 1386
    .line 1387
    const-string v13, "layout"

    .line 1388
    .line 1389
    const-string v8, "sourceFingerprint"

    .line 1390
    .line 1391
    const-string v9, "dataPolicy"

    .line 1392
    .line 1393
    const-string v10, "groupBytes"

    .line 1394
    .line 1395
    const-string v11, "sourceImages"

    .line 1396
    .line 1397
    filled-new-array/range {v8 .. v13}, [Ljava/lang/String;

    .line 1398
    .line 1399
    .line 1400
    move-result-object v5

    .line 1401
    invoke-static {v5}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 1402
    .line 1403
    .line 1404
    move-result-object v5

    .line 1405
    invoke-virtual {v1, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1406
    .line 1407
    .line 1408
    move-result v1

    .line 1409
    if-eqz v1, :cond_8b8

    .line 1410
    .line 1411
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 1412
    .line 1413
    const-string v5, "sourceFingerprint"

    .line 1414
    .line 1415
    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1416
    .line 1417
    .line 1418
    move-result-object v1

    .line 1419
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1420
    .line 1421
    .line 1422
    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 1423
    .line 1424
    .line 1425
    move-result v1

    .line 1426
    if-nez v1, :cond_8b4

    .line 1427
    .line 1428
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 1429
    .line 1430
    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1431
    .line 1432
    .line 1433
    move-result-object v1

    .line 1434
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 1435
    .line 1436
    .line 1437
    move-result v1

    .line 1438
    const/16 v5, 0xff

    .line 1439
    .line 1440
    if-gt v1, v5, :cond_8b4

    .line 1441
    .line 1442
    :cond_5a1
    const-string v1, "keep"

    .line 1443
    .line 1444
    filled-new-array {v1, v6}, [Ljava/lang/String;

    .line 1445
    .line 1446
    .line 1447
    move-result-object v1

    .line 1448
    invoke-static {v1}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 1449
    .line 1450
    .line 1451
    move-result-object v1

    .line 1452
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 1453
    .line 1454
    invoke-virtual {v5, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1455
    .line 1456
    .line 1457
    move-result-object v5

    .line 1458
    invoke-interface {v1, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 1459
    .line 1460
    .line 1461
    move-result v1

    .line 1462
    if-eqz v1, :cond_8b0

    .line 1463
    .line 1464
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->files:Lorg/json/JSONObject;

    .line 1465
    .line 1466
    const-string v5, "contract.json"

    .line 1467
    .line 1468
    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 1469
    .line 1470
    .line 1471
    move-result-object v1

    .line 1472
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1473
    .line 1474
    .line 1475
    move-result-object v1

    .line 1476
    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 1477
    .line 1478
    invoke-virtual {v3, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1479
    .line 1480
    .line 1481
    move-result-object v3

    .line 1482
    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1483
    .line 1484
    .line 1485
    move-result v3

    .line 1486
    new-instance v5, Ljava/lang/StringBuilder;

    .line 1487
    .line 1488
    const-string v6, "CMT_ENGINE_APPROVAL_1\n"

    .line 1489
    .line 1490
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1491
    .line 1492
    .line 1493
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1494
    .line 1495
    .line 1496
    const-string v1, "\nwrite=1\npreparation=1\nwipe="

    .line 1497
    .line 1498
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1499
    .line 1500
    .line 1501
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1502
    .line 1503
    .line 1504
    const-string v1, "\n"

    .line 1505
    .line 1506
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1507
    .line 1508
    .line 1509
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1510
    .line 1511
    .line 1512
    move-result-object v1

    .line 1513
    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->approval:Ljava/lang/String;

    .line 1514
    .line 1515
    sget-object v5, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 1516
    .line 1517
    invoke-virtual {v1, v5}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 1518
    .line 1519
    .line 1520
    move-result-object v1

    .line 1521
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1522
    .line 1523
    .line 1524
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 1525
    .line 1526
    .line 1527
    move-result-object v1

    .line 1528
    invoke-static {v3, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1529
    .line 1530
    .line 1531
    move-result v1

    .line 1532
    if-eqz v1, :cond_8aa

    .line 1533
    .line 1534
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 1535
    .line 1536
    const-string v3, "layout"

    .line 1537
    .line 1538
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 1539
    .line 1540
    .line 1541
    move-result-object v1

    .line 1542
    const-string v5, "superBytes"

    .line 1543
    .line 1544
    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 1545
    .line 1546
    .line 1547
    move-result-object v3

    .line 1548
    instance-of v3, v3, Lorg/json/JSONArray;

    .line 1549
    .line 1550
    if-eqz v3, :cond_640

    .line 1551
    .line 1552
    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 1553
    .line 1554
    .line 1555
    move-result-object v6

    .line 1556
    invoke-virtual {v6}, Lorg/json/JSONArray;->length()I

    .line 1557
    .line 1558
    .line 1559
    move-result v3

    .line 1560
    const/4 v7, 0x0

    .line 1561
    invoke-static {v7, v3}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 1562
    .line 1563
    .line 1564
    move-result-object v8

    .line 1565
    new-instance v7, Ljava/util/ArrayList;

    .line 1566
    .line 1567
    invoke-static {v8}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 1568
    .line 1569
    .line 1570
    move-result v9

    .line 1571
    invoke-direct {v7, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 1572
    .line 1573
    .line 1574
    invoke-virtual {v8}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 1575
    .line 1576
    .line 1577
    move-result-object v8

    .line 1578
    :goto_629
    move-object v9, v8

    .line 1579
    check-cast v9, Lkotlin/ranges/IntProgressionIterator;

    .line 1580
    .line 1581
    iget-boolean v10, v9, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 1582
    .line 1583
    if-eqz v10, :cond_64c

    .line 1584
    .line 1585
    invoke-virtual {v9}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    .line 1586
    .line 1587
    .line 1588
    move-result v9

    .line 1589
    invoke-virtual {v6, v9}, Lorg/json/JSONArray;->getLong(I)J

    .line 1590
    .line 1591
    .line 1592
    move-result-wide v9

    .line 1593
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1594
    .line 1595
    .line 1596
    move-result-object v9

    .line 1597
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1598
    .line 1599
    .line 1600
    goto :goto_629

    .line 1601
    :cond_640
    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 1602
    .line 1603
    .line 1604
    move-result-wide v6

    .line 1605
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1606
    .line 1607
    .line 1608
    move-result-object v6

    .line 1609
    invoke-static {v6}, Lkotlin/UnsignedKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    .line 1610
    .line 1611
    .line 1612
    move-result-object v7

    .line 1613
    :cond_64c
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 1614
    .line 1615
    .line 1616
    move-result v6

    .line 1617
    const/4 v8, 0x3

    .line 1618
    const-string v9, "disk"

    .line 1619
    .line 1620
    const-string v10, "userdataStartBytes"

    .line 1621
    .line 1622
    if-ne v6, v8, :cond_742

    .line 1623
    .line 1624
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/OemModelsKt;->oemModels:Ljava/util/List;

    .line 1625
    .line 1626
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1627
    .line 1628
    .line 1629
    move-result-object v6

    .line 1630
    :cond_65d
    :goto_65d
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 1631
    .line 1632
    .line 1633
    move-result v8

    .line 1634
    if-eqz v8, :cond_696

    .line 1635
    .line 1636
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1637
    .line 1638
    .line 1639
    move-result-object v8

    .line 1640
    move-object v11, v8

    .line 1641
    check-cast v11, Lcom/xuannguyen/cmtoppo/core/OemModel;

    .line 1642
    .line 1643
    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->projects:Ljava/util/List;

    .line 1644
    .line 1645
    invoke-interface {v12}, Ljava/util/Collection;->isEmpty()Z

    .line 1646
    .line 1647
    .line 1648
    move-result v12

    .line 1649
    if-nez v12, :cond_65d

    .line 1650
    .line 1651
    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->projects:Ljava/util/List;

    .line 1652
    .line 1653
    if-eqz v12, :cond_67d

    .line 1654
    .line 1655
    invoke-interface {v12}, Ljava/util/Collection;->isEmpty()Z

    .line 1656
    .line 1657
    .line 1658
    move-result v13

    .line 1659
    if-eqz v13, :cond_67d

    .line 1660
    .line 1661
    goto :goto_698

    .line 1662
    :cond_67d
    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1663
    .line 1664
    .line 1665
    move-result-object v12

    .line 1666
    :cond_681
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 1667
    .line 1668
    .line 1669
    move-result v13

    .line 1670
    if-eqz v13, :cond_698

    .line 1671
    .line 1672
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1673
    .line 1674
    .line 1675
    move-result-object v13

    .line 1676
    check-cast v13, Ljava/lang/String;

    .line 1677
    .line 1678
    iget-object v15, v11, Lcom/xuannguyen/cmtoppo/core/OemModel;->projects:Ljava/util/List;

    .line 1679
    .line 1680
    invoke-interface {v15, v13}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 1681
    .line 1682
    .line 1683
    move-result v13

    .line 1684
    if-nez v13, :cond_681

    .line 1685
    .line 1686
    goto :goto_65d

    .line 1687
    :cond_696
    move-object/from16 v8, v16

    .line 1688
    .line 1689
    :cond_698
    :goto_698
    check-cast v8, Lcom/xuannguyen/cmtoppo/core/OemModel;

    .line 1690
    .line 1691
    iget-boolean v6, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->familyPackage:Z

    .line 1692
    .line 1693
    if-eqz v6, :cond_73c

    .line 1694
    .line 1695
    if-eqz v8, :cond_73c

    .line 1696
    .line 1697
    invoke-static {v1}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Lorg/json/JSONObject;)Ljava/util/Set;

    .line 1698
    .line 1699
    .line 1700
    move-result-object v6

    .line 1701
    filled-new-array {v2, v9, v5}, [Ljava/lang/String;

    .line 1702
    .line 1703
    .line 1704
    move-result-object v11

    .line 1705
    invoke-static {v11}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 1706
    .line 1707
    .line 1708
    move-result-object v11

    .line 1709
    check-cast v11, Ljava/util/Collection;

    .line 1710
    .line 1711
    invoke-interface {v6, v11}, Ljava/util/Set;->containsAll(Ljava/util/Collection;)Z

    .line 1712
    .line 1713
    .line 1714
    move-result v11

    .line 1715
    if-eqz v11, :cond_73c

    .line 1716
    .line 1717
    const-string v11, "superStartBytes"

    .line 1718
    .line 1719
    filled-new-array {v2, v9, v5, v11, v10}, [Ljava/lang/String;

    .line 1720
    .line 1721
    .line 1722
    move-result-object v2

    .line 1723
    invoke-static {v2}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 1724
    .line 1725
    .line 1726
    move-result-object v2

    .line 1727
    check-cast v6, Ljava/util/Collection;

    .line 1728
    .line 1729
    invoke-interface {v2, v6}, Ljava/util/Set;->containsAll(Ljava/util/Collection;)Z

    .line 1730
    .line 1731
    .line 1732
    move-result v2

    .line 1733
    if-eqz v2, :cond_73c

    .line 1734
    .line 1735
    invoke-virtual {v1, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1736
    .line 1737
    .line 1738
    move-result-object v2

    .line 1739
    iget-object v5, v8, Lcom/xuannguyen/cmtoppo/core/OemModel;->disk:Ljava/lang/String;

    .line 1740
    .line 1741
    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1742
    .line 1743
    .line 1744
    move-result v2

    .line 1745
    if-eqz v2, :cond_73c

    .line 1746
    .line 1747
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 1748
    .line 1749
    .line 1750
    move-result v2

    .line 1751
    if-nez v2, :cond_73c

    .line 1752
    .line 1753
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 1754
    .line 1755
    .line 1756
    move-result v2

    .line 1757
    if-eqz v2, :cond_6df

    .line 1758
    .line 1759
    goto :goto_702

    .line 1760
    :cond_6df
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1761
    .line 1762
    .line 1763
    move-result-object v2

    .line 1764
    :goto_6e3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 1765
    .line 1766
    .line 1767
    move-result v5

    .line 1768
    if-eqz v5, :cond_702

    .line 1769
    .line 1770
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1771
    .line 1772
    .line 1773
    move-result-object v5

    .line 1774
    check-cast v5, Ljava/lang/Number;

    .line 1775
    .line 1776
    invoke-virtual {v5}, Ljava/lang/Number;->longValue()J

    .line 1777
    .line 1778
    .line 1779
    move-result-wide v5

    .line 1780
    invoke-virtual {v8}, Lcom/xuannguyen/cmtoppo/core/OemModel;->getSupers()Ljava/util/List;

    .line 1781
    .line 1782
    .line 1783
    move-result-object v9

    .line 1784
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1785
    .line 1786
    .line 1787
    move-result-object v5

    .line 1788
    invoke-interface {v9, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 1789
    .line 1790
    .line 1791
    move-result v5

    .line 1792
    if-eqz v5, :cond_73c

    .line 1793
    .line 1794
    goto :goto_6e3

    .line 1795
    :cond_702
    :goto_702
    invoke-virtual {v1, v11}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 1796
    .line 1797
    .line 1798
    move-result v2

    .line 1799
    if-eqz v2, :cond_711

    .line 1800
    .line 1801
    invoke-virtual {v1, v11}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 1802
    .line 1803
    .line 1804
    move-result-wide v5

    .line 1805
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1806
    .line 1807
    .line 1808
    move-result-object v2

    .line 1809
    goto :goto_713

    .line 1810
    :cond_711
    move-object/from16 v2, v16

    .line 1811
    .line 1812
    :goto_713
    iget-object v5, v8, Lcom/xuannguyen/cmtoppo/core/OemModel;->superStart:Ljava/lang/Long;

    .line 1813
    .line 1814
    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1815
    .line 1816
    .line 1817
    move-result v2

    .line 1818
    if-eqz v2, :cond_73c

    .line 1819
    .line 1820
    invoke-virtual {v1, v10}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 1821
    .line 1822
    .line 1823
    move-result v2

    .line 1824
    if-eqz v2, :cond_72a

    .line 1825
    .line 1826
    invoke-virtual {v1, v10}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 1827
    .line 1828
    .line 1829
    move-result-wide v1

    .line 1830
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1831
    .line 1832
    .line 1833
    move-result-object v1

    .line 1834
    goto :goto_72c

    .line 1835
    :cond_72a
    move-object/from16 v1, v16

    .line 1836
    .line 1837
    :goto_72c
    iget-object v2, v8, Lcom/xuannguyen/cmtoppo/core/OemModel;->userdataStart:Ljava/lang/Long;

    .line 1838
    .line 1839
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1840
    .line 1841
    .line 1842
    move-result v1

    .line 1843
    if-eqz v1, :cond_73c

    .line 1844
    .line 1845
    invoke-virtual {v0, v7}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->groupFits(Ljava/util/List;)Z

    .line 1846
    .line 1847
    .line 1848
    move-result v1

    .line 1849
    if-eqz v1, :cond_73c

    .line 1850
    .line 1851
    goto/16 :goto_81a

    .line 1852
    .line 1853
    :cond_73c
    const-string v0, "engine_package_layout"

    .line 1854
    .line 1855
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 1856
    .line 1857
    .line 1858
    throw v16

    .line 1859
    :cond_742
    const-string v5, "gptShapeSha256"

    .line 1860
    .line 1861
    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 1862
    .line 1863
    .line 1864
    move-result-object v6

    .line 1865
    instance-of v6, v6, Lorg/json/JSONArray;

    .line 1866
    .line 1867
    if-eqz v6, :cond_771

    .line 1868
    .line 1869
    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 1870
    .line 1871
    .line 1872
    move-result-object v5

    .line 1873
    invoke-virtual {v5}, Lorg/json/JSONArray;->length()I

    .line 1874
    .line 1875
    .line 1876
    move-result v6

    .line 1877
    const/4 v3, 0x0

    .line 1878
    invoke-static {v3, v6}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 1879
    .line 1880
    .line 1881
    move-result-object v6

    .line 1882
    new-instance v8, Ljava/util/ArrayList;

    .line 1883
    .line 1884
    invoke-static {v6}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 1885
    .line 1886
    .line 1887
    move-result v11

    .line 1888
    invoke-direct {v8, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 1889
    .line 1890
    .line 1891
    invoke-virtual {v6}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 1892
    .line 1893
    .line 1894
    move-result-object v6

    .line 1895
    :goto_766
    move-object v11, v6

    .line 1896
    check-cast v11, Lkotlin/ranges/IntProgressionIterator;

    .line 1897
    .line 1898
    iget-boolean v12, v11, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 1899
    .line 1900
    if-eqz v12, :cond_779

    .line 1901
    .line 1902
    invoke-static {v11, v5, v8}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m$1(Lkotlin/ranges/IntProgressionIterator;Lorg/json/JSONArray;Ljava/util/ArrayList;)V

    .line 1903
    .line 1904
    .line 1905
    goto :goto_766

    .line 1906
    :cond_771
    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1907
    .line 1908
    .line 1909
    move-result-object v5

    .line 1910
    invoke-static {v5}, Lkotlin/UnsignedKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    .line 1911
    .line 1912
    .line 1913
    move-result-object v8

    .line 1914
    :cond_779
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 1915
    .line 1916
    .line 1917
    move-result v2

    .line 1918
    const/4 v5, 0x2

    .line 1919
    if-ne v2, v5, :cond_8a6

    .line 1920
    .line 1921
    invoke-virtual {v1, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1922
    .line 1923
    .line 1924
    move-result-object v2

    .line 1925
    const-string v5, "/dev/block/sdc"

    .line 1926
    .line 1927
    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1928
    .line 1929
    .line 1930
    move-result v2

    .line 1931
    if-eqz v2, :cond_8a6

    .line 1932
    .line 1933
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 1934
    .line 1935
    .line 1936
    move-result v2

    .line 1937
    if-eqz v2, :cond_793

    .line 1938
    .line 1939
    goto :goto_7cc

    .line 1940
    :cond_793
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1941
    .line 1942
    .line 1943
    move-result-object v2

    .line 1944
    :goto_797
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 1945
    .line 1946
    .line 1947
    move-result v5

    .line 1948
    if-eqz v5, :cond_7cc

    .line 1949
    .line 1950
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1951
    .line 1952
    .line 1953
    move-result-object v5

    .line 1954
    check-cast v5, Ljava/lang/Number;

    .line 1955
    .line 1956
    invoke-virtual {v5}, Ljava/lang/Number;->longValue()J

    .line 1957
    .line 1958
    .line 1959
    move-result-wide v5

    .line 1960
    const-wide v11, 0x480000000L

    .line 1961
    .line 1962
    .line 1963
    .line 1964
    .line 1965
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1966
    .line 1967
    .line 1968
    move-result-object v9

    .line 1969
    const-wide v11, 0x47fc00000L

    .line 1970
    .line 1971
    .line 1972
    .line 1973
    .line 1974
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1975
    .line 1976
    .line 1977
    move-result-object v11

    .line 1978
    filled-new-array {v9, v11}, [Ljava/lang/Long;

    .line 1979
    .line 1980
    .line 1981
    move-result-object v9

    .line 1982
    invoke-static {v9}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 1983
    .line 1984
    .line 1985
    move-result-object v9

    .line 1986
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1987
    .line 1988
    .line 1989
    move-result-object v5

    .line 1990
    invoke-interface {v9, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 1991
    .line 1992
    .line 1993
    move-result v5

    .line 1994
    if-eqz v5, :cond_8a6

    .line 1995
    .line 1996
    goto :goto_797

    .line 1997
    :cond_7cc
    :goto_7cc
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 1998
    .line 1999
    .line 2000
    move-result v2

    .line 2001
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 2002
    .line 2003
    .line 2004
    move-result v5

    .line 2005
    if-ne v2, v5, :cond_8a6

    .line 2006
    .line 2007
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 2008
    .line 2009
    .line 2010
    move-result v2

    .line 2011
    if-eqz v2, :cond_7dd

    .line 2012
    .line 2013
    goto :goto_7f9

    .line 2014
    :cond_7dd
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 2015
    .line 2016
    .line 2017
    move-result-object v2

    .line 2018
    :goto_7e1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 2019
    .line 2020
    .line 2021
    move-result v5

    .line 2022
    if-eqz v5, :cond_7f9

    .line 2023
    .line 2024
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2025
    .line 2026
    .line 2027
    move-result-object v5

    .line 2028
    check-cast v5, Ljava/lang/String;

    .line 2029
    .line 2030
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2031
    .line 2032
    .line 2033
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_HEX64_REGEX:Lkotlin/text/Regex;

    .line 2034
    .line 2035
    invoke-virtual {v6, v5}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 2036
    .line 2037
    .line 2038
    move-result v5

    .line 2039
    if-eqz v5, :cond_8a6

    .line 2040
    .line 2041
    goto :goto_7e1

    .line 2042
    :cond_7f9
    :goto_7f9
    invoke-virtual {v1, v10}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 2043
    .line 2044
    .line 2045
    move-result-wide v5

    .line 2046
    const-wide v8, 0x584000000L

    .line 2047
    .line 2048
    .line 2049
    .line 2050
    .line 2051
    cmp-long v2, v5, v8

    .line 2052
    .line 2053
    if-nez v2, :cond_8a6

    .line 2054
    .line 2055
    const-string v2, "diskBytes"

    .line 2056
    .line 2057
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 2058
    .line 2059
    .line 2060
    move-result-wide v5

    .line 2061
    invoke-virtual {v1, v10}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 2062
    .line 2063
    .line 2064
    move-result-wide v1

    .line 2065
    cmp-long v1, v5, v1

    .line 2066
    .line 2067
    if-lez v1, :cond_8a6

    .line 2068
    .line 2069
    invoke-virtual {v0, v7}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->groupFits(Ljava/util/List;)Z

    .line 2070
    .line 2071
    .line 2072
    move-result v1

    .line 2073
    if-eqz v1, :cond_8a6

    .line 2074
    .line 2075
    :goto_81a
    invoke-virtual {v0, v7}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->groupFits(Ljava/util/List;)Z

    .line 2076
    .line 2077
    .line 2078
    move-result v1

    .line 2079
    if-eqz v1, :cond_8a2

    .line 2080
    .line 2081
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->familyPackage:Z

    .line 2082
    .line 2083
    if-nez v1, :cond_8a1

    .line 2084
    .line 2085
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 2086
    .line 2087
    const-string v2, "sourceImages"

    .line 2088
    .line 2089
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 2090
    .line 2091
    .line 2092
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 2093
    .line 2094
    invoke-virtual {v0, v4}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 2095
    .line 2096
    .line 2097
    move-result-object v0

    .line 2098
    instance-of v1, v0, Lorg/json/JSONArray;

    .line 2099
    .line 2100
    const-string v2, "rot_boot_fw"

    .line 2101
    .line 2102
    const-string v4, "rot_boot_fmc"

    .line 2103
    .line 2104
    const-string v5, "preloader_raw"

    .line 2105
    .line 2106
    if-eqz v1, :cond_875

    .line 2107
    .line 2108
    check-cast v0, Lorg/json/JSONArray;

    .line 2109
    .line 2110
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 2111
    .line 2112
    .line 2113
    move-result v1

    .line 2114
    const/4 v3, 0x0

    .line 2115
    invoke-static {v3, v1}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 2116
    .line 2117
    .line 2118
    move-result-object v1

    .line 2119
    new-instance v3, Ljava/util/ArrayList;

    .line 2120
    .line 2121
    invoke-static {v1}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 2122
    .line 2123
    .line 2124
    move-result v6

    .line 2125
    invoke-direct {v3, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 2126
    .line 2127
    .line 2128
    invoke-virtual {v1}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 2129
    .line 2130
    .line 2131
    move-result-object v1

    .line 2132
    :goto_853
    move-object v6, v1

    .line 2133
    check-cast v6, Lkotlin/ranges/IntProgressionIterator;

    .line 2134
    .line 2135
    iget-boolean v7, v6, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 2136
    .line 2137
    if-eqz v7, :cond_85e

    .line 2138
    .line 2139
    invoke-static {v6, v0, v3}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m$1(Lkotlin/ranges/IntProgressionIterator;Lorg/json/JSONArray;Ljava/util/ArrayList;)V

    .line 2140
    .line 2141
    .line 2142
    goto :goto_853

    .line 2143
    :cond_85e
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->sorted(Ljava/lang/Iterable;)Ljava/util/List;

    .line 2144
    .line 2145
    .line 2146
    move-result-object v0

    .line 2147
    filled-new-array {v5, v4, v2}, [Ljava/lang/String;

    .line 2148
    .line 2149
    .line 2150
    move-result-object v1

    .line 2151
    invoke-static {v1}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 2152
    .line 2153
    .line 2154
    move-result-object v1

    .line 2155
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 2156
    .line 2157
    .line 2158
    move-result v0

    .line 2159
    if-eqz v0, :cond_871

    .line 2160
    .line 2161
    goto :goto_8a1

    .line 2162
    :cond_871
    invoke-static {v14}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 2163
    .line 2164
    .line 2165
    throw v16

    .line 2166
    :cond_875
    instance-of v1, v0, Lorg/json/JSONObject;

    .line 2167
    .line 2168
    if-eqz v1, :cond_89d

    .line 2169
    .line 2170
    check-cast v0, Lorg/json/JSONObject;

    .line 2171
    .line 2172
    invoke-virtual {v0}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    .line 2173
    .line 2174
    .line 2175
    move-result-object v0

    .line 2176
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2177
    .line 2178
    .line 2179
    invoke-static {v0}, Lkotlin/sequences/SequencesKt;->asSequence(Ljava/util/Iterator;)Lkotlin/sequences/Sequence;

    .line 2180
    .line 2181
    .line 2182
    move-result-object v0

    .line 2183
    invoke-static {v0}, Lkotlin/sequences/SequencesKt;->toList(Lkotlin/sequences/Sequence;)Ljava/util/List;

    .line 2184
    .line 2185
    .line 2186
    move-result-object v0

    .line 2187
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->sorted(Ljava/lang/Iterable;)Ljava/util/List;

    .line 2188
    .line 2189
    .line 2190
    move-result-object v0

    .line 2191
    filled-new-array {v5, v4, v2}, [Ljava/lang/String;

    .line 2192
    .line 2193
    .line 2194
    move-result-object v1

    .line 2195
    invoke-static {v1}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 2196
    .line 2197
    .line 2198
    move-result-object v1

    .line 2199
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 2200
    .line 2201
    .line 2202
    move-result v0

    .line 2203
    if-eqz v0, :cond_89d

    .line 2204
    .line 2205
    goto :goto_8a1

    .line 2206
    :cond_89d
    invoke-static {v14}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 2207
    .line 2208
    .line 2209
    throw v16

    .line 2210
    :cond_8a1
    :goto_8a1
    return-void

    .line 2211
    :cond_8a2
    invoke-static {v14}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 2212
    .line 2213
    .line 2214
    throw v16

    .line 2215
    :cond_8a6
    invoke-static {v14}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 2216
    .line 2217
    .line 2218
    throw v16

    .line 2219
    :cond_8aa
    const-string v0, "engine_package_approval"

    .line 2220
    .line 2221
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 2222
    .line 2223
    .line 2224
    throw v16

    .line 2225
    :cond_8b0
    invoke-static {v14}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 2226
    .line 2227
    .line 2228
    throw v16

    .line 2229
    :cond_8b4
    invoke-static {v14}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 2230
    .line 2231
    .line 2232
    throw v16

    .line 2233
    :cond_8b8
    invoke-static {v14}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 2234
    .line 2235
    .line 2236
    throw v16

    .line 2237
    :cond_8bc
    invoke-static {v14}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 2238
    .line 2239
    .line 2240
    throw v16

    .line 2241
    :cond_8c0
    invoke-static {v14}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 2242
    .line 2243
    .line 2244
    throw v16

    .line 2245
    :cond_8c4
    invoke-static {v14}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 2246
    .line 2247
    .line 2248
    throw v16

    .line 2249
    :cond_8c8
    invoke-static {v14}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 2250
    .line 2251
    .line 2252
    throw v16

    .line 2253
    :cond_8cc
    move-object/from16 v19, v11

    .line 2254
    .line 2255
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 2256
    .line 2257
    .line 2258
    throw v16

    .line 2259
    :cond_8d2
    move-object/from16 v19, v11

    .line 2260
    .line 2261
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 2262
    .line 2263
    .line 2264
    throw v16

    .line 2265
    :cond_8d8
    move-object/from16 v19, v11

    .line 2266
    .line 2267
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 2268
    .line 2269
    .line 2270
    throw v16

    .line 2271
    :cond_8de
    move-object/from16 v19, v11

    .line 2272
    .line 2273
    const/16 v16, 0x0

    .line 2274
    .line 2275
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 2276
    .line 2277
    .line 2278
    throw v16

    .line 2279
    :sswitch_data_8e6
    .sparse-switch
        -0x7a539459 -> :sswitch_2eb
        0xaad0be6 -> :sswitch_2de
        0x362ad0a7 -> :sswitch_2d2
        0x6e9f2b2e -> :sswitch_2cb
    .end sparse-switch
.end method


# virtual methods
.method public final admittedSuperBytes()Ljava/util/List;
    .registers 5

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 2
    .line 3
    const-string v0, "layout"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "superBytes"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    instance-of v2, v1, Lorg/json/JSONArray;

    .line 16
    .line 17
    if-eqz v2, :cond_42

    .line 18
    .line 19
    check-cast v1, Lorg/json/JSONArray;

    .line 20
    .line 21
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-static {v0, p0}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    new-instance v0, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-static {p0}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    :goto_2a
    move-object v2, p0

    .line 44
    check-cast v2, Lkotlin/ranges/IntProgressionIterator;

    .line 45
    .line 46
    iget-boolean v3, v2, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 47
    .line 48
    if-eqz v3, :cond_41

    .line 49
    .line 50
    invoke-virtual {v2}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->getLong(I)J

    .line 55
    .line 56
    .line 57
    move-result-wide v2

    .line 58
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    goto :goto_2a

    .line 66
    :cond_41
    return-object v0

    .line 67
    :cond_42
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 68
    .line 69
    .line 70
    move-result-wide v0

    .line 71
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-static {p0}, Lkotlin/UnsignedKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    return-object p0
.end method

.method public final compatiblePreWriteSyncFor$app(Lcom/xuannguyen/cmtoppo/core/EnginePackage;)Z
    .registers 12

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->compatibleRepairFor$app(Lcom/xuannguyen/cmtoppo/core/EnginePackage;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_d

    .line 11
    .line 12
    goto/16 :goto_10a

    .line 13
    .line 14
    :cond_d
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->familyPackage:Z

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v1, :cond_10c

    .line 18
    .line 19
    iget-boolean v1, p1, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->familyPackage:Z

    .line 20
    .line 21
    if-eqz v1, :cond_10c

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->getCapacityIndependent$app()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_10c

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->getCapacityIndependent$app()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_24

    .line 34
    .line 35
    goto/16 :goto_10c

    .line 36
    .line 37
    :cond_24
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 38
    .line 39
    const-string v3, "layout"

    .line 40
    .line 41
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    const-string v5, "superStartBytes"

    .line 50
    .line 51
    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    const/4 v7, 0x0

    .line 56
    if-eqz v6, :cond_42

    .line 57
    .line 58
    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 59
    .line 60
    .line 61
    move-result-wide v8

    .line 62
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    goto :goto_43

    .line 67
    :cond_42
    move-object v6, v7

    .line 68
    :goto_43
    invoke-virtual {v3, v5}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 69
    .line 70
    .line 71
    move-result v8

    .line 72
    if-eqz v8, :cond_52

    .line 73
    .line 74
    invoke-virtual {v3, v5}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 75
    .line 76
    .line 77
    move-result-wide v8

    .line 78
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    goto :goto_53

    .line 83
    :cond_52
    move-object v5, v7

    .line 84
    :goto_53
    invoke-static {v6, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    const-string v6, "userdataStartBytes"

    .line 89
    .line 90
    invoke-virtual {v4, v6}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 91
    .line 92
    .line 93
    move-result v8

    .line 94
    if-eqz v8, :cond_68

    .line 95
    .line 96
    invoke-virtual {v4, v6}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 97
    .line 98
    .line 99
    move-result-wide v8

    .line 100
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    goto :goto_69

    .line 105
    :cond_68
    move-object v8, v7

    .line 106
    :goto_69
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 107
    .line 108
    .line 109
    move-result v9

    .line 110
    if-eqz v9, :cond_77

    .line 111
    .line 112
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 113
    .line 114
    .line 115
    move-result-wide v6

    .line 116
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 117
    .line 118
    .line 119
    move-result-object v7

    .line 120
    :cond_77
    invoke-static {v8, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v6

    .line 124
    iget-object v7, p1, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->projects:Ljava/util/List;

    .line 125
    .line 126
    if-eqz v7, :cond_86

    .line 127
    .line 128
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 129
    .line 130
    .line 131
    move-result v8

    .line 132
    if-eqz v8, :cond_86

    .line 133
    .line 134
    goto :goto_9f

    .line 135
    :cond_86
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 136
    .line 137
    .line 138
    move-result-object v7

    .line 139
    :cond_8a
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 140
    .line 141
    .line 142
    move-result v8

    .line 143
    if-eqz v8, :cond_9f

    .line 144
    .line 145
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v8

    .line 149
    check-cast v8, Ljava/lang/String;

    .line 150
    .line 151
    iget-object v9, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->projects:Ljava/util/List;

    .line 152
    .line 153
    invoke-interface {v9, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v8

    .line 157
    if-nez v8, :cond_8a

    .line 158
    .line 159
    goto :goto_10c

    .line 160
    :cond_9f
    :goto_9f
    const-string v7, "sourceRegion"

    .line 161
    .line 162
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v8

    .line 166
    invoke-virtual {v0, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v7

    .line 170
    invoke-static {v8, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v7

    .line 174
    if-eqz v7, :cond_10c

    .line 175
    .line 176
    iget-object v7, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->sourceFamilies:Ljava/util/List;

    .line 177
    .line 178
    iget-object v8, p1, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->sourceFamilies:Ljava/util/List;

    .line 179
    .line 180
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v7

    .line 184
    if-eqz v7, :cond_10c

    .line 185
    .line 186
    const-string v7, "dataPolicy"

    .line 187
    .line 188
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    invoke-virtual {v0, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    if-eqz v0, :cond_10c

    .line 201
    .line 202
    const-string v0, "disk"

    .line 203
    .line 204
    invoke-virtual {v4, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    if-eqz v0, :cond_10c

    .line 217
    .line 218
    if-eqz v5, :cond_10c

    .line 219
    .line 220
    if-eqz v6, :cond_10c

    .line 221
    .line 222
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->getSuperSizes$app()Ljava/util/ArrayList;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 227
    .line 228
    .line 229
    move-result v0

    .line 230
    if-eqz v0, :cond_e8

    .line 231
    .line 232
    goto :goto_10a

    .line 233
    :cond_e8
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    move v1, v2

    .line 238
    :cond_ed
    if-ge v1, v0, :cond_10a

    .line 239
    .line 240
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v3

    .line 244
    add-int/lit8 v1, v1, 0x1

    .line 245
    .line 246
    check-cast v3, Ljava/lang/Number;

    .line 247
    .line 248
    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    .line 249
    .line 250
    .line 251
    move-result-wide v3

    .line 252
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->getSuperSizes$app()Ljava/util/ArrayList;

    .line 253
    .line 254
    .line 255
    move-result-object v5

    .line 256
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 257
    .line 258
    .line 259
    move-result-object v3

    .line 260
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    move-result v3

    .line 264
    if-nez v3, :cond_ed

    .line 265
    .line 266
    goto :goto_10c

    .line 267
    :cond_10a
    :goto_10a
    const/4 p0, 0x1

    .line 268
    return p0

    .line 269
    :cond_10c
    :goto_10c
    return v2
.end method

.method public final compatibleRepairFor$app(Lcom/xuannguyen/cmtoppo/core/EnginePackage;)Z
    .registers 12

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->getRoutingKeys$app()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->getRoutingKeys$app()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_15

    .line 19
    .line 20
    goto/16 :goto_121

    .line 21
    .line 22
    :cond_15
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->familyPackage:Z

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    if-eqz v1, :cond_123

    .line 26
    .line 27
    iget-boolean v1, p1, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->familyPackage:Z

    .line 28
    .line 29
    if-eqz v1, :cond_123

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->getCapacityIndependent$app()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_123

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->getCapacityIndependent$app()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-nez v1, :cond_2c

    .line 42
    .line 43
    goto/16 :goto_123

    .line 44
    .line 45
    :cond_2c
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 46
    .line 47
    const-string v3, "layout"

    .line 48
    .line 49
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    const-string v5, "superStartBytes"

    .line 58
    .line 59
    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    const/4 v7, 0x0

    .line 64
    if-eqz v6, :cond_4a

    .line 65
    .line 66
    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 67
    .line 68
    .line 69
    move-result-wide v8

    .line 70
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    goto :goto_4b

    .line 75
    :cond_4a
    move-object v6, v7

    .line 76
    :goto_4b
    invoke-virtual {v3, v5}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 77
    .line 78
    .line 79
    move-result v8

    .line 80
    if-eqz v8, :cond_5a

    .line 81
    .line 82
    invoke-virtual {v3, v5}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 83
    .line 84
    .line 85
    move-result-wide v8

    .line 86
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    goto :goto_5b

    .line 91
    :cond_5a
    move-object v5, v7

    .line 92
    :goto_5b
    invoke-static {v6, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    const-string v6, "userdataStartBytes"

    .line 97
    .line 98
    invoke-virtual {v4, v6}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 99
    .line 100
    .line 101
    move-result v8

    .line 102
    if-eqz v8, :cond_70

    .line 103
    .line 104
    invoke-virtual {v4, v6}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 105
    .line 106
    .line 107
    move-result-wide v8

    .line 108
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 109
    .line 110
    .line 111
    move-result-object v8

    .line 112
    goto :goto_71

    .line 113
    :cond_70
    move-object v8, v7

    .line 114
    :goto_71
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 115
    .line 116
    .line 117
    move-result v9

    .line 118
    if-eqz v9, :cond_7f

    .line 119
    .line 120
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 121
    .line 122
    .line 123
    move-result-wide v6

    .line 124
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 125
    .line 126
    .line 127
    move-result-object v7

    .line 128
    :cond_7f
    invoke-static {v8, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v6

    .line 132
    iget-object v7, p1, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->projects:Ljava/util/List;

    .line 133
    .line 134
    if-eqz v7, :cond_8e

    .line 135
    .line 136
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 137
    .line 138
    .line 139
    move-result v8

    .line 140
    if-eqz v8, :cond_8e

    .line 141
    .line 142
    goto :goto_a8

    .line 143
    :cond_8e
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 144
    .line 145
    .line 146
    move-result-object v7

    .line 147
    :cond_92
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 148
    .line 149
    .line 150
    move-result v8

    .line 151
    if-eqz v8, :cond_a8

    .line 152
    .line 153
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v8

    .line 157
    check-cast v8, Ljava/lang/String;

    .line 158
    .line 159
    iget-object v9, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->projects:Ljava/util/List;

    .line 160
    .line 161
    invoke-interface {v9, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v8

    .line 165
    if-nez v8, :cond_92

    .line 166
    .line 167
    goto/16 :goto_123

    .line 168
    .line 169
    :cond_a8
    :goto_a8
    const-string v7, "sourceRegion"

    .line 170
    .line 171
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v8

    .line 175
    invoke-virtual {v0, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v7

    .line 179
    invoke-static {v8, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v7

    .line 183
    if-eqz v7, :cond_123

    .line 184
    .line 185
    iget-object v7, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->sourceFamilies:Ljava/util/List;

    .line 186
    .line 187
    iget-object v8, p1, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->sourceFamilies:Ljava/util/List;

    .line 188
    .line 189
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v7

    .line 193
    if-eqz v7, :cond_123

    .line 194
    .line 195
    const-string v7, "dataPolicy"

    .line 196
    .line 197
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v8

    .line 201
    invoke-virtual {v0, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v7

    .line 205
    invoke-static {v8, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v7

    .line 209
    if-eqz v7, :cond_123

    .line 210
    .line 211
    const-string v7, "groupBytes"

    .line 212
    .line 213
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 214
    .line 215
    .line 216
    move-result-wide v8

    .line 217
    invoke-virtual {v0, v7}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 218
    .line 219
    .line 220
    move-result-wide v0

    .line 221
    cmp-long v0, v8, v0

    .line 222
    .line 223
    if-nez v0, :cond_123

    .line 224
    .line 225
    const-string v0, "disk"

    .line 226
    .line 227
    invoke-virtual {v4, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result v0

    .line 239
    if-eqz v0, :cond_123

    .line 240
    .line 241
    if-eqz v5, :cond_123

    .line 242
    .line 243
    if-eqz v6, :cond_123

    .line 244
    .line 245
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->getSuperSizes$app()Ljava/util/ArrayList;

    .line 246
    .line 247
    .line 248
    move-result-object p1

    .line 249
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    if-eqz v0, :cond_ff

    .line 254
    .line 255
    goto :goto_121

    .line 256
    :cond_ff
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 257
    .line 258
    .line 259
    move-result v0

    .line 260
    move v1, v2

    .line 261
    :cond_104
    if-ge v1, v0, :cond_121

    .line 262
    .line 263
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v3

    .line 267
    add-int/lit8 v1, v1, 0x1

    .line 268
    .line 269
    check-cast v3, Ljava/lang/Number;

    .line 270
    .line 271
    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    .line 272
    .line 273
    .line 274
    move-result-wide v3

    .line 275
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->getSuperSizes$app()Ljava/util/ArrayList;

    .line 276
    .line 277
    .line 278
    move-result-object v5

    .line 279
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 280
    .line 281
    .line 282
    move-result-object v3

    .line 283
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    move-result v3

    .line 287
    if-nez v3, :cond_104

    .line 288
    .line 289
    goto :goto_123

    .line 290
    :cond_121
    :goto_121
    const/4 p0, 0x1

    .line 291
    return p0

    .line 292
    :cond_123
    :goto_123
    return v2
.end method

.method public final getCapacityIndependent$app()Z
    .registers 2

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 2
    .line 3
    const-string v0, "layout"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "schema"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    const/4 v0, 0x3

    .line 16
    if-ne p0, v0, :cond_13

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_13
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method public final getPayloadFileKey$app()Ljava/lang/String;
    .registers 1

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->isRawZip()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_9

    .line 6
    .line 7
    const-string p0, "outer.zip"

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_9
    const-string p0, "payload.bin"

    .line 11
    .line 12
    return-object p0
.end method

.method public final getPayloadFileSpec$app()Lorg/json/JSONObject;
    .registers 2

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->files:Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->getPayloadFileKey$app()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public final getRoutingKeys$app()Ljava/util/List;
    .registers 15

    .line 1
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->familyPackage:Z

    .line 2
    .line 3
    const-string v1, "diskBytes"

    .line 4
    .line 5
    const-string v2, "superBytes"

    .line 6
    .line 7
    const-string v3, "dataPolicy"

    .line 8
    .line 9
    const-string v4, "layout"

    .line 10
    .line 11
    iget-object v5, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 12
    .line 13
    if-eqz v0, :cond_76

    .line 14
    .line 15
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    .line 17
    iget-object v6, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->sourceFamilies:Ljava/util/List;

    .line 18
    .line 19
    invoke-static {v6}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 20
    .line 21
    .line 22
    move-result v7

    .line 23
    invoke-direct {v0, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    :goto_1d
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v7

    .line 34
    if-eqz v7, :cond_75

    .line 35
    .line 36
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v7

    .line 40
    check-cast v7, Ljava/lang/String;

    .line 41
    .line 42
    const/4 v12, 0x0

    .line 43
    const/16 v13, 0x3e

    .line 44
    .line 45
    iget-object v8, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->projects:Ljava/util/List;

    .line 46
    .line 47
    const-string v9, ","

    .line 48
    .line 49
    const/4 v10, 0x0

    .line 50
    const/4 v11, 0x0

    .line 51
    invoke-static/range {v8 .. v13}, Lkotlin/collections/CollectionsKt;->joinToString$default(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    const-string v9, "sourceRegion"

    .line 56
    .line 57
    invoke-virtual {v5, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v9

    .line 61
    const-string v10, "family"

    .line 62
    .line 63
    filled-new-array {v10, v8, v9, v7}, [Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v7

    .line 67
    invoke-static {v7}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v8

    .line 71
    const-string v9, "|"

    .line 72
    .line 73
    const/4 v10, 0x0

    .line 74
    invoke-static/range {v8 .. v13}, Lkotlin/collections/CollectionsKt;->joinToString$default(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v7

    .line 78
    invoke-virtual {v5, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v8

    .line 82
    invoke-virtual {v5, v4}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 83
    .line 84
    .line 85
    move-result-object v9

    .line 86
    invoke-virtual {v9, v2}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v9

    .line 90
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v9

    .line 94
    invoke-virtual {v5, v4}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 95
    .line 96
    .line 97
    move-result-object v10

    .line 98
    invoke-virtual {v10, v1}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;)J

    .line 99
    .line 100
    .line 101
    move-result-wide v10

    .line 102
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 103
    .line 104
    .line 105
    move-result-object v10

    .line 106
    filled-new-array {v7, v8, v9, v10}, [Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v7

    .line 110
    invoke-static {v7}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 111
    .line 112
    .line 113
    move-result-object v7

    .line 114
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    goto :goto_1d

    .line 118
    :cond_75
    return-object v0

    .line 119
    :cond_76
    const-string p0, "sourceFingerprint"

    .line 120
    .line 121
    invoke-virtual {v5, p0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    invoke-virtual {v5, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {v5, v4}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    invoke-virtual {v3, v2}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-virtual {v5, v4}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    invoke-virtual {v3, v1}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 146
    .line 147
    .line 148
    move-result-wide v3

    .line 149
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    filled-new-array {p0, v0, v2, v1}, [Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    invoke-static {p0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    invoke-static {p0}, Lkotlin/UnsignedKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    return-object p0
.end method

.method public final getSuperSizes$app()Ljava/util/ArrayList;
    .registers 5

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 2
    .line 3
    const-string v0, "layout"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "superBytes"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    instance-of v0, p0, Lorg/json/JSONArray;

    .line 16
    .line 17
    if-eqz v0, :cond_42

    .line 18
    .line 19
    check-cast p0, Lorg/json/JSONArray;

    .line 20
    .line 21
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-static {v1, v0}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v1, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-static {v0}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    :goto_2a
    move-object v2, v0

    .line 44
    check-cast v2, Lkotlin/ranges/IntProgressionIterator;

    .line 45
    .line 46
    iget-boolean v3, v2, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 47
    .line 48
    if-eqz v3, :cond_41

    .line 49
    .line 50
    invoke-virtual {v2}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    invoke-virtual {p0, v2}, Lorg/json/JSONArray;->getLong(I)J

    .line 55
    .line 56
    .line 57
    move-result-wide v2

    .line 58
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    goto :goto_2a

    .line 66
    :cond_41
    return-object v1

    .line 67
    :cond_42
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    check-cast p0, Ljava/lang/Number;

    .line 71
    .line 72
    invoke-static {p0}, Lkotlin/UnsignedKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    new-instance v0, Ljava/util/ArrayList;

    .line 77
    .line 78
    invoke-static {p0}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 83
    .line 84
    .line 85
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    :goto_58
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-eqz v1, :cond_70

    .line 94
    .line 95
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    check-cast v1, Ljava/lang/Number;

    .line 100
    .line 101
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 102
    .line 103
    .line 104
    move-result-wide v1

    .line 105
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    goto :goto_58

    .line 113
    :cond_70
    return-object v0
.end method

.method public final groupFits(Ljava/util/List;)Z
    .registers 8

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 2
    .line 3
    const-string v1, "groupBytes"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->minOrNull(Ljava/util/List;)Ljava/lang/Comparable;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Ljava/lang/Long;

    .line 14
    .line 15
    if-eqz p1, :cond_33

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 18
    .line 19
    .line 20
    move-result-wide v2

    .line 21
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->isRawZip()Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-eqz p0, :cond_1b

    .line 26
    .line 27
    goto :goto_1f

    .line 28
    :cond_1b
    const-wide/32 p0, 0x400000

    .line 29
    .line 30
    .line 31
    sub-long/2addr v2, p0

    .line 32
    :goto_1f
    const-wide/16 p0, 0x0

    .line 33
    .line 34
    cmp-long v4, v0, p0

    .line 35
    .line 36
    if-lez v4, :cond_33

    .line 37
    .line 38
    const-wide/16 v4, 0x1000

    .line 39
    .line 40
    rem-long v4, v0, v4

    .line 41
    .line 42
    cmp-long p0, v4, p0

    .line 43
    .line 44
    if-nez p0, :cond_33

    .line 45
    .line 46
    cmp-long p0, v0, v2

    .line 47
    .line 48
    if-gtz p0, :cond_33

    .line 49
    .line 50
    const/4 p0, 0x1

    .line 51
    return p0

    .line 52
    :cond_33
    const/4 p0, 0x0

    .line 53
    return p0
.end method

.method public final isRawZip()Z
    .registers 2

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->deliveryFormat:Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "raw_zip"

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

.method public final layoutMatches(JJ)Z
    .registers 12

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 2
    .line 3
    const-string v1, "layout"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "superBytes"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    instance-of v3, v2, Lorg/json/JSONArray;

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    if-eqz v3, :cond_45

    .line 19
    .line 20
    check-cast v2, Lorg/json/JSONArray;

    .line 21
    .line 22
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-static {v4, v1}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    instance-of v3, v1, Ljava/util/Collection;

    .line 31
    .line 32
    if-eqz v3, :cond_2b

    .line 33
    .line 34
    move-object v3, v1

    .line 35
    check-cast v3, Ljava/util/Collection;

    .line 36
    .line 37
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_2b

    .line 42
    .line 43
    goto :goto_5f

    .line 44
    :cond_2b
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    :cond_2f
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-eqz v3, :cond_5f

    .line 53
    .line 54
    move-object v3, v1

    .line 55
    check-cast v3, Lkotlin/ranges/IntProgressionIterator;

    .line 56
    .line 57
    invoke-virtual {v3}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    invoke-virtual {v2, v3}, Lorg/json/JSONArray;->getLong(I)J

    .line 62
    .line 63
    .line 64
    move-result-wide v5

    .line 65
    cmp-long v3, v5, p1

    .line 66
    .line 67
    if-nez v3, :cond_2f

    .line 68
    .line 69
    goto :goto_4d

    .line 70
    :cond_45
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 71
    .line 72
    .line 73
    move-result-wide v1

    .line 74
    cmp-long p1, v1, p1

    .line 75
    .line 76
    if-nez p1, :cond_5f

    .line 77
    .line 78
    :goto_4d
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->getCapacityIndependent$app()Z

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    if-nez p0, :cond_5d

    .line 83
    .line 84
    const-string p0, "diskBytes"

    .line 85
    .line 86
    invoke-virtual {v0, p0}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 87
    .line 88
    .line 89
    move-result-wide p0

    .line 90
    cmp-long p0, p0, p3

    .line 91
    .line 92
    if-nez p0, :cond_5f

    .line 93
    .line 94
    :cond_5d
    const/4 p0, 0x1

    .line 95
    return p0

    .line 96
    :cond_5f
    :goto_5f
    return v4
.end method

.method public final matches(Lcom/xuannguyen/cmtoppo/DeviceInfo;ZLjava/lang/Long;Ljava/lang/Long;)Z
    .registers 10

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lcom/xuannguyen/cmtoppo/DeviceInfo;->fingerprint:Ljava/lang/String;

    .line 5
    .line 6
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->familyPackage:Z

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    if-nez v1, :cond_2c

    .line 10
    .line 11
    if-eqz p3, :cond_27

    .line 12
    .line 13
    if-eqz p4, :cond_27

    .line 14
    .line 15
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    .line 16
    .line 17
    .line 18
    move-result-wide v3

    .line 19
    invoke-virtual {p4}, Ljava/lang/Long;->longValue()J

    .line 20
    .line 21
    .line 22
    move-result-wide p3

    .line 23
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0, p2}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->matches(Ljava/lang/String;Z)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_92

    .line 31
    .line 32
    invoke-virtual {p0, v3, v4, p3, p4}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->layoutMatches(JJ)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-eqz p0, :cond_92

    .line 37
    .line 38
    goto/16 :goto_91

    .line 39
    .line 40
    :cond_27
    invoke-virtual {p0, v0, p2}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->matches(Ljava/lang/String;Z)Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    return p0

    .line 45
    :cond_2c
    iget-object v0, p1, Lcom/xuannguyen/cmtoppo/DeviceInfo;->version:Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->sourceRegionFamily(Ljava/lang/String;)Lkotlin/Pair;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    if-nez v0, :cond_35

    .line 52
    .line 53
    goto :goto_92

    .line 54
    :cond_35
    if-eqz p3, :cond_46

    .line 55
    .line 56
    if-eqz p4, :cond_46

    .line 57
    .line 58
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    .line 59
    .line 60
    .line 61
    move-result-wide v3

    .line 62
    invoke-virtual {p4}, Ljava/lang/Long;->longValue()J

    .line 63
    .line 64
    .line 65
    move-result-wide p3

    .line 66
    invoke-virtual {p0, v3, v4, p3, p4}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->layoutMatches(JJ)Z

    .line 67
    .line 68
    .line 69
    move-result p3

    .line 70
    goto :goto_58

    .line 71
    :cond_46
    if-eqz p3, :cond_57

    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->getCapacityIndependent$app()Z

    .line 74
    .line 75
    .line 76
    move-result p4

    .line 77
    if-eqz p4, :cond_57

    .line 78
    .line 79
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->admittedSuperBytes()Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object p4

    .line 83
    invoke-interface {p4, p3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result p3

    .line 87
    goto :goto_58

    .line 88
    :cond_57
    move p3, v2

    .line 89
    :goto_58
    iget-object p4, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->projects:Ljava/util/List;

    .line 90
    .line 91
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/DeviceInfo;->projectId:Ljava/lang/String;

    .line 92
    .line 93
    invoke-interface {p4, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    if-eqz p1, :cond_92

    .line 98
    .line 99
    const-string p1, "sourceRegion"

    .line 100
    .line 101
    iget-object p4, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    .line 102
    .line 103
    invoke-virtual {p4, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    iget-object v1, v0, Lkotlin/Pair;->first:Ljava/lang/Object;

    .line 108
    .line 109
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    if-eqz p1, :cond_92

    .line 114
    .line 115
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->sourceFamilies:Ljava/util/List;

    .line 116
    .line 117
    iget-object p1, v0, Lkotlin/Pair;->second:Ljava/lang/Object;

    .line 118
    .line 119
    invoke-interface {p0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result p0

    .line 123
    if-eqz p0, :cond_92

    .line 124
    .line 125
    const-string p0, "dataPolicy"

    .line 126
    .line 127
    invoke-virtual {p4, p0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    if-eqz p2, :cond_87

    .line 132
    .line 133
    const-string p1, "wipe"

    .line 134
    .line 135
    goto :goto_89

    .line 136
    :cond_87
    const-string p1, "keep"

    .line 137
    .line 138
    :goto_89
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result p0

    .line 142
    if-eqz p0, :cond_92

    .line 143
    .line 144
    if-eqz p3, :cond_92

    .line 145
    .line 146
    :goto_91
    return v2

    .line 147
    :cond_92
    :goto_92
    const/4 p0, 0x0

    .line 148
    return p0
.end method

.method public final matches(Ljava/lang/String;Z)Z
    .registers 4

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->familyPackage:Z

    if-nez v0, :cond_2a

    const-string v0, "sourceFingerprint"

    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->selector:Lorg/json/JSONObject;

    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2a

    const-string p1, "dataPolicy"

    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    if-eqz p2, :cond_20

    const-string p1, "wipe"

    goto :goto_22

    :cond_20
    const-string p1, "keep"

    :goto_22
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_2a

    const/4 p0, 0x1

    return p0

    :cond_2a
    const/4 p0, 0x0

    return p0
.end method

.method public final stagedFileName$app(Ljava/lang/String;)Ljava/lang/String;
    .registers 3

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->isRawZip()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_1f

    .line 9
    .line 10
    const-string v0, "outer.zip"

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1f

    .line 17
    .line 18
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->vivoPackage:Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;

    .line 19
    .line 20
    if-eqz p0, :cond_18

    .line 21
    .line 22
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/VivoPackageSpec;->outerZipFilename:Ljava/lang/String;

    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_18
    const-string p0, "Required value was null."

    .line 26
    .line 27
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const/4 p0, 0x0

    .line 31
    return-object p0

    .line 32
    :cond_1f
    return-object p1
.end method
