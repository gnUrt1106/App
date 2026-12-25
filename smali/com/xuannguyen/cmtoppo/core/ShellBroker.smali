###### Class com.xuannguyen.cmtoppo.core.ShellBroker (com.xuannguyen.cmtoppo.core.ShellBroker)
.class public final Lcom/xuannguyen/cmtoppo/core/ShellBroker;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# static fields
.field public static final workerSeq:Ljava/util/concurrent/atomic/AtomicInteger;

.field public static final workers:Ljava/util/concurrent/ThreadPoolExecutor;


# instance fields
.field public volatile bridge:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

.field public context:Landroid/content/Context;

.field public credentials$delegate:Lkotlin/SynchronizedLazyImpl;

.field public volatile deathRecipient:Lcom/xuannguyen/cmtoppo/core/ShellBroker$$ExternalSyntheticLambda2;

.field public discoveries:Ljava/util/ArrayList;

.field public discoveryLock:Ljava/lang/Object;

.field public discoveryTimer:Lkotlinx/coroutines/StandaloneCoroutine;

.field public volatile generation:I

.field public lock:Lkotlinx/coroutines/sync/MutexImpl;

.field public nsd:Landroid/net/nsd/NsdManager;

.field public onConnectionError:Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda8;

.field public resolutions:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public scope:Lkotlinx/coroutines/internal/ContextScope;

.field public setup:Lkotlinx/coroutines/flow/StateFlowImpl;


# direct methods
.method static constructor <clinit>()V
    .registers 10

    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->workerSeq:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 8
    .line 9
    new-instance v2, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 10
    .line 11
    new-instance v8, Ljava/util/concurrent/LinkedBlockingQueue;

    .line 12
    .line 13
    const/16 v0, 0x100

    .line 14
    .line 15
    invoke-direct {v8, v0}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>(I)V

    .line 16
    .line 17
    .line 18
    new-instance v9, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda1;

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    invoke-direct {v9, v0}, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda1;-><init>(B)V

    .line 22
    .line 23
    .line 24
    const/16 v3, 0x8

    .line 25
    .line 26
    const/16 v4, 0x8

    .line 27
    .line 28
    const-wide/16 v5, 0x1e

    .line 29
    .line 30
    sget-object v7, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 31
    .line 32
    invoke-direct/range {v2 .. v9}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2, v0}, Ljava/util/concurrent/ThreadPoolExecutor;->allowCoreThreadTimeOut(Z)V

    .line 36
    .line 37
    .line 38
    sput-object v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->workers:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 39
    .line 40
    return-void
.end method

