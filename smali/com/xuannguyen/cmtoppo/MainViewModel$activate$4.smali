###### Class com.xuannguyen.cmtoppo.MainViewModel$activate$4 (com.xuannguyen.cmtoppo.MainViewModel$activate$4)
.class public final Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic $action:Ljava/lang/String;

.field public final synthetic $deferredSuperSyncPrepare:Z

.field public final synthetic $initialJob:Ljava/io/File;

.field public final synthetic $manual:Z

.field public final synthetic $network:Ljava/lang/String;

.field public final synthetic $onRecovered:Lkotlin/jvm/functions/Function0;

.field public final synthetic $orderId:Ljava/lang/String;

.field public final synthetic $requestStarted:J

.field public final synthetic $secret:Ljava/lang/String;

.field public final synthetic $txId:Ljava/lang/String;

.field public L$0:Ljava/io/Serializable;

.field public L$1:Ljava/lang/Object;

.field public L$2:Ljava/lang/Object;

.field public L$4:Lkotlin/Unit;

.field public label:B

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;


# direct methods
.method public constructor <init>(ZLjava/lang/String;Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)V
    .registers 14

    .line 1
    iput-boolean p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$deferredSuperSyncPrepare:Z

    .line 2
    .line 3
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$action:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$initialJob:Ljava/io/File;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$onRecovered:Lkotlin/jvm/functions/Function0;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$orderId:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$secret:Ljava/lang/String;

    .line 14
    .line 15
    iput-boolean p8, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$manual:Z

    .line 16
    .line 17
    iput-object p9, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$network:Ljava/lang/String;

    .line 18
    .line 19
    iput-object p10, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$txId:Ljava/lang/String;

    .line 20
    .line 21
    iput-wide p11, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$requestStarted:J

    .line 22
    .line 23
    const/4 p1, 0x2

    .line 24
    invoke-direct {p0, p1, p13}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .registers 17

    .line 1
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;

    .line 2
    .line 3
    iget-object v10, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$txId:Ljava/lang/String;

    .line 4
    .line 5
    iget-wide v11, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$requestStarted:J

    .line 6
    .line 7
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$deferredSuperSyncPrepare:Z

    .line 8
    .line 9
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$action:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 12
    .line 13
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$initialJob:Ljava/io/File;

    .line 14
    .line 15
    iget-object v5, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$onRecovered:Lkotlin/jvm/functions/Function0;

    .line 16
    .line 17
    iget-object v6, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$orderId:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v7, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$secret:Ljava/lang/String;

    .line 20
    .line 21
    iget-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$manual:Z

    .line 22
    .line 23
    iget-object v9, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$network:Ljava/lang/String;

    .line 24
    .line 25
    move-object/from16 v13, p2

    .line 26
    .line 27
    invoke-direct/range {v0 .. v13}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;-><init>(ZLjava/lang/String;Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)V

    .line 28
    .line 29
    .line 30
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
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 37

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    sget-object v2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 4
    .line 5
    iget-byte v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B

    .line 6
    .line 7
    const-string v6, "Activate"

    .line 8
    .line 9
    iget-object v13, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$txId:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v12, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$network:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$secret:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$orderId:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v8, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$onRecovered:Lkotlin/jvm/functions/Function0;

    .line 18
    .line 19
    const-string v9, "RECOVERY_INVALID"

    .line 20
    .line 21
    iget-boolean v10, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$deferredSuperSyncPrepare:Z

    .line 22
    .line 23
    const-string v11, "claim"

    .line 24
    .line 25
    const-string v7, "status"

    .line 26
    .line 27
    sget-object v3, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 28
    .line 29
    const-string v4, "usdt-submit"

    .line 30
    .line 31
    const-string v5, "usdt-create"

    .line 32
    .line 33
    move-object/from16 v23, v6

    .line 34
    .line 35
    const-string v6, "request"

    .line 36
    .line 37
    move-object/from16 v24, v8

    .line 38
    .line 39
    const-string v8, "create"

    .line 40
    .line 41
    move/from16 v18, v10

    .line 42
    .line 43
    iget-object v10, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$action:Ljava/lang/String;

    .line 44
    .line 45
    move-object/from16 v22, v12

    .line 46
    .line 47
    const/16 v26, 0x0

    .line 48
    .line 49
    iget-object v12, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 50
    .line 51
    packed-switch v0, :pswitch_data_832

    .line 52
    .line 53
    .line 54
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    return-object v26

    .line 60
    :pswitch_3b
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 61
    .line 62
    check-cast v0, Ljava/lang/Throwable;

    .line 63
    .line 64
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    goto/16 :goto_831

    .line 68
    .line 69
    :pswitch_44
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto/16 :goto_38b

    .line 73
    .line 74
    :pswitch_49
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$2:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v0, Ljava/lang/String;

    .line 77
    .line 78
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;

    .line 81
    .line 82
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 83
    .line 84
    check-cast v0, Ljava/io/File;

    .line 85
    .line 86
    :try_start_55
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_58
    .catch Ljava/lang/Exception; {:try_start_55 .. :try_end_58} :catch_6a
    .catchall {:try_start_55 .. :try_end_58} :catchall_65

    .line 87
    .line 88
    .line 89
    move-object v9, v0

    .line 90
    move-object/from16 v31, v3

    .line 91
    .line 92
    move-object/from16 v22, v7

    .line 93
    .line 94
    move-object/from16 v32, v11

    .line 95
    .line 96
    move-object v4, v12

    .line 97
    const/4 v5, 0x0

    .line 98
    move-object/from16 v0, p1

    .line 99
    .line 100
    goto/16 :goto_697

    .line 101
    .line 102
    :catchall_65
    move-exception v0

    .line 103
    move-object v4, v12

    .line 104
    :goto_67
    const/4 v5, 0x0

    .line 105
    goto/16 :goto_819

    .line 106
    .line 107
    :catch_6a
    move-exception v0

    .line 108
    move-object/from16 v31, v3

    .line 109
    .line 110
    move-object v3, v7

    .line 111
    move-object v4, v12

    .line 112
    :goto_6f
    move-object/from16 v6, v23

    .line 113
    .line 114
    const/4 v5, 0x0

    .line 115
    goto/16 :goto_771

    .line 116
    .line 117
    :pswitch_74
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$2:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v0, Ljava/lang/String;

    .line 120
    .line 121
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;

    .line 124
    .line 125
    iget-object v4, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 126
    .line 127
    check-cast v4, Ljava/io/File;

    .line 128
    .line 129
    :try_start_80
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_83
    .catch Ljava/lang/Exception; {:try_start_80 .. :try_end_83} :catch_6a
    .catchall {:try_start_80 .. :try_end_83} :catchall_65

    .line 130
    .line 131
    .line 132
    move-object/from16 v31, v3

    .line 133
    .line 134
    move-object v9, v4

    .line 135
    move-object/from16 v32, v11

    .line 136
    .line 137
    move-object v4, v12

    .line 138
    move-object/from16 v12, v22

    .line 139
    .line 140
    const/4 v5, 0x0

    .line 141
    move-object v3, v0

    .line 142
    move-object/from16 v22, v7

    .line 143
    .line 144
    move-object/from16 v0, p1

    .line 145
    .line 146
    goto/16 :goto_66b

    .line 147
    .line 148
    :pswitch_93
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$2:Ljava/lang/Object;

    .line 149
    .line 150
    check-cast v0, Ljava/lang/String;

    .line 151
    .line 152
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 153
    .line 154
    check-cast v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;

    .line 155
    .line 156
    iget-object v4, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 157
    .line 158
    check-cast v4, Ljava/io/File;

    .line 159
    .line 160
    :try_start_9f
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_a2
    .catch Ljava/lang/Exception; {:try_start_9f .. :try_end_a2} :catch_6a
    .catchall {:try_start_9f .. :try_end_a2} :catchall_65

    .line 161
    .line 162
    .line 163
    move-object/from16 v31, v3

    .line 164
    .line 165
    move-object v9, v4

    .line 166
    move-object/from16 v32, v11

    .line 167
    .line 168
    move-object v4, v12

    .line 169
    move-object/from16 v12, v22

    .line 170
    .line 171
    const/4 v5, 0x0

    .line 172
    move-object v3, v0

    .line 173
    move-object/from16 v22, v7

    .line 174
    .line 175
    const/4 v7, 0x1

    .line 176
    move-object/from16 v0, p1

    .line 177
    .line 178
    goto/16 :goto_656

    .line 179
    .line 180
    :pswitch_b3
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$2:Ljava/lang/Object;

    .line 181
    .line 182
    check-cast v0, Ljava/lang/String;

    .line 183
    .line 184
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 185
    .line 186
    check-cast v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;

    .line 187
    .line 188
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 189
    .line 190
    check-cast v0, Ljava/io/File;

    .line 191
    .line 192
    :try_start_bf
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_c2
    .catch Ljava/lang/Exception; {:try_start_bf .. :try_end_c2} :catch_6a
    .catchall {:try_start_bf .. :try_end_c2} :catchall_65

    .line 193
    .line 194
    .line 195
    move-object v9, v0

    .line 196
    move-object/from16 v31, v3

    .line 197
    .line 198
    move-object/from16 v22, v7

    .line 199
    .line 200
    move-object/from16 v32, v11

    .line 201
    .line 202
    move-object v4, v12

    .line 203
    const/4 v5, 0x0

    .line 204
    move-object/from16 v0, p1

    .line 205
    .line 206
    goto/16 :goto_62d

    .line 207
    .line 208
    :pswitch_cf
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$2:Ljava/lang/Object;

    .line 209
    .line 210
    check-cast v0, Ljava/lang/String;

    .line 211
    .line 212
    iget-object v4, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 213
    .line 214
    check-cast v4, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;

    .line 215
    .line 216
    iget-object v5, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 217
    .line 218
    check-cast v5, Ljava/io/File;

    .line 219
    .line 220
    :try_start_db
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_de
    .catch Ljava/lang/Exception; {:try_start_db .. :try_end_de} :catch_6a
    .catchall {:try_start_db .. :try_end_de} :catchall_65

    .line 221
    .line 222
    .line 223
    move-object/from16 v31, v3

    .line 224
    .line 225
    move-object v3, v4

    .line 226
    move-object v9, v5

    .line 227
    move-object/from16 v32, v11

    .line 228
    .line 229
    move-object v4, v12

    .line 230
    move-object/from16 v12, v22

    .line 231
    .line 232
    const/4 v5, 0x0

    .line 233
    move-object/from16 v22, v7

    .line 234
    .line 235
    const/4 v7, 0x1

    .line 236
    goto/16 :goto_5f9

    .line 237
    .line 238
    :pswitch_ed
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$2:Ljava/lang/Object;

    .line 239
    .line 240
    check-cast v0, Ljava/lang/String;

    .line 241
    .line 242
    iget-object v4, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 243
    .line 244
    check-cast v4, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;

    .line 245
    .line 246
    iget-object v5, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 247
    .line 248
    check-cast v5, Ljava/io/File;

    .line 249
    .line 250
    :try_start_f9
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_fc
    .catch Ljava/lang/Exception; {:try_start_f9 .. :try_end_fc} :catch_6a
    .catchall {:try_start_f9 .. :try_end_fc} :catchall_65

    .line 251
    .line 252
    .line 253
    move-object/from16 v31, v3

    .line 254
    .line 255
    move-object v3, v4

    .line 256
    move-object/from16 v32, v11

    .line 257
    .line 258
    move-object v4, v12

    .line 259
    move-object/from16 v12, v22

    .line 260
    .line 261
    move-object/from16 v22, v7

    .line 262
    .line 263
    const/4 v7, 0x1

    .line 264
    goto/16 :goto_5d8

    .line 265
    .line 266
    :pswitch_109
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 267
    .line 268
    move-object v9, v0

    .line 269
    check-cast v9, Ljava/io/File;

    .line 270
    .line 271
    :try_start_10e
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_111
    .catch Lcom/xuannguyen/cmtoppo/service/ServiceFailure; {:try_start_10e .. :try_end_111} :catch_121
    .catch Ljava/lang/Exception; {:try_start_10e .. :try_end_111} :catch_6a
    .catchall {:try_start_10e .. :try_end_111} :catchall_65

    .line 272
    .line 273
    .line 274
    move-object/from16 v0, p1

    .line 275
    .line 276
    move-object/from16 v31, v3

    .line 277
    .line 278
    move-object v3, v8

    .line 279
    move-object/from16 v32, v11

    .line 280
    .line 281
    move-object/from16 p1, v12

    .line 282
    .line 283
    move-object/from16 v12, v22

    .line 284
    .line 285
    move-object/from16 v22, v7

    .line 286
    .line 287
    const/4 v7, 0x1

    .line 288
    goto/16 :goto_536

    .line 289
    .line 290
    :catch_121
    move-exception v0

    .line 291
    move-object/from16 v31, v3

    .line 292
    .line 293
    move-object v3, v8

    .line 294
    move-object/from16 v32, v11

    .line 295
    .line 296
    move-object/from16 p1, v12

    .line 297
    .line 298
    move-object/from16 v12, v22

    .line 299
    .line 300
    :goto_12b
    move-object/from16 v22, v7

    .line 301
    .line 302
    const/4 v7, 0x1

    .line 303
    goto/16 :goto_580

    .line 304
    .line 305
    :pswitch_130
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$4:Lkotlin/Unit;

    .line 306
    .line 307
    iget-object v2, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$2:Ljava/lang/Object;

    .line 308
    .line 309
    check-cast v2, Ljava/lang/String;

    .line 310
    .line 311
    :goto_136
    iget-object v2, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 312
    .line 313
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 314
    .line 315
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 316
    .line 317
    check-cast v1, Ljava/io/File;

    .line 318
    .line 319
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 320
    .line 321
    .line 322
    return-object v0

    .line 323
    :pswitch_142
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$2:Ljava/lang/Object;

    .line 324
    .line 325
    check-cast v0, Ljava/lang/String;

    .line 326
    .line 327
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 328
    .line 329
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 330
    .line 331
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 332
    .line 333
    check-cast v0, Ljava/io/File;

    .line 334
    .line 335
    :try_start_14e
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_151
    .catch Ljava/lang/Exception; {:try_start_14e .. :try_end_151} :catch_6a
    .catchall {:try_start_14e .. :try_end_151} :catchall_65

    .line 336
    .line 337
    .line 338
    move-object/from16 v0, p1

    .line 339
    .line 340
    move-object/from16 v29, v9

    .line 341
    .line 342
    goto/16 :goto_495

    .line 343
    .line 344
    :pswitch_157
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$2:Ljava/lang/Object;

    .line 345
    .line 346
    check-cast v0, Ljava/lang/String;

    .line 347
    .line 348
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 349
    .line 350
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 351
    .line 352
    iget-object v4, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 353
    .line 354
    check-cast v4, Ljava/io/File;

    .line 355
    .line 356
    :try_start_163
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_166
    .catch Ljava/lang/Exception; {:try_start_163 .. :try_end_166} :catch_6a
    .catchall {:try_start_163 .. :try_end_166} :catchall_65

    .line 357
    .line 358
    .line 359
    move-object v5, v4

    .line 360
    move-object/from16 v29, v9

    .line 361
    .line 362
    move-object v4, v0

    .line 363
    move-object/from16 v0, p1

    .line 364
    .line 365
    goto/16 :goto_472

    .line 366
    .line 367
    :pswitch_16e
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 368
    .line 369
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 370
    .line 371
    iget-object v4, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 372
    .line 373
    check-cast v4, Ljava/io/File;

    .line 374
    .line 375
    :try_start_176
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_179
    .catch Ljava/lang/Exception; {:try_start_176 .. :try_end_179} :catch_6a
    .catchall {:try_start_176 .. :try_end_179} :catchall_65

    .line 376
    .line 377
    .line 378
    move-object/from16 v5, p1

    .line 379
    .line 380
    move-object/from16 v29, v9

    .line 381
    .line 382
    move-object/from16 v18, v14

    .line 383
    .line 384
    move-object/from16 v28, v15

    .line 385
    .line 386
    :cond_181
    move-object/from16 v20, v0

    .line 387
    .line 388
    move-object/from16 v16, v4

    .line 389
    .line 390
    goto/16 :goto_445

    .line 391
    .line 392
    :pswitch_187
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 393
    .line 394
    check-cast v0, Ljava/io/File;

    .line 395
    .line 396
    :try_start_18b
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_18e
    .catch Ljava/lang/Exception; {:try_start_18b .. :try_end_18e} :catch_6a
    .catchall {:try_start_18b .. :try_end_18e} :catchall_65

    .line 397
    .line 398
    .line 399
    move-object v4, v0

    .line 400
    move-object/from16 v29, v9

    .line 401
    .line 402
    move-object/from16 v18, v14

    .line 403
    .line 404
    move-object/from16 v28, v15

    .line 405
    .line 406
    move-object/from16 v0, p1

    .line 407
    .line 408
    goto/16 :goto_428

    .line 409
    .line 410
    :pswitch_199
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$2:Ljava/lang/Object;

    .line 411
    .line 412
    check-cast v0, Lkotlin/Unit;

    .line 413
    .line 414
    goto :goto_136

    .line 415
    :pswitch_19e
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 416
    .line 417
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 418
    .line 419
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 420
    .line 421
    check-cast v0, Ljava/io/File;

    .line 422
    .line 423
    :try_start_1a6
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_1a9
    .catch Ljava/lang/Exception; {:try_start_1a6 .. :try_end_1a9} :catch_6a
    .catchall {:try_start_1a6 .. :try_end_1a9} :catchall_65

    .line 424
    .line 425
    .line 426
    move-object/from16 v29, v9

    .line 427
    .line 428
    move-object/from16 v27, v13

    .line 429
    .line 430
    move-object/from16 v18, v14

    .line 431
    .line 432
    move-object/from16 v28, v15

    .line 433
    .line 434
    move-object/from16 v9, p1

    .line 435
    .line 436
    goto/16 :goto_3a0

    .line 437
    .line 438
    :pswitch_1b5
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 439
    .line 440
    check-cast v0, Ljava/io/File;

    .line 441
    .line 442
    :try_start_1b9
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_1bc
    .catch Ljava/lang/Exception; {:try_start_1b9 .. :try_end_1bc} :catch_6a
    .catchall {:try_start_1b9 .. :try_end_1bc} :catchall_65

    .line 443
    .line 444
    .line 445
    move-object/from16 v29, v9

    .line 446
    .line 447
    move-object/from16 v27, v13

    .line 448
    .line 449
    move-object/from16 v18, v14

    .line 450
    .line 451
    move-object/from16 v28, v15

    .line 452
    .line 453
    move-object/from16 v9, p1

    .line 454
    .line 455
    goto/16 :goto_36e

    .line 456
    .line 457
    :pswitch_1c8
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 458
    .line 459
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 460
    .line 461
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 462
    .line 463
    check-cast v0, Ljava/io/File;

    .line 464
    .line 465
    :try_start_1d0
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_1d3
    .catch Ljava/lang/Exception; {:try_start_1d0 .. :try_end_1d3} :catch_6a
    .catchall {:try_start_1d0 .. :try_end_1d3} :catchall_65

    .line 466
    .line 467
    .line 468
    move-object/from16 v29, v9

    .line 469
    .line 470
    move-object/from16 v27, v13

    .line 471
    .line 472
    move-object/from16 v18, v14

    .line 473
    .line 474
    move-object/from16 v28, v15

    .line 475
    .line 476
    const/4 v13, 0x0

    .line 477
    move-object/from16 v9, p1

    .line 478
    .line 479
    goto/16 :goto_320

    .line 480
    .line 481
    :pswitch_1e0
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 482
    .line 483
    check-cast v0, Ljava/io/File;

    .line 484
    .line 485
    :try_start_1e4
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_1e7
    .catch Ljava/lang/Exception; {:try_start_1e4 .. :try_end_1e7} :catch_6a
    .catchall {:try_start_1e4 .. :try_end_1e7} :catchall_65

    .line 486
    .line 487
    .line 488
    move-object/from16 v29, v9

    .line 489
    .line 490
    move-object/from16 v27, v13

    .line 491
    .line 492
    move-object/from16 v18, v14

    .line 493
    .line 494
    move-object/from16 v28, v15

    .line 495
    .line 496
    move-object/from16 v9, p1

    .line 497
    .line 498
    goto/16 :goto_30d

    .line 499
    .line 500
    :pswitch_1f3
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 501
    .line 502
    check-cast v0, Ljava/io/File;

    .line 503
    .line 504
    :try_start_1f7
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 505
    .line 506
    .line 507
    move-object/from16 v29, v9

    .line 508
    .line 509
    move-object/from16 v27, v13

    .line 510
    .line 511
    move-object/from16 v18, v14

    .line 512
    .line 513
    move-object/from16 v28, v15

    .line 514
    .line 515
    goto/16 :goto_2f4

    .line 516
    .line 517
    :pswitch_204
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 518
    .line 519
    .line 520
    move-object/from16 v0, p1

    .line 521
    .line 522
    move-object/from16 v29, v9

    .line 523
    .line 524
    move-object/from16 v27, v13

    .line 525
    .line 526
    move-object/from16 v18, v14

    .line 527
    .line 528
    move-object/from16 v28, v15

    .line 529
    .line 530
    goto :goto_25d

    .line 531
    :pswitch_212
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_215
    .catch Ljava/lang/Exception; {:try_start_1f7 .. :try_end_215} :catch_6a
    .catchall {:try_start_1f7 .. :try_end_215} :catchall_65

    .line 532
    .line 533
    .line 534
    goto :goto_22d

    .line 535
    :pswitch_216
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 536
    .line 537
    .line 538
    if-nez v18, :cond_229

    .line 539
    .line 540
    :try_start_21b
    filled-new-array {v8, v6, v5, v4}, [Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    move-result-object v0

    .line 544
    invoke-static {v0}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    .line 545
    .line 546
    .line 547
    move-result-object v0

    .line 548
    invoke-interface {v0, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 549
    .line 550
    .line 551
    move-result v0
    :try_end_227
    .catch Ljava/lang/Exception; {:try_start_21b .. :try_end_227} :catch_6a
    .catchall {:try_start_21b .. :try_end_227} :catchall_65

    .line 552
    if-eqz v0, :cond_22d

    .line 553
    .line 554
    :cond_229
    move-object/from16 v27, v13

    .line 555
    .line 556
    const/4 v13, 0x1

    .line 557
    goto :goto_230

    .line 558
    :cond_22d
    :goto_22d
    move-object/from16 v27, v13

    .line 559
    .line 560
    goto :goto_23a

    .line 561
    :goto_230
    :try_start_230
    iput-byte v13, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B

    .line 562
    .line 563
    invoke-static {v12, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->requireFullRuntimeBound$default(Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/coroutines/jvm/internal/SuspendLambda;)Ljava/lang/Object;

    .line 564
    .line 565
    .line 566
    move-result-object v0
    :try_end_236
    .catch Ljava/lang/Exception; {:try_start_230 .. :try_end_236} :catch_753
    .catchall {:try_start_230 .. :try_end_236} :catchall_65

    .line 567
    if-ne v0, v2, :cond_23a

    .line 568
    .line 569
    goto/16 :goto_830

    .line 570
    .line 571
    :cond_23a
    :goto_23a
    if-eqz v18, :cond_267

    .line 572
    .line 573
    :try_start_23c
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getEffectiveWipe()Z

    .line 574
    .line 575
    .line 576
    move-result v0

    .line 577
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()V

    .line 578
    .line 579
    .line 580
    sget-object v13, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 581
    .line 582
    move-object/from16 v18, v14

    .line 583
    .line 584
    new-instance v14, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$3;

    .line 585
    .line 586
    move-object/from16 v28, v15

    .line 587
    .line 588
    const/4 v15, 0x2

    .line 589
    move-object/from16 v29, v9

    .line 590
    .line 591
    move-object/from16 v9, v26

    .line 592
    .line 593
    invoke-direct {v14, v12, v0, v9, v15}, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$3;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;ZLkotlin/coroutines/Continuation;B)V

    .line 594
    .line 595
    .line 596
    iput-byte v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B

    .line 597
    .line 598
    invoke-static {v13, v14, v1}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 599
    .line 600
    .line 601
    move-result-object v0

    .line 602
    if-ne v0, v2, :cond_25d

    .line 603
    .line 604
    goto/16 :goto_830

    .line 605
    .line 606
    :cond_25d
    :goto_25d
    move-object v9, v0

    .line 607
    check-cast v9, Ljava/io/File;

    .line 608
    .line 609
    const/4 v13, 0x1

    .line 610
    invoke-virtual {v12, v13}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setPackageReady(Z)V

    .line 611
    .line 612
    .line 613
    check-cast v0, Ljava/io/File;
    :try_end_266
    .catch Ljava/lang/Exception; {:try_start_23c .. :try_end_266} :catch_6a
    .catchall {:try_start_23c .. :try_end_266} :catchall_65

    .line 614
    .line 615
    goto :goto_271

    .line 616
    :cond_267
    move-object/from16 v29, v9

    .line 617
    .line 618
    move-object/from16 v18, v14

    .line 619
    .line 620
    move-object/from16 v28, v15

    .line 621
    .line 622
    :try_start_26d
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$initialJob:Ljava/io/File;

    .line 623
    .line 624
    if-eqz v0, :cond_761

    .line 625
    .line 626
    :goto_271
    filled-new-array {v8, v6, v5, v4}, [Ljava/lang/String;

    .line 627
    .line 628
    .line 629
    move-result-object v9

    .line 630
    invoke-static {v9}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    .line 631
    .line 632
    .line 633
    move-result-object v9

    .line 634
    invoke-interface {v9, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 635
    .line 636
    .line 637
    move-result v9
    :try_end_27d
    .catch Ljava/lang/Exception; {:try_start_26d .. :try_end_27d} :catch_753
    .catchall {:try_start_26d .. :try_end_27d} :catchall_65

    .line 638
    if-eqz v9, :cond_334

    .line 639
    .line 640
    :try_start_27f
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getAccess()Lcom/xuannguyen/cmtoppo/service/Access;

    .line 641
    .line 642
    .line 643
    move-result-object v9

    .line 644
    sget-object v13, Lcom/xuannguyen/cmtoppo/service/Access;->None:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 645
    .line 646
    if-ne v9, v13, :cond_334

    .line 647
    .line 648
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getServiceReceipt()Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 649
    .line 650
    .line 651
    move-result-object v9

    .line 652
    if-nez v9, :cond_334

    .line 653
    .line 654
    sget-object v9, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 655
    .line 656
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 657
    .line 658
    .line 659
    move-result-object v9

    .line 660
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 661
    .line 662
    .line 663
    iget-object v13, v9, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 664
    .line 665
    const-string v14, "v2_x9pro_cn17_105_glo17_102_keep"

    .line 666
    .line 667
    invoke-static {v13, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 668
    .line 669
    .line 670
    move-result v13

    .line 671
    if-eqz v13, :cond_2ac

    .line 672
    .line 673
    iget-object v9, v9, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 674
    .line 675
    const-string v13, "7500cb15ccb1199bc630bd48bb63c6dddbf1d89552b325f0d9502780a88f559e"

    .line 676
    .line 677
    invoke-static {v9, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 678
    .line 679
    .line 680
    move-result v9

    .line 681
    if-eqz v9, :cond_2ac

    .line 682
    .line 683
    const/4 v9, 0x1

    .line 684
    goto :goto_2ad

    .line 685
    :cond_2ac
    const/4 v9, 0x0

    .line 686
    :goto_2ad
    if-eqz v9, :cond_334

    .line 687
    .line 688
    new-instance v9, Ljava/io/File;

    .line 689
    .line 690
    const-string v13, "recovery.secret"

    .line 691
    .line 692
    invoke-direct {v9, v0, v13}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 693
    .line 694
    .line 695
    invoke-virtual {v9}, Ljava/io/File;->exists()Z

    .line 696
    .line 697
    .line 698
    move-result v9

    .line 699
    if-nez v9, :cond_334

    .line 700
    .line 701
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfiles()Ljava/util/List;

    .line 702
    .line 703
    .line 704
    move-result-object v9

    .line 705
    if-eqz v9, :cond_2c9

    .line 706
    .line 707
    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    .line 708
    .line 709
    .line 710
    move-result v13

    .line 711
    if-eqz v13, :cond_2c9

    .line 712
    .line 713
    goto :goto_2e6

    .line 714
    :cond_2c9
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 715
    .line 716
    .line 717
    move-result-object v9

    .line 718
    :cond_2cd
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 719
    .line 720
    .line 721
    move-result v13

    .line 722
    if-eqz v13, :cond_2e6

    .line 723
    .line 724
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 725
    .line 726
    .line 727
    move-result-object v13

    .line 728
    check-cast v13, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 729
    .line 730
    sget-object v14, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 731
    .line 732
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 733
    .line 734
    .line 735
    move-result-object v14

    .line 736
    invoke-static {v14, v13}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->currentCn105BeforeOrder(Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 737
    .line 738
    .line 739
    move-result v13

    .line 740
    if-eqz v13, :cond_2cd

    .line 741
    .line 742
    goto :goto_2f4

    .line 743
    :cond_2e6
    :goto_2e6
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 744
    .line 745
    const/4 v9, 0x3

    .line 746
    iput-byte v9, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B

    .line 747
    .line 748
    const/4 v9, 0x0

    .line 749
    invoke-virtual {v12, v9, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->refreshRuntimeCatalog(ZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 750
    .line 751
    .line 752
    move-result-object v13

    .line 753
    if-ne v13, v2, :cond_2f4

    .line 754
    .line 755
    goto/16 :goto_830

    .line 756
    .line 757
    :cond_2f4
    :goto_2f4
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()V

    .line 758
    .line 759
    .line 760
    sget-object v9, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 761
    .line 762
    new-instance v13, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$3;

    .line 763
    .line 764
    const/4 v14, 0x5

    .line 765
    const/4 v15, 0x0

    .line 766
    invoke-direct {v13, v12, v15, v14}, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$3;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/coroutines/Continuation;B)V

    .line 767
    .line 768
    .line 769
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 770
    .line 771
    const/4 v14, 0x4

    .line 772
    iput-byte v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B

    .line 773
    .line 774
    invoke-static {v9, v13, v1}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 775
    .line 776
    .line 777
    move-result-object v9

    .line 778
    if-ne v9, v2, :cond_30d

    .line 779
    .line 780
    goto/16 :goto_830

    .line 781
    .line 782
    :cond_30d
    :goto_30d
    check-cast v9, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 783
    .line 784
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 785
    .line 786
    const/4 v15, 0x0

    .line 787
    iput-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 788
    .line 789
    const/4 v14, 0x5

    .line 790
    iput-byte v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B

    .line 791
    .line 792
    const/4 v13, 0x0

    .line 793
    invoke-virtual {v12, v9, v13, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->updatePreloadSession(Lcom/xuannguyen/cmtoppo/core/IShellBridge;ZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 794
    .line 795
    .line 796
    move-result-object v9

    .line 797
    if-ne v9, v2, :cond_320

    .line 798
    .line 799
    goto/16 :goto_830

    .line 800
    .line 801
    :cond_320
    :goto_320
    check-cast v9, Ljava/lang/Boolean;

    .line 802
    .line 803
    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    .line 804
    .line 805
    .line 806
    move-result v9

    .line 807
    if-eqz v9, :cond_329

    .line 808
    .line 809
    goto :goto_334

    .line 810
    :cond_329
    new-array v0, v13, [Ljava/lang/Object;

    .line 811
    .line 812
    const v4, 0x7f0b00ad

    .line 813
    .line 814
    .line 815
    invoke-static {v4, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->failText(I[Ljava/lang/Object;)V

    .line 816
    .line 817
    .line 818
    const/16 v26, 0x0

    .line 819
    .line 820
    throw v26
    :try_end_334
    .catch Ljava/lang/Exception; {:try_start_27f .. :try_end_334} :catch_6a
    .catchall {:try_start_27f .. :try_end_334} :catchall_65

    .line 821
    :cond_334
    :goto_334
    :try_start_334
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getOffer()Lcom/xuannguyen/cmtoppo/service/ServiceOffer;

    .line 822
    .line 823
    .line 824
    move-result-object v9
    :try_end_338
    .catch Ljava/lang/Exception; {:try_start_334 .. :try_end_338} :catch_753
    .catchall {:try_start_334 .. :try_end_338} :catchall_65

    .line 825
    if-eqz v9, :cond_3b0

    .line 826
    .line 827
    :try_start_33a
    iget-boolean v9, v9, Lcom/xuannguyen/cmtoppo/service/ServiceOffer;->accessRecovery:Z

    .line 828
    .line 829
    const/4 v13, 0x1

    .line 830
    if-ne v9, v13, :cond_3b0

    .line 831
    .line 832
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getServiceReceipt()Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 833
    .line 834
    .line 835
    move-result-object v9

    .line 836
    if-nez v9, :cond_3b0

    .line 837
    .line 838
    filled-new-array {v8, v6, v5, v4, v7}, [Ljava/lang/String;

    .line 839
    .line 840
    .line 841
    move-result-object v9

    .line 842
    invoke-static {v9}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    .line 843
    .line 844
    .line 845
    move-result-object v9

    .line 846
    invoke-interface {v9, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 847
    .line 848
    .line 849
    move-result v9

    .line 850
    if-eqz v9, :cond_3b0

    .line 851
    .line 852
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()V

    .line 853
    .line 854
    .line 855
    sget-object v9, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 856
    .line 857
    new-instance v13, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;

    .line 858
    .line 859
    const/4 v14, 0x0

    .line 860
    const/4 v15, 0x0

    .line 861
    invoke-direct {v13, v10, v12, v15, v14}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 862
    .line 863
    .line 864
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 865
    .line 866
    iput-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 867
    .line 868
    const/4 v14, 0x6

    .line 869
    iput-byte v14, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B

    .line 870
    .line 871
    invoke-static {v9, v13, v1}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 872
    .line 873
    .line 874
    move-result-object v9

    .line 875
    if-ne v9, v2, :cond_36e

    .line 876
    .line 877
    goto/16 :goto_830

    .line 878
    .line 879
    :cond_36e
    :goto_36e
    check-cast v9, Lcom/xuannguyen/cmtoppo/core/IShellBridge;
    :try_end_370
    .catch Ljava/lang/Exception; {:try_start_33a .. :try_end_370} :catch_6a
    .catchall {:try_start_33a .. :try_end_370} :catchall_65

    .line 880
    .line 881
    if-nez v9, :cond_38f

    .line 882
    .line 883
    const/4 v14, 0x0

    .line 884
    invoke-virtual {v12, v14}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setActivationBusy(Z)V

    .line 885
    .line 886
    .line 887
    invoke-virtual {v12, v14}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setActivationPolling(Z)V

    .line 888
    .line 889
    .line 890
    const/4 v15, 0x0

    .line 891
    iput-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 892
    .line 893
    iput-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 894
    .line 895
    iput-object v3, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$2:Ljava/lang/Object;

    .line 896
    .line 897
    const/4 v0, 0x7

    .line 898
    iput-byte v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B

    .line 899
    .line 900
    invoke-virtual {v12, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->refreshUiDiskSnapshot(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 901
    .line 902
    .line 903
    move-result-object v0

    .line 904
    if-ne v0, v2, :cond_38b

    .line 905
    .line 906
    goto/16 :goto_830

    .line 907
    .line 908
    :cond_38b
    :goto_38b
    move-object/from16 v31, v3

    .line 909
    .line 910
    goto/16 :goto_818

    .line 911
    .line 912
    :cond_38f
    const/4 v15, 0x0

    .line 913
    :try_start_390
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 914
    .line 915
    iput-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 916
    .line 917
    const/16 v13, 0x8

    .line 918
    .line 919
    iput-byte v13, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B

    .line 920
    .line 921
    invoke-virtual {v12, v0, v9, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->restoreAccessRecovery(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/IShellBridge;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 922
    .line 923
    .line 924
    move-result-object v9

    .line 925
    if-ne v9, v2, :cond_3a0

    .line 926
    .line 927
    goto/16 :goto_830

    .line 928
    .line 929
    :cond_3a0
    :goto_3a0
    check-cast v9, Ljava/lang/Boolean;

    .line 930
    .line 931
    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    .line 932
    .line 933
    .line 934
    move-result v9

    .line 935
    if-nez v9, :cond_3ae

    .line 936
    .line 937
    invoke-static {v10, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 938
    .line 939
    .line 940
    move-result v9
    :try_end_3ac
    .catch Ljava/lang/Exception; {:try_start_390 .. :try_end_3ac} :catch_6a
    .catchall {:try_start_390 .. :try_end_3ac} :catchall_65

    .line 941
    if-eqz v9, :cond_3b0

    .line 942
    .line 943
    :cond_3ae
    const/4 v14, 0x0

    .line 944
    goto :goto_3b2

    .line 945
    :cond_3b0
    move-object v9, v0

    .line 946
    goto :goto_3cb

    .line 947
    :goto_3b2
    invoke-virtual {v12, v14}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setActivationBusy(Z)V

    .line 948
    .line 949
    .line 950
    invoke-virtual {v12, v14}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setActivationPolling(Z)V

    .line 951
    .line 952
    .line 953
    const/4 v15, 0x0

    .line 954
    iput-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 955
    .line 956
    iput-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 957
    .line 958
    iput-object v3, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$2:Ljava/lang/Object;

    .line 959
    .line 960
    const/16 v0, 0x9

    .line 961
    .line 962
    iput-byte v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B

    .line 963
    .line 964
    invoke-virtual {v12, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->refreshUiDiskSnapshot(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 965
    .line 966
    .line 967
    move-result-object v0

    .line 968
    if-ne v0, v2, :cond_38b

    .line 969
    .line 970
    goto/16 :goto_830

    .line 971
    .line 972
    :goto_3cb
    :try_start_3cb
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/MainViewModel;->accessRecoveryBlocked$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 973
    .line 974
    invoke-virtual {v0}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->getValue()Ljava/lang/Object;

    .line 975
    .line 976
    .line 977
    move-result-object v0

    .line 978
    check-cast v0, Ljava/lang/Boolean;

    .line 979
    .line 980
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 981
    .line 982
    .line 983
    move-result v0
    :try_end_3d7
    .catch Ljava/lang/Exception; {:try_start_3cb .. :try_end_3d7} :catch_75a
    .catchall {:try_start_3cb .. :try_end_3d7} :catchall_65

    .line 984
    if-eqz v0, :cond_3fa

    .line 985
    .line 986
    :try_start_3d9
    const-string v0, "activate"

    .line 987
    .line 988
    filled-new-array {v8, v6, v0, v5, v4}, [Ljava/lang/String;

    .line 989
    .line 990
    .line 991
    move-result-object v0

    .line 992
    invoke-static {v0}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    .line 993
    .line 994
    .line 995
    move-result-object v0

    .line 996
    invoke-interface {v0, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 997
    .line 998
    .line 999
    move-result v0

    .line 1000
    if-nez v0, :cond_3ea

    .line 1001
    .line 1002
    goto :goto_3fa

    .line 1003
    :cond_3ea
    new-instance v0, Lcom/xuannguyen/cmtoppo/UserFacingFailure;

    .line 1004
    .line 1005
    const/4 v14, 0x0

    .line 1006
    new-array v4, v14, [Ljava/lang/Object;

    .line 1007
    .line 1008
    const v5, 0x7f0b0003

    .line 1009
    .line 1010
    .line 1011
    invoke-static {v5, v4}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1012
    .line 1013
    .line 1014
    move-result-object v4

    .line 1015
    invoke-direct {v0, v4}, Lcom/xuannguyen/cmtoppo/UserFacingFailure;-><init>(Lcom/xuannguyen/cmtoppo/UiText;)V

    .line 1016
    .line 1017
    .line 1018
    throw v0
    :try_end_3fa
    .catch Ljava/lang/Exception; {:try_start_3d9 .. :try_end_3fa} :catch_6a
    .catchall {:try_start_3d9 .. :try_end_3fa} :catchall_65

    .line 1019
    :cond_3fa
    :goto_3fa
    :try_start_3fa
    invoke-static {v10, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1020
    .line 1021
    .line 1022
    move-result v0
    :try_end_3fe
    .catch Ljava/lang/Exception; {:try_start_3fa .. :try_end_3fe} :catch_753
    .catchall {:try_start_3fa .. :try_end_3fe} :catchall_65

    .line 1023
    if-eqz v0, :cond_4fb

    .line 1024
    .line 1025
    :try_start_400
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getOffer()Lcom/xuannguyen/cmtoppo/service/ServiceOffer;

    .line 1026
    .line 1027
    .line 1028
    move-result-object v0

    .line 1029
    if-eqz v0, :cond_4f6

    .line 1030
    .line 1031
    iget-boolean v0, v0, Lcom/xuannguyen/cmtoppo/service/ServiceOffer;->accessRecovery:Z

    .line 1032
    .line 1033
    const/4 v13, 0x1

    .line 1034
    if-ne v0, v13, :cond_4f3

    .line 1035
    .line 1036
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()V

    .line 1037
    .line 1038
    .line 1039
    sget-object v0, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 1040
    .line 1041
    new-instance v4, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$3;

    .line 1042
    .line 1043
    const/4 v5, 0x3

    .line 1044
    const/4 v15, 0x0

    .line 1045
    invoke-direct {v4, v12, v15, v5}, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$3;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/coroutines/Continuation;B)V

    .line 1046
    .line 1047
    .line 1048
    iput-object v9, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 1049
    .line 1050
    iput-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 1051
    .line 1052
    const/16 v5, 0xa

    .line 1053
    .line 1054
    iput-byte v5, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B

    .line 1055
    .line 1056
    invoke-static {v0, v4, v1}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1057
    .line 1058
    .line 1059
    move-result-object v0

    .line 1060
    if-ne v0, v2, :cond_427

    .line 1061
    .line 1062
    goto/16 :goto_830

    .line 1063
    .line 1064
    :cond_427
    move-object v4, v9

    .line 1065
    :goto_428
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 1066
    .line 1067
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()V

    .line 1068
    .line 1069
    .line 1070
    sget-object v5, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 1071
    .line 1072
    new-instance v6, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$boundHash$1;

    .line 1073
    .line 1074
    const/4 v15, 0x0

    .line 1075
    invoke-direct {v6, v12, v0, v4, v15}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$boundHash$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lcom/xuannguyen/cmtoppo/core/IShellBridge;Ljava/io/File;Lkotlin/coroutines/Continuation;)V

    .line 1076
    .line 1077
    .line 1078
    iput-object v4, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 1079
    .line 1080
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 1081
    .line 1082
    const/16 v8, 0xb

    .line 1083
    .line 1084
    iput-byte v8, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B

    .line 1085
    .line 1086
    invoke-static {v5, v6, v1}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1087
    .line 1088
    .line 1089
    move-result-object v5

    .line 1090
    if-ne v5, v2, :cond_181

    .line 1091
    .line 1092
    goto/16 :goto_830

    .line 1093
    .line 1094
    :goto_445
    move-object/from16 v17, v5

    .line 1095
    .line 1096
    check-cast v17, Ljava/lang/String;

    .line 1097
    .line 1098
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()V

    .line 1099
    .line 1100
    .line 1101
    sget-object v0, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 1102
    .line 1103
    new-instance v14, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$response$1;

    .line 1104
    .line 1105
    iget-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 1106
    .line 1107
    const/16 v21, 0x0

    .line 1108
    .line 1109
    const/16 v22, 0x0

    .line 1110
    .line 1111
    move-object/from16 v19, v28

    .line 1112
    .line 1113
    invoke-direct/range {v14 .. v22}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$response$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 1114
    .line 1115
    .line 1116
    move-object/from16 v5, v16

    .line 1117
    .line 1118
    move-object/from16 v4, v20

    .line 1119
    .line 1120
    iput-object v5, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 1121
    .line 1122
    iput-object v4, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 1123
    .line 1124
    const/4 v15, 0x0

    .line 1125
    iput-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$2:Ljava/lang/Object;

    .line 1126
    .line 1127
    const/16 v6, 0xc

    .line 1128
    .line 1129
    iput-byte v6, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B

    .line 1130
    .line 1131
    invoke-static {v0, v14, v1}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1132
    .line 1133
    .line 1134
    move-result-object v0

    .line 1135
    if-ne v0, v2, :cond_472

    .line 1136
    .line 1137
    goto/16 :goto_830

    .line 1138
    .line 1139
    :cond_472
    :goto_472
    check-cast v0, Lorg/json/JSONObject;

    .line 1140
    .line 1141
    const-string v6, "kind"

    .line 1142
    .line 1143
    invoke-virtual {v0, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1144
    .line 1145
    .line 1146
    move-result-object v0

    .line 1147
    const-string v6, "enrolled"

    .line 1148
    .line 1149
    invoke-static {v0, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1150
    .line 1151
    .line 1152
    move-result v0

    .line 1153
    if-eqz v0, :cond_4ea

    .line 1154
    .line 1155
    const/4 v15, 0x0

    .line 1156
    iput-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 1157
    .line 1158
    iput-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 1159
    .line 1160
    iput-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$2:Ljava/lang/Object;

    .line 1161
    .line 1162
    const/16 v0, 0xd

    .line 1163
    .line 1164
    iput-byte v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B

    .line 1165
    .line 1166
    invoke-virtual {v12, v5, v4, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->restoreAccessRecovery(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/IShellBridge;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 1167
    .line 1168
    .line 1169
    move-result-object v0

    .line 1170
    if-ne v0, v2, :cond_495

    .line 1171
    .line 1172
    goto/16 :goto_830

    .line 1173
    .line 1174
    :cond_495
    :goto_495
    check-cast v0, Ljava/lang/Boolean;

    .line 1175
    .line 1176
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1177
    .line 1178
    .line 1179
    move-result v0

    .line 1180
    if-eqz v0, :cond_4d7

    .line 1181
    .line 1182
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/MainViewModel;->accessRecoveryBlocked$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 1183
    .line 1184
    invoke-virtual {v0}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->getValue()Ljava/lang/Object;

    .line 1185
    .line 1186
    .line 1187
    move-result-object v0

    .line 1188
    check-cast v0, Ljava/lang/Boolean;

    .line 1189
    .line 1190
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1191
    .line 1192
    .line 1193
    move-result v0
    :try_end_4a9
    .catch Ljava/lang/Exception; {:try_start_400 .. :try_end_4a9} :catch_4e7
    .catchall {:try_start_400 .. :try_end_4a9} :catchall_4e4

    .line 1194
    if-nez v0, :cond_4ae

    .line 1195
    .line 1196
    :try_start_4ab
    invoke-interface/range {v24 .. v24}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;
    :try_end_4ae
    .catch Ljava/lang/Exception; {:try_start_4ab .. :try_end_4ae} :catch_6a
    .catchall {:try_start_4ab .. :try_end_4ae} :catchall_65

    .line 1197
    .line 1198
    .line 1199
    :cond_4ae
    const/4 v14, 0x0

    .line 1200
    invoke-virtual {v12, v14}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setActivationBusy(Z)V

    .line 1201
    .line 1202
    .line 1203
    invoke-virtual {v12, v14}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setActivationPolling(Z)V

    .line 1204
    .line 1205
    .line 1206
    const/4 v15, 0x0

    .line 1207
    iput-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 1208
    .line 1209
    iput-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 1210
    .line 1211
    iput-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$2:Ljava/lang/Object;

    .line 1212
    .line 1213
    iput-object v3, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$4:Lkotlin/Unit;

    .line 1214
    .line 1215
    const/16 v0, 0xe

    .line 1216
    .line 1217
    iput-byte v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B

    .line 1218
    .line 1219
    invoke-virtual {v12, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->refreshUiDiskSnapshot(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1220
    .line 1221
    .line 1222
    move-result-object v0

    .line 1223
    if-ne v0, v2, :cond_38b

    .line 1224
    .line 1225
    goto/16 :goto_830

    .line 1226
    .line 1227
    :goto_4ca
    move-object v4, v12

    .line 1228
    move v5, v14

    .line 1229
    goto/16 :goto_819

    .line 1230
    .line 1231
    :goto_4ce
    move-object/from16 v31, v3

    .line 1232
    .line 1233
    move-object v3, v7

    .line 1234
    move-object v4, v12

    .line 1235
    move v5, v14

    .line 1236
    :goto_4d3
    move-object/from16 v6, v23

    .line 1237
    .line 1238
    goto/16 :goto_771

    .line 1239
    .line 1240
    :cond_4d7
    const/4 v14, 0x0

    .line 1241
    :try_start_4d8
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1242
    .line 1243
    move-object/from16 v4, v29

    .line 1244
    .line 1245
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1246
    .line 1247
    .line 1248
    throw v0

    .line 1249
    :catchall_4e0
    move-exception v0

    .line 1250
    goto :goto_4ca

    .line 1251
    :catch_4e2
    move-exception v0

    .line 1252
    goto :goto_4ce

    .line 1253
    :catchall_4e4
    move-exception v0

    .line 1254
    const/4 v14, 0x0

    .line 1255
    goto :goto_4ca

    .line 1256
    :catch_4e7
    move-exception v0

    .line 1257
    const/4 v14, 0x0

    .line 1258
    goto :goto_4ce

    .line 1259
    :cond_4ea
    move-object/from16 v4, v29

    .line 1260
    .line 1261
    const/4 v14, 0x0

    .line 1262
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1263
    .line 1264
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1265
    .line 1266
    .line 1267
    throw v0
    :try_end_4f3
    .catch Ljava/lang/Exception; {:try_start_4d8 .. :try_end_4f3} :catch_4e2
    .catchall {:try_start_4d8 .. :try_end_4f3} :catchall_4e0

    .line 1268
    :cond_4f3
    :goto_4f3
    move-object/from16 v15, v28

    .line 1269
    .line 1270
    goto :goto_4fe

    .line 1271
    :cond_4f6
    const/4 v13, 0x1

    .line 1272
    goto :goto_4f3

    .line 1273
    :goto_4f8
    move-object/from16 v16, v11

    .line 1274
    .line 1275
    goto :goto_500

    .line 1276
    :cond_4fb
    move-object/from16 v15, v28

    .line 1277
    .line 1278
    const/4 v13, 0x1

    .line 1279
    :goto_4fe
    const/4 v14, 0x0

    .line 1280
    goto :goto_4f8

    .line 1281
    :goto_500
    :try_start_500
    iget-object v11, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;
    :try_end_502
    .catch Lcom/xuannguyen/cmtoppo/service/ServiceFailure; {:try_start_500 .. :try_end_502} :catch_56f
    .catch Ljava/lang/Exception; {:try_start_500 .. :try_end_502} :catch_567
    .catchall {:try_start_500 .. :try_end_502} :catchall_54f

    .line 1282
    .line 1283
    :try_start_502
    iget-wide v13, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$requestStarted:J

    .line 1284
    .line 1285
    iput-object v9, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;
    :try_end_506
    .catch Lcom/xuannguyen/cmtoppo/service/ServiceFailure; {:try_start_502 .. :try_end_506} :catch_56b
    .catch Ljava/lang/Exception; {:try_start_502 .. :try_end_506} :catch_567
    .catchall {:try_start_502 .. :try_end_506} :catchall_54f

    .line 1286
    .line 1287
    move-object/from16 v31, v3

    .line 1288
    .line 1289
    const/4 v3, 0x0

    .line 1290
    :try_start_509
    iput-object v3, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 1291
    .line 1292
    const/16 v3, 0xf

    .line 1293
    .line 1294
    iput-byte v3, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B
    :try_end_50f
    .catch Lcom/xuannguyen/cmtoppo/service/ServiceFailure; {:try_start_509 .. :try_end_50f} :catch_559
    .catch Ljava/lang/Exception; {:try_start_509 .. :try_end_50f} :catch_553
    .catchall {:try_start_509 .. :try_end_50f} :catchall_54f

    .line 1295
    .line 1296
    :try_start_50f
    sget-object v0, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 1297
    .line 1298
    sget-object v0, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;
    :try_end_513
    .catch Lcom/xuannguyen/cmtoppo/service/ServiceFailure; {:try_start_50f .. :try_end_513} :catch_559
    .catch Ljava/lang/Exception; {:try_start_50f .. :try_end_513} :catch_54d
    .catchall {:try_start_50f .. :try_end_513} :catchall_54f

    .line 1299
    .line 1300
    move-object v3, v8

    .line 1301
    :try_start_514
    new-instance v8, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$sendRequest$2;
    :try_end_516
    .catch Lcom/xuannguyen/cmtoppo/service/ServiceFailure; {:try_start_514 .. :try_end_516} :catch_54b
    .catch Ljava/lang/Exception; {:try_start_514 .. :try_end_516} :catch_54d
    .catchall {:try_start_514 .. :try_end_516} :catchall_54f

    .line 1302
    .line 1303
    move-wide/from16 v33, v13

    .line 1304
    .line 1305
    move-object/from16 v13, v16

    .line 1306
    .line 1307
    move-wide/from16 v16, v33

    .line 1308
    .line 1309
    move-object/from16 v14, v18

    .line 1310
    .line 1311
    const/16 v18, 0x0

    .line 1312
    .line 1313
    move-object/from16 p1, v12

    .line 1314
    .line 1315
    move-object/from16 v32, v13

    .line 1316
    .line 1317
    move-object/from16 v12, v22

    .line 1318
    .line 1319
    move-object/from16 v13, v27

    .line 1320
    .line 1321
    move-object/from16 v22, v7

    .line 1322
    .line 1323
    const/4 v7, 0x1

    .line 1324
    :try_start_52b
    invoke-direct/range {v8 .. v18}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$sendRequest$2;-><init>(Ljava/io/File;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)V

    .line 1325
    .line 1326
    .line 1327
    invoke-static {v0, v8, v1}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1328
    .line 1329
    .line 1330
    move-result-object v0

    .line 1331
    if-ne v0, v2, :cond_536

    .line 1332
    .line 1333
    goto/16 :goto_830

    .line 1334
    .line 1335
    :cond_536
    :goto_536
    check-cast v0, Lorg/json/JSONObject;
    :try_end_538
    .catch Lcom/xuannguyen/cmtoppo/service/ServiceFailure; {:try_start_52b .. :try_end_538} :catch_549
    .catch Ljava/lang/Exception; {:try_start_52b .. :try_end_538} :catch_542
    .catchall {:try_start_52b .. :try_end_538} :catchall_53d

    .line 1336
    .line 1337
    move-object/from16 v4, p1

    .line 1338
    .line 1339
    const/4 v5, 0x0

    .line 1340
    goto/16 :goto_699

    .line 1341
    .line 1342
    :catchall_53d
    move-exception v0

    .line 1343
    :goto_53e
    move-object/from16 v4, p1

    .line 1344
    .line 1345
    goto/16 :goto_67

    .line 1346
    .line 1347
    :catch_542
    move-exception v0

    .line 1348
    :goto_543
    move-object/from16 v4, p1

    .line 1349
    .line 1350
    :goto_545
    move-object/from16 v3, v22

    .line 1351
    .line 1352
    goto/16 :goto_6f

    .line 1353
    .line 1354
    :catch_549
    move-exception v0

    .line 1355
    goto :goto_580

    .line 1356
    :catch_54b
    move-exception v0

    .line 1357
    goto :goto_55b

    .line 1358
    :catch_54d
    move-exception v0

    .line 1359
    goto :goto_554

    .line 1360
    :catchall_54f
    move-exception v0

    .line 1361
    move-object/from16 p1, v12

    .line 1362
    .line 1363
    goto :goto_53e

    .line 1364
    :catch_553
    move-exception v0

    .line 1365
    :goto_554
    move-object/from16 v22, v7

    .line 1366
    .line 1367
    move-object/from16 p1, v12

    .line 1368
    .line 1369
    goto :goto_543

    .line 1370
    :catch_559
    move-exception v0

    .line 1371
    :goto_55a
    move-object v3, v8

    .line 1372
    :goto_55b
    move-object/from16 p1, v12

    .line 1373
    .line 1374
    move-object/from16 v32, v16

    .line 1375
    .line 1376
    move-object/from16 v14, v18

    .line 1377
    .line 1378
    move-object/from16 v12, v22

    .line 1379
    .line 1380
    move-object/from16 v13, v27

    .line 1381
    .line 1382
    goto/16 :goto_12b

    .line 1383
    .line 1384
    :catch_567
    move-exception v0

    .line 1385
    move-object/from16 v31, v3

    .line 1386
    .line 1387
    goto :goto_554

    .line 1388
    :catch_56b
    move-exception v0

    .line 1389
    move-object/from16 v31, v3

    .line 1390
    .line 1391
    goto :goto_55a

    .line 1392
    :catch_56f
    move-exception v0

    .line 1393
    move-object/from16 v31, v3

    .line 1394
    .line 1395
    move-object v3, v8

    .line 1396
    move-object/from16 p1, v12

    .line 1397
    .line 1398
    move-object/from16 v32, v16

    .line 1399
    .line 1400
    move-object/from16 v14, v18

    .line 1401
    .line 1402
    move-object/from16 v12, v22

    .line 1403
    .line 1404
    move-object/from16 v22, v7

    .line 1405
    .line 1406
    move v7, v13

    .line 1407
    move-object/from16 v13, v27

    .line 1408
    .line 1409
    :goto_580
    :try_start_580
    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;->code:Ljava/lang/String;

    .line 1410
    .line 1411
    const-string v11, "APP_UPDATE_REQUIRED"

    .line 1412
    .line 1413
    invoke-static {v8, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1414
    .line 1415
    .line 1416
    move-result v8

    .line 1417
    if-eqz v8, :cond_74d

    .line 1418
    .line 1419
    filled-new-array {v3, v6, v5, v4}, [Ljava/lang/String;

    .line 1420
    .line 1421
    .line 1422
    move-result-object v3

    .line 1423
    invoke-static {v3}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    .line 1424
    .line 1425
    .line 1426
    move-result-object v3

    .line 1427
    invoke-interface {v3, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 1428
    .line 1429
    .line 1430
    move-result v3

    .line 1431
    if-eqz v3, :cond_74d

    .line 1432
    .line 1433
    invoke-static {v14}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 1434
    .line 1435
    .line 1436
    move-result v3

    .line 1437
    if-eqz v3, :cond_74d

    .line 1438
    .line 1439
    invoke-virtual/range {p1 .. p1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getAccess()Lcom/xuannguyen/cmtoppo/service/Access;

    .line 1440
    .line 1441
    .line 1442
    move-result-object v3

    .line 1443
    sget-object v4, Lcom/xuannguyen/cmtoppo/service/Access;->None:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 1444
    .line 1445
    if-ne v3, v4, :cond_74d

    .line 1446
    .line 1447
    invoke-virtual/range {p1 .. p1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getServiceReceipt()Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 1448
    .line 1449
    .line 1450
    move-result-object v3

    .line 1451
    if-nez v3, :cond_74d

    .line 1452
    .line 1453
    invoke-virtual/range {p1 .. p1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 1454
    .line 1455
    .line 1456
    move-result-object v3

    .line 1457
    iget-object v3, v3, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;
    :try_end_5b2
    .catch Ljava/lang/Exception; {:try_start_580 .. :try_end_5b2} :catch_749
    .catchall {:try_start_580 .. :try_end_5b2} :catchall_53d

    .line 1458
    .line 1459
    move-object/from16 v4, p1

    .line 1460
    .line 1461
    :try_start_5b4
    iget-boolean v5, v4, Lcom/xuannguyen/cmtoppo/MainViewModel;->ue:Z
    :try_end_5b6
    .catch Ljava/lang/Exception; {:try_start_5b4 .. :try_end_5b6} :catch_744
    .catchall {:try_start_5b4 .. :try_end_5b6} :catchall_5db

    .line 1462
    .line 1463
    if-eqz v5, :cond_5e1

    .line 1464
    .line 1465
    :try_start_5b8
    iget-boolean v5, v4, Lcom/xuannguyen/cmtoppo/MainViewModel;->ueEnvelope:Z

    .line 1466
    .line 1467
    if-eqz v5, :cond_5e1

    .line 1468
    .line 1469
    invoke-virtual {v4}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 1470
    .line 1471
    .line 1472
    move-result-object v5

    .line 1473
    iget-object v5, v5, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 1474
    .line 1475
    iput-object v9, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 1476
    .line 1477
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 1478
    .line 1479
    iput-object v3, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$2:Ljava/lang/Object;

    .line 1480
    .line 1481
    const/16 v6, 0x10

    .line 1482
    .line 1483
    iput-byte v6, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B

    .line 1484
    .line 1485
    invoke-virtual {v4, v5, v7, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->ensureFullRuntimeFor(Ljava/lang/String;ZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 1486
    .line 1487
    .line 1488
    move-result-object v5
    :try_end_5d0
    .catch Ljava/lang/Exception; {:try_start_5b8 .. :try_end_5d0} :catch_5de
    .catchall {:try_start_5b8 .. :try_end_5d0} :catchall_5db

    .line 1489
    if-ne v5, v2, :cond_5d4

    .line 1490
    .line 1491
    goto/16 :goto_830

    .line 1492
    .line 1493
    :cond_5d4
    move-object v5, v3

    .line 1494
    move-object v3, v0

    .line 1495
    move-object v0, v5

    .line 1496
    move-object v5, v9

    .line 1497
    :goto_5d8
    move-object v9, v5

    .line 1498
    const/4 v5, 0x0

    .line 1499
    goto :goto_5f9

    .line 1500
    :catchall_5db
    move-exception v0

    .line 1501
    goto/16 :goto_67

    .line 1502
    .line 1503
    :catch_5de
    move-exception v0

    .line 1504
    goto/16 :goto_545

    .line 1505
    .line 1506
    :cond_5e1
    :try_start_5e1
    iput-object v9, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 1507
    .line 1508
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 1509
    .line 1510
    iput-object v3, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$2:Ljava/lang/Object;

    .line 1511
    .line 1512
    const/16 v5, 0x11

    .line 1513
    .line 1514
    iput-byte v5, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B
    :try_end_5eb
    .catch Ljava/lang/Exception; {:try_start_5e1 .. :try_end_5eb} :catch_744
    .catchall {:try_start_5e1 .. :try_end_5eb} :catchall_5db

    .line 1515
    .line 1516
    const/4 v5, 0x0

    .line 1517
    :try_start_5ec
    invoke-virtual {v4, v5, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->refreshRuntimeCatalog(ZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 1518
    .line 1519
    .line 1520
    move-result-object v6

    .line 1521
    if-ne v6, v2, :cond_5f4

    .line 1522
    .line 1523
    goto/16 :goto_830

    .line 1524
    .line 1525
    :cond_5f4
    move-object/from16 v33, v3

    .line 1526
    .line 1527
    move-object v3, v0

    .line 1528
    move-object/from16 v0, v33

    .line 1529
    .line 1530
    :goto_5f9
    iget-boolean v6, v4, Lcom/xuannguyen/cmtoppo/MainViewModel;->ue:Z
    :try_end_5fb
    .catch Ljava/lang/Exception; {:try_start_5ec .. :try_end_5fb} :catch_73d
    .catchall {:try_start_5ec .. :try_end_5fb} :catchall_630

    .line 1531
    .line 1532
    if-eqz v6, :cond_638

    .line 1533
    .line 1534
    :try_start_5fd
    invoke-virtual {v4}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 1535
    .line 1536
    .line 1537
    move-result-object v6

    .line 1538
    iget-object v6, v6, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 1539
    .line 1540
    invoke-static {v6, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1541
    .line 1542
    .line 1543
    move-result v0

    .line 1544
    if-nez v0, :cond_638

    .line 1545
    .line 1546
    iget-object v11, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 1547
    .line 1548
    iget-wide v6, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$requestStarted:J

    .line 1549
    .line 1550
    iput-object v9, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 1551
    .line 1552
    const/4 v3, 0x0

    .line 1553
    iput-object v3, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 1554
    .line 1555
    iput-object v3, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$2:Ljava/lang/Object;

    .line 1556
    .line 1557
    const/16 v0, 0x12

    .line 1558
    .line 1559
    iput-byte v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B

    .line 1560
    .line 1561
    sget-object v0, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 1562
    .line 1563
    sget-object v0, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 1564
    .line 1565
    new-instance v8, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$sendRequest$2;

    .line 1566
    .line 1567
    const/16 v18, 0x0

    .line 1568
    .line 1569
    move-wide/from16 v16, v6

    .line 1570
    .line 1571
    invoke-direct/range {v8 .. v18}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$sendRequest$2;-><init>(Ljava/io/File;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)V

    .line 1572
    .line 1573
    .line 1574
    invoke-static {v0, v8, v1}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1575
    .line 1576
    .line 1577
    move-result-object v0

    .line 1578
    if-ne v0, v2, :cond_62d

    .line 1579
    .line 1580
    goto/16 :goto_830

    .line 1581
    .line 1582
    :cond_62d
    :goto_62d
    check-cast v0, Lorg/json/JSONObject;
    :try_end_62f
    .catch Ljava/lang/Exception; {:try_start_5fd .. :try_end_62f} :catch_633
    .catchall {:try_start_5fd .. :try_end_62f} :catchall_630

    .line 1583
    .line 1584
    goto :goto_699

    .line 1585
    :catchall_630
    move-exception v0

    .line 1586
    goto/16 :goto_819

    .line 1587
    .line 1588
    :catch_633
    move-exception v0

    .line 1589
    move-object/from16 v3, v22

    .line 1590
    .line 1591
    goto/16 :goto_4d3

    .line 1592
    .line 1593
    :cond_638
    :try_start_638
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()V

    .line 1594
    .line 1595
    .line 1596
    sget-object v0, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 1597
    .line 1598
    new-instance v6, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$3;

    .line 1599
    .line 1600
    const/4 v8, 0x4

    .line 1601
    const/4 v11, 0x0

    .line 1602
    invoke-direct {v6, v4, v11, v8}, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$3;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/coroutines/Continuation;B)V

    .line 1603
    .line 1604
    .line 1605
    iput-object v9, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 1606
    .line 1607
    iput-object v3, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 1608
    .line 1609
    iput-object v11, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$2:Ljava/lang/Object;

    .line 1610
    .line 1611
    const/16 v8, 0x13

    .line 1612
    .line 1613
    iput-byte v8, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B

    .line 1614
    .line 1615
    invoke-static {v0, v6, v1}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1616
    .line 1617
    .line 1618
    move-result-object v0

    .line 1619
    if-ne v0, v2, :cond_656

    .line 1620
    .line 1621
    goto/16 :goto_830

    .line 1622
    .line 1623
    :cond_656
    :goto_656
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 1624
    .line 1625
    iput-object v9, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 1626
    .line 1627
    iput-object v3, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 1628
    .line 1629
    const/4 v11, 0x0

    .line 1630
    iput-object v11, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$2:Ljava/lang/Object;

    .line 1631
    .line 1632
    const/16 v6, 0x14

    .line 1633
    .line 1634
    iput-byte v6, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B

    .line 1635
    .line 1636
    invoke-virtual {v4, v0, v7, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->updatePreloadSession(Lcom/xuannguyen/cmtoppo/core/IShellBridge;ZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 1637
    .line 1638
    .line 1639
    move-result-object v0

    .line 1640
    if-ne v0, v2, :cond_66b

    .line 1641
    .line 1642
    goto/16 :goto_830

    .line 1643
    .line 1644
    :cond_66b
    :goto_66b
    check-cast v0, Ljava/lang/Boolean;

    .line 1645
    .line 1646
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1647
    .line 1648
    .line 1649
    move-result v0

    .line 1650
    if-eqz v0, :cond_741

    .line 1651
    .line 1652
    iget-object v11, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 1653
    .line 1654
    iget-wide v6, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$requestStarted:J

    .line 1655
    .line 1656
    iput-object v9, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 1657
    .line 1658
    const/4 v3, 0x0

    .line 1659
    iput-object v3, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 1660
    .line 1661
    iput-object v3, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$2:Ljava/lang/Object;

    .line 1662
    .line 1663
    const/16 v0, 0x15

    .line 1664
    .line 1665
    iput-byte v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B

    .line 1666
    .line 1667
    sget-object v0, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 1668
    .line 1669
    sget-object v0, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 1670
    .line 1671
    new-instance v8, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$sendRequest$2;

    .line 1672
    .line 1673
    const/16 v18, 0x0

    .line 1674
    .line 1675
    move-wide/from16 v16, v6

    .line 1676
    .line 1677
    invoke-direct/range {v8 .. v18}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$sendRequest$2;-><init>(Ljava/io/File;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)V

    .line 1678
    .line 1679
    .line 1680
    invoke-static {v0, v8, v1}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1681
    .line 1682
    .line 1683
    move-result-object v0

    .line 1684
    if-ne v0, v2, :cond_697

    .line 1685
    .line 1686
    goto/16 :goto_830

    .line 1687
    .line 1688
    :cond_697
    :goto_697
    check-cast v0, Lorg/json/JSONObject;

    .line 1689
    .line 1690
    :goto_699
    const-string v3, "renewedFrom"

    .line 1691
    .line 1692
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 1693
    .line 1694
    .line 1695
    move-result-object v12

    .line 1696
    invoke-virtual {v4}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getServiceReceipt()Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 1697
    .line 1698
    .line 1699
    move-result-object v3
    :try_end_6a3
    .catch Ljava/lang/Exception; {:try_start_638 .. :try_end_6a3} :catch_73d
    .catchall {:try_start_638 .. :try_end_6a3} :catchall_630

    .line 1700
    if-eqz v3, :cond_6a8

    .line 1701
    .line 1702
    :try_start_6a5
    iget-object v3, v3, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->orderId:Ljava/lang/String;
    :try_end_6a7
    .catch Ljava/lang/Exception; {:try_start_6a5 .. :try_end_6a7} :catch_633
    .catchall {:try_start_6a5 .. :try_end_6a7} :catchall_630

    .line 1703
    .line 1704
    goto :goto_6a9

    .line 1705
    :cond_6a8
    const/4 v3, 0x0

    .line 1706
    :goto_6a9
    :try_start_6a9
    invoke-static {v12, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1707
    .line 1708
    .line 1709
    move-result v3
    :try_end_6ad
    .catch Ljava/lang/Exception; {:try_start_6a9 .. :try_end_6ad} :catch_73d
    .catchall {:try_start_6a9 .. :try_end_6ad} :catchall_630

    .line 1710
    if-eqz v3, :cond_6b0

    .line 1711
    .line 1712
    goto :goto_6b1

    .line 1713
    :cond_6b0
    const/4 v12, 0x0

    .line 1714
    :goto_6b1
    if-eqz v12, :cond_6b8

    .line 1715
    .line 1716
    :try_start_6b3
    invoke-static {v9, v12}, Landroidx/core/os/BundleKt;->read(Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;

    .line 1717
    .line 1718
    .line 1719
    move-result-object v12
    :try_end_6b7
    .catch Ljava/lang/Exception; {:try_start_6b3 .. :try_end_6b7} :catch_633
    .catchall {:try_start_6b3 .. :try_end_6b7} :catchall_630

    .line 1720
    goto :goto_6b9

    .line 1721
    :cond_6b8
    const/4 v12, 0x0

    .line 1722
    :goto_6b9
    :try_start_6b9
    const-string v3, "orderId"

    .line 1723
    .line 1724
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1725
    .line 1726
    .line 1727
    move-result-object v3

    .line 1728
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1729
    .line 1730
    .line 1731
    move-object/from16 v13, v32

    .line 1732
    .line 1733
    invoke-static {v10, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1734
    .line 1735
    .line 1736
    move-result v6

    .line 1737
    if-eqz v6, :cond_6cb

    .line 1738
    .line 1739
    goto :goto_6cc

    .line 1740
    :cond_6cb
    const/4 v15, 0x0

    .line 1741
    :goto_6cc
    if-nez v15, :cond_6cf

    .line 1742
    .line 1743
    goto :goto_6d0

    .line 1744
    :cond_6cf
    move-object v12, v15

    .line 1745
    :goto_6d0
    invoke-static {v9, v3, v12}, Landroidx/core/os/BundleKt;->bind(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)V

    .line 1746
    .line 1747
    .line 1748
    invoke-static {v9, v0}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->save(Ljava/io/File;Lorg/json/JSONObject;)V

    .line 1749
    .line 1750
    .line 1751
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$Companion;->parse(Lorg/json/JSONObject;)Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 1752
    .line 1753
    .line 1754
    move-result-object v0

    .line 1755
    invoke-virtual {v4, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setServiceReceipt(Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;)V

    .line 1756
    .line 1757
    .line 1758
    invoke-virtual {v4}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getServiceReceipt()Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 1759
    .line 1760
    .line 1761
    move-result-object v0

    .line 1762
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1763
    .line 1764
    .line 1765
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->state:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 1766
    .line 1767
    invoke-virtual {v4, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setAccess(Lcom/xuannguyen/cmtoppo/service/Access;)V

    .line 1768
    .line 1769
    .line 1770
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1771
    .line 1772
    .line 1773
    move-result-wide v6

    .line 1774
    invoke-virtual {v4, v6, v7}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setPaymentCheckedAt(J)V

    .line 1775
    .line 1776
    .line 1777
    new-instance v0, Lcom/xuannguyen/cmtoppo/UiText;

    .line 1778
    .line 1779
    const/16 v3, 0xf

    .line 1780
    .line 1781
    const/4 v15, 0x0

    .line 1782
    invoke-direct {v0, v5, v15, v15, v3}, Lcom/xuannguyen/cmtoppo/UiText;-><init>(ILjava/util/List;Ljava/lang/String;I)V

    .line 1783
    .line 1784
    .line 1785
    sget-object v3, Lcom/xuannguyen/cmtoppo/ErrorSource;->Payment:Lcom/xuannguyen/cmtoppo/ErrorSource;
    :try_end_6fa
    .catch Ljava/lang/Exception; {:try_start_6b9 .. :try_end_6fa} :catch_73d
    .catchall {:try_start_6b9 .. :try_end_6fa} :catchall_630

    .line 1786
    .line 1787
    move-object/from16 v6, v23

    .line 1788
    .line 1789
    :try_start_6fc
    invoke-virtual {v4, v3, v0, v6}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setError(Lcom/xuannguyen/cmtoppo/ErrorSource;Lcom/xuannguyen/cmtoppo/UiText;Ljava/lang/String;)V

    .line 1790
    .line 1791
    .line 1792
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 1793
    .line 1794
    iget-wide v7, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$requestStarted:J

    .line 1795
    .line 1796
    const-string v30, "saved"
    :try_end_705
    .catch Ljava/lang/Exception; {:try_start_6fc .. :try_end_705} :catch_71c
    .catchall {:try_start_6fc .. :try_end_705} :catchall_630

    .line 1797
    .line 1798
    move-object/from16 v26, v0

    .line 1799
    .line 1800
    move-wide/from16 v27, v7

    .line 1801
    .line 1802
    move-object/from16 v29, v9

    .line 1803
    .line 1804
    move-object/from16 v25, v10

    .line 1805
    .line 1806
    :try_start_70d
    invoke-static/range {v25 .. v30}, Lcom/xuannguyen/cmtoppo/MainViewModel;->activate$traceRequest(Ljava/lang/String;Lcom/xuannguyen/cmtoppo/MainViewModel;JLjava/io/File;Ljava/lang/String;)V
    :try_end_710
    .catch Ljava/lang/Exception; {:try_start_70d .. :try_end_710} :catch_739
    .catchall {:try_start_70d .. :try_end_710} :catchall_630

    .line 1807
    .line 1808
    .line 1809
    move-object/from16 v10, v25

    .line 1810
    .line 1811
    :try_start_712
    invoke-static {v10, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1812
    .line 1813
    .line 1814
    move-result v0

    .line 1815
    if-eqz v0, :cond_720

    .line 1816
    .line 1817
    invoke-interface/range {v24 .. v24}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;
    :try_end_71b
    .catch Ljava/lang/Exception; {:try_start_712 .. :try_end_71b} :catch_71c
    .catchall {:try_start_712 .. :try_end_71b} :catchall_630

    .line 1818
    .line 1819
    .line 1820
    goto :goto_720

    .line 1821
    :catch_71c
    move-exception v0

    .line 1822
    :goto_71d
    move-object/from16 v3, v22

    .line 1823
    .line 1824
    goto :goto_771

    .line 1825
    :cond_720
    :goto_720
    invoke-virtual {v4, v5}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setActivationBusy(Z)V

    .line 1826
    .line 1827
    .line 1828
    invoke-virtual {v4, v5}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setActivationPolling(Z)V

    .line 1829
    .line 1830
    .line 1831
    const/4 v15, 0x0

    .line 1832
    iput-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 1833
    .line 1834
    iput-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 1835
    .line 1836
    iput-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$2:Ljava/lang/Object;

    .line 1837
    .line 1838
    const/16 v0, 0x16

    .line 1839
    .line 1840
    iput-byte v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B

    .line 1841
    .line 1842
    invoke-virtual {v4, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->refreshUiDiskSnapshot(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1843
    .line 1844
    .line 1845
    move-result-object v0

    .line 1846
    if-ne v0, v2, :cond_818

    .line 1847
    .line 1848
    goto/16 :goto_830

    .line 1849
    .line 1850
    :catch_739
    move-exception v0

    .line 1851
    move-object/from16 v10, v25

    .line 1852
    .line 1853
    goto :goto_71d

    .line 1854
    :catch_73d
    move-exception v0

    .line 1855
    move-object/from16 v6, v23

    .line 1856
    .line 1857
    goto :goto_71d

    .line 1858
    :cond_741
    move-object/from16 v6, v23

    .line 1859
    .line 1860
    :try_start_743
    throw v3

    .line 1861
    :catch_744
    move-exception v0

    .line 1862
    :goto_745
    move-object/from16 v6, v23

    .line 1863
    .line 1864
    const/4 v5, 0x0

    .line 1865
    goto :goto_71d

    .line 1866
    :catch_749
    move-exception v0

    .line 1867
    move-object/from16 v4, p1

    .line 1868
    .line 1869
    goto :goto_745

    .line 1870
    :cond_74d
    move-object/from16 v4, p1

    .line 1871
    .line 1872
    move-object/from16 v6, v23

    .line 1873
    .line 1874
    const/4 v5, 0x0

    .line 1875
    throw v0

    .line 1876
    :catch_753
    move-exception v0

    .line 1877
    move-object/from16 v31, v3

    .line 1878
    .line 1879
    move-object/from16 v22, v7

    .line 1880
    .line 1881
    move-object v4, v12

    .line 1882
    goto :goto_745

    .line 1883
    :catch_75a
    move-exception v0

    .line 1884
    move-object/from16 v31, v3

    .line 1885
    .line 1886
    move-object/from16 v22, v7

    .line 1887
    .line 1888
    move-object v4, v12

    .line 1889
    goto :goto_745

    .line 1890
    :cond_761
    move-object/from16 v31, v3

    .line 1891
    .line 1892
    move-object/from16 v22, v7

    .line 1893
    .line 1894
    move-object v4, v12

    .line 1895
    move-object/from16 v6, v23

    .line 1896
    .line 1897
    const/4 v5, 0x0

    .line 1898
    const-string v0, "Required value was null."

    .line 1899
    .line 1900
    new-instance v3, Ljava/lang/IllegalStateException;

    .line 1901
    .line 1902
    invoke-direct {v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1903
    .line 1904
    .line 1905
    throw v3
    :try_end_771
    .catch Ljava/lang/Exception; {:try_start_743 .. :try_end_771} :catch_71c
    .catchall {:try_start_743 .. :try_end_771} :catchall_630

    .line 1906
    :goto_771
    :try_start_771
    invoke-static {v10, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1907
    .line 1908
    .line 1909
    move-result v3
    :try_end_775
    .catchall {:try_start_771 .. :try_end_775} :catchall_630

    .line 1910
    const-string v7, "complete"

    .line 1911
    .line 1912
    if-eqz v3, :cond_7ae

    .line 1913
    .line 1914
    :try_start_779
    instance-of v3, v0, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;

    .line 1915
    .line 1916
    if-eqz v3, :cond_78f

    .line 1917
    .line 1918
    move-object v3, v0

    .line 1919
    check-cast v3, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;

    .line 1920
    .line 1921
    iget-object v3, v3, Lcom/xuannguyen/cmtoppo/service/ServiceFailure;->code:Ljava/lang/String;

    .line 1922
    .line 1923
    const-string v8, "PROOF_INVALID"

    .line 1924
    .line 1925
    invoke-static {v3, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1926
    .line 1927
    .line 1928
    move-result v3

    .line 1929
    if-eqz v3, :cond_78f

    .line 1930
    .line 1931
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->userText(Ljava/lang/Throwable;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1932
    .line 1933
    .line 1934
    move-result-object v0

    .line 1935
    goto :goto_7a5

    .line 1936
    :cond_78f
    new-array v3, v5, [Ljava/lang/Object;

    .line 1937
    .line 1938
    const v8, 0x7f0b02b7

    .line 1939
    .line 1940
    .line 1941
    invoke-static {v8, v3}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1942
    .line 1943
    .line 1944
    move-result-object v11

    .line 1945
    invoke-static {v0}, Lkotlin/TuplesKt;->stackTraceToString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 1946
    .line 1947
    .line 1948
    move-result-object v14

    .line 1949
    const/4 v15, 0x0

    .line 1950
    const/16 v16, 0xb

    .line 1951
    .line 1952
    const/4 v12, 0x0

    .line 1953
    const/4 v13, 0x0

    .line 1954
    invoke-static/range {v11 .. v16}, Lcom/xuannguyen/cmtoppo/UiText;->copy$default(Lcom/xuannguyen/cmtoppo/UiText;ILjava/util/List;Ljava/lang/String;Ljava/util/Map;I)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1955
    .line 1956
    .line 1957
    move-result-object v0

    .line 1958
    :goto_7a5
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1959
    .line 1960
    .line 1961
    sget-object v3, Lcom/xuannguyen/cmtoppo/ErrorSource;->Payment:Lcom/xuannguyen/cmtoppo/ErrorSource;

    .line 1962
    .line 1963
    invoke-virtual {v4, v3, v0, v6}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setError(Lcom/xuannguyen/cmtoppo/ErrorSource;Lcom/xuannguyen/cmtoppo/UiText;Ljava/lang/String;)V

    .line 1964
    .line 1965
    .line 1966
    goto :goto_7f8

    .line 1967
    :cond_7ae
    invoke-static {v10, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1968
    .line 1969
    .line 1970
    move-result v3

    .line 1971
    if-eqz v3, :cond_7f1

    .line 1972
    .line 1973
    iget-boolean v3, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->$manual:Z

    .line 1974
    .line 1975
    if-nez v3, :cond_7f1

    .line 1976
    .line 1977
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1978
    .line 1979
    .line 1980
    move-result-object v3

    .line 1981
    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 1982
    .line 1983
    .line 1984
    move-result-object v3

    .line 1985
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/ErrorReport;->files:Ljava/util/List;

    .line 1986
    .line 1987
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1988
    .line 1989
    .line 1990
    move-result-object v0

    .line 1991
    if-nez v0, :cond_7ca

    .line 1992
    .line 1993
    const-string v0, ""

    .line 1994
    .line 1995
    :cond_7ca
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/ErrorReport;->redact$app(Ljava/lang/String;)Ljava/lang/String;

    .line 1996
    .line 1997
    .line 1998
    move-result-object v0

    .line 1999
    const/16 v6, 0xf0

    .line 2000
    .line 2001
    invoke-static {v6, v0}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    .line 2002
    .line 2003
    .line 2004
    move-result-object v0

    .line 2005
    new-instance v6, Ljava/lang/StringBuilder;

    .line 2006
    .line 2007
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 2008
    .line 2009
    .line 2010
    const-string v8, "AUTO_COMPLETE_DEFERRED "

    .line 2011
    .line 2012
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2013
    .line 2014
    .line 2015
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2016
    .line 2017
    .line 2018
    const-string v3, ": "

    .line 2019
    .line 2020
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2021
    .line 2022
    .line 2023
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2024
    .line 2025
    .line 2026
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2027
    .line 2028
    .line 2029
    move-result-object v0

    .line 2030
    invoke-virtual {v4, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V

    .line 2031
    .line 2032
    .line 2033
    goto :goto_7f8

    .line 2034
    :cond_7f1
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->userText(Ljava/lang/Throwable;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 2035
    .line 2036
    .line 2037
    move-result-object v0

    .line 2038
    invoke-virtual {v4, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setError(Lcom/xuannguyen/cmtoppo/UiText;)V

    .line 2039
    .line 2040
    .line 2041
    :goto_7f8
    invoke-static {v10, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2042
    .line 2043
    .line 2044
    move-result v0

    .line 2045
    if-eqz v0, :cond_800

    .line 2046
    .line 2047
    iput-boolean v5, v4, Lcom/xuannguyen/cmtoppo/MainViewModel;->completionReported:Z
    :try_end_800
    .catchall {:try_start_779 .. :try_end_800} :catchall_630

    .line 2048
    .line 2049
    :cond_800
    invoke-virtual {v4, v5}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setActivationBusy(Z)V

    .line 2050
    .line 2051
    .line 2052
    invoke-virtual {v4, v5}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setActivationPolling(Z)V

    .line 2053
    .line 2054
    .line 2055
    const/4 v15, 0x0

    .line 2056
    iput-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 2057
    .line 2058
    iput-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 2059
    .line 2060
    iput-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$2:Ljava/lang/Object;

    .line 2061
    .line 2062
    const/16 v0, 0x17

    .line 2063
    .line 2064
    iput-byte v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B

    .line 2065
    .line 2066
    invoke-virtual {v4, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->refreshUiDiskSnapshot(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2067
    .line 2068
    .line 2069
    move-result-object v0

    .line 2070
    if-ne v0, v2, :cond_818

    .line 2071
    .line 2072
    goto :goto_830

    .line 2073
    :cond_818
    :goto_818
    return-object v31

    .line 2074
    :goto_819
    invoke-virtual {v4, v5}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setActivationBusy(Z)V

    .line 2075
    .line 2076
    .line 2077
    invoke-virtual {v4, v5}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setActivationPolling(Z)V

    .line 2078
    .line 2079
    .line 2080
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$0:Ljava/io/Serializable;

    .line 2081
    .line 2082
    const/4 v15, 0x0

    .line 2083
    iput-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$1:Ljava/lang/Object;

    .line 2084
    .line 2085
    iput-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->L$2:Ljava/lang/Object;

    .line 2086
    .line 2087
    const/16 v3, 0x18

    .line 2088
    .line 2089
    iput-byte v3, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4;->label:B

    .line 2090
    .line 2091
    invoke-virtual {v4, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->refreshUiDiskSnapshot(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2092
    .line 2093
    .line 2094
    move-result-object v1

    .line 2095
    if-ne v1, v2, :cond_831

    .line 2096
    .line 2097
    :goto_830
    return-object v2

    .line 2098
    :cond_831
    :goto_831
    throw v0

    .line 2099
    :pswitch_data_832
    .packed-switch 0x0
        :pswitch_216
        :pswitch_212
        :pswitch_204
        :pswitch_1f3
        :pswitch_1e0
        :pswitch_1c8
        :pswitch_1b5
        :pswitch_199
        :pswitch_19e
        :pswitch_199
        :pswitch_187
        :pswitch_16e
        :pswitch_157
        :pswitch_142
        :pswitch_130
        :pswitch_109
        :pswitch_ed
        :pswitch_cf
        :pswitch_b3
        :pswitch_93
        :pswitch_74
        :pswitch_49
        :pswitch_44
        :pswitch_44
        :pswitch_3b
    .end packed-switch
.end method
