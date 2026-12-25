###### Class com.xuannguyen.cmtoppo.ui.WorkflowUiKt$WorkflowContent$28$1 (com.xuannguyen.cmtoppo.ui.WorkflowUiKt$WorkflowContent$28$1)
.class public final Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic $needsStage2RebootCountdown:Z

.field public final synthetic $r8$classId:B

.field public final synthetic $stage2RebootWaitSeconds$delegate:Ljava/lang/Object;

.field public label:Z


# direct methods
.method public constructor <init>(Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;ZLkotlin/coroutines/Continuation;)V
    .registers 5

    .line 1
    const/4 v0, 0x2

    .line 2
    iput-byte v0, p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->$r8$classId:B

    .line 3
    .line 4
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->$stage2RebootWaitSeconds$delegate:Ljava/lang/Object;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->$needsStage2RebootCountdown:Z

    .line 7
    .line 8
    invoke-direct {p0, v0, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public synthetic constructor <init>(ZLandroidx/compose/runtime/ParcelableSnapshotMutableIntState;Lkotlin/coroutines/Continuation;B)V
    .registers 5

    .line 12
    iput-byte p4, p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->$r8$classId:B

    iput-boolean p1, p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->$needsStage2RebootCountdown:Z

    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->$stage2RebootWaitSeconds$delegate:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .registers 5

    .line 1
    iget-byte p1, p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->$r8$classId:B

    .line 2
    .line 3
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->$needsStage2RebootCountdown:Z

    .line 4
    .line 5
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->$stage2RebootWaitSeconds$delegate:Ljava/lang/Object;

    .line 6
    .line 7
    packed-switch p1, :pswitch_data_24

    .line 8
    .line 9
    .line 10
    new-instance p1, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;

    .line 11
    .line 12
    check-cast p0, Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;

    .line 13
    .line 14
    invoke-direct {p1, p0, v0, p2}, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;-><init>(Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;ZLkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-object p1

    .line 18
    :pswitch_11
    new-instance p1, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;

    .line 19
    .line 20
    check-cast p0, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;

    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;-><init>(ZLandroidx/compose/runtime/ParcelableSnapshotMutableIntState;Lkotlin/coroutines/Continuation;B)V

    .line 24
    .line 25
    .line 26
    return-object p1

    .line 27
    :pswitch_1a
    new-instance p1, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;

    .line 28
    .line 29
    check-cast p0, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;-><init>(ZLandroidx/compose/runtime/ParcelableSnapshotMutableIntState;Lkotlin/coroutines/Continuation;B)V

    .line 33
    .line 34
    .line 35
    return-object p1

    .line 36
    nop

    .line 37
    :pswitch_data_24
    .packed-switch 0x0
        :pswitch_1a
        :pswitch_11
    .end packed-switch
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 5

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->$r8$classId:B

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
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :pswitch_16
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;

    .line 28
    .line 29
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :pswitch_21
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;

    .line 39
    .line 40
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :pswitch_data_2c
    .packed-switch 0x0
        :pswitch_21
        :pswitch_16
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 13

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->$r8$classId:B

    .line 2
    .line 3
    const-wide/16 v1, 0x3e8

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    iget-boolean v4, p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->$needsStage2RebootCountdown:Z

    .line 7
    .line 8
    const-string v5, "call to \'resume\' before \'invoke\' with coroutine"

    .line 9
    .line 10
    sget-object v6, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 11
    .line 12
    const/4 v7, 0x1

    .line 13
    iget-object v8, p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->$stage2RebootWaitSeconds$delegate:Ljava/lang/Object;

    .line 14
    .line 15
    const/4 v9, 0x0

    .line 16
    packed-switch v0, :pswitch_data_f6

    .line 17
    .line 18
    .line 19
    check-cast v8, Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;

    .line 20
    .line 21
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 22
    .line 23
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->label:Z

    .line 24
    .line 25
    if-eqz v1, :cond_25

    .line 26
    .line 27
    if-ne v1, v7, :cond_20

    .line 28
    .line 29
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    goto :goto_7c

    .line 33
    :cond_20
    invoke-static {v5}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    move-object v6, v9

    .line 37
    goto :goto_7c

    .line 38
    :cond_25
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v8}, Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;->getValue$foundation()Landroidx/compose/ui/text/input/TextFieldValue;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iget-wide v1, p1, Landroidx/compose/ui/text/input/TextFieldValue;->selection:J

    .line 46
    .line 47
    invoke-static {v1, v2}, Landroidx/compose/ui/text/TextRange;->getCollapsed-impl(J)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-nez p1, :cond_67

    .line 52
    .line 53
    iget-object p1, v8, Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;->visualTransformation:Landroidx/compose/ui/text/input/VisualTransformation;

    .line 54
    .line 55
    instance-of p1, p1, Landroidx/compose/ui/text/input/PasswordVisualTransformation;

    .line 56
    .line 57
    if-nez p1, :cond_67

    .line 58
    .line 59
    invoke-virtual {v8}, Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;->getValue$foundation()Landroidx/compose/ui/text/input/TextFieldValue;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-static {p1}, Landroidx/compose/ui/unit/DpKt;->getSelectedText(Landroidx/compose/ui/text/input/TextFieldValue;)Landroidx/compose/ui/text/AnnotatedString;

    .line 64
    .line 65
    .line 66
    move-result-object v9

    .line 67
    if-nez v4, :cond_45

    .line 68
    .line 69
    goto :goto_67

    .line 70
    :cond_45
    invoke-virtual {v8}, Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;->getValue$foundation()Landroidx/compose/ui/text/input/TextFieldValue;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    iget-wide v1, p1, Landroidx/compose/ui/text/input/TextFieldValue;->selection:J

    .line 75
    .line 76
    invoke-static {v1, v2}, Landroidx/compose/ui/text/TextRange;->getMax-impl(J)I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    invoke-virtual {v8}, Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;->getValue$foundation()Landroidx/compose/ui/text/input/TextFieldValue;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    iget-object v1, v1, Landroidx/compose/ui/text/input/TextFieldValue;->annotatedString:Landroidx/compose/ui/text/AnnotatedString;

    .line 85
    .line 86
    invoke-static {p1, p1}, Landroidx/tracing/Trace;->TextRange(II)J

    .line 87
    .line 88
    .line 89
    move-result-wide v2

    .line 90
    invoke-static {v1, v2, v3}, Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;->createTextFieldValue-FDrldGo(Landroidx/compose/ui/text/AnnotatedString;J)Landroidx/compose/ui/text/input/TextFieldValue;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    iget-object v1, v8, Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;->onValueChange:Lkotlin/jvm/functions/Function1;

    .line 95
    .line 96
    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    sget-object p1, Landroidx/compose/foundation/text/HandleState;->None:Landroidx/compose/foundation/text/HandleState;

    .line 100
    .line 101
    invoke-virtual {v8, p1}, Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;->setHandleState(Landroidx/compose/foundation/text/HandleState;)V

    .line 102
    .line 103
    .line 104
    :cond_67
    :goto_67
    if-nez v9, :cond_6a

    .line 105
    .line 106
    goto :goto_7c

    .line 107
    :cond_6a
    iget-object p1, v8, Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;->clipboard:Landroidx/compose/ui/platform/Clipboard;

    .line 108
    .line 109
    if-eqz p1, :cond_7c

    .line 110
    .line 111
    invoke-static {v9}, Landroidx/compose/foundation/internal/ClipboardUtils;->toClipEntry(Landroidx/compose/ui/text/AnnotatedString;)Landroidx/compose/ui/platform/ClipEntry;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    iput-boolean v7, p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->label:Z

    .line 116
    .line 117
    check-cast p1, Landroidx/compose/ui/platform/AndroidClipboard;

    .line 118
    .line 119
    invoke-virtual {p1, v1}, Landroidx/compose/ui/platform/AndroidClipboard;->setClipEntry(Landroidx/compose/ui/platform/ClipEntry;)V

    .line 120
    .line 121
    .line 122
    if-ne v6, v0, :cond_7c

    .line 123
    .line 124
    move-object v6, v0

    .line 125
    :cond_7c
    :goto_7c
    return-object v6

    .line 126
    :pswitch_7d
    check-cast v8, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;

    .line 127
    .line 128
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 129
    .line 130
    iget-boolean v10, p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->label:Z

    .line 131
    .line 132
    if-eqz v10, :cond_90

    .line 133
    .line 134
    if-ne v10, v7, :cond_8b

    .line 135
    .line 136
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    goto :goto_af

    .line 140
    :cond_8b
    invoke-static {v5}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    move-object v6, v9

    .line 144
    goto :goto_ba

    .line 145
    :cond_90
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    if-nez v4, :cond_9b

    .line 149
    .line 150
    sget-object p0, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt;->VN_CARRIER_VOLTE_SMS_MAP:Ljava/util/Map;

    .line 151
    .line 152
    invoke-virtual {v8, v3}, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;->setIntValue(I)V

    .line 153
    .line 154
    .line 155
    goto :goto_ba

    .line 156
    :cond_9b
    :goto_9b
    sget-object p1, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt;->VN_CARRIER_VOLTE_SMS_MAP:Ljava/util/Map;

    .line 157
    .line 158
    invoke-virtual {v8}, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;->getIntValue()I

    .line 159
    .line 160
    .line 161
    move-result p1

    .line 162
    const/16 v3, 0xf

    .line 163
    .line 164
    if-ge p1, v3, :cond_ba

    .line 165
    .line 166
    iput-boolean v7, p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->label:Z

    .line 167
    .line 168
    invoke-static {v1, v2, p0}, Lkotlinx/coroutines/DelayKt;->delay(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    if-ne p1, v0, :cond_af

    .line 173
    .line 174
    move-object v6, v0

    .line 175
    goto :goto_ba

    .line 176
    :cond_af
    :goto_af
    sget-object p1, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt;->VN_CARRIER_VOLTE_SMS_MAP:Ljava/util/Map;

    .line 177
    .line 178
    invoke-virtual {v8}, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;->getIntValue()I

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    add-int/2addr p1, v7

    .line 183
    invoke-virtual {v8, p1}, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;->setIntValue(I)V

    .line 184
    .line 185
    .line 186
    goto :goto_9b

    .line 187
    :cond_ba
    :goto_ba
    return-object v6

    .line 188
    :pswitch_bb
    check-cast v8, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;

    .line 189
    .line 190
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 191
    .line 192
    iget-boolean v10, p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->label:Z

    .line 193
    .line 194
    if-eqz v10, :cond_ce

    .line 195
    .line 196
    if-ne v10, v7, :cond_c9

    .line 197
    .line 198
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    goto :goto_e6

    .line 202
    :cond_c9
    invoke-static {v5}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    move-object v6, v9

    .line 206
    goto :goto_f4

    .line 207
    :cond_ce
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    if-nez v4, :cond_d4

    .line 211
    .line 212
    goto :goto_f4

    .line 213
    :cond_d4
    :goto_d4
    sget-object p1, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt;->Tabular:Landroidx/compose/ui/text/TextStyle;

    .line 214
    .line 215
    invoke-virtual {v8}, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;->getIntValue()I

    .line 216
    .line 217
    .line 218
    move-result p1

    .line 219
    if-lez p1, :cond_f4

    .line 220
    .line 221
    iput-boolean v7, p0, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$WorkflowContent$28$1;->label:Z

    .line 222
    .line 223
    invoke-static {v1, v2, p0}, Lkotlinx/coroutines/DelayKt;->delay(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    if-ne p1, v0, :cond_e6

    .line 228
    .line 229
    move-object v6, v0

    .line 230
    goto :goto_f4

    .line 231
    :cond_e6
    :goto_e6
    sget-object p1, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt;->Tabular:Landroidx/compose/ui/text/TextStyle;

    .line 232
    .line 233
    invoke-virtual {v8}, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;->getIntValue()I

    .line 234
    .line 235
    .line 236
    move-result p1

    .line 237
    sub-int/2addr p1, v7

    .line 238
    if-gez p1, :cond_f0

    .line 239
    .line 240
    move p1, v3

    .line 241
    :cond_f0
    invoke-virtual {v8, p1}, Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;->setIntValue(I)V

    .line 242
    .line 243
    .line 244
    goto :goto_d4

    .line 245
    :cond_f4
    :goto_f4
    return-object v6

    .line 246
    nop

    .line 247
    :pswitch_data_f6
    .packed-switch 0x0
        :pswitch_bb
        :pswitch_7d
    .end packed-switch
.end method
