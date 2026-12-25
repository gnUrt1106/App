###### Class com.xuannguyen.cmtoppo.MainViewModel$prepareBootDiagnostic$1$5 (com.xuannguyen.cmtoppo.MainViewModel$prepareBootDiagnostic$1$5)
.class public final Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic $j:Ljava/lang/Object;

.field public final synthetic $r8$classId:B

.field public final synthetic $service:Ljava/lang/Object;

.field public final synthetic $started:J

.field public synthetic L$0:Ljava/lang/Object;

.field public label:Z

.field public final synthetic this$0:Ljava/lang/Object;


# direct methods
.method public constructor <init>(JLcom/xuannguyen/cmtoppo/MainViewModel;Lcom/xuannguyen/cmtoppo/core/IShellBridge;Ljava/io/File;Lkotlin/coroutines/Continuation;)V
    .registers 8

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-byte v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->$r8$classId:B

    .line 3
    .line 4
    iput-wide p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->$started:J

    .line 5
    .line 6
    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->this$0:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->$service:Ljava/lang/Object;

    .line 9
    .line 10
    iput-object p5, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->$j:Ljava/lang/Object;

    .line 11
    .line 12
    const/4 p1, 0x2

    .line 13
    invoke-direct {p0, p1, p6}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/gestures/ContentInViewNode;Landroidx/compose/foundation/gestures/UpdatableAnimationState;Landroidx/compose/foundation/gestures/BringIntoViewSpec;JLkotlin/coroutines/Continuation;)V
    .registers 8

    const/4 v0, 0x1

    iput-byte v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->$r8$classId:B

    .line 17
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->this$0:Ljava/lang/Object;

    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->$service:Ljava/lang/Object;

    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->$j:Ljava/lang/Object;

    iput-wide p4, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->$started:J

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .registers 15

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->$r8$classId:B

    .line 2
    .line 3
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->$j:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->$service:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->this$0:Ljava/lang/Object;

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_34

    .line 10
    .line 11
    .line 12
    new-instance v4, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;

    .line 13
    .line 14
    move-object v5, v3

    .line 15
    check-cast v5, Landroidx/compose/foundation/gestures/ContentInViewNode;

    .line 16
    .line 17
    move-object v6, v2

    .line 18
    check-cast v6, Landroidx/compose/foundation/gestures/UpdatableAnimationState;

    .line 19
    .line 20
    move-object v7, v1

    .line 21
    check-cast v7, Landroidx/compose/foundation/gestures/BringIntoViewSpec;

    .line 22
    .line 23
    iget-wide v8, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->$started:J

    .line 24
    .line 25
    move-object v10, p2

    .line 26
    invoke-direct/range {v4 .. v10}, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;-><init>(Landroidx/compose/foundation/gestures/ContentInViewNode;Landroidx/compose/foundation/gestures/UpdatableAnimationState;Landroidx/compose/foundation/gestures/BringIntoViewSpec;JLkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    iput-object p1, v4, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->L$0:Ljava/lang/Object;

    .line 30
    .line 31
    return-object v4

    .line 32
    :pswitch_1f
    move-object v10, p2

    .line 33
    new-instance v5, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;

    .line 34
    .line 35
    move-object v8, v3

    .line 36
    check-cast v8, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 37
    .line 38
    move-object v9, v2

    .line 39
    check-cast v9, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 40
    .line 41
    check-cast v1, Ljava/io/File;

    .line 42
    .line 43
    iget-wide v6, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->$started:J

    .line 44
    .line 45
    move-object v11, v10

    .line 46
    move-object v10, v1

    .line 47
    invoke-direct/range {v5 .. v11}, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;-><init>(JLcom/xuannguyen/cmtoppo/MainViewModel;Lcom/xuannguyen/cmtoppo/core/IShellBridge;Ljava/io/File;Lkotlin/coroutines/Continuation;)V

    .line 48
    .line 49
    .line 50
    iput-object p1, v5, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->L$0:Ljava/lang/Object;

    .line 51
    .line 52
    return-object v5

    .line 53
    :pswitch_data_34
    .packed-switch 0x0
        :pswitch_1f
    .end packed-switch
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 5

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->$r8$classId:B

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
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :pswitch_16
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;

    .line 28
    .line 29
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    .registers 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-byte v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->$r8$classId:B

    .line 4
    .line 5
    sget-object v2, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 6
    .line 7
    iget-object v3, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->$j:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v4, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->$service:Ljava/lang/Object;

    .line 10
    .line 11
    const-string v5, "call to \'resume\' before \'invoke\' with coroutine"

    .line 12
    .line 13
    iget-object v6, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->this$0:Ljava/lang/Object;

    .line 14
    .line 15
    const/4 v7, 0x1

    .line 16
    const/4 v8, 0x0

    .line 17
    packed-switch v0, :pswitch_data_116

    .line 18
    .line 19
    .line 20
    move-object v11, v6

    .line 21
    check-cast v11, Landroidx/compose/foundation/gestures/ContentInViewNode;

    .line 22
    .line 23
    iget-object v6, v11, Landroidx/compose/foundation/gestures/ContentInViewNode;->bringIntoViewRequests:Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;

    .line 24
    .line 25
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 26
    .line 27
    iget-boolean v9, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->label:Z

    .line 28
    .line 29
    const/4 v10, 0x0

    .line 30
    if-eqz v9, :cond_32

    .line 31
    .line 32
    if-ne v9, v7, :cond_2d

    .line 33
    .line 34
    :try_start_21
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_24
    .catch Ljava/util/concurrent/CancellationException; {:try_start_21 .. :try_end_24} :catch_29
    .catchall {:try_start_21 .. :try_end_24} :catchall_26

    .line 35
    .line 36
    .line 37
    move v4, v10

    .line 38
    goto :goto_69

    .line 39
    :catchall_26
    move-exception v0

    .line 40
    move v4, v10

    .line 41
    goto :goto_7d

    .line 42
    :catch_29
    move-exception v0

    .line 43
    move-object v8, v0

    .line 44
    move v4, v10

    .line 45
    goto :goto_7c

    .line 46
    :cond_2d
    invoke-static {v5}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    move-object v2, v8

    .line 50
    goto :goto_73

    .line 51
    :cond_32
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-object v5, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->L$0:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v5, Lkotlinx/coroutines/CoroutineScope;

    .line 57
    .line 58
    invoke-interface {v5}, Lkotlinx/coroutines/CoroutineScope;->getCoroutineContext()Lkotlin/coroutines/CoroutineContext;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    invoke-static {v5}, Lkotlinx/coroutines/DelayKt;->getJob(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/Job;

    .line 63
    .line 64
    .line 65
    move-result-object v15

    .line 66
    :try_start_41
    iput-boolean v7, v11, Landroidx/compose/foundation/gestures/ContentInViewNode;->isAnimationRunning:Z

    .line 67
    .line 68
    iget-object v5, v11, Landroidx/compose/foundation/gestures/ContentInViewNode;->scrollingLogic:Landroidx/compose/foundation/gestures/ScrollingLogic;

    .line 69
    .line 70
    sget-object v9, Landroidx/compose/foundation/MutatePriority;->Default:Landroidx/compose/foundation/MutatePriority;

    .line 71
    .line 72
    move-object v12, v9

    .line 73
    new-instance v9, Landroidx/compose/foundation/gestures/ContentInViewNode$launchAnimation$2$1;

    .line 74
    .line 75
    check-cast v4, Landroidx/compose/foundation/gestures/UpdatableAnimationState;

    .line 76
    .line 77
    check-cast v3, Landroidx/compose/foundation/gestures/BringIntoViewSpec;

    .line 78
    .line 79
    iget-wide v13, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->$started:J
    :try_end_50
    .catch Ljava/util/concurrent/CancellationException; {:try_start_41 .. :try_end_50} :catch_79
    .catchall {:try_start_41 .. :try_end_50} :catchall_26

    .line 80
    .line 81
    const/16 v16, 0x0

    .line 82
    .line 83
    move-object/from16 v17, v12

    .line 84
    .line 85
    move-object v12, v3

    .line 86
    move-object/from16 v3, v17

    .line 87
    .line 88
    move/from16 v17, v10

    .line 89
    .line 90
    move-object v10, v4

    .line 91
    move/from16 v4, v17

    .line 92
    .line 93
    :try_start_5c
    invoke-direct/range {v9 .. v16}, Landroidx/compose/foundation/gestures/ContentInViewNode$launchAnimation$2$1;-><init>(Landroidx/compose/foundation/gestures/UpdatableAnimationState;Landroidx/compose/foundation/gestures/ContentInViewNode;Landroidx/compose/foundation/gestures/BringIntoViewSpec;JLkotlinx/coroutines/Job;Lkotlin/coroutines/Continuation;)V

    .line 94
    .line 95
    .line 96
    iput-boolean v7, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->label:Z

    .line 97
    .line 98
    invoke-virtual {v5, v3, v9, v1}, Landroidx/compose/foundation/gestures/ScrollingLogic;->scroll(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    if-ne v1, v0, :cond_69

    .line 103
    .line 104
    move-object v2, v0

    .line 105
    goto :goto_73

    .line 106
    :cond_69
    :goto_69
    invoke-virtual {v6}, Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;->resumeAndRemoveAll()V
    :try_end_6c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5c .. :try_end_6c} :catch_76
    .catchall {:try_start_5c .. :try_end_6c} :catchall_74

    .line 107
    .line 108
    .line 109
    iput-boolean v4, v11, Landroidx/compose/foundation/gestures/ContentInViewNode;->isAnimationRunning:Z

    .line 110
    .line 111
    invoke-virtual {v6, v8}, Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;->cancelAndRemoveAll(Ljava/util/concurrent/CancellationException;)V

    .line 112
    .line 113
    .line 114
    iput-boolean v4, v11, Landroidx/compose/foundation/gestures/ContentInViewNode;->trackingFocusedChild:Z

    .line 115
    .line 116
    :goto_73
    return-object v2

    .line 117
    :catchall_74
    move-exception v0

    .line 118
    goto :goto_7d

    .line 119
    :catch_76
    move-exception v0

    .line 120
    :goto_77
    move-object v8, v0

    .line 121
    goto :goto_7c

    .line 122
    :catch_79
    move-exception v0

    .line 123
    move v4, v10

    .line 124
    goto :goto_77

    .line 125
    :goto_7c
    :try_start_7c
    throw v8
    :try_end_7d
    .catchall {:try_start_7c .. :try_end_7d} :catchall_74

    .line 126
    :goto_7d
    iput-boolean v4, v11, Landroidx/compose/foundation/gestures/ContentInViewNode;->isAnimationRunning:Z

    .line 127
    .line 128
    invoke-virtual {v6, v8}, Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;->cancelAndRemoveAll(Ljava/util/concurrent/CancellationException;)V

    .line 129
    .line 130
    .line 131
    iput-boolean v4, v11, Landroidx/compose/foundation/gestures/ContentInViewNode;->trackingFocusedChild:Z

    .line 132
    .line 133
    throw v0

    .line 134
    :pswitch_85
    check-cast v6, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 135
    .line 136
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->L$0:Ljava/lang/Object;

    .line 137
    .line 138
    check-cast v0, Lkotlinx/coroutines/CoroutineScope;

    .line 139
    .line 140
    sget-object v9, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 141
    .line 142
    iget-boolean v10, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->label:Z

    .line 143
    .line 144
    if-eqz v10, :cond_9f

    .line 145
    .line 146
    if-ne v10, v7, :cond_99

    .line 147
    .line 148
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    move-object v5, v0

    .line 152
    goto/16 :goto_112

    .line 153
    .line 154
    :cond_99
    invoke-static {v5}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    move-object v2, v8

    .line 158
    goto/16 :goto_114

    .line 159
    .line 160
    :cond_9f
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    move-object v5, v0

    .line 164
    :goto_a3
    invoke-static {v5}, Lkotlinx/coroutines/DelayKt;->isActive(Lkotlinx/coroutines/CoroutineScope;)Z

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    if-eqz v0, :cond_114

    .line 169
    .line 170
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 171
    .line 172
    .line 173
    move-result-wide v10

    .line 174
    iget-wide v12, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->$started:J

    .line 175
    .line 176
    sub-long/2addr v10, v12

    .line 177
    const-wide/16 v14, 0x3e8

    .line 178
    .line 179
    div-long/2addr v10, v14

    .line 180
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainViewModel$importRom$2$2$$ExternalSyntheticLambda6;

    .line 181
    .line 182
    const/4 v8, 0x2

    .line 183
    invoke-direct {v0, v8}, Lcom/xuannguyen/cmtoppo/MainViewModel$importRom$2$2$$ExternalSyntheticLambda6;-><init>(B)V

    .line 184
    .line 185
    .line 186
    iput-object v6, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$importRom$2$2$$ExternalSyntheticLambda6;->f$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 187
    .line 188
    iput-wide v10, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$importRom$2$2$$ExternalSyntheticLambda6;->f$1:J

    .line 189
    .line 190
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v6, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->postMain(Lkotlin/jvm/functions/Function0;)V

    .line 194
    .line 195
    .line 196
    move-object v0, v4

    .line 197
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 198
    .line 199
    :try_start_c6
    sget-object v8, Lcom/xuannguyen/cmtoppo/core/RootLog;->ansi:Lkotlin/text/Regex;

    .line 200
    .line 201
    invoke-interface {v0}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->rootLog()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 206
    .line 207
    .line 208
    invoke-static {v12, v13, v0}, Lcom/xuannguyen/cmtoppo/core/RootLog;->current(JLjava/lang/String;)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v0
    :try_end_d3
    .catchall {:try_start_c6 .. :try_end_d3} :catchall_d4

    .line 212
    goto :goto_d9

    .line 213
    :catchall_d4
    move-exception v0

    .line 214
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    :goto_d9
    instance-of v8, v0, Lkotlin/Result$Failure;

    .line 219
    .line 220
    if-eqz v8, :cond_de

    .line 221
    .line 222
    const/4 v0, 0x0

    .line 223
    :cond_de
    check-cast v0, Ljava/lang/String;

    .line 224
    .line 225
    if-eqz v0, :cond_106

    .line 226
    .line 227
    move-object v8, v3

    .line 228
    check-cast v8, Ljava/io/File;

    .line 229
    .line 230
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/RootLog;->visibleLines(Ljava/lang/String;)Ljava/util/List;

    .line 231
    .line 232
    .line 233
    move-result-object v10

    .line 234
    new-instance v11, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda6;

    .line 235
    .line 236
    const/16 v12, 0x17

    .line 237
    .line 238
    invoke-direct {v11, v12}, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda6;-><init>(B)V

    .line 239
    .line 240
    .line 241
    iput-object v6, v11, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda6;->f$0:Ljava/lang/Object;

    .line 242
    .line 243
    iput-object v10, v11, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda6;->f$1:Ljava/lang/Object;

    .line 244
    .line 245
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v6, v11}, Lcom/xuannguyen/cmtoppo/MainViewModel;->postMain(Lkotlin/jvm/functions/Function0;)V

    .line 249
    .line 250
    .line 251
    sget-object v10, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 252
    .line 253
    new-instance v10, Ljava/io/File;

    .line 254
    .line 255
    const-string v11, "boot-check-root.log"

    .line 256
    .line 257
    invoke-direct {v10, v8, v11}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    invoke-static {v10, v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    :cond_106
    iput-object v5, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->L$0:Ljava/lang/Object;

    .line 264
    .line 265
    iput-boolean v7, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$prepareBootDiagnostic$1$5;->label:Z

    .line 266
    .line 267
    invoke-static {v14, v15, v1}, Lkotlinx/coroutines/DelayKt;->delay(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    if-ne v0, v9, :cond_112

    .line 272
    .line 273
    move-object v2, v9

    .line 274
    goto :goto_114

    .line 275
    :cond_112
    :goto_112
    const/4 v8, 0x0

    .line 276
    goto :goto_a3

    .line 277
    :cond_114
    :goto_114
    return-object v2

    .line 278
    nop

    .line 279
    :pswitch_data_116
    .packed-switch 0x0
        :pswitch_85
    .end packed-switch
.end method
