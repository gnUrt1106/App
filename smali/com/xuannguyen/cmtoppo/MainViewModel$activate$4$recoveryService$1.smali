###### Class com.xuannguyen.cmtoppo.MainViewModel$activate$4$recoveryService$1 (com.xuannguyen.cmtoppo.MainViewModel$activate$4$recoveryService$1)
.class public final Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic $action:Ljava/lang/Object;

.field public final synthetic $r8$classId:B

.field public L$0:Ljava/lang/Object;

.field public label:B

.field public final synthetic this$0:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V
    .registers 5

    .line 1
    iput-byte p4, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->$r8$classId:B

    .line 2
    .line 3
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->$action:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->this$0:Ljava/lang/Object;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .registers 6

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->$r8$classId:B

    .line 2
    .line 3
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->this$0:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->$action:Ljava/lang/Object;

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_54

    .line 8
    .line 9
    .line 10
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;

    .line 11
    .line 12
    check-cast p0, Lkotlinx/coroutines/CompletableDeferredImpl;

    .line 13
    .line 14
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 15
    .line 16
    const/4 v2, 0x5

    .line 17
    invoke-direct {v0, p0, v1, p2, v2}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 18
    .line 19
    .line 20
    iput-object p1, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->L$0:Ljava/lang/Object;

    .line 21
    .line 22
    return-object v0

    .line 23
    :pswitch_16
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;

    .line 24
    .line 25
    check-cast p0, Lkotlin/coroutines/CoroutineContext;

    .line 26
    .line 27
    check-cast v1, Lkotlinx/coroutines/flow/Flow;

    .line 28
    .line 29
    const/4 v2, 0x4

    .line 30
    invoke-direct {v0, p0, v1, p2, v2}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 31
    .line 32
    .line 33
    iput-object p1, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->L$0:Ljava/lang/Object;

    .line 34
    .line 35
    return-object v0

    .line 36
    :pswitch_23
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;

    .line 37
    .line 38
    check-cast p0, Lkotlinx/coroutines/flow/StateFlowImpl;

    .line 39
    .line 40
    check-cast v1, Landroidx/compose/material3/TooltipStateImpl;

    .line 41
    .line 42
    const/4 v0, 0x3

    .line 43
    invoke-direct {p1, p0, v1, p2, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 44
    .line 45
    .line 46
    return-object p1

    .line 47
    :pswitch_2e
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;

    .line 48
    .line 49
    check-cast p0, Landroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuToolbarHandlerNode;

    .line 50
    .line 51
    check-cast v1, Landroidx/compose/foundation/text/contextmenu/provider/TextContextMenuProvider;

    .line 52
    .line 53
    const/4 v0, 0x2

    .line 54
    invoke-direct {p1, p0, v1, p2, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 55
    .line 56
    .line 57
    return-object p1

    .line 58
    :pswitch_39
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;

    .line 59
    .line 60
    check-cast p0, Lkotlinx/coroutines/Job;

    .line 61
    .line 62
    check-cast v1, Lkotlin/jvm/functions/Function2;

    .line 63
    .line 64
    const/4 v2, 0x1

    .line 65
    invoke-direct {v0, p0, v1, p2, v2}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 66
    .line 67
    .line 68
    iput-object p1, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->L$0:Ljava/lang/Object;

    .line 69
    .line 70
    return-object v0

    .line 71
    :pswitch_46
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;

    .line 72
    .line 73
    check-cast p0, Ljava/lang/String;

    .line 74
    .line 75
    check-cast v1, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 76
    .line 77
    const/4 v2, 0x0

    .line 78
    invoke-direct {v0, p0, v1, p2, v2}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 79
    .line 80
    .line 81
    iput-object p1, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->L$0:Ljava/lang/Object;

    .line 82
    .line 83
    return-object v0

    .line 84
    nop

    .line 85
    :pswitch_data_54
    .packed-switch 0x0
        :pswitch_46
        :pswitch_39
        :pswitch_2e
        :pswitch_23
        :pswitch_16
    .end packed-switch
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 5

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->$r8$classId:B

    .line 2
    .line 3
    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_62

    .line 6
    .line 7
    .line 8
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 9
    .line 10
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :pswitch_16
    check-cast p1, Landroidx/compose/runtime/ProduceStateScopeImpl;

    .line 24
    .line 25
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 26
    .line 27
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;

    .line 32
    .line 33
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :pswitch_25
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 39
    .line 40
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 41
    .line 42
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;

    .line 47
    .line 48
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0

    .line 53
    :pswitch_34
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 54
    .line 55
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 56
    .line 57
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;

    .line 62
    .line 63
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    return-object p0

    .line 68
    :pswitch_43
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 69
    .line 70
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 71
    .line 72
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;

    .line 77
    .line 78
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    return-object p0

    .line 83
    :pswitch_52
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 84
    .line 85
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 86
    .line 87
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;

    .line 92
    .line 93
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    return-object p0

    .line 98
    nop

    .line 99
    :pswitch_data_62
    .packed-switch 0x0
        :pswitch_52
        :pswitch_43
        :pswitch_34
        :pswitch_25
        :pswitch_16
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 13

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->$r8$classId:B

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    sget-object v2, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 5
    .line 6
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->this$0:Ljava/lang/Object;

    .line 7
    .line 8
    const-string v4, "call to \'resume\' before \'invoke\' with coroutine"

    .line 9
    .line 10
    const/4 v5, 0x2

    .line 11
    iget-object v6, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->$action:Ljava/lang/Object;

    .line 12
    .line 13
    const/4 v7, 0x1

    .line 14
    const/4 v8, 0x0

    .line 15
    packed-switch v0, :pswitch_data_226

    .line 16
    .line 17
    .line 18
    check-cast v6, Lkotlinx/coroutines/CompletableDeferredImpl;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->L$0:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, Lkotlinx/coroutines/CoroutineScope;

    .line 23
    .line 24
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 25
    .line 26
    iget-byte v9, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->label:B

    .line 27
    .line 28
    if-eqz v9, :cond_2b

    .line 29
    .line 30
    if-eq v9, v7, :cond_27

    .line 31
    .line 32
    if-ne v9, v5, :cond_22

    .line 33
    .line 34
    goto :goto_2b

    .line 35
    :cond_22
    invoke-static {v4}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    move-object v2, v8

    .line 39
    goto :goto_65

    .line 40
    :cond_27
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_4c

    .line 44
    :cond_2b
    :goto_2b
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_2e
    invoke-static {v0}, Lkotlinx/coroutines/DelayKt;->isActive(Lkotlinx/coroutines/CoroutineScope;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_65

    .line 52
    .line 53
    invoke-virtual {v6}, Lkotlinx/coroutines/JobSupport;->getState$kotlinx_coroutines_core()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    instance-of p1, p1, Lkotlinx/coroutines/Incomplete;

    .line 58
    .line 59
    if-eqz p1, :cond_65

    .line 60
    .line 61
    move-object p1, v3

    .line 62
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 63
    .line 64
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->L$0:Ljava/lang/Object;

    .line 65
    .line 66
    iput-byte v7, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->label:B

    .line 67
    .line 68
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->workerSeq:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 69
    .line 70
    invoke-virtual {p1, p0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->attach(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-ne p1, v1, :cond_4c

    .line 75
    .line 76
    goto :goto_64

    .line 77
    :cond_4c
    :goto_4c
    check-cast p1, Ljava/lang/Boolean;

    .line 78
    .line 79
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-eqz p1, :cond_58

    .line 84
    .line 85
    invoke-virtual {v6, v8}, Lkotlinx/coroutines/JobSupport;->makeCompleting$kotlinx_coroutines_core(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    goto :goto_65

    .line 89
    :cond_58
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->L$0:Ljava/lang/Object;

    .line 90
    .line 91
    iput-byte v5, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->label:B

    .line 92
    .line 93
    const-wide/16 v9, 0x1f4

    .line 94
    .line 95
    invoke-static {v9, v10, p0}, Lkotlinx/coroutines/DelayKt;->delay(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    if-ne p1, v1, :cond_2e

    .line 100
    .line 101
    :goto_64
    move-object v2, v1

    .line 102
    :cond_65
    :goto_65
    return-object v2

    .line 103
    :pswitch_66
    check-cast v3, Lkotlinx/coroutines/flow/Flow;

    .line 104
    .line 105
    check-cast v6, Lkotlin/coroutines/CoroutineContext;

    .line 106
    .line 107
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 108
    .line 109
    iget-byte v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->label:B

    .line 110
    .line 111
    if-eqz v1, :cond_7e

    .line 112
    .line 113
    if-eq v1, v7, :cond_7a

    .line 114
    .line 115
    if-ne v1, v5, :cond_75

    .line 116
    .line 117
    goto :goto_7a

    .line 118
    :cond_75
    invoke-static {v4}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    move-object v2, v8

    .line 122
    goto :goto_b1

    .line 123
    :cond_7a
    :goto_7a
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    goto :goto_b1

    .line 127
    :cond_7e
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->L$0:Ljava/lang/Object;

    .line 131
    .line 132
    check-cast p1, Landroidx/compose/runtime/ProduceStateScopeImpl;

    .line 133
    .line 134
    sget-object v1, Lkotlin/coroutines/EmptyCoroutineContext;->INSTANCE:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 135
    .line 136
    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    if-eqz v1, :cond_a1

    .line 141
    .line 142
    new-instance v1, Landroidx/compose/runtime/SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1$1;

    .line 143
    .line 144
    const/4 v4, 0x0

    .line 145
    invoke-direct {v1, v4}, Landroidx/compose/runtime/SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1$1;-><init>(B)V

    .line 146
    .line 147
    .line 148
    iput-object p1, v1, Landroidx/compose/runtime/SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1$1;->$$this$produceState:Landroidx/compose/runtime/ProduceStateScopeImpl;

    .line 149
    .line 150
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 151
    .line 152
    .line 153
    iput-byte v7, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->label:B

    .line 154
    .line 155
    invoke-interface {v3, v1, p0}, Lkotlinx/coroutines/flow/Flow;->collect(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    if-ne p0, v0, :cond_b1

    .line 160
    .line 161
    goto :goto_b0

    .line 162
    :cond_a1
    new-instance v1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 163
    .line 164
    const/16 v4, 0xf

    .line 165
    .line 166
    invoke-direct {v1, v3, p1, v8, v4}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 167
    .line 168
    .line 169
    iput-byte v5, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->label:B

    .line 170
    .line 171
    invoke-static {v6, v1, p0}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    if-ne p0, v0, :cond_b1

    .line 176
    .line 177
    :goto_b0
    move-object v2, v0

    .line 178
    :cond_b1
    :goto_b1
    return-object v2

    .line 179
    :pswitch_b2
    check-cast v6, Lkotlinx/coroutines/flow/StateFlowImpl;

    .line 180
    .line 181
    check-cast v3, Landroidx/compose/material3/TooltipStateImpl;

    .line 182
    .line 183
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 184
    .line 185
    iget-byte v9, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->label:B

    .line 186
    .line 187
    if-eqz v9, :cond_d9

    .line 188
    .line 189
    if-eq v9, v7, :cond_d3

    .line 190
    .line 191
    if-eq v9, v5, :cond_cf

    .line 192
    .line 193
    if-eq v9, v1, :cond_c7

    .line 194
    .line 195
    invoke-static {v4}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    move-object v2, v8

    .line 199
    goto :goto_119

    .line 200
    :cond_c7
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->L$0:Ljava/lang/Object;

    .line 201
    .line 202
    check-cast p0, Ljava/lang/Throwable;

    .line 203
    .line 204
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    goto :goto_11b

    .line 208
    :cond_cf
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    goto :goto_119

    .line 212
    :cond_d3
    :try_start_d3
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_d6
    .catchall {:try_start_d3 .. :try_end_d6} :catchall_d7

    .line 213
    .line 214
    .line 215
    goto :goto_ef

    .line 216
    :catchall_d7
    move-exception p1

    .line 217
    goto :goto_103

    .line 218
    :cond_d9
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 219
    .line 220
    .line 221
    :try_start_dc
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 222
    .line 223
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 224
    .line 225
    .line 226
    invoke-virtual {v6, v8, p1}, Lkotlinx/coroutines/flow/StateFlowImpl;->updateState(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    sget-object p1, Landroidx/compose/foundation/MutatePriority;->PreventUserInput:Landroidx/compose/foundation/MutatePriority;

    .line 230
    .line 231
    iput-byte v7, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->label:B

    .line 232
    .line 233
    invoke-virtual {v3, p1, p0}, Landroidx/compose/material3/TooltipStateImpl;->show(Landroidx/compose/foundation/MutatePriority;Lkotlin/coroutines/jvm/internal/SuspendLambda;)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object p1
    :try_end_ec
    .catchall {:try_start_dc .. :try_end_ec} :catchall_d7

    .line 237
    if-ne p1, v0, :cond_ef

    .line 238
    .line 239
    goto :goto_118

    .line 240
    :cond_ef
    :goto_ef
    invoke-virtual {v3}, Landroidx/compose/material3/TooltipStateImpl;->isVisible()Z

    .line 241
    .line 242
    .line 243
    move-result p1

    .line 244
    if-eqz p1, :cond_119

    .line 245
    .line 246
    new-instance p1, Landroidx/compose/material3/internal/BasicTooltipKt$anchorSemantics$1$1$1;

    .line 247
    .line 248
    invoke-direct {p1, v3, v8, v7}, Landroidx/compose/material3/internal/BasicTooltipKt$anchorSemantics$1$1$1;-><init>(Landroidx/compose/material3/TooltipStateImpl;Lkotlin/coroutines/Continuation;B)V

    .line 249
    .line 250
    .line 251
    iput-byte v5, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->label:B

    .line 252
    .line 253
    invoke-static {v6, p1, p0}, Lkotlinx/coroutines/flow/StateFlowKt;->collectLatest(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/jvm/internal/SuspendLambda;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object p0

    .line 257
    if-ne p0, v0, :cond_119

    .line 258
    .line 259
    goto :goto_118

    .line 260
    :goto_103
    invoke-virtual {v3}, Landroidx/compose/material3/TooltipStateImpl;->isVisible()Z

    .line 261
    .line 262
    .line 263
    move-result v2

    .line 264
    if-eqz v2, :cond_11c

    .line 265
    .line 266
    new-instance v2, Landroidx/compose/material3/internal/BasicTooltipKt$anchorSemantics$1$1$1;

    .line 267
    .line 268
    invoke-direct {v2, v3, v8, v7}, Landroidx/compose/material3/internal/BasicTooltipKt$anchorSemantics$1$1$1;-><init>(Landroidx/compose/material3/TooltipStateImpl;Lkotlin/coroutines/Continuation;B)V

    .line 269
    .line 270
    .line 271
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->L$0:Ljava/lang/Object;

    .line 272
    .line 273
    iput-byte v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->label:B

    .line 274
    .line 275
    invoke-static {v6, v2, p0}, Lkotlinx/coroutines/flow/StateFlowKt;->collectLatest(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/jvm/internal/SuspendLambda;)Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object p0

    .line 279
    if-ne p0, v0, :cond_11a

    .line 280
    .line 281
    :goto_118
    move-object v2, v0

    .line 282
    :cond_119
    :goto_119
    return-object v2

    .line 283
    :cond_11a
    move-object p0, p1

    .line 284
    :goto_11b
    move-object p1, p0

    .line 285
    :cond_11c
    throw p1

    .line 286
    :pswitch_11d
    check-cast v6, Landroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuToolbarHandlerNode;

    .line 287
    .line 288
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 289
    .line 290
    iget-byte v9, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->label:B

    .line 291
    .line 292
    const/4 v10, 0x4

    .line 293
    if-eqz v9, :cond_149

    .line 294
    .line 295
    if-eq v9, v7, :cond_145

    .line 296
    .line 297
    if-eq v9, v5, :cond_13f

    .line 298
    .line 299
    if-eq v9, v1, :cond_13b

    .line 300
    .line 301
    if-eq v9, v10, :cond_133

    .line 302
    .line 303
    invoke-static {v4}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    move-object v2, v8

    .line 307
    goto :goto_180

    .line 308
    :cond_133
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->L$0:Ljava/lang/Object;

    .line 309
    .line 310
    check-cast p0, Ljava/lang/Throwable;

    .line 311
    .line 312
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 313
    .line 314
    .line 315
    goto :goto_182

    .line 316
    :cond_13b
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 317
    .line 318
    .line 319
    goto :goto_180

    .line 320
    :cond_13f
    :try_start_13f
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 321
    .line 322
    .line 323
    goto :goto_164

    .line 324
    :catchall_143
    move-exception p1

    .line 325
    goto :goto_171

    .line 326
    :cond_145
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_148
    .catchall {:try_start_13f .. :try_end_148} :catchall_143

    .line 327
    .line 328
    .line 329
    goto :goto_159

    .line 330
    :cond_149
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 331
    .line 332
    .line 333
    :try_start_14c
    iget-object p1, v6, Landroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuToolbarHandlerNode;->onShow:Lkotlin/jvm/functions/Function1;

    .line 334
    .line 335
    if-eqz p1, :cond_159

    .line 336
    .line 337
    iput-byte v7, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->label:B

    .line 338
    .line 339
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object p1

    .line 343
    if-ne p1, v0, :cond_159

    .line 344
    .line 345
    goto :goto_17f

    .line 346
    :cond_159
    :goto_159
    check-cast v3, Landroidx/compose/foundation/text/contextmenu/provider/TextContextMenuProvider;

    .line 347
    .line 348
    iput-byte v5, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->label:B

    .line 349
    .line 350
    invoke-interface {v3, v6, p0}, Landroidx/compose/foundation/text/contextmenu/provider/TextContextMenuProvider;->showTextContextMenu(Landroidx/compose/foundation/text/contextmenu/provider/TextContextMenuDataProvider;Lkotlin/coroutines/jvm/internal/SuspendLambda;)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object p1
    :try_end_161
    .catchall {:try_start_14c .. :try_end_161} :catchall_143

    .line 354
    if-ne p1, v0, :cond_164

    .line 355
    .line 356
    goto :goto_17f

    .line 357
    :cond_164
    :goto_164
    iget-object p1, v6, Landroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuToolbarHandlerNode;->onHide:Lkotlin/jvm/functions/Function1;

    .line 358
    .line 359
    if-eqz p1, :cond_180

    .line 360
    .line 361
    iput-byte v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->label:B

    .line 362
    .line 363
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object p0

    .line 367
    if-ne p0, v0, :cond_180

    .line 368
    .line 369
    goto :goto_17f

    .line 370
    :goto_171
    iget-object v1, v6, Landroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuToolbarHandlerNode;->onHide:Lkotlin/jvm/functions/Function1;

    .line 371
    .line 372
    if-eqz v1, :cond_183

    .line 373
    .line 374
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->L$0:Ljava/lang/Object;

    .line 375
    .line 376
    iput-byte v10, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->label:B

    .line 377
    .line 378
    invoke-interface {v1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 379
    .line 380
    .line 381
    move-result-object p0

    .line 382
    if-ne p0, v0, :cond_181

    .line 383
    .line 384
    :goto_17f
    move-object v2, v0

    .line 385
    :cond_180
    :goto_180
    return-object v2

    .line 386
    :cond_181
    move-object p0, p1

    .line 387
    :goto_182
    move-object p1, p0

    .line 388
    :cond_183
    throw p1

    .line 389
    :pswitch_184
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 390
    .line 391
    iget-byte v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->label:B

    .line 392
    .line 393
    if-eqz v1, :cond_19f

    .line 394
    .line 395
    if-eq v1, v7, :cond_197

    .line 396
    .line 397
    if-ne v1, v5, :cond_192

    .line 398
    .line 399
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 400
    .line 401
    .line 402
    goto :goto_1c1

    .line 403
    :cond_192
    invoke-static {v4}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 404
    .line 405
    .line 406
    move-object v2, v8

    .line 407
    goto :goto_1c1

    .line 408
    :cond_197
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->L$0:Ljava/lang/Object;

    .line 409
    .line 410
    check-cast v1, Lkotlinx/coroutines/CoroutineScope;

    .line 411
    .line 412
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 413
    .line 414
    .line 415
    goto :goto_1b4

    .line 416
    :cond_19f
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 417
    .line 418
    .line 419
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->L$0:Ljava/lang/Object;

    .line 420
    .line 421
    move-object v1, p1

    .line 422
    check-cast v1, Lkotlinx/coroutines/CoroutineScope;

    .line 423
    .line 424
    check-cast v6, Lkotlinx/coroutines/Job;

    .line 425
    .line 426
    iput-object v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->L$0:Ljava/lang/Object;

    .line 427
    .line 428
    iput-byte v7, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->label:B

    .line 429
    .line 430
    invoke-interface {v6, p0}, Lkotlinx/coroutines/Job;->join(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 431
    .line 432
    .line 433
    move-result-object p1

    .line 434
    if-ne p1, v0, :cond_1b4

    .line 435
    .line 436
    goto :goto_1c0

    .line 437
    :cond_1b4
    :goto_1b4
    check-cast v3, Lkotlin/jvm/functions/Function2;

    .line 438
    .line 439
    iput-object v8, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->L$0:Ljava/lang/Object;

    .line 440
    .line 441
    iput-byte v5, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->label:B

    .line 442
    .line 443
    invoke-interface {v3, v1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 444
    .line 445
    .line 446
    move-result-object p0

    .line 447
    if-ne p0, v0, :cond_1c1

    .line 448
    .line 449
    :goto_1c0
    move-object v2, v0

    .line 450
    :cond_1c1
    :goto_1c1
    return-object v2

    .line 451
    :pswitch_1c2
    check-cast v3, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 452
    .line 453
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->L$0:Ljava/lang/Object;

    .line 454
    .line 455
    check-cast v0, Lkotlinx/coroutines/CoroutineScope;

    .line 456
    .line 457
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 458
    .line 459
    iget-byte v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->label:B

    .line 460
    .line 461
    if-eqz v1, :cond_1e0

    .line 462
    .line 463
    if-eq v1, v7, :cond_1da

    .line 464
    .line 465
    if-ne v1, v5, :cond_1d6

    .line 466
    .line 467
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 468
    .line 469
    .line 470
    goto :goto_222

    .line 471
    :cond_1d6
    invoke-static {v4}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 472
    .line 473
    .line 474
    goto :goto_225

    .line 475
    :cond_1da
    :try_start_1da
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_1dd
    .catchall {:try_start_1da .. :try_end_1dd} :catchall_1de

    .line 476
    .line 477
    .line 478
    goto :goto_202

    .line 479
    :catchall_1de
    move-exception p0

    .line 480
    goto :goto_205

    .line 481
    :cond_1e0
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 482
    .line 483
    .line 484
    check-cast v6, Ljava/lang/String;

    .line 485
    .line 486
    const-string p1, "status"

    .line 487
    .line 488
    invoke-virtual {v6, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 489
    .line 490
    .line 491
    move-result p1

    .line 492
    if-eqz p1, :cond_212

    .line 493
    .line 494
    iget-object p1, v3, Lcom/xuannguyen/cmtoppo/MainViewModel;->broker:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 495
    .line 496
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->getReady()Z

    .line 497
    .line 498
    .line 499
    move-result p1

    .line 500
    if-nez p1, :cond_212

    .line 501
    .line 502
    :try_start_1f5
    iget-object p1, v3, Lcom/xuannguyen/cmtoppo/MainViewModel;->broker:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 503
    .line 504
    iput-object v8, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->L$0:Ljava/lang/Object;

    .line 505
    .line 506
    iput-byte v7, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->label:B

    .line 507
    .line 508
    invoke-virtual {p1, v8, p0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->connect(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 509
    .line 510
    .line 511
    move-result-object p1

    .line 512
    if-ne p1, v0, :cond_202

    .line 513
    .line 514
    goto :goto_220

    .line 515
    :cond_202
    :goto_202
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/IShellBridge;
    :try_end_204
    .catchall {:try_start_1f5 .. :try_end_204} :catchall_1de

    .line 516
    .line 517
    goto :goto_209

    .line 518
    :goto_205
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 519
    .line 520
    .line 521
    move-result-object p1

    .line 522
    :goto_209
    instance-of p0, p1, Lkotlin/Result$Failure;

    .line 523
    .line 524
    if-eqz p0, :cond_20e

    .line 525
    .line 526
    goto :goto_20f

    .line 527
    :cond_20e
    move-object v8, p1

    .line 528
    :goto_20f
    check-cast v8, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 529
    .line 530
    goto :goto_225

    .line 531
    :cond_212
    iget-object p1, v3, Lcom/xuannguyen/cmtoppo/MainViewModel;->broker:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 532
    .line 533
    iput-object v8, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->L$0:Ljava/lang/Object;

    .line 534
    .line 535
    iput-byte v5, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$activate$4$recoveryService$1;->label:B

    .line 536
    .line 537
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->workerSeq:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 538
    .line 539
    invoke-virtual {p1, v8, p0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->connect(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 540
    .line 541
    .line 542
    move-result-object p1

    .line 543
    if-ne p1, v0, :cond_222

    .line 544
    .line 545
    :goto_220
    move-object v8, v0

    .line 546
    goto :goto_225

    .line 547
    :cond_222
    :goto_222
    move-object v8, p1

    .line 548
    check-cast v8, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 549
    .line 550
    :goto_225
    return-object v8

    .line 551
    :pswitch_data_226
    .packed-switch 0x0
        :pswitch_1c2
        :pswitch_184
        :pswitch_11d
        :pswitch_b2
        :pswitch_66
    .end packed-switch
.end method
