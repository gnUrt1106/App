###### Class com.xuannguyen.cmtoppo.core.CatalogCoordinator$launchCatalogLocked$deferred$1 (com.xuannguyen.cmtoppo.core.CatalogCoordinator$launchCatalogLocked$deferred$1)
.class public final Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic $bypassEtag:Z

.field public final synthetic $created:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public final synthetic $force:Z

.field public L$0:Ljava/lang/Object;

.field public L$1:Ljava/lang/Object;

.field public L$2:Ljava/lang/Object;

.field public L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public Z$0:Z

.field public label:B

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;ZZLkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;)V
    .registers 6

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->$force:Z

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->$bypassEtag:Z

    .line 6
    .line 7
    iput-object p4, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->$created:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .registers 9

    .line 1
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;

    .line 2
    .line 3
    iget-boolean v3, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->$bypassEtag:Z

    .line 4
    .line 5
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->$created:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 8
    .line 9
    iget-boolean v2, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->$force:Z

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;-><init>(Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;ZZLkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 14

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->lock:Lkotlinx/coroutines/sync/MutexImpl;

    .line 4
    .line 5
    sget-object v2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 6
    .line 7
    iget-byte v3, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->label:B

    .line 8
    .line 9
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->$created:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 10
    .line 11
    const/4 v5, 0x4

    .line 12
    const/4 v6, 0x3

    .line 13
    const/4 v7, 0x2

    .line 14
    const/4 v8, 0x1

    .line 15
    const/4 v9, 0x0

    .line 16
    if-eqz v3, :cond_5e

    .line 17
    .line 18
    if-eq v3, v8, :cond_5a

    .line 19
    .line 20
    if-eq v3, v7, :cond_49

    .line 21
    .line 22
    if-eq v3, v6, :cond_32

    .line 23
    .line 24
    if-ne v3, v5, :cond_2c

    .line 25
    .line 26
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 27
    .line 28
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->L$2:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 31
    .line 32
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->L$1:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v1, Lkotlinx/coroutines/sync/MutexImpl;

    .line 35
    .line 36
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->L$0:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Ljava/lang/Throwable;

    .line 39
    .line 40
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto/16 :goto_e2

    .line 44
    .line 45
    :cond_2c
    const-string p0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-object v9

    .line 51
    :cond_32
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->Z$0:Z

    .line 52
    .line 53
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->L$2:Ljava/lang/Object;

    .line 54
    .line 55
    move-object v4, v1

    .line 56
    check-cast v4, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 57
    .line 58
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->L$1:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 61
    .line 62
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->L$0:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast p0, Lkotlinx/coroutines/sync/MutexImpl;

    .line 65
    .line 66
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    move v3, v0

    .line 70
    move-object v0, v1

    .line 71
    move-object v1, p0

    .line 72
    goto/16 :goto_b4

    .line 73
    .line 74
    :cond_49
    iget-boolean v3, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->Z$0:Z

    .line 75
    .line 76
    iget-object v7, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->L$1:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v7, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 79
    .line 80
    iget-object v8, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->L$0:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v8, Lkotlinx/coroutines/sync/MutexImpl;

    .line 83
    .line 84
    :try_start_53
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    goto :goto_8c

    .line 88
    :catchall_57
    move-exception p1

    .line 89
    goto/16 :goto_d0

    .line 90
    .line 91
    :cond_5a
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_5d
    .catchall {:try_start_53 .. :try_end_5d} :catchall_57

    .line 92
    .line 93
    .line 94
    goto :goto_73

    .line 95
    :cond_5e
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :try_start_61
    iget-object p1, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->port:Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;

    .line 99
    .line 100
    iget-boolean v3, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->$force:Z

    .line 101
    .line 102
    iget-boolean v10, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->$bypassEtag:Z

    .line 103
    .line 104
    iput-byte v8, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->label:B

    .line 105
    .line 106
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 107
    .line 108
    invoke-virtual {p1, v3, v10, p0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->executeCatalogFetch(ZZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    if-ne p1, v2, :cond_73

    .line 113
    .line 114
    goto/16 :goto_e0

    .line 115
    .line 116
    :cond_73
    :goto_73
    check-cast p1, Ljava/lang/Boolean;

    .line 117
    .line 118
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    if-eqz v3, :cond_a3

    .line 123
    .line 124
    iput-object v1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->L$0:Ljava/lang/Object;

    .line 125
    .line 126
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->L$1:Ljava/lang/Object;

    .line 127
    .line 128
    iput-boolean v3, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->Z$0:Z

    .line 129
    .line 130
    iput-byte v7, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->label:B

    .line 131
    .line 132
    invoke-virtual {v1, p0}, Lkotlinx/coroutines/sync/MutexImpl;->lock(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object p1
    :try_end_87
    .catchall {:try_start_61 .. :try_end_87} :catchall_57

    .line 136
    if-ne p1, v2, :cond_8a

    .line 137
    .line 138
    goto :goto_e0

    .line 139
    :cond_8a
    move-object v7, v0

    .line 140
    move-object v8, v1

    .line 141
    :goto_8c
    :try_start_8c
    iget-object p1, v7, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->clockMs:Lkotlin/jvm/functions/Function0;

    .line 142
    .line 143
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    check-cast p1, Ljava/lang/Number;

    .line 148
    .line 149
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 150
    .line 151
    .line 152
    move-result-wide v10

    .line 153
    iput-wide v10, v7, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->catalogCheckedAtMs:J
    :try_end_9a
    .catchall {:try_start_8c .. :try_end_9a} :catchall_9e

    .line 154
    .line 155
    :try_start_9a
    invoke-virtual {v8, v9}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    goto :goto_a3

    .line 159
    :catchall_9e
    move-exception p1

    .line 160
    invoke-virtual {v8, v9}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    throw p1
    :try_end_a3
    .catchall {:try_start_9a .. :try_end_a3} :catchall_57

    .line 164
    :cond_a3
    :goto_a3
    iput-object v1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->L$0:Ljava/lang/Object;

    .line 165
    .line 166
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->L$1:Ljava/lang/Object;

    .line 167
    .line 168
    iput-object v4, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->L$2:Ljava/lang/Object;

    .line 169
    .line 170
    iput-boolean v3, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->Z$0:Z

    .line 171
    .line 172
    iput-byte v6, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->label:B

    .line 173
    .line 174
    invoke-virtual {v1, p0}, Lkotlinx/coroutines/sync/MutexImpl;->lock(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    if-ne p0, v2, :cond_b4

    .line 179
    .line 180
    goto :goto_e0

    .line 181
    :cond_b4
    :goto_b4
    :try_start_b4
    iget-object p0, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightCatalog:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;

    .line 182
    .line 183
    if-eqz p0, :cond_bd

    .line 184
    .line 185
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;->deferred:Lkotlinx/coroutines/DeferredCoroutine;

    .line 186
    .line 187
    goto :goto_be

    .line 188
    :catchall_bb
    move-exception p0

    .line 189
    goto :goto_cc

    .line 190
    :cond_bd
    move-object p0, v9

    .line 191
    :goto_be
    iget-object p1, v4, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 192
    .line 193
    if-ne p0, p1, :cond_c4

    .line 194
    .line 195
    iput-object v9, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightCatalog:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;
    :try_end_c4
    .catchall {:try_start_b4 .. :try_end_c4} :catchall_bb

    .line 196
    .line 197
    :cond_c4
    invoke-virtual {v1, v9}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    return-object p0

    .line 205
    :goto_cc
    invoke-virtual {v1, v9}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    throw p0

    .line 209
    :goto_d0
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->L$0:Ljava/lang/Object;

    .line 210
    .line 211
    iput-object v1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->L$1:Ljava/lang/Object;

    .line 212
    .line 213
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->L$2:Ljava/lang/Object;

    .line 214
    .line 215
    iput-object v4, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 216
    .line 217
    iput-byte v5, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;->label:B

    .line 218
    .line 219
    invoke-virtual {v1, p0}, Lkotlinx/coroutines/sync/MutexImpl;->lock(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object p0

    .line 223
    if-ne p0, v2, :cond_e1

    .line 224
    .line 225
    :goto_e0
    return-object v2

    .line 226
    :cond_e1
    move-object p0, p1

    .line 227
    :goto_e2
    :try_start_e2
    iget-object p1, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightCatalog:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;

    .line 228
    .line 229
    if-eqz p1, :cond_eb

    .line 230
    .line 231
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;->deferred:Lkotlinx/coroutines/DeferredCoroutine;

    .line 232
    .line 233
    goto :goto_ec

    .line 234
    :catchall_e9
    move-exception p0

    .line 235
    goto :goto_f6

    .line 236
    :cond_eb
    move-object p1, v9

    .line 237
    :goto_ec
    iget-object v2, v4, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 238
    .line 239
    if-ne p1, v2, :cond_f2

    .line 240
    .line 241
    iput-object v9, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightCatalog:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;
    :try_end_f2
    .catchall {:try_start_e2 .. :try_end_f2} :catchall_e9

    .line 242
    .line 243
    :cond_f2
    invoke-virtual {v1, v9}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 244
    .line 245
    .line 246
    throw p0

    .line 247
    :goto_f6
    invoke-virtual {v1, v9}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 248
    .line 249
    .line 250
    throw p0
.end method