.method public static synthetic connect$default(Lcom/xuannguyen/cmtoppo/core/ShellBroker;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .registers 3

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->connect(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static failure(ILjava/lang/String;)Lcom/xuannguyen/cmtoppo/core/ShellBroker$ConnectionFailure;
    .registers 10

    .line 1
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$ConnectionFailure;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    invoke-static {p0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 11
    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    const-string v3, "CMT connection: "

    .line 15
    .line 16
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string p1, "; API "

    .line 23
    .line 24
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    const/4 v6, 0x0

    .line 35
    const/16 v7, 0xb

    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    const/4 v4, 0x0

    .line 39
    invoke-static/range {v2 .. v7}, Lcom/xuannguyen/cmtoppo/UiText;->copy$default(Lcom/xuannguyen/cmtoppo/UiText;ILjava/util/List;Ljava/lang/String;Ljava/util/Map;I)Lcom/xuannguyen/cmtoppo/UiText;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/UiText;->raw:Ljava/lang/String;

    .line 44
    .line 45
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    iput-object p0, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$ConnectionFailure;->text:Lcom/xuannguyen/cmtoppo/UiText;

    .line 49
    .line 50
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 51
    .line 52
    .line 53
    return-object v0
.end method


# virtual methods
.method public final attach(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    instance-of v2, v1, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;

    .line 6
    .line 7
    if-eqz v2, :cond_17

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;

    .line 11
    .line 12
    iget v3, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->label:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_17

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->label:I

    .line 22
    .line 23
    goto :goto_1c

    .line 24
    :cond_17
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;-><init>(Lcom/xuannguyen/cmtoppo/core/ShellBroker;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 27
    .line 28
    .line 29
    :goto_1c
    iget-object v1, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->result:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 32
    .line 33
    iget v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->label:I

    .line 34
    .line 35
    const/4 v5, 0x4

    .line 36
    const/4 v9, 0x3

    .line 37
    const/4 v10, 0x2

    .line 38
    const/4 v11, 0x1

    .line 39
    const/4 v12, 0x0

    .line 40
    if-eqz v4, :cond_6c

    .line 41
    .line 42
    if-eq v4, v11, :cond_58

    .line 43
    .line 44
    if-eq v4, v10, :cond_46

    .line 45
    .line 46
    if-ne v4, v9, :cond_40

    .line 47
    .line 48
    iget-object v3, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->L$4:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 49
    .line 50
    iget-object v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->L$3:Landroid/os/IBinder;

    .line 51
    .line 52
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->L$0:Ljava/lang/String;

    .line 53
    .line 54
    :try_start_35
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_38
    .catch Ljava/util/concurrent/CancellationException; {:try_start_35 .. :try_end_38} :catch_3d
    .catch Ljava/lang/Exception; {:try_start_35 .. :try_end_38} :catch_196
    .catchall {:try_start_35 .. :try_end_38} :catchall_3a

    .line 55
    .line 56
    .line 57
    goto/16 :goto_13c

    .line 58
    .line 59
    :catchall_3a
    move-exception v0

    .line 60
    goto/16 :goto_1ab

    .line 61
    .line 62
    :catch_3d
    move-exception v0

    .line 63
    goto/16 :goto_19e

    .line 64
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
    iget-object v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->L$0:Ljava/lang/String;

    .line 72
    .line 73
    :try_start_48
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_4b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_48 .. :try_end_4b} :catch_54
    .catch Ljava/lang/Exception; {:try_start_48 .. :try_end_4b} :catch_51
    .catchall {:try_start_48 .. :try_end_4b} :catchall_4d

    .line 74
    .line 75
    .line 76
    goto/16 :goto_118

    .line 77
    .line 78
    :catchall_4d
    move-exception v0

    .line 79
    move-object v2, v4

    .line 80
    goto/16 :goto_1ab

    .line 81
    .line 82
    :catch_51
    move-object v2, v4

    .line 83
    goto/16 :goto_196

    .line 84
    .line 85
    :catch_54
    move-exception v0

    .line 86
    move-object v2, v4

    .line 87
    goto/16 :goto_19e

    .line 88
    .line 89
    :cond_58
    iget-object v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->L$1:Lkotlinx/coroutines/CompletableDeferredImpl;

    .line 90
    .line 91
    iget-object v11, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->L$0:Ljava/lang/String;

    .line 92
    .line 93
    :try_start_5c
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_5f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5c .. :try_end_5f} :catch_68
    .catch Ljava/lang/Exception; {:try_start_5c .. :try_end_5f} :catch_65
    .catchall {:try_start_5c .. :try_end_5f} :catchall_61

    .line 94
    .line 95
    .line 96
    goto/16 :goto_ef

    .line 97
    .line 98
    :catchall_61
    move-exception v0

    .line 99
    move-object v2, v11

    .line 100
    goto/16 :goto_1ab

    .line 101
    .line 102
    :catch_65
    move-object v2, v11

    .line 103
    goto/16 :goto_196

    .line 104
    .line 105
    :catch_68
    move-exception v0

    .line 106
    move-object v2, v11

    .line 107
    goto/16 :goto_19e

    .line 108
    .line 109
    :cond_6c
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    const/16 v1, 0x20

    .line 113
    .line 114
    new-array v1, v1, [B

    .line 115
    .line 116
    new-instance v4, Ljava/security/SecureRandom;

    .line 117
    .line 118
    invoke-direct {v4}, Ljava/security/SecureRandom;-><init>()V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v4, v1}, Ljava/security/SecureRandom;->nextBytes([B)V

    .line 122
    .line 123
    .line 124
    const-string v4, ""

    .line 125
    .line 126
    new-instance v13, Ljava/lang/StringBuilder;

    .line 127
    .line 128
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v13, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 132
    .line 133
    .line 134
    array-length v14, v1

    .line 135
    const/4 v15, 0x0

    .line 136
    const/16 v16, 0x0

    .line 137
    .line 138
    :goto_89
    if-ge v15, v14, :cond_af

    .line 139
    .line 140
    aget-byte v17, v1, v15

    .line 141
    .line 142
    add-int/lit8 v6, v16, 0x1

    .line 143
    .line 144
    if-le v6, v11, :cond_94

    .line 145
    .line 146
    invoke-virtual {v13, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 147
    .line 148
    .line 149
    :cond_94
    invoke-static/range {v17 .. v17}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 150
    .line 151
    .line 152
    move-result-object v16

    .line 153
    const-string v9, "%02x"

    .line 154
    .line 155
    filled-new-array/range {v16 .. v16}, [Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v7

    .line 159
    invoke-static {v7, v11}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v7

    .line 163
    invoke-static {v9, v7}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v7

    .line 167
    invoke-virtual {v13, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 168
    .line 169
    .line 170
    add-int/lit8 v15, v15, 0x1

    .line 171
    .line 172
    move/from16 v16, v6

    .line 173
    .line 174
    const/4 v9, 0x3

    .line 175
    goto :goto_89

    .line 176
    :cond_af
    invoke-virtual {v13, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/ShellProvider;->pending:Lkotlin/Pair;

    .line 184
    .line 185
    const-class v4, Lcom/xuannguyen/cmtoppo/core/ShellProvider;

    .line 186
    .line 187
    monitor-enter v4

    .line 188
    :try_start_bb
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/ShellProvider;->pending:Lkotlin/Pair;

    .line 189
    .line 190
    if-eqz v6, :cond_cc

    .line 191
    .line 192
    iget-object v6, v6, Lkotlin/Pair;->second:Ljava/lang/Object;

    .line 193
    .line 194
    check-cast v6, Lkotlinx/coroutines/CompletableDeferredImpl;

    .line 195
    .line 196
    if-eqz v6, :cond_cc

    .line 197
    .line 198
    invoke-virtual {v6, v12}, Lkotlinx/coroutines/JobSupport;->cancel(Ljava/util/concurrent/CancellationException;)V

    .line 199
    .line 200
    .line 201
    goto :goto_cc

    .line 202
    :catchall_c9
    move-exception v0

    .line 203
    goto/16 :goto_1b1

    .line 204
    .line 205
    :cond_cc
    :goto_cc
    invoke-static {}, Lkotlinx/coroutines/DelayKt;->CompletableDeferred$default()Lkotlinx/coroutines/CompletableDeferredImpl;

    .line 206
    .line 207
    .line 208
    move-result-object v6

    .line 209
    new-instance v7, Lkotlin/Pair;

    .line 210
    .line 211
    invoke-direct {v7, v1, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    sput-object v7, Lcom/xuannguyen/cmtoppo/core/ShellProvider;->pending:Lkotlin/Pair;
    :try_end_d7
    .catchall {:try_start_bb .. :try_end_d7} :catchall_c9

    .line 215
    .line 216
    monitor-exit v4

    .line 217
    :try_start_d8
    new-instance v4, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;

    .line 218
    .line 219
    invoke-direct {v4, v0, v1, v12, v5}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;-><init>(Lcom/xuannguyen/cmtoppo/core/ShellBroker;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 220
    .line 221
    .line 222
    iput-object v1, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->L$0:Ljava/lang/String;

    .line 223
    .line 224
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->L$1:Lkotlinx/coroutines/CompletableDeferredImpl;

    .line 225
    .line 226
    iput v11, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->label:I

    .line 227
    .line 228
    const-wide/16 v7, 0xbb8

    .line 229
    .line 230
    invoke-static {v7, v8, v4, v2}, Lkotlinx/coroutines/DelayKt;->withTimeout(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v4
    :try_end_e9
    .catch Ljava/util/concurrent/CancellationException; {:try_start_d8 .. :try_end_e9} :catch_193
    .catch Ljava/lang/Exception; {:try_start_d8 .. :try_end_e9} :catch_191
    .catchall {:try_start_d8 .. :try_end_e9} :catchall_18e

    .line 234
    if-ne v4, v3, :cond_ec

    .line 235
    .line 236
    goto :goto_136

    .line 237
    :cond_ec
    move-object v11, v1

    .line 238
    move-object v1, v4

    .line 239
    move-object v4, v6

    .line 240
    :goto_ef
    :try_start_ef
    check-cast v1, Ljava/lang/String;

    .line 241
    .line 242
    const-string v6, "OK"

    .line 243
    .line 244
    invoke-static {v1, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result v1

    .line 248
    if-nez v1, :cond_101

    .line 249
    .line 250
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
    :try_end_fb
    .catch Ljava/util/concurrent/CancellationException; {:try_start_ef .. :try_end_fb} :catch_68
    .catch Ljava/lang/Exception; {:try_start_ef .. :try_end_fb} :catch_65
    .catchall {:try_start_ef .. :try_end_fb} :catchall_61

    .line 251
    .line 252
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/ShellProvider;->pending:Lkotlin/Pair;

    .line 253
    .line 254
    invoke-static {v11}, Lkotlin/UnsignedKt;->cancel(Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    return-object v0

    .line 258
    :cond_101
    :try_start_101
    new-instance v1, Landroidx/compose/material3/ThumbNode$onAttach$1;

    .line 259
    .line 260
    const/16 v6, 0xd

    .line 261
    .line 262
    invoke-direct {v1, v4, v12, v6}, Landroidx/compose/material3/ThumbNode$onAttach$1;-><init>(Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 263
    .line 264
    .line 265
    iput-object v11, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->L$0:Ljava/lang/String;

    .line 266
    .line 267
    iput-object v12, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->L$1:Lkotlinx/coroutines/CompletableDeferredImpl;

    .line 268
    .line 269
    iput v10, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->label:I

    .line 270
    .line 271
    const-wide/16 v6, 0x7d0

    .line 272
    .line 273
    invoke-static {v6, v7, v1, v2}, Lkotlinx/coroutines/DelayKt;->withTimeout(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    move-result-object v1
    :try_end_114
    .catch Ljava/util/concurrent/CancellationException; {:try_start_101 .. :try_end_114} :catch_68
    .catch Ljava/lang/Exception; {:try_start_101 .. :try_end_114} :catch_65
    .catchall {:try_start_101 .. :try_end_114} :catchall_61

    .line 277
    if-ne v1, v3, :cond_117

    .line 278
    .line 279
    goto :goto_136

    .line 280
    :cond_117
    move-object v4, v11

    .line 281
    :goto_118
    :try_start_118
    check-cast v1, Landroid/os/IBinder;

    .line 282
    .line 283
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/IShellBridge$Stub;->asInterface(Landroid/os/IBinder;)Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 284
    .line 285
    .line 286
    move-result-object v6

    .line 287
    new-instance v7, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;

    .line 288
    .line 289
    const/4 v8, 0x3

    .line 290
    invoke-direct {v7, v0, v6, v12, v8}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;-><init>(Lcom/xuannguyen/cmtoppo/core/ShellBroker;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 291
    .line 292
    .line 293
    iput-object v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->L$0:Ljava/lang/String;

    .line 294
    .line 295
    iput-object v12, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->L$1:Lkotlinx/coroutines/CompletableDeferredImpl;

    .line 296
    .line 297
    iput-object v1, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->L$3:Landroid/os/IBinder;

    .line 298
    .line 299
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->L$4:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 300
    .line 301
    iput v8, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->label:I

    .line 302
    .line 303
    const-wide/16 v8, 0x7d0

    .line 304
    .line 305
    invoke-static {v8, v9, v7, v2}, Lkotlinx/coroutines/DelayKt;->withTimeout(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v2
    :try_end_134
    .catch Ljava/util/concurrent/CancellationException; {:try_start_118 .. :try_end_134} :catch_54
    .catch Ljava/lang/Exception; {:try_start_118 .. :try_end_134} :catch_51
    .catchall {:try_start_118 .. :try_end_134} :catchall_4d

    .line 309
    if-ne v2, v3, :cond_137

    .line 310
    .line 311
    :goto_136
    return-object v3

    .line 312
    :cond_137
    move-object v3, v4

    .line 313
    move-object v4, v1

    .line 314
    move-object v1, v2

    .line 315
    move-object v2, v3

    .line 316
    move-object v3, v6

    .line 317
    :goto_13c
    :try_start_13c
    check-cast v1, Lorg/json/JSONObject;

    .line 318
    .line 319
    const-string v6, "uid"

    .line 320
    .line 321
    invoke-virtual {v1, v6}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 322
    .line 323
    .line 324
    move-result v6

    .line 325
    const/16 v7, 0x7d0

    .line 326
    .line 327
    if-ne v6, v7, :cond_186

    .line 328
    .line 329
    const-string v6, "protocol"

    .line 330
    .line 331
    invoke-virtual {v1, v6}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 332
    .line 333
    .line 334
    move-result v6

    .line 335
    if-ne v6, v5, :cond_186

    .line 336
    .line 337
    const-string v5, "apk"

    .line 338
    .line 339
    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->context:Landroid/content/Context;

    .line 344
    .line 345
    invoke-virtual {v5}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 346
    .line 347
    .line 348
    move-result-object v5

    .line 349
    iget-object v5, v5, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    .line 350
    .line 351
    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 352
    .line 353
    .line 354
    move-result v1

    .line 355
    if-eqz v1, :cond_186

    .line 356
    .line 357
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/ShellBroker$$ExternalSyntheticLambda2;

    .line 358
    .line 359
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 360
    .line 361
    .line 362
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/core/ShellBroker$$ExternalSyntheticLambda2;->f$0:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 363
    .line 364
    iput-object v4, v1, Lcom/xuannguyen/cmtoppo/core/ShellBroker$$ExternalSyntheticLambda2;->f$1:Landroid/os/IBinder;

    .line 365
    .line 366
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 367
    .line 368
    .line 369
    iput-object v3, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->bridge:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 370
    .line 371
    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->deathRecipient:Lcom/xuannguyen/cmtoppo/core/ShellBroker$$ExternalSyntheticLambda2;

    .line 372
    .line 373
    const/4 v3, 0x0

    .line 374
    invoke-interface {v4, v1, v3}, Landroid/os/IBinder;->linkToDeath(Landroid/os/IBinder$DeathRecipient;I)V

    .line 375
    .line 376
    .line 377
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->getReady()Z

    .line 378
    .line 379
    .line 380
    move-result v0

    .line 381
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 382
    .line 383
    .line 384
    move-result-object v0
    :try_end_180
    .catch Ljava/util/concurrent/CancellationException; {:try_start_13c .. :try_end_180} :catch_3d
    .catch Ljava/lang/Exception; {:try_start_13c .. :try_end_180} :catch_196
    .catchall {:try_start_13c .. :try_end_180} :catchall_3a

    .line 385
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/ShellProvider;->pending:Lkotlin/Pair;

    .line 386
    .line 387
    invoke-static {v2}, Lkotlin/UnsignedKt;->cancel(Ljava/lang/String;)V

    .line 388
    .line 389
    .line 390
    return-object v0

    .line 391
    :cond_186
    :try_start_186
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 392
    .line 393
    const-string v1, "Check failed."

    .line 394
    .line 395
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    throw v0
    :try_end_18e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_186 .. :try_end_18e} :catch_3d
    .catch Ljava/lang/Exception; {:try_start_186 .. :try_end_18e} :catch_196
    .catchall {:try_start_186 .. :try_end_18e} :catchall_3a

    .line 399
    :catchall_18e
    move-exception v0

    .line 400
    move-object v2, v1

    .line 401
    goto :goto_1ab

    .line 402
    :catch_191
    move-object v2, v1

    .line 403
    goto :goto_196

    .line 404
    :catch_193
    move-exception v0

    .line 405
    move-object v2, v1

    .line 406
    goto :goto_19e

    .line 407
    :catch_196
    :goto_196
    :try_start_196
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
    :try_end_198
    .catchall {:try_start_196 .. :try_end_198} :catchall_3a

    .line 408
    .line 409
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/ShellProvider;->pending:Lkotlin/Pair;

    .line 410
    .line 411
    invoke-static {v2}, Lkotlin/UnsignedKt;->cancel(Ljava/lang/String;)V

    .line 412
    .line 413
    .line 414
    return-object v0

    .line 415
    :goto_19e
    :try_start_19e
    instance-of v1, v0, Lkotlinx/coroutines/TimeoutCancellationException;

    .line 416
    .line 417
    if-eqz v1, :cond_1aa

    .line 418
    .line 419
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
    :try_end_1a4
    .catchall {:try_start_19e .. :try_end_1a4} :catchall_3a

    .line 420
    .line 421
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/ShellProvider;->pending:Lkotlin/Pair;

    .line 422
    .line 423
    invoke-static {v2}, Lkotlin/UnsignedKt;->cancel(Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    return-object v0

    .line 427
    :cond_1aa
    :try_start_1aa
    throw v0
    :try_end_1ab
    .catchall {:try_start_1aa .. :try_end_1ab} :catchall_3a

    .line 428
    :goto_1ab
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/ShellProvider;->pending:Lkotlin/Pair;

    .line 429
    .line 430
    invoke-static {v2}, Lkotlin/UnsignedKt;->cancel(Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    throw v0

    .line 434
    :goto_1b1
    monitor-exit v4

    .line 435
    throw v0
.end method

.method public final close()V
    .registers 4

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->bridge:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->deathRecipient:Lcom/xuannguyen/cmtoppo/core/ShellBroker$$ExternalSyntheticLambda2;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iput-object v2, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->bridge:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 7
    .line 8
    iput-object v2, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->deathRecipient:Lcom/xuannguyen/cmtoppo/core/ShellBroker$$ExternalSyntheticLambda2;

    .line 9
    .line 10
    if-eqz v0, :cond_1a

    .line 11
    .line 12
    if-eqz v1, :cond_1a

    .line 13
    .line 14
    :try_start_d
    invoke-interface {v0}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-interface {p0, v1, v0}, Landroid/os/IBinder;->unlinkToDeath(Landroid/os/IBinder$DeathRecipient;I)Z
    :try_end_15
    .catchall {:try_start_d .. :try_end_15} :catchall_16

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :catchall_16
    move-exception p0

    .line 24
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 25
    .line 26
    .line 27
    :cond_1a
    return-void
.end method

.method public final collectDiagnostics(Lcom/xuannguyen/cmtoppo/core/RuntimePackage;Ljava/lang/String;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 12

    .line 1
    instance-of v0, p3, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;

    .line 2
    .line 3
    if-eqz v0, :cond_13

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->label:I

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
    iput v1, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->label:I

    .line 18
    .line 19
    goto :goto_18

    .line 20
    :cond_13
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;-><init>(Lcom/xuannguyen/cmtoppo/core/ShellBroker;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 23
    .line 24
    .line 25
    :goto_18
    iget-object p3, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 28
    .line 29
    iget v2, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x1

    .line 34
    const/4 v6, 0x0

    .line 35
    if-eqz v2, :cond_49

    .line 36
    .line 37
    if-eq v2, v5, :cond_3b

    .line 38
    .line 39
    if-ne v2, v3, :cond_35

    .line 40
    .line 41
    iget-object p1, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->L$2:Lkotlinx/coroutines/sync/MutexImpl;

    .line 42
    .line 43
    iget-object p2, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->L$1:Ljava/lang/String;

    .line 44
    .line 45
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->L$0:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 46
    .line 47
    :try_start_2e
    invoke-static {p3}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_31
    .catchall {:try_start_2e .. :try_end_31} :catchall_32

    .line 48
    .line 49
    .line 50
    goto :goto_7c

    .line 51
    :catchall_32
    move-exception p0

    .line 52
    goto/16 :goto_c8

    .line 53
    .line 54
    :cond_35
    const-string p0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    return-object v6

    .line 60
    :cond_3b
    iget p1, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->I$0:I

    .line 61
    .line 62
    iget-object p2, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->L$2:Lkotlinx/coroutines/sync/MutexImpl;

    .line 63
    .line 64
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->L$1:Ljava/lang/String;

    .line 65
    .line 66
    iget-object v7, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->L$0:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 67
    .line 68
    invoke-static {p3}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    move p3, p1

    .line 72
    move-object p1, v7

    .line 73
    goto :goto_62

    .line 74
    :cond_49
    invoke-static {p3}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    iget-object p3, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->lock:Lkotlinx/coroutines/sync/MutexImpl;

    .line 78
    .line 79
    iput-object p1, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->L$0:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 80
    .line 81
    iput-object p2, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->L$1:Ljava/lang/String;

    .line 82
    .line 83
    iput-object p3, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->L$2:Lkotlinx/coroutines/sync/MutexImpl;

    .line 84
    .line 85
    iput v4, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->I$0:I

    .line 86
    .line 87
    iput v5, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->label:I

    .line 88
    .line 89
    invoke-virtual {p3, v0}, Lkotlinx/coroutines/sync/MutexImpl;->lock(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    if-ne v2, v1, :cond_5f

    .line 94
    .line 95
    goto :goto_78

    .line 96
    :cond_5f
    move-object v2, p2

    .line 97
    move-object p2, p3

    .line 98
    move p3, v4

    .line 99
    :goto_62
    :try_start_62
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->getReady()Z

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    if-nez v7, :cond_8b

    .line 104
    .line 105
    iput-object p1, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->L$0:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 106
    .line 107
    iput-object v2, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->L$1:Ljava/lang/String;

    .line 108
    .line 109
    iput-object p2, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->L$2:Lkotlinx/coroutines/sync/MutexImpl;

    .line 110
    .line 111
    iput p3, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->I$0:I

    .line 112
    .line 113
    iput v3, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->label:I

    .line 114
    .line 115
    invoke-virtual {p0, v0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->attach(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p3
    :try_end_76
    .catchall {:try_start_62 .. :try_end_76} :catchall_88

    .line 119
    if-ne p3, v1, :cond_79

    .line 120
    .line 121
    :goto_78
    return-object v1

    .line 122
    :cond_79
    move-object v0, p1

    .line 123
    move-object p1, p2

    .line 124
    move-object p2, v2

    .line 125
    :goto_7c
    :try_start_7c
    check-cast p3, Ljava/lang/Boolean;

    .line 126
    .line 127
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 128
    .line 129
    .line 130
    move-result p3

    .line 131
    if-eqz p3, :cond_8f

    .line 132
    .line 133
    move-object v2, p2

    .line 134
    move-object p2, p1

    .line 135
    move-object p1, v0

    .line 136
    goto :goto_8b

    .line 137
    :catchall_88
    move-exception p0

    .line 138
    move-object p1, p2

    .line 139
    goto :goto_c8

    .line 140
    :cond_8b
    :goto_8b
    move-object v0, p1

    .line 141
    move-object p1, p2

    .line 142
    move-object p2, v2

    .line 143
    move v4, v5

    .line 144
    :cond_8f
    if-eqz v4, :cond_c0

    .line 145
    .line 146
    if-eqz v0, :cond_b0

    .line 147
    .line 148
    iget-object p3, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->bridge:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 149
    .line 150
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 151
    .line 152
    .line 153
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->envelope:Ljava/lang/String;

    .line 154
    .line 155
    invoke-static {p3, v0}, Landroidx/core/os/BundleKt;->trustRuntimeEnvelope(Lcom/xuannguyen/cmtoppo/core/IShellBridge;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    invoke-static {p2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 159
    .line 160
    .line 161
    move-result p3
    :try_end_a1
    .catchall {:try_start_7c .. :try_end_a1} :catchall_32

    .line 162
    if-nez p3, :cond_b0

    .line 163
    .line 164
    :try_start_a3
    iget-object p3, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->bridge:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 165
    .line 166
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 167
    .line 168
    .line 169
    invoke-interface {p3, p2}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->supportAssessment(Ljava/lang/String;)Ljava/lang/String;
    :try_end_ab
    .catchall {:try_start_a3 .. :try_end_ab} :catchall_ac

    .line 170
    .line 171
    .line 172
    goto :goto_b0

    .line 173
    :catchall_ac
    move-exception p2

    .line 174
    :try_start_ad
    invoke-static {p2}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 175
    .line 176
    .line 177
    :cond_b0
    :goto_b0
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->bridge:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 178
    .line 179
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 180
    .line 181
    .line 182
    invoke-interface {p0}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->diagnostics()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p0
    :try_end_b9
    .catchall {:try_start_ad .. :try_end_b9} :catchall_32

    .line 186
    invoke-virtual {p1, v6}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 190
    .line 191
    .line 192
    return-object p0

    .line 193
    :cond_c0
    :try_start_c0
    const-string p0, "CMT service is disconnected"

    .line 194
    .line 195
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 196
    .line 197
    invoke-direct {p2, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    throw p2
    :try_end_c8
    .catchall {:try_start_c0 .. :try_end_c8} :catchall_32

    .line 201
    :goto_c8
    invoke-virtual {p1, v6}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    throw p0
.end method

.method public final connect(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .registers 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    const-string v2, "service (2 attempts): "

    .line 6
    .line 7
    instance-of v3, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;

    .line 8
    .line 9
    if-eqz v3, :cond_1a

    .line 10
    .line 11
    move-object v3, v0

    .line 12
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;

    .line 13
    .line 14
    iget v4, v3, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->label:I

    .line 15
    .line 16
    const/high16 v5, -0x80000000

    .line 17
    .line 18
    and-int v6, v4, v5

    .line 19
    .line 20
    if-eqz v6, :cond_1a

    .line 21
    .line 22
    sub-int/2addr v4, v5

    .line 23
    iput v4, v3, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->label:I

    .line 24
    .line 25
    :goto_18
    move-object v13, v3

    .line 26
    goto :goto_20

    .line 27
    :cond_1a
    new-instance v3, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;

    .line 28
    .line 29
    invoke-direct {v3, v1, v0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;-><init>(Lcom/xuannguyen/cmtoppo/core/ShellBroker;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    goto :goto_18

    .line 33
    :goto_20
    iget-object v0, v13, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->result:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v3, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 36
    .line 37
    iget v4, v13, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->label:I

    .line 38
    .line 39
    const/4 v14, 0x0

    .line 40
    const/4 v5, 0x3

    .line 41
    const/4 v6, 0x2

    .line 42
    const/4 v7, 0x1

    .line 43
    const/4 v15, 0x0

    .line 44
    if-eqz v4, :cond_6c

    .line 45
    .line 46
    if-eq v4, v7, :cond_5d

    .line 47
    .line 48
    if-eq v4, v6, :cond_46

    .line 49
    .line 50
    if-ne v4, v5, :cond_40

    .line 51
    .line 52
    iget-object v3, v13, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->L$1:Lkotlinx/coroutines/sync/MutexImpl;

    .line 53
    .line 54
    :try_start_35
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_38
    .catch Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$NoPortException; {:try_start_35 .. :try_end_38} :catch_156
    .catch Ljava/lang/Exception; {:try_start_35 .. :try_end_38} :catch_3d
    .catchall {:try_start_35 .. :try_end_38} :catchall_3a

    .line 55
    .line 56
    .line 57
    goto/16 :goto_110

    .line 58
    .line 59
    :catchall_3a
    move-exception v0

    .line 60
    goto/16 :goto_187

    .line 61
    .line 62
    :catch_3d
    move-exception v0

    .line 63
    goto/16 :goto_125

    .line 64
    .line 65
    :cond_40
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 66
    .line 67
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    return-object v15

    .line 71
    :cond_46
    iget v4, v13, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->I$1:I

    .line 72
    .line 73
    iget v6, v13, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->I$0:I

    .line 74
    .line 75
    iget-object v8, v13, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->L$1:Lkotlinx/coroutines/sync/MutexImpl;

    .line 76
    .line 77
    iget-object v9, v13, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->L$0:Ljava/lang/Integer;

    .line 78
    .line 79
    :try_start_4e
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_51
    .catchall {:try_start_4e .. :try_end_51} :catchall_59

    .line 80
    .line 81
    .line 82
    move/from16 v18, v6

    .line 83
    .line 84
    move v6, v4

    .line 85
    move-object v4, v8

    .line 86
    move/from16 v8, v18

    .line 87
    .line 88
    goto/16 :goto_b4

    .line 89
    .line 90
    :catchall_59
    move-exception v0

    .line 91
    move-object v3, v8

    .line 92
    goto/16 :goto_187

    .line 93
    .line 94
    :cond_5d
    iget v4, v13, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->I$0:I

    .line 95
    .line 96
    iget-object v8, v13, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->L$1:Lkotlinx/coroutines/sync/MutexImpl;

    .line 97
    .line 98
    iget-object v9, v13, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->L$0:Ljava/lang/Integer;

    .line 99
    .line 100
    :try_start_63
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_66
    .catch Lcom/xuannguyen/cmtoppo/core/ShellBroker$ConnectionFailure; {:try_start_63 .. :try_end_66} :catch_69

    .line 101
    .line 102
    .line 103
    move v0, v4

    .line 104
    move-object v4, v9

    .line 105
    goto :goto_97

    .line 106
    :catch_69
    move-exception v0

    .line 107
    goto/16 :goto_18b

    .line 108
    .line 109
    :cond_6c
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    :try_start_6f
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->bridge:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 113
    .line 114
    if-eqz v0, :cond_81

    .line 115
    .line 116
    invoke-interface {v0}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    invoke-interface {v4}, Landroid/os/IBinder;->pingBinder()Z

    .line 121
    .line 122
    .line 123
    move-result v4

    .line 124
    if-eqz v4, :cond_7e

    .line 125
    .line 126
    goto :goto_7f

    .line 127
    :cond_7e
    move-object v0, v15

    .line 128
    :goto_7f
    if-nez v0, :cond_176

    .line 129
    .line 130
    :cond_81
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->lock:Lkotlinx/coroutines/sync/MutexImpl;

    .line 131
    .line 132
    move-object/from16 v4, p1

    .line 133
    .line 134
    iput-object v4, v13, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->L$0:Ljava/lang/Integer;

    .line 135
    .line 136
    iput-object v0, v13, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->L$1:Lkotlinx/coroutines/sync/MutexImpl;

    .line 137
    .line 138
    iput v14, v13, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->I$0:I

    .line 139
    .line 140
    iput v7, v13, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->label:I

    .line 141
    .line 142
    invoke-virtual {v0, v13}, Lkotlinx/coroutines/sync/MutexImpl;->lock(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v8
    :try_end_91
    .catch Lcom/xuannguyen/cmtoppo/core/ShellBroker$ConnectionFailure; {:try_start_6f .. :try_end_91} :catch_69

    .line 146
    if-ne v8, v3, :cond_95

    .line 147
    .line 148
    goto/16 :goto_10e

    .line 149
    .line 150
    :cond_95
    move-object v8, v0

    .line 151
    move v0, v14

    .line 152
    :goto_97
    :try_start_97
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->getReady()Z

    .line 153
    .line 154
    .line 155
    move-result v9

    .line 156
    if-nez v9, :cond_16d

    .line 157
    .line 158
    iput-object v4, v13, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->L$0:Ljava/lang/Integer;

    .line 159
    .line 160
    iput-object v8, v13, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->L$1:Lkotlinx/coroutines/sync/MutexImpl;

    .line 161
    .line 162
    iput v0, v13, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->I$0:I

    .line 163
    .line 164
    iput v14, v13, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->I$1:I

    .line 165
    .line 166
    iput v6, v13, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->label:I

    .line 167
    .line 168
    invoke-virtual {v1, v13}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->attach(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v6
    :try_end_ab
    .catchall {:try_start_97 .. :try_end_ab} :catchall_59

    .line 172
    if-ne v6, v3, :cond_af

    .line 173
    .line 174
    goto/16 :goto_10e

    .line 175
    .line 176
    :cond_af
    move-object v9, v4

    .line 177
    move-object v4, v8

    .line 178
    move v8, v0

    .line 179
    move-object v0, v6

    .line 180
    move v6, v14

    .line 181
    :goto_b4
    :try_start_b4
    check-cast v0, Ljava/lang/Boolean;

    .line 182
    .line 183
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    if-eqz v0, :cond_bf

    .line 188
    .line 189
    move-object v3, v4

    .line 190
    goto/16 :goto_16e

    .line 191
    .line 192
    :cond_bf
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->networkAllowed()Z

    .line 193
    .line 194
    .line 195
    move-result v0
    :try_end_c3
    .catchall {:try_start_b4 .. :try_end_c3} :catchall_11d

    .line 196
    if-eqz v0, :cond_160

    .line 197
    .line 198
    :try_start_c5
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->INSTANCE$4:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 199
    .line 200
    new-instance v10, Lcom/xuannguyen/cmtoppo/core/ShellBroker$$ExternalSyntheticLambda1;

    .line 201
    .line 202
    invoke-direct {v10, v7}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$$ExternalSyntheticLambda1;-><init>(B)V

    .line 203
    .line 204
    .line 205
    iput-object v1, v10, Lcom/xuannguyen/cmtoppo/core/ShellBroker$$ExternalSyntheticLambda1;->f$0:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 206
    .line 207
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 208
    .line 209
    .line 210
    new-instance v11, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;

    .line 211
    .line 212
    invoke-direct {v11, v1, v15, v14}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;-><init>(Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 213
    .line 214
    .line 215
    new-instance v12, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$3;

    .line 216
    .line 217
    invoke-direct {v12, v1, v15, v14}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$3;-><init>(Lcom/xuannguyen/cmtoppo/core/ShellBroker;Lkotlin/coroutines/Continuation;B)V

    .line 218
    .line 219
    .line 220
    move-object/from16 v16, v9

    .line 221
    .line 222
    new-instance v9, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$4;

    .line 223
    .line 224
    invoke-direct {v9, v1, v15}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$4;-><init>(Lcom/xuannguyen/cmtoppo/core/ShellBroker;Lkotlin/coroutines/Continuation;)V

    .line 225
    .line 226
    .line 227
    move-object/from16 v17, v10

    .line 228
    .line 229
    new-instance v10, Lcom/xuannguyen/cmtoppo/core/RootLog$$ExternalSyntheticLambda0;

    .line 230
    .line 231
    const/16 v14, 0xd

    .line 232
    .line 233
    invoke-direct {v10, v14}, Lcom/xuannguyen/cmtoppo/core/RootLog$$ExternalSyntheticLambda0;-><init>(B)V

    .line 234
    .line 235
    .line 236
    move-object v14, v11

    .line 237
    new-instance v11, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$3;

    .line 238
    .line 239
    invoke-direct {v11, v1, v15, v7}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$3;-><init>(Lcom/xuannguyen/cmtoppo/core/ShellBroker;Lkotlin/coroutines/Continuation;B)V

    .line 240
    .line 241
    .line 242
    iput-object v15, v13, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->L$0:Ljava/lang/Integer;

    .line 243
    .line 244
    iput-object v4, v13, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->L$1:Lkotlinx/coroutines/sync/MutexImpl;

    .line 245
    .line 246
    iput v8, v13, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->I$0:I

    .line 247
    .line 248
    iput v6, v13, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->I$1:I

    .line 249
    .line 250
    iput v5, v13, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->label:I

    .line 251
    .line 252
    move-object v8, v12

    .line 253
    new-instance v12, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$2;

    .line 254
    .line 255
    invoke-direct {v12, v7, v15}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V
    :try_end_101
    .catch Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$NoPortException; {:try_start_c5 .. :try_end_101} :catch_123
    .catch Ljava/lang/Exception; {:try_start_c5 .. :try_end_101} :catch_120
    .catchall {:try_start_c5 .. :try_end_101} :catchall_11d

    .line 256
    .line 257
    .line 258
    move-object v7, v14

    .line 259
    move-object/from16 v5, v16

    .line 260
    .line 261
    move-object/from16 v6, v17

    .line 262
    .line 263
    move-object v14, v4

    .line 264
    move-object v4, v0

    .line 265
    :try_start_108
    invoke-virtual/range {v4 .. v13}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->connectWithRetry(Ljava/lang/Integer;Lcom/xuannguyen/cmtoppo/core/ShellBroker$$ExternalSyntheticLambda1;Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$3;Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$4;Lcom/xuannguyen/cmtoppo/core/RootLog$$ExternalSyntheticLambda0;Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$3;Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$2;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v0
    :try_end_10c
    .catch Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$NoPortException; {:try_start_108 .. :try_end_10c} :catch_11b
    .catch Ljava/lang/Exception; {:try_start_108 .. :try_end_10c} :catch_114
    .catchall {:try_start_108 .. :try_end_10c} :catchall_16b

    .line 269
    if-ne v0, v3, :cond_10f

    .line 270
    .line 271
    :goto_10e
    return-object v3

    .line 272
    :cond_10f
    move-object v3, v14

    .line 273
    :goto_110
    :try_start_110
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;
    :try_end_112
    .catch Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$NoPortException; {:try_start_110 .. :try_end_112} :catch_156
    .catch Ljava/lang/Exception; {:try_start_110 .. :try_end_112} :catch_3d
    .catchall {:try_start_110 .. :try_end_112} :catchall_3a

    .line 274
    .line 275
    goto/16 :goto_173

    .line 276
    .line 277
    :catch_114
    move-exception v0

    .line 278
    goto :goto_119

    .line 279
    :goto_116
    move-object v3, v14

    .line 280
    goto/16 :goto_187

    .line 281
    .line 282
    :goto_119
    move-object v3, v14

    .line 283
    goto :goto_125

    .line 284
    :catch_11b
    :goto_11b
    move-object v3, v14

    .line 285
    goto :goto_156

    .line 286
    :catchall_11d
    move-exception v0

    .line 287
    move-object v14, v4

    .line 288
    goto :goto_116

    .line 289
    :catch_120
    move-exception v0

    .line 290
    move-object v14, v4

    .line 291
    goto :goto_119

    .line 292
    :catch_123
    move-object v14, v4

    .line 293
    goto :goto_11b

    .line 294
    :goto_125
    :try_start_125
    instance-of v4, v0, Lio/github/muntashirakon/adb/AdbAuthenticationFailedException;

    .line 295
    .line 296
    if-nez v4, :cond_14c

    .line 297
    .line 298
    instance-of v4, v0, Lio/github/muntashirakon/adb/AdbPairingRequiredException;

    .line 299
    .line 300
    if-nez v4, :cond_14c

    .line 301
    .line 302
    instance-of v4, v0, Ljava/util/concurrent/CancellationException;

    .line 303
    .line 304
    if-nez v4, :cond_14b

    .line 305
    .line 306
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v4

    .line 310
    if-nez v4, :cond_143

    .line 311
    .line 312
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v4

    .line 324
    :cond_143
    const v0, 0x7f0b00b3

    .line 325
    .line 326
    .line 327
    invoke-static {v0, v4}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->failure(ILjava/lang/String;)Lcom/xuannguyen/cmtoppo/core/ShellBroker$ConnectionFailure;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    throw v0

    .line 332
    :cond_14b
    throw v0

    .line 333
    :cond_14c
    const-string v0, "authorization"

    .line 334
    .line 335
    const v2, 0x7f0b00bb

    .line 336
    .line 337
    .line 338
    invoke-static {v2, v0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->failure(ILjava/lang/String;)Lcom/xuannguyen/cmtoppo/core/ShellBroker$ConnectionFailure;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    throw v0

    .line 343
    :catch_156
    :goto_156
    const-string v0, "discovery"

    .line 344
    .line 345
    const v2, 0x7f0b00c1

    .line 346
    .line 347
    .line 348
    invoke-static {v2, v0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->failure(ILjava/lang/String;)Lcom/xuannguyen/cmtoppo/core/ShellBroker$ConnectionFailure;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    throw v0
    :try_end_160
    .catchall {:try_start_125 .. :try_end_160} :catchall_3a

    .line 353
    :cond_160
    move-object v14, v4

    .line 354
    :try_start_161
    const-string v0, "permission"

    .line 355
    .line 356
    const v2, 0x7f0b00b7

    .line 357
    .line 358
    .line 359
    invoke-static {v2, v0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->failure(ILjava/lang/String;)Lcom/xuannguyen/cmtoppo/core/ShellBroker$ConnectionFailure;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    throw v0
    :try_end_16b
    .catchall {:try_start_161 .. :try_end_16b} :catchall_16b

    .line 364
    :catchall_16b
    move-exception v0

    .line 365
    goto :goto_116

    .line 366
    :cond_16d
    move-object v3, v8

    .line 367
    :goto_16e
    :try_start_16e
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->bridge:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 368
    .line 369
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_173
    .catchall {:try_start_16e .. :try_end_173} :catchall_3a

    .line 370
    .line 371
    .line 372
    :goto_173
    :try_start_173
    invoke-virtual {v3, v15}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 373
    .line 374
    .line 375
    :cond_176
    iget-object v2, v1, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->onConnectionError:Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda8;

    .line 376
    .line 377
    new-instance v3, Lcom/xuannguyen/cmtoppo/UiText;

    .line 378
    .line 379
    const/16 v4, 0xf

    .line 380
    .line 381
    const/4 v5, 0x0

    .line 382
    invoke-direct {v3, v5, v15, v15, v4}, Lcom/xuannguyen/cmtoppo/UiText;-><init>(ILjava/util/List;Ljava/lang/String;I)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v2, v3}, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda8;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->stopDiscovery()V

    .line 389
    .line 390
    .line 391
    return-object v0

    .line 392
    :goto_187
    invoke-virtual {v3, v15}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 393
    .line 394
    .line 395
    throw v0
    :try_end_18b
    .catch Lcom/xuannguyen/cmtoppo/core/ShellBroker$ConnectionFailure; {:try_start_173 .. :try_end_18b} :catch_69

    .line 396
    :goto_18b
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->onConnectionError:Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda8;

    .line 397
    .line 398
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$ConnectionFailure;->text:Lcom/xuannguyen/cmtoppo/UiText;

    .line 399
    .line 400
    invoke-virtual {v1, v2}, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda8;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    throw v0
.end method

.method public final discover()V
    .registers 15

    .line 1
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->discoveryLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    :try_start_3
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->networkAllowed()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_ca

    .line 9
    .line 10
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->discoveries:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_13

    .line 17
    .line 18
    goto/16 :goto_ca

    .line 19
    .line 20
    :cond_13
    iget v0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->generation:I

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    add-int/2addr v0, v2

    .line 24
    iput v0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->generation:I

    .line 25
    .line 26
    iget v3, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->generation:I

    .line 27
    .line 28
    new-instance v4, Ljava/util/concurrent/atomic/AtomicReference;

    .line 29
    .line 30
    sget-object v0, Lkotlin/collections/EmptySet;->INSTANCE:Lkotlin/collections/EmptySet;

    .line 31
    .line 32
    invoke-direct {v4, v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->setup:Lkotlinx/coroutines/flow/StateFlowImpl;

    .line 36
    .line 37
    :cond_24
    invoke-virtual {v0}, Lkotlinx/coroutines/flow/StateFlowImpl;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    move-object v6, v5

    .line 42
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;

    .line 43
    .line 44
    const/4 v11, 0x0

    .line 45
    const/16 v12, 0x10

    .line 46
    .line 47
    const/4 v7, 0x0

    .line 48
    const/4 v8, 0x0

    .line 49
    const/4 v9, 0x1

    .line 50
    const/4 v10, 0x0

    .line 51
    invoke-static/range {v6 .. v12}, Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;->copy$default(Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;Ljava/lang/Integer;Ljava/lang/Integer;ZZZI)Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    invoke-virtual {v0, v5, v6}, Lkotlinx/coroutines/flow/StateFlowImpl;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    if-eqz v5, :cond_24

    .line 60
    .line 61
    const-string v0, "_adb-tls-pairing._tcp."

    .line 62
    .line 63
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 64
    .line 65
    new-instance v6, Lkotlin/Pair;

    .line 66
    .line 67
    invoke-direct {v6, v0, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    const-string v0, "_adb-tls-connect._tcp."

    .line 71
    .line 72
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 73
    .line 74
    new-instance v7, Lkotlin/Pair;

    .line 75
    .line 76
    invoke-direct {v7, v0, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    filled-new-array {v6, v7}, [Lkotlin/Pair;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    :cond_5a
    :goto_5a
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_b8

    .line 96
    .line 97
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    check-cast v0, Lkotlin/Pair;

    .line 102
    .line 103
    iget-object v6, v0, Lkotlin/Pair;->first:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v6, Ljava/lang/String;

    .line 106
    .line 107
    iget-object v0, v0, Lkotlin/Pair;->second:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v0, Ljava/lang/Boolean;

    .line 110
    .line 111
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    new-instance v7, Lcom/xuannguyen/cmtoppo/core/ShellBroker$discover$1$listener$1;

    .line 116
    .line 117
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 118
    .line 119
    .line 120
    iput-object p0, v7, Lcom/xuannguyen/cmtoppo/core/ShellBroker$discover$1$listener$1;->this$0:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 121
    .line 122
    iput v3, v7, Lcom/xuannguyen/cmtoppo/core/ShellBroker$discover$1$listener$1;->$epoch:I

    .line 123
    .line 124
    iput-boolean v0, v7, Lcom/xuannguyen/cmtoppo/core/ShellBroker$discover$1$listener$1;->$pairing:Z

    .line 125
    .line 126
    iput-object v4, v7, Lcom/xuannguyen/cmtoppo/core/ShellBroker$discover$1$listener$1;->$cachedAddresses:Ljava/util/concurrent/atomic/AtomicReference;

    .line 127
    .line 128
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 129
    .line 130
    .line 131
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->discoveries:Ljava/util/ArrayList;

    .line 132
    .line 133
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_87
    .catchall {:try_start_3 .. :try_end_87} :catchall_b5

    .line 134
    .line 135
    .line 136
    :try_start_87
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->nsd:Landroid/net/nsd/NsdManager;

    .line 137
    .line 138
    invoke-virtual {v0, v6, v2, v7}, Landroid/net/nsd/NsdManager;->discoverServices(Ljava/lang/String;ILandroid/net/nsd/NsdManager$DiscoveryListener;)V

    .line 139
    .line 140
    .line 141
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_8e
    .catchall {:try_start_87 .. :try_end_8e} :catchall_8f

    .line 142
    .line 143
    goto :goto_94

    .line 144
    :catchall_8f
    move-exception v0

    .line 145
    :try_start_90
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    :goto_94
    invoke-static {v0}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    if-eqz v0, :cond_5a

    .line 154
    .line 155
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->setup:Lkotlinx/coroutines/flow/StateFlowImpl;

    .line 156
    .line 157
    :cond_9c
    invoke-virtual {v0}, Lkotlinx/coroutines/flow/StateFlowImpl;->getValue()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v6

    .line 161
    move-object v7, v6

    .line 162
    check-cast v7, Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;

    .line 163
    .line 164
    const/4 v12, 0x0

    .line 165
    const/16 v13, 0x17

    .line 166
    .line 167
    const/4 v8, 0x0

    .line 168
    const/4 v9, 0x0

    .line 169
    const/4 v10, 0x0

    .line 170
    const/4 v11, 0x1

    .line 171
    invoke-static/range {v7 .. v13}, Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;->copy$default(Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;Ljava/lang/Integer;Ljava/lang/Integer;ZZZI)Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;

    .line 172
    .line 173
    .line 174
    move-result-object v7

    .line 175
    invoke-virtual {v0, v6, v7}, Lkotlinx/coroutines/flow/StateFlowImpl;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v6

    .line 179
    if-eqz v6, :cond_9c

    .line 180
    .line 181
    goto :goto_5a

    .line 182
    :catchall_b5
    move-exception v0

    .line 183
    move-object p0, v0

    .line 184
    goto :goto_cc

    .line 185
    :cond_b8
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->scope:Lkotlinx/coroutines/internal/ContextScope;

    .line 186
    .line 187
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$discover$1$4;

    .line 188
    .line 189
    const/4 v3, 0x0

    .line 190
    const/4 v4, 0x0

    .line 191
    invoke-direct {v2, p0, v4, v3}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$discover$1$4;-><init>(Lcom/xuannguyen/cmtoppo/core/ShellBroker;Lkotlin/coroutines/Continuation;B)V

    .line 192
    .line 193
    .line 194
    const/4 v3, 0x3

    .line 195
    invoke-static {v0, v4, v2, v3}, Lkotlinx/coroutines/DelayKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;I)Lkotlinx/coroutines/StandaloneCoroutine;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->discoveryTimer:Lkotlinx/coroutines/StandaloneCoroutine;
    :try_end_c8
    .catchall {:try_start_90 .. :try_end_c8} :catchall_b5

    .line 200
    .line 201
    monitor-exit v1

    .line 202
    return-void

    .line 203
    :cond_ca
    :goto_ca
    monitor-exit v1

    .line 204
    return-void

    .line 205
    :goto_cc
    monitor-exit v1

    .line 206
    throw p0
.end method

.method public final getCredentials()Lcom/xuannguyen/cmtoppo/core/ShellConnection;
    .registers 1

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->credentials$delegate:Lkotlin/SynchronizedLazyImpl;

    .line 2
    .line 3
    invoke-virtual {p0}, Lkotlin/SynchronizedLazyImpl;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/ShellConnection;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getReady()Z
    .registers 3

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->bridge:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_13

    .line 5
    .line 6
    invoke-interface {p0}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_13

    .line 11
    .line 12
    invoke-interface {p0}, Landroid/os/IBinder;->pingBinder()Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    const/4 v1, 0x1

    .line 17
    if-ne p0, v1, :cond_13

    .line 18
    .line 19
    return v1

    .line 20
    :cond_13
    return v0
.end method

.method public final io(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/jvm/internal/SuspendLambda;)Ljava/lang/Object;
    .registers 5

    .line 1
    new-instance p0, Lkotlinx/coroutines/CancellableContinuationImpl;

    .line 2
    .line 3
    invoke-static {p2}, Lkotlin/UnsignedKt;->intercepted(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-direct {p0, v0, p2}, Lkotlinx/coroutines/CancellableContinuationImpl;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lkotlinx/coroutines/CancellableContinuationImpl;->initCancellability()V

    .line 12
    .line 13
    .line 14
    new-instance p2, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 15
    .line 16
    invoke-direct {p2}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    new-instance v0, Landroidx/core/provider/RequestExecutor$ReplyRunnable;

    .line 20
    .line 21
    invoke-direct {v0}, Landroidx/core/provider/RequestExecutor$ReplyRunnable;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, v0, Landroidx/core/provider/RequestExecutor$ReplyRunnable;->mCallable:Ljava/lang/Object;

    .line 25
    .line 26
    iput-object p0, v0, Landroidx/core/provider/RequestExecutor$ReplyRunnable;->mConsumer:Ljava/lang/Object;

    .line 27
    .line 28
    iput-object p2, v0, Landroidx/core/provider/RequestExecutor$ReplyRunnable;->mHandler:Ljava/lang/Object;

    .line 29
    .line 30
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 31
    .line 32
    .line 33
    sget-object p1, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->workers:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Ljava/util/concurrent/AbstractExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance v0, Landroidx/compose/runtime/Latch$await$2$2;

    .line 40
    .line 41
    const/4 v1, 0x5

    .line 42
    invoke-direct {v0, v1}, Landroidx/compose/runtime/Latch$await$2$2;-><init>(B)V

    .line 43
    .line 44
    .line 45
    iput-object p1, v0, Landroidx/compose/runtime/Latch$await$2$2;->this$0:Ljava/lang/Object;

    .line 46
    .line 47
    iput-object p2, v0, Landroidx/compose/runtime/Latch$await$2$2;->$co:Ljava/lang/Object;

    .line 48
    .line 49
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, v0}, Lkotlinx/coroutines/CancellableContinuationImpl;->invokeOnCancellation(Lkotlin/jvm/functions/Function1;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Lkotlinx/coroutines/CancellableContinuationImpl;->getResult()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 60
    .line 61
    return-object p0
.end method

.method public final networkAllowed()Z
    .registers 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x25

    .line 4
    .line 5
    if-lt v0, v1, :cond_13

    .line 6
    .line 7
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->context:Landroid/content/Context;

    .line 8
    .line 9
    const-string v0, "android.permission.ACCESS_LOCAL_NETWORK"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_11

    .line 16
    .line 17
    goto :goto_13

    .line 18
    :cond_11
    const/4 p0, 0x0

    .line 19
    return p0

    .line 20
    :cond_13
    :goto_13
    const/4 p0, 0x1

    .line 21
    return p0
.end method

.method public final pair(ILjava/lang/String;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p3

    .line 4
    .line 5
    const-string v6, "pairing timeout; stage="

    .line 6
    .line 7
    const-string v7, "pairing stage="

    .line 8
    .line 9
    instance-of v2, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;

    .line 10
    .line 11
    if-eqz v2, :cond_1c

    .line 12
    .line 13
    move-object v2, v0

    .line 14
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;

    .line 15
    .line 16
    iget v3, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->label:I

    .line 17
    .line 18
    const/high16 v4, -0x80000000

    .line 19
    .line 20
    and-int v5, v3, v4

    .line 21
    .line 22
    if-eqz v5, :cond_1c

    .line 23
    .line 24
    sub-int/2addr v3, v4

    .line 25
    iput v3, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->label:I

    .line 26
    .line 27
    :goto_1a
    move-object v8, v2

    .line 28
    goto :goto_22

    .line 29
    :cond_1c
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;

    .line 30
    .line 31
    invoke-direct {v2, v1, v0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;-><init>(Lcom/xuannguyen/cmtoppo/core/ShellBroker;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 32
    .line 33
    .line 34
    goto :goto_1a

    .line 35
    :goto_22
    iget-object v0, v8, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->result:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v9, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 38
    .line 39
    iget v2, v8, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->label:I

    .line 40
    .line 41
    const-string v11, "; port="

    .line 42
    .line 43
    const-string v12, "setup"

    .line 44
    .line 45
    const/4 v13, 0x2

    .line 46
    const/4 v3, 0x0

    .line 47
    const/4 v4, 0x1

    .line 48
    const/4 v14, 0x0

    .line 49
    if-eqz v2, :cond_65

    .line 50
    .line 51
    if-eq v2, v4, :cond_55

    .line 52
    .line 53
    if-ne v2, v13, :cond_4f

    .line 54
    .line 55
    iget v2, v8, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->I$0:I

    .line 56
    .line 57
    iget-object v3, v8, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 58
    .line 59
    iget-object v4, v8, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->L$1:Lkotlinx/coroutines/sync/MutexImpl;

    .line 60
    .line 61
    :try_start_3c
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_3f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3c .. :try_end_3f} :catch_4a
    .catch Ljava/lang/Exception; {:try_start_3c .. :try_end_3f} :catch_45
    .catchall {:try_start_3c .. :try_end_3f} :catchall_41

    .line 62
    .line 63
    .line 64
    goto/16 :goto_d4

    .line 65
    .line 66
    :catchall_41
    move-exception v0

    .line 67
    move-object v3, v14

    .line 68
    goto/16 :goto_18a

    .line 69
    .line 70
    :catch_45
    move-exception v0

    .line 71
    move-object v5, v4

    .line 72
    move-object v4, v3

    .line 73
    goto/16 :goto_109

    .line 74
    .line 75
    :catch_4a
    move-exception v0

    .line 76
    move-object v5, v4

    .line 77
    move-object v4, v3

    .line 78
    goto/16 :goto_152

    .line 79
    .line 80
    :cond_4f
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 81
    .line 82
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    return-object v14

    .line 86
    :cond_55
    iget v2, v8, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->I$1:I

    .line 87
    .line 88
    iget v5, v8, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->I$0:I

    .line 89
    .line 90
    iget-object v15, v8, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->L$1:Lkotlinx/coroutines/sync/MutexImpl;

    .line 91
    .line 92
    iget-object v10, v8, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->L$0:Ljava/lang/String;

    .line 93
    .line 94
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    move v0, v3

    .line 98
    move-object v3, v10

    .line 99
    move v10, v2

    .line 100
    :goto_63
    move v2, v5

    .line 101
    goto :goto_84

    .line 102
    :cond_65
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->lock:Lkotlinx/coroutines/sync/MutexImpl;

    .line 106
    .line 107
    move-object/from16 v2, p2

    .line 108
    .line 109
    iput-object v2, v8, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->L$0:Ljava/lang/String;

    .line 110
    .line 111
    iput-object v0, v8, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->L$1:Lkotlinx/coroutines/sync/MutexImpl;

    .line 112
    .line 113
    move/from16 v5, p1

    .line 114
    .line 115
    iput v5, v8, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->I$0:I

    .line 116
    .line 117
    iput v3, v8, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->I$1:I

    .line 118
    .line 119
    iput v4, v8, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->label:I

    .line 120
    .line 121
    invoke-virtual {v0, v8}, Lkotlinx/coroutines/sync/MutexImpl;->lock(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v10

    .line 125
    if-ne v10, v9, :cond_7f

    .line 126
    .line 127
    goto :goto_d2

    .line 128
    :cond_7f
    move-object v15, v0

    .line 129
    move v0, v3

    .line 130
    move v10, v0

    .line 131
    move-object v3, v2

    .line 132
    goto :goto_63

    .line 133
    :goto_84
    if-gt v4, v2, :cond_a9

    .line 134
    .line 135
    const/high16 v4, 0x10000

    .line 136
    .line 137
    if-ge v2, v4, :cond_a9

    .line 138
    .line 139
    :try_start_8a
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 143
    .line 144
    .line 145
    move-result v4

    .line 146
    const/4 v5, 0x6

    .line 147
    if-ne v4, v5, :cond_a9

    .line 148
    .line 149
    :goto_94
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 150
    .line 151
    .line 152
    move-result v4

    .line 153
    if-ge v0, v4, :cond_ac

    .line 154
    .line 155
    invoke-virtual {v3, v0}, Ljava/lang/String;->charAt(I)C

    .line 156
    .line 157
    .line 158
    move-result v4

    .line 159
    const/16 v5, 0x30

    .line 160
    .line 161
    if-gt v5, v4, :cond_a9

    .line 162
    .line 163
    const/16 v5, 0x3a

    .line 164
    .line 165
    if-ge v4, v5, :cond_a9

    .line 166
    .line 167
    add-int/lit8 v0, v0, 0x1

    .line 168
    .line 169
    goto :goto_94

    .line 170
    :cond_a9
    move-object v5, v15

    .line 171
    goto/16 :goto_182

    .line 172
    .line 173
    :cond_ac
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->networkAllowed()Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    if-eqz v0, :cond_179

    .line 178
    .line 179
    new-instance v4, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 180
    .line 181
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V
    :try_end_b7
    .catchall {:try_start_8a .. :try_end_b7} :catchall_100

    .line 182
    .line 183
    .line 184
    :try_start_b7
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$2$2;

    .line 185
    .line 186
    const/4 v5, 0x0

    .line 187
    invoke-direct/range {v0 .. v5}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$2$2;-><init>(Lcom/xuannguyen/cmtoppo/core/ShellBroker;ILjava/lang/String;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;)V

    .line 188
    .line 189
    .line 190
    iput-object v14, v8, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->L$0:Ljava/lang/String;

    .line 191
    .line 192
    iput-object v15, v8, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->L$1:Lkotlinx/coroutines/sync/MutexImpl;

    .line 193
    .line 194
    iput-object v4, v8, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 195
    .line 196
    iput v2, v8, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->I$0:I

    .line 197
    .line 198
    iput v10, v8, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->I$1:I

    .line 199
    .line 200
    iput v13, v8, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->label:I
    :try_end_c9
    .catch Ljava/util/concurrent/CancellationException; {:try_start_b7 .. :try_end_c9} :catch_106
    .catch Ljava/lang/Exception; {:try_start_b7 .. :try_end_c9} :catch_103
    .catchall {:try_start_b7 .. :try_end_c9} :catchall_100

    .line 201
    .line 202
    move-object v5, v15

    .line 203
    const-wide/16 v14, 0x7530

    .line 204
    .line 205
    :try_start_cc
    invoke-static {v14, v15, v0, v8}, Lkotlinx/coroutines/DelayKt;->withTimeout(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v0
    :try_end_d0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_cc .. :try_end_d0} :catch_fe
    .catch Ljava/lang/Exception; {:try_start_cc .. :try_end_d0} :catch_fc
    .catchall {:try_start_cc .. :try_end_d0} :catchall_f9

    .line 209
    if-ne v0, v9, :cond_d3

    .line 210
    .line 211
    :goto_d2
    return-object v9

    .line 212
    :cond_d3
    move-object v4, v5

    .line 213
    :goto_d4
    :try_start_d4
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->setup:Lkotlinx/coroutines/flow/StateFlowImpl;

    .line 214
    .line 215
    :cond_d6
    invoke-virtual {v0}, Lkotlinx/coroutines/flow/StateFlowImpl;->getValue()Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    move-object v5, v1

    .line 220
    check-cast v5, Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;

    .line 221
    .line 222
    const/4 v10, 0x1

    .line 223
    const/16 v11, 0xf

    .line 224
    .line 225
    const/4 v6, 0x0

    .line 226
    const/4 v7, 0x0

    .line 227
    const/4 v8, 0x0

    .line 228
    const/4 v9, 0x0

    .line 229
    invoke-static/range {v5 .. v11}, Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;->copy$default(Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;Ljava/lang/Integer;Ljava/lang/Integer;ZZZI)Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;

    .line 230
    .line 231
    .line 232
    move-result-object v2

    .line 233
    invoke-virtual {v0, v1, v2}, Lkotlinx/coroutines/flow/StateFlowImpl;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result v1

    .line 237
    if-eqz v1, :cond_d6

    .line 238
    .line 239
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_f0
    .catchall {:try_start_d4 .. :try_end_f0} :catchall_f5

    .line 240
    .line 241
    const/4 v3, 0x0

    .line 242
    invoke-virtual {v4, v3}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    return-object v0

    .line 246
    :catchall_f5
    move-exception v0

    .line 247
    :goto_f6
    const/4 v3, 0x0

    .line 248
    goto/16 :goto_18a

    .line 249
    .line 250
    :catchall_f9
    move-exception v0

    .line 251
    :goto_fa
    move-object v4, v5

    .line 252
    goto :goto_f6

    .line 253
    :catch_fc
    move-exception v0

    .line 254
    goto :goto_109

    .line 255
    :catch_fe
    move-exception v0

    .line 256
    goto :goto_152

    .line 257
    :catchall_100
    move-exception v0

    .line 258
    move-object v5, v15

    .line 259
    goto :goto_fa

    .line 260
    :catch_103
    move-exception v0

    .line 261
    move-object v5, v15

    .line 262
    goto :goto_109

    .line 263
    :catch_106
    move-exception v0

    .line 264
    move-object v5, v15

    .line 265
    goto :goto_152

    .line 266
    :goto_109
    :try_start_109
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/RootLog$$ExternalSyntheticLambda0;

    .line 267
    .line 268
    const/16 v6, 0xe

    .line 269
    .line 270
    invoke-direct {v1, v6}, Lcom/xuannguyen/cmtoppo/core/RootLog$$ExternalSyntheticLambda0;-><init>(B)V

    .line 271
    .line 272
    .line 273
    invoke-static {v0, v1}, Lkotlin/sequences/SequencesKt;->generateSequence(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    const/4 v1, 0x4

    .line 278
    invoke-static {v0, v1}, Lkotlin/sequences/SequencesKt;->take(Lkotlin/sequences/Sequence;I)Lkotlin/sequences/Sequence;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    const-string v1, "/"

    .line 283
    .line 284
    new-instance v6, Lcom/xuannguyen/cmtoppo/core/RootLog$$ExternalSyntheticLambda0;

    .line 285
    .line 286
    const/16 v8, 0xf

    .line 287
    .line 288
    invoke-direct {v6, v8}, Lcom/xuannguyen/cmtoppo/core/RootLog$$ExternalSyntheticLambda0;-><init>(B)V

    .line 289
    .line 290
    .line 291
    const/16 v8, 0x1e

    .line 292
    .line 293
    invoke-static {v0, v1, v6, v8}, Lkotlin/sequences/SequencesKt;->joinToString$default(Lkotlin/sequences/Sequence;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    iget-object v1, v4, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 298
    .line 299
    check-cast v1, Lio/github/muntashirakon/adb/PairingConnectionCtx;

    .line 300
    .line 301
    if-eqz v1, :cond_130

    .line 302
    .line 303
    iget-object v12, v1, Lio/github/muntashirakon/adb/PairingConnectionCtx;->mStage:Ljava/lang/String;

    .line 304
    .line 305
    :cond_130
    new-instance v1, Ljava/lang/StringBuilder;

    .line 306
    .line 307
    invoke-direct {v1, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    const-string v2, "; "

    .line 320
    .line 321
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 322
    .line 323
    .line 324
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 325
    .line 326
    .line 327
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    const v1, 0x7f0b00bd

    .line 332
    .line 333
    .line 334
    invoke-static {v1, v0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->failure(ILjava/lang/String;)Lcom/xuannguyen/cmtoppo/core/ShellBroker$ConnectionFailure;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    throw v0

    .line 339
    :goto_152
    instance-of v1, v0, Lkotlinx/coroutines/TimeoutCancellationException;

    .line 340
    .line 341
    if-eqz v1, :cond_178

    .line 342
    .line 343
    iget-object v0, v4, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 344
    .line 345
    check-cast v0, Lio/github/muntashirakon/adb/PairingConnectionCtx;

    .line 346
    .line 347
    if-eqz v0, :cond_15e

    .line 348
    .line 349
    iget-object v12, v0, Lio/github/muntashirakon/adb/PairingConnectionCtx;->mStage:Ljava/lang/String;

    .line 350
    .line 351
    :cond_15e
    new-instance v0, Ljava/lang/StringBuilder;

    .line 352
    .line 353
    invoke-direct {v0, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 357
    .line 358
    .line 359
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 360
    .line 361
    .line 362
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 363
    .line 364
    .line 365
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    const v1, 0x7f0b00bd

    .line 370
    .line 371
    .line 372
    invoke-static {v1, v0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->failure(ILjava/lang/String;)Lcom/xuannguyen/cmtoppo/core/ShellBroker$ConnectionFailure;

    .line 373
    .line 374
    .line 375
    move-result-object v0

    .line 376
    throw v0

    .line 377
    :cond_178
    throw v0

    .line 378
    :cond_179
    move-object v5, v15

    .line 379
    const-string v0, "Local network permission required"

    .line 380
    .line 381
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 382
    .line 383
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    throw v1

    .line 387
    :goto_182
    const-string v0, "Failed requirement."

    .line 388
    .line 389
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 390
    .line 391
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 392
    .line 393
    .line 394
    throw v1
    :try_end_18a
    .catchall {:try_start_109 .. :try_end_18a} :catchall_f9

    .line 395
    :goto_18a
    invoke-virtual {v4, v3}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 396
    .line 397
    .line 398
    throw v0
.end method

.method public final restore(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    instance-of v2, v1, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;

    .line 6
    .line 7
    if-eqz v2, :cond_17

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;

    .line 11
    .line 12
    iget v3, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->label:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_17

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->label:I

    .line 22
    .line 23
    goto :goto_1c

    .line 24
    :cond_17
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;-><init>(Lcom/xuannguyen/cmtoppo/core/ShellBroker;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 27
    .line 28
    .line 29
    :goto_1c
    iget-object v1, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->result:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 32
    .line 33
    iget v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->label:I

    .line 34
    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x3

    .line 37
    const/4 v7, 0x2

    .line 38
    const/4 v8, 0x1

    .line 39
    const/4 v9, 0x0

    .line 40
    if-eqz v4, :cond_56

    .line 41
    .line 42
    if-eq v4, v8, :cond_4d

    .line 43
    .line 44
    if-eq v4, v7, :cond_3f

    .line 45
    .line 46
    if-ne v4, v6, :cond_39

    .line 47
    .line 48
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->L$0:Lkotlinx/coroutines/sync/MutexImpl;

    .line 49
    .line 50
    :try_start_31
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_34
    .catchall {:try_start_31 .. :try_end_34} :catchall_36

    .line 51
    .line 52
    .line 53
    goto/16 :goto_c5

    .line 54
    .line 55
    :catchall_36
    move-exception v0

    .line 56
    goto/16 :goto_d7

    .line 57
    .line 58
    :cond_39
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    .line 60
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    return-object v9

    .line 64
    :cond_3f
    iget v5, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->I$1:I

    .line 65
    .line 66
    iget v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->I$0:I

    .line 67
    .line 68
    iget-object v7, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->L$0:Lkotlinx/coroutines/sync/MutexImpl;

    .line 69
    .line 70
    :try_start_45
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_48
    .catchall {:try_start_45 .. :try_end_48} :catchall_49

    .line 71
    .line 72
    .line 73
    goto :goto_86

    .line 74
    :catchall_49
    move-exception v0

    .line 75
    move-object v2, v7

    .line 76
    goto/16 :goto_d7

    .line 77
    .line 78
    :cond_4d
    iget v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->I$0:I

    .line 79
    .line 80
    iget-object v10, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->L$0:Lkotlinx/coroutines/sync/MutexImpl;

    .line 81
    .line 82
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    move-object v1, v10

    .line 86
    goto :goto_69

    .line 87
    :cond_56
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->lock:Lkotlinx/coroutines/sync/MutexImpl;

    .line 91
    .line 92
    iput-object v1, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->L$0:Lkotlinx/coroutines/sync/MutexImpl;

    .line 93
    .line 94
    iput v5, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->I$0:I

    .line 95
    .line 96
    iput v8, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->label:I

    .line 97
    .line 98
    invoke-virtual {v1, v2}, Lkotlinx/coroutines/sync/MutexImpl;->lock(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    if-ne v4, v3, :cond_68

    .line 103
    .line 104
    goto :goto_c3

    .line 105
    :cond_68
    move v4, v5

    .line 106
    :goto_69
    :try_start_69
    sget-object v10, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 107
    .line 108
    sget-object v10, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 109
    .line 110
    new-instance v11, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$6$1;

    .line 111
    .line 112
    invoke-direct {v11, v0, v9, v8}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$6$1;-><init>(Lcom/xuannguyen/cmtoppo/core/ShellBroker;Lkotlin/coroutines/Continuation;B)V

    .line 113
    .line 114
    .line 115
    iput-object v1, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->L$0:Lkotlinx/coroutines/sync/MutexImpl;

    .line 116
    .line 117
    iput v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->I$0:I

    .line 118
    .line 119
    iput v5, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->I$1:I

    .line 120
    .line 121
    iput v7, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->label:I

    .line 122
    .line 123
    invoke-static {v10, v11, v2}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v7
    :try_end_7e
    .catchall {:try_start_69 .. :try_end_7e} :catchall_d5

    .line 127
    if-ne v7, v3, :cond_81

    .line 128
    .line 129
    goto :goto_c3

    .line 130
    :cond_81
    move-object/from16 v18, v7

    .line 131
    .line 132
    move-object v7, v1

    .line 133
    move-object/from16 v1, v18

    .line 134
    .line 135
    :goto_86
    :try_start_86
    check-cast v1, Ljava/lang/Boolean;

    .line 136
    .line 137
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 138
    .line 139
    .line 140
    move-result v15

    .line 141
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->setup:Lkotlinx/coroutines/flow/StateFlowImpl;

    .line 142
    .line 143
    :goto_8e
    invoke-virtual {v1}, Lkotlinx/coroutines/flow/StateFlowImpl;->getValue()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v10

    .line 147
    move-object v11, v10

    .line 148
    move-object v10, v11

    .line 149
    check-cast v10, Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;

    .line 150
    .line 151
    const/4 v14, 0x0

    .line 152
    const/16 v16, 0xf

    .line 153
    .line 154
    move-object v12, v11

    .line 155
    const/4 v11, 0x0

    .line 156
    move-object v13, v12

    .line 157
    const/4 v12, 0x0

    .line 158
    move-object/from16 v17, v13

    .line 159
    .line 160
    const/4 v13, 0x0

    .line 161
    move-object/from16 v8, v17

    .line 162
    .line 163
    invoke-static/range {v10 .. v16}, Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;->copy$default(Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;Ljava/lang/Integer;Ljava/lang/Integer;ZZZI)Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;

    .line 164
    .line 165
    .line 166
    move-result-object v10

    .line 167
    invoke-virtual {v1, v8, v10}, Lkotlinx/coroutines/flow/StateFlowImpl;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v8

    .line 171
    if-eqz v8, :cond_d3

    .line 172
    .line 173
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->getReady()Z

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    if-eqz v1, :cond_b5

    .line 178
    .line 179
    move-object v2, v7

    .line 180
    const/4 v8, 0x1

    .line 181
    goto :goto_cb

    .line 182
    :cond_b5
    iput-object v7, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->L$0:Lkotlinx/coroutines/sync/MutexImpl;

    .line 183
    .line 184
    iput v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->I$0:I

    .line 185
    .line 186
    iput v5, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->I$1:I

    .line 187
    .line 188
    iput v6, v2, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->label:I

    .line 189
    .line 190
    invoke-virtual {v0, v2}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->attach(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v1
    :try_end_c1
    .catchall {:try_start_86 .. :try_end_c1} :catchall_49

    .line 194
    if-ne v1, v3, :cond_c4

    .line 195
    .line 196
    :goto_c3
    return-object v3

    .line 197
    :cond_c4
    move-object v2, v7

    .line 198
    :goto_c5
    :try_start_c5
    check-cast v1, Ljava/lang/Boolean;

    .line 199
    .line 200
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 201
    .line 202
    .line 203
    move-result v8

    .line 204
    :goto_cb
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 205
    .line 206
    .line 207
    move-result-object v0
    :try_end_cf
    .catchall {:try_start_c5 .. :try_end_cf} :catchall_36

    .line 208
    invoke-virtual {v2, v9}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    return-object v0

    .line 212
    :cond_d3
    const/4 v8, 0x1

    .line 213
    goto :goto_8e

    .line 214
    :catchall_d5
    move-exception v0

    .line 215
    move-object v2, v1

    .line 216
    :goto_d7
    invoke-virtual {v2, v9}, Lkotlinx/coroutines/sync/MutexImpl;->unlock(Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    throw v0
.end method

.method public final stopDiscovery()V
    .registers 10

    .line 1
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->discoveryLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    :try_start_3
    iget v0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->generation:I

    .line 5
    .line 6
    add-int/lit8 v0, v0, 0x1

    .line 7
    .line 8
    iput v0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->generation:I

    .line 9
    .line 10
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->discoveryTimer:Lkotlinx/coroutines/StandaloneCoroutine;

    .line 11
    .line 12
    if-eqz v0, :cond_15

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {v0, v2}, Lkotlinx/coroutines/JobSupport;->cancel(Ljava/util/concurrent/CancellationException;)V

    .line 16
    .line 17
    .line 18
    goto :goto_15

    .line 19
    :catchall_12
    move-exception v0

    .line 20
    move-object p0, v0

    .line 21
    goto :goto_79

    .line 22
    :cond_15
    :goto_15
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->discoveries:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    const/4 v0, 0x0

    .line 29
    :goto_1c
    if-ge v0, v3, :cond_32

    .line 30
    .line 31
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    add-int/lit8 v5, v0, 0x1

    .line 36
    .line 37
    check-cast v4, Landroid/net/nsd/NsdManager$DiscoveryListener;
    :try_end_26
    .catchall {:try_start_3 .. :try_end_26} :catchall_12

    .line 38
    .line 39
    :try_start_26
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->nsd:Landroid/net/nsd/NsdManager;

    .line 40
    .line 41
    invoke-virtual {v0, v4}, Landroid/net/nsd/NsdManager;->stopServiceDiscovery(Landroid/net/nsd/NsdManager$DiscoveryListener;)V
    :try_end_2b
    .catchall {:try_start_26 .. :try_end_2b} :catchall_2c

    .line 42
    .line 43
    .line 44
    goto :goto_30

    .line 45
    :catchall_2c
    move-exception v0

    .line 46
    :try_start_2d
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 47
    .line 48
    .line 49
    :goto_30
    move v0, v5

    .line 50
    goto :goto_1c

    .line 51
    :cond_32
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->discoveries:Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->resolutions:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 57
    .line 58
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->toList(Ljava/lang/Iterable;)Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->resolutions:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 63
    .line 64
    invoke-virtual {v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->clear()V

    .line 65
    .line 66
    .line 67
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    :goto_46
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_5d

    .line 76
    .line 77
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Landroid/net/nsd/NsdManager$ServiceInfoCallback;
    :try_end_52
    .catchall {:try_start_2d .. :try_end_52} :catchall_12

    .line 82
    .line 83
    :try_start_52
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->nsd:Landroid/net/nsd/NsdManager;

    .line 84
    .line 85
    invoke-virtual {v3, v0}, Landroid/net/nsd/NsdManager;->unregisterServiceInfoCallback(Landroid/net/nsd/NsdManager$ServiceInfoCallback;)V
    :try_end_57
    .catchall {:try_start_52 .. :try_end_57} :catchall_58

    .line 86
    .line 87
    .line 88
    goto :goto_46

    .line 89
    :catchall_58
    move-exception v0

    .line 90
    :try_start_59
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 91
    .line 92
    .line 93
    goto :goto_46

    .line 94
    :cond_5d
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->setup:Lkotlinx/coroutines/flow/StateFlowImpl;

    .line 95
    .line 96
    :cond_5f
    invoke-virtual {p0}, Lkotlinx/coroutines/flow/StateFlowImpl;->getValue()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    move-object v2, v0

    .line 101
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;

    .line 102
    .line 103
    const/4 v7, 0x0

    .line 104
    const/16 v8, 0x1b

    .line 105
    .line 106
    const/4 v3, 0x0

    .line 107
    const/4 v4, 0x0

    .line 108
    const/4 v5, 0x0

    .line 109
    const/4 v6, 0x0

    .line 110
    invoke-static/range {v2 .. v8}, Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;->copy$default(Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;Ljava/lang/Integer;Ljava/lang/Integer;ZZZI)Lcom/xuannguyen/cmtoppo/core/ConnectionSetup;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    invoke-virtual {p0, v0, v2}, Lkotlinx/coroutines/flow/StateFlowImpl;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v0
    :try_end_75
    .catchall {:try_start_59 .. :try_end_75} :catchall_12

    .line 118
    if-eqz v0, :cond_5f

    .line 119
    .line 120
    monitor-exit v1

    .line 121
    return-void

    .line 122
    :goto_79
    monitor-exit v1

    .line 123
    throw p0
.end method

###### Class com.xuannguyen.cmtoppo.core.ShellBroker.ConnectionFailure (com.xuannguyen.cmtoppo.core.ShellBroker$ConnectionFailure)
.class public final Lcom/xuannguyen/cmtoppo/core/ShellBroker$ConnectionFailure;
.super Ljava/lang/IllegalStateException;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public text:Lcom/xuannguyen/cmtoppo/UiText;

###### Class com.xuannguyen.cmtoppo.core.ShellBroker.AnonymousClass1 (com.xuannguyen.cmtoppo.core.ShellBroker$attach$1)
.class public final Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public L$0:Ljava/lang/String;

.field public L$1:Lkotlinx/coroutines/CompletableDeferredImpl;

.field public L$3:Landroid/os/IBinder;

.field public L$4:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

.field public label:I

.field public synthetic result:Ljava/lang/Object;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/ShellBroker;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/ShellBroker;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->this$0:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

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
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->label:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$attach$1;->this$0:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->attach(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.core.ShellBroker.C00971 (com.xuannguyen.cmtoppo.core.ShellBroker$collectDiagnostics$1)
.class public final Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public I$0:I

.field public L$0:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

.field public L$1:Ljava/lang/String;

.field public L$2:Lkotlinx/coroutines/sync/MutexImpl;

.field public label:I

.field public synthetic result:Ljava/lang/Object;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/ShellBroker;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/ShellBroker;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->this$0:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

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
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->label:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$collectDiagnostics$1;->this$0:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, v0, p0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->collectDiagnostics(Lcom/xuannguyen/cmtoppo/core/RuntimePackage;Ljava/lang/String;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.core.ShellBroker.C00981 (com.xuannguyen.cmtoppo.core.ShellBroker$connect$1)
.class public final Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public I$0:I

.field public I$1:I

.field public L$0:Ljava/lang/Integer;

.field public L$1:Lkotlinx/coroutines/sync/MutexImpl;

.field public label:I

.field public synthetic result:Ljava/lang/Object;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/ShellBroker;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/ShellBroker;Lkotlin/coroutines/Continuation;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->this$0:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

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
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->label:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$1;->this$0:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->connect(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.core.ShellBroker.C00991 (com.xuannguyen.cmtoppo.core.ShellBroker$pair$1)
.class public final Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public I$0:I

.field public I$1:I

.field public L$0:Ljava/lang/String;

.field public L$1:Lkotlinx/coroutines/sync/MutexImpl;

.field public L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public label:I

.field public synthetic result:Ljava/lang/Object;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/ShellBroker;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/ShellBroker;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->this$0:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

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
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->label:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    const/4 v0, 0x0

    .line 12
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$pair$1;->this$0:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 13
    .line 14
    invoke-virtual {v1, p1, v0, p0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->pair(ILjava/lang/String;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.core.ShellBroker.C01001 (com.xuannguyen.cmtoppo.core.ShellBroker$restore$1)
.class public final Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public I$0:I

.field public I$1:I

.field public L$0:Lkotlinx/coroutines/sync/MutexImpl;

.field public label:I

.field public synthetic result:Ljava/lang/Object;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/ShellBroker;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/ShellBroker;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->this$0:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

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
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->label:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/ShellBroker$restore$1;->this$0:Lcom/xuannguyen/cmtoppo/core/ShellBroker;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Lcom/xuannguyen/cmtoppo/core/ShellBroker;->restore(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
