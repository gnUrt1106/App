###### Class com.xuannguyen.cmtoppo.core.EnginePackageKt (com.xuannguyen.cmtoppo.core.EnginePackageKt)
.class public abstract Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# static fields
.field public static final DISPLAY_LABEL_TRIM:[C

.field public static final EP_DECIMAL_REGEX:Lkotlin/text/Regex;

.field public static final EP_FAMILY_REGEX:Lkotlin/text/Regex;

.field public static final EP_FULL_KEYS:Ljava/util/Set;

.field public static final EP_HEX64_REGEX:Lkotlin/text/Regex;

.field public static final EP_LITE_ALLOWED_KEYS:Ljava/util/LinkedHashSet;

.field public static final EP_LITE_BASE_KEYS:Ljava/util/Set;

.field public static final EP_MARKET_KEY_REGEX:Lkotlin/text/Regex;

.field public static final EP_OUTER_ZIP_NAME_REGEX:Lkotlin/text/Regex;

.field public static final EP_POSITIVE_INT_REGEX:Lkotlin/text/Regex;

.field public static final EP_PROJECT_REGEX:Lkotlin/text/Regex;

.field public static final EP_RAW_ZIP_FULL_KEYS:Ljava/util/LinkedHashSet;

.field public static final EP_RAW_ZIP_LITE_ALLOWED_KEYS:Ljava/util/LinkedHashSet;

.field public static final EP_SPL_REGEX:Lkotlin/text/Regex;

.field public static final EP_VIVO_NOTICE_REGEX:Lkotlin/text/Regex;

.field public static final EP_VIVO_PACKAGE_ALLOWED_KEYS:Ljava/util/LinkedHashSet;

.field public static final EP_VIVO_PACKAGE_REQUIRED_KEYS:Ljava/util/Set;

.field public static final OPLUS_CN_CODE_REGEX:Lkotlin/text/Regex;

.field public static final OPLUS_REGION_FAMILY_REGEX:Lkotlin/text/Regex;

.field public static final VIVO_CN_TARGET_OEM_REGEX:Lkotlin/text/Regex;

.field public static final VIVO_GLOBAL_TARGET_OEM_REGEX:Lkotlin/text/Regex;

.field public static final VIVO_POLICY_TARGET_REGEXES:Ljava/util/LinkedHashMap;

.field public static final VIVO_RAW_ZIP_INPUTS:Ljava/util/Set;

.field public static final VIVO_RAW_ZIP_SIGNED_INPUTS:Ljava/util/Set;

.field public static final VIVO_REGION_FAMILY_REGEX:Lkotlin/text/Regex;

.field public static final VIVO_REJECTED_TARGET_OEM_REGEX:Lkotlin/text/Regex;

.field public static final VIVO_TARGET_OEM_ASCII_REGEX:Lkotlin/text/Regex;

.field public static final VIVO_X200P_CN_TARGET_OEM_REGEX:Lkotlin/text/Regex;

.field public static final VIVO_X200P_GLOBAL_TARGET_OEM_REGEX:Lkotlin/text/Regex;

.field public static final VIVO_X200_CN_TARGET_OEM_REGEX:Lkotlin/text/Regex;

.field public static final VIVO_X200_GLOBAL_TARGET_OEM_REGEX:Lkotlin/text/Regex;

.field public static final VIVO_X300P_CN_TARGET_OEM_REGEX:Lkotlin/text/Regex;

.field public static final VIVO_X300P_GLOBAL_TARGET_OEM_REGEX:Lkotlin/text/Regex;

.field public static final VIVO_X300U_CN_TARGET_OEM_REGEX:Lkotlin/text/Regex;

.field public static final VIVO_X300U_GLOBAL_TARGET_OEM_REGEX:Lkotlin/text/Regex;

.field public static final VIVO_X300_CN_TARGET_OEM_REGEX:Lkotlin/text/Regex;

.field public static final VIVO_X300_GLOBAL_TARGET_OEM_REGEX:Lkotlin/text/Regex;


# direct methods
.method static constructor <clinit>()V
    .registers 28

    .line 1
    const-string v4, "plan.json"

    .line 2
    .line 3
    const-string v5, "engine.approval"

    .line 4
    .line 5
    const-string v0, "outer.zip"

    .line 6
    .line 7
    const-string v1, "payload_properties.txt"

    .line 8
    .line 9
    const-string v2, "otacerts.zip"

    .line 10
    .line 11
    const-string v3, "contract.json"

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_RAW_ZIP_INPUTS:Ljava/util/Set;

    .line 22
    .line 23
    const-string v1, "outer.zip"

    .line 24
    .line 25
    invoke-static {v1}, Lkotlin/TuplesKt;->setOf(Ljava/lang/Object;)Ljava/util/Set;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Ljava/lang/Iterable;

    .line 30
    .line 31
    invoke-static {v0, v1}, Lkotlin/collections/SetsKt;->minus(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_RAW_ZIP_SIGNED_INPUTS:Ljava/util/Set;

    .line 36
    .line 37
    new-instance v0, Lkotlin/text/Regex;

    .line 38
    .line 39
    const-string v1, "^PD[0-9A-Z]+(?:BF|DF|EF)_EX_[A-Z0-9]+_NULL_NULL$"

    .line 40
    .line 41
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_GLOBAL_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 45
    .line 46
    new-instance v0, Lkotlin/text/Regex;

    .line 47
    .line 48
    const-string v1, "^PD2547BF_EX_[A-Z0-9]+_NULL_NULL$"

    .line 49
    .line 50
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_X300U_GLOBAL_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 54
    .line 55
    new-instance v0, Lkotlin/text/Regex;

    .line 56
    .line 57
    const-string v1, "^PD2502EF_EX_[A-Z0-9]+_NULL_NULL$"

    .line 58
    .line 59
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_X300P_GLOBAL_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 63
    .line 64
    new-instance v0, Lkotlin/text/Regex;

    .line 65
    .line 66
    const-string v1, "^PD2509DF_EX_[A-Z0-9]+_NULL_NULL$"

    .line 67
    .line 68
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_X300_GLOBAL_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 72
    .line 73
    new-instance v0, Lkotlin/text/Regex;

    .line 74
    .line 75
    const-string v1, "^PD2415(?:BF|DF)_EX_(?:TH|MY|PH)_NULL_NULL$"

    .line 76
    .line 77
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_X200_GLOBAL_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 81
    .line 82
    new-instance v0, Lkotlin/text/Regex;

    .line 83
    .line 84
    const-string v1, "^PD2405BF_EX_(?:TH|MY|PH)_NULL_NULL$"

    .line 85
    .line 86
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_X200P_GLOBAL_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 90
    .line 91
    new-instance v0, Lkotlin/text/Regex;

    .line 92
    .line 93
    const-string v1, "^PD[0-9A-Z]+_CN-[A-Z0-9_-]+$"

    .line 94
    .line 95
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_CN_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 99
    .line 100
    new-instance v0, Lkotlin/text/Regex;

    .line 101
    .line 102
    const-string v1, "^PD2547[A-Z]?_CN-[A-Z0-9_-]+$"

    .line 103
    .line 104
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_X300U_CN_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 108
    .line 109
    new-instance v0, Lkotlin/text/Regex;

    .line 110
    .line 111
    const-string v1, "^PD2502[A-Z]?_CN-[A-Z0-9_-]+$"

    .line 112
    .line 113
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_X300P_CN_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 117
    .line 118
    new-instance v0, Lkotlin/text/Regex;

    .line 119
    .line 120
    const-string v1, "^PD2509[A-Z]?_CN-[A-Z0-9_-]+$"

    .line 121
    .line 122
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_X300_CN_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 126
    .line 127
    new-instance v0, Lkotlin/text/Regex;

    .line 128
    .line 129
    const-string v1, "^PD(?:2415|2419|2458)[A-Z]?_CN-[A-Z0-9_-]+$"

    .line 130
    .line 131
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_X200_CN_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 135
    .line 136
    new-instance v0, Lkotlin/text/Regex;

    .line 137
    .line 138
    const-string v1, "^PD2405[A-Z]?_CN-[A-Z0-9_-]+$"

    .line 139
    .line 140
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_X200P_CN_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 144
    .line 145
    const-string v0, "^(?:PD[0-9A-Z]+(?:BF|DF|EF)_EX_[A-Z0-9]+_NULL_NULL|PD[0-9A-Z]+_CN-[A-Z0-9_-]+)$"

    .line 146
    .line 147
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 152
    .line 153
    .line 154
    new-instance v0, Lkotlin/text/Regex;

    .line 155
    .line 156
    const-string v1, "^PD(?!(?:2602|2609)CF_EX_)[0-9A-Z]+(?:CF|HF|GF|IF|JF)_EX_"

    .line 157
    .line 158
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_REJECTED_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 162
    .line 163
    new-instance v0, Lkotlin/text/Regex;

    .line 164
    .line 165
    const-string v1, "^[A-Za-z0-9_.-]{1,63}$"

    .line 166
    .line 167
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_TARGET_OEM_ASCII_REGEX:Lkotlin/text/Regex;

    .line 171
    .line 172
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/GeneratedOemPolicy;->VIVO_MODEL_POLICIES:Ljava/util/Map;

    .line 173
    .line 174
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 175
    .line 176
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 177
    .line 178
    .line 179
    move-result v2

    .line 180
    invoke-static {v2}, Lkotlin/collections/MapsKt__MapsKt;->mapCapacity(I)I

    .line 181
    .line 182
    .line 183
    move-result v2

    .line 184
    invoke-direct {v1, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 185
    .line 186
    .line 187
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    check-cast v0, Ljava/lang/Iterable;

    .line 192
    .line 193
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    :goto_c4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 198
    .line 199
    .line 200
    move-result v2

    .line 201
    if-eqz v2, :cond_f1

    .line 202
    .line 203
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    check-cast v2, Ljava/util/Map$Entry;

    .line 208
    .line 209
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v3

    .line 213
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoModelPolicy;

    .line 218
    .line 219
    new-instance v4, Lkotlin/text/Regex;

    .line 220
    .line 221
    iget-object v5, v2, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoModelPolicy;->targetOemPattern:Ljava/lang/String;

    .line 222
    .line 223
    invoke-direct {v4, v5}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    new-instance v5, Lkotlin/text/Regex;

    .line 227
    .line 228
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoModelPolicy;->cnTargetOemPattern:Ljava/lang/String;

    .line 229
    .line 230
    invoke-direct {v5, v2}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    new-instance v2, Lkotlin/Pair;

    .line 234
    .line 235
    invoke-direct {v2, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 236
    .line 237
    .line 238
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    goto :goto_c4

    .line 242
    :cond_f1
    sput-object v1, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_POLICY_TARGET_REGEXES:Ljava/util/LinkedHashMap;

    .line 243
    .line 244
    new-instance v0, Lkotlin/text/Regex;

    .line 245
    .line 246
    const-string v1, "[1-9][0-9]*"

    .line 247
    .line 248
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_POSITIVE_INT_REGEX:Lkotlin/text/Regex;

    .line 252
    .line 253
    new-instance v0, Lkotlin/text/Regex;

    .line 254
    .line 255
    const-string v1, "[a-f0-9]{64}"

    .line 256
    .line 257
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_HEX64_REGEX:Lkotlin/text/Regex;

    .line 261
    .line 262
    new-instance v0, Lkotlin/text/Regex;

    .line 263
    .line 264
    const-string v1, "[A-Za-z0-9_-]{1,64}"

    .line 265
    .line 266
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_PROJECT_REGEX:Lkotlin/text/Regex;

    .line 270
    .line 271
    new-instance v0, Lkotlin/text/Regex;

    .line 272
    .line 273
    const-string v1, "[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}"

    .line 274
    .line 275
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_FAMILY_REGEX:Lkotlin/text/Regex;

    .line 279
    .line 280
    new-instance v0, Lkotlin/text/Regex;

    .line 281
    .line 282
    const-string v1, "[0-9]{4}-[0-9]{2}-[0-9]{2}"

    .line 283
    .line 284
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_SPL_REGEX:Lkotlin/text/Regex;

    .line 288
    .line 289
    new-instance v0, Lkotlin/text/Regex;

    .line 290
    .line 291
    const-string v1, "[1-9][0-9]{0,18}"

    .line 292
    .line 293
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_DECIMAL_REGEX:Lkotlin/text/Regex;

    .line 297
    .line 298
    new-instance v0, Lkotlin/text/Regex;

    .line 299
    .line 300
    const-string v1, "[A-Za-z0-9_.-]+\\.zip"

    .line 301
    .line 302
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_OUTER_ZIP_NAME_REGEX:Lkotlin/text/Regex;

    .line 306
    .line 307
    new-instance v0, Lkotlin/text/Regex;

    .line 308
    .line 309
    const-string v1, "[A-Z0-9]{2,8}"

    .line 310
    .line 311
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_MARKET_KEY_REGEX:Lkotlin/text/Regex;

    .line 315
    .line 316
    const-string v6, "files"

    .line 317
    .line 318
    const-string v7, "signedFiles"

    .line 319
    .line 320
    const-string v2, "schema"

    .line 321
    .line 322
    const-string v3, "archive"

    .line 323
    .line 324
    const-string v4, "selector"

    .line 325
    .line 326
    const-string v5, "approvalSha256"

    .line 327
    .line 328
    filled-new-array/range {v2 .. v7}, [Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_FULL_KEYS:Ljava/util/Set;

    .line 337
    .line 338
    const-string v1, "deliveryFormat"

    .line 339
    .line 340
    const-string v2, "vivoPackage"

    .line 341
    .line 342
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v3

    .line 346
    invoke-static {v3}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 347
    .line 348
    .line 349
    move-result-object v3

    .line 350
    check-cast v3, Ljava/lang/Iterable;

    .line 351
    .line 352
    invoke-static {v0, v3}, Lkotlin/collections/SetsKt;->plus(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_RAW_ZIP_FULL_KEYS:Ljava/util/LinkedHashSet;

    .line 357
    .line 358
    const-string v0, "approvalSha256"

    .line 359
    .line 360
    const-string v3, "files"

    .line 361
    .line 362
    const-string v4, "schema"

    .line 363
    .line 364
    const-string v5, "archive"

    .line 365
    .line 366
    const-string v6, "selector"

    .line 367
    .line 368
    filled-new-array {v4, v5, v6, v0, v3}, [Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object v0

    .line 372
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 373
    .line 374
    .line 375
    move-result-object v0

    .line 376
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_LITE_BASE_KEYS:Ljava/util/Set;

    .line 377
    .line 378
    new-instance v3, Ljava/util/LinkedHashSet;

    .line 379
    .line 380
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 381
    .line 382
    .line 383
    move-result v4

    .line 384
    add-int/lit8 v4, v4, 0x1

    .line 385
    .line 386
    invoke-static {v4}, Lkotlin/collections/MapsKt__MapsKt;->mapCapacity(I)I

    .line 387
    .line 388
    .line 389
    move-result v4

    .line 390
    invoke-direct {v3, v4}, Ljava/util/LinkedHashSet;-><init>(I)V

    .line 391
    .line 392
    .line 393
    check-cast v0, Ljava/util/Collection;

    .line 394
    .line 395
    invoke-virtual {v3, v0}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 396
    .line 397
    .line 398
    const-string v0, "protectedPartitions"

    .line 399
    .line 400
    invoke-virtual {v3, v0}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 401
    .line 402
    .line 403
    sput-object v3, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_LITE_ALLOWED_KEYS:Ljava/util/LinkedHashSet;

    .line 404
    .line 405
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object v0

    .line 409
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    check-cast v0, Ljava/lang/Iterable;

    .line 414
    .line 415
    invoke-static {v3, v0}, Lkotlin/collections/SetsKt;->plus(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    .line 416
    .line 417
    .line 418
    move-result-object v0

    .line 419
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_RAW_ZIP_LITE_ALLOWED_KEYS:Ljava/util/LinkedHashSet;

    .line 420
    .line 421
    const-string v11, "defaultMarket"

    .line 422
    .line 423
    const-string v12, "targetMarkets"

    .line 424
    .line 425
    const-string v1, "outerZipFilename"

    .line 426
    .line 427
    const-string v2, "payloadOffset"

    .line 428
    .line 429
    const-string v3, "payloadSize"

    .line 430
    .line 431
    const-string v4, "targetSecurityPatch"

    .line 432
    .line 433
    const-string v5, "otacertsPath"

    .line 434
    .line 435
    const-string v6, "localPropPath"

    .line 436
    .line 437
    const-string v7, "reservedDev"

    .line 438
    .line 439
    const-string v8, "reservedOemOffset"

    .line 440
    .line 441
    const-string v9, "reservedOemSize"

    .line 442
    .line 443
    const-string v10, "reservedVerifySize"

    .line 444
    .line 445
    filled-new-array/range {v1 .. v12}, [Ljava/lang/String;

    .line 446
    .line 447
    .line 448
    move-result-object v0

    .line 449
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 450
    .line 451
    .line 452
    move-result-object v0

    .line 453
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_VIVO_PACKAGE_REQUIRED_KEYS:Ljava/util/Set;

    .line 454
    .line 455
    const-string v26, "requireSm31Precheck"

    .line 456
    .line 457
    const-string v27, "explicitNvSelinuxRelabel"

    .line 458
    .line 459
    const-string v1, "direction"

    .line 460
    .line 461
    const-string v2, "socFamily"

    .line 462
    .line 463
    const-string v3, "targetArb"

    .line 464
    .line 465
    const-string v4, "calibrat19Required"

    .line 466
    .line 467
    const-string v5, "requireFactoryCnAtBkdzj"

    .line 468
    .line 469
    const-string v6, "cnPreloadMetaOptional"

    .line 470
    .line 471
    const-string v7, "postRebootOtaNotice"

    .line 472
    .line 473
    const-string v8, "calibratMode"

    .line 474
    .line 475
    const-string v9, "advancedMarkets"

    .line 476
    .line 477
    const-string v10, "avoidOems"

    .line 478
    .line 479
    const-string v11, "sm31Stage2Required"

    .line 480
    .line 481
    const-string v12, "targetSlotSha256"

    .line 482
    .line 483
    const-string v13, "targetSlotSha256Count"

    .line 484
    .line 485
    const-string v14, "preloadStage2Required"

    .line 486
    .line 487
    const-string v15, "skipReservedOemWrite"

    .line 488
    .line 489
    const-string v16, "skipLauncherXml"

    .line 490
    .line 491
    const-string v17, "removeAvbPkHash"

    .line 492
    .line 493
    const-string v18, "inlineModem"

    .line 494
    .line 495
    const-string v19, "allowVendorDyn"

    .line 496
    .line 497
    const-string v20, "otaOverlayParts"

    .line 498
    .line 499
    const-string v21, "checkOtaOverlayParts"

    .line 500
    .line 501
    const-string v22, "bootHardware"

    .line 502
    .line 503
    const-string v23, "systemDynSha256"

    .line 504
    .line 505
    const-string v24, "systemDynBytes"

    .line 506
    .line 507
    const-string v25, "preloadCustVersion"

    .line 508
    .line 509
    filled-new-array/range {v1 .. v27}, [Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object v1

    .line 513
    invoke-static {v1}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 514
    .line 515
    .line 516
    move-result-object v1

    .line 517
    check-cast v1, Ljava/lang/Iterable;

    .line 518
    .line 519
    invoke-static {v0, v1}, Lkotlin/collections/SetsKt;->plus(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    .line 520
    .line 521
    .line 522
    move-result-object v0

    .line 523
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_VIVO_PACKAGE_ALLOWED_KEYS:Ljava/util/LinkedHashSet;

    .line 524
    .line 525
    new-instance v0, Lkotlin/text/Regex;

    .line 526
    .line 527
    const-string v1, "^[A-Za-z0-9_.-]{1,64}$"

    .line 528
    .line 529
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 530
    .line 531
    .line 532
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->EP_VIVO_NOTICE_REGEX:Lkotlin/text/Regex;

    .line 533
    .line 534
    const/16 v0, 0x9

    .line 535
    .line 536
    new-array v0, v0, [C

    .line 537
    .line 538
    fill-array-data v0, :array_23a

    .line 539
    .line 540
    .line 541
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->DISPLAY_LABEL_TRIM:[C

    .line 542
    .line 543
    new-instance v0, Lkotlin/text/Regex;

    .line 544
    .line 545
    const-string v1, "[^_]+_([0-9]{1,3})\\.([0-9]{1,3})\\.([0-9]{1,3})\\.[0-9]{1,4}\\(([A-Z0-9]{2,24})\\)"

    .line 546
    .line 547
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 548
    .line 549
    .line 550
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->OPLUS_REGION_FAMILY_REGEX:Lkotlin/text/Regex;

    .line 551
    .line 552
    new-instance v0, Lkotlin/text/Regex;

    .line 553
    .line 554
    const-string v1, "^(?:SP[0-9]{1,4})?CN.*"

    .line 555
    .line 556
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 557
    .line 558
    .line 559
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->OPLUS_CN_CODE_REGEX:Lkotlin/text/Regex;

    .line 560
    .line 561
    new-instance v0, Lkotlin/text/Regex;

    .line 562
    .line 563
    const-string v1, "(PD[A-Z0-9]+?(?:_EX)?)_[A-Z]_([0-9]{1,3})\\.([0-9]{1,3})\\.([0-9]{1,3})\\.[0-9]{1,4}\\.(W[0-9]{2})(?:\\.[A-Za-z0-9_]+)*"

    .line 564
    .line 565
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 566
    .line 567
    .line 568
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_REGION_FAMILY_REGEX:Lkotlin/text/Regex;

    .line 569
    .line 570
    return-void

    .line 571
    :array_23a
    .array-data 2
        0x20s
        0x9s
        0xas
        0xds
        0xbs
        0xcs
        0x200es
        0x200fs
        -0x101s
    .end array-data
.end method

.method public static final isValidVivoTargetOem(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
    .registers 27

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    invoke-static {v1, v1}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_TARGET_OEM_ASCII_REGEX:Lkotlin/text/Regex;

    .line 12
    .line 13
    invoke-virtual {v3, v1}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-nez v3, :cond_15

    .line 18
    .line 19
    :cond_12
    :goto_12
    const/4 v0, 0x0

    .line 20
    goto/16 :goto_333

    .line 21
    .line 22
    :cond_15
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_POLICY_TARGET_REGEXES:Ljava/util/LinkedHashMap;

    .line 23
    .line 24
    const-string v5, "global_cn_camera"

    .line 25
    .line 26
    const-string v6, "super_sync"

    .line 27
    .line 28
    const-string v7, "region_switch"

    .line 29
    .line 30
    const-string v8, "global_repair"

    .line 31
    .line 32
    const-string v9, "global_to_cn"

    .line 33
    .line 34
    const-string v10, "global_zalo_audio"

    .line 35
    .line 36
    const-string v11, "global_region_switch"

    .line 37
    .line 38
    const-string v12, "global_device_notice"

    .line 39
    .line 40
    const-string v13, "global_sm31_stage2"

    .line 41
    .line 42
    const-string v14, "cn_to_global"

    .line 43
    .line 44
    const-string v15, "global_preload_stage2"

    .line 45
    .line 46
    const-string v4, "global_rf_upgrade"

    .line 47
    .line 48
    move-object/from16 v16, v5

    .line 49
    .line 50
    const-string v5, "_EX_"

    .line 51
    .line 52
    const/16 v17, 0x1

    .line 53
    .line 54
    if-eqz v2, :cond_ea

    .line 55
    .line 56
    move-object/from16 v18, v6

    .line 57
    .line 58
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/GeneratedOemPolicy;->VIVO_MODEL_POLICIES:Ljava/util/Map;

    .line 59
    .line 60
    invoke-interface {v6, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v6

    .line 64
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoModelPolicy;

    .line 65
    .line 66
    if-eqz v6, :cond_e6

    .line 67
    .line 68
    invoke-static {v2, v1}, Lcom/xuannguyen/cmtoppo/core/DeviceCatalogPolicy;->isTargetOemRejected(Ljava/lang/String;Ljava/lang/String;)Z

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    if-eqz v6, :cond_4a

    .line 73
    .line 74
    goto :goto_12

    .line 75
    :cond_4a
    invoke-static {v3, v2}, Lkotlin/collections/MapsKt__MapsKt;->getValue(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    check-cast v2, Lkotlin/Pair;

    .line 80
    .line 81
    iget-object v3, v2, Lkotlin/Pair;->first:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v3, Lkotlin/text/Regex;

    .line 84
    .line 85
    iget-object v2, v2, Lkotlin/Pair;->second:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v2, Lkotlin/text/Regex;

    .line 88
    .line 89
    if-eqz v0, :cond_d1

    .line 90
    .line 91
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    sparse-switch v6, :sswitch_data_336

    .line 96
    .line 97
    .line 98
    goto/16 :goto_d1

    .line 99
    .line 100
    :sswitch_63
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-nez v0, :cond_cc

    .line 105
    .line 106
    goto/16 :goto_d1

    .line 107
    .line 108
    :sswitch_6b
    invoke-virtual {v0, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-nez v0, :cond_cc

    .line 113
    .line 114
    goto/16 :goto_d1

    .line 115
    .line 116
    :sswitch_73
    invoke-virtual {v0, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-nez v0, :cond_cc

    .line 121
    .line 122
    goto :goto_d1

    .line 123
    :sswitch_7a
    invoke-virtual {v0, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-nez v0, :cond_cc

    .line 128
    .line 129
    goto :goto_d1

    .line 130
    :sswitch_81
    invoke-virtual {v0, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-nez v0, :cond_cc

    .line 135
    .line 136
    goto :goto_d1

    .line 137
    :sswitch_88
    invoke-virtual {v0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    if-nez v0, :cond_cc

    .line 142
    .line 143
    goto :goto_d1

    .line 144
    :sswitch_8f
    invoke-virtual {v0, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    if-nez v0, :cond_cc

    .line 149
    .line 150
    goto :goto_d1

    .line 151
    :sswitch_96
    invoke-virtual {v0, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    if-nez v0, :cond_9d

    .line 156
    .line 157
    goto :goto_d1

    .line 158
    :cond_9d
    const/4 v0, 0x0

    .line 159
    invoke-static {v1, v5, v0}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    if-nez v3, :cond_12

    .line 164
    .line 165
    invoke-virtual {v2, v1}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    if-eqz v0, :cond_12

    .line 170
    .line 171
    goto/16 :goto_334

    .line 172
    .line 173
    :sswitch_ac
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    if-nez v0, :cond_cc

    .line 178
    .line 179
    goto :goto_d1

    .line 180
    :sswitch_b3
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    if-nez v0, :cond_cc

    .line 185
    .line 186
    goto :goto_d1

    .line 187
    :sswitch_ba
    move-object/from16 v6, v18

    .line 188
    .line 189
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    if-nez v0, :cond_cc

    .line 194
    .line 195
    goto :goto_d1

    .line 196
    :sswitch_c3
    move-object/from16 v4, v16

    .line 197
    .line 198
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v0

    .line 202
    if-nez v0, :cond_cc

    .line 203
    .line 204
    goto :goto_d1

    .line 205
    :cond_cc
    invoke-virtual {v3, v1}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    return v0

    .line 210
    :cond_d1
    :goto_d1
    invoke-virtual {v3, v1}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    if-nez v0, :cond_334

    .line 215
    .line 216
    const/4 v0, 0x0

    .line 217
    invoke-static {v1, v5, v0}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 218
    .line 219
    .line 220
    move-result v3

    .line 221
    if-nez v3, :cond_12

    .line 222
    .line 223
    invoke-virtual {v2, v1}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 224
    .line 225
    .line 226
    move-result v0

    .line 227
    if-eqz v0, :cond_12

    .line 228
    .line 229
    goto/16 :goto_334

    .line 230
    .line 231
    :cond_e6
    move-object/from16 v2, v16

    .line 232
    .line 233
    goto/16 :goto_1d8

    .line 234
    .line 235
    :cond_ea
    move-object/from16 v18, v3

    .line 236
    .line 237
    move-object/from16 v3, v16

    .line 238
    .line 239
    invoke-virtual/range {v18 .. v18}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 240
    .line 241
    .line 242
    move-result-object v16

    .line 243
    invoke-interface/range {v16 .. v16}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 244
    .line 245
    .line 246
    move-result-object v16

    .line 247
    :goto_f6
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 248
    .line 249
    .line 250
    move-result v18

    .line 251
    if-eqz v18, :cond_1d5

    .line 252
    .line 253
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v18

    .line 257
    check-cast v18, Ljava/util/Map$Entry;

    .line 258
    .line 259
    invoke-interface/range {v18 .. v18}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v19

    .line 263
    move-object/from16 v2, v19

    .line 264
    .line 265
    check-cast v2, Ljava/lang/String;

    .line 266
    .line 267
    invoke-interface/range {v18 .. v18}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v18

    .line 271
    move-object/from16 v19, v3

    .line 272
    .line 273
    move-object/from16 v3, v18

    .line 274
    .line 275
    check-cast v3, Lkotlin/Pair;

    .line 276
    .line 277
    move-object/from16 v18, v6

    .line 278
    .line 279
    iget-object v6, v3, Lkotlin/Pair;->first:Ljava/lang/Object;

    .line 280
    .line 281
    check-cast v6, Lkotlin/text/Regex;

    .line 282
    .line 283
    iget-object v3, v3, Lkotlin/Pair;->second:Ljava/lang/Object;

    .line 284
    .line 285
    check-cast v3, Lkotlin/text/Regex;

    .line 286
    .line 287
    invoke-static {v2, v1}, Lcom/xuannguyen/cmtoppo/core/DeviceCatalogPolicy;->isTargetOemRejected(Ljava/lang/String;Ljava/lang/String;)Z

    .line 288
    .line 289
    .line 290
    move-result v2

    .line 291
    if-nez v2, :cond_1cd

    .line 292
    .line 293
    if-eqz v0, :cond_12d

    .line 294
    .line 295
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 296
    .line 297
    .line 298
    move-result v2

    .line 299
    sparse-switch v2, :sswitch_data_368

    .line 300
    .line 301
    .line 302
    :cond_12d
    :goto_12d
    move-object/from16 v2, v19

    .line 303
    .line 304
    goto/16 :goto_1ad

    .line 305
    .line 306
    :sswitch_131
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    move-result v2

    .line 310
    if-nez v2, :cond_138

    .line 311
    .line 312
    goto :goto_12d

    .line 313
    :cond_138
    :goto_138
    move-object/from16 v2, v19

    .line 314
    .line 315
    goto/16 :goto_1a8

    .line 316
    .line 317
    :sswitch_13c
    invoke-virtual {v0, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    move-result v2

    .line 321
    if-nez v2, :cond_138

    .line 322
    .line 323
    goto :goto_12d

    .line 324
    :sswitch_143
    invoke-virtual {v0, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 325
    .line 326
    .line 327
    move-result v2

    .line 328
    if-nez v2, :cond_138

    .line 329
    .line 330
    goto :goto_12d

    .line 331
    :sswitch_14a
    invoke-virtual {v0, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    move-result v2

    .line 335
    if-nez v2, :cond_138

    .line 336
    .line 337
    goto :goto_12d

    .line 338
    :sswitch_151
    invoke-virtual {v0, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    move-result v2

    .line 342
    if-nez v2, :cond_138

    .line 343
    .line 344
    goto :goto_12d

    .line 345
    :sswitch_158
    invoke-virtual {v0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 346
    .line 347
    .line 348
    move-result v2

    .line 349
    if-nez v2, :cond_138

    .line 350
    .line 351
    goto :goto_12d

    .line 352
    :sswitch_15f
    invoke-virtual {v0, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 353
    .line 354
    .line 355
    move-result v2

    .line 356
    if-nez v2, :cond_138

    .line 357
    .line 358
    goto :goto_12d

    .line 359
    :sswitch_166
    invoke-virtual {v0, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 360
    .line 361
    .line 362
    move-result v2

    .line 363
    if-nez v2, :cond_16d

    .line 364
    .line 365
    goto :goto_12d

    .line 366
    :cond_16d
    const/4 v2, 0x0

    .line 367
    invoke-static {v1, v5, v2}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 368
    .line 369
    .line 370
    move-result v6

    .line 371
    if-nez v6, :cond_17f

    .line 372
    .line 373
    invoke-virtual {v3, v1}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 374
    .line 375
    .line 376
    move-result v2

    .line 377
    if-eqz v2, :cond_17f

    .line 378
    .line 379
    move/from16 v3, v17

    .line 380
    .line 381
    move-object/from16 v2, v19

    .line 382
    .line 383
    goto :goto_1c2

    .line 384
    :cond_17f
    move-object/from16 v2, v19

    .line 385
    .line 386
    :cond_181
    const/4 v3, 0x0

    .line 387
    goto :goto_1c2

    .line 388
    :sswitch_183
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 389
    .line 390
    .line 391
    move-result v2

    .line 392
    if-nez v2, :cond_138

    .line 393
    .line 394
    goto :goto_12d

    .line 395
    :sswitch_18a
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 396
    .line 397
    .line 398
    move-result v2

    .line 399
    if-nez v2, :cond_138

    .line 400
    .line 401
    goto :goto_12d

    .line 402
    :sswitch_191
    move-object/from16 v2, v18

    .line 403
    .line 404
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 405
    .line 406
    .line 407
    move-result v18

    .line 408
    if-nez v18, :cond_19c

    .line 409
    .line 410
    move-object/from16 v18, v2

    .line 411
    .line 412
    goto :goto_12d

    .line 413
    :cond_19c
    move-object/from16 v18, v2

    .line 414
    .line 415
    goto :goto_138

    .line 416
    :sswitch_19f
    move-object/from16 v2, v19

    .line 417
    .line 418
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 419
    .line 420
    .line 421
    move-result v19

    .line 422
    if-nez v19, :cond_1a8

    .line 423
    .line 424
    goto :goto_1ad

    .line 425
    :cond_1a8
    :goto_1a8
    invoke-virtual {v6, v1}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 426
    .line 427
    .line 428
    move-result v3

    .line 429
    goto :goto_1c2

    .line 430
    :goto_1ad
    invoke-virtual {v6, v1}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 431
    .line 432
    .line 433
    move-result v6

    .line 434
    if-nez v6, :cond_1c0

    .line 435
    .line 436
    const/4 v6, 0x0

    .line 437
    invoke-static {v1, v5, v6}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 438
    .line 439
    .line 440
    move-result v19

    .line 441
    if-nez v19, :cond_181

    .line 442
    .line 443
    invoke-virtual {v3, v1}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 444
    .line 445
    .line 446
    move-result v3

    .line 447
    if-eqz v3, :cond_181

    .line 448
    .line 449
    :cond_1c0
    move/from16 v3, v17

    .line 450
    .line 451
    :goto_1c2
    if-eqz v3, :cond_1c6

    .line 452
    .line 453
    goto/16 :goto_334

    .line 454
    .line 455
    :cond_1c6
    move-object v3, v2

    .line 456
    move-object/from16 v6, v18

    .line 457
    .line 458
    move-object/from16 v2, p2

    .line 459
    .line 460
    goto/16 :goto_f6

    .line 461
    .line 462
    :cond_1cd
    move-object/from16 v2, p2

    .line 463
    .line 464
    move-object/from16 v6, v18

    .line 465
    .line 466
    move-object/from16 v3, v19

    .line 467
    .line 468
    goto/16 :goto_f6

    .line 469
    .line 470
    :cond_1d5
    move-object v2, v3

    .line 471
    move-object/from16 v18, v6

    .line 472
    .line 473
    :goto_1d8
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_REJECTED_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 474
    .line 475
    invoke-virtual {v3, v1}, Lkotlin/text/Regex;->containsMatchIn(Ljava/lang/CharSequence;)Z

    .line 476
    .line 477
    .line 478
    move-result v3

    .line 479
    if-eqz v3, :cond_1e2

    .line 480
    .line 481
    goto/16 :goto_12

    .line 482
    .line 483
    :cond_1e2
    const-string v3, "vivo_x300_ultra"

    .line 484
    .line 485
    const-string v6, "vivo_x200_pro"

    .line 486
    .line 487
    move-object/from16 v16, v2

    .line 488
    .line 489
    const-string v2, "vivo_x200"

    .line 490
    .line 491
    move-object/from16 v19, v7

    .line 492
    .line 493
    const-string v7, "vivo_x300"

    .line 494
    .line 495
    move-object/from16 v20, v8

    .line 496
    .line 497
    const-string v8, "vivo_x300_pro"

    .line 498
    .line 499
    if-eqz p2, :cond_1fb

    .line 500
    .line 501
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->hashCode()I

    .line 502
    .line 503
    .line 504
    move-result v21

    .line 505
    sparse-switch v21, :sswitch_data_39a

    .line 506
    .line 507
    .line 508
    :cond_1fb
    move-object/from16 v21, v1

    .line 509
    .line 510
    move-object/from16 v1, p2

    .line 511
    .line 512
    goto :goto_248

    .line 513
    :sswitch_200
    move-object/from16 v21, v1

    .line 514
    .line 515
    move-object/from16 v1, p2

    .line 516
    .line 517
    invoke-virtual {v1, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 518
    .line 519
    .line 520
    move-result v22

    .line 521
    if-nez v22, :cond_20b

    .line 522
    .line 523
    goto :goto_248

    .line 524
    :cond_20b
    sget-object v22, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_X300P_CN_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 525
    .line 526
    :goto_20d
    move-object/from16 v23, v22

    .line 527
    .line 528
    goto :goto_24b

    .line 529
    :sswitch_210
    move-object/from16 v21, v1

    .line 530
    .line 531
    move-object/from16 v1, p2

    .line 532
    .line 533
    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 534
    .line 535
    .line 536
    move-result v22

    .line 537
    if-nez v22, :cond_21b

    .line 538
    .line 539
    goto :goto_248

    .line 540
    :cond_21b
    sget-object v22, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_X300_CN_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 541
    .line 542
    goto :goto_20d

    .line 543
    :sswitch_21e
    move-object/from16 v21, v1

    .line 544
    .line 545
    move-object/from16 v1, p2

    .line 546
    .line 547
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 548
    .line 549
    .line 550
    move-result v22

    .line 551
    if-nez v22, :cond_229

    .line 552
    .line 553
    goto :goto_248

    .line 554
    :cond_229
    sget-object v22, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_X200_CN_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 555
    .line 556
    goto :goto_20d

    .line 557
    :sswitch_22c
    move-object/from16 v21, v1

    .line 558
    .line 559
    move-object/from16 v1, p2

    .line 560
    .line 561
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 562
    .line 563
    .line 564
    move-result v22

    .line 565
    if-nez v22, :cond_237

    .line 566
    .line 567
    goto :goto_248

    .line 568
    :cond_237
    sget-object v22, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_X200P_CN_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 569
    .line 570
    goto :goto_20d

    .line 571
    :sswitch_23a
    move-object/from16 v21, v1

    .line 572
    .line 573
    move-object/from16 v1, p2

    .line 574
    .line 575
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 576
    .line 577
    .line 578
    move-result v22

    .line 579
    if-nez v22, :cond_245

    .line 580
    .line 581
    goto :goto_248

    .line 582
    :cond_245
    sget-object v22, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_X300U_CN_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 583
    .line 584
    goto :goto_20d

    .line 585
    :goto_248
    sget-object v22, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_CN_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 586
    .line 587
    goto :goto_20d

    .line 588
    :goto_24b
    if-eqz v1, :cond_287

    .line 589
    .line 590
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 591
    .line 592
    .line 593
    move-result v22

    .line 594
    sparse-switch v22, :sswitch_data_3b0

    .line 595
    .line 596
    .line 597
    goto :goto_287

    .line 598
    :sswitch_255
    invoke-virtual {v1, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 599
    .line 600
    .line 601
    move-result v1

    .line 602
    if-nez v1, :cond_25c

    .line 603
    .line 604
    goto :goto_287

    .line 605
    :cond_25c
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_X300P_GLOBAL_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 606
    .line 607
    goto :goto_289

    .line 608
    :sswitch_25f
    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 609
    .line 610
    .line 611
    move-result v1

    .line 612
    if-nez v1, :cond_266

    .line 613
    .line 614
    goto :goto_287

    .line 615
    :cond_266
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_X300_GLOBAL_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 616
    .line 617
    goto :goto_289

    .line 618
    :sswitch_269
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 619
    .line 620
    .line 621
    move-result v1

    .line 622
    if-nez v1, :cond_270

    .line 623
    .line 624
    goto :goto_287

    .line 625
    :cond_270
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_X200_GLOBAL_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 626
    .line 627
    goto :goto_289

    .line 628
    :sswitch_273
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 629
    .line 630
    .line 631
    move-result v1

    .line 632
    if-nez v1, :cond_27a

    .line 633
    .line 634
    goto :goto_287

    .line 635
    :cond_27a
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_X200P_GLOBAL_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 636
    .line 637
    goto :goto_289

    .line 638
    :sswitch_27d
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 639
    .line 640
    .line 641
    move-result v1

    .line 642
    if-nez v1, :cond_284

    .line 643
    .line 644
    goto :goto_287

    .line 645
    :cond_284
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_X300U_GLOBAL_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 646
    .line 647
    goto :goto_289

    .line 648
    :cond_287
    :goto_287
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_GLOBAL_TARGET_OEM_REGEX:Lkotlin/text/Regex;

    .line 649
    .line 650
    :goto_289
    if-eqz v0, :cond_292

    .line 651
    .line 652
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 653
    .line 654
    .line 655
    move-result v2

    .line 656
    sparse-switch v2, :sswitch_data_3c6

    .line 657
    .line 658
    .line 659
    :cond_292
    :goto_292
    move-object/from16 v2, v21

    .line 660
    .line 661
    move-object/from16 v3, v23

    .line 662
    .line 663
    goto/16 :goto_31f

    .line 664
    .line 665
    :sswitch_298
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 666
    .line 667
    .line 668
    move-result v0

    .line 669
    if-nez v0, :cond_29f

    .line 670
    .line 671
    goto :goto_292

    .line 672
    :cond_29f
    move-object/from16 v2, v21

    .line 673
    .line 674
    goto/16 :goto_31a

    .line 675
    .line 676
    :sswitch_2a3
    invoke-virtual {v0, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 677
    .line 678
    .line 679
    move-result v0

    .line 680
    if-nez v0, :cond_29f

    .line 681
    .line 682
    goto :goto_292

    .line 683
    :sswitch_2aa
    invoke-virtual {v0, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 684
    .line 685
    .line 686
    move-result v0

    .line 687
    if-nez v0, :cond_29f

    .line 688
    .line 689
    goto :goto_292

    .line 690
    :sswitch_2b1
    invoke-virtual {v0, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 691
    .line 692
    .line 693
    move-result v0

    .line 694
    if-nez v0, :cond_29f

    .line 695
    .line 696
    goto :goto_292

    .line 697
    :sswitch_2b8
    invoke-virtual {v0, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 698
    .line 699
    .line 700
    move-result v0

    .line 701
    if-nez v0, :cond_29f

    .line 702
    .line 703
    goto :goto_292

    .line 704
    :sswitch_2bf
    invoke-virtual {v0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 705
    .line 706
    .line 707
    move-result v0

    .line 708
    if-nez v0, :cond_29f

    .line 709
    .line 710
    goto :goto_292

    .line 711
    :sswitch_2c6
    invoke-virtual {v0, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 712
    .line 713
    .line 714
    move-result v0

    .line 715
    if-nez v0, :cond_29f

    .line 716
    .line 717
    goto :goto_292

    .line 718
    :sswitch_2cd
    invoke-virtual {v0, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 719
    .line 720
    .line 721
    move-result v0

    .line 722
    if-nez v0, :cond_2d4

    .line 723
    .line 724
    goto :goto_292

    .line 725
    :cond_2d4
    move-object/from16 v2, v21

    .line 726
    .line 727
    const/4 v0, 0x0

    .line 728
    invoke-static {v2, v5, v0}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 729
    .line 730
    .line 731
    move-result v1

    .line 732
    if-nez v1, :cond_12

    .line 733
    .line 734
    move-object/from16 v3, v23

    .line 735
    .line 736
    invoke-virtual {v3, v2}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 737
    .line 738
    .line 739
    move-result v0

    .line 740
    if-eqz v0, :cond_12

    .line 741
    .line 742
    goto :goto_334

    .line 743
    :sswitch_2e6
    move-object/from16 v4, v20

    .line 744
    .line 745
    move-object/from16 v2, v21

    .line 746
    .line 747
    move-object/from16 v3, v23

    .line 748
    .line 749
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 750
    .line 751
    .line 752
    move-result v0

    .line 753
    if-nez v0, :cond_31a

    .line 754
    .line 755
    goto :goto_31f

    .line 756
    :sswitch_2f3
    move-object/from16 v4, v19

    .line 757
    .line 758
    move-object/from16 v2, v21

    .line 759
    .line 760
    move-object/from16 v3, v23

    .line 761
    .line 762
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 763
    .line 764
    .line 765
    move-result v0

    .line 766
    if-nez v0, :cond_31a

    .line 767
    .line 768
    goto :goto_31f

    .line 769
    :sswitch_300
    move-object/from16 v6, v18

    .line 770
    .line 771
    move-object/from16 v2, v21

    .line 772
    .line 773
    move-object/from16 v3, v23

    .line 774
    .line 775
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 776
    .line 777
    .line 778
    move-result v0

    .line 779
    if-nez v0, :cond_31a

    .line 780
    .line 781
    goto :goto_31f

    .line 782
    :sswitch_30d
    move-object/from16 v4, v16

    .line 783
    .line 784
    move-object/from16 v2, v21

    .line 785
    .line 786
    move-object/from16 v3, v23

    .line 787
    .line 788
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 789
    .line 790
    .line 791
    move-result v0

    .line 792
    if-nez v0, :cond_31a

    .line 793
    .line 794
    goto :goto_31f

    .line 795
    :cond_31a
    :goto_31a
    invoke-virtual {v1, v2}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 796
    .line 797
    .line 798
    move-result v0

    .line 799
    return v0

    .line 800
    :goto_31f
    invoke-virtual {v1, v2}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 801
    .line 802
    .line 803
    move-result v0

    .line 804
    if-nez v0, :cond_334

    .line 805
    .line 806
    const/4 v0, 0x0

    .line 807
    invoke-static {v2, v5, v0}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 808
    .line 809
    .line 810
    move-result v1

    .line 811
    if-nez v1, :cond_333

    .line 812
    .line 813
    invoke-virtual {v3, v2}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 814
    .line 815
    .line 816
    move-result v1

    .line 817
    if-eqz v1, :cond_333

    .line 818
    .line 819
    goto :goto_334

    .line 820
    :cond_333
    :goto_333
    return v0

    .line 821
    :cond_334
    :goto_334
    return v17

    .line 822
    nop

    .line 823
    :sswitch_data_336
    .sparse-switch
        -0x6d3dfc23 -> :sswitch_c3
        -0x66692721 -> :sswitch_ba
        -0x4d946d21 -> :sswitch_b3
        -0x4c66b457 -> :sswitch_ac
        -0x12da92ed -> :sswitch_96
        -0x1233aba3 -> :sswitch_8f
        -0x92a30bd -> :sswitch_88
        0x1fe0545 -> :sswitch_81
        0x1fd0ca3f -> :sswitch_7a
        0x2c367f13 -> :sswitch_73
        0x43c95006 -> :sswitch_6b
        0x4522992d -> :sswitch_63
    .end sparse-switch

    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    :sswitch_data_368
    .sparse-switch
        -0x6d3dfc23 -> :sswitch_19f
        -0x66692721 -> :sswitch_191
        -0x4d946d21 -> :sswitch_18a
        -0x4c66b457 -> :sswitch_183
        -0x12da92ed -> :sswitch_166
        -0x1233aba3 -> :sswitch_15f
        -0x92a30bd -> :sswitch_158
        0x1fe0545 -> :sswitch_151
        0x1fd0ca3f -> :sswitch_14a
        0x2c367f13 -> :sswitch_143
        0x43c95006 -> :sswitch_13c
        0x4522992d -> :sswitch_131
    .end sparse-switch

    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    :sswitch_data_39a
    .sparse-switch
        -0x4f68a625 -> :sswitch_23a
        0x627f95b -> :sswitch_22c
        0x17e1d5ed -> :sswitch_21e
        0x17e1d9ae -> :sswitch_210
        0x3b0e349c -> :sswitch_200
    .end sparse-switch

    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    :sswitch_data_3b0
    .sparse-switch
        -0x4f68a625 -> :sswitch_27d
        0x627f95b -> :sswitch_273
        0x17e1d5ed -> :sswitch_269
        0x17e1d9ae -> :sswitch_25f
        0x3b0e349c -> :sswitch_255
    .end sparse-switch

    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    :sswitch_data_3c6
    .sparse-switch
        -0x6d3dfc23 -> :sswitch_30d
        -0x66692721 -> :sswitch_300
        -0x4d946d21 -> :sswitch_2f3
        -0x4c66b457 -> :sswitch_2e6
        -0x12da92ed -> :sswitch_2cd
        -0x1233aba3 -> :sswitch_2c6
        -0x92a30bd -> :sswitch_2bf
        0x1fe0545 -> :sswitch_2b8
        0x1fd0ca3f -> :sswitch_2b1
        0x2c367f13 -> :sswitch_2aa
        0x43c95006 -> :sswitch_2a3
        0x4522992d -> :sswitch_298
    .end sparse-switch
.end method

.method public static final sourceRegionFamily(Ljava/lang/String;)Lkotlin/Pair;
    .registers 11

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->DISPLAY_LABEL_TRIM:[C

    .line 5
    .line 6
    array-length v1, v0

    .line 7
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([CI)[C

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {p0, v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/String;[C)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->OPLUS_REGION_FAMILY_REGEX:Lkotlin/text/Regex;

    .line 16
    .line 17
    invoke-virtual {v0, p0}, Lkotlin/text/Regex;->matchEntire(Ljava/lang/String;)Lkotlin/text/MatcherMatchResult;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/4 v1, 0x3

    .line 22
    const/4 v2, 0x1

    .line 23
    const-string v3, "GLO"

    .line 24
    .line 25
    const-string v4, "CN"

    .line 26
    .line 27
    const/4 v5, 0x4

    .line 28
    const/4 v6, 0x2

    .line 29
    const-string v7, "."

    .line 30
    .line 31
    if-eqz v0, :cond_71

    .line 32
    .line 33
    new-instance p0, Lkotlin/Pair;

    .line 34
    .line 35
    invoke-virtual {v0}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v8

    .line 39
    check-cast v8, Lkotlin/collections/ReversedListReadOnly;

    .line 40
    .line 41
    invoke-virtual {v8, v5}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    check-cast v5, Ljava/lang/CharSequence;

    .line 46
    .line 47
    sget-object v8, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->OPLUS_CN_CODE_REGEX:Lkotlin/text/Regex;

    .line 48
    .line 49
    invoke-virtual {v8, v5}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    if-eqz v5, :cond_37

    .line 54
    .line 55
    move-object v3, v4

    .line 56
    :cond_37
    invoke-virtual {v0}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    check-cast v4, Lkotlin/collections/ReversedListReadOnly;

    .line 61
    .line 62
    invoke-virtual {v4, v2}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {v0}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    check-cast v4, Lkotlin/collections/ReversedListReadOnly;

    .line 71
    .line 72
    invoke-virtual {v4, v6}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    invoke-virtual {v0}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    check-cast v0, Lkotlin/collections/ReversedListReadOnly;

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    new-instance v1, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-direct {p0, v3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    return-object p0

    .line 114
    :cond_71
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->VIVO_REGION_FAMILY_REGEX:Lkotlin/text/Regex;

    .line 115
    .line 116
    invoke-virtual {v0, p0}, Lkotlin/text/Regex;->matchEntire(Ljava/lang/String;)Lkotlin/text/MatcherMatchResult;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    if-eqz p0, :cond_e0

    .line 121
    .line 122
    invoke-virtual {p0}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    check-cast v0, Lkotlin/collections/ReversedListReadOnly;

    .line 127
    .line 128
    invoke-virtual {v0, v2}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    check-cast v0, Ljava/lang/String;

    .line 133
    .line 134
    invoke-virtual {p0}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    const/4 v8, 0x5

    .line 139
    check-cast v2, Lkotlin/collections/ReversedListReadOnly;

    .line 140
    .line 141
    invoke-virtual {v2, v8}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    check-cast v2, Ljava/lang/String;

    .line 146
    .line 147
    const-string v8, "_EX"

    .line 148
    .line 149
    const/4 v9, 0x0

    .line 150
    invoke-static {v0, v8, v9}, Lkotlin/text/StringsKt__StringsJVMKt;->endsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    if-nez v0, :cond_a4

    .line 155
    .line 156
    const-string v0, "W10"

    .line 157
    .line 158
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    if-eqz v0, :cond_a4

    .line 163
    .line 164
    move-object v3, v4

    .line 165
    :cond_a4
    new-instance v0, Lkotlin/Pair;

    .line 166
    .line 167
    invoke-virtual {p0}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    check-cast v2, Lkotlin/collections/ReversedListReadOnly;

    .line 172
    .line 173
    invoke-virtual {v2, v6}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    invoke-virtual {p0}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    check-cast v4, Lkotlin/collections/ReversedListReadOnly;

    .line 182
    .line 183
    invoke-virtual {v4, v1}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-virtual {p0}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    check-cast p0, Lkotlin/collections/ReversedListReadOnly;

    .line 192
    .line 193
    invoke-virtual {p0, v5}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    new-instance v4, Ljava/lang/StringBuilder;

    .line 198
    .line 199
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object p0

    .line 221
    invoke-direct {v0, v3, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    return-object v0

    .line 225
    :cond_e0
    const/4 p0, 0x0

    .line 226
    return-object p0
.end method
