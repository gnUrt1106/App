###### Class com.xuannguyen.cmtoppo.core.DeviceIdentityResolver (com.xuannguyen.cmtoppo.core.DeviceIdentityResolver)
.class public abstract Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# static fields
.field public static final DISPLAY_LABEL_REGEX:Lkotlin/text/Regex;

.field public static final GETPROP_LINE_REGEX:Lkotlin/text/Regex;

.field public static final NV_BIN_REGEX:Lkotlin/text/Regex;

.field public static final NV_HEX_REGEX:Lkotlin/text/Regex;

.field public static final VIVO_CN_VERSION_REGEX:Lkotlin/text/Regex;

.field public static final VIVO_GLO_VERSION_REGEX:Lkotlin/text/Regex;

.field public static final VIVO_OEM_MARKET_TAIL_REGEX:Lkotlin/text/Regex;

.field public static final allVivoSatelliteModels:Ljava/util/LinkedHashSet;

.field public static final identities:Ljava/util/Map;

.field public static final identityByProjectAlias:Lkotlin/collections/builders/MapBuilder;

.field public static final labelByProjectAlias:Lkotlin/collections/builders/MapBuilder;

.field public static final mtkVivoSatelliteModels:Ljava/util/LinkedHashSet;

.field public static final oplusFingerprintRegex:Lkotlin/text/Regex;

.field public static final primaryGlobalOwnerByBrandProduct:Lkotlin/collections/builders/MapBuilder;

.field public static final qcomVivoSatelliteModels:Ljava/util/LinkedHashSet;

.field public static final vivoCnHwOwner:Lkotlin/collections/builders/MapBuilder;

.field public static final vivoCnOemRegexes:Ljava/util/ArrayList;

.field public static final vivoCnSysProductOwner:Lkotlin/collections/builders/MapBuilder;

.field public static final vivoGloHwOwner:Lkotlin/collections/builders/MapBuilder;

.field public static final vivoGloOemRegex:Lkotlin/text/Regex;

.field public static final vivoGloSysProductOwner:Lkotlin/collections/builders/MapBuilder;

.field public static final vivoOwnerByCnModel:Lkotlin/collections/builders/MapBuilder;

.field public static final vivoOwnerByGlobalModel:Lkotlin/collections/builders/MapBuilder;


