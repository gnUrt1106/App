###### Class com.xuannguyen.cmtoppo.core.CatalogCoordinator$refreshOffers$deferred$1$next$1 (com.xuannguyen.cmtoppo.core.CatalogCoordinator$refreshOffers$deferred$1$next$1)
.class public final Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic $bypassEtag:Z

.field public final synthetic $created:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public final synthetic $r8$classId:B

.field public L$0:Ljava/lang/Object;

.field public L$1:Ljava/lang/Object;

.field public L$2:Ljava/lang/Object;

.field public L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public label:B

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;


# direct methods
.method public synthetic constructor <init>(Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;ZLkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;B)V
    .registers 6

    .line 1
    iput-byte p5, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->$r8$classId:B

    .line 2
    .line 3
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 4
    .line 5
    iput-boolean p2, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->$bypassEtag:Z

    .line 6
    .line 7
    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->$created:Lkotlin/jvm/internal/Ref$ObjectRef;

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
    iget-byte p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->$r8$classId:B

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_22

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;

    .line 7
    .line 8
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->$created:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 9
    .line 10
    const/4 v5, 0x1

    .line 11
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 12
    .line 13
    iget-boolean v2, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->$bypassEtag:Z

    .line 14
    .line 15
    move-object v4, p2

    .line 16
    invoke-direct/range {v0 .. v5}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;-><init>(Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;ZLkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;B)V

    .line 17
    .line 18
    .line 19
    return-object v0

    .line 20
    :pswitch_13
    move-object v4, p2

    .line 21
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;

    .line 22
    .line 23
    move-object v5, v4

    .line 24
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->$created:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 25
    .line 26
    const/4 v6, 0x0

    .line 27
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 28
    .line 29
    iget-boolean v3, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->$bypassEtag:Z

    .line 30
    .line 31
    invoke-direct/range {v1 .. v6}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;-><init>(Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;ZLkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;B)V

    .line 32
    .line 33
    .line 34
    return-object v1

    .line 35
    :pswitch_data_22
    .packed-switch 0x0
        :pswitch_13
    .end packed-switch
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 5

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->$r8$classId:B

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
    packed-switch v0, :pswitch_data_22

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :pswitch_16
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;

    .line 28
    .line 29
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    nop

    .line 35
    :pswitch_data_22
    .packed-switch 0x0
        :pswitch_16
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 14

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->$r8$classId:B

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->$bypassEtag:Z

    .line 4
    .line 5
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 6
    .line 7
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x2

    .line 11
    const/4 v6, 0x3

    .line 12
    sget-object v7, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 13
    .line 14
    iget-object v8, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->$created:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 15
    .line 16
    const/4 v9, 0x0

    .line 17
    packed-switch v0, :pswitch_data_168

    .line 18
    .line 19
    .line 20
    iget-object v0, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->lock:Lkotlinx/coroutines/sync/MutexImpl;

    .line 21
    .line 22
    sget-object v10, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 23
    .line 24
    iget-byte v11, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->label:B

    .line 25
    .line 26
    if-eqz v11, :cond_54

    .line 27
    .line 28
    if-eq v11, v4, :cond_4e

    .line 29
    .line 30
    if-eq v11, v5, :cond_3b

    .line 31
    .line 32
    if-ne v11, v6, :cond_35

    .line 33
    .line 34
    iget-object v8, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 35
    .line 36
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$2:Ljava/lang/Object;

    .line 37
    .line 38
    move-object v3, v0

    .line 39
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 40
    .line 41
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$1:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v0, Lkotlinx/coroutines/sync/MutexImpl;

    .line 44
    .line 45
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$0:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p0, Ljava/lang/Throwable;

    .line 48
    .line 49
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    goto/16 :goto_ab

    .line 53
    .line 54
    :cond_35
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    move-object v7, v9

    .line 58
    goto/16 :goto_a9

    .line 59
    .line 60
    :cond_3b
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$2:Ljava/lang/Object;

    .line 61
    .line 62
    move-object v8, v0

    .line 63
    check-cast v8, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 64
    .line 65
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$1:Ljava/lang/Object;

    .line 66
    .line 67
    move-object v3, v0

    .line 68
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 69
    .line 70
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$0:Ljava/lang/Object;

    .line 71
    .line 72
    move-object v0, p0

    .line 73
    check-cast v0, Lkotlinx/coroutines/sync/MutexImpl;

    .line 74
    .line 75
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    goto :goto_77

    .line 79
    :cond_4e
    :try_start_4e
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_51
    .catchall {:try_start_4e .. :try_end_51} :catchall_52

    .line 80
    .line 81
    .line 82
    goto :goto_68

    .line 83
    :catchall_52
    move-exception p1

    .line 84
    goto :goto_98

    .line 85
    :cond_54
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    :try_start_57
    iget-object p1, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->port:Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;

    .line 89
    .line 90
    iput-byte v4, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->label:B

    .line 91
    .line 92
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 93
    .line 94
    invoke-virtual {p1, v1, p0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->executeAppUpdateCheck(ZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p1
    :try_end_61
    .catchall {:try_start_57 .. :try_end_61} :catchall_52

    .line 98
    if-ne p1, v10, :cond_64

    .line 99
    .line 100
    goto :goto_65

    .line 101
    :cond_64
    move-object p1, v7

    .line 102
    :goto_65
    if-ne p1, v10, :cond_68

    .line 103
    .line 104
    goto :goto_a8

    .line 105
    :cond_68
    :goto_68
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$0:Ljava/lang/Object;

    .line 106
    .line 107
    iput-object v3, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$1:Ljava/lang/Object;

    .line 108
    .line 109
    iput-object v8, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$2:Ljava/lang/Object;

    .line 110
    .line 111
    iput-byte v5, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->label:B

    .line 112
    .line 113
    invoke-virtual {v0, p0}, Lkotlinx/coroutines/sync/MutexImpl;->lock(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    if-ne p0, v10, :cond_77

    .line 118
    .line 119
    goto :goto_a8

    .line 120
    :cond_77
    :goto_77
    :try_start_77
    iget-object p0, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->clockMs:Lkotlin/jvm/functions/Function0;

    .line 121
    .line 122
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    check-cast p0, Ljava/lang/Number;

    .line 127
    .line 128
    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    .line 129
    .line 130
    .line 131
    move-result-wide p0

    .line 132
    iput-wide p0, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->appUpdateCheckedAtMs:J

    .line 133
    .line 134
    iget-object p0, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightAppUpdate:Lkotlinx/coroutines/DeferredCoroutine;

    .line 135
    .line 136
    iget-object p1, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 137
    .line 138
    if-ne p0, p1, :cond_90

    .line 139
    .line 140
    iput-object v9, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightAppUpdate:Lkotlinx/coroutines/DeferredCoroutine;
    :try_end_8d
    .catchall {:try_start_77 .. :try_end_8d} :catchall_8e

    .line 141
    .line 142
    goto :goto_90

    .line 143
    :catchall_8e
    move-exception p0

    .line 144
    goto :goto_94

    .line 145
    :cond_90
    :goto_90
    invoke-virtual {v0, v9}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    goto :goto_a9

    .line 149
    :goto_94
    invoke-virtual {v0, v9}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    throw p0

    .line 153
    :goto_98
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$0:Ljava/lang/Object;

    .line 154
    .line 155
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$1:Ljava/lang/Object;

    .line 156
    .line 157
    iput-object v3, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$2:Ljava/lang/Object;

    .line 158
    .line 159
    iput-object v8, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 160
    .line 161
    iput-byte v6, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->label:B

    .line 162
    .line 163
    invoke-virtual {v0, p0}, Lkotlinx/coroutines/sync/MutexImpl;->lock(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    if-ne p0, v10, :cond_aa

    .line 168
    .line 169
    :goto_a8
    move-object v7, v10

    .line 170
    :goto_a9
    return-object v7

    .line 171
    :cond_aa
    move-object p0, p1

    .line 172
    :goto_ab
    :try_start_ab
    iget-object p1, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->clockMs:Lkotlin/jvm/functions/Function0;

    .line 173
    .line 174
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    check-cast p1, Ljava/lang/Number;

    .line 179
    .line 180
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 181
    .line 182
    .line 183
    move-result-wide v1

    .line 184
    iput-wide v1, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->appUpdateCheckedAtMs:J

    .line 185
    .line 186
    iget-object p1, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightAppUpdate:Lkotlinx/coroutines/DeferredCoroutine;

    .line 187
    .line 188
    iget-object v1, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 189
    .line 190
    if-ne p1, v1, :cond_c4

    .line 191
    .line 192
    iput-object v9, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightAppUpdate:Lkotlinx/coroutines/DeferredCoroutine;
    :try_end_c1
    .catchall {:try_start_ab .. :try_end_c1} :catchall_c2

    .line 193
    .line 194
    goto :goto_c4

    .line 195
    :catchall_c2
    move-exception p0

    .line 196
    goto :goto_c8

    .line 197
    :cond_c4
    :goto_c4
    invoke-virtual {v0, v9}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    throw p0

    .line 201
    :goto_c8
    invoke-virtual {v0, v9}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    throw p0

    .line 205
    :pswitch_cc
    iget-object v0, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->lock:Lkotlinx/coroutines/sync/MutexImpl;

    .line 206
    .line 207
    sget-object v10, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 208
    .line 209
    iget-byte v11, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->label:B

    .line 210
    .line 211
    if-eqz v11, :cond_10c

    .line 212
    .line 213
    if-eq v11, v4, :cond_106

    .line 214
    .line 215
    if-eq v11, v5, :cond_f3

    .line 216
    .line 217
    if-ne v11, v6, :cond_ee

    .line 218
    .line 219
    iget-object v8, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 220
    .line 221
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$2:Ljava/lang/Object;

    .line 222
    .line 223
    move-object v3, v0

    .line 224
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 225
    .line 226
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$1:Ljava/lang/Object;

    .line 227
    .line 228
    check-cast v0, Lkotlinx/coroutines/sync/MutexImpl;

    .line 229
    .line 230
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$0:Ljava/lang/Object;

    .line 231
    .line 232
    check-cast p0, Ljava/lang/Throwable;

    .line 233
    .line 234
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    goto/16 :goto_155

    .line 238
    .line 239
    :cond_ee
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    move-object v7, v9

    .line 243
    goto :goto_153

    .line 244
    :cond_f3
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$2:Ljava/lang/Object;

    .line 245
    .line 246
    move-object v8, v0

    .line 247
    check-cast v8, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 248
    .line 249
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$1:Ljava/lang/Object;

    .line 250
    .line 251
    move-object v3, v0

    .line 252
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 253
    .line 254
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$0:Ljava/lang/Object;

    .line 255
    .line 256
    move-object v0, p0

    .line 257
    check-cast v0, Lkotlinx/coroutines/sync/MutexImpl;

    .line 258
    .line 259
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 260
    .line 261
    .line 262
    goto :goto_12f

    .line 263
    :cond_106
    :try_start_106
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_109
    .catchall {:try_start_106 .. :try_end_109} :catchall_10a

    .line 264
    .line 265
    .line 266
    goto :goto_120

    .line 267
    :catchall_10a
    move-exception p1

    .line 268
    goto :goto_142

    .line 269
    :cond_10c
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 270
    .line 271
    .line 272
    :try_start_10f
    iget-object p1, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->port:Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;

    .line 273
    .line 274
    iput-byte v4, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->label:B

    .line 275
    .line 276
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 277
    .line 278
    invoke-virtual {p1, v1, p0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->executeOffersFetch(ZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object p1
    :try_end_119
    .catchall {:try_start_10f .. :try_end_119} :catchall_10a

    .line 282
    if-ne p1, v10, :cond_11c

    .line 283
    .line 284
    goto :goto_11d

    .line 285
    :cond_11c
    move-object p1, v7

    .line 286
    :goto_11d
    if-ne p1, v10, :cond_120

    .line 287
    .line 288
    goto :goto_152

    .line 289
    :cond_120
    :goto_120
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$0:Ljava/lang/Object;

    .line 290
    .line 291
    iput-object v3, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$1:Ljava/lang/Object;

    .line 292
    .line 293
    iput-object v8, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$2:Ljava/lang/Object;

    .line 294
    .line 295
    iput-byte v5, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->label:B

    .line 296
    .line 297
    invoke-virtual {v0, p0}, Lkotlinx/coroutines/sync/MutexImpl;->lock(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object p0

    .line 301
    if-ne p0, v10, :cond_12f

    .line 302
    .line 303
    goto :goto_152

    .line 304
    :cond_12f
    :goto_12f
    :try_start_12f
    iget-object p0, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightOffers:Lkotlinx/coroutines/DeferredCoroutine;

    .line 305
    .line 306
    iget-object p1, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 307
    .line 308
    if-ne p0, p1, :cond_13a

    .line 309
    .line 310
    iput-object v9, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightOffers:Lkotlinx/coroutines/DeferredCoroutine;
    :try_end_137
    .catchall {:try_start_12f .. :try_end_137} :catchall_138

    .line 311
    .line 312
    goto :goto_13a

    .line 313
    :catchall_138
    move-exception p0

    .line 314
    goto :goto_13e

    .line 315
    :cond_13a
    :goto_13a
    invoke-virtual {v0, v9}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 316
    .line 317
    .line 318
    goto :goto_153

    .line 319
    :goto_13e
    invoke-virtual {v0, v9}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 320
    .line 321
    .line 322
    throw p0

    .line 323
    :goto_142
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$0:Ljava/lang/Object;

    .line 324
    .line 325
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$1:Ljava/lang/Object;

    .line 326
    .line 327
    iput-object v3, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$2:Ljava/lang/Object;

    .line 328
    .line 329
    iput-object v8, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 330
    .line 331
    iput-byte v6, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;->label:B

    .line 332
    .line 333
    invoke-virtual {v0, p0}, Lkotlinx/coroutines/sync/MutexImpl;->lock(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 334
    .line 335
    .line 336
    move-result-object p0

    .line 337
    if-ne p0, v10, :cond_154

    .line 338
    .line 339
    :goto_152
    move-object v7, v10

    .line 340
    :goto_153
    return-object v7

    .line 341
    :cond_154
    move-object p0, p1

    .line 342
    :goto_155
    :try_start_155
    iget-object p1, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightOffers:Lkotlinx/coroutines/DeferredCoroutine;

    .line 343
    .line 344
    iget-object v1, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 345
    .line 346
    if-ne p1, v1, :cond_160

    .line 347
    .line 348
    iput-object v9, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightOffers:Lkotlinx/coroutines/DeferredCoroutine;
    :try_end_15d
    .catchall {:try_start_155 .. :try_end_15d} :catchall_15e

    .line 349
    .line 350
    goto :goto_160

    .line 351
    :catchall_15e
    move-exception p0

    .line 352
    goto :goto_164

    .line 353
    :cond_160
    :goto_160
    invoke-virtual {v0, v9}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 354
    .line 355
    .line 356
    throw p0

    .line 357
    :goto_164
    invoke-virtual {v0, v9}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 358
    .line 359
    .line 360
    throw p0

    .line 361
    :pswitch_data_168
    .packed-switch 0x0
        :pswitch_cc
    .end packed-switch
.end method
