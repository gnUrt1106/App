###### Class com.xuannguyen.cmtoppo.lab.RemoteLabUiKt$RemoteSupportScreen$5$1 (com.xuannguyen.cmtoppo.lab.RemoteLabUiKt$RemoteSupportScreen$5$1)
.class public final Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic $context:Ljava/lang/Object;

.field public synthetic $forceStep1$delegate:Ljava/lang/Object;

.field public $onAction:Ljava/lang/Object;

.field public $pairSuccessCount$delegate:Ljava/lang/Object;

.field public $paired$delegate:Ljava/lang/Object;

.field public final synthetic $r8$classId:B

.field public final synthetic $scanTick$delegate:Ljava/lang/Object;

.field public label:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/graphics/Bitmap;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V
    .registers 7

    const/4 v0, 0x4

    iput-byte v0, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$r8$classId:B

    .line 22
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$context:Ljava/lang/Object;

    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$onAction:Ljava/lang/Object;

    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$forceStep1$delegate:Ljava/lang/Object;

    iput-object p4, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$scanTick$delegate:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V
    .registers 8

    const/4 v0, 0x2

    iput-byte v0, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$r8$classId:B

    .line 21
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$paired$delegate:Ljava/lang/Object;

    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$forceStep1$delegate:Ljava/lang/Object;

    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$onAction:Ljava/lang/Object;

    iput-object p4, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$context:Ljava/lang/Object;

    iput-object p5, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$scanTick$delegate:Ljava/lang/Object;

    invoke-direct {p0, v0, p6}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;Landroid/content/Context;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;Lkotlin/coroutines/Continuation;)V
    .registers 9

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-byte v0, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$r8$classId:B

    .line 3
    .line 4
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$onAction:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$pairSuccessCount$delegate:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$context:Ljava/lang/Object;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$paired$delegate:Ljava/lang/Object;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$forceStep1$delegate:Ljava/lang/Object;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$scanTick$delegate:Ljava/lang/Object;

    .line 15
    .line 16
    const/4 p1, 0x2

    .line 17
    invoke-direct {p0, p1, p7}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/runtime/Recomposer;Landroidx/lifecycle/LifecycleOwner;Landroidx/compose/ui/platform/WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2;Landroid/view/View;Lkotlin/coroutines/Continuation;)V
    .registers 8

    const/4 v0, 0x3

    iput-byte v0, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$r8$classId:B

    .line 23
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$pairSuccessCount$delegate:Ljava/lang/Object;

    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$paired$delegate:Ljava/lang/Object;

    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$forceStep1$delegate:Ljava/lang/Object;

    iput-object p4, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$context:Ljava/lang/Object;

    iput-object p5, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$scanTick$delegate:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method

