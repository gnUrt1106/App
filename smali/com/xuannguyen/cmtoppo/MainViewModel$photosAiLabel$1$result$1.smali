###### Class com.xuannguyen.cmtoppo.MainViewModel$photosAiLabel$1$result$1 (com.xuannguyen.cmtoppo.MainViewModel$photosAiLabel$1$result$1)
.class public final Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic $remove:Ljava/lang/Boolean;

.field public final synthetic $request:Z

.field public I$0:I

.field public L$0:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

.field public L$1:Lorg/json/JSONObject;

.field public L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public L$5:Ljava/io/File;

.field public L$6:Lcom/xuannguyen/cmtoppo/core/RomProfile;

.field public label:B

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/lang/Boolean;ZLkotlin/coroutines/Continuation;)V
    .registers 5

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->$remove:Ljava/lang/Boolean;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->$request:Z

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .registers 5

    .line 1
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->$remove:Ljava/lang/Boolean;

    .line 4
    .line 5
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->$request:Z

    .line 6
    .line 7
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/lang/Boolean;ZLkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 3

    .line 1
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 33

    .line 1
    move-object/from16 v4, p0

    .line 2
    .line 3
    iget-object v8, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 4
    .line 5
    iget-object v0, v8, Lcom/xuannguyen/cmtoppo/MainViewModel;->sessionStateStore:Lcom/xuannguyen/cmtoppo/core/SessionStateStore;

    .line 6
    .line 7
    iget-object v1, v8, Lcom/xuannguyen/cmtoppo/MainViewModel;->photosAiSession:Ljava/io/File;

    .line 8
    .line 9
    iget-object v2, v8, Lcom/xuannguyen/cmtoppo/MainViewModel;->jobsRoot:Ljava/io/File;

    .line 10
    .line 11
    sget-object v9, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 12
    .line 13
    iget-byte v3, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->label:B

    .line 14
    .line 15
    const-string v5, "OWNER_APPROVAL_REQUIRED"

    .line 16
    .line 17
    const/4 v10, 0x4

    .line 18
    const/4 v6, 0x3

    .line 19
    const/4 v7, 0x2

    .line 20
    iget-object v11, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->$remove:Ljava/lang/Boolean;

    .line 21
    .line 22
    const/4 v12, 0x1

    .line 23
    const/4 v13, 0x0

    .line 24
    if-eqz v3, :cond_68

    .line 25
    .line 26
    if-eq v3, v12, :cond_62

    .line 27
    .line 28
    if-eq v3, v7, :cond_49

    .line 29
    .line 30
    if-eq v3, v6, :cond_34

    .line 31
    .line 32
    if-ne v3, v10, :cond_2e

    .line 33
    .line 34
    iget-object v0, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->L$1:Lorg/json/JSONObject;

    .line 35
    .line 36
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    move-object/from16 v1, p1

    .line 40
    .line 41
    move-object v10, v0

    .line 42
    move-object v0, v8

    .line 43
    move-object/from16 v16, v11

    .line 44
    .line 45
    goto/16 :goto_373

    .line 46
    .line 47
    :cond_2e
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    return-object v13

    .line 53
    :cond_34
    iget v0, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->I$0:I

    .line 54
    .line 55
    iget-object v1, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->L$6:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 56
    .line 57
    iget-object v2, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->L$5:Ljava/io/File;

    .line 58
    .line 59
    iget-object v3, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->L$1:Lorg/json/JSONObject;

    .line 60
    .line 61
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    move v12, v0

    .line 65
    move-object v10, v3

    .line 66
    move-object/from16 v16, v11

    .line 67
    .line 68
    move-object v11, v13

    .line 69
    move-object/from16 v0, p1

    .line 70
    .line 71
    move-object v3, v1

    .line 72
    goto/16 :goto_357

    .line 73
    .line 74
    :cond_49
    iget v1, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->I$0:I

    .line 75
    .line 76
    iget-object v2, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->L$6:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 77
    .line 78
    iget-object v3, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->L$5:Ljava/io/File;

    .line 79
    .line 80
    iget-object v7, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 81
    .line 82
    iget-object v12, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->L$1:Lorg/json/JSONObject;

    .line 83
    .line 84
    iget-object v14, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->L$0:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 85
    .line 86
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    move-object/from16 v21, v5

    .line 90
    .line 91
    move-object/from16 v16, v11

    .line 92
    .line 93
    move-object v10, v12

    .line 94
    move v12, v1

    .line 95
    move-object v1, v3

    .line 96
    :goto_5f
    move-object v3, v14

    .line 97
    goto/16 :goto_306

    .line 98
    .line 99
    :cond_62
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    move-object/from16 v3, p1

    .line 103
    .line 104
    goto :goto_7e

    .line 105
    :cond_68
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/TemporaryRootCleanup;->persistentLaunchers:Ljava/util/List;

    .line 109
    .line 110
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/TemporaryRootCleanup;->requireCompletedJobs(Ljava/io/File;)V

    .line 111
    .line 112
    .line 113
    iget-object v3, v8, Lcom/xuannguyen/cmtoppo/MainViewModel;->broker:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 114
    .line 115
    iput-byte v12, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->label:B

    .line 116
    .line 117
    sget-object v14, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->workerSeq:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 118
    .line 119
    invoke-virtual {v3, v13, v4}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->connect(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    if-ne v3, v9, :cond_7e

    .line 124
    .line 125
    goto/16 :goto_372

    .line 126
    .line 127
    :cond_7e
    :goto_7e
    move-object v14, v3

    .line 128
    check-cast v14, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 129
    .line 130
    new-instance v3, Lorg/json/JSONObject;

    .line 131
    .line 132
    invoke-interface {v14}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->photosAiLabelStatus()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v15

    .line 136
    invoke-direct {v3, v15}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    sget-object v15, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 140
    .line 141
    invoke-static {v11, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v15

    .line 145
    const-string v12, "supported"

    .line 146
    .line 147
    const-string v17, "CMT_PHOTOS_UNSUPPORTED"

    .line 148
    .line 149
    if-eqz v15, :cond_a1

    .line 150
    .line 151
    invoke-virtual {v3, v12}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 152
    .line 153
    .line 154
    move-result v15

    .line 155
    if-eqz v15, :cond_9d

    .line 156
    .line 157
    goto :goto_a1

    .line 158
    :cond_9d
    invoke-static/range {v17 .. v17}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    return-object v13

    .line 162
    :cond_a1
    :goto_a1
    const/16 v15, 0x80

    .line 163
    .line 164
    invoke-static {v1, v15}, Lcom/xuannguyen/cmtoppo/MainViewModel;->readFileTextSafely(Ljava/io/File;I)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v15

    .line 168
    if-eqz v15, :cond_c5

    .line 169
    .line 170
    invoke-static {v15}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 171
    .line 172
    .line 173
    move-result-object v15

    .line 174
    invoke-virtual {v15}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v15

    .line 178
    if-eqz v15, :cond_c5

    .line 179
    .line 180
    const-string v10, "[a-f0-9-]{36}"

    .line 181
    .line 182
    invoke-static {v10, v15}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 183
    .line 184
    .line 185
    move-result v10

    .line 186
    if-eqz v10, :cond_bc

    .line 187
    .line 188
    goto :goto_bd

    .line 189
    :cond_bc
    move-object v15, v13

    .line 190
    :goto_bd
    if-eqz v15, :cond_c5

    .line 191
    .line 192
    new-instance v10, Ljava/io/File;

    .line 193
    .line 194
    invoke-direct {v10, v2, v15}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    goto :goto_c6

    .line 198
    :cond_c5
    move-object v10, v13

    .line 199
    :goto_c6
    new-instance v2, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 200
    .line 201
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 202
    .line 203
    .line 204
    if-eqz v10, :cond_d2

    .line 205
    .line 206
    invoke-static {v10}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->read(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 207
    .line 208
    .line 209
    move-result-object v15

    .line 210
    goto :goto_d3

    .line 211
    :cond_d2
    move-object v15, v13

    .line 212
    :goto_d3
    iput-object v15, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 213
    .line 214
    iget-boolean v6, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->$request:Z

    .line 215
    .line 216
    if-eqz v6, :cond_108

    .line 217
    .line 218
    if-eqz v15, :cond_108

    .line 219
    .line 220
    sget-object v7, Lcom/xuannguyen/cmtoppo/service/Access;->Expired:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 221
    .line 222
    move-object/from16 v18, v13

    .line 223
    .line 224
    sget-object v13, Lcom/xuannguyen/cmtoppo/service/Access;->Revoked:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 225
    .line 226
    filled-new-array {v7, v13}, [Lcom/xuannguyen/cmtoppo/service/Access;

    .line 227
    .line 228
    .line 229
    move-result-object v7

    .line 230
    invoke-static {v7}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 231
    .line 232
    .line 233
    move-result-object v7

    .line 234
    iget-object v13, v15, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->state:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 235
    .line 236
    invoke-interface {v7, v13}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v7

    .line 240
    if-nez v7, :cond_105

    .line 241
    .line 242
    const-string v7, "EXPIRED"

    .line 243
    .line 244
    const-string v13, "REJECTED"

    .line 245
    .line 246
    filled-new-array {v7, v13}, [Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v7

    .line 250
    invoke-static {v7}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 251
    .line 252
    .line 253
    move-result-object v7

    .line 254
    iget-object v13, v15, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->requestState:Ljava/lang/String;

    .line 255
    .line 256
    invoke-interface {v7, v13}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v7

    .line 260
    if-eqz v7, :cond_10a

    .line 261
    .line 262
    :cond_105
    move-object/from16 v10, v18

    .line 263
    .line 264
    goto :goto_10a

    .line 265
    :cond_108
    move-object/from16 v18, v13

    .line 266
    .line 267
    :cond_10a
    :goto_10a
    if-eqz v10, :cond_174

    .line 268
    .line 269
    invoke-virtual {v8}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getRuntimeStore()Lcom/xuannguyen/cmtoppo/core/RuntimeStore;

    .line 270
    .line 271
    .line 272
    move-result-object v13

    .line 273
    invoke-virtual {v13, v10}, Lcom/xuannguyen/cmtoppo/core/RuntimeStore;->restore(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 274
    .line 275
    .line 276
    move-result-object v13

    .line 277
    if-nez v13, :cond_16e

    .line 278
    .line 279
    invoke-virtual {v8}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfiles()Ljava/util/List;

    .line 280
    .line 281
    .line 282
    move-result-object v13

    .line 283
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 284
    .line 285
    .line 286
    move-result-object v13

    .line 287
    move-object/from16 v15, v18

    .line 288
    .line 289
    const/16 v19, 0x0

    .line 290
    .line 291
    :goto_122
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 292
    .line 293
    .line 294
    move-result v20

    .line 295
    if-eqz v20, :cond_164

    .line 296
    .line 297
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v20

    .line 301
    move-object/from16 v7, v20

    .line 302
    .line 303
    check-cast v7, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 304
    .line 305
    iget-object v7, v7, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 306
    .line 307
    move-object/from16 v21, v5

    .line 308
    .line 309
    const-string v5, "profile.sha"

    .line 310
    .line 311
    move/from16 v22, v6

    .line 312
    .line 313
    const/16 v6, 0x100

    .line 314
    .line 315
    invoke-static {v10, v5, v6}, Lkotlin/TuplesKt;->readBoundedText(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object v5

    .line 319
    if-eqz v5, :cond_149

    .line 320
    .line 321
    invoke-static {v5}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 322
    .line 323
    .line 324
    move-result-object v5

    .line 325
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v5

    .line 329
    goto :goto_14b

    .line 330
    :cond_149
    move-object/from16 v5, v18

    .line 331
    .line 332
    :goto_14b
    invoke-static {v7, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    move-result v5

    .line 336
    if-eqz v5, :cond_15f

    .line 337
    .line 338
    if-eqz v19, :cond_156

    .line 339
    .line 340
    :goto_153
    move-object/from16 v15, v18

    .line 341
    .line 342
    goto :goto_16b

    .line 343
    :cond_156
    move-object/from16 v15, v20

    .line 344
    .line 345
    move-object/from16 v5, v21

    .line 346
    .line 347
    move/from16 v6, v22

    .line 348
    .line 349
    const/16 v19, 0x1

    .line 350
    .line 351
    goto :goto_122

    .line 352
    :cond_15f
    move-object/from16 v5, v21

    .line 353
    .line 354
    move/from16 v6, v22

    .line 355
    .line 356
    goto :goto_122

    .line 357
    :cond_164
    move-object/from16 v21, v5

    .line 358
    .line 359
    move/from16 v22, v6

    .line 360
    .line 361
    if-nez v19, :cond_16b

    .line 362
    .line 363
    goto :goto_153

    .line 364
    :cond_16b
    :goto_16b
    check-cast v15, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 365
    .line 366
    goto :goto_17a

    .line 367
    :cond_16e
    move-object/from16 v21, v5

    .line 368
    .line 369
    move/from16 v22, v6

    .line 370
    .line 371
    move-object v15, v13

    .line 372
    goto :goto_17a

    .line 373
    :cond_174
    move-object/from16 v21, v5

    .line 374
    .line 375
    move/from16 v22, v6

    .line 376
    .line 377
    move-object/from16 v15, v18

    .line 378
    .line 379
    :goto_17a
    const-string v6, "v2_x9pro_glo17_102_full_keep"

    .line 380
    .line 381
    if-eqz v22, :cond_1f2

    .line 382
    .line 383
    if-nez v10, :cond_1f2

    .line 384
    .line 385
    invoke-virtual {v3, v12}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 386
    .line 387
    .line 388
    move-result v7

    .line 389
    if-eqz v7, :cond_203

    .line 390
    .line 391
    invoke-virtual {v8}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfiles()Ljava/util/List;

    .line 392
    .line 393
    .line 394
    move-result-object v7

    .line 395
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 396
    .line 397
    .line 398
    move-result-object v7

    .line 399
    move-object/from16 v12, v18

    .line 400
    .line 401
    const/4 v10, 0x0

    .line 402
    :cond_191
    :goto_191
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 403
    .line 404
    .line 405
    move-result v13

    .line 406
    if-eqz v13, :cond_1ae

    .line 407
    .line 408
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    move-result-object v13

    .line 412
    move-object v15, v13

    .line 413
    check-cast v15, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 414
    .line 415
    iget-object v15, v15, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 416
    .line 417
    invoke-static {v15, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 418
    .line 419
    .line 420
    move-result v15

    .line 421
    if-eqz v15, :cond_191

    .line 422
    .line 423
    if-eqz v10, :cond_1ab

    .line 424
    .line 425
    :goto_1a8
    move-object/from16 v12, v18

    .line 426
    .line 427
    goto :goto_1b1

    .line 428
    :cond_1ab
    move-object v12, v13

    .line 429
    const/4 v10, 0x1

    .line 430
    goto :goto_191

    .line 431
    :cond_1ae
    if-nez v10, :cond_1b1

    .line 432
    .line 433
    goto :goto_1a8

    .line 434
    :cond_1b1
    :goto_1b1
    if-eqz v12, :cond_1ff

    .line 435
    .line 436
    move-object v15, v12

    .line 437
    check-cast v15, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 438
    .line 439
    invoke-static/range {v18 .. v18}, Lcom/xuannguyen/cmtoppo/DeviceKt;->readDeviceInfo(Landroid/content/Context;)Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 440
    .line 441
    .line 442
    move-result-object v7

    .line 443
    iget-object v10, v7, Lcom/xuannguyen/cmtoppo/DeviceInfo;->fingerprint:Ljava/lang/String;

    .line 444
    .line 445
    iget-object v12, v7, Lcom/xuannguyen/cmtoppo/DeviceInfo;->kernel:Ljava/lang/String;

    .line 446
    .line 447
    iget-object v13, v7, Lcom/xuannguyen/cmtoppo/DeviceInfo;->version:Ljava/lang/String;

    .line 448
    .line 449
    iget-object v5, v7, Lcom/xuannguyen/cmtoppo/DeviceInfo;->projectId:Ljava/lang/String;

    .line 450
    .line 451
    invoke-virtual {v15, v10, v12, v13, v5}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->matches(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 452
    .line 453
    .line 454
    move-result v5

    .line 455
    if-eqz v5, :cond_1f5

    .line 456
    .line 457
    invoke-static {v7, v15}, Lcom/xuannguyen/cmtoppo/DeviceKt;->bootStateAllowed(Lcom/xuannguyen/cmtoppo/DeviceInfo;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 458
    .line 459
    .line 460
    move-result v5

    .line 461
    if-eqz v5, :cond_1f5

    .line 462
    .line 463
    iget-boolean v5, v7, Lcom/xuannguyen/cmtoppo/DeviceInfo;->bootCompleted:Z

    .line 464
    .line 465
    if-eqz v5, :cond_1f5

    .line 466
    .line 467
    invoke-virtual {v0, v15}, Lcom/xuannguyen/cmtoppo/core/SessionStateStore;->jobStore(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 468
    .line 469
    .line 470
    move-result-object v23

    .line 471
    iget-object v5, v7, Lcom/xuannguyen/cmtoppo/DeviceInfo;->slot:Ljava/lang/String;

    .line 472
    .line 473
    const/16 v27, 0x0

    .line 474
    .line 475
    const/16 v28, 0x16

    .line 476
    .line 477
    const/16 v25, 0x0

    .line 478
    .line 479
    const/16 v26, 0x0

    .line 480
    .line 481
    move-object/from16 v24, v5

    .line 482
    .line 483
    invoke-static/range {v23 .. v28}, Lcom/xuannguyen/cmtoppo/core/JobStore;->create$default(Lcom/xuannguyen/cmtoppo/core/JobStore;Ljava/lang/String;ZZLcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;I)Ljava/io/File;

    .line 484
    .line 485
    .line 486
    move-result-object v10

    .line 487
    sget-object v5, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 488
    .line 489
    invoke-virtual {v10}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 490
    .line 491
    .line 492
    move-result-object v5

    .line 493
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 494
    .line 495
    .line 496
    invoke-static {v1, v5}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;Ljava/lang/String;)V

    .line 497
    .line 498
    .line 499
    :cond_1f2
    move-object/from16 v23, v10

    .line 500
    .line 501
    goto :goto_207

    .line 502
    :cond_1f5
    const/4 v0, 0x0

    .line 503
    new-array v0, v0, [Ljava/lang/Object;

    .line 504
    .line 505
    const v1, 0x7f0b0134

    .line 506
    .line 507
    .line 508
    invoke-static {v1, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->failText(I[Ljava/lang/Object;)V

    .line 509
    .line 510
    .line 511
    throw v18

    .line 512
    :cond_1ff
    invoke-static/range {v17 .. v17}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 513
    .line 514
    .line 515
    return-object v18

    .line 516
    :cond_203
    invoke-static/range {v17 .. v17}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 517
    .line 518
    .line 519
    return-object v18

    .line 520
    :goto_207
    if-eqz v23, :cond_398

    .line 521
    .line 522
    if-eqz v15, :cond_392

    .line 523
    .line 524
    invoke-static/range {v18 .. v18}, Lcom/xuannguyen/cmtoppo/DeviceKt;->readDeviceInfo(Landroid/content/Context;)Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 525
    .line 526
    .line 527
    move-result-object v1

    .line 528
    iget-object v5, v1, Lcom/xuannguyen/cmtoppo/DeviceInfo;->version:Ljava/lang/String;

    .line 529
    .line 530
    iget-object v7, v1, Lcom/xuannguyen/cmtoppo/DeviceInfo;->fingerprint:Ljava/lang/String;

    .line 531
    .line 532
    iget-object v10, v15, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 533
    .line 534
    invoke-static {v10, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 535
    .line 536
    .line 537
    move-result v6

    .line 538
    if-eqz v6, :cond_388

    .line 539
    .line 540
    iget-object v6, v1, Lcom/xuannguyen/cmtoppo/DeviceInfo;->kernel:Ljava/lang/String;

    .line 541
    .line 542
    iget-object v10, v1, Lcom/xuannguyen/cmtoppo/DeviceInfo;->projectId:Ljava/lang/String;

    .line 543
    .line 544
    invoke-virtual {v15, v7, v6, v5, v10}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->matches(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 545
    .line 546
    .line 547
    move-result v6

    .line 548
    if-eqz v6, :cond_388

    .line 549
    .line 550
    invoke-static {v1, v15}, Lcom/xuannguyen/cmtoppo/DeviceKt;->bootStateAllowed(Lcom/xuannguyen/cmtoppo/DeviceInfo;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 551
    .line 552
    .line 553
    move-result v6

    .line 554
    if-eqz v6, :cond_388

    .line 555
    .line 556
    iget-boolean v6, v1, Lcom/xuannguyen/cmtoppo/DeviceInfo;->bootCompleted:Z

    .line 557
    .line 558
    if-eqz v6, :cond_388

    .line 559
    .line 560
    if-nez v22, :cond_23a

    .line 561
    .line 562
    invoke-static/range {v23 .. v23}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->read(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 563
    .line 564
    .line 565
    move-result-object v6

    .line 566
    if-nez v6, :cond_238

    .line 567
    .line 568
    goto :goto_23a

    .line 569
    :cond_238
    const/4 v12, 0x0

    .line 570
    goto :goto_23b

    .line 571
    :cond_23a
    :goto_23a
    const/4 v12, 0x1

    .line 572
    :goto_23b
    const-string v6, "photos_ai_label"

    .line 573
    .line 574
    const-string v10, "operation"

    .line 575
    .line 576
    if-eqz v12, :cond_274

    .line 577
    .line 578
    new-instance v13, Lorg/json/JSONObject;

    .line 579
    .line 580
    invoke-direct {v13}, Lorg/json/JSONObject;-><init>()V

    .line 581
    .line 582
    .line 583
    move-object/from16 v16, v11

    .line 584
    .line 585
    new-instance v11, Lorg/json/JSONObject;

    .line 586
    .line 587
    invoke-direct {v11}, Lorg/json/JSONObject;-><init>()V

    .line 588
    .line 589
    .line 590
    move-object/from16 v24, v15

    .line 591
    .line 592
    const-string v15, "model"

    .line 593
    .line 594
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/DeviceInfo;->name:Ljava/lang/String;

    .line 595
    .line 596
    invoke-virtual {v11, v15, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 597
    .line 598
    .line 599
    move-result-object v1

    .line 600
    const-string v11, "rom"

    .line 601
    .line 602
    invoke-virtual {v1, v11, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 603
    .line 604
    .line 605
    move-result-object v1

    .line 606
    const-string v5, "fingerprint"

    .line 607
    .line 608
    invoke-virtual {v1, v5, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 609
    .line 610
    .line 611
    move-result-object v1

    .line 612
    invoke-virtual {v1, v10, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 613
    .line 614
    .line 615
    move-result-object v1

    .line 616
    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 617
    .line 618
    .line 619
    move-result-object v1

    .line 620
    const-string v5, "deviceInfo"

    .line 621
    .line 622
    invoke-virtual {v13, v5, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 623
    .line 624
    .line 625
    move-result-object v1

    .line 626
    :goto_271
    move-object/from16 v27, v1

    .line 627
    .line 628
    goto :goto_27e

    .line 629
    :cond_274
    move-object/from16 v16, v11

    .line 630
    .line 631
    move-object/from16 v24, v15

    .line 632
    .line 633
    new-instance v1, Lorg/json/JSONObject;

    .line 634
    .line 635
    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 636
    .line 637
    .line 638
    goto :goto_271

    .line 639
    :goto_27e
    invoke-virtual {v8}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getServiceClient()Lcom/xuannguyen/cmtoppo/service/ServiceClient;

    .line 640
    .line 641
    .line 642
    move-result-object v22

    .line 643
    invoke-interface {v14}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->deviceBinding()Ljava/lang/String;

    .line 644
    .line 645
    .line 646
    move-result-object v25

    .line 647
    invoke-virtual/range {v25 .. v25}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 648
    .line 649
    .line 650
    if-eqz v12, :cond_290

    .line 651
    .line 652
    const-string v1, "request"

    .line 653
    .line 654
    :goto_28d
    move-object/from16 v26, v1

    .line 655
    .line 656
    goto :goto_293

    .line 657
    :cond_290
    const-string v1, "status"

    .line 658
    .line 659
    goto :goto_28d

    .line 660
    :goto_293
    invoke-virtual/range {v27 .. v27}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 661
    .line 662
    .line 663
    const/16 v29, 0x0

    .line 664
    .line 665
    const/16 v30, 0x60

    .line 666
    .line 667
    const/16 v28, 0x0

    .line 668
    .line 669
    invoke-static/range {v22 .. v30}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->request$default(Lcom/xuannguyen/cmtoppo/service/ServiceClient;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ZLcom/xuannguyen/cmtoppo/core/IShellBridge;I)Lorg/json/JSONObject;

    .line 670
    .line 671
    .line 672
    move-result-object v1

    .line 673
    move-object/from16 v5, v23

    .line 674
    .line 675
    move-object/from16 v15, v24

    .line 676
    .line 677
    invoke-virtual {v1, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 678
    .line 679
    .line 680
    move-result-object v7

    .line 681
    invoke-static {v7, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 682
    .line 683
    .line 684
    move-result v6

    .line 685
    if-eqz v6, :cond_382

    .line 686
    .line 687
    invoke-static {v5, v1}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->save(Ljava/io/File;Lorg/json/JSONObject;)V

    .line 688
    .line 689
    .line 690
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->parse(Lorg/json/JSONObject;)Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 691
    .line 692
    .line 693
    move-result-object v1

    .line 694
    iput-object v1, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 695
    .line 696
    iget-object v6, v1, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->state:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 697
    .line 698
    sget-object v7, Lcom/xuannguyen/cmtoppo/service/Access;->Active:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 699
    .line 700
    if-ne v6, v7, :cond_2c0

    .line 701
    .line 702
    const-string v1, "ACTIVE"

    .line 703
    .line 704
    goto :goto_2db

    .line 705
    :cond_2c0
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->requestState:Ljava/lang/String;

    .line 706
    .line 707
    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 708
    .line 709
    .line 710
    move-result v6

    .line 711
    if-eqz v6, :cond_2db

    .line 712
    .line 713
    iget-object v1, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 714
    .line 715
    check-cast v1, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 716
    .line 717
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->state:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 718
    .line 719
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 720
    .line 721
    .line 722
    move-result-object v1

    .line 723
    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 724
    .line 725
    invoke-virtual {v1, v6}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 726
    .line 727
    .line 728
    move-result-object v1

    .line 729
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 730
    .line 731
    .line 732
    :cond_2db
    :goto_2db
    sget-object v6, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 733
    .line 734
    sget-object v6, Lkotlinx/coroutines/internal/MainDispatcherLoader;->dispatcher:Lkotlinx/coroutines/android/HandlerContext;

    .line 735
    .line 736
    iget-object v6, v6, Lkotlinx/coroutines/android/HandlerContext;->immediate:Lkotlinx/coroutines/android/HandlerContext;

    .line 737
    .line 738
    new-instance v7, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;

    .line 739
    .line 740
    move-object/from16 v11, v18

    .line 741
    .line 742
    const/4 v10, 0x0

    .line 743
    invoke-direct {v7, v8, v1, v11, v10}, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;B)V

    .line 744
    .line 745
    .line 746
    iput-object v14, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->L$0:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 747
    .line 748
    iput-object v3, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->L$1:Lorg/json/JSONObject;

    .line 749
    .line 750
    iput-object v2, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 751
    .line 752
    iput-object v5, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->L$5:Ljava/io/File;

    .line 753
    .line 754
    iput-object v15, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->L$6:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 755
    .line 756
    iput v12, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->I$0:I

    .line 757
    .line 758
    const/4 v1, 0x2

    .line 759
    iput-byte v1, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->label:B

    .line 760
    .line 761
    invoke-static {v6, v7, v4}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 762
    .line 763
    .line 764
    move-result-object v1

    .line 765
    if-ne v1, v9, :cond_300

    .line 766
    .line 767
    goto/16 :goto_372

    .line 768
    .line 769
    :cond_300
    move-object v7, v2

    .line 770
    move-object v10, v3

    .line 771
    move-object v1, v5

    .line 772
    move-object v2, v15

    .line 773
    goto/16 :goto_5f

    .line 774
    .line 775
    :goto_306
    if-eqz v16, :cond_378

    .line 776
    .line 777
    iget-object v5, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 778
    .line 779
    check-cast v5, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 780
    .line 781
    iget-object v6, v5, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->state:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 782
    .line 783
    sget-object v7, Lcom/xuannguyen/cmtoppo/service/Access;->Active:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 784
    .line 785
    if-ne v6, v7, :cond_37a

    .line 786
    .line 787
    iget-object v5, v5, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->requestState:Ljava/lang/String;

    .line 788
    .line 789
    const-string v6, "APPROVED"

    .line 790
    .line 791
    invoke-virtual {v5, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 792
    .line 793
    .line 794
    move-result v5

    .line 795
    if-eqz v5, :cond_37a

    .line 796
    .line 797
    const-string v5, "rootReady"

    .line 798
    .line 799
    invoke-virtual {v10, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 800
    .line 801
    .line 802
    move-result v5

    .line 803
    if-nez v5, :cond_378

    .line 804
    .line 805
    invoke-virtual {v0, v2}, Lcom/xuannguyen/cmtoppo/core/SessionStateStore;->jobStore(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 806
    .line 807
    .line 808
    move-result-object v0

    .line 809
    invoke-virtual {v8}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getServiceClient()Lcom/xuannguyen/cmtoppo/service/ServiceClient;

    .line 810
    .line 811
    .line 812
    move-result-object v5

    .line 813
    invoke-virtual {v0, v1}, Lcom/xuannguyen/cmtoppo/core/JobStore;->bootstrapHash(Ljava/io/File;)Ljava/lang/String;

    .line 814
    .line 815
    .line 816
    move-result-object v0

    .line 817
    new-instance v6, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$17$1;

    .line 818
    .line 819
    const/4 v7, 0x5

    .line 820
    const/4 v11, 0x0

    .line 821
    invoke-direct {v6, v8, v11, v7}, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$17$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/coroutines/Continuation;B)V

    .line 822
    .line 823
    .line 824
    iput-object v11, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->L$0:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 825
    .line 826
    iput-object v10, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->L$1:Lorg/json/JSONObject;

    .line 827
    .line 828
    iput-object v11, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 829
    .line 830
    iput-object v1, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->L$5:Ljava/io/File;

    .line 831
    .line 832
    iput-object v2, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->L$6:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 833
    .line 834
    iput v12, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->I$0:I

    .line 835
    .line 836
    const/4 v7, 0x3

    .line 837
    iput-byte v7, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->label:B

    .line 838
    .line 839
    const-string v4, "root"

    .line 840
    .line 841
    move-object v7, v5

    .line 842
    move-object v5, v0

    .line 843
    move-object v0, v7

    .line 844
    move-object/from16 v7, p0

    .line 845
    .line 846
    invoke-virtual/range {v0 .. v7}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->deploy(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/core/IShellBridge;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 847
    .line 848
    .line 849
    move-result-object v0

    .line 850
    move-object v4, v7

    .line 851
    if-ne v0, v9, :cond_355

    .line 852
    .line 853
    goto :goto_372

    .line 854
    :cond_355
    move-object v3, v2

    .line 855
    move-object v2, v1

    .line 856
    :goto_357
    move-object v1, v0

    .line 857
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 858
    .line 859
    iput-object v11, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->L$0:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 860
    .line 861
    iput-object v10, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->L$1:Lorg/json/JSONObject;

    .line 862
    .line 863
    iput-object v11, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 864
    .line 865
    iput-object v11, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->L$5:Ljava/io/File;

    .line 866
    .line 867
    iput-object v11, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->L$6:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 868
    .line 869
    iput v12, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->I$0:I

    .line 870
    .line 871
    const/4 v0, 0x4

    .line 872
    iput-byte v0, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1;->label:B

    .line 873
    .line 874
    const/16 v5, 0x8

    .line 875
    .line 876
    move-object v0, v8

    .line 877
    invoke-static/range {v0 .. v5}, Lcom/xuannguyen/cmtoppo/MainViewModel;->ensureRoot$default(Lcom/xuannguyen/cmtoppo/MainViewModel;Lcom/xuannguyen/cmtoppo/core/IShellBridge;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lkotlin/coroutines/jvm/internal/ContinuationImpl;I)Ljava/lang/Object;

    .line 878
    .line 879
    .line 880
    move-result-object v1

    .line 881
    if-ne v1, v9, :cond_373

    .line 882
    .line 883
    :goto_372
    return-object v9

    .line 884
    :cond_373
    :goto_373
    move-object v14, v1

    .line 885
    check-cast v14, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 886
    .line 887
    :goto_376
    move-object v3, v10

    .line 888
    goto :goto_39d

    .line 889
    :cond_378
    move-object v0, v8

    .line 890
    goto :goto_380

    .line 891
    :cond_37a
    invoke-static/range {v21 .. v21}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 892
    .line 893
    .line 894
    const/16 v18, 0x0

    .line 895
    .line 896
    return-object v18

    .line 897
    :goto_380
    move-object v14, v3

    .line 898
    goto :goto_376

    .line 899
    :cond_382
    const-string v0, "CMT_PHOTOS_APPROVAL_MISMATCH"

    .line 900
    .line 901
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 902
    .line 903
    .line 904
    return-object v18

    .line 905
    :cond_388
    const/4 v0, 0x0

    .line 906
    new-array v0, v0, [Ljava/lang/Object;

    .line 907
    .line 908
    const v1, 0x7f0b0134

    .line 909
    .line 910
    .line 911
    invoke-static {v1, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->failText(I[Ljava/lang/Object;)V

    .line 912
    .line 913
    .line 914
    throw v18

    .line 915
    :cond_392
    const-string v0, "Required value was null."

    .line 916
    .line 917
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 918
    .line 919
    .line 920
    return-object v18

    .line 921
    :cond_398
    move-object v0, v8

    .line 922
    move-object/from16 v16, v11

    .line 923
    .line 924
    if-nez v16, :cond_3bb

    .line 925
    .line 926
    :goto_39d
    new-instance v1, Lorg/json/JSONObject;

    .line 927
    .line 928
    if-nez v16, :cond_3a6

    .line 929
    .line 930
    invoke-virtual {v3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 931
    .line 932
    .line 933
    move-result-object v2

    .line 934
    goto :goto_3ae

    .line 935
    :cond_3a6
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Boolean;->booleanValue()Z

    .line 936
    .line 937
    .line 938
    move-result v2

    .line 939
    invoke-interface {v14, v2}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->changePhotosAiLabel(Z)Ljava/lang/String;

    .line 940
    .line 941
    .line 942
    move-result-object v2

    .line 943
    :goto_3ae
    invoke-direct {v1, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 944
    .line 945
    .line 946
    if-eqz v16, :cond_3ba

    .line 947
    .line 948
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 949
    .line 950
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/MainViewModel;->photosAiLabelReceipt:Ljava/io/File;

    .line 951
    .line 952
    invoke-static {v0, v1}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Lorg/json/JSONObject;)V

    .line 953
    .line 954
    .line 955
    :cond_3ba
    return-object v1

    .line 956
    :cond_3bb
    invoke-static/range {v21 .. v21}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 957
    .line 958
    .line 959
    const/16 v18, 0x0

    .line 960
    .line 961
    return-object v18
.end method

###### Class com.xuannguyen.cmtoppo.MainViewModel$photosAiLabel$1$result$1.AnonymousClass9 (com.xuannguyen.cmtoppo.MainViewModel$photosAiLabel$1$result$1$9)
.class public final Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic $nextApproval:Ljava/lang/String;

.field public final synthetic $r8$classId:B

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;


# direct methods
.method public synthetic constructor <init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;B)V
    .registers 5

    .line 1
    iput-byte p4, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;->$r8$classId:B

    .line 2
    .line 3
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;->$nextApproval:Ljava/lang/String;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .registers 5

    .line 1
    iget-byte p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;->$r8$classId:B

    .line 2
    .line 3
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;->$nextApproval:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 6
    .line 7
    packed-switch p1, :pswitch_data_34

    .line 8
    .line 9
    .line 10
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;

    .line 11
    .line 12
    const/4 v1, 0x5

    .line 13
    invoke-direct {p1, p0, v0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;B)V

    .line 14
    .line 15
    .line 16
    return-object p1

    .line 17
    :pswitch_10
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;

    .line 18
    .line 19
    const/4 v1, 0x4

    .line 20
    invoke-direct {p1, p0, v0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;B)V

    .line 21
    .line 22
    .line 23
    return-object p1

    .line 24
    :pswitch_17
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;

    .line 25
    .line 26
    const/4 v1, 0x3

    .line 27
    invoke-direct {p1, p0, v0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;B)V

    .line 28
    .line 29
    .line 30
    return-object p1

    .line 31
    :pswitch_1e
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;

    .line 32
    .line 33
    const/4 v1, 0x2

    .line 34
    invoke-direct {p1, p0, v0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;B)V

    .line 35
    .line 36
    .line 37
    return-object p1

    .line 38
    :pswitch_25
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;

    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    invoke-direct {p1, p0, v0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;B)V

    .line 42
    .line 43
    .line 44
    return-object p1

    .line 45
    :pswitch_2c
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    invoke-direct {p1, p0, v0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;B)V

    .line 49
    .line 50
    .line 51
    return-object p1

    .line 52
    nop

    .line 53
    :pswitch_data_34
    .packed-switch 0x0
        :pswitch_2c
        :pswitch_25
        :pswitch_1e
        :pswitch_17
        :pswitch_10
    .end packed-switch
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 5

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;->$r8$classId:B

    .line 2
    .line 3
    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 4
    .line 5
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 6
    .line 7
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_4c

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :pswitch_16
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;

    .line 28
    .line 29
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :pswitch_21
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;

    .line 39
    .line 40
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :pswitch_2c
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;

    .line 50
    .line 51
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0

    .line 56
    :pswitch_37
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;

    .line 61
    .line 62
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0

    .line 67
    :pswitch_42
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;

    .line 72
    .line 73
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    return-object v1

    .line 77
    :pswitch_data_4c
    .packed-switch 0x0
        :pswitch_42
        :pswitch_37
        :pswitch_2c
        :pswitch_21
        :pswitch_16
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-byte v1, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;->$r8$classId:B

    .line 4
    .line 5
    const/16 v2, 0x2f

    .line 6
    .line 7
    const-string v3, "https://"

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    const-string v5, "https://cmtapp.choimaytau.com"

    .line 11
    .line 12
    const/4 v6, 0x1

    .line 13
    const/4 v7, 0x0

    .line 14
    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;->$nextApproval:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$photosAiLabel$1$result$1$9;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 17
    .line 18
    packed-switch v1, :pswitch_data_192

    .line 19
    .line 20
    .line 21
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 22
    .line 23
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getServiceClient()Lcom/xuannguyen/cmtoppo/service/ServiceClient;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    :try_start_20
    invoke-static {v5, v3, v7}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_c3

    .line 38
    .line 39
    invoke-static {v8}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 48
    .line 49
    invoke-virtual {v1, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    const-string v3, "^[a-f0-9]{64}$"

    .line 57
    .line 58
    invoke-static {v3}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v3, v1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-virtual {v3}, Ljava/util/regex/Matcher;->matches()Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-nez v3, :cond_51

    .line 74
    .line 75
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 76
    .line 77
    goto/16 :goto_cf

    .line 78
    .line 79
    :catchall_4e
    move-exception v0

    .line 80
    goto/16 :goto_cb

    .line 81
    .line 82
    :cond_51
    new-array v3, v6, [C

    .line 83
    .line 84
    aput-char v2, v3, v7

    .line 85
    .line 86
    invoke-static {v5, v3}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/String;[C)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    new-instance v3, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string v2, "/api/cmt/vivo/rf-eligibility?deviceHash="

    .line 99
    .line 100
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v9

    .line 110
    invoke-virtual {v0, v9}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->transportFor(Ljava/lang/String;)Lokhttp3/ConnectionPool;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    new-instance v8, Lcom/xuannguyen/cmtoppo/service/HttpRequest;

    .line 115
    .line 116
    const-string v10, "GET"

    .line 117
    .line 118
    const/16 v14, 0xfa0

    .line 119
    .line 120
    const/16 v15, 0x49c

    .line 121
    .line 122
    const/4 v11, 0x0

    .line 123
    const/4 v12, 0x0

    .line 124
    const/16 v13, 0xfa0

    .line 125
    .line 126
    invoke-direct/range {v8 .. v15}, Lcom/xuannguyen/cmtoppo/service/HttpRequest;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[BIII)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v0, v8}, Lokhttp3/ConnectionPool;->execute(Lcom/xuannguyen/cmtoppo/service/HttpRequest;)Lcom/xuannguyen/cmtoppo/service/HttpResponse;

    .line 130
    .line 131
    .line 132
    move-result-object v1
    :try_end_84
    .catchall {:try_start_20 .. :try_end_84} :catchall_4e

    .line 133
    :try_start_84
    invoke-interface {v1}, Lcom/xuannguyen/cmtoppo/service/HttpResponse;->isSuccessful()Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-nez v0, :cond_95

    .line 138
    .line 139
    invoke-interface {v1}, Lcom/xuannguyen/cmtoppo/service/HttpResponse;->drainAndClose()V
    :try_end_8d
    .catchall {:try_start_84 .. :try_end_8d} :catchall_92

    .line 140
    .line 141
    .line 142
    :try_start_8d
    invoke-interface {v1}, Ljava/io/Closeable;->close()V
    :try_end_90
    .catchall {:try_start_8d .. :try_end_90} :catchall_4e

    .line 143
    .line 144
    .line 145
    :goto_90
    move-object v0, v4

    .line 146
    goto :goto_cf

    .line 147
    :catchall_92
    move-exception v0

    .line 148
    move-object v2, v0

    .line 149
    goto :goto_bd

    .line 150
    :cond_95
    :try_start_95
    sget-object v0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$postOnce$2$bytes$1;->INSTANCE$1:Lcom/xuannguyen/cmtoppo/service/ServiceClient$postOnce$2$bytes$1;

    .line 151
    .line 152
    const/16 v2, 0x1000

    .line 153
    .line 154
    invoke-static {v1, v2, v7, v0}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->readBoundedBytes(Lcom/xuannguyen/cmtoppo/service/HttpResponse;IZLkotlin/jvm/functions/Function0;)[B

    .line 155
    .line 156
    .line 157
    move-result-object v0
    :try_end_9d
    .catchall {:try_start_95 .. :try_end_9d} :catchall_92

    .line 158
    if-nez v0, :cond_a3

    .line 159
    .line 160
    :try_start_9f
    invoke-interface {v1}, Ljava/io/Closeable;->close()V
    :try_end_a2
    .catchall {:try_start_9f .. :try_end_a2} :catchall_4e

    .line 161
    .line 162
    .line 163
    goto :goto_90

    .line 164
    :cond_a3
    :try_start_a3
    new-instance v2, Lorg/json/JSONObject;

    .line 165
    .line 166
    new-instance v3, Ljava/lang/String;

    .line 167
    .line 168
    sget-object v5, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 169
    .line 170
    invoke-direct {v3, v0, v5}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 171
    .line 172
    .line 173
    invoke-direct {v2, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    const-string v0, "eligible"

    .line 177
    .line 178
    invoke-virtual {v2, v0, v7}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 179
    .line 180
    .line 181
    move-result v0

    .line 182
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 183
    .line 184
    .line 185
    move-result-object v0
    :try_end_b9
    .catchall {:try_start_a3 .. :try_end_b9} :catchall_92

    .line 186
    :try_start_b9
    invoke-interface {v1}, Ljava/io/Closeable;->close()V
    :try_end_bc
    .catchall {:try_start_b9 .. :try_end_bc} :catchall_4e

    .line 187
    .line 188
    .line 189
    goto :goto_cf

    .line 190
    :goto_bd
    :try_start_bd
    throw v2
    :try_end_be
    .catchall {:try_start_bd .. :try_end_be} :catchall_be

    .line 191
    :catchall_be
    move-exception v0

    .line 192
    :try_start_bf
    invoke-static {v1, v2}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 193
    .line 194
    .line 195
    throw v0

    .line 196
    :cond_c3
    const-string v0, "HTTPS_REQUIRED"

    .line 197
    .line 198
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 199
    .line 200
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    throw v1
    :try_end_cb
    .catchall {:try_start_bf .. :try_end_cb} :catchall_4e

    .line 204
    :goto_cb
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    :goto_cf
    instance-of v1, v0, Lkotlin/Result$Failure;

    .line 209
    .line 210
    if-eqz v1, :cond_d4

    .line 211
    .line 212
    goto :goto_d5

    .line 213
    :cond_d4
    move-object v4, v0

    .line 214
    :goto_d5
    check-cast v4, Ljava/lang/Boolean;

    .line 215
    .line 216
    return-object v4

    .line 217
    :pswitch_d8
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 218
    .line 219
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/MainViewModel;->ueStore:Lcom/xuannguyen/cmtoppo/ErrorState;

    .line 223
    .line 224
    const-string v1, "cmtopus-ue-runtime-lite"

    .line 225
    .line 226
    invoke-virtual {v0, v1, v8}, Lcom/xuannguyen/cmtoppo/ErrorState;->etag(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    return-object v0

    .line 231
    :pswitch_e6
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 232
    .line 233
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/MainViewModel;->ueStore:Lcom/xuannguyen/cmtoppo/ErrorState;

    .line 237
    .line 238
    const-string v1, "cmtopus-ue-runtime"

    .line 239
    .line 240
    invoke-virtual {v0, v1, v8}, Lcom/xuannguyen/cmtoppo/ErrorState;->etag(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    return-object v0

    .line 245
    :pswitch_f4
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 246
    .line 247
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 248
    .line 249
    .line 250
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/MainViewModel;->ueStore:Lcom/xuannguyen/cmtoppo/ErrorState;

    .line 251
    .line 252
    const-string v1, "cmtopus-ue-offers"

    .line 253
    .line 254
    invoke-virtual {v0, v1, v8}, Lcom/xuannguyen/cmtoppo/ErrorState;->etag(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    return-object v0

    .line 259
    :pswitch_102
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 260
    .line 261
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getServiceClient()Lcom/xuannguyen/cmtoppo/service/ServiceClient;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 269
    .line 270
    .line 271
    new-instance v9, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda8;

    .line 272
    .line 273
    const/16 v10, 0x11

    .line 274
    .line 275
    invoke-direct {v9, v10}, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda8;-><init>(B)V

    .line 276
    .line 277
    .line 278
    iput-object v0, v9, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda8;->f$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 279
    .line 280
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 281
    .line 282
    .line 283
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 284
    .line 285
    .line 286
    invoke-static {v5, v3, v7}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 287
    .line 288
    .line 289
    move-result v0

    .line 290
    if-eqz v0, :cond_17c

    .line 291
    .line 292
    const-string v0, "ue"

    .line 293
    .line 294
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/UeCatalog;->enabled(Ljava/lang/String;)Z

    .line 295
    .line 296
    .line 297
    move-result v0

    .line 298
    new-array v3, v6, [C

    .line 299
    .line 300
    aput-char v2, v3, v7

    .line 301
    .line 302
    invoke-static {v5, v3}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/String;[C)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v2

    .line 306
    if-eqz v0, :cond_136

    .line 307
    .line 308
    const-string v3, "&envelope=1"

    .line 309
    .line 310
    goto :goto_138

    .line 311
    :cond_136
    const-string v3, ""

    .line 312
    .line 313
    :goto_138
    new-instance v4, Ljava/lang/StringBuilder;

    .line 314
    .line 315
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 316
    .line 317
    .line 318
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    const-string v2, "/api/cmt/catalog?protocol=2&channel=ue&client=709"

    .line 322
    .line 323
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 324
    .line 325
    .line 326
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 327
    .line 328
    .line 329
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v2

    .line 333
    if-eqz v8, :cond_15f

    .line 334
    .line 335
    invoke-static {v8}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 336
    .line 337
    .line 338
    move-result v3

    .line 339
    if-eqz v3, :cond_155

    .line 340
    .line 341
    goto :goto_15f

    .line 342
    :cond_155
    const-string v3, "If-None-Match"

    .line 343
    .line 344
    invoke-static {v3, v8}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    .line 345
    .line 346
    .line 347
    move-result-object v3

    .line 348
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 349
    .line 350
    .line 351
    goto :goto_161

    .line 352
    :cond_15f
    :goto_15f
    sget-object v3, Lkotlin/collections/EmptyMap;->INSTANCE:Lkotlin/collections/EmptyMap;

    .line 353
    .line 354
    :goto_161
    new-instance v4, Lcom/xuannguyen/cmtoppo/MainActivityKt$$ExternalSyntheticLambda8;

    .line 355
    .line 356
    invoke-direct {v4, v6}, Lcom/xuannguyen/cmtoppo/MainActivityKt$$ExternalSyntheticLambda8;-><init>(B)V

    .line 357
    .line 358
    .line 359
    iput-object v1, v4, Lcom/xuannguyen/cmtoppo/MainActivityKt$$ExternalSyntheticLambda8;->f$0:Ljava/lang/Object;

    .line 360
    .line 361
    iput-object v2, v4, Lcom/xuannguyen/cmtoppo/MainActivityKt$$ExternalSyntheticLambda8;->f$2:Ljava/lang/Object;

    .line 362
    .line 363
    iput-object v3, v4, Lcom/xuannguyen/cmtoppo/MainActivityKt$$ExternalSyntheticLambda8;->f$3:Ljava/lang/Object;

    .line 364
    .line 365
    iput-object v8, v4, Lcom/xuannguyen/cmtoppo/MainActivityKt$$ExternalSyntheticLambda8;->f$4:Ljava/lang/Object;

    .line 366
    .line 367
    iput-boolean v0, v4, Lcom/xuannguyen/cmtoppo/MainActivityKt$$ExternalSyntheticLambda8;->f$1:Z

    .line 368
    .line 369
    iput-object v9, v4, Lcom/xuannguyen/cmtoppo/MainActivityKt$$ExternalSyntheticLambda8;->f$5:Ljava/lang/Object;

    .line 370
    .line 371
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 372
    .line 373
    .line 374
    invoke-static {v1, v4}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->retryOnTransientIo$default(Lcom/xuannguyen/cmtoppo/service/ServiceClient;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    check-cast v0, Lcom/xuannguyen/cmtoppo/service/OffersCatalogFetch;

    .line 379
    .line 380
    return-object v0

    .line 381
    :cond_17c
    const v0, 0x7f0b0177

    .line 382
    .line 383
    .line 384
    new-array v1, v7, [Ljava/lang/Object;

    .line 385
    .line 386
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->failText(I[Ljava/lang/Object;)V

    .line 387
    .line 388
    .line 389
    throw v4

    .line 390
    :pswitch_185
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 391
    .line 392
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 393
    .line 394
    .line 395
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/MainViewModel;->photosAiLabelApproval$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 396
    .line 397
    invoke-virtual {v0, v8}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V

    .line 398
    .line 399
    .line 400
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 401
    .line 402
    return-object v0

    .line 403
    :pswitch_data_192
    .packed-switch 0x0
        :pswitch_185
        :pswitch_102
        :pswitch_f4
        :pswitch_e6
        :pswitch_d8
    .end packed-switch
.end method
