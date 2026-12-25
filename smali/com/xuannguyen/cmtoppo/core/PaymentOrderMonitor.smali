###### Class com.xuannguyen.cmtoppo.core.PaymentOrderMonitor (com.xuannguyen.cmtoppo.core.PaymentOrderMonitor)
.class public final Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public clockMs:Lkotlin/jvm/functions/Function0;

.field public delayFn:Lkotlin/jvm/functions/Function2;

.field public enabled:Lkotlin/jvm/functions/Function0;

.field public inForeground:Lkotlinx/coroutines/flow/StateFlow;

.field public lastPaymentPollAtMs:J

.field public lastStatusCheckAtMs:J

.field public lock:Ljava/lang/Object;

.field public paymentPollJitterMs:J

.field public port:Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;

.field public random:Ljava/util/Random;

.field public scope:Landroidx/lifecycle/viewmodel/internal/CloseableCoroutineScope;

.field public volatile wakeupHealthy:Z

.field public wakeupJob:Lkotlinx/coroutines/StandaloneCoroutine;

.field public wakeupOrderId:Ljava/lang/String;


# virtual methods
.method public final runWakeupLoop(Ljava/lang/String;Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 31

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p4

    .line 4
    .line 5
    instance-of v2, v0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;

    .line 6
    .line 7
    if-eqz v2, :cond_17

    .line 8
    .line 9
    move-object v2, v0

    .line 10
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;

    .line 11
    .line 12
    iget v3, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->label:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_17

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->label:I

    .line 22
    .line 23
    goto :goto_1c

    .line 24
    :cond_17
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;

    .line 25
    .line 26
    invoke-direct {v2, v1, v0}, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;-><init>(Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 27
    .line 28
    .line 29
    :goto_1c
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->result:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 32
    .line 33
    iget v4, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->label:I

    .line 34
    .line 35
    const/4 v5, 0x4

    .line 36
    const/4 v6, 0x3

    .line 37
    const/4 v7, 0x2

    .line 38
    const/4 v8, 0x1

    .line 39
    const/4 v9, 0x0

    .line 40
    const/4 v10, 0x0

    .line 41
    if-eqz v4, :cond_9d

    .line 42
    .line 43
    if-eq v4, v8, :cond_88

    .line 44
    .line 45
    if-eq v4, v7, :cond_63

    .line 46
    .line 47
    if-eq v4, v6, :cond_4e

    .line 48
    .line 49
    if-ne v4, v5, :cond_48

    .line 50
    .line 51
    iget v4, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->I$0:I

    .line 52
    .line 53
    iget-object v11, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$3:Ljava/lang/String;

    .line 54
    .line 55
    iget-object v12, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$2:Lkotlin/jvm/functions/Function0;

    .line 56
    .line 57
    iget-object v13, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 58
    .line 59
    iget-object v14, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$0:Ljava/lang/String;

    .line 60
    .line 61
    :try_start_3c
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_3f
    .catchall {:try_start_3c .. :try_end_3f} :catchall_45

    .line 62
    .line 63
    .line 64
    move v10, v5

    .line 65
    move-object v0, v13

    .line 66
    move-object v5, v2

    .line 67
    move-object v13, v11

    .line 68
    move-object v2, v14

    .line 69
    goto :goto_5f

    .line 70
    :catchall_45
    move-exception v0

    .line 71
    goto/16 :goto_234

    .line 72
    .line 73
    :cond_48
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 74
    .line 75
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    return-object v10

    .line 79
    :cond_4e
    iget v4, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->I$0:I

    .line 80
    .line 81
    iget-object v11, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$3:Ljava/lang/String;

    .line 82
    .line 83
    iget-object v12, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$2:Lkotlin/jvm/functions/Function0;

    .line 84
    .line 85
    iget-object v13, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 86
    .line 87
    iget-object v14, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$0:Ljava/lang/String;

    .line 88
    .line 89
    :try_start_58
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_5b
    .catchall {:try_start_58 .. :try_end_5b} :catchall_45

    .line 90
    .line 91
    .line 92
    move-object v5, v2

    .line 93
    move-object v0, v13

    .line 94
    move-object v2, v14

    .line 95
    move-object v13, v11

    .line 96
    :goto_5f
    move v11, v4

    .line 97
    move-object v4, v12

    .line 98
    goto/16 :goto_18b

    .line 99
    .line 100
    :cond_63
    iget-wide v11, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->J$0:J

    .line 101
    .line 102
    iget v4, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->I$0:I

    .line 103
    .line 104
    iget-object v13, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$3:Ljava/lang/String;

    .line 105
    .line 106
    iget-object v14, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$2:Lkotlin/jvm/functions/Function0;

    .line 107
    .line 108
    iget-object v15, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 109
    .line 110
    iget-object v5, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$0:Ljava/lang/String;

    .line 111
    .line 112
    :try_start_6f
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_72
    .catch Ljava/util/concurrent/CancellationException; {:try_start_6f .. :try_end_72} :catch_84
    .catch Ljava/lang/Exception; {:try_start_6f .. :try_end_72} :catch_7d
    .catchall {:try_start_6f .. :try_end_72} :catchall_79

    .line 113
    .line 114
    .line 115
    move-object/from16 v24, v14

    .line 116
    .line 117
    move-object v14, v5

    .line 118
    move-object/from16 v5, v24

    .line 119
    .line 120
    goto/16 :goto_12b

    .line 121
    .line 122
    :catchall_79
    move-exception v0

    .line 123
    move-object v14, v5

    .line 124
    goto/16 :goto_234

    .line 125
    .line 126
    :catch_7d
    move-object/from16 v24, v14

    .line 127
    .line 128
    move-object v14, v5

    .line 129
    move-object/from16 v5, v24

    .line 130
    .line 131
    goto/16 :goto_149

    .line 132
    .line 133
    :catch_84
    move-exception v0

    .line 134
    move-object v14, v5

    .line 135
    goto/16 :goto_219

    .line 136
    .line 137
    :cond_88
    iget v4, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->I$0:I

    .line 138
    .line 139
    iget-object v5, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$3:Ljava/lang/String;

    .line 140
    .line 141
    iget-object v11, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$2:Lkotlin/jvm/functions/Function0;

    .line 142
    .line 143
    iget-object v12, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 144
    .line 145
    iget-object v14, v2, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$0:Ljava/lang/String;

    .line 146
    .line 147
    :try_start_92
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_95
    .catchall {:try_start_92 .. :try_end_95} :catchall_45

    .line 148
    .line 149
    .line 150
    move-object v0, v11

    .line 151
    move v11, v4

    .line 152
    move-object v4, v0

    .line 153
    move-object v13, v5

    .line 154
    move-object v0, v12

    .line 155
    move-object v5, v2

    .line 156
    move-object v2, v14

    .line 157
    goto :goto_ab

    .line 158
    :cond_9d
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    const-string v0, ""

    .line 162
    .line 163
    move-object/from16 v4, p3

    .line 164
    .line 165
    move-object v13, v0

    .line 166
    move-object v5, v2

    .line 167
    move v11, v9

    .line 168
    move-object/from16 v2, p1

    .line 169
    .line 170
    move-object/from16 v0, p2

    .line 171
    .line 172
    :cond_ab
    :goto_ab
    :try_start_ab
    iget-object v12, v5, Lkotlin/coroutines/jvm/internal/ContinuationImpl;->_context:Lkotlin/coroutines/CoroutineContext;

    .line 173
    .line 174
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 175
    .line 176
    .line 177
    invoke-static {v12}, Lkotlinx/coroutines/DelayKt;->isActive(Lkotlin/coroutines/CoroutineContext;)Z

    .line 178
    .line 179
    .line 180
    move-result v12

    .line 181
    if-eqz v12, :cond_21d

    .line 182
    .line 183
    iget-object v12, v1, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->lock:Ljava/lang/Object;

    .line 184
    .line 185
    monitor-enter v12
    :try_end_b9
    .catchall {:try_start_ab .. :try_end_b9} :catchall_f7

    .line 186
    :try_start_b9
    iget-object v14, v1, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->wakeupOrderId:Ljava/lang/String;
    :try_end_bb
    .catchall {:try_start_b9 .. :try_end_bb} :catchall_21a

    .line 187
    .line 188
    :try_start_bb
    monitor-exit v12

    .line 189
    invoke-static {v14, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v12

    .line 193
    if-eqz v12, :cond_21d

    .line 194
    .line 195
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v12

    .line 199
    check-cast v12, Ljava/lang/Boolean;

    .line 200
    .line 201
    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    .line 202
    .line 203
    .line 204
    move-result v12

    .line 205
    if-eqz v12, :cond_21d

    .line 206
    .line 207
    iget-object v12, v1, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->inForeground:Lkotlinx/coroutines/flow/StateFlow;

    .line 208
    .line 209
    invoke-interface {v12}, Lkotlinx/coroutines/flow/StateFlow;->getValue()Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v12

    .line 213
    check-cast v12, Ljava/lang/Boolean;

    .line 214
    .line 215
    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    .line 216
    .line 217
    .line 218
    move-result v12

    .line 219
    if-nez v12, :cond_fb

    .line 220
    .line 221
    iget-object v12, v1, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->inForeground:Lkotlinx/coroutines/flow/StateFlow;

    .line 222
    .line 223
    new-instance v14, Lcom/xuannguyen/cmtoppo/MainViewModel$5$1;

    .line 224
    .line 225
    invoke-direct {v14, v7, v10, v6}, Lcom/xuannguyen/cmtoppo/MainViewModel$5$1;-><init>(ILkotlin/coroutines/Continuation;B)V

    .line 226
    .line 227
    .line 228
    iput-object v2, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$0:Ljava/lang/String;

    .line 229
    .line 230
    iput-object v0, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 231
    .line 232
    iput-object v4, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$2:Lkotlin/jvm/functions/Function0;

    .line 233
    .line 234
    iput-object v13, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$3:Ljava/lang/String;

    .line 235
    .line 236
    iput v11, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->I$0:I

    .line 237
    .line 238
    iput v8, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->label:I

    .line 239
    .line 240
    invoke-static {v12, v14, v5}, Lkotlinx/coroutines/flow/StateFlowKt;->first(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v12

    .line 244
    if-ne v12, v3, :cond_ab

    .line 245
    .line 246
    goto/16 :goto_203

    .line 247
    .line 248
    :catchall_f7
    move-exception v0

    .line 249
    move-object v14, v2

    .line 250
    goto/16 :goto_234

    .line 251
    .line 252
    :cond_fb
    iget-object v12, v1, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->clockMs:Lkotlin/jvm/functions/Function0;

    .line 253
    .line 254
    invoke-interface {v12}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v12

    .line 258
    check-cast v12, Ljava/lang/Number;

    .line 259
    .line 260
    invoke-virtual {v12}, Ljava/lang/Number;->longValue()J

    .line 261
    .line 262
    .line 263
    move-result-wide v14
    :try_end_107
    .catchall {:try_start_bb .. :try_end_107} :catchall_f7

    .line 264
    :try_start_107
    iget-object v12, v1, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->port:Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;

    .line 265
    .line 266
    iput-object v2, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$0:Ljava/lang/String;

    .line 267
    .line 268
    iput-object v0, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 269
    .line 270
    iput-object v4, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$2:Lkotlin/jvm/functions/Function0;

    .line 271
    .line 272
    iput-object v13, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$3:Ljava/lang/String;

    .line 273
    .line 274
    iput v11, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->I$0:I

    .line 275
    .line 276
    iput-wide v14, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->J$0:J

    .line 277
    .line 278
    iput v7, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->label:I

    .line 279
    .line 280
    const/16 v7, 0x4e20

    .line 281
    .line 282
    invoke-virtual {v12, v2, v13, v7, v5}, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->waitOrderChange(Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v7
    :try_end_11d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_107 .. :try_end_11d} :catch_145
    .catch Ljava/lang/Exception; {:try_start_107 .. :try_end_11d} :catch_13b
    .catchall {:try_start_107 .. :try_end_11d} :catchall_f7

    .line 286
    if-ne v7, v3, :cond_121

    .line 287
    .line 288
    goto/16 :goto_203

    .line 289
    .line 290
    :cond_121
    move-wide/from16 v24, v14

    .line 291
    .line 292
    move-object v14, v2

    .line 293
    move-object v2, v5

    .line 294
    move-object v5, v4

    .line 295
    move v4, v11

    .line 296
    move-wide/from16 v11, v24

    .line 297
    .line 298
    move-object v15, v0

    .line 299
    move-object v0, v7

    .line 300
    :goto_12b
    :try_start_12b
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/OrderWakeupResult;
    :try_end_12d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_12b .. :try_end_12d} :catch_138
    .catch Ljava/lang/Exception; {:try_start_12b .. :try_end_12d} :catch_149
    .catchall {:try_start_12b .. :try_end_12d} :catchall_45

    .line 301
    .line 302
    :goto_12d
    move-wide/from16 v24, v11

    .line 303
    .line 304
    move-object v11, v13

    .line 305
    move-wide/from16 v12, v24

    .line 306
    .line 307
    move/from16 v16, v4

    .line 308
    .line 309
    move-object v4, v5

    .line 310
    move-object v5, v2

    .line 311
    move-object v2, v14

    .line 312
    goto :goto_14f

    .line 313
    :catch_138
    move-exception v0

    .line 314
    goto/16 :goto_219

    .line 315
    .line 316
    :catch_13b
    move-wide/from16 v24, v14

    .line 317
    .line 318
    move-object v14, v2

    .line 319
    move-object v2, v5

    .line 320
    move-object v5, v4

    .line 321
    move v4, v11

    .line 322
    move-wide/from16 v11, v24

    .line 323
    .line 324
    move-object v15, v0

    .line 325
    goto :goto_149

    .line 326
    :catch_145
    move-exception v0

    .line 327
    move-object v14, v2

    .line 328
    goto/16 :goto_219

    .line 329
    .line 330
    :catch_149
    :goto_149
    :try_start_149
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/OrderWakeupResult$Failed;

    .line 331
    .line 332
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V
    :try_end_14e
    .catchall {:try_start_149 .. :try_end_14e} :catchall_45

    .line 333
    .line 334
    .line 335
    goto :goto_12d

    .line 336
    :goto_14f
    :try_start_14f
    instance-of v7, v0, Lcom/xuannguyen/cmtoppo/core/OrderWakeupResult$Failed;

    .line 337
    .line 338
    if-eqz v7, :cond_190

    .line 339
    .line 340
    iput-boolean v9, v1, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->wakeupHealthy:Z

    .line 341
    .line 342
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->random:Ljava/util/Random;

    .line 343
    .line 344
    const-wide/16 v22, 0x3e8

    .line 345
    .line 346
    const-wide/16 v17, 0xfa0

    .line 347
    .line 348
    const-wide/16 v19, 0x7530

    .line 349
    .line 350
    move-object/from16 v21, v0

    .line 351
    .line 352
    invoke-static/range {v16 .. v23}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->fullJitterDelayMs(IJJLjava/util/Random;J)J

    .line 353
    .line 354
    .line 355
    move-result-wide v9

    .line 356
    add-int/lit8 v0, v16, 0x1

    .line 357
    .line 358
    const/16 v14, 0xa

    .line 359
    .line 360
    if-le v0, v14, :cond_16a

    .line 361
    .line 362
    goto :goto_16b

    .line 363
    :cond_16a
    move v14, v0

    .line 364
    :goto_16b
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->delayFn:Lkotlin/jvm/functions/Function2;

    .line 365
    .line 366
    new-instance v7, Ljava/lang/Long;

    .line 367
    .line 368
    invoke-direct {v7, v9, v10}, Ljava/lang/Long;-><init>(J)V

    .line 369
    .line 370
    .line 371
    iput-object v2, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$0:Ljava/lang/String;

    .line 372
    .line 373
    iput-object v15, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 374
    .line 375
    iput-object v4, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$2:Lkotlin/jvm/functions/Function0;

    .line 376
    .line 377
    iput-object v11, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$3:Ljava/lang/String;

    .line 378
    .line 379
    iput v14, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->I$0:I

    .line 380
    .line 381
    iput-wide v12, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->J$0:J

    .line 382
    .line 383
    iput v6, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->label:I

    .line 384
    .line 385
    invoke-interface {v0, v7, v5}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    if-ne v0, v3, :cond_188

    .line 390
    .line 391
    goto/16 :goto_203

    .line 392
    .line 393
    :cond_188
    move-object v13, v11

    .line 394
    move v11, v14

    .line 395
    move-object v0, v15

    .line 396
    :goto_18b
    const/4 v7, 0x2

    .line 397
    const/4 v9, 0x0

    .line 398
    const/4 v10, 0x0

    .line 399
    goto/16 :goto_ab

    .line 400
    .line 401
    :cond_190
    instance-of v7, v0, Lcom/xuannguyen/cmtoppo/core/OrderWakeupResult$Ok;

    .line 402
    .line 403
    if-eqz v7, :cond_213

    .line 404
    .line 405
    iput-boolean v8, v1, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->wakeupHealthy:Z

    .line 406
    .line 407
    move-object v7, v0

    .line 408
    check-cast v7, Lcom/xuannguyen/cmtoppo/core/OrderWakeupResult$Ok;

    .line 409
    .line 410
    iget-object v9, v7, Lcom/xuannguyen/cmtoppo/core/OrderWakeupResult$Ok;->etag:Ljava/lang/String;

    .line 411
    .line 412
    move-object v7, v0

    .line 413
    check-cast v7, Lcom/xuannguyen/cmtoppo/core/OrderWakeupResult$Ok;

    .line 414
    .line 415
    iget-boolean v7, v7, Lcom/xuannguyen/cmtoppo/core/OrderWakeupResult$Ok;->changed:Z

    .line 416
    .line 417
    if-nez v7, :cond_1b2

    .line 418
    .line 419
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 420
    .line 421
    .line 422
    move-result v7

    .line 423
    if-lez v7, :cond_1c9

    .line 424
    .line 425
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/OrderWakeupResult$Ok;

    .line 426
    .line 427
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/OrderWakeupResult$Ok;->etag:Ljava/lang/String;

    .line 428
    .line 429
    invoke-virtual {v11, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 430
    .line 431
    .line 432
    move-result v0

    .line 433
    if-nez v0, :cond_1c9

    .line 434
    .line 435
    :cond_1b2
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->clockMs:Lkotlin/jvm/functions/Function0;

    .line 436
    .line 437
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 438
    .line 439
    .line 440
    move-result-object v0

    .line 441
    check-cast v0, Ljava/lang/Number;

    .line 442
    .line 443
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 444
    .line 445
    .line 446
    move-result-wide v10

    .line 447
    iget-object v14, v1, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->lock:Ljava/lang/Object;

    .line 448
    .line 449
    monitor-enter v14
    :try_end_1c1
    .catchall {:try_start_14f .. :try_end_1c1} :catchall_f7

    .line 450
    :try_start_1c1
    iput-wide v10, v1, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->lastStatusCheckAtMs:J

    .line 451
    .line 452
    iput-wide v10, v1, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->lastPaymentPollAtMs:J
    :try_end_1c5
    .catchall {:try_start_1c1 .. :try_end_1c5} :catchall_210

    .line 453
    .line 454
    :try_start_1c5
    monitor-exit v14

    .line 455
    invoke-interface {v4}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 456
    .line 457
    .line 458
    :cond_1c9
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->clockMs:Lkotlin/jvm/functions/Function0;

    .line 459
    .line 460
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 461
    .line 462
    .line 463
    move-result-object v0

    .line 464
    check-cast v0, Ljava/lang/Number;

    .line 465
    .line 466
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 467
    .line 468
    .line 469
    move-result-wide v10

    .line 470
    sub-long/2addr v10, v12

    .line 471
    const-wide/16 v16, 0x0

    .line 472
    .line 473
    cmp-long v0, v10, v16

    .line 474
    .line 475
    if-gez v0, :cond_1de

    .line 476
    .line 477
    move-wide/from16 v10, v16

    .line 478
    .line 479
    :cond_1de
    const-wide/16 v16, 0x2ee

    .line 480
    .line 481
    cmp-long v0, v10, v16

    .line 482
    .line 483
    if-gez v0, :cond_208

    .line 484
    .line 485
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->delayFn:Lkotlin/jvm/functions/Function2;

    .line 486
    .line 487
    sub-long v10, v16, v10

    .line 488
    .line 489
    new-instance v14, Ljava/lang/Long;

    .line 490
    .line 491
    invoke-direct {v14, v10, v11}, Ljava/lang/Long;-><init>(J)V

    .line 492
    .line 493
    .line 494
    iput-object v2, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$0:Ljava/lang/String;

    .line 495
    .line 496
    iput-object v15, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 497
    .line 498
    iput-object v4, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$2:Lkotlin/jvm/functions/Function0;

    .line 499
    .line 500
    iput-object v9, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->L$3:Ljava/lang/String;

    .line 501
    .line 502
    const/4 v7, 0x0

    .line 503
    iput v7, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->I$0:I

    .line 504
    .line 505
    iput-wide v12, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->J$0:J

    .line 506
    .line 507
    const/4 v10, 0x4

    .line 508
    iput v10, v5, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->label:I

    .line 509
    .line 510
    invoke-interface {v0, v14, v5}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 511
    .line 512
    .line 513
    move-result-object v0

    .line 514
    if-ne v0, v3, :cond_204

    .line 515
    .line 516
    :goto_203
    return-object v3

    .line 517
    :cond_204
    move-object v13, v9

    .line 518
    move-object v0, v15

    .line 519
    const/4 v11, 0x0

    .line 520
    goto :goto_18b

    .line 521
    :cond_208
    move-object v13, v9

    .line 522
    move-object v0, v15

    .line 523
    const/4 v7, 0x2

    .line 524
    const/4 v9, 0x0

    .line 525
    const/4 v10, 0x0

    .line 526
    const/4 v11, 0x0

    .line 527
    goto/16 :goto_ab

    .line 528
    .line 529
    :catchall_210
    move-exception v0

    .line 530
    monitor-exit v14

    .line 531
    throw v0

    .line 532
    :cond_213
    new-instance v0, Landroidx/startup/StartupException;

    .line 533
    .line 534
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 535
    .line 536
    .line 537
    throw v0
    :try_end_219
    .catchall {:try_start_1c5 .. :try_end_219} :catchall_f7

    .line 538
    :goto_219
    :try_start_219
    throw v0
    :try_end_21a
    .catchall {:try_start_219 .. :try_end_21a} :catchall_45

    .line 539
    :catchall_21a
    move-exception v0

    .line 540
    :try_start_21b
    monitor-exit v12

    .line 541
    throw v0
    :try_end_21d
    .catchall {:try_start_21b .. :try_end_21d} :catchall_f7

    .line 542
    :cond_21d
    iget-object v3, v1, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->lock:Ljava/lang/Object;

    .line 543
    .line 544
    monitor-enter v3

    .line 545
    :try_start_220
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->wakeupOrderId:Ljava/lang/String;

    .line 546
    .line 547
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 548
    .line 549
    .line 550
    move-result v0

    .line 551
    if-eqz v0, :cond_22e

    .line 552
    .line 553
    const/4 v7, 0x0

    .line 554
    iput-boolean v7, v1, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->wakeupHealthy:Z
    :try_end_22b
    .catchall {:try_start_220 .. :try_end_22b} :catchall_22c

    .line 555
    .line 556
    goto :goto_22e

    .line 557
    :catchall_22c
    move-exception v0

    .line 558
    goto :goto_232

    .line 559
    :cond_22e
    :goto_22e
    monitor-exit v3

    .line 560
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 561
    .line 562
    return-object v0

    .line 563
    :goto_232
    monitor-exit v3

    .line 564
    throw v0

    .line 565
    :goto_234
    iget-object v2, v1, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->lock:Ljava/lang/Object;

    .line 566
    .line 567
    monitor-enter v2

    .line 568
    :try_start_237
    iget-object v3, v1, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->wakeupOrderId:Ljava/lang/String;

    .line 569
    .line 570
    invoke-static {v3, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 571
    .line 572
    .line 573
    move-result v3

    .line 574
    if-eqz v3, :cond_245

    .line 575
    .line 576
    const/4 v7, 0x0

    .line 577
    iput-boolean v7, v1, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->wakeupHealthy:Z
    :try_end_242
    .catchall {:try_start_237 .. :try_end_242} :catchall_243

    .line 578
    .line 579
    goto :goto_245

    .line 580
    :catchall_243
    move-exception v0

    .line 581
    goto :goto_247

    .line 582
    :cond_245
    :goto_245
    monitor-exit v2

    .line 583
    throw v0

    .line 584
    :goto_247
    monitor-exit v2

    .line 585
    throw v0
.end method

.method public final stop()V
    .registers 4

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->lock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_3
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->wakeupJob:Lkotlinx/coroutines/StandaloneCoroutine;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v1, :cond_e

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Lkotlinx/coroutines/JobSupport;->cancel(Ljava/util/concurrent/CancellationException;)V

    .line 10
    .line 11
    .line 12
    goto :goto_e

    .line 13
    :catchall_c
    move-exception p0

    .line 14
    goto :goto_19

    .line 15
    :cond_e
    :goto_e
    iput-object v2, p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->wakeupJob:Lkotlinx/coroutines/StandaloneCoroutine;

    .line 16
    .line 17
    const-string v1, ""

    .line 18
    .line 19
    iput-object v1, p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->wakeupOrderId:Ljava/lang/String;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    iput-boolean v1, p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->wakeupHealthy:Z
    :try_end_17
    .catchall {:try_start_3 .. :try_end_17} :catchall_c

    .line 23
    .line 24
    monitor-exit v0

    .line 25
    return-void

    .line 26
    :goto_19
    monitor-exit v0

    .line 27
    throw p0
.end method

###### Class com.xuannguyen.cmtoppo.core.PaymentOrderMonitor.AnonymousClass3 (com.xuannguyen.cmtoppo.core.PaymentOrderMonitor$3)
.class public final Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic $r8$classId:B

.field public synthetic J$0:J

.field public label:Z


# direct methods
.method public synthetic constructor <init>(ILkotlin/coroutines/Continuation;B)V
    .registers 4

    .line 1
    iput-byte p3, p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;->$r8$classId:B

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .registers 5

    .line 1
    iget-byte p0, p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;->$r8$classId:B

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    packed-switch p0, :pswitch_data_24

    .line 5
    .line 6
    .line 7
    new-instance p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-direct {p0, v0, p2, v1}, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;-><init>(ILkotlin/coroutines/Continuation;B)V

    .line 11
    .line 12
    .line 13
    check-cast p1, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 16
    .line 17
    .line 18
    move-result-wide p1

    .line 19
    iput-wide p1, p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;->J$0:J

    .line 20
    .line 21
    return-object p0

    .line 22
    :pswitch_15
    new-instance p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-direct {p0, v0, p2, v1}, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;-><init>(ILkotlin/coroutines/Continuation;B)V

    .line 26
    .line 27
    .line 28
    check-cast p1, Ljava/lang/Number;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 31
    .line 32
    .line 33
    move-result-wide p1

    .line 34
    iput-wide p1, p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;->J$0:J

    .line 35
    .line 36
    return-object p0

    .line 37
    :pswitch_data_24
    .packed-switch 0x0
        :pswitch_15
    .end packed-switch
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 7

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;->$r8$classId:B

    .line 2
    .line 3
    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 12
    .line 13
    packed-switch v0, :pswitch_data_2e

    .line 14
    .line 15
    .line 16
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;

    .line 25
    .line 26
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :pswitch_1e
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;

    .line 40
    .line 41
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    nop

    .line 47
    :pswitch_data_2e
    .packed-switch 0x0
        :pswitch_1e
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 10

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;->$r8$classId:B

    .line 2
    .line 3
    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const-string v3, "call to \'resume\' before \'invoke\' with coroutine"

    .line 7
    .line 8
    const/4 v4, 0x1

    .line 9
    iget-wide v5, p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;->J$0:J

    .line 10
    .line 11
    packed-switch v0, :pswitch_data_4e

    .line 12
    .line 13
    .line 14
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 15
    .line 16
    iget-boolean v7, p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;->label:Z

    .line 17
    .line 18
    if-eqz v7, :cond_1e

    .line 19
    .line 20
    if-ne v7, v4, :cond_19

    .line 21
    .line 22
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto :goto_2c

    .line 26
    :cond_19
    invoke-static {v3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    move-object v1, v2

    .line 30
    goto :goto_2c

    .line 31
    :cond_1e
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iput-wide v5, p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;->J$0:J

    .line 35
    .line 36
    iput-boolean v4, p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;->label:Z

    .line 37
    .line 38
    invoke-static {v5, v6, p0}, Lkotlinx/coroutines/DelayKt;->delay(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    if-ne p0, v0, :cond_2c

    .line 43
    .line 44
    move-object v1, v0

    .line 45
    :cond_2c
    :goto_2c
    return-object v1

    .line 46
    :pswitch_2d
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 47
    .line 48
    iget-boolean v7, p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;->label:Z

    .line 49
    .line 50
    if-eqz v7, :cond_3e

    .line 51
    .line 52
    if-ne v7, v4, :cond_39

    .line 53
    .line 54
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto :goto_4c

    .line 58
    :cond_39
    invoke-static {v3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    move-object v1, v2

    .line 62
    goto :goto_4c

    .line 63
    :cond_3e
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    iput-wide v5, p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;->J$0:J

    .line 67
    .line 68
    iput-boolean v4, p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;->label:Z

    .line 69
    .line 70
    invoke-static {v5, v6, p0}, Lkotlinx/coroutines/DelayKt;->delay(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-ne p0, v0, :cond_4c

    .line 75
    .line 76
    move-object v1, v0

    .line 77
    :cond_4c
    :goto_4c
    return-object v1

    .line 78
    nop

    .line 79
    :pswitch_data_4e
    .packed-switch 0x0
        :pswitch_2d
    .end packed-switch
.end method

###### Class com.xuannguyen.cmtoppo.core.PaymentOrderMonitor.AnonymousClass1 (com.xuannguyen.cmtoppo.core.PaymentOrderMonitor$runWakeupLoop$1)
.class public final Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public I$0:I

.field public J$0:J

.field public L$0:Ljava/lang/String;

.field public L$1:Lkotlin/jvm/functions/Function0;

.field public L$2:Lkotlin/jvm/functions/Function0;

.field public L$3:Ljava/lang/String;

.field public label:I

.field public synthetic result:Ljava/lang/Object;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->this$0:Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->label:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$runWakeupLoop$1;->this$0:Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, v0, v0, p0}, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor;->runWakeupLoop(Ljava/lang/String;Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