# direct methods
.method static constructor <clinit>()V
    .registers 10

    .line 1
    new-instance v0, Lkotlin/text/Regex;

    .line 2
    .line 3
    const-string v1, "^\\[(.+?)]: \\[(.*)]$"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->GETPROP_LINE_REGEX:Lkotlin/text/Regex;

    .line 9
    .line 10
    const-string v0, "\\d+\\.\\d+\\.\\d+\\.\\d+"

    .line 11
    .line 12
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    new-instance v0, Lkotlin/text/Regex;

    .line 20
    .line 21
    const-string v1, "([A-Z][A-Z0-9]+)_(\\d+)\\.\\d+\\.\\d+\\.\\d+\\([A-Za-z0-9]+\\)"

    .line 22
    .line 23
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->DISPLAY_LABEL_REGEX:Lkotlin/text/Regex;

    .line 27
    .line 28
    new-instance v0, Lkotlin/text/Regex;

    .line 29
    .line 30
    const-string v1, "[01]{8}"

    .line 31
    .line 32
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->NV_BIN_REGEX:Lkotlin/text/Regex;

    .line 36
    .line 37
    new-instance v0, Lkotlin/text/Regex;

    .line 38
    .line 39
    const-string v1, "[0-9A-F]{1,2}"

    .line 40
    .line 41
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->NV_HEX_REGEX:Lkotlin/text/Regex;

    .line 45
    .line 46
    new-instance v0, Lkotlin/text/Regex;

    .line 47
    .line 48
    const-string v1, "^([A-Z0-9]+)_NULL_NULL$"

    .line 49
    .line 50
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->VIVO_OEM_MARKET_TAIL_REGEX:Lkotlin/text/Regex;

    .line 54
    .line 55
    new-instance v0, Lkotlin/text/Regex;

    .line 56
    .line 57
    const-string v1, "^PD[A-Z0-9]+_[A-Z]_\\d+\\.\\d+\\.\\d+\\.\\d+\\.W10(?:\\.[A-Za-z0-9]+)?$"

    .line 58
    .line 59
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->VIVO_CN_VERSION_REGEX:Lkotlin/text/Regex;

    .line 63
    .line 64
    new-instance v0, Lkotlin/text/Regex;

    .line 65
    .line 66
    const-string v1, "^PD[A-Z0-9]+_EX_[A-Z]_\\d+\\.\\d+\\.\\d+\\.\\d+\\.W\\d{2}(?:\\.[A-Za-z0-9_]+)*$"

    .line 67
    .line 68
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->VIVO_GLO_VERSION_REGEX:Lkotlin/text/Regex;

    .line 72
    .line 73
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/GeneratedOemPolicy;->DEVICE_IDENTITIES:Ljava/util/Map;

    .line 74
    .line 75
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->identities:Ljava/util/Map;

    .line 76
    .line 77
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Ljava/lang/Iterable;

    .line 82
    .line 83
    new-instance v1, Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 86
    .line 87
    .line 88
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    :cond_5b
    :goto_5b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-eqz v2, :cond_76

    .line 97
    .line 98
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    move-object v3, v2

    .line 103
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 104
    .line 105
    iget-object v3, v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->oem:Ljava/lang/String;

    .line 106
    .line 107
    const-string v4, "oplus"

    .line 108
    .line 109
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    if-eqz v3, :cond_5b

    .line 114
    .line 115
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    goto :goto_5b

    .line 119
    :cond_76
    new-instance v4, Ljava/util/LinkedHashSet;

    .line 120
    .line 121
    invoke-direct {v4}, Ljava/util/LinkedHashSet;-><init>()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    const/4 v2, 0x0

    .line 129
    move v3, v2

    .line 130
    :goto_81
    if-ge v3, v0, :cond_91

    .line 131
    .line 132
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    add-int/lit8 v3, v3, 0x1

    .line 137
    .line 138
    check-cast v5, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 139
    .line 140
    iget-object v5, v5, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->brand:Ljava/lang/String;

    .line 141
    .line 142
    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    goto :goto_81

    .line 146
    :cond_91
    new-instance v8, Lcom/xuannguyen/cmtoppo/UiTextKt$$ExternalSyntheticLambda0;

    .line 147
    .line 148
    const/16 v0, 0x18

    .line 149
    .line 150
    invoke-direct {v8, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt$$ExternalSyntheticLambda0;-><init>(B)V

    .line 151
    .line 152
    .line 153
    const/16 v9, 0x1e

    .line 154
    .line 155
    const-string v5, "|"

    .line 156
    .line 157
    const/4 v6, 0x0

    .line 158
    const/4 v7, 0x0

    .line 159
    invoke-static/range {v4 .. v9}, Lkotlin/collections/CollectionsKt;->joinToString$default(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    new-instance v1, Lkotlin/text/Regex;

    .line 164
    .line 165
    const-string v3, "(?:"

    .line 166
    .line 167
    const-string v4, ")/([^/]+)/[^:]+:(\\d+)/.*"

    .line 168
    .line 169
    invoke-static {v3, v0, v4}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    invoke-direct {v1, v0}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    sput-object v1, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->oplusFingerprintRegex:Lkotlin/text/Regex;

    .line 177
    .line 178
    new-instance v0, Lkotlin/collections/builders/MapBuilder;

    .line 179
    .line 180
    invoke-direct {v0}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 181
    .line 182
    .line 183
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->identities:Ljava/util/Map;

    .line 184
    .line 185
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    :cond_c0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 194
    .line 195
    .line 196
    move-result v3

    .line 197
    if-eqz v3, :cond_e2

    .line 198
    .line 199
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 204
    .line 205
    iget-object v4, v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->projectLookupAliases:Ljava/util/LinkedHashSet;

    .line 206
    .line 207
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 208
    .line 209
    .line 210
    move-result-object v4

    .line 211
    :goto_d2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 212
    .line 213
    .line 214
    move-result v5

    .line 215
    if-eqz v5, :cond_c0

    .line 216
    .line 217
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v5

    .line 221
    check-cast v5, Ljava/lang/String;

    .line 222
    .line 223
    invoke-virtual {v0, v5, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    goto :goto_d2

    .line 227
    :cond_e2
    invoke-virtual {v0}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->identityByProjectAlias:Lkotlin/collections/builders/MapBuilder;

    .line 232
    .line 233
    new-instance v0, Lkotlin/collections/builders/MapBuilder;

    .line 234
    .line 235
    invoke-direct {v0}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 236
    .line 237
    .line 238
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->identities:Ljava/util/Map;

    .line 239
    .line 240
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    :cond_f7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 249
    .line 250
    .line 251
    move-result v3

    .line 252
    if-eqz v3, :cond_125

    .line 253
    .line 254
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v3

    .line 258
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 259
    .line 260
    iget-object v4, v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->projectLookupAliases:Ljava/util/LinkedHashSet;

    .line 261
    .line 262
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 263
    .line 264
    .line 265
    move-result-object v4

    .line 266
    :goto_109
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 267
    .line 268
    .line 269
    move-result v5

    .line 270
    if-eqz v5, :cond_f7

    .line 271
    .line 272
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v5

    .line 276
    check-cast v5, Ljava/lang/String;

    .line 277
    .line 278
    iget-object v6, v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->projectLabels:Ljava/util/Map;

    .line 279
    .line 280
    invoke-interface {v6, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v6

    .line 284
    check-cast v6, Ljava/lang/String;

    .line 285
    .line 286
    if-nez v6, :cond_121

    .line 287
    .line 288
    iget-object v6, v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->label:Ljava/lang/String;

    .line 289
    .line 290
    :cond_121
    invoke-virtual {v0, v5, v6}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    goto :goto_109

    .line 294
    :cond_125
    invoke-virtual {v0}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->labelByProjectAlias:Lkotlin/collections/builders/MapBuilder;

    .line 299
    .line 300
    new-instance v0, Lkotlin/collections/builders/MapBuilder;

    .line 301
    .line 302
    invoke-direct {v0}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 303
    .line 304
    .line 305
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->identities:Ljava/util/Map;

    .line 306
    .line 307
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 308
    .line 309
    .line 310
    move-result-object v1

    .line 311
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 312
    .line 313
    .line 314
    move-result-object v1

    .line 315
    :cond_13a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 316
    .line 317
    .line 318
    move-result v3

    .line 319
    if-eqz v3, :cond_16f

    .line 320
    .line 321
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object v3

    .line 325
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 326
    .line 327
    iget-object v4, v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->primaryGlobalFpProducts:Ljava/util/LinkedHashSet;

    .line 328
    .line 329
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 330
    .line 331
    .line 332
    move-result-object v4

    .line 333
    :goto_14c
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 334
    .line 335
    .line 336
    move-result v5

    .line 337
    if-eqz v5, :cond_13a

    .line 338
    .line 339
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v5

    .line 343
    check-cast v5, Ljava/lang/String;

    .line 344
    .line 345
    iget-object v6, v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->brand:Ljava/lang/String;

    .line 346
    .line 347
    new-instance v7, Ljava/lang/StringBuilder;

    .line 348
    .line 349
    invoke-direct {v7, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    const-string v6, "/"

    .line 353
    .line 354
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 355
    .line 356
    .line 357
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 358
    .line 359
    .line 360
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object v5

    .line 364
    invoke-virtual {v0, v5, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    goto :goto_14c

    .line 368
    :cond_16f
    invoke-virtual {v0}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 369
    .line 370
    .line 371
    move-result-object v0

    .line 372
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->primaryGlobalOwnerByBrandProduct:Lkotlin/collections/builders/MapBuilder;

    .line 373
    .line 374
    new-instance v0, Lkotlin/collections/builders/MapBuilder;

    .line 375
    .line 376
    invoke-direct {v0}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 377
    .line 378
    .line 379
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->identities:Ljava/util/Map;

    .line 380
    .line 381
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 382
    .line 383
    .line 384
    move-result-object v1

    .line 385
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 386
    .line 387
    .line 388
    move-result-object v1

    .line 389
    :cond_184
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 390
    .line 391
    .line 392
    move-result v3

    .line 393
    const-string v4, "vivo"

    .line 394
    .line 395
    if-eqz v3, :cond_1b0

    .line 396
    .line 397
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 398
    .line 399
    .line 400
    move-result-object v3

    .line 401
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 402
    .line 403
    iget-object v5, v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->oem:Ljava/lang/String;

    .line 404
    .line 405
    invoke-virtual {v5, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 406
    .line 407
    .line 408
    move-result v4

    .line 409
    if-eqz v4, :cond_184

    .line 410
    .line 411
    iget-object v4, v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->cnHwVersionAliases:Ljava/util/Set;

    .line 412
    .line 413
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 414
    .line 415
    .line 416
    move-result-object v4

    .line 417
    :goto_1a0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 418
    .line 419
    .line 420
    move-result v5

    .line 421
    if-eqz v5, :cond_184

    .line 422
    .line 423
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 424
    .line 425
    .line 426
    move-result-object v5

    .line 427
    check-cast v5, Ljava/lang/String;

    .line 428
    .line 429
    invoke-virtual {v0, v5, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 430
    .line 431
    .line 432
    goto :goto_1a0

    .line 433
    :cond_1b0
    invoke-virtual {v0}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 434
    .line 435
    .line 436
    move-result-object v0

    .line 437
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->vivoCnHwOwner:Lkotlin/collections/builders/MapBuilder;

    .line 438
    .line 439
    new-instance v0, Lkotlin/collections/builders/MapBuilder;

    .line 440
    .line 441
    invoke-direct {v0}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 442
    .line 443
    .line 444
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->identities:Ljava/util/Map;

    .line 445
    .line 446
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 447
    .line 448
    .line 449
    move-result-object v1

    .line 450
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 451
    .line 452
    .line 453
    move-result-object v1

    .line 454
    :cond_1c5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 455
    .line 456
    .line 457
    move-result v3

    .line 458
    if-eqz v3, :cond_1ef

    .line 459
    .line 460
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 461
    .line 462
    .line 463
    move-result-object v3

    .line 464
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 465
    .line 466
    iget-object v5, v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->oem:Ljava/lang/String;

    .line 467
    .line 468
    invoke-virtual {v5, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 469
    .line 470
    .line 471
    move-result v5

    .line 472
    if-eqz v5, :cond_1c5

    .line 473
    .line 474
    iget-object v5, v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->globalHwVersionAliases:Ljava/util/Set;

    .line 475
    .line 476
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 477
    .line 478
    .line 479
    move-result-object v5

    .line 480
    :goto_1df
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 481
    .line 482
    .line 483
    move-result v6

    .line 484
    if-eqz v6, :cond_1c5

    .line 485
    .line 486
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object v6

    .line 490
    check-cast v6, Ljava/lang/String;

    .line 491
    .line 492
    invoke-virtual {v0, v6, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 493
    .line 494
    .line 495
    goto :goto_1df

    .line 496
    :cond_1ef
    invoke-virtual {v0}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 497
    .line 498
    .line 499
    move-result-object v0

    .line 500
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->vivoGloHwOwner:Lkotlin/collections/builders/MapBuilder;

    .line 501
    .line 502
    new-instance v0, Lkotlin/collections/builders/MapBuilder;

    .line 503
    .line 504
    invoke-direct {v0}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 505
    .line 506
    .line 507
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->identities:Ljava/util/Map;

    .line 508
    .line 509
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 510
    .line 511
    .line 512
    move-result-object v1

    .line 513
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 514
    .line 515
    .line 516
    move-result-object v1

    .line 517
    :cond_204
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 518
    .line 519
    .line 520
    move-result v3

    .line 521
    if-eqz v3, :cond_22e

    .line 522
    .line 523
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 524
    .line 525
    .line 526
    move-result-object v3

    .line 527
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 528
    .line 529
    iget-object v5, v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->oem:Ljava/lang/String;

    .line 530
    .line 531
    invoke-virtual {v5, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 532
    .line 533
    .line 534
    move-result v5

    .line 535
    if-eqz v5, :cond_204

    .line 536
    .line 537
    iget-object v5, v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->cnSystemProductModels:Ljava/util/Set;

    .line 538
    .line 539
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 540
    .line 541
    .line 542
    move-result-object v5

    .line 543
    :goto_21e
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 544
    .line 545
    .line 546
    move-result v6

    .line 547
    if-eqz v6, :cond_204

    .line 548
    .line 549
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 550
    .line 551
    .line 552
    move-result-object v6

    .line 553
    check-cast v6, Ljava/lang/String;

    .line 554
    .line 555
    invoke-virtual {v0, v6, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 556
    .line 557
    .line 558
    goto :goto_21e

    .line 559
    :cond_22e
    invoke-virtual {v0}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 560
    .line 561
    .line 562
    move-result-object v0

    .line 563
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->vivoCnSysProductOwner:Lkotlin/collections/builders/MapBuilder;

    .line 564
    .line 565
    new-instance v0, Lkotlin/collections/builders/MapBuilder;

    .line 566
    .line 567
    invoke-direct {v0}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 568
    .line 569
    .line 570
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->identities:Ljava/util/Map;

    .line 571
    .line 572
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 573
    .line 574
    .line 575
    move-result-object v1

    .line 576
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 577
    .line 578
    .line 579
    move-result-object v1

    .line 580
    :cond_243
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 581
    .line 582
    .line 583
    move-result v3

    .line 584
    if-eqz v3, :cond_26d

    .line 585
    .line 586
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 587
    .line 588
    .line 589
    move-result-object v3

    .line 590
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 591
    .line 592
    iget-object v5, v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->oem:Ljava/lang/String;

    .line 593
    .line 594
    invoke-virtual {v5, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 595
    .line 596
    .line 597
    move-result v5

    .line 598
    if-eqz v5, :cond_243

    .line 599
    .line 600
    iget-object v5, v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->globalSystemProductModels:Ljava/util/Set;

    .line 601
    .line 602
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 603
    .line 604
    .line 605
    move-result-object v5

    .line 606
    :goto_25d
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 607
    .line 608
    .line 609
    move-result v6

    .line 610
    if-eqz v6, :cond_243

    .line 611
    .line 612
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 613
    .line 614
    .line 615
    move-result-object v6

    .line 616
    check-cast v6, Ljava/lang/String;

    .line 617
    .line 618
    invoke-virtual {v0, v6, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 619
    .line 620
    .line 621
    goto :goto_25d

    .line 622
    :cond_26d
    invoke-virtual {v0}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 623
    .line 624
    .line 625
    move-result-object v0

    .line 626
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->vivoGloSysProductOwner:Lkotlin/collections/builders/MapBuilder;

    .line 627
    .line 628
    new-instance v0, Lkotlin/collections/builders/MapBuilder;

    .line 629
    .line 630
    invoke-direct {v0}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 631
    .line 632
    .line 633
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->identities:Ljava/util/Map;

    .line 634
    .line 635
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 636
    .line 637
    .line 638
    move-result-object v1

    .line 639
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 640
    .line 641
    .line 642
    move-result-object v1

    .line 643
    :cond_282
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 644
    .line 645
    .line 646
    move-result v3

    .line 647
    if-eqz v3, :cond_2ac

    .line 648
    .line 649
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 650
    .line 651
    .line 652
    move-result-object v3

    .line 653
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 654
    .line 655
    iget-object v5, v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->oem:Ljava/lang/String;

    .line 656
    .line 657
    invoke-virtual {v5, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 658
    .line 659
    .line 660
    move-result v5

    .line 661
    if-eqz v5, :cond_282

    .line 662
    .line 663
    iget-object v5, v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->cnModelCodes:Ljava/util/Set;

    .line 664
    .line 665
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 666
    .line 667
    .line 668
    move-result-object v5

    .line 669
    :goto_29c
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 670
    .line 671
    .line 672
    move-result v6

    .line 673
    if-eqz v6, :cond_282

    .line 674
    .line 675
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 676
    .line 677
    .line 678
    move-result-object v6

    .line 679
    check-cast v6, Ljava/lang/String;

    .line 680
    .line 681
    invoke-virtual {v0, v6, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 682
    .line 683
    .line 684
    goto :goto_29c

    .line 685
    :cond_2ac
    invoke-virtual {v0}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 686
    .line 687
    .line 688
    move-result-object v0

    .line 689
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->vivoOwnerByCnModel:Lkotlin/collections/builders/MapBuilder;

    .line 690
    .line 691
    new-instance v0, Lkotlin/collections/builders/MapBuilder;

    .line 692
    .line 693
    invoke-direct {v0}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 694
    .line 695
    .line 696
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->identities:Ljava/util/Map;

    .line 697
    .line 698
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 699
    .line 700
    .line 701
    move-result-object v1

    .line 702
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 703
    .line 704
    .line 705
    move-result-object v1

    .line 706
    :cond_2c1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 707
    .line 708
    .line 709
    move-result v3

    .line 710
    if-eqz v3, :cond_2eb

    .line 711
    .line 712
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 713
    .line 714
    .line 715
    move-result-object v3

    .line 716
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 717
    .line 718
    iget-object v5, v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->oem:Ljava/lang/String;

    .line 719
    .line 720
    invoke-virtual {v5, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 721
    .line 722
    .line 723
    move-result v5

    .line 724
    if-eqz v5, :cond_2c1

    .line 725
    .line 726
    iget-object v5, v3, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->globalModelCodes:Ljava/util/Set;

    .line 727
    .line 728
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 729
    .line 730
    .line 731
    move-result-object v5

    .line 732
    :goto_2db
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 733
    .line 734
    .line 735
    move-result v6

    .line 736
    if-eqz v6, :cond_2c1

    .line 737
    .line 738
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 739
    .line 740
    .line 741
    move-result-object v6

    .line 742
    check-cast v6, Ljava/lang/String;

    .line 743
    .line 744
    invoke-virtual {v0, v6, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 745
    .line 746
    .line 747
    goto :goto_2db

    .line 748
    :cond_2eb
    invoke-virtual {v0}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 749
    .line 750
    .line 751
    move-result-object v0

    .line 752
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->vivoOwnerByGlobalModel:Lkotlin/collections/builders/MapBuilder;

    .line 753
    .line 754
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->identities:Ljava/util/Map;

    .line 755
    .line 756
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 757
    .line 758
    .line 759
    move-result-object v0

    .line 760
    check-cast v0, Ljava/lang/Iterable;

    .line 761
    .line 762
    new-instance v1, Ljava/util/ArrayList;

    .line 763
    .line 764
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 765
    .line 766
    .line 767
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 768
    .line 769
    .line 770
    move-result-object v0

    .line 771
    :cond_302
    :goto_302
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 772
    .line 773
    .line 774
    move-result v3

    .line 775
    if-eqz v3, :cond_31b

    .line 776
    .line 777
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 778
    .line 779
    .line 780
    move-result-object v3

    .line 781
    move-object v5, v3

    .line 782
    check-cast v5, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 783
    .line 784
    iget-object v5, v5, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->oem:Ljava/lang/String;

    .line 785
    .line 786
    invoke-virtual {v5, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 787
    .line 788
    .line 789
    move-result v5

    .line 790
    if-eqz v5, :cond_302

    .line 791
    .line 792
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 793
    .line 794
    .line 795
    goto :goto_302

    .line 796
    :cond_31b
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 797
    .line 798
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 799
    .line 800
    .line 801
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 802
    .line 803
    .line 804
    move-result v3

    .line 805
    move v5, v2

    .line 806
    :goto_325
    if-ge v5, v3, :cond_337

    .line 807
    .line 808
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 809
    .line 810
    .line 811
    move-result-object v6

    .line 812
    add-int/lit8 v5, v5, 0x1

    .line 813
    .line 814
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 815
    .line 816
    iget-object v6, v6, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->satelliteModelCodes:Ljava/util/Set;

    .line 817
    .line 818
    check-cast v6, Ljava/lang/Iterable;

    .line 819
    .line 820
    invoke-static {v6, v0}, Lkotlin/collections/CollectionsKt__MutableCollectionsKt;->addAll(Ljava/lang/Iterable;Ljava/util/AbstractCollection;)V

    .line 821
    .line 822
    .line 823
    goto :goto_325

    .line 824
    :cond_337
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->allVivoSatelliteModels:Ljava/util/LinkedHashSet;

    .line 825
    .line 826
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->identities:Ljava/util/Map;

    .line 827
    .line 828
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 829
    .line 830
    .line 831
    move-result-object v0

    .line 832
    check-cast v0, Ljava/lang/Iterable;

    .line 833
    .line 834
    new-instance v1, Ljava/util/ArrayList;

    .line 835
    .line 836
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 837
    .line 838
    .line 839
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 840
    .line 841
    .line 842
    move-result-object v0

    .line 843
    :cond_34a
    :goto_34a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 844
    .line 845
    .line 846
    move-result v3

    .line 847
    if-eqz v3, :cond_36d

    .line 848
    .line 849
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 850
    .line 851
    .line 852
    move-result-object v3

    .line 853
    move-object v5, v3

    .line 854
    check-cast v5, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 855
    .line 856
    iget-object v6, v5, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->oem:Ljava/lang/String;

    .line 857
    .line 858
    invoke-virtual {v6, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 859
    .line 860
    .line 861
    move-result v6

    .line 862
    if-eqz v6, :cond_34a

    .line 863
    .line 864
    iget-object v5, v5, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->socFamily:Ljava/lang/String;

    .line 865
    .line 866
    const-string v6, "mtk"

    .line 867
    .line 868
    invoke-virtual {v5, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 869
    .line 870
    .line 871
    move-result v5

    .line 872
    if-eqz v5, :cond_34a

    .line 873
    .line 874
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 875
    .line 876
    .line 877
    goto :goto_34a

    .line 878
    :cond_36d
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 879
    .line 880
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 881
    .line 882
    .line 883
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 884
    .line 885
    .line 886
    move-result v3

    .line 887
    move v5, v2

    .line 888
    :goto_377
    if-ge v5, v3, :cond_389

    .line 889
    .line 890
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 891
    .line 892
    .line 893
    move-result-object v6

    .line 894
    add-int/lit8 v5, v5, 0x1

    .line 895
    .line 896
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 897
    .line 898
    iget-object v6, v6, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->satelliteModelCodes:Ljava/util/Set;

    .line 899
    .line 900
    check-cast v6, Ljava/lang/Iterable;

    .line 901
    .line 902
    invoke-static {v6, v0}, Lkotlin/collections/CollectionsKt__MutableCollectionsKt;->addAll(Ljava/lang/Iterable;Ljava/util/AbstractCollection;)V

    .line 903
    .line 904
    .line 905
    goto :goto_377

    .line 906
    :cond_389
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->mtkVivoSatelliteModels:Ljava/util/LinkedHashSet;

    .line 907
    .line 908
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->identities:Ljava/util/Map;

    .line 909
    .line 910
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 911
    .line 912
    .line 913
    move-result-object v0

    .line 914
    check-cast v0, Ljava/lang/Iterable;

    .line 915
    .line 916
    new-instance v1, Ljava/util/ArrayList;

    .line 917
    .line 918
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 919
    .line 920
    .line 921
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 922
    .line 923
    .line 924
    move-result-object v0

    .line 925
    :cond_39c
    :goto_39c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 926
    .line 927
    .line 928
    move-result v3

    .line 929
    if-eqz v3, :cond_3bf

    .line 930
    .line 931
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 932
    .line 933
    .line 934
    move-result-object v3

    .line 935
    move-object v5, v3

    .line 936
    check-cast v5, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 937
    .line 938
    iget-object v6, v5, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->oem:Ljava/lang/String;

    .line 939
    .line 940
    invoke-virtual {v6, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 941
    .line 942
    .line 943
    move-result v6

    .line 944
    if-eqz v6, :cond_39c

    .line 945
    .line 946
    iget-object v5, v5, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->socFamily:Ljava/lang/String;

    .line 947
    .line 948
    const-string v6, "qcom"

    .line 949
    .line 950
    invoke-virtual {v5, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 951
    .line 952
    .line 953
    move-result v5

    .line 954
    if-eqz v5, :cond_39c

    .line 955
    .line 956
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 957
    .line 958
    .line 959
    goto :goto_39c

    .line 960
    :cond_3bf
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 961
    .line 962
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 963
    .line 964
    .line 965
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 966
    .line 967
    .line 968
    move-result v3

    .line 969
    :goto_3c8
    if-ge v2, v3, :cond_3da

    .line 970
    .line 971
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 972
    .line 973
    .line 974
    move-result-object v4

    .line 975
    add-int/lit8 v2, v2, 0x1

    .line 976
    .line 977
    check-cast v4, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 978
    .line 979
    iget-object v4, v4, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->satelliteModelCodes:Ljava/util/Set;

    .line 980
    .line 981
    check-cast v4, Ljava/lang/Iterable;

    .line 982
    .line 983
    invoke-static {v4, v0}, Lkotlin/collections/CollectionsKt__MutableCollectionsKt;->addAll(Ljava/lang/Iterable;Ljava/util/AbstractCollection;)V

    .line 984
    .line 985
    .line 986
    goto :goto_3c8

    .line 987
    :cond_3da
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->qcomVivoSatelliteModels:Ljava/util/LinkedHashSet;

    .line 988
    .line 989
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/GeneratedOemPolicy;->VIVO_MODEL_POLICIES:Ljava/util/Map;

    .line 990
    .line 991
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 992
    .line 993
    .line 994
    move-result-object v0

    .line 995
    check-cast v0, Ljava/lang/Iterable;

    .line 996
    .line 997
    new-instance v1, Ljava/util/ArrayList;

    .line 998
    .line 999
    invoke-static {v0}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 1000
    .line 1001
    .line 1002
    move-result v2

    .line 1003
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 1004
    .line 1005
    .line 1006
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v0

    .line 1010
    :goto_3f1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1011
    .line 1012
    .line 1013
    move-result v2

    .line 1014
    if-eqz v2, :cond_408

    .line 1015
    .line 1016
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1017
    .line 1018
    .line 1019
    move-result-object v2

    .line 1020
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoModelPolicy;

    .line 1021
    .line 1022
    new-instance v3, Lkotlin/text/Regex;

    .line 1023
    .line 1024
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoModelPolicy;->cnOemPrefixPattern:Ljava/lang/String;

    .line 1025
    .line 1026
    invoke-direct {v3, v2}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 1027
    .line 1028
    .line 1029
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1030
    .line 1031
    .line 1032
    goto :goto_3f1

    .line 1033
    :cond_408
    sput-object v1, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->vivoCnOemRegexes:Ljava/util/ArrayList;

    .line 1034
    .line 1035
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/GeneratedOemPolicy;->VIVO_MODEL_POLICIES:Ljava/util/Map;

    .line 1036
    .line 1037
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 1038
    .line 1039
    .line 1040
    move-result-object v0

    .line 1041
    check-cast v0, Ljava/lang/Iterable;

    .line 1042
    .line 1043
    new-instance v1, Ljava/util/ArrayList;

    .line 1044
    .line 1045
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 1046
    .line 1047
    .line 1048
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1049
    .line 1050
    .line 1051
    move-result-object v0

    .line 1052
    :goto_41b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1053
    .line 1054
    .line 1055
    move-result v2

    .line 1056
    if-eqz v2, :cond_42d

    .line 1057
    .line 1058
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1059
    .line 1060
    .line 1061
    move-result-object v2

    .line 1062
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoModelPolicy;

    .line 1063
    .line 1064
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoModelPolicy;->productPrefixes:Ljava/util/List;

    .line 1065
    .line 1066
    invoke-static {v2, v1}, Lkotlin/collections/CollectionsKt__MutableCollectionsKt;->addAll(Ljava/lang/Iterable;Ljava/util/AbstractCollection;)V

    .line 1067
    .line 1068
    .line 1069
    goto :goto_41b

    .line 1070
    :cond_42d
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->distinct(Ljava/lang/Iterable;)Ljava/util/List;

    .line 1071
    .line 1072
    .line 1073
    move-result-object v3

    .line 1074
    new-instance v7, Lcom/xuannguyen/cmtoppo/UiTextKt$$ExternalSyntheticLambda0;

    .line 1075
    .line 1076
    const/16 v0, 0x19

    .line 1077
    .line 1078
    invoke-direct {v7, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt$$ExternalSyntheticLambda0;-><init>(B)V

    .line 1079
    .line 1080
    .line 1081
    const/16 v8, 0x1e

    .line 1082
    .line 1083
    const-string v4, "|"

    .line 1084
    .line 1085
    const/4 v5, 0x0

    .line 1086
    const/4 v6, 0x0

    .line 1087
    invoke-static/range {v3 .. v8}, Lkotlin/collections/CollectionsKt;->joinToString$default(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 1088
    .line 1089
    .line 1090
    move-result-object v0

    .line 1091
    new-instance v1, Lkotlin/text/Regex;

    .line 1092
    .line 1093
    const-string v2, "^(?:"

    .line 1094
    .line 1095
    const-string v3, ")[A-Z]*_EX_.*"

    .line 1096
    .line 1097
    invoke-static {v2, v0, v3}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1098
    .line 1099
    .line 1100
    move-result-object v0

    .line 1101
    invoke-direct {v1, v0}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 1102
    .line 1103
    .line 1104
    sput-object v1, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->vivoGloOemRegex:Lkotlin/text/Regex;

    .line 1105
    .line 1106
    return-void
.end method

.method public static cnModelCodesFor(Ljava/lang/String;)Ljava/util/Set;
    .registers 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->identities:Ljava/util/Map;

    .line 5
    .line 6
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 11
    .line 12
    if-eqz p0, :cond_10

    .line 13
    .line 14
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->cnModelCodes:Ljava/util/Set;

    .line 15
    .line 16
    goto :goto_11

    .line 17
    :cond_10
    const/4 p0, 0x0

    .line 18
    :goto_11
    if-nez p0, :cond_15

    .line 19
    .line 20
    sget-object p0, Lkotlin/collections/EmptySet;->INSTANCE:Lkotlin/collections/EmptySet;

    .line 21
    .line 22
    :cond_15
    return-object p0
.end method

.method public static final varargs detectFirmwareMarket$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;
    .registers 7

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_2
    const/4 v2, 0x0

    .line 4
    if-ge v1, v0, :cond_1b

    .line 5
    .line 6
    aget-object v3, p1, v1

    .line 7
    .line 8
    invoke-interface {p0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    check-cast v3, Ljava/lang/String;

    .line 13
    .line 14
    if-eqz v3, :cond_16

    .line 15
    .line 16
    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-nez v4, :cond_16

    .line 21
    .line 22
    move-object v2, v3

    .line 23
    :cond_16
    if-nez v2, :cond_1b

    .line 24
    .line 25
    add-int/lit8 v1, v1, 0x1

    .line 26
    .line 27
    goto :goto_2

    .line 28
    :cond_1b
    if-nez v2, :cond_20

    .line 29
    .line 30
    const-string p0, ""

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_20
    return-object v2
.end method

.method public static deviceByProject(Ljava/lang/String;)Ljava/lang/String;
    .registers 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->identityByProjectAlias:Lkotlin/collections/builders/MapBuilder;

    .line 13
    .line 14
    invoke-virtual {v0, p0}, Lkotlin/collections/builders/MapBuilder;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 19
    .line 20
    if-eqz p0, :cond_18

    .line 21
    .line 22
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->deviceId:Ljava/lang/String;

    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_18
    const/4 p0, 0x0

    .line 26
    return-object p0
.end method

.method public static globalDeviceByFingerprint(Ljava/lang/String;)Ljava/lang/String;
    .registers 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    new-array v1, v0, [C

    .line 6
    .line 7
    const/16 v2, 0x2f

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    aput-char v2, v1, v3

    .line 11
    .line 12
    invoke-static {p0, v1}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x3

    .line 21
    if-lt v1, v2, :cond_58

    .line 22
    .line 23
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Ljava/lang/CharSequence;

    .line 28
    .line 29
    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_58

    .line 34
    .line 35
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Ljava/lang/CharSequence;

    .line 40
    .line 41
    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_2f

    .line 46
    .line 47
    goto :goto_58

    .line 48
    :cond_2f
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    new-instance v0, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v1, "/"

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->primaryGlobalOwnerByBrandProduct:Lkotlin/collections/builders/MapBuilder;

    .line 77
    .line 78
    invoke-virtual {v0, p0}, Lkotlin/collections/builders/MapBuilder;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 83
    .line 84
    if-eqz p0, :cond_58

    .line 85
    .line 86
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->deviceId:Ljava/lang/String;

    .line 87
    .line 88
    return-object p0

    .line 89
    :cond_58
    :goto_58
    const/4 p0, 0x0

    .line 90
    return-object p0
.end method

.method public static globalModelCodesFor(Ljava/lang/String;)Ljava/util/Set;
    .registers 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->identities:Ljava/util/Map;

    .line 5
    .line 6
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 11
    .line 12
    if-eqz p0, :cond_10

    .line 13
    .line 14
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->globalModelCodes:Ljava/util/Set;

    .line 15
    .line 16
    goto :goto_11

    .line 17
    :cond_10
    const/4 p0, 0x0

    .line 18
    :goto_11
    if-nez p0, :cond_15

    .line 19
    .line 20
    sget-object p0, Lkotlin/collections/EmptySet;->INSTANCE:Lkotlin/collections/EmptySet;

    .line 21
    .line 22
    :cond_15
    return-object p0
.end method

.method public static hasManifestMismatch(Ljava/lang/String;Ljava/lang/String;)Z
    .registers 6

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    invoke-static {p1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->identityByProjectAlias:Lkotlin/collections/builders/MapBuilder;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lkotlin/collections/builders/MapBuilder;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    if-nez p1, :cond_1a

    .line 25
    .line 26
    goto :goto_29

    .line 27
    :cond_1a
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->globalDeviceByFingerprint(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    if-nez v1, :cond_21

    .line 32
    .line 33
    goto :goto_29

    .line 34
    :cond_21
    iget-object v2, p1, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->deviceId:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_2a

    .line 41
    .line 42
    :goto_29
    return v0

    .line 43
    :cond_2a
    const/4 v1, 0x1

    .line 44
    new-array v2, v1, [C

    .line 45
    .line 46
    const/16 v3, 0x2f

    .line 47
    .line 48
    aput-char v3, v2, v0

    .line 49
    .line 50
    invoke-static {p0, v2}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-static {v1, p0}, Lkotlin/collections/CollectionsKt;->getOrNull(ILjava/util/List;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    check-cast p0, Ljava/lang/String;

    .line 59
    .line 60
    if-nez p0, :cond_3f

    .line 61
    .line 62
    const-string p0, ""

    .line 63
    .line 64
    :cond_3f
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->sharedGlobalBaseFpProducts:Ljava/util/Set;

    .line 65
    .line 66
    invoke-interface {p1, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    xor-int/2addr p0, v1

    .line 71
    return p0
.end method

.method public static hasVivoSatellite(Ljava/lang/String;Ljava/lang/String;Z)Z
    .registers 3

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    if-nez p2, :cond_a

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_a
    invoke-static {p1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    if-nez p2, :cond_1a

    .line 16
    .line 17
    const-string p2, "0"

    .line 18
    .line 19
    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-nez p1, :cond_1a

    .line 24
    .line 25
    const/4 p0, 0x1

    .line 26
    return p0

    .line 27
    :cond_1a
    sget-object p1, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->allVivoSatelliteModels:Ljava/util/LinkedHashSet;

    .line 28
    .line 29
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->normalizeModelCode(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-interface {p1, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    return p0
.end method

.method public static isVivoCnOemName(Ljava/lang/String;)Z
    .registers 6

    .line 1
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x0

    .line 14
    if-lez v0, :cond_31

    .line 15
    .line 16
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->vivoCnOemRegexes:Ljava/util/ArrayList;

    .line 17
    .line 18
    if-eqz v0, :cond_1a

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1a

    .line 25
    .line 26
    goto :goto_31

    .line 27
    :cond_1a
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    move v3, v1

    .line 32
    :cond_1f
    if-ge v3, v2, :cond_31

    .line 33
    .line 34
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    add-int/lit8 v3, v3, 0x1

    .line 39
    .line 40
    check-cast v4, Lkotlin/text/Regex;

    .line 41
    .line 42
    invoke-virtual {v4, p0}, Lkotlin/text/Regex;->containsMatchIn(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_1f

    .line 47
    .line 48
    const/4 p0, 0x1

    .line 49
    return p0

    .line 50
    :cond_31
    :goto_31
    return v1
.end method

.method public static isVivoProps(Ljava/util/Map;)Z
    .registers 4

    .line 1
    const-string v0, "ro.vivo.hardware.version"

    .line 2
    .line 3
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eqz v0, :cond_13

    .line 11
    .line 12
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    xor-int/2addr v0, v1

    .line 17
    if-ne v0, v1, :cond_13

    .line 18
    .line 19
    goto :goto_58

    .line 20
    :cond_13
    const-string v0, "ro.vivo.os.version"

    .line 21
    .line 22
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Ljava/lang/String;

    .line 27
    .line 28
    if-eqz v0, :cond_25

    .line 29
    .line 30
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    xor-int/2addr v0, v1

    .line 35
    if-ne v0, v1, :cond_25

    .line 36
    .line 37
    goto :goto_58

    .line 38
    :cond_25
    const-string v0, "ro.vivo.product.version"

    .line 39
    .line 40
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Ljava/lang/String;

    .line 45
    .line 46
    if-eqz v0, :cond_37

    .line 47
    .line 48
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    xor-int/2addr v0, v1

    .line 53
    if-ne v0, v1, :cond_37

    .line 54
    .line 55
    goto :goto_58

    .line 56
    :cond_37
    const-string v0, "ro.product.brand"

    .line 57
    .line 58
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Ljava/lang/String;

    .line 63
    .line 64
    const-string v2, "vivo"

    .line 65
    .line 66
    invoke-static {v0, v2}, Lkotlin/text/StringsKt__StringsJVMKt;->equals(Ljava/lang/String;Ljava/lang/String;)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-nez v0, :cond_58

    .line 71
    .line 72
    const-string v0, "ro.product.manufacturer"

    .line 73
    .line 74
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    check-cast p0, Ljava/lang/String;

    .line 79
    .line 80
    invoke-static {p0, v2}, Lkotlin/text/StringsKt__StringsJVMKt;->equals(Ljava/lang/String;Ljava/lang/String;)Z

    .line 81
    .line 82
    .line 83
    move-result p0

    .line 84
    if-eqz p0, :cond_56

    .line 85
    .line 86
    goto :goto_58

    .line 87
    :cond_56
    const/4 p0, 0x0

    .line 88
    return p0

    .line 89
    :cond_58
    :goto_58
    return v1
.end method

.method public static matchesKernelRootProduct(Ljava/lang/String;Ljava/lang/String;Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
    .registers 13

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    new-array v1, v0, [C

    .line 15
    .line 16
    const/16 v2, 0x2f

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    aput-char v2, v1, v3

    .line 20
    .line 21
    invoke-static {p4, v1}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const/4 v4, 0x3

    .line 30
    const/4 v5, 0x0

    .line 31
    if-lt v2, v4, :cond_21

    .line 32
    .line 33
    goto :goto_22

    .line 34
    :cond_21
    move-object v1, v5

    .line 35
    :goto_22
    if-eqz v1, :cond_fc

    .line 36
    .line 37
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Ljava/lang/String;

    .line 42
    .line 43
    if-eqz v1, :cond_fc

    .line 44
    .line 45
    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-nez v2, :cond_33

    .line 50
    .line 51
    move-object v5, v1

    .line 52
    :cond_33
    if-nez v5, :cond_37

    .line 53
    .line 54
    goto/16 :goto_fc

    .line 55
    .line 56
    :cond_37
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->identities:Ljava/util/Map;

    .line 57
    .line 58
    invoke-interface {v1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 63
    .line 64
    const-string v2, "GLO"

    .line 65
    .line 66
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    if-eqz v4, :cond_7e

    .line 71
    .line 72
    if-eqz v1, :cond_7e

    .line 73
    .line 74
    iget-object v4, v1, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->manifestAliasPeers:Ljava/util/Set;

    .line 75
    .line 76
    move-object v6, v4

    .line 77
    check-cast v6, Ljava/util/Collection;

    .line 78
    .line 79
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 80
    .line 81
    .line 82
    move-result v6

    .line 83
    if-nez v6, :cond_7e

    .line 84
    .line 85
    invoke-static {p5}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->deviceByProject(Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p5

    .line 89
    if-eqz p5, :cond_62

    .line 90
    .line 91
    invoke-virtual {p5, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    if-nez v6, :cond_62

    .line 96
    .line 97
    goto/16 :goto_fc

    .line 98
    .line 99
    :cond_62
    invoke-interface {p2, v5}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v6

    .line 103
    if-eqz v6, :cond_6a

    .line 104
    .line 105
    goto/16 :goto_fb

    .line 106
    .line 107
    :cond_6a
    invoke-static {p4}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->globalDeviceByFingerprint(Ljava/lang/String;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p4

    .line 111
    invoke-static {p5, p0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result p0

    .line 115
    if-eqz p0, :cond_7e

    .line 116
    .line 117
    if-eqz p4, :cond_7e

    .line 118
    .line 119
    invoke-interface {v4, p4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result p0

    .line 123
    if-eqz p0, :cond_7e

    .line 124
    .line 125
    goto/16 :goto_fb

    .line 126
    .line 127
    :cond_7e
    invoke-interface {p2, v5}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result p0

    .line 131
    if-eqz p0, :cond_86

    .line 132
    .line 133
    goto/16 :goto_fb

    .line 134
    .line 135
    :cond_86
    if-nez v1, :cond_8a

    .line 136
    .line 137
    goto/16 :goto_fc

    .line 138
    .line 139
    :cond_8a
    iget-object p0, v1, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->cnKernelSeedProducts:Ljava/util/Set;

    .line 140
    .line 141
    iget-object p4, v1, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->oem:Ljava/lang/String;

    .line 142
    .line 143
    const-string p5, "vivo"

    .line 144
    .line 145
    invoke-virtual {p4, p5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result p4

    .line 149
    if-eqz p4, :cond_fc

    .line 150
    .line 151
    move-object p4, p0

    .line 152
    check-cast p4, Ljava/util/Collection;

    .line 153
    .line 154
    invoke-interface {p4}, Ljava/util/Collection;->isEmpty()Z

    .line 155
    .line 156
    .line 157
    move-result p4

    .line 158
    const-string p5, "CN"

    .line 159
    .line 160
    if-nez p4, :cond_ce

    .line 161
    .line 162
    invoke-static {p1, p5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result p4

    .line 166
    if-eqz p4, :cond_e5

    .line 167
    .line 168
    check-cast p0, Ljava/lang/Iterable;

    .line 169
    .line 170
    instance-of p4, p0, Ljava/util/Collection;

    .line 171
    .line 172
    if-eqz p4, :cond_b7

    .line 173
    .line 174
    move-object p4, p0

    .line 175
    check-cast p4, Ljava/util/Collection;

    .line 176
    .line 177
    invoke-interface {p4}, Ljava/util/Collection;->isEmpty()Z

    .line 178
    .line 179
    .line 180
    move-result p4

    .line 181
    if-eqz p4, :cond_b7

    .line 182
    .line 183
    goto :goto_e5

    .line 184
    :cond_b7
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    :cond_bb
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 189
    .line 190
    .line 191
    move-result p4

    .line 192
    if-eqz p4, :cond_e5

    .line 193
    .line 194
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object p4

    .line 198
    check-cast p4, Ljava/lang/String;

    .line 199
    .line 200
    invoke-interface {p2, p4}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result p4

    .line 204
    if-eqz p4, :cond_bb

    .line 205
    .line 206
    goto :goto_dc

    .line 207
    :cond_ce
    if-eqz p1, :cond_d6

    .line 208
    .line 209
    invoke-virtual {p1, p5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result p0

    .line 213
    if-eqz p0, :cond_e5

    .line 214
    .line 215
    :cond_d6
    invoke-virtual {p3, p5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    move-result p0

    .line 219
    if-eqz p0, :cond_e5

    .line 220
    .line 221
    :goto_dc
    iget-object p0, v1, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->allowedCnFpProducts:Ljava/util/LinkedHashSet;

    .line 222
    .line 223
    invoke-interface {p0, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result p0

    .line 227
    if-eqz p0, :cond_e5

    .line 228
    .line 229
    goto :goto_fb

    .line 230
    :cond_e5
    :goto_e5
    if-eqz p1, :cond_ed

    .line 231
    .line 232
    invoke-virtual {p1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result p0

    .line 236
    if-eqz p0, :cond_fc

    .line 237
    .line 238
    :cond_ed
    invoke-virtual {p3, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result p0

    .line 242
    if-eqz p0, :cond_fc

    .line 243
    .line 244
    iget-object p0, v1, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->allowedGlobalFpProducts:Ljava/util/LinkedHashSet;

    .line 245
    .line 246
    invoke-interface {p0, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    move-result p0

    .line 250
    if-eqz p0, :cond_fc

    .line 251
    .line 252
    :goto_fb
    return v0

    .line 253
    :cond_fc
    :goto_fc
    return v3
.end method

.method public static needsCnBaselineUpdate(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
    .registers 13

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/GeneratedOemPolicy;->CN_BASELINE_GATES:Ljava/util/Map;

    .line 17
    .line 18
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/GeneratedCnBaselineGate;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    if-nez p0, :cond_1b

    .line 26
    .line 27
    goto :goto_79

    .line 28
    :cond_1b
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/GeneratedCnBaselineGate;->requiredKernel:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/GeneratedCnBaselineGate;->requiredVersionMax:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/GeneratedCnBaselineGate;->requiredVersionMin:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/core/GeneratedCnBaselineGate;->outdatedVersionMax:Ljava/lang/String;

    .line 35
    .line 36
    iget-object v5, p0, Lcom/xuannguyen/cmtoppo/core/GeneratedCnBaselineGate;->outdatedVersionMin:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v6, p0, Lcom/xuannguyen/cmtoppo/core/GeneratedCnBaselineGate;->projectId:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {p1, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-eqz p1, :cond_79

    .line 45
    .line 46
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/GeneratedCnBaselineGate;->fingerprintPrefix:Ljava/lang/String;

    .line 47
    .line 48
    invoke-static {p2, p0, v0}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    if-eqz p0, :cond_79

    .line 53
    .line 54
    const-string p0, "CN"

    .line 55
    .line 56
    invoke-virtual {p3, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-nez p0, :cond_3e

    .line 61
    .line 62
    goto :goto_79

    .line 63
    :cond_3e
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    if-lez p0, :cond_4f

    .line 68
    .line 69
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    if-lez p0, :cond_4f

    .line 74
    .line 75
    invoke-static {p4, v5, v4}, Landroidx/tracing/Trace;->inRange(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    return p0

    .line 80
    :cond_4f
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 81
    .line 82
    .line 83
    move-result p0

    .line 84
    const/4 p1, 0x1

    .line 85
    if-lez p0, :cond_64

    .line 86
    .line 87
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 88
    .line 89
    .line 90
    move-result p0

    .line 91
    if-lez p0, :cond_64

    .line 92
    .line 93
    invoke-static {p4, v3, v2}, Landroidx/tracing/Trace;->inRange(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 94
    .line 95
    .line 96
    move-result p0

    .line 97
    if-nez p0, :cond_64

    .line 98
    .line 99
    move p0, p1

    .line 100
    goto :goto_65

    .line 101
    :cond_64
    move p0, v0

    .line 102
    :goto_65
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 103
    .line 104
    .line 105
    move-result p2

    .line 106
    if-lez p2, :cond_73

    .line 107
    .line 108
    invoke-virtual {p5, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result p2

    .line 112
    if-nez p2, :cond_73

    .line 113
    .line 114
    move p2, p1

    .line 115
    goto :goto_74

    .line 116
    :cond_73
    move p2, v0

    .line 117
    :goto_74
    if-nez p0, :cond_78

    .line 118
    .line 119
    if-eqz p2, :cond_79

    .line 120
    .line 121
    :cond_78
    return p1

    .line 122
    :cond_79
    :goto_79
    return v0
.end method

.method public static normalizeModelCode(Ljava/lang/String;)Ljava/lang/String;
    .registers 2

    .line 1
    invoke-static {p0, p0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    const-string v0, "_RU"

    .line 15
    .line 16
    invoke-static {p0, v0}, Lkotlin/text/StringsKt;->removeSuffix(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static final varargs resolveFromProps$first$55(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;
    .registers 7

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_2
    const/4 v2, 0x0

    .line 4
    if-ge v1, v0, :cond_1b

    .line 5
    .line 6
    aget-object v3, p1, v1

    .line 7
    .line 8
    invoke-interface {p0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    check-cast v3, Ljava/lang/String;

    .line 13
    .line 14
    if-eqz v3, :cond_16

    .line 15
    .line 16
    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-nez v4, :cond_16

    .line 21
    .line 22
    move-object v2, v3

    .line 23
    :cond_16
    if-nez v2, :cond_1b

    .line 24
    .line 25
    add-int/lit8 v1, v1, 0x1

    .line 26
    .line 27
    goto :goto_2

    .line 28
    :cond_1b
    if-nez v2, :cond_20

    .line 29
    .line 30
    const-string p0, ""

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_20
    return-object v2
.end method

.method public static resolveVivoProjectInternal(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;
    .registers 13

    .line 1
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p2}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->normalizeModelCode(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-static {p3}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    invoke-static {p4}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 30
    .line 31
    .line 32
    move-result-object p4

    .line 33
    invoke-virtual {p4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p4

    .line 37
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->vivoOwnerByGlobalModel:Lkotlin/collections/builders/MapBuilder;

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    const-string v3, ""

    .line 45
    .line 46
    const/4 v4, 0x0

    .line 47
    if-lez v0, :cond_c9

    .line 48
    .line 49
    sget-object p1, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->vivoCnHwOwner:Lkotlin/collections/builders/MapBuilder;

    .line 50
    .line 51
    invoke-virtual {p1, p0}, Lkotlin/collections/builders/MapBuilder;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 56
    .line 57
    const/4 v0, 0x1

    .line 58
    if-eqz p1, :cond_69

    .line 59
    .line 60
    iget-object v1, p1, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->primaryCnProjectId:Ljava/lang/String;

    .line 61
    .line 62
    iget-object v2, p1, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->cnSharedBaseOverrides:Ljava/util/List;

    .line 63
    .line 64
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    :cond_43
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    if-eqz v5, :cond_57

    .line 73
    .line 74
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    move-object v6, v5

    .line 79
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoSharedBaseRule;

    .line 80
    .line 81
    invoke-static {p2, p3, p4, v6, v0}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->resolveVivoProjectInternal$matchesSharedOverride(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/GeneratedVivoSharedBaseRule;Z)Z

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    if-eqz v6, :cond_43

    .line 86
    .line 87
    move-object v4, v5

    .line 88
    :cond_57
    check-cast v4, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoSharedBaseRule;

    .line 89
    .line 90
    if-eqz v4, :cond_5e

    .line 91
    .line 92
    iget-object p0, v4, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoSharedBaseRule;->peerProjectId:Ljava/lang/String;

    .line 93
    .line 94
    return-object p0

    .line 95
    :cond_5e
    invoke-virtual {p0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result p0

    .line 99
    invoke-static {p5, p2, p1, p0}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->resolveVivoProjectInternal$modelAllowedForCn(ZLjava/lang/String;Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;Z)Z

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    if-eqz p0, :cond_164

    .line 104
    .line 105
    return-object v1

    .line 106
    :cond_69
    sget-object p1, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->vivoGloHwOwner:Lkotlin/collections/builders/MapBuilder;

    .line 107
    .line 108
    invoke-virtual {p1, p0}, Lkotlin/collections/builders/MapBuilder;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 113
    .line 114
    if-eqz p1, :cond_b3

    .line 115
    .line 116
    iget-object p0, p1, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->globalSharedBaseOverrides:Ljava/util/List;

    .line 117
    .line 118
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    :cond_79
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    if-eqz v1, :cond_8d

    .line 127
    .line 128
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    move-object v2, v1

    .line 133
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoSharedBaseRule;

    .line 134
    .line 135
    invoke-static {p2, p3, p4, v2, v0}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->resolveVivoProjectInternal$matchesSharedOverride(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/GeneratedVivoSharedBaseRule;Z)Z

    .line 136
    .line 137
    .line 138
    move-result v2

    .line 139
    if-eqz v2, :cond_79

    .line 140
    .line 141
    move-object v4, v1

    .line 142
    :cond_8d
    check-cast v4, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoSharedBaseRule;

    .line 143
    .line 144
    if-eqz v4, :cond_94

    .line 145
    .line 146
    iget-object p0, v4, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoSharedBaseRule;->peerProjectId:Ljava/lang/String;

    .line 147
    .line 148
    return-object p0

    .line 149
    :cond_94
    if-nez p5, :cond_97

    .line 150
    .line 151
    goto :goto_b0

    .line 152
    :cond_97
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 153
    .line 154
    .line 155
    move-result p0

    .line 156
    if-nez p0, :cond_9e

    .line 157
    .line 158
    goto :goto_b0

    .line 159
    :cond_9e
    iget-object p0, p1, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->globalModelCodes:Ljava/util/Set;

    .line 160
    .line 161
    invoke-interface {p0, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result p0

    .line 165
    if-nez p0, :cond_b0

    .line 166
    .line 167
    iget-object p0, p1, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->cnModelCodes:Ljava/util/Set;

    .line 168
    .line 169
    invoke-interface {p0, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result p0

    .line 173
    if-eqz p0, :cond_af

    .line 174
    .line 175
    goto :goto_b0

    .line 176
    :cond_af
    return-object v3

    .line 177
    :cond_b0
    :goto_b0
    iget-object p0, p1, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->primaryGlobalProjectId:Ljava/lang/String;

    .line 178
    .line 179
    return-object p0

    .line 180
    :cond_b3
    const-string p1, "_EX"

    .line 181
    .line 182
    invoke-static {p0, p1, v2}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 183
    .line 184
    .line 185
    move-result p1

    .line 186
    if-eqz p1, :cond_c6

    .line 187
    .line 188
    invoke-virtual {v1, p2}, Lkotlin/collections/builders/MapBuilder;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 193
    .line 194
    if-eqz p1, :cond_c6

    .line 195
    .line 196
    iget-object p0, p1, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->primaryGlobalProjectId:Ljava/lang/String;

    .line 197
    .line 198
    return-object p0

    .line 199
    :cond_c6
    if-nez p5, :cond_164

    .line 200
    .line 201
    return-object p0

    .line 202
    :cond_c9
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 203
    .line 204
    .line 205
    move-result p0

    .line 206
    if-lez p0, :cond_14c

    .line 207
    .line 208
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->vivoCnSysProductOwner:Lkotlin/collections/builders/MapBuilder;

    .line 209
    .line 210
    invoke-virtual {p0, p1}, Lkotlin/collections/builders/MapBuilder;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object p0

    .line 214
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 215
    .line 216
    if-eqz p0, :cond_104

    .line 217
    .line 218
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->cnSharedBaseOverrides:Ljava/util/List;

    .line 219
    .line 220
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    :cond_df
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 225
    .line 226
    .line 227
    move-result v5

    .line 228
    if-eqz v5, :cond_f3

    .line 229
    .line 230
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v5

    .line 234
    move-object v6, v5

    .line 235
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoSharedBaseRule;

    .line 236
    .line 237
    invoke-static {p2, p3, p4, v6, v2}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->resolveVivoProjectInternal$matchesSharedOverride(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/GeneratedVivoSharedBaseRule;Z)Z

    .line 238
    .line 239
    .line 240
    move-result v6

    .line 241
    if-eqz v6, :cond_df

    .line 242
    .line 243
    goto :goto_f4

    .line 244
    :cond_f3
    move-object v5, v4

    .line 245
    :goto_f4
    check-cast v5, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoSharedBaseRule;

    .line 246
    .line 247
    if-eqz v5, :cond_fb

    .line 248
    .line 249
    iget-object p0, v5, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoSharedBaseRule;->peerProjectId:Ljava/lang/String;

    .line 250
    .line 251
    return-object p0

    .line 252
    :cond_fb
    invoke-static {p5, p2, p0, v2}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->resolveVivoProjectInternal$modelAllowedForCn(ZLjava/lang/String;Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;Z)Z

    .line 253
    .line 254
    .line 255
    move-result v0

    .line 256
    if-eqz v0, :cond_104

    .line 257
    .line 258
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->primaryCnProjectId:Ljava/lang/String;

    .line 259
    .line 260
    return-object p0

    .line 261
    :cond_104
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->vivoGloSysProductOwner:Lkotlin/collections/builders/MapBuilder;

    .line 262
    .line 263
    invoke-virtual {p0, p1}, Lkotlin/collections/builders/MapBuilder;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object p0

    .line 267
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 268
    .line 269
    if-eqz p0, :cond_14c

    .line 270
    .line 271
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->globalSharedBaseOverrides:Ljava/util/List;

    .line 272
    .line 273
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 274
    .line 275
    .line 276
    move-result-object p1

    .line 277
    :cond_114
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 278
    .line 279
    .line 280
    move-result v0

    .line 281
    if-eqz v0, :cond_128

    .line 282
    .line 283
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    move-object v5, v0

    .line 288
    check-cast v5, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoSharedBaseRule;

    .line 289
    .line 290
    invoke-static {p2, p3, p4, v5, v2}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->resolveVivoProjectInternal$matchesSharedOverride(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/GeneratedVivoSharedBaseRule;Z)Z

    .line 291
    .line 292
    .line 293
    move-result v5

    .line 294
    if-eqz v5, :cond_114

    .line 295
    .line 296
    move-object v4, v0

    .line 297
    :cond_128
    check-cast v4, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoSharedBaseRule;

    .line 298
    .line 299
    if-eqz v4, :cond_12f

    .line 300
    .line 301
    iget-object p0, v4, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoSharedBaseRule;->peerProjectId:Ljava/lang/String;

    .line 302
    .line 303
    return-object p0

    .line 304
    :cond_12f
    if-nez p5, :cond_132

    .line 305
    .line 306
    goto :goto_149

    .line 307
    :cond_132
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 308
    .line 309
    .line 310
    move-result p1

    .line 311
    if-nez p1, :cond_139

    .line 312
    .line 313
    goto :goto_149

    .line 314
    :cond_139
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->globalModelCodes:Ljava/util/Set;

    .line 315
    .line 316
    invoke-interface {p1, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 317
    .line 318
    .line 319
    move-result p1

    .line 320
    if-nez p1, :cond_149

    .line 321
    .line 322
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->cnModelCodes:Ljava/util/Set;

    .line 323
    .line 324
    invoke-interface {p1, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 325
    .line 326
    .line 327
    move-result p1

    .line 328
    if-eqz p1, :cond_14c

    .line 329
    .line 330
    :cond_149
    :goto_149
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->primaryGlobalProjectId:Ljava/lang/String;

    .line 331
    .line 332
    return-object p0

    .line 333
    :cond_14c
    invoke-virtual {v1, p2}, Lkotlin/collections/builders/MapBuilder;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 334
    .line 335
    .line 336
    move-result-object p0

    .line 337
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 338
    .line 339
    if-eqz p0, :cond_157

    .line 340
    .line 341
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->primaryGlobalProjectId:Ljava/lang/String;

    .line 342
    .line 343
    return-object p0

    .line 344
    :cond_157
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->vivoOwnerByCnModel:Lkotlin/collections/builders/MapBuilder;

    .line 345
    .line 346
    invoke-virtual {p0, p2}, Lkotlin/collections/builders/MapBuilder;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object p0

    .line 350
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 351
    .line 352
    if-eqz p0, :cond_164

    .line 353
    .line 354
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->primaryCnProjectId:Ljava/lang/String;

    .line 355
    .line 356
    return-object p0

    .line 357
    :cond_164
    return-object v3
.end method

.method public static final resolveVivoProjectInternal$matchesSharedOverride(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/GeneratedVivoSharedBaseRule;Z)Z
    .registers 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p4, :cond_8

    .line 3
    .line 4
    iget-boolean p4, p3, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoSharedBaseRule;->applyToHardwareVersion:Z

    .line 5
    .line 6
    if-nez p4, :cond_8

    .line 7
    .line 8
    goto :goto_4b

    .line 9
    :cond_8
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result p4

    .line 13
    if-lez p4, :cond_16

    .line 14
    .line 15
    iget-object p4, p3, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoSharedBaseRule;->peerModelCodes:Ljava/util/LinkedHashSet;

    .line 16
    .line 17
    invoke-interface {p4, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_49

    .line 22
    .line 23
    :cond_16
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-lez p0, :cond_24

    .line 28
    .line 29
    iget-object p0, p3, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoSharedBaseRule;->peerOtaOverlayParts:Ljava/util/Set;

    .line 30
    .line 31
    invoke-interface {p0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-nez p0, :cond_49

    .line 36
    .line 37
    :cond_24
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-lez p0, :cond_4b

    .line 42
    .line 43
    iget-object p0, p3, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoSharedBaseRule;->peerOemNamePrefixes:Ljava/util/List;

    .line 44
    .line 45
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_33

    .line 50
    .line 51
    goto :goto_4b

    .line 52
    :cond_33
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    :cond_37
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_4b

    .line 61
    .line 62
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    check-cast p1, Ljava/lang/String;

    .line 67
    .line 68
    invoke-static {p2, p1, v0}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-eqz p1, :cond_37

    .line 73
    .line 74
    :cond_49
    const/4 p0, 0x1

    .line 75
    return p0

    .line 76
    :cond_4b
    :goto_4b
    return v0
.end method

.method public static final resolveVivoProjectInternal$modelAllowedForCn(ZLjava/lang/String;Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;Z)Z
    .registers 4

    .line 1
    if-nez p0, :cond_3

    .line 2
    .line 3
    goto :goto_25

    .line 4
    :cond_3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    if-nez p0, :cond_10

    .line 9
    .line 10
    if-eqz p3, :cond_25

    .line 11
    .line 12
    iget-boolean p0, p2, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->requireNonBlankModelOnPrimaryCnMa:Z

    .line 13
    .line 14
    if-nez p0, :cond_27

    .line 15
    .line 16
    goto :goto_25

    .line 17
    :cond_10
    iget-object p0, p2, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->cnModelCodes:Ljava/util/Set;

    .line 18
    .line 19
    invoke-interface {p0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_19

    .line 24
    .line 25
    goto :goto_25

    .line 26
    :cond_19
    iget-boolean p0, p2, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->acceptsGlobalModelOnCnHardware:Z

    .line 27
    .line 28
    if-eqz p0, :cond_27

    .line 29
    .line 30
    iget-object p0, p2, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->globalModelCodes:Ljava/util/Set;

    .line 31
    .line 32
    invoke-interface {p0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-eqz p0, :cond_27

    .line 37
    .line 38
    :cond_25
    :goto_25
    const/4 p0, 0x1

    .line 39
    return p0

    .line 40
    :cond_27
    const/4 p0, 0x0

    .line 41
    return p0
.end method

.method public static vivoDeviceByModelCode(Ljava/lang/String;)Ljava/lang/String;
    .registers 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->normalizeModelCode(Ljava/lang/String;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_e

    .line 13
    .line 14
    goto :goto_26

    .line 15
    :cond_e
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->vivoOwnerByCnModel:Lkotlin/collections/builders/MapBuilder;

    .line 16
    .line 17
    invoke-virtual {v0, p0}, Lkotlin/collections/builders/MapBuilder;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 22
    .line 23
    if-nez v0, :cond_21

    .line 24
    .line 25
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->vivoOwnerByGlobalModel:Lkotlin/collections/builders/MapBuilder;

    .line 26
    .line 27
    invoke-virtual {v0, p0}, Lkotlin/collections/builders/MapBuilder;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    move-object v0, p0

    .line 32
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 33
    .line 34
    :cond_21
    if-eqz v0, :cond_26

    .line 35
    .line 36
    iget-object p0, v0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->deviceId:Ljava/lang/String;

    .line 37
    .line 38
    return-object p0

    .line 39
    :cond_26
    :goto_26
    const/4 p0, 0x0

    .line 40
    return-object p0
.end method

.method public static vivoDeviceId(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .registers 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->identityByProjectAlias:Lkotlin/collections/builders/MapBuilder;

    .line 16
    .line 17
    invoke-virtual {v0, p0}, Lkotlin/collections/builders/MapBuilder;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    if-eqz p0, :cond_29

    .line 25
    .line 26
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->oem:Ljava/lang/String;

    .line 27
    .line 28
    const-string v2, "vivo"

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_24

    .line 35
    .line 36
    goto :goto_25

    .line 37
    :cond_24
    move-object p0, v0

    .line 38
    :goto_25
    if-eqz p0, :cond_29

    .line 39
    .line 40
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->deviceId:Ljava/lang/String;

    .line 41
    .line 42
    :cond_29
    if-nez v0, :cond_30

    .line 43
    .line 44
    invoke-static {p1}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->vivoDeviceByModelCode(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0

    .line 49
    :cond_30
    return-object v0
.end method
