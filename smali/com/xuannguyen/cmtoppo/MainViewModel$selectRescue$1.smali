###### Class com.xuannguyen.cmtoppo.MainViewModel$selectRescue$1 (com.xuannguyen.cmtoppo.MainViewModel$selectRescue$1)
.class public final Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic $enabled:Z

.field public final synthetic $j:Ljava/io/File;

.field public synthetic L$0:Ljava/lang/Object;

.field public L$1:Ljava/lang/Object;

.field public L$2:Lcom/xuannguyen/cmtoppo/MainViewModel;

.field public label:B

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;ZLkotlin/coroutines/Continuation;)V
    .registers 5

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->$j:Ljava/io/File;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->$enabled:Z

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
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->$j:Ljava/io/File;

    .line 4
    .line 5
    iget-boolean v2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->$enabled:Z

    .line 6
    .line 7
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;ZLkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->L$0:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 15

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->L$0:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lkotlinx/coroutines/CoroutineScope;

    .line 4
    .line 5
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 6
    .line 7
    iget-byte v2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->label:B

    .line 8
    .line 9
    const/4 v3, 0x7

    .line 10
    const/4 v4, 0x4

    .line 11
    const/4 v5, 0x3

    .line 12
    const/4 v6, 0x2

    .line 13
    const/4 v7, 0x1

    .line 14
    iget-object v8, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->$j:Ljava/io/File;

    .line 15
    .line 16
    const/4 v9, 0x0

    .line 17
    const/4 v10, 0x0

    .line 18
    iget-object v11, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 19
    .line 20
    if-eqz v2, :cond_41

    .line 21
    .line 22
    if-eq v2, v7, :cond_37

    .line 23
    .line 24
    if-eq v2, v6, :cond_2e

    .line 25
    .line 26
    if-eq v2, v5, :cond_2e

    .line 27
    .line 28
    if-eq v2, v4, :cond_23

    .line 29
    .line 30
    const-string p0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 31
    .line 32
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return-object v10

    .line 36
    :cond_23
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->L$2:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 37
    .line 38
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->L$1:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Ljava/lang/Throwable;

    .line 41
    .line 42
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto/16 :goto_154

    .line 46
    .line 47
    :cond_2e
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->L$1:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 50
    .line 51
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_af

    .line 55
    .line 56
    :cond_37
    :try_start_37
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_3a
    .catch Ljava/lang/Exception; {:try_start_37 .. :try_end_3a} :catch_3e
    .catchall {:try_start_37 .. :try_end_3a} :catchall_3b

    .line 57
    .line 58
    .line 59
    goto :goto_5b

    .line 60
    :catchall_3b
    move-exception p1

    .line 61
    goto/16 :goto_10f

    .line 62
    .line 63
    :catch_3e
    move-exception p1

    .line 64
    goto/16 :goto_bd

    .line 65
    .line 66
    :cond_41
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :try_start_44
    sget-object p1, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 70
    .line 71
    sget-object p1, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 72
    .line 73
    new-instance v2, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;

    .line 74
    .line 75
    iget-boolean v12, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->$enabled:Z

    .line 76
    .line 77
    invoke-direct {v2, v11, v8, v12, v10}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;ZLkotlin/coroutines/Continuation;)V

    .line 78
    .line 79
    .line 80
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->L$0:Ljava/lang/Object;

    .line 81
    .line 82
    iput-byte v7, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->label:B

    .line 83
    .line 84
    invoke-static {p1, v2, p0}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    if-ne p1, v1, :cond_5b

    .line 89
    .line 90
    goto/16 :goto_14f

    .line 91
    .line 92
    :cond_5b
    :goto_5b
    new-array p1, v9, [Ljava/lang/Object;

    .line 93
    .line 94
    const v0, 0x7f0b067a

    .line 95
    .line 96
    .line 97
    invoke-static {v0, p1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-virtual {v11, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setStatus(Lcom/xuannguyen/cmtoppo/UiText;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v11}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getStatus()Lcom/xuannguyen/cmtoppo/UiText;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {v11, p1, v9}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Lcom/xuannguyen/cmtoppo/UiText;Z)V
    :try_end_6e
    .catch Ljava/lang/Exception; {:try_start_44 .. :try_end_6e} :catch_3e
    .catchall {:try_start_44 .. :try_end_6e} :catchall_3b

    .line 109
    .line 110
    .line 111
    :try_start_6e
    sget-object p1, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 112
    .line 113
    invoke-virtual {v11}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-static {p1, v8}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->rescueSetupHash(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    if-eqz p1, :cond_7b

    .line 122
    .line 123
    goto :goto_7c

    .line 124
    :cond_7b
    move v7, v9

    .line 125
    :goto_7c
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 126
    .line 127
    .line 128
    move-result-object p1
    :try_end_80
    .catchall {:try_start_6e .. :try_end_80} :catchall_81

    .line 129
    goto :goto_86

    .line 130
    :catchall_81
    move-exception p1

    .line 131
    invoke-static {p1}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    :goto_86
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 136
    .line 137
    instance-of v2, p1, Lkotlin/Result$Failure;

    .line 138
    .line 139
    if-eqz v2, :cond_8d

    .line 140
    .line 141
    move-object p1, v0

    .line 142
    :cond_8d
    check-cast p1, Ljava/lang/Boolean;

    .line 143
    .line 144
    iget-object v0, v11, Lcom/xuannguyen/cmtoppo/MainViewModel;->rescueEnabled$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 145
    .line 146
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v11}, Lcom/xuannguyen/cmtoppo/MainViewModel;->invalidatePackageReadyCache()V

    .line 150
    .line 151
    .line 152
    sget-object p1, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 153
    .line 154
    sget-object p1, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 155
    .line 156
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$12;

    .line 157
    .line 158
    invoke-direct {v0, v11, v8, v10, v3}, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$12;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lkotlin/coroutines/Continuation;B)V

    .line 159
    .line 160
    .line 161
    iput-object v10, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->L$0:Ljava/lang/Object;

    .line 162
    .line 163
    iput-object v11, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->L$1:Ljava/lang/Object;

    .line 164
    .line 165
    iput-byte v6, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->label:B

    .line 166
    .line 167
    invoke-static {p1, v0, p0}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    if-ne p1, v1, :cond_ae

    .line 172
    .line 173
    goto/16 :goto_14f

    .line 174
    .line 175
    :cond_ae
    move-object p0, v11

    .line 176
    :goto_af
    check-cast p1, Ljava/lang/Boolean;

    .line 177
    .line 178
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 179
    .line 180
    .line 181
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel;->packageReady$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 182
    .line 183
    invoke-virtual {p0, p1}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v11, v9}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setOperationBusy(Z)V

    .line 187
    .line 188
    .line 189
    goto :goto_103

    .line 190
    :goto_bd
    :try_start_bd
    invoke-static {p1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->userText(Ljava/lang/Throwable;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    invoke-virtual {v11, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setError(Lcom/xuannguyen/cmtoppo/UiText;)V
    :try_end_c4
    .catchall {:try_start_bd .. :try_end_c4} :catchall_3b

    .line 195
    .line 196
    .line 197
    :try_start_c4
    sget-object p1, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 198
    .line 199
    invoke-virtual {v11}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    invoke-static {p1, v8}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->rescueSetupHash(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    if-eqz p1, :cond_d1

    .line 208
    .line 209
    goto :goto_d2

    .line 210
    :cond_d1
    move v7, v9

    .line 211
    :goto_d2
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 212
    .line 213
    .line 214
    move-result-object p1
    :try_end_d6
    .catchall {:try_start_c4 .. :try_end_d6} :catchall_d7

    .line 215
    goto :goto_dc

    .line 216
    :catchall_d7
    move-exception p1

    .line 217
    invoke-static {p1}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    :goto_dc
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 222
    .line 223
    instance-of v2, p1, Lkotlin/Result$Failure;

    .line 224
    .line 225
    if-eqz v2, :cond_e3

    .line 226
    .line 227
    move-object p1, v0

    .line 228
    :cond_e3
    check-cast p1, Ljava/lang/Boolean;

    .line 229
    .line 230
    iget-object v0, v11, Lcom/xuannguyen/cmtoppo/MainViewModel;->rescueEnabled$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 231
    .line 232
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v11}, Lcom/xuannguyen/cmtoppo/MainViewModel;->invalidatePackageReadyCache()V

    .line 236
    .line 237
    .line 238
    sget-object p1, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 239
    .line 240
    sget-object p1, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 241
    .line 242
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$12;

    .line 243
    .line 244
    invoke-direct {v0, v11, v8, v10, v3}, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$12;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lkotlin/coroutines/Continuation;B)V

    .line 245
    .line 246
    .line 247
    iput-object v10, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->L$0:Ljava/lang/Object;

    .line 248
    .line 249
    iput-object v11, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->L$1:Ljava/lang/Object;

    .line 250
    .line 251
    iput-byte v5, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->label:B

    .line 252
    .line 253
    invoke-static {p1, v0, p0}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    if-ne p1, v1, :cond_ae

    .line 258
    .line 259
    goto :goto_14f

    .line 260
    :goto_103
    invoke-virtual {v11}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getPackageReady()Z

    .line 261
    .line 262
    .line 263
    move-result p0

    .line 264
    if-eqz p0, :cond_10c

    .line 265
    .line 266
    invoke-virtual {v11}, Lcom/xuannguyen/cmtoppo/MainViewModel;->runChecks()V

    .line 267
    .line 268
    .line 269
    :cond_10c
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 270
    .line 271
    return-object p0

    .line 272
    :goto_10f
    :try_start_10f
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 273
    .line 274
    invoke-virtual {v11}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    invoke-static {v0, v8}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->rescueSetupHash(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    if-eqz v0, :cond_11c

    .line 283
    .line 284
    goto :goto_11d

    .line 285
    :cond_11c
    move v7, v9

    .line 286
    :goto_11d
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 287
    .line 288
    .line 289
    move-result-object v0
    :try_end_121
    .catchall {:try_start_10f .. :try_end_121} :catchall_122

    .line 290
    goto :goto_127

    .line 291
    :catchall_122
    move-exception v0

    .line 292
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    :goto_127
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 297
    .line 298
    instance-of v5, v0, Lkotlin/Result$Failure;

    .line 299
    .line 300
    if-eqz v5, :cond_12e

    .line 301
    .line 302
    move-object v0, v2

    .line 303
    :cond_12e
    check-cast v0, Ljava/lang/Boolean;

    .line 304
    .line 305
    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/MainViewModel;->rescueEnabled$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 306
    .line 307
    invoke-virtual {v2, v0}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v11}, Lcom/xuannguyen/cmtoppo/MainViewModel;->invalidatePackageReadyCache()V

    .line 311
    .line 312
    .line 313
    sget-object v0, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 314
    .line 315
    sget-object v0, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 316
    .line 317
    new-instance v2, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$12;

    .line 318
    .line 319
    invoke-direct {v2, v11, v8, v10, v3}, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$12;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lkotlin/coroutines/Continuation;B)V

    .line 320
    .line 321
    .line 322
    iput-object v10, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->L$0:Ljava/lang/Object;

    .line 323
    .line 324
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->L$1:Ljava/lang/Object;

    .line 325
    .line 326
    iput-object v11, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->L$2:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 327
    .line 328
    iput-byte v4, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1;->label:B

    .line 329
    .line 330
    invoke-static {v0, v2, p0}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object p0

    .line 334
    if-ne p0, v1, :cond_150

    .line 335
    .line 336
    :goto_14f
    return-object v1

    .line 337
    :cond_150
    move-object v0, p1

    .line 338
    move-object p1, p0

    .line 339
    move-object p0, v0

    .line 340
    move-object v0, v11

    .line 341
    :goto_154
    check-cast p1, Ljava/lang/Boolean;

    .line 342
    .line 343
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 344
    .line 345
    .line 346
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/MainViewModel;->packageReady$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 347
    .line 348
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V

    .line 349
    .line 350
    .line 351
    invoke-virtual {v11, v9}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setOperationBusy(Z)V

    .line 352
    .line 353
    .line 354
    throw p0
.end method

###### Class com.xuannguyen.cmtoppo.MainViewModel$selectRescue$1.AnonymousClass1 (com.xuannguyen.cmtoppo.MainViewModel$selectRescue$1$1)
.class public final Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public $enabled:Z

.field public final synthetic $j:Ljava/io/File;

.field public final synthetic $r8$classId:B

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;


# direct methods
.method public synthetic constructor <init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lkotlin/coroutines/Continuation;B)V
    .registers 5

    .line 15
    iput-byte p4, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->$r8$classId:B

    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->$j:Ljava/io/File;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method

