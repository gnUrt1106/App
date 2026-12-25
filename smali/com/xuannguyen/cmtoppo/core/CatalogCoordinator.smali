###### Class com.xuannguyen.cmtoppo.core.CatalogCoordinator (com.xuannguyen.cmtoppo.core.CatalogCoordinator)
.class public final Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public appUpdateCheckedAtMs:J

.field public catalogCheckedAtMs:J

.field public clockMs:Lkotlin/jvm/functions/Function0;

.field public inFlightAppUpdate:Lkotlinx/coroutines/DeferredCoroutine;

.field public inFlightCatalog:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;

.field public inFlightFlows:Ljava/util/HashMap;

.field public inFlightOffers:Lkotlinx/coroutines/DeferredCoroutine;

.field public lock:Lkotlinx/coroutines/sync/MutexImpl;

.field public port:Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;

.field public scope:Landroidx/lifecycle/viewmodel/internal/CloseableCoroutineScope;


# virtual methods
.method public final checkAppUpdate(ZJLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 16

    .line 1
    instance-of v0, p4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;

    .line 2
    .line 3
    if-eqz v0, :cond_13

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_13

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;->label:I

    .line 18
    .line 19
    goto :goto_18

    .line 20
    :cond_13
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;-><init>(Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 23
    .line 24
    .line 25
    :goto_18
    iget-object p4, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 28
    .line 29
    iget v2, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_41

    .line 34
    .line 35
    if-eq v2, v4, :cond_36

    .line 36
    .line 37
    if-ne v2, v3, :cond_2f

    .line 38
    .line 39
    iget-object p0, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;->L$0:Lkotlinx/coroutines/sync/MutexImpl;

    .line 40
    .line 41
    check-cast p0, Lkotlinx/coroutines/Deferred;

    .line 42
    .line 43
    invoke-static {p4}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto/16 :goto_b0

    .line 47
    .line 48
    :cond_2f
    const-string p0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const/4 p0, 0x0

    .line 54
    return-object p0

    .line 55
    :cond_36
    iget-wide p2, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;->J$0:J

    .line 56
    .line 57
    iget-boolean p1, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;->Z$0:Z

    .line 58
    .line 59
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;->L$0:Lkotlinx/coroutines/sync/MutexImpl;

    .line 60
    .line 61
    invoke-static {p4}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    :cond_3f
    move v6, p1

    .line 65
    goto :goto_55

    .line 66
    :cond_41
    invoke-static {p4}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->lock:Lkotlinx/coroutines/sync/MutexImpl;

    .line 70
    .line 71
    iput-object v2, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;->L$0:Lkotlinx/coroutines/sync/MutexImpl;

    .line 72
    .line 73
    iput-boolean p1, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;->Z$0:Z

    .line 74
    .line 75
    iput-wide p2, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;->J$0:J

    .line 76
    .line 77
    iput v4, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;->label:I

    .line 78
    .line 79
    invoke-virtual {v2, v0}, Lkotlinx/coroutines/sync/MutexImpl;->lock(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p4

    .line 83
    if-ne p4, v1, :cond_3f

    .line 84
    .line 85
    goto :goto_af

    .line 86
    :goto_55
    const/4 v8, 0x0

    .line 87
    :try_start_56
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightAppUpdate:Lkotlinx/coroutines/DeferredCoroutine;

    .line 88
    .line 89
    if-eqz p1, :cond_69

    .line 90
    .line 91
    invoke-virtual {p1}, Lkotlinx/coroutines/JobSupport;->isActive()Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    if-eqz p1, :cond_69

    .line 96
    .line 97
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
    :try_end_62
    .catchall {:try_start_56 .. :try_end_62} :catchall_66

    .line 98
    .line 99
    invoke-virtual {v2, v8}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    return-object p0

    .line 103
    :catchall_66
    move-exception v0

    .line 104
    move-object p0, v0

    .line 105
    goto :goto_b3

    .line 106
    :cond_69
    :try_start_69
    iget-wide v4, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->appUpdateCheckedAtMs:J

    .line 107
    .line 108
    const-wide/high16 v9, -0x8000000000000000L

    .line 109
    .line 110
    cmp-long p1, v4, v9

    .line 111
    .line 112
    if-nez p1, :cond_77

    .line 113
    .line 114
    const-wide v4, 0x7fffffffffffffffL

    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    goto :goto_79

    .line 120
    :cond_77
    sub-long v4, p2, v4

    .line 121
    .line 122
    :goto_79
    if-nez v6, :cond_88

    .line 123
    .line 124
    const-wide/32 v9, 0x493e0

    .line 125
    .line 126
    .line 127
    cmp-long p1, v4, v9

    .line 128
    .line 129
    if-gez p1, :cond_88

    .line 130
    .line 131
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
    :try_end_84
    .catchall {:try_start_69 .. :try_end_84} :catchall_66

    .line 132
    .line 133
    invoke-virtual {v2, v8}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    return-object p0

    .line 137
    :cond_88
    :try_start_88
    new-instance v7, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 138
    .line 139
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 140
    .line 141
    .line 142
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->scope:Landroidx/lifecycle/viewmodel/internal/CloseableCoroutineScope;

    .line 143
    .line 144
    new-instance v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;

    .line 145
    .line 146
    const/4 v9, 0x1

    .line 147
    move-object v5, p0

    .line 148
    invoke-direct/range {v4 .. v9}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;-><init>(Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;ZLkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;B)V

    .line 149
    .line 150
    .line 151
    invoke-static {p1, v4}, Lkotlinx/coroutines/DelayKt;->async$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/DeferredCoroutine;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    iput-object p0, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 156
    .line 157
    iput-object p0, v5, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightAppUpdate:Lkotlinx/coroutines/DeferredCoroutine;
    :try_end_9e
    .catchall {:try_start_88 .. :try_end_9e} :catchall_66

    .line 158
    .line 159
    invoke-virtual {v2, v8}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    iput-object v8, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;->L$0:Lkotlinx/coroutines/sync/MutexImpl;

    .line 163
    .line 164
    iput-boolean v6, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;->Z$0:Z

    .line 165
    .line 166
    iput-wide p2, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;->J$0:J

    .line 167
    .line 168
    iput v3, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;->label:I

    .line 169
    .line 170
    invoke-virtual {p0, v0}, Lkotlinx/coroutines/JobSupport;->awaitInternal(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object p0

    .line 174
    if-ne p0, v1, :cond_b0

    .line 175
    .line 176
    :goto_af
    return-object v1

    .line 177
    :cond_b0
    :goto_b0
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 178
    .line 179
    return-object p0

    .line 180
    :goto_b3
    invoke-virtual {v2, v8}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    throw p0
.end method

.method public final ensureFlowRuntime(Ljava/lang/String;ZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p3

    .line 4
    .line 5
    iget-object v2, v1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightFlows:Ljava/util/HashMap;

    .line 6
    .line 7
    iget-object v3, v1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->lock:Lkotlinx/coroutines/sync/MutexImpl;

    .line 8
    .line 9
    instance-of v4, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;

    .line 10
    .line 11
    if-eqz v4, :cond_1b

    .line 12
    .line 13
    move-object v4, v0

    .line 14
    check-cast v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;

    .line 15
    .line 16
    iget v5, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->label:I

    .line 17
    .line 18
    const/high16 v6, -0x80000000

    .line 19
    .line 20
    and-int v7, v5, v6

    .line 21
    .line 22
    if-eqz v7, :cond_1b

    .line 23
    .line 24
    sub-int/2addr v5, v6

    .line 25
    iput v5, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->label:I

    .line 26
    .line 27
    goto :goto_20

    .line 28
    :cond_1b
    new-instance v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;

    .line 29
    .line 30
    invoke-direct {v4, v1, v0}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;-><init>(Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 31
    .line 32
    .line 33
    :goto_20
    iget-object v0, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->result:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v5, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 36
    .line 37
    iget v6, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->label:I

    .line 38
    .line 39
    const/4 v7, 0x5

    .line 40
    const/4 v8, 0x4

    .line 41
    const/4 v9, 0x3

    .line 42
    const/4 v10, 0x2

    .line 43
    const/4 v11, 0x1

    .line 44
    const/4 v12, 0x0

    .line 45
    if-eqz v6, :cond_78

    .line 46
    .line 47
    if-eq v6, v11, :cond_6a

    .line 48
    .line 49
    if-eq v6, v10, :cond_66

    .line 50
    .line 51
    if-eq v6, v9, :cond_56

    .line 52
    .line 53
    if-eq v6, v8, :cond_46

    .line 54
    .line 55
    if-ne v6, v7, :cond_40

    .line 56
    .line 57
    iget-object v1, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$3:Lkotlinx/coroutines/sync/MutexImpl;

    .line 58
    .line 59
    check-cast v1, Lkotlinx/coroutines/Deferred;

    .line 60
    .line 61
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    return-object v0

    .line 65
    :cond_40
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 66
    .line 67
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    return-object v12

    .line 71
    :cond_46
    iget-boolean v3, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->Z$0:Z

    .line 72
    .line 73
    iget-object v6, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$3:Lkotlinx/coroutines/sync/MutexImpl;

    .line 74
    .line 75
    iget-object v8, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$0:Ljava/lang/String;

    .line 76
    .line 77
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    move-object/from16 v17, v6

    .line 81
    .line 82
    move v6, v3

    .line 83
    move-object/from16 v3, v17

    .line 84
    .line 85
    goto/16 :goto_12c

    .line 86
    .line 87
    :cond_56
    iget-boolean v6, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->Z$0:Z

    .line 88
    .line 89
    iget-object v9, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$3:Lkotlinx/coroutines/sync/MutexImpl;

    .line 90
    .line 91
    check-cast v9, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 92
    .line 93
    iget-object v9, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$0:Ljava/lang/String;

    .line 94
    .line 95
    :try_start_5e
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_61
    .catchall {:try_start_5e .. :try_end_61} :catchall_63

    .line 96
    .line 97
    .line 98
    goto/16 :goto_10d

    .line 99
    .line 100
    :catchall_63
    move-exception v0

    .line 101
    goto/16 :goto_115

    .line 102
    .line 103
    :cond_66
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    return-object v0

    .line 107
    :cond_6a
    iget-boolean v6, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->Z$0:Z

    .line 108
    .line 109
    iget-object v13, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$3:Lkotlinx/coroutines/sync/MutexImpl;

    .line 110
    .line 111
    iget-object v14, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 112
    .line 113
    iget-object v15, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$1:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 114
    .line 115
    iget-object v7, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$0:Ljava/lang/String;

    .line 116
    .line 117
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    goto :goto_a8

    .line 121
    :cond_78
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    invoke-static/range {p1 .. p1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-eqz v0, :cond_84

    .line 129
    .line 130
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 131
    .line 132
    return-object v0

    .line 133
    :cond_84
    new-instance v15, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 134
    .line 135
    invoke-direct {v15}, Ljava/lang/Object;-><init>()V

    .line 136
    .line 137
    .line 138
    new-instance v14, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 139
    .line 140
    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    .line 141
    .line 142
    .line 143
    move-object/from16 v0, p1

    .line 144
    .line 145
    iput-object v0, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$0:Ljava/lang/String;

    .line 146
    .line 147
    iput-object v15, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$1:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 148
    .line 149
    iput-object v14, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 150
    .line 151
    iput-object v3, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$3:Lkotlinx/coroutines/sync/MutexImpl;

    .line 152
    .line 153
    move/from16 v6, p2

    .line 154
    .line 155
    iput-boolean v6, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->Z$0:Z

    .line 156
    .line 157
    iput v11, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->label:I

    .line 158
    .line 159
    invoke-virtual {v3, v4}, Lkotlinx/coroutines/sync/MutexImpl;->lock(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v7

    .line 163
    if-ne v7, v5, :cond_a6

    .line 164
    .line 165
    goto/16 :goto_162

    .line 166
    .line 167
    :cond_a6
    move-object v7, v0

    .line 168
    move-object v13, v3

    .line 169
    :goto_a8
    :try_start_a8
    invoke-virtual {v2, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;

    .line 174
    .line 175
    if-eqz v0, :cond_cc

    .line 176
    .line 177
    iget-object v11, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;->deferred:Lkotlinx/coroutines/DeferredCoroutine;

    .line 178
    .line 179
    invoke-virtual {v11}, Lkotlinx/coroutines/JobSupport;->isActive()Z

    .line 180
    .line 181
    .line 182
    move-result v16

    .line 183
    if-eqz v16, :cond_cc

    .line 184
    .line 185
    if-eqz v6, :cond_c7

    .line 186
    .line 187
    iget-boolean v0, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;->bypassEtag:Z

    .line 188
    .line 189
    if-eqz v0, :cond_bf

    .line 190
    .line 191
    goto :goto_c7

    .line 192
    :cond_bf
    iput-object v11, v15, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 193
    .line 194
    iput-object v12, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 195
    .line 196
    goto :goto_d4

    .line 197
    :catchall_c4
    move-exception v0

    .line 198
    goto/16 :goto_168

    .line 199
    .line 200
    :cond_c7
    :goto_c7
    iput-object v12, v15, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 201
    .line 202
    iput-object v11, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 203
    .line 204
    goto :goto_d4

    .line 205
    :cond_cc
    iput-object v12, v15, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 206
    .line 207
    invoke-virtual {v1, v7, v6}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->launchFlowLocked(Ljava/lang/String;Z)Lkotlinx/coroutines/DeferredCoroutine;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    iput-object v0, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;
    :try_end_d4
    .catchall {:try_start_a8 .. :try_end_d4} :catchall_c4

    .line 212
    .line 213
    :goto_d4
    invoke-virtual {v13, v12}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    iget-object v0, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 217
    .line 218
    if-eqz v0, :cond_f2

    .line 219
    .line 220
    check-cast v0, Lkotlinx/coroutines/Deferred;

    .line 221
    .line 222
    iput-object v12, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$0:Ljava/lang/String;

    .line 223
    .line 224
    iput-object v12, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$1:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 225
    .line 226
    iput-object v12, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 227
    .line 228
    iput-object v12, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$3:Lkotlinx/coroutines/sync/MutexImpl;

    .line 229
    .line 230
    iput-boolean v6, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->Z$0:Z

    .line 231
    .line 232
    iput v10, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->label:I

    .line 233
    .line 234
    invoke-interface {v0, v4}, Lkotlinx/coroutines/Deferred;->await(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    if-ne v0, v5, :cond_f1

    .line 239
    .line 240
    goto/16 :goto_162

    .line 241
    .line 242
    :cond_f1
    return-object v0

    .line 243
    :cond_f2
    :try_start_f2
    iget-object v0, v15, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 244
    .line 245
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 246
    .line 247
    .line 248
    check-cast v0, Lkotlinx/coroutines/Deferred;

    .line 249
    .line 250
    iput-object v7, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$0:Ljava/lang/String;

    .line 251
    .line 252
    iput-object v12, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$1:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 253
    .line 254
    iput-object v12, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 255
    .line 256
    iput-object v12, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$3:Lkotlinx/coroutines/sync/MutexImpl;

    .line 257
    .line 258
    iput-boolean v6, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->Z$0:Z

    .line 259
    .line 260
    iput v9, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->label:I

    .line 261
    .line 262
    invoke-interface {v0, v4}, Lkotlinx/coroutines/Deferred;->await(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v0
    :try_end_109
    .catchall {:try_start_f2 .. :try_end_109} :catchall_113

    .line 266
    if-ne v0, v5, :cond_10c

    .line 267
    .line 268
    goto :goto_162

    .line 269
    :cond_10c
    move-object v9, v7

    .line 270
    :goto_10d
    :try_start_10d
    check-cast v0, Ljava/lang/Boolean;

    .line 271
    .line 272
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_112
    .catchall {:try_start_10d .. :try_end_112} :catchall_63

    .line 273
    .line 274
    .line 275
    goto :goto_118

    .line 276
    :catchall_113
    move-exception v0

    .line 277
    move-object v9, v7

    .line 278
    :goto_115
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 279
    .line 280
    .line 281
    :goto_118
    iput-object v9, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$0:Ljava/lang/String;

    .line 282
    .line 283
    iput-object v12, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$1:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 284
    .line 285
    iput-object v12, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 286
    .line 287
    iput-object v3, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$3:Lkotlinx/coroutines/sync/MutexImpl;

    .line 288
    .line 289
    iput-boolean v6, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->Z$0:Z

    .line 290
    .line 291
    iput v8, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->label:I

    .line 292
    .line 293
    invoke-virtual {v3, v4}, Lkotlinx/coroutines/sync/MutexImpl;->lock(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    if-ne v0, v5, :cond_12b

    .line 298
    .line 299
    goto :goto_162

    .line 300
    :cond_12b
    move-object v8, v9

    .line 301
    :goto_12c
    :try_start_12c
    invoke-virtual {v2, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;

    .line 306
    .line 307
    if-eqz v0, :cond_145

    .line 308
    .line 309
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;->deferred:Lkotlinx/coroutines/DeferredCoroutine;

    .line 310
    .line 311
    invoke-virtual {v2}, Lkotlinx/coroutines/JobSupport;->isActive()Z

    .line 312
    .line 313
    .line 314
    move-result v2

    .line 315
    if-eqz v2, :cond_145

    .line 316
    .line 317
    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;->bypassEtag:Z

    .line 318
    .line 319
    if-eqz v2, :cond_145

    .line 320
    .line 321
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;->deferred:Lkotlinx/coroutines/DeferredCoroutine;

    .line 322
    .line 323
    goto :goto_14a

    .line 324
    :catchall_143
    move-exception v0

    .line 325
    goto :goto_164

    .line 326
    :cond_145
    const/4 v2, 0x1

    .line 327
    invoke-virtual {v1, v8, v2}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->launchFlowLocked(Ljava/lang/String;Z)Lkotlinx/coroutines/DeferredCoroutine;

    .line 328
    .line 329
    .line 330
    move-result-object v0
    :try_end_14a
    .catchall {:try_start_12c .. :try_end_14a} :catchall_143

    .line 331
    :goto_14a
    invoke-virtual {v3, v12}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 332
    .line 333
    .line 334
    iput-object v12, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$0:Ljava/lang/String;

    .line 335
    .line 336
    iput-object v12, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$1:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 337
    .line 338
    iput-object v12, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 339
    .line 340
    iput-object v12, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->L$3:Lkotlinx/coroutines/sync/MutexImpl;

    .line 341
    .line 342
    iput-boolean v6, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->Z$0:Z

    .line 343
    .line 344
    const/4 v1, 0x5

    .line 345
    iput v1, v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->label:I

    .line 346
    .line 347
    invoke-virtual {v0, v4}, Lkotlinx/coroutines/JobSupport;->awaitInternal(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 348
    .line 349
    .line 350
    move-result-object v0

    .line 351
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 352
    .line 353
    if-ne v0, v5, :cond_163

    .line 354
    .line 355
    :goto_162
    return-object v5

    .line 356
    :cond_163
    return-object v0

    .line 357
    :goto_164
    invoke-virtual {v3, v12}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 358
    .line 359
    .line 360
    throw v0

    .line 361
    :goto_168
    invoke-virtual {v13, v12}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 362
    .line 363
    .line 364
    throw v0
.end method

.method public final invalidateCatalogTtl(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 7

    .line 1
    instance-of v0, p1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$invalidateCatalogTtl$1;

    .line 2
    .line 3
    if-eqz v0, :cond_13

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$invalidateCatalogTtl$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$invalidateCatalogTtl$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_13

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$invalidateCatalogTtl$1;->label:I

    .line 18
    .line 19
    goto :goto_18

    .line 20
    :cond_13
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$invalidateCatalogTtl$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$invalidateCatalogTtl$1;-><init>(Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 23
    .line 24
    .line 25
    :goto_18
    iget-object p1, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$invalidateCatalogTtl$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 28
    .line 29
    iget v2, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$invalidateCatalogTtl$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v2, :cond_30

    .line 34
    .line 35
    if-ne v2, v3, :cond_2a

    .line 36
    .line 37
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$invalidateCatalogTtl$1;->L$0:Lkotlinx/coroutines/sync/MutexImpl;

    .line 38
    .line 39
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_41

    .line 43
    :cond_2a
    const-string p0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    .line 45
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    return-object v4

    .line 49
    :cond_30
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->lock:Lkotlinx/coroutines/sync/MutexImpl;

    .line 53
    .line 54
    iput-object p1, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$invalidateCatalogTtl$1;->L$0:Lkotlinx/coroutines/sync/MutexImpl;

    .line 55
    .line 56
    iput v3, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$invalidateCatalogTtl$1;->label:I

    .line 57
    .line 58
    invoke-virtual {p1, v0}, Lkotlinx/coroutines/sync/MutexImpl;->lock(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-ne v0, v1, :cond_40

    .line 63
    .line 64
    return-object v1

    .line 65
    :cond_40
    move-object v0, p1

    .line 66
    :goto_41
    const-wide/high16 v1, -0x8000000000000000L

    .line 67
    .line 68
    :try_start_43
    iput-wide v1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->catalogCheckedAtMs:J
    :try_end_45
    .catchall {:try_start_43 .. :try_end_45} :catchall_4b

    .line 69
    .line 70
    invoke-virtual {v0, v4}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 74
    .line 75
    return-object p0

    .line 76
    :catchall_4b
    move-exception p0

    .line 77
    invoke-virtual {v0, v4}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    throw p0
.end method

.method public final launchCatalogLocked(ZZ)Lkotlinx/coroutines/DeferredCoroutine;
    .registers 10

    .line 1
    new-instance v4, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2
    .line 3
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v6, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->scope:Landroidx/lifecycle/viewmodel/internal/CloseableCoroutineScope;

    .line 7
    .line 8
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;

    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    move-object v1, p0

    .line 12
    move v2, p1

    .line 13
    move v3, p2

    .line 14
    invoke-direct/range {v0 .. v5}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchCatalogLocked$deferred$1;-><init>(Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;ZZLkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v6, v0}, Lkotlinx/coroutines/DelayKt;->async$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/DeferredCoroutine;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    iput-object p0, v4, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 22
    .line 23
    new-instance p1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;

    .line 24
    .line 25
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-boolean v3, p1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;->bypassEtag:Z

    .line 29
    .line 30
    iput-object p0, p1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;->deferred:Lkotlinx/coroutines/DeferredCoroutine;

    .line 31
    .line 32
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 33
    .line 34
    .line 35
    iput-object p1, v1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightCatalog:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;

    .line 36
    .line 37
    return-object p0
.end method

.method public final launchFlowLocked(Ljava/lang/String;Z)Lkotlinx/coroutines/DeferredCoroutine;
    .registers 10

    .line 1
    new-instance v4, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2
    .line 3
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v6, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->scope:Landroidx/lifecycle/viewmodel/internal/CloseableCoroutineScope;

    .line 7
    .line 8
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;

    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    move-object v1, p0

    .line 12
    move-object v2, p1

    .line 13
    move v3, p2

    .line 14
    invoke-direct/range {v0 .. v5}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$launchFlowLocked$deferred$1;-><init>(Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;Ljava/lang/String;ZLkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v6, v0}, Lkotlinx/coroutines/DelayKt;->async$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/DeferredCoroutine;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    iput-object p0, v4, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 22
    .line 23
    iget-object p1, v1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightFlows:Ljava/util/HashMap;

    .line 24
    .line 25
    new-instance p2, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;

    .line 26
    .line 27
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-boolean v3, p2, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;->bypassEtag:Z

    .line 31
    .line 32
    iput-object p0, p2, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;->deferred:Lkotlinx/coroutines/DeferredCoroutine;

    .line 33
    .line 34
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v2, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    return-object p0
.end method

.method public final refreshCatalog(ZZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p3

    .line 4
    .line 5
    iget-object v2, v1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->lock:Lkotlinx/coroutines/sync/MutexImpl;

    .line 6
    .line 7
    instance-of v3, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;

    .line 8
    .line 9
    if-eqz v3, :cond_19

    .line 10
    .line 11
    move-object v3, v0

    .line 12
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;

    .line 13
    .line 14
    iget v4, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->label:I

    .line 15
    .line 16
    const/high16 v5, -0x80000000

    .line 17
    .line 18
    and-int v6, v4, v5

    .line 19
    .line 20
    if-eqz v6, :cond_19

    .line 21
    .line 22
    sub-int/2addr v4, v5

    .line 23
    iput v4, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->label:I

    .line 24
    .line 25
    goto :goto_1e

    .line 26
    :cond_19
    new-instance v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;

    .line 27
    .line 28
    invoke-direct {v3, v1, v0}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;-><init>(Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 29
    .line 30
    .line 31
    :goto_1e
    iget-object v0, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->result:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v4, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 34
    .line 35
    iget v5, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->label:I

    .line 36
    .line 37
    const/4 v6, 0x5

    .line 38
    const/4 v7, 0x4

    .line 39
    const/4 v8, 0x3

    .line 40
    const/4 v9, 0x2

    .line 41
    const/4 v10, 0x1

    .line 42
    const/4 v11, 0x0

    .line 43
    if-eqz v5, :cond_74

    .line 44
    .line 45
    if-eq v5, v10, :cond_66

    .line 46
    .line 47
    if-eq v5, v9, :cond_62

    .line 48
    .line 49
    if-eq v5, v8, :cond_52

    .line 50
    .line 51
    if-eq v5, v7, :cond_44

    .line 52
    .line 53
    if-ne v5, v6, :cond_3e

    .line 54
    .line 55
    iget-object v1, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->L$2:Lkotlinx/coroutines/sync/MutexImpl;

    .line 56
    .line 57
    check-cast v1, Lkotlinx/coroutines/Deferred;

    .line 58
    .line 59
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return-object v0

    .line 63
    :cond_3e
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 64
    .line 65
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    return-object v11

    .line 69
    :cond_44
    iget-boolean v2, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->Z$1:Z

    .line 70
    .line 71
    iget-boolean v5, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->Z$0:Z

    .line 72
    .line 73
    iget-object v7, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->L$2:Lkotlinx/coroutines/sync/MutexImpl;

    .line 74
    .line 75
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    move v8, v5

    .line 79
    move v5, v2

    .line 80
    move-object v2, v7

    .line 81
    goto/16 :goto_11a

    .line 82
    .line 83
    :cond_52
    iget-boolean v5, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->Z$1:Z

    .line 84
    .line 85
    iget-boolean v8, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->Z$0:Z

    .line 86
    .line 87
    iget-object v9, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->L$2:Lkotlinx/coroutines/sync/MutexImpl;

    .line 88
    .line 89
    check-cast v9, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 90
    .line 91
    :try_start_5a
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_5d
    .catchall {:try_start_5a .. :try_end_5d} :catchall_5f

    .line 92
    .line 93
    .line 94
    goto/16 :goto_fc

    .line 95
    .line 96
    :catchall_5f
    move-exception v0

    .line 97
    goto/16 :goto_104

    .line 98
    .line 99
    :cond_62
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    return-object v0

    .line 103
    :cond_66
    iget-boolean v5, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->Z$1:Z

    .line 104
    .line 105
    iget-boolean v12, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->Z$0:Z

    .line 106
    .line 107
    iget-object v13, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->L$2:Lkotlinx/coroutines/sync/MutexImpl;

    .line 108
    .line 109
    iget-object v14, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->L$1:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 110
    .line 111
    iget-object v15, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->L$0:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 112
    .line 113
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    goto :goto_9b

    .line 117
    :cond_74
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    new-instance v15, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 121
    .line 122
    invoke-direct {v15}, Ljava/lang/Object;-><init>()V

    .line 123
    .line 124
    .line 125
    new-instance v14, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 126
    .line 127
    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    .line 128
    .line 129
    .line 130
    iput-object v15, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->L$0:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 131
    .line 132
    iput-object v14, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->L$1:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 133
    .line 134
    iput-object v2, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->L$2:Lkotlinx/coroutines/sync/MutexImpl;

    .line 135
    .line 136
    move/from16 v0, p1

    .line 137
    .line 138
    iput-boolean v0, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->Z$0:Z

    .line 139
    .line 140
    move/from16 v5, p2

    .line 141
    .line 142
    iput-boolean v5, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->Z$1:Z

    .line 143
    .line 144
    iput v10, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->label:I

    .line 145
    .line 146
    invoke-virtual {v2, v3}, Lkotlinx/coroutines/sync/MutexImpl;->lock(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v12

    .line 150
    if-ne v12, v4, :cond_99

    .line 151
    .line 152
    goto/16 :goto_14b

    .line 153
    .line 154
    :cond_99
    move v12, v0

    .line 155
    move-object v13, v2

    .line 156
    :goto_9b
    :try_start_9b
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightCatalog:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;

    .line 157
    .line 158
    if-eqz v0, :cond_bb

    .line 159
    .line 160
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;->deferred:Lkotlinx/coroutines/DeferredCoroutine;

    .line 161
    .line 162
    invoke-virtual {v6}, Lkotlinx/coroutines/JobSupport;->isActive()Z

    .line 163
    .line 164
    .line 165
    move-result v16

    .line 166
    if-eqz v16, :cond_bb

    .line 167
    .line 168
    if-eqz v5, :cond_b6

    .line 169
    .line 170
    iget-boolean v0, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;->bypassEtag:Z

    .line 171
    .line 172
    if-eqz v0, :cond_ae

    .line 173
    .line 174
    goto :goto_b6

    .line 175
    :cond_ae
    iput-object v6, v15, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 176
    .line 177
    iput-object v11, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 178
    .line 179
    goto :goto_c3

    .line 180
    :catchall_b3
    move-exception v0

    .line 181
    goto/16 :goto_151

    .line 182
    .line 183
    :cond_b6
    :goto_b6
    iput-object v11, v15, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 184
    .line 185
    iput-object v6, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 186
    .line 187
    goto :goto_c3

    .line 188
    :cond_bb
    iput-object v11, v15, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 189
    .line 190
    invoke-virtual {v1, v12, v5}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->launchCatalogLocked(ZZ)Lkotlinx/coroutines/DeferredCoroutine;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    iput-object v0, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;
    :try_end_c3
    .catchall {:try_start_9b .. :try_end_c3} :catchall_b3

    .line 195
    .line 196
    :goto_c3
    invoke-virtual {v13, v11}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    iget-object v0, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 200
    .line 201
    if-eqz v0, :cond_e1

    .line 202
    .line 203
    check-cast v0, Lkotlinx/coroutines/Deferred;

    .line 204
    .line 205
    iput-object v11, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->L$0:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 206
    .line 207
    iput-object v11, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->L$1:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 208
    .line 209
    iput-object v11, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->L$2:Lkotlinx/coroutines/sync/MutexImpl;

    .line 210
    .line 211
    iput-boolean v12, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->Z$0:Z

    .line 212
    .line 213
    iput-boolean v5, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->Z$1:Z

    .line 214
    .line 215
    iput v9, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->label:I

    .line 216
    .line 217
    invoke-interface {v0, v3}, Lkotlinx/coroutines/Deferred;->await(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    if-ne v0, v4, :cond_e0

    .line 222
    .line 223
    goto/16 :goto_14b

    .line 224
    .line 225
    :cond_e0
    return-object v0

    .line 226
    :cond_e1
    :try_start_e1
    iget-object v0, v15, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 227
    .line 228
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 229
    .line 230
    .line 231
    check-cast v0, Lkotlinx/coroutines/Deferred;

    .line 232
    .line 233
    iput-object v11, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->L$0:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 234
    .line 235
    iput-object v11, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->L$1:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 236
    .line 237
    iput-object v11, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->L$2:Lkotlinx/coroutines/sync/MutexImpl;

    .line 238
    .line 239
    iput-boolean v12, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->Z$0:Z

    .line 240
    .line 241
    iput-boolean v5, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->Z$1:Z

    .line 242
    .line 243
    iput v8, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->label:I

    .line 244
    .line 245
    invoke-interface {v0, v3}, Lkotlinx/coroutines/Deferred;->await(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v0
    :try_end_f8
    .catchall {:try_start_e1 .. :try_end_f8} :catchall_102

    .line 249
    if-ne v0, v4, :cond_fb

    .line 250
    .line 251
    goto :goto_14b

    .line 252
    :cond_fb
    move v8, v12

    .line 253
    :goto_fc
    :try_start_fc
    check-cast v0, Ljava/lang/Boolean;

    .line 254
    .line 255
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_101
    .catchall {:try_start_fc .. :try_end_101} :catchall_5f

    .line 256
    .line 257
    .line 258
    goto :goto_107

    .line 259
    :catchall_102
    move-exception v0

    .line 260
    move v8, v12

    .line 261
    :goto_104
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 262
    .line 263
    .line 264
    :goto_107
    iput-object v11, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->L$0:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 265
    .line 266
    iput-object v11, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->L$1:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 267
    .line 268
    iput-object v2, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->L$2:Lkotlinx/coroutines/sync/MutexImpl;

    .line 269
    .line 270
    iput-boolean v8, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->Z$0:Z

    .line 271
    .line 272
    iput-boolean v5, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->Z$1:Z

    .line 273
    .line 274
    iput v7, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->label:I

    .line 275
    .line 276
    invoke-virtual {v2, v3}, Lkotlinx/coroutines/sync/MutexImpl;->lock(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    if-ne v0, v4, :cond_11a

    .line 281
    .line 282
    goto :goto_14b

    .line 283
    :cond_11a
    :goto_11a
    :try_start_11a
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightCatalog:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;

    .line 284
    .line 285
    if-eqz v0, :cond_12f

    .line 286
    .line 287
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;->deferred:Lkotlinx/coroutines/DeferredCoroutine;

    .line 288
    .line 289
    invoke-virtual {v6}, Lkotlinx/coroutines/JobSupport;->isActive()Z

    .line 290
    .line 291
    .line 292
    move-result v6

    .line 293
    if-eqz v6, :cond_12f

    .line 294
    .line 295
    iget-boolean v6, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;->bypassEtag:Z

    .line 296
    .line 297
    if-eqz v6, :cond_12f

    .line 298
    .line 299
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;->deferred:Lkotlinx/coroutines/DeferredCoroutine;

    .line 300
    .line 301
    goto :goto_133

    .line 302
    :catchall_12d
    move-exception v0

    .line 303
    goto :goto_14d

    .line 304
    :cond_12f
    invoke-virtual {v1, v8, v10}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->launchCatalogLocked(ZZ)Lkotlinx/coroutines/DeferredCoroutine;

    .line 305
    .line 306
    .line 307
    move-result-object v0
    :try_end_133
    .catchall {:try_start_11a .. :try_end_133} :catchall_12d

    .line 308
    :goto_133
    invoke-virtual {v2, v11}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 309
    .line 310
    .line 311
    iput-object v11, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->L$0:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 312
    .line 313
    iput-object v11, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->L$1:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 314
    .line 315
    iput-object v11, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->L$2:Lkotlinx/coroutines/sync/MutexImpl;

    .line 316
    .line 317
    iput-boolean v8, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->Z$0:Z

    .line 318
    .line 319
    iput-boolean v5, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->Z$1:Z

    .line 320
    .line 321
    const/4 v1, 0x5

    .line 322
    iput v1, v3, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->label:I

    .line 323
    .line 324
    invoke-virtual {v0, v3}, Lkotlinx/coroutines/JobSupport;->awaitInternal(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 329
    .line 330
    if-ne v0, v4, :cond_14c

    .line 331
    .line 332
    :goto_14b
    return-object v4

    .line 333
    :cond_14c
    return-object v0

    .line 334
    :goto_14d
    invoke-virtual {v2, v11}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 335
    .line 336
    .line 337
    throw v0

    .line 338
    :goto_151
    invoke-virtual {v13, v11}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 339
    .line 340
    .line 341
    throw v0
.end method

.method public final refreshOffers(ZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 13

    .line 1
    instance-of v0, p2, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$1;

    .line 2
    .line 3
    if-eqz v0, :cond_13

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_13

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$1;->label:I

    .line 18
    .line 19
    goto :goto_18

    .line 20
    :cond_13
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$1;-><init>(Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 23
    .line 24
    .line 25
    :goto_18
    iget-object p2, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 28
    .line 29
    iget v2, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3e

    .line 34
    .line 35
    if-eq v2, v4, :cond_35

    .line 36
    .line 37
    if-ne v2, v3, :cond_2e

    .line 38
    .line 39
    iget-object p0, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$1;->L$0:Lkotlinx/coroutines/sync/MutexImpl;

    .line 40
    .line 41
    check-cast p0, Lkotlinx/coroutines/Deferred;

    .line 42
    .line 43
    invoke-static {p2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_85

    .line 47
    :cond_2e
    const-string p0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const/4 p0, 0x0

    .line 53
    return-object p0

    .line 54
    :cond_35
    iget-boolean p1, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$1;->Z$0:Z

    .line 55
    .line 56
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$1;->L$0:Lkotlinx/coroutines/sync/MutexImpl;

    .line 57
    .line 58
    invoke-static {p2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    :cond_3c
    move v6, p1

    .line 62
    goto :goto_50

    .line 63
    :cond_3e
    invoke-static {p2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->lock:Lkotlinx/coroutines/sync/MutexImpl;

    .line 67
    .line 68
    iput-object v2, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$1;->L$0:Lkotlinx/coroutines/sync/MutexImpl;

    .line 69
    .line 70
    iput-boolean p1, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$1;->Z$0:Z

    .line 71
    .line 72
    iput v4, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$1;->label:I

    .line 73
    .line 74
    invoke-virtual {v2, v0}, Lkotlinx/coroutines/sync/MutexImpl;->lock(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    if-ne p2, v1, :cond_3c

    .line 79
    .line 80
    goto :goto_84

    .line 81
    :goto_50
    const/4 v8, 0x0

    .line 82
    :try_start_51
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightOffers:Lkotlinx/coroutines/DeferredCoroutine;

    .line 83
    .line 84
    if-eqz p1, :cond_5f

    .line 85
    .line 86
    invoke-virtual {p1}, Lkotlinx/coroutines/JobSupport;->isActive()Z

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    if-eqz p2, :cond_5f

    .line 91
    .line 92
    goto :goto_75

    .line 93
    :catchall_5c
    move-exception v0

    .line 94
    move-object p0, v0

    .line 95
    goto :goto_88

    .line 96
    :cond_5f
    new-instance v7, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 97
    .line 98
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 99
    .line 100
    .line 101
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->scope:Landroidx/lifecycle/viewmodel/internal/CloseableCoroutineScope;

    .line 102
    .line 103
    new-instance v4, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;

    .line 104
    .line 105
    const/4 v9, 0x0

    .line 106
    move-object v5, p0

    .line 107
    invoke-direct/range {v4 .. v9}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$deferred$1$next$1;-><init>(Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;ZLkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;B)V

    .line 108
    .line 109
    .line 110
    invoke-static {p1, v4}, Lkotlinx/coroutines/DelayKt;->async$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/DeferredCoroutine;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    iput-object p1, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 115
    .line 116
    iput-object p1, v5, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->inFlightOffers:Lkotlinx/coroutines/DeferredCoroutine;
    :try_end_75
    .catchall {:try_start_51 .. :try_end_75} :catchall_5c

    .line 117
    .line 118
    :goto_75
    invoke-virtual {v2, v8}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    iput-object v8, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$1;->L$0:Lkotlinx/coroutines/sync/MutexImpl;

    .line 122
    .line 123
    iput-boolean v6, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$1;->Z$0:Z

    .line 124
    .line 125
    iput v3, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$1;->label:I

    .line 126
    .line 127
    invoke-virtual {p1, v0}, Lkotlinx/coroutines/JobSupport;->awaitInternal(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    if-ne p0, v1, :cond_85

    .line 132
    .line 133
    :goto_84
    return-object v1

    .line 134
    :cond_85
    :goto_85
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 135
    .line 136
    return-object p0

    .line 137
    :goto_88
    invoke-virtual {v2, v8}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    throw p0
.end method

.method public final shouldRefreshCatalog(ZZZZJLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 13

    .line 1
    instance-of v0, p7, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;

    .line 2
    .line 3
    if-eqz v0, :cond_13

    .line 4
    .line 5
    move-object v0, p7

    .line 6
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_13

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;->label:I

    .line 18
    .line 19
    goto :goto_18

    .line 20
    :cond_13
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p7}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;-><init>(Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 23
    .line 24
    .line 25
    :goto_18
    iget-object p7, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 28
    .line 29
    iget v2, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v2, :cond_3a

    .line 34
    .line 35
    if-ne v2, v3, :cond_34

    .line 36
    .line 37
    iget-wide p5, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;->J$0:J

    .line 38
    .line 39
    iget-boolean p4, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;->Z$3:Z

    .line 40
    .line 41
    iget-boolean p3, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;->Z$2:Z

    .line 42
    .line 43
    iget-boolean p2, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;->Z$1:Z

    .line 44
    .line 45
    iget-boolean p1, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;->Z$0:Z

    .line 46
    .line 47
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;->L$0:Lkotlinx/coroutines/sync/MutexImpl;

    .line 48
    .line 49
    invoke-static {p7}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    goto :goto_55

    .line 53
    :cond_34
    const-string p0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    return-object v4

    .line 59
    :cond_3a
    invoke-static {p7}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object p7, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->lock:Lkotlinx/coroutines/sync/MutexImpl;

    .line 63
    .line 64
    iput-object p7, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;->L$0:Lkotlinx/coroutines/sync/MutexImpl;

    .line 65
    .line 66
    iput-boolean p1, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;->Z$0:Z

    .line 67
    .line 68
    iput-boolean p2, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;->Z$1:Z

    .line 69
    .line 70
    iput-boolean p3, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;->Z$2:Z

    .line 71
    .line 72
    iput-boolean p4, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;->Z$3:Z

    .line 73
    .line 74
    iput-wide p5, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;->J$0:J

    .line 75
    .line 76
    iput v3, v0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;->label:I

    .line 77
    .line 78
    invoke-virtual {p7, v0}, Lkotlinx/coroutines/sync/MutexImpl;->lock(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    if-ne v0, v1, :cond_54

    .line 83
    .line 84
    return-object v1

    .line 85
    :cond_54
    move-object v0, p7

    .line 86
    :goto_55
    const-wide/high16 v1, -0x8000000000000000L

    .line 87
    .line 88
    if-nez p1, :cond_5b

    .line 89
    .line 90
    if-eqz p2, :cond_5d

    .line 91
    .line 92
    :cond_5b
    :try_start_5b
    iput-wide v1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->catalogCheckedAtMs:J

    .line 93
    .line 94
    :cond_5d
    if-nez p1, :cond_78

    .line 95
    .line 96
    if-nez p2, :cond_78

    .line 97
    .line 98
    if-nez p3, :cond_78

    .line 99
    .line 100
    if-eqz p4, :cond_78

    .line 101
    .line 102
    iget-wide p0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->catalogCheckedAtMs:J

    .line 103
    .line 104
    cmp-long p2, p0, v1

    .line 105
    .line 106
    if-eqz p2, :cond_78

    .line 107
    .line 108
    sub-long/2addr p5, p0

    .line 109
    const-wide/32 p0, 0x493e0

    .line 110
    .line 111
    .line 112
    cmp-long p0, p5, p0

    .line 113
    .line 114
    if-ltz p0, :cond_74

    .line 115
    .line 116
    goto :goto_78

    .line 117
    :cond_74
    const/4 v3, 0x0

    .line 118
    goto :goto_78

    .line 119
    :catchall_76
    move-exception p0

    .line 120
    goto :goto_80

    .line 121
    :cond_78
    :goto_78
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 122
    .line 123
    .line 124
    move-result-object p0
    :try_end_7c
    .catchall {:try_start_5b .. :try_end_7c} :catchall_76

    .line 125
    invoke-virtual {v0, v4}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    return-object p0

    .line 129
    :goto_80
    invoke-virtual {v0, v4}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    throw p0
.end method

###### Class com.xuannguyen.cmtoppo.core.CatalogCoordinator.InFlightCatalog (com.xuannguyen.cmtoppo.core.CatalogCoordinator$InFlightCatalog)
.class public final Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public bypassEtag:Z

.field public deferred:Lkotlinx/coroutines/DeferredCoroutine;


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .registers 4

    .line 1
    if-ne p0, p1, :cond_3

    .line 2
    .line 3
    goto :goto_1d

    .line 4
    :cond_3
    instance-of v0, p1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;

    .line 5
    .line 6
    if-nez v0, :cond_8

    .line 7
    .line 8
    goto :goto_1b

    .line 9
    :cond_8
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;

    .line 10
    .line 11
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;->bypassEtag:Z

    .line 12
    .line 13
    iget-boolean v1, p1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;->bypassEtag:Z

    .line 14
    .line 15
    if-eq v0, v1, :cond_11

    .line 16
    .line 17
    goto :goto_1b

    .line 18
    :cond_11
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;->deferred:Lkotlinx/coroutines/DeferredCoroutine;

    .line 19
    .line 20
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;->deferred:Lkotlinx/coroutines/DeferredCoroutine;

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-nez p0, :cond_1d

    .line 27
    .line 28
    :goto_1b
    const/4 p0, 0x0

    .line 29
    return p0

    .line 30
    :cond_1d
    :goto_1d
    const/4 p0, 0x1

    .line 31
    return p0
.end method

.method public final hashCode()I
    .registers 2

    .line 1
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;->bypassEtag:Z

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;->deferred:Lkotlinx/coroutines/DeferredCoroutine;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    add-int/2addr p0, v0

    .line 16
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .registers 4

    .line 1
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;->bypassEtag:Z

    .line 2
    .line 3
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightCatalog;->deferred:Lkotlinx/coroutines/DeferredCoroutine;

    .line 4
    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v2, "InFlightCatalog(bypassEtag="

    .line 8
    .line 9
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v0, ", deferred="

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string p0, ")"

    .line 24
    .line 25
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.core.CatalogCoordinator.InFlightFlow (com.xuannguyen.cmtoppo.core.CatalogCoordinator$InFlightFlow)
.class public final Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public bypassEtag:Z

.field public deferred:Lkotlinx/coroutines/DeferredCoroutine;


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .registers 4

    .line 1
    if-ne p0, p1, :cond_3

    .line 2
    .line 3
    goto :goto_1d

    .line 4
    :cond_3
    instance-of v0, p1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;

    .line 5
    .line 6
    if-nez v0, :cond_8

    .line 7
    .line 8
    goto :goto_1b

    .line 9
    :cond_8
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;

    .line 10
    .line 11
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;->bypassEtag:Z

    .line 12
    .line 13
    iget-boolean v1, p1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;->bypassEtag:Z

    .line 14
    .line 15
    if-eq v0, v1, :cond_11

    .line 16
    .line 17
    goto :goto_1b

    .line 18
    :cond_11
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;->deferred:Lkotlinx/coroutines/DeferredCoroutine;

    .line 19
    .line 20
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;->deferred:Lkotlinx/coroutines/DeferredCoroutine;

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-nez p0, :cond_1d

    .line 27
    .line 28
    :goto_1b
    const/4 p0, 0x0

    .line 29
    return p0

    .line 30
    :cond_1d
    :goto_1d
    const/4 p0, 0x1

    .line 31
    return p0
.end method

.method public final hashCode()I
    .registers 2

    .line 1
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;->bypassEtag:Z

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;->deferred:Lkotlinx/coroutines/DeferredCoroutine;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    add-int/2addr p0, v0

    .line 16
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .registers 4

    .line 1
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;->bypassEtag:Z

    .line 2
    .line 3
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$InFlightFlow;->deferred:Lkotlinx/coroutines/DeferredCoroutine;

    .line 4
    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v2, "InFlightFlow(bypassEtag="

    .line 8
    .line 9
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v0, ", deferred="

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string p0, ")"

    .line 24
    .line 25
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.core.CatalogCoordinator.AnonymousClass1 (com.xuannguyen.cmtoppo.core.CatalogCoordinator$checkAppUpdate$1)
.class public final Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public J$0:J

.field public L$0:Lkotlinx/coroutines/sync/MutexImpl;

.field public Z$0:Z

.field public label:I

.field public synthetic result:Ljava/lang/Object;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;->this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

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
    .registers 5

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;->label:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$checkAppUpdate$1;->this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 14
    .line 15
    invoke-virtual {v2, p1, v0, v1, p0}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->checkAppUpdate(ZJLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.core.CatalogCoordinator.C00771 (com.xuannguyen.cmtoppo.core.CatalogCoordinator$ensureFlowRuntime$1)
.class public final Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public L$0:Ljava/lang/String;

.field public L$1:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public L$3:Lkotlinx/coroutines/sync/MutexImpl;

.field public Z$0:Z

.field public label:I

.field public synthetic result:Ljava/lang/Object;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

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
    .registers 4

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->label:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    const/4 v0, 0x0

    .line 12
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$ensureFlowRuntime$1;->this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 13
    .line 14
    invoke-virtual {v1, p1, v0, p0}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->ensureFlowRuntime(Ljava/lang/String;ZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.core.CatalogCoordinator.C00781 (com.xuannguyen.cmtoppo.core.CatalogCoordinator$invalidateCatalogTtl$1)
.class public final Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$invalidateCatalogTtl$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public L$0:Lkotlinx/coroutines/sync/MutexImpl;

.field public label:I

.field public synthetic result:Ljava/lang/Object;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$invalidateCatalogTtl$1;->this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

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
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$invalidateCatalogTtl$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$invalidateCatalogTtl$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$invalidateCatalogTtl$1;->label:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$invalidateCatalogTtl$1;->this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->invalidateCatalogTtl(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.core.CatalogCoordinator.C00791 (com.xuannguyen.cmtoppo.core.CatalogCoordinator$refreshCatalog$1)
.class public final Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public L$0:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public L$1:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public L$2:Lkotlinx/coroutines/sync/MutexImpl;

.field public Z$0:Z

.field public Z$1:Z

.field public label:I

.field public synthetic result:Ljava/lang/Object;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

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
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->label:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshCatalog$1;->this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, v0, p0}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->refreshCatalog(ZZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.core.CatalogCoordinator.C00801 (com.xuannguyen.cmtoppo.core.CatalogCoordinator$refreshOffers$1)
.class public final Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public L$0:Lkotlinx/coroutines/sync/MutexImpl;

.field public Z$0:Z

.field public label:I

.field public synthetic result:Ljava/lang/Object;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$1;->this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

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
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$1;->label:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$refreshOffers$1;->this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->refreshOffers(ZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.core.CatalogCoordinator.C00811 (com.xuannguyen.cmtoppo.core.CatalogCoordinator$shouldRefreshCatalog$1)
.class public final Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public J$0:J

.field public L$0:Lkotlinx/coroutines/sync/MutexImpl;

.field public Z$0:Z

.field public Z$1:Z

.field public Z$2:Z

.field public Z$3:Z

.field public label:I

.field public synthetic result:Ljava/lang/Object;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;->this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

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
    .registers 10

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;->label:I

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    const-wide/16 v5, 0x0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator$shouldRefreshCatalog$1;->this$0:Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    move-object v7, p0

    .line 19
    invoke-virtual/range {v0 .. v7}, Lcom/xuannguyen/cmtoppo/core/CatalogCoordinator;->shouldRefreshCatalog(ZZZZJLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method
