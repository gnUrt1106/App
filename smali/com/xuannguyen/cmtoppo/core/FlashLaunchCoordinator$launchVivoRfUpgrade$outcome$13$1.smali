###### Class com.xuannguyen.cmtoppo.core.FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1 (com.xuannguyen.cmtoppo.core.FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1)
.class public final Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public final synthetic $baselineEv:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

.field public final synthetic $bridge:Lokhttp3/Dispatcher;

.field public final synthetic $info:Lcom/xuannguyen/cmtoppo/DeviceInfo;

.field public final synthetic $j:Ljava/io/File;

.field public final synthetic $localDiagFile:Ljava/io/File;

.field public final synthetic $profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

.field public final synthetic $rfSpec:Lcom/xuannguyen/cmtoppo/core/VivoRfLaunchSpec;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;


# direct methods
.method public constructor <init>(Lokhttp3/Dispatcher;Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;Lcom/xuannguyen/cmtoppo/core/VivoRfLaunchSpec;Ljava/io/File;Ljava/io/File;Lcom/xuannguyen/cmtoppo/DeviceInfo;Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;Lcom/xuannguyen/cmtoppo/core/RomProfile;)V
    .registers 9

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->$bridge:Lokhttp3/Dispatcher;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->this$0:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->$rfSpec:Lcom/xuannguyen/cmtoppo/core/VivoRfLaunchSpec;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->$j:Ljava/io/File;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->$localDiagFile:Ljava/io/File;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->$info:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->$baselineEv:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    .line 17
    .line 18
    iput-object p8, p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->$profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 19
    .line 20
    return-void
.end method

