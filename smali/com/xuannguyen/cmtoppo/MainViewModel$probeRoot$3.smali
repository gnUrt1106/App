###### Class com.xuannguyen.cmtoppo.MainViewModel$probeRoot$3 (com.xuannguyen.cmtoppo.MainViewModel$probeRoot$3)
.class public final Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public I$0:I

.field public synthetic L$0:Ljava/lang/Object;

.field public L$1:Ljava/io/Serializable;

.field public L$2:Ljava/lang/Object;

.field public L$3:Lkotlin/Unit;

.field public Z$0:Z

.field public label:B

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/coroutines/Continuation;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .registers 4

    .line 1
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$0:Ljava/lang/Object;

    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$0:Ljava/lang/Object;

    .line 4
    .line 5
    move-object v2, v0

    .line 6
    check-cast v2, Lkotlinx/coroutines/CoroutineScope;

    .line 7
    .line 8
    sget-object v3, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 9
    .line 10
    iget-byte v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->label:B

    .line 11
    .line 12
    const/4 v4, 0x4

    .line 13
    const/16 v5, 0xd

    .line 14
    .line 15
    const/4 v6, 0x3

    .line 16
    sget-object v7, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 17
    .line 18
    const/4 v8, 0x1

    .line 19
    const/4 v9, 0x0

    .line 20
    const/4 v14, 0x0

    .line 21
    iget-object v12, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 22
    .line 23
    packed-switch v0, :pswitch_data_396

    .line 24
    .line 25
    .line 26
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    return-object v0

    .line 33
    :pswitch_20
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$1:Ljava/io/Serializable;

    .line 34
    .line 35
    check-cast v0, Ljava/lang/Throwable;

    .line 36
    .line 37
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_391

    .line 41
    .line 42
    :pswitch_29
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto/16 :goto_374

    .line 46
    .line 47
    :pswitch_2e
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$2:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v0, Ljava/io/File;

    .line 50
    .line 51
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$1:Ljava/io/Serializable;

    .line 52
    .line 53
    check-cast v0, Ljava/lang/Exception;

    .line 54
    .line 55
    :try_start_36
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_39
    .catchall {:try_start_36 .. :try_end_39} :catchall_3d

    .line 56
    .line 57
    .line 58
    move-object/from16 v0, p1

    .line 59
    .line 60
    goto/16 :goto_359

    .line 61
    .line 62
    :catchall_3d
    move-exception v0

    .line 63
    goto/16 :goto_379

    .line 64
    .line 65
    :pswitch_40
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$2:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v0, Lkotlinx/coroutines/CoroutineScope;

    .line 68
    .line 69
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$1:Ljava/io/Serializable;

    .line 70
    .line 71
    move-object v2, v0

    .line 72
    check-cast v2, Ljava/lang/Exception;

    .line 73
    .line 74
    :try_start_49
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_4c
    .catchall {:try_start_49 .. :try_end_4c} :catchall_4e

    .line 75
    .line 76
    .line 77
    goto/16 :goto_2f8

    .line 78
    .line 79
    :catchall_4e
    move-exception v0

    .line 80
    goto/16 :goto_2fe

    .line 81
    .line 82
    :pswitch_51
    iget-object v7, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$3:Lkotlin/Unit;

    .line 83
    .line 84
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$2:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/KeepGate$Result$Hidden;

    .line 87
    .line 88
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$1:Ljava/io/Serializable;

    .line 89
    .line 90
    check-cast v0, Ljava/lang/Exception;

    .line 91
    .line 92
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    goto/16 :goto_279

    .line 96
    .line 97
    :pswitch_60
    iget v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->I$0:I

    .line 98
    .line 99
    iget-object v2, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$3:Lkotlin/Unit;

    .line 100
    .line 101
    check-cast v2, Ljava/io/File;

    .line 102
    .line 103
    iget-object v2, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$2:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/KeepGate$Result$Hidden;

    .line 106
    .line 107
    iget-object v2, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$1:Ljava/io/Serializable;

    .line 108
    .line 109
    check-cast v2, Ljava/lang/Exception;

    .line 110
    .line 111
    :try_start_6e
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_71
    .catchall {:try_start_6e .. :try_end_71} :catchall_3d

    .line 112
    .line 113
    .line 114
    goto/16 :goto_25e

    .line 115
    .line 116
    :pswitch_73
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    goto/16 :goto_1f5

    .line 120
    .line 121
    :pswitch_78
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$2:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v0, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 124
    .line 125
    iget-object v4, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$1:Ljava/io/Serializable;

    .line 126
    .line 127
    check-cast v4, Ljava/io/File;

    .line 128
    .line 129
    :try_start_80
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_83
    .catch Ljava/lang/Exception; {:try_start_80 .. :try_end_83} :catch_88
    .catchall {:try_start_80 .. :try_end_83} :catchall_3d

    .line 130
    .line 131
    .line 132
    move-object v4, v0

    .line 133
    move-object/from16 v0, p1

    .line 134
    .line 135
    goto/16 :goto_1b8

    .line 136
    .line 137
    :catch_88
    move-exception v0

    .line 138
    move-object v4, v0

    .line 139
    goto/16 :goto_202

    .line 140
    .line 141
    :pswitch_8c
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$2:Ljava/lang/Object;

    .line 142
    .line 143
    move-object v7, v0

    .line 144
    check-cast v7, Lkotlin/Unit;

    .line 145
    .line 146
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$1:Ljava/io/Serializable;

    .line 147
    .line 148
    check-cast v0, Ljava/io/File;

    .line 149
    .line 150
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    goto/16 :goto_197

    .line 154
    .line 155
    :pswitch_9a
    iget-boolean v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->Z$0:Z

    .line 156
    .line 157
    iget-object v6, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$1:Ljava/io/Serializable;

    .line 158
    .line 159
    check-cast v6, Ljava/io/File;

    .line 160
    .line 161
    :try_start_a0
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_a3
    .catch Ljava/lang/Exception; {:try_start_a0 .. :try_end_a3} :catch_88
    .catchall {:try_start_a0 .. :try_end_a3} :catchall_3d

    .line 162
    .line 163
    .line 164
    goto/16 :goto_177

    .line 165
    .line 166
    :pswitch_a5
    iget-boolean v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->Z$0:Z

    .line 167
    .line 168
    iget-object v6, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$1:Ljava/io/Serializable;

    .line 169
    .line 170
    check-cast v6, Ljava/io/File;

    .line 171
    .line 172
    :try_start_ab
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_ae
    .catch Ljava/lang/Exception; {:try_start_ab .. :try_end_ae} :catch_88
    .catchall {:try_start_ab .. :try_end_ae} :catchall_3d

    .line 173
    .line 174
    .line 175
    goto/16 :goto_15d

    .line 176
    .line 177
    :pswitch_b0
    iget-boolean v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->Z$0:Z

    .line 178
    .line 179
    :try_start_b2
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    move-object/from16 v10, p1

    .line 183
    .line 184
    goto/16 :goto_141

    .line 185
    .line 186
    :pswitch_b9
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    goto :goto_120

    .line 190
    :pswitch_bd
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_c0
    .catch Ljava/lang/Exception; {:try_start_b2 .. :try_end_c0} :catch_88
    .catchall {:try_start_b2 .. :try_end_c0} :catchall_3d

    .line 191
    .line 192
    .line 193
    goto :goto_c4

    .line 194
    :pswitch_c1
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    :cond_c4
    :goto_c4
    :try_start_c4
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 198
    .line 199
    .line 200
    move-result-wide v10

    .line 201
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 206
    .line 207
    .line 208
    move-result-object v13

    .line 209
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getJob()Ljava/io/File;

    .line 210
    .line 211
    .line 212
    move-result-object v15

    .line 213
    invoke-virtual {v12, v13, v15}, Lcom/xuannguyen/cmtoppo/MainViewModel;->pinnedMinUptimeFor(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Ljava/lang/Long;

    .line 214
    .line 215
    .line 216
    move-result-object v13

    .line 217
    invoke-static {v10, v11, v0, v13}, Lcom/xuannguyen/cmtoppo/DeviceKt;->remainingBootWait(JLcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/Long;)J

    .line 218
    .line 219
    .line 220
    move-result-wide v10

    .line 221
    const-wide/16 v15, 0x0

    .line 222
    .line 223
    cmp-long v0, v10, v15

    .line 224
    .line 225
    if-eqz v0, :cond_103

    .line 226
    .line 227
    new-instance v0, Ljava/lang/Long;

    .line 228
    .line 229
    invoke-direct {v0, v10, v11}, Ljava/lang/Long;-><init>(J)V

    .line 230
    .line 231
    .line 232
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    const v10, 0x7f0b01fb

    .line 237
    .line 238
    .line 239
    invoke-static {v10, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    invoke-virtual {v12, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setStatus(Lcom/xuannguyen/cmtoppo/UiText;)V

    .line 244
    .line 245
    .line 246
    iput-object v2, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$0:Ljava/lang/Object;

    .line 247
    .line 248
    iput-byte v8, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->label:B

    .line 249
    .line 250
    const-wide/16 v10, 0x3e8

    .line 251
    .line 252
    invoke-static {v10, v11, v1}, Lkotlinx/coroutines/DelayKt;->delay(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    if-ne v0, v3, :cond_c4

    .line 257
    .line 258
    goto/16 :goto_390

    .line 259
    .line 260
    :cond_103
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->refreshDeviceInfo()Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    invoke-virtual {v12, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setInfo(Lcom/xuannguyen/cmtoppo/DeviceInfo;)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getSupportedSource()Z

    .line 268
    .line 269
    .line 270
    move-result v0

    .line 271
    if-eqz v0, :cond_1f9

    .line 272
    .line 273
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->requireSimBasics()V

    .line 274
    .line 275
    .line 276
    iput-object v2, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$0:Ljava/lang/Object;

    .line 277
    .line 278
    const/4 v0, 0x2

    .line 279
    iput-byte v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->label:B

    .line 280
    .line 281
    invoke-virtual {v12, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->requireSimLock(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    if-ne v0, v3, :cond_120

    .line 286
    .line 287
    goto/16 :goto_390

    .line 288
    .line 289
    :cond_120
    :goto_120
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getEffectiveWipe()Z

    .line 290
    .line 291
    .line 292
    move-result v0

    .line 293
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getJob()Ljava/io/File;

    .line 294
    .line 295
    .line 296
    move-result-object v10

    .line 297
    if-nez v10, :cond_143

    .line 298
    .line 299
    sget-object v10, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 300
    .line 301
    sget-object v10, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 302
    .line 303
    new-instance v11, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$3;

    .line 304
    .line 305
    invoke-direct {v11, v12, v0, v14, v5}, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$3;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;ZLkotlin/coroutines/Continuation;B)V

    .line 306
    .line 307
    .line 308
    iput-object v2, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$0:Ljava/lang/Object;

    .line 309
    .line 310
    iput-boolean v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->Z$0:Z

    .line 311
    .line 312
    iput-byte v6, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->label:B

    .line 313
    .line 314
    invoke-static {v10, v11, v1}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v10

    .line 318
    if-ne v10, v3, :cond_141

    .line 319
    .line 320
    goto/16 :goto_390

    .line 321
    .line 322
    :cond_141
    :goto_141
    check-cast v10, Ljava/io/File;

    .line 323
    .line 324
    :cond_143
    sget-object v11, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 325
    .line 326
    sget-object v11, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 327
    .line 328
    new-instance v13, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$12;

    .line 329
    .line 330
    invoke-direct {v13, v12, v10, v14, v6}, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$12;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lkotlin/coroutines/Continuation;B)V

    .line 331
    .line 332
    .line 333
    iput-object v2, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$0:Ljava/lang/Object;

    .line 334
    .line 335
    iput-object v10, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$1:Ljava/io/Serializable;

    .line 336
    .line 337
    iput-boolean v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->Z$0:Z

    .line 338
    .line 339
    iput-byte v4, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->label:B

    .line 340
    .line 341
    invoke-static {v11, v13, v1}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    move-result-object v6

    .line 345
    if-ne v6, v3, :cond_15c

    .line 346
    .line 347
    goto/16 :goto_390

    .line 348
    .line 349
    :cond_15c
    move-object v6, v10

    .line 350
    :goto_15d
    sget-object v10, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 351
    .line 352
    sget-object v10, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 353
    .line 354
    new-instance v11, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;

    .line 355
    .line 356
    invoke-direct {v11, v12, v6, v14}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lkotlin/coroutines/Continuation;)V

    .line 357
    .line 358
    .line 359
    iput-object v2, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$0:Ljava/lang/Object;

    .line 360
    .line 361
    iput-object v6, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$1:Ljava/io/Serializable;

    .line 362
    .line 363
    iput-boolean v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->Z$0:Z

    .line 364
    .line 365
    const/4 v13, 0x5

    .line 366
    iput-byte v13, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->label:B

    .line 367
    .line 368
    invoke-static {v10, v11, v1}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 369
    .line 370
    .line 371
    move-result-object v10

    .line 372
    if-ne v10, v3, :cond_177

    .line 373
    .line 374
    goto/16 :goto_390

    .line 375
    .line 376
    :cond_177
    :goto_177
    sget-object v10, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 377
    .line 378
    invoke-static {v6}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->keepRefused(Ljava/io/File;)Z

    .line 379
    .line 380
    .line 381
    move-result v10
    :try_end_17d
    .catch Ljava/lang/Exception; {:try_start_c4 .. :try_end_17d} :catch_88
    .catchall {:try_start_c4 .. :try_end_17d} :catchall_3d

    .line 382
    if-eqz v10, :cond_19b

    .line 383
    .line 384
    iput-boolean v9, v12, Lcom/xuannguyen/cmtoppo/MainViewModel;->operationGuarded:Z

    .line 385
    .line 386
    invoke-virtual {v12, v9}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setOperationBusy(Z)V

    .line 387
    .line 388
    .line 389
    iput-object v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$0:Ljava/lang/Object;

    .line 390
    .line 391
    iput-object v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$1:Ljava/io/Serializable;

    .line 392
    .line 393
    iput-object v7, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$2:Ljava/lang/Object;

    .line 394
    .line 395
    iput-boolean v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->Z$0:Z

    .line 396
    .line 397
    const/4 v0, 0x6

    .line 398
    iput-byte v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->label:B

    .line 399
    .line 400
    invoke-virtual {v12, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->refreshUiDiskSnapshot(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object v0

    .line 404
    if-ne v0, v3, :cond_197

    .line 405
    .line 406
    goto/16 :goto_390

    .line 407
    .line 408
    :cond_197
    :goto_197
    invoke-virtual {v12, v8}, Lcom/xuannguyen/cmtoppo/MainViewModel;->syncOperationKeepAlive(Z)V

    .line 409
    .line 410
    .line 411
    return-object v7

    .line 412
    :cond_19b
    :try_start_19b
    sget-object v10, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 413
    .line 414
    sget-object v10, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 415
    .line 416
    new-instance v11, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$12;

    .line 417
    .line 418
    invoke-direct {v11, v12, v6, v14, v4}, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$12;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lkotlin/coroutines/Continuation;B)V

    .line 419
    .line 420
    .line 421
    iput-object v2, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$0:Ljava/lang/Object;

    .line 422
    .line 423
    iput-object v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$1:Ljava/io/Serializable;

    .line 424
    .line 425
    iput-object v12, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$2:Ljava/lang/Object;

    .line 426
    .line 427
    iput-boolean v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->Z$0:Z

    .line 428
    .line 429
    const/4 v0, 0x7

    .line 430
    iput-byte v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->label:B

    .line 431
    .line 432
    invoke-static {v10, v11, v1}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 433
    .line 434
    .line 435
    move-result-object v0

    .line 436
    if-ne v0, v3, :cond_1b7

    .line 437
    .line 438
    goto/16 :goto_390

    .line 439
    .line 440
    :cond_1b7
    move-object v4, v12

    .line 441
    :goto_1b8
    check-cast v0, Ljava/lang/Boolean;

    .line 442
    .line 443
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 444
    .line 445
    .line 446
    iget-object v4, v4, Lcom/xuannguyen/cmtoppo/MainViewModel;->packageReady$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 447
    .line 448
    invoke-virtual {v4, v0}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V

    .line 449
    .line 450
    .line 451
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getPreservationReviewPending()Z

    .line 452
    .line 453
    .line 454
    move-result v0

    .line 455
    if-nez v0, :cond_1de

    .line 456
    .line 457
    new-array v0, v9, [Ljava/lang/Object;

    .line 458
    .line 459
    const v4, 0x7f0b0671

    .line 460
    .line 461
    .line 462
    invoke-static {v4, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 463
    .line 464
    .line 465
    move-result-object v0

    .line 466
    invoke-virtual {v12, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setStatus(Lcom/xuannguyen/cmtoppo/UiText;)V

    .line 467
    .line 468
    .line 469
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getStatus()Lcom/xuannguyen/cmtoppo/UiText;

    .line 470
    .line 471
    .line 472
    move-result-object v0

    .line 473
    invoke-virtual {v12, v0, v9}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Lcom/xuannguyen/cmtoppo/UiText;Z)V

    .line 474
    .line 475
    .line 476
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->runChecks()V
    :try_end_1de
    .catch Ljava/lang/Exception; {:try_start_19b .. :try_end_1de} :catch_88
    .catchall {:try_start_19b .. :try_end_1de} :catchall_3d

    .line 477
    .line 478
    .line 479
    :cond_1de
    iput-boolean v9, v12, Lcom/xuannguyen/cmtoppo/MainViewModel;->operationGuarded:Z

    .line 480
    .line 481
    invoke-virtual {v12, v9}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setOperationBusy(Z)V

    .line 482
    .line 483
    .line 484
    iput-object v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$0:Ljava/lang/Object;

    .line 485
    .line 486
    iput-object v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$1:Ljava/io/Serializable;

    .line 487
    .line 488
    iput-object v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$2:Ljava/lang/Object;

    .line 489
    .line 490
    const/16 v0, 0x8

    .line 491
    .line 492
    iput-byte v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->label:B

    .line 493
    .line 494
    invoke-virtual {v12, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->refreshUiDiskSnapshot(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 495
    .line 496
    .line 497
    move-result-object v0

    .line 498
    if-ne v0, v3, :cond_1f5

    .line 499
    .line 500
    goto/16 :goto_390

    .line 501
    .line 502
    :cond_1f5
    :goto_1f5
    invoke-virtual {v12, v8}, Lcom/xuannguyen/cmtoppo/MainViewModel;->syncOperationKeepAlive(Z)V

    .line 503
    .line 504
    .line 505
    return-object v7

    .line 506
    :cond_1f9
    :try_start_1f9
    new-array v0, v9, [Ljava/lang/Object;

    .line 507
    .line 508
    const v4, 0x7f0b0153

    .line 509
    .line 510
    .line 511
    invoke-static {v4, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->failText(I[Ljava/lang/Object;)V

    .line 512
    .line 513
    .line 514
    throw v14
    :try_end_202
    .catch Ljava/lang/Exception; {:try_start_1f9 .. :try_end_202} :catch_88
    .catchall {:try_start_1f9 .. :try_end_202} :catchall_3d

    .line 515
    :goto_202
    :try_start_202
    instance-of v0, v4, Ljava/util/concurrent/CancellationException;

    .line 516
    .line 517
    if-nez v0, :cond_378

    .line 518
    .line 519
    iget-boolean v0, v12, Lcom/xuannguyen/cmtoppo/MainViewModel;->ue:Z
    :try_end_208
    .catchall {:try_start_202 .. :try_end_208} :catchall_3d

    .line 520
    .line 521
    const-string v6, "PREPARE"

    .line 522
    .line 523
    const-string v10, ""

    .line 524
    .line 525
    if-eqz v0, :cond_27d

    .line 526
    .line 527
    :try_start_20e
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 528
    .line 529
    .line 530
    move-result-object v0

    .line 531
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    .line 532
    .line 533
    .line 534
    move-result v0

    .line 535
    if-nez v0, :cond_222

    .line 536
    .line 537
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 538
    .line 539
    .line 540
    move-result-object v0

    .line 541
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSuperSync()Z

    .line 542
    .line 543
    .line 544
    move-result v0

    .line 545
    if-eqz v0, :cond_27d

    .line 546
    .line 547
    :cond_222
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getWipeData()Z

    .line 548
    .line 549
    .line 550
    move-result v0

    .line 551
    if-nez v0, :cond_27d

    .line 552
    .line 553
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/UiTextKt;->userText(Ljava/lang/Throwable;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 554
    .line 555
    .line 556
    move-result-object v0

    .line 557
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/UiText;->raw:Ljava/lang/String;

    .line 558
    .line 559
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 560
    .line 561
    .line 562
    move-result v11

    .line 563
    if-eqz v11, :cond_23b

    .line 564
    .line 565
    invoke-virtual {v4}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    move-result-object v0

    .line 569
    if-nez v0, :cond_23b

    .line 570
    .line 571
    move-object v0, v10

    .line 572
    :cond_23b
    invoke-static {v0}, Landroidx/tracing/Trace;->keepRefusalFromFailure(Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/KeepGate$Result$Hidden;

    .line 573
    .line 574
    .line 575
    move-result-object v0

    .line 576
    if-eqz v0, :cond_27d

    .line 577
    .line 578
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getJob()Ljava/io/File;

    .line 579
    .line 580
    .line 581
    move-result-object v11

    .line 582
    if-eqz v11, :cond_27d

    .line 583
    .line 584
    iput-object v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$0:Ljava/lang/Object;

    .line 585
    .line 586
    iput-object v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$1:Ljava/io/Serializable;

    .line 587
    .line 588
    iput-object v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$2:Ljava/lang/Object;

    .line 589
    .line 590
    iput-object v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$3:Lkotlin/Unit;

    .line 591
    .line 592
    iput v9, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->I$0:I

    .line 593
    .line 594
    const/16 v2, 0x9

    .line 595
    .line 596
    iput-byte v2, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->label:B

    .line 597
    .line 598
    invoke-virtual {v12, v11, v0, v6, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->refuseKeep(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/KeepGate$Result$Hidden;Ljava/lang/String;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 599
    .line 600
    .line 601
    move-result-object v0
    :try_end_259
    .catchall {:try_start_20e .. :try_end_259} :catchall_3d

    .line 602
    if-ne v0, v3, :cond_25d

    .line 603
    .line 604
    goto/16 :goto_390

    .line 605
    .line 606
    :cond_25d
    move v0, v9

    .line 607
    :goto_25e
    iput-boolean v9, v12, Lcom/xuannguyen/cmtoppo/MainViewModel;->operationGuarded:Z

    .line 608
    .line 609
    invoke-virtual {v12, v9}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setOperationBusy(Z)V

    .line 610
    .line 611
    .line 612
    iput-object v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$0:Ljava/lang/Object;

    .line 613
    .line 614
    iput-object v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$1:Ljava/io/Serializable;

    .line 615
    .line 616
    iput-object v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$2:Ljava/lang/Object;

    .line 617
    .line 618
    iput-object v7, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$3:Lkotlin/Unit;

    .line 619
    .line 620
    iput v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->I$0:I

    .line 621
    .line 622
    const/16 v0, 0xa

    .line 623
    .line 624
    iput-byte v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->label:B

    .line 625
    .line 626
    invoke-virtual {v12, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->refreshUiDiskSnapshot(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 627
    .line 628
    .line 629
    move-result-object v0

    .line 630
    if-ne v0, v3, :cond_279

    .line 631
    .line 632
    goto/16 :goto_390

    .line 633
    .line 634
    :cond_279
    :goto_279
    invoke-virtual {v12, v8}, Lcom/xuannguyen/cmtoppo/MainViewModel;->syncOperationKeepAlive(Z)V

    .line 635
    .line 636
    .line 637
    return-object v7

    .line 638
    :cond_27d
    :try_start_27d
    invoke-virtual {v4}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 639
    .line 640
    .line 641
    move-result-object v0

    .line 642
    if-nez v0, :cond_284

    .line 643
    .line 644
    goto :goto_285

    .line 645
    :cond_284
    move-object v10, v0

    .line 646
    :goto_285
    const-string v0, "SIM_RECIPE_UNSUPPORTED"

    .line 647
    .line 648
    invoke-static {v10, v0, v9}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 649
    .line 650
    .line 651
    move-result v0

    .line 652
    if-eqz v0, :cond_2a7

    .line 653
    .line 654
    new-array v0, v9, [Ljava/lang/Object;

    .line 655
    .line 656
    const v10, 0x7f0b0652

    .line 657
    .line 658
    .line 659
    invoke-static {v10, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 660
    .line 661
    .line 662
    move-result-object v15

    .line 663
    invoke-static {v4}, Lkotlin/TuplesKt;->stackTraceToString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 664
    .line 665
    .line 666
    move-result-object v18

    .line 667
    const/16 v19, 0x0

    .line 668
    .line 669
    const/16 v20, 0xb

    .line 670
    .line 671
    const/16 v16, 0x0

    .line 672
    .line 673
    const/16 v17, 0x0

    .line 674
    .line 675
    invoke-static/range {v15 .. v20}, Lcom/xuannguyen/cmtoppo/UiText;->copy$default(Lcom/xuannguyen/cmtoppo/UiText;ILjava/util/List;Ljava/lang/String;Ljava/util/Map;I)Lcom/xuannguyen/cmtoppo/UiText;

    .line 676
    .line 677
    .line 678
    move-result-object v0

    .line 679
    goto :goto_2ab

    .line 680
    :cond_2a7
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/UiTextKt;->userText(Ljava/lang/Throwable;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 681
    .line 682
    .line 683
    move-result-object v0

    .line 684
    :goto_2ab
    invoke-virtual {v12, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setError(Lcom/xuannguyen/cmtoppo/UiText;)V

    .line 685
    .line 686
    .line 687
    invoke-virtual {v12, v9}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setRootProbed(Z)V

    .line 688
    .line 689
    .line 690
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getJob()Ljava/io/File;

    .line 691
    .line 692
    .line 693
    move-result-object v0

    .line 694
    if-eqz v0, :cond_2c6

    .line 695
    .line 696
    invoke-virtual {v12, v4}, Lcom/xuannguyen/cmtoppo/MainViewModel;->failureRaw(Ljava/lang/Exception;)Ljava/lang/String;

    .line 697
    .line 698
    .line 699
    move-result-object v10

    .line 700
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/UiTextKt;->userText(Ljava/lang/Throwable;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 701
    .line 702
    .line 703
    move-result-object v11

    .line 704
    invoke-virtual {v11}, Lcom/xuannguyen/cmtoppo/UiText;->getKind()Lcom/xuannguyen/cmtoppo/ErrorKind;

    .line 705
    .line 706
    .line 707
    move-result-object v11

    .line 708
    invoke-virtual {v12, v0, v6, v10, v11}, Lcom/xuannguyen/cmtoppo/MainViewModel;->refused(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/ErrorKind;)V
    :try_end_2c6
    .catchall {:try_start_27d .. :try_end_2c6} :catchall_3d

    .line 709
    .line 710
    .line 711
    :cond_2c6
    :try_start_2c6
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/UiTextKt;->userText(Ljava/lang/Throwable;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 712
    .line 713
    .line 714
    move-result-object v0

    .line 715
    iget-object v13, v0, Lcom/xuannguyen/cmtoppo/UiText;->raw:Ljava/lang/String;

    .line 716
    .line 717
    iput-object v2, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$0:Ljava/lang/Object;

    .line 718
    .line 719
    iput-object v4, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$1:Ljava/io/Serializable;

    .line 720
    .line 721
    iput-object v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$2:Ljava/lang/Object;

    .line 722
    .line 723
    iput v9, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->I$0:I

    .line 724
    .line 725
    const/16 v0, 0xb

    .line 726
    .line 727
    iput-byte v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->label:B

    .line 728
    .line 729
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getJob()Ljava/io/File;

    .line 730
    .line 731
    .line 732
    move-result-object v11

    .line 733
    if-nez v11, :cond_2df

    .line 734
    .line 735
    goto :goto_2f2

    .line 736
    :cond_2df
    sget-object v0, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 737
    .line 738
    sget-object v0, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 739
    .line 740
    new-instance v10, Landroidx/compose/foundation/MutatorMutex$mutate$2;

    .line 741
    .line 742
    const/4 v15, 0x4

    .line 743
    invoke-direct/range {v10 .. v15}, Landroidx/compose/foundation/MutatorMutex$mutate$2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 744
    .line 745
    .line 746
    invoke-static {v0, v10, v1}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 747
    .line 748
    .line 749
    move-result-object v0

    .line 750
    sget-object v2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;
    :try_end_2ef
    .catchall {:try_start_2c6 .. :try_end_2ef} :catchall_2fc

    .line 751
    .line 752
    if-ne v0, v2, :cond_2f2

    .line 753
    .line 754
    goto :goto_2f3

    .line 755
    :cond_2f2
    :goto_2f2
    move-object v0, v7

    .line 756
    :goto_2f3
    if-ne v0, v3, :cond_2f7

    .line 757
    .line 758
    goto/16 :goto_390

    .line 759
    .line 760
    :cond_2f7
    move-object v2, v4

    .line 761
    :goto_2f8
    move-object v0, v7

    .line 762
    goto :goto_302

    .line 763
    :goto_2fa
    move-object v2, v4

    .line 764
    goto :goto_2fe

    .line 765
    :catchall_2fc
    move-exception v0

    .line 766
    goto :goto_2fa

    .line 767
    :goto_2fe
    :try_start_2fe
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 768
    .line 769
    .line 770
    move-result-object v0

    .line 771
    :goto_302
    invoke-static {v0}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 772
    .line 773
    .line 774
    move-result-object v0
    :try_end_306
    .catchall {:try_start_2fe .. :try_end_306} :catchall_3d

    .line 775
    if-eqz v0, :cond_329

    .line 776
    .line 777
    :try_start_308
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 778
    .line 779
    .line 780
    move-result-object v0

    .line 781
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 782
    .line 783
    .line 784
    move-result-object v0

    .line 785
    new-instance v4, Ljava/lang/StringBuilder;

    .line 786
    .line 787
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 788
    .line 789
    .line 790
    const-string v6, "CMT_DIAGNOSTIC_UNOBSERVED "

    .line 791
    .line 792
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 793
    .line 794
    .line 795
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 796
    .line 797
    .line 798
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 799
    .line 800
    .line 801
    move-result-object v0

    .line 802
    invoke-virtual {v12, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V
    :try_end_324
    .catchall {:try_start_308 .. :try_end_324} :catchall_325

    .line 803
    .line 804
    .line 805
    goto :goto_329

    .line 806
    :catchall_325
    move-exception v0

    .line 807
    :try_start_326
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 808
    .line 809
    .line 810
    :cond_329
    :goto_329
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/UiTextKt;->userText(Ljava/lang/Throwable;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 811
    .line 812
    .line 813
    move-result-object v0

    .line 814
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/UiText;->raw:Ljava/lang/String;

    .line 815
    .line 816
    const-string v2, "CMT_ERROR=ART_RESTORE_WAIT"

    .line 817
    .line 818
    invoke-static {v0, v2, v9}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 819
    .line 820
    .line 821
    move-result v0

    .line 822
    if-eqz v0, :cond_360

    .line 823
    .line 824
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getJob()Ljava/io/File;

    .line 825
    .line 826
    .line 827
    move-result-object v0

    .line 828
    if-eqz v0, :cond_360

    .line 829
    .line 830
    sget-object v2, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 831
    .line 832
    sget-object v2, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 833
    .line 834
    new-instance v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$10$1;

    .line 835
    .line 836
    invoke-direct {v4, v12, v0, v14, v9}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$10$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lkotlin/coroutines/Continuation;B)V

    .line 837
    .line 838
    .line 839
    iput-object v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$0:Ljava/lang/Object;

    .line 840
    .line 841
    iput-object v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$1:Ljava/io/Serializable;

    .line 842
    .line 843
    iput-object v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$2:Ljava/lang/Object;

    .line 844
    .line 845
    iput v9, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->I$0:I

    .line 846
    .line 847
    const/16 v0, 0xc

    .line 848
    .line 849
    iput-byte v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->label:B

    .line 850
    .line 851
    invoke-static {v2, v4, v1}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 852
    .line 853
    .line 854
    move-result-object v0

    .line 855
    if-ne v0, v3, :cond_359

    .line 856
    .line 857
    goto :goto_390

    .line 858
    :cond_359
    :goto_359
    check-cast v0, Lkotlin/Result;

    .line 859
    .line 860
    iget-object v0, v0, Lkotlin/Result;->value:Ljava/lang/Object;

    .line 861
    .line 862
    invoke-static {v0}, Lkotlin/Result;->box-impl(Ljava/lang/Object;)Lkotlin/Result;
    :try_end_360
    .catchall {:try_start_326 .. :try_end_360} :catchall_3d

    .line 863
    .line 864
    .line 865
    :cond_360
    iput-boolean v9, v12, Lcom/xuannguyen/cmtoppo/MainViewModel;->operationGuarded:Z

    .line 866
    .line 867
    invoke-virtual {v12, v9}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setOperationBusy(Z)V

    .line 868
    .line 869
    .line 870
    iput-object v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$0:Ljava/lang/Object;

    .line 871
    .line 872
    iput-object v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$1:Ljava/io/Serializable;

    .line 873
    .line 874
    iput-object v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$2:Ljava/lang/Object;

    .line 875
    .line 876
    iput-byte v5, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->label:B

    .line 877
    .line 878
    invoke-virtual {v12, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->refreshUiDiskSnapshot(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 879
    .line 880
    .line 881
    move-result-object v0

    .line 882
    if-ne v0, v3, :cond_374

    .line 883
    .line 884
    goto :goto_390

    .line 885
    :cond_374
    :goto_374
    invoke-virtual {v12, v8}, Lcom/xuannguyen/cmtoppo/MainViewModel;->syncOperationKeepAlive(Z)V

    .line 886
    .line 887
    .line 888
    return-object v7

    .line 889
    :cond_378
    :try_start_378
    throw v4
    :try_end_379
    .catchall {:try_start_378 .. :try_end_379} :catchall_3d

    .line 890
    :goto_379
    iput-boolean v9, v12, Lcom/xuannguyen/cmtoppo/MainViewModel;->operationGuarded:Z

    .line 891
    .line 892
    invoke-virtual {v12, v9}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setOperationBusy(Z)V

    .line 893
    .line 894
    .line 895
    iput-object v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$0:Ljava/lang/Object;

    .line 896
    .line 897
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$1:Ljava/io/Serializable;

    .line 898
    .line 899
    iput-object v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$2:Ljava/lang/Object;

    .line 900
    .line 901
    iput-object v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->L$3:Lkotlin/Unit;

    .line 902
    .line 903
    const/16 v2, 0xe

    .line 904
    .line 905
    iput-byte v2, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3;->label:B

    .line 906
    .line 907
    invoke-virtual {v12, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->refreshUiDiskSnapshot(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 908
    .line 909
    .line 910
    move-result-object v1

    .line 911
    if-ne v1, v3, :cond_391

    .line 912
    .line 913
    :goto_390
    return-object v3

    .line 914
    :cond_391
    :goto_391
    invoke-virtual {v12, v8}, Lcom/xuannguyen/cmtoppo/MainViewModel;->syncOperationKeepAlive(Z)V

    .line 915
    .line 916
    .line 917
    throw v0

    .line 918
    nop

    .line 919
    :pswitch_data_396
    .packed-switch 0x0
        :pswitch_c1
        :pswitch_bd
        :pswitch_b9
        :pswitch_b0
        :pswitch_a5
        :pswitch_9a
        :pswitch_8c
        :pswitch_78
        :pswitch_73
        :pswitch_60
        :pswitch_51
        :pswitch_40
        :pswitch_2e
        :pswitch_29
        :pswitch_20
    .end packed-switch
.end method

###### Class com.xuannguyen.cmtoppo.MainViewModel$probeRoot$3.AnonymousClass3 (com.xuannguyen.cmtoppo.MainViewModel$probeRoot$3$3)
.class public final Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic $j:Ljava/io/File;

.field public I$0:I

.field public J$0:J

.field public synthetic L$0:Ljava/lang/Object;

.field public L$1:Ljava/lang/Object;

.field public L$3:Lcom/xuannguyen/cmtoppo/core/RomProfile;

.field public L$4:Lcom/xuannguyen/cmtoppo/core/JobStore;

.field public L$6:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$PreservationPlanNotice;

.field public label:B

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lkotlin/coroutines/Continuation;)V
    .registers 4

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->$j:Ljava/io/File;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .registers 5

    .line 1
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->$j:Ljava/io/File;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$0:Ljava/lang/Object;

    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 34

    .line 1
    move-object/from16 v4, p0

    .line 2
    .line 3
    iget-object v0, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$0:Ljava/lang/Object;

    .line 4
    .line 5
    move-object v6, v0

    .line 6
    check-cast v6, Lkotlinx/coroutines/CoroutineScope;

    .line 7
    .line 8
    sget-object v7, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 9
    .line 10
    iget-byte v0, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->label:B

    .line 11
    .line 12
    const-string v10, ""

    .line 13
    .line 14
    const-string v11, "rollback"

    .line 15
    .line 16
    const-string v12, "profile.sha"

    .line 17
    .line 18
    const/4 v14, 0x1

    .line 19
    iget-object v15, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->$j:Ljava/io/File;

    .line 20
    .line 21
    iget-object v1, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    packed-switch v0, :pswitch_data_5f2

    .line 25
    .line 26
    .line 27
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    return-object v0

    .line 34
    :pswitch_21
    iget-object v0, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$4:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 35
    .line 36
    iget-object v2, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$3:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 37
    .line 38
    iget-object v3, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$1:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 41
    .line 42
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    move-object v14, v2

    .line 46
    move-object v2, v1

    .line 47
    move-object v1, v14

    .line 48
    move-object v14, v15

    .line 49
    goto/16 :goto_5cb

    .line 50
    .line 51
    :pswitch_32
    iget-wide v5, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->J$0:J

    .line 52
    .line 53
    iget v0, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->I$0:I

    .line 54
    .line 55
    iget-object v3, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$4:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 56
    .line 57
    iget-object v8, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$3:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 58
    .line 59
    iget-object v9, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$1:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v9, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 62
    .line 63
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    move-object v2, v3

    .line 67
    move v3, v0

    .line 68
    move-object v0, v2

    .line 69
    move-object v2, v1

    .line 70
    move-object v1, v8

    .line 71
    move-object v14, v15

    .line 72
    goto/16 :goto_573

    .line 73
    .line 74
    :pswitch_49
    iget-wide v5, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->J$0:J

    .line 75
    .line 76
    iget v0, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->I$0:I

    .line 77
    .line 78
    iget-object v3, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$4:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 79
    .line 80
    iget-object v8, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$3:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 81
    .line 82
    iget-object v12, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$1:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v12, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 85
    .line 86
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    move-object v2, v1

    .line 90
    move-object/from16 v21, v10

    .line 91
    .line 92
    move-object v14, v15

    .line 93
    goto/16 :goto_4bd

    .line 94
    .line 95
    :pswitch_5e
    move-object/from16 v21, v10

    .line 96
    .line 97
    iget-wide v9, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->J$0:J

    .line 98
    .line 99
    iget v0, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->I$0:I

    .line 100
    .line 101
    iget-object v3, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$4:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 102
    .line 103
    iget-object v5, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$3:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 104
    .line 105
    iget-object v8, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$1:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v8, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 108
    .line 109
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    move-object v2, v1

    .line 113
    move-object v12, v8

    .line 114
    move-wide v8, v9

    .line 115
    move-object v14, v15

    .line 116
    goto/16 :goto_468

    .line 117
    .line 118
    :pswitch_75
    move-object/from16 v21, v10

    .line 119
    .line 120
    iget-wide v8, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->J$0:J

    .line 121
    .line 122
    iget v3, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->I$0:I

    .line 123
    .line 124
    iget-object v0, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$6:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$PreservationPlanNotice;

    .line 125
    .line 126
    iget-object v5, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$4:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 127
    .line 128
    iget-object v10, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$3:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 129
    .line 130
    iget-object v12, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$1:Ljava/lang/Object;

    .line 131
    .line 132
    check-cast v12, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 133
    .line 134
    :try_start_85
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_88
    .catch Ljava/lang/Exception; {:try_start_85 .. :try_end_88} :catch_8c

    .line 135
    .line 136
    .line 137
    move-object v2, v1

    .line 138
    move-object v14, v15

    .line 139
    goto/16 :goto_3ea

    .line 140
    .line 141
    :catch_8c
    move-exception v0

    .line 142
    move-object v2, v1

    .line 143
    move-object v14, v15

    .line 144
    goto/16 :goto_427

    .line 145
    .line 146
    :pswitch_91
    move-object/from16 v21, v10

    .line 147
    .line 148
    iget-object v0, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$3:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 149
    .line 150
    iget-object v3, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$1:Ljava/lang/Object;

    .line 151
    .line 152
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 153
    .line 154
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    move-object v9, v1

    .line 158
    move-object v8, v2

    .line 159
    goto/16 :goto_314

    .line 160
    .line 161
    :pswitch_a0
    move-object/from16 v21, v10

    .line 162
    .line 163
    iget-object v0, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$1:Ljava/lang/Object;

    .line 164
    .line 165
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 166
    .line 167
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    move-object v9, v1

    .line 171
    move-object v8, v2

    .line 172
    move-object/from16 v1, p1

    .line 173
    .line 174
    :cond_ad
    move-object v3, v0

    .line 175
    goto/16 :goto_245

    .line 176
    .line 177
    :pswitch_b0
    move-object/from16 v21, v10

    .line 178
    .line 179
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    move-object/from16 v0, p1

    .line 183
    .line 184
    move-object v9, v1

    .line 185
    move-object v8, v2

    .line 186
    goto/16 :goto_232

    .line 187
    .line 188
    :pswitch_bb
    move-object/from16 v21, v10

    .line 189
    .line 190
    iget-object v0, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$1:Ljava/lang/Object;

    .line 191
    .line 192
    check-cast v0, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 193
    .line 194
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    move-object v3, v0

    .line 198
    move-object/from16 v0, p1

    .line 199
    .line 200
    goto/16 :goto_213

    .line 201
    .line 202
    :pswitch_c9
    move-object/from16 v21, v10

    .line 203
    .line 204
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    move-object/from16 v0, p1

    .line 208
    .line 209
    goto/16 :goto_1fc

    .line 210
    .line 211
    :pswitch_d2
    move-object/from16 v21, v10

    .line 212
    .line 213
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    goto/16 :goto_201

    .line 217
    .line 218
    :pswitch_d9
    move-object/from16 v21, v10

    .line 219
    .line 220
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    iget v3, v1, Lcom/xuannguyen/cmtoppo/MainViewModel;->bootCount:I

    .line 228
    .line 229
    iget-object v5, v1, Lcom/xuannguyen/cmtoppo/MainViewModel;->reversibleFlowSession:Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession;

    .line 230
    .line 231
    invoke-virtual {v5}, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession;->getUi()Lcom/xuannguyen/cmtoppo/core/ReversibleFlowUi;

    .line 232
    .line 233
    .line 234
    move-result-object v9

    .line 235
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getLocalPreparation()Z

    .line 242
    .line 243
    .line 244
    move-result v10

    .line 245
    if-nez v10, :cond_102

    .line 246
    .line 247
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoCnCamera()Z

    .line 248
    .line 249
    .line 250
    move-result v0

    .line 251
    if-eqz v0, :cond_1b6

    .line 252
    .line 253
    iget-object v0, v9, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowUi;->cnCameraMode:Lcom/xuannguyen/cmtoppo/core/CnCameraMode;

    .line 254
    .line 255
    sget-object v9, Lcom/xuannguyen/cmtoppo/core/CnCameraMode;->Rollback:Lcom/xuannguyen/cmtoppo/core/CnCameraMode;

    .line 256
    .line 257
    if-ne v0, v9, :cond_1b6

    .line 258
    .line 259
    :cond_102
    :try_start_102
    new-instance v0, Ljava/io/File;

    .line 260
    .line 261
    invoke-direct {v0, v15, v12}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    .line 265
    .line 266
    .line 267
    move-result v9

    .line 268
    if-eqz v9, :cond_10e

    .line 269
    .line 270
    goto :goto_10f

    .line 271
    :cond_10e
    move-object v0, v2

    .line 272
    :goto_10f
    if-eqz v0, :cond_122

    .line 273
    .line 274
    sget-object v9, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 275
    .line 276
    invoke-static {v0, v9}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v0
    :try_end_11f
    .catchall {:try_start_102 .. :try_end_11f} :catchall_120

    .line 288
    goto :goto_128

    .line 289
    :catchall_120
    move-exception v0

    .line 290
    goto :goto_124

    .line 291
    :cond_122
    move-object v0, v2

    .line 292
    goto :goto_128

    .line 293
    :goto_124
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    :goto_128
    instance-of v9, v0, Lkotlin/Result$Failure;

    .line 298
    .line 299
    if-eqz v9, :cond_12d

    .line 300
    .line 301
    move-object v0, v2

    .line 302
    :cond_12d
    check-cast v0, Ljava/lang/String;

    .line 303
    .line 304
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 305
    .line 306
    .line 307
    move-result-object v9

    .line 308
    if-eqz v0, :cond_146

    .line 309
    .line 310
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 311
    .line 312
    .line 313
    move-result v10

    .line 314
    if-eqz v10, :cond_13c

    .line 315
    .line 316
    goto :goto_146

    .line 317
    :cond_13c
    iget-object v10, v9, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 318
    .line 319
    invoke-static {v10, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result v10

    .line 323
    if-eqz v10, :cond_145

    .line 324
    .line 325
    goto :goto_146

    .line 326
    :cond_145
    move-object v9, v2

    .line 327
    :cond_146
    :goto_146
    if-nez v9, :cond_197

    .line 328
    .line 329
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getAvailableProfiles()Ljava/util/List;

    .line 330
    .line 331
    .line 332
    move-result-object v9

    .line 333
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 334
    .line 335
    .line 336
    move-result-object v9

    .line 337
    :cond_150
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 338
    .line 339
    .line 340
    move-result v10

    .line 341
    if-eqz v10, :cond_16a

    .line 342
    .line 343
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    move-result-object v10

    .line 347
    move-object v13, v10

    .line 348
    check-cast v13, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 349
    .line 350
    iget-object v8, v13, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 351
    .line 352
    invoke-static {v8, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 353
    .line 354
    .line 355
    move-result v8

    .line 356
    if-eqz v8, :cond_150

    .line 357
    .line 358
    iget-object v8, v13, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 359
    .line 360
    if-eqz v8, :cond_150

    .line 361
    .line 362
    goto :goto_16b

    .line 363
    :cond_16a
    move-object v10, v2

    .line 364
    :goto_16b
    move-object v9, v10

    .line 365
    check-cast v9, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 366
    .line 367
    if-nez v9, :cond_197

    .line 368
    .line 369
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getAvailableProfiles()Ljava/util/List;

    .line 370
    .line 371
    .line 372
    move-result-object v8

    .line 373
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 374
    .line 375
    .line 376
    move-result-object v8

    .line 377
    :cond_178
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 378
    .line 379
    .line 380
    move-result v9

    .line 381
    if-eqz v9, :cond_18e

    .line 382
    .line 383
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object v9

    .line 387
    move-object v10, v9

    .line 388
    check-cast v10, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 389
    .line 390
    iget-object v10, v10, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 391
    .line 392
    invoke-static {v10, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    move-result v10

    .line 396
    if-eqz v10, :cond_178

    .line 397
    .line 398
    goto :goto_18f

    .line 399
    :cond_18e
    move-object v9, v2

    .line 400
    :goto_18f
    check-cast v9, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 401
    .line 402
    if-nez v9, :cond_197

    .line 403
    .line 404
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 405
    .line 406
    .line 407
    move-result-object v9

    .line 408
    :cond_197
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel;->sessionStateStore:Lcom/xuannguyen/cmtoppo/core/SessionStateStore;

    .line 409
    .line 410
    invoke-virtual {v0, v9}, Lcom/xuannguyen/cmtoppo/core/SessionStateStore;->jobStore(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 411
    .line 412
    .line 413
    move-result-object v0

    .line 414
    invoke-virtual {v0, v15, v3}, Lcom/xuannguyen/cmtoppo/core/JobStore;->clearRetryableFailedAttempt(Ljava/io/File;I)Z

    .line 415
    .line 416
    .line 417
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getInfo()Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 418
    .line 419
    .line 420
    move-result-object v8

    .line 421
    invoke-virtual {v5, v15, v9, v8}, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession;->ensurePrePreparePinned(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;)V

    .line 422
    .line 423
    .line 424
    new-instance v5, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda8;

    .line 425
    .line 426
    const/16 v8, 0x10

    .line 427
    .line 428
    invoke-direct {v5, v8}, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda8;-><init>(B)V

    .line 429
    .line 430
    .line 431
    iput-object v1, v5, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda8;->f$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 432
    .line 433
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 434
    .line 435
    .line 436
    invoke-virtual {v0, v15, v3, v5}, Lcom/xuannguyen/cmtoppo/core/JobStore;->prepareDeviceSource(Ljava/io/File;ILkotlin/jvm/functions/Function1;)V

    .line 437
    .line 438
    .line 439
    :cond_1b6
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getAccess()Lcom/xuannguyen/cmtoppo/service/Access;

    .line 440
    .line 441
    .line 442
    move-result-object v0

    .line 443
    sget-object v3, Lcom/xuannguyen/cmtoppo/service/Access;->Active:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 444
    .line 445
    if-eq v0, v3, :cond_1c0

    .line 446
    .line 447
    goto/16 :goto_5ef

    .line 448
    .line 449
    :cond_1c0
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 450
    .line 451
    .line 452
    move-result-object v0

    .line 453
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getKeepLab()Z

    .line 454
    .line 455
    .line 456
    move-result v0

    .line 457
    if-eqz v0, :cond_201

    .line 458
    .line 459
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 460
    .line 461
    .line 462
    move-result-object v0

    .line 463
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    .line 464
    .line 465
    .line 466
    move-result v0

    .line 467
    if-nez v0, :cond_201

    .line 468
    .line 469
    iget-boolean v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel;->ue:Z

    .line 470
    .line 471
    if-eqz v0, :cond_1eb

    .line 472
    .line 473
    new-instance v0, Lcom/xuannguyen/cmtoppo/UiTextKt$$ExternalSyntheticLambda0;

    .line 474
    .line 475
    const/16 v3, 0xc

    .line 476
    .line 477
    invoke-direct {v0, v3}, Lcom/xuannguyen/cmtoppo/UiTextKt$$ExternalSyntheticLambda0;-><init>(B)V

    .line 478
    .line 479
    .line 480
    iput-object v6, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$0:Ljava/lang/Object;

    .line 481
    .line 482
    iput-byte v14, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->label:B

    .line 483
    .line 484
    invoke-virtual {v1, v0, v4}, Lcom/xuannguyen/cmtoppo/MainViewModel;->withWritableShellBridge(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 485
    .line 486
    .line 487
    move-result-object v0

    .line 488
    if-ne v0, v7, :cond_201

    .line 489
    .line 490
    goto/16 :goto_5ca

    .line 491
    .line 492
    :cond_1eb
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel;->broker:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 493
    .line 494
    iput-object v6, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$0:Ljava/lang/Object;

    .line 495
    .line 496
    const/4 v3, 0x2

    .line 497
    iput-byte v3, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->label:B

    .line 498
    .line 499
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->workerSeq:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 500
    .line 501
    invoke-virtual {v0, v2, v4}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->connect(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 502
    .line 503
    .line 504
    move-result-object v0

    .line 505
    if-ne v0, v7, :cond_1fc

    .line 506
    .line 507
    goto/16 :goto_5ca

    .line 508
    .line 509
    :cond_1fc
    :goto_1fc
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 510
    .line 511
    invoke-interface {v0}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->requireNoPendingStagedSessions()V

    .line 512
    .line 513
    .line 514
    :cond_201
    :goto_201
    iput-object v6, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$0:Ljava/lang/Object;

    .line 515
    .line 516
    iput-object v1, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$1:Ljava/lang/Object;

    .line 517
    .line 518
    const/4 v0, 0x3

    .line 519
    iput-byte v0, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->label:B

    .line 520
    .line 521
    const-string v0, "root"

    .line 522
    .line 523
    invoke-virtual {v1, v0, v4}, Lcom/xuannguyen/cmtoppo/MainViewModel;->bridge(Ljava/lang/String;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 524
    .line 525
    .line 526
    move-result-object v0

    .line 527
    if-ne v0, v7, :cond_212

    .line 528
    .line 529
    goto/16 :goto_5ca

    .line 530
    .line 531
    :cond_212
    move-object v3, v1

    .line 532
    :goto_213
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 533
    .line 534
    iput-object v6, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$0:Ljava/lang/Object;

    .line 535
    .line 536
    iput-object v2, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$1:Ljava/lang/Object;

    .line 537
    .line 538
    const/4 v5, 0x4

    .line 539
    iput-byte v5, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->label:B

    .line 540
    .line 541
    move-object/from16 v19, v2

    .line 542
    .line 543
    iget-object v2, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->$j:Ljava/io/File;

    .line 544
    .line 545
    move-object v5, v1

    .line 546
    move-object v1, v0

    .line 547
    move-object v0, v3

    .line 548
    const/4 v3, 0x0

    .line 549
    move-object v8, v5

    .line 550
    const/16 v5, 0xc

    .line 551
    .line 552
    move-object v9, v8

    .line 553
    move-object/from16 v8, v19

    .line 554
    .line 555
    invoke-static/range {v0 .. v5}, Lcom/xuannguyen/cmtoppo/MainViewModel;->ensureRoot$default(Lcom/xuannguyen/cmtoppo/MainViewModel;Lcom/xuannguyen/cmtoppo/core/IShellBridge;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lkotlin/coroutines/jvm/internal/ContinuationImpl;I)Ljava/lang/Object;

    .line 556
    .line 557
    .line 558
    move-result-object v0

    .line 559
    if-ne v0, v7, :cond_232

    .line 560
    .line 561
    goto/16 :goto_5ca

    .line 562
    .line 563
    :cond_232
    :goto_232
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 564
    .line 565
    iput-object v6, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$0:Ljava/lang/Object;

    .line 566
    .line 567
    iput-object v0, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$1:Ljava/lang/Object;

    .line 568
    .line 569
    const/4 v1, 0x5

    .line 570
    iput-byte v1, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->label:B

    .line 571
    .line 572
    const-string v1, "PREPARE"

    .line 573
    .line 574
    invoke-virtual {v9, v15, v1, v4}, Lcom/xuannguyen/cmtoppo/MainViewModel;->keepStillPossible(Ljava/io/File;Ljava/lang/String;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 575
    .line 576
    .line 577
    move-result-object v1

    .line 578
    if-ne v1, v7, :cond_ad

    .line 579
    .line 580
    goto/16 :goto_5ca

    .line 581
    .line 582
    :goto_245
    check-cast v1, Ljava/lang/Boolean;

    .line 583
    .line 584
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 585
    .line 586
    .line 587
    move-result v0

    .line 588
    if-nez v0, :cond_24f

    .line 589
    .line 590
    goto/16 :goto_5ef

    .line 591
    .line 592
    :cond_24f
    :try_start_24f
    new-instance v2, Ljava/io/File;

    .line 593
    .line 594
    invoke-direct {v2, v15, v12}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 595
    .line 596
    .line 597
    invoke-virtual {v2}, Ljava/io/File;->isFile()Z

    .line 598
    .line 599
    .line 600
    move-result v0

    .line 601
    if-eqz v0, :cond_25b

    .line 602
    .line 603
    goto :goto_25c

    .line 604
    :cond_25b
    move-object v2, v8

    .line 605
    :goto_25c
    if-eqz v2, :cond_26f

    .line 606
    .line 607
    sget-object v0, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 608
    .line 609
    invoke-static {v2, v0}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 610
    .line 611
    .line 612
    move-result-object v0

    .line 613
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 614
    .line 615
    .line 616
    move-result-object v0

    .line 617
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 618
    .line 619
    .line 620
    move-result-object v2
    :try_end_26c
    .catchall {:try_start_24f .. :try_end_26c} :catchall_26d

    .line 621
    goto :goto_276

    .line 622
    :catchall_26d
    move-exception v0

    .line 623
    goto :goto_271

    .line 624
    :cond_26f
    move-object v2, v8

    .line 625
    goto :goto_276

    .line 626
    :goto_271
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 627
    .line 628
    .line 629
    move-result-object v0

    .line 630
    move-object v2, v0

    .line 631
    :goto_276
    instance-of v0, v2, Lkotlin/Result$Failure;

    .line 632
    .line 633
    if-eqz v0, :cond_27b

    .line 634
    .line 635
    move-object v2, v8

    .line 636
    :cond_27b
    check-cast v2, Ljava/lang/String;

    .line 637
    .line 638
    invoke-virtual {v9}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 639
    .line 640
    .line 641
    move-result-object v0

    .line 642
    if-eqz v2, :cond_294

    .line 643
    .line 644
    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 645
    .line 646
    .line 647
    move-result v1

    .line 648
    if-eqz v1, :cond_28a

    .line 649
    .line 650
    goto :goto_294

    .line 651
    :cond_28a
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 652
    .line 653
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 654
    .line 655
    .line 656
    move-result v1

    .line 657
    if-eqz v1, :cond_293

    .line 658
    .line 659
    goto :goto_294

    .line 660
    :cond_293
    move-object v0, v8

    .line 661
    :cond_294
    :goto_294
    if-nez v0, :cond_2e9

    .line 662
    .line 663
    invoke-virtual {v9}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getAvailableProfiles()Ljava/util/List;

    .line 664
    .line 665
    .line 666
    move-result-object v0

    .line 667
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 668
    .line 669
    .line 670
    move-result-object v0

    .line 671
    :cond_29e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 672
    .line 673
    .line 674
    move-result v1

    .line 675
    if-eqz v1, :cond_2b8

    .line 676
    .line 677
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 678
    .line 679
    .line 680
    move-result-object v1

    .line 681
    move-object v5, v1

    .line 682
    check-cast v5, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 683
    .line 684
    iget-object v10, v5, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 685
    .line 686
    invoke-static {v10, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 687
    .line 688
    .line 689
    move-result v10

    .line 690
    if-eqz v10, :cond_29e

    .line 691
    .line 692
    iget-object v5, v5, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 693
    .line 694
    if-eqz v5, :cond_29e

    .line 695
    .line 696
    goto :goto_2b9

    .line 697
    :cond_2b8
    move-object v1, v8

    .line 698
    :goto_2b9
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 699
    .line 700
    if-nez v1, :cond_2e8

    .line 701
    .line 702
    invoke-virtual {v9}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getAvailableProfiles()Ljava/util/List;

    .line 703
    .line 704
    .line 705
    move-result-object v0

    .line 706
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 707
    .line 708
    .line 709
    move-result-object v0

    .line 710
    :cond_2c5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 711
    .line 712
    .line 713
    move-result v1

    .line 714
    if-eqz v1, :cond_2dc

    .line 715
    .line 716
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 717
    .line 718
    .line 719
    move-result-object v1

    .line 720
    move-object v5, v1

    .line 721
    check-cast v5, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 722
    .line 723
    iget-object v5, v5, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 724
    .line 725
    invoke-static {v5, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 726
    .line 727
    .line 728
    move-result v5

    .line 729
    if-eqz v5, :cond_2c5

    .line 730
    .line 731
    move-object v2, v1

    .line 732
    goto :goto_2dd

    .line 733
    :cond_2dc
    move-object v2, v8

    .line 734
    :goto_2dd
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 735
    .line 736
    if-nez v2, :cond_2e6

    .line 737
    .line 738
    invoke-virtual {v9}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 739
    .line 740
    .line 741
    move-result-object v0

    .line 742
    goto :goto_2e9

    .line 743
    :cond_2e6
    move-object v0, v2

    .line 744
    goto :goto_2e9

    .line 745
    :cond_2e8
    move-object v0, v1

    .line 746
    :cond_2e9
    :goto_2e9
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 747
    .line 748
    invoke-virtual {v9}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 749
    .line 750
    .line 751
    move-result-object v2

    .line 752
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 753
    .line 754
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 755
    .line 756
    .line 757
    move-result v1

    .line 758
    if-nez v1, :cond_314

    .line 759
    .line 760
    sget-object v1, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 761
    .line 762
    sget-object v1, Lkotlinx/coroutines/internal/MainDispatcherLoader;->dispatcher:Lkotlinx/coroutines/android/HandlerContext;

    .line 763
    .line 764
    iget-object v1, v1, Lkotlinx/coroutines/android/HandlerContext;->immediate:Lkotlinx/coroutines/android/HandlerContext;

    .line 765
    .line 766
    new-instance v2, Lcom/xuannguyen/cmtoppo/MainViewModel$refuseKeep$3;

    .line 767
    .line 768
    const/4 v5, 0x5

    .line 769
    invoke-direct {v2, v9, v0, v8, v5}, Lcom/xuannguyen/cmtoppo/MainViewModel$refuseKeep$3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 770
    .line 771
    .line 772
    iput-object v6, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$0:Ljava/lang/Object;

    .line 773
    .line 774
    iput-object v3, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$1:Ljava/lang/Object;

    .line 775
    .line 776
    iput-object v0, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$3:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 777
    .line 778
    const/4 v5, 0x6

    .line 779
    iput-byte v5, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->label:B

    .line 780
    .line 781
    invoke-static {v1, v2, v4}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 782
    .line 783
    .line 784
    move-result-object v1

    .line 785
    if-ne v1, v7, :cond_314

    .line 786
    .line 787
    goto/16 :goto_5ca

    .line 788
    .line 789
    :cond_314
    :goto_314
    move-object v1, v0

    .line 790
    move-object v12, v3

    .line 791
    iget-object v0, v9, Lcom/xuannguyen/cmtoppo/MainViewModel;->sessionStateStore:Lcom/xuannguyen/cmtoppo/core/SessionStateStore;

    .line 792
    .line 793
    invoke-virtual {v0, v1}, Lcom/xuannguyen/cmtoppo/core/SessionStateStore;->jobStore(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 794
    .line 795
    .line 796
    move-result-object v5

    .line 797
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    .line 798
    .line 799
    .line 800
    move-result v0

    .line 801
    if-eqz v0, :cond_5ef

    .line 802
    .line 803
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getLocalPreparation()Z

    .line 804
    .line 805
    .line 806
    move-result v0

    .line 807
    if-nez v0, :cond_341

    .line 808
    .line 809
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoCnCamera()Z

    .line 810
    .line 811
    .line 812
    move-result v0

    .line 813
    if-eqz v0, :cond_33f

    .line 814
    .line 815
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 816
    .line 817
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession;->BUILTIN_BOM_CAL_PLANS:Ljava/util/Map;

    .line 818
    .line 819
    invoke-static {v15}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->readCnCameraMode(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/CnCameraMode;

    .line 820
    .line 821
    .line 822
    move-result-object v0

    .line 823
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/CnCameraMode;->wire:Ljava/lang/String;

    .line 824
    .line 825
    invoke-virtual {v0, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 826
    .line 827
    .line 828
    move-result v0

    .line 829
    if-eqz v0, :cond_33f

    .line 830
    .line 831
    goto :goto_341

    .line 832
    :cond_33f
    const/4 v3, 0x0

    .line 833
    goto :goto_342

    .line 834
    :cond_341
    :goto_341
    move v3, v14

    .line 835
    :goto_342
    if-nez v3, :cond_357

    .line 836
    .line 837
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 838
    .line 839
    const/4 v2, 0x0

    .line 840
    invoke-virtual {v5, v15, v2}, Lcom/xuannguyen/cmtoppo/core/JobStore;->packageReady(Ljava/io/File;Z)Z

    .line 841
    .line 842
    .line 843
    move-result v0

    .line 844
    if-eqz v0, :cond_34e

    .line 845
    .line 846
    goto :goto_357

    .line 847
    :cond_34e
    const v0, 0x7f0b0192

    .line 848
    .line 849
    .line 850
    new-array v1, v2, [Ljava/lang/Object;

    .line 851
    .line 852
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->failText(I[Ljava/lang/Object;)V

    .line 853
    .line 854
    .line 855
    throw v8

    .line 856
    :cond_357
    :goto_357
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;

    .line 857
    .line 858
    const/16 v2, 0x15

    .line 859
    .line 860
    invoke-direct {v0, v2}, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;-><init>(B)V

    .line 861
    .line 862
    .line 863
    iput-object v9, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;->f$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 864
    .line 865
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 866
    .line 867
    .line 868
    invoke-virtual {v9, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->postMain(Lkotlin/jvm/functions/Function0;)V

    .line 869
    .line 870
    .line 871
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimUpgrade()Z

    .line 872
    .line 873
    .line 874
    move-result v0

    .line 875
    if-eqz v0, :cond_37b

    .line 876
    .line 877
    invoke-virtual {v15}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 878
    .line 879
    .line 880
    move-result-object v0

    .line 881
    const/4 v2, 0x0

    .line 882
    invoke-interface {v12, v0, v2}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->prepareSimEnvironment(Ljava/lang/String;Z)Ljava/lang/String;

    .line 883
    .line 884
    .line 885
    move-result-object v0

    .line 886
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 887
    .line 888
    .line 889
    invoke-virtual {v9, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V

    .line 890
    .line 891
    .line 892
    :cond_37b
    move-object/from16 v17, v15

    .line 893
    .line 894
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 895
    .line 896
    .line 897
    move-result-wide v14

    .line 898
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

    .line 899
    .line 900
    invoke-virtual/range {v17 .. v17}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 901
    .line 902
    .line 903
    move-result-object v0

    .line 904
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 905
    .line 906
    .line 907
    invoke-static {v1, v0}, Landroidx/core/os/BundleKt;->prepares(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;)Z

    .line 908
    .line 909
    .line 910
    move-result v0

    .line 911
    if-eqz v0, :cond_39a

    .line 912
    .line 913
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/KeepLabAcceptance;->required:Ljava/util/List;

    .line 914
    .line 915
    iget-object v0, v9, Lcom/xuannguyen/cmtoppo/MainViewModel;->app:Landroid/app/Application;

    .line 916
    .line 917
    move-object/from16 v10, v17

    .line 918
    .line 919
    invoke-static {v0, v10, v1}, Lcom/xuannguyen/cmtoppo/core/KeepLabAcceptance;->stageProbe(Landroid/content/Context;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;)V

    .line 920
    .line 921
    .line 922
    goto :goto_39c

    .line 923
    :cond_39a
    move-object/from16 v10, v17

    .line 924
    .line 925
    :goto_39c
    :try_start_39c
    invoke-virtual {v10}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 926
    .line 927
    .line 928
    move-result-object v0

    .line 929
    invoke-interface {v12, v0}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->plan(Ljava/lang/String;)Ljava/lang/String;

    .line 930
    .line 931
    .line 932
    move-result-object v0

    .line 933
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 934
    .line 935
    .line 936
    invoke-static {v10, v1, v0}, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->parsePreservationPlanNotice(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$PreservationPlanNotice;

    .line 937
    .line 938
    .line 939
    move-result-object v13

    .line 940
    if-eqz v13, :cond_417

    .line 941
    .line 942
    sget-object v0, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 943
    .line 944
    sget-object v0, Lkotlinx/coroutines/internal/MainDispatcherLoader;->dispatcher:Lkotlinx/coroutines/android/HandlerContext;

    .line 945
    .line 946
    iget-object v0, v0, Lkotlinx/coroutines/android/HandlerContext;->immediate:Lkotlinx/coroutines/android/HandlerContext;
    :try_end_3b3
    .catch Ljava/lang/Exception; {:try_start_39c .. :try_end_3b3} :catch_412

    .line 947
    .line 948
    move-wide/from16 v16, v14

    .line 949
    .line 950
    :try_start_3b5
    new-instance v15, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;
    :try_end_3b7
    .catch Ljava/lang/Exception; {:try_start_3b5 .. :try_end_3b7} :catch_40b

    .line 951
    .line 952
    const/16 v20, 0x0

    .line 953
    .line 954
    move-object/from16 v18, v1

    .line 955
    .line 956
    move-object/from16 v19, v8

    .line 957
    .line 958
    move-wide/from16 v30, v16

    .line 959
    .line 960
    move-object/from16 v16, v9

    .line 961
    .line 962
    move-object/from16 v17, v10

    .line 963
    .line 964
    move-wide/from16 v8, v30

    .line 965
    .line 966
    :try_start_3c5
    invoke-direct/range {v15 .. v20}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lkotlin/coroutines/Continuation;B)V
    :try_end_3c8
    .catch Ljava/lang/Exception; {:try_start_3c5 .. :try_end_3c8} :catch_403

    .line 967
    .line 968
    .line 969
    move-object/from16 v2, v16

    .line 970
    .line 971
    move-object/from16 v14, v17

    .line 972
    .line 973
    move-object/from16 v10, v18

    .line 974
    .line 975
    move-object/from16 v1, v19

    .line 976
    .line 977
    :try_start_3d0
    iput-object v6, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$0:Ljava/lang/Object;

    .line 978
    .line 979
    iput-object v12, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$1:Ljava/lang/Object;

    .line 980
    .line 981
    iput-object v10, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$3:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 982
    .line 983
    iput-object v5, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$4:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 984
    .line 985
    iput-object v13, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$6:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$PreservationPlanNotice;

    .line 986
    .line 987
    iput v3, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->I$0:I

    .line 988
    .line 989
    iput-wide v8, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->J$0:J

    .line 990
    .line 991
    const/4 v1, 0x7

    .line 992
    iput-byte v1, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->label:B

    .line 993
    .line 994
    invoke-static {v0, v15, v4}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 995
    .line 996
    .line 997
    move-result-object v0

    .line 998
    if-ne v0, v7, :cond_3e9

    .line 999
    .line 1000
    goto/16 :goto_5ca

    .line 1001
    .line 1002
    :cond_3e9
    move-object v0, v13

    .line 1003
    :goto_3ea
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$PreservationPlanNotice;->logTrimmedBody:Ljava/lang/String;

    .line 1004
    .line 1005
    if-eqz v0, :cond_3f1

    .line 1006
    .line 1007
    invoke-virtual {v2, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V

    .line 1008
    .line 1009
    .line 1010
    :cond_3f1
    const/4 v1, 0x0

    .line 1011
    goto :goto_3f5

    .line 1012
    :catch_3f3
    move-exception v0

    .line 1013
    goto :goto_427

    .line 1014
    :goto_3f5
    new-array v0, v1, [Ljava/lang/Object;

    .line 1015
    .line 1016
    const v13, 0x7f0b0233

    .line 1017
    .line 1018
    .line 1019
    invoke-static {v13, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1020
    .line 1021
    .line 1022
    move-result-object v0

    .line 1023
    invoke-virtual {v2, v0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Lcom/xuannguyen/cmtoppo/UiText;Z)V

    .line 1024
    .line 1025
    .line 1026
    goto/16 :goto_5ef

    .line 1027
    .line 1028
    :catch_403
    move-exception v0

    .line 1029
    move-object/from16 v2, v16

    .line 1030
    .line 1031
    move-object/from16 v14, v17

    .line 1032
    .line 1033
    move-object/from16 v10, v18

    .line 1034
    .line 1035
    goto :goto_427

    .line 1036
    :catch_40b
    move-exception v0

    .line 1037
    move-object v2, v9

    .line 1038
    move-object v14, v10

    .line 1039
    move-wide/from16 v8, v16

    .line 1040
    .line 1041
    :goto_410
    move-object v10, v1

    .line 1042
    goto :goto_427

    .line 1043
    :catch_412
    move-exception v0

    .line 1044
    move-object v2, v9

    .line 1045
    move-wide v8, v14

    .line 1046
    move-object v14, v10

    .line 1047
    goto :goto_410

    .line 1048
    :cond_417
    move-object v2, v9

    .line 1049
    move-wide v8, v14

    .line 1050
    move-object v14, v10

    .line 1051
    move-object v10, v1

    .line 1052
    invoke-virtual {v2, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V
    :try_end_41e
    .catch Ljava/lang/Exception; {:try_start_3d0 .. :try_end_41e} :catch_3f3

    .line 1053
    .line 1054
    .line 1055
    move-wide/from16 v30, v8

    .line 1056
    .line 1057
    move-object v8, v5

    .line 1058
    move-wide/from16 v5, v30

    .line 1059
    .line 1060
    move-object v1, v10

    .line 1061
    :goto_424
    move-object v9, v12

    .line 1062
    goto/16 :goto_4c2

    .line 1063
    .line 1064
    :goto_427
    invoke-virtual {v10}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimUpgrade()Z

    .line 1065
    .line 1066
    .line 1067
    move-result v1

    .line 1068
    if-eqz v1, :cond_5ee

    .line 1069
    .line 1070
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/SimPreparation;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/SimPreparation;

    .line 1071
    .line 1072
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1073
    .line 1074
    .line 1075
    move-result-object v13

    .line 1076
    if-nez v13, :cond_437

    .line 1077
    .line 1078
    move-object/from16 v13, v21

    .line 1079
    .line 1080
    :cond_437
    invoke-virtual {v1, v13}, Lcom/xuannguyen/cmtoppo/core/SimPreparation;->sourceChanged(Ljava/lang/String;)Z

    .line 1081
    .line 1082
    .line 1083
    move-result v1

    .line 1084
    if-eqz v1, :cond_5ee

    .line 1085
    .line 1086
    sget-object v0, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 1087
    .line 1088
    sget-object v0, Lkotlinx/coroutines/internal/MainDispatcherLoader;->dispatcher:Lkotlinx/coroutines/android/HandlerContext;

    .line 1089
    .line 1090
    iget-object v0, v0, Lkotlinx/coroutines/android/HandlerContext;->immediate:Lkotlinx/coroutines/android/HandlerContext;

    .line 1091
    .line 1092
    new-instance v1, Lcom/xuannguyen/cmtoppo/MainViewModel$reboot$2$1;

    .line 1093
    .line 1094
    const/16 v13, 0x11

    .line 1095
    .line 1096
    const/4 v15, 0x0

    .line 1097
    invoke-direct {v1, v2, v15, v13}, Lcom/xuannguyen/cmtoppo/MainViewModel$reboot$2$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/coroutines/Continuation;B)V

    .line 1098
    .line 1099
    .line 1100
    iput-object v6, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$0:Ljava/lang/Object;

    .line 1101
    .line 1102
    iput-object v12, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$1:Ljava/lang/Object;

    .line 1103
    .line 1104
    iput-object v10, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$3:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 1105
    .line 1106
    iput-object v5, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$4:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 1107
    .line 1108
    iput-object v15, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$6:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$PreservationPlanNotice;

    .line 1109
    .line 1110
    iput v3, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->I$0:I

    .line 1111
    .line 1112
    iput-wide v8, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->J$0:J

    .line 1113
    .line 1114
    const/16 v13, 0x8

    .line 1115
    .line 1116
    iput-byte v13, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->label:B

    .line 1117
    .line 1118
    invoke-static {v0, v1, v4}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1119
    .line 1120
    .line 1121
    move-result-object v0

    .line 1122
    if-ne v0, v7, :cond_465

    .line 1123
    .line 1124
    goto/16 :goto_5ca

    .line 1125
    .line 1126
    :cond_465
    move v0, v3

    .line 1127
    move-object v3, v5

    .line 1128
    move-object v5, v10

    .line 1129
    :goto_468
    invoke-virtual {v14}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 1130
    .line 1131
    .line 1132
    move-result-object v1

    .line 1133
    const/4 v10, 0x1

    .line 1134
    invoke-interface {v12, v1, v10}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->prepareSimEnvironment(Ljava/lang/String;Z)Ljava/lang/String;

    .line 1135
    .line 1136
    .line 1137
    move-result-object v1

    .line 1138
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1139
    .line 1140
    .line 1141
    invoke-virtual {v2, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V

    .line 1142
    .line 1143
    .line 1144
    const v1, 0x7f0b064a

    .line 1145
    .line 1146
    .line 1147
    const/4 v10, 0x0

    .line 1148
    new-array v13, v10, [Ljava/lang/Object;

    .line 1149
    .line 1150
    invoke-static {v1, v13}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1151
    .line 1152
    .line 1153
    move-result-object v1

    .line 1154
    invoke-virtual {v2, v1, v10}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Lcom/xuannguyen/cmtoppo/UiText;Z)V

    .line 1155
    .line 1156
    .line 1157
    invoke-virtual {v14}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 1158
    .line 1159
    .line 1160
    move-result-object v1

    .line 1161
    invoke-interface {v12, v1}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->plan(Ljava/lang/String;)Ljava/lang/String;

    .line 1162
    .line 1163
    .line 1164
    move-result-object v1

    .line 1165
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1166
    .line 1167
    .line 1168
    invoke-virtual {v2, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V

    .line 1169
    .line 1170
    .line 1171
    sget-object v1, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 1172
    .line 1173
    sget-object v1, Lkotlinx/coroutines/internal/MainDispatcherLoader;->dispatcher:Lkotlinx/coroutines/android/HandlerContext;

    .line 1174
    .line 1175
    iget-object v1, v1, Lkotlinx/coroutines/android/HandlerContext;->immediate:Lkotlinx/coroutines/android/HandlerContext;

    .line 1176
    .line 1177
    new-instance v10, Lcom/xuannguyen/cmtoppo/MainViewModel$reboot$2$1;

    .line 1178
    .line 1179
    const/16 v13, 0x12

    .line 1180
    .line 1181
    const/4 v15, 0x0

    .line 1182
    invoke-direct {v10, v2, v15, v13}, Lcom/xuannguyen/cmtoppo/MainViewModel$reboot$2$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/coroutines/Continuation;B)V

    .line 1183
    .line 1184
    .line 1185
    iput-object v6, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$0:Ljava/lang/Object;

    .line 1186
    .line 1187
    iput-object v12, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$1:Ljava/lang/Object;

    .line 1188
    .line 1189
    iput-object v5, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$3:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 1190
    .line 1191
    iput-object v3, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$4:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 1192
    .line 1193
    iput v0, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->I$0:I

    .line 1194
    .line 1195
    iput-wide v8, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->J$0:J

    .line 1196
    .line 1197
    const/16 v6, 0x9

    .line 1198
    .line 1199
    iput-byte v6, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->label:B

    .line 1200
    .line 1201
    invoke-static {v1, v10, v4}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1202
    .line 1203
    .line 1204
    move-result-object v1

    .line 1205
    if-ne v1, v7, :cond_4b8

    .line 1206
    .line 1207
    goto/16 :goto_5ca

    .line 1208
    .line 1209
    :cond_4b8
    move-wide/from16 v30, v8

    .line 1210
    .line 1211
    move-object v8, v5

    .line 1212
    move-wide/from16 v5, v30

    .line 1213
    .line 1214
    :goto_4bd
    move-object v1, v8

    .line 1215
    move-object v8, v3

    .line 1216
    move v3, v0

    .line 1217
    goto/16 :goto_424

    .line 1218
    .line 1219
    :goto_4c2
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimUpgrade()Z

    .line 1220
    .line 1221
    .line 1222
    move-result v0

    .line 1223
    if-eqz v0, :cond_4e6

    .line 1224
    .line 1225
    :try_start_4c8
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 1226
    .line 1227
    .line 1228
    move-result-wide v12

    .line 1229
    sub-long/2addr v12, v5

    .line 1230
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1231
    .line 1232
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 1233
    .line 1234
    .line 1235
    const-string v10, "SIM_STAGE stage=plan outcome=passed elapsedMs="

    .line 1236
    .line 1237
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1238
    .line 1239
    .line 1240
    invoke-virtual {v0, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 1241
    .line 1242
    .line 1243
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1244
    .line 1245
    .line 1246
    move-result-object v0

    .line 1247
    invoke-virtual {v2, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V
    :try_end_4e1
    .catchall {:try_start_4c8 .. :try_end_4e1} :catchall_4e2

    .line 1248
    .line 1249
    .line 1250
    goto :goto_4e6

    .line 1251
    :catchall_4e2
    move-exception v0

    .line 1252
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 1253
    .line 1254
    .line 1255
    :cond_4e6
    :goto_4e6
    invoke-virtual {v2}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getInfo()Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 1256
    .line 1257
    .line 1258
    move-result-object v0

    .line 1259
    invoke-virtual {v8, v14, v0}, Lcom/xuannguyen/cmtoppo/core/JobStore;->readPreparedSession(Ljava/io/File;Lcom/xuannguyen/cmtoppo/DeviceInfo;)Lcom/xuannguyen/cmtoppo/core/SessionReceipt;

    .line 1260
    .line 1261
    .line 1262
    move-result-object v0

    .line 1263
    if-nez v0, :cond_54e

    .line 1264
    .line 1265
    :try_start_4f0
    new-instance v2, Ljava/io/File;

    .line 1266
    .line 1267
    const-string v0, "session-receipt.failure"

    .line 1268
    .line 1269
    invoke-direct {v2, v14, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 1270
    .line 1271
    .line 1272
    invoke-virtual {v2}, Ljava/io/File;->isFile()Z

    .line 1273
    .line 1274
    .line 1275
    move-result v0

    .line 1276
    if-eqz v0, :cond_4fe

    .line 1277
    .line 1278
    goto :goto_4ff

    .line 1279
    :cond_4fe
    const/4 v2, 0x0

    .line 1280
    :goto_4ff
    if-eqz v2, :cond_510

    .line 1281
    .line 1282
    sget-object v0, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 1283
    .line 1284
    invoke-static {v2, v0}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 1285
    .line 1286
    .line 1287
    move-result-object v0

    .line 1288
    const/16 v1, 0x258

    .line 1289
    .line 1290
    invoke-static {v1, v0}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    .line 1291
    .line 1292
    .line 1293
    move-result-object v2
    :try_end_50d
    .catchall {:try_start_4f0 .. :try_end_50d} :catchall_50e

    .line 1294
    goto :goto_517

    .line 1295
    :catchall_50e
    move-exception v0

    .line 1296
    goto :goto_512

    .line 1297
    :cond_510
    const/4 v2, 0x0

    .line 1298
    goto :goto_517

    .line 1299
    :goto_512
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 1300
    .line 1301
    .line 1302
    move-result-object v0

    .line 1303
    move-object v2, v0

    .line 1304
    :goto_517
    instance-of v0, v2, Lkotlin/Result$Failure;

    .line 1305
    .line 1306
    if-eqz v0, :cond_51c

    .line 1307
    .line 1308
    const/4 v2, 0x0

    .line 1309
    :cond_51c
    check-cast v2, Ljava/lang/String;

    .line 1310
    .line 1311
    if-nez v2, :cond_523

    .line 1312
    .line 1313
    move-object/from16 v10, v21

    .line 1314
    .line 1315
    goto :goto_524

    .line 1316
    :cond_523
    move-object v10, v2

    .line 1317
    :goto_524
    invoke-static {v10}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 1318
    .line 1319
    .line 1320
    move-result v0

    .line 1321
    if-nez v0, :cond_532

    .line 1322
    .line 1323
    const-string v0, "error_incomplete_plan: "

    .line 1324
    .line 1325
    invoke-virtual {v0, v10}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1326
    .line 1327
    .line 1328
    move-result-object v0

    .line 1329
    :goto_530
    move-object v4, v0

    .line 1330
    goto :goto_535

    .line 1331
    :cond_532
    const-string v0, "error_incomplete_plan"

    .line 1332
    .line 1333
    goto :goto_530

    .line 1334
    :goto_535
    new-instance v0, Lcom/xuannguyen/cmtoppo/UserFacingFailure;

    .line 1335
    .line 1336
    const v1, 0x7f0b0152

    .line 1337
    .line 1338
    .line 1339
    const/4 v2, 0x0

    .line 1340
    new-array v2, v2, [Ljava/lang/Object;

    .line 1341
    .line 1342
    invoke-static {v1, v2}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1343
    .line 1344
    .line 1345
    move-result-object v1

    .line 1346
    const/4 v5, 0x0

    .line 1347
    const/16 v6, 0xb

    .line 1348
    .line 1349
    const/4 v2, 0x0

    .line 1350
    const/4 v3, 0x0

    .line 1351
    invoke-static/range {v1 .. v6}, Lcom/xuannguyen/cmtoppo/UiText;->copy$default(Lcom/xuannguyen/cmtoppo/UiText;ILjava/util/List;Ljava/lang/String;Ljava/util/Map;I)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1352
    .line 1353
    .line 1354
    move-result-object v1

    .line 1355
    invoke-direct {v0, v1}, Lcom/xuannguyen/cmtoppo/UserFacingFailure;-><init>(Lcom/xuannguyen/cmtoppo/UiText;)V

    .line 1356
    .line 1357
    .line 1358
    throw v0

    .line 1359
    :cond_54e
    sget-object v10, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 1360
    .line 1361
    sget-object v10, Lkotlinx/coroutines/internal/MainDispatcherLoader;->dispatcher:Lkotlinx/coroutines/android/HandlerContext;

    .line 1362
    .line 1363
    iget-object v10, v10, Lkotlinx/coroutines/android/HandlerContext;->immediate:Lkotlinx/coroutines/android/HandlerContext;

    .line 1364
    .line 1365
    new-instance v12, Lcom/xuannguyen/cmtoppo/MainViewModel$refuseKeep$3;

    .line 1366
    .line 1367
    const/4 v13, 0x4

    .line 1368
    const/4 v15, 0x0

    .line 1369
    invoke-direct {v12, v2, v0, v15, v13}, Lcom/xuannguyen/cmtoppo/MainViewModel$refuseKeep$3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 1370
    .line 1371
    .line 1372
    iput-object v15, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$0:Ljava/lang/Object;

    .line 1373
    .line 1374
    iput-object v9, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$1:Ljava/lang/Object;

    .line 1375
    .line 1376
    iput-object v1, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$3:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 1377
    .line 1378
    iput-object v8, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$4:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 1379
    .line 1380
    iput v3, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->I$0:I

    .line 1381
    .line 1382
    iput-wide v5, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->J$0:J

    .line 1383
    .line 1384
    const/16 v0, 0xa

    .line 1385
    .line 1386
    iput-byte v0, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->label:B

    .line 1387
    .line 1388
    invoke-static {v10, v12, v4}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1389
    .line 1390
    .line 1391
    move-result-object v0

    .line 1392
    if-ne v0, v7, :cond_572

    .line 1393
    .line 1394
    goto :goto_5ca

    .line 1395
    :cond_572
    move-object v0, v8

    .line 1396
    :goto_573
    const/16 v28, 0x0

    .line 1397
    .line 1398
    const/16 v29, 0x78

    .line 1399
    .line 1400
    iget-object v8, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 1401
    .line 1402
    const-string v23, "PRECHECK_PASSED"

    .line 1403
    .line 1404
    const-string v24, "PREPARE"

    .line 1405
    .line 1406
    iget-object v10, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->$j:Ljava/io/File;

    .line 1407
    .line 1408
    const/16 v26, 0x0

    .line 1409
    .line 1410
    const/16 v27, 0x0

    .line 1411
    .line 1412
    move-object/from16 v22, v8

    .line 1413
    .line 1414
    move-object/from16 v25, v10

    .line 1415
    .line 1416
    invoke-static/range {v22 .. v29}, Lcom/xuannguyen/cmtoppo/MainViewModel;->emit$default(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/lang/String;Ljava/lang/String;Ljava/io/File;Ljava/lang/String;Lkotlin/Pair;ZI)Z

    .line 1417
    .line 1418
    .line 1419
    invoke-virtual {v2}, Lcom/xuannguyen/cmtoppo/MainViewModel;->currentSessionView$app()Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 1420
    .line 1421
    .line 1422
    move-result-object v8

    .line 1423
    iget-object v8, v8, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->disk:Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 1424
    .line 1425
    iget-boolean v8, v8, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->archivedSpaceTrial:Z

    .line 1426
    .line 1427
    if-eqz v8, :cond_5af

    .line 1428
    .line 1429
    sget-object v8, Lcom/xuannguyen/cmtoppo/core/KeepLabAcceptance;->required:Ljava/util/List;

    .line 1430
    .line 1431
    iget-object v8, v2, Lcom/xuannguyen/cmtoppo/MainViewModel;->app:Landroid/app/Application;

    .line 1432
    .line 1433
    invoke-static {v8, v14, v1}, Lcom/xuannguyen/cmtoppo/core/KeepLabAcceptance;->stageProbe(Landroid/content/Context;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;)V

    .line 1434
    .line 1435
    .line 1436
    new-instance v8, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$$ExternalSyntheticLambda3;

    .line 1437
    .line 1438
    const/4 v10, 0x0

    .line 1439
    invoke-direct {v8, v10}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$$ExternalSyntheticLambda3;-><init>(B)V

    .line 1440
    .line 1441
    .line 1442
    iput-object v9, v8, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$$ExternalSyntheticLambda3;->f$0:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 1443
    .line 1444
    iput-object v14, v8, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$$ExternalSyntheticLambda3;->f$1:Ljava/io/File;

    .line 1445
    .line 1446
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 1447
    .line 1448
    .line 1449
    invoke-static {v14, v1, v8}, Lcom/xuannguyen/cmtoppo/core/KeepLabAcceptance;->inspect(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lkotlin/jvm/functions/Function0;)Ljava/lang/String;

    .line 1450
    .line 1451
    .line 1452
    move-result-object v8

    .line 1453
    invoke-virtual {v2, v8}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V

    .line 1454
    .line 1455
    .line 1456
    :cond_5af
    invoke-virtual {v2}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getServiceClient()Lcom/xuannguyen/cmtoppo/service/ServiceClient;

    .line 1457
    .line 1458
    .line 1459
    move-result-object v8

    .line 1460
    const/4 v15, 0x0

    .line 1461
    iput-object v15, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$0:Ljava/lang/Object;

    .line 1462
    .line 1463
    iput-object v15, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$1:Ljava/lang/Object;

    .line 1464
    .line 1465
    iput-object v1, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$3:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 1466
    .line 1467
    iput-object v0, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->L$4:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 1468
    .line 1469
    iput v3, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->I$0:I

    .line 1470
    .line 1471
    iput-wide v5, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->J$0:J

    .line 1472
    .line 1473
    const/16 v3, 0xb

    .line 1474
    .line 1475
    iput-byte v3, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3;->label:B

    .line 1476
    .line 1477
    invoke-virtual {v8, v14, v1, v9, v4}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->finishCleanup(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/core/IShellBridge;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 1478
    .line 1479
    .line 1480
    move-result-object v3

    .line 1481
    if-ne v3, v7, :cond_5cb

    .line 1482
    .line 1483
    :goto_5ca
    return-object v7

    .line 1484
    :cond_5cb
    :goto_5cb
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getLocalPreparation()Z

    .line 1485
    .line 1486
    .line 1487
    move-result v3

    .line 1488
    if-nez v3, :cond_5e7

    .line 1489
    .line 1490
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoCnCamera()Z

    .line 1491
    .line 1492
    .line 1493
    move-result v1

    .line 1494
    if-eqz v1, :cond_5ef

    .line 1495
    .line 1496
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 1497
    .line 1498
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession;->BUILTIN_BOM_CAL_PLANS:Ljava/util/Map;

    .line 1499
    .line 1500
    invoke-static {v14}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->readCnCameraMode(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/CnCameraMode;

    .line 1501
    .line 1502
    .line 1503
    move-result-object v1

    .line 1504
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/CnCameraMode;->wire:Ljava/lang/String;

    .line 1505
    .line 1506
    invoke-virtual {v1, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1507
    .line 1508
    .line 1509
    move-result v1

    .line 1510
    if-eqz v1, :cond_5ef

    .line 1511
    .line 1512
    :cond_5e7
    invoke-virtual {v0, v14}, Lcom/xuannguyen/cmtoppo/core/JobStore;->markPackageReady(Ljava/io/File;)V

    .line 1513
    .line 1514
    .line 1515
    invoke-virtual {v2}, Lcom/xuannguyen/cmtoppo/MainViewModel;->invalidatePackageReadyCache()V

    .line 1516
    .line 1517
    .line 1518
    goto :goto_5ef

    .line 1519
    :cond_5ee
    throw v0

    .line 1520
    :cond_5ef
    :goto_5ef
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 1521
    .line 1522
    return-object v0

    .line 1523
    :pswitch_data_5f2
    .packed-switch 0x0
        :pswitch_d9
        :pswitch_d2
        :pswitch_c9
        :pswitch_bb
        :pswitch_b0
        :pswitch_a0
        :pswitch_91
        :pswitch_75
        :pswitch_5e
        :pswitch_49
        :pswitch_32
        :pswitch_21
    .end packed-switch
.end method

###### Class com.xuannguyen.cmtoppo.MainViewModel$probeRoot$3.AnonymousClass3.AnonymousClass6 (com.xuannguyen.cmtoppo.MainViewModel$probeRoot$3$3$6)
.class public final Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic $activeProfile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

.field public final synthetic $j:Ljava/io/File;

.field public final synthetic $r8$classId:B

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;


# direct methods
.method public synthetic constructor <init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lkotlin/coroutines/Continuation;B)V
    .registers 6

    .line 1
    iput-byte p5, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->$r8$classId:B

    .line 2
    .line 3
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->$j:Ljava/io/File;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->$activeProfile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .registers 10

    .line 1
    iget-byte p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->$r8$classId:B

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_4c

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;

    .line 7
    .line 8
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->$activeProfile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 9
    .line 10
    const/4 v5, 0x4

    .line 11
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 12
    .line 13
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->$j:Ljava/io/File;

    .line 14
    .line 15
    move-object v4, p2

    .line 16
    invoke-direct/range {v0 .. v5}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lkotlin/coroutines/Continuation;B)V

    .line 17
    .line 18
    .line 19
    return-object v0

    .line 20
    :pswitch_13
    move-object v5, p2

    .line 21
    new-instance v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;

    .line 22
    .line 23
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->$activeProfile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 24
    .line 25
    const/4 v6, 0x3

    .line 26
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 27
    .line 28
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->$j:Ljava/io/File;

    .line 29
    .line 30
    invoke-direct/range {v1 .. v6}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lkotlin/coroutines/Continuation;B)V

    .line 31
    .line 32
    .line 33
    return-object v1

    .line 34
    :pswitch_21
    move-object v5, p2

    .line 35
    new-instance v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;

    .line 36
    .line 37
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->$activeProfile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 38
    .line 39
    const/4 v6, 0x2

    .line 40
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 41
    .line 42
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->$j:Ljava/io/File;

    .line 43
    .line 44
    invoke-direct/range {v1 .. v6}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lkotlin/coroutines/Continuation;B)V

    .line 45
    .line 46
    .line 47
    return-object v1

    .line 48
    :pswitch_2f
    move-object v5, p2

    .line 49
    new-instance v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;

    .line 50
    .line 51
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->$activeProfile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 52
    .line 53
    const/4 v6, 0x1

    .line 54
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 55
    .line 56
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->$j:Ljava/io/File;

    .line 57
    .line 58
    invoke-direct/range {v1 .. v6}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lkotlin/coroutines/Continuation;B)V

    .line 59
    .line 60
    .line 61
    return-object v1

    .line 62
    :pswitch_3d
    move-object v5, p2

    .line 63
    new-instance v1, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;

    .line 64
    .line 65
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->$activeProfile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 66
    .line 67
    const/4 v6, 0x0

    .line 68
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 69
    .line 70
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->$j:Ljava/io/File;

    .line 71
    .line 72
    invoke-direct/range {v1 .. v6}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lkotlin/coroutines/Continuation;B)V

    .line 73
    .line 74
    .line 75
    return-object v1

    .line 76
    nop

    .line 77
    :pswitch_data_4c
    .packed-switch 0x0
        :pswitch_3d
        :pswitch_2f
        :pswitch_21
        :pswitch_13
    .end packed-switch
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 5

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->$r8$classId:B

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
    packed-switch v0, :pswitch_data_42

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :pswitch_16
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;

    .line 28
    .line 29
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :pswitch_21
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;

    .line 39
    .line 40
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :pswitch_2c
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;

    .line 50
    .line 51
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0

    .line 56
    :pswitch_37
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;

    .line 61
    .line 62
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    return-object v1

    .line 66
    nop

    .line 67
    :pswitch_data_42
    .packed-switch 0x0
        :pswitch_37
        :pswitch_2c
        :pswitch_21
        :pswitch_16
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 5

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->$r8$classId:B

    .line 2
    .line 3
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->$activeProfile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->$j:Ljava/io/File;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$6;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_68

    .line 10
    .line 11
    .line 12
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 13
    .line 14
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v1, v2}, Lcom/xuannguyen/cmtoppo/MainViewModel;->isPackageReadyCached(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :pswitch_19
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 27
    .line 28
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel;->sessionStateStore:Lcom/xuannguyen/cmtoppo/core/SessionStateStore;

    .line 32
    .line 33
    invoke-virtual {p0, v1, v2}, Lcom/xuannguyen/cmtoppo/MainViewModel;->isVivoUePreKSuccessReboot(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    invoke-virtual {p1, v2, v1, p0}, Lcom/xuannguyen/cmtoppo/core/SessionStateStore;->isPackageReady(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Z)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :pswitch_2d
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 47
    .line 48
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getDownloadState()Lcom/xuannguyen/cmtoppo/download/DownloadState;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p0, v2, v1, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->clearSupersededOemDownloadState(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/download/DownloadState;)Lcom/xuannguyen/cmtoppo/download/DownloadState;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    return-object p0

    .line 60
    :pswitch_3b
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 61
    .line 62
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel;->sessionStateStore:Lcom/xuannguyen/cmtoppo/core/SessionStateStore;

    .line 66
    .line 67
    invoke-virtual {p0, v1, v2}, Lcom/xuannguyen/cmtoppo/MainViewModel;->isVivoUePreKSuccessReboot(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    invoke-virtual {p1, v2, v1, p0}, Lcom/xuannguyen/cmtoppo/core/SessionStateStore;->isPackageReady(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Z)Z

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    return-object p0

    .line 80
    :pswitch_4f
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 81
    .line 82
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 90
    .line 91
    new-instance v1, Lkotlin/Pair;

    .line 92
    .line 93
    invoke-direct {v1, p1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel;->preservationPrepared$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 97
    .line 98
    invoke-virtual {p0, v1}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 102
    .line 103
    return-object p0

    .line 104
    nop

    .line 105
    :pswitch_data_68
    .packed-switch 0x0
        :pswitch_4f
        :pswitch_3b
        :pswitch_2d
        :pswitch_19
    .end packed-switch
.end method
