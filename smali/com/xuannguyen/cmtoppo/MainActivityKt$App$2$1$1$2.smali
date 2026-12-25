###### Class com.xuannguyen.cmtoppo.MainActivityKt$App$2$1$1$2 (com.xuannguyen.cmtoppo.MainActivityKt$App$2$1$1$2)
.class public final Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlinx/coroutines/flow/FlowCollector;


# instance fields
.field public $context:Ljava/lang/Object;

.field public $installConfirmation:Ljava/lang/Object;

.field public final synthetic $r8$classId:B

.field public $vm:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(B)V
    .registers 2

    .line 1
    iput-byte p1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;->$r8$classId:B

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .registers 16

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;->$r8$classId:B

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 5
    .line 6
    const/4 v3, 0x1

    .line 7
    const/high16 v4, -0x80000000

    .line 8
    .line 9
    const/4 v5, 0x0

    .line 10
    sget-object v6, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 11
    .line 12
    packed-switch v0, :pswitch_data_1b2

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;->$installConfirmation:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, Lkotlin/coroutines/CoroutineContext;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;->$context:Ljava/lang/Object;

    .line 20
    .line 21
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;->$vm:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;

    .line 24
    .line 25
    invoke-static {v0, p1, v1, p0, p2}, Lkotlinx/coroutines/flow/internal/ChannelFlowKt;->withContextUndispatched(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 30
    .line 31
    if-ne p0, p1, :cond_21

    .line 32
    .line 33
    move-object v6, p0

    .line 34
    :cond_21
    return-object v6

    .line 35
    :pswitch_22
    instance-of v0, p2, Lkotlinx/coroutines/flow/FlowKt__LimitKt$dropWhile$1$1$emit$1;

    .line 36
    .line 37
    if-eqz v0, :cond_33

    .line 38
    .line 39
    move-object v0, p2

    .line 40
    check-cast v0, Lkotlinx/coroutines/flow/FlowKt__LimitKt$dropWhile$1$1$emit$1;

    .line 41
    .line 42
    iget v1, v0, Lkotlinx/coroutines/flow/FlowKt__LimitKt$dropWhile$1$1$emit$1;->label:I

    .line 43
    .line 44
    and-int v7, v1, v4

    .line 45
    .line 46
    if-eqz v7, :cond_33

    .line 47
    .line 48
    sub-int/2addr v1, v4

    .line 49
    iput v1, v0, Lkotlinx/coroutines/flow/FlowKt__LimitKt$dropWhile$1$1$emit$1;->label:I

    .line 50
    .line 51
    goto :goto_38

    .line 52
    :cond_33
    new-instance v0, Lkotlinx/coroutines/flow/FlowKt__LimitKt$dropWhile$1$1$emit$1;

    .line 53
    .line 54
    invoke-direct {v0, p0, p2}, Lkotlinx/coroutines/flow/FlowKt__LimitKt$dropWhile$1$1$emit$1;-><init>(Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;Lkotlin/coroutines/Continuation;)V

    .line 55
    .line 56
    .line 57
    :goto_38
    iget-object p2, v0, Lkotlinx/coroutines/flow/FlowKt__LimitKt$dropWhile$1$1$emit$1;->result:Ljava/lang/Object;

    .line 58
    .line 59
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 60
    .line 61
    iget v4, v0, Lkotlinx/coroutines/flow/FlowKt__LimitKt$dropWhile$1$1$emit$1;->label:I

    .line 62
    .line 63
    const/4 v7, 0x3

    .line 64
    const/4 v8, 0x2

    .line 65
    if-eqz v4, :cond_59

    .line 66
    .line 67
    if-eq v4, v3, :cond_48

    .line 68
    .line 69
    if-eq v4, v8, :cond_51

    .line 70
    .line 71
    if-ne v4, v7, :cond_4d

    .line 72
    .line 73
    :cond_48
    invoke-static {p2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    :cond_4b
    move-object v5, v6

    .line 77
    goto :goto_a1

    .line 78
    :cond_4d
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    goto :goto_a1

    .line 82
    :cond_51
    iget-object p1, v0, Lkotlinx/coroutines/flow/FlowKt__LimitKt$dropWhile$1$1$emit$1;->L$1:Ljava/lang/Object;

    .line 83
    .line 84
    iget-object p0, v0, Lkotlinx/coroutines/flow/FlowKt__LimitKt$dropWhile$1$1$emit$1;->L$0:Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;

    .line 85
    .line 86
    invoke-static {p2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    goto :goto_82

    .line 90
    :cond_59
    invoke-static {p2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    iget-object p2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;->$installConfirmation:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast p2, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 96
    .line 97
    iget-boolean p2, p2, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 98
    .line 99
    if-eqz p2, :cond_71

    .line 100
    .line 101
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;->$context:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast p0, Lkotlinx/coroutines/flow/FlowCollector;

    .line 104
    .line 105
    iput v3, v0, Lkotlinx/coroutines/flow/FlowKt__LimitKt$dropWhile$1$1$emit$1;->label:I

    .line 106
    .line 107
    invoke-interface {p0, p1, v0}, Lkotlinx/coroutines/flow/FlowCollector;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    if-ne p0, v1, :cond_4b

    .line 112
    .line 113
    goto :goto_a0

    .line 114
    :cond_71
    iget-object p2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;->$vm:Ljava/lang/Object;

    .line 115
    .line 116
    check-cast p2, Landroidx/compose/runtime/Recomposer$join$2;

    .line 117
    .line 118
    iput-object p0, v0, Lkotlinx/coroutines/flow/FlowKt__LimitKt$dropWhile$1$1$emit$1;->L$0:Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;

    .line 119
    .line 120
    iput-object p1, v0, Lkotlinx/coroutines/flow/FlowKt__LimitKt$dropWhile$1$1$emit$1;->L$1:Ljava/lang/Object;

    .line 121
    .line 122
    iput v8, v0, Lkotlinx/coroutines/flow/FlowKt__LimitKt$dropWhile$1$1$emit$1;->label:I

    .line 123
    .line 124
    invoke-virtual {p2, p1, v0}, Landroidx/compose/runtime/Recomposer$join$2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    if-ne p2, v1, :cond_82

    .line 129
    .line 130
    goto :goto_a0

    .line 131
    :cond_82
    :goto_82
    check-cast p2, Ljava/lang/Boolean;

    .line 132
    .line 133
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 134
    .line 135
    .line 136
    move-result p2

    .line 137
    if-nez p2, :cond_4b

    .line 138
    .line 139
    iget-object p2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;->$installConfirmation:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast p2, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 142
    .line 143
    iput-boolean v3, p2, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 144
    .line 145
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;->$context:Ljava/lang/Object;

    .line 146
    .line 147
    check-cast p0, Lkotlinx/coroutines/flow/FlowCollector;

    .line 148
    .line 149
    iput-object v5, v0, Lkotlinx/coroutines/flow/FlowKt__LimitKt$dropWhile$1$1$emit$1;->L$0:Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;

    .line 150
    .line 151
    iput-object v5, v0, Lkotlinx/coroutines/flow/FlowKt__LimitKt$dropWhile$1$1$emit$1;->L$1:Ljava/lang/Object;

    .line 152
    .line 153
    iput v7, v0, Lkotlinx/coroutines/flow/FlowKt__LimitKt$dropWhile$1$1$emit$1;->label:I

    .line 154
    .line 155
    invoke-interface {p0, p1, v0}, Lkotlinx/coroutines/flow/FlowCollector;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    if-ne p0, v1, :cond_4b

    .line 160
    .line 161
    :goto_a0
    move-object v5, v1

    .line 162
    :goto_a1
    return-object v5

    .line 163
    :pswitch_a2
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;->$installConfirmation:Ljava/lang/Object;

    .line 164
    .line 165
    check-cast v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 166
    .line 167
    instance-of v1, p2, Landroidx/compose/material3/internal/AnchoredDraggableKt$restartable$2$1$emit$1;

    .line 168
    .line 169
    if-eqz v1, :cond_b7

    .line 170
    .line 171
    move-object v1, p2

    .line 172
    check-cast v1, Landroidx/compose/material3/internal/AnchoredDraggableKt$restartable$2$1$emit$1;

    .line 173
    .line 174
    iget v7, v1, Landroidx/compose/material3/internal/AnchoredDraggableKt$restartable$2$1$emit$1;->label:I

    .line 175
    .line 176
    and-int v8, v7, v4

    .line 177
    .line 178
    if-eqz v8, :cond_b7

    .line 179
    .line 180
    sub-int/2addr v7, v4

    .line 181
    iput v7, v1, Landroidx/compose/material3/internal/AnchoredDraggableKt$restartable$2$1$emit$1;->label:I

    .line 182
    .line 183
    goto :goto_bc

    .line 184
    :cond_b7
    new-instance v1, Landroidx/compose/material3/internal/AnchoredDraggableKt$restartable$2$1$emit$1;

    .line 185
    .line 186
    invoke-direct {v1, p0, p2}, Landroidx/compose/material3/internal/AnchoredDraggableKt$restartable$2$1$emit$1;-><init>(Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;Lkotlin/coroutines/Continuation;)V

    .line 187
    .line 188
    .line 189
    :goto_bc
    iget-object p2, v1, Landroidx/compose/material3/internal/AnchoredDraggableKt$restartable$2$1$emit$1;->result:Ljava/lang/Object;

    .line 190
    .line 191
    sget-object v4, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 192
    .line 193
    iget v7, v1, Landroidx/compose/material3/internal/AnchoredDraggableKt$restartable$2$1$emit$1;->label:I

    .line 194
    .line 195
    if-eqz v7, :cond_d0

    .line 196
    .line 197
    if-ne v7, v3, :cond_cc

    .line 198
    .line 199
    iget-object p1, v1, Landroidx/compose/material3/internal/AnchoredDraggableKt$restartable$2$1$emit$1;->L$0:Ljava/lang/Object;

    .line 200
    .line 201
    invoke-static {p2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    goto :goto_ed

    .line 205
    :cond_cc
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    goto :goto_109

    .line 209
    :cond_d0
    invoke-static {p2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    iget-object p2, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 213
    .line 214
    check-cast p2, Lkotlinx/coroutines/Job;

    .line 215
    .line 216
    if-eqz p2, :cond_ed

    .line 217
    .line 218
    new-instance v2, Landroidx/compose/material3/internal/AnchoredDragFinishedSignal;

    .line 219
    .line 220
    invoke-direct {v2}, Landroidx/compose/material3/internal/AnchoredDragFinishedSignal;-><init>()V

    .line 221
    .line 222
    .line 223
    invoke-interface {p2, v2}, Lkotlinx/coroutines/Job;->cancel(Ljava/util/concurrent/CancellationException;)V

    .line 224
    .line 225
    .line 226
    iput-object p1, v1, Landroidx/compose/material3/internal/AnchoredDraggableKt$restartable$2$1$emit$1;->L$0:Ljava/lang/Object;

    .line 227
    .line 228
    iput v3, v1, Landroidx/compose/material3/internal/AnchoredDraggableKt$restartable$2$1$emit$1;->label:I

    .line 229
    .line 230
    invoke-interface {p2, v1}, Lkotlinx/coroutines/Job;->join(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object p2

    .line 234
    if-ne p2, v4, :cond_ed

    .line 235
    .line 236
    move-object v5, v4

    .line 237
    goto :goto_109

    .line 238
    :cond_ed
    :goto_ed
    move-object v9, p1

    .line 239
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;->$context:Ljava/lang/Object;

    .line 240
    .line 241
    move-object v10, p1

    .line 242
    check-cast v10, Lkotlinx/coroutines/CoroutineScope;

    .line 243
    .line 244
    sget-object p1, Lkotlinx/coroutines/CoroutineStart;->DEFAULT:Lkotlinx/coroutines/CoroutineStart;

    .line 245
    .line 246
    new-instance v7, Lcom/xuannguyen/cmtoppo/MainViewModel$checkWorker$1;

    .line 247
    .line 248
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;->$vm:Ljava/lang/Object;

    .line 249
    .line 250
    move-object v8, p0

    .line 251
    check-cast v8, Lkotlin/jvm/functions/Function2;

    .line 252
    .line 253
    const/16 v12, 0xd

    .line 254
    .line 255
    const/4 v11, 0x0

    .line 256
    invoke-direct/range {v7 .. v12}, Lcom/xuannguyen/cmtoppo/MainViewModel$checkWorker$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 257
    .line 258
    .line 259
    invoke-static {v10, v11, v7, v3}, Lkotlinx/coroutines/DelayKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;I)Lkotlinx/coroutines/StandaloneCoroutine;

    .line 260
    .line 261
    .line 262
    move-result-object p0

    .line 263
    iput-object p0, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 264
    .line 265
    move-object v5, v6

    .line 266
    :goto_109
    return-object v5

    .line 267
    :pswitch_10a
    check-cast p1, Ljava/lang/Boolean;

    .line 268
    .line 269
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 270
    .line 271
    .line 272
    move-result p1

    .line 273
    iget-object p2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;->$context:Ljava/lang/Object;

    .line 274
    .line 275
    check-cast p2, Landroidx/compose/animation/core/Transition;

    .line 276
    .line 277
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;->$installConfirmation:Ljava/lang/Object;

    .line 278
    .line 279
    check-cast v0, Landroidx/compose/runtime/ProduceStateScopeImpl;

    .line 280
    .line 281
    if-eqz p1, :cond_138

    .line 282
    .line 283
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;->$vm:Ljava/lang/Object;

    .line 284
    .line 285
    check-cast p0, Landroidx/compose/runtime/MutableState;

    .line 286
    .line 287
    invoke-interface {p0}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object p0

    .line 291
    check-cast p0, Lkotlin/jvm/functions/Function2;

    .line 292
    .line 293
    invoke-virtual {p2}, Landroidx/compose/animation/core/Transition;->getCurrentState()Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object p1

    .line 297
    iget-object p2, p2, Landroidx/compose/animation/core/Transition;->targetState$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 298
    .line 299
    invoke-virtual {p2}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->getValue()Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object p2

    .line 303
    invoke-interface {p0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object p0

    .line 307
    check-cast p0, Ljava/lang/Boolean;

    .line 308
    .line 309
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 310
    .line 311
    .line 312
    move-result v1

    .line 313
    :cond_138
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 314
    .line 315
    .line 316
    move-result-object p0

    .line 317
    invoke-virtual {v0, p0}, Landroidx/compose/runtime/ProduceStateScopeImpl;->setValue(Ljava/lang/Object;)V

    .line 318
    .line 319
    .line 320
    return-object v6

    .line 321
    :pswitch_140
    check-cast p1, Landroid/content/Intent;

    .line 322
    .line 323
    if-eqz p1, :cond_1b1

    .line 324
    .line 325
    sget-object p2, Lcom/xuannguyen/cmtoppo/service/ApkInstaller;->confirmation$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 326
    .line 327
    invoke-virtual {p2}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->getValue()Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    check-cast v0, Landroid/content/Intent;

    .line 332
    .line 333
    invoke-virtual {p2, v5}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V

    .line 334
    .line 335
    .line 336
    iget-object p2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;->$installConfirmation:Ljava/lang/Object;

    .line 337
    .line 338
    check-cast p2, Landroidx/activity/compose/ManagedActivityResultLauncher;

    .line 339
    .line 340
    :try_start_153
    invoke-virtual {p2, p1}, Landroidx/activity/compose/ManagedActivityResultLauncher;->launch(Ljava/lang/Object;)V
    :try_end_156
    .catchall {:try_start_153 .. :try_end_156} :catchall_158

    .line 341
    .line 342
    .line 343
    move-object p1, v6

    .line 344
    goto :goto_15e

    .line 345
    :catchall_158
    move-exception v0

    .line 346
    move-object p1, v0

    .line 347
    invoke-static {p1}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 348
    .line 349
    .line 350
    move-result-object p1

    .line 351
    :goto_15e
    iget-object p2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;->$context:Ljava/lang/Object;

    .line 352
    .line 353
    check-cast p2, Landroid/content/Context;

    .line 354
    .line 355
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1$1$2;->$vm:Ljava/lang/Object;

    .line 356
    .line 357
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 358
    .line 359
    invoke-static {p1}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 360
    .line 361
    .line 362
    move-result-object p1

    .line 363
    if-eqz p1, :cond_1b1

    .line 364
    .line 365
    invoke-static {p2}, Lcom/xuannguyen/cmtoppo/service/ApkInstaller;->mySessionsSafe(Landroid/content/Context;)Ljava/util/List;

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 370
    .line 371
    .line 372
    move-result-object v2

    .line 373
    :goto_174
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 374
    .line 375
    .line 376
    move-result v0

    .line 377
    if-eqz v0, :cond_195

    .line 378
    .line 379
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    move-result-object v0

    .line 383
    check-cast v0, Landroid/content/pm/PackageInstaller$SessionInfo;

    .line 384
    .line 385
    :try_start_180
    invoke-virtual {p2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 386
    .line 387
    .line 388
    move-result-object v3

    .line 389
    invoke-virtual {v3}, Landroid/content/pm/PackageManager;->getPackageInstaller()Landroid/content/pm/PackageInstaller;

    .line 390
    .line 391
    .line 392
    move-result-object v3

    .line 393
    invoke-virtual {v0}, Landroid/content/pm/PackageInstaller$SessionInfo;->getSessionId()I

    .line 394
    .line 395
    .line 396
    move-result v0

    .line 397
    invoke-virtual {v3, v0}, Landroid/content/pm/PackageInstaller;->abandonSession(I)V
    :try_end_18f
    .catchall {:try_start_180 .. :try_end_18f} :catchall_190

    .line 398
    .line 399
    .line 400
    goto :goto_174

    .line 401
    :catchall_190
    move-exception v0

    .line 402
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 403
    .line 404
    .line 405
    goto :goto_174

    .line 406
    :cond_195
    invoke-static {p2}, Lcom/xuannguyen/cmtoppo/service/ApkInstaller;->refresh(Landroid/content/Context;)V

    .line 407
    .line 408
    .line 409
    const p2, 0x7f0b0a4a

    .line 410
    .line 411
    .line 412
    new-array v0, v1, [Ljava/lang/Object;

    .line 413
    .line 414
    invoke-static {p2, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 415
    .line 416
    .line 417
    move-result-object v7

    .line 418
    invoke-static {p1}, Lkotlin/TuplesKt;->stackTraceToString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v10

    .line 422
    const/4 v11, 0x0

    .line 423
    const/16 v12, 0xb

    .line 424
    .line 425
    const/4 v8, 0x0

    .line 426
    const/4 v9, 0x0

    .line 427
    invoke-static/range {v7 .. v12}, Lcom/xuannguyen/cmtoppo/UiText;->copy$default(Lcom/xuannguyen/cmtoppo/UiText;ILjava/util/List;Ljava/lang/String;Ljava/util/Map;I)Lcom/xuannguyen/cmtoppo/UiText;

    .line 428
    .line 429
    .line 430
    move-result-object p1

    .line 431
    invoke-virtual {p0, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->externalError(Lcom/xuannguyen/cmtoppo/UiText;)V

    .line 432
    .line 433
    .line 434
    :cond_1b1
    return-object v6

    .line 435
    :pswitch_data_1b2
    .packed-switch 0x0
        :pswitch_140
        :pswitch_10a
        :pswitch_a2
        :pswitch_22
    .end packed-switch
.end method
