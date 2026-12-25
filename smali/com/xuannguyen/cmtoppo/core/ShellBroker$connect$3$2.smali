###### Class com.xuannguyen.cmtoppo.core.ShellBroker$connect$3$2 (com.xuannguyen.cmtoppo.core.ShellBroker$connect$3$2)
.class public final Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic $r8$classId:B

.field public synthetic L$0:Ljava/lang/Object;

.field public label:Z

.field public final synthetic this$0:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/xuannguyen/cmtoppo/core/ShellBroker;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V
    .registers 5

    .line 17
    iput-byte p4, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->$r8$classId:B

    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->this$0:Ljava/lang/Object;

    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->L$0:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V
    .registers 5

    .line 15
    iput-byte p4, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->$r8$classId:B

    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->L$0:Ljava/lang/Object;

    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->this$0:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V
    .registers 4

    .line 16
    iput-byte p3, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->$r8$classId:B

    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->this$0:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method

.method public constructor <init>(ZLcom/xuannguyen/cmtoppo/ui/WorkflowState;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V
    .registers 6

    .line 1
    const/4 v0, 0x6

    .line 2
    iput-byte v0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->$r8$classId:B

    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->label:Z

    .line 5
    .line 6
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->L$0:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->this$0:Ljava/lang/Object;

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
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->$r8$classId:B

    .line 2
    .line 3
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->this$0:Ljava/lang/Object;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_78

    .line 6
    .line 7
    .line 8
    new-instance p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;

    .line 9
    .line 10
    check-cast v1, Lkotlinx/coroutines/flow/FlowCollector;

    .line 11
    .line 12
    const/16 v0, 0x8

    .line 13
    .line 14
    invoke-direct {p0, v1, p2, v0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;-><init>(Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->L$0:Ljava/lang/Object;

    .line 18
    .line 19
    return-object p0

    .line 20
    :pswitch_13
    new-instance p1, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;

    .line 21
    .line 22
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->L$0:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowState;

    .line 25
    .line 26
    check-cast v1, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;

    .line 27
    .line 28
    const/4 v0, 0x7

    .line 29
    invoke-direct {p1, p0, v1, p2, v0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 30
    .line 31
    .line 32
    return-object p1

    .line 33
    :pswitch_20
    new-instance p1, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;

    .line 34
    .line 35
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->label:Z

    .line 36
    .line 37
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->L$0:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowState;

    .line 40
    .line 41
    check-cast v1, Landroidx/compose/runtime/MutableState;

    .line 42
    .line 43
    invoke-direct {p1, v0, p0, v1, p2}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;-><init>(ZLcom/xuannguyen/cmtoppo/ui/WorkflowState;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V

    .line 44
    .line 45
    .line 46
    return-object p1

    .line 47
    :pswitch_2e
    new-instance p1, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;

    .line 48
    .line 49
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 50
    .line 51
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->L$0:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast p0, Lkotlinx/coroutines/CompletableDeferredImpl;

    .line 54
    .line 55
    const/4 v0, 0x5

    .line 56
    invoke-direct {p1, v1, p0, p2, v0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;-><init>(Lcom/xuannguyen/cmtoppo/core/ShellBroker;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 57
    .line 58
    .line 59
    return-object p1

    .line 60
    :pswitch_3b
    new-instance p1, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;

    .line 61
    .line 62
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 63
    .line 64
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->L$0:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast p0, Ljava/lang/String;

    .line 67
    .line 68
    const/4 v0, 0x4

    .line 69
    invoke-direct {p1, v1, p0, p2, v0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;-><init>(Lcom/xuannguyen/cmtoppo/core/ShellBroker;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 70
    .line 71
    .line 72
    return-object p1

    .line 73
    :pswitch_48
    new-instance p1, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;

    .line 74
    .line 75
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 76
    .line 77
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->L$0:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 80
    .line 81
    const/4 v0, 0x3

    .line 82
    invoke-direct {p1, v1, p0, p2, v0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;-><init>(Lcom/xuannguyen/cmtoppo/core/ShellBroker;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 83
    .line 84
    .line 85
    return-object p1

    .line 86
    :pswitch_55
    new-instance p1, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;

    .line 87
    .line 88
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->L$0:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler;

    .line 91
    .line 92
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/SessionDiskRequest;

    .line 93
    .line 94
    const/4 v0, 0x2

    .line 95
    invoke-direct {p1, p0, v1, p2, v0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 96
    .line 97
    .line 98
    return-object p1

    .line 99
    :pswitch_62
    new-instance p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;

    .line 100
    .line 101
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler;

    .line 102
    .line 103
    const/4 v0, 0x1

    .line 104
    invoke-direct {p0, v1, p2, v0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;-><init>(Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 105
    .line 106
    .line 107
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->L$0:Ljava/lang/Object;

    .line 108
    .line 109
    return-object p0

    .line 110
    :pswitch_6d
    new-instance p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;

    .line 111
    .line 112
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 113
    .line 114
    const/4 v0, 0x0

    .line 115
    invoke-direct {p0, v1, p2, v0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;-><init>(Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 116
    .line 117
    .line 118
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->L$0:Ljava/lang/Object;

    .line 119
    .line 120
    return-object p0

    .line 121
    :pswitch_data_78
    .packed-switch 0x0
        :pswitch_6d
        :pswitch_62
        :pswitch_55
        :pswitch_48
        :pswitch_3b
        :pswitch_2e
        :pswitch_20
        :pswitch_13
    .end packed-switch
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 5

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->$r8$classId:B

    .line 2
    .line 3
    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_8c

    .line 6
    .line 7
    .line 8
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 9
    .line 10
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;

    .line 15
    .line 16
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :pswitch_14
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 22
    .line 23
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 24
    .line 25
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;

    .line 30
    .line 31
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :pswitch_23
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 37
    .line 38
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 39
    .line 40
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;

    .line 45
    .line 46
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    return-object v1

    .line 50
    :pswitch_31
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 51
    .line 52
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 53
    .line 54
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;

    .line 59
    .line 60
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    return-object p0

    .line 65
    :pswitch_40
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 66
    .line 67
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 68
    .line 69
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;

    .line 74
    .line 75
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    return-object p0

    .line 80
    :pswitch_4f
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 81
    .line 82
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 83
    .line 84
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;

    .line 89
    .line 90
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    return-object p0

    .line 95
    :pswitch_5e
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 96
    .line 97
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 98
    .line 99
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;

    .line 104
    .line 105
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    return-object p0

    .line 110
    :pswitch_6d
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 111
    .line 112
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 113
    .line 114
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;

    .line 119
    .line 120
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    return-object p0

    .line 125
    :pswitch_7c
    check-cast p1, Ljava/lang/Integer;

    .line 126
    .line 127
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 128
    .line 129
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;

    .line 134
    .line 135
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    return-object p0

    .line 140
    nop

    .line 141
    :pswitch_data_8c
    .packed-switch 0x0
        :pswitch_7c
        :pswitch_6d
        :pswitch_5e
        :pswitch_4f
        :pswitch_40
        :pswitch_31
        :pswitch_23
        :pswitch_14
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 15

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->$r8$classId:B

    .line 2
    .line 3
    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 4
    .line 5
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 6
    .line 7
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->this$0:Ljava/lang/Object;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x1

    .line 11
    packed-switch v0, :pswitch_data_1ec

    .line 12
    .line 13
    .line 14
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 15
    .line 16
    iget-boolean v6, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->label:Z

    .line 17
    .line 18
    if-eqz v6, :cond_1e

    .line 19
    .line 20
    if-ne v6, v5, :cond_19

    .line 21
    .line 22
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto :goto_2e

    .line 26
    :cond_19
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    move-object v1, v4

    .line 30
    goto :goto_2e

    .line 31
    :cond_1e
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->L$0:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v3, Lkotlinx/coroutines/flow/FlowCollector;

    .line 37
    .line 38
    iput-boolean v5, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->label:Z

    .line 39
    .line 40
    invoke-interface {v3, p1, p0}, Lkotlinx/coroutines/flow/FlowCollector;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    if-ne p0, v0, :cond_2e

    .line 45
    .line 46
    move-object v1, v0

    .line 47
    :cond_2e
    :goto_2e
    return-object v1

    .line 48
    :pswitch_2f
    check-cast v3, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;

    .line 49
    .line 50
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 51
    .line 52
    iget-boolean v6, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->label:Z

    .line 53
    .line 54
    if-eqz v6, :cond_42

    .line 55
    .line 56
    if-ne v6, v5, :cond_3d

    .line 57
    .line 58
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    goto :goto_67

    .line 62
    :cond_3d
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    move-object v1, v4

    .line 66
    goto :goto_72

    .line 67
    :cond_42
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->L$0:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast p1, Lcom/xuannguyen/cmtoppo/ui/WorkflowState;

    .line 73
    .line 74
    iget p1, p1, Lcom/xuannguyen/cmtoppo/ui/WorkflowState;->vivoRfVerifyRemainingSec:I

    .line 75
    .line 76
    if-lez p1, :cond_53

    .line 77
    .line 78
    sget-object p0, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt;->VN_CARRIER_VOLTE_SMS_MAP:Ljava/util/Map;

    .line 79
    .line 80
    invoke-virtual {v3, p1}, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;->setIntValue(I)V

    .line 81
    .line 82
    .line 83
    goto :goto_72

    .line 84
    :cond_53
    :goto_53
    sget-object p1, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt;->VN_CARRIER_VOLTE_SMS_MAP:Ljava/util/Map;

    .line 85
    .line 86
    invoke-virtual {v3}, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;->getIntValue()I

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    if-lez p1, :cond_72

    .line 91
    .line 92
    iput-boolean v5, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->label:Z

    .line 93
    .line 94
    const-wide/16 v6, 0x3e8

    .line 95
    .line 96
    invoke-static {v6, v7, p0}, Lkotlinx/coroutines/DelayKt;->delay(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    if-ne p1, v0, :cond_67

    .line 101
    .line 102
    move-object v1, v0

    .line 103
    goto :goto_72

    .line 104
    :cond_67
    :goto_67
    sget-object p1, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt;->VN_CARRIER_VOLTE_SMS_MAP:Ljava/util/Map;

    .line 105
    .line 106
    invoke-virtual {v3}, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;->getIntValue()I

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    sub-int/2addr p1, v5

    .line 111
    invoke-virtual {v3, p1}, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;->setIntValue(I)V

    .line 112
    .line 113
    .line 114
    goto :goto_53

    .line 115
    :cond_72
    :goto_72
    return-object v1

    .line 116
    :pswitch_73
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 117
    .line 118
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    check-cast v3, Landroidx/compose/runtime/MutableState;

    .line 122
    .line 123
    iget-boolean p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->label:Z

    .line 124
    .line 125
    if-nez p1, :cond_8a

    .line 126
    .line 127
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->L$0:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowState;

    .line 130
    .line 131
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/ui/WorkflowState;->getNeedsPairing()Z

    .line 132
    .line 133
    .line 134
    move-result p0

    .line 135
    if-nez p0, :cond_89

    .line 136
    .line 137
    goto :goto_8a

    .line 138
    :cond_89
    const/4 v5, 0x0

    .line 139
    :cond_8a
    :goto_8a
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    invoke-interface {v3, p0}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    return-object v1

    .line 147
    :pswitch_92
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 148
    .line 149
    iget-boolean v6, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->label:Z

    .line 150
    .line 151
    if-eqz v6, :cond_a3

    .line 152
    .line 153
    if-ne v6, v5, :cond_9e

    .line 154
    .line 155
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    goto :goto_ba

    .line 159
    :cond_9e
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    move-object v1, v4

    .line 163
    goto :goto_c5

    .line 164
    :cond_a3
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 168
    .line 169
    iget-object p1, v3, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->setup:Lkotlinx/coroutines/flow/StateFlowImpl;

    .line 170
    .line 171
    new-instance v2, Landroidx/compose/runtime/Recomposer$join$2;

    .line 172
    .line 173
    const/4 v3, 0x2

    .line 174
    invoke-direct {v2, v3, v4, v5}, Landroidx/compose/runtime/Recomposer$join$2;-><init>(ILkotlin/coroutines/Continuation;B)V

    .line 175
    .line 176
    .line 177
    iput-boolean v5, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->label:Z

    .line 178
    .line 179
    invoke-static {p1, v2, p0}, Lkotlinx/coroutines/flow/StateFlowKt;->first(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    if-ne p1, v0, :cond_ba

    .line 184
    .line 185
    move-object v1, v0

    .line 186
    goto :goto_c5

    .line 187
    :cond_ba
    :goto_ba
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;

    .line 188
    .line 189
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;->connectPort:Ljava/lang/Integer;

    .line 190
    .line 191
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->L$0:Ljava/lang/Object;

    .line 192
    .line 193
    check-cast p0, Lkotlinx/coroutines/CompletableDeferredImpl;

    .line 194
    .line 195
    invoke-virtual {p0, p1}, Lkotlinx/coroutines/JobSupport;->makeCompleting$kotlinx_coroutines_core(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    :goto_c5
    return-object v1

    .line 199
    :pswitch_c6
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 200
    .line 201
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->label:Z

    .line 202
    .line 203
    if-eqz v1, :cond_d7

    .line 204
    .line 205
    if-ne v1, v5, :cond_d2

    .line 206
    .line 207
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    goto :goto_f9

    .line 211
    :cond_d2
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    move-object p1, v4

    .line 215
    goto :goto_f9

    .line 216
    :cond_d7
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 220
    .line 221
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->L$0:Ljava/lang/Object;

    .line 222
    .line 223
    check-cast p1, Ljava/lang/String;

    .line 224
    .line 225
    new-instance v1, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda4;

    .line 226
    .line 227
    const/16 v2, 0x13

    .line 228
    .line 229
    invoke-direct {v1, v2}, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda4;-><init>(B)V

    .line 230
    .line 231
    .line 232
    iput-object v3, v1, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda4;->f$0:Ljava/lang/Object;

    .line 233
    .line 234
    iput-object p1, v1, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda4;->f$1:Ljava/lang/Object;

    .line 235
    .line 236
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 237
    .line 238
    .line 239
    iput-boolean v5, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->label:Z

    .line 240
    .line 241
    sget-object p1, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->workerSeq:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 242
    .line 243
    invoke-virtual {v3, v1, p0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->io(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/jvm/internal/SuspendLambda;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    if-ne p1, v0, :cond_f9

    .line 248
    .line 249
    move-object p1, v0

    .line 250
    :cond_f9
    :goto_f9
    return-object p1

    .line 251
    :pswitch_fa
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 252
    .line 253
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->label:Z

    .line 254
    .line 255
    if-eqz v1, :cond_10b

    .line 256
    .line 257
    if-ne v1, v5, :cond_106

    .line 258
    .line 259
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 260
    .line 261
    .line 262
    goto :goto_12b

    .line 263
    :cond_106
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    move-object p1, v4

    .line 267
    goto :goto_12b

    .line 268
    :cond_10b
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 269
    .line 270
    .line 271
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 272
    .line 273
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->L$0:Ljava/lang/Object;

    .line 274
    .line 275
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 276
    .line 277
    new-instance v1, Lkotlin/collections/AbstractMap$$ExternalSyntheticLambda0;

    .line 278
    .line 279
    const/16 v2, 0x9

    .line 280
    .line 281
    invoke-direct {v1, v2}, Lkotlin/collections/AbstractMap$$ExternalSyntheticLambda0;-><init>(B)V

    .line 282
    .line 283
    .line 284
    iput-object p1, v1, Lkotlin/collections/AbstractMap$$ExternalSyntheticLambda0;->f$0:Ljava/lang/Object;

    .line 285
    .line 286
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 287
    .line 288
    .line 289
    iput-boolean v5, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->label:Z

    .line 290
    .line 291
    sget-object p1, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->workerSeq:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 292
    .line 293
    invoke-virtual {v3, v1, p0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->io(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/jvm/internal/SuspendLambda;)Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object p1

    .line 297
    if-ne p1, v0, :cond_12b

    .line 298
    .line 299
    move-object p1, v0

    .line 300
    :cond_12b
    :goto_12b
    return-object p1

    .line 301
    :pswitch_12c
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 302
    .line 303
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->label:Z

    .line 304
    .line 305
    if-eqz v1, :cond_13d

    .line 306
    .line 307
    if-ne v1, v5, :cond_138

    .line 308
    .line 309
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 310
    .line 311
    .line 312
    goto :goto_151

    .line 313
    :cond_138
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    move-object p1, v4

    .line 317
    goto :goto_151

    .line 318
    :cond_13d
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 319
    .line 320
    .line 321
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->L$0:Ljava/lang/Object;

    .line 322
    .line 323
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/JobReconciler;

    .line 324
    .line 325
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->sessionStateStore:Lcom/xuannguyen/cmtoppo/core/SessionStateStore;

    .line 326
    .line 327
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/SessionDiskRequest;

    .line 328
    .line 329
    iput-boolean v5, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->label:Z

    .line 330
    .line 331
    invoke-virtual {p1, v3, p0}, Lcom/xuannguyen/cmtoppo/core/SessionStateStore;->readDiskSnapshot(Lcom/xuannguyen/cmtoppo/core/SessionDiskRequest;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object p1

    .line 335
    if-ne p1, v0, :cond_151

    .line 336
    .line 337
    move-object p1, v0

    .line 338
    :cond_151
    :goto_151
    return-object p1

    .line 339
    :pswitch_152
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->L$0:Ljava/lang/Object;

    .line 340
    .line 341
    check-cast v0, Lkotlinx/coroutines/CoroutineScope;

    .line 342
    .line 343
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 344
    .line 345
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->label:Z

    .line 346
    .line 347
    if-eqz v1, :cond_169

    .line 348
    .line 349
    if-ne v1, v5, :cond_165

    .line 350
    .line 351
    :try_start_15e
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_161
    .catchall {:try_start_15e .. :try_end_161} :catchall_162

    .line 352
    .line 353
    .line 354
    goto :goto_17c

    .line 355
    :catchall_162
    move-exception v0

    .line 356
    move-object p0, v0

    .line 357
    goto :goto_17f

    .line 358
    :cond_165
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    goto :goto_189

    .line 362
    :cond_169
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 363
    .line 364
    .line 365
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/JobReconciler;

    .line 366
    .line 367
    :try_start_16e
    iget-object p1, v3, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->workerRuntime:Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;

    .line 368
    .line 369
    iput-object v4, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->L$0:Ljava/lang/Object;

    .line 370
    .line 371
    iput-boolean v5, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->label:Z

    .line 372
    .line 373
    invoke-virtual {p1, p0}, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->observeLiveEngineProgress(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    move-result-object p1

    .line 377
    if-ne p1, v0, :cond_17c

    .line 378
    .line 379
    move-object v4, v0

    .line 380
    goto :goto_189

    .line 381
    :cond_17c
    :goto_17c
    check-cast p1, Lorg/json/JSONObject;
    :try_end_17e
    .catchall {:try_start_16e .. :try_end_17e} :catchall_162

    .line 382
    .line 383
    goto :goto_183

    .line 384
    :goto_17f
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 385
    .line 386
    .line 387
    move-result-object p1

    .line 388
    :goto_183
    instance-of p0, p1, Lkotlin/Result$Failure;

    .line 389
    .line 390
    if-eqz p0, :cond_188

    .line 391
    .line 392
    goto :goto_189

    .line 393
    :cond_188
    move-object v4, p1

    .line 394
    :goto_189
    return-object v4

    .line 395
    :pswitch_18a
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->L$0:Ljava/lang/Object;

    .line 396
    .line 397
    check-cast v0, Ljava/lang/Integer;

    .line 398
    .line 399
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 400
    .line 401
    iget-boolean v6, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->label:Z

    .line 402
    .line 403
    if-eqz v6, :cond_19f

    .line 404
    .line 405
    if-ne v6, v5, :cond_19a

    .line 406
    .line 407
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 408
    .line 409
    .line 410
    goto :goto_1eb

    .line 411
    :cond_19a
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 412
    .line 413
    .line 414
    move-object p1, v4

    .line 415
    goto :goto_1eb

    .line 416
    :cond_19f
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 417
    .line 418
    .line 419
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 420
    .line 421
    iput-object v4, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->L$0:Ljava/lang/Object;

    .line 422
    .line 423
    iput-boolean v5, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;->label:Z

    .line 424
    .line 425
    sget-object p1, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->workerSeq:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 426
    .line 427
    invoke-virtual {v3}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->networkAllowed()Z

    .line 428
    .line 429
    .line 430
    move-result p1

    .line 431
    if-nez p1, :cond_1b2

    .line 432
    .line 433
    move-object p1, v4

    .line 434
    goto :goto_1e8

    .line 435
    :cond_1b2
    if-eqz v0, :cond_1d9

    .line 436
    .line 437
    iget-object p1, v3, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->setup:Lkotlinx/coroutines/flow/StateFlowImpl;

    .line 438
    .line 439
    :cond_1b6
    invoke-virtual {p1}, Lkotlinx/coroutines/flow/StateFlowImpl;->getValue()Ljava/lang/Object;

    .line 440
    .line 441
    .line 442
    move-result-object v2

    .line 443
    move-object v6, v2

    .line 444
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;

    .line 445
    .line 446
    iget-object v7, v6, Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;->connectPort:Ljava/lang/Integer;

    .line 447
    .line 448
    invoke-static {v7, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 449
    .line 450
    .line 451
    move-result v7

    .line 452
    if-eqz v7, :cond_1d0

    .line 453
    .line 454
    const/4 v11, 0x0

    .line 455
    const/16 v12, 0x1d

    .line 456
    .line 457
    const/4 v7, 0x0

    .line 458
    const/4 v8, 0x0

    .line 459
    const/4 v9, 0x0

    .line 460
    const/4 v10, 0x0

    .line 461
    invoke-static/range {v6 .. v12}, Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;->copy$default(Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;Ljava/lang/Integer;Ljava/lang/Integer;ZZZI)Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;

    .line 462
    .line 463
    .line 464
    move-result-object v6

    .line 465
    :cond_1d0
    invoke-virtual {p1, v2, v6}, Lkotlinx/coroutines/flow/StateFlowImpl;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 466
    .line 467
    .line 468
    move-result v2

    .line 469
    if-eqz v2, :cond_1b6

    .line 470
    .line 471
    invoke-virtual {v3}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->stopDiscovery()V

    .line 472
    .line 473
    .line 474
    :cond_1d9
    invoke-virtual {v3}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->discover()V

    .line 475
    .line 476
    .line 477
    new-instance p1, Lcom/xuannguyen/cmtoppo/core/ShellBroker$discover$1$4;

    .line 478
    .line 479
    invoke-direct {p1, v3, v4, v5}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$discover$1$4;-><init>(Lcom/xuannguyen/cmtoppo/core/ShellBroker;Lkotlin/coroutines/Continuation;B)V

    .line 480
    .line 481
    .line 482
    const-wide/16 v2, 0x1388

    .line 483
    .line 484
    invoke-static {v2, v3, p1, p0}, Lkotlinx/coroutines/DelayKt;->withTimeoutOrNull(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 485
    .line 486
    .line 487
    move-result-object p0

    .line 488
    move-object p1, p0

    .line 489
    :goto_1e8
    if-ne p1, v1, :cond_1eb

    .line 490
    .line 491
    move-object p1, v1

    .line 492
    :cond_1eb
    :goto_1eb
    return-object p1

    .line 493
    :pswitch_data_1ec
    .packed-switch 0x0
        :pswitch_18a
        :pswitch_152
        :pswitch_12c
        :pswitch_fa
        :pswitch_c6
        :pswitch_92
        :pswitch_73
        :pswitch_2f
    .end packed-switch
.end method
