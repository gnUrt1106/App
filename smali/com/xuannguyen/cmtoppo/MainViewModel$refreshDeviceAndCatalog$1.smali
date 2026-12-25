###### Class com.xuannguyen.cmtoppo.MainViewModel$refreshDeviceAndCatalog$1 (com.xuannguyen.cmtoppo.MainViewModel$refreshDeviceAndCatalog$1)
.class public final Lcom/xuannguyen/cmtoppo/MainViewModel$refreshDeviceAndCatalog$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic $manual:Z

.field public I$0:I

.field public I$1:I

.field public label:B

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/MainViewModel;ZLkotlin/coroutines/Continuation;)V
    .registers 4

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$refreshDeviceAndCatalog$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$refreshDeviceAndCatalog$1;->$manual:Z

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
    .registers 4

    .line 1
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainViewModel$refreshDeviceAndCatalog$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$refreshDeviceAndCatalog$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 4
    .line 5
    iget-boolean p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$refreshDeviceAndCatalog$1;->$manual:Z

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$refreshDeviceAndCatalog$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;ZLkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$refreshDeviceAndCatalog$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$refreshDeviceAndCatalog$1;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel$refreshDeviceAndCatalog$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 16

    .line 1
    sget-object v8, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 2
    .line 3
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$refreshDeviceAndCatalog$1;->label:B

    .line 4
    .line 5
    const/4 v9, 0x3

    .line 6
    const/4 v1, 0x2

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v10, 0x0

    .line 9
    const/4 v11, 0x1

    .line 10
    iget-object v12, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$refreshDeviceAndCatalog$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 11
    .line 12
    if-eqz v0, :cond_2e

    .line 13
    .line 14
    if-eq v0, v11, :cond_29

    .line 15
    .line 16
    if-eq v0, v1, :cond_1e

    .line 17
    .line 18
    if-ne v0, v9, :cond_18

    .line 19
    .line 20
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    goto/16 :goto_11e

    .line 24
    .line 25
    :cond_18
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    .line 27
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-object v2

    .line 31
    :cond_1e
    iget v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$refreshDeviceAndCatalog$1;->I$1:I

    .line 32
    .line 33
    iget v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$refreshDeviceAndCatalog$1;->I$0:I

    .line 34
    .line 35
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    move v13, v0

    .line 39
    move-object v0, p1

    .line 40
    goto/16 :goto_ba

    .line 41
    .line 42
    :cond_29
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    move-object v0, p1

    .line 46
    goto :goto_46

    .line 47
    :cond_2e
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    sget-object v0, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 51
    .line 52
    sget-object v0, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 53
    .line 54
    new-instance v3, Lcom/xuannguyen/cmtoppo/MainViewModel$reboot$2$1;

    .line 55
    .line 56
    const/16 v4, 0x15

    .line 57
    .line 58
    invoke-direct {v3, v12, v2, v4}, Lcom/xuannguyen/cmtoppo/MainViewModel$reboot$2$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/coroutines/Continuation;B)V

    .line 59
    .line 60
    .line 61
    iput-byte v11, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$refreshDeviceAndCatalog$1;->label:B

    .line 62
    .line 63
    invoke-static {v0, v3, p0}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-ne v0, v8, :cond_46

    .line 68
    .line 69
    goto/16 :goto_eb

    .line 70
    .line 71
    :cond_46
    :goto_46
    check-cast v0, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 72
    .line 73
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/DeviceInfo;->getSourceIdentity()Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getInfo()Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    invoke-virtual {v4}, Lcom/xuannguyen/cmtoppo/DeviceInfo;->getSourceIdentity()Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    xor-int/lit8 v4, v3, 0x1

    .line 90
    .line 91
    iget-boolean v5, v0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->vivoCnCameraInstalled:Z

    .line 92
    .line 93
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getInfo()Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 94
    .line 95
    .line 96
    move-result-object v6

    .line 97
    iget-boolean v6, v6, Lcom/xuannguyen/cmtoppo/DeviceInfo;->vivoCnCameraInstalled:Z

    .line 98
    .line 99
    if-eq v5, v6, :cond_66

    .line 100
    .line 101
    move v13, v11

    .line 102
    goto :goto_67

    .line 103
    :cond_66
    move v13, v10

    .line 104
    :goto_67
    if-eqz v3, :cond_79

    .line 105
    .line 106
    if-nez v13, :cond_79

    .line 107
    .line 108
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->vivoZaloAudioOptimized:Ljava/lang/Boolean;

    .line 109
    .line 110
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getInfo()Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    iget-object v6, v6, Lcom/xuannguyen/cmtoppo/DeviceInfo;->vivoZaloAudioOptimized:Ljava/lang/Boolean;

    .line 115
    .line 116
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v5

    .line 120
    if-nez v5, :cond_8a

    .line 121
    .line 122
    :cond_79
    invoke-virtual {v12, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setInfo(Lcom/xuannguyen/cmtoppo/DeviceInfo;)V

    .line 123
    .line 124
    .line 125
    if-nez v3, :cond_85

    .line 126
    .line 127
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/MainViewModel;->keepRefusal$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 128
    .line 129
    invoke-virtual {v0, v2}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    iput-boolean v10, v12, Lcom/xuannguyen/cmtoppo/MainViewModel;->explicitProfileChoice:Z

    .line 133
    .line 134
    :cond_85
    if-eqz v13, :cond_8a

    .line 135
    .line 136
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->enforceCnCameraRollbackOnlyMode()V

    .line 137
    .line 138
    .line 139
    :cond_8a
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getCatalogCoordinator()Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getOffers()Ljava/util/List;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getUeCatalogLive()Z

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    iput v4, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$refreshDeviceAndCatalog$1;->I$0:I

    .line 156
    .line 157
    iput v13, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$refreshDeviceAndCatalog$1;->I$1:I

    .line 158
    .line 159
    iput-byte v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$refreshDeviceAndCatalog$1;->label:B

    .line 160
    .line 161
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->clockMs:Lkotlin/jvm/functions/Function0;

    .line 162
    .line 163
    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    check-cast v1, Ljava/lang/Number;

    .line 168
    .line 169
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 170
    .line 171
    .line 172
    move-result-wide v5

    .line 173
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$refreshDeviceAndCatalog$1;->$manual:Z

    .line 174
    .line 175
    move v7, v4

    .line 176
    move v4, v2

    .line 177
    move v2, v7

    .line 178
    move-object v7, p0

    .line 179
    invoke-virtual/range {v0 .. v7}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->shouldRefreshCatalog(ZZZZJLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    if-ne v0, v8, :cond_b9

    .line 184
    .line 185
    goto :goto_eb

    .line 186
    :cond_b9
    move v1, v2

    .line 187
    :goto_ba
    check-cast v0, Ljava/lang/Boolean;

    .line 188
    .line 189
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    if-eqz v0, :cond_ec

    .line 194
    .line 195
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getCatalogCoordinator()Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    iget-boolean v2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$refreshDeviceAndCatalog$1;->$manual:Z

    .line 200
    .line 201
    if-nez v2, :cond_d5

    .line 202
    .line 203
    if-nez v1, :cond_d5

    .line 204
    .line 205
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getUeCatalogLive()Z

    .line 206
    .line 207
    .line 208
    move-result v2

    .line 209
    if-nez v2, :cond_d3

    .line 210
    .line 211
    goto :goto_d5

    .line 212
    :cond_d3
    move v2, v10

    .line 213
    goto :goto_d6

    .line 214
    :cond_d5
    :goto_d5
    move v2, v11

    .line 215
    :goto_d6
    if-nez v1, :cond_de

    .line 216
    .line 217
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getUeCatalogLive()Z

    .line 218
    .line 219
    .line 220
    move-result v3

    .line 221
    if-nez v3, :cond_df

    .line 222
    .line 223
    :cond_de
    move v10, v11

    .line 224
    :cond_df
    iput v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$refreshDeviceAndCatalog$1;->I$0:I

    .line 225
    .line 226
    iput v13, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$refreshDeviceAndCatalog$1;->I$1:I

    .line 227
    .line 228
    iput-byte v9, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$refreshDeviceAndCatalog$1;->label:B

    .line 229
    .line 230
    invoke-virtual {v0, v2, v10, p0}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->refreshCatalog(ZZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    if-ne v0, v8, :cond_11e

    .line 235
    .line 236
    :goto_eb
    return-object v8

    .line 237
    :cond_ec
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getPackageReady()Z

    .line 238
    .line 239
    .line 240
    move-result v0

    .line 241
    if-eqz v0, :cond_11b

    .line 242
    .line 243
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getBusy()Z

    .line 244
    .line 245
    .line 246
    move-result v0

    .line 247
    if-nez v0, :cond_11b

    .line 248
    .line 249
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->currentSessionView$app()Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    iget-boolean v0, v0, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->workerBlocked:Z

    .line 254
    .line 255
    if-nez v0, :cond_11b

    .line 256
    .line 257
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getDownloadPending()Z

    .line 258
    .line 259
    .line 260
    move-result v0

    .line 261
    if-nez v0, :cond_11b

    .line 262
    .line 263
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getPendingWorker()Z

    .line 264
    .line 265
    .line 266
    move-result v0

    .line 267
    if-nez v0, :cond_11b

    .line 268
    .line 269
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getResumable()Z

    .line 270
    .line 271
    .line 272
    move-result v0

    .line 273
    if-nez v0, :cond_11b

    .line 274
    .line 275
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getScreen()Lcom/xuannguyen/cmtoppo/Screen;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    sget-object v1, Lcom/xuannguyen/cmtoppo/Screen;->Done:Lcom/xuannguyen/cmtoppo/Screen;

    .line 280
    .line 281
    if-eq v0, v1, :cond_11b

    .line 282
    .line 283
    move v10, v11

    .line 284
    :cond_11b
    invoke-virtual {v12, v10}, Lcom/xuannguyen/cmtoppo/MainViewModel;->refreshChecks(Z)V

    .line 285
    .line 286
    .line 287
    :cond_11e
    :goto_11e
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 288
    .line 289
    return-object v0
.end method
