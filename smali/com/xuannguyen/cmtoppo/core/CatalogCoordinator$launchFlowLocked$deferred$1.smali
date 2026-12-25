###### Class com.xuannguyen.cmtoppo.core.CatalogCoordinator$launchFlowLocked$deferred$1 (com.xuannguyen.cmtoppo.core.CatalogCoordinator$launchFlowLocked$deferred$1)
.class public final Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic $bypassEtag:Z

.field public final synthetic $created:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public final synthetic $flowId:Ljava/lang/String;

.field public L$0:Ljava/lang/Object;

.field public L$1:Ljava/lang/Object;

.field public L$2:Ljava/lang/Object;

.field public L$3:Ljava/io/Serializable;

.field public L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public Z$0:Z

.field public label:B

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;Ljava/lang/String;ZLkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;)V
    .registers 6

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->$flowId:Ljava/lang/String;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->$bypassEtag:Z

    .line 6
    .line 7
    iput-object p4, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->$created:Lkotlin/jvm/internal/Ref$ObjectRef;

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
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;

    .line 2
    .line 3
    iget-boolean v3, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->$bypassEtag:Z

    .line 4
    .line 5
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->$created:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->$flowId:Ljava/lang/String;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;-><init>(Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;Ljava/lang/String;ZLkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 12

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->lock:Lkotlinx/coroutines/sync/MutexImpl;

    .line 4
    .line 5
    sget-object v2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 6
    .line 7
    iget-byte v3, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->label:B

    .line 8
    .line 9
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->$created:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 10
    .line 11
    const/4 v5, 0x3

    .line 12
    const/4 v6, 0x2

    .line 13
    const/4 v7, 0x1

    .line 14
    iget-object v8, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->$flowId:Ljava/lang/String;

    .line 15
    .line 16
    const/4 v9, 0x0

    .line 17
    if-eqz v3, :cond_57

    .line 18
    .line 19
    if-eq v3, v7, :cond_51

    .line 20
    .line 21
    if-eq v3, v6, :cond_36

    .line 22
    .line 23
    if-ne v3, v5, :cond_30

    .line 24
    .line 25
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->L$3:Ljava/io/Serializable;

    .line 28
    .line 29
    move-object v8, v0

    .line 30
    check-cast v8, Ljava/lang/String;

    .line 31
    .line 32
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->L$2:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 35
    .line 36
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->L$1:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v1, Lkotlinx/coroutines/sync/MutexImpl;

    .line 39
    .line 40
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->L$0:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, Ljava/lang/Throwable;

    .line 43
    .line 44
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_bb

    .line 48
    .line 49
    :cond_30
    const-string p0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    return-object v9

    .line 55
    :cond_36
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->Z$0:Z

    .line 56
    .line 57
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->L$3:Ljava/io/Serializable;

    .line 58
    .line 59
    move-object v4, v1

    .line 60
    check-cast v4, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 61
    .line 62
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->L$2:Ljava/lang/Object;

    .line 63
    .line 64
    move-object v8, v1

    .line 65
    check-cast v8, Ljava/lang/String;

    .line 66
    .line 67
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->L$1:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 70
    .line 71
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->L$0:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast p0, Lkotlinx/coroutines/sync/MutexImpl;

    .line 74
    .line 75
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    move p1, v0

    .line 79
    move-object v0, v1

    .line 80
    move-object v1, p0

    .line 81
    goto :goto_82

    .line 82
    :cond_51
    :try_start_51
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_54
    .catchall {:try_start_51 .. :try_end_54} :catchall_55

    .line 83
    .line 84
    .line 85
    goto :goto_69

    .line 86
    :catchall_55
    move-exception p1

    .line 87
    goto :goto_a7

    .line 88
    :cond_57
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    :try_start_5a
    iget-object p1, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->port:Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;

    .line 92
    .line 93
    iget-boolean v3, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->$bypassEtag:Z

    .line 94
    .line 95
    iput-byte v7, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->label:B

    .line 96
    .line 97
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 98
    .line 99
    invoke-virtual {p1, v8, v3, p0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->fetchFullRuntimeSingleFlow(Ljava/lang/String;ZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    if-ne p1, v2, :cond_69

    .line 104
    .line 105
    goto :goto_b9

    .line 106
    :cond_69
    :goto_69
    check-cast p1, Ljava/lang/Boolean;

    .line 107
    .line 108
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 109
    .line 110
    .line 111
    move-result p1
    :try_end_6f
    .catchall {:try_start_5a .. :try_end_6f} :catchall_55

    .line 112
    iput-object v1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->L$0:Ljava/lang/Object;

    .line 113
    .line 114
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->L$1:Ljava/lang/Object;

    .line 115
    .line 116
    iput-object v8, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->L$2:Ljava/lang/Object;

    .line 117
    .line 118
    iput-object v4, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->L$3:Ljava/io/Serializable;

    .line 119
    .line 120
    iput-boolean p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->Z$0:Z

    .line 121
    .line 122
    iput-byte v6, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->label:B

    .line 123
    .line 124
    invoke-virtual {v1, p0}, Lkotlinx/coroutines/sync/MutexImpl;->lock(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    if-ne p0, v2, :cond_82

    .line 129
    .line 130
    goto :goto_b9

    .line 131
    :cond_82
    :goto_82
    :try_start_82
    iget-object p0, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightFlows:Ljava/util/HashMap;

    .line 132
    .line 133
    invoke-virtual {p0, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;

    .line 138
    .line 139
    if-eqz p0, :cond_91

    .line 140
    .line 141
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;->deferred:Lkotlinx/coroutines/DeferredCoroutine;

    .line 142
    .line 143
    goto :goto_92

    .line 144
    :catchall_8f
    move-exception p0

    .line 145
    goto :goto_a3

    .line 146
    :cond_91
    move-object p0, v9

    .line 147
    :goto_92
    iget-object v2, v4, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 148
    .line 149
    if-ne p0, v2, :cond_9b

    .line 150
    .line 151
    iget-object p0, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightFlows:Ljava/util/HashMap;

    .line 152
    .line 153
    invoke-virtual {p0, v8}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_9b
    .catchall {:try_start_82 .. :try_end_9b} :catchall_8f

    .line 154
    .line 155
    .line 156
    :cond_9b
    invoke-virtual {v1, v9}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    return-object p0

    .line 164
    :goto_a3
    invoke-virtual {v1, v9}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    throw p0

    .line 168
    :goto_a7
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->L$0:Ljava/lang/Object;

    .line 169
    .line 170
    iput-object v1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->L$1:Ljava/lang/Object;

    .line 171
    .line 172
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->L$2:Ljava/lang/Object;

    .line 173
    .line 174
    iput-object v8, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->L$3:Ljava/io/Serializable;

    .line 175
    .line 176
    iput-object v4, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 177
    .line 178
    iput-byte v5, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;->label:B

    .line 179
    .line 180
    invoke-virtual {v1, p0}, Lkotlinx/coroutines/sync/MutexImpl;->lock(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    if-ne p0, v2, :cond_ba

    .line 185
    .line 186
    :goto_b9
    return-object v2

    .line 187
    :cond_ba
    move-object p0, p1

    .line 188
    :goto_bb
    :try_start_bb
    iget-object p1, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightFlows:Ljava/util/HashMap;

    .line 189
    .line 190
    invoke-virtual {p1, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;

    .line 195
    .line 196
    if-eqz p1, :cond_ca

    .line 197
    .line 198
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;->deferred:Lkotlinx/coroutines/DeferredCoroutine;

    .line 199
    .line 200
    goto :goto_cb

    .line 201
    :catchall_c8
    move-exception p0

    .line 202
    goto :goto_d8

    .line 203
    :cond_ca
    move-object p1, v9

    .line 204
    :goto_cb
    iget-object v2, v4, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 205
    .line 206
    if-ne p1, v2, :cond_d4

    .line 207
    .line 208
    iget-object p1, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightFlows:Ljava/util/HashMap;

    .line 209
    .line 210
    invoke-virtual {p1, v8}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_d4
    .catchall {:try_start_bb .. :try_end_d4} :catchall_c8

    .line 211
    .line 212
    .line 213
    :cond_d4
    invoke-virtual {v1, v9}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    throw p0

    .line 217
    :goto_d8
    invoke-virtual {v1, v9}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 218
    .line 219
    .line 220
    throw p0
.end method
