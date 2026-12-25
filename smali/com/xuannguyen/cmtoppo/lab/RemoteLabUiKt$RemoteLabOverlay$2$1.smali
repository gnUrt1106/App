###### Class com.xuannguyen.cmtoppo.lab.RemoteLabUiKt$RemoteLabOverlay$2$1 (com.xuannguyen.cmtoppo.lab.RemoteLabUiKt$RemoteLabOverlay$2$1)
.class public final Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic $autoDismissOnConnected:Z

.field public final synthetic $onDismiss:Ljava/lang/Object;

.field public final synthetic $r8$classId:B

.field public final synthetic $sawPreConnected$delegate:Landroidx/compose/runtime/MutableState;

.field public $showScreen:Z

.field public $state$delegate:Landroidx/compose/runtime/MutableState;


# direct methods
.method public constructor <init>(Landroidx/compose/runtime/MutableState;ZLandroidx/compose/foundation/interaction/MutableInteractionSourceImpl;Lkotlin/coroutines/Continuation;)V
    .registers 6

    const/4 v0, 0x1

    iput-byte v0, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$r8$classId:B

    .line 20
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$sawPreConnected$delegate:Landroidx/compose/runtime/MutableState;

    iput-boolean p2, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$autoDismissOnConnected:Z

    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$onDismiss:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method

