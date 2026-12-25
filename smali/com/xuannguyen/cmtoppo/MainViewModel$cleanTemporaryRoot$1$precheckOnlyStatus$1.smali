###### Class com.xuannguyen.cmtoppo.MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1 (com.xuannguyen.cmtoppo.MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1)
.class public final Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic $dispatched:Lkotlin/jvm/internal/Ref$BooleanRef;

.field public final synthetic $wasAlreadyVerifiedReady:Z

.field public I$0:I

.field public I$1:I

.field public synthetic L$0:Ljava/lang/Object;

.field public L$1:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

.field public L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public L$6:Ljava/lang/String;

.field public L$7:Lcom/xuannguyen/cmtoppo/MainViewModel;

.field public L$8:Ljava/io/File;

.field public label:B

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/MainViewModel;ZLkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/coroutines/Continuation;)V
    .registers 5

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->$wasAlreadyVerifiedReady:Z

    .line 4
    .line 5
    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->$dispatched:Lkotlin/jvm/internal/Ref$BooleanRef;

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
    .registers 6

    .line 1
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->$wasAlreadyVerifiedReady:Z

    .line 4
    .line 5
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->$dispatched:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;ZLkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$0:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$0:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lkotlinx/coroutines/CoroutineScope;

    .line 6
    .line 7
    sget-object v2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 8
    .line 9
    iget-byte v3, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->label:B

    .line 10
    .line 11
    const/4 v4, 0x5

    .line 12
    const/4 v5, 0x4

    .line 13
    const/4 v6, 0x3

    .line 14
    const/4 v7, 0x2

    .line 15
    const-string v8, "operationId"

    .line 16
    .line 17
    const/4 v9, 0x0

    .line 18
    const-string v10, "CLEAN_BOOT_OBSERVED"

    .line 19
    .line 20
    const-string v11, "completed"

    .line 21
    .line 22
    const/4 v12, 0x1

    .line 23
    iget-object v13, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 24
    .line 25
    const/4 v14, 0x0

    .line 26
    if-eqz v3, :cond_5d

    .line 27
    .line 28
    if-eq v3, v12, :cond_57

    .line 29
    .line 30
    if-eq v3, v7, :cond_51

    .line 31
    .line 32
    if-eq v3, v6, :cond_3f

    .line 33
    .line 34
    if-eq v3, v5, :cond_34

    .line 35
    .line 36
    if-ne v3, v4, :cond_2e

    .line 37
    .line 38
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 39
    .line 40
    iget-object v2, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$1:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 41
    .line 42
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto/16 :goto_211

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
    return-object v14

    .line 53
    :cond_34
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$7:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 54
    .line 55
    check-cast v0, Ljava/io/File;

    .line 56
    .line 57
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$6:Ljava/lang/String;

    .line 58
    .line 59
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto/16 :goto_28f

    .line 63
    .line 64
    :cond_3f
    iget v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->I$1:I

    .line 65
    .line 66
    iget v3, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->I$0:I

    .line 67
    .line 68
    iget-object v4, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$8:Ljava/io/File;

    .line 69
    .line 70
    iget-object v13, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$7:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 71
    .line 72
    iget-object v6, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$6:Ljava/lang/String;

    .line 73
    .line 74
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    move v9, v3

    .line 78
    move v3, v0

    .line 79
    move-object v0, v6

    .line 80
    goto/16 :goto_26d

    .line 81
    .line 82
    :cond_51
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    move-object/from16 v0, p1

    .line 86
    .line 87
    goto :goto_91

    .line 88
    :cond_57
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    move-object/from16 v0, p1

    .line 92
    .line 93
    goto :goto_7d

    .line 94
    :cond_5d
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/TemporaryRootCleanup;->persistentLaunchers:Ljava/util/List;

    .line 98
    .line 99
    iget-object v3, v13, Lcom/xuannguyen/cmtoppo/MainViewModel;->jobsRoot:Ljava/io/File;

    .line 100
    .line 101
    invoke-static {v3}, Lcom/xuannguyen/cmtoppo/core/TemporaryRootCleanup;->requireCompletedJobs(Ljava/io/File;)V

    .line 102
    .line 103
    .line 104
    iget-boolean v3, v13, Lcom/xuannguyen/cmtoppo/MainViewModel;->ue:Z

    .line 105
    .line 106
    if-eqz v3, :cond_81

    .line 107
    .line 108
    new-instance v3, Lcom/xuannguyen/cmtoppo/UiTextKt$$ExternalSyntheticLambda0;

    .line 109
    .line 110
    const/4 v7, 0x7

    .line 111
    invoke-direct {v3, v7}, Lcom/xuannguyen/cmtoppo/UiTextKt$$ExternalSyntheticLambda0;-><init>(B)V

    .line 112
    .line 113
    .line 114
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$0:Ljava/lang/Object;

    .line 115
    .line 116
    iput-byte v12, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->label:B

    .line 117
    .line 118
    invoke-virtual {v13, v3, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->withWritableShellBridge(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    if-ne v0, v2, :cond_7d

    .line 123
    .line 124
    goto/16 :goto_28e

    .line 125
    .line 126
    :cond_7d
    :goto_7d
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 127
    .line 128
    :goto_7f
    move-object v3, v0

    .line 129
    goto :goto_94

    .line 130
    :cond_81
    iget-object v3, v13, Lcom/xuannguyen/cmtoppo/MainViewModel;->broker:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 131
    .line 132
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$0:Ljava/lang/Object;

    .line 133
    .line 134
    iput-byte v7, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->label:B

    .line 135
    .line 136
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->workerSeq:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 137
    .line 138
    invoke-virtual {v3, v14, v1}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->connect(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    if-ne v0, v2, :cond_91

    .line 143
    .line 144
    goto/16 :goto_28e

    .line 145
    .line 146
    :cond_91
    :goto_91
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 147
    .line 148
    goto :goto_7f

    .line 149
    :goto_94
    new-instance v7, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 150
    .line 151
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 152
    .line 153
    .line 154
    iget-object v0, v13, Lcom/xuannguyen/cmtoppo/MainViewModel;->temporaryRootReceipt:Ljava/io/File;

    .line 155
    .line 156
    iget-object v15, v13, Lcom/xuannguyen/cmtoppo/MainViewModel;->temporaryRootReceipt:Ljava/io/File;

    .line 157
    .line 158
    const/16 v6, 0x6000

    .line 159
    .line 160
    invoke-static {v0, v6}, Lcom/xuannguyen/cmtoppo/MainViewModel;->readFileTextSafely(Ljava/io/File;I)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    if-eqz v0, :cond_b8

    .line 165
    .line 166
    :try_start_a5
    new-instance v4, Lorg/json/JSONObject;

    .line 167
    .line 168
    invoke-direct {v4, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_aa
    .catchall {:try_start_a5 .. :try_end_aa} :catchall_ab

    .line 169
    .line 170
    .line 171
    goto :goto_b0

    .line 172
    :catchall_ab
    move-exception v0

    .line 173
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 174
    .line 175
    .line 176
    move-result-object v4

    .line 177
    :goto_b0
    instance-of v0, v4, Lkotlin/Result$Failure;

    .line 178
    .line 179
    if-eqz v0, :cond_b5

    .line 180
    .line 181
    move-object v4, v14

    .line 182
    :cond_b5
    check-cast v4, Lorg/json/JSONObject;

    .line 183
    .line 184
    goto :goto_b9

    .line 185
    :cond_b8
    move-object v4, v14

    .line 186
    :goto_b9
    iput-object v4, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 187
    .line 188
    iget-boolean v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->$wasAlreadyVerifiedReady:Z

    .line 189
    .line 190
    if-nez v0, :cond_2a3

    .line 191
    .line 192
    if-eqz v4, :cond_d0

    .line 193
    .line 194
    invoke-virtual {v4, v11}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    if-nez v0, :cond_c8

    .line 199
    .line 200
    goto :goto_c9

    .line 201
    :cond_c8
    move-object v4, v14

    .line 202
    :goto_c9
    if-eqz v4, :cond_d0

    .line 203
    .line 204
    invoke-virtual {v4, v8}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    goto :goto_d1

    .line 209
    :cond_d0
    move-object v0, v14

    .line 210
    :goto_d1
    if-nez v0, :cond_d5

    .line 211
    .line 212
    const-string v0, ""

    .line 213
    .line 214
    :cond_d5
    new-instance v4, Lorg/json/JSONObject;

    .line 215
    .line 216
    invoke-interface {v3, v0}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->temporaryRootStatus(Ljava/lang/String;)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v5

    .line 220
    invoke-direct {v4, v5}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 224
    .line 225
    .line 226
    move-result v0

    .line 227
    const-string v5, "phase"

    .line 228
    .line 229
    if-lez v0, :cond_117

    .line 230
    .line 231
    iget-object v0, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 232
    .line 233
    if-eqz v0, :cond_117

    .line 234
    .line 235
    check-cast v0, Lorg/json/JSONObject;

    .line 236
    .line 237
    const-string v14, "observation"

    .line 238
    .line 239
    invoke-virtual {v0, v14, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 240
    .line 241
    .line 242
    invoke-virtual {v4, v11}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 243
    .line 244
    .line 245
    move-result v0

    .line 246
    if-nez v0, :cond_101

    .line 247
    .line 248
    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    invoke-static {v0, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    move-result v0

    .line 256
    if-eqz v0, :cond_10b

    .line 257
    .line 258
    :cond_101
    iget-object v0, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 259
    .line 260
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 261
    .line 262
    .line 263
    check-cast v0, Lorg/json/JSONObject;

    .line 264
    .line 265
    invoke-virtual {v0, v11, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 266
    .line 267
    .line 268
    :cond_10b
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 269
    .line 270
    iget-object v0, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 271
    .line 272
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 273
    .line 274
    .line 275
    check-cast v0, Lorg/json/JSONObject;

    .line 276
    .line 277
    invoke-static {v15, v0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Lorg/json/JSONObject;)V

    .line 278
    .line 279
    .line 280
    :cond_117
    new-instance v0, Ljava/lang/StringBuilder;

    .line 281
    .line 282
    const-string v14, "Temporary root pre-clean check: "

    .line 283
    .line 284
    invoke-direct {v0, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 288
    .line 289
    .line 290
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    invoke-virtual {v13, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    const-string v0, "launchers"

    .line 298
    .line 299
    invoke-virtual {v4, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v5

    .line 307
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 308
    .line 309
    .line 310
    move-result v14

    .line 311
    invoke-static {v9, v14}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 312
    .line 313
    .line 314
    move-result-object v14

    .line 315
    instance-of v12, v14, Ljava/util/Collection;

    .line 316
    .line 317
    if-eqz v12, :cond_149

    .line 318
    .line 319
    move-object v12, v14

    .line 320
    check-cast v12, Ljava/util/Collection;

    .line 321
    .line 322
    invoke-interface {v12}, Ljava/util/Collection;->isEmpty()Z

    .line 323
    .line 324
    .line 325
    move-result v12

    .line 326
    if-eqz v12, :cond_149

    .line 327
    .line 328
    :cond_147
    const/4 v9, 0x1

    .line 329
    goto :goto_16e

    .line 330
    :cond_149
    invoke-virtual {v14}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 331
    .line 332
    .line 333
    move-result-object v12

    .line 334
    :goto_14d
    move-object v14, v12

    .line 335
    check-cast v14, Lkotlin/ranges/IntProgressionIterator;

    .line 336
    .line 337
    iget-boolean v9, v14, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 338
    .line 339
    if-eqz v9, :cond_147

    .line 340
    .line 341
    invoke-virtual {v14}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    .line 342
    .line 343
    .line 344
    move-result v9

    .line 345
    invoke-virtual {v0, v9}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 346
    .line 347
    .line 348
    move-result-object v9

    .line 349
    const-string v14, "state"

    .line 350
    .line 351
    invoke-virtual {v9, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v9

    .line 355
    const-string v14, "ABSENT"

    .line 356
    .line 357
    invoke-static {v9, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result v9

    .line 361
    if-nez v9, :cond_16c

    .line 362
    .line 363
    const/4 v9, 0x0

    .line 364
    goto :goto_16e

    .line 365
    :cond_16c
    const/4 v9, 0x0

    .line 366
    goto :goto_14d

    .line 367
    :goto_16e
    invoke-static {v5, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    move-result v0

    .line 371
    if-nez v0, :cond_215

    .line 372
    .line 373
    if-eqz v9, :cond_178

    .line 374
    .line 375
    goto/16 :goto_215

    .line 376
    .line 377
    :cond_178
    const-string v0, "canClean"

    .line 378
    .line 379
    invoke-virtual {v4, v0}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 380
    .line 381
    .line 382
    move-result v0

    .line 383
    if-eqz v0, :cond_194

    .line 384
    .line 385
    invoke-virtual {v4, v8}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 386
    .line 387
    .line 388
    move-result v0

    .line 389
    if-eqz v0, :cond_192

    .line 390
    .line 391
    invoke-virtual {v4, v11}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 392
    .line 393
    .line 394
    move-result v0

    .line 395
    if-eqz v0, :cond_194

    .line 396
    .line 397
    invoke-static {v5, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 398
    .line 399
    .line 400
    move-result v0

    .line 401
    if-nez v0, :cond_194

    .line 402
    .line 403
    :cond_192
    const/4 v10, 0x1

    .line 404
    goto :goto_195

    .line 405
    :cond_194
    const/4 v10, 0x0

    .line 406
    :goto_195
    if-nez v10, :cond_1ce

    .line 407
    .line 408
    const-string v0, "ROOT_REMAINS"

    .line 409
    .line 410
    invoke-static {v5, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 411
    .line 412
    .line 413
    move-result v0

    .line 414
    if-eqz v0, :cond_1a3

    .line 415
    .line 416
    const v0, 0x7f0b06c0

    .line 417
    .line 418
    .line 419
    goto :goto_1c8

    .line 420
    :cond_1a3
    const-string v0, "INSPECTION_FAILED"

    .line 421
    .line 422
    const-string v1, "SECURITY_STATE_UNCONFIRMED"

    .line 423
    .line 424
    const-string v2, "PARTIAL_CLEANUP"

    .line 425
    .line 426
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v0

    .line 430
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 431
    .line 432
    .line 433
    move-result-object v0

    .line 434
    invoke-interface {v0, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 435
    .line 436
    .line 437
    move-result v0

    .line 438
    if-eqz v0, :cond_1bb

    .line 439
    .line 440
    const v0, 0x7f0b06bd

    .line 441
    .line 442
    .line 443
    goto :goto_1c8

    .line 444
    :cond_1bb
    invoke-virtual {v4, v8}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 445
    .line 446
    .line 447
    move-result v0

    .line 448
    if-eqz v0, :cond_1c5

    .line 449
    .line 450
    const v0, 0x7f0b06be

    .line 451
    .line 452
    .line 453
    goto :goto_1c8

    .line 454
    :cond_1c5
    const v0, 0x7f0b06c2

    .line 455
    .line 456
    .line 457
    :goto_1c8
    new-instance v1, Ljava/lang/Integer;

    .line 458
    .line 459
    invoke-direct {v1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 460
    .line 461
    .line 462
    return-object v1

    .line 463
    :cond_1ce
    invoke-static {v15, v6}, Lcom/xuannguyen/cmtoppo/MainViewModel;->readFileTextSafely(Ljava/io/File;I)Ljava/lang/String;

    .line 464
    .line 465
    .line 466
    move-result-object v0

    .line 467
    if-eqz v0, :cond_1e8

    .line 468
    .line 469
    :try_start_1d4
    new-instance v4, Lorg/json/JSONObject;

    .line 470
    .line 471
    invoke-direct {v4, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_1d9
    .catchall {:try_start_1d4 .. :try_end_1d9} :catchall_1db

    .line 472
    .line 473
    .line 474
    move-object v0, v4

    .line 475
    goto :goto_1e0

    .line 476
    :catchall_1db
    move-exception v0

    .line 477
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 478
    .line 479
    .line 480
    move-result-object v0

    .line 481
    :goto_1e0
    instance-of v4, v0, Lkotlin/Result$Failure;

    .line 482
    .line 483
    if-eqz v4, :cond_1e5

    .line 484
    .line 485
    const/4 v0, 0x0

    .line 486
    :cond_1e5
    check-cast v0, Lorg/json/JSONObject;

    .line 487
    .line 488
    goto :goto_1e9

    .line 489
    :cond_1e8
    const/4 v0, 0x0

    .line 490
    :goto_1e9
    iput-object v0, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 491
    .line 492
    sget-object v0, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 493
    .line 494
    sget-object v0, Lkotlinx/coroutines/internal/MainDispatcherLoader;->dispatcher:Lkotlinx/coroutines/android/HandlerContext;

    .line 495
    .line 496
    iget-object v0, v0, Lkotlinx/coroutines/android/HandlerContext;->immediate:Lkotlinx/coroutines/android/HandlerContext;

    .line 497
    .line 498
    new-instance v4, Lcom/xuannguyen/cmtoppo/MainViewModel$reboot$2$1;

    .line 499
    .line 500
    const/4 v5, 0x4

    .line 501
    const/4 v6, 0x0

    .line 502
    invoke-direct {v4, v13, v6, v5}, Lcom/xuannguyen/cmtoppo/MainViewModel$reboot$2$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/coroutines/Continuation;B)V

    .line 503
    .line 504
    .line 505
    iput-object v6, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$0:Ljava/lang/Object;

    .line 506
    .line 507
    iput-object v3, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$1:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 508
    .line 509
    iput-object v7, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 510
    .line 511
    iput-object v6, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$6:Ljava/lang/String;

    .line 512
    .line 513
    iput v9, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->I$0:I

    .line 514
    .line 515
    iput v10, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->I$1:I

    .line 516
    .line 517
    const/4 v5, 0x5

    .line 518
    iput-byte v5, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->label:B

    .line 519
    .line 520
    invoke-static {v0, v4, v1}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 521
    .line 522
    .line 523
    move-result-object v0

    .line 524
    if-ne v0, v2, :cond_20f

    .line 525
    .line 526
    goto/16 :goto_28e

    .line 527
    .line 528
    :cond_20f
    move-object v2, v3

    .line 529
    move-object v0, v7

    .line 530
    :goto_211
    move-object v7, v0

    .line 531
    move-object v3, v2

    .line 532
    goto/16 :goto_2a3

    .line 533
    .line 534
    :cond_215
    :goto_215
    invoke-virtual {v13}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getJob()Ljava/io/File;

    .line 535
    .line 536
    .line 537
    move-result-object v0

    .line 538
    if-eqz v0, :cond_290

    .line 539
    .line 540
    const-string v3, "done"

    .line 541
    .line 542
    invoke-static {v0, v3}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Z

    .line 543
    .line 544
    .line 545
    move-result v3

    .line 546
    if-eqz v3, :cond_231

    .line 547
    .line 548
    invoke-virtual {v13}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getWipeData()Z

    .line 549
    .line 550
    .line 551
    move-result v3

    .line 552
    if-nez v3, :cond_231

    .line 553
    .line 554
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->cleanupSettled(Ljava/io/File;)Z

    .line 555
    .line 556
    .line 557
    move-result v3

    .line 558
    if-nez v3, :cond_231

    .line 559
    .line 560
    move-object v4, v0

    .line 561
    goto :goto_232

    .line 562
    :cond_231
    const/4 v4, 0x0

    .line 563
    :goto_232
    if-eqz v4, :cond_290

    .line 564
    .line 565
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$Cleanup;->Done:Lcom/xuannguyen/cmtoppo/core/KeepCompletion$Cleanup;

    .line 566
    .line 567
    invoke-static {v5, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 568
    .line 569
    .line 570
    move-result v3

    .line 571
    if-eqz v3, :cond_23f

    .line 572
    .line 573
    const-string v3, "MANUAL_CLEAN_BOOT_OBSERVED"

    .line 574
    .line 575
    goto :goto_241

    .line 576
    :cond_23f
    const-string v3, "MANUAL_CHECK_ABSENT"

    .line 577
    .line 578
    :goto_241
    invoke-static {v4, v0, v3}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->recordCleanup(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/KeepCompletion$Cleanup;Ljava/lang/String;)V

    .line 579
    .line 580
    .line 581
    sget-object v0, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 582
    .line 583
    sget-object v0, Lkotlinx/coroutines/internal/MainDispatcherLoader;->dispatcher:Lkotlinx/coroutines/android/HandlerContext;

    .line 584
    .line 585
    iget-object v0, v0, Lkotlinx/coroutines/android/HandlerContext;->immediate:Lkotlinx/coroutines/android/HandlerContext;

    .line 586
    .line 587
    new-instance v3, Lcom/xuannguyen/cmtoppo/MainViewModel$reboot$2$1;

    .line 588
    .line 589
    const/4 v6, 0x3

    .line 590
    const/4 v7, 0x0

    .line 591
    invoke-direct {v3, v13, v7, v6}, Lcom/xuannguyen/cmtoppo/MainViewModel$reboot$2$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/coroutines/Continuation;B)V

    .line 592
    .line 593
    .line 594
    iput-object v7, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$0:Ljava/lang/Object;

    .line 595
    .line 596
    iput-object v7, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$1:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 597
    .line 598
    iput-object v7, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 599
    .line 600
    iput-object v5, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$6:Ljava/lang/String;

    .line 601
    .line 602
    iput-object v13, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$7:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 603
    .line 604
    iput-object v4, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$8:Ljava/io/File;

    .line 605
    .line 606
    iput v9, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->I$0:I

    .line 607
    .line 608
    const/4 v7, 0x0

    .line 609
    iput v7, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->I$1:I

    .line 610
    .line 611
    iput-byte v6, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->label:B

    .line 612
    .line 613
    invoke-static {v0, v3, v1}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 614
    .line 615
    .line 616
    move-result-object v0

    .line 617
    if-ne v0, v2, :cond_26b

    .line 618
    .line 619
    goto :goto_28e

    .line 620
    :cond_26b
    move-object v0, v5

    .line 621
    const/4 v3, 0x0

    .line 622
    :goto_26d
    invoke-virtual {v13}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getCmtopus()Z

    .line 623
    .line 624
    .line 625
    move-result v5

    .line 626
    if-eqz v5, :cond_28f

    .line 627
    .line 628
    const/4 v6, 0x0

    .line 629
    iput-object v6, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$0:Ljava/lang/Object;

    .line 630
    .line 631
    iput-object v6, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$1:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 632
    .line 633
    iput-object v6, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 634
    .line 635
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$6:Ljava/lang/String;

    .line 636
    .line 637
    iput-object v6, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$7:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 638
    .line 639
    iput-object v6, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->L$8:Ljava/io/File;

    .line 640
    .line 641
    iput v9, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->I$0:I

    .line 642
    .line 643
    iput v3, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->I$1:I

    .line 644
    .line 645
    const/4 v5, 0x4

    .line 646
    iput-byte v5, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->label:B

    .line 647
    .line 648
    const/4 v7, 0x0

    .line 649
    invoke-virtual {v13, v4, v7, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->syncTimeline(Ljava/io/File;ZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 650
    .line 651
    .line 652
    move-result-object v1

    .line 653
    if-ne v1, v2, :cond_28f

    .line 654
    .line 655
    :goto_28e
    return-object v2

    .line 656
    :cond_28f
    :goto_28f
    move-object v5, v0

    .line 657
    :cond_290
    invoke-static {v5, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 658
    .line 659
    .line 660
    move-result v0

    .line 661
    if-eqz v0, :cond_29a

    .line 662
    .line 663
    const v0, 0x7f0b06ba

    .line 664
    .line 665
    .line 666
    goto :goto_29d

    .line 667
    :cond_29a
    const v0, 0x7f0b06b5

    .line 668
    .line 669
    .line 670
    :goto_29d
    new-instance v1, Ljava/lang/Integer;

    .line 671
    .line 672
    invoke-direct {v1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 673
    .line 674
    .line 675
    return-object v1

    .line 676
    :cond_2a3
    :goto_2a3
    iget-object v0, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 677
    .line 678
    if-eqz v0, :cond_2b8

    .line 679
    .line 680
    check-cast v0, Lorg/json/JSONObject;

    .line 681
    .line 682
    invoke-virtual {v0, v11}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 683
    .line 684
    .line 685
    move-result v0

    .line 686
    if-eqz v0, :cond_2b0

    .line 687
    .line 688
    goto :goto_2b8

    .line 689
    :cond_2b0
    const-string v0, "Temporary root operation is still pending"

    .line 690
    .line 691
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 692
    .line 693
    .line 694
    :goto_2b5
    const/16 v16, 0x0

    .line 695
    .line 696
    return-object v16

    .line 697
    :cond_2b8
    :goto_2b8
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 698
    .line 699
    .line 700
    move-result-object v0

    .line 701
    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 702
    .line 703
    .line 704
    move-result-object v0

    .line 705
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 706
    .line 707
    .line 708
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 709
    .line 710
    iget-object v2, v13, Lcom/xuannguyen/cmtoppo/MainViewModel;->temporaryRootReceipt:Ljava/io/File;

    .line 711
    .line 712
    new-instance v4, Lorg/json/JSONObject;

    .line 713
    .line 714
    invoke-direct {v4}, Lorg/json/JSONObject;-><init>()V

    .line 715
    .line 716
    .line 717
    invoke-virtual {v4, v8, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 718
    .line 719
    .line 720
    move-result-object v4

    .line 721
    const/4 v7, 0x0

    .line 722
    invoke-virtual {v4, v11, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 723
    .line 724
    .line 725
    move-result-object v4

    .line 726
    invoke-virtual {v4}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 727
    .line 728
    .line 729
    move-result-object v4

    .line 730
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 731
    .line 732
    .line 733
    invoke-static {v2, v4}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;Ljava/lang/String;)V

    .line 734
    .line 735
    .line 736
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$cleanTemporaryRoot$1$precheckOnlyStatus$1;->$dispatched:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 737
    .line 738
    const/4 v2, 0x1

    .line 739
    iput-boolean v2, v1, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 740
    .line 741
    invoke-interface {v3, v0}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->cleanTemporaryRoot(Ljava/lang/String;)Ljava/lang/String;

    .line 742
    .line 743
    .line 744
    move-result-object v0

    .line 745
    new-instance v1, Ljava/lang/StringBuilder;

    .line 746
    .line 747
    const-string v2, "Temporary root cleanup: "

    .line 748
    .line 749
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 750
    .line 751
    .line 752
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 753
    .line 754
    .line 755
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 756
    .line 757
    .line 758
    move-result-object v0

    .line 759
    invoke-virtual {v13, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V

    .line 760
    .line 761
    .line 762
    goto :goto_2b5
.end method
