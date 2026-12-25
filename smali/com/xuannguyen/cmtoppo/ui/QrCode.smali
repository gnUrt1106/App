###### Class com.xuannguyen.cmtoppo.ui.QrCode (com.xuannguyen.cmtoppo.ui.QrCode)
.class public final Lcom/xuannguyen/cmtoppo/ui/QrCode;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# static fields
.field public static final SPECS:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .registers 10

    .line 1
    new-instance v0, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    const/4 v2, 0x1

    .line 5
    const/16 v3, 0x1a

    .line 6
    .line 7
    invoke-direct {v0, v2, v3, v1, v2}, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;-><init>(IIII)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;

    .line 11
    .line 12
    const/16 v4, 0x2c

    .line 13
    .line 14
    const/16 v5, 0xa

    .line 15
    .line 16
    const/4 v6, 0x2

    .line 17
    invoke-direct {v1, v6, v4, v5, v2}, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;-><init>(IIII)V

    .line 18
    .line 19
    .line 20
    move v4, v2

    .line 21
    new-instance v2, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;

    .line 22
    .line 23
    const/16 v5, 0x46

    .line 24
    .line 25
    const/16 v7, 0xf

    .line 26
    .line 27
    const/4 v8, 0x3

    .line 28
    invoke-direct {v2, v8, v5, v7, v4}, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;-><init>(IIII)V

    .line 29
    .line 30
    .line 31
    move v5, v3

    .line 32
    new-instance v3, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;

    .line 33
    .line 34
    const/16 v7, 0x64

    .line 35
    .line 36
    const/16 v8, 0x14

    .line 37
    .line 38
    const/4 v9, 0x4

    .line 39
    invoke-direct {v3, v9, v7, v8, v4}, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;-><init>(IIII)V

    .line 40
    .line 41
    .line 42
    move v7, v4

    .line 43
    new-instance v4, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;

    .line 44
    .line 45
    const/4 v8, 0x5

    .line 46
    const/16 v9, 0x86

    .line 47
    .line 48
    invoke-direct {v4, v8, v9, v5, v7}, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;-><init>(IIII)V

    .line 49
    .line 50
    .line 51
    new-instance v5, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;

    .line 52
    .line 53
    const/16 v7, 0xac

    .line 54
    .line 55
    const/16 v8, 0x12

    .line 56
    .line 57
    const/4 v9, 0x6

    .line 58
    invoke-direct {v5, v9, v7, v8, v6}, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;-><init>(IIII)V

    .line 59
    .line 60
    .line 61
    filled-new-array/range {v0 .. v5}, [Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    sput-object v0, Lcom/xuannguyen/cmtoppo/ui/QrCode;->SPECS:Ljava/util/List;

    .line 70
    .line 71
    return-void
.end method

.method public static bitmap$default(Ljava/lang/String;)Landroid/graphics/Bitmap;
    .registers 28

    .line 1
    sget-object v0, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    array-length v1, v0

    .line 13
    const/4 v3, 0x4

    .line 14
    const/4 v5, 0x0

    .line 15
    if-nez v1, :cond_17

    .line 16
    .line 17
    :goto_10
    move/from16 v16, v3

    .line 18
    .line 19
    const/16 p0, 0x0

    .line 20
    .line 21
    const/4 v5, 0x0

    .line 22
    goto/16 :goto_3f0

    .line 23
    .line 24
    :cond_17
    sget-object v1, Lcom/xuannguyen/cmtoppo/ui/QrCode;->SPECS:Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    :cond_1d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    const/4 v7, 0x2

    .line 35
    if-eqz v6, :cond_38

    .line 36
    .line 37
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    move-object v8, v6

    .line 42
    check-cast v8, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;

    .line 43
    .line 44
    array-length v9, v0

    .line 45
    add-int/2addr v9, v7

    .line 46
    iget-short v10, v8, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->totalCodewords:S

    .line 47
    .line 48
    iget-byte v11, v8, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->ecPerBlock:B

    .line 49
    .line 50
    iget-byte v8, v8, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->blocks:B

    .line 51
    .line 52
    mul-int/2addr v11, v8

    .line 53
    sub-int/2addr v10, v11

    .line 54
    if-gt v9, v10, :cond_1d

    .line 55
    .line 56
    goto :goto_39

    .line 57
    :cond_38
    const/4 v6, 0x0

    .line 58
    :goto_39
    check-cast v6, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;

    .line 59
    .line 60
    if-nez v6, :cond_3e

    .line 61
    .line 62
    goto :goto_10

    .line 63
    :cond_3e
    iget-byte v1, v6, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->version:B

    .line 64
    .line 65
    iget-short v8, v6, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->totalCodewords:S

    .line 66
    .line 67
    iget-byte v9, v6, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->ecPerBlock:B

    .line 68
    .line 69
    iget-byte v6, v6, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->blocks:B

    .line 70
    .line 71
    mul-int v10, v9, v6

    .line 72
    .line 73
    sub-int v10, v8, v10

    .line 74
    .line 75
    new-instance v11, Ljava/util/ArrayList;

    .line 76
    .line 77
    mul-int/lit8 v12, v10, 0x8

    .line 78
    .line 79
    invoke-direct {v11, v12}, Ljava/util/ArrayList;-><init>(I)V

    .line 80
    .line 81
    .line 82
    invoke-static {v11, v3, v3}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->encodeMatrix$pushBits(Ljava/util/ArrayList;II)V

    .line 83
    .line 84
    .line 85
    array-length v13, v0

    .line 86
    const/16 v14, 0x8

    .line 87
    .line 88
    invoke-static {v11, v13, v14}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->encodeMatrix$pushBits(Ljava/util/ArrayList;II)V

    .line 89
    .line 90
    .line 91
    array-length v13, v0

    .line 92
    move v15, v5

    .line 93
    :goto_5c
    if-ge v15, v13, :cond_6a

    .line 94
    .line 95
    const/16 p0, 0x0

    .line 96
    .line 97
    aget-byte v4, v0, v15

    .line 98
    .line 99
    and-int/lit16 v4, v4, 0xff

    .line 100
    .line 101
    invoke-static {v11, v4, v14}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->encodeMatrix$pushBits(Ljava/util/ArrayList;II)V

    .line 102
    .line 103
    .line 104
    add-int/lit8 v15, v15, 0x1

    .line 105
    .line 106
    goto :goto_5c

    .line 107
    :cond_6a
    const/16 p0, 0x0

    .line 108
    .line 109
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    sub-int/2addr v12, v0

    .line 114
    invoke-static {v3, v12}, Ljava/lang/Math;->min(II)I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    move v4, v5

    .line 119
    :goto_76
    if-ge v4, v0, :cond_80

    .line 120
    .line 121
    sget-object v12, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 122
    .line 123
    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    add-int/lit8 v4, v4, 0x1

    .line 127
    .line 128
    goto :goto_76

    .line 129
    :cond_80
    :goto_80
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    rem-int/2addr v0, v14

    .line 134
    if-eqz v0, :cond_8d

    .line 135
    .line 136
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 137
    .line 138
    invoke-virtual {v11, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    goto :goto_80

    .line 142
    :cond_8d
    new-array v0, v10, [B

    .line 143
    .line 144
    move v4, v5

    .line 145
    move v12, v4

    .line 146
    :goto_91
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 147
    .line 148
    .line 149
    move-result v13

    .line 150
    if-ge v4, v13, :cond_be

    .line 151
    .line 152
    move v13, v5

    .line 153
    move v15, v13

    .line 154
    :goto_99
    if-ge v13, v14, :cond_b1

    .line 155
    .line 156
    shl-int/lit8 v15, v15, 0x1

    .line 157
    .line 158
    move/from16 v16, v3

    .line 159
    .line 160
    add-int v3, v4, v13

    .line 161
    .line 162
    invoke-virtual {v11, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    check-cast v3, Ljava/lang/Boolean;

    .line 167
    .line 168
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 169
    .line 170
    .line 171
    move-result v3

    .line 172
    or-int/2addr v15, v3

    .line 173
    add-int/lit8 v13, v13, 0x1

    .line 174
    .line 175
    move/from16 v3, v16

    .line 176
    .line 177
    goto :goto_99

    .line 178
    :cond_b1
    move/from16 v16, v3

    .line 179
    .line 180
    add-int/lit8 v3, v12, 0x1

    .line 181
    .line 182
    int-to-byte v13, v15

    .line 183
    aput-byte v13, v0, v12

    .line 184
    .line 185
    add-int/lit8 v4, v4, 0x8

    .line 186
    .line 187
    move v12, v3

    .line 188
    move/from16 v3, v16

    .line 189
    .line 190
    goto :goto_91

    .line 191
    :cond_be
    move/from16 v16, v3

    .line 192
    .line 193
    const/4 v3, 0x1

    .line 194
    move v4, v3

    .line 195
    :goto_c2
    if-ge v12, v10, :cond_d4

    .line 196
    .line 197
    add-int/lit8 v11, v12, 0x1

    .line 198
    .line 199
    if-eqz v4, :cond_cb

    .line 200
    .line 201
    const/16 v13, 0xec

    .line 202
    .line 203
    goto :goto_cd

    .line 204
    :cond_cb
    const/16 v13, 0x11

    .line 205
    .line 206
    :goto_cd
    int-to-byte v13, v13

    .line 207
    aput-byte v13, v0, v12

    .line 208
    .line 209
    xor-int/lit8 v4, v4, 0x1

    .line 210
    .line 211
    move v12, v11

    .line 212
    goto :goto_c2

    .line 213
    :cond_d4
    new-array v4, v8, [B

    .line 214
    .line 215
    if-ne v6, v3, :cond_e4

    .line 216
    .line 217
    invoke-static {v0, v5, v4, v5, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 218
    .line 219
    .line 220
    invoke-static {v9, v0}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->reedSolomonRemainder(I[B)[B

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    array-length v6, v0

    .line 225
    invoke-static {v0, v5, v4, v10, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 226
    .line 227
    .line 228
    goto :goto_133

    .line 229
    :cond_e4
    div-int/2addr v10, v6

    .line 230
    new-array v11, v6, [[B

    .line 231
    .line 232
    move v12, v5

    .line 233
    :goto_e8
    if-ge v12, v6, :cond_f8

    .line 234
    .line 235
    mul-int v13, v12, v10

    .line 236
    .line 237
    add-int/lit8 v15, v12, 0x1

    .line 238
    .line 239
    mul-int v2, v15, v10

    .line 240
    .line 241
    invoke-static {v13, v2, v0}, Lkotlin/collections/ArraysKt;->copyOfRange(II[B)[B

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    aput-object v2, v11, v12

    .line 246
    .line 247
    move v12, v15

    .line 248
    goto :goto_e8

    .line 249
    :cond_f8
    new-array v0, v6, [[B

    .line 250
    .line 251
    move v2, v5

    .line 252
    :goto_fb
    if-ge v2, v6, :cond_108

    .line 253
    .line 254
    aget-object v12, v11, v2

    .line 255
    .line 256
    invoke-static {v9, v12}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->reedSolomonRemainder(I[B)[B

    .line 257
    .line 258
    .line 259
    move-result-object v12

    .line 260
    aput-object v12, v0, v2

    .line 261
    .line 262
    add-int/lit8 v2, v2, 0x1

    .line 263
    .line 264
    goto :goto_fb

    .line 265
    :cond_108
    move v2, v5

    .line 266
    move v12, v2

    .line 267
    :goto_10a
    if-ge v2, v10, :cond_11e

    .line 268
    .line 269
    move v13, v5

    .line 270
    :goto_10d
    if-ge v13, v6, :cond_11b

    .line 271
    .line 272
    add-int/lit8 v15, v12, 0x1

    .line 273
    .line 274
    aget-object v18, v11, v13

    .line 275
    .line 276
    aget-byte v18, v18, v2

    .line 277
    .line 278
    aput-byte v18, v4, v12

    .line 279
    .line 280
    add-int/lit8 v13, v13, 0x1

    .line 281
    .line 282
    move v12, v15

    .line 283
    goto :goto_10d

    .line 284
    :cond_11b
    add-int/lit8 v2, v2, 0x1

    .line 285
    .line 286
    goto :goto_10a

    .line 287
    :cond_11e
    move v2, v5

    .line 288
    :goto_11f
    if-ge v2, v9, :cond_133

    .line 289
    .line 290
    move v10, v5

    .line 291
    :goto_122
    if-ge v10, v6, :cond_130

    .line 292
    .line 293
    add-int/lit8 v11, v12, 0x1

    .line 294
    .line 295
    aget-object v13, v0, v10

    .line 296
    .line 297
    aget-byte v13, v13, v2

    .line 298
    .line 299
    aput-byte v13, v4, v12

    .line 300
    .line 301
    add-int/lit8 v10, v10, 0x1

    .line 302
    .line 303
    move v12, v11

    .line 304
    goto :goto_122

    .line 305
    :cond_130
    add-int/lit8 v2, v2, 0x1

    .line 306
    .line 307
    goto :goto_11f

    .line 308
    :cond_133
    :goto_133
    mul-int/lit8 v0, v1, 0x4

    .line 309
    .line 310
    add-int/lit8 v2, v0, 0x11

    .line 311
    .line 312
    new-array v6, v2, [[Z

    .line 313
    .line 314
    move v9, v5

    .line 315
    :goto_13a
    if-ge v9, v2, :cond_143

    .line 316
    .line 317
    new-array v10, v2, [Z

    .line 318
    .line 319
    aput-object v10, v6, v9

    .line 320
    .line 321
    add-int/lit8 v9, v9, 0x1

    .line 322
    .line 323
    goto :goto_13a

    .line 324
    :cond_143
    new-array v9, v2, [[Z

    .line 325
    .line 326
    move v10, v5

    .line 327
    :goto_146
    if-ge v10, v2, :cond_14f

    .line 328
    .line 329
    new-array v11, v2, [Z

    .line 330
    .line 331
    aput-object v11, v9, v10

    .line 332
    .line 333
    add-int/lit8 v10, v10, 0x1

    .line 334
    .line 335
    goto :goto_146

    .line 336
    :cond_14f
    invoke-static {v2, v6, v9, v5, v5}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->encodeMatrix$drawFinder(I[[Z[[ZII)V

    .line 337
    .line 338
    .line 339
    add-int/lit8 v10, v0, 0xa

    .line 340
    .line 341
    invoke-static {v2, v6, v9, v5, v10}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->encodeMatrix$drawFinder(I[[Z[[ZII)V

    .line 342
    .line 343
    .line 344
    invoke-static {v2, v6, v9, v10, v5}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->encodeMatrix$drawFinder(I[[Z[[ZII)V

    .line 345
    .line 346
    .line 347
    add-int/lit8 v11, v0, 0x9

    .line 348
    .line 349
    move v12, v14

    .line 350
    :goto_15d
    if-ge v12, v11, :cond_18c

    .line 351
    .line 352
    rem-int/lit8 v13, v12, 0x2

    .line 353
    .line 354
    if-nez v13, :cond_166

    .line 355
    .line 356
    move/from16 v23, v3

    .line 357
    .line 358
    goto :goto_168

    .line 359
    :cond_166
    move/from16 v23, v5

    .line 360
    .line 361
    :goto_168
    const/16 v21, 0x6

    .line 362
    .line 363
    move/from16 v18, v2

    .line 364
    .line 365
    move-object/from16 v19, v6

    .line 366
    .line 367
    move-object/from16 v20, v9

    .line 368
    .line 369
    move/from16 v22, v12

    .line 370
    .line 371
    invoke-static/range {v18 .. v23}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->encodeMatrix$setFunc(I[[Z[[ZIIZ)V

    .line 372
    .line 373
    .line 374
    move/from16 v21, v22

    .line 375
    .line 376
    if-nez v13, :cond_17c

    .line 377
    .line 378
    move/from16 v23, v3

    .line 379
    .line 380
    goto :goto_17e

    .line 381
    :cond_17c
    move/from16 v23, v5

    .line 382
    .line 383
    :goto_17e
    const/16 v22, 0x6

    .line 384
    .line 385
    invoke-static/range {v18 .. v23}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->encodeMatrix$setFunc(I[[Z[[ZIIZ)V

    .line 386
    .line 387
    .line 388
    add-int/lit8 v12, v21, 0x1

    .line 389
    .line 390
    move/from16 v2, v18

    .line 391
    .line 392
    move-object/from16 v6, v19

    .line 393
    .line 394
    move-object/from16 v9, v20

    .line 395
    .line 396
    goto :goto_15d

    .line 397
    :cond_18c
    move/from16 v18, v2

    .line 398
    .line 399
    move-object/from16 v19, v6

    .line 400
    .line 401
    move-object/from16 v20, v9

    .line 402
    .line 403
    const/4 v2, 0x3

    .line 404
    if-lt v1, v7, :cond_1bc

    .line 405
    .line 406
    const/4 v1, -0x2

    .line 407
    move v6, v1

    .line 408
    :goto_197
    if-ge v6, v2, :cond_1bc

    .line 409
    .line 410
    move v9, v1

    .line 411
    :goto_19a
    if-ge v9, v2, :cond_1b9

    .line 412
    .line 413
    invoke-static {v6}, Ljava/lang/Math;->abs(I)I

    .line 414
    .line 415
    .line 416
    move-result v12

    .line 417
    invoke-static {v9}, Ljava/lang/Math;->abs(I)I

    .line 418
    .line 419
    .line 420
    move-result v13

    .line 421
    invoke-static {v12, v13}, Ljava/lang/Math;->max(II)I

    .line 422
    .line 423
    .line 424
    move-result v12

    .line 425
    add-int v21, v10, v6

    .line 426
    .line 427
    add-int v22, v10, v9

    .line 428
    .line 429
    if-eq v12, v3, :cond_1b1

    .line 430
    .line 431
    move/from16 v23, v3

    .line 432
    .line 433
    goto :goto_1b3

    .line 434
    :cond_1b1
    move/from16 v23, v5

    .line 435
    .line 436
    :goto_1b3
    invoke-static/range {v18 .. v23}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->encodeMatrix$setFunc(I[[Z[[ZIIZ)V

    .line 437
    .line 438
    .line 439
    add-int/lit8 v9, v9, 0x1

    .line 440
    .line 441
    goto :goto_19a

    .line 442
    :cond_1b9
    add-int/lit8 v6, v6, 0x1

    .line 443
    .line 444
    goto :goto_197

    .line 445
    :cond_1bc
    move v1, v5

    .line 446
    :goto_1bd
    const/4 v6, 0x6

    .line 447
    const/16 v9, 0x9

    .line 448
    .line 449
    if-ge v1, v9, :cond_1da

    .line 450
    .line 451
    if-eq v1, v6, :cond_1d5

    .line 452
    .line 453
    const/16 v21, 0x8

    .line 454
    .line 455
    const/16 v23, 0x0

    .line 456
    .line 457
    move/from16 v22, v1

    .line 458
    .line 459
    invoke-static/range {v18 .. v23}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->encodeMatrix$setFunc(I[[Z[[ZIIZ)V

    .line 460
    .line 461
    .line 462
    move/from16 v21, v22

    .line 463
    .line 464
    const/16 v22, 0x8

    .line 465
    .line 466
    invoke-static/range {v18 .. v23}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->encodeMatrix$setFunc(I[[Z[[ZIIZ)V

    .line 467
    .line 468
    .line 469
    goto :goto_1d7

    .line 470
    :cond_1d5
    move/from16 v21, v1

    .line 471
    .line 472
    :goto_1d7
    add-int/lit8 v1, v21, 0x1

    .line 473
    .line 474
    goto :goto_1bd

    .line 475
    :cond_1da
    move v1, v5

    .line 476
    :goto_1db
    if-ge v1, v14, :cond_1eb

    .line 477
    .line 478
    add-int/lit8 v12, v0, 0x10

    .line 479
    .line 480
    sub-int v22, v12, v1

    .line 481
    .line 482
    const/16 v23, 0x0

    .line 483
    .line 484
    const/16 v21, 0x8

    .line 485
    .line 486
    invoke-static/range {v18 .. v23}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->encodeMatrix$setFunc(I[[Z[[ZIIZ)V

    .line 487
    .line 488
    .line 489
    add-int/lit8 v1, v1, 0x1

    .line 490
    .line 491
    goto :goto_1db

    .line 492
    :cond_1eb
    move v1, v5

    .line 493
    :goto_1ec
    const/4 v12, 0x7

    .line 494
    if-ge v1, v12, :cond_1fb

    .line 495
    .line 496
    add-int v21, v10, v1

    .line 497
    .line 498
    const/16 v22, 0x8

    .line 499
    .line 500
    const/16 v23, 0x0

    .line 501
    .line 502
    invoke-static/range {v18 .. v23}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->encodeMatrix$setFunc(I[[Z[[ZIIZ)V

    .line 503
    .line 504
    .line 505
    add-int/lit8 v1, v1, 0x1

    .line 506
    .line 507
    goto :goto_1ec

    .line 508
    :cond_1fb
    const/16 v22, 0x8

    .line 509
    .line 510
    const/16 v23, 0x1

    .line 511
    .line 512
    move/from16 v21, v11

    .line 513
    .line 514
    invoke-static/range {v18 .. v23}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->encodeMatrix$setFunc(I[[Z[[ZIIZ)V

    .line 515
    .line 516
    .line 517
    move/from16 v1, v18

    .line 518
    .line 519
    mul-int/2addr v8, v14

    .line 520
    add-int/lit8 v10, v0, 0x10

    .line 521
    .line 522
    move/from16 v18, v2

    .line 523
    .line 524
    move v13, v3

    .line 525
    move v15, v5

    .line 526
    move v11, v10

    .line 527
    :goto_20e
    const/4 v2, 0x5

    .line 528
    if-lt v11, v3, :cond_280

    .line 529
    .line 530
    if-ne v11, v6, :cond_214

    .line 531
    .line 532
    move v11, v2

    .line 533
    :cond_214
    if-eqz v13, :cond_21f

    .line 534
    .line 535
    new-instance v2, Lkotlin/ranges/IntProgression;

    .line 536
    .line 537
    move/from16 v22, v3

    .line 538
    .line 539
    const/4 v3, -0x1

    .line 540
    invoke-direct {v2, v10, v5, v3}, Lkotlin/ranges/IntProgression;-><init>(III)V

    .line 541
    .line 542
    .line 543
    goto :goto_225

    .line 544
    :cond_21f
    move/from16 v22, v3

    .line 545
    .line 546
    invoke-static {v5, v1}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 547
    .line 548
    .line 549
    move-result-object v2

    .line 550
    :goto_225
    iget v3, v2, Lkotlin/ranges/IntProgression;->first:I

    .line 551
    .line 552
    iget v5, v2, Lkotlin/ranges/IntProgression;->last:I

    .line 553
    .line 554
    iget v2, v2, Lkotlin/ranges/IntProgression;->step:I

    .line 555
    .line 556
    if-lez v2, :cond_22f

    .line 557
    .line 558
    if-le v3, v5, :cond_233

    .line 559
    .line 560
    :cond_22f
    if-gez v2, :cond_272

    .line 561
    .line 562
    if-gt v5, v3, :cond_272

    .line 563
    .line 564
    :cond_233
    :goto_233
    const/4 v9, 0x0

    .line 565
    :goto_234
    if-ge v9, v7, :cond_268

    .line 566
    .line 567
    sub-int v24, v11, v9

    .line 568
    .line 569
    aget-object v25, v20, v3

    .line 570
    .line 571
    aget-boolean v25, v25, v24

    .line 572
    .line 573
    if-nez v25, :cond_261

    .line 574
    .line 575
    if-ge v15, v8, :cond_257

    .line 576
    .line 577
    ushr-int/lit8 v25, v15, 0x3

    .line 578
    .line 579
    move/from16 v26, v7

    .line 580
    .line 581
    aget-byte v7, v4, v25

    .line 582
    .line 583
    and-int/lit16 v7, v7, 0xff

    .line 584
    .line 585
    and-int/lit8 v25, v15, 0x7

    .line 586
    .line 587
    rsub-int/lit8 v25, v25, 0x7

    .line 588
    .line 589
    ushr-int v7, v7, v25

    .line 590
    .line 591
    and-int/lit8 v7, v7, 0x1

    .line 592
    .line 593
    if-eqz v7, :cond_255

    .line 594
    .line 595
    move/from16 v7, v22

    .line 596
    .line 597
    goto :goto_25a

    .line 598
    :cond_255
    :goto_255
    const/4 v7, 0x0

    .line 599
    goto :goto_25a

    .line 600
    :cond_257
    move/from16 v26, v7

    .line 601
    .line 602
    goto :goto_255

    .line 603
    :goto_25a
    aget-object v25, v19, v3

    .line 604
    .line 605
    aput-boolean v7, v25, v24

    .line 606
    .line 607
    add-int/lit8 v15, v15, 0x1

    .line 608
    .line 609
    goto :goto_263

    .line 610
    :cond_261
    move/from16 v26, v7

    .line 611
    .line 612
    :goto_263
    add-int/lit8 v9, v9, 0x1

    .line 613
    .line 614
    move/from16 v7, v26

    .line 615
    .line 616
    goto :goto_234

    .line 617
    :cond_268
    move/from16 v26, v7

    .line 618
    .line 619
    if-eq v3, v5, :cond_274

    .line 620
    .line 621
    add-int/2addr v3, v2

    .line 622
    move/from16 v7, v26

    .line 623
    .line 624
    const/16 v9, 0x9

    .line 625
    .line 626
    goto :goto_233

    .line 627
    :cond_272
    move/from16 v26, v7

    .line 628
    .line 629
    :cond_274
    xor-int/lit8 v13, v13, 0x1

    .line 630
    .line 631
    add-int/lit8 v11, v11, -0x2

    .line 632
    .line 633
    move/from16 v3, v22

    .line 634
    .line 635
    move/from16 v7, v26

    .line 636
    .line 637
    const/4 v5, 0x0

    .line 638
    const/16 v9, 0x9

    .line 639
    .line 640
    goto :goto_20e

    .line 641
    :cond_280
    move/from16 v22, v3

    .line 642
    .line 643
    move/from16 v26, v7

    .line 644
    .line 645
    const v3, 0x7fffffff

    .line 646
    .line 647
    .line 648
    move-object/from16 v5, p0

    .line 649
    .line 650
    const/4 v4, 0x0

    .line 651
    :goto_28a
    if-ge v4, v14, :cond_3f0

    .line 652
    .line 653
    new-array v7, v1, [[Z

    .line 654
    .line 655
    const/4 v8, 0x0

    .line 656
    :goto_28f
    if-ge v8, v1, :cond_29c

    .line 657
    .line 658
    aget-object v9, v19, v8

    .line 659
    .line 660
    invoke-virtual {v9}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 661
    .line 662
    .line 663
    move-result-object v9

    .line 664
    aput-object v9, v7, v8

    .line 665
    .line 666
    add-int/lit8 v8, v8, 0x1

    .line 667
    .line 668
    goto :goto_28f

    .line 669
    :cond_29c
    const/4 v8, 0x0

    .line 670
    :goto_29d
    if-ge v8, v1, :cond_2fe

    .line 671
    .line 672
    const/4 v9, 0x0

    .line 673
    :goto_2a0
    if-ge v9, v1, :cond_2fb

    .line 674
    .line 675
    aget-object v11, v20, v8

    .line 676
    .line 677
    aget-boolean v11, v11, v9

    .line 678
    .line 679
    if-nez v11, :cond_2f8

    .line 680
    .line 681
    packed-switch v4, :pswitch_data_444

    .line 682
    .line 683
    .line 684
    add-int v11, v8, v9

    .line 685
    .line 686
    rem-int/lit8 v11, v11, 0x2

    .line 687
    .line 688
    mul-int v13, v8, v9

    .line 689
    .line 690
    rem-int/lit8 v13, v13, 0x3

    .line 691
    .line 692
    add-int/2addr v13, v11

    .line 693
    rem-int/lit8 v13, v13, 0x2

    .line 694
    .line 695
    if-nez v13, :cond_2f8

    .line 696
    .line 697
    goto :goto_2f0

    .line 698
    :pswitch_2b9
    mul-int v11, v8, v9

    .line 699
    .line 700
    rem-int/lit8 v13, v11, 0x2

    .line 701
    .line 702
    rem-int/lit8 v11, v11, 0x3

    .line 703
    .line 704
    add-int/2addr v11, v13

    .line 705
    rem-int/lit8 v11, v11, 0x2

    .line 706
    .line 707
    if-nez v11, :cond_2f8

    .line 708
    .line 709
    goto :goto_2f0

    .line 710
    :pswitch_2c5
    mul-int v11, v8, v9

    .line 711
    .line 712
    rem-int/lit8 v13, v11, 0x2

    .line 713
    .line 714
    rem-int/lit8 v11, v11, 0x3

    .line 715
    .line 716
    add-int/2addr v11, v13

    .line 717
    if-nez v11, :cond_2f8

    .line 718
    .line 719
    goto :goto_2f0

    .line 720
    :pswitch_2cf
    div-int/lit8 v11, v8, 0x2

    .line 721
    .line 722
    div-int/lit8 v13, v9, 0x3

    .line 723
    .line 724
    add-int/2addr v13, v11

    .line 725
    rem-int/lit8 v13, v13, 0x2

    .line 726
    .line 727
    if-nez v13, :cond_2f8

    .line 728
    .line 729
    goto :goto_2f0

    .line 730
    :pswitch_2d9
    add-int v11, v8, v9

    .line 731
    .line 732
    rem-int/lit8 v11, v11, 0x3

    .line 733
    .line 734
    if-nez v11, :cond_2f8

    .line 735
    .line 736
    goto :goto_2f0

    .line 737
    :pswitch_2e0
    rem-int/lit8 v11, v9, 0x3

    .line 738
    .line 739
    if-nez v11, :cond_2f8

    .line 740
    .line 741
    goto :goto_2f0

    .line 742
    :pswitch_2e5
    rem-int/lit8 v11, v8, 0x2

    .line 743
    .line 744
    if-nez v11, :cond_2f8

    .line 745
    .line 746
    goto :goto_2f0

    .line 747
    :pswitch_2ea
    add-int v11, v8, v9

    .line 748
    .line 749
    rem-int/lit8 v11, v11, 0x2

    .line 750
    .line 751
    if-nez v11, :cond_2f8

    .line 752
    .line 753
    :goto_2f0
    aget-object v11, v7, v8

    .line 754
    .line 755
    aget-boolean v13, v11, v9

    .line 756
    .line 757
    xor-int/lit8 v13, v13, 0x1

    .line 758
    .line 759
    aput-boolean v13, v11, v9

    .line 760
    .line 761
    :cond_2f8
    add-int/lit8 v9, v9, 0x1

    .line 762
    .line 763
    goto :goto_2a0

    .line 764
    :cond_2fb
    add-int/lit8 v8, v8, 0x1

    .line 765
    .line 766
    goto :goto_29d

    .line 767
    :cond_2fe
    or-int/lit8 v8, v4, 0x8

    .line 768
    .line 769
    move v11, v8

    .line 770
    const/4 v9, 0x0

    .line 771
    :goto_302
    const/16 v13, 0xa

    .line 772
    .line 773
    if-ge v9, v13, :cond_310

    .line 774
    .line 775
    shl-int/lit8 v13, v11, 0x1

    .line 776
    .line 777
    ushr-int/lit8 v11, v11, 0x9

    .line 778
    .line 779
    mul-int/lit16 v11, v11, 0x537

    .line 780
    .line 781
    xor-int/2addr v11, v13

    .line 782
    add-int/lit8 v9, v9, 0x1

    .line 783
    .line 784
    goto :goto_302

    .line 785
    :cond_310
    shl-int/lit8 v8, v8, 0xa

    .line 786
    .line 787
    or-int/2addr v8, v11

    .line 788
    xor-int/lit16 v8, v8, 0x5412

    .line 789
    .line 790
    const/4 v9, 0x0

    .line 791
    :goto_316
    if-ge v9, v6, :cond_323

    .line 792
    .line 793
    aget-object v11, v7, v9

    .line 794
    .line 795
    invoke-static {v8, v9}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->drawFormatBits$bit(II)Z

    .line 796
    .line 797
    .line 798
    move-result v13

    .line 799
    aput-boolean v13, v11, v14

    .line 800
    .line 801
    add-int/lit8 v9, v9, 0x1

    .line 802
    .line 803
    goto :goto_316

    .line 804
    :cond_323
    aget-object v9, v7, v12

    .line 805
    .line 806
    invoke-static {v8, v6}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->drawFormatBits$bit(II)Z

    .line 807
    .line 808
    .line 809
    move-result v11

    .line 810
    aput-boolean v11, v9, v14

    .line 811
    .line 812
    aget-object v9, v7, v14

    .line 813
    .line 814
    invoke-static {v8, v12}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->drawFormatBits$bit(II)Z

    .line 815
    .line 816
    .line 817
    move-result v11

    .line 818
    aput-boolean v11, v9, v14

    .line 819
    .line 820
    aget-object v9, v7, v14

    .line 821
    .line 822
    invoke-static {v8, v14}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->drawFormatBits$bit(II)Z

    .line 823
    .line 824
    .line 825
    move-result v11

    .line 826
    aput-boolean v11, v9, v12

    .line 827
    .line 828
    const/16 v9, 0x9

    .line 829
    .line 830
    :goto_33d
    const/16 v11, 0xf

    .line 831
    .line 832
    if-ge v9, v11, :cond_34e

    .line 833
    .line 834
    aget-object v11, v7, v14

    .line 835
    .line 836
    rsub-int/lit8 v13, v9, 0xe

    .line 837
    .line 838
    invoke-static {v8, v9}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->drawFormatBits$bit(II)Z

    .line 839
    .line 840
    .line 841
    move-result v15

    .line 842
    aput-boolean v15, v11, v13

    .line 843
    .line 844
    add-int/lit8 v9, v9, 0x1

    .line 845
    .line 846
    goto :goto_33d

    .line 847
    :cond_34e
    const/4 v9, 0x0

    .line 848
    :goto_34f
    if-ge v9, v14, :cond_35e

    .line 849
    .line 850
    aget-object v13, v7, v14

    .line 851
    .line 852
    sub-int v15, v10, v9

    .line 853
    .line 854
    invoke-static {v8, v9}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->drawFormatBits$bit(II)Z

    .line 855
    .line 856
    .line 857
    move-result v24

    .line 858
    aput-boolean v24, v13, v15

    .line 859
    .line 860
    add-int/lit8 v9, v9, 0x1

    .line 861
    .line 862
    goto :goto_34f

    .line 863
    :cond_35e
    move v9, v14

    .line 864
    :goto_35f
    if-ge v9, v11, :cond_36f

    .line 865
    .line 866
    add-int/lit8 v13, v0, 0x2

    .line 867
    .line 868
    add-int/2addr v13, v9

    .line 869
    aget-object v13, v7, v13

    .line 870
    .line 871
    invoke-static {v8, v9}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->drawFormatBits$bit(II)Z

    .line 872
    .line 873
    .line 874
    move-result v15

    .line 875
    aput-boolean v15, v13, v14

    .line 876
    .line 877
    add-int/lit8 v9, v9, 0x1

    .line 878
    .line 879
    goto :goto_35f

    .line 880
    :cond_36f
    aget-object v8, v7, v21

    .line 881
    .line 882
    aput-boolean v22, v8, v14

    .line 883
    .line 884
    const/4 v8, 0x0

    .line 885
    const/4 v9, 0x0

    .line 886
    :goto_375
    if-ge v8, v1, :cond_39c

    .line 887
    .line 888
    move/from16 v11, v22

    .line 889
    .line 890
    move v13, v11

    .line 891
    :goto_37a
    if-ge v11, v1, :cond_398

    .line 892
    .line 893
    aget-object v15, v7, v8

    .line 894
    .line 895
    aget-boolean v6, v15, v11

    .line 896
    .line 897
    add-int/lit8 v25, v11, -0x1

    .line 898
    .line 899
    aget-boolean v15, v15, v25

    .line 900
    .line 901
    if-ne v6, v15, :cond_392

    .line 902
    .line 903
    add-int/lit8 v13, v13, 0x1

    .line 904
    .line 905
    if-ne v13, v2, :cond_38d

    .line 906
    .line 907
    add-int/lit8 v9, v9, 0x3

    .line 908
    .line 909
    goto :goto_394

    .line 910
    :cond_38d
    if-le v13, v2, :cond_394

    .line 911
    .line 912
    add-int/lit8 v9, v9, 0x1

    .line 913
    .line 914
    goto :goto_394

    .line 915
    :cond_392
    move/from16 v13, v22

    .line 916
    .line 917
    :cond_394
    :goto_394
    add-int/lit8 v11, v11, 0x1

    .line 918
    .line 919
    const/4 v6, 0x6

    .line 920
    goto :goto_37a

    .line 921
    :cond_398
    add-int/lit8 v8, v8, 0x1

    .line 922
    .line 923
    const/4 v6, 0x6

    .line 924
    goto :goto_375

    .line 925
    :cond_39c
    const/4 v6, 0x0

    .line 926
    :goto_39d
    if-ge v6, v1, :cond_3c4

    .line 927
    .line 928
    move/from16 v8, v22

    .line 929
    .line 930
    move v11, v8

    .line 931
    :goto_3a2
    if-ge v8, v1, :cond_3c1

    .line 932
    .line 933
    aget-object v13, v7, v8

    .line 934
    .line 935
    aget-boolean v13, v13, v6

    .line 936
    .line 937
    add-int/lit8 v15, v8, -0x1

    .line 938
    .line 939
    aget-object v15, v7, v15

    .line 940
    .line 941
    aget-boolean v15, v15, v6

    .line 942
    .line 943
    if-ne v13, v15, :cond_3bc

    .line 944
    .line 945
    add-int/lit8 v11, v11, 0x1

    .line 946
    .line 947
    if-ne v11, v2, :cond_3b7

    .line 948
    .line 949
    add-int/lit8 v9, v9, 0x3

    .line 950
    .line 951
    goto :goto_3be

    .line 952
    :cond_3b7
    if-le v11, v2, :cond_3be

    .line 953
    .line 954
    add-int/lit8 v9, v9, 0x1

    .line 955
    .line 956
    goto :goto_3be

    .line 957
    :cond_3bc
    move/from16 v11, v22

    .line 958
    .line 959
    :cond_3be
    :goto_3be
    add-int/lit8 v8, v8, 0x1

    .line 960
    .line 961
    goto :goto_3a2

    .line 962
    :cond_3c1
    add-int/lit8 v6, v6, 0x1

    .line 963
    .line 964
    goto :goto_39d

    .line 965
    :cond_3c4
    const/4 v6, 0x0

    .line 966
    :goto_3c5
    if-ge v6, v10, :cond_3e7

    .line 967
    .line 968
    const/4 v8, 0x0

    .line 969
    :goto_3c8
    if-ge v8, v10, :cond_3e4

    .line 970
    .line 971
    aget-object v11, v7, v6

    .line 972
    .line 973
    aget-boolean v13, v11, v8

    .line 974
    .line 975
    add-int/lit8 v15, v8, 0x1

    .line 976
    .line 977
    aget-boolean v11, v11, v15

    .line 978
    .line 979
    if-ne v13, v11, :cond_3e2

    .line 980
    .line 981
    add-int/lit8 v11, v6, 0x1

    .line 982
    .line 983
    aget-object v11, v7, v11

    .line 984
    .line 985
    aget-boolean v8, v11, v8

    .line 986
    .line 987
    if-ne v13, v8, :cond_3e2

    .line 988
    .line 989
    aget-boolean v8, v11, v15

    .line 990
    .line 991
    if-ne v13, v8, :cond_3e2

    .line 992
    .line 993
    add-int/lit8 v9, v9, 0x3

    .line 994
    .line 995
    :cond_3e2
    move v8, v15

    .line 996
    goto :goto_3c8

    .line 997
    :cond_3e4
    add-int/lit8 v6, v6, 0x1

    .line 998
    .line 999
    goto :goto_3c5

    .line 1000
    :cond_3e7
    if-ge v9, v3, :cond_3eb

    .line 1001
    .line 1002
    move-object v5, v7

    .line 1003
    move v3, v9

    .line 1004
    :cond_3eb
    add-int/lit8 v4, v4, 0x1

    .line 1005
    .line 1006
    const/4 v6, 0x6

    .line 1007
    goto/16 :goto_28a

    .line 1008
    .line 1009
    :cond_3f0
    :goto_3f0
    if-nez v5, :cond_3f3

    .line 1010
    .line 1011
    return-object p0

    .line 1012
    :cond_3f3
    array-length v0, v5

    .line 1013
    add-int/lit8 v3, v0, 0x8

    .line 1014
    .line 1015
    const/16 v1, 0x1e0

    .line 1016
    .line 1017
    div-int/2addr v1, v3

    .line 1018
    move/from16 v2, v16

    .line 1019
    .line 1020
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 1021
    .line 1022
    .line 1023
    move-result v1

    .line 1024
    mul-int/2addr v3, v1

    .line 1025
    mul-int v2, v3, v3

    .line 1026
    .line 1027
    new-array v4, v2, [I

    .line 1028
    .line 1029
    const/4 v6, 0x0

    .line 1030
    :goto_405
    if-ge v6, v2, :cond_40e

    .line 1031
    .line 1032
    const/16 v17, -0x1

    .line 1033
    .line 1034
    aput v17, v4, v6

    .line 1035
    .line 1036
    add-int/lit8 v6, v6, 0x1

    .line 1037
    .line 1038
    goto :goto_405

    .line 1039
    :cond_40e
    const/4 v2, 0x0

    .line 1040
    :goto_40f
    if-ge v2, v0, :cond_43c

    .line 1041
    .line 1042
    const/4 v6, 0x0

    .line 1043
    :goto_412
    if-ge v6, v0, :cond_439

    .line 1044
    .line 1045
    aget-object v7, v5, v2

    .line 1046
    .line 1047
    aget-boolean v7, v7, v6

    .line 1048
    .line 1049
    if-eqz v7, :cond_436

    .line 1050
    .line 1051
    add-int/lit8 v7, v2, 0x4

    .line 1052
    .line 1053
    mul-int/2addr v7, v1

    .line 1054
    add-int/lit8 v8, v6, 0x4

    .line 1055
    .line 1056
    mul-int/2addr v8, v1

    .line 1057
    const/4 v9, 0x0

    .line 1058
    :goto_421
    if-ge v9, v1, :cond_436

    .line 1059
    .line 1060
    add-int v10, v7, v9

    .line 1061
    .line 1062
    mul-int/2addr v10, v3

    .line 1063
    add-int/2addr v10, v8

    .line 1064
    const/4 v11, 0x0

    .line 1065
    :goto_428
    if-ge v11, v1, :cond_433

    .line 1066
    .line 1067
    add-int v12, v10, v11

    .line 1068
    .line 1069
    const/high16 v13, -0x1000000

    .line 1070
    .line 1071
    aput v13, v4, v12

    .line 1072
    .line 1073
    add-int/lit8 v11, v11, 0x1

    .line 1074
    .line 1075
    goto :goto_428

    .line 1076
    :cond_433
    add-int/lit8 v9, v9, 0x1

    .line 1077
    .line 1078
    goto :goto_421

    .line 1079
    :cond_436
    add-int/lit8 v6, v6, 0x1

    .line 1080
    .line 1081
    goto :goto_412

    .line 1082
    :cond_439
    add-int/lit8 v2, v2, 0x1

    .line 1083
    .line 1084
    goto :goto_40f

    .line 1085
    :cond_43c
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 1086
    .line 1087
    invoke-static {v4, v3, v3, v0}, Landroid/graphics/Bitmap;->createBitmap([IIILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 1088
    .line 1089
    .line 1090
    move-result-object v0

    .line 1091
    return-object v0

    .line 1092
    nop

    .line 1093
    :pswitch_data_444
    .packed-switch 0x0
        :pswitch_2ea
        :pswitch_2e5
        :pswitch_2e0
        :pswitch_2d9
        :pswitch_2cf
        :pswitch_2c5
        :pswitch_2b9
    .end packed-switch
.end method

.method public static final drawFormatBits$bit(II)Z
    .registers 2

    .line 1
    ushr-int/2addr p0, p1

    .line 2
    const/4 p1, 0x1

    .line 3
    and-int/2addr p0, p1

    .line 4
    if-eqz p0, :cond_6

    .line 5
    .line 6
    return p1

    .line 7
    :cond_6
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public static final encodeMatrix$drawFinder(I[[Z[[ZII)V
    .registers 15

    .line 1
    const/4 v0, -0x1

    .line 2
    move v1, v0

    .line 3
    :goto_2
    const/16 v2, 0x8

    .line 4
    .line 5
    if-ge v1, v2, :cond_40

    .line 6
    .line 7
    move v3, v0

    .line 8
    :goto_7
    if-ge v3, v2, :cond_3a

    .line 9
    .line 10
    add-int v7, p3, v1

    .line 11
    .line 12
    add-int v8, p4, v3

    .line 13
    .line 14
    if-ltz v1, :cond_2f

    .line 15
    .line 16
    const/4 v4, 0x7

    .line 17
    if-ge v1, v4, :cond_2f

    .line 18
    .line 19
    if-ltz v3, :cond_2f

    .line 20
    .line 21
    if-ge v3, v4, :cond_2f

    .line 22
    .line 23
    if-eqz v1, :cond_29

    .line 24
    .line 25
    const/4 v4, 0x6

    .line 26
    if-eq v1, v4, :cond_29

    .line 27
    .line 28
    if-eqz v3, :cond_29

    .line 29
    .line 30
    if-eq v3, v4, :cond_29

    .line 31
    .line 32
    const/4 v4, 0x2

    .line 33
    if-gt v4, v1, :cond_2f

    .line 34
    .line 35
    const/4 v5, 0x5

    .line 36
    if-ge v1, v5, :cond_2f

    .line 37
    .line 38
    if-gt v4, v3, :cond_2f

    .line 39
    .line 40
    if-ge v3, v5, :cond_2f

    .line 41
    .line 42
    :cond_29
    const/4 v4, 0x1

    .line 43
    :goto_2a
    move-object v5, p1

    .line 44
    move-object v6, p2

    .line 45
    move v9, v4

    .line 46
    move v4, p0

    .line 47
    goto :goto_31

    .line 48
    :cond_2f
    const/4 v4, 0x0

    .line 49
    goto :goto_2a

    .line 50
    :goto_31
    invoke-static/range {v4 .. v9}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->encodeMatrix$setFunc(I[[Z[[ZIIZ)V

    .line 51
    .line 52
    .line 53
    add-int/lit8 v3, v3, 0x1

    .line 54
    .line 55
    move p0, v4

    .line 56
    move-object p1, v5

    .line 57
    move-object p2, v6

    .line 58
    goto :goto_7

    .line 59
    :cond_3a
    move v4, p0

    .line 60
    move-object v5, p1

    .line 61
    move-object v6, p2

    .line 62
    add-int/lit8 v1, v1, 0x1

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_40
    return-void
.end method

.method public static final encodeMatrix$pushBits(Ljava/util/ArrayList;II)V
    .registers 5

    .line 1
    const/4 v0, 0x1

    .line 2
    sub-int/2addr p2, v0

    .line 3
    :goto_2
    const/4 v1, -0x1

    .line 4
    if-ge v1, p2, :cond_17

    .line 5
    .line 6
    ushr-int v1, p1, p2

    .line 7
    .line 8
    and-int/2addr v1, v0

    .line 9
    if-eqz v1, :cond_c

    .line 10
    .line 11
    move v1, v0

    .line 12
    goto :goto_d

    .line 13
    :cond_c
    const/4 v1, 0x0

    .line 14
    :goto_d
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    add-int/lit8 p2, p2, -0x1

    .line 22
    .line 23
    goto :goto_2

    .line 24
    :cond_17
    return-void
.end method

.method public static final encodeMatrix$setFunc(I[[Z[[ZIIZ)V
    .registers 6

    .line 1
    if-ltz p3, :cond_11

    .line 2
    .line 3
    if-ge p3, p0, :cond_11

    .line 4
    .line 5
    if-ltz p4, :cond_11

    .line 6
    .line 7
    if-ge p4, p0, :cond_11

    .line 8
    .line 9
    aget-object p0, p1, p3

    .line 10
    .line 11
    aput-boolean p5, p0, p4

    .line 12
    .line 13
    aget-object p0, p2, p3

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    aput-boolean p1, p0, p4

    .line 17
    .line 18
    :cond_11
    return-void
.end method

.method public static gfMul(II)I
    .registers 6

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    move v2, v1

    .line 4
    :goto_3
    const/16 v3, 0x8

    .line 5
    .line 6
    if-ge v1, v3, :cond_20

    .line 7
    .line 8
    and-int/lit8 v3, p1, 0x1

    .line 9
    .line 10
    if-eqz v3, :cond_c

    .line 11
    .line 12
    xor-int/2addr v2, p0

    .line 13
    :cond_c
    and-int/lit16 v3, p0, 0x80

    .line 14
    .line 15
    if-eqz v3, :cond_12

    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    goto :goto_13

    .line 19
    :cond_12
    move v3, v0

    .line 20
    :goto_13
    shl-int/lit8 p0, p0, 0x1

    .line 21
    .line 22
    and-int/lit16 p0, p0, 0xff

    .line 23
    .line 24
    if-eqz v3, :cond_1b

    .line 25
    .line 26
    xor-int/lit8 p0, p0, 0x1d

    .line 27
    .line 28
    :cond_1b
    ushr-int/lit8 p1, p1, 0x1

    .line 29
    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_3

    .line 33
    :cond_20
    return v2
.end method

.method public static reedSolomonRemainder(I[B)[B
    .registers 13

    .line 1
    new-array v0, p0, [I

    .line 2
    .line 3
    add-int/lit8 v1, p0, -0x1

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    aput v2, v0, v1

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    move v4, v3

    .line 10
    :goto_9
    if-ge v4, p0, :cond_29

    .line 11
    .line 12
    move v5, v3

    .line 13
    :goto_c
    if-ge v5, p0, :cond_21

    .line 14
    .line 15
    aget v6, v0, v5

    .line 16
    .line 17
    invoke-static {v6, v2}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->gfMul(II)I

    .line 18
    .line 19
    .line 20
    move-result v6

    .line 21
    aput v6, v0, v5

    .line 22
    .line 23
    add-int/lit8 v7, v5, 0x1

    .line 24
    .line 25
    if-ge v7, p0, :cond_1f

    .line 26
    .line 27
    aget v8, v0, v7

    .line 28
    .line 29
    xor-int/2addr v6, v8

    .line 30
    aput v6, v0, v5

    .line 31
    .line 32
    :cond_1f
    move v5, v7

    .line 33
    goto :goto_c

    .line 34
    :cond_21
    const/4 v5, 0x2

    .line 35
    invoke-static {v2, v5}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->gfMul(II)I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    add-int/lit8 v4, v4, 0x1

    .line 40
    .line 41
    goto :goto_9

    .line 42
    :cond_29
    new-array v2, p0, [I

    .line 43
    .line 44
    array-length v4, p1

    .line 45
    move v5, v3

    .line 46
    :goto_2d
    if-ge v5, v4, :cond_53

    .line 47
    .line 48
    aget-byte v6, p1, v5

    .line 49
    .line 50
    and-int/lit16 v6, v6, 0xff

    .line 51
    .line 52
    aget v7, v2, v3

    .line 53
    .line 54
    xor-int/2addr v6, v7

    .line 55
    move v7, v3

    .line 56
    :goto_37
    if-ge v7, v1, :cond_48

    .line 57
    .line 58
    add-int/lit8 v8, v7, 0x1

    .line 59
    .line 60
    aget v9, v2, v8

    .line 61
    .line 62
    aget v10, v0, v7

    .line 63
    .line 64
    invoke-static {v10, v6}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->gfMul(II)I

    .line 65
    .line 66
    .line 67
    move-result v10

    .line 68
    xor-int/2addr v9, v10

    .line 69
    aput v9, v2, v7

    .line 70
    .line 71
    move v7, v8

    .line 72
    goto :goto_37

    .line 73
    :cond_48
    aget v7, v0, v1

    .line 74
    .line 75
    invoke-static {v7, v6}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->gfMul(II)I

    .line 76
    .line 77
    .line 78
    move-result v6

    .line 79
    aput v6, v2, v1

    .line 80
    .line 81
    add-int/lit8 v5, v5, 0x1

    .line 82
    .line 83
    goto :goto_2d

    .line 84
    :cond_53
    new-array p1, p0, [B

    .line 85
    .line 86
    :goto_55
    if-ge v3, p0, :cond_5f

    .line 87
    .line 88
    aget v0, v2, v3

    .line 89
    .line 90
    int-to-byte v0, v0

    .line 91
    aput-byte v0, p1, v3

    .line 92
    .line 93
    add-int/lit8 v3, v3, 0x1

    .line 94
    .line 95
    goto :goto_55

    .line 96
    :cond_5f
    return-object p1
.end method

###### Class com.xuannguyen.cmtoppo.ui.QrCode.VersionSpec (com.xuannguyen.cmtoppo.ui.QrCode$VersionSpec)
.class public final Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public final blocks:B

.field public final ecPerBlock:B

.field public final totalCodewords:S

.field public final version:B


# direct methods
.method public constructor <init>(IIII)V
    .registers 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-byte p1, p0, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->version:B

    .line 5
    .line 6
    iput-short p2, p0, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->totalCodewords:S

    .line 7
    .line 8
    iput-byte p3, p0, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->ecPerBlock:B

    .line 9
    .line 10
    iput-byte p4, p0, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->blocks:B

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .registers 4

    .line 1
    if-ne p0, p1, :cond_3

    .line 2
    .line 3
    goto :goto_27

    .line 4
    :cond_3
    instance-of v0, p1, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;

    .line 5
    .line 6
    if-nez v0, :cond_8

    .line 7
    .line 8
    goto :goto_25

    .line 9
    :cond_8
    check-cast p1, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;

    .line 10
    .line 11
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->version:B

    .line 12
    .line 13
    iget-byte v1, p1, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->version:B

    .line 14
    .line 15
    if-eq v0, v1, :cond_11

    .line 16
    .line 17
    goto :goto_25

    .line 18
    :cond_11
    iget-short v0, p0, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->totalCodewords:S

    .line 19
    .line 20
    iget-short v1, p1, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->totalCodewords:S

    .line 21
    .line 22
    if-eq v0, v1, :cond_18

    .line 23
    .line 24
    goto :goto_25

    .line 25
    :cond_18
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->ecPerBlock:B

    .line 26
    .line 27
    iget-byte v1, p1, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->ecPerBlock:B

    .line 28
    .line 29
    if-eq v0, v1, :cond_1f

    .line 30
    .line 31
    goto :goto_25

    .line 32
    :cond_1f
    iget-byte p0, p0, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->blocks:B

    .line 33
    .line 34
    iget-byte p1, p1, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->blocks:B

    .line 35
    .line 36
    if-eq p0, p1, :cond_27

    .line 37
    .line 38
    :goto_25
    const/4 p0, 0x0

    .line 39
    return p0

    .line 40
    :cond_27
    :goto_27
    const/4 p0, 0x1

    .line 41
    return p0
.end method

.method public final hashCode()I
    .registers 4

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->version:B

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
    iget-short v2, p0, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->totalCodewords:S

    .line 11
    .line 12
    invoke-static {v2, v0, v1}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(III)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-byte v2, p0, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->ecPerBlock:B

    .line 17
    .line 18
    invoke-static {v2, v0, v1}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(III)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-byte p0, p0, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->blocks:B

    .line 23
    .line 24
    invoke-static {p0}, Ljava/lang/Integer;->hashCode(I)I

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
    const-string v0, ", totalCodewords="

    .line 2
    .line 3
    const-string v1, ", ecPerBlock="

    .line 4
    .line 5
    const-string v2, "VersionSpec(version="

    .line 6
    .line 7
    iget-byte v3, p0, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->version:B

    .line 8
    .line 9
    iget-short v4, p0, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->totalCodewords:S

    .line 10
    .line 11
    invoke-static {v2, v3, v0, v4, v1}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-byte v1, p0, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->ecPerBlock:B

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v1, ", blocks="

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-byte p0, p0, Lcom/xuannguyen/cmtoppo/ui/QrCode$VersionSpec;->blocks:B

    .line 26
    .line 27
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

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