.method public static synthetic captureFreshDiagnosticSnapshot$default(Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;)Ljava/io/Serializable;
    .registers 3

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->captureFreshDiagnosticSnapshot(ZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/io/Serializable;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method


# virtual methods
.method public final captureFreshDiagnosticSnapshot(ZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/io/Serializable;
    .registers 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    const-string v3, "\n"

    .line 8
    .line 9
    instance-of v4, v0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;

    .line 10
    .line 11
    if-eqz v4, :cond_1b

    .line 12
    .line 13
    move-object v4, v0

    .line 14
    check-cast v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;

    .line 15
    .line 16
    iget v5, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->label:I

    .line 17
    .line 18
    const/high16 v6, -0x80000000

    .line 19
    .line 20
    and-int v7, v5, v6

    .line 21
    .line 22
    if-eqz v7, :cond_1b

    .line 23
    .line 24
    sub-int/2addr v5, v6

    .line 25
    iput v5, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->label:I

    .line 26
    .line 27
    goto :goto_20

    .line 28
    :cond_1b
    new-instance v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;

    .line 29
    .line 30
    invoke-direct {v4, v1, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;-><init>(Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 31
    .line 32
    .line 33
    :goto_20
    iget-object v0, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->result:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v5, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 36
    .line 37
    iget v6, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->label:I

    .line 38
    .line 39
    const-string v8, "vivo-rf-diag-report.json"

    .line 40
    .line 41
    const/4 v9, 0x1

    .line 42
    const/4 v10, 0x2

    .line 43
    const/4 v12, 0x0

    .line 44
    if-eqz v6, :cond_7a

    .line 45
    .line 46
    if-eq v6, v9, :cond_59

    .line 47
    .line 48
    if-ne v6, v10, :cond_53

    .line 49
    .line 50
    iget-object v1, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$11:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 51
    .line 52
    iget-object v2, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$9:Ljava/lang/String;

    .line 53
    .line 54
    iget-object v3, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$7:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    .line 55
    .line 56
    check-cast v3, Ljava/io/File;

    .line 57
    .line 58
    iget-object v3, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$6:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 59
    .line 60
    check-cast v3, Ljava/io/File;

    .line 61
    .line 62
    iget-object v3, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$5:Lokhttp3/Dispatcher;

    .line 63
    .line 64
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    .line 65
    .line 66
    iget-object v3, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$4:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    .line 67
    .line 68
    iget-object v5, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$3:Lcom/xuannguyen/cmtoppo/core/VivoRfLaunchSpec;

    .line 69
    .line 70
    iget-object v6, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$2:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 71
    .line 72
    iget-object v8, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$1:Ljava/io/File;

    .line 73
    .line 74
    iget-object v4, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$0:Ljava/io/File;

    .line 75
    .line 76
    :try_start_4b
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_4e
    .catchall {:try_start_4b .. :try_end_4e} :catchall_50

    .line 77
    .line 78
    .line 79
    goto/16 :goto_15d

    .line 80
    .line 81
    :catchall_50
    move-exception v0

    .line 82
    goto/16 :goto_170

    .line 83
    .line 84
    :cond_53
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 85
    .line 86
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    return-object v12

    .line 90
    :cond_59
    iget v1, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->I$0:I

    .line 91
    .line 92
    iget-boolean v2, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->Z$0:Z

    .line 93
    .line 94
    iget-object v6, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$11:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 95
    .line 96
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    .line 97
    .line 98
    iget-object v6, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$9:Ljava/lang/String;

    .line 99
    .line 100
    check-cast v6, Ljava/io/File;

    .line 101
    .line 102
    iget-object v6, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$6:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 103
    .line 104
    iget-object v9, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$5:Lokhttp3/Dispatcher;

    .line 105
    .line 106
    iget-object v13, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$4:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    .line 107
    .line 108
    iget-object v14, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$3:Lcom/xuannguyen/cmtoppo/core/VivoRfLaunchSpec;

    .line 109
    .line 110
    iget-object v15, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$2:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 111
    .line 112
    iget-object v10, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$1:Ljava/io/File;

    .line 113
    .line 114
    iget-object v7, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$0:Ljava/io/File;

    .line 115
    .line 116
    :try_start_73
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_76
    .catchall {:try_start_73 .. :try_end_76} :catchall_77

    .line 117
    .line 118
    .line 119
    goto :goto_e2

    .line 120
    :catchall_77
    move-exception v0

    .line 121
    goto/16 :goto_ef

    .line 122
    .line 123
    :cond_7a
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    iget-object v7, v1, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->$j:Ljava/io/File;

    .line 127
    .line 128
    iget-object v10, v1, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->$localDiagFile:Ljava/io/File;

    .line 129
    .line 130
    iget-object v15, v1, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->$info:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 131
    .line 132
    iget-object v14, v1, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->$rfSpec:Lcom/xuannguyen/cmtoppo/core/VivoRfLaunchSpec;

    .line 133
    .line 134
    iget-object v13, v1, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->$baselineEv:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    .line 135
    .line 136
    iget-object v6, v1, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->$bridge:Lokhttp3/Dispatcher;

    .line 137
    .line 138
    iget-object v9, v1, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->$profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 139
    .line 140
    :try_start_8b
    new-instance v11, Ljava/io/File;

    .line 141
    .line 142
    const-string v0, "vivo-rf-request.json"

    .line 143
    .line 144
    invoke-direct {v11, v7, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    new-instance v0, Ljava/io/File;

    .line 148
    .line 149
    invoke-direct {v0, v7, v8}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_97
    .catchall {:try_start_8b .. :try_end_97} :catchall_a4

    .line 150
    .line 151
    .line 152
    :try_start_97
    invoke-virtual {v0}, Ljava/io/File;->delete()Z
    :try_end_9a
    .catchall {:try_start_97 .. :try_end_9a} :catchall_9b

    .line 153
    .line 154
    .line 155
    goto :goto_9f

    .line 156
    :catchall_9b
    move-exception v0

    .line 157
    :try_start_9c
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 158
    .line 159
    .line 160
    :goto_9f
    if-eqz v2, :cond_a7

    .line 161
    .line 162
    const-string v0, "{\"mode\":\"diagnose\",\"quick_tcp_speed\":true}\n"

    .line 163
    .line 164
    goto :goto_a9

    .line 165
    :catchall_a4
    move-exception v0

    .line 166
    goto/16 :goto_1d3

    .line 167
    .line 168
    :cond_a7
    const-string v0, "{\"mode\":\"diagnose\"}\n"

    .line 169
    .line 170
    :goto_a9
    sget-object v18, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 171
    .line 172
    invoke-static {v11, v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;Ljava/lang/String;)V
    :try_end_ae
    .catchall {:try_start_9c .. :try_end_ae} :catchall_a4

    .line 173
    .line 174
    .line 175
    :try_start_ae
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda26;

    .line 176
    .line 177
    const/16 v11, 0x18

    .line 178
    .line 179
    invoke-direct {v0, v11}, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda26;-><init>(B)V

    .line 180
    .line 181
    .line 182
    iput-object v7, v0, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda26;->f$0:Ljava/io/File;

    .line 183
    .line 184
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 185
    .line 186
    .line 187
    iput-object v7, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$0:Ljava/io/File;

    .line 188
    .line 189
    iput-object v10, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$1:Ljava/io/File;

    .line 190
    .line 191
    iput-object v15, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$2:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 192
    .line 193
    iput-object v14, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$3:Lcom/xuannguyen/cmtoppo/core/VivoRfLaunchSpec;

    .line 194
    .line 195
    iput-object v13, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$4:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    .line 196
    .line 197
    iput-object v6, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$5:Lokhttp3/Dispatcher;

    .line 198
    .line 199
    iput-object v9, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$6:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 200
    .line 201
    iput-object v1, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$7:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    .line 202
    .line 203
    iput-object v12, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$9:Ljava/lang/String;

    .line 204
    .line 205
    iput-object v12, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$11:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 206
    .line 207
    iput-boolean v2, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->Z$0:Z

    .line 208
    .line 209
    const/4 v1, 0x0

    .line 210
    iput v1, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->I$0:I

    .line 211
    .line 212
    const/4 v1, 0x1

    .line 213
    iput v1, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->label:I

    .line 214
    .line 215
    invoke-virtual {v6, v0, v4}, Lokhttp3/Dispatcher;->call(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v0
    :try_end_da
    .catchall {:try_start_ae .. :try_end_da} :catchall_ea

    .line 219
    if-ne v0, v5, :cond_de

    .line 220
    .line 221
    goto/16 :goto_154

    .line 222
    .line 223
    :cond_de
    move-object v1, v9

    .line 224
    move-object v9, v6

    .line 225
    move-object v6, v1

    .line 226
    const/4 v1, 0x0

    .line 227
    :goto_e2
    :try_start_e2
    check-cast v0, Ljava/lang/String;
    :try_end_e4
    .catchall {:try_start_e2 .. :try_end_e4} :catchall_77

    .line 228
    .line 229
    :goto_e4
    move-object v11, v9

    .line 230
    move-object v9, v6

    .line 231
    move-object v6, v15

    .line 232
    const/16 v15, 0x6000

    .line 233
    .line 234
    goto :goto_f3

    .line 235
    :catchall_ea
    move-exception v0

    .line 236
    move-object v1, v9

    .line 237
    move-object v9, v6

    .line 238
    move-object v6, v1

    .line 239
    const/4 v1, 0x0

    .line 240
    :goto_ef
    :try_start_ef
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 241
    .line 242
    .line 243
    goto :goto_e4

    .line 244
    :goto_f3
    invoke-static {v7, v8, v15}, Lkotlin/TuplesKt;->readBoundedText(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    if-eqz v0, :cond_10e

    .line 249
    .line 250
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    if-eqz v0, :cond_10e

    .line 259
    .line 260
    const-string v8, "{"

    .line 261
    .line 262
    const/4 v15, 0x0

    .line 263
    invoke-static {v0, v8, v15}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 264
    .line 265
    .line 266
    move-result v8

    .line 267
    if-eqz v8, :cond_10e

    .line 268
    .line 269
    move-object v8, v0

    .line 270
    goto :goto_10f

    .line 271
    :cond_10e
    move-object v8, v12

    .line 272
    :goto_10f
    if-eqz v8, :cond_126

    .line 273
    .line 274
    invoke-static {v8}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 275
    .line 276
    .line 277
    move-result v0
    :try_end_115
    .catchall {:try_start_ef .. :try_end_115} :catchall_a4

    .line 278
    if-eqz v0, :cond_118

    .line 279
    .line 280
    goto :goto_126

    .line 281
    :cond_118
    :try_start_118
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 282
    .line 283
    invoke-virtual {v8, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    invoke-static {v10, v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;Ljava/lang/String;)V
    :try_end_121
    .catchall {:try_start_118 .. :try_end_121} :catchall_122

    .line 288
    .line 289
    .line 290
    goto :goto_126

    .line 291
    :catchall_122
    move-exception v0

    .line 292
    :try_start_123
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;
    :try_end_126
    .catchall {:try_start_123 .. :try_end_126} :catchall_a4

    .line 293
    .line 294
    .line 295
    :cond_126
    :goto_126
    :try_start_126
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 296
    .line 297
    new-instance v3, Lkotlin/collections/AbstractMap$$ExternalSyntheticLambda0;

    .line 298
    .line 299
    const/4 v15, 0x7

    .line 300
    invoke-direct {v3, v15}, Lkotlin/collections/AbstractMap$$ExternalSyntheticLambda0;-><init>(B)V

    .line 301
    .line 302
    .line 303
    iput-object v9, v3, Lkotlin/collections/AbstractMap$$ExternalSyntheticLambda0;->f$0:Ljava/lang/Object;

    .line 304
    .line 305
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 306
    .line 307
    .line 308
    iput-object v7, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$0:Ljava/io/File;

    .line 309
    .line 310
    iput-object v10, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$1:Ljava/io/File;

    .line 311
    .line 312
    iput-object v6, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$2:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 313
    .line 314
    iput-object v14, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$3:Lcom/xuannguyen/cmtoppo/core/VivoRfLaunchSpec;

    .line 315
    .line 316
    iput-object v13, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$4:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    .line 317
    .line 318
    iput-object v12, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$5:Lokhttp3/Dispatcher;

    .line 319
    .line 320
    iput-object v12, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$6:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 321
    .line 322
    iput-object v12, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$7:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    .line 323
    .line 324
    iput-object v8, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$9:Ljava/lang/String;

    .line 325
    .line 326
    iput-object v0, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->L$11:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 327
    .line 328
    iput-boolean v2, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->Z$0:Z

    .line 329
    .line 330
    iput v1, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->I$0:I

    .line 331
    .line 332
    const/4 v1, 0x2

    .line 333
    iput v1, v4, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$captureFreshDiagnosticSnapshot$1;->label:I

    .line 334
    .line 335
    invoke-virtual {v11, v3, v4}, Lokhttp3/Dispatcher;->call(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v1
    :try_end_152
    .catchall {:try_start_126 .. :try_end_152} :catchall_16a

    .line 339
    if-ne v1, v5, :cond_155

    .line 340
    .line 341
    :goto_154
    return-object v5

    .line 342
    :cond_155
    move-object v2, v1

    .line 343
    move-object v1, v0

    .line 344
    move-object v0, v2

    .line 345
    move-object v4, v7

    .line 346
    move-object v2, v8

    .line 347
    move-object v8, v10

    .line 348
    move-object v3, v13

    .line 349
    move-object v5, v14

    .line 350
    :goto_15d
    :try_start_15d
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 351
    .line 352
    .line 353
    check-cast v0, Ljava/lang/String;

    .line 354
    .line 355
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 356
    .line 357
    .line 358
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->fromJson(Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;

    .line 359
    .line 360
    .line 361
    move-result-object v0
    :try_end_169
    .catchall {:try_start_15d .. :try_end_169} :catchall_50

    .line 362
    goto :goto_174

    .line 363
    :catchall_16a
    move-exception v0

    .line 364
    move-object v4, v7

    .line 365
    move-object v2, v8

    .line 366
    move-object v8, v10

    .line 367
    move-object v3, v13

    .line 368
    move-object v5, v14

    .line 369
    :goto_170
    :try_start_170
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 370
    .line 371
    .line 372
    move-result-object v0

    .line 373
    :goto_174
    instance-of v1, v0, Lkotlin/Result$Failure;

    .line 374
    .line 375
    if-eqz v1, :cond_179

    .line 376
    .line 377
    move-object v0, v12

    .line 378
    :cond_179
    move-object/from16 v17, v0

    .line 379
    .line 380
    check-cast v17, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;

    .line 381
    .line 382
    if-eqz v17, :cond_1c9

    .line 383
    .line 384
    if-nez v2, :cond_196

    .line 385
    .line 386
    invoke-virtual {v8}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 387
    .line 388
    .line 389
    move-result-object v0

    .line 390
    if-nez v0, :cond_188

    .line 391
    .line 392
    goto :goto_189

    .line 393
    :cond_188
    move-object v4, v0

    .line 394
    :goto_189
    invoke-virtual {v8}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object v0

    .line 398
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 399
    .line 400
    .line 401
    const/16 v15, 0x6000

    .line 402
    .line 403
    invoke-static {v4, v0, v15}, Lkotlin/TuplesKt;->readBoundedText(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v2

    .line 407
    :cond_196
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->VOICE_REG_RE:Lkotlin/text/Regex;

    .line 408
    .line 409
    iget-object v0, v6, Lcom/xuannguyen/cmtoppo/DeviceInfo;->projectId:Ljava/lang/String;

    .line 410
    .line 411
    iget-object v1, v6, Lcom/xuannguyen/cmtoppo/DeviceInfo;->version:Ljava/lang/String;

    .line 412
    .line 413
    iget-object v4, v6, Lcom/xuannguyen/cmtoppo/DeviceInfo;->bootHardware:Ljava/lang/String;

    .line 414
    .line 415
    iget-object v7, v6, Lcom/xuannguyen/cmtoppo/DeviceInfo;->baseband:Ljava/lang/String;

    .line 416
    .line 417
    sget-object v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner;->HEARTBEATS:Ljava/util/List;

    .line 418
    .line 419
    iget-object v8, v6, Lcom/xuannguyen/cmtoppo/DeviceInfo;->vivoSysUVersion:Ljava/lang/String;

    .line 420
    .line 421
    iget-object v5, v5, Lcom/xuannguyen/cmtoppo/core/VivoRfLaunchSpec;->currentAppliedRev:Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;

    .line 422
    .line 423
    invoke-virtual {v5}, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;->invoke()Ljava/lang/Object;

    .line 424
    .line 425
    .line 426
    move-result-object v5

    .line 427
    check-cast v5, Ljava/lang/Number;

    .line 428
    .line 429
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 430
    .line 431
    .line 432
    move-result v5

    .line 433
    iget-boolean v6, v6, Lcom/xuannguyen/cmtoppo/DeviceInfo;->vivoRfAolMipc:Z

    .line 434
    .line 435
    invoke-static {v2, v1, v8, v5, v6}, Lkotlin/UnsignedKt;->resolveUVersionActive$app(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)Z

    .line 436
    .line 437
    .line 438
    move-result v22

    .line 439
    iget-boolean v3, v3, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->n41FallbackApplied:Z

    .line 440
    .line 441
    move-object/from16 v18, v0

    .line 442
    .line 443
    move-object/from16 v19, v1

    .line 444
    .line 445
    move-object/from16 v16, v2

    .line 446
    .line 447
    move/from16 v23, v3

    .line 448
    .line 449
    move-object/from16 v20, v4

    .line 450
    .line 451
    move-object/from16 v21, v7

    .line 452
    .line 453
    invoke-static/range {v16 .. v23}, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->buildDiagnosticSnapshotJson(Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Ljava/lang/String;

    .line 454
    .line 455
    .line 456
    move-result-object v2

    .line 457
    goto :goto_1d7

    .line 458
    :cond_1c9
    if-eqz v2, :cond_1d1

    .line 459
    .line 460
    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 461
    .line 462
    .line 463
    move-result v0
    :try_end_1cf
    .catchall {:try_start_170 .. :try_end_1cf} :catchall_a4

    .line 464
    if-eqz v0, :cond_1d7

    .line 465
    .line 466
    :cond_1d1
    move-object v2, v12

    .line 467
    goto :goto_1d7

    .line 468
    :goto_1d3
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 469
    .line 470
    .line 471
    move-result-object v2

    .line 472
    :cond_1d7
    :goto_1d7
    instance-of v0, v2, Lkotlin/Result$Failure;

    .line 473
    .line 474
    if-eqz v0, :cond_1dc

    .line 475
    .line 476
    goto :goto_1dd

    .line 477
    :cond_1dc
    move-object v12, v2

    .line 478
    :goto_1dd
    return-object v12
.end method

.method public final onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V
    .registers 2

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->this$0:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;->observer:Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->onVivoRfAiStateChanged(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onLiveLog(Ljava/lang/String;)V
    .registers 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->this$0:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;

    .line 5
    .line 6
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;->observer:Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->onVivoRfLiveLog(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final pollDiagnosisStatus(Ljava/lang/String;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;
    .registers 5

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->this$0:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;

    .line 5
    .line 6
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;->vault:Lcom/xuannguyen/cmtoppo/MainViewModel$createFlashLaunchCoordinator$2;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$createFlashLaunchCoordinator$2;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getServiceClient()Lcom/xuannguyen/cmtoppo/service/ServiceClient;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p1, p2}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->pollVivoRfDiagnosisStatus(Ljava/lang/String;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/4 p2, 0x0

    .line 19
    if-eqz p1, :cond_28

    .line 20
    .line 21
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$createFlashLaunchCoordinator$2;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 22
    .line 23
    iget-object v0, p1, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->recipe:Lcom/xuannguyen/cmtoppo/core/VivoSignedRfRecipeBundle;

    .line 24
    .line 25
    if-eqz v0, :cond_27

    .line 26
    .line 27
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/VivoSignedRfRecipeBundle;->wire:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_23

    .line 34
    .line 35
    move-object p2, v0

    .line 36
    :cond_23
    if-eqz p2, :cond_27

    .line 37
    .line 38
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/MainViewModel;->lastObservedAiRecipeWire:Ljava/lang/String;

    .line 39
    .line 40
    :cond_27
    return-object p1

    .line 41
    :cond_28
    return-object p2
.end method

.method public final runStagedRfJob-gIAlu-s(Ljava/lang/String;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/io/Serializable;
    .registers 9

    .line 1
    instance-of v0, p2, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1;

    .line 2
    .line 3
    if-eqz v0, :cond_13

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1;->label:I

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
    iput v1, v0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1;->label:I

    .line 18
    .line 19
    goto :goto_18

    .line 20
    :cond_13
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1;-><init>(Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 23
    .line 24
    .line 25
    :goto_18
    iget-object p2, v0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 28
    .line 29
    iget v2, v0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    const/4 v5, 0x0

    .line 34
    if-eqz v2, :cond_3f

    .line 35
    .line 36
    if-eq v2, v4, :cond_35

    .line 37
    .line 38
    if-ne v2, v3, :cond_2f

    .line 39
    .line 40
    iget-object p0, v0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1;->L$1:Lokhttp3/Dispatcher;

    .line 41
    .line 42
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    .line 43
    .line 44
    :try_start_2b
    invoke-static {p2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_2e
    .catchall {:try_start_2b .. :try_end_2e} :catchall_75

    .line 45
    .line 46
    .line 47
    goto :goto_72

    .line 48
    :cond_2f
    const-string p0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    return-object v5

    .line 54
    :cond_35
    iget p0, v0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1;->I$0:I

    .line 55
    .line 56
    iget-object p1, v0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1;->L$1:Lokhttp3/Dispatcher;

    .line 57
    .line 58
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1;->L$0:Ljava/lang/String;

    .line 59
    .line 60
    :try_start_3b
    invoke-static {p2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_3e
    .catchall {:try_start_3b .. :try_end_3e} :catchall_75

    .line 61
    .line 62
    .line 63
    goto :goto_57

    .line 64
    :cond_3f
    invoke-static {p2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->$bridge:Lokhttp3/Dispatcher;

    .line 68
    .line 69
    :try_start_44
    iput-object p1, v0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1;->L$0:Ljava/lang/String;

    .line 70
    .line 71
    iput-object p0, v0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1;->L$1:Lokhttp3/Dispatcher;

    .line 72
    .line 73
    const/4 p2, 0x0

    .line 74
    iput p2, v0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1;->I$0:I

    .line 75
    .line 76
    iput v4, v0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1;->label:I

    .line 77
    .line 78
    invoke-virtual {p0, v0}, Lokhttp3/Dispatcher;->deployRun(Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    if-ne v2, v1, :cond_54

    .line 83
    .line 84
    goto :goto_71

    .line 85
    :cond_54
    move-object v2, p1

    .line 86
    move-object p1, p0

    .line 87
    move p0, p2

    .line 88
    :goto_57
    new-instance p2, Landroidx/compose/material3/IconKt$$ExternalSyntheticLambda1;

    .line 89
    .line 90
    const/16 v4, 0x9

    .line 91
    .line 92
    invoke-direct {p2, v4}, Landroidx/compose/material3/IconKt$$ExternalSyntheticLambda1;-><init>(B)V

    .line 93
    .line 94
    .line 95
    iput-object v2, p2, Landroidx/compose/material3/IconKt$$ExternalSyntheticLambda1;->f$0:Ljava/lang/String;

    .line 96
    .line 97
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 98
    .line 99
    .line 100
    iput-object v5, v0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1;->L$0:Ljava/lang/String;

    .line 101
    .line 102
    iput-object v5, v0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1;->L$1:Lokhttp3/Dispatcher;

    .line 103
    .line 104
    iput p0, v0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1;->I$0:I

    .line 105
    .line 106
    iput v3, v0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1$runStagedRfJob$1;->label:I

    .line 107
    .line 108
    invoke-virtual {p1, p2, v0}, Lokhttp3/Dispatcher;->call(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    if-ne p2, v1, :cond_72

    .line 113
    .line 114
    :goto_71
    return-object v1

    .line 115
    :cond_72
    :goto_72
    check-cast p2, Ljava/lang/String;
    :try_end_74
    .catchall {:try_start_44 .. :try_end_74} :catchall_75

    .line 116
    .line 117
    return-object p2

    .line 118
    :catchall_75
    move-exception p0

    .line 119
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    return-object p0
.end method

.method public final submitDiagnosisVerify(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;)Lorg/json/JSONObject;
    .registers 5

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->this$0:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;->vault:Lcom/xuannguyen/cmtoppo/MainViewModel$createFlashLaunchCoordinator$2;

    .line 10
    .line 11
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$createFlashLaunchCoordinator$2;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getServiceClient()Lcom/xuannguyen/cmtoppo/service/ServiceClient;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {p0, p1, p2, p3, p4}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->submitVivoRfDiagnosisVerify$default(Lcom/xuannguyen/cmtoppo/service/ServiceClient;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;)Lorg/json/JSONObject;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public final submitDiagnosticSnapshot(Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;ZLjava/lang/String;)Ljava/lang/String;
    .registers 13

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->this$0:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;->vault:Lcom/xuannguyen/cmtoppo/MainViewModel$createFlashLaunchCoordinator$2;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$createFlashLaunchCoordinator$2;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getServiceClient()Lcom/xuannguyen/cmtoppo/service/ServiceClient;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/16 v6, 0x20

    .line 12
    .line 13
    move-object v1, p1

    .line 14
    move-object v2, p2

    .line 15
    move-object v3, p3

    .line 16
    move v4, p4

    .line 17
    move-object v5, p5

    .line 18
    invoke-static/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->submitVivoRfDiagnosticSnapshot$default(Lcom/xuannguyen/cmtoppo/service/ServiceClient;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;ZLjava/lang/String;I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public final submitProbeResult(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;)Z
    .registers 9

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->this$0:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;->vault:Lcom/xuannguyen/cmtoppo/MainViewModel$createFlashLaunchCoordinator$2;

    .line 10
    .line 11
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$createFlashLaunchCoordinator$2;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getServiceClient()Lcom/xuannguyen/cmtoppo/service/ServiceClient;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    const-string v0, "vivo/rf-diagnose/"

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    :try_start_16
    invoke-static {p1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 32
    .line 33
    invoke-virtual {p1, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    invoke-static {p2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {p2, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    invoke-static {p3}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 56
    .line 57
    .line 58
    move-result-object p3

    .line 59
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p3

    .line 63
    const-string v2, "^[0-9a-f]{12}$"

    .line 64
    .line 65
    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v2, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_bc

    .line 81
    .line 82
    const-string v2, "^[a-f0-9]{64}$"

    .line 83
    .line 84
    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v2, p2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    if-eqz v2, :cond_bc

    .line 100
    .line 101
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-nez v2, :cond_6b

    .line 106
    .line 107
    goto :goto_bc

    .line 108
    :cond_6b
    sget-object v2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 109
    .line 110
    invoke-virtual {p3, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    .line 116
    .line 117
    array-length v2, v2

    .line 118
    const/16 v3, 0x6000

    .line 119
    .line 120
    if-lt v2, v3, :cond_7a

    .line 121
    .line 122
    goto :goto_bc

    .line 123
    :cond_7a
    new-instance v2, Lorg/json/JSONObject;

    .line 124
    .line 125
    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    .line 126
    .line 127
    .line 128
    const-string v3, "deviceHash"

    .line 129
    .line 130
    invoke-virtual {v2, v3, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    const-string v2, "probeResult"

    .line 135
    .line 136
    new-instance v3, Lorg/json/JSONObject;

    .line 137
    .line 138
    invoke-direct {v3, p3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p2, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    if-eqz p4, :cond_a3

    .line 146
    .line 147
    const-string p3, "licenseWire"

    .line 148
    .line 149
    iget-object v2, p4, Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;->wire:Ljava/lang/String;

    .line 150
    .line 151
    invoke-virtual {p2, p3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 152
    .line 153
    .line 154
    const-string p3, "licenseSigB64"

    .line 155
    .line 156
    iget-object p4, p4, Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;->signatureB64:Ljava/lang/String;

    .line 157
    .line 158
    invoke-virtual {p2, p3, p4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 159
    .line 160
    .line 161
    goto :goto_a3

    .line 162
    :catchall_a1
    move-exception p0

    .line 163
    goto :goto_be

    .line 164
    :cond_a3
    :goto_a3
    new-instance p3, Ljava/lang/StringBuilder;

    .line 165
    .line 166
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    const-string p1, "/probe-result"

    .line 173
    .line 174
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    invoke-virtual {p0, p1, p2, v1}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->post$app(Ljava/lang/String;Lorg/json/JSONObject;Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;)Lorg/json/JSONObject;

    .line 185
    .line 186
    .line 187
    move-result-object p0
    :try_end_bb
    .catchall {:try_start_16 .. :try_end_bb} :catchall_a1

    .line 188
    goto :goto_c2

    .line 189
    :cond_bc
    :goto_bc
    move-object p0, v1

    .line 190
    goto :goto_c2

    .line 191
    :goto_be
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    :goto_c2
    instance-of p1, p0, Lkotlin/Result$Failure;

    .line 196
    .line 197
    if-eqz p1, :cond_c7

    .line 198
    .line 199
    goto :goto_c8

    .line 200
    :cond_c7
    move-object v1, p0

    .line 201
    :goto_c8
    check-cast v1, Lorg/json/JSONObject;

    .line 202
    .line 203
    const/4 p0, 0x0

    .line 204
    if-eqz v1, :cond_d7

    .line 205
    .line 206
    const-string p1, "ok"

    .line 207
    .line 208
    invoke-virtual {v1, p1, p0}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 209
    .line 210
    .line 211
    move-result p1

    .line 212
    const/4 p2, 0x1

    .line 213
    if-ne p1, p2, :cond_d7

    .line 214
    .line 215
    move p0, p2

    .line 216
    :cond_d7
    return p0
.end method

.method public final submitUserReply(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;)Lorg/json/JSONObject;
    .registers 22

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual/range {p4 .. p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->this$0:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;->vault:Lcom/xuannguyen/cmtoppo/MainViewModel$createFlashLaunchCoordinator$2;

    .line 10
    .line 11
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/MainViewModel$createFlashLaunchCoordinator$2;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/MainViewModel;->getServiceClient()Lcom/xuannguyen/cmtoppo/service/ServiceClient;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v10, 0x0

    .line 18
    const/16 v11, 0x200

    .line 19
    .line 20
    move-object v1, p1

    .line 21
    move-object v2, p2

    .line 22
    move-object v3, p3

    .line 23
    move-object/from16 v4, p4

    .line 24
    .line 25
    move/from16 v5, p5

    .line 26
    .line 27
    move/from16 v6, p6

    .line 28
    .line 29
    move/from16 v7, p7

    .line 30
    .line 31
    move-object/from16 v8, p8

    .line 32
    .line 33
    move-object/from16 v9, p9

    .line 34
    .line 35
    invoke-static/range {v0 .. v11}, Lcom/xuannguyen/cmtoppo/service/ServiceClient;->submitVivoRfUserReply$default(Lcom/xuannguyen/cmtoppo/service/ServiceClient;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;ZI)Lorg/json/JSONObject;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method

.method public final verifyLiveCellular(Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;
    .registers 10

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    new-instance v1, Landroidx/compose/material3/IconKt$$ExternalSyntheticLambda1;

    .line 5
    .line 6
    const/16 v0, 0xa

    .line 7
    .line 8
    invoke-direct {v1, v0}, Landroidx/compose/material3/IconKt$$ExternalSyntheticLambda1;-><init>(B)V

    .line 9
    .line 10
    .line 11
    iput-object p1, v1, Landroidx/compose/material3/IconKt$$ExternalSyntheticLambda1;->f$0:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 14
    .line 15
    .line 16
    iget-object v5, p0, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->$bridge:Lokhttp3/Dispatcher;

    .line 17
    .line 18
    iget-object p0, v5, Lokhttp3/Dispatcher;->runningSyncCalls:Ljava/lang/Object;

    .line 19
    .line 20
    move-object v3, p0

    .line 21
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;

    .line 22
    .line 23
    :try_start_16
    iget-object p0, v5, Lokhttp3/Dispatcher;->readyAsyncCalls:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 26
    .line 27
    invoke-interface {v1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0
    :try_end_1e
    .catchall {:try_start_16 .. :try_end_1e} :catchall_1f

    .line 31
    goto :goto_4c

    .line 32
    :catchall_1f
    move-exception v0

    .line 33
    move-object p0, v0

    .line 34
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;->isDeadObjectFailure(Ljava/lang/Throwable;)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_56

    .line 39
    .line 40
    iget-object p0, v5, Lokhttp3/Dispatcher;->runningAsyncCalls:Ljava/lang/Object;

    .line 41
    .line 42
    move-object v4, p0

    .line 43
    check-cast v4, Ljava/lang/String;

    .line 44
    .line 45
    iget-object p0, v3, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;->observer:Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;

    .line 46
    .line 47
    const-string p1, "SHELL_BRIDGE_DEAD_OBJECT_RETRY phase="

    .line 48
    .line 49
    invoke-virtual {p1, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p0, p1}, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->onLog(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    new-instance v2, Landroidx/compose/animation/core/MutatorMutex$mutate$2;

    .line 57
    .line 58
    const/4 v7, 0x2

    .line 59
    const/4 v6, 0x0

    .line 60
    invoke-direct/range {v2 .. v7}, Landroidx/compose/animation/core/MutatorMutex$mutate$2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 61
    .line 62
    .line 63
    sget-object p0, Lkotlin/coroutines/EmptyCoroutineContext;->INSTANCE:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 64
    .line 65
    invoke-static {p0, v2}, Lkotlinx/coroutines/DelayKt;->runBlocking(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 70
    .line 71
    iput-object p0, v5, Lokhttp3/Dispatcher;->readyAsyncCalls:Ljava/lang/Object;

    .line 72
    .line 73
    invoke-interface {v1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    :goto_4c
    check-cast p0, Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->fromJson(Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    return-object p0

    .line 87
    :cond_56
    throw p0
.end method
