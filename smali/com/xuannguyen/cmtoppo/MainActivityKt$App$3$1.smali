###### Class com.xuannguyen.cmtoppo.MainActivityKt$App$3$1 (com.xuannguyen.cmtoppo.MainActivityKt$App$3$1)
.class public final Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public $lifecycle:Ljava/lang/Object;

.field public final synthetic $r8$classId:B

.field public $vm:Ljava/lang/Object;

.field public label:Z


# direct methods
.method public synthetic constructor <init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V
    .registers 5

    .line 1
    iput-byte p4, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$r8$classId:B

    .line 2
    .line 3
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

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

.method public constructor <init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/coroutines/Continuation;)V
    .registers 4

    const/16 v0, 0x16

    iput-byte v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$r8$classId:B

    .line 12
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V
    .registers 5

    .line 13
    iput-byte p4, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$r8$classId:B

    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V
    .registers 4

    .line 14
    iput-byte p3, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$r8$classId:B

    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .registers 5

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$r8$classId:B

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_1ca

    .line 4
    .line 5
    .line 6
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Lcom/xuannguyen/cmtoppo/service/DebugSessionHandle;

    .line 15
    .line 16
    const/16 v1, 0x1d

    .line 17
    .line 18
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 19
    .line 20
    .line 21
    return-object p1

    .line 22
    :pswitch_15
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 23
    .line 24
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 27
    .line 28
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchInput;

    .line 31
    .line 32
    const/16 v1, 0x1c

    .line 33
    .line 34
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 35
    .line 36
    .line 37
    return-object p1

    .line 38
    :pswitch_25
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 39
    .line 40
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v0, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 43
    .line 44
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$OtaRestoreScope;

    .line 47
    .line 48
    const/16 v1, 0x1b

    .line 49
    .line 50
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 51
    .line 52
    .line 53
    return-object p1

    .line 54
    :pswitch_35
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 55
    .line 56
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v0, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 59
    .line 60
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast p0, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 63
    .line 64
    const/16 v1, 0x1a

    .line 65
    .line 66
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 67
    .line 68
    .line 69
    return-object p1

    .line 70
    :pswitch_45
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 71
    .line 72
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v0, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 75
    .line 76
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast p0, Lcom/xuannguyen/cmtoppo/service/SupportTicket;

    .line 79
    .line 80
    const/16 v1, 0x19

    .line 81
    .line 82
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 83
    .line 84
    .line 85
    return-object p1

    .line 86
    :pswitch_55
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 87
    .line 88
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 91
    .line 92
    const/16 v0, 0x18

    .line 93
    .line 94
    invoke-direct {p1, p0, p2, v0}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 95
    .line 96
    .line 97
    return-object p1

    .line 98
    :pswitch_61
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 99
    .line 100
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v0, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 103
    .line 104
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/JobObligation;

    .line 107
    .line 108
    const/16 v1, 0x17

    .line 109
    .line 110
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 111
    .line 112
    .line 113
    return-object p1

    .line 114
    :pswitch_71
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 115
    .line 116
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 119
    .line 120
    invoke-direct {p1, p0, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/coroutines/Continuation;)V

    .line 121
    .line 122
    .line 123
    return-object p1

    .line 124
    :pswitch_7b
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 125
    .line 126
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast p0, Lkotlin/jvm/functions/Function2;

    .line 129
    .line 130
    const/16 v1, 0x15

    .line 131
    .line 132
    invoke-direct {v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 133
    .line 134
    .line 135
    iput-object p1, v0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 136
    .line 137
    return-object v0

    .line 138
    :pswitch_89
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 139
    .line 140
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 141
    .line 142
    check-cast p0, Landroidx/compose/ui/window/PopupLayout;

    .line 143
    .line 144
    const/16 v1, 0x14

    .line 145
    .line 146
    invoke-direct {v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 147
    .line 148
    .line 149
    iput-object p1, v0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 150
    .line 151
    return-object v0

    .line 152
    :pswitch_97
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 153
    .line 154
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 155
    .line 156
    check-cast v0, Landroidx/compose/ui/scrollcapture/ComposeScrollCaptureCallback;

    .line 157
    .line 158
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 159
    .line 160
    check-cast p0, Ljava/lang/Runnable;

    .line 161
    .line 162
    const/16 v1, 0x13

    .line 163
    .line 164
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 165
    .line 166
    .line 167
    return-object p1

    .line 168
    :pswitch_a7
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 169
    .line 170
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 171
    .line 172
    check-cast v0, Lkotlinx/coroutines/flow/StateFlow;

    .line 173
    .line 174
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 175
    .line 176
    check-cast p0, Landroidx/compose/ui/platform/MotionDurationScaleImpl;

    .line 177
    .line 178
    const/16 v1, 0x12

    .line 179
    .line 180
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 181
    .line 182
    .line 183
    return-object p1

    .line 184
    :pswitch_b7
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 185
    .line 186
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 187
    .line 188
    check-cast v0, Landroidx/compose/runtime/Recomposer;

    .line 189
    .line 190
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 191
    .line 192
    check-cast p0, Landroid/view/View;

    .line 193
    .line 194
    const/16 v1, 0x11

    .line 195
    .line 196
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 197
    .line 198
    .line 199
    return-object p1

    .line 200
    :pswitch_c7
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 201
    .line 202
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 203
    .line 204
    check-cast p0, Landroidx/compose/ui/platform/AndroidPlatformTextInputSession;

    .line 205
    .line 206
    const/16 v1, 0x10

    .line 207
    .line 208
    invoke-direct {v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 209
    .line 210
    .line 211
    iput-object p1, v0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 212
    .line 213
    return-object v0

    .line 214
    :pswitch_d5
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 215
    .line 216
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 217
    .line 218
    check-cast v0, Lkotlinx/coroutines/flow/Flow;

    .line 219
    .line 220
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 221
    .line 222
    check-cast p0, Landroidx/compose/runtime/ProduceStateScopeImpl;

    .line 223
    .line 224
    const/16 v1, 0xf

    .line 225
    .line 226
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 227
    .line 228
    .line 229
    return-object p1

    .line 230
    :pswitch_e5
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 231
    .line 232
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 233
    .line 234
    check-cast v0, Landroidx/compose/ui/focus/FocusStateImpl;

    .line 235
    .line 236
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 237
    .line 238
    check-cast p0, Landroidx/compose/material3/TooltipStateImpl;

    .line 239
    .line 240
    const/16 v1, 0xe

    .line 241
    .line 242
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 243
    .line 244
    .line 245
    return-object p1

    .line 246
    :pswitch_f5
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 247
    .line 248
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 249
    .line 250
    check-cast v0, Landroidx/compose/foundation/interaction/MutableInteractionSourceImpl;

    .line 251
    .line 252
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 253
    .line 254
    check-cast p0, Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 255
    .line 256
    const/16 v1, 0xd

    .line 257
    .line 258
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 259
    .line 260
    .line 261
    return-object p1

    .line 262
    :pswitch_105
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 263
    .line 264
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 265
    .line 266
    check-cast v0, Lokhttp3/Cache$RealCacheRequest;

    .line 267
    .line 268
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 269
    .line 270
    check-cast p0, Landroidx/compose/animation/core/AnimationSpec;

    .line 271
    .line 272
    const/16 v1, 0xc

    .line 273
    .line 274
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 275
    .line 276
    .line 277
    return-object p1

    .line 278
    :pswitch_115
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 279
    .line 280
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 281
    .line 282
    check-cast p0, Landroidx/compose/material/ripple/AndroidRippleNode;

    .line 283
    .line 284
    const/16 v1, 0xb

    .line 285
    .line 286
    invoke-direct {v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 287
    .line 288
    .line 289
    iput-object p1, v0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 290
    .line 291
    return-object v0

    .line 292
    :pswitch_123
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 293
    .line 294
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 295
    .line 296
    check-cast v0, Landroidx/compose/ui/platform/Clipboard;

    .line 297
    .line 298
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 299
    .line 300
    check-cast p0, Landroidx/compose/ui/text/AnnotatedString;

    .line 301
    .line 302
    const/16 v1, 0xa

    .line 303
    .line 304
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 305
    .line 306
    .line 307
    return-object p1

    .line 308
    :pswitch_133
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 309
    .line 310
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 311
    .line 312
    check-cast v0, Landroid/view/textclassifier/TextClassifier;

    .line 313
    .line 314
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 315
    .line 316
    check-cast p0, Lkotlin/jvm/functions/Function2;

    .line 317
    .line 318
    const/16 v1, 0x9

    .line 319
    .line 320
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 321
    .line 322
    .line 323
    return-object p1

    .line 324
    :pswitch_143
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 325
    .line 326
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 327
    .line 328
    check-cast v0, Landroidx/compose/foundation/text/input/internal/LegacyAdaptingPlatformTextInputModifierNode;

    .line 329
    .line 330
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 331
    .line 332
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1;

    .line 333
    .line 334
    const/16 v1, 0x8

    .line 335
    .line 336
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 337
    .line 338
    .line 339
    return-object p1

    .line 340
    :pswitch_153
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 341
    .line 342
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 343
    .line 344
    check-cast v0, Landroidx/compose/ui/input/pointer/PointerInputScope;

    .line 345
    .line 346
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 347
    .line 348
    check-cast p0, Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;

    .line 349
    .line 350
    const/4 v1, 0x7

    .line 351
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 352
    .line 353
    .line 354
    return-object p1

    .line 355
    :pswitch_162
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 356
    .line 357
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 358
    .line 359
    check-cast v0, Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;

    .line 360
    .line 361
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 362
    .line 363
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda2;

    .line 364
    .line 365
    const/4 v1, 0x6

    .line 366
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 367
    .line 368
    .line 369
    return-object p1

    .line 370
    :pswitch_171
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 371
    .line 372
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 373
    .line 374
    check-cast v0, Landroidx/compose/foundation/gestures/DragEvent$DragStopped;

    .line 375
    .line 376
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 377
    .line 378
    check-cast p0, Landroidx/compose/foundation/gestures/ScrollableNode;

    .line 379
    .line 380
    const/4 v1, 0x5

    .line 381
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 382
    .line 383
    .line 384
    return-object p1

    .line 385
    :pswitch_180
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 386
    .line 387
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 388
    .line 389
    check-cast v0, Landroidx/compose/foundation/gestures/ScrollingLogic;

    .line 390
    .line 391
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 392
    .line 393
    check-cast p0, Lkotlin/jvm/functions/Function2;

    .line 394
    .line 395
    const/4 v1, 0x4

    .line 396
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 397
    .line 398
    .line 399
    return-object p1

    .line 400
    :pswitch_18f
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 401
    .line 402
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 403
    .line 404
    check-cast p0, Lkotlinx/coroutines/channels/BufferedChannel;

    .line 405
    .line 406
    const/4 v1, 0x3

    .line 407
    invoke-direct {v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 408
    .line 409
    .line 410
    iput-object p1, v0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 411
    .line 412
    return-object v0

    .line 413
    :pswitch_19c
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 414
    .line 415
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 416
    .line 417
    check-cast v0, Landroidx/compose/foundation/interaction/MutableInteractionSourceImpl;

    .line 418
    .line 419
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 420
    .line 421
    check-cast p0, Landroidx/compose/foundation/interaction/HoverInteraction$Exit;

    .line 422
    .line 423
    const/4 v1, 0x2

    .line 424
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 425
    .line 426
    .line 427
    return-object p1

    .line 428
    :pswitch_1ab
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 429
    .line 430
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 431
    .line 432
    check-cast v0, Landroidx/compose/foundation/interaction/MutableInteractionSourceImpl;

    .line 433
    .line 434
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 435
    .line 436
    check-cast p0, Landroidx/compose/foundation/interaction/HoverInteraction$Enter;

    .line 437
    .line 438
    const/4 v1, 0x1

    .line 439
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 440
    .line 441
    .line 442
    return-object p1

    .line 443
    :pswitch_1ba
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 444
    .line 445
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 446
    .line 447
    check-cast v0, Landroidx/lifecycle/Lifecycle;

    .line 448
    .line 449
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 450
    .line 451
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 452
    .line 453
    const/4 v1, 0x0

    .line 454
    invoke-direct {p1, v0, p0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 455
    .line 456
    .line 457
    return-object p1

    .line 458
    nop

    .line 459
    :pswitch_data_1ca
    .packed-switch 0x0
        :pswitch_1ba
        :pswitch_1ab
        :pswitch_19c
        :pswitch_18f
        :pswitch_180
        :pswitch_171
        :pswitch_162
        :pswitch_153
        :pswitch_143
        :pswitch_133
        :pswitch_123
        :pswitch_115
        :pswitch_105
        :pswitch_f5
        :pswitch_e5
        :pswitch_d5
        :pswitch_c7
        :pswitch_b7
        :pswitch_a7
        :pswitch_97
        :pswitch_89
        :pswitch_7b
        :pswitch_71
        :pswitch_61
        :pswitch_55
        :pswitch_45
        :pswitch_35
        :pswitch_25
        :pswitch_15
    .end packed-switch
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 5

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$r8$classId:B

    .line 2
    .line 3
    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_1cc

    .line 6
    .line 7
    .line 8
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 9
    .line 10
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :pswitch_16
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 24
    .line 25
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 26
    .line 27
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 32
    .line 33
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 47
    .line 48
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 62
    .line 63
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 77
    .line 78
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 92
    .line 93
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    return-object p0

    .line 98
    :pswitch_61
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 99
    .line 100
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 101
    .line 102
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 107
    .line 108
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    return-object p0

    .line 113
    :pswitch_70
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 114
    .line 115
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 116
    .line 117
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 122
    .line 123
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    return-object p0

    .line 128
    :pswitch_7f
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 129
    .line 130
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 131
    .line 132
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 137
    .line 138
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    return-object p0

    .line 143
    :pswitch_8e
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 144
    .line 145
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 146
    .line 147
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 152
    .line 153
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    return-object p0

    .line 158
    :pswitch_9d
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 159
    .line 160
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 161
    .line 162
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 167
    .line 168
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    return-object p0

    .line 173
    :pswitch_ac
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 174
    .line 175
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 176
    .line 177
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 182
    .line 183
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    sget-object p0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 187
    .line 188
    return-object p0

    .line 189
    :pswitch_bc
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 190
    .line 191
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 192
    .line 193
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 198
    .line 199
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    return-object p0

    .line 204
    :pswitch_cb
    check-cast p1, Landroidx/compose/ui/platform/InputMethodSession;

    .line 205
    .line 206
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 207
    .line 208
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 213
    .line 214
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    sget-object p0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 218
    .line 219
    return-object p0

    .line 220
    :pswitch_db
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 221
    .line 222
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 223
    .line 224
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 225
    .line 226
    .line 227
    move-result-object p0

    .line 228
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 229
    .line 230
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object p0

    .line 234
    return-object p0

    .line 235
    :pswitch_ea
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 236
    .line 237
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 238
    .line 239
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 240
    .line 241
    .line 242
    move-result-object p0

    .line 243
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 244
    .line 245
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object p0

    .line 249
    return-object p0

    .line 250
    :pswitch_f9
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 251
    .line 252
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 253
    .line 254
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 255
    .line 256
    .line 257
    move-result-object p0

    .line 258
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 259
    .line 260
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object p0

    .line 264
    return-object p0

    .line 265
    :pswitch_108
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 266
    .line 267
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 268
    .line 269
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 270
    .line 271
    .line 272
    move-result-object p0

    .line 273
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 274
    .line 275
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object p0

    .line 279
    return-object p0

    .line 280
    :pswitch_117
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 281
    .line 282
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 283
    .line 284
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 285
    .line 286
    .line 287
    move-result-object p0

    .line 288
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 289
    .line 290
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object p0

    .line 294
    return-object p0

    .line 295
    :pswitch_126
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 296
    .line 297
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 298
    .line 299
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 300
    .line 301
    .line 302
    move-result-object p0

    .line 303
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 304
    .line 305
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object p0

    .line 309
    return-object p0

    .line 310
    :pswitch_135
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 311
    .line 312
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 313
    .line 314
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 315
    .line 316
    .line 317
    move-result-object p0

    .line 318
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 319
    .line 320
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object p0

    .line 324
    return-object p0

    .line 325
    :pswitch_144
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 326
    .line 327
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 328
    .line 329
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 330
    .line 331
    .line 332
    move-result-object p0

    .line 333
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 334
    .line 335
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    sget-object p0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 339
    .line 340
    return-object p0

    .line 341
    :pswitch_154
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 342
    .line 343
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 344
    .line 345
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 346
    .line 347
    .line 348
    move-result-object p0

    .line 349
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 350
    .line 351
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object p0

    .line 355
    return-object p0

    .line 356
    :pswitch_163
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 357
    .line 358
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 359
    .line 360
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 361
    .line 362
    .line 363
    move-result-object p0

    .line 364
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 365
    .line 366
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    move-result-object p0

    .line 370
    return-object p0

    .line 371
    :pswitch_172
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 372
    .line 373
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 374
    .line 375
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 376
    .line 377
    .line 378
    move-result-object p0

    .line 379
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 380
    .line 381
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object p0

    .line 385
    return-object p0

    .line 386
    :pswitch_181
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 387
    .line 388
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 389
    .line 390
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 391
    .line 392
    .line 393
    move-result-object p0

    .line 394
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 395
    .line 396
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 397
    .line 398
    .line 399
    move-result-object p0

    .line 400
    return-object p0

    .line 401
    :pswitch_190
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 402
    .line 403
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 404
    .line 405
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 406
    .line 407
    .line 408
    move-result-object p0

    .line 409
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 410
    .line 411
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 412
    .line 413
    .line 414
    move-result-object p0

    .line 415
    return-object p0

    .line 416
    :pswitch_19f
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 417
    .line 418
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 419
    .line 420
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 421
    .line 422
    .line 423
    move-result-object p0

    .line 424
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 425
    .line 426
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 427
    .line 428
    .line 429
    move-result-object p0

    .line 430
    return-object p0

    .line 431
    :pswitch_1ae
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 432
    .line 433
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 434
    .line 435
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 436
    .line 437
    .line 438
    move-result-object p0

    .line 439
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 440
    .line 441
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    move-result-object p0

    .line 445
    return-object p0

    .line 446
    :pswitch_1bd
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 447
    .line 448
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 449
    .line 450
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 451
    .line 452
    .line 453
    move-result-object p0

    .line 454
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;

    .line 455
    .line 456
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 457
    .line 458
    .line 459
    move-result-object p0

    .line 460
    return-object p0

    .line 461
    :pswitch_data_1cc
    .packed-switch 0x0
        :pswitch_1bd
        :pswitch_1ae
        :pswitch_19f
        :pswitch_190
        :pswitch_181
        :pswitch_172
        :pswitch_163
        :pswitch_154
        :pswitch_144
        :pswitch_135
        :pswitch_126
        :pswitch_117
        :pswitch_108
        :pswitch_f9
        :pswitch_ea
        :pswitch_db
        :pswitch_cb
        :pswitch_bc
        :pswitch_ac
        :pswitch_9d
        :pswitch_8e
        :pswitch_7f
        :pswitch_70
        :pswitch_61
        :pswitch_52
        :pswitch_43
        :pswitch_34
        :pswitch_25
        :pswitch_16
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 14

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$r8$classId:B

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x2

    .line 6
    const/4 v5, 0x0

    .line 7
    sget-object v6, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 8
    .line 9
    const-string v7, "call to \'resume\' before \'invoke\' with coroutine"

    .line 10
    .line 11
    const/4 v8, 0x1

    .line 12
    const/4 v9, 0x0

    .line 13
    packed-switch v0, :pswitch_data_7fe

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Lcom/xuannguyen/cmtoppo/service/DebugSessionHandle;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v1, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 23
    .line 24
    sget-object v2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 25
    .line 26
    iget-boolean v3, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 27
    .line 28
    if-eqz v3, :cond_2b

    .line 29
    .line 30
    if-ne v3, v8, :cond_26

    .line 31
    .line 32
    :try_start_1f
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_22
    .catchall {:try_start_1f .. :try_end_22} :catchall_24

    .line 33
    .line 34
    .line 35
    move-object v3, p1

    .line 36
    goto :goto_41

    .line 37
    :catchall_24
    move-exception v0

    .line 38
    goto :goto_5d

    .line 39
    :cond_26
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    move-object v6, v9

    .line 43
    goto :goto_5c

    .line 44
    :cond_2b
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :try_start_2e
    sget-object v3, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 48
    .line 49
    sget-object v3, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 50
    .line 51
    new-instance v7, Lcom/xuannguyen/cmtoppo/MainViewModel$bindDebugSessionFromReport$1;

    .line 52
    .line 53
    invoke-direct {v7, v0, v1, v9}, Lcom/xuannguyen/cmtoppo/MainViewModel$bindDebugSessionFromReport$1;-><init>(Lcom/xuannguyen/cmtoppo/service/DebugSessionHandle;Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/coroutines/Continuation;)V

    .line 54
    .line 55
    .line 56
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 57
    .line 58
    invoke-static {v3, v7, p0}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    if-ne v3, v2, :cond_41

    .line 63
    .line 64
    move-object v6, v2

    .line 65
    goto :goto_5c

    .line 66
    :cond_41
    :goto_41
    check-cast v3, Lcom/xuannguyen/cmtoppo/service/DebugSessionView;

    .line 67
    .line 68
    if-eqz v3, :cond_5a

    .line 69
    .line 70
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getDebugSession()Lcom/xuannguyen/cmtoppo/service/DebugSessionHandle;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    if-eqz v2, :cond_4d

    .line 75
    .line 76
    iget-object v9, v2, Lcom/xuannguyen/cmtoppo/service/DebugSessionHandle;->id:Ljava/lang/String;

    .line 77
    .line 78
    :cond_4d
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/service/DebugSessionHandle;->id:Ljava/lang/String;

    .line 79
    .line 80
    invoke-static {v9, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_5a

    .line 85
    .line 86
    sget-object v0, Lcom/xuannguyen/cmtoppo/service/DebugSessionService;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 87
    .line 88
    invoke-static {v3}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->publishLiveView(Lcom/xuannguyen/cmtoppo/service/DebugSessionView;)V
    :try_end_5a
    .catchall {:try_start_2e .. :try_end_5a} :catchall_24

    .line 89
    .line 90
    .line 91
    :cond_5a
    iput-boolean v5, v1, Lcom/xuannguyen/cmtoppo/MainViewModel;->fallbackDebugSessionPolling:Z

    .line 92
    .line 93
    :goto_5c
    return-object v6

    .line 94
    :goto_5d
    iput-boolean v5, v1, Lcom/xuannguyen/cmtoppo/MainViewModel;->fallbackDebugSessionPolling:Z

    .line 95
    .line 96
    throw v0

    .line 97
    :pswitch_60
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 98
    .line 99
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 100
    .line 101
    if-eqz v1, :cond_72

    .line 102
    .line 103
    if-ne v1, v8, :cond_6d

    .line 104
    .line 105
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    move-object v0, p1

    .line 109
    goto :goto_cd

    .line 110
    :cond_6d
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    move-object v0, v9

    .line 114
    goto :goto_cd

    .line 115
    :cond_72
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v1, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 121
    .line 122
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;

    .line 123
    .line 124
    new-instance v5, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;

    .line 125
    .line 126
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 127
    .line 128
    .line 129
    iput-object v1, v5, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 130
    .line 131
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 132
    .line 133
    .line 134
    new-instance v6, Lcom/xuannguyen/cmtoppo/MainViewModel$createFlashLaunchCoordinator$2;

    .line 135
    .line 136
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 137
    .line 138
    .line 139
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$createFlashLaunchCoordinator$2;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 140
    .line 141
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 142
    .line 143
    .line 144
    new-instance v7, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;

    .line 145
    .line 146
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 147
    .line 148
    .line 149
    iput-object v1, v7, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 150
    .line 151
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 152
    .line 153
    .line 154
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner;

    .line 155
    .line 156
    new-instance v10, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda3;

    .line 157
    .line 158
    const/16 v11, 0x1a

    .line 159
    .line 160
    invoke-direct {v10, v11}, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda3;-><init>(B)V

    .line 161
    .line 162
    .line 163
    new-instance v11, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;

    .line 164
    .line 165
    invoke-direct {v11, v3, v9, v8}, Lcom/xuannguyen/cmtoppo/core/PaymentOrderMonitor$3;-><init>(ILkotlin/coroutines/Continuation;B)V

    .line 166
    .line 167
    .line 168
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 169
    .line 170
    .line 171
    iput-object v10, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner;->clockMs:Lkotlin/jvm/functions/Function0;

    .line 172
    .line 173
    iput-object v11, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner;->sleepMs:Lkotlin/jvm/functions/Function2;

    .line 174
    .line 175
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 176
    .line 177
    .line 178
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 179
    .line 180
    .line 181
    iput-object v5, v2, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;->device:Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;

    .line 182
    .line 183
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;->vault:Lcom/xuannguyen/cmtoppo/MainViewModel$createFlashLaunchCoordinator$2;

    .line 184
    .line 185
    iput-object v7, v2, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;->observer:Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;

    .line 186
    .line 187
    iput-object v1, v2, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;->rfDoctorRunner:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner;

    .line 188
    .line 189
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 190
    .line 191
    .line 192
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 193
    .line 194
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/FlashLaunchInput;

    .line 195
    .line 196
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 197
    .line 198
    invoke-virtual {v2, v1, p0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;->launch(Lcom/xuannguyen/cmtoppo/core/FlashLaunchInput;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    if-ne v1, v0, :cond_cc

    .line 203
    .line 204
    goto :goto_cd

    .line 205
    :cond_cc
    move-object v0, v1

    .line 206
    :goto_cd
    return-object v0

    .line 207
    :pswitch_ce
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 208
    .line 209
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 210
    .line 211
    if-eqz v1, :cond_e0

    .line 212
    .line 213
    if-ne v1, v8, :cond_db

    .line 214
    .line 215
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    move-object v0, p1

    .line 219
    goto :goto_100

    .line 220
    :cond_db
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    move-object v0, v9

    .line 224
    goto :goto_100

    .line 225
    :cond_e0
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 229
    .line 230
    check-cast v1, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 231
    .line 232
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 233
    .line 234
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$OtaRestoreScope;

    .line 235
    .line 236
    new-instance v3, Lkotlin/collections/AbstractMap$$ExternalSyntheticLambda0;

    .line 237
    .line 238
    const/4 v5, 0x4

    .line 239
    invoke-direct {v3, v5}, Lkotlin/collections/AbstractMap$$ExternalSyntheticLambda0;-><init>(B)V

    .line 240
    .line 241
    .line 242
    iput-object v2, v3, Lkotlin/collections/AbstractMap$$ExternalSyntheticLambda0;->f$0:Ljava/lang/Object;

    .line 243
    .line 244
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 245
    .line 246
    .line 247
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 248
    .line 249
    invoke-virtual {v1, v3, p0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->withWritableShellBridge(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    if-ne v1, v0, :cond_ff

    .line 254
    .line 255
    goto :goto_100

    .line 256
    :cond_ff
    move-object v0, v1

    .line 257
    :goto_100
    return-object v0

    .line 258
    :pswitch_101
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 259
    .line 260
    check-cast v0, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 261
    .line 262
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 263
    .line 264
    iget-boolean v2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 265
    .line 266
    if-eqz v2, :cond_113

    .line 267
    .line 268
    if-ne v2, v8, :cond_10e

    .line 269
    .line 270
    goto :goto_113

    .line 271
    :cond_10e
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    move-object v6, v9

    .line 275
    goto :goto_142

    .line 276
    :cond_113
    :goto_113
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 277
    .line 278
    .line 279
    :cond_116
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/MainViewModel;->broker:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 280
    .line 281
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->setup:Lkotlinx/coroutines/flow/StateFlowImpl;

    .line 282
    .line 283
    invoke-virtual {v2}, Lkotlinx/coroutines/flow/StateFlowImpl;->getValue()Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    move-result-object v2

    .line 287
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;

    .line 288
    .line 289
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;->connectPort:Ljava/lang/Integer;

    .line 290
    .line 291
    if-nez v2, :cond_130

    .line 292
    .line 293
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 294
    .line 295
    const-wide/16 v2, 0x64

    .line 296
    .line 297
    invoke-static {v2, v3, p0}, Lkotlinx/coroutines/DelayKt;->delay(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v2

    .line 301
    if-ne v2, v1, :cond_116

    .line 302
    .line 303
    move-object v6, v1

    .line 304
    goto :goto_142

    .line 305
    :cond_130
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 306
    .line 307
    check-cast v1, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 308
    .line 309
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/MainViewModel;->broker:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 310
    .line 311
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->setup:Lkotlinx/coroutines/flow/StateFlowImpl;

    .line 312
    .line 313
    invoke-virtual {v0}, Lkotlinx/coroutines/flow/StateFlowImpl;->getValue()Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;

    .line 318
    .line 319
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;->connectPort:Ljava/lang/Integer;

    .line 320
    .line 321
    iput-object v0, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 322
    .line 323
    :goto_142
    return-object v6

    .line 324
    :pswitch_143
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 325
    .line 326
    check-cast v0, Lcom/xuannguyen/cmtoppo/service/SupportTicket;

    .line 327
    .line 328
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 329
    .line 330
    check-cast v1, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 331
    .line 332
    sget-object v2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 333
    .line 334
    iget-boolean v3, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 335
    .line 336
    if-eqz v3, :cond_15f

    .line 337
    .line 338
    if-ne v3, v8, :cond_15a

    .line 339
    .line 340
    :try_start_153
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_156
    .catchall {:try_start_153 .. :try_end_156} :catchall_158

    .line 341
    .line 342
    .line 343
    move-object v3, p1

    .line 344
    goto :goto_177

    .line 345
    :catchall_158
    move-exception v0

    .line 346
    goto :goto_199

    .line 347
    :cond_15a
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 348
    .line 349
    .line 350
    move-object v6, v9

    .line 351
    goto :goto_198

    .line 352
    :cond_15f
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 353
    .line 354
    .line 355
    :try_start_162
    sget-object v3, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 356
    .line 357
    sget-object v3, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 358
    .line 359
    new-instance v7, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$16$1;

    .line 360
    .line 361
    const/16 v10, 0xe

    .line 362
    .line 363
    invoke-direct {v7, v1, v0, v9, v10}, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$16$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 364
    .line 365
    .line 366
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 367
    .line 368
    invoke-static {v3, v7, p0}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 369
    .line 370
    .line 371
    move-result-object v3

    .line 372
    if-ne v3, v2, :cond_177

    .line 373
    .line 374
    move-object v6, v2

    .line 375
    goto :goto_198

    .line 376
    :cond_177
    :goto_177
    check-cast v3, Lkotlin/Result;

    .line 377
    .line 378
    iget-object v2, v3, Lkotlin/Result;->value:Ljava/lang/Object;

    .line 379
    .line 380
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getTicket()Lcom/xuannguyen/cmtoppo/service/SupportTicket;

    .line 381
    .line 382
    .line 383
    move-result-object v3

    .line 384
    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 385
    .line 386
    .line 387
    move-result v0
    :try_end_183
    .catchall {:try_start_162 .. :try_end_183} :catchall_158

    .line 388
    if-nez v0, :cond_188

    .line 389
    .line 390
    :cond_185
    :goto_185
    iput-boolean v5, v1, Lcom/xuannguyen/cmtoppo/MainViewModel;->ticketReading:Z

    .line 391
    .line 392
    goto :goto_198

    .line 393
    :cond_188
    :try_start_188
    instance-of v0, v2, Lkotlin/Result$Failure;

    .line 394
    .line 395
    if-nez v0, :cond_185

    .line 396
    .line 397
    check-cast v2, Lcom/xuannguyen/cmtoppo/service/TicketStatus;

    .line 398
    .line 399
    if-nez v2, :cond_194

    .line 400
    .line 401
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->dismissTicket()V

    .line 402
    .line 403
    .line 404
    goto :goto_185

    .line 405
    :cond_194
    invoke-virtual {v1, v2}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setTicketStatus(Lcom/xuannguyen/cmtoppo/service/TicketStatus;)V
    :try_end_197
    .catchall {:try_start_188 .. :try_end_197} :catchall_158

    .line 406
    .line 407
    .line 408
    goto :goto_185

    .line 409
    :goto_198
    return-object v6

    .line 410
    :goto_199
    iput-boolean v5, v1, Lcom/xuannguyen/cmtoppo/MainViewModel;->ticketReading:Z

    .line 411
    .line 412
    throw v0

    .line 413
    :pswitch_19c
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 414
    .line 415
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 416
    .line 417
    if-eqz v1, :cond_1b2

    .line 418
    .line 419
    if-ne v1, v8, :cond_1ad

    .line 420
    .line 421
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 422
    .line 423
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 424
    .line 425
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 426
    .line 427
    .line 428
    move-object v2, p1

    .line 429
    goto :goto_1cd

    .line 430
    :cond_1ad
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    goto/16 :goto_2e8

    .line 434
    .line 435
    :cond_1b2
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 436
    .line 437
    .line 438
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 439
    .line 440
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 441
    .line 442
    check-cast v2, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 443
    .line 444
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/MainViewModel;->broker:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 445
    .line 446
    iput-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 447
    .line 448
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 449
    .line 450
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->workerSeq:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 451
    .line 452
    invoke-virtual {v2, v9, p0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->connect(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 453
    .line 454
    .line 455
    move-result-object v2

    .line 456
    if-ne v2, v0, :cond_1cc

    .line 457
    .line 458
    move-object v9, v0

    .line 459
    goto/16 :goto_2e8

    .line 460
    .line 461
    :cond_1cc
    move-object v0, v1

    .line 462
    :goto_1cd
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 463
    .line 464
    invoke-interface {v2}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->simLockStatus()Ljava/lang/String;

    .line 465
    .line 466
    .line 467
    move-result-object v1

    .line 468
    new-instance v2, Lorg/json/JSONObject;

    .line 469
    .line 470
    invoke-direct {v2, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 471
    .line 472
    .line 473
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 474
    .line 475
    .line 476
    const-string v0, "simState"

    .line 477
    .line 478
    invoke-virtual {v2, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object v0

    .line 482
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 483
    .line 484
    .line 485
    new-array v1, v8, [C

    .line 486
    .line 487
    const/16 v3, 0x2c

    .line 488
    .line 489
    aput-char v3, v1, v5

    .line 490
    .line 491
    invoke-static {v0, v1}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    new-instance v1, Ljava/util/ArrayList;

    .line 496
    .line 497
    invoke-static {v0}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 498
    .line 499
    .line 500
    move-result v4

    .line 501
    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 502
    .line 503
    .line 504
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 505
    .line 506
    .line 507
    move-result-object v0

    .line 508
    :goto_1fb
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 509
    .line 510
    .line 511
    move-result v4

    .line 512
    if-eqz v4, :cond_21c

    .line 513
    .line 514
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 515
    .line 516
    .line 517
    move-result-object v4

    .line 518
    check-cast v4, Ljava/lang/String;

    .line 519
    .line 520
    invoke-static {v4}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 521
    .line 522
    .line 523
    move-result-object v4

    .line 524
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 525
    .line 526
    .line 527
    move-result-object v4

    .line 528
    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 529
    .line 530
    invoke-virtual {v4, v6}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 531
    .line 532
    .line 533
    move-result-object v4

    .line 534
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 535
    .line 536
    .line 537
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 538
    .line 539
    .line 540
    goto :goto_1fb

    .line 541
    :cond_21c
    const-string v0, "regionLock"

    .line 542
    .line 543
    invoke-virtual {v2, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 544
    .line 545
    .line 546
    move-result-object v0

    .line 547
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 548
    .line 549
    .line 550
    new-array v4, v8, [C

    .line 551
    .line 552
    aput-char v3, v4, v5

    .line 553
    .line 554
    invoke-static {v0, v4}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 555
    .line 556
    .line 557
    move-result-object v0

    .line 558
    new-instance v3, Ljava/util/ArrayList;

    .line 559
    .line 560
    invoke-static {v0}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 561
    .line 562
    .line 563
    move-result v4

    .line 564
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 565
    .line 566
    .line 567
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 568
    .line 569
    .line 570
    move-result-object v0

    .line 571
    :goto_23a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 572
    .line 573
    .line 574
    move-result v4

    .line 575
    if-eqz v4, :cond_252

    .line 576
    .line 577
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 578
    .line 579
    .line 580
    move-result-object v4

    .line 581
    check-cast v4, Ljava/lang/String;

    .line 582
    .line 583
    invoke-static {v4}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 584
    .line 585
    .line 586
    move-result-object v4

    .line 587
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 588
    .line 589
    .line 590
    move-result-object v4

    .line 591
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 592
    .line 593
    .line 594
    goto :goto_23a

    .line 595
    :cond_252
    const-string v0, "operatorLock"

    .line 596
    .line 597
    invoke-virtual {v2, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 598
    .line 599
    .line 600
    move-result-object v0

    .line 601
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 602
    .line 603
    .line 604
    invoke-static {v0}, Lkotlin/text/StringsKt__StringsJVMKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    .line 605
    .line 606
    .line 607
    move-result-object v0

    .line 608
    const-string v4, "1"

    .line 609
    .line 610
    if-nez v0, :cond_264

    .line 611
    .line 612
    goto :goto_2a7

    .line 613
    :cond_264
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 614
    .line 615
    .line 616
    move-result v5

    .line 617
    const/16 v6, 0x13

    .line 618
    .line 619
    if-ne v5, v6, :cond_2a7

    .line 620
    .line 621
    const-string v0, "subsidyLock"

    .line 622
    .line 623
    invoke-virtual {v2, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 624
    .line 625
    .line 626
    move-result-object v0

    .line 627
    if-eqz v0, :cond_2a4

    .line 628
    .line 629
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 630
    .line 631
    .line 632
    move-result v1

    .line 633
    const/16 v2, 0x30

    .line 634
    .line 635
    if-eq v1, v2, :cond_298

    .line 636
    .line 637
    const/16 v2, 0x31

    .line 638
    .line 639
    if-eq v1, v2, :cond_28e

    .line 640
    .line 641
    const/16 v2, 0x5a4

    .line 642
    .line 643
    if-eq v1, v2, :cond_285

    .line 644
    .line 645
    goto :goto_2a4

    .line 646
    :cond_285
    const-string v1, "-1"

    .line 647
    .line 648
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 649
    .line 650
    .line 651
    move-result v0

    .line 652
    if-nez v0, :cond_2a1

    .line 653
    .line 654
    goto :goto_2a4

    .line 655
    :cond_28e
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 656
    .line 657
    .line 658
    move-result v0

    .line 659
    if-nez v0, :cond_295

    .line 660
    .line 661
    goto :goto_2a4

    .line 662
    :cond_295
    sget-object v9, Lcom/xuannguyen/cmtoppo/core/SimLockState;->Locked:Lcom/xuannguyen/cmtoppo/core/SimLockState;

    .line 663
    .line 664
    goto :goto_2e8

    .line 665
    :cond_298
    const-string v1, "0"

    .line 666
    .line 667
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 668
    .line 669
    .line 670
    move-result v0

    .line 671
    if-nez v0, :cond_2a1

    .line 672
    .line 673
    goto :goto_2a4

    .line 674
    :cond_2a1
    sget-object v9, Lcom/xuannguyen/cmtoppo/core/SimLockState;->NotDetected:Lcom/xuannguyen/cmtoppo/core/SimLockState;

    .line 675
    .line 676
    goto :goto_2e8

    .line 677
    :cond_2a4
    :goto_2a4
    sget-object v9, Lcom/xuannguyen/cmtoppo/core/SimLockState;->Unknown:Lcom/xuannguyen/cmtoppo/core/SimLockState;

    .line 678
    .line 679
    goto :goto_2e8

    .line 680
    :cond_2a7
    :goto_2a7
    if-eqz v0, :cond_2bd

    .line 681
    .line 682
    new-instance v2, Lkotlin/ranges/IntRange;

    .line 683
    .line 684
    const/16 v5, 0xfe

    .line 685
    .line 686
    invoke-direct {v2, v8, v5, v8}, Lkotlin/ranges/IntProgression;-><init>(III)V

    .line 687
    .line 688
    .line 689
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 690
    .line 691
    .line 692
    move-result v5

    .line 693
    invoke-virtual {v2, v5}, Lkotlin/ranges/IntRange;->contains(I)Z

    .line 694
    .line 695
    .line 696
    move-result v2

    .line 697
    if-eqz v2, :cond_2bd

    .line 698
    .line 699
    sget-object v9, Lcom/xuannguyen/cmtoppo/core/SimLockState;->Locked:Lcom/xuannguyen/cmtoppo/core/SimLockState;

    .line 700
    .line 701
    goto :goto_2e8

    .line 702
    :cond_2bd
    if-nez v0, :cond_2c0

    .line 703
    .line 704
    goto :goto_2c7

    .line 705
    :cond_2c0
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 706
    .line 707
    .line 708
    move-result v2

    .line 709
    const/4 v5, -0x1

    .line 710
    if-eq v2, v5, :cond_2e6

    .line 711
    .line 712
    :goto_2c7
    if-nez v0, :cond_2ca

    .line 713
    .line 714
    goto :goto_2d1

    .line 715
    :cond_2ca
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 716
    .line 717
    .line 718
    move-result v0

    .line 719
    if-nez v0, :cond_2d1

    .line 720
    .line 721
    goto :goto_2e6

    .line 722
    :cond_2d1
    :goto_2d1
    const-string v0, "NETWORK_LOCKED"

    .line 723
    .line 724
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 725
    .line 726
    .line 727
    move-result v0

    .line 728
    if-nez v0, :cond_2e3

    .line 729
    .line 730
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 731
    .line 732
    .line 733
    move-result v0

    .line 734
    if-eqz v0, :cond_2e0

    .line 735
    .line 736
    goto :goto_2e3

    .line 737
    :cond_2e0
    sget-object v9, Lcom/xuannguyen/cmtoppo/core/SimLockState;->Unknown:Lcom/xuannguyen/cmtoppo/core/SimLockState;

    .line 738
    .line 739
    goto :goto_2e8

    .line 740
    :cond_2e3
    :goto_2e3
    sget-object v9, Lcom/xuannguyen/cmtoppo/core/SimLockState;->Locked:Lcom/xuannguyen/cmtoppo/core/SimLockState;

    .line 741
    .line 742
    goto :goto_2e8

    .line 743
    :cond_2e6
    :goto_2e6
    sget-object v9, Lcom/xuannguyen/cmtoppo/core/SimLockState;->NotDetected:Lcom/xuannguyen/cmtoppo/core/SimLockState;

    .line 744
    .line 745
    :goto_2e8
    return-object v9

    .line 746
    :pswitch_2e9
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 747
    .line 748
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 749
    .line 750
    if-eqz v1, :cond_2fb

    .line 751
    .line 752
    if-ne v1, v8, :cond_2f6

    .line 753
    .line 754
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 755
    .line 756
    .line 757
    move-object v0, p1

    .line 758
    goto :goto_314

    .line 759
    :cond_2f6
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 760
    .line 761
    .line 762
    move-object v0, v9

    .line 763
    goto :goto_314

    .line 764
    :cond_2fb
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 765
    .line 766
    .line 767
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 768
    .line 769
    check-cast v1, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 770
    .line 771
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 772
    .line 773
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/JobObligation;

    .line 774
    .line 775
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/JobObligation$RestoreStockOta;

    .line 776
    .line 777
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/JobObligation$RestoreStockOta;->jobDir:Ljava/io/File;

    .line 778
    .line 779
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 780
    .line 781
    invoke-virtual {v1, v2, p0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->restoreOtaNow(Ljava/io/File;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 782
    .line 783
    .line 784
    move-result-object v1

    .line 785
    if-ne v1, v0, :cond_313

    .line 786
    .line 787
    goto :goto_314

    .line 788
    :cond_313
    move-object v0, v1

    .line 789
    :goto_314
    return-object v0

    .line 790
    :pswitch_315
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 791
    .line 792
    check-cast v0, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 793
    .line 794
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/MainViewModel;->simLockChecking$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 795
    .line 796
    sget-object v2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 797
    .line 798
    iget-boolean v3, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 799
    .line 800
    if-eqz v3, :cond_333

    .line 801
    .line 802
    if-ne v3, v8, :cond_32e

    .line 803
    .line 804
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 805
    .line 806
    check-cast v2, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 807
    .line 808
    :try_start_327
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_32a
    .catch Ljava/lang/Exception; {:try_start_327 .. :try_end_32a} :catch_350
    .catchall {:try_start_327 .. :try_end_32a} :catchall_32c

    .line 809
    .line 810
    .line 811
    move-object v3, p1

    .line 812
    goto :goto_343

    .line 813
    :catchall_32c
    move-exception v0

    .line 814
    goto :goto_360

    .line 815
    :cond_32e
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 816
    .line 817
    .line 818
    move-object v6, v9

    .line 819
    goto :goto_35f

    .line 820
    :cond_333
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 821
    .line 822
    .line 823
    :try_start_336
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 824
    .line 825
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 826
    .line 827
    invoke-virtual {v0, p0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->readSimLock(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 828
    .line 829
    .line 830
    move-result-object v3

    .line 831
    if-ne v3, v2, :cond_342

    .line 832
    .line 833
    move-object v6, v2

    .line 834
    goto :goto_35f

    .line 835
    :cond_342
    move-object v2, v0

    .line 836
    :goto_343
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/SimLockState;

    .line 837
    .line 838
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/MainViewModel;->simLockState$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 839
    .line 840
    invoke-virtual {v2, v3}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V
    :try_end_34a
    .catch Ljava/lang/Exception; {:try_start_336 .. :try_end_34a} :catch_350
    .catchall {:try_start_336 .. :try_end_34a} :catchall_32c

    .line 841
    .line 842
    .line 843
    :goto_34a
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 844
    .line 845
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V

    .line 846
    .line 847
    .line 848
    goto :goto_35f

    .line 849
    :catch_350
    :try_start_350
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/SimLockState;->Unknown:Lcom/xuannguyen/cmtoppo/core/SimLockState;

    .line 850
    .line 851
    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/MainViewModel;->simLockState$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 852
    .line 853
    invoke-virtual {v3, v2}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V

    .line 854
    .line 855
    .line 856
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/MainViewModel;->simLockCheckFailed$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 857
    .line 858
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 859
    .line 860
    invoke-virtual {v0, v2}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V
    :try_end_35e
    .catchall {:try_start_350 .. :try_end_35e} :catchall_32c

    .line 861
    .line 862
    .line 863
    goto :goto_34a

    .line 864
    :goto_35f
    return-object v6

    .line 865
    :goto_360
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 866
    .line 867
    invoke-virtual {v1, v2}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V

    .line 868
    .line 869
    .line 870
    throw v0

    .line 871
    :pswitch_366
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 872
    .line 873
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 874
    .line 875
    if-eqz v1, :cond_377

    .line 876
    .line 877
    if-ne v1, v8, :cond_372

    .line 878
    .line 879
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 880
    .line 881
    .line 882
    goto :goto_38b

    .line 883
    :cond_372
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 884
    .line 885
    .line 886
    move-object v6, v9

    .line 887
    goto :goto_38b

    .line 888
    :cond_377
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 889
    .line 890
    .line 891
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 892
    .line 893
    check-cast v1, Lkotlinx/coroutines/CoroutineScope;

    .line 894
    .line 895
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 896
    .line 897
    check-cast v2, Lkotlin/jvm/functions/Function2;

    .line 898
    .line 899
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 900
    .line 901
    invoke-interface {v2, v1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 902
    .line 903
    .line 904
    move-result-object v1

    .line 905
    if-ne v1, v0, :cond_38b

    .line 906
    .line 907
    move-object v6, v0

    .line 908
    :cond_38b
    :goto_38b
    return-object v6

    .line 909
    :pswitch_38c
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 910
    .line 911
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 912
    .line 913
    if-eqz v1, :cond_3a1

    .line 914
    .line 915
    if-ne v1, v8, :cond_39c

    .line 916
    .line 917
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 918
    .line 919
    check-cast v1, Lkotlinx/coroutines/CoroutineScope;

    .line 920
    .line 921
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 922
    .line 923
    .line 924
    goto :goto_3d0

    .line 925
    :cond_39c
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 926
    .line 927
    .line 928
    :goto_39f
    move-object v6, v9

    .line 929
    goto :goto_3f6

    .line 930
    :cond_3a1
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 931
    .line 932
    .line 933
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 934
    .line 935
    check-cast v1, Lkotlinx/coroutines/CoroutineScope;

    .line 936
    .line 937
    :cond_3a8
    :goto_3a8
    invoke-static {v1}, Lkotlinx/coroutines/DelayKt;->isActive(Lkotlinx/coroutines/CoroutineScope;)Z

    .line 938
    .line 939
    .line 940
    move-result v2

    .line 941
    if-eqz v2, :cond_3f6

    .line 942
    .line 943
    sget-object v2, Landroidx/compose/ui/window/AndroidPopup_androidKt$Popup$5$1$1;->INSTANCE:Landroidx/compose/ui/window/AndroidPopup_androidKt$Popup$5$1$1;

    .line 944
    .line 945
    iput-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 946
    .line 947
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 948
    .line 949
    iget-object v3, p0, Lkotlin/coroutines/jvm/internal/ContinuationImpl;->_context:Lkotlin/coroutines/CoroutineContext;

    .line 950
    .line 951
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 952
    .line 953
    .line 954
    sget-object v7, Landroidx/compose/ui/platform/AndroidFontResourceLoader;->$$INSTANCE:Landroidx/compose/ui/platform/AndroidFontResourceLoader;

    .line 955
    .line 956
    invoke-interface {v3, v7}, Lkotlin/coroutines/CoroutineContext;->get(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 957
    .line 958
    .line 959
    move-result-object v7

    .line 960
    if-nez v7, :cond_3f2

    .line 961
    .line 962
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 963
    .line 964
    .line 965
    invoke-static {v3}, Landroidx/compose/runtime/Updater;->getMonotonicFrameClock(Lkotlin/coroutines/CoroutineContext;)Landroidx/compose/runtime/BroadcastFrameClock;

    .line 966
    .line 967
    .line 968
    move-result-object v3

    .line 969
    invoke-virtual {v3, v2, p0}, Landroidx/compose/runtime/BroadcastFrameClock;->withFrameNanos(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 970
    .line 971
    .line 972
    move-result-object v2

    .line 973
    if-ne v2, v0, :cond_3d0

    .line 974
    .line 975
    move-object v6, v0

    .line 976
    goto :goto_3f6

    .line 977
    :cond_3d0
    :goto_3d0
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 978
    .line 979
    check-cast v2, Landroidx/compose/ui/window/PopupLayout;

    .line 980
    .line 981
    iget-object v3, v2, Landroidx/compose/ui/window/PopupLayout;->locationOnScreen:[I

    .line 982
    .line 983
    invoke-virtual {v2}, Landroid/view/View;->isAttachedToWindow()Z

    .line 984
    .line 985
    .line 986
    move-result v7

    .line 987
    if-nez v7, :cond_3dd

    .line 988
    .line 989
    goto :goto_3a8

    .line 990
    :cond_3dd
    aget v7, v3, v5

    .line 991
    .line 992
    aget v10, v3, v8

    .line 993
    .line 994
    iget-object v11, v2, Landroidx/compose/ui/window/PopupLayout;->composeView:Landroid/view/View;

    .line 995
    .line 996
    invoke-virtual {v11, v3}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 997
    .line 998
    .line 999
    aget v11, v3, v5

    .line 1000
    .line 1001
    if-ne v7, v11, :cond_3ee

    .line 1002
    .line 1003
    aget v3, v3, v8

    .line 1004
    .line 1005
    if-eq v10, v3, :cond_3a8

    .line 1006
    .line 1007
    :cond_3ee
    invoke-virtual {v2}, Landroidx/compose/ui/window/PopupLayout;->updateParentBounds$ui()V

    .line 1008
    .line 1009
    .line 1010
    goto :goto_3a8

    .line 1011
    :cond_3f2
    invoke-static {}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m()V

    .line 1012
    .line 1013
    .line 1014
    goto :goto_39f

    .line 1015
    :cond_3f6
    :goto_3f6
    return-object v6

    .line 1016
    :pswitch_3f7
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 1017
    .line 1018
    check-cast v0, Landroidx/compose/ui/scrollcapture/ComposeScrollCaptureCallback;

    .line 1019
    .line 1020
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 1021
    .line 1022
    iget-boolean v3, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1023
    .line 1024
    if-eqz v3, :cond_40c

    .line 1025
    .line 1026
    if-ne v3, v8, :cond_407

    .line 1027
    .line 1028
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1029
    .line 1030
    .line 1031
    goto :goto_422

    .line 1032
    :cond_407
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1033
    .line 1034
    .line 1035
    move-object v6, v9

    .line 1036
    goto :goto_434

    .line 1037
    :cond_40c
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1038
    .line 1039
    .line 1040
    iget-object v3, v0, Landroidx/compose/ui/scrollcapture/ComposeScrollCaptureCallback;->scrollTracker:Landroidx/compose/ui/scrollcapture/RelativeScroller;

    .line 1041
    .line 1042
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1043
    .line 1044
    iget v5, v3, Landroidx/compose/ui/scrollcapture/RelativeScroller;->scrollAmount:F

    .line 1045
    .line 1046
    sub-float/2addr v2, v5

    .line 1047
    invoke-virtual {v3, v2, p0}, Landroidx/compose/ui/scrollcapture/RelativeScroller;->scrollBy(FLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 1048
    .line 1049
    .line 1050
    move-result-object v2

    .line 1051
    if-ne v2, v1, :cond_41d

    .line 1052
    .line 1053
    goto :goto_41e

    .line 1054
    :cond_41d
    move-object v2, v6

    .line 1055
    :goto_41e
    if-ne v2, v1, :cond_422

    .line 1056
    .line 1057
    move-object v6, v1

    .line 1058
    goto :goto_434

    .line 1059
    :cond_422
    :goto_422
    iget-object v0, v0, Landroidx/compose/ui/scrollcapture/ComposeScrollCaptureCallback;->listener:Landroidx/collection/internal/LruHashMap;

    .line 1060
    .line 1061
    iget-object v0, v0, Landroidx/collection/internal/LruHashMap;->map:Ljava/lang/Object;

    .line 1062
    .line 1063
    check-cast v0, Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 1064
    .line 1065
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1066
    .line 1067
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V

    .line 1068
    .line 1069
    .line 1070
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 1071
    .line 1072
    check-cast v0, Ljava/lang/Runnable;

    .line 1073
    .line 1074
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 1075
    .line 1076
    .line 1077
    :goto_434
    return-object v6

    .line 1078
    :pswitch_435
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 1079
    .line 1080
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1081
    .line 1082
    if-eqz v1, :cond_445

    .line 1083
    .line 1084
    if-eq v1, v8, :cond_441

    .line 1085
    .line 1086
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1087
    .line 1088
    .line 1089
    goto :goto_467

    .line 1090
    :cond_441
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1091
    .line 1092
    .line 1093
    goto :goto_464

    .line 1094
    :cond_445
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1095
    .line 1096
    .line 1097
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 1098
    .line 1099
    check-cast v1, Lkotlinx/coroutines/flow/StateFlow;

    .line 1100
    .line 1101
    new-instance v2, Landroidx/compose/material3/ButtonElevation$animateElevation$1$1$1;

    .line 1102
    .line 1103
    iget-object v5, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 1104
    .line 1105
    check-cast v5, Landroidx/compose/ui/platform/MotionDurationScaleImpl;

    .line 1106
    .line 1107
    invoke-direct {v2, v3}, Landroidx/compose/material3/ButtonElevation$animateElevation$1$1$1;-><init>(B)V

    .line 1108
    .line 1109
    .line 1110
    iput-object v5, v2, Landroidx/compose/material3/ButtonElevation$animateElevation$1$1$1;->$interactions:Ljava/lang/Object;

    .line 1111
    .line 1112
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 1113
    .line 1114
    .line 1115
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1116
    .line 1117
    invoke-interface {v1, v2, p0}, Lkotlinx/coroutines/flow/Flow;->collect(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1118
    .line 1119
    .line 1120
    move-result-object v1

    .line 1121
    if-ne v1, v0, :cond_464

    .line 1122
    .line 1123
    move-object v9, v0

    .line 1124
    goto :goto_467

    .line 1125
    :cond_464
    :goto_464
    invoke-static {}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m$3()V

    .line 1126
    .line 1127
    .line 1128
    :goto_467
    return-object v9

    .line 1129
    :pswitch_468
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 1130
    .line 1131
    move-object v1, v0

    .line 1132
    check-cast v1, Landroidx/compose/runtime/Recomposer;

    .line 1133
    .line 1134
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 1135
    .line 1136
    move-object v2, v0

    .line 1137
    check-cast v2, Landroid/view/View;

    .line 1138
    .line 1139
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 1140
    .line 1141
    iget-boolean v10, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1142
    .line 1143
    const v11, 0x7f06002a

    .line 1144
    .line 1145
    .line 1146
    if-eqz v10, :cond_488

    .line 1147
    .line 1148
    if-ne v10, v8, :cond_483

    .line 1149
    .line 1150
    :try_start_47d
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_480
    .catchall {:try_start_47d .. :try_end_480} :catchall_481

    .line 1151
    .line 1152
    .line 1153
    goto :goto_4a0

    .line 1154
    :catchall_481
    move-exception v0

    .line 1155
    goto :goto_4aa

    .line 1156
    :cond_483
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1157
    .line 1158
    .line 1159
    move-object v6, v9

    .line 1160
    goto :goto_4a9

    .line 1161
    :cond_488
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1162
    .line 1163
    .line 1164
    :try_start_48b
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1165
    .line 1166
    iget-object v7, v1, Landroidx/compose/runtime/Recomposer;->_state:Lkotlinx/coroutines/flow/StateFlowImpl;

    .line 1167
    .line 1168
    new-instance v8, Landroidx/compose/runtime/Recomposer$join$2;

    .line 1169
    .line 1170
    invoke-direct {v8, v3, v9, v5}, Landroidx/compose/runtime/Recomposer$join$2;-><init>(ILkotlin/coroutines/Continuation;B)V

    .line 1171
    .line 1172
    .line 1173
    invoke-static {v7, v8, p0}, Lkotlinx/coroutines/flow/StateFlowKt;->first(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 1174
    .line 1175
    .line 1176
    move-result-object v3
    :try_end_498
    .catchall {:try_start_48b .. :try_end_498} :catchall_481

    .line 1177
    if-ne v3, v0, :cond_49b

    .line 1178
    .line 1179
    goto :goto_49c

    .line 1180
    :cond_49b
    move-object v3, v6

    .line 1181
    :goto_49c
    if-ne v3, v0, :cond_4a0

    .line 1182
    .line 1183
    move-object v6, v0

    .line 1184
    goto :goto_4a9

    .line 1185
    :cond_4a0
    :goto_4a0
    invoke-static {v2}, Landroidx/compose/ui/platform/WindowRecomposer_androidKt;->getCompositionContext(Landroid/view/View;)Landroidx/compose/runtime/CompositionContext;

    .line 1186
    .line 1187
    .line 1188
    move-result-object v0

    .line 1189
    if-ne v0, v1, :cond_4a9

    .line 1190
    .line 1191
    invoke-virtual {v2, v11, v9}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 1192
    .line 1193
    .line 1194
    :cond_4a9
    :goto_4a9
    return-object v6

    .line 1195
    :goto_4aa
    invoke-static {v2}, Landroidx/compose/ui/platform/WindowRecomposer_androidKt;->getCompositionContext(Landroid/view/View;)Landroidx/compose/runtime/CompositionContext;

    .line 1196
    .line 1197
    .line 1198
    move-result-object v3

    .line 1199
    if-ne v3, v1, :cond_4b3

    .line 1200
    .line 1201
    invoke-virtual {v2, v11, v9}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 1202
    .line 1203
    .line 1204
    :cond_4b3
    throw v0

    .line 1205
    :pswitch_4b4
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 1206
    .line 1207
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1208
    .line 1209
    if-eqz v1, :cond_4c8

    .line 1210
    .line 1211
    if-eq v1, v8, :cond_4c0

    .line 1212
    .line 1213
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1214
    .line 1215
    .line 1216
    goto :goto_508

    .line 1217
    :cond_4c0
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 1218
    .line 1219
    check-cast v0, Landroidx/compose/ui/platform/InputMethodSession;

    .line 1220
    .line 1221
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1222
    .line 1223
    .line 1224
    goto :goto_505

    .line 1225
    :cond_4c8
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1226
    .line 1227
    .line 1228
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 1229
    .line 1230
    check-cast v1, Landroidx/compose/ui/platform/InputMethodSession;

    .line 1231
    .line 1232
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 1233
    .line 1234
    check-cast v2, Landroidx/compose/ui/platform/AndroidPlatformTextInputSession;

    .line 1235
    .line 1236
    iput-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 1237
    .line 1238
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1239
    .line 1240
    new-instance v3, Lkotlinx/coroutines/CancellableContinuationImpl;

    .line 1241
    .line 1242
    invoke-static {p0}, Lkotlin/UnsignedKt;->intercepted(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 1243
    .line 1244
    .line 1245
    move-result-object v4

    .line 1246
    invoke-direct {v3, v8, v4}, Lkotlinx/coroutines/CancellableContinuationImpl;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 1247
    .line 1248
    .line 1249
    invoke-virtual {v3}, Lkotlinx/coroutines/CancellableContinuationImpl;->initCancellability()V

    .line 1250
    .line 1251
    .line 1252
    iget-object v4, v2, Landroidx/compose/ui/platform/AndroidPlatformTextInputSession;->textInputService:Landroidx/compose/ui/text/input/TextInputService;

    .line 1253
    .line 1254
    iget-object v5, v4, Landroidx/compose/ui/text/input/TextInputService;->platformTextInputService:Landroidx/compose/ui/text/input/PlatformTextInputService;

    .line 1255
    .line 1256
    invoke-interface {v5}, Landroidx/compose/ui/text/input/PlatformTextInputService;->startInput()V

    .line 1257
    .line 1258
    .line 1259
    new-instance v6, Landroidx/compose/ui/text/input/TextInputSession;

    .line 1260
    .line 1261
    invoke-direct {v6, v4, v5}, Landroidx/compose/ui/text/input/TextInputSession;-><init>(Landroidx/compose/ui/text/input/TextInputService;Landroidx/compose/ui/text/input/PlatformTextInputService;)V

    .line 1262
    .line 1263
    .line 1264
    iget-object v4, v4, Landroidx/compose/ui/text/input/TextInputService;->_currentInputSession:Ljava/util/concurrent/atomic/AtomicReference;

    .line 1265
    .line 1266
    invoke-virtual {v4, v6}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 1267
    .line 1268
    .line 1269
    new-instance v4, Lokhttp3/internal/cache/DiskLruCache$Editor$newSink$1$1;

    .line 1270
    .line 1271
    const/4 v5, 0x7

    .line 1272
    invoke-direct {v4, v1, v2, v5}, Lokhttp3/internal/cache/DiskLruCache$Editor$newSink$1$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 1273
    .line 1274
    .line 1275
    invoke-virtual {v3, v4}, Lkotlinx/coroutines/CancellableContinuationImpl;->invokeOnCancellation(Lkotlin/jvm/functions/Function1;)V

    .line 1276
    .line 1277
    .line 1278
    invoke-virtual {v3}, Lkotlinx/coroutines/CancellableContinuationImpl;->getResult()Ljava/lang/Object;

    .line 1279
    .line 1280
    .line 1281
    move-result-object v1

    .line 1282
    if-ne v1, v0, :cond_505

    .line 1283
    .line 1284
    move-object v9, v0

    .line 1285
    goto :goto_508

    .line 1286
    :cond_505
    :goto_505
    invoke-static {}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m$3()V

    .line 1287
    .line 1288
    .line 1289
    :goto_508
    return-object v9

    .line 1290
    :pswitch_509
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 1291
    .line 1292
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1293
    .line 1294
    if-eqz v1, :cond_51a

    .line 1295
    .line 1296
    if-ne v1, v8, :cond_515

    .line 1297
    .line 1298
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1299
    .line 1300
    .line 1301
    goto :goto_538

    .line 1302
    :cond_515
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1303
    .line 1304
    .line 1305
    move-object v6, v9

    .line 1306
    goto :goto_538

    .line 1307
    :cond_51a
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1308
    .line 1309
    .line 1310
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 1311
    .line 1312
    check-cast v1, Lkotlinx/coroutines/flow/Flow;

    .line 1313
    .line 1314
    new-instance v2, Landroidx/compose/runtime/SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1$1;

    .line 1315
    .line 1316
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 1317
    .line 1318
    check-cast v3, Landroidx/compose/runtime/ProduceStateScopeImpl;

    .line 1319
    .line 1320
    invoke-direct {v2, v8}, Landroidx/compose/runtime/SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1$1;-><init>(B)V

    .line 1321
    .line 1322
    .line 1323
    iput-object v3, v2, Landroidx/compose/runtime/SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1$1;->$$this$produceState:Landroidx/compose/runtime/ProduceStateScopeImpl;

    .line 1324
    .line 1325
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 1326
    .line 1327
    .line 1328
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1329
    .line 1330
    invoke-interface {v1, v2, p0}, Lkotlinx/coroutines/flow/Flow;->collect(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1331
    .line 1332
    .line 1333
    move-result-object v1

    .line 1334
    if-ne v1, v0, :cond_538

    .line 1335
    .line 1336
    move-object v6, v0

    .line 1337
    :cond_538
    :goto_538
    return-object v6

    .line 1338
    :pswitch_539
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 1339
    .line 1340
    check-cast v0, Landroidx/compose/ui/focus/FocusStateImpl;

    .line 1341
    .line 1342
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 1343
    .line 1344
    check-cast v1, Landroidx/compose/material3/TooltipStateImpl;

    .line 1345
    .line 1346
    sget-object v2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 1347
    .line 1348
    iget-boolean v3, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1349
    .line 1350
    if-eqz v3, :cond_552

    .line 1351
    .line 1352
    if-ne v3, v8, :cond_54d

    .line 1353
    .line 1354
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1355
    .line 1356
    .line 1357
    goto :goto_567

    .line 1358
    :cond_54d
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1359
    .line 1360
    .line 1361
    move-object v6, v9

    .line 1362
    goto :goto_576

    .line 1363
    :cond_552
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1364
    .line 1365
    .line 1366
    invoke-virtual {v0}, Landroidx/compose/ui/focus/FocusStateImpl;->isFocused()Z

    .line 1367
    .line 1368
    .line 1369
    move-result v3

    .line 1370
    if-eqz v3, :cond_567

    .line 1371
    .line 1372
    sget-object v3, Landroidx/compose/foundation/MutatePriority;->PreventUserInput:Landroidx/compose/foundation/MutatePriority;

    .line 1373
    .line 1374
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1375
    .line 1376
    invoke-virtual {v1, v3, p0}, Landroidx/compose/material3/TooltipStateImpl;->show(Landroidx/compose/foundation/MutatePriority;Lkotlin/coroutines/jvm/internal/SuspendLambda;)Ljava/lang/Object;

    .line 1377
    .line 1378
    .line 1379
    move-result-object v3

    .line 1380
    if-ne v3, v2, :cond_567

    .line 1381
    .line 1382
    move-object v6, v2

    .line 1383
    goto :goto_576

    .line 1384
    :cond_567
    :goto_567
    invoke-virtual {v1}, Landroidx/compose/material3/TooltipStateImpl;->isVisible()Z

    .line 1385
    .line 1386
    .line 1387
    move-result v2

    .line 1388
    if-eqz v2, :cond_576

    .line 1389
    .line 1390
    invoke-virtual {v0}, Landroidx/compose/ui/focus/FocusStateImpl;->isFocused()Z

    .line 1391
    .line 1392
    .line 1393
    move-result v0

    .line 1394
    if-nez v0, :cond_576

    .line 1395
    .line 1396
    invoke-virtual {v1}, Landroidx/compose/material3/TooltipStateImpl;->dismiss()V

    .line 1397
    .line 1398
    .line 1399
    :cond_576
    :goto_576
    return-object v6

    .line 1400
    :pswitch_577
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 1401
    .line 1402
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1403
    .line 1404
    if-eqz v1, :cond_588

    .line 1405
    .line 1406
    if-ne v1, v8, :cond_583

    .line 1407
    .line 1408
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1409
    .line 1410
    .line 1411
    goto :goto_5a8

    .line 1412
    :cond_583
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1413
    .line 1414
    .line 1415
    move-object v6, v9

    .line 1416
    goto :goto_5a8

    .line 1417
    :cond_588
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1418
    .line 1419
    .line 1420
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 1421
    .line 1422
    check-cast v1, Landroidx/compose/foundation/interaction/MutableInteractionSourceImpl;

    .line 1423
    .line 1424
    iget-object v1, v1, Landroidx/compose/foundation/interaction/MutableInteractionSourceImpl;->interactions:Lkotlinx/coroutines/flow/SharedFlowImpl;

    .line 1425
    .line 1426
    new-instance v2, Landroidx/compose/material3/ButtonElevation$animateElevation$1$1$1;

    .line 1427
    .line 1428
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 1429
    .line 1430
    check-cast v3, Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 1431
    .line 1432
    invoke-direct {v2, v5}, Landroidx/compose/material3/ButtonElevation$animateElevation$1$1$1;-><init>(B)V

    .line 1433
    .line 1434
    .line 1435
    iput-object v3, v2, Landroidx/compose/material3/ButtonElevation$animateElevation$1$1$1;->$interactions:Ljava/lang/Object;

    .line 1436
    .line 1437
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 1438
    .line 1439
    .line 1440
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1441
    .line 1442
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1443
    .line 1444
    .line 1445
    invoke-static {v1, v2, p0}, Lkotlinx/coroutines/flow/SharedFlowImpl;->collect$suspendImpl(Lkotlinx/coroutines/flow/SharedFlowImpl;Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)V

    .line 1446
    .line 1447
    .line 1448
    move-object v6, v0

    .line 1449
    :goto_5a8
    return-object v6

    .line 1450
    :pswitch_5a9
    sget-object v10, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 1451
    .line 1452
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1453
    .line 1454
    if-eqz v0, :cond_5ba

    .line 1455
    .line 1456
    if-ne v0, v8, :cond_5b5

    .line 1457
    .line 1458
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1459
    .line 1460
    .line 1461
    goto :goto_5db

    .line 1462
    :cond_5b5
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1463
    .line 1464
    .line 1465
    move-object v6, v9

    .line 1466
    goto :goto_5db

    .line 1467
    :cond_5ba
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1468
    .line 1469
    .line 1470
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 1471
    .line 1472
    check-cast v0, Lokhttp3/Cache$RealCacheRequest;

    .line 1473
    .line 1474
    iget-object v0, v0, Lokhttp3/Cache$RealCacheRequest;->cacheOut:Ljava/lang/Object;

    .line 1475
    .line 1476
    check-cast v0, Landroidx/compose/animation/core/Animatable;

    .line 1477
    .line 1478
    new-instance v1, Ljava/lang/Float;

    .line 1479
    .line 1480
    invoke-direct {v1, v2}, Ljava/lang/Float;-><init>(F)V

    .line 1481
    .line 1482
    .line 1483
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 1484
    .line 1485
    check-cast v2, Landroidx/compose/animation/core/AnimationSpec;

    .line 1486
    .line 1487
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1488
    .line 1489
    const/4 v3, 0x0

    .line 1490
    const/16 v5, 0xc

    .line 1491
    .line 1492
    move-object v4, p0

    .line 1493
    invoke-static/range {v0 .. v5}, Landroidx/compose/animation/core/Animatable;->animateTo$default(Landroidx/compose/animation/core/Animatable;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 1494
    .line 1495
    .line 1496
    move-result-object v0

    .line 1497
    if-ne v0, v10, :cond_5db

    .line 1498
    .line 1499
    move-object v6, v10

    .line 1500
    :cond_5db
    :goto_5db
    return-object v6

    .line 1501
    :pswitch_5dc
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 1502
    .line 1503
    iget-boolean v2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1504
    .line 1505
    if-eqz v2, :cond_5ed

    .line 1506
    .line 1507
    if-ne v2, v8, :cond_5e8

    .line 1508
    .line 1509
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1510
    .line 1511
    .line 1512
    goto :goto_611

    .line 1513
    :cond_5e8
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1514
    .line 1515
    .line 1516
    move-object v6, v9

    .line 1517
    goto :goto_611

    .line 1518
    :cond_5ed
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1519
    .line 1520
    .line 1521
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 1522
    .line 1523
    check-cast v2, Lkotlinx/coroutines/CoroutineScope;

    .line 1524
    .line 1525
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 1526
    .line 1527
    check-cast v3, Landroidx/compose/material/ripple/AndroidRippleNode;

    .line 1528
    .line 1529
    iget-object v5, v3, Landroidx/compose/material/ripple/AndroidRippleNode;->interactionSource:Landroidx/compose/foundation/interaction/MutableInteractionSourceImpl;

    .line 1530
    .line 1531
    iget-object v5, v5, Landroidx/compose/foundation/interaction/MutableInteractionSourceImpl;->interactions:Lkotlinx/coroutines/flow/SharedFlowImpl;

    .line 1532
    .line 1533
    new-instance v6, Landroidx/compose/material3/ThumbNode$onAttach$1$1;

    .line 1534
    .line 1535
    invoke-direct {v6, v1}, Landroidx/compose/material3/ThumbNode$onAttach$1$1;-><init>(B)V

    .line 1536
    .line 1537
    .line 1538
    iput-object v3, v6, Landroidx/compose/material3/ThumbNode$onAttach$1$1;->$pressCount:Ljava/lang/Object;

    .line 1539
    .line 1540
    iput-object v2, v6, Landroidx/compose/material3/ThumbNode$onAttach$1$1;->this$0:Ljava/lang/Object;

    .line 1541
    .line 1542
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 1543
    .line 1544
    .line 1545
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1546
    .line 1547
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1548
    .line 1549
    .line 1550
    invoke-static {v5, v6, p0}, Lkotlinx/coroutines/flow/SharedFlowImpl;->collect$suspendImpl(Lkotlinx/coroutines/flow/SharedFlowImpl;Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)V

    .line 1551
    .line 1552
    .line 1553
    move-object v6, v0

    .line 1554
    :goto_611
    return-object v6

    .line 1555
    :pswitch_612
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 1556
    .line 1557
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1558
    .line 1559
    if-eqz v1, :cond_623

    .line 1560
    .line 1561
    if-ne v1, v8, :cond_61e

    .line 1562
    .line 1563
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1564
    .line 1565
    .line 1566
    goto :goto_63c

    .line 1567
    :cond_61e
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1568
    .line 1569
    .line 1570
    move-object v6, v9

    .line 1571
    goto :goto_63c

    .line 1572
    :cond_623
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1573
    .line 1574
    .line 1575
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 1576
    .line 1577
    check-cast v1, Landroidx/compose/ui/platform/Clipboard;

    .line 1578
    .line 1579
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 1580
    .line 1581
    check-cast v2, Landroidx/compose/ui/text/AnnotatedString;

    .line 1582
    .line 1583
    invoke-static {v2}, Landroidx/compose/foundation/internal/ClipboardUtils;->toClipEntry(Landroidx/compose/ui/text/AnnotatedString;)Landroidx/compose/ui/platform/ClipEntry;

    .line 1584
    .line 1585
    .line 1586
    move-result-object v2

    .line 1587
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1588
    .line 1589
    check-cast v1, Landroidx/compose/ui/platform/AndroidClipboard;

    .line 1590
    .line 1591
    invoke-virtual {v1, v2}, Landroidx/compose/ui/platform/AndroidClipboard;->setClipEntry(Landroidx/compose/ui/platform/ClipEntry;)V

    .line 1592
    .line 1593
    .line 1594
    if-ne v6, v0, :cond_63c

    .line 1595
    .line 1596
    move-object v6, v0

    .line 1597
    :cond_63c
    :goto_63c
    return-object v6

    .line 1598
    :pswitch_63d
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 1599
    .line 1600
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1601
    .line 1602
    if-eqz v1, :cond_64e

    .line 1603
    .line 1604
    if-ne v1, v8, :cond_64a

    .line 1605
    .line 1606
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1607
    .line 1608
    .line 1609
    move-object v9, p1

    .line 1610
    goto :goto_666

    .line 1611
    :cond_64a
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1612
    .line 1613
    .line 1614
    goto :goto_666

    .line 1615
    :cond_64e
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1616
    .line 1617
    .line 1618
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 1619
    .line 1620
    check-cast v1, Landroid/view/textclassifier/TextClassifier;

    .line 1621
    .line 1622
    if-eqz v1, :cond_666

    .line 1623
    .line 1624
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 1625
    .line 1626
    check-cast v2, Lkotlin/jvm/functions/Function2;

    .line 1627
    .line 1628
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1629
    .line 1630
    invoke-interface {v2, v1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1631
    .line 1632
    .line 1633
    move-result-object v1

    .line 1634
    if-ne v1, v0, :cond_665

    .line 1635
    .line 1636
    move-object v9, v0

    .line 1637
    goto :goto_666

    .line 1638
    :cond_665
    move-object v9, v1

    .line 1639
    :cond_666
    :goto_666
    return-object v9

    .line 1640
    :pswitch_667
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 1641
    .line 1642
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1643
    .line 1644
    if-eqz v1, :cond_67a

    .line 1645
    .line 1646
    if-eq v1, v8, :cond_673

    .line 1647
    .line 1648
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1649
    .line 1650
    .line 1651
    goto :goto_68b

    .line 1652
    :cond_673
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1653
    .line 1654
    .line 1655
    invoke-static {}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m$3()V

    .line 1656
    .line 1657
    .line 1658
    goto :goto_68b

    .line 1659
    :cond_67a
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1660
    .line 1661
    .line 1662
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 1663
    .line 1664
    check-cast v1, Landroidx/compose/foundation/text/input/internal/LegacyAdaptingPlatformTextInputModifierNode;

    .line 1665
    .line 1666
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 1667
    .line 1668
    check-cast v2, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1;

    .line 1669
    .line 1670
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1671
    .line 1672
    invoke-static {v1, v2, p0}, Landroidx/compose/ui/platform/PlatformTextInputModifierNodeKt;->establishTextInputSession(Landroidx/compose/foundation/text/input/internal/LegacyAdaptingPlatformTextInputModifierNode;Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 1673
    .line 1674
    .line 1675
    move-object v9, v0

    .line 1676
    :goto_68b
    return-object v9

    .line 1677
    :pswitch_68c
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 1678
    .line 1679
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1680
    .line 1681
    if-eqz v1, :cond_69d

    .line 1682
    .line 1683
    if-ne v1, v8, :cond_698

    .line 1684
    .line 1685
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1686
    .line 1687
    .line 1688
    goto :goto_6bb

    .line 1689
    :cond_698
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1690
    .line 1691
    .line 1692
    move-object v6, v9

    .line 1693
    goto :goto_6bb

    .line 1694
    :cond_69d
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1695
    .line 1696
    .line 1697
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 1698
    .line 1699
    check-cast v1, Landroidx/compose/ui/input/pointer/PointerInputScope;

    .line 1700
    .line 1701
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 1702
    .line 1703
    check-cast v2, Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;

    .line 1704
    .line 1705
    new-instance v3, Landroidx/compose/foundation/text/CoreTextFieldKt$$ExternalSyntheticLambda5;

    .line 1706
    .line 1707
    invoke-direct {v3, v8}, Landroidx/compose/foundation/text/CoreTextFieldKt$$ExternalSyntheticLambda5;-><init>(B)V

    .line 1708
    .line 1709
    .line 1710
    iput-object v2, v3, Landroidx/compose/foundation/text/CoreTextFieldKt$$ExternalSyntheticLambda5;->f$0:Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;

    .line 1711
    .line 1712
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 1713
    .line 1714
    .line 1715
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1716
    .line 1717
    invoke-static {v1, v3, p0}, Landroidx/compose/foundation/gestures/TapGestureDetectorKt;->detectTapGestures$default(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1718
    .line 1719
    .line 1720
    move-result-object v1

    .line 1721
    if-ne v1, v0, :cond_6bb

    .line 1722
    .line 1723
    move-object v6, v0

    .line 1724
    :cond_6bb
    :goto_6bb
    return-object v6

    .line 1725
    :pswitch_6bc
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 1726
    .line 1727
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1728
    .line 1729
    if-eqz v1, :cond_6cd

    .line 1730
    .line 1731
    if-ne v1, v8, :cond_6c8

    .line 1732
    .line 1733
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1734
    .line 1735
    .line 1736
    goto :goto_6e1

    .line 1737
    :cond_6c8
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1738
    .line 1739
    .line 1740
    move-object v6, v9

    .line 1741
    goto :goto_6e1

    .line 1742
    :cond_6cd
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1743
    .line 1744
    .line 1745
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 1746
    .line 1747
    check-cast v1, Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;

    .line 1748
    .line 1749
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 1750
    .line 1751
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda2;

    .line 1752
    .line 1753
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1754
    .line 1755
    invoke-static {v1, v2, p0}, Landroidx/compose/ui/geometry/SizeKt;->bringIntoView(Landroidx/compose/ui/node/DelegatableNode;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 1756
    .line 1757
    .line 1758
    move-result-object v1

    .line 1759
    if-ne v1, v0, :cond_6e1

    .line 1760
    .line 1761
    move-object v6, v0

    .line 1762
    :cond_6e1
    :goto_6e1
    return-object v6

    .line 1763
    :pswitch_6e2
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 1764
    .line 1765
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1766
    .line 1767
    if-eqz v1, :cond_6f3

    .line 1768
    .line 1769
    if-ne v1, v8, :cond_6ee

    .line 1770
    .line 1771
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1772
    .line 1773
    .line 1774
    goto :goto_718

    .line 1775
    :cond_6ee
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1776
    .line 1777
    .line 1778
    move-object v6, v9

    .line 1779
    goto :goto_718

    .line 1780
    :cond_6f3
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1781
    .line 1782
    .line 1783
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 1784
    .line 1785
    check-cast v1, Landroidx/compose/foundation/gestures/DragEvent$DragStopped;

    .line 1786
    .line 1787
    iget-boolean v2, v1, Landroidx/compose/foundation/gestures/DragEvent$DragStopped;->isIndirectPointerEvent:Z

    .line 1788
    .line 1789
    if-eqz v2, :cond_701

    .line 1790
    .line 1791
    const/high16 v2, -0x40800000    # -1.0f

    .line 1792
    .line 1793
    goto :goto_703

    .line 1794
    :cond_701
    const/high16 v2, 0x3f800000    # 1.0f

    .line 1795
    .line 1796
    :goto_703
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 1797
    .line 1798
    check-cast v3, Landroidx/compose/foundation/gestures/ScrollableNode;

    .line 1799
    .line 1800
    iget-object v3, v3, Landroidx/compose/foundation/gestures/ScrollableNode;->scrollingLogic:Landroidx/compose/foundation/gestures/ScrollingLogic;

    .line 1801
    .line 1802
    iget-wide v9, v1, Landroidx/compose/foundation/gestures/DragEvent$DragStopped;->velocity:J

    .line 1803
    .line 1804
    invoke-static {v2, v9, v10}, Landroidx/compose/ui/unit/Velocity;->times-adjELrA(FJ)J

    .line 1805
    .line 1806
    .line 1807
    move-result-wide v1

    .line 1808
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1809
    .line 1810
    invoke-virtual {v3, v1, v2, v5, p0}, Landroidx/compose/foundation/gestures/ScrollingLogic;->onScrollStopped-BMRW4eQ(JZLkotlin/coroutines/jvm/internal/SuspendLambda;)Ljava/lang/Object;

    .line 1811
    .line 1812
    .line 1813
    move-result-object v1

    .line 1814
    if-ne v1, v0, :cond_718

    .line 1815
    .line 1816
    move-object v6, v0

    .line 1817
    :cond_718
    :goto_718
    return-object v6

    .line 1818
    :pswitch_719
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 1819
    .line 1820
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1821
    .line 1822
    if-eqz v1, :cond_72a

    .line 1823
    .line 1824
    if-ne v1, v8, :cond_725

    .line 1825
    .line 1826
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1827
    .line 1828
    .line 1829
    goto :goto_740

    .line 1830
    :cond_725
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1831
    .line 1832
    .line 1833
    move-object v6, v9

    .line 1834
    goto :goto_740

    .line 1835
    :cond_72a
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1836
    .line 1837
    .line 1838
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 1839
    .line 1840
    check-cast v1, Landroidx/compose/foundation/gestures/ScrollingLogic;

    .line 1841
    .line 1842
    sget-object v2, Landroidx/compose/foundation/MutatePriority;->UserInput:Landroidx/compose/foundation/MutatePriority;

    .line 1843
    .line 1844
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 1845
    .line 1846
    check-cast v3, Lkotlin/jvm/functions/Function2;

    .line 1847
    .line 1848
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1849
    .line 1850
    invoke-virtual {v1, v2, v3, p0}, Landroidx/compose/foundation/gestures/ScrollingLogic;->scroll(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 1851
    .line 1852
    .line 1853
    move-result-object v1

    .line 1854
    if-ne v1, v0, :cond_740

    .line 1855
    .line 1856
    move-object v6, v0

    .line 1857
    :cond_740
    :goto_740
    return-object v6

    .line 1858
    :pswitch_741
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 1859
    .line 1860
    iget-boolean v2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1861
    .line 1862
    if-eqz v2, :cond_759

    .line 1863
    .line 1864
    if-ne v2, v8, :cond_755

    .line 1865
    .line 1866
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 1867
    .line 1868
    move-object v1, v0

    .line 1869
    check-cast v1, Lkotlinx/coroutines/Job;

    .line 1870
    .line 1871
    :try_start_74e
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_751
    .catchall {:try_start_74e .. :try_end_751} :catchall_753

    .line 1872
    .line 1873
    .line 1874
    move-object v2, p1

    .line 1875
    goto :goto_779

    .line 1876
    :catchall_753
    move-exception v0

    .line 1877
    goto :goto_780

    .line 1878
    :cond_755
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1879
    .line 1880
    .line 1881
    goto :goto_77f

    .line 1882
    :cond_759
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1883
    .line 1884
    .line 1885
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 1886
    .line 1887
    check-cast v2, Lkotlinx/coroutines/CoroutineScope;

    .line 1888
    .line 1889
    new-instance v5, Landroidx/compose/material3/ThumbNode$onAttach$1;

    .line 1890
    .line 1891
    invoke-direct {v5, v3, v9}, Landroidx/compose/material3/ThumbNode$onAttach$1;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 1892
    .line 1893
    .line 1894
    invoke-static {v2, v9, v5, v1}, Lkotlinx/coroutines/DelayKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;I)Lkotlinx/coroutines/StandaloneCoroutine;

    .line 1895
    .line 1896
    .line 1897
    move-result-object v1

    .line 1898
    :try_start_769
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 1899
    .line 1900
    check-cast v2, Lkotlinx/coroutines/channels/BufferedChannel;

    .line 1901
    .line 1902
    iput-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 1903
    .line 1904
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1905
    .line 1906
    invoke-virtual {v2, p0}, Lkotlinx/coroutines/channels/BufferedChannel;->receive(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1907
    .line 1908
    .line 1909
    move-result-object v2

    .line 1910
    if-ne v2, v0, :cond_779

    .line 1911
    .line 1912
    move-object v9, v0

    .line 1913
    goto :goto_77f

    .line 1914
    :cond_779
    :goto_779
    check-cast v2, Landroidx/compose/foundation/gestures/MouseWheelScrollingLogic$MouseWheelScrollDelta;
    :try_end_77b
    .catchall {:try_start_769 .. :try_end_77b} :catchall_753

    .line 1915
    .line 1916
    invoke-interface {v1, v9}, Lkotlinx/coroutines/Job;->cancel(Ljava/util/concurrent/CancellationException;)V

    .line 1917
    .line 1918
    .line 1919
    move-object v9, v2

    .line 1920
    :goto_77f
    return-object v9

    .line 1921
    :goto_780
    invoke-interface {v1, v9}, Lkotlinx/coroutines/Job;->cancel(Ljava/util/concurrent/CancellationException;)V

    .line 1922
    .line 1923
    .line 1924
    throw v0

    .line 1925
    :pswitch_784
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 1926
    .line 1927
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1928
    .line 1929
    if-eqz v1, :cond_795

    .line 1930
    .line 1931
    if-ne v1, v8, :cond_790

    .line 1932
    .line 1933
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1934
    .line 1935
    .line 1936
    goto :goto_7a9

    .line 1937
    :cond_790
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1938
    .line 1939
    .line 1940
    move-object v6, v9

    .line 1941
    goto :goto_7a9

    .line 1942
    :cond_795
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1943
    .line 1944
    .line 1945
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 1946
    .line 1947
    check-cast v1, Landroidx/compose/foundation/interaction/MutableInteractionSourceImpl;

    .line 1948
    .line 1949
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 1950
    .line 1951
    check-cast v2, Landroidx/compose/foundation/interaction/HoverInteraction$Exit;

    .line 1952
    .line 1953
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1954
    .line 1955
    invoke-virtual {v1, v2, p0}, Landroidx/compose/foundation/interaction/MutableInteractionSourceImpl;->emit(Landroidx/compose/foundation/interaction/Interaction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1956
    .line 1957
    .line 1958
    move-result-object v1

    .line 1959
    if-ne v1, v0, :cond_7a9

    .line 1960
    .line 1961
    move-object v6, v0

    .line 1962
    :cond_7a9
    :goto_7a9
    return-object v6

    .line 1963
    :pswitch_7aa
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 1964
    .line 1965
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1966
    .line 1967
    if-eqz v1, :cond_7bb

    .line 1968
    .line 1969
    if-ne v1, v8, :cond_7b6

    .line 1970
    .line 1971
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1972
    .line 1973
    .line 1974
    goto :goto_7cf

    .line 1975
    :cond_7b6
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1976
    .line 1977
    .line 1978
    move-object v6, v9

    .line 1979
    goto :goto_7cf

    .line 1980
    :cond_7bb
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 1981
    .line 1982
    .line 1983
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 1984
    .line 1985
    check-cast v1, Landroidx/compose/foundation/interaction/MutableInteractionSourceImpl;

    .line 1986
    .line 1987
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 1988
    .line 1989
    check-cast v2, Landroidx/compose/foundation/interaction/HoverInteraction$Enter;

    .line 1990
    .line 1991
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 1992
    .line 1993
    invoke-virtual {v1, v2, p0}, Landroidx/compose/foundation/interaction/MutableInteractionSourceImpl;->emit(Landroidx/compose/foundation/interaction/Interaction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1994
    .line 1995
    .line 1996
    move-result-object v1

    .line 1997
    if-ne v1, v0, :cond_7cf

    .line 1998
    .line 1999
    move-object v6, v0

    .line 2000
    :cond_7cf
    :goto_7cf
    return-object v6

    .line 2001
    :pswitch_7d0
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 2002
    .line 2003
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 2004
    .line 2005
    if-eqz v1, :cond_7e1

    .line 2006
    .line 2007
    if-ne v1, v8, :cond_7dc

    .line 2008
    .line 2009
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 2010
    .line 2011
    .line 2012
    goto :goto_7fc

    .line 2013
    :cond_7dc
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2014
    .line 2015
    .line 2016
    move-object v6, v9

    .line 2017
    goto :goto_7fc

    .line 2018
    :cond_7e1
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 2019
    .line 2020
    .line 2021
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$lifecycle:Ljava/lang/Object;

    .line 2022
    .line 2023
    check-cast v1, Landroidx/lifecycle/Lifecycle;

    .line 2024
    .line 2025
    sget-object v2, Landroidx/lifecycle/Lifecycle$State;->DESTROYED:Landroidx/lifecycle/Lifecycle$State;

    .line 2026
    .line 2027
    new-instance v2, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$3;

    .line 2028
    .line 2029
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->$vm:Ljava/lang/Object;

    .line 2030
    .line 2031
    check-cast v3, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 2032
    .line 2033
    invoke-direct {v2, v3, v9, v8}, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$3;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/coroutines/Continuation;B)V

    .line 2034
    .line 2035
    .line 2036
    iput-boolean v8, p0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$3$1;->label:Z

    .line 2037
    .line 2038
    invoke-static {v1, v2, p0}, Landroidx/lifecycle/ViewModelKt;->repeatOnLifecycle(Landroidx/lifecycle/Lifecycle;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/jvm/internal/SuspendLambda;)Ljava/lang/Object;

    .line 2039
    .line 2040
    .line 2041
    move-result-object v1

    .line 2042
    if-ne v1, v0, :cond_7fc

    .line 2043
    .line 2044
    move-object v6, v0

    .line 2045
    :cond_7fc
    :goto_7fc
    return-object v6

    .line 2046
    nop

    .line 2047
    :pswitch_data_7fe
    .packed-switch 0x0
        :pswitch_7d0
        :pswitch_7aa
        :pswitch_784
        :pswitch_741
        :pswitch_719
        :pswitch_6e2
        :pswitch_6bc
        :pswitch_68c
        :pswitch_667
        :pswitch_63d
        :pswitch_612
        :pswitch_5dc
        :pswitch_5a9
        :pswitch_577
        :pswitch_539
        :pswitch_509
        :pswitch_4b4
        :pswitch_468
        :pswitch_435
        :pswitch_3f7
        :pswitch_38c
        :pswitch_366
        :pswitch_315
        :pswitch_2e9
        :pswitch_19c
        :pswitch_143
        :pswitch_101
        :pswitch_ce
        :pswitch_60
    .end packed-switch
.end method