.method public constructor <init>(Lkotlinx/coroutines/channels/Channel;Landroidx/compose/animation/core/Animatable;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V
    .registers 7

    const/4 v0, 0x1

    iput-byte v0, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$r8$classId:B

    .line 24
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$context:Ljava/lang/Object;

    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$scanTick$delegate:Ljava/lang/Object;

    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$pairSuccessCount$delegate:Ljava/lang/Object;

    iput-object p4, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$paired$delegate:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .registers 15

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$r8$classId:B

    .line 2
    .line 3
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$scanTick$delegate:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$context:Ljava/lang/Object;

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_98

    .line 8
    .line 9
    .line 10
    new-instance v3, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;

    .line 11
    .line 12
    move-object v4, v2

    .line 13
    check-cast v4, Landroid/content/Context;

    .line 14
    .line 15
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$onAction:Ljava/lang/Object;

    .line 16
    .line 17
    move-object v5, p1

    .line 18
    check-cast v5, Landroid/graphics/Bitmap;

    .line 19
    .line 20
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$forceStep1$delegate:Ljava/lang/Object;

    .line 21
    .line 22
    move-object v6, p0

    .line 23
    check-cast v6, Landroidx/compose/runtime/MutableState;

    .line 24
    .line 25
    move-object v7, v1

    .line 26
    check-cast v7, Landroidx/compose/runtime/MutableState;

    .line 27
    .line 28
    move-object v8, p2

    .line 29
    invoke-direct/range {v3 .. v8}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;-><init>(Landroid/content/Context;Landroid/graphics/Bitmap;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    return-object v3

    .line 33
    :pswitch_20
    move-object v10, p2

    .line 34
    new-instance v4, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;

    .line 35
    .line 36
    iget-object p2, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$pairSuccessCount$delegate:Ljava/lang/Object;

    .line 37
    .line 38
    move-object v5, p2

    .line 39
    check-cast v5, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 40
    .line 41
    iget-object p2, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$paired$delegate:Ljava/lang/Object;

    .line 42
    .line 43
    move-object v6, p2

    .line 44
    check-cast v6, Landroidx/compose/runtime/Recomposer;

    .line 45
    .line 46
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$forceStep1$delegate:Ljava/lang/Object;

    .line 47
    .line 48
    move-object v7, p0

    .line 49
    check-cast v7, Landroidx/lifecycle/LifecycleOwner;

    .line 50
    .line 51
    move-object v8, v2

    .line 52
    check-cast v8, Landroidx/compose/ui/platform/WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2;

    .line 53
    .line 54
    move-object v9, v1

    .line 55
    check-cast v9, Landroid/view/View;

    .line 56
    .line 57
    invoke-direct/range {v4 .. v10}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/runtime/Recomposer;Landroidx/lifecycle/LifecycleOwner;Landroidx/compose/ui/platform/WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2;Landroid/view/View;Lkotlin/coroutines/Continuation;)V

    .line 58
    .line 59
    .line 60
    iput-object p1, v4, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$onAction:Ljava/lang/Object;

    .line 61
    .line 62
    return-object v4

    .line 63
    :pswitch_3e
    move-object v10, p2

    .line 64
    new-instance v4, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;

    .line 65
    .line 66
    iget-object p2, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$paired$delegate:Ljava/lang/Object;

    .line 67
    .line 68
    move-object v5, p2

    .line 69
    check-cast v5, Landroidx/compose/ui/input/pointer/PointerInputScope;

    .line 70
    .line 71
    iget-object p2, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$forceStep1$delegate:Ljava/lang/Object;

    .line 72
    .line 73
    move-object v6, p2

    .line 74
    check-cast v6, Lkotlin/jvm/functions/Function3;

    .line 75
    .line 76
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$onAction:Ljava/lang/Object;

    .line 77
    .line 78
    move-object v7, p0

    .line 79
    check-cast v7, Lkotlin/jvm/functions/Function1;

    .line 80
    .line 81
    move-object v8, v2

    .line 82
    check-cast v8, Lkotlin/jvm/functions/Function1;

    .line 83
    .line 84
    move-object v9, v1

    .line 85
    check-cast v9, Lkotlin/jvm/functions/Function1;

    .line 86
    .line 87
    invoke-direct/range {v4 .. v10}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;-><init>(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V

    .line 88
    .line 89
    .line 90
    iput-object p1, v4, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$pairSuccessCount$delegate:Ljava/lang/Object;

    .line 91
    .line 92
    return-object v4

    .line 93
    :pswitch_5c
    move-object v10, p2

    .line 94
    new-instance v4, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;

    .line 95
    .line 96
    move-object v5, v2

    .line 97
    check-cast v5, Lkotlinx/coroutines/channels/Channel;

    .line 98
    .line 99
    move-object v6, v1

    .line 100
    check-cast v6, Landroidx/compose/animation/core/Animatable;

    .line 101
    .line 102
    iget-object p2, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$pairSuccessCount$delegate:Ljava/lang/Object;

    .line 103
    .line 104
    move-object v7, p2

    .line 105
    check-cast v7, Landroidx/compose/runtime/MutableState;

    .line 106
    .line 107
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$paired$delegate:Ljava/lang/Object;

    .line 108
    .line 109
    move-object v8, p0

    .line 110
    check-cast v8, Landroidx/compose/runtime/MutableState;

    .line 111
    .line 112
    move-object v9, v10

    .line 113
    invoke-direct/range {v4 .. v9}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;-><init>(Lkotlinx/coroutines/channels/Channel;Landroidx/compose/animation/core/Animatable;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V

    .line 114
    .line 115
    .line 116
    iput-object p1, v4, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$forceStep1$delegate:Ljava/lang/Object;

    .line 117
    .line 118
    return-object v4

    .line 119
    :pswitch_76
    move-object v10, p2

    .line 120
    new-instance v4, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;

    .line 121
    .line 122
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$onAction:Ljava/lang/Object;

    .line 123
    .line 124
    move-object v5, p1

    .line 125
    check-cast v5, Lkotlin/jvm/functions/Function1;

    .line 126
    .line 127
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$pairSuccessCount$delegate:Ljava/lang/Object;

    .line 128
    .line 129
    move-object v6, p1

    .line 130
    check-cast v6, Landroidx/compose/runtime/MutableState;

    .line 131
    .line 132
    move-object v7, v2

    .line 133
    check-cast v7, Landroid/content/Context;

    .line 134
    .line 135
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$paired$delegate:Ljava/lang/Object;

    .line 136
    .line 137
    move-object v8, p1

    .line 138
    check-cast v8, Landroidx/compose/runtime/MutableState;

    .line 139
    .line 140
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$forceStep1$delegate:Ljava/lang/Object;

    .line 141
    .line 142
    move-object v9, p0

    .line 143
    check-cast v9, Landroidx/compose/runtime/MutableState;

    .line 144
    .line 145
    check-cast v1, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;

    .line 146
    .line 147
    move-object v11, v10

    .line 148
    move-object v10, v1

    .line 149
    invoke-direct/range {v4 .. v11}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;-><init>(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;Landroid/content/Context;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;Lkotlin/coroutines/Continuation;)V

    .line 150
    .line 151
    .line 152
    return-object v4

    .line 153
    :pswitch_data_98
    .packed-switch 0x0
        :pswitch_76
        :pswitch_5c
        :pswitch_3e
        :pswitch_20
    .end packed-switch
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 5

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$r8$classId:B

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
    packed-switch v0, :pswitch_data_42

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :pswitch_16
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;

    .line 28
    .line 29
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :pswitch_21
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;

    .line 39
    .line 40
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :pswitch_2c
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;

    .line 50
    .line 51
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0

    .line 56
    :pswitch_37
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    check-cast p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;

    .line 61
    .line 62
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0

    .line 67
    :pswitch_data_42
    .packed-switch 0x0
        :pswitch_37
        :pswitch_2c
        :pswitch_21
        :pswitch_16
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-byte v1, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$r8$classId:B

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    sget-object v3, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 7
    .line 8
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$scanTick$delegate:Ljava/lang/Object;

    .line 9
    .line 10
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$context:Ljava/lang/Object;

    .line 11
    .line 12
    const-string v6, "call to \'resume\' before \'invoke\' with coroutine"

    .line 13
    .line 14
    const/4 v7, 0x1

    .line 15
    const/4 v8, 0x0

    .line 16
    packed-switch v1, :pswitch_data_234

    .line 17
    .line 18
    .line 19
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 20
    .line 21
    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->label:Z

    .line 22
    .line 23
    if-eqz v2, :cond_2b

    .line 24
    .line 25
    if-ne v2, v7, :cond_26

    .line 26
    .line 27
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$paired$delegate:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v1, Landroidx/compose/runtime/MutableState;

    .line 30
    .line 31
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$pairSuccessCount$delegate:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, Landroidx/compose/runtime/MutableState;

    .line 34
    .line 35
    :try_start_22
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_25
    .catch Ljava/lang/Exception; {:try_start_22 .. :try_end_25} :catch_5b

    .line 36
    .line 37
    .line 38
    goto :goto_51

    .line 39
    :cond_26
    invoke-static {v6}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    move-object v3, v8

    .line 43
    goto :goto_70

    .line 44
    :cond_2b
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$forceStep1$delegate:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v2, Landroidx/compose/runtime/MutableState;

    .line 50
    .line 51
    :try_start_32
    sget-object v6, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 52
    .line 53
    sget-object v6, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 54
    .line 55
    new-instance v9, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$UeActivationCard$11$5$1$4$1$1$1$1;

    .line 56
    .line 57
    check-cast v5, Landroid/content/Context;

    .line 58
    .line 59
    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$onAction:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v10, Landroid/graphics/Bitmap;

    .line 62
    .line 63
    invoke-direct {v9, v5, v10, v8, v7}, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$UeActivationCard$11$5$1$4$1$1$1$1;-><init>(Landroid/content/Context;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;B)V

    .line 64
    .line 65
    .line 66
    iput-object v2, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$pairSuccessCount$delegate:Ljava/lang/Object;

    .line 67
    .line 68
    iput-object v2, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$paired$delegate:Ljava/lang/Object;

    .line 69
    .line 70
    iput-boolean v7, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->label:Z

    .line 71
    .line 72
    invoke-static {v6, v9, v0}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0
    :try_end_4b
    .catch Ljava/lang/Exception; {:try_start_32 .. :try_end_4b} :catch_5a

    .line 76
    if-ne v0, v1, :cond_4f

    .line 77
    .line 78
    move-object v3, v1

    .line 79
    goto :goto_70

    .line 80
    :cond_4f
    move-object v0, v2

    .line 81
    move-object v1, v0

    .line 82
    :goto_51
    :try_start_51
    new-instance v2, Ljava/lang/Integer;

    .line 83
    .line 84
    const v5, 0x7f0b04bd

    .line 85
    .line 86
    .line 87
    invoke-direct {v2, v5}, Ljava/lang/Integer;-><init>(I)V
    :try_end_59
    .catch Ljava/lang/Exception; {:try_start_51 .. :try_end_59} :catch_5b

    .line 88
    .line 89
    .line 90
    goto :goto_64

    .line 91
    :catch_5a
    move-object v0, v2

    .line 92
    :catch_5b
    new-instance v2, Ljava/lang/Integer;

    .line 93
    .line 94
    const v1, 0x7f0b04bc

    .line 95
    .line 96
    .line 97
    invoke-direct {v2, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 98
    .line 99
    .line 100
    move-object v1, v0

    .line 101
    :goto_64
    sget-object v0, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt;->VN_CARRIER_VOLTE_SMS_MAP:Ljava/util/Map;

    .line 102
    .line 103
    invoke-interface {v1, v2}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    check-cast v4, Landroidx/compose/runtime/MutableState;

    .line 107
    .line 108
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 109
    .line 110
    invoke-interface {v4, v0}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    :goto_70
    return-object v3

    .line 114
    :pswitch_71
    check-cast v5, Landroidx/compose/ui/platform/WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2;

    .line 115
    .line 116
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$forceStep1$delegate:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v1, Landroidx/lifecycle/LifecycleOwner;

    .line 119
    .line 120
    sget-object v9, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 121
    .line 122
    iget-boolean v10, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->label:Z

    .line 123
    .line 124
    if-eqz v10, :cond_92

    .line 125
    .line 126
    if-ne v10, v7, :cond_8c

    .line 127
    .line 128
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$onAction:Ljava/lang/Object;

    .line 129
    .line 130
    move-object v2, v0

    .line 131
    check-cast v2, Lkotlinx/coroutines/Job;

    .line 132
    .line 133
    :try_start_84
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_87
    .catchall {:try_start_84 .. :try_end_87} :catchall_89

    .line 134
    .line 135
    .line 136
    goto/16 :goto_fd

    .line 137
    .line 138
    :catchall_89
    move-exception v0

    .line 139
    goto/16 :goto_10a

    .line 140
    .line 141
    :cond_8c
    invoke-static {v6}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    move-object v3, v8

    .line 145
    goto/16 :goto_109

    .line 146
    .line 147
    :cond_92
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$onAction:Ljava/lang/Object;

    .line 151
    .line 152
    check-cast v6, Lkotlinx/coroutines/CoroutineScope;

    .line 153
    .line 154
    :try_start_99
    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$pairSuccessCount$delegate:Ljava/lang/Object;

    .line 155
    .line 156
    check-cast v10, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 157
    .line 158
    iget-object v10, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 159
    .line 160
    check-cast v10, Landroidx/compose/ui/platform/MotionDurationScaleImpl;

    .line 161
    .line 162
    if-eqz v10, :cond_cf

    .line 163
    .line 164
    check-cast v4, Landroid/view/View;

    .line 165
    .line 166
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    invoke-static {v4}, Landroidx/compose/ui/platform/WindowRecomposer_androidKt;->getAnimationScaleFlowFor(Landroid/content/Context;)Lkotlinx/coroutines/flow/StateFlow;

    .line 175
    .line 176
    .line 177
    move-result-object v4

    .line 178
    invoke-interface {v4}, Lkotlinx/coroutines/flow/StateFlow;->getValue()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v11

    .line 182
    check-cast v11, Ljava/lang/Number;

    .line 183
    .line 184
    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    .line 185
    .line 186
    .line 187
    move-result v11

    .line 188
    iget-object v12, v10, Landroidx/compose/ui/platform/MotionDurationScaleImpl;->scaleFactor$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableFloatState;

    .line 189
    .line 190
    invoke-virtual {v12, v11}, Landroidx/compose/runtime/ParcelableSnapshotMutableFloatState;->setFloatValue(F)V

    .line 191
    .line 192
    .line 193
    new-instance v11, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 194
    .line 195
    const/16 v12, 0x12

    .line 196
    .line 197
    invoke-direct {v11, v4, v10, v8, v12}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 198
    .line 199
    .line 200
    invoke-static {v6, v8, v11, v2}, Lkotlinx/coroutines/DelayKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;I)Lkotlinx/coroutines/StandaloneCoroutine;

    .line 201
    .line 202
    .line 203
    move-result-object v2
    :try_end_cb
    .catchall {:try_start_99 .. :try_end_cb} :catchall_cc

    .line 204
    goto :goto_d0

    .line 205
    :catchall_cc
    move-exception v0

    .line 206
    move-object v2, v8

    .line 207
    goto :goto_10a

    .line 208
    :cond_cf
    move-object v2, v8

    .line 209
    :goto_d0
    :try_start_d0
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$paired$delegate:Ljava/lang/Object;

    .line 210
    .line 211
    check-cast v4, Landroidx/compose/runtime/Recomposer;

    .line 212
    .line 213
    iput-object v2, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$onAction:Ljava/lang/Object;

    .line 214
    .line 215
    iput-boolean v7, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->label:Z

    .line 216
    .line 217
    new-instance v6, Landroidx/compose/runtime/Recomposer$runRecomposeAndApplyChanges$2;

    .line 218
    .line 219
    invoke-direct {v6, v4, v8}, Landroidx/compose/runtime/Recomposer$runRecomposeAndApplyChanges$2;-><init>(Landroidx/compose/runtime/Recomposer;Lkotlin/coroutines/Continuation;)V

    .line 220
    .line 221
    .line 222
    iget-object v7, v0, Lkotlin/coroutines/jvm/internal/ContinuationImpl;->_context:Lkotlin/coroutines/CoroutineContext;

    .line 223
    .line 224
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 225
    .line 226
    .line 227
    invoke-static {v7}, Landroidx/compose/runtime/Updater;->getMonotonicFrameClock(Lkotlin/coroutines/CoroutineContext;)Landroidx/compose/runtime/BroadcastFrameClock;

    .line 228
    .line 229
    .line 230
    move-result-object v7

    .line 231
    iget-object v10, v4, Landroidx/compose/runtime/Recomposer;->broadcastFrameClock:Landroidx/compose/runtime/BroadcastFrameClock;

    .line 232
    .line 233
    new-instance v11, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$7$1;

    .line 234
    .line 235
    invoke-direct {v11, v4, v6, v7, v8}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$7$1;-><init>(Landroidx/compose/runtime/Recomposer;Landroidx/compose/runtime/Recomposer$runRecomposeAndApplyChanges$2;Landroidx/compose/runtime/BroadcastFrameClock;Lkotlin/coroutines/Continuation;)V

    .line 236
    .line 237
    .line 238
    invoke-static {v10, v11, v0}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v0
    :try_end_f1
    .catchall {:try_start_d0 .. :try_end_f1} :catchall_89

    .line 242
    if-ne v0, v9, :cond_f4

    .line 243
    .line 244
    goto :goto_f5

    .line 245
    :cond_f4
    move-object v0, v3

    .line 246
    :goto_f5
    if-ne v0, v9, :cond_f8

    .line 247
    .line 248
    goto :goto_f9

    .line 249
    :cond_f8
    move-object v0, v3

    .line 250
    :goto_f9
    if-ne v0, v9, :cond_fd

    .line 251
    .line 252
    move-object v3, v9

    .line 253
    goto :goto_109

    .line 254
    :cond_fd
    :goto_fd
    if-eqz v2, :cond_102

    .line 255
    .line 256
    invoke-interface {v2, v8}, Lkotlinx/coroutines/Job;->cancel(Ljava/util/concurrent/CancellationException;)V

    .line 257
    .line 258
    .line 259
    :cond_102
    invoke-interface {v1}, Landroidx/lifecycle/LifecycleOwner;->getLifecycle()Landroidx/lifecycle/Lifecycle;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    invoke-virtual {v0, v5}, Landroidx/lifecycle/Lifecycle;->removeObserver(Landroidx/lifecycle/LifecycleObserver;)V

    .line 264
    .line 265
    .line 266
    :goto_109
    return-object v3

    .line 267
    :goto_10a
    if-eqz v2, :cond_10f

    .line 268
    .line 269
    invoke-interface {v2, v8}, Lkotlinx/coroutines/Job;->cancel(Ljava/util/concurrent/CancellationException;)V

    .line 270
    .line 271
    .line 272
    :cond_10f
    invoke-interface {v1}, Landroidx/lifecycle/LifecycleOwner;->getLifecycle()Landroidx/lifecycle/Lifecycle;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    invoke-virtual {v1, v5}, Landroidx/lifecycle/Lifecycle;->removeObserver(Landroidx/lifecycle/LifecycleObserver;)V

    .line 277
    .line 278
    .line 279
    throw v0

    .line 280
    :pswitch_117
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$paired$delegate:Ljava/lang/Object;

    .line 281
    .line 282
    check-cast v1, Landroidx/compose/ui/input/pointer/PointerInputScope;

    .line 283
    .line 284
    sget-object v2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 285
    .line 286
    iget-boolean v9, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->label:Z

    .line 287
    .line 288
    if-eqz v9, :cond_12c

    .line 289
    .line 290
    if-ne v9, v7, :cond_127

    .line 291
    .line 292
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 293
    .line 294
    .line 295
    goto :goto_158

    .line 296
    :cond_127
    invoke-static {v6}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 297
    .line 298
    .line 299
    move-object v3, v8

    .line 300
    goto :goto_158

    .line 301
    :cond_12c
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 302
    .line 303
    .line 304
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$pairSuccessCount$delegate:Ljava/lang/Object;

    .line 305
    .line 306
    move-object v9, v6

    .line 307
    check-cast v9, Lkotlinx/coroutines/CoroutineScope;

    .line 308
    .line 309
    new-instance v14, Landroidx/compose/foundation/gestures/PressGestureScopeImpl;

    .line 310
    .line 311
    invoke-direct {v14, v1}, Landroidx/compose/foundation/gestures/PressGestureScopeImpl;-><init>(Landroidx/compose/ui/unit/Density;)V

    .line 312
    .line 313
    .line 314
    new-instance v8, Landroidx/compose/foundation/gestures/TapGestureDetectorKt$detectTapGestures$2$1;

    .line 315
    .line 316
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$forceStep1$delegate:Ljava/lang/Object;

    .line 317
    .line 318
    move-object v10, v6

    .line 319
    check-cast v10, Lkotlin/jvm/functions/Function3;

    .line 320
    .line 321
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$onAction:Ljava/lang/Object;

    .line 322
    .line 323
    move-object v11, v6

    .line 324
    check-cast v11, Lkotlin/jvm/functions/Function1;

    .line 325
    .line 326
    move-object v12, v5

    .line 327
    check-cast v12, Lkotlin/jvm/functions/Function1;

    .line 328
    .line 329
    move-object v13, v4

    .line 330
    check-cast v13, Lkotlin/jvm/functions/Function1;

    .line 331
    .line 332
    const/4 v15, 0x0

    .line 333
    invoke-direct/range {v8 .. v15}, Landroidx/compose/foundation/gestures/TapGestureDetectorKt$detectTapGestures$2$1;-><init>(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/gestures/PressGestureScopeImpl;Lkotlin/coroutines/Continuation;)V

    .line 334
    .line 335
    .line 336
    iput-boolean v7, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->label:Z

    .line 337
    .line 338
    invoke-static {v1, v8, v0}, Landroidx/compose/ui/geometry/SizeKt;->awaitEachGesture(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    if-ne v0, v2, :cond_158

    .line 343
    .line 344
    move-object v3, v2

    .line 345
    :cond_158
    :goto_158
    return-object v3

    .line 346
    :pswitch_159
    check-cast v5, Lkotlinx/coroutines/channels/Channel;

    .line 347
    .line 348
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 349
    .line 350
    iget-boolean v9, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->label:Z

    .line 351
    .line 352
    if-eqz v9, :cond_176

    .line 353
    .line 354
    if-ne v9, v7, :cond_171

    .line 355
    .line 356
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$onAction:Ljava/lang/Object;

    .line 357
    .line 358
    check-cast v6, Lkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator;

    .line 359
    .line 360
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$forceStep1$delegate:Ljava/lang/Object;

    .line 361
    .line 362
    check-cast v9, Lkotlinx/coroutines/CoroutineScope;

    .line 363
    .line 364
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 365
    .line 366
    .line 367
    move-object/from16 v10, p1

    .line 368
    .line 369
    goto :goto_194

    .line 370
    :cond_171
    invoke-static {v6}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 371
    .line 372
    .line 373
    move-object v3, v8

    .line 374
    goto :goto_1ca

    .line 375
    :cond_176
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 376
    .line 377
    .line 378
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$forceStep1$delegate:Ljava/lang/Object;

    .line 379
    .line 380
    check-cast v6, Lkotlinx/coroutines/CoroutineScope;

    .line 381
    .line 382
    invoke-interface {v5}, Lkotlinx/coroutines/channels/Channel;->iterator()Lkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator;

    .line 383
    .line 384
    .line 385
    move-result-object v9

    .line 386
    move-object/from16 v19, v9

    .line 387
    .line 388
    move-object v9, v6

    .line 389
    move-object/from16 v6, v19

    .line 390
    .line 391
    :goto_186
    iput-object v9, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$forceStep1$delegate:Ljava/lang/Object;

    .line 392
    .line 393
    iput-object v6, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$onAction:Ljava/lang/Object;

    .line 394
    .line 395
    iput-boolean v7, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->label:Z

    .line 396
    .line 397
    invoke-virtual {v6, v0}, Lkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator;->hasNext(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 398
    .line 399
    .line 400
    move-result-object v10

    .line 401
    if-ne v10, v1, :cond_194

    .line 402
    .line 403
    move-object v3, v1

    .line 404
    goto :goto_1ca

    .line 405
    :cond_194
    :goto_194
    check-cast v10, Ljava/lang/Boolean;

    .line 406
    .line 407
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 408
    .line 409
    .line 410
    move-result v10

    .line 411
    if-eqz v10, :cond_1ca

    .line 412
    .line 413
    invoke-virtual {v6}, Lkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator;->next()Ljava/lang/Object;

    .line 414
    .line 415
    .line 416
    move-result-object v10

    .line 417
    invoke-interface {v5}, Lkotlinx/coroutines/channels/Channel;->tryReceive-PtdJZtk()Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object v11

    .line 421
    instance-of v12, v11, Lkotlinx/coroutines/channels/ChannelResult$Failed;

    .line 422
    .line 423
    if-nez v12, :cond_1a9

    .line 424
    .line 425
    goto :goto_1aa

    .line 426
    :cond_1a9
    move-object v11, v8

    .line 427
    :goto_1aa
    if-nez v11, :cond_1ae

    .line 428
    .line 429
    move-object v13, v10

    .line 430
    goto :goto_1af

    .line 431
    :cond_1ae
    move-object v13, v11

    .line 432
    :goto_1af
    new-instance v12, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1;

    .line 433
    .line 434
    move-object v14, v4

    .line 435
    check-cast v14, Landroidx/compose/animation/core/Animatable;

    .line 436
    .line 437
    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$pairSuccessCount$delegate:Ljava/lang/Object;

    .line 438
    .line 439
    move-object v15, v10

    .line 440
    check-cast v15, Landroidx/compose/runtime/MutableState;

    .line 441
    .line 442
    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$paired$delegate:Ljava/lang/Object;

    .line 443
    .line 444
    move-object/from16 v16, v10

    .line 445
    .line 446
    check-cast v16, Landroidx/compose/runtime/MutableState;

    .line 447
    .line 448
    const/16 v17, 0x0

    .line 449
    .line 450
    const/16 v18, 0x1

    .line 451
    .line 452
    invoke-direct/range {v12 .. v18}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 453
    .line 454
    .line 455
    invoke-static {v9, v8, v12, v2}, Lkotlinx/coroutines/DelayKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;I)Lkotlinx/coroutines/StandaloneCoroutine;

    .line 456
    .line 457
    .line 458
    goto :goto_186

    .line 459
    :cond_1ca
    :goto_1ca
    return-object v3

    .line 460
    :pswitch_1cb
    check-cast v4, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;

    .line 461
    .line 462
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 463
    .line 464
    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->label:Z

    .line 465
    .line 466
    if-eqz v2, :cond_1e0

    .line 467
    .line 468
    if-ne v2, v7, :cond_1db

    .line 469
    .line 470
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 471
    .line 472
    .line 473
    move-object/from16 v2, p1

    .line 474
    .line 475
    goto :goto_209

    .line 476
    :cond_1db
    invoke-static {v6}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 477
    .line 478
    .line 479
    move-object v3, v8

    .line 480
    goto :goto_232

    .line 481
    :cond_1e0
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 482
    .line 483
    .line 484
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$pairSuccessCount$delegate:Ljava/lang/Object;

    .line 485
    .line 486
    check-cast v2, Landroidx/compose/runtime/MutableState;

    .line 487
    .line 488
    invoke-interface {v2}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    .line 489
    .line 490
    .line 491
    move-result-object v2

    .line 492
    check-cast v2, Ljava/lang/Number;

    .line 493
    .line 494
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 495
    .line 496
    .line 497
    move-result v2

    .line 498
    if-lez v2, :cond_232

    .line 499
    .line 500
    sget-object v2, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 501
    .line 502
    sget-object v2, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 503
    .line 504
    new-instance v6, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$6$1$1;

    .line 505
    .line 506
    check-cast v5, Landroid/content/Context;

    .line 507
    .line 508
    const/4 v9, 0x2

    .line 509
    invoke-direct {v6, v5, v8, v9}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$6$1$1;-><init>(Landroid/content/Context;Lkotlin/coroutines/Continuation;B)V

    .line 510
    .line 511
    .line 512
    iput-boolean v7, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->label:Z

    .line 513
    .line 514
    invoke-static {v2, v6, v0}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 515
    .line 516
    .line 517
    move-result-object v2

    .line 518
    if-ne v2, v1, :cond_209

    .line 519
    .line 520
    move-object v3, v1

    .line 521
    goto :goto_232

    .line 522
    :cond_209
    :goto_209
    check-cast v2, Ljava/lang/Boolean;

    .line 523
    .line 524
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 525
    .line 526
    .line 527
    move-result v1

    .line 528
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$paired$delegate:Ljava/lang/Object;

    .line 529
    .line 530
    check-cast v5, Landroidx/compose/runtime/MutableState;

    .line 531
    .line 532
    invoke-interface {v5, v2}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    .line 533
    .line 534
    .line 535
    if-eqz v1, :cond_232

    .line 536
    .line 537
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$forceStep1$delegate:Ljava/lang/Object;

    .line 538
    .line 539
    check-cast v1, Landroidx/compose/runtime/MutableState;

    .line 540
    .line 541
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 542
    .line 543
    invoke-interface {v1, v2}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    .line 544
    .line 545
    .line 546
    invoke-virtual {v4}, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;->getIntValue()I

    .line 547
    .line 548
    .line 549
    move-result v1

    .line 550
    add-int/2addr v1, v7

    .line 551
    invoke-virtual {v4, v1}, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;->setIntValue(I)V

    .line 552
    .line 553
    .line 554
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteSupportScreen$5$1;->$onAction:Ljava/lang/Object;

    .line 555
    .line 556
    check-cast v0, Lkotlin/jvm/functions/Function1;

    .line 557
    .line 558
    sget-object v1, Lcom/xuannguyen/cmtoppo/ui/UiAction$PrepareConnection;->INSTANCE:Lcom/xuannguyen/cmtoppo/ui/UiAction$PrepareConnection;

    .line 559
    .line 560
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 561
    .line 562
    .line 563
    :cond_232
    :goto_232
    return-object v3

    .line 564
    nop

    .line 565
    :pswitch_data_234
    .packed-switch 0x0
        :pswitch_1cb
        :pswitch_159
        :pswitch_117
        :pswitch_71
    .end packed-switch
.end method