.method public constructor <init>(ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;Lkotlin/coroutines/Continuation;)V
    .registers 7

    const/4 v0, 0x2

    iput-byte v0, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$r8$classId:B

    .line 19
    iput-boolean p1, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$autoDismissOnConnected:Z

    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$onDismiss:Ljava/lang/Object;

    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$state$delegate:Landroidx/compose/runtime/MutableState;

    iput-object p4, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$sawPreConnected$delegate:Landroidx/compose/runtime/MutableState;

    invoke-direct {p0, v0, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method

.method public constructor <init>(ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V
    .registers 8

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-byte v0, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$r8$classId:B

    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$showScreen:Z

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$autoDismissOnConnected:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$onDismiss:Ljava/lang/Object;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$state$delegate:Landroidx/compose/runtime/MutableState;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$sawPreConnected$delegate:Landroidx/compose/runtime/MutableState;

    .line 13
    .line 14
    const/4 p1, 0x2

    .line 15
    invoke-direct {p0, p1, p6}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .registers 13

    .line 1
    iget-byte p1, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$r8$classId:B

    .line 2
    .line 3
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$sawPreConnected$delegate:Landroidx/compose/runtime/MutableState;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$onDismiss:Ljava/lang/Object;

    .line 6
    .line 7
    packed-switch p1, :pswitch_data_38

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;

    .line 11
    .line 12
    move-object v4, v1

    .line 13
    check-cast v4, Lkotlin/jvm/functions/Function1;

    .line 14
    .line 15
    iget-object v5, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$state$delegate:Landroidx/compose/runtime/MutableState;

    .line 16
    .line 17
    move-object v6, v0

    .line 18
    check-cast v6, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;

    .line 19
    .line 20
    iget-boolean v3, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$autoDismissOnConnected:Z

    .line 21
    .line 22
    move-object v7, p2

    .line 23
    invoke-direct/range {v2 .. v7}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;-><init>(ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    return-object v2

    .line 27
    :pswitch_1a
    move-object v7, p2

    .line 28
    new-instance p1, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;

    .line 29
    .line 30
    iget-boolean p0, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$autoDismissOnConnected:Z

    .line 31
    .line 32
    check-cast v1, Landroidx/compose/foundation/interaction/MutableInteractionSourceImpl;

    .line 33
    .line 34
    invoke-direct {p1, v0, p0, v1, v7}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;-><init>(Landroidx/compose/runtime/MutableState;ZLandroidx/compose/foundation/interaction/MutableInteractionSourceImpl;Lkotlin/coroutines/Continuation;)V

    .line 35
    .line 36
    .line 37
    return-object p1

    .line 38
    :pswitch_25
    move-object v7, p2

    .line 39
    new-instance v3, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;

    .line 40
    .line 41
    iget-boolean v4, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$showScreen:Z

    .line 42
    .line 43
    move-object v6, v1

    .line 44
    check-cast v6, Lkotlin/jvm/functions/Function0;

    .line 45
    .line 46
    move-object v9, v7

    .line 47
    iget-object v7, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$state$delegate:Landroidx/compose/runtime/MutableState;

    .line 48
    .line 49
    iget-object v8, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$sawPreConnected$delegate:Landroidx/compose/runtime/MutableState;

    .line 50
    .line 51
    iget-boolean v5, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$autoDismissOnConnected:Z

    .line 52
    .line 53
    invoke-direct/range {v3 .. v9}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;-><init>(ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V

    .line 54
    .line 55
    .line 56
    return-object v3

    .line 57
    :pswitch_data_38
    .packed-switch 0x0
        :pswitch_25
        :pswitch_1a
    .end packed-switch
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 5

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$r8$classId:B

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
    packed-switch v0, :pswitch_data_2c

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :pswitch_16
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;

    .line 28
    .line 29
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :pswitch_21
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;

    .line 39
    .line 40
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    return-object v1

    .line 44
    nop

    .line 45
    :pswitch_data_2c
    .packed-switch 0x0
        :pswitch_21
        :pswitch_16
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 11

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$r8$classId:B

    .line 2
    .line 3
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    sget-object v3, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 7
    .line 8
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$onDismiss:Ljava/lang/Object;

    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    iget-object v6, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$sawPreConnected$delegate:Landroidx/compose/runtime/MutableState;

    .line 12
    .line 13
    iget-boolean v7, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$autoDismissOnConnected:Z

    .line 14
    .line 15
    packed-switch v0, :pswitch_data_ea

    .line 16
    .line 17
    .line 18
    check-cast v6, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;

    .line 19
    .line 20
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 21
    .line 22
    iget-boolean v8, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$showScreen:Z

    .line 23
    .line 24
    if-eqz v8, :cond_24

    .line 25
    .line 26
    if-ne v8, v2, :cond_1f

    .line 27
    .line 28
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_4f

    .line 32
    :cond_1f
    invoke-static {v1}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    move-object v3, v5

    .line 36
    goto :goto_6a

    .line 37
    :cond_24
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    if-eqz v7, :cond_62

    .line 41
    .line 42
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$state$delegate:Landroidx/compose/runtime/MutableState;

    .line 43
    .line 44
    sget-object v1, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt;->VN_CARRIER_VOLTE_SMS_MAP:Ljava/util/Map;

    .line 45
    .line 46
    invoke-interface {p1}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, Ljava/lang/Boolean;

    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_3a

    .line 57
    .line 58
    goto :goto_62

    .line 59
    :cond_3a
    :goto_3a
    sget-object p1, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt;->VN_CARRIER_VOLTE_SMS_MAP:Ljava/util/Map;

    .line 60
    .line 61
    invoke-virtual {v6}, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;->getIntValue()I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    const/4 v1, 0x6

    .line 66
    if-ge p1, v1, :cond_5a

    .line 67
    .line 68
    iput-boolean v2, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$showScreen:Z

    .line 69
    .line 70
    const-wide/16 v7, 0x3e8

    .line 71
    .line 72
    invoke-static {v7, v8, p0}, Lkotlinx/coroutines/DelayKt;->delay(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    if-ne p1, v0, :cond_4f

    .line 77
    .line 78
    move-object v3, v0

    .line 79
    goto :goto_6a

    .line 80
    :cond_4f
    :goto_4f
    sget-object p1, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt;->VN_CARRIER_VOLTE_SMS_MAP:Ljava/util/Map;

    .line 81
    .line 82
    invoke-virtual {v6}, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;->getIntValue()I

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    add-int/2addr p1, v2

    .line 87
    invoke-virtual {v6, p1}, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;->setIntValue(I)V

    .line 88
    .line 89
    .line 90
    goto :goto_3a

    .line 91
    :cond_5a
    check-cast v4, Lkotlin/jvm/functions/Function1;

    .line 92
    .line 93
    sget-object p0, Lcom/xuannguyen/cmtoppo/ui/UiAction$AutoRebootStage2;->INSTANCE:Lcom/xuannguyen/cmtoppo/ui/UiAction$AutoRebootStage2;

    .line 94
    .line 95
    invoke-interface {v4, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    goto :goto_6a

    .line 99
    :cond_62
    :goto_62
    if-nez v7, :cond_6a

    .line 100
    .line 101
    sget-object p0, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt;->VN_CARRIER_VOLTE_SMS_MAP:Ljava/util/Map;

    .line 102
    .line 103
    const/4 p0, 0x0

    .line 104
    invoke-virtual {v6, p0}, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;->setIntValue(I)V

    .line 105
    .line 106
    .line 107
    :cond_6a
    :goto_6a
    return-object v3

    .line 108
    :pswitch_6b
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 109
    .line 110
    iget-boolean v8, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$showScreen:Z

    .line 111
    .line 112
    if-eqz v8, :cond_7e

    .line 113
    .line 114
    if-ne v8, v2, :cond_79

    .line 115
    .line 116
    iget-object v6, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$state$delegate:Landroidx/compose/runtime/MutableState;

    .line 117
    .line 118
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    goto :goto_a6

    .line 122
    :cond_79
    invoke-static {v1}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    move-object v3, v5

    .line 126
    goto :goto_a9

    .line 127
    :cond_7e
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    invoke-interface {v6}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    check-cast p1, Landroidx/compose/foundation/interaction/PressInteraction$Press;

    .line 135
    .line 136
    if-eqz p1, :cond_a9

    .line 137
    .line 138
    check-cast v4, Landroidx/compose/foundation/interaction/MutableInteractionSourceImpl;

    .line 139
    .line 140
    if-eqz v7, :cond_93

    .line 141
    .line 142
    new-instance v1, Landroidx/compose/foundation/interaction/PressInteraction$Release;

    .line 143
    .line 144
    invoke-direct {v1, p1}, Landroidx/compose/foundation/interaction/PressInteraction$Release;-><init>(Landroidx/compose/foundation/interaction/PressInteraction$Press;)V

    .line 145
    .line 146
    .line 147
    goto :goto_98

    .line 148
    :cond_93
    new-instance v1, Landroidx/compose/foundation/interaction/PressInteraction$Cancel;

    .line 149
    .line 150
    invoke-direct {v1, p1}, Landroidx/compose/foundation/interaction/PressInteraction$Cancel;-><init>(Landroidx/compose/foundation/interaction/PressInteraction$Press;)V

    .line 151
    .line 152
    .line 153
    :goto_98
    if-eqz v4, :cond_a6

    .line 154
    .line 155
    iput-object v6, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$state$delegate:Landroidx/compose/runtime/MutableState;

    .line 156
    .line 157
    iput-boolean v2, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$showScreen:Z

    .line 158
    .line 159
    invoke-virtual {v4, v1, p0}, Landroidx/compose/foundation/interaction/MutableInteractionSourceImpl;->emit(Landroidx/compose/foundation/interaction/Interaction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    if-ne p0, v0, :cond_a6

    .line 164
    .line 165
    move-object v3, v0

    .line 166
    goto :goto_a9

    .line 167
    :cond_a6
    :goto_a6
    invoke-interface {v6, v5}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    :cond_a9
    :goto_a9
    return-object v3

    .line 171
    :pswitch_aa
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$state$delegate:Landroidx/compose/runtime/MutableState;

    .line 172
    .line 173
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 174
    .line 175
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    iget-boolean p0, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt$RemoteLabOverlay$2$1;->$showScreen:Z

    .line 179
    .line 180
    if-eqz p0, :cond_e8

    .line 181
    .line 182
    if-nez v7, :cond_b8

    .line 183
    .line 184
    goto :goto_e8

    .line 185
    :cond_b8
    invoke-interface {v0}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    check-cast p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabState;

    .line 190
    .line 191
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabState;->getActive()Z

    .line 192
    .line 193
    .line 194
    move-result p0

    .line 195
    if-eqz p0, :cond_e3

    .line 196
    .line 197
    invoke-interface {v0}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    check-cast p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabState;

    .line 202
    .line 203
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabState;->phase:Lcom/xuannguyen/cmtoppo/lab/RemoteLabPhase;

    .line 204
    .line 205
    sget-object p1, Lcom/xuannguyen/cmtoppo/lab/RemoteLabPhase;->Connected:Lcom/xuannguyen/cmtoppo/lab/RemoteLabPhase;

    .line 206
    .line 207
    if-eq p0, p1, :cond_d1

    .line 208
    .line 209
    goto :goto_e3

    .line 210
    :cond_d1
    invoke-interface {v6}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object p0

    .line 214
    check-cast p0, Ljava/lang/Boolean;

    .line 215
    .line 216
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 217
    .line 218
    .line 219
    move-result p0

    .line 220
    if-eqz p0, :cond_e8

    .line 221
    .line 222
    check-cast v4, Lkotlin/jvm/functions/Function0;

    .line 223
    .line 224
    invoke-interface {v4}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    goto :goto_e8

    .line 228
    :cond_e3
    :goto_e3
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 229
    .line 230
    invoke-interface {v6, p0}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    .line 231
    .line 232
    .line 233
    :cond_e8
    :goto_e8
    return-object v3

    .line 234
    nop

    .line 235
    :pswitch_data_ea
    .packed-switch 0x0
        :pswitch_aa
        :pswitch_6b
    .end packed-switch
.end method