.method public constructor <init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;ZLkotlin/coroutines/Continuation;)V
    .registers 6

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-byte v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->$r8$classId:B

    .line 3
    .line 4
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->$j:Ljava/io/File;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->$enabled:Z

    .line 9
    .line 10
    const/4 p1, 0x2

    .line 11
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .registers 5

    .line 1
    iget-byte p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->$r8$classId:B

    .line 2
    .line 3
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->$j:Ljava/io/File;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 6
    .line 7
    packed-switch p1, :pswitch_data_3c

    .line 8
    .line 9
    .line 10
    new-instance p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;

    .line 11
    .line 12
    const/4 p1, 0x6

    .line 13
    invoke-direct {p0, v1, v0, p2, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lkotlin/coroutines/Continuation;B)V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :pswitch_10
    new-instance p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;

    .line 18
    .line 19
    const/4 p1, 0x5

    .line 20
    invoke-direct {p0, v1, v0, p2, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lkotlin/coroutines/Continuation;B)V

    .line 21
    .line 22
    .line 23
    return-object p0

    .line 24
    :pswitch_17
    new-instance p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;

    .line 25
    .line 26
    const/4 p1, 0x4

    .line 27
    invoke-direct {p0, v1, v0, p2, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lkotlin/coroutines/Continuation;B)V

    .line 28
    .line 29
    .line 30
    return-object p0

    .line 31
    :pswitch_1e
    new-instance p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;

    .line 32
    .line 33
    const/4 p1, 0x3

    .line 34
    invoke-direct {p0, v1, v0, p2, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lkotlin/coroutines/Continuation;B)V

    .line 35
    .line 36
    .line 37
    return-object p0

    .line 38
    :pswitch_25
    new-instance p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;

    .line 39
    .line 40
    const/4 p1, 0x2

    .line 41
    invoke-direct {p0, v1, v0, p2, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lkotlin/coroutines/Continuation;B)V

    .line 42
    .line 43
    .line 44
    return-object p0

    .line 45
    :pswitch_2c
    new-instance p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;

    .line 46
    .line 47
    const/4 p1, 0x1

    .line 48
    invoke-direct {p0, v1, v0, p2, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lkotlin/coroutines/Continuation;B)V

    .line 49
    .line 50
    .line 51
    return-object p0

    .line 52
    :pswitch_33
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;

    .line 53
    .line 54
    iget-boolean p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->$enabled:Z

    .line 55
    .line 56
    invoke-direct {p1, v1, v0, p0, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;ZLkotlin/coroutines/Continuation;)V

    .line 57
    .line 58
    .line 59
    return-object p1

    .line 60
    nop

    .line 61
    :pswitch_data_3c
    .packed-switch 0x0
        :pswitch_33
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
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->$r8$classId:B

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
    packed-switch v0, :pswitch_data_58

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :pswitch_16
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;

    .line 28
    .line 29
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :pswitch_21
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;

    .line 39
    .line 40
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :pswitch_2c
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;

    .line 50
    .line 51
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0

    .line 56
    :pswitch_37
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;

    .line 61
    .line 62
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0

    .line 67
    :pswitch_42
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;

    .line 72
    .line 73
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    return-object p0

    .line 78
    :pswitch_4d
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;

    .line 83
    .line 84
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    return-object v1

    .line 88
    nop

    .line 89
    :pswitch_data_58
    .packed-switch 0x0
        :pswitch_4d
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
    iget-byte v1, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->$r8$classId:B

    .line 4
    .line 5
    const/16 v2, 0xf

    .line 6
    .line 7
    const-string v3, ""

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    const-string v5, "call to \'resume\' before \'invoke\' with coroutine"

    .line 11
    .line 12
    const/4 v6, 0x1

    .line 13
    sget-object v7, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 14
    .line 15
    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->$j:Ljava/io/File;

    .line 16
    .line 17
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 18
    .line 19
    const/4 v10, 0x0

    .line 20
    packed-switch v1, :pswitch_data_23c

    .line 21
    .line 22
    .line 23
    const-string v1, "ROOT_MANUAL_RESTART_FAILED "

    .line 24
    .line 25
    const-string v11, "ROOT_MANUAL_RESTART_REQUESTED boot="

    .line 26
    .line 27
    sget-object v12, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 28
    .line 29
    iget-boolean v13, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->$enabled:Z

    .line 30
    .line 31
    if-eqz v13, :cond_33

    .line 32
    .line 33
    if-ne v13, v6, :cond_2d

    .line 34
    .line 35
    :try_start_22
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_25
    .catch Ljava/lang/Exception; {:try_start_22 .. :try_end_25} :catch_2b
    .catchall {:try_start_22 .. :try_end_25} :catchall_28

    .line 36
    .line 37
    .line 38
    move-object/from16 v0, p1

    .line 39
    .line 40
    goto :goto_5b

    .line 41
    :catchall_28
    move-exception v0

    .line 42
    goto/16 :goto_aa

    .line 43
    .line 44
    :catch_2b
    move-exception v0

    .line 45
    goto :goto_7b

    .line 46
    :cond_2d
    invoke-static {v5}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    move-object v7, v10

    .line 50
    goto/16 :goto_a9

    .line 51
    .line 52
    :cond_33
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :try_start_36
    iget v5, v9, Lcom/xuannguyen/cmtoppo/MainViewModel;->bootCount:I

    .line 56
    .line 57
    new-instance v13, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    invoke-direct {v13, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v13, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    invoke-virtual {v9, v5}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    sget-object v5, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 73
    .line 74
    sget-object v5, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 75
    .line 76
    new-instance v11, Lcom/xuannguyen/cmtoppo/MainViewModel$cancelEngine$1$2;

    .line 77
    .line 78
    const/4 v13, 0x4

    .line 79
    invoke-direct {v11, v9, v8, v10, v13}, Lcom/xuannguyen/cmtoppo/MainViewModel$cancelEngine$1$2;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lkotlin/coroutines/Continuation;B)V

    .line 80
    .line 81
    .line 82
    iput-boolean v6, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->$enabled:Z

    .line 83
    .line 84
    invoke-static {v5, v11, v0}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    if-ne v0, v12, :cond_5b

    .line 89
    .line 90
    move-object v7, v12

    .line 91
    goto :goto_a9

    .line 92
    :cond_5b
    :goto_5b
    check-cast v0, Ljava/lang/String;

    .line 93
    .line 94
    new-instance v5, Lcom/xuannguyen/cmtoppo/UiText;

    .line 95
    .line 96
    invoke-direct {v5, v4, v10, v10, v2}, Lcom/xuannguyen/cmtoppo/UiText;-><init>(ILjava/util/List;Ljava/lang/String;I)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v9, v5}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setError(Lcom/xuannguyen/cmtoppo/UiText;)V

    .line 100
    .line 101
    .line 102
    new-array v2, v4, [Ljava/lang/Object;

    .line 103
    .line 104
    const v5, 0x7f0b0176

    .line 105
    .line 106
    .line 107
    invoke-static {v5, v2}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-virtual {v9, v2}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setStatus(Lcom/xuannguyen/cmtoppo/UiText;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v9, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V
    :try_end_77
    .catch Ljava/lang/Exception; {:try_start_36 .. :try_end_77} :catch_2b
    .catchall {:try_start_36 .. :try_end_77} :catchall_28

    .line 118
    .line 119
    .line 120
    :goto_77
    invoke-virtual {v9, v4}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setOperationBusy(Z)V

    .line 121
    .line 122
    .line 123
    goto :goto_a9

    .line 124
    :goto_7b
    :try_start_7b
    new-array v2, v4, [Ljava/lang/Object;

    .line 125
    .line 126
    const v5, 0x7f0b0172

    .line 127
    .line 128
    .line 129
    invoke-static {v5, v2}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 130
    .line 131
    .line 132
    move-result-object v10

    .line 133
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    if-nez v2, :cond_8c

    .line 138
    .line 139
    move-object v13, v3

    .line 140
    goto :goto_8d

    .line 141
    :cond_8c
    move-object v13, v2

    .line 142
    :goto_8d
    const/4 v14, 0x0

    .line 143
    const/16 v15, 0xb

    .line 144
    .line 145
    const/4 v11, 0x0

    .line 146
    const/4 v12, 0x0

    .line 147
    invoke-static/range {v10 .. v15}, Lcom/xuannguyen/cmtoppo/UiText;->copy$default(Lcom/xuannguyen/cmtoppo/UiText;ILjava/util/List;Ljava/lang/String;Ljava/util/Map;I)Lcom/xuannguyen/cmtoppo/UiText;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-virtual {v9, v2}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setError(Lcom/xuannguyen/cmtoppo/UiText;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    if-nez v0, :cond_a0

    .line 159
    .line 160
    goto :goto_a1

    .line 161
    :cond_a0
    move-object v3, v0

    .line 162
    :goto_a1
    invoke-virtual {v1, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-virtual {v9, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V
    :try_end_a8
    .catchall {:try_start_7b .. :try_end_a8} :catchall_28

    .line 167
    .line 168
    .line 169
    goto :goto_77

    .line 170
    :goto_a9
    return-object v7

    .line 171
    :goto_aa
    invoke-virtual {v9, v4}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setOperationBusy(Z)V

    .line 172
    .line 173
    .line 174
    throw v0

    .line 175
    :pswitch_ae
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 176
    .line 177
    iget-boolean v11, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->$enabled:Z

    .line 178
    .line 179
    if-eqz v11, :cond_c5

    .line 180
    .line 181
    if-ne v11, v6, :cond_c0

    .line 182
    .line 183
    :try_start_b6
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_b9
    .catch Ljava/lang/Exception; {:try_start_b6 .. :try_end_b9} :catch_be
    .catchall {:try_start_b6 .. :try_end_b9} :catchall_bc

    .line 184
    .line 185
    .line 186
    move-object/from16 v0, p1

    .line 187
    .line 188
    goto :goto_dc

    .line 189
    :catchall_bc
    move-exception v0

    .line 190
    goto :goto_11c

    .line 191
    :catch_be
    move-exception v0

    .line 192
    goto :goto_fc

    .line 193
    :cond_c0
    invoke-static {v5}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    move-object v7, v10

    .line 197
    goto :goto_11b

    .line 198
    :cond_c5
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    :try_start_c8
    sget-object v5, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 202
    .line 203
    sget-object v5, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 204
    .line 205
    new-instance v11, Lcom/xuannguyen/cmtoppo/MainViewModel$cancelEngine$1$2;

    .line 206
    .line 207
    const/4 v12, 0x3

    .line 208
    invoke-direct {v11, v9, v8, v10, v12}, Lcom/xuannguyen/cmtoppo/MainViewModel$cancelEngine$1$2;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lkotlin/coroutines/Continuation;B)V

    .line 209
    .line 210
    .line 211
    iput-boolean v6, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->$enabled:Z

    .line 212
    .line 213
    invoke-static {v5, v11, v0}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    if-ne v0, v1, :cond_dc

    .line 218
    .line 219
    move-object v7, v1

    .line 220
    goto :goto_11b

    .line 221
    :cond_dc
    :goto_dc
    check-cast v0, Ljava/lang/String;

    .line 222
    .line 223
    new-instance v1, Lcom/xuannguyen/cmtoppo/UiText;

    .line 224
    .line 225
    invoke-direct {v1, v4, v10, v10, v2}, Lcom/xuannguyen/cmtoppo/UiText;-><init>(ILjava/util/List;Ljava/lang/String;I)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v9, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setError(Lcom/xuannguyen/cmtoppo/UiText;)V

    .line 229
    .line 230
    .line 231
    new-array v1, v4, [Ljava/lang/Object;

    .line 232
    .line 233
    const v2, 0x7f0b0679

    .line 234
    .line 235
    .line 236
    invoke-static {v2, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    invoke-virtual {v9, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setStatus(Lcom/xuannguyen/cmtoppo/UiText;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 244
    .line 245
    .line 246
    invoke-virtual {v9, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V
    :try_end_f8
    .catch Ljava/lang/Exception; {:try_start_c8 .. :try_end_f8} :catch_be
    .catchall {:try_start_c8 .. :try_end_f8} :catchall_bc

    .line 247
    .line 248
    .line 249
    :goto_f8
    invoke-virtual {v9, v4}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setOperationBusy(Z)V

    .line 250
    .line 251
    .line 252
    goto :goto_11b

    .line 253
    :goto_fc
    :try_start_fc
    new-array v1, v4, [Ljava/lang/Object;

    .line 254
    .line 255
    const v2, 0x7f0b0181

    .line 256
    .line 257
    .line 258
    invoke-static {v2, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 259
    .line 260
    .line 261
    move-result-object v10

    .line 262
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    if-nez v0, :cond_10d

    .line 267
    .line 268
    move-object v13, v3

    .line 269
    goto :goto_10e

    .line 270
    :cond_10d
    move-object v13, v0

    .line 271
    :goto_10e
    const/4 v14, 0x0

    .line 272
    const/16 v15, 0xb

    .line 273
    .line 274
    const/4 v11, 0x0

    .line 275
    const/4 v12, 0x0

    .line 276
    invoke-static/range {v10 .. v15}, Lcom/xuannguyen/cmtoppo/UiText;->copy$default(Lcom/xuannguyen/cmtoppo/UiText;ILjava/util/List;Ljava/lang/String;Ljava/util/Map;I)Lcom/xuannguyen/cmtoppo/UiText;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    invoke-virtual {v9, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setError(Lcom/xuannguyen/cmtoppo/UiText;)V
    :try_end_11a
    .catchall {:try_start_fc .. :try_end_11a} :catchall_bc

    .line 281
    .line 282
    .line 283
    goto :goto_f8

    .line 284
    :goto_11b
    return-object v7

    .line 285
    :goto_11c
    invoke-virtual {v9, v4}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setOperationBusy(Z)V

    .line 286
    .line 287
    .line 288
    throw v0

    .line 289
    :pswitch_120
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 290
    .line 291
    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->$enabled:Z

    .line 292
    .line 293
    if-eqz v2, :cond_137

    .line 294
    .line 295
    if-ne v2, v6, :cond_131

    .line 296
    .line 297
    :try_start_128
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_12b
    .catch Ljava/lang/Exception; {:try_start_128 .. :try_end_12b} :catch_12f
    .catchall {:try_start_128 .. :try_end_12b} :catchall_12c

    .line 298
    .line 299
    .line 300
    goto :goto_14e

    .line 301
    :catchall_12c
    move-exception v0

    .line 302
    goto/16 :goto_1a0

    .line 303
    .line 304
    :catch_12f
    move-exception v0

    .line 305
    goto :goto_170

    .line 306
    :cond_131
    invoke-static {v5}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    move-object v7, v10

    .line 310
    goto/16 :goto_19e

    .line 311
    .line 312
    :cond_137
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 313
    .line 314
    .line 315
    :try_start_13a
    sget-object v2, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 316
    .line 317
    sget-object v2, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 318
    .line 319
    new-instance v5, Lcom/xuannguyen/cmtoppo/MainViewModel$cancelEngine$1$2;

    .line 320
    .line 321
    const/4 v11, 0x2

    .line 322
    invoke-direct {v5, v9, v8, v10, v11}, Lcom/xuannguyen/cmtoppo/MainViewModel$cancelEngine$1$2;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lkotlin/coroutines/Continuation;B)V

    .line 323
    .line 324
    .line 325
    iput-boolean v6, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->$enabled:Z

    .line 326
    .line 327
    invoke-static {v2, v5, v0}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    if-ne v0, v1, :cond_14e

    .line 332
    .line 333
    move-object v7, v1

    .line 334
    goto :goto_19e

    .line 335
    :cond_14e
    :goto_14e
    invoke-virtual {v9, v4}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setRootProbed(Z)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {v9, v4}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setDryRunPassed(Z)V

    .line 339
    .line 340
    .line 341
    sget-object v0, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 342
    .line 343
    invoke-virtual {v9, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setChecks(Ljava/util/List;)V

    .line 344
    .line 345
    .line 346
    new-array v0, v4, [Ljava/lang/Object;

    .line 347
    .line 348
    const v1, 0x7f0b02a7

    .line 349
    .line 350
    .line 351
    invoke-static {v1, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    invoke-virtual {v9, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setStatus(Lcom/xuannguyen/cmtoppo/UiText;)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v9}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getStatus()Lcom/xuannguyen/cmtoppo/UiText;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    invoke-virtual {v9, v0, v4}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Lcom/xuannguyen/cmtoppo/UiText;Z)V
    :try_end_16c
    .catch Ljava/lang/Exception; {:try_start_13a .. :try_end_16c} :catch_12f
    .catchall {:try_start_13a .. :try_end_16c} :catchall_12c

    .line 363
    .line 364
    .line 365
    :goto_16c
    invoke-virtual {v9, v4}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setOperationBusy(Z)V

    .line 366
    .line 367
    .line 368
    goto :goto_19e

    .line 369
    :goto_170
    :try_start_170
    instance-of v1, v0, Ljava/util/concurrent/CancellationException;

    .line 370
    .line 371
    if-nez v1, :cond_19f

    .line 372
    .line 373
    new-array v1, v4, [Ljava/lang/Object;

    .line 374
    .line 375
    const v2, 0x7f0b02a8

    .line 376
    .line 377
    .line 378
    invoke-static {v2, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 379
    .line 380
    .line 381
    move-result-object v10

    .line 382
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object v1

    .line 386
    if-nez v1, :cond_185

    .line 387
    .line 388
    move-object v13, v3

    .line 389
    goto :goto_186

    .line 390
    :cond_185
    move-object v13, v1

    .line 391
    :goto_186
    const/4 v14, 0x0

    .line 392
    const/16 v15, 0xb

    .line 393
    .line 394
    const/4 v11, 0x0

    .line 395
    const/4 v12, 0x0

    .line 396
    invoke-static/range {v10 .. v15}, Lcom/xuannguyen/cmtoppo/UiText;->copy$default(Lcom/xuannguyen/cmtoppo/UiText;ILjava/util/List;Ljava/lang/String;Ljava/util/Map;I)Lcom/xuannguyen/cmtoppo/UiText;

    .line 397
    .line 398
    .line 399
    move-result-object v1

    .line 400
    invoke-virtual {v9, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setError(Lcom/xuannguyen/cmtoppo/UiText;)V

    .line 401
    .line 402
    .line 403
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v0

    .line 407
    if-nez v0, :cond_199

    .line 408
    .line 409
    goto :goto_19a

    .line 410
    :cond_199
    move-object v3, v0

    .line 411
    :goto_19a
    invoke-virtual {v9, v3}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V

    .line 412
    .line 413
    .line 414
    goto :goto_16c

    .line 415
    :goto_19e
    return-object v7

    .line 416
    :cond_19f
    throw v0
    :try_end_1a0
    .catchall {:try_start_170 .. :try_end_1a0} :catchall_12c

    .line 417
    :goto_1a0
    invoke-virtual {v9, v4}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setOperationBusy(Z)V

    .line 418
    .line 419
    .line 420
    throw v0

    .line 421
    :pswitch_1a4
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 422
    .line 423
    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->$enabled:Z

    .line 424
    .line 425
    if-eqz v2, :cond_1b5

    .line 426
    .line 427
    if-ne v2, v6, :cond_1b0

    .line 428
    .line 429
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 430
    .line 431
    .line 432
    goto :goto_1c1

    .line 433
    :cond_1b0
    invoke-static {v5}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 434
    .line 435
    .line 436
    move-object v7, v10

    .line 437
    goto :goto_1c1

    .line 438
    :cond_1b5
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 439
    .line 440
    .line 441
    iput-boolean v6, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->$enabled:Z

    .line 442
    .line 443
    invoke-virtual {v9, v8, v6, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->syncTimeline(Ljava/io/File;ZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 444
    .line 445
    .line 446
    move-result-object v0

    .line 447
    if-ne v0, v1, :cond_1c1

    .line 448
    .line 449
    move-object v7, v1

    .line 450
    :cond_1c1
    :goto_1c1
    return-object v7

    .line 451
    :pswitch_1c2
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 452
    .line 453
    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->$enabled:Z

    .line 454
    .line 455
    if-eqz v2, :cond_1d3

    .line 456
    .line 457
    if-ne v2, v6, :cond_1ce

    .line 458
    .line 459
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 460
    .line 461
    .line 462
    goto :goto_1df

    .line 463
    :cond_1ce
    invoke-static {v5}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 464
    .line 465
    .line 466
    move-object v7, v10

    .line 467
    goto :goto_1df

    .line 468
    :cond_1d3
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 469
    .line 470
    .line 471
    iput-boolean v6, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->$enabled:Z

    .line 472
    .line 473
    invoke-virtual {v9, v8, v6, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->syncTimeline(Ljava/io/File;ZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 474
    .line 475
    .line 476
    move-result-object v0

    .line 477
    if-ne v0, v1, :cond_1df

    .line 478
    .line 479
    move-object v7, v1

    .line 480
    :cond_1df
    :goto_1df
    return-object v7

    .line 481
    :pswitch_1e0
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 482
    .line 483
    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->$enabled:Z

    .line 484
    .line 485
    if-eqz v2, :cond_1f1

    .line 486
    .line 487
    if-ne v2, v6, :cond_1ec

    .line 488
    .line 489
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 490
    .line 491
    .line 492
    goto :goto_1fd

    .line 493
    :cond_1ec
    invoke-static {v5}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 494
    .line 495
    .line 496
    move-object v7, v10

    .line 497
    goto :goto_1fd

    .line 498
    :cond_1f1
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 499
    .line 500
    .line 501
    iput-boolean v6, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->$enabled:Z

    .line 502
    .line 503
    invoke-virtual {v9, v8, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->runPrebootFinalizationNow(Ljava/io/File;Lkotlin/coroutines/jvm/internal/SuspendLambda;)Ljava/lang/Object;

    .line 504
    .line 505
    .line 506
    move-result-object v0

    .line 507
    if-ne v0, v1, :cond_1fd

    .line 508
    .line 509
    move-object v7, v1

    .line 510
    :cond_1fd
    :goto_1fd
    return-object v7

    .line 511
    :pswitch_1fe
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 512
    .line 513
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 514
    .line 515
    .line 516
    invoke-virtual {v9}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getStore()Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 517
    .line 518
    .line 519
    move-result-object v1

    .line 520
    iget-boolean v0, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$selectRescue$1$1;->$enabled:Z

    .line 521
    .line 522
    if-eqz v0, :cond_21c

    .line 523
    .line 524
    iget-object v2, v9, Lcom/xuannguyen/cmtoppo/MainViewModel;->app:Landroid/app/Application;

    .line 525
    .line 526
    invoke-virtual {v2}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 527
    .line 528
    .line 529
    move-result-object v2

    .line 530
    invoke-virtual {v9}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 531
    .line 532
    .line 533
    move-result-object v3

    .line 534
    iget-object v3, v3, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueSetupAsset:Ljava/lang/String;

    .line 535
    .line 536
    invoke-virtual {v2, v3}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    .line 537
    .line 538
    .line 539
    move-result-object v2

    .line 540
    goto :goto_21d

    .line 541
    :cond_21c
    move-object v2, v10

    .line 542
    :goto_21d
    :try_start_21d
    new-instance v3, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda8;

    .line 543
    .line 544
    invoke-direct {v3, v4}, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda8;-><init>(B)V

    .line 545
    .line 546
    .line 547
    iput-object v1, v3, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda8;->f$0:Ljava/lang/Object;

    .line 548
    .line 549
    iput-boolean v0, v3, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda8;->f$1:Z

    .line 550
    .line 551
    iput-object v8, v3, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda8;->f$2:Ljava/lang/Object;

    .line 552
    .line 553
    iput-object v2, v3, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda8;->f$3:Ljava/lang/Object;

    .line 554
    .line 555
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 556
    .line 557
    .line 558
    invoke-static {v8, v3}, Lcom/xuannguyen/cmtoppo/core/JobStore;->withLock(Ljava/io/File;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
    :try_end_230
    .catchall {:try_start_21d .. :try_end_230} :catchall_234

    .line 559
    .line 560
    .line 561
    invoke-static {v2, v10}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 562
    .line 563
    .line 564
    return-object v7

    .line 565
    :catchall_234
    move-exception v0

    .line 566
    move-object v1, v0

    .line 567
    :try_start_236
    throw v1
    :try_end_237
    .catchall {:try_start_236 .. :try_end_237} :catchall_237

    .line 568
    :catchall_237
    move-exception v0

    .line 569
    invoke-static {v2, v1}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 570
    .line 571
    .line 572
    throw v0

    .line 573
    :pswitch_data_23c
    .packed-switch 0x0
        :pswitch_1fe
        :pswitch_1e0
        :pswitch_1c2
        :pswitch_1a4
        :pswitch_120
        :pswitch_ae
    .end packed-switch
.end method
