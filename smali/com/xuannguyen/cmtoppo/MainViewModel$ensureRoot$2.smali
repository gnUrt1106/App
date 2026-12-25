###### Class com.xuannguyen.cmtoppo.MainViewModel$ensureRoot$2 (com.xuannguyen.cmtoppo.MainViewModel$ensureRoot$2)
.class public final Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic $forEngineCancel:Z

.field public final synthetic $initial:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

.field public final synthetic $j:Ljava/io/File;

.field public final synthetic $targetProfile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

.field public J$0:J

.field public J$1:J

.field public synthetic L$0:Ljava/lang/Object;

.field public L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

.field public L$11:Ljava/lang/Object;

.field public L$13:Ljava/lang/String;

.field public L$14:Lcom/xuannguyen/cmtoppo/DeviceInfo;

.field public L$15:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public L$2:Lcom/xuannguyen/cmtoppo/core/JobStore;

.field public L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public L$4:Ljava/util/concurrent/atomic/AtomicLong;

.field public L$5:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public L$6:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public L$7:Lkotlinx/coroutines/Job;

.field public L$8:Ljava/lang/Object;

.field public L$9:Ljava/lang/Object;

.field public Z$0:Z

.field public label:B

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/MainViewModel;ZLjava/io/File;Lcom/xuannguyen/cmtoppo/core/IShellBridge;Lkotlin/coroutines/Continuation;)V
    .registers 7

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->$targetProfile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->$forEngineCancel:Z

    .line 6
    .line 7
    iput-object p4, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->$j:Ljava/io/File;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->$initial:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static final invokeSuspend$readProgress(Ljava/io/File;Ljava/util/concurrent/atomic/AtomicLong;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/xuannguyen/cmtoppo/MainViewModel;)V
    .registers 10

    .line 1
    monitor-enter p0

    .line 2
    :try_start_1
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 3
    .line 4
    .line 5
    move-result-wide v0
    :try_end_5
    .catchall {:try_start_1 .. :try_end_5} :catchall_6c

    .line 6
    const-wide/16 v2, 0x0

    .line 7
    .line 8
    cmp-long p1, v0, v2

    .line 9
    .line 10
    if-nez p1, :cond_d

    .line 11
    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :cond_d
    :try_start_d
    sget-object p1, Lcom/xuannguyen/cmtoppo/core/RootLog;->ansi:Lkotlin/text/Regex;

    .line 15
    .line 16
    iget-object p1, p2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 19
    .line 20
    invoke-interface {p1}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->rootLog()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    invoke-static {v0, v1, p1}, Lcom/xuannguyen/cmtoppo/core/RootLog;->current(JLjava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1
    :try_end_1e
    .catchall {:try_start_d .. :try_end_1e} :catchall_6c

    .line 31
    if-nez p1, :cond_22

    .line 32
    .line 33
    monitor-exit p0

    .line 34
    return-void

    .line 35
    :cond_22
    :try_start_22
    iget-object p2, p3, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 36
    .line 37
    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p2
    :try_end_28
    .catchall {:try_start_22 .. :try_end_28} :catchall_6c

    .line 41
    if-eqz p2, :cond_2c

    .line 42
    .line 43
    monitor-exit p0

    .line 44
    return-void

    .line 45
    :cond_2c
    :try_start_2c
    iput-object p1, p3, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 46
    .line 47
    invoke-static {p1}, Lcom/xuannguyen/cmtoppo/core/RootLog;->visibleLines(Ljava/lang/String;)Ljava/util/List;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    sget-object p3, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 52
    .line 53
    new-instance p3, Ljava/io/File;

    .line 54
    .line 55
    const-string v0, "root-live.log"

    .line 56
    .line 57
    invoke-direct {p3, p0, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-static {p3, p1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p4}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 64
    .line 65
    .line 66
    move-result p3

    .line 67
    const/4 p4, 0x0

    .line 68
    if-eqz p3, :cond_a9

    .line 69
    .line 70
    new-instance p3, Lkotlin/text/Regex;

    .line 71
    .line 72
    const-string v0, "CMT_ROOT_SETTLE remaining=([0-9]+)"

    .line 73
    .line 74
    invoke-direct {p3, v0}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-static {p3, p1}, Lkotlin/text/Regex;->findAll$default(Lkotlin/text/Regex;Ljava/lang/CharSequence;)Lkotlin/sequences/GeneratorSequence;

    .line 78
    .line 79
    .line 80
    move-result-object p3

    .line 81
    invoke-static {p3}, Lkotlin/sequences/SequencesKt;->lastOrNull(Lkotlin/sequences/Sequence;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p3

    .line 85
    check-cast p3, Lkotlin/text/MatcherMatchResult;

    .line 86
    .line 87
    if-eqz p3, :cond_6e

    .line 88
    .line 89
    invoke-virtual {p3}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object p3

    .line 93
    check-cast p3, Lkotlin/collections/ReversedListReadOnly;

    .line 94
    .line 95
    const/4 v0, 0x1

    .line 96
    invoke-virtual {p3, v0}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p3

    .line 100
    check-cast p3, Ljava/lang/String;

    .line 101
    .line 102
    if-eqz p3, :cond_6e

    .line 103
    .line 104
    invoke-static {p3}, Lkotlin/text/StringsKt__StringsJVMKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object p4

    .line 108
    goto :goto_6e

    .line 109
    :catchall_6c
    move-exception p1

    .line 110
    goto :goto_be

    .line 111
    :cond_6e
    :goto_6e
    const/4 p3, 0x0

    .line 112
    if-eqz p4, :cond_85

    .line 113
    .line 114
    const-string v0, "CMT_ROOT_SETTLE_DONE"

    .line 115
    .line 116
    invoke-static {p1, v0, p3}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-nez v0, :cond_85

    .line 121
    .line 122
    filled-new-array {p4}, [Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    const p3, 0x7f0b0681

    .line 127
    .line 128
    .line 129
    invoke-static {p3, p1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 130
    .line 131
    .line 132
    move-result-object p4

    .line 133
    goto :goto_a9

    .line 134
    :cond_85
    const-string p4, "CMT_ROOT_AGENT_READY"

    .line 135
    .line 136
    invoke-static {p1, p4, p3}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 137
    .line 138
    .line 139
    move-result p4

    .line 140
    if-nez p4, :cond_a0

    .line 141
    .line 142
    const-string p4, "CMT_ROOT_CHANNEL_READY"

    .line 143
    .line 144
    invoke-static {p1, p4, p3}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    if-eqz p1, :cond_96

    .line 149
    .line 150
    goto :goto_a0

    .line 151
    :cond_96
    new-array p1, p3, [Ljava/lang/Object;

    .line 152
    .line 153
    const p3, 0x7f0b067c

    .line 154
    .line 155
    .line 156
    invoke-static {p3, p1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 157
    .line 158
    .line 159
    move-result-object p4

    .line 160
    goto :goto_a9

    .line 161
    :cond_a0
    :goto_a0
    new-array p1, p3, [Ljava/lang/Object;

    .line 162
    .line 163
    const p3, 0x7f0b067d

    .line 164
    .line 165
    .line 166
    invoke-static {p3, p1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 167
    .line 168
    .line 169
    move-result-object p4

    .line 170
    :cond_a9
    :goto_a9
    new-instance p1, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda2;

    .line 171
    .line 172
    const/16 p3, 0xc

    .line 173
    .line 174
    invoke-direct {p1, p3}, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda2;-><init>(B)V

    .line 175
    .line 176
    .line 177
    iput-object p5, p1, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda2;->f$0:Ljava/lang/Object;

    .line 178
    .line 179
    iput-object p2, p1, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda2;->f$1:Ljava/lang/Object;

    .line 180
    .line 181
    iput-object p4, p1, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda2;->f$2:Ljava/lang/Object;

    .line 182
    .line 183
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p5, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->postMain(Lkotlin/jvm/functions/Function0;)V
    :try_end_bc
    .catchall {:try_start_2c .. :try_end_bc} :catchall_6c

    .line 187
    .line 188
    .line 189
    monitor-exit p0

    .line 190
    return-void

    .line 191
    :goto_be
    monitor-exit p0

    .line 192
    throw p1
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .registers 10

    .line 1
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;

    .line 2
    .line 3
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->$j:Ljava/io/File;

    .line 4
    .line 5
    iget-object v5, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->$initial:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->$targetProfile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 10
    .line 11
    iget-boolean v3, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->$forEngineCancel:Z

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/MainViewModel;ZLjava/io/File;Lcom/xuannguyen/cmtoppo/core/IShellBridge;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$0:Ljava/lang/Object;

    .line 18
    .line 19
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
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 53

    .line 1
    move-object/from16 v6, p0

    .line 2
    .line 3
    const-string v1, "v2_x9u_glo16_sim_sms"

    .line 4
    .line 5
    const-string v2, "CMT_ROOT_MANUAL_REQUIRED root="

    .line 6
    .line 7
    iget-object v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$0:Ljava/lang/Object;

    .line 8
    .line 9
    move-object v8, v0

    .line 10
    check-cast v8, Lkotlinx/coroutines/CoroutineScope;

    .line 11
    .line 12
    sget-object v13, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 13
    .line 14
    iget-byte v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->label:B

    .line 15
    .line 16
    sget-object v16, Lkotlin/collections/EmptyMap;->INSTANCE:Lkotlin/collections/EmptyMap;

    .line 17
    .line 18
    const-wide/16 v17, 0x3e8

    .line 19
    .line 20
    const-string v10, "CMT_ROOT_RESTART_REQUIRED"

    .line 21
    .line 22
    move-object/from16 v19, v10

    .line 23
    .line 24
    const/4 v12, 0x0

    .line 25
    iget-object v14, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->$initial:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 26
    .line 27
    const-string v15, "Check failed."

    .line 28
    .line 29
    iget-object v5, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->$targetProfile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 30
    .line 31
    move-object/from16 v23, v12

    .line 32
    .line 33
    iget-boolean v12, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->$forEngineCancel:Z

    .line 34
    .line 35
    move/from16 v24, v12

    .line 36
    .line 37
    iget-object v3, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->$j:Ljava/io/File;

    .line 38
    .line 39
    iget-object v11, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 40
    .line 41
    packed-switch v0, :pswitch_data_1260

    .line 42
    .line 43
    .line 44
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    return-object v23

    .line 50
    :pswitch_31
    iget-object v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$8:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v0, Ljava/lang/Throwable;

    .line 53
    .line 54
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto/16 :goto_124f

    .line 58
    .line 59
    :pswitch_3a
    iget-wide v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 60
    .line 61
    iget-wide v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 62
    .line 63
    iget-object v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$8:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v4, Ljava/lang/Throwable;

    .line 66
    .line 67
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    move-object v14, v13

    .line 71
    move-object v13, v11

    .line 72
    move-object v11, v14

    .line 73
    move-wide v14, v0

    .line 74
    move-object v0, v4

    .line 75
    const/4 v1, 0x0

    .line 76
    goto/16 :goto_120a

    .line 77
    .line 78
    :pswitch_4d
    iget-wide v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 79
    .line 80
    iget-wide v3, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 81
    .line 82
    iget-object v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$9:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v0, Ljava/util/Map;

    .line 85
    .line 86
    iget-object v5, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$8:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v5, Ljava/lang/Exception;

    .line 89
    .line 90
    iget-object v8, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 91
    .line 92
    :try_start_5b
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_5e
    .catchall {:try_start_5b .. :try_end_5e} :catchall_67

    .line 93
    .line 94
    .line 95
    move-object/from16 v23, v13

    .line 96
    .line 97
    move-object v13, v11

    .line 98
    move-object/from16 v11, v23

    .line 99
    .line 100
    move-object/from16 v23, v0

    .line 101
    .line 102
    goto/16 :goto_11c1

    .line 103
    .line 104
    :catchall_67
    move-exception v0

    .line 105
    move-object v14, v13

    .line 106
    move-object v13, v11

    .line 107
    move-object v11, v14

    .line 108
    :goto_6b
    move-wide v14, v1

    .line 109
    :goto_6c
    move-wide v2, v3

    .line 110
    :goto_6d
    const/4 v1, 0x0

    .line 111
    goto/16 :goto_11df

    .line 112
    .line 113
    :pswitch_70
    iget-wide v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 114
    .line 115
    iget-wide v3, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 116
    .line 117
    iget-object v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$9:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v0, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 120
    .line 121
    iget-object v5, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$8:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v5, Ljava/lang/Exception;

    .line 124
    .line 125
    iget-object v8, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 126
    .line 127
    iget-object v9, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 128
    .line 129
    iget-object v10, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 130
    .line 131
    :try_start_82
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_85
    .catchall {:try_start_82 .. :try_end_85} :catchall_8f

    .line 132
    .line 133
    .line 134
    move-object v14, v13

    .line 135
    move-object v13, v11

    .line 136
    move-object v11, v14

    .line 137
    move-wide v14, v1

    .line 138
    const/4 v1, 0x0

    .line 139
    move-object v2, v0

    .line 140
    move-object/from16 v0, p1

    .line 141
    .line 142
    goto/16 :goto_10c0

    .line 143
    .line 144
    :catchall_8f
    move-exception v0

    .line 145
    move-object/from16 v48, v13

    .line 146
    .line 147
    move-object v13, v11

    .line 148
    move-object/from16 v11, v48

    .line 149
    .line 150
    goto/16 :goto_1101

    .line 151
    .line 152
    :pswitch_97
    iget-object v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$8:Ljava/lang/Object;

    .line 153
    .line 154
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 155
    .line 156
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    return-object v0

    .line 160
    :pswitch_9f
    iget-wide v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 161
    .line 162
    iget-wide v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 163
    .line 164
    iget-object v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$8:Ljava/lang/Object;

    .line 165
    .line 166
    check-cast v4, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 167
    .line 168
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 169
    .line 170
    .line 171
    move-wide/from16 v48, v0

    .line 172
    .line 173
    move-object v0, v4

    .line 174
    move-wide v4, v2

    .line 175
    move-wide/from16 v2, v48

    .line 176
    .line 177
    move-object v1, v11

    .line 178
    move-object v11, v13

    .line 179
    const/4 v15, 0x0

    .line 180
    goto/16 :goto_feb

    .line 181
    .line 182
    :pswitch_b5
    iget-wide v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 183
    .line 184
    iget-wide v3, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 185
    .line 186
    iget-object v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$9:Ljava/lang/Object;

    .line 187
    .line 188
    check-cast v0, Lcom/xuannguyen/cmtoppo/UiText;

    .line 189
    .line 190
    iget-object v5, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 191
    .line 192
    iget-object v9, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 193
    .line 194
    iget-object v10, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 195
    .line 196
    :try_start_c3
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_c6
    .catch Ljava/lang/Exception; {:try_start_c3 .. :try_end_c6} :catch_d5
    .catchall {:try_start_c3 .. :try_end_c6} :catchall_cd

    .line 197
    .line 198
    .line 199
    move-object v14, v5

    .line 200
    move-wide v4, v3

    .line 201
    move-wide v2, v1

    .line 202
    move-object v1, v11

    .line 203
    move-object v11, v13

    .line 204
    goto/16 :goto_f8b

    .line 205
    .line 206
    :catchall_cd
    move-exception v0

    .line 207
    move-object v8, v13

    .line 208
    move-object v13, v11

    .line 209
    move-object v11, v8

    .line 210
    move-wide v14, v1

    .line 211
    move-wide v2, v3

    .line 212
    move-object v8, v5

    .line 213
    goto :goto_6d

    .line 214
    :catch_d5
    move-exception v0

    .line 215
    move-object v7, v13

    .line 216
    move-object v13, v11

    .line 217
    move-object v11, v7

    .line 218
    move-wide v14, v1

    .line 219
    move-object v7, v5

    .line 220
    :goto_db
    const/4 v1, 0x0

    .line 221
    :goto_dc
    move-object v5, v0

    .line 222
    goto/16 :goto_1069

    .line 223
    .line 224
    :pswitch_df
    iget-wide v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 225
    .line 226
    iget-wide v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 227
    .line 228
    iget-object v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$9:Ljava/lang/Object;

    .line 229
    .line 230
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 231
    .line 232
    iget-object v9, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 233
    .line 234
    iget-object v10, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 235
    .line 236
    iget-object v14, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 237
    .line 238
    :try_start_ed
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_f0
    .catch Ljava/lang/Exception; {:try_start_ed .. :try_end_f0} :catch_106
    .catchall {:try_start_ed .. :try_end_f0} :catchall_fd

    .line 239
    .line 240
    .line 241
    move-object/from16 p1, v3

    .line 242
    .line 243
    move-object v7, v9

    .line 244
    move-object v3, v14

    .line 245
    move-object/from16 v44, v15

    .line 246
    .line 247
    move/from16 v28, v24

    .line 248
    .line 249
    move-wide v14, v1

    .line 250
    move-object v2, v11

    .line 251
    move-object v1, v13

    .line 252
    goto/16 :goto_950

    .line 253
    .line 254
    :catchall_fd
    move-exception v0

    .line 255
    move-object v3, v13

    .line 256
    move-object v13, v11

    .line 257
    move-object v11, v3

    .line 258
    move-wide v14, v1

    .line 259
    move-wide v2, v4

    .line 260
    move-object v8, v9

    .line 261
    goto/16 :goto_6d

    .line 262
    .line 263
    :catch_106
    move-exception v0

    .line 264
    move-object v3, v13

    .line 265
    move-object v13, v11

    .line 266
    move-object v11, v3

    .line 267
    move-wide v3, v4

    .line 268
    move-object v7, v9

    .line 269
    move-object v9, v10

    .line 270
    move-object v10, v14

    .line 271
    move-object v5, v0

    .line 272
    move-wide v14, v1

    .line 273
    :goto_110
    const/4 v1, 0x0

    .line 274
    goto/16 :goto_1069

    .line 275
    .line 276
    :pswitch_113
    iget-wide v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 277
    .line 278
    iget-wide v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 279
    .line 280
    iget-object v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$11:Ljava/lang/Object;

    .line 281
    .line 282
    check-cast v0, Ljava/lang/Exception;

    .line 283
    .line 284
    iget-object v9, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$9:Ljava/lang/Object;

    .line 285
    .line 286
    check-cast v9, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 287
    .line 288
    iget-object v9, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 289
    .line 290
    iget-object v10, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$6:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 291
    .line 292
    iget-object v14, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$5:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 293
    .line 294
    iget-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$4:Ljava/util/concurrent/atomic/AtomicLong;

    .line 295
    .line 296
    iget-object v12, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 297
    .line 298
    iget-object v7, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 299
    .line 300
    :try_start_12b
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_12e
    .catchall {:try_start_12b .. :try_end_12e} :catchall_13e

    .line 301
    .line 302
    .line 303
    move-object/from16 p1, v3

    .line 304
    .line 305
    move-object v3, v13

    .line 306
    move-object/from16 v47, v19

    .line 307
    .line 308
    move-object v13, v12

    .line 309
    move-object v12, v9

    .line 310
    move-object/from16 v48, v11

    .line 311
    .line 312
    move-object v11, v10

    .line 313
    move-wide v9, v4

    .line 314
    move-wide v4, v1

    .line 315
    move-object/from16 v1, v48

    .line 316
    .line 317
    goto/16 :goto_d46

    .line 318
    .line 319
    :catchall_13e
    move-exception v0

    .line 320
    move-object/from16 v21, v12

    .line 321
    .line 322
    move-object/from16 v22, v14

    .line 323
    .line 324
    move-object/from16 v20, v15

    .line 325
    .line 326
    const/4 v15, 0x0

    .line 327
    move-object v12, v9

    .line 328
    move-object v14, v10

    .line 329
    move-wide v9, v4

    .line 330
    move-wide v4, v1

    .line 331
    move-object v1, v11

    .line 332
    move-object v11, v13

    .line 333
    :goto_14c
    move-object v2, v0

    .line 334
    goto/16 :goto_eb6

    .line 335
    .line 336
    :pswitch_14f
    iget-boolean v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->Z$0:Z

    .line 337
    .line 338
    iget-wide v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 339
    .line 340
    iget-wide v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 341
    .line 342
    iget-object v7, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$11:Ljava/lang/Object;

    .line 343
    .line 344
    check-cast v7, Ljava/lang/Exception;

    .line 345
    .line 346
    iget-object v9, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$9:Ljava/lang/Object;

    .line 347
    .line 348
    check-cast v9, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 349
    .line 350
    iget-object v9, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 351
    .line 352
    iget-object v10, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$6:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 353
    .line 354
    iget-object v14, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$5:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 355
    .line 356
    iget-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$4:Ljava/util/concurrent/atomic/AtomicLong;

    .line 357
    .line 358
    iget-object v12, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 359
    .line 360
    move-wide/from16 v23, v1

    .line 361
    .line 362
    iget-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 363
    .line 364
    :try_start_16b
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_16e
    .catchall {:try_start_16b .. :try_end_16e} :catchall_183

    .line 365
    .line 366
    .line 367
    move-object/from16 p1, v1

    .line 368
    .line 369
    move v1, v0

    .line 370
    move-object v0, v7

    .line 371
    move-object/from16 v7, p1

    .line 372
    .line 373
    move-object/from16 p1, v3

    .line 374
    .line 375
    move-object/from16 v22, v11

    .line 376
    .line 377
    move-object v3, v13

    .line 378
    move-object/from16 v47, v19

    .line 379
    .line 380
    move-object v11, v10

    .line 381
    move-object v13, v12

    .line 382
    move-object v12, v9

    .line 383
    move-wide v9, v4

    .line 384
    move-wide/from16 v4, v23

    .line 385
    .line 386
    goto/16 :goto_cf8

    .line 387
    .line 388
    :catchall_183
    move-exception v0

    .line 389
    move-object v2, v0

    .line 390
    move-object v7, v1

    .line 391
    move-object v1, v11

    .line 392
    move-object/from16 v21, v12

    .line 393
    .line 394
    move-object v11, v13

    .line 395
    move-object/from16 v22, v14

    .line 396
    .line 397
    move-object/from16 v20, v15

    .line 398
    .line 399
    const/4 v15, 0x0

    .line 400
    move-object v12, v9

    .line 401
    move-object v14, v10

    .line 402
    :goto_191
    move-wide v9, v4

    .line 403
    move-wide/from16 v4, v23

    .line 404
    .line 405
    goto/16 :goto_eb6

    .line 406
    .line 407
    :pswitch_196
    iget-boolean v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->Z$0:Z

    .line 408
    .line 409
    iget-wide v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 410
    .line 411
    iget-wide v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 412
    .line 413
    iget-object v7, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$14:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 414
    .line 415
    iget-object v9, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$13:Ljava/lang/String;

    .line 416
    .line 417
    iget-object v10, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$11:Ljava/lang/Object;

    .line 418
    .line 419
    check-cast v10, Ljava/lang/Exception;

    .line 420
    .line 421
    iget-object v12, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$9:Ljava/lang/Object;

    .line 422
    .line 423
    check-cast v12, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 424
    .line 425
    iget-object v12, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 426
    .line 427
    iget-object v14, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$6:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 428
    .line 429
    iget-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$5:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 430
    .line 431
    move-wide/from16 v23, v1

    .line 432
    .line 433
    iget-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$4:Ljava/util/concurrent/atomic/AtomicLong;

    .line 434
    .line 435
    iget-object v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 436
    .line 437
    move-object/from16 v21, v1

    .line 438
    .line 439
    iget-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$2:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 440
    .line 441
    move-object/from16 v25, v1

    .line 442
    .line 443
    iget-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 444
    .line 445
    :try_start_1bc
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_1bf
    .catchall {:try_start_1bc .. :try_end_1bf} :catchall_1d7

    .line 446
    .line 447
    .line 448
    move-object/from16 v37, v2

    .line 449
    .line 450
    move-object/from16 p1, v3

    .line 451
    .line 452
    move-object/from16 v34, v9

    .line 453
    .line 454
    move-object v2, v11

    .line 455
    move-object v3, v13

    .line 456
    move-object/from16 v39, v14

    .line 457
    .line 458
    move-object/from16 v38, v15

    .line 459
    .line 460
    move-object/from16 v47, v19

    .line 461
    .line 462
    move-object/from16 v35, v21

    .line 463
    .line 464
    move-object/from16 v32, v25

    .line 465
    .line 466
    move-object v14, v10

    .line 467
    move-wide v9, v4

    .line 468
    move-wide/from16 v4, v23

    .line 469
    .line 470
    goto/16 :goto_c57

    .line 471
    .line 472
    :catchall_1d7
    move-exception v0

    .line 473
    move-object v7, v1

    .line 474
    move-wide v9, v4

    .line 475
    move-object v1, v11

    .line 476
    move-object v11, v13

    .line 477
    move-object/from16 v22, v15

    .line 478
    .line 479
    move-object/from16 v20, v21

    .line 480
    .line 481
    move-wide/from16 v4, v23

    .line 482
    .line 483
    const/4 v15, 0x0

    .line 484
    move-object/from16 v21, v2

    .line 485
    .line 486
    goto/16 :goto_14c

    .line 487
    .line 488
    :pswitch_1e7
    iget-boolean v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->Z$0:Z

    .line 489
    .line 490
    iget-wide v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 491
    .line 492
    iget-wide v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 493
    .line 494
    iget-object v7, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$13:Ljava/lang/String;

    .line 495
    .line 496
    iget-object v9, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$11:Ljava/lang/Object;

    .line 497
    .line 498
    check-cast v9, Ljava/lang/Exception;

    .line 499
    .line 500
    iget-object v10, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$9:Ljava/lang/Object;

    .line 501
    .line 502
    check-cast v10, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 503
    .line 504
    iget-object v10, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 505
    .line 506
    iget-object v12, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$6:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 507
    .line 508
    iget-object v14, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$5:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 509
    .line 510
    iget-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$4:Ljava/util/concurrent/atomic/AtomicLong;

    .line 511
    .line 512
    move-wide/from16 v23, v1

    .line 513
    .line 514
    iget-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 515
    .line 516
    iget-object v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$2:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 517
    .line 518
    move-object/from16 v21, v1

    .line 519
    .line 520
    iget-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 521
    .line 522
    :try_start_209
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_20c
    .catchall {:try_start_209 .. :try_end_20c} :catchall_226

    .line 523
    .line 524
    .line 525
    move-object/from16 v32, v13

    .line 526
    .line 527
    move-object/from16 v47, v19

    .line 528
    .line 529
    move-object/from16 v19, p1

    .line 530
    .line 531
    move-object v13, v2

    .line 532
    move-object/from16 p1, v3

    .line 533
    .line 534
    move-object v2, v11

    .line 535
    move-object v11, v14

    .line 536
    move-object v3, v15

    .line 537
    move-object/from16 v15, v21

    .line 538
    .line 539
    move-wide/from16 v21, v23

    .line 540
    .line 541
    move-object v14, v9

    .line 542
    move-object/from16 v48, v7

    .line 543
    .line 544
    move-object v7, v1

    .line 545
    move-object v1, v10

    .line 546
    move-wide v9, v4

    .line 547
    move-object/from16 v5, v48

    .line 548
    .line 549
    goto/16 :goto_be8

    .line 550
    .line 551
    :catchall_226
    move-exception v0

    .line 552
    move-object v2, v0

    .line 553
    move-object v7, v1

    .line 554
    move-object v1, v11

    .line 555
    move-object v11, v13

    .line 556
    move-object/from16 v22, v14

    .line 557
    .line 558
    move-object/from16 v20, v15

    .line 559
    .line 560
    const/4 v15, 0x0

    .line 561
    move-object v14, v12

    .line 562
    move-object v12, v10

    .line 563
    goto/16 :goto_191

    .line 564
    .line 565
    :pswitch_234
    iget-boolean v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->Z$0:Z

    .line 566
    .line 567
    iget-wide v9, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 568
    .line 569
    move-object/from16 v31, v5

    .line 570
    .line 571
    iget-wide v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 572
    .line 573
    iget-object v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$15:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 574
    .line 575
    iget-object v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$14:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 576
    .line 577
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 578
    .line 579
    iget-object v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$11:Ljava/lang/Object;

    .line 580
    .line 581
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 582
    .line 583
    iget-object v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$9:Ljava/lang/Object;

    .line 584
    .line 585
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 586
    .line 587
    iget-object v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 588
    .line 589
    iget-object v7, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$6:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 590
    .line 591
    iget-object v14, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$5:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 592
    .line 593
    iget-object v12, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$4:Ljava/util/concurrent/atomic/AtomicLong;

    .line 594
    .line 595
    move/from16 v23, v1

    .line 596
    .line 597
    iget-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 598
    .line 599
    move-object/from16 v32, v1

    .line 600
    .line 601
    iget-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$2:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 602
    .line 603
    move-object/from16 v33, v1

    .line 604
    .line 605
    iget-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 606
    .line 607
    :try_start_25e
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_261
    .catch Ljava/lang/Exception; {:try_start_25e .. :try_end_261} :catch_291
    .catchall {:try_start_25e .. :try_end_261} :catchall_27c

    .line 608
    .line 609
    .line 610
    move-object/from16 v25, v11

    .line 611
    .line 612
    move-object/from16 v26, v12

    .line 613
    .line 614
    move-object/from16 v44, v15

    .line 615
    .line 616
    move-object/from16 v47, v19

    .line 617
    .line 618
    move/from16 v28, v24

    .line 619
    .line 620
    move-object/from16 v12, v32

    .line 621
    .line 622
    move-object/from16 v48, v0

    .line 623
    .line 624
    move-object/from16 v0, p1

    .line 625
    .line 626
    move-object/from16 p1, v3

    .line 627
    .line 628
    move-object v3, v14

    .line 629
    move-wide v14, v9

    .line 630
    move-object/from16 v10, v48

    .line 631
    .line 632
    move-object v9, v7

    .line 633
    move-object v7, v1

    .line 634
    move-object v1, v13

    .line 635
    goto/16 :goto_804

    .line 636
    .line 637
    :catchall_27c
    move-exception v0

    .line 638
    move-wide/from16 v20, v9

    .line 639
    .line 640
    move-wide v9, v4

    .line 641
    move-wide/from16 v4, v20

    .line 642
    .line 643
    move-object/from16 v20, v12

    .line 644
    .line 645
    move-object/from16 v22, v14

    .line 646
    .line 647
    move-object/from16 v21, v32

    .line 648
    .line 649
    const/4 v15, 0x0

    .line 650
    move-object v12, v2

    .line 651
    move-object v14, v7

    .line 652
    move-object v2, v0

    .line 653
    :goto_28c
    move-object v7, v1

    .line 654
    move-object v1, v11

    .line 655
    move-object v11, v13

    .line 656
    goto/16 :goto_eb6

    .line 657
    .line 658
    :catch_291
    move-exception v0

    .line 659
    move-wide/from16 v48, v9

    .line 660
    .line 661
    move-object v9, v1

    .line 662
    move-object v1, v14

    .line 663
    move-wide/from16 v14, v48

    .line 664
    .line 665
    move-object/from16 p1, v3

    .line 666
    .line 667
    move-object v10, v7

    .line 668
    move-object/from16 v47, v19

    .line 669
    .line 670
    move/from16 v28, v24

    .line 671
    .line 672
    move-object/from16 v3, v32

    .line 673
    .line 674
    move-object v7, v2

    .line 675
    move-object v2, v11

    .line 676
    move-object/from16 v19, v12

    .line 677
    .line 678
    move-object/from16 v32, v13

    .line 679
    .line 680
    move-object/from16 v13, v33

    .line 681
    .line 682
    move-wide v11, v4

    .line 683
    move/from16 v5, v23

    .line 684
    .line 685
    move-object v4, v0

    .line 686
    goto/16 :goto_b27

    .line 687
    .line 688
    :pswitch_2af
    move-object/from16 v31, v5

    .line 689
    .line 690
    iget-boolean v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->Z$0:Z

    .line 691
    .line 692
    iget-wide v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 693
    .line 694
    iget-wide v9, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 695
    .line 696
    iget-object v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$13:Ljava/lang/String;

    .line 697
    .line 698
    iget-object v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$11:Ljava/lang/Object;

    .line 699
    .line 700
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 701
    .line 702
    iget-object v7, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$9:Ljava/lang/Object;

    .line 703
    .line 704
    check-cast v7, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 705
    .line 706
    iget-object v7, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 707
    .line 708
    iget-object v12, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$6:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 709
    .line 710
    move/from16 v23, v1

    .line 711
    .line 712
    iget-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$5:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 713
    .line 714
    move-object/from16 v32, v1

    .line 715
    .line 716
    iget-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$4:Ljava/util/concurrent/atomic/AtomicLong;

    .line 717
    .line 718
    move-object/from16 v33, v1

    .line 719
    .line 720
    iget-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 721
    .line 722
    move-object/from16 v34, v1

    .line 723
    .line 724
    iget-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$2:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 725
    .line 726
    move-object/from16 v35, v1

    .line 727
    .line 728
    iget-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 729
    .line 730
    :try_start_2d9
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_2dc
    .catch Ljava/lang/Exception; {:try_start_2d9 .. :try_end_2dc} :catch_316
    .catchall {:try_start_2d9 .. :try_end_2dc} :catchall_309

    .line 731
    .line 732
    .line 733
    move-object/from16 v25, v11

    .line 734
    .line 735
    move-object/from16 v44, v15

    .line 736
    .line 737
    move-object/from16 v47, v19

    .line 738
    .line 739
    move/from16 v28, v24

    .line 740
    .line 741
    move-object/from16 v19, v2

    .line 742
    .line 743
    move-object/from16 v2, v33

    .line 744
    .line 745
    move-object/from16 v48, v0

    .line 746
    .line 747
    move-object/from16 v0, p1

    .line 748
    .line 749
    move-object/from16 p1, v3

    .line 750
    .line 751
    move-object v3, v7

    .line 752
    move-object/from16 v7, v32

    .line 753
    .line 754
    move-object/from16 v32, v13

    .line 755
    .line 756
    move-object/from16 v13, v35

    .line 757
    .line 758
    move-wide/from16 v49, v4

    .line 759
    .line 760
    move-object/from16 v5, v48

    .line 761
    .line 762
    move-object v4, v1

    .line 763
    move/from16 v1, v23

    .line 764
    .line 765
    move-object/from16 v23, v14

    .line 766
    .line 767
    move-wide/from16 v14, v49

    .line 768
    .line 769
    move-wide/from16 v48, v9

    .line 770
    .line 771
    move-object v9, v12

    .line 772
    move-wide/from16 v11, v48

    .line 773
    .line 774
    move-object/from16 v10, v34

    .line 775
    .line 776
    goto/16 :goto_79c

    .line 777
    .line 778
    :catchall_309
    move-exception v0

    .line 779
    move-object v2, v0

    .line 780
    move-object v14, v12

    .line 781
    move-object/from16 v22, v32

    .line 782
    .line 783
    move-object/from16 v20, v33

    .line 784
    .line 785
    move-object/from16 v21, v34

    .line 786
    .line 787
    const/4 v15, 0x0

    .line 788
    move-object v12, v7

    .line 789
    goto/16 :goto_28c

    .line 790
    .line 791
    :catch_316
    move-exception v0

    .line 792
    move-object/from16 p1, v3

    .line 793
    .line 794
    move-wide v14, v4

    .line 795
    move-object v2, v11

    .line 796
    move-object/from16 v47, v19

    .line 797
    .line 798
    move/from16 v5, v23

    .line 799
    .line 800
    move/from16 v28, v24

    .line 801
    .line 802
    move-object/from16 v19, v33

    .line 803
    .line 804
    move-object/from16 v3, v34

    .line 805
    .line 806
    move-object v4, v0

    .line 807
    move-wide/from16 v48, v9

    .line 808
    .line 809
    move-object v9, v1

    .line 810
    move-object v10, v12

    .line 811
    move-object/from16 v1, v32

    .line 812
    .line 813
    move-wide/from16 v11, v48

    .line 814
    .line 815
    move-object/from16 v32, v13

    .line 816
    .line 817
    move-object/from16 v13, v35

    .line 818
    .line 819
    goto/16 :goto_b27

    .line 820
    .line 821
    :pswitch_334
    move-object/from16 v31, v5

    .line 822
    .line 823
    iget-boolean v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->Z$0:Z

    .line 824
    .line 825
    iget-wide v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 826
    .line 827
    iget-wide v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 828
    .line 829
    iget-object v7, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$9:Ljava/lang/Object;

    .line 830
    .line 831
    check-cast v7, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 832
    .line 833
    iget-object v7, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 834
    .line 835
    iget-object v9, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$6:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 836
    .line 837
    iget-object v10, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$5:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 838
    .line 839
    iget-object v12, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$4:Ljava/util/concurrent/atomic/AtomicLong;

    .line 840
    .line 841
    move-wide/from16 v32, v1

    .line 842
    .line 843
    iget-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 844
    .line 845
    iget-object v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$2:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 846
    .line 847
    move-object/from16 v23, v1

    .line 848
    .line 849
    iget-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 850
    .line 851
    :try_start_352
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_355
    .catch Ljava/lang/Exception; {:try_start_352 .. :try_end_355} :catch_372
    .catchall {:try_start_352 .. :try_end_355} :catchall_368

    .line 852
    .line 853
    .line 854
    move-object/from16 v35, v1

    .line 855
    .line 856
    move-wide/from16 v45, v4

    .line 857
    .line 858
    move-object v5, v9

    .line 859
    move-object v1, v13

    .line 860
    move-object/from16 v44, v15

    .line 861
    .line 862
    move-object/from16 v9, v23

    .line 863
    .line 864
    move v13, v0

    .line 865
    move-object v4, v3

    .line 866
    move-object v3, v7

    .line 867
    move-object/from16 v23, v14

    .line 868
    .line 869
    move-wide/from16 v14, v32

    .line 870
    .line 871
    goto/16 :goto_6d5

    .line 872
    .line 873
    :catchall_368
    move-exception v0

    .line 874
    move-object v1, v13

    .line 875
    move-object v13, v11

    .line 876
    move-object v11, v1

    .line 877
    move-wide v2, v4

    .line 878
    move-object v8, v7

    .line 879
    move-wide/from16 v14, v32

    .line 880
    .line 881
    goto/16 :goto_6d

    .line 882
    .line 883
    :catch_372
    move-exception v0

    .line 884
    move-object v3, v13

    .line 885
    move-object v13, v11

    .line 886
    move-object v11, v3

    .line 887
    move-object v10, v1

    .line 888
    move-wide v3, v4

    .line 889
    move-object/from16 v9, v23

    .line 890
    .line 891
    move-wide/from16 v14, v32

    .line 892
    .line 893
    goto/16 :goto_db

    .line 894
    .line 895
    :pswitch_37e
    move-object/from16 v31, v5

    .line 896
    .line 897
    iget-wide v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 898
    .line 899
    iget-object v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 900
    .line 901
    iget-object v7, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$2:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 902
    .line 903
    iget-object v12, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 904
    .line 905
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 906
    .line 907
    .line 908
    move-object/from16 v40, v0

    .line 909
    .line 910
    move-object/from16 v29, v1

    .line 911
    .line 912
    move-object v1, v12

    .line 913
    move-object/from16 v23, v14

    .line 914
    .line 915
    const/16 v14, 0x9

    .line 916
    .line 917
    const-wide/16 v32, 0x0

    .line 918
    .line 919
    goto/16 :goto_46c

    .line 920
    .line 921
    :pswitch_398
    move-object/from16 v31, v5

    .line 922
    .line 923
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 924
    .line 925
    .line 926
    if-nez v31, :cond_3a6

    .line 927
    .line 928
    invoke-virtual {v11}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 929
    .line 930
    .line 931
    move-result-object v0

    .line 932
    move-object/from16 v33, v0

    .line 933
    .line 934
    goto :goto_3a8

    .line 935
    :cond_3a6
    move-object/from16 v33, v31

    .line 936
    .line 937
    :goto_3a8
    if-eqz v24, :cond_3fa

    .line 938
    .line 939
    invoke-virtual {v11}, Lcom/xuannguyen/cmtoppo/MainViewModel;->currentSessionView$app()Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 940
    .line 941
    .line 942
    move-result-object v0

    .line 943
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->disk:Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 944
    .line 945
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->engineResume:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    .line 946
    .line 947
    invoke-virtual {v11}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getInfo()Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 948
    .line 949
    .line 950
    move-result-object v4

    .line 951
    iget-object v4, v4, Lcom/xuannguyen/cmtoppo/DeviceInfo;->slot:Ljava/lang/String;

    .line 952
    .line 953
    invoke-virtual/range {v33 .. v33}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 954
    .line 955
    .line 956
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 957
    .line 958
    .line 959
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 960
    .line 961
    .line 962
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 963
    .line 964
    .line 965
    sget-object v5, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 966
    .line 967
    new-instance v32, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;

    .line 968
    .line 969
    const/16 v41, 0x0

    .line 970
    .line 971
    const/16 v42, 0xfec

    .line 972
    .line 973
    const/16 v35, 0x0

    .line 974
    .line 975
    const/16 v36, 0x0

    .line 976
    .line 977
    const-string v37, ""

    .line 978
    .line 979
    const/16 v38, 0x0

    .line 980
    .line 981
    const/16 v39, 0x0

    .line 982
    .line 983
    const/16 v40, 0x0

    .line 984
    .line 985
    move-object/from16 v34, v4

    .line 986
    .line 987
    invoke-direct/range {v32 .. v42}, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/WorkerObservation;ZLjava/lang/Boolean;Lorg/json/JSONObject;I)V

    .line 988
    .line 989
    .line 990
    move-object/from16 v7, v32

    .line 991
    .line 992
    move-object/from16 v4, v33

    .line 993
    .line 994
    move-object/from16 v5, v34

    .line 995
    .line 996
    invoke-static {v3}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 997
    .line 998
    .line 999
    move-result-object v12

    .line 1000
    invoke-static {v12, v7}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->project(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Lcom/xuannguyen/cmtoppo/core/LedgerQuery;)Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;

    .line 1001
    .line 1002
    .line 1003
    move-result-object v7

    .line 1004
    invoke-static {v7}, Lkotlin/UnsignedKt;->getFacts(Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 1005
    .line 1006
    .line 1007
    move-result-object v7

    .line 1008
    invoke-static {v7, v4, v0, v5}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->evaluateCanCancelEngine(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/core/EngineResume;Ljava/lang/String;)Z

    .line 1009
    .line 1010
    .line 1011
    move-result v0

    .line 1012
    if-eqz v0, :cond_3f6

    .line 1013
    .line 1014
    goto :goto_418

    .line 1015
    :cond_3f6
    invoke-static {v15}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1016
    .line 1017
    .line 1018
    return-object v23

    .line 1019
    :cond_3fa
    move-object/from16 v4, v33

    .line 1020
    .line 1021
    invoke-virtual {v11, v4, v3}, Lcom/xuannguyen/cmtoppo/MainViewModel;->isVivoUePreKSuccessReboot(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z

    .line 1022
    .line 1023
    .line 1024
    move-result v0

    .line 1025
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1026
    .line 1027
    .line 1028
    sget-object v5, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 1029
    .line 1030
    invoke-static {v3}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 1031
    .line 1032
    .line 1033
    move-result-object v5

    .line 1034
    invoke-static {v5}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->isOemEngineOwned$default(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;)Z

    .line 1035
    .line 1036
    .line 1037
    move-result v5

    .line 1038
    if-eqz v5, :cond_418

    .line 1039
    .line 1040
    if-eqz v0, :cond_412

    .line 1041
    .line 1042
    goto :goto_418

    .line 1043
    :cond_412
    const-string v0, "engine_owned_session"

    .line 1044
    .line 1045
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1046
    .line 1047
    .line 1048
    return-object v23

    .line 1049
    :cond_418
    :goto_418
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 1050
    .line 1051
    invoke-virtual {v3}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 1052
    .line 1053
    .line 1054
    move-result-object v5

    .line 1055
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1056
    .line 1057
    .line 1058
    invoke-direct {v0, v4, v5}, Lcom/xuannguyen/cmtoppo/core/JobStore;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)V

    .line 1059
    .line 1060
    .line 1061
    new-instance v5, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1062
    .line 1063
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 1064
    .line 1065
    .line 1066
    iput-object v14, v5, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1067
    .line 1068
    const-wide/16 v32, 0x0

    .line 1069
    .line 1070
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 1071
    .line 1072
    .line 1073
    move-result-wide v9

    .line 1074
    invoke-virtual {v11, v4, v3}, Lcom/xuannguyen/cmtoppo/MainViewModel;->pinnedMinUptimeFor(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Ljava/lang/Long;

    .line 1075
    .line 1076
    .line 1077
    move-result-object v7

    .line 1078
    invoke-static {v9, v10, v4, v7}, Lcom/xuannguyen/cmtoppo/DeviceKt;->remainingBootWait(JLcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/Long;)J

    .line 1079
    .line 1080
    .line 1081
    move-result-wide v9

    .line 1082
    cmp-long v7, v9, v32

    .line 1083
    .line 1084
    if-nez v7, :cond_1250

    .line 1085
    .line 1086
    sget-object v7, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 1087
    .line 1088
    sget-object v7, Lkotlinx/coroutines/internal/MainDispatcherLoader;->dispatcher:Lkotlinx/coroutines/android/HandlerContext;

    .line 1089
    .line 1090
    invoke-virtual {v7}, Lkotlinx/coroutines/android/HandlerContext;->getImmediate()Lkotlinx/coroutines/android/HandlerContext;

    .line 1091
    .line 1092
    .line 1093
    move-result-object v7

    .line 1094
    new-instance v12, Lcom/xuannguyen/cmtoppo/MainViewModel$reboot$2$1;

    .line 1095
    .line 1096
    move-object/from16 v29, v1

    .line 1097
    .line 1098
    move-object/from16 v23, v14

    .line 1099
    .line 1100
    const/4 v1, 0x0

    .line 1101
    const/16 v14, 0x9

    .line 1102
    .line 1103
    invoke-direct {v12, v11, v1, v14}, Lcom/xuannguyen/cmtoppo/MainViewModel$reboot$2$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/coroutines/Continuation;B)V

    .line 1104
    .line 1105
    .line 1106
    iput-object v8, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$0:Ljava/lang/Object;

    .line 1107
    .line 1108
    iput-object v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 1109
    .line 1110
    iput-object v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$2:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 1111
    .line 1112
    iput-object v5, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1113
    .line 1114
    iput-wide v9, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 1115
    .line 1116
    const/4 v1, 0x1

    .line 1117
    iput-byte v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->label:B

    .line 1118
    .line 1119
    invoke-static {v7, v12, v6}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1120
    .line 1121
    .line 1122
    move-result-object v1

    .line 1123
    if-ne v1, v13, :cond_467

    .line 1124
    .line 1125
    move-object v11, v13

    .line 1126
    goto/16 :goto_124e

    .line 1127
    .line 1128
    :cond_467
    move-object v7, v0

    .line 1129
    move-object v1, v4

    .line 1130
    move-object/from16 v40, v5

    .line 1131
    .line 1132
    move-wide v4, v9

    .line 1133
    :goto_46c
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 1134
    .line 1135
    .line 1136
    move-result-wide v35

    .line 1137
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimUpgrade()Z

    .line 1138
    .line 1139
    .line 1140
    move-result v0

    .line 1141
    if-eqz v0, :cond_480

    .line 1142
    .line 1143
    :try_start_476
    const-string v0, "SIM_STAGE stage=root outcome=begin"

    .line 1144
    .line 1145
    invoke-virtual {v11, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V
    :try_end_47b
    .catchall {:try_start_476 .. :try_end_47b} :catchall_47c

    .line 1146
    .line 1147
    .line 1148
    goto :goto_480

    .line 1149
    :catchall_47c
    move-exception v0

    .line 1150
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 1151
    .line 1152
    .line 1153
    :cond_480
    :goto_480
    new-instance v9, Ljava/util/concurrent/atomic/AtomicLong;

    .line 1154
    .line 1155
    move-object/from16 v44, v15

    .line 1156
    .line 1157
    move-wide/from16 v14, v32

    .line 1158
    .line 1159
    invoke-direct {v9, v14, v15}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    .line 1160
    .line 1161
    .line 1162
    new-instance v10, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1163
    .line 1164
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 1165
    .line 1166
    .line 1167
    const-string v0, ""

    .line 1168
    .line 1169
    iput-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1170
    .line 1171
    new-instance v12, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 1172
    .line 1173
    const/4 v14, 0x0

    .line 1174
    invoke-direct {v12, v14}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 1175
    .line 1176
    .line 1177
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()V

    .line 1178
    .line 1179
    .line 1180
    sget-object v0, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 1181
    .line 1182
    new-instance v34, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$monitor$1;

    .line 1183
    .line 1184
    iget-object v14, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->$j:Ljava/io/File;

    .line 1185
    .line 1186
    const/16 v43, 0x0

    .line 1187
    .line 1188
    iget-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 1189
    .line 1190
    move-object/from16 v39, v9

    .line 1191
    .line 1192
    move-object/from16 v41, v10

    .line 1193
    .line 1194
    move-object/from16 v42, v12

    .line 1195
    .line 1196
    move-object/from16 v38, v14

    .line 1197
    .line 1198
    move-object/from16 v37, v15

    .line 1199
    .line 1200
    invoke-direct/range {v34 .. v43}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$monitor$1;-><init>(JLcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Ljava/util/concurrent/atomic/AtomicLong;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/util/concurrent/atomic/AtomicBoolean;Lkotlin/coroutines/Continuation;)V

    .line 1201
    .line 1202
    .line 1203
    move-object/from16 v32, v13

    .line 1204
    .line 1205
    move-object/from16 v14, v34

    .line 1206
    .line 1207
    move-object/from16 v10, v39

    .line 1208
    .line 1209
    move-object/from16 v9, v40

    .line 1210
    .line 1211
    move-object/from16 v12, v41

    .line 1212
    .line 1213
    move-object/from16 v13, v42

    .line 1214
    .line 1215
    const/4 v15, 0x2

    .line 1216
    invoke-static {v8, v0, v14, v15}, Lkotlinx/coroutines/DelayKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;I)Lkotlinx/coroutines/StandaloneCoroutine;

    .line 1217
    .line 1218
    .line 1219
    move-result-object v14

    .line 1220
    if-eqz v24, :cond_4e7

    .line 1221
    .line 1222
    :try_start_4c5
    iget-object v0, v9, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1223
    .line 1224
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 1225
    .line 1226
    invoke-interface {v0}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->rootAvailable()Z

    .line 1227
    .line 1228
    .line 1229
    move-result v0
    :try_end_4cd
    .catchall {:try_start_4c5 .. :try_end_4cd} :catchall_4e3

    .line 1230
    if-eqz v0, :cond_4d7

    .line 1231
    .line 1232
    :try_start_4cf
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_4d1
    .catchall {:try_start_4cf .. :try_end_4d1} :catchall_4d2

    .line 1233
    .line 1234
    goto :goto_50b

    .line 1235
    :catchall_4d2
    move-exception v0

    .line 1236
    :goto_4d3
    const v15, 0x7f0b0127

    .line 1237
    .line 1238
    .line 1239
    goto :goto_507

    .line 1240
    :cond_4d7
    :try_start_4d7
    new-instance v0, Ljava/lang/IllegalStateException;
    :try_end_4d9
    .catchall {:try_start_4d7 .. :try_end_4d9} :catchall_4e3

    .line 1241
    .line 1242
    move-object/from16 v15, v44

    .line 1243
    .line 1244
    :try_start_4db
    invoke-direct {v0, v15}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1245
    .line 1246
    .line 1247
    throw v0

    .line 1248
    :catchall_4df
    move-exception v0

    .line 1249
    move-object/from16 v44, v15

    .line 1250
    .line 1251
    goto :goto_4d3

    .line 1252
    :catchall_4e3
    move-exception v0

    .line 1253
    move-object/from16 v15, v44

    .line 1254
    .line 1255
    goto :goto_4d3

    .line 1256
    :cond_4e7
    move-object/from16 v15, v44

    .line 1257
    .line 1258
    iget-object v0, v9, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1259
    .line 1260
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;
    :try_end_4ed
    .catchall {:try_start_4db .. :try_end_4ed} :catchall_4df

    .line 1261
    .line 1262
    move-object/from16 v44, v15

    .line 1263
    .line 1264
    :try_start_4ef
    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 1265
    .line 1266
    .line 1267
    move-result-object v15

    .line 1268
    invoke-interface {v0, v15}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->probe(Ljava/lang/String;)Ljava/lang/String;

    .line 1269
    .line 1270
    .line 1271
    move-result-object v0

    .line 1272
    if-eqz v0, :cond_4fa

    .line 1273
    .line 1274
    goto :goto_50b

    .line 1275
    :cond_4fa
    const/4 v15, 0x0

    .line 1276
    new-array v0, v15, [Ljava/lang/Object;
    :try_end_4fd
    .catchall {:try_start_4ef .. :try_end_4fd} :catchall_4d2

    .line 1277
    .line 1278
    const v15, 0x7f0b0127

    .line 1279
    .line 1280
    .line 1281
    :try_start_500
    invoke-static {v15, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->failText(I[Ljava/lang/Object;)V

    .line 1282
    .line 1283
    .line 1284
    const/16 v30, 0x0

    .line 1285
    .line 1286
    throw v30
    :try_end_506
    .catchall {:try_start_500 .. :try_end_506} :catchall_506

    .line 1287
    :catchall_506
    move-exception v0

    .line 1288
    :goto_507
    :try_start_507
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 1289
    .line 1290
    .line 1291
    move-result-object v0

    .line 1292
    :goto_50b
    instance-of v15, v0, Lkotlin/Result$Failure;
    :try_end_50d
    .catch Ljava/lang/Exception; {:try_start_507 .. :try_end_50d} :catch_1058
    .catchall {:try_start_507 .. :try_end_50d} :catchall_104a

    .line 1293
    .line 1294
    if-eqz v15, :cond_f42

    .line 1295
    .line 1296
    :try_start_50f
    invoke-static {v0}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 1297
    .line 1298
    .line 1299
    move-result-object v15
    :try_end_513
    .catch Ljava/lang/Exception; {:try_start_50f .. :try_end_513} :catch_f3d
    .catchall {:try_start_50f .. :try_end_513} :catchall_f39

    .line 1300
    if-eqz v15, :cond_537

    .line 1301
    .line 1302
    :try_start_515
    invoke-static {v15}, Lcom/xuannguyen/cmtoppo/UiTextKt;->userText(Ljava/lang/Throwable;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1303
    .line 1304
    .line 1305
    move-result-object v15

    .line 1306
    if-eqz v15, :cond_537

    .line 1307
    .line 1308
    invoke-virtual {v15}, Lcom/xuannguyen/cmtoppo/UiText;->getKind()Lcom/xuannguyen/cmtoppo/ErrorKind;

    .line 1309
    .line 1310
    .line 1311
    move-result-object v15
    :try_end_51f
    .catch Ljava/lang/Exception; {:try_start_515 .. :try_end_51f} :catch_52c
    .catchall {:try_start_515 .. :try_end_51f} :catchall_522

    .line 1312
    :goto_51f
    move-wide/from16 v37, v4

    .line 1313
    .line 1314
    goto :goto_539

    .line 1315
    :catchall_522
    move-exception v0

    .line 1316
    move-wide v2, v4

    .line 1317
    move-object v13, v11

    .line 1318
    move-object v8, v14

    .line 1319
    move-object/from16 v11, v32

    .line 1320
    .line 1321
    move-wide/from16 v14, v35

    .line 1322
    .line 1323
    goto/16 :goto_6d

    .line 1324
    .line 1325
    :catch_52c
    move-exception v0

    .line 1326
    move-object v10, v1

    .line 1327
    move-wide v3, v4

    .line 1328
    move-object v13, v11

    .line 1329
    move-object v7, v14

    .line 1330
    move-object/from16 v11, v32

    .line 1331
    .line 1332
    move-wide/from16 v14, v35

    .line 1333
    .line 1334
    goto/16 :goto_db

    .line 1335
    .line 1336
    :cond_537
    const/4 v15, 0x0

    .line 1337
    goto :goto_51f

    .line 1338
    :goto_539
    :try_start_539
    sget-object v4, Lcom/xuannguyen/cmtoppo/ErrorKind;->RootRestart:Lcom/xuannguyen/cmtoppo/ErrorKind;
    :try_end_53b
    .catch Ljava/lang/Exception; {:try_start_539 .. :try_end_53b} :catch_f19
    .catchall {:try_start_539 .. :try_end_53b} :catchall_ef5

    .line 1339
    .line 1340
    const-string v5, "Required value was null."

    .line 1341
    .line 1342
    if-ne v15, v4, :cond_564

    .line 1343
    .line 1344
    :try_start_53f
    invoke-static {v0}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 1345
    .line 1346
    .line 1347
    move-result-object v0

    .line 1348
    if-nez v0, :cond_563

    .line 1349
    .line 1350
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1351
    .line 1352
    invoke-direct {v0, v5}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1353
    .line 1354
    .line 1355
    throw v0

    .line 1356
    :catchall_54b
    move-exception v0

    .line 1357
    move-object v13, v11

    .line 1358
    move-object v8, v14

    .line 1359
    move-object/from16 v11, v32

    .line 1360
    .line 1361
    :goto_550
    move-wide/from16 v14, v35

    .line 1362
    .line 1363
    move-wide/from16 v2, v37

    .line 1364
    .line 1365
    goto/16 :goto_6d

    .line 1366
    .line 1367
    :catch_556
    move-exception v0

    .line 1368
    move-object v5, v0

    .line 1369
    move-object v10, v1

    .line 1370
    move-object v13, v11

    .line 1371
    move-object v7, v14

    .line 1372
    move-object/from16 v11, v32

    .line 1373
    .line 1374
    :goto_55d
    move-wide/from16 v14, v35

    .line 1375
    .line 1376
    move-wide/from16 v3, v37

    .line 1377
    .line 1378
    goto/16 :goto_110

    .line 1379
    .line 1380
    :cond_563
    throw v0
    :try_end_564
    .catch Ljava/lang/Exception; {:try_start_53f .. :try_end_564} :catch_556
    .catchall {:try_start_53f .. :try_end_564} :catchall_54b

    .line 1381
    :cond_564
    :try_start_564
    iget-object v4, v9, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1382
    .line 1383
    check-cast v4, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 1384
    .line 1385
    invoke-interface {v4}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->rootAvailable()Z

    .line 1386
    .line 1387
    .line 1388
    move-result v4
    :try_end_56c
    .catch Ljava/lang/Exception; {:try_start_564 .. :try_end_56c} :catch_f19
    .catchall {:try_start_564 .. :try_end_56c} :catchall_ef5

    .line 1389
    if-eqz v4, :cond_57b

    .line 1390
    .line 1391
    :try_start_56e
    invoke-static {v0}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 1392
    .line 1393
    .line 1394
    move-result-object v0

    .line 1395
    if-nez v0, :cond_57a

    .line 1396
    .line 1397
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1398
    .line 1399
    invoke-direct {v0, v5}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1400
    .line 1401
    .line 1402
    throw v0

    .line 1403
    :cond_57a
    throw v0
    :try_end_57b
    .catch Ljava/lang/Exception; {:try_start_56e .. :try_end_57b} :catch_556
    .catchall {:try_start_56e .. :try_end_57b} :catchall_54b

    .line 1404
    :cond_57b
    if-nez v31, :cond_57f

    .line 1405
    .line 1406
    move-object v0, v1

    .line 1407
    goto :goto_581

    .line 1408
    :cond_57f
    move-object/from16 v0, v31

    .line 1409
    .line 1410
    :goto_581
    :try_start_581
    invoke-virtual {v11, v0, v3}, Lcom/xuannguyen/cmtoppo/MainViewModel;->refreshPinnedUeRoot(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;

    .line 1411
    .line 1412
    .line 1413
    move-result-object v4
    :try_end_585
    .catch Ljava/lang/Exception; {:try_start_581 .. :try_end_585} :catch_f19
    .catchall {:try_start_581 .. :try_end_585} :catchall_ef5

    .line 1414
    if-eqz v4, :cond_590

    .line 1415
    .line 1416
    :try_start_587
    iget-object v5, v4, Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;->rootKind:Ljava/lang/String;

    .line 1417
    .line 1418
    const-string v15, "manual"

    .line 1419
    .line 1420
    invoke-static {v5, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1421
    .line 1422
    .line 1423
    move-result v5
    :try_end_58f
    .catch Ljava/lang/Exception; {:try_start_587 .. :try_end_58f} :catch_556
    .catchall {:try_start_587 .. :try_end_58f} :catchall_54b

    .line 1424
    goto :goto_592

    .line 1425
    :cond_590
    :try_start_590
    iget-boolean v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->manualRoot:Z

    .line 1426
    .line 1427
    :goto_592
    sget-object v15, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

    .line 1428
    .line 1429
    invoke-virtual {v3}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 1430
    .line 1431
    .line 1432
    move-result-object v15

    .line 1433
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1434
    .line 1435
    .line 1436
    invoke-static {v0, v15}, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->requiresExistingRootForSession(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;)Z

    .line 1437
    .line 1438
    .line 1439
    move-result v0
    :try_end_59f
    .catch Ljava/lang/Exception; {:try_start_590 .. :try_end_59f} :catch_f19
    .catchall {:try_start_590 .. :try_end_59f} :catchall_ef5

    .line 1440
    if-nez v0, :cond_f1c

    .line 1441
    .line 1442
    if-eqz v5, :cond_5ee

    .line 1443
    .line 1444
    :try_start_5a3
    new-instance v0, Lcom/xuannguyen/cmtoppo/UserFacingFailure;

    .line 1445
    .line 1446
    const/4 v15, 0x0

    .line 1447
    new-array v3, v15, [Ljava/lang/Object;

    .line 1448
    .line 1449
    const v5, 0x7f0b029a

    .line 1450
    .line 1451
    .line 1452
    invoke-static {v5, v3}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1453
    .line 1454
    .line 1455
    move-result-object v39

    .line 1456
    if-eqz v4, :cond_5b4

    .line 1457
    .line 1458
    iget-object v3, v4, Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;->id:Ljava/lang/String;

    .line 1459
    .line 1460
    goto :goto_5b6

    .line 1461
    :cond_5b4
    const-string v3, "profile"

    .line 1462
    .line 1463
    :goto_5b6
    invoke-virtual {v11}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getInfo()Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 1464
    .line 1465
    .line 1466
    move-result-object v4

    .line 1467
    iget-object v4, v4, Lcom/xuannguyen/cmtoppo/DeviceInfo;->kernel:Ljava/lang/String;

    .line 1468
    .line 1469
    invoke-virtual {v11}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getInfo()Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 1470
    .line 1471
    .line 1472
    move-result-object v5

    .line 1473
    iget-object v5, v5, Lcom/xuannguyen/cmtoppo/DeviceInfo;->version:Ljava/lang/String;

    .line 1474
    .line 1475
    new-instance v7, Ljava/lang/StringBuilder;

    .line 1476
    .line 1477
    invoke-direct {v7, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1478
    .line 1479
    .line 1480
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1481
    .line 1482
    .line 1483
    const-string v2, " kernel="

    .line 1484
    .line 1485
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1486
    .line 1487
    .line 1488
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1489
    .line 1490
    .line 1491
    const-string v2, " version="

    .line 1492
    .line 1493
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1494
    .line 1495
    .line 1496
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1497
    .line 1498
    .line 1499
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1500
    .line 1501
    .line 1502
    move-result-object v42

    .line 1503
    const/16 v43, 0x0

    .line 1504
    .line 1505
    const/16 v44, 0xb

    .line 1506
    .line 1507
    const/16 v40, 0x0

    .line 1508
    .line 1509
    const/16 v41, 0x0

    .line 1510
    .line 1511
    invoke-static/range {v39 .. v44}, Lcom/xuannguyen/cmtoppo/UiText;->copy$default(Lcom/xuannguyen/cmtoppo/UiText;ILjava/util/List;Ljava/lang/String;Ljava/util/Map;I)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1512
    .line 1513
    .line 1514
    move-result-object v2

    .line 1515
    invoke-direct {v0, v2}, Lcom/xuannguyen/cmtoppo/UserFacingFailure;-><init>(Lcom/xuannguyen/cmtoppo/UiText;)V

    .line 1516
    .line 1517
    .line 1518
    throw v0
    :try_end_5ee
    .catch Ljava/lang/Exception; {:try_start_5a3 .. :try_end_5ee} :catch_556
    .catchall {:try_start_5a3 .. :try_end_5ee} :catchall_54b

    .line 1519
    :cond_5ee
    :try_start_5ee
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 1520
    .line 1521
    move-object/from16 v2, v29

    .line 1522
    .line 1523
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1524
    .line 1525
    .line 1526
    move-result v0
    :try_end_5f6
    .catch Ljava/lang/Exception; {:try_start_5ee .. :try_end_5f6} :catch_f19
    .catchall {:try_start_5ee .. :try_end_5f6} :catchall_ef5

    .line 1527
    if-eqz v0, :cond_655

    .line 1528
    .line 1529
    :try_start_5f8
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rootHash:Ljava/lang/String;

    .line 1530
    .line 1531
    invoke-virtual {v11}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getProfiles()Ljava/util/List;

    .line 1532
    .line 1533
    .line 1534
    move-result-object v15

    .line 1535
    invoke-interface {v15}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1536
    .line 1537
    .line 1538
    move-result-object v15

    .line 1539
    const/16 v29, 0x0

    .line 1540
    .line 1541
    const/16 v34, 0x0

    .line 1542
    .line 1543
    :goto_606
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    .line 1544
    .line 1545
    .line 1546
    move-result v39

    .line 1547
    if-eqz v39, :cond_632

    .line 1548
    .line 1549
    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1550
    .line 1551
    .line 1552
    move-result-object v39

    .line 1553
    move-object/from16 v40, v15

    .line 1554
    .line 1555
    move-object/from16 v15, v39

    .line 1556
    .line 1557
    check-cast v15, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 1558
    .line 1559
    iget-object v15, v15, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 1560
    .line 1561
    invoke-static {v15, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1562
    .line 1563
    .line 1564
    move-result v15

    .line 1565
    if-eqz v15, :cond_62f

    .line 1566
    .line 1567
    if-nez v29, :cond_627

    .line 1568
    .line 1569
    move-object/from16 v34, v39

    .line 1570
    .line 1571
    move-object/from16 v15, v40

    .line 1572
    .line 1573
    const/16 v29, 0x1

    .line 1574
    .line 1575
    goto :goto_606

    .line 1576
    :cond_627
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1577
    .line 1578
    const-string v2, "Collection contains more than one matching element."

    .line 1579
    .line 1580
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1581
    .line 1582
    .line 1583
    throw v0

    .line 1584
    :cond_62f
    move-object/from16 v15, v40

    .line 1585
    .line 1586
    goto :goto_606

    .line 1587
    :cond_632
    if-eqz v29, :cond_64d

    .line 1588
    .line 1589
    move-object/from16 v2, v34

    .line 1590
    .line 1591
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 1592
    .line 1593
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rootHash:Ljava/lang/String;

    .line 1594
    .line 1595
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1596
    .line 1597
    .line 1598
    move-result v0

    .line 1599
    if-eqz v0, :cond_641

    .line 1600
    .line 1601
    goto :goto_655

    .line 1602
    :cond_641
    const/4 v15, 0x0

    .line 1603
    new-array v0, v15, [Ljava/lang/Object;

    .line 1604
    .line 1605
    const v2, 0x7f0b063d

    .line 1606
    .line 1607
    .line 1608
    invoke-static {v2, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->failText(I[Ljava/lang/Object;)V

    .line 1609
    .line 1610
    .line 1611
    const/16 v30, 0x0

    .line 1612
    .line 1613
    throw v30

    .line 1614
    :cond_64d
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1615
    .line 1616
    const-string v2, "Collection contains no element matching the predicate."

    .line 1617
    .line 1618
    invoke-direct {v0, v2}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 1619
    .line 1620
    .line 1621
    throw v0
    :try_end_655
    .catch Ljava/lang/Exception; {:try_start_5f8 .. :try_end_655} :catch_556
    .catchall {:try_start_5f8 .. :try_end_655} :catchall_54b

    .line 1622
    :cond_655
    :goto_655
    :try_start_655
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 1623
    .line 1624
    new-instance v0, Ljava/io/File;

    .line 1625
    .line 1626
    const-string v2, "root.requested"

    .line 1627
    .line 1628
    invoke-direct {v0, v3, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 1629
    .line 1630
    .line 1631
    const-string v2, "requested\n"

    .line 1632
    .line 1633
    invoke-static {v0, v2}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;Ljava/lang/String;)V
    :try_end_663
    .catch Ljava/lang/Exception; {:try_start_655 .. :try_end_663} :catch_f19
    .catchall {:try_start_655 .. :try_end_663} :catchall_ef5

    .line 1634
    .line 1635
    .line 1636
    if-eqz v4, :cond_668

    .line 1637
    .line 1638
    :try_start_665
    iget-object v0, v4, Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;->id:Ljava/lang/String;
    :try_end_667
    .catch Ljava/lang/Exception; {:try_start_665 .. :try_end_667} :catch_556
    .catchall {:try_start_665 .. :try_end_667} :catchall_54b

    .line 1639
    .line 1640
    goto :goto_66a

    .line 1641
    :cond_668
    :try_start_668
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rootLabel:Ljava/lang/String;

    .line 1642
    .line 1643
    :goto_66a
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 1644
    .line 1645
    .line 1646
    move-result-object v0

    .line 1647
    const v2, 0x7f0b0680

    .line 1648
    .line 1649
    .line 1650
    invoke-static {v2, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1651
    .line 1652
    .line 1653
    move-result-object v0

    .line 1654
    const/4 v2, 0x1

    .line 1655
    invoke-virtual {v11, v0, v2}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Lcom/xuannguyen/cmtoppo/UiText;Z)V

    .line 1656
    .line 1657
    .line 1658
    move-object v4, v3

    .line 1659
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 1660
    .line 1661
    .line 1662
    move-result-wide v2

    .line 1663
    invoke-virtual {v10, v2, v3}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    .line 1664
    .line 1665
    .line 1666
    const/4 v2, 0x1

    .line 1667
    invoke-virtual {v13, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 1668
    .line 1669
    .line 1670
    sget-object v0, Lkotlinx/coroutines/internal/MainDispatcherLoader;->dispatcher:Lkotlinx/coroutines/android/HandlerContext;

    .line 1671
    .line 1672
    invoke-virtual {v0}, Lkotlinx/coroutines/android/HandlerContext;->getImmediate()Lkotlinx/coroutines/android/HandlerContext;

    .line 1673
    .line 1674
    .line 1675
    move-result-object v0

    .line 1676
    new-instance v3, Lcom/xuannguyen/cmtoppo/MainViewModel$reboot$2$1;

    .line 1677
    .line 1678
    const/4 v2, 0x0

    .line 1679
    const/16 v15, 0xa

    .line 1680
    .line 1681
    invoke-direct {v3, v11, v2, v15}, Lcom/xuannguyen/cmtoppo/MainViewModel$reboot$2$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/coroutines/Continuation;B)V

    .line 1682
    .line 1683
    .line 1684
    iput-object v8, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$0:Ljava/lang/Object;

    .line 1685
    .line 1686
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 1687
    .line 1688
    iput-object v7, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$2:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 1689
    .line 1690
    iput-object v9, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1691
    .line 1692
    iput-object v10, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$4:Ljava/util/concurrent/atomic/AtomicLong;

    .line 1693
    .line 1694
    iput-object v12, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$5:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1695
    .line 1696
    iput-object v13, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$6:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 1697
    .line 1698
    iput-object v14, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 1699
    .line 1700
    const/4 v2, 0x0

    .line 1701
    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$8:Ljava/lang/Object;

    .line 1702
    .line 1703
    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$9:Ljava/lang/Object;
    :try_end_6a8
    .catch Ljava/lang/Exception; {:try_start_668 .. :try_end_6a8} :catch_f19
    .catchall {:try_start_668 .. :try_end_6a8} :catchall_ef5

    .line 1704
    .line 1705
    move-object v15, v1

    .line 1706
    move-wide/from16 v1, v37

    .line 1707
    .line 1708
    :try_start_6ab
    iput-wide v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J
    :try_end_6ad
    .catch Ljava/lang/Exception; {:try_start_6ab .. :try_end_6ad} :catch_f15
    .catchall {:try_start_6ab .. :try_end_6ad} :catchall_f11

    .line 1709
    .line 1710
    move-wide/from16 v37, v1

    .line 1711
    .line 1712
    move-wide/from16 v1, v35

    .line 1713
    .line 1714
    :try_start_6b1
    iput-wide v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 1715
    .line 1716
    iput-boolean v5, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->Z$0:Z
    :try_end_6b5
    .catch Ljava/lang/Exception; {:try_start_6b1 .. :try_end_6b5} :catch_f0d
    .catchall {:try_start_6b1 .. :try_end_6b5} :catchall_f09

    .line 1717
    .line 1718
    move-wide/from16 v35, v1

    .line 1719
    .line 1720
    const/4 v1, 0x2

    .line 1721
    :try_start_6b8
    iput-byte v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->label:B

    .line 1722
    .line 1723
    invoke-static {v0, v3, v6}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1724
    .line 1725
    .line 1726
    move-result-object v0
    :try_end_6be
    .catch Ljava/lang/Exception; {:try_start_6b8 .. :try_end_6be} :catch_efd
    .catchall {:try_start_6b8 .. :try_end_6be} :catchall_ef5

    .line 1727
    move-object/from16 v1, v32

    .line 1728
    .line 1729
    if-ne v0, v1, :cond_6c5

    .line 1730
    .line 1731
    :goto_6c2
    move-object v11, v1

    .line 1732
    goto/16 :goto_124e

    .line 1733
    .line 1734
    :cond_6c5
    move-object v2, v13

    .line 1735
    move v13, v5

    .line 1736
    move-object v5, v2

    .line 1737
    move-object v2, v12

    .line 1738
    move-object v12, v10

    .line 1739
    move-object v10, v2

    .line 1740
    move-object v2, v7

    .line 1741
    move-object v3, v14

    .line 1742
    move-wide/from16 v45, v37

    .line 1743
    .line 1744
    move-wide/from16 v48, v35

    .line 1745
    .line 1746
    move-object/from16 v35, v15

    .line 1747
    .line 1748
    move-wide/from16 v14, v48

    .line 1749
    .line 1750
    :goto_6d5
    :try_start_6d5
    invoke-virtual {v11}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getInfo()Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 1751
    .line 1752
    .line 1753
    move-result-object v36

    .line 1754
    invoke-virtual {v2, v4}, Lcom/xuannguyen/cmtoppo/core/JobStore;->bootstrapHash(Ljava/io/File;)Ljava/lang/String;

    .line 1755
    .line 1756
    .line 1757
    move-result-object v39

    .line 1758
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->INSTANCE$3:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;
    :try_end_6df
    .catch Ljava/lang/Exception; {:try_start_6d5 .. :try_end_6df} :catch_b18
    .catchall {:try_start_6d5 .. :try_end_6df} :catchall_b0e

    .line 1759
    .line 1760
    move-object/from16 v29, v1

    .line 1761
    .line 1762
    :try_start_6e1
    iget-object v1, v9, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;
    :try_end_6e3
    .catch Ljava/lang/Exception; {:try_start_6e1 .. :try_end_6e3} :catch_b0a
    .catchall {:try_start_6e1 .. :try_end_6e3} :catchall_ae1

    .line 1763
    .line 1764
    move-object/from16 v38, v2

    .line 1765
    .line 1766
    :try_start_6e5
    new-instance v2, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$recovered$1;
    :try_end_6e7
    .catch Ljava/lang/Exception; {:try_start_6e5 .. :try_end_6e7} :catch_af0
    .catchall {:try_start_6e5 .. :try_end_6e7} :catchall_ae1

    .line 1767
    .line 1768
    move-object/from16 v27, v11

    .line 1769
    .line 1770
    const/4 v7, 0x0

    .line 1771
    const/4 v11, 0x0

    .line 1772
    :try_start_6eb
    invoke-direct {v2, v4, v11, v7}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$recovered$1;-><init>(Ljava/io/File;Lkotlin/coroutines/Continuation;B)V

    .line 1773
    .line 1774
    .line 1775
    new-instance v11, Lcom/xuannguyen/cmtoppo/UiTextKt$$ExternalSyntheticLambda0;
    :try_end_6f0
    .catch Ljava/lang/Exception; {:try_start_6eb .. :try_end_6f0} :catch_ad0
    .catchall {:try_start_6eb .. :try_end_6f0} :catchall_ac2

    .line 1776
    .line 1777
    const/16 v7, 0xa

    .line 1778
    .line 1779
    :try_start_6f2
    invoke-direct {v11, v7}, Lcom/xuannguyen/cmtoppo/UiTextKt$$ExternalSyntheticLambda0;-><init>(B)V

    .line 1780
    .line 1781
    .line 1782
    new-instance v32, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$recovered$3;

    .line 1783
    .line 1784
    iget-object v7, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 1785
    .line 1786
    move-object/from16 v43, v1

    .line 1787
    .line 1788
    iget-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->$targetProfile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 1789
    .line 1790
    move-object/from16 v34, v1

    .line 1791
    .line 1792
    iget-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->$j:Ljava/io/File;
    :try_end_701
    .catch Ljava/lang/Exception; {:try_start_6f2 .. :try_end_701} :catch_aaa
    .catchall {:try_start_6f2 .. :try_end_701} :catchall_a9f

    .line 1793
    .line 1794
    const/16 v41, 0x0

    .line 1795
    .line 1796
    move-object/from16 v37, v1

    .line 1797
    .line 1798
    move-object/from16 v33, v7

    .line 1799
    .line 1800
    move-object/from16 v40, v9

    .line 1801
    .line 1802
    :try_start_709
    invoke-direct/range {v32 .. v41}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$recovered$3;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/JobStore;Ljava/lang/String;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;)V

    .line 1803
    .line 1804
    .line 1805
    move-object/from16 v1, v39

    .line 1806
    .line 1807
    new-instance v7, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$4$1;
    :try_end_710
    .catch Ljava/lang/Exception; {:try_start_709 .. :try_end_710} :catch_a83
    .catchall {:try_start_709 .. :try_end_710} :catchall_a6f

    .line 1808
    .line 1809
    move-object v9, v12

    .line 1810
    const/4 v12, 0x4

    .line 1811
    move-wide/from16 v48, v14

    .line 1812
    .line 1813
    move-object v15, v10

    .line 1814
    move-object/from16 v10, v27

    .line 1815
    .line 1816
    move-wide/from16 v26, v48

    .line 1817
    .line 1818
    move-object v14, v9

    .line 1819
    move-object/from16 v25, v11

    .line 1820
    .line 1821
    move-object/from16 v47, v19

    .line 1822
    .line 1823
    move/from16 v28, v24

    .line 1824
    .line 1825
    const/4 v11, 0x0

    .line 1826
    move-object/from16 v19, v2

    .line 1827
    .line 1828
    move-object v9, v4

    .line 1829
    move/from16 v24, v13

    .line 1830
    .line 1831
    move-object/from16 v4, v35

    .line 1832
    .line 1833
    move-object/from16 v2, v38

    .line 1834
    .line 1835
    move-object/from16 v13, v40

    .line 1836
    .line 1837
    :try_start_72c
    invoke-direct/range {v7 .. v12}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$4$1;-><init>(Ljava/lang/Object;Ljava/io/File;Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/coroutines/Continuation;B)V

    .line 1838
    .line 1839
    .line 1840
    iput-object v8, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$0:Ljava/lang/Object;

    .line 1841
    .line 1842
    iput-object v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 1843
    .line 1844
    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$2:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 1845
    .line 1846
    iput-object v13, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1847
    .line 1848
    iput-object v14, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$4:Ljava/util/concurrent/atomic/AtomicLong;

    .line 1849
    .line 1850
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$5:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1851
    .line 1852
    iput-object v5, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$6:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 1853
    .line 1854
    iput-object v3, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 1855
    .line 1856
    iput-object v11, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$8:Ljava/lang/Object;

    .line 1857
    .line 1858
    iput-object v11, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$9:Ljava/lang/Object;

    .line 1859
    .line 1860
    iput-object v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$11:Ljava/lang/Object;

    .line 1861
    .line 1862
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$13:Ljava/lang/String;
    :try_end_747
    .catch Ljava/lang/Exception; {:try_start_72c .. :try_end_747} :catch_a5d
    .catchall {:try_start_72c .. :try_end_747} :catchall_a4f

    .line 1863
    .line 1864
    move-wide/from16 v11, v45

    .line 1865
    .line 1866
    :try_start_749
    iput-wide v11, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J
    :try_end_74b
    .catch Ljava/lang/Exception; {:try_start_749 .. :try_end_74b} :catch_a32
    .catchall {:try_start_749 .. :try_end_74b} :catchall_a27

    .line 1867
    .line 1868
    move-wide/from16 v33, v11

    .line 1869
    .line 1870
    move-wide/from16 v11, v26

    .line 1871
    .line 1872
    :try_start_74f
    iput-wide v11, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J
    :try_end_751
    .catch Ljava/lang/Exception; {:try_start_74f .. :try_end_751} :catch_a1d
    .catchall {:try_start_74f .. :try_end_751} :catchall_9fd

    .line 1873
    .line 1874
    move-object/from16 v26, v7

    .line 1875
    .line 1876
    move/from16 v7, v24

    .line 1877
    .line 1878
    :try_start_755
    iput-boolean v7, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->Z$0:Z

    .line 1879
    .line 1880
    move-object/from16 v39, v1

    .line 1881
    .line 1882
    const/4 v1, 0x3

    .line 1883
    iput-byte v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->label:B
    :try_end_75c
    .catch Ljava/lang/Exception; {:try_start_755 .. :try_end_75c} :catch_a0a
    .catchall {:try_start_755 .. :try_end_75c} :catchall_9fd

    .line 1884
    .line 1885
    move-object/from16 v38, v2

    .line 1886
    .line 1887
    move-object/from16 v22, v3

    .line 1888
    .line 1889
    move-object/from16 v35, v4

    .line 1890
    .line 1891
    move/from16 v24, v7

    .line 1892
    .line 1893
    move-object/from16 v2, v19

    .line 1894
    .line 1895
    move-object/from16 v3, v25

    .line 1896
    .line 1897
    move-object/from16 v7, v29

    .line 1898
    .line 1899
    move-object/from16 v4, v32

    .line 1900
    .line 1901
    move-object/from16 v1, v43

    .line 1902
    .line 1903
    move-object/from16 v19, v5

    .line 1904
    .line 1905
    move-object/from16 v5, v26

    .line 1906
    .line 1907
    move-wide/from16 v26, v11

    .line 1908
    .line 1909
    const/16 v11, 0x8

    .line 1910
    .line 1911
    const/16 v12, 0x9

    .line 1912
    .line 1913
    :try_start_778
    invoke-virtual/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->requestOnce(Ljava/lang/Object;Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$recovered$1;Lcom/xuannguyen/cmtoppo/UiTextKt$$ExternalSyntheticLambda0;Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$recovered$3;Lcom/xuannguyen/cmtoppo/MainActivityKt$App$4$1;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 1914
    .line 1915
    .line 1916
    move-result-object v0
    :try_end_77c
    .catch Ljava/lang/Exception; {:try_start_778 .. :try_end_77c} :catch_9e0
    .catchall {:try_start_778 .. :try_end_77c} :catchall_9c6

    .line 1917
    if-ne v0, v7, :cond_781

    .line 1918
    .line 1919
    move-object v11, v7

    .line 1920
    goto/16 :goto_124e

    .line 1921
    .line 1922
    :cond_781
    move-object/from16 v32, v7

    .line 1923
    .line 1924
    move-object/from16 p1, v9

    .line 1925
    .line 1926
    move-object/from16 v25, v10

    .line 1927
    .line 1928
    move-object v10, v13

    .line 1929
    move-object v2, v14

    .line 1930
    move-object v7, v15

    .line 1931
    move-object/from16 v9, v19

    .line 1932
    .line 1933
    move-object/from16 v3, v22

    .line 1934
    .line 1935
    move/from16 v1, v24

    .line 1936
    .line 1937
    move-wide/from16 v14, v26

    .line 1938
    .line 1939
    move-wide/from16 v11, v33

    .line 1940
    .line 1941
    move-object/from16 v4, v35

    .line 1942
    .line 1943
    move-object/from16 v19, v4

    .line 1944
    .line 1945
    move-object/from16 v13, v38

    .line 1946
    .line 1947
    move-object/from16 v5, v39

    .line 1948
    .line 1949
    :goto_79c
    :try_start_79c
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;
    :try_end_79e
    .catch Ljava/lang/Exception; {:try_start_79c .. :try_end_79e} :catch_9b6
    .catchall {:try_start_79c .. :try_end_79e} :catchall_9a0

    .line 1950
    .line 1951
    move-object/from16 v22, v5

    .line 1952
    .line 1953
    move-object/from16 v5, v23

    .line 1954
    .line 1955
    if-eq v0, v5, :cond_8bc

    .line 1956
    .line 1957
    :try_start_7a4
    invoke-virtual/range {p1 .. p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 1958
    .line 1959
    .line 1960
    move-result-object v5

    .line 1961
    invoke-interface {v0, v5}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->running(Ljava/lang/String;)Z

    .line 1962
    .line 1963
    .line 1964
    move-result v5

    .line 1965
    if-nez v5, :cond_8a1

    .line 1966
    .line 1967
    move-object v5, v0

    .line 1968
    invoke-virtual/range {v25 .. v25}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getServiceClient()Lcom/xuannguyen/cmtoppo/service/ServiceClient;

    .line 1969
    .line 1970
    .line 1971
    move-result-object v0

    .line 1972
    move-object/from16 v23, v5

    .line 1973
    .line 1974
    iget-object v5, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->$j:Ljava/io/File;

    .line 1975
    .line 1976
    const-string v24, "root"

    .line 1977
    .line 1978
    iput-object v8, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$0:Ljava/lang/Object;

    .line 1979
    .line 1980
    iput-object v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 1981
    .line 1982
    iput-object v13, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$2:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 1983
    .line 1984
    iput-object v10, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1985
    .line 1986
    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$4:Ljava/util/concurrent/atomic/AtomicLong;

    .line 1987
    .line 1988
    iput-object v7, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$5:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1989
    .line 1990
    iput-object v9, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$6:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 1991
    .line 1992
    iput-object v3, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;
    :try_end_7c9
    .catch Ljava/lang/Exception; {:try_start_7a4 .. :try_end_7c9} :catch_89b
    .catchall {:try_start_7a4 .. :try_end_7c9} :catchall_897

    .line 1993
    .line 1994
    move-object/from16 v26, v2

    .line 1995
    .line 1996
    const/4 v2, 0x0

    .line 1997
    :try_start_7cc
    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$8:Ljava/lang/Object;

    .line 1998
    .line 1999
    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$9:Ljava/lang/Object;

    .line 2000
    .line 2001
    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$11:Ljava/lang/Object;

    .line 2002
    .line 2003
    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$13:Ljava/lang/String;

    .line 2004
    .line 2005
    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$14:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 2006
    .line 2007
    iput-object v10, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$15:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2008
    .line 2009
    iput-wide v11, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 2010
    .line 2011
    iput-wide v14, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 2012
    .line 2013
    iput-boolean v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->Z$0:Z

    .line 2014
    .line 2015
    const/4 v2, 0x4

    .line 2016
    iput-byte v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->label:B
    :try_end_7e1
    .catch Ljava/lang/Exception; {:try_start_7cc .. :try_end_7e1} :catch_88f
    .catchall {:try_start_7cc .. :try_end_7e1} :catchall_874

    .line 2017
    .line 2018
    move-object/from16 v2, v23

    .line 2019
    .line 2020
    move/from16 v23, v1

    .line 2021
    .line 2022
    move-object v1, v5

    .line 2023
    move-object/from16 v5, v22

    .line 2024
    .line 2025
    move-object/from16 v22, v3

    .line 2026
    .line 2027
    move-object v3, v2

    .line 2028
    move-object/from16 v35, v4

    .line 2029
    .line 2030
    move-object/from16 v2, v19

    .line 2031
    .line 2032
    move-object/from16 v4, v24

    .line 2033
    .line 2034
    :try_start_7f1
    invoke-static/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->deploy$default(Lcom/xuannguyen/cmtoppo/service/ServiceClient;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/core/IShellBridge;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 2035
    .line 2036
    .line 2037
    move-result-object v0
    :try_end_7f5
    .catch Ljava/lang/Exception; {:try_start_7f1 .. :try_end_7f5} :catch_861
    .catchall {:try_start_7f1 .. :try_end_7f5} :catchall_849

    .line 2038
    move-object/from16 v1, v32

    .line 2039
    .line 2040
    if-ne v0, v1, :cond_7fb

    .line 2041
    .line 2042
    goto/16 :goto_6c2

    .line 2043
    .line 2044
    :cond_7fb
    move-object v3, v7

    .line 2045
    move-wide v4, v11

    .line 2046
    move-object/from16 v33, v13

    .line 2047
    .line 2048
    move-object/from16 v2, v22

    .line 2049
    .line 2050
    move-object/from16 v7, v35

    .line 2051
    .line 2052
    move-object v12, v10

    .line 2053
    :goto_804
    :try_start_804
    iput-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2054
    .line 2055
    const-string v0, "ROOT_CONNECTION_RECOVERED existingRoot=true replay=false"
    :try_end_808
    .catch Ljava/lang/Exception; {:try_start_804 .. :try_end_808} :catch_845
    .catchall {:try_start_804 .. :try_end_808} :catchall_841

    .line 2056
    .line 2057
    move-object/from16 v13, v25

    .line 2058
    .line 2059
    :try_start_80a
    invoke-virtual {v13, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V
    :try_end_80d
    .catch Ljava/lang/Exception; {:try_start_80a .. :try_end_80d} :catch_82e
    .catchall {:try_start_80a .. :try_end_80d} :catchall_81b

    .line 2060
    .line 2061
    .line 2062
    move-object/from16 v34, v3

    .line 2063
    .line 2064
    move-object v10, v7

    .line 2065
    move-object/from16 v33, v12

    .line 2066
    .line 2067
    move-object v7, v2

    .line 2068
    move-object v2, v13

    .line 2069
    :goto_814
    move/from16 v3, v23

    .line 2070
    .line 2071
    move-object/from16 v32, v26

    .line 2072
    .line 2073
    const/4 v13, 0x0

    .line 2074
    goto/16 :goto_8d3

    .line 2075
    .line 2076
    :catchall_81b
    move-exception v0

    .line 2077
    :goto_81c
    move-wide/from16 v20, v14

    .line 2078
    .line 2079
    move-object v14, v9

    .line 2080
    move-wide v9, v4

    .line 2081
    move-wide/from16 v4, v20

    .line 2082
    .line 2083
    move-object v11, v1

    .line 2084
    move-object/from16 v22, v3

    .line 2085
    .line 2086
    move-object/from16 v21, v12

    .line 2087
    .line 2088
    move-object v1, v13

    .line 2089
    move-object/from16 v20, v26

    .line 2090
    .line 2091
    const/4 v15, 0x0

    .line 2092
    move-object v12, v2

    .line 2093
    goto/16 :goto_14c

    .line 2094
    .line 2095
    :catch_82e
    move-exception v0

    .line 2096
    :goto_82f
    move-object/from16 v32, v1

    .line 2097
    .line 2098
    move-object v1, v3

    .line 2099
    move-object v10, v9

    .line 2100
    move-object v3, v12

    .line 2101
    move-object/from16 v19, v26

    .line 2102
    .line 2103
    move-wide v11, v4

    .line 2104
    move-object v9, v7

    .line 2105
    move/from16 v5, v23

    .line 2106
    .line 2107
    move-object v4, v0

    .line 2108
    move-object v7, v2

    .line 2109
    move-object v2, v13

    .line 2110
    move-object/from16 v13, v33

    .line 2111
    .line 2112
    goto/16 :goto_b27

    .line 2113
    .line 2114
    :catchall_841
    move-exception v0

    .line 2115
    move-object/from16 v13, v25

    .line 2116
    .line 2117
    goto :goto_81c

    .line 2118
    :catch_845
    move-exception v0

    .line 2119
    move-object/from16 v13, v25

    .line 2120
    .line 2121
    goto :goto_82f

    .line 2122
    :catchall_849
    move-exception v0

    .line 2123
    move-object/from16 v13, v25

    .line 2124
    .line 2125
    move-object/from16 v1, v32

    .line 2126
    .line 2127
    move-object v2, v0

    .line 2128
    move-object/from16 v21, v10

    .line 2129
    .line 2130
    move-wide v4, v14

    .line 2131
    move-object/from16 v20, v26

    .line 2132
    .line 2133
    const/4 v15, 0x0

    .line 2134
    move-object v14, v9

    .line 2135
    move-wide v9, v11

    .line 2136
    move-object/from16 v12, v22

    .line 2137
    .line 2138
    move-object v11, v1

    .line 2139
    move-object/from16 v22, v7

    .line 2140
    .line 2141
    move-object v1, v13

    .line 2142
    move-object/from16 v7, v35

    .line 2143
    .line 2144
    goto/16 :goto_eb6

    .line 2145
    .line 2146
    :catch_861
    move-exception v0

    .line 2147
    :goto_862
    move-object/from16 v2, v25

    .line 2148
    .line 2149
    move-object/from16 v1, v32

    .line 2150
    .line 2151
    :goto_866
    move-object v4, v0

    .line 2152
    :goto_867
    move-object v1, v7

    .line 2153
    move-object v3, v10

    .line 2154
    move-object/from16 v7, v22

    .line 2155
    .line 2156
    move/from16 v5, v23

    .line 2157
    .line 2158
    move-object/from16 v19, v26

    .line 2159
    .line 2160
    move-object v10, v9

    .line 2161
    move-object/from16 v9, v35

    .line 2162
    .line 2163
    goto/16 :goto_b27

    .line 2164
    .line 2165
    :catchall_874
    move-exception v0

    .line 2166
    :goto_875
    move-object/from16 v22, v3

    .line 2167
    .line 2168
    move-object/from16 v35, v4

    .line 2169
    .line 2170
    move-object/from16 v2, v25

    .line 2171
    .line 2172
    move-object/from16 v1, v32

    .line 2173
    .line 2174
    :goto_87d
    move-object/from16 v21, v10

    .line 2175
    .line 2176
    move-wide v4, v14

    .line 2177
    move-object/from16 v20, v26

    .line 2178
    .line 2179
    const/4 v15, 0x0

    .line 2180
    move-object v14, v9

    .line 2181
    move-wide v9, v11

    .line 2182
    :goto_885
    move-object/from16 v12, v22

    .line 2183
    .line 2184
    move-object v11, v1

    .line 2185
    move-object v1, v2

    .line 2186
    move-object/from16 v22, v7

    .line 2187
    .line 2188
    move-object/from16 v7, v35

    .line 2189
    .line 2190
    goto/16 :goto_14c

    .line 2191
    .line 2192
    :catch_88f
    move-exception v0

    .line 2193
    move/from16 v23, v1

    .line 2194
    .line 2195
    :goto_892
    move-object/from16 v22, v3

    .line 2196
    .line 2197
    move-object/from16 v35, v4

    .line 2198
    .line 2199
    goto :goto_862

    .line 2200
    :catchall_897
    move-exception v0

    .line 2201
    move-object/from16 v26, v2

    .line 2202
    .line 2203
    goto :goto_875

    .line 2204
    :catch_89b
    move-exception v0

    .line 2205
    move/from16 v23, v1

    .line 2206
    .line 2207
    move-object/from16 v26, v2

    .line 2208
    .line 2209
    goto :goto_892

    .line 2210
    :cond_8a1
    move/from16 v23, v1

    .line 2211
    .line 2212
    move-object/from16 v26, v2

    .line 2213
    .line 2214
    move-object/from16 v22, v3

    .line 2215
    .line 2216
    move-object/from16 v35, v4

    .line 2217
    .line 2218
    move-object/from16 v2, v25

    .line 2219
    .line 2220
    move-object/from16 v1, v32

    .line 2221
    .line 2222
    :try_start_8ad
    const-string v0, "Worker is still running; keep the current helper"

    .line 2223
    .line 2224
    new-instance v3, Ljava/lang/IllegalStateException;

    .line 2225
    .line 2226
    invoke-direct {v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 2227
    .line 2228
    .line 2229
    throw v3
    :try_end_8b5
    .catch Ljava/lang/Exception; {:try_start_8ad .. :try_end_8b5} :catch_8b7
    .catchall {:try_start_8ad .. :try_end_8b5} :catchall_8b5

    .line 2230
    :catchall_8b5
    move-exception v0

    .line 2231
    goto :goto_87d

    .line 2232
    :catch_8b7
    move-exception v0

    .line 2233
    move-object v4, v0

    .line 2234
    move-object/from16 v32, v1

    .line 2235
    .line 2236
    goto :goto_867

    .line 2237
    :cond_8bc
    move/from16 v23, v1

    .line 2238
    .line 2239
    move-object/from16 v26, v2

    .line 2240
    .line 2241
    move-object/from16 v22, v3

    .line 2242
    .line 2243
    move-object/from16 v35, v4

    .line 2244
    .line 2245
    move-object/from16 v2, v25

    .line 2246
    .line 2247
    move-object/from16 v1, v32

    .line 2248
    .line 2249
    move-object/from16 v34, v7

    .line 2250
    .line 2251
    move-object/from16 v33, v10

    .line 2252
    .line 2253
    move-wide v4, v11

    .line 2254
    move-object/from16 v7, v22

    .line 2255
    .line 2256
    move-object/from16 v10, v35

    .line 2257
    .line 2258
    goto/16 :goto_814

    .line 2259
    .line 2260
    :goto_8d3
    :try_start_8d3
    invoke-virtual {v9, v13}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 2261
    .line 2262
    .line 2263
    iget-object v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->$j:Ljava/io/File;

    .line 2264
    .line 2265
    iget-object v11, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;
    :try_end_8da
    .catch Ljava/lang/Exception; {:try_start_8d3 .. :try_end_8da} :catch_99b
    .catchall {:try_start_8d3 .. :try_end_8da} :catchall_902

    .line 2266
    .line 2267
    move-object/from16 v31, v0

    .line 2268
    .line 2269
    move-object/from16 v35, v9

    .line 2270
    .line 2271
    move-object/from16 v36, v11

    .line 2272
    .line 2273
    :try_start_8e0
    invoke-static/range {v31 .. v36}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->invokeSuspend$readProgress(Ljava/io/File;Ljava/util/concurrent/atomic/AtomicLong;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/xuannguyen/cmtoppo/MainViewModel;)V
    :try_end_8e3
    .catchall {:try_start_8e0 .. :try_end_8e3} :catchall_8e8

    .line 2274
    .line 2275
    .line 2276
    move-object/from16 v12, v33

    .line 2277
    .line 2278
    move-object/from16 v9, v34

    .line 2279
    .line 2280
    goto :goto_8f0

    .line 2281
    :catchall_8e8
    move-exception v0

    .line 2282
    move-object/from16 v12, v33

    .line 2283
    .line 2284
    move-object/from16 v9, v34

    .line 2285
    .line 2286
    :try_start_8ed
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 2287
    .line 2288
    .line 2289
    :goto_8f0
    iget-object v0, v9, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2290
    .line 2291
    check-cast v0, Ljava/lang/CharSequence;

    .line 2292
    .line 2293
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 2294
    .line 2295
    .line 2296
    move-result v0

    .line 2297
    if-nez v0, :cond_910

    .line 2298
    .line 2299
    iget-object v0, v9, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2300
    .line 2301
    check-cast v0, Ljava/lang/String;

    .line 2302
    .line 2303
    invoke-virtual {v2, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V

    .line 2304
    .line 2305
    .line 2306
    goto :goto_910

    .line 2307
    :catchall_902
    move-exception v0

    .line 2308
    move-object v11, v1

    .line 2309
    move-object v13, v2

    .line 2310
    move-wide v2, v4

    .line 2311
    :goto_906
    move-object v8, v7

    .line 2312
    goto/16 :goto_6d

    .line 2313
    .line 2314
    :catch_909
    move-exception v0

    .line 2315
    :goto_90a
    move-object v11, v1

    .line 2316
    move-object v13, v2

    .line 2317
    move-wide v3, v4

    .line 2318
    move-object v9, v12

    .line 2319
    goto/16 :goto_db

    .line 2320
    .line 2321
    :cond_910
    :goto_910
    sget-object v0, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 2322
    .line 2323
    sget-object v0, Lkotlinx/coroutines/internal/MainDispatcherLoader;->dispatcher:Lkotlinx/coroutines/android/HandlerContext;

    .line 2324
    .line 2325
    invoke-virtual {v0}, Lkotlinx/coroutines/android/HandlerContext;->getImmediate()Lkotlinx/coroutines/android/HandlerContext;

    .line 2326
    .line 2327
    .line 2328
    move-result-object v0

    .line 2329
    new-instance v9, Lcom/xuannguyen/cmtoppo/MainViewModel$reboot$2$1;
    :try_end_91a
    .catch Ljava/lang/Exception; {:try_start_8ed .. :try_end_91a} :catch_909
    .catchall {:try_start_8ed .. :try_end_91a} :catchall_902

    .line 2330
    .line 2331
    const/16 v11, 0x8

    .line 2332
    .line 2333
    const/4 v13, 0x0

    .line 2334
    :try_start_91d
    invoke-direct {v9, v2, v13, v11}, Lcom/xuannguyen/cmtoppo/MainViewModel$reboot$2$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/coroutines/Continuation;B)V

    .line 2335
    .line 2336
    .line 2337
    iput-object v8, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$0:Ljava/lang/Object;

    .line 2338
    .line 2339
    iput-object v10, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 2340
    .line 2341
    iput-object v13, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$2:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 2342
    .line 2343
    iput-object v12, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2344
    .line 2345
    iput-object v13, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$4:Ljava/util/concurrent/atomic/AtomicLong;

    .line 2346
    .line 2347
    iput-object v13, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$5:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2348
    .line 2349
    iput-object v13, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$6:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2350
    .line 2351
    iput-object v7, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 2352
    .line 2353
    iput-object v13, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$8:Ljava/lang/Object;

    .line 2354
    .line 2355
    iput-object v13, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$9:Ljava/lang/Object;

    .line 2356
    .line 2357
    iput-object v13, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$11:Ljava/lang/Object;

    .line 2358
    .line 2359
    iput-object v13, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$13:Ljava/lang/String;

    .line 2360
    .line 2361
    iput-object v13, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$14:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 2362
    .line 2363
    iput-object v13, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$15:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2364
    .line 2365
    iput-wide v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 2366
    .line 2367
    iput-wide v14, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 2368
    .line 2369
    iput-boolean v3, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->Z$0:Z

    .line 2370
    .line 2371
    const/16 v3, 0x9

    .line 2372
    .line 2373
    iput-byte v3, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->label:B

    .line 2374
    .line 2375
    invoke-static {v0, v9, v6}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2376
    .line 2377
    .line 2378
    move-result-object v0
    :try_end_94a
    .catch Ljava/lang/Exception; {:try_start_91d .. :try_end_94a} :catch_997
    .catchall {:try_start_91d .. :try_end_94a} :catchall_902

    .line 2379
    if-ne v0, v1, :cond_94e

    .line 2380
    .line 2381
    goto/16 :goto_6c2

    .line 2382
    .line 2383
    :cond_94e
    move-object v3, v10

    .line 2384
    move-object v10, v12

    .line 2385
    :goto_950
    if-eqz v28, :cond_96e

    .line 2386
    .line 2387
    :try_start_952
    iget-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2388
    .line 2389
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 2390
    .line 2391
    invoke-interface {v0}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->rootAvailable()Z

    .line 2392
    .line 2393
    .line 2394
    move-result v0

    .line 2395
    if-eqz v0, :cond_95d

    .line 2396
    .line 2397
    goto :goto_97f

    .line 2398
    :cond_95d
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2399
    .line 2400
    move-object/from16 v9, v44

    .line 2401
    .line 2402
    invoke-direct {v0, v9}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 2403
    .line 2404
    .line 2405
    throw v0
    :try_end_965
    .catch Ljava/lang/Exception; {:try_start_952 .. :try_end_965} :catch_965
    .catchall {:try_start_952 .. :try_end_965} :catchall_902

    .line 2406
    :catch_965
    move-exception v0

    .line 2407
    :goto_966
    move-object v11, v1

    .line 2408
    move-object v13, v2

    .line 2409
    move-object v9, v10

    .line 2410
    const/4 v1, 0x0

    .line 2411
    move-object v10, v3

    .line 2412
    :goto_96b
    move-wide v3, v4

    .line 2413
    goto/16 :goto_dc

    .line 2414
    .line 2415
    :cond_96e
    :try_start_96e
    iget-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2416
    .line 2417
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 2418
    .line 2419
    invoke-virtual/range {p1 .. p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 2420
    .line 2421
    .line 2422
    move-result-object v9

    .line 2423
    invoke-interface {v0, v9}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->probe(Ljava/lang/String;)Ljava/lang/String;

    .line 2424
    .line 2425
    .line 2426
    move-result-object v0
    :try_end_97a
    .catch Ljava/lang/Exception; {:try_start_96e .. :try_end_97a} :catch_994
    .catchall {:try_start_96e .. :try_end_97a} :catchall_902

    .line 2427
    if-eqz v0, :cond_988

    .line 2428
    .line 2429
    :try_start_97c
    invoke-virtual {v2, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V

    .line 2430
    .line 2431
    .line 2432
    :goto_97f
    move-object v11, v1

    .line 2433
    move-object v1, v2

    .line 2434
    move-object v9, v10

    .line 2435
    move-object v10, v3

    .line 2436
    move-wide v2, v14

    .line 2437
    move-object v14, v7

    .line 2438
    :goto_985
    const/4 v15, 0x0

    .line 2439
    goto/16 :goto_f4f

    .line 2440
    .line 2441
    :cond_988
    const/4 v13, 0x0

    .line 2442
    new-array v0, v13, [Ljava/lang/Object;

    .line 2443
    .line 2444
    const v9, 0x7f0b0127

    .line 2445
    .line 2446
    .line 2447
    invoke-static {v9, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->failText(I[Ljava/lang/Object;)V

    .line 2448
    .line 2449
    .line 2450
    const/16 v30, 0x0

    .line 2451
    .line 2452
    throw v30
    :try_end_994
    .catch Ljava/lang/Exception; {:try_start_97c .. :try_end_994} :catch_965
    .catchall {:try_start_97c .. :try_end_994} :catchall_902

    .line 2453
    :catch_994
    move-exception v0

    .line 2454
    const/4 v13, 0x0

    .line 2455
    goto :goto_966

    .line 2456
    :catch_997
    move-exception v0

    .line 2457
    const/4 v13, 0x0

    .line 2458
    goto/16 :goto_90a

    .line 2459
    .line 2460
    :catch_99b
    move-exception v0

    .line 2461
    move-object/from16 v12, v33

    .line 2462
    .line 2463
    goto/16 :goto_90a

    .line 2464
    .line 2465
    :catchall_9a0
    move-exception v0

    .line 2466
    move-object/from16 v26, v2

    .line 2467
    .line 2468
    move-object/from16 v22, v3

    .line 2469
    .line 2470
    move-object/from16 v35, v4

    .line 2471
    .line 2472
    move-object/from16 v2, v25

    .line 2473
    .line 2474
    move-object/from16 v1, v32

    .line 2475
    .line 2476
    const/4 v13, 0x0

    .line 2477
    move-object/from16 v21, v10

    .line 2478
    .line 2479
    move-wide v4, v14

    .line 2480
    move-object/from16 v20, v26

    .line 2481
    .line 2482
    move-object v14, v9

    .line 2483
    move-wide v9, v11

    .line 2484
    move v15, v13

    .line 2485
    goto/16 :goto_885

    .line 2486
    .line 2487
    :catch_9b6
    move-exception v0

    .line 2488
    move/from16 v23, v1

    .line 2489
    .line 2490
    move-object/from16 v26, v2

    .line 2491
    .line 2492
    move-object/from16 v22, v3

    .line 2493
    .line 2494
    move-object/from16 v35, v4

    .line 2495
    .line 2496
    move-object/from16 v2, v25

    .line 2497
    .line 2498
    move-object/from16 v1, v32

    .line 2499
    .line 2500
    const/4 v3, 0x0

    .line 2501
    goto/16 :goto_866

    .line 2502
    .line 2503
    :catchall_9c6
    move-exception v0

    .line 2504
    move-object v1, v7

    .line 2505
    move-object v2, v10

    .line 2506
    :goto_9c9
    const/4 v3, 0x0

    .line 2507
    :goto_9ca
    move-object v11, v1

    .line 2508
    move-object v1, v2

    .line 2509
    move-object/from16 v21, v13

    .line 2510
    .line 2511
    move-object/from16 v20, v14

    .line 2512
    .line 2513
    move-object/from16 v14, v19

    .line 2514
    .line 2515
    move-object/from16 v12, v22

    .line 2516
    .line 2517
    move-wide/from16 v4, v26

    .line 2518
    .line 2519
    move-wide/from16 v9, v33

    .line 2520
    .line 2521
    move-object/from16 v7, v35

    .line 2522
    .line 2523
    move-object v2, v0

    .line 2524
    move-object/from16 v22, v15

    .line 2525
    .line 2526
    move v15, v3

    .line 2527
    goto/16 :goto_eb6

    .line 2528
    .line 2529
    :catch_9e0
    move-exception v0

    .line 2530
    move-object v1, v7

    .line 2531
    move-object/from16 p1, v9

    .line 2532
    .line 2533
    move-object v2, v10

    .line 2534
    :goto_9e5
    const/4 v3, 0x0

    .line 2535
    :goto_9e6
    move-object v4, v0

    .line 2536
    move-object/from16 v32, v1

    .line 2537
    .line 2538
    move-object v3, v13

    .line 2539
    move-object v1, v15

    .line 2540
    move-object/from16 v10, v19

    .line 2541
    .line 2542
    move-object/from16 v7, v22

    .line 2543
    .line 2544
    move/from16 v5, v24

    .line 2545
    .line 2546
    move-wide/from16 v11, v33

    .line 2547
    .line 2548
    :goto_9f3
    move-object/from16 v9, v35

    .line 2549
    .line 2550
    move-object/from16 v13, v38

    .line 2551
    .line 2552
    move-object/from16 v19, v14

    .line 2553
    .line 2554
    move-wide/from16 v14, v26

    .line 2555
    .line 2556
    goto/16 :goto_b27

    .line 2557
    .line 2558
    :catchall_9fd
    move-exception v0

    .line 2559
    move-object/from16 v22, v3

    .line 2560
    .line 2561
    move-object/from16 v35, v4

    .line 2562
    .line 2563
    move-object/from16 v19, v5

    .line 2564
    .line 2565
    move-object v2, v10

    .line 2566
    move-wide/from16 v26, v11

    .line 2567
    .line 2568
    :goto_a07
    move-object/from16 v1, v29

    .line 2569
    .line 2570
    goto :goto_9c9

    .line 2571
    :catch_a0a
    move-exception v0

    .line 2572
    move-object/from16 v38, v2

    .line 2573
    .line 2574
    move-object/from16 v22, v3

    .line 2575
    .line 2576
    move-object/from16 v35, v4

    .line 2577
    .line 2578
    move-object/from16 v19, v5

    .line 2579
    .line 2580
    move/from16 v24, v7

    .line 2581
    .line 2582
    :goto_a15
    move-object/from16 p1, v9

    .line 2583
    .line 2584
    move-object v2, v10

    .line 2585
    move-wide/from16 v26, v11

    .line 2586
    .line 2587
    move-object/from16 v1, v29

    .line 2588
    .line 2589
    goto :goto_9e5

    .line 2590
    :catch_a1d
    move-exception v0

    .line 2591
    move-object/from16 v38, v2

    .line 2592
    .line 2593
    move-object/from16 v22, v3

    .line 2594
    .line 2595
    move-object/from16 v35, v4

    .line 2596
    .line 2597
    move-object/from16 v19, v5

    .line 2598
    .line 2599
    goto :goto_a15

    .line 2600
    :catchall_a27
    move-exception v0

    .line 2601
    move-object/from16 v22, v3

    .line 2602
    .line 2603
    move-object/from16 v35, v4

    .line 2604
    .line 2605
    move-object/from16 v19, v5

    .line 2606
    .line 2607
    move-object v2, v10

    .line 2608
    move-wide/from16 v33, v11

    .line 2609
    .line 2610
    goto :goto_a07

    .line 2611
    :catch_a32
    move-exception v0

    .line 2612
    move-object/from16 v38, v2

    .line 2613
    .line 2614
    move-object/from16 v22, v3

    .line 2615
    .line 2616
    move-object/from16 v35, v4

    .line 2617
    .line 2618
    move-object/from16 v19, v5

    .line 2619
    .line 2620
    move-object/from16 p1, v9

    .line 2621
    .line 2622
    move-object v2, v10

    .line 2623
    move-wide/from16 v33, v11

    .line 2624
    .line 2625
    move-object/from16 v1, v29

    .line 2626
    .line 2627
    const/4 v3, 0x0

    .line 2628
    move-object v4, v0

    .line 2629
    move-object/from16 v32, v1

    .line 2630
    .line 2631
    move-object v3, v13

    .line 2632
    move-object v1, v15

    .line 2633
    move-object/from16 v10, v19

    .line 2634
    .line 2635
    move-object/from16 v7, v22

    .line 2636
    .line 2637
    move/from16 v5, v24

    .line 2638
    .line 2639
    goto :goto_9f3

    .line 2640
    :catchall_a4f
    move-exception v0

    .line 2641
    move-object/from16 v22, v3

    .line 2642
    .line 2643
    move-object/from16 v35, v4

    .line 2644
    .line 2645
    move-object/from16 v19, v5

    .line 2646
    .line 2647
    move-object v2, v10

    .line 2648
    move-object/from16 v1, v29

    .line 2649
    .line 2650
    move-wide/from16 v33, v45

    .line 2651
    .line 2652
    goto/16 :goto_9c9

    .line 2653
    .line 2654
    :catch_a5d
    move-exception v0

    .line 2655
    move-object/from16 v38, v2

    .line 2656
    .line 2657
    move-object/from16 v22, v3

    .line 2658
    .line 2659
    move-object/from16 v35, v4

    .line 2660
    .line 2661
    move-object/from16 v19, v5

    .line 2662
    .line 2663
    move-object/from16 p1, v9

    .line 2664
    .line 2665
    move-object v2, v10

    .line 2666
    move-object/from16 v1, v29

    .line 2667
    .line 2668
    move-wide/from16 v33, v45

    .line 2669
    .line 2670
    goto/16 :goto_9e5

    .line 2671
    .line 2672
    :catchall_a6f
    move-exception v0

    .line 2673
    move-object/from16 v22, v3

    .line 2674
    .line 2675
    move-object/from16 v19, v5

    .line 2676
    .line 2677
    move-object/from16 v2, v27

    .line 2678
    .line 2679
    move-object/from16 v1, v29

    .line 2680
    .line 2681
    move-object/from16 v13, v40

    .line 2682
    .line 2683
    :goto_a7a
    move-wide/from16 v33, v45

    .line 2684
    .line 2685
    const/4 v3, 0x0

    .line 2686
    :goto_a7d
    move-wide/from16 v26, v14

    .line 2687
    .line 2688
    :goto_a7f
    move-object v15, v10

    .line 2689
    move-object v14, v12

    .line 2690
    goto/16 :goto_9ca

    .line 2691
    .line 2692
    :catch_a83
    move-exception v0

    .line 2693
    move-object/from16 v22, v3

    .line 2694
    .line 2695
    move-object/from16 p1, v4

    .line 2696
    .line 2697
    move-object/from16 v47, v19

    .line 2698
    .line 2699
    move/from16 v28, v24

    .line 2700
    .line 2701
    move-object/from16 v2, v27

    .line 2702
    .line 2703
    move-object/from16 v1, v29

    .line 2704
    .line 2705
    move-wide/from16 v33, v45

    .line 2706
    .line 2707
    const/4 v3, 0x0

    .line 2708
    move-object/from16 v19, v5

    .line 2709
    .line 2710
    move/from16 v24, v13

    .line 2711
    .line 2712
    move-wide/from16 v26, v14

    .line 2713
    .line 2714
    move-object/from16 v13, v40

    .line 2715
    .line 2716
    :goto_a9b
    move-object v15, v10

    .line 2717
    move-object v14, v12

    .line 2718
    goto/16 :goto_9e6

    .line 2719
    .line 2720
    :catchall_a9f
    move-exception v0

    .line 2721
    move-object/from16 v22, v3

    .line 2722
    .line 2723
    move-object/from16 v19, v5

    .line 2724
    .line 2725
    move-object v13, v9

    .line 2726
    move-object/from16 v2, v27

    .line 2727
    .line 2728
    move-object/from16 v1, v29

    .line 2729
    .line 2730
    goto :goto_a7a

    .line 2731
    :catch_aaa
    move-exception v0

    .line 2732
    move-object/from16 v22, v3

    .line 2733
    .line 2734
    move-object/from16 p1, v4

    .line 2735
    .line 2736
    move-object/from16 v47, v19

    .line 2737
    .line 2738
    move/from16 v28, v24

    .line 2739
    .line 2740
    move-object/from16 v2, v27

    .line 2741
    .line 2742
    move-object/from16 v1, v29

    .line 2743
    .line 2744
    move-wide/from16 v33, v45

    .line 2745
    .line 2746
    const/4 v3, 0x0

    .line 2747
    :goto_aba
    move-object/from16 v19, v5

    .line 2748
    .line 2749
    move/from16 v24, v13

    .line 2750
    .line 2751
    move-wide/from16 v26, v14

    .line 2752
    .line 2753
    move-object v13, v9

    .line 2754
    goto :goto_a9b

    .line 2755
    :catchall_ac2
    move-exception v0

    .line 2756
    move-object/from16 v22, v3

    .line 2757
    .line 2758
    move-object/from16 v19, v5

    .line 2759
    .line 2760
    move v3, v7

    .line 2761
    move-object v13, v9

    .line 2762
    move-object/from16 v2, v27

    .line 2763
    .line 2764
    move-object/from16 v1, v29

    .line 2765
    .line 2766
    move-wide/from16 v33, v45

    .line 2767
    .line 2768
    goto :goto_a7d

    .line 2769
    :catch_ad0
    move-exception v0

    .line 2770
    move-object/from16 v22, v3

    .line 2771
    .line 2772
    move-object/from16 p1, v4

    .line 2773
    .line 2774
    move v3, v7

    .line 2775
    move-object/from16 v47, v19

    .line 2776
    .line 2777
    move/from16 v28, v24

    .line 2778
    .line 2779
    move-object/from16 v2, v27

    .line 2780
    .line 2781
    move-object/from16 v1, v29

    .line 2782
    .line 2783
    move-wide/from16 v33, v45

    .line 2784
    .line 2785
    goto :goto_aba

    .line 2786
    :catchall_ae1
    move-exception v0

    .line 2787
    move-object/from16 v22, v3

    .line 2788
    .line 2789
    move-object/from16 v19, v5

    .line 2790
    .line 2791
    move-object v13, v9

    .line 2792
    move-object v2, v11

    .line 2793
    move-wide/from16 v26, v14

    .line 2794
    .line 2795
    move-object/from16 v1, v29

    .line 2796
    .line 2797
    :goto_aec
    move-wide/from16 v33, v45

    .line 2798
    .line 2799
    const/4 v3, 0x0

    .line 2800
    goto :goto_a7f

    .line 2801
    :catch_af0
    move-exception v0

    .line 2802
    :goto_af1
    move-object/from16 v22, v3

    .line 2803
    .line 2804
    move-object/from16 p1, v4

    .line 2805
    .line 2806
    move-object v2, v11

    .line 2807
    move-wide/from16 v26, v14

    .line 2808
    .line 2809
    move-object/from16 v47, v19

    .line 2810
    .line 2811
    move/from16 v28, v24

    .line 2812
    .line 2813
    move-object/from16 v1, v29

    .line 2814
    .line 2815
    :goto_afe
    move-wide/from16 v33, v45

    .line 2816
    .line 2817
    const/4 v3, 0x0

    .line 2818
    move-object/from16 v19, v5

    .line 2819
    .line 2820
    move-object v15, v10

    .line 2821
    move-object v14, v12

    .line 2822
    move/from16 v24, v13

    .line 2823
    .line 2824
    move-object v13, v9

    .line 2825
    goto/16 :goto_9e6

    .line 2826
    .line 2827
    :catch_b0a
    move-exception v0

    .line 2828
    move-object/from16 v38, v2

    .line 2829
    .line 2830
    goto :goto_af1

    .line 2831
    :catchall_b0e
    move-exception v0

    .line 2832
    move-object/from16 v22, v3

    .line 2833
    .line 2834
    move-object/from16 v19, v5

    .line 2835
    .line 2836
    move-object v13, v9

    .line 2837
    move-object v2, v11

    .line 2838
    move-wide/from16 v26, v14

    .line 2839
    .line 2840
    goto :goto_aec

    .line 2841
    :catch_b18
    move-exception v0

    .line 2842
    move-object/from16 v38, v2

    .line 2843
    .line 2844
    move-object/from16 v22, v3

    .line 2845
    .line 2846
    move-object/from16 p1, v4

    .line 2847
    .line 2848
    move-object v2, v11

    .line 2849
    move-wide/from16 v26, v14

    .line 2850
    .line 2851
    move-object/from16 v47, v19

    .line 2852
    .line 2853
    move/from16 v28, v24

    .line 2854
    .line 2855
    goto :goto_afe

    .line 2856
    :goto_b27
    :try_start_b27
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/RootLog;->ansi:Lkotlin/text/Regex;

    .line 2857
    .line 2858
    iget-object v0, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2859
    .line 2860
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 2861
    .line 2862
    invoke-interface {v0}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->rootLog()Ljava/lang/String;

    .line 2863
    .line 2864
    .line 2865
    move-result-object v0

    .line 2866
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_b34
    .catchall {:try_start_b27 .. :try_end_b34} :catchall_b48

    .line 2867
    .line 2868
    .line 2869
    move-wide/from16 v22, v14

    .line 2870
    .line 2871
    :try_start_b36
    invoke-virtual/range {v19 .. v19}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 2872
    .line 2873
    .line 2874
    move-result-wide v14
    :try_end_b3a
    .catchall {:try_start_b36 .. :try_end_b3a} :catchall_b44

    .line 2875
    move-wide/from16 v24, v11

    .line 2876
    .line 2877
    const/4 v11, 0x0

    .line 2878
    :try_start_b3d
    invoke-static {v0, v14, v15, v11}, Lcom/xuannguyen/cmtoppo/core/RootLog;->failure(Ljava/lang/String;JLjava/lang/Integer;)Ljava/lang/String;

    .line 2879
    .line 2880
    .line 2881
    move-result-object v0
    :try_end_b41
    .catchall {:try_start_b3d .. :try_end_b41} :catchall_b42

    .line 2882
    goto :goto_b51

    .line 2883
    :catchall_b42
    move-exception v0

    .line 2884
    goto :goto_b4d

    .line 2885
    :catchall_b44
    move-exception v0

    .line 2886
    move-wide/from16 v24, v11

    .line 2887
    .line 2888
    goto :goto_b4d

    .line 2889
    :catchall_b48
    move-exception v0

    .line 2890
    move-wide/from16 v24, v11

    .line 2891
    .line 2892
    move-wide/from16 v22, v14

    .line 2893
    .line 2894
    :goto_b4d
    :try_start_b4d
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 2895
    .line 2896
    .line 2897
    move-result-object v0

    .line 2898
    :goto_b51
    instance-of v11, v0, Lkotlin/Result$Failure;

    .line 2899
    .line 2900
    if-eqz v11, :cond_b56

    .line 2901
    .line 2902
    const/4 v0, 0x0

    .line 2903
    :cond_b56
    check-cast v0, Ljava/lang/String;

    .line 2904
    .line 2905
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/UiTextKt;->userText(Ljava/lang/Throwable;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 2906
    .line 2907
    .line 2908
    move-result-object v11

    .line 2909
    iget v11, v11, Lcom/xuannguyen/cmtoppo/UiText;->resource:I
    :try_end_b5e
    .catchall {:try_start_b4d .. :try_end_b5e} :catchall_e8f

    .line 2910
    .line 2911
    const v12, 0x7f0b0175

    .line 2912
    .line 2913
    .line 2914
    if-eq v11, v12, :cond_b7f

    .line 2915
    .line 2916
    :try_start_b63
    invoke-static {v9, v0, v5}, Lcom/xuannguyen/cmtoppo/core/RootLog;->rebootsOnFailure(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Z)Z

    .line 2917
    .line 2918
    .line 2919
    move-result v0

    .line 2920
    if-eqz v0, :cond_b6a

    .line 2921
    .line 2922
    goto :goto_b7f

    .line 2923
    :cond_b6a
    throw v4
    :try_end_b6b
    .catchall {:try_start_b63 .. :try_end_b6b} :catchall_b6b

    .line 2924
    :catchall_b6b
    move-exception v0

    .line 2925
    move-object/from16 v21, v3

    .line 2926
    .line 2927
    move-object v12, v7

    .line 2928
    move-object v7, v9

    .line 2929
    move-object v14, v10

    .line 2930
    move-object/from16 v20, v19

    .line 2931
    .line 2932
    move-wide/from16 v4, v22

    .line 2933
    .line 2934
    move-wide/from16 v9, v24

    .line 2935
    .line 2936
    move-object/from16 v11, v32

    .line 2937
    .line 2938
    const/4 v15, 0x0

    .line 2939
    move-object/from16 v22, v1

    .line 2940
    .line 2941
    move-object v1, v2

    .line 2942
    goto/16 :goto_14c

    .line 2943
    .line 2944
    :cond_b7f
    :goto_b7f
    if-nez v31, :cond_ea5

    .line 2945
    .line 2946
    if-nez v28, :cond_ea5

    .line 2947
    .line 2948
    :try_start_b83
    iget-object v0, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2949
    .line 2950
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 2951
    .line 2952
    invoke-interface {v0}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->rootLog()Ljava/lang/String;

    .line 2953
    .line 2954
    .line 2955
    move-result-object v0
    :try_end_b8b
    .catchall {:try_start_b83 .. :try_end_b8b} :catchall_e8f

    .line 2956
    :try_start_b8b
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()V

    .line 2957
    .line 2958
    .line 2959
    sget-object v11, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;
    :try_end_b90
    .catchall {:try_start_b8b .. :try_end_b90} :catchall_e99

    .line 2960
    .line 2961
    :try_start_b90
    new-instance v12, Lcom/xuannguyen/cmtoppo/MainViewModel$reboot$2$1;

    .line 2962
    .line 2963
    const/16 v14, 0xb

    .line 2964
    .line 2965
    const/4 v15, 0x0

    .line 2966
    invoke-direct {v12, v2, v15, v14}, Lcom/xuannguyen/cmtoppo/MainViewModel$reboot$2$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/coroutines/Continuation;B)V

    .line 2967
    .line 2968
    .line 2969
    iput-object v8, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$0:Ljava/lang/Object;

    .line 2970
    .line 2971
    iput-object v9, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 2972
    .line 2973
    iput-object v13, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$2:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 2974
    .line 2975
    iput-object v3, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;
    :try_end_ba0
    .catchall {:try_start_b90 .. :try_end_ba0} :catchall_e8f

    .line 2976
    .line 2977
    move-object/from16 v14, v19

    .line 2978
    .line 2979
    :try_start_ba2
    iput-object v14, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$4:Ljava/util/concurrent/atomic/AtomicLong;

    .line 2980
    .line 2981
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$5:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2982
    .line 2983
    iput-object v10, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$6:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2984
    .line 2985
    iput-object v7, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 2986
    .line 2987
    const/4 v15, 0x0

    .line 2988
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$8:Ljava/lang/Object;

    .line 2989
    .line 2990
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$9:Ljava/lang/Object;

    .line 2991
    .line 2992
    iput-object v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$11:Ljava/lang/Object;

    .line 2993
    .line 2994
    iput-object v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$13:Ljava/lang/String;

    .line 2995
    .line 2996
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$14:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 2997
    .line 2998
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$15:Lkotlin/jvm/internal/Ref$ObjectRef;
    :try_end_bb7
    .catchall {:try_start_ba2 .. :try_end_bb7} :catchall_e89

    .line 2999
    .line 3000
    move-object v15, v3

    .line 3001
    move-object/from16 v19, v4

    .line 3002
    .line 3003
    move-wide/from16 v3, v24

    .line 3004
    .line 3005
    :try_start_bbc
    iput-wide v3, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J
    :try_end_bbe
    .catchall {:try_start_bbc .. :try_end_bbe} :catchall_e7e

    .line 3006
    .line 3007
    move-wide/from16 v24, v3

    .line 3008
    .line 3009
    move-wide/from16 v3, v22

    .line 3010
    .line 3011
    :try_start_bc2
    iput-wide v3, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 3012
    .line 3013
    iput-boolean v5, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->Z$0:Z
    :try_end_bc6
    .catchall {:try_start_bc2 .. :try_end_bc6} :catchall_e7a

    .line 3014
    .line 3015
    move-object/from16 v21, v1

    .line 3016
    .line 3017
    const/4 v1, 0x5

    .line 3018
    :try_start_bc9
    iput-byte v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->label:B

    .line 3019
    .line 3020
    invoke-static {v11, v12, v6}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 3021
    .line 3022
    .line 3023
    move-result-object v1
    :try_end_bcf
    .catchall {:try_start_bc9 .. :try_end_bcf} :catchall_e64

    .line 3024
    move-object/from16 v11, v32

    .line 3025
    .line 3026
    if-ne v1, v11, :cond_bd5

    .line 3027
    .line 3028
    goto/16 :goto_124e

    .line 3029
    .line 3030
    :cond_bd5
    move v12, v5

    .line 3031
    move-object v5, v0

    .line 3032
    move v0, v12

    .line 3033
    move-object v12, v10

    .line 3034
    move-object/from16 v32, v11

    .line 3035
    .line 3036
    move-object/from16 v11, v21

    .line 3037
    .line 3038
    move-wide/from16 v21, v3

    .line 3039
    .line 3040
    move-object v3, v14

    .line 3041
    move-object/from16 v14, v19

    .line 3042
    .line 3043
    move-object/from16 v19, v1

    .line 3044
    .line 3045
    move-object v1, v7

    .line 3046
    move-object v7, v9

    .line 3047
    move-wide/from16 v9, v24

    .line 3048
    .line 3049
    :goto_be8
    :try_start_be8
    move-object/from16 v4, v19

    .line 3050
    .line 3051
    check-cast v4, Lcom/xuannguyen/cmtoppo/DeviceInfo;
    :try_end_bec
    .catchall {:try_start_be8 .. :try_end_bec} :catchall_e49

    .line 3052
    .line 3053
    :try_start_bec
    sget-object v19, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 3054
    .line 3055
    sget-object v19, Lkotlinx/coroutines/internal/MainDispatcherLoader;->dispatcher:Lkotlinx/coroutines/android/HandlerContext;
    :try_end_bf0
    .catchall {:try_start_bec .. :try_end_bf0} :catchall_e5c

    .line 3056
    .line 3057
    move-wide/from16 v23, v9

    .line 3058
    .line 3059
    :try_start_bf2
    invoke-virtual/range {v19 .. v19}, Lkotlinx/coroutines/android/HandlerContext;->getImmediate()Lkotlinx/coroutines/android/HandlerContext;

    .line 3060
    .line 3061
    .line 3062
    move-result-object v9

    .line 3063
    new-instance v10, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$4;

    .line 3064
    .line 3065
    move-object/from16 v25, v5

    .line 3066
    .line 3067
    move-object/from16 v19, v9

    .line 3068
    .line 3069
    const/4 v5, 0x0

    .line 3070
    const/4 v9, 0x3

    .line 3071
    invoke-direct {v10, v2, v4, v5, v9}, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$4;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lcom/xuannguyen/cmtoppo/DeviceInfo;Lkotlin/coroutines/Continuation;B)V

    .line 3072
    .line 3073
    .line 3074
    iput-object v8, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$0:Ljava/lang/Object;

    .line 3075
    .line 3076
    iput-object v7, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 3077
    .line 3078
    iput-object v13, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$2:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 3079
    .line 3080
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3081
    .line 3082
    iput-object v3, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$4:Ljava/util/concurrent/atomic/AtomicLong;

    .line 3083
    .line 3084
    iput-object v11, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$5:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3085
    .line 3086
    iput-object v12, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$6:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3087
    .line 3088
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 3089
    .line 3090
    const/4 v5, 0x0

    .line 3091
    iput-object v5, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$8:Ljava/lang/Object;

    .line 3092
    .line 3093
    iput-object v5, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$9:Ljava/lang/Object;

    .line 3094
    .line 3095
    iput-object v14, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$11:Ljava/lang/Object;

    .line 3096
    .line 3097
    move-object/from16 v5, v25

    .line 3098
    .line 3099
    iput-object v5, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$13:Ljava/lang/String;

    .line 3100
    .line 3101
    iput-object v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$14:Lcom/xuannguyen/cmtoppo/DeviceInfo;
    :try_end_c1e
    .catchall {:try_start_bf2 .. :try_end_c1e} :catchall_e51

    .line 3102
    .line 3103
    move-object/from16 v25, v10

    .line 3104
    .line 3105
    move-wide/from16 v9, v23

    .line 3106
    .line 3107
    :try_start_c22
    iput-wide v9, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J
    :try_end_c24
    .catchall {:try_start_c22 .. :try_end_c24} :catchall_e49

    .line 3108
    .line 3109
    move-object/from16 v23, v3

    .line 3110
    .line 3111
    move-object/from16 v24, v4

    .line 3112
    .line 3113
    move-wide/from16 v3, v21

    .line 3114
    .line 3115
    :try_start_c2a
    iput-wide v3, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 3116
    .line 3117
    iput-boolean v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->Z$0:Z
    :try_end_c2e
    .catchall {:try_start_c2a .. :try_end_c2e} :catchall_e45

    .line 3118
    .line 3119
    move-object/from16 v21, v1

    .line 3120
    .line 3121
    const/4 v1, 0x6

    .line 3122
    :try_start_c31
    iput-byte v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->label:B
    :try_end_c33
    .catchall {:try_start_c31 .. :try_end_c33} :catchall_e40

    .line 3123
    .line 3124
    move-wide/from16 v28, v3

    .line 3125
    .line 3126
    move-object/from16 v1, v19

    .line 3127
    .line 3128
    move-object/from16 v3, v25

    .line 3129
    .line 3130
    :try_start_c39
    invoke-static {v1, v3, v6}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 3131
    .line 3132
    .line 3133
    move-result-object v1
    :try_end_c3d
    .catchall {:try_start_c39 .. :try_end_c3d} :catchall_e2f

    .line 3134
    move-object/from16 v3, v32

    .line 3135
    .line 3136
    if-ne v1, v3, :cond_c44

    .line 3137
    .line 3138
    :goto_c41
    move-object v11, v3

    .line 3139
    goto/16 :goto_124e

    .line 3140
    .line 3141
    :cond_c44
    move-object/from16 v34, v5

    .line 3142
    .line 3143
    move-object v1, v7

    .line 3144
    move-object/from16 v38, v11

    .line 3145
    .line 3146
    move-object/from16 v39, v12

    .line 3147
    .line 3148
    move-object/from16 v32, v13

    .line 3149
    .line 3150
    move-object/from16 v37, v15

    .line 3151
    .line 3152
    move-object/from16 v12, v21

    .line 3153
    .line 3154
    move-object/from16 v35, v23

    .line 3155
    .line 3156
    move-object/from16 v7, v24

    .line 3157
    .line 3158
    move-wide/from16 v4, v28

    .line 3159
    .line 3160
    :goto_c57
    :try_start_c57
    invoke-virtual {v2}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getSupportedSource()Z

    .line 3161
    .line 3162
    .line 3163
    move-result v11

    .line 3164
    if-eqz v11, :cond_e18

    .line 3165
    .line 3166
    invoke-static {v7, v1}, Lcom/xuannguyen/cmtoppo/DeviceKt;->bootStateAllowed(Lcom/xuannguyen/cmtoppo/DeviceInfo;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 3167
    .line 3168
    .line 3169
    move-result v11

    .line 3170
    if-eqz v11, :cond_e18

    .line 3171
    .line 3172
    iget-boolean v11, v7, Lcom/xuannguyen/cmtoppo/DeviceInfo;->bootCompleted:Z

    .line 3173
    .line 3174
    if-eqz v11, :cond_e18

    .line 3175
    .line 3176
    const-string v11, "source.slot"

    .line 3177
    .line 3178
    const/16 v13, 0x40

    .line 3179
    .line 3180
    move-object/from16 v15, p1

    .line 3181
    .line 3182
    invoke-static {v15, v11, v13}, Lkotlin/TuplesKt;->readBoundedText(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 3183
    .line 3184
    .line 3185
    move-result-object v11
    :try_end_c71
    .catchall {:try_start_c57 .. :try_end_c71} :catchall_e09

    .line 3186
    if-eqz v11, :cond_c8b

    .line 3187
    .line 3188
    :try_start_c73
    invoke-static {v11}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 3189
    .line 3190
    .line 3191
    move-result-object v11

    .line 3192
    invoke-virtual {v11}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 3193
    .line 3194
    .line 3195
    move-result-object v11
    :try_end_c7b
    .catchall {:try_start_c73 .. :try_end_c7b} :catchall_c7c

    .line 3196
    goto :goto_c8c

    .line 3197
    :catchall_c7c
    move-exception v0

    .line 3198
    move-object v7, v1

    .line 3199
    move-object v1, v2

    .line 3200
    move-object v11, v3

    .line 3201
    move-object/from16 v20, v35

    .line 3202
    .line 3203
    move-object/from16 v21, v37

    .line 3204
    .line 3205
    move-object/from16 v22, v38

    .line 3206
    .line 3207
    move-object/from16 v14, v39

    .line 3208
    .line 3209
    :goto_c88
    const/4 v15, 0x0

    .line 3210
    goto/16 :goto_14c

    .line 3211
    .line 3212
    :cond_c8b
    const/4 v11, 0x0

    .line 3213
    :goto_c8c
    :try_start_c8c
    iget-object v7, v7, Lcom/xuannguyen/cmtoppo/DeviceInfo;->slot:Ljava/lang/String;

    .line 3214
    .line 3215
    sget-object v13, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 3216
    .line 3217
    invoke-virtual {v7, v13}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 3218
    .line 3219
    .line 3220
    move-result-object v7

    .line 3221
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3222
    .line 3223
    .line 3224
    invoke-static {v11, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 3225
    .line 3226
    .line 3227
    move-result v7

    .line 3228
    if-eqz v7, :cond_e18

    .line 3229
    .line 3230
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()V

    .line 3231
    .line 3232
    .line 3233
    sget-object v7, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 3234
    .line 3235
    new-instance v31, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;

    .line 3236
    .line 3237
    iget-object v11, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->$j:Ljava/io/File;

    .line 3238
    .line 3239
    iget-object v13, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 3240
    .line 3241
    const/16 v40, 0x0

    .line 3242
    .line 3243
    move-object/from16 v33, v11

    .line 3244
    .line 3245
    move-object/from16 v36, v13

    .line 3246
    .line 3247
    invoke-direct/range {v31 .. v40}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;-><init>(Lcom/xuannguyen/cmtoppo/core/JobStore;Ljava/io/File;Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicLong;Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/util/concurrent/atomic/AtomicBoolean;Lkotlin/coroutines/Continuation;)V
    :try_end_cb1
    .catchall {:try_start_c8c .. :try_end_cb1} :catchall_e09

    .line 3248
    .line 3249
    .line 3250
    move-object/from16 v22, v2

    .line 3251
    .line 3252
    move-object/from16 v32, v3

    .line 3253
    .line 3254
    move-object/from16 p1, v15

    .line 3255
    .line 3256
    move-object/from16 v3, v31

    .line 3257
    .line 3258
    move-object/from16 v2, v35

    .line 3259
    .line 3260
    move-object/from16 v13, v37

    .line 3261
    .line 3262
    move-object/from16 v15, v38

    .line 3263
    .line 3264
    move-object/from16 v11, v39

    .line 3265
    .line 3266
    :try_start_cc1
    iput-object v8, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$0:Ljava/lang/Object;

    .line 3267
    .line 3268
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;
    :try_end_cc5
    .catchall {:try_start_cc1 .. :try_end_cc5} :catchall_e05

    .line 3269
    .line 3270
    move-object/from16 v19, v1

    .line 3271
    .line 3272
    const/4 v1, 0x0

    .line 3273
    :try_start_cc8
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$2:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 3274
    .line 3275
    iput-object v13, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3276
    .line 3277
    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$4:Ljava/util/concurrent/atomic/AtomicLong;

    .line 3278
    .line 3279
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$5:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3280
    .line 3281
    iput-object v11, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$6:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3282
    .line 3283
    iput-object v12, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 3284
    .line 3285
    const/4 v1, 0x0

    .line 3286
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$8:Ljava/lang/Object;

    .line 3287
    .line 3288
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$9:Ljava/lang/Object;

    .line 3289
    .line 3290
    iput-object v14, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$11:Ljava/lang/Object;

    .line 3291
    .line 3292
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$13:Ljava/lang/String;

    .line 3293
    .line 3294
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$14:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 3295
    .line 3296
    iput-wide v9, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 3297
    .line 3298
    iput-wide v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 3299
    .line 3300
    iput-boolean v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->Z$0:Z

    .line 3301
    .line 3302
    const/4 v1, 0x7

    .line 3303
    iput-byte v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->label:B

    .line 3304
    .line 3305
    invoke-static {v7, v3, v6}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 3306
    .line 3307
    .line 3308
    move-result-object v1
    :try_end_cec
    .catchall {:try_start_cc8 .. :try_end_cec} :catchall_df5

    .line 3309
    move-object/from16 v3, v32

    .line 3310
    .line 3311
    if-ne v1, v3, :cond_cf2

    .line 3312
    .line 3313
    goto/16 :goto_c41

    .line 3314
    .line 3315
    :cond_cf2
    move v1, v0

    .line 3316
    move-object v0, v14

    .line 3317
    move-object v14, v15

    .line 3318
    move-object/from16 v7, v19

    .line 3319
    .line 3320
    move-object v15, v2

    .line 3321
    :goto_cf8
    :try_start_cf8
    sget-object v2, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 3322
    .line 3323
    sget-object v2, Lkotlinx/coroutines/internal/MainDispatcherLoader;->dispatcher:Lkotlinx/coroutines/android/HandlerContext;
    :try_end_cfc
    .catchall {:try_start_cf8 .. :try_end_cfc} :catchall_df1

    .line 3324
    .line 3325
    :try_start_cfc
    invoke-virtual {v2}, Lkotlinx/coroutines/android/HandlerContext;->getImmediate()Lkotlinx/coroutines/android/HandlerContext;

    .line 3326
    .line 3327
    .line 3328
    move-result-object v2
    :try_end_d00
    .catchall {:try_start_cfc .. :try_end_d00} :catchall_ded

    .line 3329
    move-object/from16 v32, v3

    .line 3330
    .line 3331
    :try_start_d02
    new-instance v3, Lcom/xuannguyen/cmtoppo/MainViewModel$reboot$2$1;
    :try_end_d04
    .catchall {:try_start_d02 .. :try_end_d04} :catchall_de9

    .line 3332
    .line 3333
    move/from16 v20, v1

    .line 3334
    .line 3335
    move-object/from16 v19, v2

    .line 3336
    .line 3337
    move-object/from16 v1, v22

    .line 3338
    .line 3339
    const/4 v2, 0x7

    .line 3340
    move-wide/from16 v21, v4

    .line 3341
    .line 3342
    const/4 v4, 0x0

    .line 3343
    :try_start_d0e
    invoke-direct {v3, v1, v4, v2}, Lcom/xuannguyen/cmtoppo/MainViewModel$reboot$2$1;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/coroutines/Continuation;B)V

    .line 3344
    .line 3345
    .line 3346
    iput-object v8, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$0:Ljava/lang/Object;

    .line 3347
    .line 3348
    iput-object v7, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 3349
    .line 3350
    iput-object v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$2:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 3351
    .line 3352
    iput-object v13, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3353
    .line 3354
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$4:Ljava/util/concurrent/atomic/AtomicLong;

    .line 3355
    .line 3356
    iput-object v14, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$5:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3357
    .line 3358
    iput-object v11, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$6:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3359
    .line 3360
    iput-object v12, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 3361
    .line 3362
    const/4 v2, 0x0

    .line 3363
    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$8:Ljava/lang/Object;

    .line 3364
    .line 3365
    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$9:Ljava/lang/Object;

    .line 3366
    .line 3367
    iput-object v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$11:Ljava/lang/Object;

    .line 3368
    .line 3369
    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$13:Ljava/lang/String;

    .line 3370
    .line 3371
    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$14:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 3372
    .line 3373
    iput-wide v9, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J
    :try_end_d2e
    .catchall {:try_start_d0e .. :try_end_d2e} :catchall_de5

    .line 3374
    .line 3375
    move-wide/from16 v4, v21

    .line 3376
    .line 3377
    :try_start_d30
    iput-wide v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 3378
    .line 3379
    move/from16 v2, v20

    .line 3380
    .line 3381
    iput-boolean v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->Z$0:Z

    .line 3382
    .line 3383
    const/16 v2, 0x8

    .line 3384
    .line 3385
    iput-byte v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->label:B

    .line 3386
    .line 3387
    move-object/from16 v2, v19

    .line 3388
    .line 3389
    invoke-static {v2, v3, v6}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 3390
    .line 3391
    .line 3392
    move-result-object v2
    :try_end_d40
    .catchall {:try_start_d30 .. :try_end_d40} :catchall_dd7

    .line 3393
    move-object/from16 v3, v32

    .line 3394
    .line 3395
    if-ne v2, v3, :cond_d46

    .line 3396
    .line 3397
    goto/16 :goto_c41

    .line 3398
    .line 3399
    :cond_d46
    :goto_d46
    :try_start_d46
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->userText(Ljava/lang/Throwable;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 3400
    .line 3401
    .line 3402
    move-result-object v0

    .line 3403
    iget v2, v0, Lcom/xuannguyen/cmtoppo/UiText;->resource:I
    :try_end_d4c
    .catchall {:try_start_d46 .. :try_end_d4c} :catchall_dd3

    .line 3404
    .line 3405
    if-eqz v2, :cond_d7a

    .line 3406
    .line 3407
    :try_start_d4e
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel;->app:Landroid/app/Application;

    .line 3408
    .line 3409
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 3410
    .line 3411
    .line 3412
    move-result-object v0

    .line 3413
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 3414
    .line 3415
    .line 3416
    move-result-object v0
    :try_end_d58
    .catchall {:try_start_d4e .. :try_end_d58} :catchall_d59

    .line 3417
    goto :goto_d5e

    .line 3418
    :catchall_d59
    move-exception v0

    .line 3419
    :try_start_d5a
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 3420
    .line 3421
    .line 3422
    move-result-object v0

    .line 3423
    :goto_d5e
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 3424
    .line 3425
    .line 3426
    move-result-object v2

    .line 3427
    move-object/from16 v19, v2

    .line 3428
    .line 3429
    instance-of v2, v0, Lkotlin/Result$Failure;

    .line 3430
    .line 3431
    if-eqz v2, :cond_d6a

    .line 3432
    .line 3433
    move-object/from16 v0, v19

    .line 3434
    .line 3435
    :cond_d6a
    check-cast v0, Ljava/lang/String;
    :try_end_d6c
    .catchall {:try_start_d5a .. :try_end_d6c} :catchall_d6d

    .line 3436
    .line 3437
    goto :goto_d7c

    .line 3438
    :catchall_d6d
    move-exception v0

    .line 3439
    move-object v2, v0

    .line 3440
    move-object/from16 v21, v13

    .line 3441
    .line 3442
    move-object/from16 v22, v14

    .line 3443
    .line 3444
    move-object/from16 v20, v15

    .line 3445
    .line 3446
    const/4 v15, 0x0

    .line 3447
    move-object v14, v11

    .line 3448
    move-object v11, v3

    .line 3449
    goto/16 :goto_eb6

    .line 3450
    .line 3451
    :cond_d7a
    :try_start_d7a
    const-string v0, "unknown"

    .line 3452
    .line 3453
    :goto_d7c
    iget v2, v1, Lcom/xuannguyen/cmtoppo/MainViewModel;->bootCount:I
    :try_end_d7e
    .catchall {:try_start_d7a .. :try_end_d7e} :catchall_dd3

    .line 3454
    .line 3455
    move-object/from16 v32, v3

    .line 3456
    .line 3457
    :try_start_d80
    new-instance v3, Ljava/lang/StringBuilder;

    .line 3458
    .line 3459
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V
    :try_end_d85
    .catchall {:try_start_d80 .. :try_end_d85} :catchall_dca

    .line 3460
    .line 3461
    .line 3462
    move-wide/from16 v19, v4

    .line 3463
    .line 3464
    :try_start_d87
    const-string v4, "ROOT_RESTART_REQUESTED boot="

    .line 3465
    .line 3466
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3467
    .line 3468
    .line 3469
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 3470
    .line 3471
    .line 3472
    const-string v2, " reason="

    .line 3473
    .line 3474
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3475
    .line 3476
    .line 3477
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3478
    .line 3479
    .line 3480
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 3481
    .line 3482
    .line 3483
    move-result-object v0

    .line 3484
    invoke-virtual {v1, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V

    .line 3485
    .line 3486
    .line 3487
    iget-object v0, v13, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3488
    .line 3489
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 3490
    .line 3491
    invoke-virtual/range {p1 .. p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 3492
    .line 3493
    .line 3494
    move-result-object v2

    .line 3495
    invoke-interface {v0, v2}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->restartAfterRootTimeout(Ljava/lang/String;)Z

    .line 3496
    .line 3497
    .line 3498
    move-result v0

    .line 3499
    if-nez v0, :cond_dc4

    .line 3500
    .line 3501
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 3502
    .line 3503
    move-object/from16 v3, v47

    .line 3504
    .line 3505
    invoke-direct {v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 3506
    .line 3507
    .line 3508
    throw v0

    .line 3509
    :catchall_db4
    move-exception v0

    .line 3510
    move-object v2, v0

    .line 3511
    move-object/from16 v21, v13

    .line 3512
    .line 3513
    move-object/from16 v22, v14

    .line 3514
    .line 3515
    move-wide/from16 v4, v19

    .line 3516
    .line 3517
    :goto_dbc
    move-object v14, v11

    .line 3518
    move-object/from16 v20, v15

    .line 3519
    .line 3520
    move-object/from16 v11, v32

    .line 3521
    .line 3522
    :goto_dc1
    const/4 v15, 0x0

    .line 3523
    goto/16 :goto_eb6

    .line 3524
    .line 3525
    :cond_dc4
    new-instance v0, Lcom/xuannguyen/cmtoppo/RootRestartRequested;

    .line 3526
    .line 3527
    invoke-direct {v0}, Lcom/xuannguyen/cmtoppo/RootRestartRequested;-><init>()V

    .line 3528
    .line 3529
    .line 3530
    throw v0
    :try_end_dca
    .catchall {:try_start_d87 .. :try_end_dca} :catchall_db4

    .line 3531
    :catchall_dca
    move-exception v0

    .line 3532
    :goto_dcb
    move-wide/from16 v19, v4

    .line 3533
    .line 3534
    move-object v2, v0

    .line 3535
    move-object/from16 v21, v13

    .line 3536
    .line 3537
    move-object/from16 v22, v14

    .line 3538
    .line 3539
    goto :goto_dbc

    .line 3540
    :catchall_dd3
    move-exception v0

    .line 3541
    move-object/from16 v32, v3

    .line 3542
    .line 3543
    goto :goto_dcb

    .line 3544
    :catchall_dd7
    move-exception v0

    .line 3545
    :goto_dd8
    move-object v2, v0

    .line 3546
    move-object/from16 v21, v13

    .line 3547
    .line 3548
    move-object/from16 v22, v14

    .line 3549
    .line 3550
    move-object/from16 v20, v15

    .line 3551
    .line 3552
    const/4 v15, 0x0

    .line 3553
    move-object v14, v11

    .line 3554
    move-object/from16 v11, v32

    .line 3555
    .line 3556
    goto/16 :goto_eb6

    .line 3557
    .line 3558
    :catchall_de5
    move-exception v0

    .line 3559
    move-wide/from16 v4, v21

    .line 3560
    .line 3561
    goto :goto_dd8

    .line 3562
    :catchall_de9
    move-exception v0

    .line 3563
    :goto_dea
    move-object/from16 v1, v22

    .line 3564
    .line 3565
    goto :goto_dd8

    .line 3566
    :catchall_ded
    move-exception v0

    .line 3567
    move-object/from16 v32, v3

    .line 3568
    .line 3569
    goto :goto_dea

    .line 3570
    :catchall_df1
    move-exception v0

    .line 3571
    move-object/from16 v32, v3

    .line 3572
    .line 3573
    goto :goto_dea

    .line 3574
    :catchall_df5
    move-exception v0

    .line 3575
    :goto_df6
    move-object/from16 v1, v22

    .line 3576
    .line 3577
    :goto_df8
    move-object/from16 v20, v2

    .line 3578
    .line 3579
    move-object v14, v11

    .line 3580
    move-object/from16 v21, v13

    .line 3581
    .line 3582
    move-object/from16 v22, v15

    .line 3583
    .line 3584
    move-object/from16 v7, v19

    .line 3585
    .line 3586
    move-object/from16 v11, v32

    .line 3587
    .line 3588
    goto/16 :goto_c88

    .line 3589
    .line 3590
    :catchall_e05
    move-exception v0

    .line 3591
    move-object/from16 v19, v1

    .line 3592
    .line 3593
    goto :goto_df6

    .line 3594
    :catchall_e09
    move-exception v0

    .line 3595
    move-object/from16 v19, v1

    .line 3596
    .line 3597
    move-object v1, v2

    .line 3598
    move-object/from16 v32, v3

    .line 3599
    .line 3600
    move-object/from16 v2, v35

    .line 3601
    .line 3602
    move-object/from16 v13, v37

    .line 3603
    .line 3604
    move-object/from16 v15, v38

    .line 3605
    .line 3606
    move-object/from16 v11, v39

    .line 3607
    .line 3608
    goto :goto_df8

    .line 3609
    :cond_e18
    move-object/from16 v19, v1

    .line 3610
    .line 3611
    move-object v1, v2

    .line 3612
    move-object/from16 v32, v3

    .line 3613
    .line 3614
    move-object/from16 v2, v35

    .line 3615
    .line 3616
    move-object/from16 v13, v37

    .line 3617
    .line 3618
    move-object/from16 v15, v38

    .line 3619
    .line 3620
    move-object/from16 v11, v39

    .line 3621
    .line 3622
    move-object/from16 v3, v47

    .line 3623
    .line 3624
    :try_start_e27
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 3625
    .line 3626
    invoke-direct {v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 3627
    .line 3628
    .line 3629
    throw v0
    :try_end_e2d
    .catchall {:try_start_e27 .. :try_end_e2d} :catchall_e2d

    .line 3630
    :catchall_e2d
    move-exception v0

    .line 3631
    goto :goto_df8

    .line 3632
    :catchall_e2f
    move-exception v0

    .line 3633
    :goto_e30
    move-object v1, v2

    .line 3634
    :goto_e31
    move-object v2, v0

    .line 3635
    move-object/from16 v22, v11

    .line 3636
    .line 3637
    move-object v14, v12

    .line 3638
    move-object/from16 v12, v21

    .line 3639
    .line 3640
    move-object/from16 v20, v23

    .line 3641
    .line 3642
    move-wide/from16 v4, v28

    .line 3643
    .line 3644
    move-object/from16 v11, v32

    .line 3645
    .line 3646
    move-object/from16 v21, v15

    .line 3647
    .line 3648
    goto :goto_dc1

    .line 3649
    :catchall_e40
    move-exception v0

    .line 3650
    :goto_e41
    move-object v1, v2

    .line 3651
    move-wide/from16 v28, v3

    .line 3652
    .line 3653
    goto :goto_e31

    .line 3654
    :catchall_e45
    move-exception v0

    .line 3655
    move-object/from16 v21, v1

    .line 3656
    .line 3657
    goto :goto_e41

    .line 3658
    :catchall_e49
    move-exception v0

    .line 3659
    move-object/from16 v23, v3

    .line 3660
    .line 3661
    move-wide/from16 v28, v21

    .line 3662
    .line 3663
    move-object/from16 v21, v1

    .line 3664
    .line 3665
    goto :goto_e30

    .line 3666
    :catchall_e51
    move-exception v0

    .line 3667
    move-wide/from16 v28, v21

    .line 3668
    .line 3669
    move-wide/from16 v9, v23

    .line 3670
    .line 3671
    move-object/from16 v21, v1

    .line 3672
    .line 3673
    move-object v1, v2

    .line 3674
    move-object/from16 v23, v3

    .line 3675
    .line 3676
    goto :goto_e31

    .line 3677
    :catchall_e5c
    move-exception v0

    .line 3678
    move-object/from16 v23, v3

    .line 3679
    .line 3680
    move-wide/from16 v28, v21

    .line 3681
    .line 3682
    move-object/from16 v21, v1

    .line 3683
    .line 3684
    goto :goto_e30

    .line 3685
    :catchall_e64
    move-exception v0

    .line 3686
    :goto_e65
    move-object v1, v2

    .line 3687
    move-object/from16 v35, v9

    .line 3688
    .line 3689
    :goto_e68
    move-object/from16 v11, v32

    .line 3690
    .line 3691
    :goto_e6a
    move-object v2, v0

    .line 3692
    move-wide v4, v3

    .line 3693
    move-object v12, v7

    .line 3694
    move-object/from16 v20, v14

    .line 3695
    .line 3696
    move-object/from16 v22, v21

    .line 3697
    .line 3698
    move-object/from16 v7, v35

    .line 3699
    .line 3700
    move-object v14, v10

    .line 3701
    move-object/from16 v21, v15

    .line 3702
    .line 3703
    move-wide/from16 v9, v24

    .line 3704
    .line 3705
    goto/16 :goto_dc1

    .line 3706
    .line 3707
    :catchall_e7a
    move-exception v0

    .line 3708
    move-object/from16 v21, v1

    .line 3709
    .line 3710
    goto :goto_e65

    .line 3711
    :catchall_e7e
    move-exception v0

    .line 3712
    move-object/from16 v21, v1

    .line 3713
    .line 3714
    move-object v1, v2

    .line 3715
    move-wide/from16 v24, v3

    .line 3716
    .line 3717
    :goto_e84
    move-object/from16 v35, v9

    .line 3718
    .line 3719
    :goto_e86
    move-wide/from16 v3, v22

    .line 3720
    .line 3721
    goto :goto_e68

    .line 3722
    :catchall_e89
    move-exception v0

    .line 3723
    move-object/from16 v21, v1

    .line 3724
    .line 3725
    move-object v1, v2

    .line 3726
    move-object v15, v3

    .line 3727
    goto :goto_e84

    .line 3728
    :catchall_e8f
    move-exception v0

    .line 3729
    move-object/from16 v21, v1

    .line 3730
    .line 3731
    move-object v1, v2

    .line 3732
    move-object v15, v3

    .line 3733
    move-object/from16 v35, v9

    .line 3734
    .line 3735
    move-object/from16 v14, v19

    .line 3736
    .line 3737
    goto :goto_e86

    .line 3738
    :catchall_e99
    move-exception v0

    .line 3739
    move-object/from16 v21, v1

    .line 3740
    .line 3741
    move-object v1, v2

    .line 3742
    move-object v15, v3

    .line 3743
    move-object/from16 v35, v9

    .line 3744
    .line 3745
    move-object/from16 v14, v19

    .line 3746
    .line 3747
    move-wide/from16 v3, v22

    .line 3748
    .line 3749
    goto :goto_e68

    .line 3750
    :cond_ea5
    move-object/from16 v21, v1

    .line 3751
    .line 3752
    move-object v1, v2

    .line 3753
    move-object v15, v3

    .line 3754
    move-object/from16 v35, v9

    .line 3755
    .line 3756
    move-object/from16 v14, v19

    .line 3757
    .line 3758
    move-object/from16 v11, v32

    .line 3759
    .line 3760
    move-object/from16 v19, v4

    .line 3761
    .line 3762
    move-wide/from16 v3, v22

    .line 3763
    .line 3764
    :try_start_eb3
    throw v19
    :try_end_eb4
    .catchall {:try_start_eb3 .. :try_end_eb4} :catchall_eb4

    .line 3765
    :catchall_eb4
    move-exception v0

    .line 3766
    goto :goto_e6a

    .line 3767
    :goto_eb6
    :try_start_eb6
    invoke-virtual {v14, v15}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 3768
    .line 3769
    .line 3770
    iget-object v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->$j:Ljava/io/File;

    .line 3771
    .line 3772
    iget-object v3, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;
    :try_end_ebd
    .catch Ljava/lang/Exception; {:try_start_eb6 .. :try_end_ebd} :catch_ee8
    .catchall {:try_start_eb6 .. :try_end_ebd} :catchall_ee1

    .line 3773
    .line 3774
    move-object/from16 v19, v0

    .line 3775
    .line 3776
    move-object/from16 v24, v3

    .line 3777
    .line 3778
    move-object/from16 v23, v14

    .line 3779
    .line 3780
    :try_start_ec3
    invoke-static/range {v19 .. v24}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->invokeSuspend$readProgress(Ljava/io/File;Ljava/util/concurrent/atomic/AtomicLong;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/xuannguyen/cmtoppo/MainViewModel;)V
    :try_end_ec6
    .catchall {:try_start_ec3 .. :try_end_ec6} :catchall_ec9

    .line 3781
    .line 3782
    .line 3783
    move-object/from16 v15, v22

    .line 3784
    .line 3785
    goto :goto_ecf

    .line 3786
    :catchall_ec9
    move-exception v0

    .line 3787
    move-object/from16 v15, v22

    .line 3788
    .line 3789
    :try_start_ecc
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 3790
    .line 3791
    .line 3792
    :goto_ecf
    iget-object v0, v15, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3793
    .line 3794
    check-cast v0, Ljava/lang/CharSequence;

    .line 3795
    .line 3796
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 3797
    .line 3798
    .line 3799
    move-result v0

    .line 3800
    if-nez v0, :cond_ef4

    .line 3801
    .line 3802
    iget-object v0, v15, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3803
    .line 3804
    check-cast v0, Ljava/lang/String;

    .line 3805
    .line 3806
    invoke-virtual {v1, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V

    .line 3807
    .line 3808
    .line 3809
    goto :goto_ef4

    .line 3810
    :catchall_ee1
    move-exception v0

    .line 3811
    move-object v13, v1

    .line 3812
    move-wide v14, v4

    .line 3813
    move-wide v2, v9

    .line 3814
    move-object v8, v12

    .line 3815
    goto/16 :goto_6d

    .line 3816
    .line 3817
    :catch_ee8
    move-exception v0

    .line 3818
    move-object v13, v1

    .line 3819
    move-wide v14, v4

    .line 3820
    move-wide v3, v9

    .line 3821
    move-object/from16 v9, v21

    .line 3822
    .line 3823
    const/4 v1, 0x0

    .line 3824
    move-object v5, v0

    .line 3825
    move-object v10, v7

    .line 3826
    move-object v7, v12

    .line 3827
    goto/16 :goto_1069

    .line 3828
    .line 3829
    :cond_ef4
    :goto_ef4
    throw v2
    :try_end_ef5
    .catch Ljava/lang/Exception; {:try_start_ecc .. :try_end_ef5} :catch_ee8
    .catchall {:try_start_ecc .. :try_end_ef5} :catchall_ee1

    .line 3830
    :catchall_ef5
    move-exception v0

    .line 3831
    :goto_ef6
    move-object v1, v11

    .line 3832
    move-object/from16 v11, v32

    .line 3833
    .line 3834
    :goto_ef9
    move-object v13, v1

    .line 3835
    move-object v8, v14

    .line 3836
    goto/16 :goto_550

    .line 3837
    .line 3838
    :catch_efd
    move-exception v0

    .line 3839
    :goto_efe
    move-object/from16 v40, v9

    .line 3840
    .line 3841
    move-object v1, v11

    .line 3842
    move-object/from16 v11, v32

    .line 3843
    .line 3844
    move-object v5, v0

    .line 3845
    move-object v13, v1

    .line 3846
    move-object v7, v14

    .line 3847
    move-object v10, v15

    .line 3848
    goto/16 :goto_55d

    .line 3849
    .line 3850
    :catchall_f09
    move-exception v0

    .line 3851
    move-wide/from16 v35, v1

    .line 3852
    .line 3853
    goto :goto_ef6

    .line 3854
    :catch_f0d
    move-exception v0

    .line 3855
    move-wide/from16 v35, v1

    .line 3856
    .line 3857
    goto :goto_efe

    .line 3858
    :catchall_f11
    move-exception v0

    .line 3859
    move-wide/from16 v37, v1

    .line 3860
    .line 3861
    goto :goto_ef6

    .line 3862
    :catch_f15
    move-exception v0

    .line 3863
    move-wide/from16 v37, v1

    .line 3864
    .line 3865
    goto :goto_efe

    .line 3866
    :catch_f19
    move-exception v0

    .line 3867
    move-object v15, v1

    .line 3868
    goto :goto_efe

    .line 3869
    :cond_f1c
    move-object v15, v1

    .line 3870
    move-object/from16 v40, v9

    .line 3871
    .line 3872
    move-object v1, v11

    .line 3873
    move-object/from16 v11, v32

    .line 3874
    .line 3875
    :try_start_f22
    const-string v0, "CMT_SPACE_REFRESH_EXISTING_ROOT_REQUIRED"

    .line 3876
    .line 3877
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 3878
    .line 3879
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 3880
    .line 3881
    .line 3882
    throw v2
    :try_end_f2a
    .catch Ljava/lang/Exception; {:try_start_f22 .. :try_end_f2a} :catch_f2c
    .catchall {:try_start_f22 .. :try_end_f2a} :catchall_f2a

    .line 3883
    :catchall_f2a
    move-exception v0

    .line 3884
    goto :goto_ef9

    .line 3885
    :catch_f2c
    move-exception v0

    .line 3886
    move-object v5, v0

    .line 3887
    move-object v13, v1

    .line 3888
    move-object v7, v14

    .line 3889
    move-object v10, v15

    .line 3890
    move-wide/from16 v14, v35

    .line 3891
    .line 3892
    move-wide/from16 v3, v37

    .line 3893
    .line 3894
    move-object/from16 v9, v40

    .line 3895
    .line 3896
    goto/16 :goto_110

    .line 3897
    .line 3898
    :catchall_f39
    move-exception v0

    .line 3899
    move-wide/from16 v37, v4

    .line 3900
    .line 3901
    goto :goto_ef6

    .line 3902
    :catch_f3d
    move-exception v0

    .line 3903
    move-object v15, v1

    .line 3904
    move-wide/from16 v37, v4

    .line 3905
    .line 3906
    goto :goto_efe

    .line 3907
    :cond_f42
    move-object v15, v1

    .line 3908
    move-wide/from16 v37, v4

    .line 3909
    .line 3910
    move-object/from16 v40, v9

    .line 3911
    .line 3912
    move-object v1, v11

    .line 3913
    move-object/from16 v11, v32

    .line 3914
    .line 3915
    move-object v10, v15

    .line 3916
    move-wide/from16 v2, v35

    .line 3917
    .line 3918
    goto/16 :goto_985

    .line 3919
    .line 3920
    :goto_f4f
    :try_start_f4f
    new-array v0, v15, [Ljava/lang/Object;

    .line 3921
    .line 3922
    const v7, 0x7f0b0683

    .line 3923
    .line 3924
    .line 3925
    invoke-static {v7, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 3926
    .line 3927
    .line 3928
    move-result-object v0

    .line 3929
    sget-object v7, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 3930
    .line 3931
    sget-object v7, Lkotlinx/coroutines/internal/MainDispatcherLoader;->dispatcher:Lkotlinx/coroutines/android/HandlerContext;

    .line 3932
    .line 3933
    invoke-virtual {v7}, Lkotlinx/coroutines/android/HandlerContext;->getImmediate()Lkotlinx/coroutines/android/HandlerContext;

    .line 3934
    .line 3935
    .line 3936
    move-result-object v7

    .line 3937
    new-instance v12, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;
    :try_end_f62
    .catch Ljava/lang/Exception; {:try_start_f4f .. :try_end_f62} :catch_1037
    .catchall {:try_start_f4f .. :try_end_f62} :catchall_1032

    .line 3938
    .line 3939
    const/4 v13, 0x0

    .line 3940
    const/4 v15, 0x0

    .line 3941
    :try_start_f64
    invoke-direct {v12, v1, v0, v13, v15}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lcom/xuannguyen/cmtoppo/UiText;Lkotlin/coroutines/Continuation;B)V

    .line 3942
    .line 3943
    .line 3944
    iput-object v8, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$0:Ljava/lang/Object;

    .line 3945
    .line 3946
    iput-object v10, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 3947
    .line 3948
    iput-object v13, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$2:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 3949
    .line 3950
    iput-object v9, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3951
    .line 3952
    iput-object v13, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$4:Ljava/util/concurrent/atomic/AtomicLong;

    .line 3953
    .line 3954
    iput-object v13, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$5:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3955
    .line 3956
    iput-object v13, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$6:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3957
    .line 3958
    iput-object v14, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 3959
    .line 3960
    iput-object v13, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$8:Ljava/lang/Object;
    :try_end_f79
    .catch Ljava/lang/Exception; {:try_start_f64 .. :try_end_f79} :catch_1043
    .catchall {:try_start_f64 .. :try_end_f79} :catchall_103c

    .line 3961
    .line 3962
    :try_start_f79
    iput-object v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$9:Ljava/lang/Object;

    .line 3963
    .line 3964
    iput-wide v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 3965
    .line 3966
    iput-wide v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 3967
    .line 3968
    const/16 v15, 0xa

    .line 3969
    .line 3970
    iput-byte v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->label:B

    .line 3971
    .line 3972
    invoke-static {v7, v12, v6}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 3973
    .line 3974
    .line 3975
    move-result-object v7

    .line 3976
    if-ne v7, v11, :cond_f8b

    .line 3977
    .line 3978
    goto/16 :goto_124e

    .line 3979
    .line 3980
    :cond_f8b
    :goto_f8b
    invoke-static {v1, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log$default(Lcom/xuannguyen/cmtoppo/MainViewModel;Lcom/xuannguyen/cmtoppo/UiText;)V

    .line 3981
    .line 3982
    .line 3983
    invoke-virtual {v10}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimUpgrade()Z

    .line 3984
    .line 3985
    .line 3986
    move-result v0
    :try_end_f92
    .catch Ljava/lang/Exception; {:try_start_f79 .. :try_end_f92} :catch_1037
    .catchall {:try_start_f79 .. :try_end_f92} :catchall_1032

    .line 3987
    if-eqz v0, :cond_fc2

    .line 3988
    .line 3989
    :try_start_f94
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 3990
    .line 3991
    .line 3992
    move-result-wide v12

    .line 3993
    sub-long/2addr v12, v2

    .line 3994
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3995
    .line 3996
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 3997
    .line 3998
    .line 3999
    const-string v7, "SIM_STAGE stage=root outcome=passed elapsedMs="

    .line 4000
    .line 4001
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4002
    .line 4003
    .line 4004
    invoke-virtual {v0, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 4005
    .line 4006
    .line 4007
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 4008
    .line 4009
    .line 4010
    move-result-object v0

    .line 4011
    invoke-virtual {v1, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V
    :try_end_fad
    .catchall {:try_start_f94 .. :try_end_fad} :catchall_fae

    .line 4012
    .line 4013
    .line 4014
    goto :goto_fc2

    .line 4015
    :catchall_fae
    move-exception v0

    .line 4016
    :try_start_faf
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;
    :try_end_fb2
    .catch Ljava/lang/Exception; {:try_start_faf .. :try_end_fb2} :catch_fbb
    .catchall {:try_start_faf .. :try_end_fb2} :catchall_fb3

    .line 4017
    .line 4018
    .line 4019
    goto :goto_fc2

    .line 4020
    :catchall_fb3
    move-exception v0

    .line 4021
    move-object v13, v1

    .line 4022
    move-object v8, v14

    .line 4023
    const/4 v1, 0x0

    .line 4024
    :goto_fb7
    move-wide v14, v2

    .line 4025
    move-wide v2, v4

    .line 4026
    goto/16 :goto_11df

    .line 4027
    .line 4028
    :catch_fbb
    move-exception v0

    .line 4029
    move-object v13, v1

    .line 4030
    move-object v7, v14

    .line 4031
    const/4 v1, 0x0

    .line 4032
    :goto_fbf
    move-wide v14, v2

    .line 4033
    goto/16 :goto_96b

    .line 4034
    .line 4035
    :cond_fc2
    :goto_fc2
    :try_start_fc2
    iget-object v0, v9, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 4036
    .line 4037
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;
    :try_end_fc6
    .catch Ljava/lang/Exception; {:try_start_fc2 .. :try_end_fc6} :catch_1037
    .catchall {:try_start_fc2 .. :try_end_fc6} :catchall_1032

    .line 4038
    .line 4039
    const/4 v15, 0x0

    .line 4040
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$0:Ljava/lang/Object;

    .line 4041
    .line 4042
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 4043
    .line 4044
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$2:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 4045
    .line 4046
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 4047
    .line 4048
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$4:Ljava/util/concurrent/atomic/AtomicLong;

    .line 4049
    .line 4050
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$5:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 4051
    .line 4052
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$6:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4053
    .line 4054
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 4055
    .line 4056
    iput-object v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$8:Ljava/lang/Object;

    .line 4057
    .line 4058
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$9:Ljava/lang/Object;

    .line 4059
    .line 4060
    iput-wide v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 4061
    .line 4062
    iput-wide v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 4063
    .line 4064
    const/16 v7, 0xb

    .line 4065
    .line 4066
    iput-byte v7, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->label:B

    .line 4067
    .line 4068
    invoke-static {v14, v6}, Lkotlinx/coroutines/DelayKt;->cancelAndJoin(Lkotlinx/coroutines/Job;Lkotlin/coroutines/jvm/internal/SuspendLambda;)Ljava/lang/Object;

    .line 4069
    .line 4070
    .line 4071
    move-result-object v7

    .line 4072
    if-ne v7, v11, :cond_feb

    .line 4073
    .line 4074
    goto/16 :goto_124e

    .line 4075
    .line 4076
    :cond_feb
    :goto_feb
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 4077
    .line 4078
    .line 4079
    move-result-wide v7

    .line 4080
    sub-long/2addr v7, v2

    .line 4081
    div-long v28, v7, v17

    .line 4082
    .line 4083
    sget-object v7, Lkotlinx/coroutines/NonCancellable;->INSTANCE:Lkotlinx/coroutines/NonCancellable;

    .line 4084
    .line 4085
    sget-object v8, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 4086
    .line 4087
    sget-object v8, Lkotlinx/coroutines/internal/MainDispatcherLoader;->dispatcher:Lkotlinx/coroutines/android/HandlerContext;

    .line 4088
    .line 4089
    invoke-virtual {v8}, Lkotlinx/coroutines/android/HandlerContext;->getImmediate()Lkotlinx/coroutines/android/HandlerContext;

    .line 4090
    .line 4091
    .line 4092
    move-result-object v8

    .line 4093
    invoke-virtual {v7, v8}, Lkotlin/coroutines/AbstractCoroutineContextElement;->plus(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 4094
    .line 4095
    .line 4096
    move-result-object v7

    .line 4097
    new-instance v26, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;

    .line 4098
    .line 4099
    const/16 v31, 0x0

    .line 4100
    .line 4101
    move-object/from16 v27, v1

    .line 4102
    .line 4103
    move-object/from16 v30, v15

    .line 4104
    .line 4105
    invoke-direct/range {v26 .. v31}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;JLkotlin/coroutines/Continuation;B)V

    .line 4106
    .line 4107
    .line 4108
    move-object/from16 v8, v26

    .line 4109
    .line 4110
    move-object/from16 v1, v30

    .line 4111
    .line 4112
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$0:Ljava/lang/Object;

    .line 4113
    .line 4114
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 4115
    .line 4116
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$2:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 4117
    .line 4118
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 4119
    .line 4120
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$4:Ljava/util/concurrent/atomic/AtomicLong;

    .line 4121
    .line 4122
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$5:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 4123
    .line 4124
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$6:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4125
    .line 4126
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 4127
    .line 4128
    iput-object v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$8:Ljava/lang/Object;

    .line 4129
    .line 4130
    iput-wide v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 4131
    .line 4132
    iput-wide v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 4133
    .line 4134
    const/16 v1, 0xc

    .line 4135
    .line 4136
    iput-byte v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->label:B

    .line 4137
    .line 4138
    invoke-static {v7, v8, v6}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4139
    .line 4140
    .line 4141
    move-result-object v1

    .line 4142
    if-ne v1, v11, :cond_1031

    .line 4143
    .line 4144
    goto/16 :goto_124e

    .line 4145
    .line 4146
    :cond_1031
    return-object v0

    .line 4147
    :catchall_1032
    move-exception v0

    .line 4148
    move-object v13, v1

    .line 4149
    const/4 v1, 0x0

    .line 4150
    :goto_1035
    move-object v8, v14

    .line 4151
    goto :goto_fb7

    .line 4152
    :catch_1037
    move-exception v0

    .line 4153
    move-object v13, v1

    .line 4154
    const/4 v1, 0x0

    .line 4155
    :goto_103a
    move-object v7, v14

    .line 4156
    goto :goto_fbf

    .line 4157
    :catchall_103c
    move-exception v0

    .line 4158
    move-object/from16 v48, v13

    .line 4159
    .line 4160
    move-object v13, v1

    .line 4161
    move-object/from16 v1, v48

    .line 4162
    .line 4163
    goto :goto_1035

    .line 4164
    :catch_1043
    move-exception v0

    .line 4165
    move-object/from16 v48, v13

    .line 4166
    .line 4167
    move-object v13, v1

    .line 4168
    move-object/from16 v1, v48

    .line 4169
    .line 4170
    goto :goto_103a

    .line 4171
    :catchall_104a
    move-exception v0

    .line 4172
    move-wide/from16 v37, v4

    .line 4173
    .line 4174
    move-object v13, v11

    .line 4175
    move-object/from16 v11, v32

    .line 4176
    .line 4177
    const/4 v1, 0x0

    .line 4178
    move-object v8, v14

    .line 4179
    move-wide/from16 v14, v35

    .line 4180
    .line 4181
    move-wide/from16 v2, v37

    .line 4182
    .line 4183
    goto/16 :goto_11df

    .line 4184
    .line 4185
    :catch_1058
    move-exception v0

    .line 4186
    move-object v15, v1

    .line 4187
    move-wide/from16 v37, v4

    .line 4188
    .line 4189
    move-object/from16 v40, v9

    .line 4190
    .line 4191
    move-object v13, v11

    .line 4192
    move-object/from16 v11, v32

    .line 4193
    .line 4194
    const/4 v1, 0x0

    .line 4195
    move-object v5, v0

    .line 4196
    move-object v7, v14

    .line 4197
    move-object v10, v15

    .line 4198
    move-wide/from16 v14, v35

    .line 4199
    .line 4200
    move-wide/from16 v3, v37

    .line 4201
    .line 4202
    :goto_1069
    :try_start_1069
    instance-of v0, v5, Ljava/util/concurrent/CancellationException;

    .line 4203
    .line 4204
    if-nez v0, :cond_11de

    .line 4205
    .line 4206
    iget-object v0, v10, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;
    :try_end_106f
    .catchall {:try_start_1069 .. :try_end_106f} :catchall_1119

    .line 4207
    .line 4208
    if-eqz v0, :cond_1079

    .line 4209
    .line 4210
    :try_start_1071
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->supportAgent:[B
    :try_end_1073
    .catchall {:try_start_1071 .. :try_end_1073} :catchall_1074

    .line 4211
    .line 4212
    goto :goto_107a

    .line 4213
    :catchall_1074
    move-exception v0

    .line 4214
    move-wide v2, v3

    .line 4215
    move-object v8, v7

    .line 4216
    goto/16 :goto_11df

    .line 4217
    .line 4218
    :cond_1079
    move-object v0, v1

    .line 4219
    :goto_107a
    if-eqz v0, :cond_111d

    .line 4220
    .line 4221
    :try_start_107c
    invoke-static {v5}, Lcom/xuannguyen/cmtoppo/UiTextKt;->userText(Ljava/lang/Throwable;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 4222
    .line 4223
    .line 4224
    move-result-object v0

    .line 4225
    iget v0, v0, Lcom/xuannguyen/cmtoppo/UiText;->resource:I
    :try_end_1082
    .catchall {:try_start_107c .. :try_end_1082} :catchall_1119

    .line 4226
    .line 4227
    const v2, 0x7f0b0171

    .line 4228
    .line 4229
    .line 4230
    if-eq v0, v2, :cond_111d

    .line 4231
    .line 4232
    :try_start_1087
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()V

    .line 4233
    .line 4234
    .line 4235
    sget-object v0, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 4236
    .line 4237
    new-instance v2, Lcom/xuannguyen/cmtoppo/MainViewModel$refuseKeep$3;

    .line 4238
    .line 4239
    const/4 v12, 0x3

    .line 4240
    invoke-direct {v2, v9, v5, v1, v12}, Lcom/xuannguyen/cmtoppo/MainViewModel$refuseKeep$3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 4241
    .line 4242
    .line 4243
    iput-object v8, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$0:Ljava/lang/Object;

    .line 4244
    .line 4245
    iput-object v10, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 4246
    .line 4247
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$2:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 4248
    .line 4249
    iput-object v9, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 4250
    .line 4251
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$4:Ljava/util/concurrent/atomic/AtomicLong;

    .line 4252
    .line 4253
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$5:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 4254
    .line 4255
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$6:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4256
    .line 4257
    iput-object v7, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 4258
    .line 4259
    iput-object v5, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$8:Ljava/lang/Object;

    .line 4260
    .line 4261
    iput-object v13, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$9:Ljava/lang/Object;

    .line 4262
    .line 4263
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$11:Ljava/lang/Object;

    .line 4264
    .line 4265
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$13:Ljava/lang/String;

    .line 4266
    .line 4267
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$14:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 4268
    .line 4269
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$15:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 4270
    .line 4271
    iput-wide v3, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 4272
    .line 4273
    iput-wide v14, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 4274
    .line 4275
    const/16 v8, 0xd

    .line 4276
    .line 4277
    iput-byte v8, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->label:B

    .line 4278
    .line 4279
    invoke-static {v0, v2, v6}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4280
    .line 4281
    .line 4282
    move-result-object v0
    :try_end_10ba
    .catchall {:try_start_1087 .. :try_end_10ba} :catchall_10fe

    .line 4283
    if-ne v0, v11, :cond_10be

    .line 4284
    .line 4285
    goto/16 :goto_124e

    .line 4286
    .line 4287
    :cond_10be
    move-object v8, v7

    .line 4288
    move-object v2, v13

    .line 4289
    :goto_10c0
    :try_start_10c0
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/SupportDecision;

    .line 4290
    .line 4291
    iget-object v7, v0, Lcom/xuannguyen/cmtoppo/core/SupportDecision;->code:Ljava/lang/String;

    .line 4292
    .line 4293
    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/SupportDecision;->action:Ljava/lang/String;

    .line 4294
    .line 4295
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4296
    .line 4297
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V
    :try_end_10cb
    .catchall {:try_start_10c0 .. :try_end_10cb} :catchall_10f9

    .line 4298
    .line 4299
    .line 4300
    move-wide/from16 v19, v3

    .line 4301
    .line 4302
    :try_start_10cd
    const-string v3, "SUPPORT_DECISION code="

    .line 4303
    .line 4304
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4305
    .line 4306
    .line 4307
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4308
    .line 4309
    .line 4310
    const-string v3, " action="

    .line 4311
    .line 4312
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4313
    .line 4314
    .line 4315
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4316
    .line 4317
    .line 4318
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 4319
    .line 4320
    .line 4321
    move-result-object v1

    .line 4322
    invoke-virtual {v2, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V

    .line 4323
    .line 4324
    .line 4325
    iget-object v1, v10, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 4326
    .line 4327
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4328
    .line 4329
    .line 4330
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->policy:Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;

    .line 4331
    .line 4332
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/SupportDecision;->code:Ljava/lang/String;

    .line 4333
    .line 4334
    invoke-virtual {v1, v0}, Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;->message(Ljava/lang/String;)Ljava/util/Map;

    .line 4335
    .line 4336
    .line 4337
    move-result-object v0
    :try_end_10f1
    .catchall {:try_start_10cd .. :try_end_10f1} :catchall_10f4

    .line 4338
    move-wide/from16 v3, v19

    .line 4339
    .line 4340
    goto :goto_1106

    .line 4341
    :catchall_10f4
    move-exception v0

    .line 4342
    move-wide v1, v14

    .line 4343
    move-wide/from16 v3, v19

    .line 4344
    .line 4345
    goto :goto_1101

    .line 4346
    :catchall_10f9
    move-exception v0

    .line 4347
    move-wide/from16 v19, v3

    .line 4348
    .line 4349
    :goto_10fc
    move-wide v1, v14

    .line 4350
    goto :goto_1101

    .line 4351
    :catchall_10fe
    move-exception v0

    .line 4352
    move-object v8, v7

    .line 4353
    goto :goto_10fc

    .line 4354
    :goto_1101
    :try_start_1101
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 4355
    .line 4356
    .line 4357
    move-result-object v0
    :try_end_1105
    .catchall {:try_start_1101 .. :try_end_1105} :catchall_1116

    .line 4358
    move-wide v14, v1

    .line 4359
    :goto_1106
    :try_start_1106
    instance-of v1, v0, Lkotlin/Result$Failure;

    .line 4360
    .line 4361
    if-eqz v1, :cond_110b

    .line 4362
    .line 4363
    goto :goto_110d

    .line 4364
    :cond_110b
    move-object/from16 v16, v0

    .line 4365
    .line 4366
    :goto_110d
    check-cast v16, Ljava/util/Map;
    :try_end_110f
    .catchall {:try_start_1106 .. :try_end_110f} :catchall_1113

    .line 4367
    .line 4368
    :goto_110f
    move-wide v1, v14

    .line 4369
    move-object/from16 v7, v16

    .line 4370
    .line 4371
    goto :goto_111f

    .line 4372
    :catchall_1113
    move-exception v0

    .line 4373
    goto/16 :goto_6c

    .line 4374
    .line 4375
    :catchall_1116
    move-exception v0

    .line 4376
    goto/16 :goto_6b

    .line 4377
    .line 4378
    :catchall_1119
    move-exception v0

    .line 4379
    move-wide v2, v3

    .line 4380
    goto/16 :goto_906

    .line 4381
    .line 4382
    :cond_111d
    move-object v8, v7

    .line 4383
    goto :goto_110f

    .line 4384
    :goto_111f
    :try_start_111f
    instance-of v0, v5, Landroid/os/DeadObjectException;

    .line 4385
    .line 4386
    if-eqz v0, :cond_1136

    .line 4387
    .line 4388
    iget-object v0, v9, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 4389
    .line 4390
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 4391
    .line 4392
    invoke-interface {v0}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 4393
    .line 4394
    .line 4395
    move-result-object v0

    .line 4396
    invoke-interface {v0}, Landroid/os/IBinder;->pingBinder()Z

    .line 4397
    .line 4398
    .line 4399
    move-result v0

    .line 4400
    if-nez v0, :cond_1136

    .line 4401
    .line 4402
    iget-object v0, v13, Lcom/xuannguyen/cmtoppo/MainViewModel;->broker:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 4403
    .line 4404
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->close()V

    .line 4405
    .line 4406
    .line 4407
    :cond_1136
    invoke-virtual {v10}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimUpgrade()Z

    .line 4408
    .line 4409
    .line 4410
    move-result v0
    :try_end_113a
    .catchall {:try_start_111f .. :try_end_113a} :catchall_1116

    .line 4411
    if-eqz v0, :cond_115a

    .line 4412
    .line 4413
    :try_start_113c
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 4414
    .line 4415
    .line 4416
    move-result-wide v9

    .line 4417
    sub-long/2addr v9, v1

    .line 4418
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4419
    .line 4420
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4421
    .line 4422
    .line 4423
    const-string v12, "SIM_STAGE stage=root outcome=failed elapsedMs="

    .line 4424
    .line 4425
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4426
    .line 4427
    .line 4428
    invoke-virtual {v0, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 4429
    .line 4430
    .line 4431
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 4432
    .line 4433
    .line 4434
    move-result-object v0

    .line 4435
    invoke-virtual {v13, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->log(Ljava/lang/String;)V
    :try_end_1155
    .catchall {:try_start_113c .. :try_end_1155} :catchall_1156

    .line 4436
    .line 4437
    .line 4438
    goto :goto_115a

    .line 4439
    :catchall_1156
    move-exception v0

    .line 4440
    :try_start_1157
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 4441
    .line 4442
    .line 4443
    :cond_115a
    :goto_115a
    invoke-static {v5}, Lcom/xuannguyen/cmtoppo/UiTextKt;->userText(Ljava/lang/Throwable;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 4444
    .line 4445
    .line 4446
    move-result-object v0

    .line 4447
    sget-object v9, Lcom/xuannguyen/cmtoppo/ErrorKind;->RootRestart:Lcom/xuannguyen/cmtoppo/ErrorKind;

    .line 4448
    .line 4449
    sget-object v10, Lcom/xuannguyen/cmtoppo/ErrorKind;->ManualRestart:Lcom/xuannguyen/cmtoppo/ErrorKind;

    .line 4450
    .line 4451
    sget-object v12, Lcom/xuannguyen/cmtoppo/ErrorKind;->Compatibility:Lcom/xuannguyen/cmtoppo/ErrorKind;

    .line 4452
    .line 4453
    filled-new-array {v9, v10, v12}, [Lcom/xuannguyen/cmtoppo/ErrorKind;

    .line 4454
    .line 4455
    .line 4456
    move-result-object v9

    .line 4457
    invoke-static {v9}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    .line 4458
    .line 4459
    .line 4460
    move-result-object v9

    .line 4461
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/UiText;->getKind()Lcom/xuannguyen/cmtoppo/ErrorKind;

    .line 4462
    .line 4463
    .line 4464
    move-result-object v10

    .line 4465
    invoke-interface {v9, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 4466
    .line 4467
    .line 4468
    move-result v9

    .line 4469
    if-eqz v9, :cond_1177

    .line 4470
    .line 4471
    goto :goto_1178

    .line 4472
    :cond_1177
    const/4 v0, 0x0

    .line 4473
    :goto_1178
    if-nez v0, :cond_1184

    .line 4474
    .line 4475
    const/4 v15, 0x0

    .line 4476
    new-array v0, v15, [Ljava/lang/Object;

    .line 4477
    .line 4478
    const v9, 0x7f0b067e

    .line 4479
    .line 4480
    .line 4481
    invoke-static {v9, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 4482
    .line 4483
    .line 4484
    move-result-object v0

    .line 4485
    :cond_1184
    sget-object v9, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 4486
    .line 4487
    sget-object v9, Lkotlinx/coroutines/internal/MainDispatcherLoader;->dispatcher:Lkotlinx/coroutines/android/HandlerContext;

    .line 4488
    .line 4489
    invoke-virtual {v9}, Lkotlinx/coroutines/android/HandlerContext;->getImmediate()Lkotlinx/coroutines/android/HandlerContext;

    .line 4490
    .line 4491
    .line 4492
    move-result-object v9

    .line 4493
    new-instance v10, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;

    .line 4494
    .line 4495
    const/4 v12, 0x1

    .line 4496
    const/4 v15, 0x0

    .line 4497
    invoke-direct {v10, v13, v0, v15, v12}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lcom/xuannguyen/cmtoppo/UiText;Lkotlin/coroutines/Continuation;B)V

    .line 4498
    .line 4499
    .line 4500
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$0:Ljava/lang/Object;

    .line 4501
    .line 4502
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 4503
    .line 4504
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$2:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 4505
    .line 4506
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 4507
    .line 4508
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$4:Ljava/util/concurrent/atomic/AtomicLong;

    .line 4509
    .line 4510
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$5:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 4511
    .line 4512
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$6:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4513
    .line 4514
    iput-object v8, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 4515
    .line 4516
    iput-object v5, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$8:Ljava/lang/Object;

    .line 4517
    .line 4518
    iput-object v7, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$9:Ljava/lang/Object;

    .line 4519
    .line 4520
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$11:Ljava/lang/Object;

    .line 4521
    .line 4522
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$13:Ljava/lang/String;

    .line 4523
    .line 4524
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$14:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 4525
    .line 4526
    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$15:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 4527
    .line 4528
    iput-wide v3, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 4529
    .line 4530
    iput-wide v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 4531
    .line 4532
    const/16 v0, 0xe

    .line 4533
    .line 4534
    iput-byte v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->label:B

    .line 4535
    .line 4536
    invoke-static {v9, v10, v6}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4537
    .line 4538
    .line 4539
    move-result-object v0

    .line 4540
    if-ne v0, v11, :cond_11bf

    .line 4541
    .line 4542
    goto/16 :goto_124e

    .line 4543
    .line 4544
    :cond_11bf
    move-object/from16 v23, v7

    .line 4545
    .line 4546
    :goto_11c1
    invoke-interface/range {v23 .. v23}, Ljava/util/Map;->isEmpty()Z

    .line 4547
    .line 4548
    .line 4549
    move-result v0

    .line 4550
    if-nez v0, :cond_11dd

    .line 4551
    .line 4552
    new-instance v0, Lcom/xuannguyen/cmtoppo/UserFacingFailure;

    .line 4553
    .line 4554
    invoke-static {v5}, Lcom/xuannguyen/cmtoppo/UiTextKt;->userText(Ljava/lang/Throwable;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 4555
    .line 4556
    .line 4557
    move-result-object v19

    .line 4558
    const/16 v22, 0x0

    .line 4559
    .line 4560
    const/16 v24, 0x7

    .line 4561
    .line 4562
    const/16 v20, 0x0

    .line 4563
    .line 4564
    const/16 v21, 0x0

    .line 4565
    .line 4566
    invoke-static/range {v19 .. v24}, Lcom/xuannguyen/cmtoppo/UiText;->copy$default(Lcom/xuannguyen/cmtoppo/UiText;ILjava/util/List;Ljava/lang/String;Ljava/util/Map;I)Lcom/xuannguyen/cmtoppo/UiText;

    .line 4567
    .line 4568
    .line 4569
    move-result-object v5

    .line 4570
    invoke-direct {v0, v5}, Lcom/xuannguyen/cmtoppo/UserFacingFailure;-><init>(Lcom/xuannguyen/cmtoppo/UiText;)V

    .line 4571
    .line 4572
    .line 4573
    throw v0

    .line 4574
    :cond_11dd
    throw v5
    :try_end_11de
    .catchall {:try_start_1157 .. :try_end_11de} :catchall_1116

    .line 4575
    :cond_11de
    :try_start_11de
    throw v5
    :try_end_11df
    .catchall {:try_start_11de .. :try_end_11df} :catchall_1119

    .line 4576
    :goto_11df
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$0:Ljava/lang/Object;

    .line 4577
    .line 4578
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 4579
    .line 4580
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$2:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 4581
    .line 4582
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 4583
    .line 4584
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$4:Ljava/util/concurrent/atomic/AtomicLong;

    .line 4585
    .line 4586
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$5:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 4587
    .line 4588
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$6:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4589
    .line 4590
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 4591
    .line 4592
    iput-object v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$8:Ljava/lang/Object;

    .line 4593
    .line 4594
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$9:Ljava/lang/Object;

    .line 4595
    .line 4596
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$11:Ljava/lang/Object;

    .line 4597
    .line 4598
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$13:Ljava/lang/String;

    .line 4599
    .line 4600
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$14:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 4601
    .line 4602
    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$15:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 4603
    .line 4604
    iput-wide v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 4605
    .line 4606
    iput-wide v14, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 4607
    .line 4608
    const/16 v4, 0xf

    .line 4609
    .line 4610
    iput-byte v4, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->label:B

    .line 4611
    .line 4612
    invoke-static {v8, v6}, Lkotlinx/coroutines/DelayKt;->cancelAndJoin(Lkotlinx/coroutines/Job;Lkotlin/coroutines/jvm/internal/SuspendLambda;)Ljava/lang/Object;

    .line 4613
    .line 4614
    .line 4615
    move-result-object v4

    .line 4616
    if-ne v4, v11, :cond_120a

    .line 4617
    .line 4618
    goto :goto_124e

    .line 4619
    :cond_120a
    :goto_120a
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 4620
    .line 4621
    .line 4622
    move-result-wide v4

    .line 4623
    sub-long/2addr v4, v14

    .line 4624
    div-long v28, v4, v17

    .line 4625
    .line 4626
    sget-object v4, Lkotlinx/coroutines/NonCancellable;->INSTANCE:Lkotlinx/coroutines/NonCancellable;

    .line 4627
    .line 4628
    sget-object v5, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 4629
    .line 4630
    sget-object v5, Lkotlinx/coroutines/internal/MainDispatcherLoader;->dispatcher:Lkotlinx/coroutines/android/HandlerContext;

    .line 4631
    .line 4632
    invoke-virtual {v5}, Lkotlinx/coroutines/android/HandlerContext;->getImmediate()Lkotlinx/coroutines/android/HandlerContext;

    .line 4633
    .line 4634
    .line 4635
    move-result-object v5

    .line 4636
    invoke-virtual {v4, v5}, Lkotlin/coroutines/AbstractCoroutineContextElement;->plus(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 4637
    .line 4638
    .line 4639
    move-result-object v4

    .line 4640
    new-instance v26, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;

    .line 4641
    .line 4642
    const/16 v31, 0x0

    .line 4643
    .line 4644
    move-object/from16 v30, v1

    .line 4645
    .line 4646
    move-object/from16 v27, v13

    .line 4647
    .line 4648
    invoke-direct/range {v26 .. v31}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;JLkotlin/coroutines/Continuation;B)V

    .line 4649
    .line 4650
    .line 4651
    move-object/from16 v1, v26

    .line 4652
    .line 4653
    move-object/from16 v5, v30

    .line 4654
    .line 4655
    iput-object v5, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$0:Ljava/lang/Object;

    .line 4656
    .line 4657
    iput-object v5, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 4658
    .line 4659
    iput-object v5, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$2:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 4660
    .line 4661
    iput-object v5, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 4662
    .line 4663
    iput-object v5, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$4:Ljava/util/concurrent/atomic/AtomicLong;

    .line 4664
    .line 4665
    iput-object v5, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$5:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 4666
    .line 4667
    iput-object v5, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$6:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4668
    .line 4669
    iput-object v5, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$7:Lkotlinx/coroutines/Job;

    .line 4670
    .line 4671
    iput-object v0, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->L$8:Ljava/lang/Object;

    .line 4672
    .line 4673
    iput-wide v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$0:J

    .line 4674
    .line 4675
    iput-wide v14, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->J$1:J

    .line 4676
    .line 4677
    const/16 v2, 0x10

    .line 4678
    .line 4679
    iput-byte v2, v6, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->label:B

    .line 4680
    .line 4681
    invoke-static {v4, v1, v6}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4682
    .line 4683
    .line 4684
    move-result-object v1

    .line 4685
    if-ne v1, v11, :cond_124f

    .line 4686
    .line 4687
    :goto_124e
    return-object v11

    .line 4688
    :cond_124f
    :goto_124f
    throw v0

    .line 4689
    :cond_1250
    const/4 v5, 0x0

    .line 4690
    invoke-static {v9, v10}, Lkotlin/coroutines/jvm/internal/Boxing;->boxLong(J)Ljava/lang/Long;

    .line 4691
    .line 4692
    .line 4693
    move-result-object v0

    .line 4694
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 4695
    .line 4696
    .line 4697
    move-result-object v0

    .line 4698
    const v1, 0x7f0b01fa

    .line 4699
    .line 4700
    .line 4701
    invoke-static {v1, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->failText(I[Ljava/lang/Object;)V

    .line 4702
    .line 4703
    .line 4704
    throw v5

    .line 4705
    :pswitch_data_1260
    .packed-switch 0x0
        :pswitch_398
        :pswitch_37e
        :pswitch_334
        :pswitch_2af
        :pswitch_234
        :pswitch_1e7
        :pswitch_196
        :pswitch_14f
        :pswitch_113
        :pswitch_df
        :pswitch_b5
        :pswitch_9f
        :pswitch_97
        :pswitch_70
        :pswitch_4d
        :pswitch_3a
        :pswitch_31
    .end packed-switch
.end method

###### Class com.xuannguyen.cmtoppo.MainViewModel$ensureRoot$2.AnonymousClass12 (com.xuannguyen.cmtoppo.MainViewModel$ensureRoot$2$12)
.class public final Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic $j:Ljava/io/File;

.field public final synthetic $lastOutput:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public final synthetic $readingPayloadRef:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final synthetic $requestedAtRef:Ljava/util/concurrent/atomic/AtomicLong;

.field public final synthetic $response:Ljava/lang/String;

.field public final synthetic $service:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public final synthetic $store:Lcom/xuannguyen/cmtoppo/core/JobStore;

.field public synthetic L$0:Ljava/lang/Object;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/JobStore;Ljava/io/File;Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicLong;Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/util/concurrent/atomic/AtomicBoolean;Lkotlin/coroutines/Continuation;)V
    .registers 10

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->$store:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->$j:Ljava/io/File;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->$response:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->$requestedAtRef:Ljava/util/concurrent/atomic/AtomicLong;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->$service:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->$lastOutput:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 14
    .line 15
    iput-object p8, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->$readingPayloadRef:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    invoke-direct {p0, p1, p9}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .registers 13

    .line 1
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;

    .line 2
    .line 3
    iget-object v7, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->$lastOutput:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 4
    .line 5
    iget-object v8, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->$readingPayloadRef:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->$store:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->$j:Ljava/io/File;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->$response:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->$requestedAtRef:Ljava/util/concurrent/atomic/AtomicLong;

    .line 14
    .line 15
    iget-object v5, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 16
    .line 17
    iget-object v6, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->$service:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 18
    .line 19
    move-object v9, p2

    .line 20
    invoke-direct/range {v0 .. v9}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;-><init>(Lcom/xuannguyen/cmtoppo/core/JobStore;Ljava/io/File;Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicLong;Lcom/xuannguyen/cmtoppo/MainViewModel;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/util/concurrent/atomic/AtomicBoolean;Lkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->L$0:Ljava/lang/Object;

    .line 24
    .line 25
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
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 11

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->L$0:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lkotlinx/coroutines/CoroutineScope;

    .line 4
    .line 5
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 6
    .line 7
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->$service:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 11
    .line 12
    :try_start_b
    new-instance v0, Lorg/json/JSONObject;

    .line 13
    .line 14
    iget-object p1, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 17
    .line 18
    invoke-interface {p1}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->identity()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string p1, "bootStamp"

    .line 26
    .line 27
    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1
    :try_end_1e
    .catchall {:try_start_b .. :try_end_1e} :catchall_1f

    .line 31
    goto :goto_25

    .line 32
    :catchall_1f
    move-exception v0

    .line 33
    move-object p1, v0

    .line 34
    invoke-static {p1}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    :goto_25
    instance-of v0, p1, Lkotlin/Result$Failure;

    .line 39
    .line 40
    if-eqz v0, :cond_2b

    .line 41
    .line 42
    const-string p1, ""

    .line 43
    .line 44
    :cond_2b
    check-cast p1, Ljava/lang/String;

    .line 45
    .line 46
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->$response:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->$requestedAtRef:Ljava/util/concurrent/atomic/AtomicLong;

    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 54
    .line 55
    .line 56
    move-result-wide v1

    .line 57
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 58
    .line 59
    iget v3, v3, Lcom/xuannguyen/cmtoppo/MainViewModel;->bootCount:I

    .line 60
    .line 61
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 62
    .line 63
    .line 64
    move-result-wide v4

    .line 65
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    iget-object v6, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->$store:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 69
    .line 70
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    iget-object v7, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->$j:Ljava/io/File;

    .line 74
    .line 75
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    new-instance v8, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda12;

    .line 79
    .line 80
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 81
    .line 82
    .line 83
    iput-object v7, v8, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda12;->f$0:Ljava/io/File;

    .line 84
    .line 85
    iput-object v6, v8, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda12;->f$1:Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 86
    .line 87
    iput v3, v8, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda12;->f$2:I

    .line 88
    .line 89
    iput-wide v1, v8, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda12;->f$3:J

    .line 90
    .line 91
    iput-object v0, v8, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda12;->f$4:Ljava/lang/String;

    .line 92
    .line 93
    iput-wide v4, v8, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda12;->f$5:J

    .line 94
    .line 95
    iput-object p1, v8, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda12;->f$6:Ljava/lang/String;

    .line 96
    .line 97
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 98
    .line 99
    .line 100
    invoke-static {v7, v8}, Lcom/xuannguyen/cmtoppo/core/JobStore;->withLock(Ljava/io/File;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    check-cast p1, Ljava/lang/Boolean;

    .line 105
    .line 106
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    if-eqz p1, :cond_8c

    .line 111
    .line 112
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->$j:Ljava/io/File;

    .line 113
    .line 114
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->$requestedAtRef:Ljava/util/concurrent/atomic/AtomicLong;

    .line 115
    .line 116
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->$service:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 117
    .line 118
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->$lastOutput:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 119
    .line 120
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->$readingPayloadRef:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 121
    .line 122
    iget-object v5, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$12;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 123
    .line 124
    :try_start_7b
    invoke-static/range {v0 .. v5}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2;->invokeSuspend$readProgress(Ljava/io/File;Ljava/util/concurrent/atomic/AtomicLong;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/xuannguyen/cmtoppo/MainViewModel;)V

    .line 125
    .line 126
    .line 127
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_80
    .catchall {:try_start_7b .. :try_end_80} :catchall_81

    .line 128
    .line 129
    goto :goto_87

    .line 130
    :catchall_81
    move-exception v0

    .line 131
    move-object p0, v0

    .line 132
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    :goto_87
    invoke-static {p0}, Lkotlin/Result;->box-impl(Ljava/lang/Object;)Lkotlin/Result;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    return-object p0

    .line 141
    :cond_8c
    const-string p0, "CMT_ROOT_RESTART_REQUIRED"

    .line 142
    .line 143
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    const/4 p0, 0x0

    .line 147
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.MainViewModel$ensureRoot$2.AnonymousClass18 (com.xuannguyen.cmtoppo.MainViewModel$ensureRoot$2$18)
.class public final Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic $r8$classId:B

.field public final synthetic $verifiedStatus:Lcom/xuannguyen/cmtoppo/UiText;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;


# direct methods
.method public synthetic constructor <init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lcom/xuannguyen/cmtoppo/UiText;Lkotlin/coroutines/Continuation;B)V
    .registers 5

    .line 1
    iput-byte p4, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;->$r8$classId:B

    .line 2
    .line 3
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;->$verifiedStatus:Lcom/xuannguyen/cmtoppo/UiText;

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
    .registers 5

    .line 1
    iget-byte p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;->$r8$classId:B

    .line 2
    .line 3
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;->$verifiedStatus:Lcom/xuannguyen/cmtoppo/UiText;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 6
    .line 7
    packed-switch p1, :pswitch_data_18

    .line 8
    .line 9
    .line 10
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-direct {p1, p0, v0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lcom/xuannguyen/cmtoppo/UiText;Lkotlin/coroutines/Continuation;B)V

    .line 14
    .line 15
    .line 16
    return-object p1

    .line 17
    :pswitch_10
    new-instance p1, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-direct {p1, p0, v0, p2, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Lcom/xuannguyen/cmtoppo/UiText;Lkotlin/coroutines/Continuation;B)V

    .line 21
    .line 22
    .line 23
    return-object p1

    .line 24
    nop

    .line 25
    :pswitch_data_18
    .packed-switch 0x0
        :pswitch_10
    .end packed-switch
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 5

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;->$r8$classId:B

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
    packed-switch v0, :pswitch_data_20

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    return-object v1

    .line 22
    :pswitch_15
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;

    .line 27
    .line 28
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    return-object v1

    .line 32
    nop

    .line 33
    :pswitch_data_20
    .packed-switch 0x0
        :pswitch_15
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 5

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;->$r8$classId:B

    .line 2
    .line 3
    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;->$verifiedStatus:Lcom/xuannguyen/cmtoppo/UiText;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$18;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_22

    .line 10
    .line 11
    .line 12
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 13
    .line 14
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v2}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setRootStatus(Lcom/xuannguyen/cmtoppo/UiText;)V

    .line 18
    .line 19
    .line 20
    return-object v1

    .line 21
    :pswitch_14
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 22
    .line 23
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    invoke-virtual {p0, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setRootProbed(Z)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v2}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setRootStatus(Lcom/xuannguyen/cmtoppo/UiText;)V

    .line 31
    .line 32
    .line 33
    return-object v1

    .line 34
    nop

    .line 35
    :pswitch_data_22
    .packed-switch 0x0
        :pswitch_14
    .end packed-switch
.end method

###### Class com.xuannguyen.cmtoppo.MainViewModel$ensureRoot$2.AnonymousClass22 (com.xuannguyen.cmtoppo.MainViewModel$ensureRoot$2$22)
.class public final Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic $elapsedSecs:J

.field public final synthetic $r8$classId:B

.field public synthetic this$0:Ljava/lang/Object;


# direct methods
.method public constructor <init>(JLkotlin/coroutines/Continuation;)V
    .registers 5

    const/4 v0, 0x2

    iput-byte v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->$r8$classId:B

    .line 12
    iput-wide p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->$elapsedSecs:J

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/xuannguyen/cmtoppo/MainViewModel;JLkotlin/coroutines/Continuation;B)V
    .registers 6

    .line 1
    iput-byte p5, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->$r8$classId:B

    .line 2
    .line 3
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->this$0:Ljava/lang/Object;

    .line 4
    .line 5
    iput-wide p2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->$elapsedSecs:J

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .registers 13

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->$r8$classId:B

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_30

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;

    .line 7
    .line 8
    iget-wide v1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->$elapsedSecs:J

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;-><init>(JLkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->this$0:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :pswitch_f
    new-instance v3, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;

    .line 17
    .line 18
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->this$0:Ljava/lang/Object;

    .line 19
    .line 20
    move-object v4, p1

    .line 21
    check-cast v4, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 22
    .line 23
    iget-wide v5, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->$elapsedSecs:J

    .line 24
    .line 25
    const/4 v8, 0x1

    .line 26
    move-object v7, p2

    .line 27
    invoke-direct/range {v3 .. v8}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;JLkotlin/coroutines/Continuation;B)V

    .line 28
    .line 29
    .line 30
    return-object v3

    .line 31
    :pswitch_1e
    move-object v7, p2

    .line 32
    new-instance v4, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;

    .line 33
    .line 34
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->this$0:Ljava/lang/Object;

    .line 35
    .line 36
    move-object v5, p1

    .line 37
    check-cast v5, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 38
    .line 39
    iget-wide p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->$elapsedSecs:J

    .line 40
    .line 41
    const/4 v9, 0x0

    .line 42
    move-object v8, v7

    .line 43
    move-wide v6, p0

    .line 44
    invoke-direct/range {v4 .. v9}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;JLkotlin/coroutines/Continuation;B)V

    .line 45
    .line 46
    .line 47
    return-object v4

    .line 48
    nop

    .line 49
    :pswitch_data_30
    .packed-switch 0x0
        :pswitch_1e
        :pswitch_f
    .end packed-switch
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 5

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->$r8$classId:B

    .line 2
    .line 3
    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_32

    .line 6
    .line 7
    .line 8
    check-cast p1, Landroidx/compose/foundation/gestures/ScrollingLogic$nestedScrollScope$1;

    .line 9
    .line 10
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    return-object v1

    .line 22
    :pswitch_15
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 23
    .line 24
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 25
    .line 26
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;

    .line 31
    .line 32
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    return-object v1

    .line 36
    :pswitch_23
    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    .line 37
    .line 38
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 39
    .line 40
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    check-cast p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;

    .line 45
    .line 46
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    return-object v1

    .line 50
    nop

    .line 51
    :pswitch_data_32
    .packed-switch 0x0
        :pswitch_23
        :pswitch_15
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 6

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->$r8$classId:B

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    packed-switch v0, :pswitch_data_56

    .line 5
    .line 6
    .line 7
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 8
    .line 9
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->this$0:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p1, Landroidx/compose/foundation/gestures/ScrollingLogic$nestedScrollScope$1;

    .line 15
    .line 16
    iget-wide v2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->$elapsedSecs:J

    .line 17
    .line 18
    iget-object p0, p1, Landroidx/compose/foundation/gestures/ScrollingLogic$nestedScrollScope$1;->this$0:Landroidx/compose/foundation/gestures/ScrollingLogic;

    .line 19
    .line 20
    iget-object p1, p0, Landroidx/compose/foundation/gestures/ScrollingLogic;->outerStateScope:Landroidx/compose/foundation/gestures/ScrollScope;

    .line 21
    .line 22
    invoke-virtual {p0, p1, v2, v3, v1}, Landroidx/compose/foundation/gestures/ScrollingLogic;->performScroll-3eAAhYA(Landroidx/compose/foundation/gestures/ScrollScope;JI)J

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0

    .line 28
    :pswitch_1b
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    .line 30
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->this$0:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p1, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getUpdateDownloading()Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_3b

    .line 42
    .line 43
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->this$0:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p1, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 46
    .line 47
    iget-boolean p1, p1, Lcom/xuannguyen/cmtoppo/MainViewModel;->updateCancelled:Z

    .line 48
    .line 49
    if-nez p1, :cond_3b

    .line 50
    .line 51
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->this$0:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast p1, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 54
    .line 55
    iget-wide v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->$elapsedSecs:J

    .line 56
    .line 57
    invoke-virtual {p1, v0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setUpdateDownloadedBytes(J)V

    .line 58
    .line 59
    .line 60
    :cond_3b
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 61
    .line 62
    return-object p0

    .line 63
    :pswitch_3e
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 64
    .line 65
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->this$0:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast p1, Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 71
    .line 72
    iget-wide v2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$22;->$elapsedSecs:J

    .line 73
    .line 74
    invoke-virtual {p1, v2, v3}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setRootSeconds(J)V

    .line 75
    .line 76
    .line 77
    const/4 p0, 0x0

    .line 78
    invoke-virtual {p1, p0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->setRootBusy(Z)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel;->syncOperationKeepAlive(Z)V

    .line 82
    .line 83
    .line 84
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 85
    .line 86
    return-object p0

    .line 87
    :pswitch_data_56
    .packed-switch 0x0
        :pswitch_3e
        :pswitch_1b
    .end packed-switch
.end method
